package com.szchoiceway.canbus.VinFast;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.FengTian.stBasicInfo;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.VerticalSeekBar;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class VinFastCan extends BaseCanNew implements SeekBar.OnSeekBarChangeListener {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_CAR_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_SCREEN_BACK_CMD = 126;
    public static final byte CAN_CURR_VEDIO_SOURCE_REQUEST_CMD = 125;
    public static final byte CAN_ENGINE_SPPEED_INFO_CMD = 104;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_ORIGINAL_CAR_VOL_INFO_CMD = 124;
    public static final byte CAN_SPPEED_INFO_CMD = 106;
    public static final byte CAN_SYNC_AUDIO_SWITCH_REQUEST_CMD = 107;
    public static final byte CAN_SYNC_VEDIO_SWITCH_REQUEST_CMD = 108;
    public static final byte CAN_VERSION_INFO_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 102;
    protected static final String TAG = "VinFastCan";
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_CAN_NEW_AIR_INFO_EVT = 4163;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private boolean autoSwitch;
    private boolean bAndroidSwitch;
    private boolean bMoveFanlevelPosition;
    private boolean bPower;
    private boolean bPowerWakeUp;
    int downUpState;
    public int iHostBtnKey;
    public int[] iRadarArray3;
    private int lastMode;
    private Handler mHandler;
    protected SysInforModule mModel;
    private int mRequestNum;
    int mScreenHeight;
    int mScreenWidth;
    private String mTopActClassName;
    private String mTopClassName;
    private String mTopPackageName;
    int mX;
    int mXpos;
    int mY;
    int mYpos;
    protected boolean mbExitRecThread;
    private int miValidMode;
    RelativeLayout mlytHighLanderRearAir;
    private String sOutsideTempOld;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static byte[] mAirData = new byte[9];
    private static byte[] mAirDataold = new byte[20];
    private static byte[] mAirDataoldRear = new byte[20];
    private static long mCurTick = 0;

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_vinfast_air_td;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    static /* synthetic */ int access$3608(VinFastCan vinFastCan) {
        int i = vinFastCan.mRequestNum;
        vinFastCan.mRequestNum = i + 1;
        return i;
    }

    public VinFastCan(Context context) {
        super(context);
        this.mModel = new SysInforModule();
        this.mbExitRecThread = false;
        this.mTopActClassName = "";
        this.iRadarArray3 = new int[5];
        this.mlytHighLanderRearAir = null;
        this.mRequestNum = 0;
        this.miValidMode = 0;
        this.lastMode = 99;
        this.autoSwitch = false;
        this.bAndroidSwitch = false;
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
        this.sOutsideTempOld = "";
        this.bMoveFanlevelPosition = true;
        this.mTopPackageName = "";
        this.mTopClassName = "";
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.VinFast.VinFastCan.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int recordInteger;
                int i = message.what;
                if (i == 4096) {
                    VinFastCan.this.refreshAirUI();
                    return;
                }
                if (i == VinFastCan.WHAT_CAN_CAR_CONSOLE_EVT) {
                    Log.i(VinFastCan.TAG, "msg.arg1 = " + message.arg1);
                    VinFastCan.this.OnStartActivity(message.arg1);
                    return;
                }
                if (i == VinFastCan.WHAT_CAN_NEW_AIR_INFO_EVT) {
                    Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                    intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, VinFastCan.this.mCarAirState);
                    VinFastCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    return;
                }
                if (i == 4101) {
                    Locale locale = Locale.getDefault();
                    String language = locale.getLanguage();
                    String lowerCase = locale.getCountry().toLowerCase();
                    Log.i(VinFastCan.TAG, "onReceive: ACTION_LOCALE_CHANGED == " + language + " | country ==  " + lowerCase);
                    if ("zh".equals(language) || "us".equals(lowerCase) || "de".equals(language) || "it".equals(lowerCase)) {
                        return;
                    }
                    if ("fr".equals(language)) {
                        "fr".equals(lowerCase);
                        return;
                    }
                    if ("es".equals(language)) {
                        "es".equals(lowerCase);
                        return;
                    }
                    if ("tr".equals(language) || "ru".equals(language) || "nl".equals(language) || "pl".equals(language) || "se".equals(language)) {
                        return;
                    }
                    "pt".equals(language);
                    return;
                }
                if (i == 4102) {
                    if (VinFastCan.this.mBTConnectState >= 4) {
                        VinFastCan.this.hideCarAirWnd();
                        return;
                    }
                    return;
                }
                if (i == 4146) {
                    Intent intent2 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent2.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    VinFastCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                    VinFastCan.this.mHandler.removeMessages(4146);
                    VinFastCan.this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
                    return;
                }
                if (i != VinFastCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                if (VinFastCan.this.bFirstPowerOn) {
                    VinFastCan.this.bFirstPowerOn = false;
                    VinFastCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    VinFastCan.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                    VinFastCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                    VinFastCan.this.mRequestNum = 0;
                }
                if (VinFastCan.this.mRequestNum < 3) {
                    VinFastCan.access$3608(VinFastCan.this);
                    VinFastCan.this.sendQToCan((byte) 48, (byte) 0);
                    VinFastCan.this.sendQToCan((byte) 36, (byte) 0);
                    if (Build.VERSION.SDK_INT >= 27) {
                        recordInteger = VinFastCan.this.mProvider.getRecordInteger("Sys_Backcar_type_key_set", 0);
                    } else {
                        recordInteger = !VinFastCan.this.mProvider.getRecordBoolean("Sys_Backcar_type_key_set", false) ? 1 : 0;
                    }
                    byte[] bArr = {EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 2, 0};
                    if (recordInteger == 0 || recordInteger == 4) {
                        bArr[3] = 0;
                    } else {
                        bArr[3] = 1;
                    }
                    VinFastCan.this.SendCmdLstToCanbus(bArr);
                }
                VinFastCan.this.mHandler.removeMessages(VinFastCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                VinFastCan.this.mHandler.sendEmptyMessageDelayed(VinFastCan.WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
            }
        };
        this.mProvider.updateRecord(SysProviderOpt.MONDEO_CAR_PHONE_CALL_STATE, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
        this.mSystemTitleHeight = mApp.getStatusBarHeight();
        int[] iArr = this.iRadarArray3;
        iArr[0] = 160;
        iArr[1] = 30;
        iArr[2] = 60;
        iArr[3] = 90;
        iArr[4] = 110;
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2500L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        Log.i(TAG, "***VinFastCan****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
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
    public void onStartActivity(int iMode) {
        Log.i(TAG, "onStartActivity = " + iMode);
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
        int[] iArr = {R.id.VTSbAirLevel, R.id.VTSbRightAirLevel};
        for (int i = 0; i < 2; i++) {
            VerticalSeekBar verticalSeekBar = (VerticalSeekBar) this.mCarAirView.findViewById(iArr[i]);
            if (verticalSeekBar != null) {
                verticalSeekBar.setOnSeekBarChangeListener(this);
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        Log.i(TAG, "onProgressChanged fromUser: " + fromUser + ", progress: " + progress);
        if (fromUser) {
            switch (seekBar.getId()) {
                case R.id.VTSbAirLevel /* -1609955300 */:
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 53, progress);
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0, 0);
                    break;
                case R.id.VTSbRightAirLevel /* -1609955299 */:
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 65, progress);
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0, 0);
                    break;
            }
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        Log.i(TAG, "key = " + key);
        if (key == 12) {
            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 3);
            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
            return;
        }
        if (key == 42) {
            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 25);
            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
            return;
        }
        if (key != 46) {
            switch (key) {
                case 0:
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 53, 0);
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0, 0);
                    break;
                case 1:
                    int i = this.mCarAirState.byFunStrength + 1;
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 53, i <= 7 ? i : 7);
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0, 0);
                    break;
                case 2:
                    int i2 = this.mCarAirState.byFunStrength - 1;
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 53, i2 >= 1 ? i2 : 1);
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0, 0);
                    break;
                case 3:
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 49);
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case 4:
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 50);
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case 5:
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 51);
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case 6:
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 52);
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case 7:
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 23);
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case 8:
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 2);
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case 9:
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 4);
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case 10:
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 24);
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                default:
                    switch (key) {
                        case 21:
                            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 7);
                            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                            break;
                        case 22:
                            break;
                        case 23:
                            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 56);
                            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                            break;
                        case 24:
                            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 57);
                            sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                            break;
                        default:
                            switch (key) {
                                case 55:
                                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 26);
                                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                                    break;
                                case 56:
                                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 65, 0);
                                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0, 0);
                                    break;
                                case 57:
                                    int i3 = this.mCarAirState.byRightFunStrength + 1;
                                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 65, i3 <= 7 ? i3 : 7);
                                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0, 0);
                                    break;
                                case 58:
                                    int i4 = this.mCarAirState.byRightFunStrength - 1;
                                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 65, i4 >= 1 ? i4 : 1);
                                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0, 0);
                                    break;
                            }
                            break;
                    }
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 5);
                    sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
            }
            return;
        }
        sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 8);
        sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_START);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_END);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction("com.szchoiceway.eventservice.navmode");
        intentFilter.addAction(EventUtils.CAN_CAR_CONSOLE_EVT);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
        intentFilter.addAction(EventUtils.ACTION_NOTIFY_NAVI_SOUND_STATUS);
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    protected void startReceiveThread() {
        this.mbExitRecThread = false;
    }

    public void stopReceiveThread() {
        this.mbExitRecThread = true;
    }

    void sendVWAirKey(int key, int key1) {
        byte[] bArr = {-58, 2, 0, 0};
        bArr[2] = (byte) key;
        bArr[3] = (byte) key1;
        SendCmdLstToCanbus(bArr);
    }

    void sendVWAirKey(int key, int key1, int data) {
        byte[] bArr = {-58, 3, 0, 0, 0};
        bArr[2] = (byte) key;
        bArr[3] = (byte) key1;
        bArr[4] = (byte) data;
        SendCmdLstToCanbus(bArr);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            int i = 0;
            if (action.equals(EventUtils.ACTION_BACKCAR_START)) {
                if (VinFastCan.this.mProvider.getRecordInteger("Sys_Backcar_type_key_set", 0) == 0) {
                    VinFastCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, -89, 1});
                    return;
                } else {
                    VinFastCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, -89, 2});
                    return;
                }
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                VinFastCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                        return;
                    }
                    VinFastCan.this.miValidMode = BaseCanNew.mApp.getEvtService().getValidMode();
                    Log.i(VinFastCan.TAG, "****iValidMode**** == " + VinFastCan.this.miValidMode);
                    if (VinFastCan.this.miValidMode == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue()) {
                        BaseCanNew.bFirstRecAir = true;
                        VinFastCan.this.mHandler.sendEmptyMessageDelayed(VinFastCan.WHAT_CAN_NEW_AIR_INFO_EVT, 500L);
                        return;
                    }
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                VinFastCan.this.SendVolInfo();
                return;
            }
            if (action.equals(EventUtils.CAN_CAR_CONSOLE_EVT)) {
                Log.i(VinFastCan.TAG, EventUtils.CAN_CAR_CONSOLE_EVT);
                int intExtra = intent.getIntExtra("MODE", 0);
                Log.i(VinFastCan.TAG, "iMode = " + intExtra);
                Message messageObtainMessage = VinFastCan.this.mHandler.obtainMessage();
                messageObtainMessage.what = VinFastCan.WHAT_CAN_CAR_CONSOLE_EVT;
                messageObtainMessage.arg1 = intExtra;
                VinFastCan.this.mHandler.sendMessage(messageObtainMessage);
                return;
            }
            if (action.equals(EventUtils.ACTION_NOTIFY_NAVI_SOUND_STATUS)) {
                int intExtra2 = intent.getIntExtra(EventUtils.ACTION_NAVI_SOUND_DATA, 0);
                Log.i(VinFastCan.TAG, "ACTION_NOTIFY_NAVI_SOUND_STATUS iNavSoundPlaying = " + intExtra2);
                try {
                    if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                        return;
                    }
                    VinFastCan.this.miValidMode = BaseCanNew.mApp.getEvtService().getValidMode();
                    Log.i(VinFastCan.TAG, "****iValidMode**** == " + VinFastCan.this.miValidMode);
                    if (BaseCanNew.mApp.getEvtService().GetBTStatus() < 4 && VinFastCan.this.miValidMode == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue()) {
                        VinFastCan vinFastCan = VinFastCan.this;
                        if (intExtra2 != 1) {
                            i = 1;
                        }
                        vinFastCan.sendTDFordAirKey(EventUtils.CARTYPE_OLD_BADAO_LO_LO, i);
                        return;
                    }
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                VinFastCan.this.mX = intent.getIntExtra("xx", 0);
                VinFastCan.this.mY = intent.getIntExtra("yy", 0);
                VinFastCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                VinFastCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                VinFastCan.this.downUpState = intent.getIntExtra("State", 0);
                VinFastCan vinFastCan2 = VinFastCan.this;
                vinFastCan2.mXpos = (int) (((((double) vinFastCan2.mX) * 1.0d) / ((double) VinFastCan.this.mScreenWidth)) * 960.0d);
                VinFastCan vinFastCan3 = VinFastCan.this;
                vinFastCan3.mYpos = (int) (((((double) vinFastCan3.mY) * 1.0d) / ((double) VinFastCan.this.mScreenHeight)) * 1280.0d);
                VinFastCan vinFastCan4 = VinFastCan.this;
                vinFastCan4.sendTouchPosTDFord(vinFastCan4.mXpos, VinFastCan.this.mYpos, VinFastCan.this.downUpState);
            }
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleBTStateEvent() {
        this.mHandler.sendEmptyMessage(4102);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleMCUButtonKeyEvent(int iKey, int ikeyState) {
        int i;
        Log.i(TAG, "handleMCUButtonKeyEvent iKey ikeyState = " + iKey + " | " + ikeyState);
        if (ikeyState == 1 || ikeyState == 2) {
            if (SystemClock.elapsedRealtime() - mCurTick > 200) {
                mCurTick = SystemClock.elapsedRealtime();
            } else if (iKey != 1) {
                return;
            }
            if (iKey == 2) {
                this.iHostBtnKey = 104;
            } else if (iKey == 3) {
                this.iHostBtnKey = 105;
            } else if (iKey == 4) {
                this.iHostBtnKey = 106;
            } else if (iKey == 1) {
                if (ikeyState == 2) {
                    this.bPower = true;
                    this.iHostBtnKey = 96;
                } else {
                    this.bPower = false;
                    this.iHostBtnKey = 0;
                }
                if (this.bPowerWakeUp) {
                    this.bPowerWakeUp = false;
                    this.iHostBtnKey = 96;
                }
            }
            if (ikeyState == 1) {
                sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, this.iHostBtnKey);
            } else if (ikeyState == 2 && this.bPower && (i = this.iHostBtnKey) == 96) {
                sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, i);
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.VinFast.VinFastCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    VinFastCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.VinFast.VinFastCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                VinFastCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            VinFastCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(VinFastCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 102) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b != 104) {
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
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 106:
                                                OnHandleCanCarSpeedInfoCmd(bydata);
                                                break;
                                            case 107:
                                                OnHandleCanAutoParkingassistSysStatus(bydata);
                                                break;
                                            case 108:
                                                OnHandleCanVideoSwitchCmd(bydata);
                                                break;
                                            default:
                                                switch (b) {
                                                    case 124:
                                                        OnHandleCanOriginalCarVolInfoCmd(bydata);
                                                        break;
                                                    case 125:
                                                        OnHandleCanRequestCurVideoCmd(bydata);
                                                        break;
                                                    case 126:
                                                        OnHandleCanScreenBackCmd(bydata);
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanCarEngineSpeedCmd(bydata);
                        }

                        public void OnHandleCanScreenBackCmd(byte[] bydata) {
                            Log.i(VinFastCan.TAG, "OnHandleCanScreenBackCmd: " + EventUtils.bytesToHexString(bydata));
                        }

                        public void OnHandleCanRequestCurVideoCmd(byte[] bydata) {
                            boolean zIsBackCarConneted;
                            Log.i(VinFastCan.TAG, "OnHandleCanRequestCurVideoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 255) == 1) {
                                try {
                                    if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                        zIsBackCarConneted = false;
                                    } else {
                                        zIsBackCarConneted = BaseCanNew.mApp.getEvtService().IsBackCarConneted();
                                        BaseCanNew.mApp.getEvtService().getValidMode();
                                    }
                                    if (!zIsBackCarConneted) {
                                        if (EventUtils.checkActivityIsRuning(VinFastCan.this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity")) {
                                            VinFastCan.this.sendTDFordAirKey(EventUtils.CARTYPE_OLD_BADAO_LO_HI, 1);
                                            return;
                                        } else {
                                            VinFastCan.this.sendTDFordAirKey(EventUtils.CARTYPE_OLD_BADAO_LO_HI, 2);
                                            return;
                                        }
                                    }
                                    if (VinFastCan.this.mProvider.getRecordInteger("Sys_Backcar_type_key_set", 0) == 0) {
                                        VinFastCan.this.sendTDFordAirKey(EventUtils.CARTYPE_OLD_BADAO_LO_HI, 1);
                                    } else {
                                        VinFastCan.this.sendTDFordAirKey(EventUtils.CARTYPE_OLD_BADAO_LO_HI, 2);
                                    }
                                } catch (RemoteException e) {
                                    e.printStackTrace();
                                }
                            }
                        }

                        public void OnHandleCanOriginalCarVolInfoCmd(byte[] bydata) {
                            Log.i(VinFastCan.TAG, "OnHandleCanOriginalCarVolInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = 3 & (bydata[3] >> 6);
                            int i2 = bydata[4] & 255;
                            if (i == 1) {
                                i2 = 0;
                            }
                            Intent intent = new Intent(EventUtils.CAR_MAIN_VOL_EVT);
                            intent.putExtra(EventUtils.CAR_MAIN_VOL_EVT_TRA, i2);
                            VinFastCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVideoSwitchCmd(byte[] bydata) {
                            Log.i(VinFastCan.TAG, "OnHandleCanVideoSwitchCmd: " + EventUtils.bytesToHexString(bydata));
                            try {
                                if ((BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) ? false : BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    return;
                                }
                                if ((bydata[3] & 255) == 1) {
                                    if (!VinFastCan.this.autoSwitch) {
                                        try {
                                            VinFastCan.this.lastMode = BaseCanNew.mApp.getEvtService().getValidMode();
                                        } catch (RemoteException e) {
                                            e.printStackTrace();
                                        }
                                        VinFastCan.this.autoSwitch = true;
                                        VinFastCan.this.sendMuteTime(30);
                                        VinFastCan.this.getCurrTopPackageName();
                                        Log.i(VinFastCan.TAG, "mTopPackageName = " + VinFastCan.this.mTopPackageName);
                                        Log.i(VinFastCan.TAG, "mTopClassName = " + VinFastCan.this.mTopClassName);
                                    }
                                    VinFastCan.this.bAndroidSwitch = true;
                                    EventUtils.startActivityIfNotRuning(BaseCanNew.mApp, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                                    return;
                                }
                                if ((bydata[3] & 255) == 2) {
                                    Log.i(VinFastCan.TAG, "OnHandleCanVideoSwitchCmd: lastMode     " + VinFastCan.this.lastMode);
                                    if (VinFastCan.this.autoSwitch) {
                                        if (VinFastCan.this.mTopPackageName != null && VinFastCan.this.mTopClassName != null && VinFastCan.this.mTopPackageName.length() > 0 && VinFastCan.this.mTopClassName.length() > 0) {
                                            EventUtils.startActivityIfNotRuning(VinFastCan.this.mContext, VinFastCan.this.mTopPackageName, VinFastCan.this.mTopClassName);
                                        }
                                    } else {
                                        VinFastCan.this.sendBroadcastCanKeyExtra(VinFastCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 9);
                                    }
                                    VinFastCan.this.autoSwitch = false;
                                    VinFastCan.this.bAndroidSwitch = false;
                                    return;
                                }
                                if ((bydata[3] & 255) == 3) {
                                    if (VinFastCan.this.autoSwitch && VinFastCan.this.mTopPackageName != null && VinFastCan.this.mTopClassName != null && VinFastCan.this.mTopPackageName.length() > 0 && VinFastCan.this.mTopClassName.length() > 0) {
                                        EventUtils.startActivityIfNotRuning(VinFastCan.this.mContext, VinFastCan.this.mTopPackageName, VinFastCan.this.mTopClassName);
                                    }
                                    VinFastCan.this.mTopPackageName = "";
                                    VinFastCan.this.mTopClassName = "";
                                    VinFastCan.this.autoSwitch = false;
                                    return;
                                }
                                if ((bydata[3] & 255) == 153) {
                                    if (VinFastCan.this.bAndroidSwitch) {
                                        VinFastCan.this.bAndroidSwitch = false;
                                        if ("com.android.atslcarconsole".equals(VinFastCan.this.mTopPackageName)) {
                                            VinFastCan.this.sendBroadcastCanKeyExtra(VinFastCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 9);
                                        } else if (VinFastCan.this.mTopPackageName != null && VinFastCan.this.mTopClassName != null && VinFastCan.this.mTopPackageName.length() > 0 && VinFastCan.this.mTopClassName.length() > 0) {
                                            EventUtils.startActivityIfNotRuning(VinFastCan.this.mContext, VinFastCan.this.mTopPackageName, VinFastCan.this.mTopClassName);
                                        }
                                        VinFastCan.this.mTopPackageName = "";
                                        VinFastCan.this.mTopClassName = "";
                                        return;
                                    }
                                    VinFastCan.this.getCurrTopPackageName();
                                    Log.i(VinFastCan.TAG, "mTopPackageName = " + VinFastCan.this.mTopPackageName);
                                    Log.i(VinFastCan.TAG, "mTopClassName = " + VinFastCan.this.mTopClassName);
                                    if ("com.android.atslcarconsole".equals(VinFastCan.this.mTopPackageName)) {
                                        VinFastCan.this.sendBroadcastCanKeyExtra(VinFastCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 9);
                                    } else {
                                        VinFastCan.this.bAndroidSwitch = true;
                                        EventUtils.startActivityIfNotRuning(BaseCanNew.mApp, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                                    }
                                }
                            } catch (RemoteException e2) {
                                e2.printStackTrace();
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            VinFastCan vinFastCan = VinFastCan.this;
                            stBasicInfo stbasicinfo = VinFastCan.m_stBasicInfo;
                            int i = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                            stbasicinfo.iSpeedVal = i;
                            vinFastCan.iCarSpeed = i;
                            byte[] bArr = {(byte) VinFastCan.this.iCarSpeed, VinFastCan.this.byEngineSpeedH, VinFastCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            VinFastCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            VinFastCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            VinFastCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) VinFastCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            VinFastCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanAutoParkingassistSysStatus(byte[] lpCmdData) {
                            Log.i(VinFastCan.TAG, "OnHandleCanAutoParkingassistSysStatus: " + EventUtils.bytesToHexString(lpCmdData));
                            try {
                                BaseCanNew.mApp.getEvtService().getValidMode();
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            if (lpCmdData[3] == 1) {
                                VinFastCan.this.mProvider.updateRecord(SysProviderOpt.MONDEO_CAR_PHONE_CALL_STATE, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                            } else {
                                VinFastCan.this.mProvider.updateRecord(SysProviderOpt.MONDEO_CAR_PHONE_CALL_STATE, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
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

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(VinFastCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                        } else if (BaseCanNew.iCanCar_button == 14) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 15) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 24) {
                                            EventUtils.startActivityIfNotRuning(VinFastCan.this.mContext, "com.lifetek.bravigo_ai", "com.example.bravigo_ai.MainActivity");
                                        } else if (BaseCanNew.iCanCar_button == 25) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 90) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 91) {
                                            BaseCanNew.g_byKeyVal = 16;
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
                            Log.i(VinFastCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                VinFastCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                VinFastCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                VinFastCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                VinFastCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                VinFastCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                VinFastCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                VinFastCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                VinFastCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                VinFastCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                VinFastCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                VinFastCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (VinFastCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (VinFastCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (VinFastCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (VinFastCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (VinFastCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            Log.i(VinFastCan.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                VinFastCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if ((bydata[4] & 2) == 0) {
                                VinFastCan.this.mProvider.updateRecord(SysProviderOpt.MONDEO_CAR_PHONE_CALL_STATE, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(VinFastCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = (SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData) / EventUtils.CARTYPE_OULANDE_NEW_HI;
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON(i / EventUtils.CARTYPE_MAITENG2017_MANUAL_LO, 7);
                            }
                            if (BaseCanNew.mApp != null) {
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(VinFastCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = 0;
                            for (int i2 = 3; i2 < 7; i2++) {
                                if (bydata[i2] >= 0 && bydata[i2] <= 4) {
                                    i = bydata[i2] & 255;
                                }
                                BaseCanNew.m_stBackRadarInfo[i2 - 3] = (byte) VinFastCan.this.iRadarArray3[i];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(VinFastCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(VinFastCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = 0;
                            for (int i2 = 3; i2 < 7; i2++) {
                                if (bydata[i2] >= 0 && bydata[i2] <= 4) {
                                    i = bydata[i2] & 255;
                                }
                                BaseCanNew.m_stHeadRadarInfo[i2 - 3] = (byte) VinFastCan.this.iRadarArray3[i];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(VinFastCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String str;
                            String strLoadTempText;
                            Log.i(VinFastCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 64) > 0) {
                                VinFastCan.this.mCarAirState.bAcOn = true;
                            } else {
                                VinFastCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                VinFastCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                VinFastCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                VinFastCan.this.mCarAirState.bNanoeOn = true;
                            } else {
                                VinFastCan.this.mCarAirState.bNanoeOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                VinFastCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                VinFastCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                VinFastCan.this.mCarAirState.bDualOn = true;
                            } else {
                                VinFastCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                VinFastCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                VinFastCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            VinFastCan.this.mCarAirState.bMaxFrontOnHide = true;
                            if ((bydata[3] & 1) > 0) {
                                VinFastCan.this.mCarAirState.bRightAuto = true;
                            } else {
                                VinFastCan.this.mCarAirState.bRightAuto = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                VinFastCan.this.mCarAirState.bFunDirectHead = true;
                                VinFastCan.this.mCarAirState.bFunDirectHead_Right = true;
                            } else {
                                VinFastCan.this.mCarAirState.bFunDirectHead = false;
                                VinFastCan.this.mCarAirState.bFunDirectHead_Right = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                VinFastCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                VinFastCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                VinFastCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                VinFastCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                VinFastCan.this.mCarAirState.bAirOn = true;
                            } else {
                                VinFastCan.this.mCarAirState.bAirOn = false;
                            }
                            VinFastCan.this.mCarAirState.byFunStrength = bydata[4] & 7;
                            VinFastCan.this.mCarAirState.m_byTempUnit = 0;
                            if ((bydata[7] & 128) > 0) {
                                VinFastCan.this.mCarAirState.bAcMax = true;
                            } else {
                                VinFastCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                VinFastCan.this.mCarAirState.bFunDirectLevel_Right = true;
                            } else {
                                VinFastCan.this.mCarAirState.bFunDirectLevel_Right = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                VinFastCan.this.mCarAirState.bFunDirectFoot_Right = true;
                            } else {
                                VinFastCan.this.mCarAirState.bFunDirectFoot_Right = false;
                            }
                            if ((bydata[7] & 16) > 0) {
                                VinFastCan.this.mCarAirState.bRightAirOn = true;
                            } else {
                                VinFastCan.this.mCarAirState.bRightAirOn = false;
                            }
                            VinFastCan.this.mCarAirState.byRightFunStrength = bydata[7] & 7;
                            switchAirTemp(bydata[5] & 255, bydata[6] & 255, 0, 0);
                            int i = bydata[8] & 255;
                            if ((bydata[8] & 128) > 0) {
                                str = (i + InputDeviceCompat.SOURCE_ANY) + "℃";
                            } else {
                                str = i + "℃";
                            }
                            if (VinFastCan.this.mCarAirState.m_byTempUnit == 1) {
                                strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp, str, false);
                            } else {
                                strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp, str, VinFastCan.this.mbTmpUnitC);
                            }
                            if (!VinFastCan.this.sOutsideTempOld.equals(strLoadTempText)) {
                                VinFastCan.this.sOutsideTempOld = strLoadTempText;
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                VinFastCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            boolean z = false;
                            for (int i2 = 0; i2 < 9; i2++) {
                                if (bydata[i2] != VinFastCan.mAirDataold[i2]) {
                                    z = true;
                                }
                                VinFastCan.mAirDataold[i2] = bydata[i2];
                            }
                            Log.i(VinFastCan.TAG, "bFirstRecAir = " + BaseCanNew.bFirstRecAir);
                            if (z || BaseCanNew.bFirstRecAir) {
                                BaseCanNew.bFirstRecAir = false;
                                VinFastCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, VinFastCan.this.mCarAirState);
                                VinFastCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:17:0x007e  */
                        /* JADX WARN: Code duplicated, block: B:42:0x012c  */
                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String string;
                            String string2;
                            if (VinFastCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (leftTemp == 32) {
                                    string = VinFastCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (leftTemp == 64) {
                                    string = VinFastCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (leftTemp < 33 || leftTemp > 63) {
                                    string = "";
                                } else {
                                    string = (((double) leftTemp) * 0.5d) + "°C";
                                }
                            } else if (leftTemp == 32) {
                                string = VinFastCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 64) {
                                string = VinFastCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (leftTemp <= 119 || leftTemp >= 174) {
                                string = "";
                            } else {
                                string = (((double) (leftTemp & 255)) * 0.5d) + "℉";
                            }
                            if (!VinFastCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            if (!VinFastCan.this.tempEndWithF(string)) {
                                string = EventUtils.LoadTempText(VinFastCan.this.mContext, string, VinFastCan.this.mbTmpUnitC);
                            }
                            VinFastCan.this.mCarAirState.m_byLeftTemp = string;
                            if (VinFastCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (rightTemp == 32) {
                                    string2 = VinFastCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (rightTemp == 64) {
                                    string2 = VinFastCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (rightTemp < 33 || rightTemp > 63) {
                                    string2 = "";
                                } else {
                                    string2 = (((double) rightTemp) * 0.5d) + "°C";
                                }
                            } else if (rightTemp == 32) {
                                string2 = VinFastCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 64) {
                                string2 = VinFastCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (rightTemp <= 119 || rightTemp >= 174) {
                                string2 = "";
                            } else {
                                string2 = (((double) (rightTemp & 255)) * 0.5d) + "℉";
                            }
                            if (!VinFastCan.this.mCarAirState.bRightAirOn) {
                                string2 = "";
                            }
                            if (!VinFastCan.this.tempEndWithF(string2)) {
                                string2 = EventUtils.LoadTempText(VinFastCan.this.mContext, string2, VinFastCan.this.mbTmpUnitC);
                            }
                            VinFastCan.this.mCarAirState.m_byRighTemp = string2;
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getSecFromPosition(int position) {
        int i = position / 60;
        if ((i / 60) / 1000 > 0) {
            int i2 = (position / 1000) % 60;
            int i3 = (position / 60000) % 60;
            int i4 = (position / 3600000) % 24;
            return i2;
        }
        if (i / 1000 > 0) {
            int i5 = (position / 1000) % 60;
            int i6 = (position / 60000) % 60;
            return i5;
        }
        return (position / 1000) % 60;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getMinFromPosition(int position) {
        int i = position / 60;
        if ((i / 60) / 1000 > 0) {
            int i2 = (position / 1000) % 60;
            int i3 = (position / 60000) % 60;
            int i4 = (position / 3600000) % 24;
            return i3;
        }
        if (i / 1000 > 0) {
            int i5 = (position / 1000) % 60;
            return (position / 60000) % 60;
        }
        int i6 = (position / 1000) % 60;
        return 0;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getHourFromPosition(int position) {
        int i = position / 60;
        if ((i / 60) / 1000 > 0) {
            int i2 = (position / 1000) % 60;
            int i3 = (position / 60000) % 60;
            return (position / 3600000) % 24;
        }
        if (i / 1000 > 0) {
            int i4 = (position / 1000) % 60;
            int i5 = (position / 60000) % 60;
            return 0;
        }
        int i6 = (position / 1000) % 60;
        return 0;
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    private void setAirFanLevel(int level) {
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvFanLevel);
        int[] iArr = {53, 76, 97, 119, 141, EventUtils.CARTYPE_Yema_Mid, EventUtils.CARTYPE_OLD_TIANLAI, EventUtils.CARTYPE_DAOQI_GOMGYANG_LO, EventUtils.CARTYPE_DAOQI_GOMGYANG_LO, EventUtils.CARTYPE_CHRYSLER_300C};
        if (level < 0) {
            level = 0;
        }
        if (level > 8) {
            level = 8;
        }
        if (textView != null) {
            if (level >= 8 || this.mCarAirState.bSmallAutoOn || this.mCarAirState.bFanAuto) {
                textView.setText("A");
            } else if (level == 0) {
                textView.setText("");
            } else {
                textView.setText(Integer.toString(level));
            }
            if (level < 0 || level > 8 || !this.bMoveFanlevelPosition) {
                return;
            }
            textView.setTranslationX(iArr[level] - 53);
        }
    }

    public boolean tempEndWithF(String strTemp) {
        return !TextUtils.isEmpty(strTemp) && (strTemp.endsWith("F") || strTemp.endsWith("f") || strTemp.endsWith("Ｆ") || strTemp.endsWith("ｆ") || strTemp.endsWith("℉"));
    }

    public void OnRefreshCanAirInfo() {
        Log.i(TAG, "OnRefreshCanAirInfo" + this.mCarAirState.m_byLeftTemp);
    }

    public void sendTouchPosTDFord(int x, int y, int touchState) {
        SendCmdLstToCanbus(new byte[]{-52, 6, (byte) touchState, 1, (byte) ((x >> 8) & 255), (byte) (x & 255), (byte) ((y >> 8) & 255), (byte) (y & 255)});
    }

    void sendTDFordAirKey(int key, int key1) {
        Log.i(TAG, "sendTDFordAirKey key = " + key + ", key1 = " + key1);
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -58;
        bArr[2] = 2;
        bArr[3] = (byte) key;
        bArr[4] = (byte) key1;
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

    public void sendMuteTime(int time) {
        byte[] bArr = {76, (byte) (time & 255)};
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendSysRTCTimerToCan() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 6, 0, 0, 0, 0, 0, 0};
        bArr[2] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        bArr[5] = (byte) calendar.get(11);
        bArr[6] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void SendVolInfo() {
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().getMainVolval();
            mApp.getEvtService().IsMuteOn();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void getCurrTopPackageName() {
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) this.mContext.getSystemService("activity")).getRunningTasks(10);
        if (runningTasks == null || runningTasks.size() <= 0) {
            return;
        }
        ComponentName componentName = runningTasks.get(0).topActivity;
        this.mTopPackageName = componentName.getPackageName();
        this.mTopClassName = componentName.getClassName();
    }

    public void OnStartActivity(int iMode) {
        if (iMode == EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
            sendTDFordAirKey(EventUtils.CARTYPE_KOLEOS_HI, 1);
            return;
        }
        if (iMode == EventUtils.eSrcMode.SRC_BT.getIntValue()) {
            sendTDFordAirKey(EventUtils.CARTYPE_KOLEOS_HI, 2);
        } else if (iMode == EventUtils.eSrcMode.SRC_BTMUSIC.getIntValue()) {
            sendTDFordAirKey(EventUtils.CARTYPE_KOLEOS_HI, 2);
        } else {
            EventUtils.startActivityIfNotRuning(this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
        }
    }
}
