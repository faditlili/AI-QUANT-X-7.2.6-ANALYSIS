package com.aiquantx.android;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.chaquo.python.internal.Common;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: TradingEngineScreen.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a'\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0003¢\u0006\u0002\u0010\t\u001a\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000bH\u0002\u001a\u001d\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u000f¨\u0006\u0010²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"TradingEngineScreen", "", "(Landroidx/compose/runtime/Composer;I)V", "MetricCard", "label", "", "value", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "money", "", "EngineInfoCard", "title", "body", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", Common.ASSET_APP, "snapshot", "Lorg/json/JSONObject;", "busy", "", "message"}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class TradingEngineScreenKt {
    static final Unit EngineInfoCard$lambda$30(String str, String str2, int i, Composer composer, int i2) {
        EngineInfoCard(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MetricCard$lambda$27(String str, String str2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        MetricCard(str, str2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit TradingEngineScreen$lambda$24(int i, Composer composer, int i2) {
        TradingEngineScreen(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x0dbc  */
    public static final void TradingEngineScreen(Composer $composer, final int $changed) {
        Composer $composer2;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        final MutableState message$delegate;
        final MutableState busy$delegate;
        Object obj;
        String str;
        String string;
        Function0<ComposeUiNode> function2;
        Function0<ComposeUiNode> function3;
        Function0<ComposeUiNode> function4;
        String str2;
        Composer $composer3 = $composer.startRestartGroup(-435287681);
        ComposerKt.sourceInformation($composer3, "C(TradingEngineScreen)33@1273L7,34@1297L24,35@1342L41,36@1400L34,37@1454L78,39@1559L557,39@1538L578,65@2658L6817:TradingEngineScreen.kt#xsmo6t");
        if ($composer3.shouldExecute($changed != 0, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-435287681, $changed, -1, "com.aiquantx.android.TradingEngineScreen (TradingEngineScreen.kt:32)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = $composer3.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Object objCreateCompositionCoroutineScope = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(objCreateCompositionCoroutineScope);
                objRememberedValue = objCreateCompositionCoroutineScope;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final CoroutineScope scope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerStart($composer3, -1699629208, "CC(remember):TradingEngineScreen.kt#9igjgp");
            Object objRememberedValue2 = $composer3.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new JSONObject(), null, 2, null);
                $composer3.updateRememberedValue(objMutableStateOf$default);
                objRememberedValue2 = objMutableStateOf$default;
            }
            final MutableState snapshot$delegate = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -1699627359, "CC(remember):TradingEngineScreen.kt#9igjgp");
            Object objRememberedValue3 = $composer3.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(objMutableStateOf$default2);
                objRememberedValue3 = objMutableStateOf$default2;
            }
            final MutableState busy$delegate2 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -1699625587, "CC(remember):TradingEngineScreen.kt#9igjgp");
            Object objRememberedValue4 = $composer3.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("المحرك متوقف. البيانات محلية ومحاكاة ورقية فقط.", null, 2, null);
                $composer3.updateRememberedValue(objMutableStateOf$default3);
                objRememberedValue4 = objMutableStateOf$default3;
            }
            final MutableState message$delegate2 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1699621748, "CC(remember):TradingEngineScreen.kt#9igjgp");
            Object objRememberedValue5 = $composer3.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                Object obj2 = (Function2) new TradingEngineScreenKt$TradingEngineScreen$1$1(snapshot$delegate, message$delegate2, null);
                $composer3.updateRememberedValue(obj2);
                objRememberedValue5 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue5, $composer3, 6);
            boolean running = TradingEngineScreen$lambda$1(snapshot$delegate).optBoolean("running", false);
            JSONObject status = TradingEngineScreen$lambda$1(snapshot$delegate).optJSONObject(NotificationCompat.CATEGORY_STATUS);
            if (status == null) {
                status = new JSONObject();
            }
            JSONObject portfolio = TradingEngineScreen$lambda$1(snapshot$delegate).optJSONObject("portfolio");
            if (portfolio == null) {
                portfolio = new JSONObject();
            }
            JSONObject performance = TradingEngineScreen$lambda$1(snapshot$delegate).optJSONObject("performance");
            if (performance == null) {
                performance = new JSONObject();
            }
            JSONObject integrity = TradingEngineScreen$lambda$1(snapshot$delegate).optJSONObject("integrity");
            if (integrity == null) {
                integrity = new JSONObject();
            }
            JSONArray positions = TradingEngineScreen$lambda$1(snapshot$delegate).optJSONArray("positions");
            if (positions == null) {
                positions = new JSONArray();
            }
            JSONArray trades = TradingEngineScreen$lambda$1(snapshot$delegate).optJSONArray("recent_trades");
            if (trades == null) {
                trades = new JSONArray();
            }
            $composer2 = $composer3;
            final boolean paused = status.optBoolean("paused", false);
            Arrangement.Vertical verticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(10));
            JSONArray jSONArray = positions;
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(verticalM694spacedBy0680j_4, Alignment.INSTANCE.getStart(), $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
            JSONArray trades2 = trades;
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer2, modifier);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((48 << 3) & 112) << 6) & 896) | 6;
            JSONObject integrity2 = integrity;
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
            Composer composerM4369constructorimpl = Updater.m4369constructorimpl($composer2);
            JSONObject performance2 = performance;
            Updater.m4377setimpl(composerM4369constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl(composerM4369constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl(composerM4369constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl(composerM4369constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl(composerM4369constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i3 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1198464483, "C66@2776L10,66@2726L76,67@2871L10,67@2811L82,68@2938L10,68@2902L58,70@2970L2599,130@5579L168,135@5756L79,136@5844L79,137@5932L142,139@6133L10,139@6084L71,140@6164L273,144@6446L287,148@6742L284,153@7073L10,153@7036L59,154@7104L273,159@7458L10,159@7387L93,172@8187L10,172@8142L67,175@8378L335,182@8786L10,182@8723L85,192@9439L10,190@9221L248:TradingEngineScreen.kt#xsmo6t");
            TextKt.m3074TextNvy7gAk("محرك التداول الأصلي", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getHeadlineMedium(), $composer2, 6, 0, 131070);
            TextKt.m3074TextNvy7gAk("AI-QUANT-X · PAPER SIMULATION", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelLarge(), $composer2, 6, 0, 131070);
            TextKt.m3074TextNvy7gAk(TradingEngineScreen$lambda$7(message$delegate2), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 131070);
            Arrangement.Horizontal horizontalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalM694spacedBy0680j_4, Alignment.INSTANCE.getTop(), $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer2, modifier2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor2;
                $composer2.createNode(function1);
            } else {
                function1 = constructor2;
                $composer2.useNode();
            }
            Composer composerM4369constructorimpl2 = Updater.m4369constructorimpl($composer2);
            JSONObject portfolio2 = portfolio;
            Updater.m4377setimpl(composerM4369constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl(composerM4369constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl(composerM4369constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl(composerM4369constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl(composerM4369constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 156720711, "C73@3119L655,88@3789L42,71@3040L791,92@3931L782,108@4728L49,90@3845L932,112@4877L650,110@4791L768:TradingEngineScreen.kt#xsmo6t");
            boolean z = (TradingEngineScreen$lambda$4(busy$delegate2) || running) ? false : true;
            ComposerKt.sourceInformationMarkerStart($composer2, 1390529492, "CC(remember):TradingEngineScreen.kt#9igjgp");
            boolean zChangedInstance = $composer2.changedInstance(scope) | $composer2.changedInstance(context);
            Object objRememberedValue6 = $composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.aiquantx.android.TradingEngineScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TradingEngineScreenKt.TradingEngineScreen$lambda$23$lambda$18$lambda$11$lambda$10(scope, context, busy$delegate2, message$delegate2);
                    }
                };
                $composer2.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ButtonKt.Button((Function0) objRememberedValue6, null, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1141138677, true, new Function3() { // from class: com.aiquantx.android.TradingEngineScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    return TradingEngineScreenKt.TradingEngineScreen$lambda$23$lambda$18$lambda$12(busy$delegate2, (RowScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, $composer2, 54), $composer2, 805306368, 506);
            boolean z2 = !TradingEngineScreen$lambda$4(busy$delegate2) && running;
            ComposerKt.sourceInformationMarkerStart($composer2, 1390555603, "CC(remember):TradingEngineScreen.kt#9igjgp");
            boolean zChangedInstance2 = $composer2.changedInstance(scope) | $composer2.changed(paused);
            Object objRememberedValue7 = $composer2.rememberedValue();
            if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                Function0 function5 = new Function0() { // from class: com.aiquantx.android.TradingEngineScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TradingEngineScreenKt.TradingEngineScreen$lambda$23$lambda$18$lambda$14$lambda$13(scope, paused, busy$delegate2, snapshot$delegate, message$delegate2);
                    }
                };
                message$delegate = message$delegate2;
                busy$delegate = busy$delegate2;
                obj = function5;
                $composer2.updateRememberedValue(obj);
            } else {
                busy$delegate = busy$delegate2;
                obj = objRememberedValue7;
                message$delegate = message$delegate2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            JSONArray positions2 = jSONArray;
            ButtonKt.OutlinedButton((Function0) obj, null, z2, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1388626995, true, new Function3() { // from class: com.aiquantx.android.TradingEngineScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    return TradingEngineScreenKt.TradingEngineScreen$lambda$23$lambda$18$lambda$15(paused, (RowScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, $composer2, 54), $composer2, 805306368, 506);
            boolean z3 = !TradingEngineScreen$lambda$4(busy$delegate) && running;
            ComposerKt.sourceInformationMarkerStart($composer2, 1390585743, "CC(remember):TradingEngineScreen.kt#9igjgp");
            boolean zChangedInstance3 = $composer2.changedInstance(scope) | $composer2.changedInstance(context);
            Object objRememberedValue8 = $composer2.rememberedValue();
            if (zChangedInstance3 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                Object obj3 = new Function0() { // from class: com.aiquantx.android.TradingEngineScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TradingEngineScreenKt.TradingEngineScreen$lambda$23$lambda$18$lambda$17$lambda$16(scope, context, busy$delegate, message$delegate);
                    }
                };
                $composer2.updateRememberedValue(obj3);
                objRememberedValue8 = obj3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ButtonKt.OutlinedButton((Function0) objRememberedValue8, null, z3, null, null, null, null, null, null, ComposableSingletons$TradingEngineScreenKt.INSTANCE.getLambda$629380508$app(), $composer2, 805306368, 506);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (running) {
                str = paused ? "يعمل — التحليل متوقف مؤقتاً" : "يعمل — محاكاة ورقية";
            } else {
                str = "متوقف";
            }
            EngineInfoCard("الحالة", str, $composer2, 6);
            Object objOpt = status.opt("last_scan");
            if (objOpt == null || (string = objOpt.toString()) == null) {
                string = "لم يبدأ بعد";
            }
            EngineInfoCard("آخر مسح", string, $composer2, 6);
            String strOptString = status.optString("last_error");
            if (StringsKt.isBlank(strOptString)) {
                strOptString = "لا يوجد";
            }
            Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
            EngineInfoCard("آخر خطأ", strOptString, $composer2, 6);
            String strOptString2 = status.optBoolean("data_ok") ? "صالحة وحديثة" : status.optString("data_reason", "بانتظار البيانات");
            Intrinsics.checkNotNull(strOptString2);
            EngineInfoCard("حالة بيانات السوق", strOptString2, $composer2, 6);
            TextKt.m3074TextNvy7gAk("المحفظة الافتراضية", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleLarge(), $composer2, 6, 0, 131070);
            Arrangement.Horizontal horizontalM694spacedBy0680j_5 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalM694spacedBy0680j_5, Alignment.INSTANCE.getTop(), $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer2, modifier3);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function2 = constructor3;
                $composer2.createNode(function2);
            } else {
                function2 = constructor3;
                $composer2.useNode();
            }
            Composer composerM4369constructorimpl3 = Updater.m4369constructorimpl($composer2);
            Updater.m4377setimpl(composerM4369constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl(composerM4369constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl(composerM4369constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl(composerM4369constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl(composerM4369constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = (i7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i9 = ((48 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -611491244, "C141@6234L90,142@6337L90:TradingEngineScreen.kt#xsmo6t");
            JSONObject portfolio3 = portfolio2;
            MetricCard("الرصيد", money(portfolio3.optDouble("cash_balance", 0.0d)), RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 6, 0);
            MetricCard("حقوق الملكية", money(portfolio3.optDouble("equity", 0.0d)), RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 6, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Arrangement.Horizontal horizontalM694spacedBy0680j_6 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier4 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalM694spacedBy0680j_6, Alignment.INSTANCE.getTop(), $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer2, modifier4);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i10 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function3 = constructor4;
                $composer2.createNode(function3);
            } else {
                function3 = constructor4;
                $composer2.useNode();
            }
            Composer composerM4369constructorimpl4 = Updater.m4369constructorimpl($composer2);
            Updater.m4377setimpl(composerM4369constructorimpl4, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl(composerM4369constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl(composerM4369constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl(composerM4369constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl(composerM4369constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = (i10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i12 = ((48 >> 6) & 112) | 6;
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1505425721, "C145@6516L96,146@6625L98:TradingEngineScreen.kt#xsmo6t");
            MetricCard("الربح المحقق", money(portfolio3.optDouble("realized_pnl", 0.0d)), RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 6, 0);
            MetricCard("الربح العائم", money(portfolio3.optDouble("unrealized_pnl", 0.0d)), RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 6, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Arrangement.Horizontal horizontalM694spacedBy0680j_7 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier5 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalM694spacedBy0680j_7, Alignment.INSTANCE.getTop(), $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap5 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer2, modifier5);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i13 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function4 = constructor5;
                $composer2.createNode(function4);
            } else {
                function4 = constructor5;
                $composer2.useNode();
            }
            Composer composerM4369constructorimpl5 = Updater.m4369constructorimpl($composer2);
            Updater.m4377setimpl(composerM4369constructorimpl5, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4377setimpl(composerM4369constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4373initimpl(composerM4369constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4375reconcileimpl(composerM4369constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4377setimpl(composerM4369constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = (i13 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i15 = ((48 >> 6) & 112) | 6;
            RowScope rowScope3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1895606571, "C149@6812L97,150@6922L94:TradingEngineScreen.kt#xsmo6t");
            MetricCard("الصفقات المفتوحة", String.valueOf(portfolio3.optInt("open_count", 0)), RowScope.weight$default(rowScope3, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 6, 0);
            MetricCard("مخاطر المحفظة", money(portfolio3.optDouble("open_risk", 0.0d)), RowScope.weight$default(rowScope3, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 6, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.m3074TextNvy7gAk("الأداء", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleLarge(), $composer2, 6, 0, 131070);
            JSONObject performance3 = performance2;
            int iOptInt = performance3.optInt("total_trades", 0);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str3 = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(performance3.optDouble("win_rate", 0.0d))}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            EngineInfoCard("نتائج الصفقات المغلقة", iOptInt + " صفقة · نسبة الفوز " + str3 + "% · صافي الربح " + money(performance3.optDouble("net_pnl", 0.0d)), $composer2, 6);
            TextKt.m3074TextNvy7gAk("المراكز المفتوحة (" + positions2.length() + ")", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleLarge(), $composer2, 0, 0, 131070);
            if (positions2.length() == 0) {
                $composer2.startReplaceGroup(1203012585);
                ComposerKt.sourceInformation($composer2, "161@7532L88");
                EngineInfoCard("لا توجد مراكز مفتوحة", "سيظهر هنا أي مركز افتراضي يفتحه محرك المحاكاة.", $composer2, 54);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1203141545);
                ComposerKt.sourceInformation($composer2, "");
                int i16 = 0;
                int iMin = Math.min(positions2.length(), 12);
                while (i16 < iMin) {
                    $composer2.startReplaceGroup(1203201778);
                    ComposerKt.sourceInformation($composer2, "165@7783L325");
                    positions2 = positions2;
                    JSONObject jSONObjectOptJSONObject = positions2.optJSONObject(i16);
                    if (jSONObjectOptJSONObject == null) {
                        $composer2.endReplaceGroup();
                    } else {
                        EngineInfoCard(jSONObjectOptJSONObject.optString("symbol") + " · " + jSONObjectOptJSONObject.optString("side") + " · " + jSONObjectOptJSONObject.optString("source"), "الدخول " + jSONObjectOptJSONObject.optDouble("entry_price") + " · الوقف " + jSONObjectOptJSONObject.optDouble("stop_price") + " · الهدف " + jSONObjectOptJSONObject.optDouble("target_price") + " · الكمية " + jSONObjectOptJSONObject.optDouble("quantity"), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    i16++;
                    portfolio3 = portfolio3;
                    iMin = iMin;
                    performance3 = performance3;
                    scope = scope;
                    busy$delegate = busy$delegate;
                }
                $composer2.endReplaceGroup();
            }
            TextKt.m3074TextNvy7gAk("سلامة المحاسبة", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleLarge(), $composer2, 6, 0, 131070);
            double dOptDouble = integrity2.optDouble("cash_minus_ledger", Double.NaN);
            double dOptDouble2 = integrity2.optDouble("realized_minus_trades", Double.NaN);
            if (Math.abs(dOptDouble) <= Double.MAX_VALUE) {
                if (Math.abs(dOptDouble2) <= Double.MAX_VALUE) {
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    String str4 = String.format(Locale.US, "%.8f", Arrays.copyOf(new Object[]{Double.valueOf(dOptDouble)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                    String str5 = String.format(Locale.US, "%.8f", Arrays.copyOf(new Object[]{Double.valueOf(dOptDouble2)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                    str2 = "فرق النقد/دفتر الأستاذ: " + str4 + " · فرق الربح المحقق: " + str5;
                } else {
                    str2 = "سيتم التحقق بعد تشغيل المحرك.";
                }
            } else {
                str2 = "سيتم التحقق بعد تشغيل المحرك.";
            }
            EngineInfoCard("مطابقة السجل المالي", str2, $composer2, 6);
            TextKt.m3074TextNvy7gAk("آخر الصفقات (" + trades2.length() + ")", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleLarge(), $composer2, 0, 0, 131070);
            $composer2.startReplaceGroup(-515340620);
            ComposerKt.sourceInformation($composer2, "");
            int i17 = 0;
            int iMin2 = Math.min(trades2.length(), 8);
            while (i17 < iMin2) {
                $composer2.startReplaceGroup(1204353211);
                ComposerKt.sourceInformation($composer2, "185@8935L267");
                JSONArray trades3 = trades2;
                JSONObject jSONObjectOptJSONObject2 = trades3.optJSONObject(i17);
                if (jSONObjectOptJSONObject2 == null) {
                    $composer2.endReplaceGroup();
                } else {
                    EngineInfoCard(jSONObjectOptJSONObject2.optString("symbol") + " · " + jSONObjectOptJSONObject2.optString("side") + " · " + jSONObjectOptJSONObject2.optString(NotificationCompat.CATEGORY_STATUS), "صافي الربح: " + money(jSONObjectOptJSONObject2.optDouble("net_pnl", 0.0d)) + " · " + jSONObjectOptJSONObject2.optString("closed_at", jSONObjectOptJSONObject2.optString("opened_at")), $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                i17++;
                trades2 = trades3;
            }
            $composer2.endReplaceGroup();
            TextKt.m3074TextNvy7gAk("المحرك الأصلي يعمل داخل عملية التطبيق دون FastAPI أو Uvicorn أو خادم استدلال. تشغيله في هذه الشاشة لا يضمن بقاءه نشطاً بعد إغلاق التطبيق أو إيقاف Android للعملية.", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 6, 0, 131070);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.aiquantx.android.TradingEngineScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return TradingEngineScreenKt.TradingEngineScreen$lambda$24($changed, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JSONObject TradingEngineScreen$lambda$1(MutableState<JSONObject> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean TradingEngineScreen$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TradingEngineScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String TradingEngineScreen$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static final Unit TradingEngineScreen$lambda$23$lambda$18$lambda$11$lambda$10(CoroutineScope $scope, Context $context, MutableState $busy$delegate, MutableState $message$delegate) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TradingEngineScreenKt$TradingEngineScreen$2$1$1$1$1($context, $busy$delegate, $message$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit TradingEngineScreen$lambda$23$lambda$18$lambda$12(MutableState $busy$delegate, RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C88@3791L38:TradingEngineScreen.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1141138677, $changed, -1, "com.aiquantx.android.TradingEngineScreen.<anonymous>.<anonymous>.<anonymous> (TradingEngineScreen.kt:88)");
            }
            TextKt.m3074TextNvy7gAk(TradingEngineScreen$lambda$4($busy$delegate) ? "جارٍ..." : "تشغيل", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit TradingEngineScreen$lambda$23$lambda$18$lambda$14$lambda$13(CoroutineScope $scope, boolean $paused, MutableState $busy$delegate, MutableState $snapshot$delegate, MutableState $message$delegate) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TradingEngineScreenKt$TradingEngineScreen$2$1$3$1$1($paused, $busy$delegate, $snapshot$delegate, $message$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit TradingEngineScreen$lambda$23$lambda$18$lambda$15(boolean $paused, RowScope OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C108@4730L45:TradingEngineScreen.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1388626995, $changed, -1, "com.aiquantx.android.TradingEngineScreen.<anonymous>.<anonymous>.<anonymous> (TradingEngineScreen.kt:108)");
            }
            TextKt.m3074TextNvy7gAk($paused ? "استئناف" : "إيقاف مؤقت", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit TradingEngineScreen$lambda$23$lambda$18$lambda$17$lambda$16(CoroutineScope $scope, Context $context, MutableState $busy$delegate, MutableState $message$delegate) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TradingEngineScreenKt$TradingEngineScreen$2$1$5$1$1($context, $busy$delegate, $message$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    private static final void MetricCard(final String label, final String value, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final Modifier modifier3;
        Composer $composer2 = $composer.startRestartGroup(-983530679);
        ComposerKt.sourceInformation($composer2, "C(MetricCard)N(label,value,modifier)199@9607L260,199@9581L286:TradingEngineScreen.kt#xsmo6t");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(value) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (!$composer2.shouldExecute(($dirty2 & 147) != 146, $dirty2 & 1)) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i2 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-983530679, $dirty2, -1, "com.aiquantx.android.MetricCard (TradingEngineScreen.kt:198)");
            }
            CardKt.Card(modifier2, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-552535749, true, new Function3() { // from class: com.aiquantx.android.TradingEngineScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TradingEngineScreenKt.MetricCard$lambda$26(label, value, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer2, 54), $composer2, (($dirty2 >> 6) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.aiquantx.android.TradingEngineScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TradingEngineScreenKt.MetricCard$lambda$27(label, value, modifier3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit MetricCard$lambda$26(String $label, String $value, ColumnScope Card, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C200@9617L244:TradingEngineScreen.kt#xsmo6t");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-552535749, $changed, -1, "com.aiquantx.android.MetricCard.<anonymous> (TradingEngineScreen.kt:200)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Vertical verticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(verticalM694spacedBy0680j_4, Alignment.INSTANCE.getStart(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((54 << 3) & 112) << 6) & 896) | 6;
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
            ComposerKt.sourceInformationMarkerStart($composer, -2033970349, "C201@9758L10,201@9724L57,202@9828L10,202@9794L57:TradingEngineScreen.kt#xsmo6t");
            TextKt.m3074TextNvy7gAk($label, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 131070);
            TextKt.m3074TextNvy7gAk($value, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 0, 0, 131070);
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

    private static final String money(double value) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.2f USDT", Arrays.copyOf(new Object[]{Double.valueOf(value)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private static final void EngineInfoCard(final String title, final String body, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(711604970);
        ComposerKt.sourceInformation($composer2, "C(EngineInfoCard)N(title,body)212@10040L306,212@10035L311:TradingEngineScreen.kt#xsmo6t");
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
                ComposerKt.traceEventStart(711604970, $dirty, -1, "com.aiquantx.android.EngineInfoCard (TradingEngineScreen.kt:211)");
            }
            CardKt.Card(null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1543525816, true, new Function3() { // from class: com.aiquantx.android.TradingEngineScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TradingEngineScreenKt.EngineInfoCard$lambda$29(title, body, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer2, 54), $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.aiquantx.android.TradingEngineScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TradingEngineScreenKt.EngineInfoCard$lambda$30(title, body, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit EngineInfoCard$lambda$29(String $title, String $body, ColumnScope Card, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C213@10050L290:TradingEngineScreen.kt#xsmo6t");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1543525816, $changed, -1, "com.aiquantx.android.EngineInfoCard.<anonymous> (TradingEngineScreen.kt:213)");
            }
            Modifier modifierM824padding3ABfNKs = PaddingKt.m824padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7907constructorimpl(12));
            Arrangement.Vertical verticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7907constructorimpl(4));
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
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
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
            ComposerKt.sourceInformationMarkerStart($composer, 748915077, "C217@10240L10,217@10206L56,218@10308L10,218@10275L55:TradingEngineScreen.kt#xsmo6t");
            TextKt.m3074TextNvy7gAk($title, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 0, 0, 131070);
            TextKt.m3074TextNvy7gAk($body, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 131070);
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
}
