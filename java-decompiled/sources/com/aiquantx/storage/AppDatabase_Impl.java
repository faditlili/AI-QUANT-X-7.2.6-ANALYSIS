package com.aiquantx.storage;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.room.InvalidationTracker;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: AppDatabase_Impl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\fH\u0016J\"\u0010\r\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u00100\u000eH\u0014J\u0016\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u000f0\u0012H\u0016J*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\u001a\u0010\u0016\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u000f\u0012\u0004\u0012\u00020\u00130\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/aiquantx/storage/AppDatabase_Impl;", "Lcom/aiquantx/storage/AppDatabase;", "<init>", "()V", "_conversationDao", "Lkotlin/Lazy;", "Lcom/aiquantx/storage/ConversationDao;", "createOpenDelegate", "Landroidx/room/RoomOpenDelegate;", "createInvalidationTracker", "Landroidx/room/InvalidationTracker;", "clearAllTables", "", "getRequiredTypeConverterClasses", "", "Lkotlin/reflect/KClass;", "", "getRequiredAutoMigrationSpecClasses", "", "Landroidx/room/migration/AutoMigrationSpec;", "createAutoMigrations", "Landroidx/room/migration/Migration;", "autoMigrationSpecs", "conversationDao", "storage"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class AppDatabase_Impl extends AppDatabase {
    private final Lazy<ConversationDao> _conversationDao = LazyKt.lazy(new Function0() { // from class: com.aiquantx.storage.AppDatabase_Impl$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AppDatabase_Impl._conversationDao$lambda$0(this.f$0);
        }
    });

    static final ConversationDao_Impl _conversationDao$lambda$0(AppDatabase_Impl this$0) {
        return new ConversationDao_Impl(this$0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.room.RoomDatabase
    public RoomOpenDelegate createOpenDelegate() {
        RoomOpenDelegate _openDelegate = new RoomOpenDelegate() { // from class: com.aiquantx.storage.AppDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(2, "b65a922d429337a3e7389e1448ba5347", "8a1a72ec7896c685e831f9265bb8077f");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void createAllTables(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `conversations` (`id` TEXT NOT NULL, `modelId` TEXT NOT NULL, `title` TEXT NOT NULL, `createdAtEpochMillis` INTEGER NOT NULL, `updatedAtEpochMillis` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `messages` (`id` TEXT NOT NULL, `conversationId` TEXT NOT NULL, `role` TEXT NOT NULL, `content` TEXT NOT NULL, `createdAtEpochMillis` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`conversationId`) REFERENCES `conversations`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_messages_conversationId` ON `messages` (`conversationId`)");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_messages_conversationId_createdAtEpochMillis` ON `messages` (`conversationId`, `createdAtEpochMillis`)");
                SQLite.execSQL(connection, RoomMasterTable.CREATE_QUERY);
                SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b65a922d429337a3e7389e1448ba5347')");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void dropAllTables(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `conversations`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `messages`");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onCreate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onOpen(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "PRAGMA foreign_keys = ON");
                this.this$0.internalInitInvalidationTracker(connection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPreMigrate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                DBUtil.dropFtsSyncTriggers(connection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPostMigrate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            @Override // androidx.room.RoomOpenDelegate
            public RoomOpenDelegate.ValidationResult onValidateSchema(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                Map _columnsConversations = new LinkedHashMap();
                _columnsConversations.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                _columnsConversations.put("modelId", new TableInfo.Column("modelId", "TEXT", true, 0, null, 1));
                _columnsConversations.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, 1));
                _columnsConversations.put("createdAtEpochMillis", new TableInfo.Column("createdAtEpochMillis", "INTEGER", true, 0, null, 1));
                _columnsConversations.put("updatedAtEpochMillis", new TableInfo.Column("updatedAtEpochMillis", "INTEGER", true, 0, null, 1));
                Set _foreignKeysConversations = new LinkedHashSet();
                Set _indicesConversations = new LinkedHashSet();
                TableInfo _infoConversations = new TableInfo("conversations", _columnsConversations, _foreignKeysConversations, _indicesConversations);
                TableInfo _existingConversations = TableInfo.INSTANCE.read(connection, "conversations");
                if (!_infoConversations.equals(_existingConversations)) {
                    return new RoomOpenDelegate.ValidationResult(false, "conversations(com.aiquantx.storage.ConversationEntity).\n Expected:\n" + _infoConversations + "\n Found:\n" + _existingConversations);
                }
                Map _columnsMessages = new LinkedHashMap();
                _columnsMessages.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                _columnsMessages.put("conversationId", new TableInfo.Column("conversationId", "TEXT", true, 0, null, 1));
                _columnsMessages.put("role", new TableInfo.Column("role", "TEXT", true, 0, null, 1));
                _columnsMessages.put("content", new TableInfo.Column("content", "TEXT", true, 0, null, 1));
                _columnsMessages.put("createdAtEpochMillis", new TableInfo.Column("createdAtEpochMillis", "INTEGER", true, 0, null, 1));
                Set _foreignKeysMessages = new LinkedHashSet();
                _foreignKeysMessages.add(new TableInfo.ForeignKey("conversations", "CASCADE", "NO ACTION", CollectionsKt.listOf("conversationId"), CollectionsKt.listOf("id")));
                Set _indicesMessages = new LinkedHashSet();
                _indicesMessages.add(new TableInfo.Index("index_messages_conversationId", false, CollectionsKt.listOf("conversationId"), CollectionsKt.listOf("ASC")));
                _indicesMessages.add(new TableInfo.Index("index_messages_conversationId_createdAtEpochMillis", false, CollectionsKt.listOf((Object[]) new String[]{"conversationId", "createdAtEpochMillis"}), CollectionsKt.listOf((Object[]) new String[]{"ASC", "ASC"})));
                TableInfo _infoMessages = new TableInfo("messages", _columnsMessages, _foreignKeysMessages, _indicesMessages);
                TableInfo _existingMessages = TableInfo.INSTANCE.read(connection, "messages");
                if (!_infoMessages.equals(_existingMessages)) {
                    return new RoomOpenDelegate.ValidationResult(false, "messages(com.aiquantx.storage.MessageEntity).\n Expected:\n" + _infoMessages + "\n Found:\n" + _existingMessages);
                }
                return new RoomOpenDelegate.ValidationResult(true, null);
            }
        };
        return _openDelegate;
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        Map _shadowTablesMap = new LinkedHashMap();
        Map _viewTables = new LinkedHashMap();
        return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "conversations", "messages");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.performClear(true, "conversations", "messages");
    }

    @Override // androidx.room.RoomDatabase
    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        Map _typeConvertersMap = new LinkedHashMap();
        _typeConvertersMap.put(Reflection.getOrCreateKotlinClass(ConversationDao.class), ConversationDao_Impl.INSTANCE.getRequiredConverters());
        return _typeConvertersMap;
    }

    @Override // androidx.room.RoomDatabase
    public Set<KClass<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecClasses() {
        Set _autoMigrationSpecsSet = new LinkedHashSet();
        return _autoMigrationSpecsSet;
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> createAutoMigrations(Map<KClass<? extends AutoMigrationSpec>, ? extends AutoMigrationSpec> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        List _autoMigrations = new ArrayList();
        return _autoMigrations;
    }

    @Override // com.aiquantx.storage.AppDatabase
    public ConversationDao conversationDao() {
        return this._conversationDao.getValue();
    }
}
