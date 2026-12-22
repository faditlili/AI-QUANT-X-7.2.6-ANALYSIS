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
import org.apache.tvm.TypeIndex;

/* JADX INFO: compiled from: AppSettingsActivity.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.aiquantx.android.AppSettingsActivity$onCreate$1$1$1$1$1$1$3$1$1", f = "AppSettingsActivity.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {TypeIndex.kTVMFFIError, TypeIndex.kTVMFFIFunction, 76}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240\\1", "$i$a$-runCatching-AppSettingsActivity$onCreate$1$1$1$1$1$1$3$1$1$result$1\\1\\66\\0", "$this$launch", "$this$invokeSuspend_u24lambda_u240\\1", "$i$a$-runCatching-AppSettingsActivity$onCreate$1$1$1$1$1$1$3$1$1$result$1\\1\\66\\0", "$this$launch", "result", "$this$invokeSuspend_u24lambda_u241\\2", "$i$a$-runCatching-AppSettingsActivity$onCreate$1$1$1$1$1$1$3$1$1$1\\2\\76\\0"}, s = {"L$0", "L$4", "I$0", "L$0", "L$4", "I$0", "L$0", "L$1", "L$2", "I$0"})
final class AppSettingsActivity$onCreate$1$1$1$1$1$1$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<String> $chatId$delegate;
    final /* synthetic */ MutableState<Boolean> $enabled$delegate;
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ MutableState<String> $token$delegate;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ AppSettingsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppSettingsActivity$onCreate$1$1$1$1$1$1$3$1$1(MutableState<Boolean> mutableState, MutableState<String> mutableState2, AppSettingsActivity appSettingsActivity, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super AppSettingsActivity$onCreate$1$1$1$1$1$1$3$1$1> continuation) {
        super(2, continuation);
        this.$busy$delegate = mutableState;
        this.$message$delegate = mutableState2;
        this.this$0 = appSettingsActivity;
        this.$token$delegate = mutableState3;
        this.$chatId$delegate = mutableState4;
        this.$enabled$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppSettingsActivity$onCreate$1$1$1$1$1$1$3$1$1 appSettingsActivity$onCreate$1$1$1$1$1$1$3$1$1 = new AppSettingsActivity$onCreate$1$1$1$1$1$1$3$1$1(this.$busy$delegate, this.$message$delegate, this.this$0, this.$token$delegate, this.$chatId$delegate, this.$enabled$delegate, continuation);
        appSettingsActivity$onCreate$1$1$1$1$1$1$3$1$1.L$0 = obj;
        return appSettingsActivity$onCreate$1$1$1$1$1$1$3$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppSettingsActivity$onCreate$1$1$1$1$1$1$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:34:0x0113 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0114  */
    /* JADX WARN: Code duplicated, block: B:45:0x0134  */
    /* JADX WARN: Code duplicated, block: B:47:0x013a  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object result;
        Object result2;
        Object result3;
        Object result4;
        Object result5;
        Throwable thM8385exceptionOrNullimpl;
        String reason;
        MutableState<String> mutableState;
        AppSettingsActivity appSettingsActivity;
        int i;
        MutableState<String> mutableState2;
        CoroutineScope coroutineScope;
        PythonEngineController pythonEngineController;
        CoroutineScope $this$launch = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$8(this.$busy$delegate, true);
                    this.$message$delegate.setValue("");
                    AppSettingsActivity appSettingsActivity2 = this.this$0;
                    MutableState<String> mutableState3 = this.$token$delegate;
                    mutableState = this.$chatId$delegate;
                    Result.Companion companion = Result.INSTANCE;
                    PythonEngineController pythonEngineController2 = PythonEngineController.INSTANCE;
                    String strOnCreate$lambda$31$lambda$30$lambda$1 = AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$1(mutableState3);
                    String strOnCreate$lambda$31$lambda$30$lambda$4 = AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$4(mutableState);
                    this.L$0 = $this$launch;
                    this.L$1 = appSettingsActivity2;
                    this.L$2 = mutableState3;
                    this.L$3 = mutableState;
                    this.L$4 = SpillingKt.nullOutSpilledVariable($this$launch);
                    this.I$0 = 0;
                    this.label = 1;
                    if (pythonEngineController2.configureTelegram(strOnCreate$lambda$31$lambda$30$lambda$1, strOnCreate$lambda$31$lambda$30$lambda$4, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    appSettingsActivity = appSettingsActivity2;
                    i = 0;
                    mutableState2 = mutableState3;
                    coroutineScope = $this$launch;
                    pythonEngineController = PythonEngineController.INSTANCE;
                    this.L$0 = $this$launch;
                    this.L$1 = appSettingsActivity;
                    this.L$2 = mutableState2;
                    this.L$3 = mutableState;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.I$0 = i;
                    this.label = 2;
                    if (pythonEngineController.testTelegram(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    TelegramSecretStore.INSTANCE.save(appSettingsActivity, AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$1(mutableState2), AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$4(mutableState));
                    result = Result.m8382constructorimpl(Unit.INSTANCE);
                    AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$8(this.$busy$delegate, false);
                    if (Result.m8389isSuccessimpl(result)) {
                        AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$14(this.$enabled$delegate, true);
                        this.$message$delegate.setValue("تم التحقق من Telegram. التنبيهات وأوامر /status و/risk و/pause و/resume وغيرها تعمل أثناء تشغيل المحرك.");
                    } else {
                        try {
                            Result.Companion companion2 = Result.INSTANCE;
                            PythonEngineController pythonEngineController3 = PythonEngineController.INSTANCE;
                            this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.L$1 = result;
                            this.L$2 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.L$3 = null;
                            this.L$4 = null;
                            this.I$0 = 0;
                            this.label = 3;
                            result3 = pythonEngineController3.configureTelegram("", "", this);
                            if (result3 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            result4 = result;
                            try {
                                Result.m8382constructorimpl((String) result3);
                                result5 = result4;
                            } catch (Throwable th) {
                                th = th;
                                result2 = result4;
                                Object result6 = Result.INSTANCE;
                                Result.m8382constructorimpl(ResultKt.createFailure(th));
                                result5 = result2;
                            }
                            thM8385exceptionOrNullimpl = Result.m8385exceptionOrNullimpl(result5);
                            if (thM8385exceptionOrNullimpl != null || (reason = thM8385exceptionOrNullimpl.getMessage()) == null) {
                                reason = "خطأ غير معروف";
                            }
                            this.$message$delegate.setValue("فشل الاختبار: " + reason);
                        } catch (Throwable th2) {
                            th = th2;
                            result2 = result;
                            Object result7 = Result.INSTANCE;
                            Result.m8382constructorimpl(ResultKt.createFailure(th));
                            result5 = result2;
                            thM8385exceptionOrNullimpl = Result.m8385exceptionOrNullimpl(result5);
                            if (thM8385exceptionOrNullimpl != null) {
                                reason = "خطأ غير معروف";
                            } else {
                                reason = "خطأ غير معروف";
                            }
                            this.$message$delegate.setValue("فشل الاختبار: " + reason);
                            return Unit.INSTANCE;
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    i = this.I$0;
                    coroutineScope = (CoroutineScope) this.L$4;
                    mutableState = (MutableState) this.L$3;
                    mutableState2 = (MutableState) this.L$2;
                    appSettingsActivity = (AppSettingsActivity) this.L$1;
                    ResultKt.throwOnFailure($result);
                    pythonEngineController = PythonEngineController.INSTANCE;
                    this.L$0 = $this$launch;
                    this.L$1 = appSettingsActivity;
                    this.L$2 = mutableState2;
                    this.L$3 = mutableState;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.I$0 = i;
                    this.label = 2;
                    if (pythonEngineController.testTelegram(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    TelegramSecretStore.INSTANCE.save(appSettingsActivity, AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$1(mutableState2), AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$4(mutableState));
                    result = Result.m8382constructorimpl(Unit.INSTANCE);
                    AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$8(this.$busy$delegate, false);
                    if (Result.m8389isSuccessimpl(result)) {
                        AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$14(this.$enabled$delegate, true);
                        this.$message$delegate.setValue("تم التحقق من Telegram. التنبيهات وأوامر /status و/risk و/pause و/resume وغيرها تعمل أثناء تشغيل المحرك.");
                    } else {
                        Result.Companion companion3 = Result.INSTANCE;
                        PythonEngineController pythonEngineController4 = PythonEngineController.INSTANCE;
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = result;
                        this.L$2 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$3 = null;
                        this.L$4 = null;
                        this.I$0 = 0;
                        this.label = 3;
                        result3 = pythonEngineController4.configureTelegram("", "", this);
                        if (result3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        result4 = result;
                        Result.m8382constructorimpl((String) result3);
                        result5 = result4;
                        thM8385exceptionOrNullimpl = Result.m8385exceptionOrNullimpl(result5);
                        if (thM8385exceptionOrNullimpl != null) {
                            reason = "خطأ غير معروف";
                        } else {
                            reason = "خطأ غير معروف";
                        }
                        this.$message$delegate.setValue("فشل الاختبار: " + reason);
                    }
                    return Unit.INSTANCE;
                case 2:
                    int i2 = this.I$0;
                    mutableState = (MutableState) this.L$3;
                    mutableState2 = (MutableState) this.L$2;
                    appSettingsActivity = (AppSettingsActivity) this.L$1;
                    ResultKt.throwOnFailure($result);
                    TelegramSecretStore.INSTANCE.save(appSettingsActivity, AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$1(mutableState2), AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$4(mutableState));
                    result = Result.m8382constructorimpl(Unit.INSTANCE);
                    AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$8(this.$busy$delegate, false);
                    if (Result.m8389isSuccessimpl(result)) {
                        AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$14(this.$enabled$delegate, true);
                        this.$message$delegate.setValue("تم التحقق من Telegram. التنبيهات وأوامر /status و/risk و/pause و/resume وغيرها تعمل أثناء تشغيل المحرك.");
                    } else {
                        Result.Companion companion4 = Result.INSTANCE;
                        PythonEngineController pythonEngineController5 = PythonEngineController.INSTANCE;
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = result;
                        this.L$2 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$3 = null;
                        this.L$4 = null;
                        this.I$0 = 0;
                        this.label = 3;
                        result3 = pythonEngineController5.configureTelegram("", "", this);
                        if (result3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        result4 = result;
                        Result.m8382constructorimpl((String) result3);
                        result5 = result4;
                        thM8385exceptionOrNullimpl = Result.m8385exceptionOrNullimpl(result5);
                        if (thM8385exceptionOrNullimpl != null) {
                            reason = "خطأ غير معروف";
                        } else {
                            reason = "خطأ غير معروف";
                        }
                        this.$message$delegate.setValue("فشل الاختبار: " + reason);
                    }
                    return Unit.INSTANCE;
                case 3:
                    int i3 = this.I$0;
                    result2 = this.L$1;
                    try {
                        ResultKt.throwOnFailure($result);
                        result4 = result2;
                        result3 = $result;
                        Result.m8382constructorimpl((String) result3);
                        result5 = result4;
                    } catch (Throwable th3) {
                        th = th3;
                        Object result8 = Result.INSTANCE;
                        Result.m8382constructorimpl(ResultKt.createFailure(th));
                        result5 = result2;
                        thM8385exceptionOrNullimpl = Result.m8385exceptionOrNullimpl(result5);
                        if (thM8385exceptionOrNullimpl != null) {
                            reason = "خطأ غير معروف";
                        } else {
                            reason = "خطأ غير معروف";
                        }
                        this.$message$delegate.setValue("فشل الاختبار: " + reason);
                        return Unit.INSTANCE;
                    }
                    thM8385exceptionOrNullimpl = Result.m8385exceptionOrNullimpl(result5);
                    if (thM8385exceptionOrNullimpl != null) {
                        reason = "خطأ غير معروف";
                    } else {
                        reason = "خطأ غير معروف";
                    }
                    this.$message$delegate.setValue("فشل الاختبار: " + reason);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th4) {
            Result.Companion companion5 = Result.INSTANCE;
            result = Result.m8382constructorimpl(ResultKt.createFailure(th4));
        }
    }
}
