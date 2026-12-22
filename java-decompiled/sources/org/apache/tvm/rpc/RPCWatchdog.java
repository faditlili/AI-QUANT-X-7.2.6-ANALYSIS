package org.apache.tvm.rpc;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes4.dex
 */
/* JADX INFO: loaded from: classes4.dex */
public class RPCWatchdog extends Thread {
    private int timeout = 0;
    private boolean started = false;

    public synchronized void startTimeout(int timeout) {
        this.timeout = timeout;
        this.started = true;
        notify();
    }

    public synchronized void finishTimeout() {
        this.started = false;
        notify();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (true) {
            synchronized (this) {
                while (!this.started) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        System.err.println("watchdog interrupted...");
                    }
                }
            }
            synchronized (this) {
                while (this.started) {
                    try {
                        System.err.println("waiting for timeout: " + this.timeout);
                        wait(this.timeout);
                        if (!this.started) {
                            System.err.println("watchdog woken up, ok...");
                        } else {
                            System.err.println("watchdog woke up!");
                            System.err.println("terminating...");
                            terminate();
                        }
                    } catch (InterruptedException e2) {
                        System.err.println("watchdog interrupted...");
                    }
                }
            }
        }
    }

    protected void terminate() {
        System.exit(0);
    }
}
