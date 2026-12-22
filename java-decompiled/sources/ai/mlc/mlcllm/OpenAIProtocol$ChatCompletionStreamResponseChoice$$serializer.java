package ai.mlc.mlcllm;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: OpenAIProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"ai/mlc/mlcllm/OpenAIProtocol.ChatCompletionStreamResponseChoice.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionStreamResponseChoice;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class OpenAIProtocol$ChatCompletionStreamResponseChoice$$serializer implements GeneratedSerializer<OpenAIProtocol.ChatCompletionStreamResponseChoice> {
    public static final OpenAIProtocol$ChatCompletionStreamResponseChoice$$serializer INSTANCE = new OpenAIProtocol$ChatCompletionStreamResponseChoice$$serializer();
    private static final SerialDescriptor descriptor;

    private OpenAIProtocol$ChatCompletionStreamResponseChoice$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("ai.mlc.mlcllm.OpenAIProtocol.ChatCompletionStreamResponseChoice", INSTANCE, 4);
        pluginGeneratedSerialDescriptor.addElement("finish_reason", true);
        pluginGeneratedSerialDescriptor.addElement("index", false);
        pluginGeneratedSerialDescriptor.addElement("delta", false);
        pluginGeneratedSerialDescriptor.addElement("lobprobs", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), IntSerializer.INSTANCE, OpenAIProtocol$ChatCompletionMessage$$serializer.INSTANCE, BuiltinSerializersKt.getNullable(OpenAIProtocol$LogProbs$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final OpenAIProtocol.ChatCompletionStreamResponseChoice deserialize(Decoder decoder) {
        int i;
        int i2;
        String str;
        OpenAIProtocol.ChatCompletionMessage chatCompletionMessage;
        OpenAIProtocol.LogProbs logProbs;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, StringSerializer.INSTANCE, null);
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 1);
            OpenAIProtocol.ChatCompletionMessage chatCompletionMessage2 = (OpenAIProtocol.ChatCompletionMessage) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, OpenAIProtocol$ChatCompletionMessage$$serializer.INSTANCE, null);
            str = str2;
            i2 = 15;
            logProbs = (OpenAIProtocol.LogProbs) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, OpenAIProtocol$LogProbs$$serializer.INSTANCE, null);
            chatCompletionMessage = chatCompletionMessage2;
            i = iDecodeIntElement;
        } else {
            boolean z = true;
            int iDecodeIntElement2 = 0;
            String str3 = null;
            OpenAIProtocol.ChatCompletionMessage chatCompletionMessage3 = null;
            OpenAIProtocol.LogProbs logProbs2 = null;
            int i3 = 0;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, StringSerializer.INSTANCE, str3);
                        i3 |= 1;
                        break;
                    case 1:
                        iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 1);
                        i3 |= 2;
                        break;
                    case 2:
                        chatCompletionMessage3 = (OpenAIProtocol.ChatCompletionMessage) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, OpenAIProtocol$ChatCompletionMessage$$serializer.INSTANCE, chatCompletionMessage3);
                        i3 |= 4;
                        break;
                    case 3:
                        logProbs2 = (OpenAIProtocol.LogProbs) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, OpenAIProtocol$LogProbs$$serializer.INSTANCE, logProbs2);
                        i3 |= 8;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            i = iDecodeIntElement2;
            i2 = i3;
            str = str3;
            chatCompletionMessage = chatCompletionMessage3;
            logProbs = logProbs2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new OpenAIProtocol.ChatCompletionStreamResponseChoice(i2, str, i, chatCompletionMessage, logProbs, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, OpenAIProtocol.ChatCompletionStreamResponseChoice value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        OpenAIProtocol.ChatCompletionStreamResponseChoice.write$Self$mlc4j(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
