package com.aiquantx.android;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: compiled from: TradingEngineScreen.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.aiquantx.android.TradingEngineScreenKt$TradingEngineScreen$2$1$3$1$1", f = "TradingEngineScreen.kt", i = {}, l = {97, 98}, m = "invokeSuspend", n = {}, s = {})
final class TradingEngineScreenKt$TradingEngineScreen$2$1$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ boolean $paused;
    final /* synthetic */ MutableState<JSONObject> $snapshot$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TradingEngineScreenKt$TradingEngineScreen$2$1$3$1$1(boolean z, MutableState<Boolean> mutableState, MutableState<JSONObject> mutableState2, MutableState<String> mutableState3, Continuation<? super TradingEngineScreenKt$TradingEngineScreen$2$1$3$1$1> continuation) {
        super(2, continuation);
        this.$paused = z;
        this.$busy$delegate = mutableState;
        this.$snapshot$delegate = mutableState2;
        this.$message$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TradingEngineScreenKt$TradingEngineScreen$2$1$3$1$1(this.$paused, this.$busy$delegate, this.$snapshot$delegate, this.$message$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TradingEngineScreenKt$TradingEngineScreen$2$1$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        MutableState<JSONObject> mutableState;
        Object paused;
        MutableState<JSONObject> mutableState2;
        Object objSnapshot;
        MutableState<JSONObject> mutableState3;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            TradingEngineScreenKt.TradingEngineScreen$lambda$5(this.$busy$delegate, true);
                            mutableState = this.$snapshot$delegate;
                            PythonEngineController pythonEngineController = PythonEngineController.INSTANCE;
                            boolean z = !this.$paused;
                            this.L$0 = mutableState;
                            this.label = 1;
                            paused = pythonEngineController.setPaused(z, this);
                            if (paused == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mutableState.setValue(new JSONObject((String) paused));
                            mutableState2 = this.$snapshot$delegate;
                            this.L$0 = mutableState2;
                            this.label = 2;
                            objSnapshot = PythonEngineController.INSTANCE.snapshot(this);
                            if (objSnapshot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mutableState3 = mutableState2;
                            mutableState3.setValue(new JSONObject((String) objSnapshot));
                            MutableState<String> mutableState4 = this.$message$delegate;
                            if (this.$paused) {
                                str = "تم استئناف المحرك.";
                            } else {
                                str = "تم إيقاف التحليل مؤقتاً.";
                            }
                            mutableState4.setValue(str);
                            TradingEngineScreenKt.TradingEngineScreen$lambda$5(this.$busy$delegate, false);
                            return Unit.INSTANCE;
                        case 1:
                            mutableState = (MutableState) this.L$0;
                            ResultKt.throwOnFailure($result);
                            paused = $result;
                            mutableState.setValue(new JSONObject((String) paused));
                            mutableState2 = this.$snapshot$delegate;
                            this.L$0 = mutableState2;
                            this.label = 2;
                            objSnapshot = PythonEngineController.INSTANCE.snapshot(this);
                            if (objSnapshot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mutableState3 = mutableState2;
                            mutableState3.setValue(new JSONObject((String) objSnapshot));
                            MutableState<String> mutableState5 = this.$message$delegate;
                            if (this.$paused) {
                                str = "تم استئناف المحرك.";
                            } else {
                                str = "تم إيقاف التحليل مؤقتاً.";
                            }
                            mutableState5.setValue(str);
                            TradingEngineScreenKt.TradingEngineScreen$lambda$5(this.$busy$delegate, false);
                            return Unit.INSTANCE;
                        case 2:
                            mutableState3 = (MutableState) this.L$0;
                            ResultKt.throwOnFailure($result);
                            objSnapshot = $result;
                            mutableState3.setValue(new JSONObject((String) objSnapshot));
                            MutableState<String> mutableState6 = this.$message$delegate;
                            if (this.$paused) {
                                str = "تم استئناف المحرك.";
                            } else {
                                str = "تم إيقاف التحليل مؤقتاً.";
                            }
                            mutableState6.setValue(str);
                            TradingEngineScreenKt.TradingEngineScreen$lambda$5(this.$busy$delegate, false);
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (CancellationException cancelled) {
                    throw cancelled;
                }
            } catch (Exception error) {
                MutableState<String> mutableState7 = this.$message$delegate;
                String message = error.getMessage();
                if (message == null) {
                    message = "خطأ";
                }
                mutableState7.setValue("تعذر تغيير حالة المحرك: " + message);
            }
        } catch (Throwable th) {
            TradingEngineScreenKt.TradingEngineScreen$lambda$5(this.$busy$delegate, false);
            throw th;
        }
    }
}
