package com.aiquantx.airuntime;

import androidx.compose.animation.core.AnimationKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.core.LocalModelRuntime;
import com.aiquantx.core.ModelDescriptor;
import com.aiquantx.core.ModelId;
import com.aiquantx.core.RuntimeMetrics;
import com.aiquantx.core.RuntimeResult;
import java.io.File;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: QwenNativeRuntime.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0013J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u001e\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u001cJ2\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00052\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00160\u001fH\u0096@¢\u0006\u0002\u0010 J\u000e\u0010!\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\"J\b\u0010#\u001a\u00020\u0018H\u0016J\u0006\u0010$\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/aiquantx/airuntime/QwenNativeRuntime;", "Lcom/aiquantx/core/LocalModelRuntime;", "native", "Lcom/aiquantx/airuntime/NativeRuntime;", "maxCpuThreads", "", "<init>", "(Lcom/aiquantx/airuntime/NativeRuntime;I)V", "loaded", "Ljava/util/concurrent/atomic/AtomicBoolean;", "activeModelId", "Lcom/aiquantx/core/ModelId;", "load", "Lcom/aiquantx/core/RuntimeResult;", "model", "Lcom/aiquantx/core/ModelDescriptor;", "absolutePath", "", "contextTokens", "(Lcom/aiquantx/core/ModelDescriptor;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelRequested", "cancelGeneration", "", "resetGenerationCancellation", "", "generate", "prompt", "maxTokens", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateStream", "onToken", "Lkotlin/Function1;", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isLoaded", "version", "ai-runtime"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class QwenNativeRuntime implements LocalModelRuntime {
    private volatile ModelId activeModelId;
    private final AtomicBoolean cancelRequested;
    private final AtomicBoolean loaded;
    private final int maxCpuThreads;
    private final NativeRuntime native;

    /* JADX WARN: Multi-variable type inference failed */
    public QwenNativeRuntime() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public QwenNativeRuntime(NativeRuntime nativeRuntime, int maxCpuThreads) {
        Intrinsics.checkNotNullParameter(nativeRuntime, "native");
        this.native = nativeRuntime;
        this.maxCpuThreads = maxCpuThreads;
        this.loaded = new AtomicBoolean(false);
        this.cancelRequested = new AtomicBoolean(false);
    }

    public /* synthetic */ QwenNativeRuntime(NativeRuntime nativeRuntime, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new NativeRuntime() : nativeRuntime, (i2 & 2) != 0 ? RangesKt.coerceAtLeast(Runtime.getRuntime().availableProcessors(), 1) : i);
    }

    /* JADX INFO: renamed from: com.aiquantx.airuntime.QwenNativeRuntime$load$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: QwenNativeRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/aiquantx/core/RuntimeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.airuntime.QwenNativeRuntime$load$2", f = "QwenNativeRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C04082 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RuntimeResult>, Object> {
        final /* synthetic */ String $absolutePath;
        final /* synthetic */ int $contextTokens;
        final /* synthetic */ ModelDescriptor $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04082(ModelDescriptor modelDescriptor, int i, String str, Continuation<? super C04082> continuation) {
            super(2, continuation);
            this.$model = modelDescriptor;
            this.$contextTokens = i;
            this.$absolutePath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QwenNativeRuntime.this.new C04082(this.$model, this.$contextTokens, this.$absolutePath, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RuntimeResult> continuation) {
            return ((C04082) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!NativeRuntime.INSTANCE.getLibraryAvailable()) {
                        QwenNativeRuntime.this.activeModelId = null;
                        QwenNativeRuntime.this.loaded.set(false);
                        return new RuntimeResult.Failure("NATIVE_LIBRARY_UNAVAILABLE", "مكتبة محرك الذكاء الاصطناعي غير موجودة في حزمة التطبيق");
                    }
                    if (!SetsKt.setOf((Object[]) new ModelId[]{ModelId.QWEN_3_5_2B, ModelId.QWEN_3_0_6B_REVIEWER}).contains(this.$model.getId()) || !new Regex("[0-9a-fA-F]{64}").matches(this.$model.getExpectedSha256()) || this.$model.getExpectedSizeBytes() <= 0) {
                        return new RuntimeResult.Failure("MODEL_NOT_ALLOWED", "Only the pinned Qwen3.5-2B model is supported");
                    }
                    if (!(512 <= this.$contextTokens && this.$contextTokens < 2049)) {
                        return new RuntimeResult.Failure("CONTEXT_OUT_OF_RANGE", "حجم السياق يجب أن يكون بين 512 و2048");
                    }
                    File file = new File(this.$absolutePath);
                    if (!file.isFile() || !file.canRead()) {
                        return new RuntimeResult.Failure("MODEL_FILE_UNREADABLE", "ملف النموذج غير قابل للقراءة");
                    }
                    long startNanos = System.nanoTime();
                    QwenNativeRuntime.this.activeModelId = this.$model.getId();
                    try {
                        int threadCount = QwenNativeRuntime.this.maxCpuThreads;
                        NativeRuntime nativeRuntime = QwenNativeRuntime.this.native;
                        String absolutePath = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        String nativeError = nativeRuntime.nativeLoadModel(absolutePath, this.$model.getId().name(), this.$contextTokens, threadCount);
                        long elapsed = (System.nanoTime() - startNanos) / AnimationKt.MillisToNanos;
                        try {
                            boolean nativeConfirmedLoaded = QwenNativeRuntime.this.native.nativeIsLoaded();
                            if ((nativeError.length() > 0) || !nativeConfirmedLoaded) {
                                QwenNativeRuntime.this.loaded.set(false);
                                QwenNativeRuntime.this.activeModelId = null;
                                String str = nativeError;
                                if (str.length() == 0) {
                                    str = "NATIVE_LOAD_STATE_MISMATCH";
                                }
                                String str2 = str;
                                String str3 = nativeError;
                                if (str3.length() == 0) {
                                    str3 = "لم يؤكد المحرك تحميل النموذج";
                                }
                                return new RuntimeResult.Failure(str2, str3);
                            }
                            QwenNativeRuntime.this.loaded.set(true);
                            return new RuntimeResult.Success("تم تحميل " + this.$model.getDisplayName() + " محلياً", new RuntimeMetrics(Boxing.boxLong(elapsed), null, null, null, 6, null));
                        } catch (LinkageError error) {
                            QwenNativeRuntime.this.loaded.set(false);
                            QwenNativeRuntime.this.activeModelId = null;
                            String message = error.getMessage();
                            if (message == null) {
                                message = "تعذر التحقق من حالة مكتبة JNI";
                            }
                            return new RuntimeResult.Failure("NATIVE_ABI_MISMATCH", message);
                        }
                    } catch (Exception error2) {
                        QwenNativeRuntime.this.loaded.set(false);
                        QwenNativeRuntime.this.activeModelId = null;
                        String message2 = error2.getMessage();
                        if (message2 == null) {
                            message2 = "فشل تحميل النموذج";
                        }
                        return new RuntimeResult.Failure("NATIVE_LOAD_EXCEPTION", message2);
                    } catch (LinkageError error3) {
                        QwenNativeRuntime.this.loaded.set(false);
                        QwenNativeRuntime.this.activeModelId = null;
                        String message3 = error3.getMessage();
                        if (message3 == null) {
                            message3 = "تعذر ربط واجهة JNI بالمكتبة الأصلية";
                        }
                        return new RuntimeResult.Failure("NATIVE_ABI_MISMATCH", message3);
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.aiquantx.core.LocalModelRuntime
    public Object load(ModelDescriptor model, String absolutePath, int contextTokens, Continuation<? super RuntimeResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04082(model, contextTokens, absolutePath, null), continuation);
    }

    @Override // com.aiquantx.core.LocalModelRuntime
    public void cancelGeneration() {
        this.cancelRequested.set(true);
        if (NativeRuntime.INSTANCE.getLibraryAvailable()) {
            try {
                this.native.nativeCancelGeneration();
            } catch (LinkageError e) {
            }
        }
    }

    @Override // com.aiquantx.core.LocalModelRuntime
    public boolean resetGenerationCancellation() {
        this.cancelRequested.set(false);
        if (!NativeRuntime.INSTANCE.getLibraryAvailable()) {
            return false;
        }
        try {
            this.native.nativeResetCancelFlag();
            return true;
        } catch (LinkageError e) {
            return false;
        }
    }

    static final Unit generate$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    @Override // com.aiquantx.core.LocalModelRuntime
    public Object generate(String prompt, int maxTokens, Continuation<? super RuntimeResult> continuation) {
        return generateStream(prompt, maxTokens, new Function1() { // from class: com.aiquantx.airuntime.QwenNativeRuntime$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QwenNativeRuntime.generate$lambda$0((String) obj);
            }
        }, continuation);
    }

    /* JADX INFO: renamed from: com.aiquantx.airuntime.QwenNativeRuntime$generateStream$2, reason: invalid class name */
    /* JADX INFO: compiled from: QwenNativeRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/aiquantx/core/RuntimeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.airuntime.QwenNativeRuntime$generateStream$2", f = "QwenNativeRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RuntimeResult>, Object> {
        final /* synthetic */ int $maxTokens;
        final /* synthetic */ Function1<String, Unit> $onToken;
        final /* synthetic */ String $prompt;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(String str, int i, Function1<? super String, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$prompt = str;
            this.$maxTokens = i;
            this.$onToken = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QwenNativeRuntime.this.new AnonymousClass2(this.$prompt, this.$maxTokens, this.$onToken, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RuntimeResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (QwenNativeRuntime.this.cancelRequested.get()) {
                        return new RuntimeResult.Failure("GENERATION_CANCELLED", "تم إيقاف الاستدلال");
                    }
                    boolean nativeLoaded = QwenNativeRuntime.this.isLoaded();
                    if (!nativeLoaded) {
                        QwenNativeRuntime.this.loaded.set(false);
                        return new RuntimeResult.Failure("MODEL_NOT_RUNNING", "لا يوجد نموذج محلي يعمل");
                    }
                    if (StringsKt.isBlank(this.$prompt)) {
                        return new RuntimeResult.Failure("EMPTY_PROMPT", "الرسالة فارغة");
                    }
                    if (!(1 <= this.$maxTokens && this.$maxTokens < 1025)) {
                        return new RuntimeResult.Failure("TOKEN_LIMIT_INVALID", "حد التوليد غير صالح");
                    }
                    try {
                        if (QwenNativeRuntime.this.cancelRequested.get()) {
                            return new RuntimeResult.Failure("GENERATION_CANCELLED", "تم إيقاف الاستدلال");
                        }
                        long startNanos = System.nanoTime();
                        NativeRuntime nativeRuntime = QwenNativeRuntime.this.native;
                        String str = this.$prompt;
                        int i = this.$maxTokens;
                        final Function1<String, Unit> function1 = this.$onToken;
                        String answer = nativeRuntime.nativeGenerateStream(str, i, 1.0f, new NativeRuntime.TokenCallback() { // from class: com.aiquantx.airuntime.QwenNativeRuntime$generateStream$2$$ExternalSyntheticLambda0
                            @Override // com.aiquantx.airuntime.NativeRuntime.TokenCallback
                            public final void onToken(String str2) {
                                function1.invoke(str2);
                            }
                        });
                        long elapsed = (System.nanoTime() - startNanos) / AnimationKt.MillisToNanos;
                        if (!Intrinsics.areEqual(answer, "__AQX_NATIVE_CANCELLED__") && !QwenNativeRuntime.this.cancelRequested.get()) {
                            if (StringsKt.isBlank(answer)) {
                                return new RuntimeResult.Failure("EMPTY_GENERATION", "لم ينتج النموذج نصاً");
                            }
                            return new RuntimeResult.Success(answer, new RuntimeMetrics(null, Boxing.boxLong(elapsed), null, null, 13, null));
                        }
                        return new RuntimeResult.Failure("GENERATION_CANCELLED", "تم إيقاف الاستدلال وتحرير سياق التوليد");
                    } catch (LinkageError error) {
                        QwenNativeRuntime.this.loaded.set(false);
                        QwenNativeRuntime.this.activeModelId = null;
                        String message = error.getMessage();
                        if (message == null) {
                            message = "تعذر ربط واجهة JNI أثناء الاستدلال";
                        }
                        return new RuntimeResult.Failure("NATIVE_ABI_MISMATCH", message);
                    } catch (CancellationException cancelled) {
                        throw cancelled;
                    } catch (Exception error2) {
                        String message2 = error2.getMessage();
                        if (message2 == null) {
                            message2 = "فشل الاستدلال المحلي";
                        }
                        return new RuntimeResult.Failure("INFERENCE_FAILED", message2);
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.aiquantx.core.LocalModelRuntime
    public Object generateStream(String prompt, int maxTokens, Function1<? super String, Unit> function1, Continuation<? super RuntimeResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(prompt, maxTokens, function1, null), continuation);
    }

    /* JADX INFO: renamed from: com.aiquantx.airuntime.QwenNativeRuntime$stop$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: QwenNativeRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/aiquantx/core/RuntimeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.airuntime.QwenNativeRuntime$stop$2", f = "QwenNativeRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C04092 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RuntimeResult>, Object> {
        int label;

        C04092(Continuation<? super C04092> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QwenNativeRuntime.this.new C04092(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RuntimeResult> continuation) {
            return ((C04092) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    boolean libraryAvailable = NativeRuntime.INSTANCE.getLibraryAvailable();
                    QwenNativeRuntime qwenNativeRuntime = QwenNativeRuntime.this;
                    if (!libraryAvailable) {
                        qwenNativeRuntime.loaded.set(false);
                        QwenNativeRuntime.this.activeModelId = null;
                        return new RuntimeResult.Success("Native library was not loaded", new RuntimeMetrics(null, null, null, null, 15, null));
                    }
                    try {
                        boolean released = qwenNativeRuntime.native.nativeUnloadModel();
                        boolean stillLoaded = QwenNativeRuntime.this.native.nativeIsLoaded();
                        boolean released2 = released && !stillLoaded;
                        QwenNativeRuntime.this.loaded.set(released2 ? false : true);
                        if (released2) {
                            QwenNativeRuntime.this.activeModelId = null;
                        }
                        if (released2) {
                            return new RuntimeResult.Success("تم تحرير ذاكرة النموذج", new RuntimeMetrics(null, null, null, null, 15, null));
                        }
                        return new RuntimeResult.Failure("NATIVE_UNLOAD_FAILED", "لم يتمكن المحرك من تأكيد تحرير النموذج");
                    } catch (Exception error) {
                        String message = error.getMessage();
                        if (message == null) {
                            message = "فشل تحرير النموذج";
                        }
                        return new RuntimeResult.Failure("NATIVE_UNLOAD_EXCEPTION", message);
                    } catch (LinkageError error2) {
                        QwenNativeRuntime.this.loaded.set(false);
                        QwenNativeRuntime.this.activeModelId = null;
                        String message2 = error2.getMessage();
                        if (message2 == null) {
                            message2 = "تعذر ربط واجهة JNI أثناء تحرير النموذج";
                        }
                        return new RuntimeResult.Failure("NATIVE_ABI_MISMATCH", message2);
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.aiquantx.core.LocalModelRuntime
    public Object stop(Continuation<? super RuntimeResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04092(null), continuation);
    }

    @Override // com.aiquantx.core.LocalModelRuntime
    public boolean isLoaded() {
        if (!NativeRuntime.INSTANCE.getLibraryAvailable()) {
            return false;
        }
        try {
            boolean nativeLoaded = this.native.nativeIsLoaded();
            this.loaded.set(nativeLoaded);
            if (!nativeLoaded) {
                this.activeModelId = null;
            }
            return nativeLoaded;
        } catch (LinkageError e) {
            this.loaded.set(false);
            this.activeModelId = null;
            return false;
        }
    }

    public final String version() {
        if (!NativeRuntime.INSTANCE.getLibraryAvailable()) {
            return "Native runtime unavailable";
        }
        try {
            return this.native.nativeRuntimeVersion();
        } catch (LinkageError e) {
            return "Native runtime JNI ABI mismatch";
        }
    }
}
