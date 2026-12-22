package com.aiquantx.storage;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsStore.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/aiquantx/storage/AppSettings;", "", "contextTokens", "", "selectedModelId", "", "keepScreenOnDuringInference", "", "diagnosticsEnabled", "<init>", "(ILjava/lang/String;ZZ)V", "getContextTokens", "()I", "getSelectedModelId", "()Ljava/lang/String;", "getKeepScreenOnDuringInference", "()Z", "getDiagnosticsEnabled", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "storage"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class AppSettings {
    private final int contextTokens;
    private final boolean diagnosticsEnabled;
    private final boolean keepScreenOnDuringInference;
    private final String selectedModelId;

    public AppSettings() {
        this(0, null, false, false, 15, null);
    }

    public static /* synthetic */ AppSettings copy$default(AppSettings appSettings, int i, String str, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = appSettings.contextTokens;
        }
        if ((i2 & 2) != 0) {
            str = appSettings.selectedModelId;
        }
        if ((i2 & 4) != 0) {
            z = appSettings.keepScreenOnDuringInference;
        }
        if ((i2 & 8) != 0) {
            z2 = appSettings.diagnosticsEnabled;
        }
        return appSettings.copy(i, str, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getContextTokens() {
        return this.contextTokens;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSelectedModelId() {
        return this.selectedModelId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getKeepScreenOnDuringInference() {
        return this.keepScreenOnDuringInference;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDiagnosticsEnabled() {
        return this.diagnosticsEnabled;
    }

    public final AppSettings copy(int contextTokens, String selectedModelId, boolean keepScreenOnDuringInference, boolean diagnosticsEnabled) {
        Intrinsics.checkNotNullParameter(selectedModelId, "selectedModelId");
        return new AppSettings(contextTokens, selectedModelId, keepScreenOnDuringInference, diagnosticsEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppSettings)) {
            return false;
        }
        AppSettings appSettings = (AppSettings) other;
        return this.contextTokens == appSettings.contextTokens && Intrinsics.areEqual(this.selectedModelId, appSettings.selectedModelId) && this.keepScreenOnDuringInference == appSettings.keepScreenOnDuringInference && this.diagnosticsEnabled == appSettings.diagnosticsEnabled;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.contextTokens) * 31) + this.selectedModelId.hashCode()) * 31) + Boolean.hashCode(this.keepScreenOnDuringInference)) * 31) + Boolean.hashCode(this.diagnosticsEnabled);
    }

    public String toString() {
        return "AppSettings(contextTokens=" + this.contextTokens + ", selectedModelId=" + this.selectedModelId + ", keepScreenOnDuringInference=" + this.keepScreenOnDuringInference + ", diagnosticsEnabled=" + this.diagnosticsEnabled + ")";
    }

    public AppSettings(int contextTokens, String selectedModelId, boolean keepScreenOnDuringInference, boolean diagnosticsEnabled) {
        Intrinsics.checkNotNullParameter(selectedModelId, "selectedModelId");
        this.contextTokens = contextTokens;
        this.selectedModelId = selectedModelId;
        this.keepScreenOnDuringInference = keepScreenOnDuringInference;
        this.diagnosticsEnabled = diagnosticsEnabled;
    }

    public /* synthetic */ AppSettings(int i, String str, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 2048 : i, (i2 & 2) != 0 ? "QWEN_3_5_2B" : str, (i2 & 4) != 0 ? true : z, (i2 & 8) != 0 ? true : z2);
    }

    public final int getContextTokens() {
        return this.contextTokens;
    }

    public final String getSelectedModelId() {
        return this.selectedModelId;
    }

    public final boolean getKeepScreenOnDuringInference() {
        return this.keepScreenOnDuringInference;
    }

    public final boolean getDiagnosticsEnabled() {
        return this.diagnosticsEnabled;
    }
}
