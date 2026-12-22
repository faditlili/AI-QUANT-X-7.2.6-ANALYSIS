package org.apache.tvm;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes3.dex */
class NativeLibraryLoader {
    private static final String libPathInJar = "/lib/native/";
    private static File tempDir;

    /* JADX WARN: Classes with same name are omitted, all sources:
      classes13.dex
      classes3.dex
     */
    interface Action {
        void invoke(File file);
    }

    NativeLibraryLoader() {
    }

    static {
        try {
            tempDir = File.createTempFile("tvm4j", "");
            if (!tempDir.delete() || !tempDir.mkdir()) {
                throw new IOException("Couldn't create directory " + tempDir.getAbsolutePath());
            }
            if (!"Windows".equals(getUnifiedOSName())) {
                Runtime.getRuntime().addShutdownHook(new Thread() { // from class: org.apache.tvm.NativeLibraryLoader.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        for (File f : NativeLibraryLoader.tempDir.listFiles()) {
                            System.err.println("Deleting " + f.getAbsolutePath());
                            if (!f.delete()) {
                                System.err.println("[WARN] Couldn't delete temporary file " + f.getAbsolutePath());
                            }
                        }
                        System.err.println("Deleting " + NativeLibraryLoader.tempDir.getAbsolutePath());
                        if (!NativeLibraryLoader.tempDir.delete()) {
                            System.err.println("[WARN] Couldn't delete temporary directory " + NativeLibraryLoader.tempDir.getAbsolutePath());
                        }
                    }
                });
                return;
            }
            throw new RuntimeException("Windows not supported yet.");
        } catch (IOException ex) {
            System.err.println("Couldn't create temporary directory: " + ex.getMessage());
            throw new RuntimeException(ex);
        }
    }

    public static void loadLibrary(String libname) throws IOException, UnsatisfiedLinkError {
        String mappedLibname = System.mapLibraryName(libname);
        String loadLibname = mappedLibname;
        if (mappedLibname.endsWith("dylib")) {
            System.err.println("Replaced .dylib with .jnilib");
            loadLibname = mappedLibname.replace(".dylib", ".jnilib");
        }
        System.err.println("Attempting to load " + loadLibname);
        extractResourceFileToTempDir(loadLibname, new Action() { // from class: org.apache.tvm.NativeLibraryLoader.2
            @Override // org.apache.tvm.NativeLibraryLoader.Action
            public void invoke(File target) {
                System.err.println("Loading library from " + target.getPath());
                System.load(target.getPath());
            }
        });
    }

    private static String unifyOSName(String osname) {
        if (osname.startsWith("Windows")) {
            return "Windows";
        }
        return osname;
    }

    private static String getUnifiedOSName() {
        return unifyOSName(System.getProperty("os.name"));
    }

    private static File createTempFile(String name) throws IOException {
        return new File(tempDir + File.separator + name);
    }

    public static void extractResourceFileToTempDir(String filename, Action action) throws IOException {
        String libFileInJar = libPathInJar + filename;
        InputStream is = NativeLibraryLoader.class.getResourceAsStream(libFileInJar);
        if (is == null) {
            throw new UnsatisfiedLinkError("Couldn't find the resource " + filename);
        }
        System.err.println(String.format("Loading %s from %s", filename, libPathInJar));
        try {
            File tempfile = createTempFile(filename);
            OutputStream os = new FileOutputStream(tempfile);
            long savedTime = System.currentTimeMillis();
            byte[] buf = new byte[8192];
            for (int len = is.read(buf); len > 0; len = is.read(buf)) {
                os.write(buf, 0, len);
            }
            os.flush();
            FileInputStream lock = new FileInputStream(tempfile);
            os.close();
            double seconds = (System.currentTimeMillis() - savedTime) / 1000.0d;
            System.err.println(String.format("Copying took %.2f seconds.", Double.valueOf(seconds)));
            action.invoke(tempfile);
            lock.close();
        } catch (IOException io) {
            System.err.println("[ERROR] Could not create the temp file: " + io.toString());
            throw io;
        } catch (UnsatisfiedLinkError ule) {
            System.err.println("Couldn't load copied link file: " + ule.toString());
            throw ule;
        }
    }
}
