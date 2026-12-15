package com.szchoiceway.canbus.Jeep;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.GPSMonitor;
import java.util.Arrays;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class DodgeJcuvKwCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_AIR_REAR_INFO_CMD_XBS = 81;
    public static final byte CAN_AMP_STATE_CMD = 23;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_REAR_MEDIA_INFO_CMD = 88;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    public static final byte CAN_XP_CAR_SPEED_INFO_CMD = 40;
    private static final int MSG_REFRESH_COMPASS = 4167;
    private static final int MSG_REFRESH_GPS_DATA = 4168;
    private static final String TAG = "DodgeJcuvKwCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AIR_REAR_DATA = 4165;
    private static final int WHAT_AMP_STATE = 4153;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CONNETED_CAN_EVT = 4152;
    private static final int WHAT_Chk_LEFT_KEY_DOWN_EVT = 4148;
    private static final int WHAT_Chk_RIGHT_KEY_DOWN_EVT = 4149;
    private static final int WHAT_REQUEST_VERSION_EVT = 4162;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4160;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_CAR_TYPE_EVT = 4161;
    private static final int WHAT_SEND_MEDIA_INRO_EVT = 4150;
    public int[] iRadarArray;
    byte[] mAirRearData;
    byte[] mAirRearDataOld;
    private GPSMonitor mGPSMonitor;
    private Handler mHandler;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static byte[] mAirData = new byte[11];
    private static byte[] mAirDataold = new byte[11];
    public static int iClickNum = 0;

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_jcuv_with_seathot_rear_kw;
    }

    public DodgeJcuvKwCan(Context context) {
        super(context);
        this.mAirRearData = new byte[4];
        this.mAirRearDataOld = new byte[4];
        this.iRadarArray = new int[7];
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.DodgeJcuvKwCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    DodgeJcuvKwCan.this.refreshAirUI();
                    return;
                }
                if (i == 4153) {
                    DodgeJcuvKwCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 1, 1});
                    DodgeJcuvKwCan.this.mHandler.sendEmptyMessageDelayed(4153, 1000L);
                    return;
                }
                if (i == DodgeJcuvKwCan.WHAT_AIR_REAR_DATA) {
                    DodgeJcuvKwCan.this.refreshCarRearAirInfor((byte[]) msg.obj);
                    DodgeJcuvKwCan.this.refreshAirUI();
                    return;
                }
                if (i == DodgeJcuvKwCan.MSG_REFRESH_COMPASS) {
                    double dDoubleValue = ((Double) msg.obj).doubleValue();
                    byte[] bArr = {-55, 2, -80, 0};
                    if (dDoubleValue <= 15.0d || dDoubleValue >= 345.0d) {
                        bArr[2] = 0;
                    } else if (dDoubleValue > 15.0d && dDoubleValue < 75.0d) {
                        bArr[2] = 8;
                    } else if (dDoubleValue >= 75.0d && dDoubleValue <= 105.0d) {
                        bArr[2] = 16;
                    } else if (dDoubleValue > 105.0d && dDoubleValue < 165.0d) {
                        bArr[2] = 24;
                    } else if (dDoubleValue >= 165.0d && dDoubleValue <= 195.0d) {
                        bArr[2] = 32;
                    } else if (dDoubleValue > 195.0d && dDoubleValue < 255.0d) {
                        bArr[2] = 40;
                    } else if (dDoubleValue >= 255.0d && dDoubleValue <= 285.0d) {
                        bArr[2] = 48;
                    } else if (dDoubleValue <= 285.0d || dDoubleValue >= 345.0d) {
                        bArr[2] = 64;
                    } else {
                        bArr[2] = 56;
                    }
                    DodgeJcuvKwCan.this.SendCmdLstToCanbus(bArr);
                    removeMessages(DodgeJcuvKwCan.MSG_REFRESH_COMPASS);
                    Message messageObtainMessage = obtainMessage();
                    messageObtainMessage.what = DodgeJcuvKwCan.MSG_REFRESH_COMPASS;
                    messageObtainMessage.obj = Double.valueOf(dDoubleValue);
                    sendMessageDelayed(messageObtainMessage, 2000L);
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    DodgeJcuvKwCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    DodgeJcuvKwCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != DodgeJcuvKwCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    if (i == 4160) {
                        DodgeJcuvKwCan.this.sendSysRTCTimerToBGDAQIECan();
                        DodgeJcuvKwCan.this.mHandler.removeMessages(4160);
                        DodgeJcuvKwCan.this.mHandler.sendEmptyMessageDelayed(4160, 1000L);
                        return;
                    } else {
                        if (i != DodgeJcuvKwCan.WHAT_SEND_CAR_TYPE_EVT) {
                            return;
                        }
                        byte[] bArr2 = {-54, 2, 0, 84};
                        if (DodgeJcuvKwCan.this.mLogoType == 287) {
                            bArr2[3] = 16;
                        }
                        DodgeJcuvKwCan.this.SendCmdLstToCanbus(bArr2);
                        DodgeJcuvKwCan.this.mHandler.removeMessages(DodgeJcuvKwCan.WHAT_SEND_CAR_TYPE_EVT);
                        DodgeJcuvKwCan.this.mHandler.sendEmptyMessageDelayed(DodgeJcuvKwCan.WHAT_SEND_CAR_TYPE_EVT, 3000L);
                        return;
                    }
                }
                if (DodgeJcuvKwCan.this.bFirstPowerOn) {
                    DodgeJcuvKwCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    DodgeJcuvKwCan.this.bFirstPowerOn = false;
                    byte[] bArr3 = {-54, 2, 84, 0};
                    if (DodgeJcuvKwCan.this.mLogoType == 287) {
                        bArr3[2] = 0;
                        bArr3[3] = 16;
                    }
                    DodgeJcuvKwCan.this.SendCmdLstToCanbus(bArr3);
                    DodgeJcuvKwCan.this.sendQToCan((byte) 36);
                    DodgeJcuvKwCan.this.sendQToCan((byte) 33);
                    DodgeJcuvKwCan.this.sendQToCan((byte) 34);
                    DodgeJcuvKwCan.this.sendQToCan((byte) 48);
                }
            }
        };
        startProcessCmdThread();
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 1;
        iArr[2] = 30;
        iArr[3] = 40;
        iArr[4] = 60;
        iArr[5] = 80;
        iArr[6] = 110;
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAR_TYPE_EVT, 3000L);
        this.mHandler.sendEmptyMessageDelayed(4160, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4153, 1000L);
        GPSMonitors gPSMonitors = new GPSMonitors();
        this.mGPSMonitor = gPSMonitors;
        gPSMonitors.GPSMonitor(this.mContext);
        Log.i(TAG, "*******DodgeJcuvKwCan**********");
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
    public void initView() {
        super.initView();
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0123  */
    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        Log.i(TAG, "btnClickEvent key = " + key);
        byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 2, 1, 1};
        if (key == 12) {
            bArr[3] = 3;
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (key == 37) {
            bArr[3] = 24;
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (key != 49) {
            switch (key) {
                case 0:
                    bArr[3] = 16;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 1:
                    bArr[3] = 6;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 2:
                    bArr[3] = 7;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 3:
                    bArr[3] = 4;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 4:
                    bArr[3] = 5;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 5:
                    bArr[3] = 20;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 6:
                    bArr[3] = 21;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 7:
                    bArr[3] = 2;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 8:
                    bArr[3] = 1;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 9:
                    bArr[3] = 15;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 10:
                    bArr[3] = 13;
                    SendCmdLstToCanbus(bArr);
                    break;
                default:
                    byte b = 9;
                    switch (key) {
                        case 15:
                            bArr[3] = 12;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case 16:
                            bArr[3] = 14;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case 17:
                            bArr[3] = 22;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case 18:
                            bArr[3] = 17;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case 19:
                            bArr[3] = 23;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case 20:
                            bArr[3] = 18;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case 21:
                            if (!this.mCarAirState.bFunDirectLevel && this.mCarAirState.bFunDirectHead && this.mCarAirState.bFunDirectFoot) {
                                b = 8;
                            } else if (!this.mCarAirState.bFunDirectLevel || this.mCarAirState.bFunDirectHead || this.mCarAirState.bFunDirectFoot) {
                                if (this.mCarAirState.bFunDirectLevel && !this.mCarAirState.bFunDirectHead && this.mCarAirState.bFunDirectFoot) {
                                    b = 10;
                                } else if (this.mCarAirState.bFunDirectLevel || this.mCarAirState.bFunDirectHead || !this.mCarAirState.bFunDirectFoot) {
                                    b = 8;
                                } else {
                                    b = 11;
                                }
                            }
                            bArr[3] = b;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case 22:
                            bArr[3] = 11;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case 23:
                            bArr[3] = 8;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case 24:
                            bArr[3] = 10;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case 25:
                            bArr[3] = 11;
                            SendCmdLstToCanbus(bArr);
                            break;
                        default:
                            switch (key) {
                                case 27:
                                    bArr[3] = 9;
                                    SendCmdLstToCanbus(bArr);
                                    break;
                                case 28:
                                    SendCmdLstToCanbus(new byte[]{-53, 1, 6});
                                    break;
                                case 29:
                                    SendCmdLstToCanbus(new byte[]{-53, 1, 7});
                                    break;
                                case 30:
                                    SendCmdLstToCanbus(new byte[]{-53, 1, 4});
                                    break;
                                case 31:
                                    SendCmdLstToCanbus(new byte[]{-53, 1, 5});
                                    break;
                                default:
                                    switch (key) {
                                        case 100:
                                            SendCmdLstToCanbus(new byte[]{-53, 1, 16});
                                            break;
                                        case 101:
                                            SendCmdLstToCanbus(new byte[]{-53, 1, 2});
                                            break;
                                        case 102:
                                            SendCmdLstToCanbus(new byte[]{-53, 1, 8});
                                            break;
                                        case 103:
                                            SendCmdLstToCanbus(new byte[]{-53, 1, 10});
                                            break;
                                        case 104:
                                            byte[] bArr2 = {-53, 1, 8};
                                            int i = iClickNum;
                                            if (i == 1) {
                                                iClickNum = 2;
                                                bArr2[2] = 9;
                                            } else if (i == 2) {
                                                iClickNum = 0;
                                                bArr2[2] = 10;
                                            } else {
                                                iClickNum = 1;
                                                bArr2[2] = 8;
                                            }
                                            SendCmdLstToCanbus(bArr2);
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        SendCmdLstToCanbus(new byte[]{-53, 1, 32});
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
        Log.i(TAG, "SendModeInfo: " + iMode);
        byte[] bArr = {-64, 8, 1, 1, 0, 0, 0, 0, 0, 0};
        if (iMode != 1) {
            if (iMode == 40) {
                bArr[2] = 7;
            } else if (iMode == 6) {
                bArr[2] = 5;
                bArr[3] = 64;
            } else if (iMode == 7) {
                bArr[2] = 11;
                bArr[3] = 48;
            } else if (iMode == 10 || iMode == 11) {
                bArr[2] = 8;
            } else {
                bArr[2] = 7;
            }
        }
        SendCmdLstToCanbus(bArr);
        SendRadioInfo(iMode);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendMediaInfoToCan() {
        int validMode;
        try {
            if (mApp != null && mApp.getEvtService() != null && ((validMode = mApp.getEvtService().getValidMode()) == 11 || validMode == 10 || validMode == 7)) {
                int validCurTrack = mApp.getEvtService().getValidCurTrack() + 1;
                int validTotTrack = mApp.getEvtService().getValidTotTrack();
                int secFromPosition = getSecFromPosition(mApp.getEvtService().getValidCurTime());
                int minFromPosition = getMinFromPosition(mApp.getEvtService().getValidCurTime());
                if (validMode == 7) {
                    SendCmdLstToCanbus(new byte[]{-64, 8, 11, -1, 0, 0, 0, 0, 0, 0});
                } else {
                    byte[] bArr = {-64, 8, 8, 17, 0, 0, 0, 0, 0, 0};
                    int i = validCurTrack & 255;
                    bArr[4] = (byte) i;
                    bArr[5] = (byte) (i << 8);
                    int i2 = validTotTrack & 255;
                    bArr[6] = (byte) i2;
                    bArr[7] = (byte) (i2 << 8);
                    bArr[8] = (byte) (minFromPosition & 255);
                    bArr[9] = (byte) (secFromPosition & 255);
                    SendCmdLstToCanbus(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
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

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Jeep.DodgeJcuvKwCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    DodgeJcuvKwCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.DodgeJcuvKwCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                DodgeJcuvKwCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(DodgeJcuvKwCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 23) {
                                OnHandleCanPwrAMPInfoCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 81) {
                                OnHandleXbsCarAirRearInfo(bydata);
                                return;
                            }
                            if (b == 88) {
                                OnHandleRearMediaInfoCmd(bydata);
                                return;
                            }
                            if (b == 40) {
                                OnHandleCanCarXPSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b != 41) {
                                switch (b) {
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        OnHandleCanAirCmd(bydata);
                                        break;
                                    case 34:
                                        OnHandleCanBackRadarInfoCmd(bydata);
                                        break;
                                    case 35:
                                        OnHandleCanFrontRadarInfoCmd(bydata);
                                        break;
                                    case 36:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanWheelTrackCmd(bydata);
                        }

                        public void OnHandleRearMediaInfoCmd(byte[] byData) {
                            Log.i(DodgeJcuvKwCan.TAG, "OnHandleRearMediaInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if ((byData[3] & 128) > 0) {
                                DodgeJcuvKwCan.m_stBasicInfo.bRearScreen = true;
                            } else {
                                DodgeJcuvKwCan.m_stBasicInfo.bRearScreen = false;
                            }
                            if ((byData[3] & 96) > 0) {
                                DodgeJcuvKwCan.m_stBasicInfo.bRearDisplay = true;
                            } else {
                                DodgeJcuvKwCan.m_stBasicInfo.bRearDisplay = false;
                            }
                            DodgeJcuvKwCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleXbsCarAirRearInfo(byte[] byData) {
                            Log.i(DodgeJcuvKwCan.TAG, "OnHandleXbsCarAirRearInfo: " + EventUtils.bytesToHexString(byData));
                            if (byData.length >= 7) {
                                boolean z = false;
                                ArrayCopyUtil.arraycopy(byData, 3, DodgeJcuvKwCan.this.mAirRearData, 0, 4);
                                if (!Arrays.equals(DodgeJcuvKwCan.this.mAirRearData, DodgeJcuvKwCan.this.mAirRearDataOld)) {
                                    ArrayCopyUtil.arraycopy(DodgeJcuvKwCan.this.mAirRearData, 0, DodgeJcuvKwCan.this.mAirRearDataOld, 0, 4);
                                    z = true;
                                }
                                if (z) {
                                    DodgeJcuvKwCan.this.mHandler.sendMessage(DodgeJcuvKwCan.this.mHandler.obtainMessage(DodgeJcuvKwCan.WHAT_AIR_REAR_DATA, DodgeJcuvKwCan.this.mAirRearData));
                                }
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(DodgeJcuvKwCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(DodgeJcuvKwCan.TAG, "OnHandleCanKeyCmd iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 16) {
                                            BaseCanNew.g_byKeyVal = 54;
                                        } else if (BaseCanNew.iCanCar_button == 18) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 19) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 20) {
                                            BaseCanNew.g_byKeyVal = 1;
                                        } else if (BaseCanNew.iCanCar_button == 21) {
                                            BaseCanNew.g_byKeyVal = 85;
                                        } else if (BaseCanNew.iCanCar_button == 22) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 27) {
                                            BaseCanNew.g_byKeyVal = 1;
                                        } else if (BaseCanNew.iCanCar_button == 28) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        }
                                        BaseCanNew.iCanCar_button = 0;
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
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(DodgeJcuvKwCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                DodgeJcuvKwCan.this.sendBroadcastCanKeyExtra(DodgeJcuvKwCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String string;
                            String string2;
                            String string3;
                            String string4;
                            Log.i(DodgeJcuvKwCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                DodgeJcuvKwCan.this.mCarAirState.bAirOn = true;
                            } else {
                                DodgeJcuvKwCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                DodgeJcuvKwCan.this.mCarAirState.bAcOn = true;
                            } else {
                                DodgeJcuvKwCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                DodgeJcuvKwCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                DodgeJcuvKwCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                DodgeJcuvKwCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                DodgeJcuvKwCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                DodgeJcuvKwCan.this.mCarAirState.bDualOn = true;
                            } else {
                                DodgeJcuvKwCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                DodgeJcuvKwCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                DodgeJcuvKwCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                DodgeJcuvKwCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                DodgeJcuvKwCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                DodgeJcuvKwCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                DodgeJcuvKwCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            DodgeJcuvKwCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            DodgeJcuvKwCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            int i = bydata[5] & 255;
                            if (DodgeJcuvKwCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (i == 0) {
                                    string4 = DodgeJcuvKwCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i == 255) {
                                    string4 = DodgeJcuvKwCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string4 = (i < 1 || i > 254) ? "" : (i * 0.5f) + "°C";
                                }
                                string = EventUtils.LoadTempText(DodgeJcuvKwCan.this.mContext, string4, DodgeJcuvKwCan.this.mbTmpUnitC);
                            } else if (i == 0) {
                                string = DodgeJcuvKwCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string = i != 255 ? i + "°F" : DodgeJcuvKwCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            DodgeJcuvKwCan.this.mCarAirState.m_byLeftTemp = string;
                            int i2 = bydata[6] & 255;
                            if (DodgeJcuvKwCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (i2 == 0) {
                                    string3 = DodgeJcuvKwCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i2 == 255) {
                                    string3 = DodgeJcuvKwCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string3 = (i2 < 1 || i2 > 254) ? "" : (i2 * 0.5f) + "°C";
                                }
                                string2 = EventUtils.LoadTempText(DodgeJcuvKwCan.this.mContext, string3, DodgeJcuvKwCan.this.mbTmpUnitC);
                            } else if (i2 == 0) {
                                string2 = DodgeJcuvKwCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = i2 != 255 ? i2 + "°F" : DodgeJcuvKwCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            DodgeJcuvKwCan.this.mCarAirState.m_byRighTemp = string2;
                            if ((bydata[7] & 128) > 0) {
                                DodgeJcuvKwCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                DodgeJcuvKwCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                DodgeJcuvKwCan.this.mCarAirState.bRearOn = true;
                            } else {
                                DodgeJcuvKwCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[7] & 8) > 0) {
                                DodgeJcuvKwCan.this.mCarAirState.bAcMax = true;
                            } else {
                                DodgeJcuvKwCan.this.mCarAirState.bAcMax = false;
                            }
                            DodgeJcuvKwCan.this.mCarAirState.bLeftSeatHotLevel = (bydata[8] >> 4) & 7;
                            DodgeJcuvKwCan.this.mCarAirState.bRightSeatHotLevel = bydata[8] & 7;
                            if (bydata[2] >= 8) {
                                DodgeJcuvKwCan.this.mCarAirState.byLeftColdLevel = (bydata[10] >> 4) & 7;
                                DodgeJcuvKwCan.this.mCarAirState.byRightColdLevel = bydata[10] & 7;
                                if ((bydata[10] & 128) > 0) {
                                    DodgeJcuvKwCan.this.mCarAirState.bWheelHeat = true;
                                } else {
                                    DodgeJcuvKwCan.this.mCarAirState.bWheelHeat = false;
                                }
                            }
                            if (!DodgeJcuvKwCan.this.mCarAirState.bAirOn) {
                                DodgeJcuvKwCan.this.mCarAirState.m_byRighTemp = "";
                                DodgeJcuvKwCan.this.mCarAirState.m_byLeftTemp = "";
                            }
                            if (bydata[2] >= 8) {
                                boolean z2 = false;
                                for (int i3 = 0; i3 < 11; i3++) {
                                    if (DodgeJcuvKwCan.mAirDataold[i3] != bydata[i3]) {
                                        z2 = true;
                                    }
                                    DodgeJcuvKwCan.mAirDataold[i3] = bydata[i3];
                                }
                                z = z2;
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 0, DodgeJcuvKwCan.mAirData, 0, 10);
                                if (Arrays.equals(DodgeJcuvKwCan.mAirData, DodgeJcuvKwCan.mAirDataold)) {
                                    z = false;
                                } else {
                                    ArrayCopyUtil.arraycopy(DodgeJcuvKwCan.mAirData, 0, DodgeJcuvKwCan.mAirDataold, 0, 10);
                                }
                            }
                            Log.i(DodgeJcuvKwCan.TAG, "******brefreshUI*****: " + z);
                            if (z) {
                                DodgeJcuvKwCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, DodgeJcuvKwCan.this.mCarAirState);
                                DodgeJcuvKwCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(DodgeJcuvKwCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null) {
                                return;
                            }
                            if (bydata[2] == 4 || bydata[2] == 6) {
                                if (bydata[3] >= 0 && bydata[3] <= 2) {
                                    if (bydata[3] == 2) {
                                        BaseCanNew.m_stBackRadarInfo[0] = (byte) DodgeJcuvKwCan.this.iRadarArray[6];
                                    } else {
                                        BaseCanNew.m_stBackRadarInfo[0] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[3]];
                                    }
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 6) {
                                    BaseCanNew.m_stBackRadarInfo[1] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 6) {
                                    BaseCanNew.m_stBackRadarInfo[2] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 2) {
                                    if (bydata[6] == 2) {
                                        BaseCanNew.m_stBackRadarInfo[3] = (byte) DodgeJcuvKwCan.this.iRadarArray[6];
                                    } else {
                                        BaseCanNew.m_stBackRadarInfo[3] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[6]];
                                    }
                                }
                                if (bydata[2] == 6) {
                                    if (bydata[7] >= 0 && bydata[7] <= 2) {
                                        if (bydata[7] == 2) {
                                            BaseCanNew.m_stHeadRadarInfo[0] = (byte) DodgeJcuvKwCan.this.iRadarArray[6];
                                        } else {
                                            BaseCanNew.m_stHeadRadarInfo[0] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[7]];
                                        }
                                    }
                                    if (bydata[8] >= 0 && bydata[8] <= 2) {
                                        if (bydata[8] == 2) {
                                            BaseCanNew.m_stHeadRadarInfo[3] = (byte) DodgeJcuvKwCan.this.iRadarArray[6];
                                        } else {
                                            BaseCanNew.m_stHeadRadarInfo[3] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[8]];
                                        }
                                    }
                                }
                            } else {
                                if (bydata[3] >= 0 && bydata[3] <= 6) {
                                    BaseCanNew.m_stBackRadarInfo[0] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 6) {
                                    BaseCanNew.m_stBackRadarInfo[1] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 6) {
                                    BaseCanNew.m_stBackRadarInfo[2] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 6) {
                                    BaseCanNew.m_stBackRadarInfo[3] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[6]];
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(DodgeJcuvKwCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata == null) {
                                return;
                            }
                            if (bydata[2] == 4 || bydata[2] == 6) {
                                if (bydata[3] >= 0 && bydata[3] <= 2) {
                                    if (bydata[3] == 2) {
                                        BaseCanNew.m_stHeadRadarInfo[0] = (byte) DodgeJcuvKwCan.this.iRadarArray[6];
                                    } else {
                                        BaseCanNew.m_stHeadRadarInfo[0] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[3]];
                                    }
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 4) {
                                    BaseCanNew.m_stHeadRadarInfo[1] = (byte) (bydata[4] * 39);
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 4) {
                                    BaseCanNew.m_stHeadRadarInfo[2] = (byte) (bydata[5] * 39);
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 2) {
                                    if (bydata[6] == 2) {
                                        BaseCanNew.m_stHeadRadarInfo[3] = (byte) DodgeJcuvKwCan.this.iRadarArray[6];
                                    } else {
                                        BaseCanNew.m_stHeadRadarInfo[3] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[6]];
                                    }
                                }
                                if (bydata[2] == 6) {
                                    if (bydata[7] >= 0 && bydata[7] <= 2) {
                                        if (bydata[7] == 2) {
                                            BaseCanNew.m_stHeadRadarInfo[0] = (byte) DodgeJcuvKwCan.this.iRadarArray[6];
                                        } else {
                                            BaseCanNew.m_stHeadRadarInfo[0] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[7]];
                                        }
                                    }
                                    if (bydata[8] >= 0 && bydata[8] <= 2) {
                                        if (bydata[8] == 2) {
                                            BaseCanNew.m_stHeadRadarInfo[3] = (byte) DodgeJcuvKwCan.this.iRadarArray[6];
                                        } else {
                                            BaseCanNew.m_stHeadRadarInfo[3] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[8]];
                                        }
                                    }
                                }
                            } else {
                                if (bydata[3] >= 0 && bydata[3] <= 6) {
                                    BaseCanNew.m_stHeadRadarInfo[0] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 6) {
                                    BaseCanNew.m_stHeadRadarInfo[1] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 6) {
                                    BaseCanNew.m_stHeadRadarInfo[2] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 6) {
                                    BaseCanNew.m_stHeadRadarInfo[3] = (byte) DodgeJcuvKwCan.this.iRadarArray[bydata[6]];
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(DodgeJcuvKwCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(DodgeJcuvKwCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                DodgeJcuvKwCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                DodgeJcuvKwCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                DodgeJcuvKwCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                DodgeJcuvKwCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                DodgeJcuvKwCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                DodgeJcuvKwCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                DodgeJcuvKwCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                DodgeJcuvKwCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                DodgeJcuvKwCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                DodgeJcuvKwCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                DodgeJcuvKwCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                DodgeJcuvKwCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (DodgeJcuvKwCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (DodgeJcuvKwCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (DodgeJcuvKwCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (DodgeJcuvKwCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (DodgeJcuvKwCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (DodgeJcuvKwCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2) & 255);
                            }
                            Log.i(DodgeJcuvKwCan.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                DodgeJcuvKwCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanCarXPSpeedInfoCmd(byte[] lpCmdData) {
                            Log.i(DodgeJcuvKwCan.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            byte[] bArr = {(byte) (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)), (byte) (lpCmdData[6] & 255), (byte) (lpCmdData[5] & 255)};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            DodgeJcuvKwCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(DodgeJcuvKwCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCanNew.BIT_ON((SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData) / 121, 7);
                            } else {
                                iBIT_ON = i / 121;
                            }
                            BaseCanNew.sendBroadcastCanDataExtra(DodgeJcuvKwCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                            if ((bydata[3] & 1) > 0) {
                                DodgeJcuvKwCan.m_stBasicInfo.bAmplifier = true;
                            } else {
                                DodgeJcuvKwCan.m_stBasicInfo.bAmplifier = false;
                            }
                            DodgeJcuvKwCan.m_stBasicInfo.iVolume = bydata[4] & 255 & 127;
                            DodgeJcuvKwCan.m_stBasicInfo.iFader = bydata[5] & 255;
                            DodgeJcuvKwCan.m_stBasicInfo.iBalance = bydata[6] & 255;
                            DodgeJcuvKwCan.m_stBasicInfo.iBass = bydata[7] & 255;
                            DodgeJcuvKwCan.m_stBasicInfo.iMiddle = bydata[9] & 255;
                            DodgeJcuvKwCan.m_stBasicInfo.iTreble = bydata[8] & 255;
                            if (bydata.length > 10) {
                                DodgeJcuvKwCan.m_stBasicInfo.bySpeed = (byte) (bydata[10] & 255 & 15);
                                if ((bydata[10] & 64) > 0) {
                                    DodgeJcuvKwCan.m_stBasicInfo.bSurround_Sound = true;
                                } else {
                                    DodgeJcuvKwCan.m_stBasicInfo.bSurround_Sound = false;
                                }
                                if ((bydata[10] & 128) > 0) {
                                    DodgeJcuvKwCan.m_stBasicInfo.bAmp = true;
                                } else {
                                    DodgeJcuvKwCan.m_stBasicInfo.bAmp = false;
                                }
                            }
                            DodgeJcuvKwCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(DodgeJcuvKwCan.TAG, "strCanVer: " + str);
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCanNew.mApp.getEvtService().SetCanVer(str);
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

    public void sendSysRTCTimerToBGDAQIECan() {
        byte[] bArr = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        int i4 = calendar.get(11);
        int i5 = calendar.get(12);
        int i6 = calendar.get(13);
        bArr[2] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        bArr[5] = (byte) i4;
        bArr[6] = (byte) i5;
        bArr[7] = (byte) i6;
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 1, 0};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******2");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCarRearAirInfor(byte[] bydata) {
        String string;
        String strLoadTempText;
        if (this.mCarAirView == null || bydata == null || bydata.length < 4) {
            return;
        }
        if ((bydata[0] & 128) > 0) {
            this.mCarAirState.bRearAirOn = true;
        } else {
            this.mCarAirState.bRearAirOn = false;
        }
        if ((bydata[3] & 2) > 0) {
            this.mCarAirState.bRearLock = true;
        } else {
            this.mCarAirState.bRearLock = false;
        }
        if ((bydata[0] & 8) > 0) {
            this.mCarAirState.bRearAutoOn = true;
        } else {
            this.mCarAirState.bRearAutoOn = false;
        }
        this.mCarAirState.byRearFunStrength = bydata[1] & 15;
        if ((bydata[1] & 64) > 0) {
            this.mCarAirState.bRearFunDirectLevel = true;
        } else {
            this.mCarAirState.bRearFunDirectLevel = false;
        }
        if ((bydata[1] & 32) > 0) {
            this.mCarAirState.bRearFunDirectFoot = true;
        } else {
            this.mCarAirState.bRearFunDirectFoot = false;
        }
        int i = bydata[2] & 255;
        if ((bydata[3] & 1) <= 0) {
            if (i == 0) {
                string = this.mContext.getString(R.string.lbl_lo);
            } else if (i == 255) {
                string = this.mContext.getString(R.string.lbl_hi);
            } else if (i < 1 || i > 254) {
                string = "";
            } else {
                int i2 = i * 5;
                string = Integer.toString(i2 / 10) + "." + Integer.toString(i2 % 10) + "°C";
            }
            strLoadTempText = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        } else if (i == 0) {
            strLoadTempText = this.mContext.getString(R.string.lbl_lo);
        } else if (i == 255) {
            strLoadTempText = this.mContext.getString(R.string.lbl_hi);
        } else {
            strLoadTempText = (i < 1 || i > 254) ? "" : i + "°F";
        }
        this.mCarAirState.m_byRearLeftTemp = this.mCarAirState.bRearAirOn ? strLoadTempText : "";
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    public void OnStartActivity() {
        EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", "com.szchoiceway.canbus.Jeep.JcuvKwSetActivity");
    }

    private class GPSMonitors extends GPSMonitor {
        @Override // com.szchoiceway.view.GPSMonitor
        public void setCurAltitude(float Altitude) {
        }

        @Override // com.szchoiceway.view.GPSMonitor
        public void setCurLatitude(float Latitude) {
        }

        @Override // com.szchoiceway.view.GPSMonitor
        public void setCurLongitude(float Longitude) {
        }

        private GPSMonitors() {
        }

        @Override // com.szchoiceway.view.GPSMonitor
        public void setCurrentDegree(float degree) {
            Message message = new Message();
            message.obj = Double.valueOf(degree);
            message.what = DodgeJcuvKwCan.MSG_REFRESH_COMPASS;
            DodgeJcuvKwCan.this.mHandler.sendMessage(message);
        }
    }
}
