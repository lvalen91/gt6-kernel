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
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class RZCRongWeiRX5Can extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_SET_INFO_CMD = 64;
    public static final byte CAN_CAR_SET_INFO_CMD1 = 65;
    public static final byte CAN_CAR_SET_INFO_CMD2 = 66;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 112;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_OUTSIDE_TEMP_CMD = 39;
    public static final byte CAN_PM_2_INFO_CMD = 67;
    public static final byte CAN_RADAR_INFO_CMD = 34;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 113;
    public static final byte CAN_VERSION_CMD = 127;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final String TAG = "RZCRongWeiRX5Can";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CHECK_RZC_VERSION_EVT = 4150;
    private static final int WHAT_REQUEST_SPEED_ENGINH_INFO_EVT = 4232;
    private static final int WHAT_REQUEST_SPEED_INFO_EVT = 4240;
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.rwrx5_activity_air_low_rzc;
    }

    public RZCRongWeiRX5Can(Context context) {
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
        this.iRadarArray = new int[8];
        this.iOutsideTmpBK = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.RZCRongWeiRX5Can.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                switch (msg.what) {
                    case 4146:
                        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                        intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                        RZCRongWeiRX5Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        RZCRongWeiRX5Can.this.mHandler.removeMessages(4146);
                        break;
                    case RZCRongWeiRX5Can.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                        try {
                            if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                RZCRongWeiRX5Can.this.sendQToCan((byte) 41);
                            }
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                        RZCRongWeiRX5Can.this.mHandler.removeMessages(RZCRongWeiRX5Can.WHAT_SEND_CAN_SYS_TIME_EVT);
                        RZCRongWeiRX5Can.this.mHandler.sendEmptyMessageDelayed(RZCRongWeiRX5Can.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                        if (RZCRongWeiRX5Can.this.bFirstPowerOn) {
                            RZCRongWeiRX5Can.this.bFirstPowerOn = false;
                            RZCRongWeiRX5Can.this.SendCmdLstToCanbus(new byte[]{-18, 2, 81, 0});
                            RZCRongWeiRX5Can.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                            RZCRongWeiRX5Can.this.sendQToCan((byte) 33);
                            RZCRongWeiRX5Can.this.sendQToCan((byte) 36);
                            RZCRongWeiRX5Can.this.sendQToCan((byte) 39);
                            RZCRongWeiRX5Can.this.sendQToCan((byte) 127);
                            RZCRongWeiRX5Can.this.sendQToCan((byte) 66);
                        }
                        break;
                    case RZCRongWeiRX5Can.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                        RZCRongWeiRX5Can.this.sendSysRTCTimerToCan();
                        RZCRongWeiRX5Can.this.mHandler.removeMessages(RZCRongWeiRX5Can.WHAT_SEND_ARM_SYS_TIME_EVT);
                        RZCRongWeiRX5Can.this.mHandler.sendEmptyMessageDelayed(RZCRongWeiRX5Can.WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
                        break;
                    case RZCRongWeiRX5Can.WHAT_CHECK_RZC_VERSION_EVT /* 4150 */:
                        RZCRongWeiRX5Can.this.sendQToCan((byte) 127);
                        RZCRongWeiRX5Can.this.mHandler.removeMessages(RZCRongWeiRX5Can.WHAT_CHECK_RZC_VERSION_EVT);
                        RZCRongWeiRX5Can.this.mHandler.sendEmptyMessageDelayed(RZCRongWeiRX5Can.WHAT_CHECK_RZC_VERSION_EVT, 10000L);
                        break;
                }
            }
        };
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 30;
        iArr[2] = 40;
        iArr[3] = 50;
        iArr[4] = 60;
        iArr[5] = 80;
        iArr[6] = 110;
        iArr[7] = 150;
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_ENGINH_INFO_EVT, 800L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_INFO_EVT, 800L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_CHECK_RZC_VERSION_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 2000L);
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
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        byte[] bArr = {-90, 5, 0, 0, 0, 0, 0};
        bArr[2] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[5] = (byte) calendar.get(11);
        } else {
            bArr[5] = (byte) (calendar.get(10) | 128);
        }
        bArr[6] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 1, 39};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FengTian.RZCRongWeiRX5Can.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    RZCRongWeiRX5Can.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.RZCRongWeiRX5Can.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                RZCRongWeiRX5Can.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(RZCRongWeiRX5Can.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 36) {
                                OnHandleCanBasicStatusCmd(bydata);
                                return;
                            }
                            if (b == 39) {
                                OnHandleCanOutSideTempCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 127) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 65) {
                                OnHandleCanCarSetInfo1Cmd(bydata);
                                return;
                            }
                            if (b == 66) {
                                OnHandleCanCarSetInfoCmd(bydata);
                                return;
                            }
                            if (b == 112) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b != 113) {
                                switch (b) {
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        OnHandleCanAirCmd(bydata);
                                        break;
                                    case 34:
                                        OnHandleCanRadarInfoCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanCarEngineSpeedCmd(bydata);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            Log.i(RZCRongWeiRX5Can.TAG, "OnHandleCanCarEngineSpeedCmd: " + EventUtils.bytesToHexString(bydata));
                            RZCRongWeiRX5Can.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                            RZCRongWeiRX5Can.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            byte[] bArr = {(byte) RZCRongWeiRX5Can.this.iCarSpeed, bydata[3], bydata[4]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            RZCRongWeiRX5Can.this.mContext.sendBroadcast(intent);
                        }

                        public void OnHandleCanCarSetInfoCmd(byte[] bydata) {
                            Log.i(RZCRongWeiRX5Can.TAG, "OnHandleCanCarSetInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 5) {
                                return;
                            }
                            RZCRongWeiRX5Can.m_stBasicInfo.bFollowGohome = (bydata[3] & 128) > 0;
                            RZCRongWeiRX5Can.m_stBasicInfo.bSearchCarIndi = (bydata[3] & 64) > 0;
                            RZCRongWeiRX5Can.m_stBasicInfo.bRemoteUnlockMode = (bydata[3] & 32) > 0;
                            RZCRongWeiRX5Can.m_stBasicInfo.bSmartUnlockNear = (bydata[3] & 16) > 0;
                            RZCRongWeiRX5Can.m_stBasicInfo.bResetTPMS = (bydata[4] & 128) > 0;
                            RZCRongWeiRX5Can.m_stBasicInfo.bResetSet = (bydata[5] & 128) > 0;
                            RZCRongWeiRX5Can.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanCarSetInfo1Cmd(byte[] bydata) {
                            Log.i(RZCRongWeiRX5Can.TAG, "OnHandleCanCarSetInfo1Cmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 4) {
                                return;
                            }
                            RZCRongWeiRX5Can.m_stBasicInfo.iTurnToFeel = (bydata[3] >> 4) & 3;
                            RZCRongWeiRX5Can.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanOutSideTempCmd(byte[] bydata) {
                            String str;
                            Log.i(RZCRongWeiRX5Can.TAG, "OnHandleCanOutSideTempCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                str = ((bydata[3] & 255) + InputDeviceCompat.SOURCE_ANY) + "︒C";
                            } else {
                                str = (bydata[3] & 255) + "︒C";
                            }
                            String strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp, str, RZCRongWeiRX5Can.this.mbTmpUnitC);
                            Intent intent = new Intent(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_STR);
                            intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                            RZCRongWeiRX5Can.this.mContext.sendBroadcast(intent);
                        }

                        public void OnHandleCanRadarInfoCmd(byte[] bydata) {
                            Log.i(RZCRongWeiRX5Can.TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 7) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) RZCRongWeiRX5Can.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 7) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) RZCRongWeiRX5Can.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 7) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) RZCRongWeiRX5Can.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 7) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) RZCRongWeiRX5Can.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(RZCRongWeiRX5Can.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(RZCRongWeiRX5Can.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & SupportMenu.USER_MASK;
                            if (BaseCanNew.m_iWheelTrackData - 32768 < 0) {
                                Log.i(RZCRongWeiRX5Can.TAG, "right ===  " + i);
                                iBIT_ON = (32768 - BaseCanNew.m_iWheelTrackData) / EventUtils.CARTYPE_OULANDE_NEW_HI;
                                Log.i(RZCRongWeiRX5Can.TAG, "==== iTrackTmp ==right=  " + iBIT_ON);
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON((BaseCanNew.m_iWheelTrackData - 32768) / EventUtils.CARTYPE_OULANDE_NEW_HI, 7);
                                Log.i(RZCRongWeiRX5Can.TAG, "==== iTrackTmp left===  " + iBIT_ON);
                            }
                            if (BaseCanNew.mApp != null) {
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(RZCRongWeiRX5Can.TAG, "***OnHandleCanKeyCmd***: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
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
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            if (RZCRongWeiRX5Can.this.isLunarSetting()) {
                                                BaseCanNew.g_byKeyVal = 116;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 17;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            if (RZCRongWeiRX5Can.this.isLunarSetting()) {
                                                BaseCanNew.g_byKeyVal = 116;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 17;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 17) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 18) {
                                            BaseCanNew.g_byKeyVal = 85;
                                        } else if (BaseCanNew.iCanCar_button == 19) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 22) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 31) {
                                            EventUtils.startActivityIfNotRuning(BaseCanNew.mApp, EventUtils.SET_MODE_PACKAGE_NAME, EventUtils.SET_MODE_CLASS_NAME);
                                        } else if (BaseCanNew.iCanCar_button == 50) {
                                            BaseCanNew.g_byKeyVal = 55;
                                        } else if (BaseCanNew.iCanCar_button == 128) {
                                            BaseCanNew.g_byKeyVal = 1;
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
                                } else if (BaseCanNew.iCanCar_button == 6) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 22;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 9) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 22;
                                    }
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(RZCRongWeiRX5Can.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                RZCRongWeiRX5Can.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(RZCRongWeiRX5Can.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                RZCRongWeiRX5Can.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                RZCRongWeiRX5Can.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                RZCRongWeiRX5Can.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                RZCRongWeiRX5Can.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                RZCRongWeiRX5Can.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                RZCRongWeiRX5Can.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                RZCRongWeiRX5Can.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                RZCRongWeiRX5Can.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                RZCRongWeiRX5Can.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                RZCRongWeiRX5Can.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (RZCRongWeiRX5Can.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (RZCRongWeiRX5Can.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (RZCRongWeiRX5Can.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (RZCRongWeiRX5Can.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (RZCRongWeiRX5Can.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                Log.i(RZCRongWeiRX5Can.TAG, "OnHandleCanBasicStatusCmd: " + ((int) BaseCanNew.mbyDoorData));
                                RZCRongWeiRX5Can.this.mContext.sendBroadcast(intent);
                            }
                            int i = bydata[4] & 16;
                            Intent intent2 = new Intent(EventUtils.CAN_BASIC_EVT);
                            intent2.putExtra(EventUtils.CAR_BASIC_DATA, i);
                            RZCRongWeiRX5Can.this.mContext.sendBroadcast(intent2);
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(RZCRongWeiRX5Can.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                RZCRongWeiRX5Can.this.mCarAirState.bAirOn = true;
                            } else {
                                RZCRongWeiRX5Can.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                RZCRongWeiRX5Can.this.mCarAirState.bAcOn = true;
                            } else {
                                RZCRongWeiRX5Can.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                RZCRongWeiRX5Can.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                RZCRongWeiRX5Can.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                RZCRongWeiRX5Can.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                RZCRongWeiRX5Can.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                RZCRongWeiRX5Can.this.mCarAirState.bDualOn = true;
                            } else {
                                RZCRongWeiRX5Can.this.mCarAirState.bDualOn = false;
                            }
                            int i = (bydata[4] >> 4) & 15;
                            if (i == 0) {
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectHead = false;
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectLevel = true;
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectFoot = false;
                                RZCRongWeiRX5Can.this.mCarAirState.bFanDirection = false;
                            } else if (i == 1) {
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectHead = false;
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectLevel = true;
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectFoot = true;
                                RZCRongWeiRX5Can.this.mCarAirState.bFanDirection = false;
                            } else if (i == 2) {
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectHead = false;
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectLevel = false;
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectFoot = true;
                                RZCRongWeiRX5Can.this.mCarAirState.bFanDirection = false;
                            } else if (i == 3) {
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectHead = true;
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectLevel = false;
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectFoot = true;
                                RZCRongWeiRX5Can.this.mCarAirState.bFanDirection = false;
                            } else if (i == 4) {
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectHead = true;
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectLevel = false;
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectFoot = false;
                                RZCRongWeiRX5Can.this.mCarAirState.bFanDirection = false;
                            } else if (i == 15) {
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectHead = false;
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectLevel = false;
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectFoot = false;
                                RZCRongWeiRX5Can.this.mCarAirState.bFanDirection = true;
                            } else {
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectHead = false;
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectLevel = false;
                                RZCRongWeiRX5Can.this.mCarAirState.bFunDirectFoot = false;
                                RZCRongWeiRX5Can.this.mCarAirState.bFanDirection = false;
                            }
                            RZCRongWeiRX5Can.this.mCarAirState.byMaxFunStrengthStall = 6;
                            RZCRongWeiRX5Can.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            RZCRongWeiRX5Can.this.mCarAirState.byFunStrength = RZCRongWeiRX5Can.this.mCarAirState.byFunStrength > 6 ? 6 : RZCRongWeiRX5Can.this.mCarAirState.byFunStrength;
                            if (RZCRongWeiRX5Can.this.mCarAirState.byFunStrength == 15) {
                                RZCRongWeiRX5Can.this.mCarAirState.bFanAuto = true;
                            } else {
                                RZCRongWeiRX5Can.this.mCarAirState.bFanAuto = false;
                            }
                            switchAirTemp(bydata[5] & 255, bydata[7] & 255, 0, 0);
                            if ((bydata[6] & 128) > 0) {
                                RZCRongWeiRX5Can.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                RZCRongWeiRX5Can.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[6] & 64) > 0) {
                                RZCRongWeiRX5Can.this.mCarAirState.bRearOn = true;
                            } else {
                                RZCRongWeiRX5Can.this.mCarAirState.bRearOn = false;
                            }
                            RZCRongWeiRX5Can.this.mCarAirState.bMaxFanLevel = 6;
                            boolean z = false;
                            for (int i2 = 0; i2 < 8; i2++) {
                                if (bydata[i2] != RZCRongWeiRX5Can.mAirDataold[i2]) {
                                    z = true;
                                }
                                RZCRongWeiRX5Can.mAirDataold[i2] = bydata[i2];
                            }
                            if (z) {
                                RZCRongWeiRX5Can.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String string;
                            Log.i(RZCRongWeiRX5Can.TAG, "switchAirTemp:leftTemp " + leftTemp + " rightTemp  " + rightTemp + " rearLeftTemp  " + rearLeftTemp);
                            String string2 = "16︒C";
                            if (leftTemp == 0) {
                                string = RZCRongWeiRX5Can.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 15) {
                                string = RZCRongWeiRX5Can.this.mContext.getString(R.string.lbl_hi);
                            } else if (leftTemp != 16) {
                                string = (leftTemp <= 0 || leftTemp >= 15) ? "" : (leftTemp + 16) + "︒C";
                            } else {
                                string = "16︒C";
                            }
                            if (!RZCRongWeiRX5Can.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            RZCRongWeiRX5Can.this.mCarAirState.m_byLeftTemp = string;
                            Log.i(RZCRongWeiRX5Can.TAG, "switchAirTemp: " + RZCRongWeiRX5Can.this.mCarAirState.m_byLeftTemp + "mCarAirState.bAirOn  " + RZCRongWeiRX5Can.this.mCarAirState.bAirOn);
                            if (rightTemp == 0) {
                                string2 = RZCRongWeiRX5Can.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 15) {
                                string2 = RZCRongWeiRX5Can.this.mContext.getString(R.string.lbl_hi);
                            } else if (rightTemp != 16) {
                                string2 = (rightTemp <= 0 || rightTemp >= 15) ? "" : (rightTemp + 16) + "︒C";
                            }
                            RZCRongWeiRX5Can.this.mCarAirState.m_byRighTemp = RZCRongWeiRX5Can.this.mCarAirState.bAirOn ? string2 : "";
                            if (RZCRongWeiRX5Can.this.mCustomerType == 4) {
                                if (RZCRongWeiRX5Can.this.mCarAirState.m_byLeftTemp.equals(RZCRongWeiRX5Can.this.mContext.getString(R.string.lbl_hi))) {
                                    RZCRongWeiRX5Can.this.mCarAirState.bLeftTempColor = 2;
                                } else if (RZCRongWeiRX5Can.this.mCarAirState.m_byLeftTemp.length() > 2 && !RZCRongWeiRX5Can.this.mCarAirState.m_byLeftTemp.equals(RZCRongWeiRX5Can.this.mContext.getText(R.string.lbl_auto))) {
                                    float fFloatValue = Float.valueOf(EventUtils.getFloatFromTemperatureString(RZCRongWeiRX5Can.this.mCarAirState.m_byLeftTemp)).floatValue();
                                    if ((RZCRongWeiRX5Can.this.mbTmpUnitC && fFloatValue >= 26.0f) || (!RZCRongWeiRX5Can.this.mbTmpUnitC && fFloatValue >= 81.0f)) {
                                        RZCRongWeiRX5Can.this.mCarAirState.bLeftTempColor = 2;
                                    } else {
                                        RZCRongWeiRX5Can.this.mCarAirState.bLeftTempColor = 1;
                                    }
                                } else {
                                    RZCRongWeiRX5Can.this.mCarAirState.bLeftTempColor = 1;
                                }
                            }
                            if (RZCRongWeiRX5Can.this.mCustomerType == 4) {
                                if (RZCRongWeiRX5Can.this.mCarAirState.m_byRighTemp.equals(RZCRongWeiRX5Can.this.mContext.getString(R.string.lbl_hi))) {
                                    RZCRongWeiRX5Can.this.mCarAirState.bRightTempColor = 2;
                                    return;
                                }
                                if (RZCRongWeiRX5Can.this.mCarAirState.m_byRighTemp.length() > 2 && !RZCRongWeiRX5Can.this.mCarAirState.m_byRighTemp.equals(RZCRongWeiRX5Can.this.mContext.getText(R.string.lbl_auto))) {
                                    float fFloatValue2 = Float.valueOf(EventUtils.getFloatFromTemperatureString(RZCRongWeiRX5Can.this.mCarAirState.m_byRighTemp)).floatValue();
                                    if ((RZCRongWeiRX5Can.this.mbTmpUnitC && fFloatValue2 >= 26.0f) || (!RZCRongWeiRX5Can.this.mbTmpUnitC && fFloatValue2 >= 81.0f)) {
                                        RZCRongWeiRX5Can.this.mCarAirState.bRightTempColor = 2;
                                        return;
                                    } else {
                                        RZCRongWeiRX5Can.this.mCarAirState.bRightTempColor = 1;
                                        return;
                                    }
                                }
                                RZCRongWeiRX5Can.this.mCarAirState.bRightTempColor = 1;
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            Log.i(RZCRongWeiRX5Can.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            RZCRongWeiRX5Can rZCRongWeiRX5Can = RZCRongWeiRX5Can.this;
                            stBasicInfo stbasicinfo = RZCRongWeiRX5Can.m_stBasicInfo;
                            int i = ((lpCmdData[3] & 255) * 256) + (lpCmdData[4] & 255);
                            stbasicinfo.iSpeedVal = i;
                            rZCRongWeiRX5Can.iCarSpeed = i;
                            byte[] bArr = {(byte) RZCRongWeiRX5Can.this.iCarSpeed, RZCRongWeiRX5Can.this.byEngineSpeedH, RZCRongWeiRX5Can.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            RZCRongWeiRX5Can.this.mContext.sendBroadcast(intent);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(RZCRongWeiRX5Can.TAG, "strCanVer: " + str);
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
        if (key == 12) {
            sendAirkey(3, (byte) 1);
            sendAirkey(3, (byte) 0);
        }
        if (key == 21) {
            sendAirkey(2, (byte) 1);
            sendAirkey(2, (byte) 0);
            return;
        }
        if (key == 27) {
            sendAirkey(16, (byte) 2);
            sendAirkey(16, (byte) 0);
            return;
        }
        if (key == 15) {
            sendAirkey(6, (byte) 1);
            sendAirkey(6, (byte) 0);
            return;
        }
        if (key == 16) {
            sendAirkey(7, (byte) 1);
            sendAirkey(7, (byte) 0);
            return;
        }
        switch (key) {
            case 0:
                sendAirkey(5, (byte) 1);
                sendAirkey(5, (byte) 0);
                break;
            case 1:
                sendAirkey(4, (byte) 1);
                sendAirkey(4, (byte) 0);
                break;
            case 2:
                sendAirkey(4, (byte) 2);
                sendAirkey(4, (byte) 0);
                break;
            case 3:
                sendAirkey(1, (byte) 1);
                sendAirkey(1, (byte) 0);
                break;
            case 4:
                sendAirkey(1, (byte) 2);
                sendAirkey(1, (byte) 0);
                break;
            case 5:
                sendAirkey(1, (byte) 1);
                sendAirkey(1, (byte) 0);
                break;
            case 6:
                sendAirkey(1, (byte) 2);
                sendAirkey(1, (byte) 0);
                break;
            case 7:
                sendAirkey(9, (byte) 1);
                sendAirkey(9, (byte) 0);
                break;
            case 8:
                sendAirkey(8, (byte) 1);
                sendAirkey(8, (byte) 0);
                break;
            default:
                switch (key) {
                    case 23:
                        sendAirkey(16, (byte) 1);
                        sendAirkey(16, (byte) 0);
                        break;
                    case 24:
                        sendAirkey(16, (byte) 3);
                        sendAirkey(16, (byte) 0);
                        break;
                    case 25:
                        sendAirkey(16, (byte) 4);
                        sendAirkey(16, (byte) 0);
                        break;
                }
                break;
        }
    }

    void sendAirkey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = EventUtils.MCU_KEY_CAR_Gauges;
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
