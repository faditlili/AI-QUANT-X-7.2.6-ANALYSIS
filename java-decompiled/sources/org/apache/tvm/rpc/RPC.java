package org.apache.tvm.rpc;

import java.util.HashMap;
import java.util.Map;
import org.apache.tvm.Function;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes4.dex
 */
/* JADX INFO: loaded from: classes4.dex */
public class RPC {
    public static final int RPC_CODE_MISMATCH = 1045107;
    public static final int RPC_MAGIC = 1045105;
    public static final int RPC_TRACKER_MAGIC = 193137;
    public static final String TIMEOUT_ARG = "-timeout=";
    private static ThreadLocal<Map<String, Function>> apiFuncs = new ThreadLocal<Map<String, Function>>() { // from class: org.apache.tvm.rpc.RPC.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public Map<String, Function> initialValue() {
            return new HashMap();
        }
    };

    /* JADX WARN: Classes with same name are omitted, all sources:
      classes13.dex
      classes4.dex
     */
    public class TrackerCode {
        public static final int GET_PENDING_MATCHKEYS = 7;
        public static final int PUT = 3;
        public static final int SUCCESS = 0;
        public static final int UPDATE_INFO = 5;

        public TrackerCode() {
        }
    }

    static Function getApi(String name) {
        Function func = apiFuncs.get().get(name);
        if (func == null) {
            func = Function.getFunction("rpc." + name);
            if (func == null) {
                return null;
            }
            apiFuncs.get().put(name, func);
        }
        return func;
    }
}
