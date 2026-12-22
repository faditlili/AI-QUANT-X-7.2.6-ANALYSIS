package com.aiquantx.android;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppSettingsActivity.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.aiquantx.android.AppSettingsActivity$onCreate$1$1$1$1$1$1$5$1$1", f = "AppSettingsActivity.kt", i = {0, 0, 0}, l = {87}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240\\1", "$i$a$-runCatching-AppSettingsActivity$onCreate$1$1$1$1$1$1$5$1$1$1\\1\\87\\0"}, s = {"L$0", "L$1", "I$0"})
final class AppSettingsActivity$onCreate$1$1$1$1$1$1$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<String> $chatId$delegate;
    final /* synthetic */ MutableState<Boolean> $enabled$delegate;
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ MutableState<String> $token$delegate;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AppSettingsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppSettingsActivity$onCreate$1$1$1$1$1$1$5$1$1(AppSettingsActivity appSettingsActivity, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, Continuation<? super AppSettingsActivity$onCreate$1$1$1$1$1$1$5$1$1> continuation) {
        super(2, continuation);
        this.this$0 = appSettingsActivity;
        this.$busy$delegate = mutableState;
        this.$enabled$delegate = mutableState2;
        this.$token$delegate = mutableState3;
        this.$chatId$delegate = mutableState4;
        this.$message$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppSettingsActivity$onCreate$1$1$1$1$1$1$5$1$1 appSettingsActivity$onCreate$1$1$1$1$1$1$5$1$1 = new AppSettingsActivity$onCreate$1$1$1$1$1$1$5$1$1(this.this$0, this.$busy$delegate, this.$enabled$delegate, this.$token$delegate, this.$chatId$delegate, this.$message$delegate, continuation);
        appSettingsActivity$onCreate$1$1$1$1$1$1$5$1$1.L$0 = obj;
        return appSettingsActivity$onCreate$1$1$1$1$1$1$5$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppSettingsActivity$onCreate$1$1$1$1$1$1$5$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object objConfigureTelegram;
        CoroutineScope $this$launch = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$8(this.$busy$delegate, true);
                    TelegramSecretStore.INSTANCE.clear(this.this$0);
                    Result.Companion companion = Result.INSTANCE;
                    PythonEngineController pythonEngineController = PythonEngineController.INSTANCE;
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                    this.L$1 = SpillingKt.nullOutSpilledVariable($this$launch);
                    this.I$0 = 0;
                    this.label = 1;
                    objConfigureTelegram = pythonEngineController.configureTelegram("", "", this);
                    if (objConfigureTelegram == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    int i = this.I$0;
                    ResultKt.throwOnFailure($result);
                    objConfigureTelegram = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Result.m8382constructorimpl((String) objConfigureTelegram);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m8382constructorimpl(ResultKt.createFailure(th));
        }
        AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$14(this.$enabled$delegate, false);
        this.$token$delegate.setValue("");
        this.$chatId$delegate.setValue("");
        AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$8(this.$busy$delegate, false);
        this.$message$delegate.setValue("تم تعطيل إشعارات Telegram وحذف بياناتها المشفّرة.");
        return Unit.INSTANCE;
    }
}
