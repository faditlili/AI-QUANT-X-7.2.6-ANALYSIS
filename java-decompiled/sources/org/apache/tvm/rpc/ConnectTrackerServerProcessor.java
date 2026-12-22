package org.apache.tvm.rpc;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.BindException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes4.dex
 */
/* JADX INFO: loaded from: classes4.dex */
public class ConnectTrackerServerProcessor implements ServerProcessor {
    public static final int HARD_TIMEOUT_DEFAULT = 300;
    public static final int MAX_SERVER_PORT = 5555;
    public static final int RETRY_PERIOD = 6000;
    public static final int STALE_TRACKER_TIMEOUT = 300000;
    public static final int TRACKER_TIMEOUT = 6000;
    private final String key;
    private final String matchKey;
    private ServerSocket server;
    private int serverPort = 5001;
    private final String trackerHost;
    private final int trackerPort;
    private Socket trackerSocket;
    private RPCWatchdog watchdog;

    public ConnectTrackerServerProcessor(String trackerHost, int trackerPort, String key, RPCWatchdog watchdog) throws IOException {
        do {
            try {
                this.server = new ServerSocket(this.serverPort);
                this.server.setSoTimeout(STALE_TRACKER_TIMEOUT);
                System.err.println("using port: " + this.serverPort);
                this.trackerHost = trackerHost;
                this.trackerPort = trackerPort;
                this.key = key;
                this.matchKey = key + ":" + Math.random();
                this.watchdog = watchdog;
                return;
            } catch (BindException e) {
                System.err.println(this.serverPort);
                System.err.println(e);
                this.serverPort++;
            }
        } while (this.serverPort <= 5555);
        throw e;
    }

    public String getMatchKey() {
        return this.matchKey;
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
        ServerSocket serverSocket;
        Socket socket;
        OutputStream out;
        String recvKey;
        try {
            try {
                try {
                    this.trackerSocket = connectToTracker();
                    register();
                    while (true) {
                        try {
                            System.err.println("waiting for requests...");
                            socket = this.server.accept();
                            InputStream in = socket.getInputStream();
                            out = socket.getOutputStream();
                            int magic = Utils.wrapBytes(Utils.recvAll(in, 4)).getInt();
                            if (magic == 1045105) {
                                recvKey = Utils.recvString(in);
                                System.err.println("matchKey:" + this.matchKey);
                                System.err.println("key: " + recvKey);
                                if (recvKey.indexOf(this.matchKey) != -1) {
                                    break;
                                }
                                out.write(Utils.toBytes(RPC.RPC_CODE_MISMATCH));
                                System.err.println("key mismatch, expected: " + this.matchKey + " got: " + recvKey);
                                Utils.closeQuietly(socket);
                            } else {
                                out.write(Utils.toBytes(RPC.RPC_CODE_MISMATCH));
                                System.err.println("incorrect RPC magic");
                                Utils.closeQuietly(socket);
                            }
                        } catch (SocketTimeoutException e) {
                            System.err.println("no incoming connections, refreshing...");
                            if (!needRefreshKey()) {
                                System.err.println("reregistering...");
                                register();
                            }
                        }
                    }
                    int timeoutArgIndex = recvKey.indexOf(RPC.TIMEOUT_ARG);
                    int timeout = timeoutArgIndex != -1 ? Integer.parseInt(recvKey.substring(RPC.TIMEOUT_ARG.length() + timeoutArgIndex)) : 300;
                    System.err.println("alloted timeout: " + timeout);
                    if (recvKey.startsWith("client:")) {
                        out.write(Utils.toBytes(RPC.RPC_MAGIC));
                        Utils.sendString(out, recvKey);
                    } else {
                        System.err.println("recv key mismatch...");
                        out.write(Utils.toBytes(RPC.RPC_CODE_MISMATCH));
                    }
                    System.err.println("Connection from " + socket.getRemoteSocketAddress().toString());
                    this.watchdog.startTimeout(timeout * 1000);
                    SocketChannel sockChannel = new SocketChannel(socket);
                    new NativeServerLoop(sockChannel.getFsend(), sockChannel.getFrecv()).run();
                    System.err.println("Finish serving " + socket.getRemoteSocketAddress().toString());
                    Utils.closeQuietly(socket);
                    if (this.trackerSocket != null) {
                        this.trackerSocket.close();
                    }
                    serverSocket = this.server;
                } catch (Throwable th) {
                    try {
                        if (this.trackerSocket != null) {
                            this.trackerSocket.close();
                        }
                        this.server.close();
                    } catch (Throwable e2) {
                        e2.printStackTrace();
                    }
                    throw th;
                }
            } catch (ConnectException e3) {
                try {
                    Thread.sleep(6000L);
                } catch (InterruptedException e4) {
                    System.err.println("interrupted before retrying to connect to tracker...");
                }
                if (this.trackerSocket != null) {
                    this.trackerSocket.close();
                }
                serverSocket = this.server;
            } catch (Throwable e5) {
                e5.printStackTrace();
                if (this.trackerSocket != null) {
                    this.trackerSocket.close();
                }
                serverSocket = this.server;
            }
            serverSocket.close();
        } catch (Throwable e6) {
            e6.printStackTrace();
        }
    }

    private Socket connectToTracker() throws IOException {
        this.trackerSocket = new Socket();
        SocketAddress address = new InetSocketAddress(this.trackerHost, this.trackerPort);
        this.trackerSocket.connect(address, 6000);
        InputStream trackerIn = this.trackerSocket.getInputStream();
        OutputStream trackerOut = this.trackerSocket.getOutputStream();
        trackerOut.write(Utils.toBytes(RPC.RPC_TRACKER_MAGIC));
        int trackerMagic = Utils.wrapBytes(Utils.recvAll(trackerIn, 4)).getInt();
        if (trackerMagic != 193137) {
            throw new SocketException("failed to connect to tracker (WRONG MAGIC)");
        }
        String infoJSON = generateCinfo(this.key);
        Utils.sendString(trackerOut, infoJSON);
        int recvCode = Integer.parseInt(Utils.recvString(trackerIn));
        if (recvCode != 0) {
            throw new SocketException("failed to connect to tracker (not SUCCESS)");
        }
        return this.trackerSocket;
    }

    private void register() throws IOException {
        InputStream trackerIn = this.trackerSocket.getInputStream();
        OutputStream trackerOut = this.trackerSocket.getOutputStream();
        String putJSON = generatePut(3, this.key, this.serverPort, this.matchKey);
        Utils.sendString(trackerOut, putJSON);
        int recvCode = Integer.parseInt(Utils.recvString(trackerIn));
        if (recvCode != 0) {
            throw new SocketException("failed to register with tracker (not SUCCESS)");
        }
        System.err.println("registered with tracker...");
    }

    private boolean needRefreshKey() throws IOException {
        InputStream trackerIn = this.trackerSocket.getInputStream();
        OutputStream trackerOut = this.trackerSocket.getOutputStream();
        String getJSON = generateGetPendingMatchKeys(7);
        Utils.sendString(trackerOut, getJSON);
        String recvJSON = Utils.recvString(trackerIn);
        System.err.println("pending matchkeys: " + recvJSON);
        if (recvJSON.indexOf(this.matchKey) != -1) {
            return true;
        }
        return false;
    }

    private String generateCinfo(String key) {
        String cinfo = "{\"key\" : \"server:" + key + "\", \"addr\": [null, \"" + this.serverPort + "\"]}";
        return "[5, " + cinfo + "]";
    }

    private String generatePut(int code, String key, int port, String matchKey) {
        return "[" + code + ", \"" + key + "\", [" + port + ", \"" + matchKey + "\"], null]";
    }

    private String generateGetPendingMatchKeys(int code) {
        return "[" + code + "]";
    }
}
