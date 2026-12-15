package com.szchoiceway.canbus.jly.sevice;

import android.app.ActivityManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.drawable.AnimationDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.MotionEventCompat;
import com.opensource.svgaplayer.SVGAImageView;
import com.szchoiceway.CarAirClickWithVoice;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.CanParase.PlugInRadar;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.RiChan.stBasicInfo;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.ChUIUtil;
import com.szchoiceway.view.GPSMonitor;
import com.szchoiceway.view.HorizonSeekBar;
import java.nio.ByteBuffer;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseCanService extends Service implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener {
    public static final byte CAN_360_LOOK_AROUND_CMD = 115;
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 30;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_DRIVE_MODE_CMD = 117;
    public static final byte CAN_CAR_SPEED_INFO_CMD1 = 106;
    public static final byte CAN_COMMAND_KEY_CMD = 49;
    public static final byte CAN_CROWN_CAR_BODY_INFOR_CMD = 65;
    public static final byte CAN_ENGINE_COOLANT_TEMP_CMD = 39;
    public static final byte CAN_ENGINE_SPEED_CMD1 = 104;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 29;
    public static final byte CAN_FUEL_CONSUMPTION_CMD = 113;
    public static final byte CAN_INSTANT_FUEL_CONSUMPTION_CMD = 114;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_RADAR_INFO_CMD = 3;
    public static final byte CAN_TPMS_INFO_CMD = 112;
    public static final byte CAN_TURN_LIGHT_INFO_CMD1 = 103;
    public static final byte CAN_TURN_LIGHT_INFO_CMD_0x25 = 37;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 38;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_VERSION_CMD_0x7F = 127;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    public static final byte CAN_XP_AUTO_PARKING_INFO = -108;
    public static final byte CAN_XP_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_XP_CAR_BASIC_INFO_CMD = 40;
    public static final byte CAN_XP_CONSOLE_INFO_CMD = -48;
    public static final byte CAN_XP_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_XP_GLONASS_INFO_CMD = -107;
    public static final byte CAN_XP_WHEEL_KEY_CMD = 47;
    private static final int CMD_AIR_CTRL_NONE = 0;
    private static final int CMD_AIR_L_COLD_LVL = 12;
    private static final int CMD_AIR_L_HOT_LVL = 11;
    private static final int CMD_AIR_L_TEMP_ADD = 4;
    private static final int CMD_AIR_L_TEMP_SUB = 5;
    private static final int CMD_AIR_L_TEMP_VALUE = 6;
    private static final int CMD_AIR_R_COLD_LVL = 14;
    private static final int CMD_AIR_R_HOT_LVL = 13;
    private static final int CMD_AIR_R_TEMP_ADD = 7;
    private static final int CMD_AIR_R_TEMP_SUB = 8;
    private static final int CMD_AIR_R_TEMP_VALUE = 9;
    private static final int CMD_AIR_TEMP_ADD = 2;
    private static final int CMD_AIR_TEMP_SUB = 1;
    private static final int CMD_AIR_TEMP_VALUE = 3;
    private static final int CMD_AIR_WIND_LVL = 10;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final int HANDLER_DELAY_CLOSED_RADAR_EVENT = 4162;
    private static final int HANDLER_RADAR_DATA = 4161;
    private static final int MSG_REFRESH_COMPASS = 4167;
    public static final int MSG_START_ANIM_CAR_EVENT = 4168;
    public static final int MSG_START_ANIM_EVENT = 4169;
    public static final int MSG_STOP_ANIM_EVENT = 4170;
    protected static String TAG = "RichanCanService";
    private static final int WHAT_AIR_CTRL = 4104;
    protected static final int WHAT_AIR_DATA = 4096;
    protected static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    protected static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_BT_STATUS_EVT = 4148;
    private static final int WHAT_SEND_CAN_MAIL_VOL_EVT = 4149;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_SYS_TIME_TOCAN_EVT = 4152;
    private static final int WHAT_SHOW_WND = 4099;
    public static final String ZXW_CAN_AIR_DATA_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT";
    public static final String ZXW_CAN_KEY_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT";
    public static final String ZXW_CAN_KEY_EVT_EXTRA = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA";
    protected static int g_byKeyVal;
    protected static int iCAN_RECE_BUTTON_FLAG;
    protected static int iCanCar_button;
    protected static CanApp mApp;
    protected static int m_iWheelTrackData;
    public static byte mbyDoorData;
    public static byte mbyDoorDataOld;
    protected static int receive_can_key_time;
    protected CarAirClickWithVoice mCarAirClickWithVoice;
    private GPSMonitor mGPSMonitor;
    private SVGAImageView mSvgaCarAirBlow;
    private static byte[] mAirData = new byte[9];
    protected static byte[] m_stBackRadarInfo = {-96, -96, -96, -96};
    protected static byte[] m_stHeadRadarInfo = {-96, -96, -96, -96};
    private static byte[] mAirDataold = new byte[9];
    private static boolean bFirstRecAir = true;
    private static boolean bFirstPowerOn = true;
    public static byte mbyTurnRightData = 0;
    public static byte mbyTurnRightDataOld = 0;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean mVWAirkeyState = true;
    protected String mTopActClassName = "";
    protected int mBTConnectState = 0;
    private int mBTConnectOldState = 0;
    protected SysInforModule mModel = new SysInforModule();
    protected boolean mbExitRecThread = false;
    protected Handler mProcessHandler = null;
    ByteBuffer bufArray = ByteBuffer.wrap(new byte[512]);
    int iOutsideTmpBK = 0;
    int iCarSpeed = 0;
    byte byEngineSpeedH = 0;
    byte byEngineSpeedL = 0;
    protected WindowManager.LayoutParams wmCarAirParams = new WindowManager.LayoutParams();
    protected WindowManager wm = null;
    protected View mCarAirView = null;
    protected boolean mIsCarAirShow = false;
    protected int mHeight = 0;
    protected int mSystemTitleHeight = 70;
    protected SysProviderOpt mProvider = null;
    protected int mCarType = 0;
    protected int mCustomerType = 0;
    protected int mRetractPos = 0;
    private int mLogoType = 0;
    protected BnrRichanClickEvent mBnrRichanEvt = new BnrRichanClickEvent();
    private EventUtils.LongClickThread mBtnDelLongClick = null;
    protected int mAirSupplierID = 0;
    public int[] iRadarArray = new int[9];
    public int[] iRadarArray2 = {EventUtils.CARTYPE_K5_HI, 110, 90, 60, 30};
    public int[] iRadarArray3 = {EventUtils.CARTYPE_K5_HI, 30, 60, 90, 110};
    private boolean mIsXFYCanBox = false;
    public boolean bYouTaiCar = false;
    private int mAirCtrlCmd = 0;
    private int mAirCtrlParam = 0;
    private int mAirCtrlCount = 0;
    private int mAirCtrlMaxLoop = 0;
    private boolean mAirDualState = false;
    private int mAirLeftTemp = 0;
    private int mAirRightTemp = 0;
    private int mAirWindLevel = 0;
    private boolean mAirPowerState = true;
    private boolean mAirRWndState = false;
    private boolean mAirMaxDefrost = false;
    private boolean mAirCarInnerLoop = false;
    private boolean mAirACState = false;
    private int mAirLeftHot = 0;
    private int mAirLeftCold = 0;
    private int mAirRightHot = 0;
    private int mAirRightCold = 0;
    protected boolean mbTmpUnitC = true;
    private boolean mChangeAirButtonOrder = false;
    private int mTudaCarType = 0;
    protected CarAirState mCarAirState = CarAirState.getCarAirStateInstance();
    private double GpsbearOld = 0.0d;
    protected String strTitleInfoOld = "";
    protected String strAblumInfoOld = "";
    private int mUINumber = 0;
    public PlugInRadar mPlugInRadar = null;
    public boolean bRearLockOld = false;
    public ImageView mimgCarAirAmin = null;
    public ImageView mimgCarAirBlowAmin = null;
    public AnimationDrawable mAnimCarDrawable = null;
    public AnimationDrawable mAnimAirBlowDrawable = null;
    public int iCarAirDuration = 0;
    public boolean bAccAnimStatus = true;
    protected Handler mHandler = new Handler() { // from class: com.szchoiceway.canbus.jly.sevice.BaseCanService.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 508) {
                removeMessages(508);
                Message messageObtainMessage = obtainMessage();
                if (messageObtainMessage.arg2 == 1) {
                    BaseCanService.this.sendBuickCarKey(msg.arg1, (byte) 2);
                } else {
                    BaseCanService.this.sendBuickAirkey(msg.arg1, (byte) 2);
                }
                messageObtainMessage.what = 508;
                messageObtainMessage.arg1 = msg.arg1;
                messageObtainMessage.arg2 = msg.arg2;
                sendMessageDelayed(messageObtainMessage, 200L);
                return;
            }
            if (i == BaseCanService.WHAT_HIDE_AIR_WND) {
                Log.i(BaseCanService.TAG, "Hide Air Wnd");
                return;
            }
            if (i == 4096) {
                BaseCanService.this.whatRefreshAirEvt((byte[]) msg.obj);
                return;
            }
            if (i == 4097) {
                Log.i(BaseCanService.TAG, "WHAT_AUTO_EXIT");
                BaseCanService.this.hideCarAirWnd();
                return;
            }
            if (i == BaseCanService.WHAT_CAN_CAR_CONSOLE_EVT) {
                BaseCanService.this.OnStartActivity();
                return;
            }
            if (i == 4152) {
                if (BaseCanService.this.mCarType == 60 || BaseCanService.this.mCarType == 76 || BaseCanService.this.mCarType == 77) {
                    return;
                }
                if (BaseCanService.this.mAirSupplierID == 4 || BaseCanService.this.mAirSupplierID == 12) {
                    BaseCanService.this.sendXPSysRTCTimerToCan();
                    return;
                } else {
                    BaseCanService.this.sendSysRTCTimerToCan();
                    BaseCanService.this.sendSysRTCTimerToCanRZC();
                    return;
                }
            }
            if (i == BaseCanService.HANDLER_RADAR_DATA) {
                Log.i(BaseCanService.TAG, "HANDLER_RADAR_DATA");
                if (BaseCanService.this.mPlugInRadar != null) {
                    BaseCanService.this.mPlugInRadar.setRadarData((byte[]) msg.obj);
                }
                removeMessages(BaseCanService.HANDLER_DELAY_CLOSED_RADAR_EVENT);
                return;
            }
            if (i != BaseCanService.HANDLER_DELAY_CLOSED_RADAR_EVENT) {
                switch (i) {
                    case 4099:
                        removeMessages(4097);
                        sendEmptyMessageDelayed(4097, 12000L);
                        BaseCanService.this.showCarAirWnd();
                        break;
                    case 4100:
                        BaseCanService.this.checkTopActivtyChange();
                        break;
                    case 4101:
                        if (BaseCanService.this.mAirSupplierID == 12) {
                            byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 2, 49, 0};
                            Locale locale = Locale.getDefault();
                            String language = locale.getLanguage();
                            String lowerCase = locale.getCountry().toLowerCase();
                            Log.i(BaseCanService.TAG, "language = " + language);
                            if ("zh".equals(language)) {
                                if ("cn".equals(lowerCase)) {
                                    bArr[3] = 0;
                                } else if ("tw".equals(lowerCase)) {
                                    bArr[3] = 22;
                                }
                            } else if ("en".equals(language)) {
                                bArr[3] = 1;
                            } else if ("pt".equals(language)) {
                                bArr[3] = 7;
                            } else if ("fr".equals(language)) {
                                bArr[3] = 3;
                            } else if ("de".equals(language)) {
                                bArr[3] = 2;
                            } else if ("ru".equals(language)) {
                                bArr[3] = 9;
                            } else if ("tr".equals(language)) {
                                bArr[3] = 8;
                            } else if ("ko".equals(language)) {
                                bArr[3] = 20;
                            } else if ("es".equals(language)) {
                                bArr[3] = 4;
                            } else if ("ja".equals(language)) {
                                bArr[3] = 21;
                            } else if ("fa".equals(language)) {
                                bArr[3] = 15;
                            } else if ("it".equals(language)) {
                                bArr[3] = 5;
                            } else {
                                bArr[3] = 1;
                            }
                            BaseCanService.this.SendCmdLstToCanbus(bArr);
                        }
                        break;
                    default:
                        switch (i) {
                            case 4146:
                                BaseCanService.this.whatCanDoorEvt();
                                break;
                            case BaseCanService.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                                BaseCanService.this.canSystemTimeEvt();
                                break;
                            case BaseCanService.WHAT_SEND_CAN_BT_STATUS_EVT /* 4148 */:
                                BaseCanService.this.SendPhoneInfo();
                                BaseCanService.this.mHandler.removeMessages(BaseCanService.WHAT_SEND_CAN_BT_STATUS_EVT);
                                BaseCanService.this.mHandler.sendEmptyMessageDelayed(BaseCanService.WHAT_SEND_CAN_BT_STATUS_EVT, 2000L);
                                break;
                            case BaseCanService.WHAT_SEND_CAN_MAIL_VOL_EVT /* 4149 */:
                                BaseCanService.this.SendPhoneInfo();
                                BaseCanService.this.mHandler.removeMessages(BaseCanService.WHAT_SEND_CAN_MAIL_VOL_EVT);
                                BaseCanService.this.mHandler.sendEmptyMessageDelayed(BaseCanService.WHAT_SEND_CAN_MAIL_VOL_EVT, 2000L);
                                break;
                            default:
                                switch (i) {
                                    case BaseCanService.MSG_REFRESH_COMPASS /* 4167 */:
                                        BaseCanService.this.onGPSInformChange(((Double) msg.obj).doubleValue());
                                        break;
                                    case BaseCanService.MSG_START_ANIM_CAR_EVENT /* 4168 */:
                                        if (BaseCanService.this.mAnimCarDrawable != null && !BaseCanService.this.mAnimCarDrawable.isRunning() && BaseCanService.this.bAccAnimStatus) {
                                            BaseCanService.this.bAccAnimStatus = false;
                                            BaseCanService.this.mAnimCarDrawable.start();
                                            BaseCanService baseCanService = BaseCanService.this;
                                            baseCanService.setAirWindModeAnimStart(baseCanService.iCarAirDuration);
                                            break;
                                        }
                                        break;
                                    case BaseCanService.MSG_START_ANIM_EVENT /* 4169 */:
                                        Log.i(BaseCanService.TAG, "handleMessagesegegegggge: " + (BaseCanService.this.mAnimCarDrawable == null));
                                        if (BaseCanService.this.mAnimCarDrawable != null && BaseCanService.this.mAnimCarDrawable.isRunning()) {
                                            BaseCanService.this.mAnimCarDrawable.stop();
                                        }
                                        if (BaseCanService.this.mCarAirState.bFunDirectLevel || BaseCanService.this.mCarAirState.bFunDirectHead || BaseCanService.this.mCarAirState.bFunDirectFoot || BaseCanService.this.mCarAirState.bFunDirectLevel_Right || BaseCanService.this.mCarAirState.bFunDirectHead_Right || BaseCanService.this.mCarAirState.bFunDirectFoot_Right) {
                                            if (BaseCanService.this.mimgCarAirBlowAmin != null) {
                                                BaseCanService.this.mimgCarAirBlowAmin.setVisibility(0);
                                            }
                                            if (BaseCanService.this.mAnimAirBlowDrawable != null && !BaseCanService.this.mAnimAirBlowDrawable.isRunning()) {
                                                BaseCanService.this.mAnimAirBlowDrawable.start();
                                                Log.i(BaseCanService.TAG, "handleMessagesegegegggge: ");
                                            }
                                            if (BaseCanService.this.mSvgaCarAirBlow != null) {
                                                BaseCanService.this.mSvgaCarAirBlow.setVisibility(0);
                                            }
                                            BaseCanService.this.controlAni(true);
                                        } else {
                                            if (BaseCanService.this.mimgCarAirBlowAmin != null) {
                                                BaseCanService.this.mimgCarAirBlowAmin.setVisibility(8);
                                            }
                                            if (BaseCanService.this.mSvgaCarAirBlow != null) {
                                                BaseCanService.this.mSvgaCarAirBlow.setVisibility(8);
                                            }
                                            BaseCanService.this.controlAni(false);
                                        }
                                        removeMessages(4170);
                                        sendEmptyMessageDelayed(4170, 3000L);
                                        break;
                                    case 4170:
                                        if (BaseCanService.this.mAnimAirBlowDrawable != null && BaseCanService.this.mAnimAirBlowDrawable.isRunning()) {
                                            BaseCanService.this.mAnimAirBlowDrawable.stop();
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
            removeMessages(BaseCanService.HANDLER_DELAY_CLOSED_RADAR_EVENT);
            if (BaseCanService.this.mPlugInRadar != null) {
                BaseCanService.this.mPlugInRadar.hideRadarWnd();
            }
            Log.i(BaseCanService.TAG, " HANDLER_DELAY_CLOSED_RADAR_EVENT");
        }
    };

    public static int BIT_OFF(int val, int pos) {
        return val & (~(1 << pos));
    }

    public static int BIT_ON(int val, int pos) {
        return val | (1 << pos);
    }

    public void OnHandleCanAirCmd(byte[] bydata) {
    }

    public void OnRefreshCanAirInfo() {
    }

    protected void initCarAirWnd() {
    }

    protected void onBroCastReceiver(String action, Intent intent) {
    }

    protected boolean onCanAllReceive(byte[] bydata) {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    protected boolean onCustomClick(View v) {
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return false;
    }

    public int read_bit(int Data, int pos) {
        int i = 1 << pos;
        return (Data & i) == i ? 1 : 0;
    }

    protected void showCarAirWnd() {
    }

    protected void updateCarAirWnd() {
    }

    protected void whatRefreshAirEvt(byte[] bytes) {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        mApp = (CanApp) getApplication();
        SysProviderOpt provider = ((CanApp) getApplication()).getProvider();
        this.mProvider = provider;
        this.mCarType = 0;
        this.mCustomerType = 0;
        this.mCustomerType = provider.getRecordInteger("Sys_CustomerType", 0);
        this.mAirSupplierID = 0;
        this.mAirSupplierID = this.mProvider.getRecordInteger("Sys_camry_air_Supplier_id", 0);
        this.bYouTaiCar = this.mProvider.getRecordBoolean("Sys_YouTai_Car_Set", this.bYouTaiCar);
        this.mCarType = this.mProvider.getRecordInteger("Sys_CarType", this.mCarType);
        this.mLogoType = this.mProvider.getRecordInteger("Sys_LogoType", this.mLogoType);
        this.mbTmpUnitC = this.mProvider.getRecordBoolean("Sys_Tmp_Unit_set", this.mbTmpUnitC);
        this.mChangeAirButtonOrder = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_CHANGE_AIR_BUTTON_ORDER_KEY, this.mChangeAirButtonOrder);
        this.mSystemTitleHeight = this.mProvider.getRecordInteger("Sys_TitleHeight", this.mSystemTitleHeight);
        this.mTudaCarType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_TUDA_CARTYPE_KEY, this.mTudaCarType);
        this.mUINumber = this.mProvider.getRecordInteger("Sys_UINumber", 0);
        if (this.mSystemTitleHeight == 160) {
            this.mRetractPos = 0;
        }
        initRadarData();
        this.mPlugInRadar = new PlugInRadar(this);
        this.mCarAirClickWithVoice = new CarAirClickWithVoice(this);
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        initGPS();
        int recordInteger = this.mProvider.getRecordInteger("Sys_TitleHeight", this.mSystemTitleHeight);
        this.mSystemTitleHeight = recordInteger;
        if (recordInteger == 160) {
            this.mRetractPos = 0;
        }
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_BT_STATUS_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4152, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4101, 1000L);
        Log.i(TAG, "***onCreate****");
    }

    public void initGPS() {
        GPSMonitors gPSMonitors = new GPSMonitors();
        this.mGPSMonitor = gPSMonitors;
        if (gPSMonitors != null) {
            gPSMonitors.GPSMonitor(this);
        }
    }

    protected void initRadarData() {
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
    }

    public static byte[] stringToUnicode0(String s) {
        byte[] bArr = new byte[s.length() * 2];
        for (int i = 0; i < s.length(); i++) {
            char cCharAt = s.charAt(i);
            int i2 = i * 2;
            bArr[i2] = (byte) (cCharAt & 255);
            bArr[i2 + 1] = (byte) ((cCharAt >> '\b') & 255);
        }
        return bArr;
    }

    public static byte[] ChartoASCII(String s) {
        char[] charArray = s.toCharArray();
        byte[] bArr = new byte[s.length()];
        for (int i = 0; i < charArray.length; i++) {
            bArr[i] = (byte) charArray[i];
        }
        return bArr;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.i(TAG, "onStartCommand");
        return 1;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        CarAirClickWithVoice carAirClickWithVoice = this.mCarAirClickWithVoice;
        if (carAirClickWithVoice != null) {
            carAirClickWithVoice.unregisterReceiver();
        }
        unregisterReceiver();
        Log.i(TAG, "onDestroy");
    }

    public static void sendBroadcastCanKeyExtra(Context context, String action, int iExtraData) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra("com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA", iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void sendBroadcastCanDataExtra(Context context, String action, String extra, int iExtraData) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra(extra, iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendMessage(int iMessage, boolean bDelay, long iDelayTime) {
        if (bDelay) {
            this.mHandler.sendEmptyMessageDelayed(iMessage, iDelayTime);
        } else {
            this.mHandler.sendEmptyMessage(iMessage);
        }
    }

    public void SendModeInfo(int iMode) {
        SendMediaInfo(iMode);
        SendRadioInfo(iMode);
    }

    public void SendRadioInfo(int iMode) {
        CanApp canApp = mApp;
        if (canApp == null || canApp.getEvtService() == null || iMode != 1) {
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
            return;
        }
        if (iMode == 1) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 1, 1, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 10) {
            byte[] bArr = {-64, 8, 8, -64, 0, 0, 0, 0, 0, 0};
            int i = this.mAirSupplierID;
            if (i == 4 || i == 12) {
                bArr[3] = -1;
            }
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (iMode == 11) {
            byte[] bArr2 = {-64, 8, 8, -64, 0, 0, 0, 0, 0, 0};
            int i2 = this.mAirSupplierID;
            if (i2 == 4 || i2 == 12) {
                bArr2[3] = -1;
            }
            SendCmdLstToCanbus(bArr2);
            return;
        }
        if (iMode == 6) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 5, 64, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 7) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 11, 48, 0, 0, 0, 0, 0, 0});
        } else if (iMode == 9) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 3, 34, 0, 0, 0, 0, 0, 0});
        } else {
            SendCmdLstToCanbus(new byte[]{-64, 8, 7, 48, 0, 0, 0, 0, 0, 0});
        }
    }

    public void SendVolInfo() {
        byte mainVolval;
        byte[] bArr = {-60, 1, 0};
        boolean zIsMuteOn = false;
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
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
        CanApp canApp = mApp;
        int i = 0;
        if (canApp != null && canApp.getEvtService() != null) {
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

    protected void hideCarAirWnd() {
        View view;
        if (this.mIsCarAirShow) {
            this.mHandler.removeMessages(4100);
            this.mHandler.removeMessages(4097);
            WindowManager windowManager = this.wm;
            if (windowManager != null && (view = this.mCarAirView) != null) {
                windowManager.removeView(view);
            }
            this.mIsCarAirShow = false;
            EventUtils.sendShowCarAirWndBroadcast(getApplicationContext(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkTopActivtyChange() {
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) getApplicationContext().getSystemService("activity")).getRunningTasks(1);
        String className = (runningTasks == null || runningTasks.size() <= 0) ? "" : runningTasks.get(0).topActivity.getClassName();
        if (!this.mTopActClassName.equals(className)) {
            if (className.startsWith("com.szchoiceway") || className.startsWith("com.choiceway")) {
                this.mTopActClassName = className;
            } else {
                hideCarAirWnd();
            }
        }
        this.mHandler.sendEmptyMessageDelayed(4100, 400L);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        AddRegisterAction(intentFilter);
        registerReceiver(this.mModel, intentFilter);
    }

    protected void AddRegisterAction(IntentFilter intent) {
        intent.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intent.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intent.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        intent.addAction(EventUtils.MCU_MSG_MUTE_STATE);
        intent.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intent.addAction(EventUtils.MCU_MSG_CAN_ALL_INFO);
        intent.addAction(EventUtils.MCU_CAR_AIR_INFO);
        intent.addAction(EventUtils.MCU_CAR_CANBUS_AIR_INFO);
        intent.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intent.addAction(EventUtils.WND_IN_TOP_EVENT);
        intent.addAction("android.intent.action.LOCALE_CHANGED");
        intent.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intent.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intent.addAction("com.szchoiceway.eventservice.navmode");
        intent.addAction(EventUtils.ACTION_AIR_VOICE_CTRL);
        intent.addAction(EventUtils.MCU_KEY_INFOR_ACTION);
        intent.addAction(EventUtils.CAN_CAR_CONSOLE_EVT);
        intent.addAction(EventUtils.ACTION_ACC_SLEEP_STATUS_EVT);
        intent.addAction("android.intent.action.TIME_TICK");
        intent.addAction("android.intent.action.TIME_SET");
    }

    public void unregisterReceiver() {
        unregisterReceiver(this.mModel);
    }

    protected void startReceiveThread() {
        this.mbExitRecThread = false;
    }

    public void stopReceiveThread() {
        this.mbExitRecThread = true;
    }

    void sendVWAirKey(int key) {
        sendXFYRichanAirKey(key);
    }

    public void sendXFYRichanAirKey(int key) {
        if (this.mIsXFYCanBox) {
            byte[] bArr = new byte[6];
            bArr[0] = 51;
            bArr[1] = 4;
            bArr[2] = (byte) (key & 255);
            bArr[3] = (byte) (mVWAirkeyState ? 34 : 204);
            bArr[4] = 0;
            bArr[5] = 0;
            SendCmdLstToCanbus(bArr);
            mVWAirkeyState = !mVWAirkeyState;
            return;
        }
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_PANNEL_TYPE_KEY, 1);
        byte[] bArr2 = new byte[7];
        bArr2[0] = 51;
        bArr2[1] = 5;
        bArr2[2] = (byte) (key & 255);
        boolean z = mVWAirkeyState;
        bArr2[3] = (byte) (z ? 34 : 204);
        bArr2[4] = 0;
        if (recordInteger != 0 && recordInteger == 2) {
            bArr2[5] = 1;
        } else {
            bArr2[5] = 1;
        }
        bArr2[6] = -86;
        mVWAirkeyState = !z;
        SendCmdLstToAirCanbus(bArr2);
        SystemClock.sleep(50L);
        SendCmdLstToAirCanbus(bArr2);
        SystemClock.sleep(50L);
        SendCmdLstToAirCanbus(bArr2);
    }

    public static String strToUnicode(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            sb.append("\\u" + Integer.toHexString(str.charAt(i)));
        }
        return sb.toString();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (view.getId() == R.id.vwTouchHook) {
            this.mHandler.removeMessages(4097);
            if (mApp.getVerticalToHorizontal()) {
                this.mHandler.sendEmptyMessageDelayed(4097, 6000L);
            } else {
                this.mHandler.sendEmptyMessageDelayed(4097, 12000L);
            }
        }
        return false;
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action != null) {
                if (action.equals(EventUtils.MCU_MSG_CAN_ALL_INFO)) {
                    byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                    Log.i(BaseCanService.TAG, "bydata***: " + EventUtils.bytesToHexString(byteArrayExtra));
                    if (BaseCanService.this.mCustomerType == 58 && BaseCanService.this.onCanAllReceive(byteArrayExtra)) {
                        return;
                    }
                    BaseCanService.this.bufArray.put(byteArrayExtra, 1, byteArrayExtra.length - 2);
                    BaseCanService.this.bufArray.flip();
                    byte b = -1;
                    int iPosition = 0;
                    char c = 0;
                    int iPosition2 = 0;
                    while (BaseCanService.this.bufArray.hasRemaining()) {
                        byte b2 = BaseCanService.this.bufArray.get();
                        if (c == 0 && b2 == 46) {
                            iPosition2 = BaseCanService.this.bufArray.position();
                        } else if (c == 1 && b2 == 46) {
                            iPosition2 = BaseCanService.this.bufArray.position();
                        } else if (c == 1 && b2 != 46) {
                            c = 2;
                        } else if (c == 2) {
                            c = 3;
                            b = b2;
                        } else if (b >= 0 && c == 3 && BaseCanService.this.bufArray.position() == iPosition2 + b + 3) {
                            iPosition = BaseCanService.this.bufArray.position();
                            int iLimit = BaseCanService.this.bufArray.limit();
                            BaseCanService.this.bufArray.position(iPosition2 - 1);
                            BaseCanService.this.bufArray.limit(iPosition);
                            int iRemaining = BaseCanService.this.bufArray.remaining();
                            byte[] bArr = new byte[iRemaining];
                            BaseCanService.this.bufArray.get(bArr, 0, iRemaining);
                            parseCmdEvt(bArr);
                            BaseCanService.this.bufArray.position(iPosition);
                            BaseCanService.this.bufArray.limit(iLimit);
                            b = -1;
                            iPosition2 = iPosition;
                            c = 0;
                        }
                        c = 1;
                    }
                    BaseCanService.this.bufArray.position(iPosition);
                    BaseCanService.this.bufArray.compact();
                    BaseCanService.this.mbExitRecThread = true;
                    if (BaseCanService.this.bufArray.remaining() < 256) {
                        BaseCanService.this.bufArray.clear();
                        return;
                    }
                    return;
                }
                if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                    BaseCanService.this.SendRadioInfo(1);
                    return;
                }
                if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                    BaseCanService.this.SendMediaInform();
                    return;
                }
                if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                    BaseCanService.this.SendVolInfo();
                    return;
                }
                if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                    try {
                        if (BaseCanService.mApp == null || BaseCanService.mApp.getEvtService() == null) {
                            return;
                        }
                        int validMode = BaseCanService.mApp.getEvtService().getValidMode();
                        Log.i(BaseCanService.TAG, "****iValidMode**** == " + validMode);
                        BaseCanService.this.SendModeInfo(validMode);
                        return;
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                if (action.equals(EventUtils.MCU_CAR_AIR_INFO)) {
                    return;
                }
                if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                    if (byteArrayExtra2 != null) {
                        Log.i(BaseCanService.TAG, "onReceive :" + EventUtils.bytesToHexString(byteArrayExtra2));
                        BaseCanService.this.mHandler.sendMessage(BaseCanService.this.mHandler.obtainMessage(4096, byteArrayExtra2));
                        return;
                    }
                    return;
                }
                if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                    return;
                }
                if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                    Log.i(BaseCanService.TAG, "onReceive WHAT_SHOW_WND");
                    BaseCanService.this.mHandler.sendEmptyMessage(4099);
                    return;
                }
                if (action.equals(EventUtils.WND_IN_TOP_EVENT) || action.equals("com.szchoiceway.eventservice.navmode")) {
                    BaseCanService.this.mHandler.removeMessages(4097);
                    BaseCanService.this.mHandler.sendEmptyMessageDelayed(4097, 12000L);
                    BaseCanService.this.updateCarAirWnd();
                    return;
                }
                if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                    BaseCanService.this.mHandler.sendEmptyMessage(4101);
                    return;
                }
                if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                    BaseCanService.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                    BaseCanService.this.mHandler.sendEmptyMessage(4102);
                    if (BaseCanService.this.mBTConnectOldState != BaseCanService.this.mBTConnectState) {
                        BaseCanService baseCanService = BaseCanService.this;
                        baseCanService.mBTConnectOldState = baseCanService.mBTConnectState;
                        BaseCanService baseCanService2 = BaseCanService.this;
                        baseCanService2.onBTStateChange(baseCanService2.mBTConnectState);
                        return;
                    }
                    return;
                }
                if (action.equals(EventUtils.ACTION_AIR_VOICE_CTRL)) {
                    Log.i("AirSrvModule", "ACTION_AIR_VOICE_CTRL strVoiceKeyWord = " + intent.getStringExtra(EventUtils.EXTRA_AIR_VOICE) + " fVoiceParam = " + intent.getFloatExtra(EventUtils.EXTRA_AIR_VOICE_PARAM, 0.0f));
                    return;
                }
                if (action.equals(EventUtils.MCU_KEY_INFOR_ACTION)) {
                    if (Build.VERSION.SDK_INT >= 25) {
                        int intExtra = intent.getIntExtra(EventUtils.MCU_KEY_VALUE, 0);
                        byte[] bArr2 = {114, 0, 0};
                        bArr2[1] = (byte) intExtra;
                        BaseCanService.this.OnHandleCanMcuKeyCmd(bArr2);
                        return;
                    }
                    BaseCanService.this.OnHandleCanMcuKeyCmd(intent.getByteArrayExtra(EventUtils.MCU_KEY_VALUE));
                    return;
                }
                if (action.equals(EventUtils.CAN_CAR_CONSOLE_EVT)) {
                    Log.i(BaseCanService.TAG, EventUtils.CAN_CAR_CONSOLE_EVT);
                    BaseCanService.this.mHandler.removeMessages(BaseCanService.WHAT_CAN_CAR_CONSOLE_EVT);
                    BaseCanService.this.mHandler.sendEmptyMessage(BaseCanService.WHAT_CAN_CAR_CONSOLE_EVT);
                    return;
                }
                if (action.equals(EventUtils.ACTION_ACC_SLEEP_STATUS_EVT)) {
                    int intExtra2 = intent.getIntExtra("ACC_Status", 0);
                    Log.i(BaseCanService.TAG, "iAccSleepStatus = " + intExtra2);
                    if (intExtra2 == 1) {
                        boolean unused = BaseCanService.bFirstPowerOn = true;
                        BaseCanService.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                        BaseCanService.this.mHandler.removeMessages(BaseCanService.WHAT_SEND_CAN_SYS_TIME_EVT);
                        BaseCanService.this.mHandler.sendEmptyMessageDelayed(BaseCanService.WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
                        return;
                    }
                    BaseCanService.mbyDoorData = (byte) 0;
                    BaseCanService.this.SendCmdLstToCanbus(new byte[]{-120, 5, 0, 0, 0, 0, 0});
                    return;
                }
                if (action.equals("android.intent.action.TIME_TICK")) {
                    Log.i(BaseCanService.TAG, "onReceive Intent.ACTION_TIME_TICK");
                    BaseCanService.this.mHandler.sendEmptyMessage(4152);
                } else if (action.equals("android.intent.action.TIME_SET")) {
                    Log.i(BaseCanService.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
                    BaseCanService.this.mHandler.sendEmptyMessage(4152);
                } else {
                    BaseCanService.this.onBroCastReceiver(action, intent);
                }
            }
        }

        public void parseCmdEvt(byte[] bybuf) {
            if (!BaseCanService.this.checkSum(bybuf)) {
                Log.i(BaseCanService.TAG, "check sum =error:: " + EventUtils.bytesToHexString(bybuf));
            } else {
                BaseCanService.this.sendProcessHandler(bybuf);
            }
        }
    }

    protected void onGPSInformChange(double gpsBear) {
        Log.e(TAG, "=====Gpsbear===" + gpsBear);
        if (this.GpsbearOld != gpsBear) {
            this.GpsbearOld = gpsBear;
            byte[] bArr = {-48, 1, 1};
            if (gpsBear == 0.0d || gpsBear == 360.0d) {
                bArr[2] = 1;
            } else if (gpsBear > 0.0d && gpsBear < 90.0d) {
                bArr[2] = 8;
            } else if (gpsBear == 90.0d) {
                bArr[2] = 7;
            } else if (gpsBear > 90.0d && gpsBear < 180.0d) {
                bArr[2] = 6;
            } else if (gpsBear == 180.0d) {
                bArr[2] = 5;
            } else if (gpsBear > 180.0d && gpsBear < 270.0d) {
                bArr[2] = 4;
            } else if (gpsBear == 270.0d) {
                bArr[2] = 3;
            } else if (gpsBear > 270.0d && gpsBear < 360.0d) {
                bArr[2] = 2;
            }
            SendCmdLstToCanbus(bArr);
        }
    }

    protected void onBTStateChange(int state) {
        if (this.mBTConnectState == 3) {
            try {
                CanApp canApp = mApp;
                if (canApp == null || canApp.getEvtService() == null) {
                    return;
                }
                int validMode = mApp.getEvtService().getValidMode();
                Log.i(TAG, "****mBTConnectState**** == " + this.mBTConnectState);
                Log.i(TAG, "****miValidMode**** == " + validMode);
                SendModeInfo(validMode);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean checkSum(byte[] byData) {
        if (byData != null && byData.length >= 2) {
            byte b = 0;
            for (int i = 1; i < byData.length - 1; i++) {
                b = (byte) (b + byData[i]);
            }
            if (((byte) (b ^ 255)) == byData[byData.length - 1]) {
                return true;
            }
        }
        return false;
    }

    protected void SendMediaInform() {
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            int validMode = mApp.getEvtService().getValidMode();
            if (validMode == 11 || validMode == 10) {
                int validCurTrack = mApp.getEvtService().getValidCurTrack() + 1;
                int validTotTrack = mApp.getEvtService().getValidTotTrack();
                int secFromPosition = getSecFromPosition(mApp.getEvtService().getValidCurTime());
                int minFromPosition = getMinFromPosition(mApp.getEvtService().getValidCurTime());
                byte[] bArr = {-64, 8, 8, 19, 0, 0, 0, 0, 0, 0};
                int i = this.mAirSupplierID;
                if (i == 4 || i == 12) {
                    bArr[3] = -1;
                }
                bArr[4] = (byte) (validCurTrack & 255);
                bArr[5] = (byte) ((validCurTrack >> 8) & 255);
                bArr[6] = (byte) (validTotTrack & 255);
                bArr[7] = (byte) ((validTotTrack >> 8) & 255);
                bArr[8] = (byte) minFromPosition;
                bArr[9] = (byte) secFromPosition;
                SendCmdLstToCanbus(bArr);
                int i2 = this.mAirSupplierID;
                if (i2 == 4 || i2 == 12) {
                    String validModeTitleAllInfor = mApp.getEvtService().getValidModeTitleAllInfor();
                    if (validMode == 7) {
                        validModeTitleAllInfor = "BTMusic";
                    }
                    String str = EnvironmentCompat.MEDIA_UNKNOWN;
                    if (validModeTitleAllInfor == null) {
                        validModeTitleAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                    }
                    this.strTitleInfoOld = validModeTitleAllInfor;
                    if (validModeTitleAllInfor.length() > 0 && validModeTitleAllInfor.length() <= 14) {
                        validModeTitleAllInfor.length();
                    } else if (validModeTitleAllInfor.length() > 14) {
                        validModeTitleAllInfor = validModeTitleAllInfor.substring(0, 12) + "..";
                        validModeTitleAllInfor.length();
                    } else {
                        validModeTitleAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                    }
                    int length = stringToUnicode0(validModeTitleAllInfor).length;
                    byte[] bArr2 = new byte[length + 3];
                    bArr2[0] = 112;
                    bArr2[1] = (byte) (length + 1);
                    bArr2[2] = 17;
                    ArrayCopyUtil.arraycopy(stringToUnicode0(validModeTitleAllInfor), 0, bArr2, 3, length);
                    SendCmdLstToCanbus(bArr2);
                    String validModeAblumAllInfor = mApp.getEvtService().getValidModeAblumAllInfor();
                    if (validModeAblumAllInfor == null) {
                        validModeAblumAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                    }
                    this.strAblumInfoOld = validModeAblumAllInfor;
                    if (validModeAblumAllInfor.length() > 0 && validModeAblumAllInfor.length() <= 14) {
                        str = validModeAblumAllInfor;
                    } else if (validModeAblumAllInfor.length() > 14) {
                        str = validModeAblumAllInfor.substring(0, 12) + "..";
                    }
                    int length2 = stringToUnicode0(str).length;
                    byte[] bArr3 = new byte[length2 + 3];
                    bArr3[0] = 113;
                    bArr3[1] = (byte) (length2 + 1);
                    bArr3[2] = 17;
                    ArrayCopyUtil.arraycopy(stringToUnicode0(str), 0, bArr3, 3, length2);
                    SendCmdLstToCanbus(bArr3);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    protected void sendProcessHandler(byte[] bybuf) {
        try {
            Handler handler = this.mProcessHandler;
            if (handler != null) {
                this.mProcessHandler.sendMessage(handler.obtainMessage(bybuf[1], bybuf));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.jly.sevice.BaseCanService.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    BaseCanService.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.jly.sevice.BaseCanService.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                BaseCanService.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            BaseCanService.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(BaseCanService.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -108) {
                                if (BaseCanService.this.mAirSupplierID == 4 || BaseCanService.this.mAirSupplierID == 12) {
                                    BaseCanService.this.OnHandleCanAutoParkingInfoCmd(bydata);
                                    return;
                                }
                                return;
                            }
                            if (b == -107) {
                                if (BaseCanService.this.mAirSupplierID == 4 || BaseCanService.this.mAirSupplierID == 12) {
                                    BaseCanService.this.OnHandleCanXPGlonassCmd(bydata);
                                    return;
                                }
                                return;
                            }
                            if (b == -48) {
                                if (BaseCanService.this.mAirSupplierID == 4 || BaseCanService.this.mAirSupplierID == 12) {
                                    BaseCanService.this.OnHandleCanXPConsoleCmd(bydata);
                                    return;
                                }
                                return;
                            }
                            if (b == 3) {
                                BaseCanService.this.OnHandleCanRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 65) {
                                BaseCanService.this.OnHandleCanCrownCarbodyInforCmd(bydata);
                                return;
                            }
                            if (b == 106) {
                                BaseCanService.this.OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 117) {
                                BaseCanService.this.OnHandCarDriveModeCmd(bydata);
                                return;
                            }
                            if (b == 127) {
                                BaseCanService.this.OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 29) {
                                BaseCanService.this.OnHandleCanFrontRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 30) {
                                BaseCanService.this.OnHandleCanBackRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 47) {
                                if (BaseCanService.this.mAirSupplierID == 4 || BaseCanService.this.mAirSupplierID == 12) {
                                    BaseCanService.this.OnHandleCanXPWheelKeyCmd(bydata);
                                    return;
                                }
                                return;
                            }
                            if (b == 48) {
                                BaseCanService.this.OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 103) {
                                BaseCanService.this.OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b != 104) {
                                switch (b) {
                                    case 32:
                                        BaseCanService.this.OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        BaseCanService.this.OnHandleCanAirCmd(bydata);
                                        break;
                                    case 34:
                                        BaseCanService.this.OnHandleCanXPBackRadarInfoCmd(bydata);
                                        break;
                                    case 35:
                                        BaseCanService.this.OnHandleCanXPFrontRadarInfoCmd(bydata);
                                        break;
                                    case 36:
                                        BaseCanService.this.OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                    case 37:
                                        BaseCanService.this.OnHandleCanTurnLightCmd_0x25(bydata);
                                        break;
                                    case 38:
                                        if (BaseCanService.this.mAirSupplierID == 10) {
                                            BaseCanService.this.OnHandleCanWheelTrackCmdCyt(bydata);
                                        } else {
                                            BaseCanService.this.OnHandleCanPressureInforCmd(bydata);
                                        }
                                        break;
                                    case 39:
                                        BaseCanService.this.OnHandleCanEngineCoolantTempInforCmd(bydata);
                                        break;
                                    case 40:
                                        if (BaseCanService.this.mAirSupplierID == 4 || BaseCanService.this.mAirSupplierID == 12) {
                                            BaseCanService.this.OnHandleCanBasicStatusCmd(bydata);
                                        } else {
                                            BaseCanService.this.OnHandleCanOutsideTempInforCmd(bydata);
                                        }
                                        break;
                                    case 41:
                                        if (BaseCanService.this.mAirSupplierID == 4 || BaseCanService.this.mAirSupplierID == 12) {
                                            BaseCanService.this.OnHandleCanXPWheelTrackCmd(bydata);
                                        } else {
                                            BaseCanService.this.OnHandleCanWheelTrackCmd(bydata);
                                        }
                                        break;
                                    default:
                                        switch (b) {
                                            case 112:
                                                BaseCanService.this.OnHandleCanTPMSInfoCmd(bydata);
                                                break;
                                            case 113:
                                                BaseCanService.this.OnHandleCanFuelInfoCmd(bydata);
                                                break;
                                            case 114:
                                                BaseCanService.this.OnHandInstantFuelConsumptionCmd(bydata);
                                                break;
                                            case 115:
                                                BaseCanService.this.OnHand360LookAroundCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            BaseCanService.this.OnHandleCanEngineSpeedCmd(bydata);
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    public void OnHandCarDriveModeCmd(byte[] bydata) {
        Log.i(TAG, "OnHandCarDriveModeCmd: " + EventUtils.bytesToHexString(bydata));
        Intent intent = new Intent(EventUtils.ACTION_TULE_DRIVEMODE_EVT);
        intent.putExtra(EventUtils.ACTION_TULE_DRIVEMODE_DATA, bydata[3] & 255);
        sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHand360LookAroundCmd(byte[] bydata) {
        Log.i(TAG, "OnHand360LookAroundCmd: " + EventUtils.bytesToHexString(bydata));
        m_stBasicInfo.bActivate360 = (bydata[3] & 128) > 0;
        m_stBasicInfo.bForbid360 = (bydata[3] & 64) > 0;
        Intent intent = new Intent(EventUtils.ZXW_ACTION_TULE_360_EVT);
        intent.putExtra(EventUtils.ZXW_ACTION_TULE_360_EVT_DATA, bydata);
        sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandInstantFuelConsumptionCmd(byte[] bydata) {
        Log.i(TAG, "OnHandInstantFuelConsumptionCmd: " + EventUtils.bytesToHexString(bydata));
        int i = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[3] & 255);
        if (i == 0 || i == 65535) {
            m_stBasicInfo.sInstantaneousFuel = "----";
        } else {
            m_stBasicInfo.sInstantaneousFuel = String.format(Locale.US, "%.1f", Float.valueOf(i * 0.1f));
        }
        if ((bydata[5] & 1) > 0) {
            StringBuilder sb = new StringBuilder();
            stBasicInfo stbasicinfo = m_stBasicInfo;
            stbasicinfo.sInstantaneousFuel = sb.append(stbasicinfo.sInstantaneousFuel).append(" L/100km").toString();
        } else {
            StringBuilder sb2 = new StringBuilder();
            stBasicInfo stbasicinfo2 = m_stBasicInfo;
            stbasicinfo2.sInstantaneousFuel = sb2.append(stbasicinfo2.sInstantaneousFuel).append(" L/H").toString();
        }
        getApplicationContext().sendBroadcast(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
    }

    public void OnHandleCanTPMSInfoCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanTPMSInfoCmd: " + EventUtils.bytesToHexString(bydata));
        if ((bydata[3] & 128) > 0) {
            m_stBasicInfo.byTireStatus[0] = 3;
        }
        if ((bydata[3] & 8) > 0) {
            m_stBasicInfo.byTireStatus[0] = 1;
        }
        if ((bydata[3] & 128) == 0 && (bydata[3] & 8) == 0) {
            m_stBasicInfo.byTireStatus[0] = 0;
        }
        if ((bydata[3] & 64) > 0) {
            m_stBasicInfo.byTireStatus[1] = 3;
        }
        if ((bydata[3] & 4) > 0) {
            m_stBasicInfo.byTireStatus[1] = 1;
        }
        if ((bydata[3] & 64) == 0 && (bydata[3] & 4) == 0) {
            m_stBasicInfo.byTireStatus[1] = 0;
        }
        if ((bydata[3] & 32) > 0) {
            m_stBasicInfo.byTireStatus[2] = 3;
        }
        if ((bydata[3] & 2) > 0) {
            m_stBasicInfo.byTireStatus[2] = 1;
        }
        if ((bydata[3] & 32) == 0 && (bydata[3] & 2) == 0) {
            m_stBasicInfo.byTireStatus[2] = 0;
        }
        if ((bydata[3] & 16) > 0) {
            m_stBasicInfo.byTireStatus[3] = 3;
        }
        if ((bydata[3] & 1) > 0) {
            m_stBasicInfo.byTireStatus[3] = 1;
        }
        if ((bydata[3] & 16) == 0 && (bydata[3] & 1) == 0) {
            m_stBasicInfo.byTireStatus[3] = 0;
        }
        m_stBasicInfo.iTirePressure[0] = (bydata[4] & 255) + ((bydata[5] & 255) * 256);
        m_stBasicInfo.iTirePressure[1] = (bydata[6] & 255) + ((bydata[7] & 255) * 256);
        m_stBasicInfo.iTirePressure[2] = (bydata[8] & 255) + ((bydata[9] & 255) * 256);
        m_stBasicInfo.iTirePressure[3] = (bydata[10] & 255) + ((bydata[11] & 255) * 256);
        if ((bydata[12] & 128) == 0) {
            m_stBasicInfo.iTirePressure[0] = 65535;
        }
        if ((bydata[12] & 64) == 0) {
            m_stBasicInfo.iTirePressure[1] = 65535;
        }
        if ((bydata[12] & 32) == 0) {
            m_stBasicInfo.iTirePressure[2] = 65535;
        }
        if ((bydata[12] & 16) == 0) {
            m_stBasicInfo.iTirePressure[3] = 65535;
        }
        getApplicationContext().sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
        Intent intent = new Intent(EventUtils.ACTION_TULE_TPMS_EVT);
        intent.putExtra(EventUtils.ACTION_TULE_TPMS_STATUS_DATA, m_stBasicInfo.byTireStatus);
        intent.putExtra(EventUtils.ACTION_TULE_TPMS_VALUE_DATA, m_stBasicInfo.iTirePressure);
        sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleCanFuelInfoCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanFuelInfoCmd: " + EventUtils.bytesToHexString(bydata));
        m_stBasicInfo.iTotalDistance = (bydata[7] & 255) + ((bydata[8] & 255) * 256) + ((bydata[9] & 255) * 65536);
        m_stBasicInfo.iMileagemay = (bydata[3] & 255) + ((bydata[4] & 255) * 256);
        m_stBasicInfo.iAveragefuelconsumption = (bydata[5] & 255) + ((bydata[6] & 255) * 256);
        getApplicationContext().sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
    }

    public void OnHandleCanOutsideTempInforCmd(byte[] bydata) {
        int i;
        Log.i(TAG, "OnHandleCanOutsideTempInforCmd: " + EventUtils.bytesToHexString(bydata));
        if ((bydata[3] & 128) > 0) {
            i = ((bydata[3] & 255) - 255) - 1;
        } else {
            i = bydata[3] & 255;
        }
        Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
        intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
        sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleCanEngineCoolantTempInforCmd(byte[] bydata) {
        int i;
        Log.i(TAG, "OnHandleCanEngineCoolantTempInforCmd: " + EventUtils.bytesToHexString(bydata));
        if ((bydata[3] & 128) > 0) {
            i = ((bydata[3] & 255) - 255) - 1;
        } else {
            i = bydata[3] & 255;
        }
        m_stBasicInfo.bEngineCoolantTemp = i + "℃";
        sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
    }

    public void OnHandleCanPressureInforCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanPressureInforCmd: " + EventUtils.bytesToHexString(bydata));
        m_stBasicInfo.bPressure = (bydata[3] & 255) + "kPa";
        sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
    }

    public void OnHandleCanXPConsoleCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanXPConsoleCmd: " + EventUtils.bytesToHexString(bydata));
        byte b = bydata[3];
        if (b != 1) {
            if (b == 2) {
                if ((bydata[4] & 255) == 1) {
                    m_stBasicInfo.bDISPState = true;
                } else {
                    m_stBasicInfo.bDISPState = false;
                }
            }
        } else if ((bydata[4] & 255) == 1) {
            m_stBasicInfo.bTimeSetOk = true;
        } else {
            m_stBasicInfo.bTimeSetOk = false;
        }
        sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
    }

    public void OnHandleCanAutoParkingInfoCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanAutoParkingInfoCmd: " + EventUtils.bytesToHexString(bydata));
        Intent intent = new Intent(EventUtils.CAR_RICHAN_QIJUN19_360_EVT);
        intent.putExtra(EventUtils.CAR_RICHAN_QIJUN19_360_EVT_TRA, bydata);
        sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleCanXPGlonassCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanXPGlonassCmd: " + EventUtils.bytesToHexString(bydata));
        if ((bydata[3] & 255) == 1) {
            m_stBasicInfo.bGLONASSState = true;
        } else {
            m_stBasicInfo.bGLONASSState = false;
        }
        sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
    }

    public void OnHandleCanXPWheelTrackCmd(byte[] bydata) {
        int iBIT_ON;
        Log.i(TAG, "OnHandleCanXPWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
        int i = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        m_iWheelTrackData = i;
        int i2 = i & 32767;
        if ((i & 32768) > 0) {
            iBIT_ON = i2 / 14;
        } else {
            iBIT_ON = BIT_ON(i2 / 14, 7);
        }
        sendBroadcastCanDataExtra(getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
    }

    public void OnHandleCanXPFrontRadarInfoCmd(byte[] bydata) {
        if (bydata.length < 6) {
            return;
        }
        if (bydata[3] >= 0 && bydata[3] <= 4) {
            m_stHeadRadarInfo[0] = (byte) this.iRadarArray2[bydata[3]];
        }
        if (bydata[4] >= 0 && bydata[4] <= 4) {
            m_stHeadRadarInfo[1] = (byte) this.iRadarArray2[bydata[4]];
        }
        if (bydata[5] >= 0 && bydata[5] <= 4) {
            m_stHeadRadarInfo[2] = (byte) this.iRadarArray2[bydata[5]];
        }
        if (bydata[6] >= 0 && bydata[6] <= 4) {
            m_stHeadRadarInfo[3] = (byte) this.iRadarArray2[bydata[6]];
        }
        byte[] bArr = m_stHeadRadarInfo;
        byte[] bArr2 = m_stBackRadarInfo;
        byte[] bArr3 = {1, bArr[0], bArr[1], bArr[2], bArr[3], bArr2[0], bArr2[1], bArr2[2], bArr2[3]};
        CanApp canApp = mApp;
        if (canApp == null || canApp.getEvtService() == null) {
            return;
        }
        try {
            if (mApp.getEvtService().IsBackCarConneted()) {
                EventUtils.sendBroadcastRadar(getApplicationContext(), EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr3);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void OnHandleCanXPBackRadarInfoCmd(byte[] bydata) {
        if (bydata.length < 6) {
            return;
        }
        if (bydata[3] >= 0 && bydata[3] <= 4) {
            m_stBackRadarInfo[0] = (byte) this.iRadarArray2[bydata[3]];
        }
        if (bydata[4] >= 0 && bydata[4] <= 4) {
            m_stBackRadarInfo[1] = (byte) this.iRadarArray2[bydata[4]];
        }
        if (bydata[5] >= 0 && bydata[5] <= 4) {
            m_stBackRadarInfo[2] = (byte) this.iRadarArray2[bydata[5]];
        }
        if (bydata[6] >= 0 && bydata[6] <= 4) {
            m_stBackRadarInfo[3] = (byte) this.iRadarArray2[bydata[6]];
        }
        byte[] bArr = m_stHeadRadarInfo;
        byte[] bArr2 = m_stBackRadarInfo;
        byte[] bArr3 = {1, bArr[0], bArr[1], bArr[2], bArr[3], bArr2[0], bArr2[1], bArr2[2], bArr2[3]};
        CanApp canApp = mApp;
        if (canApp == null || canApp.getEvtService() == null) {
            return;
        }
        try {
            if (mApp.getEvtService().IsBackCarConneted()) {
                EventUtils.sendBroadcastRadar(getApplicationContext(), EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr3);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void OnHandleCanXPWheelKeyCmd(byte[] bydata) {
        CanApp canApp;
        CanApp canApp2;
        CanApp canApp3;
        CanApp canApp4;
        CanApp canApp5;
        CanApp canApp6;
        Log.i(TAG, "OnHandleCanXPWheelKeyCmd: " + EventUtils.bytesToHexString(bydata));
        if (bydata.length < 3) {
        }
        int i = bydata[3] & 255;
        switch (i) {
            case 1:
                if (-1 != i) {
                    EventUtils.startActivityIfNotRuning(mApp.getApplicationContext(), ChUIUtil.RADIO_PACKAGE_NAME, ChUIUtil.RADIO_CLASS_NAME);
                    CanApp canApp7 = mApp;
                    if (canApp7 != null) {
                        sendBroadcastCanKeyExtra(canApp7.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 31);
                    }
                }
                break;
            case 2:
            case 3:
            case 9:
            case 11:
            case 12:
            case 13:
                if (-1 != i) {
                    EventUtils.startActivityIfNotRuning(mApp.getApplicationContext(), ChUIUtil.RADIO_PACKAGE_NAME, ChUIUtil.RADIO_CLASS_NAME);
                    CanApp canApp8 = mApp;
                    if (canApp8 != null) {
                        sendBroadcastCanKeyExtra(canApp8.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 30);
                    }
                }
                break;
            case 4:
                if (-1 != i && (canApp = mApp) != null) {
                    sendBroadcastCanKeyExtra(canApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", EventUtils.CARTYPE_TOYOTA_ALPHA_HI);
                    break;
                }
                break;
            case 5:
            case 6:
            case 10:
                if (-1 != i && (canApp2 = mApp) != null) {
                    sendBroadcastCanKeyExtra(canApp2.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 242);
                    break;
                }
                break;
            case 7:
                if (-1 != i) {
                    EventUtils.startActivityIfNotRuning(mApp.getApplicationContext(), ChUIUtil.BTMUSIC_MODE_PACKAGE_NAME, ChUIUtil.BTMUSIC_MODE_CLASS_NAME);
                }
                break;
            case 8:
                if (-1 != i && (canApp3 = mApp) != null) {
                    sendBroadcastCanKeyExtra(canApp3.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 105);
                    break;
                }
                break;
            case 14:
                if (-1 != i) {
                    EventUtils.startActivityIfNotRuning(mApp.getApplicationContext(), "com.szchoiceway.navigation", "com.szchoiceway.navigation.TVActivity");
                }
                break;
            case 16:
                if (-1 != i && (canApp4 = mApp) != null) {
                    sendBroadcastCanKeyExtra(canApp4.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", EventUtils.CARTYPE_2016EXLORER_LO);
                    break;
                }
                break;
            case 17:
                if (-1 != i && (canApp5 = mApp) != null) {
                    sendBroadcastCanKeyExtra(canApp5.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 23);
                    break;
                }
                break;
            case 18:
                if (-1 != i && (canApp6 = mApp) != null) {
                    sendBroadcastCanKeyExtra(canApp6.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 22);
                    break;
                }
                break;
        }
    }

    public void OnHandleCanRadarInfoCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
        if (bydata[3] >= 0 && bydata[3] <= 4) {
            m_stHeadRadarInfo[0] = (byte) this.iRadarArray3[bydata[3]];
        }
        if (bydata[4] >= 0 && bydata[4] <= 4) {
            m_stHeadRadarInfo[1] = (byte) this.iRadarArray3[bydata[4]];
        }
        if (bydata[5] >= 0 && bydata[5] <= 4) {
            m_stHeadRadarInfo[2] = (byte) this.iRadarArray3[bydata[5]];
        }
        if (bydata[6] >= 0 && bydata[6] <= 4) {
            m_stHeadRadarInfo[3] = (byte) this.iRadarArray3[bydata[6]];
        }
        if (bydata[7] >= 0 && bydata[7] <= 4) {
            m_stBackRadarInfo[0] = (byte) this.iRadarArray3[bydata[7]];
        }
        if (bydata[8] >= 0 && bydata[8] <= 4) {
            m_stBackRadarInfo[1] = (byte) this.iRadarArray3[bydata[8]];
        }
        if (bydata[9] >= 0 && bydata[9] <= 4) {
            m_stBackRadarInfo[2] = (byte) this.iRadarArray3[bydata[9]];
        }
        if (bydata[10] >= 0 && bydata[10] <= 4) {
            m_stBackRadarInfo[3] = (byte) this.iRadarArray3[bydata[10]];
        }
        byte[] bArr = m_stHeadRadarInfo;
        byte[] bArr2 = m_stBackRadarInfo;
        byte[] bArr3 = {1, bArr[0], bArr[1], bArr[2], bArr[3], bArr2[0], bArr2[1], bArr2[2], bArr2[3]};
        CanApp canApp = mApp;
        if (canApp == null || canApp.getEvtService() == null) {
            return;
        }
        try {
            if (mApp.getEvtService().IsBackCarConneted()) {
                EventUtils.sendBroadcastRadar(getApplicationContext(), EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr3);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void OnHandleCanWheelTrackCmdCyt(byte[] bydata) {
        int iBIT_ON;
        Log.i(TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
        int i = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        m_iWheelTrackData = i;
        int i2 = i & 2047;
        if ((i & 2048) > 0) {
            Log.i(TAG, "right ===  " + i2);
            iBIT_ON = i2 / 10;
        } else {
            iBIT_ON = BIT_ON(i2 / 10, 7);
            Log.i(TAG, "==== iTrackTmp ===  " + iBIT_ON);
        }
        CanApp canApp = mApp;
        if (canApp != null) {
            sendBroadcastCanDataExtra(canApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
        }
    }

    public void OnHandleCanCrownCarbodyInforCmd(byte[] bydata) {
        byte b = (byte) (bydata[3] & 255);
        this.byEngineSpeedH = b;
        byte b2 = (byte) (bydata[4] & 255);
        this.byEngineSpeedL = b2;
        int i = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
        this.iCarSpeed = i;
        Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent.putExtra("EventUtils.CAR_CAN_DATA", new byte[]{(byte) i, b, b2});
        sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleCanKeyCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
        if (bydata[4] == 1) {
            iCAN_RECE_BUTTON_FLAG = 0;
            receive_can_key_time = 0;
            if (bydata[3] != 0) {
                iCanCar_button = bydata[3] & 255;
                Log.i(TAG, "iCanCar_button == " + iCanCar_button);
                iCAN_RECE_BUTTON_FLAG = 1;
            }
        } else if (bydata[4] == 0) {
            receive_can_key_time = 0;
            if (iCAN_RECE_BUTTON_FLAG == 1) {
                iCAN_RECE_BUTTON_FLAG = 0;
                int i = iCanCar_button;
                if (i <= 255) {
                    if (i == 1) {
                        g_byKeyVal = 18;
                    } else if (i == 2) {
                        g_byKeyVal = 19;
                    } else if (i == 3) {
                        g_byKeyVal = 2;
                    } else if (i == 4) {
                        g_byKeyVal = 3;
                    } else if (i == 5) {
                        g_byKeyVal = 23;
                    } else if (i == 6) {
                        g_byKeyVal = 17;
                    } else if (i == 7) {
                        g_byKeyVal = 16;
                    } else if (i == 8) {
                        g_byKeyVal = 116;
                    } else if (i == 16) {
                        g_byKeyVal = 22;
                    } else if (i == 18) {
                        g_byKeyVal = 116;
                    } else if (i == 9) {
                        if (this.mBTConnectState >= 4) {
                            g_byKeyVal = 23;
                        } else {
                            g_byKeyVal = 116;
                        }
                    } else if (i == 10) {
                        g_byKeyVal = 22;
                    } else if (i == 21) {
                        g_byKeyVal = 9;
                    } else if (i == 22) {
                        g_byKeyVal = 6;
                    } else if (i == 135) {
                        g_byKeyVal = 1;
                    }
                    iCanCar_button = 0;
                }
            }
        } else if (bydata[4] == 2) {
            int i2 = receive_can_key_time + 1;
            receive_can_key_time = i2;
            int i3 = iCanCar_button;
            if (i3 == 1) {
                iCAN_RECE_BUTTON_FLAG = 0;
                g_byKeyVal = 18;
            } else if (i3 == 2) {
                iCAN_RECE_BUTTON_FLAG = 0;
                g_byKeyVal = 19;
            } else if (i3 == 7 || i3 == 21) {
                if (i2 == 5) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                    SendAvmMode(1);
                } else if (i2 == 40) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                    SendAvmMode(2);
                }
            } else if (i3 == 9 || i3 == 10) {
                if (i2 == 5) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                    SendAvmMode(1);
                } else if (i2 == 40) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                    SendAvmMode(2);
                }
            } else if (i3 == 3) {
                if (i2 == 3) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                    g_byKeyVal = 7;
                }
            } else if (i3 != 4) {
                g_byKeyVal = 0;
            } else if (i2 == 3) {
                iCAN_RECE_BUTTON_FLAG = 0;
                g_byKeyVal = 8;
            }
        }
        if (iCAN_RECE_BUTTON_FLAG != 0 || g_byKeyVal == 0) {
            return;
        }
        Log.i(TAG, "Can key Num == " + g_byKeyVal);
        CanApp canApp = mApp;
        if (canApp != null) {
            sendBroadcastCanKeyExtra(canApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
        }
        g_byKeyVal = 0;
    }

    public void OnHandleCanBasicStatusCmd(byte[] bydata) {
        byte b = (byte) (bydata[3] & 252);
        mbyDoorData = b;
        int i = this.mCarType;
        if (i == 60 || i == 76 || i == 77) {
            mbyDoorData = (byte) (b & 248);
        }
        if (this.bYouTaiCar && (i == 219 || i == 188)) {
            if ((bydata[3] & 128) > 0) {
                mbyDoorData = (byte) BIT_ON(mbyDoorData, 7);
            } else {
                mbyDoorData = (byte) BIT_OFF(mbyDoorData, 7);
            }
            if ((bydata[3] & 64) > 0) {
                mbyDoorData = (byte) BIT_ON(mbyDoorData, 6);
            } else {
                mbyDoorData = (byte) BIT_OFF(mbyDoorData, 6);
            }
        } else {
            if ((bydata[3] & 128) > 0) {
                mbyDoorData = (byte) BIT_ON(mbyDoorData, 6);
            } else {
                mbyDoorData = (byte) BIT_OFF(mbyDoorData, 6);
            }
            if ((bydata[3] & 64) > 0) {
                mbyDoorData = (byte) BIT_ON(mbyDoorData, 7);
            } else {
                mbyDoorData = (byte) BIT_OFF(mbyDoorData, 7);
            }
        }
        if ((bydata[3] & 32) > 0) {
            mbyDoorData = (byte) BIT_ON(mbyDoorData, 4);
        } else {
            mbyDoorData = (byte) BIT_OFF(mbyDoorData, 4);
        }
        if ((bydata[3] & 16) > 0) {
            mbyDoorData = (byte) BIT_ON(mbyDoorData, 5);
        } else {
            mbyDoorData = (byte) BIT_OFF(mbyDoorData, 5);
        }
        Log.i(TAG, "mbyDoorData: " + ((int) mbyDoorData));
        byte b2 = mbyDoorDataOld;
        byte b3 = mbyDoorData;
        if (b2 != b3) {
            mbyDoorDataOld = b3;
            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
            intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
            sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    public void OnHandleCanWheelTrackCmd(byte[] bydata) {
        int iBIT_ON;
        Log.i(TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
        int i = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        m_iWheelTrackData = i;
        int i2 = i & 32767;
        if ((32768 & i) > 0) {
            iBIT_ON = BIT_ON((SupportMenu.USER_MASK - i) / EventUtils.CARTYPE_OULANDE_NEW_HI, 7);
        } else {
            iBIT_ON = i2 / EventUtils.CARTYPE_OULANDE_NEW_HI;
        }
        sendBroadcastCanDataExtra(getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
    }

    public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
        if (bydata[3] >= 0 && bydata[3] <= 8) {
            m_stBackRadarInfo[0] = (byte) this.iRadarArray[bydata[3]];
        }
        if (bydata[4] >= 0 && bydata[4] <= 8) {
            m_stBackRadarInfo[1] = (byte) this.iRadarArray[bydata[4]];
        }
        if (bydata[5] >= 0 && bydata[5] <= 8) {
            m_stBackRadarInfo[2] = (byte) this.iRadarArray[bydata[5]];
        }
        if (bydata[6] >= 0 && bydata[6] <= 8) {
            m_stBackRadarInfo[3] = (byte) this.iRadarArray[bydata[6]];
        }
        byte[] bArr = m_stHeadRadarInfo;
        byte[] bArr2 = m_stBackRadarInfo;
        byte[] bArr3 = {1, bArr[0], bArr[1], bArr[2], bArr[3], bArr2[0], bArr2[1], bArr2[2], bArr2[3]};
        CanApp canApp = mApp;
        if (canApp == null || canApp.getEvtService() == null) {
            return;
        }
        try {
            if (mApp.getEvtService().IsBackCarConneted()) {
                EventUtils.sendBroadcastRadar(getApplicationContext(), EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr3);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
        if (bydata[3] >= 0 && bydata[3] <= 8) {
            m_stHeadRadarInfo[0] = (byte) this.iRadarArray[bydata[3]];
        }
        if (bydata[4] >= 0 && bydata[4] <= 8) {
            m_stHeadRadarInfo[1] = (byte) this.iRadarArray[bydata[4]];
        }
        if (bydata[5] >= 0 && bydata[5] <= 8) {
            m_stHeadRadarInfo[2] = (byte) this.iRadarArray[bydata[5]];
        }
        if (bydata[6] >= 0 && bydata[6] <= 8) {
            m_stHeadRadarInfo[3] = (byte) this.iRadarArray[bydata[6]];
        }
        byte[] bArr = m_stHeadRadarInfo;
        byte[] bArr2 = m_stBackRadarInfo;
        byte[] bArr3 = {1, bArr[0], bArr[1], bArr[2], bArr[3], bArr2[0], bArr2[1], bArr2[2], bArr2[3]};
        CanApp canApp = mApp;
        if (canApp == null || canApp.getEvtService() == null) {
            return;
        }
        try {
            if (mApp.getEvtService().IsBackCarConneted()) {
                EventUtils.sendBroadcastRadar(getApplicationContext(), EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr3);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void OnHandleCanTurnLightCmd(byte[] bydata) {
        byte b = bydata[3];
        Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
        intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
        sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleCanTurnLightCmd_0x25(byte[] bydata) {
        Log.i(TAG, "OnHandleCanTurnLightCmd_0x25: " + EventUtils.bytesToHexString(bydata));
        int i = ((bydata[4] & 255) >> 3) & 3;
        if (i == 2) {
            Log.i(TAG, "TurnLight Right On: ");
            i = 128;
        } else {
            Log.i(TAG, "TurnLight Right Off: ");
        }
        Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
        intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
        sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
        int i = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        this.iCarSpeed = i;
        byte[] bArr = {(byte) i, this.byEngineSpeedH, this.byEngineSpeedL};
        Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
        sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
        byte b = bydata[3];
        byte b2 = bydata[4];
        this.byEngineSpeedH = (byte) (bydata[3] & 255);
        this.byEngineSpeedL = (byte) (bydata[4] & 255);
        byte[] bArr = {(byte) this.iCarSpeed, bydata[3], bydata[4]};
        Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
        sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleCanVersionCmd(byte[] bydata) {
        String str = new String(bydata, 3, bydata.length - 4);
        Log.i(TAG, "strCanVer: " + str);
        CanApp canApp = mApp;
        if (canApp == null || canApp.getEvtService() == null) {
            return;
        }
        try {
            mApp.getEvtService().SetCanVer(str);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void stopProcessCmdThread() {
        Handler handler = this.mProcessHandler;
        if (handler != null) {
            handler.sendEmptyMessage(256);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void SendAck() {
        byte[] bArr = {-1};
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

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

    public void SendCmdLstToCanbus(byte[] czData) {
        byte[] bArr;
        if (czData == null || czData.length == 0) {
            return;
        }
        try {
            CanApp canApp = mApp;
            if (canApp != null && canApp.getEvtService() != null && mApp.getEvtService().isCanUpgradeMode()) {
                return;
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        int length = czData.length + 2;
        byte[] bArr2 = new byte[length];
        bArr2[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr2[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr2[i3]);
        }
        bArr2[czData.length + 1] = (byte) (b ^ 255);
        try {
            CanApp canApp2 = mApp;
            if (canApp2 == null || canApp2.getEvtService() == null) {
                return;
            }
            if (this.mAirSupplierID == 5) {
                bArr = new byte[length + 1];
                bArr[0] = 48;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, length);
            } else {
                byte[] bArr3 = new byte[length + 2];
                bArr3[0] = 13;
                bArr3[1] = 8;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr3, 2, length);
                bArr = bArr3;
            }
            Log.i(TAG, "sendData: " + EventUtils.bytesToHexString(czData));
            mApp.getEvtService().sendCanbusData(bArr);
            setOutputData(bArr);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    public void SendCmdLstToAirCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        try {
            CanApp canApp = mApp;
            if (canApp != null && canApp.getEvtService() != null && mApp.getEvtService().isCanUpgradeMode()) {
                return;
            }
        } catch (RemoteException e) {
            e.printStackTrace();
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
            CanApp canApp2 = mApp;
            if (canApp2 == null || canApp2.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 1];
            bArr2[0] = 48;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 1, length);
            mApp.getEvtService().sendCanbusData(bArr2);
            setOutputData(bArr2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    public void setAirWindModeAnimStart(int delaytime) {
        this.mHandler.removeMessages(MSG_START_ANIM_EVENT);
        this.mHandler.sendEmptyMessageDelayed(MSG_START_ANIM_EVENT, delaytime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void controlAni(boolean start) {
        SVGAImageView sVGAImageView = this.mSvgaCarAirBlow;
        if (sVGAImageView != null) {
            if (start) {
                sVGAImageView.startAnimation();
            } else {
                sVGAImageView.stopAnimation(true);
            }
        }
    }

    public void SetRadarData(byte[] byData) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(HANDLER_RADAR_DATA, byData));
    }

    protected void whatCanDoorEvt() {
        if (this.mIsXFYCanBox) {
            return;
        }
        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
        intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
        sendBroadcastAsUser(intent, UserHandle.ALL);
        if (this.mAirSupplierID != 4) {
            sendQToCan((byte) 36, (byte) 0);
            sendQToCan((byte) 48, (byte) 0);
            sendQToCan((byte) 85, (byte) 0);
        }
        this.mHandler.removeMessages(4146);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
    }

    protected void canSystemTimeEvt() {
        try {
            CanApp canApp = mApp;
            if (canApp != null && canApp.getEvtService() != null && mApp.getEvtService().IsBackCarConneted()) {
                sendQToCan((byte) 41, (byte) 0);
                int i = this.mAirSupplierID;
                if ((i == 4 || i == 12) && this.mCarType == 29) {
                    sendQToCan((byte) -108, (byte) 0);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        if (this.mAirSupplierID != 4) {
            sendQToCan((byte) 104, (byte) 0);
            sendQToCan((byte) 106, (byte) 0);
        }
        this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        int i2 = this.mAirSupplierID;
        if (i2 != 1 && i2 != 18) {
            sendVWAirKey(7);
        }
        if (bFirstPowerOn) {
            bFirstPowerOn = false;
            int i3 = this.mAirSupplierID;
            if (i3 == 4 || i3 == 12) {
                sendQToCan((byte) 34, (byte) 0);
                sendQToCan((byte) 35, (byte) 0);
                sendQToCan((byte) 40, (byte) 0);
                sendQToCan((byte) 48, (byte) 0);
                sendQToCan((byte) -108, (byte) 0);
                return;
            }
            sendQToCan((byte) 33, (byte) 0);
            sendQToCan((byte) 36, (byte) 0);
            sendQToCan((byte) 85, (byte) 0);
            sendQToCan((byte) 48, (byte) 0);
            SendCmdLstToCanbus(new byte[]{104, 1, 1});
            SendCmdLstToCanbus(new byte[]{106, 1, 1});
            byte[] bArr = {-30, 1, 0};
            if (this.mLogoType == 187) {
                bArr[2] = 4;
            }
            SendCmdLstToCanbus(bArr);
            int i4 = this.mLogoType;
            if (i4 == 188 || i4 == 219) {
                int i5 = this.mAirSupplierID;
                if (i5 == 1 || i5 == 18) {
                    int i6 = this.mCarType;
                    if (i6 == 219 || i6 == 188) {
                        if (this.mTudaCarType == 0) {
                            bArr[2] = 11;
                        } else {
                            bArr[2] = 10;
                        }
                    }
                    SendCmdLstToCanbus(bArr);
                } else {
                    SendCmdLstToCanbus(new byte[]{-30, 2, 3, 0});
                }
            }
            if (Build.MODEL.equals("Full AOSP on Sofia") && this.mLogoType == 3210) {
                SendCmdLstToCanbus(new byte[]{-30, 2, 3, 0});
            }
            int i7 = this.mAirSupplierID;
            if (i7 == 1 || i7 == 18) {
                SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 1, 3});
                SendCmdLstToCanbus(new byte[]{-116, 1, 3});
                SendCmdLstToCanbus(new byte[]{-115, 1, 3});
                byte[] bArr2 = {96, 1, 0};
                if (this.mLogoType == 186) {
                    bArr2[2] = 1;
                }
                SendCmdLstToCanbus(bArr2);
                SendCmdLstToCanbus(new byte[]{-112, 1, 115});
            }
            int i8 = this.mAirSupplierID;
            if (i8 == 1 || i8 == 18) {
                int i9 = this.mCarType;
                if ((i9 == 219 || i9 == 188) && this.mTudaCarType == 0) {
                    this.mCarAirState.bSmallAutoHide = true;
                    this.mCarAirState.bDualHide = true;
                    Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                    intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
                    sendBroadcastAsUser(intent, UserHandle.ALL);
                }
            }
        }
    }

    public void SendAvmMode(int iAvmMode) {
        byte[] bArr = {-58, 2, 2, 1};
        bArr[3] = (byte) iAvmMode;
        SendCmdLstToCanbus(bArr);
        Log.i(TAG, "SendAvmMode == " + iAvmMode);
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {-58, 4, 1, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[3] = (byte) calendar.get(11);
        bArr[4] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendXPSysRTCTimerToCan() {
        byte[] bArr = {-58, 4, 1, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        if (DateFormat.is24HourFormat(this)) {
            bArr[3] = (byte) calendar.get(11);
        } else {
            bArr[3] = (byte) calendar.get(10);
        }
        bArr[4] = (byte) calendar.get(12);
        Log.i(TAG, "sendXPSysRTCTimerToCan: " + calendar.get(9) + " | " + DateFormat.is24HourFormat(this));
        if (calendar.get(9) == 0) {
            bArr[5] = (byte) (bArr[5] | 0);
        } else {
            bArr[5] = (byte) (bArr[5] | 128);
        }
        if (DateFormat.is24HourFormat(this)) {
            bArr[5] = (byte) (bArr[5] | 0);
        } else {
            bArr[5] = (byte) (bArr[5] | 64);
        }
        SendCmdLstToCanbus(bArr);
    }

    public void sendSysRTCTimerToCanRZC() {
        byte[] bArr = {EventUtils.MCU_KEY_RAIDO_BND, 3, 1, 0, 1};
        Calendar calendar = Calendar.getInstance();
        bArr[3] = (byte) calendar.get(11);
        bArr[2] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public boolean isHorizontal() {
        return getResources().getConfiguration().orientation == 2;
    }

    protected int getStatusBarHeight() {
        Resources resources = getResources();
        if (resources.getConfiguration().orientation == 1) {
            return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
        }
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height_landscape", "dimen", "android"));
    }

    class BnrRichanClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        BnrRichanClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() != 0) {
                if (BaseCanService.this.mBtnDelLongClick != null) {
                    return BaseCanService.this.mBtnDelLongClick.dispatchTouchEvent(event);
                }
                return false;
            }
            if (BaseCanService.this.mBtnDelLongClick != null) {
                BaseCanService.this.mBtnDelLongClick.exitThread();
                BaseCanService.this.mBtnDelLongClick = null;
            }
            BaseCanService.this.mBtnDelLongClick = new EventUtils.LongClickThread();
            BaseCanService.this.mBtnDelLongClick.setView(v, this, this);
            BaseCanService.this.mBtnDelLongClick.start();
            BaseCanService.this.mBtnDelLongClick.dispatchTouchEvent(event);
            return false;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    BaseCanService.this.sendBuickAirkey(10, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(10, (byte) 0);
                    return false;
                case R.id.btnFanSub /* -1609954813 */:
                    BaseCanService.this.sendBuickAirkey(9, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(9, (byte) 0);
                    return false;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    BaseCanService.this.sendBuickAirkey(3, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(3, (byte) 0);
                    return false;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    BaseCanService.this.sendBuickAirkey(2, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(2, (byte) 0);
                    return false;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    BaseCanService.this.sendBuickAirkey(41, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(41, (byte) 0);
                    return false;
                case R.id.btnRearFanSub /* -1609954528 */:
                    BaseCanService.this.sendBuickAirkey(40, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(40, (byte) 0);
                    return false;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    BaseCanService.this.sendBuickAirkey(39, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(39, (byte) 0);
                    return false;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    BaseCanService.this.sendBuickAirkey(38, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(38, (byte) 0);
                    return false;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    BaseCanService.this.sendBuickAirkey(5, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(5, (byte) 0);
                    return false;
                case R.id.btnRightAirSub /* -1609954485 */:
                    BaseCanService.this.sendBuickAirkey(4, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(4, (byte) 0);
                    return false;
                default:
                    return false;
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            int i;
            Log.i(BaseCanService.TAG, "onClick == " + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            if (BaseCanService.this.onCustomClick(v)) {
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    BaseCanService.this.sendBuickAirkey(23, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(23, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    BaseCanService.this.sendBuickAirkey(21, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(21, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    if (BaseCanService.this.mLogoType == 187 || BaseCanService.this.mCarType == 219 || BaseCanService.this.mCarType == 188) {
                        if (BaseCanService.this.mCarType == 219 || BaseCanService.this.mCarType == 188) {
                            BaseCanService.this.sendBuickAirkey(25, (byte) 1);
                            BaseCanService.this.sendBuickAirkey(25, (byte) 0);
                        } else if (((CheckBox) v).isChecked()) {
                            BaseCanService.this.sendBuickAirkey(35, (byte) 1);
                            BaseCanService.this.sendBuickAirkey(35, (byte) 0);
                        } else {
                            BaseCanService.this.sendBuickAirkey(34, (byte) 1);
                            BaseCanService.this.sendBuickAirkey(34, (byte) 0);
                        }
                    } else {
                        BaseCanService.this.sendBuickAirkey(25, (byte) 1);
                        BaseCanService.this.sendBuickAirkey(25, (byte) 0);
                    }
                    break;
                case R.id.btnDual /* -1609954843 */:
                    BaseCanService.this.sendBuickAirkey(16, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(16, (byte) 0);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    BaseCanService.this.sendBuickAirkey(18, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(18, (byte) 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    BaseCanService.this.sendBuickAirkey(19, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(19, (byte) 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    BaseCanService.this.sendBuickAirkey(10, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(10, (byte) 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    BaseCanService.this.sendBuickAirkey(9, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(9, (byte) 0);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    i = BaseCanService.this.bYouTaiCar ? 5 : 3;
                    BaseCanService.this.sendBuickAirkey(i, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(i, (byte) 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    int i2 = BaseCanService.this.bYouTaiCar ? 4 : 2;
                    BaseCanService.this.sendBuickAirkey(i2, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(i2, (byte) 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    BaseCanService.this.sendBuickAirkey(11, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(11, (byte) 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                case R.id.chkManIcon /* -1609954200 */:
                    BaseCanService.this.sendBuickAirkey(36, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(36, (byte) 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    BaseCanService.this.sendBuickAirkey(1, (byte) 0);
                    BaseCanService.this.sendBuickAirkey(1, (byte) 1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    BaseCanService.this.sendBuickAirkey(20, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(20, (byte) 0);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    BaseCanService.this.sendBuickAirkey(41, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(41, (byte) 0);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    BaseCanService.this.sendBuickAirkey(40, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(40, (byte) 0);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    BaseCanService.this.sendBuickAirkey(39, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(39, (byte) 0);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    BaseCanService.this.sendBuickAirkey(38, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(38, (byte) 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    i = BaseCanService.this.bYouTaiCar ? 3 : 5;
                    BaseCanService.this.sendBuickAirkey(i, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(i, (byte) 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    int i3 = BaseCanService.this.bYouTaiCar ? 2 : 4;
                    BaseCanService.this.sendBuickAirkey(i3, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(i3, (byte) 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    BaseCanService.this.sendBuickAirkey(13, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(13, (byte) 0);
                    break;
                case R.id.chkFanDown /* -1609954237 */:
                    BaseCanService.this.sendBuickAirkey(8, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(8, (byte) 0);
                    break;
                case R.id.chkFanMid /* -1609954236 */:
                    BaseCanService.this.sendBuickAirkey(7, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(7, (byte) 0);
                    break;
                case R.id.chkPower /* -1609954193 */:
                    BaseCanService.this.sendBuickAirkey(1, (byte) 1);
                    BaseCanService.this.sendBuickAirkey(1, (byte) 0);
                    break;
            }
        }
    }

    void sendAirKey(int key) {
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -115;
        bArr[3] = 1;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        sendCanbusData(bArr);
    }

    public void sendCanbusData(byte[] byData) {
        if (byData == null) {
            return;
        }
        Log.i(TAG, "sendCanbusData: " + EventUtils.bytesToHexString(byData));
        byte[] bArr = new byte[byData.length + 2];
        bArr[0] = 13;
        bArr[1] = 8;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 2, byData.length);
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        sendBroadcastAsUser(intent, UserHandle.ALL);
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
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[8];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
            mApp.getEvtService().sendCanbusData(bArr2);
            setOutputData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    void sendBuickCarKey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -31;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[8];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
            mApp.getEvtService().sendCanbusData(bArr2);
            setOutputData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    protected void setAirFanLevel(int level) {
        int i;
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (horizonSeekBar != null) {
            if (level >= 8) {
                int i2 = this.mCustomerType;
                if ((i2 == 2 && ((i = this.mUINumber) == 71 || i == 103)) || i2 == 53) {
                    horizonSeekBar.setDrawText("Auto");
                } else {
                    horizonSeekBar.setDrawText("A");
                }
            } else {
                horizonSeekBar.setDrawText("" + level);
            }
            horizonSeekBar.setProgress(level);
        }
    }

    private void clearAirCtrlCmdParam() {
        this.mAirCtrlCmd = 0;
        this.mAirCtrlParam = 0;
        this.mAirCtrlCount = 0;
        this.mAirCtrlMaxLoop = 0;
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    public void OnHandleCanMcuKeyCmd(byte[] bydata) {
        if (bydata == null || bydata.length < 3 || bydata[0] != 114) {
            return;
        }
        Log.i(TAG, "OnHandleCanMcuKeyCmd: " + EventUtils.bytesToHexString(bydata));
        byte b = bydata[1];
    }

    public void OnStartActivity() {
        Log.i(TAG, "");
    }

    public void setOutputData(byte[] byData) {
        if (mApp.getNeedSendData()) {
            Intent intent = new Intent("Senddata");
            intent.putExtra("Senddata_info", byData);
            sendBroadcastAsUser(intent, UserHandle.ALL);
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

    private class GPSMonitors extends GPSMonitor {
        @Override // com.szchoiceway.view.GPSMonitor
        public void setCurAltitude(float Altitude) {
        }

        @Override // com.szchoiceway.view.GPSMonitor
        public void setCurLatitude(float Latitude) {
        }

        @Override // com.szchoiceway.view.GPSMonitor
        public void setCurLongitude(float Longitude) {
        }

        private GPSMonitors() {
        }

        @Override // com.szchoiceway.view.GPSMonitor
        public void setCurrentDegree(float degree) {
            Message message = new Message();
            message.obj = Double.valueOf(degree);
            message.what = BaseCanService.MSG_REFRESH_COMPASS;
            BaseCanService.this.mHandler.sendMessage(message);
        }
    }
}
