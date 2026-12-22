package org.apache.tvm;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes3.dex */
public class TVMValueDouble extends TVMValue {
    public final double value;

    public TVMValueDouble(double value) {
        this.value = value;
    }

    @Override // org.apache.tvm.TVMValue
    public double asDouble() {
        return this.value;
    }
}
