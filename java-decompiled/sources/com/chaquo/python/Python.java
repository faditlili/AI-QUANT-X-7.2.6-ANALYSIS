package com.chaquo.python;

import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
public class Python {
    private static boolean failed;
    private static Python instance = new Python();
    private static Platform platform;

    private native long getModuleNative(String str);

    private static native void startNative(Platform platform2, String str);

    public static class Platform {
        public String getPath() {
            return null;
        }

        public void onStart(Python py) {
        }
    }

    public static synchronized Python getInstance() {
        if (!isStarted()) {
            start(new GenericPlatform());
        }
        return instance;
    }

    public static synchronized void start(Platform platform2) {
        if (isStarted()) {
            throw new IllegalStateException("Python already started");
        }
        if (failed) {
            throw new IllegalStateException("Python startup previously failed, and cannot be retried");
        }
        try {
            startNative(platform2, platform2.getPath());
            platform2.onStart(instance);
            platform = platform2;
        } catch (Throwable e) {
            failed = true;
            throw e;
        }
    }

    public static synchronized Platform getPlatform() {
        return platform;
    }

    public static synchronized boolean isStarted() {
        return platform != null;
    }

    private Python() {
    }

    public PyObject getModule(String name) {
        return (PyObject) Objects.requireNonNull(PyObject.getInstance(getModuleNative(name)));
    }

    public PyObject getBuiltins() {
        return getModule("builtins");
    }
}
