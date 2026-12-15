package com.szchoiceway.canbus.jly.Xmodem;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class Xmodem {
    private static final byte ACK = 6;
    private static final byte CAN = 24;
    private static int CRCType = 0;
    private static final byte CTRLZ = 26;
    private static final byte EOT = 4;
    private static final int MAX_ERRORS = 10;
    private static final byte NAK = 21;
    private static final byte SOH = 1;
    private static final byte STX = 2;
    private static final byte ST_C = 67;
    private static final int ST_ERROR = 5;
    private static final int ST_RESEND = 2;
    private static final int ST_SEND = 1;
    private static final int ST_START = 0;
    private static final int ST_SUCCESS = 4;
    private static final int ST_WAIT_ACK = 3;
    private static final String TAG = "Xmodem";
    private IXmodemState callBack;
    private HandlerThread mHandlerThread;
    private SendTask mSendTask;
    private final Object mSendTaskObject = new Object();
    private TimerTimeOutCheck mTimerTimeOutCheck;
    private OnCanMcuUpdateEvt onCanMcuUpdateEvt;
    private byte receiveACK;

    public interface IXmodemState {
        void error();

        void progress(byte value);

        void start();

        void success();

        void timeOut();
    }

    public Xmodem(OnCanMcuUpdateEvt onCanMcuUpdateEvt, IXmodemState callBack) {
        this.onCanMcuUpdateEvt = onCanMcuUpdateEvt;
        this.callBack = callBack;
    }

    private static final class TimerTimeOutCheck extends Handler {
        private final Xmodem mXmodem;

        TimerTimeOutCheck(Xmodem xmodem, Looper looper) {
            super(looper);
            this.mXmodem = (Xmodem) new WeakReference(xmodem).get();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            timeOut();
        }

        private void timeOut() {
            if (this.mXmodem.callBack != null) {
                this.mXmodem.callBack.timeOut();
            }
            this.mXmodem.mHandlerThread.quitSafely();
            this.mXmodem.mHandlerThread = null;
            this.mXmodem.mTimerTimeOutCheck.removeCallbacksAndMessages(null);
            this.mXmodem.mTimerTimeOutCheck = null;
            this.mXmodem.mSendTask.exit();
            synchronized (this.mXmodem.mSendTaskObject) {
                this.mXmodem.mSendTaskObject.notify();
            }
            this.mXmodem.mSendTask = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void endCheck() {
            if (this.mXmodem.mHandlerThread != null) {
                this.mXmodem.mHandlerThread.quitSafely();
                this.mXmodem.mHandlerThread = null;
            }
            if (this.mXmodem.mTimerTimeOutCheck != null) {
                this.mXmodem.mTimerTimeOutCheck.removeCallbacksAndMessages(null);
                this.mXmodem.mTimerTimeOutCheck = null;
            }
        }
    }

    private static final class SendTask extends AsyncTask<String, Integer, Boolean> {
        private boolean mExit = false;
        private final Xmodem mXmodem;

        SendTask(Xmodem xmodem) {
            this.mXmodem = (Xmodem) new WeakReference(xmodem).get();
        }

        @Override // android.os.AsyncTask
        protected void onCancelled() {
            super.onCancelled();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onProgressUpdate(Integer... values) {
            super.onProgressUpdate((Object[]) values);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code duplicated, block: B:100:0x01ee A[Catch: RuntimeException -> 0x022b, IOException -> 0x022d, TryCatch #11 {IOException -> 0x022d, RuntimeException -> 0x022b, blocks: (B:72:0x0144, B:85:0x0184, B:87:0x018c, B:89:0x019d, B:91:0x01a5, B:92:0x01b1, B:94:0x01b9, B:95:0x01c2, B:98:0x01e6, B:100:0x01ee, B:101:0x01fa, B:103:0x0202, B:104:0x020b, B:75:0x014f, B:76:0x015e, B:82:0x016b, B:83:0x0174, B:84:0x017e), top: B:141:0x0144 }] */
        /* JADX WARN: Code duplicated, block: B:103:0x0202 A[Catch: RuntimeException -> 0x022b, IOException -> 0x022d, TryCatch #11 {IOException -> 0x022d, RuntimeException -> 0x022b, blocks: (B:72:0x0144, B:85:0x0184, B:87:0x018c, B:89:0x019d, B:91:0x01a5, B:92:0x01b1, B:94:0x01b9, B:95:0x01c2, B:98:0x01e6, B:100:0x01ee, B:101:0x01fa, B:103:0x0202, B:104:0x020b, B:75:0x014f, B:76:0x015e, B:82:0x016b, B:83:0x0174, B:84:0x017e), top: B:141:0x0144 }] */
        /* JADX WARN: Code duplicated, block: B:141:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:147:0x019d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:148:0x01e6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:150:0x024c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x0121 A[PHI: r15
          0x0121: PHI (r15v6 int) = (r15v5 int), (r15v1 int) binds: [B:60:0x0129, B:55:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:59:0x0125  */
        /* JADX WARN: Code duplicated, block: B:62:0x012c  */
        /* JADX WARN: Code duplicated, block: B:69:0x0140  */
        /* JADX WARN: Code duplicated, block: B:74:0x014d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:75:0x014f A[Catch: RuntimeException -> 0x022b, IOException -> 0x022d, TryCatch #11 {IOException -> 0x022d, RuntimeException -> 0x022b, blocks: (B:72:0x0144, B:85:0x0184, B:87:0x018c, B:89:0x019d, B:91:0x01a5, B:92:0x01b1, B:94:0x01b9, B:95:0x01c2, B:98:0x01e6, B:100:0x01ee, B:101:0x01fa, B:103:0x0202, B:104:0x020b, B:75:0x014f, B:76:0x015e, B:82:0x016b, B:83:0x0174, B:84:0x017e), top: B:141:0x0144 }] */
        /* JADX WARN: Code duplicated, block: B:78:0x0164  */
        /* JADX WARN: Code duplicated, block: B:80:0x0168  */
        /* JADX WARN: Code duplicated, block: B:82:0x016b A[Catch: RuntimeException -> 0x022b, IOException -> 0x022d, LOOP:1: B:81:0x0169->B:82:0x016b, LOOP_END, TryCatch #11 {IOException -> 0x022d, RuntimeException -> 0x022b, blocks: (B:72:0x0144, B:85:0x0184, B:87:0x018c, B:89:0x019d, B:91:0x01a5, B:92:0x01b1, B:94:0x01b9, B:95:0x01c2, B:98:0x01e6, B:100:0x01ee, B:101:0x01fa, B:103:0x0202, B:104:0x020b, B:75:0x014f, B:76:0x015e, B:82:0x016b, B:83:0x0174, B:84:0x017e), top: B:141:0x0144 }] */
        /* JADX WARN: Code duplicated, block: B:84:0x017e A[Catch: RuntimeException -> 0x022b, IOException -> 0x022d, TryCatch #11 {IOException -> 0x022d, RuntimeException -> 0x022b, blocks: (B:72:0x0144, B:85:0x0184, B:87:0x018c, B:89:0x019d, B:91:0x01a5, B:92:0x01b1, B:94:0x01b9, B:95:0x01c2, B:98:0x01e6, B:100:0x01ee, B:101:0x01fa, B:103:0x0202, B:104:0x020b, B:75:0x014f, B:76:0x015e, B:82:0x016b, B:83:0x0174, B:84:0x017e), top: B:141:0x0144 }] */
        /* JADX WARN: Code duplicated, block: B:87:0x018c A[Catch: RuntimeException -> 0x022b, IOException -> 0x022d, TryCatch #11 {IOException -> 0x022d, RuntimeException -> 0x022b, blocks: (B:72:0x0144, B:85:0x0184, B:87:0x018c, B:89:0x019d, B:91:0x01a5, B:92:0x01b1, B:94:0x01b9, B:95:0x01c2, B:98:0x01e6, B:100:0x01ee, B:101:0x01fa, B:103:0x0202, B:104:0x020b, B:75:0x014f, B:76:0x015e, B:82:0x016b, B:83:0x0174, B:84:0x017e), top: B:141:0x0144 }] */
        /* JADX WARN: Code duplicated, block: B:91:0x01a5 A[Catch: RuntimeException -> 0x022b, IOException -> 0x022d, TryCatch #11 {IOException -> 0x022d, RuntimeException -> 0x022b, blocks: (B:72:0x0144, B:85:0x0184, B:87:0x018c, B:89:0x019d, B:91:0x01a5, B:92:0x01b1, B:94:0x01b9, B:95:0x01c2, B:98:0x01e6, B:100:0x01ee, B:101:0x01fa, B:103:0x0202, B:104:0x020b, B:75:0x014f, B:76:0x015e, B:82:0x016b, B:83:0x0174, B:84:0x017e), top: B:141:0x0144 }] */
        /* JADX WARN: Code duplicated, block: B:94:0x01b9 A[Catch: RuntimeException -> 0x022b, IOException -> 0x022d, TryCatch #11 {IOException -> 0x022d, RuntimeException -> 0x022b, blocks: (B:72:0x0144, B:85:0x0184, B:87:0x018c, B:89:0x019d, B:91:0x01a5, B:92:0x01b1, B:94:0x01b9, B:95:0x01c2, B:98:0x01e6, B:100:0x01ee, B:101:0x01fa, B:103:0x0202, B:104:0x020b, B:75:0x014f, B:76:0x015e, B:82:0x016b, B:83:0x0174, B:84:0x017e), top: B:141:0x0144 }] */
        /* JADX WARN: Code duplicated, block: B:96:0x01e3  */
        @Override // android.os.AsyncTask
        public Boolean doInBackground(String... strings) {
            int i;
            int i2;
            int i3;
            int i4;
            String str = "";
            int i5 = 0;
            if (strings.length > 0) {
                str = strings[0];
                if (TextUtils.isEmpty(str) || !new File(str).exists()) {
                    return false;
                }
            }
            File file = new File(str);
            long length = file.length();
            if (this.mXmodem.callBack != null) {
                this.mXmodem.callBack.start();
            }
            char c = 0;
            int i6 = 0;
            long j = 0;
            long j2 = 0;
            byte b = 1;
            DataInputStream dataInputStream = null;
            byte[] bArr = null;
            while (!this.mExit) {
                File file2 = file;
                if (this.mXmodem.mTimerTimeOutCheck != null) {
                    this.mXmodem.mTimerTimeOutCheck.removeMessages(i5);
                    this.mXmodem.mTimerTimeOutCheck.sendEmptyMessageDelayed(i5, 15000L);
                } else {
                    this.mXmodem.mHandlerThread = new HandlerThread("timeOut check", 10);
                    this.mXmodem.mHandlerThread.start();
                    Xmodem xmodem = this.mXmodem;
                    Xmodem xmodem2 = this.mXmodem;
                    xmodem.mTimerTimeOutCheck = new TimerTimeOutCheck(xmodem2, xmodem2.mHandlerThread.getLooper());
                    this.mXmodem.mTimerTimeOutCheck.removeMessages(0);
                    this.mXmodem.mTimerTimeOutCheck.sendEmptyMessageDelayed(0, 15000L);
                }
                synchronized (this.mXmodem.mSendTaskObject) {
                    try {
                        this.mXmodem.mSendTaskObject.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                try {
                    byte data = this.mXmodem.getData();
                    byte[] bArr2 = bArr;
                    try {
                        Object[] objArr = new Object[1];
                        try {
                            objArr[0] = Byte.valueOf(data);
                            Log.i(Xmodem.TAG, String.format("%02X ", objArr));
                            if (c == 0) {
                                if (data != 21) {
                                    if (data == 24) {
                                        bArr = bArr2;
                                        c = 0;
                                        i6 = 0;
                                        i = 0;
                                    } else if (data != 67) {
                                        i = 0;
                                        bArr = bArr2;
                                    }
                                    if (c == 1) {
                                        if (dataInputStream == null) {
                                            dataInputStream = new DataInputStream(new FileInputStream(file2.getAbsoluteFile()));
                                        }
                                        i2 = dataInputStream.read(bArr);
                                        if (i2 > 0) {
                                            if (i2 < 128) {
                                                i4 = i2;
                                                for (i3 = 128; i4 < i3; i3 = 128) {
                                                    bArr[i4] = 26;
                                                    i4++;
                                                }
                                            }
                                            j += (long) i2;
                                            this.mXmodem.sendPacket(b, bArr, 128);
                                            c = 3;
                                        } else {
                                            this.mXmodem.putData(4);
                                            c = 4;
                                        }
                                    } else if (c == 2) {
                                        try {
                                            this.mXmodem.sendPacket(b, bArr, 128);
                                            c = 3;
                                        } catch (IOException e2) {
                                            e = e2;
                                            e.printStackTrace();
                                        } catch (RuntimeException e3) {
                                            e = e3;
                                            e.printStackTrace();
                                        }
                                    }
                                    if (this.mXmodem.callBack != null) {
                                        this.mXmodem.callBack.progress((byte) ((100 * j2) / length));
                                    }
                                    if (c == 4) {
                                        if (this.mXmodem.callBack != null) {
                                            this.mXmodem.callBack.success();
                                        }
                                        if (this.mXmodem.mTimerTimeOutCheck != null) {
                                            this.mXmodem.mTimerTimeOutCheck.endCheck();
                                        }
                                        Log.w(Xmodem.TAG, "upgrade mcu success " + file2.getName());
                                        exit();
                                        break;
                                    }
                                    if (c == 5) {
                                        if (this.mXmodem.callBack != null) {
                                            this.mXmodem.callBack.error();
                                        }
                                        if (this.mXmodem.mTimerTimeOutCheck != null) {
                                            this.mXmodem.mTimerTimeOutCheck.endCheck();
                                        }
                                        Log.w(Xmodem.TAG, "upgrade mcu error " + file2.getName());
                                        exit();
                                        break;
                                    }
                                }
                                if (data == 21) {
                                    i = 0;
                                    try {
                                        int unused = Xmodem.CRCType = 0;
                                    } catch (IOException e4) {
                                        e = e4;
                                        bArr = bArr2;
                                        e.printStackTrace();
                                        file = file2;
                                        i5 = i;
                                    } catch (RuntimeException e5) {
                                        e = e5;
                                        bArr = bArr2;
                                        e.printStackTrace();
                                        file = file2;
                                        i5 = i;
                                    }
                                } else {
                                    i = 0;
                                    int unused2 = Xmodem.CRCType = 1;
                                }
                                bArr = new byte[128];
                                c = 1;
                                if (c == 1) {
                                    if (dataInputStream == null) {
                                        dataInputStream = new DataInputStream(new FileInputStream(file2.getAbsoluteFile()));
                                    }
                                    i2 = dataInputStream.read(bArr);
                                    if (i2 > 0) {
                                        if (i2 < 128) {
                                            i4 = i2;
                                            while (i4 < i3) {
                                                bArr[i4] = 26;
                                                i4++;
                                            }
                                        }
                                        j += (long) i2;
                                        this.mXmodem.sendPacket(b, bArr, 128);
                                        c = 3;
                                    } else {
                                        this.mXmodem.putData(4);
                                        c = 4;
                                    }
                                } else if (c == 2) {
                                    this.mXmodem.sendPacket(b, bArr, 128);
                                    c = 3;
                                }
                                if (this.mXmodem.callBack != null) {
                                    this.mXmodem.callBack.progress((byte) ((100 * j2) / length));
                                }
                                if (c == 4) {
                                    if (this.mXmodem.callBack != null) {
                                        this.mXmodem.callBack.success();
                                    }
                                    if (this.mXmodem.mTimerTimeOutCheck != null) {
                                        this.mXmodem.mTimerTimeOutCheck.endCheck();
                                    }
                                    Log.w(Xmodem.TAG, "upgrade mcu success " + file2.getName());
                                    exit();
                                    break;
                                }
                                if (c == 5) {
                                    if (this.mXmodem.callBack != null) {
                                        this.mXmodem.callBack.error();
                                    }
                                    if (this.mXmodem.mTimerTimeOutCheck != null) {
                                        this.mXmodem.mTimerTimeOutCheck.endCheck();
                                    }
                                    Log.w(Xmodem.TAG, "upgrade mcu error " + file2.getName());
                                    exit();
                                    break;
                                }
                            } else {
                                i = 0;
                                if (data == 6) {
                                    b = (byte) (b + 1);
                                    try {
                                        b = (byte) (b % 256);
                                        j2 = j;
                                        bArr = bArr2;
                                        i6 = 0;
                                        c = 1;
                                    } catch (IOException | RuntimeException e6) {
                                        e = e6;
                                        j2 = j;
                                        bArr = bArr2;
                                        e.printStackTrace();
                                        file = file2;
                                        i5 = i;
                                    }
                                } else if (data == 21) {
                                    i6++;
                                    if (i6 > 10) {
                                        bArr = bArr2;
                                        c = 5;
                                    } else {
                                        bArr = bArr2;
                                        c = 2;
                                    }
                                } else if (data == 24) {
                                    bArr = bArr2;
                                    c = 5;
                                } else if (data != 67) {
                                    bArr = bArr2;
                                } else {
                                    i6++;
                                    if (i6 > 10) {
                                        bArr = bArr2;
                                        c = 5;
                                    } else {
                                        bArr = bArr2;
                                        c = 2;
                                    }
                                }
                                if (c == 1) {
                                    if (dataInputStream == null) {
                                        dataInputStream = new DataInputStream(new FileInputStream(file2.getAbsoluteFile()));
                                    }
                                    i2 = dataInputStream.read(bArr);
                                    if (i2 > 0) {
                                        if (i2 < 128) {
                                            i4 = i2;
                                            while (i4 < i3) {
                                                bArr[i4] = 26;
                                                i4++;
                                            }
                                        }
                                        j += (long) i2;
                                        this.mXmodem.sendPacket(b, bArr, 128);
                                        c = 3;
                                    } else {
                                        this.mXmodem.putData(4);
                                        c = 4;
                                    }
                                } else if (c == 2) {
                                    this.mXmodem.sendPacket(b, bArr, 128);
                                    c = 3;
                                }
                                if (this.mXmodem.callBack != null) {
                                    this.mXmodem.callBack.progress((byte) ((100 * j2) / length));
                                }
                                if (c == 4) {
                                    if (this.mXmodem.callBack != null) {
                                        this.mXmodem.callBack.success();
                                    }
                                    if (this.mXmodem.mTimerTimeOutCheck != null) {
                                        this.mXmodem.mTimerTimeOutCheck.endCheck();
                                    }
                                    Log.w(Xmodem.TAG, "upgrade mcu success " + file2.getName());
                                    exit();
                                    break;
                                }
                                if (c == 5) {
                                    if (this.mXmodem.callBack != null) {
                                        this.mXmodem.callBack.error();
                                    }
                                    if (this.mXmodem.mTimerTimeOutCheck != null) {
                                        this.mXmodem.mTimerTimeOutCheck.endCheck();
                                    }
                                    Log.w(Xmodem.TAG, "upgrade mcu error " + file2.getName());
                                    exit();
                                    break;
                                }
                            }
                        } catch (IOException | RuntimeException e7) {
                            e = e7;
                            i = 0;
                        }
                    } catch (IOException | RuntimeException e8) {
                        e = e8;
                        i = 0;
                    }
                } catch (IOException | RuntimeException e9) {
                    e = e9;
                    i = 0;
                }
                file = file2;
                i5 = i;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void exit() {
            this.mExit = true;
            this.mXmodem.mSendTask = null;
        }
    }

    public void exitUpdate() {
        SendTask sendTask = this.mSendTask;
        if (sendTask != null) {
            sendTask.exit();
            this.mSendTask = null;
        }
        TimerTimeOutCheck timerTimeOutCheck = this.mTimerTimeOutCheck;
        if (timerTimeOutCheck != null) {
            timerTimeOutCheck.removeCallbacksAndMessages(null);
            this.mTimerTimeOutCheck = null;
        }
        if (this.onCanMcuUpdateEvt != null) {
            this.onCanMcuUpdateEvt = null;
        }
        HandlerThread handlerThread = this.mHandlerThread;
        if (handlerThread != null) {
            handlerThread.quit();
            this.mHandlerThread = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x001e  */
    /* JADX WARN: Code duplicated, block: B:18:0x002d  */
    public void sendPacket(byte blockNumber, byte[] sector, int bufSize) {
        int i;
        byte bCalcCRC16;
        if (bufSize == 128) {
            int i2 = CRCType;
            if (i2 == 0) {
                bCalcCRC16 = XmodemCRC.calcCRC8(sector);
            } else {
                if (i2 == 1) {
                    bCalcCRC16 = XmodemCRC.calcCRC16(sector);
                } else {
                    i = 0;
                }
                if (CRCType == 0) {
                    try {
                        putChar((byte) 1, sector, (byte) i, (int) blockNumber, ~blockNumber);
                    } catch (IOException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                try {
                    putChar((byte) 1, sector, (short) i, blockNumber, ~blockNumber);
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            i = bCalcCRC16 & 65535;
            if (CRCType == 0) {
                putChar((byte) 1, sector, (byte) i, (int) blockNumber, ~blockNumber);
            } else {
                putChar((byte) 1, sector, (short) i, blockNumber, ~blockNumber);
            }
        }
    }

    public void send(final String filePath) {
        Log.e(TAG, "======(mSendTask == null)====" + (this.mSendTask == null));
        if (this.mSendTask == null) {
            SendTask sendTask = new SendTask(this);
            this.mSendTask = sendTask;
            sendTask.execute(filePath);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte getData() throws IOException {
        return this.receiveACK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void putData(int data) throws IOException {
        byte[] bArr = {(byte) data};
        OnCanMcuUpdateEvt onCanMcuUpdateEvt = this.onCanMcuUpdateEvt;
        if (onCanMcuUpdateEvt != null) {
            onCanMcuUpdateEvt.onUpdate(bArr);
        }
    }

    private void putChar(byte[] data, short checkSum) throws IOException {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(data.length + 2).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put(data);
        byteBufferOrder.putShort(checkSum);
        OnCanMcuUpdateEvt onCanMcuUpdateEvt = this.onCanMcuUpdateEvt;
        if (onCanMcuUpdateEvt != null) {
            onCanMcuUpdateEvt.onUpdate(byteBufferOrder.array());
        }
    }

    private void putChar(byte SOH2, byte[] data, short checkSum, int num, int num1) throws IOException {
        int length = data.length + 3;
        byte[] bArr = new byte[length];
        bArr[0] = SOH2;
        bArr[1] = (byte) num;
        bArr[2] = (byte) num1;
        ArrayCopyUtil.arraycopy(data, 0, bArr, 3, data.length);
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(length + 2).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.putShort(checkSum);
        OnCanMcuUpdateEvt onCanMcuUpdateEvt = this.onCanMcuUpdateEvt;
        if (onCanMcuUpdateEvt != null) {
            onCanMcuUpdateEvt.onUpdate(byteBufferOrder.array());
        }
    }

    private void putChar(byte SOH2, byte[] data, byte checkSum, int num, int num1) throws IOException {
        int length = data.length + 3;
        byte[] bArr = new byte[length];
        bArr[0] = SOH2;
        bArr[1] = (byte) num;
        bArr[2] = (byte) num1;
        ArrayCopyUtil.arraycopy(data, 0, bArr, 3, data.length);
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(length + 1).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.put(checkSum);
        OnCanMcuUpdateEvt onCanMcuUpdateEvt = this.onCanMcuUpdateEvt;
        if (onCanMcuUpdateEvt != null) {
            onCanMcuUpdateEvt.onUpdate(byteBufferOrder.array());
        }
    }

    public void onReceive(byte[] bytes) throws RemoteException {
        Log.e(TAG, "======onReceive====" + EventUtils.bytesToHexString(bytes));
        if (bytes.length <= 3 && bytes.length > 2) {
            int i = bytes[1] & 255;
            if (i == 2) {
                this.receiveACK = (byte) 2;
                return;
            }
            if (i == 4) {
                this.receiveACK = (byte) 4;
                synchronized (this.mSendTaskObject) {
                    this.mSendTaskObject.notify();
                }
                return;
            }
            if (i == 6) {
                this.receiveACK = (byte) 6;
                synchronized (this.mSendTaskObject) {
                    this.mSendTaskObject.notify();
                }
                return;
            }
            if (i == 21) {
                this.receiveACK = (byte) 21;
                synchronized (this.mSendTaskObject) {
                    this.mSendTaskObject.notify();
                }
                return;
            }
            if (i == 24) {
                this.receiveACK = (byte) 24;
                synchronized (this.mSendTaskObject) {
                    this.mSendTaskObject.notify();
                }
                return;
            }
            if (i != 67) {
                return;
            }
            this.receiveACK = (byte) 67;
            synchronized (this.mSendTaskObject) {
                this.mSendTaskObject.notify();
            }
        }
    }
}
