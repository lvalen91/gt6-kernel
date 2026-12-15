package com.szchoiceway.canbus.RiChan;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class XFYXimaCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_AMPLFIER_INFO = 65;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 30;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_SPEED_INFO_CMD1 = 106;
    public static final byte CAN_COMMAND_KEY_CMD = 49;
    public static final byte CAN_ENGINE_SPEED_CMD1 = 104;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 29;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_METER_REQ_CMD = 50;
    public static final byte CAN_TURN_LIGHT_INFO_CMD1 = 103;
    public static final byte CAN_TURN_RIGHT_INFO = 82;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final String TAG = "XFYXimaCan";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_CAN_BT_STATUS_EVT = 4149;
    private static final int WHAT_SEND_CAN_MEDIA_INFO_EVT = 4150;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static int mCurLamp;
    private boolean bSimple360Switch;
    private int iLeftTempVal;
    int iOutsideTmpBK;
    public int[] iRadarArray;
    private int iRightTempVal;
    private Handler mHandler;
    private boolean mIsManualAir;
    private boolean mIsXFYCanBox;
    private boolean mLeftLightOn;
    private int mRequestNum;
    private boolean mRightLightOn;
    private boolean mShowRearAir;
    public int m_byRearLeftTemp;
    private int miValidMode;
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

    public XFYXimaCan(Context context) {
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
        this.iRadarArray = new int[9];
        this.iOutsideTmpBK = 0;
        this.mRequestNum = 0;
        this.miValidMode = 0;
        this.mIsXFYCanBox = false;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.XFYXimaCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                switch (msg.what) {
                    case 4146:
                        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                        intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                        XFYXimaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        XFYXimaCan.this.mHandler.removeMessages(4146);
                        break;
                    case XFYXimaCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                        if (XFYXimaCan.this.mAirSupplierID != 5) {
                            XFYXimaCan.this.sendSysRTCTimerToCan();
                            XFYXimaCan.this.sendSysRTCTimerToCanRZC();
                        }
                        try {
                            if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                XFYXimaCan.this.sendQToCan((byte) 41, (byte) 0);
                            }
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                        XFYXimaCan.this.sendQToCan((byte) 104, (byte) 0);
                        XFYXimaCan.this.sendQToCan((byte) 106, (byte) 0);
                        XFYXimaCan.this.mHandler.removeMessages(XFYXimaCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                        XFYXimaCan.this.mHandler.sendEmptyMessageDelayed(XFYXimaCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                        if (XFYXimaCan.this.bFirstPowerOn) {
                            XFYXimaCan.this.bFirstPowerOn = false;
                            XFYXimaCan.this.sendQToCan((byte) 33, (byte) 0);
                            XFYXimaCan.this.sendQToCan((byte) 36, (byte) 0);
                            XFYXimaCan.this.sendQToCan((byte) 85, (byte) 0);
                            XFYXimaCan.this.sendQToCan((byte) 48, (byte) 0);
                            XFYXimaCan.this.SendCmdLstToCanbus(new byte[]{104, 1, 1});
                            XFYXimaCan.this.SendCmdLstToCanbus(new byte[]{106, 1, 1});
                            XFYXimaCan.this.sendModeInfoToCan();
                        }
                        break;
                    case XFYXimaCan.WHAT_SEND_CAN_BT_STATUS_EVT /* 4149 */:
                        XFYXimaCan.this.SendPhoneInfo();
                        XFYXimaCan.this.mHandler.removeMessages(XFYXimaCan.WHAT_SEND_CAN_BT_STATUS_EVT);
                        XFYXimaCan.this.mHandler.sendEmptyMessageDelayed(XFYXimaCan.WHAT_SEND_CAN_BT_STATUS_EVT, 2000L);
                        break;
                    case XFYXimaCan.WHAT_SEND_CAN_MEDIA_INFO_EVT /* 4150 */:
                        XFYXimaCan.this.mHandler.removeMessages(XFYXimaCan.WHAT_SEND_CAN_MEDIA_INFO_EVT);
                        XFYXimaCan.this.mHandler.sendEmptyMessageDelayed(XFYXimaCan.WHAT_SEND_CAN_MEDIA_INFO_EVT, 3000L);
                        XFYXimaCan.this.SendMediaInforToCan();
                        break;
                }
            }
        };
        if (this.mAirSupplierID == 5) {
            this.mIsXFYCanBox = true;
        } else {
            this.mIsXFYCanBox = false;
        }
        startProcessCmdThread();
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 20;
        iArr[2] = 40;
        iArr[3] = 60;
        iArr[4] = 80;
        iArr[5] = 100;
        iArr[6] = 120;
        iArr[7] = 140;
        iArr[8] = 159;
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_BT_STATUS_EVT, 1000L);
        onLocalChange();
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
        return (this.mCarType == 329 && this.mCarYear == 1) ? R.layout.activity_air_camry_with_seathot : R.layout.activity_air_camry_low;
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.XFYXimaCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    XFYXimaCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.XFYXimaCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                XFYXimaCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(XFYXimaCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 29) {
                                OnHandleCanFrontRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 30) {
                                OnHandleCanBackRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 32) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 33) {
                                OnHandleCanAirCmd(bydata);
                                return;
                            }
                            if (b == 36) {
                                OnHandleCanBasicStatusCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 65) {
                                OnHandleAmplifierCmd(bydata);
                                return;
                            }
                            if (b == 106) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 103) {
                                OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b != 104) {
                                switch (b) {
                                    case 48:
                                        OnHandleCanVersionCmd(bydata);
                                        break;
                                    case 49:
                                        OnHandleCanCommandKeyCmd(bydata);
                                        break;
                                    case 50:
                                        OnHandleCanMeterReqCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanEngineSpeedCmd(bydata);
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            byte b = bydata[4];
                            byte b2 = bydata[3];
                            XFYXimaCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            XFYXimaCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) XFYXimaCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            XFYXimaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleAmplifierCmd(byte[] bydata) {
                            Intent intent = new Intent(EventUtils.CAR_AMPLIFIER_EVT);
                            intent.putExtra(EventUtils.CAR_AMPLIFIER_EVT_TRA, bydata);
                            XFYXimaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanMeterReqCmd(byte[] bydata) {
                            Log.i(XFYXimaCan.TAG, "OnHandleCanMeterReqCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            Log.i(XFYXimaCan.TAG, "byTmpMeterReqCmd: " + ((int) b));
                            if (BaseCanNew.mApp != null) {
                                switch (b) {
                                    case 0:
                                        XFYXimaCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 14);
                                        break;
                                    case 1:
                                        XFYXimaCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 14);
                                        break;
                                    case 2:
                                        XFYXimaCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", EventUtils.CARTYPE_TOYOTA_ALPHA_HI);
                                        break;
                                    case 3:
                                    case 4:
                                        XFYXimaCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 242);
                                        break;
                                    case 5:
                                        XFYXimaCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 23);
                                        break;
                                    case 6:
                                        XFYXimaCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 105);
                                        break;
                                }
                            }
                        }

                        public void OnHandleCanCommandKeyCmd(byte[] bydata) {
                            Log.i(XFYXimaCan.TAG, "***OnHandleCanCommandKeyCmd***: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(XFYXimaCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCanNew.receive_can_key_time = 0;
                                if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCanNew.iCanCar_button <= 255) {
                                        if (BaseCanNew.iCanCar_button == 1) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 2) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 3) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 8 || BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 11) {
                                            BaseCanNew.g_byKeyVal = 55;
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCanNew.receive_can_key_time++;
                                if (BaseCanNew.iCanCar_button == 3) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 8;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 4) {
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
                            Log.i(XFYXimaCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                XFYXimaCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(XFYXimaCan.TAG, "strCanVer: " + str);
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCanNew.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(XFYXimaCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCanNew.BIT_ON((SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData) / EventUtils.CARTYPE_OULANDE_NEW_HI, 7);
                            } else {
                                iBIT_ON = i / EventUtils.CARTYPE_OULANDE_NEW_HI;
                            }
                            BaseCanNew.sendBroadcastCanDataExtra(XFYXimaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String string;
                            String string2;
                            boolean z;
                            String string3;
                            Log.i(XFYXimaCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (XFYXimaCan.this.mAirSupplierID != 1) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                XFYXimaCan.this.mCarAirState.bAirOn = true;
                            } else {
                                XFYXimaCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XFYXimaCan.this.mCarAirState.bAcOn = true;
                            } else {
                                XFYXimaCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XFYXimaCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                XFYXimaCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XFYXimaCan.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                XFYXimaCan.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XFYXimaCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                XFYXimaCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XFYXimaCan.this.mCarAirState.bDualOn = true;
                            } else {
                                XFYXimaCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                XFYXimaCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                XFYXimaCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            Log.i(XFYXimaCan.TAG, "******bydata[3] *****: " + ((int) ((byte) (bydata[3] & 255))));
                            Log.i(XFYXimaCan.TAG, "mCarAirState.bMaxFrontOn: " + XFYXimaCan.this.mCarAirState.bMaxFrontOn);
                            if ((bydata[3] & 16) > 0) {
                                XFYXimaCan.this.mCarAirState.bRearOn = true;
                            } else {
                                XFYXimaCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                XFYXimaCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                XFYXimaCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                XFYXimaCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                XFYXimaCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                XFYXimaCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                XFYXimaCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                XFYXimaCan.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                XFYXimaCan.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            XFYXimaCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if ((bydata[7] & 4) > 0) {
                                XFYXimaCan.this.mCarAirState.bAcMax = true;
                            } else {
                                XFYXimaCan.this.mCarAirState.bAcMax = false;
                            }
                            XFYXimaCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            int i = bydata[5] & 255;
                            int i2 = bydata[6] & 255;
                            String string4 = "--";
                            if (XFYXimaCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (i == 0) {
                                    string3 = XFYXimaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i == 127) {
                                    string3 = XFYXimaCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string3 = i != 255 ? (((double) i) * 0.5d) + "°C" : "--";
                                }
                                string = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string3, XFYXimaCan.this.mbTmpUnitC);
                            } else if (i == 0) {
                                string = XFYXimaCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string = i != 255 ? i + "°F" : XFYXimaCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            XFYXimaCan.this.mCarAirState.m_byLeftTemp = string;
                            if (!XFYXimaCan.this.mCarAirState.bAirOn) {
                                XFYXimaCan.this.mCarAirState.m_byLeftTemp = "";
                            }
                            if (XFYXimaCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (i2 == 0) {
                                    string4 = XFYXimaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i2 == 127) {
                                    string4 = XFYXimaCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (i2 != 255) {
                                    string4 = (((double) i2) * 0.5d) + "°C";
                                }
                                string2 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string4, XFYXimaCan.this.mbTmpUnitC);
                            } else if (i2 == 0) {
                                string2 = XFYXimaCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = i2 != 255 ? i2 + "°F" : XFYXimaCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            XFYXimaCan.this.mCarAirState.m_byRighTemp = string2;
                            if (!XFYXimaCan.this.mCarAirState.bAirOn) {
                                XFYXimaCan.this.mCarAirState.m_byRighTemp = "";
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, XFYXimaCan.mAirDataold, 0, 8);
                            if (Arrays.equals(XFYXimaCan.this.mCarAirState.mAirData, XFYXimaCan.mAirDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(XFYXimaCan.mAirDataold, 0, XFYXimaCan.this.mCarAirState.mAirData, 0, 8);
                                z = true;
                            }
                            if (z) {
                                XFYXimaCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            byte b = bydata[3];
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            XFYXimaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(XFYXimaCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) XFYXimaCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) XFYXimaCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) XFYXimaCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) XFYXimaCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(XFYXimaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(XFYXimaCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 8) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) XFYXimaCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 8) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) XFYXimaCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 8) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) XFYXimaCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 8) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) XFYXimaCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(XFYXimaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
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
                                    Log.i(XFYXimaCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 21) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 22) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 135) {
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
                                } else if (BaseCanNew.iCanCar_button == 7) {
                                    if (BaseCanNew.receive_can_key_time == 10) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        XFYXimaCan.this.SendAvmMode(1);
                                    } else if (BaseCanNew.receive_can_key_time == 70) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        XFYXimaCan.this.SendAvmMode(2);
                                    }
                                } else if (BaseCanNew.iCanCar_button == 3) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 8;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 4) {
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
                            Log.i(XFYXimaCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                XFYXimaCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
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
                            Log.i(XFYXimaCan.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                XFYXimaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            XFYXimaCan.this.iCarSpeed = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            byte[] bArr = {(byte) XFYXimaCan.this.iCarSpeed, XFYXimaCan.this.byEngineSpeedH, XFYXimaCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            XFYXimaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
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
        if (this.mAirSupplierID != 1) {
            xfyAirBtnClickEvent(key);
        } else {
            bnrAirBtnClickEvent(key);
        }
    }

    private void bnrAirBtnClickEvent(int key) {
        if (key == 10) {
            sendBuickAirkey(16, (byte) 1);
            sendBuickAirkey(16, (byte) 0);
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

    private void xfyAirBtnClickEvent(int key) {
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
                    sendVWAirKey(11);
                    break;
                case 6:
                    sendVWAirKey(12);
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
        Log.i(TAG, "send AirKey key: " + key);
        sendXFYRichanAirKey(key);
    }

    public void sendXFYRichanAirKey(int key) {
        byte[] bArr = new byte[6];
        bArr[0] = 51;
        bArr[1] = 4;
        bArr[2] = (byte) (key & 255);
        bArr[3] = (byte) (mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 0;
        SendCmdLstToCanbus(bArr);
        mVWAirkeyState = !mVWAirkeyState;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void paraseAirDataFromBroadcast(byte[] bydata) {
        String strLoadTempText;
        String strLoadTempText2;
        Log.i(TAG, "OnHandleXfyCarAirInfo: " + EventUtils.bytesToHexString(bydata));
        if (bydata != null && bydata.length > 0) {
            int i = bydata[0] & 255;
            if (i == 0 || i == 255) {
                strLoadTempText = "";
            } else if (i == 16) {
                strLoadTempText = this.mContext.getString(R.string.lbl_lo);
            } else if (i == 80) {
                strLoadTempText = this.mContext.getString(R.string.lbl_hi);
            } else {
                int i2 = i * 5;
                strLoadTempText = Integer.toString(i2 / 10) + "." + Integer.toString(i2 % 10) + "°C";
            }
            if (mApp != null) {
                strLoadTempText = EventUtils.LoadTempText(mApp.getApplicationContext(), strLoadTempText, this.mbTmpUnitC);
            }
            this.mCarAirState.m_byLeftTemp = strLoadTempText;
            int i3 = bydata[1] & 255;
            if (i3 == 0 || i3 == 255) {
                strLoadTempText2 = "";
            } else if (i3 <= 16) {
                strLoadTempText2 = this.mContext.getString(R.string.lbl_lo);
            } else if (i3 >= 80) {
                strLoadTempText2 = this.mContext.getString(R.string.lbl_hi);
            } else {
                int i4 = i3 * 5;
                strLoadTempText2 = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
            }
            if (mApp != null) {
                strLoadTempText2 = EventUtils.LoadTempText(mApp.getApplicationContext(), strLoadTempText2, this.mbTmpUnitC);
            }
            this.mCarAirState.m_byRighTemp = strLoadTempText2;
            int i5 = bydata[2] & 15;
            this.mCarAirState.byFunStrength = i5;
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
            if (this.mCarType == 44 || this.mIsXFYCanBox) {
                if ((bydata[4] & 8) > 0) {
                    this.mCarAirState.bOutCircleOn = true;
                } else {
                    this.mCarAirState.bOutCircleOn = false;
                }
            } else {
                int i6 = bydata[5] & 3;
                if (i6 == 1) {
                    this.mCarAirState.bOutCircleOn = true;
                } else if (i6 != 2 && i6 == 3) {
                    this.mCarAirState.bOutCircleOn = false;
                } else {
                    this.mCarAirState.bOutCircleOn = false;
                }
            }
            if (this.mCarAirState.bAirOn) {
                return;
            }
            this.mCarAirState.bMaxFrontOn = false;
            this.mCarAirState.bHuaFenOn = false;
            this.mCarAirState.bAcMax = false;
            this.mCarAirState.bDualOn = false;
            this.mCarAirState.bAcOn = false;
            this.mCarAirState.bSmallAutoOn = false;
            this.mCarAirState.bFunDirectHead = false;
            this.mCarAirState.bFunDirectLevel = false;
            this.mCarAirState.bFunDirectFoot = false;
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
    }

    public void SendAvmMode(int iAvmMode) {
        byte[] bArr = {-58, 2, 2, 1};
        bArr[3] = (byte) iAvmMode;
        SendCmdLstToCanbus(bArr);
        Log.i(TAG, "SendAvmMode == " + iAvmMode);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendModeInfoToCan() {
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            this.miValidMode = mApp.getEvtService().getValidMode();
            Log.i(TAG, "****iValidMode**** == " + this.miValidMode);
            SendModeInfo(this.miValidMode);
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
            SendMediaInforToCan();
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
        if (iMode == 10 || iMode == 11) {
            this.mHandler.removeMessages(WHAT_SEND_CAN_MEDIA_INFO_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_MEDIA_INFO_EVT, 3000L);
        } else {
            this.mHandler.removeMessages(WHAT_SEND_CAN_MEDIA_INFO_EVT);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0118  */
    /* JADX WARN: Code duplicated, block: B:28:0x0119  */
    /* JADX WARN: Code duplicated, block: B:34:0x012e A[Catch: RemoteException -> 0x0172, TryCatch #0 {RemoteException -> 0x0172, blocks: (B:3:0x0002, B:5:0x0006, B:7:0x000e, B:10:0x0020, B:14:0x00a5, B:17:0x00b3, B:19:0x00b9, B:20:0x00bd, B:25:0x00e1, B:29:0x011a, B:31:0x0120, B:33:0x0126, B:37:0x014f, B:34:0x012e, B:36:0x0134, B:21:0x00bf, B:23:0x00c5), top: B:42:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0134 A[Catch: RemoteException -> 0x0172, TryCatch #0 {RemoteException -> 0x0172, blocks: (B:3:0x0002, B:5:0x0006, B:7:0x000e, B:10:0x0020, B:14:0x00a5, B:17:0x00b3, B:19:0x00b9, B:20:0x00bd, B:25:0x00e1, B:29:0x011a, B:31:0x0120, B:33:0x0126, B:37:0x014f, B:34:0x012e, B:36:0x0134, B:21:0x00bf, B:23:0x00c5), top: B:42:0x0002 }] */
    public void SendMediaInforToCan() {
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
                byte[] bArr = {-64, 8, 8, -1, 0, 0, 0, 0, 0, 0};
                bArr[4] = (byte) (validCurTrack & 255);
                bArr[5] = (byte) ((validCurTrack >> 8) & 255);
                bArr[6] = (byte) (validTotTrack & 255);
                bArr[7] = (byte) ((validTotTrack >> 8) & 255);
                bArr[8] = (byte) minFromPosition;
                bArr[9] = (byte) secFromPosition;
                SendCmdLstToCanbus(bArr);
                String validModeTitleAllInfor = mApp.getEvtService().getValidModeTitleAllInfor();
                String str = "";
                if (validModeTitleAllInfor == null) {
                    validModeTitleAllInfor = "";
                }
                int length2 = validModeTitleAllInfor.length();
                String str2 = EnvironmentCompat.MEDIA_UNKNOWN;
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
                    bArr2[0] = 112;
                    bArr2[1] = (byte) ((validModeTitleAllInfor.length() * 2) + 1);
                    bArr2[2] = 17;
                    ArrayCopyUtil.arraycopy(stringToUnicode0(validModeTitleAllInfor), 0, bArr2, 3, validModeTitleAllInfor.length() * 2);
                    SendCmdLstToCanbus(bArr2);
                    bArr2[0] = 113;
                    SendCmdLstToCanbus(bArr2);
                    validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                    if (validModeArtistAllInfor == null) {
                        str = validModeArtistAllInfor;
                    }
                    if (str.length() <= 0 && str.length() <= 14) {
                        length3 = str.length() * 2;
                        str2 = str;
                    } else if (str.length() > 14) {
                        str2 = str.substring(0, 12) + "..";
                        length3 = str2.length() * 2;
                    }
                    byte[] bArr3 = new byte[length3 + 3];
                    bArr3[0] = 114;
                    bArr3[1] = (byte) ((str2.length() * 2) + 1);
                    bArr3[2] = 17;
                    ArrayCopyUtil.arraycopy(stringToUnicode0(str2), 0, bArr3, 3, str2.length() * 2);
                    SendCmdLstToCanbus(bArr3);
                }
                i = length * 2;
                byte[] bArr4 = new byte[i + 3];
                bArr4[0] = 112;
                bArr4[1] = (byte) ((validModeTitleAllInfor.length() * 2) + 1);
                bArr4[2] = 17;
                ArrayCopyUtil.arraycopy(stringToUnicode0(validModeTitleAllInfor), 0, bArr4, 3, validModeTitleAllInfor.length() * 2);
                SendCmdLstToCanbus(bArr4);
                bArr4[0] = 113;
                SendCmdLstToCanbus(bArr4);
                validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                if (validModeArtistAllInfor == null) {
                    str = validModeArtistAllInfor;
                }
                if (str.length() <= 0) {
                    if (str.length() > 14) {
                        str2 = str.substring(0, 12) + "..";
                        length3 = str2.length() * 2;
                    }
                } else if (str.length() > 14) {
                    str2 = str.substring(0, 12) + "..";
                    length3 = str2.length() * 2;
                }
                byte[] bArr5 = new byte[length3 + 3];
                bArr5[0] = 114;
                bArr5[1] = (byte) ((str2.length() * 2) + 1);
                bArr5[2] = 17;
                ArrayCopyUtil.arraycopy(stringToUnicode0(str2), 0, bArr5, 3, str2.length() * 2);
                SendCmdLstToCanbus(bArr5);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public static byte[] stringToUnicode0(String s) {
        byte[] bArr = new byte[s.length() * 2];
        for (int i = 0; i < s.length(); i++) {
            char cCharAt = s.charAt(i);
            int i2 = i * 2;
            bArr[i2 + 1] = (byte) ((cCharAt >> '\b') & 255);
            bArr[i2] = (byte) (cCharAt & 255);
        }
        return bArr;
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

    public void SendPhoneInfo() {
        byte[] bArr = {-59, 1, 0};
        int i = 0;
        if (mApp != null && mApp.getEvtService() != null) {
            try {
                int i2 = mApp.getEvtService().GetBTStatus() == 4 ? 1 : 0;
                try {
                    if (mApp.getEvtService().GetBTStatus() == 5 || mApp.getEvtService().GetBTStatus() == 6) {
                        i = 1;
                    } else if (mApp.getEvtService().GetBTStatus() == 3) {
                        i = 2;
                    }
                } catch (RemoteException e) {
                    e = e;
                    i = i2;
                    e.printStackTrace();
                }
            } catch (RemoteException e2) {
                e = e2;
            }
        }
        bArr[2] = (byte) i;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void onLocalChange() {
        if (this.mProvider == null) {
            return;
        }
        byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 2, 0, 0};
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SET_LANGUAGE_KEY, 0);
        if (recordInteger == 8 || recordInteger == 9) {
            bArr[3] = 0;
        } else {
            bArr[3] = 1;
        }
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendSysRTCTimerToCan() {
        byte[] bArr = {-58, 4, 1, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[3] = (byte) calendar.get(11);
        bArr[4] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendSysRTCTimerToCanRZC() {
        byte[] bArr = {EventUtils.MCU_KEY_RAIDO_BND, 3, 1, 0, 1};
        Calendar calendar = Calendar.getInstance();
        bArr[3] = (byte) calendar.get(11);
        bArr[2] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }
}
