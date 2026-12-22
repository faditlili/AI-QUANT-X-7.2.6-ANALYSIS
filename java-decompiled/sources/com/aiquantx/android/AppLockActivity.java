package com.aiquantx.android;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.location.LocationRequestCompat;
import androidx.window.core.layout.WindowSizeClass;
import com.chaquo.python.internal.Common;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppLockActivity.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\u000b\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\f\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\nX\u008a\u008e\u0002"}, d2 = {"Lcom/aiquantx/android/AppLockActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", Common.ASSET_APP, "pin", "", "confirmation", "error", "busy", "", "destination"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class AppLockActivity extends ComponentActivity {
    public static final int $stable = 8;

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.aiquantx.android.AppLockActivity.onCreate.1
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                AppLockActivity.this.moveTaskToBack(true);
            }
        });
        setFinishOnTouchOutside(false);
        final boolean configured = AppLockStore.INSTANCE.isConfigured(this);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-2066218533, true, new Function2() { // from class: com.aiquantx.android.AppLockActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AppLockActivity.onCreate$lambda$32(configured, this, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    static final Unit onCreate$lambda$32(final boolean $configured, final AppLockActivity this$0, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C61@2690L31,62@2754L31,63@2811L31,64@2867L34,65@2933L40,67@3001L11837,67@2987L11851:AppLockActivity.kt#xsmo6t");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2066218533, $changed, -1, "com.aiquantx.android.AppLockActivity.onCreate.<anonymous> (AppLockActivity.kt:61)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -1361118630, "CC(remember):AppLockActivity.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer.updateRememberedValue(objMutableStateOf$default);
                objRememberedValue = objMutableStateOf$default;
            }
            final MutableState pin$delegate = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, -1361116582, "CC(remember):AppLockActivity.kt#9igjgp");
            Object objRememberedValue2 = $composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer.updateRememberedValue(objMutableStateOf$default2);
                objRememberedValue2 = objMutableStateOf$default2;
            }
            final MutableState confirmation$delegate = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, -1361114758, "CC(remember):AppLockActivity.kt#9igjgp");
            Object objRememberedValue3 = $composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer.updateRememberedValue(objMutableStateOf$default3);
                objRememberedValue3 = objMutableStateOf$default3;
            }
            final MutableState error$delegate = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, -1361112963, "CC(remember):AppLockActivity.kt#9igjgp");
            Object objRememberedValue4 = $composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer.updateRememberedValue(objMutableStateOf$default4);
                objRememberedValue4 = objMutableStateOf$default4;
            }
            final MutableState busy$delegate = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, -1361110845, "CC(remember):AppLockActivity.kt#9igjgp");
            Object objRememberedValue5 = $composer.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("dashboard", null, 2, null);
                $composer.updateRememberedValue(objMutableStateOf$default5);
                objRememberedValue5 = objMutableStateOf$default5;
            }
            final MutableState destination$delegate = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd($composer);
            MaterialThemeKt.MaterialTheme(null, null, null, ComposableLambdaKt.rememberComposableLambda(572459439, true, new Function2() { // from class: com.aiquantx.android.AppLockActivity$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppLockActivity.onCreate$lambda$32$lambda$31($configured, this$0, pin$delegate, error$delegate, confirmation$delegate, busy$delegate, destination$delegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final String onCreate$lambda$32$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String onCreate$lambda$32$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String onCreate$lambda$32$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean onCreate$lambda$32$lambda$10(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void onCreate$lambda$32$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String onCreate$lambda$32$lambda$13(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static final Unit onCreate$lambda$32$lambda$31(final boolean $configured, final AppLockActivity this$0, final MutableState $pin$delegate, final MutableState $error$delegate, final MutableState $confirmation$delegate, final MutableState $busy$delegate, final MutableState $destination$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C68@3086L11738,68@3019L11805:AppLockActivity.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(572459439, $changed, -1, "com.aiquantx.android.AppLockActivity.onCreate.<anonymous>.<anonymous> (AppLockActivity.kt:68)");
            }
            SurfaceKt.m2931SurfaceT9BRK9s(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, AppLockActivityKt.LockBackground, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1029085196, true, new Function2() { // from class: com.aiquantx.android.AppLockActivity$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppLockActivity.onCreate$lambda$32$lambda$31$lambda$30($configured, this$0, $pin$delegate, $error$delegate, $confirmation$delegate, $busy$delegate, $destination$delegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 12583302, 122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0aaa  */
    static final Unit onCreate$lambda$32$lambda$31$lambda$30(final boolean $configured, final AppLockActivity this$0, final MutableState $pin$delegate, final MutableState $error$delegate, final MutableState $confirmation$delegate, final MutableState $busy$delegate, MutableState $destination$delegate, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        boolean z;
        final MutableState mutableState;
        ComposerKt.sourceInformation($composer, "C69@3108L11698:AppLockActivity.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1029085196, $changed, -1, "com.aiquantx.android.AppLockActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (AppLockActivity.kt:69)");
            }
            Modifier modifierBackground$default = BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Brush.Companion.m5054verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5089boximpl(ColorKt.Color(4279440147L)), Color.m5089boximpl(AppLockActivityKt.LockBackground), Color.m5089boximpl(ColorKt.Color(4278190080L))}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null);
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierBackground$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((6 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor);
            } else {
                $composer.useNode();
            }
            Composer composerM4369constructorimpl = Updater.m4369constructorimpl($composer);
            Updater.m4377setimpl(composerM4369constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl(composerM4369constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl(composerM4369constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl(composerM4369constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl(composerM4369constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i3 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1275090249, "C77@3525L21,74@3374L11410:AppLockActivity.kt#xsmo6t");
            Modifier modifierM825paddingVpY3zN4 = PaddingKt.m825paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null), Dp.m7907constructorimpl(24), Dp.m7907constructorimpl(28));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.Vertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierM825paddingVpY3zN4);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor2;
                $composer.createNode(function0);
            } else {
                function0 = constructor2;
                $composer.useNode();
            }
            Composer composerM4369constructorimpl2 = Updater.m4369constructorimpl($composer);
            Updater.m4377setimpl(composerM4369constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl(composerM4369constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl(composerM4369constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl(composerM4369constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl(composerM4369constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1508996166, "C82@3833L875,97@4737L30,98@4796L301,105@5126L29,106@5184L315,113@5528L30,115@5588L8737,238@14354L30,239@14413L345:AppLockActivity.kt#xsmo6t");
            Modifier modifierM281borderxT4_qwU = BorderKt.m281borderxT4_qwU(BackgroundKt.background$default(ClipKt.clip(SizeKt.m870size3ABfNKs(Modifier.INSTANCE, Dp.m7907constructorimpl(112)), RoundedCornerShapeKt.getCircleShape()), Brush.INSTANCE.m5059linearGradientmHitzGk((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m5089boximpl(ColorKt.Color(4280690214L)), Color.m5089boximpl(ColorKt.Color(4279440147L))}), (14 & 2) != 0 ? Offset.INSTANCE.m4870getZeroF1C5BW0() : 0L, (14 & 4) != 0 ? Offset.INSTANCE.m4868getInfiniteF1C5BW0() : 0L, (14 & 8) != 0 ? TileMode.INSTANCE.m5494getClamp3opZhB0() : 0), null, 0.0f, 6, null), Dp.m7907constructorimpl(1), ColorKt.Color(4282006074L), RoundedCornerShapeKt.getCircleShape());
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifierM281borderxT4_qwU);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor3;
                $composer.createNode(function1);
            } else {
                function1 = constructor3;
                $composer.useNode();
            }
            Composer composerM4369constructorimpl3 = Updater.m4369constructorimpl($composer);
            Updater.m4377setimpl(composerM4369constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl(composerM4369constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl(composerM4369constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl(composerM4369constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl(composerM4369constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = (i7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i9 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1508622765, "C91@4379L56,90@4326L352:AppLockActivity.kt#xsmo6t");
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.aiquantx_android_mascot, $composer, 0), "AI-QUANT-X", SizeKt.m870size3ABfNKs(Modifier.INSTANCE, Dp.m7907constructorimpl(94)), (Alignment) null, ContentScale.INSTANCE.getFit(), 0.0f, (ColorFilter) null, $composer, Painter.$stable | 25008, LocationRequestCompat.QUALITY_LOW_POWER);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m856height3ABfNKs(Modifier.INSTANCE, Dp.m7907constructorimpl(18)), $composer, 6);
            TextKt.m3074TextNvy7gAk("AI-QUANT-X", null, Color.INSTANCE.m5136getWhite0d7_KjU(), null, TextUnitKt.getSp(25), null, FontWeight.INSTANCE.getBold(), null, TextUnitKt.getSp(2.2d), null, null, 0L, 0, false, 0, 0, null, null, $composer, 102261126, 0, 261802);
            SpacerKt.Spacer(SizeKt.m856height3ABfNKs(Modifier.INSTANCE, Dp.m7907constructorimpl(8)), $composer, 6);
            TextKt.m3074TextNvy7gAk("SECURE ACCESS  ·  ANDROID", null, AppLockActivityKt.LockBlue, null, TextUnitKt.getSp(10), null, FontWeight.INSTANCE.getSemiBold(), null, TextUnitKt.getSp(2), null, null, 0L, 0, false, 0, 0, null, null, $composer, 102261126, 0, 261802);
            SpacerKt.Spacer(SizeKt.m856height3ABfNKs(Modifier.INSTANCE, Dp.m7907constructorimpl(26)), $composer, 6);
            Modifier modifierM824padding3ABfNKs = PaddingKt.m824padding3ABfNKs(BorderKt.m281borderxT4_qwU(BackgroundKt.m270backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1132RoundedCornerShape0680j_4(Dp.m7907constructorimpl(26))), AppLockActivityKt.LockPanel, null, 2, null), Dp.m7907constructorimpl(1), ColorKt.Color(4280564568L), RoundedCornerShapeKt.m1132RoundedCornerShape0680j_4(Dp.m7907constructorimpl(26))), Dp.m7907constructorimpl(22));
            Arrangement.Vertical verticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(14));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(verticalM694spacedBy0680j_4, Alignment.INSTANCE.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer, modifierM824padding3ABfNKs);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i10 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor4);
            } else {
                $composer.useNode();
            }
            Composer composerM4369constructorimpl4 = Updater.m4369constructorimpl($composer);
            Updater.m4377setimpl(composerM4369constructorimpl4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl(composerM4369constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl(composerM4369constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl(composerM4369constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl(composerM4369constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = (i10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i12 = ((48 >> 6) & 112) | 6;
            final ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -85968335, "C127@6338L10,124@6123L476,135@6940L10,132@6632L419,140@7204L74,147@7840L718,138@7084L1508,189@10899L360,195@11307L1768,218@13110L507,185@10550L3067,231@13928L194,235@14170L28,227@13650L645:AppLockActivity.kt#xsmo6t");
            TextKt.m3074TextNvy7gAk($configured ? "مرحباً بعودتك" : "تأمين مساحة العمل", SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m5136getWhite0d7_KjU(), null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, TextAlign.m7753boximpl(TextAlign.INSTANCE.m7765getStarte0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineSmall(), $composer, 1573296, 0, 129976);
            TextKt.m3074TextNvy7gAk($configured ? "أدخل رمز PIN للمتابعة إلى لوحة AI-QUANT-X." : "أنشئ رمز PIN لحماية لوحة التداول والمساعد المحلي والبيانات المحفوظة على هذا الهاتف.", null, AppLockActivityKt.LockMuted, null, 0L, null, null, null, 0L, null, null, TextUnitKt.getSp(22), 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 384, 48, 129018);
            String strOnCreate$lambda$32$lambda$1 = onCreate$lambda$32$lambda$1($pin$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, -1942409328, "CC(remember):AppLockActivity.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.aiquantx.android.AppLockActivity$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AppLockActivity.onCreate$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$17$lambda$16($pin$delegate, $error$delegate, (String) obj);
                    }
                };
                $composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            OutlinedTextFieldKt.OutlinedTextField(strOnCreate$lambda$32$lambda$1, (Function1<? super String, Unit>) objRememberedValue, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$AppLockActivityKt.INSTANCE.getLambda$978483072$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) new PasswordVisualTransformation((char) 0, 1, null), new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7569getNumberPasswordPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) RoundedCornerShapeKt.m1132RoundedCornerShape0680j_4(Dp.m7907constructorimpl(14)), OutlinedTextFieldDefaults.INSTANCE.m2710colors0hiis_0(Color.INSTANCE.m5136getWhite0d7_KjU(), Color.INSTANCE.m5136getWhite0d7_KjU(), 0L, 0L, ColorKt.Color(4279966491L), ColorKt.Color(4279966491L), 0L, 0L, AppLockActivityKt.LockBlue, 0L, null, AppLockActivityKt.LockBlue, ColorKt.Color(4283782485L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, AppLockActivityKt.LockBlue, AppLockActivityKt.LockMuted, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, 100884534, 432, 27648, 0, 3072, 2122311372, 4095), $composer, 1573296, 12779520, 0, 1916856);
            Composer composer = $composer;
            if ($configured) {
                composer.startReplaceGroup(-92296676);
            } else {
                composer.startReplaceGroup(-83671236);
                ComposerKt.sourceInformation(composer, "162@8817L83,169@9476L758,160@8680L1592");
                String strOnCreate$lambda$32$lambda$4 = onCreate$lambda$32$lambda$4($confirmation$delegate);
                ComposerKt.sourceInformationMarkerStart(composer, -1942357703, "CC(remember):AppLockActivity.kt#9igjgp");
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.aiquantx.android.AppLockActivity$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AppLockActivity.onCreate$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$20$lambda$19($confirmation$delegate, $error$delegate, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                OutlinedTextFieldKt.OutlinedTextField(strOnCreate$lambda$32$lambda$4, (Function1<? super String, Unit>) objRememberedValue2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$AppLockActivityKt.INSTANCE.m8365getLambda$876889637$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) new PasswordVisualTransformation((char) 0, 1, null), new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7569getNumberPasswordPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) RoundedCornerShapeKt.m1132RoundedCornerShape0680j_4(Dp.m7907constructorimpl(14)), OutlinedTextFieldDefaults.INSTANCE.m2710colors0hiis_0(Color.INSTANCE.m5136getWhite0d7_KjU(), Color.INSTANCE.m5136getWhite0d7_KjU(), 0L, 0L, ColorKt.Color(4279966491L), ColorKt.Color(4279966491L), 0L, 0L, AppLockActivityKt.LockBlue, 0L, null, AppLockActivityKt.LockBlue, ColorKt.Color(4283782485L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, AppLockActivityKt.LockBlue, AppLockActivityKt.LockMuted, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 100884534, 432, 27648, 0, 3072, 2122311372, 4095), composer, 1573296, 12779520, 0, 1916856);
                composer = composer;
            }
            composer.endReplaceGroup();
            if (StringsKt.isBlank(onCreate$lambda$32$lambda$7($error$delegate))) {
                composer.startReplaceGroup(-92296676);
            } else {
                composer.startReplaceGroup(-82010814);
                ComposerKt.sourceInformation(composer, "183@10462L10,183@10401L82");
                TextKt.m3074TextNvy7gAk(onCreate$lambda$32$lambda$7($error$delegate), null, ColorKt.Color(4294935941L), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 384, 0, 131066);
            }
            composer.endReplaceGroup();
            Modifier modifierM856height3ABfNKs = SizeKt.m856height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7907constructorimpl(54));
            if (onCreate$lambda$32$lambda$10($busy$delegate)) {
                z = false;
            } else {
                int length = onCreate$lambda$32$lambda$1($pin$delegate).length();
                if (6 <= length && length < 13) {
                    if (!$configured) {
                        int length2 = onCreate$lambda$32$lambda$4($confirmation$delegate).length();
                        if (!(6 <= length2 && length2 < 13)) {
                            z = false;
                        }
                    }
                    z = true;
                } else {
                    z = false;
                }
            }
            RoundedCornerShape roundedCornerShapeM1132RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1132RoundedCornerShape0680j_4(Dp.m7907constructorimpl(15));
            ButtonColors buttonColorsM2126buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2126buttonColorsro_MJ88(ColorKt.Color(4292280095L), Color.INSTANCE.m5125getBlack0d7_KjU(), ColorKt.Color(4280695117L), ColorKt.Color(4286681766L), composer, (ButtonDefaults.$stable << 12) | 3510, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1942276338, "CC(remember):AppLockActivity.kt#9igjgp");
            boolean zChanged = composer.changed($configured) | composer.changedInstance(this$0) | ((((i12 & 14) ^ 6) > 4 && composer.changed(columnScope)) || (i12 & 6) == 4);
            Composer composer2 = composer;
            Object objRememberedValue3 = composer2.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                mutableState = $destination$delegate;
                objRememberedValue3 = new Function0() { // from class: com.aiquantx.android.AppLockActivity$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AppLockActivity.onCreate$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$23$lambda$22($configured, this$0, columnScope, $pin$delegate, $confirmation$delegate, $error$delegate, $busy$delegate, mutableState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue3);
            } else {
                mutableState = $destination$delegate;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Composer composer3 = composer;
            ButtonKt.Button((Function0) objRememberedValue3, modifierM856height3ABfNKs, z, roundedCornerShapeM1132RoundedCornerShape0680j_4, buttonColorsM2126buttonColorsro_MJ88, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(2022649174, true, new Function3() { // from class: com.aiquantx.android.AppLockActivity$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AppLockActivity.onCreate$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$24($configured, $busy$delegate, mutableState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer3, 54), composer3, 805306416, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
            Modifier modifierM856height3ABfNKs2 = SizeKt.m856height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7907constructorimpl(50));
            boolean z2 = !onCreate$lambda$32$lambda$10($busy$delegate);
            RoundedCornerShape roundedCornerShapeM1132RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1132RoundedCornerShape0680j_4(Dp.m7907constructorimpl(14));
            ButtonColors buttonColorsM2126buttonColorsro_MJ89 = ButtonDefaults.INSTANCE.m2126buttonColorsro_MJ88(ColorKt.Color(4279966491L), Color.INSTANCE.m5136getWhite0d7_KjU(), 0L, 0L, composer3, (ButtonDefaults.$stable << 12) | 54, 12);
            ComposerKt.sourceInformationMarkerStart(composer3, -1942186462, "CC(remember):AppLockActivity.kt#9igjgp");
            Object objRememberedValue4 = composer3.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.aiquantx.android.AppLockActivity$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AppLockActivity.onCreate$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(mutableState);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ButtonKt.Button((Function0) objRememberedValue4, modifierM856height3ABfNKs2, z2, roundedCornerShapeM1132RoundedCornerShape0680j_5, buttonColorsM2126buttonColorsro_MJ89, null, null, null, null, ComposableSingletons$AppLockActivityKt.INSTANCE.getLambda$1131677197$app(), composer3, 805306422, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd($composer);
            r75.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m856height3ABfNKs(Modifier.INSTANCE, Dp.m7907constructorimpl(18)), $composer, 6);
            TextKt.m3074TextNvy7gAk("محمي بواسطة Android Keystore  ·  لا يتم حفظ رمز PIN كنص صريح", null, AppLockActivityKt.LockMuted, null, TextUnitKt.getSp(11), null, null, null, 0L, null, TextAlign.m7753boximpl(TextAlign.INSTANCE.m7760getCentere0LSkKk()), TextUnitKt.getSp(17), 0, false, 0, 0, null, null, $composer, 24966, 48, 259050);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            r61.endNode();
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
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$17$lambda$16(MutableState $pin$delegate, MutableState $error$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() <= 12) {
            String str = it;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i < str.length()) {
                    if (!Character.isDigit(str.charAt(i))) {
                        break;
                    }
                    i++;
                } else {
                    z = true;
                    break;
                }
            }
            if (z) {
                $pin$delegate.setValue(it);
                $error$delegate.setValue("");
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$20$lambda$19(MutableState $confirmation$delegate, MutableState $error$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() <= 12) {
            String str = it;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i < str.length()) {
                    if (!Character.isDigit(str.charAt(i))) {
                        break;
                    }
                    i++;
                } else {
                    z = true;
                    break;
                }
            }
            if (z) {
                $confirmation$delegate.setValue(it);
                $error$delegate.setValue("");
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$23$lambda$22(boolean $configured, AppLockActivity this$0, ColumnScope $this_Column, MutableState $pin$delegate, MutableState $confirmation$delegate, MutableState $error$delegate, MutableState $busy$delegate, MutableState $destination$delegate) {
        Object objM8382constructorimpl;
        boolean accepted;
        if ($configured || Intrinsics.areEqual(onCreate$lambda$32$lambda$1($pin$delegate), onCreate$lambda$32$lambda$4($confirmation$delegate))) {
            onCreate$lambda$32$lambda$11($busy$delegate, true);
            if ($configured) {
                accepted = AppLockStore.INSTANCE.verify(this$0, onCreate$lambda$32$lambda$1($pin$delegate));
            } else {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    AppLockStore.INSTANCE.setPin(this$0, onCreate$lambda$32$lambda$1($pin$delegate));
                    objM8382constructorimpl = Result.m8382constructorimpl(true);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM8382constructorimpl = Result.m8382constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m8388isFailureimpl(objM8382constructorimpl)) {
                    objM8382constructorimpl = false;
                }
                accepted = ((Boolean) objM8382constructorimpl).booleanValue();
            }
            onCreate$lambda$32$lambda$11($busy$delegate, false);
            if (accepted) {
                AppLockSession.INSTANCE.unlock(this$0);
                Class target = Intrinsics.areEqual(onCreate$lambda$32$lambda$13($destination$delegate), "settings") ? AppSettingsActivity.class : MainActivity.class;
                this$0.startActivity(new Intent(this$0, (Class<?>) target).addFlags(603979776));
                this$0.finish();
            } else {
                $error$delegate.setValue($configured ? "الرمز غير صحيح أو تم إيقاف المحاولات مؤقتاً. حاول لاحقاً." : "تعذر إعداد الحماية. أعد المحاولة.");
                $pin$delegate.setValue("");
                $confirmation$delegate.setValue("");
            }
        } else {
            $error$delegate.setValue("رمز PIN وتأكيده غير متطابقين.");
        }
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$24(boolean $configured, MutableState $busy$delegate, MutableState $destination$delegate, RowScope Button, Composer $composer, int $changed) {
        String str;
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C219@13148L435:AppLockActivity.kt#xsmo6t");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2022649174, $changed, -1, "com.aiquantx.android.AppLockActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppLockActivity.kt:219)");
            }
            if (onCreate$lambda$32$lambda$10($busy$delegate)) {
                str = "جارٍ التحقق…";
            } else if (Intrinsics.areEqual(onCreate$lambda$32$lambda$13($destination$delegate), "settings")) {
                str = "فتح الإعدادات بأمان";
            } else {
                str = $configured ? "فتح التطبيق بأمان" : "تفعيل الحماية";
            }
            TextKt.m3074TextNvy7gAk(str, null, 0L, null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 1572864, 0, 262078);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(MutableState $destination$delegate) {
        $destination$delegate.setValue("settings");
        return Unit.INSTANCE;
    }
}
