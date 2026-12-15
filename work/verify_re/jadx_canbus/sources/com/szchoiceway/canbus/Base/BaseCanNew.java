package com.szchoiceway.canbus.Base;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.szchoiceway.CarAirClickWithVoice;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.CanbusRecDataService;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.canbus2.bean.DashboardInfo;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.DashboardUtil;
import com.szchoiceway.utils.MultipleUtils;
import com.szchoiceway.view.DayNightImageBtnDrawable;
import com.szchoiceway.view.GPSMonitor;
import com.szchoiceway.view.MediaInfoView;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class BaseCanNew extends View implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener, CanbusRecDataService.OnCanProcessCmd {
    private static final int MSG_REFRESH_COMPASS = 4167;
    private static final int MSG_START_ANIM_CAR_EVENT = 4168;
    private static final int MSG_START_ANIM_EVENT = 4169;
    private static final int MSG_STOP_ANIM_EVENT = 4170;
    private static final String SYSTEM_DIALOG_REASON_HOME_KEY = "homekey";
    private static final String SYSTEM_DIALOG_REASON_KEY = "reason";
    private static final String SYSTEM_DIALOG_REASON_RECENT_APPS = "recentapps";
    protected static final String TAG = "BaseCanNew";
    public static final int WHAT_AIR_DATA = 4096;
    public static final int WHAT_AIR_REAR_DATA = 4103;
    public static final int WHAT_AUTO_EXIT = 4097;
    public static final int WHAT_BT_STATE = 4102;
    public static final int WHAT_CAN_DOOR_EVT = 4146;
    public static final int WHAT_CHECK_ACTIVITY = 4100;
    public static final int WHAT_HIDE_DOOR_WND = 4145;
    public static final int WHAT_LOCAL_CHANGED = 4101;
    public static final int WHAT_SEND_BTN_UP = 4098;
    public static final int WHAT_SHOW_WND = 4099;
    public static int g_byKeyVal;
    public static int iCAN_RECE_BUTTON_FLAG;
    public static int iCanCar_button;
    public static CanApp mApp;
    public static int m_iWheelTrackData;
    public static int receive_can_key_time;
    public boolean bAccAnimStatus;
    public boolean bFirstPowerOn;
    public boolean bFunFootOld;
    public boolean bFunFootRightOld;
    public boolean bFunHeadOld;
    public boolean bFunHeadRightOld;
    public boolean bFunLevelOld;
    public boolean bFunLevelRightOld;
    public boolean bYouTai;
    public ByteBuffer bufArray;
    public byte byEngineSpeedH;
    public byte byEngineSpeedL;
    public int iCarAirDuration;
    public int iCarSpeed;
    public int iWheelTrackTmp;
    private AirButtonMap mAirButtonMap;
    public int mAirSupplierID;
    public AnimationDrawable mAnimAirBlowDrawable;
    public AnimationDrawable mAnimCarDrawable;
    public int mBTConnectOldState;
    public int mBTConnectState;
    public Handler mBaseHandler;
    public EventUtils.LongClickThread mBtnDelLongClick;
    public CarAirClickWithVoice mCarAirClickWithVoice;
    public CarAirState mCarAirState;
    public View mCarAirView;
    public int mCarType;
    public int mCarYear;
    public boolean mChangeAirButtonOrder;
    public Configuration mConfiguration;
    private float mCurPosX;
    private float mCurPosY;
    public int mCustomerType;
    public DashboardInfo mDashboardInfo;
    private GPSMonitor mGPSMonitor;
    public int mHeight;
    public boolean mIsCarAirShow;
    public int mLogoType;
    protected SysInforModule mModel;
    private View.OnTouchListener mMyTouchEvt;
    public boolean mNightMode;
    private DashboardInfo mOldDashboardInfo;
    private float mPosX;
    private float mPosY;
    public Handler mProcessHandler;
    public SysProviderOpt mProvider;
    public Map<Integer, AirButtonTag> mRefreshTypeMap;
    public boolean mShowRearAir;
    private SVGAImageView mSvgaCarAirBlow;
    private SVGADrawable mSvgaDrawable;
    private SVGAParser mSvgaParser;
    public int mSystemTitleHeight;
    public String mTopActClassName;
    public int mUINumber;
    public int mUpDownSet;
    public int mVolAddSubSet;
    private MediaInfoView mVwMediaInfo;
    public int mWidth;
    public boolean mbChangeAirUI;
    public boolean mbTmpUnitC;
    public ImageView mimgCarAirAmin;
    public ImageView mimgCarAirBlowAmin;
    public View mlytHighLanderRearAir;
    public WindowManager wm;
    public WindowManager.LayoutParams wmCarAirParams;
    public static byte[] m_stBackRadarInfo = {-96, -96, -96, -96};
    public static byte[] m_stHeadRadarInfo = {-96, -96, -96, -96};
    public static byte[] m_stLeftRadarInfo = {-96, -96, -96, -96};
    public static byte[] m_stRightRadarInfo = {-96, -96, -96, -96};
    public static byte[] m_stBackRadarInfoOld = null;
    public static byte[] m_stHeadRadarInfoOld = null;
    public static byte mbyDoorData = 0;
    public static byte mbyDoorDataOld = 0;
    public static boolean bFirstRecAir = true;

    public static int BIT_OFF(int val, int pos) {
        return val & (~(1 << pos));
    }

    public static int BIT_ON(int val, int pos) {
        return val | (1 << pos);
    }

    public void SendRadioInfo(int mode) {
    }

    public void btnClickEvent(int key) {
    }

    public int getAirLayoutId() {
        return 0;
    }

    public void handleAUTONAVIInfoEvent(Intent intent) {
    }

    public void handleBTPhoneNumEvent(String phoneNum) {
    }

    public void handleBTStateEvent() {
    }

    public void handleKSPPorscheCarKeyEvent(int key) {
    }

    public void handleMCUButtonKeyEvent(int key, int state) {
    }

    public void handleMCUKeyEvent(int key) {
    }

    public void handleSendTouchPosEvent(Intent intent) {
    }

    public void onHandleGpsEvent(double gpsBear) {
    }

    public void onLocalChange() {
    }

    @Override // com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onStartActivity(int iMode) {
    }

    public void paraseAirDataFromBroadcast(byte[] bydata) {
    }

    public void paraseRearAirDataFromBroadcast(byte[] bydata) {
    }

    public void processCmd(byte[] bydata) {
    }

    public int read_bit(int Data, int pos) {
        int i = 1 << pos;
        return (Data & i) == i ? 1 : 0;
    }

    public void sendBTMusicInforToCan(int val, String title) {
    }

    public void sendBackcarInfoToCan() {
    }

    public void sendMediaInfoToCan() {
    }

    public void sendModeInfoToCan() {
    }

    public void sendSysRTCTimerToCan() {
    }

    public void sendVolInfoToCan() {
    }

    public void setAccSleepStatus(int iStatus) {
    }

    public BaseCanNew(Context context) {
        super(context);
        this.mProvider = null;
        this.mCarType = 0;
        this.mLogoType = 0;
        this.mAirSupplierID = 0;
        this.mbTmpUnitC = true;
        this.mCarYear = 0;
        this.mUINumber = 0;
        this.bYouTai = false;
        this.mChangeAirButtonOrder = false;
        this.mTopActClassName = "";
        this.mBTConnectState = 0;
        this.mBTConnectOldState = 0;
        this.mCustomerType = 0;
        this.mCarAirState = CarAirState.getCarAirStateInstance();
        this.wmCarAirParams = new WindowManager.LayoutParams();
        this.wm = null;
        this.mCarAirView = null;
        this.mIsCarAirShow = false;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mSystemTitleHeight = 70;
        this.mBtnDelLongClick = null;
        this.iWheelTrackTmp = 0;
        this.bFirstPowerOn = true;
        this.iCarSpeed = 0;
        this.byEngineSpeedH = (byte) 0;
        this.byEngineSpeedL = (byte) 0;
        this.bufArray = ByteBuffer.wrap(new byte[512]);
        this.mProcessHandler = null;
        this.mimgCarAirAmin = null;
        this.mimgCarAirBlowAmin = null;
        this.mAnimCarDrawable = null;
        this.mAnimAirBlowDrawable = null;
        this.iCarAirDuration = 0;
        this.bAccAnimStatus = true;
        this.bFunHeadOld = false;
        this.bFunLevelOld = false;
        this.bFunFootOld = false;
        this.bFunHeadRightOld = false;
        this.bFunLevelRightOld = false;
        this.bFunFootRightOld = false;
        this.mPosX = 0.0f;
        this.mPosY = 0.0f;
        this.mCurPosX = 0.0f;
        this.mCurPosY = 0.0f;
        this.mUpDownSet = 0;
        this.mVolAddSubSet = 0;
        this.mbChangeAirUI = false;
        this.mShowRearAir = false;
        this.mVwMediaInfo = null;
        this.mlytHighLanderRearAir = null;
        this.mRefreshTypeMap = new HashMap();
        this.mModel = new SysInforModule();
        this.mSvgaParser = null;
        this.mSvgaDrawable = null;
        this.mMyTouchEvt = new View.OnTouchListener() { // from class: com.szchoiceway.canbus.Base.BaseCanNew.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                int action = event.getAction();
                if (action == 0) {
                    BaseCanNew.this.mPosX = event.getX();
                    BaseCanNew.this.mPosY = event.getY();
                    return false;
                }
                if (action != 1) {
                    if (action != 2) {
                        return false;
                    }
                    BaseCanNew.this.mCurPosX = event.getX();
                    BaseCanNew.this.mCurPosY = event.getY();
                    return false;
                }
                BaseCanNew.this.mCurPosX = event.getX();
                BaseCanNew.this.mCurPosY = event.getY();
                Log.i(BaseCanNew.TAG, "mCarAirView mCurPosX = " + BaseCanNew.this.mCurPosX + ", mCurPosY = " + BaseCanNew.this.mCurPosY);
                if (BaseCanNew.this.mCurPosY - BaseCanNew.this.mPosY > 0.0f && Math.abs(BaseCanNew.this.mCurPosY - BaseCanNew.this.mPosY) > 250.0f) {
                    Log.i(BaseCanNew.TAG, "向下滑動");
                    if (!BaseCanNew.this.mIsCarAirShow) {
                        return false;
                    }
                    BaseCanNew.this.mBaseHandler.removeMessages(4097);
                    BaseCanNew.this.mBaseHandler.sendEmptyMessageDelayed(4097, 0L);
                    return false;
                }
                if (BaseCanNew.this.mCurPosY - BaseCanNew.this.mPosY < 0.0f && Math.abs(BaseCanNew.this.mCurPosY - BaseCanNew.this.mPosY) > 250.0f) {
                    Log.i(BaseCanNew.TAG, "向上滑动");
                    return false;
                }
                if (BaseCanNew.this.mCurPosX - BaseCanNew.this.mPosX > 0.0f && Math.abs(BaseCanNew.this.mCurPosX - BaseCanNew.this.mPosX) > 250.0f) {
                    Log.i(BaseCanNew.TAG, "向右滑动");
                    return false;
                }
                if (BaseCanNew.this.mCurPosX - BaseCanNew.this.mPosX >= 0.0f || Math.abs(BaseCanNew.this.mCurPosX - BaseCanNew.this.mPosX) <= 250.0f) {
                    return false;
                }
                Log.i(BaseCanNew.TAG, "向左滑动");
                return false;
            }
        };
        this.mBaseHandler = new Handler() { // from class: com.szchoiceway.canbus.Base.BaseCanNew.3
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    byte[] bArr = (byte[]) msg.obj;
                    if (bArr != null) {
                        BaseCanNew.this.paraseAirDataFromBroadcast(bArr);
                    }
                    BaseCanNew.this.refreshAirUI();
                }
                if (i == 4097) {
                    Log.i(BaseCanNew.TAG, "WHAT_AUTO_EXIT");
                    BaseCanNew.this.hideCarAirWnd();
                    return;
                }
                if (i == 4099) {
                    BaseCanNew.this.showCarAirWnd();
                    return;
                }
                if (i == 4100) {
                    BaseCanNew.this.checkTopActivtyChange();
                    return;
                }
                if (i == 4103) {
                    byte[] bArr2 = (byte[]) msg.obj;
                    if (bArr2 != null) {
                        BaseCanNew.this.paraseRearAirDataFromBroadcast(bArr2);
                    }
                    BaseCanNew.this.refreshAirUI();
                    return;
                }
                switch (i) {
                    case BaseCanNew.MSG_REFRESH_COMPASS /* 4167 */:
                        BaseCanNew.this.onHandleGpsEvent(((Double) msg.obj).doubleValue());
                        break;
                    case 4168:
                        if (BaseCanNew.this.mAnimCarDrawable != null && !BaseCanNew.this.mAnimCarDrawable.isRunning() && BaseCanNew.this.bAccAnimStatus) {
                            BaseCanNew.this.bAccAnimStatus = false;
                            BaseCanNew.this.mAnimCarDrawable.start();
                            BaseCanNew baseCanNew = BaseCanNew.this;
                            baseCanNew.setAirWindModeAnimStart(baseCanNew.iCarAirDuration);
                            break;
                        }
                        break;
                    case 4169:
                        if (BaseCanNew.this.mAnimCarDrawable != null && BaseCanNew.this.mAnimCarDrawable.isRunning()) {
                            BaseCanNew.this.mAnimCarDrawable.stop();
                        }
                        if (BaseCanNew.this.mCarAirState.bFunDirectLevel || BaseCanNew.this.mCarAirState.bFunDirectHead || BaseCanNew.this.mCarAirState.bFunDirectFoot || BaseCanNew.this.mCarAirState.bFunDirectLevel_Right || BaseCanNew.this.mCarAirState.bFunDirectHead_Right || BaseCanNew.this.mCarAirState.bFunDirectFoot_Right) {
                            if (BaseCanNew.this.mimgCarAirBlowAmin != null) {
                                BaseCanNew.this.mimgCarAirBlowAmin.setVisibility(0);
                            }
                            if (BaseCanNew.this.mAnimAirBlowDrawable != null && !BaseCanNew.this.mAnimAirBlowDrawable.isRunning()) {
                                BaseCanNew.this.mAnimAirBlowDrawable.start();
                            }
                            if (BaseCanNew.this.mSvgaCarAirBlow != null) {
                                BaseCanNew.this.mSvgaCarAirBlow.setVisibility(0);
                            }
                            BaseCanNew.this.controlAni(true);
                        } else {
                            if (BaseCanNew.this.mimgCarAirBlowAmin != null) {
                                BaseCanNew.this.mimgCarAirBlowAmin.setVisibility(8);
                            }
                            if (BaseCanNew.this.mSvgaCarAirBlow != null) {
                                BaseCanNew.this.mSvgaCarAirBlow.setVisibility(8);
                            }
                            BaseCanNew.this.controlAni(false);
                        }
                        removeMessages(4170);
                        sendEmptyMessageDelayed(4170, 3000L);
                        break;
                    case 4170:
                        if (BaseCanNew.this.mAnimAirBlowDrawable != null && BaseCanNew.this.mAnimAirBlowDrawable.isRunning()) {
                            BaseCanNew.this.mAnimAirBlowDrawable.stop();
                            break;
                        }
                        break;
                }
            }
        };
        this.mDashboardInfo = new DashboardInfo();
        this.mOldDashboardInfo = new DashboardInfo();
        CanApp canApp = (CanApp) this.mContext.getApplicationContext();
        mApp = canApp;
        this.mProvider = canApp.getProvider();
        this.mCarType = mApp.getCanCarType();
        this.mAirSupplierID = mApp.getAirSupplierID();
        this.mbTmpUnitC = this.mProvider.getRecordBoolean("Sys_Tmp_Unit_set", this.mbTmpUnitC);
        this.mLogoType = mApp.getLogoType();
        this.mCarYear = mApp.getCarYear();
        this.mUINumber = mApp.getmUINumber();
        this.mCustomerType = mApp.getmCustomerType();
        this.bYouTai = this.mProvider.getRecordBoolean("Sys_YouTai_Car_Set", false);
        this.mChangeAirButtonOrder = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_CHANGE_AIR_BUTTON_ORDER_KEY, this.mChangeAirButtonOrder);
        this.mCarAirClickWithVoice = new CarAirClickWithVoice(this.mContext);
        this.mConfiguration = new Configuration(this.mContext.getResources().getConfiguration());
        this.mUpDownSet = this.mProvider.getRecordInteger(SysProviderOpt.SYS_UP_DOWN_SET, 0);
        this.mVolAddSubSet = this.mProvider.getRecordInteger(SysProviderOpt.SYS_ADD_SUB_SET, this.mVolAddSubSet);
        this.mbChangeAirUI = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_CHANGE_AIR_UI_KEY, this.mbChangeAirUI);
        this.mShowRearAir = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_REAR_AIR, this.mShowRearAir);
        initCarAirWnd();
        CanbusRecDataService.setOnCanProcessCmd(this);
        registerReceiver();
        Log.i(TAG, "***BaseCan****");
    }

    public void initGPS() {
        GPSMonitors gPSMonitors = new GPSMonitors();
        this.mGPSMonitor = gPSMonitors;
        gPSMonitors.GPSMonitor(this.mContext);
    }

    public void onDestroy() {
        unregisterReceiver();
        CarAirClickWithVoice carAirClickWithVoice = this.mCarAirClickWithVoice;
        if (carAirClickWithVoice != null) {
            carAirClickWithVoice.unregisterReceiver();
        }
        MediaInfoView mediaInfoView = this.mVwMediaInfo;
        if (mediaInfoView != null) {
            mediaInfoView.stopMediaInfo();
        }
        Log.i(TAG, "onDestroy");
    }

    @Override // android.view.View, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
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
            this.mBaseHandler.sendEmptyMessage(4096);
        }
    }

    private void initCarAirWnd() {
        MultipleUtils.setCustomDensity(null, getResources(), 1);
        int airLayoutId = getAirLayoutId();
        if (airLayoutId != 0) {
            this.mCarAirView = View.inflate(this.mContext, airLayoutId, null);
        }
        setCarAirWnd();
        initView();
    }

    public void setCarAirWnd() {
        if (this.mCarAirView == null) {
            return;
        }
        this.mNightMode = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        Log.i(TAG, "setCarAirWnd: mNightMode = " + this.mNightMode);
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.wm.getDefaultDisplay().getRealMetrics(displayMetrics);
        Log.i(TAG, "widthPixels = " + displayMetrics.widthPixels + ", heightPixels = " + displayMetrics.heightPixels);
        this.mSystemTitleHeight = mApp.getStatusBarHeight();
        Log.i(TAG, "mSystemTitleHeight = " + this.mSystemTitleHeight);
        this.mWidth = this.wm.getDefaultDisplay().getWidth();
        this.mHeight = this.wm.getDefaultDisplay().getHeight() - this.mSystemTitleHeight;
        this.wmCarAirParams.type = 2038;
        this.wmCarAirParams.format = 1;
        this.wmCarAirParams.flags = EventUtils.CARTYPE_MASERATI_LEVANTE;
        this.wmCarAirParams.gravity = 51;
        this.wmCarAirParams.x = 0;
        this.wmCarAirParams.width = this.mWidth;
        this.wmCarAirParams.height = this.mHeight;
        this.wmCarAirParams.y = this.mSystemTitleHeight;
        this.wmCarAirParams.windowAnimations = R.style.sec_down;
        this.mCarAirView.setFocusable(true);
        this.mCarAirView.setFocusableInTouchMode(true);
        this.mCarAirView.requestFocus();
        this.mCarAirView.setOnKeyListener(new View.OnKeyListener() { // from class: com.szchoiceway.canbus.Base.BaseCanNew.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (keyCode != 4) {
                    return true;
                }
                BaseCanNew.this.mBaseHandler.sendEmptyMessage(4097);
                return true;
            }
        });
        this.mCarAirView.setOnTouchListener(this.mMyTouchEvt);
        CarAirClickWithVoice carAirClickWithVoice = this.mCarAirClickWithVoice;
        if (carAirClickWithVoice != null) {
            carAirClickWithVoice.registerReceiver();
            this.mCarAirClickWithVoice.initCarAirKey(this.mCarAirView);
        }
    }

    public void initView() {
        Log.i(TAG, "initView");
        View view = this.mCarAirView;
        if (view == null) {
            return;
        }
        this.mlytHighLanderRearAir = view.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnManIcon, R.id.btnFWndDefrost, R.id.btnFanMid, R.id.btnFanDown, R.id.btnRearAir, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnAC, R.id.btnFWndMaxDefrost, R.id.btnHuafen, R.id.btnRWnd, R.id.btnAuto, R.id.btnDual, R.id.btnCarInnerLoop, R.id.btnRearLock, R.id.btnION, R.id.btnFWndWiperHeat, R.id.btnPower, R.id.btnNanoe, R.id.btnBaiDong, R.id.btnFanSub, R.id.btnFanAdd, R.id.btnRearManIcon, R.id.btnRearFanMid, R.id.btnRearFanDown, R.id.btnExitRearAir, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub, R.id.btnRearRightAirAdd, R.id.btnRearRightAirSub, R.id.btnRearAuto, R.id.btnRearPower, R.id.btnRearFanSub, R.id.btnRearFanAdd, R.id.btnDownMid, R.id.btnDownUp, R.id.btnRearFWndDefrost, R.id.btnWheelHot, R.id.btnRearRearLock, R.id.btnLeftSeatBackHot, R.id.btnRightSeatBackHot, R.id.btnAQS, R.id.btnModeAdd, R.id.btnModeSub, R.id.btnRUpWnd, R.id.btnACMax, R.id.btnLeftSeatCold, R.id.btnRightSeatCold, R.id.btnLeftSeatHot, R.id.btnRightSeatHot, R.id.btnRightPower, R.id.btnManIconSub, R.id.btnRightAuto, R.id.btnFanDownSub, R.id.btnFanMidSub, R.id.btnFWndDefrostSub, R.id.btnRightFanAdd, R.id.btnRightFanSub, R.id.btnSync};
        int[] iArr2 = {R.id.btnFanSub, R.id.btnFanAdd, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub, R.id.btnRearRightAirAdd, R.id.btnRearRightAirSub, R.id.btnRightFanAdd, R.id.btnRightFanSub};
        for (int i = 0; i < 61; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        for (int i2 = 0; i2 < 12; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnTouchListener(this);
            }
        }
        this.mBaseHandler.sendEmptyMessage(4096);
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
        ImageView imageView = (ImageView) this.mCarAirView.findViewById(R.id.imgCarAirAmin);
        this.mimgCarAirAmin = imageView;
        if (imageView != null) {
            if (this.bYouTai) {
                imageView.setScaleX(-1.0f);
            }
            this.mimgCarAirAmin.clearAnimation();
        }
        ImageView imageView2 = (ImageView) this.mCarAirView.findViewById(R.id.imgCarAirBlowAmin);
        this.mimgCarAirBlowAmin = imageView2;
        if (imageView2 != null) {
            imageView2.clearAnimation();
            this.mimgCarAirBlowAmin.setImageResource(R.drawable.car_air_blow_anim);
            this.mAnimAirBlowDrawable = (AnimationDrawable) this.mimgCarAirBlowAmin.getDrawable();
        }
        MediaInfoView mediaInfoView = (MediaInfoView) this.mCarAirView.findViewById(R.id.vwMediaInfo);
        this.mVwMediaInfo = mediaInfoView;
        if (mediaInfoView != null) {
            mediaInfoView.startMediaInfo(mApp);
        }
        SVGAImageView sVGAImageView = (SVGAImageView) this.mCarAirView.findViewById(R.id.Svga_CarAirBlow);
        this.mSvgaCarAirBlow = sVGAImageView;
        if (sVGAImageView != null) {
            sVGAImageView.setClearsAfterStop(true);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        Log.i(TAG, "vwTouchHook onTouch");
        if (v.getId() == R.id.vwTouchHook) {
            Log.i(TAG, "vwTouchHook onTouch");
            this.mBaseHandler.removeMessages(4097);
            this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
            return false;
        }
        if (event.getAction() == 0) {
            EventUtils.LongClickThread longClickThread = this.mBtnDelLongClick;
            if (longClickThread != null) {
                longClickThread.exitThread();
                this.mBtnDelLongClick = null;
            }
            EventUtils.LongClickThread longClickThread2 = new EventUtils.LongClickThread();
            this.mBtnDelLongClick = longClickThread2;
            longClickThread2.setView(v, null, this);
            this.mBtnDelLongClick.start();
            this.mBtnDelLongClick.dispatchTouchEvent(event);
            return false;
        }
        EventUtils.LongClickThread longClickThread3 = this.mBtnDelLongClick;
        if (longClickThread3 != null) {
            return longClickThread3.dispatchTouchEvent(event);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        int id = v.getId();
        Log.i(TAG, "onLongClick: " + Integer.toHexString(id));
        btnClickEvent(getKeyByBtnId(id));
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        EventUtils.LongClickThread longClickThread = this.mBtnDelLongClick;
        if (longClickThread != null ? longClickThread.isLongClickExecute() : false) {
            EventUtils.LongClickThread longClickThread2 = this.mBtnDelLongClick;
            if (longClickThread2 != null) {
                longClickThread2.clearLongClickState();
                return;
            }
            return;
        }
        Log.i(TAG, "v.getId()=" + Integer.toHexString(id));
        if (id == R.id.btnExitRearAir || id == R.id.btnRearAir) {
            View view = this.mlytHighLanderRearAir;
            if (view != null) {
                if (view.getVisibility() == 8) {
                    WgtSetShowHide(R.id.btnRearAir, false);
                    WgtSetShowHide(R.id.layFrontFanShow, false);
                    WgtSetShowHide(R.id.tvFrontSeatControl, false);
                    this.mlytHighLanderRearAir.setVisibility(0);
                    return;
                }
                WgtSetShowHide(R.id.btnRearAir, true);
                WgtSetShowHide(R.id.layFrontFanShow, true);
                WgtSetShowHide(R.id.tvFrontSeatControl, true);
                this.mlytHighLanderRearAir.setVisibility(8);
                return;
            }
            return;
        }
        if (id == R.id.btnFanAdd) {
            setRotateAnimStart(R.id.btnFanAdd);
        } else if (id == R.id.btnFanSub) {
            setRotateAnimStart(R.id.btnFanSub);
        } else if (id == R.id.btnRearFanAdd) {
            setRotateAnimStart(R.id.btnRearFanAdd);
        } else if (id == R.id.btnRearFanSub) {
            setRotateAnimStart(R.id.btnRearFanSub);
        } else if (id == R.id.btnRightFanAdd) {
            setRotateAnimStart(R.id.btnRightFanAdd);
        } else if (id == R.id.btnRightFanSub) {
            setRotateAnimStart(R.id.btnRightFanSub);
        }
        btnClickEvent(getKeyByBtnId(id));
    }

    public void sendBroadcastCanKeyExtra(Context context, String action, int iExtraData) {
        if (context == null) {
            return;
        }
        if (this.mProvider.getRecordBoolean(SysProviderOpt.SYS_BT_LAUNCH_SOUND_KEY, false) && (iExtraData == 3 || iExtraData == 2 || iExtraData == 6)) {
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
            this.mBaseHandler.sendEmptyMessageDelayed(iMessage, iDelayTime);
        } else {
            this.mBaseHandler.sendEmptyMessage(iMessage);
        }
    }

    public void showCarAirWnd() {
        View view;
        if (!this.mIsCarAirShow) {
            EventUtils.sendShowCarAirWndBroadcast(this.mContext, 1);
            this.mCustomerType = this.mProvider.getRecordInteger("Sys_CustomerType", this.mCustomerType);
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) this.mContext.getSystemService("activity")).getRunningTasks(1);
            ComponentName componentName = null;
            if (runningTasks != null && runningTasks.size() > 0) {
                componentName = runningTasks.get(0).topActivity;
            }
            if (componentName != null) {
                this.mTopActClassName = componentName.getClassName();
            } else {
                this.mTopActClassName = "";
            }
            this.wmCarAirParams.y = this.mSystemTitleHeight;
            this.wmCarAirParams.windowAnimations = R.style.sec_down;
            WindowManager windowManager = this.wm;
            if (windowManager != null && (view = this.mCarAirView) != null) {
                windowManager.addView(view, this.wmCarAirParams);
            }
            this.mIsCarAirShow = true;
            if (this.bAccAnimStatus) {
                this.mBaseHandler.sendEmptyMessageDelayed(4168, 600L);
            }
            AnimationDrawable animationDrawable = this.mAnimAirBlowDrawable;
            if (animationDrawable != null && !animationDrawable.isRunning() && !this.bAccAnimStatus) {
                setAirWindModeAnimStart(600);
            }
        }
        this.mBaseHandler.removeMessages(4097);
        this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
    }

    public void updateCarAirWnd() {
        View view;
        if (this.mIsCarAirShow) {
            this.wmCarAirParams.y = this.mSystemTitleHeight;
            this.wmCarAirParams.windowAnimations = R.style.sec_down;
            WindowManager windowManager = this.wm;
            if (windowManager == null || (view = this.mCarAirView) == null) {
                return;
            }
            windowManager.updateViewLayout(view, this.wmCarAirParams);
        }
    }

    public void hideCarAirWnd() {
        View view;
        if (this.mIsCarAirShow) {
            this.mBaseHandler.removeMessages(4168);
            this.mBaseHandler.removeMessages(4169);
            AnimationDrawable animationDrawable = this.mAnimCarDrawable;
            if (animationDrawable != null && animationDrawable.isRunning()) {
                this.mAnimCarDrawable.stop();
            }
            this.mBaseHandler.removeMessages(4170);
            this.mBaseHandler.sendEmptyMessageDelayed(4170, 0L);
            this.mBaseHandler.removeMessages(4100);
            this.mBaseHandler.removeMessages(4097);
            WindowManager windowManager = this.wm;
            if (windowManager != null && (view = this.mCarAirView) != null) {
                windowManager.removeView(view);
            }
            this.mIsCarAirShow = false;
            EventUtils.sendShowCarAirWndBroadcast(this.mContext, 0);
        }
    }

    public void checkTopActivtyChange() {
        int i;
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) this.mContext.getSystemService("activity")).getRunningTasks(1);
        String className = (runningTasks == null || runningTasks.size() <= 0) ? "" : runningTasks.get(0).topActivity.getClassName();
        if (!this.mTopActClassName.equals(className)) {
            if (className.startsWith("com.szchoiceway") || className.startsWith("com.choiceway")) {
                this.mTopActClassName = className;
            } else {
                hideCarAirWnd();
            }
        }
        if (className != null && (i = this.mCarType) != 1 && i != 2 && className.startsWith("com.android.atslcarconsole.MainActivity")) {
            hideCarAirWnd();
        }
        this.mBaseHandler.sendEmptyMessageDelayed(4100, 400L);
    }

    public void WgtSetShowHide(int iResID, boolean bShow) {
        View viewFindViewById;
        View view = this.mCarAirView;
        if (view == null || (viewFindViewById = view.findViewById(iResID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public void SendAck() {
        byte[] bArr = {-1};
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = {13, 8, 0};
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 1);
            mApp.getEvtService().sendCanbusData(bArr2);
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
            Log.i(TAG, "SendCmdLstToCanbus byData: " + EventUtils.bytesToHexString(bArr2));
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            if (this.mAirSupplierID == 5) {
                bArr = new byte[length + 1];
                bArr[0] = 48;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, length);
            } else {
                bArr = new byte[length + 2];
                bArr[0] = 13;
                bArr[1] = 8;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 2, length);
            }
            mApp.getEvtService().sendCanbusData(bArr);
            mApp.setOutputData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendAirCmdToCanbus(byte[] czData) {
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
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 1];
            bArr2[0] = 48;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 1, length);
            mApp.getEvtService().sendCanbusData(bArr2);
            mApp.setOutputData(bArr2);
            Log.i(TAG, "SendAirCmdToCanbus == " + EventUtils.bytesToHexString(bArr));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void setAirWindModeAnimStart(int delaytime) {
        this.mBaseHandler.removeMessages(4169);
        this.mBaseHandler.sendEmptyMessageDelayed(4169, delaytime);
    }

    public void setRotateAnimStart(int id) {
        ImageButton imageButton;
        View view = this.mCarAirView;
        if (view == null || (imageButton = (ImageButton) view.findViewById(id)) == null) {
            return;
        }
        Object drawable = imageButton.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
            animatable.start();
        }
    }

    private void setRotateAnimStop(int id) {
        ImageButton imageButton;
        View view = this.mCarAirView;
        if (view == null || (imageButton = (ImageButton) view.findViewById(id)) == null) {
            return;
        }
        Object drawable = imageButton.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
    }

    public void setAirBtnColor(int id, boolean bBtnSelect) {
        ImageButton imageButton;
        View view = this.mCarAirView;
        if (view == null || (imageButton = (ImageButton) view.findViewById(id)) == null) {
            return;
        }
        if (imageButton instanceof DayNightImageBtnDrawable) {
            ((DayNightImageBtnDrawable) imageButton).onBtnSelect(bBtnSelect);
            return;
        }
        int color = ContextCompat.getColor(this.mContext, getThemeColors(bBtnSelect));
        if (this.mCustomerType == 53 && id == R.id.btnWheelHot && bBtnSelect) {
            boolean z = this.mNightMode;
            color = ContextCompat.getColor(this.mContext, R.color.color_airBtn_select_orange);
        }
        setImageButtonColor(imageButton, color);
    }

    private void setImageButtonColor(ImageButton btn, int color) {
        Drawable drawable;
        if ((btn instanceof DayNightImageBtnDrawable) || (drawable = btn.getDrawable()) == null) {
            return;
        }
        btn.setImageDrawable(tintDrawable(drawable, ColorStateList.valueOf(color)));
    }

    public Drawable tintDrawable(Drawable drawable, ColorStateList colors) {
        Drawable drawableWrap = DrawableCompat.wrap(drawable);
        DrawableCompat.setTintList(drawableWrap, colors);
        return drawableWrap;
    }

    public int getThemeColors(boolean bSelect) {
        if (this.mCustomerType != 53) {
            if (bSelect) {
                return this.mNightMode ? R.color.color_airBtn_select_night : R.color.color_airBtn_select;
            }
            return this.mNightMode ? R.color.color_airBtn_normal_night : R.color.color_airBtn_normal;
        }
        if (bSelect) {
            if (this.mUINumber == 137) {
                return R.color.color_airBtn_select_siyi_ui4;
            }
            boolean z = this.mNightMode;
            return R.color.color_airBtn_select_siyi;
        }
        boolean z2 = this.mNightMode;
        return R.color.color_airBtn_normal_siyi;
    }

    private void initSVGA() {
        SVGAImageView sVGAImageView = this.mSvgaCarAirBlow;
        if (sVGAImageView != null) {
            if (this.mSvgaParser == null) {
                SVGAParser sVGAParser = new SVGAParser(this.mContext);
                this.mSvgaParser = sVGAParser;
                sVGAParser.decodeFromAssets("carair_blow.svga", new SVGAParser.ParseCompletion() { // from class: com.szchoiceway.canbus.Base.BaseCanNew.4
                    @Override // com.opensource.svgaplayer.SVGAParser.ParseCompletion
                    public void onComplete(SVGAVideoEntity videoItem) {
                        Log.i(BaseCanNew.TAG, "onComplete: ");
                        BaseCanNew.this.mSvgaDrawable = new SVGADrawable(videoItem);
                        BaseCanNew.this.mSvgaCarAirBlow.setImageDrawable(BaseCanNew.this.mSvgaDrawable);
                        BaseCanNew.this.mSvgaCarAirBlow.startAnimation();
                    }

                    @Override // com.opensource.svgaplayer.SVGAParser.ParseCompletion
                    public void onError() {
                        Log.i(BaseCanNew.TAG, "onError: ");
                    }
                });
            } else {
                SVGADrawable sVGADrawable = this.mSvgaDrawable;
                if (sVGADrawable != null) {
                    sVGAImageView.setImageDrawable(sVGADrawable);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void controlAni(boolean start) {
        SVGAImageView sVGAImageView = this.mSvgaCarAirBlow;
        if (sVGAImageView != null) {
            if (start) {
                initSVGA();
                this.mSvgaCarAirBlow.startAnimation();
            } else {
                sVGAImageView.stopAnimation(true);
            }
        }
    }

    public void refreshAirUI() {
        if (this.mCarAirView == null) {
            return;
        }
        AirUIRefresh.getInstance().OnRefreshCanAirInfo(this.mCarAirState, this);
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void notifyToRefreshConsole() {
        EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
    }

    public void displayView(int key, boolean needDisplay) {
        View viewFindViewById;
        if (this.mAirButtonMap == null) {
            this.mAirButtonMap = new AirButtonMap();
        }
        int btnIdByKey = this.mAirButtonMap.getBtnIdByKey(key);
        View view = this.mCarAirView;
        if (view == null || (viewFindViewById = view.findViewById(btnIdByKey)) == null) {
            return;
        }
        viewFindViewById.setVisibility(needDisplay ? 0 : 8);
    }

    public int getKeyByBtnId(int id) {
        if (this.mAirButtonMap == null) {
            this.mAirButtonMap = new AirButtonMap();
        }
        return this.mAirButtonMap.getKeyByBtnId(id);
    }

    public int getRefreshTypeTagByKey(int key) {
        AirButtonTag airButtonTag = this.mRefreshTypeMap.get(Integer.valueOf(key));
        if (airButtonTag != null) {
            return airButtonTag.getRefreshTypeTag();
        }
        return 0;
    }

    public View getCarAirView() {
        return this.mCarAirView;
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        intentFilter.addAction(EventUtils.MCU_MSG_MUTE_STATE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.MCU_CAR_CANBUS_AIR_INFO);
        intentFilter.addAction(EventUtils.MCU_CAR_CAN_AIR_REAR_INFO);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_AV_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_CONTACT_NUM);
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.DATE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_START);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_END);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_START_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_END_EVT);
        intentFilter.addAction(EventUtils.ACTION_HOST_MCU_BUTTON_KEY);
        intentFilter.addAction(EventUtils.MCU_KEY_INFOR_ACTION);
        intentFilter.addAction("KSP_PORSCHE_CAR_KEY_KEY");
        intentFilter.addAction("UI_NUM_CHWY_UI4_NAVI_sendCarAirKey");
        intentFilter.addAction("AUTONAVI_STANDARD_BROADCAST_SEND");
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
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
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                BaseCanNew.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                BaseCanNew.this.sendMediaInfoToCan();
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                Log.i(BaseCanNew.TAG, "MCU_MSG_MAIL_VOL MCU_MSG_MAIL_VOL");
                BaseCanNew.this.sendVolInfoToCan();
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                BaseCanNew.this.sendModeInfoToCan();
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                BaseCanNew.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                BaseCanNew.this.handleBTStateEvent();
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_AV_STATUS)) {
                int intExtra = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                String stringExtra = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                BaseCanNew.this.sendBTMusicInforToCan(intExtra, stringExtra != null ? stringExtra : "");
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_CONTACT_NUM)) {
                String stringExtra2 = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                Log.i(BaseCanNew.TAG, "ConTract num 0 = " + stringExtra2);
                String str = stringExtra2 != null ? stringExtra2 : "";
                Log.i(BaseCanNew.TAG, "ConTract num = " + str);
                BaseCanNew.this.handleBTPhoneNumEvent(str);
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                Log.i(BaseCanNew.TAG, "onReceive MCU_CAR_CANBUS_AIR_INFO");
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra != null) {
                    BaseCanNew.this.mBaseHandler.sendMessage(BaseCanNew.this.mBaseHandler.obtainMessage(4096, byteArrayExtra));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CAN_AIR_REAR_INFO)) {
                Log.i(BaseCanNew.TAG, "onReceive MCU_CAR_CAN_AIR_REAR_INFO");
                byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra2 != null) {
                    BaseCanNew.this.mBaseHandler.sendMessage(BaseCanNew.this.mBaseHandler.obtainMessage(4103, byteArrayExtra2));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                BaseCanNew.this.mBaseHandler.removeMessages(4097);
                BaseCanNew.this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(BaseCanNew.TAG, "onReceive WHAT_SHOW_WND");
                BaseCanNew.this.mBaseHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals("android.intent.action.DATE_CHANGED")) {
                Log.i(BaseCanNew.TAG, "onReceive Intent.ACTION_DATE_CHANGED");
                BaseCanNew.this.sendSysRTCTimerToCan();
                return;
            }
            if (action.equals("android.intent.action.TIME_TICK")) {
                Log.i(BaseCanNew.TAG, "onReceive Intent.ACTION_TIME_TICK");
                BaseCanNew.this.sendSysRTCTimerToCan();
                return;
            }
            if (action.equals("android.intent.action.TIME_SET")) {
                Log.i(BaseCanNew.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
                BaseCanNew.this.sendSysRTCTimerToCan();
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT)) {
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_START)) {
                BaseCanNew.this.sendBackcarInfoToCan();
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                BaseCanNew.this.onLocalChange();
                return;
            }
            if (action.equals(EventUtils.ACTION_HOST_MCU_BUTTON_KEY)) {
                int intExtra2 = intent.getIntExtra(EventUtils.EXTRA_HOST_KEY, 0);
                byte byteExtra = intent.getByteExtra(EventUtils.EXTRA_HOST_STATUS_KEY, (byte) 0);
                Log.i(BaseCanNew.TAG, "iKey ikeyState = " + intExtra2 + " | " + ((int) byteExtra));
                BaseCanNew.this.handleMCUButtonKeyEvent(intExtra2, byteExtra);
                return;
            }
            if (action.equals(EventUtils.MCU_KEY_INFOR_ACTION)) {
                BaseCanNew.this.handleMCUKeyEvent(intent.getIntExtra(EventUtils.MCU_KEY_VALUE, 0));
                return;
            }
            if (action.equals("KSP_PORSCHE_CAR_KEY_KEY")) {
                int intExtra3 = intent.getIntExtra("car_key_value", 0);
                Log.i(BaseCanNew.TAG, "keyVlue: " + intExtra3);
                BaseCanNew.this.handleKSPPorscheCarKeyEvent(intExtra3);
                return;
            }
            if (action.equals("AUTONAVI_STANDARD_BROADCAST_SEND")) {
                BaseCanNew.this.handleAUTONAVIInfoEvent(intent);
                return;
            }
            if (action.equals("UI_NUM_CHWY_UI4_NAVI_sendCarAirKey")) {
                byte[] bArr = {-32, 2, 0, 1};
                byte intExtra4 = (byte) intent.getIntExtra("CAN_KEY_CODE", 0);
                bArr[2] = intExtra4;
                BaseCanNew.this.SendCmdLstToCanbus(bArr);
                SystemClock.sleep(50L);
                byte[] bArr2 = {-32, 2, 0, 0};
                bArr2[2] = intExtra4;
                BaseCanNew.this.SendCmdLstToCanbus(bArr2);
                return;
            }
            if (action.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                String stringExtra3 = intent.getStringExtra("reason");
                if ("homekey".equals(stringExtra3) || "recentapps".equals(stringExtra3)) {
                    Log.i(BaseCanNew.TAG, "homekey");
                    if (BaseCanNew.this.mIsCarAirShow) {
                        BaseCanNew.this.mBaseHandler.removeMessages(4097);
                        BaseCanNew.this.mBaseHandler.sendEmptyMessageDelayed(4097, 0L);
                        return;
                    }
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                BaseCanNew.this.handleSendTouchPosEvent(intent);
            }
        }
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
            message.what = BaseCanNew.MSG_REFRESH_COMPASS;
            BaseCanNew.this.mBaseHandler.sendMessage(message);
        }
    }

    public void sendDashboard(DashboardInfo dashboardInfo) {
        boolean zDashboardInfoChanged = dashboardInfoChanged(dashboardInfo);
        Log.i(TAG, "sendDashboard: " + zDashboardInfoChanged);
        if (zDashboardInfoChanged) {
            Intent intent = new Intent(EventUtils.ACTION_DASHBOARDINFO);
            intent.putExtra(EventUtils.EXTRA_DASHBOARDINFO, dashboardInfo);
            if (this.mContext != null) {
                this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
            }
            DashboardUtil.copy(dashboardInfo, this.mOldDashboardInfo);
            Log.i(TAG, "sendDashboard: " + dashboardInfo.toString());
        }
    }

    private boolean dashboardInfoChanged(DashboardInfo dashboardInfo) {
        return !this.mOldDashboardInfo.equals(dashboardInfo);
    }
}
