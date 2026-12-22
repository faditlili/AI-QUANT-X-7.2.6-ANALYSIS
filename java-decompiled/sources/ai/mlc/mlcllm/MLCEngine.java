package ai.mlc.mlcllm;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MLCEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010\u0016\u001a\u00020\u0012J\u0006\u0010\u0017\u001a\u00020\u0012J\u0006\u0010\u0018\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lai/mlc/mlcllm/MLCEngine;", "", "<init>", "()V", "state", "Lai/mlc/mlcllm/EngineState;", "jsonFFIEngine", "Lai/mlc/mlcllm/JSONFFIEngine;", "chat", "Lai/mlc/mlcllm/Chat;", "getChat", "()Lai/mlc/mlcllm/Chat;", "threads", "", "Lai/mlc/mlcllm/BackgroundWorker;", "terminated", "", "reload", "", "modelPath", "", "modelLib", "reset", "unload", "terminate", "abort", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class MLCEngine {
    private volatile boolean terminated;
    private final List<BackgroundWorker> threads = new ArrayList();
    private final EngineState state = new EngineState();
    private final JSONFFIEngine jsonFFIEngine = new JSONFFIEngine();
    private final Chat chat = new Chat(this.jsonFFIEngine, this.state);

    public MLCEngine() {
        this.jsonFFIEngine.initBackgroundEngine(new JSONFFIEngine.KotlinFunction() { // from class: ai.mlc.mlcllm.MLCEngine$$ExternalSyntheticLambda0
            @Override // ai.mlc.mlcllm.JSONFFIEngine.KotlinFunction
            public final void invoke(String str) {
                this.f$0.state.streamCallback(str);
            }
        });
        BackgroundWorker backgroundWorker = new BackgroundWorker(new Function0() { // from class: ai.mlc.mlcllm.MLCEngine$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MLCEngine._init_$lambda$1(this.f$0);
            }
        });
        BackgroundWorker backgroundStreamBackWorker = new BackgroundWorker(new Function0() { // from class: ai.mlc.mlcllm.MLCEngine$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MLCEngine._init_$lambda$2(this.f$0);
            }
        });
        this.threads.add(backgroundWorker);
        this.threads.add(backgroundStreamBackWorker);
        backgroundWorker.start();
        backgroundStreamBackWorker.start();
    }

    public final Chat getChat() {
        return this.chat;
    }

    static final Unit _init_$lambda$1(MLCEngine this$0) {
        Thread.currentThread().setPriority(5);
        this$0.jsonFFIEngine.runBackgroundLoop();
        return Unit.INSTANCE;
    }

    static final Unit _init_$lambda$2(MLCEngine this$0) {
        this$0.jsonFFIEngine.runBackgroundStreamBackLoop();
        return Unit.INSTANCE;
    }

    public final void reload(String modelPath, String modelLib) {
        Intrinsics.checkNotNullParameter(modelPath, "modelPath");
        Intrinsics.checkNotNullParameter(modelLib, "modelLib");
        String engineConfig = "\n            {\n                \"model\": \"" + modelPath + "\",\n                \"model_lib\": \"system://" + modelLib + "\",\n                \"mode\": \"interactive\"\n            }\n        ";
        this.jsonFFIEngine.reload(engineConfig);
    }

    public final void reset() {
        this.jsonFFIEngine.reset();
    }

    public final void unload() {
        if (this.terminated) {
            throw new IllegalStateException("MLC background workers have been terminated".toString());
        }
        this.jsonFFIEngine.unload();
    }

    public final synchronized void terminate() {
        if (this.terminated) {
            return;
        }
        this.terminated = true;
        this.jsonFFIEngine.exitBackgroundLoop();
        Iterable $this$forEach$iv = this.threads;
        for (Object element$iv : $this$forEach$iv) {
            BackgroundWorker it = (BackgroundWorker) element$iv;
            it.join();
        }
    }

    public final void abort() {
        if (!this.terminated) {
            this.jsonFFIEngine.abort();
        }
    }
}
