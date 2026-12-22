package org.apache.tvm;

import java.util.List;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes3.dex */
class LibInfo {
    native int nativeLibInit(String str);

    native int shutdown();

    native int tvmFFIDLTensorCopyFromJArray(byte[] bArr, long j);

    native int tvmFFIDLTensorCopyFromTo(long j, long j2);

    native int tvmFFIDLTensorCopyToJArray(long j, byte[] bArr);

    native int tvmFFIDLTensorGetShape(long j, List<Long> list);

    native int tvmFFIFunctionCall(long j, Base.RefTVMValue refTVMValue);

    native int tvmFFIFunctionCreateFromCallback(Function.Callback callback, Base.RefLong refLong);

    native int tvmFFIFunctionGetGlobal(String str, Base.RefLong refLong);

    native int tvmFFIFunctionListGlobalNames(List<String> list);

    native void tvmFFIFunctionPushArgBytes(byte[] bArr);

    native void tvmFFIFunctionPushArgDevice(Device device);

    native void tvmFFIFunctionPushArgDouble(double d);

    native void tvmFFIFunctionPushArgHandle(long j, int i);

    native void tvmFFIFunctionPushArgLong(long j);

    native void tvmFFIFunctionPushArgString(String str);

    native int tvmFFIFunctionSetGlobal(String str, long j, int i);

    native String tvmFFIGetLastError();

    native int tvmFFIObjectFree(long j);

    native int tvmSynchronize(int i, int i2);

    native int tvmTensorEmpty(long[] jArr, int i, int i2, int i3, int i4, int i5, Base.RefLong refLong);

    LibInfo() {
    }
}
