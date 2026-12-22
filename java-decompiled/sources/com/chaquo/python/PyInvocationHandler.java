package com.chaquo.python;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes12.dex */
public class PyInvocationHandler implements InvocationHandler {
    private PyObject dict;
    private PyObject type;

    public PyInvocationHandler(PyObject type) {
        this.type = type;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        String methodName = method.getName();
        switch (methodName) {
            case "_chaquopyGetType":
                return this.type;
            case "_chaquopyGetDict":
                return this.dict;
            case "_chaquopySetDict":
                this.dict = (PyObject) args[0];
                return null;
            default:
                PyObject self = PyObject.fromJava(proxy);
                if (args == null) {
                    args = new Object[0];
                }
                PyObject result = self.callAttrThrows(methodName, args);
                if (result == null) {
                    return null;
                }
                return result.toJava(method.getReturnType());
        }
    }
}
