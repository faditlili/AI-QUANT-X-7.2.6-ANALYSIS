package com.aiquantx.android.work;

import android.content.Context;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.aiquantx.diagnostics.DeviceResources;
import com.aiquantx.diagnostics.DeviceResourcesReader;
import com.aiquantx.diagnostics.LocalDiagnosticsLog;
import com.aiquantx.storage.AppSettings;
import com.aiquantx.storage.SettingsStore;
import com.chaquo.python.internal.Common;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: DeviceHealthWorker.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/aiquantx/android/work/DeviceHealthWorker;", "Landroidx/work/CoroutineWorker;", "appContext", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", Common.ASSET_APP}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class DeviceHealthWorker extends CoroutineWorker {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.aiquantx.android.work.DeviceHealthWorker$doWork$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceHealthWorker.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.work.DeviceHealthWorker", f = "DeviceHealthWorker.kt", i = {}, l = {19}, m = "doWork", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceHealthWorker.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceHealthWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // androidx.work.CoroutineWorker
    public Object doWork(Continuation<? super ListenableWorker.Result> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objFirst;
        LocalDiagnosticsLog.Level level;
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
        try {
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Context applicationContext = getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    Flow<AppSettings> settings = new SettingsStore(applicationContext).getSettings();
                    anonymousClass1.label = 1;
                    objFirst = FlowKt.first(settings, anonymousClass1);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objFirst = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AppSettings settings2 = (AppSettings) objFirst;
            if (!settings2.getDiagnosticsEnabled()) {
                ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
                Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
                return resultSuccess;
            }
            Context applicationContext2 = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            DeviceResources resources = new DeviceResourcesReader(applicationContext2).read();
            Context applicationContext3 = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
            LocalDiagnosticsLog log = new LocalDiagnosticsLog(applicationContext3);
            long availableRamMb = resources.getAvailableRamBytes() / 1048576;
            long availableStorageMb = resources.getAvailableStorageBytes() / 1048576;
            if (availableRamMb < 384 || availableStorageMb < 512) {
                level = LocalDiagnosticsLog.Level.WARN;
            } else {
                level = LocalDiagnosticsLog.Level.INFO;
            }
            log.record(level, "device_health", "periodic_check ram_available_mb=" + availableRamMb + " storage_available_mb=" + availableStorageMb);
            ListenableWorker.Result resultSuccess2 = ListenableWorker.Result.success();
            Intrinsics.checkNotNull(resultSuccess2);
            return resultSuccess2;
        } catch (IllegalStateException e) {
            ListenableWorker.Result resultRetry = getRunAttemptCount() < 2 ? ListenableWorker.Result.retry() : ListenableWorker.Result.failure();
            Intrinsics.checkNotNull(resultRetry);
            return resultRetry;
        } catch (SecurityException e2) {
            ListenableWorker.Result resultFailure = ListenableWorker.Result.failure();
            Intrinsics.checkNotNull(resultFailure);
            return resultFailure;
        } catch (CancellationException cancelled) {
            throw cancelled;
        } catch (Exception e3) {
            ListenableWorker.Result resultRetry2 = getRunAttemptCount() < 2 ? ListenableWorker.Result.retry() : ListenableWorker.Result.failure();
            Intrinsics.checkNotNull(resultRetry2);
            return resultRetry2;
        }
    }
}
