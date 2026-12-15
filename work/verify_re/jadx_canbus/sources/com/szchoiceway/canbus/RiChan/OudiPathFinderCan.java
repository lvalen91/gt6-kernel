package com.szchoiceway.canbus.RiChan;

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
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class OudiPathFinderCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 40;
    public static final byte CAN_COMMAND_KEY_CMD = 36;
    public static final byte CAN_CONSOLE_INFO1_CMD = 113;
    public static final byte CAN_CONSOLE_INFO2_CMD = 114;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_FUEL_CONSUMPTION_CMD = 39;
    public static final byte CAN_INSTANT_FUEL_CONSUMPTION_CMD = 41;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_VERSION_CMD = 127;
    public static final byte CAN_WHEEL_TRACK_CMD = 48;
    private static final String TAG = "OudiPathFinderCan";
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
    private int miValidMode;
    private View mlytHighLanderRearAir;
    private String outsideTempOld;
    private static byte[] mAirData = new byte[12];
    private static byte[] mSeatData = new byte[14];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];
    private static byte[] mAirDataold = new byte[9];
    private static byte[] mAirRearDataold = new byte[9];
    private static boolean mVWAirkeyState = true;

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_pathfinder_hi_oudi;
    }

    public OudiPathFinderCan(Context context) {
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
        this.miValidMode = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.OudiPathFinderCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    OudiPathFinderCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    OudiPathFinderCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != OudiPathFinderCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                OudiPathFinderCan.this.mHandler.removeMessages(OudiPathFinderCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                if (OudiPathFinderCan.this.bFirstPowerOn) {
                    OudiPathFinderCan.this.bFirstPowerOn = false;
                    OudiPathFinderCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    OudiPathFinderCan.this.sendQToCan((byte) 2);
                    OudiPathFinderCan.this.sendQToCan((byte) 3);
                    OudiPathFinderCan.this.sendQToCan((byte) 4);
                    OudiPathFinderCan.this.sendQToCan((byte) 5);
                    OudiPathFinderCan.this.sendQToCan((byte) 6);
                    OudiPathFinderCan.this.sendQToCan((byte) 7);
                    OudiPathFinderCan.this.sendQToCan((byte) 8);
                    OudiPathFinderCan.this.sendQToCan((byte) 9);
                    OudiPathFinderCan.this.sendQToCan((byte) 10);
                    OudiPathFinderCan.this.sendQToCan((byte) 16);
                    OudiPathFinderCan.this.sendQToCan((byte) 36);
                    OudiPathFinderCan.this.sendQToCan((byte) 107);
                    OudiPathFinderCan.this.sendQToCan((byte) 127);
                }
            }
        };
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 110;
        iArr[2] = 60;
        iArr[3] = 40;
        iArr[4] = 1;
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
        byte[] bArr = {EventUtils.MCU_KEY_RAIDO_BND, 4, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[2] = (byte) calendar.get(12);
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[3] = (byte) calendar.get(11);
            bArr[4] = 1;
        } else {
            bArr[3] = (byte) calendar.get(10);
            bArr[4] = 0;
        }
        if (calendar.get(9) == 0) {
            bArr[5] = 0;
        } else {
            bArr[5] = 1;
        }
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem) {
        SendCmdLstToCanbus(new byte[]{-1, 1, byItem});
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.OudiPathFinderCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    OudiPathFinderCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.OudiPathFinderCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                OudiPathFinderCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(OudiPathFinderCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 48) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 127) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 113) {
                                OnHandleCanConsoleInfo1Cmd(bydata);
                                return;
                            }
                            if (b != 114) {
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
                                        OnHandleCanCommandKeyCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 39:
                                                OnHandleCanFuelInfoCmd(bydata);
                                                break;
                                            case 40:
                                                OnHandleCanBasicCmd(bydata);
                                                break;
                                            case 41:
                                                OnHandInstantFuelConsumptionCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanConsoleInfo2Cmd(bydata);
                        }

                        public void OnHandleCanConsoleInfo2Cmd(byte[] bydata) {
                            Log.i(OudiPathFinderCan.TAG, "OnHandleCanConsoleInfo2Cmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 255) == 1) {
                                OudiPathFinderCan.m_stBasicInfo.bSelectiveUnlock = true;
                            } else {
                                OudiPathFinderCan.m_stBasicInfo.bSelectiveUnlock = false;
                            }
                            if ((bydata[4] & 255) == 1) {
                                OudiPathFinderCan.m_stBasicInfo.bSmartKeyUnlockFunction = true;
                            } else {
                                OudiPathFinderCan.m_stBasicInfo.bSmartKeyUnlockFunction = false;
                            }
                            OudiPathFinderCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanConsoleInfo1Cmd(byte[] bydata) {
                            Log.i(OudiPathFinderCan.TAG, "OnHandleCanConsoleInfo1Cmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 255) == 1) {
                                OudiPathFinderCan.m_stBasicInfo.bDoorUnLockLightsAutoOpen = true;
                            } else {
                                OudiPathFinderCan.m_stBasicInfo.bDoorUnLockLightsAutoOpen = false;
                            }
                            OudiPathFinderCan.m_stBasicInfo.bAutomaticLampSensitivityAdjustment = bydata[4] & 255;
                            OudiPathFinderCan.m_stBasicInfo.bAutomaticLightingTimeSetting = bydata[5] & 255;
                            OudiPathFinderCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandInstantFuelConsumptionCmd(byte[] bydata) {
                            Log.i(OudiPathFinderCan.TAG, "OnHandInstantFuelConsumptionCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                            if (i == 65535) {
                                OudiPathFinderCan.m_stBasicInfo.sInstantaneousFuel = "----";
                            } else {
                                OudiPathFinderCan.m_stBasicInfo.sInstantaneousFuel = String.format(Locale.US, "%.1f", Float.valueOf(i * 0.1f));
                            }
                            int i2 = bydata[3] & 3;
                            if (i2 == 1) {
                                StringBuilder sb = new StringBuilder();
                                stBasicInfo stbasicinfo = OudiPathFinderCan.m_stBasicInfo;
                                stbasicinfo.sInstantaneousFuel = sb.append(stbasicinfo.sInstantaneousFuel).append(" km/l").toString();
                            } else if (i2 == 2) {
                                StringBuilder sb2 = new StringBuilder();
                                stBasicInfo stbasicinfo2 = OudiPathFinderCan.m_stBasicInfo;
                                stbasicinfo2.sInstantaneousFuel = sb2.append(stbasicinfo2.sInstantaneousFuel).append(" l/100km").toString();
                            } else {
                                StringBuilder sb3 = new StringBuilder();
                                stBasicInfo stbasicinfo3 = OudiPathFinderCan.m_stBasicInfo;
                                stbasicinfo3.sInstantaneousFuel = sb3.append(stbasicinfo3.sInstantaneousFuel).append(" mpg").toString();
                            }
                            OudiPathFinderCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanFuelInfoCmd(byte[] bydata) {
                            Log.i(OudiPathFinderCan.TAG, "OnHandleCanFuelInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 4) > 0) {
                                OudiPathFinderCan.m_stBasicInfo.byMileageUnit = (byte) 1;
                            } else {
                                OudiPathFinderCan.m_stBasicInfo.byMileageUnit = (byte) 0;
                            }
                            OudiPathFinderCan.m_stBasicInfo.iMileagemay = (bydata[8] & 255) + ((bydata[9] & 255) * 256);
                            OudiPathFinderCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanCommandKeyCmd(byte[] bydata) {
                            Log.i(OudiPathFinderCan.TAG, "OnHandleCanCommandKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(OudiPathFinderCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCanNew.receive_can_key_time = 0;
                                if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCanNew.iCanCar_button <= 255) {
                                        if (BaseCanNew.iCanCar_button == 1) {
                                            BaseCanNew.g_byKeyVal = 1;
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            BaseCanNew.g_byKeyVal = 242;
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = 12;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 242;
                                        } else if (BaseCanNew.iCanCar_button == 11) {
                                            BaseCanNew.g_byKeyVal = 37;
                                        } else if (BaseCanNew.iCanCar_button == 12) {
                                            BaseCanNew.g_byKeyVal = 38;
                                        } else if (BaseCanNew.iCanCar_button == 13) {
                                            BaseCanNew.g_byKeyVal = 39;
                                        } else if (BaseCanNew.iCanCar_button == 14) {
                                            BaseCanNew.g_byKeyVal = 40;
                                        } else if (BaseCanNew.iCanCar_button == 15) {
                                            BaseCanNew.g_byKeyVal = 41;
                                        } else if (BaseCanNew.iCanCar_button == 16) {
                                            BaseCanNew.g_byKeyVal = 42;
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            }
                            if (bydata[3] == 2) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.g_byKeyVal = 18;
                            } else if (bydata[3] == 3) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.g_byKeyVal = 19;
                            } else if (bydata[3] == 9) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.g_byKeyVal = 2;
                            } else if (bydata[3] == 10) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.g_byKeyVal = 3;
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(OudiPathFinderCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                OudiPathFinderCan.this.sendBroadcastCanKeyExtra(OudiPathFinderCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(OudiPathFinderCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = i / 14;
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON(i / 14, 7);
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
                            if (bydata.length < 6) {
                                return;
                            }
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) OudiPathFinderCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) OudiPathFinderCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) OudiPathFinderCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) OudiPathFinderCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(OudiPathFinderCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata.length < 6) {
                                return;
                            }
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) OudiPathFinderCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) OudiPathFinderCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) OudiPathFinderCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) OudiPathFinderCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(OudiPathFinderCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(OudiPathFinderCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(OudiPathFinderCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 18) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 21) {
                                            BaseCanNew.g_byKeyVal = 85;
                                        } else if (BaseCanNew.iCanCar_button == 22) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(OudiPathFinderCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                OudiPathFinderCan.this.sendBroadcastCanKeyExtra(OudiPathFinderCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicCmd(byte[] bydata) {
                            Log.i(OudiPathFinderCan.TAG, "OnHandleCanBasicCmd: " + EventUtils.bytesToHexString(bydata));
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
                                OudiPathFinderCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(OudiPathFinderCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            OudiPathFinderCan.this.mCarAirState.byFunStrength = bydata[5] & 255;
                            boolean z = false;
                            if (OudiPathFinderCan.this.mCarAirState.byFunStrength == 0) {
                                OudiPathFinderCan.this.mCarAirState.bAirOn = false;
                            } else {
                                OudiPathFinderCan.this.mCarAirState.bAirOn = true;
                            }
                            OudiPathFinderCan.this.mCarAirState.bFunDirectHead = false;
                            OudiPathFinderCan.this.mCarAirState.bFunDirectLevel = false;
                            OudiPathFinderCan.this.mCarAirState.bFunDirectFoot = false;
                            int i = bydata[4] & 255;
                            if (i == 1) {
                                OudiPathFinderCan.this.mCarAirState.bFunDirectLevel = true;
                            } else if (i == 2) {
                                OudiPathFinderCan.this.mCarAirState.bFunDirectLevel = true;
                                OudiPathFinderCan.this.mCarAirState.bFunDirectFoot = true;
                            } else if (i == 3) {
                                OudiPathFinderCan.this.mCarAirState.bFunDirectFoot = true;
                            } else if (i == 4) {
                                OudiPathFinderCan.this.mCarAirState.bFunDirectHead = true;
                                OudiPathFinderCan.this.mCarAirState.bFunDirectFoot = true;
                            } else if (i == 5) {
                                OudiPathFinderCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                OudiPathFinderCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                OudiPathFinderCan.this.mCarAirState.bAcOn = true;
                            } else {
                                OudiPathFinderCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                OudiPathFinderCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                OudiPathFinderCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if (((bydata[3] >> 4) & 3) > 0) {
                                OudiPathFinderCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                OudiPathFinderCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                OudiPathFinderCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                OudiPathFinderCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            OudiPathFinderCan.this.mCarAirState.bMaxFrontOnHide = true;
                            if ((bydata[3] & 2) > 0) {
                                OudiPathFinderCan.this.mCarAirState.bRearOn = true;
                            } else {
                                OudiPathFinderCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((4 & bydata[3]) > 0) {
                                OudiPathFinderCan.this.mCarAirState.bDualOn = true;
                            } else {
                                OudiPathFinderCan.this.mCarAirState.bDualOn = false;
                            }
                            switchAirTemp(bydata[6] & 255, bydata[7] & 255);
                            if (!Arrays.equals(OudiPathFinderCan.mAirDataold, bydata)) {
                                ArrayCopyUtil.arraycopy(bydata, 0, OudiPathFinderCan.mAirDataold, 0, 8);
                                z = true;
                            }
                            Log.i(OudiPathFinderCan.TAG, "OnHandleCanAirCmd: " + z);
                            if (z) {
                                OudiPathFinderCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp) {
                            String strLoadTempText = EventUtils.LoadTempText(OudiPathFinderCan.this.mContext, (leftTemp == 0 || leftTemp < 36 || leftTemp > 64) ? "" : (((double) leftTemp) * 0.5d) + "°C", OudiPathFinderCan.this.mbTmpUnitC);
                            if (!OudiPathFinderCan.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            OudiPathFinderCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            OudiPathFinderCan.this.mCarAirState.m_byRighTemp = OudiPathFinderCan.this.mCarAirState.bAirOn ? EventUtils.LoadTempText(OudiPathFinderCan.this.mContext, (rightTemp == 0 || rightTemp < 36 || rightTemp > 64) ? "" : (((double) rightTemp) * 0.5d) + "°C", OudiPathFinderCan.this.mbTmpUnitC) : "";
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(OudiPathFinderCan.TAG, "strCanVer: " + str);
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
            case 0:
                sendCarAirKey(1);
                break;
            case 1:
                sendCarAirKey(20);
                break;
            case 2:
                sendCarAirKey(21);
                break;
            case 3:
                sendCarAirKey(9);
                break;
            case 4:
                sendCarAirKey(10);
                break;
            case 5:
                sendCarAirKey(11);
                break;
            case 6:
                sendCarAirKey(12);
                break;
            case 7:
                sendCarAirKey(2);
                break;
            case 8:
                sendCarAirKey(16);
                break;
            case 9:
                sendCarAirKey(39);
                break;
            case 10:
                sendCarAirKey(8);
                break;
            case 12:
                sendCarAirKey(35);
                break;
            case 15:
                sendCarAirKey(38);
                break;
            case 16:
                sendCarAirKey(4);
                break;
            case 21:
                sendCarAirKey(17);
                break;
            case 22:
                sendCarAirKey(17);
                break;
            case 23:
                sendCarAirKey(17);
                break;
            case 24:
                sendCarAirKey(17);
                break;
        }
    }

    public void sendCarAirKey(int ikey) {
        Log.i(TAG, "sendCarAirKey ikey = " + ikey);
        byte[] bArr = new byte[6];
        bArr[0] = 51;
        bArr[1] = 4;
        bArr[2] = (byte) ikey;
        bArr[3] = (byte) (mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 0;
        SendCmdLstToCanbus(bArr);
        mVWAirkeyState = !mVWAirkeyState;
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
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            mApp.getEvtService().sendCanbusData(bArr2);
            mApp.setOutputData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
