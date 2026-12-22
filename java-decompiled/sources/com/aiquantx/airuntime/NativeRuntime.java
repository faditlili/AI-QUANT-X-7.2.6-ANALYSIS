package com.aiquantx.airuntime;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NativeRuntime.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0086 J)\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0086 J)\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086 J\t\u0010\u0013\u001a\u00020\u0014H\u0086 J\t\u0010\u0015\u001a\u00020\u0014H\u0086 J\t\u0010\u0016\u001a\u00020\u0017H\u0086 J\t\u0010\u0018\u001a\u00020\u0017H\u0086 ¨\u0006\u001b"}, d2 = {"Lcom/aiquantx/airuntime/NativeRuntime;", "", "<init>", "()V", "nativeRuntimeVersion", "", "nativeLoadModel", "path", "modelId", "contextTokens", "", "threads", "nativeGenerateStream", "prompt", "maxTokens", "temperature", "", "callback", "Lcom/aiquantx/airuntime/NativeRuntime$TokenCallback;", "nativeResetCancelFlag", "", "nativeCancelGeneration", "nativeUnloadModel", "", "nativeIsLoaded", "TokenCallback", "Companion", "ai-runtime"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class NativeRuntime {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final boolean libraryAvailable;

    /* JADX INFO: compiled from: NativeRuntime.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/aiquantx/airuntime/NativeRuntime$TokenCallback;", "", "onToken", "", "token", "", "ai-runtime"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public interface TokenCallback {
        void onToken(String token);
    }

    public final native void nativeCancelGeneration();

    public final native String nativeGenerateStream(String prompt, int maxTokens, float temperature, TokenCallback callback);

    public final native boolean nativeIsLoaded();

    public final native String nativeLoadModel(String path, String modelId, int contextTokens, int threads);

    public final native void nativeResetCancelFlag();

    public final native String nativeRuntimeVersion();

    public final native boolean nativeUnloadModel();

    /* JADX INFO: compiled from: NativeRuntime.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/aiquantx/airuntime/NativeRuntime$Companion;", "", "<init>", "()V", "libraryAvailable", "", "getLibraryAvailable", "()Z", "ai-runtime"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean getLibraryAvailable() {
            return NativeRuntime.libraryAvailable;
        }
    }

    static {
        boolean z;
        try {
            System.loadLibrary("aiquantx_runtime");
            z = true;
        } catch (UnsatisfiedLinkError e) {
            z = false;
        }
        libraryAvailable = z;
    }
}
