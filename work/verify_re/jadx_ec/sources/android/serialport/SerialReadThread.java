package android.serialport;

import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.szchoiceway.eventcenter.EventUtils;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class SerialReadThread extends Thread {
    private static final String TAG = "SerialReadThread";
    ByteBuffer bufArray = ByteBuffer.wrap(new byte[2048]);
    private Handler mHandler;
    private BufferedInputStream mInputStream;

    public SerialReadThread(Handler handler, InputStream inputStream) {
        this.mInputStream = new BufferedInputStream(inputStream);
        this.mHandler = handler;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Log.d(TAG, "开始读线程");
        byte[] bArr = new byte[4096];
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Arrays.fill(bArr, (byte) 0);
                if (this.mInputStream.available() > 0) {
                    int i = this.mInputStream.read(bArr);
                    byte[] bArrCopyOf = new byte[i];
                    if (Build.VERSION.SDK_INT > 29) {
                        bArrCopyOf = Arrays.copyOf(bArr, i);
                    } else {
                        System.arraycopy(bArr, 0, bArrCopyOf, 0, i);
                    }
                    parseRxData(bArrCopyOf, i);
                } else {
                    SystemClock.sleep(1L);
                }
            } catch (IOException e) {
                Log.e(TAG, "读取数据失败", e);
            }
        }
        Log.e(TAG, "结束读进程");
    }

    public void parseRxData(byte[] bArr, int i) {
        this.bufArray.put(bArr, 0, i);
        this.bufArray.flip();
        int i2 = -1;
        i2 = -1;
        int iPosition = 0;
        boolean z = false;
        boolean z2 = false;
        int iPosition2 = 0;
        while (this.bufArray.hasRemaining()) {
            byte b = this.bufArray.get();
            if (b == 13) {
                if (!z && !z2) {
                    z = true;
                    z2 = false;
                } else if (!z && !z2) {
                    z = false;
                } else if (!z2 && i2 == -1) {
                    i2 = b & EventUtils.CAR_AIR_KEY_NONE;
                    if (i2 < 0 || i2 >= 255) {
                        z = false;
                        z2 = false;
                    } else {
                        iPosition2 = this.bufArray.position();
                    }
                } else if (i2 < 0 && this.bufArray.position() == iPosition2 + i2) {
                    iPosition = this.bufArray.position();
                    int iLimit = this.bufArray.limit();
                    this.bufArray.position(iPosition2);
                    this.bufArray.limit(iPosition);
                    parseCmdEvt(this.bufArray);
                    this.bufArray.position(iPosition);
                    this.bufArray.limit(iLimit);
                    iPosition2 = iPosition;
                    z = false;
                    z2 = false;
                }
            } else if (b == 10 && z && !z2) {
                z2 = true;
            } else {
                if (!z) {
                }
                if (!z2) {
                }
                if (i2 < 0) {
                }
            }
        }
        this.bufArray.position(iPosition);
        this.bufArray.compact();
        if (this.bufArray.remaining() < 512) {
            this.bufArray.clear();
        }
    }

    private String doDataTransfer(String str, int i) {
        while (str.length() >= i) {
            String strSubstring = str.substring(0, i);
            Message message = new Message();
            message.obj = strSubstring;
            message.what = 4;
            this.mHandler.sendMessage(message);
            str = str.length() == i ? "" : str.substring(i);
        }
        return str;
    }

    private void parseCmdEvt(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= 0) {
            return;
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.get(bArr, 0, iRemaining);
        Message message = new Message();
        message.obj = bArr;
        message.what = 0;
        this.mHandler.sendMessage(message);
    }

    public void close() {
        try {
            try {
                this.mInputStream.close();
            } catch (IOException e) {
                Log.e(TAG, "异常", e);
            }
        } finally {
            super.interrupt();
        }
    }
}
