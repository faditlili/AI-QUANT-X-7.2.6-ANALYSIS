package org.apache.tvm.rpc;

import java.io.IOException;
import java.net.Socket;
import org.apache.tvm.Function;
import org.apache.tvm.TVMValue;
import org.apache.tvm.TVMValueBytes;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes4.dex
 */
/* JADX INFO: loaded from: classes4.dex */
public class SocketChannel {
    private final Socket socket;
    private Function fsend = Function.convertFunc(new Function.Callback() { // from class: org.apache.tvm.rpc.SocketChannel.1
        @Override // org.apache.tvm.Function.Callback
        public Object invoke(TVMValue... args) {
            byte[] data = args[0].asBytes();
            try {
                SocketChannel.this.socket.getOutputStream().write(data);
                return Integer.valueOf(data.length);
            } catch (IOException e) {
                e.printStackTrace();
                return -1;
            }
        }
    });
    private Function frecv = Function.convertFunc(new Function.Callback() { // from class: org.apache.tvm.rpc.SocketChannel.2
        @Override // org.apache.tvm.Function.Callback
        public Object invoke(TVMValue... args) {
            long size = args[0].asLong();
            try {
                return new TVMValueBytes(Utils.recvAll(SocketChannel.this.socket.getInputStream(), (int) size));
            } catch (IOException e) {
                e.printStackTrace();
                return -1;
            }
        }
    });

    SocketChannel(Socket sock) {
        this.socket = sock;
    }

    public Function getFsend() {
        return this.fsend;
    }

    public Function getFrecv() {
        return this.frecv;
    }
}
