package com.szchoiceway.canbus.CanParase;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class DaoJunCanParase implements OnCanParaseListener {
    private static final int DT_AIR_INFOR = 33;
    private static final int DT_VERSION_INFOR = 48;
    private static final String TAG = "DaoJunCanParase";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_GET_CAN_A6_DATA_EVT = 0;
    public static final String ZXW_CAN_WHEEL_TRACK_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT";
    public static final String ZXW_CAN_WHEEL_TRACK_EVT_EXTRA = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA";
    private static CanApp mApp;
    private static byte[] mRadarDataold = new byte[10];
    private static int m_iWheelTrackData;
    public static byte mbyDoorData;
    public static byte mbyDoorDataOld;
    private VWCanBoxReceiver mAirBoxModule;
    private int mAirSupplierID;
    private int mCarType;
    private int mCustomerType;
    private int mLogoType;
    private boolean mPowerLiftgate;
    private SysProviderOpt mProvider;
    private Context mSrv;
    byte[] mAirData = new byte[8];
    byte[] mAirData_Crown = new byte[5];
    byte[] mAirData_Crown_other = new byte[5];
    private ByteBuffer bufCanData = ByteBuffer.wrap(new byte[512]);
    private ByteBuffer bufAirData = ByteBuffer.wrap(new byte[512]);
    private boolean mInRightAuxMode = false;
    boolean mRadarOnOff = false;
    protected boolean mbExitRecThread = false;
    protected Handler mProcessHandler = null;
    byte[] mSpeedData = new byte[3];
    byte mDoorState = 0;
    private boolean mInAirBoxUpgradeMode = false;
    private boolean mbLeftBeltOn = false;
    private boolean mbRightBeltOn = false;
    private boolean bYouTaiCar = false;
    private boolean bInRightSightMode = false;
    private boolean bInRightSightModeBK = false;
    private boolean mFirstTimer = true;
    protected Handler mMyRunableHandler = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.DaoJunCanParase.3
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            byte[] bArr;
            if (msg.what == 0 && (bArr = (byte[]) msg.obj) != null) {
                try {
                    if (DaoJunCanParase.mApp != null && DaoJunCanParase.mApp.getEvtService() != null && DaoJunCanParase.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                byte[] bArr2 = new byte[bArr.length - 1];
                ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 0, bArr.length - 1);
                DaoJunCanParase.this.recAirData(bArr2);
            }
        }
    };

    public static int BIT_OFF(int val, int pos) {
        return val & (~(1 << pos));
    }

    public static int BIT_ON(int val, int pos) {
        return val | (1 << pos);
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void enableBackcarMode(boolean enable) {
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public boolean isInRightAuxMode() {
        return false;
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void refreshCanInfor() {
    }

    public DaoJunCanParase(Context srv) {
        this.mSrv = null;
        this.mAirBoxModule = null;
        this.mAirSupplierID = 0;
        this.mProvider = null;
        this.mCarType = 0;
        this.mLogoType = 0;
        this.mCustomerType = 0;
        this.mPowerLiftgate = false;
        this.mSrv = srv;
        mApp = (CanApp) srv.getApplicationContext();
        this.mAirBoxModule = new VWCanBoxReceiver();
        CanApp canApp = mApp;
        if (canApp != null) {
            SysProviderOpt provider = canApp.getProvider();
            this.mProvider = provider;
            provider.updateRecord(SysProviderOpt.CAN_XFY_AIR_BOX_VER, "");
            this.mCarType = this.mProvider.getRecordInteger("Sys_CarType", this.mCarType);
            this.mLogoType = this.mProvider.getRecordInteger("Sys_LogoType", this.mLogoType);
            this.mCustomerType = this.mProvider.getRecordInteger("Sys_CustomerType", this.mCustomerType);
            this.mPowerLiftgate = this.mProvider.getRecordBoolean("Sys_Power_liftgate", this.mPowerLiftgate);
        }
        this.mLogoType = this.mProvider.getRecordInteger("Sys_LogoType", this.mLogoType);
        this.mAirSupplierID = this.mProvider.getRecordInteger("Sys_camry_air_Supplier_id", this.mAirSupplierID);
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void initCanInfor() {
        startMyRunableThread();
        startProcessCmdThread();
        VWCanBoxReceiver vWCanBoxReceiver = this.mAirBoxModule;
        if (vWCanBoxReceiver != null) {
            vWCanBoxReceiver.registerReceiver();
        }
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void uninCanInfor() {
        VWCanBoxReceiver vWCanBoxReceiver = this.mAirBoxModule;
        if (vWCanBoxReceiver != null) {
            vWCanBoxReceiver.unregisterReceiver();
        }
    }

    public boolean isLeftBeltOn() {
        return this.mbLeftBeltOn;
    }

    public boolean isRightBeltOn() {
        return this.mbRightBeltOn;
    }

    public boolean isAirBoxUpgradeMode() {
        return this.mInAirBoxUpgradeMode;
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void recCanData(byte[] bydata) {
        Log.i(TAG, "recCanData " + EventUtils.bytesToHexString(bydata));
    }

    private boolean checkSum(byte[] byData) {
        if (byData != null && byData.length >= 2) {
            byte b = 0;
            for (int i = 0; i < byData.length - 1; i++) {
                b = (byte) (b + byData[i]);
            }
            if (((byte) ((b & 255) - 1)) == byData[byData.length - 1]) {
                return true;
            }
        }
        return false;
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.CanParase.DaoJunCanParase.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    DaoJunCanParase.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.DaoJunCanParase.1.1
                        public void processCmd(byte[] bydata) {
                        }

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                DaoJunCanParase.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                DaoJunCanParase.this.parseCmdEvtNew(bArr);
                            } catch (Exception e) {
                                Log.i(DaoJunCanParase.TAG, "processCmd error: " + e.toString());
                            }
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    public void stopProcessCmdThread() {
        Handler handler = this.mProcessHandler;
        if (handler != null) {
            handler.sendEmptyMessage(256);
        }
    }

    public void recAirData(byte[] bydata) {
        recCanData2E(bydata);
    }

    public void SendAck() {
        byte[] bArr = {13, 0, 0};
        bArr[0] = 8;
        ArrayCopyUtil.arraycopy(new byte[]{-1}, 0, bArr, 2, 1);
        CanApp canApp = mApp;
        if (canApp == null || canApp.getEvtService() == null) {
            return;
        }
        try {
            mApp.getEvtService().sendCanbusUpgradeData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public boolean checkSumNew(byte[] byData) {
        if (byData != null && byData.length >= 2) {
            byte b = 0;
            for (int i = 0; i < byData.length - 1; i++) {
                b = (byte) (b + byData[i]);
            }
            if (((byte) (b ^ 255)) == byData[byData.length - 1]) {
                return true;
            }
        }
        return false;
    }

    public void parse2ECmdEvt(byte[] byData) {
        if (byData.length <= 0) {
            return;
        }
        try {
            Handler handler = this.mProcessHandler;
            if (handler != null) {
                this.mProcessHandler.sendMessage(handler.obtainMessage(byData[1], byData));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseCmdEvtNew(byte[] byData) {
        if (byData.length < 2) {
            return;
        }
        Log.i(TAG, "parseCmdEvtNew: " + EventUtils.bytesToHexString(byData));
        int i = byData[0] & 255;
        if (i == 48 || i == 33) {
            if (i == 48) {
                onHandleCytVersion(byData);
                return;
            }
            byte[] bArr = new byte[byData.length + 3];
            bArr[0] = EventUtils.CMD_CANBUS_ALL_ADD;
            bArr[1] = 46;
            bArr[byData.length + 2] = 34;
            ArrayCopyUtil.arraycopy(byData, 0, bArr, 2, byData.length);
            EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_MSG_CAN_ALL_INFO, bArr);
        }
    }

    private void onHandleCytVersion(byte[] bydata) {
        Log.i(TAG, "onHandleCytVersion: " + EventUtils.bytesToHexString(bydata));
        if (bydata.length >= 8) {
            String str = new String(bydata, 3, bydata.length - 4);
            Log.i(TAG, "strMcuVer: " + str);
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            try {
                mApp.getEvtService().SetCanVer2(str);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public byte[] getAirData(int dataType, byte[] byData) {
        if (byData != null && byData.length > 0) {
            byte[] bArr = this.mAirData;
            ArrayCopyUtil.arraycopy(bArr, 0, byData, 0, Math.min(byData.length, bArr.length));
        }
        return this.mAirData;
    }

    public void startMyRunableThread() {
        if (this.mMyRunableHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.CanParase.DaoJunCanParase.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    DaoJunCanParase.this.mMyRunableHandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.DaoJunCanParase.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null) {
                                return;
                            }
                            try {
                                if (DaoJunCanParase.mApp != null && DaoJunCanParase.mApp.getEvtService() != null && DaoJunCanParase.mApp.getEvtService().isCanUpgradeMode()) {
                                    return;
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            byte[] bArr2 = new byte[bArr.length - 1];
                            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 0, bArr.length - 1);
                            DaoJunCanParase.this.recAirData(bArr2);
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    private class VWCanBoxReceiver extends BroadcastReceiver {
        private boolean register;

        private VWCanBoxReceiver() {
            this.register = false;
        }

        public void registerReceiver() {
            if (this.register) {
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(EventUtils.MCU_MSG_CAN_ATADATA);
            this.register = true;
            if (DaoJunCanParase.this.mSrv != null) {
                DaoJunCanParase.this.mSrv.registerReceiver(this, intentFilter);
            }
        }

        public void unregisterReceiver() {
            if (this.register) {
                if (DaoJunCanParase.this.mSrv != null) {
                    DaoJunCanParase.this.mSrv.unregisterReceiver(this);
                }
                this.register = false;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(EventUtils.MCU_MSG_CAN_ATADATA)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                try {
                    if (DaoJunCanParase.this.mMyRunableHandler != null) {
                        DaoJunCanParase.this.mMyRunableHandler.sendMessage(DaoJunCanParase.this.mMyRunableHandler.obtainMessage(byteArrayExtra[1], byteArrayExtra));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void recCanData2E(byte[] bydata) {
        if (bydata.length >= 2) {
            this.bufAirData.put(bydata, 1, bydata.length - 1);
            this.bufAirData.flip();
            byte b = -1;
            int iPosition = 0;
            boolean z = false;
            int iPosition2 = 0;
            while (this.bufAirData.hasRemaining()) {
                byte b2 = this.bufAirData.get();
                if ((b2 & 255) == 46 && !z) {
                    iPosition2 = this.bufAirData.position();
                    z = true;
                } else if (z && iPosition2 + 2 == this.bufAirData.position()) {
                    b = b2;
                } else if (b >= 0 && this.bufAirData.position() == iPosition2 + b + 3) {
                    iPosition = this.bufAirData.position();
                    int iLimit = this.bufAirData.limit();
                    this.bufAirData.position(iPosition2);
                    this.bufAirData.limit(iPosition);
                    int iRemaining = this.bufAirData.remaining();
                    byte[] bArr = new byte[iRemaining];
                    this.bufAirData.get(bArr, 0, iRemaining);
                    if (checkSumNew(bArr)) {
                        parse2ECmdEvt(bArr);
                    }
                    this.bufAirData.position(iPosition);
                    this.bufAirData.limit(iLimit);
                    b = -1;
                    z = false;
                    iPosition2 = iPosition;
                }
            }
            this.bufAirData.position(iPosition);
            this.bufAirData.compact();
            if (this.bufAirData.remaining() < 256) {
                this.bufAirData.clear();
            }
        }
    }

    public static byte[] intToBytes2(int n) {
        byte[] bArr = new byte[4];
        for (int i = 0; i < 4; i++) {
            bArr[i] = (byte) ((n >> (24 - (i * 8))) & 255);
        }
        return bArr;
    }

    public static void sendBroadcastCanKeyExtra(Context context, String action, int iExtraData) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra("com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA", iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void sendBroadcastCanDataExtra(Context context, String action, String extra, int iExtraData) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra(extra, iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendAirBoxData(byte[] data) {
        byte[] bArr = new byte[data.length + 1];
        bArr[0] = 48;
        ArrayCopyUtil.arraycopy(data, 0, bArr, 1, data.length);
        CanApp canApp = mApp;
        if (canApp == null || canApp.getEvtService() == null) {
            return;
        }
        try {
            mApp.getEvtService().sendCanbusUpgradeData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
