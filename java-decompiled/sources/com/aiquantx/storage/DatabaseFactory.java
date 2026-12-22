package com.aiquantx.storage;

import android.content.Context;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DatabaseFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/aiquantx/storage/DatabaseFactory;", "", "<init>", "()V", "instance", "Lcom/aiquantx/storage/AppDatabase;", "get", "context", "Landroid/content/Context;", "closeForMaintenance", "", "storage"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class DatabaseFactory {
    public static final DatabaseFactory INSTANCE = new DatabaseFactory();
    private static volatile AppDatabase instance;

    private DatabaseFactory() {
    }

    public final AppDatabase get(Context context) {
        AppDatabase appDatabase;
        Intrinsics.checkNotNullParameter(context, "context");
        AppDatabase appDatabase2 = instance;
        if (appDatabase2 == null) {
            synchronized (this) {
                appDatabase = instance;
                if (appDatabase == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    RoomDatabase roomDatabaseBuild = Room.databaseBuilder(applicationContext, AppDatabase.class, "ai_quant_x_local.db").addMigrations(DatabaseMigrationsKt.getMIGRATION_1_2()).build();
                    AppDatabase it = (AppDatabase) roomDatabaseBuild;
                    instance = it;
                    appDatabase = (AppDatabase) roomDatabaseBuild;
                }
            }
            return appDatabase;
        }
        return appDatabase2;
    }

    public final synchronized void closeForMaintenance() {
        AppDatabase appDatabase = instance;
        if (appDatabase != null) {
            appDatabase.close();
        }
        instance = null;
    }
}
