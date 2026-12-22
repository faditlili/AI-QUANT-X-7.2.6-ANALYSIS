package org.apache.tvm;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes3.dex */
public class TVMValueString extends TVMValue {
    public final String value;

    public TVMValueString(String value) {
        this.value = value;
    }

    @Override // org.apache.tvm.TVMValue
    public String asString() {
        return this.value;
    }
}
