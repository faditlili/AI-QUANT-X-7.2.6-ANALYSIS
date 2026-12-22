package org.apache.tvm.rpc;

import java.io.IOException;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes4.dex
 */
/* JADX INFO: loaded from: classes4.dex */
public class Server {
    private final WorkerThread worker;

    /* JADX WARN: Classes with same name are omitted, all sources:
      classes13.dex
      classes4.dex
     */
    private static class WorkerThread extends Thread {
        private final ServerProcessor processor;
        private volatile boolean running = true;

        public WorkerThread(ServerProcessor processor) {
            this.processor = processor;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.running) {
                this.processor.run();
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        public void terminate() {
            this.running = false;
            this.processor.terminate();
        }
    }

    public Server(int serverPort) throws IOException {
        this.worker = new WorkerThread(new StandaloneServerProcessor(serverPort));
    }

    public Server(String proxyHost, int proxyPort, String key) {
        this.worker = new WorkerThread(new ConnectProxyServerProcessor(proxyHost, proxyPort, key));
    }

    public void start() {
        this.worker.start();
    }

    public void terminate() {
        this.worker.terminate();
    }
}
