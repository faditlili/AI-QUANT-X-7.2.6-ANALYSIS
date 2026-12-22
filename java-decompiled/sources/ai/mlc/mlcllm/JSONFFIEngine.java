package ai.mlc.mlcllm;

import org.apache.tvm.Device;
import org.apache.tvm.Function;
import org.apache.tvm.Module;
import org.apache.tvm.TVMValue;

/* JADX INFO: loaded from: classes2.dex */
public class JSONFFIEngine {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private Function abortFunc;
    private Function chatCompletionFunc;
    private Function exitBackgroundLoopFunc;
    private Function getLastErrorFunc;
    private Function initBackgroundEngineFunc;
    private Module jsonFFIEngine;
    private Function reloadFunc;
    private Function requestStreamCallback;
    private Function resetFunc;
    private Function runBackgroundLoopFunc;
    private Function runBackgroundStreamBackLoopFunc;
    private Function unloadFunc;

    public interface KotlinFunction {
        void invoke(String str);
    }

    public JSONFFIEngine() {
        Function createFunc = Function.getFunction("mlc.json_ffi.CreateJSONFFIEngine");
        if (createFunc == null) {
            throw new AssertionError();
        }
        this.jsonFFIEngine = createFunc.invoke().asModule();
        this.initBackgroundEngineFunc = this.jsonFFIEngine.getFunction("init_background_engine");
        this.reloadFunc = this.jsonFFIEngine.getFunction("reload");
        this.unloadFunc = this.jsonFFIEngine.getFunction("unload");
        this.resetFunc = this.jsonFFIEngine.getFunction("reset");
        this.chatCompletionFunc = this.jsonFFIEngine.getFunction("chat_completion");
        this.abortFunc = this.jsonFFIEngine.getFunction("abort");
        this.getLastErrorFunc = this.jsonFFIEngine.getFunction("get_last_error");
        this.runBackgroundLoopFunc = this.jsonFFIEngine.getFunction("run_background_loop");
        this.runBackgroundStreamBackLoopFunc = this.jsonFFIEngine.getFunction("run_background_stream_back_loop");
        this.exitBackgroundLoopFunc = this.jsonFFIEngine.getFunction("exit_background_loop");
    }

    public void initBackgroundEngine(final KotlinFunction callback) {
        Device device = Device.opencl();
        this.requestStreamCallback = Function.convertFunc(new Function.Callback() { // from class: ai.mlc.mlcllm.JSONFFIEngine.1
            @Override // org.apache.tvm.Function.Callback
            public Object invoke(TVMValue... args) {
                String chatCompletionStreamResponsesJSONStr = args[0].asString();
                callback.invoke(chatCompletionStreamResponsesJSONStr);
                return 1;
            }
        });
        this.initBackgroundEngineFunc.pushArg(device.deviceType).pushArg(device.deviceId).pushArg(this.requestStreamCallback).invoke();
    }

    public void reload(String engineConfigJSONStr) {
        this.reloadFunc.pushArg(engineConfigJSONStr).invoke();
    }

    public void chatCompletion(String requestJSONStr, String requestId) {
        this.chatCompletionFunc.pushArg(requestJSONStr).pushArg(requestId).invoke();
    }

    public void runBackgroundLoop() {
        this.runBackgroundLoopFunc.invoke();
    }

    public void runBackgroundStreamBackLoop() {
        this.runBackgroundStreamBackLoopFunc.invoke();
    }

    public void exitBackgroundLoop() {
        this.exitBackgroundLoopFunc.invoke();
    }

    public void unload() {
        this.unloadFunc.invoke();
    }

    public void abort() {
        this.abortFunc.invoke();
    }

    public void reset() {
        this.resetFunc.invoke();
    }
}
