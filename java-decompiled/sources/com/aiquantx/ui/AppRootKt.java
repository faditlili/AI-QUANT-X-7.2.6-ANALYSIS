package com.aiquantx.ui;

import android.content.ComponentCallbacks;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.view.View;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.MenuKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.core.location.LocationRequestCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.profileinstaller.ProfileVerifier;
import com.aiquantx.backup.DatabaseBackupCoordinator;
import com.aiquantx.core.ModelDescriptor;
import com.aiquantx.core.ModelId;
import com.aiquantx.core.ModelRole;
import com.aiquantx.core.ModelState;
import com.aiquantx.core.RuntimeResult;
import com.aiquantx.diagnostics.DeviceResources;
import com.aiquantx.diagnostics.DeviceResourcesReader;
import com.aiquantx.diagnostics.LocalDiagnosticsLog;
import com.aiquantx.modelmanager.DualModelOrchestrator;
import com.aiquantx.modelmanager.MlcReviewerModelInstaller;
import com.aiquantx.modelmanager.MlcReviewerRuntime;
import com.aiquantx.modelmanager.ModelCatalog;
import com.aiquantx.modelmanager.ModelSessionController;
import com.aiquantx.network.NetworkState;
import com.aiquantx.storage.AppSettings;
import com.aiquantx.storage.ConversationEntity;
import com.aiquantx.storage.ConversationRepository;
import com.aiquantx.storage.MessageEntity;
import com.aiquantx.storage.SettingsStore;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: compiled from: AppRoot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\u001a|\u0010\u0003\u001a\u00020\u00042\u0013\b\u0002\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0002\b\u00072\u001e\b\u0002\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u001e\b\u0002\u0010\f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0002\u0010\u0010\u001aÃ\u0001\u0010\u0011\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00012\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00040\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00172\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u00172\u0006\u0010'\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010\u001b2\u0006\u0010)\u001a\u00020*H\u0003¢\u0006\u0002\u0010+\u001a&\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020%2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0082@¢\u0006\u0002\u00103\u001a\u0015\u00104\u001a\u00020\u00042\u0006\u00105\u001a\u000206H\u0003¢\u0006\u0002\u00107\u001a%\u00108\u001a\u00020\u00042\u0006\u00109\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010;\u001a\u001d\u0010<\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u00172\u0006\u0010>\u001a\u00020\u0017H\u0003¢\u0006\u0002\u0010?\u001a\u0010\u0010@\u001a\u00020\u00172\u0006\u0010A\u001a\u00020BH\u0002\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006C²\u0006\u0010\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0001X\u008a\u0084\u0002²\u0006\n\u0010D\u001a\u00020EX\u008a\u0084\u0002²\u0006\n\u0010F\u001a\u00020GX\u008a\u0084\u0002²\u0006\n\u0010H\u001a\u00020IX\u008a\u0084\u0002²\u0006\n\u00101\u001a\u000202X\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u0084\u0002²\u0006\n\u0010J\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010K\u001a\u00020LX\u008a\u008e\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002²\u0006\n\u0010M\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010N\u001a\u000202X\u008a\u008e\u0002²\u0006\n\u0010O\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010P\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u0010Q\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010R\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010S\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010T\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\f\u0010U\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002²\u0006\n\u0010V\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010W\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010X\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010Y\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\f\u0010Z\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002²\u0006\f\u0010[\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002²\u0006\n\u0010\\\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\u0010\u0010]\u001a\b\u0012\u0004\u0012\u00020^0\u0001X\u008a\u0084\u0002"}, d2 = {"pages", "", "Lcom/aiquantx/ui/AppPage;", "AppRoot", "", "engineScreen", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "onBeforeRestore", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "onAfterRestore", "qwenWorkspaceOnly", "", "onCloseQwen", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "AssistantScreen", "conversations", "Lcom/aiquantx/storage/ConversationEntity;", "repository", "Lcom/aiquantx/storage/ConversationRepository;", "activeConversationId", "", "onConversationSelected", "installedModelIds", "", "Lcom/aiquantx/core/ModelId;", "dualOrchestrator", "Lcom/aiquantx/modelmanager/DualModelOrchestrator;", "reviewerSnapshot", "Lcom/aiquantx/modelmanager/DualModelOrchestrator$ReviewSnapshot;", "mlcImportMessage", "onManageMlcReviewer", "onNewConversation", "onManageModels", "modelController", "Lcom/aiquantx/modelmanager/ModelSessionController;", "modelStateMessage", "modelRunning", "loadedModelId", "modelState", "Lcom/aiquantx/core/ModelState;", "(Ljava/util/List;Lcom/aiquantx/storage/ConversationRepository;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/util/Set;Lcom/aiquantx/modelmanager/DualModelOrchestrator;Lcom/aiquantx/modelmanager/DualModelOrchestrator$ReviewSnapshot;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/aiquantx/modelmanager/ModelSessionController;Ljava/lang/String;ZLcom/aiquantx/core/ModelId;Lcom/aiquantx/core/ModelState;Landroidx/compose/runtime/Composer;II)V", "loadModelSafely", "Lcom/aiquantx/core/RuntimeResult;", "controller", "descriptor", "Lcom/aiquantx/core/ModelDescriptor;", "contextTokens", "", "(Lcom/aiquantx/modelmanager/ModelSessionController;Lcom/aiquantx/core/ModelDescriptor;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ModelGlyph", "role", "Lcom/aiquantx/core/ModelRole;", "(Lcom/aiquantx/core/ModelRole;Landroidx/compose/runtime/Composer;I)V", "ModelPairStatus", "primaryState", "reviewerInstalled", "(Lcom/aiquantx/core/ModelState;Lcom/aiquantx/modelmanager/DualModelOrchestrator$ReviewSnapshot;ZLandroidx/compose/runtime/Composer;I)V", "InfoCard", "title", "body", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "formatBytes", "bytes", "", "ui", "network", "Lcom/aiquantx/network/NetworkState;", "settings", "Lcom/aiquantx/storage/AppSettings;", "modelSnapshot", "Lcom/aiquantx/modelmanager/ModelSessionController$Snapshot;", "selectedPage", "resourceSnapshot", "Lcom/aiquantx/diagnostics/DeviceResources;", "importModelId", "foregroundCycle", "diagnosticsEnabled", "bundledInstallStatus", "autoLoadAttempted", "importPickerOpen", "autoLoadMessage", "backupBusy", "backupStatus", "prompt", "sending", "generationActive", "cancellationRequested", "progressMessage", "inferenceMessage", "streamedAnswer", "messages", "Lcom/aiquantx/storage/MessageEntity;"}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class AppRootKt {
    private static final List<AppPage> pages = CollectionsKt.listOf((Object[]) new AppPage[]{new AppPage("الرئيسية", "home"), new AppPage("محرك التداول", "engine"), new AppPage("المساعد الذكي", "assistant"), new AppPage("التخزين المحلي", "storage"), new AppPage("حالة الشبكة", "network"), new AppPage("موارد الجهاز", "resources"), new AppPage("النسخ والاستعادة", "backup"), new AppPage("السجلات والتشخيص", "logs"), new AppPage("الإعدادات", "settings")});

    /* JADX INFO: compiled from: AppRoot.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ModelState.values().length];
            try {
                iArr2[ModelState.GENERATING.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr2[ModelState.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[ModelState.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[ModelState.STOPPING.ordinal()] = 4;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[ModelState.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[ModelState.VERIFYING.ordinal()] = 6;
            } catch (NoSuchFieldError e8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[DualModelOrchestrator.ReviewStatus.values().length];
            try {
                iArr3[DualModelOrchestrator.ReviewStatus.WAITING.ordinal()] = 1;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr3[DualModelOrchestrator.ReviewStatus.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr3[DualModelOrchestrator.ReviewStatus.REVIEWING.ordinal()] = 3;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr3[DualModelOrchestrator.ReviewStatus.COMPLETE.ordinal()] = 4;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr3[DualModelOrchestrator.ReviewStatus.DEFERRED.ordinal()] = 5;
            } catch (NoSuchFieldError e13) {
            }
            try {
                iArr3[DualModelOrchestrator.ReviewStatus.ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError e14) {
            }
            try {
                iArr3[DualModelOrchestrator.ReviewStatus.UNAVAILABLE.ordinal()] = 7;
            } catch (NoSuchFieldError e15) {
            }
            try {
                iArr3[DualModelOrchestrator.ReviewStatus.IDLE.ordinal()] = 8;
            } catch (NoSuchFieldError e16) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.aiquantx.ui.AppRootKt$loadModelSafely$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppRoot.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.aiquantx.ui.AppRootKt", f = "AppRoot.kt", i = {0, 0, 0}, l = {716}, m = "loadModelSafely", n = {"controller", "descriptor", "contextTokens"}, s = {"L$0", "L$1", "I$0"})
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
            return AppRootKt.loadModelSafely(null, null, 0, this);
        }
    }

    static final Unit AppRoot$lambda$129(Function2 function2, Function1 function1, Function1 function3, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) throws Throwable {
        AppRoot(function2, function1, function3, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit AssistantScreen$lambda$179(List list, ConversationRepository conversationRepository, String str, Function1 function1, Set set, DualModelOrchestrator dualModelOrchestrator, DualModelOrchestrator.ReviewSnapshot reviewSnapshot, String str2, Function0 function0, Function0 function2, Function1 function3, ModelSessionController modelSessionController, String str3, boolean z, ModelId modelId, ModelState modelState, int i, int i2, Composer composer, int i3) {
        AssistantScreen(list, conversationRepository, str, function1, set, dualModelOrchestrator, reviewSnapshot, str2, function0, function2, function3, modelSessionController, str3, z, modelId, modelState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    static final Unit InfoCard$lambda$192(String str, String str2, int i, Composer composer, int i2) {
        InfoCard(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ModelGlyph$lambda$183(ModelRole modelRole, int i, Composer composer, int i2) {
        ModelGlyph(modelRole, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ModelPairStatus$lambda$189(ModelState modelState, DualModelOrchestrator.ReviewSnapshot reviewSnapshot, boolean z, int i, Composer composer, int i2) {
        ModelPairStatus(modelState, reviewSnapshot, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r48v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void AppRoot(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r66, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r67, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r68, boolean r69, kotlin.jvm.functions.Function0<kotlin.Unit> r70, androidx.compose.runtime.Composer r71, int r72, int r73) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 3755
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aiquantx.ui.AppRootKt.AppRoot(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final List<ConversationEntity> AppRoot$lambda$6(State<? extends List<ConversationEntity>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final NetworkState AppRoot$lambda$8(State<NetworkState> state) {
        Object thisObj$iv = state.getValue();
        return (NetworkState) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppSettings AppRoot$lambda$11(State<AppSettings> state) {
        Object thisObj$iv = state.getValue();
        return (AppSettings) thisObj$iv;
    }

    private static final ModelSessionController.Snapshot AppRoot$lambda$16(State<ModelSessionController.Snapshot> state) {
        Object thisObj$iv = state.getValue();
        return (ModelSessionController.Snapshot) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AppRoot$lambda$18(MutableIntState $contextTokens$delegate) {
        MutableIntState $this$getValue$iv = $contextTokens$delegate;
        return $this$getValue$iv.getIntValue();
    }

    static final Unit AppRoot$lambda$26$lambda$25(DualModelOrchestrator $dualOrchestrator, final MutableIntState $contextTokens$delegate, final DeviceResourcesReader $resources) {
        $dualOrchestrator.updateRuntimeProviders(new Function0() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda44
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(AppRootKt.AppRoot$lambda$18($contextTokens$delegate));
            }
        }, new Function0() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda45
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf($resources.read().getAvailableRamBytes());
            }
        });
        return Unit.INSTANCE;
    }

    private static final DualModelOrchestrator.ReviewSnapshot AppRoot$lambda$27(State<DualModelOrchestrator.ReviewSnapshot> state) {
        Object thisObj$iv = state.getValue();
        return (DualModelOrchestrator.ReviewSnapshot) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AppRoot$lambda$31(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final DeviceResources AppRoot$lambda$34(MutableState<DeviceResources> mutableState) {
        MutableState<DeviceResources> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String AppRoot$lambda$37(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelId AppRoot$lambda$40(MutableState<ModelId> mutableState) {
        MutableState<ModelId> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AppRoot$lambda$43(MutableIntState $foregroundCycle$delegate) {
        MutableIntState $this$getValue$iv = $foregroundCycle$delegate;
        return $this$getValue$iv.getIntValue();
    }

    private static final boolean AppRoot$lambda$45(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AppRoot$lambda$46(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AppRoot$lambda$48(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppRoot$lambda$49(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AppRoot$lambda$51(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppRoot$lambda$52(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String AppRoot$lambda$54(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String AppRoot$lambda$57(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    static final Unit AppRoot$lambda$63$lambda$62(CoroutineScope $scope, MutableState $importPickerOpen$delegate, MutableState $autoLoadAttempted$delegate, MutableIntState $foregroundCycle$delegate, Context $context, MutableState $autoLoadMessage$delegate, MutableState $importModelId$delegate, Uri uri) {
        if (uri != null) {
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new AppRootKt$AppRoot$importQwenLauncher$1$1$1($context, uri, $autoLoadAttempted$delegate, $autoLoadMessage$delegate, $importModelId$delegate, $importPickerOpen$delegate, $foregroundCycle$delegate, null), 3, null);
        } else {
            AppRoot$lambda$52($importPickerOpen$delegate, false);
            AppRoot$lambda$49($autoLoadAttempted$delegate, false);
            int iAppRoot$lambda$43 = AppRoot$lambda$43($foregroundCycle$delegate);
            $foregroundCycle$delegate.setIntValue(iAppRoot$lambda$43 + 1);
            Integer.valueOf(iAppRoot$lambda$43);
        }
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$65$lambda$64(CoroutineScope $scope, File $modelDirectory, DualModelOrchestrator $dualOrchestrator, Context $context, MutableState $mlcImportMessage$delegate, Uri uri) {
        if (uri != null) {
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new AppRootKt$AppRoot$importMlcReviewerLauncher$1$1$1($dualOrchestrator, $modelDirectory, $context, uri, $mlcImportMessage$delegate, null), 3, null);
        } else {
            $mlcImportMessage$delegate.setValue(MlcReviewerModelInstaller.INSTANCE.isInstalled(new File($modelDirectory, "mlc/Qwen3-0.6B-q4f16_1-MLC")) ? "حزمة MLC موجودة ومتحقق منها" : "حزمة MLC للمراجع غير مستوردة");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.aiquantx.ui.AppRootKt$AppRoot$6$1$callbacks$1] */
    static final DisposableEffectResult AppRoot$lambda$70$lambda$69(Context $context, final LifecycleOwner $lifecycleOwner, final DualModelOrchestrator $dualOrchestrator, final CoroutineScope $scope, final ModelSessionController $modelController, final MutableState $autoLoadAttempted$delegate, final MutableIntState $foregroundCycle$delegate, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Context app = $context.getApplicationContext();
        final ?? r5 = new ComponentCallbacks2() { // from class: com.aiquantx.ui.AppRootKt$AppRoot$6$1$callbacks$1
            @Override // android.content.ComponentCallbacks2
            public void onTrimMemory(int level) {
                if (level >= 10) {
                    $dualOrchestrator.cancelPrimary();
                    BuildersKt__Builders_commonKt.launch$default($scope, null, null, new AppRootKt$AppRoot$6$1$callbacks$1$onTrimMemory$1($dualOrchestrator, null), 3, null);
                }
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
                $dualOrchestrator.cancelPrimary();
                BuildersKt__Builders_commonKt.launch$default($scope, null, null, new AppRootKt$AppRoot$6$1$callbacks$1$onLowMemory$1($dualOrchestrator, $modelController, null), 3, null);
            }

            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            }
        };
        final LifecycleEventObserver lifecycleObserver = new LifecycleEventObserver() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda29
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                AppRootKt.AppRoot$lambda$70$lambda$69$lambda$67($dualOrchestrator, $autoLoadAttempted$delegate, $foregroundCycle$delegate, lifecycleOwner, event);
            }
        };
        app.registerComponentCallbacks((ComponentCallbacks) r5);
        $lifecycleOwner.getLifecycle().addObserver(lifecycleObserver);
        return new DisposableEffectResult() { // from class: com.aiquantx.ui.AppRootKt$AppRoot$lambda$70$lambda$69$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $lifecycleOwner.getLifecycle().removeObserver(lifecycleObserver);
                app.unregisterComponentCallbacks(r5);
                $dualOrchestrator.cancelReview(false, "أُوقفت المراجعة عند إغلاق واجهة التطبيق");
                $dualOrchestrator.cancelPrimary();
                MlcReviewerRuntime.INSTANCE.abort();
            }
        };
    }

    static final void AppRoot$lambda$70$lambda$69$lambda$67(DualModelOrchestrator $dualOrchestrator, MutableState $autoLoadAttempted$delegate, MutableIntState $foregroundCycle$delegate, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (WhenMappings.$EnumSwitchMapping$0[event.ordinal()]) {
            case 1:
                $dualOrchestrator.cancelReview(false, "أُجّلت المراجعة عند مغادرة التطبيق للمقدمة");
                AppRoot$lambda$49($autoLoadAttempted$delegate, false);
                $dualOrchestrator.cancelPrimary();
                MlcReviewerRuntime.INSTANCE.abort();
                break;
            case 2:
                $foregroundCycle$delegate.setIntValue(AppRoot$lambda$43($foregroundCycle$delegate) + 1);
                break;
        }
    }

    static final DisposableEffectResult AppRoot$lambda$73$lambda$72(final View $view, State $settings$delegate, State $modelSnapshot$delegate, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        boolean shouldKeepOn = false;
        if (AppRoot$lambda$11($settings$delegate).getKeepScreenOnDuringInference() && SetsKt.setOf((Object[]) new ModelState[]{ModelState.LOADING, ModelState.RUNNING, ModelState.GENERATING}).contains(AppRoot$lambda$16($modelSnapshot$delegate).getState())) {
            shouldKeepOn = true;
        }
        $view.setKeepScreenOn(shouldKeepOn);
        return new DisposableEffectResult() { // from class: com.aiquantx.ui.AppRootKt$AppRoot$lambda$73$lambda$72$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $view.setKeepScreenOn(false);
            }
        };
    }

    private static final boolean AppRoot$lambda$76(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppRoot$lambda$77(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String AppRoot$lambda$79(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    static final Unit AppRoot$lambda$82$lambda$81(CoroutineScope $scope, Context $context, DatabaseBackupCoordinator $backupCoordinator, MutableState $backupBusy$delegate, MutableState $backupStatus$delegate, Uri uri) {
        if (uri != null) {
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new AppRootKt$AppRoot$createBackupLauncher$1$1$1($context, $backupCoordinator, $backupBusy$delegate, $backupStatus$delegate, uri, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$84$lambda$83(CoroutineScope $scope, Context $context, ModelSessionController $modelController, Function1 $onBeforeRestore, DatabaseBackupCoordinator $backupCoordinator, Function1 $onAfterRestore, MutableState $backupBusy$delegate, MutableState $backupStatus$delegate, Uri uri) {
        if (uri != null) {
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new AppRootKt$AppRoot$restoreBackupLauncher$1$1$1($context, $modelController, $onBeforeRestore, $backupCoordinator, $onAfterRestore, $backupBusy$delegate, $backupStatus$delegate, uri, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128(final boolean $qwenWorkspaceOnly, final Function0 $onCloseQwen, final List $visiblePages, final MutableState $selectedPage$delegate, final Function2 $engineScreen, final File $modelDirectory, final ConversationRepository $repository, final Set $installedModelIds, final DualModelOrchestrator $dualOrchestrator, final ManagedActivityResultLauncher $importMlcReviewerLauncher, final ManagedActivityResultLauncher $importQwenLauncher, final ModelSessionController $modelController, final ManagedActivityResultLauncher $createBackupLauncher, final ManagedActivityResultLauncher $restoreBackupLauncher, final LocalDiagnosticsLog $diagnostics, final State $settings$delegate, final MutableIntState $contextTokens$delegate, final CoroutineScope $scope, final SettingsStore $settingsStore, final State $modelSnapshot$delegate, final State $reviewerSnapshot$delegate, final State $network$delegate, final State $conversations$delegate, final MutableState $activeConversationId$delegate, final MutableState $mlcImportMessage$delegate, final MutableState $importModelId$delegate, final MutableState $importPickerOpen$delegate, final MutableState $autoLoadMessage$delegate, final MutableState $resourceSnapshot$delegate, final MutableState $backupBusy$delegate, final MutableState $backupStatus$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C356@18875L281,364@19167L10042,355@18844L10365:AppRoot.kt#30705k");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1103641493, $changed, -1, "com.aiquantx.ui.AppRoot.<anonymous> (AppRoot.kt:355)");
            }
            ScaffoldKt.m2767ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-404299225, true, new Function2() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppRootKt.AppRoot$lambda$128$lambda$88($qwenWorkspaceOnly, $onCloseQwen, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(825764924, true, new Function3() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AppRootKt.AppRoot$lambda$128$lambda$127($qwenWorkspaceOnly, $visiblePages, $selectedPage$delegate, $engineScreen, $modelDirectory, $repository, $installedModelIds, $dualOrchestrator, $importMlcReviewerLauncher, $importQwenLauncher, $modelController, $createBackupLauncher, $restoreBackupLauncher, $diagnostics, $settings$delegate, $contextTokens$delegate, $scope, $settingsStore, $modelSnapshot$delegate, $reviewerSnapshot$delegate, $network$delegate, $conversations$delegate, $activeConversationId$delegate, $mlcImportMessage$delegate, $importModelId$delegate, $importPickerOpen$delegate, $autoLoadMessage$delegate, $resourceSnapshot$delegate, $backupBusy$delegate, $backupStatus$delegate, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128$lambda$88(final boolean $qwenWorkspaceOnly, final Function0 $onCloseQwen, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C359@18990L134,357@18893L249:AppRoot.kt#30705k");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-404299225, $changed, -1, "com.aiquantx.ui.AppRoot.<anonymous>.<anonymous> (AppRoot.kt:357)");
            }
            AppBarKt.m2092TopAppBarGHTll3U(ComposableSingletons$AppRootKt.INSTANCE.m8376getLambda$1782820373$ui(), null, null, ComposableLambdaKt.rememberComposableLambda(1985733526, true, new Function3() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda46
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AppRootKt.AppRoot$lambda$128$lambda$88$lambda$87($qwenWorkspaceOnly, $onCloseQwen, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), 0.0f, null, null, null, $composer, 3078, 246);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128$lambda$88$lambda$87(boolean $qwenWorkspaceOnly, Function0 $onCloseQwen, RowScope TopAppBar, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(TopAppBar, "$this$TopAppBar");
        ComposerKt.sourceInformation($composer, "C:AppRoot.kt#30705k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1985733526, $changed, -1, "com.aiquantx.ui.AppRoot.<anonymous>.<anonymous>.<anonymous> (AppRoot.kt:360)");
            }
            if ($qwenWorkspaceOnly) {
                $composer.startReplaceGroup(1324440693);
                ComposerKt.sourceInformation($composer, "360@19039L63");
                ButtonKt.TextButton($onCloseQwen, null, false, null, null, null, null, null, null, ComposableSingletons$AppRootKt.INSTANCE.getLambda$1213835070$ui(), $composer, 805306368, 510);
            } else {
                $composer.startReplaceGroup(-1910901108);
            }
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x071f  */
    /* JADX WARN: Code duplicated, block: B:105:0x072a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0731  */
    /* JADX WARN: Code duplicated, block: B:110:0x0805  */
    /* JADX WARN: Code duplicated, block: B:113:0x0811  */
    /* JADX WARN: Code duplicated, block: B:114:0x0817  */
    /* JADX WARN: Code duplicated, block: B:117:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:121:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:125:0x09bc  */
    /* JADX WARN: Code duplicated, block: B:128:0x09c8  */
    /* JADX WARN: Code duplicated, block: B:129:0x09ce  */
    /* JADX WARN: Code duplicated, block: B:132:0x0a94  */
    /* JADX WARN: Code duplicated, block: B:136:0x0aa0  */
    /* JADX WARN: Code duplicated, block: B:181:0x0dae A[PHI: r9 r21
      0x0dae: PHI (r9v6 '$composer' androidx.compose.runtime.Composer) = (r9v5 '$composer' androidx.compose.runtime.Composer), (r9v7 '$composer' androidx.compose.runtime.Composer) binds: [B:180:0x0dac, B:169:0x0cba] A[DONT_GENERATE, DONT_INLINE]
      0x0dae: PHI (r21v5 '$composer$iv$iv' androidx.compose.runtime.Composer) = 
      (r21v4 '$composer$iv$iv' androidx.compose.runtime.Composer)
      (r21v6 '$composer$iv$iv' androidx.compose.runtime.Composer)
     binds: [B:180:0x0dac, B:169:0x0cba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:267:0x12af  */
    /* JADX WARN: Code duplicated, block: B:268:0x12b2  */
    /* JADX WARN: Code duplicated, block: B:271:0x12c0  */
    /* JADX WARN: Code duplicated, block: B:272:0x12c3  */
    /* JADX WARN: Code duplicated, block: B:274:0x130b A[PHI: r9 r21
      0x130b: PHI (r9v28 '$composer' androidx.compose.runtime.Composer) = 
      (r9v1 '$composer' androidx.compose.runtime.Composer)
      (r9v2 '$composer' androidx.compose.runtime.Composer)
      (r9v3 '$composer' androidx.compose.runtime.Composer)
      (r9v4 '$composer' androidx.compose.runtime.Composer)
      (r9v6 '$composer' androidx.compose.runtime.Composer)
      (r9v19 '$composer' androidx.compose.runtime.Composer)
      (r9v24 '$composer' androidx.compose.runtime.Composer)
      (r9v26 '$composer' androidx.compose.runtime.Composer)
      (r9v29 '$composer' androidx.compose.runtime.Composer)
     binds: [B:256:0x1204, B:228:0x109c, B:206:0x0f23, B:202:0x0ed9, B:181:0x0dae, B:141:0x0b3f, B:91:0x0608, B:60:0x0518, B:57:0x04f9] A[DONT_GENERATE, DONT_INLINE]
      0x130b: PHI (r21v15 '$composer$iv$iv' androidx.compose.runtime.Composer) = 
      (r21v0 '$composer$iv$iv' androidx.compose.runtime.Composer)
      (r21v1 '$composer$iv$iv' androidx.compose.runtime.Composer)
      (r21v2 '$composer$iv$iv' androidx.compose.runtime.Composer)
      (r21v3 '$composer$iv$iv' androidx.compose.runtime.Composer)
      (r21v5 '$composer$iv$iv' androidx.compose.runtime.Composer)
      (r21v7 '$composer$iv$iv' androidx.compose.runtime.Composer)
      (r21v11 '$composer$iv$iv' androidx.compose.runtime.Composer)
      (r21v13 '$composer$iv$iv' androidx.compose.runtime.Composer)
      (r21v16 '$composer$iv$iv' androidx.compose.runtime.Composer)
     binds: [B:256:0x1204, B:228:0x109c, B:206:0x0f23, B:202:0x0ed9, B:181:0x0dae, B:141:0x0b3f, B:91:0x0608, B:60:0x0518, B:57:0x04f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static final Unit AppRoot$lambda$128$lambda$127(boolean $qwenWorkspaceOnly, List $visiblePages, final MutableState $selectedPage$delegate, Function2 $engineScreen, File $modelDirectory, ConversationRepository $repository, Set $installedModelIds, DualModelOrchestrator $dualOrchestrator, final ManagedActivityResultLauncher $importMlcReviewerLauncher, final ManagedActivityResultLauncher $importQwenLauncher, ModelSessionController $modelController, final ManagedActivityResultLauncher $createBackupLauncher, final ManagedActivityResultLauncher $restoreBackupLauncher, final LocalDiagnosticsLog $diagnostics, final State $settings$delegate, final MutableIntState $contextTokens$delegate, final CoroutineScope $scope, final SettingsStore $settingsStore, State $modelSnapshot$delegate, State $reviewerSnapshot$delegate, State $network$delegate, State $conversations$delegate, MutableState $activeConversationId$delegate, MutableState $mlcImportMessage$delegate, final MutableState $importModelId$delegate, final MutableState $importPickerOpen$delegate, MutableState $autoLoadMessage$delegate, MutableState $resourceSnapshot$delegate, final MutableState $backupBusy$delegate, MutableState $backupStatus$delegate, PaddingValues padding, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2;
        Function0<ComposeUiNode> function1;
        Composer $composer3;
        DeviceResources current;
        String str;
        String str2;
        String str3;
        List files;
        String str4;
        Set<String> transports;
        final MutableState mutableState;
        Composer $composer4;
        Composer $composer5;
        boolean invalid$iv;
        Object it$iv;
        Composer $composer6;
        Object obj;
        Composer $composer7;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function2;
        boolean invalid$iv2;
        Object value$iv;
        Composer $composer8;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function3;
        boolean invalid$iv3;
        Object value$iv2;
        Composer $composer9;
        Set<String> transports2;
        Function0<ComposeUiNode> function4;
        MeasurePolicy measurePolicy$iv$iv;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation($composer, "CN(padding)365@19192L10007:AppRoot.kt#30705k");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(padding) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if ($composer.shouldExecute(($dirty2 & 19) != 18, $dirty2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(825764924, $dirty2, -1, "com.aiquantx.ui.AppRoot.<anonymous>.<anonymous> (AppRoot.kt:365)");
            }
            Modifier modifier$iv = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            int $changed$iv = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, $changed$iv);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor3;
                $composer.createNode(function0);
            } else {
                function0 = constructor3;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4369constructorimpl($composer);
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 891429866, "C382@20038L21,381@19972L9213:AppRoot.kt#30705k");
            if ($qwenWorkspaceOnly) {
                $composer2 = $composer;
                $composer2.startReplaceGroup(872017200);
            } else {
                $composer.startReplaceGroup(891166799);
                ComposerKt.sourceInformation($composer, "368@19374L21,367@19304L593,379@19918L19");
                Modifier modifier$iv2 = PaddingKt.m826paddingVpY3zN4$default(ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null), Dp.m7907constructorimpl(8), 0.0f, 2, null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                int $changed$iv2 = ((48 >> 3) & 14) | ((48 >> 3) & 112);
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, $changed$iv2);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function4 = constructor4;
                    $composer.createNode(function4);
                } else {
                    function4 = constructor4;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4369constructorimpl($composer);
                MeasurePolicy measurePolicy$iv$iv2 = measurePolicy$iv2;
                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -777613109, "C:AppRoot.kt#30705k");
                $composer.startReplaceGroup(2053126091);
                ComposerKt.sourceInformation($composer, "*374@19730L27,375@19799L20,372@19607L242");
                List $this$forEach$iv = $visiblePages;
                int $i$f$forEach = 0;
                for (Object element$iv : $this$forEach$iv) {
                    Iterable $this$forEach$iv2 = $this$forEach$iv;
                    final AppPage page = (AppPage) element$iv;
                    int $i$f$forEach2 = $i$f$forEach;
                    Modifier materialized$iv$iv3 = materialized$iv$iv2;
                    boolean zAreEqual = Intrinsics.areEqual(AppRoot$lambda$31($selectedPage$delegate), page.getKey());
                    ComposerKt.sourceInformationMarkerStart($composer, -299661723, "CC(remember):AppRoot.kt#9igjgp");
                    boolean invalid$iv4 = $composer.changed($selectedPage$delegate) | $composer.changed(page);
                    Object value$iv3 = $composer.rememberedValue();
                    if (invalid$iv4) {
                        measurePolicy$iv$iv = measurePolicy$iv$iv2;
                    } else {
                        measurePolicy$iv$iv = measurePolicy$iv$iv2;
                        if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ChipKt.FilterChip(zAreEqual, (Function0) value$iv3, ComposableLambdaKt.rememberComposableLambda(1555351901, true, new Function2() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda35
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$93$lambda$92$lambda$91(page, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, $composer, 54), null, false, null, null, null, null, null, null, null, $composer, 384, 0, 4088);
                        $this$forEach$iv = $this$forEach$iv2;
                        $i$f$forEach = $i$f$forEach2;
                        materialized$iv$iv2 = materialized$iv$iv3;
                        measurePolicy$iv$iv2 = measurePolicy$iv$iv;
                    }
                    value$iv3 = new Function0() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$93$lambda$92$lambda$90$lambda$89(page, $selectedPage$delegate);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ChipKt.FilterChip(zAreEqual, (Function0) value$iv3, ComposableLambdaKt.rememberComposableLambda(1555351901, true, new Function2() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$93$lambda$92$lambda$91(page, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, $composer, 54), null, false, null, null, null, null, null, null, null, $composer, 384, 0, 4088);
                    $this$forEach$iv = $this$forEach$iv2;
                    $i$f$forEach = $i$f$forEach2;
                    materialized$iv$iv2 = materialized$iv$iv3;
                    measurePolicy$iv$iv2 = measurePolicy$iv$iv;
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                DividerKt.m2401HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer, 0, 7);
                $composer2 = $composer;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv3 = PaddingKt.m824padding3ABfNKs(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null), Dp.m7907constructorimpl(16));
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(12));
            Composer $composer$iv = $composer2;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer$iv, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv3 = (48 << 3) & 112;
            Composer $composer$iv$iv = $composer$iv;
            ComposerKt.sourceInformationMarkerStart($composer$iv$iv, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer$iv$iv, modifier$iv3);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv.startReusableNode();
            if ($composer$iv$iv.getInserting()) {
                function1 = constructor5;
                $composer$iv$iv.createNode(function1);
            } else {
                function1 = constructor5;
                $composer$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4369constructorimpl($composer$iv$iv);
            Composer $composer10 = $composer2;
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer$iv$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv$iv, 1723130247, "C:AppRoot.kt#30705k");
            String strAppRoot$lambda$31 = AppRoot$lambda$31($selectedPage$delegate);
            switch (strAppRoot$lambda$31.hashCode()) {
                case -1983070683:
                    $composer3 = $composer$iv$iv;
                    $composer$iv$iv = $composer$iv$iv;
                    if (strAppRoot$lambda$31.equals("resources")) {
                        $composer3.startReplaceGroup(1727210807);
                        ComposerKt.sourceInformation($composer3, "440@24681L10,440@24638L69,441@24736L67,442@24832L62,443@24923L70,444@25022L74,445@25125L124,446@25278L97,447@25529L10,447@25404L146");
                        DeviceResources current2 = AppRoot$lambda$34($resourceSnapshot$delegate);
                        TextKt.m3074TextNvy7gAk("موارد الجهاز", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getHeadlineMedium(), $composer3, 6, 0, 131070);
                        InfoCard("الذاكرة المتاحة", formatBytes(current2.getAvailableRamBytes()), $composer3, 6);
                        InfoCard("إجمالي الذاكرة", formatBytes(current2.getTotalRamBytes()), $composer3, 6);
                        InfoCard("التخزين المتاح", formatBytes(current2.getAvailableStorageBytes()), $composer3, 6);
                        Integer batteryPercent = current2.getBatteryPercent();
                        if (batteryPercent != null) {
                            current = current2;
                            str = batteryPercent.intValue() + "%";
                            if (str == null) {
                            }
                            InfoCard("البطارية", str, $composer3, 6);
                            if (current.getRamPressure()) {
                                str2 = "مرتفع — يفضّل إيقاف النموذج أو تجنب تحميله";
                            } else {
                                str2 = "ضمن الحدود الاسترشادية";
                            }
                            InfoCard("ضغط الذاكرة", str2, $composer3, 6);
                            if (current.getStoragePressure()) {
                                str3 = "منخفضة — أقل من 1 GiB متاح";
                            } else {
                                str3 = "متاحة";
                            }
                            InfoCard("مساحة التخزين", str3, $composer3, 6);
                            TextKt.m3074TextNvy7gAk("تتحدث القراءات كل 5 ثوانٍ أثناء عرض هذه الشاشة فقط. لا يجري قياس حرارة المعالج أو استخدام CPU.", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 6, 0, 131070);
                            $composer3.endReplaceGroup();
                            Unit unit = Unit.INSTANCE;
                        } else {
                            current = current2;
                        }
                        str = "غير متاح";
                        InfoCard("البطارية", str, $composer3, 6);
                        if (current.getRamPressure()) {
                            str2 = "مرتفع — يفضّل إيقاف النموذج أو تجنب تحميله";
                        } else {
                            str2 = "ضمن الحدود الاسترشادية";
                        }
                        InfoCard("ضغط الذاكرة", str2, $composer3, 6);
                        if (current.getStoragePressure()) {
                            str3 = "منخفضة — أقل من 1 GiB متاح";
                        } else {
                            str3 = "متاحة";
                        }
                        InfoCard("مساحة التخزين", str3, $composer3, 6);
                        TextKt.m3074TextNvy7gAk("تتحدث القراءات كل 5 ثوانٍ أثناء عرض هذه الشاشة فقط. لا يجري قياس حرارة المعالج أو استخدام CPU.", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 6, 0, 131070);
                        $composer3.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                    } else {
                        $composer3.startReplaceGroup(1702825370);
                        $composer3.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                    }
                    break;
                case -1884274053:
                    $composer3 = $composer$iv$iv;
                    $composer$iv$iv = $composer$iv$iv;
                    if (strAppRoot$lambda$31.equals("storage")) {
                        $composer3.startReplaceGroup(1725896128);
                        ComposerKt.sourceInformation($composer3, "425@23309L10,425@23264L71,426@23364L81,427@23474L53,*430@23794L110");
                        TextKt.m3074TextNvy7gAk("التخزين المحلي", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getHeadlineMedium(), $composer3, 6, 0, 131070);
                        InfoCard("قاعدة البيانات", "Room / SQLite · " + AppRoot$lambda$6($conversations$delegate).size() + " محادثة محفوظة", $composer3, 6);
                        String absolutePath = $modelDirectory.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        InfoCard("مجلد النماذج", absolutePath, $composer3, 6);
                        File[] fileArrListFiles = $modelDirectory.listFiles();
                        if (fileArrListFiles != null) {
                            Collection destination$iv$iv = new ArrayList();
                            int length = fileArrListFiles.length;
                            int $i$f$filter = 0;
                            while ($i$f$filter < length) {
                                int i7 = length;
                                File file = fileArrListFiles[$i$f$filter];
                                if (file.isFile()) {
                                    destination$iv$iv.add(file);
                                }
                                $i$f$filter++;
                                length = i7;
                            }
                            files = (List) destination$iv$iv;
                        } else {
                            files = null;
                        }
                        if (files == null) {
                            files = CollectionsKt.emptyList();
                        }
                        if (files.isEmpty()) {
                            $composer3.startReplaceGroup(1579708241);
                            ComposerKt.sourceInformation($composer3, "429@23676L73");
                            InfoCard("ملفات النماذج", "لا توجد ملفات GGUF في المجلد الخاص بالتطبيق.", $composer3, 54);
                        } else {
                            $composer3.startReplaceGroup(1702825370);
                        }
                        $composer3.endReplaceGroup();
                        Iterable $this$forEach$iv3 = files;
                        int $i$f$forEach3 = 0;
                        Iterator it = $this$forEach$iv3.iterator();
                        while (it.hasNext()) {
                            Object element$iv2 = it.next();
                            File it2 = (File) element$iv2;
                            List files2 = files;
                            String name = it2.getName();
                            Iterable $this$forEach$iv4 = $this$forEach$iv3;
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            InfoCard(name, formatBytes(it2.length()) + " · " + (it2.canRead() ? "قابل للقراءة" : "غير قابل للقراءة"), $composer3, 0);
                            files = files2;
                            $this$forEach$iv3 = $this$forEach$iv4;
                            it = it;
                            $i$f$forEach3 = $i$f$forEach3;
                        }
                        $composer3.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                    } else {
                        $composer3.startReplaceGroup(1702825370);
                        $composer3.endReplaceGroup();
                        Unit unit5 = Unit.INSTANCE;
                    }
                    break;
                case -1396673086:
                    $composer3 = $composer$iv$iv;
                    $composer$iv$iv = $composer$iv$iv;
                    if (strAppRoot$lambda$31.equals("backup")) {
                        $composer3.startReplaceGroup(1728279284);
                        ComposerKt.sourceInformation($composer3, "450@25700L10,450@25643L83,451@25755L102,452@25903L86,452@26014L134,452@25886L262,455@26202L88,455@26177L226,459@26512L304,460@26845L188");
                        TextKt.m3074TextNvy7gAk("النسخ الاحتياطي والاستعادة", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getHeadlineMedium(), $composer3, 6, 0, 131070);
                        InfoCard("المحتوى", "نسخة ZIP تشمل المحادثات وقاعدة التداول وملفات GGUF والإعدادات مع بصمات SHA-256.", $composer3, 54);
                        ComposerKt.sourceInformationMarkerStart($composer3, 1579779518, "CC(remember):AppRoot.kt#9igjgp");
                        boolean invalid$iv5 = $composer3.changedInstance($createBackupLauncher);
                        Object value$iv4 = $composer3.rememberedValue();
                        if (invalid$iv5 || value$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function0() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda40
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$108$lambda$107($createBackupLauncher);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv4);
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ButtonKt.Button((Function0) value$iv4, null, !AppRoot$lambda$76($backupBusy$delegate), null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1656815276, true, new Function3() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda41
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$109($backupBusy$delegate, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, $composer3, 54), $composer3, 805306368, 506);
                        ComposerKt.sourceInformationMarkerStart($composer3, 1579789088, "CC(remember):AppRoot.kt#9igjgp");
                        boolean invalid$iv6 = $composer3.changedInstance($restoreBackupLauncher);
                        Object it$iv2 = $composer3.rememberedValue();
                        if (invalid$iv6 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv5 = new Function0() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda42
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$111$lambda$110($restoreBackupLauncher);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv5);
                            it$iv2 = value$iv5;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ButtonKt.OutlinedButton((Function0) it$iv2, null, !AppRoot$lambda$76($backupBusy$delegate), null, null, null, null, null, null, ComposableSingletons$AppRootKt.INSTANCE.m8375getLambda$1429088682$ui(), $composer3, 805306368, 506);
                        String it3 = AppRoot$lambda$79($backupStatus$delegate);
                        if (it3 == null) {
                            $composer3.startReplaceGroup(1729061940);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(1729061941);
                            ComposerKt.sourceInformation($composer3, "*458@26452L29");
                            InfoCard("نتيجة العملية", it3, $composer3, 6);
                            Unit unit6 = Unit.INSTANCE;
                            $composer3.endReplaceGroup();
                            Unit unit7 = Unit.INSTANCE;
                        }
                        InfoCard("تحذير الاستعادة", "الاستعادة تستبدل قاعدة المحادثات ومجموعة ملفات GGUF والإعدادات الموجودة في النسخة. قاعدة محرك التداول تُستعاد إذا كانت موجودة داخل الأرشيف؛ إن لم تكن موجودة يُحتفظ بالقاعدة الحالية. اختر ملفاً موثوقاً ولا تغلق التطبيق أثناء العملية؛ يتم إيقاف النموذج والمحرك قبل الاستعادة.", $composer3, 54);
                        InfoCard("حدود النسخة", "لا تتضمن السجلات التشخيصية أو أسرار التوقيع. تُستعاد إعدادات التطبيق وملفات GGUF عند وجودها في النسخة. بصمات SHA-256 تكشف التلف العرضي ولا تثبت هوية ناشر النسخة.", $composer3, 54);
                        $composer3.endReplaceGroup();
                        Unit unit8 = Unit.INSTANCE;
                    } else {
                        $composer3.startReplaceGroup(1702825370);
                        $composer3.endReplaceGroup();
                        Unit unit9 = Unit.INSTANCE;
                    }
                    break;
                case -1298662846:
                    $composer3 = $composer$iv$iv;
                    $composer$iv$iv = $composer$iv$iv;
                    if (strAppRoot$lambda$31.equals("engine")) {
                        $composer3.startReplaceGroup(1579598390);
                        ComposerKt.sourceInformation($composer3, "386@20245L14");
                        $engineScreen.invoke($composer3, 0);
                        $composer3.endReplaceGroup();
                        Unit unit10 = Unit.INSTANCE;
                    } else {
                        $composer3.startReplaceGroup(1702825370);
                        $composer3.endReplaceGroup();
                        Unit unit11 = Unit.INSTANCE;
                    }
                    break;
                case 3208415:
                    $composer3 = $composer$iv$iv;
                    $composer$iv$iv = $composer$iv$iv;
                    if (strAppRoot$lambda$31.equals("home")) {
                        $composer3.startReplaceGroup(1722997008);
                        ComposerKt.sourceInformation($composer3, "388@20366L10,388@20324L68,389@20421L117,390@20567L100,391@20696L422,398@21147L159,399@21335L76,400@21440L86");
                        TextKt.m3074TextNvy7gAk("لوحة التحكم", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getHeadlineMedium(), $composer3, 6, 0, 131070);
                        InfoCard("الذكاء الاصطناعي المحلي", "محرك استدلال C++ محلي عبر JNI. الرسائل لا تغادر الهاتف إلى خادم استدلال خارجي.", $composer3, 54);
                        InfoCard("النماذج", "Qwen3.5-2B هو النموذج الأساسي، وQwen3-0.6B مخصص للمراجعة التلقائية عند توفره.", $composer3, 54);
                        ModelPairStatus(AppRoot$lambda$16($modelSnapshot$delegate).getState(), AppRoot$lambda$27($reviewerSnapshot$delegate), MlcReviewerModelInstaller.INSTANCE.isInstalled(new File($modelDirectory, "mlc/Qwen3-0.6B-q4f16_1-MLC")), $composer3, 0);
                        NetworkState networkStateAppRoot$lambda$8 = AppRoot$lambda$8($network$delegate);
                        if (networkStateAppRoot$lambda$8 != null && networkStateAppRoot$lambda$8.getConnected()) {
                            NetworkState networkStateAppRoot$lambda$9 = AppRoot$lambda$8($network$delegate);
                            String strJoinToString$default = (networkStateAppRoot$lambda$9 == null || (transports = networkStateAppRoot$lambda$9.getTransports()) == null) ? null : CollectionsKt.joinToString$default(transports, null, null, null, 0, null, null, 63, null);
                            if (strJoinToString$default == null) {
                                strJoinToString$default = "";
                            }
                            str4 = "متصل بالإنترنت عبر " + strJoinToString$default;
                        } else {
                            str4 = "غير متصل أو جارٍ تحديد الحالة";
                        }
                        InfoCard("الاتصال", str4, $composer3, 6);
                        InfoCard("المحادثات المحفوظة", AppRoot$lambda$6($conversations$delegate).size() + " محادثة محفوظة محلياً", $composer3, 6);
                        InfoCard("محرك AI-QUANT-X الأصلي", "التداول محاكاة ورقية فقط؛ لا تُرسل أوامر حقيقية.", $composer3, 54);
                        $composer3.endReplaceGroup();
                        Unit unit12 = Unit.INSTANCE;
                    } else {
                        $composer3.startReplaceGroup(1702825370);
                        $composer3.endReplaceGroup();
                        Unit unit13 = Unit.INSTANCE;
                    }
                    break;
                case 3327407:
                    $composer3 = $composer$iv$iv;
                    $composer$iv$iv = $composer$iv$iv;
                    if (strAppRoot$lambda$31.equals("logs")) {
                        $composer3.startReplaceGroup(1729725806);
                        ComposerKt.sourceInformation($composer3, "463@27171L10,463@27124L73,464@27226L116,465@27371L88,466@27541L10,466@27488L74,467@27616L138,467@27591L193");
                        TextKt.m3074TextNvy7gAk("السجلات والتشخيص", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getHeadlineMedium(), $composer3, 6, 0, 131070);
                        InfoCard("حالة التطبيق", "سجل محلي محدود الحجم داخل مساحة التطبيق الخاصة. لا تُسجل نصوص المحادثات أو كلمات المرور.", $composer3, 54);
                        InfoCard("حالة المحرك", "محرك llama.cpp مثبت الإصدار؛ MLC LLM ما زال مسار دمج منفصلاً.", $composer3, 54);
                        TextKt.m3074TextNvy7gAk(LocalDiagnosticsLog.readRecent$default($diagnostics, 0, 1, null), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 131070);
                        ComposerKt.sourceInformationMarkerStart($composer3, 1579834386, "CC(remember):AppRoot.kt#9igjgp");
                        boolean invalid$iv7 = $composer3.changedInstance($diagnostics) | $composer3.changed($settings$delegate);
                        Object it$iv3 = $composer3.rememberedValue();
                        if (invalid$iv7 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv6 = new Function0() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$114$lambda$113($diagnostics, $settings$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv6);
                            it$iv3 = value$iv6;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ButtonKt.OutlinedButton((Function0) it$iv3, null, false, null, null, null, null, null, null, ComposableSingletons$AppRootKt.INSTANCE.m8377getLambda$2133949003$ui(), $composer3, 805306368, 510);
                        $composer3.endReplaceGroup();
                        Unit unit14 = Unit.INSTANCE;
                    } else {
                        $composer3.startReplaceGroup(1702825370);
                        $composer3.endReplaceGroup();
                        Unit unit15 = Unit.INSTANCE;
                    }
                    break;
                case 1429828318:
                    $composer$iv$iv = $composer$iv$iv;
                    if (strAppRoot$lambda$31.equals("assistant")) {
                        $composer$iv$iv.startReplaceGroup(1579643084);
                        ComposerKt.sourceInformation($composer$iv$iv, "406@21847L29,411@22190L131,412@22371L31,413@22449L278,402@21592L1604");
                        List<ConversationEntity> listAppRoot$lambda$6 = AppRoot$lambda$6($conversations$delegate);
                        String strAppRoot$lambda$37 = AppRoot$lambda$37($activeConversationId$delegate);
                        ComposerKt.sourceInformationMarkerStart($composer$iv$iv, 1579649669, "CC(remember):AppRoot.kt#9igjgp");
                        Object it$iv4 = $composer$iv$iv.rememberedValue();
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                            mutableState = $activeConversationId$delegate;
                            Object value$iv7 = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$95$lambda$94(mutableState, (String) obj2);
                                }
                            };
                            $composer$iv$iv.updateRememberedValue(value$iv7);
                            it$iv4 = value$iv7;
                        } else {
                            mutableState = $activeConversationId$delegate;
                        }
                        Function1 function5 = (Function1) it$iv4;
                        ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
                        DualModelOrchestrator.ReviewSnapshot reviewSnapshotAppRoot$lambda$27 = AppRoot$lambda$27($reviewerSnapshot$delegate);
                        String strAppRoot$lambda$54 = AppRoot$lambda$54($mlcImportMessage$delegate);
                        ComposerKt.sourceInformationMarkerStart($composer$iv$iv, 1579660747, "CC(remember):AppRoot.kt#9igjgp");
                        boolean invalid$iv8 = $composer$iv$iv.changedInstance($importMlcReviewerLauncher);
                        Object it$iv5 = $composer$iv$iv.rememberedValue();
                        if (invalid$iv8 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv8 = new Function0() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda37
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$97$lambda$96($importMlcReviewerLauncher);
                                }
                            };
                            $composer$iv$iv.updateRememberedValue(value$iv8);
                            it$iv5 = value$iv8;
                        }
                        Function0 function6 = (Function0) it$iv5;
                        ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
                        ComposerKt.sourceInformationMarkerStart($composer$iv$iv, 1579666439, "CC(remember):AppRoot.kt#9igjgp");
                        Object it$iv6 = $composer$iv$iv.rememberedValue();
                        if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv9 = new Function0() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda38
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$99$lambda$98(mutableState);
                                }
                            };
                            $composer$iv$iv.updateRememberedValue(value$iv9);
                            it$iv6 = value$iv9;
                        }
                        Function0 function7 = (Function0) it$iv6;
                        ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
                        ComposerKt.sourceInformationMarkerStart($composer$iv$iv, 1579669182, "CC(remember):AppRoot.kt#9igjgp");
                        boolean invalid$iv9 = $composer$iv$iv.changedInstance($importQwenLauncher);
                        Object it$iv7 = $composer$iv$iv.rememberedValue();
                        if (invalid$iv9 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv10 = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda39
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$101$lambda$100($importQwenLauncher, $importModelId$delegate, $importPickerOpen$delegate, (ModelId) obj2);
                                }
                            };
                            $composer$iv$iv.updateRememberedValue(value$iv10);
                            it$iv7 = value$iv10;
                        }
                        Function1 function8 = (Function1) it$iv7;
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        String strAppRoot$lambda$57 = AppRoot$lambda$57($autoLoadMessage$delegate);
                        if (StringsKt.isBlank(strAppRoot$lambda$57)) {
                            strAppRoot$lambda$57 = AppRoot$lambda$16($modelSnapshot$delegate).getMessage();
                        }
                        AssistantScreen(listAppRoot$lambda$6, $repository, strAppRoot$lambda$37, function5, $installedModelIds, $dualOrchestrator, reviewSnapshotAppRoot$lambda$27, strAppRoot$lambda$54, function6, function7, function8, $modelController, strAppRoot$lambda$57, SetsKt.setOf((Object[]) new ModelState[]{ModelState.RUNNING, ModelState.GENERATING}).contains(AppRoot$lambda$16($modelSnapshot$delegate).getState()), AppRoot$lambda$16($modelSnapshot$delegate).getModelId(), AppRoot$lambda$16($modelSnapshot$delegate).getState(), $composer$iv$iv, 805309440, 0);
                        $composer3 = $composer$iv$iv;
                        $composer3.endReplaceGroup();
                        Unit unit16 = Unit.INSTANCE;
                    } else {
                        $composer3 = $composer$iv$iv;
                        $composer3.startReplaceGroup(1702825370);
                        $composer3.endReplaceGroup();
                        Unit unit17 = Unit.INSTANCE;
                    }
                    break;
                case 1434631203:
                    if (strAppRoot$lambda$31.equals("settings")) {
                        $composer$iv$iv.startReplaceGroup(1730492746);
                        ComposerKt.sourceInformation($composer$iv$iv, "470@27919L10,470@27879L66,471@27974L48,472@28107L30,472@28051L124,473@28221L189,473@28204L233,474@28466L257,475@28752L286,476@29098L10,476@29067L52");
                        TextKt.m3074TextNvy7gAk("الإعدادات", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer$iv$iv, MaterialTheme.$stable).getHeadlineMedium(), $composer$iv$iv, 6, 0, 131070);
                        TextKt.m3074TextNvy7gAk("حجم السياق الافتراضي: " + AppRoot$lambda$18($contextTokens$delegate) + " رمز", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer$iv$iv, 0, 0, 262142);
                        float fAppRoot$lambda$18 = AppRoot$lambda$18($contextTokens$delegate);
                        ComposerKt.sourceInformationMarkerStart($composer$iv$iv, 1579849990, "CC(remember):AppRoot.kt#9igjgp");
                        boolean invalid$iv10 = $composer$iv$iv.changed($contextTokens$delegate);
                        Object value$iv11 = $composer$iv$iv.rememberedValue();
                        if (!invalid$iv10) {
                            $composer4 = $composer$iv$iv;
                            if (value$iv11 == Composer.INSTANCE.getEmpty()) {
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer5 = $composer4;
                            SliderKt.Slider(fAppRoot$lambda$18, (Function1) value$iv11, null, false, RangesKt.rangeTo(512.0f, 2048.0f), 5, null, null, null, $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 460);
                            ComposerKt.sourceInformationMarkerStart($composer5, 1579853797, "CC(remember):AppRoot.kt#9igjgp");
                            invalid$iv = $composer5.changedInstance($scope) | $composer5.changedInstance($settingsStore) | $composer5.changed($contextTokens$delegate) | $composer5.changed($settings$delegate) | $composer5.changedInstance($diagnostics);
                            it$iv = $composer5.rememberedValue();
                            if (!invalid$iv) {
                                $composer6 = $composer5;
                                if (it$iv == Composer.INSTANCE.getEmpty()) {
                                    obj = null;
                                }
                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                $composer7 = $composer6;
                                ButtonKt.Button((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$AppRootKt.INSTANCE.getLambda$1228431378$ui(), $composer7, 805306368, 510);
                                Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj);
                                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getSpaceBetween();
                                ComposerKt.sourceInformationMarkerStart($composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                                int $changed$iv3 = ((54 >> 3) & 14) | ((54 >> 3) & 112);
                                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer7, $changed$iv3);
                                int $changed$iv$iv4 = (54 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                                CompositionLocalMap localMap$iv$iv4 = $composer7.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer7, modifier$iv4);
                                constructor = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer7.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer7.startReusableNode();
                                if ($composer7.getInserting()) {
                                    function2 = constructor;
                                    $composer7.createNode(function2);
                                } else {
                                    function2 = constructor;
                                    $composer7.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4369constructorimpl($composer7);
                                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                                int i8 = ($changed$iv$iv$iv4 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                int i9 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer7, 1983661967, "C474@28547L31,474@28644L76,474@28580L141:AppRoot.kt#30705k");
                                TextKt.m3074TextNvy7gAk("تفعيل السجلات التشخيصية", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer7, 6, 0, 262142);
                                boolean diagnosticsEnabled = AppRoot$lambda$11($settings$delegate).getDiagnosticsEnabled();
                                ComposerKt.sourceInformationMarkerStart($composer7, 479634098, "CC(remember):AppRoot.kt#9igjgp");
                                invalid$iv2 = $composer7.changedInstance($scope) | $composer7.changedInstance($settingsStore);
                                value$iv = $composer7.rememberedValue();
                                if (!invalid$iv2) {
                                    $composer8 = $composer7;
                                    if (value$iv == Composer.INSTANCE.getEmpty()) {
                                    }
                                    ComposerKt.sourceInformationMarkerEnd($composer8);
                                    Composer $composer11 = $composer8;
                                    SwitchKt.Switch(diagnosticsEnabled, (Function1) value$iv, null, null, false, null, null, $composer11, 0, 124);
                                    ComposerKt.sourceInformationMarkerEnd($composer11);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    $composer7.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getSpaceBetween();
                                    ComposerKt.sourceInformationMarkerStart($composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getTop();
                                    MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer7, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                    int $changed$iv$iv5 = (54 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                                    CompositionLocalMap localMap$iv$iv5 = $composer7.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer7, modifier$iv5);
                                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer7.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer7.startReusableNode();
                                    if ($composer7.getInserting()) {
                                        function3 = constructor2;
                                        $composer7.createNode(function3);
                                    } else {
                                        function3 = constructor2;
                                        $composer7.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4369constructorimpl($composer7);
                                    Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                    Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                    Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i10 = ($changed$iv$iv$iv5 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                                    int i11 = ((54 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer7, 85959867, "C475@28833L42,475@28950L85,475@28877L159:AppRoot.kt#30705k");
                                    TextKt.m3074TextNvy7gAk("إبقاء الشاشة مضاءة أثناء الاستدلال", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer7, 6, 0, 262142);
                                    boolean keepScreenOnDuringInference = AppRoot$lambda$11($settings$delegate).getKeepScreenOnDuringInference();
                                    ComposerKt.sourceInformationMarkerStart($composer7, 1249702514, "CC(remember):AppRoot.kt#9igjgp");
                                    invalid$iv3 = $composer7.changedInstance($scope) | $composer7.changedInstance($settingsStore);
                                    value$iv2 = $composer7.rememberedValue();
                                    if (!invalid$iv3) {
                                        $composer9 = $composer7;
                                        if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                                        }
                                        ComposerKt.sourceInformationMarkerEnd($composer9);
                                        Composer $composer12 = $composer9;
                                        SwitchKt.Switch(keepScreenOnDuringInference, (Function1) value$iv2, null, null, false, null, null, $composer12, 0, 124);
                                        ComposerKt.sourceInformationMarkerEnd($composer12);
                                        ComposerKt.sourceInformationMarkerEnd($composer7);
                                        $composer7.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer7);
                                        ComposerKt.sourceInformationMarkerEnd($composer7);
                                        ComposerKt.sourceInformationMarkerEnd($composer7);
                                        TextKt.m3074TextNvy7gAk("", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodySmall(), $composer7, 6, 0, 131070);
                                        $composer7.endReplaceGroup();
                                        Unit unit18 = Unit.INSTANCE;
                                        $composer3 = $composer7;
                                    } else {
                                        $composer9 = $composer7;
                                    }
                                    value$iv2 = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda34
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122($scope, $settingsStore, ((Boolean) obj2).booleanValue());
                                        }
                                    };
                                    $composer7.updateRememberedValue(value$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer9);
                                    Composer $composer13 = $composer9;
                                    SwitchKt.Switch(keepScreenOnDuringInference, (Function1) value$iv2, null, null, false, null, null, $composer13, 0, 124);
                                    ComposerKt.sourceInformationMarkerEnd($composer13);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    $composer7.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    TextKt.m3074TextNvy7gAk("", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodySmall(), $composer7, 6, 0, 131070);
                                    $composer7.endReplaceGroup();
                                    Unit unit19 = Unit.INSTANCE;
                                    $composer3 = $composer7;
                                } else {
                                    $composer8 = $composer7;
                                }
                                value$iv = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda33
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$121$lambda$120$lambda$119($scope, $settingsStore, ((Boolean) obj2).booleanValue());
                                    }
                                };
                                $composer7.updateRememberedValue(value$iv);
                                ComposerKt.sourceInformationMarkerEnd($composer8);
                                Composer $composer14 = $composer8;
                                SwitchKt.Switch(diagnosticsEnabled, (Function1) value$iv, null, null, false, null, null, $composer14, 0, 124);
                                ComposerKt.sourceInformationMarkerEnd($composer14);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                $composer7.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                Modifier modifier$iv6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getSpaceBetween();
                                ComposerKt.sourceInformationMarkerStart($composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getTop();
                                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer7, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                int $changed$iv$iv6 = (54 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                                CompositionLocalMap localMap$iv$iv6 = $composer7.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer7, modifier$iv6);
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer7.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer7.startReusableNode();
                                if ($composer7.getInserting()) {
                                    function3 = constructor2;
                                    $composer7.createNode(function3);
                                } else {
                                    function3 = constructor2;
                                    $composer7.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4369constructorimpl($composer7);
                                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                                int i12 = ($changed$iv$iv$iv6 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                                int i13 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer7, 85959867, "C475@28833L42,475@28950L85,475@28877L159:AppRoot.kt#30705k");
                                TextKt.m3074TextNvy7gAk("إبقاء الشاشة مضاءة أثناء الاستدلال", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer7, 6, 0, 262142);
                                boolean keepScreenOnDuringInference2 = AppRoot$lambda$11($settings$delegate).getKeepScreenOnDuringInference();
                                ComposerKt.sourceInformationMarkerStart($composer7, 1249702514, "CC(remember):AppRoot.kt#9igjgp");
                                invalid$iv3 = $composer7.changedInstance($scope) | $composer7.changedInstance($settingsStore);
                                value$iv2 = $composer7.rememberedValue();
                                if (!invalid$iv3) {
                                    $composer9 = $composer7;
                                    if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                                    }
                                    ComposerKt.sourceInformationMarkerEnd($composer9);
                                    Composer $composer15 = $composer9;
                                    SwitchKt.Switch(keepScreenOnDuringInference2, (Function1) value$iv2, null, null, false, null, null, $composer15, 0, 124);
                                    ComposerKt.sourceInformationMarkerEnd($composer15);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    $composer7.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    TextKt.m3074TextNvy7gAk("", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodySmall(), $composer7, 6, 0, 131070);
                                    $composer7.endReplaceGroup();
                                    Unit unit110 = Unit.INSTANCE;
                                    $composer3 = $composer7;
                                } else {
                                    $composer9 = $composer7;
                                }
                                value$iv2 = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda34
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122($scope, $settingsStore, ((Boolean) obj2).booleanValue());
                                    }
                                };
                                $composer7.updateRememberedValue(value$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer9);
                                Composer $composer16 = $composer9;
                                SwitchKt.Switch(keepScreenOnDuringInference2, (Function1) value$iv2, null, null, false, null, null, $composer16, 0, 124);
                                ComposerKt.sourceInformationMarkerEnd($composer16);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                $composer7.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                TextKt.m3074TextNvy7gAk("", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodySmall(), $composer7, 6, 0, 131070);
                                $composer7.endReplaceGroup();
                                Unit unit111 = Unit.INSTANCE;
                                $composer3 = $composer7;
                            } else {
                                $composer6 = $composer5;
                            }
                            obj = null;
                            Object value$iv12 = new Function0() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda32
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$118$lambda$117($scope, $settingsStore, $diagnostics, $contextTokens$delegate, $settings$delegate);
                                }
                            };
                            $composer5.updateRememberedValue(value$iv12);
                            it$iv = value$iv12;
                            ComposerKt.sourceInformationMarkerEnd($composer6);
                            $composer7 = $composer6;
                            ButtonKt.Button((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$AppRootKt.INSTANCE.getLambda$1228431378$ui(), $composer7, 805306368, 510);
                            Modifier modifier$iv7 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj);
                            Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getSpaceBetween();
                            ComposerKt.sourceInformationMarkerStart($composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Alignment.Vertical verticalAlignment$iv5 = Alignment.INSTANCE.getTop();
                            int $changed$iv4 = ((54 >> 3) & 14) | ((54 >> 3) & 112);
                            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer7, $changed$iv4);
                            int $changed$iv$iv7 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                            CompositionLocalMap localMap$iv$iv7 = $composer7.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer7, modifier$iv7);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer7.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer7.startReusableNode();
                            if ($composer7.getInserting()) {
                                function2 = constructor;
                                $composer7.createNode(function2);
                            } else {
                                function2 = constructor;
                                $composer7.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4369constructorimpl($composer7);
                            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                            int i14 = ($changed$iv$iv$iv7 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                            int i15 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer7, 1983661967, "C474@28547L31,474@28644L76,474@28580L141:AppRoot.kt#30705k");
                            TextKt.m3074TextNvy7gAk("تفعيل السجلات التشخيصية", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer7, 6, 0, 262142);
                            boolean diagnosticsEnabled2 = AppRoot$lambda$11($settings$delegate).getDiagnosticsEnabled();
                            ComposerKt.sourceInformationMarkerStart($composer7, 479634098, "CC(remember):AppRoot.kt#9igjgp");
                            invalid$iv2 = $composer7.changedInstance($scope) | $composer7.changedInstance($settingsStore);
                            value$iv = $composer7.rememberedValue();
                            if (!invalid$iv2) {
                                $composer8 = $composer7;
                                if (value$iv == Composer.INSTANCE.getEmpty()) {
                                }
                                ComposerKt.sourceInformationMarkerEnd($composer8);
                                Composer $composer17 = $composer8;
                                SwitchKt.Switch(diagnosticsEnabled2, (Function1) value$iv, null, null, false, null, null, $composer17, 0, 124);
                                ComposerKt.sourceInformationMarkerEnd($composer17);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                $composer7.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                Modifier modifier$iv8 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getSpaceBetween();
                                ComposerKt.sourceInformationMarkerStart($composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Alignment.Vertical verticalAlignment$iv6 = Alignment.INSTANCE.getTop();
                                MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer7, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                int $changed$iv$iv8 = (54 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                                CompositionLocalMap localMap$iv$iv8 = $composer7.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer7, modifier$iv8);
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer7.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer7.startReusableNode();
                                if ($composer7.getInserting()) {
                                    function3 = constructor2;
                                    $composer7.createNode(function3);
                                } else {
                                    function3 = constructor2;
                                    $composer7.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.m4369constructorimpl($composer7);
                                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                                int i16 = ($changed$iv$iv$iv8 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                                int i17 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer7, 85959867, "C475@28833L42,475@28950L85,475@28877L159:AppRoot.kt#30705k");
                                TextKt.m3074TextNvy7gAk("إبقاء الشاشة مضاءة أثناء الاستدلال", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer7, 6, 0, 262142);
                                boolean keepScreenOnDuringInference3 = AppRoot$lambda$11($settings$delegate).getKeepScreenOnDuringInference();
                                ComposerKt.sourceInformationMarkerStart($composer7, 1249702514, "CC(remember):AppRoot.kt#9igjgp");
                                invalid$iv3 = $composer7.changedInstance($scope) | $composer7.changedInstance($settingsStore);
                                value$iv2 = $composer7.rememberedValue();
                                if (!invalid$iv3) {
                                    $composer9 = $composer7;
                                    if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                                    }
                                    ComposerKt.sourceInformationMarkerEnd($composer9);
                                    Composer $composer18 = $composer9;
                                    SwitchKt.Switch(keepScreenOnDuringInference3, (Function1) value$iv2, null, null, false, null, null, $composer18, 0, 124);
                                    ComposerKt.sourceInformationMarkerEnd($composer18);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    $composer7.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    TextKt.m3074TextNvy7gAk("", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodySmall(), $composer7, 6, 0, 131070);
                                    $composer7.endReplaceGroup();
                                    Unit unit112 = Unit.INSTANCE;
                                    $composer3 = $composer7;
                                } else {
                                    $composer9 = $composer7;
                                }
                                value$iv2 = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda34
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122($scope, $settingsStore, ((Boolean) obj2).booleanValue());
                                    }
                                };
                                $composer7.updateRememberedValue(value$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer9);
                                Composer $composer19 = $composer9;
                                SwitchKt.Switch(keepScreenOnDuringInference3, (Function1) value$iv2, null, null, false, null, null, $composer19, 0, 124);
                                ComposerKt.sourceInformationMarkerEnd($composer19);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                $composer7.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                TextKt.m3074TextNvy7gAk("", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodySmall(), $composer7, 6, 0, 131070);
                                $composer7.endReplaceGroup();
                                Unit unit113 = Unit.INSTANCE;
                                $composer3 = $composer7;
                            } else {
                                $composer8 = $composer7;
                            }
                            value$iv = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda33
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$121$lambda$120$lambda$119($scope, $settingsStore, ((Boolean) obj2).booleanValue());
                                }
                            };
                            $composer7.updateRememberedValue(value$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer8);
                            Composer $composer110 = $composer8;
                            SwitchKt.Switch(diagnosticsEnabled2, (Function1) value$iv, null, null, false, null, null, $composer110, 0, 124);
                            ComposerKt.sourceInformationMarkerEnd($composer110);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            $composer7.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            Modifier modifier$iv9 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.getSpaceBetween();
                            ComposerKt.sourceInformationMarkerStart($composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Alignment.Vertical verticalAlignment$iv7 = Alignment.INSTANCE.getTop();
                            MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer7, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            int $changed$iv$iv9 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                            CompositionLocalMap localMap$iv$iv9 = $composer7.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer7, modifier$iv9);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer7.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer7.startReusableNode();
                            if ($composer7.getInserting()) {
                                function3 = constructor2;
                                $composer7.createNode(function3);
                            } else {
                                function3 = constructor2;
                                $composer7.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.m4369constructorimpl($composer7);
                            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                            int i18 = ($changed$iv$iv$iv9 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                            int i19 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer7, 85959867, "C475@28833L42,475@28950L85,475@28877L159:AppRoot.kt#30705k");
                            TextKt.m3074TextNvy7gAk("إبقاء الشاشة مضاءة أثناء الاستدلال", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer7, 6, 0, 262142);
                            boolean keepScreenOnDuringInference4 = AppRoot$lambda$11($settings$delegate).getKeepScreenOnDuringInference();
                            ComposerKt.sourceInformationMarkerStart($composer7, 1249702514, "CC(remember):AppRoot.kt#9igjgp");
                            invalid$iv3 = $composer7.changedInstance($scope) | $composer7.changedInstance($settingsStore);
                            value$iv2 = $composer7.rememberedValue();
                            if (!invalid$iv3) {
                                $composer9 = $composer7;
                                if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                                }
                                ComposerKt.sourceInformationMarkerEnd($composer9);
                                Composer $composer111 = $composer9;
                                SwitchKt.Switch(keepScreenOnDuringInference4, (Function1) value$iv2, null, null, false, null, null, $composer111, 0, 124);
                                ComposerKt.sourceInformationMarkerEnd($composer111);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                $composer7.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                TextKt.m3074TextNvy7gAk("", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodySmall(), $composer7, 6, 0, 131070);
                                $composer7.endReplaceGroup();
                                Unit unit114 = Unit.INSTANCE;
                                $composer3 = $composer7;
                            } else {
                                $composer9 = $composer7;
                            }
                            value$iv2 = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda34
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122($scope, $settingsStore, ((Boolean) obj2).booleanValue());
                                }
                            };
                            $composer7.updateRememberedValue(value$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer9);
                            Composer $composer112 = $composer9;
                            SwitchKt.Switch(keepScreenOnDuringInference4, (Function1) value$iv2, null, null, false, null, null, $composer112, 0, 124);
                            ComposerKt.sourceInformationMarkerEnd($composer112);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            $composer7.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            TextKt.m3074TextNvy7gAk("", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodySmall(), $composer7, 6, 0, 131070);
                            $composer7.endReplaceGroup();
                            Unit unit115 = Unit.INSTANCE;
                            $composer3 = $composer7;
                        } else {
                            $composer4 = $composer$iv$iv;
                        }
                        value$iv11 = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$116$lambda$115($contextTokens$delegate, ((Float) obj2).floatValue());
                            }
                        };
                        $composer$iv$iv.updateRememberedValue(value$iv11);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer5 = $composer4;
                        SliderKt.Slider(fAppRoot$lambda$18, (Function1) value$iv11, null, false, RangesKt.rangeTo(512.0f, 2048.0f), 5, null, null, null, $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 460);
                        ComposerKt.sourceInformationMarkerStart($composer5, 1579853797, "CC(remember):AppRoot.kt#9igjgp");
                        invalid$iv = $composer5.changedInstance($scope) | $composer5.changedInstance($settingsStore) | $composer5.changed($contextTokens$delegate) | $composer5.changed($settings$delegate) | $composer5.changedInstance($diagnostics);
                        it$iv = $composer5.rememberedValue();
                        if (!invalid$iv) {
                            $composer6 = $composer5;
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                obj = null;
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer6);
                            $composer7 = $composer6;
                            ButtonKt.Button((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$AppRootKt.INSTANCE.getLambda$1228431378$ui(), $composer7, 805306368, 510);
                            Modifier modifier$iv10 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj);
                            Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.getSpaceBetween();
                            ComposerKt.sourceInformationMarkerStart($composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Alignment.Vertical verticalAlignment$iv8 = Alignment.INSTANCE.getTop();
                            int $changed$iv5 = ((54 >> 3) & 14) | ((54 >> 3) & 112);
                            MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer7, $changed$iv5);
                            int $changed$iv$iv10 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                            CompositionLocalMap localMap$iv$iv10 = $composer7.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer7, modifier$iv10);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer7.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer7.startReusableNode();
                            if ($composer7.getInserting()) {
                                function2 = constructor;
                                $composer7.createNode(function2);
                            } else {
                                function2 = constructor;
                                $composer7.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.m4369constructorimpl($composer7);
                            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                            int i110 = ($changed$iv$iv$iv10 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
                            int i111 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer7, 1983661967, "C474@28547L31,474@28644L76,474@28580L141:AppRoot.kt#30705k");
                            TextKt.m3074TextNvy7gAk("تفعيل السجلات التشخيصية", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer7, 6, 0, 262142);
                            boolean diagnosticsEnabled3 = AppRoot$lambda$11($settings$delegate).getDiagnosticsEnabled();
                            ComposerKt.sourceInformationMarkerStart($composer7, 479634098, "CC(remember):AppRoot.kt#9igjgp");
                            invalid$iv2 = $composer7.changedInstance($scope) | $composer7.changedInstance($settingsStore);
                            value$iv = $composer7.rememberedValue();
                            if (!invalid$iv2) {
                                $composer8 = $composer7;
                                if (value$iv == Composer.INSTANCE.getEmpty()) {
                                }
                                ComposerKt.sourceInformationMarkerEnd($composer8);
                                Composer $composer113 = $composer8;
                                SwitchKt.Switch(diagnosticsEnabled3, (Function1) value$iv, null, null, false, null, null, $composer113, 0, 124);
                                ComposerKt.sourceInformationMarkerEnd($composer113);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                $composer7.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                Modifier modifier$iv11 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Arrangement.Horizontal horizontalArrangement$iv9 = Arrangement.INSTANCE.getSpaceBetween();
                                ComposerKt.sourceInformationMarkerStart($composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Alignment.Vertical verticalAlignment$iv9 = Alignment.INSTANCE.getTop();
                                MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv9, verticalAlignment$iv9, $composer7, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                int $changed$iv$iv11 = (54 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                                CompositionLocalMap localMap$iv$iv11 = $composer7.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer7, modifier$iv11);
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer7.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer7.startReusableNode();
                                if ($composer7.getInserting()) {
                                    function3 = constructor2;
                                    $composer7.createNode(function3);
                                } else {
                                    function3 = constructor2;
                                    $composer7.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.m4369constructorimpl($composer7);
                                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                                int i112 = ($changed$iv$iv$iv11 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance9 = RowScopeInstance.INSTANCE;
                                int i113 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer7, 85959867, "C475@28833L42,475@28950L85,475@28877L159:AppRoot.kt#30705k");
                                TextKt.m3074TextNvy7gAk("إبقاء الشاشة مضاءة أثناء الاستدلال", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer7, 6, 0, 262142);
                                boolean keepScreenOnDuringInference5 = AppRoot$lambda$11($settings$delegate).getKeepScreenOnDuringInference();
                                ComposerKt.sourceInformationMarkerStart($composer7, 1249702514, "CC(remember):AppRoot.kt#9igjgp");
                                invalid$iv3 = $composer7.changedInstance($scope) | $composer7.changedInstance($settingsStore);
                                value$iv2 = $composer7.rememberedValue();
                                if (!invalid$iv3) {
                                    $composer9 = $composer7;
                                    if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                                    }
                                    ComposerKt.sourceInformationMarkerEnd($composer9);
                                    Composer $composer114 = $composer9;
                                    SwitchKt.Switch(keepScreenOnDuringInference5, (Function1) value$iv2, null, null, false, null, null, $composer114, 0, 124);
                                    ComposerKt.sourceInformationMarkerEnd($composer114);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    $composer7.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    TextKt.m3074TextNvy7gAk("", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodySmall(), $composer7, 6, 0, 131070);
                                    $composer7.endReplaceGroup();
                                    Unit unit116 = Unit.INSTANCE;
                                    $composer3 = $composer7;
                                } else {
                                    $composer9 = $composer7;
                                }
                                value$iv2 = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda34
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122($scope, $settingsStore, ((Boolean) obj2).booleanValue());
                                    }
                                };
                                $composer7.updateRememberedValue(value$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer9);
                                Composer $composer115 = $composer9;
                                SwitchKt.Switch(keepScreenOnDuringInference5, (Function1) value$iv2, null, null, false, null, null, $composer115, 0, 124);
                                ComposerKt.sourceInformationMarkerEnd($composer115);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                $composer7.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                TextKt.m3074TextNvy7gAk("", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodySmall(), $composer7, 6, 0, 131070);
                                $composer7.endReplaceGroup();
                                Unit unit117 = Unit.INSTANCE;
                                $composer3 = $composer7;
                            } else {
                                $composer8 = $composer7;
                            }
                            value$iv = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda33
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$121$lambda$120$lambda$119($scope, $settingsStore, ((Boolean) obj2).booleanValue());
                                }
                            };
                            $composer7.updateRememberedValue(value$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer8);
                            Composer $composer116 = $composer8;
                            SwitchKt.Switch(diagnosticsEnabled3, (Function1) value$iv, null, null, false, null, null, $composer116, 0, 124);
                            ComposerKt.sourceInformationMarkerEnd($composer116);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            $composer7.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            Modifier modifier$iv12 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.Horizontal horizontalArrangement$iv10 = Arrangement.INSTANCE.getSpaceBetween();
                            ComposerKt.sourceInformationMarkerStart($composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Alignment.Vertical verticalAlignment$iv10 = Alignment.INSTANCE.getTop();
                            MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, verticalAlignment$iv10, $composer7, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            int $changed$iv$iv12 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                            CompositionLocalMap localMap$iv$iv12 = $composer7.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer7, modifier$iv12);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer7.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer7.startReusableNode();
                            if ($composer7.getInserting()) {
                                function3 = constructor2;
                                $composer7.createNode(function3);
                            } else {
                                function3 = constructor2;
                                $composer7.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.m4369constructorimpl($composer7);
                            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                            int i114 = ($changed$iv$iv$iv12 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance10 = RowScopeInstance.INSTANCE;
                            int i115 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer7, 85959867, "C475@28833L42,475@28950L85,475@28877L159:AppRoot.kt#30705k");
                            TextKt.m3074TextNvy7gAk("إبقاء الشاشة مضاءة أثناء الاستدلال", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer7, 6, 0, 262142);
                            boolean keepScreenOnDuringInference6 = AppRoot$lambda$11($settings$delegate).getKeepScreenOnDuringInference();
                            ComposerKt.sourceInformationMarkerStart($composer7, 1249702514, "CC(remember):AppRoot.kt#9igjgp");
                            invalid$iv3 = $composer7.changedInstance($scope) | $composer7.changedInstance($settingsStore);
                            value$iv2 = $composer7.rememberedValue();
                            if (!invalid$iv3) {
                                $composer9 = $composer7;
                                if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                                }
                                ComposerKt.sourceInformationMarkerEnd($composer9);
                                Composer $composer117 = $composer9;
                                SwitchKt.Switch(keepScreenOnDuringInference6, (Function1) value$iv2, null, null, false, null, null, $composer117, 0, 124);
                                ComposerKt.sourceInformationMarkerEnd($composer117);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                $composer7.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                TextKt.m3074TextNvy7gAk("", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodySmall(), $composer7, 6, 0, 131070);
                                $composer7.endReplaceGroup();
                                Unit unit118 = Unit.INSTANCE;
                                $composer3 = $composer7;
                            } else {
                                $composer9 = $composer7;
                            }
                            value$iv2 = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda34
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122($scope, $settingsStore, ((Boolean) obj2).booleanValue());
                                }
                            };
                            $composer7.updateRememberedValue(value$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer9);
                            Composer $composer118 = $composer9;
                            SwitchKt.Switch(keepScreenOnDuringInference6, (Function1) value$iv2, null, null, false, null, null, $composer118, 0, 124);
                            ComposerKt.sourceInformationMarkerEnd($composer118);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            $composer7.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            TextKt.m3074TextNvy7gAk("", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodySmall(), $composer7, 6, 0, 131070);
                            $composer7.endReplaceGroup();
                            Unit unit119 = Unit.INSTANCE;
                            $composer3 = $composer7;
                        } else {
                            $composer6 = $composer5;
                        }
                        obj = null;
                        Object value$iv13 = new Function0() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda32
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$118$lambda$117($scope, $settingsStore, $diagnostics, $contextTokens$delegate, $settings$delegate);
                            }
                        };
                        $composer5.updateRememberedValue(value$iv13);
                        it$iv = value$iv13;
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        $composer7 = $composer6;
                        ButtonKt.Button((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$AppRootKt.INSTANCE.getLambda$1228431378$ui(), $composer7, 805306368, 510);
                        Modifier modifier$iv13 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj);
                        Arrangement.Horizontal horizontalArrangement$iv11 = Arrangement.INSTANCE.getSpaceBetween();
                        ComposerKt.sourceInformationMarkerStart($composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv11 = Alignment.INSTANCE.getTop();
                        int $changed$iv6 = ((54 >> 3) & 14) | ((54 >> 3) & 112);
                        MeasurePolicy measurePolicy$iv13 = RowKt.rowMeasurePolicy(horizontalArrangement$iv11, verticalAlignment$iv11, $composer7, $changed$iv6);
                        int $changed$iv$iv13 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                        CompositionLocalMap localMap$iv$iv13 = $composer7.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer7, modifier$iv13);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer7.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer7.startReusableNode();
                        if ($composer7.getInserting()) {
                            function2 = constructor;
                            $composer7.createNode(function2);
                        } else {
                            function2 = constructor;
                            $composer7.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv13 = Updater.m4369constructorimpl($composer7);
                        Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv13, Integer.valueOf(compositeKeyHash$iv$iv13), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv13, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                        int i116 = ($changed$iv$iv$iv13 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance11 = RowScopeInstance.INSTANCE;
                        int i117 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer7, 1983661967, "C474@28547L31,474@28644L76,474@28580L141:AppRoot.kt#30705k");
                        TextKt.m3074TextNvy7gAk("تفعيل السجلات التشخيصية", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer7, 6, 0, 262142);
                        boolean diagnosticsEnabled4 = AppRoot$lambda$11($settings$delegate).getDiagnosticsEnabled();
                        ComposerKt.sourceInformationMarkerStart($composer7, 479634098, "CC(remember):AppRoot.kt#9igjgp");
                        invalid$iv2 = $composer7.changedInstance($scope) | $composer7.changedInstance($settingsStore);
                        value$iv = $composer7.rememberedValue();
                        if (!invalid$iv2) {
                            $composer8 = $composer7;
                            if (value$iv == Composer.INSTANCE.getEmpty()) {
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer8);
                            Composer $composer119 = $composer8;
                            SwitchKt.Switch(diagnosticsEnabled4, (Function1) value$iv, null, null, false, null, null, $composer119, 0, 124);
                            ComposerKt.sourceInformationMarkerEnd($composer119);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            $composer7.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            Modifier modifier$iv14 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.Horizontal horizontalArrangement$iv12 = Arrangement.INSTANCE.getSpaceBetween();
                            ComposerKt.sourceInformationMarkerStart($composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Alignment.Vertical verticalAlignment$iv12 = Alignment.INSTANCE.getTop();
                            MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalArrangement$iv12, verticalAlignment$iv12, $composer7, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            int $changed$iv$iv14 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                            CompositionLocalMap localMap$iv$iv14 = $composer7.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer7, modifier$iv14);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer7.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer7.startReusableNode();
                            if ($composer7.getInserting()) {
                                function3 = constructor2;
                                $composer7.createNode(function3);
                            } else {
                                function3 = constructor2;
                                $composer7.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.m4369constructorimpl($composer7);
                            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv14, Integer.valueOf(compositeKeyHash$iv$iv14), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv14, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                            int i118 = ($changed$iv$iv$iv14 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance12 = RowScopeInstance.INSTANCE;
                            int i119 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer7, 85959867, "C475@28833L42,475@28950L85,475@28877L159:AppRoot.kt#30705k");
                            TextKt.m3074TextNvy7gAk("إبقاء الشاشة مضاءة أثناء الاستدلال", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer7, 6, 0, 262142);
                            boolean keepScreenOnDuringInference7 = AppRoot$lambda$11($settings$delegate).getKeepScreenOnDuringInference();
                            ComposerKt.sourceInformationMarkerStart($composer7, 1249702514, "CC(remember):AppRoot.kt#9igjgp");
                            invalid$iv3 = $composer7.changedInstance($scope) | $composer7.changedInstance($settingsStore);
                            value$iv2 = $composer7.rememberedValue();
                            if (!invalid$iv3) {
                                $composer9 = $composer7;
                                if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                                }
                                ComposerKt.sourceInformationMarkerEnd($composer9);
                                Composer $composer1110 = $composer9;
                                SwitchKt.Switch(keepScreenOnDuringInference7, (Function1) value$iv2, null, null, false, null, null, $composer1110, 0, 124);
                                ComposerKt.sourceInformationMarkerEnd($composer1110);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                $composer7.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                TextKt.m3074TextNvy7gAk("", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodySmall(), $composer7, 6, 0, 131070);
                                $composer7.endReplaceGroup();
                                Unit unit1110 = Unit.INSTANCE;
                                $composer3 = $composer7;
                            } else {
                                $composer9 = $composer7;
                            }
                            value$iv2 = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda34
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122($scope, $settingsStore, ((Boolean) obj2).booleanValue());
                                }
                            };
                            $composer7.updateRememberedValue(value$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer9);
                            Composer $composer1111 = $composer9;
                            SwitchKt.Switch(keepScreenOnDuringInference7, (Function1) value$iv2, null, null, false, null, null, $composer1111, 0, 124);
                            ComposerKt.sourceInformationMarkerEnd($composer1111);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            $composer7.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            TextKt.m3074TextNvy7gAk("", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodySmall(), $composer7, 6, 0, 131070);
                            $composer7.endReplaceGroup();
                            Unit unit1111 = Unit.INSTANCE;
                            $composer3 = $composer7;
                        } else {
                            $composer8 = $composer7;
                        }
                        value$iv = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda33
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$121$lambda$120$lambda$119($scope, $settingsStore, ((Boolean) obj2).booleanValue());
                            }
                        };
                        $composer7.updateRememberedValue(value$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        Composer $composer1112 = $composer8;
                        SwitchKt.Switch(diagnosticsEnabled4, (Function1) value$iv, null, null, false, null, null, $composer1112, 0, 124);
                        ComposerKt.sourceInformationMarkerEnd($composer1112);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        $composer7.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        Modifier modifier$iv15 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.Horizontal horizontalArrangement$iv13 = Arrangement.INSTANCE.getSpaceBetween();
                        ComposerKt.sourceInformationMarkerStart($composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv13 = Alignment.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(horizontalArrangement$iv13, verticalAlignment$iv13, $composer7, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv15 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                        CompositionLocalMap localMap$iv$iv15 = $composer7.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer7, modifier$iv15);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer7.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer7.startReusableNode();
                        if ($composer7.getInserting()) {
                            function3 = constructor2;
                            $composer7.createNode(function3);
                        } else {
                            function3 = constructor2;
                            $composer7.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.m4369constructorimpl($composer7);
                        Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv15, Integer.valueOf(compositeKeyHash$iv$iv15), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv15, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv16, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1110 = ($changed$iv$iv$iv15 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance13 = RowScopeInstance.INSTANCE;
                        int i1111 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer7, 85959867, "C475@28833L42,475@28950L85,475@28877L159:AppRoot.kt#30705k");
                        TextKt.m3074TextNvy7gAk("إبقاء الشاشة مضاءة أثناء الاستدلال", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer7, 6, 0, 262142);
                        boolean keepScreenOnDuringInference8 = AppRoot$lambda$11($settings$delegate).getKeepScreenOnDuringInference();
                        ComposerKt.sourceInformationMarkerStart($composer7, 1249702514, "CC(remember):AppRoot.kt#9igjgp");
                        invalid$iv3 = $composer7.changedInstance($scope) | $composer7.changedInstance($settingsStore);
                        value$iv2 = $composer7.rememberedValue();
                        if (!invalid$iv3) {
                            $composer9 = $composer7;
                            if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer9);
                            Composer $composer1113 = $composer9;
                            SwitchKt.Switch(keepScreenOnDuringInference8, (Function1) value$iv2, null, null, false, null, null, $composer1113, 0, 124);
                            ComposerKt.sourceInformationMarkerEnd($composer1113);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            $composer7.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            TextKt.m3074TextNvy7gAk("", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodySmall(), $composer7, 6, 0, 131070);
                            $composer7.endReplaceGroup();
                            Unit unit1112 = Unit.INSTANCE;
                            $composer3 = $composer7;
                        } else {
                            $composer9 = $composer7;
                        }
                        value$iv2 = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda34
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return AppRootKt.AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122($scope, $settingsStore, ((Boolean) obj2).booleanValue());
                            }
                        };
                        $composer7.updateRememberedValue(value$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer9);
                        Composer $composer1114 = $composer9;
                        SwitchKt.Switch(keepScreenOnDuringInference8, (Function1) value$iv2, null, null, false, null, null, $composer1114, 0, 124);
                        ComposerKt.sourceInformationMarkerEnd($composer1114);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        $composer7.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        TextKt.m3074TextNvy7gAk("", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodySmall(), $composer7, 6, 0, 131070);
                        $composer7.endReplaceGroup();
                        Unit unit1113 = Unit.INSTANCE;
                        $composer3 = $composer7;
                    } else {
                        $composer3 = $composer$iv$iv;
                        $composer$iv$iv = $composer$iv$iv;
                        $composer3.startReplaceGroup(1702825370);
                        $composer3.endReplaceGroup();
                        Unit unit120 = Unit.INSTANCE;
                    }
                    break;
                case 1843485230:
                    if (strAppRoot$lambda$31.equals("network")) {
                        $composer$iv$iv.startReplaceGroup(1726621311);
                        ComposerKt.sourceInformation($composer$iv$iv, "433@24042L10,433@24000L68,434@24097L87,435@24213L123,436@24365L118");
                        TextKt.m3074TextNvy7gAk("حالة الشبكة", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer$iv$iv, MaterialTheme.$stable).getHeadlineMedium(), $composer$iv$iv, 6, 0, 131070);
                        NetworkState networkStateAppRoot$lambda$10 = AppRoot$lambda$8($network$delegate);
                        InfoCard("الاتصال", networkStateAppRoot$lambda$10 != null && networkStateAppRoot$lambda$10.getConnected() ? "متصل" : "غير متصل / غير معروف", $composer$iv$iv, 6);
                        NetworkState networkStateAppRoot$lambda$11 = AppRoot$lambda$8($network$delegate);
                        String it4 = (networkStateAppRoot$lambda$11 == null || (transports2 = networkStateAppRoot$lambda$11.getTransports()) == null) ? null : CollectionsKt.joinToString$default(transports2, null, null, null, 0, null, null, 63, null);
                        String str5 = it4;
                        String str6 = !(str5 == null || StringsKt.isBlank(str5)) ? it4 : null;
                        if (str6 == null) {
                            str6 = "لا توجد شبكة نشطة معروفة";
                        }
                        InfoCard("نوع الشبكة", str6, $composer$iv$iv, 6);
                        InfoCard("العمل دون إنترنت", "المحادثات المحلية والملفات المخزنة تبقى متاحة. المعلومات الحديثة تحتاج مصدراً خارجياً.", $composer$iv$iv, 54);
                        $composer$iv$iv.endReplaceGroup();
                        Unit unit20 = Unit.INSTANCE;
                        $composer3 = $composer$iv$iv;
                        $composer$iv$iv = $composer$iv$iv;
                    } else {
                        $composer3 = $composer$iv$iv;
                        $composer$iv$iv = $composer$iv$iv;
                        $composer3.startReplaceGroup(1702825370);
                        $composer3.endReplaceGroup();
                        Unit unit121 = Unit.INSTANCE;
                    }
                    break;
                default:
                    $composer3 = $composer$iv$iv;
                    $composer$iv$iv = $composer$iv$iv;
                    $composer3.startReplaceGroup(1702825370);
                    $composer3.endReplaceGroup();
                    Unit unit122 = Unit.INSTANCE;
                    break;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
            $composer$iv$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer10);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128$lambda$127$lambda$126$lambda$93$lambda$92$lambda$90$lambda$89(AppPage $page, MutableState $selectedPage$delegate) {
        $selectedPage$delegate.setValue($page.getKey());
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128$lambda$127$lambda$126$lambda$93$lambda$92$lambda$91(AppPage $page, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C375@19801L16:AppRoot.kt#30705k");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1555351901, $changed, -1, "com.aiquantx.ui.AppRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppRoot.kt:375)");
            }
            TextKt.m3074TextNvy7gAk($page.getTitle(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$95$lambda$94(MutableState $activeConversationId$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $activeConversationId$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$97$lambda$96(ManagedActivityResultLauncher $importMlcReviewerLauncher) {
        $importMlcReviewerLauncher.launch(new String[]{"application/zip", "application/x-zip-compressed", "application/octet-stream", "*/*"});
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$99$lambda$98(MutableState $activeConversationId$delegate) {
        $activeConversationId$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$101$lambda$100(ManagedActivityResultLauncher $importQwenLauncher, MutableState $importModelId$delegate, MutableState $importPickerOpen$delegate, ModelId modelId) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        $importModelId$delegate.setValue(modelId);
        AppRoot$lambda$52($importPickerOpen$delegate, true);
        $importQwenLauncher.launch(new String[]{"application/octet-stream", "application/x-gguf", "*/*"});
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$108$lambda$107(ManagedActivityResultLauncher $createBackupLauncher) {
        $createBackupLauncher.launch("AI-QUANT-X-backup-" + System.currentTimeMillis() + ".zip");
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$109(MutableState $backupBusy$delegate, RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C453@26048L70:AppRoot.kt#30705k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1656815276, $changed, -1, "com.aiquantx.ui.AppRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppRoot.kt:453)");
            }
            TextKt.m3074TextNvy7gAk(AppRoot$lambda$76($backupBusy$delegate) ? "جارٍ تنفيذ العملية…" : "إنشاء نسخة احتياطية", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$111$lambda$110(ManagedActivityResultLauncher $restoreBackupLauncher) {
        $restoreBackupLauncher.launch(new String[]{"application/zip", "application/octet-stream"});
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$114$lambda$113(LocalDiagnosticsLog $diagnostics, State $settings$delegate) {
        $diagnostics.clear();
        if (AppRoot$lambda$11($settings$delegate).getDiagnosticsEnabled()) {
            $diagnostics.record(LocalDiagnosticsLog.Level.INFO, "diagnostics", "log_cleared");
        }
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$116$lambda$115(MutableIntState $contextTokens$delegate, float it) {
        $contextTokens$delegate.setIntValue((int) it);
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$118$lambda$117(CoroutineScope $scope, SettingsStore $settingsStore, LocalDiagnosticsLog $diagnostics, MutableIntState $contextTokens$delegate, State $settings$delegate) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new AppRootKt$AppRoot$10$2$1$2$15$1$1($settingsStore, $diagnostics, $contextTokens$delegate, $settings$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$121$lambda$120$lambda$119(CoroutineScope $scope, SettingsStore $settingsStore, boolean enabled) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new AppRootKt$AppRoot$10$2$1$2$16$1$1$1($settingsStore, enabled, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122(CoroutineScope $scope, SettingsStore $settingsStore, boolean enabled) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new AppRootKt$AppRoot$10$2$1$2$17$1$1$1($settingsStore, enabled, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static final void AssistantScreen(final List<ConversationEntity> list, final ConversationRepository repository, final String activeConversationId, final Function1<? super String, Unit> function1, final Set<? extends ModelId> set, final DualModelOrchestrator dualOrchestrator, final DualModelOrchestrator.ReviewSnapshot reviewerSnapshot, final String mlcImportMessage, final Function0<Unit> function0, final Function0<Unit> function2, final Function1<? super ModelId, Unit> function3, final ModelSessionController modelController, final String modelStateMessage, final boolean modelRunning, final ModelId loadedModelId, final ModelState modelState, Composer $composer, final int $changed, final int $changed1) {
        int $dirty;
        Composer $composer2;
        final DualModelOrchestrator dualModelOrchestrator;
        final MutableState prompt$delegate;
        Object value$iv;
        final MutableState sending$delegate;
        final MutableState progressMessage$delegate;
        final MutableState streamedAnswer$delegate;
        Object obj;
        final Function1<? super String, Unit> function4 = function1;
        Composer $composer3 = $composer.startRestartGroup(-1791118775);
        ComposerKt.sourceInformation($composer3, "C(AssistantScreen)N(conversations,repository,activeConversationId,onConversationSelected,installedModelIds,dualOrchestrator,reviewerSnapshot,mlcImportMessage,onManageMlcReviewer,onNewConversation,onManageModels,modelController,modelStateMessage,modelRunning,loadedModelId,modelState)504@29907L24,505@29950L31,506@30001L34,507@30064L34,508@30132L34,509@30194L42,510@30265L42,511@30334L31,512@30388L139,515@30560L37,517@30647L10,517@30603L70,518@30724L10,518@30678L69,519@30752L180,524@30967L1842,524@30937L1872,559@32935L10,559@32874L84,560@32988L39,560@32963L146,563@33114L141,566@33305L10,566@33349L11,566@33260L118,567@33413L293,567@33383L323,573@33759L10,573@33711L71,580@34149L68,604@35282L15,603@35223L186,608@35440L5216,694@40742L95,607@35414L5423:AppRoot.kt#30705k");
        int $dirty1 = $changed1;
        int $dirty2 = ($changed & 6) == 0 ? $changed | ($composer3.changedInstance(list) ? 4 : 2) : $changed;
        if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changedInstance(repository) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(activeConversationId) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changedInstance(function4) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty2 |= $composer3.changedInstance(set) ? 16384 : 8192;
        }
        if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty2 |= $composer3.changedInstance(dualOrchestrator) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty2 |= $composer3.changedInstance(reviewerSnapshot) ? 1048576 : 524288;
        }
        if (($changed & 12582912) == 0) {
            $dirty2 |= $composer3.changed(mlcImportMessage) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty2 |= $composer3.changedInstance(function0) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if (($changed & 805306368) == 0) {
            $dirty2 |= $composer3.changedInstance(function2) ? 536870912 : 268435456;
        }
        int $dirty3 = $dirty2;
        if (($changed1 & 6) == 0) {
            $dirty1 |= $composer3.changedInstance(function3) ? 4 : 2;
        }
        if (($changed1 & 384) == 0) {
            $dirty1 |= $composer3.changed(modelStateMessage) ? 256 : 128;
        }
        if (($changed1 & 3072) == 0) {
            $dirty1 |= $composer3.changed(modelRunning) ? 2048 : 1024;
        }
        if (($changed1 & 24576) == 0) {
            $dirty1 |= $composer3.changed(loadedModelId == null ? -1 : loadedModelId.ordinal()) ? 16384 : 8192;
        }
        if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty1 |= $composer3.changed(modelState.ordinal()) ? 131072 : 65536;
        }
        int $dirty4 = $dirty1;
        if ($composer3.shouldExecute((($dirty3 & 306783379) == 306783378 && (74883 & $dirty4) == 74882) ? false : true, $dirty3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1791118775, $dirty3, $dirty4, "com.aiquantx.ui.AssistantScreen (AppRoot.kt:503)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv = $composer3.rememberedValue();
            if (value$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
            }
            final CoroutineScope scope = (CoroutineScope) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1016766344, "CC(remember):AppRoot.kt#9igjgp");
            Object value$iv2 = $composer3.rememberedValue();
            if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
            }
            MutableState mutableState = (MutableState) value$iv2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1016767979, "CC(remember):AppRoot.kt#9igjgp");
            Object value$iv3 = $composer3.rememberedValue();
            if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
            }
            final MutableState sending$delegate2 = (MutableState) value$iv3;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1016769995, "CC(remember):AppRoot.kt#9igjgp");
            Object value$iv4 = $composer3.rememberedValue();
            if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
            }
            final MutableState generationActive$delegate = (MutableState) value$iv4;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1016772171, "CC(remember):AppRoot.kt#9igjgp");
            Object value$iv5 = $composer3.rememberedValue();
            if (value$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
            }
            final MutableState cancellationRequested$delegate = (MutableState) value$iv5;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1016774163, "CC(remember):AppRoot.kt#9igjgp");
            Object value$iv6 = $composer3.rememberedValue();
            if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
            }
            final MutableState progressMessage$delegate2 = (MutableState) value$iv6;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1016776435, "CC(remember):AppRoot.kt#9igjgp");
            Object value$iv7 = $composer3.rememberedValue();
            if (value$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv7);
            }
            final MutableState inferenceMessage$delegate = (MutableState) value$iv7;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1016778632, "CC(remember):AppRoot.kt#9igjgp");
            Object value$iv8 = $composer3.rememberedValue();
            if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv8);
            }
            final MutableState streamedAnswer$delegate2 = (MutableState) value$iv8;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1016780468, "CC(remember):AppRoot.kt#9igjgp");
            boolean invalid$iv = ($dirty3 & 896) == 256;
            boolean invalid$iv2 = invalid$iv;
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.INSTANCE.getEmpty()) {
                if (activeConversationId == null || (it$iv = repository.observeMessages(activeConversationId)) == null) {
                    it$iv = FlowKt.flowOf(CollectionsKt.emptyList());
                }
                $composer3.updateRememberedValue(it$iv);
            }
            Flow messageFlow = (Flow) it$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final State messages$delegate = SnapshotStateKt.collectAsState(messageFlow, CollectionsKt.emptyList(), null, $composer3, 48, 2);
            TextKt.m3074TextNvy7gAk("المساعد الذكي", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getHeadlineMedium(), $composer3, 6, 0, 131070);
            TextKt.m3074TextNvy7gAk("النماذج وحالتها", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleMedium(), $composer3, 6, 0, 131070);
            ModelPairStatus(modelState, reviewerSnapshot, set.contains(ModelId.QWEN_3_0_6B_REVIEWER), $composer3, (($dirty4 >> 15) & 14) | (($dirty3 >> 15) & 112));
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(154844823, true, new Function3() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return AppRootKt.AssistantScreen$lambda$155(modelState, loadedModelId, modelStateMessage, modelRunning, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer3, 54), $composer3, 196614, 30);
            String it = AssistantScreen$lambda$146(inferenceMessage$delegate);
            if (it == null) {
                $composer3.startReplaceGroup(1457844723);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(1457844724);
                ComposerKt.sourceInformation($composer3, "*558@32838L29");
                InfoCard("نتيجة العملية", it, $composer3, 6);
                Unit unit = Unit.INSTANCE;
                $composer3.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            TextKt.m3074TextNvy7gAk("استيراد النموذج الأساسي (GGUF)", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium(), $composer3, 6, 0, 131070);
            ComposerKt.sourceInformationMarkerStart($composer3, 1016863568, "CC(remember):AppRoot.kt#9igjgp");
            boolean invalid$iv3 = ($dirty4 & 14) == 4;
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = new Function0() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AppRootKt.AssistantScreen$lambda$158$lambda$157(function3);
                    }
                };
                $composer3.updateRememberedValue(value$iv9);
                it$iv2 = value$iv9;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ButtonKt.OutlinedButton((Function0) it$iv2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, null, null, null, null, ComposableSingletons$AppRootKt.INSTANCE.getLambda$962263703$ui(), $composer3, 805306416, 508);
            ButtonKt.OutlinedButton(function0, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, null, null, null, null, ComposableSingletons$AppRootKt.INSTANCE.m8374getLambda$1386143616$ui(), $composer3, (($dirty3 >> 24) & 14) | 805306416, 508);
            TextKt.m3074TextNvy7gAk(mlcImportMessage, null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty3 >> 21) & 14, 0, 131066);
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(73393280, true, new Function3() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return AppRootKt.AssistantScreen$lambda$161(reviewerSnapshot, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer3, 54), $composer3, 196614, 30);
            TextKt.m3074TextNvy7gAk("المحادثات السابقة", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleMedium(), $composer3, 6, 0, 131070);
            if (list.isEmpty()) {
                $composer3.startReplaceGroup(1016890060);
                ComposerKt.sourceInformation($composer3, "574@33816L35");
                TextKt.m3074TextNvy7gAk("لا توجد محادثات محفوظة بعد.", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 6, 0, 262142);
            } else {
                $composer3.startReplaceGroup(1425273241);
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1016892275);
            ComposerKt.sourceInformation($composer3, "*576@33933L43,576@34014L124,576@33912L226");
            Iterable $this$forEach$iv = CollectionsKt.take(list, 8);
            int $i$f$forEach = 0;
            for (Object element$iv : $this$forEach$iv) {
                final ConversationEntity conversation = (ConversationEntity) element$iv;
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                ComposerKt.sourceInformationMarkerStart($composer3, 1068495599, "CC(remember):AppRoot.kt#9igjgp");
                int $i$f$forEach2 = $i$f$forEach;
                boolean invalid$iv4 = (($dirty3 & 7168) == 2048) | $composer3.changedInstance(conversation);
                Object value$iv10 = $composer3.rememberedValue();
                if (invalid$iv4 || value$iv10 == Composer.INSTANCE.getEmpty()) {
                    value$iv10 = new Function0() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AppRootKt.AssistantScreen$lambda$165$lambda$163$lambda$162(function4, conversation);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv10);
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ButtonKt.TextButton((Function0) value$iv10, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-2143801503, true, new Function3() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return AppRootKt.AssistantScreen$lambda$165$lambda$164(conversation, activeConversationId, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, $composer3, 54), $composer3, 805306416, 508);
                function4 = function1;
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach2;
            }
            $composer3.endReplaceGroup();
            ButtonKt.OutlinedButton(function2, null, false, null, null, null, null, null, null, ComposableSingletons$AppRootKt.INSTANCE.m8373getLambda$1136042337$ui(), $composer3, (($dirty3 >> 27) & 14) | 805306368, 510);
            if (activeConversationId != null) {
                $composer3.startReplaceGroup(1459270755);
                ComposerKt.sourceInformation($composer3, "582@34313L10,582@34266L70,*584@34417L293,584@34387L323");
                TextKt.m3074TextNvy7gAk("الرسائل المحفوظة", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleMedium(), $composer3, 6, 0, 131070);
                Iterable $this$forEach$iv3 = AssistantScreen$lambda$152(messages$delegate);
                int $i$f$forEach3 = 0;
                for (Iterator it2 = $this$forEach$iv3.iterator(); it2.hasNext(); it2 = it2) {
                    Object element$iv2 = it2.next();
                    final MessageEntity message = (MessageEntity) element$iv2;
                    CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(162119218, true, new Function3() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return AppRootKt.AssistantScreen$lambda$168$lambda$167(message, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, $composer3, 54), $composer3, 196614, 30);
                    $this$forEach$iv3 = $this$forEach$iv3;
                    $i$f$forEach3 = $i$f$forEach3;
                }
            } else {
                $composer3.startReplaceGroup(1425273241);
            }
            $composer3.endReplaceGroup();
            if (!AssistantScreen$lambda$137(generationActive$delegate) || StringsKt.isBlank(AssistantScreen$lambda$149(streamedAnswer$delegate2))) {
                $composer3.startReplaceGroup(1425273241);
            } else {
                $composer3.startReplaceGroup(1459793415);
                ComposerKt.sourceInformation($composer3, "593@34824L388,593@34794L418");
                CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-283222364, true, new Function3() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return AppRootKt.AssistantScreen$lambda$170(loadedModelId, streamedAnswer$delegate2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, $composer3, 54), $composer3, 196614, 30);
            }
            $composer3.endReplaceGroup();
            String strAssistantScreen$lambda$131 = AssistantScreen$lambda$131(mutableState);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1016936952, "CC(remember):AppRoot.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                prompt$delegate = mutableState;
                Object value$iv11 = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AppRootKt.AssistantScreen$lambda$172$lambda$171(prompt$delegate, (String) obj2);
                    }
                };
                $composer3.updateRememberedValue(value$iv11);
                it$iv3 = value$iv11;
            } else {
                prompt$delegate = mutableState;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OutlinedTextFieldKt.OutlinedTextField(strAssistantScreen$lambda$131, (Function1<? super String, Unit>) it$iv3, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$AppRootKt.INSTANCE.getLambda$369646319$ui(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 2, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer3, 1573296, 805306368, 0, 7864248);
            boolean z = (StringsKt.isBlank(AssistantScreen$lambda$131(prompt$delegate)) || AssistantScreen$lambda$134(sending$delegate2)) ? false : true;
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1016947209, "CC(remember):AppRoot.kt#9igjgp");
            boolean invalid$iv5 = $composer3.changedInstance(scope) | (($dirty3 & 896) == 256) | $composer3.changedInstance(repository) | (($dirty3 & 7168) == 2048) | $composer3.changed(messages$delegate) | $composer3.changedInstance(dualOrchestrator);
            $dirty = $dirty3;
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv5 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AppRootKt.AssistantScreen$lambda$174$lambda$173(scope, prompt$delegate, sending$delegate2, activeConversationId, repository, function1, dualOrchestrator, progressMessage$delegate2, inferenceMessage$delegate, cancellationRequested$delegate, messages$delegate, streamedAnswer$delegate2, generationActive$delegate);
                    }
                };
                sending$delegate = sending$delegate2;
                progressMessage$delegate = progressMessage$delegate2;
                streamedAnswer$delegate = cancellationRequested$delegate;
                dualModelOrchestrator = dualOrchestrator;
                $composer3.updateRememberedValue(value$iv);
            } else {
                dualModelOrchestrator = dualOrchestrator;
                sending$delegate = sending$delegate2;
                streamedAnswer$delegate = cancellationRequested$delegate;
                progressMessage$delegate = progressMessage$delegate2;
                value$iv = it$iv4;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ButtonKt.Button((Function0) value$iv, modifierFillMaxWidth$default2, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-74564519, true, new Function3() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return AppRootKt.AssistantScreen$lambda$175(sending$delegate, progressMessage$delegate, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer3, 54), $composer3, 805306416, 504);
            if (AssistantScreen$lambda$134(sending$delegate) && AssistantScreen$lambda$137(generationActive$delegate)) {
                $composer3.startReplaceGroup(1465834664);
                ComposerKt.sourceInformation($composer3, "697@40923L167,704@41195L75,696@40885L385");
                boolean z2 = !AssistantScreen$lambda$140(streamedAnswer$delegate);
                obj = null;
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1017117616, "CC(remember):AppRoot.kt#9igjgp");
                boolean invalid$iv6 = $composer3.changedInstance(dualModelOrchestrator);
                Object it$iv5 = $composer3.rememberedValue();
                if (invalid$iv6 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv12 = new Function0() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AppRootKt.AssistantScreen$lambda$177$lambda$176(dualModelOrchestrator, streamedAnswer$delegate, progressMessage$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv12);
                    it$iv5 = value$iv12;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ButtonKt.OutlinedButton((Function0) it$iv5, modifierFillMaxWidth$default3, z2, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1280517949, true, new Function3() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return AppRootKt.AssistantScreen$lambda$178(streamedAnswer$delegate, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, $composer3, 54), $composer3, 805306416, 504);
            } else {
                obj = null;
                $composer3.startReplaceGroup(1425273241);
            }
            $composer3.endReplaceGroup();
            if (AssistantScreen$lambda$134(sending$delegate)) {
                $composer3.startReplaceGroup(1017129369);
                ComposerKt.sourceInformation($composer3, "706@41294L48");
                ProgressIndicatorKt.m2742LinearProgressIndicatorrIrjwxo(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), 0L, 0L, 0, 0.0f, $composer3, 6, 30);
                $composer2 = $composer3;
            } else {
                $composer2 = $composer3;
                $composer2.startReplaceGroup(1425273241);
            }
            $composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $dirty = $dirty3;
            $composer2 = $composer3;
            dualModelOrchestrator = dualOrchestrator;
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final DualModelOrchestrator dualModelOrchestrator2 = dualModelOrchestrator;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return AppRootKt.AssistantScreen$lambda$179(list, repository, activeConversationId, function1, set, dualModelOrchestrator2, reviewerSnapshot, mlcImportMessage, function0, function2, function3, modelController, modelStateMessage, modelRunning, loadedModelId, modelState, $changed, $changed1, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final String AssistantScreen$lambda$131(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean AssistantScreen$lambda$134(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AssistantScreen$lambda$135(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean AssistantScreen$lambda$137(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AssistantScreen$lambda$138(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean AssistantScreen$lambda$140(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AssistantScreen$lambda$141(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String AssistantScreen$lambda$143(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String AssistantScreen$lambda$146(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String AssistantScreen$lambda$149(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<MessageEntity> AssistantScreen$lambda$152(State<? extends List<MessageEntity>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    static final Unit AssistantScreen$lambda$155(ModelState $modelState, ModelId $loadedModelId, String $modelStateMessage, boolean $modelRunning, ColumnScope Card, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        String str;
        long secondary;
        Function0<ComposeUiNode> function1;
        String str2;
        String displayName;
        String displayName2;
        String str3;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C525@30977L1826:AppRoot.kt#30705k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(154844823, $changed, -1, "com.aiquantx.ui.AssistantScreen.<anonymous> (AppRoot.kt:525)");
            }
            Modifier modifier$iv = PaddingKt.m824padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7907constructorimpl(12));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4369constructorimpl($composer);
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((54 >> 6) & 112) | 6;
            RowScope $this$AssistantScreen_u24lambda_u24155_u24lambda_u24154 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -711501559, "C537@31608L10,529@31122L522,539@31657L1136:AppRoot.kt#30705k");
            switch (WhenMappings.$EnumSwitchMapping$1[$modelState.ordinal()]) {
                case 1:
                    str = "◌";
                    break;
                case 2:
                    str = "●";
                    break;
                default:
                    str = "○";
                    break;
            }
            if (SetsKt.setOf((Object[]) new ModelState[]{ModelState.RUNNING, ModelState.GENERATING}).contains($modelState)) {
                $composer.startReplaceGroup(1362532730);
                ComposerKt.sourceInformation($composer, "536@31508L11");
                secondary = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
            } else {
                $composer.startReplaceGroup(1362533980);
                ComposerKt.sourceInformation($composer, "536@31547L11");
                secondary = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSecondary();
            }
            $composer.endReplaceGroup();
            TextKt.m3074TextNvy7gAk(str, null, secondary, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 131066);
            Modifier modifier$iv2 = RowScope.weight$default($this$AssistantScreen_u24lambda_u24155_u24lambda_u24154, Modifier.INSTANCE, 1.0f, false, 2, null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(2));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv2 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4369constructorimpl($composer);
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1707324516, "C549@32513L10,540@31753L799,553@32741L10,551@32569L210:AppRoot.kt#30705k");
            switch (WhenMappings.$EnumSwitchMapping$1[$modelState.ordinal()]) {
                case 1:
                    ModelDescriptor modelDescriptorById = ModelCatalog.INSTANCE.byId($loadedModelId == null ? ModelId.QWEN_3_5_2B : $loadedModelId);
                    str2 = ((modelDescriptorById == null || (displayName = modelDescriptorById.getDisplayName()) == null) ? "النموذج" : displayName) + " يولّد الإجابة الآن";
                    break;
                case 2:
                    ModelDescriptor modelDescriptorById2 = ModelCatalog.INSTANCE.byId($loadedModelId == null ? ModelId.QWEN_3_5_2B : $loadedModelId);
                    str2 = ((modelDescriptorById2 == null || (displayName2 = modelDescriptorById2.getDisplayName()) == null) ? "النموذج" : displayName2) + " جاهز محلياً";
                    break;
                case 3:
                    str2 = "جارٍ تحميل النموذج";
                    break;
                case 4:
                    str2 = "جارٍ إيقاف النموذج";
                    break;
                case 5:
                    str2 = "يوجد خطأ في النموذج";
                    break;
                default:
                    str2 = "حالة النموذج المحلي";
                    break;
            }
            TextKt.m3074TextNvy7gAk(str2, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 0, 0, 131070);
            if ($modelStateMessage == null) {
                str3 = $modelRunning ? "Qwen جاهز للمحادثة" : "جارٍ تجهيز المساعد المحلي تلقائياً…";
            } else {
                str3 = $modelStateMessage;
            }
            TextKt.m3074TextNvy7gAk(str3, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 131070);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit AssistantScreen$lambda$158$lambda$157(Function1 $onManageModels) {
        $onManageModels.invoke(ModelId.QWEN_3_5_2B);
        return Unit.INSTANCE;
    }

    static final Unit AssistantScreen$lambda$161(DualModelOrchestrator.ReviewSnapshot $reviewerSnapshot, ColumnScope Card, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C568@33423L277:AppRoot.kt#30705k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(73393280, $changed, -1, "com.aiquantx.ui.AssistantScreen.<anonymous> (AppRoot.kt:568)");
            }
            Modifier modifier$iv = PaddingKt.m824padding3ABfNKs(Modifier.INSTANCE, Dp.m7907constructorimpl(12));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4369constructorimpl($composer);
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 596953454, "C569@33572L10,569@33519L74:AppRoot.kt#30705k");
            TextKt.m3074TextNvy7gAk($reviewerSnapshot.getMessage(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 131070);
            String it = $reviewerSnapshot.getText();
            if (it == null) {
                $composer.startReplaceGroup(597059162);
                $composer.endReplaceGroup();
                $composer2 = $composer;
            } else {
                $composer.startReplaceGroup(597059163);
                ComposerKt.sourceInformation($composer, "*570@33666L10,570@33635L53");
                $composer2 = $composer;
                TextKt.m3074TextNvy7gAk(it, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 131070);
                $composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit AssistantScreen$lambda$165$lambda$163$lambda$162(Function1 $onConversationSelected, ConversationEntity $conversation) {
        $onConversationSelected.invoke($conversation.getId());
        return Unit.INSTANCE;
    }

    static final Unit AssistantScreen$lambda$165$lambda$164(ConversationEntity $conversation, String $activeConversationId, RowScope TextButton, Composer $composer, int $changed) {
        String title;
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C577@34028L100:AppRoot.kt#30705k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2143801503, $changed, -1, "com.aiquantx.ui.AssistantScreen.<anonymous>.<anonymous> (AppRoot.kt:577)");
            }
            if (Intrinsics.areEqual($conversation.getId(), $activeConversationId)) {
                title = "● " + $conversation.getTitle();
            } else {
                title = $conversation.getTitle();
            }
            TextKt.m3074TextNvy7gAk(title, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit AssistantScreen$lambda$168$lambda$167(MessageEntity $message, ColumnScope Card, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        String str;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C585@34435L261:AppRoot.kt#30705k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(162119218, $changed, -1, "com.aiquantx.ui.AssistantScreen.<anonymous>.<anonymous> (AppRoot.kt:585)");
            }
            Modifier modifier$iv = PaddingKt.m824padding3ABfNKs(Modifier.INSTANCE, Dp.m7907constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4369constructorimpl($composer);
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -938562646, "C586@34613L10,586@34489L147,587@34657L21:AppRoot.kt#30705k");
            if (Intrinsics.areEqual($message.getRole(), "user")) {
                str = "أنت";
            } else {
                str = Intrinsics.areEqual($message.getRole(), "assistant") ? "المساعد" : "النظام";
            }
            TextKt.m3074TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 131070);
            TextKt.m3074TextNvy7gAk($message.getContent(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 262142);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit AssistantScreen$lambda$170(ModelId $loadedModelId, MutableState $streamedAnswer$delegate, ColumnScope Card, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        String displayName;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C594@34838L364:AppRoot.kt#30705k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-283222364, $changed, -1, "com.aiquantx.ui.AssistantScreen.<anonymous> (AppRoot.kt:594)");
            }
            Modifier modifier$iv = PaddingKt.m824padding3ABfNKs(Modifier.INSTANCE, Dp.m7907constructorimpl(12));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4369constructorimpl($composer);
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1498822053, "C597@35111L10,595@34938L213,599@35168L20:AppRoot.kt#30705k");
            ModelDescriptor modelDescriptorById = ModelCatalog.INSTANCE.byId($loadedModelId == null ? ModelId.QWEN_3_5_2B : $loadedModelId);
            if (modelDescriptorById == null || (displayName = modelDescriptorById.getDisplayName()) == null) {
                displayName = "النموذج";
            }
            TextKt.m3074TextNvy7gAk(displayName + " · إجابة مباشرة", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 131070);
            TextKt.m3074TextNvy7gAk(AssistantScreen$lambda$149($streamedAnswer$delegate), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 262142);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit AssistantScreen$lambda$172$lambda$171(MutableState $prompt$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $prompt$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit AssistantScreen$lambda$174$lambda$173(CoroutineScope $scope, MutableState $prompt$delegate, MutableState $sending$delegate, String $activeConversationId, ConversationRepository $repository, Function1 $onConversationSelected, DualModelOrchestrator $dualOrchestrator, MutableState $progressMessage$delegate, MutableState $inferenceMessage$delegate, MutableState $cancellationRequested$delegate, State $messages$delegate, MutableState $streamedAnswer$delegate, MutableState $generationActive$delegate) {
        String text = StringsKt.trim((CharSequence) AssistantScreen$lambda$131($prompt$delegate)).toString();
        if ((text.length() > 0) && !AssistantScreen$lambda$134($sending$delegate)) {
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new AppRootKt$AssistantScreen$9$1$1($activeConversationId, $repository, text, $onConversationSelected, $dualOrchestrator, $sending$delegate, $progressMessage$delegate, $inferenceMessage$delegate, $prompt$delegate, $cancellationRequested$delegate, $messages$delegate, $streamedAnswer$delegate, $generationActive$delegate, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit AssistantScreen$lambda$175(MutableState $sending$delegate, MutableState $progressMessage$delegate, RowScope Button, Composer $composer, int $changed) {
        String strAssistantScreen$lambda$143;
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C694@40744L91:AppRoot.kt#30705k");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-74564519, $changed, -1, "com.aiquantx.ui.AssistantScreen.<anonymous> (AppRoot.kt:694)");
            }
            if (AssistantScreen$lambda$134($sending$delegate)) {
                strAssistantScreen$lambda$143 = AssistantScreen$lambda$143($progressMessage$delegate);
                if (strAssistantScreen$lambda$143 == null) {
                    strAssistantScreen$lambda$143 = "جارٍ تنفيذ الطلب…";
                }
            } else {
                strAssistantScreen$lambda$143 = "إرسال إلى النموذج المحلي";
            }
            TextKt.m3074TextNvy7gAk(strAssistantScreen$lambda$143, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit AssistantScreen$lambda$177$lambda$176(DualModelOrchestrator $dualOrchestrator, MutableState $cancellationRequested$delegate, MutableState $progressMessage$delegate) {
        AssistantScreen$lambda$141($cancellationRequested$delegate, true);
        $progressMessage$delegate.setValue("جارٍ إيقاف الاستدلال…");
        $dualOrchestrator.cancelPrimary();
        return Unit.INSTANCE;
    }

    static final Unit AssistantScreen$lambda$178(MutableState $cancellationRequested$delegate, RowScope OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C704@41197L71:AppRoot.kt#30705k");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1280517949, $changed, -1, "com.aiquantx.ui.AssistantScreen.<anonymous> (AppRoot.kt:704)");
            }
            TextKt.m3074TextNvy7gAk(AssistantScreen$lambda$140($cancellationRequested$delegate) ? "جارٍ الإيقاف…" : "إيقاف الاستدلال", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object loadModelSafely(ModelSessionController controller, ModelDescriptor descriptor, int contextTokens, Continuation<? super RuntimeResult> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object objLoad;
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
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(controller);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(descriptor);
                    anonymousClass1.I$0 = contextTokens;
                    anonymousClass1.label = 1;
                    objLoad = controller.load(descriptor, contextTokens, anonymousClass1);
                    if (objLoad == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    int contextTokens2 = anonymousClass1.I$0;
                    ResultKt.throwOnFailure($result);
                    objLoad = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (RuntimeResult) objLoad;
        } catch (CancellationException cancelled) {
            throw cancelled;
        } catch (Exception failure) {
            String message = failure.getMessage();
            if (message == null) {
                message = "تعذر تحميل النموذج";
            }
            return new RuntimeResult.Failure("LOAD_EXCEPTION", message);
        }
    }

    private static final void ModelGlyph(final ModelRole role, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(-1336425757);
        ComposerKt.sourceInformation($composer2, "C(ModelGlyph)N(role):AppRoot.kt#30705k");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(role.ordinal()) ? 4 : 2;
        }
        if ($composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1336425757, $dirty, -1, "com.aiquantx.ui.ModelGlyph (AppRoot.kt:723)");
            }
            if (role == ModelRole.REVIEWER) {
                $composer2.startReplaceGroup(887246325);
                ComposerKt.sourceInformation($composer2, "725@41898L11,729@42035L11,726@41927L387");
                long color = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getTertiary();
                Modifier modifier$iv = BorderKt.m281borderxT4_qwU(BackgroundKt.m269backgroundbw27NRU(SizeKt.m870size3ABfNKs(Modifier.INSTANCE, Dp.m7907constructorimpl(38)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getTertiaryContainer(), RoundedCornerShapeKt.getCircleShape()), Dp.m7907constructorimpl((float) 1.8d), color, RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function0 = constructor;
                    $composer2.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4369constructorimpl($composer2);
                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1567899237, "C733@42252L10,733@42204L100:AppRoot.kt#30705k");
                TextKt.m3074TextNvy7gAk("Q2", null, color, null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelLarge(), $composer2, 1572870, 0, 131002);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(887712038);
                ComposerKt.sourceInformation($composer2, "736@42362L11,737@42419L534,737@42390L563");
                final long color2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
                Modifier modifierM870size3ABfNKs = SizeKt.m870size3ABfNKs(Modifier.INSTANCE, Dp.m7907constructorimpl(38));
                ComposerKt.sourceInformationMarkerStart($composer2, -109908583, "CC(remember):AppRoot.kt#9igjgp");
                boolean invalid$iv = $composer2.changed(color2);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AppRootKt.ModelGlyph$lambda$182$lambda$181(color2, (DrawScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                CanvasKt.Canvas(modifierM870size3ABfNKs, (Function1) it$iv, $composer2, 6);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppRootKt.ModelGlyph$lambda$183(role, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit ModelGlyph$lambda$182$lambda$181(long $color, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        int bits$iv$iv$iv = (int) (Canvas.mo5673getSizeNHjbRc() >> 32);
        float x$iv = Float.intBitsToFloat(bits$iv$iv$iv) / 2.0f;
        int bits$iv$iv$iv2 = (int) (Canvas.mo5673getSizeNHjbRc() & 4294967295L);
        float y$iv = Float.intBitsToFloat(bits$iv$iv$iv2) / 2.0f;
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        long center = Offset.m4846constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        float r = Size.m4922getMinDimensionimpl(Canvas.mo5673getSizeNHjbRc()) * 0.34f;
        DrawScope.m5654drawCircleVaOC9Bg$default(Canvas, $color, r, center, 0.0f, new Stroke(Canvas.mo411toPx0680j_4(Dp.m7907constructorimpl((float) 2.4d)), 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
        int bits$iv$iv$iv3 = (int) (center >> 32);
        float x$iv2 = Float.intBitsToFloat(bits$iv$iv$iv3) - (r * 0.8f);
        int bits$iv$iv$iv4 = (int) (center & 4294967295L);
        float y$iv2 = Float.intBitsToFloat(bits$iv$iv$iv4);
        long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
        long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
        long jM4846constructorimpl = Offset.m4846constructorimpl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
        int bits$iv$iv$iv5 = (int) (center >> 32);
        float x$iv3 = Float.intBitsToFloat(bits$iv$iv$iv5) + (r * 0.8f);
        int bits$iv$iv$iv6 = (int) (center & 4294967295L);
        float y$iv3 = Float.intBitsToFloat(bits$iv$iv$iv6);
        long v1$iv$iv3 = Float.floatToRawIntBits(x$iv3);
        long v2$iv$iv3 = Float.floatToRawIntBits(y$iv3);
        DrawScope.m5659drawLineNGM6Ib0$default(Canvas, $color, jM4846constructorimpl, Offset.m4846constructorimpl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), Canvas.mo411toPx0680j_4(Dp.m7907constructorimpl(2)), 0, null, 0.0f, null, 0, 496, null);
        int bits$iv$iv$iv7 = (int) (center >> 32);
        float x$iv4 = Float.intBitsToFloat(bits$iv$iv$iv7);
        int bits$iv$iv$iv8 = (int) (center & 4294967295L);
        float y$iv4 = Float.intBitsToFloat(bits$iv$iv$iv8) - (r * 0.8f);
        long v1$iv$iv4 = Float.floatToRawIntBits(x$iv4);
        long v2$iv$iv4 = Float.floatToRawIntBits(y$iv4);
        long jM4846constructorimpl2 = Offset.m4846constructorimpl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L));
        int bits$iv$iv$iv9 = (int) (center >> 32);
        float x$iv5 = Float.intBitsToFloat(bits$iv$iv$iv9);
        int bits$iv$iv$iv10 = (int) (center & 4294967295L);
        float y$iv5 = Float.intBitsToFloat(bits$iv$iv$iv10) + (r * 0.8f);
        long v1$iv$iv5 = Float.floatToRawIntBits(x$iv5);
        long v2$iv$iv5 = Float.floatToRawIntBits(y$iv5);
        DrawScope.m5659drawLineNGM6Ib0$default(Canvas, $color, jM4846constructorimpl2, Offset.m4846constructorimpl((v1$iv$iv5 << 32) | (v2$iv$iv5 & 4294967295L)), Canvas.mo411toPx0680j_4(Dp.m7907constructorimpl(2)), 0, null, 0.0f, null, 0, 496, null);
        DrawScope.m5654drawCircleVaOC9Bg$default(Canvas, $color, Canvas.mo411toPx0680j_4(Dp.m7907constructorimpl((float) 2.4d)), center, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        return Unit.INSTANCE;
    }

    private static final void ModelPairStatus(final ModelState primaryState, final DualModelOrchestrator.ReviewSnapshot reviewerSnapshot, final boolean reviewerInstalled, Composer $composer, final int $changed) {
        Composer $composer2;
        final String primaryStatus;
        Function0<ComposeUiNode> function0;
        Composer $composer3 = $composer.startRestartGroup(396453552);
        ComposerKt.sourceInformation($composer3, "C(ModelPairStatus)N(primaryState,reviewerSnapshot,reviewerInstalled)772@44620L1218:AppRoot.kt#30705k");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(primaryState.ordinal()) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(reviewerSnapshot) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(reviewerInstalled) ? 256 : 128;
        }
        if (!$composer3.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(396453552, $dirty, -1, "com.aiquantx.ui.ModelPairStatus (AppRoot.kt:752)");
            }
            final String reviewerStatus = "خطأ";
            switch (WhenMappings.$EnumSwitchMapping$1[primaryState.ordinal()]) {
                case 1:
                    primaryStatus = "يولّد الآن";
                    break;
                case 2:
                    primaryStatus = "جاهز للمحادثة";
                    break;
                case 3:
                    primaryStatus = "جارٍ التحميل";
                    break;
                case 4:
                    primaryStatus = "جارٍ الإيقاف";
                    break;
                case 5:
                    primaryStatus = "خطأ";
                    break;
                case 6:
                    primaryStatus = "جارٍ التحقق";
                    break;
                default:
                    primaryStatus = "في وضع الانتظار";
                    break;
            }
            switch (WhenMappings.$EnumSwitchMapping$2[reviewerSnapshot.getStatus().ordinal()]) {
                case 1:
                    reviewerStatus = "بانتظار المراجعة";
                    break;
                case 2:
                    reviewerStatus = "جارٍ التجهيز";
                    break;
                case 3:
                    reviewerStatus = "يراجع الآن";
                    break;
                case 4:
                    reviewerStatus = !reviewerSnapshot.getEngineResident() ? "اكتملت المراجعة" : "اكتملت المراجعة · المحرك محمّل";
                    break;
                case 5:
                    reviewerStatus = !reviewerSnapshot.getEngineResident() ? "المراجعة مؤجلة" : "المحرك محمّل · ينتظر دوره";
                    break;
                case 6:
                    if (reviewerSnapshot.getEngineResident()) {
                        reviewerStatus = "خطأ بالمراجعة · المحرك باقٍ محمّلاً";
                    }
                    break;
                case 7:
                    reviewerStatus = !reviewerInstalled ? "الحزمة غير مستوردة" : "الحزمة مثبتة";
                    break;
                case 8:
                    if (!reviewerSnapshot.getEngineResident()) {
                        reviewerStatus = !reviewerInstalled ? "بانتظار الاستيراد" : "مثبت · ينتظر المراجعة";
                    } else {
                        reviewerStatus = "محرك MLC محمّل وجاهز";
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            $composer2 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor;
                $composer3.createNode(function0);
            } else {
                function0 = constructor;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4369constructorimpl($composer3);
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((54 >> 6) & 112) | 6;
            RowScope $this$ModelPairStatus_u24lambda_u24188 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 2063265334, "C773@44737L520,773@44711L546,781@45292L540,781@45266L566:AppRoot.kt#30705k");
            CardKt.Card(RowScope.weight$default($this$ModelPairStatus_u24lambda_u24188, Modifier.INSTANCE, 1.0f, false, 2, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1291749402, true, new Function3() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda49
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AppRootKt.ModelPairStatus$lambda$188$lambda$185(primaryState, primaryStatus, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer3, 54), $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            CardKt.Card(RowScope.weight$default($this$ModelPairStatus_u24lambda_u24188, Modifier.INSTANCE, 1.0f, false, 2, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1542502019, true, new Function3() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda50
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AppRootKt.ModelPairStatus$lambda$188$lambda$187(reviewerSnapshot, reviewerStatus, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer3, 54), $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda51
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppRootKt.ModelPairStatus$lambda$189(primaryState, reviewerSnapshot, reviewerInstalled, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit ModelPairStatus$lambda$188$lambda$185(ModelState $primaryState, String $primaryStatus, ColumnScope Card, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        long primary;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C774@44751L496:AppRoot.kt#30705k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1291749402, $changed, -1, "com.aiquantx.ui.ModelPairStatus.<anonymous>.<anonymous> (AppRoot.kt:774)");
            }
            Modifier modifier$iv = PaddingKt.m824padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7907constructorimpl(10));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(5));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4369constructorimpl($composer);
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1288595280, "C775@44866L47,776@44974L10,776@44930L66,777@45055L10,777@45013L220:AppRoot.kt#30705k");
            ModelGlyph(ModelRole.PRIMARY, $composer, 6);
            TextKt.m3074TextNvy7gAk("Qwen 3.5 · 2B", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge(), $composer, 6, 0, 131070);
            TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall();
            if ($primaryState == ModelState.ERROR) {
                $composer.startReplaceGroup(1565598185);
                ComposerKt.sourceInformation($composer, "778@45176L11");
                primary = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError();
            } else {
                $composer.startReplaceGroup(1565599371);
                ComposerKt.sourceInformation($composer, "778@45213L11");
                primary = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
            }
            $composer.endReplaceGroup();
            TextKt.m3074TextNvy7gAk($primaryStatus, null, primary, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, labelSmall, $composer, 0, 0, 131066);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit ModelPairStatus$lambda$188$lambda$187(DualModelOrchestrator.ReviewSnapshot $reviewerSnapshot, String $reviewerStatus, ColumnScope Card, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        long tertiary;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C782@45306L516:AppRoot.kt#30705k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1542502019, $changed, -1, "com.aiquantx.ui.ModelPairStatus.<anonymous>.<anonymous> (AppRoot.kt:782)");
            }
            Modifier modifier$iv = PaddingKt.m824padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7907constructorimpl(10));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(5));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4369constructorimpl($composer);
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 553136435, "C783@45421L48,784@45530L10,784@45486L66,785@45612L10,785@45569L239:AppRoot.kt#30705k");
            ModelGlyph(ModelRole.REVIEWER, $composer, 6);
            TextKt.m3074TextNvy7gAk("Qwen 3 · 0.6B", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge(), $composer, 6, 0, 131070);
            TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall();
            if ($reviewerSnapshot.getStatus() == DualModelOrchestrator.ReviewStatus.ERROR) {
                $composer.startReplaceGroup(1403326962);
                ComposerKt.sourceInformation($composer, "786@45750L11");
                tertiary = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError();
            } else {
                $composer.startReplaceGroup(1403328149);
                ComposerKt.sourceInformation($composer, "786@45787L11");
                tertiary = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getTertiary();
            }
            $composer.endReplaceGroup();
            TextKt.m3074TextNvy7gAk($reviewerStatus, null, tertiary, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, labelSmall, $composer, 0, 0, 131066);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void InfoCard(final String title, final String body, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-278485029);
        ComposerKt.sourceInformation($composer2, "C(InfoCard)N(title,body)794@45940L194,794@45910L224:AppRoot.kt#30705k");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(body) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-278485029, $dirty, -1, "com.aiquantx.ui.InfoCard (AppRoot.kt:793)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-133751603, true, new Function3() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda47
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AppRootKt.InfoCard$lambda$191(title, body, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer2, 54), $composer2, 196614, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.aiquantx.ui.AppRootKt$$ExternalSyntheticLambda48
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppRootKt.InfoCard$lambda$192(title, body, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit InfoCard$lambda$191(String $title, String $body, ColumnScope Card, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C795@45950L178:AppRoot.kt#30705k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-133751603, $changed, -1, "com.aiquantx.ui.InfoCard.<anonymous> (AppRoot.kt:795)");
            }
            Modifier modifier$iv = PaddingKt.m824padding3ABfNKs(Modifier.INSTANCE, Dp.m7907constructorimpl(16));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4369constructorimpl($composer);
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -141582106, "C796@46030L10,796@45996L57,797@46066L29,798@46108L10:AppRoot.kt#30705k");
            TextKt.m3074TextNvy7gAk($title, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 0, 0, 131070);
            SpacerKt.Spacer(SizeKt.m856height3ABfNKs(Modifier.INSTANCE, Dp.m7907constructorimpl(6)), $composer, 6);
            TextKt.m3074TextNvy7gAk($body, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 262142);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatBytes(long bytes) {
        if (bytes < RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            return bytes + " B";
        }
        List units = CollectionsKt.listOf((Object[]) new String[]{"KB", "MB", "GB", "TB"});
        double value = bytes;
        int unit = -1;
        do {
            value /= 1024.0d;
            unit++;
            if (value < 1024.0d) {
                break;
            }
        } while (unit < CollectionsKt.getLastIndex(units));
        String str = String.format("%.1f %s", Arrays.copyOf(new Object[]{Double.valueOf(value), units.get(unit)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
