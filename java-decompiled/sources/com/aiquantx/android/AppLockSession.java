package com.aiquantx.android;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.chaquo.python.internal.Common;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppLockSession.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/aiquantx/android/AppLockSession;", "", "<init>", "()V", "PREFS", "", "KEY_UNLOCKED", "KEY_BACKGROUND_AT", "BACKGROUND_GRACE_MS", "", "value", "", "unlocked", "getUnlocked", "()Z", "restore", "", "context", "Landroid/content/Context;", "onBackground", "onForeground", "unlock", Common.ASSET_APP}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class AppLockSession {
    private static final long BACKGROUND_GRACE_MS = 1800000;
    private static final String KEY_BACKGROUND_AT = "background_at";
    private static final String KEY_UNLOCKED = "session_unlocked";
    private static final String PREFS = "aiqx_app_lock_session";
    private static volatile boolean unlocked;
    public static final AppLockSession INSTANCE = new AppLockSession();
    public static final int $stable = 8;

    private AppLockSession() {
    }

    public final boolean getUnlocked() {
        return unlocked;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    public final void restore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = context.getSharedPreferences(PREFS, 0);
        boolean valid = true;
        if (!prefs.contains(KEY_UNLOCKED)) {
            boolean legacyUnlocked = context.getSharedPreferences("aiqx_access_session", 0).getBoolean("unlocked_once", false);
            if (legacyUnlocked) {
                prefs.edit().putBoolean(KEY_UNLOCKED, true).apply();
            }
        }
        boolean wasUnlocked = prefs.getBoolean(KEY_UNLOCKED, false);
        long backgroundAt = prefs.getLong(KEY_BACKGROUND_AT, 0L);
        long elapsed = backgroundAt > 0 ? System.currentTimeMillis() - backgroundAt : 0L;
        if (!wasUnlocked) {
            valid = false;
        } else if (backgroundAt != 0) {
            if (!(0 <= elapsed && elapsed < 1800001)) {
                valid = false;
            }
        }
        unlocked = valid;
        if (!valid) {
            prefs.edit().putBoolean(KEY_UNLOCKED, false).remove(KEY_BACKGROUND_AT).apply();
        } else if (backgroundAt > 0) {
            prefs.edit().remove(KEY_BACKGROUND_AT).apply();
        }
    }

    public final void onBackground(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (unlocked) {
            context.getSharedPreferences(PREFS, 0).edit().putLong(KEY_BACKGROUND_AT, System.currentTimeMillis()).apply();
        }
    }

    public final void onForeground(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (unlocked) {
            SharedPreferences prefs = context.getSharedPreferences(PREFS, 0);
            long backgroundAt = prefs.getLong(KEY_BACKGROUND_AT, 0L);
            if (backgroundAt == 0) {
                return;
            }
            long elapsed = System.currentTimeMillis() - backgroundAt;
            if (0 <= elapsed && elapsed < 1800001) {
                prefs.edit().remove(KEY_BACKGROUND_AT).apply();
            } else {
                unlocked = false;
                prefs.edit().putBoolean(KEY_UNLOCKED, false).remove(KEY_BACKGROUND_AT).apply();
            }
        }
    }

    public final void unlock(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        unlocked = true;
        context.getSharedPreferences(PREFS, 0).edit().putBoolean(KEY_UNLOCKED, true).remove(KEY_BACKGROUND_AT).apply();
    }
}
