package com.szchoiceway.eventcenter;

import android.net.LocalServerSocket;
import android.net.LocalSocket;
import android.util.Log;
import java.io.IOException;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class LocalSocketServer {
    public static final String TAG = "LocalSocketServer";
    private boolean bExitLocalSocktThread;
    private LocalSocket client;
    private Vector<LocalSocketClient> mClientLst;
    private OnServerListener mServerListener;
    private String mSocketName;
    private LocalServerSocket server;

    public interface OnServerListener {
        void onDataReceive(LocalSocketClient localSocketClient, String str);
    }

    public LocalSocketServer() {
        this.mSocketName = "com.szchoiceway.LocalServerSocket";
        this.server = null;
        this.client = null;
        this.bExitLocalSocktThread = false;
        this.mClientLst = new Vector<>();
        this.mServerListener = null;
    }

    public LocalSocketServer(String str) {
        this.mSocketName = "com.szchoiceway.LocalServerSocket";
        this.server = null;
        this.client = null;
        this.bExitLocalSocktThread = false;
        this.mClientLst = new Vector<>();
        this.mServerListener = null;
        this.mSocketName = str;
    }

    public void setServertListener(OnServerListener onServerListener) {
        this.mServerListener = onServerListener;
    }

    public void send(String str) {
        for (LocalSocketClient localSocketClient : this.mClientLst) {
            if (localSocketClient != null) {
                localSocketClient.send(str);
            }
        }
    }

    public void createServer() {
        if (this.server != null) {
            return;
        }
        this.bExitLocalSocktThread = false;
        try {
            this.server = new LocalServerSocket(this.mSocketName);
            createServerThread();
        } catch (IOException unused) {
        }
    }

    public void releaseServer() {
        this.bExitLocalSocktThread = true;
        try {
            LocalServerSocket localServerSocket = this.server;
            if (localServerSocket != null) {
                localServerSocket.close();
                this.server = null;
            }
        } catch (IOException unused) {
            this.server = null;
        }
        if (this.mClientLst.size() > 0) {
            for (LocalSocketClient localSocketClient : this.mClientLst) {
                if (localSocketClient != null) {
                    localSocketClient.close();
                }
            }
            this.mClientLst.removeAllElements();
        }
    }

    private void createServerThread() {
        new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.LocalSocketServer.1
            @Override // java.lang.Runnable
            public void run() {
                while (!LocalSocketServer.this.bExitLocalSocktThread) {
                    try {
                        Log.i(LocalSocketServer.TAG, "server.accept() start waiting...");
                        LocalSocketServer.this.client = null;
                        LocalSocketServer localSocketServer = LocalSocketServer.this;
                        localSocketServer.client = localSocketServer.server.accept();
                        Log.i(LocalSocketServer.TAG, "server.accept() end, client connected.");
                    } catch (IOException unused) {
                        LocalSocketServer.this.client = null;
                    }
                    if (LocalSocketServer.this.client != null) {
                        LocalSocketServer.this.createClientThread();
                        if (LocalSocketServer.this.bExitLocalSocktThread) {
                            return;
                        }
                        if (LocalSocketServer.this.server != null) {
                            synchronized (LocalSocketServer.this.server) {
                                try {
                                    LocalSocketServer.this.server.wait();
                                } catch (InterruptedException unused2) {
                                }
                            }
                        }
                    }
                }
                if (LocalSocketServer.this.bExitLocalSocktThread) {
                    return;
                }
                try {
                    if (LocalSocketServer.this.server != null) {
                        LocalSocketServer.this.server.close();
                    }
                } catch (IOException unused3) {
                    LocalSocketServer.this.server = null;
                }
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createClientThread() {
        new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.LocalSocketServer.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    LocalSocketServer.this.client.setSoTimeout(500);
                } catch (IOException e) {
                    Log.i(LocalSocketServer.TAG, "err :" + e.toString());
                }
                LocalSocketClient localSocketClient = new LocalSocketClient(LocalSocketServer.this.client);
                LocalSocketServer.this.mClientLst.add(localSocketClient);
                Log.i(LocalSocketServer.TAG, "mClientLst add size = " + LocalSocketServer.this.mClientLst.size());
                if (LocalSocketServer.this.server != null) {
                    synchronized (LocalSocketServer.this.server) {
                        LocalSocketServer.this.server.notify();
                    }
                }
                while (!LocalSocketServer.this.bExitLocalSocktThread && localSocketClient.getSocket().isConnected() && localSocketClient.getInputStream() != null) {
                    String line = "";
                    try {
                        line = localSocketClient.getInputStream().readLine();
                    } catch (IOException unused) {
                    }
                    if (line != null && line.length() > 0) {
                        Log.i(LocalSocketServer.TAG, "Rec client ：" + line);
                        if (LocalSocketServer.this.mServerListener != null) {
                            LocalSocketServer.this.mServerListener.onDataReceive(localSocketClient, line);
                        }
                    }
                }
                if (LocalSocketServer.this.bExitLocalSocktThread) {
                    return;
                }
                LocalSocketServer.this.mClientLst.remove(localSocketClient);
                localSocketClient.close();
                Log.i(LocalSocketServer.TAG, "mClientLst remove size = " + LocalSocketServer.this.mClientLst.size());
            }
        }).start();
    }
}
