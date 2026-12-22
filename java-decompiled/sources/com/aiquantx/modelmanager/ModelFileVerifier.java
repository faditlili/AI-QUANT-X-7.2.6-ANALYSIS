package com.aiquantx.modelmanager;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModelFileVerifier.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/aiquantx/modelmanager/ModelFileVerifier;", "", "<init>", "()V", "verifiedFiles", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/aiquantx/modelmanager/ModelFileVerifier$VerificationStamp;", "rememberVerified", "", "file", "Ljava/io/File;", "expectedSha256", "sha256", "hex", "bytes", "", "isValidGguf", "", "matches", "VerificationStamp", "model-manager"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ModelFileVerifier {
    public static final ModelFileVerifier INSTANCE = new ModelFileVerifier();
    private static final ConcurrentHashMap<String, VerificationStamp> verifiedFiles = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: ModelFileVerifier.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/aiquantx/modelmanager/ModelFileVerifier$VerificationStamp;", "", "size", "", "modified", "sha256", "", "<init>", "(JJLjava/lang/String;)V", "getSize", "()J", "getModified", "getSha256", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "model-manager"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    private static final /* data */ class VerificationStamp {
        private final long modified;
        private final String sha256;
        private final long size;

        public static /* synthetic */ VerificationStamp copy$default(VerificationStamp verificationStamp, long j, long j2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                j = verificationStamp.size;
            }
            long j3 = j;
            if ((i & 2) != 0) {
                j2 = verificationStamp.modified;
            }
            long j4 = j2;
            if ((i & 4) != 0) {
                str = verificationStamp.sha256;
            }
            return verificationStamp.copy(j3, j4, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getModified() {
            return this.modified;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSha256() {
            return this.sha256;
        }

        public final VerificationStamp copy(long size, long modified, String sha256) {
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            return new VerificationStamp(size, modified, sha256);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerificationStamp)) {
                return false;
            }
            VerificationStamp verificationStamp = (VerificationStamp) other;
            return this.size == verificationStamp.size && this.modified == verificationStamp.modified && Intrinsics.areEqual(this.sha256, verificationStamp.sha256);
        }

        public int hashCode() {
            return (((Long.hashCode(this.size) * 31) + Long.hashCode(this.modified)) * 31) + this.sha256.hashCode();
        }

        public String toString() {
            return "VerificationStamp(size=" + this.size + ", modified=" + this.modified + ", sha256=" + this.sha256 + ")";
        }

        public VerificationStamp(long size, long modified, String sha256) {
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            this.size = size;
            this.modified = modified;
            this.sha256 = sha256;
        }

        public final long getModified() {
            return this.modified;
        }

        public final String getSha256() {
            return this.sha256;
        }

        public final long getSize() {
            return this.size;
        }
    }

    private ModelFileVerifier() {
    }

    public final void rememberVerified(File file, String expectedSha256) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(expectedSha256, "expectedSha256");
        if (file.isFile()) {
            if (!new Regex("[0-9a-fA-F]{64}").matches(expectedSha256)) {
                return;
            }
            ConcurrentHashMap<String, VerificationStamp> concurrentHashMap = verifiedFiles;
            String canonicalPath = file.getCanonicalPath();
            long length = file.length();
            long jLastModified = file.lastModified();
            String lowerCase = expectedSha256.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            concurrentHashMap.put(canonicalPath, new VerificationStamp(length, jLastModified, lowerCase));
        }
    }

    public final String sha256(File file) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!file.isFile()) {
            throw new IllegalArgumentException("Model file does not exist".toString());
        }
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        InputStream fileInputStream = new FileInputStream(file);
        BufferedInputStream bufferedInputStream = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192);
        try {
            BufferedInputStream input = bufferedInputStream;
            byte[] buffer = new byte[1048576];
            while (true) {
                int count = input.read(buffer);
                if (count < 0) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedInputStream, null);
                    byte[] bArrDigest = digest.digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    return hex(bArrDigest);
                }
                digest.update(buffer, 0, count);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedInputStream, th);
                throw th2;
            }
        }
    }

    static final CharSequence hex$lambda$2(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(it & UByte.MAX_VALUE)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String hex(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return ArraysKt.joinToString$default(bytes, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.aiquantx.modelmanager.ModelFileVerifier$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelFileVerifier.hex$lambda$2(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    public final boolean isValidGguf(File file) {
        Object objM8382constructorimpl;
        Intrinsics.checkNotNullParameter(file, "file");
        if (!file.isFile() || file.length() < 1048576) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ModelFileVerifier modelFileVerifier = this;
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileInputStream input = fileInputStream;
                byte[] magic = new byte[4];
                boolean z = input.read(magic) == 4 && Arrays.equals(magic, new byte[]{71, 71, 85, 70});
                CloseableKt.closeFinally(fileInputStream, null);
                objM8382constructorimpl = Result.m8382constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8382constructorimpl = Result.m8382constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m8388isFailureimpl(objM8382constructorimpl)) {
            objM8382constructorimpl = false;
        }
        return ((Boolean) objM8382constructorimpl).booleanValue();
    }

    public final boolean matches(File file, String expectedSha256) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(expectedSha256, "expectedSha256");
        if (!new Regex("[0-9a-fA-F]{64}").matches(expectedSha256) || !isValidGguf(file)) {
            return false;
        }
        String canonical = file.getCanonicalPath();
        String expected = expectedSha256.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(expected, "toLowerCase(...)");
        VerificationStamp stamp = verifiedFiles.get(canonical);
        if (stamp == null || stamp.getSize() != file.length() || stamp.getModified() != file.lastModified() || !Intrinsics.areEqual(stamp.getSha256(), expected)) {
            boolean matches = StringsKt.equals(sha256(file), expected, true);
            if (matches) {
                rememberVerified(file, expected);
            } else {
                verifiedFiles.remove(canonical);
            }
            return matches;
        }
        return true;
    }
}
