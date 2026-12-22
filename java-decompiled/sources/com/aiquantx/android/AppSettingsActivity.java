package com.aiquantx.android;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import com.chaquo.python.internal.Common;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppSettingsActivity.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\f\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u000eX\u008a\u008e\u0002"}, d2 = {"Lcom/aiquantx/android/AppSettingsActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "onResume", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", Common.ASSET_APP, "token", "", "chatId", "busy", "", "message", "enabled"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class AppSettingsActivity extends ComponentActivity {
    public static final int $stable = 8;

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!AppLockSession.INSTANCE.getUnlocked() && !isFinishing()) {
            startActivity(new Intent(this, (Class<?>) AppLockActivity.class));
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        final Pair<String, String> pairLoad = TelegramSecretStore.INSTANCE.load(this);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(204246763, true, new Function2() { // from class: com.aiquantx.android.AppSettingsActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AppSettingsActivity.onCreate$lambda$31(pairLoad, this, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    static final Unit onCreate$lambda$31(final Pair $saved, final AppSettingsActivity this$0, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C34@1412L5248,29@1084L5576:AppSettingsActivity.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(204246763, $changed, -1, "com.aiquantx.android.AppSettingsActivity.onCreate.<anonymous> (AppSettingsActivity.kt:29)");
            }
            MaterialThemeKt.MaterialTheme(ColorSchemeKt.m2271darkColorScheme_VG5OTI$default(ColorKt.Color(4292280095L), Color.INSTANCE.m5125getBlack0d7_KjU(), 0L, 0L, 0L, ColorKt.Color(4292280095L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, Color.INSTANCE.m5125getBlack0d7_KjU(), ColorKt.Color(4294309365L), ColorKt.Color(4279440147L), ColorKt.Color(4294309365L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -122916, 65535, null), null, null, ComposableLambdaKt.rememberComposableLambda(438862527, true, new Function2() { // from class: com.aiquantx.android.AppSettingsActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppSettingsActivity.onCreate$lambda$31$lambda$30($saved, this$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$31$lambda$30(Pair $saved, final AppSettingsActivity this$0, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C35@1442L24,36@1496L51,37@1578L52,38@1659L34,39@1725L31,40@1788L42,41@1900L4746,41@1847L4799:AppSettingsActivity.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(438862527, $changed, -1, "com.aiquantx.android.AppSettingsActivity.onCreate.<anonymous>.<anonymous> (AppSettingsActivity.kt:35)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Object objCreateCompositionCoroutineScope = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer);
                $composer.updateRememberedValue(objCreateCompositionCoroutineScope);
                objRememberedValue = objCreateCompositionCoroutineScope;
            }
            final CoroutineScope scope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, 840096178, "CC(remember):AppSettingsActivity.kt#9igjgp");
            Object objRememberedValue2 = $composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                String str = $saved != null ? (String) $saved.getFirst() : null;
                if (str == null) {
                    str = "";
                }
                Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, null, 2, null);
                $composer.updateRememberedValue(objMutableStateOf$default);
                objRememberedValue2 = objMutableStateOf$default;
            }
            final MutableState token$delegate = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, 840098803, "CC(remember):AppSettingsActivity.kt#9igjgp");
            Object objRememberedValue3 = $composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                String str2 = $saved != null ? (String) $saved.getSecond() : null;
                if (str2 == null) {
                    str2 = "";
                }
                Object objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str2, null, 2, null);
                $composer.updateRememberedValue(objMutableStateOf$default2);
                objRememberedValue3 = objMutableStateOf$default2;
            }
            final MutableState chatId$delegate = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, 840101377, "CC(remember):AppSettingsActivity.kt#9igjgp");
            Object objRememberedValue4 = $composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer.updateRememberedValue(objMutableStateOf$default3);
                objRememberedValue4 = objMutableStateOf$default3;
            }
            final MutableState busy$delegate = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, 840103486, "CC(remember):AppSettingsActivity.kt#9igjgp");
            Object objRememberedValue5 = $composer.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer.updateRememberedValue(objMutableStateOf$default4);
                objRememberedValue5 = objMutableStateOf$default4;
            }
            final MutableState message$delegate = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, 840105513, "CC(remember):AppSettingsActivity.kt#9igjgp");
            Object objRememberedValue6 = $composer.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf($saved != null), null, 2, null);
                $composer.updateRememberedValue(objMutableStateOf$default5);
                objRememberedValue6 = objMutableStateOf$default5;
            }
            final MutableState enabled$delegate = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd($composer);
            SurfaceKt.m2931SurfaceT9BRK9s(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, Color.INSTANCE.m5125getBlack0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1478046716, true, new Function2() { // from class: com.aiquantx.android.AppSettingsActivity$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$29(this.f$0, scope, token$delegate, chatId$delegate, enabled$delegate, message$delegate, busy$delegate, (Composer) obj, ((Integer) obj2).intValue());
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onCreate$lambda$31$lambda$30$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onCreate$lambda$31$lambda$30$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean onCreate$lambda$31$lambda$30$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$31$lambda$30$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String onCreate$lambda$31$lambda$30$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean onCreate$lambda$31$lambda$30$lambda$13(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$31$lambda$30$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit onCreate$lambda$31$lambda$30$lambda$29(final AppSettingsActivity this$0, final CoroutineScope $scope, final MutableState $token$delegate, final MutableState $chatId$delegate, final MutableState $enabled$delegate, final MutableState $message$delegate, final MutableState $busy$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C42@1922L4706:AppSettingsActivity.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1478046716, $changed, -1, "com.aiquantx.android.AppSettingsActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (AppSettingsActivity.kt:42)");
            }
            Modifier modifierM824padding3ABfNKs = PaddingKt.m824padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7907constructorimpl(20));
            Arrangement.Vertical verticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(verticalM694spacedBy0680j_4, Alignment.INSTANCE.getStart(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierM824padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((54 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m4377setimpl(composerM4369constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl(composerM4369constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl(composerM4369constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl(composerM4369constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl(composerM4369constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i3 = ((54 >> 6) & 112) | 6;
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 205623000, "C43@2094L10,43@2045L74,44@2188L10,44@2144L67,45@2236L119,46@2380L44,48@2623L3853,47@2449L4027,95@6501L27,96@6574L12,96@6553L53:AppSettingsActivity.kt#xsmo6t");
            TextKt.m3074TextNvy7gAk("إعدادات AI-QUANT-X", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineSmall(), $composer, 6, 0, 131070);
            TextKt.m3074TextNvy7gAk("حماية التطبيق", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 6, 0, 131070);
            TextKt.m3074TextNvy7gAk("تم تأمين التطبيق برمز PIN عند الإعداد الأول. تبقى الجلسة مفتوحة أثناء التنقل والعودة من الخلفية على هذا الجهاز.", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 6, 0, 262142);
            DividerKt.m2401HorizontalDivider9IZ8Weo(null, 0.0f, ColorKt.Color(4280887593L), $composer, 384, 3);
            SurfaceKt.m2931SurfaceT9BRK9s(null, RoundedCornerShapeKt.m1132RoundedCornerShape0680j_4(Dp.m7907constructorimpl(24)), ColorKt.Color(4279440147L), 0L, 0.0f, 0.0f, BorderStrokeKt.m296BorderStrokecXLIe8U(Dp.m7907constructorimpl(1), ColorKt.Color(4280887593L)), ComposableLambdaKt.rememberComposableLambda(-167770923, true, new Function2() { // from class: com.aiquantx.android.AppSettingsActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$29$lambda$28$lambda$25($scope, this$0, $token$delegate, $chatId$delegate, $enabled$delegate, $message$delegate, $busy$delegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 14156160, 57);
            SpacerKt.Spacer(ColumnScope.weight$default(columnScope, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 0);
            ComposerKt.sourceInformationMarkerStart($composer, -963057946, "CC(remember):AppSettingsActivity.kt#9igjgp");
            boolean zChangedInstance = $composer.changedInstance(this$0);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.aiquantx.android.AppSettingsActivity$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26(this.f$0);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$AppSettingsActivityKt.INSTANCE.m8366getLambda$1117343497$app(), $composer, 805306368, 510);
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

    static final Unit onCreate$lambda$31$lambda$30$lambda$29$lambda$28$lambda$25(final CoroutineScope $scope, AppSettingsActivity this$0, final MutableState $token$delegate, final MutableState $chatId$delegate, final MutableState $enabled$delegate, final MutableState $message$delegate, final MutableState $busy$delegate, Composer $composer, int $changed) {
        Object obj;
        boolean z;
        final AppSettingsActivity appSettingsActivity = this$0;
        ComposerKt.sourceInformation($composer, "C49@2651L3799:AppSettingsActivity.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-167770923, $changed, -1, "com.aiquantx.android.AppSettingsActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppSettingsActivity.kt:49)");
            }
            Modifier modifierM824padding3ABfNKs = PaddingKt.m824padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7907constructorimpl(16));
            Arrangement.Vertical verticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(verticalM694spacedBy0680j_4, Alignment.INSTANCE.getStart(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierM824padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((54 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m4377setimpl(composerM4369constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl(composerM4369constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl(composerM4369constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl(composerM4369constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl(composerM4369constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i3 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -956474011, "C50@2822L10,50@2775L97,51@2897L192,52@3163L21,52@3114L378,56@3567L22,56@3517L292,59@3834L74,62@4183L1243,80@5428L63,61@4040L1451,82@5633L538,81@5516L696,92@6374L10,91@6237L185:AppSettingsActivity.kt#xsmo6t");
            TextKt.m3074TextNvy7gAk("إشعارات Telegram", null, ColorKt.Color(4292280095L), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 390, 0, 131066);
            TextKt.m3074TextNvy7gAk("أنشئ Bot عبر BotFather واستخدم محادثة خاصة معه. أدخل Chat ID الشخصي (وليس معرّف مجموعة). تتوفر التنبيهات وأوامر الإدارة أثناء تشغيل محرك التطبيق فقط؛ جميع الأوامر تخص المحاكاة الورقية.", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 6, 0, 262142);
            String strOnCreate$lambda$31$lambda$30$lambda$1 = onCreate$lambda$31$lambda$30$lambda$1($token$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, -1693413196, "CC(remember):AppSettingsActivity.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.aiquantx.android.AppSettingsActivity$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$29$lambda$28$lambda$25$lambda$24$lambda$16$lambda$15($token$delegate, (String) obj2);
                    }
                };
                $composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            OutlinedTextFieldKt.OutlinedTextField(strOnCreate$lambda$31$lambda$30$lambda$1, (Function1<? super String, Unit>) objRememberedValue, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$AppSettingsActivityKt.INSTANCE.m8368getLambda$1630238651$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) new PasswordVisualTransformation((char) 0, 1, null), new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7570getPasswordPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12779520, 0, 8208312);
            String strOnCreate$lambda$31$lambda$30$lambda$4 = onCreate$lambda$31$lambda$30$lambda$4($chatId$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, -1693400267, "CC(remember):AppSettingsActivity.kt#9igjgp");
            Object objRememberedValue2 = $composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.aiquantx.android.AppSettingsActivity$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$29$lambda$28$lambda$25$lambda$24$lambda$18$lambda$17($chatId$delegate, (String) obj2);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            OutlinedTextFieldKt.OutlinedTextField(strOnCreate$lambda$31$lambda$30$lambda$4, (Function1<? super String, Unit>) obj, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$AppSettingsActivityKt.INSTANCE.m8367getLambda$1522085202$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7568getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12779520, 0, 8224696);
            TextKt.m3074TextNvy7gAk(onCreate$lambda$31$lambda$30$lambda$13($enabled$delegate) ? "الحالة: بيانات محفوظة ومشفّرة" : "الحالة: غير مهيأ", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 262142);
            if (StringsKt.isBlank(onCreate$lambda$31$lambda$30$lambda$10($message$delegate))) {
                $composer.startReplaceGroup(-959340861);
            } else {
                $composer.startReplaceGroup(-1693387689);
                ComposerKt.sourceInformation($composer, "60@3995L11,60@3959L56");
                TextKt.m3074TextNvy7gAk(onCreate$lambda$31$lambda$30$lambda$10($message$delegate), null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 262138);
            }
            $composer.endReplaceGroup();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            boolean z2 = (onCreate$lambda$31$lambda$30$lambda$7($busy$delegate) || StringsKt.isBlank(onCreate$lambda$31$lambda$30$lambda$1($token$delegate)) || StringsKt.isBlank(onCreate$lambda$31$lambda$30$lambda$4($chatId$delegate))) ? false : true;
            ComposerKt.sourceInformationMarkerStart($composer, -1693379334, "CC(remember):AppSettingsActivity.kt#9igjgp");
            boolean zChangedInstance = $composer.changedInstance($scope) | $composer.changedInstance(appSettingsActivity);
            Object objRememberedValue3 = $composer.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                z = false;
                Function0 function0 = new Function0() { // from class: com.aiquantx.android.AppSettingsActivity$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$29$lambda$28$lambda$25$lambda$24$lambda$20$lambda$19($scope, $busy$delegate, $message$delegate, appSettingsActivity, $token$delegate, $chatId$delegate, $enabled$delegate);
                    }
                };
                appSettingsActivity = appSettingsActivity;
                objRememberedValue3 = function0;
                $composer.updateRememberedValue(objRememberedValue3);
            } else {
                z = false;
            }
            ComposerKt.sourceInformationMarkerEnd(r0);
            ButtonKt.Button((Function0) objRememberedValue3, modifierFillMaxWidth$default, z2, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(968948399, true, new Function3() { // from class: com.aiquantx.android.AppSettingsActivity$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$29$lambda$28$lambda$25$lambda$24$lambda$21($busy$delegate, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306416, 504);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            boolean z3 = (onCreate$lambda$31$lambda$30$lambda$7($busy$delegate) || !onCreate$lambda$31$lambda$30$lambda$13($enabled$delegate)) ? z : true;
            ComposerKt.sourceInformationMarkerStart($composer, -1693333639, "CC(remember):AppSettingsActivity.kt#9igjgp");
            boolean zChangedInstance2 = $composer.changedInstance($scope) | $composer.changedInstance(appSettingsActivity);
            Object objRememberedValue4 = $composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.aiquantx.android.AppSettingsActivity$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AppSettingsActivity.onCreate$lambda$31$lambda$30$lambda$29$lambda$28$lambda$25$lambda$24$lambda$23$lambda$22($scope, appSettingsActivity, $busy$delegate, $enabled$delegate, $token$delegate, $chatId$delegate, $message$delegate);
                    }
                };
                $composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.OutlinedButton((Function0) objRememberedValue4, modifierFillMaxWidth$default2, z3, null, null, null, null, null, null, ComposableSingletons$AppSettingsActivityKt.INSTANCE.getLambda$172649453$app(), $composer, 805306416, 504);
            TextKt.m3074TextNvy7gAk("لا ترسل Bot Token لأي شخص. يُحفظ مشفّراً بمفتاح AES-GCM داخل Android Keystore.", null, ColorKt.Color(4288256409L), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 390, 0, 131066);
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

    static final Unit onCreate$lambda$31$lambda$30$lambda$29$lambda$28$lambda$25$lambda$24$lambda$16$lambda$15(MutableState $token$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $token$delegate.setValue(StringsKt.trim((CharSequence) it).toString());
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$31$lambda$30$lambda$29$lambda$28$lambda$25$lambda$24$lambda$18$lambda$17(MutableState $chatId$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $chatId$delegate.setValue(StringsKt.trim((CharSequence) it).toString());
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$31$lambda$30$lambda$29$lambda$28$lambda$25$lambda$24$lambda$20$lambda$19(CoroutineScope $scope, MutableState $busy$delegate, MutableState $message$delegate, AppSettingsActivity this$0, MutableState $token$delegate, MutableState $chatId$delegate, MutableState $enabled$delegate) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new AppSettingsActivity$onCreate$1$1$1$1$1$1$3$1$1($busy$delegate, $message$delegate, this$0, $token$delegate, $chatId$delegate, $enabled$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$31$lambda$30$lambda$29$lambda$28$lambda$25$lambda$24$lambda$21(MutableState $busy$delegate, RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C80@5430L59:AppSettingsActivity.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(968948399, $changed, -1, "com.aiquantx.android.AppSettingsActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppSettingsActivity.kt:80)");
            }
            TextKt.m3074TextNvy7gAk(onCreate$lambda$31$lambda$30$lambda$7($busy$delegate) ? "جارٍ الاختبار…" : "حفظ واختبار الاتصال", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$31$lambda$30$lambda$29$lambda$28$lambda$25$lambda$24$lambda$23$lambda$22(CoroutineScope $scope, AppSettingsActivity this$0, MutableState $busy$delegate, MutableState $enabled$delegate, MutableState $token$delegate, MutableState $chatId$delegate, MutableState $message$delegate) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new AppSettingsActivity$onCreate$1$1$1$1$1$1$5$1$1(this$0, $busy$delegate, $enabled$delegate, $token$delegate, $chatId$delegate, $message$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26(AppSettingsActivity this$0) {
        this$0.finish();
        return Unit.INSTANCE;
    }
}
