package com.aiquantx.android;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.diagnostics.RuntimeDiagnostics;
import com.chaquo.python.internal.Common;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.apache.tvm.TypeIndex;

/* JADX INFO: compiled from: EngineForegroundService.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0016J\"\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u000e\u0010\u0013\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\fH\u0002J\b\u0010\u0016\u001a\u00020\fH\u0002J\b\u0010\u0017\u001a\u00020\fH\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\fH\u0002J\b\u0010\u001d\u001a\u00020\fH\u0016J\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0018\u00010\tR\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/aiquantx/android/EngineForegroundService;", "Landroid/app/Service;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "startRequested", "Ljava/util/concurrent/atomic/AtomicBoolean;", "cpuWakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "onCreate", "", "onStartCommand", "", "intent", "Landroid/content/Intent;", "flags", "startId", "startEngine", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acquireCpuWakeLock", "releaseCpuWakeLock", "startForegroundCompat", "buildNotification", "Landroid/app/Notification;", "message", "", "createNotificationChannel", "onDestroy", "onBind", "Landroid/os/IBinder;", "Companion", Common.ASSET_APP}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class EngineForegroundService extends Service {
    public static final String ACTION_RESTART = "com.aiquantx.android.action.RESTART_ENGINE";
    public static final String ACTION_STOP = "com.aiquantx.android.action.STOP_ENGINE";
    private static final String CHANNEL_ID = "aiqx_engine";
    private static final int NOTIFICATION_ID = 4107;
    private static final String TAG = "AIQX.EngineService";
    private static final String WAKE_LOCK_TAG = "AI-QUANT-X:Engine";
    private PowerManager.WakeLock cpuWakeLock;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    private final AtomicBoolean startRequested = new AtomicBoolean(false);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.aiquantx.android.EngineForegroundService$startEngine$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EngineForegroundService.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.EngineForegroundService", f = "EngineForegroundService.kt", i = {0, 0, 0, 0, 1}, l = {79, 85}, m = "startEngine", n = {"db", "token\\2", "chatId\\2", "$i$a$-let-EngineForegroundService$startEngine$2\\2\\78\\0", "db"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0"})
    static final class C04101 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C04101(Continuation<? super C04101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EngineForegroundService.this.startEngine(this);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        RuntimeDiagnostics.record("INFO", "engine_service", "service_created");
        createNotificationChannel();
        PowerManager powerManager = (PowerManager) getSystemService(PowerManager.class);
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, WAKE_LOCK_TAG);
        wakeLockNewWakeLock.setReferenceCounted(false);
        this.cpuWakeLock = wakeLockNewWakeLock;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        RuntimeDiagnostics.record("INFO", "engine_service", "start_command start_id=" + startId);
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            switch (action.hashCode()) {
                case 1061382055:
                    if (action.equals(ACTION_RESTART)) {
                        startForegroundCompat();
                        acquireCpuWakeLock();
                        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(null), 3, null);
                        return 1;
                    }
                    break;
                case 1471743018:
                    if (action.equals(ACTION_STOP)) {
                        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(startId, null), 3, null);
                        return 2;
                    }
                    break;
            }
        }
        startForegroundCompat();
        acquireCpuWakeLock();
        if (this.startRequested.compareAndSet(false, true)) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass3(null), 3, null);
        }
        return 1;
    }

    /* JADX INFO: renamed from: com.aiquantx.android.EngineForegroundService$onStartCommand$1, reason: invalid class name */
    /* JADX INFO: compiled from: EngineForegroundService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.EngineForegroundService$onStartCommand$1", f = "EngineForegroundService.kt", i = {0, 0, 0, 1}, l = {44, 45}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240\\1", "$i$a$-runCatching-EngineForegroundService$onStartCommand$1$1\\1\\44\\0", "$this$launch"}, s = {"L$0", "L$1", "I$0", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $startId;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$startId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = EngineForegroundService.this.new AnonymousClass1(this.$startId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x007b A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object objStop;
            CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        Result.Companion companion = Result.INSTANCE;
                        PythonEngineController pythonEngineController = PythonEngineController.INSTANCE;
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.I$0 = 0;
                        this.label = 1;
                        objStop = pythonEngineController.stop(this);
                        if (objStop == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Result.m8382constructorimpl((String) objStop);
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = null;
                        this.label = 2;
                        if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(EngineForegroundService.this, this.$startId, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 1:
                        int i = this.I$0;
                        ResultKt.throwOnFailure($result);
                        objStop = $result;
                        Result.m8382constructorimpl((String) objStop);
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = null;
                        this.label = 2;
                        if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(EngineForegroundService.this, this.$startId, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m8382constructorimpl(ResultKt.createFailure(th));
            }
        }

        /* JADX INFO: renamed from: com.aiquantx.android.EngineForegroundService$onStartCommand$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: EngineForegroundService.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        @DebugMetadata(c = "com.aiquantx.android.EngineForegroundService$onStartCommand$1$2", f = "EngineForegroundService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $startId;
            int label;
            final /* synthetic */ EngineForegroundService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(EngineForegroundService engineForegroundService, int i, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = engineForegroundService;
                this.$startId = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$startId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.this$0.releaseCpuWakeLock();
                        this.this$0.stopForeground(1);
                        this.this$0.stopSelf(this.$startId);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.android.EngineForegroundService$onStartCommand$2, reason: invalid class name */
    /* JADX INFO: compiled from: EngineForegroundService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.EngineForegroundService$onStartCommand$2", f = "EngineForegroundService.kt", i = {0, 0, 0, 1}, l = {57, 58}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240\\1", "$i$a$-runCatching-EngineForegroundService$onStartCommand$2$1\\1\\57\\0", "$this$launch"}, s = {"L$0", "L$1", "I$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = EngineForegroundService.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x006c A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object objStop;
            CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        Result.Companion companion = Result.INSTANCE;
                        PythonEngineController pythonEngineController = PythonEngineController.INSTANCE;
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.I$0 = 0;
                        this.label = 1;
                        objStop = pythonEngineController.stop(this);
                        if (objStop == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Result.m8382constructorimpl((String) objStop);
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = null;
                        this.label = 2;
                        if (EngineForegroundService.this.startEngine(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 1:
                        int i = this.I$0;
                        ResultKt.throwOnFailure($result);
                        objStop = $result;
                        Result.m8382constructorimpl((String) objStop);
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = null;
                        this.label = 2;
                        if (EngineForegroundService.this.startEngine(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m8382constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.android.EngineForegroundService$onStartCommand$3, reason: invalid class name */
    /* JADX INFO: compiled from: EngineForegroundService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.EngineForegroundService$onStartCommand$3", f = "EngineForegroundService.kt", i = {}, l = {TypeIndex.kTVMFFIError}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EngineForegroundService.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (EngineForegroundService.this.startEngine(this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x0106 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object startEngine(Continuation<? super Unit> continuation) {
        C04101 c04101;
        File db;
        PythonEngineController pythonEngineController;
        String absolutePath;
        File db2;
        Object objConfigureTelegram;
        if (continuation instanceof C04101) {
            c04101 = (C04101) continuation;
            if ((c04101.label & Integer.MIN_VALUE) != 0) {
                c04101.label -= Integer.MIN_VALUE;
            } else {
                c04101 = new C04101(continuation);
            }
        } else {
            c04101 = new C04101(continuation);
        }
        C04101 c04102 = c04101;
        Object $result = c04102.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (c04102.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        RuntimeDiagnostics.record("INFO", "engine_service", "engine_start_begin");
                        File file = new File(getFilesDir(), "aiquantx/ai_quant_x.db");
                        File parentFile = file.getParentFile();
                        if (parentFile != null) {
                            Boxing.boxBoolean(parentFile.mkdirs());
                        }
                        db2 = file;
                        Pair<String, String> pairLoad = TelegramSecretStore.INSTANCE.load(this);
                        if (pairLoad != null) {
                            String strComponent1 = pairLoad.component1();
                            String strComponent2 = pairLoad.component2();
                            PythonEngineController pythonEngineController2 = PythonEngineController.INSTANCE;
                            c04102.L$0 = db2;
                            c04102.L$1 = SpillingKt.nullOutSpilledVariable(strComponent1);
                            c04102.L$2 = SpillingKt.nullOutSpilledVariable(strComponent2);
                            c04102.I$0 = 0;
                            c04102.label = 1;
                            objConfigureTelegram = pythonEngineController2.configureTelegram(strComponent1, strComponent2, c04102);
                            if (objConfigureTelegram == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            db = db2;
                        } else {
                            db = db2;
                        }
                        pythonEngineController = PythonEngineController.INSTANCE;
                        absolutePath = db.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        c04102.L$0 = SpillingKt.nullOutSpilledVariable(db);
                        c04102.L$1 = null;
                        c04102.L$2 = null;
                        c04102.label = 2;
                        if (pythonEngineController.start(absolutePath, c04102) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.startRequested.set(true);
                        RuntimeDiagnostics.record("INFO", "engine_service", "engine_start_succeeded");
                        return Unit.INSTANCE;
                    case 1:
                        int i = c04102.I$0;
                        db2 = (File) c04102.L$0;
                        ResultKt.throwOnFailure($result);
                        objConfigureTelegram = $result;
                        db = db2;
                        pythonEngineController = PythonEngineController.INSTANCE;
                        absolutePath = db.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        c04102.L$0 = SpillingKt.nullOutSpilledVariable(db);
                        c04102.L$1 = null;
                        c04102.L$2 = null;
                        c04102.label = 2;
                        if (pythonEngineController.start(absolutePath, c04102) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.startRequested.set(true);
                        RuntimeDiagnostics.record("INFO", "engine_service", "engine_start_succeeded");
                        return Unit.INSTANCE;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        this.startRequested.set(true);
                        RuntimeDiagnostics.record("INFO", "engine_service", "engine_start_succeeded");
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception telegramFailure) {
                RuntimeDiagnostics.record("WARN", "telegram", "credential_setup_failed type=" + telegramFailure.getClass().getSimpleName());
                Log.w(TAG, "Telegram setup unavailable; continuing engine startup", telegramFailure);
                db = db2;
            }
        } catch (Exception failure) {
            this.startRequested.set(false);
            RuntimeDiagnostics.record("ERROR", "engine_service", "engine_start_failed type=" + failure.getClass().getSimpleName());
            releaseCpuWakeLock();
            Log.e(TAG, "Paper engine startup failed", failure);
            NotificationManager manager = (NotificationManager) getSystemService(NotificationManager.class);
            if (Build.VERSION.SDK_INT < 33 || checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                manager.notify(NOTIFICATION_ID, buildNotification("تعذر تشغيل المحرك؛ افتح التطبيق للتحقق من الحالة"));
            } else {
                RuntimeDiagnostics.record("WARN", "engine_service", "failure_notification_skipped permission=POST_NOTIFICATIONS");
            }
        }
    }

    private final void acquireCpuWakeLock() {
        PowerManager.WakeLock lock = this.cpuWakeLock;
        if (lock != null && !lock.isHeld()) {
            lock.acquire();
            RuntimeDiagnostics.record("INFO", "engine_service", "wake_lock_acquired");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releaseCpuWakeLock() {
        PowerManager.WakeLock wakeLock = this.cpuWakeLock;
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        wakeLock.release();
    }

    private final void startForegroundCompat() {
        Notification notification = buildNotification("محرك المحاكاة الورقية يعمل في الخلفية");
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(NOTIFICATION_ID, notification, 1073741824);
        } else {
            startForeground(NOTIFICATION_ID, notification);
        }
    }

    private final Notification buildNotification(String message) {
        PendingIntent openIntent = PendingIntent.getActivity(this, 1, new Intent(this, (Class<?>) MainActivity.class), 201326592);
        PendingIntent stopIntent = PendingIntent.getService(this, 2, new Intent(this, (Class<?>) EngineForegroundService.class).setAction(ACTION_STOP), 201326592);
        Notification notificationBuild = new Notification.Builder(this, CHANNEL_ID).setSmallIcon(android.R.drawable.ic_menu_info_details).setContentTitle("AI-QUANT-X").setContentText(message).setContentIntent(openIntent).setOngoing(true).setOnlyAlertOnce(true).addAction(new Notification.Action.Builder((Icon) null, "إيقاف المحرك", stopIntent).build()).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    private final void createNotificationChannel() {
        NotificationChannel channel = new NotificationChannel(CHANNEL_ID, "AI-QUANT-X Engine", 2);
        channel.setDescription("إشعار دائم لمحرك المحاكاة الورقية");
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(channel);
    }

    @Override // android.app.Service
    public void onDestroy() {
        RuntimeDiagnostics.record("WARN", "engine_service", "service_destroyed");
        releaseCpuWakeLock();
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        super.onDestroy();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* JADX INFO: compiled from: EngineForegroundService.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/aiquantx/android/EngineForegroundService$Companion;", "", "<init>", "()V", "TAG", "", "CHANNEL_ID", "NOTIFICATION_ID", "", "WAKE_LOCK_TAG", "ACTION_STOP", "ACTION_RESTART", "requestStart", "", "context", "Landroid/content/Context;", "requestStop", "requestRestart", Common.ASSET_APP}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void requestStart(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) EngineForegroundService.class);
            context.startForegroundService(intent);
        }

        public final void requestStop(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) EngineForegroundService.class).setAction(EngineForegroundService.ACTION_STOP);
            Intrinsics.checkNotNullExpressionValue(intent, "setAction(...)");
            context.startService(intent);
        }

        public final void requestRestart(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) EngineForegroundService.class).setAction(EngineForegroundService.ACTION_RESTART);
            Intrinsics.checkNotNullExpressionValue(intent, "setAction(...)");
            context.startForegroundService(intent);
        }
    }
}
