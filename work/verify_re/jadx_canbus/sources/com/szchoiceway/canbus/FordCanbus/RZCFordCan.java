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
import android.os.SystemClock;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.DaZhong.Golf7CanService;
import com.szchoiceway.canbus.FocusCanbus.stSyncInfo;
import com.szchoiceway.canbus.FocusCanbus.stSyncV3MediaPlayTimeInfo;
import com.szchoiceway.canbus.FocusCanbus.stSyncV3MenuInfo;
import com.szchoiceway.canbus.FocusCanbus.stSyncV3MenuItemInfo;
import com.szchoiceway.canbus.FocusCanbus.stSyncV3PhoneCallInfo;
import com.szchoiceway.canbus.Jeep.stJeepCDInfo;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.IEventService;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class RZCFordCan extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_CAR_AMP_INFO_CMD = 98;
    public static final byte CAN_CAR_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_CD_PLAY_TIME_INFO_CMD = 102;
    public static final byte CAN_CAR_CD_SOURCE_INFO_CMD = 101;
    public static final byte CAN_CAR_CD_STATUS_INFO_CMD = 103;
    public static final byte CAN_CAR_LAMP_INFO_CMD = 97;
    public static final byte CAN_CAR_SEAT_INFO_CMD = 100;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_METER_CONTROL_SOURCE_INFO_CMD = -128;
    public static final byte CAN_RADAR_STATE_CMD = 37;
    public static final byte CAN_SPPEED_INFO_CMD = 65;
    public static final byte CAN_SYNCV3_MEDIA_PLAYTIME_INFO_CMD = 82;
    public static final byte CAN_SYNCV3_MENU_INFO_CMD = 80;
    public static final byte CAN_SYNCV3_MENU_ITEM_INFO_CMD = 81;
    public static final byte CAN_SYNCV3_PHONE_CALLTIME_INFO_CMD = 83;
    public static final byte CAN_SYNC_AUDIO_SWITCH_REQUEST_CMD = 121;
    public static final byte CAN_SYNC_CONTROL_RADIO_INFO_CMD = 86;
    public static final byte CAN_SYNC_SOURCE_INFO_CMD = 85;
    public static final byte CAN_SYNC_SRT_DOWN_CMD = 113;
    public static final byte CAN_SYNC_SRT_UP_CMD = 112;
    public static final byte CAN_SYNC_STATUS_CMD = 120;
    public static final byte CAN_SYNC_STR_SOFT_CMD = 114;
    public static final byte CAN_TIME_SET_STATE_CMD = -48;
    public static final byte CAN_VERSION_INFO_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 41;
    protected static final String TAG = "RZCFordCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTOMATIC_PARKING = 4104;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_CHECK_CALL_PLAY_EVT = 4149;
    private static final int WHAT_CONNECT_SRV = 4103;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private int iFanMode;
    private int iOusideTempOld;
    public int[] iRadarArray3;
    private int iTotalTrackBk;
    private byte[] mAutoMatpicParkingByte;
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
    private boolean mShowRearAir;
    private int miValidMode;
    public View mlytHighLanderRearAir;
    public static stSyncInfo m_stSyncInfo = new stSyncInfo();
    public static stSyncV3MenuInfo m_stSyncV3MenuInfo = new stSyncV3MenuInfo();
    public static stSyncV3MenuItemInfo m_stSyncV3MenuItemInfo = new stSyncV3MenuItemInfo();
    public static stSyncV3MediaPlayTimeInfo m_stSyncV3MediaPlayTimeInfo = new stSyncV3MediaPlayTimeInfo();
    public static stSyncV3PhoneCallInfo m_stSyncV3PhoneCallInfo = new stSyncV3PhoneCallInfo();
    public static com.szchoiceway.canbus.FocusCanbus.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FocusCanbus.stBasicInfo();
    private static byte[] m_stLeftRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stRightRadarInfo = {-96, -96, -96, -96};
    private static byte[] mAirDataold = new byte[13];
    private static byte[] mSeatData = new byte[14];

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public RZCFordCan(Context context) {
        super(context);
        this.mFordTaurusClickEvt = new FordTaurusClickEvent();
        this.mModel = new SysInforModule();
        this.iOusideTempOld = -1;
        this.iRadarArray3 = new int[9];
        this.mlytHighLanderRearAir = null;
        this.mAutoMatpicParkingByte = null;
        this.miValidMode = 0;
        this.mShowRearAir = false;
        this.mIsManualAir = false;
        this.iTotalTrackBk = 0;
        this.mRadioBndNum = 0;
        this.mRadioMaxFreq = 0;
        this.mRadioMinFreq = 0;
        this.mRadioStepFreq = 0;
        this.iFanMode = 0;
        this.mOldTitle = "";
        this.mOldArt = "";
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.RZCFordCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    RZCFordCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4099) {
                    RZCFordCan.this.showCarAirWnd();
                    return;
                }
                int i2 = 2;
                if (i == 4101) {
                    Locale locale = Locale.getDefault();
                    String language = locale.getLanguage();
                    String lowerCase = locale.getCountry().toLowerCase();
                    Log.i(RZCFordCan.TAG, "onReceive: ACTION_LOCALE_CHANGED == " + language + " | country ==  " + lowerCase);
                    if ("zh".equals(language)) {
                        i2 = 27;
                    } else if ("us".equals(lowerCase)) {
                        i2 = 3;
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_LKSS, i2);
                    return;
                }
                if (i == RZCFordCan.WHAT_AUTOMATIC_PARKING) {
                    if (RZCFordCan.this.mAutoMatpicParkingByte != null) {
                        Intent intent = new Intent(EventUtils.CAR_AUTOMATIC_PARKING);
                        intent.putExtra(EventUtils.CAR_AUTOMATIC_PARKING_INFO, RZCFordCan.this.mAutoMatpicParkingByte);
                        RZCFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        RZCFordCan.this.mHandler.removeMessages(RZCFordCan.WHAT_AUTOMATIC_PARKING);
                        if (RZCFordCan.this.mAutoMatpicParkingByte[4] < 2 || (RZCFordCan.this.mAutoMatpicParkingByte[3] & 1) == 0) {
                            return;
                        }
                        RZCFordCan.this.mHandler.sendEmptyMessageDelayed(RZCFordCan.WHAT_AUTOMATIC_PARKING, 1000L);
                        return;
                    }
                    return;
                }
                if (i != RZCFordCan.WHAT_CAN_CAR_CONSOLE_EVT) {
                    switch (i) {
                        case 4146:
                            Intent intent2 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent2.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                            RZCFordCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            RZCFordCan.this.mHandler.removeMessages(4146);
                            break;
                        case RZCFordCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            if (RZCFordCan.this.bFirstPowerOn) {
                                RZCFordCan.this.bFirstPowerOn = false;
                                RZCFordCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                RZCFordCan.this.sendQToCan((byte) 33, (byte) 0);
                                RZCFordCan.this.sendQToCan((byte) 36, (byte) 0);
                                RZCFordCan.this.sendQToCan((byte) 100, (byte) 0);
                            }
                            RZCFordCan.this.mHandler.removeMessages(RZCFordCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                            RZCFordCan.this.mHandler.sendEmptyMessageDelayed(RZCFordCan.WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
                            break;
                        case RZCFordCan.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                            RZCFordCan.this.sendSysRTCTimerToCan();
                            if (RZCFordCan.this.mCarType == 45) {
                                RZCFordCan.this.SendCmdLstToCanbus(new byte[]{-111, 2, 13, 0});
                            } else if (RZCFordCan.this.mCarType == 46) {
                                RZCFordCan.this.SendCmdLstToCanbus(new byte[]{-111, 2, 13, 2});
                            }
                            RZCFordCan.this.mHandler.removeMessages(RZCFordCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                            RZCFordCan.this.mHandler.sendEmptyMessageDelayed(RZCFordCan.WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
                            break;
                        case RZCFordCan.WHAT_CHECK_CALL_PLAY_EVT /* 4149 */:
                            RZCFordCan.m_stSyncInfo.bDeviceInPlaying = false;
                            RZCFordCan.this.mHandler.removeMessages(RZCFordCan.WHAT_CHECK_CALL_PLAY_EVT);
                            RZCFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            break;
                    }
                    return;
                }
                RZCFordCan.this.OnStartActivity();
            }
        };
        this.mShowRearAir = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_REAR_AIR, this.mShowRearAir);
        int[] iArr = this.iRadarArray3;
        iArr[0] = 160;
        iArr[1] = 1;
        iArr[2] = 30;
        iArr[3] = 40;
        iArr[4] = 50;
        iArr[5] = 60;
        iArr[6] = 80;
        iArr[7] = 110;
        iArr[8] = 160;
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2500L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 2000L);
        Log.i(TAG, "***RZCFordCan****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.unregisterReceiver();
        }
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void setAccSleepStatus(int iStatus) {
        Log.i(TAG, "setAccSleepStatus = " + iStatus);
        if (iStatus == 1) {
            this.bFirstPowerOn = true;
            bFirstRecAir = true;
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

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void processCmd(byte[] byData) {
        Log.i(TAG, "***processCmd***: " + EventUtils.bytesToHexString(byData));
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
        Log.i(TAG, "vwTouchHook onTouch");
        if (v.getId() == R.id.vwTouchHook) {
            this.mBaseHandler.removeMessages(4097);
            this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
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

    private void initCarAirWnd() {
        if (this.mCarType == 69) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_mondeo_zhisheng);
        } else if (this.mCarType == 161 || this.mCarType == 45 || this.mCarType == 184) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_lo);
        } else if (this.mCarType == 162 || this.mCarType == 46 || this.mCarType == 185) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_main_hi_mkc);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_mondeo_zhisheng_lo);
        }
        initView();
    }

    public void initView() {
        View viewFindViewById;
        if (this.mCarAirView == null) {
            return;
        }
        this.mlytHighLanderRearAir = this.mCarAirView.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnManIcon, R.id.btnExitRearAir, R.id.btnRearAir, R.id.btnAQS, R.id.btnRearRearLock, R.id.btnRearLock, R.id.btnWheelHot, R.id.btnRearPower, R.id.btnRearAuto, R.id.btnRearFanMid, R.id.btnRearFanDown, R.id.imgLeftSeatHot, R.id.imgRightSeatHot};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 28; i++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mFordTaurusClickEvt);
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById3 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setOnClickListener(this.mFordTaurusClickEvt);
            }
        }
        View viewFindViewById4 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(0);
            viewFindViewById4.setOnTouchListener(this);
        }
        View viewFindViewById5 = this.mCarAirView.findViewById(R.id.btnRearAir);
        if (this.mShowRearAir) {
            if (viewFindViewById5 != null) {
                viewFindViewById5.setVisibility(0);
            }
            WgtSetShowHide(R.id.btnRearAir, true);
            WgtSetShowHide(R.id.tvFrontSeatControl, true);
        }
        if ((this.mCarType == 161 || this.mCarType == 208 || this.mCarType == 45) && (viewFindViewById = this.mCarAirView.findViewById(R.id.btnRearAuto)) != null) {
            viewFindViewById.setVisibility(4);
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
                if (RZCFordCan.this.mBtnDelLongClick != null) {
                    RZCFordCan.this.mBtnDelLongClick.exitThread();
                    RZCFordCan.this.mBtnDelLongClick = null;
                }
                RZCFordCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                RZCFordCan.this.mBtnDelLongClick.setView(v, this, this);
                RZCFordCan.this.mBtnDelLongClick.start();
                RZCFordCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (RZCFordCan.this.mBtnDelLongClick != null) {
                return RZCFordCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(RZCFordCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 2);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 4);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 23);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e3) {
                        e3.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 3);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e4) {
                        e4.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 24);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e5) {
                        e5.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (RZCFordCan.this.mlytHighLanderRearAir != null) {
                        if (RZCFordCan.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            RZCFordCan.this.WgtSetShowHide(R.id.btnRearAir, false);
                            RZCFordCan.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                            RZCFordCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            RZCFordCan.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            RZCFordCan.this.WgtSetShowHide(R.id.btnRearAir, true);
                            RZCFordCan.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                            RZCFordCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            RZCFordCan.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    if (RZCFordCan.this.mCarType == 45 || RZCFordCan.this.mCarType == 46) {
                        RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 35);
                    } else {
                        RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 32);
                    }
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e6) {
                        e6.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 5);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e7) {
                        e7.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 30);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e8) {
                        e8.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    RZCFordCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    if (RZCFordCan.this.mCarType == 45 || RZCFordCan.this.mCarType == 46) {
                        RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 36);
                    } else {
                        RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 34);
                    }
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e9) {
                        e9.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    if (RZCFordCan.this.mCarType == 45 || RZCFordCan.this.mCarType == 46) {
                        RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 38);
                    } else {
                        RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 33);
                    }
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e10) {
                        e10.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 31);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    RZCFordCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 26);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e12) {
                        e12.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 27);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e13) {
                        e13.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 8);
                    SystemClock.sleep(100L);
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 7);
                    SystemClock.sleep(100L);
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (RZCFordCan.this.mCarType != 45 && RZCFordCan.this.mCarType != 46) {
                        if (RZCFordCan.this.iFanMode == 1) {
                            RZCFordCan.this.iFanMode = 2;
                            RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 32);
                        } else if (RZCFordCan.this.iFanMode == 2) {
                            RZCFordCan.this.iFanMode = 0;
                            RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 33);
                        } else {
                            RZCFordCan.this.iFanMode = 1;
                            RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 34);
                        }
                    } else {
                        RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 48);
                    }
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e14) {
                        e14.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e15) {
                        e15.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 6);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e16) {
                        e16.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 22);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e17) {
                        e17.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    RZCFordCan.this.setRotateAnimStart(R.id.btnRearFanAdd);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 21);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e18) {
                        e18.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    RZCFordCan.this.setRotateAnimStart(R.id.btnRearFanSub);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 20);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e19) {
                        e19.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 19);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e20) {
                        e20.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 17);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e21) {
                        e21.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 18);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e22) {
                        e22.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 28);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e23) {
                        e23.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 29);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e24) {
                        e24.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 10);
                    SystemClock.sleep(100L);
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 9);
                    SystemClock.sleep(100L);
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 11);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e25) {
                        e25.printStackTrace();
                    }
                    RZCFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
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
                byte[] bArr = {-64, 8, 2, 0, 0, 0, 0, 0, 0, 0};
                bArr[3] = (byte) (validCurTrack & 255);
                bArr[4] = (byte) ((validCurTrack >> 8) & 255);
                bArr[5] = (byte) (validTotTrack & 255);
                bArr[6] = (byte) ((validTotTrack >> 8) & 255);
                bArr[7] = (byte) (hourFromPosition & 255);
                bArr[8] = (byte) (minFromPosition & 255);
                bArr[9] = (byte) (secFromPosition & 255);
                SendCmdLstToCanbus(bArr);
                String validModeTitleAllInfor = mApp.getEvtService().getValidModeTitleAllInfor();
                String str = EnvironmentCompat.MEDIA_UNKNOWN;
                if (validModeTitleAllInfor == null) {
                    validModeTitleAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                if (validModeTitleAllInfor.length() <= 0) {
                    validModeTitleAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                if (!validModeTitleAllInfor.equals(this.mOldTitle)) {
                    this.mOldTitle = validModeTitleAllInfor;
                    byte[] bArrStringToUnicode = stringToUnicode(validModeTitleAllInfor);
                    int length = bArrStringToUnicode.length + 7;
                    Log.i(TAG, "SendMediaInforToCan: " + validModeTitleAllInfor);
                    byte[] bArr2 = new byte[length];
                    bArr2[0] = Golf7CanService.DT_GOLF7_UNIT_INFOR;
                    bArr2[1] = (byte) (length - 2);
                    bArr2[2] = 1;
                    bArr2[3] = 0;
                    bArr2[4] = 0;
                    bArr2[5] = 0;
                    bArr2[6] = 0;
                    ArrayCopyUtil.arraycopy(bArrStringToUnicode, 0, bArr2, 7, bArrStringToUnicode.length);
                    SendCmdLstToCanbus(bArr2);
                }
                String validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                if (validModeArtistAllInfor == null) {
                    validModeArtistAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                if (validModeArtistAllInfor.length() > 0) {
                    str = validModeArtistAllInfor;
                }
                if (str.equals(this.mOldArt)) {
                    return;
                }
                this.mOldArt = str;
                byte[] bArrStringToUnicode2 = stringToUnicode(str);
                int length2 = bArrStringToUnicode2.length + 7;
                byte[] bArr3 = new byte[length2];
                bArr3[0] = Golf7CanService.DT_GOLF7_UNIT_INFOR;
                bArr3[1] = (byte) (length2 - 2);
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

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_START_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_END_EVT);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.CAN_CAR_CONSOLE_EVT);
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
                RZCFordCan.this.mBaseHandler.removeMessages(4097);
                RZCFordCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(RZCFordCan.TAG, "onReceive WHAT_SHOW_WND");
                RZCFordCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT)) {
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                RZCFordCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                RZCFordCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    RZCFordCan.this.miValidMode = BaseCan.mApp.getEvtService().getValidMode();
                    Log.i(RZCFordCan.TAG, "****iValidMode**** == " + RZCFordCan.this.miValidMode);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                RZCFordCan.this.SendRadioInfo(1);
            } else if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                RZCFordCan.this.SendMediaInforToCan();
            } else if (action.equals(EventUtils.CAN_CAR_CONSOLE_EVT)) {
                Log.i(RZCFordCan.TAG, EventUtils.CAN_CAR_CONSOLE_EVT);
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FordCanbus.RZCFordCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    RZCFordCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.RZCFordCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                RZCFordCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(RZCFordCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -128) {
                                OnHandleCanMeterSourceInfoCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 65) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 85) {
                                OnHandleCanSyncSourceInfoCmd(bydata);
                                return;
                            }
                            if (b == 86) {
                                OnHandleCanSyncControlRadioInfoCmd(bydata);
                                return;
                            }
                            if (b == 97) {
                                OnHandleLampSetInfoCmd(bydata);
                                return;
                            }
                            if (b == 98) {
                                OnHandleCarAMPInfoCmd(bydata);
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
                                                    case 100:
                                                        OnHandleCanSeatInfoCmd(bydata);
                                                        break;
                                                    case 101:
                                                        OnHandleCanCDSourceInfoCmd(bydata);
                                                        break;
                                                    case 102:
                                                        OnHandleCanCDPlayTimeInfoCmd(bydata);
                                                        break;
                                                    case 103:
                                                        OnHandleCanCDStatusInfoCmd(bydata);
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
                                        break;
                                }
                                return;
                            }
                            OnHandleCanAutoParkingassistSysStatus(bydata);
                        }

                        public void OnHandleCanCarInfoCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "OnHandleCanCarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[3] & 255;
                            if (i == 3) {
                                RZCFordCan.this.iCarSpeed = (((bydata[5] & 255) * 256) + (bydata[4] & 255)) / 100;
                                byte[] bArr = {(byte) RZCFordCan.this.iCarSpeed, RZCFordCan.this.byEngineSpeedH, RZCFordCan.this.byEngineSpeedL};
                                Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                                RZCFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                return;
                            }
                            if (i != 5) {
                                if (i != 10) {
                                    return;
                                }
                                int i2 = (((bydata[5] & 255) * 256) + (bydata[4] & 255)) / 4;
                                RZCFordCan.this.byEngineSpeedH = (byte) ((i2 >> 8) & 255);
                                RZCFordCan.this.byEngineSpeedL = (byte) (i2 & 255);
                                byte[] bArr2 = {(byte) RZCFordCan.this.iCarSpeed, RZCFordCan.this.byEngineSpeedH, RZCFordCan.this.byEngineSpeedL};
                                Intent intent2 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent2.putExtra("EventUtils.CAR_CAN_DATA", bArr2);
                                RZCFordCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                return;
                            }
                            BaseCan.mbyDoorData = (byte) (bydata[4] & 241);
                            if ((bydata[4] & 128) > 0) {
                                RZCFordCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                RZCFordCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                RZCFordCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                RZCFordCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                RZCFordCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                RZCFordCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                RZCFordCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                RZCFordCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                RZCFordCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                RZCFordCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                RZCFordCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                RZCFordCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (RZCFordCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (RZCFordCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (RZCFordCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (RZCFordCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (RZCFordCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (RZCFordCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                            }
                            Log.i(RZCFordCan.TAG, "mbyDoorData: " + ((int) BaseCan.mbyDoorData));
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent3 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent3.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                RZCFordCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanMeterSourceInfoCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "OnHandleCanMeterSourceInfoCmd: " + EventUtils.bytesToHexString(bydata));
                        }

                        public void OnHandleCanCDStatusInfoCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "OnHandleCanCDStatusInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            RZCFordCan.m_stBasicInfo.bCDStatus = bydata[3] & 255;
                            if ((bydata[4] & 255) > 0) {
                                RZCFordCan.m_stBasicInfo.bPlayPauseStatus = true;
                            } else {
                                RZCFordCan.m_stBasicInfo.bPlayPauseStatus = false;
                            }
                            RZCFordCan.m_stBasicInfo.bRandomStatus = (bydata[5] & 64) >> 6;
                            RZCFordCan.m_stBasicInfo.bRepeatStatus = (bydata[5] & 128) >> 7;
                            RZCFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCDPlayTimeInfoCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "OnHandleCanCDPlayTimeInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            RZCFordCan.m_stBasicInfo.bCurTime = ((bydata[3] & 255) * 60 * 60) + ((bydata[4] & 255) * 60) + (bydata[5] & 255);
                            RZCFordCan.m_stBasicInfo.bTotalTime = ((bydata[6] & 255) * 60 * 60) + ((bydata[7] & 255) * 60) + (bydata[8] & 255);
                            RZCFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCDSourceInfoCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "OnHandleCanCDSourceInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] != 2) {
                                return;
                            }
                            RZCFordCan.m_stBasicInfo.bCurTracksNum = ((bydata[4] & 255) * 256) + (bydata[5] & 255);
                            RZCFordCan.m_stBasicInfo.bTotalTracksNum = ((bydata[6] & 255) * 256) + (bydata[7] & 255);
                            int i = 0;
                            if (RZCFordCan.m_stBasicInfo.bTotalTracksNum == 0) {
                                RZCFordCan.this.iTotalTrackBk = 0;
                                if (BaseCan.mApp != null) {
                                    BaseCan.mApp.ClearCDLstRecord();
                                }
                            } else if (RZCFordCan.this.iTotalTrackBk != RZCFordCan.m_stBasicInfo.bTotalTracksNum) {
                                RZCFordCan.this.iTotalTrackBk = RZCFordCan.m_stBasicInfo.bTotalTracksNum;
                                if (BaseCan.mApp != null) {
                                    BaseCan.mApp.ClearCDLstRecord();
                                }
                                while (i < RZCFordCan.m_stBasicInfo.bTotalTracksNum) {
                                    stJeepCDInfo.CDInforListHolder cDInforListHolder = new stJeepCDInfo.CDInforListHolder();
                                    i++;
                                    cDInforListHolder.miCurrTrackNum = i + ".";
                                    cDInforListHolder.mTrackName = RZCFordCan.this.mContext.getString(R.string.lb_tracks) + " " + i;
                                    if (BaseCan.mApp != null) {
                                        BaseCan.mApp.addCDLstRecord(cDInforListHolder);
                                    }
                                }
                            }
                            RZCFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCarAMPInfoCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "OnHandleCarAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            RZCFordCan.m_stBasicInfo.bTREBLE = (bydata[3] >> 4) & 15;
                            RZCFordCan.m_stBasicInfo.bMIDDLE = bydata[3] & 15;
                            RZCFordCan.m_stBasicInfo.bBASS = (bydata[4] >> 4) & 15;
                            RZCFordCan.m_stBasicInfo.bAttenuate = bydata[4] & 15;
                            RZCFordCan.m_stBasicInfo.bFAD = (bydata[5] >> 4) & 15;
                            RZCFordCan.m_stBasicInfo.bSpeedCompensatedVolume = bydata[5] & 15;
                            RZCFordCan.m_stBasicInfo.bSoundMode = (bydata[6] & 128) >> 7;
                            RZCFordCan.m_stBasicInfo.bComprehensive = (bydata[6] & 96) >> 5;
                            RZCFordCan.m_stBasicInfo.bVOLUME = bydata[7] & 255;
                            RZCFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleLampSetInfoCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "OnHandleCanCarSetInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            RZCFordCan.m_stBasicInfo.iLamp = bydata[3] & 127;
                            RZCFordCan.m_stBasicInfo.iAMbientLight = bydata[4] & 255;
                            RZCFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanSeatInfoCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "OnHandleCanSeatInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            RZCFordCan.mSeatData[0] = (byte) ((bydata[4] >> 4) & 15);
                            RZCFordCan.mSeatData[1] = (byte) (bydata[4] & 15);
                            RZCFordCan.mSeatData[2] = (byte) ((bydata[5] >> 4) & 15);
                            RZCFordCan.mSeatData[3] = (byte) ((bydata[3] >> 5) & 3);
                            RZCFordCan.mSeatData[4] = 0;
                            RZCFordCan.mSeatData[5] = (byte) ((bydata[5] >> 2) & 3);
                            RZCFordCan.mSeatData[6] = (byte) (bydata[5] & 3);
                            RZCFordCan.mSeatData[7] = (byte) ((bydata[6] >> 4) & 15);
                            RZCFordCan.mSeatData[8] = (byte) (bydata[6] & 15);
                            RZCFordCan.mSeatData[9] = (byte) ((bydata[7] >> 4) & 15);
                            RZCFordCan.mSeatData[10] = (byte) ((bydata[3] >> 3) & 3);
                            RZCFordCan.mSeatData[11] = 0;
                            RZCFordCan.mSeatData[12] = (byte) ((bydata[7] >> 2) & 3);
                            RZCFordCan.mSeatData[13] = (byte) (bydata[7] & 3);
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT");
                            intent.putExtra("CAN_SEAT_DATA", RZCFordCan.mSeatData);
                            RZCFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanSyncSourceInfoCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "OnHandleCanSyncSourceInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 255) == 1) {
                                if ((bydata[4] & 255) == 1 || (bydata[4] & 255) == 2) {
                                    if (BaseCan.mApp != null) {
                                        RZCFordCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", EventUtils.CARTYPE_FORD_RANGER_HI);
                                    }
                                } else if (((bydata[4] & 255) == 17 || (bydata[4] & 255) == 18) && BaseCan.mApp != null) {
                                    RZCFordCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", EventUtils.CARTYPE_FORD_RANGER_LO);
                                }
                            }
                        }

                        public void OnHandleCanSyncControlRadioInfoCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "OnHandleCanSyncControlRadioInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            if (b != 32) {
                                if (b == 34) {
                                    int i = bydata[4] & 255;
                                    if (BaseCan.mApp.getEvtService() != null) {
                                        try {
                                            BaseCan.mApp.getEvtService().sendRadioKey(i);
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
                                if (BaseCan.mApp.getEvtService() != null) {
                                    try {
                                        BaseCan.mApp.getEvtService().sendRadioKey(i2);
                                        return;
                                    } catch (RemoteException e2) {
                                        e2.printStackTrace();
                                        return;
                                    }
                                }
                                return;
                            }
                            RZCFordCan.this.mRadioBndNum = bydata[4] & 255;
                            int i3 = (bydata[5] & 255) + ((bydata[6] & 255) * 256);
                            if (BaseCan.mApp.getEvtService() != null) {
                                try {
                                    int i4 = RZCFordCan.this.mRadioBndNum;
                                    boolean z = true;
                                    if (i4 == 0) {
                                        BaseCan.mApp.getEvtService().sendRadioKey(27);
                                    } else if (i4 == 1) {
                                        BaseCan.mApp.getEvtService().sendRadioKey(28);
                                    } else {
                                        BaseCan.mApp.getEvtService().sendRadioKey(29);
                                    }
                                    IEventService evtService = BaseCan.mApp.getEvtService();
                                    int iIsValidUserFreq = RZCFordCan.this.isValidUserFreq(i3);
                                    if (RZCFordCan.this.mRadioBndNum >= 2) {
                                        z = false;
                                    }
                                    evtService.sendUserFreq(iIsValidUserFreq, z);
                                } catch (RemoteException e3) {
                                    e3.printStackTrace();
                                }
                            }
                        }

                        public void OnHandleCanSync_V3MenuInfo(byte[] lpCmdData) {
                            RZCFordCan.m_stSyncV3MenuInfo.byCurrMenuType = lpCmdData[3] & 255;
                            RZCFordCan.m_stSyncV3MenuInfo.byCurrItemIdxofMenu = lpCmdData[4] & 255;
                            RZCFordCan.m_stSyncV3MenuInfo.byPercentofMenuItem = lpCmdData[5] & 255;
                            RZCFordCan.m_stSyncV3MenuInfo.byCurrDialogType = lpCmdData[6] & 255;
                            RZCFordCan.m_stSyncV3MenuInfo.byCurrItemIdxofDialog = lpCmdData[7] & 255;
                            RZCFordCan.m_stSyncV3MenuInfo.byCurrBigIconIdxofMenu = lpCmdData[8] & 255;
                            RZCFordCan.m_stSyncV3MenuInfo.byMenuBarPercent = lpCmdData[9] & 255;
                            RZCFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanSync_V3MenuItemInfo(byte[] lpCmdData) {
                            RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum = lpCmdData[3] & 255;
                            RZCFordCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx = lpCmdData[5] & 255;
                            RZCFordCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx = lpCmdData[6] & 255;
                            int i = lpCmdData[2] - 4;
                            byte[] bArr = new byte[i];
                            ArrayCopyUtil.arraycopy(lpCmdData, 7, bArr, 0, i);
                            Log.i(RZCFordCan.TAG, "m_stSyncV3MenuItemInfo.byLineNum = " + RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum);
                            Log.i(RZCFordCan.TAG, "m_stSyncV3MenuItemInfo.byCurrLineATT = " + (lpCmdData[4] & 255));
                            if (RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum >= 1 && RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum <= 5) {
                                if (RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum == 1) {
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcMenuInfo[0] = "";
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcMenuInfo[1] = "";
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcMenuInfo[2] = "";
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcMenuInfo[3] = "";
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcMenuInfo[4] = "";
                                }
                                RZCFordCan.m_stSyncV3MenuItemInfo.byCurrLineATT0[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 1] = lpCmdData[4] & 255;
                                RZCFordCan.m_stSyncV3MenuItemInfo.m_byLeftIconType0[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 1] = (byte) (RZCFordCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx & 255);
                                Log.i(RZCFordCan.TAG, "m_stSyncV3MenuItemInfo.m_byLeftIconType0[1] = " + (RZCFordCan.m_stSyncV3MenuItemInfo.m_byLeftIconType0[1] & 255));
                                RZCFordCan.m_stSyncV3MenuItemInfo.m_byRightIconType0[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 1] = (byte) (RZCFordCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx & 255);
                                try {
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcMenuInfo[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 1] = new String(bArr, 0, i, "unicode");
                                    Log.i(RZCFordCan.TAG, "m_stSyncV3MenuItemInfo.wcMenuInfo: " + RZCFordCan.m_stSyncV3MenuItemInfo.wcMenuInfo[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 1]);
                                } catch (UnsupportedEncodingException e) {
                                    e.printStackTrace();
                                }
                            } else if (RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum >= 6 && RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum <= 10) {
                                if (RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum == 6) {
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcDialogInfo[0] = "";
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcDialogInfo[1] = "";
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcDialogInfo[2] = "";
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcDialogInfo[3] = "";
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcDialogInfo[4] = "";
                                }
                                RZCFordCan.m_stSyncV3MenuItemInfo.byCurrLineATT1[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 6] = lpCmdData[4] & 255;
                                RZCFordCan.m_stSyncV3MenuItemInfo.m_byLeftIconType1[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 6] = (byte) (RZCFordCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx & 255);
                                RZCFordCan.m_stSyncV3MenuItemInfo.m_byRightIconType1[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 6] = (byte) (RZCFordCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx & 255);
                                try {
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcDialogInfo[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 6] = new String(bArr, 0, i, "unicode");
                                    Log.i(RZCFordCan.TAG, "m_stSyncV3MenuItemInfo.wcDialogInfo: " + RZCFordCan.m_stSyncV3MenuItemInfo.wcDialogInfo[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 6]);
                                } catch (UnsupportedEncodingException e2) {
                                    e2.printStackTrace();
                                }
                            } else if (RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum >= 11 && RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum <= 14) {
                                if (RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum == 11) {
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[0] = "";
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[1] = "";
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[2] = "";
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[3] = "";
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[4] = "";
                                }
                                RZCFordCan.m_stSyncV3MenuItemInfo.byCurrLineATT2[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 11] = lpCmdData[4] & 255;
                                RZCFordCan.m_stSyncV3MenuItemInfo.m_byLeftIconType2[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 11] = (byte) (RZCFordCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx & 255);
                                RZCFordCan.m_stSyncV3MenuItemInfo.m_byRightIconType2[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 11] = (byte) (RZCFordCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx & 255);
                                try {
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 11] = new String(bArr, 0, i, "unicode");
                                    Log.i(RZCFordCan.TAG, "m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo: " + RZCFordCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 11]);
                                } catch (UnsupportedEncodingException e3) {
                                    e3.printStackTrace();
                                }
                            } else if (RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum >= 15 && RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum <= 18) {
                                if (RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum == 15) {
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[0] = "";
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[1] = "";
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[2] = "";
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[3] = "";
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[4] = "";
                                }
                                RZCFordCan.m_stSyncV3MenuItemInfo.byCurrLineATT3[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 15] = lpCmdData[4] & 255;
                                RZCFordCan.m_stSyncV3MenuItemInfo.m_byLeftIconType3[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 15] = (byte) (RZCFordCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx & 255);
                                RZCFordCan.m_stSyncV3MenuItemInfo.m_byRightIconType3[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 15] = (byte) (RZCFordCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx & 255);
                                try {
                                    RZCFordCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 15] = new String(bArr, 0, i, "unicode");
                                    Log.i(RZCFordCan.TAG, "m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo: " + RZCFordCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[RZCFordCan.m_stSyncV3MenuItemInfo.byLineNum - 15]);
                                } catch (UnsupportedEncodingException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            RZCFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanSync_V3CurrMediaPlayTimeInfo(byte[] lpCmdData) {
                            RZCFordCan.m_stSyncInfo.bInCallTime = false;
                            RZCFordCan.m_stSyncV3MediaPlayTimeInfo.byCurrHour = lpCmdData[3] & 255;
                            RZCFordCan.m_stSyncV3MediaPlayTimeInfo.byMin = lpCmdData[4] & 255;
                            RZCFordCan.m_stSyncV3MediaPlayTimeInfo.bySec = lpCmdData[5] & 255;
                            RZCFordCan.m_stSyncInfo.bDeviceInPlaying = true;
                            RZCFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            if (RZCFordCan.this.mHandler != null) {
                                RZCFordCan.this.mHandler.removeMessages(RZCFordCan.WHAT_CHECK_CALL_PLAY_EVT);
                                RZCFordCan.this.mHandler.sendEmptyMessageDelayed(RZCFordCan.WHAT_CHECK_CALL_PLAY_EVT, 2000L);
                            }
                        }

                        public void OnHandleCanSync_V3CurrPhoneCallTimeInfo(byte[] lpCmdData) {
                            RZCFordCan.m_stSyncInfo.bInCallTime = true;
                            RZCFordCan.m_stSyncV3PhoneCallInfo.byMin = lpCmdData[4] & 255;
                            RZCFordCan.m_stSyncV3PhoneCallInfo.bySec = lpCmdData[5] & 255;
                            RZCFordCan.m_stSyncInfo.bDeviceInPlaying = true;
                            RZCFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            if (RZCFordCan.this.mHandler != null) {
                                RZCFordCan.this.mHandler.removeMessages(RZCFordCan.WHAT_CHECK_CALL_PLAY_EVT);
                                RZCFordCan.this.mHandler.sendEmptyMessageDelayed(RZCFordCan.WHAT_CHECK_CALL_PLAY_EVT, 2000L);
                            }
                        }

                        public void OnHandleCanSyncSrtUp(byte[] lpCmdData) {
                            Log.i(RZCFordCan.TAG, "OnHandleCanSyncSrtUp: " + EventUtils.bytesToHexString(lpCmdData));
                            try {
                                RZCFordCan.m_stSyncInfo.wcSyncSrtUpStr = new String(lpCmdData, 3, lpCmdData[2], "GB2312");
                                Log.i(RZCFordCan.TAG, "m_stSyncInfo.wcSyncSrtUpStr: " + RZCFordCan.m_stSyncInfo.wcSyncSrtUpStr);
                            } catch (UnsupportedEncodingException e) {
                                e.printStackTrace();
                            }
                            RZCFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanSyncSrtDown(byte[] lpCmdData) {
                            try {
                                RZCFordCan.m_stSyncInfo.wcSyncSrtDownStr = new String(lpCmdData, 3, lpCmdData[2], "GB2312");
                                Log.i(RZCFordCan.TAG, "m_stSyncInfo.wcSyncSrtDownStr: " + RZCFordCan.m_stSyncInfo.wcSyncSrtDownStr);
                            } catch (UnsupportedEncodingException e) {
                                e.printStackTrace();
                            }
                            RZCFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanSyncStrShort(byte[] lpCmdData) {
                            try {
                                RZCFordCan.m_stSyncInfo.wcSyncSrtShortStr = new String(lpCmdData, 3, lpCmdData[2], "GB2312");
                                Log.i(RZCFordCan.TAG, "m_stSyncInfo.wcSyncSrtShortStr: " + RZCFordCan.m_stSyncInfo.wcSyncSrtShortStr);
                            } catch (UnsupportedEncodingException e) {
                                e.printStackTrace();
                            }
                            RZCFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanSyncStatus(byte[] lpCmdData) {
                            if ((lpCmdData[4] & 1) > 0) {
                                RZCFordCan.m_stSyncInfo.bSyncModuleExist = true;
                            } else {
                                RZCFordCan.m_stSyncInfo.bSyncModuleExist = false;
                            }
                            if ((lpCmdData[4] & 2) > 0) {
                                RZCFordCan.m_stSyncInfo.bBTConneted = true;
                            } else {
                                RZCFordCan.m_stSyncInfo.bBTConneted = false;
                            }
                            if ((lpCmdData[4] & 8) > 0) {
                                RZCFordCan.m_stSyncInfo.bShowShortMessage = true;
                            } else {
                                RZCFordCan.m_stSyncInfo.bShowShortMessage = false;
                            }
                            if ((lpCmdData[4] & 16) > 0) {
                                RZCFordCan.m_stSyncInfo.bSyncVoiceWorking = true;
                            } else {
                                RZCFordCan.m_stSyncInfo.bSyncVoiceWorking = false;
                            }
                            if ((lpCmdData[4] & 32) > 0) {
                                RZCFordCan.m_stSyncInfo.bBTCalling = true;
                            } else {
                                RZCFordCan.m_stSyncInfo.bBTCalling = false;
                            }
                            if ((lpCmdData[4] & 64) > 0) {
                                RZCFordCan.m_stSyncInfo.bSyncMediaCanUse = true;
                            } else {
                                RZCFordCan.m_stSyncInfo.bSyncMediaCanUse = false;
                            }
                            RZCFordCan.m_stSyncInfo.byPhoneSignalLevel = lpCmdData[5] & 15;
                            RZCFordCan.m_stSyncInfo.byPhoneBatteryLevel = (lpCmdData[5] & 240) >> 4;
                            RZCFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanAutoParkingassistSysStatus(byte[] lpCmdData) {
                            RZCFordCan.this.SendReadyCmd();
                            if (lpCmdData[3] == 1 || lpCmdData[3] == 2 || lpCmdData[3] == 3 || lpCmdData[3] == 4) {
                                EventUtils.startCanbusActivityPage(RZCFordCan.this.mContext, "FOCUS_SYNC");
                            }
                        }

                        public void OnHandleCanLeftRightRadarInfoCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "OnHandleCanLeftRightRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            for (int i = 0; i < 8; i++) {
                                if (i < 4) {
                                    int i2 = i + 3;
                                    if (bydata[i2] > 0 && bydata[i2] < 5) {
                                        RZCFordCan.m_stLeftRadarInfo[i] = (byte) RZCFordCan.this.iRadarArray3[2];
                                    } else if (bydata[i2] <= 4 || bydata[i2] >= 9) {
                                        RZCFordCan.m_stLeftRadarInfo[i] = (byte) RZCFordCan.this.iRadarArray3[0];
                                    } else {
                                        RZCFordCan.m_stLeftRadarInfo[i] = (byte) RZCFordCan.this.iRadarArray3[5];
                                    }
                                } else {
                                    int i3 = i + 3;
                                    if (bydata[i3] > 0 && bydata[i3] < 5) {
                                        RZCFordCan.m_stRightRadarInfo[i - 4] = (byte) RZCFordCan.this.iRadarArray3[2];
                                    } else if (bydata[i3] <= 4 || bydata[i3] >= 9) {
                                        RZCFordCan.m_stRightRadarInfo[i - 4] = (byte) RZCFordCan.this.iRadarArray3[0];
                                    } else {
                                        RZCFordCan.m_stRightRadarInfo[i - 4] = (byte) RZCFordCan.this.iRadarArray3[5];
                                    }
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3], RZCFordCan.m_stLeftRadarInfo[0], RZCFordCan.m_stLeftRadarInfo[1], RZCFordCan.m_stLeftRadarInfo[2], RZCFordCan.m_stLeftRadarInfo[3], RZCFordCan.m_stRightRadarInfo[0], RZCFordCan.m_stRightRadarInfo[1], RZCFordCan.m_stRightRadarInfo[2], RZCFordCan.m_stRightRadarInfo[3]};
                            if (RZCFordCan.this.mCarType == 202) {
                                EventUtils.sendBroadcastRadar(RZCFordCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                return;
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(RZCFordCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "OnHandleCanTpmsInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 14) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                RZCFordCan.m_stBasicInfo.m_bHaveTPMS = 1;
                            } else {
                                RZCFordCan.m_stBasicInfo.m_bHaveTPMS = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                RZCFordCan.m_stBasicInfo.m_bTPMSShowStyle = 1;
                            } else {
                                RZCFordCan.m_stBasicInfo.m_bTPMSShowStyle = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                RZCFordCan.m_stBasicInfo.m_bSpareHaveTPMS = 1;
                            } else {
                                RZCFordCan.m_stBasicInfo.m_bSpareHaveTPMS = 0;
                            }
                            RZCFordCan.m_stBasicInfo.m_byTPMSUnit = 3 & bydata[3];
                            RZCFordCan.m_stBasicInfo.m_byFLTmpsData = bydata[4] & (((bydata[9] & 255) * 256) + 255);
                            RZCFordCan.m_stBasicInfo.m_byFRTmpsData = bydata[5] & (((bydata[10] & 255) * 256) + 255);
                            RZCFordCan.m_stBasicInfo.m_byRLTmpsData = bydata[6] & (((bydata[11] & 255) * 256) + 255);
                            RZCFordCan.m_stBasicInfo.m_byRRTmpsData = bydata[7] & (((bydata[12] & 255) * 256) + 255);
                            RZCFordCan.m_stBasicInfo.m_bySpareTmpsData = (((bydata[13] & 255) * 256) + 255) & bydata[8];
                            RZCFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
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
                                    Log.i(RZCFordCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                            try {
                                                if (BaseCan.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCan.g_byKeyVal = 22;
                                                } else {
                                                    BaseCan.g_byKeyVal = 2;
                                                }
                                            } catch (RemoteException e) {
                                                e.printStackTrace();
                                            }
                                        } else if (BaseCan.iCanCar_button == 4) {
                                            try {
                                                if (BaseCan.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCan.g_byKeyVal = 23;
                                                } else {
                                                    BaseCan.g_byKeyVal = 3;
                                                }
                                            } catch (RemoteException e2) {
                                                e2.printStackTrace();
                                            }
                                        } else if (BaseCan.iCanCar_button == 5 || BaseCan.iCanCar_button == 6) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            try {
                                                if (BaseCan.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCan.g_byKeyVal = 23;
                                                } else {
                                                    BaseCan.g_byKeyVal = 3;
                                                }
                                            } catch (RemoteException e3) {
                                                e3.printStackTrace();
                                            }
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            try {
                                                if (BaseCan.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCan.g_byKeyVal = 22;
                                                } else {
                                                    BaseCan.g_byKeyVal = 3;
                                                }
                                            } catch (RemoteException e4) {
                                                e4.printStackTrace();
                                            }
                                        } else if (BaseCan.iCanCar_button == 11) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 12) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 14) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 15) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 16) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 17) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 18) {
                                            BaseCan.g_byKeyVal = 6;
                                        } else if (BaseCan.iCanCar_button == 19) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 48) {
                                            BaseCan.g_byKeyVal = 242;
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
                                } else if (BaseCan.iCanCar_button == 5) {
                                    BaseCan.g_byKeyVal = 59;
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(RZCFordCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                RZCFordCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                RZCFordCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                RZCFordCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                RZCFordCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                RZCFordCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                RZCFordCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                RZCFordCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                RZCFordCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                RZCFordCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                RZCFordCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                RZCFordCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                RZCFordCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                RZCFordCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (RZCFordCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (RZCFordCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (RZCFordCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (RZCFordCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (RZCFordCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (RZCFordCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                            }
                            Log.i(RZCFordCan.TAG, "mbyDoorData: " + ((int) BaseCan.mbyDoorData));
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                RZCFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(RZCFordCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 32767;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCan.BIT_ON((SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / 14, 7);
                            } else {
                                iBIT_ON = i / 14;
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = 3;
                            while (true) {
                                char c = '\b';
                                if (i >= 7) {
                                    break;
                                }
                                if (bydata[i] > 1 && bydata[i] < 7) {
                                    c = 2;
                                } else if (bydata[i] >= 7 && bydata[i] < 12) {
                                    c = 3;
                                } else if (bydata[i] >= 12 && bydata[i] < 17) {
                                    c = 4;
                                } else if (bydata[i] >= 17 && bydata[i] < 22) {
                                    c = 5;
                                } else if (bydata[i] >= 22 && bydata[i] < 27) {
                                    c = 6;
                                } else if (bydata[i] >= 27 && bydata[i] < 31) {
                                    c = 7;
                                } else if (bydata[i] != 31) {
                                    c = bydata[i] == 1 ? (char) 1 : (char) 0;
                                }
                                BaseCan.m_stBackRadarInfo[i - 3] = (byte) RZCFordCan.this.iRadarArray3[c];
                                i++;
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3], RZCFordCan.m_stLeftRadarInfo[0], RZCFordCan.m_stLeftRadarInfo[1], RZCFordCan.m_stLeftRadarInfo[2], RZCFordCan.m_stLeftRadarInfo[3], RZCFordCan.m_stRightRadarInfo[0], RZCFordCan.m_stRightRadarInfo[1], RZCFordCan.m_stRightRadarInfo[2], RZCFordCan.m_stRightRadarInfo[3]};
                            if (RZCFordCan.this.mCarType == 202) {
                                EventUtils.sendBroadcastRadar(RZCFordCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                return;
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(RZCFordCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = 3;
                            while (true) {
                                char c = '\b';
                                if (i >= 7) {
                                    break;
                                }
                                if (bydata[i] > 1 && bydata[i] < 7) {
                                    c = 2;
                                } else if (bydata[i] >= 7 && bydata[i] < 12) {
                                    c = 3;
                                } else if (bydata[i] >= 12 && bydata[i] < 17) {
                                    c = 4;
                                } else if (bydata[i] >= 17 && bydata[i] < 22) {
                                    c = 5;
                                } else if (bydata[i] >= 22 && bydata[i] < 27) {
                                    c = 6;
                                } else if (bydata[i] >= 27 && bydata[i] < 31) {
                                    c = 7;
                                } else if (bydata[i] != 31) {
                                    c = bydata[i] == 1 ? (char) 1 : (char) 0;
                                }
                                BaseCan.m_stHeadRadarInfo[i - 3] = (byte) RZCFordCan.this.iRadarArray3[c];
                                i++;
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3], RZCFordCan.m_stLeftRadarInfo[0], RZCFordCan.m_stLeftRadarInfo[1], RZCFordCan.m_stLeftRadarInfo[2], RZCFordCan.m_stLeftRadarInfo[3], RZCFordCan.m_stRightRadarInfo[0], RZCFordCan.m_stRightRadarInfo[1], RZCFordCan.m_stRightRadarInfo[2], RZCFordCan.m_stRightRadarInfo[3]};
                            if (RZCFordCan.this.mCarType == 202) {
                                EventUtils.sendBroadcastRadar(RZCFordCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                return;
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(RZCFordCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 12) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                RZCFordCan.this.mCarAirState.bAirOn = true;
                            } else {
                                RZCFordCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                RZCFordCan.this.mCarAirState.bAcOn = true;
                            } else {
                                RZCFordCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                RZCFordCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                RZCFordCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                RZCFordCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                RZCFordCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                RZCFordCan.this.mCarAirState.bDualOn = true;
                            } else {
                                RZCFordCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                RZCFordCan.this.mCarAirState.bRearOn = true;
                            } else {
                                RZCFordCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                RZCFordCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                RZCFordCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                RZCFordCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                RZCFordCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                RZCFordCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                RZCFordCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            RZCFordCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if ((bydata[7] & 128) > 0) {
                                RZCFordCan.this.mCarAirState.bRearAirOn = true;
                            } else {
                                RZCFordCan.this.mCarAirState.bRearAirOn = false;
                            }
                            RZCFordCan.this.mCarAirState.m_byTempUnit = (bydata[7] >> 6) & 1;
                            if ((bydata[7] & 32) > 0) {
                                RZCFordCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                RZCFordCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 16) > 0) {
                                RZCFordCan.this.mCarAirState.bRearLock = true;
                            } else {
                                RZCFordCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[7] & 8) > 0) {
                                RZCFordCan.this.mCarAirState.bWheelHeat = true;
                            } else {
                                RZCFordCan.this.mCarAirState.bWheelHeat = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                RZCFordCan.this.mCarAirState.bAcMax = true;
                            } else {
                                RZCFordCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[7] & 2) > 0) {
                                RZCFordCan.this.mCarAirState.bRearFunDirectLevel = true;
                            } else {
                                RZCFordCan.this.mCarAirState.bRearFunDirectLevel = false;
                            }
                            if ((bydata[7] & 1) > 0) {
                                RZCFordCan.this.mCarAirState.bRearFunDirectFoot = false;
                            } else {
                                RZCFordCan.this.mCarAirState.bRearFunDirectFoot = true;
                            }
                            int i = bydata[11] & 15;
                            if (i > 3 && i < 7) {
                                RZCFordCan.this.mCarAirState.bLeftSeatHotLevel = i - 3;
                            } else if (i > 0 && i < 4) {
                                RZCFordCan.this.mCarAirState.byLeftColdLevel = i;
                            } else {
                                RZCFordCan.this.mCarAirState.bLeftSeatHotLevel = 0;
                                RZCFordCan.this.mCarAirState.byLeftColdLevel = 0;
                            }
                            int i2 = (bydata[11] >> 4) & 15;
                            if (i2 > 3 && i2 < 7) {
                                RZCFordCan.this.mCarAirState.bRightSeatHotLevel = i2 - 3;
                            } else if (i2 > 0 && i2 < 4) {
                                RZCFordCan.this.mCarAirState.byRightColdLevel = i2;
                            } else {
                                RZCFordCan.this.mCarAirState.bRightSeatHotLevel = 0;
                                RZCFordCan.this.mCarAirState.byRightColdLevel = 0;
                            }
                            int i3 = bydata[8] & 255;
                            if (RZCFordCan.this.iOusideTempOld != i3) {
                                RZCFordCan.this.iOusideTempOld = i3;
                                if ((i3 & 128) > 0) {
                                    i3 -= 255;
                                }
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i3);
                                RZCFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            RZCFordCan.this.mCarAirState.byRearFunStrength = 7 & bydata[9];
                            switchAirTemp(bydata[5] & 255, bydata[6] & 255, bydata[10] & 15, 0);
                            boolean z = false;
                            for (int i4 = 0; i4 < 12; i4++) {
                                if (i4 != 8) {
                                    if (RZCFordCan.mAirDataold[i4] != bydata[i4]) {
                                        z = true;
                                    }
                                    RZCFordCan.mAirDataold[i4] = bydata[i4];
                                }
                            }
                            if (z) {
                                RZCFordCan.this.mHandler.sendEmptyMessage(4096);
                                RZCFordCan.this.printOutAirData(bydata);
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, RZCFordCan.this.mCarAirState);
                                RZCFordCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String string;
                            String string2;
                            Log.i(RZCFordCan.TAG, "switchAirTemp:leftTemp " + leftTemp + " rightTemp  " + rightTemp + " rearLeftTemp  " + rearLeftTemp);
                            String str = "";
                            if (leftTemp == 0) {
                                string = RZCFordCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 127) {
                                string = RZCFordCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (leftTemp <= 30 || leftTemp >= 60) ? "" : (leftTemp * 0.5f) + "°C";
                            }
                            String strLoadTempText = EventUtils.LoadTempText(RZCFordCan.this.mContext, string, RZCFordCan.this.mbTmpUnitC);
                            if (!RZCFordCan.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            RZCFordCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            Log.i(RZCFordCan.TAG, "switchAirTemp: " + RZCFordCan.this.mCarAirState.m_byLeftTemp + "mCarAirState.bAirOn  " + RZCFordCan.this.mCarAirState.bAirOn);
                            if (rightTemp == 0) {
                                string2 = RZCFordCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 127) {
                                string2 = RZCFordCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = (rightTemp <= 30 || rightTemp >= 60) ? "" : (((double) rightTemp) * 0.5d) + "°C";
                            }
                            String strLoadTempText2 = EventUtils.LoadTempText(RZCFordCan.this.mContext, string2, RZCFordCan.this.mbTmpUnitC);
                            if (!RZCFordCan.this.mCarAirState.bAirOn) {
                                strLoadTempText2 = "";
                            }
                            RZCFordCan.this.mCarAirState.m_byRighTemp = strLoadTempText2;
                            if (rearLeftTemp != 9 && rearLeftTemp >= 0 && rearLeftTemp < 9) {
                                str = "Level" + (rearLeftTemp + 1);
                            }
                            RZCFordCan.this.mCarAirState.m_byRearLeftTemp = str;
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            Log.i(RZCFordCan.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            if (b == 1) {
                                if ((bydata[8] & 32) > 0) {
                                    Log.i(RZCFordCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                    RZCFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                    return;
                                }
                                Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                RZCFordCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                return;
                            }
                            if (b == 2) {
                                Log.i(RZCFordCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                                RZCFordCan.this.iCarSpeed = (((bydata[15] & 255) * 256) + (bydata[16] & 255)) / 100;
                                byte[] bArr = {(byte) RZCFordCan.this.iCarSpeed, RZCFordCan.this.byEngineSpeedH, RZCFordCan.this.byEngineSpeedL};
                                Intent intent3 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent3.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                                RZCFordCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                return;
                            }
                            if (b != 3) {
                                return;
                            }
                            RZCFordCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            RZCFordCan.this.byEngineSpeedL = (byte) (bydata[5] & 255);
                            byte[] bArr2 = {(byte) RZCFordCan.this.iCarSpeed, RZCFordCan.this.byEngineSpeedH, RZCFordCan.this.byEngineSpeedL};
                            Intent intent4 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent4.putExtra("EventUtils.CAR_CAN_DATA", bArr2);
                            RZCFordCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 6, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[2] = (byte) (calendar.get(1) > 2000 ? 0 : calendar.get(1) - 2000);
        bArr[3] = (byte) calendar.get(2);
        bArr[4] = (byte) calendar.get(5);
        bArr[5] = (byte) calendar.get(11);
        bArr[6] = (byte) calendar.get(12);
        bArr[7] = (byte) calendar.get(13);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public static com.szchoiceway.canbus.FocusCanbus.stBasicInfo GetstBasicInfo() {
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

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (horizonSeekBar != null) {
            if (horizonSeekBar != null) {
                horizonSeekBar.setMax(7);
            }
            if (level >= 8 || this.mCarAirState.bFanAuto) {
                horizonSeekBar.setDrawText("A");
            } else {
                horizonSeekBar.setDrawText("" + level);
            }
            horizonSeekBar.setProgress(level);
        }
    }

    public boolean tempEndWithF(String strTemp) {
        return !TextUtils.isEmpty(strTemp) && (strTemp.endsWith("F") || strTemp.endsWith("f") || strTemp.endsWith("Ｆ") || strTemp.endsWith("ｆ") || strTemp.endsWith("℉"));
    }

    public void OnRefreshCanAirInfo() {
        boolean z;
        Log.i(TAG, "OnRefreshCanAirInfo" + this.mCarAirState.m_byLeftTemp);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnFWndDefrost, this.mCarAirState.bFunDirectHead);
        setAirBtnColor(R.id.btnFanMid, this.mCarAirState.bFunDirectLevel);
        setAirBtnColor(R.id.btnFanDown, this.mCarAirState.bFunDirectFoot);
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
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnWheelHot, this.mCarAirState.bWheelHeat);
        View viewFindViewById = this.mCarAirView.findViewById(R.id.tvFanAuto);
        if (this.mCarAirState.bFunDirectLevel || this.mCarAirState.bFunDirectHead || this.mCarAirState.bFunDirectFoot) {
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
        } else if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        setAirBtnColor(R.id.btnHuafen, this.mCarAirState.bHuaFenOn);
        String str = this.mCarAirState.m_byLeftTemp;
        String str2 = this.mCarAirState.m_byRighTemp;
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvRearLeftTemp);
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        String str3 = this.mCarAirState.m_byLeftTemp;
        if (tempView != null) {
            tempView.setText(str3);
        }
        String str4 = this.mCarAirState.m_byRighTemp;
        if (tempView2 != null) {
            tempView2.setText(str4);
        }
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnRearRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnRearAuto, this.mCarAirState.bRearAutoOn);
        ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton2 != null) {
            imageButton2.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        setAirBtnColor(R.id.btnRearFWndDefrost, this.mCarAirState.bRearFunDirectHead);
        if (textView != null) {
            if (this.mCarAirState.byRearFunStrength == 0) {
                textView.setText("");
            } else {
                textView.setText(this.mCarAirState.m_byRearLeftTemp);
            }
        }
        setAirFanLevel(this.mCarAirState.byFunStrength);
        setRearAirFanLevel(this.mCarAirState.byRearFunStrength);
        int i = this.mCarAirState.bLeftSeatHotLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.bLeftSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i != 0) {
            if ((i == 1 || i == 2 || i == 3 || i == 4) && textView2 != null) {
                textView2.setText("" + i);
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 != 0) {
            if ((i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) && textView3 != null) {
                textView3.setText("" + i2);
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        int i3 = this.mCarAirState.byLeftColdLevel;
        setAirBtnColor(R.id.btnLeftSeatCold, this.mCarAirState.byLeftColdLevel > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i3 != 0) {
            if ((i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) && textView4 != null) {
                textView4.setText("" + i3);
            }
        } else if (textView4 != null) {
            textView4.setText("");
        }
        int i4 = this.mCarAirState.byRightColdLevel;
        setAirBtnColor(R.id.btnRightSeatCold, this.mCarAirState.byRightColdLevel > 0);
        TextView textView5 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i4 != 0) {
            if ((i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4) && textView5 != null) {
                textView5.setText("" + i4);
            }
        } else if (textView5 != null) {
            textView5.setText("");
        }
        setAirBtnColor(R.id.btnNanoe, this.mCarAirState.bNanoeOn);
        setAirBtnColor(R.id.btnDownUp, this.mCarAirState.bFunDirectHeadFoot);
        setAirBtnColor(R.id.btnDownMid, this.mCarAirState.bFunDirectLevelFoot);
        setAirBtnColor(R.id.btnAQS, this.mCarAirState.bAQSInCircle);
        if (this.mCarAirState.bFanAuto) {
            setAirFanLevel(0);
        }
    }

    private void setRearAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbRearAirLevel);
        if (horizonSeekBar == null) {
            return;
        }
        if (level < 0) {
            level = 0;
        }
        if (level > 8) {
            level = 8;
        }
        if (level >= 8) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    public void SendReadyCmd() {
        SendCmdLstToCanbus(new byte[]{-58, 2, -95, EventUtils.CMD_SYS_RTC_TIME});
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

    public static byte[] getmSeatData() {
        return mSeatData;
    }

    public void OnStartActivity() {
        EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", "com.szchoiceway.canbus.FordCanbus.RZCFordCDActivity");
    }
}
