package com.szchoiceway.canbus.CanParase;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class YemaCanParase implements OnCanParaseListener {
    private static final int DT_AIR_INFOR = 115;
    private static final int DT_CAR_INFOR = 114;
    private static final int DT_CAR_LIGHT = 24;
    private static final int DT_RADAR_INFOR = 66;
    private static final int DT_SPEED_INFOR = 19;
    private static final int DT_VER_INOFOR = 97;
    private static final int DT_XFY_AIR_INFOR = 85;
    private static final String TAG = "YemaCanParase";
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
    private static CanApp mApp;
    private VWCanBoxReceiver mAirBoxModule;
    private int mAirSupplierID;
    private int mCarType;
    private int mCustomerType;
    private int mLogoType;
    private SysProviderOpt mProvider;
    private Context mSrv;
    byte[] mAirData = new byte[8];
    byte[] mAirRearData = new byte[8];
    private ByteBuffer bufCanData = ByteBuffer.wrap(new byte[512]);
    private ByteBuffer bufAirData = ByteBuffer.wrap(new byte[512]);
    private boolean mInRightAuxMode = false;
    boolean mRadarOnOff = false;
    byte[] mSpeedData = new byte[3];
    byte mDoorState = 0;
    private boolean mInAirBoxUpgradeMode = false;
    private boolean isXFYCanBox = false;
    private boolean isXFYCanVerRec = false;
    private byte mCarLastKey = 0;
    private long mCarKeyTickCount = 0;
    boolean mInBackcarMode = false;
    private boolean mFirstTimer = true;
    private long mCurTick = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.YemaCanParase.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 242) {
                Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                YemaCanParase.this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
                return;
            }
            if (i != 245) {
                if (i != 247) {
                    return;
                }
                YemaCanParase.sendBroadcastCanKeyExtra(YemaCanParase.this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", msg.arg1);
                return;
            }
            Message messageObtainMessage = obtainMessage(245);
            byte b = (byte) (msg.arg1 & 255);
            messageObtainMessage.arg1 = b;
            if (b == 18) {
                Log.i(YemaCanParase.TAG, "EventUtils.MCU_KEY_VOL_ADD");
                YemaCanParase.sendBroadcastCanKeyExtra(YemaCanParase.this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 18);
                sendMessageDelayed(messageObtainMessage, 100L);
            } else {
                if (b != 19) {
                    return;
                }
                Log.i(YemaCanParase.TAG, "EventUtils.MCU_KEY_VOL_SUB");
                YemaCanParase.sendBroadcastCanKeyExtra(YemaCanParase.this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 19);
                sendMessageDelayed(messageObtainMessage, 100L);
            }
        }
    };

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

    public YemaCanParase(Context srv) {
        this.mSrv = null;
        this.mAirBoxModule = null;
        this.mProvider = null;
        this.mCarType = 0;
        this.mLogoType = 0;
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
            this.mLogoType = this.mProvider.getRecordInteger("Sys_LogoType", this.mLogoType);
            this.mCustomerType = this.mProvider.getRecordInteger("Sys_CustomerType", this.mCustomerType);
            this.mAirSupplierID = this.mProvider.getRecordInteger("Sys_camry_air_Supplier_id", this.mAirSupplierID);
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
        Log.i(TAG, "onCmdMcuCarAirEvent: " + EventUtils.bytesToHexString(bydata));
        if (bydata.length >= 2) {
            this.bufAirData.put(bydata, 1, bydata.length - 1);
            this.bufAirData.flip();
            byte b = -1;
            int iPosition = 0;
            boolean z = false;
            boolean z2 = false;
            int iPosition2 = 0;
            while (this.bufAirData.hasRemaining()) {
                byte b2 = this.bufAirData.get();
                int i = b2 & 255;
                if (i == 255) {
                    if (!z && !z2) {
                        z2 = false;
                        z = true;
                    } else if (!z && !z2) {
                        z = false;
                    } else if (!z2 && iPosition2 + 2 == this.bufAirData.position()) {
                        b = b2;
                    } else if (b < 0 && this.bufAirData.position() == iPosition2 + b + 3) {
                        iPosition = this.bufAirData.position();
                        int iLimit = this.bufAirData.limit();
                        this.bufAirData.position(iPosition2);
                        this.bufAirData.limit(iPosition);
                        int iRemaining = this.bufAirData.remaining();
                        byte[] bArr = new byte[iRemaining];
                        this.bufAirData.get(bArr, 0, iRemaining);
                        Log.i(TAG, "recCanData: " + checkSum(bArr));
                        if (checkSum(bArr)) {
                            parseCmdEvt(bArr);
                        }
                        this.bufAirData.position(iPosition);
                        this.bufAirData.limit(iLimit);
                        b = -1;
                        z = false;
                        z2 = false;
                        iPosition2 = iPosition;
                    }
                } else if (i == 85 && z && !z2) {
                    iPosition2 = this.bufAirData.position();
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
            this.bufAirData.position(iPosition);
            this.bufAirData.compact();
            if (this.bufAirData.remaining() < 256) {
                this.bufAirData.clear();
            }
        }
    }

    private boolean checkSum(byte[] byData) {
        if (byData != null && byData.length >= 2) {
            byte b = 0;
            for (int i = 0; i < byData.length - 1; i++) {
                b = (byte) (b + byData[i]);
            }
            if (b == byData[byData.length - 1]) {
                return true;
            }
        }
        return false;
    }

    public void recAirData(byte[] bydata) {
        CanApp canApp;
        CanApp canApp2;
        Log.i(TAG, "recAirData: " + EventUtils.bytesToHexString(bydata));
        if (this.isXFYCanBox) {
            recCanData(bydata);
            return;
        }
        if (bydata == null || bydata.length <= 2) {
            return;
        }
        boolean z = true;
        if (bydata[1] == 85 && bydata.length >= 11) {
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
                Log.i(TAG, "recAirData22: " + EventUtils.bytesToHexString(bydata));
                this.mFirstTimer = false;
                ArrayCopyUtil.arraycopy(bydata, 3, this.mAirData, 0, 8);
                EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_AIR_INFO, this.mAirData);
                EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_CANBUS_AIR_INFO, this.mAirData);
                return;
            }
            return;
        }
        if (bydata[1] == 86 && bydata.length >= 11) {
            int i2 = 0;
            while (true) {
                if (i2 >= 6) {
                    z = false;
                    break;
                } else if (bydata[i2 + 3] != this.mAirRearData[i2]) {
                    break;
                } else {
                    i2++;
                }
            }
            if (z) {
                Log.i(TAG, "recAirData Rear: " + EventUtils.bytesToHexString(bydata));
                ArrayCopyUtil.arraycopy(bydata, 3, this.mAirRearData, 0, 8);
                EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_CAN_AIR_REAR_INFO, this.mAirRearData);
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
        if (bydata[1] == 46 && bydata[2] == 87 && bydata.length >= 10) {
            String str = "cyt-0x" + Integer.toHexString(bydata[4] & 255) + "-0x" + Integer.toHexString(bydata[5] & 255) + "-" + ((int) bydata[6]) + "-" + ((int) bydata[7]) + "-" + ((int) bydata[8]) + "-V" + ((int) bydata[9]);
            Log.i(TAG, "strMcuVer: " + str);
            if (str == null || (canApp2 = mApp) == null || canApp2.getEvtService() == null) {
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
        if (bydata[1] != 87 || bydata.length < 9) {
            return;
        }
        String str2 = "cyt-0x" + Integer.toHexString(bydata[3] & 255) + "-0x" + Integer.toHexString(bydata[4] & 255) + "-" + ((int) bydata[5]) + "-" + ((int) bydata[6]) + "-" + ((int) bydata[7]) + "-V" + ((int) bydata[8]);
        Log.i(TAG, "strMcuVer: " + str2);
        if (str2 == null || (canApp = mApp) == null || canApp.getEvtService() == null) {
            return;
        }
        try {
            mApp.getEvtService().SetCanVer2(str2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    private void parseCmdEvt(byte[] byData) {
        if (byData.length < 2) {
            return;
        }
        Log.i(TAG, "parseCmdEvt " + EventUtils.bytesToHexString(byData));
        int i = byData[0] & 255;
        if (i == 0) {
            if (byData.length >= 6) {
                CanApp canApp = mApp;
                if (canApp != null && canApp.getEvtService() != null) {
                    try {
                        if (!mApp.getEvtService().IsBackCarConneted()) {
                            if ((byData[2] & 128 & 255) > 0) {
                                if (!this.mInRightAuxMode) {
                                    this.mInRightAuxMode = true;
                                    this.mhandler.removeMessages(242);
                                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) byData[2]);
                                    this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                            } else if (this.mInRightAuxMode) {
                                this.mInRightAuxMode = false;
                                this.mhandler.removeMessages(242);
                                this.mhandler.sendEmptyMessageDelayed(242, 0L);
                            }
                        }
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                byte[] bArr = {byData[4], byData[5], byData[6]};
                Intent intent2 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                intent2.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                this.mSrv.sendBroadcastAsUser(intent2, UserHandle.ALL);
                return;
            }
            return;
        }
        if (i == 21) {
            if (byData.length >= 12) {
                byte[] bArr2 = new byte[9];
                ArrayCopyUtil.arraycopy(byData, 2, bArr2, 0, 9);
                EventUtils.sendBroadcastRadar(this.mSrv, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr2);
                return;
            }
            return;
        }
        if (i == 41) {
            sendBroadcastCanDataExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", byData[2] & 255);
            return;
        }
        if (i == 80) {
            try {
                CanApp canApp2 = mApp;
                if (canApp2 != null && canApp2.getEvtService() != null) {
                    mApp.getEvtService().responseCanUpgradeEvent(byData[2]);
                }
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
            if ((byData[2] & 255) != 1) {
                return;
            }
            try {
                CanApp canApp3 = mApp;
                if (canApp3 == null || canApp3.getEvtService() == null) {
                    return;
                }
                mApp.getEvtService().responseCanUpgradeMode();
                return;
            } catch (RemoteException e3) {
                e3.printStackTrace();
                return;
            }
        }
        if (i != 81) {
            switch (i) {
                case 32:
                    if (byData.length > 2) {
                        Intent intent3 = new Intent(EventUtils.MCU_CAR_DOOR_INFO);
                        intent3.putExtra(EventUtils.CAR_DOOR_DATA, byData[2]);
                        this.mSrv.sendBroadcastAsUser(intent3, UserHandle.ALL);
                    }
                    break;
                case 33:
                    if (byData.length >= 3) {
                        onCanKeyEvent((byte) (byData[2] & 255));
                    }
                    break;
                case 34:
                    if (byData.length >= 4) {
                        Log.i(TAG, "Can ver: " + EventUtils.bytesToHexString(byData));
                        String str = "" + ((int) byData[2]) + "-" + ((int) byData[3]);
                        Log.i(TAG, "Can ver: " + str);
                        CanApp canApp4 = mApp;
                        if (canApp4 != null && canApp4.getEvtService() != null) {
                            try {
                                mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e4) {
                                e4.printStackTrace();
                                return;
                            }
                            break;
                        }
                    }
                    break;
            }
            return;
        }
        int i2 = byData[2] & 255;
        if (i2 == 2) {
            try {
                CanApp canApp5 = mApp;
                if (canApp5 == null || canApp5.getEvtService() == null) {
                    return;
                }
                mApp.getEvtService().responseCanUpgradeDataEvent((byte) 2);
                return;
            } catch (RemoteException e5) {
                e5.printStackTrace();
                return;
            }
        }
        if (i2 == 3) {
            try {
                CanApp canApp6 = mApp;
                if (canApp6 == null || canApp6.getEvtService() == null) {
                    return;
                }
                mApp.getEvtService().responseCanUpgradeDataEvent((byte) 3);
                return;
            } catch (RemoteException e6) {
                e6.printStackTrace();
                return;
            }
        }
        if (i2 != 4) {
            return;
        }
        try {
            CanApp canApp7 = mApp;
            if (canApp7 == null || canApp7.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().responseCanUpgradeDataEvent((byte) 4);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:118:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:130:0x020b  */
    protected void onCanKeyEvent(byte key) {
        int i;
        int i2 = key & 255;
        int i3 = 0;
        if (i2 != 0) {
            this.mCarLastKey = (byte) 0;
            this.mhandler.removeMessages(245);
        }
        switch (i2) {
            case 0:
                byte b = this.mCarLastKey;
                if (b == 18) {
                    this.mhandler.removeMessages(245);
                    this.mCarLastKey = (byte) 0;
                } else if (b == 19) {
                    this.mhandler.removeMessages(245);
                    this.mCarLastKey = (byte) 0;
                } else {
                    if (SystemClock.elapsedRealtime() - this.mCarKeyTickCount < 950 && this.mCarLastKey != 0) {
                        this.mhandler.removeMessages(247);
                        byte b2 = this.mCarLastKey;
                        if (b2 == 1) {
                            i = 3;
                        } else if (b2 == 2) {
                            i = 2;
                        } else if (b2 == 3) {
                            i = 3;
                        } else if (b2 == 4 || b2 == 6) {
                            i = 2;
                        } else if (b2 == 7) {
                            i = 3;
                        } else if (b2 == 13) {
                            i = 22;
                        } else if (b2 == 14) {
                            i = 23;
                        } else if (b2 == 33) {
                            i = 16;
                        } else if (b2 != 34) {
                            switch (b2) {
                                case 16:
                                    i = 36;
                                    break;
                                case 17:
                                    i = 37;
                                    break;
                                case 18:
                                    i = 38;
                                    break;
                                case 19:
                                    i = 39;
                                    break;
                                case 20:
                                    i = 40;
                                    break;
                                case 21:
                                    i = 41;
                                    break;
                                case 22:
                                    i = 42;
                                    break;
                                case 23:
                                    i = 43;
                                    break;
                                case 24:
                                    i = 44;
                                    break;
                                case 25:
                                    i = 45;
                                    break;
                                case 26:
                                    i = -74;
                                    break;
                                case 27:
                                    i = -73;
                                    break;
                                default:
                                    i = 0;
                                    break;
                            }
                        } else {
                            i = 116;
                        }
                        this.mCarLastKey = (byte) 0;
                        if (i != 0) {
                            Message messageObtainMessage = this.mhandler.obtainMessage(247);
                            messageObtainMessage.arg1 = i;
                            this.mhandler.sendMessage(messageObtainMessage);
                        }
                    }
                    this.mCarLastKey = (byte) 0;
                }
                break;
            case 1:
                i3 = 3;
                if (i3 != 0) {
                    Message messageObtainMessage2 = this.mhandler.obtainMessage(247);
                    messageObtainMessage2.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage2, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 2:
                i3 = 2;
                if (i3 != 0) {
                    Message messageObtainMessage3 = this.mhandler.obtainMessage(247);
                    messageObtainMessage3.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage3, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 3:
                Log.i(TAG, "left+");
                i3 = 3;
                if (i3 != 0) {
                    Message messageObtainMessage4 = this.mhandler.obtainMessage(247);
                    messageObtainMessage4.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage4, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 4:
                Log.i(TAG, "right+");
                i3 = 2;
                if (i3 != 0) {
                    Message messageObtainMessage5 = this.mhandler.obtainMessage(247);
                    messageObtainMessage5.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage5, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 5:
            case 11:
            case 12:
            case 15:
            default:
                if (i3 != 0) {
                    Message messageObtainMessage6 = this.mhandler.obtainMessage(247);
                    messageObtainMessage6.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage6, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 6:
                Log.i(TAG, "Seek+");
                try {
                    CanApp canApp = mApp;
                    if (canApp != null && canApp.getEvtService() != null && (mApp.getEvtService().GetBTStatus() > 3 || mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_BT.getIntValue())) {
                        try {
                            EventUtils.sendKeyEventBroadcast(this.mSrv, 22);
                            Log.i(TAG, "Seek+ EventUtils.MCU_KEY_HANGUP");
                        } catch (RemoteException e) {
                            e = e;
                            e.printStackTrace();
                            if (i3 != 0) {
                                Message messageObtainMessage7 = this.mhandler.obtainMessage(247);
                                messageObtainMessage7.arg1 = i3;
                                this.mhandler.sendMessageDelayed(messageObtainMessage7, 1000L);
                            }
                            this.mCarLastKey = (byte) i2;
                            this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                            return;
                        }
                    } else {
                        i3 = 7;
                        if (i3 != 0) {
                            Message messageObtainMessage8 = this.mhandler.obtainMessage(247);
                            messageObtainMessage8.arg1 = i3;
                            this.mhandler.sendMessageDelayed(messageObtainMessage8, 1000L);
                        }
                        this.mCarLastKey = (byte) i2;
                        this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                    }
                } catch (RemoteException e2) {
                    e = e2;
                    i3 = 7;
                }
                break;
            case 7:
                Log.i(TAG, "Seek-");
                try {
                    CanApp canApp2 = mApp;
                    if (canApp2 != null && canApp2.getEvtService() != null && (mApp.getEvtService().GetBTStatus() > 3 || mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_BT.getIntValue())) {
                        try {
                            EventUtils.sendKeyEventBroadcast(this.mSrv, 23);
                            Log.i(TAG, "Seek- EventUtils.MCU_KEY_TALK");
                        } catch (RemoteException e3) {
                            e = e3;
                            e.printStackTrace();
                            if (i3 != 0) {
                                Message messageObtainMessage9 = this.mhandler.obtainMessage(247);
                                messageObtainMessage9.arg1 = i3;
                                this.mhandler.sendMessageDelayed(messageObtainMessage9, 1000L);
                            }
                            this.mCarLastKey = (byte) i2;
                            this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                            return;
                        }
                    } else {
                        i3 = 8;
                        if (i3 != 0) {
                            Message messageObtainMessage10 = this.mhandler.obtainMessage(247);
                            messageObtainMessage10.arg1 = i3;
                            this.mhandler.sendMessageDelayed(messageObtainMessage10, 1000L);
                        }
                        this.mCarLastKey = (byte) i2;
                        this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                    }
                } catch (RemoteException e4) {
                    e = e4;
                    i3 = 8;
                }
                break;
            case 8:
                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 9);
                break;
            case 9:
                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 51);
                break;
            case 10:
                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 73);
                break;
            case 13:
                i3 = 23;
                if (i3 != 0) {
                    Message messageObtainMessage11 = this.mhandler.obtainMessage(247);
                    messageObtainMessage11.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage11, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 14:
                i3 = 22;
                if (i3 != 0) {
                    Message messageObtainMessage12 = this.mhandler.obtainMessage(247);
                    messageObtainMessage12.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage12, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 16:
                i3 = 36;
                if (i3 != 0) {
                    Message messageObtainMessage13 = this.mhandler.obtainMessage(247);
                    messageObtainMessage13.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage13, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 17:
                i3 = 64;
                if (i3 != 0) {
                    Message messageObtainMessage14 = this.mhandler.obtainMessage(247);
                    messageObtainMessage14.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage14, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 18:
                i3 = 65;
                if (i3 != 0) {
                    Message messageObtainMessage15 = this.mhandler.obtainMessage(247);
                    messageObtainMessage15.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage15, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 19:
                i3 = 66;
                if (i3 != 0) {
                    Message messageObtainMessage16 = this.mhandler.obtainMessage(247);
                    messageObtainMessage16.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage16, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 20:
                i3 = 67;
                if (i3 != 0) {
                    Message messageObtainMessage17 = this.mhandler.obtainMessage(247);
                    messageObtainMessage17.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage17, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 21:
                i3 = 68;
                if (i3 != 0) {
                    Message messageObtainMessage18 = this.mhandler.obtainMessage(247);
                    messageObtainMessage18.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage18, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 22:
                i3 = 69;
                if (i3 != 0) {
                    Message messageObtainMessage19 = this.mhandler.obtainMessage(247);
                    messageObtainMessage19.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage19, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 23:
                i3 = 43;
                if (i3 != 0) {
                    Message messageObtainMessage110 = this.mhandler.obtainMessage(247);
                    messageObtainMessage110.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage110, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 24:
                i3 = 44;
                if (i3 != 0) {
                    Message messageObtainMessage111 = this.mhandler.obtainMessage(247);
                    messageObtainMessage111.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage111, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 25:
                i3 = 45;
                if (i3 != 0) {
                    Message messageObtainMessage112 = this.mhandler.obtainMessage(247);
                    messageObtainMessage112.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage112, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 26:
                i3 = -74;
                if (i3 != 0) {
                    Message messageObtainMessage113 = this.mhandler.obtainMessage(247);
                    messageObtainMessage113.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage113, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 27:
                i3 = -73;
                if (i3 != 0) {
                    Message messageObtainMessage114 = this.mhandler.obtainMessage(247);
                    messageObtainMessage114.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage114, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 28:
                postRunModeActivity(EventUtils.eSrcMode.SRC_GPS.getIntValue());
                break;
            case 29:
                postRunModeActivity(EventUtils.eSrcMode.SRC_BT.getIntValue());
                break;
            case 30:
                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 19);
                this.mCarLastKey = (byte) 19;
                Message messageObtainMessage20 = this.mhandler.obtainMessage(245);
                messageObtainMessage20.arg1 = this.mCarLastKey;
                this.mhandler.removeMessages(245);
                this.mhandler.sendMessageDelayed(messageObtainMessage20, 400L);
                Log.i(TAG, "0x1F- MCU_KEY_VOL_SUB");
                break;
            case 31:
                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 18);
                this.mCarLastKey = (byte) 18;
                Message messageObtainMessage21 = this.mhandler.obtainMessage(245);
                messageObtainMessage21.arg1 = this.mCarLastKey;
                this.mhandler.removeMessages(245);
                this.mhandler.sendMessageDelayed(messageObtainMessage21, 400L);
                Log.i(TAG, "0x1F- MCU_KEY_VOL_ADD");
                break;
            case 32:
                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 17);
                break;
        }
    }

    private void onVerInforEvt(byte[] byData) {
        if (this.isXFYCanVerRec) {
            return;
        }
        this.mProvider.updateRecord(SysProviderOpt.CAN_XFY_AIR_BOX_VER, String.format("New 20%02d.%02d.%02d v1.%02d", Integer.valueOf(byData[3] & 255), Integer.valueOf(byData[4] & 255), Integer.valueOf(byData[5] & 255), Integer.valueOf(byData[6] & 255)));
        this.isXFYCanVerRec = true;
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
            intentFilter.addAction(EventUtils.MCU_MSG_CAN_ALL_INFO);
            intentFilter.addAction(EventUtils.MCU_MSG_CAN_ATADATA);
            this.register = true;
            if (YemaCanParase.this.mSrv != null) {
                YemaCanParase.this.mSrv.registerReceiver(this, intentFilter);
            }
        }

        public void unregisterReceiver() {
            if (this.register) {
                if (YemaCanParase.this.mSrv != null) {
                    YemaCanParase.this.mSrv.unregisterReceiver(this);
                }
                this.register = false;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_MSG_CAN_ALL_INFO)) {
                if ((YemaCanParase.this.mCarType != 45 && YemaCanParase.this.mCarType != 46) || YemaCanParase.this.mAirSupplierID == 11 || YemaCanParase.this.mAirSupplierID == 12 || YemaCanParase.this.mAirSupplierID == 17 || YemaCanParase.this.mAirSupplierID == 22) {
                    return;
                }
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                byte[] bArr = new byte[byteArrayExtra.length - 1];
                ArrayCopyUtil.arraycopy(byteArrayExtra, 0, bArr, 0, byteArrayExtra.length - 1);
                YemaCanParase.this.recCanData(bArr);
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_CAN_ATADATA)) {
                try {
                    if (YemaCanParase.mApp != null && YemaCanParase.mApp.getEvtService() != null && YemaCanParase.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                byte[] bArr2 = new byte[byteArrayExtra2.length - 1];
                ArrayCopyUtil.arraycopy(byteArrayExtra2, 0, bArr2, 0, byteArrayExtra2.length - 1);
                YemaCanParase.this.recAirData(bArr2);
            }
        }
    }

    public void postRunModeActivity(int mode) {
        Intent intent = new Intent(EventUtils.ACTION_CHANGE_MODE_EVENT);
        intent.putExtra(EventUtils.ACTION_MODE_DATA, mode);
        Context context = this.mSrv;
        if (context != null) {
            context.sendBroadcastAsUser(intent, UserHandle.ALL);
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
