package org.apache.tvm;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes3.dex */
public class TVMValueHandle extends TVMValue {
    public final long value;

    public TVMValueHandle(long value) {
        this.value = value;
    }

    @Override // org.apache.tvm.TVMValue
    public long asHandle() {
        return this.value;
    }
}
