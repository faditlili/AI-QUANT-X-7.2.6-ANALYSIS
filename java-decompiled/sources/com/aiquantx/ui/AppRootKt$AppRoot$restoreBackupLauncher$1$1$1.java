package com.aiquantx.ui;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.backup.DatabaseBackupCoordinator;
import com.aiquantx.core.RuntimeResult;
import com.aiquantx.modelmanager.ModelSessionController;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AppRoot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.aiquantx.ui.AppRootKt$AppRoot$restoreBackupLauncher$1$1$1", f = "AppRoot.kt", i = {0, 1, 2, 2, 3, 3, 4, 4, 5, 5, 5}, l = {310, 314, 318, 319, 326, 326}, m = "invokeSuspend", n = {"temp", "temp", "temp", "stopped", "temp", "stopped", "temp", "stopped", "temp", "stopped", "restoreFailure"}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"})
final class AppRootKt$AppRoot$restoreBackupLauncher$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $backupBusy$delegate;
    final /* synthetic */ DatabaseBackupCoordinator $backupCoordinator;
    final /* synthetic */ MutableState<String> $backupStatus$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ ModelSessionController $modelController;
    final /* synthetic */ Function1<Continuation<? super Unit>, Object> $onAfterRestore;
    final /* synthetic */ Function1<Continuation<? super Unit>, Object> $onBeforeRestore;
    final /* synthetic */ Uri $uri;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AppRootKt$AppRoot$restoreBackupLauncher$1$1$1(Context context, ModelSessionController modelSessionController, Function1<? super Continuation<? super Unit>, ? extends Object> function1, DatabaseBackupCoordinator databaseBackupCoordinator, Function1<? super Continuation<? super Unit>, ? extends Object> function2, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Uri uri, Continuation<? super AppRootKt$AppRoot$restoreBackupLauncher$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$modelController = modelSessionController;
        this.$onBeforeRestore = function1;
        this.$backupCoordinator = databaseBackupCoordinator;
        this.$onAfterRestore = function2;
        this.$backupBusy$delegate = mutableState;
        this.$backupStatus$delegate = mutableState2;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppRootKt$AppRoot$restoreBackupLauncher$1$1$1(this.$context, this.$modelController, this.$onBeforeRestore, this.$backupCoordinator, this.$onAfterRestore, this.$backupBusy$delegate, this.$backupStatus$delegate, this.$uri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppRootKt$AppRoot$restoreBackupLauncher$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0108 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0120  */
    /* JADX WARN: Code duplicated, block: B:55:0x0132 A[Catch: all -> 0x014b, Exception -> 0x014f, CancellationException -> 0x0153, TryCatch #12 {CancellationException -> 0x0153, Exception -> 0x014f, all -> 0x014b, blocks: (B:82:0x0183, B:80:0x017f, B:84:0x0185, B:53:0x0125, B:55:0x0132, B:57:0x0137, B:62:0x014a), top: B:112:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0137 A[Catch: all -> 0x014b, Exception -> 0x014f, CancellationException -> 0x0153, TRY_LEAVE, TryCatch #12 {CancellationException -> 0x0153, Exception -> 0x014f, all -> 0x014b, blocks: (B:82:0x0183, B:80:0x017f, B:84:0x0185, B:53:0x0125, B:55:0x0132, B:57:0x0137, B:62:0x014a), top: B:112:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x017f A[Catch: all -> 0x014b, Exception -> 0x014f, CancellationException -> 0x0153, TRY_ENTER, TryCatch #12 {CancellationException -> 0x0153, Exception -> 0x014f, all -> 0x014b, blocks: (B:82:0x0183, B:80:0x017f, B:84:0x0185, B:53:0x0125, B:55:0x0132, B:57:0x0137, B:62:0x014a), top: B:112:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0185 A[Catch: all -> 0x014b, Exception -> 0x014f, CancellationException -> 0x0153, TRY_LEAVE, TryCatch #12 {CancellationException -> 0x0153, Exception -> 0x014f, all -> 0x014b, blocks: (B:82:0x0183, B:80:0x017f, B:84:0x0185, B:53:0x0125, B:55:0x0132, B:57:0x0137, B:62:0x014a), top: B:112:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0186 A[Catch: all -> 0x01aa, Exception -> 0x01ad, CancellationException -> 0x01b0, TRY_ENTER, TryCatch #11 {CancellationException -> 0x01b0, Exception -> 0x01ad, all -> 0x01aa, blocks: (B:38:0x00d6, B:85:0x0186, B:86:0x01a9), top: B:120:0x00d6 }] */
    /* JADX WARN: Code restructure failed: missing block: B:122:?, code lost:
    
        throw r3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x014c: MOVE (r1 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY] A[D('temp' java.io.File)]), block:B:64:0x014c */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0150: MOVE (r1 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY] A[D('temp' java.io.File)]), block:B:66:0x0150 */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0154: MOVE (r1 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY] A[D('temp' java.io.File)]), block:B:68:0x0154 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object $result) throws Throwable {
        File temp;
        File temp2;
        Throwable restoreFailure;
        Throwable restartFailure;
        Throwable th;
        File temp3;
        Object objStop;
        File temp4;
        RuntimeResult stopped;
        Throwable restoreFailure2;
        Function1<Continuation<? super Unit>, Object> function1;
        Object objRestoreBackup;
        Function1<Continuation<? super Unit>, Object> function2;
        File temp5;
        Activity activity;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        File file = this.label;
        try {
            try {
                try {
                    try {
                        switch (file) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                AppRootKt.AppRoot$lambda$77(this.$backupBusy$delegate, true);
                                this.$backupStatus$delegate.setValue(null);
                                temp3 = new File(this.$context.getCacheDir(), "aqx-import-" + System.currentTimeMillis() + ".zip");
                                this.L$0 = temp3;
                                this.label = 1;
                                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, this.$uri, temp3, null), this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.L$0 = temp3;
                                this.label = 2;
                                objStop = this.$modelController.stop(this);
                                if (objStop == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                temp4 = temp3;
                                try {
                                    stopped = (RuntimeResult) objStop;
                                    if (stopped instanceof RuntimeResult.Failure) {
                                        throw new IllegalStateException(("تعذر إيقاف النموذج: " + ((RuntimeResult.Failure) stopped).getMessage()).toString());
                                    }
                                    restoreFailure2 = null;
                                    function1 = this.$onBeforeRestore;
                                    this.L$0 = temp4;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(stopped);
                                    this.label = 3;
                                    if (function1.invoke(this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    this.L$0 = temp4;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(stopped);
                                    this.label = 4;
                                    objRestoreBackup = this.$backupCoordinator.restoreBackup(temp4, this);
                                    if (objRestoreBackup == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    try {
                                        function2 = this.$onAfterRestore;
                                        this.L$0 = temp4;
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(stopped);
                                        this.label = 5;
                                        if (function2.invoke(this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        temp5 = temp4;
                                        this.$backupStatus$delegate.setValue("تم التحقق من النسخة واستعادة قاعدة البيانات والإعدادات والنماذج المضمنة. سيعاد تحميل واجهة التطبيق.");
                                        Context context = this.$context;
                                        activity = context instanceof Activity ? (Activity) context : null;
                                        if (activity != null) {
                                            activity.recreate();
                                        }
                                        temp5.delete();
                                        AppRootKt.AppRoot$lambda$77(this.$backupBusy$delegate, false);
                                        return Unit.INSTANCE;
                                    } catch (Throwable restartFailure2) {
                                        throw restartFailure2;
                                    }
                                } catch (CancellationException cancelled) {
                                    throw cancelled;
                                } catch (Exception e) {
                                    failure = e;
                                    file = temp4;
                                    MutableState<String> mutableState = this.$backupStatus$delegate;
                                    String message = failure.getMessage();
                                    if (message == null) {
                                        message = "خطأ غير معروف";
                                    }
                                    mutableState.setValue("فشلت الاستعادة: " + message);
                                    file.delete();
                                    AppRootKt.AppRoot$lambda$77(this.$backupBusy$delegate, false);
                                } catch (Throwable th2) {
                                    cancelled = th2;
                                    file = temp4;
                                    file.delete();
                                    AppRootKt.AppRoot$lambda$77(this.$backupBusy$delegate, false);
                                    throw cancelled;
                                }
                                break;
                            case 1:
                                temp3 = (File) this.L$0;
                                ResultKt.throwOnFailure($result);
                                this.L$0 = temp3;
                                this.label = 2;
                                objStop = this.$modelController.stop(this);
                                if (objStop == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                temp4 = temp3;
                                stopped = (RuntimeResult) objStop;
                                if (stopped instanceof RuntimeResult.Failure) {
                                    throw new IllegalStateException(("تعذر إيقاف النموذج: " + ((RuntimeResult.Failure) stopped).getMessage()).toString());
                                }
                                restoreFailure2 = null;
                                function1 = this.$onBeforeRestore;
                                this.L$0 = temp4;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(stopped);
                                this.label = 3;
                                if (function1.invoke(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.L$0 = temp4;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(stopped);
                                this.label = 4;
                                objRestoreBackup = this.$backupCoordinator.restoreBackup(temp4, this);
                                if (objRestoreBackup == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                function2 = this.$onAfterRestore;
                                this.L$0 = temp4;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(stopped);
                                this.label = 5;
                                if (function2.invoke(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                temp5 = temp4;
                                this.$backupStatus$delegate.setValue("تم التحقق من النسخة واستعادة قاعدة البيانات والإعدادات والنماذج المضمنة. سيعاد تحميل واجهة التطبيق.");
                                Context context2 = this.$context;
                                if (context2 instanceof Activity) {
                                }
                                if (activity != null) {
                                    activity.recreate();
                                }
                                temp5.delete();
                                AppRootKt.AppRoot$lambda$77(this.$backupBusy$delegate, false);
                                return Unit.INSTANCE;
                            case 2:
                                File temp6 = (File) this.L$0;
                                ResultKt.throwOnFailure($result);
                                objStop = $result;
                                temp4 = temp6;
                                stopped = (RuntimeResult) objStop;
                                if (stopped instanceof RuntimeResult.Failure) {
                                    throw new IllegalStateException(("تعذر إيقاف النموذج: " + ((RuntimeResult.Failure) stopped).getMessage()).toString());
                                }
                                restoreFailure2 = null;
                                function1 = this.$onBeforeRestore;
                                this.L$0 = temp4;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(stopped);
                                this.label = 3;
                                if (function1.invoke(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.L$0 = temp4;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(stopped);
                                this.label = 4;
                                objRestoreBackup = this.$backupCoordinator.restoreBackup(temp4, this);
                                if (objRestoreBackup == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                function2 = this.$onAfterRestore;
                                this.L$0 = temp4;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(stopped);
                                this.label = 5;
                                if (function2.invoke(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                temp5 = temp4;
                                this.$backupStatus$delegate.setValue("تم التحقق من النسخة واستعادة قاعدة البيانات والإعدادات والنماذج المضمنة. سيعاد تحميل واجهة التطبيق.");
                                Context context3 = this.$context;
                                if (context3 instanceof Activity) {
                                }
                                if (activity != null) {
                                    activity.recreate();
                                }
                                temp5.delete();
                                AppRootKt.AppRoot$lambda$77(this.$backupBusy$delegate, false);
                                return Unit.INSTANCE;
                            case 3:
                                restoreFailure2 = null;
                                stopped = (RuntimeResult) this.L$1;
                                temp4 = (File) this.L$0;
                                ResultKt.throwOnFailure($result);
                                this.L$0 = temp4;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(stopped);
                                this.label = 4;
                                objRestoreBackup = this.$backupCoordinator.restoreBackup(temp4, this);
                                if (objRestoreBackup == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                function2 = this.$onAfterRestore;
                                this.L$0 = temp4;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(stopped);
                                this.label = 5;
                                if (function2.invoke(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                temp5 = temp4;
                                this.$backupStatus$delegate.setValue("تم التحقق من النسخة واستعادة قاعدة البيانات والإعدادات والنماذج المضمنة. سيعاد تحميل واجهة التطبيق.");
                                Context context4 = this.$context;
                                if (context4 instanceof Activity) {
                                }
                                if (activity != null) {
                                    activity.recreate();
                                }
                                temp5.delete();
                                AppRootKt.AppRoot$lambda$77(this.$backupBusy$delegate, false);
                                return Unit.INSTANCE;
                            case 4:
                                restoreFailure2 = null;
                                stopped = (RuntimeResult) this.L$1;
                                temp4 = (File) this.L$0;
                                ResultKt.throwOnFailure($result);
                                objRestoreBackup = $result;
                                function2 = this.$onAfterRestore;
                                this.L$0 = temp4;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(stopped);
                                this.label = 5;
                                if (function2.invoke(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                temp5 = temp4;
                                this.$backupStatus$delegate.setValue("تم التحقق من النسخة واستعادة قاعدة البيانات والإعدادات والنماذج المضمنة. سيعاد تحميل واجهة التطبيق.");
                                Context context5 = this.$context;
                                if (context5 instanceof Activity) {
                                }
                                if (activity != null) {
                                    activity.recreate();
                                }
                                temp5.delete();
                                AppRootKt.AppRoot$lambda$77(this.$backupBusy$delegate, false);
                                return Unit.INSTANCE;
                            case 5:
                                temp5 = (File) this.L$0;
                                ResultKt.throwOnFailure($result);
                                this.$backupStatus$delegate.setValue("تم التحقق من النسخة واستعادة قاعدة البيانات والإعدادات والنماذج المضمنة. سيعاد تحميل واجهة التطبيق.");
                                Context context6 = this.$context;
                                if (context6 instanceof Activity) {
                                }
                                if (activity != null) {
                                    activity.recreate();
                                }
                                temp5.delete();
                                AppRootKt.AppRoot$lambda$77(this.$backupBusy$delegate, false);
                                return Unit.INSTANCE;
                            case 6:
                                th = (Throwable) this.L$3;
                                restoreFailure = (Throwable) this.L$2;
                                try {
                                    ResultKt.throwOnFailure($result);
                                    throw th;
                                } catch (Throwable th3) {
                                    restartFailure = th3;
                                    if (restoreFailure != null) {
                                        throw restartFailure;
                                    }
                                    ExceptionsKt.addSuppressed(restoreFailure, restartFailure);
                                    throw th;
                                }
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } catch (Throwable th4) {
                        cancelled = th4;
                    }
                } catch (Throwable failure) {
                    restoreFailure = failure;
                    try {
                        throw failure;
                    } catch (Throwable failure2) {
                        try {
                            Function1<Continuation<? super Unit>, Object> function3 = this.$onAfterRestore;
                            this.L$0 = temp4;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(stopped);
                            this.L$2 = restoreFailure;
                            this.L$3 = failure2;
                            this.label = 6;
                            if (function3.invoke(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            throw failure2;
                        } catch (Throwable th5) {
                            restartFailure = th5;
                            th = failure2;
                            if (restoreFailure != null) {
                                throw restartFailure;
                            }
                            ExceptionsKt.addSuppressed(restoreFailure, restartFailure);
                            throw th;
                        }
                    }
                }
            } catch (CancellationException cancelled2) {
                throw cancelled2;
            } catch (Exception e2) {
                failure = e2;
            }
        } catch (CancellationException cancelled3) {
            throw cancelled3;
        } catch (Exception e3) {
            failure = e3;
            file = temp2;
        } catch (Throwable th6) {
            cancelled = th6;
            file = temp;
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.ui.AppRootKt$AppRoot$restoreBackupLauncher$1$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppRoot.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.ui.AppRootKt$AppRoot$restoreBackupLauncher$1$1$1$1", f = "AppRoot.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ File $temp;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Uri uri, File file, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$uri = uri;
            this.$temp = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$uri, this.$temp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws FileNotFoundException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    InputStream inputStreamOpenInputStream = this.$context.getContentResolver().openInputStream(this.$uri);
                    if (inputStreamOpenInputStream == null) {
                        throw new IllegalStateException("تعذر قراءة ملف النسخة".toString());
                    }
                    InputStream inputStream = inputStreamOpenInputStream;
                    try {
                        InputStream input = inputStream;
                        FileOutputStream fileOutputStream = new FileOutputStream(this.$temp);
                        try {
                            FileOutputStream it = fileOutputStream;
                            long jCopyTo$default = ByteStreamsKt.copyTo$default(input, it, 0, 2, null);
                            CloseableKt.closeFinally(fileOutputStream, null);
                            CloseableKt.closeFinally(inputStream, null);
                            return Boxing.boxLong(jCopyTo$default);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(inputStream, th3);
                            throw th4;
                        }
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
