package com.aiquantx.android;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.work.Constraints;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.NetworkType;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import com.aiquantx.android.work.DeviceHealthWorker;
import com.aiquantx.diagnostics.RuntimeDiagnostics;
import com.aiquantx.modelmanager.QwenRuntimeProvider;
import com.chaquo.python.Python;
import com.chaquo.python.android.AndroidPlatform;
import com.chaquo.python.internal.Common;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AIQuantXApplication.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/aiquantx/android/AIQuantXApplication;", "Landroid/app/Application;", "<init>", "()V", "startedActivityCount", "", "onCreate", "", Common.ASSET_APP}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class AIQuantXApplication extends Application {
    public static final int $stable = 8;
    private int startedActivityCount;

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        AppLockSession.INSTANCE.restore(this);
        registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.aiquantx.android.AIQuantXApplication.onCreate.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                AIQuantXApplication.this.startedActivityCount++;
                if (AIQuantXApplication.this.startedActivityCount == 1) {
                    AppLockSession.INSTANCE.onForeground(AIQuantXApplication.this);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                AIQuantXApplication.this.startedActivityCount = RangesKt.coerceAtLeast(AIQuantXApplication.this.startedActivityCount - 1, 0);
                if (AIQuantXApplication.this.startedActivityCount == 0) {
                    AppLockSession.INSTANCE.onBackground(AIQuantXApplication.this);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }
        });
        try {
            Result.Companion companion = Result.INSTANCE;
            RuntimeDiagnostics.initialize(this);
            Result.m8382constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m8382constructorimpl(ResultKt.createFailure(th));
        }
        if (!Python.isStarted()) {
            Python.start(new AndroidPlatform(this));
        }
        QwenRuntimeProvider.INSTANCE.initialize(this);
        Constraints constraints = new Constraints.Builder().setRequiredNetworkType(NetworkType.NOT_REQUIRED).setRequiresBatteryNotLow(true).build();
        PeriodicWorkRequest request = new PeriodicWorkRequest.Builder((Class<? extends ListenableWorker>) DeviceHealthWorker.class, 12L, TimeUnit.HOURS).setConstraints(constraints).build();
        WorkManager.INSTANCE.getInstance(this).enqueueUniquePeriodicWork("ai_quant_x_device_health", ExistingPeriodicWorkPolicy.KEEP, request);
    }
}
