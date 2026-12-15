package com.szchoiceway.canbus.XianDai;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.View;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class XPXianDaiCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_AVM_INFO_CMD = 80;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_SPEED_CMD = 22;
    public static final byte CAN_FRONT_RADAR_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_OUTSIDE_TEMP_CMD = 39;
    public static final byte CAN_REAR_RADAR_CMD = 34;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_INFO_CMD = 38;
    private static final String TAG = "XPXianDaiCan";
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
    public void btnClickEvent(int key) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_ix45;
    }

    public XPXianDaiCan(Context context) {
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
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.XianDai.XPXianDaiCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    XPXianDaiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    XPXianDaiCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != XPXianDaiCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                if (XPXianDaiCan.this.bFirstPowerOn) {
                    XPXianDaiCan.this.bFirstPowerOn = false;
                    XPXianDaiCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    XPXianDaiCan.this.LoadCanSndSet();
                    XPXianDaiCan.this.sendOldCrownAmp();
                    XPXianDaiCan.this.sendQToCanbnr((byte) 39);
                    XPXianDaiCan.this.sendQToCanbnr((byte) 80);
                }
                XPXianDaiCan.this.LoadCanSndSet();
                XPXianDaiCan.this.sendOldCrownAmp();
                removeMessages(XPXianDaiCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                sendEmptyMessageDelayed(XPXianDaiCan.WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            }
        };
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 30;
        iArr[2] = 90;
        iArr[3] = 120;
        iArr[4] = 160;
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
        this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.XianDai.XPXianDaiCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    XPXianDaiCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.XianDai.XPXianDaiCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                XPXianDaiCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(XPXianDaiCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 22) {
                                OnHandleCanSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 39) {
                                OnHandleCanOutSideTempCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b != 80) {
                                switch (b) {
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        OnHandleCanAirCmd(bydata);
                                        break;
                                    case 34:
                                        OnHandleCanRearRadarInfoCmd(bydata);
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
                            OnHandleCan360InfoCmd(bydata);
                        }

                        public void OnHandleCan360InfoCmd(byte[] bydata) {
                            Log.i(XPXianDaiCan.TAG, "OnHandleCan360InfoCmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent(EventUtils.ZXW_ACTION_CAR_360_EVT);
                            intent.putExtra(EventUtils.ZXW_ACTION_CAR_360_EVT_DATA, bydata);
                            XPXianDaiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanOutSideTempCmd(byte[] bydata) {
                            int i;
                            Log.i(XPXianDaiCan.TAG, "OnHandleCanOutSideTempCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                i = ((bydata[3] & 255) - 255) - 1;
                            } else {
                                i = bydata[3];
                            }
                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                            XPXianDaiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanRearRadarInfoCmd(byte[] bydata) {
                            for (int i = 3; i < 7; i++) {
                                byte b = bydata[i];
                                if (b < 4 && b >= 0) {
                                    BaseCanNew.m_stBackRadarInfo[i - 3] = (byte) XPXianDaiCan.this.iRadarArray[b];
                                } else {
                                    BaseCanNew.m_stBackRadarInfo[i - 3] = (byte) XPXianDaiCan.this.iRadarArray[0];
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(XPXianDaiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanSpeedInfoCmd(byte[] bydata) {
                            Log.i(XPXianDaiCan.TAG, "OnHandleCanSpeedInfoCmd: " + bydata);
                            XPXianDaiCan xPXianDaiCan = XPXianDaiCan.this;
                            stBasicInfo stbasicinfo = XPXianDaiCan.m_stBasicInfo;
                            int i = (((bydata[4] & 255) * 256) + (bydata[3] & 255)) / 16;
                            stbasicinfo.iSpeedVal = i;
                            xPXianDaiCan.iCarSpeed = i;
                            byte[] bArr = {(byte) XPXianDaiCan.this.iCarSpeed, XPXianDaiCan.this.byEngineSpeedH, XPXianDaiCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            XPXianDaiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            for (int i = 3; i < 7; i++) {
                                byte b = bydata[i];
                                if (b < 4 && b >= 0) {
                                    BaseCanNew.m_stHeadRadarInfo[i - 3] = (byte) XPXianDaiCan.this.iRadarArray[b];
                                } else {
                                    BaseCanNew.m_stHeadRadarInfo[i - 3] = (byte) XPXianDaiCan.this.iRadarArray[0];
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(XPXianDaiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(XPXianDaiCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(XPXianDaiCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 15) {
                                            BaseCanNew.g_byKeyVal = 1;
                                        } else if (BaseCanNew.iCanCar_button == 16) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 18) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 48) {
                                            BaseCanNew.g_byKeyVal = EventUtils.CARTYPE_TOYOTA_ALPHA_HI;
                                        } else if (BaseCanNew.iCanCar_button == 49) {
                                            BaseCanNew.g_byKeyVal = 55;
                                        } else if (BaseCanNew.iCanCar_button == 50) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 51 || BaseCanNew.iCanCar_button == 52) {
                                            BaseCanNew.g_byKeyVal = 20;
                                        } else if (BaseCanNew.iCanCar_button == 53) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 54) {
                                            BaseCanNew.g_byKeyVal = 14;
                                        } else if (BaseCanNew.iCanCar_button == 55) {
                                            BaseCanNew.g_byKeyVal = 242;
                                        } else if (BaseCanNew.iCanCar_button == 56) {
                                            BaseCanNew.g_byKeyVal = 59;
                                        } else if (BaseCanNew.iCanCar_button == 57 || BaseCanNew.iCanCar_button == 65) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 58 || BaseCanNew.iCanCar_button == 66) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 59 || BaseCanNew.iCanCar_button == 64) {
                                            BaseCanNew.g_byKeyVal = 1;
                                        } else if (BaseCanNew.iCanCar_button == 131) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 132) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 133) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 134) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button != 135) {
                                            if (BaseCanNew.iCanCar_button == 136) {
                                                BaseCanNew.g_byKeyVal = 16;
                                            } else if (BaseCanNew.iCanCar_button == 137) {
                                                BaseCanNew.g_byKeyVal = 17;
                                            } else if (BaseCanNew.iCanCar_button == 138) {
                                                BaseCanNew.g_byKeyVal = 18;
                                            } else if (BaseCanNew.iCanCar_button == 139) {
                                                BaseCanNew.g_byKeyVal = 19;
                                            }
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            } else {
                                byte b = bydata[4];
                            }
                            int i = bydata[3] & 255;
                            if (i == 60 || i == 129 || i == 138) {
                                BaseCanNew.g_byKeyVal = 18;
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.iCanCar_button = 0;
                            } else if (i == 61 || i == 130 || i == 139) {
                                BaseCanNew.g_byKeyVal = 19;
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.iCanCar_button = 0;
                            } else if (i == 62) {
                                BaseCanNew.g_byKeyVal = 2;
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.iCanCar_button = 0;
                            } else if (i == 63) {
                                BaseCanNew.g_byKeyVal = 3;
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.iCanCar_button = 0;
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(XPXianDaiCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                XPXianDaiCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) (bydata[4] & 248);
                            if ((bydata[4] & 2) > 0) {
                                XPXianDaiCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                XPXianDaiCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[4] & 1) > 0) {
                                XPXianDaiCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                XPXianDaiCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                XPXianDaiCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                XPXianDaiCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                XPXianDaiCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                XPXianDaiCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                XPXianDaiCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                XPXianDaiCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                XPXianDaiCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                XPXianDaiCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (XPXianDaiCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (XPXianDaiCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (XPXianDaiCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (XPXianDaiCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (XPXianDaiCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (XPXianDaiCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2) & 255);
                            }
                            Log.i(XPXianDaiCan.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                XPXianDaiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(XPXianDaiCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            Log.i(XPXianDaiCan.TAG, "******mAirSupplierID*****: " + XPXianDaiCan.this.mAirSupplierID);
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                XPXianDaiCan.this.mCarAirState.bAirOn = true;
                            } else {
                                XPXianDaiCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XPXianDaiCan.this.mCarAirState.bAcOn = true;
                            } else {
                                XPXianDaiCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XPXianDaiCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                XPXianDaiCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XPXianDaiCan.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                XPXianDaiCan.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XPXianDaiCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                XPXianDaiCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XPXianDaiCan.this.mCarAirState.bDualOn = true;
                            } else {
                                XPXianDaiCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                XPXianDaiCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                XPXianDaiCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                XPXianDaiCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                XPXianDaiCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                XPXianDaiCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                XPXianDaiCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                XPXianDaiCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                XPXianDaiCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                XPXianDaiCan.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                XPXianDaiCan.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            XPXianDaiCan.this.mCarAirState.byMaxFunStrengthStall = 8;
                            XPXianDaiCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if ((bydata[8] & 128) > 0) {
                                XPXianDaiCan.this.mCarAirState.bRearLock = true;
                            } else {
                                XPXianDaiCan.this.mCarAirState.bRearLock = false;
                            }
                            XPXianDaiCan.this.mCarAirState.byRearFunStrength = bydata[8] & 15;
                            switchAirTemp(bydata[5] & 255, bydata[6] & 255, 0, 0);
                            if (Arrays.equals(XPXianDaiCan.mAirDataold, bydata)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 0, XPXianDaiCan.mAirDataold, 0, 9);
                            }
                            Log.i(XPXianDaiCan.TAG, "OnHandleCanAirCmd: " + z);
                            if (z) {
                                XPXianDaiCan.this.mBaseHandler.sendEmptyMessage(4096);
                                if (XPXianDaiCan.this.mCarAirState.bSmallAutoOn) {
                                    return;
                                }
                                XPXianDaiCan.this.mBaseHandler.sendEmptyMessage(4099);
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String string;
                            String string2;
                            if (leftTemp == 0) {
                                string = XPXianDaiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 30) {
                                string = XPXianDaiCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (leftTemp <= 0 || leftTemp >= 30) ? "" : ((((double) leftTemp) * 0.5d) + 17.0d) + "°C";
                            }
                            if (!XPXianDaiCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            XPXianDaiCan.this.mCarAirState.m_byLeftTemp = string;
                            if (rightTemp == 0) {
                                string2 = XPXianDaiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 30) {
                                string2 = XPXianDaiCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = (rightTemp <= 0 || rightTemp >= 30) ? "" : ((((double) rightTemp) * 0.5d) + 17.0d) + "°C";
                            }
                            if (!XPXianDaiCan.this.mCarAirState.bAirOn) {
                                string2 = "";
                            }
                            XPXianDaiCan.this.mCarAirState.m_byRighTemp = string2;
                            XPXianDaiCan.this.mCarAirState.m_byRearLeftTemp = "";
                            XPXianDaiCan.this.mCarAirState.m_byRearRighTemp = "";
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
                    byte[] bArr2 = new byte[length + 2];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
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
    public void onLocalChange() {
        byte[] bArr = {-58, 8, 2, 0, 0, 0, 0, 0, 0, 0};
        if (isLunarSetting()) {
            bArr[3] = 1;
        } else {
            bArr[3] = 2;
        }
        SendCmdLstToCanbus(bArr);
    }

    void LoadCanSndSet() {
        if (this.mProvider != null) {
            m_stBasicInfo.iVolume = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            m_stBasicInfo.iBalance = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 7);
            m_stBasicInfo.iFader = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 7);
            m_stBasicInfo.iBass = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 10);
            m_stBasicInfo.iMiddle = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 10);
            m_stBasicInfo.iTreble = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 10);
        }
    }

    public void sendOldCrownAmp() {
        byte[] bArr = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 10, 10, 10, 10, 10};
        if (m_stBasicInfo.bAmplifier) {
            bArr[2] = 0;
        } else {
            bArr[2] = 0;
        }
        bArr[3] = (byte) m_stBasicInfo.iFader;
        bArr[4] = (byte) m_stBasicInfo.iBalance;
        bArr[5] = (byte) m_stBasicInfo.iTreble;
        bArr[6] = (byte) m_stBasicInfo.iMiddle;
        bArr[7] = (byte) m_stBasicInfo.iBass;
        SendCmdLstToCanbus(bArr);
        Log.i(TAG, "sendOldCrownAmp:" + EventUtils.bytesToHexString(bArr));
        byte[] bArr2 = {-60, 1, 0};
        if (m_stBasicInfo.iVolume == 0) {
            bArr2[2] = -128;
        } else {
            bArr2[2] = (byte) m_stBasicInfo.iVolume;
        }
        SendCmdLstToCanbus(bArr2);
    }

    public void sendQToCanbnr(byte byItem) {
        byte[] bArr = {-112, 1, 38};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
    }
}
