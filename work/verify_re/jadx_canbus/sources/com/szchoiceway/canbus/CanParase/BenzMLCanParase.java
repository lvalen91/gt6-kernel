package com.szchoiceway.canbus.CanParase;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class BenzMLCanParase implements OnCanParaseListener {
    private static final String TAG = "BenzMLCanParase";
    private static final int WHAT_CAN_A6_DATA_EVT = 1;
    private static final int WHAT_GET_CAN_A6_DATA_EVT = 0;
    private static CanApp mApp;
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
    private boolean isXFYCanBox = false;
    private boolean isXFYCanVerRec = false;
    private boolean mInAirBoxUpgradeMode = false;
    private boolean mFirstTimer = true;
    private int g_byKeyVal = 0;
    private int receive_can_key_time = 0;
    private int iCanCar_button = 0;
    private int iCAN_RECE_BUTTON_FLAG = 0;

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void enableBackcarMode(boolean enable) {
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public boolean isInRightAuxMode() {
        return false;
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void recCanData(byte[] bydata) {
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void refreshCanInfor() {
    }

    public BenzMLCanParase(Context context) {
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

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public byte[] getAirData(int dataType, byte[] byData) {
        if (byData != null && byData.length > 0) {
            byte[] bArr = this.mAirData;
            ArrayCopyUtil.arraycopy(bArr, 0, byData, 0, Math.min(byData.length, bArr.length));
        }
        return this.mAirData;
    }

    public boolean isAirBoxUpgradeMode() {
        return this.mInAirBoxUpgradeMode;
    }

    public void enableXFYCanBox(boolean enable) {
        this.isXFYCanBox = enable;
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
        if (byData.length < 2) {
            return;
        }
        Log.i(TAG, "parseCmdEvtNew: " + EventUtils.bytesToHexString(byData));
        if ((byData[0] & 255) == 2) {
            OnHandleCanKeyCmd(byData);
            return;
        }
        Log.i("default", "parseCmdEvt " + EventUtils.bytesToHexString(byData));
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

    private void parseCmdEvt(byte[] byData) {
        if (byData.length < 2) {
            return;
        }
        byte b = byData[1];
        Log.i("default", "parseCmdEvt " + EventUtils.bytesToHexString(byData));
    }

    public void OnHandleCanKeyCmd(byte[] bydata) {
        if (bydata[3] == 1) {
            this.iCAN_RECE_BUTTON_FLAG = 0;
            this.receive_can_key_time = 0;
            if (bydata[2] != 0) {
                this.iCanCar_button = bydata[2] & 255;
                Log.i(TAG, "iCanCar_button == " + this.iCanCar_button);
                this.iCAN_RECE_BUTTON_FLAG = 1;
            }
        } else if (bydata[3] == 0) {
            this.receive_can_key_time = 0;
            if (this.iCAN_RECE_BUTTON_FLAG == 1) {
                this.iCAN_RECE_BUTTON_FLAG = 0;
                int i = this.iCanCar_button;
                if (i <= 255) {
                    if (i == 1) {
                        this.g_byKeyVal = 55;
                    }
                    this.iCanCar_button = 0;
                }
            }
        } else if (bydata[3] == 2) {
            this.receive_can_key_time++;
            int i2 = this.iCanCar_button;
            if (i2 == 1 || i2 == 2) {
                this.iCAN_RECE_BUTTON_FLAG = 0;
            } else {
                this.g_byKeyVal = 0;
            }
        }
        if (this.iCAN_RECE_BUTTON_FLAG != 0 || this.g_byKeyVal == 0) {
            return;
        }
        Log.i(TAG, "Can key Num == " + this.g_byKeyVal);
        if (mApp != null) {
            sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", this.g_byKeyVal);
        }
        this.g_byKeyVal = 0;
    }

    public static void sendBroadcastCanKeyExtra(Context context, String action, int iExtraData) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra("com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA", iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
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
            if (BenzMLCanParase.this.mSrv != null) {
                BenzMLCanParase.this.mSrv.registerReceiver(this, intentFilter);
            }
        }

        public void unregisterReceiver() {
            if (this.register) {
                if (BenzMLCanParase.this.mSrv != null) {
                    BenzMLCanParase.this.mSrv.unregisterReceiver(this);
                }
                this.register = false;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(EventUtils.MCU_MSG_CAN_ATADATA)) {
                try {
                    if (BenzMLCanParase.mApp != null && BenzMLCanParase.mApp.getEvtService() != null && BenzMLCanParase.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                Log.i(BenzMLCanParase.TAG, "MCU_MSG_CAN_ATADATA***: " + EventUtils.bytesToHexString(byteArrayExtra));
                byte[] bArr = new byte[byteArrayExtra.length - 1];
                ArrayCopyUtil.arraycopy(byteArrayExtra, 0, bArr, 0, byteArrayExtra.length - 1);
                BenzMLCanParase.this.recAirData(bArr);
            }
        }
    }

    public void recCanData2E(byte[] bydata) {
        Log.i(TAG, "2E recCanData:" + EventUtils.bytesToHexString(bydata));
        if (bydata.length >= 2) {
            this.bufAirData.put(bydata, 1, bydata.length - 1);
            this.bufAirData.flip();
            int i = -1;
            int iPosition = 0;
            char c = 0;
            int iPosition2 = 0;
            while (this.bufAirData.hasRemaining()) {
                byte b = this.bufAirData.get();
                if (c == 0 && b == 46) {
                    iPosition2 = this.bufAirData.position();
                } else if (c == 1 && b == 46) {
                    iPosition2 = this.bufAirData.position();
                } else if (c == 1 && b != 46) {
                    c = 2;
                } else if (c == 2) {
                    i = b & 255;
                    c = 3;
                } else if (i >= 0 && c == 3 && this.bufAirData.position() == iPosition2 + i + 3) {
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
                    i = -1;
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
}
