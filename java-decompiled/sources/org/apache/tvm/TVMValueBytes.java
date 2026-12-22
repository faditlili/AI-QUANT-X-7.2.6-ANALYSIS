package org.apache.tvm;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes3.dex */
public class TVMValueBytes extends TVMValue {
    public final byte[] value;

    public TVMValueBytes(byte[] value) {
        this.value = value;
    }

    @Override // org.apache.tvm.TVMValue
    public byte[] asBytes() {
        return this.value;
    }
}
