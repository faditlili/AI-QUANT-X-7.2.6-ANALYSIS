package ai.mlc.mlcllm;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: MLCEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lai/mlc/mlcllm/RequestState;", "", "request", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRequest;", "continuation", "Lkotlinx/coroutines/channels/Channel;", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionStreamResponse;", "<init>", "(Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRequest;Lkotlinx/coroutines/channels/Channel;)V", "getRequest", "()Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRequest;", "getContinuation", "()Lkotlinx/coroutines/channels/Channel;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class RequestState {
    private final Channel<OpenAIProtocol.ChatCompletionStreamResponse> continuation;
    private final OpenAIProtocol.ChatCompletionRequest request;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RequestState copy$default(RequestState requestState, OpenAIProtocol.ChatCompletionRequest chatCompletionRequest, Channel channel, int i, Object obj) {
        if ((i & 1) != 0) {
            chatCompletionRequest = requestState.request;
        }
        if ((i & 2) != 0) {
            channel = requestState.continuation;
        }
        return requestState.copy(chatCompletionRequest, channel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OpenAIProtocol.ChatCompletionRequest getRequest() {
        return this.request;
    }

    public final Channel<OpenAIProtocol.ChatCompletionStreamResponse> component2() {
        return this.continuation;
    }

    public final RequestState copy(OpenAIProtocol.ChatCompletionRequest request, Channel<OpenAIProtocol.ChatCompletionStreamResponse> continuation) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        return new RequestState(request, continuation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestState)) {
            return false;
        }
        RequestState requestState = (RequestState) other;
        return Intrinsics.areEqual(this.request, requestState.request) && Intrinsics.areEqual(this.continuation, requestState.continuation);
    }

    public int hashCode() {
        return (this.request.hashCode() * 31) + this.continuation.hashCode();
    }

    public String toString() {
        return "RequestState(request=" + this.request + ", continuation=" + this.continuation + ")";
    }

    public RequestState(OpenAIProtocol.ChatCompletionRequest request, Channel<OpenAIProtocol.ChatCompletionStreamResponse> continuation) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        this.request = request;
        this.continuation = continuation;
    }

    public final OpenAIProtocol.ChatCompletionRequest getRequest() {
        return this.request;
    }

    public final Channel<OpenAIProtocol.ChatCompletionStreamResponse> getContinuation() {
        return this.continuation;
    }
}
