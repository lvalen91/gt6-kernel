package com.szchoiceway.canbus.Keleos;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class RenaultHiworldCan extends BaseCanNew {
    public static final byte CAN_BASIC_INFO_CMD = 18;
    public static final byte CAN_CAR_AIR_INFO_CMD = 49;
    public static final byte CAN_CAR_AMP_INFO_CMD = 62;
    public static final byte CAN_CAR_ERA_GLONASS_CMD_XP = -107;
    public static final byte CAN_CAR_GYRO_INFO_CMD = 19;
    public static final byte CAN_CAR_LANG_CMD_XP = 51;
    public static final byte CAN_CAR_PANEL_INFO_CMD = 33;
    public static final byte CAN_CAR_REAR_RADAR_INFO_CMD = 65;
    public static final byte CAN_CAR_SET_INFO_CMD_SUBURU_XP = 64;
    public static final byte CAN_CAR_STATE_INFO_CMD = 97;
    public static final byte CAN_CAR_TRIP_INFO_CMD = 20;
    public static final byte CAN_KEY_CMD = 17;
    public static final byte CAN_VERSION_CMD = -16;
    private static final String TAG = "RenaultHiworldCan";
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
    private String sOutsideTempBk;
    private static byte[] mAirDataold = new byte[10];
    private static byte[] mAirData = new byte[10];
    private static byte[] mSeatData = new byte[14];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendCmdLstToCanbus(byte[] czData) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_camry_low;
    }

    public RenaultHiworldCan(Context context) {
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
        this.sOutsideTempBk = "";
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Keleos.RenaultHiworldCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    RenaultHiworldCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    RenaultHiworldCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i == RenaultHiworldCan.WHAT_SEND_CAN_SYS_TIME_EVT && RenaultHiworldCan.this.bFirstPowerOn) {
                    RenaultHiworldCan.this.bFirstPowerOn = false;
                    byte[] bArr = {36, 22, 49};
                    if (RenaultHiworldCan.this.mCarYear == 1) {
                        bArr[1] = 20;
                    } else {
                        bArr[1] = 22;
                    }
                    RenaultHiworldCan.this.sendHiworldCanData(bArr);
                }
            }
        };
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 110;
        iArr[2] = 60;
        iArr[3] = 40;
        iArr[4] = 10;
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Keleos.RenaultHiworldCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    RenaultHiworldCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Keleos.RenaultHiworldCan.2.1
                        byte keyData = 0;
                        private long mCurTick = 0;

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                RenaultHiworldCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(RenaultHiworldCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -107) {
                                OnHandleEra_GlonassXPCmd(bydata);
                                return;
                            }
                            if (b == -16) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 33) {
                                OnHandleCanPanelCmd(bydata);
                                return;
                            }
                            if (b == 49) {
                                OnHandleCanAirCmd(bydata);
                                return;
                            }
                            if (b == 51) {
                                OnHandleCarLangXPCmd(bydata);
                                return;
                            }
                            if (b == 62) {
                                OnHandleCarAmpInfoXPCmd(bydata);
                                return;
                            }
                            if (b == 97) {
                                OnHandleCanCarStateInfoCmd(bydata);
                                return;
                            }
                            if (b == 64) {
                                OnHandleCarSetSuburuXPCmd(bydata);
                                return;
                            }
                            if (b != 65) {
                                switch (b) {
                                    case 17:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 18:
                                        OnHandleCanBasicCmd(bydata);
                                        break;
                                    case 19:
                                        OnHandleCanGyroInfoCmd(bydata);
                                        break;
                                    case 20:
                                        OnHandleCanTripInfoCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanRearRadarInfoCmd(bydata);
                        }

                        public void OnHandleEra_GlonassXPCmd(byte[] bydata) {
                            Log.i(RenaultHiworldCan.TAG, "OnHandleEra_GlonassXPCmd: " + EventUtils.bytesToHexString(bydata));
                            RenaultHiworldCan.m_stBasicInfo.iERA_GLONASS = bydata[3] & 255;
                            RenaultHiworldCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCarSetSuburuXPCmd(byte[] bydata) {
                            Log.i(RenaultHiworldCan.TAG, "OnHandleCarSetSuburuXPCmd: " + EventUtils.bytesToHexString(bydata));
                            RenaultHiworldCan.m_stBasicInfo.iInteriorLight = (bydata[3] >> 6) & 3;
                            if ((bydata[3] & 32) > 0) {
                                RenaultHiworldCan.m_stBasicInfo.bDefogger = true;
                            } else {
                                RenaultHiworldCan.m_stBasicInfo.bDefogger = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                RenaultHiworldCan.m_stBasicInfo.bOneTouchLaneChanger = true;
                            } else {
                                RenaultHiworldCan.m_stBasicInfo.bOneTouchLaneChanger = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                RenaultHiworldCan.m_stBasicInfo.bHazardWarningFlasher = true;
                            } else {
                                RenaultHiworldCan.m_stBasicInfo.bHazardWarningFlasher = false;
                            }
                            RenaultHiworldCan.m_stBasicInfo.iSecurityReLocking = bydata[3] & 7;
                            RenaultHiworldCan.m_stBasicInfo.iAutoDoorLock = (bydata[4] >> 6) & 3;
                            RenaultHiworldCan.m_stBasicInfo.iAutoDoorUnlock = 3 & (bydata[4] >> 4);
                            if ((bydata[4] & 1) > 0) {
                                RenaultHiworldCan.m_stBasicInfo.bSteeringWheelType = true;
                            } else {
                                RenaultHiworldCan.m_stBasicInfo.bSteeringWheelType = false;
                            }
                            RenaultHiworldCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCarLangXPCmd(byte[] bydata) {
                            Log.i(RenaultHiworldCan.TAG, "OnHandleCarLangXPCmd: " + EventUtils.bytesToHexString(bydata));
                            RenaultHiworldCan.m_stBasicInfo.byLanSet = (byte) (bydata[3] & 255);
                            RenaultHiworldCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCarAmpInfoXPCmd(byte[] bydata) {
                            Log.i(RenaultHiworldCan.TAG, "OnHandleCarAmpInfoXPCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 2) > 0) {
                                RenaultHiworldCan.m_stBasicInfo.bOriginalCarAmp = true;
                            } else {
                                RenaultHiworldCan.m_stBasicInfo.bOriginalCarAmp = false;
                            }
                            RenaultHiworldCan.m_stBasicInfo.byAMPPwrOnoff = bydata[3] & 1;
                            RenaultHiworldCan.m_stBasicInfo.iMainVol = bydata[4] & 255;
                            RenaultHiworldCan.m_stBasicInfo.iFADVol = bydata[5] & 255;
                            RenaultHiworldCan.m_stBasicInfo.iBALVol = bydata[6] & 255;
                            RenaultHiworldCan.m_stBasicInfo.iBassVol = bydata[7] & 255;
                            RenaultHiworldCan.m_stBasicInfo.iTrebleVol = bydata[8] & 255;
                            RenaultHiworldCan.m_stBasicInfo.iMiddleVol = bydata[9] & 255;
                            RenaultHiworldCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanCarStateInfoCmd(byte[] bydata) {
                            Log.i(RenaultHiworldCan.TAG, "OnHandleCanCarStateInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 13) {
                                return;
                            }
                            RenaultHiworldCan.m_stBasicInfo.iAmbientColor = (bydata[2] >> 5) & 7;
                            RenaultHiworldCan.m_stBasicInfo.iAmbientIntensity = bydata[2] & 31;
                            if ((bydata[3] & 128) > 0) {
                                RenaultHiworldCan.m_stBasicInfo.bAmbientMeter = true;
                            } else {
                                RenaultHiworldCan.m_stBasicInfo.bAmbientMeter = false;
                            }
                            RenaultHiworldCan.m_stBasicInfo.bAmbientFront = (bydata[3] & 64) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bAmbientRear = (bydata[3] & 32) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bAmbientSwitch = (bydata[3] & 16) > 0;
                            RenaultHiworldCan.m_stBasicInfo.iMulti_Sense = (bydata[4] >> 5) & 7;
                            RenaultHiworldCan.m_stBasicInfo.iDisplayStyle = (bydata[4] >> 3) & 3;
                            RenaultHiworldCan.m_stBasicInfo.iSteering = bydata[4] & 7;
                            RenaultHiworldCan.m_stBasicInfo.iPowerTrain = (bydata[5] >> 5) & 7;
                            RenaultHiworldCan.m_stBasicInfo.iClimate = (bydata[5] >> 2) & 7;
                            RenaultHiworldCan.m_stBasicInfo.bInternalWelcomeSound = (bydata[8] & 64) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bDrivingAutoDoorLock = (bydata[8] & 32) > 0;
                            RenaultHiworldCan.m_stBasicInfo.iAlertVolume = (bydata[8] >> 2) & 3;
                            RenaultHiworldCan.m_stBasicInfo.bExternalWelcomeHw = (bydata[8] & 2) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bAutoInteriorLights = (bydata[8] & 1) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bParkingSoundSwitch = (bydata[10] & 128) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bParkingSoundType = (bydata[10] >> 5) & 3;
                            RenaultHiworldCan.m_stBasicInfo.iParkingVolume = bydata[10] & 31;
                            RenaultHiworldCan.m_stBasicInfo.bRearParkingSensor = (bydata[11] & 128) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bRearViewSwitch = (bydata[11] & 64) > 0;
                            RenaultHiworldCan.m_stBasicInfo.iVibrationIntensity = (bydata[11] >> 4) & 3;
                            RenaultHiworldCan.m_stBasicInfo.iWarningHw = (bydata[11] >> 2) & 3;
                            RenaultHiworldCan.m_stBasicInfo.bActiveBrakingHw = (bydata[11] & 2) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bDistanceAhead = (bydata[11] & 1) > 0;
                            RenaultHiworldCan.m_stBasicInfo.iTurnLightVolume = 3 & (bydata[12] >> 6);
                            RenaultHiworldCan.m_stBasicInfo.bKeylessLock_Unlock = (bydata[12] & 32) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bUnlock_LockedCar = (bydata[12] & 16) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bMuteMode = (bydata[12] & 8) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bAutoLockLeaving = (bydata[12] & 4) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bOpenRearWiper = (2 & bydata[12]) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bFrontWiperAuto = (bydata[12] & 1) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bFRWiperDelayStop = (bydata[13] & 128) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bAutoFoldingExteriorMirrors = (bydata[13] & 64) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bAutoAirCirculation = (bydata[13] & 32) > 0;
                            RenaultHiworldCan.m_stBasicInfo.bFreshCycle = (bydata[13] & 16) > 0;
                            RenaultHiworldCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanRearRadarInfoCmd(byte[] bydata) {
                            Log.i(RenaultHiworldCan.TAG, "OnHandleCanRearRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 2];
                                if (b == 0 || b > 4) {
                                    BaseCanNew.m_stBackRadarInfo[i] = -96;
                                } else {
                                    BaseCanNew.m_stBackRadarInfo[i] = (byte) RenaultHiworldCan.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(RenaultHiworldCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanTripInfoCmd(byte[] bydata) {
                            Log.i(RenaultHiworldCan.TAG, "OnHandleCanTripInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 15) {
                                return;
                            }
                            RenaultHiworldCan.m_stBasicInfo.iAverageFuel = ((bydata[2] & 255) * 256) + (bydata[3] & 255);
                            RenaultHiworldCan.m_stBasicInfo.iTripInfo1AverageSpeed = ((bydata[4] & 255) * 256) + (bydata[5] & 255);
                            RenaultHiworldCan.m_stBasicInfo.iTripInfo1Accumulatedmileage = ((bydata[6] << 16) & 16711680) | ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            RenaultHiworldCan.m_stBasicInfo.iTripTimeM = bydata[9] & 255;
                            RenaultHiworldCan.m_stBasicInfo.iTripTimeH = ((bydata[10] & 255) * 256) + (bydata[11] & 255);
                            RenaultHiworldCan.m_stBasicInfo.iTotalFuel = ((bydata[12] & 255) * 256) + (bydata[13] & 255);
                            RenaultHiworldCan.m_stBasicInfo.iNoConsumptionMileage = ((bydata[14] & 255) * 256) + (bydata[15] & 255);
                            RenaultHiworldCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanGyroInfoCmd(byte[] bydata) {
                            Log.i(RenaultHiworldCan.TAG, "OnHandleCanGyroInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 11) {
                                return;
                            }
                            RenaultHiworldCan.m_stBasicInfo.iLRAngle = bydata[10] & 255;
                            RenaultHiworldCan.m_stBasicInfo.iFRAngle = bydata[11] & 255;
                            RenaultHiworldCan.this.notifyToRefreshConsole();
                        }

                        /* JADX WARN: Code duplicated, block: B:106:0x0254  */
                        /* JADX WARN: Code duplicated, block: B:108:0x025f  */
                        /* JADX WARN: Code duplicated, block: B:110:0x0265  */
                        /* JADX WARN: Code duplicated, block: B:79:0x0180  */
                        /* JADX WARN: Code duplicated, block: B:81:0x018b  */
                        /* JADX WARN: Code duplicated, block: B:83:0x0191  */
                        /* JADX WARN: Code duplicated, block: B:91:0x01d6  */
                        /* JADX WARN: Code duplicated, block: B:93:0x01e1  */
                        /* JADX WARN: Code duplicated, block: B:95:0x01e9  */
                        public void OnHandleCanPanelCmd(byte[] bydata) {
                            Log.i(RenaultHiworldCan.TAG, "OnHandleCanPanelCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 3) {
                                return;
                            }
                            if ((bydata[3] & 255) == 1) {
                                this.keyData = bydata[2];
                            }
                            if (this.keyData == bydata[2]) {
                                byte b = bydata[2];
                                if (b == 4) {
                                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                        BaseCanNew.g_byKeyVal = 9;
                                        if (BaseCanNew.mApp != null) {
                                            RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                        }
                                        this.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                } else if (b != 6) {
                                    if (b != 9) {
                                        if (b == 18) {
                                            if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                                                BaseCanNew.g_byKeyVal = 20;
                                                if (BaseCanNew.mApp != null) {
                                                    RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                }
                                                this.mCurTick = SystemClock.elapsedRealtime();
                                            }
                                        } else if (b != 37) {
                                            if (b == 43 || b == 49) {
                                                if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                                    BaseCanNew.g_byKeyVal = 9;
                                                    if (BaseCanNew.mApp != null) {
                                                        RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                    }
                                                    this.mCurTick = SystemClock.elapsedRealtime();
                                                }
                                            } else if (b != 55) {
                                                if (b == 57) {
                                                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                                        BaseCanNew.g_byKeyVal = 9;
                                                        if (BaseCanNew.mApp != null) {
                                                            RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                        }
                                                        this.mCurTick = SystemClock.elapsedRealtime();
                                                    }
                                                } else if (b == 84 || b == 32 || b == 33) {
                                                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                                        BaseCanNew.g_byKeyVal = 55;
                                                        if (BaseCanNew.mApp != null) {
                                                            RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                        }
                                                        this.mCurTick = SystemClock.elapsedRealtime();
                                                    }
                                                } else if (b != 69) {
                                                    if (b != 70) {
                                                        if (b != 91 && b != 92) {
                                                            switch (b) {
                                                                case 22:
                                                                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                                                        BaseCanNew.g_byKeyVal = 16;
                                                                        if (BaseCanNew.mApp != null) {
                                                                            RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                                        }
                                                                        this.mCurTick = SystemClock.elapsedRealtime();
                                                                    }
                                                                    break;
                                                                case 23:
                                                                case 25:
                                                                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                                                        BaseCanNew.g_byKeyVal = 3;
                                                                        if (BaseCanNew.mApp != null) {
                                                                            RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                                        }
                                                                        this.mCurTick = SystemClock.elapsedRealtime();
                                                                    }
                                                                    break;
                                                                case 24:
                                                                case 26:
                                                                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                                                        BaseCanNew.g_byKeyVal = 2;
                                                                        if (BaseCanNew.mApp != null) {
                                                                            RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                                        }
                                                                        this.mCurTick = SystemClock.elapsedRealtime();
                                                                    }
                                                                    break;
                                                            }
                                                        } else if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                                            BaseCanNew.g_byKeyVal = 9;
                                                            if (BaseCanNew.mApp != null) {
                                                                RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                            }
                                                            this.mCurTick = SystemClock.elapsedRealtime();
                                                        }
                                                    } else if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                                                        BaseCanNew.g_byKeyVal = 19;
                                                        if (BaseCanNew.mApp != null) {
                                                            RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                        }
                                                        this.mCurTick = SystemClock.elapsedRealtime();
                                                    }
                                                } else if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                                                    BaseCanNew.g_byKeyVal = 18;
                                                    if (BaseCanNew.mApp != null) {
                                                        RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                    }
                                                    this.mCurTick = SystemClock.elapsedRealtime();
                                                }
                                            } else if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                                                BaseCanNew.g_byKeyVal = 20;
                                                if (BaseCanNew.mApp != null) {
                                                    RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                }
                                                this.mCurTick = SystemClock.elapsedRealtime();
                                            }
                                        } else if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                            BaseCanNew.g_byKeyVal = 29;
                                            if (BaseCanNew.mApp != null) {
                                                RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                            }
                                            this.mCurTick = SystemClock.elapsedRealtime();
                                        }
                                    } else if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                        BaseCanNew.g_byKeyVal = 17;
                                        if (BaseCanNew.mApp != null) {
                                            RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                        }
                                        this.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                } else if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                    BaseCanNew.g_byKeyVal = 85;
                                    RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                    this.mCurTick = SystemClock.elapsedRealtime();
                                }
                            }
                            if ((bydata[3] & 255) == 0) {
                                this.keyData = (byte) 0;
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            byte b;
                            Log.i(RenaultHiworldCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 10) {
                                return;
                            }
                            if ((bydata[5] & 255) == 1) {
                                this.keyData = bydata[4];
                            }
                            if (this.keyData == bydata[4]) {
                                byte b2 = bydata[4];
                                if (b2 != 13) {
                                    if (b2 != 14) {
                                        if (b2 != 16) {
                                            if (b2 != 17) {
                                                if (b2 != 24) {
                                                    switch (b2) {
                                                        case 1:
                                                            if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                                                                BaseCanNew.g_byKeyVal = 18;
                                                                if (BaseCanNew.mApp != null) {
                                                                    RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                                }
                                                                this.mCurTick = SystemClock.elapsedRealtime();
                                                            }
                                                            break;
                                                        case 2:
                                                            if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                                                                BaseCanNew.g_byKeyVal = 19;
                                                                if (BaseCanNew.mApp != null) {
                                                                    RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                                }
                                                                this.mCurTick = SystemClock.elapsedRealtime();
                                                            }
                                                            break;
                                                        case 3:
                                                            if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                                                BaseCanNew.g_byKeyVal = 17;
                                                                if (BaseCanNew.mApp != null) {
                                                                    RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                                }
                                                                this.mCurTick = SystemClock.elapsedRealtime();
                                                            }
                                                            break;
                                                        case 4:
                                                            if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                                                BaseCanNew.g_byKeyVal = 16;
                                                                if (BaseCanNew.mApp != null) {
                                                                    RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                                }
                                                                this.mCurTick = SystemClock.elapsedRealtime();
                                                            }
                                                            break;
                                                        case 5:
                                                            if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                                                                try {
                                                                    if (BaseCanNew.mApp.getEvtService().GetBTStatus() <= 3 || BaseCanNew.mApp.getEvtService().GetBTStatus() <= 5) {
                                                                        BaseCanNew.g_byKeyVal = 23;
                                                                    } else {
                                                                        BaseCanNew.g_byKeyVal = 22;
                                                                    }
                                                                    if (BaseCanNew.mApp != null) {
                                                                        RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                                    }
                                                                } catch (RemoteException e) {
                                                                    e.printStackTrace();
                                                                }
                                                                this.mCurTick = SystemClock.elapsedRealtime();
                                                            }
                                                            break;
                                                        case 6:
                                                            if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                                                                BaseCanNew.g_byKeyVal = 22;
                                                                if (BaseCanNew.mApp != null) {
                                                                    RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                                }
                                                                this.mCurTick = SystemClock.elapsedRealtime();
                                                            }
                                                            break;
                                                        case 7:
                                                            if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                                                                BaseCanNew.g_byKeyVal = 116;
                                                                if (BaseCanNew.mApp != null) {
                                                                    RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                                }
                                                                this.mCurTick = SystemClock.elapsedRealtime();
                                                            }
                                                            break;
                                                        case 8:
                                                            if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                                                BaseCanNew.g_byKeyVal = 2;
                                                                if (BaseCanNew.mApp != null) {
                                                                    RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                                }
                                                                this.mCurTick = SystemClock.elapsedRealtime();
                                                            }
                                                            break;
                                                        case 9:
                                                            if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                                                BaseCanNew.g_byKeyVal = 3;
                                                                if (BaseCanNew.mApp != null) {
                                                                    RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                                }
                                                                this.mCurTick = SystemClock.elapsedRealtime();
                                                            }
                                                            break;
                                                    }
                                                } else if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                                    BaseCanNew.g_byKeyVal = 116;
                                                    if (BaseCanNew.mApp != null) {
                                                        RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                    }
                                                    this.mCurTick = SystemClock.elapsedRealtime();
                                                }
                                            } else if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                                BaseCanNew.g_byKeyVal = 16;
                                                if (BaseCanNew.mApp != null) {
                                                    RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                }
                                                this.mCurTick = SystemClock.elapsedRealtime();
                                            }
                                        } else if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                            try {
                                                if (BaseCanNew.mApp.getEvtService().GetBTStatus() <= 3) {
                                                    BaseCanNew.g_byKeyVal = 16;
                                                } else if (BaseCanNew.mApp.getEvtService().GetBTStatus() <= 5) {
                                                    BaseCanNew.g_byKeyVal = 23;
                                                } else {
                                                    BaseCanNew.g_byKeyVal = 22;
                                                }
                                                if (BaseCanNew.mApp != null) {
                                                    RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                                }
                                            } catch (RemoteException e2) {
                                                e2.printStackTrace();
                                            }
                                            if (BaseCanNew.mApp != null) {
                                                RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                            }
                                            this.mCurTick = SystemClock.elapsedRealtime();
                                        }
                                    } else if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                        BaseCanNew.g_byKeyVal = 2;
                                        if (BaseCanNew.mApp != null) {
                                            RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                        }
                                        this.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                } else if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                    BaseCanNew.g_byKeyVal = 3;
                                    if (BaseCanNew.mApp != null) {
                                        RenaultHiworldCan.this.sendBroadcastCanKeyExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                    }
                                    this.mCurTick = SystemClock.elapsedRealtime();
                                }
                            }
                            if ((bydata[5] & 255) == 0) {
                                this.keyData = (byte) 0;
                            }
                            int i = (int) (((double) (((bydata[8] & 127) << 8) | (bydata[9] & 255 & SupportMenu.USER_MASK))) * 0.1d);
                            Log.i(RenaultHiworldCan.TAG, "usWheel = " + i);
                            if ((bydata[8] & 128) > 0) {
                                b = (byte) (((byte) (i / 14)) | 128);
                            } else {
                                b = (byte) (i / 14);
                            }
                            int i2 = b & 255;
                            Log.i(RenaultHiworldCan.TAG, "wheel = " + i2);
                            try {
                                if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null || !BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    return;
                                }
                                BaseCanNew.sendBroadcastCanDataExtra(RenaultHiworldCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", i2);
                            } catch (RemoteException e3) {
                                e3.printStackTrace();
                            }
                        }

                        public void OnHandleCanBasicCmd(byte[] byData) {
                            Log.i(RenaultHiworldCan.TAG, "OnHandleCanBasicCmd: " + EventUtils.bytesToHexString(byData));
                            if (byData.length < 10) {
                                return;
                            }
                            if ((byData[4] & 4) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2) & 255);
                            }
                            if ((byData[4] & 8) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if ((byData[4] & 16) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if ((byData[4] & 32) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if ((byData[4] & 64) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if ((byData[4] & 128) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                RenaultHiworldCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(RenaultHiworldCan.TAG, "OnHandleCanAirCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 13) {
                                return;
                            }
                            boolean z = false;
                            if ((bydata[2] & 64) > 0) {
                                RenaultHiworldCan.this.mCarAirState.bAirOn = true;
                            } else {
                                RenaultHiworldCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[2] & 3) == 1) {
                                RenaultHiworldCan.this.mCarAirState.bAcOn = true;
                            } else {
                                RenaultHiworldCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[2] & 8) > 0) {
                                RenaultHiworldCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                RenaultHiworldCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[2] & 4) > 0) {
                                RenaultHiworldCan.this.mCarAirState.bDualOn = true;
                            } else {
                                RenaultHiworldCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                RenaultHiworldCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                RenaultHiworldCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                RenaultHiworldCan.this.mCarAirState.bAQSInCircle = true;
                            } else {
                                RenaultHiworldCan.this.mCarAirState.bAQSInCircle = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                RenaultHiworldCan.this.mCarAirState.bRearOn = true;
                            } else {
                                RenaultHiworldCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                RenaultHiworldCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                RenaultHiworldCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[5] & 2) > 0) {
                                RenaultHiworldCan.this.mCarAirState.bAjustAirFast = true;
                            } else {
                                RenaultHiworldCan.this.mCarAirState.bAjustAirFast = false;
                            }
                            if ((bydata[5] & 1) > 0) {
                                RenaultHiworldCan.this.mCarAirState.bAjustAirSoft = true;
                            } else {
                                RenaultHiworldCan.this.mCarAirState.bAjustAirSoft = false;
                            }
                            RenaultHiworldCan.this.mCarAirState.bFunDirectHead = false;
                            RenaultHiworldCan.this.mCarAirState.bFunDirectLevel = false;
                            RenaultHiworldCan.this.mCarAirState.bFunDirectFoot = false;
                            RenaultHiworldCan.this.mCarAirState.bFanDirection = false;
                            byte b = bydata[6];
                            if (b != 1) {
                                if (b != 2) {
                                    if (b != 3) {
                                        if (b != 5) {
                                            if (b == 6) {
                                                RenaultHiworldCan.this.mCarAirState.bFunDirectLevel = true;
                                            } else {
                                                switch (b) {
                                                    case 11:
                                                        RenaultHiworldCan.this.mCarAirState.bFunDirectHead = true;
                                                        break;
                                                    case 12:
                                                        RenaultHiworldCan.this.mCarAirState.bFunDirectHead = true;
                                                        RenaultHiworldCan.this.mCarAirState.bFunDirectFoot = true;
                                                        break;
                                                    case 13:
                                                        RenaultHiworldCan.this.mCarAirState.bFunDirectHead = true;
                                                        RenaultHiworldCan.this.mCarAirState.bFunDirectLevel = true;
                                                        break;
                                                    case 14:
                                                        RenaultHiworldCan.this.mCarAirState.bFunDirectHead = true;
                                                        RenaultHiworldCan.this.mCarAirState.bFunDirectLevel = true;
                                                        RenaultHiworldCan.this.mCarAirState.bFunDirectFoot = true;
                                                        break;
                                                }
                                            }
                                        } else {
                                            RenaultHiworldCan.this.mCarAirState.bFunDirectLevel = true;
                                            RenaultHiworldCan.this.mCarAirState.bFunDirectFoot = true;
                                        }
                                    } else {
                                        RenaultHiworldCan.this.mCarAirState.bFunDirectFoot = true;
                                    }
                                } else {
                                    RenaultHiworldCan.this.mCarAirState.bMaxFrontOn = true;
                                }
                            } else {
                                RenaultHiworldCan.this.mCarAirState.bFanDirection = true;
                            }
                            RenaultHiworldCan.this.mCarAirState.byFunStrength = bydata[7] & 15;
                            RenaultHiworldCan.this.mCarAirState.byMaxFunStrengthStall = 8;
                            setAirTemp(bydata[8] & 255, bydata[9] & 255);
                            int i = bydata[13] & 255;
                            String strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), ((((double) i) * 0.5d) - 40.0d) + "℃", RenaultHiworldCan.this.mbTmpUnitC);
                            if (!strLoadTempText.equals(RenaultHiworldCan.this.sOutsideTempBk)) {
                                RenaultHiworldCan.this.sOutsideTempBk = strLoadTempText;
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                                RenaultHiworldCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            boolean z2 = false;
                            for (int i2 = 0; i2 < 10; i2++) {
                                if (bydata[i2] != RenaultHiworldCan.mAirDataold[i2]) {
                                    z2 = true;
                                }
                                RenaultHiworldCan.mAirDataold[i2] = bydata[i2];
                            }
                            if (BaseCanNew.bFirstRecAir) {
                                BaseCanNew.bFirstRecAir = false;
                                RenaultHiworldCan.this.mBaseHandler.sendEmptyMessage(4096);
                            } else {
                                z = z2;
                            }
                            if (z) {
                                RenaultHiworldCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void setAirTemp(int iLeft, int iRight) {
                            String string;
                            String string2;
                            if (iLeft == 254) {
                                string = RenaultHiworldCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string = iLeft != 255 ? (iLeft * 0.5f) + "°C" : RenaultHiworldCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            String strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string, RenaultHiworldCan.this.mbTmpUnitC);
                            if (!RenaultHiworldCan.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            RenaultHiworldCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            if (iRight == 254) {
                                string2 = RenaultHiworldCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = iRight != 255 ? (iRight * 0.5f) + "°C" : RenaultHiworldCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            RenaultHiworldCan.this.mCarAirState.m_byRighTemp = RenaultHiworldCan.this.mCarAirState.bAirOn ? EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string2, RenaultHiworldCan.this.mbTmpUnitC) : "";
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 2, bydata.length - 3);
                            Log.i(RenaultHiworldCan.TAG, "strCanVer: " + str);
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
        switch (key) {
            case 1:
                sendAirKeyToMcu((byte) 29);
                break;
            case 2:
                sendAirKeyToMcu((byte) 28);
                break;
            case 3:
                sendAirKeyToMcu((byte) 31);
                break;
            case 4:
                sendAirKeyToMcu((byte) 30);
                break;
            case 5:
                sendAirKeyToMcu((byte) 33);
                break;
            case 6:
                sendAirKeyToMcu((byte) 32);
                break;
            case 7:
                sendAirKeyToMcu((byte) 20);
                break;
            case 8:
                sendAirKeyToMcu((byte) 17);
                break;
            case 10:
                sendAirKeyToMcu((byte) 23);
                break;
            case 12:
                sendAirKeyToMcu((byte) 19);
                break;
            case 15:
                sendAirKeyToMcu((byte) 21);
                break;
            case 16:
                sendAirKeyToMcu((byte) 22);
                break;
            case 21:
                sendAirKeyToMcu((byte) 25);
                break;
            case 22:
                sendAirKeyToMcu((byte) 27);
                break;
            case 23:
                sendAirKeyToMcu((byte) 24);
                break;
            case 24:
                sendAirKeyToMcu((byte) 26);
                break;
        }
    }

    private void sendAirKeyToMcu(byte value) {
        byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 2, 0, 1};
        bArr[2] = value;
        SendCmdLstToCanbus(bArr);
        try {
            Thread.sleep(50L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        bArr[3] = 0;
        SendCmdLstToCanbus(bArr);
    }

    public void sendHiworldCanData(byte[] bydata) {
        int length = bydata.length + 4;
        byte[] bArr = new byte[length];
        bArr[0] = 90;
        bArr[1] = EventUtils.CMD_CANBUS_ALL_ADD;
        bArr[2] = (byte) (bydata.length - 1);
        byte b = bArr[2];
        for (int i = 0; i < bydata.length; i++) {
            bArr[i + 3] = bydata[i];
            b = (byte) (b + bydata[i]);
        }
        bArr[length - 1] = (byte) ((b & 255) - 1);
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendRadioInfo(int mode) {
        if (mApp == null || mApp.getEvtService() == null || mode != 1) {
            return;
        }
        try {
            byte[] bArr = {-31, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            if (radioBand <= 2) {
                bArr[1] = (byte) (radioBand + 1);
                String str = mApp.getEvtService().getRadioFreq() / 100 >= 100 ? String.format("%02d %02d.%02d", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq() / 100), Integer.valueOf(mApp.getEvtService().getRadioFreq() % 100)) : String.format("%02d  %02d.%02d", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq() / 100), Integer.valueOf(mApp.getEvtService().getRadioFreq() % 100));
                ArrayCopyUtil.arraycopy(ChartoASCII(str), 0, bArr, 2, str.length());
            } else {
                bArr[1] = (byte) (radioBand + 1);
                String str2 = String.format("%02d %02d", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq()));
                ArrayCopyUtil.arraycopy(ChartoASCII(str2), 0, bArr, 2, str2.length());
            }
            sendHiworldCanData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public static byte[] ChartoASCII(String s) {
        char[] charArray = s.toCharArray();
        byte[] bArr = new byte[s.length()];
        for (int i = 0; i < charArray.length; i++) {
            bArr[i] = (byte) charArray[i];
        }
        return bArr;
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
                int secFromPosition = getSecFromPosition(mApp.getEvtService().getValidCurTime());
                int minFromPosition = getMinFromPosition(mApp.getEvtService().getValidCurTime());
                getHourFromPosition(mApp.getEvtService().getValidCurTime());
                byte[] bArr = {-31, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
                bArr[1] = 13;
                String str = String.format("%03d %02d%02d", Integer.valueOf(validCurTrack), Integer.valueOf(minFromPosition), Integer.valueOf(secFromPosition));
                ArrayCopyUtil.arraycopy(ChartoASCII(str), 0, bArr, 2, str.length());
                sendHiworldCanData(bArr);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
