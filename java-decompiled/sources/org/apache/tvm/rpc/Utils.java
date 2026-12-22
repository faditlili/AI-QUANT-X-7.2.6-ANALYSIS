package org.apache.tvm.rpc;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes4.dex
 */
/* JADX INFO: loaded from: classes4.dex */
class Utils {
    Utils() {
    }

    public static byte[] recvAll(InputStream in, int numBytes) throws IOException {
        byte[] res = new byte[numBytes];
        int numRead = 0;
        while (numRead < numBytes) {
            int chunk = in.read(res, numRead, Math.min(numBytes - numRead, 1024));
            numRead += chunk;
        }
        return res;
    }

    public static void closeQuietly(Socket socket) {
        if (socket != null) {
            try {
                socket.shutdownInput();
                socket.shutdownOutput();
                socket.close();
            } catch (IOException e) {
            }
        }
    }

    public static ByteBuffer wrapBytes(byte[] bytes) {
        ByteBuffer bb = ByteBuffer.wrap(bytes);
        bb.order(ByteOrder.LITTLE_ENDIAN);
        return bb;
    }

    public static byte[] toBytes(int number) {
        ByteBuffer bb = ByteBuffer.allocate(4);
        bb.order(ByteOrder.LITTLE_ENDIAN);
        return bb.putInt(number).array();
    }

    public static byte[] toBytes(String str) {
        byte[] bytes = new byte[str.length()];
        for (int i = 0; i < str.length(); i++) {
            bytes[i] = (byte) str.charAt(i);
        }
        return bytes;
    }

    public static String decodeToStr(byte[] bytes) {
        StringBuilder builder = new StringBuilder();
        for (byte bt : bytes) {
            builder.append((char) bt);
        }
        return builder.toString();
    }

    public static String recvString(InputStream in) throws IOException {
        int len = wrapBytes(recvAll(in, 4)).getInt();
        String recvString = decodeToStr(recvAll(in, len));
        return recvString;
    }

    public static void sendString(OutputStream out, String string) throws IOException {
        out.write(toBytes(string.length()));
        out.write(toBytes(string));
    }
}
