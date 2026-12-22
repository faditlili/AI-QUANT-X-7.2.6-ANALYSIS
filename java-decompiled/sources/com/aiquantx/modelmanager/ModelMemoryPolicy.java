package com.aiquantx.modelmanager;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;

/* JADX INFO: compiled from: ModelMemoryPolicy.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/aiquantx/modelmanager/ModelMemoryPolicy;", "", "<init>", "()V", "FIXED_HEADROOM_BYTES", "", "MULTIPLIER_NUMERATOR", "MULTIPLIER_DENOMINATOR", "recommendedMinimumAvailableBytes", "modelFileBytes", "isLowMemory", "", "availableRamBytes", "model-manager"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ModelMemoryPolicy {
    private static final long FIXED_HEADROOM_BYTES = 536870912;
    public static final ModelMemoryPolicy INSTANCE = new ModelMemoryPolicy();
    private static final long MULTIPLIER_DENOMINATOR = 2;
    private static final long MULTIPLIER_NUMERATOR = 3;

    private ModelMemoryPolicy() {
    }

    public final long recommendedMinimumAvailableBytes(long modelFileBytes) {
        if (!(modelFileBytes > 0)) {
            throw new IllegalArgumentException("Model file size must be positive".toString());
        }
        long scaled = modelFileBytes > 3074457345618258602L ? Long.MAX_VALUE : (MULTIPLIER_NUMERATOR * modelFileBytes) / MULTIPLIER_DENOMINATOR;
        if (scaled > 9223372036317904895L) {
            return Long.MAX_VALUE;
        }
        return scaled + FIXED_HEADROOM_BYTES;
    }

    public final boolean isLowMemory(long modelFileBytes, long availableRamBytes) {
        return availableRamBytes < recommendedMinimumAvailableBytes(modelFileBytes);
    }
}
