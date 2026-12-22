package org.apache.tvm.rpc;

import org.apache.tvm.Function;
import org.apache.tvm.TVMValue;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes4.dex
 */
/* JADX INFO: loaded from: classes4.dex */
public class Client {
    public static RPCSession connect(String url, int port, String key) {
        Function doConnect = RPC.getApi("Connect");
        if (doConnect == null) {
            throw new RuntimeException("Please compile with TVM_USE_RPC=1");
        }
        TVMValue sess = doConnect.pushArg(url).pushArg(port).pushArg(key).invoke();
        return new RPCSession(sess.asModule());
    }

    public static RPCSession connect(String url, int port) {
        return connect(url, port, "");
    }
}
