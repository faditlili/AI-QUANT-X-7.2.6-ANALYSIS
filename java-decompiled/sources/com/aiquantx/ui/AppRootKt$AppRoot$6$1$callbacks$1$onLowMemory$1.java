package com.aiquantx.ui;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.modelmanager.DualModelOrchestrator;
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

/* JADX INFO: compiled from: AppRoot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.aiquantx.ui.AppRootKt$AppRoot$6$1$callbacks$1$onLowMemory$1", f = "AppRoot.kt", i = {}, l = {239, 242}, m = "invokeSuspend", n = {}, s = {})
final class AppRootKt$AppRoot$6$1$callbacks$1$onLowMemory$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DualModelOrchestrator $dualOrchestrator;
    final /* synthetic */ ModelSessionController $modelController;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppRootKt$AppRoot$6$1$callbacks$1$onLowMemory$1(DualModelOrchestrator dualModelOrchestrator, ModelSessionController modelSessionController, Continuation<? super AppRootKt$AppRoot$6$1$callbacks$1$onLowMemory$1> continuation) {
        super(2, continuation);
        this.$dualOrchestrator = dualModelOrchestrator;
        this.$modelController = modelSessionController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppRootKt$AppRoot$6$1$callbacks$1$onLowMemory$1(this.$dualOrchestrator, this.$modelController, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppRootKt$AppRoot$6$1$callbacks$1$onLowMemory$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (this.$dualOrchestrator.releaseReviewerForMemoryPressure("حُررت ذاكرة محرك MLC بسبب انخفاض ذاكرة النظام", this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 2;
                if (this.$modelController.stop(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                this.label = 2;
                if (this.$modelController.stop(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
