package org.apache.tvm;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes3.dex */
final class Base {
    public static final LibInfo _LIB = new LibInfo();

    /* JADX WARN: Classes with same name are omitted, all sources:
      classes13.dex
      classes3.dex
     */
    public static class RefLong {
        public final long value;

        public RefLong(long value) {
            this.value = value;
        }

        public RefLong() {
            this(0L);
        }
    }

    /* JADX WARN: Classes with same name are omitted, all sources:
      classes13.dex
      classes3.dex
     */
    public static class RefTVMValue {
        public final TVMValue value;

        public RefTVMValue(TVMValue value) {
            this.value = value;
        }

        public RefTVMValue() {
            this(null);
        }
    }

    static {
        try {
            try {
                tryLoadLibraryOS("tvm4j");
            } catch (UnsatisfiedLinkError e) {
                System.err.println("[WARN] TVM native library not found in path. Copying native library from the archive. Consider installing the library somewhere in the path (for Windows: PATH, for Linux: LD_LIBRARY_PATH), or specifying by Java cmd option -Djava.library.path=[lib path].");
                NativeLibraryLoader.loadLibrary("tvm4j");
            }
        } catch (Throwable e2) {
            System.err.println("[WARN] Couldn't find native library tvm4j.");
            e2.printStackTrace();
            System.err.println("Try to load tvm4j (runtime packed version) ...");
            try {
                System.loadLibrary("tvm4j_runtime_packed");
            } catch (UnsatisfiedLinkError errFull) {
                System.err.println("[ERROR] Couldn't find native library tvm4j_runtime_packed.");
                throw new RuntimeException(errFull);
            }
        }
        System.err.println("libtvm4j loads successfully.");
        _LIB.nativeLibInit(null);
        Runtime.getRuntime().addShutdownHook(new Thread() { // from class: org.apache.tvm.Base.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Base._LIB.shutdown();
            }
        });
    }

    private static void tryLoadLibraryOS(String libname) throws UnsatisfiedLinkError {
        try {
            System.err.println(String.format("Try loading %s from native path.", libname));
            System.loadLibrary(libname);
        } catch (UnsatisfiedLinkError e) {
            String os = System.getProperty("os.name");
            if (os.startsWith("Linux")) {
                tryLoadLibraryXPU(libname, "linux-x86_64");
            } else {
                if (os.startsWith("Mac")) {
                    tryLoadLibraryXPU(libname, "osx-x86_64");
                    return;
                }
                throw new UnsatisfiedLinkError("Windows not supported currently");
            }
        }
    }

    private static void tryLoadLibraryXPU(String libname, String arch) throws UnsatisfiedLinkError {
        System.err.println(String.format("Try loading %s-%s from native path.", libname, arch));
        System.loadLibrary(String.format("%s-%s", libname, arch));
    }

    public static void checkCall(int ret) throws TVMError {
        if (ret != 0) {
            throw new TVMError(_LIB.tvmFFIGetLastError());
        }
    }

    /* JADX WARN: Classes with same name are omitted, all sources:
      classes13.dex
      classes3.dex
     */
    static class TVMError extends RuntimeException {
        public TVMError(String err) {
            super(err);
        }
    }

    private Base() {
    }
}
