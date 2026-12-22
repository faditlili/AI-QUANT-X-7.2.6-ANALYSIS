package com.aiquantx.storage;

import android.database.Cursor;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DatabaseMigrations.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"MIGRATION_1_2", "Landroidx/room/migration/Migration;", "getMIGRATION_1_2", "()Landroidx/room/migration/Migration;", "storage"}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class DatabaseMigrationsKt {
    private static final Migration MIGRATION_1_2 = new Migration() { // from class: com.aiquantx.storage.DatabaseMigrationsKt$MIGRATION_1_2$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            Cursor cursorQuery = db.query("SELECT COUNT(*) FROM messages m LEFT JOIN conversations c ON c.id = m.conversationId WHERE c.id IS NULL");
            try {
                Cursor cursor = cursorQuery;
                long orphanCount = cursor.moveToFirst() ? cursor.getLong(0) : 0L;
                CloseableKt.closeFinally(cursorQuery, null);
                if (!(orphanCount == 0)) {
                    throw new IllegalStateException(("Database contains " + orphanCount + " orphan messages; export/repair the database before upgrading").toString());
                }
                db.execSQL("CREATE TABLE IF NOT EXISTS messages_new (\n                id TEXT NOT NULL,\n                conversationId TEXT NOT NULL,\n                role TEXT NOT NULL,\n                content TEXT NOT NULL,\n                createdAtEpochMillis INTEGER NOT NULL,\n                PRIMARY KEY(id),\n                FOREIGN KEY(conversationId) REFERENCES conversations(id) ON UPDATE NO ACTION ON DELETE CASCADE\n            )");
                db.execSQL("INSERT INTO messages_new (id, conversationId, role, content, createdAtEpochMillis) SELECT id, conversationId, role, content, createdAtEpochMillis FROM messages");
                db.execSQL("DROP TABLE messages");
                db.execSQL("ALTER TABLE messages_new RENAME TO messages");
                db.execSQL("CREATE INDEX IF NOT EXISTS index_messages_conversationId ON messages(conversationId)");
                db.execSQL("CREATE INDEX IF NOT EXISTS index_messages_conversationId_createdAtEpochMillis ON messages(conversationId, createdAtEpochMillis)");
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursorQuery, th);
                    throw th2;
                }
            }
        }
    };

    public static final Migration getMIGRATION_1_2() {
        return MIGRATION_1_2;
    }
}
