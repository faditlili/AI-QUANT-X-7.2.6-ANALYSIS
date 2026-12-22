package com.aiquantx.diagnostics;

import android.content.Context;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RuntimeDiagnostics.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J \u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/aiquantx/diagnostics/RuntimeDiagnostics;", "", "<init>", "()V", "logger", "Lcom/aiquantx/diagnostics/LocalDiagnosticsLog;", "initialize", "", "context", "Landroid/content/Context;", "record", "level", "", "component", NotificationCompat.CATEGORY_EVENT, "diagnostics"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class RuntimeDiagnostics {
    public static final RuntimeDiagnostics INSTANCE = new RuntimeDiagnostics();
    private static volatile LocalDiagnosticsLog logger;

    private RuntimeDiagnostics() {
    }

    @JvmStatic
    public static final void initialize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        logger = new LocalDiagnosticsLog(applicationContext);
        record("INFO", "diagnostics", "diagnostics_initialized");
    }

    @JvmStatic
    public static final void record(String level, String component, String event) {
        Object objM8382constructorimpl;
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(event, "event");
        LocalDiagnosticsLog target = logger;
        if (target == null) {
            return;
        }
        RuntimeDiagnostics runtimeDiagnostics = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            String upperCase = level.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            objM8382constructorimpl = Result.m8382constructorimpl(LocalDiagnosticsLog.Level.valueOf(upperCase));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8382constructorimpl = Result.m8382constructorimpl(ResultKt.createFailure(th));
        }
        LocalDiagnosticsLog.Level level2 = LocalDiagnosticsLog.Level.INFO;
        if (Result.m8388isFailureimpl(objM8382constructorimpl)) {
            objM8382constructorimpl = level2;
        }
        LocalDiagnosticsLog.Level parsed = (LocalDiagnosticsLog.Level) objM8382constructorimpl;
        RuntimeDiagnostics runtimeDiagnostics2 = INSTANCE;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            target.record(parsed, component, event);
            Result.m8382constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m8382constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
