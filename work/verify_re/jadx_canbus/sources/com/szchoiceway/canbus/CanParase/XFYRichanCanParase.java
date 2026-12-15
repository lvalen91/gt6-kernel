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
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class XFYRichanCanParase implements OnCanParaseListener {
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_TURN_RIGHT_INFO_CMD = 37;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 53;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final int DT_AIR_INFOR = 115;
    private static final int DT_CAR_INFOR = 114;
    private static final int DT_CAR_LIGHT = 24;
    private static final int DT_RADAR_INFOR = 66;
    private static final int DT_SPEED_INFOR = 19;
    private static final int DT_VER_INOFOR = 97;
    private static final int DT_XFY_AIR_INFOR = 85;
    private static final String TAG = "XFYRichanCanParase";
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
    private int airBoxBinPackageSize = 0;
    private boolean mFirstTimer = true;
    private long mCurTick = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.XFYRichanCanParase.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4146) {
                return;
            }
            if (XFYRichanCanParase.this.mSrv != null) {
                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                intent.putExtra(EventUtils.CAR_DOOR_DATA, XFYRichanCanParase.mbyDoorData);
                XFYRichanCanParase.this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
            }
            XFYRichanCanParase.this.mhandler.removeMessages(4146);
            XFYRichanCanParase.this.mhandler.sendEmptyMessageDelayed(4146, 2000L);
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

    public XFYRichanCanParase(Context srv) {
        this.mSrv = null;
        this.mAirBoxModule = null;
        this.mProvider = null;
        this.mCarType = 0;
        this.mLogoType = 0;
        this.mCustomerType = 0;
        this.mAirSupplierID = 0;
        this.bVwPlugBox = true;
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
            this.bVwPlugBox = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_CAN_UPDATE_KEY, this.bVwPlugBox);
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
        CanApp canApp;
        boolean z;
        if (this.mCarType == 302) {
            recCanData2E(bydata);
            return;
        }
        if (this.isXFYCanBox) {
            recCanData2E(bydata);
            return;
        }
        if (bydata == null || bydata.length <= 2) {
            return;
        }
        boolean z2 = true;
        if (bydata[1] == 85 && bydata.length >= 11) {
            int i = 0;
            while (true) {
                if (i >= 6) {
                    z2 = false;
                } else {
                    if (bydata[i + 3] != this.mAirData[i]) {
                        if (i == 5) {
                            z = false;
                            break;
                        }
                        break;
                    }
                    i++;
                }
                z = z2;
                break;
            }
            if (z2) {
                if (z && !this.mFirstTimer) {
                    this.mSrv.sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
                }
                this.mFirstTimer = false;
                ArrayCopyUtil.arraycopy(bydata, 3, this.mAirData, 0, 8);
                EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_AIR_INFO, this.mAirData);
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
            Log.i(TAG, "recAirDatastrMcuVer: " + EventUtils.bytesToHexString(bydata));
            cytCarType(bydata[4], bydata[5]);
            String str = "cyt-" + ((int) bydata[6]) + "-" + ((int) bydata[7]) + "-" + ((int) bydata[8]) + "-V" + ((int) bydata[9]);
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
        byte b = byData[0];
        int i = byData[0] & 255;
        if (i == 19) {
            onCarSpeedEvt(byData);
            return;
        }
        if (i == 24) {
            onCarLightEvt(byData);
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
        if (i == 97) {
            onVerInforEvt(byData);
            return;
        }
        if (i == 36) {
            OnHandleCanBasicStatusCmd(byData);
            return;
        }
        if (i == 37) {
            OnHandleCanTurnRightCmd(byData);
            return;
        }
        if (i == 114) {
            onCarInforEvt(byData);
            return;
        }
        if (i == 115) {
            onAirInforEvt(byData);
            return;
        }
        byte[] bArr = new byte[byData.length + 3];
        bArr[0] = EventUtils.CMD_CANBUS_ALL_ADD;
        bArr[1] = 46;
        bArr[byData.length + 2] = 34;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 2, byData.length);
        EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_MSG_CAN_ALL_INFO, bArr);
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

    public void sendVWCanData(byte[] bydata) {
        byte[] bArr;
        int length = bydata.length + 4;
        byte[] bArr2 = new byte[length];
        int i = 0;
        bArr2[0] = -86;
        bArr2[1] = 85;
        bArr2[2] = (byte) (bydata.length - 1);
        byte b = bArr2[2];
        for (int i2 = 0; i2 < bydata.length; i2++) {
            bArr2[i2 + 3] = bydata[i2];
            b = (byte) (b + bydata[i2]);
        }
        bArr2[length - 1] = (byte) ((b & 255) - 1);
        if (this.isXFYCanBox) {
            bArr = new byte[length + 1];
            bArr[0] = 48;
            while (i < length) {
                int i3 = i + 1;
                bArr[i3] = bArr2[i];
                i = i3;
            }
        } else {
            bArr = new byte[length + 2];
            bArr[0] = 13;
            bArr[1] = 8;
            while (i < length) {
                bArr[i + 2] = bArr2[i];
                i++;
            }
        }
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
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
            intentFilter.addAction(EventUtils.MCU_MSG_CAN_ALL_INFO);
            this.register = true;
            if (XFYRichanCanParase.this.mSrv != null) {
                XFYRichanCanParase.this.mSrv.registerReceiver(this, intentFilter);
            }
        }

        public void unregisterReceiver() {
            if (this.register) {
                if (XFYRichanCanParase.this.mSrv != null) {
                    XFYRichanCanParase.this.mSrv.unregisterReceiver(this);
                }
                this.register = false;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_MSG_CAN_ATADATA)) {
                try {
                    if (XFYRichanCanParase.mApp != null && XFYRichanCanParase.mApp.getEvtService() != null && XFYRichanCanParase.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                byte[] bArr = new byte[byteArrayExtra.length - 1];
                ArrayCopyUtil.arraycopy(byteArrayExtra, 0, bArr, 0, byteArrayExtra.length - 1);
                XFYRichanCanParase.this.recAirData(bArr);
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_CAN_ALL_INFO)) {
                try {
                    if (XFYRichanCanParase.mApp != null && XFYRichanCanParase.mApp.getEvtService() != null && XFYRichanCanParase.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
                if (XFYRichanCanParase.this.mInAirBoxUpgradeMode) {
                    intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                }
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

    public void OnHandleCanTurnRightCmd(byte[] bydata) {
        if (bydata.length < 4) {
            return;
        }
        if (((bydata[3] & 24) >> 3) == 2) {
            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
            this.mSrv.sendBroadcast(intent);
        } else {
            Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
            intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
            this.mSrv.sendBroadcast(intent2);
        }
    }

    public void OnHandleCanBasicStatusCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
        byte b = (byte) (bydata[2] & 241);
        mbyDoorData = b;
        boolean z = (bydata[2] & 128) > 0;
        boolean z2 = (bydata[2] & 64) > 0;
        boolean z3 = (bydata[2] & 32) > 0;
        boolean z4 = (bydata[2] & 16) > 0;
        boolean z5 = (bydata[2] & 8) > 0;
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
        mbyDoorDataOld = mbyDoorData;
        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
        intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
        this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
        if (this.mCarType == 44 && this.mSrv != null) {
            byte b2 = bydata[3];
            Intent intent2 = new Intent(EventUtils.CAN_BASIC_EVT);
            intent2.putExtra(EventUtils.CAR_BASIC_DATA, (int) b2);
            this.mSrv.sendBroadcastAsUser(intent2, UserHandle.ALL);
            Log.i(TAG, "CAN_BASIC_EVT: " + ((int) b2));
        }
        if (this.mCarType == 302) {
            this.mhandler.sendEmptyMessageDelayed(4146, 2000L);
        }
    }

    public void OnHandleCanWheelTrackCmd(byte[] bydata) {
        int iBIT_ON;
        Log.i(TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
        m_iWheelTrackData = (bydata[2] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        Log.i(TAG, "**** rightBiTrackTmp m_iWheelTrackData*****: " + m_iWheelTrackData);
        int i = m_iWheelTrackData;
        int i2 = i & 32767;
        if ((i & 32768) > 0) {
            Log.i(TAG, "right ===  " + i2);
            iBIT_ON = BIT_ON((SupportMenu.USER_MASK - m_iWheelTrackData) / EventUtils.CARTYPE_OULANDE_NEW_HI, 7);
            Log.i(TAG, "==== &rightBiTrackTmp& ===  " + iBIT_ON);
        } else {
            iBIT_ON = i2 / EventUtils.CARTYPE_OULANDE_NEW_HI;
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
