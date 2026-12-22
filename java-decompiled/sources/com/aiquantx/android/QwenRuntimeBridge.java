package com.aiquantx.android;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.core.RuntimeResult;
import com.aiquantx.modelmanager.DualModelStatus;
import com.aiquantx.modelmanager.ModelSessionController;
import com.aiquantx.modelmanager.QwenRuntimeProvider;
import com.chaquo.python.internal.Common;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: QwenRuntimeBridge.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\b\u001a\u00020\u0007H\u0007J\b\u0010\t\u001a\u00020\u0007H\u0007J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0007H\u0007J \u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0007H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0007H\u0007J,\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0002¨\u0006\u0015"}, d2 = {"Lcom/aiquantx/android/QwenRuntimeBridge;", "", "<init>", "()V", "isModelLoaded", "", "modelState", "", "reviewerState", "runtimeVersion", "generate", "prompt", "maxTokens", "", "registerBackgroundRequest", "requestId", "generateBackground", "cancelBackgroundGeneration", "", "generateInternal", "background", Common.ASSET_APP}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class QwenRuntimeBridge {
    public static final int $stable = 0;
    public static final QwenRuntimeBridge INSTANCE = new QwenRuntimeBridge();

    private QwenRuntimeBridge() {
    }

    @JvmStatic
    public static final boolean isModelLoaded() {
        Object objM8382constructorimpl;
        QwenRuntimeBridge qwenRuntimeBridge = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM8382constructorimpl = Result.m8382constructorimpl(Boolean.valueOf(QwenRuntimeProvider.INSTANCE.controller().isRuntimeLoaded()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8382constructorimpl = Result.m8382constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8388isFailureimpl(objM8382constructorimpl)) {
            objM8382constructorimpl = false;
        }
        return ((Boolean) objM8382constructorimpl).booleanValue();
    }

    @JvmStatic
    public static final String modelState() {
        Object objM8382constructorimpl;
        QwenRuntimeBridge qwenRuntimeBridge = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM8382constructorimpl = Result.m8382constructorimpl(QwenRuntimeProvider.INSTANCE.controller().getState().getValue().getState().name());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8382constructorimpl = Result.m8382constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8388isFailureimpl(objM8382constructorimpl)) {
            objM8382constructorimpl = "ERROR";
        }
        return (String) objM8382constructorimpl;
    }

    @JvmStatic
    public static final String reviewerState() {
        return DualModelStatus.INSTANCE.state();
    }

    @JvmStatic
    public static final String runtimeVersion() {
        return "llama.cpp / local multi-model CPU runtime";
    }

    @JvmStatic
    public static final String generate(String prompt, int maxTokens) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        return generateInternal$default(INSTANCE, prompt, maxTokens, false, null, 8, null);
    }

    @JvmStatic
    public static final boolean registerBackgroundRequest(String requestId) {
        Object objM8382constructorimpl;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        QwenRuntimeBridge qwenRuntimeBridge = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM8382constructorimpl = Result.m8382constructorimpl(Boolean.valueOf(QwenRuntimeProvider.INSTANCE.controller().registerBackgroundRequest(requestId)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8382constructorimpl = Result.m8382constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8388isFailureimpl(objM8382constructorimpl)) {
            objM8382constructorimpl = false;
        }
        return ((Boolean) objM8382constructorimpl).booleanValue();
    }

    @JvmStatic
    public static final String generateBackground(String prompt, int maxTokens, String requestId) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        return INSTANCE.generateInternal(prompt, maxTokens, true, requestId);
    }

    @JvmStatic
    public static final void cancelBackgroundGeneration(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        QwenRuntimeBridge qwenRuntimeBridge = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            QwenRuntimeProvider.INSTANCE.controller().cancelBackgroundGeneration(requestId);
            Result.m8382constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m8382constructorimpl(ResultKt.createFailure(th));
        }
    }

    static /* synthetic */ String generateInternal$default(QwenRuntimeBridge qwenRuntimeBridge, String str, int i, boolean z, String str2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        return qwenRuntimeBridge.generateInternal(str, i, z, str2);
    }

    private final String generateInternal(String prompt, int maxTokens, boolean background, String requestId) throws JSONException {
        String string;
        try {
            ModelSessionController controller = QwenRuntimeProvider.INSTANCE.controller();
            RuntimeResult result = (RuntimeResult) BuildersKt__BuildersKt.runBlocking$default(null, new QwenRuntimeBridge$generateInternal$result$1(background, controller, prompt, maxTokens, requestId, null), 1, null);
            if (result instanceof RuntimeResult.Success) {
                string = new JSONObject().put("ok", true).put("text", ((RuntimeResult.Success) result).getText()).toString();
            } else if (result instanceof RuntimeResult.Failure) {
                string = new JSONObject().put("ok", false).put("code", ((RuntimeResult.Failure) result).getCode()).put("error", ((RuntimeResult.Failure) result).getMessage()).toString();
            } else {
                throw new NoWhenBranchMatchedException();
            }
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception failure) {
            JSONObject jSONObjectPut = new JSONObject().put("ok", false).put("code", "BRIDGE_EXCEPTION");
            String message = failure.getMessage();
            if (message == null) {
                message = "Qwen generation failed";
            }
            String string2 = jSONObjectPut.put("error", message).toString();
            Intrinsics.checkNotNull(string2);
            return string2;
        }
    }
}
