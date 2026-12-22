package com.aiquantx.diagnostics;

import android.content.Context;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LocalDiagnosticsLog.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0002\u0018\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u0010\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/aiquantx/diagnostics/LocalDiagnosticsLog;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "directory", "Ljava/io/File;", "logFile", "timestamp", "Ljava/text/SimpleDateFormat;", "maxBytes", "", "record", "", "level", "Lcom/aiquantx/diagnostics/LocalDiagnosticsLog$Level;", "component", "", NotificationCompat.CATEGORY_EVENT, "readRecent", "maxCharacters", "", "clear", "Level", "Companion", "diagnostics"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class LocalDiagnosticsLog {
    private static final Object processLock = new Object();
    private final File directory;
    private final File logFile;
    private final long maxBytes;
    private final SimpleDateFormat timestamp;

    /* JADX INFO: compiled from: LocalDiagnosticsLog.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/aiquantx/diagnostics/LocalDiagnosticsLog$Level;", "", "<init>", "(Ljava/lang/String;I)V", "DEBUG", "INFO", "WARN", "ERROR", "diagnostics"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public enum Level {
        DEBUG,
        INFO,
        WARN,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Level> getEntries() {
            return $ENTRIES;
        }
    }

    public LocalDiagnosticsLog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File $this$directory_u24lambda_u240 = new File(context.getFilesDir(), "diagnostics");
        $this$directory_u24lambda_u240.mkdirs();
        this.directory = $this$directory_u24lambda_u240;
        this.logFile = new File(this.directory, "application.log");
        this.timestamp = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
        this.maxBytes = 1048576L;
    }

    public final void record(Level level, String component, String event) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!new Regex("[A-Za-z0-9_.-]{1,48}").matches(component)) {
            throw new IllegalArgumentException("Invalid component name".toString());
        }
        String safeEvent = StringsKt.take(new Regex("[\\r\\n\\t]").replace(event, " "), 240);
        synchronized (processLock) {
            if (this.logFile.length() >= this.maxBytes) {
                File previous = new File(this.directory, "application.previous.log");
                if (previous.exists()) {
                    previous.delete();
                }
                if (this.logFile.exists() && !this.logFile.renameTo(previous)) {
                    throw new IllegalStateException("Could not rotate diagnostics log".toString());
                }
            }
            FilesKt.appendText(this.logFile, this.timestamp.format(new Date()) + " " + level.name() + " [" + component + "] " + safeEvent + "\n", Charsets.UTF_8);
            Unit unit = Unit.INSTANCE;
        }
    }

    public static /* synthetic */ String readRecent$default(LocalDiagnosticsLog localDiagnosticsLog, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 24000;
        }
        return localDiagnosticsLog.readRecent(i);
    }

    public final String readRecent(int maxCharacters) {
        String strTakeLast;
        boolean z = false;
        if (1 <= maxCharacters && maxCharacters < 100001) {
            z = true;
        }
        if (!z) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        synchronized (processLock) {
            File it = new File(this.directory, "application.previous.log");
            if (!it.isFile()) {
                it = null;
            }
            String previous = it != null ? FilesKt.readText(it, Charsets.UTF_8) : null;
            if (previous == null) {
                previous = "";
            }
            File it2 = this.logFile;
            if (!it2.isFile()) {
                it2 = null;
            }
            String current = it2 != null ? FilesKt.readText(it2, Charsets.UTF_8) : null;
            if (current == null) {
                current = "";
            }
            strTakeLast = StringsKt.takeLast(previous + current, maxCharacters);
        }
        return strTakeLast;
    }

    public final void clear() {
        synchronized (processLock) {
            this.logFile.delete();
            new File(this.directory, "application.previous.log").delete();
        }
    }
}
