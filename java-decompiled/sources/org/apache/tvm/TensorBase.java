package org.apache.tvm;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes3.dex */
public class TensorBase extends TVMValue {
    protected final long dltensorHandle;
    protected long handle;
    public final boolean isView;

    TensorBase(long handle, boolean isView) {
        this.dltensorHandle = isView ? handle : 16 + handle;
        this.handle = isView ? 0L : handle;
        this.isView = isView;
    }

    @Override // org.apache.tvm.TVMValue
    public TensorBase asTensor() {
        return this;
    }

    @Override // org.apache.tvm.TVMValue
    public void release() {
        if (this.handle != 0) {
            Base.checkCall(Base._LIB.tvmFFIObjectFree(this.handle));
            this.handle = 0L;
        }
    }

    protected void finalize() throws Throwable {
        release();
        super.finalize();
    }

    public TensorBase copyTo(TensorBase target) {
        Base.checkCall(Base._LIB.tvmFFIDLTensorCopyFromTo(this.dltensorHandle, target.dltensorHandle));
        return target;
    }
}
