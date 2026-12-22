package org.apache.tvm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes3.dex */
public class Function extends TVMObject {

    /* JADX WARN: Classes with same name are omitted, all sources:
      classes13.dex
      classes3.dex
     */
    public interface Callback {
        Object invoke(TVMValue... tVMValueArr);
    }

    public static Function getFunction(String name) {
        return getGlobalFunc(name, true);
    }

    private static List<String> listGlobalFuncNames() {
        List<String> names = new ArrayList<>();
        Base.checkCall(Base._LIB.tvmFFIFunctionListGlobalNames(names));
        return Collections.unmodifiableList(names);
    }

    private static Function getGlobalFunc(String name, boolean allowMissing) {
        Base.RefLong handle = new Base.RefLong();
        Base.checkCall(Base._LIB.tvmFFIFunctionGetGlobal(name, handle));
        if (handle.value != 0) {
            return new Function(handle.value);
        }
        if (allowMissing) {
            return null;
        }
        throw new IllegalArgumentException("Cannot find global function " + name);
    }

    Function(long handle) {
        super(handle, 68);
    }

    @Override // org.apache.tvm.TVMValue
    public Function asFunction() {
        return this;
    }

    public TVMValue invoke() {
        Base.RefTVMValue ret = new Base.RefTVMValue();
        Base.checkCall(Base._LIB.tvmFFIFunctionCall(this.handle, ret));
        return ret.value;
    }

    public Function pushArg(int arg) {
        Base._LIB.tvmFFIFunctionPushArgLong(arg);
        return this;
    }

    public Function pushArg(long arg) {
        Base._LIB.tvmFFIFunctionPushArgLong(arg);
        return this;
    }

    public Function pushArg(float arg) {
        Base._LIB.tvmFFIFunctionPushArgDouble(arg);
        return this;
    }

    public Function pushArg(double arg) {
        Base._LIB.tvmFFIFunctionPushArgDouble(arg);
        return this;
    }

    public Function pushArg(String arg) {
        Base._LIB.tvmFFIFunctionPushArgString(arg);
        return this;
    }

    public Function pushArg(TensorBase arg) {
        if (arg instanceof Tensor) {
            Base._LIB.tvmFFIFunctionPushArgHandle(((Tensor) arg).handle, 71);
        } else {
            Base._LIB.tvmFFIFunctionPushArgHandle(arg.dltensorHandle, 7);
        }
        return this;
    }

    public Function pushArg(Module arg) {
        Base._LIB.tvmFFIFunctionPushArgHandle(arg.handle, 73);
        return this;
    }

    public Function pushArg(Function arg) {
        Base._LIB.tvmFFIFunctionPushArgHandle(arg.handle, 68);
        return this;
    }

    public Function pushArg(byte[] arg) {
        Base._LIB.tvmFFIFunctionPushArgBytes(arg);
        return this;
    }

    public Function pushArg(Device arg) {
        Base._LIB.tvmFFIFunctionPushArgDevice(arg);
        return this;
    }

    public TVMValue call(Object... args) {
        for (Object arg : args) {
            pushArgToStack(arg);
        }
        return invoke();
    }

    private static void pushArgToStack(Object arg) {
        if (arg instanceof TensorBase) {
            TensorBase nd = (TensorBase) arg;
            if (nd instanceof Tensor) {
                Base._LIB.tvmFFIFunctionPushArgHandle(((Tensor) nd).handle, 71);
                return;
            } else {
                Base._LIB.tvmFFIFunctionPushArgHandle(nd.dltensorHandle, 7);
                return;
            }
        }
        if (arg instanceof TVMObject) {
            TVMObject obj = (TVMObject) arg;
            Base._LIB.tvmFFIFunctionPushArgHandle(obj.handle, obj.typeIndex);
            return;
        }
        if (arg instanceof Integer) {
            Base._LIB.tvmFFIFunctionPushArgLong(((Integer) arg).intValue());
            return;
        }
        if (arg instanceof Long) {
            Base._LIB.tvmFFIFunctionPushArgLong(((Long) arg).longValue());
            return;
        }
        if (arg instanceof Float) {
            Base._LIB.tvmFFIFunctionPushArgDouble(((Float) arg).floatValue());
            return;
        }
        if (arg instanceof Double) {
            Base._LIB.tvmFFIFunctionPushArgDouble(((Double) arg).doubleValue());
            return;
        }
        if (arg instanceof String) {
            Base._LIB.tvmFFIFunctionPushArgString((String) arg);
            return;
        }
        if (arg instanceof byte[]) {
            Base._LIB.tvmFFIFunctionPushArgBytes((byte[]) arg);
            return;
        }
        if (arg instanceof Device) {
            Base._LIB.tvmFFIFunctionPushArgDevice((Device) arg);
            return;
        }
        if (arg instanceof TVMValueBytes) {
            byte[] bytes = ((TVMValueBytes) arg).value;
            Base._LIB.tvmFFIFunctionPushArgBytes(bytes);
            return;
        }
        if (arg instanceof TVMValueString) {
            String str = ((TVMValueString) arg).value;
            Base._LIB.tvmFFIFunctionPushArgString(str);
            return;
        }
        if (arg instanceof TVMValueDouble) {
            double value = ((TVMValueDouble) arg).value;
            Base._LIB.tvmFFIFunctionPushArgDouble(value);
        } else if (arg instanceof TVMValueLong) {
            long value2 = ((TVMValueLong) arg).value;
            Base._LIB.tvmFFIFunctionPushArgLong(value2);
        } else {
            if (arg instanceof TVMValueNull) {
                Base._LIB.tvmFFIFunctionPushArgHandle(0L, 0);
                return;
            }
            throw new IllegalArgumentException("Invalid argument: " + arg);
        }
    }

    public static void register(String str, Callback callback, boolean z) {
        Base.RefLong refLong = new Base.RefLong();
        Base.checkCall(Base._LIB.tvmFFIFunctionCreateFromCallback(callback, refLong));
        Base.checkCall(Base._LIB.tvmFFIFunctionSetGlobal(str, refLong.value, z ? 1 : 0));
    }

    public static void register(String name, Callback function) {
        register(name, function, false);
    }

    public static Function convertFunc(Callback function) {
        Base.RefLong createdFuncHandleRef = new Base.RefLong();
        Base.checkCall(Base._LIB.tvmFFIFunctionCreateFromCallback(function, createdFuncHandleRef));
        return new Function(createdFuncHandleRef.value);
    }

    private static Object invokeRegisteredCbFunc(Callback cb, TVMValue[] args) {
        if (cb == null) {
            System.err.println("[ERROR] Failed to get registered function");
            return null;
        }
        return cb.invoke(args);
    }
}
