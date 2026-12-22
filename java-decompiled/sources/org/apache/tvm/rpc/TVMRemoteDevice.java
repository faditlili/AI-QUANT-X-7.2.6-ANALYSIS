package org.apache.tvm.rpc;

import org.apache.tvm.Function;
import org.apache.tvm.TVMObject;
import org.apache.tvm.TVMType;
import org.apache.tvm.TVMValue;
import org.apache.tvm.TVMValueNull;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes4.dex
 */
/* JADX INFO: loaded from: classes4.dex */
public class TVMRemoteDevice extends TVMObject {
    public TVMRemoteDevice(long handle, int typeIndex) {
        super(handle, typeIndex);
    }

    public boolean exist() {
        return RPC.getApi("DeviceGetAttr").call(this, "exist").asLong() != 0;
    }

    public long maxThreadsPerBlock() {
        return RPC.getApi("DeviceGetAttr").call(this, "max_threads_per_block").asLong();
    }

    public long warpSize() {
        return RPC.getApi("DeviceGetAttr").call(this, "warp_size").asLong();
    }

    public void sync() {
        RPC.getApi("DeviceSync").call(this, new TVMValueNull());
    }

    public RemoteTensor empty(long[] dimensions, TVMType dtype) {
        Function shapeConstructor = Function.getFunction("ffi.Shape");
        for (long dim : dimensions) {
            shapeConstructor.pushArg(dim);
        }
        TVMValue shape = shapeConstructor.invoke();
        try {
            return (RemoteTensor) RPC.getApi("Empty").call(shape, dtype.toString(), this, new TVMValueNull());
        } finally {
            shape.release();
        }
    }
}
