package org.apache.tvm.rpc;

import androidx.collection.SieveCacheKt;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.apache.tvm.Device;
import org.apache.tvm.Function;
import org.apache.tvm.Module;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes4.dex
 */
/* JADX INFO: loaded from: classes4.dex */
public class RPCSession {
    private final Map<String, Function> remoteFuncs = new HashMap();
    private final Module session;

    RPCSession(Module sess) {
        this.session = sess;
    }

    public Function getFunction(String name) {
        return this.session.getFunction(name);
    }

    public TVMRemoteDevice device(String devType, int devId) {
        Device dev = new Device(devType, devId);
        return device(dev.deviceType, devId);
    }

    public TVMRemoteDevice device(String devType) {
        return device(devType, 0);
    }

    public TVMRemoteDevice device(int devType, int devId) {
        return (TVMRemoteDevice) RPC.getApi("RemoteDevice").call(this.session, new Device(devType, devId));
    }

    public TVMRemoteDevice device(int devType) {
        return device(devType, 0);
    }

    public TVMRemoteDevice cpu(int devId) {
        return device("cpu", devId);
    }

    public TVMRemoteDevice cpu() {
        return cpu(0);
    }

    public TVMRemoteDevice cuda(int devId) {
        return device("cuda", devId);
    }

    public TVMRemoteDevice cuda() {
        return cuda(0);
    }

    public TVMRemoteDevice cl(int devId) {
        return device("opencl", devId);
    }

    public TVMRemoteDevice cl() {
        return cl(0);
    }

    public TVMRemoteDevice vulkan(int devId) {
        return device("vulkan", devId);
    }

    public TVMRemoteDevice vulkan() {
        return vulkan(0);
    }

    public TVMRemoteDevice metal(int devId) {
        return device("metal", devId);
    }

    public TVMRemoteDevice metal() {
        return metal(0);
    }

    public void upload(byte[] data, String target) {
        if (target == null) {
            throw new IllegalArgumentException("Please specify the upload target");
        }
        Function remoteFunc = this.remoteFuncs.get("upload");
        if (remoteFunc == null) {
            remoteFunc = getFunction("tvm.rpc.server.upload");
            this.remoteFuncs.put("upload", remoteFunc);
        }
        remoteFunc.pushArg(target).pushArg(data).invoke();
    }

    public void upload(File data, String target) throws IOException {
        byte[] blob = getBytesFromFile(data);
        upload(blob, target);
    }

    public void upload(File data) throws IOException {
        upload(data, data.getName());
    }

    public byte[] download(String path) {
        Function func = this.remoteFuncs.get("download");
        if (func == null) {
            func = getFunction("tvm.rpc.server.download");
            this.remoteFuncs.put("download", func);
        }
        return func.pushArg(path).invoke().asBytes();
    }

    public Module loadModule(String path) {
        return RPC.getApi("LoadRemoteModule").pushArg(this.session).pushArg(path).invoke().asModule();
    }

    private static byte[] getBytesFromFile(File file) throws IOException {
        int numRead;
        long length = file.length();
        if (length > SieveCacheKt.NodeLinkMask) {
            throw new IOException("File " + file.getName() + " is too large!");
        }
        byte[] bytes = new byte[(int) length];
        int offset = 0;
        InputStream is = new FileInputStream(file);
        while (offset < bytes.length && (numRead = is.read(bytes, offset, bytes.length - offset)) >= 0) {
            try {
                offset += numRead;
            } catch (Throwable th) {
                is.close();
                throw th;
            }
        }
        is.close();
        if (offset < bytes.length) {
            throw new IOException("Could not completely read file " + file.getName());
        }
        return bytes;
    }
}
