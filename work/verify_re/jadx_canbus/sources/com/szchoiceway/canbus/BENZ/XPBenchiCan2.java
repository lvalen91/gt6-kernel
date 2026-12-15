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
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class XPBenchiCan2 extends BaseCanNew {
    public static final byte CAN_CAR_DOOR_CMD = 36;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 22;
    public static final byte CAN_FRONT_RADAR_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_REAR_RADAR_CMD = 34;
    public static final byte CAN_VISION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_INFO_CMD = 41;
    private static final String TAG = "XPBenchiCan2";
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
    public static com.szchoiceway.canbus.FengTian.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FengTian.stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_camry_low;
    }

    public XPBenchiCan2(Context context) {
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
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.XPBenchiCan2.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    XPBenchiCan2.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    XPBenchiCan2.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i == XPBenchiCan2.WHAT_SEND_CAN_SYS_TIME_EVT && XPBenchiCan2.this.bFirstPowerOn) {
                    XPBenchiCan2.this.bFirstPowerOn = false;
                    XPBenchiCan2.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    XPBenchiCan2.this.sendQToCan((byte) 36);
                    XPBenchiCan2.this.sendQToCan((byte) 48);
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
    public void initView() {
        super.initView();
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 4, 0, 0, 0, 0};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.XPBenchiCan2.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    XPBenchiCan2.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.XPBenchiCan2.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                XPBenchiCan2.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(XPBenchiCan2.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 32) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 36) {
                                OnHandleCanBasicStatusCmd(bydata);
                            } else if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
                            } else {
                                if (b != 48) {
                                    return;
                                }
                                OnHandleCanVersionCmd(bydata);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(XPBenchiCan2.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = (SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData) / 29;
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON(i / 29, 7);
                            }
                            if (BaseCanNew.mApp != null) {
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(XPBenchiCan2.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(XPBenchiCan2.TAG, "Can key Num WT== " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                XPBenchiCan2.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(XPBenchiCan2.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                XPBenchiCan2.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                XPBenchiCan2.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XPBenchiCan2.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                XPBenchiCan2.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XPBenchiCan2.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                XPBenchiCan2.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XPBenchiCan2.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                XPBenchiCan2.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XPBenchiCan2.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                XPBenchiCan2.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XPBenchiCan2.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                XPBenchiCan2.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (XPBenchiCan2.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (XPBenchiCan2.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (XPBenchiCan2.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (XPBenchiCan2.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (XPBenchiCan2.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (XPBenchiCan2.m_stBasicInfo.bFrontCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2) & 255);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                XPBenchiCan2.this.mContext.sendBroadcast(intent);
                            }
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

    public static com.szchoiceway.canbus.FengTian.stBasicInfo GetstBasicInfo() {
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendModeInfoToCan() {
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
                boolean zIsMuteOn = mApp.getEvtService().IsMuteOn();
                if (validMode == 7) {
                    byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 9, 9, -1, -1, -1, -1, -1, 2, -1, -1};
                    if (zIsMuteOn) {
                        bArr[8] = (byte) (bArr[8] | 8);
                    } else {
                        bArr[8] = (byte) (bArr[8] | 0);
                    }
                    if (this.mBTConnectState >= 3) {
                        bArr[8] = (byte) (bArr[8] | 4);
                    } else {
                        bArr[8] = (byte) (bArr[8] | 0);
                    }
                    SendCmdLstToCanbus(bArr);
                    return;
                }
                byte[] bArr2 = {EventUtils.CMD_DISC_AUTO_IN, 9, 4, -1, -1, 0, 0, -1, 0, 0, 0};
                int i = validCurTrack & 255;
                bArr2[5] = (byte) (i << 8);
                bArr2[6] = (byte) i;
                bArr2[9] = (byte) (minFromPosition & 255);
                bArr2[10] = (byte) (secFromPosition & 255);
                if (zIsMuteOn) {
                    bArr2[8] = (byte) (bArr2[8] | 8);
                } else {
                    bArr2[8] = (byte) (bArr2[8] | 0);
                }
                if (this.mBTConnectState >= 3) {
                    bArr2[8] = (byte) (bArr2[8] | 4);
                } else {
                    bArr2[8] = (byte) (bArr2[8] | 0);
                }
                SendCmdLstToCanbus(bArr2);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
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
}
