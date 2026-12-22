package com.aiquantx.spike;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import android.view.View;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public class MainActivity extends Activity {
    private static final String ASSET = "spike_model.bin";
    private static final long MIB = 1048576;
    private Button copyButton;
    private Button deleteButton;
    private TextView output;
    private Button runButton;
    private TextView status;
    private final Handler ui = new Handler(Looper.getMainLooper());
    private final StringBuilder report = new StringBuilder();
    private volatile boolean running = false;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setLayoutDirection(1);
        final int pad = dp(16);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(pad, pad, pad, pad);
        root.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.aiquantx.spike.MainActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return MainActivity.lambda$onCreate$0(pad, view, windowInsets);
            }
        });
        this.runButton = new Button(this);
        this.runButton.setText("اختبار استخراج النموذج التجريبي");
        this.runButton.setOnClickListener(new View.OnClickListener() { // from class: com.aiquantx.spike.MainActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onCreate$1(view);
            }
        });
        this.deleteButton = new Button(this);
        this.deleteButton.setText("حذف النسخة المستخرجة");
        this.deleteButton.setOnClickListener(new View.OnClickListener() { // from class: com.aiquantx.spike.MainActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onCreate$2(view);
            }
        });
        this.copyButton = new Button(this);
        this.copyButton.setText("نسخ النتيجة");
        this.copyButton.setOnClickListener(new View.OnClickListener() { // from class: com.aiquantx.spike.MainActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onCreate$3(view);
            }
        });
        this.status = new TextView(this);
        this.status.setTextSize(14.0f);
        this.output = new TextView(this);
        this.output.setTextSize(14.0f);
        this.output.setTextIsSelectable(true);
        ScrollView scroll = new ScrollView(this);
        scroll.addView(this.output);
        root.addView(this.runButton);
        root.addView(this.deleteButton);
        root.addView(this.copyButton);
        root.addView(this.status);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        setContentView(root);
        root.requestApplyInsets();
        append(deviceInfo());
    }

    static /* synthetic */ WindowInsets lambda$onCreate$0(int pad, View v, WindowInsets insets) {
        v.setPadding(insets.getSystemWindowInsetLeft() + pad, insets.getSystemWindowInsetTop() + pad, insets.getSystemWindowInsetRight() + pad, insets.getSystemWindowInsetBottom() + pad);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(View v) {
        runExtractionTest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2(View v) {
        deleteExtracted();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$3(View v) {
        copyReport();
    }

    private String deviceInfo() {
        long page;
        StringBuilder sb = new StringBuilder();
        sb.append("== الجهاز ==\n");
        sb.append("Android ").append(Build.VERSION.RELEASE).append(" (API ").append(Build.VERSION.SDK_INT).append(")\n");
        sb.append(Build.MANUFACTURER).append(' ').append(Build.MODEL).append('\n');
        sb.append("ABIs: ").append(Arrays.toString(Build.SUPPORTED_ABIS)).append('\n');
        try {
            page = Os.sysconf(OsConstants._SC_PAGESIZE);
        } catch (Throwable th) {
            page = -1;
        }
        sb.append("حجم صفحة الذاكرة: ").append(page).append(" bytes\n");
        ActivityManager am = (ActivityManager) getSystemService("activity");
        ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
        am.getMemoryInfo(mi);
        sb.append("الذاكرة: الكلية ").append(mi.totalMem / MIB).append(" MiB، المتاحة ").append(mi.availMem / MIB).append(" MiB، منخفضة=").append(mi.lowMemory).append('\n');
        sb.append("مساحة التخزين الحرة للتطبيق: ").append(getFilesDir().getUsableSpace() / MIB).append(" MiB\n");
        sb.append("المعالج: ").append(cpuSummary()).append('\n');
        File apk = new File(getPackageCodePath());
        sb.append("\n== هذا التطبيق ==\n");
        sb.append("حجم APK المثبّت: ").append(apk.length() / MIB).append(" MiB (").append(apk.length()).append(" bytes)\n");
        try {
            String[] names = getAssets().list("");
            sb.append("ملفات assets: ").append(Arrays.toString(names)).append('\n');
        } catch (Throwable t) {
            sb.append("تعذر سرد assets: ").append(t).append('\n');
        }
        sb.append('\n');
        return sb.toString();
    }

    private String cpuSummary() {
        int processors = 0;
        String features = null;
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/cpuinfo")));
            while (true) {
                try {
                    String line = br.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.startsWith("processor")) {
                        processors++;
                    } else if (features == null && line.startsWith("Features")) {
                        features = line.substring(line.indexOf(58) + 1).trim();
                    }
                } catch (Throwable th) {
                    try {
                        br.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            br.close();
            return processors + " أنوية. Features: " + (features == null ? "غير متاحة" : features);
        } catch (Throwable t) {
            return "تعذرت قراءة /proc/cpuinfo: " + t;
        }
    }

    private void runExtractionTest() {
        if (this.running) {
            return;
        }
        this.running = true;
        setButtonsEnabled(false);
        new Thread(new Runnable() { // from class: com.aiquantx.spike.MainActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$runExtractionTest$5();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runExtractionTest$5() {
        StringBuilder r = new StringBuilder();
        try {
            extractionTest(r);
        } catch (Throwable t) {
            try {
                r.append("\nفشل الاختبار: ").append(t.getClass().getName()).append(": ").append(t.getMessage()).append('\n');
            } catch (Throwable th) {
                this.running = false;
                throw th;
            }
        }
        this.running = false;
        final String text = r.toString();
        this.ui.post(new Runnable() { // from class: com.aiquantx.spike.MainActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$runExtractionTest$4(text);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runExtractionTest$4(String text) {
        this.status.setText("");
        append(text);
        setButtonsEnabled(true);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0232 */
    /* JADX WARN: Bottom block not found for handler: all -> 0x027b */
    /* JADX WARN: Bottom block not found for handler: all -> 0x0294 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void extractionTest(StringBuilder r) throws Exception {
        Throwable th;
        Throwable th2;
        Throwable th3;
        boolean sizeOk;
        Throwable th4;
        Throwable th5;
        r.append("== اختبار الاستخراج ==\n");
        String expectedSha = readTextAsset("spike_model.sha256").trim();
        long expectedSize = Long.parseLong(readTextAsset("spike_model.size").trim());
        File dest = new File(getFilesDir(), ASSET);
        long freeBefore = getFilesDir().getUsableSpace();
        r.append("الحجم المتوقع: ").append(expectedSize).append(" bytes\n");
        r.append("المساحة الحرة قبل: ").append(freeBefore / MIB).append(" MiB\n");
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        long start = SystemClock.elapsedRealtime();
        AssetFileDescriptor afd = getAssets().openFd(ASSET);
        try {
            r.append("طول الملف داخل APK: ").append(afd.getLength()).append(" bytes\n");
            InputStream in = afd.createInputStream();
            try {
                FileOutputStream outStream = new FileOutputStream(dest);
                try {
                    byte[] buffer = new byte[1048576];
                    long nextProgress = 104857600;
                    final long copied = 0;
                    while (true) {
                        try {
                            int n = in.read(buffer);
                            afd = afd;
                            freeBefore = freeBefore;
                            sizeOk = false;
                            if (n == -1) {
                                try {
                                    break;
                                } catch (Throwable th6) {
                                    th3 = th6;
                                    outStream.close();
                                    throw th3;
                                }
                            }
                            try {
                                sha.update(buffer, 0, n);
                                outStream.write(buffer, 0, n);
                                copied += (long) n;
                                if (copied >= nextProgress) {
                                    this.ui.post(new Runnable() { // from class: com.aiquantx.spike.MainActivity$$ExternalSyntheticLambda0
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.lambda$extractionTest$6(copied);
                                        }
                                    });
                                    nextProgress += 104857600;
                                }
                            } catch (Throwable th7) {
                                th3 = th7;
                            }
                        } catch (Throwable th8) {
                            afd = afd;
                            th3 = th8;
                        }
                        try {
                            outStream.close();
                            throw th3;
                        } catch (Throwable th9) {
                            th3.addSuppressed(th9);
                            throw th3;
                        }
                    }
                    outStream.getFD().sync();
                    try {
                        outStream.close();
                        if (in != null) {
                            try {
                                in.close();
                            } catch (Throwable th10) {
                                th = th10;
                                if (afd == null) {
                                    throw th;
                                }
                                try {
                                    afd.close();
                                    throw th;
                                } catch (Throwable th11) {
                                    th.addSuppressed(th11);
                                    throw th;
                                }
                            }
                        }
                        if (afd != null) {
                            afd.close();
                        }
                        long ms = Math.max(1L, SystemClock.elapsedRealtime() - start);
                        String actualSha = toHex(sha.digest());
                        if (copied == expectedSize && dest.length() == expectedSize) {
                            sizeOk = true;
                        }
                        boolean shaOk = actualSha.equalsIgnoreCase(expectedSha);
                        r.append("نُسخ: ").append(copied).append(" bytes خلال ").append(ms).append(" ms (").append(String.format(Locale.US, "%.1f", Double.valueOf((copied / 1048576.0d) / (ms / 1000.0d)))).append(" MiB/s)\n");
                        r.append("الحجم مطابق: ").append(sizeOk).append('\n');
                        r.append("SHA-256 مطابق: ").append(shaOk).append('\n');
                        r.append("المساحة الحرة بعد: ").append(getFilesDir().getUsableSpace() / MIB).append(" MiB\n");
                        int mapLen = (int) Math.min(dest.length(), 1073741824L);
                        long mapStart = SystemClock.elapsedRealtime();
                        long checksum = 0;
                        FileInputStream fis = new FileInputStream(dest);
                        try {
                            FileChannel channel = fis.getChannel();
                            try {
                                MappedByteBuffer mapped = channel.map(FileChannel.MapMode.READ_ONLY, 0L, mapLen);
                                int i = 0;
                                while (i < mapLen) {
                                    try {
                                        long mapStart2 = mapStart;
                                        long mapStart3 = mapped.get(i);
                                        checksum += mapStart3;
                                        i += 4096;
                                        mapStart = mapStart2;
                                    } catch (Throwable th12) {
                                        th5 = th12;
                                        if (channel == null) {
                                            throw th5;
                                        }
                                        try {
                                            channel.close();
                                            throw th5;
                                        } catch (Throwable th13) {
                                            th5.addSuppressed(th13);
                                            throw th5;
                                        }
                                    }
                                }
                                long mapStart4 = mapStart;
                                if (channel != null) {
                                    try {
                                        channel.close();
                                    } catch (Throwable th14) {
                                        th4 = th14;
                                        try {
                                            fis.close();
                                            throw th4;
                                        } catch (Throwable th15) {
                                            th4.addSuppressed(th15);
                                            throw th4;
                                        }
                                    }
                                }
                                fis.close();
                                long mapMs = Math.max(1L, SystemClock.elapsedRealtime() - mapStart4);
                                boolean sizeOk2 = sizeOk;
                                r.append("قراءة mmap لأول ").append(((long) mapLen) / MIB).append(" MiB: ").append(mapMs).append(" ms (checksum ").append(checksum).append(")\n");
                                r.append((sizeOk2 && shaOk) ? "النتيجة: نجاح\n" : "النتيجة: فشل (راجع الأسطر أعلاه)\n");
                            } catch (Throwable th16) {
                                th5 = th16;
                            }
                        } catch (Throwable th17) {
                            th4 = th17;
                        }
                    } catch (Throwable th18) {
                        th2 = th18;
                        if (in == null) {
                            throw th2;
                        }
                        try {
                            in.close();
                            throw th2;
                        } catch (Throwable th19) {
                            th2.addSuppressed(th19);
                            throw th2;
                        }
                    }
                } catch (Throwable th20) {
                    afd = afd;
                    th3 = th20;
                }
            } catch (Throwable th21) {
                afd = afd;
                th2 = th21;
            }
        } catch (Throwable th22) {
            afd = afd;
            th = th22;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$extractionTest$6(long done) {
        this.status.setText("جارٍ النسخ: " + (done / MIB) + " MiB");
    }

    private void deleteExtracted() {
        String str;
        File dest = new File(getFilesDir(), ASSET);
        boolean existed = dest.exists();
        boolean deleted = existed && dest.delete();
        StringBuilder sbAppend = new StringBuilder().append("حذف النسخة المستخرجة: ");
        if (existed) {
            str = deleted ? "تم" : "فشل";
        } else {
            str = "لا توجد نسخة";
        }
        append(sbAppend.append(str).append("\nالمساحة الحرة الآن: ").append(getFilesDir().getUsableSpace() / MIB).append(" MiB\n\n").toString());
    }

    private void copyReport() {
        ClipboardManager cm = (ClipboardManager) getSystemService("clipboard");
        cm.setPrimaryClip(ClipData.newPlainText("aiqx-spike", this.report.toString()));
        this.status.setText("نُسخت النتيجة إلى الحافظة");
    }

    private String readTextAsset(String name) throws Exception {
        InputStream in = getAssets().open(name);
        try {
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            byte[] buf = new byte[1024];
            while (true) {
                int n = in.read(buf);
                if (n == -1) {
                    break;
                }
                bos.write(buf, 0, n);
            }
            String str = new String(bos.toByteArray(), StandardCharsets.UTF_8);
            if (in != null) {
                in.close();
            }
            return str;
        } catch (Throwable th) {
            if (in != null) {
                try {
                    in.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private static String toHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            sb.append(String.format(Locale.US, "%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    private void append(String text) {
        this.report.append(text);
        this.output.setText(this.report.toString());
    }

    private void setButtonsEnabled(boolean enabled) {
        this.runButton.setEnabled(enabled);
        this.deleteButton.setEnabled(enabled);
        this.copyButton.setEnabled(enabled);
    }

    private int dp(int value) {
        return (int) ((value * getResources().getDisplayMetrics().density) + 0.5f);
    }
}
