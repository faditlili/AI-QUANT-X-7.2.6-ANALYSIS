package org.apache.tvm;

import java.util.HashMap;
import java.util.Map;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes3.dex */
public final class API {
    private static ThreadLocal<Map<String, Function>> apiFuncs = new ThreadLocal<Map<String, Function>>() { // from class: org.apache.tvm.API.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public Map<String, Function> initialValue() {
            return new HashMap();
        }
    };

    public static Function get(String name) {
        Function func = apiFuncs.get().get(name);
        if (func == null) {
            Function func2 = Function.getFunction(name);
            apiFuncs.get().put(name, func2);
            return func2;
        }
        return func;
    }

    private API() {
    }
}
