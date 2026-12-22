package com.aiquantx.android;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppSettingsActivity.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ComposableSingletons$AppSettingsActivityKt {
    public static final ComposableSingletons$AppSettingsActivityKt INSTANCE = new ComposableSingletons$AppSettingsActivityKt();

    /* JADX INFO: renamed from: lambda$-1630238651, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f151lambda$1630238651 = ComposableLambdaKt.composableLambdaInstance(-1630238651, false, new Function2() { // from class: com.aiquantx.android.ComposableSingletons$AppSettingsActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AppSettingsActivityKt.lambda__1630238651$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1522085202, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f150lambda$1522085202 = ComposableLambdaKt.composableLambdaInstance(-1522085202, false, new Function2() { // from class: com.aiquantx.android.ComposableSingletons$AppSettingsActivityKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AppSettingsActivityKt.lambda__1522085202$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$172649453 = ComposableLambdaKt.composableLambdaInstance(172649453, false, new Function3() { // from class: com.aiquantx.android.ComposableSingletons$AppSettingsActivityKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AppSettingsActivityKt.lambda_172649453$lambda$2((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1117343497, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f149lambda$1117343497 = ComposableLambdaKt.composableLambdaInstance(-1117343497, false, new Function3() { // from class: com.aiquantx.android.ComposableSingletons$AppSettingsActivityKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AppSettingsActivityKt.lambda__1117343497$lambda$3((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1117343497$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8366getLambda$1117343497$app() {
        return f149lambda$1117343497;
    }

    /* JADX INFO: renamed from: getLambda$-1522085202$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8367getLambda$1522085202$app() {
        return f150lambda$1522085202;
    }

    /* JADX INFO: renamed from: getLambda$-1630238651$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8368getLambda$1630238651$app() {
        return f151lambda$1630238651;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$172649453$app() {
        return lambda$172649453;
    }

    static final Unit lambda__1630238651$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C53@3260L26:AppSettingsActivity.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1630238651, $changed, -1, "com.aiquantx.android.ComposableSingletons$AppSettingsActivityKt.lambda$-1630238651.<anonymous> (AppSettingsActivity.kt:53)");
            }
            TextKt.m3074TextNvy7gAk("Telegram Bot Token", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1522085202$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C57@3665L23:AppSettingsActivity.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1522085202, $changed, -1, "com.aiquantx.android.ComposableSingletons$AppSettingsActivityKt.lambda$-1522085202.<anonymous> (AppSettingsActivity.kt:57)");
            }
            TextKt.m3074TextNvy7gAk("Private Chat ID", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_172649453$lambda$2(RowScope OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C90@6175L35:AppSettingsActivity.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(172649453, $changed, -1, "com.aiquantx.android.ComposableSingletons$AppSettingsActivityKt.lambda$172649453.<anonymous> (AppSettingsActivity.kt:90)");
            }
            TextKt.m3074TextNvy7gAk("تعطيل Telegram وحذف بياناته", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1117343497$lambda$3(RowScope TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C96@6590L14:AppSettingsActivity.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1117343497, $changed, -1, "com.aiquantx.android.ComposableSingletons$AppSettingsActivityKt.lambda$-1117343497.<anonymous> (AppSettingsActivity.kt:96)");
            }
            TextKt.m3074TextNvy7gAk("العودة", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
