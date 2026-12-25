package com.szchoiceway.eventcenter.AccEvent;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import com.szchoiceway.eventcenter.DebugLog;

/* JADX INFO: loaded from: classes.dex */
public class AccRev {
    public static final int IDLE = 0;
    private static final int MSG_DO_ACC = 1;
    public static final int ONING = 2;
    public static final int ON_START = 1;
    public static final int OVER_START = 3;
    private static final String TAG = "AccRev";
    private int mAccState;
    private Context mContext;
    private Handler mHandler;
    private HandlerThread mHandlerThread;
    private Object mAccLock = new Object();
    int accState = 1;
    long accOnOffStartCount = 0;

    public AccRev(Context context) {
        this.mContext = context;
        if (this.mHandlerThread == null) {
            HandlerThread handlerThread = new HandlerThread("AccRec");
            this.mHandlerThread = handlerThread;
            handlerThread.start();
        }
        this.mHandler = new Handler(this.mHandlerThread.getLooper()) { // from class: com.szchoiceway.eventcenter.AccEvent.AccRev.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 1) {
                    return;
                }
                AccRev.this.doAcc(message.arg1);
            }
        };
    }

    private void doAccOn() {
        new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.AccEvent.AccRev.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (AccRev.this.mAccLock) {
                    AccRev.this.mAccState = 1;
                    Utils.accOn(AccRev.this.mContext);
                    AccRev.this.mAccState = 0;
                }
            }
        }).start();
    }

    private void doAccOver() {
        DebugLog.d(TAG, "AccRev::doAccOver. ");
        new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.AccEvent.AccRev.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (AccRev.this.mAccLock) {
                    AccRev.this.mAccState = 3;
                    Utils.standby(AccRev.this.mContext);
                    AccRev.this.mAccState = 0;
                }
            }
        }).start();
    }

    public void doAcc(int i) {
        DebugLog.d(TAG, "AccRev::doAcc. state:" + i + "; mAccState:" + this.mAccState);
        if (i == 1) {
            int i2 = this.mAccState;
            if (i2 == 0) {
                doAccOn();
                this.accState = 1;
                this.accOnOffStartCount = SystemClock.elapsedRealtime();
                return;
            } else {
                if (i2 != 3) {
                    return;
                }
                Message message = new Message();
                message.what = 1;
                message.arg1 = i;
                this.mHandler.sendMessageDelayed(message, 500L);
                return;
            }
        }
        if (i == 0) {
            int i3 = this.mAccState;
            if (i3 == 0) {
                doAccOver();
                this.accState = 0;
                this.accOnOffStartCount = SystemClock.elapsedRealtime();
            } else if (i3 == 1 || i3 == 2) {
                Message message2 = new Message();
                message2.what = 1;
                message2.arg1 = i;
                this.mHandler.sendMessageDelayed(message2, 500L);
            }
        }
    }
}
