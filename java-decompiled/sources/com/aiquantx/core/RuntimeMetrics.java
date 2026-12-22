package com.aiquantx.core;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelContracts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/aiquantx/core/RuntimeMetrics;", "", "loadMillis", "", "responseMillis", "tokensPerSecond", "", "residentBytes", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Long;)V", "getLoadMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getResponseMillis", "getTokensPerSecond", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getResidentBytes", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Long;)Lcom/aiquantx/core/RuntimeMetrics;", "equals", "", "other", "hashCode", "", "toString", "", "core"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class RuntimeMetrics {
    private final Long loadMillis;
    private final Long residentBytes;
    private final Long responseMillis;
    private final Double tokensPerSecond;

    public RuntimeMetrics() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ RuntimeMetrics copy$default(RuntimeMetrics runtimeMetrics, Long l, Long l2, Double d, Long l3, int i, Object obj) {
        if ((i & 1) != 0) {
            l = runtimeMetrics.loadMillis;
        }
        if ((i & 2) != 0) {
            l2 = runtimeMetrics.responseMillis;
        }
        if ((i & 4) != 0) {
            d = runtimeMetrics.tokensPerSecond;
        }
        if ((i & 8) != 0) {
            l3 = runtimeMetrics.residentBytes;
        }
        return runtimeMetrics.copy(l, l2, d, l3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getLoadMillis() {
        return this.loadMillis;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getResponseMillis() {
        return this.responseMillis;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getTokensPerSecond() {
        return this.tokensPerSecond;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getResidentBytes() {
        return this.residentBytes;
    }

    public final RuntimeMetrics copy(Long loadMillis, Long responseMillis, Double tokensPerSecond, Long residentBytes) {
        return new RuntimeMetrics(loadMillis, responseMillis, tokensPerSecond, residentBytes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RuntimeMetrics)) {
            return false;
        }
        RuntimeMetrics runtimeMetrics = (RuntimeMetrics) other;
        return Intrinsics.areEqual(this.loadMillis, runtimeMetrics.loadMillis) && Intrinsics.areEqual(this.responseMillis, runtimeMetrics.responseMillis) && Intrinsics.areEqual((Object) this.tokensPerSecond, (Object) runtimeMetrics.tokensPerSecond) && Intrinsics.areEqual(this.residentBytes, runtimeMetrics.residentBytes);
    }

    public int hashCode() {
        return ((((((this.loadMillis == null ? 0 : this.loadMillis.hashCode()) * 31) + (this.responseMillis == null ? 0 : this.responseMillis.hashCode())) * 31) + (this.tokensPerSecond == null ? 0 : this.tokensPerSecond.hashCode())) * 31) + (this.residentBytes != null ? this.residentBytes.hashCode() : 0);
    }

    public String toString() {
        return "RuntimeMetrics(loadMillis=" + this.loadMillis + ", responseMillis=" + this.responseMillis + ", tokensPerSecond=" + this.tokensPerSecond + ", residentBytes=" + this.residentBytes + ")";
    }

    public RuntimeMetrics(Long loadMillis, Long responseMillis, Double tokensPerSecond, Long residentBytes) {
        this.loadMillis = loadMillis;
        this.responseMillis = responseMillis;
        this.tokensPerSecond = tokensPerSecond;
        this.residentBytes = residentBytes;
    }

    public /* synthetic */ RuntimeMetrics(Long l, Long l2, Double d, Long l3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : l2, (i & 4) != 0 ? null : d, (i & 8) != 0 ? null : l3);
    }

    public final Long getLoadMillis() {
        return this.loadMillis;
    }

    public final Long getResponseMillis() {
        return this.responseMillis;
    }

    public final Double getTokensPerSecond() {
        return this.tokensPerSecond;
    }

    public final Long getResidentBytes() {
        return this.residentBytes;
    }
}
