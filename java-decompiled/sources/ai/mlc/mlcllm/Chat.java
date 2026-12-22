package ai.mlc.mlcllm;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MLCEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lai/mlc/mlcllm/Chat;", "", "jsonFFIEngine", "Lai/mlc/mlcllm/JSONFFIEngine;", "state", "Lai/mlc/mlcllm/EngineState;", "<init>", "(Lai/mlc/mlcllm/JSONFFIEngine;Lai/mlc/mlcllm/EngineState;)V", "completions", "Lai/mlc/mlcllm/Completions;", "getCompletions", "()Lai/mlc/mlcllm/Completions;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class Chat {
    private final Completions completions;
    private final JSONFFIEngine jsonFFIEngine;
    private final EngineState state;

    public Chat(JSONFFIEngine jsonFFIEngine, EngineState state) {
        Intrinsics.checkNotNullParameter(jsonFFIEngine, "jsonFFIEngine");
        Intrinsics.checkNotNullParameter(state, "state");
        this.jsonFFIEngine = jsonFFIEngine;
        this.state = state;
        this.completions = new Completions(this.jsonFFIEngine, this.state);
    }

    public final Completions getCompletions() {
        return this.completions;
    }
}
