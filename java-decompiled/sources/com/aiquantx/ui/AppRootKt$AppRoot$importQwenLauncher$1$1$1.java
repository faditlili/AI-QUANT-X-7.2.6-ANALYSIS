package com.aiquantx.ui;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.core.ModelDescriptor;
import com.aiquantx.core.ModelId;
import com.aiquantx.core.RuntimeResult;
import com.aiquantx.modelmanager.ModelCatalog;
import com.aiquantx.modelmanager.QwenRuntimeProvider;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppRoot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.aiquantx.ui.AppRootKt$AppRoot$importQwenLauncher$1$1$1", f = "AppRoot.kt", i = {0}, l = {149}, m = "invokeSuspend", n = {"descriptor"}, s = {"L$0"})
final class AppRootKt$AppRoot$importQwenLauncher$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $autoLoadAttempted$delegate;
    final /* synthetic */ MutableState<String> $autoLoadMessage$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableIntState $foregroundCycle$delegate;
    final /* synthetic */ MutableState<ModelId> $importModelId$delegate;
    final /* synthetic */ MutableState<Boolean> $importPickerOpen$delegate;
    final /* synthetic */ Uri $uri;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppRootKt$AppRoot$importQwenLauncher$1$1$1(Context context, Uri uri, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<ModelId> mutableState3, MutableState<Boolean> mutableState4, MutableIntState mutableIntState, Continuation<? super AppRootKt$AppRoot$importQwenLauncher$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$autoLoadAttempted$delegate = mutableState;
        this.$autoLoadMessage$delegate = mutableState2;
        this.$importModelId$delegate = mutableState3;
        this.$importPickerOpen$delegate = mutableState4;
        this.$foregroundCycle$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppRootKt$AppRoot$importQwenLauncher$1$1$1(this.$context, this.$uri, this.$autoLoadAttempted$delegate, this.$autoLoadMessage$delegate, this.$importModelId$delegate, this.$importPickerOpen$delegate, this.$foregroundCycle$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppRootKt$AppRoot$importQwenLauncher$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object objImportModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    AppRootKt.AppRoot$lambda$49(this.$autoLoadAttempted$delegate, true);
                    this.$autoLoadMessage$delegate.setValue("جارٍ استيراد نموذج Qwen والتحقق منه…");
                    ModelDescriptor descriptor = ModelCatalog.INSTANCE.byId(AppRootKt.AppRoot$lambda$40(this.$importModelId$delegate));
                    if (descriptor == null) {
                        descriptor = ModelCatalog.INSTANCE.getQwen();
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(descriptor);
                    this.label = 1;
                    objImportModel = QwenRuntimeProvider.INSTANCE.importModel(this.$context, this.$uri, descriptor, this);
                    if (objImportModel == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objImportModel = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RuntimeResult result = (RuntimeResult) objImportModel;
            if (!(result instanceof RuntimeResult.Success)) {
                if (!(result instanceof RuntimeResult.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.$autoLoadMessage$delegate.setValue("تعذر استيراد نموذج Qwen (" + ((RuntimeResult.Failure) result).getCode() + "): " + ((RuntimeResult.Failure) result).getMessage());
            } else {
                this.$autoLoadMessage$delegate.setValue("تم استيراد النموذج المحدد والتحقق من بصمته. حمّله عند الحاجة.");
            }
            AppRootKt.AppRoot$lambda$52(this.$importPickerOpen$delegate, false);
            AppRootKt.AppRoot$lambda$49(this.$autoLoadAttempted$delegate, false);
            this.$foregroundCycle$delegate.setIntValue(AppRootKt.AppRoot$lambda$43(this.$foregroundCycle$delegate) + 1);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            AppRootKt.AppRoot$lambda$52(this.$importPickerOpen$delegate, false);
            AppRootKt.AppRoot$lambda$49(this.$autoLoadAttempted$delegate, false);
            this.$foregroundCycle$delegate.setIntValue(AppRootKt.AppRoot$lambda$43(this.$foregroundCycle$delegate) + 1);
            throw th;
        }
    }
}
