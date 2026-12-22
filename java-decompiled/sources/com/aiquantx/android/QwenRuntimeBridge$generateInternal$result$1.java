package com.aiquantx.android;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.core.RuntimeResult;
import com.aiquantx.modelmanager.ModelSessionController;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: QwenRuntimeBridge.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/aiquantx/core/RuntimeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.aiquantx.android.QwenRuntimeBridge$generateInternal$result$1", f = "QwenRuntimeBridge.kt", i = {}, l = {49, 50}, m = "invokeSuspend", n = {}, s = {})
final class QwenRuntimeBridge$generateInternal$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RuntimeResult>, Object> {
    final /* synthetic */ boolean $background;
    final /* synthetic */ ModelSessionController $controller;
    final /* synthetic */ int $maxTokens;
    final /* synthetic */ String $prompt;
    final /* synthetic */ String $requestId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    QwenRuntimeBridge$generateInternal$result$1(boolean z, ModelSessionController modelSessionController, String str, int i, String str2, Continuation<? super QwenRuntimeBridge$generateInternal$result$1> continuation) {
        super(2, continuation);
        this.$background = z;
        this.$controller = modelSessionController;
        this.$prompt = str;
        this.$maxTokens = i;
        this.$requestId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QwenRuntimeBridge$generateInternal$result$1(this.$background, this.$controller, this.$prompt, this.$maxTokens, this.$requestId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RuntimeResult> continuation) {
        return ((QwenRuntimeBridge$generateInternal$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        Object objGenerate;
        Object objGenerateBackground;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                boolean z = this.$background;
                ModelSessionController modelSessionController = this.$controller;
                if (z) {
                    String str = this.$prompt;
                    int i = this.$maxTokens;
                    String str2 = this.$requestId;
                    if (str2 == null) {
                        str2 = "";
                    }
                    this.label = 1;
                    objGenerateBackground = modelSessionController.generateBackground(str, i, str2, this);
                    if (objGenerateBackground == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (RuntimeResult) objGenerateBackground;
                }
                this.label = 2;
                objGenerate = modelSessionController.generate(this.$prompt, this.$maxTokens, this);
                if (objGenerate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (RuntimeResult) objGenerate;
            case 1:
                ResultKt.throwOnFailure($result);
                objGenerateBackground = $result;
                return (RuntimeResult) objGenerateBackground;
            case 2:
                ResultKt.throwOnFailure($result);
                objGenerate = $result;
                return (RuntimeResult) objGenerate;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
