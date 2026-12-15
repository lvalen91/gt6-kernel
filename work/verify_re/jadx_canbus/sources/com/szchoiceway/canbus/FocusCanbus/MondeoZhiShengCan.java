package com.szchoiceway.canbus.FocusCanbus;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class MondeoZhiShengCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 40;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 30;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 22;
    public static final byte CAN_CUR_TRIP_INFO_CMD = 34;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 29;
    public static final byte CAN_HIS_TRIP_INFO_CMD = 35;
    public static final byte CAN_HYBRID_INDICATE_CMD = 31;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_PAST_FIFTEEN_TRIP_INFO_CMD = 39;
    public static final byte CAN_PWR_AMP_INFO_CMD = 49;
    public static final byte CAN_PWR_AMP_SYS_INFO_CMD = 50;
    public static final byte CAN_SEAT_HOT_CMD = 53;
    public static final byte CAN_TPMS_INFO_CMD = 37;
    public static final byte CAN_TRIP_INFO_CMD = 33;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 82;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 38;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 80;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final String TAG = "MondeoZhiShengCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    public int[] iRadarArray;
    private Handler mHandler;
    private boolean mIsXFYCanBox;
    protected BaseCanNew.SysInforModule mModel;
    private boolean mVWAirkeyState;
    public static com.szchoiceway.canbus.FengTian.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FengTian.stBasicInfo();
    private static byte[] mAirDataold = new byte[9];

    public MondeoZhiShengCan(Context context) {
        super(context);
        this.mModel = new BaseCanNew.SysInforModule();
        this.iRadarArray = new int[5];
        this.mIsXFYCanBox = false;
        this.mVWAirkeyState = true;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.MondeoZhiShengCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    MondeoZhiShengCan.this.refreshAirUI();
                    Log.i(MondeoZhiShengCan.TAG, "WHAT_AIR_DATA");
                    return;
                }
                if (i == 4146) {
                    if (MondeoZhiShengCan.this.mIsXFYCanBox) {
                        return;
                    }
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    MondeoZhiShengCan.this.mContext.sendBroadcast(intent);
                    MondeoZhiShengCan.this.sendQToCan((byte) 36, (byte) 0);
                    MondeoZhiShengCan.this.sendQToCan((byte) 48, (byte) 0);
                    MondeoZhiShengCan.this.sendQToCan((byte) 85, (byte) 0);
                    MondeoZhiShengCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != MondeoZhiShengCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                try {
                    if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                        MondeoZhiShengCan.this.sendQToCan((byte) 41, (byte) 0);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                if (!MondeoZhiShengCan.this.mIsXFYCanBox) {
                    MondeoZhiShengCan.this.mHandler.removeMessages(MondeoZhiShengCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                    MondeoZhiShengCan.this.mHandler.sendEmptyMessageDelayed(MondeoZhiShengCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                }
                if (MondeoZhiShengCan.this.bFirstPowerOn) {
                    MondeoZhiShengCan.this.bFirstPowerOn = false;
                    byte[] bArr = {-30, 1, 0};
                    if (MondeoZhiShengCan.this.mCarYear == 2) {
                        bArr[2] = 1;
                    }
                    MondeoZhiShengCan.this.SendCmdLstToCanbus(bArr);
                    MondeoZhiShengCan.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                    MondeoZhiShengCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                    MondeoZhiShengCan.this.sendQToCan((byte) 48, (byte) 0);
                    MondeoZhiShengCan.this.sendQToCan((byte) 82, (byte) 0);
                    MondeoZhiShengCan.this.sendQToCan((byte) 36, (byte) 0);
                    MondeoZhiShengCan.this.sendQToCan((byte) 85, (byte) 0);
                }
            }
        };
        int[] iArr = this.iRadarArray;
        iArr[0] = 0;
        iArr[1] = 30;
        iArr[2] = 60;
        iArr[3] = 90;
        iArr[4] = 110;
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        if (this.mAirSupplierID == 5) {
            this.mIsXFYCanBox = true;
        } else {
            this.mIsXFYCanBox = false;
        }
        Log.i(TAG, "***MondeoZhiShengCan****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.unregisterReceiver();
        }
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void setAccSleepStatus(int iStatus) {
        Log.i(TAG, "setAccSleepStatus = " + iStatus);
        if (iStatus == 1) {
            this.bFirstPowerOn = true;
            bFirstRecAir = true;
            this.bAccAnimStatus = true;
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
            return;
        }
        this.bAccAnimStatus = false;
        mbyDoorData = (byte) 0;
        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
        intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void processCmd(byte[] byData) {
        try {
            if (this.mProcessHandler != null) {
                this.mProcessHandler.sendMessage(this.mProcessHandler.obtainMessage(0, byData));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return this.mCarType == 70 ? R.layout.activity_air_mondeo_zhisheng_lo : R.layout.activity_air_mondeo_zhisheng;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        Log.i(TAG, "btnClickEvent key = " + key);
        if (key == 12) {
            sendVWAirKey(35);
            return;
        }
        if (key == 18) {
            sendVWAirKey(13);
            return;
        }
        if (key == 34) {
            sendVWAirKey(15);
            return;
        }
        if (key == 15) {
            sendVWAirKey(38);
            return;
        }
        if (key != 16) {
            switch (key) {
                case 0:
                    sendVWAirKey(1);
                    break;
                case 1:
                    sendVWAirKey(20);
                    break;
                case 2:
                    sendVWAirKey(21);
                    break;
                case 3:
                    sendVWAirKey(9);
                    break;
                case 4:
                    sendVWAirKey(10);
                    break;
                case 5:
                    if (this.mCarType == 70) {
                        sendVWAirKey(9);
                    } else {
                        sendVWAirKey(11);
                    }
                    break;
                case 6:
                    if (this.mCarType == 70) {
                        sendVWAirKey(10);
                    } else {
                        sendVWAirKey(12);
                    }
                    break;
                case 7:
                    sendVWAirKey(2);
                    break;
                case 8:
                    sendVWAirKey(16);
                    break;
                case 9:
                    sendVWAirKey(39);
                    break;
                case 10:
                    sendVWAirKey(8);
                    break;
                default:
                    switch (key) {
                        case 20:
                            sendVWAirKey(14);
                            break;
                        case 21:
                            sendVWAirKey(17);
                            break;
                        case 22:
                            sendVWAirKey(3);
                            break;
                        case 23:
                            if (this.mCarType == 44) {
                                sendVWAirKey(17);
                            } else {
                                sendVWAirKey(17);
                            }
                            break;
                        case 24:
                            if (this.mCarType == 44) {
                                sendVWAirKey(17);
                            } else {
                                sendVWAirKey(36);
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        sendVWAirKey(4);
    }

    public void sendVWAirKey(int key) {
        sendMondeoAirKey(key);
    }

    public void sendMondeoAirKey(int key) {
        Log.i(TAG, "sendMondeoAirKey: " + key + " | " + this.mIsXFYCanBox);
        byte[] bArr = new byte[6];
        bArr[0] = 51;
        bArr[1] = 4;
        bArr[2] = (byte) (key & 255);
        boolean z = this.mVWAirkeyState;
        bArr[3] = (byte) (z ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 0;
        this.mVWAirkeyState = !z;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendModeInfoToCan() {
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            int validMode = mApp.getEvtService().getValidMode();
            Log.i(TAG, "****iValidMode**** == " + validMode);
            SendModeInfo(validMode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendModeInfo(int iMode) {
        SendMediaInfo(iMode);
        SendRadioInfo(iMode);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte[] bArr = {-64, 8, 1, 1, 0, 0, 0, 0, 0, 0};
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            if (radioBand <= 2) {
                bArr[4] = (byte) (radioBand + 1);
                bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[6] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[7] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            } else {
                if (radioBand == 3) {
                    bArr[4] = 17;
                } else {
                    bArr[4] = 18;
                }
                bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[6] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[7] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            }
            SendCmdLstToCanbus(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendMediaInfo(int iMode) {
        if (iMode == 40) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 7, 48, 0, 0, 0, 0, 0, 0});
        } else if (iMode == 10 || iMode == 11) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 8, 19, 0, 0, 0, 0, 0, 0});
        } else if (iMode == 6) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 5, 64, 0, 0, 0, 0, 0, 0});
        } else if (iMode == 7) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 11, 48, 0, 0, 0, 0, 0, 0});
        }
        if (iMode == 9) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 3, 34, 0, 0, 0, 0, 0, 0});
        } else {
            SendCmdLstToCanbus(new byte[]{-64, 8, 7, 48, 0, 0, 0, 0, 0, 0});
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x011f A[Catch: RemoteException -> 0x0163, TryCatch #0 {RemoteException -> 0x0163, blocks: (B:3:0x0002, B:5:0x0006, B:7:0x000e, B:10:0x0020, B:13:0x00af, B:15:0x00b5, B:16:0x00b9, B:21:0x00dd, B:23:0x0111, B:25:0x0117, B:29:0x0140, B:26:0x011f, B:28:0x0125, B:17:0x00bb, B:19:0x00c1), top: B:34:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0125 A[Catch: RemoteException -> 0x0163, TryCatch #0 {RemoteException -> 0x0163, blocks: (B:3:0x0002, B:5:0x0006, B:7:0x000e, B:10:0x0020, B:13:0x00af, B:15:0x00b5, B:16:0x00b9, B:21:0x00dd, B:23:0x0111, B:25:0x0117, B:29:0x0140, B:26:0x011f, B:28:0x0125, B:17:0x00bb, B:19:0x00c1), top: B:34:0x0002 }] */
    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendMediaInfoToCan() {
        int i;
        int length;
        String validModeArtistAllInfor;
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            int validMode = mApp.getEvtService().getValidMode();
            if (validMode == 11 || validMode == 10) {
                int validCurTrack = mApp.getEvtService().getValidCurTrack() + 1;
                int validTotTrack = mApp.getEvtService().getValidTotTrack();
                int secFromPosition = getSecFromPosition(mApp.getEvtService().getValidCurTime());
                int minFromPosition = getMinFromPosition(mApp.getEvtService().getValidCurTime());
                byte[] bArr = {-64, 8, 8, 19, 0, 0, 0, 0, 0, 0};
                bArr[4] = (byte) (validCurTrack & 255);
                bArr[5] = (byte) ((validCurTrack >> 8) & 255);
                bArr[6] = (byte) (validTotTrack & 255);
                bArr[7] = (byte) ((validTotTrack >> 8) & 255);
                bArr[8] = (byte) minFromPosition;
                bArr[9] = (byte) secFromPosition;
                SendCmdLstToCanbus(bArr);
                String validModeTitleAllInfor = mApp.getEvtService().getValidModeTitleAllInfor();
                int length2 = validModeTitleAllInfor.length();
                String str = EnvironmentCompat.MEDIA_UNKNOWN;
                int length3 = 14;
                if (length2 > 0 && validModeTitleAllInfor.length() <= 14) {
                    length = validModeTitleAllInfor.length();
                } else {
                    if (validModeTitleAllInfor.length() > 14) {
                        validModeTitleAllInfor = validModeTitleAllInfor.substring(0, 12) + "..";
                        length = validModeTitleAllInfor.length();
                    } else {
                        validModeTitleAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                        i = 14;
                    }
                    byte[] bArr2 = new byte[i + 3];
                    bArr2[0] = 113;
                    bArr2[1] = (byte) ((validModeTitleAllInfor.length() * 2) + 1);
                    bArr2[2] = 17;
                    ArrayCopyUtil.arraycopy(stringToUnicode0(validModeTitleAllInfor), 0, bArr2, 3, validModeTitleAllInfor.length() * 2);
                    SendCmdLstToCanbus(bArr2);
                    validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                    if (validModeArtistAllInfor.length() <= 0 && validModeArtistAllInfor.length() <= 14) {
                        length3 = validModeArtistAllInfor.length() * 2;
                        str = validModeArtistAllInfor;
                    } else if (validModeArtistAllInfor.length() > 14) {
                        str = validModeArtistAllInfor.substring(0, 12) + "..";
                        length3 = str.length() * 2;
                    }
                    byte[] bArr3 = new byte[length3 + 3];
                    bArr3[0] = 114;
                    bArr3[1] = (byte) ((str.length() * 2) + 1);
                    bArr3[2] = 17;
                    ArrayCopyUtil.arraycopy(stringToUnicode0(str), 0, bArr3, 3, str.length() * 2);
                    SendCmdLstToCanbus(bArr3);
                }
                i = length * 2;
                byte[] bArr4 = new byte[i + 3];
                bArr4[0] = 113;
                bArr4[1] = (byte) ((validModeTitleAllInfor.length() * 2) + 1);
                bArr4[2] = 17;
                ArrayCopyUtil.arraycopy(stringToUnicode0(validModeTitleAllInfor), 0, bArr4, 3, validModeTitleAllInfor.length() * 2);
                SendCmdLstToCanbus(bArr4);
                validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                if (validModeArtistAllInfor.length() <= 0) {
                    if (validModeArtistAllInfor.length() > 14) {
                        str = validModeArtistAllInfor.substring(0, 12) + "..";
                        length3 = str.length() * 2;
                    }
                } else if (validModeArtistAllInfor.length() > 14) {
                    str = validModeArtistAllInfor.substring(0, 12) + "..";
                    length3 = str.length() * 2;
                }
                byte[] bArr5 = new byte[length3 + 3];
                bArr5[0] = 114;
                bArr5[1] = (byte) ((str.length() * 2) + 1);
                bArr5[2] = 17;
                ArrayCopyUtil.arraycopy(stringToUnicode0(str), 0, bArr5, 3, str.length() * 2);
                SendCmdLstToCanbus(bArr5);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendVolInfoToCan() {
        byte mainVolval;
        byte[] bArr = {-60, 1, 0};
        boolean zIsMuteOn = false;
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                mainVolval = 0;
            } else {
                mainVolval = mApp.getEvtService().getMainVolval();
                try {
                    zIsMuteOn = mApp.getEvtService().IsMuteOn();
                } catch (RemoteException e) {
                    e = e;
                    e.printStackTrace();
                }
            }
        } catch (RemoteException e2) {
            e = e2;
            mainVolval = 0;
        }
        if (zIsMuteOn) {
            bArr[2] = (byte) BIT_ON(mainVolval, 7);
        } else {
            bArr[2] = mainVolval;
        }
        SendCmdLstToCanbus(bArr);
    }

    public static byte[] stringToUnicode0(String s) {
        byte[] bArr = new byte[s.length() * 2];
        for (int i = 0; i < s.length(); i++) {
            char cCharAt = s.charAt(i);
            int i2 = i * 2;
            bArr[i2] = (byte) ((cCharAt >> '\b') & 255);
            bArr[i2 + 1] = (byte) (cCharAt & 255);
        }
        return bArr;
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.MondeoZhiShengCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    MondeoZhiShengCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.MondeoZhiShengCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                MondeoZhiShengCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(MondeoZhiShengCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 22) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 53) {
                                OnHandleCanSeatHotCmd(bydata);
                                return;
                            }
                            if (b == 80) {
                                OnHandleCanCarEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b != 82) {
                                switch (b) {
                                    case 29:
                                        OnHandleCanFrontRadarInfoCmd(bydata);
                                        break;
                                    case 30:
                                        OnHandleCanBackRadarInfoCmd(bydata);
                                        break;
                                    case 31:
                                        OnHandleCanHybridIndicateCmd(bydata);
                                        break;
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        OnHandleCanTripInfoCmd(bydata);
                                        break;
                                    case 34:
                                        OnHandleCanCurrentTripInfoCmd(bydata);
                                        break;
                                    case 35:
                                        OnHandleCanHistoryTripInfoCmd(bydata);
                                        break;
                                    case 36:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                    case 37:
                                        OnHandleCanTpmsInfoCmd(bydata);
                                        break;
                                    case 38:
                                        OnHandleCanVehicleControlSetCmd(bydata);
                                        break;
                                    case 39:
                                        OnHandleCanPastFifteenHistoryTripInfoCmd(bydata);
                                        break;
                                    case 40:
                                        OnHandleCanAirCmd(bydata);
                                        break;
                                    case 41:
                                        OnHandleCanWheelTrackCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 48:
                                                OnHandleCanVersionCmd(bydata);
                                                break;
                                            case 49:
                                                OnHandleCanPwrAMPInfoCmd(bydata);
                                                break;
                                            case 50:
                                                OnHandleCanPwrAMPSysInfoCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanTurnLightCmd(bydata);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            int i;
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(MondeoZhiShengCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCanNew.receive_can_key_time = 0;
                                if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCanNew.iCanCar_button <= 255) {
                                        if (BaseCanNew.iCanCar_button == 1) {
                                            BaseCanNew.g_byKeyVal = 18;
                                        } else if (BaseCanNew.iCanCar_button == 2) {
                                            BaseCanNew.g_byKeyVal = 19;
                                        } else if (BaseCanNew.iCanCar_button == 3) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else {
                                            if (BaseCanNew.iCanCar_button == 5) {
                                                BaseCanNew.g_byKeyVal = 23;
                                            } else {
                                                if (BaseCanNew.iCanCar_button == 6) {
                                                    BaseCanNew.g_byKeyVal = 22;
                                                } else if (BaseCanNew.iCanCar_button == 7) {
                                                    BaseCanNew.g_byKeyVal = 16;
                                                } else if (BaseCanNew.iCanCar_button == 8) {
                                                    BaseCanNew.g_byKeyVal = 17;
                                                } else if (BaseCanNew.iCanCar_button == 9) {
                                                    BaseCanNew.g_byKeyVal = 23;
                                                } else if (BaseCanNew.iCanCar_button == 10) {
                                                    BaseCanNew.g_byKeyVal = 22;
                                                } else if (BaseCanNew.iCanCar_button == 19) {
                                                    BaseCanNew.g_byKeyVal = 3;
                                                } else if (BaseCanNew.iCanCar_button == 20) {
                                                    BaseCanNew.g_byKeyVal = 2;
                                                } else if (BaseCanNew.iCanCar_button == 21) {
                                                    BaseCanNew.g_byKeyVal = 9;
                                                } else if (BaseCanNew.iCanCar_button == 22) {
                                                    BaseCanNew.g_byKeyVal = 6;
                                                } else if (BaseCanNew.iCanCar_button == 23) {
                                                    BaseCanNew.g_byKeyVal = 17;
                                                } else if (BaseCanNew.iCanCar_button == 129) {
                                                    BaseCanNew.g_byKeyVal = 18;
                                                } else if (BaseCanNew.iCanCar_button == 130) {
                                                    BaseCanNew.g_byKeyVal = 19;
                                                } else if (BaseCanNew.iCanCar_button == 131) {
                                                    BaseCanNew.g_byKeyVal = 3;
                                                } else if (BaseCanNew.iCanCar_button == 132) {
                                                    BaseCanNew.g_byKeyVal = 2;
                                                } else if (BaseCanNew.iCanCar_button == 133) {
                                                    BaseCanNew.g_byKeyVal = 3;
                                                } else if (BaseCanNew.iCanCar_button == 134) {
                                                    BaseCanNew.g_byKeyVal = 2;
                                                } else if (BaseCanNew.iCanCar_button == 135) {
                                                    BaseCanNew.g_byKeyVal = 1;
                                                } else if (BaseCanNew.iCanCar_button == 136) {
                                                    BaseCanNew.g_byKeyVal = 16;
                                                }
                                                i = 0;
                                            }
                                            BaseCanNew.iCanCar_button = i;
                                        }
                                        i = 0;
                                        BaseCanNew.iCanCar_button = i;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCanNew.receive_can_key_time++;
                                if (BaseCanNew.iCanCar_button == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 18;
                                } else if (BaseCanNew.iCanCar_button == 2) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 19;
                                } else if (BaseCanNew.iCanCar_button == 7) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 17;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 3) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 7;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 4) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 8;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 129) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 18;
                                } else if (BaseCanNew.iCanCar_button == 130) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 19;
                                } else if (BaseCanNew.iCanCar_button == 131) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 8;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 132) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 7;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 133) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 8;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 134) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 7;
                                    }
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(MondeoZhiShengCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                MondeoZhiShengCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (MondeoZhiShengCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (MondeoZhiShengCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (MondeoZhiShengCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (MondeoZhiShengCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (MondeoZhiShengCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                MondeoZhiShengCan.this.mContext.sendBroadcast(intent);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 2047;
                            if ((BaseCanNew.m_iWheelTrackData & 2048) > 0) {
                                iBIT_ON = (4095 - BaseCanNew.m_iWheelTrackData) / 10;
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON(i / 10, 7);
                            }
                            if (BaseCanNew.mApp != null) {
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) MondeoZhiShengCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) MondeoZhiShengCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) MondeoZhiShengCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) MondeoZhiShengCan.this.iRadarArray[bydata[6]];
                            }
                            if ((bydata[7] & 128) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bRadarShowOn = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bRadarShowOn = 0;
                            }
                            if ((bydata[7] & 64) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bRadarDistanceFar = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bRadarDistanceFar = 0;
                            }
                            MondeoZhiShengCan.m_stBasicInfo.byRadarVolVal = bydata[7] & 7;
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(MondeoZhiShengCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) MondeoZhiShengCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) MondeoZhiShengCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) MondeoZhiShengCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) MondeoZhiShengCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(MondeoZhiShengCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(MondeoZhiShengCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            Log.i(MondeoZhiShengCan.TAG, "******mAirSupplierID*****: " + MondeoZhiShengCan.this.mAirSupplierID);
                            if (MondeoZhiShengCan.this.mAirSupplierID != 1) {
                                return;
                            }
                            boolean z = false;
                            if ((bydata[3] & 128) > 0) {
                                MondeoZhiShengCan.this.mCarAirState.bAirOn = true;
                            } else {
                                MondeoZhiShengCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                MondeoZhiShengCan.this.mCarAirState.bAcOn = true;
                            } else {
                                MondeoZhiShengCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                MondeoZhiShengCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                MondeoZhiShengCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                MondeoZhiShengCan.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                MondeoZhiShengCan.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                MondeoZhiShengCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                MondeoZhiShengCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                MondeoZhiShengCan.this.mCarAirState.bDualOn = true;
                            } else {
                                MondeoZhiShengCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                MondeoZhiShengCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                MondeoZhiShengCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                MondeoZhiShengCan.this.mCarAirState.bRearOn = true;
                            } else {
                                MondeoZhiShengCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                MondeoZhiShengCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                MondeoZhiShengCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                MondeoZhiShengCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                MondeoZhiShengCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                MondeoZhiShengCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                MondeoZhiShengCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                MondeoZhiShengCan.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                MondeoZhiShengCan.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            MondeoZhiShengCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            MondeoZhiShengCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            setSwitchTemp(bydata[5] & 255, bydata[6] & 255);
                            if ((bydata[7] & 8) > 0) {
                                MondeoZhiShengCan.this.mCarAirState.bAcMax = true;
                            } else {
                                MondeoZhiShengCan.this.mCarAirState.bAcMax = false;
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, MondeoZhiShengCan.this.mCarAirState.mAirData, 0, 9);
                            boolean z2 = false;
                            for (int i = 0; i < 8; i++) {
                                if (bydata[i] != MondeoZhiShengCan.mAirDataold[i]) {
                                    z2 = true;
                                }
                                MondeoZhiShengCan.mAirDataold[i] = bydata[i];
                            }
                            if (BaseCanNew.bFirstRecAir) {
                                BaseCanNew.bFirstRecAir = false;
                                EventUtils.sendBroadcast(MondeoZhiShengCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bydata);
                            } else {
                                z = z2;
                            }
                            if (z) {
                                MondeoZhiShengCan.this.mHandler.sendEmptyMessage(4096);
                            }
                            if (z) {
                                EventUtils.sendBroadcast(MondeoZhiShengCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bydata);
                            }
                        }

                        public void setSwitchTemp(int iLeft, int iRight) {
                            String str;
                            String string;
                            String string2;
                            if (MondeoZhiShengCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iLeft == 0) {
                                    string = MondeoZhiShengCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iLeft == 31) {
                                    string = MondeoZhiShengCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string = (iLeft < 1 || iLeft > 254) ? "" : ((((double) (iLeft - 1)) * 0.5d) + 18.0d) + "°C";
                                }
                                str = "°F";
                            } else if (iLeft == 0) {
                                str = "°F";
                                string = MondeoZhiShengCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft != 255) {
                                str = "°F";
                                string = iLeft + str;
                            } else {
                                str = "°F";
                                string = MondeoZhiShengCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!MondeoZhiShengCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            MondeoZhiShengCan.this.mCarAirState.m_byLeftTemp = string;
                            if (MondeoZhiShengCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRight == 0) {
                                    string2 = MondeoZhiShengCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRight == 31) {
                                    string2 = MondeoZhiShengCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string2 = (iRight < 1 || iRight > 254) ? "" : ((((double) (iRight - 1)) * 0.5d) + 18.0d) + "°C";
                                }
                            } else if (iRight == 0) {
                                string2 = MondeoZhiShengCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = iRight != 255 ? iRight + str : MondeoZhiShengCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!MondeoZhiShengCan.this.mCarAirState.bAirOn) {
                                string2 = "";
                            }
                            MondeoZhiShengCan.this.mCarAirState.m_byRighTemp = string2;
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            Log.i(MondeoZhiShengCan.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(MondeoZhiShengCan.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if ((bydata[3] & 128) > 0) {
                                Log.i(MondeoZhiShengCan.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(MondeoZhiShengCan.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            MondeoZhiShengCan.this.mContext.sendBroadcast(intent);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            Log.i(MondeoZhiShengCan.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            MondeoZhiShengCan mondeoZhiShengCan = MondeoZhiShengCan.this;
                            com.szchoiceway.canbus.FengTian.stBasicInfo stbasicinfo = MondeoZhiShengCan.m_stBasicInfo;
                            int i = (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)) / 16;
                            stbasicinfo.iSpeedVal = i;
                            mondeoZhiShengCan.iCarSpeed = i;
                            byte[] bArr = {(byte) MondeoZhiShengCan.this.iCarSpeed, MondeoZhiShengCan.this.byEngineSpeedH, MondeoZhiShengCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            MondeoZhiShengCan.this.mContext.sendBroadcast(intent);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            Log.i(MondeoZhiShengCan.TAG, "OnHandleCanCarEngineSpeedCmd: " + EventUtils.bytesToHexString(bydata));
                            MondeoZhiShengCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            MondeoZhiShengCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) MondeoZhiShengCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            MondeoZhiShengCan.this.mContext.sendBroadcast(intent);
                        }

                        public void OnHandleCanTripInfoCmd(byte[] bydata) {
                            if (bydata[2] < 7) {
                                return;
                            }
                            MondeoZhiShengCan.m_stBasicInfo.m_iAverageSpeed = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iElapsedTime = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iCrusingRange = ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_byUnitType = bydata[9];
                            MondeoZhiShengCan.this.mContext.sendBroadcast(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanCurrentTripInfoCmd(byte[] bydata) {
                            MondeoZhiShengCan.m_stBasicInfo.m_byInstantFuelUnit = bydata[3];
                            MondeoZhiShengCan.m_stBasicInfo.m_iMinFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iInstantfuel = (bydata[5] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            MondeoZhiShengCan.this.mContext.sendBroadcast(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanHistoryTripInfoCmd(byte[] bydata) {
                            MondeoZhiShengCan.m_stBasicInfo.m_byHistoryFuelUnit = bydata[3];
                            MondeoZhiShengCan.m_stBasicInfo.m_iHistoryFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iHistoryFuelarray[1] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iHistoryFuelarray[2] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iHistoryFuelarray[3] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iHistoryFuelarray[4] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iHistoryFuelarray[5] = (bydata[15] & 255) | ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            MondeoZhiShengCan.this.mContext.sendBroadcast(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPastFifteenHistoryTripInfoCmd(byte[] bydata) {
                            MondeoZhiShengCan.m_stBasicInfo.m_byMinFuelUnit = bydata[3];
                            MondeoZhiShengCan.m_stBasicInfo.m_iMinFuelarray[1] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iMinFuelarray[2] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iMinFuelarray[3] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iMinFuelarray[4] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iMinFuelarray[5] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iMinFuelarray[6] = ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[15] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iMinFuelarray[7] = ((bydata[16] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[17] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iMinFuelarray[8] = ((bydata[18] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[19] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iMinFuelarray[9] = ((bydata[20] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[21] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iMinFuelarray[10] = ((bydata[22] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[23] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iMinFuelarray[11] = ((bydata[24] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[25] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iMinFuelarray[12] = ((bydata[26] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[27] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iMinFuelarray[13] = ((bydata[28] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[29] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iMinFuelarray[14] = ((bydata[30] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[31] & 255);
                            MondeoZhiShengCan.m_stBasicInfo.m_iMinFuelarray[15] = (bydata[33] & 255) | ((bydata[32] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            MondeoZhiShengCan.this.mContext.sendBroadcast(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.m_bHaveTPMS = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.m_bHaveTPMS = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.m_bTPMSShowStyle = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.m_bTPMSShowStyle = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.m_bSpareHaveTPMS = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.m_bSpareHaveTPMS = 0;
                            }
                            MondeoZhiShengCan.m_stBasicInfo.m_byTPMSUnit = 3 & bydata[3];
                            MondeoZhiShengCan.m_stBasicInfo.m_byFLTmpsData = bydata[4] & 255;
                            MondeoZhiShengCan.m_stBasicInfo.m_byFRTmpsData = bydata[5] & 255;
                            MondeoZhiShengCan.m_stBasicInfo.m_byRLTmpsData = bydata[6] & 255;
                            MondeoZhiShengCan.m_stBasicInfo.m_byRRTmpsData = bydata[7] & 255;
                            MondeoZhiShengCan.m_stBasicInfo.m_bySpareTmpsData = bydata[8] & 255;
                            MondeoZhiShengCan.this.mContext.sendBroadcast(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanVehicleControlSetCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bDatimeRunninglights = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bDatimeRunninglights = 0;
                            }
                            MondeoZhiShengCan.m_stBasicInfo.byHeadLampsOnSensitivity = (bydata[3] & 112) >> 4;
                            MondeoZhiShengCan.m_stBasicInfo.bySetCarlightofftime = (bydata[3] & 12) >> 2;
                            MondeoZhiShengCan.m_stBasicInfo.byHeadlampsAutotimer = bydata[3] & 3;
                            if ((bydata[4] & 128) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bAutoLockbySpeed = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bAutoLockbySpeed = 0;
                            }
                            if ((bydata[4] & 64) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bAutoLockbyshiftFromP = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bAutoLockbyshiftFromP = 0;
                            }
                            if ((bydata[4] & 32) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bAutoLockbyshiftToP = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bAutoLockbyshiftToP = 0;
                            }
                            if ((bydata[4] & 16) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bRemotepressUnlock = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bRemotepressUnlock = 0;
                            }
                            MondeoZhiShengCan.m_stBasicInfo.byLockUnlockFeekBackTone = bydata[4] & 7;
                            if ((bydata[5] & 128) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bKeyPressUnlock = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bKeyPressUnlock = 0;
                            }
                            if ((bydata[5] & 64) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bDriverDoorUnLock = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bDriverDoorUnLock = 0;
                            }
                            if ((bydata[5] & 32) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bZhiNengDoorLock = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bZhiNengDoorLock = 0;
                            }
                            if ((bydata[5] & 16) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bZhiNengLockOnKeyRun = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bZhiNengLockOnKeyRun = 0;
                            }
                            if ((bydata[5] & 8) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bLockUnlockFeekBackByLights = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bLockUnlockFeekBackByLights = 0;
                            }
                            if ((bydata[6] & 128) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bAcAutoShift = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bAcAutoShift = 0;
                            }
                            if ((bydata[6] & 64) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bIntOutAUTOshift = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bIntOutAUTOshift = 0;
                            }
                            MondeoZhiShengCan.m_stBasicInfo.byAutoRelockTimer = bydata[6] & 3;
                            MondeoZhiShengCan.this.mContext.sendBroadcast(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanHybridIndicateCmd(byte[] bydata) {
                            Log.i(MondeoZhiShengCan.TAG, "OnHandleCanHybridIndicateCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bHyBridOn = true;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bHyBridOn = false;
                            }
                            MondeoZhiShengCan.m_stBasicInfo.byFunbattery = (byte) (bydata[3] & 7);
                            if ((bydata[4] & 1) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bDevicebattery = true;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bDevicebattery = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bDevicewheel = true;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bDevicewheel = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bEnginemotor = true;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bEnginemotor = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bEnginewheels = true;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bEnginewheels = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.bBatterymotor = true;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.bBatterymotor = false;
                            }
                            Log.i(MondeoZhiShengCan.TAG, "bEnginewheels: " + MondeoZhiShengCan.m_stBasicInfo.bEnginewheels);
                            Log.i(MondeoZhiShengCan.TAG, "bEnginemotor: " + MondeoZhiShengCan.m_stBasicInfo.bEnginemotor);
                            Log.i(MondeoZhiShengCan.TAG, "bDevicewheel: " + MondeoZhiShengCan.m_stBasicInfo.bDevicewheel);
                            Log.i(MondeoZhiShengCan.TAG, "bDevicebattery: " + MondeoZhiShengCan.m_stBasicInfo.bDevicebattery);
                            Log.i(MondeoZhiShengCan.TAG, "byFunbattery: " + ((int) MondeoZhiShengCan.m_stBasicInfo.byFunbattery));
                            MondeoZhiShengCan.this.mContext.sendBroadcast(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                            Log.i(MondeoZhiShengCan.TAG, "OnHandleCanPwrAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            MondeoZhiShengCan.m_stBasicInfo.iFADVol = (bydata[3] & 240) >> 4;
                            MondeoZhiShengCan.m_stBasicInfo.iBALVol = bydata[3] & 15;
                            MondeoZhiShengCan.m_stBasicInfo.iBassVol = (bydata[4] & 240) >> 4;
                            MondeoZhiShengCan.m_stBasicInfo.iTrebleVol = bydata[4] & 15;
                            MondeoZhiShengCan.m_stBasicInfo.iMiddleVol = (bydata[5] & 240) >> 4;
                            MondeoZhiShengCan.m_stBasicInfo.byASLVal = bydata[5] & 15;
                            Log.i(MondeoZhiShengCan.TAG, "byASLVal: " + MondeoZhiShengCan.m_stBasicInfo.byASLVal);
                            Log.i(MondeoZhiShengCan.TAG, "bydata[5]: " + ((int) bydata[5]));
                            MondeoZhiShengCan.m_stBasicInfo.iMainVol = bydata[6];
                            MondeoZhiShengCan.m_stBasicInfo.byLoopbacksoundVal = bydata[7];
                            MondeoZhiShengCan.this.mContext.sendBroadcast(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPwrAMPSysInfoCmd(byte[] bydata) {
                            Log.i(MondeoZhiShengCan.TAG, "OnHandleCanPwrAMPSysInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.byOriginalAMPNode = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.byOriginalAMPNode = 0;
                            }
                            if ((bydata[3] & 2) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.byBackseatNode = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.byBackseatNode = 0;
                            }
                            if ((bydata[3] & 64) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.byAMPPwrOnoff = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.byAMPPwrOnoff = 0;
                            }
                            if ((bydata[3] & 128) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.byMuteOn = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.byMuteOn = 0;
                            }
                            if ((bydata[3] & 8) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.byCarFullSwitch = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.byCarFullSwitch = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                MondeoZhiShengCan.m_stBasicInfo.byCarFullCamaraNode = 1;
                            } else {
                                MondeoZhiShengCan.m_stBasicInfo.byCarFullCamaraNode = 0;
                            }
                            MondeoZhiShengCan.this.mContext.sendBroadcast(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCanNew.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanSeatHotCmd(byte[] bydata) {
                            MondeoZhiShengCan.this.mCarAirState.byLeftAQSLevel = bydata[3];
                            MondeoZhiShengCan.this.mCarAirState.byRightAQSLevel = bydata[4];
                            MondeoZhiShengCan.this.mHandler.sendEmptyMessage(4096);
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendSysRTCTimerToCan() {
        byte[] bArr = {EventUtils.MCU_KEY_RAIDO_BND, 4, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[4] = (byte) calendar.get(11);
        bArr[5] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public static com.szchoiceway.canbus.FengTian.stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void paraseAirDataFromBroadcast(byte[] bydata) {
        String string;
        String string2;
        if (bydata == null) {
            return;
        }
        Log.i(TAG, "paraseAirDataFromBroadcast: " + EventUtils.bytesToHexString(bydata));
        int i = bydata[0] & 255;
        if (i == 0 || i == 255) {
            string = "";
        } else if (i == 16) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (i == 80) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i2 = i * 5;
            string = Integer.toString(i2 / 10) + "." + Integer.toString(i2 % 10) + "°C";
        }
        this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        int i3 = bydata[1] & 255;
        if (this.mCarType == 70) {
            i3 = bydata[0] & 255;
        }
        if (i3 == 0 || i3 == 255) {
            string2 = "";
        } else if (i3 == 16) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i3 == 80) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i4 = i3 * 5;
            string2 = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
        }
        this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
        int i5 = bydata[2] & 15;
        this.mCarAirState.byFunStrength = i5;
        if (i5 > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
        }
        if (i5 == 0) {
            this.mCarAirState.m_byLeftTemp = "";
            this.mCarAirState.m_byRighTemp = "";
        }
        switch (255 & ((bydata[2] & 240) >> 4)) {
            case 0:
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = false;
                break;
            case 1:
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = false;
                break;
            case 2:
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = true;
                break;
            case 3:
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = true;
                break;
            case 4:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = true;
                break;
            case 5:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = false;
                break;
            case 6:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = false;
                break;
            case 7:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = true;
                break;
        }
        this.mCarAirState.bLeftSeatHotLevel = bydata[3] & 3;
        this.mCarAirState.bRightSeatHotLevel = (bydata[3] >> 4) & 3;
        this.mCarAirState.byLeftColdLevel = (bydata[3] & 12) >> 2;
        this.mCarAirState.byRightColdLevel = (bydata[3] >> 6) & 3;
        if ((bydata[4] & 1) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
        } else {
            this.mCarAirState.bSmallAutoOn = false;
        }
        if ((bydata[4] & 2) > 0) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = false;
        }
        if ((bydata[4] & 4) > 0) {
            this.mCarAirState.bDualOn = true;
        } else {
            this.mCarAirState.bDualOn = false;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bAcMax = true;
        } else {
            this.mCarAirState.bAcMax = false;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bHuaFenOn = true;
        } else {
            this.mCarAirState.bHuaFenOn = false;
        }
        if (this.mIsXFYCanBox) {
            if ((bydata[4] & 128) > 0) {
                this.mCarAirState.bMaxFrontOn = true;
            } else {
                this.mCarAirState.bMaxFrontOn = false;
            }
        } else if ((bydata[4] & 32) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = false;
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = false;
        }
        if (this.mIsXFYCanBox) {
            if ((bydata[4] & 8) > 0) {
                this.mCarAirState.bOutCircleOn = true;
                return;
            } else {
                this.mCarAirState.bOutCircleOn = false;
                return;
            }
        }
        int i6 = bydata[5] & 3;
        if (i6 == 1) {
            this.mCarAirState.bOutCircleOn = true;
            return;
        }
        if (i6 == 2) {
            this.mCarAirState.bOutCircleOn = false;
        } else if (i6 == 3) {
            this.mCarAirState.bOutCircleOn = false;
        } else {
            this.mCarAirState.bOutCircleOn = false;
        }
    }
}
