package com.aiquantx.ui;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.backup.DatabaseBackupCoordinator;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AppRoot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.aiquantx.ui.AppRootKt$AppRoot$createBackupLauncher$1$1$1", f = "AppRoot.kt", i = {0, 1}, l = {288, 289}, m = "invokeSuspend", n = {"temp", "temp"}, s = {"L$0", "L$0"})
final class AppRootKt$AppRoot$createBackupLauncher$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $backupBusy$delegate;
    final /* synthetic */ DatabaseBackupCoordinator $backupCoordinator;
    final /* synthetic */ MutableState<String> $backupStatus$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ Uri $uri;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppRootKt$AppRoot$createBackupLauncher$1$1$1(Context context, DatabaseBackupCoordinator databaseBackupCoordinator, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Uri uri, Continuation<? super AppRootKt$AppRoot$createBackupLauncher$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$backupCoordinator = databaseBackupCoordinator;
        this.$backupBusy$delegate = mutableState;
        this.$backupStatus$delegate = mutableState2;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppRootKt$AppRoot$createBackupLauncher$1$1$1(this.$context, this.$backupCoordinator, this.$backupBusy$delegate, this.$backupStatus$delegate, this.$uri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppRootKt$AppRoot$createBackupLauncher$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0093 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        Exception e;
        ?? r0;
        ?? r1;
        ?? coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = this.label;
        try {
            try {
                switch (r2) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        AppRootKt.AppRoot$lambda$77(this.$backupBusy$delegate, true);
                        this.$backupStatus$delegate.setValue(null);
                        File file = new File(this.$context.getCacheDir(), "aqx-export-" + System.currentTimeMillis() + ".zip");
                        this.L$0 = file;
                        this.label = 1;
                        Object objCreateBackup = this.$backupCoordinator.createBackup(file, this);
                        r2 = file;
                        if (objCreateBackup == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.L$0 = r2;
                        this.label = 2;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, this.$uri, r2, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r0 = r2;
                        this.$backupStatus$delegate.setValue("اكتمل إنشاء النسخة والتحقق من قاعدة البيانات: " + r0.length() + " بايت قبل التصدير.");
                        r1 = r0;
                        r1.delete();
                        AppRootKt.AppRoot$lambda$77(this.$backupBusy$delegate, false);
                        return Unit.INSTANCE;
                    case 1:
                        File file2 = (File) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        r2 = file2;
                        this.L$0 = r2;
                        this.label = 2;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, this.$uri, r2, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r0 = r2;
                        this.$backupStatus$delegate.setValue("اكتمل إنشاء النسخة والتحقق من قاعدة البيانات: " + r0.length() + " بايت قبل التصدير.");
                        r1 = r0;
                        r1.delete();
                        AppRootKt.AppRoot$lambda$77(this.$backupBusy$delegate, false);
                        return Unit.INSTANCE;
                    case 2:
                        r0 = (File) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            r0 = r0;
                            this.$backupStatus$delegate.setValue("اكتمل إنشاء النسخة والتحقق من قاعدة البيانات: " + r0.length() + " بايت قبل التصدير.");
                            r1 = r0;
                            break;
                        } catch (CancellationException e2) {
                            throw e2;
                        } catch (Exception e3) {
                            e = e3;
                            MutableState<String> mutableState = this.$backupStatus$delegate;
                            String message = e.getMessage();
                            if (message == null) {
                                message = "خطأ غير معروف";
                            }
                            mutableState.setValue("فشل النسخ الاحتياطي: " + message);
                            r1 = r0;
                        }
                        r1.delete();
                        AppRootKt.AppRoot$lambda$77(this.$backupBusy$delegate, false);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th2) {
                th = th2;
                coroutine_suspended.delete();
                AppRootKt.AppRoot$lambda$77(this.$backupBusy$delegate, false);
                throw th;
            }
        } catch (CancellationException e4) {
            throw e4;
        } catch (Exception e5) {
            ?? r10 = r2;
            e = e5;
            r0 = r10;
        } catch (Throwable th3) {
            ?? r11 = r2;
            th = th3;
            coroutine_suspended = r11;
            coroutine_suspended.delete();
            AppRootKt.AppRoot$lambda$77(this.$backupBusy$delegate, false);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.ui.AppRootKt$AppRoot$createBackupLauncher$1$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppRoot.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.ui.AppRootKt$AppRoot$createBackupLauncher$1$1$1$1", f = "AppRoot.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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
                    OutputStream outputStreamOpenOutputStream = this.$context.getContentResolver().openOutputStream(this.$uri, "w");
                    if (outputStreamOpenOutputStream == null) {
                        throw new IllegalStateException("تعذر فتح وجهة حفظ النسخة".toString());
                    }
                    OutputStream outputStream = outputStreamOpenOutputStream;
                    try {
                        OutputStream output = outputStream;
                        FileInputStream fileInputStream = new FileInputStream(this.$temp);
                        try {
                            FileInputStream it = fileInputStream;
                            long jCopyTo$default = ByteStreamsKt.copyTo$default(it, output, 0, 2, null);
                            CloseableKt.closeFinally(fileInputStream, null);
                            CloseableKt.closeFinally(outputStream, null);
                            return Boxing.boxLong(jCopyTo$default);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(fileInputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(outputStream, th3);
                            throw th4;
                        }
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
