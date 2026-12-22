package com.aiquantx.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: AppRoot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.aiquantx.ui.AppRootKt$AssistantScreen$9$1$1$streamCollector$1", f = "AppRoot.kt", i = {0, 0}, l = {647}, m = "invokeSuspend", n = {"answerBuffer", "lastUiUpdateNanos"}, s = {"L$0", "J$0"})
final class AppRootKt$AssistantScreen$9$1$1$streamCollector$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $streamedAnswer$delegate;
    final /* synthetic */ Channel<String> $tokenChannel;
    long J$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppRootKt$AssistantScreen$9$1$1$streamCollector$1(Channel<String> channel, MutableState<String> mutableState, Continuation<? super AppRootKt$AssistantScreen$9$1$1$streamCollector$1> continuation) {
        super(2, continuation);
        this.$tokenChannel = channel;
        this.$streamedAnswer$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppRootKt$AssistantScreen$9$1$1$streamCollector$1(this.$tokenChannel, this.$streamedAnswer$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppRootKt$AssistantScreen$9$1$1$streamCollector$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x005d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0073  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0050 -> B:11:0x0053). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            switch(r2) {
                case 0: goto L29;
                case 1: goto L13;
                default: goto Lb;
            }
        Lb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L13:
            long r2 = r0.J$0
            java.lang.Object r4 = r0.L$1
            kotlinx.coroutines.channels.ChannelIterator r4 = (kotlinx.coroutines.channels.ChannelIterator) r4
            java.lang.Object r5 = r0.L$0
            java.lang.StringBuilder r5 = (java.lang.StringBuilder) r5
            kotlin.ResultKt.throwOnFailure(r17)
            r8 = r17
            r7 = r0
            r6 = r5
            r5 = r4
            r3 = r2
            r2 = r1
            r1 = r8
            goto L53
        L29:
            kotlin.ResultKt.throwOnFailure(r17)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            long r3 = java.lang.System.nanoTime()
            kotlinx.coroutines.channels.Channel<java.lang.String> r5 = r0.$tokenChannel
            kotlinx.coroutines.channels.ChannelIterator r5 = r5.iterator()
            r7 = r0
            r6 = r2
            r2 = r1
            r1 = r17
        L40:
            r8 = r7
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r7.L$0 = r6
            r7.L$1 = r5
            r7.J$0 = r3
            r9 = 1
            r7.label = r9
            java.lang.Object r8 = r5.hasNext(r8)
            if (r8 != r2) goto L53
            return r2
        L53:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            java.lang.String r9 = "toString(...)"
            if (r8 == 0) goto L81
            java.lang.Object r8 = r5.next()
            java.lang.String r8 = (java.lang.String) r8
            r6.append(r8)
            long r10 = java.lang.System.nanoTime()
            long r12 = r10 - r3
            r14 = 75000000(0x47868c0, double:3.70549234E-316)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 < 0) goto L40
            androidx.compose.runtime.MutableState<java.lang.String> r12 = r7.$streamedAnswer$delegate
            java.lang.String r13 = r6.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r9)
            com.aiquantx.ui.AppRootKt.access$AssistantScreen$lambda$150(r12, r13)
            r3 = r10
            goto L40
        L81:
            androidx.compose.runtime.MutableState<java.lang.String> r2 = r7.$streamedAnswer$delegate
            java.lang.String r5 = r6.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r9)
            com.aiquantx.ui.AppRootKt.access$AssistantScreen$lambda$150(r2, r5)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aiquantx.ui.AppRootKt$AssistantScreen$9$1$1$streamCollector$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
