package com.aiquantx.storage;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.view.MotionEventCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ConversationDao.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000fH§@¢\u0006\u0002\u0010\u0010J&\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\bH§@¢\u0006\u0002\u0010\u0016J\u001c\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00040\u00032\u0006\u0010\u0018\u001a\u00020\bH'J\u0016\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u0016\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u001e\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u000fH\u0097@¢\u0006\u0002\u0010\u001eJ&\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0097@¢\u0006\u0002\u0010 ¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/aiquantx/storage/ConversationDao;", "", "observeAll", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/aiquantx/storage/ConversationEntity;", "getConversation", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertConversation", "", "item", "(Lcom/aiquantx/storage/ConversationEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertMessage", "Lcom/aiquantx/storage/MessageEntity;", "(Lcom/aiquantx/storage/MessageEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateConversation", "", "updatedAt", "", "title", "(Ljava/lang/String;JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeMessages", "conversationId", "messageCount", "deleteConversation", "createConversationWithFirstMessage", "conversation", "message", "(Lcom/aiquantx/storage/ConversationEntity;Lcom/aiquantx/storage/MessageEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "appendMessage", "(Ljava/lang/String;Lcom/aiquantx/storage/MessageEntity;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storage"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public interface ConversationDao {

    /* JADX INFO: renamed from: com.aiquantx.storage.ConversationDao$appendMessage$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConversationDao.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.storage.ConversationDao", f = "ConversationDao.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {MotionEventCompat.AXIS_GENERIC_15, MotionEventCompat.AXIS_GENERIC_16, AndroidUiModes.UI_MODE_NIGHT_MASK, 49}, m = "appendMessage$suspendImpl", n = {"$this", "conversationId", "message", "updatedAt", "$this", "conversationId", "message", "updatedAt", "$this", "conversationId", "message", "updatedAt", "$this", "conversationId", "message", "conversation", "updatedAt"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0"})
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
            return ConversationDao.appendMessage$suspendImpl(ConversationDao.this, null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.storage.ConversationDao$createConversationWithFirstMessage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConversationDao.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.storage.ConversationDao", f = "ConversationDao.kt", i = {0, 0, 0, 1, 1, 1}, l = {39, 40}, m = "createConversationWithFirstMessage$suspendImpl", n = {"$this", "conversation", "message", "$this", "conversation", "message"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C04331 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C04331(Continuation<? super C04331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConversationDao.createConversationWithFirstMessage$suspendImpl(ConversationDao.this, null, null, this);
        }
    }

    default Object appendMessage(String str, MessageEntity messageEntity, long j, Continuation<? super Unit> continuation) {
        return appendMessage$suspendImpl(this, str, messageEntity, j, continuation);
    }

    default Object createConversationWithFirstMessage(ConversationEntity conversationEntity, MessageEntity messageEntity, Continuation<? super Unit> continuation) {
        return createConversationWithFirstMessage$suspendImpl(this, conversationEntity, messageEntity, continuation);
    }

    Object deleteConversation(String str, Continuation<? super Integer> continuation);

    Object getConversation(String str, Continuation<? super ConversationEntity> continuation);

    Object insertConversation(ConversationEntity conversationEntity, Continuation<? super Unit> continuation);

    Object insertMessage(MessageEntity messageEntity, Continuation<? super Unit> continuation);

    Object messageCount(String str, Continuation<? super Integer> continuation);

    Flow<List<ConversationEntity>> observeAll();

    Flow<List<MessageEntity>> observeMessages(String conversationId);

    Object updateConversation(String str, long j, String str2, Continuation<? super Integer> continuation);

    /* JADX INFO: compiled from: ConversationDao.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class DefaultImpls {
        @Deprecated
        public static Object createConversationWithFirstMessage(ConversationDao $this, ConversationEntity conversation, MessageEntity message, Continuation<? super Unit> continuation) {
            return ConversationDao.super.createConversationWithFirstMessage(conversation, message, continuation);
        }

        @Deprecated
        public static Object appendMessage(ConversationDao $this, String conversationId, MessageEntity message, long updatedAt, Continuation<? super Unit> continuation) {
            return ConversationDao.super.appendMessage(conversationId, message, updatedAt, continuation);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    static /* synthetic */ Object createConversationWithFirstMessage$suspendImpl(ConversationDao $this, ConversationEntity conversation, MessageEntity message, Continuation<? super Unit> continuation) {
        C04331 c04331;
        if (continuation instanceof C04331) {
            c04331 = (C04331) continuation;
            if ((c04331.label & Integer.MIN_VALUE) != 0) {
                c04331.label -= Integer.MIN_VALUE;
            } else {
                c04331 = $this.new C04331(continuation);
            }
        } else {
            c04331 = $this.new C04331(continuation);
        }
        Object $result = c04331.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04331.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!Intrinsics.areEqual(conversation.getId(), message.getConversationId())) {
                    throw new IllegalArgumentException("Message must belong to the new conversation".toString());
                }
                c04331.L$0 = $this;
                c04331.L$1 = SpillingKt.nullOutSpilledVariable(conversation);
                c04331.L$2 = message;
                c04331.label = 1;
                if ($this.insertConversation(conversation, c04331) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c04331.L$0 = SpillingKt.nullOutSpilledVariable($this);
                c04331.L$1 = SpillingKt.nullOutSpilledVariable(conversation);
                c04331.L$2 = SpillingKt.nullOutSpilledVariable(message);
                c04331.label = 2;
                if ($this.insertMessage(message, c04331) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                message = (MessageEntity) c04331.L$2;
                conversation = (ConversationEntity) c04331.L$1;
                $this = (ConversationDao) c04331.L$0;
                ResultKt.throwOnFailure($result);
                c04331.L$0 = SpillingKt.nullOutSpilledVariable($this);
                c04331.L$1 = SpillingKt.nullOutSpilledVariable(conversation);
                c04331.L$2 = SpillingKt.nullOutSpilledVariable(message);
                c04331.label = 2;
                if ($this.insertMessage(message, c04331) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:36:0x010d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x010e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0116  */
    /* JADX WARN: Code duplicated, block: B:42:0x0122  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    static /* synthetic */ Object appendMessage$suspendImpl(ConversationDao $this, String conversationId, MessageEntity message, long updatedAt, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Object conversation;
        Object conversation2;
        ConversationDao $this2;
        Object obj;
        String conversationId2;
        long updatedAt2;
        ConversationEntity conversation3;
        String title;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!Intrinsics.areEqual(message.getConversationId(), conversationId)) {
                    throw new IllegalArgumentException("Conversation ID mismatch".toString());
                }
                anonymousClass2.L$0 = $this;
                anonymousClass2.L$1 = conversationId;
                anonymousClass2.L$2 = message;
                anonymousClass2.J$0 = updatedAt;
                anonymousClass2.label = 1;
                conversation = $this.getConversation(conversationId, anonymousClass2);
                if (conversation == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (conversation != null) {
                    throw new IllegalArgumentException("Conversation does not exist".toString());
                }
                anonymousClass2.L$0 = $this;
                anonymousClass2.L$1 = conversationId;
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(message);
                anonymousClass2.J$0 = updatedAt;
                anonymousClass2.label = 2;
                if ($this.insertMessage(message, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                anonymousClass2.L$0 = $this;
                anonymousClass2.L$1 = conversationId;
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(message);
                anonymousClass2.J$0 = updatedAt;
                anonymousClass2.label = 3;
                conversation2 = $this.getConversation(conversationId, anonymousClass2);
                if (conversation2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this2 = $this;
                obj = conversation2;
                conversationId2 = conversationId;
                updatedAt2 = updatedAt;
                conversation3 = (ConversationEntity) obj;
                if (conversation3 != null) {
                    throw new IllegalStateException("Conversation disappeared".toString());
                }
                title = conversation3.getTitle();
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable($this2);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(conversationId2);
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(message);
                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(conversation3);
                anonymousClass2.J$0 = updatedAt2;
                anonymousClass2.label = 4;
                if ($this2.updateConversation(conversationId2, updatedAt2, title, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                updatedAt = anonymousClass2.J$0;
                message = (MessageEntity) anonymousClass2.L$2;
                conversationId = (String) anonymousClass2.L$1;
                $this = (ConversationDao) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                conversation = $result;
                if (conversation != null) {
                    throw new IllegalArgumentException("Conversation does not exist".toString());
                }
                anonymousClass2.L$0 = $this;
                anonymousClass2.L$1 = conversationId;
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(message);
                anonymousClass2.J$0 = updatedAt;
                anonymousClass2.label = 2;
                if ($this.insertMessage(message, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                anonymousClass2.L$0 = $this;
                anonymousClass2.L$1 = conversationId;
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(message);
                anonymousClass2.J$0 = updatedAt;
                anonymousClass2.label = 3;
                conversation2 = $this.getConversation(conversationId, anonymousClass2);
                if (conversation2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this2 = $this;
                obj = conversation2;
                conversationId2 = conversationId;
                updatedAt2 = updatedAt;
                conversation3 = (ConversationEntity) obj;
                if (conversation3 != null) {
                    throw new IllegalStateException("Conversation disappeared".toString());
                }
                title = conversation3.getTitle();
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable($this2);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(conversationId2);
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(message);
                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(conversation3);
                anonymousClass2.J$0 = updatedAt2;
                anonymousClass2.label = 4;
                if ($this2.updateConversation(conversationId2, updatedAt2, title, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                updatedAt = anonymousClass2.J$0;
                message = (MessageEntity) anonymousClass2.L$2;
                conversationId = (String) anonymousClass2.L$1;
                $this = (ConversationDao) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                anonymousClass2.L$0 = $this;
                anonymousClass2.L$1 = conversationId;
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(message);
                anonymousClass2.J$0 = updatedAt;
                anonymousClass2.label = 3;
                conversation2 = $this.getConversation(conversationId, anonymousClass2);
                if (conversation2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this2 = $this;
                obj = conversation2;
                conversationId2 = conversationId;
                updatedAt2 = updatedAt;
                conversation3 = (ConversationEntity) obj;
                if (conversation3 != null) {
                    throw new IllegalStateException("Conversation disappeared".toString());
                }
                title = conversation3.getTitle();
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable($this2);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(conversationId2);
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(message);
                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(conversation3);
                anonymousClass2.J$0 = updatedAt2;
                anonymousClass2.label = 4;
                if ($this2.updateConversation(conversationId2, updatedAt2, title, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 3:
                long updatedAt3 = anonymousClass2.J$0;
                message = (MessageEntity) anonymousClass2.L$2;
                String conversationId3 = (String) anonymousClass2.L$1;
                ConversationDao $this3 = (ConversationDao) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                $this2 = $this3;
                obj = $result;
                conversationId2 = conversationId3;
                updatedAt2 = updatedAt3;
                conversation3 = (ConversationEntity) obj;
                if (conversation3 != null) {
                    throw new IllegalStateException("Conversation disappeared".toString());
                }
                title = conversation3.getTitle();
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable($this2);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(conversationId2);
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(message);
                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(conversation3);
                anonymousClass2.J$0 = updatedAt2;
                anonymousClass2.label = 4;
                if ($this2.updateConversation(conversationId2, updatedAt2, title, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 4:
                long updatedAt4 = anonymousClass2.J$0;
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
