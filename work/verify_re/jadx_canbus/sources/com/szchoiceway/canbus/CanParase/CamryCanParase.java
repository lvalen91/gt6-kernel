package com.szchoiceway.canbus.CanParase;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class CamryCanParase implements OnCanParaseListener {
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_RADAR_INFO_CYT_H6 = 3;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 53;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final int DT_AIR_INFOR = 115;
    private static final int DT_CAR_INFOR = 114;
    private static final int DT_CAR_LIGHT = 24;
    private static final int DT_CROWN_AIR_INFOR = 40;
    private static final int DT_CROWN_AIR_INFOR_OTHER = 56;
    private static final int DT_CYT_VERSION_INFOR = 87;
    private static final int DT_RADAR_INFOR = 66;
    private static final int DT_SPEED_INFOR = 19;
    private static final int DT_VER_INOFOR = 97;
    private static final int DT_XFY_AIR_INFOR = 85;
    private static final String TAG = "CamryCanParase";
    public static final int VW_CAN_MODE_AM1 = 4;
    public static final int VW_CAN_MODE_AM2 = 5;
    public static final int VW_CAN_MODE_AUX = 12;
    public static final int VW_CAN_MODE_CAMERA = 16;
    public static final int VW_CAN_MODE_CD = 6;
    public static final int VW_CAN_MODE_DVB = 20;
    public static final int VW_CAN_MODE_DVD = 7;
    public static final int VW_CAN_MODE_DVDC = 15;
    public static final int VW_CAN_MODE_FM1 = 1;
    public static final int VW_CAN_MODE_FM2 = 2;
    public static final int VW_CAN_MODE_FM3 = 3;
    public static final int VW_CAN_MODE_IPOD = 11;
    public static final int VW_CAN_MODE_MCARD = 14;
    public static final int VW_CAN_MODE_NAVI = 9;
    public static final int VW_CAN_MODE_OBDII = 18;
    public static final int VW_CAN_MODE_OFF = 0;
    public static final int VW_CAN_MODE_PHONE = 10;
    public static final int VW_CAN_MODE_RADIO_DISK = 32;
    public static final int VW_CAN_MODE_RADIO_USB1 = 33;
    public static final int VW_CAN_MODE_RADIO_USB2 = 34;
    public static final int VW_CAN_MODE_TPMS = 17;
    public static final int VW_CAN_MODE_TV = 8;
    public static final int VW_CAN_MODE_USB = 13;
    public static final int VW_CAN_MODE_XM = 19;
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
    private boolean isXFYCanBox = false;
    private boolean isXFYCanVerRec = false;
    private boolean bYouTaiCar = false;
    private boolean bInRightSightMode = false;
    private boolean bInRightSightModeBK = false;
    private boolean mFirstTimer = true;
    private long mCurTick = 0;
    protected Handler mMyRunableHandler = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.CamryCanParase.3
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 0) {
                byte[] bArr = (byte[]) msg.obj;
                if (bArr == null) {
                    return;
                }
                try {
                    if (CamryCanParase.mApp != null && CamryCanParase.mApp.getEvtService() != null && CamryCanParase.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                byte[] bArr2 = new byte[bArr.length - 1];
                ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 0, bArr.length - 1);
                CamryCanParase.this.recAirData(bArr2);
                return;
            }
            if (i != 4146) {
                return;
            }
            if (CamryCanParase.this.mSrv != null && CamryCanParase.this.mCarType != 55 && CamryCanParase.this.mCarType != 56 && CamryCanParase.this.mCarType != 21 && CamryCanParase.this.mCarType != 23 && CamryCanParase.this.mCarType != 168 && CamryCanParase.this.mCarType != 169 && CamryCanParase.this.mCarType != 92 && CamryCanParase.this.mCarType != 93 && CamryCanParase.this.mLogoType != 193 && CamryCanParase.this.mLogoType != 192 && CamryCanParase.this.mLogoType != 166 && CamryCanParase.this.mAirSupplierID != 1) {
                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                intent.putExtra(EventUtils.CAR_DOOR_DATA, CamryCanParase.mbyDoorData);
                CamryCanParase.this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
            }
            Log.i(CamryCanParase.TAG, "***mbyDoorData***" + ((int) CamryCanParase.mbyDoorData));
            CamryCanParase.this.mhandler.removeMessages(4146);
        }
    };

    public static int BIT_OFF(int val, int pos) {
        return val & (~(1 << pos));
    }

    public static int BIT_ON(int val, int pos) {
        return val | (1 << pos);
    }

    private void onRadarInforEvt(byte[] byData) {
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

    public CamryCanParase(Context srv) {
        int i;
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
        int recordInteger = this.mProvider.getRecordInteger("Sys_camry_air_Supplier_id", this.mAirSupplierID);
        this.mAirSupplierID = recordInteger;
        int i2 = this.mCarType;
        if (i2 == 43 || i2 == 42) {
            int i3 = this.mLogoType;
            if (i3 != 136 && i3 != 137) {
                this.mhandler.sendEmptyMessageDelayed(4146, 2000L);
            }
        } else if (recordInteger == 10 && ((i = this.mLogoType) == 61 || i == 62 || i == 313 || i == 312 || i == 75 || i == 74 || i == 73)) {
            this.mhandler.sendEmptyMessageDelayed(4146, 2000L);
        }
        if (this.mAirSupplierID == 5) {
            enableXFYCanBox(true);
        }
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

    public void enableXFYCanBox(boolean enable) {
        int i;
        int i2;
        int i3;
        this.isXFYCanBox = enable;
        if (enable) {
            if ((this.mCustomerType == 2 && ((i3 = this.mCarType) == 21 || i3 == 23)) || (i = this.mLogoType) == 179 || i == 178 || (i2 = this.mCarType) == 172 || i2 == 173 || i2 == 171 || i == 193 || i == 192 || i == 166) {
                return;
            }
            this.mhandler.sendEmptyMessageDelayed(4146, 2000L);
        }
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void recCanData(byte[] bydata) {
        Log.i(TAG, "recCanData " + EventUtils.bytesToHexString(bydata));
        if (bydata.length >= 2) {
            this.bufCanData.put(bydata, 1, bydata.length - 1);
            this.bufCanData.flip();
            byte b = -1;
            int iPosition = 0;
            boolean z = false;
            boolean z2 = false;
            int iPosition2 = 0;
            while (this.bufCanData.hasRemaining()) {
                byte b2 = this.bufCanData.get();
                int i = b2 & 255;
                if (i == 170) {
                    if (!z && !z2) {
                        z2 = false;
                        z = true;
                    } else if (!z && !z2) {
                        z = false;
                    } else if (!z2 && iPosition2 + 1 == this.bufCanData.position()) {
                        b = b2;
                    } else if (b < 0 && this.bufCanData.position() == iPosition2 + b + 4) {
                        iPosition = this.bufCanData.position();
                        int iLimit = this.bufCanData.limit();
                        this.bufCanData.position(iPosition2);
                        this.bufCanData.limit(iPosition);
                        int iRemaining = this.bufCanData.remaining();
                        byte[] bArr = new byte[iRemaining];
                        this.bufCanData.get(bArr, 0, iRemaining);
                        parseCmdEvt(bArr);
                        this.bufCanData.position(iPosition);
                        this.bufCanData.limit(iLimit);
                        b = -1;
                        z = false;
                        z2 = false;
                        iPosition2 = iPosition;
                    }
                } else if (i == 85 && z && !z2) {
                    iPosition2 = this.bufCanData.position();
                    z2 = true;
                } else {
                    if (!z) {
                    }
                    if (!z2) {
                    }
                    if (b < 0) {
                    }
                }
            }
            this.bufCanData.position(iPosition);
            this.bufCanData.compact();
            if (this.bufCanData.remaining() < 256) {
                this.bufCanData.clear();
            }
        }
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.CanParase.CamryCanParase.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    CamryCanParase.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.CamryCanParase.1.1
                        public void processCmd(byte[] bydata) {
                        }

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                CamryCanParase.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                CamryCanParase.this.parseCmdEvtNew(bArr);
                            } catch (Exception e) {
                                Log.i(CamryCanParase.TAG, "processCmd error: " + e.toString());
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
        String str;
        CanApp canApp;
        int i;
        String str2;
        CanApp canApp2;
        CanApp canApp3;
        boolean z;
        boolean z2;
        Log.i(TAG, "recAirData: " + EventUtils.bytesToHexString(bydata));
        int i2 = this.mCustomerType;
        boolean z3 = true;
        if ((i2 == 1 || i2 == 13 || this.mCarType == 217) && this.mAirSupplierID == 4) {
            if (bydata == null || bydata.length <= 2) {
                return;
            }
            if (bydata[1] == 85 && bydata.length >= 10) {
                int i3 = 0;
                while (true) {
                    if (i3 >= 6) {
                        z3 = false;
                        break;
                    } else if (bydata[i3 + 3] != this.mAirData[i3]) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (z3) {
                    Log.i("recAirData", "recAirData: " + EventUtils.bytesToHexString(bydata));
                    this.mFirstTimer = false;
                    if (bydata.length >= 11) {
                        ArrayCopyUtil.arraycopy(bydata, 3, this.mAirData, 0, 8);
                    } else {
                        ArrayCopyUtil.arraycopy(bydata, 3, this.mAirData, 0, 7);
                    }
                    EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_CANBUS_AIR_INFO, this.mAirData);
                    return;
                }
                return;
            }
            if (bydata[1] == 97 && bydata.length >= 10) {
                if (this.isXFYCanVerRec) {
                    return;
                }
                this.mProvider.updateRecord(SysProviderOpt.CAN_XFY_AIR_BOX_VER, String.format("Old 20%02d.%02d.%02d v1.%02d", Integer.valueOf(bydata[4] & 255), Integer.valueOf(bydata[5] & 255), Integer.valueOf(bydata[6] & 255), Integer.valueOf(bydata[7] & 255)));
                this.isXFYCanVerRec = true;
                return;
            }
            if (bydata[1] == 46 && bydata[2] == 87 && bydata.length >= 9) {
                cytCarType(bydata[4], bydata[5]);
                if (bydata.length >= 10) {
                    str = "cyt-" + ((int) bydata[6]) + "-" + ((int) bydata[7]) + "-" + ((int) bydata[8]) + "-V" + ((int) bydata[9]);
                } else {
                    str = "cyt-" + ((int) bydata[6]) + "-" + ((int) bydata[7]) + "-" + ((int) bydata[8]) + "-V";
                }
                Log.i(TAG, "strMcuVer: " + str);
                if (str == null || (canApp = mApp) == null || canApp.getEvtService() == null) {
                    return;
                }
                try {
                    mApp.getEvtService().SetCanVer2(str);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            return;
        }
        int i4 = this.mAirSupplierID;
        if ((i4 == 6 || i4 == 10) && ((i = this.mCarType) == 103 || i == 104)) {
            if (bydata == null || bydata.length <= 2) {
                return;
            }
            if (bydata[1] == 85 && bydata.length >= 10) {
                int i5 = 0;
                while (true) {
                    if (i5 >= 6) {
                        z = false;
                        z3 = false;
                        break;
                    } else {
                        if (bydata[i5 + 3] != this.mAirData[i5]) {
                            if (i5 == 5) {
                                z = false;
                                break;
                            } else {
                                z = true;
                                break;
                            }
                        }
                        i5++;
                    }
                }
                if (z3) {
                    Log.i("recAirData", "recAirData: " + EventUtils.bytesToHexString(bydata));
                    if (z && !this.mFirstTimer) {
                        this.mSrv.sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
                    }
                    this.mFirstTimer = false;
                    ArrayCopyUtil.arraycopy(bydata, 3, this.mAirData, 0, 8);
                    EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_CANBUS_AIR_INFO, this.mAirData);
                    return;
                }
                return;
            }
            if (bydata[1] == 97 && bydata.length >= 10) {
                if (this.isXFYCanVerRec) {
                    return;
                }
                this.mProvider.updateRecord(SysProviderOpt.CAN_XFY_AIR_BOX_VER, String.format("Old 20%02d.%02d.%02d v1.%02d", Integer.valueOf(bydata[4] & 255), Integer.valueOf(bydata[5] & 255), Integer.valueOf(bydata[6] & 255), Integer.valueOf(bydata[7] & 255)));
                this.isXFYCanVerRec = true;
                return;
            }
            if (bydata[1] == 87 && bydata.length >= 9) {
                String str3 = "cyt" + String.format("%02d %02d 20%02d.%02d.%02d v1.%02d", Integer.valueOf(bydata[3] & 255), Integer.valueOf(bydata[4] & 255), Integer.valueOf(bydata[5] & 255), Integer.valueOf(bydata[6] & 255), Integer.valueOf(bydata[7] & 255), Integer.valueOf(bydata[8] & 255));
                Log.i(TAG, "strMcuVer: " + str3);
                if (str3 == null || (canApp3 = mApp) == null || canApp3.getEvtService() == null) {
                    return;
                }
                try {
                    mApp.getEvtService().SetCanVer2(str3);
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (bydata[1] == 46 && bydata[2] == 87 && bydata.length >= 9) {
                Log.i(TAG, "recAirDatastrMcuVer: " + EventUtils.bytesToHexString(bydata));
                cytCarType(bydata[4], bydata[5]);
                if (bydata.length >= 10) {
                    str2 = "cyt-" + ((int) bydata[6]) + "-" + ((int) bydata[7]) + "-" + ((int) bydata[8]) + "-V" + ((int) bydata[9]);
                } else {
                    str2 = "cyt-" + ((int) bydata[6]) + "-" + ((int) bydata[7]) + "-" + ((int) bydata[8]) + "-V";
                }
                Log.i(TAG, "strMcuVer: " + str2);
                if (str2 == null || (canApp2 = mApp) == null || canApp2.getEvtService() == null) {
                    return;
                }
                try {
                    mApp.getEvtService().SetCanVer2(str2);
                    return;
                } catch (RemoteException e3) {
                    e3.printStackTrace();
                    return;
                }
            }
            return;
        }
        int i6 = this.mCarType;
        if (i6 != 44) {
            recCanData2E(bydata);
            return;
        }
        if (i4 == 5 && i6 == 44) {
            recCanData2E(bydata);
            return;
        }
        if (bydata == null || bydata.length <= 2) {
            return;
        }
        if (bydata[1] != 85 || bydata.length < 11) {
            if (bydata[1] != 97 || bydata.length < 10 || this.isXFYCanVerRec) {
                return;
            }
            this.mProvider.updateRecord(SysProviderOpt.CAN_XFY_AIR_BOX_VER, String.format("Old 20%02d.%02d.%02d v1.%02d", Integer.valueOf(bydata[4] & 255), Integer.valueOf(bydata[5] & 255), Integer.valueOf(bydata[6] & 255), Integer.valueOf(bydata[7] & 255)));
            this.isXFYCanVerRec = true;
            return;
        }
        int i7 = 0;
        while (true) {
            if (i7 >= 6) {
                z2 = false;
                z3 = false;
                break;
            } else {
                if (bydata[i7 + 3] != this.mAirData[i7]) {
                    if (i7 == 5) {
                        z2 = false;
                        break;
                    } else {
                        z2 = true;
                        break;
                    }
                }
                i7++;
            }
        }
        if (z3) {
            Log.i("recAirData", "recAirData: " + EventUtils.bytesToHexString(bydata));
            if (z2 && !this.mFirstTimer) {
                this.mSrv.sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
            }
            this.mFirstTimer = false;
            ArrayCopyUtil.arraycopy(bydata, 3, this.mAirData, 0, 8);
            EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_AIR_INFO, this.mAirData);
        }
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
        int i = this.mAirSupplierID;
        if (i == 1) {
            if ((byData[0] & 255) == 40) {
                onCrownCarAirInforEvt(byData);
            } else if ((byData[0] & 255) == 56) {
                onCrownCarAirInforEvt_Other(byData);
            }
            byte[] bArr = new byte[byData.length + 3];
            bArr[0] = EventUtils.CMD_CANBUS_ALL_ADD;
            bArr[1] = 46;
            bArr[byData.length + 2] = 34;
            ArrayCopyUtil.arraycopy(byData, 0, bArr, 2, byData.length);
            EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_MSG_CAN_ALL_INFO, bArr);
            return;
        }
        byte b = byData[0];
        int i2 = this.mCarType;
        if (i2 == 80 || i2 == 81) {
            if ((byData[0] & 255) == 40) {
                onCrownCarAirInforEvt(byData);
                return;
            } else {
                if ((byData[0] & 255) == 56) {
                    onCrownCarAirInforEvt_Other(byData);
                    return;
                }
                return;
            }
        }
        int i3 = this.mLogoType;
        if ((i3 != 136 && i3 != 137 && (i != 6 || i2 != 55)) || (byData[0] & 255) == 85 || (byData[0] & 255) == 87) {
            int i4 = byData[0] & 255;
            if (i4 == 3) {
                if (i2 != 61 && i2 != 62) {
                    byte[] bArr2 = new byte[byData.length + 3];
                    bArr2[0] = EventUtils.CMD_CANBUS_ALL_ADD;
                    bArr2[1] = 46;
                    bArr2[byData.length + 2] = 34;
                    ArrayCopyUtil.arraycopy(byData, 0, bArr2, 2, byData.length);
                    EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_MSG_CAN_ALL_INFO, bArr2);
                    return;
                }
                boolean z = false;
                for (int i5 = 0; i5 < 10; i5++) {
                    byte b2 = byData[i5];
                    byte[] bArr3 = mRadarDataold;
                    if (b2 != bArr3[i5]) {
                        z = true;
                    }
                    bArr3[i5] = byData[i5];
                }
                if (z) {
                    try {
                        CanApp canApp = mApp;
                        if (canApp == null || canApp.getEvtService() == null || !mApp.getEvtService().IsBackCarConneted()) {
                            return;
                        }
                        byte[] bArr4 = new byte[byData.length + 3];
                        bArr4[0] = EventUtils.CMD_CANBUS_ALL_ADD;
                        bArr4[1] = 46;
                        bArr4[byData.length + 2] = 34;
                        ArrayCopyUtil.arraycopy(byData, 0, bArr4, 2, byData.length);
                        EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_MSG_CAN_ALL_INFO, bArr4);
                        return;
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                return;
            }
            if (i4 == 19) {
                onCarSpeedEvt(byData);
                return;
            }
            if (i4 == 24) {
                onCarLightEvt(byData);
                return;
            }
            if (i4 == 36) {
                if (i2 == 92 && i2 == 93) {
                    return;
                }
                OnHandleCanBasicStatusCmd(byData);
                return;
            }
            if (i4 == 41) {
                if (i2 == 92 && i2 == 93) {
                    return;
                }
                OnHandleCanWheelTrackCmd(byData);
                return;
            }
            if (i4 == 53) {
                if (i2 == 92 && i2 == 93) {
                    return;
                }
                OnHandleCanCarEngineSpeedCmd(byData);
                return;
            }
            if (i4 == 66) {
                onRadarInforEvt(byData);
                return;
            }
            if (i4 == 85) {
                onXFYCarAirInforEvt(byData);
                return;
            }
            if (i4 == 87) {
                onHandleCytVersion(byData);
                return;
            }
            if (i4 == 97) {
                onVerInforEvt(byData);
                return;
            }
            if (i4 == 114) {
                onCarInforEvt(byData);
                return;
            }
            if (i4 == 115) {
                onAirInforEvt(byData);
                return;
            }
            byte[] bArr5 = new byte[byData.length + 3];
            bArr5[0] = EventUtils.CMD_CANBUS_ALL_ADD;
            bArr5[1] = 46;
            bArr5[byData.length + 2] = 34;
            ArrayCopyUtil.arraycopy(byData, 0, bArr5, 2, byData.length);
            EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_MSG_CAN_ALL_INFO, bArr5);
        }
    }

    private void parseCmdEvt(byte[] byData) {
        if (byData.length < 2) {
            return;
        }
        if ((byData[1] & 255) != 114) {
            Log.i("parseCmdEvt", "parseCmdEvt " + EventUtils.bytesToHexString(byData));
        }
        int i = byData[1] & 255;
        if (i == 19) {
            onCarSpeedEvt(byData);
            return;
        }
        if (i == 24) {
            onCarLightEvt(byData);
            return;
        }
        if (i == 66) {
            onRadarInforEvt(byData);
            return;
        }
        if (i == 85) {
            onXFYCarAirInforEvt(byData);
            return;
        }
        if (i == 97) {
            onVerInforEvt(byData);
            return;
        }
        if (i == 114) {
            onCarInforEvt(byData);
        } else if (i == 115) {
            onAirInforEvt(byData);
        } else {
            Log.i("default", "parseCmdEvt " + EventUtils.bytesToHexString(byData));
        }
    }

    private void onVerInforEvt(byte[] byData) {
        if (this.isXFYCanVerRec) {
            return;
        }
        this.mProvider.updateRecord(SysProviderOpt.CAN_XFY_AIR_BOX_VER, String.format("New 20%02d.%02d.%02d v1.%02d", Integer.valueOf(byData[3] & 255), Integer.valueOf(byData[4] & 255), Integer.valueOf(byData[5] & 255), Integer.valueOf(byData[6] & 255)));
        this.isXFYCanVerRec = true;
    }

    private void onHandleCytVersion(byte[] bydata) {
        CanApp canApp;
        Log.i(TAG, "onHandleCytVersion: " + EventUtils.bytesToHexString(bydata));
        if (bydata.length >= 8) {
            cytCarType(bydata[2], bydata[3]);
            String str = "cyt-" + ((int) bydata[4]) + "-" + ((int) bydata[5]) + "-" + ((int) bydata[6]) + "-V" + ((int) bydata[7]);
            Log.i(TAG, "strMcuVer: " + str);
            if (str == null || (canApp = mApp) == null || canApp.getEvtService() == null) {
                return;
            }
            try {
                mApp.getEvtService().SetCanVer2(str);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public String cytCarType(byte a, byte b) {
        StringBuffer stringBuffer = new StringBuffer();
        if (a == 1) {
            stringBuffer.append("VW");
            stringBuffer.append("-");
            switch (b) {
                case 1:
                    stringBuffer.append("MAGOTAN");
                    break;
                case 2:
                    stringBuffer.append("LANGYI");
                    break;
                case 3:
                    stringBuffer.append("GOLF7-manual");
                    break;
                case 4:
                    stringBuffer.append("SUTENG-manual");
                    break;
                case 5:
                    stringBuffer.append("GOLF7-auto");
                    break;
                case 6:
                    stringBuffer.append("MAGOTAN-17");
                    break;
            }
        } else if (a == 2) {
            stringBuffer.append("Toyota");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("CAMRY");
            } else if (b == 2) {
                stringBuffer.append("RUIZHI");
            } else if (b == 3) {
                stringBuffer.append("PULADUO");
            } else if (b == 4) {
                stringBuffer.append("KALUOLA");
            } else if (b == 5) {
                stringBuffer.append("LANKU");
            }
        } else if (a == 3) {
            stringBuffer.append("Ford");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("XinMeng");
            } else if (b == 2) {
                stringBuffer.append("RuiJie");
            } else if (b == 3) {
                stringBuffer.append("ZhiSheng");
            } else if (b == 4) {
                stringBuffer.append("YeMa");
            } else if (b == 5) {
                stringBuffer.append("F150");
            }
        } else if (a == 4) {
            stringBuffer.append("Nissan");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("XiaoKe");
            }
        } else if (a == 5) {
            stringBuffer.append("Honda");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("SiYu");
            } else if (b == 2) {
                stringBuffer.append("NewSiYu");
            } else if (b == 3) {
                stringBuffer.append("YaGe7");
            } else if (b == 5) {
                stringBuffer.append("YaGe9");
            }
        } else if (a == 7) {
            stringBuffer.append("Haval");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("H2");
            } else if (b == 2) {
                stringBuffer.append("H6Sport");
            } else if (b == 3) {
                stringBuffer.append("H6");
            }
        } else if (a == 8) {
            stringBuffer.append("Kia");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("K3-manual");
            } else if (b == 2) {
                stringBuffer.append("K3-auto");
            }
        } else if (a == 17) {
            stringBuffer.append("Leiluo");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("KeleiJia");
                stringBuffer.append("KeleiJia");
            }
        } else if (a == 18) {
            stringBuffer.append("YeMa");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("T70");
            }
        } else if (a != 48) {
            switch (a) {
                case 10:
                    stringBuffer.append("Jeep");
                    stringBuffer.append("-");
                    if (b == 1) {
                        stringBuffer.append("DaQie");
                    }
                    break;
                case 11:
                    stringBuffer.append("Subaru");
                    stringBuffer.append("-");
                    if (b == 1) {
                        stringBuffer.append("Slr");
                    }
                    break;
                case 12:
                    stringBuffer.append("SanLing");
                    stringBuffer.append("-");
                    if (b == 1) {
                        stringBuffer.append("OuLanDe");
                    }
                    break;
                case 13:
                    stringBuffer.append("Luxgen");
                    stringBuffer.append("-");
                    if (b == 1) {
                        stringBuffer.append("U6");
                    }
                    break;
                case 14:
                    stringBuffer.append("WeiWang");
                    stringBuffer.append("-");
                    if (b == 1) {
                        stringBuffer.append("S50");
                    }
                    break;
                case 15:
                    stringBuffer.append("Citroen");
                    stringBuffer.append("-");
                    if (b == 1) {
                        stringBuffer.append("C3-XR");
                    }
                    break;
                default:
                    stringBuffer.append("");
                    break;
            }
        } else {
            stringBuffer.append("FuDi");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("LanFu");
            }
        }
        return stringBuffer.toString();
    }

    private void onXFYCarAirInforEvt(byte[] byData) {
        boolean z;
        int i;
        if (byData == null || byData.length < 8) {
            return;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= 6) {
                z = false;
                break;
            } else {
                if (byData[i2 + 2] != this.mAirData[i2]) {
                    z = true;
                    break;
                }
                i2++;
            }
        }
        if (this.mAirSupplierID == 10 && ((i = this.mCarType) == 61 || i == 62 || i == 312 || i == 313)) {
            if (i != 312 && i != 313) {
                byte b = byData[7];
                Intent intent = new Intent(EventUtils.CAN_BASIC_EVT);
                intent.putExtra(EventUtils.CAR_BASIC_DATA, (int) b);
                this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
            }
            if ((byData[7] & 64) > 0) {
                this.bInRightSightMode = true;
                if (!this.bInRightSightModeBK) {
                    this.bInRightSightModeBK = true;
                    Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                    intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                    this.mSrv.sendBroadcastAsUser(intent2, UserHandle.ALL);
                    Log.e(TAG, "int right ");
                }
            } else {
                this.bInRightSightMode = false;
                if (this.bInRightSightModeBK) {
                    this.bInRightSightModeBK = false;
                    Intent intent3 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                    intent3.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                    this.mSrv.sendBroadcastAsUser(intent3, UserHandle.ALL);
                    Log.e(TAG, " not int right ");
                }
            }
        }
        if (z) {
            this.mFirstTimer = false;
            ArrayCopyUtil.arraycopy(byData, 2, this.mAirData, 0, 7);
            EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_CANBUS_AIR_INFO, this.mAirData);
        }
    }

    private void onCrownCarAirInforEvt(byte[] byData) {
        boolean z;
        if (byData == null || byData.length < 5) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= 5) {
                z = false;
                break;
            } else {
                if (byData[i + 2] != this.mAirData_Crown[i]) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        if (z) {
            Log.i("recAirData", "recAirData: " + EventUtils.bytesToHexString(byData));
            this.mFirstTimer = false;
            ArrayCopyUtil.arraycopy(byData, 2, this.mAirData_Crown, 0, 5);
            if (this.mAirSupplierID != 1) {
                EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_AIR_INFO_CROWN, this.mAirData_Crown);
            }
        }
    }

    private void onCrownCarAirInforEvt_Other(byte[] byData) {
        boolean z;
        if (byData == null || byData.length < 5) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= 5) {
                z = false;
                break;
            } else {
                if (byData[i + 2] != this.mAirData_Crown_other[i]) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        if (z) {
            this.mFirstTimer = false;
            ArrayCopyUtil.arraycopy(byData, 2, this.mAirData_Crown_other, 0, 5);
            if (this.mAirSupplierID != 1) {
                EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_AIR_INFO_CROWN_OTHER, this.mAirData_Crown_other);
            }
        }
    }

    private void onCarInforEvt(byte[] byData) {
        byte b;
        int i;
        if (byData.length >= 16) {
            Log.i("onCarInforEvt", EventUtils.bytesToHexString(byData));
            this.mSpeedData[0] = (byte) (byData[3] & 255);
            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
            intent.putExtra("EventUtils.CAR_CAN_DATA", this.mSpeedData);
            this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
            byte b2 = byData[4];
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 5) {
                            if (b2 != 6) {
                                if (b2 != 8) {
                                    if (b2 == 9 && SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 2);
                                        this.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                } else if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 3);
                                    this.mCurTick = SystemClock.elapsedRealtime();
                                }
                            } else if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 22);
                                this.mCurTick = SystemClock.elapsedRealtime();
                            }
                        } else if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                            sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 23);
                            this.mCurTick = SystemClock.elapsedRealtime();
                        }
                    } else if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 17);
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                } else if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 19);
                    this.mCurTick = SystemClock.elapsedRealtime();
                }
            } else if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 18);
                this.mCurTick = SystemClock.elapsedRealtime();
            }
            if ((byData[6] & 255) == 0 && (byData[7] & 255) == 0) {
                b = 0;
            } else {
                if ((byData[6] & 255) != 0) {
                    byte b3 = byData[6];
                    b = (byte) (((byte) ((((b3 & 255) <= 120 ? b3 : (byte) 120) & 255) / 3)) | 128);
                } else {
                    byte b4 = byData[7];
                    b = (byte) (((b4 & 255) <= 120 ? b4 : (byte) 120) / 3);
                }
            }
            Log.i("onCarInforEvt", "wheel = " + ((int) b));
            CanApp canApp = mApp;
            if (canApp != null && canApp.getEvtService() != null) {
                try {
                    if (mApp.getEvtService().IsBackCarConneted()) {
                        sendBroadcastCanDataExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", b & 255);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
            int i2 = 0;
            while (true) {
                if (i2 >= 8) {
                    i = 0;
                    break;
                }
                int i3 = i2 + 8;
                if ((byData[i3] & 255) > 0 && (byData[i3] & 255) < 255) {
                    i = 1;
                    break;
                }
                i2++;
            }
            byte[] bArr = {(byte) i, byData[12], byData[13], byData[14], byData[15], byData[8], byData[9], byData[10], byData[11]};
            CanApp canApp2 = mApp;
            if (canApp2 == null || canApp2.getEvtService() == null) {
                return;
            }
            try {
                if (mApp.getEvtService().IsBackCarConneted()) {
                    EventUtils.sendBroadcastRadar(this.mSrv, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                }
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    private void onAirInforEvt(byte[] byData) {
        Log.i("onAirInforEvt", "" + EventUtils.bytesToHexString(byData));
        SysProviderOpt sysProviderOpt = this.mProvider;
        boolean recordBoolean = sysProviderOpt != null ? sysProviderOpt.getRecordBoolean(SysProviderOpt.SET_DOOR_TIP_KEY, true) : true;
        if (byData.length < 10 || !recordBoolean) {
            return;
        }
        byte b = (byData[9] & 64) > 0 ? (byte) 16 : (byte) 0;
        if ((byData[9] & 128) > 0) {
            b = (byte) (b | 8);
        }
        if ((byData[9] & 32) > 0) {
            b = (byte) (b | 4);
        }
        if ((byData[9] & 16) > 0) {
            b = (byte) (b | 2);
        }
        if ((byData[9] & 8) > 0) {
            b = (byte) (b | 1);
        }
        if ((byData[9] & 4) > 0) {
            b = (byte) (b | 32);
        }
        if (this.mDoorState != b) {
            this.mDoorState = b;
            Intent intent = new Intent(EventUtils.MCU_CAR_DOOR_INFO);
            intent.putExtra(EventUtils.CAR_DOOR_DATA, b);
            this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    private void onCarSpeedEvt(byte[] byData) {
        if (byData.length < 12) {
            return;
        }
        byte[] bArr = this.mSpeedData;
        bArr[1] = byData[10];
        bArr[2] = byData[11];
        Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent.putExtra("EventUtils.CAR_CAN_DATA", this.mSpeedData);
        this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    private void onCarLightEvt(byte[] byData) {
        CanApp canApp;
        Log.i("onCarLightEvt", "" + EventUtils.bytesToHexString(byData));
        if (byData.length < 10 || (canApp = mApp) == null || canApp.getEvtService() == null) {
            return;
        }
        try {
            if (!mApp.getEvtService().IsBackCarConneted()) {
                if ((byData[3] & 128) > 0) {
                    if (!this.mInRightAuxMode) {
                        this.mInRightAuxMode = true;
                        Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                        intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) byData[3]);
                        this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
                    }
                } else if (this.mInRightAuxMode) {
                    this.mInRightAuxMode = false;
                    Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                    intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) byData[3]);
                    this.mSrv.sendBroadcastAsUser(intent2, UserHandle.ALL);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.CanParase.CamryCanParase.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    CamryCanParase.this.mMyRunableHandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.CamryCanParase.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null) {
                                return;
                            }
                            try {
                                if (CamryCanParase.mApp != null && CamryCanParase.mApp.getEvtService() != null && CamryCanParase.mApp.getEvtService().isCanUpgradeMode()) {
                                    return;
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            byte[] bArr2 = new byte[bArr.length - 1];
                            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 0, bArr.length - 1);
                            CamryCanParase.this.recAirData(bArr2);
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
            if (CamryCanParase.this.mSrv != null) {
                CamryCanParase.this.mSrv.registerReceiver(this, intentFilter);
            }
        }

        public void unregisterReceiver() {
            if (this.register) {
                if (CamryCanParase.this.mSrv != null) {
                    CamryCanParase.this.mSrv.unregisterReceiver(this);
                }
                this.register = false;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_MSG_CAN_ATADATA)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                try {
                    if (CamryCanParase.this.mMyRunableHandler != null) {
                        CamryCanParase.this.mMyRunableHandler.sendMessage(CamryCanParase.this.mMyRunableHandler.obtainMessage(byteArrayExtra[1], byteArrayExtra));
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_MSG_CAN_ALL_INFO)) {
                try {
                    if (CamryCanParase.mApp != null && CamryCanParase.mApp.getEvtService() != null && CamryCanParase.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
                intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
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

    /* JADX WARN: Code duplicated, block: B:83:0x0157 A[PHI: r2
      0x0157: PHI (r2v17 boolean) = (r2v15 boolean), (r2v23 boolean) binds: [B:82:0x0155, B:75:0x0145] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x0159 A[PHI: r2
      0x0159: PHI (r2v19 boolean) = (r2v15 boolean), (r2v23 boolean) binds: [B:82:0x0155, B:75:0x0145] A[DONT_GENERATE, DONT_INLINE]] */
    public void OnHandleCanBasicStatusCmd(byte[] bydata) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4 = this.mCustomerType;
        boolean z3 = false;
        if (i4 == 1 && !this.isXFYCanBox && ((i3 = this.mCarType) == 42 || i3 == 43)) {
            boolean z4 = (bydata[2] & 2) > 0;
            boolean z5 = (bydata[2] & 1) > 0;
            boolean z6 = (bydata[2] & 8) > 0;
            boolean z7 = (bydata[2] & 4) > 0;
            boolean z8 = (bydata[2] & 16) > 0;
            z3 = (bydata[2] & 32) > 0;
            if (z5) {
                mbyDoorData = (byte) (BIT_ON(mbyDoorData, 7) & 255);
            } else {
                mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 7) & 255);
            }
            if (z4) {
                mbyDoorData = (byte) (BIT_ON(mbyDoorData, 6) & 255);
            } else {
                mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 6) & 255);
            }
            if (z7) {
                mbyDoorData = (byte) (BIT_ON(mbyDoorData, 5) & 255);
            } else {
                mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 5) & 255);
            }
            if (z6) {
                mbyDoorData = (byte) (BIT_ON(mbyDoorData, 4) & 255);
            } else {
                mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 4) & 255);
            }
            if (z8) {
                mbyDoorData = (byte) (BIT_ON(mbyDoorData, 3) & 255);
            } else {
                mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 3) & 255);
            }
            if (z3) {
                mbyDoorData = (byte) (BIT_ON(mbyDoorData, 2) & 255);
            } else {
                mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 2) & 255);
            }
            byte b = mbyDoorDataOld;
            byte b2 = mbyDoorData;
            if (b != b2) {
                mbyDoorDataOld = b2;
                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
                this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
            }
        } else {
            int i5 = this.mLogoType;
            if (i5 == 2260 || i5 == 2250 || i5 == 160 || i5 == 159 || i5 == 305 || i5 == 3500 || i5 == 3510 || this.mAirSupplierID == 10) {
                boolean z9 = (bydata[2] & 2) > 0;
                boolean z10 = (bydata[2] & 1) > 0;
                boolean z11 = (bydata[2] & 8) > 0;
                boolean z12 = (bydata[2] & 4) > 0;
                boolean z13 = (bydata[2] & 16) > 0;
                if (((i5 != 160 && i5 != 159) || i4 != 13) && (bydata[2] & 32) > 0) {
                    z3 = true;
                }
                if (z10) {
                    mbyDoorData = (byte) (BIT_ON(mbyDoorData, 7) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 7) & 255);
                }
                if (z9) {
                    mbyDoorData = (byte) (BIT_ON(mbyDoorData, 6) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 6) & 255);
                }
                if (z12) {
                    mbyDoorData = (byte) (BIT_ON(mbyDoorData, 5) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 5) & 255);
                }
                if (z11) {
                    mbyDoorData = (byte) (BIT_ON(mbyDoorData, 4) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 4) & 255);
                }
                if (z13) {
                    mbyDoorData = (byte) (BIT_ON(mbyDoorData, 3) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 3) & 255);
                }
                if (z3) {
                    mbyDoorData = (byte) (BIT_ON(mbyDoorData, 2) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 2) & 255);
                }
                byte b3 = mbyDoorDataOld;
                byte b4 = mbyDoorData;
                if (b3 != b4) {
                    mbyDoorDataOld = b4;
                    Intent intent2 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent2.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
                    this.mSrv.sendBroadcastAsUser(intent2, UserHandle.ALL);
                }
            } else {
                byte b5 = (byte) (bydata[2] & 241);
                mbyDoorData = b5;
                if (this.bYouTaiCar) {
                    z = (bydata[2] & 64) > 0;
                    if ((bydata[2] & 128) > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z = (bydata[2] & 128) > 0;
                    if ((bydata[2] & 64) > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                boolean z14 = (bydata[2] & 32) > 0;
                boolean z15 = (bydata[2] & 16) > 0;
                boolean z16 = (bydata[2] & 8) > 0;
                boolean z17 = (bydata[2] & 1) > 0;
                if ((bydata[3] & 16) > 0) {
                    this.mbLeftBeltOn = true;
                } else {
                    this.mbLeftBeltOn = false;
                }
                if ((bydata[3] & 32) > 0) {
                    this.mbRightBeltOn = true;
                } else {
                    this.mbRightBeltOn = false;
                }
                if (z2) {
                    mbyDoorData = (byte) (BIT_ON(b5, 7) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(b5, 7) & 255);
                }
                if (z) {
                    mbyDoorData = (byte) (BIT_ON(mbyDoorData, 6) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 6) & 255);
                }
                if (z15) {
                    mbyDoorData = (byte) (BIT_ON(mbyDoorData, 5) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 5) & 255);
                }
                if (z14) {
                    mbyDoorData = (byte) (BIT_ON(mbyDoorData, 4) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 4) & 255);
                }
                if (z16) {
                    mbyDoorData = (byte) (BIT_ON(mbyDoorData, 3) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 3) & 255);
                }
                if (z17) {
                    mbyDoorData = (byte) (BIT_ON(mbyDoorData, 2) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 2) & 255);
                }
            }
        }
        mbyDoorDataOld = mbyDoorData;
        Intent intent3 = new Intent(EventUtils.ACCORD_DOOR_INFO);
        intent3.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
        this.mSrv.sendBroadcastAsUser(intent3, UserHandle.ALL);
        if (this.isXFYCanBox) {
            int i6 = this.mCarType;
            if ((i6 == 44 || i6 == 73 || i6 == 74 || i6 == 61 || i6 == 62 || i6 == 182 || i6 == 183 || i6 == 42 || i6 == 43 || this.mLogoType == 3310) && this.mSrv != null) {
                if ((this.mCustomerType == 2 && (i6 == 182 || i6 == 183 || (i2 = this.mLogoType) == 136 || i2 == 137)) || (i = this.mLogoType) == 192 || i == 193) {
                    return;
                }
                byte b6 = bydata[3];
                Intent intent4 = new Intent(EventUtils.CAN_BASIC_EVT);
                intent4.putExtra(EventUtils.CAR_BASIC_DATA, (int) b6);
                this.mSrv.sendBroadcastAsUser(intent4, UserHandle.ALL);
                Log.i(TAG, "CAN_BASIC_EVT: " + ((int) b6));
            }
        }
    }

    public void OnHandleCanWheelTrackCmd(byte[] bydata) {
        int iBIT_ON;
        Log.i(TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
        m_iWheelTrackData = (bydata[2] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        Log.i(TAG, "**** rightBiTrackTmp m_iWheelTrackData*****: " + m_iWheelTrackData);
        int i = this.mCarType;
        if (i == 103 || i == 104) {
            int i2 = m_iWheelTrackData;
            int i3 = i2 & SupportMenu.USER_MASK;
            if ((i2 & 32768) > 0) {
                Log.i(TAG, "right ===  " + i3);
                iBIT_ON = BIT_ON((SupportMenu.USER_MASK - m_iWheelTrackData) / 142, 7);
                Log.i(TAG, "==== &rightBiTrackTmp& ===  " + iBIT_ON);
            } else {
                int i4 = i3 / 142;
                Log.i(TAG, "==== iTrackTmp ===  " + i4);
                iBIT_ON = i4;
            }
        } else {
            int i5 = m_iWheelTrackData;
            int i6 = i5 & 2047;
            if ((i5 & 2048) > 0) {
                Log.i(TAG, "right ===  " + i6);
                iBIT_ON = (4095 - m_iWheelTrackData) / 10;
                Log.i(TAG, "==== &rightBiTrackTmp& ===  " + iBIT_ON);
            } else {
                iBIT_ON = BIT_ON(i6 / 10, 7);
                Log.i(TAG, "==== iTrackTmp ===  " + iBIT_ON);
            }
        }
        Intent intent = new Intent("com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT");
        intent.putExtra("com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
        this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanCarEngineSpeedCmd: " + EventUtils.bytesToHexString(bydata));
        byte[] bArr = {bydata[4], bydata[2], bydata[3]};
        Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
        this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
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
