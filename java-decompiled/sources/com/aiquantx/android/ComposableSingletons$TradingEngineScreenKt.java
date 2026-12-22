package com.aiquantx.android;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TradingEngineScreen.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ComposableSingletons$TradingEngineScreenKt {
    public static final ComposableSingletons$TradingEngineScreenKt INSTANCE = new ComposableSingletons$TradingEngineScreenKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$629380508 = ComposableLambdaKt.composableLambdaInstance(629380508, false, new Function3() { // from class: com.aiquantx.android.ComposableSingletons$TradingEngineScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TradingEngineScreenKt.lambda_629380508$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$629380508$app() {
        return lambda$629380508;
    }

    static final Unit lambda_629380508$lambda$0(RowScope OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C127@5544L13:TradingEngineScreen.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(629380508, $changed, -1, "com.aiquantx.android.ComposableSingletons$TradingEngineScreenKt.lambda$629380508.<anonymous> (TradingEngineScreen.kt:127)");
            }
            TextKt.m3074TextNvy7gAk("إيقاف", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
