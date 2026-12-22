package com.aiquantx.network;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkMonitor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/aiquantx/network/NetworkState;", "", "connected", "", "transports", "", "", "<init>", "(ZLjava/util/Set;)V", "getConnected", "()Z", "getTransports", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "network"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class NetworkState {
    private final boolean connected;
    private final Set<String> transports;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NetworkState copy$default(NetworkState networkState, boolean z, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            z = networkState.connected;
        }
        if ((i & 2) != 0) {
            set = networkState.transports;
        }
        return networkState.copy(z, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getConnected() {
        return this.connected;
    }

    public final Set<String> component2() {
        return this.transports;
    }

    public final NetworkState copy(boolean connected, Set<String> transports) {
        Intrinsics.checkNotNullParameter(transports, "transports");
        return new NetworkState(connected, transports);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkState)) {
            return false;
        }
        NetworkState networkState = (NetworkState) other;
        return this.connected == networkState.connected && Intrinsics.areEqual(this.transports, networkState.transports);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.connected) * 31) + this.transports.hashCode();
    }

    public String toString() {
        return "NetworkState(connected=" + this.connected + ", transports=" + this.transports + ")";
    }

    public NetworkState(boolean connected, Set<String> transports) {
        Intrinsics.checkNotNullParameter(transports, "transports");
        this.connected = connected;
        this.transports = transports;
    }

    public final boolean getConnected() {
        return this.connected;
    }

    public final Set<String> getTransports() {
        return this.transports;
    }
}
