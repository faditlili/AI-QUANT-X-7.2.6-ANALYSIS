package com.aiquantx.modelmanager;

import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.core.LocalModelRuntime;
import com.aiquantx.core.ModelDescriptor;
import com.aiquantx.core.ModelId;
import com.aiquantx.core.ModelState;
import com.aiquantx.core.RuntimeMetrics;
import com.aiquantx.core.RuntimeResult;
import java.io.File;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: ModelSessionController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 @2\u00020\u0001:\u0002?@B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010#\u001a\u00020\tJ\u0006\u0010$\u001a\u00020%J\u000e\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\bJ\u000e\u0010(\u001a\u00020%2\u0006\u0010'\u001a\u00020\bJ \u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010.J \u0010/\u001a\u00020*2\u0006\u00100\u001a\u00020\b2\b\b\u0002\u00101\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u00102J4\u00103\u001a\u00020*2\u0006\u00100\u001a\u00020\b2\b\b\u0002\u00101\u001a\u00020\u00162\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020%05H\u0086@¢\u0006\u0002\u00106J(\u00107\u001a\u00020*2\u0006\u00100\u001a\u00020\b2\b\b\u0002\u00101\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\bH\u0086@¢\u0006\u0002\u00108JJ\u00109\u001a\u00020*2\u0006\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\t2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u00104\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020%\u0018\u000105H\u0082@¢\u0006\u0002\u0010<J\u000e\u0010=\u001a\u00020*H\u0086@¢\u0006\u0002\u0010>R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000RN\u0010\u0018\u001aB\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\b0\b\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\t0\t \u001a* \u0012\f\u0012\n \u001a*\u0004\u0018\u00010\b0\b\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\t0\t\u0018\u00010\u00190\u0019X\u0082\u0004¢\u0006\u0002\n\u0000RN\u0010\u001b\u001aB\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\b0\b\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\t0\t \u001a* \u0012\f\u0012\n \u001a*\u0004\u0018\u00010\b0\b\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\t0\t\u0018\u00010\u00190\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006A"}, d2 = {"Lcom/aiquantx/modelmanager/ModelSessionController;", "", "runtime", "Lcom/aiquantx/core/LocalModelRuntime;", "modelDirectory", "Ljava/io/File;", "verifier", "Lkotlin/Function2;", "", "", "<init>", "(Lcom/aiquantx/core/LocalModelRuntime;Ljava/io/File;Lkotlin/jvm/functions/Function2;)V", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "cancelGate", "schedulerGate", "cancelEpoch", "Ljava/util/concurrent/atomic/AtomicLong;", "exclusiveOperations", "Ljava/util/concurrent/atomic/AtomicInteger;", "interactiveWaiters", "activePriority", "", "activeBackgroundRequestId", "pendingBackgroundRequests", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", "cancelledBackgroundRequests", "mutableState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/aiquantx/modelmanager/ModelSessionController$Snapshot;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "isRuntimeLoaded", "cancelGeneration", "", "registerBackgroundRequest", "requestId", "cancelBackgroundGeneration", "load", "Lcom/aiquantx/core/RuntimeResult;", "model", "Lcom/aiquantx/core/ModelDescriptor;", "contextTokens", "(Lcom/aiquantx/core/ModelDescriptor;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generate", "prompt", "maxTokens", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateStream", "onToken", "Lkotlin/Function1;", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateBackground", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateInternal", "background", "backgroundRequestId", "(Ljava/lang/String;IZLjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Snapshot", "Companion", "model-manager"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ModelSessionController {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int PRIORITY_BACKGROUND = 2;

    @Deprecated
    public static final int PRIORITY_IDLE = 0;

    @Deprecated
    public static final int PRIORITY_INTERACTIVE = 1;

    @Deprecated
    public static final int PRIORITY_PREEMPTING = 3;
    private volatile String activeBackgroundRequestId;
    private volatile int activePriority;
    private final AtomicLong cancelEpoch;
    private final Object cancelGate;
    private final ConcurrentHashMap.KeySetView<String, Boolean> cancelledBackgroundRequests;
    private final AtomicInteger exclusiveOperations;
    private final AtomicInteger interactiveWaiters;
    private final File modelDirectory;
    private final MutableStateFlow<Snapshot> mutableState;
    private final Mutex mutex;
    private final ConcurrentHashMap.KeySetView<String, Boolean> pendingBackgroundRequests;
    private final LocalModelRuntime runtime;
    private final Object schedulerGate;
    private final StateFlow<Snapshot> state;
    private final Function2<File, String, Boolean> verifier;

    /* JADX INFO: renamed from: com.aiquantx.modelmanager.ModelSessionController$generateBackground$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSessionController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.modelmanager.ModelSessionController", f = "ModelSessionController.kt", i = {0, 0, 0}, l = {ComposerKt.providerKey}, m = "generateBackground", n = {"prompt", "requestId", "maxTokens"}, s = {"L$0", "L$1", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return ModelSessionController.this.generateBackground(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.modelmanager.ModelSessionController$generateInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSessionController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.modelmanager.ModelSessionController", f = "ModelSessionController.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {402, 303, 304}, m = "generateInternal", n = {"prompt", "backgroundRequestId", "onToken", "waiterRegistered", "$this$withLock_u24default$iv", "maxTokens", "background", "requestEpoch", "$i$f$withLock", "prompt", "backgroundRequestId", "onToken", "waiterRegistered", "$this$withLock_u24default$iv", "maxTokens", "background", "requestEpoch", "$i$f$withLock", "$i$a$-withLock$default-ModelSessionController$generateInternal$3", "admission", "startedAt", "prompt", "backgroundRequestId", "onToken", "waiterRegistered", "$this$withLock_u24default$iv", "maxTokens", "background", "requestEpoch", "$i$f$withLock", "$i$a$-withLock$default-ModelSessionController$generateInternal$3", "admission", "startedAt"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "Z$0", "J$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "Z$0", "J$0", "I$1", "I$2", "I$3", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "Z$0", "J$0", "I$1", "I$2", "I$3", "J$1"})
    static final class C04301 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C04301(Continuation<? super C04301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelSessionController.this.generateInternal(null, 0, false, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.modelmanager.ModelSessionController$load$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSessionController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.modelmanager.ModelSessionController", f = "ModelSessionController.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, l = {403, 134, 144, 153}, m = "load", n = {"model", "$this$withLock_u24default$iv", "contextTokens", "$i$f$withLock", "model", "$this$withLock_u24default$iv", "file", "root", "contextTokens", "$i$f$withLock", "$i$a$-withLock$default-ModelSessionController$load$3", "model", "$this$withLock_u24default$iv", "file", "root", "contextTokens", "$i$f$withLock", "$i$a$-withLock$default-ModelSessionController$load$3", "digestMatches", "model", "$this$withLock_u24default$iv", "file", "root", "contextTokens", "$i$f$withLock", "$i$a$-withLock$default-ModelSessionController$load$3", "digestMatches"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "Z$0"})
    static final class C04311 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C04311(Continuation<? super C04311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelSessionController.this.load(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.modelmanager.ModelSessionController$stop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSessionController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.modelmanager.ModelSessionController", f = "ModelSessionController.kt", i = {0, 0, 1, 1, 1, 1}, l = {402, 378}, m = "stop", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "current", "$i$f$withLock", "$i$a$-withLock$default-ModelSessionController$stop$2"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0", "I$1"})
    static final class C04321 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C04321(Continuation<? super C04321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelSessionController.this.stop(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ModelSessionController(LocalModelRuntime runtime, File modelDirectory, Function2<? super File, ? super String, Boolean> verifier) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(modelDirectory, "modelDirectory");
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        this.runtime = runtime;
        this.modelDirectory = modelDirectory;
        this.verifier = verifier;
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        this.cancelGate = new Object();
        this.schedulerGate = new Object();
        this.cancelEpoch = new AtomicLong(0L);
        this.exclusiveOperations = new AtomicInteger(0);
        this.interactiveWaiters = new AtomicInteger(0);
        this.pendingBackgroundRequests = ConcurrentHashMap.newKeySet();
        this.cancelledBackgroundRequests = ConcurrentHashMap.newKeySet();
        this.mutableState = StateFlowKt.MutableStateFlow(new Snapshot(null, null, null, null, 15, null));
        this.state = FlowKt.asStateFlow(this.mutableState);
    }

    public /* synthetic */ ModelSessionController(LocalModelRuntime localModelRuntime, File file, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(localModelRuntime, file, (i & 4) != 0 ? new Function2() { // from class: com.aiquantx.modelmanager.ModelSessionController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(ModelSessionController._init_$lambda$0((File) obj, (String) obj2));
            }
        } : function2);
    }

    static final boolean _init_$lambda$0(File file, String expected) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(expected, "expected");
        return file.length() == ModelCatalog.INSTANCE.expectedSizeForSha(expected) && ModelCatalog.INSTANCE.expectedSizeForSha(expected) > 0 && ModelFileVerifier.INSTANCE.matches(file, expected);
    }

    /* JADX INFO: compiled from: ModelSessionController.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/aiquantx/modelmanager/ModelSessionController$Snapshot;", "", "state", "Lcom/aiquantx/core/ModelState;", "modelId", "Lcom/aiquantx/core/ModelId;", "message", "", "metrics", "Lcom/aiquantx/core/RuntimeMetrics;", "<init>", "(Lcom/aiquantx/core/ModelState;Lcom/aiquantx/core/ModelId;Ljava/lang/String;Lcom/aiquantx/core/RuntimeMetrics;)V", "getState", "()Lcom/aiquantx/core/ModelState;", "getModelId", "()Lcom/aiquantx/core/ModelId;", "getMessage", "()Ljava/lang/String;", "getMetrics", "()Lcom/aiquantx/core/RuntimeMetrics;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "model-manager"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final /* data */ class Snapshot {
        private final String message;
        private final RuntimeMetrics metrics;
        private final ModelId modelId;
        private final ModelState state;

        public Snapshot() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ Snapshot copy$default(Snapshot snapshot, ModelState modelState, ModelId modelId, String str, RuntimeMetrics runtimeMetrics, int i, Object obj) {
            if ((i & 1) != 0) {
                modelState = snapshot.state;
            }
            if ((i & 2) != 0) {
                modelId = snapshot.modelId;
            }
            if ((i & 4) != 0) {
                str = snapshot.message;
            }
            if ((i & 8) != 0) {
                runtimeMetrics = snapshot.metrics;
            }
            return snapshot.copy(modelState, modelId, str, runtimeMetrics);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ModelState getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ModelId getModelId() {
            return this.modelId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final RuntimeMetrics getMetrics() {
            return this.metrics;
        }

        public final Snapshot copy(ModelState state, ModelId modelId, String message, RuntimeMetrics metrics) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new Snapshot(state, modelId, message, metrics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Snapshot)) {
                return false;
            }
            Snapshot snapshot = (Snapshot) other;
            return this.state == snapshot.state && this.modelId == snapshot.modelId && Intrinsics.areEqual(this.message, snapshot.message) && Intrinsics.areEqual(this.metrics, snapshot.metrics);
        }

        public int hashCode() {
            return (((((this.state.hashCode() * 31) + (this.modelId == null ? 0 : this.modelId.hashCode())) * 31) + (this.message == null ? 0 : this.message.hashCode())) * 31) + (this.metrics != null ? this.metrics.hashCode() : 0);
        }

        public String toString() {
            return "Snapshot(state=" + this.state + ", modelId=" + this.modelId + ", message=" + this.message + ", metrics=" + this.metrics + ")";
        }

        public Snapshot(ModelState state, ModelId modelId, String message, RuntimeMetrics metrics) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
            this.modelId = modelId;
            this.message = message;
            this.metrics = metrics;
        }

        public /* synthetic */ Snapshot(ModelState modelState, ModelId modelId, String str, RuntimeMetrics runtimeMetrics, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? ModelState.NOT_INSTALLED : modelState, (i & 2) != 0 ? null : modelId, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : runtimeMetrics);
        }

        public final ModelState getState() {
            return this.state;
        }

        public final ModelId getModelId() {
            return this.modelId;
        }

        public final String getMessage() {
            return this.message;
        }

        public final RuntimeMetrics getMetrics() {
            return this.metrics;
        }
    }

    /* JADX INFO: compiled from: ModelSessionController.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/aiquantx/modelmanager/ModelSessionController$Companion;", "", "<init>", "()V", "PRIORITY_IDLE", "", "PRIORITY_INTERACTIVE", "PRIORITY_BACKGROUND", "PRIORITY_PREEMPTING", "model-manager"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final StateFlow<Snapshot> getState() {
        return this.state;
    }

    public final boolean isRuntimeLoaded() {
        try {
            return this.runtime.isLoaded();
        } catch (Exception e) {
            return false;
        } catch (LinkageError e2) {
            return false;
        }
    }

    public final void cancelGeneration() {
        synchronized (this.cancelGate) {
            this.cancelEpoch.incrementAndGet();
            try {
                this.runtime.cancelGeneration();
            } catch (Exception e) {
            } catch (LinkageError e2) {
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean registerBackgroundRequest(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (StringsKt.isBlank(requestId) || requestId.length() > 96) {
            return false;
        }
        return this.pendingBackgroundRequests.add(requestId);
    }

    public final void cancelBackgroundGeneration(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (StringsKt.isBlank(requestId) || !this.pendingBackgroundRequests.contains(requestId)) {
            return;
        }
        this.cancelledBackgroundRequests.add(requestId);
        synchronized (this.schedulerGate) {
            if (this.activePriority == 2 && Intrinsics.areEqual(this.activeBackgroundRequestId, requestId)) {
                this.activePriority = 3;
                cancelGeneration();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Object load$default(ModelSessionController modelSessionController, ModelDescriptor modelDescriptor, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2048;
        }
        return modelSessionController.load(modelDescriptor, i, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02c8 A[Catch: all -> 0x0472, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x0472, blocks: (B:94:0x028e, B:101:0x02c8), top: B:213:0x028e }] */
    /* JADX WARN: Code duplicated, block: B:103:0x02d0 A[Catch: all -> 0x02c2, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x02c2, blocks: (B:97:0x0297, B:103:0x02d0), top: B:201:0x0295 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x030e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x030f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0316 A[Catch: all -> 0x0351, TRY_LEAVE, TryCatch #8 {all -> 0x0351, blocks: (B:107:0x0310, B:109:0x0316), top: B:211:0x0310 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x034e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0358  */
    /* JADX WARN: Code duplicated, block: B:123:0x039e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:133:0x03ba A[Catch: all -> 0x045c, TryCatch #16 {all -> 0x045c, blocks: (B:131:0x03b4, B:133:0x03ba, B:135:0x03c2), top: B:220:0x03b4 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x03c2 A[Catch: all -> 0x045c, TRY_LEAVE, TryCatch #16 {all -> 0x045c, blocks: (B:131:0x03b4, B:133:0x03ba, B:135:0x03c2), top: B:220:0x03b4 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x03f1 A[Catch: all -> 0x0455, TryCatch #13 {all -> 0x0455, blocks: (B:141:0x03d6, B:150:0x0443, B:146:0x03f1, B:147:0x041f, B:149:0x0429, B:151:0x044f, B:152:0x0454), top: B:217:0x03b8 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x041f A[Catch: all -> 0x0455, TryCatch #13 {all -> 0x0455, blocks: (B:141:0x03d6, B:150:0x0443, B:146:0x03f1, B:147:0x041f, B:149:0x0429, B:151:0x044f, B:152:0x0454), top: B:217:0x03b8 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0429 A[Catch: all -> 0x0455, TryCatch #13 {all -> 0x0455, blocks: (B:141:0x03d6, B:150:0x0443, B:146:0x03f1, B:147:0x041f, B:149:0x0429, B:151:0x044f, B:152:0x0454), top: B:217:0x03b8 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x044f A[Catch: all -> 0x0455, TryCatch #13 {all -> 0x0455, blocks: (B:141:0x03d6, B:150:0x0443, B:146:0x03f1, B:147:0x041f, B:149:0x0429, B:151:0x044f, B:152:0x0454), top: B:217:0x03b8 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x04af  */
    /* JADX WARN: Code duplicated, block: B:179:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:197:0x018b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0179 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0193 A[Catch: all -> 0x01e0, TryCatch #0 {all -> 0x01e0, blocks: (B:67:0x018b, B:69:0x0193, B:71:0x01c4, B:72:0x01d7), top: B:197:0x018b }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01c4 A[Catch: all -> 0x01e0, TryCatch #0 {all -> 0x01e0, blocks: (B:67:0x018b, B:69:0x0193, B:71:0x01c4, B:72:0x01d7), top: B:197:0x018b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0297 A[Catch: all -> 0x02c2, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x02c2, blocks: (B:97:0x0297, B:103:0x02d0), top: B:201:0x0295 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r7v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v39 */
    public final Object load(ModelDescriptor modelDescriptor, int i, Continuation<? super RuntimeResult> continuation) throws Throwable {
        C04311 c04311;
        RuntimeResult.Failure failure;
        Object obj;
        ?? r7;
        RuntimeResult.Success failure2;
        ?? r9;
        ModelDescriptor modelDescriptor2;
        int i2;
        Snapshot snapshot;
        int i3;
        Mutex mutex;
        RuntimeMetrics metrics;
        Object objWithContext;
        File file;
        int i4;
        File file2;
        boolean zBooleanValue;
        int i5;
        Object objStop;
        int i6;
        ?? r13;
        Object objLoad;
        RuntimeResult runtimeResult;
        ModelDescriptor modelDescriptor3 = modelDescriptor;
        int i7 = i;
        if (continuation instanceof C04311) {
            c04311 = (C04311) continuation;
            if ((c04311.label & Integer.MIN_VALUE) != 0) {
                c04311.label -= Integer.MIN_VALUE;
            } else {
                c04311 = new C04311(continuation);
            }
        } else {
            c04311 = new C04311(continuation);
        }
        C04311 c04312 = c04311;
        Object obj2 = c04312.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r10 = "[0-9a-fA-F]{64}";
        Object obj3 = "Model descriptor is not in the pinned local catalog";
        ?? r14 = "MODEL_DESCRIPTOR_UNTRUSTED";
        boolean z = false;
        try {
            try {
                try {
                    try {
                        try {
                            switch (c04312.label) {
                                case 0:
                                    ResultKt.throwOnFailure(obj2);
                                    if (!(512 <= i7 && i7 < 2049)) {
                                        throw new IllegalArgumentException("Context must be between 512 and 2048 tokens".toString());
                                    }
                                    if (Intrinsics.areEqual(ModelCatalog.INSTANCE.byId(modelDescriptor3.getId()), modelDescriptor3) && modelDescriptor3.getExpectedSizeBytes() > 0) {
                                        if (new Regex("[0-9a-fA-F]{64}").matches(modelDescriptor3.getExpectedSha256())) {
                                            if (this.mutableState.getValue().getModelId() == modelDescriptor3.getId() && isRuntimeLoaded()) {
                                                RuntimeMetrics metrics2 = this.mutableState.getValue().getMetrics();
                                                if (metrics2 == null) {
                                                    metrics2 = new RuntimeMetrics(null, null, null, null, 15, null);
                                                }
                                                return new RuntimeResult.Success("Model already resident; existing runtime reused", metrics2);
                                            }
                                            this.exclusiveOperations.incrementAndGet();
                                            cancelGeneration();
                                            try {
                                                Mutex mutex2 = this.mutex;
                                                obj = null;
                                                i3 = 0;
                                                c04312.L$0 = modelDescriptor3;
                                                c04312.L$1 = mutex2;
                                                c04312.I$0 = i7;
                                                c04312.I$1 = 0;
                                                c04312.label = 1;
                                                Object objLock = mutex2.lock(null, c04312);
                                                mutex = mutex2;
                                                if (objLock == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                if (512 <= i7 && i7 < 2049) {
                                                    z = true;
                                                }
                                                try {
                                                    if (z) {
                                                        throw new IllegalArgumentException("Context must be between 512 and 2048 tokens".toString());
                                                    }
                                                    try {
                                                        if (this.mutableState.getValue().getModelId() == modelDescriptor3.getId()) {
                                                            try {
                                                                if (this.runtime.isLoaded()) {
                                                                    this.mutableState.setValue(Snapshot.copy$default(this.mutableState.getValue(), ModelState.RUNNING, null, "النموذج يعمل محلياً؛ أُعيد استخدام النسخة المحمّلة", null, 10, null));
                                                                    metrics = this.mutableState.getValue().getMetrics();
                                                                    if (metrics == null) {
                                                                        metrics = new RuntimeMetrics(null, null, null, null, 15, null);
                                                                    }
                                                                    failure2 = new RuntimeResult.Success("Model already resident; existing runtime reused", metrics);
                                                                    r7 = mutex;
                                                                }
                                                                r7.unlock(obj);
                                                                this.exclusiveOperations.decrementAndGet();
                                                                return failure2;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                r14 = mutex;
                                                                obj3 = obj;
                                                            }
                                                        }
                                                        if (Intrinsics.areEqual(ModelCatalog.INSTANCE.byId(modelDescriptor3.getId()), modelDescriptor3) && modelDescriptor3.getExpectedSizeBytes() > 0) {
                                                            if (new Regex("[0-9a-fA-F]{64}").matches(modelDescriptor3.getExpectedSha256())) {
                                                                File canonicalFile = new File(this.modelDirectory, modelDescriptor3.getFileName()).getCanonicalFile();
                                                                File canonicalFile2 = this.modelDirectory.getCanonicalFile();
                                                                if (!Intrinsics.areEqual(canonicalFile.getParentFile(), canonicalFile2)) {
                                                                    throw new IllegalArgumentException("Model path must be directly inside the model directory".toString());
                                                                }
                                                                if (canonicalFile.isFile() && canonicalFile.canRead()) {
                                                                    this.mutableState.setValue(new Snapshot(ModelState.VERIFYING, modelDescriptor3.getId(), "التحقق من سلامة الملف", null, 8, null));
                                                                    CoroutineDispatcher io = Dispatchers.getIO();
                                                                    ModelSessionController$load$3$digestMatches$1 modelSessionController$load$3$digestMatches$1 = new ModelSessionController$load$3$digestMatches$1(this, canonicalFile, modelDescriptor3, null);
                                                                    c04312.L$0 = modelDescriptor3;
                                                                    c04312.L$1 = mutex;
                                                                    c04312.L$2 = canonicalFile;
                                                                    c04312.L$3 = SpillingKt.nullOutSpilledVariable(canonicalFile2);
                                                                    c04312.I$0 = i7;
                                                                    c04312.I$1 = i3;
                                                                    c04312.I$2 = 0;
                                                                    c04312.label = 2;
                                                                    objWithContext = BuildersKt.withContext(io, modelSessionController$load$3$digestMatches$1, c04312);
                                                                    if (objWithContext == coroutine_suspended) {
                                                                        return coroutine_suspended;
                                                                    }
                                                                    file = canonicalFile2;
                                                                    i4 = 0;
                                                                    r14 = mutex;
                                                                    obj3 = obj;
                                                                    file2 = canonicalFile;
                                                                    try {
                                                                        zBooleanValue = ((Boolean) objWithContext).booleanValue();
                                                                        try {
                                                                            if (zBooleanValue) {
                                                                                if (this.runtime.isLoaded()) {
                                                                                    this.mutableState.setValue(Snapshot.copy$default(this.mutableState.getValue(), ModelState.STOPPING, null, "إيقاف النموذج السابق", null, 10, null));
                                                                                    LocalModelRuntime localModelRuntime = this.runtime;
                                                                                    c04312.L$0 = modelDescriptor3;
                                                                                    c04312.L$1 = r14;
                                                                                    c04312.L$2 = file2;
                                                                                    c04312.L$3 = SpillingKt.nullOutSpilledVariable(file);
                                                                                    c04312.I$0 = i7;
                                                                                    c04312.I$1 = i3;
                                                                                    c04312.I$2 = i4;
                                                                                    c04312.Z$0 = zBooleanValue;
                                                                                    c04312.label = 3;
                                                                                    objStop = localModelRuntime.stop(c04312);
                                                                                    if (objStop == coroutine_suspended) {
                                                                                        return coroutine_suspended;
                                                                                    }
                                                                                    i6 = i3;
                                                                                    r14 = r14;
                                                                                    try {
                                                                                        runtimeResult = (RuntimeResult) objStop;
                                                                                        if (runtimeResult instanceof RuntimeResult.Failure) {
                                                                                            try {
                                                                                                this.mutableState.setValue(new Snapshot(ModelState.ERROR, this.mutableState.getValue().getModelId(), ((RuntimeResult.Failure) runtimeResult).getMessage(), null, 8, null));
                                                                                                failure2 = runtimeResult;
                                                                                                obj = obj3;
                                                                                                r7 = r14;
                                                                                            } catch (Throwable th2) {
                                                                                                th = th2;
                                                                                            }
                                                                                        } else {
                                                                                            modelDescriptor = modelDescriptor3;
                                                                                            i5 = i6;
                                                                                            r13 = r14;
                                                                                        }
                                                                                    } catch (Throwable th3) {
                                                                                        th = th3;
                                                                                    }
                                                                                } else {
                                                                                    i5 = i3;
                                                                                    r13 = r14;
                                                                                }
                                                                                this.mutableState.setValue(new Snapshot(ModelState.LOADING, modelDescriptor3.getId(), "تحميل النموذج في الذاكرة", null, 8, null));
                                                                                try {
                                                                                    LocalModelRuntime localModelRuntime2 = this.runtime;
                                                                                    String absolutePath = file2.getAbsolutePath();
                                                                                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                                                                    c04312.L$0 = modelDescriptor3;
                                                                                    c04312.L$1 = r13;
                                                                                    c04312.L$2 = SpillingKt.nullOutSpilledVariable(file2);
                                                                                    c04312.L$3 = SpillingKt.nullOutSpilledVariable(file);
                                                                                    c04312.I$0 = i7;
                                                                                    c04312.I$1 = i5;
                                                                                    c04312.I$2 = i4;
                                                                                    c04312.Z$0 = zBooleanValue;
                                                                                    c04312.label = 4;
                                                                                    objLoad = localModelRuntime2.load(modelDescriptor3, absolutePath, i7, c04312);
                                                                                    r10 = i5;
                                                                                    r14 = r13;
                                                                                    if (objLoad == coroutine_suspended) {
                                                                                        return coroutine_suspended;
                                                                                    }
                                                                                    failure = (RuntimeResult) objLoad;
                                                                                    r9 = r10;
                                                                                    r14 = r14;
                                                                                    failure2 = failure;
                                                                                    try {
                                                                                        MutableStateFlow<Snapshot> mutableStateFlow = this.mutableState;
                                                                                        try {
                                                                                            if (failure2 instanceof RuntimeResult.Success) {
                                                                                                modelDescriptor2 = modelDescriptor3;
                                                                                                i2 = i7;
                                                                                                if (failure2 instanceof RuntimeResult.Failure) {
                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                }
                                                                                                snapshot = new Snapshot(ModelState.ERROR, modelDescriptor2.getId(), ((RuntimeResult.Failure) failure2).getMessage(), null, 8, null);
                                                                                            } else if (this.runtime.isLoaded()) {
                                                                                                modelDescriptor2 = modelDescriptor3;
                                                                                                try {
                                                                                                    i2 = i7;
                                                                                                    try {
                                                                                                        snapshot = new Snapshot(ModelState.RUNNING, modelDescriptor2.getId(), "النموذج يعمل محلياً", ((RuntimeResult.Success) failure2).getMetrics());
                                                                                                    } catch (Throwable th4) {
                                                                                                        th = th4;
                                                                                                    }
                                                                                                } catch (Throwable th5) {
                                                                                                    th = th5;
                                                                                                }
                                                                                            } else {
                                                                                                new Snapshot(ModelState.ERROR, modelDescriptor3.getId(), "أبلغ المحرك عن نجاح التحميل لكنه لا يؤكد وجود نموذج محمّل", null, 8, null);
                                                                                                failure2 = new RuntimeResult.Failure("RUNTIME_STATE_MISMATCH", "Runtime reported successful load but isLoaded() is false");
                                                                                                obj = obj3;
                                                                                                r7 = r14;
                                                                                            }
                                                                                            mutableStateFlow.setValue(snapshot);
                                                                                            obj = obj3;
                                                                                            r7 = r14;
                                                                                        } catch (Throwable th6) {
                                                                                            th = th6;
                                                                                        }
                                                                                    } catch (Throwable th7) {
                                                                                        th = th7;
                                                                                    }
                                                                                } catch (CancellationException e) {
                                                                                    e = e;
                                                                                    r14 = r13;
                                                                                    try {
                                                                                        throw e;
                                                                                    } catch (Throwable th8) {
                                                                                        th = th8;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                this.mutableState.setValue(new Snapshot(ModelState.ERROR, modelDescriptor3.getId(), "فشل التحقق من SHA-256 أو حجم الملف", null, 8, null));
                                                                                failure2 = new RuntimeResult.Failure("MODEL_CHECKSUM_MISMATCH", "Model size or SHA-256 does not match the pinned Qwen file");
                                                                                obj = obj3;
                                                                                r7 = r14;
                                                                            }
                                                                        } catch (Throwable th9) {
                                                                            th = th9;
                                                                        }
                                                                    } catch (Throwable th10) {
                                                                        th = th10;
                                                                    }
                                                                } else {
                                                                    this.mutableState.setValue(new Snapshot(ModelState.NOT_INSTALLED, modelDescriptor3.getId(), "ملف النموذج غير موجود أو غير قابل للقراءة", null, 8, null));
                                                                    failure2 = new RuntimeResult.Failure("MODEL_MISSING", "Model file is missing or unreadable");
                                                                    r7 = mutex;
                                                                }
                                                                r14.unlock(obj3);
                                                                throw th;
                                                            }
                                                            r7.unlock(obj);
                                                            this.exclusiveOperations.decrementAndGet();
                                                            return failure2;
                                                        }
                                                        this.mutableState.setValue(new Snapshot(ModelState.ERROR, modelDescriptor3.getId(), "تعريف النموذج أو بصمته غير معتمد", null, 8, null));
                                                        failure2 = new RuntimeResult.Failure("MODEL_DESCRIPTOR_UNTRUSTED", "Model descriptor is not in the pinned local catalog");
                                                        r7 = mutex;
                                                        r7.unlock(obj);
                                                        this.exclusiveOperations.decrementAndGet();
                                                        return failure2;
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        r14 = mutex;
                                                        obj3 = obj;
                                                    }
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    r14 = mutex;
                                                    obj3 = obj;
                                                }
                                            } catch (Throwable th13) {
                                                th = th13;
                                                this.exclusiveOperations.decrementAndGet();
                                                throw th;
                                            }
                                        }
                                    }
                                    return new RuntimeResult.Failure("MODEL_DESCRIPTOR_UNTRUSTED", "Model descriptor is not in the pinned local catalog");
                                case 1:
                                    int i8 = c04312.I$1;
                                    i7 = c04312.I$0;
                                    Mutex mutex3 = (Mutex) c04312.L$1;
                                    modelDescriptor3 = (ModelDescriptor) c04312.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj2);
                                        i3 = i8;
                                        mutex = mutex3;
                                        obj = null;
                                        if (512 <= i7) {
                                            z = true;
                                        }
                                        if (z) {
                                            throw new IllegalArgumentException("Context must be between 512 and 2048 tokens".toString());
                                        }
                                        if (this.mutableState.getValue().getModelId() == modelDescriptor3.getId()) {
                                            if (this.runtime.isLoaded()) {
                                                this.mutableState.setValue(Snapshot.copy$default(this.mutableState.getValue(), ModelState.RUNNING, null, "النموذج يعمل محلياً؛ أُعيد استخدام النسخة المحمّلة", null, 10, null));
                                                metrics = this.mutableState.getValue().getMetrics();
                                                if (metrics == null) {
                                                    metrics = new RuntimeMetrics(null, null, null, null, 15, null);
                                                }
                                                failure2 = new RuntimeResult.Success("Model already resident; existing runtime reused", metrics);
                                                r7 = mutex;
                                            }
                                            r7.unlock(obj);
                                            this.exclusiveOperations.decrementAndGet();
                                            return failure2;
                                        }
                                        if (Intrinsics.areEqual(ModelCatalog.INSTANCE.byId(modelDescriptor3.getId()), modelDescriptor3)) {
                                            this.mutableState.setValue(new Snapshot(ModelState.ERROR, modelDescriptor3.getId(), "تعريف النموذج أو بصمته غير معتمد", null, 8, null));
                                            failure2 = new RuntimeResult.Failure("MODEL_DESCRIPTOR_UNTRUSTED", "Model descriptor is not in the pinned local catalog");
                                            r7 = mutex;
                                        } else {
                                            this.mutableState.setValue(new Snapshot(ModelState.ERROR, modelDescriptor3.getId(), "تعريف النموذج أو بصمته غير معتمد", null, 8, null));
                                            failure2 = new RuntimeResult.Failure("MODEL_DESCRIPTOR_UNTRUSTED", "Model descriptor is not in the pinned local catalog");
                                            r7 = mutex;
                                        }
                                        r7.unlock(obj);
                                        this.exclusiveOperations.decrementAndGet();
                                        return failure2;
                                    } catch (Throwable th14) {
                                        th = th14;
                                        this.exclusiveOperations.decrementAndGet();
                                        throw th;
                                    }
                                case 2:
                                    int i9 = c04312.I$2;
                                    int i10 = c04312.I$1;
                                    i7 = c04312.I$0;
                                    File file3 = (File) c04312.L$3;
                                    File file4 = (File) c04312.L$2;
                                    obj3 = null;
                                    Mutex mutex4 = (Mutex) c04312.L$1;
                                    modelDescriptor3 = (ModelDescriptor) c04312.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                    i3 = i10;
                                    file2 = file4;
                                    objWithContext = obj2;
                                    file = file3;
                                    i4 = i9;
                                    r14 = mutex4;
                                    zBooleanValue = ((Boolean) objWithContext).booleanValue();
                                    if (zBooleanValue) {
                                        this.mutableState.setValue(new Snapshot(ModelState.ERROR, modelDescriptor3.getId(), "فشل التحقق من SHA-256 أو حجم الملف", null, 8, null));
                                        failure2 = new RuntimeResult.Failure("MODEL_CHECKSUM_MISMATCH", "Model size or SHA-256 does not match the pinned Qwen file");
                                        obj = obj3;
                                        r7 = r14;
                                    } else {
                                        if (this.runtime.isLoaded()) {
                                            this.mutableState.setValue(Snapshot.copy$default(this.mutableState.getValue(), ModelState.STOPPING, null, "إيقاف النموذج السابق", null, 10, null));
                                            LocalModelRuntime localModelRuntime3 = this.runtime;
                                            c04312.L$0 = modelDescriptor3;
                                            c04312.L$1 = r14;
                                            c04312.L$2 = file2;
                                            c04312.L$3 = SpillingKt.nullOutSpilledVariable(file);
                                            c04312.I$0 = i7;
                                            c04312.I$1 = i3;
                                            c04312.I$2 = i4;
                                            c04312.Z$0 = zBooleanValue;
                                            c04312.label = 3;
                                            objStop = localModelRuntime3.stop(c04312);
                                            if (objStop == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            i6 = i3;
                                            r14 = r14;
                                            runtimeResult = (RuntimeResult) objStop;
                                            if (runtimeResult instanceof RuntimeResult.Failure) {
                                                this.mutableState.setValue(new Snapshot(ModelState.ERROR, this.mutableState.getValue().getModelId(), ((RuntimeResult.Failure) runtimeResult).getMessage(), null, 8, null));
                                                failure2 = runtimeResult;
                                                obj = obj3;
                                                r7 = r14;
                                            } else {
                                                modelDescriptor = modelDescriptor3;
                                                i5 = i6;
                                                r13 = r14;
                                            }
                                            r14.unlock(obj3);
                                            throw th;
                                        }
                                        i5 = i3;
                                        r13 = r14;
                                        this.mutableState.setValue(new Snapshot(ModelState.LOADING, modelDescriptor3.getId(), "تحميل النموذج في الذاكرة", null, 8, null));
                                        LocalModelRuntime localModelRuntime4 = this.runtime;
                                        String absolutePath2 = file2.getAbsolutePath();
                                        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                                        c04312.L$0 = modelDescriptor3;
                                        c04312.L$1 = r13;
                                        c04312.L$2 = SpillingKt.nullOutSpilledVariable(file2);
                                        c04312.L$3 = SpillingKt.nullOutSpilledVariable(file);
                                        c04312.I$0 = i7;
                                        c04312.I$1 = i5;
                                        c04312.I$2 = i4;
                                        c04312.Z$0 = zBooleanValue;
                                        c04312.label = 4;
                                        objLoad = localModelRuntime4.load(modelDescriptor3, absolutePath2, i7, c04312);
                                        r10 = i5;
                                        r14 = r13;
                                        if (objLoad == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        failure = (RuntimeResult) objLoad;
                                        r9 = r10;
                                        r14 = r14;
                                        failure2 = failure;
                                        MutableStateFlow<Snapshot> mutableStateFlow2 = this.mutableState;
                                        if (failure2 instanceof RuntimeResult.Success) {
                                            modelDescriptor2 = modelDescriptor3;
                                            i2 = i7;
                                            if (failure2 instanceof RuntimeResult.Failure) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            snapshot = new Snapshot(ModelState.ERROR, modelDescriptor2.getId(), ((RuntimeResult.Failure) failure2).getMessage(), null, 8, null);
                                        } else if (this.runtime.isLoaded()) {
                                            modelDescriptor2 = modelDescriptor3;
                                            i2 = i7;
                                            snapshot = new Snapshot(ModelState.RUNNING, modelDescriptor2.getId(), "النموذج يعمل محلياً", ((RuntimeResult.Success) failure2).getMetrics());
                                        } else {
                                            new Snapshot(ModelState.ERROR, modelDescriptor3.getId(), "أبلغ المحرك عن نجاح التحميل لكنه لا يؤكد وجود نموذج محمّل", null, 8, null);
                                            failure2 = new RuntimeResult.Failure("RUNTIME_STATE_MISMATCH", "Runtime reported successful load but isLoaded() is false");
                                            obj = obj3;
                                            r7 = r14;
                                        }
                                        mutableStateFlow2.setValue(snapshot);
                                        obj = obj3;
                                        r7 = r14;
                                    }
                                    r7.unlock(obj);
                                    this.exclusiveOperations.decrementAndGet();
                                    return failure2;
                                case 3:
                                    zBooleanValue = c04312.Z$0;
                                    i4 = c04312.I$2;
                                    int i11 = c04312.I$1;
                                    i7 = c04312.I$0;
                                    file = (File) c04312.L$3;
                                    file2 = (File) c04312.L$2;
                                    obj3 = null;
                                    Mutex mutex5 = (Mutex) c04312.L$1;
                                    modelDescriptor3 = (ModelDescriptor) c04312.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                    objStop = obj2;
                                    i6 = i11;
                                    r14 = mutex5;
                                    runtimeResult = (RuntimeResult) objStop;
                                    if (runtimeResult instanceof RuntimeResult.Failure) {
                                        this.mutableState.setValue(new Snapshot(ModelState.ERROR, this.mutableState.getValue().getModelId(), ((RuntimeResult.Failure) runtimeResult).getMessage(), null, 8, null));
                                        failure2 = runtimeResult;
                                        obj = obj3;
                                        r7 = r14;
                                        r7.unlock(obj);
                                        this.exclusiveOperations.decrementAndGet();
                                        return failure2;
                                    }
                                    modelDescriptor = modelDescriptor3;
                                    i5 = i6;
                                    r13 = r14;
                                    this.mutableState.setValue(new Snapshot(ModelState.LOADING, modelDescriptor3.getId(), "تحميل النموذج في الذاكرة", null, 8, null));
                                    LocalModelRuntime localModelRuntime5 = this.runtime;
                                    String absolutePath3 = file2.getAbsolutePath();
                                    Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                                    c04312.L$0 = modelDescriptor3;
                                    c04312.L$1 = r13;
                                    c04312.L$2 = SpillingKt.nullOutSpilledVariable(file2);
                                    c04312.L$3 = SpillingKt.nullOutSpilledVariable(file);
                                    c04312.I$0 = i7;
                                    c04312.I$1 = i5;
                                    c04312.I$2 = i4;
                                    c04312.Z$0 = zBooleanValue;
                                    c04312.label = 4;
                                    objLoad = localModelRuntime5.load(modelDescriptor3, absolutePath3, i7, c04312);
                                    r10 = i5;
                                    r14 = r13;
                                    if (objLoad == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    failure = (RuntimeResult) objLoad;
                                    r9 = r10;
                                    r14 = r14;
                                    failure2 = failure;
                                    MutableStateFlow<Snapshot> mutableStateFlow3 = this.mutableState;
                                    if (failure2 instanceof RuntimeResult.Success) {
                                        if (this.runtime.isLoaded()) {
                                            modelDescriptor2 = modelDescriptor3;
                                            i2 = i7;
                                            snapshot = new Snapshot(ModelState.RUNNING, modelDescriptor2.getId(), "النموذج يعمل محلياً", ((RuntimeResult.Success) failure2).getMetrics());
                                        } else {
                                            new Snapshot(ModelState.ERROR, modelDescriptor3.getId(), "أبلغ المحرك عن نجاح التحميل لكنه لا يؤكد وجود نموذج محمّل", null, 8, null);
                                            failure2 = new RuntimeResult.Failure("RUNTIME_STATE_MISMATCH", "Runtime reported successful load but isLoaded() is false");
                                            obj = obj3;
                                            r7 = r14;
                                        }
                                        r7.unlock(obj);
                                        this.exclusiveOperations.decrementAndGet();
                                        return failure2;
                                    }
                                    modelDescriptor2 = modelDescriptor3;
                                    i2 = i7;
                                    if (failure2 instanceof RuntimeResult.Failure) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    snapshot = new Snapshot(ModelState.ERROR, modelDescriptor2.getId(), ((RuntimeResult.Failure) failure2).getMessage(), null, 8, null);
                                    mutableStateFlow3.setValue(snapshot);
                                    obj = obj3;
                                    r7 = r14;
                                    r7.unlock(obj);
                                    this.exclusiveOperations.decrementAndGet();
                                    return failure2;
                                    r14.unlock(obj3);
                                    throw th;
                                case 4:
                                    boolean z2 = c04312.Z$0;
                                    int i12 = c04312.I$2;
                                    int i13 = c04312.I$1;
                                    i7 = c04312.I$0;
                                    obj3 = null;
                                    Mutex mutex6 = (Mutex) c04312.L$1;
                                    modelDescriptor3 = (ModelDescriptor) c04312.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                    objLoad = obj2;
                                    r10 = i13;
                                    r14 = mutex6;
                                    failure = (RuntimeResult) objLoad;
                                    r9 = r10;
                                    r14 = r14;
                                    failure2 = failure;
                                    MutableStateFlow<Snapshot> mutableStateFlow4 = this.mutableState;
                                    if (failure2 instanceof RuntimeResult.Success) {
                                        if (this.runtime.isLoaded()) {
                                            modelDescriptor2 = modelDescriptor3;
                                            i2 = i7;
                                            snapshot = new Snapshot(ModelState.RUNNING, modelDescriptor2.getId(), "النموذج يعمل محلياً", ((RuntimeResult.Success) failure2).getMetrics());
                                        } else {
                                            new Snapshot(ModelState.ERROR, modelDescriptor3.getId(), "أبلغ المحرك عن نجاح التحميل لكنه لا يؤكد وجود نموذج محمّل", null, 8, null);
                                            failure2 = new RuntimeResult.Failure("RUNTIME_STATE_MISMATCH", "Runtime reported successful load but isLoaded() is false");
                                            obj = obj3;
                                            r7 = r14;
                                        }
                                        r7.unlock(obj);
                                        this.exclusiveOperations.decrementAndGet();
                                        return failure2;
                                    }
                                    modelDescriptor2 = modelDescriptor3;
                                    i2 = i7;
                                    if (failure2 instanceof RuntimeResult.Failure) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    snapshot = new Snapshot(ModelState.ERROR, modelDescriptor2.getId(), ((RuntimeResult.Failure) failure2).getMessage(), null, 8, null);
                                    mutableStateFlow4.setValue(snapshot);
                                    obj = obj3;
                                    r7 = r14;
                                    r7.unlock(obj);
                                    this.exclusiveOperations.decrementAndGet();
                                    return failure2;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } catch (Throwable th15) {
                            th = th15;
                        }
                    } catch (Throwable th16) {
                        th = th16;
                    }
                } catch (CancellationException e2) {
                    e = e2;
                    r14 = r14;
                }
            } catch (Exception e3) {
                String message = e3.getMessage();
                if (message == null) {
                    message = "تعذر تحميل النموذج";
                }
                failure = new RuntimeResult.Failure("RUNTIME_LOAD_EXCEPTION", message);
                r9 = r10;
                r14 = r14;
            }
        } catch (Throwable th17) {
            th = th17;
        }
    }

    public static /* synthetic */ Object generate$default(ModelSessionController modelSessionController, String str, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 768;
        }
        return modelSessionController.generate(str, i, continuation);
    }

    public final Object generate(String prompt, int maxTokens, Continuation<? super RuntimeResult> continuation) {
        return generateInternal$default(this, prompt, maxTokens, false, null, null, continuation, 24, null);
    }

    public static /* synthetic */ Object generateStream$default(ModelSessionController modelSessionController, String str, int i, Function1 function1, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 768;
        }
        return modelSessionController.generateStream(str, i, function1, continuation);
    }

    public final Object generateStream(String prompt, int maxTokens, Function1<? super String, Unit> function1, Continuation<? super RuntimeResult> continuation) {
        return generateInternal$default(this, prompt, maxTokens, false, null, function1, continuation, 8, null);
    }

    public static /* synthetic */ Object generateBackground$default(ModelSessionController modelSessionController, String str, int i, String str2, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 256;
        }
        return modelSessionController.generateBackground(str, i, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object generateBackground(String prompt, int maxTokens, String requestId, Continuation<? super RuntimeResult> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ModelSessionController modelSessionController;
        String prompt2;
        Object objGenerateInternal$default;
        RuntimeResult.Failure failure;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!this.pendingBackgroundRequests.contains(requestId)) {
                        return new RuntimeResult.Failure("BACKGROUND_REQUEST_UNKNOWN", "طلب التحليل الخلفي غير مسجل");
                    }
                    try {
                        if (this.mutableState.getValue().getModelId() != ModelId.QWEN_3_5_2B) {
                            failure = new RuntimeResult.Failure("PRIMARY_MODEL_NOT_ACTIVE", "تم تأجيل تحليل الخلفية حتى يكون نموذج Qwen الأساسي هو المحمّل");
                            modelSessionController = this;
                        } else {
                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(prompt);
                            anonymousClass2.L$1 = requestId;
                            anonymousClass2.I$0 = maxTokens;
                            anonymousClass2.label = 1;
                            modelSessionController = this;
                            prompt2 = prompt;
                            try {
                                objGenerateInternal$default = generateInternal$default(modelSessionController, prompt2, maxTokens, true, requestId, null, anonymousClass2, 16, null);
                                if (objGenerateInternal$default == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                requestId = requestId;
                                try {
                                    failure = (RuntimeResult) objGenerateInternal$default;
                                } catch (Throwable th) {
                                    th = th;
                                    modelSessionController.pendingBackgroundRequests.remove(requestId);
                                    modelSessionController.cancelledBackgroundRequests.remove(requestId);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                requestId = requestId;
                                modelSessionController.pendingBackgroundRequests.remove(requestId);
                                modelSessionController.cancelledBackgroundRequests.remove(requestId);
                                throw th;
                            }
                        }
                        modelSessionController.pendingBackgroundRequests.remove(requestId);
                        modelSessionController.cancelledBackgroundRequests.remove(requestId);
                        return failure;
                    } catch (Throwable th3) {
                        th = th3;
                        modelSessionController = this;
                    }
                    break;
                case 1:
                    int maxTokens2 = anonymousClass2.I$0;
                    requestId = (String) anonymousClass2.L$1;
                    String prompt3 = (String) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    modelSessionController = this;
                    prompt2 = prompt3;
                    objGenerateInternal$default = $result;
                    failure = (RuntimeResult) objGenerateInternal$default;
                    modelSessionController.pendingBackgroundRequests.remove(requestId);
                    modelSessionController.cancelledBackgroundRequests.remove(requestId);
                    return failure;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th4) {
            th = th4;
            modelSessionController = this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x00aa: MOVE (r4 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY] A[D('owner$iv' java.lang.Object)]), block:B:19:0x00a8 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x00b3: MOVE (r1 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY] A[D('owner$iv' java.lang.Object)]), block:B:21:0x00b3 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x00be: MOVE (r4 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY] A[D('owner$iv' java.lang.Object)]), block:B:23:0x00bc */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x00ac: MOVE (r5 I:??[OBJECT, ARRAY] A[D('$continuation' kotlin.coroutines.Continuation)]) = (r18 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]), block:B:19:0x00a8 */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x00b5: MOVE (r4 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]), block:B:21:0x00b3 */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x00c0: MOVE (r5 I:??[OBJECT, ARRAY] A[D('$continuation' kotlin.coroutines.Continuation)]) = (r18 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]), block:B:23:0x00bc */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:278:0x05d3 -> B:539:0x05d8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 24261. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object generateInternal(java.lang.String r34, int r35, boolean r36, java.lang.String r37, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r38, kotlin.coroutines.Continuation<? super com.aiquantx.core.RuntimeResult> r39) {
        /*
            Method dump skipped, instruction units count: 2426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aiquantx.modelmanager.ModelSessionController.generateInternal(java.lang.String, int, boolean, java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object generateInternal$default(ModelSessionController modelSessionController, String str, int i, boolean z, String str2, Function1 function1, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        if ((i2 & 16) != 0) {
            function1 = null;
        }
        return modelSessionController.generateInternal(str, i, z, str2, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0082 A[Catch: all -> 0x0044, TRY_ENTER, TryCatch #1 {all -> 0x0044, blocks: (B:13:0x003e, B:42:0x00fa, B:44:0x0102, B:46:0x010a, B:51:0x014f, B:53:0x0156, B:55:0x015e, B:47:0x011f, B:48:0x0132, B:50:0x0136, B:62:0x0179, B:63:0x017e, B:26:0x0078, B:29:0x0082, B:31:0x008e, B:33:0x0093, B:37:0x00a6, B:32:0x0091, B:38:0x00ca), top: B:69:0x0026, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x008e A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:13:0x003e, B:42:0x00fa, B:44:0x0102, B:46:0x010a, B:51:0x014f, B:53:0x0156, B:55:0x015e, B:47:0x011f, B:48:0x0132, B:50:0x0136, B:62:0x0179, B:63:0x017e, B:26:0x0078, B:29:0x0082, B:31:0x008e, B:33:0x0093, B:37:0x00a6, B:32:0x0091, B:38:0x00ca), top: B:69:0x0026, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0091 A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:13:0x003e, B:42:0x00fa, B:44:0x0102, B:46:0x010a, B:51:0x014f, B:53:0x0156, B:55:0x015e, B:47:0x011f, B:48:0x0132, B:50:0x0136, B:62:0x0179, B:63:0x017e, B:26:0x0078, B:29:0x0082, B:31:0x008e, B:33:0x0093, B:37:0x00a6, B:32:0x0091, B:38:0x00ca), top: B:69:0x0026, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ca A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:13:0x003e, B:42:0x00fa, B:44:0x0102, B:46:0x010a, B:51:0x014f, B:53:0x0156, B:55:0x015e, B:47:0x011f, B:48:0x0132, B:50:0x0136, B:62:0x0179, B:63:0x017e, B:26:0x0078, B:29:0x0082, B:31:0x008e, B:33:0x0093, B:37:0x00a6, B:32:0x0091, B:38:0x00ca), top: B:69:0x0026, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:44:0x0102 A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:13:0x003e, B:42:0x00fa, B:44:0x0102, B:46:0x010a, B:51:0x014f, B:53:0x0156, B:55:0x015e, B:47:0x011f, B:48:0x0132, B:50:0x0136, B:62:0x0179, B:63:0x017e, B:26:0x0078, B:29:0x0082, B:31:0x008e, B:33:0x0093, B:37:0x00a6, B:32:0x0091, B:38:0x00ca), top: B:69:0x0026, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x010a A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:13:0x003e, B:42:0x00fa, B:44:0x0102, B:46:0x010a, B:51:0x014f, B:53:0x0156, B:55:0x015e, B:47:0x011f, B:48:0x0132, B:50:0x0136, B:62:0x0179, B:63:0x017e, B:26:0x0078, B:29:0x0082, B:31:0x008e, B:33:0x0093, B:37:0x00a6, B:32:0x0091, B:38:0x00ca), top: B:69:0x0026, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x011f A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:13:0x003e, B:42:0x00fa, B:44:0x0102, B:46:0x010a, B:51:0x014f, B:53:0x0156, B:55:0x015e, B:47:0x011f, B:48:0x0132, B:50:0x0136, B:62:0x0179, B:63:0x017e, B:26:0x0078, B:29:0x0082, B:31:0x008e, B:33:0x0093, B:37:0x00a6, B:32:0x0091, B:38:0x00ca), top: B:69:0x0026, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0132 A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:13:0x003e, B:42:0x00fa, B:44:0x0102, B:46:0x010a, B:51:0x014f, B:53:0x0156, B:55:0x015e, B:47:0x011f, B:48:0x0132, B:50:0x0136, B:62:0x0179, B:63:0x017e, B:26:0x0078, B:29:0x0082, B:31:0x008e, B:33:0x0093, B:37:0x00a6, B:32:0x0091, B:38:0x00ca), top: B:69:0x0026, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0136 A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:13:0x003e, B:42:0x00fa, B:44:0x0102, B:46:0x010a, B:51:0x014f, B:53:0x0156, B:55:0x015e, B:47:0x011f, B:48:0x0132, B:50:0x0136, B:62:0x0179, B:63:0x017e, B:26:0x0078, B:29:0x0082, B:31:0x008e, B:33:0x0093, B:37:0x00a6, B:32:0x0091, B:38:0x00ca), top: B:69:0x0026, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0156 A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:13:0x003e, B:42:0x00fa, B:44:0x0102, B:46:0x010a, B:51:0x014f, B:53:0x0156, B:55:0x015e, B:47:0x011f, B:48:0x0132, B:50:0x0136, B:62:0x0179, B:63:0x017e, B:26:0x0078, B:29:0x0082, B:31:0x008e, B:33:0x0093, B:37:0x00a6, B:32:0x0091, B:38:0x00ca), top: B:69:0x0026, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0179 A[Catch: all -> 0x0044, TRY_ENTER, TryCatch #1 {all -> 0x0044, blocks: (B:13:0x003e, B:42:0x00fa, B:44:0x0102, B:46:0x010a, B:51:0x014f, B:53:0x0156, B:55:0x015e, B:47:0x011f, B:48:0x0132, B:50:0x0136, B:62:0x0179, B:63:0x017e, B:26:0x0078, B:29:0x0082, B:31:0x008e, B:33:0x0093, B:37:0x00a6, B:32:0x0091, B:38:0x00ca), top: B:69:0x0026, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x017f: INVOKE 
      (r8v0 ?? I:kotlinx.coroutines.sync.Mutex A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)])
      (r7 I:java.lang.Object A[D('owner$iv' java.lang.Object)])
     INTERFACE call: kotlinx.coroutines.sync.Mutex.unlock(java.lang.Object):void A[Catch: all -> 0x0183, MD:(java.lang.Object):void (m), TRY_ENTER] (LINE:429), block:B:64:0x017f */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x017f: INVOKE 
      (r8 I:kotlinx.coroutines.sync.Mutex A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)])
      (r7 I:java.lang.Object A[D('owner$iv' java.lang.Object)])
     INTERFACE call: kotlinx.coroutines.sync.Mutex.unlock(java.lang.Object):void A[Catch: all -> 0x0183, MD:(java.lang.Object):void (m), TRY_ENTER] (LINE:429), block:B:64:0x017f */
    public final Object stop(Continuation<? super RuntimeResult> continuation) {
        C04321 c04321;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        Mutex $this$withLock_u24default$iv2;
        int $i$f$withLock;
        Object owner$iv2;
        boolean zIsLoaded;
        MutableStateFlow<Snapshot> mutableStateFlow;
        Snapshot current;
        Object objStop;
        Snapshot current2;
        Snapshot current3;
        ModelState modelState;
        ModelState stoppedState;
        String str;
        RuntimeResult result;
        Snapshot snapshot;
        if (continuation instanceof C04321) {
            c04321 = (C04321) continuation;
            if ((c04321.label & Integer.MIN_VALUE) != 0) {
                c04321.label -= Integer.MIN_VALUE;
            } else {
                c04321 = new C04321(continuation);
            }
        } else {
            c04321 = new C04321(continuation);
        }
        C04321 c04322 = c04321;
        Object $result = c04322.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (c04322.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.exclusiveOperations.incrementAndGet();
                        cancelGeneration();
                        Mutex $this$withLock_u24default$iv3 = this.mutex;
                        c04322.L$0 = $this$withLock_u24default$iv3;
                        c04322.I$0 = 0;
                        c04322.label = 1;
                        if ($this$withLock_u24default$iv3.lock(null, c04322) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                        $i$f$withLock = 0;
                        owner$iv2 = null;
                        zIsLoaded = this.runtime.isLoaded();
                        mutableStateFlow = this.mutableState;
                        if (zIsLoaded) {
                            current = mutableStateFlow.getValue();
                            this.mutableState.setValue(Snapshot.copy$default(current, ModelState.STOPPING, null, "تحرير الذاكرة", null, 10, null));
                            LocalModelRuntime localModelRuntime = this.runtime;
                            c04322.L$0 = $this$withLock_u24default$iv2;
                            c04322.L$1 = current;
                            c04322.I$0 = $i$f$withLock;
                            c04322.I$1 = 0;
                            c04322.label = 2;
                            objStop = localModelRuntime.stop(c04322);
                            if (objStop == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            current2 = current;
                            result = (RuntimeResult) objStop;
                            MutableStateFlow<Snapshot> mutableStateFlow2 = this.mutableState;
                            if (result instanceof RuntimeResult.Success) {
                                if (this.runtime.isLoaded()) {
                                    snapshot = new Snapshot(ModelState.ERROR, current2.getModelId(), "لم يؤكد المحرك تحرير النموذج", null, 8, null);
                                } else {
                                    snapshot = new Snapshot(ModelState.READY, current2.getModelId(), "تم إيقاف النموذج وتحرير موارد المحرك", ((RuntimeResult.Success) result).getMetrics());
                                }
                            } else {
                                if (!(result instanceof RuntimeResult.Failure)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                snapshot = new Snapshot(ModelState.ERROR, current2.getModelId(), ((RuntimeResult.Failure) result).getMessage(), null, 8, null);
                            }
                            mutableStateFlow2.setValue(snapshot);
                            if ((result instanceof RuntimeResult.Success) && this.runtime.isLoaded()) {
                                result = new RuntimeResult.Failure("RUNTIME_STOP_MISMATCH", "Runtime reported stop success but remains loaded");
                            }
                        } else {
                            current3 = mutableStateFlow.getValue();
                            if (current3.getModelId() != null) {
                                modelState = ModelState.READY;
                            } else {
                                modelState = ModelState.NOT_INSTALLED;
                            }
                            stoppedState = modelState;
                            MutableStateFlow<Snapshot> mutableStateFlow3 = this.mutableState;
                            ModelId modelId = current3.getModelId();
                            if (stoppedState == ModelState.READY) {
                                str = "النموذج مثبت لكنه متوقف";
                            } else {
                                str = "لا يوجد نموذج قيد التشغيل";
                            }
                            mutableStateFlow3.setValue(new Snapshot(stoppedState, modelId, str, null, 8, null));
                            result = new RuntimeResult.Success("Already stopped", new RuntimeMetrics(null, null, null, null, 15, null));
                        }
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        this.exclusiveOperations.decrementAndGet();
                        return result;
                    case 1:
                        $i$f$withLock = c04322.I$0;
                        Mutex $this$withLock_u24default$iv4 = (Mutex) c04322.L$0;
                        ResultKt.throwOnFailure($result);
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv4;
                        owner$iv2 = null;
                        zIsLoaded = this.runtime.isLoaded();
                        mutableStateFlow = this.mutableState;
                        if (zIsLoaded) {
                            current3 = mutableStateFlow.getValue();
                            if (current3.getModelId() != null) {
                                modelState = ModelState.READY;
                            } else {
                                modelState = ModelState.NOT_INSTALLED;
                            }
                            stoppedState = modelState;
                            MutableStateFlow<Snapshot> mutableStateFlow4 = this.mutableState;
                            ModelId modelId2 = current3.getModelId();
                            if (stoppedState == ModelState.READY) {
                                str = "النموذج مثبت لكنه متوقف";
                            } else {
                                str = "لا يوجد نموذج قيد التشغيل";
                            }
                            mutableStateFlow4.setValue(new Snapshot(stoppedState, modelId2, str, null, 8, null));
                            result = new RuntimeResult.Success("Already stopped", new RuntimeMetrics(null, null, null, null, 15, null));
                        } else {
                            current = mutableStateFlow.getValue();
                            this.mutableState.setValue(Snapshot.copy$default(current, ModelState.STOPPING, null, "تحرير الذاكرة", null, 10, null));
                            LocalModelRuntime localModelRuntime2 = this.runtime;
                            c04322.L$0 = $this$withLock_u24default$iv2;
                            c04322.L$1 = current;
                            c04322.I$0 = $i$f$withLock;
                            c04322.I$1 = 0;
                            c04322.label = 2;
                            objStop = localModelRuntime2.stop(c04322);
                            if (objStop == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            current2 = current;
                            result = (RuntimeResult) objStop;
                            MutableStateFlow<Snapshot> mutableStateFlow5 = this.mutableState;
                            if (result instanceof RuntimeResult.Success) {
                                if (this.runtime.isLoaded()) {
                                    snapshot = new Snapshot(ModelState.READY, current2.getModelId(), "تم إيقاف النموذج وتحرير موارد المحرك", ((RuntimeResult.Success) result).getMetrics());
                                } else {
                                    snapshot = new Snapshot(ModelState.ERROR, current2.getModelId(), "لم يؤكد المحرك تحرير النموذج", null, 8, null);
                                }
                            } else {
                                if (!(result instanceof RuntimeResult.Failure)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                snapshot = new Snapshot(ModelState.ERROR, current2.getModelId(), ((RuntimeResult.Failure) result).getMessage(), null, 8, null);
                            }
                            mutableStateFlow5.setValue(snapshot);
                            if (result instanceof RuntimeResult.Success) {
                                result = new RuntimeResult.Failure("RUNTIME_STOP_MISMATCH", "Runtime reported stop success but remains loaded");
                            }
                        }
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        this.exclusiveOperations.decrementAndGet();
                        return result;
                    case 2:
                        int i = c04322.I$1;
                        int i2 = c04322.I$0;
                        current2 = (Snapshot) c04322.L$1;
                        owner$iv2 = null;
                        $this$withLock_u24default$iv2 = (Mutex) c04322.L$0;
                        ResultKt.throwOnFailure($result);
                        objStop = $result;
                        result = (RuntimeResult) objStop;
                        MutableStateFlow<Snapshot> mutableStateFlow6 = this.mutableState;
                        if (result instanceof RuntimeResult.Success) {
                            if (this.runtime.isLoaded()) {
                                snapshot = new Snapshot(ModelState.READY, current2.getModelId(), "تم إيقاف النموذج وتحرير موارد المحرك", ((RuntimeResult.Success) result).getMetrics());
                            } else {
                                snapshot = new Snapshot(ModelState.ERROR, current2.getModelId(), "لم يؤكد المحرك تحرير النموذج", null, 8, null);
                            }
                        } else {
                            if (!(result instanceof RuntimeResult.Failure)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            snapshot = new Snapshot(ModelState.ERROR, current2.getModelId(), ((RuntimeResult.Failure) result).getMessage(), null, 8, null);
                        }
                        mutableStateFlow6.setValue(snapshot);
                        if (result instanceof RuntimeResult.Success) {
                            result = new RuntimeResult.Failure("RUNTIME_STOP_MISMATCH", "Runtime reported stop success but remains loaded");
                        }
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        this.exclusiveOperations.decrementAndGet();
                        return result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                $this$withLock_u24default$iv.unlock(owner$iv);
                throw th;
            }
        } catch (Throwable th2) {
            this.exclusiveOperations.decrementAndGet();
            throw th2;
        }
    }
}
