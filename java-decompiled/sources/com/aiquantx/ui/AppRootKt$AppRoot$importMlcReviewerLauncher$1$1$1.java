package com.aiquantx.ui;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.core.RuntimeResult;
import com.aiquantx.modelmanager.DualModelOrchestrator;
import com.aiquantx.modelmanager.MlcReviewerModelInstaller;
import com.aiquantx.modelmanager.MlcReviewerRuntime;
import java.io.File;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppRoot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.aiquantx.ui.AppRootKt$AppRoot$importMlcReviewerLauncher$1$1$1", f = "AppRoot.kt", i = {0, 1, 1, 1, 2, 2, 2}, l = {166, 170, 179}, m = "invokeSuspend", n = {"target", "target", "result", "size", "target", "result", "message"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
final class AppRootKt$AppRoot$importMlcReviewerLauncher$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ DualModelOrchestrator $dualOrchestrator;
    final /* synthetic */ MutableState<String> $mlcImportMessage$delegate;
    final /* synthetic */ File $modelDirectory;
    final /* synthetic */ Uri $uri;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppRootKt$AppRoot$importMlcReviewerLauncher$1$1$1(DualModelOrchestrator dualModelOrchestrator, File file, Context context, Uri uri, MutableState<String> mutableState, Continuation<? super AppRootKt$AppRoot$importMlcReviewerLauncher$1$1$1> continuation) {
        super(2, continuation);
        this.$dualOrchestrator = dualModelOrchestrator;
        this.$modelDirectory = file;
        this.$context = context;
        this.$uri = uri;
        this.$mlcImportMessage$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppRootKt$AppRoot$importMlcReviewerLauncher$1$1$1(this.$dualOrchestrator, this.$modelDirectory, this.$context, this.$uri, this.$mlcImportMessage$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppRootKt$AppRoot$importMlcReviewerLauncher$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0078  */
    /* JADX WARN: Code duplicated, block: B:17:0x0093 A[LOOP:0: B:15:0x008d->B:17:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:25:0x0115  */
    /* JADX WARN: Code duplicated, block: B:27:0x0119  */
    /* JADX WARN: Code duplicated, block: B:29:0x014e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0154  */
    /* JADX WARN: Code duplicated, block: B:33:0x0158  */
    /* JADX WARN: Code duplicated, block: B:43:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:44:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:46:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:48:0x020e  */
    /* JADX WARN: Code duplicated, block: B:53:0x021c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        File target;
        Object objImportModel;
        RuntimeResult result;
        String message;
        Object objPreloadReviewer;
        File target2;
        String message2;
        long length;
        String size;
        Object objPreloadReviewer2;
        String size2;
        File target3;
        RuntimeResult result2;
        RuntimeResult loaded;
        RuntimeResult restored;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.$mlcImportMessage$delegate.setValue("جارٍ إيقاف محرك MLC بأمان قبل استبدال الحزمة…");
                this.$dualOrchestrator.cancelReview(false, "أُوقفت المراجعة لتحديث ملفات نموذج MLC");
                target = new File(this.$modelDirectory, "mlc/Qwen3-0.6B-q4f16_1-MLC");
                this.L$0 = target;
                this.label = 1;
                objImportModel = MlcReviewerRuntime.INSTANCE.importModel(this.$context, this.$uri, target, this);
                if (objImportModel == coroutine_suspended) {
                    return coroutine_suspended;
                }
                result = (RuntimeResult) objImportModel;
                if (!(result instanceof RuntimeResult.Success)) {
                    length = 0;
                    for (File it : SequencesKt.filter(FilesKt.walkTopDown(target), new Function1() { // from class: com.aiquantx.ui.AppRootKt$AppRoot$importMlcReviewerLauncher$1$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(((File) obj).isFile());
                        }
                    })) {
                        length += it.length();
                    }
                    size = AppRootKt.formatBytes(length);
                    this.$mlcImportMessage$delegate.setValue(((RuntimeResult.Success) result).getText() + " · " + size + " · جارٍ إعادة تحميل محرك المراجعة…");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(target);
                    this.L$1 = result;
                    this.L$2 = size;
                    this.label = 2;
                    objPreloadReviewer2 = this.$dualOrchestrator.preloadReviewer(this);
                    if (objPreloadReviewer2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    size2 = size;
                    target3 = target;
                    result2 = result;
                    loaded = (RuntimeResult) objPreloadReviewer2;
                    if (loaded instanceof RuntimeResult.Success) {
                        this.$mlcImportMessage$delegate.setValue(((RuntimeResult.Success) result2).getText() + " · " + size2 + " · تم تجهيز محرك MLC مجدداً");
                    } else {
                        if (!(loaded instanceof RuntimeResult.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.$mlcImportMessage$delegate.setValue(((RuntimeResult.Success) result2).getText() + " · " + size2 + " · الاستيراد ناجح لكن التحميل مؤجل/متعذر: " + ((RuntimeResult.Failure) loaded).getMessage());
                    }
                } else {
                    if (result instanceof RuntimeResult.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    message = "تعذر استيراد حزمة MLC (" + ((RuntimeResult.Failure) result).getCode() + "): " + ((RuntimeResult.Failure) result).getMessage();
                    if (SetsKt.setOf((Object[]) new String[]{"MLC_UNLOAD_FAILED", "MLC_NATIVE_LINK_ERROR"}).contains(((RuntimeResult.Failure) result).getCode()) && MlcReviewerModelInstaller.INSTANCE.isInstalled(target)) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(target);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                        this.L$2 = message;
                        this.label = 3;
                        objPreloadReviewer = this.$dualOrchestrator.preloadReviewer(this);
                        if (objPreloadReviewer == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        target2 = target;
                        message2 = message;
                        restored = (RuntimeResult) objPreloadReviewer;
                        if (restored instanceof RuntimeResult.Success) {
                            this.$mlcImportMessage$delegate.setValue(message2 + " · الحزمة السابقة سليمة وأُعيد تجهيزها");
                        } else {
                            if (restored instanceof RuntimeResult.Failure) {
                                throw new NoWhenBranchMatchedException();
                            }
                            this.$mlcImportMessage$delegate.setValue(message2 + " · تعذر إعادة تجهيز الحزمة السابقة: " + ((RuntimeResult.Failure) restored).getMessage());
                        }
                    } else {
                        this.$mlcImportMessage$delegate.setValue(message);
                    }
                }
                return Unit.INSTANCE;
            case 1:
                target = (File) this.L$0;
                ResultKt.throwOnFailure($result);
                objImportModel = $result;
                result = (RuntimeResult) objImportModel;
                if (!(result instanceof RuntimeResult.Success)) {
                    if (result instanceof RuntimeResult.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    message = "تعذر استيراد حزمة MLC (" + ((RuntimeResult.Failure) result).getCode() + "): " + ((RuntimeResult.Failure) result).getMessage();
                    if (SetsKt.setOf((Object[]) new String[]{"MLC_UNLOAD_FAILED", "MLC_NATIVE_LINK_ERROR"}).contains(((RuntimeResult.Failure) result).getCode())) {
                    }
                    this.$mlcImportMessage$delegate.setValue(message);
                    break;
                } else {
                    length = 0;
                    while (r2.hasNext()) {
                        length += it.length();
                    }
                    size = AppRootKt.formatBytes(length);
                    this.$mlcImportMessage$delegate.setValue(((RuntimeResult.Success) result).getText() + " · " + size + " · جارٍ إعادة تحميل محرك المراجعة…");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(target);
                    this.L$1 = result;
                    this.L$2 = size;
                    this.label = 2;
                    objPreloadReviewer2 = this.$dualOrchestrator.preloadReviewer(this);
                    if (objPreloadReviewer2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    size2 = size;
                    target3 = target;
                    result2 = result;
                    loaded = (RuntimeResult) objPreloadReviewer2;
                    if (loaded instanceof RuntimeResult.Success) {
                        this.$mlcImportMessage$delegate.setValue(((RuntimeResult.Success) result2).getText() + " · " + size2 + " · تم تجهيز محرك MLC مجدداً");
                    } else {
                        if (!(loaded instanceof RuntimeResult.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.$mlcImportMessage$delegate.setValue(((RuntimeResult.Success) result2).getText() + " · " + size2 + " · الاستيراد ناجح لكن التحميل مؤجل/متعذر: " + ((RuntimeResult.Failure) loaded).getMessage());
                    }
                }
                return Unit.INSTANCE;
            case 2:
                size2 = (String) this.L$2;
                result2 = (RuntimeResult) this.L$1;
                target3 = (File) this.L$0;
                ResultKt.throwOnFailure($result);
                objPreloadReviewer2 = $result;
                loaded = (RuntimeResult) objPreloadReviewer2;
                if (loaded instanceof RuntimeResult.Success) {
                    this.$mlcImportMessage$delegate.setValue(((RuntimeResult.Success) result2).getText() + " · " + size2 + " · تم تجهيز محرك MLC مجدداً");
                } else {
                    if (!(loaded instanceof RuntimeResult.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.$mlcImportMessage$delegate.setValue(((RuntimeResult.Success) result2).getText() + " · " + size2 + " · الاستيراد ناجح لكن التحميل مؤجل/متعذر: " + ((RuntimeResult.Failure) loaded).getMessage());
                }
                return Unit.INSTANCE;
            case 3:
                message2 = (String) this.L$2;
                File target4 = (File) this.L$0;
                ResultKt.throwOnFailure($result);
                target2 = target4;
                objPreloadReviewer = $result;
                restored = (RuntimeResult) objPreloadReviewer;
                if (restored instanceof RuntimeResult.Success) {
                    this.$mlcImportMessage$delegate.setValue(message2 + " · الحزمة السابقة سليمة وأُعيد تجهيزها");
                } else {
                    if (restored instanceof RuntimeResult.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.$mlcImportMessage$delegate.setValue(message2 + " · تعذر إعادة تجهيز الحزمة السابقة: " + ((RuntimeResult.Failure) restored).getMessage());
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
