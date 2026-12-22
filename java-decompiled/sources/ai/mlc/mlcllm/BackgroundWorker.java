package ai.mlc.mlcllm;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MLCEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u0004R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lai/mlc/mlcllm/BackgroundWorker;", "", "task", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "worker", "Ljava/lang/Thread;", "start", "join", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class BackgroundWorker {
    private final Function0<Unit> task;
    private volatile Thread worker;

    public BackgroundWorker(Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.task = task;
    }

    public final synchronized void start() {
        if (!(this.worker == null)) {
            throw new IllegalStateException("Background worker has already been started".toString());
        }
        this.worker = ThreadsKt.thread$default(true, false, null, null, 0, new Function0() { // from class: ai.mlc.mlcllm.BackgroundWorker$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BackgroundWorker.start$lambda$1(this.f$0);
            }
        }, 30, null);
    }

    static final Unit start$lambda$1(BackgroundWorker this$0) {
        this$0.task.invoke();
        return Unit.INSTANCE;
    }

    public final void join() throws InterruptedException {
        Thread thread = this.worker;
        if (thread != null) {
            thread.join();
        }
    }
}
