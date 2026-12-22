package com.aiquantx.android;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppLockActivity.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ComposableSingletons$AppLockActivityKt {
    public static final ComposableSingletons$AppLockActivityKt INSTANCE = new ComposableSingletons$AppLockActivityKt();
    private static Function2<Composer, Integer, Unit> lambda$978483072 = ComposableLambdaKt.composableLambdaInstance(978483072, false, new Function2() { // from class: com.aiquantx.android.ComposableSingletons$AppLockActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AppLockActivityKt.lambda_978483072$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-876889637, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f148lambda$876889637 = ComposableLambdaKt.composableLambdaInstance(-876889637, false, new Function2() { // from class: com.aiquantx.android.ComposableSingletons$AppLockActivityKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AppLockActivityKt.lambda__876889637$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1131677197 = ComposableLambdaKt.composableLambdaInstance(1131677197, false, new Function3() { // from class: com.aiquantx.android.ComposableSingletons$AppLockActivityKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AppLockActivityKt.lambda_1131677197$lambda$2((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-876889637$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8365getLambda$876889637$app() {
        return f148lambda$876889637;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1131677197$app() {
        return lambda$1131677197;
    }

    public final Function2<Composer, Integer, Unit> getLambda$978483072$app() {
        return lambda$978483072;
    }

    static final Unit lambda_978483072$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C142@7398L35:AppLockActivity.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(978483072, $changed, -1, "com.aiquantx.android.ComposableSingletons$AppLockActivityKt.lambda$978483072.<anonymous> (AppLockActivity.kt:142)");
            }
            TextKt.m3074TextNvy7gAk("رمز PIN · من 6 إلى 12 رقماً", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__876889637$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C164@9028L21:AppLockActivity.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-876889637, $changed, -1, "com.aiquantx.android.ComposableSingletons$AppLockActivityKt.lambda$-876889637.<anonymous> (AppLockActivity.kt:164)");
            }
            TextKt.m3074TextNvy7gAk("تأكيد رمز PIN", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1131677197$lambda$2(RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C236@14235L58:AppLockActivity.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1131677197, $changed, -1, "com.aiquantx.android.ComposableSingletons$AppLockActivityKt.lambda$1131677197.<anonymous> (AppLockActivity.kt:236)");
            }
            TextKt.m3074TextNvy7gAk("إعدادات Telegram", null, 0L, null, 0L, null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 1572870, 0, 262078);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
