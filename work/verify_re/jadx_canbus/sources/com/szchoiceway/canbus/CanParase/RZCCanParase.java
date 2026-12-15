package com.szchoiceway.canbus.CanParase;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class RZCCanParase implements OnCanParaseListener {
    public static final byte CAN_AIR_INFO_CMD = 33;
    private static final String TAG = "RZCCanParase";
    private static CanApp mApp;
    private int logoType;
    private VWCanBoxReceiver mAirBoxModule;
    private int mAirSupplierID;
    private int mCarType;
    private int mCustomerType;
    private SysProviderOpt mProvider;
    private Context mSrv;
    byte[] mAirData = new byte[8];
    byte[] mAirGolf7Data = new byte[14];
    byte[] mAirGolf7DataOld = new byte[14];
    private ByteBuffer bufCanData = ByteBuffer.wrap(new byte[512]);
    private ByteBuffer bufAirData = ByteBuffer.wrap(new byte[512]);
    private boolean mInAirBoxUpgradeMode = false;
    private boolean mFirstTimer = true;
    protected Handler mMyRunableHandler = null;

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

    public RZCCanParase(Context srv) {
        this.mSrv = null;
        this.mAirBoxModule = null;
        this.mProvider = null;
        this.mCarType = 0;
        this.logoType = 0;
        this.mCustomerType = 0;
        this.mAirSupplierID = 0;
        this.mSrv = srv;
        mApp = (CanApp) srv.getApplicationContext();
        this.mAirBoxModule = new VWCanBoxReceiver();
        CanApp canApp = mApp;
        if (canApp != null) {
            SysProviderOpt provider = canApp.getProvider();
            this.mProvider = provider;
            provider.updateRecord(SysProviderOpt.CAN_XFY_AIR_BOX_VER, "");
            this.mCarType = this.mProvider.getRecordInteger("Sys_CarType", this.mCarType);
            this.mCustomerType = this.mProvider.getRecordInteger("Sys_CustomerType", this.mCustomerType);
            this.mAirSupplierID = this.mProvider.getRecordInteger("Sys_camry_air_Supplier_id", this.mAirSupplierID);
            this.logoType = this.mProvider.getRecordInteger("Sys_LogoType", this.logoType);
        }
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void initCanInfor() {
        startMyRunableThread();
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

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public byte[] getAirData(int dataType, byte[] byData) {
        if (byData != null && byData.length > 0) {
            byte[] bArr = this.mAirData;
            ArrayCopyUtil.arraycopy(bArr, 0, byData, 0, Math.min(byData.length, bArr.length));
        }
        return this.mAirData;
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
        Log.i(TAG, "parseCmdEvtNew: " + EventUtils.bytesToHexString(byData));
        boolean z = false;
        if ((byData[0] & 255) == 33) {
            ArrayCopyUtil.arraycopy(byData, 2, this.mAirGolf7DataOld, 0, 11);
            if (!Arrays.equals(this.mAirGolf7DataOld, this.mAirGolf7Data)) {
                ArrayCopyUtil.arraycopy(this.mAirGolf7DataOld, 0, this.mAirGolf7Data, 0, 11);
                z = true;
            }
            if (z) {
                Log.i(TAG, "mAirGolf7Data: " + EventUtils.bytesToHexString(this.mAirGolf7Data));
                EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_CANBUS_AIR_INFO, this.mAirGolf7Data);
                return;
            }
            return;
        }
        Log.i("default", "parseCmdEvt " + EventUtils.bytesToHexString(byData));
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
            if (RZCCanParase.this.mSrv != null) {
                RZCCanParase.this.mSrv.registerReceiver(this, intentFilter);
            }
        }

        public void unregisterReceiver() {
            if (this.register) {
                if (RZCCanParase.this.mSrv != null) {
                    RZCCanParase.this.mSrv.unregisterReceiver(this);
                }
                this.register = false;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(EventUtils.MCU_MSG_CAN_ATADATA)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                try {
                    if (RZCCanParase.this.mMyRunableHandler != null) {
                        RZCCanParase.this.mMyRunableHandler.sendMessage(RZCCanParase.this.mMyRunableHandler.obtainMessage(byteArrayExtra[1], byteArrayExtra));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void startMyRunableThread() {
        if (this.mMyRunableHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.CanParase.RZCCanParase.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    RZCCanParase.this.mMyRunableHandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.RZCCanParase.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null) {
                                return;
                            }
                            try {
                                if (RZCCanParase.mApp != null && RZCCanParase.mApp.getEvtService() != null && RZCCanParase.mApp.getEvtService().isCanUpgradeMode()) {
                                    return;
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            Log.i(RZCCanParase.TAG, "MCU_MSG_CAN_ATADATA***: " + EventUtils.bytesToHexString(bArr));
                            byte[] bArr2 = new byte[bArr.length - 1];
                            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 0, bArr.length - 1);
                            RZCCanParase.this.recAirData(bArr2);
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }
}
