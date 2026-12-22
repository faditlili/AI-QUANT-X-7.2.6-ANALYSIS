package ai.mlc.mlcllm;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: MLCEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\tR\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lai/mlc/mlcllm/EngineState;", "", "<init>", "()V", "logger", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "requestStateMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lai/mlc/mlcllm/RequestState;", "chatCompletion", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionStreamResponse;", "jsonFFIEngine", "Lai/mlc/mlcllm/JSONFFIEngine;", "request", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRequest;", "(Lai/mlc/mlcllm/JSONFFIEngine;Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "streamCallback", "", "result", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class EngineState {
    private final Logger logger = Logger.getLogger(EngineState.class.getName());
    private final ConcurrentHashMap<String, RequestState> requestStateMap = new ConcurrentHashMap<>();

    static final Unit chatCompletion$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    public final Object chatCompletion(JSONFFIEngine jsonFFIEngine, OpenAIProtocol.ChatCompletionRequest request, Continuation<? super ReceiveChannel<OpenAIProtocol.ChatCompletionStreamResponse>> continuation) {
        Json json = JsonKt.Json$default(null, new Function1() { // from class: ai.mlc.mlcllm.EngineState$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EngineState.chatCompletion$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        json.getSerializersModule();
        String jsonRequest = json.encodeToString(OpenAIProtocol.ChatCompletionRequest.INSTANCE.serializer(), request);
        String requestID = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(requestID, "toString(...)");
        Channel channel = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        this.requestStateMap.put(requestID, new RequestState(request, channel));
        try {
            jsonFFIEngine.chatCompletion(jsonRequest, requestID);
            return channel;
        } catch (Throwable failure) {
            this.requestStateMap.remove(requestID);
            channel.close(failure);
            throw failure;
        }
    }

    static final Unit streamCallback$lambda$1(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final void streamCallback(String result) {
        String str;
        Class<?> cls;
        Class<?> cls2;
        String str2 = null;
        int i = 1;
        Json json = JsonKt.Json$default(null, new Function1() { // from class: ai.mlc.mlcllm.EngineState$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EngineState.streamCallback$lambda$1((JsonBuilder) obj);
            }
        }, 1, null);
        if (result == null) {
            return;
        }
        try {
            json.getSerializersModule();
            Iterable responses = (List) json.decodeFromString(new ArrayListSerializer(OpenAIProtocol.ChatCompletionStreamResponse.INSTANCE.serializer()), result);
            Iterable $this$forEach$iv = responses;
            for (Object element$iv : $this$forEach$iv) {
                OpenAIProtocol.ChatCompletionStreamResponse response = (OpenAIProtocol.ChatCompletionStreamResponse) element$iv;
                RequestState requestState = this.requestStateMap.get(response.getId());
                if (requestState == null) {
                    str = str2;
                } else if (response.getUsage() != null) {
                    OpenAIProtocol.StreamOptions stream_options = requestState.getRequest().getStream_options();
                    int i2 = 0;
                    if (stream_options != null && stream_options.getInclude_usage() == i) {
                        i2 = i;
                    }
                    if (i2 != 0) {
                        Object sendResult = requestState.getContinuation().mo9880trySendJP2dKIU(response);
                        if (ChannelResult.m9903isFailureimpl(sendResult)) {
                            Logger logger = this.logger;
                            Throwable thM9898exceptionOrNullimpl = ChannelResult.m9898exceptionOrNullimpl(sendResult);
                            logger.warning("Failed to send final MLC usage block: " + ((thM9898exceptionOrNullimpl == null || (cls2 = thM9898exceptionOrNullimpl.getClass()) == null) ? str2 : cls2.getSimpleName()));
                        }
                    }
                    str = null;
                    SendChannel.DefaultImpls.close$default(requestState.getContinuation(), null, i, null);
                    this.requestStateMap.remove(response.getId(), requestState);
                } else {
                    str = str2;
                    Object sendResult2 = requestState.getContinuation().mo9880trySendJP2dKIU(response);
                    if (ChannelResult.m9903isFailureimpl(sendResult2)) {
                        Logger logger2 = this.logger;
                        Throwable thM9898exceptionOrNullimpl2 = ChannelResult.m9898exceptionOrNullimpl(sendResult2);
                        logger2.warning("Failed to send MLC stream chunk: " + ((thM9898exceptionOrNullimpl2 == null || (cls = thM9898exceptionOrNullimpl2.getClass()) == null) ? str : cls.getSimpleName()));
                    }
                }
                str2 = str;
                i = 1;
            }
        } catch (Exception failure) {
            Iterable iterableValues = this.requestStateMap.values();
            Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
            Iterable $this$forEach$iv2 = iterableValues;
            for (Object element$iv2 : $this$forEach$iv2) {
                RequestState it = (RequestState) element$iv2;
                it.getContinuation().close(failure);
            }
            this.requestStateMap.clear();
            this.logger.severe("Kotlin MLC stream callback parsing failed: " + failure.getClass().getSimpleName());
        }
    }
}
