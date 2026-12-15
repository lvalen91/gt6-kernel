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
public class CUSPCanParase implements OnCanParaseListener {
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_SPEED_INFO_CMD1 = 106;
    public static final byte CAN_ENGINE_SPEED_CMD1 = 104;
    public static final byte CAN_XFY_CAR_AIR_INFO_CMD = 85;
    private static final String TAG = "CUSPCanParase";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static CanApp mApp;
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
    private boolean mInAirBoxUpgradeMode = false;
    private boolean isXFYCanBox = false;
    private boolean isXFYCanVerRec = false;
    int iCarSpeed = 0;
    byte byEngineSpeedH = 0;
    byte byEngineSpeedL = 0;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.CUSPCanParase.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4146) {
                return;
            }
            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
            intent.putExtra(EventUtils.CAR_DOOR_DATA, CUSPCanParase.mbyDoorData);
            CUSPCanParase.this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
            CUSPCanParase.this.mHandler.removeMessages(4146);
            CUSPCanParase.this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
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

    public CUSPCanParase(Context srv) {
        this.mSrv = null;
        this.mAirBoxModule = null;
        this.mAirSupplierID = 0;
        this.mProvider = null;
        this.mCarType = 0;
        this.mLogoType = 0;
        this.mCustomerType = 0;
        this.bVwPlugBox = true;
        this.mSrv = srv;
        mApp = (CanApp) srv.getApplicationContext();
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
        this.mProvider.updateRecord(SysProviderOpt.CAN_XFY_AIR_BOX_VER, "");
        this.mAirSupplierID = this.mProvider.getRecordInteger("Sys_camry_air_Supplier_id", this.mAirSupplierID);
        int i = this.mCarType;
        if (i != 45 && i != 46 && i != 247) {
            this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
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

    public boolean isAirBoxUpgradeMode() {
        return this.mInAirBoxUpgradeMode;
    }

    public void enableXFYCanBox(boolean enable) {
        this.isXFYCanBox = enable;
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
        if (i == 36) {
            OnHandleCanBasicStatusCmd(byData);
            return;
        }
        if (i == 85) {
            OnHandleXfyCarAirInfo(byData);
            return;
        }
        if (i == 104) {
            OnHandleCanCarEngineSpeedCmd(byData);
            return;
        }
        if (i == 106) {
            OnHandleCanCarSpeedInfoCmd(byData);
            return;
        }
        byte[] bArr = new byte[byData.length + 3];
        bArr[0] = EventUtils.CMD_CANBUS_ALL_ADD;
        bArr[1] = 46;
        bArr[byData.length + 2] = 34;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 2, byData.length);
        EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_MSG_CAN_ALL_INFO, bArr);
    }

    public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
        int i = (lpCmdData[2] & 255) | ((lpCmdData[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        this.iCarSpeed = i;
        byte[] bArr = {(byte) i, this.byEngineSpeedH, this.byEngineSpeedL};
        Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
        this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
        byte b = (byte) (bydata[3] & 255);
        this.byEngineSpeedH = b;
        byte b2 = (byte) (bydata[2] & 255);
        this.byEngineSpeedL = b2;
        byte[] bArr = {(byte) this.iCarSpeed, b, b2};
        Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
        this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleXfyCarAirInfo(byte[] bydata) {
        int i = (bydata[7] & 255) - 40;
        Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
        intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
        this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
        byte[] bArr = new byte[bydata.length + 1];
        bArr[0] = 85;
        ArrayCopyUtil.arraycopy(bydata, 0, bArr, 1, bydata.length);
        EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_CANBUS_AIR_INFO, bArr);
    }

    public void OnHandleCanBasicStatusCmd(byte[] bydata) {
        byte b = (byte) (bydata[2] & 252);
        mbyDoorData = b;
        if ((bydata[2] & 128) > 0) {
            mbyDoorData = (byte) BIT_ON(b, 6);
        } else {
            mbyDoorData = (byte) BIT_OFF(b, 6);
        }
        if ((bydata[2] & 64) > 0) {
            mbyDoorData = (byte) BIT_ON(mbyDoorData, 7);
        } else {
            mbyDoorData = (byte) BIT_OFF(mbyDoorData, 7);
        }
        if ((bydata[2] & 32) > 0) {
            mbyDoorData = (byte) BIT_ON(mbyDoorData, 4);
        } else {
            mbyDoorData = (byte) BIT_OFF(mbyDoorData, 4);
        }
        if ((bydata[2] & 16) > 0) {
            mbyDoorData = (byte) BIT_ON(mbyDoorData, 5);
        } else {
            mbyDoorData = (byte) BIT_OFF(mbyDoorData, 5);
        }
        byte b2 = mbyDoorDataOld;
        byte b3 = mbyDoorData;
        if (b2 != b3) {
            mbyDoorDataOld = b3;
            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
            intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
            this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    private void parseCmdEvt(byte[] byData) {
        Log.i(TAG, "parseCmdEvt " + EventUtils.bytesToHexString(byData));
        if (byData.length < 2) {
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
            intentFilter.addAction(EventUtils.MCU_MSG_CAN_ALL_INFO);
            this.register = true;
            if (CUSPCanParase.this.mSrv != null) {
                CUSPCanParase.this.mSrv.registerReceiver(this, intentFilter);
            }
        }

        public void unregisterReceiver() {
            if (this.register) {
                if (CUSPCanParase.this.mSrv != null) {
                    CUSPCanParase.this.mSrv.unregisterReceiver(this);
                }
                this.register = false;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_MSG_CAN_ATADATA)) {
                try {
                    if (CUSPCanParase.mApp != null && CUSPCanParase.mApp.getEvtService() != null && CUSPCanParase.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                byte[] bArr = new byte[byteArrayExtra.length - 1];
                ArrayCopyUtil.arraycopy(byteArrayExtra, 0, bArr, 0, byteArrayExtra.length - 1);
                CUSPCanParase.this.recAirData(bArr);
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_CAN_ALL_INFO)) {
                try {
                    if (CUSPCanParase.mApp != null && CUSPCanParase.mApp.getEvtService() != null && CUSPCanParase.mApp.getEvtService().isCanUpgradeMode()) {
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
