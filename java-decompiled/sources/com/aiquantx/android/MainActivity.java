package com.aiquantx.android;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedCallback;
import androidx.autofill.HintConstants;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import com.aiquantx.ui.AppRootKt;
import com.chaquo.python.internal.Common;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0015J\b\u0010\u0012\u001a\u00020\u000fH\u0014J\b\u0010\u0013\u001a\u00020\u000fH\u0014J\b\u0010\u0014\u001a\u00020\u000fH\u0002J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0002J\u0018\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\b\u0010\u001d\u001a\u00020\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/aiquantx/android/MainActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "webView", "Landroid/webkit/WebView;", "qwenView", "Landroidx/compose/ui/platform/ComposeView;", "appHost", "", "pageUrl", "assetNames", "", "Lkotlin/Pair;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onDestroy", "closeQwenWorkspace", "assetResponse", "Landroid/webkit/WebResourceResponse;", HintConstants.AUTOFILL_HINT_NAME, "mime", "apiResponse", "path", "method", "logoutResponse", "blockedResponse", "NativeActions", "DashboardWebViewClient", Common.ASSET_APP}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class MainActivity extends ComponentActivity {
    public static final int $stable = 8;
    private ComposeView qwenView;
    private WebView webView;
    private final String appHost = "appassets.androidplatform.net";
    private final String pageUrl = "https://" + this.appHost + "/pro.html";
    private final Map<String, Pair<String, String>> assetNames = MapsKt.mapOf(TuplesKt.to("/pro.html", new Pair("original-dashboard/pro.html", "text/html")), TuplesKt.to("/pro/pro.css", new Pair("original-dashboard/pro.css", "text/css")), TuplesKt.to("/pro/pro_i18n.js", new Pair("original-dashboard/pro_i18n.js", "application/javascript")), TuplesKt.to("/pro/pro_core.js", new Pair("original-dashboard/pro_core.js", "application/javascript")), TuplesKt.to("/pro/pro_charts.js", new Pair("original-dashboard/pro_charts.js", "application/javascript")), TuplesKt.to("/pro/pro_overview.js", new Pair("original-dashboard/pro_overview.js", "application/javascript")), TuplesKt.to("/pro/pro_markets.js", new Pair("original-dashboard/pro_markets.js", "application/javascript")), TuplesKt.to("/pro/pro_trades.js", new Pair("original-dashboard/pro_trades.js", "application/javascript")), TuplesKt.to("/pro/pro_signals.js", new Pair("original-dashboard/pro_signals.js", "application/javascript")), TuplesKt.to("/pro/pro_tools.js", new Pair("original-dashboard/pro_tools.js", "application/javascript")), TuplesKt.to("/pro/pro_more.js", new Pair("original-dashboard/pro_more.js", "application/javascript")), TuplesKt.to("/pro/pro_boot.js", new Pair("original-dashboard/pro_boot.js", "application/javascript")));

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!AppLockSession.INSTANCE.getUnlocked()) {
            startActivity(new Intent(this, (Class<?>) AppLockActivity.class));
            finish();
            return;
        }
        getWindow().setStatusBarColor(-16777216);
        getWindow().setNavigationBarColor(-16777216);
        getWindow().getDecorView().setSystemUiVisibility(0);
        WebView webView = new WebView(this);
        webView.setBackgroundColor(-16777216);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setDatabaseEnabled(false);
        webView.getSettings().setAllowFileAccess(false);
        webView.getSettings().setAllowContentAccess(false);
        webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(false);
        webView.getSettings().setSupportMultipleWindows(false);
        webView.getSettings().setMixedContentMode(1);
        webView.getSettings().setSafeBrowsingEnabled(true);
        webView.getSettings().setSupportZoom(false);
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
        webView.addJavascriptInterface(new NativeActions(), "AIQXNative");
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new DashboardWebViewClient());
        this.webView = webView;
        FrameLayout root = new FrameLayout(this);
        WebView webView2 = this.webView;
        WebView webView3 = null;
        if (webView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView2 = null;
        }
        root.addView(webView2, new FrameLayout.LayoutParams(-1, -1));
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setVisibility(8);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1983380947, true, new Function2() { // from class: com.aiquantx.android.MainActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MainActivity.onCreate$lambda$8$lambda$7(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        this.qwenView = composeView;
        ComposeView composeView2 = this.qwenView;
        if (composeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qwenView");
            composeView2 = null;
        }
        root.addView(composeView2, new FrameLayout.LayoutParams(-1, -1));
        setContentView(root);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.aiquantx.android.MainActivity.onCreate.3
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                WebView webView4 = null;
                if (MainActivity.this.qwenView != null) {
                    ComposeView composeView3 = MainActivity.this.qwenView;
                    if (composeView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("qwenView");
                        composeView3 = null;
                    }
                    if (composeView3.getVisibility() == 0) {
                        MainActivity.this.closeQwenWorkspace();
                        return;
                    }
                }
                if (MainActivity.this.webView != null) {
                    WebView webView5 = MainActivity.this.webView;
                    if (webView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("webView");
                        webView5 = null;
                    }
                    if (webView5.canGoBack()) {
                        WebView webView6 = MainActivity.this.webView;
                        if (webView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("webView");
                        } else {
                            webView4 = webView6;
                        }
                        webView4.goBack();
                        return;
                    }
                }
                MainActivity.this.moveTaskToBack(true);
            }
        });
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 4108);
        }
        WebView webView4 = this.webView;
        if (webView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        } else {
            webView3 = webView4;
        }
        webView3.loadUrl(this.pageUrl);
        Intent engineService = new Intent(this, (Class<?>) EngineForegroundService.class);
        startForegroundService(engineService);
    }

    static final Unit onCreate$lambda$8$lambda$7(final MainActivity this$0, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C92@4705L713,82@4012L1406:MainActivity.kt#xsmo6t");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1983380947, $changed, -1, "com.aiquantx.android.MainActivity.onCreate.<anonymous>.<anonymous> (MainActivity.kt:82)");
            }
            MaterialThemeKt.MaterialTheme(ColorSchemeKt.m2271darkColorScheme_VG5OTI$default(ColorKt.Color(4292280095L), ColorKt.Color(4278190080L), 0L, 0L, 0L, ColorKt.Color(4292280095L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.Color(4278190080L), ColorKt.Color(4294375158L), ColorKt.Color(4279440147L), ColorKt.Color(4294375158L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -122916, 65535, null), null, null, ComposableLambdaKt.rememberComposableLambda(1407246207, true, new Function2() { // from class: com.aiquantx.android.MainActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivity.onCreate$lambda$8$lambda$7$lambda$6(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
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

    static final Unit onCreate$lambda$8$lambda$7$lambda$6(final MainActivity this$0, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C93@4791L609,93@4727L673:MainActivity.kt#xsmo6t");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1407246207, $changed, -1, "com.aiquantx.android.MainActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:93)");
            }
            SurfaceKt.m2931SurfaceT9BRK9s(null, null, ColorKt.Color(4278190080L), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1063026278, true, new Function2() { // from class: com.aiquantx.android.MainActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivity.onCreate$lambda$8$lambda$7$lambda$6$lambda$5(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 12583296, 123);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$8$lambda$7$lambda$6$lambda$5(final MainActivity this$0, Composer $composer, int $changed) throws Throwable {
        ComposerKt.sourceInformation($composer, "C96@4942L180,100@5169L61,102@5328L24,94@4817L561:MainActivity.kt#xsmo6t");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1063026278, $changed, -1, "com.aiquantx.android.MainActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:94)");
            }
            Function2<Composer, Integer, Unit> lambda$1633694498$app = ComposableSingletons$MainActivityKt.INSTANCE.getLambda$1633694498$app();
            ComposerKt.sourceInformationMarkerStart($composer, 633968302, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance = $composer.changedInstance(this$0);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = (Function1) new MainActivity$onCreate$2$1$1$1$1$1(this$0, null);
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, 633975447, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance2 = $composer.changedInstance(this$0);
            Object objRememberedValue2 = $composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object obj2 = (Function1) new MainActivity$onCreate$2$1$1$1$2$1(this$0, null);
                $composer.updateRememberedValue(obj2);
                objRememberedValue2 = obj2;
            }
            Function1 function2 = (Function1) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, 633980498, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance3 = $composer.changedInstance(this$0);
            Object objRememberedValue3 = $composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Object obj3 = new Function0() { // from class: com.aiquantx.android.MainActivity$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivity.onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(this.f$0);
                    }
                };
                $composer.updateRememberedValue(obj3);
                objRememberedValue3 = obj3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            AppRootKt.AppRoot(lambda$1633694498$app, function1, function2, true, (Function0) objRememberedValue3, $composer, 3078, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(MainActivity this$0) {
        this$0.closeQwenWorkspace();
        return Unit.INSTANCE;
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!AppLockSession.INSTANCE.getUnlocked() && !isFinishing()) {
            startActivity(new Intent(this, (Class<?>) AppLockActivity.class));
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        if (this.webView != null) {
            WebView webView = this.webView;
            WebView webView2 = null;
            if (webView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView = null;
            }
            webView.stopLoading();
            WebView webView3 = this.webView;
            if (webView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView3 = null;
            }
            webView3.loadUrl("about:blank");
            WebView webView4 = this.webView;
            if (webView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView4 = null;
            }
            webView4.removeJavascriptInterface("AIQXNative");
            WebView webView5 = this.webView;
            if (webView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
            } else {
                webView2 = webView5;
            }
            webView2.destroy();
        }
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeQwenWorkspace() {
        WebView webView = null;
        if (this.qwenView != null) {
            ComposeView composeView = this.qwenView;
            if (composeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qwenView");
                composeView = null;
            }
            composeView.setVisibility(8);
        }
        if (this.webView != null) {
            WebView webView2 = this.webView;
            if (webView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
            } else {
                webView = webView2;
            }
            webView.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\tH\u0007J\b\u0010\u000b\u001a\u00020\u0005H\u0007J\b\u0010\f\u001a\u00020\u0005H\u0007¨\u0006\r"}, d2 = {"Lcom/aiquantx/android/MainActivity$NativeActions;", "", "<init>", "(Lcom/aiquantx/android/MainActivity;)V", "openQwenAssistant", "", "isQwenModelLoaded", "", "getQwenModelState", "", "getQwenReviewerState", "openSettings", "exitApp", Common.ASSET_APP}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    final class NativeActions {
        public NativeActions() {
        }

        @JavascriptInterface
        public final void openQwenAssistant() {
            MainActivity mainActivity = MainActivity.this;
            final MainActivity mainActivity2 = MainActivity.this;
            mainActivity.runOnUiThread(new Runnable() { // from class: com.aiquantx.android.MainActivity$NativeActions$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.NativeActions.openQwenAssistant$lambda$0(mainActivity2);
                }
            });
        }

        static final void openQwenAssistant$lambda$0(MainActivity this$0) {
            WebView webView = this$0.webView;
            ComposeView composeView = null;
            if (webView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView = null;
            }
            webView.setVisibility(8);
            ComposeView composeView2 = this$0.qwenView;
            if (composeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qwenView");
            } else {
                composeView = composeView2;
            }
            composeView.setVisibility(0);
        }

        @JavascriptInterface
        public final boolean isQwenModelLoaded() {
            return QwenRuntimeBridge.isModelLoaded();
        }

        @JavascriptInterface
        public final String getQwenModelState() {
            return QwenRuntimeBridge.modelState();
        }

        @JavascriptInterface
        public final String getQwenReviewerState() {
            return QwenRuntimeBridge.reviewerState();
        }

        @JavascriptInterface
        public final void openSettings() {
            MainActivity mainActivity = MainActivity.this;
            final MainActivity mainActivity2 = MainActivity.this;
            mainActivity.runOnUiThread(new Runnable() { // from class: com.aiquantx.android.MainActivity$NativeActions$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity mainActivity3 = mainActivity2;
                    mainActivity3.startActivity(new Intent(mainActivity3, (Class<?>) AppSettingsActivity.class));
                }
            });
        }

        @JavascriptInterface
        public final void exitApp() {
            MainActivity mainActivity = MainActivity.this;
            final MainActivity mainActivity2 = MainActivity.this;
            mainActivity.runOnUiThread(new Runnable() { // from class: com.aiquantx.android.MainActivity$NativeActions$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    mainActivity2.moveTaskToBack(true);
                }
            });
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0010"}, d2 = {"Lcom/aiquantx/android/MainActivity$DashboardWebViewClient;", "Landroid/webkit/WebViewClient;", "<init>", "(Lcom/aiquantx/android/MainActivity;)V", "onPageFinished", "", "view", "Landroid/webkit/WebView;", "url", "", "shouldOverrideUrlLoading", "", "request", "Landroid/webkit/WebResourceRequest;", "shouldInterceptRequest", "Landroid/webkit/WebResourceResponse;", Common.ASSET_APP}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    private final class DashboardWebViewClient extends WebViewClient {
        public DashboardWebViewClient() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Uri uri;
            return request == null || (uri = request.getUrl()) == null || !Intrinsics.areEqual(uri.getScheme(), "https") || !Intrinsics.areEqual(uri.getHost(), MainActivity.this.appHost);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            Uri uri;
            if (request == null || (uri = request.getUrl()) == null) {
                return null;
            }
            if (!Intrinsics.areEqual(uri.getScheme(), "https") || !Intrinsics.areEqual(uri.getHost(), MainActivity.this.appHost)) {
                return MainActivity.this.blockedResponse();
            }
            String path = uri.getEncodedPath();
            if (path == null) {
                path = "/";
            }
            if (Intrinsics.areEqual(path, "/") || Intrinsics.areEqual(path, "/pro.html")) {
                return MainActivity.this.assetResponse("original-dashboard/pro.html", "text/html");
            }
            Pair asset = (Pair) MainActivity.this.assetNames.get(path);
            if (asset != null) {
                return MainActivity.this.assetResponse((String) asset.getFirst(), (String) asset.getSecond());
            }
            if (Intrinsics.areEqual(path, "/api/logout") || Intrinsics.areEqual(path, "/api/logout_all")) {
                return MainActivity.this.logoutResponse();
            }
            if (StringsKt.startsWith$default(path, "/api/", false, 2, (Object) null)) {
                MainActivity mainActivity = MainActivity.this;
                String str = path + (uri.getEncodedQuery() != null ? "?$it" : "");
                String method = request.getMethod();
                Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
                return mainActivity.apiResponse(str, method);
            }
            return new WebResourceResponse("text/plain", "UTF-8", 404, "Not Found", MapsKt.emptyMap(), new ByteArrayInputStream(new byte[0]));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebResourceResponse assetResponse(String name, String mime) {
        try {
            try {
                return new WebResourceResponse(mime, "UTF-8", 200, "OK", MapsKt.mapOf(TuplesKt.to("Cache-Control", "no-cache")), getAssets().open(name));
            } catch (IOException e) {
                return new WebResourceResponse("text/plain", "UTF-8", 404, "Not Found", MapsKt.emptyMap(), new ByteArrayInputStream(new byte[0]));
            }
        } catch (IOException e2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebResourceResponse apiResponse(String path, String method) {
        String body;
        try {
            JSONObject envelope = new JSONObject(PythonEngineController.INSTANCE.dashboardApiBlocking(path, method));
            int status = envelope.optInt(NotificationCompat.CATEGORY_STATUS, 500);
            Object objOpt = envelope.opt("body");
            if (objOpt == null || (body = objOpt.toString()) == null) {
                body = AbstractJsonLexerKt.NULL;
            }
            String str = 200 <= status && status < 300 ? "OK" : "API Error";
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("Cache-Control", "no-store"), TuplesKt.to("X-Content-Type-Options", "nosniff"));
            byte[] bytes = body.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return new WebResourceResponse("application/json", "UTF-8", status, str, mapMapOf, new ByteArrayInputStream(bytes));
        } catch (Exception failure) {
            JSONObject jSONObject = new JSONObject();
            String message = failure.getMessage();
            if (message == null) {
                message = "Dashboard API failed";
            }
            String body2 = jSONObject.put("error", message).toString();
            Intrinsics.checkNotNullExpressionValue(body2, "toString(...)");
            Map mapEmptyMap = MapsKt.emptyMap();
            byte[] bytes2 = body2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            return new WebResourceResponse("application/json", "UTF-8", 500, "Internal Error", mapEmptyMap, new ByteArrayInputStream(bytes2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebResourceResponse logoutResponse() {
        Map mapEmptyMap = MapsKt.emptyMap();
        byte[] bytes = "<!doctype html><meta charset=utf-8><script>if(window.AIQXNative)window.AIQXNative.exitApp();</script>".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new WebResourceResponse("text/html", "UTF-8", 200, "OK", mapEmptyMap, new ByteArrayInputStream(bytes));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebResourceResponse blockedResponse() {
        return new WebResourceResponse("text/plain", "UTF-8", 403, "Blocked", MapsKt.emptyMap(), new ByteArrayInputStream(new byte[0]));
    }
}
