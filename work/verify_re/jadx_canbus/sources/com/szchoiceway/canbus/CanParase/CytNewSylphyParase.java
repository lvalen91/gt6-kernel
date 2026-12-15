package com.szchoiceway.canbus.CanParase;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class CytNewSylphyParase implements OnCanParaseListener {
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 53;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final int DT_AIR_INFOR = 115;
    private static final int DT_CAR_INFOR = 114;
    private static final int DT_CAR_LIGHT = 24;
    private static final int DT_CYT_VER_INFOR = 87;
    private static final int DT_RADAR_INFOR = 66;
    private static final int DT_SPEED_INFOR = 19;
    private static final int DT_VER_INOFOR = 97;
    private static final int DT_XFY_AIR_INFOR = 85;
    private static final String TAG = "CytNewSylphyParase";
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
    public static final String ZXW_CAN_WHEEL_TRACK_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT";
    public static final String ZXW_CAN_WHEEL_TRACK_EVT_EXTRA = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA";
    private static CanApp mApp;
    private static int m_iWheelTrackData;
    public static byte mbyDoorData;
    public static byte mbyDoorDataOld;
    private boolean bVwPlugBox;
    private VWCanBoxReceiver mAirBoxModule;
    private int mAirSupplierID;
    private int mCarType;
    private int mCustomerType;
    private int mLogoType;
    private SysProviderOpt mProvider;
    private Context mSrv;
    byte[] mAirData = new byte[8];
    private ByteBuffer bufCanData = ByteBuffer.wrap(new byte[512]);
    private ByteBuffer bufAirData = ByteBuffer.wrap(new byte[512]);
    private boolean mInRightAuxMode = false;
    boolean mRadarOnOff = false;
    byte[] mSpeedData = new byte[3];
    byte mDoorState = 0;
    private boolean mInAirBoxUpgradeMode = false;
    private boolean mbLeftBeltOn = false;
    private boolean mbRightBeltOn = false;
    private boolean isXFYCanBox = false;
    private boolean isXFYCanVerRec = false;
    private boolean mFirstTimer = true;
    private long mCurTick = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.CytNewSylphyParase.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4146) {
                return;
            }
            if (CytNewSylphyParase.this.mSrv != null && CytNewSylphyParase.mApp.getCanCarType() != 55 && CytNewSylphyParase.mApp.getCanCarType() != 56) {
                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                intent.putExtra(EventUtils.CAR_DOOR_DATA, CytNewSylphyParase.mbyDoorData);
                CytNewSylphyParase.this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
            }
            CytNewSylphyParase.this.mhandler.removeMessages(4146);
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

    public CytNewSylphyParase(Context context) {
        this.mSrv = null;
        this.mAirBoxModule = null;
        this.mAirSupplierID = 0;
        this.mProvider = null;
        this.mCarType = 0;
        this.mLogoType = 0;
        this.mCustomerType = 0;
        this.bVwPlugBox = true;
        this.mSrv = context;
        mApp = (CanApp) context.getApplicationContext();
        this.mAirBoxModule = new VWCanBoxReceiver();
        CanApp canApp = mApp;
        if (canApp != null) {
            SysProviderOpt provider = canApp.getProvider();
            this.mProvider = provider;
            this.mCarType = provider.getRecordInteger("Sys_CarType", this.mCarType);
            this.mLogoType = this.mProvider.getRecordInteger("Sys_LogoType", this.mLogoType);
            this.mCustomerType = this.mProvider.getRecordInteger("Sys_CustomerType", this.mCustomerType);
            this.bVwPlugBox = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_CAN_UPDATE_KEY, this.bVwPlugBox);
        }
        mApp.getProvider().updateRecord(SysProviderOpt.CAN_XFY_AIR_BOX_VER, "");
        this.mAirSupplierID = mApp.getProvider().getRecordInteger("Sys_camry_air_Supplier_id", this.mAirSupplierID);
        if ((mApp.getCanCarType() == 1710 || mApp.getCanCarType() == 1700 || mApp.getCanCarType() == 29 || mApp.getCanCarType() == 28) && this.mAirSupplierID != 0 && ((mApp.getCanCarType() != 29 && mApp.getCanCarType() != 28) || this.mAirSupplierID != 4)) {
            this.mhandler.sendEmptyMessageDelayed(4146, 2000L);
        }
        if (mApp.getCanCarType() == 100 || mApp.getCanCarType() == 99) {
            this.mhandler.sendEmptyMessageDelayed(4146, 2000L);
        }
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void initCanInfor() {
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
        this.isXFYCanBox = enable;
        if (enable) {
            this.mhandler.sendEmptyMessageDelayed(4146, 2000L);
        }
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void recCanData(byte[] bydata) {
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

    public void recAirData(byte[] bydata) {
        recCanData2E(bydata);
    }

    private void parseCmdEvtNew(byte[] byData) {
        CanApp canApp;
        if (byData.length < 2) {
            return;
        }
        byte b = byData[0];
        if ((mApp.getCanCarType() == 29 || mApp.getCanCarType() == 28) && this.mAirSupplierID == 4 && (byData[0] & 255) != 85) {
            return;
        }
        if ((mApp.getCanCarType() != 97 && this.mAirSupplierID != 12) || (byData[0] & 255) == 85 || (byData[0] & 255) == 87) {
            int i = byData[0] & 255;
            if (i == 19) {
                onCarSpeedEvt(byData);
                return;
            }
            if (i != 24) {
                if (i == 36) {
                    OnHandleCanBasicStatusCmd(byData);
                    return;
                }
                if (i == 41) {
                    OnHandleCanWheelTrackCmd(byData);
                    return;
                }
                if (i == 53) {
                    OnHandleCanCarEngineSpeedCmd(byData);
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
                if (i == 87) {
                    if (byData.length >= 7) {
                        cytCarType(byData[2], byData[3]);
                        String str = "cyt-" + ((int) byData[4]) + "-" + ((int) byData[5]) + "-" + ((int) byData[6]) + "-V" + ((int) byData[7]);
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
                if (i == 97) {
                    onVerInforEvt(byData);
                    return;
                }
                if (i != 114) {
                    if (i == 115) {
                        onAirInforEvt(byData);
                        return;
                    }
                    byte[] bArr = new byte[byData.length + 3];
                    bArr[0] = EventUtils.CMD_CANBUS_ALL_ADD;
                    bArr[1] = 46;
                    bArr[byData.length + 2] = 34;
                    ArrayCopyUtil.arraycopy(byData, 0, bArr, 2, byData.length);
                    Intent intent = new Intent(EventUtils.MCU_MSG_CAN_ALL_INFO);
                    intent.putExtra(EventUtils.CAR_AIR_DATA, bArr);
                    Context context = this.mSrv;
                    if (context != null) {
                        context.sendBroadcastAsUser(intent, UserHandle.ALL);
                    }
                }
            }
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
        mApp.getProvider().updateRecord(SysProviderOpt.CAN_XFY_AIR_BOX_VER, String.format("New 20%02d.%02d.%02d v1.%02d", Integer.valueOf(byData[3] & 255), Integer.valueOf(byData[4] & 255), Integer.valueOf(byData[5] & 255), Integer.valueOf(byData[6] & 255)));
        this.isXFYCanVerRec = true;
    }

    private void onXFYCarAirInforEvt(byte[] byData) {
        byte[] bArr;
        boolean z;
        Log.i("onXFYCarAirInforEvt", "onXFYCarAirInforEvt " + EventUtils.bytesToHexString(byData));
        if (byData == null || byData.length < 8) {
            return;
        }
        int i = 0;
        while (true) {
            bArr = this.mAirData;
            if (i >= bArr.length) {
                z = false;
                break;
            } else {
                if (byData[i + 2] != bArr[i]) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        if (z) {
            if (byData[1] == 9) {
                ArrayCopyUtil.arraycopy(byData, 2, bArr, 0, 8);
            } else {
                ArrayCopyUtil.arraycopy(byData, 2, bArr, 0, 7);
            }
            byte[] bArr2 = new byte[byData.length + 3];
            bArr2[0] = EventUtils.CMD_CANBUS_ALL_ADD;
            bArr2[1] = 46;
            bArr2[byData.length + 2] = 34;
            ArrayCopyUtil.arraycopy(byData, 0, bArr2, 2, byData.length);
            Intent intent = new Intent(EventUtils.MCU_MSG_CAN_ALL_INFO);
            intent.putExtra(EventUtils.CAR_AIR_DATA, bArr2);
            Context context = this.mSrv;
            if (context != null) {
                context.sendBroadcastAsUser(intent, UserHandle.ALL);
            }
        }
    }

    private void onAirInforEvt(byte[] byData) {
        Log.i("onAirInforEvt", "" + EventUtils.bytesToHexString(byData));
        byte b = (byData[9] & 64) > 0 ? (byte) 16 : (byte) 0;
        if ((byData[9] & 128) > 0) {
            b = (byte) (b | 8);
        }
        if ((byData[9] & 32) > 0) {
            b = (byte) (b | 4);
        }
        if ((16 & byData[9]) > 0) {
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

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public byte[] getAirData(int dataType, byte[] byData) {
        if (byData != null && byData.length > 0) {
            byte[] bArr = this.mAirData;
            ArrayCopyUtil.arraycopy(bArr, 0, byData, 0, Math.min(byData.length, bArr.length));
        }
        return this.mAirData;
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
            this.register = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(EventUtils.MCU_MSG_CAN_ATADATA);
            if (CytNewSylphyParase.this.mSrv != null) {
                CytNewSylphyParase.this.mSrv.registerReceiver(this, intentFilter);
            }
        }

        public void unregisterReceiver() {
            if (this.register) {
                if (CytNewSylphyParase.this.mSrv != null) {
                    CytNewSylphyParase.this.mSrv.unregisterReceiver(this);
                }
                this.register = false;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_MSG_CAN_ATADATA)) {
                try {
                    if (CytNewSylphyParase.mApp != null && CytNewSylphyParase.mApp.getEvtService() != null && CytNewSylphyParase.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                byte[] bArr = new byte[byteArrayExtra.length - 1];
                ArrayCopyUtil.arraycopy(byteArrayExtra, 0, bArr, 0, byteArrayExtra.length - 1);
                CytNewSylphyParase.this.recAirData(bArr);
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_CAN_ALL_INFO)) {
                try {
                    if (CytNewSylphyParase.mApp != null && CytNewSylphyParase.mApp.getEvtService() != null && CytNewSylphyParase.mApp.getEvtService().isCanUpgradeMode()) {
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
            char c = 0;
            int iPosition2 = 0;
            while (this.bufAirData.hasRemaining()) {
                byte b2 = this.bufAirData.get();
                if (c == 0 && b2 == 46) {
                    iPosition2 = this.bufAirData.position();
                } else if (c == 1 && b2 == 46) {
                    iPosition2 = this.bufAirData.position();
                } else if (c == 1 && b2 != 46) {
                    c = 2;
                } else if (c == 2) {
                    c = 3;
                    b = b2;
                } else if (b >= 0 && c == 3 && this.bufAirData.position() == iPosition2 + b + 3) {
                    iPosition = this.bufAirData.position();
                    int iLimit = this.bufAirData.limit();
                    this.bufAirData.position(iPosition2);
                    this.bufAirData.limit(iPosition);
                    int iRemaining = this.bufAirData.remaining();
                    byte[] bArr = new byte[iRemaining];
                    this.bufAirData.get(bArr, 0, iRemaining);
                    parseCmdEvtNew(bArr);
                    this.bufAirData.position(iPosition);
                    this.bufAirData.limit(iLimit);
                    b = -1;
                    c = 0;
                    iPosition2 = iPosition;
                }
                c = 1;
            }
            this.bufAirData.position(iPosition);
            this.bufAirData.compact();
            if (this.bufAirData.remaining() < 256) {
                this.bufAirData.clear();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0217 A[PHI: r13
      0x0217: PHI (r13v10 boolean) = (r13v6 boolean), (r13v15 boolean) binds: [B:116:0x022e, B:108:0x0215] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:110:0x0219 A[PHI: r13
      0x0219: PHI (r13v8 boolean) = (r13v6 boolean), (r13v15 boolean) binds: [B:116:0x022e, B:108:0x0215] A[DONT_GENERATE, DONT_INLINE]] */
    public void OnHandleCanBasicStatusCmd(byte[] bydata) {
        boolean z;
        boolean z2;
        Log.i(TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
        if (mApp.getCanCarType() != 1710 && mApp.getCanCarType() != 1700 && mApp.getCanCarType() != 143) {
            if (!((mApp.getCanCarType() == 144) | (mApp.getCanCarType() == 145)) && mApp.getCanCarType() != 146 && mApp.getCanCarType() != 100 && mApp.getCanCarType() != 99 && mApp.getCanCarType() != 29 && mApp.getCanCarType() != 28) {
                byte b = (byte) (bydata[2] & 241);
                mbyDoorData = b;
                boolean z3 = (bydata[2] & 128) > 0;
                boolean z4 = (bydata[2] & 64) > 0;
                boolean z5 = (bydata[2] & 32) > 0;
                boolean z6 = (bydata[2] & 16) > 0;
                boolean z7 = (bydata[2] & 8) > 0;
                boolean z8 = (bydata[2] & 1) > 0;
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
                if (z4) {
                    mbyDoorData = (byte) (BIT_ON(b, 7) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(b, 7) & 255);
                }
                if (z3) {
                    mbyDoorData = (byte) (BIT_ON(mbyDoorData, 6) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 6) & 255);
                }
                if (z6) {
                    mbyDoorData = (byte) (BIT_ON(mbyDoorData, 5) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 5) & 255);
                }
                if (z5) {
                    mbyDoorData = (byte) (BIT_ON(mbyDoorData, 4) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 4) & 255);
                }
                if (z7) {
                    mbyDoorData = (byte) (BIT_ON(mbyDoorData, 3) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 3) & 255);
                }
                if (z8) {
                    mbyDoorData = (byte) (BIT_ON(mbyDoorData, 2) & 255);
                } else {
                    mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 2) & 255);
                }
                mbyDoorDataOld = mbyDoorData;
                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
                this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
                if ((mApp.getCanCarType() == 44 || mApp.getCanCarType() == 73 || mApp.getCanCarType() == 74) && this.mSrv != null) {
                    byte b2 = bydata[3];
                    Intent intent2 = new Intent(EventUtils.CAN_BASIC_EVT);
                    intent2.putExtra(EventUtils.CAR_BASIC_DATA, (int) b2);
                    this.mSrv.sendBroadcastAsUser(intent2, UserHandle.ALL);
                    Log.i(TAG, "CAN_BASIC_EVT: " + ((int) b2));
                    return;
                }
                return;
            }
        }
        boolean z9 = (bydata[2] & 2) > 0;
        boolean z10 = (bydata[2] & 1) > 0;
        int i = this.mLogoType;
        if (i == 198 || i == 199 || this.mCarType == 264) {
            this.mProvider.getRecordBoolean("Sys_YouTai_Car_Set", false);
            z = (bydata[2] & 4) > 0;
            if ((bydata[2] & 8) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z = (bydata[2] & 8) > 0;
            if ((bydata[2] & 4) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        boolean z11 = (bydata[2] & 16) > 0;
        boolean z12 = (bydata[2] & 32) > 0;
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
        if (z2) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 5) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 5) & 255);
        }
        if (z) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 4) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 4) & 255);
        }
        if (z11) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 3) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 3) & 255);
        }
        if (z12) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 2) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 2) & 255);
        }
        byte b3 = mbyDoorDataOld;
        byte b4 = mbyDoorData;
        if (b3 != b4) {
            mbyDoorDataOld = b4;
            Intent intent3 = new Intent(EventUtils.ACCORD_DOOR_INFO);
            intent3.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
            this.mSrv.sendBroadcastAsUser(intent3, UserHandle.ALL);
        }
    }

    public void OnHandleCanWheelTrackCmd(byte[] bydata) {
        int iBIT_ON;
        Log.i(TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
        m_iWheelTrackData = (bydata[2] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        Log.i(TAG, "**** rightBiTrackTmp m_iWheelTrackData*****: " + m_iWheelTrackData);
        int i = m_iWheelTrackData;
        int i2 = i & 2047;
        if ((i & 2048) > 0) {
            Log.i(TAG, "right ===  " + i2);
            iBIT_ON = (4095 - m_iWheelTrackData) / 10;
            Log.i(TAG, "==== &rightBiTrackTmp& ===  " + iBIT_ON);
        } else {
            iBIT_ON = BIT_ON(i2 / 10, 7);
            Log.i(TAG, "==== iTrackTmp ===  " + iBIT_ON);
        }
        Intent intent = new Intent("com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT");
        intent.putExtra("com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
        this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
        byte[] bArr = {bydata[4], bydata[2], bydata[3]};
        Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
        this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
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

    public void sendAirBoxData(byte[] data) {
        Log.i(TAG, "sendAirBoxData bVwPlugBox: " + this.bVwPlugBox);
        byte[] bArr = new byte[data.length + 1];
        if (this.bVwPlugBox) {
            bArr = new byte[data.length + 2];
            bArr[0] = 13;
            bArr[1] = 8;
            ArrayCopyUtil.arraycopy(data, 0, bArr, 2, data.length);
        } else {
            bArr[0] = 48;
            ArrayCopyUtil.arraycopy(data, 0, bArr, 1, data.length);
        }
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
