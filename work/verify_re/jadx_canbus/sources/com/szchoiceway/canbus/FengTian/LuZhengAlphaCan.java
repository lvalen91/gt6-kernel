package com.szchoiceway.canbus.FengTian;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.AirButtonTag;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class LuZhengAlphaCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 40;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 30;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_SPEED_FUL_INFO_CMD = 43;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 42;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 29;
    public static final byte CAN_HIS_TRIP_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_PAST_FIFTEEN_TRIP_INFO_CMD = 39;
    public static final byte CAN_PWR_AMP_INFO_CMD = 49;
    public static final byte CAN_PWR_AMP_SYS_INFO_CMD = 50;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 38;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 53;
    private static final String TAG = "LuZhengAlphaCan";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_REQUEST_SPEED_ENGINH_INFO_EVT = 4232;
    private static final int WHAT_REQUEST_SPEED_INFO_EVT = 4240;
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
    private boolean mRightLightOn;
    private boolean mShowRearAir;
    public int m_byRearLeftTemp;
    private View mlytHighLanderRearAir;
    private String outsideTempOld;
    private static byte[] mAirDataold = new byte[12];
    private static byte[] mAirData = new byte[12];
    private static byte[] mSeatData = new byte[14];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];

    public LuZhengAlphaCan(Context context) {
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
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.LuZhengAlphaCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    LuZhengAlphaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    LuZhengAlphaCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != LuZhengAlphaCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                try {
                    if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                        LuZhengAlphaCan.this.sendQToCan((byte) 53, (byte) 0);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                LuZhengAlphaCan.this.mHandler.removeMessages(LuZhengAlphaCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                LuZhengAlphaCan.this.mHandler.sendEmptyMessageDelayed(LuZhengAlphaCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                if (LuZhengAlphaCan.this.bFirstPowerOn) {
                    LuZhengAlphaCan.this.bFirstPowerOn = false;
                    LuZhengAlphaCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    LuZhengAlphaCan.this.sendQToCan((byte) 48, (byte) 0);
                    LuZhengAlphaCan.this.sendQToCan((byte) 36, (byte) 0);
                    LuZhengAlphaCan.this.sendQToCan((byte) 38, (byte) 0);
                    LuZhengAlphaCan.this.sendQToCan((byte) 40, (byte) 0);
                    LuZhengAlphaCan.this.sendQToCan((byte) 42, (byte) 0);
                    LuZhengAlphaCan.this.sendQToCan((byte) 49, (byte) 0);
                    LuZhengAlphaCan.this.sendQToCan((byte) 50, (byte) 0);
                    LuZhengAlphaCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 39, (byte) LuZhengAlphaCan.this.mProvider.getRecordInteger(SysProviderOpt.SET_LZ_ALPHA_CLIMATE_TYPE_KEY, 0)});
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
        if (this.mCarType == 242) {
            return R.layout.activity_cruiser_air_hi_with_rearair;
        }
        return (this.mCarType == 243 || this.mCarType == 74 || this.mCarType == 75) ? R.layout.activity_alpha_air_hi_rearair_lz : R.layout.activity_cruiser_air_hi_with_rearair;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
        if (this.mCarType == 243 || this.mCarType == 242 || this.mCarType == 73 || this.mCarType == 74 || this.mCarType == 75) {
            if (this.mAirSupplierID == 1 || this.mAirSupplierID == 17) {
                displayView(100, true);
            } else {
                displayView(38, false);
            }
            this.mRefreshTypeMap.put(12, new AirButtonTag(100));
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendSysRTCTimerToCan() {
        byte[] bArr = {-123, 6, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        calendar.get(11);
        calendar.get(12);
        calendar.get(13);
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        calendar.get(9);
        bArr[2] = (byte) ((i <= 2000 ? 0 : i - 2000) & 255);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[5] = (byte) calendar.get(11);
        } else {
            bArr[5] = (byte) (((byte) calendar.get(10)) | (-128));
        }
        bArr[6] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byItemArgument) {
        byte[] bArr = {-112, 2, 51, 0};
        bArr[2] = byItem;
        bArr[3] = byItemArgument;
        SendCmdLstToCanbus(bArr);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FengTian.LuZhengAlphaCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    LuZhengAlphaCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.LuZhengAlphaCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                LuZhengAlphaCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(LuZhengAlphaCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            switch (bydata[1]) {
                                case 29:
                                    OnHandleCanFrontRadarInfoCmd(bydata);
                                    break;
                                case 30:
                                    OnHandleCanBackRadarInfoCmd(bydata);
                                    break;
                                case 32:
                                    OnHandleCanKeyCmd(bydata);
                                    break;
                                case 35:
                                    OnHandleCanHistoryTripInfoCmd(bydata);
                                    break;
                                case 36:
                                    OnHandleCanBasicStatusCmd(bydata);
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
                                case 42:
                                    OnHandleCanCarSpeedInfoCmd(bydata);
                                    break;
                                case 43:
                                    OnHandleCanSpeedFuleInfoCmd(bydata);
                                    break;
                                case 48:
                                    OnHandleCanVersionCmd(bydata);
                                    break;
                                case 49:
                                    OnHandleCanPwrAMPInfoCmd(bydata);
                                    break;
                                case 50:
                                    OnHandleCanPwrAMPSysInfoCmd(bydata);
                                    break;
                                case 53:
                                    OnHandleCanWheelTrackCmd(bydata);
                                    break;
                            }
                        }

                        public void OnHandleCanSpeedFuleInfoCmd(byte[] bydata) {
                            Log.i(LuZhengAlphaCan.TAG, "OnHandleCanSpeedFuleInfoCmd:   " + EventUtils.bytesToHexString(bydata));
                            if (bydata[2] < 9) {
                                return;
                            }
                            LuZhengAlphaCan.m_stBasicInfo.m_byAverageFulUnitType = bydata[3] & 255;
                            LuZhengAlphaCan.m_stBasicInfo.m_byAverageFul = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iAverageSpeed = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iElapsedTime = ((bydata[8] & 255) * 60) + (bydata[9] & 255);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPastFifteenHistoryTripInfoCmd(byte[] bydata) {
                            LuZhengAlphaCan.m_stBasicInfo.m_byMinFuelUnit = bydata[3];
                            LuZhengAlphaCan.m_stBasicInfo.m_byInstantFuelUnit = bydata[3];
                            LuZhengAlphaCan.m_stBasicInfo.m_iMinFuelarray[1] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iMinFuelarray[2] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iMinFuelarray[3] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iMinFuelarray[4] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iMinFuelarray[5] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iMinFuelarray[6] = ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[15] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iMinFuelarray[7] = ((bydata[16] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[17] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iMinFuelarray[8] = ((bydata[18] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[19] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iMinFuelarray[9] = ((bydata[20] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[21] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iMinFuelarray[10] = ((bydata[22] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[23] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iMinFuelarray[11] = ((bydata[24] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[25] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iMinFuelarray[12] = ((bydata[26] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[27] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iMinFuelarray[13] = ((bydata[28] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[29] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iMinFuelarray[14] = ((bydata[30] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[31] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iMinFuelarray[15] = (bydata[33] & 255) | ((bydata[32] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanHistoryTripInfoCmd(byte[] bydata) {
                            LuZhengAlphaCan.m_stBasicInfo.m_byHistoryFuelUnit = bydata[3];
                            LuZhengAlphaCan.m_stBasicInfo.m_iHistoryFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iHistoryFuelarray[1] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iHistoryFuelarray[2] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iHistoryFuelarray[3] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iHistoryFuelarray[4] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iHistoryFuelarray[5] = (bydata[15] & 255) | ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCanNew.m_iWheelTrackData = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 2047;
                            if ((BaseCanNew.m_iWheelTrackData & 2048) > 0) {
                                iBIT_ON = (4095 - BaseCanNew.m_iWheelTrackData) / 10;
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON(i / 10, 7);
                            }
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) LuZhengAlphaCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) LuZhengAlphaCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) LuZhengAlphaCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) LuZhengAlphaCan.this.iRadarArray[bydata[6]];
                            }
                            if ((bydata[7] & 128) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bRadarShowOn = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bRadarShowOn = 0;
                            }
                            if ((bydata[7] & 64) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bRadarDistanceFar = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bRadarDistanceFar = 0;
                            }
                            if ((bydata[7] & 32) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bRadarPower = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bRadarPower = 0;
                            }
                            if ((bydata[7] & 16) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bFrontRadarDistanceFar = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bFrontRadarDistanceFar = 0;
                            }
                            LuZhengAlphaCan.m_stBasicInfo.byRadarVolVal = bydata[7] & 7;
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                                try {
                                    if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                        EventUtils.sendBroadcastRadar(LuZhengAlphaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    }
                                } catch (RemoteException e) {
                                    e.printStackTrace();
                                }
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) LuZhengAlphaCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) LuZhengAlphaCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) LuZhengAlphaCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) LuZhengAlphaCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(LuZhengAlphaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            int i;
                            Log.i(LuZhengAlphaCan.TAG, "***OnHandleCanKeyCmd***: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(LuZhengAlphaCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                        } else {
                                            if (BaseCanNew.iCanCar_button == 5) {
                                                BaseCanNew.g_byKeyVal = 16;
                                            } else {
                                                if (BaseCanNew.iCanCar_button == 6) {
                                                    BaseCanNew.g_byKeyVal = 17;
                                                } else if (BaseCanNew.iCanCar_button == 7) {
                                                    if (LuZhengAlphaCan.this.isLunarSetting()) {
                                                        BaseCanNew.g_byKeyVal = 116;
                                                    } else {
                                                        BaseCanNew.g_byKeyVal = 17;
                                                    }
                                                } else if (BaseCanNew.iCanCar_button == 8) {
                                                    BaseCanNew.g_byKeyVal = 23;
                                                } else if (BaseCanNew.iCanCar_button == 9 || BaseCanNew.iCanCar_button == 10) {
                                                    BaseCanNew.g_byKeyVal = 22;
                                                } else if (BaseCanNew.iCanCar_button == 17) {
                                                    BaseCanNew.g_byKeyVal = 23;
                                                } else if (BaseCanNew.iCanCar_button == 19) {
                                                    BaseCanNew.g_byKeyVal = 3;
                                                } else if (BaseCanNew.iCanCar_button == 20) {
                                                    BaseCanNew.g_byKeyVal = 2;
                                                } else if (BaseCanNew.iCanCar_button == 21) {
                                                    BaseCanNew.g_byKeyVal = 85;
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
                                } else if (BaseCanNew.iCanCar_button == 135) {
                                    BaseCanNew.g_byKeyVal = 1;
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(LuZhengAlphaCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                LuZhengAlphaCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 8) > 0 || (bydata[3] & 4) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (LuZhengAlphaCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (LuZhengAlphaCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (LuZhengAlphaCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (LuZhengAlphaCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (LuZhengAlphaCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (LuZhengAlphaCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2) & 255);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                LuZhengAlphaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanVehicleControlSetCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bDatimeRunninglights = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bDatimeRunninglights = 0;
                            }
                            LuZhengAlphaCan.m_stBasicInfo.byHeadLampsOnSensitivity = (bydata[3] & 112) >> 4;
                            LuZhengAlphaCan.m_stBasicInfo.bySetCarlightofftime = (bydata[3] & 12) >> 2;
                            LuZhengAlphaCan.m_stBasicInfo.byHeadlampsAutotimer = bydata[3] & 3;
                            if ((bydata[4] & 128) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bAutoLockbySpeed = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bAutoLockbySpeed = 0;
                            }
                            if ((bydata[4] & 64) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bAutoLockbyshiftFromP = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bAutoLockbyshiftFromP = 0;
                            }
                            if ((bydata[4] & 32) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bAutoLockbyshiftToP = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bAutoLockbyshiftToP = 0;
                            }
                            if ((bydata[4] & 16) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bRemotepressUnlock = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bRemotepressUnlock = 0;
                            }
                            if ((bydata[4] & 8) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bUnitMeasurement = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bUnitMeasurement = 0;
                            }
                            LuZhengAlphaCan.m_stBasicInfo.byLockUnlockFeekBackTone = bydata[4] & 7;
                            if ((bydata[5] & 128) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bKeyPressUnlock = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bKeyPressUnlock = 0;
                            }
                            if ((bydata[5] & 64) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bDriverDoorUnLock = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bDriverDoorUnLock = 0;
                            }
                            if ((bydata[5] & 32) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bZhiNengDoorLock = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bZhiNengDoorLock = 0;
                            }
                            if ((bydata[5] & 16) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bZhiNengLockOnKeyRun = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bZhiNengLockOnKeyRun = 0;
                            }
                            if ((bydata[5] & 8) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bLockUnlockFeekBackByLights = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bLockUnlockFeekBackByLights = 0;
                            }
                            if ((bydata[6] & 128) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bAcAutoShift = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bAcAutoShift = 0;
                            }
                            if ((bydata[6] & 64) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.bIntOutAUTOshift = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.bIntOutAUTOshift = 0;
                            }
                            LuZhengAlphaCan.m_stBasicInfo.byAutoRelockTimer = bydata[6] & 3;
                            LuZhengAlphaCan.m_stBasicInfo.iAfterCameraGuideLine = (bydata[6] & 12) >> 2;
                            LuZhengAlphaCan.m_stBasicInfo.iAutomaticAirSensorSensitivity = (bydata[7] & 28) >> 2;
                            LuZhengAlphaCan.m_stBasicInfo.bDriversSeatEasyExit = bydata[7] & 3;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        /* JADX WARN: Code duplicated, block: B:191:0x0604  */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r2v104 */
                        /* JADX WARN: Type inference failed for: r2v109 */
                        /* JADX WARN: Type inference failed for: r2v44 */
                        /* JADX WARN: Type inference failed for: r2v49 */
                        /* JADX WARN: Type inference failed for: r2v54 */
                        /* JADX WARN: Type inference failed for: r2v59 */
                        /* JADX WARN: Type inference failed for: r2v99 */
                        /* JADX WARN: Type inference failed for: r3v14 */
                        /* JADX WARN: Type inference failed for: r3v19 */
                        /* JADX WARN: Type inference failed for: r3v24 */
                        /* JADX WARN: Type inference failed for: r3v29 */
                        /* JADX WARN: Type inference failed for: r3v34 */
                        /* JADX WARN: Type inference failed for: r3v39 */
                        /* JADX WARN: Type inference failed for: r3v44 */
                        /* JADX WARN: Type inference failed for: r3v52 */
                        /* JADX WARN: Type inference failed for: r3v53, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r3v63 */
                        /* JADX WARN: Type inference failed for: r3v9 */
                        /* JADX WARN: Type inference failed for: r4v6 */
                        /* JADX WARN: Type inference failed for: r4v7 */
                        /* JADX WARN: Type inference failed for: r4v8 */
                        /* JADX WARN: Type inference failed for: r4v9 */
                        /* JADX WARN: Type inference failed for: r5v5 */
                        /* JADX WARN: Type inference failed for: r5v6 */
                        /* JADX WARN: Type inference failed for: r5v7 */
                        /* JADX WARN: Type inference failed for: r6v6 */
                        /* JADX WARN: Type inference failed for: r8v1 */
                        /* JADX WARN: Type inference failed for: r8v11 */
                        /* JADX WARN: Type inference failed for: r8v16 */
                        /* JADX WARN: Type inference failed for: r8v21 */
                        /* JADX WARN: Type inference failed for: r8v26 */
                        /* JADX WARN: Type inference failed for: r8v31 */
                        /* JADX WARN: Type inference failed for: r8v36 */
                        /* JADX WARN: Type inference failed for: r8v41 */
                        /* JADX WARN: Type inference failed for: r8v46 */
                        /* JADX WARN: Type inference failed for: r8v6 */
                        public void OnHandleCanAirCmd(byte[] bArr) {
                            String str;
                            String string;
                            String string2;
                            String string3;
                            ?? r3;
                            ?? r5;
                            String string4;
                            String string5;
                            String string6;
                            String string7;
                            String string8;
                            Log.i(LuZhengAlphaCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bArr));
                            Log.i(LuZhengAlphaCan.TAG, "******mAirSupplierID*****: " + LuZhengAlphaCan.this.mAirSupplierID);
                            ?? r4 = 1;
                            r4 = 1;
                            if ((bArr[3] & 128) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bAirOn = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bArr[3] & 64) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bAcOn = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bArr[3] & 32) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bArr[3] & 16) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bNanoeOn = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bNanoeOn = false;
                            }
                            if ((bArr[3] & 8) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bArr[3] & 4) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bDualOn = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bArr[3] & 2) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bArr[3] & 1) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bFrontHotOn = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bFrontHotOn = false;
                            }
                            if ((bArr[7] & 128) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bHuaFenOn = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bHuaFenOn = false;
                            }
                            if ((bArr[7] & 64) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bRearOn = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bArr[7] & 32) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bAQSInCircle = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bAQSInCircle = false;
                            }
                            if ((bArr[7] & 16) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bAirPurifier = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bAirPurifier = false;
                            }
                            if ((bArr[7] & 8) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bAutoBaiDong = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bAutoBaiDong = false;
                            }
                            if ((bArr[7] & 4) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bRearLock = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bArr[4] & 128) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bArr[4] & 64) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bArr[4] & 32) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bArr[4] & 16) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            LuZhengAlphaCan.this.mCarAirState.byFunStrength = bArr[4] & 15;
                            LuZhengAlphaCan.this.mCarAirState.m_byTempUnit = bArr[7] & 1;
                            int i = bArr[5] & 255;
                            if (LuZhengAlphaCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (i == 0) {
                                    string8 = LuZhengAlphaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i == 31) {
                                    string8 = LuZhengAlphaCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string8 = (i < 33 || i > 38) ? ((((double) (i - 1)) * 0.5d) + 18.0d) + "°C" : (((double) (i - 3)) * 0.5d) + "°C";
                                }
                                string = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string8, LuZhengAlphaCan.this.mbTmpUnitC);
                                str = "°F";
                            } else if (i == 0) {
                                str = "°F";
                                string = LuZhengAlphaCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (i != 31) {
                                str = "°F";
                                string = i + str;
                            } else {
                                str = "°F";
                                string = LuZhengAlphaCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            LuZhengAlphaCan.this.mCarAirState.m_byLeftTemp = string;
                            int i2 = bArr[6] & 255;
                            if (LuZhengAlphaCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (i2 == 0) {
                                    string7 = LuZhengAlphaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i2 == 31) {
                                    string7 = LuZhengAlphaCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string7 = (i2 < 33 || i2 > 38) ? ((((double) (i2 - 1)) * 0.5d) + 18.0d) + "°C" : (((double) (i2 - 3)) * 0.5d) + "°C";
                                }
                                string2 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string7, LuZhengAlphaCan.this.mbTmpUnitC);
                            } else if (i2 == 0) {
                                string2 = LuZhengAlphaCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = i2 != 31 ? i2 + str : LuZhengAlphaCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            LuZhengAlphaCan.this.mCarAirState.m_byRighTemp = string2;
                            if ((bArr[7] & 8) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bAcMax = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bAcMax = false;
                            }
                            int i3 = bArr[8] & 255;
                            if (LuZhengAlphaCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (i3 == 0) {
                                    string6 = LuZhengAlphaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i3 == 31) {
                                    string6 = LuZhengAlphaCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string6 = (i3 < 33 || i3 > 38) ? ((((double) (i3 - 1)) * 0.5d) + 18.0d) + "°C" : (((double) (i3 - 3)) * 0.5d) + "°C";
                                }
                                string3 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string6, LuZhengAlphaCan.this.mbTmpUnitC);
                            } else if (i3 == 0) {
                                string3 = LuZhengAlphaCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string3 = i3 != 31 ? i3 + str : LuZhengAlphaCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            LuZhengAlphaCan.this.mCarAirState.m_byRearLeftTemp = string3;
                            LuZhengAlphaCan.this.mCarAirState.bRearMaxFanLevel = 7;
                            LuZhengAlphaCan.this.mCarAirState.byRearFunStrength = bArr[9] & 15;
                            if ((bArr[9] & 128) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bRearAirOn = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bRearAirOn = false;
                            }
                            if ((bArr[9] & 64) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bRearFunDirectLevel = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bRearFunDirectLevel = false;
                            }
                            if ((bArr[9] & 32) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bRearFunDirectFoot = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bRearFunDirectFoot = false;
                            }
                            if ((bArr[9] & 16) > 0) {
                                LuZhengAlphaCan.this.mCarAirState.bRearAutoOn = true;
                            } else {
                                LuZhengAlphaCan.this.mCarAirState.bRearAutoOn = false;
                            }
                            if (bArr.length > 11) {
                                int i4 = bArr[10] & 255;
                                if (LuZhengAlphaCan.this.mCarAirState.m_byTempUnit == 0) {
                                    if (i4 == 0) {
                                        string5 = LuZhengAlphaCan.this.mContext.getString(R.string.lbl_lo);
                                    } else if (i4 == 31) {
                                        string5 = LuZhengAlphaCan.this.mContext.getString(R.string.lbl_hi);
                                    } else {
                                        string5 = (i4 < 33 || i4 > 38) ? ((((double) (i4 - 1)) * 0.5d) + 18.0d) + "°C" : (((double) (i4 - 3)) * 0.5d) + "°C";
                                    }
                                    string4 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string5, LuZhengAlphaCan.this.mbTmpUnitC);
                                } else if (i4 == 0) {
                                    string4 = LuZhengAlphaCan.this.mContext.getString(R.string.lbl_lo);
                                } else {
                                    string4 = i4 != 31 ? i4 + str : LuZhengAlphaCan.this.mContext.getString(R.string.lbl_hi);
                                }
                                LuZhengAlphaCan.this.mCarAirState.m_byRearRighTemp = string4;
                                if ((bArr[11] & 128) > 0) {
                                    LuZhengAlphaCan.this.mCarAirState.bFunDirectHead_Right = true;
                                } else {
                                    LuZhengAlphaCan.this.mCarAirState.bFunDirectHead_Right = false;
                                }
                                if ((bArr[11] & 64) > 0) {
                                    LuZhengAlphaCan.this.mCarAirState.bFunDirectLevel_Right = true;
                                } else {
                                    LuZhengAlphaCan.this.mCarAirState.bFunDirectLevel_Right = false;
                                }
                                if ((bArr[11] & 32) > 0) {
                                    LuZhengAlphaCan.this.mCarAirState.bFunDirectFoot_Right = true;
                                    r3 = 0;
                                } else {
                                    r3 = 0;
                                    LuZhengAlphaCan.this.mCarAirState.bFunDirectFoot_Right = false;
                                }
                            } else {
                                r3 = 0;
                            }
                            if (bArr.length > 11) {
                                ArrayCopyUtil.arraycopy(bArr, r3, LuZhengAlphaCan.mAirData, r3, 12);
                                if (Arrays.equals(LuZhengAlphaCan.mAirData, LuZhengAlphaCan.mAirDataold)) {
                                    r4 = r3;
                                } else {
                                    ArrayCopyUtil.arraycopy(LuZhengAlphaCan.mAirData, r3, LuZhengAlphaCan.mAirDataold, r3, 12);
                                }
                            } else {
                                ArrayCopyUtil.arraycopy(bArr, r3, LuZhengAlphaCan.mAirData, r3, 10);
                                if (Arrays.equals(LuZhengAlphaCan.mAirData, LuZhengAlphaCan.mAirDataold)) {
                                    r4 = r3;
                                } else {
                                    ArrayCopyUtil.arraycopy(LuZhengAlphaCan.mAirData, r3, LuZhengAlphaCan.mAirDataold, r3, 10);
                                }
                            }
                            if (BaseCanNew.bFirstRecAir) {
                                BaseCanNew.bFirstRecAir = r3;
                                EventUtils.sendBroadcast(LuZhengAlphaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bArr);
                                r5 = r3;
                            } else {
                                r5 = r4;
                            }
                            if (r5 != 0) {
                                LuZhengAlphaCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                            if (r5 != 0) {
                                EventUtils.sendBroadcast(LuZhengAlphaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bArr);
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            int i;
                            LuZhengAlphaCan.this.byEngineSpeedH = bydata[4];
                            LuZhengAlphaCan.this.byEngineSpeedL = bydata[5];
                            LuZhengAlphaCan luZhengAlphaCan = LuZhengAlphaCan.this;
                            stBasicInfo stbasicinfo = LuZhengAlphaCan.m_stBasicInfo;
                            int i2 = ((bydata[6] & 255) * 256) + (bydata[7] & 255);
                            stbasicinfo.iSpeedVal = i2;
                            luZhengAlphaCan.iCarSpeed = i2;
                            LuZhengAlphaCan.m_stBasicInfo.iODOMileage = ((bydata[8] << 16) & 16711680) | ((bydata[9] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[10] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_iCrusingRange = ((bydata[11] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[12] & 255);
                            LuZhengAlphaCan.m_stBasicInfo.m_byUnitType = bydata[14] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            byte[] bArr = {(byte) LuZhengAlphaCan.this.iCarSpeed, LuZhengAlphaCan.this.byEngineSpeedH, LuZhengAlphaCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            LuZhengAlphaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            if ((bydata[13] & 128) > 0) {
                                i = ((bydata[13] & 255) - 255) - 1;
                            } else {
                                i = bydata[13] & 255;
                            }
                            if (LuZhengAlphaCan.this.iOutsideTmpBK != i) {
                                LuZhengAlphaCan.this.iOutsideTmpBK = i;
                                Intent intent2 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent2.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                                LuZhengAlphaCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanPwrAMPSysInfoCmd(byte[] bydata) {
                            if ((bydata[3] & 1) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.byOriginalAMPNode = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.byOriginalAMPNode = 0;
                            }
                            if ((bydata[3] & 2) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.byBackseatNode = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.byBackseatNode = 0;
                            }
                            if ((bydata[3] & 64) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.byAMPPwrOnoff = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.byAMPPwrOnoff = 0;
                            }
                            if ((bydata[3] & 128) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.byMuteOn = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.byMuteOn = 0;
                            }
                            if ((bydata[3] & 8) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.byCarFullSwitch = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.byCarFullSwitch = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                LuZhengAlphaCan.m_stBasicInfo.byCarFullCamaraNode = 1;
                            } else {
                                LuZhengAlphaCan.m_stBasicInfo.byCarFullCamaraNode = 0;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                            Log.i(LuZhengAlphaCan.TAG, "OnHandleCanPwrAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            LuZhengAlphaCan.m_stBasicInfo.iFADVol = (bydata[3] & 240) >> 4;
                            LuZhengAlphaCan.m_stBasicInfo.iBALVol = bydata[3] & 15;
                            LuZhengAlphaCan.m_stBasicInfo.iBassVol = (bydata[4] & 240) >> 4;
                            LuZhengAlphaCan.m_stBasicInfo.iTrebleVol = bydata[4] & 15;
                            LuZhengAlphaCan.m_stBasicInfo.iMiddleVol = (bydata[5] & 240) >> 4;
                            LuZhengAlphaCan.m_stBasicInfo.byASLVal = bydata[5] & 15;
                            Log.i(LuZhengAlphaCan.TAG, "byASLVal: " + LuZhengAlphaCan.m_stBasicInfo.byASLVal);
                            Log.i(LuZhengAlphaCan.TAG, "bydata[5]: " + ((int) bydata[5]));
                            LuZhengAlphaCan.m_stBasicInfo.iMainVol = bydata[6];
                            LuZhengAlphaCan.m_stBasicInfo.byLoopbacksoundVal = bydata[7] & 1;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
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
        if (key == 10) {
            sendBuickAirkey(16, (byte) 1);
            sendBuickAirkey(16, (byte) 0);
        }
        if (key == 12) {
            sendBuickAirkey(25, (byte) 1);
            sendBuickAirkey(25, (byte) 0);
            return;
        }
        if (key == 40) {
            sendBuickAirkey(28, (byte) 1);
            sendBuickAirkey(28, (byte) 0);
            return;
        }
        switch (key) {
            case 0:
                sendBuickAirkey(1, (byte) 1);
                sendBuickAirkey(1, (byte) 0);
                break;
            case 1:
                sendBuickAirkey(10, (byte) 1);
                sendBuickAirkey(10, (byte) 0);
                break;
            case 2:
                sendBuickAirkey(9, (byte) 1);
                sendBuickAirkey(9, (byte) 0);
                break;
            case 3:
                sendBuickAirkey(3, (byte) 1);
                sendBuickAirkey(3, (byte) 0);
                break;
            case 4:
                sendBuickAirkey(2, (byte) 1);
                sendBuickAirkey(2, (byte) 0);
                break;
            case 5:
                sendBuickAirkey(5, (byte) 1);
                sendBuickAirkey(5, (byte) 0);
                break;
            case 6:
                sendBuickAirkey(4, (byte) 1);
                sendBuickAirkey(4, (byte) 0);
                break;
            case 7:
                sendBuickAirkey(21, (byte) 1);
                sendBuickAirkey(21, (byte) 0);
                break;
            case 8:
                sendBuickAirkey(23, (byte) 1);
                sendBuickAirkey(23, (byte) 0);
                break;
            default:
                switch (key) {
                    case 14:
                        sendBuickAirkey(27, (byte) 1);
                        sendBuickAirkey(27, (byte) 0);
                        break;
                    case 15:
                        sendBuickAirkey(18, (byte) 1);
                        sendBuickAirkey(18, (byte) 0);
                        break;
                    case 16:
                        sendBuickAirkey(20, (byte) 1);
                        sendBuickAirkey(20, (byte) 0);
                        break;
                    case 17:
                        sendBuickAirkey(12, (byte) 1);
                        sendBuickAirkey(12, (byte) 0);
                        break;
                    case 18:
                        sendBuickAirkey(11, (byte) 1);
                        sendBuickAirkey(11, (byte) 0);
                        break;
                    case 19:
                        sendBuickAirkey(14, (byte) 1);
                        sendBuickAirkey(14, (byte) 0);
                        break;
                    case 20:
                        sendBuickAirkey(13, (byte) 1);
                        sendBuickAirkey(13, (byte) 0);
                        break;
                    case 21:
                        sendBuickAirkey(36, (byte) 1);
                        sendBuickAirkey(36, (byte) 0);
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
                    default:
                        switch (key) {
                            case 27:
                                sendBuickAirkey(33, (byte) 1);
                                sendBuickAirkey(33, (byte) 0);
                                break;
                            case 28:
                                sendBuickAirkey(41, (byte) 1);
                                sendBuickAirkey(41, (byte) 0);
                                break;
                            case 29:
                                sendBuickAirkey(40, (byte) 1);
                                sendBuickAirkey(40, (byte) 0);
                                break;
                            case 30:
                                sendBuickAirkey(39, (byte) 1);
                                sendBuickAirkey(39, (byte) 0);
                                break;
                            case 31:
                                sendBuickAirkey(38, (byte) 1);
                                sendBuickAirkey(38, (byte) 0);
                                break;
                            case 32:
                                sendBuickAirkey(47, (byte) 1);
                                sendBuickAirkey(47, (byte) 0);
                                break;
                            case 33:
                                sendBuickAirkey(46, (byte) 1);
                                sendBuickAirkey(46, (byte) 0);
                                break;
                            case 34:
                                sendBuickAirkey(32, (byte) 1);
                                sendBuickAirkey(32, (byte) 0);
                                break;
                            default:
                                switch (key) {
                                    case 42:
                                        sendBuickAirkey(28, (byte) 1);
                                        sendBuickAirkey(28, (byte) 0);
                                        break;
                                    case 43:
                                        sendBuickAirkey(26, (byte) 1);
                                        sendBuickAirkey(26, (byte) 0);
                                        break;
                                    case 44:
                                        sendBuickAirkey(73, (byte) 1);
                                        sendBuickAirkey(73, (byte) 0);
                                        break;
                                    case 45:
                                        sendBuickAirkey(76, (byte) 1);
                                        sendBuickAirkey(76, (byte) 0);
                                        break;
                                    case 46:
                                        sendBuickAirkey(69, (byte) 1);
                                        sendBuickAirkey(69, (byte) 0);
                                        break;
                                    case 47:
                                        sendBuickAirkey(27, (byte) 1);
                                        sendBuickAirkey(27, (byte) 0);
                                        break;
                                    case 48:
                                        sendBuickAirkey(29, (byte) 1);
                                        sendBuickAirkey(29, (byte) 0);
                                        break;
                                    case 49:
                                        sendBuickAirkey(42, (byte) 1);
                                        sendBuickAirkey(42, (byte) 0);
                                        break;
                                    default:
                                        switch (key) {
                                            case 100:
                                                sendBuickAirkey(44, (byte) 1);
                                                sendBuickAirkey(44, (byte) 0);
                                                break;
                                            case 101:
                                                sendBuickAirkey(45, (byte) 1);
                                                sendBuickAirkey(45, (byte) 0);
                                                break;
                                            case 102:
                                                sendBuickAirkey(42, (byte) 1);
                                                sendBuickAirkey(42, (byte) 0);
                                                break;
                                            case 103:
                                                sendBuickAirkey(42, (byte) 1);
                                                sendBuickAirkey(42, (byte) 0);
                                                break;
                                            case 104:
                                                sendBuickAirkey(43, (byte) 1);
                                                sendBuickAirkey(43, (byte) 0);
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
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
}
