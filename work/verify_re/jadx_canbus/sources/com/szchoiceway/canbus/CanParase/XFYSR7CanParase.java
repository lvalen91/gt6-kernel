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
public class XFYSR7CanParase implements OnCanParaseListener {
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 53;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final int DT_AIR_INFOR = 115;
    private static final int DT_CAR_INFOR = 114;
    private static final int DT_CAR_LIGHT = 24;
    private static final int DT_RADAR_INFOR = 66;
    private static final int DT_SPEED_INFOR = 19;
    private static final int DT_VER_INOFOR = 97;
    private static final int DT_XFY_AIR_INFOR = 85;
    private static final String TAG = "XFYSR7CanParase";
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
    private VWCanBoxReceiver mAirBoxModule;
    private int mAirSupplierID;
    private int mCarType;
    private int mCustomerType;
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
    private int airBoxBinPackageSize = 0;
    private boolean mFirstTimer = true;
    private long mCurTick = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.XFYSR7CanParase.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4146) {
                return;
            }
            if (XFYSR7CanParase.this.mSrv != null) {
                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                intent.putExtra(EventUtils.CAR_DOOR_DATA, XFYSR7CanParase.mbyDoorData);
                XFYSR7CanParase.this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
            }
            XFYSR7CanParase.this.mhandler.removeMessages(4146);
            XFYSR7CanParase.this.mhandler.sendEmptyMessageDelayed(4146, 2000L);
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

    public XFYSR7CanParase(Context srv) {
        this.mSrv = null;
        this.mAirBoxModule = null;
        this.mCustomerType = 0;
        this.mProvider = null;
        this.mCarType = 0;
        this.mAirSupplierID = 0;
        this.mSrv = srv;
        mApp = (CanApp) srv.getApplicationContext();
        this.mAirBoxModule = new VWCanBoxReceiver();
        CanApp canApp = mApp;
        if (canApp != null) {
            SysProviderOpt provider = canApp.getProvider();
            this.mProvider = provider;
            this.mCarType = provider.getRecordInteger("Sys_CarType", this.mCarType);
            this.mCustomerType = this.mProvider.getRecordInteger("Sys_CustomerType", this.mCustomerType);
            this.mAirSupplierID = this.mProvider.getRecordInteger("Sys_camry_air_Supplier_id", this.mAirSupplierID);
        }
        if (this.mAirSupplierID == 5) {
            enableXFYCanBox(true);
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
        if (this.isXFYCanBox) {
            recCanData2E(bydata);
            return;
        }
        if (bydata == null || bydata.length <= 2) {
            return;
        }
        boolean z = true;
        if (bydata[1] != 85 || bydata.length < 11) {
            if (bydata[1] != 97 || bydata.length < 10 || this.isXFYCanVerRec) {
                return;
            }
            this.mProvider.updateRecord(SysProviderOpt.CAN_XFY_AIR_BOX_VER, String.format("Old 20%02d.%02d.%02d v1.%02d", Integer.valueOf(bydata[4] & 255), Integer.valueOf(bydata[5] & 255), Integer.valueOf(bydata[6] & 255), Integer.valueOf(bydata[7] & 255)));
            this.isXFYCanVerRec = true;
            return;
        }
        int i = 0;
        while (true) {
            if (i >= 6) {
                z = false;
                break;
            } else if (bydata[i + 3] != this.mAirData[i]) {
                break;
            } else {
                i++;
            }
        }
        if (z) {
            this.mFirstTimer = false;
            ArrayCopyUtil.arraycopy(bydata, 3, this.mAirData, 0, 8);
            EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_AIR_INFO, this.mAirData);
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

    private void parseCmdEvtNew(byte[] byData) {
        if (byData.length < 2) {
            return;
        }
        int i = byData[0] & 255;
        if (i == 19) {
            onCarSpeedEvt(byData);
            return;
        }
        if (i == 36) {
            OnHandleCanBasicStatusCmd(byData);
            return;
        }
        if (i == 41) {
            OnHandleCanWheelTrackCmd(byData);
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
        byte[] bArr = new byte[byData.length + 3];
        bArr[0] = EventUtils.CMD_CANBUS_ALL_ADD;
        bArr[1] = 46;
        bArr[byData.length + 2] = 34;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 2, byData.length);
        Context context = this.mSrv;
        if (context != null) {
            EventUtils.sendAirInfoBroadcast(context, EventUtils.MCU_MSG_CAN_ALL_INFO, bArr);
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
        if (i == 85) {
            onXFYCarAirInforEvt(byData);
        } else if (i == 97) {
            onVerInforEvt(byData);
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

    private void onXFYCarAirInforEvt(byte[] byData) {
        boolean z;
        if (byData == null || byData.length < 8) {
            return;
        }
        int i = 0;
        while (true) {
            z = true;
            if (i >= 6) {
                z = false;
                break;
            } else {
                if (byData[i + 2] != this.mAirData[i]) {
                    if (i == 5) {
                        break;
                    } else {
                        break;
                    }
                }
                i++;
            }
        }
        if (z) {
            this.mFirstTimer = false;
            ArrayCopyUtil.arraycopy(byData, 2, this.mAirData, 0, 7);
            EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_CANBUS_AIR_INFO, this.mAirData);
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
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(EventUtils.MCU_MSG_CAN_ATADATA);
            if (XFYSR7CanParase.this.mSrv != null) {
                XFYSR7CanParase.this.mSrv.registerReceiver(this, intentFilter);
            }
            this.register = true;
        }

        public void unregisterReceiver() {
            if (this.register) {
                if (XFYSR7CanParase.this.mSrv != null) {
                    XFYSR7CanParase.this.mSrv.unregisterReceiver(this);
                }
                this.register = false;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(EventUtils.MCU_MSG_CAN_ATADATA)) {
                try {
                    if (XFYSR7CanParase.mApp != null && XFYSR7CanParase.mApp.getEvtService() != null && XFYSR7CanParase.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                byte[] bArr = new byte[byteArrayExtra.length - 1];
                ArrayCopyUtil.arraycopy(byteArrayExtra, 0, bArr, 0, byteArrayExtra.length - 1);
                XFYSR7CanParase.this.recAirData(bArr);
            }
        }
    }

    public void recCanData2E(byte[] bydata) {
        if (bydata.length >= 2) {
            this.bufAirData.put(bydata, 1, bydata.length - 1);
            this.bufAirData.flip();
            int i = -1;
            int iPosition = 0;
            boolean z = false;
            int iPosition2 = 0;
            while (this.bufAirData.hasRemaining()) {
                int i2 = this.bufAirData.get() & 255;
                if (i2 == 46 && !z) {
                    iPosition2 = this.bufAirData.position();
                    z = true;
                } else if (z && iPosition2 + 2 == this.bufAirData.position()) {
                    i = i2;
                } else if (i >= 0 && this.bufAirData.position() == iPosition2 + i + 3) {
                    iPosition = this.bufAirData.position();
                    int iLimit = this.bufAirData.limit();
                    this.bufAirData.position(iPosition2);
                    this.bufAirData.limit(iPosition);
                    int iRemaining = this.bufAirData.remaining();
                    byte[] bArr = new byte[iRemaining];
                    this.bufAirData.get(bArr, 0, iRemaining);
                    if (checkSumNew(bArr)) {
                        parseCmdEvtNew(bArr);
                    }
                    this.bufAirData.position(iPosition);
                    this.bufAirData.limit(iLimit);
                    i = -1;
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

    public void OnHandleCanBasicStatusCmd(byte[] bydata) {
        byte b = (byte) (bydata[2] & 241);
        mbyDoorData = b;
        boolean z = (bydata[2] & 128) > 0;
        boolean z2 = (bydata[2] & 64) > 0;
        boolean z3 = (bydata[2] & 32) > 0;
        boolean z4 = (bydata[2] & 16) > 0;
        boolean z5 = (bydata[2] & 8) > 0;
        boolean z6 = (bydata[2] & 1) > 0;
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
            mbyDoorData = (byte) (BIT_ON(b, 7) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(b, 7) & 255);
        }
        if (z) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 6) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 6) & 255);
        }
        if (z4) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 5) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 5) & 255);
        }
        if (z3) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 4) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 4) & 255);
        }
        if (z5) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 3) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 3) & 255);
        }
        if (z6) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 2) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 2) & 255);
        }
        mbyDoorDataOld = mbyDoorData;
        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
        intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
        this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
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
}
