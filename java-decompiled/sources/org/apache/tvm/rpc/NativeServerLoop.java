package org.apache.tvm.rpc;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import org.apache.tvm.Function;
import org.apache.tvm.Module;
import org.apache.tvm.TVMValue;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes4.dex
 */
/* JADX INFO: loaded from: classes4.dex */
public class NativeServerLoop implements Runnable {
    private final Function frecv;
    private final Function fsend;

    public NativeServerLoop(Function fsend, Function frecv) {
        this.fsend = fsend;
        this.frecv = frecv;
    }

    @Override // java.lang.Runnable
    public void run() {
        int length;
        boolean zDelete;
        PrintStream printStream;
        StringBuilder sb;
        File tempDir = null;
        int i = 0;
        try {
            tempDir = serverEnv();
            System.err.println("starting server loop...");
            RPC.getApi("ServerLoop").pushArg(this.fsend).pushArg(this.frecv).invoke();
            System.err.println("done server loop...");
            if (tempDir != null) {
                String[] entries = tempDir.list();
                length = entries.length;
                while (i < length) {
                    String s = entries[i];
                    File currentFile = new File(tempDir.getPath(), s);
                    if (!currentFile.delete()) {
                        System.err.println("[WARN] Couldn't delete temporary file " + currentFile.getAbsolutePath());
                    }
                    i++;
                }
                if (zDelete) {
                    return;
                }
                printStream = System.err;
                sb = new StringBuilder();
                printStream.println(sb.append("[WARN] Couldn't delete temporary directory ").append(tempDir.getAbsolutePath()).toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
            if (tempDir == null) {
                return;
            }
            String[] entries2 = tempDir.list();
            length = entries2.length;
            while (i < length) {
                String s2 = entries2[i];
                File currentFile2 = new File(tempDir.getPath(), s2);
                if (!currentFile2.delete()) {
                    System.err.println("[WARN] Couldn't delete temporary file " + currentFile2.getAbsolutePath());
                }
                i++;
            }
            if (zDelete) {
                return;
            }
            printStream = System.err;
            sb = new StringBuilder();
        } finally {
            if (tempDir != null) {
                String[] entries3 = tempDir.list();
                length = entries3.length;
                while (i < length) {
                    String s3 = entries3[i];
                    File currentFile3 = new File(tempDir.getPath(), s3);
                    if (!currentFile3.delete()) {
                        System.err.println("[WARN] Couldn't delete temporary file " + currentFile3.getAbsolutePath());
                    }
                    i++;
                }
                if (!tempDir.delete()) {
                    System.err.println("[WARN] Couldn't delete temporary directory " + tempDir.getAbsolutePath());
                }
            }
        }
    }

    private static File serverEnv() throws IOException {
        final File tempDir = File.createTempFile("tvm4j_rpc_", "");
        if (!tempDir.delete() || !tempDir.mkdir()) {
            throw new IOException("Couldn't create directory " + tempDir.getAbsolutePath());
        }
        Function.register("tvm.rpc.server.workpath", new Function.Callback() { // from class: org.apache.tvm.rpc.NativeServerLoop.1
            @Override // org.apache.tvm.Function.Callback
            public Object invoke(TVMValue... args) {
                return tempDir + File.separator + args[0].asString();
            }
        }, true);
        Function.register("tvm.rpc.server.load_module", new Function.Callback() { // from class: org.apache.tvm.rpc.NativeServerLoop.2
            @Override // org.apache.tvm.Function.Callback
            public Object invoke(TVMValue... args) {
                String filename = args[0].asString();
                String path = tempDir + File.separator + filename;
                System.err.println("Load module from " + path);
                return Module.load(path);
            }
        }, true);
        return tempDir;
    }
}
