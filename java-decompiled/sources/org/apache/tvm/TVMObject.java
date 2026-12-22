package org.apache.tvm;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes3.dex */
public class TVMObject extends TVMValue {
    protected long handle;
    public final int typeIndex;

    public TVMObject(long handle, int typeIndex) {
        this.handle = handle;
        this.typeIndex = typeIndex;
    }

    @Override // org.apache.tvm.TVMValue
    public void release() {
        Base.checkCall(Base._LIB.tvmFFIObjectFree(this.handle));
        this.handle = 0L;
    }

    protected void finalize() throws Throwable {
        release();
        super.finalize();
    }
}
