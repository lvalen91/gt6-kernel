package com.szchoiceway.canbus.cs35;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.FengTian.stBasicInfo;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class CS35Can extends BaseCanNew {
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
    private static final String TAG = "CS35Can";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_REQUEST_SPEED_ENGINH_INFO_EVT = 4232;
    private static final int WHAT_REQUEST_SPEED_INFO_EVT = 4240;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static int mCurLamp;
    private boolean bSimple360Switch;
    int iAirPannelType;
    private int iLeftTempVal;
    int iOutsideTmpBK;
    public int[] iRadarArray;
    private int iRightTempVal;
    private Handler mHandler;
    private boolean mIsManualAir;
    private boolean mIsXFYCanBox;
    private boolean mLeftLightOn;
    private boolean mRightLightOn;
    private boolean mShowRearAir;
    public int m_byRearLeftTemp;
    private View mlytHighLanderRearAir;
    private String outsideTempOld;
    private static byte[] mAirDataold = new byte[9];
    private static byte[] mAirData = new byte[9];
    private static byte[] mSeatData = new byte[14];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];
    private static boolean mVWAirkeyState = true;

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.cs35_activity_air_main_low;
    }

    public CS35Can(Context context) {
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
        this.mIsXFYCanBox = false;
        this.iAirPannelType = 1;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.cs35.CS35Can.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    CS35Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    CS35Can.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != CS35Can.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                try {
                    if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                        CS35Can.this.sendQToCan((byte) 41, (byte) 0);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                if (!CS35Can.this.mIsXFYCanBox) {
                    CS35Can.this.mHandler.removeMessages(CS35Can.WHAT_SEND_CAN_SYS_TIME_EVT);
                    CS35Can.this.mHandler.sendEmptyMessageDelayed(CS35Can.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                }
                if (CS35Can.this.bFirstPowerOn) {
                    CS35Can.this.bFirstPowerOn = false;
                    byte[] bArr = {-30, 1, 0};
                    if (CS35Can.this.iAirPannelType == 2) {
                        bArr[2] = 1;
                    }
                    CS35Can.this.SendCmdLstToCanbus(bArr);
                    CS35Can.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                    CS35Can.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                    CS35Can.this.sendQToCan((byte) 36, (byte) 0);
                    CS35Can.this.sendQToCan((byte) 48, (byte) 0);
                    CS35Can.this.sendQToCan((byte) 85, (byte) 0);
                }
            }
        };
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 30;
        iArr[2] = 60;
        iArr[3] = 90;
        iArr[4] = 110;
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_ENGINH_INFO_EVT, 800L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_INFO_EVT, 800L);
        Log.i(TAG, "***onCreate****");
        this.mIsXFYCanBox = this.mAirSupplierID == 5;
        this.iAirPannelType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_PANNEL_TYPE_KEY, this.iAirPannelType);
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.cs35.CS35Can.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    CS35Can.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.cs35.CS35Can.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                CS35Can.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(CS35Can.TAG, "processCmd error: " + e.toString());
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

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            Log.i(CS35Can.TAG, "OnHandleCanCarEngineSpeedCmd: " + EventUtils.bytesToHexString(bydata));
                            CS35Can.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            CS35Can.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) CS35Can.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            CS35Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            Log.i(CS35Can.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(CS35Can.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if ((bydata[3] & 128) > 0) {
                                Log.i(CS35Can.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(CS35Can.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            CS35Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanSeatHotCmd(byte[] bydata) {
                            CS35Can.this.mCarAirState.bLeftSeatHotLevel = bydata[3];
                            CS35Can.this.mCarAirState.bRightSeatHotLevel = bydata[4];
                            CS35Can.this.mBaseHandler.sendEmptyMessage(4096);
                        }

                        public void OnHandleCanHybridIndicateCmd(byte[] bydata) {
                            Log.i(CS35Can.TAG, "OnHandleCanHybridIndicateCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                CS35Can.m_stBasicInfo.bHyBridOn = true;
                            } else {
                                CS35Can.m_stBasicInfo.bHyBridOn = false;
                            }
                            CS35Can.m_stBasicInfo.byFunbattery = (byte) (bydata[3] & 7);
                            if ((bydata[4] & 1) > 0) {
                                CS35Can.m_stBasicInfo.bDevicebattery = true;
                            } else {
                                CS35Can.m_stBasicInfo.bDevicebattery = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                CS35Can.m_stBasicInfo.bDevicewheel = true;
                            } else {
                                CS35Can.m_stBasicInfo.bDevicewheel = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                CS35Can.m_stBasicInfo.bEnginemotor = true;
                            } else {
                                CS35Can.m_stBasicInfo.bEnginemotor = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                CS35Can.m_stBasicInfo.bEnginewheels = true;
                            } else {
                                CS35Can.m_stBasicInfo.bEnginewheels = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                CS35Can.m_stBasicInfo.bBatterymotor = true;
                            } else {
                                CS35Can.m_stBasicInfo.bBatterymotor = false;
                            }
                            Log.i(CS35Can.TAG, "bEnginewheels: " + CS35Can.m_stBasicInfo.bEnginewheels);
                            Log.i(CS35Can.TAG, "bEnginemotor: " + CS35Can.m_stBasicInfo.bEnginemotor);
                            Log.i(CS35Can.TAG, "bDevicewheel: " + CS35Can.m_stBasicInfo.bDevicewheel);
                            Log.i(CS35Can.TAG, "bDevicebattery: " + CS35Can.m_stBasicInfo.bDevicebattery);
                            Log.i(CS35Can.TAG, "byFunbattery: " + ((int) CS35Can.m_stBasicInfo.byFunbattery));
                            CS35Can.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                CS35Can.m_stBasicInfo.m_bHaveTPMS = 1;
                            } else {
                                CS35Can.m_stBasicInfo.m_bHaveTPMS = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                CS35Can.m_stBasicInfo.m_bTPMSShowStyle = 1;
                            } else {
                                CS35Can.m_stBasicInfo.m_bTPMSShowStyle = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                CS35Can.m_stBasicInfo.m_bSpareHaveTPMS = 1;
                            } else {
                                CS35Can.m_stBasicInfo.m_bSpareHaveTPMS = 0;
                            }
                            CS35Can.m_stBasicInfo.m_byTPMSUnit = 3 & bydata[3];
                            CS35Can.m_stBasicInfo.m_byFLTmpsData = bydata[4] & 255;
                            CS35Can.m_stBasicInfo.m_byFRTmpsData = bydata[5] & 255;
                            CS35Can.m_stBasicInfo.m_byRLTmpsData = bydata[6] & 255;
                            CS35Can.m_stBasicInfo.m_byRRTmpsData = bydata[7] & 255;
                            CS35Can.m_stBasicInfo.m_bySpareTmpsData = bydata[8] & 255;
                            CS35Can.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanCurrentTripInfoCmd(byte[] bydata) {
                            CS35Can.m_stBasicInfo.m_byInstantFuelUnit = bydata[3];
                            CS35Can.m_stBasicInfo.m_iMinFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            CS35Can.m_stBasicInfo.m_iInstantfuel = (bydata[5] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            CS35Can.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanTripInfoCmd(byte[] bydata) {
                            if (bydata[2] < 7) {
                                return;
                            }
                            CS35Can.m_stBasicInfo.m_iAverageSpeed = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            CS35Can.m_stBasicInfo.m_iElapsedTime = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                            CS35Can.m_stBasicInfo.m_iCrusingRange = ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            CS35Can.m_stBasicInfo.m_byUnitType = bydata[9];
                            CS35Can.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanPastFifteenHistoryTripInfoCmd(byte[] bydata) {
                            CS35Can.m_stBasicInfo.m_byMinFuelUnit = bydata[3];
                            CS35Can.m_stBasicInfo.m_iMinFuelarray[1] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            CS35Can.m_stBasicInfo.m_iMinFuelarray[2] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            CS35Can.m_stBasicInfo.m_iMinFuelarray[3] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            CS35Can.m_stBasicInfo.m_iMinFuelarray[4] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            CS35Can.m_stBasicInfo.m_iMinFuelarray[5] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            CS35Can.m_stBasicInfo.m_iMinFuelarray[6] = ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[15] & 255);
                            CS35Can.m_stBasicInfo.m_iMinFuelarray[7] = ((bydata[16] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[17] & 255);
                            CS35Can.m_stBasicInfo.m_iMinFuelarray[8] = ((bydata[18] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[19] & 255);
                            CS35Can.m_stBasicInfo.m_iMinFuelarray[9] = ((bydata[20] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[21] & 255);
                            CS35Can.m_stBasicInfo.m_iMinFuelarray[10] = ((bydata[22] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[23] & 255);
                            CS35Can.m_stBasicInfo.m_iMinFuelarray[11] = ((bydata[24] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[25] & 255);
                            CS35Can.m_stBasicInfo.m_iMinFuelarray[12] = ((bydata[26] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[27] & 255);
                            CS35Can.m_stBasicInfo.m_iMinFuelarray[13] = ((bydata[28] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[29] & 255);
                            CS35Can.m_stBasicInfo.m_iMinFuelarray[14] = ((bydata[30] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[31] & 255);
                            CS35Can.m_stBasicInfo.m_iMinFuelarray[15] = (bydata[33] & 255) | ((bydata[32] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            CS35Can.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanHistoryTripInfoCmd(byte[] bydata) {
                            CS35Can.m_stBasicInfo.m_byHistoryFuelUnit = bydata[3];
                            CS35Can.m_stBasicInfo.m_iHistoryFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            CS35Can.m_stBasicInfo.m_iHistoryFuelarray[1] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            CS35Can.m_stBasicInfo.m_iHistoryFuelarray[2] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            CS35Can.m_stBasicInfo.m_iHistoryFuelarray[3] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            CS35Can.m_stBasicInfo.m_iHistoryFuelarray[4] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            CS35Can.m_stBasicInfo.m_iHistoryFuelarray[5] = (bydata[15] & 255) | ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            CS35Can.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            Log.i(CS35Can.TAG, "****m_iWheelTrackData*****: " + BaseCanNew.m_iWheelTrackData);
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
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) CS35Can.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) CS35Can.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) CS35Can.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) CS35Can.this.iRadarArray[bydata[6]];
                            }
                            if ((bydata[7] & 128) > 0) {
                                CS35Can.m_stBasicInfo.bRadarShowOn = 1;
                            } else {
                                CS35Can.m_stBasicInfo.bRadarShowOn = 0;
                            }
                            if ((bydata[7] & 64) > 0) {
                                CS35Can.m_stBasicInfo.bRadarDistanceFar = 1;
                            } else {
                                CS35Can.m_stBasicInfo.bRadarDistanceFar = 0;
                            }
                            CS35Can.m_stBasicInfo.byRadarVolVal = bydata[7] & 7;
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(CS35Can.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) CS35Can.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) CS35Can.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) CS35Can.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) CS35Can.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(CS35Can.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            int i;
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(CS35Can.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else {
                                            if (BaseCanNew.iCanCar_button == 9) {
                                                BaseCanNew.g_byKeyVal = 23;
                                            } else {
                                                if (BaseCanNew.iCanCar_button == 10) {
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
                            Log.i(CS35Can.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                CS35Can.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                CS35Can.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                CS35Can.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CS35Can.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                CS35Can.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                CS35Can.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                CS35Can.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                CS35Can.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                CS35Can.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                CS35Can.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                CS35Can.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (CS35Can.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (CS35Can.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (CS35Can.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (CS35Can.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (CS35Can.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                CS35Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanVehicleControlSetCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                CS35Can.m_stBasicInfo.bDatimeRunninglights = 1;
                            } else {
                                CS35Can.m_stBasicInfo.bDatimeRunninglights = 0;
                            }
                            CS35Can.m_stBasicInfo.byHeadLampsOnSensitivity = (bydata[3] & 112) >> 4;
                            CS35Can.m_stBasicInfo.bySetCarlightofftime = (bydata[3] & 12) >> 2;
                            CS35Can.m_stBasicInfo.byHeadlampsAutotimer = bydata[3] & 3;
                            if ((bydata[4] & 128) > 0) {
                                CS35Can.m_stBasicInfo.bAutoLockbySpeed = 1;
                            } else {
                                CS35Can.m_stBasicInfo.bAutoLockbySpeed = 0;
                            }
                            if ((bydata[4] & 64) > 0) {
                                CS35Can.m_stBasicInfo.bAutoLockbyshiftFromP = 1;
                            } else {
                                CS35Can.m_stBasicInfo.bAutoLockbyshiftFromP = 0;
                            }
                            if ((bydata[4] & 32) > 0) {
                                CS35Can.m_stBasicInfo.bAutoLockbyshiftToP = 1;
                            } else {
                                CS35Can.m_stBasicInfo.bAutoLockbyshiftToP = 0;
                            }
                            if ((bydata[4] & 16) > 0) {
                                CS35Can.m_stBasicInfo.bRemotepressUnlock = 1;
                            } else {
                                CS35Can.m_stBasicInfo.bRemotepressUnlock = 0;
                            }
                            CS35Can.m_stBasicInfo.byLockUnlockFeekBackTone = bydata[4] & 7;
                            if ((bydata[5] & 128) > 0) {
                                CS35Can.m_stBasicInfo.bKeyPressUnlock = 1;
                            } else {
                                CS35Can.m_stBasicInfo.bKeyPressUnlock = 0;
                            }
                            if ((bydata[5] & 64) > 0) {
                                CS35Can.m_stBasicInfo.bDriverDoorUnLock = 1;
                            } else {
                                CS35Can.m_stBasicInfo.bDriverDoorUnLock = 0;
                            }
                            if ((bydata[5] & 32) > 0) {
                                CS35Can.m_stBasicInfo.bZhiNengDoorLock = 1;
                            } else {
                                CS35Can.m_stBasicInfo.bZhiNengDoorLock = 0;
                            }
                            if ((bydata[5] & 16) > 0) {
                                CS35Can.m_stBasicInfo.bZhiNengLockOnKeyRun = 1;
                            } else {
                                CS35Can.m_stBasicInfo.bZhiNengLockOnKeyRun = 0;
                            }
                            if ((bydata[5] & 8) > 0) {
                                CS35Can.m_stBasicInfo.bLockUnlockFeekBackByLights = 1;
                            } else {
                                CS35Can.m_stBasicInfo.bLockUnlockFeekBackByLights = 0;
                            }
                            if ((bydata[6] & 128) > 0) {
                                CS35Can.m_stBasicInfo.bAcAutoShift = 1;
                            } else {
                                CS35Can.m_stBasicInfo.bAcAutoShift = 0;
                            }
                            if ((bydata[6] & 64) > 0) {
                                CS35Can.m_stBasicInfo.bIntOutAUTOshift = 1;
                            } else {
                                CS35Can.m_stBasicInfo.bIntOutAUTOshift = 0;
                            }
                            CS35Can.m_stBasicInfo.byAutoRelockTimer = bydata[6] & 3;
                            CS35Can.this.notifyToRefreshConsole();
                        }

                        /* JADX WARN: Code duplicated, block: B:74:0x0222  */
                        /* JADX WARN: Code duplicated, block: B:98:0x02ba  */
                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String string;
                            String string2;
                            boolean z;
                            Log.i(CS35Can.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            Log.i(CS35Can.TAG, "******mAirSupplierID*****: " + CS35Can.this.mAirSupplierID);
                            if (CS35Can.this.mAirSupplierID != 1) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                CS35Can.this.mCarAirState.bAirOn = true;
                            } else {
                                CS35Can.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CS35Can.this.mCarAirState.bAcOn = true;
                            } else {
                                CS35Can.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                CS35Can.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                CS35Can.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                CS35Can.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                CS35Can.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                CS35Can.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                CS35Can.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                CS35Can.this.mCarAirState.bDualOn = true;
                            } else {
                                CS35Can.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                CS35Can.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                CS35Can.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                CS35Can.this.mCarAirState.bRearOn = true;
                            } else {
                                CS35Can.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                CS35Can.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                CS35Can.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                CS35Can.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                CS35Can.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                CS35Can.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                CS35Can.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                CS35Can.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                CS35Can.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            CS35Can.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            CS35Can.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            int i = bydata[5] & 255;
                            int i2 = bydata[6] & 255;
                            if (CS35Can.this.mCarAirState.m_byTempUnit == 0) {
                                if (i == 0) {
                                    string = CS35Can.this.mContext.getString(R.string.lbl_lo);
                                } else if (i == 31) {
                                    string = CS35Can.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string = (i < 1 || i > 254) ? "" : ((((double) (i - 1)) * 0.5d) + 18.0d) + "°C";
                                }
                                if (!CS35Can.this.mCarAirState.bAirOn) {
                                    string = "";
                                }
                            } else {
                                if (i == 0) {
                                    string = CS35Can.this.mContext.getString(R.string.lbl_lo);
                                } else {
                                    string = i != 255 ? i + "°F" : CS35Can.this.mContext.getString(R.string.lbl_hi);
                                }
                                if (!CS35Can.this.mCarAirState.bAirOn) {
                                    string = "";
                                }
                            }
                            CS35Can.this.mCarAirState.m_byLeftTemp = string;
                            if (CS35Can.this.mCarAirState.m_byTempUnit == 0) {
                                if (i2 == 0) {
                                    string2 = CS35Can.this.mContext.getString(R.string.lbl_lo);
                                } else if (i2 == 31) {
                                    string2 = CS35Can.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string2 = (i2 < 1 || i2 > 254) ? "" : ((((double) (i2 - 1)) * 0.5d) + 18.0d) + "°C";
                                }
                                if (!CS35Can.this.mCarAirState.bAirOn) {
                                    string2 = "";
                                }
                            } else {
                                if (i2 == 0) {
                                    string2 = CS35Can.this.mContext.getString(R.string.lbl_lo);
                                } else {
                                    string2 = i2 != 255 ? i2 + "°F" : CS35Can.this.mContext.getString(R.string.lbl_hi);
                                }
                                if (!CS35Can.this.mCarAirState.bAirOn) {
                                    string2 = "";
                                }
                            }
                            CS35Can.this.mCarAirState.m_byRighTemp = string2;
                            if ((bydata[7] & 8) > 0) {
                                CS35Can.this.mCarAirState.bAcMax = true;
                            } else {
                                CS35Can.this.mCarAirState.bAcMax = false;
                            }
                            CS35Can.this.mCarAirState.bLeftSeatHotLevel = (bydata[7] & 240) >> 4;
                            CS35Can.this.mCarAirState.bRightSeatHotLevel = bydata[7] & 15;
                            ArrayCopyUtil.arraycopy(bydata, 0, CS35Can.this.mCarAirState.mAirData, 0, 9);
                            boolean z2 = false;
                            for (int i3 = 0; i3 < 8; i3++) {
                                if (bydata[i3] != CS35Can.mAirDataold[i3]) {
                                    z2 = true;
                                }
                                CS35Can.mAirDataold[i3] = bydata[i3];
                            }
                            if (BaseCanNew.bFirstRecAir) {
                                BaseCanNew.bFirstRecAir = false;
                                z = false;
                            } else {
                                z = z2;
                            }
                            if (z) {
                                CS35Can.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            Log.i(CS35Can.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            CS35Can cS35Can = CS35Can.this;
                            stBasicInfo stbasicinfo = CS35Can.m_stBasicInfo;
                            int i = (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)) / 16;
                            stbasicinfo.iSpeedVal = i;
                            cS35Can.iCarSpeed = i;
                            byte[] bArr = {(byte) CS35Can.this.iCarSpeed, CS35Can.this.byEngineSpeedH, CS35Can.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            CS35Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanPwrAMPSysInfoCmd(byte[] bydata) {
                            Log.i(CS35Can.TAG, "OnHandleCanPwrAMPSysInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) > 0) {
                                CS35Can.m_stBasicInfo.byOriginalAMPNode = 1;
                            } else {
                                CS35Can.m_stBasicInfo.byOriginalAMPNode = 0;
                            }
                            if ((bydata[3] & 2) > 0) {
                                CS35Can.m_stBasicInfo.byBackseatNode = 1;
                            } else {
                                CS35Can.m_stBasicInfo.byBackseatNode = 0;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CS35Can.m_stBasicInfo.byAMPPwrOnoff = 1;
                            } else {
                                CS35Can.m_stBasicInfo.byAMPPwrOnoff = 0;
                            }
                            if ((bydata[3] & 128) > 0) {
                                CS35Can.m_stBasicInfo.byMuteOn = 1;
                            } else {
                                CS35Can.m_stBasicInfo.byMuteOn = 0;
                            }
                            if ((bydata[3] & 8) > 0) {
                                CS35Can.m_stBasicInfo.byCarFullSwitch = 1;
                            } else {
                                CS35Can.m_stBasicInfo.byCarFullSwitch = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                CS35Can.m_stBasicInfo.byCarFullCamaraNode = 1;
                            } else {
                                CS35Can.m_stBasicInfo.byCarFullCamaraNode = 0;
                            }
                            CS35Can.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                            Log.i(CS35Can.TAG, "OnHandleCanPwrAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            CS35Can.m_stBasicInfo.iFADVol = (bydata[3] & 240) >> 4;
                            CS35Can.m_stBasicInfo.iBALVol = bydata[3] & 15;
                            CS35Can.m_stBasicInfo.iBassVol = (bydata[4] & 240) >> 4;
                            CS35Can.m_stBasicInfo.iTrebleVol = bydata[4] & 15;
                            CS35Can.m_stBasicInfo.iMiddleVol = (bydata[5] & 240) >> 4;
                            CS35Can.m_stBasicInfo.byASLVal = bydata[5] & 15;
                            Log.i(CS35Can.TAG, "byASLVal: " + CS35Can.m_stBasicInfo.byASLVal);
                            Log.i(CS35Can.TAG, "bydata[5]: " + ((int) bydata[5]));
                            CS35Can.m_stBasicInfo.iMainVol = bydata[6];
                            CS35Can.m_stBasicInfo.byLoopbacksoundVal = bydata[7];
                            CS35Can.this.notifyToRefreshConsole();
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

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        if (this.mAirSupplierID == 1) {
            bnrClick(key);
        } else {
            vwClick(key);
        }
    }

    private void bnrClick(int key) {
        if (key == 0) {
            sendBuickAirkey(1, (byte) 1);
            sendBuickAirkey(1, (byte) 0);
        }
        if (key == 10) {
            sendBuickAirkey(16, (byte) 1);
            sendBuickAirkey(16, (byte) 0);
            return;
        }
        if (key == 12) {
            sendBuickAirkey(25, (byte) 1);
            sendBuickAirkey(25, (byte) 0);
            return;
        }
        if (key == 18) {
            sendBuickAirkey(11, (byte) 1);
            sendBuickAirkey(11, (byte) 0);
            return;
        }
        if (key == 27) {
            sendBuickAirkey(33, (byte) 1);
            sendBuickAirkey(33, (byte) 0);
            return;
        }
        if (key == 40) {
            sendBuickAirkey(28, (byte) 1);
            sendBuickAirkey(28, (byte) 0);
            return;
        }
        if (key == 7) {
            sendBuickAirkey(21, (byte) 1);
            sendBuickAirkey(21, (byte) 0);
            return;
        }
        if (key == 8) {
            sendBuickAirkey(23, (byte) 1);
            sendBuickAirkey(23, (byte) 0);
            return;
        }
        switch (key) {
            case 14:
                sendBuickAirkey(27, (byte) 1);
                sendBuickAirkey(27, (byte) 0);
                break;
            case 15:
                sendBuickAirkey(19, (byte) 1);
                sendBuickAirkey(19, (byte) 0);
                break;
            case 16:
                sendBuickAirkey(20, (byte) 1);
                sendBuickAirkey(20, (byte) 0);
                break;
            default:
                switch (key) {
                    case 20:
                        sendBuickAirkey(13, (byte) 1);
                        sendBuickAirkey(13, (byte) 0);
                        break;
                    case 21:
                        sendBuickAirkey(7, (byte) 1);
                        sendBuickAirkey(7, (byte) 0);
                        break;
                    case 22:
                        sendBuickAirkey(18, (byte) 1);
                        sendBuickAirkey(18, (byte) 0);
                        break;
                    case 23:
                        sendBuickAirkey(7, (byte) 1);
                        sendBuickAirkey(7, (byte) 0);
                        break;
                    case 24:
                        sendBuickAirkey(8, (byte) 1);
                        sendBuickAirkey(8, (byte) 0);
                        break;
                    case 25:
                        sendBuickAirkey(32, (byte) 1);
                        sendBuickAirkey(32, (byte) 0);
                        break;
                }
                break;
        }
    }

    void sendBuickAirkey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -32;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[8];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private void vwClick(int key) {
        if (key == 12) {
            sendVWAirKey(35);
            return;
        }
        if (key != 34) {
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
                    sendVWAirKey(9);
                    break;
                case 6:
                    sendVWAirKey(10);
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
                        case 21:
                            sendVWAirKey(17);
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
                    break;
            }
            return;
        }
        sendVWAirKey(15);
    }

    void sendVWAirKey(int key) {
        byte[] bArr = new byte[6];
        bArr[0] = 51;
        bArr[1] = 4;
        bArr[2] = (byte) (key & 255);
        boolean z = mVWAirkeyState;
        bArr[3] = (byte) (z ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 0;
        mVWAirkeyState = !z;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr = new byte[length];
        bArr[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr[i3]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[length + 1];
                    bArr2[0] = 48;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 1, length);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void paraseAirDataFromBroadcast(byte[] bydata) {
        String string;
        String string2;
        String str = TAG;
        Log.i(str, "OnHandleXfyCarAirInfo: " + EventUtils.bytesToHexString(bydata));
        if (bydata == null) {
            return;
        }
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
        this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(this.mContext, string, this.mbTmpUnitC);
        int i3 = bydata[0] & 255;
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
        this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(this.mContext, string2, this.mbTmpUnitC);
        int i5 = bydata[2] & 15;
        this.mCarAirState.byFunStrength = i5;
        if (this.mCarType == 331) {
            this.mCarAirState.byMaxFunStrengthStall = 8;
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
        Log.i(str, "GetstCarAirStruct.chkCarInnerLoop: " + (bydata[7] & 8));
        if (this.mIsXFYCanBox) {
            if ((bydata[4] & 8) > 0) {
                this.mCarAirState.bOutCircleOn = true;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        } else {
            int i6 = bydata[5] & 3;
            this.mCarAirState.bOutCircleOn = false;
            if (i6 == 1) {
                this.mCarAirState.bOutCircleOn = true;
            }
        }
        if (this.mCarAirState.bAirOn) {
            return;
        }
        this.mCarAirState.m_byRighTemp = "";
        this.mCarAirState.m_byLeftTemp = "";
    }
}
