package com.szchoiceway.canbus.BENZ;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class PorscheLZCan extends BaseCanNew {
    public static final byte CAN_BASIC_INFO_CMD = 1;
    public static final byte CAN_CAR_AIR_INFO_CMD = 3;
    public static final byte CAN_CAR_DOOR_INFO_CMD = 6;
    public static final byte CAN_CAR_FRONT_RADAR_INFO_CMD = 5;
    public static final byte CAN_CAR_REAR_RADAR_INFO_CMD = 4;
    public static final byte CAN_CAR_STATE_INFO_CMD = 56;
    public static final byte CAN_KEY_CMD = 2;
    public static final byte CAN_METER_INFO_CMD = 53;
    public static final byte CAN_MSG_360_INFO_CMD = 65;
    public static final byte CAN_VERSION_CMD = 127;
    public static final byte CAN_WHEEL_INFO_CMD = 10;
    private static final String TAG = "PorscheLZCan";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_REQUEST_SPEED_ENGINH_INFO_EVT = 4232;
    private static final int WHAT_REQUEST_SPEED_INFO_EVT = 4240;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static int mCurLamp;
    private boolean bSimple360Switch;
    double gpsBearOld;
    private int iLeftTempVal;
    int iOutsideTmpBK;
    public int[] iRadarArray;
    private int iRightTempVal;
    private Handler mHandler;
    private boolean mIsManualAir;
    private boolean mLeftLightOn;
    private int mOilMileOld;
    private int mOldTrack;
    private int mOutSideTempOld;
    private boolean mRightLightOn;
    private boolean mShowRearAir;
    private int mTotalMileOld;
    private int mTurnLightOld;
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_camry_low;
    }

    public PorscheLZCan(Context context) {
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
        this.mOutSideTempOld = -1;
        this.mTurnLightOld = 0;
        this.mOilMileOld = 0;
        this.mTotalMileOld = 0;
        this.mOldTrack = -1;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.PorscheLZCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    PorscheLZCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    PorscheLZCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != PorscheLZCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                PorscheLZCan.this.mHandler.removeMessages(PorscheLZCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                if (PorscheLZCan.this.bFirstPowerOn) {
                    PorscheLZCan.this.bFirstPowerOn = false;
                    PorscheLZCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    PorscheLZCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 53});
                    PorscheLZCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 127});
                    PorscheLZCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 56});
                    PorscheLZCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 6});
                    PorscheLZCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 65});
                }
            }
        };
        this.gpsBearOld = -1.0d;
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 10;
        iArr[2] = 40;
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.PorscheLZCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    PorscheLZCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.PorscheLZCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                PorscheLZCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(PorscheLZCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 2) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 10) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 53) {
                                OnHandleCanCarMeterInfoCmd(bydata);
                                return;
                            }
                            if (b == 56) {
                                OnHandleCanCarStateInfoCmd(bydata);
                                return;
                            }
                            if (b == 65) {
                                OnHandleCan360InfoCmd(bydata);
                                return;
                            }
                            if (b == 127) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 4) {
                                OnHandleCanRearRadarInfoCmd(bydata);
                            } else if (b == 5) {
                                OnHandleCanFrontRadarInfoCmd(bydata);
                            } else {
                                if (b != 6) {
                                    return;
                                }
                                OnHandleCanBasicCmd(bydata);
                            }
                        }

                        public void OnHandleCan360InfoCmd(byte[] bydata) {
                            Log.i(PorscheLZCan.TAG, "OnHandleCan360InfoCmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent(EventUtils.ZXW_ACTION_TULE_360_EVT);
                            intent.putExtra(EventUtils.ZXW_ACTION_TULE_360_EVT_DATA, bydata);
                            PorscheLZCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarStateInfoCmd(byte[] bydata) {
                            Log.i(PorscheLZCan.TAG, "OnHandleCanCarStateInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 7) {
                                return;
                            }
                            PorscheLZCan.m_stBasicInfo.iInteriorLightsOffTime = bydata[3] & 255;
                            PorscheLZCan.m_stBasicInfo.iLightsAmbient = (bydata[4] >> 4) & 15;
                            if ((bydata[4] & 8) > 0) {
                                PorscheLZCan.m_stBasicInfo.bDaytimeRunningLights = true;
                            } else {
                                PorscheLZCan.m_stBasicInfo.bDaytimeRunningLights = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                PorscheLZCan.m_stBasicInfo.bWiperRainSensor = true;
                            } else {
                                PorscheLZCan.m_stBasicInfo.bWiperRainSensor = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                PorscheLZCan.m_stBasicInfo.bRearWiper = true;
                            } else {
                                PorscheLZCan.m_stBasicInfo.bRearWiper = false;
                            }
                            if ((bydata[4] & 1) > 0) {
                                PorscheLZCan.m_stBasicInfo.bReversingOptionsLoweringMirror = true;
                            } else {
                                PorscheLZCan.m_stBasicInfo.bReversingOptionsLoweringMirror = false;
                            }
                            if ((bydata[5] & 128) > 0) {
                                PorscheLZCan.m_stBasicInfo.bDoorUnlock = true;
                            } else {
                                PorscheLZCan.m_stBasicInfo.bDoorUnlock = false;
                            }
                            PorscheLZCan.m_stBasicInfo.bDoorLock = (bydata[5] >> 5) & 3;
                            if ((bydata[5] & 16) > 0) {
                                PorscheLZCan.m_stBasicInfo.bComfortEntry = true;
                            } else {
                                PorscheLZCan.m_stBasicInfo.bComfortEntry = false;
                            }
                            if ((bydata[5] & 8) > 0) {
                                PorscheLZCan.m_stBasicInfo.bAirVentPanel = true;
                            } else {
                                PorscheLZCan.m_stBasicInfo.bAirVentPanel = false;
                            }
                            if ((4 & bydata[5]) > 0) {
                                PorscheLZCan.m_stBasicInfo.bAirAutoAirCirc = true;
                            } else {
                                PorscheLZCan.m_stBasicInfo.bAirAutoAirCirc = false;
                            }
                            PorscheLZCan.m_stBasicInfo.iAirClimateStyle = bydata[5] & 3;
                            PorscheLZCan.m_stBasicInfo.iExteriorLightsOffTime = bydata[6] & 255;
                            PorscheLZCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanCarMeterInfoCmd(byte[] bydata) {
                            boolean z;
                            Log.i(PorscheLZCan.TAG, "OnHandleCanCarMeterInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 14) {
                                return;
                            }
                            PorscheLZCan.this.iCarSpeed = bydata[4] & 255;
                            PorscheLZCan.this.byEngineSpeedH = (byte) (bydata[7] & 255);
                            PorscheLZCan.this.byEngineSpeedL = (byte) (bydata[8] & 255);
                            int i = 0;
                            byte[] bArr = {(byte) PorscheLZCan.this.iCarSpeed, PorscheLZCan.this.byEngineSpeedH, PorscheLZCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            PorscheLZCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            PorscheLZCan.m_stBasicInfo.iOilMile = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                            PorscheLZCan.m_stBasicInfo.iTotalMile = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ((bydata[10] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bydata[11] << 16) & 16711680) | (bydata[13] & 255);
                            if (PorscheLZCan.this.mOilMileOld != PorscheLZCan.m_stBasicInfo.iOilMile) {
                                PorscheLZCan.this.mOilMileOld = PorscheLZCan.m_stBasicInfo.iOilMile;
                                z = true;
                            } else {
                                z = false;
                            }
                            if (PorscheLZCan.this.mTotalMileOld != PorscheLZCan.m_stBasicInfo.iTotalMile) {
                                PorscheLZCan.this.mTotalMileOld = PorscheLZCan.m_stBasicInfo.iTotalMile;
                                z = true;
                            }
                            if (z) {
                                BaseCanNew.sendBroadcastCanDataExtra(PorscheLZCan.this.mContext, "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", null, 0);
                            }
                            PorscheLZCan.this.mCarAirState.m_OutSideTemp = bydata[9] & 255;
                            if (PorscheLZCan.this.mOutSideTempOld != PorscheLZCan.this.mCarAirState.m_OutSideTemp) {
                                PorscheLZCan.this.mOutSideTempOld = PorscheLZCan.this.mCarAirState.m_OutSideTemp;
                                String strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), String.format(Locale.US, "%.1f", Float.valueOf((PorscheLZCan.this.mCarAirState.m_OutSideTemp * 0.5f) - 40.0f)) + "℃", PorscheLZCan.this.mbTmpUnitC);
                                Intent intent2 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent2.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                PorscheLZCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                            if ((bydata[3] & 32) > 0) {
                                Log.i(PorscheLZCan.TAG, "TurnLight Right On: ");
                                i = 128;
                            } else {
                                Log.i(PorscheLZCan.TAG, "TurnLight Right Off: ");
                            }
                            if ((bydata[3] & 16) > 0) {
                                Log.i(PorscheLZCan.TAG, "TurnLight Left On: ");
                                i |= 64;
                            } else {
                                Log.i(PorscheLZCan.TAG, "TurnLight Left Off: ");
                            }
                            if (PorscheLZCan.this.mTurnLightOld != i) {
                                PorscheLZCan.this.mTurnLightOld = i;
                                Intent intent3 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent3.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                                PorscheLZCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanBasicCmd(byte[] bydata) {
                            Log.i(PorscheLZCan.TAG, "OnHandleCanBasicCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 4) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2);
                            }
                            if ((bydata[3] & 8) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3);
                            }
                            if ((bydata[3] & 16) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5);
                            }
                            if ((bydata[3] & 32) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4);
                            }
                            if ((bydata[3] & 64) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7);
                            }
                            if ((bydata[3] & 128) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                PorscheLZCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanRearRadarInfoCmd(byte[] bydata) {
                            Log.i(PorscheLZCan.TAG, "OnHandleCanRearRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0 || b > 4) {
                                    BaseCanNew.m_stBackRadarInfo[i] = -96;
                                } else {
                                    BaseCanNew.m_stBackRadarInfo[i] = (byte) PorscheLZCan.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(PorscheLZCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(PorscheLZCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            int i = BaseCanNew.m_iWheelTrackData & 2047;
                            if (i > 480) {
                                i = 480;
                            }
                            if ((bydata[3] & 1) > 0) {
                                iBIT_ON = BaseCanNew.BIT_ON(i / 12, 7);
                            } else {
                                iBIT_ON = i / 12;
                            }
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    BaseCanNew.sendBroadcastCanDataExtra(PorscheLZCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(PorscheLZCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0 || b > 4) {
                                    BaseCanNew.m_stHeadRadarInfo[i] = -96;
                                } else {
                                    BaseCanNew.m_stHeadRadarInfo[i] = (byte) PorscheLZCan.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(PorscheLZCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(PorscheLZCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(PorscheLZCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 59;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 11) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 13) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 16) {
                                            BaseCanNew.g_byKeyVal = 85;
                                        } else if (BaseCanNew.iCanCar_button == 24) {
                                            BaseCanNew.g_byKeyVal = 1;
                                        } else if (BaseCanNew.iCanCar_button == 25) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 28) {
                                            BaseCanNew.g_byKeyVal = 9;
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
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (bydata[4] >= 1) {
                                int i = bydata[3] & 255;
                                Log.i(PorscheLZCan.TAG, "iButton == " + BaseCanNew.iCanCar_button);
                                if (i == 17) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 18;
                                } else if (i == 18) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 19;
                                } else if (i == 19) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 2;
                                } else if (i == 20) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 3;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(PorscheLZCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                PorscheLZCan.this.sendBroadcastCanKeyExtra(PorscheLZCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(PorscheLZCan.TAG, "strCanVer: " + str);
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
    public void SendRadioInfo(int mode) {
        if (mApp == null || mApp.getEvtService() == null || mode != 1) {
            return;
        }
        try {
            byte[] bArr = {-64, 5, 0, 0, 0, 0, 0};
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            bArr[2] = 1;
            if (radioBand <= 2) {
                if (radioBand == 2) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = (byte) (radioBand + 1);
                }
                bArr[4] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[6] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            } else {
                bArr[3] = 16;
                bArr[4] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[6] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            }
            SendCmdLstToCanbus(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendMediaInfoToCan() {
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            int validMode = mApp.getEvtService().getValidMode();
            if (validMode == 11 || validMode == 10) {
                int validCurTrack = mApp.getEvtService().getValidCurTrack() + 1;
                mApp.getEvtService().getValidTotTrack();
                getSecFromPosition(mApp.getEvtService().getValidCurTime());
                getMinFromPosition(mApp.getEvtService().getValidCurTime());
                getHourFromPosition(mApp.getEvtService().getValidCurTime());
                byte[] bArr = {-64, 5, 0, 0, 0, 0, 0};
                bArr[2] = 8;
                bArr[3] = (byte) (((byte) validCurTrack) & 255);
                if (this.mOldTrack != validCurTrack) {
                    this.mOldTrack = validCurTrack;
                    SendCmdLstToCanbus(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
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
        byte[] bArr = {-64, 5, 0, 0, 0, 0, 0};
        if (iMode == 1) {
            bArr[2] = 1;
        } else if (iMode == 40) {
            bArr[2] = 7;
        } else if (iMode == 6 || iMode == 7) {
            bArr[2] = 12;
        } else if (iMode == 10 || iMode == 11) {
            bArr[2] = 8;
        } else {
            bArr[2] = 12;
        }
        SendCmdLstToCanbus(bArr);
        SendRadioInfo(iMode);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void onHandleGpsEvent(double gpsBear) {
        if (this.gpsBearOld != gpsBear) {
            this.gpsBearOld = gpsBear;
            byte[] bArr = {-58, 2, 16, 0};
            if (gpsBear == 0.0d || gpsBear == 360.0d) {
                bArr[3] = 1;
            } else if (gpsBear > 0.0d && gpsBear < 90.0d) {
                bArr[3] = 2;
            } else if (gpsBear == 90.0d) {
                bArr[3] = 3;
            } else if (gpsBear > 90.0d && gpsBear < 180.0d) {
                bArr[3] = 4;
            } else if (gpsBear == 180.0d) {
                bArr[3] = 5;
            } else if (gpsBear > 180.0d && gpsBear < 270.0d) {
                bArr[3] = 6;
            } else if (gpsBear == 270.0d) {
                bArr[3] = 7;
            } else if (gpsBear <= 270.0d || gpsBear >= 360.0d) {
                bArr[3] = 0;
            } else {
                bArr[3] = 8;
            }
            SendCmdLstToCanbus(bArr);
        }
    }
}
