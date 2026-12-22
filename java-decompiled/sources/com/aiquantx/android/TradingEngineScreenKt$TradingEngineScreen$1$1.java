package com.aiquantx.android;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.view.MotionEventCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: compiled from: TradingEngineScreen.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.aiquantx.android.TradingEngineScreenKt$TradingEngineScreen$1$1", f = "TradingEngineScreen.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12, 53}, m = "invokeSuspend", n = {}, s = {})
final class TradingEngineScreenKt$TradingEngineScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ MutableState<JSONObject> $snapshot$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TradingEngineScreenKt$TradingEngineScreen$1$1(MutableState<JSONObject> mutableState, MutableState<String> mutableState2, Continuation<? super TradingEngineScreenKt$TradingEngineScreen$1$1> continuation) {
        super(2, continuation);
        this.$snapshot$delegate = mutableState;
        this.$message$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TradingEngineScreenKt$TradingEngineScreen$1$1(this.$snapshot$delegate, this.$message$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TradingEngineScreenKt$TradingEngineScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX WARN: Code duplicated, block: B:21:0x005a A[Catch: Exception -> 0x0064, CancellationException -> 0x006a, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x006a, Exception -> 0x0064, blocks: (B:19:0x0040, B:21:0x005a), top: B:44:0x0040 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00a3 -> B:40:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            switch(r1) {
                case 0: goto L26;
                case 1: goto L17;
                case 2: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L11:
            kotlin.ResultKt.throwOnFailure(r9)
            r1 = r8
            goto La4
        L17:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L22
            r2 = r8
            r1 = r0
            r0 = r9
            goto L40
        L1e:
            r1 = move-exception
            r2 = r8
            goto L74
        L22:
            r0 = move-exception
            r1 = r8
            goto La6
        L26:
            kotlin.ResultKt.throwOnFailure(r9)
            r1 = r8
        L2a:
            com.aiquantx.android.PythonEngineController r2 = com.aiquantx.android.PythonEngineController.INSTANCE     // Catch: java.lang.Exception -> L70 java.util.concurrent.CancellationException -> La5
            r3 = r1
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3     // Catch: java.lang.Exception -> L70 java.util.concurrent.CancellationException -> La5
            r4 = 1
            r1.label = r4     // Catch: java.lang.Exception -> L70 java.util.concurrent.CancellationException -> La5
            java.lang.Object r2 = r2.snapshot(r3)     // Catch: java.lang.Exception -> L70 java.util.concurrent.CancellationException -> La5
            if (r2 != r0) goto L3b
            return r0
        L3b:
            r7 = r0
            r0 = r9
            r9 = r2
            r2 = r1
            r1 = r7
        L40:
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Exception -> L64 java.util.concurrent.CancellationException -> L6a
            androidx.compose.runtime.MutableState<org.json.JSONObject> r3 = r2.$snapshot$delegate     // Catch: java.lang.Exception -> L64 java.util.concurrent.CancellationException -> L6a
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L64 java.util.concurrent.CancellationException -> L6a
            r4.<init>(r9)     // Catch: java.lang.Exception -> L64 java.util.concurrent.CancellationException -> L6a
            com.aiquantx.android.TradingEngineScreenKt.access$TradingEngineScreen$lambda$2(r3, r4)     // Catch: java.lang.Exception -> L64 java.util.concurrent.CancellationException -> L6a
            androidx.compose.runtime.MutableState<org.json.JSONObject> r3 = r2.$snapshot$delegate     // Catch: java.lang.Exception -> L64 java.util.concurrent.CancellationException -> L6a
            org.json.JSONObject r3 = com.aiquantx.android.TradingEngineScreenKt.access$TradingEngineScreen$lambda$1(r3)     // Catch: java.lang.Exception -> L64 java.util.concurrent.CancellationException -> L6a
            java.lang.String r4 = "running"
            boolean r3 = r3.optBoolean(r4)     // Catch: java.lang.Exception -> L64 java.util.concurrent.CancellationException -> L6a
            if (r3 == 0) goto L61
            androidx.compose.runtime.MutableState<java.lang.String> r3 = r2.$message$delegate     // Catch: java.lang.Exception -> L64 java.util.concurrent.CancellationException -> L6a
            java.lang.String r4 = "محرك AI-QUANT-X يعمل داخل التطبيق."
            com.aiquantx.android.TradingEngineScreenKt.access$TradingEngineScreen$lambda$8(r3, r4)     // Catch: java.lang.Exception -> L64 java.util.concurrent.CancellationException -> L6a
        L61:
            r9 = r0
            r0 = r1
            goto L94
        L64:
            r9 = move-exception
            r7 = r1
            r1 = r9
            r9 = r0
            r0 = r7
            goto L74
        L6a:
            r9 = move-exception
            r1 = r0
            r0 = r9
            r9 = r1
            r1 = r2
            goto La6
        L70:
            r2 = move-exception
            r7 = r2
            r2 = r1
            r1 = r7
        L74:
            androidx.compose.runtime.MutableState<java.lang.String> r3 = r2.$message$delegate
            java.lang.String r4 = r1.getMessage()
            if (r4 != 0) goto L7e
            java.lang.String r4 = "خطأ غير معروف"
        L7e:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "تعذر قراءة حالة المحرك: "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            com.aiquantx.android.TradingEngineScreenKt.access$TradingEngineScreen$lambda$8(r3, r4)
        L94:
            r1 = r2
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r3 = 2
            r2.label = r3
            r3 = 4000(0xfa0, double:1.9763E-320)
            java.lang.Object r1 = kotlinx.coroutines.DelayKt.delay(r3, r1)
            if (r1 != r0) goto La3
            return r0
        La3:
            r1 = r2
        La4:
            goto L2a
        La5:
            r0 = move-exception
        La6:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aiquantx.android.TradingEngineScreenKt$TradingEngineScreen$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
