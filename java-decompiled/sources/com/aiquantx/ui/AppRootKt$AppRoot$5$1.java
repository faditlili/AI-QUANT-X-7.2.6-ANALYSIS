package com.aiquantx.ui;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.core.ModelId;
import com.aiquantx.core.RuntimeResult;
import com.aiquantx.diagnostics.DeviceResourcesReader;
import com.aiquantx.modelmanager.DualModelOrchestrator;
import com.aiquantx.modelmanager.MlcReviewerModelInstaller;
import com.aiquantx.modelmanager.ModelCatalog;
import com.aiquantx.modelmanager.ModelMemoryPolicy;
import com.aiquantx.modelmanager.ModelSessionController;
import java.io.File;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AppRoot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.aiquantx.ui.AppRootKt$AppRoot$5$1", f = "AppRoot.kt", i = {0, 0, 1, 1, 1}, l = {200, 209}, m = "invokeSuspend", n = {"modelFile", "ready", "modelFile", "ready", "availableRam"}, s = {"L$0", "I$0", "L$0", "I$0", "J$0"})
final class AppRootKt$AppRoot$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $autoLoadAttempted$delegate;
    final /* synthetic */ MutableState<String> $autoLoadMessage$delegate;
    final /* synthetic */ State<String> $bundledInstallStatus$delegate;
    final /* synthetic */ MutableIntState $contextTokens$delegate;
    final /* synthetic */ DualModelOrchestrator $dualOrchestrator;
    final /* synthetic */ MutableState<Boolean> $importPickerOpen$delegate;
    final /* synthetic */ ModelSessionController $modelController;
    final /* synthetic */ File $modelDirectory;
    final /* synthetic */ boolean $qwenWorkspaceOnly;
    final /* synthetic */ DeviceResourcesReader $resources;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ String $selectedModel;
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppRootKt$AppRoot$5$1(boolean z, String str, File file, ModelSessionController modelSessionController, CoroutineScope coroutineScope, State<String> state, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, DeviceResourcesReader deviceResourcesReader, MutableIntState mutableIntState, DualModelOrchestrator dualModelOrchestrator, Continuation<? super AppRootKt$AppRoot$5$1> continuation) {
        super(2, continuation);
        this.$qwenWorkspaceOnly = z;
        this.$selectedModel = str;
        this.$modelDirectory = file;
        this.$modelController = modelSessionController;
        this.$scope = coroutineScope;
        this.$bundledInstallStatus$delegate = state;
        this.$autoLoadMessage$delegate = mutableState;
        this.$autoLoadAttempted$delegate = mutableState2;
        this.$importPickerOpen$delegate = mutableState3;
        this.$resources = deviceResourcesReader;
        this.$contextTokens$delegate = mutableIntState;
        this.$dualOrchestrator = dualModelOrchestrator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppRootKt$AppRoot$5$1(this.$qwenWorkspaceOnly, this.$selectedModel, this.$modelDirectory, this.$modelController, this.$scope, this.$bundledInstallStatus$delegate, this.$autoLoadMessage$delegate, this.$autoLoadAttempted$delegate, this.$importPickerOpen$delegate, this.$resources, this.$contextTokens$delegate, this.$dualOrchestrator, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppRootKt$AppRoot$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x0147  */
    /* JADX WARN: Code duplicated, block: B:48:0x014a  */
    /* JADX WARN: Code duplicated, block: B:50:0x014e  */
    /* JADX WARN: Code duplicated, block: B:52:0x017e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0184  */
    /* JADX WARN: Code duplicated, block: B:58:0x0190  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        Object objWithContext;
        File modelFile;
        int i;
        Object objLoadModelSafely;
        int i2;
        MutableState<String> mutableState;
        RuntimeResult result;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                int i3 = (StringsKt.contains$default((CharSequence) AppRootKt.AppRoot$lambda$46(this.$bundledInstallStatus$delegate), (CharSequence) "جاهز ومتحقق منه", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) AppRootKt.AppRoot$lambda$46(this.$bundledInstallStatus$delegate), (CharSequence) "التحقق النهائي من البصمة سيتم أثناء التحميل", false, 2, (Object) null)) ? 1 : 0;
                if (i3 == 0) {
                    this.$autoLoadMessage$delegate.setValue(AppRootKt.AppRoot$lambda$46(this.$bundledInstallStatus$delegate));
                }
                if (this.$qwenWorkspaceOnly && Intrinsics.areEqual(this.$selectedModel, "QWEN_3_5_2B") && i3 != 0 && !AppRootKt.AppRoot$lambda$48(this.$autoLoadAttempted$delegate) && !AppRootKt.AppRoot$lambda$51(this.$importPickerOpen$delegate)) {
                    AppRootKt.AppRoot$lambda$49(this.$autoLoadAttempted$delegate, true);
                    File modelFile2 = new File(this.$modelDirectory, ModelCatalog.QWEN_FILE_NAME);
                    this.L$0 = modelFile2;
                    this.I$0 = i3;
                    this.label = 1;
                    objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AppRootKt$AppRoot$5$1$availableRam$1(this.$resources, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    int i4 = i3;
                    modelFile = modelFile2;
                    i = i4;
                    long availableRam = ((Number) objWithContext).longValue();
                    if (!this.$modelController.isRuntimeLoaded() && this.$modelController.getState().getValue().getModelId() == ModelId.QWEN_3_5_2B) {
                        this.$autoLoadMessage$delegate.setValue("Qwen الأساسي ما زال محمّلاً وجاهزاً؛ لم تتم إعادة تحميله.");
                    } else if (modelFile.isFile() || modelFile.length() != ModelCatalog.QWEN_SIZE_BYTES) {
                        this.$autoLoadMessage$delegate.setValue("ملف Qwen المحلي غير موجود أو غير مكتمل؛ استورد ملف GGUF المعتمد.");
                    } else {
                        boolean zIsLowMemory = ModelMemoryPolicy.INSTANCE.isLowMemory(modelFile.length(), availableRam);
                        MutableState<String> mutableState2 = this.$autoLoadMessage$delegate;
                        if (zIsLowMemory) {
                            mutableState2.setValue("تم تجهيز Qwen، لكن التحميل التلقائي تأجل لحماية ذاكرة الهاتف. أغلق التطبيقات الأخرى ثم أعد فتح المساعد.");
                        } else {
                            mutableState2.setValue("جارٍ تحميل Qwen تلقائياً إلى الذاكرة…");
                            MutableState<String> mutableState3 = this.$autoLoadMessage$delegate;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(modelFile);
                            this.L$1 = mutableState3;
                            this.I$0 = i;
                            this.J$0 = availableRam;
                            this.label = 2;
                            objLoadModelSafely = AppRootKt.loadModelSafely(this.$modelController, ModelCatalog.INSTANCE.getQwen(), AppRootKt.AppRoot$lambda$18(this.$contextTokens$delegate), this);
                            if (objLoadModelSafely == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i2 = i;
                            mutableState = mutableState3;
                            result = (RuntimeResult) objLoadModelSafely;
                            if (result instanceof RuntimeResult.Success) {
                                str = "Qwen جاهز الآن ويعمل محلياً على الهاتف.";
                            } else {
                                if (result instanceof RuntimeResult.Failure) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                str = "تعذر تحميل Qwen تلقائياً (" + ((RuntimeResult.Failure) result).getCode() + "): " + ((RuntimeResult.Failure) result).getMessage();
                            }
                            mutableState.setValue(str);
                        }
                    }
                }
                if (this.$qwenWorkspaceOnly && this.$modelController.isRuntimeLoaded() && this.$modelController.getState().getValue().getModelId() == ModelId.QWEN_3_5_2B && MlcReviewerModelInstaller.INSTANCE.isInstalled(new File(this.$modelDirectory, "mlc/Qwen3-0.6B-q4f16_1-MLC"))) {
                    BuildersKt__Builders_commonKt.launch$default(this.$scope, null, null, new AnonymousClass1(this.$dualOrchestrator, null), 3, null);
                }
                return Unit.INSTANCE;
            case 1:
                i = this.I$0;
                File modelFile3 = (File) this.L$0;
                ResultKt.throwOnFailure($result);
                modelFile = modelFile3;
                objWithContext = $result;
                long availableRam2 = ((Number) objWithContext).longValue();
                if (!this.$modelController.isRuntimeLoaded()) {
                    if (modelFile.isFile()) {
                        this.$autoLoadMessage$delegate.setValue("ملف Qwen المحلي غير موجود أو غير مكتمل؛ استورد ملف GGUF المعتمد.");
                    } else {
                        this.$autoLoadMessage$delegate.setValue("ملف Qwen المحلي غير موجود أو غير مكتمل؛ استورد ملف GGUF المعتمد.");
                    }
                } else if (modelFile.isFile()) {
                    this.$autoLoadMessage$delegate.setValue("ملف Qwen المحلي غير موجود أو غير مكتمل؛ استورد ملف GGUF المعتمد.");
                } else {
                    this.$autoLoadMessage$delegate.setValue("ملف Qwen المحلي غير موجود أو غير مكتمل؛ استورد ملف GGUF المعتمد.");
                }
                if (this.$qwenWorkspaceOnly) {
                    BuildersKt__Builders_commonKt.launch$default(this.$scope, null, null, new AnonymousClass1(this.$dualOrchestrator, null), 3, null);
                }
                return Unit.INSTANCE;
            case 2:
                long j = this.J$0;
                int i5 = this.I$0;
                MutableState<String> mutableState4 = (MutableState) this.L$1;
                ResultKt.throwOnFailure($result);
                mutableState = mutableState4;
                i2 = i5;
                objLoadModelSafely = $result;
                result = (RuntimeResult) objLoadModelSafely;
                if (result instanceof RuntimeResult.Success) {
                    str = "Qwen جاهز الآن ويعمل محلياً على الهاتف.";
                } else {
                    if (result instanceof RuntimeResult.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "تعذر تحميل Qwen تلقائياً (" + ((RuntimeResult.Failure) result).getCode() + "): " + ((RuntimeResult.Failure) result).getMessage();
                }
                mutableState.setValue(str);
                if (this.$qwenWorkspaceOnly) {
                    BuildersKt__Builders_commonKt.launch$default(this.$scope, null, null, new AnonymousClass1(this.$dualOrchestrator, null), 3, null);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.ui.AppRootKt$AppRoot$5$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppRoot.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.ui.AppRootKt$AppRoot$5$1$1", f = "AppRoot.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DualModelOrchestrator $dualOrchestrator;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DualModelOrchestrator dualModelOrchestrator, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$dualOrchestrator = dualModelOrchestrator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$dualOrchestrator, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (this.$dualOrchestrator.preloadReviewer(this) == coroutine_suspended) {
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
}
