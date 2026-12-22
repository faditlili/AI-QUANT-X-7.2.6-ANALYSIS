package com.aiquantx.modelmanager;

import android.content.Context;
import android.net.Uri;
import android.os.StatFs;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.airuntime.NativeRuntime;
import com.aiquantx.airuntime.QwenNativeRuntime;
import com.aiquantx.core.ModelDescriptor;
import com.aiquantx.core.RuntimeMetrics;
import com.aiquantx.core.RuntimeResult;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: QwenRuntimeProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019J*\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001cJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010!J(\u0010\"\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'H\u0086@¢\u0006\u0002\u0010(J\u0018\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+H\u0002J\u0006\u0010-\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/aiquantx/modelmanager/QwenRuntimeProvider;", "", "<init>", "()V", "RESERVE_BYTES", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "mutableInstallState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "installState", "Lkotlinx/coroutines/flow/StateFlow;", "getInstallState", "()Lkotlinx/coroutines/flow/StateFlow;", "modelFileMutex", "Lkotlinx/coroutines/sync/Mutex;", "instance", "Lcom/aiquantx/modelmanager/ModelSessionController;", "dualInstance", "Lcom/aiquantx/modelmanager/DualModelOrchestrator;", "installStarted", "", "initialize", "context", "Landroid/content/Context;", "orchestrator", "contextTokens", "Lkotlin/Function0;", "", "availableRamBytes", "prepareLocalModel", "", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "importModel", "Lcom/aiquantx/core/RuntimeResult;", "uri", "Landroid/net/Uri;", "model", "Lcom/aiquantx/core/ModelDescriptor;", "(Landroid/content/Context;Landroid/net/Uri;Lcom/aiquantx/core/ModelDescriptor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "moveIntoPlace", "temporary", "Ljava/io/File;", "target", "controller", "model-manager"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class QwenRuntimeProvider {
    private static final long RESERVE_BYTES = 134217728;
    private static volatile DualModelOrchestrator dualInstance;
    private static volatile boolean installStarted;
    private static volatile ModelSessionController instance;
    public static final QwenRuntimeProvider INSTANCE = new QwenRuntimeProvider();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    private static final MutableStateFlow<String> mutableInstallState = StateFlowKt.MutableStateFlow("جارٍ التحقق من نموذج Qwen المحلي…");
    private static final StateFlow<String> installState = FlowKt.asStateFlow(mutableInstallState);
    private static final Mutex modelFileMutex = MutexKt.Mutex$default(false, 1, null);

    /* JADX INFO: renamed from: com.aiquantx.modelmanager.QwenRuntimeProvider$prepareLocalModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: QwenRuntimeProvider.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.modelmanager.QwenRuntimeProvider", f = "QwenRuntimeProvider.kt", i = {0, 0, 0}, l = {190}, m = "prepareLocalModel", n = {"context", "$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "L$1", "I$0"})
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
            return QwenRuntimeProvider.this.prepareLocalModel(null, this);
        }
    }

    private QwenRuntimeProvider() {
    }

    public final StateFlow<String> getInstallState() {
        return installState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ModelSessionController initialize(Context context) {
        ModelSessionController modelSessionController;
        Intrinsics.checkNotNullParameter(context, "context");
        ModelSessionController modelSessionController2 = instance;
        if (modelSessionController2 != null) {
            return modelSessionController2;
        }
        Context applicationContext = context.getApplicationContext();
        synchronized (this) {
            modelSessionController = instance;
            NativeRuntime nativeRuntime = null;
            Object[] objArr = 0;
            if (modelSessionController == null) {
                QwenNativeRuntime qwenNativeRuntime = new QwenNativeRuntime(nativeRuntime, 0, 3, objArr == true ? 1 : 0);
                File file = new File(applicationContext.getFilesDir(), "models");
                file.mkdirs();
                ModelSessionController modelSessionController3 = new ModelSessionController(qwenNativeRuntime, file, null, 4, null);
                instance = modelSessionController3;
                modelSessionController = modelSessionController3;
            }
        }
        synchronized (this) {
            if (!installStarted) {
                installStarted = true;
                BuildersKt__Builders_commonKt.launch$default(scope, null, null, new QwenRuntimeProvider$initialize$2$1(applicationContext, null), 3, null);
            }
            Unit unit = Unit.INSTANCE;
        }
        return modelSessionController;
    }

    public final DualModelOrchestrator orchestrator(Context context, Function0<Integer> contextTokens, Function0<Long> availableRamBytes) throws Throwable {
        DualModelOrchestrator it;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contextTokens, "contextTokens");
        Intrinsics.checkNotNullParameter(availableRamBytes, "availableRamBytes");
        Context app = context.getApplicationContext();
        Intrinsics.checkNotNull(app);
        ModelSessionController controller = initialize(app);
        synchronized (this) {
            try {
                DualModelOrchestrator existing = dualInstance;
                if (existing != null) {
                    try {
                        existing.updateRuntimeProviders(contextTokens, availableRamBytes);
                        it = existing;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } else {
                    File $this$orchestrator_u24lambda_u247_u24lambda_u245 = new File(app.getFilesDir(), "models");
                    $this$orchestrator_u24lambda_u247_u24lambda_u245.mkdirs();
                    Unit unit = Unit.INSTANCE;
                    try {
                        it = new DualModelOrchestrator(app, controller, $this$orchestrator_u24lambda_u247_u24lambda_u245, contextTokens, availableRamBytes, null, 32, null);
                        dualInstance = it;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                return it;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object prepareLocalModel(Context context, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        String str;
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
                $this$withLock_u24default$iv = modelFileMutex;
                owner$iv = null;
                anonymousClass1.L$0 = context;
                anonymousClass1.L$1 = $this$withLock_u24default$iv;
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                if ($this$withLock_u24default$iv.lock(null, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = anonymousClass1.I$0;
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) anonymousClass1.L$1;
                context = (Context) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            File $this$prepareLocalModel_u24lambda_u249_u24lambda_u248 = new File(context.getFilesDir(), "models");
            $this$prepareLocalModel_u24lambda_u249_u24lambda_u248.mkdirs();
            File target = new File($this$prepareLocalModel_u24lambda_u249_u24lambda_u248, ModelCatalog.QWEN_FILE_NAME);
            try {
                if (target.isFile() && target.length() == ModelCatalog.QWEN_SIZE_BYTES && ModelFileVerifier.INSTANCE.isValidGguf(target)) {
                    mutableInstallState.setValue("نموذج Qwen المحلي موجود؛ التحقق النهائي من البصمة سيتم أثناء التحميل.");
                } else {
                    MutableStateFlow<String> mutableStateFlow = mutableInstallState;
                    if (target.exists()) {
                        str = "ملف Qwen المحلي غير مطابق للحجم أو ترويسة GGUF؛ استورد ملف GGUF المعتمد مجدداً.";
                    } else {
                        str = "لم يتم العثور على نموذج Qwen محلي؛ استورد ملف GGUF المعتمد من إدارة النموذج.";
                    }
                    mutableStateFlow.setValue(str);
                }
            } catch (CancellationException cancelled) {
                throw cancelled;
            } catch (Exception failure) {
                MutableStateFlow<String> mutableStateFlow2 = mutableInstallState;
                String message = failure.getMessage();
                if (message == null) {
                    message = "خطأ غير معروف";
                }
                mutableStateFlow2.setValue("تعذر التحقق من نموذج Qwen المحلي: " + message);
            }
            Unit unit = Unit.INSTANCE;
            $this$withLock_u24default$iv.unlock(owner$iv);
            return unit;
        } catch (Throwable th) {
            $this$withLock_u24default$iv.unlock(owner$iv);
            throw th;
        }
    }

    public static /* synthetic */ Object importModel$default(QwenRuntimeProvider qwenRuntimeProvider, Context context, Uri uri, ModelDescriptor modelDescriptor, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            modelDescriptor = ModelCatalog.INSTANCE.getQwen();
        }
        return qwenRuntimeProvider.importModel(context, uri, modelDescriptor, continuation);
    }

    /* JADX INFO: renamed from: com.aiquantx.modelmanager.QwenRuntimeProvider$importModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: QwenRuntimeProvider.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/aiquantx/core/RuntimeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.modelmanager.QwenRuntimeProvider$importModel$2", f = "QwenRuntimeProvider.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {190, 119}, m = "invokeSuspend", n = {"$this$withContext", "$this$withLock_u24default$iv", "$i$f$withLock", "$this$withContext", "$this$withLock_u24default$iv", "target", "temporary", "previousInstallState", "directory", "$i$f$withLock", "$i$a$-withLock$default-QwenRuntimeProvider$importModel$2$1"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RuntimeResult>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ ModelDescriptor $model;
        final /* synthetic */ Uri $uri;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ModelDescriptor modelDescriptor, Context context, Uri uri, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$model = modelDescriptor;
            this.$context = context;
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$model, this.$context, this.$uri, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RuntimeResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x02a5 A[Catch: all -> 0x0353, Exception -> 0x035a, CancellationException -> 0x0360, TryCatch #21 {CancellationException -> 0x0360, Exception -> 0x035a, all -> 0x0353, blocks: (B:92:0x0273, B:97:0x0283, B:99:0x029d, B:101:0x02a5, B:103:0x02c3, B:104:0x02cc, B:110:0x02f7, B:111:0x0302, B:112:0x0303, B:113:0x030f, B:114:0x0310, B:115:0x031c, B:134:0x034f, B:135:0x0352), top: B:217:0x01e1 }] */
        /* JADX WARN: Code duplicated, block: B:103:0x02c3 A[Catch: all -> 0x0353, Exception -> 0x035a, CancellationException -> 0x0360, TryCatch #21 {CancellationException -> 0x0360, Exception -> 0x035a, all -> 0x0353, blocks: (B:92:0x0273, B:97:0x0283, B:99:0x029d, B:101:0x02a5, B:103:0x02c3, B:104:0x02cc, B:110:0x02f7, B:111:0x0302, B:112:0x0303, B:113:0x030f, B:114:0x0310, B:115:0x031c, B:134:0x034f, B:135:0x0352), top: B:217:0x01e1 }] */
        /* JADX WARN: Code duplicated, block: B:109:0x02f6  */
        /* JADX WARN: Code duplicated, block: B:112:0x0303 A[Catch: all -> 0x0353, Exception -> 0x035a, CancellationException -> 0x0360, TryCatch #21 {CancellationException -> 0x0360, Exception -> 0x035a, all -> 0x0353, blocks: (B:92:0x0273, B:97:0x0283, B:99:0x029d, B:101:0x02a5, B:103:0x02c3, B:104:0x02cc, B:110:0x02f7, B:111:0x0302, B:112:0x0303, B:113:0x030f, B:114:0x0310, B:115:0x031c, B:134:0x034f, B:135:0x0352), top: B:217:0x01e1 }] */
        /* JADX WARN: Code duplicated, block: B:114:0x0310 A[Catch: all -> 0x0353, Exception -> 0x035a, CancellationException -> 0x0360, TryCatch #21 {CancellationException -> 0x0360, Exception -> 0x035a, all -> 0x0353, blocks: (B:92:0x0273, B:97:0x0283, B:99:0x029d, B:101:0x02a5, B:103:0x02c3, B:104:0x02cc, B:110:0x02f7, B:111:0x0302, B:112:0x0303, B:113:0x030f, B:114:0x0310, B:115:0x031c, B:134:0x034f, B:135:0x0352), top: B:217:0x01e1 }] */
        /* JADX WARN: Code duplicated, block: B:154:0x03a1 A[Catch: all -> 0x040d, TryCatch #20 {all -> 0x040d, blocks: (B:152:0x0391, B:154:0x03a1, B:156:0x03b5, B:158:0x03bb, B:165:0x03e4, B:161:0x03c9, B:164:0x03d1, B:166:0x03e7, B:169:0x03f3, B:178:0x040c), top: B:208:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:156:0x03b5 A[Catch: all -> 0x040d, TryCatch #20 {all -> 0x040d, blocks: (B:152:0x0391, B:154:0x03a1, B:156:0x03b5, B:158:0x03bb, B:165:0x03e4, B:161:0x03c9, B:164:0x03d1, B:166:0x03e7, B:169:0x03f3, B:178:0x040c), top: B:208:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:161:0x03c9 A[Catch: all -> 0x040d, TryCatch #20 {all -> 0x040d, blocks: (B:152:0x0391, B:154:0x03a1, B:156:0x03b5, B:158:0x03bb, B:165:0x03e4, B:161:0x03c9, B:164:0x03d1, B:166:0x03e7, B:169:0x03f3, B:178:0x040c), top: B:208:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:163:0x03cf  */
        /* JADX WARN: Code duplicated, block: B:168:0x03f1  */
        /* JADX WARN: Code duplicated, block: B:199:0x01f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:204:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:220:0x025e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:221:0x0251 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:0x00c8 A[Catch: all -> 0x0415, TRY_ENTER, TRY_LEAVE, TryCatch #24 {all -> 0x0415, blocks: (B:21:0x00a4, B:27:0x00c8), top: B:211:0x00a4 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x011f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x0120  */
        /* JADX WARN: Code duplicated, block: B:34:0x012b A[Catch: all -> 0x004a, Exception -> 0x004f, CancellationException -> 0x0054, TRY_ENTER, TRY_LEAVE, TryCatch #22 {CancellationException -> 0x0054, Exception -> 0x004f, all -> 0x004a, blocks: (B:7:0x0043, B:34:0x012b, B:42:0x015c, B:44:0x016c, B:45:0x0173, B:50:0x0196, B:54:0x01ab, B:61:0x01d8), top: B:216:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0142 A[Catch: all -> 0x0367, Exception -> 0x0370, CancellationException -> 0x0378, TRY_ENTER, TRY_LEAVE, TryCatch #23 {CancellationException -> 0x0378, Exception -> 0x0370, all -> 0x0367, blocks: (B:32:0x0125, B:39:0x0142, B:48:0x0186, B:51:0x019f, B:58:0x01c9, B:64:0x01e1, B:63:0x01dc), top: B:214:0x0125 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x015c A[Catch: all -> 0x004a, Exception -> 0x004f, CancellationException -> 0x0054, TRY_ENTER, TryCatch #22 {CancellationException -> 0x0054, Exception -> 0x004f, all -> 0x004a, blocks: (B:7:0x0043, B:34:0x012b, B:42:0x015c, B:44:0x016c, B:45:0x0173, B:50:0x0196, B:54:0x01ab, B:61:0x01d8), top: B:216:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x016c A[Catch: all -> 0x004a, Exception -> 0x004f, CancellationException -> 0x0054, TryCatch #22 {CancellationException -> 0x0054, Exception -> 0x004f, all -> 0x004a, blocks: (B:7:0x0043, B:34:0x012b, B:42:0x015c, B:44:0x016c, B:45:0x0173, B:50:0x0196, B:54:0x01ab, B:61:0x01d8), top: B:216:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0186 A[Catch: all -> 0x0367, Exception -> 0x0370, CancellationException -> 0x0378, TRY_ENTER, TRY_LEAVE, TryCatch #23 {CancellationException -> 0x0378, Exception -> 0x0370, all -> 0x0367, blocks: (B:32:0x0125, B:39:0x0142, B:48:0x0186, B:51:0x019f, B:58:0x01c9, B:64:0x01e1, B:63:0x01dc), top: B:214:0x0125 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0196 A[Catch: all -> 0x004a, Exception -> 0x004f, CancellationException -> 0x0054, TRY_ENTER, TRY_LEAVE, TryCatch #22 {CancellationException -> 0x0054, Exception -> 0x004f, all -> 0x004a, blocks: (B:7:0x0043, B:34:0x012b, B:42:0x015c, B:44:0x016c, B:45:0x0173, B:50:0x0196, B:54:0x01ab, B:61:0x01d8), top: B:216:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x01a9  */
        /* JADX WARN: Code duplicated, block: B:57:0x01c8  */
        /* JADX WARN: Code duplicated, block: B:61:0x01d8 A[Catch: all -> 0x004a, Exception -> 0x004f, CancellationException -> 0x0054, TRY_ENTER, TRY_LEAVE, TryCatch #22 {CancellationException -> 0x0054, Exception -> 0x004f, all -> 0x004a, blocks: (B:7:0x0043, B:34:0x012b, B:42:0x015c, B:44:0x016c, B:45:0x0173, B:50:0x0196, B:54:0x01ab, B:61:0x01d8), top: B:216:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x01dc A[Catch: all -> 0x0367, Exception -> 0x0370, CancellationException -> 0x0378, TRY_ENTER, TryCatch #23 {CancellationException -> 0x0378, Exception -> 0x0370, all -> 0x0367, blocks: (B:32:0x0125, B:39:0x0142, B:48:0x0186, B:51:0x019f, B:58:0x01c9, B:64:0x01e1, B:63:0x01dc), top: B:214:0x0125 }] */
        /* JADX WARN: Code duplicated, block: B:71:0x0207 A[Catch: all -> 0x0343, TRY_ENTER, TRY_LEAVE, TryCatch #16 {all -> 0x0343, blocks: (B:65:0x01e4, B:71:0x0207), top: B:206:0x01e4 }] */
        /* JADX WARN: Code duplicated, block: B:80:0x022b  */
        /* JADX WARN: Code duplicated, block: B:83:0x023e  */
        /* JADX WARN: Code duplicated, block: B:84:0x0240  */
        /* JADX WARN: Code duplicated, block: B:86:0x0243 A[Catch: all -> 0x031d, LOOP:0: B:76:0x021e->B:86:0x0243, LOOP_END, TryCatch #26 {all -> 0x031d, blocks: (B:81:0x0236, B:86:0x0243, B:87:0x0251, B:88:0x025d, B:89:0x025e), top: B:213:0x0236 }] */
        /* JADX WARN: Code duplicated, block: B:94:0x027e  */
        /* JADX WARN: Code duplicated, block: B:95:0x0280  */
        /* JADX WARN: Code duplicated, block: B:97:0x0283 A[Catch: all -> 0x0353, Exception -> 0x035a, CancellationException -> 0x0360, TryCatch #21 {CancellationException -> 0x0360, Exception -> 0x035a, all -> 0x0353, blocks: (B:92:0x0273, B:97:0x0283, B:99:0x029d, B:101:0x02a5, B:103:0x02c3, B:104:0x02cc, B:110:0x02f7, B:111:0x0302, B:112:0x0303, B:113:0x030f, B:114:0x0310, B:115:0x031c, B:134:0x034f, B:135:0x0352), top: B:217:0x01e1 }] */
        /* JADX WARN: Code duplicated, block: B:99:0x029d A[Catch: all -> 0x0353, Exception -> 0x035a, CancellationException -> 0x0360, TryCatch #21 {CancellationException -> 0x0360, Exception -> 0x035a, all -> 0x0353, blocks: (B:92:0x0273, B:97:0x0283, B:99:0x029d, B:101:0x02a5, B:103:0x02c3, B:104:0x02cc, B:110:0x02f7, B:111:0x0302, B:112:0x0303, B:113:0x030f, B:114:0x0310, B:115:0x031c, B:134:0x034f, B:135:0x0352), top: B:217:0x01e1 }] */
        /* JADX WARN: Not initialized variable reg: 26, insn: 0x0354: MOVE (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
          (r26 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('$i$a$-withLock$default-QwenRuntimeProvider$importModel$2$1' int)])
        , block:B:137:0x0354 */
        /* JADX WARN: Not initialized variable reg: 26, insn: 0x035b: MOVE (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
          (r26 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('$i$a$-withLock$default-QwenRuntimeProvider$importModel$2$1' int)])
        , block:B:139:0x035b */
        /* JADX WARN: Not initialized variable reg: 26, insn: 0x0361: MOVE (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
          (r26 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('$i$a$-withLock$default-QwenRuntimeProvider$importModel$2$1' int)])
        , block:B:141:0x0361 */
        /* JADX WARN: Not initialized variable reg: 27, insn: 0x0356: MOVE (r5 I:??[OBJECT, ARRAY]) = (r27 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]), block:B:137:0x0354 */
        /* JADX WARN: Not initialized variable reg: 27, insn: 0x035d: MOVE (r5 I:??[OBJECT, ARRAY]) = (r27 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]), block:B:139:0x035b */
        /* JADX WARN: Not initialized variable reg: 27, insn: 0x0363: MOVE (r5 I:??[OBJECT, ARRAY]) = (r27 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]), block:B:141:0x0361 */
        /* JADX WARN: Not initialized variable reg: 5, insn: 0x0413: MOVE (r3 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]), block:B:183:0x0413 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Mutex $this$withLock_u24default$iv;
            Mutex $this$withLock_u24default$iv2;
            File temporary;
            Object owner$iv;
            ModelDescriptor modelDescriptor;
            Context context;
            Uri uri;
            int $i$f$withLock;
            RuntimeResult.Failure failure;
            File directory;
            File target;
            String previousInstallState;
            String previousInstallState2;
            Object objStop;
            Uri uri2;
            int count;
            File directory2;
            String message;
            String message2;
            String str;
            RuntimeResult stopped;
            long available;
            InputStream inputStreamOpenInputStream;
            InputStream input;
            MessageDigest digest;
            long copied;
            BufferedInputStream bufferedInputStream;
            Mutex $this$withLock_u24default$iv3;
            BufferedInputStream bufferedInputStream2;
            Throwable th;
            BufferedInputStream source;
            BufferedOutputStream bufferedOutputStream;
            Throwable th2;
            BufferedOutputStream output;
            byte[] buffer;
            int i;
            BufferedInputStream source2;
            int count2;
            Mutex $this$withLock_u24default$iv4;
            boolean z;
            ModelFileVerifier modelFileVerifier;
            byte[] bArrDigest;
            InputStream input2;
            Mutex $this$withLock_u24default$iv5;
            boolean z2;
            CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            $this$withLock_u24default$iv2 = QwenRuntimeProvider.modelFileMutex;
                            ModelDescriptor modelDescriptor2 = this.$model;
                            Context context2 = this.$context;
                            Uri uri3 = this.$uri;
                            this.L$0 = $this$withContext;
                            this.L$1 = $this$withLock_u24default$iv2;
                            this.L$2 = modelDescriptor2;
                            this.L$3 = context2;
                            this.L$4 = uri3;
                            this.I$0 = 0;
                            this.label = 1;
                            if ($this$withLock_u24default$iv2.lock(null, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            modelDescriptor = modelDescriptor2;
                            context = context2;
                            uri = uri3;
                            $i$f$withLock = 0;
                            owner$iv = null;
                            try {
                                if (!Intrinsics.areEqual(ModelCatalog.INSTANCE.byId(modelDescriptor.getId()), modelDescriptor)) {
                                    directory = new File(context.getApplicationContext().getFilesDir(), "models");
                                    directory.mkdirs();
                                    target = new File(directory, modelDescriptor.getFileName());
                                    temporary = new File(directory, ".model-import.part");
                                    previousInstallState = (String) QwenRuntimeProvider.mutableInstallState.getValue();
                                    temporary.delete();
                                    try {
                                        ModelSessionController modelSessionControllerController = QwenRuntimeProvider.INSTANCE.controller();
                                        this.L$0 = $this$withContext;
                                        this.L$1 = $this$withLock_u24default$iv2;
                                        this.L$2 = modelDescriptor;
                                        this.L$3 = context;
                                        this.L$4 = uri;
                                        this.L$5 = target;
                                        this.L$6 = temporary;
                                        this.L$7 = previousInstallState;
                                        this.L$8 = directory;
                                        this.I$0 = $i$f$withLock;
                                        this.I$1 = 0;
                                        this.label = 2;
                                        objStop = modelSessionControllerController.stop(this);
                                        if (objStop == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        uri2 = uri;
                                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv2;
                                        count = 0;
                                        directory2 = directory;
                                        previousInstallState2 = previousInstallState;
                                        try {
                                            stopped = (RuntimeResult) objStop;
                                            try {
                                                if (stopped instanceof RuntimeResult.Failure) {
                                                    QwenRuntimeProvider.mutableInstallState.setValue(previousInstallState2);
                                                    temporary.delete();
                                                    failure = stopped;
                                                } else {
                                                    available = new StatFs(directory2.getAbsolutePath()).getAvailableBytes();
                                                    if (available < modelDescriptor.getExpectedSizeBytes() + QwenRuntimeProvider.RESERVE_BYTES) {
                                                        if (modelDescriptor.getId() == ModelCatalog.INSTANCE.getQwen().getId()) {
                                                            QwenRuntimeProvider.mutableInstallState.setValue(previousInstallState2);
                                                        }
                                                        failure = new RuntimeResult.Failure("INSUFFICIENT_STORAGE", "المساحة الحرة غير كافية لاستيراد النموذج بأمان");
                                                        temporary.delete();
                                                    } else {
                                                        if (modelDescriptor.getId() == ModelCatalog.INSTANCE.getQwen().getId()) {
                                                            QwenRuntimeProvider.mutableInstallState.setValue("جارٍ استيراد ملف Qwen والتحقق من سلامته…");
                                                        }
                                                        inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri2);
                                                        if (inputStreamOpenInputStream != null) {
                                                            QwenRuntimeProvider.mutableInstallState.setValue(previousInstallState2);
                                                            failure = new RuntimeResult.Failure("MODEL_URI_UNREADABLE", "تعذر فتح ملف النموذج المحدد");
                                                            temporary.delete();
                                                        } else {
                                                            input = inputStreamOpenInputStream;
                                                            digest = MessageDigest.getInstance("SHA-256");
                                                            copied = 0;
                                                            if (input instanceof BufferedInputStream) {
                                                                bufferedInputStream = (BufferedInputStream) input;
                                                            } else {
                                                                bufferedInputStream = new BufferedInputStream(input, 8192);
                                                            }
                                                            try {
                                                                bufferedInputStream2 = bufferedInputStream;
                                                                try {
                                                                    source = bufferedInputStream2;
                                                                    OutputStream fileOutputStream = new FileOutputStream(temporary);
                                                                    if (fileOutputStream instanceof BufferedOutputStream) {
                                                                        try {
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            try {
                                                                                throw th;
                                                                            } catch (Throwable th4) {
                                                                                CloseableKt.closeFinally(bufferedInputStream2, th);
                                                                                throw th4;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        try {
                                                                        } catch (Throwable th5) {
                                                                            th = th5;
                                                                            throw th;
                                                                        }
                                                                    }
                                                                    try {
                                                                        bufferedOutputStream = fileOutputStream instanceof BufferedOutputStream ? (BufferedOutputStream) fileOutputStream : new BufferedOutputStream(fileOutputStream, 8192);
                                                                        try {
                                                                            output = bufferedOutputStream;
                                                                            buffer = new byte[1048576];
                                                                            while (true) {
                                                                                i = count;
                                                                                source2 = source;
                                                                                try {
                                                                                    count2 = source2.read(buffer);
                                                                                    if (count2 >= 0) {
                                                                                        source = source2;
                                                                                        input2 = input;
                                                                                        $this$withLock_u24default$iv5 = $this$withLock_u24default$iv2;
                                                                                        copied += (long) count2;
                                                                                        try {
                                                                                            if (copied <= modelDescriptor.getExpectedSizeBytes()) {
                                                                                                z2 = true;
                                                                                            } else {
                                                                                                z2 = false;
                                                                                            }
                                                                                            if (!z2) {
                                                                                                throw new IllegalStateException("ملف النموذج أكبر من الحجم المعتمد".toString());
                                                                                            }
                                                                                            digest.update(buffer, 0, count2);
                                                                                            output.write(buffer, 0, count2);
                                                                                            count = i;
                                                                                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv5;
                                                                                            input = input2;
                                                                                        } catch (Throwable th6) {
                                                                                            th2 = th6;
                                                                                            try {
                                                                                                throw th2;
                                                                                            } catch (Throwable th7) {
                                                                                                CloseableKt.closeFinally(bufferedOutputStream, th2);
                                                                                                throw th7;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        $this$withLock_u24default$iv4 = $this$withLock_u24default$iv2;
                                                                                        output.flush();
                                                                                        Unit unit = Unit.INSTANCE;
                                                                                        CloseableKt.closeFinally(bufferedOutputStream, null);
                                                                                        Unit unit2 = Unit.INSTANCE;
                                                                                        CloseableKt.closeFinally(bufferedInputStream2, null);
                                                                                        if (copied == modelDescriptor.getExpectedSizeBytes()) {
                                                                                            z = true;
                                                                                        } else {
                                                                                            z = false;
                                                                                        }
                                                                                        if (!z) {
                                                                                            throw new IllegalStateException("حجم ملف النموذج غير مطابق".toString());
                                                                                        }
                                                                                        modelFileVerifier = ModelFileVerifier.INSTANCE;
                                                                                        bArrDigest = digest.digest();
                                                                                        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                                                                                        if (!StringsKt.equals(modelFileVerifier.hex(bArrDigest), modelDescriptor.getExpectedSha256(), true)) {
                                                                                            throw new IllegalStateException("بصمة SHA-256 لملف النموذج غير مطابقة".toString());
                                                                                        }
                                                                                        if (!ModelFileVerifier.INSTANCE.isValidGguf(temporary)) {
                                                                                            throw new IllegalStateException("الملف المحدد ليس GGUF صالحاً".toString());
                                                                                        }
                                                                                        QwenRuntimeProvider.INSTANCE.moveIntoPlace(temporary, target);
                                                                                        ModelFileVerifier.INSTANCE.rememberVerified(target, modelDescriptor.getExpectedSha256());
                                                                                        if (modelDescriptor.getId() == ModelCatalog.INSTANCE.getQwen().getId()) {
                                                                                            QwenRuntimeProvider.mutableInstallState.setValue("نموذج Qwen المحلي جاهز ومتحقق منه.");
                                                                                        }
                                                                                        failure = new RuntimeResult.Success("Model imported and verified", new RuntimeMetrics(null, null, null, null, 15, null));
                                                                                        try {
                                                                                            temporary.delete();
                                                                                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv4;
                                                                                        } catch (Throwable th8) {
                                                                                            th = th8;
                                                                                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv4;
                                                                                            $this$withLock_u24default$iv2.unlock(owner$iv);
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th9) {
                                                                                    th2 = th9;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th10) {
                                                                            th2 = th10;
                                                                        }
                                                                    } catch (Throwable th11) {
                                                                        th = th11;
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th12) {
                                                                    th = th12;
                                                                }
                                                            } catch (CancellationException cancelled) {
                                                                throw cancelled;
                                                            } catch (Exception e) {
                                                                failure = e;
                                                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                                                                if (modelDescriptor.getId() == ModelCatalog.INSTANCE.getQwen().getId()) {
                                                                    MutableStateFlow mutableStateFlow = QwenRuntimeProvider.mutableInstallState;
                                                                    if (!StringsKt.contains$default((CharSequence) previousInstallState2, (CharSequence) "جاهز ومتحقق منه", false, 2, (Object) null)) {
                                                                        message2 = failure.getMessage();
                                                                        if (message2 == null) {
                                                                            message2 = "خطأ غير معروف";
                                                                        }
                                                                        str = "فشل استيراد نموذج Qwen: " + message2;
                                                                    } else {
                                                                        message2 = failure.getMessage();
                                                                        if (message2 == null) {
                                                                            message2 = "خطأ غير معروف";
                                                                        }
                                                                        str = "فشل استيراد نموذج Qwen: " + message2;
                                                                    }
                                                                    mutableStateFlow.setValue(str);
                                                                }
                                                                message = failure.getMessage();
                                                                if (message == null) {
                                                                    message = "تعذر استيراد نموذج Qwen";
                                                                }
                                                                RuntimeResult.Failure failure2 = new RuntimeResult.Failure("MODEL_IMPORT_FAILED", message);
                                                                temporary.delete();
                                                                failure = failure2;
                                                            } catch (Throwable th13) {
                                                                cancelled = th13;
                                                                temporary.delete();
                                                                throw cancelled;
                                                            }
                                                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv2;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th14) {
                                                th = th14;
                                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv2;
                                            }
                                        } catch (CancellationException cancelled2) {
                                            throw cancelled2;
                                        } catch (Exception e2) {
                                            failure = e2;
                                        } catch (Throwable th15) {
                                            cancelled = th15;
                                        }
                                    } catch (CancellationException cancelled3) {
                                        throw cancelled3;
                                    } catch (Exception e3) {
                                        failure = e3;
                                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv2;
                                        previousInstallState2 = previousInstallState;
                                        if (modelDescriptor.getId() == ModelCatalog.INSTANCE.getQwen().getId()) {
                                            MutableStateFlow mutableStateFlow2 = QwenRuntimeProvider.mutableInstallState;
                                            if (!StringsKt.contains$default((CharSequence) previousInstallState2, (CharSequence) "جاهز ومتحقق منه", false, 2, (Object) null)) {
                                                message2 = failure.getMessage();
                                                if (message2 == null) {
                                                    message2 = "خطأ غير معروف";
                                                }
                                                str = "فشل استيراد نموذج Qwen: " + message2;
                                            } else {
                                                message2 = failure.getMessage();
                                                if (message2 == null) {
                                                    message2 = "خطأ غير معروف";
                                                }
                                                str = "فشل استيراد نموذج Qwen: " + message2;
                                            }
                                            mutableStateFlow2.setValue(str);
                                        }
                                        message = failure.getMessage();
                                        if (message == null) {
                                            message = "تعذر استيراد نموذج Qwen";
                                        }
                                        RuntimeResult.Failure failure3 = new RuntimeResult.Failure("MODEL_IMPORT_FAILED", message);
                                        temporary.delete();
                                        failure = failure3;
                                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv2;
                                        $this$withLock_u24default$iv2.unlock(owner$iv);
                                        return failure;
                                    } catch (Throwable th16) {
                                        cancelled = th16;
                                        temporary.delete();
                                        throw cancelled;
                                    }
                                    break;
                                } else {
                                    try {
                                        failure = new RuntimeResult.Failure("MODEL_DESCRIPTOR_UNTRUSTED", "النموذج غير معتمد");
                                    } catch (Throwable th17) {
                                        th = th17;
                                        $this$withLock_u24default$iv2.unlock(owner$iv);
                                        throw th;
                                    }
                                }
                                $this$withLock_u24default$iv2.unlock(owner$iv);
                                return failure;
                            } catch (Throwable th18) {
                                th = th18;
                            }
                            break;
                        case 1:
                            int i2 = this.I$0;
                            uri = (Uri) this.L$4;
                            Context context3 = (Context) this.L$3;
                            ModelDescriptor modelDescriptor3 = (ModelDescriptor) this.L$2;
                            Mutex $this$withLock_u24default$iv6 = (Mutex) this.L$1;
                            ResultKt.throwOnFailure($result);
                            context = context3;
                            modelDescriptor = modelDescriptor3;
                            $i$f$withLock = i2;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv6;
                            owner$iv = null;
                            if (!Intrinsics.areEqual(ModelCatalog.INSTANCE.byId(modelDescriptor.getId()), modelDescriptor)) {
                                directory = new File(context.getApplicationContext().getFilesDir(), "models");
                                directory.mkdirs();
                                target = new File(directory, modelDescriptor.getFileName());
                                temporary = new File(directory, ".model-import.part");
                                previousInstallState = (String) QwenRuntimeProvider.mutableInstallState.getValue();
                                temporary.delete();
                                ModelSessionController modelSessionControllerController2 = QwenRuntimeProvider.INSTANCE.controller();
                                this.L$0 = $this$withContext;
                                this.L$1 = $this$withLock_u24default$iv2;
                                this.L$2 = modelDescriptor;
                                this.L$3 = context;
                                this.L$4 = uri;
                                this.L$5 = target;
                                this.L$6 = temporary;
                                this.L$7 = previousInstallState;
                                this.L$8 = directory;
                                this.I$0 = $i$f$withLock;
                                this.I$1 = 0;
                                this.label = 2;
                                objStop = modelSessionControllerController2.stop(this);
                                if (objStop == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                uri2 = uri;
                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv2;
                                count = 0;
                                directory2 = directory;
                                previousInstallState2 = previousInstallState;
                                stopped = (RuntimeResult) objStop;
                                if (stopped instanceof RuntimeResult.Failure) {
                                    QwenRuntimeProvider.mutableInstallState.setValue(previousInstallState2);
                                    temporary.delete();
                                    failure = stopped;
                                } else {
                                    available = new StatFs(directory2.getAbsolutePath()).getAvailableBytes();
                                    if (available < modelDescriptor.getExpectedSizeBytes() + QwenRuntimeProvider.RESERVE_BYTES) {
                                        if (modelDescriptor.getId() == ModelCatalog.INSTANCE.getQwen().getId()) {
                                            QwenRuntimeProvider.mutableInstallState.setValue(previousInstallState2);
                                        }
                                        failure = new RuntimeResult.Failure("INSUFFICIENT_STORAGE", "المساحة الحرة غير كافية لاستيراد النموذج بأمان");
                                        temporary.delete();
                                    } else {
                                        if (modelDescriptor.getId() == ModelCatalog.INSTANCE.getQwen().getId()) {
                                            QwenRuntimeProvider.mutableInstallState.setValue("جارٍ استيراد ملف Qwen والتحقق من سلامته…");
                                        }
                                        inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri2);
                                        if (inputStreamOpenInputStream != null) {
                                            QwenRuntimeProvider.mutableInstallState.setValue(previousInstallState2);
                                            failure = new RuntimeResult.Failure("MODEL_URI_UNREADABLE", "تعذر فتح ملف النموذج المحدد");
                                            temporary.delete();
                                        } else {
                                            input = inputStreamOpenInputStream;
                                            digest = MessageDigest.getInstance("SHA-256");
                                            copied = 0;
                                            if (input instanceof BufferedInputStream) {
                                                bufferedInputStream = (BufferedInputStream) input;
                                            } else {
                                                bufferedInputStream = new BufferedInputStream(input, 8192);
                                            }
                                            bufferedInputStream2 = bufferedInputStream;
                                            source = bufferedInputStream2;
                                            OutputStream fileOutputStream2 = new FileOutputStream(temporary);
                                            bufferedOutputStream = fileOutputStream2 instanceof BufferedOutputStream ? (BufferedOutputStream) fileOutputStream2 : new BufferedOutputStream(fileOutputStream2, 8192);
                                            output = bufferedOutputStream;
                                            buffer = new byte[1048576];
                                            while (true) {
                                                i = count;
                                                source2 = source;
                                                count2 = source2.read(buffer);
                                                if (count2 >= 0) {
                                                    source = source2;
                                                    input2 = input;
                                                    $this$withLock_u24default$iv5 = $this$withLock_u24default$iv2;
                                                    copied += (long) count2;
                                                    if (copied <= modelDescriptor.getExpectedSizeBytes()) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    if (!z2) {
                                                        throw new IllegalStateException("ملف النموذج أكبر من الحجم المعتمد".toString());
                                                    }
                                                    digest.update(buffer, 0, count2);
                                                    output.write(buffer, 0, count2);
                                                    count = i;
                                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv5;
                                                    input = input2;
                                                } else {
                                                    $this$withLock_u24default$iv4 = $this$withLock_u24default$iv2;
                                                    output.flush();
                                                    Unit unit3 = Unit.INSTANCE;
                                                    CloseableKt.closeFinally(bufferedOutputStream, null);
                                                    Unit unit4 = Unit.INSTANCE;
                                                    CloseableKt.closeFinally(bufferedInputStream2, null);
                                                    if (copied == modelDescriptor.getExpectedSizeBytes()) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    if (!z) {
                                                        throw new IllegalStateException("حجم ملف النموذج غير مطابق".toString());
                                                    }
                                                    modelFileVerifier = ModelFileVerifier.INSTANCE;
                                                    bArrDigest = digest.digest();
                                                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                                                    if (!StringsKt.equals(modelFileVerifier.hex(bArrDigest), modelDescriptor.getExpectedSha256(), true)) {
                                                        throw new IllegalStateException("بصمة SHA-256 لملف النموذج غير مطابقة".toString());
                                                    }
                                                    if (!ModelFileVerifier.INSTANCE.isValidGguf(temporary)) {
                                                        throw new IllegalStateException("الملف المحدد ليس GGUF صالحاً".toString());
                                                    }
                                                    QwenRuntimeProvider.INSTANCE.moveIntoPlace(temporary, target);
                                                    ModelFileVerifier.INSTANCE.rememberVerified(target, modelDescriptor.getExpectedSha256());
                                                    if (modelDescriptor.getId() == ModelCatalog.INSTANCE.getQwen().getId()) {
                                                        QwenRuntimeProvider.mutableInstallState.setValue("نموذج Qwen المحلي جاهز ومتحقق منه.");
                                                    }
                                                    failure = new RuntimeResult.Success("Model imported and verified", new RuntimeMetrics(null, null, null, null, 15, null));
                                                    temporary.delete();
                                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv4;
                                                }
                                            }
                                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv2;
                                        }
                                    }
                                }
                                break;
                            } else {
                                failure = new RuntimeResult.Failure("MODEL_DESCRIPTOR_UNTRUSTED", "النموذج غير معتمد");
                            }
                            $this$withLock_u24default$iv2.unlock(owner$iv);
                            return failure;
                        case 2:
                            count = this.I$1;
                            int i3 = this.I$0;
                            directory2 = (File) this.L$8;
                            previousInstallState2 = (String) this.L$7;
                            temporary = (File) this.L$6;
                            target = (File) this.L$5;
                            uri2 = (Uri) this.L$4;
                            context = (Context) this.L$3;
                            modelDescriptor = (ModelDescriptor) this.L$2;
                            owner$iv = null;
                            $this$withLock_u24default$iv2 = (Mutex) this.L$1;
                            try {
                                ResultKt.throwOnFailure($result);
                                objStop = $result;
                                stopped = (RuntimeResult) objStop;
                                if (stopped instanceof RuntimeResult.Failure) {
                                    QwenRuntimeProvider.mutableInstallState.setValue(previousInstallState2);
                                    temporary.delete();
                                    failure = stopped;
                                } else {
                                    available = new StatFs(directory2.getAbsolutePath()).getAvailableBytes();
                                    if (available < modelDescriptor.getExpectedSizeBytes() + QwenRuntimeProvider.RESERVE_BYTES) {
                                        if (modelDescriptor.getId() == ModelCatalog.INSTANCE.getQwen().getId()) {
                                            QwenRuntimeProvider.mutableInstallState.setValue(previousInstallState2);
                                        }
                                        failure = new RuntimeResult.Failure("INSUFFICIENT_STORAGE", "المساحة الحرة غير كافية لاستيراد النموذج بأمان");
                                        temporary.delete();
                                    } else {
                                        if (modelDescriptor.getId() == ModelCatalog.INSTANCE.getQwen().getId()) {
                                            QwenRuntimeProvider.mutableInstallState.setValue("جارٍ استيراد ملف Qwen والتحقق من سلامته…");
                                        }
                                        inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri2);
                                        if (inputStreamOpenInputStream != null) {
                                            input = inputStreamOpenInputStream;
                                            digest = MessageDigest.getInstance("SHA-256");
                                            copied = 0;
                                            if (input instanceof BufferedInputStream) {
                                                bufferedInputStream = (BufferedInputStream) input;
                                            } else {
                                                bufferedInputStream = new BufferedInputStream(input, 8192);
                                            }
                                            bufferedInputStream2 = bufferedInputStream;
                                            source = bufferedInputStream2;
                                            OutputStream fileOutputStream3 = new FileOutputStream(temporary);
                                            bufferedOutputStream = fileOutputStream3 instanceof BufferedOutputStream ? (BufferedOutputStream) fileOutputStream3 : new BufferedOutputStream(fileOutputStream3, 8192);
                                            output = bufferedOutputStream;
                                            buffer = new byte[1048576];
                                            while (true) {
                                                i = count;
                                                source2 = source;
                                                count2 = source2.read(buffer);
                                                if (count2 >= 0) {
                                                    source = source2;
                                                    input2 = input;
                                                    $this$withLock_u24default$iv5 = $this$withLock_u24default$iv2;
                                                    copied += (long) count2;
                                                    if (copied <= modelDescriptor.getExpectedSizeBytes()) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    if (!z2) {
                                                        throw new IllegalStateException("ملف النموذج أكبر من الحجم المعتمد".toString());
                                                    }
                                                    digest.update(buffer, 0, count2);
                                                    output.write(buffer, 0, count2);
                                                    count = i;
                                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv5;
                                                    input = input2;
                                                } else {
                                                    $this$withLock_u24default$iv4 = $this$withLock_u24default$iv2;
                                                    output.flush();
                                                    Unit unit5 = Unit.INSTANCE;
                                                    CloseableKt.closeFinally(bufferedOutputStream, null);
                                                    Unit unit6 = Unit.INSTANCE;
                                                    CloseableKt.closeFinally(bufferedInputStream2, null);
                                                    if (copied == modelDescriptor.getExpectedSizeBytes()) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    if (!z) {
                                                        throw new IllegalStateException("حجم ملف النموذج غير مطابق".toString());
                                                    }
                                                    modelFileVerifier = ModelFileVerifier.INSTANCE;
                                                    bArrDigest = digest.digest();
                                                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                                                    if (!StringsKt.equals(modelFileVerifier.hex(bArrDigest), modelDescriptor.getExpectedSha256(), true)) {
                                                        throw new IllegalStateException("بصمة SHA-256 لملف النموذج غير مطابقة".toString());
                                                    }
                                                    if (!ModelFileVerifier.INSTANCE.isValidGguf(temporary)) {
                                                        throw new IllegalStateException("الملف المحدد ليس GGUF صالحاً".toString());
                                                    }
                                                    QwenRuntimeProvider.INSTANCE.moveIntoPlace(temporary, target);
                                                    ModelFileVerifier.INSTANCE.rememberVerified(target, modelDescriptor.getExpectedSha256());
                                                    if (modelDescriptor.getId() == ModelCatalog.INSTANCE.getQwen().getId()) {
                                                        QwenRuntimeProvider.mutableInstallState.setValue("نموذج Qwen المحلي جاهز ومتحقق منه.");
                                                    }
                                                    failure = new RuntimeResult.Success("Model imported and verified", new RuntimeMetrics(null, null, null, null, 15, null));
                                                    temporary.delete();
                                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv4;
                                                }
                                            }
                                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv2;
                                            $this$withLock_u24default$iv2.unlock(owner$iv);
                                            return failure;
                                        }
                                        QwenRuntimeProvider.mutableInstallState.setValue(previousInstallState2);
                                        failure = new RuntimeResult.Failure("MODEL_URI_UNREADABLE", "تعذر فتح ملف النموذج المحدد");
                                        temporary.delete();
                                    }
                                }
                                break;
                            } catch (CancellationException cancelled4) {
                                throw cancelled4;
                            } catch (Exception e4) {
                                failure = e4;
                                if (modelDescriptor.getId() == ModelCatalog.INSTANCE.getQwen().getId()) {
                                    MutableStateFlow mutableStateFlow3 = QwenRuntimeProvider.mutableInstallState;
                                    if (!StringsKt.contains$default((CharSequence) previousInstallState2, (CharSequence) "جاهز ومتحقق منه", false, 2, (Object) null) && target.isFile() && target.length() == modelDescriptor.getExpectedSizeBytes()) {
                                        str = previousInstallState2;
                                    } else {
                                        message2 = failure.getMessage();
                                        if (message2 == null) {
                                            message2 = "خطأ غير معروف";
                                        }
                                        str = "فشل استيراد نموذج Qwen: " + message2;
                                    }
                                    mutableStateFlow3.setValue(str);
                                }
                                message = failure.getMessage();
                                if (message == null) {
                                    message = "تعذر استيراد نموذج Qwen";
                                }
                                RuntimeResult.Failure failure4 = new RuntimeResult.Failure("MODEL_IMPORT_FAILED", message);
                                temporary.delete();
                                failure = failure4;
                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv2;
                                $this$withLock_u24default$iv2.unlock(owner$iv);
                                return failure;
                            } catch (Throwable th19) {
                                cancelled = th19;
                                temporary.delete();
                                throw cancelled;
                            }
                            $this$withLock_u24default$iv2.unlock(owner$iv);
                            return failure;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th20) {
                    cancelled = th20;
                }
            } catch (Throwable th21) {
                th = th21;
                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
            }
        }
    }

    public final Object importModel(Context context, Uri uri, ModelDescriptor model, Continuation<? super RuntimeResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(model, context, uri, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void moveIntoPlace(File temporary, File target) throws IOException {
        try {
            Files.move(temporary.toPath(), target.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (AtomicMoveNotSupportedException e) {
            Files.move(temporary.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }
    }

    public final ModelSessionController controller() {
        ModelSessionController modelSessionController = instance;
        if (modelSessionController != null) {
            return modelSessionController;
        }
        throw new IllegalStateException("Qwen runtime provider is not initialized");
    }
}
