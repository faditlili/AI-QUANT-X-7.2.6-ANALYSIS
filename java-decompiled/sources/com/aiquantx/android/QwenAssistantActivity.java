package com.aiquantx.android;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.ui.AppRootKt;
import com.chaquo.python.internal.Common;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: QwenAssistantActivity.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014¨\u0006\t"}, d2 = {"Lcom/aiquantx/android/QwenAssistantActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "onResume", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", Common.ASSET_APP}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class QwenAssistantActivity extends ComponentActivity {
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
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-1820364331, true, new Function2() { // from class: com.aiquantx.android.QwenAssistantActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return QwenAssistantActivity.onCreate$lambda$4(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    static final Unit onCreate$lambda$4(final QwenAssistantActivity this$0, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C21@777L559,21@763L573:QwenAssistantActivity.kt#xsmo6t");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1820364331, $changed, -1, "com.aiquantx.android.QwenAssistantActivity.onCreate.<anonymous> (QwenAssistantActivity.kt:21)");
            }
            MaterialThemeKt.MaterialTheme(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1745527895, true, new Function2() { // from class: com.aiquantx.android.QwenAssistantActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QwenAssistantActivity.onCreate$lambda$4$lambda$3(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$4$lambda$3(final QwenAssistantActivity this$0, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C22@803L519,22@795L527:QwenAssistantActivity.kt#xsmo6t");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1745527895, $changed, -1, "com.aiquantx.android.QwenAssistantActivity.onCreate.<anonymous>.<anonymous> (QwenAssistantActivity.kt:22)");
            }
            SurfaceKt.m2931SurfaceT9BRK9s(null, null, 0L, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(523467374, true, new Function2() { // from class: com.aiquantx.android.QwenAssistantActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QwenAssistantActivity.onCreate$lambda$4$lambda$3$lambda$2(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 12582912, 127);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$4$lambda$3$lambda$2(QwenAssistantActivity this$0, Composer $composer, int $changed) throws Throwable {
        ComposerKt.sourceInformation($composer, "C25@942L177,29@1162L70,23@825L479:QwenAssistantActivity.kt#xsmo6t");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(523467374, $changed, -1, "com.aiquantx.android.QwenAssistantActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (QwenAssistantActivity.kt:23)");
            }
            Function2<Composer, Integer, Unit> function2M8369getLambda$609731098$app = ComposableSingletons$QwenAssistantActivityKt.INSTANCE.m8369getLambda$609731098$app();
            ComposerKt.sourceInformationMarkerStart($composer, 540977407, "CC(remember):QwenAssistantActivity.kt#9igjgp");
            boolean zChangedInstance = $composer.changedInstance(this$0);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = (Function1) new QwenAssistantActivity$onCreate$1$1$1$1$1(this$0, null);
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, 540984340, "CC(remember):QwenAssistantActivity.kt#9igjgp");
            boolean zChangedInstance2 = $composer.changedInstance(this$0);
            Object objRememberedValue2 = $composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object obj2 = (Function1) new QwenAssistantActivity$onCreate$1$1$1$2$1(this$0, null);
                $composer.updateRememberedValue(obj2);
                objRememberedValue2 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            AppRootKt.AppRoot(function2M8369getLambda$609731098$app, function1, (Function1) objRememberedValue2, true, null, $composer, 3078, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
