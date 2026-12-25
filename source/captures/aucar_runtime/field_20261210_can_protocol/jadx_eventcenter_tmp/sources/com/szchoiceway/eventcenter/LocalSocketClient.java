package com.szchoiceway.eventcenter;

import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class LocalSocketClient {
    private static final String CMD_OK = "OK";
    private static final String TAG = "LocalSocketClient";
    private BufferedReader is;
    private String mAckStr;
    private LocalSocket mClient;
    private boolean mExitLocalSocketThread;
    private SendThread mSendThread;
    private OnServerListener mServerListener;
    private String mSocketName;
    private PrintWriter os;

    public interface OnServerListener {
        void onDataReceive(String str);

        void onServerConnected();
    }

    private class SendThread extends Thread {
        boolean mExitThread;
        boolean mStartCompleted;
        LinkedList<String> mVtDataLst;

        private SendThread() {
            this.mVtDataLst = new LinkedList<>();
            this.mExitThread = false;
            this.mStartCompleted = false;
        }

        private void send(String str) {
            if (LocalSocketClient.this.os != null) {
                Log.d(LocalSocketClient.TAG, "send + " + str);
                LocalSocketClient.this.os.println(str);
                LocalSocketClient.this.os.flush();
            }
        }

        public synchronized void exit() {
            this.mExitThread = true;
            notifyAll();
        }

        public synchronized boolean isStartCompleted() {
            return this.mStartCompleted;
        }

        public void notifyToSend(String str) {
            if (LocalSocketClient.this.mExitLocalSocketThread || this.mExitThread) {
                return;
            }
            synchronized (this) {
                this.mVtDataLst.add(str);
                notify();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String strRemoveFirst;
            while (!LocalSocketClient.this.mExitLocalSocketThread && !this.mExitThread) {
                try {
                    if (LocalSocketClient.this.mClient == null || !LocalSocketClient.this.mClient.isConnected()) {
                        Thread.sleep(25L);
                    } else {
                        synchronized (this) {
                            this.mStartCompleted = true;
                            wait();
                            if (LocalSocketClient.this.mExitLocalSocketThread || this.mExitThread) {
                                return;
                            }
                            while (this.mVtDataLst.size() > 0) {
                                synchronized (this) {
                                    strRemoveFirst = this.mVtDataLst.removeFirst();
                                }
                                if (strRemoveFirst != null && strRemoveFirst.length() > 0) {
                                    send(strRemoveFirst);
                                }
                                if (LocalSocketClient.this.mExitLocalSocketThread || this.mExitThread) {
                                    return;
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }

        public void sendImmediately(String str) {
            send(str);
        }
    }

    public LocalSocketClient() {
        this.mExitLocalSocketThread = false;
        this.mSocketName = "com.szchoiceway.LocalServerSocket";
        this.mClient = null;
        this.mServerListener = null;
        this.mAckStr = CMD_OK;
    }

    public LocalSocketClient(LocalSocket localSocket) {
        this.mExitLocalSocketThread = false;
        this.mSocketName = "com.szchoiceway.LocalServerSocket";
        this.mClient = null;
        this.mServerListener = null;
        this.mAckStr = CMD_OK;
        this.mClient = localSocket;
        try {
            this.os = new PrintWriter(this.mClient.getOutputStream());
            this.is = new BufferedReader(new InputStreamReader(this.mClient.getInputStream()));
        } catch (Exception unused) {
        }
        startSendThread();
    }

    public LocalSocketClient(String str) {
        this.mExitLocalSocketThread = false;
        this.mSocketName = "com.szchoiceway.LocalServerSocket";
        this.mClient = null;
        this.mServerListener = null;
        this.mAckStr = CMD_OK;
        this.mSocketName = str;
    }

    private void startRecThread() {
        this.mExitLocalSocketThread = false;
        this.mClient = new LocalSocket();
        new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.LocalSocketClient.1
            @Override // java.lang.Runnable
            public void run() {
                do {
                    try {
                        LocalSocketClient.this.mClient.connect(new LocalSocketAddress(LocalSocketClient.this.mSocketName));
                        if (LocalSocketClient.this.mExitLocalSocketThread) {
                            break;
                        }
                    } catch (IOException e) {
                        Log.i(LocalSocketClient.TAG, "err :" + e.toString());
                    }
                } while (!LocalSocketClient.this.mClient.isConnected());
                if (LocalSocketClient.this.mExitLocalSocketThread) {
                    return;
                }
                Log.i(LocalSocketClient.TAG, "connect successfully.");
                LocalSocketClient.this.mClient.setSoTimeout(500);
                LocalSocketClient.this.os = new PrintWriter(LocalSocketClient.this.mClient.getOutputStream());
                LocalSocketClient.this.is = new BufferedReader(new InputStreamReader(LocalSocketClient.this.mClient.getInputStream()));
                do {
                    if (LocalSocketClient.this.mSendThread != null && LocalSocketClient.this.mSendThread.isStartCompleted()) {
                        if (LocalSocketClient.this.mServerListener != null) {
                            LocalSocketClient.this.mServerListener.onServerConnected();
                        }
                        while (!LocalSocketClient.this.mExitLocalSocketThread && LocalSocketClient.this.mClient.isConnected() && LocalSocketClient.this.is != null) {
                            try {
                                String line = LocalSocketClient.this.is.readLine();
                                if (line != null && line.length() > 0) {
                                    Log.i(LocalSocketClient.TAG, "Rec server ：" + line);
                                    if (line.startsWith(LocalSocketClient.this.mAckStr)) {
                                        synchronized (LocalSocketClient.this.mClient) {
                                            try {
                                                LocalSocketClient.this.mAckStr = line;
                                                LocalSocketClient.this.mClient.notify();
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                    }
                                    if (LocalSocketClient.this.mServerListener != null) {
                                        LocalSocketClient.this.mServerListener.onDataReceive(line);
                                    }
                                }
                            } catch (IOException unused) {
                            }
                        }
                        if (LocalSocketClient.this.mExitLocalSocketThread) {
                            return;
                        }
                        LocalSocketClient.this.close();
                        return;
                    }
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException unused2) {
                    }
                } while (!LocalSocketClient.this.mExitLocalSocketThread);
            }
        }).start();
    }

    private void startSendThread() {
        SendThread sendThread = new SendThread();
        this.mSendThread = sendThread;
        sendThread.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void close() {
        SendThread sendThread = this.mSendThread;
        if (sendThread != null) {
            sendThread.exit();
        }
        try {
            LocalSocket localSocket = this.mClient;
            if (localSocket != null) {
                localSocket.shutdownOutput();
                this.mClient.shutdownInput();
                this.mClient.close();
                this.mClient = null;
            }
            PrintWriter printWriter = this.os;
            if (printWriter != null) {
                printWriter.close();
                this.os = null;
            }
            BufferedReader bufferedReader = this.is;
            if (bufferedReader != null) {
                bufferedReader.close();
                this.is = null;
            }
        } catch (IOException unused) {
        } finally {
            this.mClient = null;
            this.os = null;
            this.is = null;
        }
    }

    public void connectServer() {
        LocalSocket localSocket = this.mClient;
        if (localSocket != null && localSocket.isConnected()) {
            Log.i(TAG, "connect return.");
        } else {
            startRecThread();
            startSendThread();
        }
    }

    public void disconnectServer() {
        this.mExitLocalSocketThread = true;
        close();
    }

    public BufferedReader getInputStream() {
        return this.is;
    }

    public PrintWriter getOutStream() {
        return this.os;
    }

    public LocalSocket getSocket() {
        return this.mClient;
    }

    public void send(String str) {
        SendThread sendThread = this.mSendThread;
        if (sendThread != null) {
            sendThread.notifyToSend(str);
        }
    }

    public String sendWaitAck(String str, String str2, long j) {
        if (this.mSendThread != null) {
            synchronized (this.mClient) {
                this.mAckStr = str2;
                this.mSendThread.sendImmediately(str);
                try {
                    this.mClient.wait(j);
                } catch (InterruptedException unused) {
                }
            }
        } else {
            this.mAckStr = "";
        }
        return this.mAckStr;
    }

    public void sendWaitAck(String str) {
        sendWaitAck(str, CMD_OK, 2000L);
    }

    public void setOnServerListener(OnServerListener onServerListener) {
        this.mServerListener = onServerListener;
    }
}
