package com.szchoiceway.eventcenter;

import android.os.SystemProperties;
import android.os.UEventObserver;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class AccObserver extends UEventObserver {
    private static final String ACC_STATE_PATH = "/sys/class/gpio-detection/car-reverse/status";
    private static final String ACC_UEVENT_MATCH = "DEVPATH=/devices/virtual/gpio-detection/car-acc";
    private static final int MAX_DELAY = 10;
    private static final String TAG = "AccObserver";
    private final Object mLock = new Object();
    private int mAccState = 49;
    private int mBackcarState = 49;
    private int mCheckDelay = 0;
    private String mStrAccState = "0";
    private Thread mGPIOMonitor = new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.AccObserver.1
        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    String str = SystemProperties.get("sys.gotoSleep.state");
                    if (str != null && str.length() > 0 && !AccObserver.this.mStrAccState.equals(str)) {
                        if ("1".equals(str)) {
                            if (AccObserver.this.mCheckDelay == 0) {
                                AccObserver.this.onAccEvent(0);
                                AccObserver.this.mStrAccState = str;
                            }
                        } else {
                            AccObserver.this.onAccEvent(1);
                            AccObserver.this.mStrAccState = str;
                            AccObserver.this.mCheckDelay = 10;
                        }
                    }
                    if (AccObserver.this.mCheckDelay > 0) {
                        AccObserver.access$110(AccObserver.this);
                    }
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            }
        }
    });

    abstract void onAccEvent(int i);

    public void onUEvent(UEventObserver.UEvent uEvent) {
    }

    static /* synthetic */ int access$110(AccObserver accObserver) {
        int i = accObserver.mCheckDelay;
        accObserver.mCheckDelay = i - 1;
        return i;
    }

    private String getState(String str, String str2) {
        String str3;
        char[] charArray = str.toCharArray();
        if (str.contains(str2)) {
            str3 = "";
            for (int iIndexOf = str.indexOf(str2) + str2.length(); charArray[iIndexOf] != ','; iIndexOf++) {
                if (charArray[iIndexOf] != '=') {
                    str3 = str3 + charArray[iIndexOf];
                }
            }
        } else {
            str3 = "";
        }
        return str3.replace(" ", "");
    }

    public void startObserving() {
        startObserving(ACC_UEVENT_MATCH);
        Log.d(TAG, "startObserving");
        this.mGPIOMonitor.start();
    }
}
