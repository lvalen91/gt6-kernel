package com.szchoiceway.canbus.Jeep;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.MotionEventCompat;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.szchoiceway.CarAirClickWithVoice;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.CanParase.HeadlightMsg;
import com.szchoiceway.canbus.CanbusRecDataService;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.canbus2.bean.DashboardInfo;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.DashboardUtil;
import com.szchoiceway.utils.MultipleUtils;
import com.szchoiceway.view.DayNightImageBtnDrawable;
import com.szchoiceway.view.DayNightImageButton;
import com.szchoiceway.view.GPSMonitor;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.MediaInfoView;
import com.szchoiceway.view.TempView;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class SPJeepCan extends View implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener, CanbusRecDataService.OnCanProcessCmd {
    public static final byte CAN_ACCESSORY_CMD = 18;
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_AIR_REAR_INFO_CMD_XBS = 81;
    public static final byte CAN_AMBIENT_LIGHT_INFO_CMD_CK = 95;
    public static final byte CAN_AMP_STATE_CMD = 23;
    public static final byte CAN_BACK_LIGHT_INFO_CMD = 20;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAMERA_STATUS_CONFIGURATION_CK = 79;
    public static final byte CAN_CAMERA_STATUS_GONGYANG_INFO_CMD_SIYI = 76;
    public static final byte CAN_CAR_DRIVE_STATUS_INFO_CMD_CK = 82;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 106;
    public static final byte CAN_CAR_TIME_CMD = 38;
    public static final byte CAN_CD_INFO_CMD = 66;
    public static final byte CAN_CD_TEXT_INFO_CMD = 68;
    public static final byte CAN_CD_TIME_INFO_CMD = 67;
    public static final byte CAN_CONSOLE_INFO_CMD = 64;
    public static final byte CAN_CUR_WEEKS_HYBRID_INFO_CK = 85;
    public static final byte CAN_DAQIE_DOOR_INFO_CMD = 6;
    public static final byte CAN_DRIVETRAIN_CMD = 17;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_GYRO_INFO_CK = 77;
    public static final byte CAN_HYBRID_STATUS_INFO_CMD_CK = 83;
    public static final byte CAN_HYBRID_TIMETABLE_CK = 86;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_KEY_LIGHT_STATUS_CMD_XBS = 96;
    public static final byte CAN_MIC_SELECT_INFO_CMD_CK = 93;
    public static final byte CAN_OIL_INFO_CMD = 7;
    public static final byte CAN_OUTSIDE_TEMP_CMD = 39;
    public static final byte CAN_POWER_FLOW_CMD = 19;
    public static final byte CAN_PREV_WEEKS_HYBRID_INFO_CK = 84;
    public static final byte CAN_PWR_AMP_INFO_CMD = 49;
    public static final byte CAN_RADAR_VOLUME_CMD = 80;
    public static final byte CAN_SELECT_TIRE_FILL_ALERT_CK = 78;
    public static final byte CAN_TIRE_FILL_ASSIST_INFO_CMD_XP = 71;
    public static final byte CAN_TURN_LIGHT_INFO_CMD_XP = 65;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD1 = 119;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD2 = 24;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 104;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_VERSION_CMD_DAQIE = 113;
    public static final byte CAN_WHEEL_KEY_CMD = 13;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    public static final byte CAN_XFY_CAR_AIR_INFO_CMD = 85;
    public static final byte CAN_XP_CAR_SPEED_INFO_CMD = 40;
    private static final int MSG_REFRESH_COMPASS = 4167;
    private static final int MSG_REFRESH_GPS_DATA = 4168;
    private static final int MSG_START_ANIM_CAR_EVENT = 4169;
    private static final int MSG_START_ANIM_EVENT = 4170;
    private static final int MSG_STOP_ANIM_EVENT = 4171;
    protected static final String TAG = "SPJeepCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AIR_GY_SIYI_DATA = 4166;
    private static final int WHAT_AIR_REAR_DATA = 4165;
    private static final int WHAT_AMP_STATE = 4153;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4163;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_CONNECT_SRV = 4103;
    private static final int WHAT_CONNETED_CAN_EVT = 4152;
    private static final int WHAT_Chk_LEFT_KEY_DOWN_EVT = 4148;
    private static final int WHAT_Chk_RIGHT_KEY_DOWN_EVT = 4149;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_REQUEST_VERSION_EVT = 4162;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4160;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_CARTYPE_EVT = 4164;
    private static final int WHAT_SEND_CAN_SWC_TYPE_EVT = 4172;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_CAR_TYPE_EVT = 4161;
    private static final int WHAT_SEND_MEDIA_INRO_EVT = 4150;
    private static final int WHAT_SHOW_WND = 4099;
    public static final String ZXW_CAN_AIR_DATA_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT";
    public static final String ZXW_CAN_KEY_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT";
    public static final String ZXW_CAN_KEY_EVT_EXTRA = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA";
    private static int g_byKeyVal;
    private static int iCAN_RECE_BUTTON_FLAG;
    private static int iCanCar_button;
    private static CanApp mApp;
    private static int receive_can_key_time;
    private byte[] BalFalList;
    private double GpsbearOld;
    private boolean bAccAnimStatus;
    private boolean bAntiSlip;
    private boolean bAutoParking;
    private boolean bAutoStartStop;
    private boolean bBarAirOnOff;
    private boolean bECOOff;
    private boolean bFirstRecCarInfo;
    private boolean bFunFootOld;
    private boolean bFunHeadOld;
    private boolean bFunLevelOld;
    private boolean bLaneDeparture;
    private boolean bMoveFanlevelPosition;
    private boolean bPCS;
    private boolean bParkAssist;
    private boolean bPlayStateOld;
    private boolean bSportOn;
    private boolean bSteepSlope;
    private boolean bWheelHotOld;
    private boolean bYouTaiCar;
    public String btSong;
    ByteBuffer bufArray;
    byte byEngineSpeedH;
    byte byEngineSpeedL;
    int downUpState;
    private int iBtnDownCnt;
    private int iCarAirDuration;
    int iCarSpeed;
    int iCurHourTime;
    int iCurMinTime;
    int iCurSecTime;
    int iCurTrack;
    int iOutsideTmpBK;
    public int[] iRadarArray;
    private int iRecAirDate0x55Length;
    int iTotTrack;
    private int iTotalTrackBk;
    int iValidMode;
    byte[] mAirRearData;
    byte[] mAirRearDataOld;
    private int mAirSupplierID;
    private float mAltitude;
    private boolean mAmpState;
    private AnimationDrawable mAnimAirBlowDrawable;
    private AnimationDrawable mAnimCarDrawable;
    private int mBTConnectState;
    private int mBTstateOld;
    private RelativeLayout mBtnAirKey1;
    private RelativeLayout mBtnAirKey2;
    private EventUtils.LongClickThread mBtnDelLongClick;
    private CarAirClickWithVoice mCarAirClickWithVoice;
    private CarAirState mCarAirState;
    private View mCarAirView;
    private int mCarType;
    private int mCarYear;
    private Configuration mConfiguration;
    private float mCurPosX;
    private float mCurPosY;
    private int mCustomerType;
    public DashboardInfo mDashboardInfo;
    boolean mFirstSetSnd;
    private GPSMonitor mGPSMonitor;
    private int mGongYangYear;
    private Handler mHandler;
    public HeadlightMsg mHeadlightMsg;
    private int mHeight;
    private int mHeightPixels;
    boolean mInCanUpgradeMode;
    boolean mInCanUpgradeModebk;
    private boolean mIsCarAirShow;
    private boolean mIsXFYCanBox;
    private JeepClickEvent mJeepClickEvt;
    private float mLatitude;
    private int mLogoType;
    private float mLongitude;
    protected SysInforModule mModel;
    private View.OnKeyListener mMyKeyEvt;
    private View.OnTouchListener mMyTouchEvt;
    private boolean mNightMode;
    private DashboardInfo mOldDashboardInfo;
    private float mPitch;
    private float mPosX;
    private float mPosY;
    protected Handler mProcessHandler;
    private SysProviderOpt mProvider;
    private byte[] mRecAirDataOld;
    private float mRoll;
    int mScreenHeight;
    int mScreenWidth;
    private int mSendNumber;
    private boolean mSiriState;
    private boolean mSpecialEdition;
    public String mStrArtistOld;
    private String mStrTelNum;
    public String mStrTmpOld;
    private SVGAImageView mSvgaCarAirBlow;
    private SVGADrawable mSvgaDrawable;
    private SVGAParser mSvgaParser;
    private int mSystemTitleHeight;
    private SparseArray<View> mSysuiBtnList;
    protected Toast mTip;
    private String mTopActClassName;
    private int mUINumber;
    private int mVWAirBoxPackageNum;
    private boolean mVWAirkeyState;
    private VWClickEvent mVWClickEvt;
    private MediaInfoView mVwMediaInfo;
    private int mWidth;
    private int mWidthPixels;
    int mX;
    int mXpos;
    int mY;
    int mYpos;
    private boolean mbChangeAirUI;
    protected boolean mbExitRecThread;
    private boolean mbTmpUnitC;
    private ImageView mimgCarAirAmin;
    private ImageView mimgCarAirBlowAmin;
    private RelativeLayout mlytDurangoRearAir;
    private WindowManager wm;
    private WindowManager.LayoutParams wmCarAirParams;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public static byte mbyDoorData = 0;
    public static byte mbyDoorDataOld = 0;
    private static int m_iWheelTrackData = 0;
    private static byte[] mAirData = new byte[11];
    private static byte[] m_stBackRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stHeadRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stBackRadarInfoOld = null;
    private static byte[] m_stHeadRadarInfoOld = null;
    private static byte[] mAirDataold = new byte[11];
    private static boolean bFirstRecAir = true;
    private static boolean bFirstPowerOn = true;
    public static byte mbyTurnRightData = 0;
    public static byte mbyTurnRightDataOld = 0;
    public static int iClickNum = 0;

    public static int BIT_OFF(int val, int pos) {
        return val & (~(1 << pos));
    }

    public static int BIT_ON(int val, int pos) {
        return val | (1 << pos);
    }

    public int read_bit(int Data, int pos) {
        int i = 1 << pos;
        return (Data & i) == i ? 1 : 0;
    }

    static /* synthetic */ int access$5708() {
        int i = receive_can_key_time;
        receive_can_key_time = i + 1;
        return i;
    }

    public SPJeepCan(Context context) {
        int i;
        super(context);
        this.mSysuiBtnList = new SparseArray<>();
        this.mJeepClickEvt = new JeepClickEvent();
        this.mVWClickEvt = new VWClickEvent();
        this.mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
        this.mBtnDelLongClick = null;
        this.mModel = new SysInforModule();
        this.mAirRearData = new byte[4];
        this.mAirRearDataOld = new byte[4];
        this.mbExitRecThread = false;
        this.mProcessHandler = null;
        this.bufArray = ByteBuffer.wrap(new byte[512]);
        this.iOutsideTmpBK = 0;
        this.iCarSpeed = 0;
        this.byEngineSpeedH = (byte) 0;
        this.byEngineSpeedL = (byte) 0;
        this.wmCarAirParams = new WindowManager.LayoutParams();
        this.wm = null;
        this.mCarAirView = null;
        this.mIsCarAirShow = false;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mWidthPixels = 0;
        this.mHeightPixels = 0;
        this.mProvider = null;
        this.mCarType = 0;
        this.mTopActClassName = "";
        this.mBTConnectState = 0;
        this.mCustomerType = 0;
        this.iRadarArray = new int[7];
        this.mAirSupplierID = 0;
        this.iTotalTrackBk = 0;
        this.iBtnDownCnt = 0;
        this.mIsXFYCanBox = false;
        this.BalFalList = new byte[]{1, 2, 3, 4, 5, 7, 8, 10, 11, 12, 13, 14, 17, 18, 19};
        this.iCurTrack = 0;
        this.iTotTrack = 0;
        this.iCurSecTime = 0;
        this.iCurMinTime = 0;
        this.iCurHourTime = 0;
        this.iValidMode = 0;
        this.mInCanUpgradeMode = false;
        this.mInCanUpgradeModebk = false;
        this.mVWAirBoxPackageNum = 0;
        this.mFirstSetSnd = true;
        this.mTip = null;
        this.mLogoType = 0;
        this.mbTmpUnitC = true;
        this.bYouTaiCar = false;
        this.mSendNumber = 0;
        this.mAmpState = false;
        this.mSpecialEdition = false;
        this.mStrTmpOld = "";
        this.btSong = "";
        this.mStrTelNum = "";
        this.mStrArtistOld = "";
        this.mBTstateOld = -1;
        this.bBarAirOnOff = true;
        this.mUINumber = 0;
        this.mbChangeAirUI = false;
        this.mSiriState = false;
        this.mGongYangYear = 0;
        this.GpsbearOld = 0.0d;
        this.mCarAirState = CarAirState.getCarAirStateInstance();
        this.mlytDurangoRearAir = null;
        this.bMoveFanlevelPosition = true;
        this.mCarYear = 0;
        this.mHeadlightMsg = null;
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
        this.bAutoStartStop = false;
        this.bAntiSlip = false;
        this.bParkAssist = false;
        this.bSteepSlope = false;
        this.bECOOff = false;
        this.bFirstRecCarInfo = true;
        this.bWheelHotOld = false;
        this.bSportOn = false;
        this.bPCS = false;
        this.bAutoParking = false;
        this.bLaneDeparture = false;
        this.mLongitude = 0.0f;
        this.mLatitude = 0.0f;
        this.mAltitude = 0.0f;
        this.mPitch = 0.0f;
        this.mRoll = 0.0f;
        this.mBtnAirKey1 = null;
        this.mBtnAirKey2 = null;
        this.bPlayStateOld = false;
        this.mVwMediaInfo = null;
        this.mimgCarAirAmin = null;
        this.mimgCarAirBlowAmin = null;
        this.mAnimCarDrawable = null;
        this.mAnimAirBlowDrawable = null;
        this.iCarAirDuration = 0;
        this.bAccAnimStatus = true;
        this.iRecAirDate0x55Length = 0;
        this.mRecAirDataOld = new byte[8];
        this.mSvgaParser = null;
        this.mSvgaDrawable = null;
        this.mPosX = 0.0f;
        this.mPosY = 0.0f;
        this.mCurPosX = 0.0f;
        this.mCurPosY = 0.0f;
        this.mMyKeyEvt = new View.OnKeyListener() { // from class: com.szchoiceway.canbus.Jeep.SPJeepCan.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (keyCode != 4) {
                    return true;
                }
                SPJeepCan.this.mHandler.sendEmptyMessage(4097);
                return true;
            }
        };
        this.mMyTouchEvt = new View.OnTouchListener() { // from class: com.szchoiceway.canbus.Jeep.SPJeepCan.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                int action = event.getAction();
                if (action == 0) {
                    SPJeepCan.this.mPosX = event.getX();
                    SPJeepCan.this.mPosY = event.getY();
                    return false;
                }
                if (action != 1) {
                    if (action != 2) {
                        return false;
                    }
                    SPJeepCan.this.mCurPosX = event.getX();
                    SPJeepCan.this.mCurPosY = event.getY();
                    return false;
                }
                SPJeepCan.this.mCurPosX = event.getX();
                SPJeepCan.this.mCurPosY = event.getY();
                Log.i(SPJeepCan.TAG, "mCarAirView mCurPosX = " + SPJeepCan.this.mCurPosX + ", mCurPosY = " + SPJeepCan.this.mCurPosY);
                if (SPJeepCan.this.mCurPosY - SPJeepCan.this.mPosY > 0.0f && Math.abs(SPJeepCan.this.mCurPosY - SPJeepCan.this.mPosY) > 250.0f) {
                    Log.i(SPJeepCan.TAG, "向下滑動");
                    if (!SPJeepCan.this.mIsCarAirShow) {
                        return false;
                    }
                    SPJeepCan.this.mHandler.removeMessages(4097);
                    SPJeepCan.this.mHandler.sendEmptyMessageDelayed(4097, 0L);
                    return false;
                }
                if (SPJeepCan.this.mCurPosY - SPJeepCan.this.mPosY < 0.0f && Math.abs(SPJeepCan.this.mCurPosY - SPJeepCan.this.mPosY) > 250.0f) {
                    Log.i(SPJeepCan.TAG, "向上滑动");
                    return false;
                }
                if (SPJeepCan.this.mCurPosX - SPJeepCan.this.mPosX > 0.0f && Math.abs(SPJeepCan.this.mCurPosX - SPJeepCan.this.mPosX) > 250.0f) {
                    Log.i(SPJeepCan.TAG, "向右滑动");
                    return false;
                }
                if (SPJeepCan.this.mCurPosX - SPJeepCan.this.mPosX >= 0.0f || Math.abs(SPJeepCan.this.mCurPosX - SPJeepCan.this.mPosX) <= 250.0f) {
                    return false;
                }
                Log.i(SPJeepCan.TAG, "向左滑动");
                return false;
            }
        };
        this.mVWAirkeyState = true;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.SPJeepCan.4
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i2;
                int i3 = message.what;
                if (i3 == 4096) {
                    if (SPJeepCan.this.mCarType != 98) {
                        if (SPJeepCan.this.mCarType != 48 && SPJeepCan.this.mCarType != 47 && SPJeepCan.this.mCarType != 282 && SPJeepCan.this.mCarType != 346) {
                            if (SPJeepCan.this.mAirSupplierID == 12) {
                                i2 = 97;
                                if (SPJeepCan.this.mLogoType != 97) {
                                }
                            } else {
                                i2 = 97;
                            }
                            if (SPJeepCan.this.mAirSupplierID != 18 || (SPJeepCan.this.mLogoType != i2 && SPJeepCan.this.mLogoType != 210 && SPJeepCan.this.mLogoType != 212)) {
                                if (!SPJeepCan.this.mSpecialEdition || SPJeepCan.this.bBarAirOnOff) {
                                    if ((SPJeepCan.this.mCustomerType == 53 && SPJeepCan.this.mGongYangYear == 1) || (SPJeepCan.this.mCustomerType == 13 && SPJeepCan.this.mHeightPixels == 1280)) {
                                        SPJeepCan.this.OnRefreshCanAirInfo();
                                        return;
                                    }
                                    byte[] bArr = (byte[]) message.obj;
                                    if (bArr == null) {
                                        SPJeepCan.this.refreshCamryAirInfor();
                                        return;
                                    } else {
                                        SPJeepCan.this.refreshCamryAirInfor(bArr);
                                        return;
                                    }
                                }
                                SPJeepCan.this.OnRefreshCanAirInfo();
                                return;
                            }
                        }
                        SPJeepCan.this.OnRefreshCanAirInfo();
                        return;
                    }
                    if (SPJeepCan.this.mCustomerType != 13 || SPJeepCan.this.mCarType != 98) {
                        if ((SPJeepCan.this.mCustomerType != 10 && SPJeepCan.this.mUINumber != 65 && SPJeepCan.this.mUINumber != 66) || (SPJeepCan.this.mLogoType != 210 && SPJeepCan.this.mLogoType != 212 && SPJeepCan.this.mLogoType != 211 && SPJeepCan.this.mLogoType != 213)) {
                            if (SPJeepCan.this.mAirSupplierID == 4) {
                                byte[] bArr2 = (byte[]) message.obj;
                                if (bArr2 == null) {
                                    SPJeepCan.this.refreshCamryAirInfor();
                                    return;
                                } else {
                                    SPJeepCan.this.refreshCamryAirInfor(bArr2);
                                    return;
                                }
                            }
                            SPJeepCan.this.OnRefreshCanAirInfo();
                            return;
                        }
                        byte[] bArr3 = (byte[]) message.obj;
                        if (bArr3 == null) {
                            SPJeepCan.this.refreshCamryAirInfor();
                            return;
                        } else {
                            SPJeepCan.this.refreshCamryAirInfor(bArr3);
                            return;
                        }
                    }
                    if (SPJeepCan.this.mAirSupplierID == 4) {
                        byte[] bArr4 = (byte[]) message.obj;
                        if (bArr4 == null) {
                            SPJeepCan.this.refreshCamryAirInfor();
                            return;
                        } else {
                            SPJeepCan.this.refreshCamryAirInfor(bArr4);
                            return;
                        }
                    }
                    SPJeepCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i3 == 4097) {
                    Log.i(SPJeepCan.TAG, "WHAT_AUTO_EXIT");
                    SPJeepCan.this.hideCarAirWnd();
                    return;
                }
                if (i3 == SPJeepCan.WHAT_HIDE_AIR_WND) {
                    Log.i(SPJeepCan.TAG, "Hide Air Wnd");
                    return;
                }
                if (i3 == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, SPJeepCan.mbyDoorData);
                    SPJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    if (SPJeepCan.this.mUINumber != 10022) {
                        SPJeepCan.this.mHandler.removeMessages(4146);
                        SPJeepCan.this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
                        return;
                    }
                    return;
                }
                if (i3 == SPJeepCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    SPJeepCan.this.sendQToCan((byte) 41, (byte) -1);
                    SPJeepCan.this.mHandler.removeMessages(SPJeepCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                    SPJeepCan.this.mHandler.sendEmptyMessageDelayed(SPJeepCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                    if (SPJeepCan.bFirstPowerOn) {
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                        boolean unused = SPJeepCan.bFirstPowerOn = false;
                        if (SPJeepCan.this.mCustomerType == 4 || SPJeepCan.this.mCustomerType == 61) {
                            byte[] bArr5 = {-54, 2, 84, 0};
                            if (SPJeepCan.this.mLogoType == 210 || SPJeepCan.this.mLogoType == 212) {
                                if (SPJeepCan.this.mGongYangYear == 1 && SPJeepCan.this.mLogoType == 212) {
                                    bArr5[3] = 1;
                                } else if (SPJeepCan.this.mGongYangYear == 2) {
                                    bArr5[2] = 1;
                                    bArr5[3] = 32;
                                } else if (SPJeepCan.this.mGongYangYear == 3) {
                                    bArr5[2] = 1;
                                    bArr5[3] = 64;
                                } else {
                                    bArr5[3] = 0;
                                }
                            } else if (SPJeepCan.this.mLogoType == 211) {
                                if (SPJeepCan.this.mGongYangYear == 2) {
                                    bArr5[2] = 0;
                                    bArr5[3] = 32;
                                } else if (SPJeepCan.this.mGongYangYear == 3) {
                                    bArr5[2] = 0;
                                    bArr5[3] = 64;
                                } else {
                                    bArr5[3] = 1;
                                }
                            } else if (SPJeepCan.this.mLogoType == 261) {
                                bArr5[2] = 0;
                                bArr5[3] = 16;
                            } else if (SPJeepCan.this.mLogoType == 97) {
                                bArr5[2] = 1;
                                bArr5[3] = 64;
                            } else if (SPJeepCan.this.mLogoType == 98) {
                                bArr5[2] = 0;
                                bArr5[3] = 64;
                            } else if (SPJeepCan.this.mCarType == 282 || SPJeepCan.this.mCarType == 346) {
                                if (SPJeepCan.this.mCarYear == 1) {
                                    bArr5[2] = 0;
                                } else {
                                    bArr5[2] = 1;
                                }
                                bArr5[3] = 96;
                            }
                            SPJeepCan.this.SendCmdLstToCanbus(bArr5);
                        } else {
                            byte[] bArr6 = {-54, 2, 0, 0};
                            if (SPJeepCan.this.mLogoType == 210) {
                                bArr6[2] = 0;
                            } else if (SPJeepCan.this.mLogoType == 212) {
                                bArr6[2] = 1;
                            } else {
                                bArr6[2] = 2;
                            }
                            int i4 = SPJeepCan.this.mGongYangYear;
                            if (i4 == 0) {
                                bArr6[3] = 18;
                            } else if (i4 == 1) {
                                bArr6[3] = 19;
                            } else if (i4 == 2) {
                                bArr6[3] = 20;
                            } else if ((i4 == 3 || i4 == 4) && SPJeepCan.this.mCustomerType == 13) {
                                bArr6[3] = 19;
                            }
                            SPJeepCan.this.SendCmdLstToCanbus(bArr6);
                        }
                        if (SPJeepCan.this.mCarType == 282 || SPJeepCan.this.mCarType == 346) {
                            if (SPJeepCan.this.mAirSupplierID == 25) {
                                byte[] bArr7 = {-54, 2, 0, 48};
                                if (SPJeepCan.this.mCarYear == 1) {
                                    bArr7[2] = 0;
                                } else {
                                    bArr7[2] = 1;
                                }
                                SPJeepCan.this.SendCmdLstToCanbus(bArr7);
                            } else if (SPJeepCan.this.mAirSupplierID == 18) {
                                byte[] bArr8 = {-54, 2, 0, 18};
                                if (SPJeepCan.this.mCarYear == 1) {
                                    bArr8[2] = 2;
                                }
                                SPJeepCan.this.SendCmdLstToCanbus(bArr8);
                            } else {
                                byte[] bArr9 = {-58, 2, 69, 0};
                                if (SPJeepCan.this.mCarYear == 1 || SPJeepCan.this.mCarYear == 2) {
                                    bArr9[3] = 0;
                                } else {
                                    bArr9[3] = 1;
                                }
                                SPJeepCan.this.SendCmdLstToCanbus(bArr9);
                            }
                        }
                        if (SPJeepCan.this.mAirSupplierID == 18 && (SPJeepCan.this.mLogoType == 97 || SPJeepCan.this.mLogoType == 98)) {
                            byte[] bArr10 = {-54, 2, 0, 18};
                            if (SPJeepCan.this.mCarYear == 1) {
                                bArr10[2] = 2;
                            }
                            SPJeepCan.this.SendCmdLstToCanbus(bArr10);
                        }
                        SPJeepCan.this.sendQToCan((byte) 36, (byte) -1);
                        SPJeepCan.this.sendQToCan((byte) 33, (byte) -1);
                        SPJeepCan.this.sendQToCan((byte) 39, (byte) -1);
                        SPJeepCan.this.sendQToCan((byte) 35, (byte) -1);
                        SPJeepCan.this.sendQToCan((byte) -1, (byte) -1);
                        SPJeepCan.this.sendQToCan((byte) 76, (byte) -1);
                        if (SPJeepCan.this.mAirSupplierID == 25) {
                            SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-112, 2, 95, 0});
                            SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-112, 2, 77, 0});
                            SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-112, 2, 78, 0});
                            SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-112, 2, 79, 0});
                        }
                        if (SPJeepCan.this.mAirSupplierID == 12 || SPJeepCan.this.mAirSupplierID == 4) {
                            SPJeepCan.this.LoadSiyiCanSndSet();
                            SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 9, SPJeepCan.m_stBasicInfo.bySpeed});
                            SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 10, SPJeepCan.m_stBasicInfo.bSurround_Sound ? (byte) 1 : (byte) 0});
                            SPJeepCan.this.sendMSGToCan();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i3 == 4152) {
                    SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    return;
                }
                if (i3 != 4153) {
                    switch (i3) {
                        case 4099:
                            SPJeepCan.this.showCarAirWnd();
                            SPJeepCan.this.mHandler.sendEmptyMessageDelayed(4096, 20L);
                            break;
                        case 4100:
                            SPJeepCan.this.checkTopActivtyChange();
                            break;
                        case 4101:
                            View unused2 = SPJeepCan.this.mCarAirView;
                            break;
                        case 4102:
                            SPJeepCan.this.updateCarAirWnd();
                            break;
                        default:
                            switch (i3) {
                                case 4160:
                                    SPJeepCan.this.sendSysRTCTimerToBGDAQIECan();
                                    SPJeepCan.this.mHandler.removeMessages(4160);
                                    SPJeepCan.this.mHandler.sendEmptyMessageDelayed(4160, 1000L);
                                    break;
                                case SPJeepCan.WHAT_SEND_CAR_TYPE_EVT /* 4161 */:
                                    if (SPJeepCan.this.mCustomerType == 4 || SPJeepCan.this.mCustomerType == 61) {
                                        if (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 261 || SPJeepCan.this.mCarType == 282 || SPJeepCan.this.mCarType == 346) {
                                            byte[] bArr11 = {-54, 2, 0, 84};
                                            if (SPJeepCan.this.mLogoType == 261) {
                                                bArr11[3] = 16;
                                            } else if (SPJeepCan.this.mCarType == 282) {
                                                if (SPJeepCan.this.mCarYear == 1) {
                                                    bArr11[2] = 0;
                                                } else {
                                                    bArr11[2] = 1;
                                                }
                                                bArr11[3] = 96;
                                            } else if (SPJeepCan.this.mLogoType == 97) {
                                                bArr11[2] = 1;
                                                bArr11[3] = 64;
                                            } else if (SPJeepCan.this.mLogoType == 98) {
                                                bArr11[2] = 0;
                                                bArr11[3] = 64;
                                            } else if (SPJeepCan.this.mGongYangYear == 2) {
                                                bArr11[2] = 0;
                                                bArr11[3] = 32;
                                            } else if (SPJeepCan.this.mGongYangYear == 3) {
                                                bArr11[2] = 0;
                                                bArr11[3] = 64;
                                            } else {
                                                bArr11[2] = 1;
                                            }
                                            SPJeepCan.this.SendCmdLstToCanbus(bArr11);
                                            SPJeepCan.this.mHandler.removeMessages(SPJeepCan.WHAT_SEND_CAR_TYPE_EVT);
                                            SPJeepCan.this.mHandler.sendEmptyMessageDelayed(SPJeepCan.WHAT_SEND_CAR_TYPE_EVT, 3000L);
                                        }
                                    }
                                    break;
                                case SPJeepCan.WHAT_REQUEST_VERSION_EVT /* 4162 */:
                                    SPJeepCan.this.sendQToCan((byte) 48, (byte) -1);
                                    SPJeepCan.this.sendVWAirKey(7);
                                    SPJeepCan.this.mHandler.removeMessages(SPJeepCan.WHAT_REQUEST_VERSION_EVT);
                                    SPJeepCan.this.mHandler.sendEmptyMessageDelayed(SPJeepCan.WHAT_REQUEST_VERSION_EVT, 10000L);
                                    break;
                                case SPJeepCan.WHAT_CAN_CAR_CONSOLE_EVT /* 4163 */:
                                    SPJeepCan.this.OnStartActivity();
                                    break;
                                case SPJeepCan.WHAT_SEND_CAN_CARTYPE_EVT /* 4164 */:
                                    if (SPJeepCan.this.mCarType != 282 && SPJeepCan.this.mAirSupplierID != 18) {
                                        int recordInteger = SPJeepCan.this.mProvider.getRecordInteger("Sys_LogoType", SPJeepCan.this.mLogoType);
                                        if (recordInteger != SPJeepCan.this.mLogoType) {
                                            SPJeepCan sPJeepCan = SPJeepCan.this;
                                            sPJeepCan.mGongYangYear = sPJeepCan.mProvider.getRecordInteger(SysProviderOpt.SYS_DODGE_RAM_YEAR_KEY, 0);
                                            SPJeepCan.this.mLogoType = recordInteger;
                                            Log.i(SPJeepCan.TAG, "WHAT_SEND_CAN_CARTYPE_EVT mLogoType = " + SPJeepCan.this.mLogoType);
                                            byte[] bArr12 = {-54, 2, 0, 0};
                                            if (SPJeepCan.this.mLogoType == 210) {
                                                bArr12[2] = 0;
                                            } else if (SPJeepCan.this.mLogoType == 212) {
                                                bArr12[2] = 1;
                                            } else {
                                                bArr12[2] = 2;
                                            }
                                            int i5 = SPJeepCan.this.mGongYangYear;
                                            if (i5 == 0) {
                                                bArr12[3] = 18;
                                            } else if (i5 == 1) {
                                                bArr12[3] = 19;
                                            } else if (i5 == 2) {
                                                bArr12[3] = 20;
                                            }
                                            SPJeepCan.this.SendCmdLstToCanbus(bArr12);
                                        }
                                        SPJeepCan.this.mHandler.removeMessages(SPJeepCan.WHAT_SEND_CAN_CARTYPE_EVT);
                                        SPJeepCan.this.mHandler.sendEmptyMessageDelayed(SPJeepCan.WHAT_SEND_CAN_CARTYPE_EVT, 2000L);
                                        break;
                                    }
                                    break;
                                case SPJeepCan.WHAT_AIR_REAR_DATA /* 4165 */:
                                    SPJeepCan.this.refreshCarRearAirInfor((byte[]) message.obj);
                                    break;
                                case SPJeepCan.WHAT_AIR_GY_SIYI_DATA /* 4166 */:
                                    SPJeepCan.this.OnRefreshCanAirGYSiyiInfo();
                                    break;
                                case SPJeepCan.MSG_REFRESH_COMPASS /* 4167 */:
                                    double dDoubleValue = ((Double) message.obj).doubleValue();
                                    byte[] bArr13 = {-55, 2, -80, 0};
                                    if (dDoubleValue <= 15.0d || dDoubleValue >= 345.0d) {
                                        bArr13[2] = 0;
                                    } else if (dDoubleValue > 15.0d && dDoubleValue < 75.0d) {
                                        bArr13[2] = 8;
                                    } else if (dDoubleValue >= 75.0d && dDoubleValue <= 105.0d) {
                                        bArr13[2] = 16;
                                    } else if (dDoubleValue > 105.0d && dDoubleValue < 165.0d) {
                                        bArr13[2] = 24;
                                    } else if (dDoubleValue >= 165.0d && dDoubleValue <= 195.0d) {
                                        bArr13[2] = 32;
                                    } else if (dDoubleValue > 195.0d && dDoubleValue < 255.0d) {
                                        bArr13[2] = 40;
                                    } else if (dDoubleValue >= 255.0d && dDoubleValue <= 285.0d) {
                                        bArr13[2] = 48;
                                    } else if (dDoubleValue <= 285.0d || dDoubleValue >= 345.0d) {
                                        bArr13[2] = 64;
                                    } else {
                                        bArr13[2] = 56;
                                    }
                                    SPJeepCan.this.SendCmdLstToCanbus(bArr13);
                                    removeMessages(SPJeepCan.MSG_REFRESH_COMPASS);
                                    Message messageObtainMessage = obtainMessage();
                                    messageObtainMessage.what = SPJeepCan.MSG_REFRESH_COMPASS;
                                    messageObtainMessage.obj = Double.valueOf(dDoubleValue);
                                    sendMessageDelayed(messageObtainMessage, 2000L);
                                    break;
                                case 4168:
                                    if (SPJeepCan.this.mAirSupplierID == 25) {
                                        byte[] bArr14 = {-51, 12, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
                                        if (SPJeepCan.this.mLongitude > 0.0f) {
                                            bArr14[2] = (byte) ((SPJeepCan.this.mLongitude * 3600.0f) % 60.0f);
                                        } else {
                                            bArr14[2] = (byte) (((byte) ((SPJeepCan.this.mLongitude * 3600.0f) % 60.0f)) | 128);
                                        }
                                        bArr14[3] = (byte) ((SPJeepCan.this.mLongitude * 60.0f) % 60.0f);
                                        bArr14[4] = (byte) SPJeepCan.this.mLongitude;
                                        if (SPJeepCan.this.mLatitude > 0.0f) {
                                            bArr14[5] = (byte) ((SPJeepCan.this.mLatitude * 3600.0f) % 60.0f);
                                        } else {
                                            bArr14[5] = (byte) (((byte) ((SPJeepCan.this.mLatitude * 3600.0f) % 60.0f)) | 128);
                                        }
                                        bArr14[6] = (byte) ((SPJeepCan.this.mLongitude * 60.0f) % 60.0f);
                                        bArr14[7] = (byte) SPJeepCan.this.mLongitude;
                                        bArr14[8] = (byte) ((((int) SPJeepCan.this.mAltitude) << 8) & 255);
                                        bArr14[9] = (byte) (((int) SPJeepCan.this.mAltitude) & 255);
                                        bArr14[10] = (byte) ((((int) SPJeepCan.this.mPitch) << 8) & 255);
                                        bArr14[11] = (byte) (((int) SPJeepCan.this.mPitch) & 255);
                                        bArr14[12] = (byte) ((((int) SPJeepCan.this.mRoll) << 8) & 255);
                                        bArr14[13] = (byte) (((int) SPJeepCan.this.mRoll) & 255);
                                        SPJeepCan.this.SendCmdLstToCanbus(bArr14);
                                    }
                                    break;
                                case 4169:
                                    if (SPJeepCan.this.mAnimCarDrawable != null && !SPJeepCan.this.mAnimCarDrawable.isRunning() && SPJeepCan.this.bAccAnimStatus) {
                                        SPJeepCan.this.bAccAnimStatus = false;
                                        SPJeepCan.this.mAnimCarDrawable.start();
                                        SPJeepCan sPJeepCan2 = SPJeepCan.this;
                                        sPJeepCan2.setAirWindModeAnimStart(sPJeepCan2.iCarAirDuration);
                                        break;
                                    }
                                    break;
                                case 4170:
                                    if (SPJeepCan.this.mAnimCarDrawable != null && SPJeepCan.this.mAnimCarDrawable.isRunning()) {
                                        SPJeepCan.this.mAnimCarDrawable.stop();
                                    }
                                    if (SPJeepCan.this.mCarAirState.bFunDirectLevel || SPJeepCan.this.mCarAirState.bFunDirectHead || SPJeepCan.this.mCarAirState.bFunDirectFoot) {
                                        if (SPJeepCan.this.mimgCarAirBlowAmin != null) {
                                            SPJeepCan.this.mimgCarAirBlowAmin.setVisibility(0);
                                        }
                                        if (SPJeepCan.this.mAnimAirBlowDrawable != null && !SPJeepCan.this.mAnimAirBlowDrawable.isRunning()) {
                                            SPJeepCan.this.mAnimAirBlowDrawable.start();
                                        }
                                        if (SPJeepCan.this.mSvgaCarAirBlow != null) {
                                            SPJeepCan.this.mSvgaCarAirBlow.setVisibility(0);
                                        }
                                        SPJeepCan.this.controlAni(true);
                                    } else {
                                        if (SPJeepCan.this.mimgCarAirBlowAmin != null) {
                                            SPJeepCan.this.mimgCarAirBlowAmin.setVisibility(8);
                                        }
                                        if (SPJeepCan.this.mSvgaCarAirBlow != null) {
                                            SPJeepCan.this.mSvgaCarAirBlow.setVisibility(8);
                                        }
                                        SPJeepCan.this.controlAni(false);
                                    }
                                    removeMessages(SPJeepCan.MSG_STOP_ANIM_EVENT);
                                    sendEmptyMessageDelayed(SPJeepCan.MSG_STOP_ANIM_EVENT, 3000L);
                                    break;
                                case SPJeepCan.MSG_STOP_ANIM_EVENT /* 4171 */:
                                    if (SPJeepCan.this.mAnimAirBlowDrawable != null && SPJeepCan.this.mAnimAirBlowDrawable.isRunning()) {
                                        SPJeepCan.this.mAnimAirBlowDrawable.stop();
                                        break;
                                    }
                                    break;
                                case SPJeepCan.WHAT_SEND_CAN_SWC_TYPE_EVT /* 4172 */:
                                    if (SPJeepCan.this.mCustomerType == 53) {
                                        if (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210) {
                                            SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-53, 1, (byte) SPJeepCan.this.mProvider.getRecordInteger(SysProviderOpt.CAN_CAR_GONGYANG_SWC_TYPE_KEY, 0)});
                                            removeMessages(SPJeepCan.WHAT_SEND_CAN_SWC_TYPE_EVT);
                                            sendEmptyMessageDelayed(SPJeepCan.WHAT_SEND_CAN_SWC_TYPE_EVT, 5000L);
                                        }
                                    }
                                    break;
                            }
                            break;
                    }
                    return;
                }
                SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 1, 1});
                if (SPJeepCan.this.mLogoType == 97 || SPJeepCan.this.mLogoType == 98) {
                    SPJeepCan.this.sendQToCan((byte) 40, (byte) -1);
                }
                SPJeepCan.this.mHandler.sendEmptyMessageDelayed(4153, 1000L);
            }
        };
        this.bFunHeadOld = false;
        this.bFunLevelOld = false;
        this.bFunFootOld = false;
        this.mDashboardInfo = new DashboardInfo();
        this.mOldDashboardInfo = new DashboardInfo();
        CanApp canApp = (CanApp) context;
        mApp = canApp;
        this.mProvider = canApp.getProvider();
        this.mCarType = 0;
        this.mCustomerType = 0;
        this.mCustomerType = mApp.getmCustomerType();
        this.mUINumber = this.mProvider.getRecordInteger("Sys_UINumber", this.mUINumber);
        this.mCarType = mApp.getCanCarType();
        this.mLogoType = mApp.getLogoType();
        this.mAirSupplierID = 0;
        this.mAirSupplierID = mApp.getAirSupplierID();
        this.mbTmpUnitC = this.mProvider.getRecordBoolean("Sys_Tmp_Unit_set", this.mbTmpUnitC);
        this.bYouTaiCar = this.mProvider.getRecordBoolean("Sys_YouTai_Car_Set", this.bYouTaiCar);
        this.mSpecialEdition = this.mProvider.getRecordBoolean(SysProviderOpt.SET_SPECIAL_EDITION_KEY, false);
        this.bBarAirOnOff = this.mProvider.getRecordBoolean("Sys_BarAirShow_Set", this.bBarAirOnOff);
        this.mbChangeAirUI = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_CHANGE_AIR_UI_KEY, this.mbChangeAirUI);
        this.mGongYangYear = this.mProvider.getRecordInteger(SysProviderOpt.SYS_DODGE_RAM_YEAR_KEY, 0);
        this.mCarYear = this.mProvider.getRecordInteger("Sys_CarInfor_ID", this.mCarYear);
        this.mSystemTitleHeight = mApp.getStatusBarHeight();
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 1;
        iArr[2] = 30;
        iArr[3] = 40;
        iArr[4] = 60;
        iArr[5] = 80;
        iArr[6] = 110;
        this.mCarAirClickWithVoice = new CarAirClickWithVoice(this.mContext);
        CanbusRecDataService.setOnCanProcessCmd(this);
        this.mConfiguration = new Configuration(getResources().getConfiguration());
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(4153, 3000L);
        this.mHandler.sendEmptyMessageDelayed(4160, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_VERSION_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_CARTYPE_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SWC_TYPE_EVT, 2100L);
        int i2 = this.mCustomerType;
        if ((i2 == 4 || i2 == 61) && ((i = this.mLogoType) == 211 || i == 261)) {
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAR_TYPE_EVT, 3000L);
        }
        this.mHeadlightMsg = new HeadlightMsg(this.mContext);
        GPSMonitors gPSMonitors = new GPSMonitors();
        this.mGPSMonitor = gPSMonitors;
        gPSMonitors.GPSMonitor(this.mContext);
        Log.i(TAG, "***SPJeepCan****");
    }

    @Override // com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        CarAirClickWithVoice carAirClickWithVoice = this.mCarAirClickWithVoice;
        if (carAirClickWithVoice != null) {
            carAirClickWithVoice.unregisterReceiver();
        }
        unregisterReceiver();
        MediaInfoView mediaInfoView = this.mVwMediaInfo;
        if (mediaInfoView != null) {
            mediaInfoView.stopMediaInfo();
        }
        GPSMonitor gPSMonitor = this.mGPSMonitor;
        if (gPSMonitor != null) {
            gPSMonitor.releaseGPSResource();
        }
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void setAccSleepStatus(int iStatus) {
        Log.i(TAG, "setAccSleepStatus = " + iStatus);
        if (iStatus == 1) {
            bFirstPowerOn = true;
            bFirstRecAir = true;
            this.bFirstRecCarInfo = true;
            SendCmdLstToCanbus(new byte[]{-127, 1, 1});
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

    @Override // com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onStartActivity(int iMode) {
        Log.i(TAG, "onStartActivity = " + iMode);
        this.mHandler.removeMessages(WHAT_CAN_CAR_CONSOLE_EVT);
        this.mHandler.sendEmptyMessage(WHAT_CAN_CAR_CONSOLE_EVT);
    }

    @Override // com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void processCmd(byte[] byData) {
        try {
            Handler handler = this.mProcessHandler;
            if (handler != null) {
                this.mProcessHandler.sendMessage(handler.obtainMessage(0, byData));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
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
            this.mHandler.sendEmptyMessage(4096);
            bFirstPowerOn = true;
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 500L);
        }
    }

    private void initCarAirWnd() {
        int i;
        MultipleUtils.setCustomDensity(null, getResources(), 1);
        this.mNightMode = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        Log.i(TAG, "init mUINumber: " + this.mUINumber + ", mNightMode = " + this.mNightMode);
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.wm.getDefaultDisplay().getRealMetrics(displayMetrics);
        Log.i(TAG, "widthPixels = " + displayMetrics.widthPixels + ", heightPixels = " + displayMetrics.heightPixels);
        this.mWidthPixels = displayMetrics.widthPixels;
        this.mHeightPixels = displayMetrics.heightPixels;
        this.mSystemTitleHeight = mApp.getStatusBarHeight();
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
        int i2 = this.mCarType;
        if (i2 == 97 || i2 == 98) {
            int i3 = this.mLogoType;
            if (i3 == 210 || i3 == 212) {
                if (this.mCustomerType == 53) {
                    if (this.mAirSupplierID != 12) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_daqie_air_lo_siyi, null);
                    } else if (i3 == 210 || i3 == 212) {
                        if (this.mUINumber == 137) {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_gongyang_xp_lo_siyi_ui4, null);
                        } else {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_gongyang_xp_siyi_lo, null);
                        }
                    } else if (this.mUINumber == 137) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_gongyang_xp_hi_siyi_ui4, null);
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_gongyang_xp_siyi_hi, null);
                    }
                } else {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_daoqi_lo, null);
                }
            } else if (i3 == 261 || (((i = this.mCustomerType) == 4 || i == 61) && (i3 == 97 || i3 == 98))) {
                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_durango_air_new, null);
            } else if (i3 == 273) {
                this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_daoqi_lo, null);
            } else {
                int i4 = this.mAirSupplierID;
                if (i4 == 4 && (i3 == 97 || i3 == 98)) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_daqie_air_hi_new, null);
                } else if (i4 == 18) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_jeep_daqie_td, null);
                } else if (i != 53) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_daqie_air_hi, null);
                } else if (i4 == 12 && (i3 == 211 || i3 == 213)) {
                    if (this.mUINumber == 137) {
                        if (this.mCarYear == 1) {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_gongyang_xp_hi_19_siyi_ui4, null);
                        } else {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_gongyang_xp_hi_siyi_ui4, null);
                        }
                    } else if (this.mCarYear == 1) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_wrangler_xp_siyi, null);
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_gongyang_xp_siyi_hi, null);
                    }
                } else if (i3 == 98) {
                    if (this.mUINumber == 137) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_wrangler_xp_siyi_ui4, null);
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_wrangler_xp_siyi, null);
                    }
                } else if (i3 == 97) {
                    if (this.mUINumber == 137) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_wrangler_air_lo_siyi_ui4, null);
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_wrangler_air_lo_siyi, null);
                    }
                } else {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_daqie_air_hi_siyi, null);
                }
            }
        } else if (i2 == 47 || i2 == 48) {
            this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_daqie_air_hi_new, null);
        } else if (i2 == 282 || i2 == 346) {
            if (this.mAirSupplierID == 18) {
                this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_jeep_wrangler_td, null);
            } else {
                int i5 = this.mCustomerType;
                if (i5 == 5) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_jeep_wrangler_ksp, null);
                } else if (this.mCarYear == 1) {
                    if (i5 == 53) {
                        if (this.mUINumber == 137) {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_wrangler_xp_siyi_ui4, null);
                        } else {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_wrangler_xp_siyi, null);
                        }
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_daqie_air_hi, null);
                    }
                } else if (i5 == 53) {
                    if (this.mUINumber == 137) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_wrangler_air_lo_siyi_ui4, null);
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_wrangler_air_lo_siyi, null);
                    }
                } else {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_daoqi_lo, null);
                }
            }
        } else {
            this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_daoqi_lo, null);
        }
        View view = this.mCarAirView;
        if (view != null) {
            view.setFocusable(true);
            this.mCarAirView.setFocusableInTouchMode(true);
            this.mCarAirView.requestFocus();
            this.mCarAirView.setOnKeyListener(this.mMyKeyEvt);
            this.mCarAirView.setOnTouchListener(this.mMyTouchEvt);
        }
        CarAirClickWithVoice carAirClickWithVoice = this.mCarAirClickWithVoice;
        if (carAirClickWithVoice != null) {
            carAirClickWithVoice.registerReceiver();
            View view2 = this.mCarAirView;
            if (view2 != null) {
                this.mCarAirClickWithVoice.initCarAirKey(view2);
            }
        }
        initJeepView();
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0215  */
    private void initJeepView() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Log.i(TAG, "initJeepView mHeight = " + this.mHeight);
        if (this.mCarAirView == null) {
            return;
        }
        Log.i(TAG, "initJeepView: " + this.bYouTaiCar);
        if (this.bYouTaiCar && this.mHeightPixels != 1280) {
            View viewFindViewById = this.mCarAirView.findViewById(R.id.btnLeftAirAdd);
            View viewFindViewById2 = this.mCarAirView.findViewById(R.id.btnLeftAirSub);
            View viewFindViewById3 = this.mCarAirView.findViewById(R.id.btnRightAirAdd);
            View viewFindViewById4 = this.mCarAirView.findViewById(R.id.btnRightAirSub);
            this.mCarAirView.findViewById(R.id.vwLeftTemp);
            this.mCarAirView.findViewById(R.id.vwRightTemp);
            if (viewFindViewById != null) {
                viewFindViewById.setId(R.id.btnRightAirAdd);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setId(R.id.btnRightAirSub);
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setId(R.id.btnLeftAirAdd);
            }
            if (viewFindViewById4 != null) {
                viewFindViewById4.setId(R.id.btnLeftAirSub);
            }
        }
        this.mlytDurangoRearAir = (RelativeLayout) this.mCarAirView.findViewById(R.id.lytDurangoRearAir);
        int[] iArr = {R.id.btnFanMid, R.id.btnFanDown, R.id.btnFWndDefrost, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnRWnd, R.id.btnDual, R.id.btnSync, R.id.btnFWndMaxDefrost, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnHuafen, R.id.btnWheelHot, R.id.btnManIcon, R.id.btnDownMid, R.id.btnDownUp, R.id.btnAutoStartStop, R.id.btnAntiSlip, R.id.btnParkAssist, R.id.btnSteepSlope, R.id.btnAutoParking, R.id.btnPOff, R.id.btnLaneDeparture, R.id.btnECO, R.id.btnSportMode, R.id.btnESP, R.id.btnPCS, R.id.btnRearAir, R.id.btnExitRearAir};
        int i12 = 0;
        while (true) {
            i = 53;
            if (i12 >= 33) {
                break;
            }
            ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(iArr[i12]);
            if (imageButton != null && this.mCustomerType != 53) {
                setImageButtonColor(imageButton, ContextCompat.getColor(this.mContext, this.mNightMode ? R.color.color_airBtn_normal_night : R.color.color_airBtn_normal));
            }
            i12++;
        }
        int i13 = 43;
        int[] iArr2 = {R.id.btnFanMid, R.id.btnFanDown, R.id.btnPower, R.id.btnFWndDefrost, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnRWnd, R.id.btnDual, R.id.btnSync, R.id.btnFWndMaxDefrost, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnHuafen, R.id.btnWheelHot, R.id.btnManIcon, R.id.btnDownMid, R.id.btnDownUp, R.id.btnAutoStartStop, R.id.btnAntiSlip, R.id.btnParkAssist, R.id.btnSteepSlope, R.id.btnAutoParking, R.id.btnPOff, R.id.btnLaneDeparture, R.id.btnECO, R.id.btnSportMode, R.id.btnESP, R.id.btnPCS, R.id.btnRearAir, R.id.btnExitRearAir, R.id.btnRearFWndDefrost, R.id.btnRearFanMid, R.id.btnRearManIcon, R.id.btnRearFanDown, R.id.btnRearPower, R.id.btnRearRearLock, R.id.btnRearAuto, R.id.imgLeftSeatHot, R.id.imgRightSeatHot};
        int[] iArr3 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        int i14 = 0;
        while (true) {
            i2 = 98;
            if (i14 >= i13) {
                break;
            }
            View viewFindViewById5 = this.mCarAirView.findViewById(iArr2[i14]);
            if (viewFindViewById5 != null) {
                int i15 = this.mCarType;
                if (i15 == 98) {
                    int i16 = this.mCustomerType;
                    if (i16 == 13 && i15 == 98) {
                        if (this.mAirSupplierID == 4) {
                            viewFindViewById5.setOnClickListener(this.mVWClickEvt);
                        } else {
                            viewFindViewById5.setOnClickListener(this.mJeepClickEvt);
                        }
                    } else if ((i16 == 10 || (i9 = this.mUINumber) == 65 || i9 == 66) && ((i8 = this.mLogoType) == 210 || i8 == 212 || i8 == 211 || i8 == 213)) {
                        viewFindViewById5.setOnClickListener(this.mVWClickEvt);
                    } else if (this.mAirSupplierID == 4) {
                        viewFindViewById5.setOnClickListener(this.mVWClickEvt);
                    } else {
                        viewFindViewById5.setOnClickListener(this.mJeepClickEvt);
                    }
                } else if (i15 == 48 || i15 == 47 || i15 == 282 || i15 == 346 || (((i10 = this.mAirSupplierID) == 12 && this.mLogoType == 97) || (i10 == 18 && ((i11 = this.mLogoType) == 97 || i11 == 210 || i11 == 212)))) {
                    viewFindViewById5.setOnClickListener(this.mJeepClickEvt);
                } else {
                    int i17 = this.mCustomerType;
                    if ((i17 == 53 && this.mGongYangYear == 1) || ((i17 == 13 && this.mHeightPixels == 1280) || ((i17 == 4 || i17 == 61) && this.mGongYangYear == 3))) {
                        viewFindViewById5.setOnClickListener(this.mJeepClickEvt);
                    } else {
                        viewFindViewById5.setOnClickListener(this.mVWClickEvt);
                    }
                }
            }
            i14++;
            i13 = 43;
        }
        int i18 = 0;
        int i19 = 10;
        while (i18 < i19) {
            View viewFindViewById6 = this.mCarAirView.findViewById(iArr3[i18]);
            if (viewFindViewById6 == null) {
                i3 = 10;
            } else {
                if (this.mCustomerType != i) {
                    setImageButtonColor((ImageButton) viewFindViewById6, ContextCompat.getColor(this.mContext, this.mNightMode ? R.color.color_airtext_normal_night : R.color.color_airtext_normal));
                }
                int i20 = this.mCarType;
                if (i20 != i2) {
                    if (i20 == 48 || i20 == 47 || i20 == 282 || i20 == 346 || (((i6 = this.mAirSupplierID) == 12 && this.mLogoType == 97) || (i6 == 18 && ((i7 = this.mLogoType) == 97 || i7 == 210 || i7 == 212)))) {
                        viewFindViewById6.setOnClickListener(this.mJeepClickEvt);
                    } else {
                        int i21 = this.mCustomerType;
                        if ((i21 == 53 && this.mGongYangYear == 1) || (i21 == 13 && this.mHeightPixels == 1280)) {
                            viewFindViewById6.setOnClickListener(this.mJeepClickEvt);
                        } else if ((i21 == 4 || i21 == 61) && this.mGongYangYear == 3) {
                            viewFindViewById6.setOnClickListener(this.mJeepClickEvt);
                        } else {
                            viewFindViewById6.setOnClickListener(this.mVWClickEvt);
                        }
                    }
                    i3 = 10;
                } else {
                    int i22 = this.mCustomerType;
                    if (i22 == 13 && i20 == i2) {
                        if (this.mAirSupplierID == 4) {
                            viewFindViewById6.setOnClickListener(this.mVWClickEvt);
                        } else {
                            viewFindViewById6.setOnClickListener(this.mJeepClickEvt);
                        }
                        i3 = 10;
                    } else {
                        i3 = 10;
                        if ((i22 == 10 || (i5 = this.mUINumber) == 65 || i5 == 66) && ((i4 = this.mLogoType) == 210 || i4 == 212 || i4 == 211 || i4 == 213)) {
                            viewFindViewById6.setOnClickListener(this.mVWClickEvt);
                        } else if (this.mAirSupplierID == 4) {
                            viewFindViewById6.setOnClickListener(this.mVWClickEvt);
                        } else {
                            viewFindViewById6.setOnClickListener(this.mJeepClickEvt);
                        }
                    }
                }
            }
            i18++;
            i19 = i3;
            i2 = 98;
            i = 53;
        }
        if (this.mCustomerType == 53) {
            int[] iArr4 = {R.id.btnLeftSeatCold, R.id.imgLeftSeatHot, R.id.btnRightSeatCold, R.id.imgRightSeatHot, R.id.btnWheelHot};
            for (int i23 = 0; i23 < 5; i23++) {
                View viewFindViewById7 = this.mCarAirView.findViewById(iArr4[i23]);
                if (viewFindViewById7 != null) {
                    viewFindViewById7.setOnClickListener(this.mJeepClickEvt);
                }
            }
            View viewFindViewById8 = this.mCarAirView.findViewById(R.id.btnWheelHot);
            View viewFindViewById9 = this.mCarAirView.findViewById(R.id.vwLeftSeatHot);
            View viewFindViewById10 = this.mCarAirView.findViewById(R.id.vwLeftSeatCold);
            View viewFindViewById11 = this.mCarAirView.findViewById(R.id.vwRightSeatHot);
            View viewFindViewById12 = this.mCarAirView.findViewById(R.id.vwRightSeatCold);
            boolean recordBoolean = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_WHEEL_HOT_KEY, false);
            boolean recordBoolean2 = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_HOT_KEY, false);
            boolean recordBoolean3 = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_COLD_KEY, false);
            if (viewFindViewById8 != null) {
                viewFindViewById8.setVisibility(recordBoolean ? 0 : 4);
            }
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(recordBoolean2 ? 0 : 8);
            }
            if (viewFindViewById11 != null) {
                viewFindViewById11.setVisibility(recordBoolean2 ? 0 : 8);
            }
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(recordBoolean3 ? 0 : 8);
            }
            if (viewFindViewById12 != null) {
                viewFindViewById12.setVisibility(recordBoolean3 ? 0 : 8);
            }
            int i24 = this.mCarType;
            if (i24 == 282 || i24 == 346 || this.mLogoType == 212) {
                if (this.mLogoType == 212) {
                    this.mCarAirState.bSmallAutoHide = true;
                } else if (this.mCarYear != 1) {
                    View viewFindViewById13 = this.mCarAirView.findViewById(R.id.btnDual);
                    if (viewFindViewById13 != null) {
                        viewFindViewById13.setVisibility(8);
                    }
                    View viewFindViewById14 = this.mCarAirView.findViewById(R.id.btnAuto);
                    if (viewFindViewById14 != null) {
                        viewFindViewById14.setVisibility(8);
                    }
                    this.mCarAirState.bSmallAutoHide = true;
                    this.mCarAirState.bDualHide = true;
                }
                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
                this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
            }
        }
        this.mVwMediaInfo = (MediaInfoView) this.mCarAirView.findViewById(R.id.vwMediaInfo);
        Log.i(TAG, "initJeepView: mVwMediaInfo = " + this.mVwMediaInfo);
        MediaInfoView mediaInfoView = this.mVwMediaInfo;
        if (mediaInfoView != null) {
            mediaInfoView.startMediaInfo(mApp);
        }
        SVGAImageView sVGAImageView = (SVGAImageView) this.mCarAirView.findViewById(R.id.Svga_CarAirBlow);
        this.mSvgaCarAirBlow = sVGAImageView;
        if (sVGAImageView != null) {
            sVGAImageView.setClearsAfterStop(true);
        }
        ImageView imageView = (ImageView) this.mCarAirView.findViewById(R.id.imgCarAirAmin);
        this.mimgCarAirAmin = imageView;
        if (imageView != null) {
            if (this.bYouTaiCar) {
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
        View viewFindViewById15 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById15 != null) {
            viewFindViewById15.setVisibility(0);
            viewFindViewById15.setOnTouchListener(this);
        }
    }

    public boolean isHorizontal() {
        return getResources().getConfiguration().orientation == 2;
    }

    private int getStatusBarHeight() {
        Resources resources = getResources();
        if (resources.getConfiguration().orientation == 1) {
            return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
        }
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height_landscape", "dimen", "android"));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (v.getId() == R.id.vwTouchHook) {
            if (this.mCustomerType == 53) {
                setAirDelayTimeOut();
            } else {
                this.mHandler.removeMessages(4097);
                this.mHandler.sendEmptyMessageDelayed(4097, 10000L);
            }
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
            longClickThread2.setView(v, this, this);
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
        v.getId();
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Log.i(TAG, "v.getId()=" + v.getId());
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

    class JeepClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        JeepClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() != 0) {
                if (SPJeepCan.this.mBtnDelLongClick != null) {
                    return SPJeepCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                }
                return false;
            }
            if (SPJeepCan.this.mBtnDelLongClick != null) {
                SPJeepCan.this.mBtnDelLongClick.exitThread();
                SPJeepCan.this.mBtnDelLongClick = null;
            }
            SPJeepCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
            SPJeepCan.this.mBtnDelLongClick.setView(v, this, this);
            SPJeepCan.this.mBtnDelLongClick.start();
            SPJeepCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:88:0x02b7  */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Log.i(SPJeepCan.TAG, "v.getId()=" + view.getId());
            Log.e(SPJeepCan.TAG, "onClick: " + SPJeepCan.this.mCustomerType);
            byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 2, 1, 1};
            if (view instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) view;
                checkBox.setChecked(!checkBox.isChecked());
            }
            byte b = 11;
            switch (view.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    bArr[3] = 1;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    bArr[3] = 15;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAntiSlip /* -1609955040 */:
                    if (SPJeepCan.this.mAirSupplierID == 18) {
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, 2});
                    } else {
                        SPJeepCan sPJeepCan = SPJeepCan.this;
                        sPJeepCan.bAntiSlip = !sPJeepCan.bAntiSlip;
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, 115, (byte) (!SPJeepCan.this.bAntiSlip ? 1 : 0)});
                    }
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    bArr[3] = 2;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAutoParking /* -1609955026 */:
                    if (SPJeepCan.this.mAirSupplierID == 18) {
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, 7});
                    } else {
                        SPJeepCan sPJeepCan2 = SPJeepCan.this;
                        sPJeepCan2.bAutoParking = !sPJeepCan2.bAutoParking;
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, 117, (byte) (!SPJeepCan.this.bAutoParking ? 1 : 0)});
                    }
                    break;
                case R.id.btnAutoStartStop /* -1609955024 */:
                    if (SPJeepCan.this.mAirSupplierID == 18) {
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, 1});
                    } else {
                        SPJeepCan sPJeepCan3 = SPJeepCan.this;
                        sPJeepCan3.bAutoStartStop = !sPJeepCan3.bAutoStartStop;
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, 114, (byte) (!SPJeepCan.this.bAutoStartStop ? 1 : 0)});
                    }
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    bArr[3] = 3;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    bArr[3] = 9;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    bArr[3] = 11;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDual /* -1609954843 */:
                case R.id.btnSync /* -1609954411 */:
                    bArr[3] = 13;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnECO /* -1609954841 */:
                    if (SPJeepCan.this.mAirSupplierID == 18) {
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, 5});
                    } else {
                        SPJeepCan sPJeepCan4 = SPJeepCan.this;
                        sPJeepCan4.bECOOff = !sPJeepCan4.bECOOff;
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, 118, SPJeepCan.this.bECOOff ? (byte) 1 : (byte) 0});
                    }
                    break;
                case R.id.btnESP /* -1609954839 */:
                    SPJeepCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, 2});
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (SPJeepCan.this.mlytDurangoRearAir != null) {
                        if (SPJeepCan.this.mlytDurangoRearAir.getVisibility() == 8) {
                            SPJeepCan.this.WgtSetShowHide(R.id.btnRearAir, false);
                            SPJeepCan.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                            SPJeepCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            SPJeepCan.this.mlytDurangoRearAir.setVisibility(0);
                        } else {
                            SPJeepCan.this.WgtSetShowHide(R.id.btnRearAir, true);
                            SPJeepCan.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                            SPJeepCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            SPJeepCan.this.mlytDurangoRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    bArr[3] = 12;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[3] = 6;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    SPJeepCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    bArr[3] = 10;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    bArr[3] = 8;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[3] = 7;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    SPJeepCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLaneDeparture /* -1609954746 */:
                    if (SPJeepCan.this.mAirSupplierID == 18) {
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, 9});
                    } else {
                        SPJeepCan sPJeepCan5 = SPJeepCan.this;
                        sPJeepCan5.bLaneDeparture = !sPJeepCan5.bLaneDeparture;
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, 121, SPJeepCan.this.bLaneDeparture ? (byte) 1 : (byte) 0});
                    }
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[3] = 4;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[3] = 5;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    if (SPJeepCan.this.mCustomerType == 4 || SPJeepCan.this.mCustomerType == 61) {
                        bArr[3] = 80;
                        SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    } else {
                        bArr[3] = 22;
                        SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    }
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                case R.id.imgLeftSeatHot /* -1609953803 */:
                    bArr[3] = 17;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (SPJeepCan.this.mAirSupplierID == 18) {
                        b = 25;
                    } else if (!SPJeepCan.this.mCarAirState.bFunDirectLevel && SPJeepCan.this.mCarAirState.bFunDirectHead && SPJeepCan.this.mCarAirState.bFunDirectFoot) {
                        b = 8;
                    } else if (SPJeepCan.this.mCarAirState.bFunDirectLevel && !SPJeepCan.this.mCarAirState.bFunDirectHead && !SPJeepCan.this.mCarAirState.bFunDirectFoot) {
                        b = 9;
                    } else if (SPJeepCan.this.mCarAirState.bFunDirectLevel && !SPJeepCan.this.mCarAirState.bFunDirectHead && SPJeepCan.this.mCarAirState.bFunDirectFoot) {
                        b = 10;
                    } else if (SPJeepCan.this.mCarAirState.bFunDirectLevel || SPJeepCan.this.mCarAirState.bFunDirectHead || !SPJeepCan.this.mCarAirState.bFunDirectFoot) {
                        b = 8;
                    }
                    bArr[3] = b;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnPCS /* -1609954640 */:
                    if (SPJeepCan.this.mAirSupplierID == 18) {
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, 8});
                    } else {
                        SPJeepCan sPJeepCan6 = SPJeepCan.this;
                        sPJeepCan6.bPCS = !sPJeepCan6.bPCS;
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, 120, SPJeepCan.this.bPCS ? (byte) 1 : (byte) 0});
                    }
                    break;
                case R.id.btnPOff /* -1609954639 */:
                case R.id.btnParkAssist /* -1609954636 */:
                    SPJeepCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, 3});
                    break;
                case R.id.btnPower /* -1609954624 */:
                    bArr[3] = 16;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    bArr[3] = 14;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearAuto /* -1609954536 */:
                    SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-53, 1, 2});
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-53, 1, 6});
                    break;
                case R.id.btnRearFanDown /* -1609954530 */:
                    SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-53, 1, 10});
                    break;
                case R.id.btnRearFanMid /* -1609954529 */:
                    SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-53, 1, 8});
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-53, 1, 7});
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-53, 1, 4});
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-53, 1, 5});
                    break;
                case R.id.btnRearManIcon /* -1609954521 */:
                    byte[] bArr2 = {-53, 1, 8};
                    if (SPJeepCan.iClickNum == 1) {
                        SPJeepCan.iClickNum = 2;
                        bArr2[2] = 9;
                    } else if (SPJeepCan.iClickNum == 2) {
                        SPJeepCan.iClickNum = 0;
                        bArr2[2] = 10;
                    } else {
                        SPJeepCan.iClickNum = 1;
                        bArr2[2] = 8;
                    }
                    SPJeepCan.this.SendCmdLstToCanbus(bArr2);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-53, 1, 16});
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-53, 1, 32});
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[3] = 20;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[3] = 21;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    if (SPJeepCan.this.mCustomerType == 4 || SPJeepCan.this.mCustomerType == 61) {
                        bArr[3] = 81;
                        SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    } else {
                        bArr[3] = 23;
                        SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    }
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                case R.id.imgRightSeatHot /* -1609953762 */:
                    bArr[3] = 18;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnSportMode /* -1609954424 */:
                    if (SPJeepCan.this.mAirSupplierID == 18) {
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, 6});
                    } else {
                        SPJeepCan sPJeepCan7 = SPJeepCan.this;
                        sPJeepCan7.bSportOn = !sPJeepCan7.bSportOn;
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, 119, SPJeepCan.this.bSportOn ? (byte) 1 : (byte) 0});
                    }
                    break;
                case R.id.btnSteepSlope /* -1609954422 */:
                    if (SPJeepCan.this.mAirSupplierID == 18) {
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, 4});
                    } else {
                        SPJeepCan sPJeepCan8 = SPJeepCan.this;
                        sPJeepCan8.bSteepSlope = !sPJeepCan8.bSteepSlope;
                        SPJeepCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, 116, SPJeepCan.this.bSteepSlope ? (byte) 1 : (byte) 0});
                    }
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    if (SPJeepCan.this.mCustomerType == 4 || SPJeepCan.this.mCustomerType == 61) {
                        bArr[3] = 82;
                        SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    } else {
                        bArr[3] = 24;
                        SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    }
                    break;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            byte[] bArr = {-107, 2, 28, 1};
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[2] = 29;
                    bArr[3] = 1;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused) {
                    }
                    bArr[2] = 29;
                    bArr[3] = 0;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 28;
                    bArr[3] = 1;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused2) {
                    }
                    bArr[2] = 28;
                    bArr[3] = 0;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = 31;
                    bArr[3] = 1;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused3) {
                    }
                    bArr[2] = 31;
                    bArr[3] = 0;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = 30;
                    bArr[3] = 1;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused4) {
                    }
                    bArr[2] = 30;
                    bArr[3] = 0;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[2] = 33;
                    bArr[3] = 1;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused5) {
                    }
                    bArr[2] = 33;
                    bArr[3] = 0;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[2] = 32;
                    bArr[3] = 1;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused6) {
                    }
                    bArr[2] = 32;
                    bArr[3] = 0;
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                default:
                    return false;
            }
        }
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
        Log.i(TAG, "SendModeInfo: " + iMode);
        byte[] bArr = {-64, 8, 1, 1, 0, 0, 0, 0, 0, 0};
        if (iMode != 1) {
            if (iMode == 17) {
                bArr[2] = 16;
                bArr[3] = 17;
            } else if (iMode != 32) {
                if (iMode == 40) {
                    bArr[2] = 7;
                } else if (iMode == 6) {
                    bArr[2] = 5;
                    bArr[3] = 64;
                } else if (iMode == 7) {
                    bArr[2] = 11;
                    bArr[3] = -1;
                } else if (iMode != 10) {
                    if (iMode != 11) {
                        bArr[2] = 7;
                    } else {
                        bArr[2] = 8;
                    }
                } else if (this.mAirSupplierID == 25) {
                    bArr[2] = 13;
                } else {
                    bArr[2] = 8;
                }
            } else if (this.mAirSupplierID == 25) {
                bArr[2] = 15;
            }
        }
        SendCmdLstToCanbus(bArr);
        SendRadioInfo(iMode);
    }

    public void SendMediaInforToCan() {
        boolean validPlayState;
        int i;
        int length;
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            int validMode = mApp.getEvtService().getValidMode();
            if (validMode == 11 || validMode == 10 || validMode == 7) {
                int validCurTrack = mApp.getEvtService().getValidCurTrack() + 1;
                int validTotTrack = mApp.getEvtService().getValidTotTrack();
                int secFromPosition = getSecFromPosition(mApp.getEvtService().getValidCurTime());
                int minFromPosition = getMinFromPosition(mApp.getEvtService().getValidCurTime());
                if (validMode == 7) {
                    SendCmdLstToCanbus(new byte[]{-64, 8, 11, -1, 0, 0, 0, 0, 0, 0});
                } else {
                    byte[] bArr = {-64, 8, 8, 17, 0, 0, 0, 0, 0, 0};
                    if (this.mAirSupplierID == 25 && validMode == 10) {
                        bArr[2] = 13;
                    }
                    int i2 = validCurTrack & 255;
                    bArr[4] = (byte) i2;
                    bArr[5] = (byte) (i2 << 8);
                    int i3 = validTotTrack & 255;
                    bArr[6] = (byte) i3;
                    bArr[7] = (byte) (i3 << 8);
                    bArr[8] = (byte) (minFromPosition & 255);
                    bArr[9] = (byte) (secFromPosition & 255);
                    SendCmdLstToCanbus(bArr);
                }
                String validModeTitleAllInfor = mApp.getEvtService().getValidModeTitleAllInfor();
                String str = "";
                if (validModeTitleAllInfor == null) {
                    validModeTitleAllInfor = "";
                }
                if (validMode == 7) {
                    validModeTitleAllInfor = this.btSong;
                }
                if (validModeTitleAllInfor == null) {
                    validModeTitleAllInfor = "";
                }
                boolean zEquals = this.mStrTmpOld.equals(validModeTitleAllInfor);
                String str2 = EnvironmentCompat.MEDIA_UNKNOWN;
                int length2 = 14;
                if (!zEquals) {
                    this.mStrTmpOld = validModeTitleAllInfor;
                    if (validModeTitleAllInfor.length() > 0 && validModeTitleAllInfor.length() <= 14) {
                        length = validModeTitleAllInfor.length();
                    } else {
                        if (validModeTitleAllInfor.length() <= 14) {
                            validModeTitleAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                            i = 14;
                        } else if (this.mAirSupplierID == 25) {
                            if (validModeTitleAllInfor.length() > 64) {
                                validModeTitleAllInfor = validModeTitleAllInfor.substring(0, 62) + "..";
                                length = validModeTitleAllInfor.length();
                            } else {
                                length = validModeTitleAllInfor.length();
                            }
                        } else {
                            validModeTitleAllInfor = validModeTitleAllInfor.substring(0, 12) + "..";
                            length = validModeTitleAllInfor.length();
                        }
                        Log.i(TAG, "SendMediaInforToCan: " + validModeTitleAllInfor);
                        byte[] bArr2 = new byte[i + 3];
                        bArr2[0] = 112;
                        bArr2[1] = (byte) ((validModeTitleAllInfor.length() * 2) + 1);
                        bArr2[2] = 16;
                        ArrayCopyUtil.arraycopy(stringToUnicode0(validModeTitleAllInfor), 0, bArr2, 3, validModeTitleAllInfor.length() * 2);
                        SendCmdLstToCanbus(bArr2);
                    }
                    i = length * 2;
                    Log.i(TAG, "SendMediaInforToCan: " + validModeTitleAllInfor);
                    byte[] bArr3 = new byte[i + 3];
                    bArr3[0] = 112;
                    bArr3[1] = (byte) ((validModeTitleAllInfor.length() * 2) + 1);
                    bArr3[2] = 16;
                    ArrayCopyUtil.arraycopy(stringToUnicode0(validModeTitleAllInfor), 0, bArr3, 3, validModeTitleAllInfor.length() * 2);
                    SendCmdLstToCanbus(bArr3);
                }
                if (this.mAirSupplierID == 25) {
                    String validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                    if (validModeArtistAllInfor == null) {
                        validModeArtistAllInfor = "";
                    }
                    if (validMode != 7) {
                        str = validModeArtistAllInfor;
                    }
                    if (!this.mStrArtistOld.equals(str)) {
                        this.mStrArtistOld = str;
                        if (str.length() > 0) {
                            length2 = str.length() * 2;
                            str2 = str;
                        }
                        Log.i(TAG, "SendMediaInfor Artist: " + str2);
                        byte[] bArr4 = new byte[length2 + 3];
                        bArr4[0] = 113;
                        bArr4[1] = (byte) ((str2.length() * 2) + 1);
                        bArr4[2] = 16;
                        ArrayCopyUtil.arraycopy(stringToUnicode0(str2), 0, bArr4, 3, str2.length() * 2);
                        SendCmdLstToCanbus(bArr4);
                    }
                }
                if (this.mAirSupplierID != 25 || this.bPlayStateOld == (validPlayState = mApp.getEvtService().getValidPlayState())) {
                    return;
                }
                this.bPlayStateOld = validPlayState;
                SendMediaStatusInfo();
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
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

    public void SendVolInfo(int iMainVol) {
        byte[] bArr = {-60, 1, 0};
        bArr[2] = (byte) iMainVol;
        SendCmdLstToCanbus(bArr);
    }

    public void SendPhoneInfo(int iBtStatus) {
        byte[] bArr = {-59, 3, 0, 0, 0};
        if (iBtStatus <= 3) {
            bArr[2] = 0;
        } else if (iBtStatus == 4) {
            bArr[2] = 3;
        } else if (iBtStatus == 5) {
            bArr[2] = 1;
        } else if (iBtStatus == 6) {
            bArr[2] = 2;
        }
        SendCmdLstToCanbus(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCarAirWnd() {
        View view;
        if (!this.mIsCarAirShow) {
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
            if (isHorizontal()) {
                this.wmCarAirParams.windowAnimations = R.style.sec_down;
            } else {
                this.wmCarAirParams.y = this.mSystemTitleHeight;
                this.wmCarAirParams.windowAnimations = R.style.sec_down;
            }
            if (this.mAirSupplierID == 25 && this.mUINumber == 123) {
                this.wmCarAirParams.y = this.mSystemTitleHeight;
            }
            WindowManager windowManager = this.wm;
            if (windowManager != null && (view = this.mCarAirView) != null) {
                windowManager.addView(view, this.wmCarAirParams);
            }
            this.mIsCarAirShow = true;
            this.mHandler.sendEmptyMessageAtTime(4100, 300L);
            if (this.bAccAnimStatus) {
                this.mHandler.sendEmptyMessageDelayed(4169, 600L);
            }
            AnimationDrawable animationDrawable = this.mAnimAirBlowDrawable;
            if (animationDrawable != null && !animationDrawable.isRunning() && !this.bAccAnimStatus) {
                setAirWindModeAnimStart(600);
            }
        }
        this.mHandler.removeMessages(4097);
        if (this.mCustomerType == 53) {
            setAirDelayTimeOut();
        } else if (isHorizontal()) {
            this.mHandler.sendEmptyMessageDelayed(4097, 6000L);
        } else {
            this.mHandler.sendEmptyMessageDelayed(4097, 12000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCarAirWnd() {
        View view;
        if (this.mIsCarAirShow) {
            if (isHorizontal()) {
                this.wmCarAirParams.windowAnimations = R.style.sec_down;
            } else {
                this.wmCarAirParams.y = this.mSystemTitleHeight;
                this.wmCarAirParams.windowAnimations = R.style.sec_down;
            }
            if (this.mAirSupplierID == 25 && this.mUINumber == 123) {
                this.wmCarAirParams.y = this.mSystemTitleHeight;
            }
            WindowManager windowManager = this.wm;
            if (windowManager == null || (view = this.mCarAirView) == null) {
                return;
            }
            windowManager.updateViewLayout(view, this.wmCarAirParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideCarAirWnd() {
        View view;
        if (this.mIsCarAirShow) {
            this.mHandler.removeMessages(4100);
            this.mHandler.removeMessages(4097);
            WindowManager windowManager = this.wm;
            if (windowManager != null && (view = this.mCarAirView) != null) {
                windowManager.removeView(view);
            }
            this.mIsCarAirShow = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkTopActivtyChange() {
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) this.mContext.getSystemService("activity")).getRunningTasks(1);
        String className = (runningTasks == null || runningTasks.size() <= 0) ? "" : runningTasks.get(0).topActivity.getClassName();
        if (!this.mTopActClassName.equals(className)) {
            if (className.startsWith("com.szchoiceway") || className.startsWith("com.choiceway")) {
                this.mTopActClassName = className;
            } else {
                hideCarAirWnd();
            }
        }
        this.mHandler.sendEmptyMessageDelayed(4100, 1000L);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_START_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_END_EVT);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.HIDE_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_AV_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_CONTACT_NUM);
        intentFilter.addAction("ampState");
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    protected void startReceiveThread() {
        this.mbExitRecThread = false;
    }

    public void stopReceiveThread() {
        this.mbExitRecThread = true;
    }

    void sendVWAirKey(int key) {
        sendCYTXFYAirKey(key);
    }

    public void sendCYTXFYAirKey(int key) {
        int i = this.mAirSupplierID;
        if (i == 4 || i == 6 || i == 7 || i == 12 || i == 11) {
            sendCamryAirKey(key);
            return;
        }
        byte[] bArr = new byte[6];
        bArr[0] = 51;
        bArr[1] = 4;
        bArr[2] = (byte) (key & 255);
        bArr[3] = (byte) (this.mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 0;
        SendCmdLstToCanbus(bArr);
    }

    public void sendCamryAirKey(int key) {
        byte[] bArr = new byte[7];
        bArr[0] = 51;
        bArr[1] = 5;
        bArr[2] = (byte) (key & 255);
        bArr[3] = (byte) (this.mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 1;
        if (mApp.getLogoType() == 210 || mApp.getLogoType() == 212 || mApp.getLogoType() == 211 || mApp.getLogoType() == 213 || this.mLogoType == 261) {
            if (mApp.getLogoType() == 210) {
                bArr[5] = 1;
            } else if (mApp.getLogoType() == 212) {
                bArr[5] = 2;
            } else {
                bArr[5] = 3;
            }
        }
        bArr[6] = -86;
        this.mVWAirkeyState = !this.mVWAirkeyState;
        SendAirCmdToCanbus(bArr);
        try {
            Thread.sleep(5L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        SendAirCmdToCanbus(bArr);
        try {
            Thread.sleep(5L);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        SendAirCmdToCanbus(bArr);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                Log.i(SPJeepCan.TAG, "****ZXW_RADIO_INFO_EVT****");
                SPJeepCan.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (SPJeepCan.mApp == null || SPJeepCan.mApp.getEvtService() == null) {
                        return;
                    }
                    SPJeepCan.this.iValidMode = SPJeepCan.mApp.getEvtService().getValidMode();
                    SPJeepCan sPJeepCan = SPJeepCan.this;
                    sPJeepCan.SendModeInfo(sPJeepCan.iValidMode);
                    if (SPJeepCan.this.iValidMode == 11 || SPJeepCan.this.iValidMode == 10 || SPJeepCan.this.iValidMode == 7) {
                        return;
                    }
                    SPJeepCan.this.mStrTmpOld = "";
                    SPJeepCan.this.mStrArtistOld = "";
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                SPJeepCan.this.SendMediaInforToCan();
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(SPJeepCan.TAG, "onReceive WHAT_SHOW_WND");
                SPJeepCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.HIDE_CAR_AIR_EVT)) {
                Log.i(SPJeepCan.TAG, "onReceive HIDE_CAR_AIR_EVT");
                SPJeepCan.this.mHandler.sendEmptyMessage(4097);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT) || action.equals("com.szchoiceway.eventservice.navmode")) {
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                SPJeepCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                int intExtra = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                SPJeepCan.this.mBTConnectState = intExtra;
                SPJeepCan.this.mHandler.sendEmptyMessage(4102);
                if (intExtra != SPJeepCan.this.mBTstateOld) {
                    SPJeepCan.this.mBTstateOld = intExtra;
                    if (SPJeepCan.this.mAirSupplierID == 25) {
                        SPJeepCan.this.SendPhoneInfo(intExtra);
                        return;
                    }
                    byte[] bArr = {-59, 2, 0, 0};
                    bArr[2] = 84;
                    if (intExtra <= 3) {
                        bArr[3] = 0;
                    } else if (intExtra == 4) {
                        bArr[3] = 18;
                    } else if (intExtra == 5) {
                        bArr[3] = 17;
                    } else if (intExtra == 6) {
                        bArr[3] = 20;
                    }
                    SPJeepCan.this.SendCmdLstToCanbus(bArr);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_CONTACT_NUM)) {
                String stringExtra = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                Log.i(SPJeepCan.TAG, "ConTract num 0 = " + stringExtra);
                String str = stringExtra != null ? stringExtra : "";
                Log.i(SPJeepCan.TAG, "ConTract num = " + str);
                SPJeepCan.this.mStrTelNum = str;
                SPJeepCan.this.SendBTDataToCan();
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_AV_STATUS)) {
                SPJeepCan.this.btSong = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                Log.i(SPJeepCan.TAG, "btSong: " + SPJeepCan.this.btSong);
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                SPJeepCan.this.mX = intent.getIntExtra("xx", 0);
                SPJeepCan.this.mY = intent.getIntExtra("yy", 0);
                SPJeepCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                SPJeepCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                SPJeepCan.this.downUpState = intent.getIntExtra("State", 0);
                if (SPJeepCan.this.mAirSupplierID != 25) {
                    if (SPJeepCan.this.mAirSupplierID == 12) {
                        SPJeepCan sPJeepCan2 = SPJeepCan.this;
                        sPJeepCan2.mXpos = (int) (((((double) sPJeepCan2.mX) * 1.0d) / ((double) SPJeepCan.this.mScreenWidth)) * 1024.0d);
                        SPJeepCan sPJeepCan3 = SPJeepCan.this;
                        sPJeepCan3.mYpos = (int) (((((double) sPJeepCan3.mY) * 1.0d) / ((double) SPJeepCan.this.mScreenHeight)) * 768.0d);
                        SPJeepCan sPJeepCan4 = SPJeepCan.this;
                        sPJeepCan4.sendTouchPosSimpleCmd(sPJeepCan4.mXpos, SPJeepCan.this.mYpos, SPJeepCan.this.downUpState);
                        return;
                    }
                    return;
                }
                SPJeepCan sPJeepCan5 = SPJeepCan.this;
                sPJeepCan5.mXpos = (int) (((((double) sPJeepCan5.mX) * 1.0d) / ((double) SPJeepCan.this.mScreenWidth)) * 65535.0d);
                SPJeepCan sPJeepCan6 = SPJeepCan.this;
                sPJeepCan6.mYpos = (int) (((((double) sPJeepCan6.mY) * 1.0d) / ((double) SPJeepCan.this.mScreenHeight)) * 65535.0d);
                SPJeepCan sPJeepCan7 = SPJeepCan.this;
                sPJeepCan7.sendTouchPosPACmd(sPJeepCan7.mXpos, SPJeepCan.this.mYpos, SPJeepCan.this.downUpState);
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                if (SPJeepCan.this.mAirSupplierID == 25) {
                    SPJeepCan.this.SendMediaStatusInfo();
                }
            } else if (action.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                String stringExtra2 = intent.getStringExtra(EventUtils.SYSTEM_DIALOG_REASON_KEY);
                if (EventUtils.SYSTEM_DIALOG_REASON_HOME_KEY.equals(stringExtra2) || EventUtils.SYSTEM_DIALOG_REASON_RECENT_APPS.equals(stringExtra2)) {
                    Log.i(SPJeepCan.TAG, EventUtils.SYSTEM_DIALOG_REASON_HOME_KEY);
                    if (SPJeepCan.this.mIsCarAirShow) {
                        SPJeepCan.this.mHandler.removeMessages(4097);
                        SPJeepCan.this.mHandler.sendEmptyMessageDelayed(4097, 0L);
                    }
                }
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Jeep.SPJeepCan.3
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    SPJeepCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.SPJeepCan.3.1
                        byte byDataOld = 0;
                        private byte[] mDriveDataOld = new byte[5];

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                SPJeepCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(SPJeepCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "***processCmd***: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[1];
                            if (b == 7) {
                                OnHandleOilInforCmd(bydata);
                                return;
                            }
                            if (b == 23) {
                                OnHandleCanPwrAMPInfoCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 71) {
                                OnHandleTireFillAssistInforCmd(bydata);
                                return;
                            }
                            if (b == 93) {
                                OnHandleCkMICSelectInfoCmd(bydata);
                                return;
                            }
                            if (b == 104) {
                                OnHandleCanCarEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b == 106) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 95) {
                                OnHandleCkAmbientLightInfoCmd(bydata);
                                return;
                            }
                            if (b != 96) {
                                switch (b) {
                                    case 17:
                                        OnHandleCanDrivetrainCmd(bydata);
                                        break;
                                    case 18:
                                        OnHandleCanAccessoryCmd(bydata);
                                        break;
                                    case 19:
                                        OnHandleCanPowerFlowCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 32:
                                                OnHandleCanKeyCmd(bydata);
                                                break;
                                            case 33:
                                                if ((SPJeepCan.this.mCustomerType == 2 && (SPJeepCan.this.mUINumber == 71 || SPJeepCan.this.mUINumber == 103)) || SPJeepCan.this.mCustomerType == 53) {
                                                    if (SPJeepCan.this.mLogoType == 210 || SPJeepCan.this.mLogoType == 212) {
                                                        if (SPJeepCan.this.mCustomerType == 53 && SPJeepCan.this.mGongYangYear == 1) {
                                                            OnHandleCanAirCmd(bydata);
                                                        } else {
                                                            OnHandleCanAirCmd_GY_siyi(bydata);
                                                        }
                                                    } else {
                                                        OnHandleCanAirCmd(bydata);
                                                    }
                                                } else {
                                                    OnHandleCanAirCmd(bydata);
                                                }
                                                break;
                                            case 34:
                                                OnHandleCanBackRadarInfoCmd(bydata);
                                                break;
                                            case 35:
                                                if (SPJeepCan.this.mAirSupplierID == 18 && (SPJeepCan.this.mCarType == 282 || SPJeepCan.this.mCarType == 97 || SPJeepCan.this.mCarType == 98)) {
                                                    OnHandleCanDriveAssistInfoCmd(bydata);
                                                } else {
                                                    OnHandleCanFrontRadarInfoCmd(bydata);
                                                }
                                                break;
                                            case 36:
                                                OnHandleCanBasicStatusCmd(bydata);
                                                break;
                                            default:
                                                switch (b) {
                                                    case 39:
                                                        OnHandleOutSideCmd(bydata);
                                                        break;
                                                    case 40:
                                                        OnHandleCanCarXPSpeedInfoCmd(bydata);
                                                        break;
                                                    case 41:
                                                        OnHandleCanWheelTrackCmd(bydata);
                                                        break;
                                                    default:
                                                        switch (b) {
                                                            case 64:
                                                                OnHandleCanVehicleControlSetCmd(bydata);
                                                                break;
                                                            case 65:
                                                                OnHandleCanTurnLightCmd(bydata);
                                                                break;
                                                            case 66:
                                                                OnHandleCanCDStatusCmd(bydata);
                                                                break;
                                                            case 67:
                                                                OnHandleCanCDTimeCmd(bydata);
                                                                break;
                                                            case 68:
                                                                OnHandleCanCDSTextInfoCmd(bydata);
                                                                break;
                                                            default:
                                                                switch (b) {
                                                                    case 76:
                                                                        OnHandleCameraStatusGongyangSiyiCmd(bydata);
                                                                        break;
                                                                    case 77:
                                                                        OnHandleGyroInfoCmd(bydata);
                                                                        break;
                                                                    case 78:
                                                                        OnHandleSelectTireFillAlertCmd(bydata);
                                                                        break;
                                                                    case 79:
                                                                        OnHandleCameraStatusCmd(bydata);
                                                                        break;
                                                                    default:
                                                                        switch (b) {
                                                                            case 81:
                                                                                OnHandleXbsCarAirRearInfo(bydata);
                                                                                break;
                                                                            case 82:
                                                                                OnHandleCarDriveStatusInfoCmd(bydata);
                                                                                break;
                                                                            case 83:
                                                                                OnHandleHybridStatusInfoCmd(bydata);
                                                                                break;
                                                                            case 84:
                                                                                OnHandlePrevWeeksHybridInfoCmd(bydata);
                                                                                break;
                                                                            case 85:
                                                                                if (SPJeepCan.this.mAirSupplierID == 25 && SPJeepCan.this.mCarType == 282) {
                                                                                    OnHandleCurWeeksHybridInfoCmd(bydata);
                                                                                } else {
                                                                                    OnHandleCytXfyCarAirInfo(bydata);
                                                                                }
                                                                                break;
                                                                            case 86:
                                                                                OnHandleHybridTimetableCmd(bydata);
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
                                        break;
                                }
                                return;
                            }
                            OnHandleXbsKeyLightStatusCmd(bydata);
                        }

                        public void OnHandleOilInforCmd(byte[] byData) {
                            Log.i(SPJeepCan.TAG, "***OnHandleOilInforCmd*** : " + EventUtils.bytesToHexString(byData));
                            switch (byData[3]) {
                                case 1:
                                    SPJeepCan.m_stBasicInfo.iCruisingRange = ((byData[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (byData[5] & 255);
                                    SPJeepCan.this.sendMileage();
                                    break;
                                case 2:
                                    SPJeepCan.m_stBasicInfo.iCurFuelConsumption = ((byData[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (byData[5] & 255);
                                    SPJeepCan.this.sendFuelConsumption();
                                    break;
                                case 3:
                                    SPJeepCan.m_stBasicInfo.iTripAAverageFuelConsumption = ((byData[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (byData[5] & 255);
                                    SPJeepCan.this.sendFuelConsumption();
                                    break;
                                case 4:
                                    SPJeepCan.m_stBasicInfo.iTripAAverageSpeed = ((byData[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (byData[5] & 255);
                                    SPJeepCan.this.sendCarSpeed();
                                    break;
                                case 5:
                                    SPJeepCan.m_stBasicInfo.iMileageA = ((byData[4] << 16) & 16711680) + ((byData[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (byData[6] & 255);
                                    SPJeepCan.this.sendMileage();
                                    break;
                                case 6:
                                    SPJeepCan.this.mDashboardInfo.setTrip1Time(((((byData[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (byData[5] & 255)) * EventUtils.CARTYPE_JiLi_EC7) + ((byData[6] & 255) * 60));
                                    SPJeepCan.this.sendDashboard(SPJeepCan.this.mDashboardInfo);
                                    break;
                                case 7:
                                    SPJeepCan.m_stBasicInfo.iTripBAverageFuelConsumption = ((byData[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (byData[5] & 255);
                                    SPJeepCan.this.sendFuelConsumption();
                                    break;
                                case 8:
                                    SPJeepCan.m_stBasicInfo.iTripBAverageSpeed = ((byData[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (byData[5] & 255);
                                    SPJeepCan.this.sendCarSpeed();
                                    break;
                                case 9:
                                    SPJeepCan.m_stBasicInfo.iMileageB = ((byData[4] << 16) & 16711680) + ((byData[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (byData[6] & 255);
                                    SPJeepCan.this.sendMileage();
                                    break;
                                case 10:
                                    SPJeepCan.this.mDashboardInfo.setTrip2Time(((((byData[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (byData[5] & 255)) * EventUtils.CARTYPE_JiLi_EC7) + ((byData[6] & 255) * 60));
                                    SPJeepCan.this.sendDashboard(SPJeepCan.this.mDashboardInfo);
                                    break;
                            }
                        }

                        public void OnHandleCameraStatusGongyangSiyiCmd(byte[] byData) {
                            Log.i(SPJeepCan.TAG, "OnHandleCameraStatusGongyangSiyiCmd: " + EventUtils.bytesToHexString(byData));
                            SPJeepCan.m_stBasicInfo.bBackupCamera = (byData[3] & 255) == 1;
                            SPJeepCan.m_stBasicInfo.bCargoCamera = (byData[3] & 255) == 2;
                            SPJeepCan.m_stBasicInfo.bSurroundCamera = (byData[3] & 255) == 3;
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            Intent intent = new Intent(EventUtils.CAR_TULE_XFY360_EVT);
                            intent.putExtra(EventUtils.CAR_TULE_XFY360_EVT_TRA, byData);
                            SPJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleTireFillAssistInforCmd(byte[] byData) {
                            Log.i(SPJeepCan.TAG, "OnHandleTireFillAssistInforCmd: " + EventUtils.bytesToHexString(byData));
                            if (byData.length < 7) {
                                return;
                            }
                            SPJeepCan.m_stBasicInfo.iFrontWheelInflationRemind = (byData[3] * 256) + byData[4];
                            SPJeepCan.m_stBasicInfo.iRearWheelInflationRemind = (byData[5] * 256) + byData[6];
                            SPJeepCan.m_stBasicInfo.iTireFillAssistPressureUnit = byData[7] & 3;
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCameraStatusCmd(byte[] byData) {
                            Log.i(SPJeepCan.TAG, "OnHandleCameraStatusCmd: " + EventUtils.bytesToHexString(byData));
                            if ((byData[4] & 1) > 0) {
                                SPJeepCan.m_stBasicInfo.bFwdCamera = true;
                                SPJeepCan.m_stBasicInfo.bBackupCamera = false;
                            } else {
                                SPJeepCan.m_stBasicInfo.bFwdCamera = false;
                                SPJeepCan.m_stBasicInfo.bBackupCamera = true;
                            }
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            Intent intent = new Intent(EventUtils.CAR_TULE_XFY360_EVT);
                            intent.putExtra(EventUtils.CAR_TULE_XFY360_EVT_TRA, byData);
                            SPJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleSelectTireFillAlertCmd(byte[] byData) {
                            Log.i(SPJeepCan.TAG, "OnHandleSelectTireFillAlertCmd: " + EventUtils.bytesToHexString(byData));
                            if (byData.length < 8) {
                                return;
                            }
                            SPJeepCan.m_stBasicInfo.iFrontWheelSet = ((byData[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byData[4] & 255);
                            SPJeepCan.m_stBasicInfo.iRearWheelSet = ((byData[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byData[6] & 255);
                            SPJeepCan.m_stBasicInfo.iTireFillAlertUnit = byData[7] & 255;
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleGyroInfoCmd(byte[] byData) {
                            Log.i(SPJeepCan.TAG, "OnHandleGyroInfoCmd: " + EventUtils.bytesToHexString(byData));
                        }

                        public void OnHandleHybridTimetableCmd(byte[] byData) {
                            Log.i(SPJeepCan.TAG, "OnHandleCurWeeksHybridInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if (byData.length < 12) {
                                return;
                            }
                            if ((byData[3] & 1) > 0) {
                                SPJeepCan.m_stBasicInfo.bEnableSchedule = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bEnableSchedule = false;
                            }
                            SPJeepCan.m_stBasicInfo.iWeekdaysStartHour = byData[4] & 255;
                            SPJeepCan.m_stBasicInfo.iWeekdaysStartMin = byData[5] & 255;
                            SPJeepCan.m_stBasicInfo.iWeekdaysEndHour = byData[6] & 255;
                            SPJeepCan.m_stBasicInfo.iWeekdaysEndMin = byData[7] & 255;
                            SPJeepCan.m_stBasicInfo.iWeekendsStartHour = byData[8] & 255;
                            SPJeepCan.m_stBasicInfo.iWeekendsStartMin = byData[9] & 255;
                            SPJeepCan.m_stBasicInfo.iWeekendsEndHour = byData[10] & 255;
                            SPJeepCan.m_stBasicInfo.iWeekendsEndMin = byData[11] & 255;
                            if (byData.length > 17) {
                                SPJeepCan.m_stBasicInfo.iNextChargeStartsHour = byData[12] & 255;
                                SPJeepCan.m_stBasicInfo.iNextChargeStartsMin = byData[13] & 255;
                                SPJeepCan.m_stBasicInfo.iCharge120VHour = byData[14] & 255;
                                SPJeepCan.m_stBasicInfo.iCharge120VMin = byData[15] & 255;
                                SPJeepCan.m_stBasicInfo.iCharge240VHour = byData[16] & 255;
                                SPJeepCan.m_stBasicInfo.iCharge240VMin = byData[17] & 255;
                            }
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCurWeeksHybridInfoCmd(byte[] byData) {
                            Log.i(SPJeepCan.TAG, "OnHandleCurWeeksHybridInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if (byData.length < 17) {
                                return;
                            }
                            SPJeepCan.m_stBasicInfo.iCurWeekEngine[0] = byData[3] & 255;
                            SPJeepCan.m_stBasicInfo.iCurWeekBattery[0] = byData[4] & 255;
                            SPJeepCan.m_stBasicInfo.iCurWeekEngine[1] = byData[5] & 255;
                            SPJeepCan.m_stBasicInfo.iCurWeekBattery[1] = byData[6] & 255;
                            SPJeepCan.m_stBasicInfo.iCurWeekEngine[2] = byData[7] & 255;
                            SPJeepCan.m_stBasicInfo.iCurWeekBattery[2] = byData[8] & 255;
                            SPJeepCan.m_stBasicInfo.iCurWeekEngine[3] = byData[9] & 255;
                            SPJeepCan.m_stBasicInfo.iCurWeekBattery[3] = byData[10] & 255;
                            SPJeepCan.m_stBasicInfo.iCurWeekEngine[4] = byData[11] & 255;
                            SPJeepCan.m_stBasicInfo.iCurWeekBattery[4] = byData[12] & 255;
                            SPJeepCan.m_stBasicInfo.iCurWeekEngine[5] = byData[13] & 255;
                            SPJeepCan.m_stBasicInfo.iCurWeekBattery[5] = byData[14] & 255;
                            SPJeepCan.m_stBasicInfo.iCurWeekEngine[6] = byData[15] & 255;
                            SPJeepCan.m_stBasicInfo.iCurWeekBattery[6] = byData[16] & 255;
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandlePrevWeeksHybridInfoCmd(byte[] byData) {
                            Log.i(SPJeepCan.TAG, "OnHandlePrevWeeksHybridInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if (byData.length < 17) {
                                return;
                            }
                            SPJeepCan.m_stBasicInfo.iPrevWeekEngine[0] = byData[3] & 255;
                            SPJeepCan.m_stBasicInfo.iPrevWeekBattery[0] = byData[4] & 255;
                            SPJeepCan.m_stBasicInfo.iPrevWeekEngine[1] = byData[5] & 255;
                            SPJeepCan.m_stBasicInfo.iPrevWeekBattery[1] = byData[6] & 255;
                            SPJeepCan.m_stBasicInfo.iPrevWeekEngine[2] = byData[7] & 255;
                            SPJeepCan.m_stBasicInfo.iPrevWeekBattery[2] = byData[8] & 255;
                            SPJeepCan.m_stBasicInfo.iPrevWeekEngine[3] = byData[9] & 255;
                            SPJeepCan.m_stBasicInfo.iPrevWeekBattery[3] = byData[10] & 255;
                            SPJeepCan.m_stBasicInfo.iPrevWeekEngine[4] = byData[11] & 255;
                            SPJeepCan.m_stBasicInfo.iPrevWeekBattery[4] = byData[12] & 255;
                            SPJeepCan.m_stBasicInfo.iPrevWeekEngine[5] = byData[13] & 255;
                            SPJeepCan.m_stBasicInfo.iPrevWeekBattery[5] = byData[14] & 255;
                            SPJeepCan.m_stBasicInfo.iPrevWeekEngine[6] = byData[15] & 255;
                            SPJeepCan.m_stBasicInfo.iPrevWeekBattery[6] = byData[16] & 255;
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleHybridStatusInfoCmd(byte[] byData) {
                            Log.i(SPJeepCan.TAG, "OnHandleHybridStatusInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if (byData.length < 10) {
                                return;
                            }
                            SPJeepCan.m_stBasicInfo.iBatterySave = byData[3] & 1;
                            SPJeepCan.m_stBasicInfo.iBatteryCharge = (byData[3] >> 1) & 1;
                            SPJeepCan.m_stBasicInfo.ieSaveModeEngine = ((byData[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byData[5] & 255);
                            SPJeepCan.m_stBasicInfo.ieSaveModeBattery = ((byData[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byData[7] & 255);
                            SPJeepCan.m_stBasicInfo.ieSaveModeClimate = (byData[9] & 255) | ((byData[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCarDriveStatusInfoCmd(byte[] byData) {
                            Log.i(SPJeepCan.TAG, "OnHandleCarDriveStatusInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if (byData.length < 15) {
                                return;
                            }
                            SPJeepCan.m_stBasicInfo.iSteeringAngle = ((byData[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byData[4] & 255);
                            SPJeepCan.m_stBasicInfo.iTransferCase = (byData[5] >> 5) & 7;
                            SPJeepCan.m_stBasicInfo.iRearAxleLocker = (byData[5] >> 3) & 3;
                            SPJeepCan.m_stBasicInfo.iFrontAxleLocker = 3 & (byData[5] >> 1);
                            SPJeepCan.m_stBasicInfo.iSwayBar = byData[5] & 1;
                            SPJeepCan.m_stBasicInfo.iDrivSuspension = (byData[6] >> 4) & 15;
                            SPJeepCan.m_stBasicInfo.iSelecTerrain = byData[6] & 15;
                            SPJeepCan.m_stBasicInfo.iCoolantTemp = ((byData[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byData[8] & 255);
                            SPJeepCan.m_stBasicInfo.iOilTemp = ((byData[9] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byData[10] & 255);
                            SPJeepCan.m_stBasicInfo.iTransTemp = ((byData[11] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byData[12] & 255);
                            SPJeepCan.m_stBasicInfo.iOilPressure = ((byData[13] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byData[14] & 255);
                            SPJeepCan.m_stBasicInfo.iBatteryVoltage = byData[15] & 255;
                            if (byData.length > 17) {
                                SPJeepCan.m_stBasicInfo.iIntakeTemp = (byData[17] & 255) | ((byData[16] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            }
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCkMICSelectInfoCmd(byte[] byData) {
                            Log.i(SPJeepCan.TAG, "OnHandleCkMICSelectInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if ((byData[3] & 1) > 0) {
                                SPJeepCan.m_stBasicInfo.bMicSelect = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bMicSelect = false;
                            }
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCkAmbientLightInfoCmd(byte[] byData) {
                            Log.i(SPJeepCan.TAG, "OnHandleCkAmbientLightInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if (byData.length < 7) {
                                return;
                            }
                            Intent intent = new Intent("CanUtils.CAN_CK_AMBIENT_LIGHT_DATA_INFO_EVT");
                            intent.putExtra("info1", byData);
                            SPJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            if ((byData[3] & 128) > 0) {
                                SPJeepCan.m_stBasicInfo.bLightSpeed = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bLightSpeed = false;
                            }
                            if ((byData[3] & 64) > 0) {
                                SPJeepCan.m_stBasicInfo.bLightRotateSpeed = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bLightRotateSpeed = false;
                            }
                            if ((byData[3] & 32) > 0) {
                                SPJeepCan.m_stBasicInfo.bLightAccelerator = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bLightAccelerator = false;
                            }
                            if ((byData[3] & 16) > 0) {
                                SPJeepCan.m_stBasicInfo.bLightRadar = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bLightRadar = false;
                            }
                            if ((byData[3] & 8) > 0) {
                                SPJeepCan.m_stBasicInfo.bAuto7ColorGradient = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bAuto7ColorGradient = false;
                            }
                            if ((byData[3] & 4) > 0) {
                                SPJeepCan.m_stBasicInfo.bAuto7ColorJump = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bAuto7ColorJump = false;
                            }
                            if ((byData[3] & 2) > 0) {
                                SPJeepCan.m_stBasicInfo.bAuto3ColorGradient = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bAuto3ColorGradient = false;
                            }
                            if ((byData[3] & 1) > 0) {
                                SPJeepCan.m_stBasicInfo.bAuto3ColorJump = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bAuto3ColorJump = false;
                            }
                            SPJeepCan.m_stBasicInfo.iFixedColorSet = byData[4] & 255;
                            SPJeepCan.m_stBasicInfo.iRValue = byData[5] & 255;
                            SPJeepCan.m_stBasicInfo.iGValue = byData[6] & 255;
                            SPJeepCan.m_stBasicInfo.iBValue = byData[7] & 255;
                        }

                        public void OnHandleXbsKeyLightStatusCmd(byte[] bArr) {
                            Log.i(SPJeepCan.TAG, "OnHandleXbsKeyLightStatusCmd: " + EventUtils.bytesToHexString(bArr));
                            SPJeepCan.m_stBasicInfo.byLeftStatusLevel = bArr[3] & 255;
                            SPJeepCan.m_stBasicInfo.byRightStatusLevel = bArr[4] & 255;
                            if ((bArr[5] & 128) > 0) {
                                SPJeepCan.m_stBasicInfo.bPower = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bPower = false;
                            }
                            if ((bArr[5] & 64) > 0) {
                                SPJeepCan.m_stBasicInfo.bRadar = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bRadar = false;
                            }
                            if ((bArr[5] & 32) > 0) {
                                SPJeepCan.m_stBasicInfo.bWheelHeat = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bWheelHeat = false;
                            }
                            if ((bArr[5] & 16) > 0) {
                                SPJeepCan.m_stBasicInfo.bFrontRadar = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bFrontRadar = false;
                            }
                            if ((bArr[5] & 8) > 0) {
                                SPJeepCan.m_stBasicInfo.bRearRadar = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bRearRadar = false;
                            }
                            SPJeepCan.m_stBasicInfo.iSuspension = bArr[5] & 7;
                            if (bArr.length > 6) {
                                if ((bArr[6] & 1) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAUX1 = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAUX1 = false;
                                }
                                if ((bArr[6] & 2) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAUX2 = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAUX2 = false;
                                }
                                if ((bArr[6] & 4) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAUX3 = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAUX3 = false;
                                }
                                if ((bArr[6] & 8) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAUX4 = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAUX4 = false;
                                }
                                if ((bArr[6] & 16) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAUX5 = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAUX5 = false;
                                }
                                if ((bArr[6] & 32) > 0) {
                                    SPJeepCan.m_stBasicInfo.bExhaustBrake = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bExhaustBrake = false;
                                }
                                if ((bArr[6] & 64) > 0) {
                                    SPJeepCan.m_stBasicInfo.bParkingAssistance = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bParkingAssistance = false;
                                }
                                if ((bArr[6] & 128) > 0) {
                                    SPJeepCan.m_stBasicInfo.bRadarOff = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bRadarOff = false;
                                }
                                Intent intent = new Intent(EventUtils.CAR_SET_RADAR_SWITCH_STATE_EVT);
                                intent.putExtra(EventUtils.CAR_RADAR_STATE_EVT_TRA, SPJeepCan.m_stBasicInfo.bRadarOff ? 1 : 0);
                                SPJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if (bArr.length > 7) {
                                if ((bArr[7] & 1) > 0) {
                                    SPJeepCan.m_stBasicInfo.bCollisionWarning = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bCollisionWarning = false;
                                }
                                if ((bArr[7] & 2) > 0) {
                                    SPJeepCan.m_stBasicInfo.bLaneChangeReminder = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bLaneChangeReminder = false;
                                }
                                if ((bArr[7] & 4) > 0) {
                                    SPJeepCan.m_stBasicInfo.bECO_Off = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bECO_Off = false;
                                }
                                if ((bArr[7] & 8) > 0) {
                                    SPJeepCan.m_stBasicInfo.bSPORT_On = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bSPORT_On = false;
                                }
                                if ((bArr[7] & 16) > 0) {
                                    SPJeepCan.m_stBasicInfo.bLaunch_On = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bLaunch_On = false;
                                }
                                if ((bArr[7] & 32) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAutoStartStop_XBS = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAutoStartStop_XBS = false;
                                }
                                if ((bArr[7] & 64) > 0) {
                                    SPJeepCan.m_stBasicInfo.bESP_OFF = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bESP_OFF = false;
                                }
                            }
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleXbsCarAirRearInfo(byte[] byData) {
                            Log.i(SPJeepCan.TAG, "OnHandleXbsCarAirRearInfo: " + EventUtils.bytesToHexString(byData));
                            if (byData.length >= 7) {
                                boolean z = false;
                                ArrayCopyUtil.arraycopy(byData, 3, SPJeepCan.this.mAirRearData, 0, 4);
                                if (!Arrays.equals(SPJeepCan.this.mAirRearData, SPJeepCan.this.mAirRearDataOld)) {
                                    ArrayCopyUtil.arraycopy(SPJeepCan.this.mAirRearData, 0, SPJeepCan.this.mAirRearDataOld, 0, 4);
                                    z = true;
                                }
                                if (z) {
                                    SPJeepCan.this.mHandler.sendMessage(SPJeepCan.this.mHandler.obtainMessage(SPJeepCan.WHAT_AIR_REAR_DATA, SPJeepCan.this.mAirRearData));
                                }
                            }
                        }

                        public void OnHandleCanCarXPSpeedInfoCmd(byte[] lpCmdData) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            byte[] bArr = {(byte) (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)), (byte) (lpCmdData[6] & 255), (byte) (lpCmdData[5] & 255)};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            SPJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            SPJeepCan.m_stBasicInfo.iCarSpeed = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                            SPJeepCan.this.sendCarSpeed();
                        }

                        public void OnHandleCytXfyCarAirInfo(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "OnHandleCytXfyCarAirInfo: " + EventUtils.bytesToHexString(bydata));
                            boolean z = false;
                            if (bydata[2] == 9) {
                                ArrayCopyUtil.arraycopy(bydata, 3, SPJeepCan.mAirData, 0, 9);
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 3, SPJeepCan.mAirData, 0, 8);
                            }
                            if (!Arrays.equals(SPJeepCan.mAirData, SPJeepCan.mAirDataold)) {
                                ArrayCopyUtil.arraycopy(SPJeepCan.mAirData, 0, SPJeepCan.mAirDataold, 0, SPJeepCan.mAirData.length);
                                z = true;
                            }
                            if (z) {
                                SPJeepCan.this.mHandler.sendMessage(SPJeepCan.this.mHandler.obtainMessage(4096, SPJeepCan.mAirData));
                                EventUtils.sendBroadcast(SPJeepCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", SPJeepCan.mAirData);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:78:0x0240  */
                        /* JADX WARN: Code duplicated, block: B:81:0x0245 A[PHI: r15
                          0x0245: PHI (r15v12 java.lang.String) = (r15v7 java.lang.String), (r15v38 java.lang.String), (r15v54 java.lang.String) binds: [B:79:0x0242, B:61:0x01b9, B:40:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
                        public void OnHandleOutSideCmd(byte[] bydata) {
                            String str;
                            String str2;
                            String str3;
                            Log.i(SPJeepCan.TAG, "OnHandleOutSideCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[3] & 255;
                            String strLoadTempText = " ";
                            if ((SPJeepCan.this.mCustomerType != 13 && SPJeepCan.this.mCustomerType != 53) || (SPJeepCan.this.mLogoType != 210 && SPJeepCan.this.mLogoType != 211 && SPJeepCan.this.mLogoType != 213 && SPJeepCan.this.mLogoType != 212)) {
                                if (SPJeepCan.this.mCarType == 282 || SPJeepCan.this.mCarType == 346) {
                                    if (SPJeepCan.this.mAirSupplierID == 18) {
                                        if ((bydata[4] & 255) == 1) {
                                            str = (i - 40) + "℉";
                                        } else {
                                            str = (i - 40) + "℃";
                                        }
                                        if (i == 254) {
                                            strLoadTempText = "--";
                                        } else if (i != 255) {
                                            strLoadTempText = str;
                                        }
                                    } else {
                                        if ((bydata[4] & 255) != 1) {
                                            if (SPJeepCan.this.mAirSupplierID == 25) {
                                                str2 = (((double) (i - 80)) * 0.5d) + "℃";
                                            } else {
                                                str2 = (((double) (i - 79)) * 0.5d) + "℃";
                                            }
                                        } else {
                                            str2 = (i - 40) + "℉";
                                        }
                                        strLoadTempText = str2;
                                        if (i == 0) {
                                            strLoadTempText = "--";
                                        }
                                    }
                                } else if (SPJeepCan.this.mLogoType == 97 || SPJeepCan.this.mLogoType == 98) {
                                    if (SPJeepCan.this.mAirSupplierID == 18) {
                                        if ((bydata[4] & 255) == 1) {
                                            str = (i - 40) + "℉";
                                        } else {
                                            str = (i - 40) + "℃";
                                        }
                                        if (i == 254) {
                                            strLoadTempText = "--";
                                        } else if (i != 255) {
                                            strLoadTempText = str;
                                        }
                                    } else {
                                        if (i == 0) {
                                            strLoadTempText = "--";
                                        } else {
                                            if ((bydata[4] & 255) == 1) {
                                                str3 = (i - 40) + "℉";
                                            } else {
                                                str3 = (((double) (i - 79)) * 0.5d) + "℃";
                                            }
                                            strLoadTempText = str3;
                                        }
                                        if ((bydata[4] & 255) != 1) {
                                            strLoadTempText = EventUtils.LoadTempText(SPJeepCan.this.mContext, strLoadTempText, SPJeepCan.this.mbTmpUnitC);
                                        }
                                    }
                                } else {
                                    String str4 = i != 0 ? (((double) (i - 79)) * 0.5d) + "℃" : "--";
                                    strLoadTempText = (bydata[4] & 255) == 1 ? EventUtils.LoadTempText(SPJeepCan.this.mContext, str4, false) : EventUtils.LoadTempText(SPJeepCan.this.mContext, str4, SPJeepCan.this.mbTmpUnitC);
                                }
                            } else {
                                if ((bydata[4] & 255) == 1) {
                                    str = (i - 40) + "℉";
                                } else {
                                    str = (i - 40) + "℃";
                                }
                                if (i == 254) {
                                    strLoadTempText = "--";
                                } else if (i != 255) {
                                    strLoadTempText = str;
                                }
                            }
                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                            intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                            SPJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                int unused = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused2 = SPJeepCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused3 = SPJeepCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(SPJeepCan.TAG, "OnHandleCanWheelKeyCmd iCanCar_button == " + SPJeepCan.iCanCar_button);
                                    int unused4 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused5 = SPJeepCan.receive_can_key_time = 0;
                                if (SPJeepCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused6 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (SPJeepCan.iCanCar_button <= 255) {
                                        if (SPJeepCan.iCanCar_button == 1) {
                                            int unused7 = SPJeepCan.g_byKeyVal = 18;
                                        } else if (SPJeepCan.iCanCar_button == 2) {
                                            int unused8 = SPJeepCan.g_byKeyVal = 19;
                                        } else if (SPJeepCan.iCanCar_button == 3) {
                                            int unused9 = SPJeepCan.g_byKeyVal = 2;
                                        } else if (SPJeepCan.iCanCar_button == 4) {
                                            int unused10 = SPJeepCan.g_byKeyVal = 3;
                                        } else {
                                            if (SPJeepCan.iCanCar_button != 5 && SPJeepCan.iCanCar_button != 6) {
                                                if (SPJeepCan.iCanCar_button == 7) {
                                                    int unused11 = SPJeepCan.g_byKeyVal = 16;
                                                } else if (SPJeepCan.iCanCar_button == 8) {
                                                    int unused12 = SPJeepCan.g_byKeyVal = 116;
                                                } else if (SPJeepCan.iCanCar_button == 9) {
                                                    int unused13 = SPJeepCan.g_byKeyVal = 23;
                                                } else if (SPJeepCan.iCanCar_button == 10) {
                                                    int unused14 = SPJeepCan.g_byKeyVal = 22;
                                                } else if (SPJeepCan.iCanCar_button == 16) {
                                                    int unused15 = SPJeepCan.g_byKeyVal = 54;
                                                } else if (SPJeepCan.iCanCar_button == 18) {
                                                    int unused16 = SPJeepCan.g_byKeyVal = 6;
                                                } else if (SPJeepCan.iCanCar_button == 19) {
                                                    int unused17 = SPJeepCan.g_byKeyVal = 17;
                                                } else if (SPJeepCan.iCanCar_button == 20) {
                                                    int unused18 = SPJeepCan.g_byKeyVal = 1;
                                                } else if (SPJeepCan.iCanCar_button == 21) {
                                                    int unused19 = SPJeepCan.g_byKeyVal = 85;
                                                } else if (SPJeepCan.iCanCar_button == 22) {
                                                    int unused20 = SPJeepCan.g_byKeyVal = 6;
                                                } else if (SPJeepCan.iCanCar_button == 27) {
                                                    int unused21 = SPJeepCan.g_byKeyVal = 1;
                                                } else if (SPJeepCan.iCanCar_button == 28) {
                                                    if (SPJeepCan.this.mAirSupplierID == 18) {
                                                        int unused22 = SPJeepCan.g_byKeyVal = 55;
                                                    } else {
                                                        int unused23 = SPJeepCan.g_byKeyVal = 6;
                                                    }
                                                } else if (SPJeepCan.iCanCar_button == 29) {
                                                    if (SPJeepCan.this.mAirSupplierID == 18) {
                                                        int unused24 = SPJeepCan.g_byKeyVal = 54;
                                                    }
                                                } else if (SPJeepCan.iCanCar_button == 48) {
                                                    if (EventUtils.checkActivityIsRuning(SPJeepCan.this.mContext, "com.szchoiceway.navigation", EventUtils.CAM_MODE_CLASS_NAME)) {
                                                        EventUtils.sendVoiceCtrlEvt(SPJeepCan.mApp.getApplicationContext(), "关闭车外监控", 0.0f);
                                                    } else {
                                                        EventUtils.startActivityIfNotRuning(SPJeepCan.this.getContext(), "com.szchoiceway.navigation", EventUtils.CAM_MODE_CLASS_NAME);
                                                    }
                                                } else if (SPJeepCan.iCanCar_button == 64) {
                                                    if (SPJeepCan.this.mAirSupplierID == 25) {
                                                        try {
                                                            Intent intent = new Intent("com.szchoiceway.canbus.Jeep.GotoPage");
                                                            intent.putExtra("GotoPageNum", 0);
                                                            SPJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                                            Intent intent2 = new Intent();
                                                            intent2.setComponent(new ComponentName("com.szchoiceway.canbus", "com.szchoiceway.canbus.Jeep.PAOffRoadHybridActivity"));
                                                            Bundle bundle = new Bundle();
                                                            bundle.putInt("GotoPageNum", 0);
                                                            intent2.putExtras(bundle);
                                                            intent2.setFlags(270532608);
                                                            SPJeepCan.this.mContext.startActivity(intent2);
                                                        } catch (Exception unused25) {
                                                        }
                                                    }
                                                    int unused26 = SPJeepCan.g_byKeyVal = 0;
                                                } else if (SPJeepCan.iCanCar_button == 128) {
                                                    if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                                        EventUtils.sendCarAirKey(SPJeepCan.this.mContext, 0);
                                                    }
                                                    int unused27 = SPJeepCan.g_byKeyVal = 0;
                                                } else if (SPJeepCan.iCanCar_button == 129) {
                                                    if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                                        EventUtils.sendCarAirKey(SPJeepCan.this.mContext, 8);
                                                    }
                                                    int unused28 = SPJeepCan.g_byKeyVal = 0;
                                                } else if (SPJeepCan.iCanCar_button == 130) {
                                                    if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                                        EventUtils.sendCarAirKey(SPJeepCan.this.mContext, 21);
                                                    }
                                                    int unused29 = SPJeepCan.g_byKeyVal = 0;
                                                } else if (SPJeepCan.iCanCar_button == 131) {
                                                    if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                                        EventUtils.sendCarAirKey(SPJeepCan.this.mContext, 3);
                                                    }
                                                    int unused30 = SPJeepCan.g_byKeyVal = 0;
                                                } else if (SPJeepCan.iCanCar_button == 132) {
                                                    if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                                        EventUtils.sendCarAirKey(SPJeepCan.this.mContext, 4);
                                                    }
                                                    int unused31 = SPJeepCan.g_byKeyVal = 0;
                                                } else if (SPJeepCan.iCanCar_button == 133) {
                                                    if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                                        EventUtils.sendCarAirKey(SPJeepCan.this.mContext, 12);
                                                    }
                                                    int unused32 = SPJeepCan.g_byKeyVal = 0;
                                                } else if (SPJeepCan.iCanCar_button == 134) {
                                                    if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                                        EventUtils.sendCarAirKey(SPJeepCan.this.mContext, 15);
                                                    }
                                                    int unused33 = SPJeepCan.g_byKeyVal = 0;
                                                } else if (SPJeepCan.iCanCar_button == 135) {
                                                    if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                                        EventUtils.sendCarAirKey(SPJeepCan.this.mContext, 16);
                                                    }
                                                    int unused34 = SPJeepCan.g_byKeyVal = 0;
                                                } else if (SPJeepCan.iCanCar_button == 136) {
                                                    if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                                        EventUtils.sendCarAirKey(SPJeepCan.this.mContext, 1);
                                                    }
                                                    int unused35 = SPJeepCan.g_byKeyVal = 0;
                                                } else if (SPJeepCan.iCanCar_button == 137) {
                                                    if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                                        EventUtils.sendCarAirKey(SPJeepCan.this.mContext, 2);
                                                    }
                                                    int unused36 = SPJeepCan.g_byKeyVal = 0;
                                                }
                                            } else {
                                                int unused37 = SPJeepCan.g_byKeyVal = 17;
                                            }
                                            int unused38 = SPJeepCan.iCanCar_button = 0;
                                        }
                                        int unused39 = SPJeepCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                SPJeepCan.access$5708();
                                if (SPJeepCan.iCanCar_button == 1) {
                                    int unused40 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused41 = SPJeepCan.g_byKeyVal = 18;
                                } else if (SPJeepCan.iCanCar_button == 2) {
                                    int unused42 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused43 = SPJeepCan.g_byKeyVal = 19;
                                } else if (SPJeepCan.iCanCar_button == 3) {
                                    if (SPJeepCan.receive_can_key_time == 3) {
                                        int unused44 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused45 = SPJeepCan.g_byKeyVal = 7;
                                    }
                                } else if (SPJeepCan.iCanCar_button == 4) {
                                    if (SPJeepCan.receive_can_key_time == 3) {
                                        int unused46 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused47 = SPJeepCan.g_byKeyVal = 8;
                                    }
                                } else if (SPJeepCan.iCanCar_button == 131) {
                                    int unused48 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                        EventUtils.sendCarAirKey(SPJeepCan.this.mContext, 3);
                                    }
                                    int unused49 = SPJeepCan.g_byKeyVal = 0;
                                } else if (SPJeepCan.iCanCar_button == 132) {
                                    int unused50 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                        EventUtils.sendCarAirKey(SPJeepCan.this.mContext, 4);
                                    }
                                    int unused51 = SPJeepCan.g_byKeyVal = 0;
                                } else if (SPJeepCan.iCanCar_button == 136) {
                                    int unused52 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                        EventUtils.sendCarAirKey(SPJeepCan.this.mContext, 1);
                                    }
                                    int unused53 = SPJeepCan.g_byKeyVal = 0;
                                } else if (SPJeepCan.iCanCar_button == 137) {
                                    int unused54 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                        EventUtils.sendCarAirKey(SPJeepCan.this.mContext, 2);
                                    }
                                    int unused55 = SPJeepCan.g_byKeyVal = 0;
                                } else {
                                    int unused56 = SPJeepCan.g_byKeyVal = 0;
                                }
                            }
                            if (bydata[3] == 23 || bydata[3] == 24 || bydata[3] == 25 || bydata[3] == 26) {
                                int unused57 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                if (bydata[3] == 23) {
                                    int unused58 = SPJeepCan.g_byKeyVal = 0;
                                    SPJeepCan.this.setMainVol(true, bydata[4]);
                                } else if (bydata[3] == 24) {
                                    int unused59 = SPJeepCan.g_byKeyVal = 0;
                                    SPJeepCan.this.setMainVol(false, bydata[4]);
                                } else if (bydata[3] == 25) {
                                    try {
                                        if (SPJeepCan.mApp.getEvtService().getValidMode() == 1) {
                                            int unused60 = SPJeepCan.g_byKeyVal = 7;
                                        } else {
                                            int unused61 = SPJeepCan.g_byKeyVal = 2;
                                        }
                                    } catch (RemoteException e) {
                                        e.printStackTrace();
                                    }
                                } else if (bydata[3] == 26) {
                                    try {
                                        if (SPJeepCan.mApp.getEvtService().getValidMode() == 1) {
                                            int unused62 = SPJeepCan.g_byKeyVal = 8;
                                        } else {
                                            int unused63 = SPJeepCan.g_byKeyVal = 3;
                                        }
                                    } catch (RemoteException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                int unused64 = SPJeepCan.iCanCar_button = 0;
                            }
                            if (SPJeepCan.iCAN_RECE_BUTTON_FLAG != 0 || SPJeepCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(SPJeepCan.TAG, "Can key Num == " + SPJeepCan.g_byKeyVal);
                            if (SPJeepCan.mApp != null) {
                                SPJeepCan.sendBroadcastCanKeyExtra(SPJeepCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", SPJeepCan.g_byKeyVal);
                            }
                            int unused65 = SPJeepCan.g_byKeyVal = 0;
                        }

                        /* JADX WARN: Code duplicated, block: B:133:0x037e  */
                        /* JADX WARN: Code duplicated, block: B:148:0x03ea  */
                        /* JADX WARN: Code duplicated, block: B:173:0x0486  */
                        /* JADX WARN: Code duplicated, block: B:188:0x04f2  */
                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String string;
                            String string2;
                            byte b;
                            boolean z;
                            boolean z2;
                            boolean z3;
                            char c;
                            String string3;
                            String string4;
                            Log.i(SPJeepCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            boolean z4 = true;
                            if (SPJeepCan.this.mCarType != 98 && SPJeepCan.this.mCarType != 48 && SPJeepCan.this.mCarType != 47 && SPJeepCan.this.mCarType != 282 && SPJeepCan.this.mCarType != 346 && ((!SPJeepCan.this.mSpecialEdition || SPJeepCan.this.bBarAirOnOff) && SPJeepCan.this.mHeightPixels != 1280 && ((SPJeepCan.this.mCustomerType != 53 || SPJeepCan.this.mGongYangYear != 1) && (((SPJeepCan.this.mCustomerType != 4 && SPJeepCan.this.mCustomerType != 61) || SPJeepCan.this.mGongYangYear != 3) && (SPJeepCan.this.mAirSupplierID != 12 || SPJeepCan.this.mLogoType != 97))))) {
                                if (SPJeepCan.this.mAirSupplierID != 18) {
                                    return;
                                }
                                if (SPJeepCan.this.mLogoType != 97 && SPJeepCan.this.mLogoType != 210 && SPJeepCan.this.mLogoType != 212) {
                                    return;
                                }
                            }
                            if ((SPJeepCan.this.mCustomerType == 10 || SPJeepCan.this.mUINumber == 65 || SPJeepCan.this.mUINumber == 66) && (SPJeepCan.this.mLogoType == 210 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213)) {
                                return;
                            }
                            if (SPJeepCan.this.mAirSupplierID == 4 && (SPJeepCan.this.mLogoType == 98 || SPJeepCan.this.mLogoType == 97)) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                SPJeepCan.this.mCarAirState.bAirOn = true;
                            } else {
                                SPJeepCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                SPJeepCan.this.mCarAirState.bAcOn = true;
                            } else {
                                SPJeepCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                SPJeepCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                SPJeepCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                SPJeepCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                SPJeepCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                SPJeepCan.this.mCarAirState.bDualOn = false;
                            } else {
                                SPJeepCan.this.mCarAirState.bDualOn = true;
                            }
                            if ((bydata[4] & 128) > 0) {
                                SPJeepCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                SPJeepCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                SPJeepCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                SPJeepCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                SPJeepCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                SPJeepCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                SPJeepCan.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                SPJeepCan.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            if ((bydata[4] & 15) == 15) {
                                SPJeepCan.this.mCarAirState.bFunStrengthAuto = true;
                            } else {
                                SPJeepCan.this.mCarAirState.bFunStrengthAuto = false;
                            }
                            SPJeepCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            SPJeepCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            if (SPJeepCan.this.mCustomerType == 4) {
                                SPJeepCan.this.mbTmpUnitC = SPJeepCan.this.mProvider.getRecordBoolean("Sys_Tmp_Unit_set", SPJeepCan.this.mbTmpUnitC);
                                if (SPJeepCan.this.mCarAirState.m_byTempUnit == 0) {
                                    if (!SPJeepCan.this.mbTmpUnitC) {
                                        SPJeepCan.this.mProvider.updateRecord("Sys_Tmp_Unit_set", AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                    }
                                } else if (SPJeepCan.this.mbTmpUnitC) {
                                    SPJeepCan.this.mProvider.updateRecord("Sys_Tmp_Unit_set", AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                }
                            }
                            int i = bydata[5] & 255;
                            if (SPJeepCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (i == 0) {
                                    string4 = SPJeepCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i == 127) {
                                    string4 = "";
                                } else if (i != 255) {
                                    if (SPJeepCan.this.mCustomerType == 53) {
                                        if (i < 20 || i > 80) {
                                            string4 = "";
                                        } else {
                                            string4 = (i * 0.5f) + "°C";
                                        }
                                    } else if (i < 1 || i > 254) {
                                        string4 = "";
                                    } else {
                                        string4 = (i * 0.5f) + "°C";
                                    }
                                } else {
                                    string4 = SPJeepCan.this.mContext.getString(R.string.lbl_hi);
                                }
                                string = EventUtils.LoadTempText(SPJeepCan.this.mContext, string4, SPJeepCan.this.mbTmpUnitC);
                            } else if (i == 0) {
                                string = SPJeepCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (i == 127) {
                                string = "";
                            } else if (i != 255) {
                                if (SPJeepCan.this.mCustomerType != 53) {
                                    string = i + "°F";
                                } else if (i < 50 || i > 100) {
                                    string = "";
                                } else {
                                    string = i + "°F";
                                }
                            } else {
                                string = SPJeepCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!SPJeepCan.this.bYouTaiCar || SPJeepCan.this.mHeightPixels == 1280) {
                                SPJeepCan.this.mCarAirState.m_byLeftTemp = string;
                            } else {
                                SPJeepCan.this.mCarAirState.m_byRighTemp = string;
                            }
                            int i2 = bydata[6] & 255;
                            if (SPJeepCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (i2 == 0) {
                                    string3 = SPJeepCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i2 == 127) {
                                    string3 = "";
                                } else if (i2 != 255) {
                                    if (SPJeepCan.this.mCustomerType == 53) {
                                        if (i2 < 20 || i2 > 80) {
                                            string3 = "";
                                        } else {
                                            string3 = (i2 * 0.5f) + "°C";
                                        }
                                    } else if (i2 < 1 || i2 > 254) {
                                        string3 = "";
                                    } else {
                                        string3 = (i2 * 0.5f) + "°C";
                                    }
                                } else {
                                    string3 = SPJeepCan.this.mContext.getString(R.string.lbl_hi);
                                }
                                string2 = EventUtils.LoadTempText(SPJeepCan.this.mContext, string3, SPJeepCan.this.mbTmpUnitC);
                            } else if (i2 == 0) {
                                string2 = SPJeepCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (i2 == 127) {
                                string2 = "";
                            } else if (i2 != 255) {
                                if (SPJeepCan.this.mCustomerType != 53) {
                                    string2 = i2 + "°F";
                                } else if (i2 < 50 || i2 > 100) {
                                    string2 = "";
                                } else {
                                    string2 = i2 + "°F";
                                }
                            } else {
                                string2 = SPJeepCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!SPJeepCan.this.bYouTaiCar || SPJeepCan.this.mHeightPixels == 1280) {
                                SPJeepCan.this.mCarAirState.m_byRighTemp = string2;
                            } else {
                                SPJeepCan.this.mCarAirState.m_byLeftTemp = string2;
                            }
                            if (!SPJeepCan.this.mCarAirState.bAirOn) {
                                SPJeepCan.this.mCarAirState.m_byRighTemp = "";
                                SPJeepCan.this.mCarAirState.m_byLeftTemp = "";
                            }
                            if ((bydata[7] & 128) > 0) {
                                SPJeepCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                SPJeepCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                SPJeepCan.this.mCarAirState.bRearOn = true;
                            } else {
                                SPJeepCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[7] & 8) > 0) {
                                SPJeepCan.this.mCarAirState.bAcMax = true;
                            } else {
                                SPJeepCan.this.mCarAirState.bAcMax = false;
                            }
                            SPJeepCan.this.mCarAirState.bLeftSeatHotLevel = (bydata[8] >> 4) & 7;
                            SPJeepCan.this.mCarAirState.bRightSeatHotLevel = bydata[8] & 7;
                            if (SPJeepCan.this.mLogoType == 273) {
                                if ((bydata[9] & 1) > 0) {
                                    SPJeepCan.this.mCarAirState.bMaxFrontOn = true;
                                } else {
                                    SPJeepCan.this.mCarAirState.bMaxFrontOn = false;
                                }
                            }
                            if (bydata[2] >= 8) {
                                SPJeepCan.this.mCarAirState.byLeftColdLevel = (bydata[10] >> 4) & 7;
                                SPJeepCan.this.mCarAirState.byRightColdLevel = bydata[10] & 7;
                                if ((bydata[10] & 128) > 0) {
                                    SPJeepCan.this.mCarAirState.bWheelHeat = true;
                                    c = '\n';
                                    z3 = false;
                                } else {
                                    z3 = false;
                                    SPJeepCan.this.mCarAirState.bWheelHeat = false;
                                    c = '\n';
                                }
                                byte b2 = bydata[c];
                                b = 8;
                                if ((b2 & 8) > 0) {
                                    SPJeepCan.m_stBasicInfo.bPowerMirrors = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bPowerMirrors = z3;
                                }
                            } else {
                                b = 8;
                            }
                            if (bydata[2] >= b) {
                                boolean z5 = false;
                                for (int i3 = 0; i3 < 11; i3++) {
                                    if (SPJeepCan.this.mCustomerType != 53 || i3 != 4 || (bydata[i3] & 16) != 0 || SPJeepCan.this.mIsCarAirShow) {
                                        if (SPJeepCan.mAirDataold[i3] != bydata[i3]) {
                                            z5 = true;
                                        }
                                        SPJeepCan.mAirDataold[i3] = bydata[i3];
                                    }
                                }
                                z4 = z5;
                                z = false;
                            } else {
                                z = false;
                                ArrayCopyUtil.arraycopy(bydata, 0, SPJeepCan.mAirData, 0, 10);
                                if (Arrays.equals(SPJeepCan.mAirData, SPJeepCan.mAirDataold)) {
                                    z4 = false;
                                } else {
                                    ArrayCopyUtil.arraycopy(SPJeepCan.mAirData, 0, SPJeepCan.mAirDataold, 0, 10);
                                }
                            }
                            if (SPJeepCan.bFirstRecAir) {
                                boolean unused = SPJeepCan.bFirstRecAir = z;
                                SPJeepCan.this.mHandler.sendEmptyMessage(4096);
                                if (SPJeepCan.this.mAirSupplierID == 18 && ((SPJeepCan.this.mCarType == 282 || SPJeepCan.this.mCarType == 97 || SPJeepCan.this.mCarType == 98) && SPJeepCan.this.bWheelHotOld != SPJeepCan.this.mCarAirState.bWheelHeat)) {
                                    SPJeepCan.this.bWheelHotOld = SPJeepCan.this.mCarAirState.bWheelHeat;
                                }
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, SPJeepCan.this.mCarAirState);
                                SPJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                z2 = z;
                            } else {
                                z2 = z4;
                            }
                            Log.i(SPJeepCan.TAG, "******brefreshUI*****: " + z2);
                            if (z2) {
                                SPJeepCan.this.mHandler.sendEmptyMessage(4096);
                                if (SPJeepCan.this.mAirSupplierID == 18 && ((SPJeepCan.this.mCarType == 282 || SPJeepCan.this.mCarType == 97 || SPJeepCan.this.mCarType == 98) && SPJeepCan.this.bWheelHotOld != SPJeepCan.this.mCarAirState.bWheelHeat)) {
                                    SPJeepCan.this.bWheelHotOld = SPJeepCan.this.mCarAirState.bWheelHeat;
                                    SPJeepCan.this.mHandler.sendEmptyMessage(4099);
                                }
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, SPJeepCan.this.mCarAirState);
                                SPJeepCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:16:0x0116  */
                        public void OnHandleCanAirCmd_GY_siyi(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "******OnHandleCanAirCmd_GY_siyi*****: " + EventUtils.bytesToHexString(bydata));
                            SPJeepCan.this.mCarAirState.bLeftSeatHotLevel = (bydata[8] >> 4) & 7;
                            SPJeepCan.this.mCarAirState.bRightSeatHotLevel = bydata[8] & 7;
                            boolean z = true;
                            SPJeepCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            boolean z2 = false;
                            if (bydata[2] >= 8) {
                                SPJeepCan.this.mCarAirState.byLeftColdLevel = (bydata[10] >> 4) & 7;
                                SPJeepCan.this.mCarAirState.byRightColdLevel = 7 & bydata[10];
                                if ((bydata[10] & 128) > 0) {
                                    SPJeepCan.this.mCarAirState.bWheelHeat = true;
                                } else {
                                    SPJeepCan.this.mCarAirState.bWheelHeat = false;
                                }
                            }
                            if (bydata[2] >= 8) {
                                byte[] unused = SPJeepCan.mAirDataold = new byte[11];
                                SPJeepCan.this.mCarAirState.mAirData = new byte[11];
                                ArrayCopyUtil.arraycopy(bydata, 0, SPJeepCan.this.mCarAirState.mAirData, 0, 11);
                                if (Arrays.equals(SPJeepCan.this.mCarAirState.mAirData, SPJeepCan.mAirDataold)) {
                                    z = false;
                                } else {
                                    ArrayCopyUtil.arraycopy(SPJeepCan.this.mCarAirState.mAirData, 0, SPJeepCan.mAirDataold, 0, 11);
                                }
                            } else {
                                byte[] unused2 = SPJeepCan.mAirDataold = new byte[10];
                                SPJeepCan.this.mCarAirState.mAirData = new byte[10];
                                ArrayCopyUtil.arraycopy(bydata, 0, SPJeepCan.this.mCarAirState.mAirData, 0, 10);
                                if (Arrays.equals(SPJeepCan.this.mCarAirState.mAirData, SPJeepCan.mAirDataold)) {
                                    z = false;
                                } else {
                                    ArrayCopyUtil.arraycopy(SPJeepCan.this.mCarAirState.mAirData, 0, SPJeepCan.mAirDataold, 0, 10);
                                }
                            }
                            if (SPJeepCan.bFirstRecAir) {
                                boolean unused3 = SPJeepCan.bFirstRecAir = false;
                                SPJeepCan.this.mHandler.sendEmptyMessage(SPJeepCan.WHAT_AIR_GY_SIYI_DATA);
                            } else {
                                z2 = z;
                            }
                            if (z2) {
                                SPJeepCan.this.mHandler.sendEmptyMessage(SPJeepCan.WHAT_AIR_GY_SIYI_DATA);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null) {
                                return;
                            }
                            if (SPJeepCan.this.mCustomerType == 4 || SPJeepCan.this.mCustomerType == 61) {
                                if (bydata[3] >= 0 && bydata[3] <= 6) {
                                    SPJeepCan.m_stBackRadarInfo[0] = (byte) SPJeepCan.this.iRadarArray[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 6) {
                                    SPJeepCan.m_stBackRadarInfo[1] = (byte) SPJeepCan.this.iRadarArray[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 6) {
                                    SPJeepCan.m_stBackRadarInfo[2] = (byte) SPJeepCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 6) {
                                    SPJeepCan.m_stBackRadarInfo[3] = (byte) SPJeepCan.this.iRadarArray[bydata[6]];
                                }
                            } else if (bydata[2] == 4 || bydata[2] == 6 || bydata[2] == 7) {
                                if (bydata[3] >= 0 && bydata[3] <= 2) {
                                    if (bydata[3] == 2) {
                                        SPJeepCan.m_stBackRadarInfo[0] = (byte) SPJeepCan.this.iRadarArray[6];
                                    } else {
                                        SPJeepCan.m_stBackRadarInfo[0] = (byte) SPJeepCan.this.iRadarArray[bydata[3]];
                                    }
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 6) {
                                    SPJeepCan.m_stBackRadarInfo[1] = (byte) SPJeepCan.this.iRadarArray[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 6) {
                                    SPJeepCan.m_stBackRadarInfo[2] = (byte) SPJeepCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 2) {
                                    if (bydata[6] == 2) {
                                        SPJeepCan.m_stBackRadarInfo[3] = (byte) SPJeepCan.this.iRadarArray[6];
                                    } else {
                                        SPJeepCan.m_stBackRadarInfo[3] = (byte) SPJeepCan.this.iRadarArray[bydata[6]];
                                    }
                                }
                                if (bydata[2] == 6 || bydata[2] == 7) {
                                    if (bydata[7] >= 0 && bydata[7] <= 2) {
                                        if (bydata[7] == 2) {
                                            SPJeepCan.m_stHeadRadarInfo[0] = (byte) SPJeepCan.this.iRadarArray[6];
                                        } else {
                                            SPJeepCan.m_stHeadRadarInfo[0] = (byte) SPJeepCan.this.iRadarArray[bydata[7]];
                                        }
                                    }
                                    if (bydata[8] >= 0 && bydata[8] <= 2) {
                                        if (bydata[8] == 2) {
                                            SPJeepCan.m_stHeadRadarInfo[3] = (byte) SPJeepCan.this.iRadarArray[6];
                                        } else {
                                            SPJeepCan.m_stHeadRadarInfo[3] = (byte) SPJeepCan.this.iRadarArray[bydata[8]];
                                        }
                                    }
                                    if (bydata[2] == 7 && bydata[9] >= 0 && bydata[9] <= 6) {
                                        SPJeepCan.m_stHeadRadarInfo[1] = (byte) SPJeepCan.this.iRadarArray[bydata[9]];
                                        SPJeepCan.m_stHeadRadarInfo[2] = (byte) SPJeepCan.this.iRadarArray[bydata[9]];
                                    }
                                }
                            } else {
                                if (bydata[3] >= 0 && bydata[3] <= 6) {
                                    SPJeepCan.m_stBackRadarInfo[0] = (byte) SPJeepCan.this.iRadarArray[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 6) {
                                    SPJeepCan.m_stBackRadarInfo[1] = (byte) SPJeepCan.this.iRadarArray[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 6) {
                                    SPJeepCan.m_stBackRadarInfo[2] = (byte) SPJeepCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 6) {
                                    SPJeepCan.m_stBackRadarInfo[3] = (byte) SPJeepCan.this.iRadarArray[bydata[6]];
                                }
                            }
                            byte[] bArr = {1, SPJeepCan.m_stHeadRadarInfo[0], SPJeepCan.m_stHeadRadarInfo[1], SPJeepCan.m_stHeadRadarInfo[2], SPJeepCan.m_stHeadRadarInfo[3], SPJeepCan.m_stBackRadarInfo[0], SPJeepCan.m_stBackRadarInfo[1], SPJeepCan.m_stBackRadarInfo[2], SPJeepCan.m_stBackRadarInfo[3]};
                            if (SPJeepCan.mApp == null || SPJeepCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                EventUtils.sendBroadcastRadar(SPJeepCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanWheelKeyCmd(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanWheelKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (SPJeepCan.this.mLogoType == 115 || SPJeepCan.this.mLogoType == 116) {
                                if (bydata[3] != 0) {
                                    int unused = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused2 = SPJeepCan.receive_can_key_time = 0;
                                    if (bydata[3] != 0) {
                                        int unused3 = SPJeepCan.iCanCar_button = bydata[3] & 255;
                                        Log.i(SPJeepCan.TAG, "OnHandleCanWheelKeyCmd iCanCar_button == " + SPJeepCan.iCanCar_button);
                                        int unused4 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 1;
                                    }
                                } else if (bydata[3] == 0) {
                                    int unused5 = SPJeepCan.receive_can_key_time = 0;
                                    if (SPJeepCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                        int unused6 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        if (SPJeepCan.iCanCar_button <= 255) {
                                            if (SPJeepCan.iCanCar_button == 1) {
                                                int unused7 = SPJeepCan.g_byKeyVal = 18;
                                            } else if (SPJeepCan.iCanCar_button == 2) {
                                                int unused8 = SPJeepCan.g_byKeyVal = 19;
                                            } else if (SPJeepCan.iCanCar_button == 3) {
                                                int unused9 = SPJeepCan.g_byKeyVal = 3;
                                            } else if (SPJeepCan.iCanCar_button == 4) {
                                                int unused10 = SPJeepCan.g_byKeyVal = 2;
                                            } else if (SPJeepCan.iCanCar_button == 5) {
                                                int unused11 = SPJeepCan.g_byKeyVal = 16;
                                            } else if (SPJeepCan.iCanCar_button == 6) {
                                                int unused12 = SPJeepCan.g_byKeyVal = 14;
                                            } else if (SPJeepCan.iCanCar_button == 7) {
                                                int unused13 = SPJeepCan.g_byKeyVal = 116;
                                                SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent(EventUtils.TXZ_TRIGGERRECORD_BUTTON_KEYWORDS), UserHandle.ALL);
                                            } else if (SPJeepCan.iCanCar_button == 8) {
                                                int unused14 = SPJeepCan.g_byKeyVal = 23;
                                            }
                                            int unused15 = SPJeepCan.iCanCar_button = 0;
                                        }
                                    }
                                }
                            } else if (bydata[4] == 1) {
                                int unused16 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused17 = SPJeepCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused18 = SPJeepCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(SPJeepCan.TAG, "OnHandleCanWheelKeyCmd iCanCar_button == " + SPJeepCan.iCanCar_button);
                                    int unused19 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused20 = SPJeepCan.receive_can_key_time = 0;
                                if (SPJeepCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused21 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (SPJeepCan.iCanCar_button <= 255) {
                                        if (SPJeepCan.iCanCar_button == 17) {
                                            int unused22 = SPJeepCan.g_byKeyVal = 18;
                                        } else if (SPJeepCan.iCanCar_button == 18) {
                                            int unused23 = SPJeepCan.g_byKeyVal = 19;
                                        } else if (SPJeepCan.iCanCar_button == 19) {
                                            int unused24 = SPJeepCan.g_byKeyVal = 3;
                                        } else if (SPJeepCan.iCanCar_button == 20) {
                                            int unused25 = SPJeepCan.g_byKeyVal = 2;
                                        } else if (SPJeepCan.iCanCar_button == 21) {
                                            int unused26 = SPJeepCan.g_byKeyVal = 16;
                                        } else if (SPJeepCan.iCanCar_button == 22) {
                                            int unused27 = SPJeepCan.g_byKeyVal = 14;
                                        } else if (SPJeepCan.iCanCar_button == 23) {
                                            int unused28 = SPJeepCan.g_byKeyVal = 116;
                                        } else if (SPJeepCan.iCanCar_button == 24) {
                                            int unused29 = SPJeepCan.g_byKeyVal = 23;
                                        } else if (SPJeepCan.iCanCar_button == 25) {
                                            int unused30 = SPJeepCan.g_byKeyVal = 22;
                                        } else if (SPJeepCan.iCanCar_button == 26) {
                                            int unused31 = SPJeepCan.g_byKeyVal = 16;
                                        } else if (SPJeepCan.iCanCar_button == 27) {
                                            int unused32 = SPJeepCan.g_byKeyVal = 14;
                                        } else if (SPJeepCan.iCanCar_button == 28) {
                                            int unused33 = SPJeepCan.g_byKeyVal = 3;
                                        } else if (SPJeepCan.iCanCar_button == 29) {
                                            int unused34 = SPJeepCan.g_byKeyVal = 2;
                                        }
                                        int unused35 = SPJeepCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                SPJeepCan.access$5708();
                                if (SPJeepCan.iCanCar_button == 17) {
                                    int unused36 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused37 = SPJeepCan.g_byKeyVal = 18;
                                } else if (SPJeepCan.iCanCar_button == 18) {
                                    int unused38 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused39 = SPJeepCan.g_byKeyVal = 19;
                                } else if (SPJeepCan.iCanCar_button == 23) {
                                    if (SPJeepCan.receive_can_key_time == 3) {
                                        int unused40 = SPJeepCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused41 = SPJeepCan.g_byKeyVal = 17;
                                    }
                                } else {
                                    int unused42 = SPJeepCan.g_byKeyVal = 0;
                                }
                            }
                            if (SPJeepCan.iCAN_RECE_BUTTON_FLAG != 0 || SPJeepCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(SPJeepCan.TAG, "Can key Num == " + SPJeepCan.g_byKeyVal);
                            if (SPJeepCan.mApp != null) {
                                SPJeepCan.sendBroadcastCanKeyExtra(SPJeepCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", SPJeepCan.g_byKeyVal);
                            }
                            int unused43 = SPJeepCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            SPJeepCan.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                SPJeepCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                SPJeepCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                SPJeepCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                SPJeepCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                SPJeepCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                SPJeepCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (SPJeepCan.m_stBasicInfo.bDoorFLeftOn) {
                                SPJeepCan.mbyDoorData = (byte) (SPJeepCan.BIT_ON(SPJeepCan.mbyDoorData, 7) & 255);
                            } else {
                                SPJeepCan.mbyDoorData = (byte) (SPJeepCan.BIT_OFF(SPJeepCan.mbyDoorData, 7) & 255);
                            }
                            if (SPJeepCan.m_stBasicInfo.bDoorFRightOn) {
                                SPJeepCan.mbyDoorData = (byte) (SPJeepCan.BIT_ON(SPJeepCan.mbyDoorData, 6) & 255);
                            } else {
                                SPJeepCan.mbyDoorData = (byte) (SPJeepCan.BIT_OFF(SPJeepCan.mbyDoorData, 6) & 255);
                            }
                            if (SPJeepCan.m_stBasicInfo.bDoorRLeftOn) {
                                SPJeepCan.mbyDoorData = (byte) (SPJeepCan.BIT_ON(SPJeepCan.mbyDoorData, 5) & 255);
                            } else {
                                SPJeepCan.mbyDoorData = (byte) (SPJeepCan.BIT_OFF(SPJeepCan.mbyDoorData, 5) & 255);
                            }
                            if (SPJeepCan.m_stBasicInfo.bDoorRRightOn) {
                                SPJeepCan.mbyDoorData = (byte) (SPJeepCan.BIT_ON(SPJeepCan.mbyDoorData, 4) & 255);
                            } else {
                                SPJeepCan.mbyDoorData = (byte) (SPJeepCan.BIT_OFF(SPJeepCan.mbyDoorData, 4) & 255);
                            }
                            if (SPJeepCan.m_stBasicInfo.bBCMCoverOn) {
                                SPJeepCan.mbyDoorData = (byte) (SPJeepCan.BIT_ON(SPJeepCan.mbyDoorData, 3) & 255);
                            } else {
                                SPJeepCan.mbyDoorData = (byte) (SPJeepCan.BIT_OFF(SPJeepCan.mbyDoorData, 3) & 255);
                            }
                            if (SPJeepCan.m_stBasicInfo.bFrontCoverOn) {
                                SPJeepCan.mbyDoorData = (byte) (SPJeepCan.BIT_ON(SPJeepCan.mbyDoorData, 2) & 255);
                            } else {
                                SPJeepCan.mbyDoorData = (byte) (SPJeepCan.BIT_OFF(SPJeepCan.mbyDoorData, 2) & 255);
                            }
                            Log.i(SPJeepCan.TAG, "mbyDoorData: " + ((int) SPJeepCan.mbyDoorData));
                            if (SPJeepCan.mbyDoorDataOld != SPJeepCan.mbyDoorData) {
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, SPJeepCan.mbyDoorData);
                                SPJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if (SPJeepCan.this.mAirSupplierID != 18 || (SPJeepCan.this.mCarType != 282 && SPJeepCan.this.mCarType != 97 && SPJeepCan.this.mCarType != 98)) {
                                if (SPJeepCan.this.mAirSupplierID == 12 && SPJeepCan.this.mUINumber == 10022 && (SPJeepCan.this.mCarType == 97 || SPJeepCan.this.mCarType == 98)) {
                                    Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    boolean z = (bydata[4] & 128) > 0;
                                    boolean z2 = (bydata[4] & 64) > 0;
                                    if (z2 && z) {
                                        intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, EventUtils.CARTYPE_TOYOTA_FORTUNE_LO);
                                    } else if (z2) {
                                        intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                    } else if (z) {
                                        intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 64);
                                    } else {
                                        intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                    }
                                    SPJeepCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                    return;
                                }
                                Intent intent3 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                if ((bydata[4] & 16) > 0) {
                                    intent3.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                } else {
                                    intent3.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                }
                                SPJeepCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                return;
                            }
                            Intent intent4 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            int i = (bydata[4] >> 4) & 3;
                            if (i == 1) {
                                intent4.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                            } else if (i == 2) {
                                intent4.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 16);
                            } else {
                                intent4.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                            }
                            SPJeepCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(SPJeepCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            int unused = SPJeepCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = SPJeepCan.m_iWheelTrackData & 32767;
                            if (SPJeepCan.this.mCarType == 232) {
                                if ((SPJeepCan.m_iWheelTrackData & 32768) > 0) {
                                    iBIT_ON = SPJeepCan.BIT_ON((SupportMenu.USER_MASK - SPJeepCan.m_iWheelTrackData) / 26, 7);
                                } else {
                                    iBIT_ON = i / 26;
                                }
                            } else if (SPJeepCan.this.mCarType == 282 || SPJeepCan.this.mCarType == 346) {
                                if ((SPJeepCan.m_iWheelTrackData & 32768) > 0) {
                                    iBIT_ON = SPJeepCan.BIT_ON((SupportMenu.USER_MASK - SPJeepCan.m_iWheelTrackData) / 31, 7);
                                } else {
                                    iBIT_ON = i / 31;
                                }
                            } else if ((SPJeepCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = SPJeepCan.BIT_ON((SupportMenu.USER_MASK - SPJeepCan.m_iWheelTrackData) / 121, 7);
                            } else {
                                iBIT_ON = i / 121;
                            }
                            if (SPJeepCan.mApp != null) {
                                SPJeepCan.sendBroadcastCanDataExtra(SPJeepCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null) {
                                return;
                            }
                            if (SPJeepCan.this.mCustomerType == 4 || SPJeepCan.this.mCustomerType == 61) {
                                if (bydata[3] >= 0 && bydata[3] <= 6) {
                                    SPJeepCan.m_stHeadRadarInfo[0] = (byte) SPJeepCan.this.iRadarArray[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 6) {
                                    SPJeepCan.m_stHeadRadarInfo[1] = (byte) SPJeepCan.this.iRadarArray[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 6) {
                                    SPJeepCan.m_stHeadRadarInfo[2] = (byte) SPJeepCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 6) {
                                    SPJeepCan.m_stHeadRadarInfo[3] = (byte) SPJeepCan.this.iRadarArray[bydata[6]];
                                }
                            } else if (bydata[2] == 4 || bydata[2] == 6) {
                                if (bydata[3] >= 0 && bydata[3] <= 2) {
                                    if (bydata[3] == 2) {
                                        SPJeepCan.m_stHeadRadarInfo[0] = (byte) SPJeepCan.this.iRadarArray[6];
                                    } else {
                                        SPJeepCan.m_stHeadRadarInfo[0] = (byte) SPJeepCan.this.iRadarArray[bydata[3]];
                                    }
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 4) {
                                    SPJeepCan.m_stHeadRadarInfo[1] = (byte) (bydata[4] * 39);
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 4) {
                                    SPJeepCan.m_stHeadRadarInfo[2] = (byte) (bydata[5] * 39);
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 2) {
                                    if (bydata[6] == 2) {
                                        SPJeepCan.m_stHeadRadarInfo[3] = (byte) SPJeepCan.this.iRadarArray[6];
                                    } else {
                                        SPJeepCan.m_stHeadRadarInfo[3] = (byte) SPJeepCan.this.iRadarArray[bydata[6]];
                                    }
                                }
                                if (bydata[2] == 6) {
                                    if (bydata[7] >= 0 && bydata[7] <= 2) {
                                        if (bydata[7] == 2) {
                                            SPJeepCan.m_stHeadRadarInfo[0] = (byte) SPJeepCan.this.iRadarArray[6];
                                        } else {
                                            SPJeepCan.m_stHeadRadarInfo[0] = (byte) SPJeepCan.this.iRadarArray[bydata[7]];
                                        }
                                    }
                                    if (bydata[8] >= 0 && bydata[8] <= 2) {
                                        if (bydata[8] == 2) {
                                            SPJeepCan.m_stHeadRadarInfo[3] = (byte) SPJeepCan.this.iRadarArray[6];
                                        } else {
                                            SPJeepCan.m_stHeadRadarInfo[3] = (byte) SPJeepCan.this.iRadarArray[bydata[8]];
                                        }
                                    }
                                }
                            } else {
                                if (bydata[3] >= 0 && bydata[3] <= 6) {
                                    SPJeepCan.m_stHeadRadarInfo[0] = (byte) SPJeepCan.this.iRadarArray[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 6) {
                                    SPJeepCan.m_stHeadRadarInfo[1] = (byte) SPJeepCan.this.iRadarArray[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 6) {
                                    SPJeepCan.m_stHeadRadarInfo[2] = (byte) SPJeepCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 6) {
                                    SPJeepCan.m_stHeadRadarInfo[3] = (byte) SPJeepCan.this.iRadarArray[bydata[6]];
                                }
                            }
                            byte[] bArr = {1, SPJeepCan.m_stHeadRadarInfo[0], SPJeepCan.m_stHeadRadarInfo[1], SPJeepCan.m_stHeadRadarInfo[2], SPJeepCan.m_stHeadRadarInfo[3], SPJeepCan.m_stBackRadarInfo[0], SPJeepCan.m_stBackRadarInfo[1], SPJeepCan.m_stBackRadarInfo[2], SPJeepCan.m_stBackRadarInfo[3]};
                            if (SPJeepCan.mApp == null || SPJeepCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                EventUtils.sendBroadcastRadar(SPJeepCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanDriveAssistInfoCmd(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanDriveAssistInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            boolean z = true;
                            boolean z2 = false;
                            if ((bydata[3] & 128) > 0) {
                                SPJeepCan.this.bAutoStartStop = false;
                            } else {
                                SPJeepCan.this.bAutoStartStop = true;
                            }
                            if ((bydata[3] & 64) > 0) {
                                SPJeepCan.this.bAntiSlip = false;
                            } else {
                                SPJeepCan.this.bAntiSlip = true;
                            }
                            if ((bydata[3] & 32) > 0) {
                                SPJeepCan.this.bParkAssist = true;
                            } else {
                                SPJeepCan.this.bParkAssist = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                SPJeepCan.this.bSteepSlope = false;
                            } else {
                                SPJeepCan.this.bSteepSlope = true;
                            }
                            if ((bydata[3] & 8) > 0) {
                                SPJeepCan.this.bECOOff = false;
                            } else {
                                SPJeepCan.this.bECOOff = true;
                            }
                            if ((bydata[3] & 4) > 0) {
                                SPJeepCan.this.bSportOn = true;
                            } else {
                                SPJeepCan.this.bSportOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                SPJeepCan.this.bPCS = false;
                            } else {
                                SPJeepCan.this.bPCS = true;
                            }
                            if ((bydata[3] & 1) > 0) {
                                SPJeepCan.this.bAutoParking = false;
                            } else {
                                SPJeepCan.this.bAutoParking = true;
                            }
                            if (bydata.length >= 5) {
                                if ((bydata[4] & 128) > 0) {
                                    SPJeepCan.this.bLaneDeparture = false;
                                } else {
                                    SPJeepCan.this.bLaneDeparture = true;
                                }
                            }
                            SPJeepCan.this.mHandler.sendEmptyMessage(4096);
                            if (Arrays.equals(bydata, this.mDriveDataOld)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 0, this.mDriveDataOld, 0, 5);
                            }
                            if (SPJeepCan.this.bFirstRecCarInfo) {
                                SPJeepCan.this.bFirstRecCarInfo = false;
                                SPJeepCan.this.mHandler.sendEmptyMessage(4096);
                            } else {
                                z2 = z;
                            }
                            if (z2) {
                                SPJeepCan.this.mHandler.sendEmptyMessage(4096);
                                if (SPJeepCan.this.mAirSupplierID == 18 && (SPJeepCan.this.mCarType == 97 || SPJeepCan.this.mCarType == 98)) {
                                    return;
                                }
                                if (SPJeepCan.this.mCustomerType != 53) {
                                    SPJeepCan.this.mHandler.sendEmptyMessage(4099);
                                    return;
                                }
                                int delayTimeOut = SPJeepCan.this.getDelayTimeOut();
                                Log.i(SPJeepCan.TAG, "iDelayTime: " + delayTimeOut);
                                if (delayTimeOut != 0) {
                                    SPJeepCan.this.mHandler.sendEmptyMessage(4099);
                                }
                            }
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((SPJeepCan.this.mAirSupplierID == 12 || SPJeepCan.this.mUINumber == 10022) && SPJeepCan.this.mCarType == 282) {
                                Log.i(SPJeepCan.TAG, "TurnLight Type: " + (bydata[3] & 255));
                                Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                if ((bydata[3] & 128) > 0 || (bydata[3] & 64) > 0) {
                                    if ((bydata[3] & 64) > 0) {
                                        Log.i(SPJeepCan.TAG, "TurnLight Right On: ");
                                        intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                    } else {
                                        Log.i(SPJeepCan.TAG, "TurnLight Left On: ");
                                        intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 16);
                                    }
                                } else {
                                    Log.i(SPJeepCan.TAG, "TurnLight Off: ");
                                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                }
                                SPJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            SPJeepCan.this.iCarSpeed = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                            byte[] bArr = {(byte) SPJeepCan.this.iCarSpeed, SPJeepCan.this.byEngineSpeedH, SPJeepCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            SPJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            SPJeepCan.this.byEngineSpeedL = bydata[3];
                            SPJeepCan.this.byEngineSpeedH = bydata[4];
                            byte[] bArr = {(byte) SPJeepCan.this.iCarSpeed, SPJeepCan.this.byEngineSpeedH, SPJeepCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            SPJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanDrivetrainCmd(byte[] bydata) {
                            String str;
                            Log.i(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: " + (bydata[3] & 31));
                            if ((bydata[3] & 31) == 18) {
                                Log.e(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: 12");
                                SPJeepCan.m_stBasicInfo.Transfer = bydata[4] & 255;
                                SPJeepCan.m_stBasicInfo.Front_Axle = bydata[5] & 255;
                                SPJeepCan.m_stBasicInfo.Rear_Axle = bydata[6] & 255;
                            }
                            if ((bydata[3] & 31) == 17) {
                                Log.e(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: 11");
                                SPJeepCan.m_stBasicInfo.Sway_Bar = bydata[4] & 255;
                            }
                            if ((bydata[3] & 31) == 16) {
                                SPJeepCan.m_stBasicInfo.Steer = bydata[4] & 255;
                                if (bydata[5] >= 0 && bydata[5] <= 45) {
                                    SPJeepCan.m_stBasicInfo.Angle = bydata[5] & 255;
                                } else if (bydata[5] < 0) {
                                    SPJeepCan.m_stBasicInfo.Angle = 0;
                                } else if (bydata[5] > 45) {
                                    SPJeepCan.m_stBasicInfo.Angle = 45;
                                }
                                Log.e(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: 10==" + SPJeepCan.m_stBasicInfo.Angle);
                            }
                            if ((bydata[3] & 31) == 22) {
                                Log.e(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: 16");
                                SPJeepCan.m_stBasicInfo.gear = bydata[4] & 15;
                                SPJeepCan.m_stBasicInfo.gear_value = (bydata[4] >> 4) & 15;
                                SPJeepCan.m_stBasicInfo.power = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (bydata[6] & 255);
                            }
                            if ((bydata[3] & 31) == 23) {
                                Log.e(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: 17");
                                SPJeepCan.m_stBasicInfo.torque = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (bydata[5] & 255);
                            }
                            if ((bydata[3] & 31) == 24) {
                                Log.e(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: 18");
                                SPJeepCan.m_stBasicInfo.pitch = (((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (bydata[5] & 255)) - 180;
                            }
                            if ((bydata[3] & 31) == 25) {
                                Log.e(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: 19");
                                SPJeepCan.m_stBasicInfo.roll = (((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (bydata[5] & 255)) - 180;
                            }
                            if ((bydata[3] & 31) == 26) {
                                Log.e(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: 1A");
                                SPJeepCan.m_stBasicInfo.g_force_front = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (bydata[5] & 255);
                                SPJeepCan.m_stBasicInfo.g_force_front_peak = bydata[6] & 255;
                            }
                            if ((bydata[3] & 31) == 27) {
                                Log.e(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: 1B");
                                SPJeepCan.m_stBasicInfo.g_force_left = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (bydata[5] & 255);
                                SPJeepCan.m_stBasicInfo.g_force_rear_peak = bydata[6] & 255;
                            }
                            if ((bydata[3] & 31) == 28) {
                                Log.e(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: 1C");
                                SPJeepCan.m_stBasicInfo.g_force_left_peak = bydata[4] & 255;
                                SPJeepCan.m_stBasicInfo.g_force_right_peak = bydata[5] & 255;
                            }
                            if ((bydata[3] & 255) == 32) {
                                SPJeepCan.m_stBasicInfo.m_byFLTmpsData = bydata[4] & 255;
                                SPJeepCan.m_stBasicInfo.m_byFLTmpsWarn = (bydata[6] >> 7) & 1;
                                SPJeepCan.m_stBasicInfo.m_byFRTmpsData = bydata[5] & 255;
                                SPJeepCan.m_stBasicInfo.m_byFRTmpsWarn = (bydata[6] >> 6) & 1;
                                Log.e(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: 0x20 --->m_byFLTmpsWarn=" + SPJeepCan.m_stBasicInfo.m_byFLTmpsWarn + ",m_byFRTmpsWarn=" + SPJeepCan.m_stBasicInfo.m_byFRTmpsWarn);
                                SPJeepCan.this.sendTmpsData();
                            }
                            if ((bydata[3] & 255) == 33) {
                                Log.e(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: 0x21");
                                SPJeepCan.m_stBasicInfo.m_byRLTmpsData = bydata[4] & 255;
                                SPJeepCan.m_stBasicInfo.m_byRLTmpsWarn = (bydata[6] >> 7) & 1;
                                SPJeepCan.m_stBasicInfo.m_byRRTmpsData = bydata[5] & 255;
                                SPJeepCan.m_stBasicInfo.m_byRRTmpsWarn = (bydata[6] >> 6) & 1;
                                Log.e(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: 0x20 --->m_byRLTmpsData=" + SPJeepCan.m_stBasicInfo.m_byRLTmpsData + ",m_byRRTmpsData=" + SPJeepCan.m_stBasicInfo.m_byRRTmpsData);
                                SPJeepCan.this.sendTmpsData();
                            }
                            if ((bydata[3] & 255) == 34) {
                                Log.e(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: 0x22");
                                SPJeepCan.this.mDashboardInfo.setHangGrade(bydata[4] & 255);
                                SPJeepCan.this.sendDashboard(SPJeepCan.this.mDashboardInfo);
                            }
                            String str2 = "----";
                            if ((bydata[3] & 255) == 35) {
                                Log.e(SPJeepCan.TAG, "OnHandleCanDrivetrainCmd: 0x23");
                                SPJeepCan.this.mDashboardInfo.setOilLife(bydata[4] & 255);
                                int i = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (bydata[6] & 255);
                                if (i == 65534) {
                                    str = "----";
                                } else if (i != 65535) {
                                    str = i + " " + (SPJeepCan.m_stBasicInfo.bDistance == 1 ? "mi" : "KM");
                                } else {
                                    str = "";
                                }
                                SPJeepCan.this.mDashboardInfo.setDrivingMileage(str);
                                SPJeepCan.this.sendDashboard(SPJeepCan.this.mDashboardInfo);
                            }
                            if ((bydata[3] & 255) == 36) {
                                int i2 = ((bydata[4] << 16) & 16711680) + ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (bydata[6] & 255);
                                if (i2 != 16777214) {
                                    if (i2 != 16777215) {
                                        str2 = i2 + (SPJeepCan.m_stBasicInfo.bDistance == 1 ? " mi" : " KM");
                                    } else {
                                        str2 = "";
                                    }
                                }
                                SPJeepCan.this.mDashboardInfo.setTrailerTripDistance(str2);
                                SPJeepCan.this.sendDashboard(SPJeepCan.this.mDashboardInfo);
                            }
                            if ((bydata[3] & 255) == 37) {
                                SPJeepCan.this.mDashboardInfo.setTrailerBrakeState(bydata[4] & 255);
                                SPJeepCan.this.mDashboardInfo.setTrailerPercent(bydata[5] & 255);
                                SPJeepCan.this.mDashboardInfo.setTrailerGain(((bydata[6] & 255) / 10.0f) + "");
                                SPJeepCan.this.sendDashboard(SPJeepCan.this.mDashboardInfo);
                            }
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanAccessoryCmd(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanAccessoryCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 31) == 16) {
                                SPJeepCan.m_stBasicInfo.Coolant_Temp = bydata[4] & 255;
                                SPJeepCan.this.sendCoolantTemp();
                            }
                            if ((bydata[3] & 31) == 17) {
                                SPJeepCan.m_stBasicInfo.Trans_Temp = bydata[4] & 255;
                                SPJeepCan.this.sendTransTemp();
                            }
                            if ((bydata[3] & 31) == 18) {
                                SPJeepCan.m_stBasicInfo.Oil_Temp = bydata[4] & 255;
                                SPJeepCan.this.sendOilTemp();
                            }
                            if ((bydata[3] & 31) == 19) {
                                SPJeepCan.m_stBasicInfo.Battery_Voltage = bydata[4] & 255;
                            }
                            if ((bydata[3] & 31) == 20) {
                                SPJeepCan.m_stBasicInfo.Oil_Pressure = bydata[4] & 255;
                                SPJeepCan.this.sendOilPressure();
                            }
                            if ((bydata[3] & 31) == 21) {
                                SPJeepCan.m_stBasicInfo.iIntake_air_temp = bydata[4] & 255;
                            }
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanPowerFlowCmd(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanPowerFlowCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 31) == 16) {
                                SPJeepCan.m_stBasicInfo.Driver_Mode = bydata[4] & 255;
                            }
                            if ((bydata[3] & 31) == 17) {
                                SPJeepCan.m_stBasicInfo.Engine = ((bydata[4] & 255) << 8) + (bydata[5] & 255);
                                SPJeepCan.m_stBasicInfo.Climate = bydata[6] & 255;
                                SPJeepCan.m_stBasicInfo.Battery = bydata[7] & 255;
                                SPJeepCan.m_stBasicInfo.drive = bydata[8] & 255;
                                SPJeepCan.m_stBasicInfo.energy_flow = bydata[9] & 255;
                            }
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanVehicleControlSetCmd(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanVehicleControlSetCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            if (b == -128) {
                                if ((bydata[5] & 128) > 0) {
                                    SPJeepCan.m_stBasicInfo.bMaxRegeneration = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bMaxRegeneration = false;
                                }
                                if ((bydata[5] & 64) > 0) {
                                    SPJeepCan.m_stBasicInfo.bESaveCharging = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bESaveCharging = false;
                                }
                            } else if (b == -80) {
                                SPJeepCan.m_stBasicInfo.byCompassdeviation = (byte) (bydata[5] & 15);
                                SPJeepCan.m_stBasicInfo.byCompasspoint = (byte) (bydata[4] & 15);
                                if ((bydata[4] & 16) > 0) {
                                    SPJeepCan.m_stBasicInfo.byCompassCalibration = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.byCompassCalibration = false;
                                }
                            } else if (b == -64) {
                                if ((bydata[4] & 1) > 0) {
                                    SPJeepCan.m_stBasicInfo.bMenuAvailability = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bMenuAvailability = false;
                                }
                                if ((bydata[4] & 2) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAutomaticParkingBrakePark = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAutomaticParkingBrakePark = false;
                                }
                                Intent intent = new Intent();
                                intent.setAction("showServiceMenu");
                                intent.putExtra("serviceMenu", (int) bydata[5]);
                                SPJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                HeadlightMsg headlightMsg = SPJeepCan.this.mHeadlightMsg;
                                if (SPJeepCan.this.mAirSupplierID == 25) {
                                    if ((bydata[5] & 1) > 0) {
                                        SPJeepCan.m_stBasicInfo.bDeployStep = true;
                                    } else {
                                        SPJeepCan.m_stBasicInfo.bDeployStep = false;
                                    }
                                    if ((bydata[5] & 2) > 0) {
                                        SPJeepCan.m_stBasicInfo.bPowerSidestep = true;
                                    } else {
                                        SPJeepCan.m_stBasicInfo.bPowerSidestep = false;
                                    }
                                }
                            } else if (b == -52) {
                                SPJeepCan.m_stBasicInfo.iRamThemeNum = bydata[4] & 255;
                                Log.e(SPJeepCan.TAG, "OnHandleCanVehicleControlSetCmd: " + SPJeepCan.m_stBasicInfo.iRamThemeNum);
                            } else if (b != -32) {
                                if (b != 16) {
                                    if (b == 48) {
                                        if ((bydata[4] & 1) > 0) {
                                            SPJeepCan.m_stBasicInfo.bAutomaticDoorLocking = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bAutomaticDoorLocking = false;
                                        }
                                        if ((bydata[4] & 2) > 0) {
                                            SPJeepCan.m_stBasicInfo.bAutomaticallyUnlock = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bAutomaticallyUnlock = false;
                                        }
                                        if ((bydata[4] & 4) > 0) {
                                            SPJeepCan.m_stBasicInfo.bLockCarTurningLightsFlashing = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bLockCarTurningLightsFlashing = false;
                                        }
                                        SPJeepCan.m_stBasicInfo.bCarLockToneSounds2 = 3 & (bydata[4] >> 3);
                                        if ((bydata[4] & 32) > 0) {
                                            SPJeepCan.m_stBasicInfo.bSmartKeyPersonalization = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bSmartKeyPersonalization = false;
                                        }
                                        if ((bydata[4] & 64) > 0) {
                                            SPJeepCan.m_stBasicInfo.bPowerTailgateAlarm = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bPowerTailgateAlarm = false;
                                        }
                                        if ((bydata[4] & 128) > 0) {
                                            SPJeepCan.m_stBasicInfo.bDoorAlarm = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bDoorAlarm = false;
                                        }
                                        if ((bydata[5] & 1) > 0) {
                                            SPJeepCan.m_stBasicInfo.bFirstCarkeysToUnlock = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bFirstCarkeysToUnlock = false;
                                        }
                                        if ((bydata[5] & 2) > 0) {
                                            SPJeepCan.m_stBasicInfo.bDrivingAutomaticlatch = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bDrivingAutomaticlatch = false;
                                        }
                                        if ((bydata[5] & 4) > 0) {
                                            SPJeepCan.m_stBasicInfo.bKeylessEntry = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bKeylessEntry = false;
                                        }
                                        if (SPJeepCan.this.mCustomerType == 4 || SPJeepCan.this.mCustomerType == 61) {
                                            if ((bydata[6] & 128) > 0) {
                                                SPJeepCan.m_stBasicInfo.bRemoteStartHum = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bRemoteStartHum = false;
                                            }
                                        } else if ((bydata[6] & 1) > 0) {
                                            SPJeepCan.m_stBasicInfo.bRemoteStartHum = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bRemoteStartHum = false;
                                        }
                                        if ((bydata[6] & 2) > 0) {
                                            SPJeepCan.m_stBasicInfo.bRemoteDoorUnlock = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bRemoteDoorUnlock = false;
                                        }
                                    } else if (b == 80) {
                                        SPJeepCan.m_stBasicInfo.iTrailer = (bydata[4] & 240) >> 4;
                                        SPJeepCan.m_stBasicInfo.iTrailerBrakeType = bydata[4] & 15;
                                        SPJeepCan.m_stBasicInfo.iTrailerName = bydata[5] & 255;
                                    } else if (b == 96) {
                                        if ((bydata[4] & 128) > 0) {
                                            SPJeepCan.m_stBasicInfo.bAux1Type = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bAux1Type = false;
                                        }
                                        if ((bydata[4] & 64) > 0) {
                                            SPJeepCan.m_stBasicInfo.bAux1PowerSource = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bAux1PowerSource = false;
                                        }
                                        if ((bydata[4] & 32) > 0) {
                                            SPJeepCan.m_stBasicInfo.bAux1RecalledLastState = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bAux1RecalledLastState = false;
                                        }
                                        if ((bydata[4] & 8) > 0) {
                                            SPJeepCan.m_stBasicInfo.bAux2Type = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bAux2Type = false;
                                        }
                                        if ((bydata[4] & 4) > 0) {
                                            SPJeepCan.m_stBasicInfo.bAux2PowerSource = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bAux2PowerSource = false;
                                        }
                                        if ((bydata[4] & 2) > 0) {
                                            SPJeepCan.m_stBasicInfo.bAux2RecalledLastState = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bAux2RecalledLastState = false;
                                        }
                                        if ((bydata[5] & 128) > 0) {
                                            SPJeepCan.m_stBasicInfo.bAux3Type = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bAux3Type = false;
                                        }
                                        if ((bydata[5] & 64) > 0) {
                                            SPJeepCan.m_stBasicInfo.bAux3PowerSource = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bAux3PowerSource = false;
                                        }
                                        if ((bydata[5] & 32) > 0) {
                                            SPJeepCan.m_stBasicInfo.bAux3RecalledLastState = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bAux3RecalledLastState = false;
                                        }
                                        if ((bydata[5] & 8) > 0) {
                                            SPJeepCan.m_stBasicInfo.bAux4Type = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bAux4Type = false;
                                        }
                                        if ((bydata[5] & 4) > 0) {
                                            SPJeepCan.m_stBasicInfo.bAux4PowerSource = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bAux4PowerSource = false;
                                        }
                                        if ((bydata[5] & 2) > 0) {
                                            SPJeepCan.m_stBasicInfo.bAux4RecalledLastState = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bAux4RecalledLastState = false;
                                        }
                                    } else if (b == 112) {
                                        SPJeepCan.this.OnHandleCanPanelKeyInfo0x70Cmd(bydata);
                                    } else if (b == -112) {
                                        SPJeepCan.m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating2 = bydata[4] & 3;
                                    } else if (b != -111) {
                                        if (b == -96) {
                                            SPJeepCan.m_stBasicInfo.byParkingRadarParksense = (byte) (bydata[4] & 255 & 1);
                                            if ((bydata[4] & 2) > 0) {
                                                SPJeepCan.m_stBasicInfo.bRearRadarParkAssist = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bRearRadarParkAssist = false;
                                            }
                                            if ((bydata[4] & 4) > 0) {
                                                SPJeepCan.m_stBasicInfo.bParkingGuideLinesParkview = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bParkingGuideLinesParkview = false;
                                            }
                                            if ((bydata[4] & 8) > 0) {
                                                SPJeepCan.m_stBasicInfo.bParkingParkViewImageLine = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bParkingParkViewImageLine = false;
                                            }
                                            if ((bydata[4] & 16) > 0) {
                                                SPJeepCan.m_stBasicInfo.bHill_StartAssist = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bHill_StartAssist = false;
                                            }
                                            if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                                if ((bydata[4] & 32) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bTireFillingAssistance = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bTireFillingAssistance = false;
                                                }
                                            }
                                            SPJeepCan.m_stBasicInfo.bBusySpotAlert2 = (bydata[4] >> 6) & 3;
                                            SPJeepCan.m_stBasicInfo.byVolumeAgoParksense = (byte) (bydata[5] & 255 & 3);
                                            SPJeepCan.m_stBasicInfo.byAfterParksenseVolume = (byte) (((bydata[5] & 255) >> 2) & 3);
                                            if ((bydata[5] & 16) > 0) {
                                                SPJeepCan.m_stBasicInfo.bForwardCollisionWarning = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bForwardCollisionWarning = false;
                                            }
                                            if ((bydata[5] & 32) > 0) {
                                                SPJeepCan.m_stBasicInfo.bForwardWarningAutomaticBraking = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bForwardWarningAutomaticBraking = false;
                                            }
                                            SPJeepCan.m_stBasicInfo.iForwardWarningAutomaticBraking = (bydata[5] >> 5) & 3;
                                            Log.i(SPJeepCan.TAG, "OnHandleCanVehicleControlSetCmd: " + SPJeepCan.m_stBasicInfo.iForwardWarningAutomaticBraking);
                                            if ((bydata[5] & 128) > 0) {
                                                SPJeepCan.m_stBasicInfo.bReversingRearviewMirror = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bReversingRearviewMirror = false;
                                            }
                                            SPJeepCan.m_stBasicInfo.byLaneDepartureReadjustment = (byte) (bydata[6] & 3);
                                            if ((bydata[6] & 4) > 0) {
                                                SPJeepCan.m_stBasicInfo.bRain_sensingWipers = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bRain_sensingWipers = false;
                                            }
                                            if ((bydata[6] & 8) > 0) {
                                                SPJeepCan.m_stBasicInfo.bBackRadarAutomaticParking = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bBackRadarAutomaticParking = false;
                                            }
                                            if ((bydata[6] & 16) > 0) {
                                                SPJeepCan.m_stBasicInfo.bAutomaticParkingBrake = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bAutomaticParkingBrake = false;
                                            }
                                            if ((bydata[6] & 32) > 0) {
                                                SPJeepCan.m_stBasicInfo.bTractionControlButton = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bTractionControlButton = false;
                                            }
                                            if (SPJeepCan.this.mAirSupplierID == 25) {
                                                if ((bydata[6] & 32) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bForwardFacingCameraGuidelines = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bForwardFacingCameraGuidelines = false;
                                                }
                                            }
                                            SPJeepCan.m_stBasicInfo.byLaneDepartureWarning = (byte) ((bydata[6] >> 6) & 3);
                                        } else if (b == -95) {
                                            SPJeepCan.m_stBasicInfo.iForwardCollisionWarning = (byte) ((bydata[4] >> 6) & 3);
                                            if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                                if ((bydata[4] & 32) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bTraileBlindSpotAlert = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bTraileBlindSpotAlert = false;
                                                }
                                                if ((bydata[4] & 16) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bBedLowering = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bBedLowering = false;
                                                }
                                                if ((bydata[4] & 8) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bElectricPedal = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bElectricPedal = false;
                                                }
                                                if ((bydata[4] & 4) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bCargoCameraDynamicCenterLineCargo = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bCargoCameraDynamicCenterLineCargo = false;
                                                }
                                                if ((bydata[4] & 2) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bPowerSideStep = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bPowerSideStep = false;
                                                }
                                            }
                                            if ((SPJeepCan.this.mCustomerType != 53 || (SPJeepCan.this.mLogoType != 211 && SPJeepCan.this.mLogoType != 213 && SPJeepCan.this.mLogoType != 212 && SPJeepCan.this.mLogoType != 210)) && SPJeepCan.this.mAirSupplierID == 12) {
                                                if ((bydata[4] & 8) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bPaddleShifting = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bPaddleShifting = false;
                                                }
                                                if ((bydata[4] & 4) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bTireFillingAssistance = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bTireFillingAssistance = false;
                                                }
                                                SPJeepCan.m_stBasicInfo.iPowerSteering = bydata[4] & 3;
                                            }
                                            if (SPJeepCan.this.mAirSupplierID == 25) {
                                                SPJeepCan.m_stBasicInfo.iLaneSense = (bydata[5] >> 6) & 3;
                                                SPJeepCan.m_stBasicInfo.iPedestrianEmergencyBraking = (bydata[5] >> 2) & 3;
                                            }
                                        } else if (b == -48) {
                                            if ((bydata[4] & 1) > 0) {
                                                SPJeepCan.m_stBasicInfo.bOnOffAutomaticallyAdjust = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bOnOffAutomaticallyAdjust = false;
                                            }
                                            if ((bydata[4] & 2) > 0) {
                                                SPJeepCan.m_stBasicInfo.bTireJack = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bTireJack = false;
                                            }
                                            if ((bydata[4] & 4) > 0) {
                                                SPJeepCan.m_stBasicInfo.bTransportMode = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bTransportMode = false;
                                            }
                                            if ((bydata[4] & 8) > 0) {
                                                SPJeepCan.m_stBasicInfo.bWheelCalibrationMode = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bWheelCalibrationMode = false;
                                            }
                                            if ((bydata[4] & 16) > 0) {
                                                SPJeepCan.m_stBasicInfo.bSuspensionInforDisplay = true;
                                            } else {
                                                SPJeepCan.m_stBasicInfo.bSuspensionInforDisplay = false;
                                            }
                                            if (SPJeepCan.this.mCustomerType != 53 || (SPJeepCan.this.mLogoType != 211 && SPJeepCan.this.mLogoType != 213 && SPJeepCan.this.mLogoType != 212 && SPJeepCan.this.mLogoType != 210)) {
                                                if (SPJeepCan.this.mAirSupplierID == 12) {
                                                    if ((bydata[4] & 32) > 0) {
                                                        SPJeepCan.m_stBasicInfo.bAutoEntryOrExitSuspension = true;
                                                    } else {
                                                        SPJeepCan.m_stBasicInfo.bAutoEntryOrExitSuspension = false;
                                                    }
                                                    if ((bydata[5] & 1) > 0) {
                                                        SPJeepCan.m_stBasicInfo.bAeroMode = true;
                                                    } else {
                                                        SPJeepCan.m_stBasicInfo.bAeroMode = false;
                                                    }
                                                    if ((bydata[5] & 2) > 0) {
                                                        SPJeepCan.m_stBasicInfo.bFlashLightSwithLower = true;
                                                    } else {
                                                        SPJeepCan.m_stBasicInfo.bFlashLightSwithLower = false;
                                                    }
                                                    if ((bydata[5] & 4) > 0) {
                                                        SPJeepCan.m_stBasicInfo.bSoundHornWithLower = true;
                                                    } else {
                                                        SPJeepCan.m_stBasicInfo.bSoundHornWithLower = false;
                                                    }
                                                }
                                            } else {
                                                if ((bydata[4] & 32) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bAeroMode = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bAeroMode = false;
                                                }
                                                if ((bydata[4] & 64) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bFlashLightSwithLower = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bFlashLightSwithLower = false;
                                                }
                                                if ((bydata[4] & 128) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bSoundHornWithLower = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bSoundHornWithLower = false;
                                                }
                                            }
                                            if (SPJeepCan.this.mCustomerType == 4 || SPJeepCan.this.mAirSupplierID == 25 || SPJeepCan.this.mCustomerType == 61) {
                                                if ((bydata[6] & 1) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bLightsFlickerWhenLowered = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bLightsFlickerWhenLowered = false;
                                                }
                                                if ((bydata[6] & 2) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bHornHonksWhenTheRemoteControlIsLowered = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bHornHonksWhenTheRemoteControlIsLowered = false;
                                                }
                                                if ((bydata[6] & 4) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bAirSuspensionMode = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bAirSuspensionMode = false;
                                                }
                                                Log.i(SPJeepCan.TAG, "OnHandleCanVehicleControlSetCmd: " + SPJeepCan.m_stBasicInfo.bLightsFlickerWhenLowered + " | " + SPJeepCan.m_stBasicInfo.bHornHonksWhenTheRemoteControlIsLowered + " | " + SPJeepCan.m_stBasicInfo.bAirSuspensionMode);
                                            }
                                        } else if (b == -47) {
                                            SPJeepCan.m_stBasicInfo.ie_Save_Charging = bydata[4] & 3;
                                            SPJeepCan.m_stBasicInfo.iSport = 3 & (bydata[4] >> 2);
                                            SPJeepCan.m_stBasicInfo.iTheme = bydata[5] & 31;
                                        } else if (b == 0) {
                                            SPJeepCan.m_stBasicInfo.byLanguageSet = (byte) (bydata[4] & 255);
                                        } else if (b == 1) {
                                            SPJeepCan.m_stBasicInfo.byUnitSet = (byte) (bydata[4] & 255 & 1);
                                            if (SPJeepCan.this.mCustomerType == 53 && ((SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210) && (bydata[4] & 128) > 0)) {
                                                SPJeepCan.m_stBasicInfo.byUnitSet = (byte) 2;
                                            }
                                            if (SPJeepCan.this.mAirSupplierID == 18 && (SPJeepCan.this.mCarType == 282 || SPJeepCan.this.mCarType == 97 || SPJeepCan.this.mCarType == 98)) {
                                                SPJeepCan.m_stBasicInfo.byUnitSet = (byte) (bydata[5] & 7);
                                            }
                                            Log.i(SPJeepCan.TAG, "OnHandleCanVehicleControlSetCmd: " + ((int) SPJeepCan.m_stBasicInfo.byUnitSet));
                                            if (SPJeepCan.m_stBasicInfo.byUnitSet == 0) {
                                                SPJeepCan.this.mProvider.updateRecord("unitSet_info", AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                            } else {
                                                SPJeepCan.this.mProvider.updateRecord("unitSet_info", AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                            }
                                            SPJeepCan.m_stBasicInfo.bFuelConsumption = (byte) ((bydata[4] >> 1) & 3);
                                            SPJeepCan.m_stBasicInfo.bDistance = (byte) ((bydata[4] >> 3) & 1);
                                            SPJeepCan.m_stBasicInfo.bTemperature = (byte) ((bydata[4] >> 4) & 1);
                                            SPJeepCan.m_stBasicInfo.bPressure = (byte) (3 & (bydata[4] >> 5));
                                            if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                                SPJeepCan.m_stBasicInfo.iSpeed = (byte) (bydata[5] & 1);
                                            } else {
                                                SPJeepCan.m_stBasicInfo.iSpeed = (byte) ((bydata[4] >> 7) & 1);
                                            }
                                            SPJeepCan.this.mDashboardInfo.setFuelConsumptionUnit(SPJeepCan.m_stBasicInfo.bFuelConsumption);
                                            SPJeepCan.this.mDashboardInfo.setDistanceUnit(SPJeepCan.m_stBasicInfo.bDistance);
                                            SPJeepCan.this.sendTmpsData();
                                            SPJeepCan.this.sendCoolantTemp();
                                            SPJeepCan.this.sendTransTemp();
                                            SPJeepCan.this.sendOilTemp();
                                            SPJeepCan.this.sendOilPressure();
                                        } else if (b != 2) {
                                            if (b != 3) {
                                                if (b == 32) {
                                                    int i = bydata[4] & 127;
                                                    if (i == 0) {
                                                        SPJeepCan.m_stBasicInfo.byHeadlightsOffDelay = (byte) 0;
                                                    } else if (i == 30) {
                                                        SPJeepCan.m_stBasicInfo.byHeadlightsOffDelay = (byte) 1;
                                                    } else if (i == 60) {
                                                        SPJeepCan.m_stBasicInfo.byHeadlightsOffDelay = (byte) 2;
                                                    } else if (i == 90) {
                                                        SPJeepCan.m_stBasicInfo.byHeadlightsOffDelay = (byte) 3;
                                                    }
                                                    if ((bydata[5] & 128) > 0) {
                                                        SPJeepCan.m_stBasicInfo.bLockCarTurningLightsFlashing = true;
                                                    } else {
                                                        SPJeepCan.m_stBasicInfo.bLockCarTurningLightsFlashing = false;
                                                    }
                                                    int i2 = bydata[5] & 127;
                                                    if (i2 == 0) {
                                                        SPJeepCan.m_stBasicInfo.byHeadlightsAutomaticallyTurnOn = (byte) 0;
                                                    } else if (i2 == 30) {
                                                        SPJeepCan.m_stBasicInfo.byHeadlightsAutomaticallyTurnOn = (byte) 1;
                                                    } else if (i2 == 60) {
                                                        SPJeepCan.m_stBasicInfo.byHeadlightsAutomaticallyTurnOn = (byte) 2;
                                                    } else if (i2 == 90) {
                                                        SPJeepCan.m_stBasicInfo.byHeadlightsAutomaticallyTurnOn = (byte) 3;
                                                    }
                                                    if ((bydata[6] & 1) > 0) {
                                                        SPJeepCan.m_stBasicInfo.bDaytimeRunningLights = true;
                                                    } else {
                                                        SPJeepCan.m_stBasicInfo.bDaytimeRunningLights = false;
                                                    }
                                                    if ((bydata[6] & 2) > 0) {
                                                        SPJeepCan.m_stBasicInfo.bCorneringLights = true;
                                                    } else {
                                                        SPJeepCan.m_stBasicInfo.bCorneringLights = false;
                                                    }
                                                    if (SPJeepCan.this.mLogoType == 273) {
                                                        if ((bydata[4] & 128) > 0) {
                                                            SPJeepCan.m_stBasicInfo.bHeadlightWipersStartAutomatically = true;
                                                        } else {
                                                            SPJeepCan.m_stBasicInfo.bHeadlightWipersStartAutomatically = false;
                                                        }
                                                    } else if ((bydata[6] & 4) > 0) {
                                                        SPJeepCan.m_stBasicInfo.bHeadlightWipersStartAutomatically = true;
                                                    } else {
                                                        SPJeepCan.m_stBasicInfo.bHeadlightWipersStartAutomatically = false;
                                                    }
                                                    if ((bydata[6] & 8) > 0) {
                                                        SPJeepCan.m_stBasicInfo.bDimmingRearviewMirror = true;
                                                    } else {
                                                        SPJeepCan.m_stBasicInfo.bDimmingRearviewMirror = false;
                                                    }
                                                    if ((bydata[6] & 16) > 0) {
                                                        SPJeepCan.m_stBasicInfo.bAuto_DimmingHighBeams = true;
                                                    } else {
                                                        SPJeepCan.m_stBasicInfo.bAuto_DimmingHighBeams = false;
                                                    }
                                                    SPJeepCan.m_stBasicInfo.bHeadlightSensitivity = 3 & (bydata[6] >> 5);
                                                    if ((bydata[6] & 128) > 0) {
                                                        SPJeepCan.m_stBasicInfo.bGreetingLights = true;
                                                    } else {
                                                        SPJeepCan.m_stBasicInfo.bGreetingLights = false;
                                                    }
                                                } else if (b != 33) {
                                                    switch (b) {
                                                        case 64:
                                                            byte b2 = bydata[4];
                                                            if (b2 == 0) {
                                                                SPJeepCan.m_stBasicInfo.byEngineHeadlightsOffDelay = (byte) 0;
                                                            } else if (b2 == 30) {
                                                                SPJeepCan.m_stBasicInfo.byEngineHeadlightsOffDelay = (byte) 1;
                                                            } else if (b2 == 60) {
                                                                SPJeepCan.m_stBasicInfo.byEngineHeadlightsOffDelay = (byte) 2;
                                                            } else if (b2 == 90) {
                                                                SPJeepCan.m_stBasicInfo.byEngineHeadlightsOffDelay = (byte) 3;
                                                            }
                                                            byte b3 = bydata[5];
                                                            if (b3 == 0) {
                                                                SPJeepCan.m_stBasicInfo.byEnginePowerOffDelay = (byte) 0;
                                                            } else if (b3 == 3) {
                                                                SPJeepCan.m_stBasicInfo.byEnginePowerOffDelay = (byte) 1;
                                                            } else if (b3 == 20) {
                                                                SPJeepCan.m_stBasicInfo.byEnginePowerOffDelay = (byte) 2;
                                                            } else if (b3 == 40) {
                                                                SPJeepCan.m_stBasicInfo.byEnginePowerOffDelay = (byte) 3;
                                                            }
                                                            if ((bydata[6] & 1) > 0) {
                                                                SPJeepCan.m_stBasicInfo.bSeatConvenientAccess = true;
                                                            } else {
                                                                SPJeepCan.m_stBasicInfo.bSeatConvenientAccess = false;
                                                            }
                                                            if ((bydata[6] & 2) > 0) {
                                                                SPJeepCan.m_stBasicInfo.bHeadunitPowerOffMode = true;
                                                            } else {
                                                                SPJeepCan.m_stBasicInfo.bHeadunitPowerOffMode = false;
                                                            }
                                                            if ((bydata[6] & 4) > 0) {
                                                                SPJeepCan.m_stBasicInfo.bAutoStartStop = true;
                                                            } else {
                                                                SPJeepCan.m_stBasicInfo.bAutoStartStop = false;
                                                            }
                                                            break;
                                                        case 65:
                                                            if (SPJeepCan.this.mAirSupplierID != 18 || (SPJeepCan.this.mCarType != 282 && SPJeepCan.this.mCarType != 97 && SPJeepCan.this.mCarType != 98)) {
                                                                if (SPJeepCan.this.mAirSupplierID == 25) {
                                                                    byte b4 = bydata[4];
                                                                    if (b4 == 0) {
                                                                        SPJeepCan.m_stBasicInfo.iDoorOnKeyOffPowerDelay = 0;
                                                                    } else if (b4 == 3) {
                                                                        SPJeepCan.m_stBasicInfo.iDoorOnKeyOffPowerDelay = 1;
                                                                    } else if (b4 == 20) {
                                                                        SPJeepCan.m_stBasicInfo.iDoorOnKeyOffPowerDelay = 2;
                                                                    } else if (b4 == 40) {
                                                                        SPJeepCan.m_stBasicInfo.iDoorOnKeyOffPowerDelay = 3;
                                                                    }
                                                                    byte b5 = bydata[5];
                                                                    if (b5 == 0) {
                                                                        SPJeepCan.m_stBasicInfo.iDoorOffKeyOffPowerDelay = 0;
                                                                    } else if (b5 == 3) {
                                                                        SPJeepCan.m_stBasicInfo.iDoorOffKeyOffPowerDelay = 1;
                                                                    } else if (b5 == 20) {
                                                                        SPJeepCan.m_stBasicInfo.iDoorOffKeyOffPowerDelay = 2;
                                                                    } else if (b5 == 40) {
                                                                        SPJeepCan.m_stBasicInfo.iDoorOffKeyOffPowerDelay = 3;
                                                                    }
                                                                }
                                                            } else {
                                                                byte b6 = bydata[4];
                                                                if (b6 == 0) {
                                                                    SPJeepCan.m_stBasicInfo.iRadioOffDoorInstalled = 0;
                                                                } else if (b6 == 3) {
                                                                    SPJeepCan.m_stBasicInfo.iRadioOffDoorInstalled = 1;
                                                                } else if (b6 == 20) {
                                                                    SPJeepCan.m_stBasicInfo.iRadioOffDoorInstalled = 2;
                                                                } else if (b6 == 40) {
                                                                    SPJeepCan.m_stBasicInfo.iRadioOffDoorInstalled = 3;
                                                                }
                                                            }
                                                            break;
                                                        case 66:
                                                            if (SPJeepCan.this.mAirSupplierID == 18 && (SPJeepCan.this.mCarType == 282 || SPJeepCan.this.mCarType == 97 || SPJeepCan.this.mCarType == 98)) {
                                                                byte b7 = bydata[4];
                                                                if (b7 == 0) {
                                                                    SPJeepCan.m_stBasicInfo.iRadioOffDoorRemoved = 0;
                                                                } else if (b7 == 3) {
                                                                    SPJeepCan.m_stBasicInfo.iRadioOffDoorRemoved = 1;
                                                                } else if (b7 == 20) {
                                                                    SPJeepCan.m_stBasicInfo.iRadioOffDoorRemoved = 2;
                                                                } else if (b7 == 40) {
                                                                    SPJeepCan.m_stBasicInfo.iRadioOffDoorRemoved = 3;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.iLightLevel = bydata[4] & 15;
                                                    if (SPJeepCan.this.mCustomerType == 53 && (SPJeepCan.this.mLogoType == 211 || SPJeepCan.this.mLogoType == 213 || SPJeepCan.this.mLogoType == 212 || SPJeepCan.this.mLogoType == 210)) {
                                                        if ((bydata[5] & 1) > 0) {
                                                            SPJeepCan.m_stBasicInfo.bRearGuidanceLights_w_CargoLights = true;
                                                        } else {
                                                            SPJeepCan.m_stBasicInfo.bRearGuidanceLights_w_CargoLights = false;
                                                        }
                                                        if ((bydata[5] & 2) > 0) {
                                                            SPJeepCan.m_stBasicInfo.bSteeringDirectedLights = true;
                                                        } else {
                                                            SPJeepCan.m_stBasicInfo.bSteeringDirectedLights = false;
                                                        }
                                                    }
                                                }
                                            } else if (SPJeepCan.this.mCustomerType == 4 || SPJeepCan.this.mCustomerType == 61) {
                                                if ((bydata[6] & 1) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bMeterShowsTheOilSavingMode = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bMeterShowsTheOilSavingMode = false;
                                                }
                                                if ((bydata[6] & 2) > 0) {
                                                    SPJeepCan.m_stBasicInfo.bInstrumentDisplaysTheNavigationCornersInTurn = true;
                                                } else {
                                                    SPJeepCan.m_stBasicInfo.bInstrumentDisplaysTheNavigationCornersInTurn = false;
                                                }
                                            }
                                        } else if ((bydata[4] & 1) > 0) {
                                            SPJeepCan.m_stBasicInfo.bFuelSaver = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bFuelSaver = false;
                                        }
                                    } else if (SPJeepCan.this.mAirSupplierID == 18 && (SPJeepCan.this.mCarType == 282 || SPJeepCan.this.mCarType == 97 || SPJeepCan.this.mCarType == 98)) {
                                        if ((bydata[4] & 1) > 0) {
                                            SPJeepCan.m_stBasicInfo.bAutoStartsdrivingSeatAndSteereWheelHeating = true;
                                        } else {
                                            SPJeepCan.m_stBasicInfo.bAutoStartsdrivingSeatAndSteereWheelHeating = false;
                                        }
                                    }
                                } else if ((bydata[4] & 1) > 0) {
                                    SPJeepCan.m_stBasicInfo.bHill_StartAssist = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bHill_StartAssist = false;
                                }
                            } else if (SPJeepCan.this.mAirSupplierID != 25) {
                                if (SPJeepCan.this.mAirSupplierID == 18) {
                                    if ((bydata[4] & 1) > 0) {
                                        SPJeepCan.m_stBasicInfo.bDoubleFlashKey = true;
                                    } else {
                                        SPJeepCan.m_stBasicInfo.bDoubleFlashKey = false;
                                    }
                                }
                            } else {
                                if ((bydata[4] & 1) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAux1Type = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAux1Type = false;
                                }
                                if ((bydata[4] & 2) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAux1PowerSource = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAux1PowerSource = false;
                                }
                                if ((bydata[4] & 4) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAux1RecalledLastState = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAux1RecalledLastState = false;
                                }
                                if ((bydata[4] & 16) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAux2Type = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAux2Type = false;
                                }
                                if ((bydata[4] & 32) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAux2PowerSource = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAux2PowerSource = false;
                                }
                                if ((bydata[4] & 64) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAux2RecalledLastState = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAux2RecalledLastState = false;
                                }
                                if ((bydata[5] & 1) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAux3Type = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAux3Type = false;
                                }
                                if ((bydata[5] & 2) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAux3PowerSource = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAux3PowerSource = false;
                                }
                                if ((bydata[5] & 4) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAux3RecalledLastState = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAux3RecalledLastState = false;
                                }
                                if ((bydata[5] & 16) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAux4Type = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAux4Type = false;
                                }
                                if ((bydata[5] & 32) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAux4PowerSource = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAux4PowerSource = false;
                                }
                                if ((bydata[5] & 64) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAux4RecalledLastState = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAux4RecalledLastState = false;
                                }
                            }
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanVehicleControlSetCmd1(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanVehicleControlSetCmd1: " + EventUtils.bytesToHexString(bydata));
                            if (SPJeepCan.this.mLogoType != 210 && SPJeepCan.this.mLogoType != 212 && SPJeepCan.this.mLogoType != 211) {
                                SPJeepCan.m_stBasicInfo.byParkingRadarParksense = (byte) (((bydata[3] & 255) & EventUtils.CARTYPE_TOYOTA_FORTUNE_LO) >> 6);
                                SPJeepCan.m_stBasicInfo.byVolumeAgoParksense = (byte) (((bydata[3] & 255) & 48) >> 4);
                                SPJeepCan.m_stBasicInfo.byAfterParksenseVolume = (byte) (((bydata[3] & 255) & 12) >> 2);
                            }
                            if ((bydata[3] & 2) > 0) {
                                SPJeepCan.m_stBasicInfo.bRearBrakeAssist = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bRearBrakeAssist = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                SPJeepCan.m_stBasicInfo.bHill_StartAssist = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bHill_StartAssist = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                SPJeepCan.m_stBasicInfo.bAllowsAutomaticAtartService = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bAllowsAutomaticAtartService = false;
                            }
                            SPJeepCan.m_stBasicInfo.byHeadlightsOffDelay = (byte) (((bydata[5] & 255) & EventUtils.CARTYPE_TOYOTA_FORTUNE_LO) >> 6);
                            SPJeepCan.m_stBasicInfo.byHeadlightsAutomaticallyTurnOn = (byte) (((bydata[5] & 255) & 48) >> 4);
                            if ((bydata[5] & 8) > 0) {
                                SPJeepCan.m_stBasicInfo.bUnlockTurnlights = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bUnlockTurnlights = false;
                            }
                            if ((bydata[5] & 4) > 0) {
                                SPJeepCan.m_stBasicInfo.bDaytimeRunningLights = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bDaytimeRunningLights = false;
                            }
                            if ((bydata[5] & 1) > 0) {
                                SPJeepCan.m_stBasicInfo.bCornerassistlamp = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bCornerassistlamp = false;
                            }
                            if ((bydata[6] & 128) > 0) {
                                SPJeepCan.m_stBasicInfo.bDrivingAutomaticlatch = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bDrivingAutomaticlatch = false;
                            }
                            if ((bydata[6] & 64) > 0) {
                                SPJeepCan.m_stBasicInfo.bAutomaticallyUnlock = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bAutomaticallyUnlock = false;
                            }
                            SPJeepCan.m_stBasicInfo.byLockcarhorn = (byte) (((bydata[6] & 255) & EventUtils.CARTYPE_TOYOTA_FORTUNE_LO) >> 6);
                            if ((bydata[6] & 8) > 0) {
                                SPJeepCan.m_stBasicInfo.bFirstCarkeysToUnlock = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bFirstCarkeysToUnlock = false;
                            }
                            if ((bydata[6] & 4) > 0) {
                                SPJeepCan.m_stBasicInfo.bKeylessEntry = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bKeylessEntry = false;
                            }
                            if ((bydata[6] & 2) > 0) {
                                SPJeepCan.m_stBasicInfo.bSmartKeyPersonalization = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bSmartKeyPersonalization = false;
                            }
                            SPJeepCan.m_stBasicInfo.byEnginePowerOffDelay = (byte) (((bydata[7] & 255) & 96) >> 5);
                            if ((bydata[9] & 32) > 0) {
                                SPJeepCan.m_stBasicInfo.byLanguageSet = (byte) 1;
                            } else {
                                SPJeepCan.m_stBasicInfo.byLanguageSet = (byte) 0;
                            }
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanVehicleControlSetCmd2(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanVehicleControlSetCmd2: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            byte b2 = bydata[3];
                            SPJeepCan.m_stBasicInfo.byBusySpotAlert = (byte) ((bydata[4] & 192) >> 6);
                            if ((bydata[4] & 32) > 0) {
                                SPJeepCan.m_stBasicInfo.bParkingGuideLinesParkview = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bParkingGuideLinesParkview = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                SPJeepCan.m_stBasicInfo.bRain_sensingWipers = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bRain_sensingWipers = false;
                            }
                            if ((bydata[5] & 128) > 0) {
                                SPJeepCan.m_stBasicInfo.bHeadlightWipersStartAutomatically = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bHeadlightWipersStartAutomatically = false;
                            }
                            boolean z = SPJeepCan.this.mFirstSetSnd;
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                            if ((bydata[3] & 1) > 0) {
                                SPJeepCan.m_stBasicInfo.bAmplifier = true;
                            } else {
                                SPJeepCan.m_stBasicInfo.bAmplifier = false;
                            }
                            SPJeepCan.m_stBasicInfo.iVolume = bydata[4] & 255 & 127;
                            SPJeepCan.m_stBasicInfo.iFader = bydata[5] & 255;
                            SPJeepCan.m_stBasicInfo.iBalance = bydata[6] & 255;
                            SPJeepCan.m_stBasicInfo.iBass = bydata[7] & 255;
                            SPJeepCan.m_stBasicInfo.iMiddle = bydata[9] & 255;
                            SPJeepCan.m_stBasicInfo.iTreble = bydata[8] & 255;
                            if (bydata.length > 10) {
                                SPJeepCan.m_stBasicInfo.bySpeed = (byte) (bydata[10] & 255 & 15);
                                if ((bydata[10] & 64) > 0) {
                                    SPJeepCan.m_stBasicInfo.bSurround_Sound = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bSurround_Sound = false;
                                }
                                if ((bydata[10] & 128) > 0) {
                                    SPJeepCan.m_stBasicInfo.bAmp = true;
                                } else {
                                    SPJeepCan.m_stBasicInfo.bAmp = false;
                                }
                            }
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(SPJeepCan.TAG, "strCanVer: " + str);
                            if (SPJeepCan.mApp == null || SPJeepCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                SPJeepCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanCDTimeCmd(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanCDTimeCmd: " + EventUtils.bytesToHexString(bydata));
                            SPJeepCan.m_stBasicInfo.iCurrentTotal = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            SPJeepCan.m_stBasicInfo.iTotal = ((bydata[11] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[12] & 255);
                            SPJeepCan.m_stBasicInfo.iCurrTotalTimer = ((bydata[5] & 255) * 60 * 60) + ((bydata[6] & 255) * 60) + (bydata[7] & 255);
                            SPJeepCan.m_stBasicInfo.iCurrentHour = bydata[8] & 255;
                            SPJeepCan.m_stBasicInfo.iCurrentMin = bydata[9] & 255;
                            SPJeepCan.m_stBasicInfo.iCurrentSec = bydata[10] & 255;
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCDStatusCmd(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanCDStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[4] & 2) > 0 && (bydata[4] & 1) <= 0) {
                                SPJeepCan.m_stBasicInfo.byPlayMode = (byte) 1;
                            } else if ((bydata[4] & 2) <= 0 && (bydata[4] & 1) > 0) {
                                SPJeepCan.m_stBasicInfo.byPlayMode = (byte) 0;
                            } else {
                                SPJeepCan.m_stBasicInfo.byPlayMode = (byte) 2;
                            }
                            SPJeepCan.m_stBasicInfo.byPlayState = (byte) (bydata[3] & 15);
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCDSTextInfoCmd(byte[] bydata) {
                            Log.i(SPJeepCan.TAG, "OnHandleCanCDSTextInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            SPJeepCan.m_stBasicInfo.iInforType = bydata[3] & 255;
                            byte b = bydata[3];
                            int i = 0;
                            if (b != 1) {
                                if (b != 2) {
                                    if (b != 3) {
                                        if (b == 4) {
                                            if (SPJeepCan.m_stBasicInfo.iTotal == 0) {
                                                SPJeepCan.this.iTotalTrackBk = 0;
                                                if (SPJeepCan.mApp != null) {
                                                    SPJeepCan.mApp.ClearCDLstRecord();
                                                }
                                            } else if (SPJeepCan.this.iTotalTrackBk != SPJeepCan.m_stBasicInfo.iTotal) {
                                                SPJeepCan.this.iTotalTrackBk = SPJeepCan.m_stBasicInfo.iTotal;
                                                int i2 = 0;
                                                while (i2 < SPJeepCan.m_stBasicInfo.iTotal) {
                                                    stJeepCDInfo.CDInforListHolder cDInforListHolder = new stJeepCDInfo.CDInforListHolder();
                                                    int i3 = i2 + 1;
                                                    cDInforListHolder.miCurrTrackNum = i3 + ".";
                                                    if (bydata[4] == 16) {
                                                        StringBuffer stringBuffer = new StringBuffer();
                                                        for (int i4 = i; i4 < (bydata.length - 8) / 2; i4++) {
                                                            stringBuffer.append("\\u");
                                                            int i5 = i4 * 2;
                                                            int i6 = i5 + 8;
                                                            if ((bydata[i6] & 255) < 15) {
                                                                stringBuffer.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                                            }
                                                            stringBuffer.append(Integer.toHexString(bydata[i6] & 255));
                                                            int i7 = i5 + 7;
                                                            if ((bydata[i7] & 255) < 15) {
                                                                stringBuffer.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                                            }
                                                            stringBuffer.append(Integer.toHexString(bydata[i7] & 255));
                                                        }
                                                        cDInforListHolder.mTrackName = SPJeepCan.this.unicode2String(stringBuffer.toString());
                                                    } else if (bydata[4] == 17) {
                                                        try {
                                                            cDInforListHolder.mTrackName = new String(bydata, 7, bydata.length - 8, "unicode");
                                                        } catch (UnsupportedEncodingException e) {
                                                            e.printStackTrace();
                                                        }
                                                    }
                                                    cDInforListHolder.mTrackName = SPJeepCan.this.mContext.getString(R.string.lb_tracks) + i3;
                                                    if (SPJeepCan.mApp != null) {
                                                        SPJeepCan.mApp.addCDLstRecord(cDInforListHolder);
                                                    }
                                                    i2 = i3;
                                                    i = 0;
                                                }
                                            }
                                        }
                                    } else if (bydata[4] == 16) {
                                        StringBuffer stringBuffer2 = new StringBuffer();
                                        for (int i8 = 0; i8 < (bydata.length - 8) / 2; i8++) {
                                            stringBuffer2.append("\\u");
                                            int i9 = i8 * 2;
                                            int i10 = i9 + 8;
                                            if ((bydata[i10] & 255) < 15) {
                                                stringBuffer2.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                            }
                                            stringBuffer2.append(Integer.toHexString(bydata[i10] & 255));
                                            int i11 = i9 + 7;
                                            if ((bydata[i11] & 255) < 15) {
                                                stringBuffer2.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                            }
                                            stringBuffer2.append(Integer.toHexString(bydata[i11] & 255));
                                        }
                                        Log.i(SPJeepCan.TAG, "OnHandleCanCDSTextInfoCmd:" + stringBuffer2.toString());
                                        SPJeepCan.m_stBasicInfo.strsingerInfort = SPJeepCan.this.unicode2String(stringBuffer2.toString());
                                        Log.i(SPJeepCan.TAG, "OnHandleCanCDSTextInfoCmd: " + SPJeepCan.m_stBasicInfo.strsingerInfort);
                                    } else if (bydata[4] == 17) {
                                        try {
                                            SPJeepCan.m_stBasicInfo.strsingerInfort = new String(bydata, 7, bydata.length - 8, "unicode");
                                        } catch (UnsupportedEncodingException e2) {
                                            e2.printStackTrace();
                                        }
                                    }
                                } else if (bydata[4] == 16) {
                                    StringBuffer stringBuffer3 = new StringBuffer();
                                    for (int i12 = 0; i12 < (bydata.length - 8) / 2; i12++) {
                                        stringBuffer3.append("\\u");
                                        int i13 = i12 * 2;
                                        int i14 = i13 + 8;
                                        if ((bydata[i14] & 255) < 15) {
                                            stringBuffer3.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                        }
                                        stringBuffer3.append(Integer.toHexString(bydata[i14] & 255));
                                        int i15 = i13 + 7;
                                        if ((bydata[i15] & 255) < 15) {
                                            stringBuffer3.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                        }
                                        stringBuffer3.append(Integer.toHexString(bydata[i15] & 255));
                                    }
                                    Log.i(SPJeepCan.TAG, "OnHandleCanCDSTextInfoCmd:" + stringBuffer3.toString());
                                    SPJeepCan.m_stBasicInfo.strAlbumInfort = SPJeepCan.this.unicode2String(stringBuffer3.toString());
                                    Log.i(SPJeepCan.TAG, "OnHandleCanCDSTextInfoCmd: " + SPJeepCan.m_stBasicInfo.strAlbumInfort);
                                } else if (bydata[4] == 17) {
                                    try {
                                        SPJeepCan.m_stBasicInfo.strAlbumInfort = new String(bydata, 7, bydata.length - 8, "unicode");
                                    } catch (UnsupportedEncodingException e3) {
                                        e3.printStackTrace();
                                    }
                                }
                            } else if (bydata[4] == 16) {
                                StringBuffer stringBuffer4 = new StringBuffer();
                                for (int i16 = 0; i16 < (bydata.length - 8) / 2; i16++) {
                                    stringBuffer4.append("\\u");
                                    int i17 = i16 * 2;
                                    int i18 = i17 + 8;
                                    if ((bydata[i18] & 255) < 15) {
                                        stringBuffer4.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                    }
                                    stringBuffer4.append(Integer.toHexString(bydata[i18] & 255));
                                    int i19 = i17 + 7;
                                    if ((bydata[i19] & 255) < 15) {
                                        stringBuffer4.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                    }
                                    stringBuffer4.append(Integer.toHexString(bydata[i19] & 255));
                                }
                                Log.i(SPJeepCan.TAG, "OnHandleCanCDSTextInfoCmd:" + stringBuffer4.toString());
                                SPJeepCan.m_stBasicInfo.strSongInfort = SPJeepCan.this.unicode2String(stringBuffer4.toString());
                                Log.i(SPJeepCan.TAG, "OnHandleCanCDSTextInfoCmd: " + SPJeepCan.m_stBasicInfo.strSongInfort);
                            } else if (bydata[4] == 17) {
                                try {
                                    SPJeepCan.m_stBasicInfo.strSongInfort = new String(bydata, 7, bydata.length - 8, "unicode");
                                } catch (UnsupportedEncodingException e4) {
                                    e4.printStackTrace();
                                }
                                Log.i(SPJeepCan.TAG, "0x11 OnHandleCanCDSTextInfoCmd: " + SPJeepCan.m_stBasicInfo.strSongInfort);
                            }
                            Log.i(SPJeepCan.TAG, "OnHandleCanCDSTextInfoCmd.byInforType = " + SPJeepCan.m_stBasicInfo.iInforType);
                            Log.i(SPJeepCan.TAG, "OnHandleCanCDSTextInfoCmd.iPlayingTracks = " + SPJeepCan.m_stBasicInfo.iPlayingTracks);
                            Log.i(SPJeepCan.TAG, "OnHandleCanCDSTextInfoCmd.iPlayingTracks = " + SPJeepCan.m_stBasicInfo.iPlayingTracks);
                            Log.i(SPJeepCan.TAG, "OnHandleCanCDSTextInfoCmd.strSongInfort: " + SPJeepCan.m_stBasicInfo.strSongInfort);
                            Log.i(SPJeepCan.TAG, "OnHandleCanCDSTextInfoCmd.strCurTrackInfor: " + SPJeepCan.m_stBasicInfo.strCurTrackInfor);
                            SPJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    public void OnHandleCanPanelKeyInfo0x70Cmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanPanelKeyInfo0x70Cmd: " + EventUtils.bytesToHexString(bydata));
        if (bydata.length < 6) {
            return;
        }
        if ((bydata[5] & 128) > 0) {
            this.bAutoStartStop = false;
            m_stBasicInfo.bAutoStartStop_PanelKey = false;
        } else {
            this.bAutoStartStop = true;
            m_stBasicInfo.bAutoStartStop_PanelKey = true;
        }
        if ((bydata[5] & 64) > 0) {
            this.bAntiSlip = false;
        } else {
            this.bAntiSlip = true;
        }
        if ((bydata[5] & 32) > 0) {
            this.bSteepSlope = true;
        } else {
            this.bSteepSlope = false;
        }
        if ((bydata[5] & 16) > 0) {
            this.bAutoParking = false;
        } else {
            this.bAutoParking = true;
        }
        if ((bydata[5] & 8) > 0) {
            this.bECOOff = true;
        } else {
            this.bECOOff = false;
        }
        if ((bydata[5] & 4) > 0) {
            this.bSportOn = true;
        } else {
            this.bSportOn = false;
        }
        if ((bydata[5] & 2) > 0) {
            this.bPCS = true;
        } else {
            this.bPCS = false;
        }
        if ((bydata[5] & 1) > 0) {
            this.bLaneDeparture = true;
        } else {
            this.bLaneDeparture = false;
        }
        this.mHandler.sendEmptyMessage(4096);
        this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
    }

    public void stopProcessCmdThread() {
        Handler handler = this.mProcessHandler;
        if (handler != null) {
            handler.sendEmptyMessage(256);
        }
    }

    private void SendAck() {
        byte[] bArr = {-1};
        try {
            CanApp canApp = mApp;
            if (canApp != null && canApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = {13, 8, 0};
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 1);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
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

    public void sendTouchPosPACmd(int x, int y, int touchState) {
        SendCmdLstToCanbus(new byte[]{-52, 5, (byte) touchState, (byte) ((x >> 8) & 255), (byte) (x & 255), (byte) ((y >> 8) & 255), (byte) (y & 255)});
    }

    public void sendTouchPosSimpleCmd(int x, int y, int touchState) {
        SendCmdLstToCanbus(new byte[]{-123, 5, (byte) ((x >> 8) & 255), (byte) (x & 255), (byte) ((y >> 8) & 255), (byte) (y & 255), (byte) touchState});
    }

    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0 || this.mInCanUpgradeMode) {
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
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            mApp.getEvtService().sendCanbusData(bArr2);
            setOutputData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendAirCmdToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0 || this.mInCanUpgradeMode) {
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
            if (canApp != null && canApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[length + 1];
                    bArr2[0] = 48;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 1, length);
                    mApp.getEvtService().sendCanbusData(bArr2);
                    setOutputData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendSysRTCTimerToBGDAQIECan() {
        byte[] bArr = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
        if (this.mAirSupplierID == 25) {
            bArr = new byte[]{EventUtils.MCU_KEY_WAKE_UP, 7, 0, 0, 0, 0, 0, 0, 0};
        }
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        calendar.get(11);
        calendar.get(12);
        calendar.get(13);
        bArr[2] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[5] = (byte) calendar.get(11);
        } else {
            bArr[5] = (byte) (calendar.get(10) | 128);
        }
        bArr[6] = (byte) calendar.get(12);
        bArr[7] = (byte) calendar.get(13);
        if (this.mAirSupplierID == 25) {
            boolean z = calendar.getFirstDayOfWeek() == 1;
            int i4 = calendar.get(7);
            bArr[8] = (byte) ((z && (i4 = i4 + (-1)) == 0) ? 7 : i4);
        }
        SendCmdLstToCanbus(bArr);
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {-58, 4, 80, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[3] = (byte) calendar.get(11);
        bArr[4] = (byte) calendar.get(12);
        bArr[5] = (byte) calendar.get(13);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 4, 0, 0, 0, 0};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******2");
    }

    public void sendMSGToCan() {
        SendAirCmdToCanbus(new byte[]{-127, 1, 1});
        SendAirCmdToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 16, 1});
        Log.e(TAG, "****** sendMSGToCan ******");
    }

    public void sendQToCan_RZC(byte byItem) {
        byte[] bArr = {-15, 1, 5};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    private void setSonata8AirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar;
        View view = this.mCarAirView;
        if (view == null || (horizonSeekBar = (HorizonSeekBar) view.findViewById(R.id.HZSbAirLevel)) == null) {
            return;
        }
        if (horizonSeekBar != null) {
            horizonSeekBar.setMax(4);
        }
        if (level >= 5) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    private void setVWAirFanLvl(int level) {
        HorizonSeekBar horizonSeekBar;
        View view = this.mCarAirView;
        if (view == null || (horizonSeekBar = (HorizonSeekBar) view.findViewById(R.id.HZSbAirLevel)) == null) {
            return;
        }
        if (level >= 8) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:143:0x0269  */
    /* JADX WARN: Code duplicated, block: B:244:0x03b3 A[PHI: r0 r1 r5
      0x03b3: PHI (r0v73 int) = (r0v56 int), (r0v56 int), (r0v58 int), (r0v56 int) binds: [B:217:0x0372, B:218:0x0374, B:242:0x03af, B:215:0x036e] A[DONT_GENERATE, DONT_INLINE]
      0x03b3: PHI (r1v74 int) = (r1v57 int), (r1v57 int), (r1v59 int), (r1v57 int) binds: [B:217:0x0372, B:218:0x0374, B:242:0x03af, B:215:0x036e] A[DONT_GENERATE, DONT_INLINE]
      0x03b3: PHI (r5v9 int) = (r5v3 int), (r5v3 int), (r5v5 int), (r5v3 int) binds: [B:217:0x0372, B:218:0x0374, B:242:0x03af, B:215:0x036e] A[DONT_GENERATE, DONT_INLINE]] */
    public void OnRefreshCanAirInfo() {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Log.i(TAG, "OnRefreshCanAirInfo");
        if (this.mCarAirView == null) {
            return;
        }
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        if ((this.mCarType == 282 || (i11 = this.mLogoType) == 98 || i11 == 97 || ((i11 == 211 || i11 == 213) && this.mCarYear == 1)) && this.mCustomerType == 53) {
            if (!this.mCarAirState.bFunDirectHead && this.mCarAirState.bFunDirectLevel && !this.mCarAirState.bFunDirectFoot) {
                setAirBtnColor(R.id.btnFanMid, true);
            } else {
                setAirBtnColor(R.id.btnFanMid, false);
            }
        } else {
            setAirBtnColor(R.id.btnFanMid, this.mCarAirState.bFunDirectLevel);
        }
        if ((this.mCarType == 282 || (i10 = this.mLogoType) == 98 || i10 == 97 || ((i10 == 211 || i10 == 213) && this.mCarYear == 1)) && this.mCustomerType == 53) {
            if (!this.mCarAirState.bFunDirectHead && !this.mCarAirState.bFunDirectLevel && this.mCarAirState.bFunDirectFoot) {
                setAirBtnColor(R.id.btnFanDown, true);
            } else {
                setAirBtnColor(R.id.btnFanDown, false);
            }
        } else {
            setAirBtnColor(R.id.btnFanDown, this.mCarAirState.bFunDirectFoot);
        }
        setAirBtnColor(R.id.btnFWndDefrost, this.mCarAirState.bFunDirectHead);
        if (this.mCarAirState.bFunDirectFoot && this.mCarAirState.bFunDirectLevel) {
            setAirBtnColor(R.id.btnDownMid, true);
        } else {
            setAirBtnColor(R.id.btnDownMid, false);
        }
        if (this.mCarAirState.bFunDirectFoot && this.mCarAirState.bFunDirectHead) {
            setAirBtnColor(R.id.btnDownUp, true);
        } else {
            setAirBtnColor(R.id.btnDownUp, false);
        }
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
            if (imageButton instanceof DayNightImageButton) {
                ((DayNightImageButton) imageButton).onBtnSelect(this.mCarAirState.bAirOn);
            } else {
                imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
            }
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnSync, !this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnWheelHot, this.mCarAirState.bWheelHeat);
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        String str = this.mCarAirState.m_byLeftTemp;
        if (tempView != null) {
            tempView.setText(str);
        }
        String str2 = this.mCarAirState.m_byRighTemp;
        if (tempView2 != null) {
            tempView2.setText(str2);
        }
        setAirFanLevel(this.mCarAirState.byFunStrength);
        int i12 = this.mCarAirState.bLeftSeatHotLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.bLeftSeatHotLevel > 0);
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        int i13 = 3;
        if (i12 != 0) {
            if (i12 == 1 || i12 == 2 || i12 == 3) {
                int i14 = this.mCarType;
                if ((i14 != 282 && i14 != 346) || (i8 = this.mAirSupplierID) == 18 || i8 == 25) {
                    i9 = i12;
                } else if (i12 == 2) {
                    i9 = 3;
                } else if (i12 == 3) {
                    i9 = 2;
                } else {
                    i9 = i12;
                }
                if (textView != null) {
                    textView.setText(i9 + "");
                }
            }
        } else if (textView != null) {
            textView.setText("");
        }
        ImageView imageView = (ImageView) this.mCarAirView.findViewById(R.id.imgLeftSeatHot);
        if (imageView != null && i12 <= 3) {
            int i15 = this.mCarType;
            if ((i15 == 282 || i15 == 346) && (i7 = this.mAirSupplierID) != 18 && i7 != 25) {
                if (i12 == 2) {
                    i12 = 3;
                } else if (i12 == 3) {
                    i12 = 2;
                }
            }
            imageView.setImageLevel(i12);
        }
        int i16 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i16 != 0) {
            if (i16 == 1 || i16 == 2 || i16 == 3) {
                int i17 = this.mCarType;
                if ((i17 != 282 && i17 != 346) || (i5 = this.mAirSupplierID) == 18 || i5 == 25) {
                    i6 = i16;
                } else if (i16 == 2) {
                    i6 = 3;
                } else if (i16 == 3) {
                    i6 = 2;
                } else {
                    i6 = i16;
                }
                if (textView2 != null) {
                    textView2.setText("" + i6);
                }
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        ImageView imageView2 = (ImageView) this.mCarAirView.findViewById(R.id.imgRightSeatHot);
        if (imageView2 != null && i16 <= 3) {
            int i18 = this.mCarType;
            if ((i18 == 282 || i18 == 346) && (i4 = this.mAirSupplierID) != 18 && i4 != 25) {
                if (i16 == 2) {
                    i16 = 3;
                } else if (i16 == 3) {
                    i16 = 2;
                }
            }
            imageView2.setImageLevel(i16);
        }
        int i19 = this.mCarAirState.byLeftColdLevel;
        setAirBtnColor(R.id.btnLeftSeatCold, this.mCarAirState.byLeftColdLevel > 0);
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i19 != 0) {
            if ((i19 == 1 || i19 == 2 || i19 == 3) && textView3 != null) {
                int i20 = this.mCarType;
                if ((i20 == 282 || i20 == 346) && (i3 = this.mAirSupplierID) != 18 && i3 != 25) {
                    if (i19 == 2) {
                        i19 = 3;
                    } else if (i19 == 3) {
                        i19 = 2;
                    }
                }
                textView3.setText("" + i19);
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        int i21 = this.mCarAirState.byRightColdLevel;
        setAirBtnColor(R.id.btnRightSeatCold, this.mCarAirState.byRightColdLevel > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i21 != 0) {
            if ((i21 == 1 || i21 == 2 || i21 == 3) && textView4 != null) {
                int i22 = this.mCarType;
                if ((i22 == 282 || i22 == 346) && (i2 = this.mAirSupplierID) != 18 && i2 != 25) {
                    if (i21 == 2) {
                        i21 = 3;
                    } else if (i21 == 3) {
                        i21 = 2;
                    }
                }
                textView4.setText("" + i21);
            }
        } else if (textView4 != null) {
            textView4.setText("");
        }
        int i23 = this.mCarAirState.bLeftSeatHotLevel;
        int i24 = this.mCarAirState.byLeftColdLevel;
        int i25 = this.mCarAirState.bRightSeatHotLevel;
        int i26 = this.mCarAirState.byRightColdLevel;
        int i27 = this.mCarType;
        if ((i27 != 282 && i27 != 346) || (i = this.mAirSupplierID) == 18 || i == 25) {
            i13 = i26;
        } else {
            if (this.mCarAirState.bLeftSeatHotLevel == 2) {
                i23 = 3;
            } else if (this.mCarAirState.bLeftSeatHotLevel == 3) {
                i23 = 2;
            }
            if (this.mCarAirState.byLeftColdLevel == 2) {
                i24 = 3;
            } else if (this.mCarAirState.byLeftColdLevel == 3) {
                i24 = 2;
            }
            if (this.mCarAirState.bRightSeatHotLevel == 2) {
                i25 = 3;
            } else if (this.mCarAirState.bRightSeatHotLevel == 3) {
                i25 = 2;
            }
            if (this.mCarAirState.byRightColdLevel != 2) {
                if (this.mCarAirState.byRightColdLevel == 3) {
                    i13 = 2;
                } else {
                    i13 = i26;
                }
            }
        }
        ImageView imageView3 = (ImageView) this.mCarAirView.findViewById(R.id.imgLeftSeatHotColdBig);
        ImageView imageView4 = (ImageView) this.mCarAirView.findViewById(R.id.imgRightSeatHotColdBig);
        if (imageView3 != null) {
            if (i23 == 0 && i24 == 0) {
                imageView3.setVisibility(8);
            }
            if (i23 > 0 && i23 < 4) {
                imageView3.setVisibility(0);
                imageView3.setImageLevel(i23 - 1);
            }
            if (i24 > 0 && i24 < 4) {
                imageView3.setVisibility(0);
                imageView3.setImageLevel(i24 + 2);
            }
        }
        if (imageView4 != null) {
            if (i25 == 0 && i13 == 0) {
                imageView4.setVisibility(8);
            }
            if (i25 > 0 && i25 < 4) {
                imageView4.setVisibility(0);
                imageView4.setImageLevel(i25 - 1);
            }
            if (i13 > 0 && i13 < 4) {
                imageView4.setVisibility(0);
                imageView4.setImageLevel(i13 + 2);
            }
        }
        setAirBtnColor(R.id.btnAutoStartStop, this.bAutoStartStop);
        setAirBtnColor(R.id.btnAntiSlip, this.bAntiSlip);
        setAirBtnColor(R.id.btnParkAssist, this.bParkAssist);
        setAirBtnColor(R.id.btnSteepSlope, this.bSteepSlope);
        setAirBtnColor(R.id.btnSportMode, this.bSportOn);
        setAirBtnColor(R.id.btnAutoParking, this.bAutoParking);
        setAirBtnColor(R.id.btnPOff, this.bParkAssist);
        setAirBtnColor(R.id.btnLaneDeparture, this.bLaneDeparture);
        setAirBtnColor(R.id.btnESP, this.bAntiSlip);
        setAirBtnColor(R.id.btnECO, this.bECOOff);
        setAirBtnColor(R.id.btnPCS, this.bPCS);
    }

    private void setAirFanLevel(int level) {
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

    /* JADX WARN: Code duplicated, block: B:119:0x01d0 A[PHI: r0 r1 r4
      0x01d0: PHI (r0v18 int) = (r0v12 int), (r0v12 int), (r0v14 int), (r0v12 int) binds: [B:92:0x018f, B:93:0x0191, B:117:0x01cc, B:90:0x018b] A[DONT_GENERATE, DONT_INLINE]
      0x01d0: PHI (r1v34 int) = (r1v28 int), (r1v28 int), (r1v30 int), (r1v28 int) binds: [B:92:0x018f, B:93:0x0191, B:117:0x01cc, B:90:0x018b] A[DONT_GENERATE, DONT_INLINE]
      0x01d0: PHI (r4v10 int) = (r4v4 int), (r4v4 int), (r4v6 int), (r4v4 int) binds: [B:92:0x018f, B:93:0x0191, B:117:0x01cc, B:90:0x018b] A[DONT_GENERATE, DONT_INLINE]] */
    public void OnRefreshCanAirGYSiyiInfo() {
        int i;
        int i2;
        int i3;
        Log.i(TAG, "OnRefreshCanAirGYSiyiInfo");
        setAirBtnColor(R.id.btnWheelHot, this.mCarAirState.bWheelHeat);
        int i4 = this.mCarAirState.bLeftSeatHotLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.bLeftSeatHotLevel > 0);
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        int i5 = 3;
        if (i4 != 0) {
            if ((i4 == 1 || i4 == 2 || i4 == 3) && textView != null) {
                textView.setText(i4 + "");
            }
        } else if (textView != null) {
            textView.setText("");
        }
        ImageView imageView = (ImageView) this.mCarAirView.findViewById(R.id.imgLeftSeatHot);
        if (imageView != null && i4 <= 3) {
            int i6 = this.mCarType;
            if ((i6 == 282 || i6 == 346) && (i3 = this.mAirSupplierID) != 18 && i3 != 25) {
                if (i4 == 2) {
                    i4 = 3;
                } else if (i4 == 3) {
                    i4 = 2;
                }
            }
            imageView.setImageLevel(i4);
        }
        int i7 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i7 != 0) {
            if ((i7 == 1 || i7 == 2 || i7 == 3) && textView2 != null) {
                textView2.setText("" + i7);
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        ImageView imageView2 = (ImageView) this.mCarAirView.findViewById(R.id.imgRightSeatHot);
        if (imageView2 != null && i7 <= 3) {
            int i8 = this.mCarType;
            if ((i8 == 282 || i8 == 346) && (i2 = this.mAirSupplierID) != 18 && i2 != 25) {
                if (i7 == 2) {
                    i7 = 3;
                } else if (i7 == 3) {
                    i7 = 2;
                }
            }
            imageView2.setImageLevel(i7);
        }
        int i9 = this.mCarAirState.byLeftColdLevel;
        setAirBtnColor(R.id.btnLeftSeatCold, this.mCarAirState.byLeftColdLevel > 0);
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i9 != 0) {
            if ((i9 == 1 || i9 == 2 || i9 == 3) && textView3 != null) {
                textView3.setText("" + i9);
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        int i10 = this.mCarAirState.byRightColdLevel;
        setAirBtnColor(R.id.btnRightSeatCold, this.mCarAirState.byRightColdLevel > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i10 != 0) {
            if ((i10 == 1 || i10 == 2 || i10 == 3) && textView4 != null) {
                textView4.setText("" + i10);
            }
        } else if (textView4 != null) {
            textView4.setText("");
        }
        int i11 = this.mCarAirState.bLeftSeatHotLevel;
        int i12 = this.mCarAirState.byLeftColdLevel;
        int i13 = this.mCarAirState.bRightSeatHotLevel;
        int i14 = this.mCarAirState.byRightColdLevel;
        int i15 = this.mCarType;
        if ((i15 != 282 && i15 != 346) || (i = this.mAirSupplierID) == 18 || i == 25) {
            i5 = i14;
        } else {
            if (this.mCarAirState.bLeftSeatHotLevel == 2) {
                i11 = 3;
            } else if (this.mCarAirState.bLeftSeatHotLevel == 3) {
                i11 = 2;
            }
            if (this.mCarAirState.byLeftColdLevel == 2) {
                i12 = 3;
            } else if (this.mCarAirState.byLeftColdLevel == 3) {
                i12 = 2;
            }
            if (this.mCarAirState.bRightSeatHotLevel == 2) {
                i13 = 3;
            } else if (this.mCarAirState.bRightSeatHotLevel == 3) {
                i13 = 2;
            }
            if (this.mCarAirState.byRightColdLevel != 2) {
                if (this.mCarAirState.byRightColdLevel == 3) {
                    i5 = 2;
                } else {
                    i5 = i14;
                }
            }
        }
        ImageView imageView3 = (ImageView) this.mCarAirView.findViewById(R.id.imgLeftSeatHotColdBig);
        ImageView imageView4 = (ImageView) this.mCarAirView.findViewById(R.id.imgRightSeatHotColdBig);
        if (imageView3 != null) {
            if (i11 == 0 && i12 == 0) {
                imageView3.setVisibility(8);
            }
            if (i11 > 0 && i11 < 4) {
                imageView3.setVisibility(0);
                imageView3.setImageLevel(i11 - 1);
            }
            if (i12 > 0 && i12 < 4) {
                imageView3.setVisibility(0);
                imageView3.setImageLevel(i12 + 2);
            }
        }
        if (imageView4 != null) {
            if (i13 == 0 && i5 == 0) {
                imageView4.setVisibility(8);
            }
            if (i13 > 0 && i13 < 4) {
                imageView4.setVisibility(0);
                imageView4.setImageLevel(i13 - 1);
            }
            if (i5 <= 0 || i5 >= 4) {
                return;
            }
            imageView4.setVisibility(0);
            imageView4.setImageLevel(i5 + 2);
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

    void LoadCanSndSet() {
        SysProviderOpt sysProviderOpt = this.mProvider;
        if (sysProviderOpt != null) {
            m_stBasicInfo.iVolume = sysProviderOpt.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            m_stBasicInfo.iBalance = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 10);
            m_stBasicInfo.iFader = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 10);
            m_stBasicInfo.iBass = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 9);
            m_stBasicInfo.iMiddle = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 9);
            m_stBasicInfo.iTreble = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 9);
            m_stBasicInfo.bySpeed = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_BYSPEED_CAN, 0);
            if (this.mProvider.getRecordInteger(SysProviderOpt.SET_SURROUND_SOUND_CAN, 0) == 0) {
                m_stBasicInfo.bSurround_Sound = false;
            } else {
                m_stBasicInfo.bSurround_Sound = true;
            }
        }
    }

    void SendSndSetToCan() {
        int iBIT_OFF;
        int i = this.mLogoType;
        if (i == 116 || i == 115) {
            byte[] bArr = {-109, 6, 20, 10, 10, 10, 10, 10};
            bArr[2] = (byte) m_stBasicInfo.iVolume;
            bArr[3] = (byte) m_stBasicInfo.iBalance;
            bArr[4] = (byte) m_stBasicInfo.iFader;
            bArr[5] = (byte) m_stBasicInfo.iBass;
            bArr[6] = (byte) m_stBasicInfo.iMiddle;
            bArr[7] = (byte) m_stBasicInfo.iTreble;
            SendCmdLstToCanbus(bArr);
            return;
        }
        byte[] bArr2 = {-109, 7, 20, 10, 10, 10, 10, 10, 0};
        bArr2[2] = (byte) m_stBasicInfo.iVolume;
        bArr2[3] = (byte) m_stBasicInfo.iBalance;
        bArr2[4] = (byte) m_stBasicInfo.iFader;
        bArr2[5] = (byte) m_stBasicInfo.iBass;
        bArr2[6] = (byte) m_stBasicInfo.iMiddle;
        bArr2[7] = (byte) m_stBasicInfo.iTreble;
        int i2 = m_stBasicInfo.bySpeed << 1;
        if (m_stBasicInfo.bSurround_Sound) {
            iBIT_OFF = BIT_ON(i2, 0);
        } else {
            iBIT_OFF = BIT_OFF(i2, 0);
        }
        bArr2[8] = (byte) iBIT_OFF;
        SendCmdLstToCanbus(bArr2);
    }

    void showTipString(int resId) {
        Toast toast = this.mTip;
        if (toast != null) {
            toast.cancel();
        }
        this.mTip = Toast.makeText(this.mContext, resId, 0);
        WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
        int height = windowManager != null ? windowManager.getDefaultDisplay().getHeight() / 4 : 50;
        if (this.mProvider.getRecordBoolean("Sys_Wnd_In_Top", true)) {
            this.mTip.setGravity(48, 0, height - 30);
        } else {
            this.mTip.setGravity(48, 0, (height * 3) - 30);
        }
        this.mTip.show();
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

    public String unicode2String(String unicode) {
        StringBuffer stringBuffer = new StringBuffer();
        String[] strArrSplit = unicode.split("\\\\u");
        for (int i = 1; i < strArrSplit.length; i++) {
            Log.i(TAG, "unicode2String: " + strArrSplit[i]);
            stringBuffer.append((char) Integer.parseInt(strArrSplit[i], 16));
        }
        return stringBuffer.toString();
    }

    public void sendAmpSate(boolean state) {
        this.mHandler.sendEmptyMessage(22222);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void refreshCamryAirInfor(byte[] bArr) {
        String strLoadTempText;
        String strLoadTempText2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        int i2;
        int i3;
        int i4 = bArr[0] & 255;
        if (i4 == 0 || i4 == 255) {
            strLoadTempText = "";
        } else if (i4 == 16) {
            strLoadTempText = this.mContext.getString(R.string.lbl_lo);
        } else if (i4 == 80) {
            strLoadTempText = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i5 = i4 * 5;
            int i6 = this.mLogoType;
            if (i6 == 211 || i6 == 213 || i6 == 212 || i6 == 210) {
                if (!this.mbTmpUnitC) {
                    strLoadTempText = Integer.toString((i5 / 10) + 47) + "." + Integer.toString(i5 % 10) + "°F";
                } else {
                    strLoadTempText = Integer.toString(i5 / 10) + "." + Integer.toString(i5 % 10) + "°C";
                }
            } else if ((i6 == 98 || i6 == 97) && i4 / 10 > 40) {
                strLoadTempText = Integer.toString(i5 / 10) + "°F";
            } else {
                strLoadTempText = Integer.toString(i5 / 10) + "." + Integer.toString(i5 % 10) + "°C";
            }
        }
        int i7 = this.mLogoType;
        if (i7 != 211 && i7 != 213 && i7 != 212 && i7 != 210 && ((i7 != 98 && i7 != 97) || i4 <= 80)) {
            strLoadTempText = EventUtils.LoadTempText(this.mContext, strLoadTempText, this.mbTmpUnitC);
        }
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        if (tempView != null) {
            tempView.setText(strLoadTempText);
        }
        this.mCarAirState.m_byLeftTemp = strLoadTempText;
        int i8 = bArr[1] & 255;
        if (i8 == 0 || i8 == 255) {
            strLoadTempText2 = "";
        } else if (i8 == 16) {
            strLoadTempText2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i8 == 80) {
            strLoadTempText2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i9 = i8 * 5;
            int i10 = this.mLogoType;
            if (i10 == 211 || i10 == 213 || i10 == 212 || i10 == 210) {
                if (!this.mbTmpUnitC) {
                    strLoadTempText2 = Integer.toString((i9 / 10) + 47) + "." + Integer.toString(i9 % 10) + "°F";
                } else {
                    strLoadTempText2 = Integer.toString(i9 / 10) + "." + Integer.toString(i9 % 10) + "°C";
                }
            } else if ((i10 == 98 || i10 == 97) && (i3 = i9 / 10) > 40) {
                strLoadTempText2 = Integer.toString(i3) + "°F";
            } else {
                strLoadTempText2 = Integer.toString(i9 / 10) + "." + Integer.toString(i9 % 10) + "°C";
            }
        }
        int i11 = this.mLogoType;
        if (i11 != 211 && i11 != 213 && i11 != 212 && i11 != 210 && ((i11 != 98 && i11 != 97) || i4 <= 80)) {
            strLoadTempText2 = EventUtils.LoadTempText(this.mContext, strLoadTempText2, this.mbTmpUnitC);
        }
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        if (tempView2 != null) {
            tempView2.setText(strLoadTempText2);
        }
        this.mCarAirState.m_byRighTemp = strLoadTempText2;
        int i12 = bArr[2] & 15;
        if (i12 >= 0 && i12 <= 7) {
            this.mCarAirState.byFunStrength = i12;
            if (this.mLogoType != 210) {
                setVWAirFanLvl(i12);
            } else if (i12 >= 0 && i12 <= 4) {
                this.mCarAirState.byMaxFunStrengthStall = 4;
                setSonata8AirFanLevel(i12);
            }
        }
        if (i12 == 0) {
            if (tempView != null) {
                tempView.setText("");
            }
            this.mCarAirState.m_byLeftTemp = "";
            if (tempView2 != null) {
                tempView2.setText("");
            }
            this.mCarAirState.m_byRighTemp = "";
        }
        if (i12 > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
        }
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            if (imageButton instanceof DayNightImageButton) {
                ((DayNightImageButton) imageButton).onBtnSelect(this.mCarAirState.bAirOn);
            } else {
                imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
            }
        }
        switch (((bArr[2] & 240) >> 4) & 255) {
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
        setAirBtnColor(R.id.btnFWndDefrost, this.mCarAirState.bFunDirectHead);
        setAirBtnColor(R.id.btnFanMid, this.mCarAirState.bFunDirectLevel);
        setAirBtnColor(R.id.btnFanDown, this.mCarAirState.bFunDirectFoot);
        if (this.bFunHeadOld != this.mCarAirState.bFunDirectHead) {
            this.bFunHeadOld = this.mCarAirState.bFunDirectHead;
            z = true;
        } else {
            z = false;
        }
        if (this.bFunLevelOld != this.mCarAirState.bFunDirectLevel) {
            this.bFunLevelOld = this.mCarAirState.bFunDirectLevel;
            z = true;
        }
        if (this.bFunFootOld != this.mCarAirState.bFunDirectFoot) {
            this.bFunFootOld = this.mCarAirState.bFunDirectFoot;
            z = true;
        }
        if (z) {
            setAirWindModeAnimStart(0);
        }
        int i13 = this.mCustomerType;
        if (((i13 == 2 && ((i2 = this.mUINumber) == 71 || i2 == 103)) || i13 == 53) && ((i = this.mLogoType) == 210 || i == 212)) {
            z2 = 1;
        } else {
            int i14 = bArr[3] & 3;
            this.mCarAirState.bLeftSeatHotLevel = i14;
            setAirBtnColor(R.id.btnLeftSeatHot, i14 > 0);
            TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
            if (i14 != 0) {
                if ((i14 == 1 || i14 == 2 || i14 == 3) && textView != null) {
                    textView.setText("" + i14);
                }
            } else if (textView != null) {
                textView.setText("");
            }
            int i15 = (bArr[3] >> 4) & 3;
            this.mCarAirState.bRightSeatHotLevel = i15;
            setAirBtnColor(R.id.btnRightSeatHot, i15 > 0);
            TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
            if (i15 != 0) {
                if ((i15 == 1 || i15 == 2 || i15 == 3) && textView2 != null) {
                    textView2.setText("" + i15);
                }
            } else if (textView2 != null) {
                textView2.setText("");
            }
            int i16 = (bArr[3] >> 2) & 3;
            this.mCarAirState.byLeftColdLevel = i16;
            setAirBtnColor(R.id.btnLeftSeatCold, i16 > 0);
            TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
            if (i16 != 0) {
                if ((i16 == 1 || i16 == 2 || i16 == 3) && textView3 != null) {
                    textView3.setText("" + i16);
                }
            } else if (textView3 != null) {
                textView3.setText("");
            }
            int i17 = (bArr[3] >> 6) & 3;
            this.mCarAirState.byRightColdLevel = i17;
            setAirBtnColor(R.id.btnRightSeatCold, i17 > 0);
            TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
            if (i17 != 0) {
                if ((i17 == 1 || i17 == 2 || i17 == 3) && textView4 != null) {
                    textView4.setText("" + i17);
                }
            } else if (textView4 != null) {
                textView4.setText("");
            }
            if ((bArr[5] & 128) > 0) {
                z5 = true;
                this.mCarAirState.bWheelHeat = true;
            } else {
                z5 = true;
                this.mCarAirState.bWheelHeat = false;
            }
            setAirBtnColor(R.id.btnWheelHot, this.mCarAirState.bWheelHeat);
            z2 = z5;
        }
        if ((bArr[4] & z2) > 0) {
            this.mCarAirState.bSmallAutoOn = z2;
        } else {
            this.mCarAirState.bSmallAutoOn = false;
        }
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        if ((bArr[4] & 2) > 0) {
            this.mCarAirState.bAcOn = true;
            z3 = false;
        } else {
            z3 = false;
            this.mCarAirState.bAcOn = false;
        }
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        if ((bArr[4] & 4) > 0) {
            this.mCarAirState.bDualOn = z3;
            z4 = true;
        } else {
            z4 = true;
            this.mCarAirState.bDualOn = true;
        }
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnSync, this.mCarAirState.bDualOn ^ z4);
        if ((bArr[4] & 16) > 0) {
            this.mCarAirState.bAcMax = z4;
        } else {
            this.mCarAirState.bAcMax = false;
        }
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        if ((bArr[4] & 16) > 0) {
            this.mCarAirState.bHuaFenOn = true;
        } else {
            this.mCarAirState.bHuaFenOn = false;
        }
        setAirBtnColor(R.id.btnHuafen, this.mCarAirState.bHuaFenOn);
        int i18 = this.mCarType;
        if (i18 == 97 || i18 == 98) {
            if ((bArr[4] & 32) > 0) {
                this.mCarAirState.bMaxFrontOn = true;
            } else {
                this.mCarAirState.bMaxFrontOn = false;
            }
        } else if ((bArr[4] & 128) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = false;
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        if ((bArr[4] & 64) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = false;
        }
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        if (this.mIsXFYCanBox) {
            if ((bArr[4] & 8) > 0) {
                this.mCarAirState.bOutCircleOn = true;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        } else {
            int i19 = bArr[5] & 3;
            if (i19 == 1) {
                this.mCarAirState.bOutCircleOn = true;
            } else if (i19 != 2 && i19 == 3) {
                this.mCarAirState.bOutCircleOn = false;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        }
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        if (bArr.length > 6) {
            if ((bArr[6] & 1) > 0) {
                this.mCarAirState.bPCSOn = true;
            } else {
                this.mCarAirState.bPCSOn = false;
            }
            setAirBtnColor(R.id.btnPCS, this.mCarAirState.bPCSOn);
            if ((bArr[6] & 2) > 0) {
                this.mCarAirState.bSportModeOn = true;
            } else {
                this.mCarAirState.bSportModeOn = false;
            }
            setAirBtnColor(R.id.btnSportMode, this.mCarAirState.bSportModeOn);
            if ((bArr[6] & 4) > 0) {
                this.mCarAirState.bAutoStart_Stop_On = true;
            } else {
                this.mCarAirState.bAutoStart_Stop_On = false;
            }
            setAirBtnColor(R.id.btnAutoStartStop, this.mCarAirState.bAutoStart_Stop_On);
            if ((bArr[6] & 8) > 0) {
                this.mCarAirState.bLaneDepartureOn = true;
            } else {
                this.mCarAirState.bLaneDepartureOn = false;
            }
            setAirBtnColor(R.id.btnLaneDeparture, this.mCarAirState.bLaneDepartureOn);
            if ((bArr[6] & 16) > 0) {
                this.mCarAirState.bESPOn = true;
            } else {
                this.mCarAirState.bESPOn = false;
            }
            setAirBtnColor(R.id.btnESP, this.mCarAirState.bESPOn);
            if ((bArr[6] & 32) > 0) {
                this.mCarAirState.bPOffOn = true;
            } else {
                this.mCarAirState.bPOffOn = false;
            }
            setAirBtnColor(R.id.btnPOff, this.mCarAirState.bPOffOn);
            if ((bArr[6] & 64) > 0) {
                this.mCarAirState.bECOOn = true;
            } else {
                this.mCarAirState.bECOOn = false;
            }
            setAirBtnColor(R.id.btnECO, this.mCarAirState.bECOOn);
            if ((bArr[6] & 128) > 0) {
                this.mCarAirState.bAutoParkingOn = true;
            } else {
                this.mCarAirState.bAutoParkingOn = false;
            }
            setAirBtnColor(R.id.btnAutoParking, this.mCarAirState.bAutoParkingOn);
        }
        sendCarAirLightStatus();
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCamryAirInfor() {
        boolean z;
        int i;
        int i2;
        if (this.mCarAirView == null) {
            return;
        }
        String str = this.mCarAirState.m_byLeftTemp;
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        if (tempView != null) {
            tempView.setText(str);
        }
        String str2 = this.mCarAirState.m_byRighTemp;
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        if (tempView2 != null) {
            tempView2.setText(str2);
        }
        if (this.mLogoType == 210) {
            if (this.mCarAirState.byFunStrength >= 0 && this.mCarAirState.byFunStrength <= 4) {
                this.mCarAirState.byMaxFunStrengthStall = 4;
                setSonata8AirFanLevel(this.mCarAirState.byFunStrength);
            }
        } else {
            setVWAirFanLvl(this.mCarAirState.byFunStrength);
        }
        if (this.mCarAirState.byFunStrength == 0) {
            if (tempView != null) {
                tempView.setText("");
            }
            this.mCarAirState.m_byLeftTemp = "";
            if (tempView2 != null) {
                tempView2.setText("");
            }
            this.mCarAirState.m_byRighTemp = "";
        }
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            if (imageButton instanceof DayNightImageButton) {
                ((DayNightImageButton) imageButton).onBtnSelect(this.mCarAirState.bAirOn);
            } else {
                imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
            }
        }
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
        int i3 = this.mCustomerType;
        if (((i3 != 2 || ((i2 = this.mUINumber) != 71 && i2 != 103)) && i3 != 53) || ((i = this.mLogoType) != 210 && i != 212)) {
            int i4 = this.mCarAirState.bLeftSeatHotLevel;
            setAirBtnColor(R.id.btnLeftSeatHot, i4 > 0);
            TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
            if (i4 != 0) {
                if ((i4 == 1 || i4 == 2 || i4 == 3) && textView != null) {
                    textView.setText("" + i4);
                }
            } else if (textView != null) {
                textView.setText("");
            }
            int i5 = this.mCarAirState.bRightSeatHotLevel;
            setAirBtnColor(R.id.btnRightSeatHot, i5 > 0);
            TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
            if (i5 != 0) {
                if ((i5 == 1 || i5 == 2 || i5 == 3) && textView2 != null) {
                    textView2.setText("" + i5);
                }
            } else if (textView2 != null) {
                textView2.setText("");
            }
            int i6 = this.mCarAirState.byLeftColdLevel;
            setAirBtnColor(R.id.btnLeftSeatCold, i6 > 0);
            TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
            if (i6 != 0) {
                if ((i6 == 1 || i6 == 2 || i6 == 3) && textView3 != null) {
                    textView3.setText("" + i6);
                }
            } else if (textView3 != null) {
                textView3.setText("");
            }
            int i7 = this.mCarAirState.byRightColdLevel;
            setAirBtnColor(R.id.btnRightSeatCold, i7 > 0);
            TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
            if (i7 != 0) {
                if ((i7 == 1 || i7 == 2 || i7 == 3) && textView4 != null) {
                    textView4.setText("" + i7);
                }
            } else if (textView4 != null) {
                textView4.setText("");
            }
            setAirBtnColor(R.id.btnWheelHot, this.mCarAirState.bWheelHeat);
        }
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnSync, !this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnHuafen, this.mCarAirState.bHuaFenOn);
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnPCS, this.mCarAirState.bPCSOn);
        setAirBtnColor(R.id.btnSportMode, this.mCarAirState.bSportModeOn);
        setAirBtnColor(R.id.btnAutoStartStop, this.mCarAirState.bAutoStart_Stop_On);
        setAirBtnColor(R.id.btnLaneDeparture, this.mCarAirState.bLaneDepartureOn);
        setAirBtnColor(R.id.btnESP, this.mCarAirState.bESPOn);
        setAirBtnColor(R.id.btnPOff, this.mCarAirState.bPOffOn);
        setAirBtnColor(R.id.btnECO, this.mCarAirState.bECOOn);
        setAirBtnColor(R.id.btnAutoParking, this.mCarAirState.bAutoParkingOn);
        sendCarAirLightStatus();
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCarRearAirInfor(byte[] bArr) {
        if (this.mCarAirView == null || bArr == null || bArr.length < 4) {
            return;
        }
        if ((bArr[0] & 128) > 0) {
            this.mCarAirState.bRearAirOn = true;
        } else {
            this.mCarAirState.bRearAirOn = false;
        }
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton != null) {
            if (imageButton instanceof DayNightImageButton) {
                ((DayNightImageButton) imageButton).onBtnSelect(this.mCarAirState.bRearAirOn);
            } else {
                imageButton.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
            }
        }
        if ((bArr[3] & 2) > 0) {
            this.mCarAirState.bRearRearLock = true;
        } else {
            this.mCarAirState.bRearRearLock = false;
        }
        setAirBtnColor(R.id.btnRearRearLock, this.mCarAirState.bRearRearLock);
        if ((bArr[0] & 8) > 0) {
            this.mCarAirState.bRearAutoOn = true;
        } else {
            this.mCarAirState.bRearAutoOn = false;
        }
        setAirBtnColor(R.id.btnRearAuto, this.mCarAirState.bRearAutoOn);
        int i = bArr[1] & 15;
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbRearAirLevel);
        String string = "";
        if (horizonSeekBar != null) {
            horizonSeekBar.setMax(7);
            horizonSeekBar.setDrawText("" + i);
            if ((bArr[0] & 8) > 0) {
                horizonSeekBar.setDrawText("A");
            }
            horizonSeekBar.setProgress(i);
        }
        if ((bArr[1] & 64) > 0) {
            this.mCarAirState.bRearFunDirectLevel = true;
        } else {
            this.mCarAirState.bRearFunDirectLevel = false;
        }
        if ((bArr[1] & 32) > 0) {
            this.mCarAirState.bRearFunDirectFoot = true;
        } else {
            this.mCarAirState.bRearFunDirectFoot = false;
        }
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        int i2 = bArr[2] & 255;
        if ((bArr[3] & 1) <= 0) {
            if (i2 == 0) {
                string = this.mContext.getString(R.string.lbl_lo);
            } else if (i2 == 255) {
                string = this.mContext.getString(R.string.lbl_hi);
            } else if (i2 >= 1 && i2 <= 254) {
                int i3 = i2 * 5;
                string = Integer.toString(i3 / 10) + "." + Integer.toString(i3 % 10) + "°C";
            }
            string = EventUtils.LoadTempText(this.mContext, string, this.mbTmpUnitC);
        } else if (i2 == 0) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (i2 == 255) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else if (i2 >= 1 && i2 <= 254) {
            string = i2 + "°F";
        }
        this.mCarAirState.m_byRearLeftTemp = string;
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvRearLeftTemp);
        if (textView != null) {
            textView.setText(string);
        }
    }

    class VWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        VWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() != 0) {
                if (SPJeepCan.this.mBtnDelLongClick != null) {
                    return SPJeepCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                }
                return false;
            }
            if (SPJeepCan.this.mBtnDelLongClick != null) {
                SPJeepCan.this.mBtnDelLongClick.exitThread();
                SPJeepCan.this.mBtnDelLongClick = null;
            }
            SPJeepCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
            SPJeepCan.this.mBtnDelLongClick.setView(v, this, this);
            SPJeepCan.this.mBtnDelLongClick.start();
            SPJeepCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(SPJeepCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    SPJeepCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    SPJeepCan.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    SPJeepCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnAutoParking /* -1609955026 */:
                    SPJeepCan.this.sendVWAirKey(61);
                    break;
                case R.id.btnAutoStartStop /* -1609955024 */:
                    SPJeepCan.this.sendVWAirKey(56);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    SPJeepCan.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                case R.id.btnSync /* -1609954411 */:
                    SPJeepCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnECO /* -1609954841 */:
                    SPJeepCan.this.sendVWAirKey(60);
                    break;
                case R.id.btnESP /* -1609954839 */:
                    SPJeepCan.this.sendVWAirKey(58);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    SPJeepCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    SPJeepCan.this.sendVWAirKey(3);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    SPJeepCan.this.sendVWAirKey(20);
                    SPJeepCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    if (SPJeepCan.this.mCarType == 44) {
                        SPJeepCan.this.sendVWAirKey(17);
                    } else {
                        SPJeepCan.this.sendVWAirKey(36);
                    }
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    SPJeepCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    SPJeepCan.this.sendVWAirKey(21);
                    SPJeepCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    SPJeepCan.this.sendVWAirKey(15);
                    break;
                case R.id.btnLaneDeparture /* -1609954746 */:
                    SPJeepCan.this.sendVWAirKey(57);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    SPJeepCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    SPJeepCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    SPJeepCan.this.sendVWAirKey(45);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                case R.id.imgLeftSeatHot /* -1609953803 */:
                    SPJeepCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    SPJeepCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnPCS /* -1609954640 */:
                    SPJeepCan.this.sendVWAirKey(54);
                    break;
                case R.id.btnPOff /* -1609954639 */:
                    SPJeepCan.this.sendVWAirKey(59);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    SPJeepCan.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    SPJeepCan.this.sendVWAirKey(4);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    SPJeepCan.this.sendVWAirKey(37);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (SPJeepCan.this.mCarType == 8300 || SPJeepCan.this.mCarType == 8400) {
                        SPJeepCan.this.sendVWAirKey(9);
                    } else {
                        SPJeepCan.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (SPJeepCan.this.mCarType == 8300 || SPJeepCan.this.mCarType == 8400) {
                        SPJeepCan.this.sendVWAirKey(10);
                    } else {
                        SPJeepCan.this.sendVWAirKey(12);
                    }
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    SPJeepCan.this.sendVWAirKey(46);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                case R.id.imgRightSeatHot /* -1609953762 */:
                    SPJeepCan.this.sendVWAirKey(14);
                    break;
                case R.id.btnSportMode /* -1609954424 */:
                    SPJeepCan.this.sendVWAirKey(55);
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    SPJeepCan.this.sendVWAirKey(61);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    SPJeepCan.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    SPJeepCan.this.sendVWAirKey(31);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    SPJeepCan.this.sendVWAirKey(29);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    SPJeepCan.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    SPJeepCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    SPJeepCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (SPJeepCan.this.mCarType == 8300 || SPJeepCan.this.mCarType == 8400) {
                        SPJeepCan.this.sendVWAirKey(9);
                    } else {
                        SPJeepCan.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (SPJeepCan.this.mCarType == 8300 || SPJeepCan.this.mCarType == 8400) {
                        SPJeepCan.this.sendVWAirKey(10);
                    } else {
                        SPJeepCan.this.sendVWAirKey(12);
                    }
                    break;
            }
            return false;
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

    public void SendBTDataToCan() {
        Log.i(TAG, "ConTract num mStrTelNum len = " + this.mStrTelNum.length());
        byte[] bArr = new byte[(this.mStrTelNum.length() * 2) + 3];
        bArr[0] = 112;
        bArr[1] = (byte) ((this.mStrTelNum.length() * 2) + 1);
        if (this.mBTConnectState >= 4) {
            bArr[2] = 16;
            byte[] bArrStringToUnicode0 = stringToUnicode0(this.mStrTelNum);
            if (bArrStringToUnicode0 != null) {
                Log.i(TAG, "ConTract num data len = " + bArrStringToUnicode0.length);
                ArrayCopyUtil.arraycopy(bArrStringToUnicode0, 0, bArr, 3, this.mStrTelNum.length() * 2);
                SendCmdLstToCanbus(bArr);
            }
        }
    }

    public void SendMediaStatusInfo() {
        boolean zIsMuteOn;
        try {
            CanApp canApp = mApp;
            zIsMuteOn = (canApp == null || canApp.getEvtService() == null) ? false : mApp.getEvtService().IsMuteOn();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        Log.i(TAG, "bMuteState = " + zIsMuteOn + ", bPlayStateOld = " + this.bPlayStateOld);
        byte[] bArr = {114, 2, 0, 0};
        bArr[2] = (byte) ((this.bPlayStateOld ? 0 : 64) | (zIsMuteOn ? 128 : 0));
        SendCmdLstToCanbus(bArr);
    }

    public void setMainVol(boolean bAdd, byte byCurData) {
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            byte mainVolval = mApp.getEvtService().getMainVolval();
            boolean zIsMuteOn = mApp.getEvtService().IsMuteOn();
            Log.i(TAG, "vol = " + ((int) mainVolval));
            int i = 40;
            if (bAdd) {
                int i2 = mainVolval + byCurData;
                if (i2 <= 40) {
                    i = i2;
                }
            } else {
                i = mainVolval - byCurData;
                if (i < 0) {
                    i = 0;
                }
            }
            mApp.getEvtService().sendVolState(zIsMuteOn, i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void OnStartActivity() {
        int i;
        int i2 = this.mCarType;
        if (i2 == 47 || i2 == 48 || i2 == 97 || i2 == 98 || i2 == 232 || i2 == 282) {
            int i3 = this.mLogoType;
            if (i3 == 210 || i3 == 213 || i3 == 268 || i3 == 273 || i2 == 232 || i2 == 282) {
                EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.DAOQI_CONSOLE_CLASS_NAME);
            } else {
                int i4 = this.mCustomerType;
                if (((i4 == 2 && ((i = this.mUINumber) == 71 || i == 103)) || i4 == 53) && (i3 == 98 || i3 == 97)) {
                    EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.DAOQI_CONSOLE_CLASS_NAME);
                } else {
                    EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.JEEP_CONSOLE_CLASS_NAME);
                }
            }
        }
        SwitchJeepCarPages("FragmentDaqieSet");
    }

    private void SwitchJeepCarPages(String strPages) {
        Log.i(TAG, "SwitchJeepCarPages strPages = " + strPages);
        try {
            Intent intent = new Intent();
            intent.addCategory("android.intent.category.LAUNCHER");
            Intent intent2 = new Intent("com.szchoiceway.canbus.Jeep.GotoPage");
            intent2.putExtra("GotoPageString", strPages);
            this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
            intent.setComponent(new ComponentName("com.szchoiceway.canbus", EventUtils.JEEP_CONSOLE_CLASS_NAME));
            Bundle bundle = new Bundle();
            bundle.putString("GotoPageString", strPages);
            intent.putExtras(bundle);
            intent.setFlags(270532608);
            this.mContext.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public void setOutputData(byte[] byData) {
        if (mApp.getNeedSendData()) {
            Intent intent = new Intent("Senddata");
            intent.putExtra("Senddata_info", byData);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    private class GPSMonitors extends GPSMonitor {
        private GPSMonitors() {
        }

        @Override // com.szchoiceway.view.GPSMonitor
        public void setCurrentDegree(float degree) {
            double d = degree;
            SPJeepCan.this.GpsbearOld = d;
            SPJeepCan.this.mHandler.removeMessages(SPJeepCan.MSG_REFRESH_COMPASS);
            Message message = new Message();
            message.obj = Double.valueOf(d);
            message.what = SPJeepCan.MSG_REFRESH_COMPASS;
            SPJeepCan.this.mHandler.sendMessage(message);
        }

        @Override // com.szchoiceway.view.GPSMonitor
        public void setCurAltitude(float Altitude) {
            SPJeepCan.this.mAltitude = Altitude;
            SPJeepCan.this.mHandler.sendEmptyMessage(4168);
        }

        @Override // com.szchoiceway.view.GPSMonitor
        public void setCurLatitude(float Latitude) {
            SPJeepCan.this.mLatitude = Latitude;
            SPJeepCan.this.mHandler.sendEmptyMessage(4168);
        }

        @Override // com.szchoiceway.view.GPSMonitor
        public void setCurLongitude(float Longitude) {
            SPJeepCan.this.mLongitude = Longitude;
            SPJeepCan.this.mHandler.sendEmptyMessage(4168);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAirWindModeAnimStart(int delaytime) {
        this.mHandler.removeMessages(4170);
        this.mHandler.sendEmptyMessageDelayed(4170, delaytime);
    }

    /* JADX INFO: Access modifiers changed from: private */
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

    private void setAirBtnColor(int id, boolean bBtnSelect) {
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

    private void setSystemUIBtnColor(int color) {
        for (int size = this.mSysuiBtnList.size() - 1; size >= 0; size--) {
            setImageButtonColor((ImageButton) this.mSysuiBtnList.valueAt(size), color);
        }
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
                sVGAParser.decodeFromAssets("carair_blow.svga", new SVGAParser.ParseCompletion() { // from class: com.szchoiceway.canbus.Jeep.SPJeepCan.5
                    @Override // com.opensource.svgaplayer.SVGAParser.ParseCompletion
                    public void onComplete(SVGAVideoEntity videoItem) {
                        Log.i(SPJeepCan.TAG, "onComplete: ");
                        SPJeepCan.this.mSvgaDrawable = new SVGADrawable(videoItem);
                        SPJeepCan.this.mSvgaCarAirBlow.setImageDrawable(SPJeepCan.this.mSvgaDrawable);
                        SPJeepCan.this.mSvgaCarAirBlow.startAnimation();
                    }

                    @Override // com.opensource.svgaplayer.SVGAParser.ParseCompletion
                    public void onError() {
                        Log.i(SPJeepCan.TAG, "onError: ");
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

    public void LoadSiyiCanSndSet() {
        SysProviderOpt sysProviderOpt = this.mProvider;
        if (sysProviderOpt != null) {
            m_stBasicInfo.bySpeed = (byte) sysProviderOpt.getRecordInteger(SysProviderOpt.SET_BYSPEED_CAN, 0);
            if (this.mProvider.getRecordInteger(SysProviderOpt.SET_SURROUND_SOUND_CAN, 0) == 0) {
                m_stBasicInfo.bSurround_Sound = false;
            } else {
                m_stBasicInfo.bSurround_Sound = true;
            }
        }
    }

    public void setAirDelayTimeOut() {
        this.mHandler.removeMessages(4097);
        int delayTimeOut = getDelayTimeOut();
        Log.i(TAG, "setAirDelayTimeOut iDelayTime: " + delayTimeOut);
        if (delayTimeOut != 0) {
            this.mHandler.sendEmptyMessageDelayed(4097, delayTimeOut);
        }
    }

    public int getDelayTimeOut() {
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_CLIMATE_TIME_OUT_KEY, 1);
        if (recordInteger == 1) {
            return 10000;
        }
        if (recordInteger == 2) {
            return 15000;
        }
        if (recordInteger == 3) {
            return 20000;
        }
        return recordInteger == 4 ? 30000 : 0;
    }

    private void sendCarAirLightStatus() {
        int iBIT_OFF;
        int iBIT_OFF2;
        int iBIT_OFF3;
        int iBIT_OFF4;
        int iBIT_OFF5;
        if (this.mCustomerType == 53) {
            int i = this.mLogoType;
            if (i == 211 || i == 213 || i == 212 || i == 210) {
                if (this.mCarAirState.bAirOn) {
                    iBIT_OFF = BIT_ON(0, 0);
                } else {
                    iBIT_OFF = BIT_OFF(0, 0);
                }
                byte b = (byte) (iBIT_OFF & 255);
                if (this.mCarAirState.bAcOn) {
                    iBIT_OFF2 = BIT_ON(b, 1);
                } else {
                    iBIT_OFF2 = BIT_OFF(b, 1);
                }
                byte b2 = (byte) (iBIT_OFF2 & 255);
                if (this.mCarAirState.bOutCircleOn) {
                    iBIT_OFF3 = BIT_ON(b2, 2);
                } else {
                    iBIT_OFF3 = BIT_OFF(b2, 2);
                }
                byte b3 = (byte) (iBIT_OFF3 & 255);
                if (this.mCarAirState.bMaxFrontOn) {
                    iBIT_OFF4 = BIT_ON(b3, 3);
                } else {
                    iBIT_OFF4 = BIT_OFF(b3, 3);
                }
                byte b4 = (byte) (iBIT_OFF4 & 255);
                if (this.mCarAirState.bRearOn) {
                    iBIT_OFF5 = BIT_ON(b4, 4);
                } else {
                    iBIT_OFF5 = BIT_OFF(b4, 4);
                }
                SendCmdLstToCanbus(new byte[]{-51, 1, (byte) (iBIT_OFF5 & 255)});
            }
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

    /* JADX INFO: Access modifiers changed from: private */
    public void sendCoolantTemp() {
        String str;
        DecimalFormat decimalFormat = (DecimalFormat) DecimalFormat.getInstance(Locale.CHINA);
        if (m_stBasicInfo.bTemperature == 0) {
            str = decimalFormat.format(m_stBasicInfo.Coolant_Temp - 40.0f) + " °C";
        } else {
            str = decimalFormat.format((int) (((m_stBasicInfo.Coolant_Temp - 40.0f) * 1.8f) + 32.0f)) + " °F";
        }
        this.mDashboardInfo.setWaterTemp(str);
        sendDashboard(this.mDashboardInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendTransTemp() {
        String str;
        DecimalFormat decimalFormat = (DecimalFormat) DecimalFormat.getInstance(Locale.CHINA);
        if (m_stBasicInfo.bTemperature == 0) {
            str = decimalFormat.format(m_stBasicInfo.Trans_Temp - 50.0f) + " °C";
        } else {
            str = decimalFormat.format((int) (((m_stBasicInfo.Trans_Temp - 50.0f) * 1.8f) + 32.0f)) + " °F";
        }
        this.mDashboardInfo.setTransTemp(str);
        sendDashboard(this.mDashboardInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendOilTemp() {
        String str;
        DecimalFormat decimalFormat = (DecimalFormat) DecimalFormat.getInstance(Locale.CHINA);
        if (m_stBasicInfo.bTemperature == 0) {
            str = decimalFormat.format(m_stBasicInfo.Oil_Temp - 40.0f) + " °C";
        } else {
            str = decimalFormat.format((int) (((m_stBasicInfo.Oil_Temp - 40.0f) * 1.8f) + 32.0f)) + " °F";
        }
        this.mDashboardInfo.setOilTemp(str);
        sendDashboard(this.mDashboardInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendFuelConsumption() {
        int i = m_stBasicInfo.iCurFuelConsumption;
        this.mDashboardInfo.setCurFuelConsumption(i != 65535 ? bcdToStr((i >> 8) & 255) + "." + bcdToStr(i & 255) + " " + fuelConsumptionUinit() : "--");
        int i2 = m_stBasicInfo.iTripAAverageFuelConsumption;
        this.mDashboardInfo.setAverageFuelConsumption(i2 != 65535 ? bcdToStr((i2 >> 8) & 255) + "." + bcdToStr(i2 & 255) + " " + fuelConsumptionUinit() : "--");
        int i3 = m_stBasicInfo.iTripBAverageFuelConsumption;
        this.mDashboardInfo.setTrip2AverageFuelConsumption(i3 != 65535 ? bcdToStr((i3 >> 8) & 255) + "." + bcdToStr(i3 & 255) + " " + fuelConsumptionUinit() : "--");
        this.mDashboardInfo.setFuelConsumptionUnit(m_stBasicInfo.bFuelConsumption);
        sendDashboard(this.mDashboardInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendCarSpeed() {
        this.mDashboardInfo.setTrip1AverageSpeed(m_stBasicInfo.iTripAAverageSpeed + " " + (m_stBasicInfo.iSpeed == 1 ? "MPH" : "km/h"));
        this.mDashboardInfo.setTrip2AverageSpeed(m_stBasicInfo.iTripBAverageSpeed + " " + (m_stBasicInfo.iSpeed != 1 ? "km/h" : "MPH"));
        this.mDashboardInfo.setSpeedInt(m_stBasicInfo.iCarSpeed);
        sendDashboard(this.mDashboardInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMileage() {
        String str;
        this.mDashboardInfo.setRangeMile(m_stBasicInfo.iCruisingRange + " " + (m_stBasicInfo.bDistance == 1 ? "mi" : "KM"));
        int i = m_stBasicInfo.iMileageA;
        String str2 = "--";
        if (i != 268435455) {
            str = (i / 10.0f) + " " + (m_stBasicInfo.bDistance == 1 ? "mi" : "KM");
        } else {
            str = "--";
        }
        this.mDashboardInfo.setMileageA(str);
        int i2 = m_stBasicInfo.iMileageB;
        if (i2 != 268435455) {
            str2 = (i2 / 10.0f) + " " + (m_stBasicInfo.bDistance != 1 ? "KM" : "mi");
        }
        this.mDashboardInfo.setMileageB(str2);
        this.mDashboardInfo.setDistanceUnit(m_stBasicInfo.bDistance);
        sendDashboard(this.mDashboardInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendOilPressure() {
        DecimalFormat decimalFormat = (DecimalFormat) DecimalFormat.getInstance(Locale.CHINA);
        decimalFormat.applyPattern("0.0");
        this.mDashboardInfo.setOilPressure(decimalFormat.format(m_stBasicInfo.Oil_Pressure / 25.6f) + " Bar");
        sendDashboard(this.mDashboardInfo);
    }

    public String fuelConsumptionUinit() {
        int i = m_stBasicInfo.bFuelConsumption;
        if (i == 0) {
            return "L/100KM";
        }
        if (i == 1) {
            return "KM/L";
        }
        if (i != 2) {
            return i != 3 ? "L/100KM" : "MPG(UK)";
        }
        return "MPG(US)";
    }

    private String bcdToStr(int bytes) {
        StringBuilder sb = new StringBuilder("");
        String hexString = Integer.toHexString(bytes & 255);
        if (hexString.length() < 2) {
            sb.append(0);
        }
        sb.append(hexString);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x006b  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:44:0x011b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0175  */
    public void sendTmpsData() {
        String str;
        String str2;
        String str3;
        int i = m_stBasicInfo.m_byFLTmpsData;
        String str4 = "----";
        if (i == 254) {
            str = "----";
        } else if (i == 255) {
            str = "";
        } else {
            int i2 = m_stBasicInfo.bPressure;
            if (i2 == 0) {
                str = i + " PSI";
            } else if (i2 == 1) {
                str = (((double) i) * 6.895d) + " kPa";
            } else if (i2 != 2) {
                str = "";
            } else {
                str = (((double) i) * 0.0689476d) + " bar";
            }
        }
        int i3 = m_stBasicInfo.m_byFRTmpsData;
        if (i3 == 254) {
            str2 = "----";
        } else if (i3 == 255) {
            str2 = "";
        } else {
            int i4 = m_stBasicInfo.bPressure;
            if (i4 == 0) {
                str2 = i3 + " PSI";
            } else if (i4 == 1) {
                str2 = (((double) i3) * 6.895d) + " kPa";
            } else if (i4 != 2) {
                str2 = "";
            } else {
                str2 = (((double) i3) * 0.0689476d) + " bar";
            }
        }
        int i5 = m_stBasicInfo.m_byRLTmpsData;
        if (i5 == 254) {
            str3 = "----";
        } else if (i5 == 255) {
            str3 = "";
        } else {
            int i6 = m_stBasicInfo.bPressure;
            if (i6 == 0) {
                str3 = i5 + " PSI";
            } else if (i6 == 1) {
                str3 = (((double) i5) * 6.895d) + " kPa";
            } else if (i6 != 2) {
                str3 = "";
            } else {
                str3 = (((double) i5) * 0.0689476d) + " bar";
            }
        }
        int i7 = m_stBasicInfo.m_byRRTmpsData;
        if (i7 != 254) {
            if (i7 == 255) {
                str4 = "";
            } else {
                int i8 = m_stBasicInfo.bPressure;
                if (i8 == 0) {
                    str4 = i7 + " PSI";
                } else if (i8 == 1) {
                    str4 = (((double) i7) * 6.895d) + " kPa";
                } else if (i8 != 2) {
                    str4 = "";
                } else {
                    str4 = (((double) i7) * 0.0689476d) + " bar";
                }
            }
        }
        this.mDashboardInfo.setFrontLeftTyrePressure(str);
        this.mDashboardInfo.setFrontRightTyrePressure(str2);
        this.mDashboardInfo.setRearLeftTyrePressure(str3);
        this.mDashboardInfo.setRearRightTyrePressure(str4);
        this.mDashboardInfo.setFLTyrePressureWarn(m_stBasicInfo.m_byFLTmpsWarn);
        this.mDashboardInfo.setFRTyrePressureWarn(m_stBasicInfo.m_byFRTmpsWarn);
        this.mDashboardInfo.setRLTyrePressureWarn(m_stBasicInfo.m_byRLTmpsWarn);
        this.mDashboardInfo.setRRTyrePressureWarn(m_stBasicInfo.m_byRRTmpsWarn);
        sendDashboard(this.mDashboardInfo);
    }
}
