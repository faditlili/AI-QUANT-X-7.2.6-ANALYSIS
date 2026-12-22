package com.aiquantx.storage;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.Flow;
import org.apache.tvm.TypeIndex;

/* JADX INFO: compiled from: ConversationDao_Impl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 (2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u0014J&\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u001d0\u001cH\u0016J\u0018\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001f\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010 J\u001c\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u001d0\u001c2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0016\u0010\"\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010 J&\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010&J\u0016\u0010'\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/aiquantx/storage/ConversationDao_Impl;", "Lcom/aiquantx/storage/ConversationDao;", "__db", "Landroidx/room/RoomDatabase;", "<init>", "(Landroidx/room/RoomDatabase;)V", "__insertAdapterOfConversationEntity", "Landroidx/room/EntityInsertAdapter;", "Lcom/aiquantx/storage/ConversationEntity;", "__insertAdapterOfMessageEntity", "Lcom/aiquantx/storage/MessageEntity;", "insertConversation", "", "item", "(Lcom/aiquantx/storage/ConversationEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertMessage", "(Lcom/aiquantx/storage/MessageEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createConversationWithFirstMessage", "conversation", "message", "(Lcom/aiquantx/storage/ConversationEntity;Lcom/aiquantx/storage/MessageEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "appendMessage", "conversationId", "", "updatedAt", "", "(Ljava/lang/String;Lcom/aiquantx/storage/MessageEntity;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeAll", "Lkotlinx/coroutines/flow/Flow;", "", "getConversation", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeMessages", "messageCount", "", "updateConversation", "title", "(Ljava/lang/String;JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteConversation", "Companion", "storage"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ConversationDao_Impl implements ConversationDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final RoomDatabase __db;
    private final EntityInsertAdapter<ConversationEntity> __insertAdapterOfConversationEntity;
    private final EntityInsertAdapter<MessageEntity> __insertAdapterOfMessageEntity;

    public ConversationDao_Impl(RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfConversationEntity = new EntityInsertAdapter<ConversationEntity>() { // from class: com.aiquantx.storage.ConversationDao_Impl.1
            @Override // androidx.room.EntityInsertAdapter
            protected String createQuery() {
                return "INSERT OR ABORT INTO `conversations` (`id`,`modelId`,`title`,`createdAtEpochMillis`,`updatedAtEpochMillis`) VALUES (?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertAdapter
            public void bind(SQLiteStatement statement, ConversationEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo8222bindText(1, entity.getId());
                statement.mo8222bindText(2, entity.getModelId());
                statement.mo8222bindText(3, entity.getTitle());
                statement.mo8220bindLong(4, entity.getCreatedAtEpochMillis());
                statement.mo8220bindLong(5, entity.getUpdatedAtEpochMillis());
            }
        };
        this.__insertAdapterOfMessageEntity = new EntityInsertAdapter<MessageEntity>() { // from class: com.aiquantx.storage.ConversationDao_Impl.2
            @Override // androidx.room.EntityInsertAdapter
            protected String createQuery() {
                return "INSERT OR ABORT INTO `messages` (`id`,`conversationId`,`role`,`content`,`createdAtEpochMillis`) VALUES (?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertAdapter
            public void bind(SQLiteStatement statement, MessageEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo8222bindText(1, entity.getId());
                statement.mo8222bindText(2, entity.getConversationId());
                statement.mo8222bindText(3, entity.getRole());
                statement.mo8222bindText(4, entity.getContent());
                statement.mo8220bindLong(5, entity.getCreatedAtEpochMillis());
            }
        };
    }

    @Override // com.aiquantx.storage.ConversationDao
    public Object insertConversation(final ConversationEntity item, Continuation<? super Unit> continuation) {
        Object objPerformSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.aiquantx.storage.ConversationDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationDao_Impl.insertConversation$lambda$0(this.f$0, item, (SQLiteConnection) obj);
            }
        }, continuation);
        return objPerformSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPerformSuspending : Unit.INSTANCE;
    }

    static final Unit insertConversation$lambda$0(ConversationDao_Impl this$0, ConversationEntity $item, SQLiteConnection _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        this$0.__insertAdapterOfConversationEntity.insert(_connection, $item);
        return Unit.INSTANCE;
    }

    @Override // com.aiquantx.storage.ConversationDao
    public Object insertMessage(final MessageEntity item, Continuation<? super Unit> continuation) {
        Object objPerformSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.aiquantx.storage.ConversationDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationDao_Impl.insertMessage$lambda$1(this.f$0, item, (SQLiteConnection) obj);
            }
        }, continuation);
        return objPerformSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPerformSuspending : Unit.INSTANCE;
    }

    static final Unit insertMessage$lambda$1(ConversationDao_Impl this$0, MessageEntity $item, SQLiteConnection _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        this$0.__insertAdapterOfMessageEntity.insert(_connection, $item);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.aiquantx.storage.ConversationDao_Impl$createConversationWithFirstMessage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConversationDao_Impl.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.storage.ConversationDao_Impl$createConversationWithFirstMessage$2", f = "ConversationDao_Impl.kt", i = {}, l = {TypeIndex.kTVMFFIFunction}, m = "invokeSuspend", n = {}, s = {})
    static final class C04352 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ ConversationEntity $conversation;
        final /* synthetic */ MessageEntity $message;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04352(ConversationEntity conversationEntity, MessageEntity messageEntity, Continuation<? super C04352> continuation) {
            super(1, continuation);
            this.$conversation = conversationEntity;
            this.$message = messageEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ConversationDao_Impl.this.new C04352(this.$conversation, this.$message, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C04352) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ConversationDao_Impl.super.createConversationWithFirstMessage(this.$conversation, this.$message, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.aiquantx.storage.ConversationDao
    public Object createConversationWithFirstMessage(ConversationEntity conversation, MessageEntity message, Continuation<? super Unit> continuation) {
        Object objPerformInTransactionSuspending = DBUtil.performInTransactionSuspending(this.__db, new C04352(conversation, message, null), continuation);
        return objPerformInTransactionSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPerformInTransactionSuspending : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.aiquantx.storage.ConversationDao_Impl$appendMessage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConversationDao_Impl.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.storage.ConversationDao_Impl$appendMessage$2", f = "ConversationDao_Impl.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    static final class C04342 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $conversationId;
        final /* synthetic */ MessageEntity $message;
        final /* synthetic */ long $updatedAt;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04342(String str, MessageEntity messageEntity, long j, Continuation<? super C04342> continuation) {
            super(1, continuation);
            this.$conversationId = str;
            this.$message = messageEntity;
            this.$updatedAt = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ConversationDao_Impl.this.new C04342(this.$conversationId, this.$message, this.$updatedAt, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C04342) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ConversationDao_Impl.super.appendMessage(this.$conversationId, this.$message, this.$updatedAt, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.aiquantx.storage.ConversationDao
    public Object appendMessage(String conversationId, MessageEntity message, long updatedAt, Continuation<? super Unit> continuation) {
        Object objPerformInTransactionSuspending = DBUtil.performInTransactionSuspending(this.__db, new C04342(conversationId, message, updatedAt, null), continuation);
        return objPerformInTransactionSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPerformInTransactionSuspending : Unit.INSTANCE;
    }

    @Override // com.aiquantx.storage.ConversationDao
    public Flow<List<ConversationEntity>> observeAll() {
        final String _sql = "SELECT * FROM conversations ORDER BY updatedAtEpochMillis DESC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"conversations"}, new Function1() { // from class: com.aiquantx.storage.ConversationDao_Impl$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationDao_Impl.observeAll$lambda$2(_sql, (SQLiteConnection) obj);
            }
        });
    }

    static final List observeAll$lambda$2(String $_sql, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
            int _columnIndexOfModelId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "modelId");
            int _columnIndexOfTitle = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "title");
            int _columnIndexOfCreatedAtEpochMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAtEpochMillis");
            int _columnIndexOfUpdatedAtEpochMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updatedAtEpochMillis");
            List _result = new ArrayList();
            while (_stmt.step()) {
                String _tmpId = _stmt.getText(_columnIndexOfId);
                String _tmpModelId = _stmt.getText(_columnIndexOfModelId);
                String _tmpTitle = _stmt.getText(_columnIndexOfTitle);
                long _tmpCreatedAtEpochMillis = _stmt.getLong(_columnIndexOfCreatedAtEpochMillis);
                long _tmpUpdatedAtEpochMillis = _stmt.getLong(_columnIndexOfUpdatedAtEpochMillis);
                ConversationEntity _item = new ConversationEntity(_tmpId, _tmpModelId, _tmpTitle, _tmpCreatedAtEpochMillis, _tmpUpdatedAtEpochMillis);
                _result.add(_item);
            }
            _stmt.close();
            return _result;
        } catch (Throwable th) {
            _stmt.close();
            throw th;
        }
    }

    @Override // com.aiquantx.storage.ConversationDao
    public Object getConversation(final String id, Continuation<? super ConversationEntity> continuation) {
        final String _sql = "SELECT * FROM conversations WHERE id = ? LIMIT 1";
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.aiquantx.storage.ConversationDao_Impl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationDao_Impl.getConversation$lambda$3(_sql, id, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    static final ConversationEntity getConversation$lambda$3(String $_sql, String $id, SQLiteConnection _connection) {
        ConversationEntity _result;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.mo8222bindText(1, $id);
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
            int _columnIndexOfModelId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "modelId");
            int _columnIndexOfTitle = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "title");
            int _columnIndexOfCreatedAtEpochMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAtEpochMillis");
            int _columnIndexOfUpdatedAtEpochMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updatedAtEpochMillis");
            if (_stmt.step()) {
                String _tmpId = _stmt.getText(_columnIndexOfId);
                String _tmpModelId = _stmt.getText(_columnIndexOfModelId);
                String _tmpTitle = _stmt.getText(_columnIndexOfTitle);
                long _tmpCreatedAtEpochMillis = _stmt.getLong(_columnIndexOfCreatedAtEpochMillis);
                long _tmpUpdatedAtEpochMillis = _stmt.getLong(_columnIndexOfUpdatedAtEpochMillis);
                _result = new ConversationEntity(_tmpId, _tmpModelId, _tmpTitle, _tmpCreatedAtEpochMillis, _tmpUpdatedAtEpochMillis);
            } else {
                _result = null;
            }
            return _result;
        } finally {
            _stmt.close();
        }
    }

    @Override // com.aiquantx.storage.ConversationDao
    public Flow<List<MessageEntity>> observeMessages(final String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        final String _sql = "SELECT * FROM messages WHERE conversationId = ? ORDER BY createdAtEpochMillis ASC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"messages"}, new Function1() { // from class: com.aiquantx.storage.ConversationDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationDao_Impl.observeMessages$lambda$4(_sql, conversationId, (SQLiteConnection) obj);
            }
        });
    }

    static final List observeMessages$lambda$4(String $_sql, String $conversationId, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.mo8222bindText(1, $conversationId);
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
            int _columnIndexOfConversationId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "conversationId");
            int _columnIndexOfRole = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "role");
            int _columnIndexOfContent = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "content");
            int _columnIndexOfCreatedAtEpochMillis = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAtEpochMillis");
            List _result = new ArrayList();
            while (_stmt.step()) {
                String _tmpId = _stmt.getText(_columnIndexOfId);
                String _tmpConversationId = _stmt.getText(_columnIndexOfConversationId);
                String _tmpRole = _stmt.getText(_columnIndexOfRole);
                String _tmpContent = _stmt.getText(_columnIndexOfContent);
                long _tmpCreatedAtEpochMillis = _stmt.getLong(_columnIndexOfCreatedAtEpochMillis);
                MessageEntity _item = new MessageEntity(_tmpId, _tmpConversationId, _tmpRole, _tmpContent, _tmpCreatedAtEpochMillis);
                _result.add(_item);
            }
            _stmt.close();
            return _result;
        } catch (Throwable th) {
            _stmt.close();
            throw th;
        }
    }

    @Override // com.aiquantx.storage.ConversationDao
    public Object messageCount(final String conversationId, Continuation<? super Integer> continuation) {
        final String _sql = "SELECT COUNT(*) FROM messages WHERE conversationId = ?";
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.aiquantx.storage.ConversationDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(ConversationDao_Impl.messageCount$lambda$5(_sql, conversationId, (SQLiteConnection) obj));
            }
        }, continuation);
    }

    static final int messageCount$lambda$5(String $_sql, String $conversationId, SQLiteConnection _connection) {
        int _tmp;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.mo8222bindText(1, $conversationId);
            if (_stmt.step()) {
                _tmp = (int) _stmt.getLong(0);
            } else {
                _tmp = 0;
            }
            return _tmp;
        } finally {
            _stmt.close();
        }
    }

    @Override // com.aiquantx.storage.ConversationDao
    public Object updateConversation(final String id, final long updatedAt, final String title, Continuation<? super Integer> continuation) {
        final String _sql = "UPDATE conversations SET updatedAtEpochMillis = ?, title = ? WHERE id = ?";
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.aiquantx.storage.ConversationDao_Impl$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(ConversationDao_Impl.updateConversation$lambda$6(_sql, updatedAt, title, id, (SQLiteConnection) obj));
            }
        }, continuation);
    }

    static final int updateConversation$lambda$6(String $_sql, long $updatedAt, String $title, String $id, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.mo8220bindLong(1, $updatedAt);
            _stmt.mo8222bindText(2, $title);
            _stmt.mo8222bindText(3, $id);
            _stmt.step();
            return SQLiteConnectionUtil.getTotalChangedRows(_connection);
        } finally {
            _stmt.close();
        }
    }

    @Override // com.aiquantx.storage.ConversationDao
    public Object deleteConversation(final String id, Continuation<? super Integer> continuation) {
        final String _sql = "DELETE FROM conversations WHERE id = ?";
        return DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.aiquantx.storage.ConversationDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(ConversationDao_Impl.deleteConversation$lambda$7(_sql, id, (SQLiteConnection) obj));
            }
        }, continuation);
    }

    static final int deleteConversation$lambda$7(String $_sql, String $id, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.mo8222bindText(1, $id);
            _stmt.step();
            return SQLiteConnectionUtil.getTotalChangedRows(_connection);
        } finally {
            _stmt.close();
        }
    }

    /* JADX INFO: compiled from: ConversationDao_Impl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/aiquantx/storage/ConversationDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "storage"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<KClass<?>> getRequiredConverters() {
            return CollectionsKt.emptyList();
        }
    }
}
