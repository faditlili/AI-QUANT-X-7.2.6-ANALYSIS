package com.aiquantx.core;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ModelContracts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\tH¦@¢\u0006\u0002\u0010\u000eJ2\u0010\u000f\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120\u0011H\u0096@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0015J\b\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0012H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0016¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/aiquantx/core/LocalModelRuntime;", "", "load", "Lcom/aiquantx/core/RuntimeResult;", "model", "Lcom/aiquantx/core/ModelDescriptor;", "absolutePath", "", "contextTokens", "", "(Lcom/aiquantx/core/ModelDescriptor;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generate", "prompt", "maxTokens", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateStream", "onToken", "Lkotlin/Function1;", "", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isLoaded", "", "cancelGeneration", "resetGenerationCancellation", "core"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public interface LocalModelRuntime {

    /* JADX INFO: renamed from: com.aiquantx.core.LocalModelRuntime$generateStream$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelContracts.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.core.LocalModelRuntime", f = "ModelContracts.kt", i = {0, 0, 0, 0}, l = {27}, m = "generateStream$suspendImpl", n = {"$this", "prompt", "onToken", "maxTokens"}, s = {"L$0", "L$1", "L$2", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LocalModelRuntime.generateStream$suspendImpl(LocalModelRuntime.this, null, 0, null, this);
        }
    }

    Object generate(String str, int i, Continuation<? super RuntimeResult> continuation);

    default Object generateStream(String str, int i, Function1<? super String, Unit> function1, Continuation<? super RuntimeResult> continuation) {
        return generateStream$suspendImpl(this, str, i, function1, continuation);
    }

    boolean isLoaded();

    Object load(ModelDescriptor modelDescriptor, String str, int i, Continuation<? super RuntimeResult> continuation);

    Object stop(Continuation<? super RuntimeResult> continuation);

    /* JADX INFO: compiled from: ModelContracts.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class DefaultImpls {
        @Deprecated
        public static Object generateStream(LocalModelRuntime $this, String prompt, int maxTokens, Function1<? super String, Unit> function1, Continuation<? super RuntimeResult> continuation) {
            return LocalModelRuntime.super.generateStream(prompt, maxTokens, function1, continuation);
        }

        @Deprecated
        public static void cancelGeneration(LocalModelRuntime $this) {
            LocalModelRuntime.super.cancelGeneration();
        }

        @Deprecated
        public static boolean resetGenerationCancellation(LocalModelRuntime $this) {
            return LocalModelRuntime.super.resetGenerationCancellation();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    static /* synthetic */ Object generateStream$suspendImpl(LocalModelRuntime $this, String prompt, int maxTokens, Function1<? super String, Unit> function1, Continuation<? super RuntimeResult> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objGenerate;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = $this.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = $this.new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable($this);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(prompt);
                anonymousClass1.L$2 = function1;
                anonymousClass1.I$0 = maxTokens;
                anonymousClass1.label = 1;
                objGenerate = $this.generate(prompt, maxTokens, anonymousClass1);
                if (objGenerate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int maxTokens2 = anonymousClass1.I$0;
                function1 = (Function1) anonymousClass1.L$2;
                ResultKt.throwOnFailure($result);
                objGenerate = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        RuntimeResult result = (RuntimeResult) objGenerate;
        if (result instanceof RuntimeResult.Success) {
            function1.invoke(((RuntimeResult.Success) result).getText());
        }
        return result;
    }

    default void cancelGeneration() {
    }

    default boolean resetGenerationCancellation() {
        return true;
    }
}
