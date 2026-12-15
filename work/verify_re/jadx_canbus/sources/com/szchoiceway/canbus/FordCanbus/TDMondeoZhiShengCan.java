package com.szchoiceway.canbus.FordCanbus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.provider.Settings;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.DaZhong.Golf7CanService;
import com.szchoiceway.canbus.FengTian.CarAirStruct;
import com.szchoiceway.canbus.FengTian.stOutSideInfo;
import com.szchoiceway.canbus.FocusCanbus.stSyncInfo;
import com.szchoiceway.canbus.FocusCanbus.stSyncV3MediaPlayTimeInfo;
import com.szchoiceway.canbus.FocusCanbus.stSyncV3MenuInfo;
import com.szchoiceway.canbus.FocusCanbus.stSyncV3MenuItemInfo;
import com.szchoiceway.canbus.FocusCanbus.stSyncV3PhoneCallInfo;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class TDMondeoZhiShengCan extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_CAR_AMBIEN_LIGHT_INFO_CMD = 105;
    public static final byte CAN_CAR_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_MASSAGE_INFO_CMD = 108;
    public static final byte CAN_CAR_MODE_INFO_CMD = -128;
    public static final byte CAN_CAR_TURN_LIGHT_INFO_CMD = 103;
    public static final byte CAN_ENGINE_SPPEED_INFO_CMD = 104;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_LANGUAGE_INFO_CMD = 39;
    public static final byte CAN_ORIGINAL_CAR_VOL_INFO_CMD = 124;
    public static final byte CAN_RADAR_STATE_CMD = 37;
    public static final byte CAN_REAR_AIR_INFO_CMD = 107;
    public static final String CAN_SEAT_DATA = "CAN_SEAT_DATA";
    public static final String CAN_SEAT_DATA_EVT = "com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT";
    public static final byte CAN_SPPEED_INFO_CMD = 106;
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
    public static final byte CAN_SYNC_VEDIO_SWITCH_REQUEST_CMD = 123;
    public static final byte CAN_TIME_SET_STATE_CMD = 38;
    public static final byte CAN_VERSION_INFO_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 102;
    protected static final String TAG = "TDMondeoZhiShengCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REAR_AIR_DATA = 4105;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    int iOutsideTmpBK;
    public int[] iRadarArray3;
    private FordTaurusClickEvent mFordTaurusClickEvt;
    private Handler mHandler;
    private boolean mIsManualAir;
    protected SysInforModule mModel;
    private String mOldArt;
    private String mOldTitle;
    private int mRadioBndNum;
    private int mRadioMaxFreq;
    private int mRadioMinFreq;
    private int mRadioStepFreq;
    private int mRequestNum;
    private boolean mShowRearAir;
    private int miValidMode;
    RelativeLayout mlytHighLanderRearAir;
    public static stSyncInfo m_stSyncInfo = new stSyncInfo();
    public static stSyncV3MenuInfo m_stSyncV3MenuInfo = new stSyncV3MenuInfo();
    public static stSyncV3MenuItemInfo m_stSyncV3MenuItemInfo = new stSyncV3MenuItemInfo();
    public static stSyncV3MediaPlayTimeInfo m_stSyncV3MediaPlayTimeInfo = new stSyncV3MediaPlayTimeInfo();
    public static stSyncV3PhoneCallInfo m_stSyncV3PhoneCallInfo = new stSyncV3PhoneCallInfo();
    public static CarAirStruct mCarAirStruct = new CarAirStruct();
    public static stOutSideInfo m_stOutSideInfo = new stOutSideInfo();
    private static byte[] m_stBackRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stHeadRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stLeftRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stRightRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stBackRadarInfoOld = null;
    private static byte[] m_stHeadRadarInfoOld = null;
    private static byte[] mAirDataold = new byte[20];
    private static byte[] mAirDataoldRear = new byte[20];
    private static byte[] mSeatData = new byte[14];
    public static com.szchoiceway.canbus.FocusCanbus.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FocusCanbus.stBasicInfo();
    private static int mCurLamp = 0;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    static /* synthetic */ int access$3808(TDMondeoZhiShengCan tDMondeoZhiShengCan) {
        int i = tDMondeoZhiShengCan.mRequestNum;
        tDMondeoZhiShengCan.mRequestNum = i + 1;
        return i;
    }

    public TDMondeoZhiShengCan(Context context) {
        super(context);
        this.mFordTaurusClickEvt = new FordTaurusClickEvent();
        this.mModel = new SysInforModule();
        this.iOutsideTmpBK = 0;
        this.iRadarArray3 = new int[9];
        this.mlytHighLanderRearAir = null;
        this.mRequestNum = 0;
        this.miValidMode = 0;
        this.mShowRearAir = false;
        this.mIsManualAir = false;
        this.mRadioBndNum = 0;
        this.mRadioMaxFreq = 0;
        this.mRadioMinFreq = 0;
        this.mRadioStepFreq = 0;
        this.mOldTitle = "";
        this.mOldArt = "";
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.TDMondeoZhiShengCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    TDMondeoZhiShengCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4099) {
                    TDMondeoZhiShengCan.this.showCarAirWnd();
                    return;
                }
                int i2 = 3;
                if (i != 4101) {
                    if (i == 4146) {
                        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                        intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                        TDMondeoZhiShengCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        TDMondeoZhiShengCan.this.mHandler.removeMessages(4146);
                        return;
                    }
                    if (i != TDMondeoZhiShengCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                        return;
                    }
                    if (TDMondeoZhiShengCan.this.bFirstPowerOn) {
                        TDMondeoZhiShengCan.this.bFirstPowerOn = false;
                        TDMondeoZhiShengCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                        TDMondeoZhiShengCan.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                        TDMondeoZhiShengCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                    }
                    if (TDMondeoZhiShengCan.this.mRequestNum < 3) {
                        TDMondeoZhiShengCan.access$3808(TDMondeoZhiShengCan.this);
                        TDMondeoZhiShengCan.this.sendQToCan((byte) 48, (byte) 0);
                        TDMondeoZhiShengCan.this.sendQToCan((byte) 36, (byte) 0);
                    }
                    TDMondeoZhiShengCan.this.mHandler.removeMessages(TDMondeoZhiShengCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                    TDMondeoZhiShengCan.this.mHandler.sendEmptyMessageDelayed(TDMondeoZhiShengCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                    return;
                }
                Locale locale = Locale.getDefault();
                String language = locale.getLanguage();
                String lowerCase = locale.getCountry().toLowerCase();
                Log.i(TDMondeoZhiShengCan.TAG, "onReceive: ACTION_LOCALE_CHANGED == " + language + " | country ==  " + lowerCase);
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
                TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_LKSS, i2);
            }
        };
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2500L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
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
        Log.i(TAG, "***TDMondeoZhiShengCan****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.unregisterReceiver();
        }
        unregisterReceiver();
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void setAccSleepStatus(int iStatus) {
        Log.i(TAG, "setAccSleepStatus = " + iStatus);
        if (iStatus == 1) {
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            this.bFirstPowerOn = true;
        } else {
            mbyDoorData = (byte) 0;
            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
            intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onStartActivity(int iMode) {
        Log.i(TAG, "onStartActivity = " + iMode);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void processCmd(byte[] byData) {
        try {
            if (this.mProcessHandler != null) {
                this.mProcessHandler.sendMessage(this.mProcessHandler.obtainMessage(0, byData));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onConfigurationChanged(Configuration newConfig) {
        Log.d(TAG, "onConfigurationChanged" + newConfig);
        if (newConfig.screenHeightDp != this.mConfiguration.screenHeightDp || newConfig.screenWidthDp != this.mConfiguration.screenWidthDp) {
            Log.d(TAG, "onConfigurationChanged" + newConfig);
        }
        if (!this.mConfiguration.equals(newConfig)) {
            this.mConfiguration = new Configuration(newConfig);
        }
        Log.d(TAG, "onConfigurationChanged(). uiMode = " + newConfig.uiMode);
        boolean z = (newConfig.uiMode & 48) == 32;
        if (z != this.mNightMode) {
            this.mNightMode = z;
            this.bAccAnimStatus = true;
            hideCarAirWnd();
            initCarAirWnd();
            this.mHandler.sendEmptyMessage(4096);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (v.getId() == R.id.vwTouchHook) {
            this.mBaseHandler.removeMessages(4097);
            this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
            return false;
        }
        if (event.getAction() == 0) {
            if (this.mBtnDelLongClick != null) {
                this.mBtnDelLongClick.exitThread();
                this.mBtnDelLongClick = null;
            }
            this.mBtnDelLongClick = new EventUtils.LongClickThread();
            this.mBtnDelLongClick.setView(v, this, this);
            this.mBtnDelLongClick.start();
            this.mBtnDelLongClick.dispatchTouchEvent(event);
            return false;
        }
        if (this.mBtnDelLongClick != null) {
            return this.mBtnDelLongClick.dispatchTouchEvent(event);
        }
        return false;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
        v.getId();
    }

    private void initCarAirWnd() {
        if (this.mCarType == 69) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_mondeo_zhisheng);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_mondeo_zhisheng_lo);
        }
        initCamryView();
    }

    private void initCamryView() {
        Log.i(TAG, "initCamryView");
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnManIcon, R.id.btnRearAir, R.id.btnExitRearAir, R.id.btnAutoStartStop, R.id.btnWheelHot};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 20; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mFordTaurusClickEvt);
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mFordTaurusClickEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    class FordTaurusClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            return false;
        }

        FordTaurusClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (TDMondeoZhiShengCan.this.mBtnDelLongClick != null) {
                    TDMondeoZhiShengCan.this.mBtnDelLongClick.exitThread();
                    TDMondeoZhiShengCan.this.mBtnDelLongClick = null;
                }
                TDMondeoZhiShengCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                TDMondeoZhiShengCan.this.mBtnDelLongClick.setView(v, this, this);
                TDMondeoZhiShengCan.this.mBtnDelLongClick.start();
                TDMondeoZhiShengCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (TDMondeoZhiShengCan.this.mBtnDelLongClick != null) {
                return TDMondeoZhiShengCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(TDMondeoZhiShengCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 2);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 4);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 23);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 3);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 24);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (TDMondeoZhiShengCan.this.mlytHighLanderRearAir != null) {
                        if (TDMondeoZhiShengCan.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            TDMondeoZhiShengCan.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            TDMondeoZhiShengCan.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 55);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 62);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 53);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    TDMondeoZhiShengCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 57);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 56);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 54);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    TDMondeoZhiShengCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 49);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 50);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 60);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 58);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 7);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 1);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 6);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 22);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 21);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 20);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 19);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 17);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 18);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 51);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 52);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 61);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 59);
                    TDMondeoZhiShengCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
            }
        }
    }

    void sendVWAirKey(int key, int key1) {
        byte[] bArr = {-58, 2, 0, 0};
        bArr[2] = (byte) key;
        bArr[3] = (byte) key1;
        SendCmdLstToCanbus(bArr);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                TDMondeoZhiShengCan.this.mBaseHandler.removeMessages(4097);
                TDMondeoZhiShengCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(TDMondeoZhiShengCan.TAG, "onReceive WHAT_SHOW_WND");
                TDMondeoZhiShengCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                TDMondeoZhiShengCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                TDMondeoZhiShengCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                TDMondeoZhiShengCan.this.mHandler.sendEmptyMessage(4102);
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    TDMondeoZhiShengCan.this.miValidMode = BaseCan.mApp.getEvtService().getValidMode();
                    Log.i(TDMondeoZhiShengCan.TAG, "****iValidMode**** == " + TDMondeoZhiShengCan.this.miValidMode);
                    TDMondeoZhiShengCan tDMondeoZhiShengCan = TDMondeoZhiShengCan.this;
                    tDMondeoZhiShengCan.SendModeInfo(tDMondeoZhiShengCan.miValidMode);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                TDMondeoZhiShengCan.this.SendRadioInfo(1);
            } else if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                TDMondeoZhiShengCan.this.SendMediaInforToCan();
            } else if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                TDMondeoZhiShengCan.this.SendVolInfo();
            }
        }
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {-64, 8, 0, 0, 0, 0, 0, 0, 0, 0};
        if (iMode == 1) {
            bArr[2] = 1;
            return;
        }
        if (iMode == 40) {
            bArr[2] = 7;
            return;
        }
        if (iMode == 6) {
            bArr[2] = 5;
            return;
        }
        if (iMode == 7) {
            bArr[2] = 11;
            return;
        }
        if (iMode == 10) {
            bArr[2] = 8;
        } else if (iMode == 11) {
            bArr[2] = 8;
        } else {
            bArr[2] = 12;
            SendCmdLstToCanbus(bArr);
        }
    }

    public void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte[] bArr = {-64, 5, 1, 1, 0, 0, 0};
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            if (radioBand <= 2) {
                bArr[3] = radioBand;
                bArr[4] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[5] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[6] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            } else {
                bArr[3] = 16;
                bArr[4] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[5] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[6] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            }
            SendCmdLstToCanbus(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendMediaInforToCan() {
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
                int hourFromPosition = getHourFromPosition(mApp.getEvtService().getValidCurTime());
                byte[] bArr = {-64, 8, 8, 0, 0, 0, 0, 0, 0, 0};
                bArr[3] = (byte) (validCurTrack & 255);
                bArr[4] = (byte) ((validCurTrack >> 8) & 255);
                bArr[5] = (byte) (validTotTrack & 255);
                bArr[6] = (byte) ((validTotTrack >> 8) & 255);
                bArr[7] = (byte) (hourFromPosition & 255);
                bArr[8] = (byte) (minFromPosition & 255);
                bArr[9] = (byte) (secFromPosition & 255);
                SendCmdLstToCanbus(bArr);
                String validModeTitleAllInfor = mApp.getEvtService().getValidModeTitleAllInfor();
                int length = validModeTitleAllInfor.length();
                String str = EnvironmentCompat.MEDIA_UNKNOWN;
                if (length <= 0) {
                    validModeTitleAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                if (!validModeTitleAllInfor.equals(this.mOldTitle)) {
                    this.mOldTitle = validModeTitleAllInfor;
                    byte[] bArrStringToUnicode = stringToUnicode(validModeTitleAllInfor);
                    int length2 = bArrStringToUnicode.length + 7;
                    Log.i(TAG, "SendMediaInforToCan: " + validModeTitleAllInfor);
                    byte[] bArr2 = new byte[length2];
                    bArr2[0] = Golf7CanService.DT_GOLF7_UNIT_INFOR;
                    bArr2[1] = (byte) (length2 - 2);
                    bArr2[2] = 1;
                    bArr2[3] = 0;
                    bArr2[4] = 0;
                    bArr2[5] = 0;
                    bArr2[6] = 0;
                    ArrayCopyUtil.arraycopy(bArrStringToUnicode, 0, bArr2, 7, bArrStringToUnicode.length);
                    SendCmdLstToCanbus(bArr2);
                }
                String validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                if (validModeArtistAllInfor.length() > 0) {
                    str = validModeArtistAllInfor;
                }
                if (str.equals(this.mOldArt)) {
                    return;
                }
                this.mOldArt = str;
                byte[] bArrStringToUnicode2 = stringToUnicode(str);
                int length3 = bArrStringToUnicode2.length + 7;
                byte[] bArr3 = new byte[length3];
                bArr3[0] = Golf7CanService.DT_GOLF7_UNIT_INFOR;
                bArr3[1] = (byte) (length3 - 2);
                bArr3[2] = 2;
                bArr3[3] = 0;
                bArr3[4] = 0;
                bArr3[5] = 0;
                bArr3[6] = 0;
                ArrayCopyUtil.arraycopy(bArrStringToUnicode2, 0, bArr3, 7, bArrStringToUnicode2.length);
                SendCmdLstToCanbus(bArr3);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendVolInfo() {
        byte mainVolval = 0;
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                mainVolval = mApp.getEvtService().getMainVolval();
                mApp.getEvtService().IsMuteOn();
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        byte[] bArr = {Golf7CanService.CAN_GOLF7_TIMER_INFO, 1, 0};
        bArr[2] = mainVolval;
        SendCmdLstToCanbus(bArr);
    }

    public static byte[] stringToUnicode(String s) {
        byte[] bArr = new byte[s.length() * 2];
        for (int i = 0; i < s.length(); i++) {
            char cCharAt = s.charAt(i);
            int i2 = i * 2;
            bArr[i2] = (byte) ((cCharAt >> '\b') & 255);
            bArr[i2 + 1] = (byte) (cCharAt & 255);
        }
        return bArr;
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FordCanbus.TDMondeoZhiShengCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    TDMondeoZhiShengCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.TDMondeoZhiShengCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                TDMondeoZhiShengCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            TDMondeoZhiShengCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(TDMondeoZhiShengCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -128) {
                                OnHandleCanModeInfoCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 38) {
                                OnHandleCanTimeSetStateCmd(bydata);
                                return;
                            }
                            if (b != 39) {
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
                                            case 102:
                                                OnHandleCanWheelTrackCmd(bydata);
                                                break;
                                            case 103:
                                                OnHandleCanTurnLightCmd(bydata);
                                                break;
                                            case 104:
                                                OnHandleCanCarEngineSpeedCmd(bydata);
                                                break;
                                            case 105:
                                                OnHandleCanLampSeatInfoCmd(bydata);
                                                break;
                                            case 106:
                                                OnHandleCanCarSpeedInfoCmd(bydata);
                                                break;
                                            case 107:
                                                OnHandleCanRearAirInfoCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanSetLanguageCmd(bydata);
                        }

                        public void OnHandleCanModeInfoCmd(byte[] bydata) {
                            Log.i(TDMondeoZhiShengCan.TAG, "OnHandleCanModeInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[3] & 255;
                            if (i == 1) {
                                TDMondeoZhiShengCan.this.sendModeToEventcenter(EventUtils.eSrcMode.SRC_RADIO.getIntValue());
                                int i2 = bydata[4] & 255;
                                int i3 = bydata[5] & 255;
                                if (i2 < 3) {
                                    TDMondeoZhiShengCan.this.sendRadioCmd(100, (i2 * 6) + i3);
                                    return;
                                } else {
                                    if (i2 == 16) {
                                        TDMondeoZhiShengCan.this.sendRadioCmd(100, i3 + 18);
                                        return;
                                    }
                                    return;
                                }
                            }
                            if (i != 3) {
                                if (i != 7) {
                                    return;
                                }
                                TDMondeoZhiShengCan.this.sendModeToEventcenter(EventUtils.eSrcMode.SRC_AUX.getIntValue());
                            } else if ((bydata[4] & 255) == 0) {
                                if (BaseCan.mApp != null) {
                                    TDMondeoZhiShengCan.this.sendBroadcastCanKeyExtra(TDMondeoZhiShengCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 22);
                                }
                            } else if (BaseCan.mApp != null) {
                                TDMondeoZhiShengCan.this.sendBroadcastCanKeyExtra(TDMondeoZhiShengCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 23);
                            }
                        }

                        public void OnHandleCanMassageInfoCmd(byte[] bydata) {
                            Log.i(TDMondeoZhiShengCan.TAG, "OnHandleCanMassageInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 13) {
                                return;
                            }
                            TDMondeoZhiShengCan.mSeatData[0] = (byte) (bydata[3] & 15);
                            TDMondeoZhiShengCan.mSeatData[1] = (byte) (bydata[4] & 15);
                            TDMondeoZhiShengCan.mSeatData[2] = (byte) (bydata[5] & 15);
                            TDMondeoZhiShengCan.mSeatData[3] = (byte) (bydata[6] & 15);
                            TDMondeoZhiShengCan.mSeatData[4] = (byte) (bydata[7] & 15);
                            TDMondeoZhiShengCan.mSeatData[5] = (byte) (bydata[13] & 3);
                            TDMondeoZhiShengCan.mSeatData[6] = (byte) ((bydata[13] >> 2) & 3);
                            TDMondeoZhiShengCan.mSeatData[7] = (byte) (bydata[8] & 15);
                            TDMondeoZhiShengCan.mSeatData[8] = (byte) (bydata[9] & 15);
                            TDMondeoZhiShengCan.mSeatData[9] = (byte) (bydata[10] & 15);
                            TDMondeoZhiShengCan.mSeatData[10] = (byte) (bydata[11] & 15);
                            TDMondeoZhiShengCan.mSeatData[11] = (byte) (bydata[12] & 15);
                            TDMondeoZhiShengCan.mSeatData[12] = (byte) (bydata[14] & 3);
                            TDMondeoZhiShengCan.mSeatData[13] = (byte) ((bydata[14] >> 2) & 3);
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT");
                            intent.putExtra("CAN_SEAT_DATA", TDMondeoZhiShengCan.mSeatData);
                            TDMondeoZhiShengCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanLampSeatInfoCmd(byte[] bydata) {
                            Log.i(TDMondeoZhiShengCan.TAG, "OnHandleCanLampSeatInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 4) {
                                return;
                            }
                            TDMondeoZhiShengCan.m_stBasicInfo.iAMbientLight = bydata[3] & 255;
                            TDMondeoZhiShengCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            TDMondeoZhiShengCan.this.setmCurLamp(bydata[4] & 15);
                            bydata[3] = bydata[4];
                            Intent intent = new Intent(EventUtils.MCU_CAR_LAMP_INFO);
                            intent.putExtra(EventUtils.MCU_CAR_LAMP_DATA_INFO, bydata);
                            TDMondeoZhiShengCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            int i;
                            Log.i(TDMondeoZhiShengCan.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 3) == 2) {
                                i = 128;
                                Log.i(TDMondeoZhiShengCan.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(TDMondeoZhiShengCan.TAG, "TurnLight Right Off: ");
                                i = 0;
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                            TDMondeoZhiShengCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTimeSetStateCmd(byte[] bydata) {
                            if (bydata.length < 10) {
                                return;
                            }
                            if ((bydata[9] & 255) == 2) {
                                if (DateFormat.is24HourFormat(TDMondeoZhiShengCan.this.mContext)) {
                                    return;
                                }
                                Settings.System.putString(TDMondeoZhiShengCan.this.mContext.getContentResolver(), "time_12_24", "24");
                                TDMondeoZhiShengCan.this.mContext.sendBroadcastAsUser(new Intent("android.intent.action.TIME_TICK"), UserHandle.ALL);
                                return;
                            }
                            if (DateFormat.is24HourFormat(TDMondeoZhiShengCan.this.mContext)) {
                                Settings.System.putString(TDMondeoZhiShengCan.this.mContext.getContentResolver(), "time_12_24", "12");
                                TDMondeoZhiShengCan.this.mContext.sendBroadcastAsUser(new Intent("android.intent.action.TIME_TICK"), UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanSetLanguageCmd(byte[] bydata) {
                            Log.i(TDMondeoZhiShengCan.TAG, "OnHandleCanSetLanguageCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                        }

                        public void OnHandleCanRearAirInfoCmd(byte[] bydata) {
                            Log.i(TDMondeoZhiShengCan.TAG, "OnHandleCanRearAirInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 7) {
                                return;
                            }
                            TDMondeoZhiShengCan.this.mCarAirState.bLeftSeatHotLevel = bydata[3] & 3;
                            TDMondeoZhiShengCan.this.mCarAirState.bRightSeatHotLevel = (bydata[3] >> 2) & 3;
                            TDMondeoZhiShengCan.this.mCarAirState.byLeftColdLevel = (bydata[3] >> 4) & 3;
                            TDMondeoZhiShengCan.this.mCarAirState.byRightColdLevel = (bydata[3] >> 6) & 3;
                            TDMondeoZhiShengCan.this.mCarAirState.bFrontHotOn = (bydata[4] & 1) > 0;
                            TDMondeoZhiShengCan.this.mCarAirState.bRearRearLock = (bydata[5] & 128) > 0;
                            TDMondeoZhiShengCan.this.mCarAirState.bRearAirOn = (bydata[5] & 64) > 0;
                            TDMondeoZhiShengCan.this.mCarAirState.byRearFunStrength = bydata[5] & 15;
                            TDMondeoZhiShengCan.this.mCarAirState.bRearTempState = 3 & (bydata[6] >> 6);
                            TDMondeoZhiShengCan.this.mCarAirState.bRearTempLevel = bydata[6] & 63;
                            boolean z = false;
                            for (int i = 0; i < 7; i++) {
                                if (bydata[i] != TDMondeoZhiShengCan.mAirDataoldRear[i]) {
                                    z = true;
                                }
                                TDMondeoZhiShengCan.mAirDataoldRear[i] = bydata[i];
                            }
                            if (z) {
                                TDMondeoZhiShengCan.this.mHandler.sendEmptyMessage(TDMondeoZhiShengCan.WHAT_REAR_AIR_DATA);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TDMondeoZhiShengCan.this.mCarAirState);
                                TDMondeoZhiShengCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            Log.i(TDMondeoZhiShengCan.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            TDMondeoZhiShengCan.this.iCarSpeed = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                            byte[] bArr = {(byte) TDMondeoZhiShengCan.this.iCarSpeed, TDMondeoZhiShengCan.this.byEngineSpeedH, TDMondeoZhiShengCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TDMondeoZhiShengCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            Log.i(TDMondeoZhiShengCan.TAG, "OnHandleCanCarEngineSpeedCmd: " + EventUtils.bytesToHexString(bydata));
                            TDMondeoZhiShengCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            TDMondeoZhiShengCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) TDMondeoZhiShengCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TDMondeoZhiShengCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(TDMondeoZhiShengCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCan.receive_can_key_time = 0;
                                if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCan.iCanCar_button <= 255) {
                                        if (BaseCan.iCanCar_button == 1) {
                                            BaseCan.g_byKeyVal = 18;
                                        } else if (BaseCan.iCanCar_button == 2) {
                                            BaseCan.g_byKeyVal = 19;
                                        } else if (BaseCan.iCanCar_button == 3) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 4 || BaseCan.iCanCar_button == 14) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 15) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 16) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 17) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 18) {
                                            BaseCan.g_byKeyVal = 6;
                                        } else if (BaseCan.iCanCar_button == 24) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 90) {
                                            BaseCan.g_byKeyVal = 17;
                                        }
                                        BaseCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCan.receive_can_key_time++;
                                if (BaseCan.iCanCar_button == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 18;
                                } else if (BaseCan.iCanCar_button == 2) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 19;
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(TDMondeoZhiShengCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                TDMondeoZhiShengCan.this.sendBroadcastCanKeyExtra(TDMondeoZhiShengCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(TDMondeoZhiShengCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                TDMondeoZhiShengCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                TDMondeoZhiShengCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TDMondeoZhiShengCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                TDMondeoZhiShengCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TDMondeoZhiShengCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                TDMondeoZhiShengCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                TDMondeoZhiShengCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                TDMondeoZhiShengCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TDMondeoZhiShengCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                TDMondeoZhiShengCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (TDMondeoZhiShengCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (TDMondeoZhiShengCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (TDMondeoZhiShengCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (TDMondeoZhiShengCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (TDMondeoZhiShengCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            Log.i(TDMondeoZhiShengCan.TAG, "mbyDoorData: " + ((int) BaseCan.mbyDoorData));
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                TDMondeoZhiShengCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if ((bydata[4] & 2) == 0) {
                                TDMondeoZhiShengCan.this.mProvider.updateRecord(SysProviderOpt.MONDEO_CAR_PHONE_CALL_STATE, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(TDMondeoZhiShengCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 32767;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = (SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / 125;
                            } else {
                                iBIT_ON = BaseCan.BIT_ON(i / 125, 7);
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(TDMondeoZhiShengCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(TDMondeoZhiShengCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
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
                                TDMondeoZhiShengCan.m_stBackRadarInfo[i - 3] = (byte) TDMondeoZhiShengCan.this.iRadarArray3[c];
                                i++;
                            }
                            byte[] bArr = {1, TDMondeoZhiShengCan.m_stHeadRadarInfo[0], TDMondeoZhiShengCan.m_stHeadRadarInfo[1], TDMondeoZhiShengCan.m_stHeadRadarInfo[2], TDMondeoZhiShengCan.m_stHeadRadarInfo[3], TDMondeoZhiShengCan.m_stBackRadarInfo[0], TDMondeoZhiShengCan.m_stBackRadarInfo[1], TDMondeoZhiShengCan.m_stBackRadarInfo[2], TDMondeoZhiShengCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(TDMondeoZhiShengCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(TDMondeoZhiShengCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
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
                                TDMondeoZhiShengCan.m_stHeadRadarInfo[i - 3] = (byte) TDMondeoZhiShengCan.this.iRadarArray3[c];
                                i++;
                            }
                            byte[] bArr = {1, TDMondeoZhiShengCan.m_stHeadRadarInfo[0], TDMondeoZhiShengCan.m_stHeadRadarInfo[1], TDMondeoZhiShengCan.m_stHeadRadarInfo[2], TDMondeoZhiShengCan.m_stHeadRadarInfo[3], TDMondeoZhiShengCan.m_stBackRadarInfo[0], TDMondeoZhiShengCan.m_stBackRadarInfo[1], TDMondeoZhiShengCan.m_stBackRadarInfo[2], TDMondeoZhiShengCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(TDMondeoZhiShengCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String str;
                            String strLoadTempText;
                            Log.i(TDMondeoZhiShengCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                TDMondeoZhiShengCan.this.mCarAirState.bAirOn = true;
                            } else {
                                TDMondeoZhiShengCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TDMondeoZhiShengCan.this.mCarAirState.bAcOn = true;
                            } else {
                                TDMondeoZhiShengCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TDMondeoZhiShengCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                TDMondeoZhiShengCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                TDMondeoZhiShengCan.this.mCarAirState.bRearOn = true;
                            } else {
                                TDMondeoZhiShengCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TDMondeoZhiShengCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                TDMondeoZhiShengCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                TDMondeoZhiShengCan.this.mCarAirState.bDualOn = true;
                            } else {
                                TDMondeoZhiShengCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                TDMondeoZhiShengCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                TDMondeoZhiShengCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                TDMondeoZhiShengCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                TDMondeoZhiShengCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                TDMondeoZhiShengCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                TDMondeoZhiShengCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                TDMondeoZhiShengCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                TDMondeoZhiShengCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            TDMondeoZhiShengCan.this.mCarAirState.byFunStrength = bydata[4] & 7;
                            switchAirTemp(bydata[5] & 255, bydata[6] & 255, 0, 0);
                            if ((bydata[7] & 16) > 0) {
                                TDMondeoZhiShengCan.this.mCarAirState.bFanAuto = true;
                            } else {
                                TDMondeoZhiShengCan.this.mCarAirState.bFanAuto = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                TDMondeoZhiShengCan.this.mCarAirState.bFanDirection = true;
                            } else {
                                TDMondeoZhiShengCan.this.mCarAirState.bFanDirection = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                TDMondeoZhiShengCan.this.mCarAirState.bAcMax = true;
                            } else {
                                TDMondeoZhiShengCan.this.mCarAirState.bAcMax = false;
                            }
                            TDMondeoZhiShengCan.this.mCarAirState.m_byTempUnit = (bydata[7] >> 6) & 1;
                            int i = bydata[8] & 255;
                            if (TDMondeoZhiShengCan.this.iOutsideTmpBK != i) {
                                TDMondeoZhiShengCan.this.iOutsideTmpBK = i;
                                if ((bydata[8] & 128) > 0) {
                                    str = (i + InputDeviceCompat.SOURCE_ANY) + "℃";
                                } else {
                                    str = i + "℃";
                                }
                                if (TDMondeoZhiShengCan.this.mCarAirState.m_byTempUnit == 1) {
                                    strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp, str, false);
                                } else {
                                    strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp, str, TDMondeoZhiShengCan.this.mbTmpUnitC);
                                }
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                TDMondeoZhiShengCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            boolean z = false;
                            for (int i2 = 0; i2 < 9; i2++) {
                                if (bydata[i2] != TDMondeoZhiShengCan.mAirDataold[i2]) {
                                    z = true;
                                }
                                TDMondeoZhiShengCan.mAirDataold[i2] = bydata[i2];
                            }
                            if (z) {
                                TDMondeoZhiShengCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TDMondeoZhiShengCan.this.mCarAirState);
                                TDMondeoZhiShengCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:16:0x00aa  */
                        /* JADX WARN: Code duplicated, block: B:38:0x016c  */
                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String string;
                            String string2;
                            Log.i(TDMondeoZhiShengCan.TAG, "switchAirTemp:leftTemp " + leftTemp + " rightTemp  " + rightTemp + " rearLeftTemp  " + rearLeftTemp);
                            if (TDMondeoZhiShengCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (leftTemp == 0) {
                                    string = TDMondeoZhiShengCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (leftTemp == 127) {
                                    string = TDMondeoZhiShengCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (leftTemp <= 30 || leftTemp >= 60) {
                                    string = "";
                                } else {
                                    string = (((double) leftTemp) * 0.5d) + "°C";
                                }
                            } else if (leftTemp == 119) {
                                string = TDMondeoZhiShengCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 171) {
                                string = TDMondeoZhiShengCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (leftTemp <= 119 || leftTemp >= 171) {
                                string = "";
                            } else {
                                string = (((double) (leftTemp & 255)) * 0.5d) + "℉";
                            }
                            if (!TDMondeoZhiShengCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            TDMondeoZhiShengCan.this.mCarAirState.m_byLeftTemp = string;
                            Log.i(TDMondeoZhiShengCan.TAG, "switchAirTemp: " + TDMondeoZhiShengCan.this.mCarAirState.m_byLeftTemp + "mCarAirState.bAirOn  " + TDMondeoZhiShengCan.this.mCarAirState.bAirOn);
                            if (TDMondeoZhiShengCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (rightTemp == 0) {
                                    string2 = TDMondeoZhiShengCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (rightTemp == 127) {
                                    string2 = TDMondeoZhiShengCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (rightTemp <= 30 || rightTemp >= 60) {
                                    string2 = "";
                                } else {
                                    string2 = (((double) rightTemp) * 0.5d) + "°C";
                                }
                            } else if (rightTemp == 119) {
                                string2 = TDMondeoZhiShengCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 171) {
                                string2 = TDMondeoZhiShengCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (rightTemp <= 119 || rightTemp >= 171) {
                                string2 = "";
                            } else {
                                string2 = (((double) (rightTemp & 255)) * 0.5d) + "℉";
                            }
                            if (!TDMondeoZhiShengCan.this.mCarAirState.bAirOn) {
                                string2 = "";
                            }
                            TDMondeoZhiShengCan.this.mCarAirState.m_byRighTemp = string2;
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

    @Override // com.szchoiceway.canbus.Base.BaseCan
    public void SendAck() {
        byte[] bArr = {-1};
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = {13, 8, 0};
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 1);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public boolean tempEndWithF(String strTemp) {
        return !TextUtils.isEmpty(strTemp) && (strTemp.endsWith("F") || strTemp.endsWith("f") || strTemp.endsWith("Ｆ") || strTemp.endsWith("ｆ") || strTemp.endsWith("℉"));
    }

    public void OnRefreshCanAirInfo() {
        boolean z;
        Log.i(TAG, "OnRefreshCanAirInfo");
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnFanMid, this.mCarAirState.bFunDirectLevel);
        setAirBtnColor(R.id.btnFanDown, this.mCarAirState.bFunDirectFoot);
        setAirBtnColor(R.id.btnFWndDefrost, this.mCarAirState.bFunDirectHead);
        if (this.bFunHeadOld != this.mCarAirState.bFunDirectHead) {
            this.bFunHeadOld = this.mCarAirState.bFunDirectHead;
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        if (this.bFunLevelOld != this.mCarAirState.bFunDirectLevel) {
            this.bFunLevelOld = this.mCarAirState.bFunDirectLevel;
            z2 = true;
        }
        boolean z3 = z2;
        if (this.bFunFootOld != this.mCarAirState.bFunDirectFoot) {
            this.bFunFootOld = this.mCarAirState.bFunDirectFoot;
            z3 = true;
        }
        if (z3) {
            setAirWindModeAnimStart(0);
        }
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnWheelHot, this.mCarAirState.bWheelHeat);
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        String strLoadTempText = this.mCarAirState.m_byLeftTemp;
        if (!tempEndWithF(this.mCarAirState.m_byLeftTemp)) {
            strLoadTempText = EventUtils.LoadTempText(this.mContext, this.mCarAirState.m_byLeftTemp, this.mbTmpUnitC);
        }
        if (tempView != null) {
            tempView.setText(strLoadTempText);
        }
        String strLoadTempText2 = this.mCarAirState.m_byRighTemp;
        if (!tempEndWithF(this.mCarAirState.m_byRighTemp)) {
            strLoadTempText2 = EventUtils.LoadTempText(this.mContext, this.mCarAirState.m_byRighTemp, this.mbTmpUnitC);
        }
        if (tempView2 != null) {
            tempView2.setText(strLoadTempText2);
        }
        setAirFanLevel(this.mCarAirState.byFunStrength);
        int i = this.mCarAirState.bLeftSeatHotLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.bLeftSeatHotLevel > 0);
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i != 0) {
            if ((i == 1 || i == 2 || i == 3 || i == 4) && textView != null) {
                textView.setText("" + i);
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 != 0) {
            if ((i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) && textView2 != null) {
                textView2.setText("" + i2);
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        int i3 = this.mCarAirState.byLeftColdLevel;
        setAirBtnColor(R.id.btnLeftSeatCold, this.mCarAirState.byLeftColdLevel > 0);
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i3 != 0) {
            if ((i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) && textView3 != null) {
                textView3.setText("" + i3);
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        int i4 = this.mCarAirState.byRightColdLevel;
        setAirBtnColor(R.id.btnRightSeatCold, this.mCarAirState.byRightColdLevel > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i4 == 0) {
            if (textView4 != null) {
                textView4.setText("");
            }
        } else if ((i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4) && textView4 != null) {
            textView4.setText("" + i4);
        }
    }

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        Log.i(TAG, "setAirFanLevel: ");
        if (horizonSeekBar == null) {
            return;
        }
        if (level < 0) {
            level = 0;
        }
        if (level > 8) {
            level = 8;
        }
        if (level >= 8 || this.mCarAirState.bSmallAutoOn || this.mCarAirState.bFanAuto) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    public static int getmCurLamp() {
        return mCurLamp;
    }

    public void setmCurLamp(int mCurLamp2) {
        mCurLamp = mCurLamp2;
    }

    public static com.szchoiceway.canbus.FocusCanbus.stBasicInfo GetstBasicInfoInfo() {
        return m_stBasicInfo;
    }

    public static byte[] getmSeatData() {
        return mSeatData;
    }

    public void sendModeToEventcenter(int mode) {
        Intent intent = new Intent(EventUtils.ACTION_CHANGE_MODE_EVENT);
        intent.putExtra(EventUtils.ACTION_MODE_DATA, mode);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendRadioCmd(int radioKeyCmd, int tuneNum) {
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, new byte[]{2, (byte) radioKeyCmd, (byte) (tuneNum & 255)});
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        Log.i(TAG, "sendRadioCmd(" + radioKeyCmd + ", " + tuneNum + ")");
    }
}
