package com.aiquantx.backup;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: BackupArchive.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\u00110\u0010J&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\tJ\u000e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000eJ\u001c\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/aiquantx/backup/BackupArchive;", "", "<init>", "()V", "MAX_ENTRIES", "", "MANIFEST_NAME", "", "MAX_MANIFEST_BYTES", "", "DEFAULT_MAX_UNCOMPRESSED_BYTES", "create", "", "output", "Ljava/io/File;", "files", "", "Lkotlin/Pair;", "extractTo", "archive", "stagingDirectory", "maxUncompressedBytes", "sha256", "file", "parseManifest", "", "bytes", "", "validateArchiveName", "raw", "backup"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class BackupArchive {
    private static final long DEFAULT_MAX_UNCOMPRESSED_BYTES = 2147483648L;
    public static final BackupArchive INSTANCE = new BackupArchive();
    private static final String MANIFEST_NAME = "META-INF/aqx-backup-manifest.v1";
    private static final int MAX_ENTRIES = 10000;
    private static final long MAX_MANIFEST_BYTES = 1048576;

    private BackupArchive() {
    }

    public final void create(File output, List<? extends Pair<? extends File, String>> files) throws Throwable {
        boolean z;
        boolean z2;
        File temp;
        Throwable th;
        Throwable th2;
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(files, "files");
        if (files.isEmpty()) {
            throw new IllegalArgumentException("Backup must contain at least one file".toString());
        }
        List<? extends Pair<? extends File, String>> $this$all$iv = files;
        if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
            Iterator it = $this$all$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                Object element$iv = it.next();
                Pair it2 = (Pair) element$iv;
                if (!(((File) it2.getFirst()).isFile() && ((File) it2.getFirst()).canRead())) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (!z) {
            throw new IllegalArgumentException("Every backup input must be a readable regular file".toString());
        }
        List<? extends Pair<? extends File, String>> $this$map$iv = files;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(INSTANCE.validateArchiveName((String) ((Pair) item$iv$iv).getSecond()));
        }
        List names = (List) destination$iv$iv;
        if (names.contains(MANIFEST_NAME)) {
            throw new IllegalArgumentException("Reserved backup manifest path".toString());
        }
        if (!(CollectionsKt.distinct(names).size() == names.size())) {
            throw new IllegalArgumentException("Duplicate archive entry names are not allowed".toString());
        }
        List<? extends Pair<? extends File, String>> $this$none$iv = files;
        if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
            Iterator it3 = $this$none$iv.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z2 = true;
                    break;
                }
                Object element$iv2 = it3.next();
                if (Intrinsics.areEqual(((File) ((Pair) element$iv2).getFirst()).getCanonicalFile(), output.getCanonicalFile())) {
                    z2 = false;
                    break;
                }
            }
        } else {
            z2 = true;
        }
        if (!z2) {
            throw new IllegalArgumentException("Output cannot be a backup input".toString());
        }
        File parentFile = output.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File parentFile2 = output.getParentFile();
        if (parentFile2 == null) {
            parentFile2 = new File(".");
        }
        File temp2 = new File(parentFile2, output.getName() + "." + UUID.randomUUID() + ".partial");
        try {
            StringBuilder $this$create_u24lambda_u249 = new StringBuilder();
            $this$create_u24lambda_u249.append("AQX-BACKUP\t1\n");
            Iterable $this$forEach$iv = CollectionsKt.getIndices(files);
            Iterator<Integer> it4 = $this$forEach$iv.iterator();
            while (it4.hasNext()) {
                try {
                    int element$iv3 = ((IntIterator) it4).nextInt();
                    Base64.Encoder encoderWithoutPadding = Base64.getUrlEncoder().withoutPadding();
                    String str = (String) names.get(element$iv3);
                    StringBuilder sb = $this$create_u24lambda_u249;
                    Charset UTF_8 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                    byte[] bytes = str.getBytes(UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    String path = encoderWithoutPadding.encodeToString(bytes);
                    $this$create_u24lambda_u249.append(path).append('\t').append(INSTANCE.sha256(files.get(element$iv3).getFirst())).append('\n');
                    $this$create_u24lambda_u249 = sb;
                } catch (Throwable th3) {
                    th = th3;
                    temp = temp2;
                    temp.delete();
                    throw th;
                }
            }
            String string = $this$create_u24lambda_u249.toString();
            Charset UTF_9 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_9, "UTF_8");
            byte[] manifest = string.getBytes(UTF_9);
            Intrinsics.checkNotNullExpressionValue(manifest, "getBytes(...)");
            OutputStream fileOutputStream = new FileOutputStream(temp2);
            try {
                ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream instanceof BufferedOutputStream ? (BufferedOutputStream) fileOutputStream : new BufferedOutputStream(fileOutputStream, 8192));
                try {
                    ZipOutputStream zip = zipOutputStream;
                    int i = 0;
                    List<? extends Pair<? extends File, String>> $this$forEachIndexed$iv = files;
                    int index$iv = 0;
                    for (Object item$iv : $this$forEachIndexed$iv) {
                        int index$iv2 = index$iv + 1;
                        if (index$iv < 0) {
                            try {
                                CollectionsKt.throwIndexOverflow();
                            } catch (Throwable th4) {
                                th = th4;
                                temp = temp2;
                                try {
                                    throw th;
                                } catch (Throwable th5) {
                                    CloseableKt.closeFinally(zipOutputStream, th);
                                    throw th5;
                                }
                            }
                        }
                        File source = (File) ((Pair) item$iv).component1();
                        zip.putNextEntry(new ZipEntry((String) names.get(index$iv)));
                        InputStream fileInputStream = new FileInputStream(source);
                        BufferedInputStream it5 = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192);
                        try {
                            temp = temp2;
                            try {
                                List names2 = names;
                                int i2 = i;
                                try {
                                    ByteStreamsKt.copyTo$default(it5, zip, 0, 2, null);
                                    try {
                                        CloseableKt.closeFinally(it5, null);
                                        zip.closeEntry();
                                        index$iv = index$iv2;
                                        temp2 = temp;
                                        names = names2;
                                        i = i2;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        throw th;
                                    }
                                } catch (Throwable th7) {
                                    th2 = th7;
                                    try {
                                        throw th2;
                                    } catch (Throwable th8) {
                                        CloseableKt.closeFinally(it5, th2);
                                        throw th8;
                                    }
                                }
                            } catch (Throwable th9) {
                                th2 = th9;
                            }
                        } catch (Throwable th10) {
                            temp = temp2;
                            th2 = th10;
                        }
                    }
                    temp = temp2;
                    zip.putNextEntry(new ZipEntry(MANIFEST_NAME));
                    zip.write(manifest);
                    zip.closeEntry();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipOutputStream, null);
                    try {
                        Files.move(temp.toPath(), output.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                    } catch (AtomicMoveNotSupportedException e) {
                        Files.move(temp.toPath(), output.toPath(), StandardCopyOption.REPLACE_EXISTING);
                    }
                    temp.delete();
                } catch (Throwable th11) {
                    temp = temp2;
                    th = th11;
                }
            } catch (Throwable th12) {
                th = th12;
                temp.delete();
                throw th;
            }
        } catch (Throwable th13) {
            th = th13;
            temp = temp2;
        }
    }

    public static /* synthetic */ List extractTo$default(BackupArchive backupArchive, File file, File file2, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = DEFAULT_MAX_UNCOMPRESSED_BYTES;
        }
        return backupArchive.extractTo(file, file2, j);
    }

    /* JADX WARN: Code duplicated, block: B:218:0x0409  */
    /* JADX WARN: Code duplicated, block: B:220:0x040e A[LOOP:2: B:219:0x040c->B:220:0x040e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Instruction removed from duplicated block: B:218:0x0409, please report this as an issue */
    public final List<File> extractTo(File archive, File stagingDirectory, long maxUncompressedBytes) throws Throwable {
        Object[] $this$forEach$iv;
        int i;
        Throwable th;
        Map<String, String> manifest;
        String str;
        Throwable th2;
        BufferedOutputStream bufferedOutputStream;
        Throwable th3;
        long totalBytes;
        boolean z;
        boolean z2;
        String str2 = MANIFEST_NAME;
        Intrinsics.checkNotNullParameter(archive, "archive");
        Intrinsics.checkNotNullParameter(stagingDirectory, "stagingDirectory");
        if (!(archive.isFile() && archive.canRead())) {
            throw new IllegalArgumentException("Backup archive is not readable".toString());
        }
        if (!(maxUncompressedBytes > 0)) {
            throw new IllegalArgumentException("Invalid extraction limit".toString());
        }
        if (stagingDirectory.exists()) {
            if (stagingDirectory.isDirectory()) {
                File[] fileArrListFiles = stagingDirectory.listFiles();
                if (fileArrListFiles == null) {
                    z2 = true;
                } else if (fileArrListFiles.length == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException("Staging directory must be empty".toString());
            }
        } else if (!stagingDirectory.mkdirs()) {
            throw new IllegalArgumentException("Could not create staging directory".toString());
        }
        File root = stagingDirectory.getCanonicalFile();
        List extracted = new ArrayList();
        Set seen = new LinkedHashSet();
        long totalBytes2 = 0;
        try {
            ZipFile zipFile = new ZipFile(archive);
            try {
                ZipFile zip = zipFile;
                ZipEntry manifestEntry = zip.getEntry(MANIFEST_NAME);
                if (manifestEntry != null) {
                    try {
                        long size = manifestEntry.getSize();
                        if (!(1 <= size && size < 1048577)) {
                            throw new IllegalArgumentException("Invalid backup manifest size".toString());
                        }
                        InputStream inputStream = zip.getInputStream(manifestEntry);
                        try {
                            InputStream input = inputStream;
                            BackupArchive backupArchive = INSTANCE;
                            Intrinsics.checkNotNull(input);
                            manifest = backupArchive.parseManifest(ByteStreamsKt.readBytes(input));
                            CloseableKt.closeFinally(inputStream, null);
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                CloseableKt.closeFinally(inputStream, th4);
                                throw th5;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                    try {
                        throw th;
                    } catch (Throwable th7) {
                        try {
                            CloseableKt.closeFinally(zipFile, th);
                            throw th7;
                        } catch (Throwable th8) {
                            failure = th8;
                            $this$forEach$iv = stagingDirectory.listFiles();
                            if ($this$forEach$iv != null) {
                                for (Object element$iv : $this$forEach$iv) {
                                    File it = (File) element$iv;
                                    Intrinsics.checkNotNull(it);
                                    FilesKt.deleteRecursively(it);
                                }
                                Unit unit = Unit.INSTANCE;
                            }
                            throw failure;
                        }
                    }
                }
                manifest = null;
                Enumeration<? extends ZipEntry> enumerationEntries = zip.entries();
                int count = 0;
                while (enumerationEntries.hasMoreElements()) {
                    try {
                        ZipEntry entry = enumerationEntries.nextElement();
                        count++;
                        if (!(count <= MAX_ENTRIES)) {
                            throw new IllegalArgumentException("Backup contains too many entries".toString());
                        }
                        BackupArchive backupArchive2 = INSTANCE;
                        String name = entry.getName();
                        enumerationEntries = enumerationEntries;
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        String name2 = backupArchive2.validateArchiveName(name);
                        if (!seen.add(name2)) {
                            throw new IllegalArgumentException(("Duplicate archive entry: " + name2).toString());
                        }
                        if (Intrinsics.areEqual(name2, str2)) {
                            str = str2;
                        } else {
                            File target = new File(root, name2).getCanonicalFile();
                            str = str2;
                            if (!target.toPath().startsWith(root.toPath())) {
                                throw new IllegalArgumentException("Archive entry escapes staging directory".toString());
                            }
                            if (entry.isDirectory()) {
                                if (!(target.isDirectory() || target.mkdirs())) {
                                    throw new IllegalArgumentException("Could not create backup directory".toString());
                                }
                            } else {
                                File it2 = target.getParentFile();
                                if (it2 != null) {
                                    if (!(it2.isDirectory() || it2.mkdirs())) {
                                        throw new IllegalArgumentException("Could not create parent directory".toString());
                                    }
                                    Unit unit2 = Unit.INSTANCE;
                                    Unit unit3 = Unit.INSTANCE;
                                }
                                InputStream inputStream2 = zip.getInputStream(entry);
                                Intrinsics.checkNotNullExpressionValue(inputStream2, "getInputStream(...)");
                                BufferedInputStream bufferedInputStream = inputStream2 instanceof BufferedInputStream ? (BufferedInputStream) inputStream2 : new BufferedInputStream(inputStream2, 8192);
                                try {
                                    BufferedInputStream input2 = bufferedInputStream;
                                    Intrinsics.checkNotNull(target);
                                    OutputStream fileOutputStream = new FileOutputStream(target);
                                    List extracted2 = extracted;
                                    try {
                                        if (fileOutputStream instanceof BufferedOutputStream) {
                                            try {
                                                bufferedOutputStream = (BufferedOutputStream) fileOutputStream;
                                            } catch (Throwable th9) {
                                                th2 = th9;
                                                try {
                                                    throw th2;
                                                } catch (Throwable th10) {
                                                    try {
                                                        CloseableKt.closeFinally(bufferedInputStream, th2);
                                                        throw th10;
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                    }
                                                }
                                            }
                                        } else {
                                            bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 8192);
                                        }
                                        try {
                                            BufferedOutputStream bufferedOutputStream2 = bufferedOutputStream;
                                            try {
                                                BufferedOutputStream output = bufferedOutputStream2;
                                                byte[] buffer = new byte[65536];
                                                while (true) {
                                                    int read = input2.read(buffer);
                                                    if (read >= 0) {
                                                        BufferedInputStream input3 = input2;
                                                        long totalBytes3 = totalBytes2;
                                                        long totalBytes4 = read;
                                                        long totalBytes5 = totalBytes3 + totalBytes4;
                                                        if (!(totalBytes5 <= maxUncompressedBytes)) {
                                                            totalBytes = totalBytes5;
                                                            throw new IllegalArgumentException("Backup exceeds extraction size limit".toString());
                                                        }
                                                        totalBytes = totalBytes5;
                                                        try {
                                                            output.write(buffer, 0, read);
                                                            input2 = input3;
                                                            totalBytes2 = totalBytes;
                                                        } catch (Throwable th12) {
                                                            th3 = th12;
                                                        }
                                                        th3 = th12;
                                                        try {
                                                            throw th3;
                                                        } catch (Throwable th13) {
                                                            try {
                                                                CloseableKt.closeFinally(bufferedOutputStream2, th3);
                                                                throw th13;
                                                            } catch (Throwable th14) {
                                                                th2 = th14;
                                                                throw th2;
                                                            }
                                                        }
                                                    }
                                                    long totalBytes6 = totalBytes2;
                                                    Unit unit4 = Unit.INSTANCE;
                                                    try {
                                                        CloseableKt.closeFinally(bufferedOutputStream2, null);
                                                        Unit unit5 = Unit.INSTANCE;
                                                        try {
                                                            CloseableKt.closeFinally(bufferedInputStream, null);
                                                            extracted2.add(target);
                                                            str2 = str;
                                                            extracted = extracted2;
                                                            totalBytes2 = totalBytes6;
                                                            break;
                                                        } catch (Throwable th15) {
                                                            th = th15;
                                                        }
                                                    } catch (Throwable th16) {
                                                        th2 = th16;
                                                        throw th2;
                                                    }
                                                }
                                            } catch (Throwable th17) {
                                                th3 = th17;
                                            }
                                        } catch (Throwable th18) {
                                            th2 = th18;
                                        }
                                    } catch (Throwable th19) {
                                        th2 = th19;
                                    }
                                } catch (Throwable th20) {
                                    th2 = th20;
                                }
                            }
                        }
                        str2 = str;
                        extracted = extracted;
                        totalBytes2 = totalBytes2;
                    } catch (Throwable th21) {
                        th = th21;
                    }
                }
                Map<String, String> map = manifest;
                List extracted3 = extracted;
                if (map != null) {
                    List $this$map$iv = extracted3;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        destination$iv$iv.add(StringsKt.replace$default(root.toPath().relativize(((File) item$iv$iv).toPath()).toString(), File.separatorChar, '/', false, 4, (Object) null));
                        $this$map$iv = $this$map$iv;
                    }
                    Set actualNames = CollectionsKt.toSet((List) destination$iv$iv);
                    if (!Intrinsics.areEqual(actualNames, map.keySet())) {
                        throw new IllegalArgumentException("Backup contents do not match manifest".toString());
                    }
                    for (Map.Entry<String, String> entry2 : map.entrySet()) {
                        String name3 = entry2.getKey();
                        String hash = entry2.getValue();
                        File file = new File(root, name3);
                        Set actualNames2 = actualNames;
                        if (!StringsKt.equals(INSTANCE.sha256(file), hash, true)) {
                            throw new IllegalArgumentException(("Backup integrity check failed: " + name3).toString());
                        }
                        actualNames = actualNames2;
                    }
                }
                Unit unit6 = Unit.INSTANCE;
                try {
                    CloseableKt.closeFinally(zipFile, null);
                    return extracted3;
                } catch (Throwable th22) {
                    failure = th22;
                    $this$forEach$iv = stagingDirectory.listFiles();
                    if ($this$forEach$iv != null) {
                        while (i < r4) {
                            File it3 = (File) element$iv;
                            Intrinsics.checkNotNull(it3);
                            FilesKt.deleteRecursively(it3);
                        }
                        Unit unit7 = Unit.INSTANCE;
                    }
                    throw failure;
                }
            } catch (Throwable th23) {
                th = th23;
            }
        } catch (Throwable th24) {
            failure = th24;
        }
    }

    public final String sha256(File file) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!file.isFile()) {
            throw new IllegalArgumentException("File does not exist".toString());
        }
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        InputStream fileInputStream = new FileInputStream(file);
        BufferedInputStream bufferedInputStream = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192);
        try {
            BufferedInputStream input = bufferedInputStream;
            byte[] buffer = new byte[65536];
            while (true) {
                int count = input.read(buffer);
                if (count < 0) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedInputStream, null);
                    byte[] bArrDigest = digest.digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.aiquantx.backup.BackupArchive$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BackupArchive.sha256$lambda$37(((Byte) obj).byteValue());
                        }
                    }, 30, (Object) null);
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

    static final CharSequence sha256$lambda$37(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final Map<String, String> parseManifest(byte[] bytes) {
        if (!(((long) bytes.length) <= MAX_MANIFEST_BYTES)) {
            throw new IllegalArgumentException("Backup manifest is too large".toString());
        }
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        List lines = SequencesKt.toList(StringsKt.lineSequence(new String(bytes, UTF_8)));
        if (!Intrinsics.areEqual(CollectionsKt.firstOrNull(lines), "AQX-BACKUP\t1")) {
            throw new IllegalArgumentException("Unsupported backup manifest".toString());
        }
        LinkedHashMap result = new LinkedHashMap();
        Iterable $this$filter$iv = CollectionsKt.drop(lines, 1);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv;
        for (Object element$iv : $this$forEach$iv) {
            String line = (String) element$iv;
            List fields = StringsKt.split$default((CharSequence) line, new char[]{'\t'}, false, 0, 6, (Object) null);
            if (!(fields.size() == 2 && new Regex("[0-9a-fA-F]{64}").matches((CharSequence) fields.get(1)))) {
                throw new IllegalArgumentException("Malformed backup manifest".toString());
            }
            try {
                byte[] bArrDecode = Base64.getUrlDecoder().decode((String) fields.get(0));
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                Charset UTF_9 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_9, "UTF_8");
                String decoded = new String(bArrDecode, UTF_9);
                String name = INSTANCE.validateArchiveName(decoded);
                if (!(!Intrinsics.areEqual(name, MANIFEST_NAME) && result.put(name, fields.get(1)) == null)) {
                    throw new IllegalArgumentException("Duplicate manifest path".toString());
                }
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Malformed manifest path");
            }
        }
        if (result.isEmpty()) {
            throw new IllegalArgumentException("Empty backup manifest".toString());
        }
        return result;
    }

    private final String validateArchiveName(String raw) {
        boolean z = true;
        if (!((StringsKt.isBlank(raw) || StringsKt.contains$default((CharSequence) raw, (char) 0, false, 2, (Object) null)) ? false : true)) {
            throw new IllegalArgumentException("Invalid archive path".toString());
        }
        String normalized = StringsKt.replace$default(raw, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null);
        if (!((StringsKt.startsWith$default((CharSequence) normalized, '/', false, 2, (Object) null) || new Regex("^[A-Za-z]:").containsMatchIn(normalized)) ? false : true)) {
            throw new IllegalArgumentException("Absolute archive paths are not allowed".toString());
        }
        Iterable parts = StringsKt.split$default((CharSequence) normalized, new char[]{'/'}, false, 0, 6, (Object) null);
        Iterable $this$none$iv = parts;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            for (Object element$iv : $this$none$iv) {
                String it = (String) element$iv;
                if (StringsKt.isBlank(it) || Intrinsics.areEqual(it, ".") || Intrinsics.areEqual(it, "..")) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            return CollectionsKt.joinToString$default(parts, "/", null, null, 0, null, null, 62, null);
        }
        throw new IllegalArgumentException("Unsafe archive path".toString());
    }
}
