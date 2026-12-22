package com.aiquantx.android;

import android.content.Context;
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

/* JADX INFO: compiled from: TradingEngineScreen.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.aiquantx.android.TradingEngineScreenKt$TradingEngineScreen$2$1$1$1$1", f = "TradingEngineScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class TradingEngineScreenKt$TradingEngineScreen$2$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $message$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TradingEngineScreenKt$TradingEngineScreen$2$1$1$1$1(Context context, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Continuation<? super TradingEngineScreenKt$TradingEngineScreen$2$1$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$busy$delegate = mutableState;
        this.$message$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TradingEngineScreenKt$TradingEngineScreen$2$1$1$1$1(this.$context, this.$busy$delegate, this.$message$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TradingEngineScreenKt$TradingEngineScreen$2$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                TradingEngineScreenKt.TradingEngineScreen$lambda$5(this.$busy$delegate, true);
                try {
                    try {
                        EngineForegroundService.INSTANCE.requestStart(this.$context);
                        this.$message$delegate.setValue("جارٍ تشغيل محرك المحاكاة الورقية...");
                        break;
                    } catch (CancellationException cancelled) {
                        throw cancelled;
                    } catch (Exception error) {
                        MutableState<String> mutableState = this.$message$delegate;
                        String message = error.getMessage();
                        if (message == null) {
                            message = "خطأ غير معروف";
                        }
                        mutableState.setValue("فشل تشغيل المحرك: " + message);
                    }
                    TradingEngineScreenKt.TradingEngineScreen$lambda$5(this.$busy$delegate, false);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    TradingEngineScreenKt.TradingEngineScreen$lambda$5(this.$busy$delegate, false);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
