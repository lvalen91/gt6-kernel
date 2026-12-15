package com.szchoiceway.canbus.FocusCanbus;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class FordYemaCan extends BaseCanNew {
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
    public static final byte CAN_TPMS_INFO_CMD = 37;
    public static final byte CAN_TRIP_INFO_CMD = 33;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 82;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 38;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 80;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final String TAG = "FordYemaCan";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static int mCurLamp;
    private boolean bSimple360Switch;
    private int iLeftTempVal;
    int iOutsideTmpBK;
    public int[] iRadarArray;
    private int iRightTempVal;
    private Handler mHandler;
    private boolean mIsManualAir;
    private boolean mLeftLightOn;
    private int mRequestNum;
    private boolean mRightLightOn;
    private boolean mShowRearAir;
    public int m_byRearLeftTemp;
    private View mlytHighLanderRearAir;
    private String outsideTempOld;
    private static byte[] mAirDataold = new byte[12];
    private static byte[] mAirData = new byte[12];
    private static byte[] mSeatData = new byte[14];
    public static com.szchoiceway.canbus.FengTian.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FengTian.stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];
    private static boolean mVWAirkeyState = true;

    public FordYemaCan(Context context) {
        super(context);
        this.mRightLightOn = false;
        this.mLeftLightOn = false;
        this.mShowRearAir = false;
        this.bSimple360Switch = false;
        this.outsideTempOld = "--";
        this.mIsManualAir = false;
        this.iLeftTempVal = -1;
        this.iRightTempVal = -1;
        this.mlytHighLanderRearAir = null;
        this.m_byRearLeftTemp = 0;
        this.iRadarArray = new int[5];
        this.iOutsideTmpBK = 0;
        this.mRequestNum = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FordYemaCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                switch (msg.what) {
                    case 4146:
                        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                        intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                        FordYemaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        FordYemaCan.this.mHandler.removeMessages(4146);
                        break;
                    case FordYemaCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                        FordYemaCan.this.sendQToCan((byte) 11, (byte) 0);
                        FordYemaCan.this.sendQToCan((byte) 38, (byte) 0);
                        FordYemaCan.this.sendQToCan((byte) 49, (byte) 0);
                        FordYemaCan.this.sendQToCan((byte) 50, (byte) 0);
                        FordYemaCan.this.sendQToCan((byte) 80, (byte) 0);
                        FordYemaCan.this.sendQToCan((byte) 82, (byte) 0);
                        FordYemaCan.this.sendQToCan((byte) 83, (byte) 0);
                        FordYemaCan.this.sendQToCan((byte) 22, (byte) 0);
                        FordYemaCan.this.mHandler.removeMessages(FordYemaCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                        FordYemaCan.this.mHandler.sendEmptyMessageDelayed(FordYemaCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                        break;
                    case FordYemaCan.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                        FordYemaCan.this.sendVWAirKey(7);
                        FordYemaCan.this.mHandler.removeMessages(FordYemaCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                        FordYemaCan.this.mHandler.sendEmptyMessageDelayed(FordYemaCan.WHAT_SEND_ARM_SYS_TIME_EVT, 10000L);
                        break;
                }
            }
        };
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 2000L);
        Log.i(TAG, "***Create****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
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
            bFirstRecVWAir = true;
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            this.bAccAnimStatus = true;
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
        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 26) {
            return R.layout.activity_main_yema_xp_siyi;
        }
        return (this.mCarType == 46 || this.mLogoType == 163) ? R.layout.activity_yema_air_hi : R.layout.activity_yema_air_low;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
    }

    public void sendQToCan(byte byItem, byte byItemArgument) {
        byte[] bArr = {-112, 2, 51, 0};
        bArr[2] = byItem;
        bArr[3] = byItemArgument;
        SendCmdLstToCanbus(bArr);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.FordYemaCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    FordYemaCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FordYemaCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                FordYemaCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(FordYemaCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 22) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 80) {
                                OnHandleCanCarEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b == 82) {
                                OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b == 49) {
                                OnHandleCanPwrAMPInfoCmd(bydata);
                                return;
                            }
                            if (b != 50) {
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
                                }
                                return;
                            }
                            OnHandleCanPwrAMPSysInfoCmd(bydata);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            FordYemaCan.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                            FordYemaCan.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            byte[] bArr = {(byte) FordYemaCan.this.iCarSpeed, bydata[3], bydata[4]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            FordYemaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            Log.i(FordYemaCan.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(FordYemaCan.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if ((bydata[3] & 128) > 0) {
                                Log.i(FordYemaCan.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(FordYemaCan.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            FordYemaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanPwrAMPSysInfoCmd(byte[] bydata) {
                            Log.i(FordYemaCan.TAG, "OnHandleCanPwrAMPSysInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) > 0) {
                                FordYemaCan.m_stBasicInfo.byOriginalAMPNode = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.byOriginalAMPNode = 0;
                            }
                            if ((bydata[3] & 2) > 0) {
                                FordYemaCan.m_stBasicInfo.byBackseatNode = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.byBackseatNode = 0;
                            }
                            if ((bydata[3] & 64) > 0) {
                                FordYemaCan.m_stBasicInfo.byAMPPwrOnoff = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.byAMPPwrOnoff = 0;
                            }
                            if ((bydata[3] & 128) > 0) {
                                FordYemaCan.m_stBasicInfo.byMuteOn = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.byMuteOn = 0;
                            }
                            if ((bydata[3] & 8) > 0) {
                                FordYemaCan.m_stBasicInfo.byCarFullSwitch = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.byCarFullSwitch = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                FordYemaCan.m_stBasicInfo.byCarFullCamaraNode = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.byCarFullCamaraNode = 0;
                            }
                            FordYemaCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                            Log.i(FordYemaCan.TAG, "OnHandleCanPwrAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            FordYemaCan.m_stBasicInfo.iFADVol = (bydata[3] & 240) >> 4;
                            FordYemaCan.m_stBasicInfo.iBALVol = bydata[3] & 15;
                            FordYemaCan.m_stBasicInfo.iBassVol = (bydata[4] & 240) >> 4;
                            FordYemaCan.m_stBasicInfo.iTrebleVol = bydata[4] & 15;
                            FordYemaCan.m_stBasicInfo.iMiddleVol = (bydata[5] & 240) >> 4;
                            FordYemaCan.m_stBasicInfo.byASLVal = bydata[5] & 15;
                            Log.i(FordYemaCan.TAG, "byASLVal: " + FordYemaCan.m_stBasicInfo.byASLVal);
                            Log.i(FordYemaCan.TAG, "bydata[5]: " + ((int) bydata[5]));
                            FordYemaCan.m_stBasicInfo.iMainVol = bydata[6];
                            FordYemaCan.m_stBasicInfo.byLoopbacksoundVal = bydata[7];
                            FordYemaCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanHybridIndicateCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                FordYemaCan.m_stBasicInfo.bHyBridOn = true;
                            } else {
                                FordYemaCan.m_stBasicInfo.bHyBridOn = false;
                            }
                            FordYemaCan.m_stBasicInfo.byFunbattery = (byte) (bydata[3] & 15);
                            if ((bydata[4] & 1) > 0) {
                                FordYemaCan.m_stBasicInfo.bDevicebattery = true;
                            } else {
                                FordYemaCan.m_stBasicInfo.bDevicebattery = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                FordYemaCan.m_stBasicInfo.bDevicewheel = true;
                            } else {
                                FordYemaCan.m_stBasicInfo.bDevicewheel = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                FordYemaCan.m_stBasicInfo.bEnginemotor = true;
                            } else {
                                FordYemaCan.m_stBasicInfo.bEnginemotor = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                FordYemaCan.m_stBasicInfo.bEnginewheels = true;
                            } else {
                                FordYemaCan.m_stBasicInfo.bEnginewheels = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                FordYemaCan.m_stBasicInfo.bBatterymotor = true;
                            } else {
                                FordYemaCan.m_stBasicInfo.bBatterymotor = false;
                            }
                            FordYemaCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanPastFifteenHistoryTripInfoCmd(byte[] bydata) {
                            FordYemaCan.m_stBasicInfo.m_byMinFuelUnit = bydata[3];
                            FordYemaCan.m_stBasicInfo.m_iMinFuelarray[1] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            FordYemaCan.m_stBasicInfo.m_iMinFuelarray[2] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            FordYemaCan.m_stBasicInfo.m_iMinFuelarray[3] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            FordYemaCan.m_stBasicInfo.m_iMinFuelarray[4] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            FordYemaCan.m_stBasicInfo.m_iMinFuelarray[5] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            FordYemaCan.m_stBasicInfo.m_iMinFuelarray[6] = ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[15] & 255);
                            FordYemaCan.m_stBasicInfo.m_iMinFuelarray[7] = ((bydata[16] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[17] & 255);
                            FordYemaCan.m_stBasicInfo.m_iMinFuelarray[8] = ((bydata[18] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[19] & 255);
                            FordYemaCan.m_stBasicInfo.m_iMinFuelarray[9] = ((bydata[20] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[21] & 255);
                            FordYemaCan.m_stBasicInfo.m_iMinFuelarray[10] = ((bydata[22] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[23] & 255);
                            FordYemaCan.m_stBasicInfo.m_iMinFuelarray[11] = ((bydata[24] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[25] & 255);
                            FordYemaCan.m_stBasicInfo.m_iMinFuelarray[12] = ((bydata[26] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[27] & 255);
                            FordYemaCan.m_stBasicInfo.m_iMinFuelarray[13] = ((bydata[28] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[29] & 255);
                            FordYemaCan.m_stBasicInfo.m_iMinFuelarray[14] = ((bydata[30] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[31] & 255);
                            FordYemaCan.m_stBasicInfo.m_iMinFuelarray[15] = (bydata[33] & 255) | ((bydata[32] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            FordYemaCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanVehicleControlSetCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                FordYemaCan.m_stBasicInfo.bDatimeRunninglights = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.bDatimeRunninglights = 0;
                            }
                            FordYemaCan.m_stBasicInfo.byHeadLampsOnSensitivity = (bydata[3] & 112) >> 4;
                            FordYemaCan.m_stBasicInfo.bySetCarlightofftime = (bydata[3] & 12) >> 2;
                            FordYemaCan.m_stBasicInfo.byHeadlampsAutotimer = bydata[3] & 3;
                            if ((bydata[4] & 128) > 0) {
                                FordYemaCan.m_stBasicInfo.bAutoLockbySpeed = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.bAutoLockbySpeed = 0;
                            }
                            if ((bydata[4] & 64) > 0) {
                                FordYemaCan.m_stBasicInfo.bAutoLockbyshiftFromP = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.bAutoLockbyshiftFromP = 0;
                            }
                            if ((bydata[4] & 32) > 0) {
                                FordYemaCan.m_stBasicInfo.bAutoLockbyshiftToP = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.bAutoLockbyshiftToP = 0;
                            }
                            if ((bydata[4] & 16) > 0) {
                                FordYemaCan.m_stBasicInfo.bRemotepressUnlock = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.bRemotepressUnlock = 0;
                            }
                            FordYemaCan.m_stBasicInfo.byLockUnlockFeekBackTone = bydata[4] & 7;
                            if ((bydata[5] & 128) > 0) {
                                FordYemaCan.m_stBasicInfo.bKeyPressUnlock = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.bKeyPressUnlock = 0;
                            }
                            if ((bydata[5] & 64) > 0) {
                                FordYemaCan.m_stBasicInfo.bDriverDoorUnLock = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.bDriverDoorUnLock = 0;
                            }
                            if ((bydata[5] & 32) > 0) {
                                FordYemaCan.m_stBasicInfo.bZhiNengDoorLock = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.bZhiNengDoorLock = 0;
                            }
                            if ((bydata[5] & 16) > 0) {
                                FordYemaCan.m_stBasicInfo.bZhiNengLockOnKeyRun = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.bZhiNengLockOnKeyRun = 0;
                            }
                            if ((bydata[5] & 8) > 0) {
                                FordYemaCan.m_stBasicInfo.bLockUnlockFeekBackByLights = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.bLockUnlockFeekBackByLights = 0;
                            }
                            if ((bydata[6] & 128) > 0) {
                                FordYemaCan.m_stBasicInfo.bAcAutoShift = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.bAcAutoShift = 0;
                            }
                            if ((bydata[6] & 64) > 0) {
                                FordYemaCan.m_stBasicInfo.bIntOutAUTOshift = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.bIntOutAUTOshift = 0;
                            }
                            FordYemaCan.m_stBasicInfo.byAutoRelockTimer = bydata[6] & 3;
                            FordYemaCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                FordYemaCan.m_stBasicInfo.m_bHaveTPMS = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.m_bHaveTPMS = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                FordYemaCan.m_stBasicInfo.m_bTPMSShowStyle = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.m_bTPMSShowStyle = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                FordYemaCan.m_stBasicInfo.m_bSpareHaveTPMS = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.m_bSpareHaveTPMS = 0;
                            }
                            FordYemaCan.m_stBasicInfo.m_byTPMSUnit = 3 & bydata[3];
                            FordYemaCan.m_stBasicInfo.m_byFLTmpsData = bydata[4] & 255;
                            FordYemaCan.m_stBasicInfo.m_byFRTmpsData = bydata[5] & 255;
                            FordYemaCan.m_stBasicInfo.m_byRLTmpsData = bydata[6] & 255;
                            FordYemaCan.m_stBasicInfo.m_byRRTmpsData = bydata[7] & 255;
                            FordYemaCan.m_stBasicInfo.m_bySpareTmpsData = bydata[8] & 255;
                            FordYemaCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanHistoryTripInfoCmd(byte[] bydata) {
                            FordYemaCan.m_stBasicInfo.m_byHistoryFuelUnit = bydata[3];
                            FordYemaCan.m_stBasicInfo.m_iHistoryFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            FordYemaCan.m_stBasicInfo.m_iHistoryFuelarray[1] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            FordYemaCan.m_stBasicInfo.m_iHistoryFuelarray[2] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            FordYemaCan.m_stBasicInfo.m_iHistoryFuelarray[3] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            FordYemaCan.m_stBasicInfo.m_iHistoryFuelarray[4] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            FordYemaCan.m_stBasicInfo.m_iHistoryFuelarray[5] = (bydata[15] & 255) | ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            FordYemaCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanCurrentTripInfoCmd(byte[] bydata) {
                            FordYemaCan.m_stBasicInfo.m_byInstantFuelUnit = bydata[3];
                            FordYemaCan.m_stBasicInfo.m_iMinFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            FordYemaCan.m_stBasicInfo.m_iInstantfuel = (bydata[5] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            FordYemaCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanTripInfoCmd(byte[] bydata) {
                            if (bydata[2] < 7) {
                                return;
                            }
                            FordYemaCan.m_stBasicInfo.m_iAverageSpeed = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            FordYemaCan.m_stBasicInfo.m_iElapsedTime = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                            FordYemaCan.m_stBasicInfo.m_iCrusingRange = ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            FordYemaCan.m_stBasicInfo.m_byUnitType = bydata[9];
                            Log.i(FordYemaCan.TAG, "m_iAverageSpeed = " + FordYemaCan.m_stBasicInfo.m_iAverageSpeed);
                            Log.i(FordYemaCan.TAG, "m_iElapsedTime = " + FordYemaCan.m_stBasicInfo.m_iElapsedTime);
                            Log.i(FordYemaCan.TAG, "m_iCrusingRange = " + FordYemaCan.m_stBasicInfo.m_iCrusingRange);
                            Log.i(FordYemaCan.TAG, "m_byUnitType = " + FordYemaCan.m_stBasicInfo.m_byUnitType);
                            FordYemaCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            Log.i(FordYemaCan.TAG, "****m_iWheelTrackData*****: " + BaseCanNew.m_iWheelTrackData);
                            int i = BaseCanNew.m_iWheelTrackData & 2047;
                            if ((BaseCanNew.m_iWheelTrackData & 2048) > 0) {
                                Log.i(FordYemaCan.TAG, "right ===  " + i);
                                iBIT_ON = (4095 - BaseCanNew.m_iWheelTrackData) / 10;
                                Log.i(FordYemaCan.TAG, "==== &rightBiTrackTmp& ===  " + iBIT_ON);
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON(i / 10, 7);
                                Log.i(FordYemaCan.TAG, "==== iTrackTmp ===  " + iBIT_ON);
                            }
                            if (BaseCanNew.mApp != null) {
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            ArrayCopyUtil.arraycopy(bydata, 3, BaseCanNew.m_stBackRadarInfo, 0, 4);
                            if (BaseCanNew.m_stBackRadarInfo[0] > 0 && BaseCanNew.m_stBackRadarInfo[0] < 4) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) (4 - BaseCanNew.m_stBackRadarInfo[0]);
                            }
                            if (BaseCanNew.m_stBackRadarInfo[1] > 0 && BaseCanNew.m_stBackRadarInfo[1] < 4) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) (4 - BaseCanNew.m_stBackRadarInfo[1]);
                            }
                            if (BaseCanNew.m_stBackRadarInfo[2] > 0 && BaseCanNew.m_stBackRadarInfo[2] < 4) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) (4 - BaseCanNew.m_stBackRadarInfo[2]);
                            }
                            if (BaseCanNew.m_stBackRadarInfo[3] > 0 && BaseCanNew.m_stBackRadarInfo[3] < 4) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) (4 - BaseCanNew.m_stBackRadarInfo[3]);
                            }
                            if ((bydata[7] & 128) > 0) {
                                FordYemaCan.m_stBasicInfo.bRadarShowOn = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.bRadarShowOn = 0;
                            }
                            if ((bydata[7] & 64) > 0) {
                                FordYemaCan.m_stBasicInfo.bRadarDistanceFar = 1;
                            } else {
                                FordYemaCan.m_stBasicInfo.bRadarDistanceFar = 0;
                            }
                            FordYemaCan.m_stBasicInfo.byRadarVolVal = bydata[7] & 7;
                            byte[] bArr = {1, (byte) (BaseCanNew.m_stHeadRadarInfo[0] * 39), (byte) (BaseCanNew.m_stHeadRadarInfo[1] * 39), (byte) (BaseCanNew.m_stHeadRadarInfo[2] * 39), (byte) (BaseCanNew.m_stHeadRadarInfo[3] * 39), (byte) (BaseCanNew.m_stBackRadarInfo[0] * 39), (byte) (BaseCanNew.m_stBackRadarInfo[1] * 39), (byte) (BaseCanNew.m_stBackRadarInfo[2] * 39), (byte) (BaseCanNew.m_stBackRadarInfo[3] * 39)};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(FordYemaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            ArrayCopyUtil.arraycopy(bydata, 3, BaseCanNew.m_stHeadRadarInfo, 0, 4);
                            if (BaseCanNew.m_stHeadRadarInfo[0] > 0 && BaseCanNew.m_stHeadRadarInfo[0] < 4) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) (4 - BaseCanNew.m_stHeadRadarInfo[0]);
                            }
                            if (BaseCanNew.m_stHeadRadarInfo[1] > 0 && BaseCanNew.m_stHeadRadarInfo[1] < 4) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) (4 - BaseCanNew.m_stHeadRadarInfo[1]);
                            }
                            if (BaseCanNew.m_stHeadRadarInfo[2] > 0 && BaseCanNew.m_stHeadRadarInfo[2] < 4) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) (4 - BaseCanNew.m_stHeadRadarInfo[2]);
                            }
                            if (BaseCanNew.m_stHeadRadarInfo[3] > 0 && BaseCanNew.m_stHeadRadarInfo[3] < 4) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) (4 - BaseCanNew.m_stHeadRadarInfo[3]);
                            }
                            byte[] bArr = {1, (byte) (BaseCanNew.m_stHeadRadarInfo[0] * 39), (byte) (BaseCanNew.m_stHeadRadarInfo[1] * 39), (byte) (BaseCanNew.m_stHeadRadarInfo[2] * 39), (byte) (BaseCanNew.m_stHeadRadarInfo[3] * 39), (byte) (BaseCanNew.m_stBackRadarInfo[0] * 39), (byte) (BaseCanNew.m_stBackRadarInfo[1] * 39), (byte) (BaseCanNew.m_stBackRadarInfo[2] * 39), (byte) (BaseCanNew.m_stBackRadarInfo[3] * 39)};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(FordYemaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(FordYemaCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                            Log.i(FordYemaCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                FordYemaCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(FordYemaCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                FordYemaCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                FordYemaCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                FordYemaCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                FordYemaCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                FordYemaCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                FordYemaCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                FordYemaCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                FordYemaCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                FordYemaCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                FordYemaCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (FordYemaCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (FordYemaCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (FordYemaCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (FordYemaCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (FordYemaCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            Log.i(FordYemaCan.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                FordYemaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            FordYemaCan fordYemaCan = FordYemaCan.this;
                            com.szchoiceway.canbus.FengTian.stBasicInfo stbasicinfo = FordYemaCan.m_stBasicInfo;
                            int i = (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)) / 16;
                            stbasicinfo.iSpeedVal = i;
                            fordYemaCan.iCarSpeed = i;
                            byte[] bArr = {(byte) FordYemaCan.this.iCarSpeed, FordYemaCan.this.byEngineSpeedH, FordYemaCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            FordYemaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    public void stopProcessCmdThread() {
        if (this.mProcessHandler != null) {
            this.mProcessHandler.sendEmptyMessage(256);
        }
    }

    public boolean isLunarSetting() {
        String languageEnv = getLanguageEnv();
        return languageEnv != null && languageEnv.trim().equals("zh-CN");
    }

    private String getLanguageEnv() {
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        String lowerCase = locale.getCountry().toLowerCase();
        if ("zh".equals(language)) {
            if ("cn".equals(lowerCase)) {
                return "zh-CN";
            }
            return "tw".equals(lowerCase) ? "zh-TW" : language;
        }
        if (!"pt".equals(language)) {
            return language;
        }
        if ("br".equals(lowerCase)) {
            return "pt-BR";
        }
        return "pt".equals(lowerCase) ? "pt-PT" : language;
    }

    public static int getmCurLamp() {
        return mCurLamp;
    }

    public void setmCurLamp(int mCurLamp2) {
        mCurLamp = mCurLamp2;
    }

    public static byte[] getmSeatData() {
        return mSeatData;
    }

    public static com.szchoiceway.canbus.FengTian.stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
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
                if (this.mCarType == 45) {
                    sendVWAirKey(9);
                } else {
                    sendVWAirKey(11);
                }
                break;
            case 6:
                if (this.mCarType == 45) {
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
            case 12:
                sendVWAirKey(35);
                break;
            case 15:
                sendVWAirKey(38);
                break;
            case 16:
                sendVWAirKey(4);
                break;
            case 17:
                sendVWAirKey(45);
                break;
            case 18:
                sendVWAirKey(13);
                break;
            case 19:
                sendVWAirKey(46);
                break;
            case 20:
                sendVWAirKey(14);
                break;
            case 22:
                sendVWAirKey(3);
                break;
            case 23:
                sendVWAirKey(29);
                break;
            case 24:
                sendVWAirKey(31);
                break;
        }
    }

    void sendVWAirKey(int key) {
        Log.i(TAG, "sendVWAirKey == " + key);
        if (Build.VERSION.SDK_INT >= 25) {
            sendYemaAirKey(key);
            return;
        }
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.VW_KEY_DATA, key);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendYemaAirKey(int key) {
        byte[] bArr = new byte[8];
        bArr[0] = 48;
        bArr[1] = 51;
        bArr[2] = 5;
        bArr[3] = (byte) (key & 255);
        bArr[4] = (byte) (mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[5] = 0;
        boolean recordBoolean = this.mProvider.getRecordBoolean("Sys_YouTai_Car_Set", false);
        if (this.mCarType == 46) {
            if (recordBoolean) {
                bArr[6] = 19;
            } else {
                bArr[6] = 18;
            }
        } else if (recordBoolean) {
            bArr[6] = 20;
        } else {
            bArr[6] = 17;
        }
        bArr[7] = -86;
        mVWAirkeyState = !mVWAirkeyState;
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
            SystemClock.sleep(50L);
            mApp.getEvtService().sendCanbusData(bArr);
            SystemClock.sleep(50L);
            mApp.getEvtService().sendCanbusData(bArr);
            mApp.setOutputData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void paraseAirDataFromBroadcast(byte[] bydata) {
        String string;
        String string2;
        String str = TAG;
        Log.i(str, "paraseAirDataFromBroadcast bydata: " + EventUtils.bytesToHexString(bydata));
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
        Log.i("startAirVoiceStepCtrl", "leftAirData = " + i);
        Log.i("startAirVoiceStepCtrl", "rightAirData = " + i3);
        if (this.mCarType == 45) {
            i3 = bydata[0] & 255;
        }
        if (i3 == 0 || i3 == 255) {
            string2 = "";
        } else if (i3 <= 16) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i3 >= 80) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i4 = i3 * 5;
            string2 = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
        }
        this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
        int i5 = bydata[2] & 15;
        if (i5 >= 0 && i5 <= 7) {
            this.mCarAirState.byFunStrength = i5;
        }
        if (i5 > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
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
        this.mCarAirState.byLeftColdLevel = (bydata[3] >> 2) & 3;
        this.mCarAirState.byRightColdLevel = (bydata[3] >> 6) & 3;
        this.mCarAirState.bSmallAutoOn = (bydata[4] & 1) > 0;
        this.mCarAirState.bAcOn = (bydata[4] & 2) > 0;
        this.mCarAirState.bDualOn = (bydata[4] & 4) > 0;
        this.mCarAirState.bAcMax = (bydata[4] & 16) > 0;
        this.mCarAirState.bMaxFrontOn = (bydata[4] & 128) > 0;
        this.mCarAirState.bRearOn = (bydata[4] & 64) > 0;
        int i6 = bydata[5] & 3;
        if (i6 == 1) {
            this.mCarAirState.bOutCircleOn = true;
        } else if (i6 != 2 && i6 == 3) {
            this.mCarAirState.bOutCircleOn = false;
        } else {
            this.mCarAirState.bOutCircleOn = false;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.m_byLeftTemp = "";
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.bDualOn = false;
        }
        if (this.mCarType == 45) {
            if ((bydata[5] & 32) > 0) {
                iCAN_RECE_BUTTON_FLAG = 1;
                receive_can_key_time++;
                g_byKeyVal = 16;
                if (receive_can_key_time == 4) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                    g_byKeyVal = 17;
                }
                if (iCAN_RECE_BUTTON_FLAG != 0 || g_byKeyVal == 0) {
                    return;
                }
                Log.i(str, "Yema Can key Num == " + g_byKeyVal);
                if (mApp != null) {
                    sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                }
                g_byKeyVal = 0;
                return;
            }
            receive_can_key_time = 0;
            if (iCAN_RECE_BUTTON_FLAG == 1) {
                iCAN_RECE_BUTTON_FLAG = 0;
            }
            if (iCAN_RECE_BUTTON_FLAG != 0 || g_byKeyVal == 0) {
                return;
            }
            Log.i(str, "Yema Can key Num release == " + g_byKeyVal);
            if (mApp != null) {
                sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
            }
            g_byKeyVal = 0;
        }
    }
}
