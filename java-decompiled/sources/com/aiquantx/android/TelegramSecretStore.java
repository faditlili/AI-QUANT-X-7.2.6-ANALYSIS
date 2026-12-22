package com.aiquantx.android;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.diagnostics.RuntimeDiagnostics;
import com.chaquo.python.internal.Common;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TelegramSecretStore.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u001c\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/aiquantx/android/TelegramSecretStore;", "", "<init>", "()V", "PREFS", "", "VALUE", "ALIAS", "save", "", "context", "Landroid/content/Context;", "token", "chatId", "load", "Lkotlin/Pair;", "clear", "key", "Ljavax/crypto/SecretKey;", Common.ASSET_APP}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class TelegramSecretStore {
    public static final int $stable = 0;
    private static final String ALIAS = "aiquantx_telegram_aes_gcm_v1";
    public static final TelegramSecretStore INSTANCE = new TelegramSecretStore();
    private static final String PREFS = "aiqx_telegram_secure";
    private static final String VALUE = "encrypted_credentials";

    private TelegramSecretStore() {
    }

    public final void save(Context context, String token, String chatId) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        if (!new Regex("[0-9]{5,20}:[A-Za-z0-9_-]{20,}").matches(token)) {
            throw new IllegalArgumentException("صيغة Bot Token غير صحيحة.".toString());
        }
        if (!new Regex("-?[0-9]{1,24}").matches(chatId)) {
            throw new IllegalArgumentException("Chat ID غير صحيح.".toString());
        }
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, key());
        byte[] bytes = (token + "\n" + chatId).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] encrypted = cipher.doFinal(bytes);
        byte[] packed = ByteBuffer.allocate(cipher.getIV().length + 4 + encrypted.length).putInt(cipher.getIV().length).put(cipher.getIV()).put(encrypted).array();
        if (!context.getSharedPreferences(PREFS, 0).edit().putString(VALUE, Base64.encodeToString(packed, 2)).commit()) {
            throw new IllegalStateException("تعذر حفظ إعدادات Telegram.".toString());
        }
    }

    public final Pair<String, String> load(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String encoded = context.getSharedPreferences(PREFS, 0).getString(VALUE, null);
        if (encoded == null) {
            return null;
        }
        try {
            ByteBuffer packed = ByteBuffer.wrap(Base64.decode(encoded, 2));
            int ivSize = packed.getInt();
            if (!((12 <= ivSize && ivSize < 17) && packed.remaining() > ivSize)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            byte[] bArr = new byte[ivSize];
            packed.get(bArr);
            byte[] encrypted = new byte[packed.remaining()];
            packed.get(encrypted);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, key(), new GCMParameterSpec(128, bArr));
            byte[] bArrDoFinal = cipher.doFinal(encrypted);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            List parts = StringsKt.split$default((CharSequence) new String(bArrDoFinal, Charsets.UTF_8), new String[]{"\n"}, false, 2, 2, (Object) null);
            if (!(parts.size() == 2)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            return TuplesKt.to(parts.get(0), parts.get(1));
        } catch (Exception failure) {
            RuntimeDiagnostics.record("ERROR", "telegram", "credential_decryption_failed type=" + failure.getClass().getSimpleName());
            return null;
        }
    }

    public final void clear(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS, 0).edit().remove(VALUE).apply();
    }

    private final SecretKey key() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore store = KeyStore.getInstance("AndroidKeyStore");
        store.load(null);
        Key key = store.getKey(ALIAS, null);
        SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
        if (secretKey == null) {
            KeyGenerator generator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            generator.init(new KeyGenParameterSpec.Builder(ALIAS, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).setRandomizedEncryptionRequired(true).build());
            SecretKey secretKeyGenerateKey = generator.generateKey();
            Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "generateKey(...)");
            return secretKeyGenerateKey;
        }
        return secretKey;
    }
}
