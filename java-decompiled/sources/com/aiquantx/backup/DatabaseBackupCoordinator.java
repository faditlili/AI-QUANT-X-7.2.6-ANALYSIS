package com.aiquantx.backup;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.modelmanager.ModelCatalog;
import com.aiquantx.modelmanager.ModelFileVerifier;
import com.aiquantx.storage.AppSettings;
import com.aiquantx.storage.DatabaseFactory;
import com.aiquantx.storage.SettingsStore;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DatabaseBackupCoordinator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000bH\u0002J\u0018\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002J\u0018\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002J\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u000bH\u0002J\u0010\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u000bH\u0002J\u0010\u0010 \u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u000bH\u0002J\u0010\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u000bH\u0002J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u000bH\u0002J\\\u0010$\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000b2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00160'2\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160)2\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00160)2\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00160)H\u0002J\u0010\u0010,\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002J\u0010\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u000bH\u0002J\u0018\u00100\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u000bH\u0002R\u0016\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\r¨\u00062"}, d2 = {"Lcom/aiquantx/backup/DatabaseBackupCoordinator;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "appContext", "kotlin.jvm.PlatformType", "operationLock", "Lkotlinx/coroutines/sync/Mutex;", "databaseFile", "Ljava/io/File;", "getDatabaseFile", "()Ljava/io/File;", "engineDatabaseFile", "getEngineDatabaseFile", "modelsDirectory", "getModelsDirectory", "createBackup", "destination", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreBackup", "", "archive", "readSettingsSnapshot", "Lcom/aiquantx/storage/AppSettings;", "file", "snapshotSqlite", "source", "Landroid/database/sqlite/SQLiteDatabase;", "verifyRoomDatabase", "verifyEngineDatabase", "verifyIntegrity", "installRoomDatabase", "staged", "installEngineDatabase", "replaceDatabaseFile", "live", "validate", "Lkotlin/Function1;", "beforeInstall", "Lkotlin/Function0;", "afterInstall", "beforeRollback", "hasGgufMagic", "", "installModels", "stage", "move", "target", "backup"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class DatabaseBackupCoordinator {
    private final Context appContext;
    private final Mutex operationLock;

    public DatabaseBackupCoordinator(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.appContext = context.getApplicationContext();
        this.operationLock = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getDatabaseFile() {
        File databasePath = this.appContext.getDatabasePath("ai_quant_x_local.db");
        Intrinsics.checkNotNullExpressionValue(databasePath, "getDatabasePath(...)");
        return databasePath;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getEngineDatabaseFile() {
        return new File(this.appContext.getFilesDir(), "aiquantx/ai_quant_x.db");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getModelsDirectory() {
        return new File(this.appContext.getFilesDir(), "models");
    }

    /* JADX INFO: renamed from: com.aiquantx.backup.DatabaseBackupCoordinator$createBackup$2, reason: invalid class name */
    /* JADX INFO: compiled from: DatabaseBackupCoordinator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.backup.DatabaseBackupCoordinator$createBackup$2", f = "DatabaseBackupCoordinator.kt", i = {0, 0, 1, 1, 1}, l = {404, 34}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-DatabaseBackupCoordinator$createBackup$2$1"}, s = {"L$0", "I$0", "L$0", "I$0", "I$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
        final /* synthetic */ File $destination;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(File file, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$destination = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DatabaseBackupCoordinator.this.new AnonymousClass2(this.$destination, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0098 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0099  */
        /* JADX WARN: Code duplicated, block: B:23:0x00a3 A[Catch: all -> 0x002f, TryCatch #1 {all -> 0x002f, blocks: (B:7:0x0029, B:21:0x009a, B:23:0x00a3, B:25:0x00aa, B:33:0x00b9, B:35:0x00cb, B:51:0x0207, B:57:0x0217, B:58:0x0223, B:55:0x0213, B:56:0x0216, B:59:0x0224, B:60:0x0230, B:61:0x0231, B:62:0x023d, B:17:0x0075, B:37:0x00f6, B:39:0x0138, B:40:0x0155, B:42:0x0165, B:44:0x016f, B:46:0x0181, B:47:0x0188, B:48:0x01a0, B:49:0x01ac, B:50:0x01ad), top: B:66:0x000d, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:25:0x00aa A[Catch: all -> 0x002f, TryCatch #1 {all -> 0x002f, blocks: (B:7:0x0029, B:21:0x009a, B:23:0x00a3, B:25:0x00aa, B:33:0x00b9, B:35:0x00cb, B:51:0x0207, B:57:0x0217, B:58:0x0223, B:55:0x0213, B:56:0x0216, B:59:0x0224, B:60:0x0230, B:61:0x0231, B:62:0x023d, B:17:0x0075, B:37:0x00f6, B:39:0x0138, B:40:0x0155, B:42:0x0165, B:44:0x016f, B:46:0x0181, B:47:0x0188, B:48:0x01a0, B:49:0x01ac, B:50:0x01ad), top: B:66:0x000d, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:29:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:31:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:33:0x00b9 A[Catch: all -> 0x002f, TryCatch #1 {all -> 0x002f, blocks: (B:7:0x0029, B:21:0x009a, B:23:0x00a3, B:25:0x00aa, B:33:0x00b9, B:35:0x00cb, B:51:0x0207, B:57:0x0217, B:58:0x0223, B:55:0x0213, B:56:0x0216, B:59:0x0224, B:60:0x0230, B:61:0x0231, B:62:0x023d, B:17:0x0075, B:37:0x00f6, B:39:0x0138, B:40:0x0155, B:42:0x0165, B:44:0x016f, B:46:0x0181, B:47:0x0188, B:48:0x01a0, B:49:0x01ac, B:50:0x01ad), top: B:66:0x000d, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x00cb A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #1 {all -> 0x002f, blocks: (B:7:0x0029, B:21:0x009a, B:23:0x00a3, B:25:0x00aa, B:33:0x00b9, B:35:0x00cb, B:51:0x0207, B:57:0x0217, B:58:0x0223, B:55:0x0213, B:56:0x0216, B:59:0x0224, B:60:0x0230, B:61:0x0231, B:62:0x023d, B:17:0x0075, B:37:0x00f6, B:39:0x0138, B:40:0x0155, B:42:0x0165, B:44:0x016f, B:46:0x0181, B:47:0x0188, B:48:0x01a0, B:49:0x01ac, B:50:0x01ad), top: B:66:0x000d, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0138 A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:37:0x00f6, B:39:0x0138, B:40:0x0155, B:42:0x0165, B:44:0x016f, B:46:0x0181, B:47:0x0188, B:48:0x01a0, B:49:0x01ac, B:50:0x01ad), top: B:65:0x00f6, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x0165 A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:37:0x00f6, B:39:0x0138, B:40:0x0155, B:42:0x0165, B:44:0x016f, B:46:0x0181, B:47:0x0188, B:48:0x01a0, B:49:0x01ac, B:50:0x01ad), top: B:65:0x00f6, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x016f A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:37:0x00f6, B:39:0x0138, B:40:0x0155, B:42:0x0165, B:44:0x016f, B:46:0x0181, B:47:0x0188, B:48:0x01a0, B:49:0x01ac, B:50:0x01ad), top: B:65:0x00f6, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:46:0x0181 A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:37:0x00f6, B:39:0x0138, B:40:0x0155, B:42:0x0165, B:44:0x016f, B:46:0x0181, B:47:0x0188, B:48:0x01a0, B:49:0x01ac, B:50:0x01ad), top: B:65:0x00f6, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x01a0 A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:37:0x00f6, B:39:0x0138, B:40:0x0155, B:42:0x0165, B:44:0x016f, B:46:0x0181, B:47:0x0188, B:48:0x01a0, B:49:0x01ac, B:50:0x01ad), top: B:65:0x00f6, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0217 A[Catch: all -> 0x002f, TryCatch #1 {all -> 0x002f, blocks: (B:7:0x0029, B:21:0x009a, B:23:0x00a3, B:25:0x00aa, B:33:0x00b9, B:35:0x00cb, B:51:0x0207, B:57:0x0217, B:58:0x0223, B:55:0x0213, B:56:0x0216, B:59:0x0224, B:60:0x0230, B:61:0x0231, B:62:0x023d, B:17:0x0075, B:37:0x00f6, B:39:0x0138, B:40:0x0155, B:42:0x0165, B:44:0x016f, B:46:0x0181, B:47:0x0188, B:48:0x01a0, B:49:0x01ac, B:50:0x01ad), top: B:66:0x000d, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x0224 A[Catch: all -> 0x002f, TryCatch #1 {all -> 0x002f, blocks: (B:7:0x0029, B:21:0x009a, B:23:0x00a3, B:25:0x00aa, B:33:0x00b9, B:35:0x00cb, B:51:0x0207, B:57:0x0217, B:58:0x0223, B:55:0x0213, B:56:0x0216, B:59:0x0224, B:60:0x0230, B:61:0x0231, B:62:0x023d, B:17:0x0075, B:37:0x00f6, B:39:0x0138, B:40:0x0155, B:42:0x0165, B:44:0x016f, B:46:0x0181, B:47:0x0188, B:48:0x01a0, B:49:0x01ac, B:50:0x01ad), top: B:66:0x000d, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:61:0x0231 A[Catch: all -> 0x002f, TryCatch #1 {all -> 0x002f, blocks: (B:7:0x0029, B:21:0x009a, B:23:0x00a3, B:25:0x00aa, B:33:0x00b9, B:35:0x00cb, B:51:0x0207, B:57:0x0217, B:58:0x0223, B:55:0x0213, B:56:0x0216, B:59:0x0224, B:60:0x0230, B:61:0x0231, B:62:0x023d, B:17:0x0075, B:37:0x00f6, B:39:0x0138, B:40:0x0155, B:42:0x0165, B:44:0x016f, B:46:0x0181, B:47:0x0188, B:48:0x01a0, B:49:0x01ac, B:50:0x01ad), top: B:66:0x000d, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:65:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object owner$iv;
            Mutex $this$withLock_u24default$iv;
            int $i$f$withLock;
            DatabaseBackupCoordinator databaseBackupCoordinator;
            File file;
            Object objFirst;
            AppSettings settings;
            File it;
            boolean z;
            File work;
            List entries;
            File qwenFile;
            File parentFile;
            boolean z2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        Mutex $this$withLock_u24default$iv2 = DatabaseBackupCoordinator.this.operationLock;
                        DatabaseBackupCoordinator databaseBackupCoordinator2 = DatabaseBackupCoordinator.this;
                        File file2 = this.$destination;
                        owner$iv = null;
                        this.L$0 = $this$withLock_u24default$iv2;
                        this.L$1 = databaseBackupCoordinator2;
                        this.L$2 = file2;
                        this.I$0 = 0;
                        this.label = 1;
                        if ($this$withLock_u24default$iv2.lock(null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        $i$f$withLock = 0;
                        databaseBackupCoordinator = databaseBackupCoordinator2;
                        file = file2;
                        Context context = databaseBackupCoordinator.appContext;
                        Intrinsics.checkNotNullExpressionValue(context, "access$getAppContext$p(...)");
                        Flow<AppSettings> settings2 = new SettingsStore(context).getSettings();
                        this.L$0 = $this$withLock_u24default$iv;
                        this.L$1 = databaseBackupCoordinator;
                        this.L$2 = file;
                        this.I$0 = $i$f$withLock;
                        this.I$1 = 0;
                        this.label = 2;
                        objFirst = FlowKt.first(settings2, this);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        settings = (AppSettings) objFirst;
                        it = file.getParentFile();
                        z = false;
                        if (it != null) {
                            if (!it.exists() || it.mkdirs()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                z = true;
                            }
                        }
                        if (z) {
                            throw new IllegalArgumentException("Could not create backup directory".toString());
                        }
                        if (Intrinsics.areEqual(file.getCanonicalFile(), databaseBackupCoordinator.getDatabaseFile().getCanonicalFile())) {
                            throw new IllegalArgumentException("Backup destination cannot be the live database".toString());
                        }
                        work = new File(databaseBackupCoordinator.appContext.getCacheDir(), "aqx-backup-" + UUID.randomUUID());
                        if (!work.mkdirs()) {
                            throw new IllegalStateException("Could not create temporary backup directory".toString());
                        }
                        try {
                            entries = new ArrayList();
                            DatabaseFactory databaseFactory = DatabaseFactory.INSTANCE;
                            Context context2 = databaseBackupCoordinator.appContext;
                            Intrinsics.checkNotNullExpressionValue(context2, "access$getAppContext$p(...)");
                            databaseFactory.get(context2).getOpenHelper().getWritableDatabase();
                            File roomSnapshot = new File(work, "ai_quant_x_local.db");
                            databaseBackupCoordinator.snapshotSqlite(databaseBackupCoordinator.getDatabaseFile(), roomSnapshot);
                            databaseBackupCoordinator.verifyRoomDatabase(roomSnapshot);
                            entries.add(TuplesKt.to(roomSnapshot, "database/ai_quant_x_local.db"));
                            if (databaseBackupCoordinator.getEngineDatabaseFile().isFile()) {
                                File engineSnapshot = new File(work, "ai_quant_x_engine.db");
                                databaseBackupCoordinator.snapshotSqlite(databaseBackupCoordinator.getEngineDatabaseFile(), engineSnapshot);
                                databaseBackupCoordinator.verifyEngineDatabase(engineSnapshot);
                                entries.add(TuplesKt.to(engineSnapshot, "engine/ai_quant_x.db"));
                            }
                            qwenFile = new File(databaseBackupCoordinator.getModelsDirectory(), ModelCatalog.QWEN_FILE_NAME);
                            if (qwenFile.isFile()) {
                                if (!ModelFileVerifier.INSTANCE.matches(qwenFile, ModelCatalog.QWEN_SHA256)) {
                                    throw new IllegalArgumentException("The installed Qwen model does not match the pinned SHA-256 digest".toString());
                                }
                                File modelStage = new File(work, "models");
                                File copy = new File(modelStage, ModelCatalog.QWEN_FILE_NAME);
                                parentFile = copy.getParentFile();
                                if (parentFile != null) {
                                    Boxing.boxBoolean(parentFile.mkdirs());
                                }
                                FilesKt.copyTo$default(qwenFile, copy, false, 0, 4, null);
                                entries.add(TuplesKt.to(copy, "models/Qwen3.5-2B-Q4_K_M.gguf"));
                            }
                            File settingsSnapshot = new File(work, "app_settings.json");
                            String string = new JSONObject().put("version", 1).put("contextTokens", settings.getContextTokens()).put("selectedModelId", settings.getSelectedModelId()).put("keepScreenOnDuringInference", settings.getKeepScreenOnDuringInference()).put("diagnosticsEnabled", settings.getDiagnosticsEnabled()).toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            FilesKt.writeText(settingsSnapshot, string, Charsets.UTF_8);
                            entries.add(TuplesKt.to(settingsSnapshot, "settings/app_settings.json"));
                            BackupArchive.INSTANCE.create(file, entries);
                            FilesKt.deleteRecursively(work);
                            $this$withLock_u24default$iv.unlock(owner$iv);
                            return file;
                        } catch (Throwable th) {
                            FilesKt.deleteRecursively(work);
                            throw th;
                        }
                    case 1:
                        $i$f$withLock = this.I$0;
                        file = (File) this.L$2;
                        databaseBackupCoordinator = (DatabaseBackupCoordinator) this.L$1;
                        owner$iv = null;
                        $this$withLock_u24default$iv = (Mutex) this.L$0;
                        ResultKt.throwOnFailure($result);
                        Context context3 = databaseBackupCoordinator.appContext;
                        Intrinsics.checkNotNullExpressionValue(context3, "access$getAppContext$p(...)");
                        Flow<AppSettings> settings3 = new SettingsStore(context3).getSettings();
                        this.L$0 = $this$withLock_u24default$iv;
                        this.L$1 = databaseBackupCoordinator;
                        this.L$2 = file;
                        this.I$0 = $i$f$withLock;
                        this.I$1 = 0;
                        this.label = 2;
                        objFirst = FlowKt.first(settings3, this);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        settings = (AppSettings) objFirst;
                        it = file.getParentFile();
                        z = false;
                        if (it != null) {
                            if (it.exists()) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            if (!z2) {
                                z = true;
                            }
                        }
                        if (z) {
                            throw new IllegalArgumentException("Could not create backup directory".toString());
                        }
                        if (Intrinsics.areEqual(file.getCanonicalFile(), databaseBackupCoordinator.getDatabaseFile().getCanonicalFile())) {
                            throw new IllegalArgumentException("Backup destination cannot be the live database".toString());
                        }
                        work = new File(databaseBackupCoordinator.appContext.getCacheDir(), "aqx-backup-" + UUID.randomUUID());
                        if (!work.mkdirs()) {
                            throw new IllegalStateException("Could not create temporary backup directory".toString());
                        }
                        entries = new ArrayList();
                        DatabaseFactory databaseFactory2 = DatabaseFactory.INSTANCE;
                        Context context4 = databaseBackupCoordinator.appContext;
                        Intrinsics.checkNotNullExpressionValue(context4, "access$getAppContext$p(...)");
                        databaseFactory2.get(context4).getOpenHelper().getWritableDatabase();
                        File roomSnapshot2 = new File(work, "ai_quant_x_local.db");
                        databaseBackupCoordinator.snapshotSqlite(databaseBackupCoordinator.getDatabaseFile(), roomSnapshot2);
                        databaseBackupCoordinator.verifyRoomDatabase(roomSnapshot2);
                        entries.add(TuplesKt.to(roomSnapshot2, "database/ai_quant_x_local.db"));
                        if (databaseBackupCoordinator.getEngineDatabaseFile().isFile()) {
                            File engineSnapshot2 = new File(work, "ai_quant_x_engine.db");
                            databaseBackupCoordinator.snapshotSqlite(databaseBackupCoordinator.getEngineDatabaseFile(), engineSnapshot2);
                            databaseBackupCoordinator.verifyEngineDatabase(engineSnapshot2);
                            entries.add(TuplesKt.to(engineSnapshot2, "engine/ai_quant_x.db"));
                        }
                        qwenFile = new File(databaseBackupCoordinator.getModelsDirectory(), ModelCatalog.QWEN_FILE_NAME);
                        if (qwenFile.isFile()) {
                            if (!ModelFileVerifier.INSTANCE.matches(qwenFile, ModelCatalog.QWEN_SHA256)) {
                                throw new IllegalArgumentException("The installed Qwen model does not match the pinned SHA-256 digest".toString());
                            }
                            File modelStage2 = new File(work, "models");
                            File copy2 = new File(modelStage2, ModelCatalog.QWEN_FILE_NAME);
                            parentFile = copy2.getParentFile();
                            if (parentFile != null) {
                                Boxing.boxBoolean(parentFile.mkdirs());
                            }
                            FilesKt.copyTo$default(qwenFile, copy2, false, 0, 4, null);
                            entries.add(TuplesKt.to(copy2, "models/Qwen3.5-2B-Q4_K_M.gguf"));
                        }
                        File settingsSnapshot2 = new File(work, "app_settings.json");
                        String string2 = new JSONObject().put("version", 1).put("contextTokens", settings.getContextTokens()).put("selectedModelId", settings.getSelectedModelId()).put("keepScreenOnDuringInference", settings.getKeepScreenOnDuringInference()).put("diagnosticsEnabled", settings.getDiagnosticsEnabled()).toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        FilesKt.writeText(settingsSnapshot2, string2, Charsets.UTF_8);
                        entries.add(TuplesKt.to(settingsSnapshot2, "settings/app_settings.json"));
                        BackupArchive.INSTANCE.create(file, entries);
                        FilesKt.deleteRecursively(work);
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return file;
                    case 2:
                        int i = this.I$1;
                        int i2 = this.I$0;
                        file = (File) this.L$2;
                        databaseBackupCoordinator = (DatabaseBackupCoordinator) this.L$1;
                        owner$iv = null;
                        $this$withLock_u24default$iv = (Mutex) this.L$0;
                        ResultKt.throwOnFailure($result);
                        objFirst = $result;
                        settings = (AppSettings) objFirst;
                        it = file.getParentFile();
                        z = false;
                        if (it != null) {
                            if (it.exists()) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            if (!z2) {
                                z = true;
                            }
                        }
                        if (z) {
                            throw new IllegalArgumentException("Could not create backup directory".toString());
                        }
                        if (Intrinsics.areEqual(file.getCanonicalFile(), databaseBackupCoordinator.getDatabaseFile().getCanonicalFile())) {
                            throw new IllegalArgumentException("Backup destination cannot be the live database".toString());
                        }
                        work = new File(databaseBackupCoordinator.appContext.getCacheDir(), "aqx-backup-" + UUID.randomUUID());
                        if (!work.mkdirs()) {
                            throw new IllegalStateException("Could not create temporary backup directory".toString());
                        }
                        entries = new ArrayList();
                        DatabaseFactory databaseFactory3 = DatabaseFactory.INSTANCE;
                        Context context5 = databaseBackupCoordinator.appContext;
                        Intrinsics.checkNotNullExpressionValue(context5, "access$getAppContext$p(...)");
                        databaseFactory3.get(context5).getOpenHelper().getWritableDatabase();
                        File roomSnapshot3 = new File(work, "ai_quant_x_local.db");
                        databaseBackupCoordinator.snapshotSqlite(databaseBackupCoordinator.getDatabaseFile(), roomSnapshot3);
                        databaseBackupCoordinator.verifyRoomDatabase(roomSnapshot3);
                        entries.add(TuplesKt.to(roomSnapshot3, "database/ai_quant_x_local.db"));
                        if (databaseBackupCoordinator.getEngineDatabaseFile().isFile()) {
                            File engineSnapshot3 = new File(work, "ai_quant_x_engine.db");
                            databaseBackupCoordinator.snapshotSqlite(databaseBackupCoordinator.getEngineDatabaseFile(), engineSnapshot3);
                            databaseBackupCoordinator.verifyEngineDatabase(engineSnapshot3);
                            entries.add(TuplesKt.to(engineSnapshot3, "engine/ai_quant_x.db"));
                        }
                        qwenFile = new File(databaseBackupCoordinator.getModelsDirectory(), ModelCatalog.QWEN_FILE_NAME);
                        if (qwenFile.isFile()) {
                            if (!ModelFileVerifier.INSTANCE.matches(qwenFile, ModelCatalog.QWEN_SHA256)) {
                                throw new IllegalArgumentException("The installed Qwen model does not match the pinned SHA-256 digest".toString());
                            }
                            File modelStage3 = new File(work, "models");
                            File copy3 = new File(modelStage3, ModelCatalog.QWEN_FILE_NAME);
                            parentFile = copy3.getParentFile();
                            if (parentFile != null) {
                                Boxing.boxBoolean(parentFile.mkdirs());
                            }
                            FilesKt.copyTo$default(qwenFile, copy3, false, 0, 4, null);
                            entries.add(TuplesKt.to(copy3, "models/Qwen3.5-2B-Q4_K_M.gguf"));
                        }
                        File settingsSnapshot3 = new File(work, "app_settings.json");
                        String string3 = new JSONObject().put("version", 1).put("contextTokens", settings.getContextTokens()).put("selectedModelId", settings.getSelectedModelId()).put("keepScreenOnDuringInference", settings.getKeepScreenOnDuringInference()).put("diagnosticsEnabled", settings.getDiagnosticsEnabled()).toString();
                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                        FilesKt.writeText(settingsSnapshot3, string3, Charsets.UTF_8);
                        entries.add(TuplesKt.to(settingsSnapshot3, "settings/app_settings.json"));
                        BackupArchive.INSTANCE.create(file, entries);
                        FilesKt.deleteRecursively(work);
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return file;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th2) {
                $this$withLock_u24default$iv.unlock(owner$iv);
                throw th2;
            }
        }
    }

    public final Object createBackup(File destination, Continuation<? super File> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(destination, null), continuation);
    }

    /* JADX INFO: renamed from: com.aiquantx.backup.DatabaseBackupCoordinator$restoreBackup$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DatabaseBackupCoordinator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.backup.DatabaseBackupCoordinator$restoreBackup$2", f = "DatabaseBackupCoordinator.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {404, 131}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "stage", "extracted", "roomPath", "engineSnapshot", "settingsPath", "settingsSnapshot", "restoredSettings", "modelFiles", "it", "enginePath", "roomSnapshot", "$i$f$withLock", "$i$a$-withLock$default-DatabaseBackupCoordinator$restoreBackup$2$1", "$i$a$-let-DatabaseBackupCoordinator$restoreBackup$2$1$6"}, s = {"L$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2"})
    static final class C04232 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $archive;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04232(File file, Continuation<? super C04232> continuation) {
            super(2, continuation);
            this.$archive = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DatabaseBackupCoordinator.this.new C04232(this.$archive, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04232) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x02b7 A[Catch: all -> 0x0359, TRY_LEAVE, TryCatch #3 {all -> 0x0359, blocks: (B:19:0x00c3, B:20:0x00df, B:22:0x00e5, B:31:0x0113, B:33:0x0117, B:34:0x0127, B:36:0x012d, B:46:0x0161, B:48:0x0166, B:49:0x016b, B:50:0x017a, B:52:0x0180, B:62:0x01b7, B:64:0x01bd, B:66:0x01c6, B:67:0x01de, B:69:0x01e6, B:71:0x0213, B:74:0x022c, B:76:0x0244, B:96:0x02a7, B:98:0x02ac, B:99:0x02b2, B:101:0x02b7, B:113:0x0341, B:114:0x034c, B:79:0x0251, B:80:0x0255, B:82:0x025b, B:84:0x026d, B:86:0x0283, B:115:0x034d, B:116:0x0358), top: B:134:0x00c3 }] */
        /* JADX WARN: Code duplicated, block: B:103:0x0317 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:104:0x0318  */
        /* JADX WARN: Code duplicated, block: B:108:0x0334  */
        /* JADX WARN: Code duplicated, block: B:112:0x0340  */
        /* JADX WARN: Code duplicated, block: B:115:0x034d A[Catch: all -> 0x0359, TryCatch #3 {all -> 0x0359, blocks: (B:19:0x00c3, B:20:0x00df, B:22:0x00e5, B:31:0x0113, B:33:0x0117, B:34:0x0127, B:36:0x012d, B:46:0x0161, B:48:0x0166, B:49:0x016b, B:50:0x017a, B:52:0x0180, B:62:0x01b7, B:64:0x01bd, B:66:0x01c6, B:67:0x01de, B:69:0x01e6, B:71:0x0213, B:74:0x022c, B:76:0x0244, B:96:0x02a7, B:98:0x02ac, B:99:0x02b2, B:101:0x02b7, B:113:0x0341, B:114:0x034c, B:79:0x0251, B:80:0x0255, B:82:0x025b, B:84:0x026d, B:86:0x0283, B:115:0x034d, B:116:0x0358), top: B:134:0x00c3 }] */
        /* JADX WARN: Code duplicated, block: B:123:0x0367  */
        /* JADX WARN: Code duplicated, block: B:134:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:135:0x010e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:136:0x010c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:137:0x0105 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:138:0x0103 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:142:0x015a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:143:0x0157 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:144:0x014f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:145:0x014d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:149:0x01af A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:150:0x01ac A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:151:0x01a2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:152:0x01a0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:156:0x022c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:159:0x02a0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:160:0x0298 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:22:0x00e5 A[Catch: all -> 0x0359, TryCatch #3 {all -> 0x0359, blocks: (B:19:0x00c3, B:20:0x00df, B:22:0x00e5, B:31:0x0113, B:33:0x0117, B:34:0x0127, B:36:0x012d, B:46:0x0161, B:48:0x0166, B:49:0x016b, B:50:0x017a, B:52:0x0180, B:62:0x01b7, B:64:0x01bd, B:66:0x01c6, B:67:0x01de, B:69:0x01e6, B:71:0x0213, B:74:0x022c, B:76:0x0244, B:96:0x02a7, B:98:0x02ac, B:99:0x02b2, B:101:0x02b7, B:113:0x0341, B:114:0x034c, B:79:0x0251, B:80:0x0255, B:82:0x025b, B:84:0x026d, B:86:0x0283, B:115:0x034d, B:116:0x0358), top: B:134:0x00c3 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x0107  */
        /* JADX WARN: Code duplicated, block: B:29:0x0110  */
        /* JADX WARN: Code duplicated, block: B:33:0x0117 A[Catch: all -> 0x0359, TryCatch #3 {all -> 0x0359, blocks: (B:19:0x00c3, B:20:0x00df, B:22:0x00e5, B:31:0x0113, B:33:0x0117, B:34:0x0127, B:36:0x012d, B:46:0x0161, B:48:0x0166, B:49:0x016b, B:50:0x017a, B:52:0x0180, B:62:0x01b7, B:64:0x01bd, B:66:0x01c6, B:67:0x01de, B:69:0x01e6, B:71:0x0213, B:74:0x022c, B:76:0x0244, B:96:0x02a7, B:98:0x02ac, B:99:0x02b2, B:101:0x02b7, B:113:0x0341, B:114:0x034c, B:79:0x0251, B:80:0x0255, B:82:0x025b, B:84:0x026d, B:86:0x0283, B:115:0x034d, B:116:0x0358), top: B:134:0x00c3 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x012d A[Catch: all -> 0x0359, TryCatch #3 {all -> 0x0359, blocks: (B:19:0x00c3, B:20:0x00df, B:22:0x00e5, B:31:0x0113, B:33:0x0117, B:34:0x0127, B:36:0x012d, B:46:0x0161, B:48:0x0166, B:49:0x016b, B:50:0x017a, B:52:0x0180, B:62:0x01b7, B:64:0x01bd, B:66:0x01c6, B:67:0x01de, B:69:0x01e6, B:71:0x0213, B:74:0x022c, B:76:0x0244, B:96:0x02a7, B:98:0x02ac, B:99:0x02b2, B:101:0x02b7, B:113:0x0341, B:114:0x034c, B:79:0x0251, B:80:0x0255, B:82:0x025b, B:84:0x026d, B:86:0x0283, B:115:0x034d, B:116:0x0358), top: B:134:0x00c3 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x0151  */
        /* JADX WARN: Code duplicated, block: B:44:0x015e  */
        /* JADX WARN: Code duplicated, block: B:48:0x0166 A[Catch: all -> 0x0359, TryCatch #3 {all -> 0x0359, blocks: (B:19:0x00c3, B:20:0x00df, B:22:0x00e5, B:31:0x0113, B:33:0x0117, B:34:0x0127, B:36:0x012d, B:46:0x0161, B:48:0x0166, B:49:0x016b, B:50:0x017a, B:52:0x0180, B:62:0x01b7, B:64:0x01bd, B:66:0x01c6, B:67:0x01de, B:69:0x01e6, B:71:0x0213, B:74:0x022c, B:76:0x0244, B:96:0x02a7, B:98:0x02ac, B:99:0x02b2, B:101:0x02b7, B:113:0x0341, B:114:0x034c, B:79:0x0251, B:80:0x0255, B:82:0x025b, B:84:0x026d, B:86:0x0283, B:115:0x034d, B:116:0x0358), top: B:134:0x00c3 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x0180 A[Catch: all -> 0x0359, TryCatch #3 {all -> 0x0359, blocks: (B:19:0x00c3, B:20:0x00df, B:22:0x00e5, B:31:0x0113, B:33:0x0117, B:34:0x0127, B:36:0x012d, B:46:0x0161, B:48:0x0166, B:49:0x016b, B:50:0x017a, B:52:0x0180, B:62:0x01b7, B:64:0x01bd, B:66:0x01c6, B:67:0x01de, B:69:0x01e6, B:71:0x0213, B:74:0x022c, B:76:0x0244, B:96:0x02a7, B:98:0x02ac, B:99:0x02b2, B:101:0x02b7, B:113:0x0341, B:114:0x034c, B:79:0x0251, B:80:0x0255, B:82:0x025b, B:84:0x026d, B:86:0x0283, B:115:0x034d, B:116:0x0358), top: B:134:0x00c3 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x01a5  */
        /* JADX WARN: Code duplicated, block: B:60:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:64:0x01bd A[Catch: all -> 0x0359, TryCatch #3 {all -> 0x0359, blocks: (B:19:0x00c3, B:20:0x00df, B:22:0x00e5, B:31:0x0113, B:33:0x0117, B:34:0x0127, B:36:0x012d, B:46:0x0161, B:48:0x0166, B:49:0x016b, B:50:0x017a, B:52:0x0180, B:62:0x01b7, B:64:0x01bd, B:66:0x01c6, B:67:0x01de, B:69:0x01e6, B:71:0x0213, B:74:0x022c, B:76:0x0244, B:96:0x02a7, B:98:0x02ac, B:99:0x02b2, B:101:0x02b7, B:113:0x0341, B:114:0x034c, B:79:0x0251, B:80:0x0255, B:82:0x025b, B:84:0x026d, B:86:0x0283, B:115:0x034d, B:116:0x0358), top: B:134:0x00c3 }] */
        /* JADX WARN: Code duplicated, block: B:65:0x01c4  */
        /* JADX WARN: Code duplicated, block: B:69:0x01e6 A[Catch: all -> 0x0359, TryCatch #3 {all -> 0x0359, blocks: (B:19:0x00c3, B:20:0x00df, B:22:0x00e5, B:31:0x0113, B:33:0x0117, B:34:0x0127, B:36:0x012d, B:46:0x0161, B:48:0x0166, B:49:0x016b, B:50:0x017a, B:52:0x0180, B:62:0x01b7, B:64:0x01bd, B:66:0x01c6, B:67:0x01de, B:69:0x01e6, B:71:0x0213, B:74:0x022c, B:76:0x0244, B:96:0x02a7, B:98:0x02ac, B:99:0x02b2, B:101:0x02b7, B:113:0x0341, B:114:0x034c, B:79:0x0251, B:80:0x0255, B:82:0x025b, B:84:0x026d, B:86:0x0283, B:115:0x034d, B:116:0x0358), top: B:134:0x00c3 }] */
        /* JADX WARN: Code duplicated, block: B:71:0x0213 A[Catch: all -> 0x0359, TryCatch #3 {all -> 0x0359, blocks: (B:19:0x00c3, B:20:0x00df, B:22:0x00e5, B:31:0x0113, B:33:0x0117, B:34:0x0127, B:36:0x012d, B:46:0x0161, B:48:0x0166, B:49:0x016b, B:50:0x017a, B:52:0x0180, B:62:0x01b7, B:64:0x01bd, B:66:0x01c6, B:67:0x01de, B:69:0x01e6, B:71:0x0213, B:74:0x022c, B:76:0x0244, B:96:0x02a7, B:98:0x02ac, B:99:0x02b2, B:101:0x02b7, B:113:0x0341, B:114:0x034c, B:79:0x0251, B:80:0x0255, B:82:0x025b, B:84:0x026d, B:86:0x0283, B:115:0x034d, B:116:0x0358), top: B:134:0x00c3 }] */
        /* JADX WARN: Code duplicated, block: B:72:0x021d  */
        /* JADX WARN: Code duplicated, block: B:79:0x0251 A[Catch: all -> 0x0359, TryCatch #3 {all -> 0x0359, blocks: (B:19:0x00c3, B:20:0x00df, B:22:0x00e5, B:31:0x0113, B:33:0x0117, B:34:0x0127, B:36:0x012d, B:46:0x0161, B:48:0x0166, B:49:0x016b, B:50:0x017a, B:52:0x0180, B:62:0x01b7, B:64:0x01bd, B:66:0x01c6, B:67:0x01de, B:69:0x01e6, B:71:0x0213, B:74:0x022c, B:76:0x0244, B:96:0x02a7, B:98:0x02ac, B:99:0x02b2, B:101:0x02b7, B:113:0x0341, B:114:0x034c, B:79:0x0251, B:80:0x0255, B:82:0x025b, B:84:0x026d, B:86:0x0283, B:115:0x034d, B:116:0x0358), top: B:134:0x00c3 }] */
        /* JADX WARN: Code duplicated, block: B:82:0x025b A[Catch: all -> 0x0359, TryCatch #3 {all -> 0x0359, blocks: (B:19:0x00c3, B:20:0x00df, B:22:0x00e5, B:31:0x0113, B:33:0x0117, B:34:0x0127, B:36:0x012d, B:46:0x0161, B:48:0x0166, B:49:0x016b, B:50:0x017a, B:52:0x0180, B:62:0x01b7, B:64:0x01bd, B:66:0x01c6, B:67:0x01de, B:69:0x01e6, B:71:0x0213, B:74:0x022c, B:76:0x0244, B:96:0x02a7, B:98:0x02ac, B:99:0x02b2, B:101:0x02b7, B:113:0x0341, B:114:0x034c, B:79:0x0251, B:80:0x0255, B:82:0x025b, B:84:0x026d, B:86:0x0283, B:115:0x034d, B:116:0x0358), top: B:134:0x00c3 }] */
        /* JADX WARN: Code duplicated, block: B:84:0x026d A[Catch: all -> 0x0359, TryCatch #3 {all -> 0x0359, blocks: (B:19:0x00c3, B:20:0x00df, B:22:0x00e5, B:31:0x0113, B:33:0x0117, B:34:0x0127, B:36:0x012d, B:46:0x0161, B:48:0x0166, B:49:0x016b, B:50:0x017a, B:52:0x0180, B:62:0x01b7, B:64:0x01bd, B:66:0x01c6, B:67:0x01de, B:69:0x01e6, B:71:0x0213, B:74:0x022c, B:76:0x0244, B:96:0x02a7, B:98:0x02ac, B:99:0x02b2, B:101:0x02b7, B:113:0x0341, B:114:0x034c, B:79:0x0251, B:80:0x0255, B:82:0x025b, B:84:0x026d, B:86:0x0283, B:115:0x034d, B:116:0x0358), top: B:134:0x00c3 }] */
        /* JADX WARN: Code duplicated, block: B:86:0x0283 A[Catch: all -> 0x0359, TryCatch #3 {all -> 0x0359, blocks: (B:19:0x00c3, B:20:0x00df, B:22:0x00e5, B:31:0x0113, B:33:0x0117, B:34:0x0127, B:36:0x012d, B:46:0x0161, B:48:0x0166, B:49:0x016b, B:50:0x017a, B:52:0x0180, B:62:0x01b7, B:64:0x01bd, B:66:0x01c6, B:67:0x01de, B:69:0x01e6, B:71:0x0213, B:74:0x022c, B:76:0x0244, B:96:0x02a7, B:98:0x02ac, B:99:0x02b2, B:101:0x02b7, B:113:0x0341, B:114:0x034c, B:79:0x0251, B:80:0x0255, B:82:0x025b, B:84:0x026d, B:86:0x0283, B:115:0x034d, B:116:0x0358), top: B:134:0x00c3 }] */
        /* JADX WARN: Code duplicated, block: B:89:0x028f  */
        /* JADX WARN: Code duplicated, block: B:93:0x029a A[LOOP:4: B:80:0x0255->B:93:0x029a, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:96:0x02a7 A[Catch: all -> 0x0359, TryCatch #3 {all -> 0x0359, blocks: (B:19:0x00c3, B:20:0x00df, B:22:0x00e5, B:31:0x0113, B:33:0x0117, B:34:0x0127, B:36:0x012d, B:46:0x0161, B:48:0x0166, B:49:0x016b, B:50:0x017a, B:52:0x0180, B:62:0x01b7, B:64:0x01bd, B:66:0x01c6, B:67:0x01de, B:69:0x01e6, B:71:0x0213, B:74:0x022c, B:76:0x0244, B:96:0x02a7, B:98:0x02ac, B:99:0x02b2, B:101:0x02b7, B:113:0x0341, B:114:0x034c, B:79:0x0251, B:80:0x0255, B:82:0x025b, B:84:0x026d, B:86:0x0283, B:115:0x034d, B:116:0x0358), top: B:134:0x00c3 }] */
        /* JADX WARN: Code duplicated, block: B:98:0x02ac A[Catch: all -> 0x0359, TryCatch #3 {all -> 0x0359, blocks: (B:19:0x00c3, B:20:0x00df, B:22:0x00e5, B:31:0x0113, B:33:0x0117, B:34:0x0127, B:36:0x012d, B:46:0x0161, B:48:0x0166, B:49:0x016b, B:50:0x017a, B:52:0x0180, B:62:0x01b7, B:64:0x01bd, B:66:0x01c6, B:67:0x01de, B:69:0x01e6, B:71:0x0213, B:74:0x022c, B:76:0x0244, B:96:0x02a7, B:98:0x02ac, B:99:0x02b2, B:101:0x02b7, B:113:0x0341, B:114:0x034c, B:79:0x0251, B:80:0x0255, B:82:0x025b, B:84:0x026d, B:86:0x0283, B:115:0x034d, B:116:0x0358), top: B:134:0x00c3 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            DatabaseBackupCoordinator databaseBackupCoordinator;
            File file;
            Mutex $this$withLock_u24default$iv;
            int $i$f$withLock;
            Object owner$iv;
            File stage;
            int $i$f$withLock2;
            Mutex $this$withLock_u24default$iv2;
            Iterable $this$singleOrNull$iv;
            Object single$iv;
            boolean found$iv;
            Iterator it;
            File roomSnapshot;
            String enginePath;
            Iterable $this$singleOrNull$iv2;
            Object single$iv2;
            boolean found$iv2;
            Iterator it2;
            File engineSnapshot;
            String settingsPath;
            Object single$iv3;
            boolean found$iv3;
            Iterator it3;
            File settingsSnapshot;
            AppSettings settingsSnapshot2;
            AppSettings restoredSettings;
            Iterable $this$filter$iv;
            Collection destination$iv$iv;
            Iterator it4;
            Iterable $this$filter$iv2;
            AppSettings restoredSettings2;
            File settingsSnapshot3;
            String settingsPath2;
            File engineSnapshot2;
            List modelFiles;
            List $this$all$iv;
            Iterator it5;
            List modelFiles2;
            boolean z;
            File it6;
            Iterable $this$all$iv2;
            boolean z2;
            Unit unit;
            SettingsStore settingsStore;
            int $i$f$withLock3;
            Object element$iv$iv;
            Object element$iv;
            Object element$iv2;
            Object element$iv3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Mutex $this$withLock_u24default$iv3 = DatabaseBackupCoordinator.this.operationLock;
                    databaseBackupCoordinator = DatabaseBackupCoordinator.this;
                    file = this.$archive;
                    this.L$0 = $this$withLock_u24default$iv3;
                    this.L$1 = databaseBackupCoordinator;
                    this.L$2 = file;
                    this.I$0 = 0;
                    this.label = 1;
                    if ($this$withLock_u24default$iv3.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                    $i$f$withLock = 0;
                    owner$iv = null;
                    try {
                        stage = new File(databaseBackupCoordinator.appContext.getCacheDir(), "aqx-restore-" + UUID.randomUUID());
                        if (stage.mkdirs()) {
                            throw new IllegalStateException("Could not create restore staging directory".toString());
                        }
                        try {
                            $this$singleOrNull$iv = BackupArchive.INSTANCE.extractTo(file, stage, 17179869184L);
                            single$iv = null;
                            found$iv = false;
                            it = $this$singleOrNull$iv.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    element$iv3 = it.next();
                                    if (!Intrinsics.areEqual(FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo((File) element$iv3, stage)), "database/ai_quant_x_local.db")) {
                                        if (found$iv) {
                                            single$iv = null;
                                        } else {
                                            single$iv = element$iv3;
                                            found$iv = true;
                                        }
                                    }
                                } else if (!found$iv) {
                                    single$iv = null;
                                }
                            }
                            roomSnapshot = (File) single$iv;
                            if (roomSnapshot != null) {
                                throw new IllegalStateException("Backup is missing the Android application database".toString());
                            }
                            databaseBackupCoordinator.verifyRoomDatabase(roomSnapshot);
                            enginePath = "engine/ai_quant_x.db";
                            $this$singleOrNull$iv2 = $this$singleOrNull$iv;
                            single$iv2 = null;
                            found$iv2 = false;
                            it2 = $this$singleOrNull$iv2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    element$iv2 = it2.next();
                                    $this$singleOrNull$iv2 = $this$singleOrNull$iv2;
                                    if (!Intrinsics.areEqual(FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo((File) element$iv2, stage)), "engine/ai_quant_x.db")) {
                                        if (found$iv2) {
                                            single$iv2 = null;
                                        } else {
                                            single$iv2 = element$iv2;
                                            found$iv2 = true;
                                        }
                                    }
                                } else if (!found$iv2) {
                                    single$iv2 = null;
                                }
                            }
                            engineSnapshot = (File) single$iv2;
                            if (engineSnapshot != null) {
                                databaseBackupCoordinator.verifyEngineDatabase(engineSnapshot);
                            }
                            settingsPath = "settings/app_settings.json";
                            single$iv3 = null;
                            found$iv3 = false;
                            it3 = $this$singleOrNull$iv.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    element$iv = it3.next();
                                    enginePath = enginePath;
                                    if (!Intrinsics.areEqual(FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo((File) element$iv, stage)), settingsPath)) {
                                        if (found$iv3) {
                                            single$iv3 = null;
                                        } else {
                                            single$iv3 = element$iv;
                                            found$iv3 = true;
                                        }
                                    }
                                } else {
                                    enginePath = enginePath;
                                    if (!found$iv3) {
                                        single$iv3 = null;
                                    }
                                }
                            }
                            settingsSnapshot = (File) single$iv3;
                            if (settingsSnapshot != null) {
                                settingsSnapshot2 = databaseBackupCoordinator.readSettingsSnapshot(settingsSnapshot);
                            } else {
                                settingsSnapshot2 = null;
                            }
                            restoredSettings = settingsSnapshot2;
                            $this$filter$iv = $this$singleOrNull$iv;
                            Collection destination$iv$iv2 = new ArrayList();
                            destination$iv$iv = destination$iv$iv2;
                            it4 = $this$filter$iv.iterator();
                            while (true) {
                                $this$filter$iv2 = $this$filter$iv;
                                if (it4.hasNext()) {
                                    restoredSettings2 = restoredSettings;
                                    settingsSnapshot3 = settingsSnapshot;
                                    settingsPath2 = settingsPath;
                                    engineSnapshot2 = engineSnapshot;
                                    modelFiles = (List) destination$iv$iv;
                                    $this$all$iv = modelFiles;
                                    if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
                                        it5 = $this$all$iv.iterator();
                                        while (true) {
                                            if (it5.hasNext()) {
                                                it6 = (File) it5.next();
                                                if (it6.isFile()) {
                                                    modelFiles2 = modelFiles;
                                                    $this$all$iv2 = $this$all$iv;
                                                    if (!Intrinsics.areEqual(FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo(it6, stage)), "models/Qwen3.5-2B-Q4_K_M.gguf") && ModelFileVerifier.INSTANCE.matches(it6, ModelCatalog.QWEN_SHA256)) {
                                                        z2 = true;
                                                    }
                                                    if (z2) {
                                                        $this$all$iv = $this$all$iv2;
                                                        modelFiles = modelFiles2;
                                                    } else {
                                                        z = false;
                                                    }
                                                } else {
                                                    modelFiles2 = modelFiles;
                                                    $this$all$iv2 = $this$all$iv;
                                                }
                                                z2 = false;
                                                if (z2) {
                                                    z = false;
                                                } else {
                                                    $this$all$iv = $this$all$iv2;
                                                    modelFiles = modelFiles2;
                                                }
                                            } else {
                                                modelFiles2 = modelFiles;
                                                z = true;
                                            }
                                        }
                                    } else {
                                        modelFiles2 = modelFiles;
                                        z = true;
                                    }
                                    if (z) {
                                        throw new IllegalArgumentException("Backup contains a model other than the pinned Qwen3.5-2B GGUF".toString());
                                    }
                                    databaseBackupCoordinator.installRoomDatabase(roomSnapshot);
                                    if (engineSnapshot2 != null) {
                                        databaseBackupCoordinator.installEngineDatabase(engineSnapshot2);
                                    }
                                    databaseBackupCoordinator.installModels(stage);
                                    if (restoredSettings2 != null) {
                                        Context context = databaseBackupCoordinator.appContext;
                                        Intrinsics.checkNotNullExpressionValue(context, "access$getAppContext$p(...)");
                                        settingsStore = new SettingsStore(context);
                                        this.L$0 = $this$withLock_u24default$iv;
                                        this.L$1 = stage;
                                        this.L$2 = SpillingKt.nullOutSpilledVariable($this$singleOrNull$iv);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable("database/ai_quant_x_local.db");
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(engineSnapshot2);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(settingsPath2);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(settingsSnapshot3);
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(restoredSettings2);
                                        this.L$8 = SpillingKt.nullOutSpilledVariable(modelFiles2);
                                        this.L$9 = SpillingKt.nullOutSpilledVariable(restoredSettings2);
                                        this.L$10 = SpillingKt.nullOutSpilledVariable(enginePath);
                                        this.L$11 = SpillingKt.nullOutSpilledVariable(roomSnapshot);
                                        this.I$0 = $i$f$withLock;
                                        this.I$1 = 0;
                                        this.I$2 = 0;
                                        this.label = 2;
                                        if (settingsStore.restore(restoredSettings2, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        $i$f$withLock2 = $i$f$withLock;
                                        $i$f$withLock3 = 0;
                                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                        unit = Unit.INSTANCE;
                                    } else {
                                        unit = null;
                                    }
                                    FilesKt.deleteRecursively(stage);
                                    $this$withLock_u24default$iv.unlock(owner$iv);
                                    return unit;
                                }
                                element$iv$iv = it4.next();
                                AppSettings restoredSettings3 = restoredSettings;
                                File settingsSnapshot4 = settingsSnapshot;
                                String settingsPath3 = settingsPath;
                                File engineSnapshot3 = engineSnapshot;
                                if (StringsKt.startsWith$default(FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo((File) element$iv$iv, stage)), "models/", false, 2, (Object) null)) {
                                    Collection destination$iv$iv3 = destination$iv$iv;
                                    destination$iv$iv3.add(element$iv$iv);
                                    destination$iv$iv = destination$iv$iv3;
                                }
                                settingsPath = settingsPath3;
                                $this$filter$iv = $this$filter$iv2;
                                restoredSettings = restoredSettings3;
                                engineSnapshot = engineSnapshot3;
                                settingsSnapshot = settingsSnapshot4;
                            }
                        } catch (Throwable th) {
                            th = th;
                            $i$f$withLock2 = $i$f$withLock;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                            try {
                                FilesKt.deleteRecursively(stage);
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                $this$withLock_u24default$iv.unlock(owner$iv);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        throw th;
                    }
                    break;
                case 1:
                    $i$f$withLock = this.I$0;
                    file = (File) this.L$2;
                    databaseBackupCoordinator = (DatabaseBackupCoordinator) this.L$1;
                    $this$withLock_u24default$iv = (Mutex) this.L$0;
                    ResultKt.throwOnFailure($result);
                    owner$iv = null;
                    stage = new File(databaseBackupCoordinator.appContext.getCacheDir(), "aqx-restore-" + UUID.randomUUID());
                    if (stage.mkdirs()) {
                        throw new IllegalStateException("Could not create restore staging directory".toString());
                    }
                    $this$singleOrNull$iv = BackupArchive.INSTANCE.extractTo(file, stage, 17179869184L);
                    single$iv = null;
                    found$iv = false;
                    it = $this$singleOrNull$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            element$iv3 = it.next();
                            if (!Intrinsics.areEqual(FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo((File) element$iv3, stage)), "database/ai_quant_x_local.db")) {
                                if (found$iv) {
                                    single$iv = null;
                                } else {
                                    single$iv = element$iv3;
                                    found$iv = true;
                                }
                            }
                        } else if (!found$iv) {
                            single$iv = null;
                        }
                    }
                    roomSnapshot = (File) single$iv;
                    if (roomSnapshot != null) {
                        throw new IllegalStateException("Backup is missing the Android application database".toString());
                    }
                    databaseBackupCoordinator.verifyRoomDatabase(roomSnapshot);
                    enginePath = "engine/ai_quant_x.db";
                    $this$singleOrNull$iv2 = $this$singleOrNull$iv;
                    single$iv2 = null;
                    found$iv2 = false;
                    it2 = $this$singleOrNull$iv2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            element$iv2 = it2.next();
                            $this$singleOrNull$iv2 = $this$singleOrNull$iv2;
                            if (!Intrinsics.areEqual(FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo((File) element$iv2, stage)), "engine/ai_quant_x.db")) {
                                if (found$iv2) {
                                    single$iv2 = null;
                                } else {
                                    single$iv2 = element$iv2;
                                    found$iv2 = true;
                                }
                            }
                        } else if (!found$iv2) {
                            single$iv2 = null;
                        }
                    }
                    engineSnapshot = (File) single$iv2;
                    if (engineSnapshot != null) {
                        databaseBackupCoordinator.verifyEngineDatabase(engineSnapshot);
                    }
                    settingsPath = "settings/app_settings.json";
                    single$iv3 = null;
                    found$iv3 = false;
                    it3 = $this$singleOrNull$iv.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            element$iv = it3.next();
                            enginePath = enginePath;
                            if (!Intrinsics.areEqual(FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo((File) element$iv, stage)), settingsPath)) {
                                if (found$iv3) {
                                    single$iv3 = null;
                                } else {
                                    single$iv3 = element$iv;
                                    found$iv3 = true;
                                }
                            }
                        } else {
                            enginePath = enginePath;
                            if (!found$iv3) {
                                single$iv3 = null;
                            }
                        }
                    }
                    settingsSnapshot = (File) single$iv3;
                    if (settingsSnapshot != null) {
                        settingsSnapshot2 = databaseBackupCoordinator.readSettingsSnapshot(settingsSnapshot);
                    } else {
                        settingsSnapshot2 = null;
                    }
                    restoredSettings = settingsSnapshot2;
                    $this$filter$iv = $this$singleOrNull$iv;
                    Collection destination$iv$iv4 = new ArrayList();
                    destination$iv$iv = destination$iv$iv4;
                    it4 = $this$filter$iv.iterator();
                    while (true) {
                        $this$filter$iv2 = $this$filter$iv;
                        if (it4.hasNext()) {
                            restoredSettings2 = restoredSettings;
                            settingsSnapshot3 = settingsSnapshot;
                            settingsPath2 = settingsPath;
                            engineSnapshot2 = engineSnapshot;
                            modelFiles = (List) destination$iv$iv;
                            $this$all$iv = modelFiles;
                            if (!($this$all$iv instanceof Collection)) {
                                it5 = $this$all$iv.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        it6 = (File) it5.next();
                                        if (it6.isFile()) {
                                            modelFiles2 = modelFiles;
                                            $this$all$iv2 = $this$all$iv;
                                            if (!Intrinsics.areEqual(FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo(it6, stage)), "models/Qwen3.5-2B-Q4_K_M.gguf")) {
                                            }
                                            if (z2) {
                                                z = false;
                                            } else {
                                                $this$all$iv = $this$all$iv2;
                                                modelFiles = modelFiles2;
                                            }
                                        } else {
                                            modelFiles2 = modelFiles;
                                            $this$all$iv2 = $this$all$iv;
                                        }
                                        z2 = false;
                                        if (z2) {
                                            z = false;
                                        } else {
                                            $this$all$iv = $this$all$iv2;
                                            modelFiles = modelFiles2;
                                        }
                                    } else {
                                        modelFiles2 = modelFiles;
                                        z = true;
                                    }
                                    break;
                                }
                            } else {
                                it5 = $this$all$iv.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        it6 = (File) it5.next();
                                        if (it6.isFile()) {
                                            modelFiles2 = modelFiles;
                                            $this$all$iv2 = $this$all$iv;
                                            if (!Intrinsics.areEqual(FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo(it6, stage)), "models/Qwen3.5-2B-Q4_K_M.gguf")) {
                                            }
                                            if (z2) {
                                                z = false;
                                            } else {
                                                $this$all$iv = $this$all$iv2;
                                                modelFiles = modelFiles2;
                                            }
                                        } else {
                                            modelFiles2 = modelFiles;
                                            $this$all$iv2 = $this$all$iv;
                                        }
                                        z2 = false;
                                        if (z2) {
                                            z = false;
                                        } else {
                                            $this$all$iv = $this$all$iv2;
                                            modelFiles = modelFiles2;
                                        }
                                    } else {
                                        modelFiles2 = modelFiles;
                                        z = true;
                                    }
                                    break;
                                }
                            }
                            if (z) {
                                throw new IllegalArgumentException("Backup contains a model other than the pinned Qwen3.5-2B GGUF".toString());
                            }
                            databaseBackupCoordinator.installRoomDatabase(roomSnapshot);
                            if (engineSnapshot2 != null) {
                                databaseBackupCoordinator.installEngineDatabase(engineSnapshot2);
                            }
                            databaseBackupCoordinator.installModels(stage);
                            if (restoredSettings2 != null) {
                                Context context2 = databaseBackupCoordinator.appContext;
                                Intrinsics.checkNotNullExpressionValue(context2, "access$getAppContext$p(...)");
                                settingsStore = new SettingsStore(context2);
                                this.L$0 = $this$withLock_u24default$iv;
                                this.L$1 = stage;
                                this.L$2 = SpillingKt.nullOutSpilledVariable($this$singleOrNull$iv);
                                this.L$3 = SpillingKt.nullOutSpilledVariable("database/ai_quant_x_local.db");
                                this.L$4 = SpillingKt.nullOutSpilledVariable(engineSnapshot2);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(settingsPath2);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(settingsSnapshot3);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(restoredSettings2);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(modelFiles2);
                                this.L$9 = SpillingKt.nullOutSpilledVariable(restoredSettings2);
                                this.L$10 = SpillingKt.nullOutSpilledVariable(enginePath);
                                this.L$11 = SpillingKt.nullOutSpilledVariable(roomSnapshot);
                                this.I$0 = $i$f$withLock;
                                this.I$1 = 0;
                                this.I$2 = 0;
                                this.label = 2;
                                if (settingsStore.restore(restoredSettings2, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $i$f$withLock2 = $i$f$withLock;
                                $i$f$withLock3 = 0;
                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            FilesKt.deleteRecursively(stage);
                            $this$withLock_u24default$iv.unlock(owner$iv);
                            return unit;
                        }
                        element$iv$iv = it4.next();
                        AppSettings restoredSettings4 = restoredSettings;
                        File settingsSnapshot5 = settingsSnapshot;
                        String settingsPath4 = settingsPath;
                        File engineSnapshot4 = engineSnapshot;
                        if (StringsKt.startsWith$default(FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo((File) element$iv$iv, stage)), "models/", false, 2, (Object) null)) {
                            Collection destination$iv$iv5 = destination$iv$iv;
                            destination$iv$iv5.add(element$iv$iv);
                            destination$iv$iv = destination$iv$iv5;
                        }
                        settingsPath = settingsPath4;
                        $this$filter$iv = $this$filter$iv2;
                        restoredSettings = restoredSettings4;
                        engineSnapshot = engineSnapshot4;
                        settingsSnapshot = settingsSnapshot5;
                    }
                    break;
                case 2:
                    int i = this.I$2;
                    $i$f$withLock3 = this.I$1;
                    $i$f$withLock2 = this.I$0;
                    stage = (File) this.L$1;
                    owner$iv = null;
                    $this$withLock_u24default$iv2 = (Mutex) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        unit = Unit.INSTANCE;
                        FilesKt.deleteRecursively(stage);
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return unit;
                    } catch (Throwable th4) {
                        th = th4;
                        FilesKt.deleteRecursively(stage);
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object restoreBackup(File archive, Continuation<? super Unit> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04232(archive, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppSettings readSettingsSnapshot(File file) throws JSONException {
        JSONObject json = new JSONObject(FilesKt.readText(file, Charsets.UTF_8));
        boolean z = false;
        if (!(json.getInt("version") == 1)) {
            throw new IllegalArgumentException("Unsupported settings backup version".toString());
        }
        String savedModelId = json.getString("selectedModelId");
        if (!SetsKt.setOf((Object[]) new String[]{"QWEN_3_5_2B", "LLAMA_3_2_3B"}).contains(savedModelId)) {
            throw new IllegalArgumentException("Unknown model in settings backup".toString());
        }
        AppSettings settings = new AppSettings(json.getInt("contextTokens"), "QWEN_3_5_2B", json.getBoolean("keepScreenOnDuringInference"), json.getBoolean("diagnosticsEnabled"));
        int contextTokens = settings.getContextTokens();
        if (512 <= contextTokens && contextTokens < 2049) {
            z = true;
        }
        if (z) {
            return settings;
        }
        throw new IllegalArgumentException("Invalid context length in settings backup".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void snapshotSqlite(File source, File destination) {
        SQLiteDatabase db = SQLiteDatabase.openDatabase(source.getAbsolutePath(), null, 0);
        try {
            Intrinsics.checkNotNull(db);
            snapshotSqlite(db, destination);
        } finally {
            db.close();
        }
    }

    private final void snapshotSqlite(SQLiteDatabase source, File destination) {
        Integer intOrNull;
        Integer intOrNull2;
        Cursor cursorRawQuery = source.rawQuery("SELECT sqlite_version()", null);
        try {
            Cursor cursor = cursorRawQuery;
            if (!cursor.moveToFirst()) {
                throw new IllegalStateException("Could not determine SQLite version".toString());
            }
            boolean z = false;
            String sqliteVersion = cursor.getString(0);
            CloseableKt.closeFinally(cursorRawQuery, null);
            Intrinsics.checkNotNull(sqliteVersion);
            List versionParts = StringsKt.split$default((CharSequence) sqliteVersion, new char[]{'.'}, false, 0, 6, (Object) null);
            String str = (String) CollectionsKt.getOrNull(versionParts, 0);
            int major = (str == null || (intOrNull2 = StringsKt.toIntOrNull(str)) == null) ? 0 : intOrNull2.intValue();
            String str2 = (String) CollectionsKt.getOrNull(versionParts, 1);
            int minor = (str2 == null || (intOrNull = StringsKt.toIntOrNull(str2)) == null) ? 0 : intOrNull.intValue();
            if (major > 3 || (major == 3 && minor >= 27)) {
                z = true;
            }
            if (!z) {
                throw new IllegalStateException(("SQLite " + sqliteVersion + " does not support VACUUM INTO; use a newer Android system").toString());
            }
            File parentFile = destination.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            String absolutePath = destination.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            String escapedPath = StringsKt.replace$default(absolutePath, "'", "''", false, 4, (Object) null);
            source.execSQL("VACUUM INTO '" + escapedPath + "'");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    public final void verifyRoomDatabase(File file) {
        verifyIntegrity(file);
        boolean z = true;
        SQLiteDatabase db = SQLiteDatabase.openDatabase(file.getAbsolutePath(), null, 1);
        try {
            Cursor cursorRawQuery = db.rawQuery("PRAGMA user_version", null);
            try {
                Cursor cursor = cursorRawQuery;
                if (cursor.moveToFirst()) {
                    int i = cursor.getInt(0);
                    if (!(1 <= i && i < 3)) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursorRawQuery, null);
                    db.close();
                    return;
                }
                throw new IllegalArgumentException("Unsupported Android database schema version".toString());
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursorRawQuery, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            db.close();
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void verifyEngineDatabase(File file) {
        verifyIntegrity(file);
        SQLiteDatabase db = SQLiteDatabase.openDatabase(file.getAbsolutePath(), null, 1);
        try {
            Collection<?> required = SetsKt.setOf((Object[]) new String[]{"state", "positions", "ledger", "decisions"});
            Set present = new LinkedHashSet();
            Cursor cursorRawQuery = db.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null);
            try {
                Cursor cursor = cursorRawQuery;
                while (cursor.moveToNext()) {
                    present.add(cursor.getString(0));
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorRawQuery, null);
                if (!present.containsAll(required)) {
                    throw new IllegalArgumentException("Python engine database is missing required trading-ledger tables".toString());
                }
                db.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursorRawQuery, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            db.close();
            throw th3;
        }
    }

    private final void verifyIntegrity(File file) {
        boolean z = true;
        if (!(file.isFile() && file.length() > 0)) {
            throw new IllegalArgumentException("Database snapshot is missing or empty".toString());
        }
        SQLiteDatabase db = SQLiteDatabase.openDatabase(file.getAbsolutePath(), null, 1);
        try {
            Cursor cursorRawQuery = db.rawQuery("PRAGMA integrity_check", null);
            try {
                Cursor cursor = cursorRawQuery;
                if (!cursor.moveToFirst() || !Intrinsics.areEqual(cursor.getString(0), "ok")) {
                    z = false;
                }
                if (z) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursorRawQuery, null);
                    db.close();
                    return;
                }
                throw new IllegalArgumentException("Database snapshot failed SQLite integrity_check".toString());
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursorRawQuery, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            db.close();
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void installRoomDatabase(File staged) {
        replaceDatabaseFile(staged, getDatabaseFile(), new C04221(this), new Function0() { // from class: com.aiquantx.backup.DatabaseBackupCoordinator$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DatabaseBackupCoordinator.installRoomDatabase$lambda$14();
            }
        }, new Function0() { // from class: com.aiquantx.backup.DatabaseBackupCoordinator$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DatabaseBackupCoordinator.installRoomDatabase$lambda$17(this.f$0);
            }
        }, new Function0() { // from class: com.aiquantx.backup.DatabaseBackupCoordinator$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DatabaseBackupCoordinator.installRoomDatabase$lambda$18();
            }
        });
    }

    /* JADX INFO: renamed from: com.aiquantx.backup.DatabaseBackupCoordinator$installRoomDatabase$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DatabaseBackupCoordinator.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    static final /* synthetic */ class C04221 extends FunctionReferenceImpl implements Function1<File, Unit> {
        C04221(Object obj) {
            super(1, obj, DatabaseBackupCoordinator.class, "verifyRoomDatabase", "verifyRoomDatabase(Ljava/io/File;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(File file) {
            invoke2(file);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(File p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((DatabaseBackupCoordinator) this.receiver).verifyRoomDatabase(p0);
        }
    }

    static final Unit installRoomDatabase$lambda$14() {
        DatabaseFactory.INSTANCE.closeForMaintenance();
        return Unit.INSTANCE;
    }

    static final Unit installRoomDatabase$lambda$17(DatabaseBackupCoordinator this$0) {
        DatabaseFactory databaseFactory = DatabaseFactory.INSTANCE;
        Context appContext = this$0.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        Cursor cursorQuery = databaseFactory.get(appContext).getOpenHelper().getWritableDatabase().query("PRAGMA integrity_check");
        try {
            Cursor cursor = cursorQuery;
            boolean z = false;
            if (cursor.moveToFirst() && Intrinsics.areEqual(cursor.getString(0), "ok")) {
                z = true;
            }
            if (z) {
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorQuery, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("Restored Android database failed SQLite integrity_check".toString());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursorQuery, th);
                throw th2;
            }
        }
    }

    static final Unit installRoomDatabase$lambda$18() {
        DatabaseFactory.INSTANCE.closeForMaintenance();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void installEngineDatabase(File staged) {
        replaceDatabaseFile$default(this, staged, getEngineDatabaseFile(), new AnonymousClass1(this), null, null, null, 56, null);
    }

    /* JADX INFO: renamed from: com.aiquantx.backup.DatabaseBackupCoordinator$installEngineDatabase$1, reason: invalid class name */
    /* JADX INFO: compiled from: DatabaseBackupCoordinator.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<File, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, DatabaseBackupCoordinator.class, "verifyEngineDatabase", "verifyEngineDatabase(Ljava/io/File;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(File file) {
            invoke2(file);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(File p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((DatabaseBackupCoordinator) this.receiver).verifyEngineDatabase(p0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void replaceDatabaseFile$default(DatabaseBackupCoordinator databaseBackupCoordinator, File file, File file2, Function1 function1, Function0 function0, Function0 function2, Function0 function3, int i, Object obj) {
        databaseBackupCoordinator.replaceDatabaseFile(file, file2, function1, (i & 8) != 0 ? new Function0() { // from class: com.aiquantx.backup.DatabaseBackupCoordinator$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, (i & 16) != 0 ? new Function0() { // from class: com.aiquantx.backup.DatabaseBackupCoordinator$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function2, (i & 32) != 0 ? new Function0() { // from class: com.aiquantx.backup.DatabaseBackupCoordinator$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function3);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    private final void replaceDatabaseFile(File staged, File live, Function1<? super File, Unit> validate, Function0<Unit> beforeInstall, Function0<Unit> afterInstall, Function0<Unit> beforeRollback) {
        boolean z;
        File it = live.getParentFile();
        if (it == null) {
            z = false;
        } else if (it.exists() || it.mkdirs()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            throw new IllegalStateException("Could not create database directory".toString());
        }
        String transactionId = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(transactionId, "toString(...)");
        File replacement = new File(live.getParentFile(), live.getName() + "." + transactionId + ".new");
        List originals = CollectionsKt.listOf((Object[]) new File[]{new File(live.getPath() + "-wal"), new File(live.getPath() + "-shm"), live});
        List $this$map$iv = originals;
        int $i$f$map = 0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterable $this$mapTo$iv$iv = $this$map$iv;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            File original = (File) item$iv$iv;
            destination$iv$iv.add(TuplesKt.to(original, new File(original.getParentFile(), original.getName() + "." + transactionId + ".rollback")));
            $this$map$iv = $this$map$iv;
            originals = originals;
            $i$f$map = $i$f$map;
            $this$mapTo$iv$iv = $this$mapTo$iv$iv;
        }
        List originals2 = originals;
        List rollbackFiles = (List) destination$iv$iv;
        try {
            FilesKt.copyTo$default(staged, replacement, false, 0, 4, null);
            validate.invoke(replacement);
            List moved = new ArrayList();
            boolean newDatabaseInstalled = false;
            try {
                beforeInstall.invoke();
                List $this$forEach$iv = rollbackFiles;
                for (Object element$iv : $this$forEach$iv) {
                    Pair pair = (Pair) element$iv;
                    File original2 = (File) pair.component1();
                    File rollback = (File) pair.component2();
                    if (original2.exists()) {
                        move(original2, rollback);
                        try {
                            moved.add(TuplesKt.to(original2, rollback));
                        } catch (Throwable th) {
                            th = th;
                            Throwable failure = th;
                            try {
                                try {
                                    beforeRollback.invoke();
                                    if (newDatabaseInstalled) {
                                        List $this$forEach$iv2 = originals2;
                                        for (Object element$iv2 : $this$forEach$iv2) {
                                            File current = (File) element$iv2;
                                            if (current.exists() && !current.delete()) {
                                                throw new IllegalStateException(("Could not remove failed replacement file " + current.getName()).toString());
                                            }
                                            $this$forEach$iv2 = $this$forEach$iv2;
                                        }
                                    }
                                    Iterable $this$forEach$iv3 = CollectionsKt.asReversedMutable(moved);
                                    int $i$f$forEach = 0;
                                    for (Object element$iv3 : $this$forEach$iv3) {
                                        Pair pair2 = (Pair) element$iv3;
                                        File original3 = (File) pair2.component1();
                                        File rollback2 = (File) pair2.component2();
                                        if (!rollback2.exists()) {
                                            $this$forEach$iv3 = $this$forEach$iv3;
                                            $i$f$forEach = $i$f$forEach;
                                        } else {
                                            if (original3.exists() && !original3.delete()) {
                                                throw new IllegalStateException(("Could not clear " + original3.getName() + " for rollback").toString());
                                            }
                                            move(rollback2, original3);
                                        }
                                        $this$forEach$iv3 = $this$forEach$iv3;
                                        $i$f$forEach = $i$f$forEach;
                                    }
                                    throw failure;
                                } catch (Throwable th2) {
                                    replacement.delete();
                                    throw th2;
                                }
                            } catch (Throwable rollbackFailure) {
                                ExceptionsKt.addSuppressed(failure, rollbackFailure);
                                throw failure;
                            }
                        }
                    }
                    $this$forEach$iv = $this$forEach$iv;
                    rollbackFiles = rollbackFiles;
                }
                List rollbackFiles2 = rollbackFiles;
                move(replacement, live);
                newDatabaseInstalled = true;
                validate.invoke(live);
                afterInstall.invoke();
                replacement.delete();
                for (Object element$iv4 : rollbackFiles2) {
                    ((File) ((Pair) element$iv4).component2()).delete();
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable failure2) {
            replacement.delete();
            throw failure2;
        }
    }

    private final boolean hasGgufMagic(File file) {
        if (!file.isFile() || file.length() < 4) {
            return false;
        }
        byte[] magic = new byte[4];
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileInputStream it = fileInputStream;
            boolean z = it.read(magic) == 4;
            CloseableKt.closeFinally(fileInputStream, null);
            return z && Arrays.equals(magic, new byte[]{71, 71, 85, 70});
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:127:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x014d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cf A[Catch: all -> 0x018e, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x018e, blocks: (B:22:0x0094, B:24:0x00a9, B:40:0x00cf), top: B:123:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0140 A[Catch: all -> 0x018c, TryCatch #5 {all -> 0x018c, blocks: (B:44:0x00dd, B:46:0x0140, B:47:0x014d, B:50:0x0166, B:51:0x0178, B:52:0x0179, B:53:0x018b), top: B:122:0x00dd }] */
    public final void installModels(File stage) {
        boolean z;
        File rollback;
        File stagedModels = new File(stage, "models");
        if (!stagedModels.isDirectory()) {
            return;
        }
        List stagedFiles = SequencesKt.toList(SequencesKt.filter(FilesKt.walkTopDown(stagedModels), new Function1() { // from class: com.aiquantx.backup.DatabaseBackupCoordinator$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DatabaseBackupCoordinator.installModels$lambda$30((File) obj));
            }
        }));
        if (stagedFiles.isEmpty()) {
            return;
        }
        File live = getModelsDirectory();
        if (!(live.exists() || live.mkdirs())) {
            throw new IllegalStateException("Could not create live model directory".toString());
        }
        Path rootPath = live.getCanonicalFile().toPath();
        String transactionId = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(transactionId, "toString(...)");
        List backups = new ArrayList();
        List installed = new ArrayList();
        Iterable temporaryFiles = (List) new ArrayList();
        try {
            for (Object element$iv : stagedFiles) {
                File source = (File) element$iv;
                File stagedModels2 = stagedModels;
                try {
                    File target = new File(live, FilesKt.relativeTo(source, stagedModels).getPath());
                    if (!target.getCanonicalFile().toPath().startsWith(rootPath)) {
                        throw new IllegalArgumentException("Restored model path escapes the model directory".toString());
                    }
                    File it = target.getParentFile();
                    if (it != null) {
                        try {
                            if (it.exists() || it.mkdirs()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (!z) {
                                throw new IllegalStateException("Could not create restored model subdirectory".toString());
                            }
                            List stagedFiles2 = stagedFiles;
                            try {
                                File live2 = live;
                                try {
                                    File temporary = new File(target.getParentFile(), target.getName() + "." + transactionId + ".new");
                                    rollback = new File(target.getParentFile(), target.getName() + "." + transactionId + ".rollback");
                                    FilesKt.copyTo$default(source, temporary, false, 0, 4, null);
                                    ((Collection) temporaryFiles).add(temporary);
                                    if (target.exists()) {
                                        move(target, rollback);
                                        backups.add(TuplesKt.to(target, rollback));
                                    }
                                    move(temporary, target);
                                    installed.add(target);
                                    stagedModels = stagedModels2;
                                    stagedFiles = stagedFiles2;
                                    live = live2;
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        z = false;
                        if (!z) {
                            throw new IllegalStateException("Could not create restored model subdirectory".toString());
                        }
                        List stagedFiles3 = stagedFiles;
                        File live3 = live;
                        File temporary2 = new File(target.getParentFile(), target.getName() + "." + transactionId + ".new");
                        rollback = new File(target.getParentFile(), target.getName() + "." + transactionId + ".rollback");
                        FilesKt.copyTo$default(source, temporary2, false, 0, 4, null);
                        ((Collection) temporaryFiles).add(temporary2);
                        if (target.exists()) {
                            move(target, rollback);
                            backups.add(TuplesKt.to(target, rollback));
                        }
                        move(temporary2, target);
                        installed.add(target);
                        stagedModels = stagedModels2;
                        stagedFiles = stagedFiles3;
                        live = live3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                Throwable failure = th;
                try {
                    try {
                        Iterable $this$forEach$iv = CollectionsKt.asReversedMutable(installed);
                        for (Object element$iv2 : $this$forEach$iv) {
                            File target2 = (File) element$iv2;
                            if (target2.exists() && !target2.delete()) {
                                throw new IllegalStateException(("Could not remove failed restored model " + target2.getName()).toString());
                            }
                            $this$forEach$iv = $this$forEach$iv;
                        }
                        Iterable $this$forEach$iv2 = CollectionsKt.asReversedMutable(backups);
                        int $i$f$forEach = 0;
                        for (Object element$iv3 : $this$forEach$iv2) {
                            Pair pair = (Pair) element$iv3;
                            File target3 = (File) pair.component1();
                            File rollback2 = (File) pair.component2();
                            if (!rollback2.exists()) {
                                $this$forEach$iv2 = $this$forEach$iv2;
                                $i$f$forEach = $i$f$forEach;
                            } else {
                                if (target3.exists() && !target3.delete()) {
                                    throw new IllegalStateException(("Could not clear " + target3.getName() + " for model rollback").toString());
                                }
                                move(rollback2, target3);
                            }
                            $this$forEach$iv2 = $this$forEach$iv2;
                            $i$f$forEach = $i$f$forEach;
                        }
                        throw failure;
                    } catch (Throwable rollbackFailure) {
                        ExceptionsKt.addSuppressed(failure, rollbackFailure);
                        throw failure;
                    }
                } catch (Throwable th5) {
                    for (Object element$iv4 : temporaryFiles) {
                        File it2 = (File) element$iv4;
                        it2.delete();
                    }
                    throw th5;
                }
            }
            for (Object element$iv5 : temporaryFiles) {
                File it3 = (File) element$iv5;
                it3.delete();
            }
            for (Object element$iv6 : backups) {
                ((File) ((Pair) element$iv6).component2()).delete();
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    static final boolean installModels$lambda$30(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    private final void move(File source, File target) throws IOException {
        try {
            Files.move(source.toPath(), target.toPath(), StandardCopyOption.ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException e) {
            Files.move(source.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
