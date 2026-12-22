package com.aiquantx.modelmanager;

import android.content.Context;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import com.aiquantx.core.ModelDescriptor;
import com.aiquantx.core.RuntimeMetrics;
import com.aiquantx.core.RuntimeResult;
import java.io.File;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: DualModelOrchestrator.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u000256BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0013\u001a\u00020\u00142\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tJ\u0006\u0010 \u001a\u00020\u0014J\u0016\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%J4\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020%2\b\b\u0002\u0010)\u001a\u00020\n2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00140+H\u0086@¢\u0006\u0002\u0010,J\u000e\u0010-\u001a\u00020'H\u0086@¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u0017H\u0002J\u0018\u00101\u001a\u00020\u00142\u0006\u0010(\u001a\u00020%2\u0006\u00102\u001a\u00020%H\u0002J\u0016\u00103\u001a\u00020\u00142\u0006\u0010$\u001a\u00020%H\u0086@¢\u0006\u0002\u00104R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/aiquantx/modelmanager/DualModelOrchestrator;", "", "appContext", "Landroid/content/Context;", "controller", "Lcom/aiquantx/modelmanager/ModelSessionController;", "modelDirectory", "Ljava/io/File;", "contextTokens", "Lkotlin/Function0;", "", "availableRamBytes", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Landroid/content/Context;Lcom/aiquantx/modelmanager/ModelSessionController;Ljava/io/File;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CoroutineScope;)V", "contextTokensProvider", "availableRamProvider", "updateRuntimeProviders", "", "mutableReview", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/aiquantx/modelmanager/DualModelOrchestrator$ReviewSnapshot;", "reviewState", "Lkotlinx/coroutines/flow/StateFlow;", "getReviewState", "()Lkotlinx/coroutines/flow/StateFlow;", "reviewJob", "Lkotlinx/coroutines/Job;", "primaryCancelEpoch", "Ljava/util/concurrent/atomic/AtomicLong;", "cancelPrimary", "cancelReview", "restorePrimary", "", "message", "", "generatePrimary", "Lcom/aiquantx/core/RuntimeResult;", "prompt", "maxTokens", "onToken", "Lkotlin/Function1;", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "preloadReviewer", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setReview", "snapshot", "scheduleReview", "answer", "releaseReviewerForMemoryPressure", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ReviewStatus", "ReviewSnapshot", "model-manager"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class DualModelOrchestrator {
    private final Context appContext;
    private final Function0<Long> availableRamBytes;
    private volatile Function0<Long> availableRamProvider;
    private final Function0<Integer> contextTokens;
    private volatile Function0<Integer> contextTokensProvider;
    private final ModelSessionController controller;
    private final File modelDirectory;
    private final MutableStateFlow<ReviewSnapshot> mutableReview;
    private final AtomicLong primaryCancelEpoch;
    private volatile Job reviewJob;
    private final StateFlow<ReviewSnapshot> reviewState;
    private final CoroutineScope scope;

    /* JADX INFO: compiled from: DualModelOrchestrator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/aiquantx/modelmanager/DualModelOrchestrator$ReviewStatus;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "WAITING", "LOADING", "REVIEWING", "COMPLETE", "UNAVAILABLE", "DEFERRED", "ERROR", "model-manager"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public enum ReviewStatus {
        IDLE,
        WAITING,
        LOADING,
        REVIEWING,
        COMPLETE,
        UNAVAILABLE,
        DEFERRED,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<ReviewStatus> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.modelmanager.DualModelOrchestrator$generatePrimary$1, reason: invalid class name */
    /* JADX INFO: compiled from: DualModelOrchestrator.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.modelmanager.DualModelOrchestrator", f = "DualModelOrchestrator.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {98, HttpStatusCodesKt.HTTP_SWITCHING_PROTOCOLS}, m = "generatePrimary", n = {"prompt", "onToken", "primary", "file", "maxTokens", "requestEpoch", "available", "prompt", "onToken", "primary", "file", "maxTokens", "requestEpoch"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "I$0", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DualModelOrchestrator.this.generatePrimary(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.modelmanager.DualModelOrchestrator$preloadReviewer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DualModelOrchestrator.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.modelmanager.DualModelOrchestrator", f = "DualModelOrchestrator.kt", i = {0, 0, 0}, l = {136}, m = "preloadReviewer", n = {"reviewerDirectory", "reviewerBytes", "available"}, s = {"L$0", "J$0", "J$1"})
    static final class C04241 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C04241(Continuation<? super C04241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DualModelOrchestrator.this.preloadReviewer(this);
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.modelmanager.DualModelOrchestrator$releaseReviewerForMemoryPressure$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DualModelOrchestrator.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.modelmanager.DualModelOrchestrator", f = "DualModelOrchestrator.kt", i = {0, 0, 1, 1}, l = {260, 261}, m = "releaseReviewerForMemoryPressure", n = {"message", "active", "message", "active"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C04251 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C04251(Continuation<? super C04251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DualModelOrchestrator.this.releaseReviewerForMemoryPressure(null, this);
        }
    }

    public DualModelOrchestrator(Context appContext, ModelSessionController controller, File modelDirectory, Function0<Integer> contextTokens, Function0<Long> availableRamBytes, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(modelDirectory, "modelDirectory");
        Intrinsics.checkNotNullParameter(contextTokens, "contextTokens");
        Intrinsics.checkNotNullParameter(availableRamBytes, "availableRamBytes");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.appContext = appContext;
        this.controller = controller;
        this.modelDirectory = modelDirectory;
        this.contextTokens = contextTokens;
        this.availableRamBytes = availableRamBytes;
        this.scope = scope;
        this.contextTokensProvider = this.contextTokens;
        this.availableRamProvider = this.availableRamBytes;
        this.mutableReview = StateFlowKt.MutableStateFlow(new ReviewSnapshot(null, null, null, false, 15, null));
        this.reviewState = FlowKt.asStateFlow(this.mutableReview);
        this.primaryCancelEpoch = new AtomicLong(0L);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DualModelOrchestrator(Context context, ModelSessionController modelSessionController, File file, Function0 function0, Function0 function1, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        CoroutineScope CoroutineScope;
        if ((i & 32) == 0) {
            CoroutineScope = coroutineScope;
        } else {
            CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        }
        this(context, modelSessionController, file, function0, function1, CoroutineScope);
    }

    /* JADX INFO: compiled from: DualModelOrchestrator.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/aiquantx/modelmanager/DualModelOrchestrator$ReviewSnapshot;", "", NotificationCompat.CATEGORY_STATUS, "Lcom/aiquantx/modelmanager/DualModelOrchestrator$ReviewStatus;", "message", "", "text", "engineResident", "", "<init>", "(Lcom/aiquantx/modelmanager/DualModelOrchestrator$ReviewStatus;Ljava/lang/String;Ljava/lang/String;Z)V", "getStatus", "()Lcom/aiquantx/modelmanager/DualModelOrchestrator$ReviewStatus;", "getMessage", "()Ljava/lang/String;", "getText", "getEngineResident", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "model-manager"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final /* data */ class ReviewSnapshot {
        private final boolean engineResident;
        private final String message;
        private final ReviewStatus status;
        private final String text;

        public ReviewSnapshot() {
            this(null, null, null, false, 15, null);
        }

        public static /* synthetic */ ReviewSnapshot copy$default(ReviewSnapshot reviewSnapshot, ReviewStatus reviewStatus, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                reviewStatus = reviewSnapshot.status;
            }
            if ((i & 2) != 0) {
                str = reviewSnapshot.message;
            }
            if ((i & 4) != 0) {
                str2 = reviewSnapshot.text;
            }
            if ((i & 8) != 0) {
                z = reviewSnapshot.engineResident;
            }
            return reviewSnapshot.copy(reviewStatus, str, str2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReviewStatus getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getEngineResident() {
            return this.engineResident;
        }

        public final ReviewSnapshot copy(ReviewStatus status, String message, String text, boolean engineResident) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(message, "message");
            return new ReviewSnapshot(status, message, text, engineResident);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewSnapshot)) {
                return false;
            }
            ReviewSnapshot reviewSnapshot = (ReviewSnapshot) other;
            return this.status == reviewSnapshot.status && Intrinsics.areEqual(this.message, reviewSnapshot.message) && Intrinsics.areEqual(this.text, reviewSnapshot.text) && this.engineResident == reviewSnapshot.engineResident;
        }

        public int hashCode() {
            return (((((this.status.hashCode() * 31) + this.message.hashCode()) * 31) + (this.text == null ? 0 : this.text.hashCode())) * 31) + Boolean.hashCode(this.engineResident);
        }

        public String toString() {
            return "ReviewSnapshot(status=" + this.status + ", message=" + this.message + ", text=" + this.text + ", engineResident=" + this.engineResident + ")";
        }

        public ReviewSnapshot(ReviewStatus status, String message, String text, boolean engineResident) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(message, "message");
            this.status = status;
            this.message = message;
            this.text = text;
            this.engineResident = engineResident;
        }

        public /* synthetic */ ReviewSnapshot(ReviewStatus reviewStatus, String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? ReviewStatus.IDLE : reviewStatus, (i & 2) != 0 ? "Qwen الثاني ينتظر المراجعة التلقائية" : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? false : z);
        }

        public final ReviewStatus getStatus() {
            return this.status;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getText() {
            return this.text;
        }

        public final boolean getEngineResident() {
            return this.engineResident;
        }
    }

    public final void updateRuntimeProviders(Function0<Integer> contextTokens, Function0<Long> availableRamBytes) {
        Intrinsics.checkNotNullParameter(contextTokens, "contextTokens");
        Intrinsics.checkNotNullParameter(availableRamBytes, "availableRamBytes");
        this.contextTokensProvider = contextTokens;
        this.availableRamProvider = availableRamBytes;
    }

    public final StateFlow<ReviewSnapshot> getReviewState() {
        return this.reviewState;
    }

    public final void cancelPrimary() {
        this.primaryCancelEpoch.incrementAndGet();
        this.controller.cancelGeneration();
    }

    public final void cancelReview(boolean restorePrimary, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Job job = this.reviewJob;
        boolean z = false;
        if (job != null && job.isActive()) {
            z = true;
        }
        if (z) {
            setReview(new ReviewSnapshot(ReviewStatus.DEFERRED, message, null, MlcReviewerRuntime.INSTANCE.isLoaded(), 4, null));
            MlcReviewerRuntime.INSTANCE.abort();
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public static /* synthetic */ Object generatePrimary$default(DualModelOrchestrator dualModelOrchestrator, String str, int i, Function1 function1, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 768;
        }
        return dualModelOrchestrator.generatePrimary(str, i, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x017b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x01a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object generatePrimary(String prompt, int maxTokens, Function1<? super String, Unit> function1, Continuation<? super RuntimeResult> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        long available;
        ModelDescriptor primary;
        File file;
        Object objM8382constructorimpl;
        String prompt2;
        Object objLoad;
        Function1<? super String, Unit> function2;
        int maxTokens2;
        Object objGenerateStream;
        long requestEpoch;
        RuntimeResult loaded;
        RuntimeResult result;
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
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                available = this.primaryCancelEpoch.get();
                try {
                    if (this.primaryCancelEpoch.get() != available) {
                        return new RuntimeResult.Failure("GENERATION_CANCELLED", "تم إيقاف الطلب قبل بدء الاستدلال");
                    }
                    primary = ModelCatalog.INSTANCE.getQwen();
                    file = new File(this.modelDirectory, primary.getFileName());
                    try {
                        if (!file.isFile() || file.length() != primary.getExpectedSizeBytes()) {
                            return new RuntimeResult.Failure("PRIMARY_MODEL_MISSING", "ملف Qwen الأساسي غير موجود أو غير مكتمل");
                        }
                        if (this.controller.getState().getValue().getModelId() == primary.getId() && this.controller.isRuntimeLoaded()) {
                            prompt2 = prompt;
                            maxTokens2 = maxTokens;
                            function2 = function1;
                        } else {
                            Function0<Long> function0 = this.availableRamProvider;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                objM8382constructorimpl = Result.m8382constructorimpl(function0.invoke());
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM8382constructorimpl = Result.m8382constructorimpl(ResultKt.createFailure(th));
                            }
                            Long lBoxLong = Boxing.boxLong(0L);
                            if (Result.m8388isFailureimpl(objM8382constructorimpl)) {
                                objM8382constructorimpl = lBoxLong;
                            }
                            long available2 = ((Number) objM8382constructorimpl).longValue();
                            if (ModelMemoryPolicy.INSTANCE.isLowMemory(file.length(), available2)) {
                                return new RuntimeResult.Failure("INSUFFICIENT_RAM", "تم تأجيل تحميل Qwen لحماية ذاكرة الهاتف");
                            }
                            ModelSessionController modelSessionController = this.controller;
                            int iCoerceIn = RangesKt.coerceIn(this.contextTokensProvider.invoke().intValue(), 512, 2048);
                            prompt2 = prompt;
                            try {
                                anonymousClass2.L$0 = prompt2;
                                try {
                                    anonymousClass2.L$1 = function1;
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(primary);
                                    anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(file);
                                    anonymousClass2.I$0 = maxTokens;
                                    anonymousClass2.J$0 = available;
                                    anonymousClass2.J$1 = available2;
                                    anonymousClass2.label = 1;
                                    objLoad = modelSessionController.load(primary, iCoerceIn, anonymousClass2);
                                    if (objLoad == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    function2 = function1;
                                    maxTokens2 = maxTokens;
                                    try {
                                        loaded = (RuntimeResult) objLoad;
                                        if (loaded instanceof RuntimeResult.Failure) {
                                            return loaded;
                                        }
                                    } catch (CancellationException cancelled) {
                                        throw cancelled;
                                    }
                                } catch (CancellationException cancelled2) {
                                    throw cancelled2;
                                }
                            } catch (CancellationException e) {
                                cancelled = e;
                            }
                        }
                        ModelSessionController modelSessionController2 = this.controller;
                        int iCoerceIn2 = RangesKt.coerceIn(maxTokens2, 1, 1024);
                        anonymousClass2.L$0 = prompt2;
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(primary);
                        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(file);
                        anonymousClass2.I$0 = maxTokens2;
                        anonymousClass2.J$0 = available;
                        anonymousClass2.label = 2;
                        objGenerateStream = modelSessionController2.generateStream(prompt2, iCoerceIn2, function2, anonymousClass2);
                        if (objGenerateStream == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        requestEpoch = available;
                        try {
                            result = (RuntimeResult) objGenerateStream;
                            if (result instanceof RuntimeResult.Success) {
                                scheduleReview(prompt2, ((RuntimeResult.Success) result).getText());
                            }
                            return result;
                        } catch (CancellationException cancelled3) {
                            throw cancelled3;
                        }
                    } catch (CancellationException cancelled4) {
                        throw cancelled4;
                    }
                    break;
                } catch (CancellationException e2) {
                    cancelled = e2;
                }
                throw cancelled;
            case 1:
                long j = anonymousClass2.J$1;
                long requestEpoch2 = anonymousClass2.J$0;
                maxTokens2 = anonymousClass2.I$0;
                File file2 = (File) anonymousClass2.L$3;
                primary = (ModelDescriptor) anonymousClass2.L$2;
                function2 = (Function1) anonymousClass2.L$1;
                prompt2 = (String) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    available = requestEpoch2;
                    file = file2;
                    objLoad = $result;
                    loaded = (RuntimeResult) objLoad;
                    if (loaded instanceof RuntimeResult.Failure) {
                        return loaded;
                    }
                    ModelSessionController modelSessionController3 = this.controller;
                    int iCoerceIn3 = RangesKt.coerceIn(maxTokens2, 1, 1024);
                    anonymousClass2.L$0 = prompt2;
                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(primary);
                    anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(file);
                    anonymousClass2.I$0 = maxTokens2;
                    anonymousClass2.J$0 = available;
                    anonymousClass2.label = 2;
                    objGenerateStream = modelSessionController3.generateStream(prompt2, iCoerceIn3, function2, anonymousClass2);
                    if (objGenerateStream == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    requestEpoch = available;
                    result = (RuntimeResult) objGenerateStream;
                    if (result instanceof RuntimeResult.Success) {
                        scheduleReview(prompt2, ((RuntimeResult.Success) result).getText());
                    }
                    return result;
                } catch (CancellationException cancelled5) {
                    throw cancelled5;
                }
            case 2:
                requestEpoch = anonymousClass2.J$0;
                int maxTokens3 = anonymousClass2.I$0;
                Function1<? super String, Unit> function3 = (Function1) anonymousClass2.L$1;
                String prompt3 = (String) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objGenerateStream = $result;
                    maxTokens2 = maxTokens3;
                    function2 = function3;
                    prompt2 = prompt3;
                    result = (RuntimeResult) objGenerateStream;
                    if (result instanceof RuntimeResult.Success) {
                        scheduleReview(prompt2, ((RuntimeResult.Success) result).getText());
                    }
                    return result;
                } catch (CancellationException cancelled6) {
                    throw cancelled6;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object preloadReviewer(Continuation<? super RuntimeResult> continuation) {
        C04241 c04241;
        Object objM8382constructorimpl;
        Object objPreload;
        if (continuation instanceof C04241) {
            c04241 = (C04241) continuation;
            if ((c04241.label & Integer.MIN_VALUE) != 0) {
                c04241.label -= Integer.MIN_VALUE;
            } else {
                c04241 = new C04241(continuation);
            }
        } else {
            c04241 = new C04241(continuation);
        }
        C04241 c04242 = c04241;
        Object $result = c04242.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04242.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                File reviewerDirectory = new File(this.modelDirectory, "mlc/Qwen3-0.6B-q4f16_1-MLC");
                if (!MlcReviewerModelInstaller.INSTANCE.isInstalled(reviewerDirectory)) {
                    setReview(new ReviewSnapshot(ReviewStatus.UNAVAILABLE, "حزمة Qwen المراجع لمحرك MLC غير مستوردة أو غير مكتملة", null, false, 12, null));
                    return new RuntimeResult.Failure("MLC_REVIEWER_NOT_INSTALLED", "حزمة المراجع غير مستوردة أو غير مكتملة");
                }
                if (MlcReviewerRuntime.INSTANCE.isLoaded()) {
                    setReview(new ReviewSnapshot(ReviewStatus.IDLE, "المحركان محمّلان وجاهزان", null, true, 4, null));
                    return new RuntimeResult.Success("Both model engines are resident", new RuntimeMetrics(null, null, null, null, 15, null));
                }
                long reviewerBytes = 0;
                for (File it : SequencesKt.filter(FilesKt.walkTopDown(reviewerDirectory), new Function1() { // from class: com.aiquantx.modelmanager.DualModelOrchestrator$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(DualModelOrchestrator.preloadReviewer$lambda$0((File) obj));
                    }
                })) {
                    reviewerBytes += it.length();
                }
                Function0<Long> function0 = this.availableRamProvider;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM8382constructorimpl = Result.m8382constructorimpl(function0.invoke());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM8382constructorimpl = Result.m8382constructorimpl(ResultKt.createFailure(th));
                }
                Long lBoxLong = Boxing.boxLong(0L);
                if (Result.m8388isFailureimpl(objM8382constructorimpl)) {
                    objM8382constructorimpl = lBoxLong;
                }
                long available = ((Number) objM8382constructorimpl).longValue();
                if (ModelMemoryPolicy.INSTANCE.isLowMemory(reviewerBytes, available)) {
                    setReview(new ReviewSnapshot(ReviewStatus.DEFERRED, "تأجيل تحميل محرك MLC لحماية ذاكرة الهاتف", null, false, 12, null));
                    return new RuntimeResult.Failure("INSUFFICIENT_RAM", "الذاكرة المتاحة لا تكفي لتحميل محرك المراجع بأمان");
                }
                if (MlcReviewerRuntime.INSTANCE.isLoaded()) {
                    setReview(new ReviewSnapshot(ReviewStatus.IDLE, "المحركان محمّلان وجاهزان", null, true, 4, null));
                    return new RuntimeResult.Success("Both model engines are resident", new RuntimeMetrics(null, null, null, null, 15, null));
                }
                setReview(new ReviewSnapshot(ReviewStatus.LOADING, "تحميل محرك MLC بجانب llama.cpp دون إيقافه", null, false, 12, null));
                MlcReviewerRuntime mlcReviewerRuntime = MlcReviewerRuntime.INSTANCE;
                Context context = this.appContext;
                c04242.L$0 = SpillingKt.nullOutSpilledVariable(reviewerDirectory);
                c04242.J$0 = reviewerBytes;
                c04242.J$1 = available;
                c04242.label = 1;
                objPreload = mlcReviewerRuntime.preload(context, reviewerDirectory, c04242);
                if (objPreload == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
                break;
            case 1:
                long j = c04242.J$1;
                long j2 = c04242.J$0;
                ResultKt.throwOnFailure($result);
                objPreload = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        RuntimeResult loaded = (RuntimeResult) objPreload;
        if (loaded instanceof RuntimeResult.Success) {
            setReview(new ReviewSnapshot(ReviewStatus.IDLE, "المحركان محمّلان وجاهزان", null, true, 4, null));
        } else {
            if (!(loaded instanceof RuntimeResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            setReview(new ReviewSnapshot(ReviewStatus.ERROR, "تعذر تجهيز محرك MLC: " + ((RuntimeResult.Failure) loaded).getMessage(), null, false, 12, null));
        }
        return loaded;
    }

    static final boolean preloadReviewer$lambda$0(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setReview(ReviewSnapshot snapshot) {
        this.mutableReview.setValue(snapshot);
        DualModelStatus.INSTANCE.update$model_manager(snapshot.getStatus().name());
    }

    private final void scheduleReview(String prompt, String answer) {
        cancelReview(false, "استبدال مراجعة سابقة بمراجعة أحدث");
        File reviewerDirectory = new File(this.modelDirectory, "mlc/Qwen3-0.6B-q4f16_1-MLC");
        if (!MlcReviewerModelInstaller.INSTANCE.isInstalled(reviewerDirectory)) {
            setReview(new ReviewSnapshot(ReviewStatus.UNAVAILABLE, "حزمة Qwen المراجع لمحرك MLC غير مستوردة أو غير مكتملة", null, false, 12, null));
        } else {
            setReview(new ReviewSnapshot(ReviewStatus.WAITING, MlcReviewerRuntime.INSTANCE.isLoaded() ? "المحركان محمّلان؛ تبدأ مراجعة MLC بالتوازي مع الطلب التالي" : "اكتملت الإجابة؛ محرك MLC يستعد مع إبقاء llama.cpp محمّلاً", null, MlcReviewerRuntime.INSTANCE.isLoaded(), 4, null));
            this.reviewJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C04261(reviewerDirectory, this, prompt, answer, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.modelmanager.DualModelOrchestrator$scheduleReview$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DualModelOrchestrator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.modelmanager.DualModelOrchestrator$scheduleReview$1", f = "DualModelOrchestrator.kt", i = {1, 1, 1}, l = {178, 217}, m = "invokeSuspend", n = {"reviewPrompt", "reviewerBytes", "available"}, s = {"L$0", "J$0", "J$1"})
    static final class C04261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answer;
        final /* synthetic */ String $prompt;
        final /* synthetic */ File $reviewerDirectory;
        long J$0;
        long J$1;
        Object L$0;
        int label;
        final /* synthetic */ DualModelOrchestrator this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04261(File file, DualModelOrchestrator dualModelOrchestrator, String str, String str2, Continuation<? super C04261> continuation) {
            super(2, continuation);
            this.$reviewerDirectory = file;
            this.this$0 = dualModelOrchestrator;
            this.$prompt = str;
            this.$answer = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04261(this.$reviewerDirectory, this.this$0, this.$prompt, this.$answer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0060 A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, LOOP:0: B:19:0x005a->B:21:0x0060, LOOP_END, TryCatch #3 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:7:0x001d, B:43:0x0164, B:45:0x016a, B:46:0x0187, B:48:0x018b, B:49:0x01cf, B:50:0x01d4, B:18:0x0042, B:19:0x005a, B:21:0x0060, B:22:0x006e, B:27:0x008b, B:30:0x0096, B:33:0x00a7, B:35:0x00c0, B:39:0x00d4, B:26:0x0081), top: B:61:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:29:0x0095  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a7 A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TRY_ENTER, TryCatch #3 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:7:0x001d, B:43:0x0164, B:45:0x016a, B:46:0x0187, B:48:0x018b, B:49:0x01cf, B:50:0x01d4, B:18:0x0042, B:19:0x005a, B:21:0x0060, B:22:0x006e, B:27:0x008b, B:30:0x0096, B:33:0x00a7, B:35:0x00c0, B:39:0x00d4, B:26:0x0081), top: B:61:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:35:0x00c0 A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #3 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:7:0x001d, B:43:0x0164, B:45:0x016a, B:46:0x0187, B:48:0x018b, B:49:0x01cf, B:50:0x01d4, B:18:0x0042, B:19:0x005a, B:21:0x0060, B:22:0x006e, B:27:0x008b, B:30:0x0096, B:33:0x00a7, B:35:0x00c0, B:39:0x00d4, B:26:0x0081), top: B:61:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:38:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:41:0x0161 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:42:0x0162  */
        /* JADX WARN: Code duplicated, block: B:45:0x016a A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #3 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:7:0x001d, B:43:0x0164, B:45:0x016a, B:46:0x0187, B:48:0x018b, B:49:0x01cf, B:50:0x01d4, B:18:0x0042, B:19:0x005a, B:21:0x0060, B:22:0x006e, B:27:0x008b, B:30:0x0096, B:33:0x00a7, B:35:0x00c0, B:39:0x00d4, B:26:0x0081), top: B:61:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:46:0x0187 A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #3 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:7:0x001d, B:43:0x0164, B:45:0x016a, B:46:0x0187, B:48:0x018b, B:49:0x01cf, B:50:0x01d4, B:18:0x0042, B:19:0x005a, B:21:0x0060, B:22:0x006e, B:27:0x008b, B:30:0x0096, B:33:0x00a7, B:35:0x00c0, B:39:0x00d4, B:26:0x0081), top: B:61:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:48:0x018b A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #3 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:7:0x001d, B:43:0x0164, B:45:0x016a, B:46:0x0187, B:48:0x018b, B:49:0x01cf, B:50:0x01d4, B:18:0x0042, B:19:0x005a, B:21:0x0060, B:22:0x006e, B:27:0x008b, B:30:0x0096, B:33:0x00a7, B:35:0x00c0, B:39:0x00d4, B:26:0x0081), top: B:61:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:49:0x01cf A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #3 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:7:0x001d, B:43:0x0164, B:45:0x016a, B:46:0x0187, B:48:0x018b, B:49:0x01cf, B:50:0x01d4, B:18:0x0042, B:19:0x005a, B:21:0x0060, B:22:0x006e, B:27:0x008b, B:30:0x0096, B:33:0x00a7, B:35:0x00c0, B:39:0x00d4, B:26:0x0081), top: B:61:0x000a }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            long reviewerBytes;
            Object objM8382constructorimpl;
            Long lBoxLong;
            long available;
            boolean zIsLowMemory;
            DualModelOrchestrator dualModelOrchestrator;
            String str;
            Object objReview;
            RuntimeResult reviewed;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (DelayKt.delay(1200L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        reviewerBytes = 0;
                        for (File it : SequencesKt.filter(FilesKt.walkTopDown(this.$reviewerDirectory), new Function1() { // from class: com.aiquantx.modelmanager.DualModelOrchestrator$scheduleReview$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(((File) obj).isFile());
                            }
                        })) {
                            reviewerBytes += it.length();
                        }
                        Function0 function0 = this.this$0.availableRamProvider;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM8382constructorimpl = Result.m8382constructorimpl(function0.invoke());
                            break;
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM8382constructorimpl = Result.m8382constructorimpl(ResultKt.createFailure(th));
                        }
                        lBoxLong = Boxing.boxLong(0L);
                        if (Result.m8388isFailureimpl(objM8382constructorimpl)) {
                            objM8382constructorimpl = lBoxLong;
                        }
                        available = ((Number) objM8382constructorimpl).longValue();
                        zIsLowMemory = ModelMemoryPolicy.INSTANCE.isLowMemory(reviewerBytes, available);
                        dualModelOrchestrator = this.this$0;
                        if (zIsLowMemory) {
                            dualModelOrchestrator.setReview(new ReviewSnapshot(ReviewStatus.DEFERRED, "تأجيل تحميل MLC لحماية ذاكرة الهاتف؛ يبقى Qwen الأساسي جاهزاً", null, MlcReviewerRuntime.INSTANCE.isLoaded(), 4, null));
                            return Unit.INSTANCE;
                        }
                        ReviewStatus reviewStatus = ReviewStatus.LOADING;
                        if (MlcReviewerRuntime.INSTANCE.isLoaded()) {
                            str = "محرك MLC محمّل مسبقاً؛ تجهيز طلب المراجعة";
                        } else {
                            str = "تحميل Qwen3-0.6B في محرك MLC مع إبقاء llama.cpp محمّلاً";
                        }
                        dualModelOrchestrator.setReview(new ReviewSnapshot(reviewStatus, str, null, MlcReviewerRuntime.INSTANCE.isLoaded(), 4, null));
                        String str2 = this.$prompt;
                        String str3 = this.$answer;
                        StringBuilder $this$invokeSuspend_u24lambda_u242 = new StringBuilder();
                        $this$invokeSuspend_u24lambda_u242.append("راجع إجابة المساعد التالية باختصار. اكتشف الأخطاء الواقعية أو المنطقية فقط، ولا تعِد كتابة الإجابة إن كانت سليمة.\n");
                        $this$invokeSuspend_u24lambda_u242.append("سؤال المستخدم: ").append(StringsKt.take(str2, 1000)).append("\n");
                        $this$invokeSuspend_u24lambda_u242.append("إجابة النموذج الأساسي: ").append(StringsKt.take(str3, 2800)).append("\n");
                        $this$invokeSuspend_u24lambda_u242.append("أعطِ نتيجة موجزة بالعربية مع التصحيحات الضرورية.");
                        String reviewPrompt = $this$invokeSuspend_u24lambda_u242.toString();
                        this.this$0.setReview(new ReviewSnapshot(ReviewStatus.REVIEWING, "Qwen3-0.6B يعمل عبر MLC؛ محرك llama.cpp الأساسي باقٍ محمّلاً", null, MlcReviewerRuntime.INSTANCE.isLoaded(), 4, null));
                        this.L$0 = SpillingKt.nullOutSpilledVariable(reviewPrompt);
                        this.J$0 = reviewerBytes;
                        this.J$1 = available;
                        this.label = 2;
                        objReview = MlcReviewerRuntime.INSTANCE.review(this.this$0.appContext, this.$reviewerDirectory, reviewPrompt, 128, this);
                        if (objReview == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        reviewed = (RuntimeResult) objReview;
                        if (reviewed instanceof RuntimeResult.Success) {
                            this.this$0.setReview(new ReviewSnapshot(ReviewStatus.COMPLETE, "اكتملت مراجعة Qwen الثاني؛ المحركان ما زالا محمّلين", ((RuntimeResult.Success) reviewed).getText(), MlcReviewerRuntime.INSTANCE.isLoaded()));
                        } else {
                            if (!(reviewed instanceof RuntimeResult.Failure)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String str4 = null;
                            this.this$0.setReview(new ReviewSnapshot(ReviewStatus.ERROR, "فشلت مراجعة MLC (" + ((RuntimeResult.Failure) reviewed).getCode() + "): " + ((RuntimeResult.Failure) reviewed).getMessage(), str4, MlcReviewerRuntime.INSTANCE.isLoaded(), 4, null));
                        }
                        return Unit.INSTANCE;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        reviewerBytes = 0;
                        while (r0.hasNext()) {
                            reviewerBytes += it.length();
                        }
                        Function0 function1 = this.this$0.availableRamProvider;
                        Result.Companion companion3 = Result.INSTANCE;
                        objM8382constructorimpl = Result.m8382constructorimpl(function1.invoke());
                        lBoxLong = Boxing.boxLong(0L);
                        if (Result.m8388isFailureimpl(objM8382constructorimpl)) {
                            objM8382constructorimpl = lBoxLong;
                        }
                        available = ((Number) objM8382constructorimpl).longValue();
                        zIsLowMemory = ModelMemoryPolicy.INSTANCE.isLowMemory(reviewerBytes, available);
                        dualModelOrchestrator = this.this$0;
                        if (zIsLowMemory) {
                            dualModelOrchestrator.setReview(new ReviewSnapshot(ReviewStatus.DEFERRED, "تأجيل تحميل MLC لحماية ذاكرة الهاتف؛ يبقى Qwen الأساسي جاهزاً", null, MlcReviewerRuntime.INSTANCE.isLoaded(), 4, null));
                            return Unit.INSTANCE;
                        }
                        ReviewStatus reviewStatus2 = ReviewStatus.LOADING;
                        if (MlcReviewerRuntime.INSTANCE.isLoaded()) {
                            str = "محرك MLC محمّل مسبقاً؛ تجهيز طلب المراجعة";
                        } else {
                            str = "تحميل Qwen3-0.6B في محرك MLC مع إبقاء llama.cpp محمّلاً";
                        }
                        dualModelOrchestrator.setReview(new ReviewSnapshot(reviewStatus2, str, null, MlcReviewerRuntime.INSTANCE.isLoaded(), 4, null));
                        String str5 = this.$prompt;
                        String str6 = this.$answer;
                        StringBuilder $this$invokeSuspend_u24lambda_u243 = new StringBuilder();
                        $this$invokeSuspend_u24lambda_u243.append("راجع إجابة المساعد التالية باختصار. اكتشف الأخطاء الواقعية أو المنطقية فقط، ولا تعِد كتابة الإجابة إن كانت سليمة.\n");
                        $this$invokeSuspend_u24lambda_u243.append("سؤال المستخدم: ").append(StringsKt.take(str5, 1000)).append("\n");
                        $this$invokeSuspend_u24lambda_u243.append("إجابة النموذج الأساسي: ").append(StringsKt.take(str6, 2800)).append("\n");
                        $this$invokeSuspend_u24lambda_u243.append("أعطِ نتيجة موجزة بالعربية مع التصحيحات الضرورية.");
                        String reviewPrompt2 = $this$invokeSuspend_u24lambda_u243.toString();
                        this.this$0.setReview(new ReviewSnapshot(ReviewStatus.REVIEWING, "Qwen3-0.6B يعمل عبر MLC؛ محرك llama.cpp الأساسي باقٍ محمّلاً", null, MlcReviewerRuntime.INSTANCE.isLoaded(), 4, null));
                        this.L$0 = SpillingKt.nullOutSpilledVariable(reviewPrompt2);
                        this.J$0 = reviewerBytes;
                        this.J$1 = available;
                        this.label = 2;
                        objReview = MlcReviewerRuntime.INSTANCE.review(this.this$0.appContext, this.$reviewerDirectory, reviewPrompt2, 128, this);
                        if (objReview == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        reviewed = (RuntimeResult) objReview;
                        if (reviewed instanceof RuntimeResult.Success) {
                            this.this$0.setReview(new ReviewSnapshot(ReviewStatus.COMPLETE, "اكتملت مراجعة Qwen الثاني؛ المحركان ما زالا محمّلين", ((RuntimeResult.Success) reviewed).getText(), MlcReviewerRuntime.INSTANCE.isLoaded()));
                        } else {
                            if (!(reviewed instanceof RuntimeResult.Failure)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String str7 = null;
                            this.this$0.setReview(new ReviewSnapshot(ReviewStatus.ERROR, "فشلت مراجعة MLC (" + ((RuntimeResult.Failure) reviewed).getCode() + "): " + ((RuntimeResult.Failure) reviewed).getMessage(), str7, MlcReviewerRuntime.INSTANCE.isLoaded(), 4, null));
                        }
                        return Unit.INSTANCE;
                    case 2:
                        long j = this.J$1;
                        long j2 = this.J$0;
                        ResultKt.throwOnFailure($result);
                        objReview = $result;
                        reviewed = (RuntimeResult) objReview;
                        if (reviewed instanceof RuntimeResult.Success) {
                            this.this$0.setReview(new ReviewSnapshot(ReviewStatus.COMPLETE, "اكتملت مراجعة Qwen الثاني؛ المحركان ما زالا محمّلين", ((RuntimeResult.Success) reviewed).getText(), MlcReviewerRuntime.INSTANCE.isLoaded()));
                        } else {
                            if (!(reviewed instanceof RuntimeResult.Failure)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String str8 = null;
                            this.this$0.setReview(new ReviewSnapshot(ReviewStatus.ERROR, "فشلت مراجعة MLC (" + ((RuntimeResult.Failure) reviewed).getCode() + "): " + ((RuntimeResult.Failure) reviewed).getMessage(), str8, MlcReviewerRuntime.INSTANCE.isLoaded(), 4, null));
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException cancelled) {
                MlcReviewerRuntime.INSTANCE.abort();
                this.this$0.setReview(new ReviewSnapshot(ReviewStatus.DEFERRED, "أُلغيت المراجعة لإعطاء الأولوية للمحادثة؛ بقي نموذج MLC محمّلاً", null, MlcReviewerRuntime.INSTANCE.isLoaded(), 4, null));
                throw cancelled;
            } catch (Exception failure) {
                DualModelOrchestrator dualModelOrchestrator2 = this.this$0;
                ReviewStatus reviewStatus3 = ReviewStatus.ERROR;
                String message = failure.getMessage();
                if (message == null) {
                    message = "غير معروف";
                }
                dualModelOrchestrator2.setReview(new ReviewSnapshot(reviewStatus3, "خطأ في محرك MLC: " + message, null, MlcReviewerRuntime.INSTANCE.isLoaded(), 4, null));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0078  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object releaseReviewerForMemoryPressure(String message, Continuation<? super Unit> continuation) {
        C04251 c04251;
        Job active;
        MlcReviewerRuntime mlcReviewerRuntime;
        String message2;
        if (continuation instanceof C04251) {
            c04251 = (C04251) continuation;
            if ((c04251.label & Integer.MIN_VALUE) != 0) {
                c04251.label -= Integer.MIN_VALUE;
            } else {
                c04251 = new C04251(continuation);
            }
        } else {
            c04251 = new C04251(continuation);
        }
        Object $result = c04251.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04251.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                active = this.reviewJob;
                cancelReview(true, message);
                if (active != null) {
                    c04251.L$0 = message;
                    c04251.L$1 = SpillingKt.nullOutSpilledVariable(active);
                    c04251.label = 1;
                    if (active.join(c04251) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                mlcReviewerRuntime = MlcReviewerRuntime.INSTANCE;
                c04251.L$0 = message;
                c04251.L$1 = SpillingKt.nullOutSpilledVariable(active);
                c04251.label = 2;
                if (mlcReviewerRuntime.release(c04251) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                message2 = message;
                setReview(new ReviewSnapshot(ReviewStatus.DEFERRED, message2, null, false, 4, null));
                return Unit.INSTANCE;
            case 1:
                active = (Job) c04251.L$1;
                message = (String) c04251.L$0;
                ResultKt.throwOnFailure($result);
                mlcReviewerRuntime = MlcReviewerRuntime.INSTANCE;
                c04251.L$0 = message;
                c04251.L$1 = SpillingKt.nullOutSpilledVariable(active);
                c04251.label = 2;
                if (mlcReviewerRuntime.release(c04251) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                message2 = message;
                setReview(new ReviewSnapshot(ReviewStatus.DEFERRED, message2, null, false, 4, null));
                return Unit.INSTANCE;
            case 2:
                String message3 = (String) c04251.L$0;
                ResultKt.throwOnFailure($result);
                message2 = message3;
                setReview(new ReviewSnapshot(ReviewStatus.DEFERRED, message2, null, false, 4, null));
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
