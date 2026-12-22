package ai.mlc.mlcllm;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: compiled from: MLCEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rJþ\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u00192\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\b\b\u0002\u0010 \u001a\u00020\u00172\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00142\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u000f2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)H\u0086@¢\u0006\u0002\u0010*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lai/mlc/mlcllm/Completions;", "", "jsonFFIEngine", "Lai/mlc/mlcllm/JSONFFIEngine;", "state", "Lai/mlc/mlcllm/EngineState;", "<init>", "(Lai/mlc/mlcllm/JSONFFIEngine;Lai/mlc/mlcllm/EngineState;)V", "create", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionStreamResponse;", "request", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRequest;", "(Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "messages", "", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessage;", "model", "", "frequency_penalty", "", "presence_penalty", "logprobs", "", "top_logprobs", "", "logit_bias", "", "max_tokens", "n", "seed", "stop", "stream", "stream_options", "Lai/mlc/mlcllm/OpenAIProtocol$StreamOptions;", "temperature", "top_p", "tools", "Lai/mlc/mlcllm/OpenAIProtocol$ChatTool;", "user", "response_format", "Lai/mlc/mlcllm/OpenAIProtocol$ResponseFormat;", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;ZILjava/util/Map;Ljava/lang/Integer;ILjava/lang/Integer;Ljava/util/List;ZLai/mlc/mlcllm/OpenAIProtocol$StreamOptions;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/String;Lai/mlc/mlcllm/OpenAIProtocol$ResponseFormat;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class Completions {
    private final JSONFFIEngine jsonFFIEngine;
    private final EngineState state;

    public Completions(JSONFFIEngine jsonFFIEngine, EngineState state) {
        Intrinsics.checkNotNullParameter(jsonFFIEngine, "jsonFFIEngine");
        Intrinsics.checkNotNullParameter(state, "state");
        this.jsonFFIEngine = jsonFFIEngine;
        this.state = state;
    }

    public final Object create(OpenAIProtocol.ChatCompletionRequest request, Continuation<? super ReceiveChannel<OpenAIProtocol.ChatCompletionStreamResponse>> continuation) {
        return this.state.chatCompletion(this.jsonFFIEngine, request, continuation);
    }

    public final Object create(List<OpenAIProtocol.ChatCompletionMessage> list, String model, Float frequency_penalty, Float presence_penalty, boolean logprobs, int top_logprobs, Map<Integer, Float> map, Integer max_tokens, int n, Integer seed, List<String> list2, boolean stream, OpenAIProtocol.StreamOptions stream_options, Float temperature, Float top_p, List<OpenAIProtocol.ChatTool> list3, String user, OpenAIProtocol.ResponseFormat response_format, Continuation<? super ReceiveChannel<OpenAIProtocol.ChatCompletionStreamResponse>> continuation) {
        if (!stream) {
            throw new IllegalArgumentException("Only stream=true is supported in MLCKotlin");
        }
        OpenAIProtocol.ChatCompletionRequest request = new OpenAIProtocol.ChatCompletionRequest(list, model, frequency_penalty, presence_penalty, logprobs, top_logprobs, map, max_tokens, n, seed, list2, stream, stream_options, temperature, top_p, list3, user, response_format);
        return create(request, continuation);
    }
}
