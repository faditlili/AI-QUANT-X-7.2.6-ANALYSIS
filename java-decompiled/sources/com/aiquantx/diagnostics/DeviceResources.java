package com.aiquantx.diagnostics;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceResources.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001d\u001a\u00020\tHÆ\u0003JB\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0007HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0014¨\u0006%"}, d2 = {"Lcom/aiquantx/diagnostics/DeviceResources;", "", "availableRamBytes", "", "totalRamBytes", "availableStorageBytes", "batteryPercent", "", "lowMemory", "", "<init>", "(JJJLjava/lang/Integer;Z)V", "getAvailableRamBytes", "()J", "getTotalRamBytes", "getAvailableStorageBytes", "getBatteryPercent", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLowMemory", "()Z", "ramPressure", "getRamPressure", "storagePressure", "getStoragePressure", "component1", "component2", "component3", "component4", "component5", "copy", "(JJJLjava/lang/Integer;Z)Lcom/aiquantx/diagnostics/DeviceResources;", "equals", "other", "hashCode", "toString", "", "diagnostics"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class DeviceResources {
    private final long availableRamBytes;
    private final long availableStorageBytes;
    private final Integer batteryPercent;
    private final boolean lowMemory;
    private final long totalRamBytes;

    public static /* synthetic */ DeviceResources copy$default(DeviceResources deviceResources, long j, long j2, long j3, Integer num, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = deviceResources.availableRamBytes;
        }
        long j4 = j;
        if ((i & 2) != 0) {
            j2 = deviceResources.totalRamBytes;
        }
        long j5 = j2;
        if ((i & 4) != 0) {
            j3 = deviceResources.availableStorageBytes;
        }
        return deviceResources.copy(j4, j5, j3, (i & 8) != 0 ? deviceResources.batteryPercent : num, (i & 16) != 0 ? deviceResources.lowMemory : z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getAvailableRamBytes() {
        return this.availableRamBytes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTotalRamBytes() {
        return this.totalRamBytes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getAvailableStorageBytes() {
        return this.availableStorageBytes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getBatteryPercent() {
        return this.batteryPercent;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getLowMemory() {
        return this.lowMemory;
    }

    public final DeviceResources copy(long availableRamBytes, long totalRamBytes, long availableStorageBytes, Integer batteryPercent, boolean lowMemory) {
        return new DeviceResources(availableRamBytes, totalRamBytes, availableStorageBytes, batteryPercent, lowMemory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceResources)) {
            return false;
        }
        DeviceResources deviceResources = (DeviceResources) other;
        return this.availableRamBytes == deviceResources.availableRamBytes && this.totalRamBytes == deviceResources.totalRamBytes && this.availableStorageBytes == deviceResources.availableStorageBytes && Intrinsics.areEqual(this.batteryPercent, deviceResources.batteryPercent) && this.lowMemory == deviceResources.lowMemory;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.availableRamBytes) * 31) + Long.hashCode(this.totalRamBytes)) * 31) + Long.hashCode(this.availableStorageBytes)) * 31) + (this.batteryPercent == null ? 0 : this.batteryPercent.hashCode())) * 31) + Boolean.hashCode(this.lowMemory);
    }

    public String toString() {
        return "DeviceResources(availableRamBytes=" + this.availableRamBytes + ", totalRamBytes=" + this.totalRamBytes + ", availableStorageBytes=" + this.availableStorageBytes + ", batteryPercent=" + this.batteryPercent + ", lowMemory=" + this.lowMemory + ")";
    }

    public DeviceResources(long availableRamBytes, long totalRamBytes, long availableStorageBytes, Integer batteryPercent, boolean lowMemory) {
        this.availableRamBytes = availableRamBytes;
        this.totalRamBytes = totalRamBytes;
        this.availableStorageBytes = availableStorageBytes;
        this.batteryPercent = batteryPercent;
        this.lowMemory = lowMemory;
    }

    public final long getAvailableRamBytes() {
        return this.availableRamBytes;
    }

    public final long getTotalRamBytes() {
        return this.totalRamBytes;
    }

    public final long getAvailableStorageBytes() {
        return this.availableStorageBytes;
    }

    public final Integer getBatteryPercent() {
        return this.batteryPercent;
    }

    public final boolean getLowMemory() {
        return this.lowMemory;
    }

    public final boolean getRamPressure() {
        return this.lowMemory || (this.totalRamBytes > 0 && (this.availableRamBytes * 100) / this.totalRamBytes < 12);
    }

    public final boolean getStoragePressure() {
        return this.availableStorageBytes < 1073741824;
    }
}
