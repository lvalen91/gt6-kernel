package com.szchoiceway.canbus.FordCanbus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class PAFordCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_AIR_REAR_INFO_CMD = 49;
    public static final byte CAN_AMBIENT_LIGHT_INFO_CMD_CK = 95;
    public static final byte CAN_CAR_DOOR_INFO_CMD = 36;
    public static final byte CAN_CAR_MAIN_VOL_CMD = 42;
    public static final byte CAN_CAR_SOURCE_CMD = 43;
    public static final byte CAN_CAR_SPEED_CMD = 40;
    public static final byte CAN_FRONT_RADAR_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_MIC_SELECT_INFO_CMD_CK = 93;
    public static final byte CAN_OUTSIDE_TEMP_CMD = 39;
    public static final byte CAN_REAR_RADAR_CMD = 34;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 41;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final String TAG = "PAFordCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4153;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_NEW_AIR_INFO_EVT = 4163;
    private static final int WHAT_CONNETED_CAN_EVT = 4152;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_NOTIFY_SEND_UPDATE_EVT = 4151;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_MEDIA_INRO_EVT = 4150;
    private static long mCurTick;
    private boolean bPower;
    private boolean bPowerWakeUp;
    int downUpState;
    private int iCurMode;
    private int iCurRearMode;
    public int iHostBtnKey;
    public int[] iRadarArray;
    boolean mFirstSetTime;
    private Handler mHandler;
    private SysInforModule mModelInfo;
    private String mOusideTempOld;
    private int mOutSideTempOld;
    int mScreenHeight;
    int mScreenWidth;
    int mX;
    int mXpos;
    int mY;
    int mYpos;
    private RelativeLayout mlytRearAir;
    private static byte[] mAirDataold = new byte[10];
    private static byte[] mAirRearDataold = new byte[10];
    public static com.szchoiceway.canbus.FocusCanbus.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FocusCanbus.stBasicInfo();

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_ford_pa;
    }

    public PAFordCan(Context context) {
        super(context);
        this.iRadarArray = new int[9];
        this.mOutSideTempOld = -1;
        this.mModelInfo = new SysInforModule();
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
        this.iHostBtnKey = 0;
        this.bPower = false;
        this.bPowerWakeUp = false;
        this.mFirstSetTime = true;
        this.mOusideTempOld = "";
        this.mlytRearAir = null;
        this.iCurMode = 0;
        this.iCurRearMode = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.PAFordCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 508) {
                    if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1 && BaseCanNew.iCanCar_button <= 255) {
                        if (BaseCanNew.iCanCar_button == 1) {
                            BaseCanNew.g_byKeyVal = 18;
                        } else if (BaseCanNew.iCanCar_button == 2) {
                            BaseCanNew.g_byKeyVal = 19;
                        } else if (BaseCanNew.iCanCar_button == 3) {
                            BaseCanNew.g_byKeyVal = 7;
                        } else if (BaseCanNew.iCanCar_button == 4) {
                            BaseCanNew.g_byKeyVal = 8;
                        }
                    }
                    if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1 && BaseCanNew.g_byKeyVal != 0) {
                        Log.i(PAFordCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                        if (BaseCanNew.mApp != null) {
                            PAFordCan pAFordCan = PAFordCan.this;
                            pAFordCan.sendBroadcastCanKeyExtra(pAFordCan.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                        }
                        BaseCanNew.g_byKeyVal = 0;
                    }
                    removeMessages(508);
                    sendEmptyMessageDelayed(508, 200L);
                    return;
                }
                if (i == 4096) {
                    PAFordCan.this.refreshAirUI();
                    return;
                }
                if (i == 4102) {
                    byte[] bArr = {-53, 1, 0};
                    if (PAFordCan.this.mBTConnectState == 6) {
                        bArr[2] = 3;
                    } else if (PAFordCan.this.mBTConnectState == 5) {
                        bArr[2] = 1;
                    } else if (PAFordCan.this.mBTConnectState == 4) {
                        bArr[2] = 2;
                    } else {
                        bArr[2] = 0;
                    }
                    PAFordCan.this.SendCmdLstToCanbus(bArr);
                    return;
                }
                if (i == PAFordCan.WHAT_CAN_NEW_AIR_INFO_EVT) {
                    Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                    intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, PAFordCan.this.mCarAirState);
                    PAFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    return;
                }
                if (i == 4146) {
                    Intent intent2 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent2.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    PAFordCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                    PAFordCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != PAFordCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                PAFordCan.this.mHandler.removeMessages(PAFordCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                PAFordCan.this.mHandler.sendEmptyMessageDelayed(PAFordCan.WHAT_SEND_CAN_SYS_TIME_EVT, 4000L);
                if (PAFordCan.this.bFirstPowerOn) {
                    PAFordCan.this.bFirstPowerOn = false;
                    PAFordCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    PAFordCan.this.sendQToCan((byte) 33);
                    PAFordCan.this.sendQToCan((byte) 49);
                    PAFordCan.this.sendQToCan((byte) 36);
                    PAFordCan.this.sendQToCan((byte) 39);
                    PAFordCan.this.sendQToCan((byte) 41);
                    PAFordCan.this.sendQToCan((byte) 42);
                    PAFordCan.this.sendQToCan((byte) 43);
                    PAFordCan.this.sendQToCan((byte) 48);
                    PAFordCan.this.sendQToCan((byte) 95);
                    byte[] bArr2 = {-55, 1, 0};
                    if (PAFordCan.this.mProvider.getRecordInteger(SysProviderOpt.SET_CAR_TOUCH_ORIGIN_KEY, 0) == 1) {
                        bArr2[2] = 1;
                    } else {
                        bArr2[2] = 0;
                    }
                    PAFordCan.this.SendCmdLstToCanbus(bArr2);
                    byte[] bArr3 = {-48, 3, 0, 0, 0};
                    if (PAFordCan.this.mCarType == 162 || PAFordCan.this.mCarType == 161) {
                        bArr3[2] = 2;
                    }
                    bArr3[3] = 2;
                    if (PAFordCan.this.mCarType == 162) {
                        bArr3[4] = 4;
                    } else if (PAFordCan.this.mCarType == 161) {
                        bArr3[4] = 2;
                    }
                    PAFordCan.this.SendCmdLstToCanbus(bArr3);
                }
            }
        };
        startProcessCmdThread();
        registerReceiver();
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 1;
        iArr[2] = 30;
        iArr[3] = 40;
        iArr[4] = 50;
        iArr[5] = 60;
        iArr[6] = 80;
        iArr[7] = 110;
        iArr[8] = 120;
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        unregister2Receiver();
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
            this.bAccAnimStatus = true;
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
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

    private void initCamryView() {
        Log.i(TAG, "initCamryView");
        if (this.mCarAirView == null) {
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        Log.i(TAG, "btnClickEvent key =" + key);
        if (key == 12) {
            sendCarAirKey((byte) 3);
            return;
        }
        if (key == 37) {
            sendCarAirKey((byte) 23);
            return;
        }
        if (key == 49) {
            sendCarAirKey((byte) 96);
            return;
        }
        if (key == 104) {
            sendCarAirKey((byte) 97);
            return;
        }
        if (key == 100) {
            sendCarAirKey((byte) 80);
            return;
        }
        if (key != 101) {
            switch (key) {
                case 0:
                    sendCarAirKey((byte) 16);
                    break;
                case 1:
                    sendCarAirKey((byte) 8);
                    break;
                case 2:
                    sendCarAirKey((byte) 9);
                    break;
                case 3:
                    sendCarAirKey((byte) 4);
                    break;
                case 4:
                    sendCarAirKey((byte) 5);
                    break;
                case 5:
                    sendCarAirKey((byte) 6);
                    break;
                case 6:
                    sendCarAirKey((byte) 7);
                    break;
                case 7:
                    sendCarAirKey((byte) 2);
                    break;
                case 8:
                    sendCarAirKey((byte) 1);
                    break;
                case 9:
                    sendCarAirKey((byte) 18);
                    break;
                case 10:
                    sendCarAirKey((byte) 15);
                    break;
                default:
                    switch (key) {
                        case 15:
                            sendCarAirKey((byte) 17);
                            break;
                        case 16:
                            sendCarAirKey((byte) 14);
                            break;
                        case 17:
                            sendCarAirKey((byte) 21);
                            break;
                        case 18:
                            sendCarAirKey((byte) 19);
                            break;
                        case 19:
                            sendCarAirKey((byte) 22);
                            break;
                        case 20:
                            sendCarAirKey((byte) 20);
                            break;
                        case 21:
                            sendCarAirKey((byte) 13);
                            break;
                        case 22:
                            sendCarAirKey((byte) 10);
                            break;
                        case 23:
                            sendCarAirKey((byte) 11);
                            break;
                        case 24:
                            sendCarAirKey((byte) 12);
                            break;
                        default:
                            switch (key) {
                                case 28:
                                    sendCarAirKey((byte) 72);
                                    break;
                                case 29:
                                    sendCarAirKey((byte) 73);
                                    break;
                                case 30:
                                    sendCarAirKey((byte) 68);
                                    break;
                                case 31:
                                    sendCarAirKey((byte) 69);
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        sendCarAirKey((byte) 74);
    }

    public void sendCarAirKey(byte key) {
        Log.i(TAG, "sendCarAirKey key = " + ((int) key));
        byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 2, 0, 0};
        bArr[2] = key;
        SendCmdLstToCanbus(bArr);
    }

    public void sendCarRearAirKey(byte key, byte keystatus) {
        byte[] bArr = {119, 2, 1, 1};
        bArr[2] = key;
        bArr[3] = keystatus;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void WgtSetShowHide(int iResID, boolean bShow) {
        View viewFindViewById;
        if (this.mCarAirView == null || (viewFindViewById = this.mCarAirView.findViewById(iResID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
        intentFilter.addAction("com.szchoiceway.ACTION_VOICE_CTRL");
        this.mContext.registerReceiver(this.mModelInfo, intentFilter);
    }

    public void unregister2Receiver() {
        this.mContext.unregisterReceiver(this.mModelInfo);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                PAFordCan.this.mX = intent.getIntExtra("xx", 0);
                PAFordCan.this.mY = intent.getIntExtra("yy", 0);
                PAFordCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                PAFordCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                PAFordCan.this.downUpState = intent.getIntExtra("State", 0);
                PAFordCan pAFordCan = PAFordCan.this;
                pAFordCan.mXpos = (int) (((((double) pAFordCan.mX) * 1.0d) / ((double) PAFordCan.this.mScreenWidth)) * 800.0d);
                PAFordCan pAFordCan2 = PAFordCan.this;
                pAFordCan2.mYpos = (int) (((((double) pAFordCan2.mY) * 1.0d) / ((double) PAFordCan.this.mScreenHeight)) * 480.0d);
                PAFordCan pAFordCan3 = PAFordCan.this;
                pAFordCan3.sendTouchPosPAFord(pAFordCan3.mXpos, PAFordCan.this.mYpos, PAFordCan.this.downUpState);
                return;
            }
            if (action.equals("com.szchoiceway.ACTION_VOICE_CTRL")) {
                try {
                    PAFordCan.this.startVoiceCtrl(intent);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleBTStateEvent() {
        this.mHandler.sendEmptyMessage(4102);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleMCUButtonKeyEvent(int iKey, int ikeyState) {
        Log.i(TAG, "handleMCUButtonKeyEvent iKey ikeyState = " + iKey + " | " + ikeyState);
        if (ikeyState != 1 && ikeyState != 2) {
            if (ikeyState == 0) {
                sendFordKeyCmd(this.iHostBtnKey, 0);
                return;
            }
            return;
        }
        if (iKey == 2) {
            this.iHostBtnKey = 1;
        } else if (iKey == 3) {
            this.iHostBtnKey = 2;
        } else if (iKey == 4) {
            this.iHostBtnKey = 85;
        }
        if (ikeyState == 1) {
            sendFordKeyCmd(this.iHostBtnKey, 1);
        } else if (ikeyState == 2) {
            sendFordKeyCmd(this.iHostBtnKey, 2);
        }
    }

    public void startVoiceCtrl(Intent intent) {
        String stringExtra = intent.getStringExtra("VoiceKeyWord");
        intent.getFloatExtra("VoiceParam", 0.0f);
        if (stringExtra == null || stringExtra.length() == 0) {
            return;
        }
        Log.i(TAG, "startVoiceCtrl: " + stringExtra);
        if (stringExtra.equals("awake")) {
            SendCmdLstToCanbus(new byte[]{-52, 1, 1});
        } else if (stringExtra.equals("asleep")) {
            SendCmdLstToCanbus(new byte[]{-52, 1, 0});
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
            if (validMode == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue()) {
                bFirstRecAir = true;
                this.mHandler.sendEmptyMessage(WHAT_CAN_NEW_AIR_INFO_EVT);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {-64, 2, 1, 1};
        if (iMode == 1) {
            bArr[2] = 1;
            bArr[3] = 1;
        } else if (iMode == 40) {
            bArr[2] = 7;
            bArr[3] = 48;
        } else if (iMode == 6) {
            bArr[2] = 5;
            bArr[3] = 64;
        } else if (iMode == 7) {
            bArr[2] = 11;
            bArr[3] = 64;
        } else if (iMode == 10) {
            bArr[2] = 8;
            bArr[3] = 33;
        } else if (iMode == 11) {
            bArr[2] = 8;
            bArr[3] = 17;
        }
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 2, 33, 0};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onStartActivity(int iMode) {
        Log.i(TAG, "onStartActivity = " + iMode);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FordCanbus.PAFordCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    PAFordCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.PAFordCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                PAFordCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                ProcessCmd(bArr);
                            } catch (Exception e) {
                                Log.i(PAFordCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void ProcessCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 49) {
                                OnHandleCanRearAirCmd(bydata);
                                return;
                            }
                            if (b == 93) {
                                OnHandleCkMICSelectInfoCmd(bydata);
                                return;
                            }
                            if (b != 95) {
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
                                        OnHandleCanBasicCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 39:
                                                OnHandleOutSideCmd(bydata);
                                                break;
                                            case 40:
                                                OnHandleCanSpeedInfoCmd(bydata);
                                                break;
                                            case 41:
                                                OnHandleCanWheelTrackCmd(bydata);
                                                break;
                                            case 42:
                                                OnHandleCanCarMianVolCmd(bydata);
                                                break;
                                            case 43:
                                                OnHandleCanCarSourceCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCkAmbientLightInfoCmd(bydata);
                        }

                        public void OnHandleCkAmbientLightInfoCmd(byte[] byData) {
                            Log.i(PAFordCan.TAG, "OnHandleCkAmbientLightInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if (byData.length < 7) {
                                return;
                            }
                            Intent intent = new Intent("CanUtils.CAN_CK_AMBIENT_LIGHT_DATA_INFO_EVT");
                            intent.putExtra("info1", byData);
                            PAFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCkMICSelectInfoCmd(byte[] byData) {
                            Log.i(PAFordCan.TAG, "OnHandleCkMICSelectInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if ((byData[3] & 1) > 0) {
                                PAFordCan.m_stBasicInfo.bMicSelect = true;
                            } else {
                                PAFordCan.m_stBasicInfo.bMicSelect = false;
                            }
                            if ((byData[3] & 2) > 0) {
                                PAFordCan.m_stBasicInfo.bWheetAir = true;
                            } else {
                                PAFordCan.m_stBasicInfo.bWheetAir = false;
                            }
                            PAFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(PAFordCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(PAFordCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                                PAFordCan.this.mHandler.removeMessages(508);
                                PAFordCan.this.mHandler.sendEmptyMessageDelayed(508, 1200L);
                            } else if (bydata[4] == 0) {
                                PAFordCan.this.mHandler.removeMessages(508);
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
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 16) {
                                            BaseCanNew.g_byKeyVal = 1;
                                        } else if (BaseCanNew.iCanCar_button == 17) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 18) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 19) {
                                            BaseCanNew.g_byKeyVal = 55;
                                        } else if (BaseCanNew.iCanCar_button == 20) {
                                            BaseCanNew.g_byKeyVal = EventUtils.CARTYPE_2016EXLORER_LO;
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(PAFordCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                PAFordCan.this.sendBroadcastCanKeyExtra(PAFordCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(PAFordCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 10) {
                                return;
                            }
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                PAFordCan.this.mCarAirState.bAirOn = true;
                            } else {
                                PAFordCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                PAFordCan.this.mCarAirState.bAcOn = true;
                            } else {
                                PAFordCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                PAFordCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                PAFordCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                PAFordCan.this.mCarAirState.bRearOn = true;
                            } else {
                                PAFordCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                PAFordCan.this.mCarAirState.bDualOn = true;
                            } else {
                                PAFordCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                PAFordCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                PAFordCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                PAFordCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                PAFordCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                PAFordCan.this.mCarAirState.bAcMax = true;
                            } else {
                                PAFordCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                PAFordCan.this.mCarAirState.bWheelHeat = true;
                            } else {
                                PAFordCan.this.mCarAirState.bWheelHeat = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                PAFordCan.this.mCarAirState.m_byTempUnit = 1;
                            } else {
                                PAFordCan.this.mCarAirState.m_byTempUnit = 0;
                            }
                            if ((bydata[4] & 8) > 0) {
                                PAFordCan.this.mCarAirState.bFanDirection = true;
                            } else {
                                PAFordCan.this.mCarAirState.bFanDirection = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                PAFordCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                PAFordCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                PAFordCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                PAFordCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 1) > 0) {
                                PAFordCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                PAFordCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[5] & 16) > 0) {
                                PAFordCan.this.mCarAirState.bFunStrengthAuto = true;
                            } else {
                                PAFordCan.this.mCarAirState.bFunStrengthAuto = false;
                            }
                            PAFordCan.this.mCarAirState.byFunStrength = bydata[5] & 15;
                            switchAirTemp(bydata[6] & 255, bydata[7] & 255);
                            PAFordCan.this.mCarAirState.bLeftSeatHotLevel = (bydata[8] >> 4) & 15;
                            PAFordCan.this.mCarAirState.bRightSeatHotLevel = bydata[8] & 15;
                            PAFordCan.this.mCarAirState.byLeftColdLevel = (bydata[9] >> 4) & 15;
                            PAFordCan.this.mCarAirState.byRightColdLevel = bydata[9] & 15;
                            if (Arrays.equals(PAFordCan.mAirDataold, bydata)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 0, PAFordCan.mAirDataold, 0, 10);
                            }
                            Log.i(PAFordCan.TAG, "OnHandleCanAirCmd: " + z);
                            if (z) {
                                PAFordCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, PAFordCan.this.mCarAirState);
                                PAFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:13:0x005d  */
                        /* JADX WARN: Code duplicated, block: B:36:0x00eb  */
                        public void switchAirTemp(int leftTemp, int rightTemp) {
                            String string;
                            String string2;
                            if (leftTemp == 127) {
                                string = PAFordCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 255) {
                                string = PAFordCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (PAFordCan.this.mCarAirState.m_byTempUnit == 1) {
                                if (leftTemp < 50 || leftTemp > 96) {
                                    string = "";
                                } else {
                                    string = leftTemp + "°F";
                                }
                            } else if (leftTemp < 30 || leftTemp > 64) {
                                string = "";
                            } else {
                                string = (((double) leftTemp) * 0.5d) + "°C";
                            }
                            if (PAFordCan.this.mCarAirState.m_byTempUnit == 0) {
                                string = EventUtils.LoadTempText(PAFordCan.this.mContext, string, PAFordCan.this.mbTmpUnitC);
                            }
                            if (!PAFordCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            PAFordCan.this.mCarAirState.m_byLeftTemp = string;
                            if (rightTemp == 127) {
                                string2 = PAFordCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 255) {
                                string2 = PAFordCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (PAFordCan.this.mCarAirState.m_byTempUnit == 1) {
                                if (rightTemp < 50 || rightTemp > 96) {
                                    string2 = "";
                                } else {
                                    string2 = rightTemp + "°F";
                                }
                            } else if (rightTemp < 30 || rightTemp > 64) {
                                string2 = "";
                            } else {
                                string2 = (((double) rightTemp) * 0.5d) + "°C";
                            }
                            if (PAFordCan.this.mCarAirState.m_byTempUnit == 0) {
                                string2 = EventUtils.LoadTempText(PAFordCan.this.mContext, string2, PAFordCan.this.mbTmpUnitC);
                            }
                            if (!PAFordCan.this.mCarAirState.bAirOn) {
                                string2 = "";
                            }
                            PAFordCan.this.mCarAirState.m_byRighTemp = string2;
                        }

                        /* JADX WARN: Code duplicated, block: B:28:0x00c3  */
                        public void OnHandleCanRearAirCmd(byte[] bydata) {
                            String string;
                            Log.i(PAFordCan.TAG, "******OnHandleCanRearAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                PAFordCan.this.mCarAirState.bRearAirOn = true;
                            } else {
                                PAFordCan.this.mCarAirState.bRearAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                PAFordCan.this.mCarAirState.bRearLock = true;
                            } else {
                                PAFordCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                PAFordCan.this.mCarAirState.bRearAutoOn = true;
                            } else {
                                PAFordCan.this.mCarAirState.bRearAutoOn = false;
                            }
                            PAFordCan.this.mCarAirState.byRearFunStrength = bydata[3] & 15;
                            int i = bydata[4] & 255;
                            if (i == 127) {
                                string = PAFordCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (i == 255) {
                                string = PAFordCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (PAFordCan.this.mCarAirState.m_byTempUnit == 1) {
                                if (i < 50 || i > 96) {
                                    string = "";
                                } else {
                                    string = i + "°F";
                                }
                            } else if (i < 30 || i > 64) {
                                string = "";
                            } else {
                                string = (((double) i) * 0.5d) + "°C";
                            }
                            if (PAFordCan.this.mCarAirState.m_byTempUnit == 0) {
                                string = EventUtils.LoadTempText(PAFordCan.this.mContext, string, PAFordCan.this.mbTmpUnitC);
                            }
                            PAFordCan.this.mCarAirState.m_byRearLeftTemp = PAFordCan.this.mCarAirState.bRearAirOn ? string : "";
                            if ((bydata[5] & 8) > 0) {
                                PAFordCan.this.mCarAirState.bRearLeftAuto = true;
                            } else {
                                PAFordCan.this.mCarAirState.bRearLeftAuto = false;
                            }
                            if ((4 & bydata[5]) > 0) {
                                PAFordCan.this.mCarAirState.bRearFunDirectHead = true;
                            } else {
                                PAFordCan.this.mCarAirState.bRearFunDirectHead = false;
                            }
                            if ((bydata[5] & 2) > 0) {
                                PAFordCan.this.mCarAirState.bRearFunDirectLevel = true;
                            } else {
                                PAFordCan.this.mCarAirState.bRearFunDirectLevel = false;
                            }
                            if ((bydata[5] & 1) > 0) {
                                PAFordCan.this.mCarAirState.bRearFunDirectFoot = true;
                            } else {
                                PAFordCan.this.mCarAirState.bRearFunDirectFoot = false;
                            }
                            if (Arrays.equals(PAFordCan.mAirRearDataold, bydata)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 0, PAFordCan.mAirRearDataold, 0, 6);
                            }
                            Log.i(PAFordCan.TAG, "OnHandleCanAirCmd: " + z);
                            if (z) {
                                PAFordCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, PAFordCan.this.mCarAirState);
                                PAFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanRearRadarInfoCmd(byte[] bydata) {
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0 || b > 8) {
                                    BaseCanNew.m_stBackRadarInfo[i] = (byte) PAFordCan.this.iRadarArray[0];
                                } else {
                                    BaseCanNew.m_stBackRadarInfo[i] = (byte) PAFordCan.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(PAFordCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0 || b > 8) {
                                    BaseCanNew.m_stHeadRadarInfo[i] = (byte) PAFordCan.this.iRadarArray[0];
                                } else {
                                    BaseCanNew.m_stHeadRadarInfo[i] = (byte) PAFordCan.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(PAFordCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBasicCmd(byte[] bydata) {
                            Log.i(PAFordCan.TAG, "OnHandleCanBasicCmd: " + EventUtils.bytesToHexString(bydata));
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
                                PAFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleOutSideCmd(byte[] bydata) {
                            String strLoadTempText;
                            Log.i(PAFordCan.TAG, "OnHandleOutSideCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[3] & 255;
                            if (PAFordCan.this.mOutSideTempOld != i) {
                                PAFordCan.this.mOutSideTempOld = i;
                                if (PAFordCan.this.mCarAirState.m_byTempUnit == 1) {
                                    strLoadTempText = (i - 40) + "℉";
                                } else {
                                    strLoadTempText = ((((double) i) * 0.5d) - 40.0d) + "℃";
                                }
                                if (PAFordCan.this.mCarAirState.m_byTempUnit == 0) {
                                    strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), strLoadTempText, PAFordCan.this.mbTmpUnitC);
                                }
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                PAFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanSpeedInfoCmd(byte[] bydata) {
                            Log.i(PAFordCan.TAG, "OnHandleCanSpeedInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            PAFordCan.this.iCarSpeed = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[3] & 255);
                            PAFordCan.this.byEngineSpeedH = bydata[6];
                            PAFordCan.this.byEngineSpeedL = bydata[5];
                            byte[] bArr = {(byte) PAFordCan.this.iCarSpeed, PAFordCan.this.byEngineSpeedH, PAFordCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            PAFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(PAFordCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & SupportMenu.USER_MASK;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                int i2 = SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData;
                                Log.i(PAFordCan.TAG, "right ===  " + i2);
                                iBIT_ON = BaseCanNew.BIT_ON(i2 / 121, 7);
                            } else {
                                iBIT_ON = i / 121;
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

                        public void OnHandleCanCarMianVolCmd(byte[] bydata) {
                            Log.i(PAFordCan.TAG, "OnHandleCanVersionCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[3] & 255;
                            Intent intent = new Intent(EventUtils.CAR_MAIN_VOL_EVT);
                            intent.putExtra(EventUtils.CAR_MAIN_VOL_EVT_TRA, i);
                            PAFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSourceCmd(byte[] bydata) {
                            Log.i(PAFordCan.TAG, "OnHandleCanCarSourceCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 255) == 1) {
                                EventUtils.startActivityIfNotRuning(BaseCanNew.mApp, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                            }
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(PAFordCan.TAG, "strCanVer: " + str);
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

    public void sendTouchPosPAFord(int x, int y, int touchState) {
        SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 5, (byte) touchState, (byte) ((x >> 8) & 255), (byte) (x & 255), (byte) ((y >> 8) & 255), (byte) (y & 255)});
    }

    public void sendFordKeyCmd(int key, int State) {
        SendCmdLstToCanbus(new byte[]{-54, 2, (byte) key, (byte) State});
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

    public static com.szchoiceway.canbus.FocusCanbus.stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    public void OnStartActivity() {
        EventUtils.startActivityIfNotRuning(this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
    }
}
