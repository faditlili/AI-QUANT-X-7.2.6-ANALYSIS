package org.apache.tvm.rpc;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes4.dex
 */
/* JADX INFO: loaded from: classes4.dex */
public class ConnectProxyServerProcessor implements ServerProcessor {
    private Runnable callback;
    private volatile Socket currSocket = new Socket();
    private final String host;
    private final String key;
    private final int port;

    public ConnectProxyServerProcessor(String host, int port, String key) {
        this.host = host;
        this.port = port;
        this.key = "server:" + key;
    }

    public void setStartTimeCallback(Runnable callback) {
        this.callback = callback;
    }

    @Override // org.apache.tvm.rpc.ServerProcessor
    public void terminate() {
        Utils.closeQuietly(this.currSocket);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            SocketAddress address = new InetSocketAddress(this.host, this.port);
            this.currSocket.connect(address, 6000);
            InputStream in = this.currSocket.getInputStream();
            OutputStream out = this.currSocket.getOutputStream();
            out.write(Utils.toBytes(RPC.RPC_MAGIC));
            out.write(Utils.toBytes(this.key.length()));
            out.write(Utils.toBytes(this.key));
            int magic = Utils.wrapBytes(Utils.recvAll(in, 4)).getInt();
            if (magic == 1045106) {
                throw new RuntimeException(String.format("key: %s has already been used in proxy", this.key));
            }
            if (magic == 1045107) {
                System.err.println("RPCProxy do not have matching client key " + this.key);
            } else if (magic != 1045105) {
                throw new RuntimeException(address + " is not RPC Proxy");
            }
            int keylen = Utils.wrapBytes(Utils.recvAll(in, 4)).getInt();
            Utils.decodeToStr(Utils.recvAll(in, keylen));
            System.err.println("RPCProxy connected to " + address);
            if (this.callback != null) {
                this.callback.run();
            }
            SocketChannel sockChannel = new SocketChannel(this.currSocket);
            new NativeServerLoop(sockChannel.getFsend(), sockChannel.getFrecv()).run();
            System.err.println("Finish serving " + address);
            terminate();
        } catch (Throwable e) {
            try {
                e.printStackTrace();
                throw new RuntimeException(e);
            } catch (Throwable e2) {
                terminate();
                throw e2;
            }
        }
    }
}
