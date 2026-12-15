package com.szchoiceway.canbus.BENZ;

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
import androidx.core.view.ViewCompat;
import com.google.android.material.timepicker.TimeModel;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class LuZhengLandRoverCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 3;
    public static final byte CAN_CAR_FRONT_RADAR_INFO_CMD = 5;
    public static final byte CAN_CAR_REAR_RADAR_INFO_CMD = 4;
    public static final byte CAN_METER_INFO_CMD = 53;
    public static final byte CAN_MSG_BASIC_INFO = 1;
    public static final byte CAN_MSG_CAR_STATE = 56;
    public static final byte CAN_MSG_DOOR_INFO = 6;
    public static final byte CAN_MSG_OIL = 55;
    public static final byte CAN_MSG_SWC_KEY = 2;
    public static final byte CAN_VERSION_CMD = 127;
    public static final byte CAN_WHEEL_TRACK_CMD = 10;
    private static final String TAG = "LuZhengLandRoverCan";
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
    private boolean mFirstSetTime;
    private Handler mHandler;
    private boolean mIsManualAir;
    private boolean mLeftLightOn;
    private int mOutSideTempOld;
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_camry_low;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
    }

    public LuZhengLandRoverCan(Context context) {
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
        this.iRadarArray = new int[11];
        this.iOutsideTmpBK = 0;
        this.mOutSideTempOld = -1;
        this.mFirstSetTime = true;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.LuZhengLandRoverCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    LuZhengLandRoverCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    LuZhengLandRoverCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != LuZhengLandRoverCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                removeMessages(LuZhengLandRoverCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                try {
                    if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                        if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                            LuZhengLandRoverCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 10});
                            sendEmptyMessageDelayed(LuZhengLandRoverCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                        } else {
                            sendEmptyMessageDelayed(LuZhengLandRoverCan.WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
                        }
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                if (LuZhengLandRoverCan.this.bFirstPowerOn) {
                    LuZhengLandRoverCan.this.bFirstPowerOn = false;
                    LuZhengLandRoverCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    LuZhengLandRoverCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 1});
                    LuZhengLandRoverCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 53});
                    LuZhengLandRoverCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 55});
                    LuZhengLandRoverCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 56});
                    LuZhengLandRoverCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 127});
                }
            }
        };
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 2;
        iArr[2] = 20;
        iArr[3] = 30;
        iArr[4] = 40;
        iArr[5] = 60;
        iArr[6] = 80;
        iArr[7] = 100;
        iArr[8] = 120;
        iArr[9] = 140;
        iArr[10] = 159;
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
    public void sendSysRTCTimerToCan() {
        if (this.mFirstSetTime) {
            this.mFirstSetTime = false;
            return;
        }
        byte[] bArr = {-58, 6, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        bArr[2] = 0;
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[3] = 0;
        } else {
            bArr[3] = 1;
        }
        SendCmdLstToCanbus(bArr);
        bArr[2] = 1;
        bArr[3] = (byte) (i > 2000 ? i - 2000 : 0);
        bArr[4] = (byte) (i2 + 1);
        bArr[5] = (byte) i3;
        bArr[6] = (byte) calendar.get(11);
        bArr[7] = (byte) calendar.get(12);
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.LuZhengLandRoverCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    LuZhengLandRoverCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.LuZhengLandRoverCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                LuZhengLandRoverCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(LuZhengLandRoverCan.TAG, "processCmd error: " + e.toString());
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
                            if (b == 127) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 4) {
                                OnHandleCanBackRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 5) {
                                OnHandleCanFrontRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 6) {
                                OnHandleCanBasicStatusCmd(bydata);
                            } else if (b == 55) {
                                OnHandleCanOilInfoCmd(bydata);
                            } else {
                                if (b != 56) {
                                    return;
                                }
                                OnHandleCanCarStateInfoCmd(bydata);
                            }
                        }

                        public void OnHandleCanCarStateInfoCmd(byte[] bydata) {
                            Log.i(LuZhengLandRoverCan.TAG, "OnHandleCanCarStateInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            LuZhengLandRoverCan.m_stBasicInfo.iSpeedWarning = bydata[3] & 255;
                            if ((bydata[4] & 128) > 0) {
                                LuZhengLandRoverCan.m_stBasicInfo.bSpeedWarningOff = true;
                            } else {
                                LuZhengLandRoverCan.m_stBasicInfo.bSpeedWarningOff = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                LuZhengLandRoverCan.m_stBasicInfo.bTempUnit = true;
                            } else {
                                LuZhengLandRoverCan.m_stBasicInfo.bTempUnit = false;
                            }
                            LuZhengLandRoverCan.m_stBasicInfo.iOilConsumptionUnit = (bydata[4] & 48) >> 4;
                            if ((bydata[4] & 8) > 0) {
                                LuZhengLandRoverCan.m_stBasicInfo.bDistanceUnit = true;
                            } else {
                                LuZhengLandRoverCan.m_stBasicInfo.bDistanceUnit = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                LuZhengLandRoverCan.m_stBasicInfo.bHDC = true;
                            } else {
                                LuZhengLandRoverCan.m_stBasicInfo.bHDC = false;
                            }
                            if ((bydata[5] & 128) > 0) {
                                LuZhengLandRoverCan.m_stBasicInfo.bLimit = true;
                            } else {
                                LuZhengLandRoverCan.m_stBasicInfo.bLimit = false;
                            }
                            if ((bydata[5] & 64) > 0) {
                                LuZhengLandRoverCan.m_stBasicInfo.bRange = true;
                            } else {
                                LuZhengLandRoverCan.m_stBasicInfo.bRange = false;
                            }
                            if ((bydata[5] & 32) > 0) {
                                LuZhengLandRoverCan.m_stBasicInfo.bTime = true;
                            } else {
                                LuZhengLandRoverCan.m_stBasicInfo.bTime = false;
                            }
                            if ((bydata[5] & 16) > 0) {
                                LuZhengLandRoverCan.m_stBasicInfo.bConsumption1 = true;
                            } else {
                                LuZhengLandRoverCan.m_stBasicInfo.bConsumption1 = false;
                            }
                            if ((bydata[5] & 8) > 0) {
                                LuZhengLandRoverCan.m_stBasicInfo.bConsumption2 = true;
                            } else {
                                LuZhengLandRoverCan.m_stBasicInfo.bConsumption2 = false;
                            }
                            if ((bydata[5] & 4) > 0) {
                                LuZhengLandRoverCan.m_stBasicInfo.bAverageSpeed = true;
                            } else {
                                LuZhengLandRoverCan.m_stBasicInfo.bAverageSpeed = false;
                            }
                            if ((bydata[5] & 2) > 0) {
                                LuZhengLandRoverCan.m_stBasicInfo.bDate = true;
                            } else {
                                LuZhengLandRoverCan.m_stBasicInfo.bDate = false;
                            }
                            LuZhengLandRoverCan.m_stBasicInfo.iLanguage = bydata[6] & 255;
                            LuZhengLandRoverCan.m_stBasicInfo.iDrivingMode = (bydata[7] & 240) >> 4;
                            LuZhengLandRoverCan.m_stBasicInfo.iAirSuspensionMode = bydata[7] & 15;
                            LuZhengLandRoverCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanOilInfoCmd(byte[] bydata) {
                            Log.i(LuZhengLandRoverCan.TAG, "OnHandleCanOilInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 9) {
                                return;
                            }
                            LuZhengLandRoverCan.m_stBasicInfo.iFuelConsumption1 = ((bydata[3] & 255) * 256) + (bydata[4] & 255);
                            LuZhengLandRoverCan.m_stBasicInfo.iFuelConsumption2 = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                            LuZhengLandRoverCan.m_stBasicInfo.iAverageSpeed = ((bydata[7] & 255) * 256) + (bydata[8] & 255);
                            LuZhengLandRoverCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanCarMeterInfoCmd(byte[] bydata) {
                            Log.i(LuZhengLandRoverCan.TAG, "OnHandleCanCarMeterInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 14) {
                                return;
                            }
                            int i = bydata[9] & 255;
                            if (LuZhengLandRoverCan.this.mOutSideTempOld != i) {
                                LuZhengLandRoverCan.this.mOutSideTempOld = i;
                                String str = LuZhengLandRoverCan.m_stBasicInfo.bTempUnit ? String.format(Locale.US, TimeModel.NUMBER_FORMAT, Integer.valueOf((i / 2) - 40)) + "°F" : String.format(Locale.US, "%.1f", Double.valueOf((((double) i) * 0.5d) - 40.0d)) + "℃";
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, str);
                                LuZhengLandRoverCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            LuZhengLandRoverCan.this.iCarSpeed = bydata[4] & 255;
                            LuZhengLandRoverCan.this.byEngineSpeedH = (byte) (bydata[7] & 255);
                            LuZhengLandRoverCan.this.byEngineSpeedL = (byte) (bydata[8] & 255);
                            byte[] bArr = {(byte) LuZhengLandRoverCan.this.iCarSpeed, LuZhengLandRoverCan.this.byEngineSpeedH, LuZhengLandRoverCan.this.byEngineSpeedL};
                            Intent intent2 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent2.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            LuZhengLandRoverCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            LuZhengLandRoverCan.m_stBasicInfo.iOilMile = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                            LuZhengLandRoverCan.m_stBasicInfo.iTotalMile = (bydata[13] & 255) | ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ((bydata[10] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bydata[11] << 16) & 16711680);
                            LuZhengLandRoverCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(LuZhengLandRoverCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((bydata[3] & 1) > 0) {
                                iBIT_ON = BaseCanNew.BIT_ON(i / 15, 7);
                            } else {
                                iBIT_ON = i / 15;
                            }
                            try {
                                if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null || !BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    return;
                                }
                                BaseCanNew.sendBroadcastCanDataExtra(LuZhengLandRoverCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(LuZhengLandRoverCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 6) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                int i2 = bydata[i + 3] & 255;
                                if (i2 >= 0 && i2 <= 10) {
                                    BaseCanNew.m_stBackRadarInfo[i] = (byte) LuZhengLandRoverCan.this.iRadarArray[i2];
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(LuZhengLandRoverCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(LuZhengLandRoverCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 6) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                int i2 = bydata[i + 3] & 255;
                                if (i2 >= 0 && i2 <= 10) {
                                    BaseCanNew.m_stHeadRadarInfo[i] = (byte) LuZhengLandRoverCan.this.iRadarArray[i2];
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(LuZhengLandRoverCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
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
                                    Log.i(LuZhengLandRoverCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 11) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 13) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 22) {
                                            BaseCanNew.g_byKeyVal = 55;
                                        } else if (BaseCanNew.iCanCar_button == 23) {
                                            BaseCanNew.g_byKeyVal = 242;
                                        } else if (BaseCanNew.iCanCar_button == 24) {
                                            BaseCanNew.g_byKeyVal = 1;
                                        } else if (BaseCanNew.iCanCar_button == 25) {
                                            if (LuZhengLandRoverCan.this.isLunarSetting()) {
                                                BaseCanNew.g_byKeyVal = 116;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 17;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 27 || BaseCanNew.iCanCar_button == 32 || BaseCanNew.iCanCar_button == 34) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 33) {
                                            BaseCanNew.g_byKeyVal = 54;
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
                            if (bydata[4] >= 1) {
                                if ((bydata[3] & 255) == 17) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 18;
                                } else if ((bydata[3] & 255) == 18) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 19;
                                } else if ((bydata[3] & 255) == 19) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 2;
                                } else if ((bydata[3] & 255) == 20) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 3;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(LuZhengLandRoverCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                LuZhengLandRoverCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 252);
                            if ((bydata[3] & 128) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6);
                            }
                            if ((bydata[3] & 64) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7);
                            }
                            if ((bydata[3] & 32) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4);
                            }
                            if ((bydata[3] & 16) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5);
                            }
                            if ((bydata[3] & 8) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3);
                            }
                            if ((bydata[3] & 4) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2);
                            }
                            Log.i(LuZhengLandRoverCan.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                LuZhengLandRoverCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            if (bydata.length < 5) {
                                return;
                            }
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(LuZhengLandRoverCan.TAG, "strCanVer: " + str);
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendMediaInfoToCan() {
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
    }

    public void SendMediaInfo(int iMode) {
        if (iMode == 40) {
            sendMediaSource(1, "AUX");
            return;
        }
        if (iMode == 1) {
            sendMediaSource(1, "Radio");
            return;
        }
        if (iMode == 10) {
            sendMediaSource(1, "Movie");
            return;
        }
        if (iMode == 11) {
            sendMediaSource(1, "Music");
            return;
        }
        if (iMode == 6) {
            sendMediaSource(1, "BT");
            return;
        }
        if (iMode == 7) {
            sendMediaSource(1, "A2DP");
        } else if (iMode == 9) {
            sendMediaSource(1, "TV");
        } else {
            sendMediaSource(1, "Other");
        }
    }

    public void sendMediaSource(int format, String strInfor) {
        if (strInfor == null) {
            return;
        }
        byte[] bArrChartoASCII = ChartoASCII(strInfor);
        int length = bArrChartoASCII.length;
        if (length > 16) {
            length = 16;
        }
        byte[] bArr = new byte[18];
        bArr[0] = -64;
        bArr[1] = 16;
        ArrayCopyUtil.arraycopy(bArrChartoASCII, 0, bArr, 2, length);
        SendCmdLstToCanbus(bArr);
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
    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length;
        int length2 = czData.length + 2;
        byte[] bArr = new byte[length2];
        bArr[0] = 46;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            bArr[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < length + 1; i3++) {
            b = (byte) (b + bArr[i3]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                byte[] bArr2 = new byte[length2 + 2];
                bArr2[0] = 13;
                bArr2[1] = 8;
                ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length2);
                mApp.getEvtService().sendCanbusData(bArr2);
                mApp.setOutputData(bArr2);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        Log.i(TAG, "SendCmdLstToCanbus : " + EventUtils.bytesToHexString(bArr));
    }
}
