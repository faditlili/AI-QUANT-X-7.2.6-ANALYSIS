package com.aiquantx.android;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: QwenAssistantActivity.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ComposableSingletons$QwenAssistantActivityKt {
    public static final ComposableSingletons$QwenAssistantActivityKt INSTANCE = new ComposableSingletons$QwenAssistantActivityKt();

    /* JADX INFO: renamed from: lambda$-609731098, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f152lambda$609731098 = ComposableLambdaKt.composableLambdaInstance(-609731098, false, new Function2() { // from class: com.aiquantx.android.ComposableSingletons$QwenAssistantActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$QwenAssistantActivityKt.lambda__609731098$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-609731098$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8369getLambda$609731098$app() {
        return f152lambda$609731098;
    }

    static final Unit lambda__609731098$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C24@875L21:QwenAssistantActivity.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-609731098, $changed, -1, "com.aiquantx.android.ComposableSingletons$QwenAssistantActivityKt.lambda$-609731098.<anonymous> (QwenAssistantActivity.kt:24)");
            }
            TradingEngineScreenKt.TradingEngineScreen($composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
