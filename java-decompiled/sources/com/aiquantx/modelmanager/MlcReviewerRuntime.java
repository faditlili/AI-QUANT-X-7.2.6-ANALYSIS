package com.aiquantx.modelmanager;

import ai.mlc.mlcllm.MLCEngine;
import android.content.Context;
import android.net.Uri;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.core.RuntimeMetrics;
import com.aiquantx.core.RuntimeResult;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.tvm.TypeIndex;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MlcReviewerRuntime.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0017J&\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u0010H\u0002J0\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\t2\b\b\u0002\u0010 \u001a\u00020!H\u0086@¢\u0006\u0002\u0010\"J$\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0$2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u001e\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010$2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/aiquantx/modelmanager/MlcReviewerRuntime;", "", "<init>", "()V", "gate", "Lkotlinx/coroutines/sync/Mutex;", "engine", "Lai/mlc/mlcllm/MLCEngine;", "loadedModelPath", "", "loadedModelLib", "isLoaded", "", "abort", "", "preload", "Lcom/aiquantx/core/RuntimeResult;", "context", "Landroid/content/Context;", "modelDirectory", "Ljava/io/File;", "(Landroid/content/Context;Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "importModel", "uri", "Landroid/net/Uri;", "destination", "(Landroid/content/Context;Landroid/net/Uri;Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "releaseLocked", "review", "prompt", "maxTokens", "", "(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureLoaded", "Lkotlin/Pair;", "readModelBinding", "model-manager"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class MlcReviewerRuntime {
    private static volatile MLCEngine engine;
    private static volatile String loadedModelLib;
    private static volatile String loadedModelPath;
    public static final MlcReviewerRuntime INSTANCE = new MlcReviewerRuntime();
    private static final Mutex gate = MutexKt.Mutex$default(false, 1, null);

    private MlcReviewerRuntime() {
    }

    public static final /* synthetic */ Pair access$ensureLoaded(MlcReviewerRuntime $this, Context context, File modelDirectory) {
        return $this.ensureLoaded(context, modelDirectory);
    }

    public static final /* synthetic */ MLCEngine access$getEngine$p() {
        return engine;
    }

    public static final /* synthetic */ Mutex access$getGate$p() {
        return gate;
    }

    public final boolean isLoaded() {
        return (engine == null || loadedModelPath == null || loadedModelLib == null) ? false : true;
    }

    public final void abort() {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            MlcReviewerRuntime mlcReviewerRuntime = this;
            MLCEngine mLCEngine = engine;
            if (mLCEngine != null) {
                mLCEngine.abort();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m8382constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m8382constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.modelmanager.MlcReviewerRuntime$preload$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MlcReviewerRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/aiquantx/core/RuntimeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.modelmanager.MlcReviewerRuntime$preload$2", f = "MlcReviewerRuntime.kt", i = {0, 0}, l = {220}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "I$0"})
    static final class C04272 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RuntimeResult>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ File $modelDirectory;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04272(File file, Context context, Continuation<? super C04272> continuation) {
            super(2, continuation);
            this.$modelDirectory = file;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04272(this.$modelDirectory, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RuntimeResult> continuation) {
            return ((C04272) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Mutex $this$withLock_u24default$iv;
            File file;
            Context context;
            Object owner$iv;
            RuntimeResult.Success failure;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$withLock_u24default$iv = MlcReviewerRuntime.gate;
                    file = this.$modelDirectory;
                    context = this.$context;
                    owner$iv = null;
                    this.L$0 = $this$withLock_u24default$iv;
                    this.L$1 = file;
                    this.L$2 = context;
                    this.I$0 = 0;
                    this.label = 1;
                    if ($this$withLock_u24default$iv.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    int i = this.I$0;
                    context = (Context) this.L$2;
                    file = (File) this.L$1;
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                if (MlcReviewerModelInstaller.INSTANCE.isInstalled(file)) {
                    try {
                        MlcReviewerRuntime.INSTANCE.ensureLoaded(context, file);
                        failure = new RuntimeResult.Success("تم تحميل محرك MLC وإبقاؤه جاهزاً", new RuntimeMetrics(null, null, null, null, 15, null));
                    } catch (Exception failure2) {
                        String message = failure2.getMessage();
                        if (message == null) {
                            message = "فشل تجهيز محرك MLC";
                        }
                        failure = new RuntimeResult.Failure("MLC_PRELOAD_FAILED", message);
                    } catch (LinkageError failure3) {
                        String message2 = failure3.getMessage();
                        if (message2 == null) {
                            message2 = "تعذر ربط مكتبات MLC/OpenCL";
                        }
                        failure = new RuntimeResult.Failure("MLC_NATIVE_LINK_ERROR", message2);
                    }
                } else {
                    failure = new RuntimeResult.Failure("MLC_REVIEWER_NOT_INSTALLED", "حزمة Qwen3-0.6B الخاصة بمحرك MLC غير مثبتة أو غير مكتملة");
                }
                $this$withLock_u24default$iv.unlock(owner$iv);
                return failure;
            } catch (Throwable th) {
                $this$withLock_u24default$iv.unlock(owner$iv);
                throw th;
            }
        }
    }

    public final Object preload(Context context, File modelDirectory, Continuation<? super RuntimeResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04272(modelDirectory, context, null), continuation);
    }

    /* JADX INFO: renamed from: com.aiquantx.modelmanager.MlcReviewerRuntime$release$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MlcReviewerRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/aiquantx/core/RuntimeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.modelmanager.MlcReviewerRuntime$release$2", f = "MlcReviewerRuntime.kt", i = {0, 0}, l = {220}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "I$0"})
    static final class C04282 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RuntimeResult>, Object> {
        int I$0;
        Object L$0;
        int label;

        C04282(Continuation<? super C04282> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04282(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RuntimeResult> continuation) {
            return ((C04282) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Mutex $this$withLock_u24default$iv;
            Object owner$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$withLock_u24default$iv = MlcReviewerRuntime.gate;
                    owner$iv = null;
                    this.L$0 = $this$withLock_u24default$iv;
                    this.I$0 = 0;
                    this.label = 1;
                    if ($this$withLock_u24default$iv.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    int i = this.I$0;
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                return MlcReviewerRuntime.INSTANCE.releaseLocked();
            } finally {
                $this$withLock_u24default$iv.unlock(owner$iv);
            }
        }
    }

    public final Object release(Continuation<? super RuntimeResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04282(null), continuation);
    }

    /* JADX INFO: renamed from: com.aiquantx.modelmanager.MlcReviewerRuntime$importModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: MlcReviewerRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/aiquantx/core/RuntimeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.modelmanager.MlcReviewerRuntime$importModel$2", f = "MlcReviewerRuntime.kt", i = {0, 0, 1, 1, 1, 1}, l = {220, TypeIndex.kTVMFFIShape}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "released", "$i$f$withLock", "$i$a$-withLock$default-MlcReviewerRuntime$importModel$2$1"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0", "I$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RuntimeResult>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ File $destination;
        final /* synthetic */ Uri $uri;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Uri uri, File file, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$uri = uri;
            this.$destination = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$uri, this.$destination, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RuntimeResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x007d  */
        /* JADX WARN: Code duplicated, block: B:20:0x007e A[Catch: all -> 0x00b4, TryCatch #0 {all -> 0x00b4, blocks: (B:17:0x0073, B:20:0x007e, B:22:0x0082, B:30:0x00ae, B:31:0x00b3), top: B:36:0x0073 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x0082 A[Catch: all -> 0x00b4, TRY_LEAVE, TryCatch #0 {all -> 0x00b4, blocks: (B:17:0x0073, B:20:0x007e, B:22:0x0082, B:30:0x00ae, B:31:0x00b3), top: B:36:0x0073 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x009e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x009f  */
        /* JADX WARN: Code duplicated, block: B:30:0x00ae A[Catch: all -> 0x00b4, TRY_ENTER, TryCatch #0 {all -> 0x00b4, blocks: (B:17:0x0073, B:20:0x007e, B:22:0x0082, B:30:0x00ae, B:31:0x00b3), top: B:36:0x0073 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            File file;
            Mutex $this$withLock_u24default$iv;
            int $i$f$withLock;
            Uri uri;
            Object owner$iv;
            Context context;
            Mutex $this$withLock_u24default$iv2;
            RuntimeResult released;
            Object objImportModel;
            int i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Mutex $this$withLock_u24default$iv3 = MlcReviewerRuntime.gate;
                    Context context2 = this.$context;
                    Uri uri2 = this.$uri;
                    file = this.$destination;
                    this.L$0 = $this$withLock_u24default$iv3;
                    this.L$1 = context2;
                    this.L$2 = uri2;
                    this.L$3 = file;
                    this.I$0 = 0;
                    this.label = 1;
                    if ($this$withLock_u24default$iv3.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                    $i$f$withLock = 0;
                    uri = uri2;
                    owner$iv = null;
                    context = context2;
                    try {
                        released = MlcReviewerRuntime.INSTANCE.releaseLocked();
                        if (!(released instanceof RuntimeResult.Failure)) {
                            if (released instanceof RuntimeResult.Success) {
                                throw new NoWhenBranchMatchedException();
                            }
                            MlcReviewerModelInstaller mlcReviewerModelInstaller = MlcReviewerModelInstaller.INSTANCE;
                            this.L$0 = $this$withLock_u24default$iv;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(released);
                            this.L$2 = null;
                            this.L$3 = null;
                            this.I$0 = $i$f$withLock;
                            this.I$1 = 0;
                            this.label = 2;
                            objImportModel = mlcReviewerModelInstaller.importModel(context, uri, file, this);
                            if (objImportModel == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                            i = 0;
                            released = (RuntimeResult) objImportModel;
                            $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        }
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return released;
                    } catch (Throwable th) {
                        th = th;
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                        $this$withLock_u24default$iv2.unlock(owner$iv);
                        throw th;
                    }
                case 1:
                    $i$f$withLock = this.I$0;
                    file = (File) this.L$3;
                    Uri uri3 = (Uri) this.L$2;
                    Context context3 = (Context) this.L$1;
                    $this$withLock_u24default$iv = (Mutex) this.L$0;
                    ResultKt.throwOnFailure($result);
                    uri = uri3;
                    owner$iv = null;
                    context = context3;
                    released = MlcReviewerRuntime.INSTANCE.releaseLocked();
                    if (!(released instanceof RuntimeResult.Failure)) {
                        if (released instanceof RuntimeResult.Success) {
                            throw new NoWhenBranchMatchedException();
                        }
                        MlcReviewerModelInstaller mlcReviewerModelInstaller2 = MlcReviewerModelInstaller.INSTANCE;
                        this.L$0 = $this$withLock_u24default$iv;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(released);
                        this.L$2 = null;
                        this.L$3 = null;
                        this.I$0 = $i$f$withLock;
                        this.I$1 = 0;
                        this.label = 2;
                        objImportModel = mlcReviewerModelInstaller2.importModel(context, uri, file, this);
                        if (objImportModel == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                        i = 0;
                        released = (RuntimeResult) objImportModel;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                    }
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return released;
                case 2:
                    i = this.I$1;
                    int i2 = this.I$0;
                    owner$iv = null;
                    $this$withLock_u24default$iv2 = (Mutex) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objImportModel = $result;
                        released = (RuntimeResult) objImportModel;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return released;
                    } catch (Throwable th2) {
                        th = th2;
                        $this$withLock_u24default$iv2.unlock(owner$iv);
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object importModel(Context context, Uri uri, File destination, Continuation<? super RuntimeResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, uri, destination, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RuntimeResult releaseLocked() {
        Object objM8382constructorimpl;
        Object terminateResult;
        MLCEngine active = engine;
        if (active == null) {
            loadedModelPath = null;
            loadedModelLib = null;
            return new RuntimeResult.Success("MLC reviewer already released", new RuntimeMetrics(null, null, null, null, 15, null));
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            MlcReviewerRuntime mlcReviewerRuntime = this;
            active.unload();
            objM8382constructorimpl = Result.m8382constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8382constructorimpl = Result.m8382constructorimpl(ResultKt.createFailure(th));
        }
        Object unloadResult = objM8382constructorimpl;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            MlcReviewerRuntime mlcReviewerRuntime2 = this;
            active.terminate();
            terminateResult = Result.m8382constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            terminateResult = Result.m8382constructorimpl(ResultKt.createFailure(th2));
        }
        engine = null;
        loadedModelPath = null;
        loadedModelLib = null;
        Throwable failure = Result.m8385exceptionOrNullimpl(unloadResult);
        if (failure != null) {
            Throwable p0 = Result.m8385exceptionOrNullimpl(terminateResult);
            if (p0 != null) {
                failure.addSuppressed(p0);
            }
            if (failure instanceof LinkageError) {
                String message = ((LinkageError) failure).getMessage();
                if (message == null) {
                    message = "تعذر ربط مكتبة MLC أثناء التحرير";
                }
                return new RuntimeResult.Failure("MLC_NATIVE_LINK_ERROR", message);
            }
            String message2 = failure.getMessage();
            if (message2 == null) {
                message2 = "تعذر تحرير نموذج MLC";
            }
            return new RuntimeResult.Failure("MLC_UNLOAD_FAILED", message2);
        }
        Throwable terminateFailure = Result.m8385exceptionOrNullimpl(terminateResult);
        if (terminateFailure == null) {
            return new RuntimeResult.Success("تم تحرير ذاكرة نموذج MLC وإيقاف عاملي الخلفية", new RuntimeMetrics(null, null, null, null, 15, null));
        }
        String message3 = terminateFailure.getMessage();
        if (message3 == null) {
            message3 = "تعذر إيقاف عاملي خلفية MLC";
        }
        return new RuntimeResult.Failure("MLC_UNLOAD_FAILED", message3);
    }

    public static /* synthetic */ Object review$default(MlcReviewerRuntime mlcReviewerRuntime, Context context, File file, String str, int i, Continuation continuation, int i2, Object obj) {
        int i3;
        if ((i2 & 8) == 0) {
            i3 = i;
        } else {
            i3 = 128;
        }
        return mlcReviewerRuntime.review(context, file, str, i3, continuation);
    }

    /* JADX INFO: renamed from: com.aiquantx.modelmanager.MlcReviewerRuntime$review$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MlcReviewerRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/aiquantx/core/RuntimeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.modelmanager.MlcReviewerRuntime$review$2", f = "MlcReviewerRuntime.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {220, 140, 148}, m = "invokeSuspend", n = {"$this$withContext", "$this$withLock_u24default$iv", "$i$f$withLock", "$this$withContext", "$this$withLock_u24default$iv", "modelId", "messages", "instance", "$i$f$withLock", "$i$a$-withLock$default-MlcReviewerRuntime$review$2$1", "started", "$this$withContext", "$this$withLock_u24default$iv", "modelId", "messages", "instance", "stream", "$i$f$withLock", "$i$a$-withLock$default-MlcReviewerRuntime$review$2$1", "started"}, s = {"L$0", "L$1", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0"})
    static final class C04292 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RuntimeResult>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $maxTokens;
        final /* synthetic */ File $modelDirectory;
        final /* synthetic */ String $prompt;
        int I$0;
        int I$1;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04292(File file, Context context, String str, int i, Continuation<? super C04292> continuation) {
            super(2, continuation);
            this.$modelDirectory = file;
            this.$context = context;
            this.$prompt = str;
            this.$maxTokens = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04292 c04292 = new C04292(this.$modelDirectory, this.$context, this.$prompt, this.$maxTokens, continuation);
            c04292.L$0 = obj;
            return c04292;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RuntimeResult> continuation) {
            return ((C04292) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /*  JADX ERROR: Type inference failed
            jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11181. Try increasing type updates limit count.
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r37) {
            /*
                Method dump skipped, instruction units count: 1118
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aiquantx.modelmanager.MlcReviewerRuntime.C04292.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object review(Context context, File modelDirectory, String prompt, int maxTokens, Continuation<? super RuntimeResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04292(modelDirectory, context, prompt, maxTokens, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<String, String> ensureLoaded(Context context, File modelDirectory) throws IOException {
        Pair<String, String> modelBinding = readModelBinding(context);
        if (modelBinding == null) {
            throw new IllegalStateException("تعذر العثور على ربط مكتبة Qwen3-0.6B داخل حزمة MLC".toString());
        }
        String modelId = modelBinding.component1();
        String modelLib = modelBinding.component2();
        String modelPath = modelDirectory.getCanonicalPath();
        MLCEngine it = engine;
        if (it == null) {
            it = new MLCEngine();
            engine = it;
        }
        if (!Intrinsics.areEqual(loadedModelPath, modelPath) || !Intrinsics.areEqual(loadedModelLib, modelLib)) {
            Intrinsics.checkNotNull(modelPath);
            it.reload(modelPath, modelLib);
            loadedModelPath = modelPath;
            loadedModelLib = modelLib;
        }
        return TuplesKt.to(modelId, modelLib);
    }

    private final Pair<String, String> readModelBinding(Context context) {
        Object objM8382constructorimpl;
        Pair pair;
        try {
            Result.Companion companion = Result.INSTANCE;
            MlcReviewerRuntime mlcReviewerRuntime = this;
            InputStream inputStreamOpen = context.getAssets().open("mlc-app-config.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it = bufferedReader;
                String configText = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(bufferedReader, null);
                JSONArray modelList = new JSONObject(configText).optJSONArray("model_list");
                if (modelList == null) {
                    pair = null;
                } else {
                    int index = 0;
                    int length = modelList.length();
                    while (true) {
                        if (index < length) {
                            JSONObject item = modelList.optJSONObject(index);
                            if (item != null) {
                                String modelId = item.optString("model_id");
                                String modelLib = item.optString("model_lib");
                                Intrinsics.checkNotNull(modelId);
                                if (StringsKt.isBlank(modelId)) {
                                    continue;
                                } else {
                                    Intrinsics.checkNotNull(modelLib);
                                    if (!StringsKt.isBlank(modelLib)) {
                                        pair = TuplesKt.to(modelId, modelLib);
                                        break;
                                    }
                                }
                            }
                            index++;
                        } else {
                            pair = null;
                            break;
                        }
                    }
                }
                objM8382constructorimpl = Result.m8382constructorimpl(pair);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8382constructorimpl = Result.m8382constructorimpl(ResultKt.createFailure(th3));
        }
        return (Pair) (Result.m8388isFailureimpl(objM8382constructorimpl) ? null : objM8382constructorimpl);
    }
}
