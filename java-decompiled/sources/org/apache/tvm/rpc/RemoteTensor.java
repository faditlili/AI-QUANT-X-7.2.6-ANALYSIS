package org.apache.tvm.rpc;

import org.apache.tvm.TVMObject;
import org.apache.tvm.TVMValueNull;
import org.apache.tvm.TensorBase;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes4.dex
 */
/* JADX INFO: loaded from: classes4.dex */
public class RemoteTensor extends TVMObject {
    public RemoteTensor(long handle, int typeIndex) {
        super(handle, typeIndex);
    }

    public RemoteTensor copyFrom(TensorBase source) {
        RPC.getApi("CopyFromLocal").call(source, this);
        return this;
    }

    public TensorBase copyTo(TensorBase destination) {
        RPC.getApi("CopyToLocal").call(this, destination);
        return destination;
    }

    public RemoteTensor copyTo(RemoteTensor destination) {
        RPC.getApi("CopyFromTo").call(this, destination, new TVMValueNull());
        return destination;
    }
}
