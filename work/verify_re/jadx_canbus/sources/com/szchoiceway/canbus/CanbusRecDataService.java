package com.szchoiceway.canbus;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.eventcenter.EventUtils;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class CanbusRecDataService extends Service {
    private static int HEAD_CHAR0 = 170;
    private static int HEAD_CHAR1 = 85;
    private static final String TAG = "CanbusRecDataService";
    private static CanApp mApp;
    private static OnCanProcessCmd mCanProcessCmd;
    private static OnCanProcessCmd2 mCanProcessCmd2;
    private Configuration mConfiguration;
    private SysProviderOpt mProvider = null;
    ByteBuffer bufArray = ByteBuffer.wrap(new byte[512]);
    protected Handler mProcessHandler = null;
    protected boolean mbExitRecThread = false;
    protected SysInforModule mModel = new SysInforModule();
    private int mCarType = 0;
    private String mCanDataHeader = "0x2E";

    public interface OnCanProcessCmd {
        void onConfigurationChanged(Configuration newConfig);

        void onDestroy();

        void onStartActivity(int iMode);

        void processCmd(byte[] bydata);

        void setAccSleepStatus(int iStatus);
    }

    public interface OnCanProcessCmd2 {
        void processCmd2(byte[] bydata);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override // android.app.Service
    public void onCreate() {
        Log.i(TAG, "***onCreate****");
        mApp = (CanApp) getApplication();
        this.mProvider = ((CanApp) getApplication()).getProvider();
        this.mCarType = 0;
        this.mCarType = mApp.getProvider().getRecordInteger("Sys_CarType", this.mCarType);
        this.mCanDataHeader = Settings.System.getString(getContentResolver(), "can_data_header");
        startProcessCmdThread();
        registerReceiver();
        super.onCreate();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.i(TAG, "onStartCommand");
        return 1;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
        OnCanProcessCmd onCanProcessCmd = mCanProcessCmd;
        if (onCanProcessCmd != null) {
            onCanProcessCmd.onDestroy();
        }
        Log.i(TAG, "onDestroy");
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_MSG_CAN_ALL_INFO);
        intentFilter.addAction(EventUtils.ACTION_ACC_SLEEP_STATUS_EVT);
        intentFilter.addAction(EventUtils.CAN_CAR_CONSOLE_EVT);
        registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        unregisterReceiver(this.mModel);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_MSG_CAN_ALL_INFO)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                try {
                    if (CanbusRecDataService.this.mProcessHandler != null) {
                        CanbusRecDataService.this.mProcessHandler.sendMessage(CanbusRecDataService.this.mProcessHandler.obtainMessage(0, byteArrayExtra));
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.ACTION_ACC_SLEEP_STATUS_EVT)) {
                int intExtra = intent.getIntExtra("ACC_Status", 0);
                Log.i(CanbusRecDataService.TAG, "iAccSleepStatus = " + intExtra);
                if (CanbusRecDataService.mCanProcessCmd != null) {
                    CanbusRecDataService.mCanProcessCmd.setAccSleepStatus(intExtra);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.CAN_CAR_CONSOLE_EVT)) {
                Log.i(CanbusRecDataService.TAG, EventUtils.CAN_CAR_CONSOLE_EVT);
                int intExtra2 = intent.getIntExtra("MODE", 0);
                Log.i(CanbusRecDataService.TAG, "iMode = " + intExtra2);
                if (CanbusRecDataService.mCanProcessCmd != null) {
                    CanbusRecDataService.mCanProcessCmd.onStartActivity(intExtra2);
                }
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.CanbusRecDataService.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    CanbusRecDataService.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.CanbusRecDataService.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            String str = CanbusRecDataService.this.mCanDataHeader;
                            str.hashCode();
                            switch (str) {
                                case "0x5A0xA5":
                                    int unused = CanbusRecDataService.HEAD_CHAR0 = 90;
                                    int unused2 = CanbusRecDataService.HEAD_CHAR1 = EventUtils.CARTYPE_LKSS_ES240;
                                    header5AA5(msg);
                                    break;
                                case "0xAA0x55":
                                    int unused3 = CanbusRecDataService.HEAD_CHAR0 = EventUtils.CARTYPE_Badao_HI_HI;
                                    int unused4 = CanbusRecDataService.HEAD_CHAR1 = 85;
                                    header5AA5(msg);
                                    break;
                                case "0xFD":
                                    headerFD(msg);
                                    break;
                                default:
                                    header2E(msg);
                                    break;
                            }
                        }

                        private void header5AA5(final Message msg) {
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null) {
                                Log.i(CanbusRecDataService.TAG, "bydata == null");
                                return;
                            }
                            if (bArr.length >= 2) {
                                CanbusRecDataService.this.bufArray.put(bArr, 1, bArr.length - 2);
                                CanbusRecDataService.this.bufArray.flip();
                                int i = -1;
                                int iPosition = 0;
                                boolean z = false;
                                boolean z2 = false;
                                int iPosition2 = 0;
                                while (CanbusRecDataService.this.bufArray.hasRemaining()) {
                                    int i2 = CanbusRecDataService.this.bufArray.get() & 255;
                                    if (i2 == CanbusRecDataService.HEAD_CHAR0) {
                                        if (!z && !z2) {
                                            z2 = false;
                                            z = true;
                                        } else if (!z && !z2) {
                                            z = false;
                                        } else if (!z2 && iPosition2 + 1 == CanbusRecDataService.this.bufArray.position()) {
                                            i = i2;
                                        } else if (i < 0 && CanbusRecDataService.this.bufArray.position() == iPosition2 + i + 3) {
                                            iPosition = CanbusRecDataService.this.bufArray.position();
                                            int iLimit = CanbusRecDataService.this.bufArray.limit();
                                            CanbusRecDataService.this.bufArray.position(iPosition2);
                                            CanbusRecDataService.this.bufArray.limit(iPosition);
                                            int iRemaining = CanbusRecDataService.this.bufArray.remaining();
                                            byte[] bArr2 = new byte[iRemaining];
                                            CanbusRecDataService.this.bufArray.get(bArr2, 0, iRemaining);
                                            if (checksum(bArr2)) {
                                                parseCmdEvt(bArr2);
                                            }
                                            CanbusRecDataService.this.bufArray.position(iPosition);
                                            CanbusRecDataService.this.bufArray.limit(iLimit);
                                            i = -1;
                                            z = false;
                                            z2 = false;
                                            iPosition2 = iPosition;
                                        }
                                    } else if (i2 == CanbusRecDataService.HEAD_CHAR1 && z && !z2) {
                                        iPosition2 = CanbusRecDataService.this.bufArray.position();
                                        z2 = true;
                                    } else {
                                        if (!z) {
                                        }
                                        if (!z2) {
                                        }
                                        if (i < 0) {
                                        }
                                    }
                                }
                                CanbusRecDataService.this.bufArray.position(iPosition);
                                CanbusRecDataService.this.bufArray.compact();
                                if (CanbusRecDataService.this.bufArray.remaining() < 256) {
                                    CanbusRecDataService.this.bufArray.clear();
                                }
                            }
                        }

                        private void header2E(final Message msg) {
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null) {
                                Log.i(CanbusRecDataService.TAG, "bydata == null");
                                return;
                            }
                            CanbusRecDataService.this.bufArray.put(bArr, 1, bArr.length - 2);
                            CanbusRecDataService.this.bufArray.flip();
                            int i = -1;
                            int iPosition = 0;
                            char c = 0;
                            int iPosition2 = 0;
                            while (CanbusRecDataService.this.bufArray.hasRemaining()) {
                                byte b = CanbusRecDataService.this.bufArray.get();
                                if (c == 0 && b == 46) {
                                    iPosition2 = CanbusRecDataService.this.bufArray.position();
                                } else if (c == 1 && b == 46) {
                                    iPosition2 = CanbusRecDataService.this.bufArray.position();
                                } else if (c == 1 && b != 46) {
                                    c = 2;
                                } else if (c == 2) {
                                    i = b & 255;
                                    c = 3;
                                } else if (i >= 0 && c == 3 && CanbusRecDataService.this.bufArray.position() == iPosition2 + i + 3) {
                                    iPosition = CanbusRecDataService.this.bufArray.position();
                                    int iLimit = CanbusRecDataService.this.bufArray.limit();
                                    CanbusRecDataService.this.bufArray.position(iPosition2 - 1);
                                    CanbusRecDataService.this.bufArray.limit(iPosition);
                                    int iRemaining = CanbusRecDataService.this.bufArray.remaining();
                                    byte[] bArr2 = new byte[iRemaining];
                                    CanbusRecDataService.this.bufArray.get(bArr2, 0, iRemaining);
                                    parseCmdEvt(bArr2);
                                    CanbusRecDataService.this.bufArray.position(iPosition);
                                    CanbusRecDataService.this.bufArray.limit(iLimit);
                                    i = -1;
                                    c = 0;
                                    iPosition2 = iPosition;
                                }
                                c = 1;
                            }
                            CanbusRecDataService.this.bufArray.position(iPosition);
                            CanbusRecDataService.this.bufArray.compact();
                            CanbusRecDataService.this.mbExitRecThread = true;
                            if (CanbusRecDataService.this.bufArray.remaining() < 256) {
                                CanbusRecDataService.this.bufArray.clear();
                            }
                        }

                        private void headerFD(final Message msg) {
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null) {
                                Log.i(CanbusRecDataService.TAG, "bydata == null");
                                return;
                            }
                            CanbusRecDataService.this.bufArray.put(bArr, 1, bArr.length - 2);
                            CanbusRecDataService.this.bufArray.flip();
                            int i = -1;
                            int iPosition = 0;
                            char c = 0;
                            byte b = 0;
                            int iPosition2 = 0;
                            while (CanbusRecDataService.this.bufArray.hasRemaining()) {
                                byte b2 = CanbusRecDataService.this.bufArray.get();
                                if (c == 0 && (b2 & 255) == 253) {
                                    iPosition2 = CanbusRecDataService.this.bufArray.position();
                                } else if (c == 1 && (b2 & 255) == 253) {
                                    iPosition2 = CanbusRecDataService.this.bufArray.position();
                                } else if (c == 1 && (b2 & 255) != 253) {
                                    c = 2;
                                    b = b2;
                                } else if (c == 2) {
                                    i = b & 255;
                                    c = 3;
                                } else if (i >= 0 && c == 3 && CanbusRecDataService.this.bufArray.position() == iPosition2 + i) {
                                    iPosition = CanbusRecDataService.this.bufArray.position();
                                    int iLimit = CanbusRecDataService.this.bufArray.limit();
                                    CanbusRecDataService.this.bufArray.position(iPosition2 - 1);
                                    CanbusRecDataService.this.bufArray.limit(iPosition);
                                    int iRemaining = CanbusRecDataService.this.bufArray.remaining();
                                    byte[] bArr2 = new byte[iRemaining];
                                    CanbusRecDataService.this.bufArray.get(bArr2, 0, iRemaining);
                                    parseCmdEvt(bArr2);
                                    CanbusRecDataService.this.bufArray.position(iPosition);
                                    CanbusRecDataService.this.bufArray.limit(iLimit);
                                    i = -1;
                                    c = 0;
                                    iPosition2 = iPosition;
                                }
                                c = 1;
                            }
                            CanbusRecDataService.this.bufArray.position(iPosition);
                            CanbusRecDataService.this.bufArray.compact();
                            CanbusRecDataService.this.mbExitRecThread = true;
                            if (CanbusRecDataService.this.bufArray.remaining() < 256) {
                                CanbusRecDataService.this.bufArray.clear();
                            }
                        }

                        private boolean checksum(byte[] byData) {
                            String str = CanbusRecDataService.this.mCanDataHeader;
                            str.hashCode();
                            switch (str) {
                                case "0x5A0xA5":
                                case "0xAA0x55":
                                    return checkSum5AA5(byData);
                                case "0xFD":
                                    return checksumFD(byData);
                                default:
                                    return checksum2E(byData);
                            }
                        }

                        public boolean checkSum5AA5(byte[] byData) {
                            if (byData != null && byData.length >= 2) {
                                byte b = 0;
                                for (int i = 0; i < byData.length - 1; i++) {
                                    b = (byte) (b + byData[i]);
                                }
                                if (((byte) (((byte) (b - 1)) & 255)) == byData[byData.length - 1]) {
                                    return true;
                                }
                            }
                            return false;
                        }

                        private boolean checksum2E(byte[] byData) {
                            if (byData != null && byData.length >= 2) {
                                byte b = 0;
                                for (int i = 1; i < byData.length - 1; i++) {
                                    b = (byte) (b + byData[i]);
                                }
                                if (((byte) (b ^ 255)) == byData[byData.length - 1]) {
                                    return true;
                                }
                            }
                            return false;
                        }

                        private boolean checksumFD(byte[] byData) {
                            if (byData != null && byData.length >= 2) {
                                byte b = 0;
                                for (int i = 1; i < byData.length - 1; i++) {
                                    b = (byte) (b + byData[i]);
                                }
                                if (b == ((byte) ((byData[byData.length - 1] & 255) | ((byData[byData.length - 2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)))) {
                                    return true;
                                }
                            }
                            return false;
                        }

                        public void parseCmdEvt(byte[] bybuf) {
                            if (!checksum(bybuf)) {
                                Log.i(CanbusRecDataService.TAG, "check sum =error:: " + EventUtils.bytesToHexString(bybuf));
                                return;
                            }
                            try {
                                CanbusRecDataService.this.processCmd(bybuf);
                            } catch (Exception e) {
                                Log.i(CanbusRecDataService.TAG, "processCmd error: " + e.toString());
                            }
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    public void processCmd(byte[] byData) {
        OnCanProcessCmd onCanProcessCmd = mCanProcessCmd;
        if (onCanProcessCmd != null) {
            onCanProcessCmd.processCmd(byData);
        }
        OnCanProcessCmd2 onCanProcessCmd2 = mCanProcessCmd2;
        if (onCanProcessCmd2 != null) {
            onCanProcessCmd2.processCmd2(byData);
        }
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Log.d(TAG, "onConfigurationChanged" + newConfig);
        super.onConfigurationChanged(newConfig);
        OnCanProcessCmd onCanProcessCmd = mCanProcessCmd;
        if (onCanProcessCmd != null) {
            onCanProcessCmd.onConfigurationChanged(newConfig);
        }
    }

    public static void setOnCanProcessCmd(OnCanProcessCmd onListener) {
        mCanProcessCmd = onListener;
    }

    public static void setOnCanProcessCmd2(OnCanProcessCmd2 onListener2) {
        mCanProcessCmd2 = onListener2;
    }
}
