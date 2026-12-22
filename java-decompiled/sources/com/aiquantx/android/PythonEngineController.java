package com.aiquantx.android;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import com.chaquo.python.PyObject;
import com.chaquo.python.Python;
import com.chaquo.python.internal.Common;
import kotlin.Metadata;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: PythonEngineController.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u000bJ\u0006\u0010\f\u001a\u00020\u0007J\u0016\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u000bJ\u000e\u0010\u0012\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007¨\u0006\u001b"}, d2 = {"Lcom/aiquantx/android/PythonEngineController;", "", "<init>", "()V", "bridge", "Lcom/chaquo/python/PyObject;", "start", "", "databasePath", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopBlocking", "setPaused", "paused", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapshot", NotificationCompat.CATEGORY_STATUS, "configureTelegram", "token", "chatId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "testTelegram", "dashboardApiBlocking", "path", "method", Common.ASSET_APP}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class PythonEngineController {
    public static final int $stable = 0;
    public static final PythonEngineController INSTANCE = new PythonEngineController();

    /* JADX INFO: renamed from: com.aiquantx.android.PythonEngineController$configureTelegram$1, reason: invalid class name */
    /* JADX INFO: compiled from: PythonEngineController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.PythonEngineController", f = "PythonEngineController.kt", i = {0, 0}, l = {24}, m = "configureTelegram", n = {"token", "chatId"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PythonEngineController.this.configureTelegram(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.android.PythonEngineController$setPaused$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PythonEngineController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.PythonEngineController", f = "PythonEngineController.kt", i = {0}, l = {15}, m = "setPaused", n = {"paused"}, s = {"Z$0"})
    static final class C04111 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C04111(Continuation<? super C04111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PythonEngineController.this.setPaused(false, this);
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.android.PythonEngineController$snapshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PythonEngineController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.PythonEngineController", f = "PythonEngineController.kt", i = {}, l = {18}, m = "snapshot", n = {}, s = {})
    static final class C04131 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C04131(Continuation<? super C04131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PythonEngineController.this.snapshot(this);
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.android.PythonEngineController$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PythonEngineController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.PythonEngineController", f = "PythonEngineController.kt", i = {0}, l = {10}, m = "start", n = {"databasePath"}, s = {"L$0"})
    static final class C04151 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C04151(Continuation<? super C04151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PythonEngineController.this.start(null, this);
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.android.PythonEngineController$status$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PythonEngineController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.PythonEngineController", f = "PythonEngineController.kt", i = {}, l = {21}, m = NotificationCompat.CATEGORY_STATUS, n = {}, s = {})
    static final class C04171 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C04171(Continuation<? super C04171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PythonEngineController.this.status(this);
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.android.PythonEngineController$testTelegram$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PythonEngineController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.PythonEngineController", f = "PythonEngineController.kt", i = {}, l = {27}, m = "testTelegram", n = {}, s = {})
    static final class C04201 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C04201(Continuation<? super C04201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PythonEngineController.this.testTelegram(this);
        }
    }

    private PythonEngineController() {
    }

    /* JADX INFO: renamed from: com.aiquantx.android.PythonEngineController$start$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PythonEngineController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.PythonEngineController$start$2", f = "PythonEngineController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C04162 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $databasePath;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04162(String str, Continuation<? super C04162> continuation) {
            super(2, continuation);
            this.$databasePath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04162(this.$databasePath, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C04162) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    return PythonEngineController.INSTANCE.bridge().callAttr("start_engine", this.$databasePath).toString();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PyObject bridge() {
        PyObject module = Python.getInstance().getModule("android_bridge");
        Intrinsics.checkNotNullExpressionValue(module, "getModule(...)");
        return module;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object start(String databasePath, Continuation<? super String> continuation) {
        C04151 c04151;
        Object objWithContext;
        if (continuation instanceof C04151) {
            c04151 = (C04151) continuation;
            if ((c04151.label & Integer.MIN_VALUE) != 0) {
                c04151.label -= Integer.MIN_VALUE;
            } else {
                c04151 = new C04151(continuation);
            }
        } else {
            c04151 = new C04151(continuation);
        }
        Object $result = c04151.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04151.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineDispatcher io = Dispatchers.getIO();
                C04162 c04162 = new C04162(databasePath, null);
                c04151.L$0 = SpillingKt.nullOutSpilledVariable(databasePath);
                c04151.label = 1;
                objWithContext = BuildersKt.withContext(io, c04162, c04151);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    /* JADX INFO: renamed from: com.aiquantx.android.PythonEngineController$stop$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PythonEngineController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.PythonEngineController$stop$2", f = "PythonEngineController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C04192 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        int label;

        C04192(Continuation<? super C04192> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04192(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C04192) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    return PythonEngineController.INSTANCE.stopBlocking();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object stop(Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04192(null), continuation);
    }

    /* JADX INFO: renamed from: com.aiquantx.android.PythonEngineController$setPaused$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PythonEngineController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.PythonEngineController$setPaused$2", f = "PythonEngineController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C04122 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ boolean $paused;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04122(boolean z, Continuation<? super C04122> continuation) {
            super(2, continuation);
            this.$paused = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04122(this.$paused, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C04122) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    return PythonEngineController.INSTANCE.bridge().callAttr("set_paused", Boxing.boxBoolean(this.$paused)).toString();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final String stopBlocking() {
        String string = bridge().callAttr("stop_engine", new Object[0]).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object setPaused(boolean paused, Continuation<? super String> continuation) {
        C04111 c04111;
        Object objWithContext;
        if (continuation instanceof C04111) {
            c04111 = (C04111) continuation;
            if ((c04111.label & Integer.MIN_VALUE) != 0) {
                c04111.label -= Integer.MIN_VALUE;
            } else {
                c04111 = new C04111(continuation);
            }
        } else {
            c04111 = new C04111(continuation);
        }
        Object $result = c04111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04111.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineDispatcher io = Dispatchers.getIO();
                C04122 c04122 = new C04122(paused, null);
                c04111.Z$0 = paused;
                c04111.label = 1;
                objWithContext = BuildersKt.withContext(io, c04122, c04111);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                boolean paused2 = c04111.Z$0;
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    /* JADX INFO: renamed from: com.aiquantx.android.PythonEngineController$snapshot$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PythonEngineController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.PythonEngineController$snapshot$2", f = "PythonEngineController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C04142 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        int label;

        C04142(Continuation<? super C04142> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04142(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C04142) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    return PythonEngineController.INSTANCE.bridge().callAttr("get_snapshot", new Object[0]).toString();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object snapshot(Continuation<? super String> continuation) {
        C04131 c04131;
        Object objWithContext;
        if (continuation instanceof C04131) {
            c04131 = (C04131) continuation;
            if ((c04131.label & Integer.MIN_VALUE) != 0) {
                c04131.label -= Integer.MIN_VALUE;
            } else {
                c04131 = new C04131(continuation);
            }
        } else {
            c04131 = new C04131(continuation);
        }
        Object $result = c04131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04131.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineDispatcher io = Dispatchers.getIO();
                C04142 c04142 = new C04142(null);
                c04131.label = 1;
                objWithContext = BuildersKt.withContext(io, c04142, c04131);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    /* JADX INFO: renamed from: com.aiquantx.android.PythonEngineController$status$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PythonEngineController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.PythonEngineController$status$2", f = "PythonEngineController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C04182 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        int label;

        C04182(Continuation<? super C04182> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04182(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C04182) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    return PythonEngineController.INSTANCE.bridge().callAttr("get_engine_status", new Object[0]).toString();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object status(Continuation<? super String> continuation) {
        C04171 c04171;
        Object objWithContext;
        if (continuation instanceof C04171) {
            c04171 = (C04171) continuation;
            if ((c04171.label & Integer.MIN_VALUE) != 0) {
                c04171.label -= Integer.MIN_VALUE;
            } else {
                c04171 = new C04171(continuation);
            }
        } else {
            c04171 = new C04171(continuation);
        }
        Object $result = c04171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04171.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineDispatcher io = Dispatchers.getIO();
                C04182 c04182 = new C04182(null);
                c04171.label = 1;
                objWithContext = BuildersKt.withContext(io, c04182, c04171);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    /* JADX INFO: renamed from: com.aiquantx.android.PythonEngineController$configureTelegram$2, reason: invalid class name */
    /* JADX INFO: compiled from: PythonEngineController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.PythonEngineController$configureTelegram$2", f = "PythonEngineController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $chatId;
        final /* synthetic */ String $token;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$token = str;
            this.$chatId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$token, this.$chatId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    return PythonEngineController.INSTANCE.bridge().callAttr("configure_telegram", this.$token, this.$chatId).toString();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object configureTelegram(String token, String chatId, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objWithContext;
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
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineDispatcher io = Dispatchers.getIO();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(token, chatId, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(token);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(chatId);
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(io, anonymousClass2, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    /* JADX INFO: renamed from: com.aiquantx.android.PythonEngineController$testTelegram$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PythonEngineController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.android.PythonEngineController$testTelegram$2", f = "PythonEngineController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C04212 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        int label;

        C04212(Continuation<? super C04212> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04212(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C04212) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    return PythonEngineController.INSTANCE.bridge().callAttr("test_telegram", new Object[0]).toString();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object testTelegram(Continuation<? super String> continuation) {
        C04201 c04201;
        Object objWithContext;
        if (continuation instanceof C04201) {
            c04201 = (C04201) continuation;
            if ((c04201.label & Integer.MIN_VALUE) != 0) {
                c04201.label -= Integer.MIN_VALUE;
            } else {
                c04201 = new C04201(continuation);
            }
        } else {
            c04201 = new C04201(continuation);
        }
        Object $result = c04201.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04201.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineDispatcher io = Dispatchers.getIO();
                C04212 c04212 = new C04212(null);
                c04201.label = 1;
                objWithContext = BuildersKt.withContext(io, c04212, c04201);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    public final String dashboardApiBlocking(String path, String method) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(method, "method");
        String string = bridge().callAttr("dashboard_api", path, method).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
