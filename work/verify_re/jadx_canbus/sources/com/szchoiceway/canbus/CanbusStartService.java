package com.szchoiceway.canbus;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class CanbusStartService extends Service {
    public static final String ACTION_CARPLAY_MESSAGE = "com.zjinnova.zlink";
    public static final String EXTRA_CARPLAY_CMD = "command";
    public static final String EXTRA_CARPLAY_MESSAGE = "status";
    public static final String EXTRA_CARPLAY_PHONE_MODE = "phoneMode";
    public static final String EXTRA_CARPLAY_PHONE_TYPE = "phoneType";
    private static final String TAG = "CanbusStartService";
    private static final int WHAT_LOAD_ICON_APK_EVT = 1;
    private static CanApp mApp;
    protected SysInforModule mModel = new SysInforModule();
    private int mCarType = 0;
    protected int mAirSupplierID = 0;
    protected int mCustomerType = 0;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.canbus.CanbusStartService.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) throws Throwable {
            int i = msg.what;
            if (i != 0) {
                if (i != 1) {
                    return;
                }
                CanbusStartService.this.setDisplayIcon();
            } else {
                byte[] bArr = {114, 0, 0};
                bArr[1] = (byte) msg.arg1;
                CanbusStartService.this.OnHandleCanMcuKeyCmd(bArr);
            }
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override // android.app.Service
    public void onCreate() {
        Log.i(TAG, "***onCreate****");
        CanApp canApp = (CanApp) getApplication();
        mApp = canApp;
        this.mCarType = 0;
        this.mCarType = canApp.getCanCarType();
        this.mAirSupplierID = mApp.getAirSupplierID();
        this.mCustomerType = mApp.getmCustomerType();
        Log.i(TAG, "onCreate mCustomerType: " + this.mCustomerType);
        registerReceiver();
        this.mHandler.sendEmptyMessageDelayed(1, 1000L);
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
        Log.i(TAG, "onDestroy");
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_KEY_INFOR_ACTION);
        intentFilter.addAction("changeNeedSendData");
        intentFilter.addAction(ACTION_CARPLAY_MESSAGE);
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
            if (action.equals(EventUtils.MCU_KEY_INFOR_ACTION)) {
                if (Build.VERSION.SDK_INT >= 25) {
                    int intExtra = intent.getIntExtra(EventUtils.MCU_KEY_VALUE, 0);
                    Message messageObtainMessage = CanbusStartService.this.mHandler.obtainMessage();
                    messageObtainMessage.what = 0;
                    messageObtainMessage.arg1 = intExtra;
                    CanbusStartService.this.mHandler.sendMessageDelayed(messageObtainMessage, 0L);
                    return;
                }
                return;
            }
            if (action.equals("changeNeedSendData")) {
                int intExtra2 = intent.getIntExtra("changeNeedSendData_info", 0);
                if (CanbusStartService.mApp != null) {
                    CanbusStartService.mApp.setNeedSendData(intExtra2);
                    return;
                }
                return;
            }
            if (action.equals(CanbusStartService.ACTION_CARPLAY_MESSAGE)) {
                String stringExtra = intent.getStringExtra("status");
                intent.getStringExtra(CanbusStartService.EXTRA_CARPLAY_CMD);
                String stringExtra2 = intent.getStringExtra(CanbusStartService.EXTRA_CARPLAY_PHONE_MODE);
                intent.getStringExtra(CanbusStartService.EXTRA_CARPLAY_PHONE_TYPE);
                Log.d(CanbusStartService.TAG, "strStatus " + stringExtra);
                Log.d(CanbusStartService.TAG, "strPhoneMode " + stringExtra2);
                CanbusStartService.this.handleCarPlayStatus(stringExtra, stringExtra2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCarPlayStatus(String status, String phoneMode) {
        CanApp canApp;
        if ("MAIN_PAGE_SHOW".equals(status) || "MAIN_PAGE_HIDDEN".equals(status) || "EXIT".equals(status) || "CONNECTED".equals(status) || "DISCONNECT".equals(status)) {
            return;
        }
        if ("PHONE_CALL_ON".equals(status)) {
            CanApp canApp2 = mApp;
            if (canApp2 != null) {
                canApp2.setCarPlayPhoneCallStatus(true);
                return;
            }
            return;
        }
        if (!"PHONE_CALL_OFF".equals(status) || (canApp = mApp) == null) {
            return;
        }
        canApp.setCarPlayPhoneCallStatus(false);
    }

    public void OnHandleCanMcuKeyCmd(byte[] bydata) {
        int i;
        if (bydata == null || bydata.length < 3 || bydata[0] != 114) {
            return;
        }
        Log.i(TAG, "OnHandleCanMcuKeyCmd: " + EventUtils.bytesToHexString(bydata));
        byte b = bydata[1];
        if (b == -128) {
            Intent intent = new Intent("CAR_AIR_KEY_KEY");
            intent.putExtra("car_key_value", 21);
            sendBroadcastAsUser(intent, UserHandle.ALL);
            sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
        }
        if (b == 115) {
            int i2 = this.mCarType;
            if (i2 == 219 || i2 == 188) {
                Intent intent2 = new Intent("CAR_AIR_KEY_KEY");
                intent2.putExtra("car_key_value", 21);
                sendBroadcastAsUser(intent2, UserHandle.ALL);
                sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
                return;
            }
            return;
        }
        if (b == -119) {
            if (this.mAirSupplierID == 18) {
                int i3 = this.mCarType;
                if (i3 == 97 || i3 == 98) {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, 3});
                    return;
                }
                return;
            }
            return;
        }
        if (b == -118) {
            if (this.mAirSupplierID == 12 && this.mCarType == 282) {
                Intent intent3 = new Intent("android.intent.action.MAIN");
                intent3.addCategory("android.intent.category.LAUNCHER");
                intent3.putExtra("FragmentPageNum", "FragmentJeep_Pitch_Roll");
                intent3.setComponent(new ComponentName("com.szchoiceway.canbus", "com.szchoiceway.canbus.MainActivity"));
                intent3.setFlags(335544320);
                try {
                    startActivity(intent3);
                } catch (Exception unused) {
                }
                Log.i(TAG, "OnHandleCanMcuKeyCmd: MCU_KEY_CAR_Gauges == -118");
                return;
            }
            return;
        }
        if (b == 88) {
            Intent intent4 = new Intent("CAR_AIR_KEY_KEY");
            intent4.putExtra("car_key_value", 10);
            sendBroadcastAsUser(intent4, UserHandle.ALL);
            sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
            return;
        }
        if (b == 89) {
            Intent intent5 = new Intent("CAR_AIR_KEY_KEY");
            intent5.putExtra("car_key_value", 12);
            sendBroadcastAsUser(intent5, UserHandle.ALL);
            sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
            return;
        }
        switch (b) {
            case 91:
                Intent intent6 = new Intent("CAR_AIR_KEY_KEY");
                intent6.putExtra("car_key_value", 8);
                sendBroadcastAsUser(intent6, UserHandle.ALL);
                sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
                break;
            case 92:
                Intent intent7 = new Intent("CAR_AIR_KEY_KEY");
                intent7.putExtra("car_key_value", 15);
                sendBroadcastAsUser(intent7, UserHandle.ALL);
                sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
                break;
            case 93:
                Intent intent8 = new Intent("CAR_AIR_KEY_KEY");
                intent8.putExtra("car_key_value", 16);
                sendBroadcastAsUser(intent8, UserHandle.ALL);
                sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
                break;
            case 94:
                Intent intent9 = new Intent("CAR_AIR_KEY_KEY");
                intent9.putExtra("car_key_value", 7);
                sendBroadcastAsUser(intent9, UserHandle.ALL);
                sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
                break;
            case 95:
                Intent intent10 = new Intent("CAR_AIR_KEY_KEY");
                intent10.putExtra("car_key_value", 0);
                sendBroadcastAsUser(intent10, UserHandle.ALL);
                sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
                break;
            case 96:
                Intent intent11 = new Intent("CAR_AIR_KEY_KEY");
                intent11.putExtra("car_key_value", 5);
                sendBroadcastAsUser(intent11, UserHandle.ALL);
                sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
                break;
            case 97:
                Intent intent12 = new Intent("CAR_AIR_KEY_KEY");
                intent12.putExtra("car_key_value", 6);
                sendBroadcastAsUser(intent12, UserHandle.ALL);
                sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
                break;
            case 98:
                Intent intent13 = new Intent("CAR_AIR_KEY_KEY");
                intent13.putExtra("car_key_value", 2);
                sendBroadcastAsUser(intent13, UserHandle.ALL);
                if (this.mCustomerType != 53) {
                    sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
                }
                break;
            case 99:
                Intent intent14 = new Intent("CAR_AIR_KEY_KEY");
                intent14.putExtra("car_key_value", 1);
                sendBroadcastAsUser(intent14, UserHandle.ALL);
                if (this.mCustomerType != 53) {
                    sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
                }
                break;
            case 100:
                Intent intent15 = new Intent("CAR_AIR_KEY_KEY");
                intent15.putExtra("car_key_value", 3);
                sendBroadcastAsUser(intent15, UserHandle.ALL);
                sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
                break;
            case 101:
                Intent intent16 = new Intent("CAR_AIR_KEY_KEY");
                intent16.putExtra("car_key_value", 4);
                sendBroadcastAsUser(intent16, UserHandle.ALL);
                sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
                break;
            default:
                switch (b) {
                    case 117:
                        if (this.mAirSupplierID == 18) {
                            int i4 = this.mCarType;
                            if (i4 == 97 || i4 == 98) {
                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, 1});
                            }
                        }
                        break;
                    case 118:
                        if (this.mAirSupplierID == 18) {
                            int i5 = this.mCarType;
                            if (i5 == 97 || i5 == 98) {
                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, 2});
                            }
                        }
                        break;
                    case 119:
                        if (this.mAirSupplierID == 18 && ((i = this.mCarType) == 97 || i == 98)) {
                            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, 5});
                        } else {
                            sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
                        }
                        break;
                }
                break;
        }
    }

    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr = new byte[length];
        bArr[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr[i3]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            mApp.getEvtService().sendCanbusData(bArr2);
            Log.i(TAG, "sendCanbusData == " + EventUtils.bytesToHexString(bArr));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayIcon() throws Throwable {
        Log.i(TAG, "setDisplayIcon mApp.getmCustomerType(): " + mApp.getmCustomerType());
        CanApp canApp = mApp;
        if (canApp != null && canApp.getConfig() != null && mApp.getmCustomerType() == 53) {
            mApp.getConfig().loadConfig(mApp.getCanCarType(), mApp.getAirSupplierID(), mApp.getmCustomerType(), mApp.getCarYear());
            Log.i(TAG, "setDisplayIcon getNaviBarType(): " + mApp.getConfig().getNaviBarType());
            return;
        }
        CanApp canApp2 = mApp;
        if (canApp2 != null && canApp2.getConfig() != null && Build.VERSION.SDK_INT > 33) {
            mApp.getConfig().loadConfig(mApp.getCanCarType(), mApp.getAirSupplierID(), mApp.getmCustomerType(), mApp.getCarYear());
            Log.i(TAG, "setDisplayIcon getNaviBarType(): " + mApp.getConfig().getNaviBarType());
            if (mApp.getConfig().getNaviBarType() != 0) {
                displayIcon(false, "com.szchoiceway.canbus", "com.szchoiceway.canbus.CarAirActivity");
                return;
            } else {
                displayIcon(true, "com.szchoiceway.canbus", "com.szchoiceway.canbus.CarAirActivity");
                return;
            }
        }
        displayIcon(true, "com.szchoiceway.canbus", "com.szchoiceway.canbus.CarAirActivity");
    }

    private void displayIcon(boolean hide, String packageNeme, String className) {
        Log.i(TAG, "displayIcon hide: " + hide);
        getPackageManager().setComponentEnabledSetting(new ComponentName(packageNeme, className), hide ? 2 : 1, 1);
    }
}
