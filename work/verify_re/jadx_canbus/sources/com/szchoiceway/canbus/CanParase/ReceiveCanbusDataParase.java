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
public class ReceiveCanbusDataParase implements OnCanParaseListener {
    public static final byte CAN_VERSION_CMD = 48;
    private static final byte OULANDE_CAN_GONGFANG = 23;
    private static final String TAG = "ReceiveCanbusDataParase";
    private static CanApp mApp;
    private boolean bVwPlugBox;
    private VWCanBoxReceiver mAirBoxModule;
    private int mAirSupplierID;
    private int mCarType;
    private int mCustomerType;
    private int mLogoType;
    private SysProviderOpt mProvider;
    private Context mSrv;
    private int mUINumber;
    byte[] mAirData = new byte[8];
    private ByteBuffer bufCanData = ByteBuffer.wrap(new byte[512]);
    private ByteBuffer bufAirData = ByteBuffer.wrap(new byte[512]);
    protected boolean mbExitRecThread = false;
    protected Handler mProcessHandler = null;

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

    public ReceiveCanbusDataParase(Context context) {
        this.mSrv = null;
        this.mAirBoxModule = null;
        this.mAirSupplierID = 0;
        this.mProvider = null;
        this.mCarType = 0;
        this.mLogoType = 0;
        this.mCustomerType = 0;
        this.mUINumber = 0;
        this.bVwPlugBox = true;
        this.mSrv = context;
        mApp = (CanApp) context.getApplicationContext();
        this.mAirBoxModule = new VWCanBoxReceiver();
        CanApp canApp = mApp;
        if (canApp != null) {
            this.mProvider = canApp.getProvider();
            this.mCarType = mApp.getCanCarType();
            this.mLogoType = mApp.getLogoType();
            this.mCustomerType = mApp.getmCustomerType();
            this.bVwPlugBox = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_CAN_UPDATE_KEY, this.bVwPlugBox);
            this.mAirSupplierID = mApp.getAirSupplierID();
            this.mUINumber = mApp.getmUINumber();
        }
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void initCanInfor() {
        VWCanBoxReceiver vWCanBoxReceiver = this.mAirBoxModule;
        if (vWCanBoxReceiver != null) {
            vWCanBoxReceiver.registerReceiver();
        }
        startProcessCmdThread();
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void uninCanInfor() {
        VWCanBoxReceiver vWCanBoxReceiver = this.mAirBoxModule;
        if (vWCanBoxReceiver != null) {
            vWCanBoxReceiver.unregisterReceiver();
        }
        stopProcessCmdThread();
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
            if (ReceiveCanbusDataParase.this.mSrv != null) {
                ReceiveCanbusDataParase.this.mSrv.registerReceiver(this, intentFilter);
            }
        }

        public void unregisterReceiver() {
            if (this.register) {
                if (ReceiveCanbusDataParase.this.mSrv != null) {
                    ReceiveCanbusDataParase.this.mSrv.unregisterReceiver(this);
                }
                this.register = false;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(EventUtils.MCU_MSG_CAN_ATADATA)) {
                try {
                    if (ReceiveCanbusDataParase.mApp != null && ReceiveCanbusDataParase.mApp.getEvtService() != null && ReceiveCanbusDataParase.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                byte[] bArr = new byte[byteArrayExtra.length - 1];
                ArrayCopyUtil.arraycopy(byteArrayExtra, 0, bArr, 0, byteArrayExtra.length - 1);
                ReceiveCanbusDataParase.this.recAirData(bArr);
            }
        }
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
                    this.bufAirData.position(iPosition2 - 1);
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

    public void parseCmdEvtNew(byte[] bybuf) {
        if (!checkSum(bybuf)) {
            Log.i(TAG, "check sum =error:: " + EventUtils.bytesToHexString(bybuf));
        }
        try {
            Handler handler = this.mProcessHandler;
            if (handler != null) {
                this.mProcessHandler.sendMessage(handler.obtainMessage(bybuf[1], bybuf));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean checkSum(byte[] byData) {
        if (byData != null && byData.length >= 2) {
            byte b = 0;
            for (int i = 1; i < byData.length - 1; i++) {
                b = (byte) (b + byData[i]);
            }
            if (((byte) (b ^ 255)) == byData[byData.length - 1]) {
                return true;
            }
            Log.e(TAG, "checkSum **********ERROR: ");
        }
        return false;
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.CanParase.ReceiveCanbusDataParase.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    ReceiveCanbusDataParase.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.ReceiveCanbusDataParase.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                ReceiveCanbusDataParase.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(ReceiveCanbusDataParase.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            Log.i(ReceiveCanbusDataParase.TAG, "***processCmd***: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[1];
                            if (b == 23) {
                                byte[] bArr = new byte[bydata.length + 3];
                                bArr[0] = EventUtils.CMD_CANBUS_ALL_ADD;
                                bArr[1] = 46;
                                bArr[bydata.length + 2] = 34;
                                ArrayCopyUtil.arraycopy(bydata, 0, bArr, 2, bydata.length);
                                Intent intent = new Intent(EventUtils.MCU_MSG_CAN_ALL_INFO);
                                intent.putExtra(EventUtils.CAR_AIR_DATA, bArr);
                                if (ReceiveCanbusDataParase.this.mSrv != null) {
                                    ReceiveCanbusDataParase.this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
                                    return;
                                }
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            byte[] bArr2 = new byte[bydata.length + 3];
                            bArr2[0] = EventUtils.CMD_CANBUS_ALL_ADD;
                            bArr2[1] = 46;
                            bArr2[bydata.length + 2] = 34;
                            ArrayCopyUtil.arraycopy(bydata, 0, bArr2, 2, bydata.length);
                            Intent intent2 = new Intent(EventUtils.MCU_MSG_CAN_ALL_INFO);
                            intent2.putExtra(EventUtils.CAR_AIR_DATA, bArr2);
                            if (ReceiveCanbusDataParase.this.mSrv != null) {
                                ReceiveCanbusDataParase.this.mSrv.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            if (ReceiveCanbusDataParase.mApp == null || ReceiveCanbusDataParase.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                ReceiveCanbusDataParase.mApp.getEvtService().SetCanVer2(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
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
}
