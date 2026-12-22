package com.aiquantx.diagnostics;

import android.app.ActivityManager;
import android.content.Context;
import android.os.BatteryManager;
import android.os.Environment;
import android.os.StatFs;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceResources.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/aiquantx/diagnostics/DeviceResourcesReader;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "read", "Lcom/aiquantx/diagnostics/DeviceResources;", "diagnostics"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class DeviceResourcesReader {
    private final Context context;

    public DeviceResourcesReader(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final DeviceResources read() {
        Object systemService = this.context.getSystemService((Class<Object>) ActivityManager.class);
        if (systemService == null) {
            throw new IllegalArgumentException("ActivityManager unavailable".toString());
        }
        ActivityManager activity = (ActivityManager) systemService;
        ActivityManager.MemoryInfo memory = new ActivityManager.MemoryInfo();
        activity.getMemoryInfo(memory);
        StatFs stat = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        BatteryManager batteryManager = (BatteryManager) this.context.getSystemService(BatteryManager.class);
        Integer num = null;
        if (batteryManager != null) {
            Integer numValueOf = Integer.valueOf(batteryManager.getIntProperty(4));
            int it = numValueOf.intValue();
            boolean z = false;
            if (it >= 0 && it < 101) {
                z = true;
            }
            if (z) {
                num = numValueOf;
            }
        }
        Integer battery = num;
        return new DeviceResources(memory.availMem, memory.totalMem, stat.getAvailableBytes(), battery, memory.lowMemory);
    }
}
