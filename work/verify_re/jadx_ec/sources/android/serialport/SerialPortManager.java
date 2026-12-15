package android.serialport;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SerialPortManager {
    private static final String TAG = "SerialPortManager";
    private List<byte[]> bytesTmp;
    private int checkTag;
    private OutputStream mOutputStream;
    private SerialReadThread mReadThread;
    private SerialPort mSerialPort;
    private HandlerThread mWriteThread;

    private static class InstanceHolder {
        public static SerialPortManager sManager = new SerialPortManager();

        private InstanceHolder() {
        }
    }

    public static SerialPortManager instance() {
        return InstanceHolder.sManager;
    }

    private SerialPortManager() {
        this.checkTag = 0;
        this.bytesTmp = new ArrayList();
    }

    public SerialPort open(Handler handler, Device device) {
        Log.e(TAG, device.getBaudrate() + "======");
        return open(handler, device.getPath(), device.getBaudrate());
    }

    public SerialPort open(Handler handler, String str, String str2) {
        if (this.mSerialPort != null) {
            close();
        }
        try {
            this.mSerialPort = new SerialPort(new File(str), Integer.parseInt(str2), 0);
            SerialReadThread serialReadThread = new SerialReadThread(handler, this.mSerialPort.getInputStream());
            this.mReadThread = serialReadThread;
            serialReadThread.start();
            this.mOutputStream = this.mSerialPort.getOutputStream();
            HandlerThread handlerThread = new HandlerThread("write-thread");
            this.mWriteThread = handlerThread;
            handlerThread.start();
            return this.mSerialPort;
        } catch (Throwable th) {
            Log.e(TAG, "打开串口失败", th);
            close();
            return null;
        }
    }

    public void close() {
        SerialReadThread serialReadThread = this.mReadThread;
        if (serialReadThread != null) {
            serialReadThread.close();
        }
        OutputStream outputStream = this.mOutputStream;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        HandlerThread handlerThread = this.mWriteThread;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        SerialPort serialPort = this.mSerialPort;
        if (serialPort != null) {
            serialPort.close();
            this.mSerialPort = null;
        }
    }

    public synchronized void sendData(byte[] bArr) throws Exception {
        try {
            OutputStream outputStream = this.mOutputStream;
            if (outputStream != null) {
                outputStream.write(bArr);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void sendDataEx(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        byte[] bArr2 = new byte[bArr.length + 5];
        bArr2[0] = 13;
        bArr2[1] = 10;
        bArr2[2] = (byte) ((bArr.length + 1) & 255);
        byte b = bArr2[2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = i + 3;
            bArr2[i2] = bArr[i];
            b = (byte) (b + bArr2[i2]);
        }
        bArr2[bArr.length + 3] = (byte) (~b);
        bArr2[bArr.length + 4] = 0;
        try {
            this.mOutputStream.write(bArr2);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
