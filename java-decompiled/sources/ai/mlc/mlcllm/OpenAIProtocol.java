package ai.mlc.mlcllm;

import androidx.autofill.HintConstants;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: OpenAIProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\u0018\u00002\u00020\u0001:\u0012\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0016"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol;", "", "<init>", "()V", "TopLogProbs", "LogProbsContent", "LogProbs", "ChatFunction", "ChatTool", "ChatFunctionCall", "ChatToolCall", "ChatCompletionRole", "ChatCompletionMessageContent", "ChatCompletionMessageContentSerializer", "ChatCompletionMessage", "CompletionUsageExtra", "CompletionUsage", "StreamOptions", "ChatCompletionStreamResponseChoice", "ChatCompletionStreamResponse", "ChatCompletionRequest", "ResponseFormat", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class OpenAIProtocol {

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB=\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J/\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$TopLogProbs;", "", "token", "", "logprob", "", "bytes", "", "", "<init>", "(Ljava/lang/String;FLjava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;FLjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getToken", "()Ljava/lang/String;", "getLogprob", "()F", "getBytes", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$mlc4j", "$serializer", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class TopLogProbs {
        private final List<Integer> bytes;
        private final float logprob;
        private final String token;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ai.mlc.mlcllm.OpenAIProtocol$TopLogProbs$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenAIProtocol.TopLogProbs._childSerializers$_anonymous_();
            }
        })};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TopLogProbs copy$default(TopLogProbs topLogProbs, String str, float f, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = topLogProbs.token;
            }
            if ((i & 2) != 0) {
                f = topLogProbs.logprob;
            }
            if ((i & 4) != 0) {
                list = topLogProbs.bytes;
            }
            return topLogProbs.copy(str, f, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getLogprob() {
            return this.logprob;
        }

        public final List<Integer> component3() {
            return this.bytes;
        }

        public final TopLogProbs copy(String token, float logprob, List<Integer> bytes) {
            Intrinsics.checkNotNullParameter(token, "token");
            return new TopLogProbs(token, logprob, bytes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TopLogProbs)) {
                return false;
            }
            TopLogProbs topLogProbs = (TopLogProbs) other;
            return Intrinsics.areEqual(this.token, topLogProbs.token) && Float.compare(this.logprob, topLogProbs.logprob) == 0 && Intrinsics.areEqual(this.bytes, topLogProbs.bytes);
        }

        public int hashCode() {
            return (((this.token.hashCode() * 31) + Float.hashCode(this.logprob)) * 31) + (this.bytes == null ? 0 : this.bytes.hashCode());
        }

        public String toString() {
            return "TopLogProbs(token=" + this.token + ", logprob=" + this.logprob + ", bytes=" + this.bytes + ")";
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$TopLogProbs$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$TopLogProbs;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<TopLogProbs> serializer() {
                return OpenAIProtocol$TopLogProbs$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ TopLogProbs(int seen0, String token, float logprob, List bytes, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (seen0 & 3)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 3, OpenAIProtocol$TopLogProbs$$serializer.INSTANCE.getDescriptor());
            }
            this.token = token;
            this.logprob = logprob;
            if ((seen0 & 4) == 0) {
                this.bytes = null;
            } else {
                this.bytes = bytes;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(IntSerializer.INSTANCE);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$mlc4j(TopLogProbs self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.token);
            output.encodeFloatElement(serialDesc, 1, self.logprob);
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.bytes != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.bytes);
            }
        }

        public TopLogProbs(String token, float logprob, List<Integer> list) {
            Intrinsics.checkNotNullParameter(token, "token");
            this.token = token;
            this.logprob = logprob;
            this.bytes = list;
        }

        public /* synthetic */ TopLogProbs(String str, float f, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, f, (i & 4) != 0 ? null : list);
        }

        public final String getToken() {
            return this.token;
        }

        public final float getLogprob() {
            return this.logprob;
        }

        public final List<Integer> getBytes() {
            return this.bytes;
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002-.B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\u000b\u0010\fBM\b\u0010\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J?\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\bHÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001J%\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\b,R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018¨\u0006/"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$LogProbsContent;", "", "token", "", "logprob", "", "bytes", "", "", "top_logprobs", "Lai/mlc/mlcllm/OpenAIProtocol$TopLogProbs;", "<init>", "(Ljava/lang/String;FLjava/util/List;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;FLjava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getToken", "()Ljava/lang/String;", "getLogprob", "()F", "getBytes", "()Ljava/util/List;", "setBytes", "(Ljava/util/List;)V", "getTop_logprobs", "setTop_logprobs", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$mlc4j", "$serializer", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class LogProbsContent {
        private List<Integer> bytes;
        private final float logprob;
        private final String token;
        private List<TopLogProbs> top_logprobs;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ai.mlc.mlcllm.OpenAIProtocol$LogProbsContent$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenAIProtocol.LogProbsContent._childSerializers$_anonymous_();
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ai.mlc.mlcllm.OpenAIProtocol$LogProbsContent$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenAIProtocol.LogProbsContent._childSerializers$_anonymous_$0();
            }
        })};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LogProbsContent copy$default(LogProbsContent logProbsContent, String str, float f, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = logProbsContent.token;
            }
            if ((i & 2) != 0) {
                f = logProbsContent.logprob;
            }
            if ((i & 4) != 0) {
                list = logProbsContent.bytes;
            }
            if ((i & 8) != 0) {
                list2 = logProbsContent.top_logprobs;
            }
            return logProbsContent.copy(str, f, list, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getLogprob() {
            return this.logprob;
        }

        public final List<Integer> component3() {
            return this.bytes;
        }

        public final List<TopLogProbs> component4() {
            return this.top_logprobs;
        }

        public final LogProbsContent copy(String token, float logprob, List<Integer> bytes, List<TopLogProbs> top_logprobs) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(top_logprobs, "top_logprobs");
            return new LogProbsContent(token, logprob, bytes, top_logprobs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LogProbsContent)) {
                return false;
            }
            LogProbsContent logProbsContent = (LogProbsContent) other;
            return Intrinsics.areEqual(this.token, logProbsContent.token) && Float.compare(this.logprob, logProbsContent.logprob) == 0 && Intrinsics.areEqual(this.bytes, logProbsContent.bytes) && Intrinsics.areEqual(this.top_logprobs, logProbsContent.top_logprobs);
        }

        public int hashCode() {
            return (((((this.token.hashCode() * 31) + Float.hashCode(this.logprob)) * 31) + (this.bytes == null ? 0 : this.bytes.hashCode())) * 31) + this.top_logprobs.hashCode();
        }

        public String toString() {
            return "LogProbsContent(token=" + this.token + ", logprob=" + this.logprob + ", bytes=" + this.bytes + ", top_logprobs=" + this.top_logprobs + ")";
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$LogProbsContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$LogProbsContent;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<LogProbsContent> serializer() {
                return OpenAIProtocol$LogProbsContent$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ LogProbsContent(int seen0, String token, float logprob, List bytes, List top_logprobs, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (seen0 & 3)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 3, OpenAIProtocol$LogProbsContent$$serializer.INSTANCE.getDescriptor());
            }
            this.token = token;
            this.logprob = logprob;
            if ((seen0 & 4) == 0) {
                this.bytes = null;
            } else {
                this.bytes = bytes;
            }
            if ((seen0 & 8) == 0) {
                this.top_logprobs = CollectionsKt.emptyList();
            } else {
                this.top_logprobs = top_logprobs;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(IntSerializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new ArrayListSerializer(OpenAIProtocol$TopLogProbs$$serializer.INSTANCE);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$mlc4j(LogProbsContent self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.token);
            output.encodeFloatElement(serialDesc, 1, self.logprob);
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.bytes != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.bytes);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.top_logprobs, CollectionsKt.emptyList())) {
                output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.top_logprobs);
            }
        }

        public LogProbsContent(String token, float logprob, List<Integer> list, List<TopLogProbs> top_logprobs) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(top_logprobs, "top_logprobs");
            this.token = token;
            this.logprob = logprob;
            this.bytes = list;
            this.top_logprobs = top_logprobs;
        }

        public /* synthetic */ LogProbsContent(String str, float f, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, f, (i & 4) != 0 ? null : list, (i & 8) != 0 ? CollectionsKt.emptyList() : list2);
        }

        public final String getToken() {
            return this.token;
        }

        public final float getLogprob() {
            return this.logprob;
        }

        public final List<Integer> getBytes() {
            return this.bytes;
        }

        public final void setBytes(List<Integer> list) {
            this.bytes = list;
        }

        public final List<TopLogProbs> getTop_logprobs() {
            return this.top_logprobs;
        }

        public final void setTop_logprobs(List<TopLogProbs> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.top_logprobs = list;
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0002\u001f B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\bHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J%\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\b\u001eR \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0006¨\u0006!"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$LogProbs;", "", "content", "", "Lai/mlc/mlcllm/OpenAIProtocol$LogProbsContent;", "<init>", "(Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getContent", "()Ljava/util/List;", "setContent", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$mlc4j", "$serializer", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class LogProbs {
        private List<LogProbsContent> content;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ai.mlc.mlcllm.OpenAIProtocol$LogProbs$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenAIProtocol.LogProbs._childSerializers$_anonymous_();
            }
        })};

        /* JADX WARN: Multi-variable type inference failed */
        public LogProbs() {
            this((List) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LogProbs copy$default(LogProbs logProbs, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = logProbs.content;
            }
            return logProbs.copy(list);
        }

        public final List<LogProbsContent> component1() {
            return this.content;
        }

        public final LogProbs copy(List<LogProbsContent> content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return new LogProbs(content);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LogProbs) && Intrinsics.areEqual(this.content, ((LogProbs) other).content);
        }

        public int hashCode() {
            return this.content.hashCode();
        }

        public String toString() {
            return "LogProbs(content=" + this.content + ")";
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$LogProbs$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$LogProbs;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<LogProbs> serializer() {
                return OpenAIProtocol$LogProbs$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ LogProbs(int seen0, List content, SerializationConstructorMarker serializationConstructorMarker) {
            if ((seen0 & 1) == 0) {
                this.content = CollectionsKt.emptyList();
            } else {
                this.content = content;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(OpenAIProtocol$LogProbsContent$$serializer.INSTANCE);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$mlc4j(LogProbs self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            boolean z = true;
            if (!output.shouldEncodeElementDefault(serialDesc, 0) && Intrinsics.areEqual(self.content, CollectionsKt.emptyList())) {
                z = false;
            }
            if (z) {
                output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.content);
            }
        }

        public LogProbs(List<LogProbsContent> content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.content = content;
        }

        public /* synthetic */ LogProbs(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
        }

        public final List<LogProbsContent> getContent() {
            return this.content;
        }

        public final void setContent(List<LogProbsContent> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.content = list;
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bBE\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\nHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000f\"\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatFunction;", "", HintConstants.AUTOFILL_HINT_NAME, "", "description", "parameters", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName", "()Ljava/lang/String;", "getDescription", "setDescription", "(Ljava/lang/String;)V", "getParameters", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$mlc4j", "$serializer", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class ChatFunction {
        private String description;
        private final String name;
        private final Map<String, String> parameters;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ai.mlc.mlcllm.OpenAIProtocol$ChatFunction$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenAIProtocol.ChatFunction._childSerializers$_anonymous_();
            }
        })};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ChatFunction copy$default(ChatFunction chatFunction, String str, String str2, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chatFunction.name;
            }
            if ((i & 2) != 0) {
                str2 = chatFunction.description;
            }
            if ((i & 4) != 0) {
                map = chatFunction.parameters;
            }
            return chatFunction.copy(str, str2, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final Map<String, String> component3() {
            return this.parameters;
        }

        public final ChatFunction copy(String name, String description, Map<String, String> parameters) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            return new ChatFunction(name, description, parameters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatFunction)) {
                return false;
            }
            ChatFunction chatFunction = (ChatFunction) other;
            return Intrinsics.areEqual(this.name, chatFunction.name) && Intrinsics.areEqual(this.description, chatFunction.description) && Intrinsics.areEqual(this.parameters, chatFunction.parameters);
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + this.parameters.hashCode();
        }

        public String toString() {
            return "ChatFunction(name=" + this.name + ", description=" + this.description + ", parameters=" + this.parameters + ")";
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatFunction$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$ChatFunction;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ChatFunction> serializer() {
                return OpenAIProtocol$ChatFunction$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ChatFunction(int seen0, String name, String description, Map parameters, SerializationConstructorMarker serializationConstructorMarker) {
            if (5 != (seen0 & 5)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 5, OpenAIProtocol$ChatFunction$$serializer.INSTANCE.getDescriptor());
            }
            this.name = name;
            if ((seen0 & 2) == 0) {
                this.description = null;
            } else {
                this.description = description;
            }
            this.parameters = parameters;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$mlc4j(ChatFunction self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.name);
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.description != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.description);
            }
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.parameters);
        }

        public ChatFunction(String name, String description, Map<String, String> parameters) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            this.name = name;
            this.description = description;
            this.parameters = parameters;
        }

        public /* synthetic */ ChatFunction(String str, String str2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, map);
        }

        public final String getName() {
            return this.name;
        }

        public final String getDescription() {
            return this.description;
        }

        public final void setDescription(String str) {
            this.description = str;
        }

        public final Map<String, String> getParameters() {
            return this.parameters;
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002!\"B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\tHÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J%\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006#"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatTool;", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", "function", "Lai/mlc/mlcllm/OpenAIProtocol$ChatFunction;", "<init>", "(Ljava/lang/String;Lai/mlc/mlcllm/OpenAIProtocol$ChatFunction;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lai/mlc/mlcllm/OpenAIProtocol$ChatFunction;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Ljava/lang/String;", "getFunction", "()Lai/mlc/mlcllm/OpenAIProtocol$ChatFunction;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$mlc4j", "$serializer", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class ChatTool {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final ChatFunction function;
        private final String type;

        public static /* synthetic */ ChatTool copy$default(ChatTool chatTool, String str, ChatFunction chatFunction, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chatTool.type;
            }
            if ((i & 2) != 0) {
                chatFunction = chatTool.function;
            }
            return chatTool.copy(str, chatFunction);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ChatFunction getFunction() {
            return this.function;
        }

        public final ChatTool copy(String type, ChatFunction function) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(function, "function");
            return new ChatTool(type, function);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatTool)) {
                return false;
            }
            ChatTool chatTool = (ChatTool) other;
            return Intrinsics.areEqual(this.type, chatTool.type) && Intrinsics.areEqual(this.function, chatTool.function);
        }

        public int hashCode() {
            return (this.type.hashCode() * 31) + this.function.hashCode();
        }

        public String toString() {
            return "ChatTool(type=" + this.type + ", function=" + this.function + ")";
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatTool$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$ChatTool;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ChatTool> serializer() {
                return OpenAIProtocol$ChatTool$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ChatTool(int seen0, String type, ChatFunction function, SerializationConstructorMarker serializationConstructorMarker) {
            if (2 != (seen0 & 2)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 2, OpenAIProtocol$ChatTool$$serializer.INSTANCE.getDescriptor());
            }
            if ((seen0 & 1) == 0) {
                this.type = "function";
            } else {
                this.type = type;
            }
            this.function = function;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$mlc4j(ChatTool self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.type, "function")) {
                output.encodeStringElement(serialDesc, 0, self.type);
            }
            output.encodeSerializableElement(serialDesc, 1, OpenAIProtocol$ChatFunction$$serializer.INSTANCE, self.function);
        }

        public ChatTool(String type, ChatFunction function) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(function, "function");
            this.type = type;
            this.function = function;
        }

        public /* synthetic */ ChatTool(String str, ChatFunction chatFunction, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "function" : str, chatFunction);
        }

        public final String getType() {
            return this.type;
        }

        public final ChatFunction getFunction() {
            return this.function;
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B;\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J+\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\tHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006%"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatFunctionCall;", "", HintConstants.AUTOFILL_HINT_NAME, "", "arguments", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName", "()Ljava/lang/String;", "getArguments", "()Ljava/util/Map;", "setArguments", "(Ljava/util/Map;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$mlc4j", "$serializer", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class ChatFunctionCall {
        private Map<String, String> arguments;
        private final String name;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ai.mlc.mlcllm.OpenAIProtocol$ChatFunctionCall$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenAIProtocol.ChatFunctionCall._childSerializers$_anonymous_();
            }
        })};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ChatFunctionCall copy$default(ChatFunctionCall chatFunctionCall, String str, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chatFunctionCall.name;
            }
            if ((i & 2) != 0) {
                map = chatFunctionCall.arguments;
            }
            return chatFunctionCall.copy(str, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final Map<String, String> component2() {
            return this.arguments;
        }

        public final ChatFunctionCall copy(String name, Map<String, String> arguments) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new ChatFunctionCall(name, arguments);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatFunctionCall)) {
                return false;
            }
            ChatFunctionCall chatFunctionCall = (ChatFunctionCall) other;
            return Intrinsics.areEqual(this.name, chatFunctionCall.name) && Intrinsics.areEqual(this.arguments, chatFunctionCall.arguments);
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + (this.arguments == null ? 0 : this.arguments.hashCode());
        }

        public String toString() {
            return "ChatFunctionCall(name=" + this.name + ", arguments=" + this.arguments + ")";
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatFunctionCall$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$ChatFunctionCall;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ChatFunctionCall> serializer() {
                return OpenAIProtocol$ChatFunctionCall$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ChatFunctionCall(int seen0, String name, Map arguments, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (seen0 & 1)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 1, OpenAIProtocol$ChatFunctionCall$$serializer.INSTANCE.getDescriptor());
            }
            this.name = name;
            if ((seen0 & 2) == 0) {
                this.arguments = null;
            } else {
                this.arguments = arguments;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$mlc4j(ChatFunctionCall self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.name);
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.arguments != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.arguments);
            }
        }

        public ChatFunctionCall(String name, Map<String, String> map) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.arguments = map;
        }

        public /* synthetic */ ChatFunctionCall(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : map);
        }

        public final String getName() {
            return this.name;
        }

        public final Map<String, String> getArguments() {
            return this.arguments;
        }

        public final void setArguments(Map<String, String> map) {
            this.arguments = map;
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\nHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatToolCall;", "", "id", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "function", "Lai/mlc/mlcllm/OpenAIProtocol$ChatFunctionCall;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lai/mlc/mlcllm/OpenAIProtocol$ChatFunctionCall;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lai/mlc/mlcllm/OpenAIProtocol$ChatFunctionCall;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getType", "getFunction", "()Lai/mlc/mlcllm/OpenAIProtocol$ChatFunctionCall;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$mlc4j", "$serializer", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class ChatToolCall {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final ChatFunctionCall function;
        private final String id;
        private final String type;

        public static /* synthetic */ ChatToolCall copy$default(ChatToolCall chatToolCall, String str, String str2, ChatFunctionCall chatFunctionCall, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chatToolCall.id;
            }
            if ((i & 2) != 0) {
                str2 = chatToolCall.type;
            }
            if ((i & 4) != 0) {
                chatFunctionCall = chatToolCall.function;
            }
            return chatToolCall.copy(str, str2, chatFunctionCall);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ChatFunctionCall getFunction() {
            return this.function;
        }

        public final ChatToolCall copy(String id, String type, ChatFunctionCall function) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(function, "function");
            return new ChatToolCall(id, type, function);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatToolCall)) {
                return false;
            }
            ChatToolCall chatToolCall = (ChatToolCall) other;
            return Intrinsics.areEqual(this.id, chatToolCall.id) && Intrinsics.areEqual(this.type, chatToolCall.type) && Intrinsics.areEqual(this.function, chatToolCall.function);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.function.hashCode();
        }

        public String toString() {
            return "ChatToolCall(id=" + this.id + ", type=" + this.type + ", function=" + this.function + ")";
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatToolCall$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$ChatToolCall;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ChatToolCall> serializer() {
                return OpenAIProtocol$ChatToolCall$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ChatToolCall(int seen0, String id, String type, ChatFunctionCall function, SerializationConstructorMarker serializationConstructorMarker) {
            if (4 != (seen0 & 4)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 4, OpenAIProtocol$ChatToolCall$$serializer.INSTANCE.getDescriptor());
            }
            if ((seen0 & 1) == 0) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                this.id = string;
            } else {
                this.id = id;
            }
            if ((seen0 & 2) == 0) {
                this.type = "function";
            } else {
                this.type = type;
            }
            this.function = function;
        }

        /* JADX WARN: Code duplicated, block: B:4:0x0008  */
        @JvmStatic
        public static final /* synthetic */ void write$Self$mlc4j(ChatToolCall self, CompositeEncoder output, SerialDescriptor serialDesc) {
            boolean z;
            if (output.shouldEncodeElementDefault(serialDesc, 0)) {
                z = true;
            } else {
                String str = self.id;
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (Intrinsics.areEqual(str, string)) {
                    z = false;
                } else {
                    z = true;
                }
            }
            if (z) {
                output.encodeStringElement(serialDesc, 0, self.id);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.type, "function")) {
                output.encodeStringElement(serialDesc, 1, self.type);
            }
            output.encodeSerializableElement(serialDesc, 2, OpenAIProtocol$ChatFunctionCall$$serializer.INSTANCE, self.function);
        }

        public ChatToolCall(String id, String type, ChatFunctionCall function) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(function, "function");
            this.id = id;
            this.type = type;
            this.function = function;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ChatToolCall(String str, String str2, ChatFunctionCall chatFunctionCall, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                str = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            }
            this(str, (i & 2) != 0 ? "function" : str2, chatFunctionCall);
        }

        public final String getId() {
            return this.id;
        }

        public final String getType() {
            return this.type;
        }

        public final ChatFunctionCall getFunction() {
            return this.function;
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRole;", "", "<init>", "(Ljava/lang/String;I)V", "system", "user", "assistant", "tool", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public enum ChatCompletionRole {
        system,
        user,
        assistant,
        tool;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ai.mlc.mlcllm.OpenAIProtocol$ChatCompletionRole$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenAIProtocol.ChatCompletionRole._init_$_anonymous_();
            }
        });

        public static EnumEntries<ChatCompletionRole> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRole$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRole;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) ChatCompletionRole.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<ChatCompletionRole> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return EnumsKt.createSimpleEnumSerializer("ai.mlc.mlcllm.OpenAIProtocol.ChatCompletionRole", values());
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\tB#\b\u0016\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00060\u0005¢\u0006\u0004\b\u0007\u0010\nJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010J\u0006\u0010\u0012\u001a\u00020\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u0018\u00010\u0005HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR%\u0010\u0004\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessageContent;", "", "text", "", "parts", "", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "(Ljava/lang/String;)V", "(Ljava/util/List;)V", "getText", "()Ljava/lang/String;", "getParts", "()Ljava/util/List;", "isText", "", "isParts", "asText", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable(with = ChatCompletionMessageContentSerializer.class)
    public static final /* data */ class ChatCompletionMessageContent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final List<Map<String, String>> parts;
        private final String text;

        /* JADX WARN: Multi-variable type inference failed */
        public ChatCompletionMessageContent() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ChatCompletionMessageContent copy$default(ChatCompletionMessageContent chatCompletionMessageContent, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chatCompletionMessageContent.text;
            }
            if ((i & 2) != 0) {
                list = chatCompletionMessageContent.parts;
            }
            return chatCompletionMessageContent.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final List<Map<String, String>> component2() {
            return this.parts;
        }

        public final ChatCompletionMessageContent copy(String text, List<? extends Map<String, String>> parts) {
            return new ChatCompletionMessageContent(text, parts);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatCompletionMessageContent)) {
                return false;
            }
            ChatCompletionMessageContent chatCompletionMessageContent = (ChatCompletionMessageContent) other;
            return Intrinsics.areEqual(this.text, chatCompletionMessageContent.text) && Intrinsics.areEqual(this.parts, chatCompletionMessageContent.parts);
        }

        public int hashCode() {
            return ((this.text == null ? 0 : this.text.hashCode()) * 31) + (this.parts != null ? this.parts.hashCode() : 0);
        }

        public String toString() {
            return "ChatCompletionMessageContent(text=" + this.text + ", parts=" + this.parts + ")";
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessageContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessageContent;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ChatCompletionMessageContent> serializer() {
                return ChatCompletionMessageContentSerializer.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ChatCompletionMessageContent(String text, List<? extends Map<String, String>> list) {
            this.text = text;
            this.parts = list;
        }

        public /* synthetic */ ChatCompletionMessageContent(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list);
        }

        public final String getText() {
            return this.text;
        }

        public final List<Map<String, String>> getParts() {
            return this.parts;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatCompletionMessageContent(String text) {
            this(text, null);
            Intrinsics.checkNotNullParameter(text, "text");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatCompletionMessageContent(List<? extends Map<String, String>> parts) {
            this(null, parts);
            Intrinsics.checkNotNullParameter(parts, "parts");
        }

        public final boolean isText() {
            return this.text != null;
        }

        public final boolean isParts() {
            return this.parts != null;
        }

        static final CharSequence asText$lambda$1(Map it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String str = (String) it.get("text");
            if (str == null) {
                str = "";
            }
            return str;
        }

        public final String asText() {
            String str = this.text;
            if (str != null) {
                return str;
            }
            Iterable iterable = this.parts;
            if (iterable != null) {
                Iterable $this$filter$iv = iterable;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    Map it = (Map) element$iv$iv;
                    if (Intrinsics.areEqual(it.get(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "text")) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                String strJoinToString$default = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: ai.mlc.mlcllm.OpenAIProtocol$ChatCompletionMessageContent$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OpenAIProtocol.ChatCompletionMessageContent.asText$lambda$1((Map) obj);
                    }
                }, 30, null);
                if (strJoinToString$default != null) {
                    return strJoinToString$default;
                }
            }
            return "";
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessageContentSerializer;", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessageContent;", "<init>", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class ChatCompletionMessageContentSerializer implements KSerializer<ChatCompletionMessageContent> {
        public static final ChatCompletionMessageContentSerializer INSTANCE = new ChatCompletionMessageContentSerializer();
        private static final SerialDescriptor descriptor = SerialDescriptorsKt.buildClassSerialDescriptor("ChatCompletionMessageContent", new SerialDescriptor[0], new Function1() { // from class: ai.mlc.mlcllm.OpenAIProtocol$ChatCompletionMessageContentSerializer$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAIProtocol.ChatCompletionMessageContentSerializer.descriptor$lambda$0((ClassSerialDescriptorBuilder) obj);
            }
        });

        private ChatCompletionMessageContentSerializer() {
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        public SerialDescriptor getDescriptor() {
            return descriptor;
        }

        static final Unit descriptor$lambda$0(ClassSerialDescriptorBuilder buildClassSerialDescriptor) {
            Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
            ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "text", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE).getDescriptor(), null, false, 12, null);
            ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "parts", BuiltinSerializersKt.ListSerializer(BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE))).getDescriptor(), null, false, 12, null);
            return Unit.INSTANCE;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public void serialize(Encoder encoder, ChatCompletionMessageContent value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            if (value.isText()) {
                String text = value.getText();
                Intrinsics.checkNotNull(text);
                encoder.encodeString(text);
            } else {
                KSerializer kSerializerListSerializer = BuiltinSerializersKt.ListSerializer(BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE)));
                List<Map<String, String>> parts = value.getParts();
                if (parts == null) {
                    parts = CollectionsKt.emptyList();
                }
                encoder.encodeSerializableValue(kSerializerListSerializer, parts);
            }
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public ChatCompletionMessageContent deserialize(Decoder decoder) {
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            Object obj = (JsonElement) decoder.decodeSerializableValue(JsonElement.INSTANCE.serializer());
            if (!(obj instanceof JsonArray)) {
                if (obj instanceof JsonPrimitive) {
                    return new ChatCompletionMessageContent(((JsonPrimitive) obj).getContent());
                }
                throw new IllegalStateException("Unexpected JsonElement type");
            }
            Iterable $this$map$iv = (Iterable) obj;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                JsonElement it = (JsonElement) item$iv$iv;
                Intrinsics.checkNotNull(it, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
                Map $this$map$iv2 = (JsonObject) it;
                Collection destination$iv$iv2 = new ArrayList($this$map$iv2.size());
                for (Map.Entry<String, JsonElement> entry : $this$map$iv2.entrySet()) {
                    destination$iv$iv2.add(TuplesKt.to(entry.getKey(), JsonElementKt.getJsonPrimitive(entry.getValue()).getContent()));
                    $this$map$iv = $this$map$iv;
                }
                destination$iv$iv.add(MapsKt.toMap((List) destination$iv$iv2));
            }
            List parts = (List) destination$iv$iv;
            return new ChatCompletionMessageContent((List<? extends Map<String, String>>) parts);
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000278BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rBC\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\u000eBS\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\f\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003JI\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0010HÖ\u0001J\t\u0010.\u001a\u00020\u0007HÖ\u0001J%\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0001¢\u0006\u0002\b6R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001d¨\u00069"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessage;", "", "role", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRole;", "content", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessageContent;", HintConstants.AUTOFILL_HINT_NAME, "", "tool_calls", "", "Lai/mlc/mlcllm/OpenAIProtocol$ChatToolCall;", "tool_call_id", "<init>", "(Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRole;Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessageContent;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "(Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRole;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRole;Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessageContent;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRole", "()Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRole;", "getContent", "()Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessageContent;", "setContent", "(Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessageContent;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getTool_calls", "()Ljava/util/List;", "setTool_calls", "(Ljava/util/List;)V", "getTool_call_id", "setTool_call_id", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$mlc4j", "$serializer", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class ChatCompletionMessage {
        private ChatCompletionMessageContent content;
        private String name;
        private final ChatCompletionRole role;
        private String tool_call_id;
        private List<ChatToolCall> tool_calls;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ai.mlc.mlcllm.OpenAIProtocol$ChatCompletionMessage$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenAIProtocol.ChatCompletionMessage._childSerializers$_anonymous_();
            }
        }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ai.mlc.mlcllm.OpenAIProtocol$ChatCompletionMessage$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenAIProtocol.ChatCompletionMessage._childSerializers$_anonymous_$0();
            }
        }), null};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ChatCompletionMessage copy$default(ChatCompletionMessage chatCompletionMessage, ChatCompletionRole chatCompletionRole, ChatCompletionMessageContent chatCompletionMessageContent, String str, List list, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                chatCompletionRole = chatCompletionMessage.role;
            }
            if ((i & 2) != 0) {
                chatCompletionMessageContent = chatCompletionMessage.content;
            }
            if ((i & 4) != 0) {
                str = chatCompletionMessage.name;
            }
            if ((i & 8) != 0) {
                list = chatCompletionMessage.tool_calls;
            }
            if ((i & 16) != 0) {
                str2 = chatCompletionMessage.tool_call_id;
            }
            String str3 = str2;
            String str4 = str;
            return chatCompletionMessage.copy(chatCompletionRole, chatCompletionMessageContent, str4, list, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ChatCompletionRole getRole() {
            return this.role;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ChatCompletionMessageContent getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final List<ChatToolCall> component4() {
            return this.tool_calls;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTool_call_id() {
            return this.tool_call_id;
        }

        public final ChatCompletionMessage copy(ChatCompletionRole role, ChatCompletionMessageContent content, String name, List<ChatToolCall> tool_calls, String tool_call_id) {
            Intrinsics.checkNotNullParameter(role, "role");
            return new ChatCompletionMessage(role, content, name, tool_calls, tool_call_id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatCompletionMessage)) {
                return false;
            }
            ChatCompletionMessage chatCompletionMessage = (ChatCompletionMessage) other;
            return this.role == chatCompletionMessage.role && Intrinsics.areEqual(this.content, chatCompletionMessage.content) && Intrinsics.areEqual(this.name, chatCompletionMessage.name) && Intrinsics.areEqual(this.tool_calls, chatCompletionMessage.tool_calls) && Intrinsics.areEqual(this.tool_call_id, chatCompletionMessage.tool_call_id);
        }

        public int hashCode() {
            return (((((((this.role.hashCode() * 31) + (this.content == null ? 0 : this.content.hashCode())) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.tool_calls == null ? 0 : this.tool_calls.hashCode())) * 31) + (this.tool_call_id != null ? this.tool_call_id.hashCode() : 0);
        }

        public String toString() {
            return "ChatCompletionMessage(role=" + this.role + ", content=" + this.content + ", name=" + this.name + ", tool_calls=" + this.tool_calls + ", tool_call_id=" + this.tool_call_id + ")";
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessage$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessage;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ChatCompletionMessage> serializer() {
                return OpenAIProtocol$ChatCompletionMessage$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ChatCompletionMessage(int seen0, ChatCompletionRole role, ChatCompletionMessageContent content, String name, List tool_calls, String tool_call_id, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (seen0 & 1)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 1, OpenAIProtocol$ChatCompletionMessage$$serializer.INSTANCE.getDescriptor());
            }
            this.role = role;
            if ((seen0 & 2) == 0) {
                this.content = null;
            } else {
                this.content = content;
            }
            if ((seen0 & 4) == 0) {
                this.name = null;
            } else {
                this.name = name;
            }
            if ((seen0 & 8) == 0) {
                this.tool_calls = null;
            } else {
                this.tool_calls = tool_calls;
            }
            if ((seen0 & 16) == 0) {
                this.tool_call_id = null;
            } else {
                this.tool_call_id = tool_call_id;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return ChatCompletionRole.INSTANCE.serializer();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new ArrayListSerializer(OpenAIProtocol$ChatToolCall$$serializer.INSTANCE);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$mlc4j(ChatCompletionMessage self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.role);
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.content != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, ChatCompletionMessageContentSerializer.INSTANCE, self.content);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.name != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.name);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.tool_calls != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.tool_calls);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.tool_call_id != null) {
                output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.tool_call_id);
            }
        }

        public ChatCompletionMessage(ChatCompletionRole role, ChatCompletionMessageContent content, String name, List<ChatToolCall> list, String tool_call_id) {
            Intrinsics.checkNotNullParameter(role, "role");
            this.role = role;
            this.content = content;
            this.name = name;
            this.tool_calls = list;
            this.tool_call_id = tool_call_id;
        }

        public /* synthetic */ ChatCompletionMessage(ChatCompletionRole chatCompletionRole, ChatCompletionMessageContent chatCompletionMessageContent, String str, List list, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(chatCompletionRole, (i & 2) != 0 ? null : chatCompletionMessageContent, (i & 4) != 0 ? null : str, (List<ChatToolCall>) ((i & 8) != 0 ? null : list), (i & 16) != 0 ? null : str2);
        }

        public final ChatCompletionRole getRole() {
            return this.role;
        }

        public final ChatCompletionMessageContent getContent() {
            return this.content;
        }

        public final void setContent(ChatCompletionMessageContent chatCompletionMessageContent) {
            this.content = chatCompletionMessageContent;
        }

        public final String getName() {
            return this.name;
        }

        public final void setName(String str) {
            this.name = str;
        }

        public final List<ChatToolCall> getTool_calls() {
            return this.tool_calls;
        }

        public final void setTool_calls(List<ChatToolCall> list) {
            this.tool_calls = list;
        }

        public final String getTool_call_id() {
            return this.tool_call_id;
        }

        public final void setTool_call_id(String str) {
            this.tool_call_id = str;
        }

        public /* synthetic */ ChatCompletionMessage(ChatCompletionRole chatCompletionRole, String str, String str2, List list, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(chatCompletionRole, str, (i & 4) != 0 ? null : str2, (List<ChatToolCall>) ((i & 8) != 0 ? null : list), (i & 16) != 0 ? null : str3);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatCompletionMessage(ChatCompletionRole role, String content, String name, List<ChatToolCall> list, String tool_call_id) {
            this(role, new ChatCompletionMessageContent(content), name, list, tool_call_id);
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(content, "content");
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\fJ\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J2\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0015HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006*"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$CompletionUsageExtra;", "", "prefill_tokens_per_s", "", "decode_tokens_per_s", "num_prefill_tokens", "", "<init>", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPrefill_tokens_per_s", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDecode_tokens_per_s", "getNum_prefill_tokens", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "asTextLabel", "", "component1", "component2", "component3", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;)Lai/mlc/mlcllm/OpenAIProtocol$CompletionUsageExtra;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$mlc4j", "$serializer", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class CompletionUsageExtra {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Float decode_tokens_per_s;
        private final Integer num_prefill_tokens;
        private final Float prefill_tokens_per_s;

        public CompletionUsageExtra() {
            this((Float) null, (Float) null, (Integer) null, 7, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ CompletionUsageExtra copy$default(CompletionUsageExtra completionUsageExtra, Float f, Float f2, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                f = completionUsageExtra.prefill_tokens_per_s;
            }
            if ((i & 2) != 0) {
                f2 = completionUsageExtra.decode_tokens_per_s;
            }
            if ((i & 4) != 0) {
                num = completionUsageExtra.num_prefill_tokens;
            }
            return completionUsageExtra.copy(f, f2, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Float getPrefill_tokens_per_s() {
            return this.prefill_tokens_per_s;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Float getDecode_tokens_per_s() {
            return this.decode_tokens_per_s;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getNum_prefill_tokens() {
            return this.num_prefill_tokens;
        }

        public final CompletionUsageExtra copy(Float prefill_tokens_per_s, Float decode_tokens_per_s, Integer num_prefill_tokens) {
            return new CompletionUsageExtra(prefill_tokens_per_s, decode_tokens_per_s, num_prefill_tokens);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CompletionUsageExtra)) {
                return false;
            }
            CompletionUsageExtra completionUsageExtra = (CompletionUsageExtra) other;
            return Intrinsics.areEqual((Object) this.prefill_tokens_per_s, (Object) completionUsageExtra.prefill_tokens_per_s) && Intrinsics.areEqual((Object) this.decode_tokens_per_s, (Object) completionUsageExtra.decode_tokens_per_s) && Intrinsics.areEqual(this.num_prefill_tokens, completionUsageExtra.num_prefill_tokens);
        }

        public int hashCode() {
            return ((((this.prefill_tokens_per_s == null ? 0 : this.prefill_tokens_per_s.hashCode()) * 31) + (this.decode_tokens_per_s == null ? 0 : this.decode_tokens_per_s.hashCode())) * 31) + (this.num_prefill_tokens != null ? this.num_prefill_tokens.hashCode() : 0);
        }

        public String toString() {
            return "CompletionUsageExtra(prefill_tokens_per_s=" + this.prefill_tokens_per_s + ", decode_tokens_per_s=" + this.decode_tokens_per_s + ", num_prefill_tokens=" + this.num_prefill_tokens + ")";
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$CompletionUsageExtra$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$CompletionUsageExtra;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<CompletionUsageExtra> serializer() {
                return OpenAIProtocol$CompletionUsageExtra$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ CompletionUsageExtra(int seen0, Float prefill_tokens_per_s, Float decode_tokens_per_s, Integer num_prefill_tokens, SerializationConstructorMarker serializationConstructorMarker) {
            if ((seen0 & 1) == 0) {
                this.prefill_tokens_per_s = null;
            } else {
                this.prefill_tokens_per_s = prefill_tokens_per_s;
            }
            if ((seen0 & 2) == 0) {
                this.decode_tokens_per_s = null;
            } else {
                this.decode_tokens_per_s = decode_tokens_per_s;
            }
            if ((seen0 & 4) == 0) {
                this.num_prefill_tokens = null;
            } else {
                this.num_prefill_tokens = num_prefill_tokens;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$mlc4j(CompletionUsageExtra self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.prefill_tokens_per_s != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, FloatSerializer.INSTANCE, self.prefill_tokens_per_s);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.decode_tokens_per_s != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, FloatSerializer.INSTANCE, self.decode_tokens_per_s);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.num_prefill_tokens != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.num_prefill_tokens);
            }
        }

        public CompletionUsageExtra(Float prefill_tokens_per_s, Float decode_tokens_per_s, Integer num_prefill_tokens) {
            this.prefill_tokens_per_s = prefill_tokens_per_s;
            this.decode_tokens_per_s = decode_tokens_per_s;
            this.num_prefill_tokens = num_prefill_tokens;
        }

        public /* synthetic */ CompletionUsageExtra(Float f, Float f2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : f, (i & 2) != 0 ? null : f2, (i & 4) != 0 ? null : num);
        }

        public final Float getPrefill_tokens_per_s() {
            return this.prefill_tokens_per_s;
        }

        public final Float getDecode_tokens_per_s() {
            return this.decode_tokens_per_s;
        }

        public final Integer getNum_prefill_tokens() {
            return this.num_prefill_tokens;
        }

        public final String asTextLabel() {
            String outputText = "";
            if (this.prefill_tokens_per_s != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%.1f", Arrays.copyOf(new Object[]{this.prefill_tokens_per_s}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                outputText = "prefill: " + str + " tok/s";
            }
            if (this.decode_tokens_per_s != null) {
                if (outputText.length() > 0) {
                    outputText = outputText + ", ";
                }
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{this.decode_tokens_per_s}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return outputText + "decode: " + str2 + " tok/s";
            }
            return outputText;
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB=\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\rJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006)"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$CompletionUsage;", "", "prompt_tokens", "", "completion_tokens", "total_tokens", "extra", "Lai/mlc/mlcllm/OpenAIProtocol$CompletionUsageExtra;", "<init>", "(IIILai/mlc/mlcllm/OpenAIProtocol$CompletionUsageExtra;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIIILai/mlc/mlcllm/OpenAIProtocol$CompletionUsageExtra;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPrompt_tokens", "()I", "getCompletion_tokens", "getTotal_tokens", "getExtra", "()Lai/mlc/mlcllm/OpenAIProtocol$CompletionUsageExtra;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$mlc4j", "$serializer", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class CompletionUsage {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final int completion_tokens;
        private final CompletionUsageExtra extra;
        private final int prompt_tokens;
        private final int total_tokens;

        public static /* synthetic */ CompletionUsage copy$default(CompletionUsage completionUsage, int i, int i2, int i3, CompletionUsageExtra completionUsageExtra, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = completionUsage.prompt_tokens;
            }
            if ((i4 & 2) != 0) {
                i2 = completionUsage.completion_tokens;
            }
            if ((i4 & 4) != 0) {
                i3 = completionUsage.total_tokens;
            }
            if ((i4 & 8) != 0) {
                completionUsageExtra = completionUsage.extra;
            }
            return completionUsage.copy(i, i2, i3, completionUsageExtra);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPrompt_tokens() {
            return this.prompt_tokens;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCompletion_tokens() {
            return this.completion_tokens;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getTotal_tokens() {
            return this.total_tokens;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final CompletionUsageExtra getExtra() {
            return this.extra;
        }

        public final CompletionUsage copy(int prompt_tokens, int completion_tokens, int total_tokens, CompletionUsageExtra extra) {
            return new CompletionUsage(prompt_tokens, completion_tokens, total_tokens, extra);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CompletionUsage)) {
                return false;
            }
            CompletionUsage completionUsage = (CompletionUsage) other;
            return this.prompt_tokens == completionUsage.prompt_tokens && this.completion_tokens == completionUsage.completion_tokens && this.total_tokens == completionUsage.total_tokens && Intrinsics.areEqual(this.extra, completionUsage.extra);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.prompt_tokens) * 31) + Integer.hashCode(this.completion_tokens)) * 31) + Integer.hashCode(this.total_tokens)) * 31) + (this.extra == null ? 0 : this.extra.hashCode());
        }

        public String toString() {
            return "CompletionUsage(prompt_tokens=" + this.prompt_tokens + ", completion_tokens=" + this.completion_tokens + ", total_tokens=" + this.total_tokens + ", extra=" + this.extra + ")";
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$CompletionUsage$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$CompletionUsage;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<CompletionUsage> serializer() {
                return OpenAIProtocol$CompletionUsage$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ CompletionUsage(int seen0, int prompt_tokens, int completion_tokens, int total_tokens, CompletionUsageExtra extra, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (seen0 & 7)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 7, OpenAIProtocol$CompletionUsage$$serializer.INSTANCE.getDescriptor());
            }
            this.prompt_tokens = prompt_tokens;
            this.completion_tokens = completion_tokens;
            this.total_tokens = total_tokens;
            if ((seen0 & 8) == 0) {
                this.extra = null;
            } else {
                this.extra = extra;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$mlc4j(CompletionUsage self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeIntElement(serialDesc, 0, self.prompt_tokens);
            output.encodeIntElement(serialDesc, 1, self.completion_tokens);
            output.encodeIntElement(serialDesc, 2, self.total_tokens);
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.extra != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, OpenAIProtocol$CompletionUsageExtra$$serializer.INSTANCE, self.extra);
            }
        }

        public CompletionUsage(int prompt_tokens, int completion_tokens, int total_tokens, CompletionUsageExtra extra) {
            this.prompt_tokens = prompt_tokens;
            this.completion_tokens = completion_tokens;
            this.total_tokens = total_tokens;
            this.extra = extra;
        }

        public /* synthetic */ CompletionUsage(int i, int i2, int i3, CompletionUsageExtra completionUsageExtra, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, i3, (i4 & 8) != 0 ? null : completionUsageExtra);
        }

        public final int getPrompt_tokens() {
            return this.prompt_tokens;
        }

        public final int getCompletion_tokens() {
            return this.completion_tokens;
        }

        public final int getTotal_tokens() {
            return this.total_tokens;
        }

        public final CompletionUsageExtra getExtra() {
            return this.extra;
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001c\u001dB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J%\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0001¢\u0006\u0002\b\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$StreamOptions;", "", "include_usage", "", "<init>", "(Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInclude_usage", "()Z", "component1", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$mlc4j", "$serializer", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class StreamOptions {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final boolean include_usage;

        public StreamOptions() {
            this(false, 1, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ StreamOptions copy$default(StreamOptions streamOptions, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = streamOptions.include_usage;
            }
            return streamOptions.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getInclude_usage() {
            return this.include_usage;
        }

        public final StreamOptions copy(boolean include_usage) {
            return new StreamOptions(include_usage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StreamOptions) && this.include_usage == ((StreamOptions) other).include_usage;
        }

        public int hashCode() {
            return Boolean.hashCode(this.include_usage);
        }

        public String toString() {
            return "StreamOptions(include_usage=" + this.include_usage + ")";
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$StreamOptions$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$StreamOptions;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<StreamOptions> serializer() {
                return OpenAIProtocol$StreamOptions$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ StreamOptions(int seen0, boolean include_usage, SerializationConstructorMarker serializationConstructorMarker) {
            if ((seen0 & 1) == 0) {
                this.include_usage = false;
            } else {
                this.include_usage = include_usage;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$mlc4j(StreamOptions self, CompositeEncoder output, SerialDescriptor serialDesc) {
            boolean z = true;
            if (!output.shouldEncodeElementDefault(serialDesc, 0) && !self.include_usage) {
                z = false;
            }
            if (z) {
                output.encodeBooleanElement(serialDesc, 0, self.include_usage);
            }
        }

        public StreamOptions(boolean include_usage) {
            this.include_usage = include_usage;
        }

        public /* synthetic */ StreamOptions(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        public final boolean getInclude_usage() {
            return this.include_usage;
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002./B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bBA\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u00060"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionStreamResponseChoice;", "", "finish_reason", "", "index", "", "delta", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessage;", "lobprobs", "Lai/mlc/mlcllm/OpenAIProtocol$LogProbs;", "<init>", "(Ljava/lang/String;ILai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessage;Lai/mlc/mlcllm/OpenAIProtocol$LogProbs;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ILai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessage;Lai/mlc/mlcllm/OpenAIProtocol$LogProbs;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFinish_reason", "()Ljava/lang/String;", "setFinish_reason", "(Ljava/lang/String;)V", "getIndex", "()I", "getDelta", "()Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessage;", "getLobprobs", "()Lai/mlc/mlcllm/OpenAIProtocol$LogProbs;", "setLobprobs", "(Lai/mlc/mlcllm/OpenAIProtocol$LogProbs;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$mlc4j", "$serializer", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class ChatCompletionStreamResponseChoice {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final ChatCompletionMessage delta;
        private String finish_reason;
        private final int index;
        private LogProbs lobprobs;

        public static /* synthetic */ ChatCompletionStreamResponseChoice copy$default(ChatCompletionStreamResponseChoice chatCompletionStreamResponseChoice, String str, int i, ChatCompletionMessage chatCompletionMessage, LogProbs logProbs, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = chatCompletionStreamResponseChoice.finish_reason;
            }
            if ((i2 & 2) != 0) {
                i = chatCompletionStreamResponseChoice.index;
            }
            if ((i2 & 4) != 0) {
                chatCompletionMessage = chatCompletionStreamResponseChoice.delta;
            }
            if ((i2 & 8) != 0) {
                logProbs = chatCompletionStreamResponseChoice.lobprobs;
            }
            return chatCompletionStreamResponseChoice.copy(str, i, chatCompletionMessage, logProbs);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFinish_reason() {
            return this.finish_reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ChatCompletionMessage getDelta() {
            return this.delta;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LogProbs getLobprobs() {
            return this.lobprobs;
        }

        public final ChatCompletionStreamResponseChoice copy(String finish_reason, int index, ChatCompletionMessage delta, LogProbs lobprobs) {
            Intrinsics.checkNotNullParameter(delta, "delta");
            return new ChatCompletionStreamResponseChoice(finish_reason, index, delta, lobprobs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatCompletionStreamResponseChoice)) {
                return false;
            }
            ChatCompletionStreamResponseChoice chatCompletionStreamResponseChoice = (ChatCompletionStreamResponseChoice) other;
            return Intrinsics.areEqual(this.finish_reason, chatCompletionStreamResponseChoice.finish_reason) && this.index == chatCompletionStreamResponseChoice.index && Intrinsics.areEqual(this.delta, chatCompletionStreamResponseChoice.delta) && Intrinsics.areEqual(this.lobprobs, chatCompletionStreamResponseChoice.lobprobs);
        }

        public int hashCode() {
            return ((((((this.finish_reason == null ? 0 : this.finish_reason.hashCode()) * 31) + Integer.hashCode(this.index)) * 31) + this.delta.hashCode()) * 31) + (this.lobprobs != null ? this.lobprobs.hashCode() : 0);
        }

        public String toString() {
            return "ChatCompletionStreamResponseChoice(finish_reason=" + this.finish_reason + ", index=" + this.index + ", delta=" + this.delta + ", lobprobs=" + this.lobprobs + ")";
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionStreamResponseChoice$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionStreamResponseChoice;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ChatCompletionStreamResponseChoice> serializer() {
                return OpenAIProtocol$ChatCompletionStreamResponseChoice$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ChatCompletionStreamResponseChoice(int seen0, String finish_reason, int index, ChatCompletionMessage delta, LogProbs lobprobs, SerializationConstructorMarker serializationConstructorMarker) {
            if (6 != (seen0 & 6)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 6, OpenAIProtocol$ChatCompletionStreamResponseChoice$$serializer.INSTANCE.getDescriptor());
            }
            if ((seen0 & 1) == 0) {
                this.finish_reason = null;
            } else {
                this.finish_reason = finish_reason;
            }
            this.index = index;
            this.delta = delta;
            if ((seen0 & 8) == 0) {
                this.lobprobs = null;
            } else {
                this.lobprobs = lobprobs;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$mlc4j(ChatCompletionStreamResponseChoice self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.finish_reason != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.finish_reason);
            }
            output.encodeIntElement(serialDesc, 1, self.index);
            output.encodeSerializableElement(serialDesc, 2, OpenAIProtocol$ChatCompletionMessage$$serializer.INSTANCE, self.delta);
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.lobprobs != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, OpenAIProtocol$LogProbs$$serializer.INSTANCE, self.lobprobs);
            }
        }

        public ChatCompletionStreamResponseChoice(String finish_reason, int index, ChatCompletionMessage delta, LogProbs lobprobs) {
            Intrinsics.checkNotNullParameter(delta, "delta");
            this.finish_reason = finish_reason;
            this.index = index;
            this.delta = delta;
            this.lobprobs = lobprobs;
        }

        public /* synthetic */ ChatCompletionStreamResponseChoice(String str, int i, ChatCompletionMessage chatCompletionMessage, LogProbs logProbs, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, i, chatCompletionMessage, (i2 & 8) != 0 ? null : logProbs);
        }

        public final String getFinish_reason() {
            return this.finish_reason;
        }

        public final void setFinish_reason(String str) {
            this.finish_reason = str;
        }

        public final int getIndex() {
            return this.index;
        }

        public final ChatCompletionMessage getDelta() {
            return this.delta;
        }

        public final LogProbs getLobprobs() {
            return this.lobprobs;
        }

        public final void setLobprobs(LogProbs logProbs) {
            this.lobprobs = logProbs;
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0002=>BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fBg\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0013J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003Jb\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\bHÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001J%\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00002\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0001¢\u0006\u0002\b<R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010!R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010!R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006?"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionStreamResponse;", "", "id", "", "choices", "", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionStreamResponseChoice;", "created", "", "model", "system_fingerprint", "object", "usage", "Lai/mlc/mlcllm/OpenAIProtocol$CompletionUsage;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lai/mlc/mlcllm/OpenAIProtocol$CompletionUsage;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lai/mlc/mlcllm/OpenAIProtocol$CompletionUsage;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getChoices", "()Ljava/util/List;", "setChoices", "(Ljava/util/List;)V", "getCreated", "()Ljava/lang/Integer;", "setCreated", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getModel", "setModel", "(Ljava/lang/String;)V", "getSystem_fingerprint", "getObject", "setObject", "getUsage", "()Lai/mlc/mlcllm/OpenAIProtocol$CompletionUsage;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lai/mlc/mlcllm/OpenAIProtocol$CompletionUsage;)Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionStreamResponse;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$mlc4j", "$serializer", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class ChatCompletionStreamResponse {
        private List<ChatCompletionStreamResponseChoice> choices;
        private Integer created;
        private final String id;
        private String model;
        private String object;
        private final String system_fingerprint;
        private final CompletionUsage usage;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ai.mlc.mlcllm.OpenAIProtocol$ChatCompletionStreamResponse$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenAIProtocol.ChatCompletionStreamResponse._childSerializers$_anonymous_();
            }
        }), null, null, null, null, null};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ChatCompletionStreamResponse copy$default(ChatCompletionStreamResponse chatCompletionStreamResponse, String str, List list, Integer num, String str2, String str3, String str4, CompletionUsage completionUsage, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chatCompletionStreamResponse.id;
            }
            if ((i & 2) != 0) {
                list = chatCompletionStreamResponse.choices;
            }
            if ((i & 4) != 0) {
                num = chatCompletionStreamResponse.created;
            }
            if ((i & 8) != 0) {
                str2 = chatCompletionStreamResponse.model;
            }
            if ((i & 16) != 0) {
                str3 = chatCompletionStreamResponse.system_fingerprint;
            }
            if ((i & 32) != 0) {
                str4 = chatCompletionStreamResponse.object;
            }
            if ((i & 64) != 0) {
                completionUsage = chatCompletionStreamResponse.usage;
            }
            String str5 = str4;
            CompletionUsage completionUsage2 = completionUsage;
            String str6 = str3;
            Integer num2 = num;
            return chatCompletionStreamResponse.copy(str, list, num2, str2, str6, str5, completionUsage2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final List<ChatCompletionStreamResponseChoice> component2() {
            return this.choices;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getCreated() {
            return this.created;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSystem_fingerprint() {
            return this.system_fingerprint;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getObject() {
            return this.object;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final CompletionUsage getUsage() {
            return this.usage;
        }

        public final ChatCompletionStreamResponse copy(String id, List<ChatCompletionStreamResponseChoice> choices, Integer created, String model, String system_fingerprint, String object, CompletionUsage usage) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(choices, "choices");
            Intrinsics.checkNotNullParameter(system_fingerprint, "system_fingerprint");
            return new ChatCompletionStreamResponse(id, choices, created, model, system_fingerprint, object, usage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatCompletionStreamResponse)) {
                return false;
            }
            ChatCompletionStreamResponse chatCompletionStreamResponse = (ChatCompletionStreamResponse) other;
            return Intrinsics.areEqual(this.id, chatCompletionStreamResponse.id) && Intrinsics.areEqual(this.choices, chatCompletionStreamResponse.choices) && Intrinsics.areEqual(this.created, chatCompletionStreamResponse.created) && Intrinsics.areEqual(this.model, chatCompletionStreamResponse.model) && Intrinsics.areEqual(this.system_fingerprint, chatCompletionStreamResponse.system_fingerprint) && Intrinsics.areEqual(this.object, chatCompletionStreamResponse.object) && Intrinsics.areEqual(this.usage, chatCompletionStreamResponse.usage);
        }

        public int hashCode() {
            return (((((((((((this.id.hashCode() * 31) + this.choices.hashCode()) * 31) + (this.created == null ? 0 : this.created.hashCode())) * 31) + (this.model == null ? 0 : this.model.hashCode())) * 31) + this.system_fingerprint.hashCode()) * 31) + (this.object == null ? 0 : this.object.hashCode())) * 31) + (this.usage != null ? this.usage.hashCode() : 0);
        }

        public String toString() {
            return "ChatCompletionStreamResponse(id=" + this.id + ", choices=" + this.choices + ", created=" + this.created + ", model=" + this.model + ", system_fingerprint=" + this.system_fingerprint + ", object=" + this.object + ", usage=" + this.usage + ")";
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionStreamResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionStreamResponse;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ChatCompletionStreamResponse> serializer() {
                return OpenAIProtocol$ChatCompletionStreamResponse$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ChatCompletionStreamResponse(int seen0, String id, List choices, Integer created, String model, String system_fingerprint, String object, CompletionUsage usage, SerializationConstructorMarker serializationConstructorMarker) {
            if (17 != (seen0 & 17)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 17, OpenAIProtocol$ChatCompletionStreamResponse$$serializer.INSTANCE.getDescriptor());
            }
            this.id = id;
            if ((seen0 & 2) == 0) {
                this.choices = CollectionsKt.emptyList();
            } else {
                this.choices = choices;
            }
            if ((seen0 & 4) == 0) {
                this.created = null;
            } else {
                this.created = created;
            }
            if ((seen0 & 8) == 0) {
                this.model = null;
            } else {
                this.model = model;
            }
            this.system_fingerprint = system_fingerprint;
            if ((seen0 & 32) == 0) {
                this.object = null;
            } else {
                this.object = object;
            }
            if ((seen0 & 64) == 0) {
                this.usage = null;
            } else {
                this.usage = usage;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(OpenAIProtocol$ChatCompletionStreamResponseChoice$$serializer.INSTANCE);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$mlc4j(ChatCompletionStreamResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.id);
            if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.choices, CollectionsKt.emptyList())) {
                output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.choices);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.created != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.created);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.model != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.model);
            }
            output.encodeStringElement(serialDesc, 4, self.system_fingerprint);
            if (output.shouldEncodeElementDefault(serialDesc, 5) || self.object != null) {
                output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.object);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 6) || self.usage != null) {
                output.encodeNullableSerializableElement(serialDesc, 6, OpenAIProtocol$CompletionUsage$$serializer.INSTANCE, self.usage);
            }
        }

        public ChatCompletionStreamResponse(String id, List<ChatCompletionStreamResponseChoice> choices, Integer created, String model, String system_fingerprint, String object, CompletionUsage usage) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(choices, "choices");
            Intrinsics.checkNotNullParameter(system_fingerprint, "system_fingerprint");
            this.id = id;
            this.choices = choices;
            this.created = created;
            this.model = model;
            this.system_fingerprint = system_fingerprint;
            this.object = object;
            this.usage = usage;
        }

        public /* synthetic */ ChatCompletionStreamResponse(String str, List list, Integer num, String str2, String str3, String str4, CompletionUsage completionUsage, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str2, str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : completionUsage);
        }

        public final String getId() {
            return this.id;
        }

        public final List<ChatCompletionStreamResponseChoice> getChoices() {
            return this.choices;
        }

        public final void setChoices(List<ChatCompletionStreamResponseChoice> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.choices = list;
        }

        public final Integer getCreated() {
            return this.created;
        }

        public final void setCreated(Integer num) {
            this.created = num;
        }

        public final String getModel() {
            return this.model;
        }

        public final void setModel(String str) {
            this.model = str;
        }

        public final String getSystem_fingerprint() {
            return this.system_fingerprint;
        }

        public final String getObject() {
            return this.object;
        }

        public final void setObject(String str) {
            this.object = str;
        }

        public final CompletionUsage getUsage() {
            return this.usage;
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 b2\u00020\u0001:\u0002abBñ\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fBå\u0001\b\u0010\u0012\u0006\u0010 \u001a\u00020\r\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u000b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b\u001e\u0010#J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010D\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010)J\t\u0010E\u001a\u00020\u000bHÆ\u0003J\t\u0010F\u001a\u00020\rHÆ\u0003J\u0017\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fHÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u00103J\t\u0010I\u001a\u00020\rHÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u00103J\u0011\u0010K\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u000bHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u0010\u0010N\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010O\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010)J\u0011\u0010P\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u001dHÆ\u0003Jú\u0001\u0010S\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÆ\u0001¢\u0006\u0002\u0010TJ\u0013\u0010U\u001a\u00020\u000b2\b\u0010V\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010W\u001a\u00020\rHÖ\u0001J\t\u0010X\u001a\u00020\u0006HÖ\u0001J%\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\u00002\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020_H\u0001¢\u0006\u0002\b`R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010*\u001a\u0004\b+\u0010)R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001f\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103R\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b5\u0010/R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u00104\u001a\u0004\b6\u00103R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010%R\u0011\u0010\u0014\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b8\u0010-R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010*\u001a\u0004\b;\u0010)R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010*\u001a\u0004\b<\u0010)R\u0019\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010%R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b>\u0010'R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@¨\u0006c"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRequest;", "", "messages", "", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionMessage;", "model", "", "frequency_penalty", "", "presence_penalty", "logprobs", "", "top_logprobs", "", "logit_bias", "", "max_tokens", "n", "seed", "stop", "stream", "stream_options", "Lai/mlc/mlcllm/OpenAIProtocol$StreamOptions;", "temperature", "top_p", "tools", "Lai/mlc/mlcllm/OpenAIProtocol$ChatTool;", "user", "response_format", "Lai/mlc/mlcllm/OpenAIProtocol$ResponseFormat;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;ZILjava/util/Map;Ljava/lang/Integer;ILjava/lang/Integer;Ljava/util/List;ZLai/mlc/mlcllm/OpenAIProtocol$StreamOptions;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/String;Lai/mlc/mlcllm/OpenAIProtocol$ResponseFormat;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;ZILjava/util/Map;Ljava/lang/Integer;ILjava/lang/Integer;Ljava/util/List;ZLai/mlc/mlcllm/OpenAIProtocol$StreamOptions;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/String;Lai/mlc/mlcllm/OpenAIProtocol$ResponseFormat;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMessages", "()Ljava/util/List;", "getModel", "()Ljava/lang/String;", "getFrequency_penalty", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getPresence_penalty", "getLogprobs", "()Z", "getTop_logprobs", "()I", "getLogit_bias", "()Ljava/util/Map;", "getMax_tokens", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getN", "getSeed", "getStop", "getStream", "getStream_options", "()Lai/mlc/mlcllm/OpenAIProtocol$StreamOptions;", "getTemperature", "getTop_p", "getTools", "getUser", "getResponse_format", "()Lai/mlc/mlcllm/OpenAIProtocol$ResponseFormat;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;ZILjava/util/Map;Ljava/lang/Integer;ILjava/lang/Integer;Ljava/util/List;ZLai/mlc/mlcllm/OpenAIProtocol$StreamOptions;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/String;Lai/mlc/mlcllm/OpenAIProtocol$ResponseFormat;)Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRequest;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$mlc4j", "$serializer", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class ChatCompletionRequest {
        private final Float frequency_penalty;
        private final Map<Integer, Float> logit_bias;
        private final boolean logprobs;
        private final Integer max_tokens;
        private final List<ChatCompletionMessage> messages;
        private final String model;
        private final int n;
        private final Float presence_penalty;
        private final ResponseFormat response_format;
        private final Integer seed;
        private final List<String> stop;
        private final boolean stream;
        private final StreamOptions stream_options;
        private final Float temperature;
        private final List<ChatTool> tools;
        private final int top_logprobs;
        private final Float top_p;
        private final String user;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ai.mlc.mlcllm.OpenAIProtocol$ChatCompletionRequest$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenAIProtocol.ChatCompletionRequest._childSerializers$_anonymous_();
            }
        }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ai.mlc.mlcllm.OpenAIProtocol$ChatCompletionRequest$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenAIProtocol.ChatCompletionRequest._childSerializers$_anonymous_$0();
            }
        }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ai.mlc.mlcllm.OpenAIProtocol$ChatCompletionRequest$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenAIProtocol.ChatCompletionRequest._childSerializers$_anonymous_$1();
            }
        }), null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ai.mlc.mlcllm.OpenAIProtocol$ChatCompletionRequest$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenAIProtocol.ChatCompletionRequest._childSerializers$_anonymous_$2();
            }
        }), null, null};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ChatCompletionRequest copy$default(ChatCompletionRequest chatCompletionRequest, List list, String str, Float f, Float f2, boolean z, int i, Map map, Integer num, int i2, Integer num2, List list2, boolean z2, StreamOptions streamOptions, Float f3, Float f4, List list3, String str2, ResponseFormat responseFormat, int i3, Object obj) {
            ResponseFormat responseFormat2;
            String str3;
            List list4 = (i3 & 1) != 0 ? chatCompletionRequest.messages : list;
            String str4 = (i3 & 2) != 0 ? chatCompletionRequest.model : str;
            Float f5 = (i3 & 4) != 0 ? chatCompletionRequest.frequency_penalty : f;
            Float f6 = (i3 & 8) != 0 ? chatCompletionRequest.presence_penalty : f2;
            boolean z3 = (i3 & 16) != 0 ? chatCompletionRequest.logprobs : z;
            int i4 = (i3 & 32) != 0 ? chatCompletionRequest.top_logprobs : i;
            Map map2 = (i3 & 64) != 0 ? chatCompletionRequest.logit_bias : map;
            Integer num3 = (i3 & 128) != 0 ? chatCompletionRequest.max_tokens : num;
            int i5 = (i3 & 256) != 0 ? chatCompletionRequest.n : i2;
            Integer num4 = (i3 & 512) != 0 ? chatCompletionRequest.seed : num2;
            List list5 = (i3 & 1024) != 0 ? chatCompletionRequest.stop : list2;
            boolean z4 = (i3 & 2048) != 0 ? chatCompletionRequest.stream : z2;
            StreamOptions streamOptions2 = (i3 & 4096) != 0 ? chatCompletionRequest.stream_options : streamOptions;
            Float f7 = (i3 & 8192) != 0 ? chatCompletionRequest.temperature : f3;
            List list6 = list4;
            Float f8 = (i3 & 16384) != 0 ? chatCompletionRequest.top_p : f4;
            List list7 = (i3 & 32768) != 0 ? chatCompletionRequest.tools : list3;
            String str5 = (i3 & 65536) != 0 ? chatCompletionRequest.user : str2;
            if ((i3 & 131072) != 0) {
                str3 = str5;
                responseFormat2 = chatCompletionRequest.response_format;
            } else {
                responseFormat2 = responseFormat;
                str3 = str5;
            }
            return chatCompletionRequest.copy(list6, str4, f5, f6, z3, i4, map2, num3, i5, num4, list5, z4, streamOptions2, f7, f8, list7, str3, responseFormat2);
        }

        public final List<ChatCompletionMessage> component1() {
            return this.messages;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Integer getSeed() {
            return this.seed;
        }

        public final List<String> component11() {
            return this.stop;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final boolean getStream() {
            return this.stream;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final StreamOptions getStream_options() {
            return this.stream_options;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final Float getTemperature() {
            return this.temperature;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final Float getTop_p() {
            return this.top_p;
        }

        public final List<ChatTool> component16() {
            return this.tools;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final String getUser() {
            return this.user;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final ResponseFormat getResponse_format() {
            return this.response_format;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Float getFrequency_penalty() {
            return this.frequency_penalty;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Float getPresence_penalty() {
            return this.presence_penalty;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getLogprobs() {
            return this.logprobs;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getTop_logprobs() {
            return this.top_logprobs;
        }

        public final Map<Integer, Float> component7() {
            return this.logit_bias;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Integer getMax_tokens() {
            return this.max_tokens;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getN() {
            return this.n;
        }

        public final ChatCompletionRequest copy(List<ChatCompletionMessage> messages, String model, Float frequency_penalty, Float presence_penalty, boolean logprobs, int top_logprobs, Map<Integer, Float> logit_bias, Integer max_tokens, int n, Integer seed, List<String> stop, boolean stream, StreamOptions stream_options, Float temperature, Float top_p, List<ChatTool> tools, String user, ResponseFormat response_format) {
            Intrinsics.checkNotNullParameter(messages, "messages");
            return new ChatCompletionRequest(messages, model, frequency_penalty, presence_penalty, logprobs, top_logprobs, logit_bias, max_tokens, n, seed, stop, stream, stream_options, temperature, top_p, tools, user, response_format);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatCompletionRequest)) {
                return false;
            }
            ChatCompletionRequest chatCompletionRequest = (ChatCompletionRequest) other;
            return Intrinsics.areEqual(this.messages, chatCompletionRequest.messages) && Intrinsics.areEqual(this.model, chatCompletionRequest.model) && Intrinsics.areEqual((Object) this.frequency_penalty, (Object) chatCompletionRequest.frequency_penalty) && Intrinsics.areEqual((Object) this.presence_penalty, (Object) chatCompletionRequest.presence_penalty) && this.logprobs == chatCompletionRequest.logprobs && this.top_logprobs == chatCompletionRequest.top_logprobs && Intrinsics.areEqual(this.logit_bias, chatCompletionRequest.logit_bias) && Intrinsics.areEqual(this.max_tokens, chatCompletionRequest.max_tokens) && this.n == chatCompletionRequest.n && Intrinsics.areEqual(this.seed, chatCompletionRequest.seed) && Intrinsics.areEqual(this.stop, chatCompletionRequest.stop) && this.stream == chatCompletionRequest.stream && Intrinsics.areEqual(this.stream_options, chatCompletionRequest.stream_options) && Intrinsics.areEqual((Object) this.temperature, (Object) chatCompletionRequest.temperature) && Intrinsics.areEqual((Object) this.top_p, (Object) chatCompletionRequest.top_p) && Intrinsics.areEqual(this.tools, chatCompletionRequest.tools) && Intrinsics.areEqual(this.user, chatCompletionRequest.user) && Intrinsics.areEqual(this.response_format, chatCompletionRequest.response_format);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((((this.messages.hashCode() * 31) + (this.model == null ? 0 : this.model.hashCode())) * 31) + (this.frequency_penalty == null ? 0 : this.frequency_penalty.hashCode())) * 31) + (this.presence_penalty == null ? 0 : this.presence_penalty.hashCode())) * 31) + Boolean.hashCode(this.logprobs)) * 31) + Integer.hashCode(this.top_logprobs)) * 31) + (this.logit_bias == null ? 0 : this.logit_bias.hashCode())) * 31) + (this.max_tokens == null ? 0 : this.max_tokens.hashCode())) * 31) + Integer.hashCode(this.n)) * 31) + (this.seed == null ? 0 : this.seed.hashCode())) * 31) + (this.stop == null ? 0 : this.stop.hashCode())) * 31) + Boolean.hashCode(this.stream)) * 31) + (this.stream_options == null ? 0 : this.stream_options.hashCode())) * 31) + (this.temperature == null ? 0 : this.temperature.hashCode())) * 31) + (this.top_p == null ? 0 : this.top_p.hashCode())) * 31) + (this.tools == null ? 0 : this.tools.hashCode())) * 31) + (this.user == null ? 0 : this.user.hashCode())) * 31) + (this.response_format != null ? this.response_format.hashCode() : 0);
        }

        public String toString() {
            return "ChatCompletionRequest(messages=" + this.messages + ", model=" + this.model + ", frequency_penalty=" + this.frequency_penalty + ", presence_penalty=" + this.presence_penalty + ", logprobs=" + this.logprobs + ", top_logprobs=" + this.top_logprobs + ", logit_bias=" + this.logit_bias + ", max_tokens=" + this.max_tokens + ", n=" + this.n + ", seed=" + this.seed + ", stop=" + this.stop + ", stream=" + this.stream + ", stream_options=" + this.stream_options + ", temperature=" + this.temperature + ", top_p=" + this.top_p + ", tools=" + this.tools + ", user=" + this.user + ", response_format=" + this.response_format + ")";
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$ChatCompletionRequest;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ChatCompletionRequest> serializer() {
                return OpenAIProtocol$ChatCompletionRequest$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ChatCompletionRequest(int seen0, List messages, String model, Float frequency_penalty, Float presence_penalty, boolean logprobs, int top_logprobs, Map logit_bias, Integer max_tokens, int n, Integer seed, List stop, boolean stream, StreamOptions stream_options, Float temperature, Float top_p, List tools, String user, ResponseFormat response_format, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (seen0 & 1)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 1, OpenAIProtocol$ChatCompletionRequest$$serializer.INSTANCE.getDescriptor());
            }
            this.messages = messages;
            if ((seen0 & 2) == 0) {
                this.model = null;
            } else {
                this.model = model;
            }
            if ((seen0 & 4) == 0) {
                this.frequency_penalty = null;
            } else {
                this.frequency_penalty = frequency_penalty;
            }
            if ((seen0 & 8) == 0) {
                this.presence_penalty = null;
            } else {
                this.presence_penalty = presence_penalty;
            }
            if ((seen0 & 16) == 0) {
                this.logprobs = false;
            } else {
                this.logprobs = logprobs;
            }
            if ((seen0 & 32) == 0) {
                this.top_logprobs = 0;
            } else {
                this.top_logprobs = top_logprobs;
            }
            if ((seen0 & 64) == 0) {
                this.logit_bias = null;
            } else {
                this.logit_bias = logit_bias;
            }
            if ((seen0 & 128) == 0) {
                this.max_tokens = null;
            } else {
                this.max_tokens = max_tokens;
            }
            if ((seen0 & 256) == 0) {
                this.n = 1;
            } else {
                this.n = n;
            }
            if ((seen0 & 512) == 0) {
                this.seed = null;
            } else {
                this.seed = seed;
            }
            if ((seen0 & 1024) == 0) {
                this.stop = null;
            } else {
                this.stop = stop;
            }
            if ((seen0 & 2048) == 0) {
                this.stream = true;
            } else {
                this.stream = stream;
            }
            if ((seen0 & 4096) == 0) {
                this.stream_options = null;
            } else {
                this.stream_options = stream_options;
            }
            if ((seen0 & 8192) == 0) {
                this.temperature = null;
            } else {
                this.temperature = temperature;
            }
            if ((seen0 & 16384) == 0) {
                this.top_p = null;
            } else {
                this.top_p = top_p;
            }
            if ((seen0 & 32768) == 0) {
                this.tools = null;
            } else {
                this.tools = tools;
            }
            if ((seen0 & 65536) == 0) {
                this.user = null;
            } else {
                this.user = user;
            }
            if ((seen0 & 131072) == 0) {
                this.response_format = null;
            } else {
                this.response_format = response_format;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(OpenAIProtocol$ChatCompletionMessage$$serializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new LinkedHashMapSerializer(IntSerializer.INSTANCE, FloatSerializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
            return new ArrayListSerializer(StringSerializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
            return new ArrayListSerializer(OpenAIProtocol$ChatTool$$serializer.INSTANCE);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$mlc4j(ChatCompletionRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.messages);
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.model != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.model);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.frequency_penalty != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, FloatSerializer.INSTANCE, self.frequency_penalty);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.presence_penalty != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, FloatSerializer.INSTANCE, self.presence_penalty);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.logprobs) {
                output.encodeBooleanElement(serialDesc, 4, self.logprobs);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 5) || self.top_logprobs != 0) {
                output.encodeIntElement(serialDesc, 5, self.top_logprobs);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 6) || self.logit_bias != null) {
                output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.logit_bias);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 7) || self.max_tokens != null) {
                output.encodeNullableSerializableElement(serialDesc, 7, IntSerializer.INSTANCE, self.max_tokens);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 8) || self.n != 1) {
                output.encodeIntElement(serialDesc, 8, self.n);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 9) || self.seed != null) {
                output.encodeNullableSerializableElement(serialDesc, 9, IntSerializer.INSTANCE, self.seed);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 10) || self.stop != null) {
                output.encodeNullableSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.stop);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 11) || !self.stream) {
                output.encodeBooleanElement(serialDesc, 11, self.stream);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 12) || self.stream_options != null) {
                output.encodeNullableSerializableElement(serialDesc, 12, OpenAIProtocol$StreamOptions$$serializer.INSTANCE, self.stream_options);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 13) || self.temperature != null) {
                output.encodeNullableSerializableElement(serialDesc, 13, FloatSerializer.INSTANCE, self.temperature);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 14) || self.top_p != null) {
                output.encodeNullableSerializableElement(serialDesc, 14, FloatSerializer.INSTANCE, self.top_p);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 15) || self.tools != null) {
                output.encodeNullableSerializableElement(serialDesc, 15, lazyArr[15].getValue(), self.tools);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 16) || self.user != null) {
                output.encodeNullableSerializableElement(serialDesc, 16, StringSerializer.INSTANCE, self.user);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 17) || self.response_format != null) {
                output.encodeNullableSerializableElement(serialDesc, 17, OpenAIProtocol$ResponseFormat$$serializer.INSTANCE, self.response_format);
            }
        }

        public ChatCompletionRequest(List<ChatCompletionMessage> messages, String model, Float frequency_penalty, Float presence_penalty, boolean logprobs, int top_logprobs, Map<Integer, Float> map, Integer max_tokens, int n, Integer seed, List<String> list, boolean stream, StreamOptions stream_options, Float temperature, Float top_p, List<ChatTool> list2, String user, ResponseFormat response_format) {
            Intrinsics.checkNotNullParameter(messages, "messages");
            this.messages = messages;
            this.model = model;
            this.frequency_penalty = frequency_penalty;
            this.presence_penalty = presence_penalty;
            this.logprobs = logprobs;
            this.top_logprobs = top_logprobs;
            this.logit_bias = map;
            this.max_tokens = max_tokens;
            this.n = n;
            this.seed = seed;
            this.stop = list;
            this.stream = stream;
            this.stream_options = stream_options;
            this.temperature = temperature;
            this.top_p = top_p;
            this.tools = list2;
            this.user = user;
            this.response_format = response_format;
        }

        public /* synthetic */ ChatCompletionRequest(List list, String str, Float f, Float f2, boolean z, int i, Map map, Integer num, int i2, Integer num2, List list2, boolean z2, StreamOptions streamOptions, Float f3, Float f4, List list3, String str2, ResponseFormat responseFormat, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? null : f, (i3 & 8) != 0 ? null : f2, (i3 & 16) != 0 ? false : z, (i3 & 32) == 0 ? i : 0, (i3 & 64) != 0 ? null : map, (i3 & 128) != 0 ? null : num, (i3 & 256) != 0 ? 1 : i2, (i3 & 512) != 0 ? null : num2, (i3 & 1024) != 0 ? null : list2, (i3 & 2048) == 0 ? z2 : true, (i3 & 4096) != 0 ? null : streamOptions, (i3 & 8192) != 0 ? null : f3, (i3 & 16384) != 0 ? null : f4, (i3 & 32768) != 0 ? null : list3, (i3 & 65536) != 0 ? null : str2, (i3 & 131072) == 0 ? responseFormat : null);
        }

        public final List<ChatCompletionMessage> getMessages() {
            return this.messages;
        }

        public final String getModel() {
            return this.model;
        }

        public final Float getFrequency_penalty() {
            return this.frequency_penalty;
        }

        public final Float getPresence_penalty() {
            return this.presence_penalty;
        }

        public final boolean getLogprobs() {
            return this.logprobs;
        }

        public final int getTop_logprobs() {
            return this.top_logprobs;
        }

        public final Map<Integer, Float> getLogit_bias() {
            return this.logit_bias;
        }

        public final Integer getMax_tokens() {
            return this.max_tokens;
        }

        public final int getN() {
            return this.n;
        }

        public final Integer getSeed() {
            return this.seed;
        }

        public final List<String> getStop() {
            return this.stop;
        }

        public final boolean getStream() {
            return this.stream;
        }

        public final StreamOptions getStream_options() {
            return this.stream_options;
        }

        public final Float getTemperature() {
            return this.temperature;
        }

        public final Float getTop_p() {
            return this.top_p;
        }

        public final List<ChatTool> getTools() {
            return this.tools;
        }

        public final String getUser() {
            return this.user;
        }

        public final ResponseFormat getResponse_format() {
            return this.response_format;
        }
    }

    /* JADX INFO: compiled from: OpenAIProtocol.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0002\u001f B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J%\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\b\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006!"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ResponseFormat;", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", "schema", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Ljava/lang/String;", "getSchema", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$mlc4j", "$serializer", "Companion", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class ResponseFormat {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String schema;
        private final String type;

        public static /* synthetic */ ResponseFormat copy$default(ResponseFormat responseFormat, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = responseFormat.type;
            }
            if ((i & 2) != 0) {
                str2 = responseFormat.schema;
            }
            return responseFormat.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSchema() {
            return this.schema;
        }

        public final ResponseFormat copy(String type, String schema) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new ResponseFormat(type, schema);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResponseFormat)) {
                return false;
            }
            ResponseFormat responseFormat = (ResponseFormat) other;
            return Intrinsics.areEqual(this.type, responseFormat.type) && Intrinsics.areEqual(this.schema, responseFormat.schema);
        }

        public int hashCode() {
            return (this.type.hashCode() * 31) + (this.schema == null ? 0 : this.schema.hashCode());
        }

        public String toString() {
            return "ResponseFormat(type=" + this.type + ", schema=" + this.schema + ")";
        }

        /* JADX INFO: compiled from: OpenAIProtocol.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lai/mlc/mlcllm/OpenAIProtocol$ResponseFormat$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lai/mlc/mlcllm/OpenAIProtocol$ResponseFormat;", "mlc4j"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ResponseFormat> serializer() {
                return OpenAIProtocol$ResponseFormat$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ResponseFormat(int seen0, String type, String schema, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (seen0 & 1)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 1, OpenAIProtocol$ResponseFormat$$serializer.INSTANCE.getDescriptor());
            }
            this.type = type;
            if ((seen0 & 2) == 0) {
                this.schema = null;
            } else {
                this.schema = schema;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$mlc4j(ResponseFormat self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.type);
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.schema != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.schema);
            }
        }

        public ResponseFormat(String type, String schema) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            this.schema = schema;
        }

        public /* synthetic */ ResponseFormat(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2);
        }

        public final String getType() {
            return this.type;
        }

        public final String getSchema() {
            return this.schema;
        }
    }
}
