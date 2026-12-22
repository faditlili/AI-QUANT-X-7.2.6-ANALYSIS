package com.aiquantx.modelmanager;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.core.ModelDescriptor;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ModelSessionController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.aiquantx.modelmanager.ModelSessionController$load$3$digestMatches$1", f = "ModelSessionController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ModelSessionController$load$3$digestMatches$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ File $file;
    final /* synthetic */ ModelDescriptor $model;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ModelSessionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelSessionController$load$3$digestMatches$1(ModelSessionController modelSessionController, File file, ModelDescriptor modelDescriptor, Continuation<? super ModelSessionController$load$3$digestMatches$1> continuation) {
        super(2, continuation);
        this.this$0 = modelSessionController;
        this.$file = file;
        this.$model = modelDescriptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ModelSessionController$load$3$digestMatches$1 modelSessionController$load$3$digestMatches$1 = new ModelSessionController$load$3$digestMatches$1(this.this$0, this.$file, this.$model, continuation);
        modelSessionController$load$3$digestMatches$1.L$0 = obj;
        return modelSessionController$load$3$digestMatches$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((ModelSessionController$load$3$digestMatches$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object objM8382constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ModelSessionController modelSessionController = this.this$0;
                File file = this.$file;
                ModelDescriptor modelDescriptor = this.$model;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Function2 function2 = modelSessionController.verifier;
                    Intrinsics.checkNotNull(file);
                    objM8382constructorimpl = Result.m8382constructorimpl(Boxing.boxBoolean(((Boolean) function2.invoke(file, modelDescriptor.getExpectedSha256())).booleanValue()));
                    break;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM8382constructorimpl = Result.m8382constructorimpl(ResultKt.createFailure(th));
                }
                return Result.m8388isFailureimpl(objM8382constructorimpl) ? Boxing.boxBoolean(false) : objM8382constructorimpl;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
