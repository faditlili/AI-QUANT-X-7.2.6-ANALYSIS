package org.apache.tvm;

import java.util.HashMap;
import java.util.Map;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes3.dex */
public class Module extends TVMObject {
    private static ThreadLocal<Map<String, Function>> apiFuncs = new ThreadLocal<Map<String, Function>>() { // from class: org.apache.tvm.Module.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public Map<String, Function> initialValue() {
            return new HashMap();
        }
    };
    private Function entry;
    private final String entryName;

    private static Function getApi(String name) {
        Function func = apiFuncs.get().get(name);
        if (func == null) {
            Function func2 = Function.getFunction(name);
            apiFuncs.get().put(name, func2);
            return func2;
        }
        return func;
    }

    Module(long handle) {
        super(handle, 73);
        this.entry = null;
        this.entryName = "main";
    }

    @Override // org.apache.tvm.TVMValue
    public Module asModule() {
        return this;
    }

    public Function entryFunc() {
        if (this.entry == null) {
            this.entry = getFunction("main");
        }
        return this.entry;
    }

    public Function getFunction(String str, boolean z) {
        return getApi("ffi.ModuleGetFunction").pushArg(this).pushArg(str).pushArg(z ? 1 : 0).invoke().asFunction();
    }

    public Function getFunction(String name) {
        return getFunction(name, false);
    }

    public void importModule(Module module) {
        getApi("ffi.ModuleImportModule").pushArg(this).pushArg(module).invoke();
    }

    public String typeKey() {
        return getApi("ffi.ModuleGetTypeKind").pushArg(this).invoke().asString();
    }

    public static Module load(String path, String fmt) {
        TVMValue ret = getApi("ffi.ModuleLoadFromFile").pushArg(path).pushArg(fmt).invoke();
        return ret.asModule();
    }

    public static Module load(String path) {
        return load(path, "");
    }

    public static boolean enabled(String target) {
        TVMValue ret = getApi("runtime.RuntimeEnabled").pushArg(target).invoke();
        return ret.asLong() != 0;
    }
}
