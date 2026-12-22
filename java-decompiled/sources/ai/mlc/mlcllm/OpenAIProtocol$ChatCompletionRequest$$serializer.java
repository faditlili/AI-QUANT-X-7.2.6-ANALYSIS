package ai.mlc.mlcllm;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: OpenAIProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"ai/mlc/mlcllm/OpenAIProtocol.ChatCompletionRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRequest;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class OpenAIProtocol$ChatCompletionRequest$$serializer implements GeneratedSerializer<OpenAIProtocol.ChatCompletionRequest> {
    public static final OpenAIProtocol$ChatCompletionRequest$$serializer INSTANCE = new OpenAIProtocol$ChatCompletionRequest$$serializer();
    private static final SerialDescriptor descriptor;

    private OpenAIProtocol$ChatCompletionRequest$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("ai.mlc.mlcllm.OpenAIProtocol.ChatCompletionRequest", INSTANCE, 18);
        pluginGeneratedSerialDescriptor.addElement("messages", false);
        pluginGeneratedSerialDescriptor.addElement("model", true);
        pluginGeneratedSerialDescriptor.addElement("frequency_penalty", true);
        pluginGeneratedSerialDescriptor.addElement("presence_penalty", true);
        pluginGeneratedSerialDescriptor.addElement("logprobs", true);
        pluginGeneratedSerialDescriptor.addElement("top_logprobs", true);
        pluginGeneratedSerialDescriptor.addElement("logit_bias", true);
        pluginGeneratedSerialDescriptor.addElement("max_tokens", true);
        pluginGeneratedSerialDescriptor.addElement("n", true);
        pluginGeneratedSerialDescriptor.addElement("seed", true);
        pluginGeneratedSerialDescriptor.addElement("stop", true);
        pluginGeneratedSerialDescriptor.addElement("stream", true);
        pluginGeneratedSerialDescriptor.addElement("stream_options", true);
        pluginGeneratedSerialDescriptor.addElement("temperature", true);
        pluginGeneratedSerialDescriptor.addElement("top_p", true);
        pluginGeneratedSerialDescriptor.addElement("tools", true);
        pluginGeneratedSerialDescriptor.addElement("user", true);
        pluginGeneratedSerialDescriptor.addElement("response_format", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = OpenAIProtocol.ChatCompletionRequest.$childSerializers;
        return new KSerializer[]{lazyArr[0].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(FloatSerializer.INSTANCE), BuiltinSerializersKt.getNullable(FloatSerializer.INSTANCE), BooleanSerializer.INSTANCE, IntSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[6].getValue()), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), IntSerializer.INSTANCE, BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[10].getValue()), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(OpenAIProtocol$StreamOptions$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(FloatSerializer.INSTANCE), BuiltinSerializersKt.getNullable(FloatSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[15].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(OpenAIProtocol$ResponseFormat$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final OpenAIProtocol.ChatCompletionRequest deserialize(Decoder decoder) {
        Integer num;
        Map map;
        Integer num2;
        OpenAIProtocol.ResponseFormat responseFormat;
        OpenAIProtocol.StreamOptions streamOptions;
        List list;
        Float f;
        Float f2;
        String str;
        int i;
        boolean z;
        int i2;
        boolean z2;
        List list2;
        Float f3;
        String str2;
        List list3;
        Float f4;
        int iDecodeIntElement;
        int i3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = OpenAIProtocol.ChatCompletionRequest.$childSerializers;
        OpenAIProtocol.ResponseFormat responseFormat2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            List list4 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            f4 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, FloatSerializer.INSTANCE, null);
            Float f5 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, FloatSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 4);
            iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 5);
            Map map2 = (Map) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            Integer num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, IntSerializer.INSTANCE, null);
            int iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 8);
            Integer num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, IntSerializer.INSTANCE, null);
            List list5 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), null);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 11);
            OpenAIProtocol.StreamOptions streamOptions2 = (OpenAIProtocol.StreamOptions) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, OpenAIProtocol$StreamOptions$$serializer.INSTANCE, null);
            f = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, FloatSerializer.INSTANCE, null);
            Float f6 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, FloatSerializer.INSTANCE, null);
            List list6 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, (DeserializationStrategy) lazyArr[15].getValue(), null);
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, null);
            list3 = list5;
            responseFormat = (OpenAIProtocol.ResponseFormat) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, OpenAIProtocol$ResponseFormat$$serializer.INSTANCE, null);
            i = 262143;
            num2 = num4;
            f3 = f5;
            list = list6;
            streamOptions = streamOptions2;
            map = map2;
            f2 = f6;
            list2 = list4;
            z2 = zDecodeBooleanElement2;
            i2 = iDecodeIntElement2;
            num = num3;
            z = zDecodeBooleanElement;
        } else {
            String str3 = null;
            String str4 = null;
            Integer num5 = null;
            List list7 = null;
            Float f7 = null;
            List list8 = null;
            Integer num6 = null;
            Map map3 = null;
            Float f8 = null;
            List list9 = null;
            int i4 = 6;
            int i5 = 1;
            int i6 = 0;
            int i7 = 0;
            boolean zDecodeBooleanElement3 = false;
            int iDecodeIntElement3 = 0;
            int iDecodeIntElement4 = 0;
            boolean zDecodeBooleanElement4 = false;
            OpenAIProtocol.StreamOptions streamOptions3 = null;
            Float f9 = null;
            Float f10 = null;
            while (i5 != 0) {
                String str5 = str4;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        i5 = i7;
                        i6 = i6;
                        i4 = 6;
                        str4 = str5;
                        f10 = f10;
                        i7 = i5;
                        break;
                    case 0:
                        String str6 = str3;
                        int i8 = i6;
                        DeserializationStrategy deserializationStrategy = (DeserializationStrategy) lazyArr[i7].getValue();
                        int i9 = i7;
                        list9 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i9, deserializationStrategy, list9);
                        i6 = i8 | 1;
                        i7 = i9;
                        str4 = str5;
                        f10 = f10;
                        str3 = str6;
                        i4 = 6;
                        break;
                    case 1:
                        i6 |= 2;
                        i4 = 6;
                        f10 = f10;
                        str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str5);
                        str3 = str3;
                        break;
                    case 2:
                        i6 |= 4;
                        f10 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, FloatSerializer.INSTANCE, f10);
                        str3 = str3;
                        str4 = str5;
                        i4 = 6;
                        break;
                    case 3:
                        f9 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, FloatSerializer.INSTANCE, f9);
                        i6 |= 8;
                        str3 = str3;
                        str4 = str5;
                        f10 = f10;
                        i4 = 6;
                        break;
                    case 4:
                        zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 4);
                        i6 |= 16;
                        str3 = str3;
                        str4 = str5;
                        f10 = f10;
                        break;
                    case 5:
                        iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 5);
                        i6 |= 32;
                        str3 = str3;
                        str4 = str5;
                        f10 = f10;
                        break;
                    case 6:
                        map3 = (Map) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), map3);
                        i6 |= 64;
                        str3 = str3;
                        str4 = str5;
                        f10 = f10;
                        break;
                    case 7:
                        num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, IntSerializer.INSTANCE, num6);
                        i6 |= 128;
                        str3 = str3;
                        str4 = str5;
                        f10 = f10;
                        break;
                    case 8:
                        iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 8);
                        i6 |= 256;
                        str3 = str3;
                        str4 = str5;
                        f10 = f10;
                        break;
                    case 9:
                        num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, IntSerializer.INSTANCE, num5);
                        i6 |= 512;
                        str3 = str3;
                        str4 = str5;
                        f10 = f10;
                        break;
                    case 10:
                        list8 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), list8);
                        i6 |= 1024;
                        str3 = str3;
                        str4 = str5;
                        f10 = f10;
                        break;
                    case 11:
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 11);
                        i6 |= 2048;
                        str3 = str3;
                        str4 = str5;
                        f10 = f10;
                        break;
                    case 12:
                        streamOptions3 = (OpenAIProtocol.StreamOptions) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, OpenAIProtocol$StreamOptions$$serializer.INSTANCE, streamOptions3);
                        i6 |= 4096;
                        str3 = str3;
                        str4 = str5;
                        f10 = f10;
                        break;
                    case 13:
                        f7 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, FloatSerializer.INSTANCE, f7);
                        i6 |= 8192;
                        str3 = str3;
                        str4 = str5;
                        f10 = f10;
                        break;
                    case 14:
                        f8 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, FloatSerializer.INSTANCE, f8);
                        i6 |= 16384;
                        str3 = str3;
                        str4 = str5;
                        f10 = f10;
                        break;
                    case 15:
                        f10 = f10;
                        list7 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, (DeserializationStrategy) lazyArr[15].getValue(), list7);
                        i6 |= 32768;
                        str4 = str5;
                        f10 = f10;
                        break;
                    case 16:
                        str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, str3);
                        i3 = 65536;
                        i6 |= i3;
                        str4 = str5;
                        f10 = f10;
                        break;
                    case 17:
                        responseFormat2 = (OpenAIProtocol.ResponseFormat) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, OpenAIProtocol$ResponseFormat$$serializer.INSTANCE, responseFormat2);
                        i3 = 131072;
                        i6 |= i3;
                        str4 = str5;
                        f10 = f10;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            Map map4 = map3;
            num = num6;
            map = map4;
            num2 = num5;
            responseFormat = responseFormat2;
            streamOptions = streamOptions3;
            list = list7;
            f = f7;
            f2 = f8;
            str = str3;
            i = i6;
            z = zDecodeBooleanElement3;
            i2 = iDecodeIntElement4;
            z2 = zDecodeBooleanElement4;
            list2 = list9;
            f3 = f9;
            str2 = str4;
            list3 = list8;
            f4 = f10;
            iDecodeIntElement = iDecodeIntElement3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new OpenAIProtocol.ChatCompletionRequest(i, list2, str2, f4, f3, z, iDecodeIntElement, map, num, i2, num2, list3, z2, streamOptions, f, f2, list, str, responseFormat, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, OpenAIProtocol.ChatCompletionRequest value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        OpenAIProtocol.ChatCompletionRequest.write$Self$mlc4j(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
