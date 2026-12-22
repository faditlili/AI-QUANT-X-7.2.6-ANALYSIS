package com.aiquantx.modelmanager;

import android.content.Context;
import android.net.Uri;
import android.os.StatFs;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.core.RuntimeMetrics;
import com.aiquantx.core.RuntimeResult;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: MlcReviewerModelInstaller.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0013J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/aiquantx/modelmanager/MlcReviewerModelInstaller;", "", "<init>", "()V", "MODEL_DIRECTORY_NAME", "", "ARCHIVE_SIZE_BYTES", "", "ARCHIVE_SHA256", "MAX_UNPACKED_BYTES", "MAX_ENTRIES", "", "importModel", "Lcom/aiquantx/core/RuntimeResult;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "destination", "Ljava/io/File;", "(Landroid/content/Context;Landroid/net/Uri;Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isInstalled", "", "directory", "verifyManifest", "", "model-manager"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class MlcReviewerModelInstaller {
    public static final String ARCHIVE_SHA256 = "f0771c270eaebc6ae06e6d559b05fb538b2aaa3185a8edb85e0eb4e4dd1709ee";
    public static final long ARCHIVE_SIZE_BYTES = 351519788;
    public static final MlcReviewerModelInstaller INSTANCE = new MlcReviewerModelInstaller();
    private static final int MAX_ENTRIES = 24;
    private static final long MAX_UNPACKED_BYTES = 360000000;
    public static final String MODEL_DIRECTORY_NAME = "Qwen3-0.6B-q4f16_1-MLC";

    private MlcReviewerModelInstaller() {
    }

    /* JADX INFO: renamed from: com.aiquantx.modelmanager.MlcReviewerModelInstaller$importModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: MlcReviewerModelInstaller.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/aiquantx/core/RuntimeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.modelmanager.MlcReviewerModelInstaller$importModel$2", f = "MlcReviewerModelInstaller.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RuntimeResult>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ File $destination;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, File file, Uri uri, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$destination = file;
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$destination, this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RuntimeResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:134:0x0337 A[Catch: all -> 0x0446, TRY_ENTER, TryCatch #18 {all -> 0x0446, blocks: (B:106:0x02c5, B:108:0x02cb, B:112:0x02e2, B:134:0x0337, B:136:0x0349, B:138:0x0381, B:148:0x03a3, B:151:0x03b0, B:119:0x02fe, B:120:0x0302), top: B:272:0x02c5 }] */
        /* JADX WARN: Code duplicated, block: B:136:0x0349 A[Catch: all -> 0x0446, TryCatch #18 {all -> 0x0446, blocks: (B:106:0x02c5, B:108:0x02cb, B:112:0x02e2, B:134:0x0337, B:136:0x0349, B:138:0x0381, B:148:0x03a3, B:151:0x03b0, B:119:0x02fe, B:120:0x0302), top: B:272:0x02c5 }] */
        /* JADX WARN: Code duplicated, block: B:138:0x0381 A[Catch: all -> 0x0446, TRY_LEAVE, TryCatch #18 {all -> 0x0446, blocks: (B:106:0x02c5, B:108:0x02cb, B:112:0x02e2, B:134:0x0337, B:136:0x0349, B:138:0x0381, B:148:0x03a3, B:151:0x03b0, B:119:0x02fe, B:120:0x0302), top: B:272:0x02c5 }] */
        /* JADX WARN: Code duplicated, block: B:140:0x0387 A[Catch: all -> 0x02f8, TRY_ENTER, TryCatch #6 {all -> 0x02f8, blocks: (B:114:0x02ed, B:140:0x0387, B:142:0x038d, B:145:0x0394, B:146:0x039b, B:150:0x03a9, B:122:0x0308, B:124:0x0320), top: B:257:0x02ed }] */
        /* JADX WARN: Code duplicated, block: B:148:0x03a3 A[Catch: all -> 0x0446, TRY_ENTER, TRY_LEAVE, TryCatch #18 {all -> 0x0446, blocks: (B:106:0x02c5, B:108:0x02cb, B:112:0x02e2, B:134:0x0337, B:136:0x0349, B:138:0x0381, B:148:0x03a3, B:151:0x03b0, B:119:0x02fe, B:120:0x0302), top: B:272:0x02c5 }] */
        /* JADX WARN: Code duplicated, block: B:150:0x03a9 A[Catch: all -> 0x02f8, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x02f8, blocks: (B:114:0x02ed, B:140:0x0387, B:142:0x038d, B:145:0x0394, B:146:0x039b, B:150:0x03a9, B:122:0x0308, B:124:0x0320), top: B:257:0x02ed }] */
        /* JADX WARN: Code duplicated, block: B:156:0x03d2  */
        /* JADX WARN: Code duplicated, block: B:158:0x03e1  */
        /* JADX WARN: Code duplicated, block: B:238:0x0541  */
        /* JADX WARN: Code duplicated, block: B:298:0x0441 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:299:0x042f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:300:0x0423 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:302:0x03ec A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:309:0x03f4 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            String message;
            Throwable th;
            Throwable th2;
            Throwable th3;
            boolean z;
            String relative;
            File outputFile;
            String rootPath;
            String path;
            File parentFile;
            BufferedOutputStream bufferedOutputStream;
            Throwable th4;
            BufferedOutputStream output;
            byte[] buffer;
            int count;
            File staging;
            Throwable th5;
            File outputFile2;
            File staging2;
            AnonymousClass2 anonymousClass2 = this;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    File tempArchive = new File(anonymousClass2.$context.getFilesDir(), "mlc-reviewer-import.zip.tmp");
                    File parentFile2 = anonymousClass2.$destination.getParentFile();
                    if (parentFile2 == null) {
                        parentFile2 = anonymousClass2.$context.getFilesDir();
                    }
                    File staging3 = new File(parentFile2, "." + anonymousClass2.$destination.getName() + ".importing");
                    File parentFile3 = anonymousClass2.$destination.getParentFile();
                    if (parentFile3 == null) {
                        parentFile3 = anonymousClass2.$context.getFilesDir();
                    }
                    File backup = new File(parentFile3, "." + anonymousClass2.$destination.getName() + ".previous");
                    try {
                        try {
                            File parentFile4 = anonymousClass2.$destination.getParentFile();
                            if (parentFile4 != null) {
                                try {
                                    Boxing.boxBoolean(parentFile4.mkdirs());
                                } catch (CancellationException cancelled) {
                                    throw cancelled;
                                } catch (Exception e) {
                                    failure = e;
                                    FilesKt.deleteRecursively(staging3);
                                    message = failure.getMessage();
                                    if (message == null) {
                                        message = "فشل استيراد حزمة MLC";
                                    }
                                    RuntimeResult.Failure failure = new RuntimeResult.Failure("MLC_IMPORT_FAILED", message);
                                    tempArchive.delete();
                                    return failure;
                                } catch (Throwable th6) {
                                    cancelled = th6;
                                    tempArchive.delete();
                                    throw cancelled;
                                }
                            }
                            long available = new StatFs(anonymousClass2.$context.getFilesDir().getAbsolutePath()).getAvailableBytes();
                            long requiredSpace = (anonymousClass2.$destination.exists() ? 3L : 2L) * MlcReviewerModelInstaller.ARCHIVE_SIZE_BYTES;
                            if (available < 100663296 + requiredSpace) {
                                RuntimeResult.Failure failure2 = new RuntimeResult.Failure("MLC_STORAGE_LOW", "المساحة غير كافية لاستيراد حزمة MLC بأمان");
                                tempArchive.delete();
                                return failure2;
                            }
                            tempArchive.delete();
                            MessageDigest digest = MessageDigest.getInstance("SHA-256");
                            Ref.LongRef copied = new Ref.LongRef();
                            InputStream input = anonymousClass2.$context.getContentResolver().openInputStream(anonymousClass2.$uri);
                            if (input == null) {
                                RuntimeResult.Failure failure3 = new RuntimeResult.Failure("MLC_SOURCE_UNREADABLE", "تعذر فتح ملف حزمة MLC");
                                tempArchive.delete();
                                return failure3;
                            }
                            try {
                                InputStream inputStream = input;
                                try {
                                    InputStream source = inputStream;
                                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(tempArchive));
                                    try {
                                        BufferedOutputStream output2 = bufferedOutputStream2;
                                        try {
                                            byte[] buffer2 = new byte[131072];
                                            while (true) {
                                                InputStream source2 = source;
                                                try {
                                                    int count2 = source2.read(buffer2);
                                                    source = source2;
                                                    if (count2 >= 0) {
                                                        byte[] buffer3 = buffer2;
                                                        try {
                                                            long requiredSpace2 = requiredSpace;
                                                            try {
                                                                copied.element += (long) count2;
                                                                if (copied.element > MlcReviewerModelInstaller.ARCHIVE_SIZE_BYTES) {
                                                                    throw new IllegalArgumentException("حجم حزمة MLC أكبر من الحجم المعتمد");
                                                                }
                                                                buffer2 = buffer3;
                                                                digest.update(buffer2, 0, count2);
                                                                output2.write(buffer2, 0, count2);
                                                                requiredSpace = requiredSpace2;
                                                            } catch (Throwable th7) {
                                                                th2 = th7;
                                                            }
                                                        } catch (Throwable th8) {
                                                            th2 = th8;
                                                        }
                                                    } else {
                                                        try {
                                                            Unit unit = Unit.INSTANCE;
                                                            Throwable th9 = null;
                                                            try {
                                                                CloseableKt.closeFinally(bufferedOutputStream2, null);
                                                                Unit unit2 = Unit.INSTANCE;
                                                                CloseableKt.closeFinally(inputStream, null);
                                                                if (copied.element != MlcReviewerModelInstaller.ARCHIVE_SIZE_BYTES) {
                                                                    throw new IllegalArgumentException("حجم حزمة MLC غير مطابق؛ المتوقع 351519788 بايت");
                                                                }
                                                                byte[] bArrDigest = digest.digest();
                                                                Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                                                                String actualHash = ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.aiquantx.modelmanager.MlcReviewerModelInstaller$importModel$2$$ExternalSyntheticLambda0
                                                                    @Override // kotlin.jvm.functions.Function1
                                                                    public final Object invoke(Object obj) {
                                                                        return MlcReviewerModelInstaller.AnonymousClass2.invokeSuspend$lambda$2(((Byte) obj).byteValue());
                                                                    }
                                                                }, 30, (Object) null);
                                                                if (!StringsKt.equals(actualHash, MlcReviewerModelInstaller.ARCHIVE_SHA256, true)) {
                                                                    throw new SecurityException("فشلت مطابقة SHA-256 لحزمة MLC");
                                                                }
                                                                FilesKt.deleteRecursively(staging3);
                                                                if (!staging3.mkdirs()) {
                                                                    throw new IllegalStateException("تعذر إنشاء مجلد الاستيراد المؤقت");
                                                                }
                                                                int entries = 0;
                                                                long unpacked = 0;
                                                                ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(tempArchive)));
                                                                try {
                                                                    ZipInputStream zip = zipInputStream;
                                                                    while (true) {
                                                                        ZipEntry entry = zip.getNextEntry();
                                                                        if (entry == null) {
                                                                            try {
                                                                                Unit unit3 = Unit.INSTANCE;
                                                                                CloseableKt.closeFinally(zipInputStream, th9);
                                                                                MlcReviewerModelInstaller.INSTANCE.verifyManifest(staging3);
                                                                                if (!MlcReviewerModelInstaller.INSTANCE.isInstalled(staging3)) {
                                                                                    throw new SecurityException("ملفات نموذج Qwen3-0.6B أو إعداداته غير مكتملة");
                                                                                }
                                                                                FilesKt.deleteRecursively(backup);
                                                                                if (anonymousClass2.$destination.exists() && !anonymousClass2.$destination.renameTo(backup)) {
                                                                                    throw new IllegalStateException("تعذر حفظ النسخة السابقة قبل الاستبدال");
                                                                                }
                                                                                if (!staging3.renameTo(anonymousClass2.$destination)) {
                                                                                    if (backup.exists()) {
                                                                                        backup.renameTo(anonymousClass2.$destination);
                                                                                    }
                                                                                    throw new IllegalStateException("تعذر تثبيت حزمة MLC بعد التحقق");
                                                                                }
                                                                                FilesKt.deleteRecursively(backup);
                                                                                RuntimeResult.Success success = new RuntimeResult.Success("تم استيراد حزمة Qwen3-0.6B لمحرك MLC والتحقق من ملفاتها", new RuntimeMetrics(null, null, null, null, 15, null));
                                                                                tempArchive.delete();
                                                                                return success;
                                                                            } catch (Throwable th10) {
                                                                                th3 = th10;
                                                                            }
                                                                        } else {
                                                                            entries++;
                                                                            if (entries > 24) {
                                                                                throw new SecurityException("حزمة MLC تحتوي على ملفات أكثر من المتوقع");
                                                                            }
                                                                            String name = entry.getName();
                                                                            Intrinsics.checkNotNull(name);
                                                                            MessageDigest digest2 = digest;
                                                                            File tempArchive2 = tempArchive;
                                                                            File backup2 = backup;
                                                                            try {
                                                                                if (StringsKt.startsWith$default(name, "Qwen3-0.6B-q4f16_1-MLC/", false, 2, (Object) null) && !StringsKt.startsWith$default(name, "/", false, 2, (Object) null)) {
                                                                                    String actualHash2 = actualHash;
                                                                                    try {
                                                                                        if (!StringsKt.contains$default((CharSequence) name, AbstractJsonLexerKt.STRING_ESC, false, 2, (Object) null)) {
                                                                                            try {
                                                                                                Iterable $this$any$iv = StringsKt.split$default((CharSequence) name, new char[]{'/'}, false, 0, 6, (Object) null);
                                                                                                if ($this$any$iv instanceof Collection) {
                                                                                                    try {
                                                                                                        if (((Collection) $this$any$iv).isEmpty()) {
                                                                                                            z = false;
                                                                                                        }
                                                                                                        if (!z) {
                                                                                                            relative = StringsKt.removePrefix(name, (CharSequence) "Qwen3-0.6B-q4f16_1-MLC/");
                                                                                                            if (!StringsKt.isBlank(relative)) {
                                                                                                                throw new SecurityException("اسم ملف فارغ داخل حزمة MLC");
                                                                                                            }
                                                                                                            outputFile = new File(staging3, relative).getCanonicalFile();
                                                                                                            rootPath = staging3.getCanonicalPath() + File.separator;
                                                                                                            path = outputFile.getPath();
                                                                                                            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                                                                                                            if (StringsKt.startsWith$default(path, rootPath, false, 2, (Object) null)) {
                                                                                                                throw new SecurityException("محاولة خروج من مجلد الاستيراد");
                                                                                                            }
                                                                                                            if (entry.isDirectory()) {
                                                                                                                if (!outputFile.mkdirs() && !outputFile.isDirectory()) {
                                                                                                                    throw new IllegalStateException("تعذر إنشاء مجلد داخلي");
                                                                                                                }
                                                                                                                staging = staging3;
                                                                                                                th5 = null;
                                                                                                            } else {
                                                                                                                parentFile = outputFile.getParentFile();
                                                                                                                if (parentFile != null) {
                                                                                                                    Boxing.boxBoolean(parentFile.mkdirs());
                                                                                                                }
                                                                                                                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(outputFile));
                                                                                                                try {
                                                                                                                    output = bufferedOutputStream;
                                                                                                                    buffer = new byte[131072];
                                                                                                                    while (true) {
                                                                                                                        count = zip.read(buffer);
                                                                                                                        if (count >= 0) {
                                                                                                                            outputFile2 = outputFile;
                                                                                                                            staging2 = staging3;
                                                                                                                            unpacked += (long) count;
                                                                                                                            if (unpacked <= MlcReviewerModelInstaller.MAX_UNPACKED_BYTES) {
                                                                                                                                throw new SecurityException("الحجم المفكوك يتجاوز الحد المسموح");
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                output.write(buffer, 0, count);
                                                                                                                                staging3 = staging2;
                                                                                                                                outputFile = outputFile2;
                                                                                                                            } catch (Throwable th11) {
                                                                                                                                th4 = th11;
                                                                                                                            }
                                                                                                                            th4 = th11;
                                                                                                                            try {
                                                                                                                                throw th4;
                                                                                                                            } catch (Throwable th12) {
                                                                                                                                CloseableKt.closeFinally(bufferedOutputStream, th4);
                                                                                                                                throw th12;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        staging = staging3;
                                                                                                                        Unit unit4 = Unit.INSTANCE;
                                                                                                                        th5 = null;
                                                                                                                        CloseableKt.closeFinally(bufferedOutputStream, null);
                                                                                                                    }
                                                                                                                } catch (Throwable th13) {
                                                                                                                    th4 = th13;
                                                                                                                }
                                                                                                            }
                                                                                                            try {
                                                                                                                zip.closeEntry();
                                                                                                                anonymousClass2 = this;
                                                                                                                th9 = th5;
                                                                                                                tempArchive = tempArchive2;
                                                                                                                backup = backup2;
                                                                                                                digest = digest2;
                                                                                                                actualHash = actualHash2;
                                                                                                                staging3 = staging;
                                                                                                            } catch (Throwable th14) {
                                                                                                                th = th14;
                                                                                                                th3 = th;
                                                                                                                throw th3;
                                                                                                            }
                                                                                                        }
                                                                                                    } catch (Throwable th15) {
                                                                                                        th3 = th15;
                                                                                                    }
                                                                                                }
                                                                                                Iterator it = $this$any$iv.iterator();
                                                                                                while (true) {
                                                                                                    if (it.hasNext()) {
                                                                                                        Object element$iv = it.next();
                                                                                                        String it2 = (String) element$iv;
                                                                                                        Iterable $this$any$iv2 = $this$any$iv;
                                                                                                        if (Intrinsics.areEqual(it2, "..") || Intrinsics.areEqual(it2, ".")) {
                                                                                                            z = true;
                                                                                                        } else {
                                                                                                            $this$any$iv = $this$any$iv2;
                                                                                                        }
                                                                                                    } else {
                                                                                                        z = false;
                                                                                                    }
                                                                                                }
                                                                                                if (!z) {
                                                                                                    relative = StringsKt.removePrefix(name, (CharSequence) "Qwen3-0.6B-q4f16_1-MLC/");
                                                                                                    if (!StringsKt.isBlank(relative)) {
                                                                                                        throw new SecurityException("اسم ملف فارغ داخل حزمة MLC");
                                                                                                    }
                                                                                                    outputFile = new File(staging3, relative).getCanonicalFile();
                                                                                                    rootPath = staging3.getCanonicalPath() + File.separator;
                                                                                                    path = outputFile.getPath();
                                                                                                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                                                                                                    if (StringsKt.startsWith$default(path, rootPath, false, 2, (Object) null)) {
                                                                                                        throw new SecurityException("محاولة خروج من مجلد الاستيراد");
                                                                                                    }
                                                                                                    if (entry.isDirectory()) {
                                                                                                        if (!outputFile.mkdirs()) {
                                                                                                            throw new IllegalStateException("تعذر إنشاء مجلد داخلي");
                                                                                                        }
                                                                                                        staging = staging3;
                                                                                                        th5 = null;
                                                                                                    } else {
                                                                                                        parentFile = outputFile.getParentFile();
                                                                                                        if (parentFile != null) {
                                                                                                            Boxing.boxBoolean(parentFile.mkdirs());
                                                                                                        }
                                                                                                        bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(outputFile));
                                                                                                        output = bufferedOutputStream;
                                                                                                        buffer = new byte[131072];
                                                                                                        while (true) {
                                                                                                            count = zip.read(buffer);
                                                                                                            if (count >= 0) {
                                                                                                                outputFile2 = outputFile;
                                                                                                                staging2 = staging3;
                                                                                                                unpacked += (long) count;
                                                                                                                if (unpacked <= MlcReviewerModelInstaller.MAX_UNPACKED_BYTES) {
                                                                                                                    throw new SecurityException("الحجم المفكوك يتجاوز الحد المسموح");
                                                                                                                }
                                                                                                                output.write(buffer, 0, count);
                                                                                                                staging3 = staging2;
                                                                                                                outputFile = outputFile2;
                                                                                                                th4 = th11;
                                                                                                                throw th4;
                                                                                                            }
                                                                                                            staging = staging3;
                                                                                                            Unit unit5 = Unit.INSTANCE;
                                                                                                            th5 = null;
                                                                                                            CloseableKt.closeFinally(bufferedOutputStream, null);
                                                                                                        }
                                                                                                    }
                                                                                                    zip.closeEntry();
                                                                                                    anonymousClass2 = this;
                                                                                                    th9 = th5;
                                                                                                    tempArchive = tempArchive2;
                                                                                                    backup = backup2;
                                                                                                    digest = digest2;
                                                                                                    actualHash = actualHash2;
                                                                                                    staging3 = staging;
                                                                                                }
                                                                                            } catch (Throwable th16) {
                                                                                                th = th16;
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th17) {
                                                                                        th3 = th17;
                                                                                    }
                                                                                }
                                                                                throw new SecurityException("مسار غير آمن داخل حزمة MLC");
                                                                            } catch (Throwable th18) {
                                                                                th3 = th18;
                                                                            }
                                                                        }
                                                                        try {
                                                                            throw th3;
                                                                        } catch (Throwable th19) {
                                                                            CloseableKt.closeFinally(zipInputStream, th3);
                                                                            throw th19;
                                                                        }
                                                                    }
                                                                    throw new SecurityException("مسار غير آمن داخل حزمة MLC");
                                                                } catch (Throwable th20) {
                                                                    th3 = th20;
                                                                }
                                                            } catch (Throwable th21) {
                                                                th = th21;
                                                                try {
                                                                    throw th;
                                                                } catch (Throwable th22) {
                                                                    CloseableKt.closeFinally(inputStream, th);
                                                                    throw th22;
                                                                }
                                                            }
                                                        } catch (Throwable th23) {
                                                            th2 = th23;
                                                            throw th2;
                                                        }
                                                    }
                                                } catch (Throwable th24) {
                                                    th2 = th24;
                                                }
                                                try {
                                                    throw th2;
                                                } catch (Throwable th25) {
                                                    try {
                                                        CloseableKt.closeFinally(bufferedOutputStream2, th2);
                                                        throw th25;
                                                    } catch (Throwable th26) {
                                                        th = th26;
                                                        throw th;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th27) {
                                            th2 = th27;
                                        }
                                    } catch (Throwable th28) {
                                        th2 = th28;
                                    }
                                } catch (Throwable th29) {
                                    th = th29;
                                }
                            } catch (CancellationException cancelled2) {
                                throw cancelled2;
                            } catch (Exception e2) {
                                failure = e2;
                                FilesKt.deleteRecursively(staging3);
                                message = failure.getMessage();
                                if (message == null) {
                                    message = "فشل استيراد حزمة MLC";
                                }
                                RuntimeResult.Failure failure4 = new RuntimeResult.Failure("MLC_IMPORT_FAILED", message);
                                tempArchive.delete();
                                return failure4;
                            }
                        } catch (Throwable th30) {
                            cancelled = th30;
                        }
                    } catch (CancellationException cancelled3) {
                        throw cancelled3;
                    } catch (Exception e3) {
                        failure = e3;
                    } catch (Throwable th31) {
                        cancelled = th31;
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        static final CharSequence invokeSuspend$lambda$2(byte it) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    public final Object importModel(Context context, Uri uri, File destination, Continuation<? super RuntimeResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, destination, uri, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:92:0x0202  */
    public final boolean isInstalled(File directory) {
        Object objM8382constructorimpl;
        Boolean boolValueOf;
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(directory, "directory");
        boolean z4 = false;
        try {
            Result.Companion companion = Result.INSTANCE;
            MlcReviewerModelInstaller mlcReviewerModelInstaller = this;
            File configFile = new File(directory, "mlc-chat-config.json");
            Iterable requiredFiles = CollectionsKt.listOf((Object[]) new String[]{"tensor-cache.json", "ndarray-cache.json", "tokenizer.json", "tokenizer_config.json", "vocab.json", "merges.txt"});
            if (configFile.isFile()) {
                Iterable $this$any$iv = requiredFiles;
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z2 = false;
                            break;
                        }
                        Object element$iv = it.next();
                        if (!new File(directory, (String) element$iv).isFile()) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
                if (!z2) {
                    JSONObject config = new JSONObject(FilesKt.readText$default(configFile, null, 1, null));
                    JSONObject modelConfig = config.optJSONObject("model_config");
                    if (modelConfig == null || !Intrinsics.areEqual(config.optString("model_type"), "qwen3") || !Intrinsics.areEqual(config.optString("quantization"), "q4f16_1") || config.optInt("context_window_size") != 2048 || config.optInt("prefill_chunk_size") != 128 || modelConfig.optInt("context_window_size") != 2048 || modelConfig.optInt("prefill_chunk_size") != 128 || modelConfig.optInt("max_batch_size") != 1) {
                        z = z4;
                        objM8382constructorimpl = Result.m8382constructorimpl(Boolean.valueOf(z));
                        boolValueOf = Boolean.valueOf(z4);
                        if (Result.m8388isFailureimpl(objM8382constructorimpl)) {
                            objM8382constructorimpl = boolValueOf;
                        }
                        return ((Boolean) objM8382constructorimpl).booleanValue();
                    }
                    Iterable $this$map$iv = new IntRange(0, 8);
                    int $i$f$map = 0;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    Iterator<Integer> it2 = $this$map$iv.iterator();
                    while (it2.hasNext()) {
                        int item$iv$iv = ((IntIterator) it2).nextInt();
                        z4 = z4;
                        try {
                            destination$iv$iv.add(new File(directory, "params_shard_" + item$iv$iv + ".bin"));
                            $i$f$map = $i$f$map;
                            z4 = z4;
                            $this$map$iv = $this$map$iv;
                        } catch (Throwable th) {
                            th = th;
                        }
                    }
                    z4 = z4;
                    Iterable shards = (List) destination$iv$iv;
                    Iterable $this$all$iv = shards;
                    if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                        Iterator it3 = $this$all$iv.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z3 = true;
                                break;
                            }
                            Object element$iv2 = it3.next();
                            File it4 = (File) element$iv2;
                            if (!((!it4.isFile() || it4.length() <= 10000000) ? z4 : true)) {
                                z3 = z4;
                                break;
                            }
                        }
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        Iterator it5 = SequencesKt.filter(FilesKt.walkTopDown(directory), new Function1() { // from class: com.aiquantx.modelmanager.MlcReviewerModelInstaller$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(MlcReviewerModelInstaller.isInstalled$lambda$5$lambda$3((File) obj));
                            }
                        }).iterator();
                        long length = 0;
                        while (it5.hasNext()) {
                            length += ((File) it5.next()).length();
                        }
                        if ((330000000 > length || length >= 360000001) ? z4 : true) {
                            z = true;
                        } else {
                            z = z4;
                        }
                    } else {
                        z = z4;
                    }
                    objM8382constructorimpl = Result.m8382constructorimpl(Boolean.valueOf(z));
                    boolValueOf = Boolean.valueOf(z4);
                    if (Result.m8388isFailureimpl(objM8382constructorimpl)) {
                        objM8382constructorimpl = boolValueOf;
                    }
                    return ((Boolean) objM8382constructorimpl).booleanValue();
                }
                Result.Companion companion2 = Result.INSTANCE;
                objM8382constructorimpl = Result.m8382constructorimpl(ResultKt.createFailure(th));
                boolValueOf = Boolean.valueOf(z4);
                if (Result.m8388isFailureimpl(objM8382constructorimpl)) {
                    objM8382constructorimpl = boolValueOf;
                }
                return ((Boolean) objM8382constructorimpl).booleanValue();
            }
            z = z4;
            objM8382constructorimpl = Result.m8382constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th2) {
            th = th2;
            z4 = z4;
        }
        boolValueOf = Boolean.valueOf(z4);
        if (Result.m8388isFailureimpl(objM8382constructorimpl)) {
            objM8382constructorimpl = boolValueOf;
        }
        return ((Boolean) objM8382constructorimpl).booleanValue();
    }

    static final boolean isInstalled$lambda$5$lambda$3(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void verifyManifest(File directory) throws NoSuchAlgorithmException {
        File manifest = new File(directory, "SHA256SUMS");
        if (!manifest.isFile()) {
            throw new SecurityException("ملف بصمات الحزمة مفقود");
        }
        int i = 1;
        Iterable $this$filter$iv = FilesKt.readLines$default(manifest, null, 1, null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List<String> lines = (List) destination$iv$iv;
        if (lines.size() != 17) {
            throw new SecurityException("عدد بصمات ملفات الحزمة غير صحيح");
        }
        for (String line : lines) {
            List<String> listSplit = new Regex("\\s+").split(StringsKt.trim((CharSequence) line).toString(), 2);
            if (listSplit.size() == 2) {
                if (new Regex("[0-9a-fA-F]{64}").matches(listSplit.get(0))) {
                    String name = StringsKt.trim((CharSequence) listSplit.get(i)).toString();
                    if (!StringsKt.contains$default((CharSequence) name, '/', false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) name, AbstractJsonLexerKt.STRING_ESC, false, 2, (Object) null) && !Intrinsics.areEqual(name, ".") && !Intrinsics.areEqual(name, "..")) {
                        File file = new File(directory, name);
                        if (!file.isFile()) {
                            throw new SecurityException("ملف مفقود من الحزمة: " + name);
                        }
                        MessageDigest digest = MessageDigest.getInstance("SHA-256");
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            FileInputStream stream = fileInputStream;
                            byte[] buffer = new byte[131072];
                            while (true) {
                                int count = stream.read(buffer);
                                if (count < 0) {
                                    break;
                                } else {
                                    digest.update(buffer, 0, count);
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileInputStream, null);
                            byte[] bArrDigest = digest.digest();
                            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                            String actual = ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.aiquantx.modelmanager.MlcReviewerModelInstaller$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return MlcReviewerModelInstaller.verifyManifest$lambda$8(((Byte) obj).byteValue());
                                }
                            }, 30, (Object) null);
                            if (!StringsKt.equals(actual, listSplit.get(0), true)) {
                                throw new SecurityException("فشلت بصمة الملف: " + name);
                            }
                            i = 1;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(fileInputStream, th);
                                throw th2;
                            }
                        }
                    } else {
                        throw new SecurityException("اسم ملف غير آمن في قائمة البصمات");
                    }
                }
            }
            throw new SecurityException("تنسيق بصمة ملف غير صالح");
        }
    }

    static final CharSequence verifyManifest$lambda$8(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
