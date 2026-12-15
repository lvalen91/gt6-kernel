package com.szchoiceway.canbus.CanParase;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.RemoteException;
import android.util.Log;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class RZCAtmosphereCan implements OnCanParaseListener {
    private static final String TAG = "RZCAtmosphereCan";
    private static CanApp mApp;
    private VWCanBoxReceiver mAirBoxModule;
    private Context mSrv;
    private ByteBuffer bufCanData = ByteBuffer.wrap(new byte[512]);
    private ByteBuffer bufAirData = ByteBuffer.wrap(new byte[512]);
    byte[] mAirData = new byte[8];

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void enableBackcarMode(boolean enable) {
    }

    public void enableXFYCanBox(boolean enable) {
    }

    public boolean isAirBoxUpgradeMode() {
        return false;
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public boolean isInRightAuxMode() {
        return false;
    }

    public boolean isLeftBeltOn() {
        return true;
    }

    public boolean isRightBeltOn() {
        return true;
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void recCanData(byte[] bydata) {
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void refreshCanInfor() {
    }

    public RZCAtmosphereCan(Context context) {
        this.mSrv = null;
        this.mAirBoxModule = null;
        this.mSrv = context;
        mApp = (CanApp) context.getApplicationContext();
        this.mAirBoxModule = new VWCanBoxReceiver();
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

    public void recAirData(byte[] bydata) {
        recCanData2E(bydata);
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
            if (RZCAtmosphereCan.this.mSrv != null) {
                RZCAtmosphereCan.this.mSrv.registerReceiver(this, intentFilter);
            }
        }

        public void unregisterReceiver() {
            if (this.register) {
                if (RZCAtmosphereCan.this.mSrv != null) {
                    RZCAtmosphereCan.this.mSrv.unregisterReceiver(this);
                }
                this.register = false;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_MSG_CAN_ATADATA)) {
                try {
                    if (RZCAtmosphereCan.mApp != null && RZCAtmosphereCan.mApp.getEvtService() != null && RZCAtmosphereCan.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                Log.i(RZCAtmosphereCan.TAG, "MCU_MSG_CAN_ATADATA***: " + EventUtils.bytesToHexString(byteArrayExtra));
                byte[] bArr = new byte[byteArrayExtra.length - 1];
                ArrayCopyUtil.arraycopy(byteArrayExtra, 0, bArr, 0, byteArrayExtra.length - 1);
                RZCAtmosphereCan.this.recAirData(bArr);
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_CAN_ALL_INFO)) {
                try {
                    if (RZCAtmosphereCan.mApp != null && RZCAtmosphereCan.mApp.getEvtService() != null && RZCAtmosphereCan.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
                Log.i(RZCAtmosphereCan.TAG, "MCU_MSG_CAN_ALL_INFO***: " + EventUtils.bytesToHexString(intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA)));
            }
        }
    }

    public void recCanData2E(byte[] bydata) {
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

    private void parseCmdEvtNew(byte[] byData) {
        if (byData.length >= 2 && (byData[0] & 255) == 124) {
            EventUtils.sendAirInfoBroadcast(this.mSrv, "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_RZC_ATMOSPHERE_INFO", byData);
        }
    }
}
