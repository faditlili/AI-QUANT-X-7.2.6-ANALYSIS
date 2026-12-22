package com.aiquantx.storage;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.room.RoomDatabase;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppDatabase.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/aiquantx/storage/AppDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "conversationDao", "Lcom/aiquantx/storage/ConversationDao;", "storage"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public abstract class AppDatabase extends RoomDatabase {
    public abstract ConversationDao conversationDao();
}
