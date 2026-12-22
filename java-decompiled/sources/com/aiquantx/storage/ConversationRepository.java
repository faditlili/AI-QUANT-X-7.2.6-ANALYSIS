package com.aiquantx.storage;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ConversationRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007J\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u00072\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0011J&\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/aiquantx/storage/ConversationRepository;", "", "dao", "Lcom/aiquantx/storage/ConversationDao;", "<init>", "(Lcom/aiquantx/storage/ConversationDao;)V", "observeConversations", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/aiquantx/storage/ConversationEntity;", "observeMessages", "Lcom/aiquantx/storage/MessageEntity;", "conversationId", "", "create", "modelId", "firstPrompt", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "append", "", "role", "content", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storage"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ConversationRepository {
    private final ConversationDao dao;

    /* JADX INFO: renamed from: com.aiquantx.storage.ConversationRepository$create$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConversationRepository.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.storage.ConversationRepository", f = "ConversationRepository.kt", i = {0, 0, 0, 0, 0}, l = {16}, m = "create", n = {"modelId", "firstPrompt", "id", "title", "now"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConversationRepository.this.create(null, null, this);
        }
    }

    public ConversationRepository(ConversationDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        this.dao = dao;
    }

    public final Flow<List<ConversationEntity>> observeConversations() {
        return this.dao.observeAll();
    }

    public final Flow<List<MessageEntity>> observeMessages(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return this.dao.observeMessages(conversationId);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object create(String modelId, String firstPrompt, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (StringsKt.isBlank(modelId)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                if (StringsKt.isBlank(firstPrompt)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                long now = System.currentTimeMillis();
                String id = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(id, "toString(...)");
                String title = StringsKt.take(new Regex("\\s+").replace(StringsKt.trim((CharSequence) firstPrompt).toString(), " "), 64);
                ConversationDao conversationDao = this.dao;
                ConversationEntity conversationEntity = new ConversationEntity(id, modelId, title, now, now);
                String id2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(id2, "toString(...)");
                MessageEntity messageEntity = new MessageEntity(id2, id, "user", StringsKt.trim((CharSequence) firstPrompt).toString(), now);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(modelId);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(firstPrompt);
                anonymousClass1.L$2 = id;
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(title);
                anonymousClass1.J$0 = now;
                anonymousClass1.label = 1;
                if (conversationDao.createConversationWithFirstMessage(conversationEntity, messageEntity, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return id;
            case 1:
                long j = anonymousClass1.J$0;
                String id3 = (String) anonymousClass1.L$2;
                ResultKt.throwOnFailure($result);
                return id3;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object append(String conversationId, String role, String content, Continuation<? super Unit> continuation) {
        if (!SetsKt.setOf((Object[]) new String[]{"user", "assistant", "system"}).contains(role)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (StringsKt.isBlank(content)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        long now = System.currentTimeMillis();
        ConversationDao conversationDao = this.dao;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Object objAppendMessage = conversationDao.appendMessage(conversationId, new MessageEntity(string, conversationId, role, content, now), now, continuation);
        return objAppendMessage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAppendMessage : Unit.INSTANCE;
    }

    public final Object delete(String conversationId, Continuation<? super Unit> continuation) {
        Object objDeleteConversation = this.dao.deleteConversation(conversationId, continuation);
        return objDeleteConversation == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteConversation : Unit.INSTANCE;
    }
}
