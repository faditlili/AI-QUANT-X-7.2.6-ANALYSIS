package com.aiquantx.ui;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.State;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.diagnostics.LocalDiagnosticsLog;
import com.aiquantx.storage.AppSettings;
import com.aiquantx.storage.SettingsStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppRoot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.aiquantx.ui.AppRootKt$AppRoot$10$2$1$2$15$1$1", f = "AppRoot.kt", i = {}, l = {474}, m = "invokeSuspend", n = {}, s = {})
final class AppRootKt$AppRoot$10$2$1$2$15$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableIntState $contextTokens$delegate;
    final /* synthetic */ LocalDiagnosticsLog $diagnostics;
    final /* synthetic */ State<AppSettings> $settings$delegate;
    final /* synthetic */ SettingsStore $settingsStore;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppRootKt$AppRoot$10$2$1$2$15$1$1(SettingsStore settingsStore, LocalDiagnosticsLog localDiagnosticsLog, MutableIntState mutableIntState, State<AppSettings> state, Continuation<? super AppRootKt$AppRoot$10$2$1$2$15$1$1> continuation) {
        super(2, continuation);
        this.$settingsStore = settingsStore;
        this.$diagnostics = localDiagnosticsLog;
        this.$contextTokens$delegate = mutableIntState;
        this.$settings$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppRootKt$AppRoot$10$2$1$2$15$1$1(this.$settingsStore, this.$diagnostics, this.$contextTokens$delegate, this.$settings$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppRootKt$AppRoot$10$2$1$2$15$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (this.$settingsStore.setContextTokens(AppRootKt.AppRoot$lambda$18(this.$contextTokens$delegate), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (AppRootKt.AppRoot$lambda$11(this.$settings$delegate).getDiagnosticsEnabled()) {
            this.$diagnostics.record(LocalDiagnosticsLog.Level.INFO, "settings", "context_tokens_updated");
        }
        return Unit.INSTANCE;
    }
}
