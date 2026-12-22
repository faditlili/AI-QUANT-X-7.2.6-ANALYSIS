package org.apache.tvm.rpc;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes4.dex
 */
/* JADX INFO: loaded from: classes4.dex */
public class StandaloneServerProcessor implements ServerProcessor {
    private final ServerSocket server;

    public StandaloneServerProcessor(int serverPort) throws IOException {
        this.server = new ServerSocket(serverPort);
    }

    @Override // org.apache.tvm.rpc.ServerProcessor
    public void terminate() {
        try {
            this.server.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Socket socket = this.server.accept();
            InputStream in = socket.getInputStream();
            OutputStream out = socket.getOutputStream();
            int magic = Utils.wrapBytes(Utils.recvAll(in, 4)).getInt();
            if (magic != 1045105) {
                Utils.closeQuietly(socket);
                return;
            }
            int keyLen = Utils.wrapBytes(Utils.recvAll(in, 4)).getInt();
            String key = Utils.decodeToStr(Utils.recvAll(in, keyLen));
            if (!key.startsWith("client:")) {
                out.write(Utils.toBytes(RPC.RPC_CODE_MISMATCH));
            } else {
                out.write(Utils.toBytes(RPC.RPC_MAGIC));
                out.write(Utils.toBytes("server:java".length()));
                out.write(Utils.toBytes("server:java"));
            }
            SocketChannel sockChannel = new SocketChannel(socket);
            System.err.println("Connection from " + socket.getRemoteSocketAddress().toString());
            new NativeServerLoop(sockChannel.getFsend(), sockChannel.getFrecv()).run();
            System.err.println("Finish serving " + socket.getRemoteSocketAddress().toString());
            Utils.closeQuietly(socket);
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }
}
