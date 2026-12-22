package com.aiquantx.ui;

import android.util.Log;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.core.RuntimeResult;
import com.aiquantx.modelmanager.DualModelOrchestrator;
import com.aiquantx.storage.ConversationRepository;
import com.aiquantx.storage.MessageEntity;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: AppRoot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.aiquantx.ui.AppRootKt$AssistantScreen$9$1$1", f = "AppRoot.kt", i = {0, 0, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5}, l = {621, 623, 659, 664, 664, 670}, m = "invokeSuspend", n = {"$this$launch", "existingId", "$this$launch", "existingId", "$this$launch", "existingId", "conversationId", "history", "contextualPrompt", "tokenChannel", "streamCollector", "$this$launch", "existingId", "conversationId", "history", "contextualPrompt", "tokenChannel", "streamCollector", "$this$launch", "existingId", "conversationId", "history", "contextualPrompt", "tokenChannel", "streamCollector", "$this$launch", "existingId", "conversationId", "history", "contextualPrompt", "tokenChannel", "streamCollector", "generationResult", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
final class AppRootKt$AssistantScreen$9$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $activeConversationId;
    final /* synthetic */ MutableState<Boolean> $cancellationRequested$delegate;
    final /* synthetic */ DualModelOrchestrator $dualOrchestrator;
    final /* synthetic */ MutableState<Boolean> $generationActive$delegate;
    final /* synthetic */ MutableState<String> $inferenceMessage$delegate;
    final /* synthetic */ State<List<MessageEntity>> $messages$delegate;
    final /* synthetic */ Function1<String, Unit> $onConversationSelected;
    final /* synthetic */ MutableState<String> $progressMessage$delegate;
    final /* synthetic */ MutableState<String> $prompt$delegate;
    final /* synthetic */ ConversationRepository $repository;
    final /* synthetic */ MutableState<Boolean> $sending$delegate;
    final /* synthetic */ MutableState<String> $streamedAnswer$delegate;
    final /* synthetic */ String $text;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AppRootKt$AssistantScreen$9$1$1(String str, ConversationRepository conversationRepository, String str2, Function1<? super String, Unit> function1, DualModelOrchestrator dualModelOrchestrator, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, State<? extends List<MessageEntity>> state, MutableState<String> mutableState6, MutableState<Boolean> mutableState7, Continuation<? super AppRootKt$AssistantScreen$9$1$1> continuation) {
        super(2, continuation);
        this.$activeConversationId = str;
        this.$repository = conversationRepository;
        this.$text = str2;
        this.$onConversationSelected = function1;
        this.$dualOrchestrator = dualModelOrchestrator;
        this.$sending$delegate = mutableState;
        this.$progressMessage$delegate = mutableState2;
        this.$inferenceMessage$delegate = mutableState3;
        this.$prompt$delegate = mutableState4;
        this.$cancellationRequested$delegate = mutableState5;
        this.$messages$delegate = state;
        this.$streamedAnswer$delegate = mutableState6;
        this.$generationActive$delegate = mutableState7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppRootKt$AssistantScreen$9$1$1 appRootKt$AssistantScreen$9$1$1 = new AppRootKt$AssistantScreen$9$1$1(this.$activeConversationId, this.$repository, this.$text, this.$onConversationSelected, this.$dualOrchestrator, this.$sending$delegate, this.$progressMessage$delegate, this.$inferenceMessage$delegate, this.$prompt$delegate, this.$cancellationRequested$delegate, this.$messages$delegate, this.$streamedAnswer$delegate, this.$generationActive$delegate, continuation);
        appRootKt$AssistantScreen$9$1$1.L$0 = obj;
        return appRootKt$AssistantScreen$9$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppRootKt$AssistantScreen$9$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x014f A[Catch: all -> 0x00d2, Exception -> 0x00d7, CancellationException -> 0x00dc, TRY_ENTER, TryCatch #9 {CancellationException -> 0x00dc, Exception -> 0x00d7, all -> 0x00d2, blocks: (B:7:0x0043, B:10:0x0066, B:13:0x0089, B:21:0x00c3, B:47:0x014f, B:49:0x0155, B:54:0x0198, B:24:0x00cc, B:39:0x011b, B:36:0x0107), top: B:117:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x015c A[Catch: all -> 0x03ce, Exception -> 0x03d2, CancellationException -> 0x0402, TRY_ENTER, TryCatch #8 {CancellationException -> 0x0402, Exception -> 0x03d2, all -> 0x03ce, blocks: (B:66:0x0264, B:68:0x026b, B:62:0x0222, B:45:0x013b, B:52:0x0160, B:55:0x01a7, B:51:0x015c, B:33:0x0100, B:41:0x0124), top: B:124:0x0100 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0198 A[Catch: all -> 0x00d2, Exception -> 0x00d7, CancellationException -> 0x00dc, TRY_ENTER, TRY_LEAVE, TryCatch #9 {CancellationException -> 0x00dc, Exception -> 0x00d7, all -> 0x00d2, blocks: (B:7:0x0043, B:10:0x0066, B:13:0x0089, B:21:0x00c3, B:47:0x014f, B:49:0x0155, B:54:0x0198, B:24:0x00cc, B:39:0x011b, B:36:0x0107), top: B:117:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x021a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x021b  */
    /* JADX WARN: Code duplicated, block: B:64:0x025c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x025d  */
    /* JADX WARN: Code duplicated, block: B:68:0x026b A[Catch: all -> 0x03ce, Exception -> 0x03d2, CancellationException -> 0x0402, TRY_LEAVE, TryCatch #8 {CancellationException -> 0x0402, Exception -> 0x03d2, all -> 0x03ce, blocks: (B:66:0x0264, B:68:0x026b, B:62:0x0222, B:45:0x013b, B:52:0x0160, B:55:0x01a7, B:51:0x015c, B:33:0x0100, B:41:0x0124), top: B:124:0x0100 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x02e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:75:0x02e7 A[Catch: Exception -> 0x03ca, CancellationException -> 0x03cc, all -> 0x0407, TryCatch #5 {all -> 0x0407, blocks: (B:103:0x03d5, B:106:0x03e7, B:113:0x0406, B:94:0x03c9, B:70:0x02a3, B:75:0x02e7, B:77:0x02ed, B:81:0x035a, B:80:0x032f, B:83:0x0375, B:84:0x037a, B:89:0x0387), top: B:117:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x02ed A[Catch: Exception -> 0x03ca, CancellationException -> 0x03cc, all -> 0x0407, TryCatch #5 {all -> 0x0407, blocks: (B:103:0x03d5, B:106:0x03e7, B:113:0x0406, B:94:0x03c9, B:70:0x02a3, B:75:0x02e7, B:77:0x02ed, B:81:0x035a, B:80:0x032f, B:83:0x0375, B:84:0x037a, B:89:0x0387), top: B:117:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x032c  */
    /* JADX WARN: Code duplicated, block: B:80:0x032f A[Catch: Exception -> 0x03ca, CancellationException -> 0x03cc, all -> 0x0407, TryCatch #5 {all -> 0x0407, blocks: (B:103:0x03d5, B:106:0x03e7, B:113:0x0406, B:94:0x03c9, B:70:0x02a3, B:75:0x02e7, B:77:0x02ed, B:81:0x035a, B:80:0x032f, B:83:0x0375, B:84:0x037a, B:89:0x0387), top: B:117:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0375 A[Catch: Exception -> 0x03ca, CancellationException -> 0x03cc, all -> 0x0407, TRY_ENTER, TryCatch #5 {all -> 0x0407, blocks: (B:103:0x03d5, B:106:0x03e7, B:113:0x0406, B:94:0x03c9, B:70:0x02a3, B:75:0x02e7, B:77:0x02ed, B:81:0x035a, B:80:0x032f, B:83:0x0375, B:84:0x037a, B:89:0x0387), top: B:117:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x03c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x03c7  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        Object objCreate;
        String str2;
        String str3;
        List listEmptyList;
        String strJoinToString$default;
        StringBuilder sb;
        String string;
        final Channel channelChannel$default;
        String str4;
        Job jobLaunch$default;
        String str5;
        String str6;
        Channel channel;
        String str7;
        Object objGeneratePrimary;
        RuntimeResult runtimeResult;
        Job job;
        String str8;
        String str9;
        String str10;
        Channel channel2;
        String str11;
        RuntimeResult runtimeResult2;
        String str12;
        ConversationRepository conversationRepository;
        String text;
        AppRootKt$AssistantScreen$9$1$1 appRootKt$AssistantScreen$9$1$1;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            AppRootKt.AssistantScreen$lambda$135(this.$sending$delegate, true);
                            this.$progressMessage$delegate.setValue("جار حفظ الرسالة محلياً…");
                            this.$inferenceMessage$delegate.setValue(null);
                            this.$prompt$delegate.setValue("");
                            Log.i("AQX-Qwen-UI", "send_started");
                            try {
                                str = this.$activeConversationId;
                                ConversationRepository conversationRepository2 = this.$repository;
                                if (str != null) {
                                    this.L$0 = coroutineScope;
                                    this.L$1 = str;
                                    this.label = 2;
                                    if (conversationRepository2.append(str, "user", this.$text, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    str2 = str;
                                    str3 = str2;
                                    Log.i("AQX-Qwen-UI", "user_message_saved");
                                    this.$progressMessage$delegate.setValue("جار الاستدلال المحلي عبر Qwen…");
                                    AppRootKt.AssistantScreen$lambda$141(this.$cancellationRequested$delegate, false);
                                    if (str3 == null) {
                                        listEmptyList = CollectionsKt.emptyList();
                                    } else {
                                        listEmptyList = CollectionsKt.emptyList();
                                    }
                                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.takeLast(listEmptyList, 4), "\n", null, null, 0, null, new Function1() { // from class: com.aiquantx.ui.AppRootKt$AssistantScreen$9$1$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return AppRootKt$AssistantScreen$9$1$1.invokeSuspend$lambda$0((MessageEntity) obj2);
                                        }
                                    }, 30, null);
                                    String str13 = this.$text;
                                    sb = new StringBuilder();
                                    if (!StringsKt.isBlank(strJoinToString$default)) {
                                        sb.append("سياق المحادثة السابقة:\n").append(strJoinToString$default).append("\n\n");
                                    }
                                    sb.append("رسالة المستخدم الحالية:\n").append(str13);
                                    string = sb.toString();
                                    this.$streamedAnswer$delegate.setValue("");
                                    channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
                                    AppRootKt.AssistantScreen$lambda$138(this.$generationActive$delegate, true);
                                    Log.i("AQX-Qwen-UI", "generation_started");
                                    str4 = str2;
                                    jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AppRootKt$AssistantScreen$9$1$1$streamCollector$1(channelChannel$default, this.$streamedAnswer$delegate, null), 3, null);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                    this.L$2 = str4;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(strJoinToString$default);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(string);
                                    this.L$5 = channelChannel$default;
                                    this.L$6 = jobLaunch$default;
                                    this.label = 3;
                                    objGeneratePrimary = this.$dualOrchestrator.generatePrimary(string, 768, new Function1() { // from class: com.aiquantx.ui.AppRootKt$AssistantScreen$9$1$1$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return AppRootKt$AssistantScreen$9$1$1.invokeSuspend$lambda$2(channelChannel$default, (String) obj2);
                                        }
                                    }, this);
                                    if (objGeneratePrimary == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    str5 = str4;
                                    str6 = string;
                                    channel = channelChannel$default;
                                    str7 = strJoinToString$default;
                                    runtimeResult = (RuntimeResult) objGeneratePrimary;
                                    SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                    this.L$2 = str5;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(str7);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(channel);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(jobLaunch$default);
                                    this.L$7 = runtimeResult;
                                    this.label = 4;
                                    if (jobLaunch$default.join(this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    Channel channel3 = channel;
                                    job = jobLaunch$default;
                                    str8 = str5;
                                    str9 = str7;
                                    str10 = str6;
                                    channel2 = channel3;
                                    str11 = str3;
                                    runtimeResult2 = runtimeResult;
                                    if (runtimeResult2 instanceof RuntimeResult.Success) {
                                        Log.i("AQX-Qwen-UI", "generation_succeeded chars=" + ((RuntimeResult.Success) runtimeResult2).getText().length());
                                        this.$progressMessage$delegate.setValue("جار حفظ إجابة Qwen…");
                                        conversationRepository = this.$repository;
                                        text = ((RuntimeResult.Success) runtimeResult2).getText();
                                        appRootKt$AssistantScreen$9$1$1 = this;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(str9);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(str10);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(channel2);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(job);
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(runtimeResult);
                                        this.L$8 = SpillingKt.nullOutSpilledVariable(runtimeResult2);
                                        this.label = 6;
                                        if (conversationRepository.append(str8, "assistant", text, appRootKt$AssistantScreen$9$1$1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    } else {
                                        if (runtimeResult2 instanceof RuntimeResult.Failure) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        Log.e("AQX-Qwen-UI", "generation_failed code=" + ((RuntimeResult.Failure) runtimeResult2).getCode() + " message=" + ((RuntimeResult.Failure) runtimeResult2).getMessage());
                                        MutableState<String> mutableState = this.$inferenceMessage$delegate;
                                        if (Intrinsics.areEqual(((RuntimeResult.Failure) runtimeResult2).getCode(), "GENERATION_CANCELLED")) {
                                            str12 = "تم إيقاف الاستدلال. النموذج جاهز لطلب جديد.";
                                        } else {
                                            str12 = "تعذر إنشاء إجابة محلية (" + ((RuntimeResult.Failure) runtimeResult2).getCode() + "): " + ((RuntimeResult.Failure) runtimeResult2).getMessage();
                                        }
                                        mutableState.setValue(str12);
                                    }
                                    AppRootKt.AssistantScreen$lambda$138(this.$generationActive$delegate, false);
                                    AppRootKt.AssistantScreen$lambda$141(this.$cancellationRequested$delegate, false);
                                    AppRootKt.AssistantScreen$lambda$135(this.$sending$delegate, false);
                                    this.$progressMessage$delegate.setValue(null);
                                    return Unit.INSTANCE;
                                }
                                this.L$0 = coroutineScope;
                                this.L$1 = str;
                                this.label = 1;
                                objCreate = conversationRepository2.create("QWEN_3_5_2B", this.$text, this);
                                if (objCreate == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.$onConversationSelected.invoke((String) objCreate);
                                str2 = (String) objCreate;
                                str3 = str;
                                Log.i("AQX-Qwen-UI", "user_message_saved");
                                this.$progressMessage$delegate.setValue("جار الاستدلال المحلي عبر Qwen…");
                                AppRootKt.AssistantScreen$lambda$141(this.$cancellationRequested$delegate, false);
                                if (str3 == null && Intrinsics.areEqual(str2, str3)) {
                                    listEmptyList = AppRootKt.AssistantScreen$lambda$152(this.$messages$delegate);
                                } else {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.takeLast(listEmptyList, 4), "\n", null, null, 0, null, new Function1() { // from class: com.aiquantx.ui.AppRootKt$AssistantScreen$9$1$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return AppRootKt$AssistantScreen$9$1$1.invokeSuspend$lambda$0((MessageEntity) obj2);
                                    }
                                }, 30, null);
                                String str14 = this.$text;
                                sb = new StringBuilder();
                                if (!StringsKt.isBlank(strJoinToString$default)) {
                                    sb.append("سياق المحادثة السابقة:\n").append(strJoinToString$default).append("\n\n");
                                }
                                sb.append("رسالة المستخدم الحالية:\n").append(str14);
                                string = sb.toString();
                                this.$streamedAnswer$delegate.setValue("");
                                channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
                                AppRootKt.AssistantScreen$lambda$138(this.$generationActive$delegate, true);
                                Log.i("AQX-Qwen-UI", "generation_started");
                                str4 = str2;
                                jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AppRootKt$AssistantScreen$9$1$1$streamCollector$1(channelChannel$default, this.$streamedAnswer$delegate, null), 3, null);
                                try {
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                    this.L$2 = str4;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(strJoinToString$default);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(string);
                                    this.L$5 = channelChannel$default;
                                    this.L$6 = jobLaunch$default;
                                    this.label = 3;
                                    objGeneratePrimary = this.$dualOrchestrator.generatePrimary(string, 768, new Function1() { // from class: com.aiquantx.ui.AppRootKt$AssistantScreen$9$1$1$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return AppRootKt$AssistantScreen$9$1$1.invokeSuspend$lambda$2(channelChannel$default, (String) obj2);
                                        }
                                    }, this);
                                    if (objGeneratePrimary == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    str5 = str4;
                                    str6 = string;
                                    channel = channelChannel$default;
                                    str7 = strJoinToString$default;
                                    try {
                                        runtimeResult = (RuntimeResult) objGeneratePrimary;
                                        SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                        this.L$2 = str5;
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(str7);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(channel);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(jobLaunch$default);
                                        this.L$7 = runtimeResult;
                                        this.label = 4;
                                        if (jobLaunch$default.join(this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        Channel channel4 = channel;
                                        job = jobLaunch$default;
                                        str8 = str5;
                                        str9 = str7;
                                        str10 = str6;
                                        channel2 = channel4;
                                        str11 = str3;
                                        runtimeResult2 = runtimeResult;
                                        if (runtimeResult2 instanceof RuntimeResult.Success) {
                                            Log.i("AQX-Qwen-UI", "generation_succeeded chars=" + ((RuntimeResult.Success) runtimeResult2).getText().length());
                                            this.$progressMessage$delegate.setValue("جار حفظ إجابة Qwen…");
                                            conversationRepository = this.$repository;
                                            text = ((RuntimeResult.Success) runtimeResult2).getText();
                                            appRootKt$AssistantScreen$9$1$1 = this;
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(str9);
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(str10);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(channel2);
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(job);
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(runtimeResult);
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(runtimeResult2);
                                            this.label = 6;
                                            if (conversationRepository.append(str8, "assistant", text, appRootKt$AssistantScreen$9$1$1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        } else {
                                            if (runtimeResult2 instanceof RuntimeResult.Failure) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            Log.e("AQX-Qwen-UI", "generation_failed code=" + ((RuntimeResult.Failure) runtimeResult2).getCode() + " message=" + ((RuntimeResult.Failure) runtimeResult2).getMessage());
                                            MutableState<String> mutableState2 = this.$inferenceMessage$delegate;
                                            if (Intrinsics.areEqual(((RuntimeResult.Failure) runtimeResult2).getCode(), "GENERATION_CANCELLED")) {
                                                str12 = "تم إيقاف الاستدلال. النموذج جاهز لطلب جديد.";
                                            } else {
                                                str12 = "تعذر إنشاء إجابة محلية (" + ((RuntimeResult.Failure) runtimeResult2).getCode() + "): " + ((RuntimeResult.Failure) runtimeResult2).getMessage();
                                            }
                                            mutableState2.setValue(str12);
                                        }
                                        AppRootKt.AssistantScreen$lambda$138(this.$generationActive$delegate, false);
                                        AppRootKt.AssistantScreen$lambda$141(this.$cancellationRequested$delegate, false);
                                        AppRootKt.AssistantScreen$lambda$135(this.$sending$delegate, false);
                                        this.$progressMessage$delegate.setValue(null);
                                        return Unit.INSTANCE;
                                    } catch (Throwable th) {
                                        th = th;
                                        SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(str7);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(channel);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(jobLaunch$default);
                                        this.L$7 = th;
                                        this.label = 5;
                                        if (jobLaunch$default.join(this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    str5 = str4;
                                    str6 = string;
                                    channel = channelChannel$default;
                                    str7 = strJoinToString$default;
                                    SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(str7);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(channel);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(jobLaunch$default);
                                    this.L$7 = th;
                                    this.label = 5;
                                    if (jobLaunch$default.join(this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    throw th;
                                }
                            } catch (CancellationException e) {
                                throw e;
                            } catch (Exception e2) {
                                e = e2;
                                Log.e("AQX-Qwen-UI", "send_failed", e);
                                MutableState<String> mutableState3 = this.$inferenceMessage$delegate;
                                String message = e.getMessage();
                                if (message == null) {
                                    message = "خطأ غير معروف";
                                }
                                mutableState3.setValue("حدث خطأ أثناء حفظ الرسالة أو تشغيل النموذج: " + message);
                            } catch (Throwable th3) {
                                th = th3;
                                AppRootKt.AssistantScreen$lambda$138(this.$generationActive$delegate, false);
                                AppRootKt.AssistantScreen$lambda$141(this.$cancellationRequested$delegate, false);
                                AppRootKt.AssistantScreen$lambda$135(this.$sending$delegate, false);
                                this.$progressMessage$delegate.setValue(null);
                                throw th;
                            }
                            break;
                        case 1:
                            str = (String) this.L$1;
                            ResultKt.throwOnFailure(obj);
                            objCreate = obj;
                            this.$onConversationSelected.invoke((String) objCreate);
                            str2 = (String) objCreate;
                            str3 = str;
                            Log.i("AQX-Qwen-UI", "user_message_saved");
                            this.$progressMessage$delegate.setValue("جار الاستدلال المحلي عبر Qwen…");
                            AppRootKt.AssistantScreen$lambda$141(this.$cancellationRequested$delegate, false);
                            if (str3 == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.takeLast(listEmptyList, 4), "\n", null, null, 0, null, new Function1() { // from class: com.aiquantx.ui.AppRootKt$AssistantScreen$9$1$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AppRootKt$AssistantScreen$9$1$1.invokeSuspend$lambda$0((MessageEntity) obj2);
                                }
                            }, 30, null);
                            String str15 = this.$text;
                            sb = new StringBuilder();
                            if (!StringsKt.isBlank(strJoinToString$default)) {
                                sb.append("سياق المحادثة السابقة:\n").append(strJoinToString$default).append("\n\n");
                            }
                            sb.append("رسالة المستخدم الحالية:\n").append(str15);
                            string = sb.toString();
                            this.$streamedAnswer$delegate.setValue("");
                            channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
                            AppRootKt.AssistantScreen$lambda$138(this.$generationActive$delegate, true);
                            Log.i("AQX-Qwen-UI", "generation_started");
                            str4 = str2;
                            jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AppRootKt$AssistantScreen$9$1$1$streamCollector$1(channelChannel$default, this.$streamedAnswer$delegate, null), 3, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            this.L$2 = str4;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(strJoinToString$default);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(string);
                            this.L$5 = channelChannel$default;
                            this.L$6 = jobLaunch$default;
                            this.label = 3;
                            objGeneratePrimary = this.$dualOrchestrator.generatePrimary(string, 768, new Function1() { // from class: com.aiquantx.ui.AppRootKt$AssistantScreen$9$1$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AppRootKt$AssistantScreen$9$1$1.invokeSuspend$lambda$2(channelChannel$default, (String) obj2);
                                }
                            }, this);
                            if (objGeneratePrimary == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str5 = str4;
                            str6 = string;
                            channel = channelChannel$default;
                            str7 = strJoinToString$default;
                            runtimeResult = (RuntimeResult) objGeneratePrimary;
                            SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            this.L$2 = str5;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(str7);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(channel);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(jobLaunch$default);
                            this.L$7 = runtimeResult;
                            this.label = 4;
                            if (jobLaunch$default.join(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Channel channel5 = channel;
                            job = jobLaunch$default;
                            str8 = str5;
                            str9 = str7;
                            str10 = str6;
                            channel2 = channel5;
                            str11 = str3;
                            runtimeResult2 = runtimeResult;
                            if (runtimeResult2 instanceof RuntimeResult.Success) {
                                Log.i("AQX-Qwen-UI", "generation_succeeded chars=" + ((RuntimeResult.Success) runtimeResult2).getText().length());
                                this.$progressMessage$delegate.setValue("جار حفظ إجابة Qwen…");
                                conversationRepository = this.$repository;
                                text = ((RuntimeResult.Success) runtimeResult2).getText();
                                appRootKt$AssistantScreen$9$1$1 = this;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(str9);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(str10);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(channel2);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(job);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(runtimeResult);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(runtimeResult2);
                                this.label = 6;
                                if (conversationRepository.append(str8, "assistant", text, appRootKt$AssistantScreen$9$1$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (runtimeResult2 instanceof RuntimeResult.Failure) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                Log.e("AQX-Qwen-UI", "generation_failed code=" + ((RuntimeResult.Failure) runtimeResult2).getCode() + " message=" + ((RuntimeResult.Failure) runtimeResult2).getMessage());
                                MutableState<String> mutableState4 = this.$inferenceMessage$delegate;
                                if (Intrinsics.areEqual(((RuntimeResult.Failure) runtimeResult2).getCode(), "GENERATION_CANCELLED")) {
                                    str12 = "تم إيقاف الاستدلال. النموذج جاهز لطلب جديد.";
                                } else {
                                    str12 = "تعذر إنشاء إجابة محلية (" + ((RuntimeResult.Failure) runtimeResult2).getCode() + "): " + ((RuntimeResult.Failure) runtimeResult2).getMessage();
                                }
                                mutableState4.setValue(str12);
                            }
                            AppRootKt.AssistantScreen$lambda$138(this.$generationActive$delegate, false);
                            AppRootKt.AssistantScreen$lambda$141(this.$cancellationRequested$delegate, false);
                            AppRootKt.AssistantScreen$lambda$135(this.$sending$delegate, false);
                            this.$progressMessage$delegate.setValue(null);
                            return Unit.INSTANCE;
                        case 2:
                            str = (String) this.L$1;
                            ResultKt.throwOnFailure(obj);
                            str2 = str;
                            str3 = str2;
                            Log.i("AQX-Qwen-UI", "user_message_saved");
                            this.$progressMessage$delegate.setValue("جار الاستدلال المحلي عبر Qwen…");
                            AppRootKt.AssistantScreen$lambda$141(this.$cancellationRequested$delegate, false);
                            if (str3 == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.takeLast(listEmptyList, 4), "\n", null, null, 0, null, new Function1() { // from class: com.aiquantx.ui.AppRootKt$AssistantScreen$9$1$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AppRootKt$AssistantScreen$9$1$1.invokeSuspend$lambda$0((MessageEntity) obj2);
                                }
                            }, 30, null);
                            String str16 = this.$text;
                            sb = new StringBuilder();
                            if (!StringsKt.isBlank(strJoinToString$default)) {
                                sb.append("سياق المحادثة السابقة:\n").append(strJoinToString$default).append("\n\n");
                            }
                            sb.append("رسالة المستخدم الحالية:\n").append(str16);
                            string = sb.toString();
                            this.$streamedAnswer$delegate.setValue("");
                            channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
                            AppRootKt.AssistantScreen$lambda$138(this.$generationActive$delegate, true);
                            Log.i("AQX-Qwen-UI", "generation_started");
                            str4 = str2;
                            jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AppRootKt$AssistantScreen$9$1$1$streamCollector$1(channelChannel$default, this.$streamedAnswer$delegate, null), 3, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            this.L$2 = str4;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(strJoinToString$default);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(string);
                            this.L$5 = channelChannel$default;
                            this.L$6 = jobLaunch$default;
                            this.label = 3;
                            objGeneratePrimary = this.$dualOrchestrator.generatePrimary(string, 768, new Function1() { // from class: com.aiquantx.ui.AppRootKt$AssistantScreen$9$1$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AppRootKt$AssistantScreen$9$1$1.invokeSuspend$lambda$2(channelChannel$default, (String) obj2);
                                }
                            }, this);
                            if (objGeneratePrimary == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str5 = str4;
                            str6 = string;
                            channel = channelChannel$default;
                            str7 = strJoinToString$default;
                            runtimeResult = (RuntimeResult) objGeneratePrimary;
                            SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            this.L$2 = str5;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(str7);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(channel);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(jobLaunch$default);
                            this.L$7 = runtimeResult;
                            this.label = 4;
                            if (jobLaunch$default.join(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Channel channel6 = channel;
                            job = jobLaunch$default;
                            str8 = str5;
                            str9 = str7;
                            str10 = str6;
                            channel2 = channel6;
                            str11 = str3;
                            runtimeResult2 = runtimeResult;
                            if (runtimeResult2 instanceof RuntimeResult.Success) {
                                Log.i("AQX-Qwen-UI", "generation_succeeded chars=" + ((RuntimeResult.Success) runtimeResult2).getText().length());
                                this.$progressMessage$delegate.setValue("جار حفظ إجابة Qwen…");
                                conversationRepository = this.$repository;
                                text = ((RuntimeResult.Success) runtimeResult2).getText();
                                appRootKt$AssistantScreen$9$1$1 = this;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(str9);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(str10);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(channel2);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(job);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(runtimeResult);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(runtimeResult2);
                                this.label = 6;
                                if (conversationRepository.append(str8, "assistant", text, appRootKt$AssistantScreen$9$1$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (runtimeResult2 instanceof RuntimeResult.Failure) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                Log.e("AQX-Qwen-UI", "generation_failed code=" + ((RuntimeResult.Failure) runtimeResult2).getCode() + " message=" + ((RuntimeResult.Failure) runtimeResult2).getMessage());
                                MutableState<String> mutableState5 = this.$inferenceMessage$delegate;
                                if (Intrinsics.areEqual(((RuntimeResult.Failure) runtimeResult2).getCode(), "GENERATION_CANCELLED")) {
                                    str12 = "تم إيقاف الاستدلال. النموذج جاهز لطلب جديد.";
                                } else {
                                    str12 = "تعذر إنشاء إجابة محلية (" + ((RuntimeResult.Failure) runtimeResult2).getCode() + "): " + ((RuntimeResult.Failure) runtimeResult2).getMessage();
                                }
                                mutableState5.setValue(str12);
                            }
                            AppRootKt.AssistantScreen$lambda$138(this.$generationActive$delegate, false);
                            AppRootKt.AssistantScreen$lambda$141(this.$cancellationRequested$delegate, false);
                            AppRootKt.AssistantScreen$lambda$135(this.$sending$delegate, false);
                            this.$progressMessage$delegate.setValue(null);
                            return Unit.INSTANCE;
                        case 3:
                            jobLaunch$default = (Job) this.L$6;
                            channel = (Channel) this.L$5;
                            str6 = (String) this.L$4;
                            str7 = (String) this.L$3;
                            str5 = (String) this.L$2;
                            str3 = (String) this.L$1;
                            try {
                                ResultKt.throwOnFailure(obj);
                                objGeneratePrimary = obj;
                                runtimeResult = (RuntimeResult) objGeneratePrimary;
                                SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                this.L$2 = str5;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(str7);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(channel);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(jobLaunch$default);
                                this.L$7 = runtimeResult;
                                this.label = 4;
                                if (jobLaunch$default.join(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Channel channel7 = channel;
                                job = jobLaunch$default;
                                str8 = str5;
                                str9 = str7;
                                str10 = str6;
                                channel2 = channel7;
                                str11 = str3;
                                runtimeResult2 = runtimeResult;
                                if (runtimeResult2 instanceof RuntimeResult.Success) {
                                    Log.i("AQX-Qwen-UI", "generation_succeeded chars=" + ((RuntimeResult.Success) runtimeResult2).getText().length());
                                    this.$progressMessage$delegate.setValue("جار حفظ إجابة Qwen…");
                                    conversationRepository = this.$repository;
                                    text = ((RuntimeResult.Success) runtimeResult2).getText();
                                    appRootKt$AssistantScreen$9$1$1 = this;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(str9);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(str10);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(channel2);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(job);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(runtimeResult);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(runtimeResult2);
                                    this.label = 6;
                                    if (conversationRepository.append(str8, "assistant", text, appRootKt$AssistantScreen$9$1$1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } else {
                                    if (runtimeResult2 instanceof RuntimeResult.Failure) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    Log.e("AQX-Qwen-UI", "generation_failed code=" + ((RuntimeResult.Failure) runtimeResult2).getCode() + " message=" + ((RuntimeResult.Failure) runtimeResult2).getMessage());
                                    MutableState<String> mutableState6 = this.$inferenceMessage$delegate;
                                    if (Intrinsics.areEqual(((RuntimeResult.Failure) runtimeResult2).getCode(), "GENERATION_CANCELLED")) {
                                        str12 = "تم إيقاف الاستدلال. النموذج جاهز لطلب جديد.";
                                    } else {
                                        str12 = "تعذر إنشاء إجابة محلية (" + ((RuntimeResult.Failure) runtimeResult2).getCode() + "): " + ((RuntimeResult.Failure) runtimeResult2).getMessage();
                                    }
                                    mutableState6.setValue(str12);
                                }
                                AppRootKt.AssistantScreen$lambda$138(this.$generationActive$delegate, false);
                                AppRootKt.AssistantScreen$lambda$141(this.$cancellationRequested$delegate, false);
                                AppRootKt.AssistantScreen$lambda$135(this.$sending$delegate, false);
                                this.$progressMessage$delegate.setValue(null);
                                return Unit.INSTANCE;
                            } catch (Throwable th4) {
                                th = th4;
                                SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(str7);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(channel);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(jobLaunch$default);
                                this.L$7 = th;
                                this.label = 5;
                                if (jobLaunch$default.join(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                throw th;
                            }
                        case 4:
                            runtimeResult = (RuntimeResult) this.L$7;
                            Job job2 = (Job) this.L$6;
                            Channel channel8 = (Channel) this.L$5;
                            String str17 = (String) this.L$4;
                            String str18 = (String) this.L$3;
                            String str19 = (String) this.L$2;
                            String str20 = (String) this.L$1;
                            ResultKt.throwOnFailure(obj);
                            job = job2;
                            str8 = str19;
                            str9 = str18;
                            str10 = str17;
                            channel2 = channel8;
                            str11 = str20;
                            runtimeResult2 = runtimeResult;
                            if (runtimeResult2 instanceof RuntimeResult.Success) {
                                Log.i("AQX-Qwen-UI", "generation_succeeded chars=" + ((RuntimeResult.Success) runtimeResult2).getText().length());
                                this.$progressMessage$delegate.setValue("جار حفظ إجابة Qwen…");
                                conversationRepository = this.$repository;
                                text = ((RuntimeResult.Success) runtimeResult2).getText();
                                appRootKt$AssistantScreen$9$1$1 = this;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(str9);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(str10);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(channel2);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(job);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(runtimeResult);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(runtimeResult2);
                                this.label = 6;
                                if (conversationRepository.append(str8, "assistant", text, appRootKt$AssistantScreen$9$1$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (runtimeResult2 instanceof RuntimeResult.Failure) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                Log.e("AQX-Qwen-UI", "generation_failed code=" + ((RuntimeResult.Failure) runtimeResult2).getCode() + " message=" + ((RuntimeResult.Failure) runtimeResult2).getMessage());
                                MutableState<String> mutableState7 = this.$inferenceMessage$delegate;
                                if (Intrinsics.areEqual(((RuntimeResult.Failure) runtimeResult2).getCode(), "GENERATION_CANCELLED")) {
                                    str12 = "تم إيقاف الاستدلال. النموذج جاهز لطلب جديد.";
                                } else {
                                    str12 = "تعذر إنشاء إجابة محلية (" + ((RuntimeResult.Failure) runtimeResult2).getCode() + "): " + ((RuntimeResult.Failure) runtimeResult2).getMessage();
                                }
                                mutableState7.setValue(str12);
                            }
                            AppRootKt.AssistantScreen$lambda$138(this.$generationActive$delegate, false);
                            AppRootKt.AssistantScreen$lambda$141(this.$cancellationRequested$delegate, false);
                            AppRootKt.AssistantScreen$lambda$135(this.$sending$delegate, false);
                            this.$progressMessage$delegate.setValue(null);
                            return Unit.INSTANCE;
                        case 5:
                            th = (Throwable) this.L$7;
                            ResultKt.throwOnFailure(obj);
                            throw th;
                        case 6:
                            ResultKt.throwOnFailure(obj);
                            AppRootKt.AssistantScreen$lambda$138(this.$generationActive$delegate, false);
                            AppRootKt.AssistantScreen$lambda$141(this.$cancellationRequested$delegate, false);
                            AppRootKt.AssistantScreen$lambda$135(this.$sending$delegate, false);
                            this.$progressMessage$delegate.setValue(null);
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception e4) {
                e = e4;
            }
        } catch (CancellationException e5) {
            throw e5;
        } catch (Exception e6) {
            e = e6;
        } catch (Throwable th6) {
            th = th6;
        }
    }

    static final CharSequence invokeSuspend$lambda$0(MessageEntity message) {
        String role = Intrinsics.areEqual(message.getRole(), "assistant") ? "المساعد" : "المستخدم";
        return role + ": " + StringsKt.take(message.getContent(), 300);
    }

    static final Unit invokeSuspend$lambda$2(Channel $tokenChannel, String chunk) {
        $tokenChannel.mo9880trySendJP2dKIU(chunk);
        return Unit.INSTANCE;
    }
}
