package org.apache.tvm;

import java.util.HashMap;
import java.util.Map;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes3.dex */
public class Device {
    static final int kDLCPU = 1;
    static final int kDLCUDA = 2;
    static final int kDLCUDAHost = 3;
    static final int kDLCUDAManaged = 13;
    static final int kDLExtDev = 12;
    static final int kDLHexagon = 16;
    static final int kDLMetal = 8;
    static final int kDLOneAPI = 14;
    static final int kDLOpenCL = 4;
    static final int kDLROCM = 10;
    static final int kDLROCMHost = 11;
    static final int kDLVPI = 9;
    static final int kDLVulkan = 7;
    static final int kDLWebGPU = 15;
    public final int deviceId;
    public final int deviceType;
    private static final Map<Integer, String> DEVICE_TYPE_TO_NAME = new HashMap();
    private static final Map<String, Integer> DEVICE_NAME_TO_TYPE = new HashMap();

    static {
        DEVICE_TYPE_TO_NAME.put(1, "cpu");
        DEVICE_TYPE_TO_NAME.put(2, "cuda");
        DEVICE_TYPE_TO_NAME.put(4, "opencl");
        DEVICE_TYPE_TO_NAME.put(7, "vulkan");
        DEVICE_TYPE_TO_NAME.put(8, "metal");
        DEVICE_TYPE_TO_NAME.put(9, "vpi");
        DEVICE_TYPE_TO_NAME.put(16, "hexagon");
        DEVICE_NAME_TO_TYPE.put("cpu", 1);
        DEVICE_NAME_TO_TYPE.put("cuda", 2);
        DEVICE_NAME_TO_TYPE.put("cl", 4);
        DEVICE_NAME_TO_TYPE.put("opencl", 4);
        DEVICE_NAME_TO_TYPE.put("vulkan", 7);
        DEVICE_NAME_TO_TYPE.put("metal", 8);
        DEVICE_NAME_TO_TYPE.put("vpi", 9);
        DEVICE_NAME_TO_TYPE.put("hexagon", 16);
    }

    public static Device cpu(int devId) {
        return new Device(1, devId);
    }

    public static Device cpu() {
        return cpu(0);
    }

    public static Device cuda(int devId) {
        return new Device(2, devId);
    }

    public static Device cuda() {
        return cuda(0);
    }

    public static Device opencl(int devId) {
        return new Device(4, devId);
    }

    public static Device opencl() {
        return opencl(0);
    }

    public static Device vulkan(int devId) {
        return new Device(7, devId);
    }

    public static Device vulkan() {
        return vulkan(0);
    }

    public static Device metal(int devId) {
        return new Device(8, devId);
    }

    public static Device metal() {
        return metal(0);
    }

    public static Device vpi(int devId) {
        return new Device(9, devId);
    }

    public static Device vpi() {
        return vpi(0);
    }

    public static Device hexagon(int devId) {
        return new Device(16, devId);
    }

    public static Device hexagon() {
        return hexagon(0);
    }

    public Device(int deviceType, int deviceId) {
        this.deviceType = deviceType;
        this.deviceId = deviceId;
    }

    public Device(String deviceType, int deviceId) {
        this(DEVICE_NAME_TO_TYPE.get(deviceType).intValue(), deviceId);
    }

    public boolean exist() {
        TVMValue ret = APIInternal.get("runtime.GetDeviceAttr").pushArg(this.deviceType).pushArg(this.deviceId).pushArg("exist").invoke();
        return ((TVMValueLong) ret).value != 0;
    }

    public long maxThreadsPerBlock() {
        TVMValue ret = APIInternal.get("runtime.GetDeviceAttr").pushArg(this.deviceType).pushArg(this.deviceId).pushArg("max_threads_per_block").invoke();
        return ((TVMValueLong) ret).value;
    }

    public long warpSize() {
        TVMValue ret = APIInternal.get("runtime.GetDeviceAttr").pushArg(this.deviceType).pushArg(this.deviceId).pushArg("warp_size").invoke();
        return ret.asLong();
    }

    public void sync() {
        Base.checkCall(Base._LIB.tvmSynchronize(this.deviceType, this.deviceId));
    }

    public int hashCode() {
        return (this.deviceType << 16) | this.deviceId;
    }

    public boolean equals(Object other) {
        if (other == null || !(other instanceof Device)) {
            return false;
        }
        Device obj = (Device) other;
        return this.deviceId == obj.deviceId && this.deviceType == obj.deviceType;
    }

    public String toString() {
        return String.format("%s(%d)", DEVICE_TYPE_TO_NAME.get(Integer.valueOf(this.deviceType)), Integer.valueOf(this.deviceId));
    }
}
