package com.aiquantx.android;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkRequest;
import com.chaquo.python.internal.Common;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppLockStore.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0005J\u0016\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0005J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/aiquantx/android/AppLockStore;", "", "<init>", "()V", "PREFS", "", "VERIFIER", "ALIAS", "isConfigured", "", "context", "Landroid/content/Context;", "setPin", "", "pin", "verify", "mac", Common.ASSET_APP}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class AppLockStore {
    public static final int $stable = 0;
    private static final String ALIAS = "aiquantx_app_lock_hmac_v1";
    public static final AppLockStore INSTANCE = new AppLockStore();
    private static final String PREFS = "aiqx_app_lock";
    private static final String VERIFIER = "pin_hmac";

    private AppLockStore() {
    }

    public final boolean isConfigured(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences(PREFS, 0).contains(VERIFIER);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    public final void setPin(Context context, String pin) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pin, "pin");
        int length = pin.length();
        if (6 <= length && length < 13) {
            String str = pin;
            int i = 0;
            while (true) {
                if (i >= str.length()) {
                    z2 = true;
                    break;
                } else {
                    if (!Character.isDigit(str.charAt(i))) {
                        z2 = false;
                        break;
                    }
                    i++;
                }
            }
            z = z2;
        }
        if (!z) {
            throw new IllegalArgumentException("استخدم رقماً سرياً من 6 إلى 12 أرقام.".toString());
        }
        String value = mac(pin);
        if (!context.getSharedPreferences(PREFS, 0).edit().putString(VERIFIER, value).commit()) {
            throw new IllegalStateException("تعذر حفظ قفل التطبيق.".toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0116  */
    /* JADX WARN: Code duplicated, block: B:35:0x0123  */
    /* JADX WARN: Code duplicated, block: B:37:0x0133  */
    /* JADX WARN: Code duplicated, block: B:39:0x013f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0143  */
    /* JADX WARN: Code duplicated, block: B:42:0x0147  */
    /* JADX WARN: Code duplicated, block: B:43:0x014b  */
    /* JADX WARN: Code duplicated, block: B:45:0x014e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0151  */
    /* JADX WARN: Code duplicated, block: B:49:0x0160  */
    /* JADX WARN: Code duplicated, block: B:50:0x0163  */
    public final boolean verify(Context context, String pin) {
        boolean z;
        long j;
        Object objM8382constructorimpl;
        Boolean boolValueOf;
        int i;
        long j2;
        long j3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pin, "pin");
        boolean z2 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        String string = sharedPreferences.getString(VERIFIER, null);
        if (string == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (sharedPreferences.getLong("lock_until", 0L) > jCurrentTimeMillis) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AppLockStore appLockStore = this;
            List<String> listChunked = StringsKt.chunked(string, 2);
            j = 0;
            try {
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
                Iterator<T> it = listChunked.iterator();
                while (it.hasNext()) {
                    z = z2;
                    try {
                        arrayList.add(Byte.valueOf((byte) Integer.parseInt((String) it.next(), CharsKt.checkRadix(16))));
                        z2 = z;
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM8382constructorimpl = Result.m8382constructorimpl(ResultKt.createFailure(th));
                        boolValueOf = Boolean.valueOf(z);
                        if (Result.m8388isFailureimpl(objM8382constructorimpl)) {
                            objM8382constructorimpl = boolValueOf;
                        }
                        if (((Boolean) objM8382constructorimpl).booleanValue()) {
                            sharedPreferences.edit().remove("failed_attempts").remove("lock_until").apply();
                            return true;
                        }
                        i = sharedPreferences.getInt("failed_attempts", z ? 1 : 0) + 1;
                        if (i >= 15) {
                            j2 = 1800000;
                        } else if (i >= 10) {
                            j2 = PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS;
                        } else if (i >= 5) {
                            j2 = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
                        } else {
                            j2 = j;
                        }
                        SharedPreferences.Editor editorPutInt = sharedPreferences.edit().putInt("failed_attempts", i);
                        if (j2 > j) {
                            j3 = jCurrentTimeMillis + j2;
                        } else {
                            j3 = j;
                        }
                        editorPutInt.putLong("lock_until", j3).apply();
                        return false;
                    }
                }
                z = z2;
                byte[] byteArray = CollectionsKt.toByteArray(arrayList);
                List<String> listChunked2 = StringsKt.chunked(appLockStore.mac(pin), 2);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked2, 10));
                Iterator<T> it2 = listChunked2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Byte.valueOf((byte) Integer.parseInt((String) it2.next(), CharsKt.checkRadix(16))));
                    appLockStore = appLockStore;
                }
                objM8382constructorimpl = Result.m8382constructorimpl(Boolean.valueOf(MessageDigest.isEqual(byteArray, CollectionsKt.toByteArray(arrayList2))));
            } catch (Throwable th2) {
                th = th2;
                z = z2;
            }
        } catch (Throwable th3) {
            th = th3;
            z = false;
            j = 0;
        }
        boolValueOf = Boolean.valueOf(z);
        if (Result.m8388isFailureimpl(objM8382constructorimpl)) {
            objM8382constructorimpl = boolValueOf;
        }
        if (((Boolean) objM8382constructorimpl).booleanValue()) {
            sharedPreferences.edit().remove("failed_attempts").remove("lock_until").apply();
            return true;
        }
        i = sharedPreferences.getInt("failed_attempts", z ? 1 : 0) + 1;
        if (i >= 15) {
            j2 = 1800000;
        } else if (i >= 10) {
            j2 = PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS;
        } else if (i >= 5) {
            j2 = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
        } else {
            j2 = j;
        }
        SharedPreferences.Editor editorPutInt2 = sharedPreferences.edit().putInt("failed_attempts", i);
        if (j2 > j) {
            j3 = jCurrentTimeMillis + j2;
        } else {
            j3 = j;
        }
        editorPutInt2.putLong("lock_until", j3).apply();
        return false;
    }

    private final String mac(String pin) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Key key = keyStore.getKey(ALIAS, null);
        SecretKey key2 = key instanceof SecretKey ? (SecretKey) key : null;
        if (key2 == null) {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder(ALIAS, 12).setDigests("SHA-256").setUserAuthenticationRequired(false).build());
            key2 = keyGenerator.generateKey();
        }
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(key2);
        byte[] bytes = pin.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDoFinal = mac.doFinal(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return ArraysKt.joinToString$default(bArrDoFinal, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.aiquantx.android.AppLockStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppLockStore.mac$lambda$8$lambda$7(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    static final CharSequence mac$lambda$8$lambda$7(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
