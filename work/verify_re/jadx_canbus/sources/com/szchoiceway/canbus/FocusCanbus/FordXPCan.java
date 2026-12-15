package com.szchoiceway.canbus.FocusCanbus;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.IEventService;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class FordXPCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_0x21_CMD = 33;
    public static final byte CAN_AIR_INFO_CMD = 41;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_CAR_BASIC_INFO_CMD = 36;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_INSTRUMENT_MEDIA_KEY_CMD = 47;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_LAMP_SEAT_INFO_CMD = 72;
    public static final byte CAN_RADAR_STATE_CMD = 37;
    public static final byte CAN_SPPEED_INFO_CMD = 65;
    public static final byte CAN_SYNCV3_MEDIA_PLAYTIME_INFO_CMD = 82;
    public static final byte CAN_SYNCV3_MENU_INFO_CMD = 80;
    public static final byte CAN_SYNCV3_MENU_ITEM_INFO_CMD = 81;
    public static final byte CAN_SYNCV3_PHONE_CALLTIME_INFO_CMD = 83;
    public static final byte CAN_SYNC_AUDIO_SWITCH_REQUEST_CMD = 121;
    public static final byte CAN_SYNC_CONTROL_RADIO_INFO_CMD = 86;
    public static final byte CAN_SYNC_SRT_DOWN_CMD = 113;
    public static final byte CAN_SYNC_SRT_UP_CMD = 112;
    public static final byte CAN_SYNC_STATUS_CMD = 120;
    public static final byte CAN_SYNC_STR_SOFT_CMD = 114;
    public static final byte CAN_VERSION_INFO_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 38;
    private static final String TAG = "FordXPCan";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CHECK_CALL_PLAY_EVT = 4149;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REQUEST_SPEED_ENGINH_INFO_EVT = 4232;
    private static final int WHAT_REQUEST_SPEED_INFO_EVT = 4240;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private boolean bSimple360Switch;
    private int iLeftTempVal;
    int iOutsideTmpBK;
    public int[] iRadarArray3;
    private int iRightTempVal;
    private Handler mHandler;
    private boolean mIsManualAir;
    private boolean mLeftLightOn;
    private int mRadioBndNum;
    private int mRadioMaxFreq;
    private int mRadioMinFreq;
    private int mRadioStepFreq;
    private int mRequestNum;
    private boolean mRightLightOn;
    public int m_OutSideTempOld;
    public int m_byRearLeftTemp;
    private int miValidMode;
    private String outsideTempOld;
    private static byte[] mAirDataold = new byte[12];
    private static byte[] mAirData = new byte[12];
    public static stSyncInfo m_stSyncInfo = new stSyncInfo();
    public static stSyncV3MenuInfo m_stSyncV3MenuInfo = new stSyncV3MenuInfo();
    public static stSyncV3MenuItemInfo m_stSyncV3MenuItemInfo = new stSyncV3MenuItemInfo();
    public static stSyncV3MediaPlayTimeInfo m_stSyncV3MediaPlayTimeInfo = new stSyncV3MediaPlayTimeInfo();
    public static stSyncV3PhoneCallInfo m_stSyncV3PhoneCallInfo = new stSyncV3PhoneCallInfo();
    private static int mCurLamp = 0;
    private static byte[] mSeatData = new byte[14];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];

    static /* synthetic */ int access$208(FordXPCan fordXPCan) {
        int i = fordXPCan.mRequestNum;
        fordXPCan.mRequestNum = i + 1;
        return i;
    }

    public FordXPCan(Context context) {
        super(context);
        this.mRightLightOn = false;
        this.mLeftLightOn = false;
        this.bSimple360Switch = false;
        this.outsideTempOld = "--";
        this.mIsManualAir = false;
        this.iLeftTempVal = -1;
        this.iRightTempVal = -1;
        this.m_byRearLeftTemp = 0;
        this.iRadarArray3 = new int[9];
        this.iOutsideTmpBK = 0;
        this.m_OutSideTempOld = -1;
        this.mRadioBndNum = 0;
        this.mRadioMaxFreq = 0;
        this.mRadioMinFreq = 0;
        this.mRadioStepFreq = 0;
        this.miValidMode = 0;
        this.mRequestNum = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FordXPCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 111) {
                    if (msg.arg1 == 1) {
                        FordXPCan.this.sendMCUKey(-47);
                        return;
                    } else {
                        FordXPCan.this.sendMCUKey(-48);
                        return;
                    }
                }
                int i2 = 3;
                if (i != 4101) {
                    switch (i) {
                        case 4146:
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                            FordXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            FordXPCan.this.mHandler.removeMessages(4146);
                            break;
                        case FordXPCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            if (FordXPCan.this.bFirstPowerOn) {
                                FordXPCan.this.bFirstPowerOn = false;
                                FordXPCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                FordXPCan.this.sendQToCan((byte) 41, (byte) 0);
                                FordXPCan.this.sendQToCan((byte) 36, (byte) 0);
                                FordXPCan.this.sendQToCan((byte) 65, (byte) 0);
                                FordXPCan.this.sendQToCan((byte) 48, (byte) 0);
                                FordXPCan.this.sendQToCan((byte) 33, (byte) 0);
                                if (!FordXPCan.this.mbTmpUnitC) {
                                    FordXPCan.this.sendVWAirKey(EventUtils.CARTYPE_K5_HI, 1);
                                } else {
                                    FordXPCan.this.sendVWAirKey(EventUtils.CARTYPE_K5_HI, 0);
                                }
                            }
                            if (FordXPCan.this.mRequestNum < 3) {
                                FordXPCan.access$208(FordXPCan.this);
                                FordXPCan.this.sendQToCan((byte) 41, (byte) 0);
                                FordXPCan.this.sendQToCan((byte) 36, (byte) 0);
                                FordXPCan.this.sendQToCan((byte) 65, (byte) 0);
                                FordXPCan.this.sendQToCan((byte) 48, (byte) 0);
                                FordXPCan.this.sendQToCan((byte) 33, (byte) 0);
                            }
                            FordXPCan.this.mHandler.removeMessages(FordXPCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                            FordXPCan.this.mHandler.sendEmptyMessageDelayed(FordXPCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                            break;
                        case FordXPCan.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                            FordXPCan.this.sendSysRTCTimerToCan();
                            FordXPCan.this.mHandler.removeMessages(FordXPCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                            FordXPCan.this.mHandler.sendEmptyMessageDelayed(FordXPCan.WHAT_SEND_ARM_SYS_TIME_EVT, 60000L);
                            break;
                        case FordXPCan.WHAT_CHECK_CALL_PLAY_EVT /* 4149 */:
                            FordXPCan.m_stSyncInfo.bDeviceInPlaying = false;
                            FordXPCan.this.mHandler.removeMessages(FordXPCan.WHAT_CHECK_CALL_PLAY_EVT);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            break;
                    }
                    return;
                }
                Locale locale = Locale.getDefault();
                String language = locale.getLanguage();
                String lowerCase = locale.getCountry().toLowerCase();
                Log.i(FordXPCan.TAG, "onReceive: ACTION_LOCALE_CHANGED == " + language + " | country ==  " + lowerCase);
                if ("zh".equals(language)) {
                    i2 = 27;
                } else if (!"us".equals(lowerCase)) {
                    if ("de".equals(language)) {
                        i2 = 4;
                    } else if ("it".equals(lowerCase)) {
                        i2 = 5;
                    } else if ("fr".equals(language)) {
                        i2 = "fr".equals(lowerCase) ? 6 : 7;
                    } else if ("es".equals(language)) {
                        i2 = "es".equals(lowerCase) ? 8 : 9;
                    } else if ("tr".equals(language)) {
                        i2 = 10;
                    } else if ("ru".equals(language)) {
                        i2 = 11;
                    } else if ("nl".equals(language)) {
                        i2 = 12;
                    } else if ("pl".equals(language)) {
                        i2 = 14;
                    } else if ("se".equals(language)) {
                        i2 = 18;
                    } else {
                        i2 = "pt".equals(language) ? 22 : 2;
                    }
                }
                FordXPCan.this.sendVWAirKey(EventUtils.CARTYPE_LKSS, i2);
            }
        };
        int[] iArr = this.iRadarArray3;
        iArr[0] = 160;
        iArr[1] = 20;
        iArr[2] = 40;
        iArr[3] = 60;
        iArr[4] = 80;
        iArr[5] = 110;
        iArr[6] = 140;
        iArr[7] = 140;
        iArr[8] = 140;
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_ENGINH_INFO_EVT, 800L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_INFO_EVT, 800L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 2000L);
        Log.i(TAG, "***FordXPCan****");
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
        if (this.mCarType == 91 || this.mCarType == 185) {
            return R.layout.activity_air_explore_hi_xp;
        }
        if (this.mCarType == 90 || this.mCarType == 184) {
            return R.layout.activity_air_explore_lo_xp;
        }
        if (this.mCarType == 69 || this.mCarType == 70) {
            return R.layout.activity_air_mondeo_zhisheng;
        }
        if (this.mCarType == 237) {
            return R.layout.activity_ford_expedition_air_lo;
        }
        return this.mCarType == 238 ? R.layout.activity_ford_expedition_air_hi : R.layout.activity_ford_taurus_air_hi;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
        Log.i(TAG, "initView mShowRearAir: " + this.mShowRearAir);
        displayView(120, this.mShowRearAir);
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.FordXPCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    FordXPCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FordXPCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                FordXPCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(FordXPCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 41) {
                                OnHandleCanAirCmd(bydata);
                                return;
                            }
                            if (b == 65) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 72) {
                                OnHandleCanLampSeatInfoCmd(bydata);
                                return;
                            }
                            if (b == 86) {
                                OnHandleCanSyncControlRadioInfoCmd(bydata);
                                return;
                            }
                            if (b == 47) {
                                OnHandleInstrumentMediaKeyCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 120) {
                                OnHandleCanSyncStatus(bydata);
                                return;
                            }
                            if (b != 121) {
                                switch (b) {
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        OnHandleCanAir0x21Cmd(bydata);
                                        break;
                                    case 34:
                                        OnHandleCanBackRadarInfoCmd(bydata);
                                        break;
                                    case 35:
                                        OnHandleCanFrontRadarInfoCmd(bydata);
                                        break;
                                    case 36:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                    case 37:
                                        OnHandleCanRadarInfoCmd(bydata);
                                        break;
                                    case 38:
                                        OnHandleCanWheelTrackCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 80:
                                                OnHandleCanSync_V3MenuInfo(bydata);
                                                break;
                                            case 81:
                                                OnHandleCanSync_V3MenuItemInfo(bydata);
                                                break;
                                            case 82:
                                                OnHandleCanSync_V3CurrMediaPlayTimeInfo(bydata);
                                                break;
                                            case 83:
                                                OnHandleCanSync_V3CurrPhoneCallTimeInfo(bydata);
                                                break;
                                            default:
                                                switch (b) {
                                                    case 112:
                                                        OnHandleCanSyncSrtUp(bydata);
                                                        break;
                                                    case 113:
                                                        OnHandleCanSyncSrtDown(bydata);
                                                        break;
                                                    case 114:
                                                        OnHandleCanSyncStrShort(bydata);
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanAutoParkingassistSysStatus(bydata);
                        }

                        public void OnHandleInstrumentMediaKeyCmd(byte[] bydata) {
                            int i = bydata[3] & 255;
                            Log.i(FordXPCan.TAG, "OnHandleInstrumentMediaKeyCmd: " + i);
                            switch (i) {
                                case 1:
                                case 2:
                                    if (BaseCanNew.mApp.getEvtService() != null) {
                                        try {
                                            if (BaseCanNew.mApp.getEvtService().getValidMode() != EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                                                BaseCanNew.mApp.getEvtService().postRunModeActivity(EventUtils.eSrcMode.SRC_RADIO.getIntValue());
                                                Message messageObtainMessage = FordXPCan.this.mHandler.obtainMessage();
                                                messageObtainMessage.what = 111;
                                                messageObtainMessage.arg1 = 1;
                                                FordXPCan.this.mHandler.sendMessageDelayed(messageObtainMessage, 1000L);
                                            } else {
                                                FordXPCan.this.sendMCUKey(-47);
                                            }
                                        } catch (RemoteException e) {
                                            e.printStackTrace();
                                            return;
                                        }
                                    }
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    if (BaseCanNew.mApp.getEvtService() != null) {
                                        try {
                                            if (BaseCanNew.mApp.getEvtService().getValidMode() != EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                                                BaseCanNew.mApp.getEvtService().postRunModeActivity(EventUtils.eSrcMode.SRC_RADIO.getIntValue());
                                                Message messageObtainMessage2 = FordXPCan.this.mHandler.obtainMessage();
                                                messageObtainMessage2.what = 111;
                                                messageObtainMessage2.arg1 = 2;
                                                FordXPCan.this.mHandler.sendMessageDelayed(messageObtainMessage2, 1000L);
                                            } else {
                                                FordXPCan.this.sendMCUKey(-48);
                                            }
                                        } catch (RemoteException e2) {
                                            e2.printStackTrace();
                                            return;
                                        }
                                    }
                                    break;
                                case 6:
                                case 8:
                                    FordXPCan.this.sendMCUKey(242);
                                    break;
                                case 7:
                                    if (BaseCanNew.mApp.getEvtService() != null) {
                                        try {
                                            if (BaseCanNew.mApp.getEvtService().getValidMode() != EventUtils.eSrcMode.SRC_BTMUSIC.getIntValue()) {
                                                BaseCanNew.mApp.getEvtService().postRunModeActivity(EventUtils.eSrcMode.SRC_BTMUSIC.getIntValue());
                                            }
                                        } catch (RemoteException e3) {
                                            e3.printStackTrace();
                                            return;
                                        }
                                    }
                                    break;
                                default:
                                    switch (i) {
                                        case 17:
                                            FordXPCan.this.sendMCUKey(23);
                                            break;
                                        case 18:
                                            FordXPCan.this.sendMCUKey(22);
                                            break;
                                        case 19:
                                            FordXPCan.this.sendMCUKey(3);
                                            break;
                                        case 20:
                                            FordXPCan.this.sendMCUKey(2);
                                            break;
                                        case 21:
                                            FordXPCan.this.sendBluetoothContralKey(1, "");
                                            break;
                                        case 22:
                                            FordXPCan.this.sendBluetoothContralKey(2, "");
                                            break;
                                        case 23:
                                            FordXPCan.this.sendBluetoothContralKey(3, "");
                                            break;
                                        case 24:
                                            FordXPCan.this.sendBluetoothContralKey(4, "");
                                            break;
                                    }
                                    break;
                            }
                        }

                        public void OnHandleCanLampSeatInfoCmd(byte[] bydata) {
                            Log.i(FordXPCan.TAG, "OnHandleCanLampSeatInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            FordXPCan.this.setmCurLamp(bydata[3] & 15);
                            Intent intent = new Intent(EventUtils.MCU_CAR_LAMP_INFO);
                            intent.putExtra(EventUtils.MCU_CAR_LAMP_DATA_INFO, bydata);
                            FordXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            FordXPCan.mSeatData[0] = (byte) (bydata[4] & 15);
                            FordXPCan.mSeatData[1] = (byte) ((bydata[5] >> 4) & 15);
                            FordXPCan.mSeatData[2] = (byte) (bydata[5] & 15);
                            FordXPCan.mSeatData[3] = 0;
                            FordXPCan.mSeatData[4] = 0;
                            FordXPCan.mSeatData[5] = (byte) ((bydata[4] >> 6) & 3);
                            FordXPCan.mSeatData[6] = (byte) ((bydata[4] >> 4) & 3);
                            FordXPCan.mSeatData[7] = (byte) (bydata[6] & 15);
                            FordXPCan.mSeatData[8] = (byte) ((bydata[7] >> 4) & 15);
                            FordXPCan.mSeatData[9] = (byte) (bydata[7] & 15);
                            FordXPCan.mSeatData[10] = 0;
                            FordXPCan.mSeatData[11] = 0;
                            FordXPCan.mSeatData[12] = (byte) ((bydata[6] >> 6) & 3);
                            FordXPCan.mSeatData[13] = (byte) ((bydata[6] >> 4) & 3);
                            Intent intent2 = new Intent("com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT");
                            intent2.putExtra("CAN_SEAT_DATA", FordXPCan.mSeatData);
                            FordXPCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            if (bydata.length > 11) {
                                FordXPCan.m_stBasicInfo.bTREBLE = (bydata[8] >> 4) & 15;
                                FordXPCan.m_stBasicInfo.bMIDDLE = bydata[8] & 15;
                                FordXPCan.m_stBasicInfo.bBASS = bydata[9] & 15;
                                FordXPCan.m_stBasicInfo.bFAD = (bydata[10] >> 4) & 15;
                                FordXPCan.m_stBasicInfo.bBAL = bydata[10] & 15;
                                FordXPCan.m_stBasicInfo.bSpeedCompensatedVolume = 3 & (bydata[11] >> 6);
                                FordXPCan.m_stBasicInfo.bSoundMode = bydata[11] & 1;
                                FordXPCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            }
                            if (bydata.length > 12) {
                                FordXPCan.m_stBasicInfo.iAMbientLight = bydata[12] & 255;
                                FordXPCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanAutoParkingassistSysStatus(byte[] lpCmdData) {
                            FordXPCan.this.SendReadyCmd();
                            if (lpCmdData[3] == 1 || lpCmdData[3] == 2 || lpCmdData[3] == 3 || lpCmdData[3] == 4) {
                                EventUtils.startCanbusActivityPage(FordXPCan.this.mContext, "FOCUS_SYNC");
                            }
                        }

                        public void OnHandleCanSyncStatus(byte[] lpCmdData) {
                            if ((lpCmdData[4] & 1) > 0) {
                                FordXPCan.m_stSyncInfo.bSyncModuleExist = true;
                            } else {
                                FordXPCan.m_stSyncInfo.bSyncModuleExist = false;
                            }
                            if ((lpCmdData[4] & 2) > 0) {
                                FordXPCan.m_stSyncInfo.bBTConneted = true;
                            } else {
                                FordXPCan.m_stSyncInfo.bBTConneted = false;
                            }
                            if ((lpCmdData[4] & 8) > 0) {
                                FordXPCan.m_stSyncInfo.bShowShortMessage = true;
                            } else {
                                FordXPCan.m_stSyncInfo.bShowShortMessage = false;
                            }
                            if ((lpCmdData[4] & 16) > 0) {
                                FordXPCan.m_stSyncInfo.bSyncVoiceWorking = true;
                            } else {
                                FordXPCan.m_stSyncInfo.bSyncVoiceWorking = false;
                            }
                            if ((lpCmdData[4] & 32) > 0) {
                                FordXPCan.m_stSyncInfo.bBTCalling = true;
                            } else {
                                FordXPCan.m_stSyncInfo.bBTCalling = false;
                            }
                            if ((lpCmdData[4] & 64) > 0) {
                                FordXPCan.m_stSyncInfo.bSyncMediaCanUse = true;
                            } else {
                                FordXPCan.m_stSyncInfo.bSyncMediaCanUse = false;
                            }
                            FordXPCan.m_stSyncInfo.byPhoneSignalLevel = lpCmdData[5] & 15;
                            FordXPCan.m_stSyncInfo.byPhoneBatteryLevel = (lpCmdData[5] & 240) >> 4;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSyncStrShort(byte[] lpCmdData) {
                            try {
                                FordXPCan.m_stSyncInfo.wcSyncSrtShortStr = new String(lpCmdData, 3, lpCmdData[2], "GB2312");
                                Log.i(FordXPCan.TAG, "m_stSyncInfo.wcSyncSrtShortStr: " + FordXPCan.m_stSyncInfo.wcSyncSrtShortStr);
                            } catch (UnsupportedEncodingException e) {
                                e.printStackTrace();
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSyncSrtDown(byte[] lpCmdData) {
                            try {
                                FordXPCan.m_stSyncInfo.wcSyncSrtDownStr = new String(lpCmdData, 3, lpCmdData[2], "GB2312");
                                Log.i(FordXPCan.TAG, "m_stSyncInfo.wcSyncSrtDownStr: " + FordXPCan.m_stSyncInfo.wcSyncSrtDownStr);
                            } catch (UnsupportedEncodingException e) {
                                e.printStackTrace();
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSyncSrtUp(byte[] lpCmdData) {
                            Log.i(FordXPCan.TAG, "OnHandleCanSyncSrtUp: " + EventUtils.bytesToHexString(lpCmdData));
                            try {
                                FordXPCan.m_stSyncInfo.wcSyncSrtUpStr = new String(lpCmdData, 3, lpCmdData[2], "GB2312");
                                Log.i(FordXPCan.TAG, "m_stSyncInfo.wcSyncSrtUpStr: " + FordXPCan.m_stSyncInfo.wcSyncSrtUpStr);
                            } catch (UnsupportedEncodingException e) {
                                e.printStackTrace();
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSyncControlRadioInfoCmd(byte[] bydata) {
                            Log.i(FordXPCan.TAG, "OnHandleCanSyncControlRadioInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            if (b != 32) {
                                if (b == 34) {
                                    int i = bydata[4] & 255;
                                    if (BaseCanNew.mApp.getEvtService() != null) {
                                        try {
                                            BaseCanNew.mApp.getEvtService().sendRadioKey(i);
                                            return;
                                        } catch (RemoteException e) {
                                            e.printStackTrace();
                                            return;
                                        }
                                    }
                                    return;
                                }
                                if (b != 35) {
                                    return;
                                }
                                int i2 = bydata[4] & 255;
                                if (BaseCanNew.mApp.getEvtService() != null) {
                                    try {
                                        BaseCanNew.mApp.getEvtService().sendRadioKey(i2);
                                        return;
                                    } catch (RemoteException e2) {
                                        e2.printStackTrace();
                                        return;
                                    }
                                }
                                return;
                            }
                            FordXPCan.this.mRadioBndNum = bydata[4] & 255;
                            int i3 = (bydata[5] & 255) + ((bydata[6] & 255) * 256);
                            if (BaseCanNew.mApp.getEvtService() != null) {
                                try {
                                    int i4 = FordXPCan.this.mRadioBndNum;
                                    boolean z = true;
                                    if (i4 == 0) {
                                        BaseCanNew.mApp.getEvtService().sendRadioKey(27);
                                    } else if (i4 == 1) {
                                        BaseCanNew.mApp.getEvtService().sendRadioKey(28);
                                    } else {
                                        BaseCanNew.mApp.getEvtService().sendRadioKey(29);
                                    }
                                    IEventService evtService = BaseCanNew.mApp.getEvtService();
                                    int iIsValidUserFreq = FordXPCan.this.isValidUserFreq(i3);
                                    if (FordXPCan.this.mRadioBndNum >= 2) {
                                        z = false;
                                    }
                                    evtService.sendUserFreq(iIsValidUserFreq, z);
                                } catch (RemoteException e3) {
                                    e3.printStackTrace();
                                }
                            }
                        }

                        public void OnHandleCanSync_V3CurrPhoneCallTimeInfo(byte[] lpCmdData) {
                            FordXPCan.m_stSyncInfo.bInCallTime = true;
                            FordXPCan.m_stSyncV3PhoneCallInfo.byMin = lpCmdData[4] & 255;
                            FordXPCan.m_stSyncV3PhoneCallInfo.bySec = lpCmdData[5] & 255;
                            FordXPCan.m_stSyncInfo.bDeviceInPlaying = true;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            if (FordXPCan.this.mHandler != null) {
                                FordXPCan.this.mHandler.removeMessages(FordXPCan.WHAT_CHECK_CALL_PLAY_EVT);
                                FordXPCan.this.mHandler.sendEmptyMessageDelayed(FordXPCan.WHAT_CHECK_CALL_PLAY_EVT, 2000L);
                            }
                        }

                        public void OnHandleCanSync_V3CurrMediaPlayTimeInfo(byte[] lpCmdData) {
                            FordXPCan.m_stSyncInfo.bInCallTime = false;
                            FordXPCan.m_stSyncV3MediaPlayTimeInfo.byCurrHour = lpCmdData[3] & 255;
                            FordXPCan.m_stSyncV3MediaPlayTimeInfo.byMin = lpCmdData[4] & 255;
                            FordXPCan.m_stSyncV3MediaPlayTimeInfo.bySec = lpCmdData[5] & 255;
                            FordXPCan.m_stSyncInfo.bDeviceInPlaying = true;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            if (FordXPCan.this.mHandler != null) {
                                FordXPCan.this.mHandler.removeMessages(FordXPCan.WHAT_CHECK_CALL_PLAY_EVT);
                                FordXPCan.this.mHandler.sendEmptyMessageDelayed(FordXPCan.WHAT_CHECK_CALL_PLAY_EVT, 2000L);
                            }
                        }

                        public void OnHandleCanSync_V3MenuItemInfo(byte[] lpCmdData) {
                            FordXPCan.m_stSyncV3MenuItemInfo.byLineNum = lpCmdData[3] & 255;
                            FordXPCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx = lpCmdData[5] & 255;
                            FordXPCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx = lpCmdData[6] & 255;
                            int i = lpCmdData[2] - 4;
                            byte[] bArr = new byte[i];
                            ArrayCopyUtil.arraycopy(lpCmdData, 7, bArr, 0, i);
                            Log.i(FordXPCan.TAG, "m_stSyncV3MenuItemInfo.byLineNum = " + FordXPCan.m_stSyncV3MenuItemInfo.byLineNum);
                            Log.i(FordXPCan.TAG, "m_stSyncV3MenuItemInfo.byCurrLineATT = " + (lpCmdData[4] & 255));
                            if (FordXPCan.m_stSyncV3MenuItemInfo.byLineNum >= 1 && FordXPCan.m_stSyncV3MenuItemInfo.byLineNum <= 5) {
                                if (FordXPCan.m_stSyncV3MenuItemInfo.byLineNum == 1) {
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcMenuInfo[0] = "";
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcMenuInfo[1] = "";
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcMenuInfo[2] = "";
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcMenuInfo[3] = "";
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcMenuInfo[4] = "";
                                }
                                FordXPCan.m_stSyncV3MenuItemInfo.byCurrLineATT0[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 1] = lpCmdData[4] & 255;
                                FordXPCan.m_stSyncV3MenuItemInfo.m_byLeftIconType0[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 1] = (byte) (FordXPCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx & 255);
                                Log.i(FordXPCan.TAG, "m_stSyncV3MenuItemInfo.m_byLeftIconType0[1] = " + (FordXPCan.m_stSyncV3MenuItemInfo.m_byLeftIconType0[1] & 255));
                                FordXPCan.m_stSyncV3MenuItemInfo.m_byRightIconType0[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 1] = (byte) (FordXPCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx & 255);
                                try {
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcMenuInfo[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 1] = new String(bArr, 0, i, "unicode");
                                    Log.i(FordXPCan.TAG, "m_stSyncV3MenuItemInfo.wcMenuInfo: " + FordXPCan.m_stSyncV3MenuItemInfo.wcMenuInfo[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 1]);
                                } catch (UnsupportedEncodingException e) {
                                    e.printStackTrace();
                                }
                            } else if (FordXPCan.m_stSyncV3MenuItemInfo.byLineNum >= 6 && FordXPCan.m_stSyncV3MenuItemInfo.byLineNum <= 10) {
                                if (FordXPCan.m_stSyncV3MenuItemInfo.byLineNum == 6) {
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcDialogInfo[0] = "";
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcDialogInfo[1] = "";
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcDialogInfo[2] = "";
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcDialogInfo[3] = "";
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcDialogInfo[4] = "";
                                }
                                FordXPCan.m_stSyncV3MenuItemInfo.byCurrLineATT1[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 6] = lpCmdData[4] & 255;
                                FordXPCan.m_stSyncV3MenuItemInfo.m_byLeftIconType1[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 6] = (byte) (FordXPCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx & 255);
                                FordXPCan.m_stSyncV3MenuItemInfo.m_byRightIconType1[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 6] = (byte) (FordXPCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx & 255);
                                try {
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcDialogInfo[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 6] = new String(bArr, 0, i, "unicode");
                                    Log.i(FordXPCan.TAG, "m_stSyncV3MenuItemInfo.wcDialogInfo: " + FordXPCan.m_stSyncV3MenuItemInfo.wcDialogInfo[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 6]);
                                } catch (UnsupportedEncodingException e2) {
                                    e2.printStackTrace();
                                }
                            } else if (FordXPCan.m_stSyncV3MenuItemInfo.byLineNum >= 11 && FordXPCan.m_stSyncV3MenuItemInfo.byLineNum <= 14) {
                                if (FordXPCan.m_stSyncV3MenuItemInfo.byLineNum == 11) {
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[0] = "";
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[1] = "";
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[2] = "";
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[3] = "";
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[4] = "";
                                }
                                FordXPCan.m_stSyncV3MenuItemInfo.byCurrLineATT2[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 11] = lpCmdData[4] & 255;
                                FordXPCan.m_stSyncV3MenuItemInfo.m_byLeftIconType2[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 11] = (byte) (FordXPCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx & 255);
                                FordXPCan.m_stSyncV3MenuItemInfo.m_byRightIconType2[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 11] = (byte) (FordXPCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx & 255);
                                try {
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 11] = new String(bArr, 0, i, "unicode");
                                    Log.i(FordXPCan.TAG, "m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo: " + FordXPCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 11]);
                                } catch (UnsupportedEncodingException e3) {
                                    e3.printStackTrace();
                                }
                            } else if (FordXPCan.m_stSyncV3MenuItemInfo.byLineNum >= 15 && FordXPCan.m_stSyncV3MenuItemInfo.byLineNum <= 18) {
                                if (FordXPCan.m_stSyncV3MenuItemInfo.byLineNum == 15) {
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[0] = "";
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[1] = "";
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[2] = "";
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[3] = "";
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[4] = "";
                                }
                                FordXPCan.m_stSyncV3MenuItemInfo.byCurrLineATT3[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 15] = lpCmdData[4] & 255;
                                FordXPCan.m_stSyncV3MenuItemInfo.m_byLeftIconType3[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 15] = (byte) (FordXPCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx & 255);
                                FordXPCan.m_stSyncV3MenuItemInfo.m_byRightIconType3[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 15] = (byte) (FordXPCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx & 255);
                                try {
                                    FordXPCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 15] = new String(bArr, 0, i, "unicode");
                                    Log.i(FordXPCan.TAG, "m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo: " + FordXPCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[FordXPCan.m_stSyncV3MenuItemInfo.byLineNum - 15]);
                                } catch (UnsupportedEncodingException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSync_V3MenuInfo(byte[] lpCmdData) {
                            FordXPCan.m_stSyncV3MenuInfo.byCurrMenuType = lpCmdData[3] & 255;
                            FordXPCan.m_stSyncV3MenuInfo.byCurrItemIdxofMenu = lpCmdData[4] & 255;
                            FordXPCan.m_stSyncV3MenuInfo.byPercentofMenuItem = lpCmdData[5] & 255;
                            FordXPCan.m_stSyncV3MenuInfo.byCurrDialogType = lpCmdData[6] & 255;
                            FordXPCan.m_stSyncV3MenuInfo.byCurrItemIdxofDialog = lpCmdData[7] & 255;
                            FordXPCan.m_stSyncV3MenuInfo.byCurrBigIconIdxofMenu = lpCmdData[8] & 255;
                            FordXPCan.m_stSyncV3MenuInfo.byMenuBarPercent = lpCmdData[9] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(FordXPCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCanNew.BIT_ON((SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData) / 138, 7);
                            } else {
                                iBIT_ON = i / 138;
                            }
                            if (BaseCanNew.mApp != null) {
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            Log.i(FordXPCan.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            if (b == 1) {
                                if ((bydata[8] & 32) > 0) {
                                    Log.i(FordXPCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                    FordXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                    return;
                                }
                                Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                FordXPCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                return;
                            }
                            if (b == 2) {
                                Log.i(FordXPCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                                FordXPCan.this.iCarSpeed = (((bydata[15] & 255) * 256) + (bydata[16] & 255)) / 100;
                                byte[] bArr = {(byte) FordXPCan.this.iCarSpeed, FordXPCan.this.byEngineSpeedH, FordXPCan.this.byEngineSpeedL};
                                Intent intent3 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent3.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                                FordXPCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                return;
                            }
                            if (b != 3) {
                                return;
                            }
                            FordXPCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            FordXPCan.this.byEngineSpeedL = (byte) (bydata[5] & 255);
                            byte[] bArr2 = {(byte) FordXPCan.this.iCarSpeed, FordXPCan.this.byEngineSpeedH, FordXPCan.this.byEngineSpeedL};
                            Intent intent4 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent4.putExtra("EventUtils.CAR_CAN_DATA", bArr2);
                            FordXPCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                        }

                        public void OnHandleCanRadarInfoCmd(byte[] bydata) {
                            byte b = bydata[3];
                            if ((bydata[3] & 128) > 0) {
                                FordXPCan.m_stBasicInfo.bRadarAssistDisabledState = true;
                            } else {
                                FordXPCan.m_stBasicInfo.bRadarAssistDisabledState = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanAir0x21Cmd(byte[] bydata) {
                            Log.i(FordXPCan.TAG, "******OnHandleCanAir0x21Cmd*****: " + EventUtils.bytesToHexString(bydata));
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                FordXPCan.this.mCarAirState.bAirOn = true;
                            } else {
                                FordXPCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                FordXPCan.this.mCarAirState.bAcOn = true;
                            } else {
                                FordXPCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                FordXPCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                FordXPCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                FordXPCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                FordXPCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                FordXPCan.this.mCarAirState.bDualOn = true;
                            } else {
                                FordXPCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                FordXPCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                FordXPCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                FordXPCan.this.mCarAirState.bRearOn = true;
                            } else {
                                FordXPCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                FordXPCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                FordXPCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                FordXPCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                FordXPCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                FordXPCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                FordXPCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            FordXPCan.this.mCarAirState.byFunStrength = bydata[4] & 7;
                            if ((bydata[7] & 4) > 0) {
                                FordXPCan.this.mCarAirState.bRearLock = true;
                            } else {
                                FordXPCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[7] & 8) > 0) {
                                FordXPCan.this.mCarAirState.bAcMax = true;
                            } else {
                                FordXPCan.this.mCarAirState.bAcMax = false;
                            }
                            FordXPCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            switch0x21AirTemp(bydata[5] & 255, bydata[6] & 255, 0, 0);
                            ArrayCopyUtil.arraycopy(bydata, 0, FordXPCan.mAirData, 0, 11);
                            if (Arrays.equals(FordXPCan.mAirData, FordXPCan.mAirDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(FordXPCan.mAirData, 0, FordXPCan.mAirDataold, 0, 11);
                            }
                            if (z) {
                                if (BaseCanNew.mApp.getVerticalToHorizontal()) {
                                    FordXPCan.this.mBaseHandler.sendEmptyMessage(4099);
                                }
                                FordXPCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void switch0x21AirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String string;
                            String string2;
                            if (leftTemp == 31) {
                                string = FordXPCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 57) {
                                string = FordXPCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (leftTemp <= 31 || leftTemp >= 57) ? "" : (((double) leftTemp) * 0.5d) + "°C";
                            }
                            String strLoadTempText = EventUtils.LoadTempText(FordXPCan.this.mContext, string, FordXPCan.this.mbTmpUnitC);
                            if (!FordXPCan.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            FordXPCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            if (rightTemp == 31) {
                                string2 = FordXPCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 57) {
                                string2 = FordXPCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = (rightTemp <= 31 || rightTemp >= 57) ? "" : (((double) rightTemp) * 0.5d) + "°C";
                            }
                            FordXPCan.this.mCarAirState.m_byRighTemp = FordXPCan.this.mCarAirState.bAirOn ? EventUtils.LoadTempText(FordXPCan.this.mContext, string2, FordXPCan.this.mbTmpUnitC) : "";
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(FordXPCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                FordXPCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                FordXPCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                FordXPCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                FordXPCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                FordXPCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                FordXPCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                FordXPCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                FordXPCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                FordXPCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                FordXPCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                FordXPCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                FordXPCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (FordXPCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (FordXPCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (FordXPCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (FordXPCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (FordXPCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (FordXPCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2) & 255);
                            }
                            Log.i(FordXPCan.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                FordXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if ((bydata[4] & 1) > 0) {
                                FordXPCan.m_stBasicInfo.bDaoDang = true;
                            } else {
                                FordXPCan.m_stBasicInfo.bDaoDang = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                FordXPCan.m_stBasicInfo.bCarKeyOn = true;
                            } else {
                                FordXPCan.m_stBasicInfo.bCarKeyOn = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                FordXPCan.m_stBasicInfo.bLightInfoOn = true;
                            } else {
                                FordXPCan.m_stBasicInfo.bLightInfoOn = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                FordXPCan.m_stBasicInfo.bHandbrakeOn = true;
                            } else {
                                FordXPCan.m_stBasicInfo.bHandbrakeOn = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                FordXPCan.m_stBasicInfo.bPassengerairbagOn = true;
                            } else {
                                FordXPCan.m_stBasicInfo.bPassengerairbagOn = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                FordXPCan.m_stBasicInfo.bKeyVolOFF = true;
                            } else {
                                FordXPCan.m_stBasicInfo.bKeyVolOFF = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                FordXPCan.m_stBasicInfo.bKeyMuteOn = true;
                            } else {
                                FordXPCan.m_stBasicInfo.bKeyMuteOn = false;
                            }
                            if ((bydata[5] & 128) > 0) {
                                FordXPCan.m_stBasicInfo.byMileageUnit = (byte) 1;
                            } else {
                                FordXPCan.m_stBasicInfo.byMileageUnit = (byte) 0;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            Intent intent2 = new Intent(EventUtils.ZXW_ACTION_XP_F150_CAM_ZOOM_EVT);
                            intent2.putExtra(EventUtils.ZXW_ACTION_XP_F150_CAM_ZOOM_EVT_DATA, bydata);
                            FordXPCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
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

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            int i = 3;
                            while (true) {
                                char c = 6;
                                if (i >= 7) {
                                    break;
                                }
                                if (bydata[i] > 1 && bydata[i] < 8) {
                                    c = 2;
                                } else if (bydata[i] > 7 && bydata[i] < 14) {
                                    c = 3;
                                } else if (bydata[i] > 13 && bydata[i] < 20) {
                                    c = 4;
                                } else if (bydata[i] > 19 && bydata[i] < 26) {
                                    c = 5;
                                } else if (bydata[i] <= 25 || bydata[i] > 31) {
                                    c = bydata[i] == 1 ? (char) 1 : (char) 0;
                                }
                                BaseCanNew.m_stBackRadarInfo[i - 3] = (byte) FordXPCan.this.iRadarArray3[c];
                                i++;
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3], BaseCanNew.m_stLeftRadarInfo[0], BaseCanNew.m_stLeftRadarInfo[1], BaseCanNew.m_stLeftRadarInfo[2], BaseCanNew.m_stLeftRadarInfo[3], BaseCanNew.m_stRightRadarInfo[0], BaseCanNew.m_stRightRadarInfo[1], BaseCanNew.m_stRightRadarInfo[2], BaseCanNew.m_stRightRadarInfo[3]};
                            if (FordXPCan.this.mCarType == 202) {
                                EventUtils.sendBroadcastRadar(FordXPCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                return;
                            }
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(FordXPCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            int i = 3;
                            while (true) {
                                char c = 6;
                                if (i >= 7) {
                                    break;
                                }
                                if (bydata[i] > 1 && bydata[i] < 8) {
                                    c = 2;
                                } else if (bydata[i] > 7 && bydata[i] < 14) {
                                    c = 3;
                                } else if (bydata[i] > 13 && bydata[i] < 20) {
                                    c = 4;
                                } else if (bydata[i] > 19 && bydata[i] < 26) {
                                    c = 5;
                                } else if (bydata[i] <= 25 || bydata[i] > 31) {
                                    c = bydata[i] == 1 ? (char) 1 : (char) 0;
                                }
                                BaseCanNew.m_stHeadRadarInfo[i - 3] = (byte) FordXPCan.this.iRadarArray3[c];
                                i++;
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3], BaseCanNew.m_stLeftRadarInfo[0], BaseCanNew.m_stLeftRadarInfo[1], BaseCanNew.m_stLeftRadarInfo[2], BaseCanNew.m_stLeftRadarInfo[3], BaseCanNew.m_stRightRadarInfo[0], BaseCanNew.m_stRightRadarInfo[1], BaseCanNew.m_stRightRadarInfo[2], BaseCanNew.m_stRightRadarInfo[3]};
                            if (FordXPCan.this.mCarType == 202) {
                                EventUtils.sendBroadcastRadar(FordXPCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                return;
                            }
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(FordXPCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(FordXPCan.TAG, "OnHandleCanKeyCmd bydata: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(FordXPCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                            try {
                                                if (BaseCanNew.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCanNew.g_byKeyVal = 22;
                                                } else {
                                                    BaseCanNew.g_byKeyVal = 2;
                                                }
                                            } catch (RemoteException e) {
                                                e.printStackTrace();
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            try {
                                                if (BaseCanNew.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCanNew.g_byKeyVal = 23;
                                                } else {
                                                    BaseCanNew.g_byKeyVal = 3;
                                                }
                                            } catch (RemoteException e2) {
                                                e2.printStackTrace();
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            try {
                                                if (BaseCanNew.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCanNew.g_byKeyVal = 23;
                                                } else {
                                                    BaseCanNew.g_byKeyVal = 3;
                                                }
                                            } catch (RemoteException e3) {
                                                e3.printStackTrace();
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            try {
                                                if (BaseCanNew.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCanNew.g_byKeyVal = 22;
                                                } else {
                                                    BaseCanNew.g_byKeyVal = 3;
                                                }
                                            } catch (RemoteException e4) {
                                                e4.printStackTrace();
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 11) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 14) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 15) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 16) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 17) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 18) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 19) {
                                            BaseCanNew.g_byKeyVal = 116;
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
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(FordXPCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                FordXPCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(FordXPCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                FordXPCan.this.mCarAirState.bAirOn = true;
                            } else {
                                FordXPCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                FordXPCan.this.mCarAirState.bAcOn = true;
                            } else {
                                FordXPCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                FordXPCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                FordXPCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                FordXPCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                FordXPCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                FordXPCan.this.mCarAirState.bDualOn = true;
                            } else {
                                FordXPCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                FordXPCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                FordXPCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                FordXPCan.this.mCarAirState.bRearOn = true;
                            } else {
                                FordXPCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                FordXPCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                FordXPCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                FordXPCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                FordXPCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                FordXPCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                FordXPCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            FordXPCan.this.mCarAirState.byFunStrength = bydata[4] & 7;
                            if ((bydata[7] & 1) > 0) {
                                FordXPCan.this.mCarAirState.bRearLock = true;
                            } else {
                                FordXPCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[7] & 2) > 0) {
                                FordXPCan.this.mCarAirState.bFrontHotOn = true;
                            } else {
                                FordXPCan.this.mCarAirState.bFrontHotOn = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                FordXPCan.this.mCarAirState.bAcMax = true;
                            } else {
                                FordXPCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[7] & 8) > 0) {
                                FordXPCan.this.mIsManualAir = false;
                            } else {
                                FordXPCan.this.mIsManualAir = true;
                            }
                            if ((bydata[7] & 16) > 0) {
                                FordXPCan.this.mCarAirState.bFanAuto = true;
                            } else {
                                FordXPCan.this.mCarAirState.bFanAuto = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                FordXPCan.this.mCarAirState.bFanDirection = true;
                            } else {
                                FordXPCan.this.mCarAirState.bFanDirection = false;
                            }
                            FordXPCan.this.mCarAirState.m_byTempUnit = (bydata[7] >> 6) & 1;
                            if ((bydata[7] & 128) > 0) {
                                FordXPCan.this.mCarAirState.bWheelHeat = true;
                            } else {
                                FordXPCan.this.mCarAirState.bWheelHeat = false;
                            }
                            FordXPCan.this.mCarAirState.bLeftSeatHotLevel = bydata[10] & 3;
                            FordXPCan.this.mCarAirState.bRightSeatHotLevel = (bydata[10] >> 2) & 3;
                            FordXPCan.this.mCarAirState.byLeftColdLevel = (bydata[10] >> 4) & 3;
                            FordXPCan.this.mCarAirState.byRightColdLevel = 3 & (bydata[10] >> 6);
                            int i = bydata[8] & 255;
                            FordXPCan.this.mCarAirState.m_OutSideTemp = i;
                            if (FordXPCan.this.m_OutSideTempOld != i) {
                                FordXPCan.this.m_OutSideTempOld = i;
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                                FordXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            FordXPCan.this.mCarAirState.byRearFunStrength = (bydata[6] >> 4) & 7;
                            FordXPCan.this.mCarAirState.bRearAirOn = (bydata[6] & 128) > 0;
                            int i2 = bydata[5] & 255;
                            int i3 = bydata[9] & 255;
                            int i4 = bydata[6] & 15;
                            FordXPCan.this.iLeftTempVal = i2;
                            FordXPCan.this.iRightTempVal = i3;
                            switchAirTemp(i2, i3, i4, 0);
                            if (FordXPCan.this.mCarType == 90 || FordXPCan.this.mCarType == 184 || FordXPCan.this.mCarType == 237) {
                                FordXPCan.this.mCarAirState.bSmallAutoHide = true;
                                FordXPCan.this.mCarAirState.bDualHide = true;
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, FordXPCan.mAirData, 0, 11);
                            if (Arrays.equals(FordXPCan.mAirData, FordXPCan.mAirDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(FordXPCan.mAirData, 0, FordXPCan.mAirDataold, 0, 11);
                            }
                            if (z) {
                                if (BaseCanNew.mApp.getVerticalToHorizontal()) {
                                    FordXPCan.this.mBaseHandler.sendEmptyMessage(4099);
                                }
                                FordXPCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:18:0x0086  */
                        /* JADX WARN: Code duplicated, block: B:48:0x018b  */
                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String strLoadTempText;
                            String str = "";
                            if (!FordXPCan.this.mIsManualAir) {
                                if (FordXPCan.this.mCarAirState.m_byTempUnit == 0) {
                                    if (leftTemp == 30) {
                                        strLoadTempText = FordXPCan.this.mContext.getString(R.string.lbl_lo);
                                    } else if (leftTemp == 60) {
                                        strLoadTempText = FordXPCan.this.mContext.getString(R.string.lbl_hi);
                                    } else if (leftTemp <= 30 || leftTemp >= 60) {
                                        strLoadTempText = "";
                                    } else {
                                        strLoadTempText = (((double) leftTemp) * 0.5d) + "°C";
                                    }
                                } else if (leftTemp == 119) {
                                    strLoadTempText = FordXPCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (leftTemp == 171) {
                                    strLoadTempText = FordXPCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (leftTemp <= 119 || leftTemp >= 171) {
                                    strLoadTempText = "";
                                } else {
                                    strLoadTempText = (((double) (leftTemp & 255)) * 0.5d) + "℉";
                                }
                            } else {
                                strLoadTempText = ((((double) leftTemp) * 0.5d) + 17.0d) + "°C";
                            }
                            if (!FordXPCan.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            if (!FordXPCan.this.tempEndWithF(strLoadTempText)) {
                                strLoadTempText = EventUtils.LoadTempText(FordXPCan.this.mContext, strLoadTempText, FordXPCan.this.mbTmpUnitC);
                            }
                            FordXPCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            Log.i(FordXPCan.TAG, "switchAirTemp: " + FordXPCan.this.mCarAirState.m_byLeftTemp + "mCarAirState.bAirOn  " + FordXPCan.this.mCarAirState.bAirOn);
                            if (!FordXPCan.this.mIsManualAir) {
                                if (FordXPCan.this.mCarAirState.m_byTempUnit == 0) {
                                    if (rightTemp == 30) {
                                        strLoadTempText = FordXPCan.this.mContext.getString(R.string.lbl_lo);
                                    } else if (rightTemp == 60) {
                                        strLoadTempText = FordXPCan.this.mContext.getString(R.string.lbl_hi);
                                    } else if (rightTemp <= 30 || rightTemp >= 60) {
                                        strLoadTempText = "";
                                    } else {
                                        strLoadTempText = (((double) rightTemp) * 0.5d) + "°C";
                                    }
                                } else if (rightTemp == 119) {
                                    strLoadTempText = FordXPCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (rightTemp == 171) {
                                    strLoadTempText = FordXPCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (rightTemp <= 119 || rightTemp >= 171) {
                                    strLoadTempText = "";
                                } else {
                                    strLoadTempText = (((double) (rightTemp & 255)) * 0.5d) + "℉";
                                }
                            }
                            if (!FordXPCan.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            if (!FordXPCan.this.tempEndWithF(strLoadTempText)) {
                                strLoadTempText = EventUtils.LoadTempText(FordXPCan.this.mContext, strLoadTempText, FordXPCan.this.mbTmpUnitC);
                            }
                            FordXPCan.this.mCarAirState.m_byRighTemp = strLoadTempText;
                            if (rearLeftTemp != 9 && rearLeftTemp >= 0 && rearLeftTemp < 9) {
                                str = "Level" + (rearLeftTemp + 1);
                            }
                            FordXPCan.this.mCarAirState.m_byRearLeftTemp = str;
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

    public static stSyncInfo GetstSyncInfo() {
        return m_stSyncInfo;
    }

    public static stSyncV3MenuInfo GetstSyncV3MenuInfo() {
        return m_stSyncV3MenuInfo;
    }

    public static stSyncV3MenuItemInfo GetstSyncV3MenuItemInfo() {
        return m_stSyncV3MenuItemInfo;
    }

    public static stSyncV3MediaPlayTimeInfo GetstSyncV3MediaPlayTimeInfo() {
        return m_stSyncV3MediaPlayTimeInfo;
    }

    public static stSyncV3PhoneCallInfo GetstSyncV3PhoneCallInfo() {
        return m_stSyncV3PhoneCallInfo;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        if (key == 12) {
            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 3);
            return;
        }
        if (key == 37) {
            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 42);
            return;
        }
        if (key == 50) {
            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 18);
            return;
        }
        if (key != 100) {
            switch (key) {
                case 0:
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 1);
                    break;
                case 1:
                    if (((this.mCarType == 238 || this.mCarType == 237) && this.mCarYear == 1) || this.mCarType == 91 || this.mCarType == 90) {
                        int i = this.mCarAirState.byFunStrength + 1;
                        sendVWAirKey(EventUtils.CARTYPE_KOLEOS_HI, i <= 7 ? i : 7);
                    } else {
                        sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 40);
                    }
                    break;
                case 2:
                    if (((this.mCarType == 238 || this.mCarType == 237) && this.mCarYear == 1) || this.mCarType == 91 || this.mCarType == 90) {
                        int i2 = this.mCarAirState.byFunStrength - 1;
                        sendVWAirKey(EventUtils.CARTYPE_KOLEOS_HI, i2 >= 0 ? i2 : 0);
                    } else {
                        sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 39);
                    }
                    break;
                case 3:
                    if ((this.mCarType == 238 && this.mCarYear == 1) || this.mCarType == 91) {
                        this.iLeftTempVal++;
                        if (this.mCarAirState.m_byTempUnit == 0) {
                            if (this.iLeftTempVal > 60) {
                                this.iLeftTempVal = 60;
                            }
                        } else if (this.iLeftTempVal > 171) {
                            this.iLeftTempVal = EventUtils.CARTYPE_KOLEOS_LO_LO;
                        }
                        sendVWAirKey(EventUtils.CARTYPE_Badao_HI_HI, this.iLeftTempVal);
                    } else if ((this.mCarType == 237 && this.mCarYear == 1) || this.mCarType == 90) {
                        int i3 = this.iLeftTempVal + 1;
                        this.iLeftTempVal = i3;
                        if (i3 > 30) {
                            this.iLeftTempVal = 30;
                        }
                        sendVWAirKey(EventUtils.CARTYPE_OLD_HUANGGUAN_LO, this.iLeftTempVal);
                    } else {
                        sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 36);
                    }
                    break;
                case 4:
                    if ((this.mCarType == 238 && this.mCarYear == 1) || this.mCarType == 91) {
                        this.iLeftTempVal--;
                        if (this.mCarAirState.m_byTempUnit == 0) {
                            if (this.iLeftTempVal < 30) {
                                this.iLeftTempVal = 30;
                            }
                        } else if (this.iLeftTempVal < 119) {
                            this.iLeftTempVal = 119;
                        }
                        sendVWAirKey(EventUtils.CARTYPE_Badao_HI_HI, this.iLeftTempVal);
                    } else if ((this.mCarType == 237 && this.mCarYear == 1) || this.mCarType == 90) {
                        int i4 = this.iLeftTempVal - 1;
                        this.iLeftTempVal = i4;
                        if (i4 < 0) {
                            this.iLeftTempVal = 0;
                        }
                        sendVWAirKey(EventUtils.CARTYPE_OLD_HUANGGUAN_LO, this.iLeftTempVal);
                    } else {
                        sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 35);
                    }
                    break;
                case 5:
                    if ((this.mCarType == 238 && this.mCarYear == 1) || this.mCarType == 91) {
                        this.iRightTempVal++;
                        if (this.mCarAirState.m_byTempUnit == 0) {
                            if (this.iRightTempVal > 60) {
                                this.iRightTempVal = 60;
                            }
                        } else if (this.iRightTempVal > 171) {
                            this.iRightTempVal = EventUtils.CARTYPE_KOLEOS_LO_LO;
                        }
                        sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO_LO, this.iRightTempVal);
                    } else if ((this.mCarType == 237 && this.mCarYear == 1) || this.mCarType == 90) {
                        int i5 = this.iLeftTempVal + 1;
                        this.iLeftTempVal = i5;
                        if (i5 > 30) {
                            this.iLeftTempVal = 30;
                        }
                        sendVWAirKey(EventUtils.CARTYPE_OLD_HUANGGUAN_LO, this.iLeftTempVal);
                    } else if (!this.mIsManualAir) {
                        sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 38);
                    } else {
                        sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 36);
                    }
                    break;
                case 6:
                    Log.i(TAG, "onClick: btnRightAirSub  " + this.mIsManualAir);
                    if ((this.mCarType == 238 && this.mCarYear == 1) || this.mCarType == 91) {
                        this.iRightTempVal--;
                        if (this.mCarAirState.m_byTempUnit == 0) {
                            if (this.iRightTempVal < 30) {
                                this.iRightTempVal = 30;
                            }
                        } else if (this.iRightTempVal < 119) {
                            this.iRightTempVal = 119;
                        }
                        sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO_LO, this.iRightTempVal);
                    } else if ((this.mCarType == 237 && this.mCarYear == 1) || this.mCarType == 90) {
                        int i6 = this.iLeftTempVal - 1;
                        this.iLeftTempVal = i6;
                        if (i6 < 0) {
                            this.iLeftTempVal = 0;
                        }
                        sendVWAirKey(EventUtils.CARTYPE_OLD_HUANGGUAN_LO, this.iLeftTempVal);
                    } else if (!this.mIsManualAir) {
                        sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 37);
                    } else {
                        sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 35);
                    }
                    break;
                case 7:
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 23);
                    break;
                case 8:
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 2);
                    break;
                case 9:
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 4);
                    break;
                case 10:
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 24);
                    break;
                default:
                    switch (key) {
                        case 15:
                            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 5);
                            break;
                        case 16:
                            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 6);
                            break;
                        case 17:
                            if (((this.mCarType == 238 || this.mCarType == 237) && this.mCarYear == 1) || this.mCarType == 91 || this.mCarType == 90) {
                                int i7 = this.mCarAirState.byLeftColdLevel + 1;
                                setSeatHotColdLevel(3, i7 <= 3 ? i7 : 0, this.mCarAirState.byRightColdLevel);
                            } else {
                                sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 44);
                            }
                            break;
                        case 18:
                            if (((this.mCarType == 238 || this.mCarType == 237) && this.mCarYear == 1) || this.mCarType == 91 || this.mCarType == 90) {
                                int i8 = this.mCarAirState.bLeftSeatHotLevel + 1;
                                setSeatHotColdLevel(1, i8 <= 3 ? i8 : 0, this.mCarAirState.bRightSeatHotLevel);
                            } else {
                                sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 43);
                            }
                            break;
                        case 19:
                            if (((this.mCarType == 238 || this.mCarType == 237) && this.mCarYear == 1) || this.mCarType == 91 || this.mCarType == 90) {
                                int i9 = this.mCarAirState.byRightColdLevel + 1;
                                setSeatHotColdLevel(4, this.mCarAirState.byLeftColdLevel, i9 <= 3 ? i9 : 0);
                            } else {
                                sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 46);
                            }
                            break;
                        case 20:
                            if (((this.mCarType == 238 || this.mCarType == 237) && this.mCarYear == 1) || this.mCarType == 91 || this.mCarType == 90) {
                                int i10 = this.mCarAirState.bRightSeatHotLevel + 1;
                                setSeatHotColdLevel(2, this.mCarAirState.bLeftSeatHotLevel, i10 <= 3 ? i10 : 0);
                            } else {
                                sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 45);
                            }
                            break;
                        case 21:
                            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 7);
                            break;
                        case 22:
                            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 32);
                            break;
                        case 23:
                            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 33);
                            break;
                        case 24:
                            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 34);
                            break;
                        default:
                            switch (key) {
                                case 28:
                                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 22);
                                    break;
                                case 29:
                                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 21);
                                    break;
                                case 30:
                                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 20);
                                    break;
                                case 31:
                                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 19);
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 17);
    }

    void sendVWAirKey(int key, int key1) {
        byte[] bArr = {-58, 2, 0, 0};
        bArr[2] = (byte) key;
        bArr[3] = (byte) key1;
        SendCmdLstToCanbus(bArr);
    }

    public void setSeatHotColdLevel(int iSeat, int iLSeatLevel, int iRSeatLevel) {
        int iBIT_ON = 0;
        if (iSeat == 1) {
            if (this.mCarAirState.byRightColdLevel > 0) {
                iBIT_ON = BIT_ON(0, 7);
                iRSeatLevel = this.mCarAirState.byRightColdLevel;
            } else {
                iRSeatLevel = this.mCarAirState.bRightSeatHotLevel;
            }
        } else if (iSeat == 2) {
            if (this.mCarAirState.byLeftColdLevel > 0) {
                iBIT_ON = BIT_ON(0, 6);
                iLSeatLevel = this.mCarAirState.byLeftColdLevel;
            } else {
                iLSeatLevel = this.mCarAirState.bLeftSeatHotLevel;
            }
        } else if (iSeat == 3) {
            iBIT_ON = BIT_ON(0, 6);
            if (this.mCarAirState.byRightColdLevel > 0) {
                iBIT_ON = BIT_ON(iBIT_ON, 7);
                iRSeatLevel = this.mCarAirState.byRightColdLevel;
            } else {
                iRSeatLevel = this.mCarAirState.bRightSeatHotLevel;
            }
        } else if (iSeat == 4) {
            iBIT_ON = BIT_ON(0, 7);
            if (this.mCarAirState.byLeftColdLevel > 0) {
                iBIT_ON = BIT_ON(iBIT_ON, 6);
                iLSeatLevel = this.mCarAirState.byLeftColdLevel;
            } else {
                iLSeatLevel = this.mCarAirState.bLeftSeatHotLevel;
            }
        }
        String str = TAG;
        Log.i(str, "iSeat = " + iSeat + ", iLSeatLevel = " + iLSeatLevel + ", iRSeatLevel = " + iRSeatLevel);
        Log.i(str, "iSeatStatus = 0x" + Integer.toHexString(iBIT_ON));
        int i = (iRSeatLevel << 2) | iBIT_ON | iLSeatLevel;
        Log.i(str, "iSeatData = 0x" + Integer.toHexString(i));
        sendVWAirKey(EventUtils.CARTYPE_Badao_HI_Old, i);
    }

    public boolean tempEndWithF(String strTemp) {
        return !TextUtils.isEmpty(strTemp) && (strTemp.endsWith("F") || strTemp.endsWith("f") || strTemp.endsWith("Ｆ") || strTemp.endsWith("ｆ") || strTemp.endsWith("℉"));
    }

    int isValidUserFreq(int radioNum) {
        getCurrRadioFreq(this.mProvider.getRecordInteger(SysProviderOpt.KEY_RADIO_ZONE_SETTINGS, 0));
        int i = this.mRadioMinFreq;
        if (radioNum < i) {
            return i;
        }
        int i2 = this.mRadioMaxFreq;
        if (radioNum > i2) {
            return i2;
        }
        int i3 = this.mRadioStepFreq;
        return i + (((radioNum - i) / i3) * i3);
    }

    void getCurrRadioFreq(int radioZoneType) {
        boolean z = this.mRadioBndNum < 2;
        if (radioZoneType == 0) {
            if (z) {
                this.mRadioMaxFreq = 10800;
                this.mRadioMinFreq = 8750;
                this.mRadioStepFreq = 5;
                return;
            } else {
                this.mRadioMaxFreq = EventUtils.CARTYPE_Beiqi_S50_LO;
                this.mRadioMinFreq = 522;
                this.mRadioStepFreq = 9;
                return;
            }
        }
        if (radioZoneType == 1) {
            if (z) {
                this.mRadioMaxFreq = 10790;
                this.mRadioMinFreq = 8750;
                this.mRadioStepFreq = 10;
                return;
            } else {
                this.mRadioMaxFreq = EventUtils.CARTYPE_Beiqi_S50_LO;
                this.mRadioMinFreq = 520;
                this.mRadioStepFreq = 10;
                return;
            }
        }
        if (radioZoneType == 2) {
            if (z) {
                this.mRadioMaxFreq = 10800;
                this.mRadioMinFreq = 8750;
                this.mRadioStepFreq = 10;
                return;
            } else {
                this.mRadioMaxFreq = EventUtils.CARTYPE_BYD_S6_HI;
                this.mRadioMinFreq = 530;
                this.mRadioStepFreq = 10;
                return;
            }
        }
        if (radioZoneType == 3) {
            if (z) {
                this.mRadioMaxFreq = 7400;
                this.mRadioMinFreq = EventUtils.CARTYPE_Leiding;
                this.mRadioStepFreq = 3;
                return;
            } else {
                this.mRadioMaxFreq = EventUtils.CARTYPE_Beiqi_S50_LO;
                this.mRadioMinFreq = 522;
                this.mRadioStepFreq = 9;
                return;
            }
        }
        if (radioZoneType == 4) {
            if (z) {
                this.mRadioMaxFreq = 9000;
                this.mRadioMinFreq = EventUtils.CARTYPE_SR7_LO;
                this.mRadioStepFreq = 10;
                return;
            } else {
                this.mRadioMaxFreq = 1629;
                this.mRadioMinFreq = 522;
                this.mRadioStepFreq = 9;
                return;
            }
        }
        if (radioZoneType != 5) {
            return;
        }
        if (z) {
            this.mRadioMaxFreq = 10800;
            this.mRadioMinFreq = 8750;
            this.mRadioStepFreq = 10;
        } else {
            this.mRadioMaxFreq = EventUtils.CARTYPE_BYD_S6_HI;
            this.mRadioMinFreq = 530;
            this.mRadioStepFreq = 9;
        }
    }

    public void SendReadyCmd() {
        SendCmdLstToCanbus(new byte[]{-58, 2, -95, EventUtils.CMD_SYS_RTC_TIME});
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
        byte[] bArr = {-64, 8, 7, 0, 0, 0, 0, 0, 0, 0};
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
            bArr[3] = 48;
        } else if (iMode == 10 || iMode == 11) {
            bArr[2] = 8;
            bArr[3] = 16;
        }
        SendCmdLstToCanbus(bArr);
    }

    public void SendMediaInfo(int iMode) {
        if (iMode == 40) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 6) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 7) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 5) {
            SendCmdLstToCanbus(new byte[]{-64, 2, 6, 18});
            try {
                Thread.sleep(100L);
                return;
            } catch (Exception e) {
                Log.e(TAG, "SendMediaInfo error " + e.toString());
                return;
            }
        }
        if (iMode == 3) {
            SendCmdLstToCanbus(new byte[]{-64, 2, 8, 19});
            try {
                Thread.sleep(100L);
            } catch (Exception e2) {
                Log.e(TAG, "SendMediaInfo error " + e2.toString());
            }
        }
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendMediaInfoToCan() {
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            int validMode = mApp.getEvtService().getValidMode();
            if (validMode == 11 || validMode == 10 || validMode == 7) {
                int validCurTrack = mApp.getEvtService().getValidCurTrack() + 1;
                int validTotTrack = mApp.getEvtService().getValidTotTrack();
                int secFromPosition = getSecFromPosition(mApp.getEvtService().getValidCurTime());
                int minFromPosition = getMinFromPosition(mApp.getEvtService().getValidCurTime());
                if (validMode == 7) {
                    SendCmdLstToCanbus(new byte[]{-64, 8, 11, 48, 0, 0, 0, 0, 0, 0});
                } else {
                    byte[] bArr = {-64, 8, 8, 16, 0, 0, 0, 0, 0, 0};
                    int i = validCurTrack & 255;
                    bArr[4] = (byte) i;
                    bArr[5] = (byte) (i << 8);
                    int i2 = validTotTrack & 255;
                    bArr[6] = (byte) i2;
                    bArr[7] = (byte) (i2 << 8);
                    bArr[8] = (byte) (minFromPosition & 255);
                    bArr[9] = (byte) (secFromPosition & 255);
                    SendCmdLstToCanbus(bArr);
                }
                String validModeTitleInfor = mApp.getEvtService().getValidModeTitleInfor();
                if (validModeTitleInfor == null) {
                    validModeTitleInfor = "";
                }
                String strReplace = validModeTitleInfor.trim().replace(" ", "");
                if (strReplace.length() <= 0 || strReplace.length() > 20) {
                    strReplace = strReplace.length() > 20 ? strReplace.substring(0, 18) + ".." : EnvironmentCompat.MEDIA_UNKNOWN;
                }
                Log.i(TAG, "sendMediaInfoToCan  title: " + strReplace);
                sendStrInfoToCan(strReplace, 3);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleBTPhoneNumEvent(String phoneNum) {
        sendStrInfoToCan(phoneNum, 1);
    }

    private void sendStrInfoToCan(String str, int type) {
        if (str == null) {
            return;
        }
        byte[] bArr = new byte[(str.length() * 2) + 4];
        bArr[0] = -53;
        bArr[1] = (byte) ((str.length() * 2) + 2);
        bArr[2] = 17;
        bArr[3] = (byte) type;
        byte[] bArrStringToUnicode0 = stringToUnicode0(str);
        if (bArrStringToUnicode0 != null) {
            Log.i(TAG, "sendStrInfoToCan name str len = " + bArrStringToUnicode0.length);
            ArrayCopyUtil.arraycopy(bArrStringToUnicode0, 0, bArr, 4, str.length() * 2);
            SendCmdLstToCanbus(bArr);
        }
    }

    public static byte[] stringToUnicode0(String s) {
        byte[] bArr = new byte[s.length() * 2];
        for (int i = 0; i < s.length(); i++) {
            char cCharAt = s.charAt(i);
            int i2 = i * 2;
            bArr[i2] = (byte) ((cCharAt >> '\b') & 255);
            bArr[i2 + 1] = (byte) (cCharAt & 255);
        }
        return bArr;
    }

    public void SendVolInfo() {
        byte mainVolval;
        boolean zIsMuteOn;
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                mainVolval = 0;
                zIsMuteOn = false;
            } else {
                mainVolval = mApp.getEvtService().getMainVolval();
                try {
                    zIsMuteOn = mApp.getEvtService().IsMuteOn();
                } catch (RemoteException e) {
                    e = e;
                    e.printStackTrace();
                    zIsMuteOn = false;
                }
            }
        } catch (RemoteException e2) {
            e = e2;
            mainVolval = 0;
        }
        byte[] bArr = {-60, 1, 0};
        if (zIsMuteOn) {
            bArr[2] = (byte) BIT_ON(0, 7);
        } else {
            bArr[2] = mainVolval;
        }
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void onLocalChange() {
        this.mHandler.sendEmptyMessage(4101);
    }

    public void sendMCUKey(int key) {
        sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", key);
    }

    public void sendBluetoothContralKey(int key, String value) {
        Intent intent = new Intent(EventUtils.BLUETOOTH_CONTRAL_ACTION);
        intent.putExtra(EventUtils.BLUETOOTH_CONTRAL_KEY, key);
        intent.putExtra(EventUtils.BLUETOOTH_CONTRAL_VALUE_STR, value);
        this.mContext.sendBroadcast(intent);
    }
}
