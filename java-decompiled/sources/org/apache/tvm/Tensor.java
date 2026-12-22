package org.apache.tvm;

import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes3.dex */
public class Tensor extends TensorBase {
    private final Device device;
    private final TVMType dtype;

    Tensor(long handle, boolean isView, TVMType dtype, Device dev) {
        super(handle, isView);
        this.dtype = dtype;
        this.device = dev;
    }

    public void copyFrom(double[] sourceArray) {
        checkCopySize(sourceArray.length);
        if (this.dtype.typeCode != 2 || this.dtype.bits != 64) {
            throw new IllegalArgumentException("Cannot set double[] for " + this.dtype.toString() + " array");
        }
        byte[] nativeArr = new byte[sourceArray.length * this.dtype.numOfBytes];
        for (int i = 0; i < sourceArray.length; i++) {
            wrapBytes(nativeArr, this.dtype.numOfBytes * i, this.dtype.numOfBytes).putDouble(sourceArray[i]);
        }
        Base.checkCall(Base._LIB.tvmFFIDLTensorCopyFromJArray(nativeArr, this.dltensorHandle));
    }

    public void copyFrom(float[] sourceArray) {
        checkCopySize(sourceArray.length);
        if (this.dtype.typeCode != 2 || this.dtype.bits != 32) {
            throw new IllegalArgumentException("Cannot set float[] for " + this.dtype.toString() + " array");
        }
        byte[] nativeArr = new byte[sourceArray.length * this.dtype.numOfBytes];
        for (int i = 0; i < sourceArray.length; i++) {
            wrapBytes(nativeArr, this.dtype.numOfBytes * i, this.dtype.numOfBytes).putFloat(sourceArray[i]);
        }
        Base.checkCall(Base._LIB.tvmFFIDLTensorCopyFromJArray(nativeArr, this.dltensorHandle));
    }

    public void copyFrom(long[] sourceArray) {
        checkCopySize(sourceArray.length);
        if (this.dtype.typeCode != 0 || this.dtype.bits != 64) {
            throw new IllegalArgumentException("Cannot set long[] for " + this.dtype.toString() + " array");
        }
        byte[] nativeArr = new byte[sourceArray.length * this.dtype.numOfBytes];
        for (int i = 0; i < sourceArray.length; i++) {
            wrapBytes(nativeArr, this.dtype.numOfBytes * i, this.dtype.numOfBytes).putLong(sourceArray[i]);
        }
        Base.checkCall(Base._LIB.tvmFFIDLTensorCopyFromJArray(nativeArr, this.dltensorHandle));
    }

    public void copyFrom(int[] sourceArray) {
        checkCopySize(sourceArray.length);
        if (this.dtype.typeCode != 0 || this.dtype.bits != 32) {
            throw new IllegalArgumentException("Cannot set int[] for " + this.dtype.toString() + " array");
        }
        byte[] nativeArr = new byte[sourceArray.length * this.dtype.numOfBytes];
        for (int i = 0; i < sourceArray.length; i++) {
            wrapBytes(nativeArr, this.dtype.numOfBytes * i, this.dtype.numOfBytes).putInt(sourceArray[i]);
        }
        Base.checkCall(Base._LIB.tvmFFIDLTensorCopyFromJArray(nativeArr, this.dltensorHandle));
    }

    public void copyFrom(short[] sourceArray) {
        checkCopySize(sourceArray.length);
        if (this.dtype.typeCode != 0 || this.dtype.bits != 16) {
            throw new IllegalArgumentException("Cannot set short[] for " + this.dtype.toString() + " array");
        }
        byte[] nativeArr = new byte[sourceArray.length * this.dtype.numOfBytes];
        for (int i = 0; i < sourceArray.length; i++) {
            wrapBytes(nativeArr, this.dtype.numOfBytes * i, this.dtype.numOfBytes).putShort(sourceArray[i]);
        }
        Base.checkCall(Base._LIB.tvmFFIDLTensorCopyFromJArray(nativeArr, this.dltensorHandle));
    }

    public void copyFrom(byte[] sourceArray) {
        checkCopySize(sourceArray.length);
        if (this.dtype.typeCode != 0 || this.dtype.bits != 8) {
            throw new IllegalArgumentException("Cannot set byte[] for " + this.dtype.toString() + " array");
        }
        copyFromRaw(sourceArray);
    }

    public void copyFrom(char[] sourceArray) {
        checkCopySize(sourceArray.length);
        if (this.dtype.typeCode != 1 || this.dtype.bits != 16) {
            throw new IllegalArgumentException("Cannot set char[] for " + this.dtype.toString() + " array");
        }
        byte[] nativeArr = new byte[sourceArray.length * this.dtype.numOfBytes];
        for (int i = 0; i < sourceArray.length; i++) {
            wrapBytes(nativeArr, this.dtype.numOfBytes * i, this.dtype.numOfBytes).putChar(sourceArray[i]);
        }
        Base.checkCall(Base._LIB.tvmFFIDLTensorCopyFromJArray(nativeArr, this.dltensorHandle));
    }

    private void checkCopySize(int sourceLength) {
        long arrSize = size();
        if (arrSize != sourceLength) {
            throw new IllegalArgumentException(String.format("Array shape size not match: %d v.s. %d", Integer.valueOf(sourceLength), Long.valueOf(size())));
        }
    }

    public void copyFromRaw(byte[] sourceArray) {
        Base.checkCall(Base._LIB.tvmFFIDLTensorCopyFromJArray(sourceArray, this.dltensorHandle));
    }

    public long[] shape() {
        List<Long> data = new ArrayList<>();
        Base.checkCall(Base._LIB.tvmFFIDLTensorGetShape(this.dltensorHandle, data));
        long[] shapeArr = new long[data.size()];
        for (int i = 0; i < shapeArr.length; i++) {
            shapeArr[i] = data.get(i).longValue();
        }
        return shapeArr;
    }

    public long size() {
        long product = 1;
        long[] shapeArr = shape();
        for (long j : shapeArr) {
            product *= j;
        }
        return product;
    }

    public double[] asDoubleArray() {
        if (this.dtype.typeCode != 2 || this.dtype.bits != 64) {
            throw new IllegalArgumentException("Cannot set convert to double[] for " + this.dtype.toString() + " array");
        }
        byte[][] units = groupInternalBytes();
        double[] array = new double[units.length];
        for (int i = 0; i < units.length; i++) {
            array[i] = wrapBytes(units[i]).getDouble();
        }
        return array;
    }

    public float[] asFloatArray() {
        if (this.dtype.typeCode != 2 || this.dtype.bits != 32) {
            throw new IllegalArgumentException("Cannot set convert to float[] for " + this.dtype.toString() + " array");
        }
        byte[][] units = groupInternalBytes();
        float[] array = new float[units.length];
        for (int i = 0; i < units.length; i++) {
            array[i] = wrapBytes(units[i]).getFloat();
        }
        return array;
    }

    public long[] asLongArray() {
        if (this.dtype.typeCode != 0 || this.dtype.bits != 64) {
            throw new IllegalArgumentException("Cannot set convert to long[] for " + this.dtype.toString() + " array");
        }
        byte[][] units = groupInternalBytes();
        long[] array = new long[units.length];
        for (int i = 0; i < units.length; i++) {
            array[i] = wrapBytes(units[i]).getLong();
        }
        return array;
    }

    public int[] asIntArray() {
        if (this.dtype.typeCode != 0 || this.dtype.bits != 32) {
            throw new IllegalArgumentException("Cannot set convert to int[] for " + this.dtype.toString() + " array");
        }
        byte[][] units = groupInternalBytes();
        int[] array = new int[units.length];
        for (int i = 0; i < units.length; i++) {
            array[i] = wrapBytes(units[i]).getInt();
        }
        return array;
    }

    public short[] asShortArray() {
        if (this.dtype.typeCode != 0 || this.dtype.bits != 16) {
            throw new IllegalArgumentException("Cannot set convert to short[] for " + this.dtype.toString() + " array");
        }
        byte[][] units = groupInternalBytes();
        short[] array = new short[units.length];
        for (int i = 0; i < units.length; i++) {
            array[i] = wrapBytes(units[i]).getShort();
        }
        return array;
    }

    public char[] asCharArray() {
        if (this.dtype.typeCode != 1 || this.dtype.bits != 16) {
            throw new IllegalArgumentException("Cannot set convert to char[] for " + this.dtype.toString() + " array");
        }
        byte[][] units = groupInternalBytes();
        char[] array = new char[units.length];
        for (int i = 0; i < units.length; i++) {
            array[i] = wrapBytes(units[i]).getChar();
        }
        return array;
    }

    public byte[] asByteArray() {
        if (this.dtype.typeCode != 0 || this.dtype.bits != 8) {
            throw new IllegalArgumentException("Cannot set convert to byte[] for " + this.dtype.toString() + " array");
        }
        return internal();
    }

    public byte[] internal() {
        Tensor tmp = empty(shape(), this.dtype);
        copyTo(tmp);
        int arrLength = this.dtype.numOfBytes * ((int) size());
        byte[] arr = new byte[arrLength];
        Base.checkCall(Base._LIB.tvmFFIDLTensorCopyToJArray(this.dltensorHandle, arr));
        return arr;
    }

    private byte[][] groupInternalBytes() {
        byte[] raw = internal();
        int unitSize = this.dtype.numOfBytes;
        if (raw.length <= 0 || raw.length % unitSize != 0) {
            throw new IllegalArgumentException(String.format("%s size %d cannot divide byte array size %d", this.dtype.toString(), Integer.valueOf(unitSize), Integer.valueOf(raw.length)));
        }
        int numOfUnits = raw.length / unitSize;
        byte[][] units = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, numOfUnits, unitSize);
        for (int i = 0; i < numOfUnits; i++) {
            System.arraycopy(raw, i * unitSize, units[i], 0, unitSize);
        }
        return units;
    }

    public Device device() {
        return this.device;
    }

    public static Tensor empty(long[] shape, TVMType dtype, Device dev) {
        Base.RefLong refHandle = new Base.RefLong();
        Base.checkCall(Base._LIB.tvmTensorEmpty(shape, dtype.typeCode, dtype.bits, dtype.lanes, dev.deviceType, dev.deviceId, refHandle));
        return new Tensor(refHandle.value, false, dtype, dev);
    }

    public static Tensor empty(long[] shape, TVMType dtype) {
        return empty(shape, dtype, Device.cpu(0));
    }

    public static Tensor empty(long[] shape) {
        return empty(shape, new TVMType("float32", 1), Device.cpu(0));
    }

    public static Tensor empty(long[] shape, Device dev) {
        return empty(shape, new TVMType("float32", 1), dev);
    }

    private static ByteBuffer wrapBytes(byte[] bytes) {
        ByteBuffer bb = ByteBuffer.wrap(bytes);
        bb.order(ByteOrder.LITTLE_ENDIAN);
        return bb;
    }

    private static ByteBuffer wrapBytes(byte[] bytes, int offset, int length) {
        ByteBuffer bb = ByteBuffer.wrap(bytes, offset, length);
        bb.order(ByteOrder.LITTLE_ENDIAN);
        return bb;
    }
}
