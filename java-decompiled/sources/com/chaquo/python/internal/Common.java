package com.chaquo.python.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class Common {
    public static final String ABI_COMMON = "common";
    public static final String ASSET_APP = "app";
    public static final String ASSET_BOOTSTRAP = "bootstrap";
    public static final String ASSET_BOOTSTRAP_NATIVE = "bootstrap-native";
    public static final String ASSET_BUILD_JSON = "build.json";
    public static final String ASSET_CACERT = "cacert.pem";
    public static final String ASSET_DIR = "chaquopy";
    public static final String ASSET_REQUIREMENTS = "requirements";
    public static final String ASSET_STDLIB = "stdlib";
    public static final String COMPILE_SDK_VERSION = "37.0";
    public static final String DEFAULT_PYTHON_VERSION = "3.10";
    public static final String MIN_AGP_VERSION = "7.3.0";
    public static final int MIN_SDK_VERSION = 24;
    public static final Map<String, String> PYTHON_VERSIONS = new LinkedHashMap();
    public static List<String> PYTHON_VERSIONS_SHORT;

    static {
        PYTHON_VERSIONS.put("3.10.22", "0");
        PYTHON_VERSIONS.put("3.11.17", "0");
        PYTHON_VERSIONS.put("3.12.15", "0");
        PYTHON_VERSIONS.put("3.13.16", "0");
        PYTHON_VERSIONS.put("3.14.8", "0");
        PYTHON_VERSIONS.put("3.15.0", "0");
        PYTHON_VERSIONS_SHORT = new ArrayList();
        for (String fullVersion : PYTHON_VERSIONS.keySet()) {
            PYTHON_VERSIONS_SHORT.add(fullVersion.substring(0, fullVersion.lastIndexOf(46)));
        }
    }

    public static List<String> supportedAbis(String pythonVersion) {
        if (!PYTHON_VERSIONS_SHORT.contains(pythonVersion)) {
            throw new IllegalArgumentException("Unknown Python version: '" + pythonVersion + "'");
        }
        List<String> result = new ArrayList<>();
        result.add("arm64-v8a");
        result.add("x86_64");
        if (Arrays.asList("3.8", "3.9", DEFAULT_PYTHON_VERSION, "3.11").contains(pythonVersion)) {
            result.add("armeabi-v7a");
            result.add("x86");
        }
        result.sort(null);
        return result;
    }

    public static String assetZip(String type) {
        return assetZip(type, null);
    }

    public static String assetZip(String type, String abi) {
        return abi == null ? type + ".imy" : type + "-" + abi + ".imy";
    }

    public static String osName() {
        String property = System.getProperty("os.name");
        String[] knownNames = {"linux", "mac", "windows"};
        for (String name : knownNames) {
            if (property.toLowerCase(Locale.ENGLISH).startsWith(name)) {
                return name;
            }
        }
        throw new RuntimeException("unknown os.name: " + property);
    }
}
