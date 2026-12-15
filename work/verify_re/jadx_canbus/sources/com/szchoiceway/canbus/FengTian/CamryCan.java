package com.szchoiceway.canbus.FengTian;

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
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.text.SpannableString;
import android.text.format.DateFormat;
import android.text.style.RelativeSizeSpan;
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
import com.szchoiceway.canbus.CanbusRecDataService;
import com.szchoiceway.canbus.CanbusStartService;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.DaZhong.Golf7CanService;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SanLing.PowerEntity;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.canbus.cs75.GuideInfoExtraKey;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.model.AirUIRefreshModel;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.ChUIUtil;
import com.szchoiceway.utils.MultipleUtils;
import com.szchoiceway.view.DayNightImageBtnDrawable;
import com.szchoiceway.view.DayNightImageButton;
import com.szchoiceway.view.DayNightTextView;
import com.szchoiceway.view.GPSMonitor;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.MediaInfoView;
import com.szchoiceway.view.TempView;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class CamryCan extends View implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener, CanbusRecDataService.OnCanProcessCmd {
    public static final byte CAM_RADAR_INFO_CMD = 3;
    public static final byte CAN_408_CAR_STATUS_CMD = 56;
    public static final byte CAN_AIR_INFO_CMD = 40;
    public static final byte CAN_AMBIENT_LIGHT_INFO_CMD_CK = 95;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 30;
    public static final byte CAN_BACK_SCREEN_INFO_CMD = 55;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_BNR_BADAO_DISC_INFO1 = 97;
    public static final byte CAN_BNR_BADAO_DISC_INFO2 = 98;
    public static final byte CAN_BNR_BADAO_DISC_INFO3 = 101;
    public static final byte CAN_BNR_BADAO_PANEL_KEY = 100;
    public static final byte CAN_BT_STATUS_INFO_CMD = 83;
    public static final byte CAN_CAR_SET_INFO_CMD_cs95 = 66;
    public static final byte CAN_CAR_SET_INFO_RX5_CMD = 102;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 22;
    public static final byte CAN_CAR_SPEED_INFO_CMD1 = 106;
    public static final byte CAN_CROWN_CAR_BODY_INFOR_CMD = 65;
    public static final byte CAN_CUR_TRIP_INFO_CMD = 34;
    public static final byte CAN_CYT_VERSION_INFO_CMD = 87;
    public static final byte CAN_ENGINE_SPEED_CMD1 = 104;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 29;
    public static final byte CAN_GYRO_INFO_CK = 77;
    public static final byte CAN_HIS_TRIP_INFO_CMD = 35;
    public static final byte CAN_HYBRID_INDICATE_CMD = 31;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_KEY_CMD_GM_XP = 1;
    public static final byte CAN_LANGUAGE_SET_CMD = 54;
    public static final byte CAN_MACAN_PLAY_INFO_CMD = 84;
    public static final byte CAN_MIC_SELECT_INFO_CMD_CK = 93;
    public static final byte CAN_MILE_FUEL_INFO_CMD = 112;
    public static final byte CAN_ODO_MILEAGE_INFO_CMD = 52;
    public static final byte CAN_PAJIELUO_POWER_INFO_CMD = 64;
    public static final byte CAN_PAJIELUO_SPORT_TPMS_INFO_CMD = 96;
    public static final byte CAN_PAST_FIFTEEN_TRIP_INFO_CMD = 39;
    public static final byte CAN_PWR_AMP_INFO_CMD = 49;
    public static final byte CAN_PWR_AMP_SYS_INFO_CMD = 50;
    public static final byte CAN_REAR_AIR_INFO_CMD = 86;
    public static final byte CAN_RONGWEI_RX35_LIGHT_INFO_CMD = 103;
    public static final byte CAN_SEAT_HOT_CMD = 53;
    public static final byte CAN_SOURCE_CONTROL_INFO_CMD_CK = 16;
    public static final byte CAN_TPMS_INFO_CMD = 37;
    public static final byte CAN_TRIP_INFO_CMD = 33;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 82;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 38;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 80;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    public static final byte CAN_XBS_360_INFO = 120;
    public static final byte CAN_XBS_CAR_SOUND_INFO = 121;
    public static final byte CAN_XFY_CAR_AIR_INFO_CMD = 85;
    public static final byte CAN_XP_PAJIELUO_AMP_INFO = 23;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final int HANDLER_DELAY_CLOSED_RADAR_EVENT = 4162;
    private static final int HANDLER_RADAR_DATA = 4161;
    private static final int MSG_REFRESH_COMPASS = 4167;
    private static final int MSG_START_ANIM_CAR_EVENT = 4168;
    private static final int MSG_START_ANIM_EVENT = 4169;
    private static final int MSG_STOP_ANIM_EVENT = 4170;
    public static final String REC_AUTONAVI_STANDARD = "AUTONAVI_STANDARD_BROADCAST_SEND";
    private static final String SYSTEM_DIALOG_REASON_HOME_KEY = "homekey";
    private static final String SYSTEM_DIALOG_REASON_KEY = "reason";
    private static final String SYSTEM_DIALOG_REASON_RECENT_APPS = "recentapps";
    private static final String TAG = "CamryCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_CHECK_CYT_VERSION_EVT = 4150;
    private static final int WHAT_CONNECT_SRV = 4103;
    private static final int WHAT_DELAY_TURN_LIGHT_INFO_EVT = 4163;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_HIDE_SRC_WND = 4153;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REAR_AIR_DATA = 4128;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_CAR_AUDIO_MODE_GX_EVT = 4160;
    private static final int WHAT_SEND_CROWNOLD_AMP_EVT = 4149;
    private static final int WHAT_SHOW_SRC_WND = 4152;
    private static final int WHAT_SHOW_WND = 4099;
    private static final int WHAT_TIMER_SEND_CAR_TYPE_TACOMA_DSBUS = 4164;
    private static final int WHAT_VOL_CHANGE = 4144;
    private static final int WHAT_WARNING_CHECK_ACTIVITY = 4103;
    private static int g_byKeyVal;
    private static int iCAN_RECE_BUTTON_FLAG;
    private static int iCanCar_button;
    private static int iCanCar_button50;
    private static CanApp mApp;
    private static int receive_can_key_time;
    private boolean bAccAnimStatus;
    private boolean bCarSpeedUnitkmh;
    private boolean bFunFootOld;
    private boolean bFunHeadOld;
    private boolean bFunLevelOld;
    private boolean bFunRightFootOld;
    private boolean bFunRightHeadOld;
    private boolean bFunRightLevelOld;
    private boolean bMoveFanlevelPosition;
    private boolean bTacoma360Enable;
    private boolean bYouTaiCar;
    private boolean bYouTaiCarNew;
    private boolean bmuteState;
    public String btMusicTitle;
    public String btSong;
    byte byEngineSpeedH;
    byte byEngineSpeedL;
    int downUpState;
    public int iAirMode;
    int iAirPannelType;
    private int iCarAirDuration;
    int iCarSpeed;
    private int iHighlanderYearType;
    public int iHostBtnKey;
    int iLandekuluzeYearType;
    private int iOusideTempOld;
    int iOutsideTmpBK;
    public int[] iRadarArray;
    public int[] iRadarArray1;
    public int[] iRadarArray2;
    public int[] iRadarArray3;
    private int iVol;
    private int leftTemp;
    private byte[] mAirData_Crown;
    private byte[] mAirData_Crown_other;
    private int mAirSupplierID;
    private AnimationDrawable mAnimAirBlowDrawable;
    private AnimationDrawable mAnimCarDrawable;
    private AtslClickEvent mAtslClckEvt;
    private int mBTConnectState;
    private int mBTstateOld;
    private BnrCamryClickEvent mBnrCamryEvt;
    private EventUtils.LongClickThread mBtnDelLongClick;
    private CarAirClickWithVoice mCarAirClickWithVoice;
    private CarAirState mCarAirState;
    private View mCarAirView;
    private int mCarAmpVolMemory;
    private View mCarSrcView;
    private int mCarType;
    private int mCarYear;
    private boolean mChangeAirButtonOrder;
    private boolean mChangeAirUI;
    private int mCheckAirDataCount;
    private boolean mCheckInCam;
    private Configuration mConfiguration;
    private CrownClickEvent mCrownClickEvt;
    private float mCurPosX;
    private float mCurPosY;
    private int mCustomerType;
    private DSBusClickEvent mDSBusClickEvt;
    private boolean mFirstTimer;
    private int mFortunerYear;
    private GPSMonitor mGPSMonitor;
    private Handler mHandler;
    private int mHeight;
    public int mHeightPixels;
    private int mInHotSeatMax;
    private int mInfinintFx35Year;
    private int mInfinitiYear;
    private boolean mIsCarAirShow;
    private boolean mIsCarSrcShow;
    private boolean mIsXFYCanBox;
    private int mLandCruiserYear;
    private int mLogoType;
    private View[] mMeneItem;
    protected SysInforModule mModel;
    private View.OnTouchListener mMyTouchEvt;
    private boolean mNightMode;
    private int mOulandCarType;
    private float mPosX;
    private float mPosY;
    protected Handler mProcessHandler;
    private SysProviderOpt mProvider;
    private int mRetractPos;
    private int mRuiZhiCarType;
    int mScreenHeight;
    int mScreenWidth;
    public int mShowOutTemp;
    private boolean mSpecialEdition;
    public String mStrAblumOld;
    public String mStrArtistOld;
    private String mStrTelNum;
    public String mStrTitleOld;
    private SVGAImageView mSvgaCarAirBlow;
    private SVGADrawable mSvgaDrawable;
    private SVGAParser mSvgaParser;
    private int mSystemTitleHeight;
    private SparseArray<View> mSysuiBtnList;
    private String mTopActClassName;
    private int mTundraYear;
    private int mUINumber;
    private int mUserHeight;
    private VWClickEvent mVWClickEvt;
    private MediaInfoView mVwMediaInfo;
    private int mWidth;
    public int mWidthPixels;
    int mX;
    private byte[] mXBSAirData;
    private byte[] mXBSAirDataOld;
    private XPClickEvent mXPClickEvt;
    int mXpos;
    int mY;
    int mYpos;
    private int m_iPlayOldMode;
    private boolean mbPlugHotSeat;
    private boolean mbTmpUnitC;
    private int miValidMode;
    private ImageView mimgCarAirAmin;
    private ImageView mimgCarAirBlowAmin;
    RelativeLayout mlytHighLanderRearAir;
    public byte[] oldByte;
    public int oldMode;
    public String oldPhoneNum;
    private int rightTemp;
    private String songTitle;
    private String strOtherInfor;
    private WindowManager wm;
    private WindowManager.LayoutParams wmCarAirParams;
    private WindowManager.LayoutParams wmCarSrcParams;
    public static CarAirStruct mCarAirStruct = new CarAirStruct();
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public static stOutSideInfo m_stOutSideInfo = new stOutSideInfo();
    public static byte mbyDoorData = 0;
    public static byte mbyDoorDataOld = 0;
    private static int m_iWheelTrackData = 0;
    private static byte[] mAirData = new byte[9];
    private static byte[] m_stBackRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stHeadRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stBackRadarInfoOld = null;
    private static byte[] m_stHeadRadarInfoOld = null;
    private static byte[] mAirDataold = new byte[11];
    private static byte[] mAirDataoldWithRear = new byte[20];
    private static boolean bFirstRecAir = true;
    private static boolean bFirstPowerOn = true;
    public static byte mbyTurnRightData = 0;
    public static byte mbyTurnRightDataOld = 0;
    private static boolean bBTCALLStatus = false;
    private static int iValidMode = 0;
    private static PowerEntity powerEntity = new PowerEntity();
    private static boolean mVWAirkeyState = true;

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

    static /* synthetic */ int access$21708(CamryCan camryCan) {
        int i = camryCan.mCheckAirDataCount;
        camryCan.mCheckAirDataCount = i + 1;
        return i;
    }

    static /* synthetic */ int access$3608() {
        int i = receive_can_key_time;
        receive_can_key_time = i + 1;
        return i;
    }

    public static PowerEntity getpowerEntity() {
        return powerEntity;
    }

    public CamryCan(Context context) {
        int i;
        int i2;
        super(context);
        this.mSysuiBtnList = new SparseArray<>();
        this.mProcessHandler = null;
        this.mVwMediaInfo = null;
        this.mSvgaParser = null;
        this.mSvgaDrawable = null;
        this.mAtslClckEvt = new AtslClickEvent();
        this.mVWClickEvt = new VWClickEvent();
        this.mCrownClickEvt = new CrownClickEvent();
        this.mXPClickEvt = new XPClickEvent();
        this.mDSBusClickEvt = new DSBusClickEvent();
        this.mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
        this.mBtnDelLongClick = null;
        this.mModel = new SysInforModule();
        this.iOutsideTmpBK = 0;
        this.iCarSpeed = 0;
        this.byEngineSpeedH = (byte) 0;
        this.byEngineSpeedL = (byte) 0;
        this.wmCarAirParams = new WindowManager.LayoutParams();
        this.wm = null;
        this.mCarAirView = null;
        this.mIsCarAirShow = false;
        this.wmCarSrcParams = new WindowManager.LayoutParams();
        this.mCarSrcView = null;
        this.mIsCarSrcShow = false;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mUserHeight = 0;
        this.mProvider = null;
        this.mCarType = 0;
        this.mTopActClassName = "";
        this.mBTConnectState = 0;
        this.mCustomerType = 0;
        this.mMeneItem = null;
        this.mRetractPos = 0;
        this.iRadarArray = new int[5];
        this.iRadarArray3 = new int[9];
        this.iRadarArray1 = new int[4];
        this.iRadarArray2 = new int[3];
        this.mBnrCamryEvt = new BnrCamryClickEvent();
        this.iAirPannelType = 1;
        this.mAirSupplierID = 0;
        this.bYouTaiCar = false;
        this.bYouTaiCarNew = false;
        this.iLandekuluzeYearType = 1;
        this.mlytHighLanderRearAir = null;
        this.mIsXFYCanBox = false;
        this.iHighlanderYearType = 2;
        this.songTitle = "";
        this.strOtherInfor = "";
        this.mLogoType = 0;
        this.mShowOutTemp = 0;
        this.mbTmpUnitC = true;
        this.mbPlugHotSeat = false;
        this.mInHotSeatMax = 3;
        this.mXBSAirData = new byte[9];
        this.mXBSAirDataOld = new byte[9];
        this.mAirData_Crown = new byte[5];
        this.mAirData_Crown_other = new byte[5];
        this.mFirstTimer = true;
        this.mCheckInCam = true;
        this.bmuteState = false;
        this.iAirMode = 0;
        this.btMusicTitle = "";
        this.oldPhoneNum = "";
        this.oldMode = 0;
        this.oldByte = null;
        this.miValidMode = 0;
        this.m_iPlayOldMode = -1;
        this.btSong = "";
        this.leftTemp = 0;
        this.rightTemp = 0;
        this.mSpecialEdition = false;
        this.mInfinitiYear = 0;
        this.mOulandCarType = 0;
        this.mChangeAirButtonOrder = false;
        this.mLandCruiserYear = 0;
        this.mRuiZhiCarType = 0;
        this.mChangeAirUI = false;
        this.mFortunerYear = 0;
        this.mTundraYear = 0;
        this.mInfinintFx35Year = 0;
        this.bMoveFanlevelPosition = true;
        this.iOusideTempOld = 0;
        this.mCarYear = 0;
        this.mCarAirState = CarAirState.getCarAirStateInstance();
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
        this.mWidthPixels = 0;
        this.mHeightPixels = 0;
        this.mUINumber = 0;
        this.mCarAmpVolMemory = 0;
        this.bCarSpeedUnitkmh = true;
        this.mBTstateOld = -1;
        this.mStrTitleOld = "";
        this.mStrArtistOld = "";
        this.mStrAblumOld = "";
        this.mStrTelNum = "";
        this.mimgCarAirAmin = null;
        this.mimgCarAirBlowAmin = null;
        this.mAnimCarDrawable = null;
        this.mAnimAirBlowDrawable = null;
        this.iCarAirDuration = 0;
        this.bAccAnimStatus = true;
        this.mPosX = 0.0f;
        this.mPosY = 0.0f;
        this.mCurPosX = 0.0f;
        this.mCurPosY = 0.0f;
        this.bTacoma360Enable = false;
        this.mMyTouchEvt = new View.OnTouchListener() { // from class: com.szchoiceway.canbus.FengTian.CamryCan.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                int action = event.getAction();
                if (action == 0) {
                    CamryCan.this.mPosX = event.getX();
                    CamryCan.this.mPosY = event.getY();
                    return false;
                }
                if (action != 1) {
                    if (action != 2) {
                        return false;
                    }
                    CamryCan.this.mCurPosX = event.getX();
                    CamryCan.this.mCurPosY = event.getY();
                    return false;
                }
                CamryCan.this.mCurPosX = event.getX();
                CamryCan.this.mCurPosY = event.getY();
                Log.i(CamryCan.TAG, "mCarAirView mCurPosX = " + CamryCan.this.mCurPosX + ", mCurPosY = " + CamryCan.this.mCurPosY);
                if (CamryCan.this.mCurPosY - CamryCan.this.mPosY > 0.0f && Math.abs(CamryCan.this.mCurPosY - CamryCan.this.mPosY) > 250.0f) {
                    Log.i(CamryCan.TAG, "向下滑動");
                    if (!CamryCan.this.mIsCarAirShow) {
                        return false;
                    }
                    CamryCan.this.mHandler.removeMessages(4097);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4097, 0L);
                    return false;
                }
                if (CamryCan.this.mCurPosY - CamryCan.this.mPosY < 0.0f && Math.abs(CamryCan.this.mCurPosY - CamryCan.this.mPosY) > 250.0f) {
                    Log.i(CamryCan.TAG, "向上滑动");
                    return false;
                }
                if (CamryCan.this.mCurPosX - CamryCan.this.mPosX > 0.0f && Math.abs(CamryCan.this.mCurPosX - CamryCan.this.mPosX) > 250.0f) {
                    Log.i(CamryCan.TAG, "向右滑动");
                    return false;
                }
                if (CamryCan.this.mCurPosX - CamryCan.this.mPosX >= 0.0f || Math.abs(CamryCan.this.mCurPosX - CamryCan.this.mPosX) <= 250.0f) {
                    return false;
                }
                Log.i(CamryCan.TAG, "向左滑动");
                return false;
            }
        };
        this.iHostBtnKey = 0;
        this.mCheckAirDataCount = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.CamryCan.4
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                byte mainVolval;
                int i3;
                int i4 = msg.what;
                if (i4 == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    if (messageObtainMessage.arg2 == 1) {
                        CamryCan.this.sendBuickCarKey(msg.arg1, (byte) 2);
                    } else {
                        CamryCan.this.sendBuickAirkey(msg.arg1, (byte) 2);
                    }
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                    return;
                }
                if (i4 == CamryCan.WHAT_REAR_AIR_DATA) {
                    CamryCan.this.OnRefreshRearCanAirInfo();
                    return;
                }
                if (i4 == CamryCan.WHAT_HIDE_AIR_WND) {
                    Log.i(CamryCan.TAG, "Hide Air Wnd");
                    return;
                }
                if (i4 != CamryCan.WHAT_VOL_CHANGE) {
                    switch (i4) {
                        case 4096:
                            if (CamryCan.this.mCarType != 1230 && CamryCan.this.mCarType != 1240 && CamryCan.this.mCarType != 51 && CamryCan.this.mCarType != 52) {
                                if (CamryCan.this.mCarType != 31 && CamryCan.this.mCarType != 30) {
                                    if (CamryCan.this.mCarType == 174 || CamryCan.this.mCarType == 175) {
                                        if (CamryCan.this.mAirSupplierID == 8) {
                                            byte[] bArr = (byte[]) msg.obj;
                                            if (bArr == null) {
                                                CamryCan.this.refreshCamryAirInfor();
                                            } else {
                                                CamryCan.this.refreshCamryAirInfor(bArr);
                                                CamryCan.this.refreshCamryAirInfor();
                                            }
                                        } else {
                                            CamryCan.this.OnRefreshCanAirInfo();
                                        }
                                    } else if (CamryCan.this.mCarType != 80 && CamryCan.this.mCarType != 81) {
                                        if (CamryCan.this.mAirSupplierID != 12 || (CamryCan.this.mLogoType != 136 && CamryCan.this.mLogoType != 138 && CamryCan.this.mLogoType != 137 && CamryCan.this.mLogoType != 182 && CamryCan.this.mLogoType != 183)) {
                                            if (CamryCan.this.mAirSupplierID != 8 || (CamryCan.this.mLogoType != 126 && CamryCan.this.mLogoType != 127)) {
                                                if (CamryCan.this.mAirSupplierID != 26 || CamryCan.this.mLogoType != 277) {
                                                    if (CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 17 || CamryCan.this.mAirSupplierID == 18 || CamryCan.this.mAirSupplierID == 25 || ((CamryCan.this.mAirSupplierID == 11 && (CamryCan.this.mCarType == 277 || CamryCan.this.mCarType == 333 || CamryCan.this.mCarType == 339 || CamryCan.this.mCarType == 350)) || CamryCan.this.mAirSupplierID == 14 || (CamryCan.this.mAirSupplierID == 11 && CamryCan.this.mCarType == 72))) {
                                                        CamryCan.this.OnRefreshCanAirInfo();
                                                    } else {
                                                        byte[] bArr2 = (byte[]) msg.obj;
                                                        if (bArr2 == null) {
                                                            CamryCan.this.refreshCamryAirInfor();
                                                        } else {
                                                            CamryCan.this.refreshCamryAirInfor(bArr2);
                                                            CamryCan.this.refreshCamryAirInfor();
                                                        }
                                                    }
                                                } else {
                                                    byte[] bArr3 = (byte[]) msg.obj;
                                                    if (bArr3 == null) {
                                                        CamryCan.this.OnRefreshCanAirInfo();
                                                    } else {
                                                        CamryCan.this.refreshTacomaDsAirInfor(bArr3);
                                                        CamryCan.this.OnRefreshCanAirInfo();
                                                    }
                                                }
                                            } else {
                                                CamryCan.this.OnRefreshCanAirInfo();
                                            }
                                        } else {
                                            CamryCan.this.OnRefreshCanAirInfo();
                                        }
                                    } else {
                                        CamryCan.this.OnRefreshCanAirInfo();
                                    }
                                } else {
                                    byte[] bArr4 = (byte[]) msg.obj;
                                    if (bArr4 == null) {
                                        if (CamryCan.this.mAirSupplierID == 11) {
                                            CamryCan.this.refreshCamryAirInfor();
                                        } else {
                                            CamryCan.this.refreshQx50CarAirInfor();
                                        }
                                    } else if (CamryCan.this.mAirSupplierID == 11) {
                                        CamryCan.this.refreshCamryAirInfor(bArr4);
                                        CamryCan.this.refreshCamryAirInfor();
                                    } else {
                                        CamryCan.this.refreshQx50CarAirInfor(bArr4);
                                        CamryCan.this.refreshQx50CarAirInfor();
                                    }
                                }
                                break;
                            } else if (((byte[]) msg.obj) == null) {
                            }
                            break;
                        case 4097:
                            Log.i(CamryCan.TAG, "WHAT_AUTO_EXIT");
                            CamryCan.this.hideCarAirWnd();
                            break;
                        case 4098:
                            CamryCan.this.sendAirKey(0);
                            break;
                        case 4099:
                            CamryCan.this.showCarAirWnd();
                            break;
                        case 4100:
                            CamryCan.this.checkTopActivtyChange();
                            break;
                        case 4101:
                            View unused = CamryCan.this.mCarAirView;
                            break;
                        case 4102:
                            CamryCan.this.updateCarAirWnd();
                            break;
                        case 4103:
                            CamryCan.this.checkTopActivtySrcChange();
                            break;
                        default:
                            switch (i4) {
                                case 4146:
                                    if (CamryCan.this.mCarType == 174 || CamryCan.this.mCarType == 175) {
                                        if (CamryCan.this.mAirSupplierID == 8) {
                                            CamryCan.this.sendOldCrownAmp();
                                        } else {
                                            CamryCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                        }
                                    }
                                    if (CamryCan.this.mCarType == 80 || CamryCan.this.mCarType == 81) {
                                        CamryCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                    }
                                    if (CamryCan.this.mLogoType == 75 || CamryCan.this.mLogoType == 74 || CamryCan.this.mLogoType == 73) {
                                        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                        intent.putExtra(EventUtils.CAR_DOOR_DATA, CamryCan.mbyDoorData);
                                        CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                        CamryCan.this.mHandler.removeMessages(4146);
                                    }
                                    if (CamryCan.this.mAirSupplierID == 11 && (CamryCan.this.mLogoType == 35 || CamryCan.this.mLogoType == 33 || CamryCan.this.mLogoType == 34 || CamryCan.this.mLogoType == 37 || CamryCan.this.mLogoType == 36)) {
                                        Intent intent2 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                        intent2.putExtra(EventUtils.CAR_DOOR_DATA, CamryCan.mbyDoorData);
                                        CamryCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                        Log.i(CamryCan.TAG, "handleMessage: mLogoType");
                                        CamryCan.this.mHandler.removeMessages(4146);
                                    }
                                    if (!CamryCan.this.mIsXFYCanBox) {
                                        if (CamryCan.this.mCarType != 1700 && CamryCan.this.mCarType != 1710) {
                                            Intent intent3 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                            intent3.putExtra(EventUtils.CAR_DOOR_DATA, CamryCan.mbyDoorData);
                                            CamryCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                        }
                                        if (CamryCan.this.mCarType != 1230 && CamryCan.this.mCarType != 1240 && CamryCan.this.mCarType != 31 && CamryCan.this.mCarType != 30 && CamryCan.this.mCarType != 51 && CamryCan.this.mCarType != 52) {
                                            if ((CamryCan.this.mCarType != 174 && CamryCan.this.mCarType != 175) || CamryCan.this.mAirSupplierID != 8) {
                                                if (CamryCan.this.mCarType != 92 && CamryCan.this.mCarType != 93) {
                                                    CamryCan.this.mHandler.removeMessages(4146);
                                                } else {
                                                    CamryCan.this.sendQToCan((byte) 48, (byte) 0);
                                                    CamryCan.this.mHandler.removeMessages(4146);
                                                }
                                                break;
                                            }
                                        }
                                    } else {
                                        if (CamryCan.this.mCarType != 23 && CamryCan.this.mCarType != 21) {
                                            if (CamryCan.this.mCarType != 92 && CamryCan.this.mCarType != 93) {
                                                if (CamryCan.this.mAirSupplierID == 5 && (CamryCan.this.mCarType == 126 || CamryCan.this.mCarType == 127 || CamryCan.this.mCarType == 198)) {
                                                    Intent intent4 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                                    intent4.putExtra(EventUtils.CAR_DOOR_DATA, CamryCan.mbyDoorData);
                                                    CamryCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                                                    CamryCan.this.mHandler.removeMessages(4146);
                                                }
                                            } else {
                                                Intent intent5 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                                intent5.putExtra(EventUtils.CAR_DOOR_DATA, CamryCan.mbyDoorData);
                                                CamryCan.this.mContext.sendBroadcastAsUser(intent5, UserHandle.ALL);
                                                if (CamryCan.mApp != null && CamryCan.mApp.getEvtService() != null) {
                                                    try {
                                                        CamryCan.mApp.getEvtService().getCanVer();
                                                    } catch (RemoteException e) {
                                                        e.printStackTrace();
                                                    }
                                                }
                                                CamryCan.this.sendQToCan((byte) 48, (byte) 0);
                                                CamryCan.this.sendQToCan((byte) 83, (byte) 0);
                                                CamryCan.this.mHandler.removeMessages(4146);
                                            }
                                        } else {
                                            Intent intent6 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                            intent6.putExtra(EventUtils.CAR_DOOR_DATA, CamryCan.mbyDoorData);
                                            CamryCan.this.mContext.sendBroadcastAsUser(intent6, UserHandle.ALL);
                                            CamryCan.this.sendQToCan((byte) 36, (byte) 0);
                                            CamryCan.this.sendQToCan((byte) 48, (byte) 0);
                                            CamryCan.this.sendQToCan((byte) 85, (byte) 0);
                                            CamryCan.this.mHandler.removeMessages(4146);
                                        }
                                        if (CamryCan.this.mCarType == 43 || CamryCan.this.mCarType == 42 || CamryCan.this.mCarType == 277) {
                                            Intent intent7 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                            intent7.putExtra(EventUtils.CAR_DOOR_DATA, CamryCan.mbyDoorData);
                                            CamryCan.this.mContext.sendBroadcastAsUser(intent7, UserHandle.ALL);
                                            CamryCan.this.mHandler.removeMessages(4146);
                                        }
                                        break;
                                    }
                                    break;
                                case CamryCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                                    try {
                                        if (CamryCan.mApp != null && CamryCan.mApp.getEvtService() != null) {
                                            if (CamryCan.mApp.getEvtService().IsBackCarConneted()) {
                                                if (CamryCan.this.mCarType == 103 || CamryCan.this.mCarType == 104) {
                                                    CamryCan.this.sendQToCan((byte) 38, (byte) 0);
                                                } else {
                                                    CamryCan.this.sendQToCan((byte) 41, (byte) 0);
                                                }
                                                if (CamryCan.this.mAirSupplierID != 0) {
                                                    CamryCan.this.mHandler.removeMessages(CamryCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                                                    CamryCan.this.mHandler.sendEmptyMessageDelayed(CamryCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                                                }
                                            } else {
                                                if (CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26) {
                                                    CamryCan.this.sendQToCan((byte) 65, (byte) 2);
                                                    CamryCan.this.sendQToCan((byte) 65, (byte) 3);
                                                }
                                                if (CamryCan.this.mAirSupplierID != 0) {
                                                    CamryCan.this.mHandler.removeMessages(CamryCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                                                    CamryCan.this.mHandler.sendEmptyMessageDelayed(CamryCan.WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
                                                }
                                            }
                                        }
                                    } catch (RemoteException e2) {
                                        e2.printStackTrace();
                                    }
                                    if (CamryCan.this.mCheckAirDataCount < 10) {
                                        CamryCan.access$21708(CamryCan.this);
                                        if (CamryCan.this.mAirSupplierID == 11 && (CamryCan.this.mCarType == 31 || CamryCan.this.mCarType == 30)) {
                                            CamryCan.this.SendCmdLstToCanbus(new byte[]{-112, 2, 85, 0});
                                        }
                                        if (CamryCan.this.mAirSupplierID == 8 && (CamryCan.this.mCarType == 127 || CamryCan.this.mCarType == 126)) {
                                            CamryCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                        }
                                    }
                                    if (CamryCan.bFirstPowerOn) {
                                        boolean unused2 = CamryCan.bFirstPowerOn = false;
                                        CamryCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                        CamryCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1}, false);
                                        if (CamryCan.this.mAirSupplierID == 11 && (CamryCan.this.mCarType == 31 || CamryCan.this.mCarType == 30)) {
                                            CamryCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                            Log.i(CamryCan.TAG, "bFirstPowerOn SendCmdLstToCanbus 0x81, 0x01, 0x01");
                                            CamryCan.this.sendQToCan((byte) 120, (byte) 0);
                                        }
                                        if (CamryCan.this.mAirSupplierID == 8) {
                                            byte[] bArr5 = new byte[6];
                                            bArr5[0] = -1;
                                            bArr5[1] = 85;
                                            bArr5[2] = -114;
                                            bArr5[3] = 1;
                                            if (CamryCan.this.mLogoType != 148) {
                                                if (CamryCan.this.mLogoType != 157) {
                                                    if (CamryCan.this.mLogoType != 158) {
                                                        if (CamryCan.this.mLogoType == 175 || CamryCan.this.mLogoType == 174) {
                                                            bArr5[4] = 27;
                                                            bArr5[5] = (byte) (bArr5[2] + bArr5[3] + bArr5[4]);
                                                            CamryCan.this.sendCanbusData(bArr5);
                                                        }
                                                    } else {
                                                        bArr5[4] = 29;
                                                        bArr5[5] = (byte) (bArr5[2] + bArr5[3] + bArr5[4]);
                                                        CamryCan.this.sendCanbusData(bArr5);
                                                    }
                                                } else {
                                                    bArr5[4] = 28;
                                                    bArr5[5] = (byte) (bArr5[2] + bArr5[3] + bArr5[4]);
                                                    CamryCan.this.sendCanbusData(bArr5);
                                                }
                                            } else {
                                                bArr5[4] = 30;
                                                bArr5[5] = (byte) (bArr5[2] + bArr5[3] + bArr5[4]);
                                                CamryCan.this.sendCanbusData(bArr5);
                                            }
                                            Log.i(CamryCan.TAG, "handleMessage: bydata" + EventUtils.bytesToHexString(bArr5));
                                        }
                                        if (CamryCan.this.mAirSupplierID == 0 && (CamryCan.this.mLogoType == 33 || CamryCan.this.mLogoType == 34 || CamryCan.this.mLogoType == 35 || CamryCan.this.mLogoType == 31 || CamryCan.this.mLogoType == 30 || CamryCan.this.mLogoType == 32 || CamryCan.this.mLogoType == 40 || CamryCan.this.mLogoType == 41)) {
                                            byte[] bArr6 = new byte[6];
                                            bArr6[0] = -1;
                                            bArr6[1] = 85;
                                            bArr6[2] = -114;
                                            bArr6[3] = 1;
                                            if (CamryCan.this.mLogoType == 35) {
                                                bArr6[4] = 35;
                                            } else if (CamryCan.this.mLogoType == 33) {
                                                bArr6[4] = 33;
                                            } else if (CamryCan.this.mLogoType == 34) {
                                                bArr6[4] = 34;
                                            } else if (CamryCan.this.mLogoType == 40) {
                                                if (CamryCan.this.mInfinintFx35Year == 1) {
                                                    bArr6[4] = 45;
                                                } else if (CamryCan.this.mInfinintFx35Year == 2) {
                                                    bArr6[4] = 56;
                                                } else {
                                                    bArr6[4] = 46;
                                                }
                                            } else if (CamryCan.this.mLogoType == 32) {
                                                if (CamryCan.this.mInfinitiYear == 1) {
                                                    bArr6[4] = 45;
                                                } else {
                                                    bArr6[4] = 24;
                                                }
                                            } else if (CamryCan.this.mLogoType == 30) {
                                                bArr6[4] = 25;
                                            } else if (CamryCan.this.mLogoType == 31) {
                                                bArr6[4] = 26;
                                            } else if (CamryCan.this.mLogoType == 41) {
                                                bArr6[4] = 59;
                                            }
                                            bArr6[5] = (byte) (bArr6[2] + bArr6[3] + bArr6[4]);
                                            if (CamryCan.this.mLogoType == 40 || CamryCan.this.mLogoType == 32 || CamryCan.this.mLogoType == 31 || CamryCan.this.mLogoType == 30 || CamryCan.this.mLogoType == 41) {
                                                CamryCan.this.sendCanbusDataOther(bArr6);
                                            } else {
                                                CamryCan.this.sendCanbusData(bArr6);
                                            }
                                            Log.i(CamryCan.TAG, "handleMessage: bydata" + EventUtils.bytesToHexString(bArr6));
                                        }
                                        if (CamryCan.this.mAirSupplierID == 11) {
                                            int recordInteger = CamryCan.this.mProvider != null ? CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_ORIGINAL_CAR_AUX, 1) : 1;
                                            byte[] bArr7 = {-30, 3, 0, 0, 0};
                                            if (CamryCan.this.mLogoType == 33) {
                                                bArr7[2] = 82;
                                                if (CamryCan.this.mInfinitiYear == 1) {
                                                    bArr7[3] = 2;
                                                } else if (CamryCan.this.mInfinitiYear == 2) {
                                                    bArr7[3] = 6;
                                                } else {
                                                    bArr7[3] = 0;
                                                }
                                            } else if (CamryCan.this.mLogoType == 35) {
                                                bArr7[2] = 82;
                                                if (CamryCan.this.mInfinitiYear == 1) {
                                                    bArr7[3] = 3;
                                                } else if (CamryCan.this.mInfinitiYear == 2) {
                                                    bArr7[3] = 4;
                                                } else {
                                                    bArr7[3] = 1;
                                                }
                                            } else if (CamryCan.this.mLogoType == 34) {
                                                bArr7[2] = 82;
                                                if (CamryCan.this.mInfinitiYear == 2) {
                                                    bArr7[3] = 5;
                                                }
                                            } else if (CamryCan.this.mLogoType == 36) {
                                                bArr7[2] = 83;
                                                if (CamryCan.this.mInfinitiYear == 1) {
                                                    bArr7[3] = 3;
                                                } else {
                                                    bArr7[3] = 0;
                                                }
                                            } else if (CamryCan.this.mLogoType == 37) {
                                                bArr7[2] = 83;
                                                if (CamryCan.this.mInfinitiYear == 1) {
                                                    bArr7[3] = 2;
                                                } else {
                                                    bArr7[3] = 1;
                                                }
                                            }
                                            bArr7[4] = (byte) recordInteger;
                                            CamryCan.this.SendCmdLstToCanbus(bArr7);
                                            byte[] bArr8 = {-48, 1, 0};
                                            if (CamryCan.this.bYouTaiCarNew) {
                                                bArr8[2] = 1;
                                            }
                                            CamryCan.this.SendCmdLstToCanbus(bArr8);
                                        } else {
                                            byte[] bArr9 = {-30, 1, 0};
                                            if (CamryCan.this.mCarType != 42 && CamryCan.this.mCarType != 43) {
                                                if (CamryCan.this.mCarType == 277 || CamryCan.this.mCarType == 333 || CamryCan.this.mCarType == 339 || CamryCan.this.mCarType == 350) {
                                                    if (CamryCan.this.mCarYear == 1) {
                                                        bArr9[2] = 17;
                                                    } else {
                                                        bArr9[2] = 80;
                                                    }
                                                } else if (CamryCan.this.mAirSupplierID != 11 || CamryCan.this.mCarType != 72) {
                                                    if (CamryCan.this.mLogoType == 147) {
                                                        bArr9[2] = 14;
                                                    } else if (CamryCan.this.mLogoType == 44) {
                                                        if (CamryCan.this.mRuiZhiCarType == 1) {
                                                            bArr9[2] = 3;
                                                        } else {
                                                            bArr9[2] = 1;
                                                        }
                                                    } else if (CamryCan.this.mCarType != 73 && CamryCan.this.mCarType != 74 && CamryCan.this.mCarType != 75) {
                                                        if (CamryCan.this.mCarType == 21 || CamryCan.this.mCarType == 168 || CamryCan.this.mCarType == 24) {
                                                            if (((CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 18) && CamryCan.this.mLogoType == 24) || CamryCan.this.mCarYear == 1) {
                                                                bArr9[2] = 19;
                                                            } else {
                                                                bArr9[2] = 6;
                                                            }
                                                        } else if (CamryCan.this.mCarType == 182) {
                                                            if (CamryCan.this.mIsXFYCanBox) {
                                                                if (CamryCan.this.iHighlanderYearType == 0) {
                                                                    bArr9[2] = 112;
                                                                } else if (CamryCan.this.iHighlanderYearType == 1) {
                                                                    bArr9[2] = 113;
                                                                }
                                                            } else if (CamryCan.this.iHighlanderYearType == 0) {
                                                                bArr9[2] = 10;
                                                            } else if (CamryCan.this.iHighlanderYearType == 1) {
                                                                bArr9[2] = 11;
                                                            }
                                                        } else if (CamryCan.this.mCarType == 183) {
                                                            if (CamryCan.this.mIsXFYCanBox) {
                                                                if (CamryCan.this.iHighlanderYearType == 2) {
                                                                    bArr9[2] = 114;
                                                                } else if (CamryCan.this.iHighlanderYearType == 3) {
                                                                    bArr9[2] = 115;
                                                                }
                                                            } else if (CamryCan.this.iHighlanderYearType == 2) {
                                                                bArr9[2] = 9;
                                                            } else if (CamryCan.this.iHighlanderYearType == 3) {
                                                                bArr9[2] = 8;
                                                            }
                                                        } else if (CamryCan.this.mLogoType == 118 || CamryCan.this.mLogoType == 117) {
                                                            bArr9[2] = 12;
                                                        } else if (CamryCan.this.mLogoType == 85 || CamryCan.this.mLogoType == 84) {
                                                            bArr9[2] = 13;
                                                        } else if (CamryCan.this.mAirSupplierID != 5 || (CamryCan.this.mLogoType != 143 && CamryCan.this.mLogoType != 144)) {
                                                            if (CamryCan.this.mAirSupplierID != 5 || (CamryCan.this.mLogoType != 145 && CamryCan.this.mLogoType != 146)) {
                                                                if ((CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 17 || CamryCan.this.mAirSupplierID == 18) && CamryCan.this.mLogoType == 164) {
                                                                    bArr9[2] = 49;
                                                                } else if ((CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 17 || CamryCan.this.mAirSupplierID == 18) && CamryCan.this.mLogoType == 165) {
                                                                    bArr9[2] = 48;
                                                                } else if (((CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 18) && CamryCan.this.mLogoType == 25) || (CamryCan.this.mLogoType == 23 && CamryCan.this.mCarYear == 1)) {
                                                                    bArr9[2] = 18;
                                                                } else if ((CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 18) && CamryCan.this.mLogoType == 22) {
                                                                    bArr9[2] = 6;
                                                                } else if (CamryCan.this.mCarType == 180) {
                                                                    if (CamryCan.this.mAirSupplierID == 14) {
                                                                        bArr9[2] = 22;
                                                                    } else {
                                                                        bArr9[2] = 15;
                                                                    }
                                                                } else if (CamryCan.this.mCarType == 234) {
                                                                    bArr9[2] = 25;
                                                                } else if (CamryCan.this.mCarType == 233) {
                                                                    bArr9[2] = 26;
                                                                } else if ((CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 18) && (CamryCan.this.mCarType == 243 || CamryCan.this.mCarType == 242)) {
                                                                    bArr9[2] = 22;
                                                                    if (CamryCan.this.mAirSupplierID == 1 && CamryCan.this.mCarYear == 1) {
                                                                        bArr9[2] = 23;
                                                                    }
                                                                } else if (CamryCan.this.mCarType == 231) {
                                                                    bArr9[2] = 28;
                                                                } else if (CamryCan.this.mCarType == 246) {
                                                                    bArr9[2] = 29;
                                                                } else if (CamryCan.this.mCarType == 240) {
                                                                    bArr9[2] = 3;
                                                                } else if (CamryCan.this.mCarType == 241) {
                                                                    bArr9[2] = 1;
                                                                } else if (CamryCan.this.mCarType == 249) {
                                                                    bArr9[2] = 2;
                                                                } else if (CamryCan.this.mCarType == 252) {
                                                                    bArr9[2] = 4;
                                                                } else if (CamryCan.this.mLogoType == 80 || CamryCan.this.mLogoType == 81) {
                                                                    if (CamryCan.this.mCarYear == 1 && CamryCan.this.mLogoType == 80) {
                                                                        bArr9[2] = 36;
                                                                    } else {
                                                                        if (CamryCan.this.mCarYear == 1) {
                                                                            i3 = 81;
                                                                            if (CamryCan.this.mLogoType == 81) {
                                                                                bArr9[2] = 38;
                                                                            }
                                                                        } else {
                                                                            i3 = 81;
                                                                        }
                                                                        if (CamryCan.this.mCarYear == 2 && CamryCan.this.mLogoType == i3) {
                                                                            bArr9[2] = 37;
                                                                        }
                                                                    }
                                                                } else if (CamryCan.this.mAirSupplierID != 17 || CamryCan.this.mCarType != 272) {
                                                                    if (CamryCan.this.mAirSupplierID != 18 || CamryCan.this.mLogoType != 272) {
                                                                        if (CamryCan.this.mAirSupplierID == 17 && CamryCan.this.mCarType == 269) {
                                                                            if (CamryCan.this.mCarYear == 1) {
                                                                                bArr9[2] = 99;
                                                                            } else {
                                                                                bArr9[2] = 98;
                                                                            }
                                                                        }
                                                                    } else if (CamryCan.this.mCarYear == 0) {
                                                                        bArr9[2] = 1;
                                                                    } else {
                                                                        bArr9[2] = 0;
                                                                    }
                                                                } else if (CamryCan.this.mCarYear == 0) {
                                                                    bArr9[2] = 80;
                                                                } else {
                                                                    bArr9[2] = 81;
                                                                }
                                                            } else if (CamryCan.this.mLogoType == 145) {
                                                                bArr9[2] = 4;
                                                            } else {
                                                                bArr9[2] = 1;
                                                            }
                                                        } else if (CamryCan.this.mLogoType == 143) {
                                                            bArr9[2] = 3;
                                                        } else {
                                                            bArr9[2] = 0;
                                                        }
                                                    } else {
                                                        if (CamryCan.this.iLandekuluzeYearType == 0) {
                                                            bArr9[2] = 2;
                                                        } else {
                                                            bArr9[2] = 3;
                                                        }
                                                        if (CamryCan.this.mLogoType == 214 || CamryCan.this.mLogoType == 253 || CamryCan.this.mLogoType == 255 || CamryCan.this.mLogoType == 75 || CamryCan.this.mLogoType == 239) {
                                                            if (CamryCan.this.mCarYear == 1) {
                                                                bArr9[2] = 27;
                                                            } else {
                                                                bArr9[2] = 20;
                                                            }
                                                            if (CamryCan.this.mLogoType == 253 && CamryCan.mApp.isHorizontal()) {
                                                                if (CamryCan.this.mCarYear == 1) {
                                                                    bArr9[2] = 2;
                                                                } else {
                                                                    bArr9[2] = 1;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (CamryCan.this.mCarYear == 1 || CamryCan.this.mLogoType == 233) {
                                                    bArr9[2] = 97;
                                                } else {
                                                    bArr9[2] = 98;
                                                }
                                            } else {
                                                if (CamryCan.this.iAirPannelType == 2) {
                                                    bArr9[2] = 1;
                                                } else if (CamryCan.this.iAirPannelType == 3) {
                                                    if (CamryCan.this.mCarType == 42) {
                                                        bArr9[2] = 30;
                                                    } else {
                                                        bArr9[2] = 5;
                                                    }
                                                } else if (CamryCan.this.iAirPannelType == 4) {
                                                    bArr9[2] = 21;
                                                }
                                                if (CamryCan.this.mLogoType == 193) {
                                                    if (CamryCan.this.mCarYear == 1) {
                                                        bArr9[2] = 23;
                                                    } else {
                                                        bArr9[2] = 33;
                                                    }
                                                } else if (CamryCan.this.mLogoType == 192) {
                                                    bArr9[2] = 24;
                                                }
                                                if (CamryCan.this.mCustomerType == 4) {
                                                    if (CamryCan.this.iAirPannelType == 3) {
                                                        bArr9[2] = 5;
                                                    }
                                                    if (CamryCan.this.mLogoType == 136) {
                                                        if (CamryCan.this.mTundraYear == 1) {
                                                            bArr9[2] = 81;
                                                        } else {
                                                            bArr9[2] = 17;
                                                        }
                                                    } else if (CamryCan.this.mLogoType == 137) {
                                                        if (CamryCan.this.mTundraYear == 1) {
                                                            bArr9[2] = 82;
                                                        } else {
                                                            bArr9[2] = 80;
                                                        }
                                                    }
                                                }
                                            }
                                            if (CamryCan.this.mAirSupplierID != 12) {
                                                CamryCan.this.SendCmdLstToCanbus(bArr9);
                                            }
                                        }
                                        if (CamryCan.this.mAirSupplierID != 12) {
                                            CamryCan.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                                            SystemClock.sleep(5L);
                                            CamryCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                                            SystemClock.sleep(5L);
                                        }
                                        CamryCan.this.sendQToCan((byte) 48, (byte) 0);
                                        SystemClock.sleep(5L);
                                        CamryCan.this.sendQToCan((byte) 82, (byte) 0);
                                        SystemClock.sleep(5L);
                                        CamryCan.this.sendQToCan((byte) 36, (byte) 0);
                                        SystemClock.sleep(5L);
                                        if (CamryCan.this.mAirSupplierID != 12) {
                                            CamryCan.this.sendQToCan((byte) 85, (byte) 0);
                                            SystemClock.sleep(5L);
                                        }
                                        CamryCan.this.sendQToCan((byte) 38, (byte) 0);
                                        SystemClock.sleep(5L);
                                        CamryCan.this.sendQToCan((byte) 40, (byte) 0);
                                        SystemClock.sleep(5L);
                                        CamryCan.this.sendQToCan((byte) 56, (byte) 0);
                                        SystemClock.sleep(5L);
                                        CamryCan.this.sendQToCan((byte) 33, (byte) 0);
                                        SystemClock.sleep(5L);
                                        CamryCan.this.sendQToCan((byte) 34, (byte) 0);
                                        SystemClock.sleep(5L);
                                        CamryCan.this.sendQToCan((byte) 53, (byte) 0);
                                        if (CamryCan.this.mCustomerType == 2 && (CamryCan.this.mLogoType == 73 || CamryCan.this.mLogoType == 74 || CamryCan.this.mLogoType == 75)) {
                                            int recordInteger2 = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.DG_R_VALUES, 0);
                                            int recordInteger3 = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.DG_G_VALUES, 0);
                                            int recordInteger4 = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.DG_B_VALUES, 0);
                                            Log.i(CamryCan.TAG, "handleMessage: " + recordInteger2 + " | " + recordInteger3 + " | " + recordInteger4);
                                            byte[] bArr10 = {65, -51, (byte) recordInteger2, (byte) recordInteger3, (byte) recordInteger4};
                                            Intent intent8 = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
                                            intent8.putExtra(EventUtils.MCU_CMD_DATA, bArr10);
                                            CamryCan.this.mContext.sendBroadcastAsUser(intent8, UserHandle.ALL);
                                        }
                                        if (CamryCan.this.mAirSupplierID == 5 && CamryCan.this.mCarType == 198) {
                                            if (CamryCan.this.bYouTaiCarNew) {
                                                byte[] bArr11 = {-18, 2, 1, 0};
                                                CamryCan.this.SendCmdLstToCanbus(bArr11);
                                                CamryCan.this.SendCmdLstToCanbus(bArr11);
                                                CamryCan.this.SendCmdLstToCanbus(bArr11);
                                            } else {
                                                byte[] bArr12 = {-18, 2, 0, 0};
                                                CamryCan.this.SendCmdLstToCanbus(bArr12);
                                                CamryCan.this.SendCmdLstToCanbus(bArr12);
                                                CamryCan.this.SendCmdLstToCanbus(bArr12);
                                            }
                                        }
                                        if (CamryCan.this.mAirSupplierID == 12 && (CamryCan.this.mCarType == 126 || CamryCan.this.mCarType == 127)) {
                                            CamryCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 9, 1});
                                        }
                                        if ((CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26) && (CamryCan.this.mLogoType == 136 || CamryCan.this.mLogoType == 138 || CamryCan.this.mLogoType == 137 || CamryCan.this.mLogoType == 182 || CamryCan.this.mLogoType == 183 || CamryCan.this.mLogoType == 277)) {
                                            byte[] bArr13 = {-54, 1, 0};
                                            if (CamryCan.this.mLogoType == 183) {
                                                bArr13[2] = 4;
                                            } else if (CamryCan.this.mLogoType == 182) {
                                                bArr13[2] = 3;
                                            } else if (CamryCan.this.mLogoType == 137 || CamryCan.this.mLogoType == 138) {
                                                bArr13[2] = 6;
                                            } else if (CamryCan.this.mLogoType != 277) {
                                                bArr13[2] = 5;
                                            } else if (CamryCan.this.mCarYear == 0) {
                                                bArr13[2] = 8;
                                            } else {
                                                bArr13[2] = 9;
                                            }
                                            CamryCan.this.SendCmdLstToCanbus(bArr13);
                                        }
                                        CamryCan.this.sendQToCan((byte) 49, (byte) 0);
                                        SystemClock.sleep(5L);
                                        CamryCan.this.sendQToCan((byte) 50, (byte) 0);
                                        if (CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26) {
                                            CamryCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 8, 1});
                                        }
                                    }
                                    break;
                                case CamryCan.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                                    if (CamryCan.this.mCarType == 334) {
                                        CamryCan.this.sendSysRTCTimerToRWRX5Can();
                                        CamryCan.this.mHandler.removeMessages(CamryCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                                        CamryCan.this.mHandler.sendEmptyMessageDelayed(CamryCan.WHAT_SEND_ARM_SYS_TIME_EVT, 5000L);
                                    } else {
                                        CamryCan.this.sendSysRTCTimerToCan();
                                    }
                                    break;
                                case CamryCan.WHAT_SEND_CROWNOLD_AMP_EVT /* 4149 */:
                                    if ((CamryCan.this.mCarType != 174 && CamryCan.this.mCarType != 175) || CamryCan.this.mAirSupplierID != 8) {
                                        if (CamryCan.this.mCarType != 165 && CamryCan.this.mCarType != 164 && CamryCan.this.mCarType != 285 && CamryCan.this.mCarType != 269 && CamryCan.this.mCarType != 272 && !CamryCan.this.needSaveAmpInfo()) {
                                            if (CamryCan.this.mAirSupplierID != 6 || CamryCan.this.mLogoType != 160) {
                                                if (CamryCan.this.mCustomerType != 13 || CamryCan.this.mAirSupplierID != 18 || CamryCan.this.mCarAmpVolMemory != 1) {
                                                    if (CamryCan.this.mCustomerType == 4 || CamryCan.this.mCustomerType == 61) {
                                                        byte[] bArr14 = {-30, 1, 0};
                                                        if (CamryCan.this.mCarType != 42 && CamryCan.this.mCarType != 43) {
                                                            if (CamryCan.this.mCarType != 73 && CamryCan.this.mCarType != 74 && CamryCan.this.mCarType != 75) {
                                                                if (CamryCan.this.mCarType != 21) {
                                                                    if (CamryCan.this.mCarType == 182) {
                                                                        if (CamryCan.this.iHighlanderYearType == 0) {
                                                                            bArr14[2] = 10;
                                                                        } else if (CamryCan.this.iHighlanderYearType == 1) {
                                                                            bArr14[2] = 11;
                                                                        }
                                                                        CamryCan.this.SendCmdLstToCanbus(bArr14);
                                                                    } else if (CamryCan.this.mCarType == 183) {
                                                                        if (CamryCan.this.iHighlanderYearType == 2) {
                                                                            bArr14[2] = 9;
                                                                        } else if (CamryCan.this.iHighlanderYearType == 3) {
                                                                            bArr14[2] = 8;
                                                                        }
                                                                        CamryCan.this.SendCmdLstToCanbus(bArr14);
                                                                    } else if (CamryCan.this.mLogoType != 118 && CamryCan.this.mLogoType != 117) {
                                                                        if (CamryCan.this.mCarType == 44) {
                                                                            if (CamryCan.this.mCustomerType == 4) {
                                                                                bArr14[2] = 16;
                                                                            } else {
                                                                                bArr14[2] = 3;
                                                                            }
                                                                            CamryCan.this.SendCmdLstToCanbus(bArr14);
                                                                        } else if (CamryCan.this.mAirSupplierID != 11 || (CamryCan.this.mLogoType != 33 && CamryCan.this.mLogoType != 35 && CamryCan.this.mLogoType != 34 && CamryCan.this.mLogoType != 37 && CamryCan.this.mLogoType != 36)) {
                                                                            if (CamryCan.this.mCarType == 277 || CamryCan.this.mCarType == 333 || CamryCan.this.mCarType == 339 || CamryCan.this.mCarType == 350) {
                                                                                if (CamryCan.this.mCarYear == 1) {
                                                                                    bArr14[2] = 17;
                                                                                } else {
                                                                                    bArr14[2] = 80;
                                                                                }
                                                                                CamryCan.this.SendCmdLstToCanbus(bArr14);
                                                                            } else if (CamryCan.this.mAirSupplierID == 11 && CamryCan.this.mCarType == 72) {
                                                                                if (CamryCan.this.mCarYear == 1 || CamryCan.this.mLogoType == 233) {
                                                                                    bArr14[2] = 97;
                                                                                } else {
                                                                                    bArr14[2] = 98;
                                                                                }
                                                                                CamryCan.this.SendCmdLstToCanbus(bArr14);
                                                                            }
                                                                        } else {
                                                                            int recordInteger5 = CamryCan.this.mProvider != null ? CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_ORIGINAL_CAR_AUX, 1) : 1;
                                                                            byte[] bArr15 = {-30, 3, 0, 0, 0};
                                                                            if (CamryCan.this.mLogoType == 33) {
                                                                                bArr15[2] = 82;
                                                                                if (CamryCan.this.mInfinitiYear == 1) {
                                                                                    bArr15[3] = 2;
                                                                                } else if (CamryCan.this.mInfinitiYear == 2) {
                                                                                    bArr15[3] = 6;
                                                                                } else {
                                                                                    bArr15[3] = 0;
                                                                                }
                                                                            } else if (CamryCan.this.mLogoType == 35) {
                                                                                bArr15[2] = 82;
                                                                                if (CamryCan.this.mInfinitiYear == 1) {
                                                                                    bArr15[3] = 3;
                                                                                } else if (CamryCan.this.mInfinitiYear == 2) {
                                                                                    bArr15[3] = 4;
                                                                                } else {
                                                                                    bArr15[3] = 1;
                                                                                }
                                                                            } else if (CamryCan.this.mLogoType == 34) {
                                                                                bArr15[2] = 82;
                                                                                if (CamryCan.this.mInfinitiYear == 2) {
                                                                                    bArr15[3] = 5;
                                                                                }
                                                                            } else if (CamryCan.this.mLogoType == 36) {
                                                                                bArr15[2] = 83;
                                                                                if (CamryCan.this.mInfinitiYear == 1) {
                                                                                    bArr15[3] = 3;
                                                                                } else {
                                                                                    bArr15[3] = 0;
                                                                                }
                                                                            } else if (CamryCan.this.mLogoType == 37) {
                                                                                bArr15[2] = 83;
                                                                                if (CamryCan.this.mInfinitiYear == 1) {
                                                                                    bArr15[3] = 2;
                                                                                } else {
                                                                                    bArr15[3] = 1;
                                                                                }
                                                                            }
                                                                            bArr15[4] = (byte) recordInteger5;
                                                                            CamryCan.this.SendCmdLstToCanbus(bArr15);
                                                                        }
                                                                    } else {
                                                                        bArr14[2] = 12;
                                                                        CamryCan.this.SendCmdLstToCanbus(bArr14);
                                                                    }
                                                                } else {
                                                                    bArr14[2] = 6;
                                                                    CamryCan.this.SendCmdLstToCanbus(bArr14);
                                                                }
                                                            } else {
                                                                if (CamryCan.this.iLandekuluzeYearType == 0) {
                                                                    bArr14[2] = 2;
                                                                } else {
                                                                    bArr14[2] = 3;
                                                                }
                                                                CamryCan.this.SendCmdLstToCanbus(bArr14);
                                                            }
                                                        } else {
                                                            if (CamryCan.this.iAirPannelType == 2) {
                                                                bArr14[2] = 1;
                                                            } else if (CamryCan.this.iAirPannelType == 3) {
                                                                bArr14[2] = 5;
                                                            }
                                                            if (CamryCan.this.mLogoType == 136) {
                                                                if (CamryCan.this.mTundraYear == 1) {
                                                                    bArr14[2] = 81;
                                                                } else {
                                                                    bArr14[2] = 17;
                                                                }
                                                            } else if (CamryCan.this.mLogoType == 137) {
                                                                if (CamryCan.this.mTundraYear == 1) {
                                                                    bArr14[2] = 82;
                                                                } else {
                                                                    bArr14[2] = 80;
                                                                }
                                                            }
                                                            CamryCan.this.SendCmdLstToCanbus(bArr14);
                                                        }
                                                        byte[] bArr16 = {-124, 2, 8, 1};
                                                        if (CamryCan.this.bmuteState) {
                                                            bArr16[3] = 0;
                                                        } else {
                                                            bArr16[3] = 1;
                                                        }
                                                        CamryCan.this.SendCmdLstToCanbus(bArr16);
                                                        CamryCan.this.mHandler.removeMessages(CamryCan.WHAT_SEND_CROWNOLD_AMP_EVT);
                                                        CamryCan.this.mHandler.sendEmptyMessageDelayed(CamryCan.WHAT_SEND_CROWNOLD_AMP_EVT, 3000L);
                                                    }
                                                } else {
                                                    if (CamryCan.this.mProvider != null) {
                                                        CamryCan.m_stBasicInfo.iMainVol = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 45);
                                                    }
                                                    Log.i(CamryCan.TAG, "mCarAmpVolMemory MainVol = " + CamryCan.m_stBasicInfo.iMainVol);
                                                    CamryCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 7, (byte) CamryCan.m_stBasicInfo.iMainVol});
                                                    CamryCan.this.mHandler.removeMessages(CamryCan.WHAT_SEND_CROWNOLD_AMP_EVT);
                                                    CamryCan.this.mHandler.sendEmptyMessageDelayed(CamryCan.WHAT_SEND_CROWNOLD_AMP_EVT, 5000L);
                                                }
                                            } else {
                                                CamryCan.this.LoadCanSndSet();
                                                CamryCan.this.sendK5Amp();
                                            }
                                        } else {
                                            CamryCan.this.LoadCanSndSetLkss();
                                            CamryCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 7, (byte) CamryCan.m_stBasicInfo.iMainVol});
                                            CamryCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 1, (byte) CamryCan.m_stBasicInfo.iFADVol});
                                            CamryCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 2, (byte) CamryCan.m_stBasicInfo.iBALVol});
                                            CamryCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 3, (byte) CamryCan.m_stBasicInfo.byASLVal});
                                            CamryCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 4, (byte) CamryCan.m_stBasicInfo.iBassVol});
                                            CamryCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 5, (byte) CamryCan.m_stBasicInfo.iTrebleVol});
                                            CamryCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 6, (byte) CamryCan.m_stBasicInfo.iMiddleVol});
                                            CamryCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 12, (byte) CamryCan.m_stBasicInfo.pselState});
                                        }
                                    } else {
                                        CamryCan.this.LoadCanSndSet();
                                        CamryCan.this.sendOldCrownAmp();
                                        CamryCan.this.mHandler.removeMessages(CamryCan.WHAT_SEND_CROWNOLD_AMP_EVT);
                                        CamryCan.this.mHandler.sendEmptyMessageDelayed(CamryCan.WHAT_SEND_CROWNOLD_AMP_EVT, 2000L);
                                    }
                                    break;
                                case CamryCan.WHAT_CHECK_CYT_VERSION_EVT /* 4150 */:
                                    if ((CamryCan.this.mCarType == 43 || CamryCan.this.mCarType == 42 || CamryCan.this.mCarType == 73 || CamryCan.this.mCarType == 74 || CamryCan.this.mCarType == 75 || CamryCan.this.mCarType == 99 || CamryCan.this.mCarType == 100 || CamryCan.this.mCarType == 169 || CamryCan.this.mCarType == 168 || CamryCan.this.mCarType == 23 || CamryCan.this.mCarType == 21 || CamryCan.this.mCarType == 78 || CamryCan.this.mCarType == 79 || CamryCan.this.mCarType == 235 || CamryCan.this.mCarType == 236 || CamryCan.this.mCarType == 103 || CamryCan.this.mCarType == 104 || CamryCan.this.mCarType == 277 || CamryCan.this.mCarType == 333 || CamryCan.this.mCarType == 339 || CamryCan.this.mCarType == 350) && CamryCan.this.mAirSupplierID != 1 && CamryCan.this.mAirSupplierID != 11 && CamryCan.this.mAirSupplierID != 17 && CamryCan.this.mAirSupplierID != 18 && CamryCan.this.mAirSupplierID != 5 && !CamryCan.this.mIsXFYCanBox) {
                                        CamryCan.this.sendVWAirKey(7);
                                        CamryCan.this.mHandler.removeMessages(CamryCan.WHAT_CHECK_CYT_VERSION_EVT);
                                        CamryCan.this.mHandler.sendEmptyMessageDelayed(CamryCan.WHAT_CHECK_CYT_VERSION_EVT, 10000L);
                                    }
                                    break;
                                case CamryCan.WHAT_CAN_CAR_CONSOLE_EVT /* 4151 */:
                                    Log.i(CamryCan.TAG, "msg.arg1 = " + msg.arg1);
                                    if (msg.arg1 == 100) {
                                        if (CamryCan.this.mAirSupplierID == 18) {
                                            if (CamryCan.this.mCarType == 231 || CamryCan.this.mCarType == 246 || CamryCan.this.mLogoType == 214 || CamryCan.this.mLogoType == 253) {
                                                EventUtils.startActivityIfNotRuning(CamryCan.this.mContext, "com.szchoiceway.canbus", EventUtils.BADAO_CONSOLE_CLASS_NAME);
                                            }
                                        }
                                    } else {
                                        CamryCan.this.OnStartActivity();
                                    }
                                    break;
                                case 4152:
                                    CamryCan.this.showCarSrcWnd();
                                    break;
                                case 4153:
                                    CamryCan.this.hideCarSrcWnd();
                                    break;
                                default:
                                    switch (i4) {
                                        case 4160:
                                            if (CamryCan.this.mAirSupplierID == 18) {
                                                if (CamryCan.this.mCarType == 231 || CamryCan.this.mCarType == 246 || CamryCan.this.mLogoType == 214 || CamryCan.this.mLogoType == 253) {
                                                    try {
                                                        if (CamryCan.mApp != null && CamryCan.mApp.getEvtService() != null) {
                                                            byte[] bArr17 = {-29, 1, 0};
                                                            if (CamryCan.mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue()) {
                                                                bArr17[2] = 1;
                                                            }
                                                            CamryCan.this.SendCmdLstToCanbus(bArr17);
                                                        }
                                                    } catch (RemoteException e3) {
                                                        e3.printStackTrace();
                                                    }
                                                    removeMessages(4160);
                                                    sendEmptyMessageDelayed(4160, 1000L);
                                                }
                                            }
                                            break;
                                        case CamryCan.HANDLER_RADAR_DATA /* 4161 */:
                                            Log.i(CamryCan.TAG, "HANDLER_RADAR_DATA");
                                            try {
                                                if (CamryCan.mApp != null && CamryCan.mApp.getEvtService() != null) {
                                                    CamryCan.mApp.getEvtService().IsBackCarConneted();
                                                }
                                            } catch (RemoteException e4) {
                                                e4.printStackTrace();
                                            }
                                            removeMessages(CamryCan.HANDLER_DELAY_CLOSED_RADAR_EVENT);
                                            break;
                                        case CamryCan.HANDLER_DELAY_CLOSED_RADAR_EVENT /* 4162 */:
                                            removeMessages(CamryCan.HANDLER_DELAY_CLOSED_RADAR_EVENT);
                                            Log.i(CamryCan.TAG, " HANDLER_DELAY_CLOSED_RADAR_EVENT");
                                            break;
                                        case CamryCan.WHAT_DELAY_TURN_LIGHT_INFO_EVT /* 4163 */:
                                            Intent intent9 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                            intent9.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                            CamryCan.this.mContext.sendBroadcastAsUser(intent9, UserHandle.ALL);
                                            break;
                                        case CamryCan.WHAT_TIMER_SEND_CAR_TYPE_TACOMA_DSBUS /* 4164 */:
                                            if (CamryCan.this.mLogoType == 277) {
                                                if (CamryCan.this.mAirSupplierID == 26 || CamryCan.this.mAirSupplierID == 12) {
                                                    byte[] bArr18 = {EventUtils.CMD_DISC_AUTO_IN, 1, 0};
                                                    if (CamryCan.this.mCarYear == 0) {
                                                        bArr18[2] = 1;
                                                    }
                                                    CamryCan.this.SendCmdLstToCanbus(bArr18, false);
                                                    removeMessages(CamryCan.WHAT_TIMER_SEND_CAR_TYPE_TACOMA_DSBUS);
                                                    sendEmptyMessageDelayed(CamryCan.WHAT_TIMER_SEND_CAR_TYPE_TACOMA_DSBUS, 2000L);
                                                }
                                            }
                                            break;
                                        default:
                                            switch (i4) {
                                                case CamryCan.MSG_REFRESH_COMPASS /* 4167 */:
                                                    double dDoubleValue = ((Double) msg.obj).doubleValue();
                                                    if (CamryCan.this.mAirSupplierID != 25 || (CamryCan.this.mLogoType != 136 && CamryCan.this.mLogoType != 138 && CamryCan.this.mLogoType != 137)) {
                                                        if (CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26) {
                                                            byte[] bArr19 = {-55, 2, 0, 0};
                                                            if (dDoubleValue <= 15.0d || dDoubleValue >= 345.0d) {
                                                                bArr19[2] = 0;
                                                            } else if (dDoubleValue > 15.0d && dDoubleValue < 75.0d) {
                                                                bArr19[2] = 8;
                                                            } else if (dDoubleValue >= 75.0d && dDoubleValue <= 105.0d) {
                                                                bArr19[2] = 16;
                                                            } else if (dDoubleValue > 105.0d && dDoubleValue < 165.0d) {
                                                                bArr19[2] = 24;
                                                            } else if (dDoubleValue >= 165.0d && dDoubleValue <= 195.0d) {
                                                                bArr19[2] = 32;
                                                            } else if (dDoubleValue > 195.0d && dDoubleValue < 255.0d) {
                                                                bArr19[2] = 40;
                                                            } else if (dDoubleValue >= 255.0d && dDoubleValue <= 285.0d) {
                                                                bArr19[2] = 48;
                                                            } else if (dDoubleValue <= 285.0d || dDoubleValue >= 345.0d) {
                                                                bArr19[2] = 0;
                                                            } else {
                                                                bArr19[2] = 56;
                                                            }
                                                            CamryCan.this.SendCmdLstToCanbus(bArr19);
                                                        }
                                                    } else {
                                                        byte[] bArr20 = {-111, 1, 0};
                                                        if (dDoubleValue <= 15.0d || dDoubleValue >= 345.0d) {
                                                            bArr20[2] = 0;
                                                        } else if (dDoubleValue > 15.0d && dDoubleValue < 75.0d) {
                                                            bArr20[2] = 3;
                                                        } else if (dDoubleValue >= 75.0d && dDoubleValue <= 105.0d) {
                                                            bArr20[2] = 6;
                                                        } else if (dDoubleValue > 105.0d && dDoubleValue < 165.0d) {
                                                            bArr20[2] = 9;
                                                        } else if (dDoubleValue >= 165.0d && dDoubleValue <= 195.0d) {
                                                            bArr20[2] = 12;
                                                        } else if (dDoubleValue > 195.0d && dDoubleValue < 255.0d) {
                                                            bArr20[2] = 15;
                                                        } else if (dDoubleValue >= 255.0d && dDoubleValue <= 285.0d) {
                                                            bArr20[2] = 18;
                                                        } else if (dDoubleValue <= 285.0d || dDoubleValue >= 345.0d) {
                                                            bArr20[2] = 0;
                                                        } else {
                                                            bArr20[2] = 21;
                                                        }
                                                        CamryCan.this.SendCmdLstToCanbus(bArr20);
                                                    }
                                                    removeMessages(CamryCan.MSG_REFRESH_COMPASS);
                                                    Message messageObtainMessage2 = obtainMessage();
                                                    messageObtainMessage2.what = CamryCan.MSG_REFRESH_COMPASS;
                                                    messageObtainMessage2.obj = Double.valueOf(dDoubleValue);
                                                    sendMessageDelayed(messageObtainMessage2, 2000L);
                                                    break;
                                                case 4168:
                                                    if (CamryCan.this.mAnimCarDrawable != null && !CamryCan.this.mAnimCarDrawable.isRunning() && CamryCan.this.bAccAnimStatus) {
                                                        CamryCan.this.bAccAnimStatus = false;
                                                        CamryCan.this.mAnimCarDrawable.start();
                                                        CamryCan camryCan = CamryCan.this;
                                                        camryCan.setAirWindModeAnimStart(camryCan.iCarAirDuration);
                                                        break;
                                                    }
                                                    break;
                                                case 4169:
                                                    if (CamryCan.this.mAnimCarDrawable != null && CamryCan.this.mAnimCarDrawable.isRunning()) {
                                                        CamryCan.this.mAnimCarDrawable.stop();
                                                    }
                                                    if (CamryCan.this.mCarAirState.bFunDirectLevel || CamryCan.this.mCarAirState.bFunDirectHead || CamryCan.this.mCarAirState.bFunDirectFoot) {
                                                        if (CamryCan.this.mimgCarAirBlowAmin != null) {
                                                            CamryCan.this.mimgCarAirBlowAmin.setVisibility(0);
                                                        }
                                                        if (CamryCan.this.mAnimAirBlowDrawable != null && !CamryCan.this.mAnimAirBlowDrawable.isRunning()) {
                                                            CamryCan.this.mAnimAirBlowDrawable.start();
                                                        }
                                                        if (CamryCan.this.mSvgaCarAirBlow != null) {
                                                            CamryCan.this.mSvgaCarAirBlow.setVisibility(0);
                                                        }
                                                        CamryCan.this.controlAni(true);
                                                    } else {
                                                        if (CamryCan.this.mimgCarAirBlowAmin != null) {
                                                            CamryCan.this.mimgCarAirBlowAmin.setVisibility(8);
                                                        }
                                                        if (CamryCan.this.mSvgaCarAirBlow != null) {
                                                            CamryCan.this.mSvgaCarAirBlow.setVisibility(8);
                                                        }
                                                        CamryCan.this.controlAni(false);
                                                    }
                                                    removeMessages(4170);
                                                    sendEmptyMessageDelayed(4170, 3000L);
                                                    break;
                                                case 4170:
                                                    if (CamryCan.this.mAnimAirBlowDrawable != null && CamryCan.this.mAnimAirBlowDrawable.isRunning()) {
                                                        CamryCan.this.mAnimAirBlowDrawable.stop();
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
                if (CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 2 || CamryCan.this.mAirSupplierID == 18) {
                    try {
                        mainVolval = (CamryCan.mApp == null || CamryCan.mApp.getEvtService() == null) ? (byte) 0 : CamryCan.mApp.getEvtService().getMainVolval();
                    } catch (RemoteException e5) {
                        e5.printStackTrace();
                    }
                    CamryCan.m_stBasicInfo.iMainVol = mainVolval + 20;
                    CamryCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 7, (byte) CamryCan.m_stBasicInfo.iMainVol});
                    CamryCan.this.mProvider.updateRecord(SysProviderOpt.SET_MAIN_VOL_CAN, "" + CamryCan.m_stBasicInfo.iMainVol);
                    EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                }
            }
        };
        this.bFunHeadOld = false;
        this.bFunLevelOld = false;
        this.bFunFootOld = false;
        this.bFunRightHeadOld = false;
        this.bFunRightLevelOld = false;
        this.bFunRightFootOld = false;
        this.iVol = 10;
        CanApp canApp = (CanApp) this.mContext.getApplicationContext();
        mApp = canApp;
        this.mProvider = canApp.getProvider();
        this.mCarType = mApp.getCanCarType();
        this.mAirSupplierID = mApp.getAirSupplierID();
        this.mbTmpUnitC = this.mProvider.getRecordBoolean("Sys_Tmp_Unit_set", this.mbTmpUnitC);
        this.mCustomerType = mApp.getmCustomerType();
        this.mShowOutTemp = this.mProvider.getRecordInteger(SysProviderOpt.SYS_SHOW_TEMP_KEY_SET, this.mShowOutTemp);
        this.mLogoType = mApp.getLogoType();
        this.mCarYear = mApp.getCarYear();
        this.mProvider.setRecordDefaultValue(SysProviderOpt.SYS_LEFT_SET_HOT_KEY, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
        this.mProvider.setRecordDefaultValue(SysProviderOpt.SYS_RIGHT_SET_HOT_KEY, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
        this.mFortunerYear = this.mProvider.getRecordInteger(SysProviderOpt.SYS_SYS_FORTUNER_YEAR_KEY, this.mFortunerYear);
        this.mTundraYear = this.mProvider.getRecordInteger(SysProviderOpt.SYS_RTUNDRA_CARTYPE_KEY, this.mTundraYear);
        this.iAirPannelType = 1;
        this.iAirPannelType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_PANNEL_TYPE_KEY, 1);
        this.iLandekuluzeYearType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_Landcruise_YEAR_TYPE_KEY, this.iLandekuluzeYearType);
        this.mUINumber = this.mProvider.getRecordInteger("Sys_UINumber", this.mUINumber);
        this.iHighlanderYearType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_HIGHLANDER_YEAR_TYPE_KEY, this.iHighlanderYearType);
        this.bYouTaiCarNew = this.mProvider.getRecordBoolean("Sys_YouTai_Car_Set", this.bYouTaiCarNew);
        this.mbTmpUnitC = this.mProvider.getRecordBoolean("Sys_Tmp_Unit_set", this.mbTmpUnitC);
        this.mbPlugHotSeat = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_PLUG_HOT_SEAT_SET, this.mbPlugHotSeat);
        this.mSpecialEdition = this.mProvider.getRecordBoolean(SysProviderOpt.SET_SPECIAL_EDITION_KEY, false);
        this.mInfinitiYear = this.mProvider.getRecordInteger(SysProviderOpt.SYS_INFINITI_YEAR_KEY, this.mInfinitiYear);
        this.mOulandCarType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_OULAND_CARTYPE_KEY, this.mOulandCarType);
        this.mChangeAirButtonOrder = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_CHANGE_AIR_BUTTON_ORDER_KEY, this.mChangeAirButtonOrder);
        this.mLandCruiserYear = this.mProvider.getRecordInteger(SysProviderOpt.SYS_Landcruise_YEAR_TYPE_KEY, 0);
        this.mRuiZhiCarType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_RUIZHI_CARTYPE_KEY, 0);
        this.mChangeAirUI = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_CHANGE_AIR_UI_KEY, this.mChangeAirUI);
        this.mInfinintFx35Year = this.mProvider.getRecordInteger(SysProviderOpt.SYS_FX35_YEAR_KEY, this.mInfinintFx35Year);
        this.mCarAmpVolMemory = this.mProvider.getRecordInteger(SysProviderOpt.SYS_CAR_AMP_VOL_MEMORY_KEY, 0);
        if (this.mbPlugHotSeat) {
            this.mCarAirState.bLeftSeatHotLevel = this.mProvider.getRecordInteger(SysProviderOpt.SET_PLUGIN_LEFT_HOT_SET, 0);
            this.mCarAirState.bRightSeatHotLevel = this.mProvider.getRecordInteger(SysProviderOpt.SET_PLUGIN_RIGHT_HOT_SET, 0);
        }
        Log.i(TAG, "mbPlugHotSeat: " + this.mbPlugHotSeat + "|" + this.mbPlugHotSeat);
        this.mSystemTitleHeight = mApp.getStatusBarHeight();
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 30;
        iArr[2] = 60;
        iArr[3] = 90;
        iArr[4] = 110;
        int[] iArr2 = this.iRadarArray1;
        iArr2[0] = 0;
        iArr2[1] = 30;
        iArr2[2] = 80;
        iArr2[3] = 150;
        int[] iArr3 = this.iRadarArray2;
        iArr3[0] = 160;
        iArr3[1] = 80;
        iArr3[2] = 150;
        int[] iArr4 = this.iRadarArray3;
        iArr4[0] = 160;
        iArr4[1] = 20;
        iArr4[2] = 40;
        iArr4[3] = 60;
        iArr4[4] = 80;
        iArr4[5] = 100;
        iArr4[6] = 120;
        iArr4[7] = 140;
        iArr4[8] = 150;
        this.mCarAirClickWithVoice = new CarAirClickWithVoice(this.mContext);
        CanbusRecDataService.setOnCanProcessCmd(this);
        startProcessCmdThread();
        registerReceiver();
        initCarAirWnd();
        if (this.mAirSupplierID == 11 && ((i2 = this.mCarType) == 30 || i2 == 31)) {
            initCarSrcWnd();
        }
        this.mHandler.sendEmptyMessageDelayed(WHAT_CHECK_CYT_VERSION_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CROWNOLD_AMP_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_TIMER_SEND_CAR_TYPE_TACOMA_DSBUS, 2000L);
        int i3 = this.mLogoType;
        if (i3 == 193 || i3 == 192) {
            SendCmdLstToCanbus(new byte[]{Golf7CanService.DT_GOLF7_UNIT_INFOR, 1, 107});
        }
        this.mHandler.sendEmptyMessageDelayed(4160, 2000L);
        if (this.mCustomerType == 13) {
            int i4 = this.mCarType;
        }
        int i5 = this.mAirSupplierID;
        if ((i5 == 25 && ((i = this.mLogoType) == 136 || i == 138 || i == 137)) || i5 == 12 || i5 == 26) {
            GPSMonitors gPSMonitors = new GPSMonitors();
            this.mGPSMonitor = gPSMonitors;
            gPSMonitors.GPSMonitor(this.mContext);
        }
        this.mConfiguration = new Configuration(this.mContext.getResources().getConfiguration());
        if (this.mAirSupplierID == 5) {
            this.mIsXFYCanBox = true;
        } else {
            this.mIsXFYCanBox = false;
        }
    }

    @Override // com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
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

    @Override // com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void setAccSleepStatus(int iStatus) {
        Log.i(TAG, "setAccSleepStatus = " + iStatus);
        if (iStatus == 1) {
            bFirstPowerOn = true;
            bFirstRecAir = true;
            this.bAccAnimStatus = true;
            SendCmdLstToCanbus(new byte[]{-127, 1, 1});
            SendCmdLstToCanbus(new byte[]{-119, 1, 3});
            SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            this.mHandler.removeMessages(WHAT_SEND_CROWNOLD_AMP_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CROWNOLD_AMP_EVT, 3500L);
            this.mHandler.removeMessages(WHAT_TIMER_SEND_CAR_TYPE_TACOMA_DSBUS);
            this.mHandler.sendEmptyMessageDelayed(WHAT_TIMER_SEND_CAR_TYPE_TACOMA_DSBUS, 3000L);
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
        Message messageObtainMessage = this.mHandler.obtainMessage();
        messageObtainMessage.what = WHAT_CAN_CAR_CONSOLE_EVT;
        messageObtainMessage.arg1 = 0;
        this.mHandler.sendMessage(messageObtainMessage);
    }

    @Override // com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void processCmd(byte[] byData) {
        Log.i(TAG, "***CAMRY CAN processCmd***: " + EventUtils.bytesToHexString(byData));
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
        }
    }

    private void initCarSrcWnd() {
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        this.mWidth = this.wm.getDefaultDisplay().getWidth();
        this.mHeight = this.wm.getDefaultDisplay().getHeight() - this.mSystemTitleHeight;
        this.wmCarSrcParams.type = 2003;
        this.wmCarSrcParams.format = 1;
        this.wmCarSrcParams.flags = EventUtils.CARTYPE_MASERATI_LEVANTE;
        this.wmCarSrcParams.gravity = 51;
        this.wmCarSrcParams.x = 104;
        this.wmCarSrcParams.y = EventUtils.CARTYPE_LEXUS_GX;
        this.wmCarSrcParams.width = 543;
        this.wmCarSrcParams.height = EventUtils.CARTYPE_VINFAST;
        this.mCarSrcView = View.inflate(this.mContext, R.layout.zxw_car_qx60_src_msg, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkTopActivtySrcChange() {
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) this.mContext.getSystemService("activity")).getRunningTasks(1);
        String className = (runningTasks == null || runningTasks.size() <= 0) ? "" : runningTasks.get(0).topActivity.getClassName();
        this.mHandler.sendEmptyMessageDelayed(4103, 1000L);
        if (className != null) {
            if (className.startsWith("com.android.atslcarconsole.MainActivity")) {
                hideCarSrcWnd();
            } else {
                showCarSrcWnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCarSrcWnd() {
        View view;
        if (this.mIsCarSrcShow) {
            return;
        }
        WindowManager windowManager = this.wm;
        if (windowManager != null && (view = this.mCarSrcView) != null) {
            windowManager.addView(view, this.wmCarSrcParams);
        }
        this.mIsCarSrcShow = true;
        this.mHandler.sendEmptyMessageAtTime(4103, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideCarSrcWnd() {
        View view;
        if (this.mIsCarSrcShow) {
            this.mHandler.removeMessages(4103);
            WindowManager windowManager = this.wm;
            if (windowManager != null && (view = this.mCarSrcView) != null) {
                windowManager.removeView(view);
            }
            this.mIsCarSrcShow = false;
        }
    }

    private void initCarAirWnd() {
        int i;
        Log.i(TAG, "initCarAirWnd: " + this.mLogoType);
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
        Log.i(TAG, "mSystemTitleHeight = " + this.mSystemTitleHeight);
        this.wm.getDefaultDisplay().getMetrics(displayMetrics);
        Log.i(TAG, "width = " + displayMetrics.widthPixels + ", height = " + displayMetrics.heightPixels);
        Log.i(TAG, "width = " + this.wm.getDefaultDisplay().getWidth() + ", height = " + this.wm.getDefaultDisplay().getHeight());
        this.mWidth = this.wm.getDefaultDisplay().getWidth();
        this.mHeight = this.wm.getDefaultDisplay().getHeight() - this.mSystemTitleHeight;
        this.mUserHeight = this.wm.getDefaultDisplay().getHeight();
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
        if (i2 == 44) {
            if (this.mLogoType == 147) {
                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_ruizhi_old, null);
            } else {
                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_ruizhi_air, null);
            }
        } else if (i2 == 21 || i2 == 24 || i2 == 168) {
            int i3 = this.mLogoType;
            if (i3 == 166 || i3 == 167) {
                SysProviderOpt sysProviderOpt = this.mProvider;
                if (sysProviderOpt != null) {
                    sysProviderOpt.setRecordDefaultValue(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                }
                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_camry_low, null);
            } else {
                this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_prado_with_seathot_nanoe_lo, null);
            }
        } else {
            int i4 = this.mLogoType;
            if (i4 == 73 || i4 == 74 || i2 == 23 || i2 == 170 || i2 == 169 || i2 == 22 || i2 == 25) {
                if (i4 == 25) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_prado_with_seathot_nanoe, null);
                } else if (i4 == 22) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_kuluze_air_mid, null);
                } else if (this.mLandCruiserYear == 2 && i4 == 74) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_cruiser_air_hi_with_rearair, null);
                } else {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_prado_with_seathot_nanoe, null);
                }
            } else if (i4 == 75) {
                if (this.mLandCruiserYear == 2 && i4 == 75) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_cruiser_air_hi_with_rearair_hi, null);
                } else {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_kuluze_h_h, null);
                }
            } else if (i2 == 31 || i2 == 30) {
                if (i4 == 35 || i4 == 33 || i4 == 34 || i4 == 36 || i4 == 37) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_qx50_air_low_for_xbs, null);
                } else {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_qx50_air_low, null);
                }
            } else if (i2 == 80 || i2 == 81) {
                int i5 = this.mAirSupplierID;
                this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_huangguan_hi, null);
            } else if (i2 == 223) {
                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_lkss_gs300_low, null);
            } else if (i2 == 226 || i2 == 227) {
                this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_13_crown_air, null);
            } else if (i2 == 231 || i2 == 246) {
                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_lexus_air, null);
            } else if (i2 == 236) {
                this.bMoveFanlevelPosition = false;
                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_chevrolet_s10, null);
            } else if (i2 == 235) {
                this.bMoveFanlevelPosition = false;
                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_isuzu, null);
            } else if (i2 == 233) {
                this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_toyota_tundra_10_lo, null);
            } else if (i2 == 234) {
                this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_toyota_tundra_10_hi, null);
            } else if (i2 == 241 || i2 == 249 || i2 == 252) {
                if (i4 == 80 || i4 == 81) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_huangguan_10_td, null);
                } else {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_cruiser100, null);
                }
            } else if (i2 == 240) {
                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_cruiser100_lo, null);
            } else if (i2 == 277 || i2 == 333 || i2 == 339) {
                if (i2 == 277 && this.mCustomerType == 53 && ((i = this.mAirSupplierID) == 26 || i == 12)) {
                    if (this.mCarYear == 1) {
                        if (this.mUINumber == 137) {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_tacoma_xp_lo_siyi_ui4, null);
                        } else {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_tacoma_xp_siyi_lo, null);
                        }
                    } else if (this.mUINumber == 137) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_tacoma_xp_siyi_ui4, null);
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_tacoma_xp_siyi, null);
                    }
                } else if (this.mCarYear == 1) {
                    if (this.mCustomerType == 53) {
                        if (this.mUINumber == 137) {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_tantu_lo_xp_siyi_ui4, null);
                        } else {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_tantu_lo_xp_siyi, null);
                        }
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_tantu_low, null);
                    }
                } else if (this.mCustomerType == 53) {
                    if (this.mUINumber == 137) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_tantu_xp_siyi_ui4, null);
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_tantu_xp_siyi, null);
                    }
                } else {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_tantu_hi, null);
                }
            } else {
                int i6 = this.mAirSupplierID;
                if (i6 == 11 && i2 == 350) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_cadillac_slr_wyd, null);
                } else if (i6 == 11 && i2 == 72) {
                    if (i4 == 234) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_toyota_tundra_10_hi_wyd, null);
                    } else if (this.mCarYear == 1 || i2 == 233) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_tantu_low, null);
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_tantu_hi, null);
                    }
                } else if (i4 == 214 || i4 == 253) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_lexus_lx570_air_4zone, null);
                } else if (i4 == 255) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_lexus_ls460, null);
                } else if (i2 == 182 || i2 == 183) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_highlander_air_hi, null);
                } else if (i2 == 84 || i2 == 85) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.u3_air_main, null);
                } else if (i2 == 98 || i2 == 97) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_daqie_with_seathot_cold, null);
                } else if (i2 == 180) {
                    if (i6 == 14) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_camry_low, null);
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_ruizhi_air, null);
                    }
                } else if (i4 == 192) {
                    int i7 = this.mFortunerYear;
                    if (i7 == 2 || i7 == 3) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_fortune_low_manual, null);
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_fortune_low, null);
                    }
                } else if (i4 == 193) {
                    if (i6 == 1 || i6 == 18) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_fortune_with_seathot_td, null);
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_fortune_with_seathot, null);
                    }
                } else if (i2 == 222) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_toyota_harrier, null);
                } else if (i4 == 137 || i4 == 138) {
                    if (i6 == 12) {
                        if (this.mCustomerType == 53) {
                            if (this.mUINumber == 137) {
                                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_tantu_xp_siyi_ui4, null);
                            } else {
                                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_tantu_xp_siyi, null);
                            }
                        } else if (i4 == 138) {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_tantu_with_seathot_seatcold_xp, null);
                        } else {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_xp_tantu, null);
                        }
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_tantu_with_seathot_seatcold, null);
                    }
                } else if (i4 == 136) {
                    if (i6 == 12) {
                        if (this.mCustomerType == 53) {
                            if (this.mUINumber == 137) {
                                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_tantu_lo_xp_siyi_ui4, null);
                            } else {
                                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_tantu_lo_xp_siyi, null);
                            }
                        } else {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_koleos_lo_lo, null);
                        }
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_koleos_lo_lo_2, null);
                    }
                } else if (i2 == 243 || i2 == 242) {
                    if (i6 == 18) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_alpha_air_hi_td, null);
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_cruiser_air_hi_with_rearair, null);
                    }
                } else if (i2 == 269) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_lc100, null);
                } else if (i2 == 279) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_lexus_ls430, null);
                } else if (i6 == 8 && (i2 == 126 || i2 == 127)) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_pajro_hsy, null);
                } else if (i2 == 103) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_sonata_low, null);
                } else if (i2 == 104 || i2 == 79) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_camry_low, null);
                } else if (i2 == 174 || i2 == 175) {
                    if (i4 == 125 || i4 == 124) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_haima_low, null);
                    } else if (i4 == 335) {
                        if (this.wm.getDefaultDisplay().getHeight() == 1155) {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.cs75_activity_air_main, null);
                        } else {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_cs95_with_seathot_hi, null);
                        }
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_camry_low, null);
                    }
                } else if (i2 == 43) {
                    if (i4 == 159 || i4 == 160 || i4 == 3500 || i4 == 3510) {
                        if (i4 == 159 || i4 == 3500) {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_daoqi_lo, null);
                        } else {
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_sonata_hi, null);
                        }
                    } else if (i4 == 305) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.yage7_air_main_layout, null);
                    } else if (i4 == 43 && !isLunarSetting()) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_camry_with_seathot_nanoe, null);
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_camry_with_seathot, null);
                    }
                } else if (i2 == 164 || i2 == 165 || i2 == 272) {
                    if (i4 == 189) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_is300_with_aqs, null);
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_es240_with_aqs, null);
                    }
                } else if (i2 == 285) {
                    if (this.mCarYear == 1) {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_camry_with_seathot, null);
                    } else {
                        this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_camry_low, null);
                    }
                } else if (i4 == 42 && this.mCarYear == 3) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_camry_low_09, null);
                } else {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_camry_low, null);
                }
            }
        }
        this.mCarAirView.setFocusable(true);
        this.mCarAirView.setFocusableInTouchMode(true);
        this.mCarAirView.requestFocus();
        this.mCarAirView.setOnKeyListener(new View.OnKeyListener() { // from class: com.szchoiceway.canbus.FengTian.CamryCan.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (keyCode != 4) {
                    return true;
                }
                CamryCan.this.mHandler.sendEmptyMessage(4097);
                return true;
            }
        });
        this.mCarAirView.setOnTouchListener(this.mMyTouchEvt);
        CarAirClickWithVoice carAirClickWithVoice = this.mCarAirClickWithVoice;
        if (carAirClickWithVoice != null) {
            carAirClickWithVoice.registerReceiver();
            this.mCarAirClickWithVoice.initCarAirKey(this.mCarAirView);
        }
        initCamryView();
    }

    /* JADX WARN: Code duplicated, block: B:273:0x0365  */
    /* JADX WARN: Code duplicated, block: B:275:0x036e  */
    /* JADX WARN: Code duplicated, block: B:277:0x0378  */
    /* JADX WARN: Code duplicated, block: B:281:0x038e  */
    /* JADX WARN: Code duplicated, block: B:283:0x0392  */
    /* JADX WARN: Code duplicated, block: B:287:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:294:0x0416 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:295:0x0418  */
    /* JADX WARN: Code duplicated, block: B:296:0x041a  */
    /* JADX WARN: Code duplicated, block: B:299:0x0420 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:300:0x0422  */
    /* JADX WARN: Code duplicated, block: B:301:0x0424  */
    /* JADX WARN: Code duplicated, block: B:304:0x042a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:305:0x042c  */
    /* JADX WARN: Code duplicated, block: B:306:0x042e  */
    /* JADX WARN: Code duplicated, block: B:309:0x0434 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:310:0x0436  */
    /* JADX WARN: Code duplicated, block: B:311:0x0438  */
    /* JADX WARN: Code duplicated, block: B:314:0x043e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:315:0x0440  */
    /* JADX WARN: Code duplicated, block: B:316:0x0442  */
    /* JADX WARN: Code duplicated, block: B:320:0x046c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:321:0x046e  */
    /* JADX WARN: Code duplicated, block: B:322:0x0470  */
    /* JADX WARN: Code duplicated, block: B:325:0x0476 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:326:0x0478  */
    /* JADX WARN: Code duplicated, block: B:327:0x047a  */
    /* JADX WARN: Code duplicated, block: B:330:0x0480 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:331:0x0482  */
    /* JADX WARN: Code duplicated, block: B:332:0x0484  */
    /* JADX WARN: Code duplicated, block: B:335:0x048a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:336:0x048c  */
    /* JADX WARN: Code duplicated, block: B:337:0x048e  */
    /* JADX WARN: Code duplicated, block: B:341:0x049d  */
    /* JADX WARN: Code duplicated, block: B:344:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:347:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:366:0x037c A[SYNTHETIC] */
    private void initCamryView() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int[] iArr;
        int i8;
        View viewFindViewById;
        ImageView imageView;
        ImageView imageView2;
        View viewFindViewById2;
        MediaInfoView mediaInfoView;
        SVGAImageView sVGAImageView;
        View viewFindViewById3;
        View viewFindViewById4;
        View viewFindViewById5;
        View viewFindViewById6;
        View viewFindViewById7;
        boolean recordBoolean;
        boolean recordBoolean2;
        boolean recordBoolean3;
        View viewFindViewById8;
        View viewFindViewById9;
        View viewFindViewById10;
        View viewFindViewById11;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        Log.i(TAG, "initCamryView start");
        View view = this.mCarAirView;
        if (view == null) {
            return;
        }
        this.mlytHighLanderRearAir = (RelativeLayout) view.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr2 = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnRWnd, R.id.btnRearLock, R.id.btnHuafen, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnFWndHot, R.id.btnManIcon, R.id.btnFWndDefrostSub, R.id.btnFanDownSub, R.id.btnFanMidSub, R.id.btnManIconSub, R.id.btnLeftSeatHot, R.id.btnRightSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatCold, R.id.btnBaiDong, R.id.btnDownMid, R.id.btnDownUp, R.id.btnAutoStartStop, R.id.btnESP, R.id.btnSnowMode, R.id.btnRunMode, R.id.btnNanoe, R.id.btnModeAdd, R.id.btnModeSub, R.id.btnRearAir, R.id.btnExitRearAir, R.id.btnSync};
        for (int i19 = 0; i19 < 34; i19++) {
            ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(iArr2[i19]);
            if (imageButton != null) {
                setImageButtonColor(imageButton, ContextCompat.getColor(this.mContext, this.mNightMode ? R.color.color_airBtn_normal_night : R.color.color_airBtn_normal));
            }
        }
        int i20 = 49;
        int[] iArr3 = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnRearLock, R.id.btnHuafen, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnRightSeatHot, R.id.btnFWndHot, R.id.btnFWndWiperHeat, R.id.btnLeftSeatCold, R.id.btnRightSeatCold, R.id.btnDownMid, R.id.btnDownUp, R.id.btnManIcon, R.id.btnManIconSub, R.id.btnBaiDong, R.id.btnAutoStartStop, R.id.btnESP, R.id.btnSnowMode, R.id.btnRunMode, R.id.btnNanoe, R.id.btnModeAdd, R.id.btnModeSub, R.id.btnMode, R.id.btnRearPower, R.id.btnRearAir, R.id.btnExitRearAir, R.id.btnRearManIcon, R.id.btnRearFanMid, R.id.btnRearFanDown, R.id.btnRearAuto, R.id.btnRearDual, R.id.btnRearManual, R.id.btnAQS, R.id.btnRearCool, R.id.btnRearHI_LO, R.id.btnRearviewMirrorHot, R.id.btnECOMode, R.id.btnSync, R.id.imgLeftSeatHot, R.id.imgRightSeatHot};
        int[] iArr4 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearRightAirAdd, R.id.btnRearRightAirSub};
        for (int i21 = 0; i21 < 12; i21++) {
            ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(iArr4[i21]);
            if (imageButton2 != null) {
                setImageButtonColor(imageButton2, ContextCompat.getColor(this.mContext, this.mNightMode ? R.color.color_airtext_normal_night : R.color.color_airtext_normal));
            }
        }
        int i22 = this.mCarType;
        if (i22 != 277 || ((i18 = this.mAirSupplierID) != 12 && i18 != 26)) {
            if (i22 == 1230 || i22 == 1240 || i22 == 30 || i22 == 31) {
                i = 8;
                if (this.mAirSupplierID == 11 && (i22 == 30 || i22 == 31)) {
                    for (int i23 = 0; i23 < 49; i23++) {
                        View viewFindViewById12 = this.mCarAirView.findViewById(iArr3[i23]);
                        if (viewFindViewById12 != null) {
                            viewFindViewById12.setOnClickListener(this.mVWClickEvt);
                        }
                    }
                    for (int i24 = 0; i24 < 12; i24++) {
                        View viewFindViewById13 = this.mCarAirView.findViewById(iArr4[i24]);
                        if (viewFindViewById13 != null) {
                            viewFindViewById13.setOnClickListener(this.mVWClickEvt);
                        }
                    }
                } else {
                    for (int i25 = 0; i25 < 49; i25++) {
                        View viewFindViewById14 = this.mCarAirView.findViewById(iArr3[i25]);
                        if (viewFindViewById14 != null) {
                            viewFindViewById14.setOnClickListener(this.mAtslClckEvt);
                        }
                    }
                    for (int i26 = 0; i26 < 12; i26++) {
                        View viewFindViewById15 = this.mCarAirView.findViewById(iArr4[i26]);
                        if (viewFindViewById15 != null) {
                            viewFindViewById15.setOnClickListener(this.mAtslClckEvt);
                        }
                    }
                }
            } else {
                if (i22 == 174 || i22 == 175) {
                    for (int i27 = 0; i27 < 49; i27++) {
                        View viewFindViewById16 = this.mCarAirView.findViewById(iArr3[i27]);
                        if (viewFindViewById16 != null) {
                            int i28 = this.mAirSupplierID;
                            if (i28 == 8) {
                                viewFindViewById16.setOnClickListener(this.mAtslClckEvt);
                            } else if (i28 == 1 || i28 == 18) {
                                viewFindViewById16.setOnClickListener(this.mCrownClickEvt);
                            } else {
                                viewFindViewById16.setOnClickListener(this.mCrownClickEvt);
                            }
                        }
                    }
                    for (int i29 = 0; i29 < 12; i29++) {
                        View viewFindViewById17 = this.mCarAirView.findViewById(iArr4[i29]);
                        if (viewFindViewById17 != null) {
                            int i30 = this.mAirSupplierID;
                            if (i30 == 8) {
                                viewFindViewById17.setOnClickListener(this.mAtslClckEvt);
                            } else if (i30 == 1 || i30 == 18) {
                                viewFindViewById17.setOnClickListener(this.mCrownClickEvt);
                            } else {
                                viewFindViewById17.setOnClickListener(this.mCrownClickEvt);
                            }
                        }
                    }
                } else if (i22 == 80 || i22 == 81 || i22 == 226 || i22 == 227 || ((i2 = this.mAirSupplierID) == 8 && (i22 == 126 || i22 == 127))) {
                    for (int i31 = 0; i31 < 49; i31++) {
                        View viewFindViewById18 = this.mCarAirView.findViewById(iArr3[i31]);
                        if (viewFindViewById18 != null) {
                            int i32 = this.mAirSupplierID;
                            if (i32 == 1 || i32 == 18) {
                                viewFindViewById18.setOnClickListener(this.mBnrCamryEvt);
                            } else {
                                viewFindViewById18.setOnClickListener(this.mCrownClickEvt);
                            }
                        }
                    }
                    for (int i33 = 0; i33 < 12; i33++) {
                        View viewFindViewById19 = this.mCarAirView.findViewById(iArr4[i33]);
                        if (viewFindViewById19 != null) {
                            int i34 = this.mAirSupplierID;
                            if (i34 == 1 || i34 == 18) {
                                viewFindViewById19.setOnClickListener(this.mBnrCamryEvt);
                            } else {
                                viewFindViewById19.setOnClickListener(this.mCrownClickEvt);
                            }
                        }
                    }
                } else if (i2 == 12 && ((i6 = this.mLogoType) == 136 || i6 == 138 || i6 == 137 || i6 == 182 || i6 == 183)) {
                    for (int i35 = 0; i35 < 49; i35++) {
                        View viewFindViewById20 = this.mCarAirView.findViewById(iArr3[i35]);
                        if (viewFindViewById20 != null) {
                            viewFindViewById20.setOnClickListener(this.mXPClickEvt);
                        }
                    }
                    for (int i36 = 0; i36 < 12; i36++) {
                        View viewFindViewById21 = this.mCarAirView.findViewById(iArr4[i36]);
                        if (viewFindViewById21 != null) {
                            viewFindViewById21.setOnClickListener(this.mXPClickEvt);
                        }
                    }
                } else if (i22 == 174 || i22 == 175) {
                    for (int i37 = 0; i37 < 49; i37++) {
                        View viewFindViewById22 = this.mCarAirView.findViewById(iArr3[i37]);
                        if (viewFindViewById22 != null) {
                            int i38 = this.mAirSupplierID;
                            if (i38 == 8) {
                                viewFindViewById22.setOnClickListener(this.mAtslClckEvt);
                            } else if (i38 == 1 || i38 == 18) {
                                viewFindViewById22.setOnClickListener(this.mCrownClickEvt);
                            } else {
                                viewFindViewById22.setOnClickListener(this.mCrownClickEvt);
                            }
                        }
                    }
                    for (int i39 = 0; i39 < 12; i39++) {
                        View viewFindViewById23 = this.mCarAirView.findViewById(iArr4[i39]);
                        if (viewFindViewById23 != null) {
                            int i40 = this.mAirSupplierID;
                            if (i40 == 8) {
                                viewFindViewById23.setOnTouchListener(this.mAtslClckEvt);
                            } else if (i40 == 1 || i40 == 18) {
                                viewFindViewById23.setOnClickListener(this.mCrownClickEvt);
                            } else {
                                viewFindViewById23.setOnClickListener(this.mCrownClickEvt);
                            }
                        }
                    }
                } else {
                    int i41 = 0;
                    while (true) {
                        i3 = 14;
                        if (i41 >= i20) {
                            break;
                        }
                        View viewFindViewById24 = this.mCarAirView.findViewById(iArr3[i41]);
                        if (viewFindViewById24 != null) {
                            int i42 = this.mAirSupplierID;
                            if (i42 == 1 || i42 == 17 || i42 == 18 || ((i42 == 11 && ((i5 = this.mCarType) == 277 || i5 == 333 || i5 == 339 || i5 == 350)) || i42 == 14 || ((i42 == 11 && this.mCarType == 72) || i42 == 25))) {
                                viewFindViewById24.setOnClickListener(this.mBnrCamryEvt);
                            } else {
                                viewFindViewById24.setOnClickListener(this.mVWClickEvt);
                            }
                        }
                        i41++;
                        i20 = 49;
                    }
                    int i43 = 0;
                    int i44 = 12;
                    while (i43 < i44) {
                        View viewFindViewById25 = this.mCarAirView.findViewById(iArr4[i43]);
                        if (viewFindViewById25 != null) {
                            int i45 = this.mAirSupplierID;
                            if (i45 != 1 && i45 != 17 && i45 != 18 && ((i45 != 11 || ((i4 = this.mCarType) != 277 && i4 != 333 && i4 != 339 && i4 != 350)) && i45 != i3)) {
                                if (i45 != 11 || this.mCarType != 72) {
                                    if (i45 != 25) {
                                        viewFindViewById25.setOnClickListener(this.mVWClickEvt);
                                    }
                                }
                                viewFindViewById25.setOnClickListener(this.mBnrCamryEvt);
                            }
                            viewFindViewById25.setOnClickListener(this.mBnrCamryEvt);
                        }
                        i43++;
                        i44 = 12;
                        i3 = 14;
                    }
                }
                i = 8;
            }
            i7 = this.mLogoType;
            if (i7 != 214 || i7 == 253) {
                iArr = new int[]{R.id.btnFWndDefrost, R.id.btnFanDown, R.id.btnFanMid};
                for (i8 = 0; i8 < 3; i8++) {
                    viewFindViewById = this.mCarAirView.findViewById(iArr[i8]);
                    if (viewFindViewById != null) {
                        viewFindViewById.setClickable(false);
                    }
                }
            }
            imageView = (ImageView) this.mCarAirView.findViewById(R.id.imgCarAirAmin);
            this.mimgCarAirAmin = imageView;
            if (imageView != null) {
                if (this.bYouTaiCar) {
                    imageView.setScaleX(-1.0f);
                }
                this.mimgCarAirAmin.clearAnimation();
            }
            imageView2 = (ImageView) this.mCarAirView.findViewById(R.id.imgCarAirBlowAmin);
            this.mimgCarAirBlowAmin = imageView2;
            if (imageView2 != null) {
                imageView2.clearAnimation();
                this.mimgCarAirBlowAmin.setImageResource(R.drawable.car_air_blow_anim);
                this.mAnimAirBlowDrawable = (AnimationDrawable) this.mimgCarAirBlowAmin.getDrawable();
            }
            if (mApp.getmCustomerType() == 53 && this.mProvider != null) {
                viewFindViewById3 = this.mCarAirView.findViewById(R.id.btnWheelHot);
                viewFindViewById4 = this.mCarAirView.findViewById(R.id.btnLeftSeatHot);
                viewFindViewById5 = this.mCarAirView.findViewById(R.id.btnLeftSeatCold);
                viewFindViewById6 = this.mCarAirView.findViewById(R.id.btnRightSeatHot);
                viewFindViewById7 = this.mCarAirView.findViewById(R.id.btnRightSeatCold);
                recordBoolean = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_WHEEL_HOT_KEY, false);
                recordBoolean2 = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_HOT_KEY, false);
                recordBoolean3 = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_COLD_KEY, false);
                if (viewFindViewById3 != null) {
                    if (recordBoolean) {
                        i17 = 0;
                    } else {
                        i17 = 4;
                    }
                    viewFindViewById3.setVisibility(i17);
                }
                if (viewFindViewById4 != null) {
                    if (recordBoolean2) {
                        i16 = 0;
                    } else {
                        i16 = i;
                    }
                    viewFindViewById4.setVisibility(i16);
                }
                if (viewFindViewById6 != null) {
                    if (recordBoolean2) {
                        i15 = 0;
                    } else {
                        i15 = i;
                    }
                    viewFindViewById6.setVisibility(i15);
                }
                if (viewFindViewById5 != null) {
                    if (recordBoolean3) {
                        i14 = 0;
                    } else {
                        i14 = i;
                    }
                    viewFindViewById5.setVisibility(i14);
                }
                if (viewFindViewById7 != null) {
                    if (recordBoolean3) {
                        i13 = 0;
                    } else {
                        i13 = i;
                    }
                    viewFindViewById7.setVisibility(i13);
                }
                viewFindViewById8 = this.mCarAirView.findViewById(R.id.vwLeftSeatHot);
                viewFindViewById9 = this.mCarAirView.findViewById(R.id.vwLeftSeatCold);
                viewFindViewById10 = this.mCarAirView.findViewById(R.id.vwRightSeatHot);
                viewFindViewById11 = this.mCarAirView.findViewById(R.id.vwRightSeatCold);
                if (viewFindViewById8 != null) {
                    if (recordBoolean2) {
                        i12 = 0;
                    } else {
                        i12 = i;
                    }
                    viewFindViewById8.setVisibility(i12);
                }
                if (viewFindViewById10 != null) {
                    if (recordBoolean2) {
                        i11 = 0;
                    } else {
                        i11 = i;
                    }
                    viewFindViewById10.setVisibility(i11);
                }
                if (viewFindViewById9 != null) {
                    if (recordBoolean3) {
                        i10 = 0;
                    } else {
                        i10 = i;
                    }
                    viewFindViewById9.setVisibility(i10);
                }
                if (viewFindViewById11 != null) {
                    if (recordBoolean3) {
                        i9 = 0;
                    } else {
                        i9 = i;
                    }
                    viewFindViewById11.setVisibility(i9);
                }
            }
            viewFindViewById2 = this.mCarAirView.findViewById(R.id.vwTouchHook);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
                viewFindViewById2.setOnTouchListener(this);
            }
            mediaInfoView = (MediaInfoView) this.mCarAirView.findViewById(R.id.vwMediaInfo);
            this.mVwMediaInfo = mediaInfoView;
            if (mediaInfoView != null) {
                mediaInfoView.startMediaInfo(mApp);
            }
            sVGAImageView = (SVGAImageView) this.mCarAirView.findViewById(R.id.Svga_CarAirBlow);
            this.mSvgaCarAirBlow = sVGAImageView;
            if (sVGAImageView != null) {
                sVGAImageView.setClearsAfterStop(true);
            }
            Log.i(TAG, "initCamryView end");
        }
        for (int i46 = 0; i46 < 49; i46++) {
            View viewFindViewById26 = this.mCarAirView.findViewById(iArr3[i46]);
            if (viewFindViewById26 != null) {
                if (this.mCarYear == 1) {
                    viewFindViewById26.setOnClickListener(this.mDSBusClickEvt);
                } else {
                    viewFindViewById26.setOnClickListener(this.mXPClickEvt);
                }
            }
        }
        for (int i47 = 0; i47 < 12; i47++) {
            View viewFindViewById27 = this.mCarAirView.findViewById(iArr4[i47]);
            if (viewFindViewById27 != null) {
                if (this.mCarYear == 1) {
                    viewFindViewById27.setOnClickListener(this.mDSBusClickEvt);
                } else {
                    viewFindViewById27.setOnClickListener(this.mXPClickEvt);
                }
            }
        }
        i = 8;
        i7 = this.mLogoType;
        if (i7 != 214) {
            iArr = new int[]{R.id.btnFWndDefrost, R.id.btnFanDown, R.id.btnFanMid};
            while (i8 < 3) {
                viewFindViewById = this.mCarAirView.findViewById(iArr[i8]);
                if (viewFindViewById != null) {
                    viewFindViewById.setClickable(false);
                }
            }
        } else {
            iArr = new int[]{R.id.btnFWndDefrost, R.id.btnFanDown, R.id.btnFanMid};
            while (i8 < 3) {
                viewFindViewById = this.mCarAirView.findViewById(iArr[i8]);
                if (viewFindViewById != null) {
                    viewFindViewById.setClickable(false);
                }
            }
        }
        imageView = (ImageView) this.mCarAirView.findViewById(R.id.imgCarAirAmin);
        this.mimgCarAirAmin = imageView;
        if (imageView != null) {
            if (this.bYouTaiCar) {
                imageView.setScaleX(-1.0f);
            }
            this.mimgCarAirAmin.clearAnimation();
        }
        imageView2 = (ImageView) this.mCarAirView.findViewById(R.id.imgCarAirBlowAmin);
        this.mimgCarAirBlowAmin = imageView2;
        if (imageView2 != null) {
            imageView2.clearAnimation();
            this.mimgCarAirBlowAmin.setImageResource(R.drawable.car_air_blow_anim);
            this.mAnimAirBlowDrawable = (AnimationDrawable) this.mimgCarAirBlowAmin.getDrawable();
        }
        if (mApp.getmCustomerType() == 53) {
            viewFindViewById3 = this.mCarAirView.findViewById(R.id.btnWheelHot);
            viewFindViewById4 = this.mCarAirView.findViewById(R.id.btnLeftSeatHot);
            viewFindViewById5 = this.mCarAirView.findViewById(R.id.btnLeftSeatCold);
            viewFindViewById6 = this.mCarAirView.findViewById(R.id.btnRightSeatHot);
            viewFindViewById7 = this.mCarAirView.findViewById(R.id.btnRightSeatCold);
            recordBoolean = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_WHEEL_HOT_KEY, false);
            recordBoolean2 = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_HOT_KEY, false);
            recordBoolean3 = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_COLD_KEY, false);
            if (viewFindViewById3 != null) {
                if (recordBoolean) {
                    i17 = 0;
                } else {
                    i17 = 4;
                }
                viewFindViewById3.setVisibility(i17);
            }
            if (viewFindViewById4 != null) {
                if (recordBoolean2) {
                    i16 = 0;
                } else {
                    i16 = i;
                }
                viewFindViewById4.setVisibility(i16);
            }
            if (viewFindViewById6 != null) {
                if (recordBoolean2) {
                    i15 = 0;
                } else {
                    i15 = i;
                }
                viewFindViewById6.setVisibility(i15);
            }
            if (viewFindViewById5 != null) {
                if (recordBoolean3) {
                    i14 = 0;
                } else {
                    i14 = i;
                }
                viewFindViewById5.setVisibility(i14);
            }
            if (viewFindViewById7 != null) {
                if (recordBoolean3) {
                    i13 = 0;
                } else {
                    i13 = i;
                }
                viewFindViewById7.setVisibility(i13);
            }
            viewFindViewById8 = this.mCarAirView.findViewById(R.id.vwLeftSeatHot);
            viewFindViewById9 = this.mCarAirView.findViewById(R.id.vwLeftSeatCold);
            viewFindViewById10 = this.mCarAirView.findViewById(R.id.vwRightSeatHot);
            viewFindViewById11 = this.mCarAirView.findViewById(R.id.vwRightSeatCold);
            if (viewFindViewById8 != null) {
                if (recordBoolean2) {
                    i12 = 0;
                } else {
                    i12 = i;
                }
                viewFindViewById8.setVisibility(i12);
            }
            if (viewFindViewById10 != null) {
                if (recordBoolean2) {
                    i11 = 0;
                } else {
                    i11 = i;
                }
                viewFindViewById10.setVisibility(i11);
            }
            if (viewFindViewById9 != null) {
                if (recordBoolean3) {
                    i10 = 0;
                } else {
                    i10 = i;
                }
                viewFindViewById9.setVisibility(i10);
            }
            if (viewFindViewById11 != null) {
                if (recordBoolean3) {
                    i9 = 0;
                } else {
                    i9 = i;
                }
                viewFindViewById11.setVisibility(i9);
            }
        }
        viewFindViewById2 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(0);
            viewFindViewById2.setOnTouchListener(this);
        }
        mediaInfoView = (MediaInfoView) this.mCarAirView.findViewById(R.id.vwMediaInfo);
        this.mVwMediaInfo = mediaInfoView;
        if (mediaInfoView != null) {
            mediaInfoView.startMediaInfo(mApp);
        }
        sVGAImageView = (SVGAImageView) this.mCarAirView.findViewById(R.id.Svga_CarAirBlow);
        this.mSvgaCarAirBlow = sVGAImageView;
        if (sVGAImageView != null) {
            sVGAImageView.setClearsAfterStop(true);
        }
        Log.i(TAG, "initCamryView end");
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        Log.i(TAG, "dispatchKeyEvent event = " + event);
        return super.dispatchKeyEvent(event);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (v.getId() == R.id.vwTouchHook) {
            if (this.mCustomerType == 53) {
                setAirDelayTimeOut();
            } else {
                this.mHandler.removeMessages(4097);
                this.mHandler.sendEmptyMessageDelayed(4097, 12000L);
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
        v.getId();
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

    class AtslClickEvent implements View.OnClickListener, View.OnTouchListener {
        AtslClickEvent() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                switch (v.getId()) {
                    case R.id.btnFanAdd /* -1609954818 */:
                        CamryCan.this.sendAirKey(10);
                        break;
                    case R.id.btnFanSub /* -1609954813 */:
                        CamryCan.this.sendAirKey(9);
                        break;
                    case R.id.btnLeftAirAdd /* -1609954741 */:
                        CamryCan.this.sendAirKey(3);
                        break;
                    case R.id.btnLeftAirSub /* -1609954740 */:
                        CamryCan.this.sendAirKey(2);
                        break;
                    case R.id.btnManIcon /* -1609954713 */:
                        CamryCan.this.sendAirKey(7);
                        break;
                    case R.id.btnRightAirAdd /* -1609954486 */:
                        if (CamryCan.this.mCarType == 17) {
                            CamryCan.this.sendAirKey(3);
                        } else {
                            CamryCan.this.sendAirKey(5);
                        }
                        break;
                    case R.id.btnRightAirSub /* -1609954485 */:
                        if (CamryCan.this.mCarType == 17) {
                            CamryCan.this.sendAirKey(2);
                        } else {
                            CamryCan.this.sendAirKey(4);
                        }
                        break;
                }
            } else if (event.getAction() == 1) {
                switch (v.getId()) {
                    case R.id.btnFanAdd /* -1609954818 */:
                    case R.id.btnFanSub /* -1609954813 */:
                    case R.id.btnLeftAirAdd /* -1609954741 */:
                    case R.id.btnLeftAirSub /* -1609954740 */:
                    case R.id.btnManIcon /* -1609954713 */:
                    case R.id.btnRightAirAdd /* -1609954486 */:
                    case R.id.btnRightAirSub /* -1609954485 */:
                        CamryCan.this.sendAirKey(0);
                        break;
                    default:
                        CamryCan.this.sendCarKey(0);
                        break;
                }
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    CamryCan.this.sendAirKey(23);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    CamryCan.this.sendAirKey(24);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnAQS /* -1609955061 */:
                    CamryCan.this.sendAirKey(26);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    CamryCan.this.sendAirKey(21);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    CamryCan.this.sendAirKey(25);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnDual /* -1609954843 */:
                case R.id.btnSync /* -1609954411 */:
                    CamryCan.this.sendAirKey(16);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    if (CamryCan.this.mCarType != 31 && CamryCan.this.mCarType != 30) {
                        CamryCan.this.sendAirKey(6);
                        CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                        break;
                    }
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    if (CamryCan.this.mCarType != 174 && CamryCan.this.mCarType != 175) {
                        if (CamryCan.this.mCarType == 31 || CamryCan.this.mCarType == 30) {
                            CamryCan.this.sendAirKey(6);
                            CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                        } else {
                            CamryCan.this.sendAirKey(19);
                            CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                        }
                    } else {
                        CamryCan.this.sendAirKey(6);
                        CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    }
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    CamryCan.this.sendAirKey(10);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    CamryCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    if (CamryCan.this.mCarType != 31 && CamryCan.this.mCarType != 30) {
                        CamryCan.this.sendAirKey(8);
                        CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                        break;
                    }
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    if (CamryCan.this.mCarType != 31 && CamryCan.this.mCarType != 30) {
                        CamryCan.this.sendAirKey(7);
                        CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                        break;
                    }
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    CamryCan.this.sendAirKey(9);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    CamryCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    CamryCan.this.sendAirKey(3);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    CamryCan.this.sendAirKey(2);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    CamryCan.this.sendAirKey(12);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                case R.id.imgLeftSeatHot /* -1609953803 */:
                    CamryCan.this.sendAirKey(11);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    CamryCan.this.sendAirKey(7);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    CamryCan.this.sendAirKey(1);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    CamryCan.this.sendAirKey(20);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (CamryCan.this.mCarType == 17) {
                        CamryCan.this.sendAirKey(3);
                    } else {
                        CamryCan.this.sendAirKey(5);
                    }
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (CamryCan.this.mCarType == 17) {
                        CamryCan.this.sendAirKey(2);
                    } else {
                        CamryCan.this.sendAirKey(4);
                    }
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    CamryCan.this.sendAirKey(14);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                case R.id.imgRightSeatHot /* -1609953762 */:
                    CamryCan.this.sendAirKey(13);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
            }
        }
    }

    class VWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        VWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() != 0) {
                if (CamryCan.this.mBtnDelLongClick != null) {
                    return CamryCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                }
                return false;
            }
            if (CamryCan.this.mBtnDelLongClick != null) {
                CamryCan.this.mBtnDelLongClick.exitThread();
                CamryCan.this.mBtnDelLongClick = null;
            }
            CamryCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
            CamryCan.this.mBtnDelLongClick.setView(v, this, this);
            CamryCan.this.mBtnDelLongClick.start();
            CamryCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    CamryCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    CamryCan.this.sendVWAirKey(39);
                    break;
                case R.id.btnAQS /* -1609955061 */:
                    if (CamryCan.this.mAirSupplierID == 11) {
                        if (CamryCan.this.mCarType == 30 || CamryCan.this.mCarType == 31) {
                            CamryCan.this.sendVWAirKey(42);
                        }
                    }
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    CamryCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    CamryCan.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                case R.id.btnSync /* -1609954411 */:
                    CamryCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    CamryCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    if (CamryCan.this.mIsXFYCanBox) {
                        if (CamryCan.this.mLogoType == 3310) {
                            CamryCan.this.sendVWAirKey(3);
                        } else {
                            CamryCan.this.sendVWAirKey(38);
                        }
                    } else if (CamryCan.this.mAirSupplierID == 11 && (CamryCan.this.mCarType == 30 || CamryCan.this.mCarType == 31)) {
                        CamryCan.this.sendVWAirKey(38);
                    } else {
                        CamryCan.this.sendVWAirKey(3);
                    }
                    break;
                case R.id.btnFWndWiperHeat /* -1609954822 */:
                    CamryCan.this.sendVWAirKey(49);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    CamryCan.this.sendVWAirKey(20);
                    CamryCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    if (CamryCan.this.mCarType != 44) {
                        if (CamryCan.this.mLogoType == 3310) {
                            CamryCan.this.sendVWAirKey(31);
                        } else {
                            CamryCan.this.sendVWAirKey(36);
                        }
                    } else {
                        CamryCan.this.sendVWAirKey(17);
                    }
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    if (CamryCan.this.mLogoType == 3310) {
                        CamryCan.this.sendVWAirKey(29);
                    } else {
                        CamryCan.this.sendVWAirKey(17);
                    }
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    CamryCan.this.sendVWAirKey(21);
                    CamryCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    CamryCan.this.sendVWAirKey(15);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (CamryCan.this.mOulandCarType == 1 && (CamryCan.this.mCarType == 144 || CamryCan.this.mCarType == 143 || CamryCan.this.mCarType == 146 || CamryCan.this.mCarType == 145)) {
                        CamryCan.this.sendVWAirKey(11);
                    } else {
                        CamryCan.this.sendVWAirKey(9);
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if (CamryCan.this.mOulandCarType == 1 && (CamryCan.this.mCarType == 144 || CamryCan.this.mCarType == 143 || CamryCan.this.mCarType == 146 || CamryCan.this.mCarType == 145)) {
                        CamryCan.this.sendVWAirKey(12);
                    } else {
                        CamryCan.this.sendVWAirKey(10);
                    }
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    if (CamryCan.this.mAirSupplierID == 5 && (CamryCan.this.mCarType == 97 || CamryCan.this.mCarType == 98)) {
                        CamryCan.this.sendVWAirKey(50);
                    } else {
                        CamryCan.this.sendVWAirKey(45);
                    }
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                case R.id.imgLeftSeatHot /* -1609953803 */:
                    CamryCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    CamryCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnMode /* -1609954699 */:
                    CamryCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    if (CamryCan.this.mCarType == 1600 || CamryCan.this.mCarType == 1610) {
                        if (!CamryCan.this.mCarAirState.bAirOn) {
                            CamryCan.this.sendVWAirKey(20);
                        } else {
                            CamryCan.this.sendVWAirKey(1);
                        }
                    } else {
                        CamryCan.this.sendVWAirKey(1);
                    }
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    CamryCan.this.sendVWAirKey(4);
                    break;
                case R.id.btnRearAuto /* -1609954536 */:
                    int unused = CamryCan.this.mAirSupplierID;
                    break;
                case R.id.btnRearDual /* -1609954533 */:
                    int unused2 = CamryCan.this.mAirSupplierID;
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    if (CamryCan.this.mAirSupplierID == 5) {
                        CamryCan.this.sendVWAirKey(45);
                    }
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    if (CamryCan.this.mAirSupplierID == 5) {
                        CamryCan.this.sendVWAirKey(46);
                    }
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    CamryCan.this.sendVWAirKey(43);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    CamryCan.this.sendVWAirKey(44);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    CamryCan.this.sendVWAirKey(37);
                    break;
                case R.id.btnRearManIcon /* -1609954521 */:
                    if (CamryCan.this.mAirSupplierID == 5) {
                        CamryCan.this.sendVWAirKey(47);
                    }
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (CamryCan.this.mCarType == 8300 || CamryCan.this.mCarType == 8400 || CamryCan.this.mCarType == 84 || CamryCan.this.mCarType == 85 || CamryCan.this.mCarType == 334 || CamryCan.this.mLogoType == 136 || CamryCan.this.mLogoType == 3310) {
                        if (CamryCan.this.mCustomerType == 4 && CamryCan.this.mLogoType == 136) {
                            CamryCan.this.sendVWAirKey(11);
                        } else {
                            CamryCan.this.sendVWAirKey(9);
                        }
                    } else if (CamryCan.this.mOulandCarType == 1 && (CamryCan.this.mCarType == 144 || CamryCan.this.mCarType == 143 || CamryCan.this.mCarType == 146 || CamryCan.this.mCarType == 145)) {
                        CamryCan.this.sendVWAirKey(9);
                    } else {
                        CamryCan.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (CamryCan.this.mCarType == 8300 || CamryCan.this.mCarType == 8400 || CamryCan.this.mCarType == 84 || CamryCan.this.mCarType == 85 || CamryCan.this.mCarType == 334 || CamryCan.this.mLogoType == 136 || CamryCan.this.mLogoType == 3310) {
                        if (CamryCan.this.mCustomerType == 4 && CamryCan.this.mLogoType == 136) {
                            CamryCan.this.sendVWAirKey(12);
                        } else {
                            CamryCan.this.sendVWAirKey(10);
                        }
                    } else if (CamryCan.this.mOulandCarType == 1 && (CamryCan.this.mCarType == 144 || CamryCan.this.mCarType == 143 || CamryCan.this.mCarType == 146 || CamryCan.this.mCarType == 145)) {
                        CamryCan.this.sendVWAirKey(10);
                    } else {
                        CamryCan.this.sendVWAirKey(12);
                    }
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    if (CamryCan.this.mAirSupplierID == 5 && (CamryCan.this.mCarType == 97 || CamryCan.this.mCarType == 98)) {
                        CamryCan.this.sendVWAirKey(51);
                    } else {
                        CamryCan.this.sendVWAirKey(46);
                    }
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                case R.id.imgRightSeatHot /* -1609953762 */:
                    CamryCan.this.sendVWAirKey(14);
                    break;
                case R.id.chkManIcon /* -1609954200 */:
                    CamryCan.this.sendVWAirKey(17);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    CamryCan.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    CamryCan.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    CamryCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    CamryCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (CamryCan.this.mCarType == 8300 || CamryCan.this.mCarType == 8400 || CamryCan.this.mCarType == 84 || CamryCan.this.mCarType == 85 || CamryCan.this.mCarType == 334) {
                        CamryCan.this.sendVWAirKey(9);
                    } else {
                        CamryCan.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (CamryCan.this.mCarType == 8300 || CamryCan.this.mCarType == 8400 || CamryCan.this.mCarType == 84 || CamryCan.this.mCarType == 85 || CamryCan.this.mCarType == 334) {
                        CamryCan.this.sendVWAirKey(10);
                    } else {
                        CamryCan.this.sendVWAirKey(12);
                    }
                    break;
            }
            return false;
        }
    }

    class BnrCamryClickEvent implements View.OnClickListener, View.OnTouchListener {
        BnrCamryClickEvent() {
        }

        /* JADX WARN: Code duplicated, block: B:100:0x019e  */
        /* JADX WARN: Code duplicated, block: B:103:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:105:0x01ab  */
        /* JADX WARN: Code duplicated, block: B:106:0x01b1  */
        /* JADX WARN: Code duplicated, block: B:108:0x01b8  */
        /* JADX WARN: Code duplicated, block: B:109:0x01c1 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:110:0x01c3  */
        /* JADX WARN: Code duplicated, block: B:25:0x006a  */
        /* JADX WARN: Code duplicated, block: B:70:0x010d  */
        /* JADX WARN: Code duplicated, block: B:76:0x011b  */
        /* JADX WARN: Code duplicated, block: B:78:0x0126  */
        /* JADX WARN: Code duplicated, block: B:79:0x0148  */
        /* JADX WARN: Code duplicated, block: B:81:0x014e  */
        /* JADX WARN: Code duplicated, block: B:83:0x0159  */
        /* JADX WARN: Code duplicated, block: B:85:0x0163  */
        /* JADX WARN: Code duplicated, block: B:87:0x0169  */
        /* JADX WARN: Code duplicated, block: B:89:0x0171  */
        /* JADX WARN: Code duplicated, block: B:90:0x017c  */
        /* JADX WARN: Code duplicated, block: B:94:0x0181  */
        /* JADX WARN: Code duplicated, block: B:96:0x0189 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:97:0x018b  */
        /* JADX WARN: Code duplicated, block: B:99:0x0193  */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            int recordInteger;
            int i;
            int recordInteger2;
            int i2 = 4;
            int i3 = 3;
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    i2 = 10;
                    if (event.getAction() == 0) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            CamryCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage = CamryCan.this.mHandler.obtainMessage();
                            messageObtainMessage.what = 508;
                            messageObtainMessage.arg1 = i2;
                            messageObtainMessage.arg2 = 2;
                            CamryCan.this.mHandler.sendMessageDelayed(messageObtainMessage, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            if (CamryCan.this.mLogoType == 167) {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            } else if (i2 == 10) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger2 = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger2 = 0;
                                }
                                int i4 = recordInteger2 + 1;
                                CamryCan.this.sendBuickAirkey(56, (byte) (i4 <= 5 ? i4 : 5));
                            } else if (i2 == 9) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger = 0;
                                }
                                i = recordInteger - 1;
                                if (i < 0) {
                                    i = 0;
                                }
                                CamryCan.this.sendBuickAirkey(56, (byte) i);
                            } else {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            }
                            if (i2 == 9) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanSub);
                            } else if (i2 == 10) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanAdd);
                            }
                        }
                    }
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    i2 = 9;
                    if (event.getAction() == 0) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            CamryCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage2 = CamryCan.this.mHandler.obtainMessage();
                            messageObtainMessage2.what = 508;
                            messageObtainMessage2.arg1 = i2;
                            messageObtainMessage2.arg2 = 2;
                            CamryCan.this.mHandler.sendMessageDelayed(messageObtainMessage2, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            if (CamryCan.this.mLogoType == 167) {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            } else if (i2 == 10) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger2 = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger2 = 0;
                                }
                                int i5 = recordInteger2 + 1;
                                CamryCan.this.sendBuickAirkey(56, (byte) (i5 <= 5 ? i5 : 5));
                            } else if (i2 == 9) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger = 0;
                                }
                                i = recordInteger - 1;
                                if (i < 0) {
                                    i = 0;
                                }
                                CamryCan.this.sendBuickAirkey(56, (byte) i);
                            } else {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            }
                            if (i2 == 9) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanSub);
                            } else if (i2 == 10) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanAdd);
                            }
                        }
                    }
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (CamryCan.this.mChangeAirButtonOrder || (CamryCan.this.bYouTaiCarNew && (CamryCan.this.mCarType == 243 || CamryCan.this.mCarType == 242))) {
                        i3 = 5;
                    }
                    i2 = i3;
                    if (event.getAction() == 0) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            CamryCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage3 = CamryCan.this.mHandler.obtainMessage();
                            messageObtainMessage3.what = 508;
                            messageObtainMessage3.arg1 = i2;
                            messageObtainMessage3.arg2 = 2;
                            CamryCan.this.mHandler.sendMessageDelayed(messageObtainMessage3, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            if (CamryCan.this.mLogoType == 167) {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            } else if (i2 == 10) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger2 = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger2 = 0;
                                }
                                int i6 = recordInteger2 + 1;
                                CamryCan.this.sendBuickAirkey(56, (byte) (i6 <= 5 ? i6 : 5));
                            } else if (i2 == 9) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger = 0;
                                }
                                i = recordInteger - 1;
                                if (i < 0) {
                                    i = 0;
                                }
                                CamryCan.this.sendBuickAirkey(56, (byte) i);
                            } else {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            }
                            if (i2 == 9) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanSub);
                            } else if (i2 == 10) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanAdd);
                            }
                        }
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if (!CamryCan.this.mChangeAirButtonOrder && (!CamryCan.this.bYouTaiCarNew || (CamryCan.this.mCarType != 243 && CamryCan.this.mCarType != 242))) {
                        i2 = 2;
                    }
                    if (event.getAction() == 0) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            CamryCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage4 = CamryCan.this.mHandler.obtainMessage();
                            messageObtainMessage4.what = 508;
                            messageObtainMessage4.arg1 = i2;
                            messageObtainMessage4.arg2 = 2;
                            CamryCan.this.mHandler.sendMessageDelayed(messageObtainMessage4, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            if (CamryCan.this.mLogoType == 167) {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            } else if (i2 == 10) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger2 = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger2 = 0;
                                }
                                int i7 = recordInteger2 + 1;
                                CamryCan.this.sendBuickAirkey(56, (byte) (i7 <= 5 ? i7 : 5));
                            } else if (i2 == 9) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger = 0;
                                }
                                i = recordInteger - 1;
                                if (i < 0) {
                                    i = 0;
                                }
                                CamryCan.this.sendBuickAirkey(56, (byte) i);
                            } else {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            }
                            if (i2 == 9) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanSub);
                            } else if (i2 == 10) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanAdd);
                            }
                        }
                    }
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    i2 = 41;
                    if (event.getAction() == 0) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            CamryCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage5 = CamryCan.this.mHandler.obtainMessage();
                            messageObtainMessage5.what = 508;
                            messageObtainMessage5.arg1 = i2;
                            messageObtainMessage5.arg2 = 2;
                            CamryCan.this.mHandler.sendMessageDelayed(messageObtainMessage5, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            if (CamryCan.this.mLogoType == 167) {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            } else if (i2 == 10) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger2 = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger2 = 0;
                                }
                                int i8 = recordInteger2 + 1;
                                CamryCan.this.sendBuickAirkey(56, (byte) (i8 <= 5 ? i8 : 5));
                            } else if (i2 == 9) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger = 0;
                                }
                                i = recordInteger - 1;
                                if (i < 0) {
                                    i = 0;
                                }
                                CamryCan.this.sendBuickAirkey(56, (byte) i);
                            } else {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            }
                            if (i2 == 9) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanSub);
                            } else if (i2 == 10) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanAdd);
                            }
                        }
                    }
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    i2 = 40;
                    if (event.getAction() == 0) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            CamryCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage6 = CamryCan.this.mHandler.obtainMessage();
                            messageObtainMessage6.what = 508;
                            messageObtainMessage6.arg1 = i2;
                            messageObtainMessage6.arg2 = 2;
                            CamryCan.this.mHandler.sendMessageDelayed(messageObtainMessage6, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            if (CamryCan.this.mLogoType == 167) {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            } else if (i2 == 10) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger2 = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger2 = 0;
                                }
                                int i9 = recordInteger2 + 1;
                                CamryCan.this.sendBuickAirkey(56, (byte) (i9 <= 5 ? i9 : 5));
                            } else if (i2 == 9) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger = 0;
                                }
                                i = recordInteger - 1;
                                if (i < 0) {
                                    i = 0;
                                }
                                CamryCan.this.sendBuickAirkey(56, (byte) i);
                            } else {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            }
                            if (i2 == 9) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanSub);
                            } else if (i2 == 10) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanAdd);
                            }
                        }
                    }
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    i2 = 39;
                    if (event.getAction() == 0) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            CamryCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage7 = CamryCan.this.mHandler.obtainMessage();
                            messageObtainMessage7.what = 508;
                            messageObtainMessage7.arg1 = i2;
                            messageObtainMessage7.arg2 = 2;
                            CamryCan.this.mHandler.sendMessageDelayed(messageObtainMessage7, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            if (CamryCan.this.mLogoType == 167) {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            } else if (i2 == 10) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger2 = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger2 = 0;
                                }
                                int i10 = recordInteger2 + 1;
                                CamryCan.this.sendBuickAirkey(56, (byte) (i10 <= 5 ? i10 : 5));
                            } else if (i2 == 9) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger = 0;
                                }
                                i = recordInteger - 1;
                                if (i < 0) {
                                    i = 0;
                                }
                                CamryCan.this.sendBuickAirkey(56, (byte) i);
                            } else {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            }
                            if (i2 == 9) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanSub);
                            } else if (i2 == 10) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanAdd);
                            }
                        }
                    }
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    i2 = 38;
                    if (event.getAction() == 0) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            CamryCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage8 = CamryCan.this.mHandler.obtainMessage();
                            messageObtainMessage8.what = 508;
                            messageObtainMessage8.arg1 = i2;
                            messageObtainMessage8.arg2 = 2;
                            CamryCan.this.mHandler.sendMessageDelayed(messageObtainMessage8, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            if (CamryCan.this.mLogoType == 167) {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            } else if (i2 == 10) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger2 = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger2 = 0;
                                }
                                int i11 = recordInteger2 + 1;
                                CamryCan.this.sendBuickAirkey(56, (byte) (i11 <= 5 ? i11 : 5));
                            } else if (i2 == 9) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger = 0;
                                }
                                i = recordInteger - 1;
                                if (i < 0) {
                                    i = 0;
                                }
                                CamryCan.this.sendBuickAirkey(56, (byte) i);
                            } else {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            }
                            if (i2 == 9) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanSub);
                            } else if (i2 == 10) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanAdd);
                            }
                        }
                    }
                    break;
                case R.id.btnRearRightAirAdd /* -1609954513 */:
                    i2 = 66;
                    if (event.getAction() == 0) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            CamryCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage9 = CamryCan.this.mHandler.obtainMessage();
                            messageObtainMessage9.what = 508;
                            messageObtainMessage9.arg1 = i2;
                            messageObtainMessage9.arg2 = 2;
                            CamryCan.this.mHandler.sendMessageDelayed(messageObtainMessage9, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            if (CamryCan.this.mLogoType == 167) {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            } else if (i2 == 10) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger2 = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger2 = 0;
                                }
                                int i12 = recordInteger2 + 1;
                                CamryCan.this.sendBuickAirkey(56, (byte) (i12 <= 5 ? i12 : 5));
                            } else if (i2 == 9) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger = 0;
                                }
                                i = recordInteger - 1;
                                if (i < 0) {
                                    i = 0;
                                }
                                CamryCan.this.sendBuickAirkey(56, (byte) i);
                            } else {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            }
                            if (i2 == 9) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanSub);
                            } else if (i2 == 10) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanAdd);
                            }
                        }
                    }
                    break;
                case R.id.btnRearRightAirSub /* -1609954512 */:
                    i2 = 65;
                    if (event.getAction() == 0) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            CamryCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage10 = CamryCan.this.mHandler.obtainMessage();
                            messageObtainMessage10.what = 508;
                            messageObtainMessage10.arg1 = i2;
                            messageObtainMessage10.arg2 = 2;
                            CamryCan.this.mHandler.sendMessageDelayed(messageObtainMessage10, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            if (CamryCan.this.mLogoType == 167) {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            } else if (i2 == 10) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger2 = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger2 = 0;
                                }
                                int i13 = recordInteger2 + 1;
                                CamryCan.this.sendBuickAirkey(56, (byte) (i13 <= 5 ? i13 : 5));
                            } else if (i2 == 9) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger = 0;
                                }
                                i = recordInteger - 1;
                                if (i < 0) {
                                    i = 0;
                                }
                                CamryCan.this.sendBuickAirkey(56, (byte) i);
                            } else {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            }
                            if (i2 == 9) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanSub);
                            } else if (i2 == 10) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanAdd);
                            }
                        }
                    }
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (CamryCan.this.mCarType != 17 && CamryCan.this.mCarType != 71 && (CamryCan.this.mCarType != 334 ? !(CamryCan.this.mChangeAirButtonOrder || (CamryCan.this.bYouTaiCarNew && (CamryCan.this.mCarType == 243 || CamryCan.this.mCarType == 242))) : !(CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 18))) {
                        i3 = 5;
                    }
                    i2 = i3;
                    if (event.getAction() == 0) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            CamryCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage11 = CamryCan.this.mHandler.obtainMessage();
                            messageObtainMessage11.what = 508;
                            messageObtainMessage11.arg1 = i2;
                            messageObtainMessage11.arg2 = 2;
                            CamryCan.this.mHandler.sendMessageDelayed(messageObtainMessage11, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            if (CamryCan.this.mLogoType == 167) {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            } else if (i2 == 10) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger2 = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger2 = 0;
                                }
                                int i14 = recordInteger2 + 1;
                                CamryCan.this.sendBuickAirkey(56, (byte) (i14 <= 5 ? i14 : 5));
                            } else if (i2 == 9) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger = 0;
                                }
                                i = recordInteger - 1;
                                if (i < 0) {
                                    i = 0;
                                }
                                CamryCan.this.sendBuickAirkey(56, (byte) i);
                            } else {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            }
                            if (i2 == 9) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanSub);
                            } else if (i2 == 10) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanAdd);
                            }
                        }
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (CamryCan.this.mCarType == 17 || CamryCan.this.mCarType == 71 || (CamryCan.this.mCarType != 334 ? CamryCan.this.mChangeAirButtonOrder || (CamryCan.this.bYouTaiCarNew && (CamryCan.this.mCarType == 243 || CamryCan.this.mCarType == 242)) : CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 18)) {
                        i2 = 2;
                    }
                    if (event.getAction() == 0) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            CamryCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage12 = CamryCan.this.mHandler.obtainMessage();
                            messageObtainMessage12.what = 508;
                            messageObtainMessage12.arg1 = i2;
                            messageObtainMessage12.arg2 = 2;
                            CamryCan.this.mHandler.sendMessageDelayed(messageObtainMessage12, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CamryCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            if (CamryCan.this.mLogoType == 167) {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            } else if (i2 == 10) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger2 = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger2 = 0;
                                }
                                int i15 = recordInteger2 + 1;
                                CamryCan.this.sendBuickAirkey(56, (byte) (i15 <= 5 ? i15 : 5));
                            } else if (i2 == 9) {
                                if (CamryCan.this.mProvider != null) {
                                    recordInteger = CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0);
                                } else {
                                    recordInteger = 0;
                                }
                                i = recordInteger - 1;
                                if (i < 0) {
                                    i = 0;
                                }
                                CamryCan.this.sendBuickAirkey(56, (byte) i);
                            } else {
                                CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                            }
                            if (i2 == 9) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanSub);
                            } else if (i2 == 10) {
                                CamryCan.this.setRotateAnimStart(R.id.btnFanAdd);
                            }
                        }
                    }
                    break;
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            int i = 18;
            int i2 = 2;
            int i3 = 3;
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    CamryCan.this.sendBuickAirkey(23, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(23, (byte) 0);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    CamryCan.this.sendBuickAirkey(24, (byte) 1);
                    CamryCan.this.sendBuickAirkey(24, (byte) 0);
                    break;
                case R.id.btnAQS /* -1609955061 */:
                    if (CamryCan.this.mCarType == 165 || CamryCan.this.mCarType == 164 || CamryCan.this.mCarType == 285 || CamryCan.this.mCarType == 269 || CamryCan.this.mCarType == 272) {
                        CamryCan.this.sendBuickAirkey(25, (byte) 1);
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                        CamryCan.this.sendBuickAirkey(25, (byte) 0);
                    } else {
                        CamryCan.this.sendBuickAirkey(27, (byte) 1);
                        if (CamryCan.this.mLogoType == 167) {
                            try {
                                Thread.sleep(100L);
                            } catch (InterruptedException e3) {
                                e3.printStackTrace();
                            }
                        }
                        CamryCan.this.sendBuickAirkey(27, (byte) 0);
                    }
                    break;
                case R.id.btnAQSInout /* -1609955060 */:
                    CamryCan.this.sendBuickAirkey(25, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e4) {
                        e4.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    CamryCan.this.sendBuickAirkey(21, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e5) {
                        e5.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(21, (byte) 0);
                    break;
                case R.id.btnAutoStartStop /* -1609955024 */:
                    CamryCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 8, 0});
                    break;
                case R.id.btnBaiDong /* -1609955014 */:
                    if (CamryCan.this.mCarType != 226 && CamryCan.this.mCarType != 227) {
                        if (CamryCan.this.mLogoType != 214 && CamryCan.this.mLogoType != 253) {
                            if (CamryCan.this.mLogoType == 279) {
                                CamryCan.this.sendBuickAirkey(74, (byte) 1);
                                CamryCan.this.sendBuickAirkey(74, (byte) 0);
                            } else {
                                CamryCan.this.sendBuickAirkey(26, (byte) 1);
                                SystemClock.sleep(100L);
                                CamryCan.this.sendBuickAirkey(26, (byte) 0);
                            }
                        } else {
                            CamryCan.this.sendBuickAirkey(72, (byte) 1);
                            SystemClock.sleep(100L);
                            CamryCan.this.sendBuickAirkey(72, (byte) 0);
                        }
                    } else {
                        CamryCan.this.sendBuickAirkey(54, (byte) 1);
                        SystemClock.sleep(100L);
                        CamryCan.this.sendBuickAirkey(54, (byte) 0);
                    }
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    CamryCan.this.sendBuickAirkey(25, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e6) {
                        e6.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    CamryCan.this.sendBuickAirkey(33, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e7) {
                        e7.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(33, (byte) 0);
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    CamryCan.this.sendBuickAirkey(32, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e8) {
                        e8.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(32, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                case R.id.btnSync /* -1609954411 */:
                    CamryCan.this.sendBuickAirkey(16, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e9) {
                        e9.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(16, (byte) 0);
                    break;
                case R.id.btnECOMode /* -1609954840 */:
                    CamryCan.this.sendBuickAirkey(55, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e10) {
                        e10.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(55, (byte) 0);
                    break;
                case R.id.btnESP /* -1609954839 */:
                    CamryCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 9, 1});
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    CamryCan.this.setRearAirShowHide();
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    if (CamryCan.this.mAirSupplierID == 11 && (CamryCan.this.mCarType == 339 || CamryCan.this.mCarType == 350)) {
                        i = 97;
                    }
                    CamryCan.this.sendBuickAirkey(i, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(i, (byte) 0);
                    break;
                case R.id.btnFWndHot /* -1609954824 */:
                    if (CamryCan.this.mCarType == 226 || CamryCan.this.mCarType == 227 || CamryCan.this.mCarType == 231 || CamryCan.this.mCarType == 246) {
                        CamryCan.this.sendBuickAirkey(72, (byte) 1);
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e12) {
                            e12.printStackTrace();
                        }
                        CamryCan.this.sendBuickAirkey(72, (byte) 0);
                    } else {
                        CamryCan.this.sendBuickAirkey(22, (byte) 1);
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e13) {
                            e13.printStackTrace();
                        }
                        CamryCan.this.sendBuickAirkey(22, (byte) 0);
                    }
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    if (CamryCan.this.mCarType == 164 || CamryCan.this.mCarType == 165 || CamryCan.this.mCarType == 285 || CamryCan.this.mCarType == 240 || CamryCan.this.mCarType == 252 || CamryCan.this.mCarType == 249 || CamryCan.this.mCarType == 241 || CamryCan.this.mLogoType == 166 || CamryCan.this.mLogoType == 167 || CamryCan.this.mCarType == 269 || CamryCan.this.mCarType == 272 || CamryCan.this.mCarType == 279) {
                        CamryCan.this.sendBuickAirkey(18, (byte) 1);
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e14) {
                            e14.printStackTrace();
                        }
                        CamryCan.this.sendBuickAirkey(18, (byte) 0);
                    } else {
                        CamryCan.this.sendBuickAirkey(19, (byte) 1);
                        CamryCan.this.sendBuickAirkey(19, (byte) 0);
                    }
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    if (CamryCan.this.mLogoType == 167) {
                        int recordInteger = (CamryCan.this.mProvider != null ? CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0) : 0) + 1;
                        CamryCan.this.sendBuickAirkey(56, (byte) (recordInteger > 5 ? 5 : recordInteger));
                    } else {
                        CamryCan.this.sendBuickAirkey(10, (byte) 1);
                        if (CamryCan.this.mLogoType == 167 || CamryCan.this.mLogoType == 166) {
                            SystemClock.sleep(100L);
                        }
                        CamryCan.this.sendBuickAirkey(10, (byte) 0);
                    }
                    CamryCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    int i4 = (CamryCan.this.mAirSupplierID == 11 && (CamryCan.this.mCarType == 339 || CamryCan.this.mCarType == 350)) ? 99 : 8;
                    CamryCan.this.sendBuickAirkey(i4, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e15) {
                        e15.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(i4, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    int i5 = (CamryCan.this.mAirSupplierID == 11 && (CamryCan.this.mCarType == 339 || CamryCan.this.mCarType == 350)) ? 98 : 7;
                    CamryCan.this.sendBuickAirkey(i5, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e16) {
                        e16.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(i5, (byte) 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    if (CamryCan.this.mLogoType == 167) {
                        int recordInteger2 = (CamryCan.this.mProvider != null ? CamryCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, 0) : 0) - 1;
                        CamryCan.this.sendBuickAirkey(56, (byte) (recordInteger2 >= 0 ? recordInteger2 : 0));
                    } else {
                        CamryCan.this.sendBuickAirkey(9, (byte) 1);
                        if (CamryCan.this.mLogoType == 167 || CamryCan.this.mLogoType == 166) {
                            SystemClock.sleep(100L);
                        }
                        CamryCan.this.sendBuickAirkey(9, (byte) 0);
                    }
                    CamryCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    if (CamryCan.this.mLogoType != 189 || CamryCan.this.mAirSupplierID == 17) {
                        if (CamryCan.this.mCarType == 80 || CamryCan.this.mCarType == 81) {
                            CamryCan.this.sendBuickAirkey(40, (byte) 1);
                            CamryCan.this.sendBuickAirkey(40, (byte) 0);
                        } else {
                            CamryCan.this.sendBuickAirkey(32, (byte) 1);
                            SystemClock.sleep(100L);
                            CamryCan.this.sendBuickAirkey(32, (byte) 0);
                        }
                    } else {
                        CamryCan.this.sendBuickAirkey(40, (byte) 1);
                        SystemClock.sleep(100L);
                        CamryCan.this.sendBuickAirkey(40, (byte) 0);
                    }
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (CamryCan.this.mChangeAirButtonOrder || ((CamryCan.this.bYouTaiCarNew && (CamryCan.this.mCarType == 243 || CamryCan.this.mCarType == 242 || CamryCan.this.mLogoType == 167 || CamryCan.this.mLogoType == 166)) || (CamryCan.this.bYouTaiCarNew && (CamryCan.this.mCustomerType == 3 || CamryCan.this.mLogoType == 255)))) {
                        i3 = 5;
                    }
                    CamryCan.this.sendBuickAirkey(i3, (byte) 1);
                    if (CamryCan.this.mLogoType == 167 || CamryCan.this.mLogoType == 166) {
                        SystemClock.sleep(100L);
                    }
                    CamryCan.this.sendBuickAirkey(i3, (byte) 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if (CamryCan.this.mChangeAirButtonOrder || ((CamryCan.this.bYouTaiCarNew && (CamryCan.this.mCarType == 243 || CamryCan.this.mCarType == 242 || CamryCan.this.mLogoType == 167 || CamryCan.this.mLogoType == 166)) || (CamryCan.this.bYouTaiCarNew && (CamryCan.this.mCustomerType == 3 || CamryCan.this.mLogoType == 255)))) {
                        i2 = 4;
                    }
                    CamryCan.this.sendBuickAirkey(i2, (byte) 1);
                    if (CamryCan.this.mLogoType == 167 || CamryCan.this.mLogoType == 166) {
                        SystemClock.sleep(100L);
                    }
                    CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    CamryCan.this.sendBuickAirkey(12, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e17) {
                        e17.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(12, (byte) 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                case R.id.imgLeftSeatHot /* -1609953803 */:
                    CamryCan.this.sendBuickAirkey(11, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e18) {
                        e18.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(11, (byte) 0);
                    if (CamryCan.this.mbPlugHotSeat) {
                        if (CamryCan.this.mCarAirState.bLeftSeatHotLevel < 3) {
                            CamryCan.this.mCarAirState.bLeftSeatHotLevel++;
                        } else {
                            CamryCan.this.mCarAirState.bLeftSeatHotLevel = 0;
                        }
                        try {
                            if (CamryCan.mApp != null && CamryCan.mApp.getEvtService() != null) {
                                CamryCan.mApp.getEvtService().changeSetup(SysProviderOpt.SET_PLUGIN_LEFT_HOT_SET, CamryCan.this.mCarAirState.bLeftSeatHotLevel + "");
                                Log.i(CamryCan.TAG, "mbPlugHotSeat: " + CamryCan.this.mCarAirState.bLeftSeatHotLevel + "|" + CamryCan.this.mCarAirState.bLeftSeatHotLevel);
                            }
                        } catch (RemoteException e19) {
                            e19.printStackTrace();
                        }
                        CamryCan.this.mHandler.sendEmptyMessage(4096);
                    }
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (CamryCan.this.mCarType != 164 && CamryCan.this.mCarType != 165 && CamryCan.this.mCarType != 285 && CamryCan.this.mCarType != 241 && CamryCan.this.mCarType != 249 && CamryCan.this.mCarType != 252 && CamryCan.this.mCarType != 240 && CamryCan.this.mLogoType != 166 && CamryCan.this.mCarType != 269 && CamryCan.this.mCarType != 272 && CamryCan.this.mCarType != 279) {
                        if (CamryCan.this.mLogoType == 167) {
                            if (CamryCan.this.mCarAirState.bFunDirectFoot || !CamryCan.this.mCarAirState.bFunDirectLevel || CamryCan.this.mCarAirState.bFunDirectHead) {
                                if (!CamryCan.this.mCarAirState.bFunDirectFoot || CamryCan.this.mCarAirState.bFunDirectLevel || CamryCan.this.mCarAirState.bFunDirectHead) {
                                    if (CamryCan.this.mCarAirState.bFunDirectFoot && !CamryCan.this.mCarAirState.bFunDirectLevel && CamryCan.this.mCarAirState.bFunDirectHead) {
                                        CamryCan.this.iAirMode = 0;
                                        CamryCan.this.sendBuickAirkey(33, (byte) 1);
                                        SystemClock.sleep(100L);
                                        CamryCan.this.sendBuickAirkey(33, (byte) 0);
                                    } else {
                                        CamryCan.this.iAirMode = 1;
                                        CamryCan.this.sendBuickAirkey(7, (byte) 1);
                                        SystemClock.sleep(100L);
                                        CamryCan.this.sendBuickAirkey(7, (byte) 0);
                                    }
                                } else {
                                    CamryCan.this.iAirMode = 3;
                                    CamryCan.this.sendBuickAirkey(32, (byte) 1);
                                    SystemClock.sleep(100L);
                                    CamryCan.this.sendBuickAirkey(32, (byte) 0);
                                }
                            } else {
                                CamryCan.this.iAirMode = 2;
                                CamryCan.this.sendBuickAirkey(8, (byte) 1);
                                SystemClock.sleep(100L);
                                CamryCan.this.sendBuickAirkey(8, (byte) 0);
                            }
                        } else if (CamryCan.this.mLogoType != 214 && CamryCan.this.mLogoType != 255 && CamryCan.this.mLogoType != 253 && CamryCan.this.mLogoType != 75 && CamryCan.this.mLogoType != 239) {
                            if (CamryCan.this.mCarType == 234 || CamryCan.this.mCarType == 233 || CamryCan.this.mCarType == 231 || CamryCan.this.mCarType == 246 || CamryCan.this.mAirSupplierID == 18) {
                                CamryCan.this.sendBuickAirkey(8, (byte) 1);
                                CamryCan.this.sendBuickAirkey(8, (byte) 0);
                            } else {
                                CamryCan.this.sendBuickAirkey(7, (byte) 1);
                                SystemClock.sleep(100L);
                                CamryCan.this.sendBuickAirkey(7, (byte) 0);
                            }
                        } else {
                            CamryCan.this.sendBuickAirkey(67, (byte) 1);
                            CamryCan.this.sendBuickAirkey(67, (byte) 0);
                        }
                    } else {
                        CamryCan.this.sendBuickAirkey(36, (byte) 1);
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e20) {
                            e20.printStackTrace();
                        }
                        CamryCan.this.sendBuickAirkey(36, (byte) 0);
                    }
                    break;
                case R.id.btnManIconSub /* -1609954712 */:
                    CamryCan.this.sendBuickAirkey(69, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e21) {
                        e21.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(69, (byte) 0);
                    break;
                case R.id.btnMode /* -1609954699 */:
                    if (CamryCan.this.mLogoType == 214 || CamryCan.this.mLogoType == 255 || CamryCan.this.mLogoType == 253 || CamryCan.this.mLogoType == 75 || CamryCan.this.mLogoType == 239) {
                        CamryCan.this.sendBuickAirkey(68, (byte) 1);
                        CamryCan.this.sendBuickAirkey(68, (byte) 0);
                    } else {
                        CamryCan.this.sendBuickAirkey(7, (byte) 1);
                        CamryCan.this.sendBuickAirkey(7, (byte) 0);
                    }
                    break;
                case R.id.btnModeAdd /* -1609954698 */:
                    CamryCan.this.sendBuickAirkey(8, (byte) 1);
                    CamryCan.this.sendBuickAirkey(8, (byte) 0);
                    break;
                case R.id.btnModeSub /* -1609954697 */:
                    CamryCan.this.sendBuickAirkey(7, (byte) 1);
                    CamryCan.this.sendBuickAirkey(7, (byte) 0);
                    break;
                case R.id.btnNanoe /* -1609954692 */:
                    CamryCan.this.sendBuickAirkey(33, (byte) 1);
                    CamryCan.this.sendBuickAirkey(33, (byte) 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    CamryCan.this.sendBuickAirkey(1, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e22) {
                        e22.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(1, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    CamryCan.this.sendBuickAirkey(20, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e23) {
                        e23.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(20, (byte) 0);
                    break;
                case R.id.btnRearAuto /* -1609954536 */:
                    if (CamryCan.this.mCarType == 279) {
                        CamryCan.this.sendBuickAirkey(52, (byte) 1);
                        CamryCan.this.sendBuickAirkey(52, (byte) 0);
                    } else {
                        CamryCan.this.sendBuickAirkey(45, (byte) 1);
                        CamryCan.this.sendBuickAirkey(45, (byte) 0);
                    }
                    break;
                case R.id.btnRearCool /* -1609954535 */:
                    if (CamryCan.this.mAirSupplierID == 17 && CamryCan.this.mCarType == 269) {
                        CamryCan.this.sendBuickAirkey(63, (byte) 1);
                        SystemClock.sleep(50L);
                        CamryCan.this.sendBuickAirkey(63, (byte) 0);
                        break;
                    }
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    CamryCan.this.sendBuickAirkey(41, (byte) 1);
                    if (CamryCan.this.mLogoType == 167 || CamryCan.this.mLogoType == 166) {
                        SystemClock.sleep(100L);
                    }
                    CamryCan.this.sendBuickAirkey(41, (byte) 0);
                    CamryCan.this.setRotateAnimStart(R.id.btnRearFanAdd);
                    break;
                case R.id.btnRearFanDown /* -1609954530 */:
                    CamryCan.this.sendBuickAirkey(42, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e24) {
                        e24.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(42, (byte) 0);
                    break;
                case R.id.btnRearFanMid /* -1609954529 */:
                    CamryCan.this.sendBuickAirkey(42, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e25) {
                        e25.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(42, (byte) 0);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    CamryCan.this.sendBuickAirkey(40, (byte) 1);
                    if (CamryCan.this.mLogoType == 167 || CamryCan.this.mLogoType == 166) {
                        SystemClock.sleep(100L);
                    }
                    CamryCan.this.sendBuickAirkey(40, (byte) 0);
                    CamryCan.this.setRotateAnimStart(R.id.btnRearFanSub);
                    break;
                case R.id.btnRearHI_LO /* -1609954527 */:
                    if (CamryCan.this.mAirSupplierID == 17 && CamryCan.this.mCarType == 269) {
                        CamryCan.this.sendBuickAirkey(62, (byte) 1);
                        SystemClock.sleep(50L);
                        CamryCan.this.sendBuickAirkey(62, (byte) 0);
                    } else {
                        CamryCan.this.sendBuickAirkey(76, (byte) 1);
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e26) {
                            e26.printStackTrace();
                        }
                        CamryCan.this.sendBuickAirkey(76, (byte) 0);
                    }
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    CamryCan.this.sendBuickAirkey(39, (byte) 1);
                    if (CamryCan.this.mLogoType == 167 || CamryCan.this.mLogoType == 166) {
                        SystemClock.sleep(100L);
                    }
                    CamryCan.this.sendBuickAirkey(39, (byte) 0);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    CamryCan.this.sendBuickAirkey(38, (byte) 1);
                    if (CamryCan.this.mLogoType == 167 || CamryCan.this.mLogoType == 166) {
                        SystemClock.sleep(100L);
                    }
                    CamryCan.this.sendBuickAirkey(38, (byte) 0);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    if (CamryCan.this.mAirSupplierID == 17 && CamryCan.this.mCarType == 269) {
                        CamryCan.this.sendBuickAirkey(57, (byte) 1);
                        SystemClock.sleep(50L);
                        CamryCan.this.sendBuickAirkey(57, (byte) 0);
                    } else {
                        CamryCan.this.sendBuickAirkey(42, (byte) 1);
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e27) {
                            e27.printStackTrace();
                        }
                        CamryCan.this.sendBuickAirkey(42, (byte) 0);
                    }
                    break;
                case R.id.btnRearManIcon /* -1609954521 */:
                    CamryCan.this.sendBuickAirkey(43, (byte) 1);
                    CamryCan.this.sendBuickAirkey(43, (byte) 0);
                    break;
                case R.id.btnRearManual /* -1609954520 */:
                    CamryCan.this.sendBuickAirkey(76, (byte) 1);
                    CamryCan.this.sendBuickAirkey(76, (byte) 0);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    CamryCan.this.sendBuickAirkey(44, (byte) 1);
                    CamryCan.this.sendBuickAirkey(44, (byte) 0);
                    break;
                case R.id.btnRearRightAirAdd /* -1609954513 */:
                    int i6 = (CamryCan.this.mCarType == 231 || CamryCan.this.mCarType == 246) ? 39 : 66;
                    CamryCan.this.sendBuickAirkey(i6, (byte) 1);
                    CamryCan.this.sendBuickAirkey(i6, (byte) 0);
                    break;
                case R.id.btnRearRightAirSub /* -1609954512 */:
                    int i7 = (CamryCan.this.mCarType == 231 || CamryCan.this.mCarType == 246) ? 38 : 65;
                    CamryCan.this.sendBuickAirkey(i7, (byte) 1);
                    CamryCan.this.sendBuickAirkey(i7, (byte) 0);
                    break;
                case R.id.btnRearviewMirrorHot /* -1609954502 */:
                    if (CamryCan.this.mAirSupplierID == 17 && CamryCan.this.mCarType == 269) {
                        CamryCan.this.sendBuickAirkey(58, (byte) 1);
                        SystemClock.sleep(50L);
                        CamryCan.this.sendBuickAirkey(58, (byte) 0);
                    } else {
                        CamryCan.this.sendBuickAirkey(73, (byte) 1);
                        CamryCan.this.sendBuickAirkey(73, (byte) 0);
                    }
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (CamryCan.this.mCarType != 17 && CamryCan.this.mCarType != 71 && (CamryCan.this.mCarType != 334 ? !(CamryCan.this.mChangeAirButtonOrder || ((CamryCan.this.bYouTaiCarNew && (CamryCan.this.mCarType == 243 || CamryCan.this.mCarType == 242 || CamryCan.this.mLogoType == 167 || CamryCan.this.mLogoType == 166)) || (CamryCan.this.bYouTaiCarNew && (CamryCan.this.mCustomerType == 3 || CamryCan.this.mLogoType == 255)))) : !(CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 18))) {
                        i3 = 5;
                    }
                    CamryCan.this.sendBuickAirkey(i3, (byte) 1);
                    if (CamryCan.this.mLogoType == 167 || CamryCan.this.mLogoType == 166) {
                        SystemClock.sleep(100L);
                    }
                    CamryCan.this.sendBuickAirkey(i3, (byte) 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (CamryCan.this.mCarType != 17 && CamryCan.this.mCarType != 71 && (CamryCan.this.mCarType != 334 ? !(CamryCan.this.mChangeAirButtonOrder || ((CamryCan.this.bYouTaiCarNew && (CamryCan.this.mCarType == 243 || CamryCan.this.mCarType == 242 || CamryCan.this.mLogoType == 167 || CamryCan.this.mLogoType == 166)) || (CamryCan.this.bYouTaiCarNew && (CamryCan.this.mCustomerType == 3 || CamryCan.this.mLogoType == 255)))) : !(CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 18))) {
                        i2 = 4;
                    }
                    CamryCan.this.sendBuickAirkey(i2, (byte) 1);
                    if (CamryCan.this.mLogoType == 167 || CamryCan.this.mLogoType == 166) {
                        SystemClock.sleep(100L);
                    }
                    CamryCan.this.sendBuickAirkey(i2, (byte) 0);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    CamryCan.this.sendBuickAirkey(14, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e28) {
                        e28.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(14, (byte) 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                case R.id.imgRightSeatHot /* -1609953762 */:
                    CamryCan.this.sendBuickAirkey(13, (byte) 1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e29) {
                        e29.printStackTrace();
                    }
                    CamryCan.this.sendBuickAirkey(13, (byte) 0);
                    if (CamryCan.this.mbPlugHotSeat) {
                        if (CamryCan.this.mCarAirState.bRightSeatHotLevel < 3) {
                            CamryCan.this.mCarAirState.bRightSeatHotLevel++;
                        } else {
                            CamryCan.this.mCarAirState.bRightSeatHotLevel = 0;
                        }
                        try {
                            if (CamryCan.mApp != null && CamryCan.mApp.getEvtService() != null) {
                                CamryCan.mApp.getEvtService().changeSetup(SysProviderOpt.SET_PLUGIN_RIGHT_HOT_SET, CamryCan.this.mCarAirState.bRightSeatHotLevel + "");
                            }
                        } catch (RemoteException e30) {
                            e30.printStackTrace();
                        }
                        CamryCan.this.mHandler.sendEmptyMessage(4096);
                    }
                    break;
                case R.id.btnRunMode /* -1609954463 */:
                    int i8 = CamryCan.m_stBasicInfo.bDriverAssistOn;
                    if (i8 == 1) {
                        CamryCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 0, 0});
                    } else if (i8 == 2) {
                        CamryCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 1, 0});
                    } else {
                        CamryCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 2, 0});
                    }
                    break;
                case R.id.btnSnowMode /* -1609954428 */:
                    CamryCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 3, 0});
                    break;
            }
        }
    }

    class CrownClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        CrownClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() != 0) {
                if (CamryCan.this.mBtnDelLongClick != null) {
                    return CamryCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                }
                return false;
            }
            if (CamryCan.this.mBtnDelLongClick != null) {
                CamryCan.this.mBtnDelLongClick.exitThread();
                CamryCan.this.mBtnDelLongClick = null;
            }
            CamryCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
            CamryCan.this.mBtnDelLongClick.setView(v, this, this);
            CamryCan.this.mBtnDelLongClick.start();
            CamryCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(CamryCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            byte[] bArr = {-107, 2, 0, 0};
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    bArr[2] = 17;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 17;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    bArr[2] = 18;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 18;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    bArr[2] = 20;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 20;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    bArr[2] = 19;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 19;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDual /* -1609954843 */:
                case R.id.btnSync /* -1609954411 */:
                    bArr[2] = 23;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 23;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnECOMode /* -1609954840 */:
                    bArr[2] = 66;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 66;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (CamryCan.this.mlytHighLanderRearAir != null) {
                        if (CamryCan.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            CamryCan.this.WgtSetShowHide(R.id.btnRearAir, false);
                            CamryCan.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                            CamryCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            CamryCan.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            CamryCan.this.WgtSetShowHide(R.id.btnRearAir, true);
                            CamryCan.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                            CamryCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            CamryCan.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    bArr[2] = 21;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 21;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    bArr[2] = 21;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 21;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndWiperHeat /* -1609954822 */:
                    bArr[2] = 53;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 53;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[2] = 29;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 29;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    CamryCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    bArr[2] = 26;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 26;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    bArr[2] = 24;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 24;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 28;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 28;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    CamryCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    bArr[2] = 54;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 54;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = 31;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 31;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = 30;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 30;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                case R.id.imgLeftSeatHot /* -1609953803 */:
                    bArr[2] = 48;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 48;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    bArr[2] = 1;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 1;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnNanoe /* -1609954692 */:
                    bArr[2] = 57;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 57;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    bArr[2] = 16;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 16;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    bArr[2] = 22;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 22;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearAuto /* -1609954536 */:
                    bArr[2] = 42;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 42;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    bArr[2] = 39;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 39;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    CamryCan.this.setRotateAnimStart(R.id.btnRearFanAdd);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    bArr[2] = 38;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 38;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    CamryCan.this.setRotateAnimStart(R.id.btnRearFanSub);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    bArr[2] = 37;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 37;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    bArr[2] = 36;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 36;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    bArr[2] = 59;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 59;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearManIcon /* -1609954521 */:
                    bArr[2] = 40;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 40;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    bArr[2] = 41;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 41;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[2] = 33;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 33;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[2] = 32;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 32;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    bArr[2] = 51;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 51;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                case R.id.imgRightSeatHot /* -1609953762 */:
                    bArr[2] = 50;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 50;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.chkLeftSeatCold /* -1609954206 */:
                    bArr[2] = 49;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 49;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            byte[] bArr = {-107, 2, 0, 0};
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[2] = 29;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 29;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 28;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 28;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = 31;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 31;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = 30;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 30;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[2] = 33;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 33;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[2] = 32;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 32;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                default:
                    return false;
            }
        }
    }

    class XPClickEvent implements View.OnClickListener, View.OnLongClickListener {
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            return false;
        }

        XPClickEvent() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(CamryCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 2, 0, 0};
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    bArr[2] = 23;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 23;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    bArr[2] = 21;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 21;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    bArr[2] = 25;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 25;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDual /* -1609954843 */:
                case R.id.btnSync /* -1609954411 */:
                    bArr[2] = 16;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 16;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (CamryCan.this.mlytHighLanderRearAir != null) {
                        if (CamryCan.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            CamryCan.this.WgtSetShowHide(R.id.btnRearAir, false);
                            CamryCan.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                            CamryCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            CamryCan.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            CamryCan.this.WgtSetShowHide(R.id.btnRearAir, true);
                            CamryCan.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                            CamryCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            CamryCan.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    bArr[2] = 19;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 19;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[2] = 10;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 10;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 9;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 9;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = 3;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 3;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = 2;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 2;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    bArr[2] = 12;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 12;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                case R.id.imgLeftSeatHot /* -1609953803 */:
                    bArr[2] = 11;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 11;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                case R.id.btnModeAdd /* -1609954698 */:
                    bArr[2] = 8;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 8;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnModeSub /* -1609954697 */:
                    bArr[2] = 7;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 7;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    bArr[2] = 1;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 1;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    bArr[2] = 20;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 20;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    if (CamryCan.this.mAirSupplierID == 26) {
                        CamryCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 6}, false);
                    }
                    break;
                case R.id.btnRearAuto /* -1609954536 */:
                    bArr[2] = 45;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 45;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    bArr[2] = 41;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 41;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    bArr[2] = 40;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 40;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    bArr[2] = 39;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 39;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    bArr[2] = 38;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 38;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearManIcon /* -1609954521 */:
                    bArr[2] = 43;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 43;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    bArr[2] = 44;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 44;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (CamryCan.this.mLogoType == 136) {
                        bArr[2] = 3;
                        bArr[3] = 1;
                        CamryCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 3;
                        bArr[3] = 0;
                        CamryCan.this.SendCmdLstToCanbus(bArr);
                    } else {
                        bArr[2] = 5;
                        bArr[3] = 1;
                        CamryCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 5;
                        bArr[3] = 0;
                        CamryCan.this.SendCmdLstToCanbus(bArr);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (CamryCan.this.mLogoType == 136) {
                        bArr[2] = 2;
                        bArr[3] = 1;
                        CamryCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 2;
                        bArr[3] = 0;
                        CamryCan.this.SendCmdLstToCanbus(bArr);
                    } else {
                        bArr[2] = 4;
                        bArr[3] = 1;
                        CamryCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 4;
                        bArr[3] = 0;
                        CamryCan.this.SendCmdLstToCanbus(bArr);
                    }
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    bArr[2] = 14;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 14;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                case R.id.imgRightSeatHot /* -1609953762 */:
                    bArr[2] = 13;
                    bArr[3] = 1;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 13;
                    bArr[3] = 0;
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    break;
            }
        }
    }

    class DSBusClickEvent implements View.OnClickListener, View.OnLongClickListener {
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            return false;
        }

        DSBusClickEvent() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            byte[] bArr = {-58, 2, -84, 0};
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    bArr[3] = 2;
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    bArr[3] = 4;
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    bArr[3] = 3;
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    bArr[3] = 5;
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[3] = 40;
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[3] = 39;
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[3] = 36;
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[3] = 35;
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    bArr[3] = 7;
                    break;
                case R.id.btnPower /* -1609954624 */:
                    bArr[3] = 1;
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    bArr[3] = 6;
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[3] = 38;
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[3] = 37;
                    break;
            }
            CamryCan.this.SendCmdLstToCanbus(bArr, false);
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
        int i = this.mCarType;
        if (i == 31 || i == 30) {
            int i2 = this.mLogoType;
            if (i2 == 37 || i2 == 36 || i2 == 33 || i2 == 34 || i2 == 35) {
                sendCanbusData(bArr);
                return;
            } else if (this.mCustomerType == 15) {
                sendCanbusData(bArr);
                return;
            } else {
                sendCanbusDataOther(bArr);
                return;
            }
        }
        sendCanbusData(bArr);
    }

    public void sendCarKey(int key) {
        Log.i(TAG, "sendCarKey:" + key);
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -113;
        bArr[3] = 1;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        sendCanbusData(bArr);
    }

    public void sendCanbusData(byte[] byData) {
        if (byData == null) {
            return;
        }
        if (this.mAirSupplierID == 8) {
            sendCanbusDataOther(byData);
            return;
        }
        Log.i(TAG, "sendCanbusData: " + EventUtils.bytesToHexString(byData));
        byte[] bArr = new byte[byData.length + 2];
        bArr[0] = 13;
        bArr[1] = 8;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 2, byData.length);
        Log.i(TAG, "sendCanbusData real: " + EventUtils.bytesToHexString(bArr));
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendCanbusDataOther(byte[] byData) {
        if (byData == null) {
            return;
        }
        Log.i(TAG, "sendCanbusDataOther: " + EventUtils.bytesToHexString(byData));
        byte[] bArr = new byte[byData.length + 1];
        bArr[0] = 48;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 1, byData.length);
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    void sendBuickAirkey(int key, byte keyState) {
        byte[] bArr;
        byte[] bArr2 = new byte[6];
        bArr2[0] = 46;
        bArr2[1] = -32;
        bArr2[2] = 2;
        bArr2[3] = (byte) (key & 255);
        bArr2[4] = keyState;
        bArr2[5] = (byte) ((((bArr2[1] + bArr2[2]) + bArr2[3]) + bArr2[4]) ^ 255);
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            if ((this.mCustomerType == 13 && this.mUINumber == 126) || (this.mAirSupplierID == 11 && this.mCarType == 350)) {
                bArr = new byte[7];
                bArr[0] = 48;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, 6);
            } else {
                byte[] bArr3 = new byte[8];
                bArr3[0] = 13;
                bArr3[1] = 8;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr3, 2, 6);
                bArr = bArr3;
            }
            mApp.getEvtService().sendCanbusData(bArr);
            mApp.setOutputData(bArr);
            Log.i(TAG, "sendBuickAirkey: " + EventUtils.bytesToHexString(bArr));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    void sendBuickCarKey(int key, byte keyState) {
        byte[] bArr;
        byte[] bArr2 = new byte[6];
        bArr2[0] = 46;
        bArr2[1] = -31;
        bArr2[2] = 2;
        bArr2[3] = (byte) (key & 255);
        bArr2[4] = keyState;
        bArr2[5] = (byte) ((((bArr2[1] + bArr2[2]) + bArr2[3]) + bArr2[4]) ^ 255);
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            if (this.mCustomerType == 13 && this.mUINumber == 126) {
                bArr = new byte[7];
                bArr[0] = 48;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, 6);
            } else {
                byte[] bArr3 = new byte[8];
                bArr3[0] = 13;
                bArr3[1] = 8;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr3, 2, 6);
                bArr = bArr3;
            }
            mApp.getEvtService().sendCanbusData(bArr);
            mApp.setOutputData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    void sendINFITICarKey(int key, byte keyState) {
        byte[] bArr;
        byte[] bArr2 = new byte[6];
        bArr2[0] = 46;
        bArr2[1] = -55;
        bArr2[2] = 2;
        bArr2[3] = (byte) (key & 255);
        bArr2[4] = keyState;
        bArr2[5] = (byte) ((((bArr2[1] + bArr2[2]) + bArr2[3]) + bArr2[4]) ^ 255);
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            if (this.mCustomerType == 13 && this.mUINumber == 126) {
                bArr = new byte[7];
                bArr[0] = 48;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, 6);
            } else {
                byte[] bArr3 = new byte[8];
                bArr3[0] = 13;
                bArr3[1] = 8;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr3, 2, 6);
                bArr = bArr3;
            }
            mApp.getEvtService().sendCanbusData(bArr);
            mApp.setOutputData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    void LoadCanSndSet() {
        SysProviderOpt sysProviderOpt = this.mProvider;
        if (sysProviderOpt != null) {
            m_stBasicInfo.iVolume = sysProviderOpt.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            m_stBasicInfo.iBalance = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 7);
            m_stBasicInfo.iFader = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 7);
            m_stBasicInfo.iBass = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 5);
            m_stBasicInfo.iMiddle = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 5);
            m_stBasicInfo.iTreble = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 5);
        }
    }

    public void sendOldCrownAmp() {
        byte[] bArr = new byte[11];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -112;
        bArr[3] = 6;
        bArr[4] = (byte) m_stBasicInfo.iVolume;
        bArr[5] = (byte) m_stBasicInfo.iBalance;
        bArr[6] = (byte) m_stBasicInfo.iFader;
        bArr[7] = (byte) m_stBasicInfo.iBass;
        bArr[8] = (byte) m_stBasicInfo.iMiddle;
        bArr[9] = (byte) m_stBasicInfo.iTreble;
        bArr[10] = (byte) (bArr[2] + bArr[3] + bArr[4] + bArr[5] + bArr[6] + bArr[7] + bArr[8] + bArr[9]);
        sendCanbusDataOther(bArr);
    }

    public void sendK5Amp() {
        Log.i(TAG, "sendOldCrownAmp:");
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
        byte[] bArr2 = {-60, 1, 0};
        if (m_stBasicInfo.iVolume == 0) {
            bArr2[2] = -128;
        } else {
            bArr2[2] = (byte) m_stBasicInfo.iVolume;
        }
        SendCmdLstToCanbus(bArr2);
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
        context.sendBroadcast(intent);
    }

    public void sendMessage(int iMessage, boolean bDelay, long iDelayTime) {
        if (bDelay) {
            this.mHandler.sendEmptyMessageDelayed(iMessage, iDelayTime);
        } else {
            this.mHandler.sendEmptyMessage(iMessage);
        }
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {-64, 2, 1, 1};
        int i = this.mAirSupplierID;
        if (i == 18) {
            bArr = new byte[]{-64, 8, 7, 0, 0, 0, 0, 0, 0, 0};
        }
        if (iMode == 1) {
            bArr[2] = 1;
            bArr[3] = 1;
        } else if (iMode != 40) {
            if (iMode == 6) {
                bArr[2] = 5;
                bArr[3] = 64;
            } else if (iMode != 7) {
                if (iMode != 10) {
                    if (iMode == 11) {
                        if (i == 18) {
                            bArr[2] = 8;
                            bArr[3] = 33;
                        } else {
                            bArr[2] = 12;
                            bArr[3] = 48;
                        }
                    }
                } else if (i == 18) {
                    bArr[2] = 3;
                    bArr[3] = 33;
                } else {
                    bArr[2] = 12;
                    bArr[3] = 48;
                }
            } else if (i == 18) {
                bArr[2] = 11;
                bArr[3] = 0;
            } else {
                bArr[2] = 11;
                bArr[3] = 64;
            }
        } else if (i == 18) {
            bArr[2] = 7;
            bArr[3] = 0;
        } else {
            bArr[2] = 7;
            bArr[3] = 48;
        }
        SendCmdLstToCanbus(bArr);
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
        if (iMode == 40 || iMode == 10 || iMode == 11) {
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

    public void SendRadioInfo_CK(int iMode) {
        String str;
        CanApp canApp = mApp;
        if (canApp == null || canApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            byte[] bArr = {-110, 4, 0, 0, 0, 0};
            if (radioBand <= 2) {
                bArr[2] = 2;
                bArr[3] = (byte) (mApp.getEvtService().getRadioNum() + 1);
                bArr[4] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
            } else {
                bArr[2] = 1;
                bArr[3] = (byte) (mApp.getEvtService().getRadioNum() + 1);
                bArr[4] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
            }
            SendCmdLstToCanbus(bArr);
            if (this.mAirSupplierID == 25) {
                if (radioBand <= 2) {
                    str = String.format("FM %02d %02d.%02d MHz", Integer.valueOf(radioBand + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq() / 100), Integer.valueOf(mApp.getEvtService().getRadioFreq() % 100));
                } else {
                    str = radioBand == 3 ? String.format("AM1 %d KHz", Integer.valueOf(mApp.getEvtService().getRadioFreq())) : String.format("AM2 %d KHz", Integer.valueOf(mApp.getEvtService().getRadioFreq()));
                }
                SendMediaText70(str);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendMediaInforToCan_CK() {
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            int validMode = mApp.getEvtService().getValidMode();
            if (validMode == 11 || validMode == 10 || validMode == 7) {
                int validCurTrack = mApp.getEvtService().getValidCurTrack() + 1;
                mApp.getEvtService().getValidTotTrack();
                byte[] bArr = {-110, 4, 0, 0, 0, 0};
                if (validMode == 7) {
                    bArr[2] = 5;
                } else if (validMode == 10) {
                    bArr[2] = 4;
                } else if (validMode == 11) {
                    bArr[2] = 3;
                }
                bArr[3] = 0;
                bArr[4] = (byte) ((validCurTrack >> 8) & 255);
                bArr[5] = (byte) validCurTrack;
                SendCmdLstToCanbus(bArr);
                if (this.mAirSupplierID == 25) {
                    String validModeTitleAllInfor = mApp.getEvtService().getValidModeTitleAllInfor();
                    if (validMode == 7) {
                        validModeTitleAllInfor = this.btSong;
                    }
                    String str = "";
                    if (validModeTitleAllInfor == null) {
                        validModeTitleAllInfor = "";
                    }
                    if (!this.mStrTitleOld.equals(validModeTitleAllInfor)) {
                        this.mStrTitleOld = validModeTitleAllInfor;
                        SendMediaText70(validModeTitleAllInfor);
                    }
                    String validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                    if (validMode == 7) {
                        validModeArtistAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                    }
                    if (validModeArtistAllInfor != null) {
                        str = validModeArtistAllInfor;
                    }
                    if (this.mStrArtistOld.equals(str)) {
                        return;
                    }
                    this.mStrArtistOld = str;
                    SendMediaText71(str);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendModeInfo_CK(int iMode) {
        String str;
        byte[] bArr = {-110, 4, 0, 0, 0, 0};
        if (iMode == 7) {
            bArr[2] = 5;
            str = "BT Muisc";
        } else if (iMode == 32) {
            bArr[2] = 8;
            str = "CarPlay";
        } else if (iMode != 40) {
            bArr[2] = 7;
            str = "Other";
        } else {
            bArr[2] = 6;
            str = "AUX";
        }
        SendCmdLstToCanbus(bArr);
        if (this.mAirSupplierID == 25) {
            SendMediaText70(str);
        }
        SendMediaInforToCan_CK();
        SendRadioInfo_CK(iMode);
    }

    private void SendMediaText70(String strText) {
        int length;
        Log.i(TAG, "SendMediaText70 strText = " + strText);
        if (strText == null) {
            strText = "";
        }
        if (strText.length() > 0) {
            length = strText.length() * 2;
        } else {
            length = 14;
            strText = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        byte[] bArr = new byte[length + 3];
        bArr[0] = 112;
        bArr[1] = (byte) ((strText.length() * 2) + 1);
        bArr[2] = 16;
        ArrayCopyUtil.arraycopy(stringToUnicode0(strText), 0, bArr, 3, strText.length() * 2);
        SendCmdLstToCanbus(bArr);
    }

    private void SendMediaText71(String strText) {
        int length;
        Log.i(TAG, "SendMediaText71 strText = " + strText);
        if (strText == null) {
            strText = "";
        }
        if (strText.length() > 0) {
            length = strText.length() * 2;
        } else {
            length = 14;
            strText = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        byte[] bArr = new byte[length + 3];
        bArr[0] = 113;
        bArr[1] = (byte) ((strText.length() * 2) + 1);
        bArr[2] = 16;
        ArrayCopyUtil.arraycopy(stringToUnicode0(strText), 0, bArr, 3, strText.length() * 2);
        SendCmdLstToCanbus(bArr);
    }

    public void SendVolInfo(int iMainVol) {
        byte[] bArr = {-60, 1, 0};
        bArr[2] = (byte) iMainVol;
        SendCmdLstToCanbus(bArr);
    }

    public void SendPhoneInfo(int iBtStatus) {
        if (this.mAirSupplierID == 25) {
            Log.i(TAG, "SendPhoneInfo num mStrTelNum len = " + this.mStrTelNum.length());
            byte[] bArr = new byte[(this.mStrTelNum.length() * 2) + 4];
            bArr[0] = -59;
            bArr[1] = (byte) ((this.mStrTelNum.length() * 2) + 2);
            int i = this.mBTConnectState;
            if (i == 3) {
                bArr[2] = 2;
            } else if (i == 4) {
                bArr[2] = 3;
            } else if (i == 5) {
                bArr[2] = 1;
            } else {
                bArr[2] = 0;
            }
            bArr[3] = 16;
            byte[] bArrStringToUnicode0 = stringToUnicode0(this.mStrTelNum);
            if (bArrStringToUnicode0 != null) {
                Log.i(TAG, "SendPhoneInfo num data len = " + bArrStringToUnicode0.length);
                ArrayCopyUtil.arraycopy(bArrStringToUnicode0, 0, bArr, 4, this.mStrTelNum.length() * 2);
                SendCmdLstToCanbus(bArr);
                return;
            }
            return;
        }
        byte[] bArr2 = {-59, 7, 0, 0, 0, 0, 0, 0, 0};
        bArr2[2] = (byte) iBtStatus;
        SendCmdLstToCanbus(bArr2);
    }

    public void SendBTDataToCan() {
        Log.i(TAG, "ConTract num mStrTelNum len = " + this.mStrTelNum.length());
        byte[] bArr = new byte[(this.mStrTelNum.length() * 2) + 4];
        bArr[0] = -59;
        bArr[1] = (byte) ((this.mStrTelNum.length() * 2) + 2);
        int i = this.mBTConnectState;
        if (i == 3) {
            bArr[2] = 2;
        } else if (i == 4) {
            bArr[2] = 3;
        } else if (i == 5) {
            bArr[2] = 1;
        } else {
            bArr[2] = 0;
        }
        bArr[3] = 16;
        byte[] bArrStringToUnicode0 = stringToUnicode0(this.mStrTelNum);
        if (bArrStringToUnicode0 != null) {
            Log.i(TAG, "ConTract num data len = " + bArrStringToUnicode0.length);
            ArrayCopyUtil.arraycopy(bArrStringToUnicode0, 0, bArr, 4, this.mStrTelNum.length() * 2);
            SendCmdLstToCanbus(bArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCarAirWnd() {
        View view;
        if (!this.mIsCarAirShow) {
            EventUtils.sendShowCarAirWndBroadcast(this.mContext, 1);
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
            this.mHandler.sendEmptyMessageAtTime(4100, 300L);
            if (this.bAccAnimStatus) {
                this.mHandler.sendEmptyMessageDelayed(4168, 600L);
            }
            AnimationDrawable animationDrawable = this.mAnimAirBlowDrawable;
            if (animationDrawable != null && !animationDrawable.isRunning() && !this.bAccAnimStatus) {
                setAirWindModeAnimStart(600);
            }
        }
        if (this.mCustomerType == 53) {
            setAirDelayTimeOut();
        } else {
            this.mHandler.removeMessages(4097);
            this.mHandler.sendEmptyMessageDelayed(4097, 12000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCarAirWnd() {
        View view;
        if (this.mIsCarAirShow) {
            boolean z = false;
            if (this.mProvider.getRecordBoolean("Sys_Wnd_In_Top", true) || (this.mCustomerType == 2 && this.wm.getDefaultDisplay().getHeight() == 1645)) {
                z = true;
            }
            if (this.mBTConnectState >= 4) {
                try {
                    if (mApp.getEvtService().getValidMode() != 6) {
                        z = !z;
                    }
                } catch (Exception unused) {
                }
            }
            if (mApp.isHorizontal()) {
                this.wmCarAirParams.y = this.mSystemTitleHeight;
                this.wmCarAirParams.windowAnimations = R.style.sec_down;
            } else if (z) {
                this.wmCarAirParams.y = this.mSystemTitleHeight + (this.mHeight / 2) + this.mRetractPos;
                this.wmCarAirParams.windowAnimations = R.style.sec_down;
            } else {
                this.wmCarAirParams.y = this.mSystemTitleHeight;
                this.wmCarAirParams.windowAnimations = R.style.sec_up;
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
        Log.i(TAG, ":::hideCarAirWnd:::");
        if (this.mIsCarAirShow) {
            this.mHandler.removeMessages(4168);
            this.mHandler.removeMessages(4169);
            AnimationDrawable animationDrawable = this.mAnimCarDrawable;
            if (animationDrawable != null && animationDrawable.isRunning()) {
                this.mAnimCarDrawable.stop();
            }
            this.mHandler.removeMessages(4170);
            this.mHandler.sendEmptyMessageDelayed(4170, 0L);
            this.mHandler.removeMessages(4100);
            this.mHandler.removeMessages(4097);
            WindowManager windowManager = this.wm;
            if (windowManager != null && (view = this.mCarAirView) != null) {
                windowManager.removeView(view);
            }
            this.mIsCarAirShow = false;
            EventUtils.sendShowCarAirWndBroadcast(this.mContext, 0);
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
        Log.i(TAG, "registerReceiver()");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_START_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_END_EVT);
        intentFilter.addAction(EventUtils.MCU_CAR_CANBUS_AIR_INFO);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(EventUtils.MCU_408_INFO0);
        intentFilter.addAction(EventUtils.MCU_408_INFO1);
        intentFilter.addAction(EventUtils.MCU_408_INFO2);
        intentFilter.addAction(EventUtils.MCU_408_CAR_STATUS);
        intentFilter.addAction(EventUtils.MCU_408_CRUISE_SPEED);
        intentFilter.addAction(EventUtils.MCU_408_MEM_SPEED);
        intentFilter.addAction(EventUtils.MCU_CAR_AIR_INFO_CROWN);
        intentFilter.addAction(EventUtils.MCU_CAR_AIR_INFO_CROWN_OTHER);
        intentFilter.addAction("com.szchoiceway.eventservice.navmode");
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        intentFilter.addAction("AUTONAVI_STANDARD_BROADCAST_SEND");
        intentFilter.addAction("infi360");
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction("btmusictitle");
        intentFilter.addAction(EventUtils.HBCP_EVT_AV_STATUS);
        intentFilter.addAction(EventUtils.Q50_CAR_AVM_INFO);
        intentFilter.addAction(EventUtils.CAN_CAR_ORIGINAL_CD_EVT);
        intentFilter.addAction("Youtai_State");
        intentFilter.addAction(EventUtils.ACTION_HOST_MCU_BUTTON_KEY);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction(EventUtils.HBCP_EVT_CONTACT_NUM);
        intentFilter.addAction("UI_NUM_CHWY_UI4_NAVI_sendCarAirKey");
        intentFilter.addAction(EventUtils.ACTION_CAR_AIR_DATA_REQUEST);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    void sendVWAirKey(int key) {
        int i;
        int i2;
        int i3 = this.mAirSupplierID;
        if (i3 == 11 && ((i2 = this.mCarType) == 30 || i2 == 31)) {
            sendPx3VWAirKey(key);
            return;
        }
        if (i3 == 4 || i3 == 6 || i3 == 10 || (((i = this.mLogoType) == 137 || this.mCarType == 138 || i == 136) && this.mCustomerType == 2)) {
            int i4 = this.mCarType;
            if (i4 == 112 || i4 == 111 || i4 == 113 || i4 == 103 || i4 == 104) {
                sendCamryAirKey(key);
                return;
            } else {
                sendNewSylphyAirKey(key);
                return;
            }
        }
        if (i3 == 0 && (i == 136 || this.mCarType == 138 || i == 137)) {
            sendNewSylphyAirKey(key);
        } else {
            sendVWCarAirKey(key);
        }
    }

    public void sendPx3VWAirKey(int key) {
        byte[] bArr = new byte[6];
        bArr[0] = 51;
        bArr[1] = 4;
        bArr[2] = (byte) (key & 255);
        boolean z = mVWAirkeyState;
        bArr[3] = (byte) (z ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 0;
        mVWAirkeyState = !z;
        SendCmdLstToCanbus(bArr);
    }

    public void sendVWCarAirKey(int key) {
        byte[] bArr = new byte[6];
        bArr[0] = 51;
        bArr[1] = 4;
        bArr[2] = (byte) (key & 255);
        boolean z = mVWAirkeyState;
        bArr[3] = (byte) (z ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 0;
        mVWAirkeyState = !z;
        int i = this.mCarType;
        if (i == 205 || i == 206 || i == 207) {
            SendCmdLstToCanbus(bArr, false);
            return;
        }
        if (this.mAirSupplierID == 5 && (i == 42 || i == 43 || i == 84 || i == 85 || i == 73 || i == 74 || i == 75 || i == 182 || i == 183 || i == 103 || i == 104 || i == 44 || i == 8300 || i == 8400)) {
            if ((this.mCustomerType == 2 || this.mLandCruiserYear == 2) && (i == 73 || i == 74 || i == 75)) {
                if (this.mHeight == 1645 || this.mLandCruiserYear == 2) {
                    SendCmdLstToCanbus(bArr, true);
                    return;
                } else {
                    SendCmdLstToCanbus(bArr, false);
                    return;
                }
            }
            int i2 = this.mLogoType;
            if (i2 == 192 || i2 == 193 || i2 == 166) {
                SendCmdLstToCanbus(bArr, true);
                return;
            } else {
                SendCmdLstToCanbus(bArr, false);
                return;
            }
        }
        SendCmdLstToCanbus(bArr, true);
    }

    public void sendCamryAirKey(int key) {
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_PANNEL_TYPE_KEY, 1);
        byte[] bArr = new byte[8];
        bArr[0] = 48;
        bArr[1] = 51;
        bArr[2] = 5;
        bArr[3] = (byte) (key & 255);
        boolean z = mVWAirkeyState;
        bArr[4] = (byte) (z ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[5] = 0;
        if (recordInteger == 0) {
            bArr[6] = 11;
        } else if (recordInteger == 2) {
            bArr[6] = 13;
        } else if (recordInteger == 1) {
            bArr[6] = 12;
        } else if (recordInteger == 3) {
            bArr[6] = 15;
        }
        int i = this.mCarType;
        if (i == 44) {
            bArr[6] = 14;
        } else if (i == 217) {
            bArr[6] = 7;
        }
        bArr[7] = -86;
        mVWAirkeyState = !z;
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
            SystemClock.sleep(50L);
            mApp.getEvtService().sendCanbusData(bArr);
            SystemClock.sleep(50L);
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendNewSylphyAirKey(int key) {
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_PANNEL_TYPE_KEY, 1);
        byte[] bArr = new byte[10];
        bArr[0] = 48;
        bArr[1] = 46;
        bArr[2] = 51;
        bArr[3] = 5;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[6] = 37;
        if (recordInteger != 0 && recordInteger == 2) {
            bArr[7] = 1;
        } else {
            bArr[7] = 1;
        }
        int i = this.mCarType;
        if (i == 21 || i == 23 || i == 168 || i == 169) {
            bArr[7] = 12;
        }
        if (i == 42 || i == 43) {
            int i2 = this.mLogoType;
            if (i2 == 136) {
                bArr[7] = 1;
            } else if (i2 == 137) {
                bArr[7] = 2;
            } else if (recordInteger == 0) {
                bArr[6] = 11;
            } else if (recordInteger == 2) {
                bArr[6] = 13;
            } else if (recordInteger == 1) {
                bArr[6] = 12;
            } else if (recordInteger == 3) {
                bArr[6] = 15;
            } else {
                bArr[7] = 13;
            }
        }
        if (i == 143 || i == 144 || i == 145 || i == 146) {
            if (i == 143 || i == 145) {
                bArr[7] = 1;
            } else {
                bArr[7] = 2;
            }
        }
        int i3 = this.mLogoType;
        if (i3 == 210 || i3 == 212 || i3 == 211 || i3 == 213) {
            if (i3 == 210) {
                bArr[7] = 1;
            } else if (i3 == 212) {
                bArr[7] = 2;
            } else {
                bArr[7] = 3;
            }
        }
        if (i == 99 || i == 100) {
            if (i == 99) {
                bArr[7] = 1;
            } else {
                bArr[7] = 2;
            }
        }
        if (i == 235) {
            int i4 = this.mCarYear;
            if (i4 == 0) {
                bArr[7] = 1;
            } else if (i4 == 1) {
                bArr[7] = 2;
            } else if (i4 == 2) {
                bArr[7] = 3;
            } else if (i4 == 3) {
                bArr[7] = 4;
            } else if (i4 == 4) {
                bArr[7] = 5;
            }
        } else if (i == 236) {
            bArr[7] = 4;
        }
        bArr[8] = -86;
        byte b = 0;
        for (int i5 = 0; i5 < 7; i5++) {
            b = (byte) (b + bArr[i5 + 2]);
        }
        bArr[9] = (byte) (b ^ 255);
        mVWAirkeyState = !mVWAirkeyState;
        try {
            CanApp canApp = mApp;
            if (canApp != null && canApp.getEvtService() != null) {
                mApp.getEvtService().sendCanbusData(bArr);
                mApp.getEvtService().sendCanbusData(bArr);
                mApp.getEvtService().sendCanbusData(bArr);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        Log.i("sendNewSylphyAirKey CYT", "" + EventUtils.bytesToHexString(bArr));
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_CAR_AIR_INFO)) {
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra != null) {
                    Log.i(CamryCan.TAG, "onReceive :" + EventUtils.bytesToHexString(byteArrayExtra));
                    CamryCan.this.mHandler.sendMessage(CamryCan.this.mHandler.obtainMessage(4096, byteArrayExtra));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_408_INFO0)) {
                byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                Log.i(CamryCan.TAG, "onReceive MCU_408_INFO0 = " + EventUtils.bytesToHexString(byteArrayExtra2));
                if ((byteArrayExtra2[2] & 255) != 255 || (byteArrayExtra2[3] & 255) == 255) {
                    CamryCan.m_stBasicInfo.iInstantaneousOffuel = ((byteArrayExtra2[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra2[3] & 255);
                } else {
                    CamryCan.m_stBasicInfo.iInstantaneousOffuel = ((byteArrayExtra2[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra2[3] & 255);
                }
                if ((byteArrayExtra2[4] & 255) == 255 && (byteArrayExtra2[5] & 255) == 255) {
                    CamryCan.m_stBasicInfo.iDrivingOfrange = SupportMenu.USER_MASK;
                } else {
                    CamryCan.m_stBasicInfo.iDrivingOfrange = ((byteArrayExtra2[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra2[5] & 255);
                }
                CamryCan.m_stBasicInfo.iTripHours = byteArrayExtra2[8];
                CamryCan.m_stBasicInfo.iTripMins = byteArrayExtra2[9];
                CamryCan.m_stBasicInfo.iTripSec = byteArrayExtra2[10];
                Log.i(CamryCan.TAG, "m_stBasicInfo.iInstantaneousOffuel = " + CamryCan.m_stBasicInfo.iInstantaneousOffuel);
                Log.i(CamryCan.TAG, "m_stBasicInfo.iDrivingOfrange = " + CamryCan.m_stBasicInfo.iDrivingOfrange);
                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                return;
            }
            if (action.equals(EventUtils.MCU_408_INFO1)) {
                byte[] byteArrayExtra3 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                Log.i(CamryCan.TAG, "onReceive MCU_408_INFO1 = " + EventUtils.bytesToHexString(byteArrayExtra3));
                if ((byteArrayExtra3[2] & 255) == 255 && (byteArrayExtra3[3] & 255) == 255) {
                    CamryCan.m_stBasicInfo.iTripInfo1Hundredkilometers = SupportMenu.USER_MASK;
                } else {
                    CamryCan.m_stBasicInfo.iTripInfo1Hundredkilometers = ((byteArrayExtra3[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra3[3] & 255);
                }
                if ((byteArrayExtra3[4] & 255) == 255 && (byteArrayExtra3[5] & 255) == 255) {
                    CamryCan.m_stBasicInfo.iTripInfo1AverageSpeed = SupportMenu.USER_MASK;
                } else {
                    CamryCan.m_stBasicInfo.iTripInfo1AverageSpeed = (((byteArrayExtra3[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra3[5] & 255)) * 1;
                }
                if ((byteArrayExtra3[6] & 255) == 255 && (byteArrayExtra3[7] & 255) == 255) {
                    CamryCan.m_stBasicInfo.iTripInfo1Accumulatedmileage = SupportMenu.USER_MASK;
                } else {
                    CamryCan.m_stBasicInfo.iTripInfo1Accumulatedmileage = ((byteArrayExtra3[7] & 255) | ((byteArrayExtra3[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) * 1;
                }
                Log.i(CamryCan.TAG, "m_stBasicInfo.iTripInfo1AverageSpeed = " + CamryCan.m_stBasicInfo.iTripInfo1AverageSpeed);
                Log.i(CamryCan.TAG, "m_stBasicInfo.iTripInfo1Accumulatedmileage = " + CamryCan.m_stBasicInfo.iTripInfo1Accumulatedmileage);
                Log.i(CamryCan.TAG, "m_stBasicInfo.iTripInfo1Hundredkilometers = " + CamryCan.m_stBasicInfo.iTripInfo1Hundredkilometers);
                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                return;
            }
            if (action.equals(EventUtils.MCU_408_INFO2)) {
                byte[] byteArrayExtra4 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                Log.i(CamryCan.TAG, "onReceive MCU_408_INFO2 = " + EventUtils.bytesToHexString(byteArrayExtra4));
                if ((byteArrayExtra4[2] & 255) == 255 && (byteArrayExtra4[3] & 255) == 255) {
                    CamryCan.m_stBasicInfo.iTripInfo2Hundredkilometers = SupportMenu.USER_MASK;
                } else {
                    CamryCan.m_stBasicInfo.iTripInfo2Hundredkilometers = ((byteArrayExtra4[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra4[3] & 255);
                }
                if ((byteArrayExtra4[4] & 255) == 255 && (byteArrayExtra4[5] & 255) == 255) {
                    CamryCan.m_stBasicInfo.iTripInfo2AverageSpeed = SupportMenu.USER_MASK;
                } else {
                    CamryCan.m_stBasicInfo.iTripInfo2AverageSpeed = ((byteArrayExtra4[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra4[5] & 255);
                }
                if ((byteArrayExtra4[6] & 255) == 255 && (byteArrayExtra4[7] & 255) == 255) {
                    CamryCan.m_stBasicInfo.iTripInfo2Accumulatedmileage = SupportMenu.USER_MASK;
                } else {
                    CamryCan.m_stBasicInfo.iTripInfo2Accumulatedmileage = (byteArrayExtra4[7] & 255) | ((byteArrayExtra4[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                }
                Log.i(CamryCan.TAG, "m_stBasicInfo.iTripInfo2Hundredkilometers = " + CamryCan.m_stBasicInfo.iTripInfo2Hundredkilometers);
                Log.i(CamryCan.TAG, "m_stBasicInfo.iTripInfo2AverageSpeed = " + CamryCan.m_stBasicInfo.iTripInfo2AverageSpeed);
                Log.i(CamryCan.TAG, "m_stBasicInfo.iTripInfo2Accumulatedmileage = " + CamryCan.m_stBasicInfo.iTripInfo2Accumulatedmileage);
                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                return;
            }
            if (action.equals(EventUtils.MCU_408_CAR_STATUS)) {
                byte[] byteArrayExtra5 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if ((byteArrayExtra5[3] & 128) > 0) {
                    CamryCan.m_stBasicInfo.bAutomatic_wiper_after_backing_out = true;
                } else {
                    CamryCan.m_stBasicInfo.bAutomatic_wiper_after_backing_out = false;
                }
                if ((byteArrayExtra5[4] & 8) > 0) {
                    CamryCan.m_stBasicInfo.bBackRadarSwitchOn = true;
                } else {
                    CamryCan.m_stBasicInfo.bBackRadarSwitchOn = false;
                }
                CamryCan.m_stBasicInfo.byMoodlightingValue = (byte) (((byteArrayExtra5[4] & 255) >> 5) & 7);
                CamryCan.m_stBasicInfo.byIgohomelightingValue = (byte) (((byteArrayExtra5[5] & 255) >> 6) & 3);
                Log.i(CamryCan.TAG, "m_stBasicInfo.byIgohomelightingValue: " + ((int) CamryCan.m_stBasicInfo.byIgohomelightingValue));
                CamryCan.m_stBasicInfo.byWelcomelightingValue = (byte) (((byteArrayExtra5[5] & 255) >> 4) & 3);
                if ((byteArrayExtra5[5] & 8) > 0) {
                    CamryCan.m_stBasicInfo.bDaytimerunninglights = true;
                } else {
                    CamryCan.m_stBasicInfo.bDaytimerunninglights = false;
                }
                CamryCan.m_stBasicInfo.bySndSetType = (byte) (((byteArrayExtra5[5] & 255) >> 1) & 3);
                Log.i(CamryCan.TAG, "m_stBasicInfo.bySndSetType: " + ((int) CamryCan.m_stBasicInfo.bySndSetType));
                if ((byteArrayExtra5[6] & 128) > 0) {
                    CamryCan.m_stBasicInfo.bBlindSpotDetection = true;
                } else {
                    CamryCan.m_stBasicInfo.bBlindSpotDetection = false;
                }
                if ((byteArrayExtra5[6] & 64) > 0) {
                    CamryCan.m_stBasicInfo.bEngineFunOn = true;
                } else {
                    CamryCan.m_stBasicInfo.bEngineFunOn = false;
                }
                Log.i(CamryCan.TAG, "m_stBasicInfo.bEngineFunOn: " + CamryCan.m_stBasicInfo.bEngineFunOn);
                if ((byteArrayExtra5[6] & 32) > 0) {
                    CamryCan.m_stBasicInfo.bWelcomeFunOn = true;
                } else {
                    CamryCan.m_stBasicInfo.bWelcomeFunOn = false;
                }
                if ((byteArrayExtra5[6] & 8) > 0) {
                    CamryCan.m_stBasicInfo.bCarDoorOpen = true;
                } else {
                    CamryCan.m_stBasicInfo.bCarDoorOpen = false;
                }
                CamryCan.m_stBasicInfo.byLanSet = (byte) ((byteArrayExtra5[6] >> 0) & 15);
                CamryCan.m_stBasicInfo.byFuelUnitSet = (byte) (((byteArrayExtra5[7] & 255) >> 6) & 3);
                if ((byteArrayExtra5[7] & 32) > 0) {
                    CamryCan.m_stBasicInfo.byTmpUnitSet = (byte) 1;
                } else {
                    CamryCan.m_stBasicInfo.byTmpUnitSet = (byte) 0;
                }
                if ((byteArrayExtra5[7] & 16) > 0) {
                    CamryCan.m_stBasicInfo.bBlindWarning = true;
                } else {
                    CamryCan.m_stBasicInfo.bBlindWarning = false;
                }
                if ((byteArrayExtra5[7] & 8) > 0) {
                    CamryCan.m_stBasicInfo.bPathwayDeflected = true;
                } else {
                    CamryCan.m_stBasicInfo.bPathwayDeflected = false;
                }
                if ((byteArrayExtra5[7] & 4) > 0) {
                    CamryCan.m_stBasicInfo.bCollisionAvoidanceSystem = true;
                } else {
                    CamryCan.m_stBasicInfo.bCollisionAvoidanceSystem = false;
                }
                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                return;
            }
            if (action.equals(EventUtils.MCU_408_CRUISE_SPEED)) {
                byte[] byteArrayExtra6 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                CamryCan.m_stBasicInfo.byCruiseSpeed1 = byteArrayExtra6[2];
                CamryCan.m_stBasicInfo.byCruiseSpeed2 = byteArrayExtra6[3];
                CamryCan.m_stBasicInfo.byCruiseSpeed3 = byteArrayExtra6[4];
                CamryCan.m_stBasicInfo.byCruiseSpeed4 = byteArrayExtra6[5];
                CamryCan.m_stBasicInfo.byCruiseSpeed5 = byteArrayExtra6[6];
                CamryCan.m_stBasicInfo.byCruiseSpeed6 = byteArrayExtra6[7];
                CamryCan.m_stBasicInfo.byCruiseLimitSpeed1 = byteArrayExtra6[8];
                CamryCan.m_stBasicInfo.byCruiseLimitSpeed2 = byteArrayExtra6[9];
                CamryCan.m_stBasicInfo.byCruiseLimitSpeed3 = byteArrayExtra6[10];
                CamryCan.m_stBasicInfo.byCruiseLimitSpeed4 = byteArrayExtra6[11];
                CamryCan.m_stBasicInfo.byCruiseLimitSpeed5 = byteArrayExtra6[12];
                CamryCan.m_stBasicInfo.byCruiseLimitSpeed6 = byteArrayExtra6[13];
                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                return;
            }
            if (action.equals(EventUtils.MCU_408_MEM_SPEED)) {
                byte[] byteArrayExtra7 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if ((byteArrayExtra7[2] & 128) > 0) {
                    CamryCan.m_stBasicInfo.bMemSpeedOn = true;
                } else {
                    CamryCan.m_stBasicInfo.bMemSpeedOn = false;
                }
                CamryCan.m_stBasicInfo.byCurMemSpeedSel = (byte) (((byteArrayExtra7[2] & 255) >> 2) & 31);
                if ((byteArrayExtra7[2] & 2) > 0) {
                    CamryCan.m_stBasicInfo.bRequestShowMemSpeedFlag = true;
                } else {
                    CamryCan.m_stBasicInfo.bRequestShowMemSpeedFlag = false;
                }
                CamryCan.m_stBasicInfo.byMemSpeed1 = byteArrayExtra7[3];
                CamryCan.m_stBasicInfo.byMemSpeed2 = byteArrayExtra7[4];
                CamryCan.m_stBasicInfo.byMemSpeed3 = byteArrayExtra7[5];
                CamryCan.m_stBasicInfo.byMemSpeed4 = byteArrayExtra7[6];
                CamryCan.m_stBasicInfo.byMemSpeed5 = byteArrayExtra7[7];
                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_INFO_CROWN)) {
                CamryCan.this.upgradeCrownAirInfor(intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA));
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_INFO_CROWN_OTHER)) {
                CamryCan.this.upgradeCrownAirInfor_other(intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA));
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                CamryCan.this.mHandler.removeMessages(4097);
                CamryCan.this.mHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(CamryCan.TAG, "onReceive WHAT_SHOW_WND");
                CamryCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT) || action.equals("com.szchoiceway.eventservice.navmode")) {
                CamryCan.this.updateCarAirWnd();
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                CamryCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                int intExtra = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                CamryCan.this.mBTConnectState = intExtra;
                CamryCan.this.mHandler.sendEmptyMessage(4102);
                if (CamryCan.this.mLogoType == 193 || CamryCan.this.mLogoType == 192) {
                    byte[] bArr = {Golf7CanService.DT_GOLF7_UNIT_INFOR, 1, 107};
                    if (CamryCan.this.mBTConnectState >= 3) {
                        bArr[2] = 123;
                    } else {
                        bArr[2] = 107;
                    }
                    CamryCan.this.SendCmdLstToCanbus(bArr);
                    return;
                }
                if (CamryCan.this.mAirSupplierID != 25 || intExtra == CamryCan.this.mBTstateOld) {
                    return;
                }
                CamryCan.this.mBTstateOld = intExtra;
                CamryCan.this.SendPhoneInfo(intExtra);
                return;
            }
            if (action.equals("AUTONAVI_STANDARD_BROADCAST_SEND")) {
                int intExtra2 = intent.getIntExtra("KEY_TYPE", 0);
                int intExtra3 = intent.getIntExtra(GuideInfoExtraKey.EXTRA_STATE, 0);
                if (intExtra2 != 10001) {
                    if (intExtra3 == 9 || intExtra3 == 12) {
                        CamryCan.this.SendCmdLstToCanbus(new byte[]{-106, 4, 17, 0, 0, 0});
                        return;
                    }
                    return;
                }
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    int i = extras.getInt("TYPE");
                    Log.i(CamryCan.TAG, "type *** = " + i);
                    if (i == 1 || i == 0) {
                        byte[] bArr2 = {-106, 4, 0, 0, 0, 0};
                        extras.getString("CUR_ROAD_NAME");
                        extras.getString("NEXT_ROAD_NAME");
                        int i2 = extras.getInt("ICON");
                        extras.getInt("ROUTE_REMAIN_DIS");
                        extras.getInt("ROUTE_REMAIN_TIME");
                        extras.getInt("ROUTE_ALL_TIME");
                        int i3 = extras.getInt("SEG_REMAIN_DIS");
                        extras.getInt("CAR_DIRECTION");
                        bArr2[2] = 17;
                        if (i2 < 0 || i2 > 32) {
                            bArr2[3] = -1;
                        } else {
                            bArr2[3] = (byte) i2;
                        }
                        switch (i2) {
                            case 2:
                                bArr2[3] = 19;
                                break;
                            case 3:
                                bArr2[3] = 20;
                                break;
                            case 4:
                                bArr2[3] = 18;
                                break;
                            case 5:
                                bArr2[3] = 19;
                                break;
                            case 6:
                                bArr2[3] = 21;
                                break;
                            case 7:
                                bArr2[3] = 22;
                                break;
                            case 8:
                                bArr2[3] = 23;
                                break;
                            case 9:
                                bArr2[3] = 16;
                                break;
                            case 10:
                            default:
                                bArr2[3] = 0;
                                break;
                            case 11:
                                bArr2[3] = 54;
                                break;
                            case 12:
                                bArr2[3] = 40;
                                break;
                            case 13:
                                bArr2[3] = 15;
                                break;
                            case 14:
                                bArr2[3] = 11;
                                break;
                            case 15:
                                bArr2[3] = 3;
                                break;
                            case 16:
                                bArr2[3] = 13;
                                break;
                        }
                        CamryCan.this.SendCmdLstToCanbus(bArr2);
                        bArr2[2] = 18;
                        bArr2[3] = (byte) ((i3 >> 8) & 255);
                        bArr2[4] = (byte) (i3 & 255);
                        CamryCan.this.SendCmdLstToCanbus(bArr2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (action.equals("infi360")) {
                CamryCan.this.mCheckInCam = true;
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                if (CamryCan.this.mCustomerType == 4 || CamryCan.this.mCarType == 277 || CamryCan.this.mCarType == 333 || CamryCan.this.mCarType == 339 || CamryCan.this.mCarType == 350) {
                    try {
                        if (CamryCan.mApp != null && CamryCan.mApp.getEvtService() != null) {
                            CamryCan.this.bmuteState = CamryCan.mApp.getEvtService().IsMuteOn();
                        }
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                    CamryCan.this.mHandler.removeMessages(CamryCan.WHAT_SEND_CROWNOLD_AMP_EVT);
                    CamryCan.this.mHandler.sendEmptyMessageDelayed(CamryCan.WHAT_SEND_CROWNOLD_AMP_EVT, 1000L);
                    byte[] bArr3 = {-124, 2, 8, 1};
                    if (CamryCan.this.bmuteState) {
                        bArr3[3] = 0;
                    } else {
                        bArr3[3] = 1;
                    }
                    CamryCan.this.SendCmdLstToCanbus(bArr3);
                    return;
                }
                return;
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                if (CamryCan.this.mLogoType != 193 && CamryCan.this.mLogoType != 192 && ((CamryCan.this.mLandCruiserYear != 2 || CamryCan.this.mAirSupplierID != 5 || (CamryCan.this.mCarType != 75 && CamryCan.this.mCarType != 74 && CamryCan.this.mCarType != 73)) && ((CamryCan.this.mAirSupplierID != 5 || (CamryCan.this.mCarType != 97 && CamryCan.this.mCarType != 98)) && ((CamryCan.this.mCustomerType != 4 || (CamryCan.this.mLogoType != 136 && CamryCan.this.mLogoType != 137)) && CamryCan.this.mAirSupplierID != 18 && CamryCan.this.mCarType != 277 && CamryCan.this.mCarType != 333 && CamryCan.this.mCarType != 339 && CamryCan.this.mCarType != 350 && (CamryCan.this.mAirSupplierID != 11 || CamryCan.this.mCarType != 72))))) {
                    if (CamryCan.this.mCustomerType == 2) {
                        if (CamryCan.this.mLogoType == 136 || CamryCan.this.mLogoType == 138 || CamryCan.this.mLogoType == 137) {
                            CamryCan.this.SendRadioInfo_CK(1);
                            return;
                        }
                        return;
                    }
                    return;
                }
                CamryCan.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                if (CamryCan.this.mLogoType != 193 && CamryCan.this.mLogoType != 192 && ((CamryCan.this.mLandCruiserYear != 2 || CamryCan.this.mAirSupplierID != 5 || (CamryCan.this.mCarType != 75 && CamryCan.this.mCarType != 74 && CamryCan.this.mCarType != 73)) && ((CamryCan.this.mAirSupplierID != 5 || (CamryCan.this.mCarType != 97 && CamryCan.this.mCarType != 98)) && ((CamryCan.this.mCustomerType != 4 || (CamryCan.this.mLogoType != 136 && CamryCan.this.mLogoType != 137)) && CamryCan.this.mAirSupplierID != 18 && CamryCan.this.mCarType != 277 && CamryCan.this.mCarType != 333 && CamryCan.this.mCarType != 339 && CamryCan.this.mCarType != 350 && (CamryCan.this.mAirSupplierID != 11 || CamryCan.this.mCarType != 72))))) {
                    if (CamryCan.this.mCustomerType == 2) {
                        if (CamryCan.this.mLogoType == 136 || CamryCan.this.mLogoType == 138 || CamryCan.this.mLogoType == 137) {
                            CamryCan.this.SendMediaInforToCan_CK();
                            return;
                        }
                        return;
                    }
                    return;
                }
                CamryCan.this.SendMediaInforToCan();
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (CamryCan.mApp == null || CamryCan.mApp.getEvtService() == null) {
                        return;
                    }
                    CamryCan.this.miValidMode = CamryCan.mApp.getEvtService().getValidMode();
                    Log.i(CamryCan.TAG, "****iValidMode**** == " + CamryCan.this.miValidMode);
                    if (CamryCan.this.mLogoType != 193 && CamryCan.this.mLogoType != 192 && ((CamryCan.this.mLandCruiserYear != 2 || CamryCan.this.mAirSupplierID != 5 || (CamryCan.this.mCarType != 75 && CamryCan.this.mCarType != 74 && CamryCan.this.mCarType != 73)) && ((CamryCan.this.mCustomerType != 4 || (CamryCan.this.mLogoType != 136 && CamryCan.this.mLogoType != 137)) && CamryCan.this.mAirSupplierID != 18 && CamryCan.this.mCarType != 277 && CamryCan.this.mCarType != 333 && CamryCan.this.mCarType != 339 && CamryCan.this.mCarType != 350 && (CamryCan.this.mAirSupplierID != 11 || CamryCan.this.mCarType != 72)))) {
                        if (CamryCan.this.mCustomerType == 2) {
                            if (CamryCan.this.mLogoType == 136 || CamryCan.this.mLogoType == 138 || CamryCan.this.mLogoType == 137) {
                                CamryCan camryCan = CamryCan.this;
                                camryCan.SendModeInfo_CK(camryCan.miValidMode);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    CamryCan camryCan2 = CamryCan.this;
                    camryCan2.SendModeInfo(camryCan2.miValidMode);
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals("btmusictitle")) {
                CamryCan.this.btMusicTitle = intent.getStringExtra("musictitle");
                CamryCan.this.SendMediaInforToCan();
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_AV_STATUS)) {
                CamryCan.this.btSong = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                Log.i(CamryCan.TAG, "btSong: " + CamryCan.this.btSong);
                return;
            }
            if (action.equals(EventUtils.Q50_CAR_AVM_INFO)) {
                byte[] byteArrayExtra8 = intent.getByteArrayExtra(EventUtils.Q50_CAR_AVM);
                byte[] bArr4 = new byte[byteArrayExtra8.length + 2];
                bArr4[1] = 120;
                ArrayCopyUtil.arraycopy(byteArrayExtra8, 1, bArr4, 2, byteArrayExtra8.length - 1);
                Log.i(CamryCan.TAG, "onReceive: Q50_CAR_AVM_INFO" + EventUtils.bytesToHexString(bArr4));
                if (CamryCan.this.mProcessHandler != null) {
                    CamryCan.this.mProcessHandler.sendMessage(CamryCan.this.mProcessHandler.obtainMessage(bArr4[1], bArr4));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.CAN_CAR_ORIGINAL_CD_EVT)) {
                Log.i(CamryCan.TAG, EventUtils.CAN_CAR_ORIGINAL_CD_EVT);
                CamryCan.this.mHandler.removeMessages(CamryCan.WHAT_CAN_CAR_CONSOLE_EVT);
                Message messageObtainMessage = CamryCan.this.mHandler.obtainMessage();
                messageObtainMessage.what = CamryCan.WHAT_CAN_CAR_CONSOLE_EVT;
                messageObtainMessage.arg1 = 100;
                CamryCan.this.mHandler.sendMessage(messageObtainMessage);
                return;
            }
            if (action.equals("Youtai_State")) {
                CamryCan camryCan3 = CamryCan.this;
                camryCan3.bYouTaiCarNew = camryCan3.mProvider.getRecordBoolean("Sys_YouTai_Car_Set", CamryCan.this.bYouTaiCarNew);
                if (CamryCan.this.bYouTaiCarNew) {
                    byte[] bArr5 = {-18, 2, 1, 0};
                    CamryCan.this.SendCmdLstToCanbus(bArr5);
                    CamryCan.this.SendCmdLstToCanbus(bArr5);
                    CamryCan.this.SendCmdLstToCanbus(bArr5);
                    return;
                }
                byte[] bArr6 = {-18, 2, 0, 0};
                CamryCan.this.SendCmdLstToCanbus(bArr6);
                CamryCan.this.SendCmdLstToCanbus(bArr6);
                CamryCan.this.SendCmdLstToCanbus(bArr6);
                return;
            }
            if (action.equals(EventUtils.ACTION_HOST_MCU_BUTTON_KEY)) {
                int intExtra4 = intent.getIntExtra(EventUtils.EXTRA_HOST_KEY, 0);
                byte byteExtra = intent.getByteExtra(EventUtils.EXTRA_HOST_STATUS_KEY, (byte) 0);
                Log.i(CamryCan.TAG, "iKey ikeyState = " + intExtra4 + " | " + ((int) byteExtra));
                CamryCan.this.setCarVolToCan(intExtra4, byteExtra);
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                CamryCan.this.mX = intent.getIntExtra("xx", 0);
                CamryCan.this.mY = intent.getIntExtra("yy", 0);
                CamryCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                CamryCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                CamryCan.this.downUpState = intent.getIntExtra("State", 0);
                Log.i(CamryCan.TAG, "mX = " + CamryCan.this.mX + ", mY = " + CamryCan.this.mY);
                if (((CamryCan.this.mAirSupplierID != 1 && CamryCan.this.mAirSupplierID != 18) || CamryCan.this.mCustomerType != 13) && (CamryCan.this.mCarType != 277 || CamryCan.this.mAirSupplierID != 11)) {
                    if (CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26) {
                        CamryCan camryCan4 = CamryCan.this;
                        camryCan4.mXpos = (int) (((((double) camryCan4.mX) * 1.0d) / ((double) CamryCan.this.mScreenWidth)) * 1024.0d);
                        CamryCan camryCan5 = CamryCan.this;
                        camryCan5.mYpos = (int) (((((double) camryCan5.mY) * 1.0d) / ((double) CamryCan.this.mScreenHeight)) * 1024.0d);
                        CamryCan camryCan6 = CamryCan.this;
                        camryCan6.sendTouchPosXinpu(camryCan6.mXpos, CamryCan.this.mYpos, CamryCan.this.downUpState);
                        return;
                    }
                    return;
                }
                CamryCan camryCan7 = CamryCan.this;
                camryCan7.mXpos = (int) (((((double) camryCan7.mX) * 1.0d) / ((double) CamryCan.this.mScreenWidth)) * 255.0d);
                CamryCan camryCan8 = CamryCan.this;
                camryCan8.mYpos = (int) (((((double) camryCan8.mY) * 1.0d) / ((double) CamryCan.this.mScreenHeight)) * 255.0d);
                CamryCan camryCan9 = CamryCan.this;
                camryCan9.sendTouchPosTangDu(camryCan9.mXpos, CamryCan.this.mYpos, CamryCan.this.downUpState);
                return;
            }
            if (action.equals("android.intent.action.TIME_TICK")) {
                Log.i(CamryCan.TAG, "onReceive Intent.ACTION_TIME_TICK");
                CamryCan.this.mHandler.sendEmptyMessageDelayed(CamryCan.WHAT_SEND_ARM_SYS_TIME_EVT, 0L);
                return;
            }
            if (action.equals("android.intent.action.TIME_SET")) {
                Log.i(CamryCan.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
                CamryCan.this.mHandler.sendEmptyMessageDelayed(CamryCan.WHAT_SEND_ARM_SYS_TIME_EVT, 0L);
                return;
            }
            if (action.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                String stringExtra = intent.getStringExtra("reason");
                if ("homekey".equals(stringExtra) || "recentapps".equals(stringExtra)) {
                    Log.i(CamryCan.TAG, "homekey");
                    if (CamryCan.this.mIsCarAirShow) {
                        CamryCan.this.mHandler.removeMessages(4097);
                        CamryCan.this.mHandler.sendEmptyMessageDelayed(4097, 0L);
                    }
                    try {
                        if (CamryCan.mApp.getEvtService() == null || !CamryCan.mApp.getEvtService().IsBackCarConneted()) {
                            return;
                        }
                        if ((CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 18) && CamryCan.this.mCustomerType == 13) {
                            CamryCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 32, 0});
                            return;
                        }
                        return;
                    } catch (RemoteException e3) {
                        e3.printStackTrace();
                        return;
                    }
                }
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_CONTACT_NUM)) {
                String stringExtra2 = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                Log.i(CamryCan.TAG, "ConTract num 0 = " + stringExtra2);
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                Log.i(CamryCan.TAG, "ConTract num = " + stringExtra2);
                CamryCan.this.mStrTelNum = stringExtra2;
                CamryCan.this.SendBTDataToCan();
                return;
            }
            if (action.equals("UI_NUM_CHWY_UI4_NAVI_sendCarAirKey")) {
                byte[] bArr7 = {-32, 2, 0, 1};
                byte intExtra5 = (byte) intent.getIntExtra("CAN_KEY_CODE", 0);
                bArr7[2] = intExtra5;
                CamryCan.this.SendCmdLstToCanbus(bArr7);
                SystemClock.sleep(50L);
                byte[] bArr8 = {-32, 2, 0, 0};
                bArr8[2] = intExtra5;
                CamryCan.this.SendCmdLstToCanbus(bArr8);
                return;
            }
            if (action.equals(EventUtils.ACTION_CAR_AIR_DATA_REQUEST)) {
                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, CamryCan.this.mCarAirState);
                CamryCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FengTian.CamryCan.3
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    CamryCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.CamryCan.3.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                CamryCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(CamryCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 1) {
                                OnHandleCanKeyCmdXP(bydata);
                                return;
                            }
                            if (b == 3) {
                                OnHandleCanRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 16) {
                                OnHandleCkSourceInfoCmd(bydata);
                                return;
                            }
                            if (b == 77) {
                                OnHandleGyroInfoCmd(bydata);
                                return;
                            }
                            if (b == 80) {
                                OnHandleCanCarEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b == 93) {
                                OnHandleCkMICSelectInfoCmd(bydata);
                                return;
                            }
                            if (b == 106) {
                                OnHandleCanCarSpeedInfoCmd1(bydata);
                                return;
                            }
                            if (b == 112) {
                                OnHandleCanMileFuelInfoCmd(bydata);
                                return;
                            }
                            if (b == 22) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 23) {
                                if (CamryCan.this.mAirSupplierID != 12 && CamryCan.this.mAirSupplierID != 26) {
                                    if (CamryCan.this.mAirSupplierID == 5 && CamryCan.this.mCustomerType == 5) {
                                        if (CamryCan.this.mCarType == 143 || CamryCan.this.mCarType == 144 || CamryCan.this.mCarType == 145 || CamryCan.this.mCarType == 146) {
                                            onHandleCANPOWERAMPLIFIERSTATECMD(bydata);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                OnHandleCanAmpInforCmd(bydata);
                                return;
                            }
                            if (b == 120) {
                                if (CamryCan.this.mLogoType == 35 || CamryCan.this.mLogoType == 34 || CamryCan.this.mLogoType == 37 || CamryCan.this.mLogoType == 40) {
                                    onXbsInfi360InfoEvt(bydata);
                                    return;
                                }
                                return;
                            }
                            if (b != 121) {
                                switch (b) {
                                    case 29:
                                        if (CamryCan.this.mAirSupplierID == 11 && (CamryCan.this.mCarType == 30 || CamryCan.this.mCarType == 31)) {
                                            OnHandleCanInfiQ50LFrontRadarInfoCmd(bydata);
                                        } else {
                                            OnHandleCanFrontRadarInfoCmd(bydata);
                                        }
                                        break;
                                    case 30:
                                        if (CamryCan.this.mAirSupplierID != 5 || (CamryCan.this.mCarType != 143 && CamryCan.this.mCarType != 144 && CamryCan.this.mCarType != 145 && CamryCan.this.mCarType != 146)) {
                                            if (CamryCan.this.mAirSupplierID != 11 || (CamryCan.this.mCarType != 31 && CamryCan.this.mCarType != 30)) {
                                                if (CamryCan.this.mAirSupplierID == 5 && (CamryCan.this.mCarType == 126 || CamryCan.this.mCarType == 127 || CamryCan.this.mCarType == 198)) {
                                                    OnHandleCanBackRadarPajieluoInfoCmd(bydata);
                                                } else {
                                                    OnHandleCanBackRadarInfoCmd(bydata);
                                                }
                                            } else {
                                                OnHandleCanInfiQ50LBackRadarInfoCmd(bydata);
                                            }
                                        } else {
                                            OnHandleCanBackRadarOulandInfoCmd(bydata);
                                        }
                                        break;
                                    case 31:
                                        OnHandleCanHybridIndicateCmd(bydata);
                                        break;
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        if ((CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 18) && CamryCan.this.mCarType == 334) {
                                            OnHandleCanAirCmd_RX5(bydata);
                                        } else {
                                            OnHandleCanTripInfoCmd(bydata);
                                        }
                                        break;
                                    case 34:
                                        if ((CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 18) && CamryCan.this.mCarType == 334) {
                                            OnHandleCanBackRadarInfoRX5Cmd(bydata);
                                        } else {
                                            OnHandleCanCurrentTripInfoCmd(bydata);
                                        }
                                        break;
                                    case 35:
                                        OnHandleCanHistoryTripInfoCmd(bydata);
                                        break;
                                    case 36:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                    case 37:
                                        OnHandleCanTpmsInfoCmd(bydata);
                                        break;
                                    case 38:
                                        if (CamryCan.this.mCarType == 334) {
                                            if (CamryCan.this.mAirSupplierID != 1) {
                                                OnHandleCanRWRX5VehicleControlSetCmd(bydata);
                                            }
                                        } else if (CamryCan.this.mCarType != 103 && CamryCan.this.mCarType != 104) {
                                            if (CamryCan.this.mAirSupplierID != 5 || (CamryCan.this.mCarType != 98 && CamryCan.this.mCarType != 97)) {
                                                try {
                                                    if (CamryCan.mApp.getEvtService().IsBackCarConneted()) {
                                                        if ((CamryCan.this.mCarType == 43 || CamryCan.this.mCarType == 42 || CamryCan.this.mCarType == 235 || CamryCan.this.mCarType == 236 || CamryCan.this.mCarType == 100 || CamryCan.this.mCarType == 99 || CamryCan.this.mCarType == 277) && bydata.length < 7) {
                                                            OnHandleCanWheelTrackCmdCyt(bydata);
                                                        }
                                                    } else {
                                                        OnHandleCanVehicleControlSetCmd(bydata);
                                                    }
                                                } catch (RemoteException e) {
                                                    e.printStackTrace();
                                                    return;
                                                }
                                            } else {
                                                OnHandleCanDaQieVehicleControlSetCmd(bydata);
                                            }
                                        } else {
                                            OnHandleCanWheelTrackCmd_K3(bydata);
                                        }
                                        break;
                                    case 39:
                                        OnHandleCanPastFifteenHistoryTripInfoCmd(bydata);
                                        break;
                                    case 40:
                                        Log.e(CamryCan.TAG, "************CAN_AIR_INFO_CMD**********");
                                        if (CamryCan.this.mCarType == 80 || CamryCan.this.mCarType == 81) {
                                            if (CamryCan.this.mAirSupplierID == 8) {
                                                onCrownCarAirInforEvt(bydata);
                                            } else {
                                                OnHandleCanAirCmd(bydata);
                                            }
                                        } else if (CamryCan.this.mCarType != 174 && CamryCan.this.mCarType != 175) {
                                            if (CamryCan.this.mAirSupplierID != 8 || (CamryCan.this.mCarType != 127 && CamryCan.this.mCarType != 126)) {
                                                if (CamryCan.this.mAirSupplierID != 26 || CamryCan.this.mCarType != 277 || CamryCan.this.mCarYear != 1) {
                                                    OnHandleCanAirCmd(bydata);
                                                }
                                            } else {
                                                OnHandleCanAirPajieluoCmd_haoshouyin(bydata);
                                            }
                                        } else {
                                            OnHandleCanAirCmd_Crown_old(bydata);
                                        }
                                        break;
                                    case 41:
                                        if (CamryCan.this.mCarType != 104 && CamryCan.this.mCarType != 103) {
                                            if (CamryCan.this.mAirSupplierID == 11 && (CamryCan.this.mCarType == 30 || CamryCan.this.mCarType == 31)) {
                                                OnHandleCanWheelTrackCmdK3(bydata);
                                            } else {
                                                OnHandleCanWheelTrackCmd(bydata);
                                            }
                                        } else {
                                            OnHandleCanWheelTrackCmdK3(bydata);
                                        }
                                        break;
                                    default:
                                        switch (b) {
                                            case 48:
                                                OnHandleCanVersionCmd(bydata);
                                                break;
                                            case 49:
                                                if (CamryCan.this.mAirSupplierID == 11 && (CamryCan.this.mCarType == 30 || CamryCan.this.mCarType == 31)) {
                                                    onXbsCommandInfiKeyEvt(bydata);
                                                } else {
                                                    OnHandleCanPwrAMPInfoCmd(bydata);
                                                }
                                                break;
                                            case 50:
                                                if (CamryCan.this.mAirSupplierID == 11 && (CamryCan.this.mCarType == 30 || CamryCan.this.mCarType == 31)) {
                                                    onXbsMidiaInfoEvt(bydata);
                                                } else {
                                                    OnHandleCanPwrAMPSysInfoCmd(bydata);
                                                }
                                                break;
                                            default:
                                                switch (b) {
                                                    case 52:
                                                        OnHandleCanODOMileageInfoCmd(bydata);
                                                        break;
                                                    case 53:
                                                        if (CamryCan.this.mCarType != 92 && CamryCan.this.mCarType != 93) {
                                                            if (CamryCan.this.mAirSupplierID != 5 || (CamryCan.this.mCarType != 126 && CamryCan.this.mCarType != 127 && CamryCan.this.mCarType != 198)) {
                                                                if (CamryCan.this.mAirSupplierID != 17 || (CamryCan.this.mCarType != 269 && CamryCan.this.mCarType != 272)) {
                                                                    if (CamryCan.this.mAirSupplierID == 5) {
                                                                        OnHandleCanCarPaJieLuoSpeedInfoCmd(bydata);
                                                                    } else {
                                                                        OnHandleCanSeatHotCmd(bydata);
                                                                    }
                                                                } else {
                                                                    OnHandleCanMileFuelInfoCmd_LZ(bydata);
                                                                }
                                                            } else {
                                                                OnHandleCanCarPaJieLuoSpeedInfoCmd(bydata);
                                                            }
                                                        } else {
                                                            OnHandleMACanCarEngineSpeedCmd(bydata);
                                                        }
                                                        break;
                                                    case 54:
                                                        if (CamryCan.this.mLogoType == 192 || CamryCan.this.mLogoType == 193) {
                                                            OnHandleCanCarMediaCmd(bydata);
                                                        } else {
                                                            OnHandleCanTantuLanSetCmd(bydata);
                                                        }
                                                        break;
                                                    case 55:
                                                        OnHandleCanBackScreenInfoCmd(bydata);
                                                        break;
                                                    case 56:
                                                        if (CamryCan.this.mAirSupplierID == 8) {
                                                            if (CamryCan.this.mCarType == 80 || CamryCan.this.mCarType == 81) {
                                                                onCrownCarAirInforEvt_Other(bydata);
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        switch (b) {
                                                            case 64:
                                                                OnHandleCanPajieluoVoltageInfoCmd(bydata);
                                                                break;
                                                            case 65:
                                                                if (CamryCan.this.mAirSupplierID != 5 || (CamryCan.this.mCarType != 126 && CamryCan.this.mCarType != 127 && CamryCan.this.mCarType != 198)) {
                                                                    if (CamryCan.this.mAirSupplierID != 5 || (CamryCan.this.mCarType != 143 && CamryCan.this.mCarType != 144 && CamryCan.this.mCarType != 145 && CamryCan.this.mCarType != 146)) {
                                                                        if (CamryCan.this.mAirSupplierID == 5 && (CamryCan.this.mCarType == 97 || CamryCan.this.mCarType == 98)) {
                                                                            OnHandleCanPwrAMPInfoXFYDaQieCmd(bydata);
                                                                        } else {
                                                                            OnHandleCanCrownCarbodyInforCmd(bydata);
                                                                        }
                                                                    } else {
                                                                        onHandleCANPOWERAMPLIFIERSTATECMD(bydata);
                                                                    }
                                                                } else {
                                                                    OnHandleCanAmpInforCmd(bydata);
                                                                }
                                                                break;
                                                            case 66:
                                                                OnHandleMACanCarSetInfoCmdCs95(bydata);
                                                                break;
                                                            default:
                                                                switch (b) {
                                                                    case 82:
                                                                        OnHandleCanTurnLightCmd(bydata);
                                                                        break;
                                                                    case 83:
                                                                        if (CamryCan.this.mCarType != 92 && CamryCan.this.mCarType != 93) {
                                                                            if (CamryCan.this.mCarType == 80 || CamryCan.this.mCarType == 81) {
                                                                                OnHandleCanBNRHuangguanDriverAssistInfoCmd(bydata);
                                                                            }
                                                                        } else {
                                                                            OnHandleMACanCarBTStatusInfoCmd(bydata);
                                                                        }
                                                                        break;
                                                                    case 84:
                                                                        if (CamryCan.this.mCarType == 92 || CamryCan.this.mCarType == 93) {
                                                                            OnHandleMACanCarPlayInfoCmd(bydata);
                                                                        }
                                                                        break;
                                                                    case 85:
                                                                        OnHandleXfyCarAirInfo(bydata);
                                                                        break;
                                                                    case 86:
                                                                        OnHandleCanRearAirInfoCmd(bydata);
                                                                        break;
                                                                    case 87:
                                                                        OnHandleCanVersionCmd(bydata);
                                                                        break;
                                                                    default:
                                                                        switch (b) {
                                                                            case 95:
                                                                                OnHandleCkAmbientLightInfoCmd(bydata);
                                                                                break;
                                                                            case 96:
                                                                                if (CamryCan.this.mAirSupplierID != 18) {
                                                                                    OnHandleCanPajieluoTpmsInfoCmd(bydata);
                                                                                }
                                                                                break;
                                                                            case 97:
                                                                                OnHandleCanBadaoDiscInfo1Cmd(bydata);
                                                                                break;
                                                                            case 98:
                                                                                OnHandleCanBadaoDiscInfo2Cmd(bydata);
                                                                                break;
                                                                            default:
                                                                                switch (b) {
                                                                                    case 100:
                                                                                        OnHandleCanBadaoPanelKeyCmd(bydata);
                                                                                        break;
                                                                                    case 101:
                                                                                        if (CamryCan.this.mCarType == 164 || CamryCan.this.mCarType == 165 || CamryCan.this.mCarType == 285 || CamryCan.this.mCarType == 272 || CamryCan.this.mCarType == 269) {
                                                                                            OnHandleCanRockerInfoCmd(bydata);
                                                                                        } else {
                                                                                            OnHandleCanBadaoDiscInfo3Cmd(bydata);
                                                                                        }
                                                                                        break;
                                                                                    case 102:
                                                                                        if (CamryCan.this.mCarType == 334) {
                                                                                            if (CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 18) {
                                                                                                OnHandleCanRWRX5VehicleControlSetCmd(bydata);
                                                                                            }
                                                                                        } else {
                                                                                            OnHandleCanPradaoRearScreenInfoCmd(bydata);
                                                                                        }
                                                                                        break;
                                                                                    case 103:
                                                                                        if (CamryCan.this.mAirSupplierID == 1) {
                                                                                            OnHandleCanRX5TurnLightCmd(bydata);
                                                                                        }
                                                                                        break;
                                                                                    case 104:
                                                                                        if (CamryCan.this.mAirSupplierID == 18) {
                                                                                            OnHandleCanCarAirAndBackCarCmd(bydata);
                                                                                        } else {
                                                                                            OnHandleCanCarEngineSpeedCmd1(bydata);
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
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            if (CamryCan.this.mAirSupplierID == 11) {
                                onXbsInfiCarVolEvt(bydata);
                            }
                        }

                        public void OnHandleGyroInfoCmd(byte[] byData) {
                            Log.i(CamryCan.TAG, "OnHandleGyroInfoCmd: " + EventUtils.bytesToHexString(byData));
                        }

                        public void OnHandleCkMICSelectInfoCmd(byte[] byData) {
                            Log.i(CamryCan.TAG, "OnHandleCkMICSelectInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if ((byData[3] & 1) > 0) {
                                CamryCan.m_stBasicInfo.bMicSelect = true;
                            } else {
                                CamryCan.m_stBasicInfo.bMicSelect = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCkSourceInfoCmd(byte[] byData) {
                            Log.i(CamryCan.TAG, "OnHandleCkSourceInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if (byData.length < 4) {
                                return;
                            }
                            int i = 0;
                            if (byData[3] == 1) {
                                i = EventUtils.CARTYPE_FORD_RANGER_HI;
                            } else if (byData[3] == 2) {
                                i = EventUtils.CARTYPE_FORD_RANGER_LO;
                            } else if (byData[3] == 3) {
                                i = 242;
                            } else if (byData[3] == 4) {
                                i = EventUtils.CARTYPE_TOYOTA_ALPHA_HI;
                            } else if (byData[3] == 5) {
                                int intValue = EventUtils.eSrcMode.SRC_BTMUSIC.getIntValue();
                                Intent intent = new Intent(EventUtils.ACTION_CHANGE_MODE_EVENT);
                                intent.putExtra(EventUtils.ACTION_MODE_DATA, intValue);
                                CamryCan.this.mContext.sendBroadcast(intent);
                            } else if (byData[3] == 6) {
                                i = 105;
                            } else if (byData[3] == 7) {
                                i = 55;
                            } else if (byData[3] == 8) {
                                EventUtils.startActivityIfNotRuning(CamryCan.this.mContext, CanbusStartService.ACTION_CARPLAY_MESSAGE, "com.zjinnova.zlink.main.view.SplashActivity");
                            }
                            if (i != 0) {
                                Log.i(CamryCan.TAG, "SourceInfo key Num == " + i);
                                if (CamryCan.mApp != null) {
                                    CamryCan.sendBroadcastCanKeyExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i);
                                }
                            }
                        }

                        public void OnHandleCkAmbientLightInfoCmd(byte[] byData) {
                            Log.i(CamryCan.TAG, "OnHandleCkAmbientLightInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if (byData.length < 7) {
                                return;
                            }
                            Intent intent = new Intent("CanUtils.CAN_CK_AMBIENT_LIGHT_DATA_INFO_EVT");
                            intent.putExtra("info1", byData);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            if ((byData[3] & 128) > 0) {
                                CamryCan.m_stBasicInfo.bLightSpeed = true;
                            } else {
                                CamryCan.m_stBasicInfo.bLightSpeed = false;
                            }
                            if ((byData[3] & 64) > 0) {
                                CamryCan.m_stBasicInfo.bLightRotateSpeed = true;
                            } else {
                                CamryCan.m_stBasicInfo.bLightRotateSpeed = false;
                            }
                            if ((byData[3] & 32) > 0) {
                                CamryCan.m_stBasicInfo.bLightAccelerator = true;
                            } else {
                                CamryCan.m_stBasicInfo.bLightAccelerator = false;
                            }
                            if ((byData[3] & 16) > 0) {
                                CamryCan.m_stBasicInfo.bLightRadar = true;
                            } else {
                                CamryCan.m_stBasicInfo.bLightRadar = false;
                            }
                            if ((byData[3] & 8) > 0) {
                                CamryCan.m_stBasicInfo.bAuto7ColorGradient = true;
                            } else {
                                CamryCan.m_stBasicInfo.bAuto7ColorGradient = false;
                            }
                            if ((byData[3] & 4) > 0) {
                                CamryCan.m_stBasicInfo.bAuto7ColorJump = true;
                            } else {
                                CamryCan.m_stBasicInfo.bAuto7ColorJump = false;
                            }
                            if ((byData[3] & 2) > 0) {
                                CamryCan.m_stBasicInfo.bAuto3ColorGradient = true;
                            } else {
                                CamryCan.m_stBasicInfo.bAuto3ColorGradient = false;
                            }
                            if ((byData[3] & 1) > 0) {
                                CamryCan.m_stBasicInfo.bAuto3ColorJump = true;
                            } else {
                                CamryCan.m_stBasicInfo.bAuto3ColorJump = false;
                            }
                            CamryCan.m_stBasicInfo.iFixedColorSet = byData[4] & 255;
                            CamryCan.m_stBasicInfo.iRValue = byData[5] & 255;
                            CamryCan.m_stBasicInfo.iGValue = byData[6] & 255;
                            CamryCan.m_stBasicInfo.iBValue = byData[7] & 255;
                        }

                        public void OnHandleCanKeyCmdXP(byte[] bydata) {
                            if (bydata[4] == 1) {
                                int unused = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused2 = CamryCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused3 = CamryCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(CamryCan.TAG, "iCanCar_button == " + CamryCan.iCanCar_button);
                                    int unused4 = CamryCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused5 = CamryCan.receive_can_key_time = 0;
                                if (CamryCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused6 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (CamryCan.iCanCar_button <= 255) {
                                        if (CamryCan.iCanCar_button == 1) {
                                            int unused7 = CamryCan.g_byKeyVal = 18;
                                        } else if (CamryCan.iCanCar_button == 2) {
                                            int unused8 = CamryCan.g_byKeyVal = 19;
                                        } else if (CamryCan.iCanCar_button == 3) {
                                            int unused9 = CamryCan.g_byKeyVal = 2;
                                        } else if (CamryCan.iCanCar_button == 4) {
                                            int unused10 = CamryCan.g_byKeyVal = 3;
                                        } else if (CamryCan.iCanCar_button == 5) {
                                            int unused11 = CamryCan.g_byKeyVal = 16;
                                        } else if (CamryCan.iCanCar_button == 6) {
                                            try {
                                                if (CamryCan.mApp != null && CamryCan.mApp.getEvtService() != null) {
                                                    if (CamryCan.mApp.getEvtService().GetBTStatus() == 4 || CamryCan.mApp.getEvtService().GetBTStatus() == 5) {
                                                        int unused12 = CamryCan.g_byKeyVal = 23;
                                                    } else {
                                                        int unused13 = CamryCan.g_byKeyVal = 116;
                                                    }
                                                }
                                            } catch (RemoteException e) {
                                                e.printStackTrace();
                                            }
                                        } else if (CamryCan.iCanCar_button == 7) {
                                            try {
                                                if (CamryCan.mApp != null && CamryCan.mApp.getEvtService() != null) {
                                                    if (CamryCan.mApp.getEvtService().GetBTStatus() == 6 || CamryCan.mApp.getCarPlayPhoneCallStatus()) {
                                                        int unused14 = CamryCan.g_byKeyVal = 22;
                                                    } else {
                                                        int unused15 = CamryCan.g_byKeyVal = 17;
                                                    }
                                                }
                                            } catch (RemoteException e2) {
                                                e2.printStackTrace();
                                            }
                                        } else if (CamryCan.iCanCar_button == 8) {
                                            int unused16 = CamryCan.g_byKeyVal = 23;
                                        } else if (CamryCan.iCanCar_button == 9) {
                                            int unused17 = CamryCan.g_byKeyVal = 17;
                                        } else if (CamryCan.iCanCar_button == 10) {
                                            int unused18 = CamryCan.g_byKeyVal = 23;
                                        } else if (CamryCan.iCanCar_button == 15) {
                                            int unused19 = CamryCan.g_byKeyVal = 247;
                                        } else if (CamryCan.iCanCar_button == 16) {
                                            int unused20 = CamryCan.g_byKeyVal = 22;
                                        } else if (CamryCan.iCanCar_button == 23) {
                                            int unused21 = CamryCan.g_byKeyVal = 9;
                                        } else if (CamryCan.iCanCar_button == 24) {
                                            int unused22 = CamryCan.g_byKeyVal = 6;
                                        }
                                        int unused23 = CamryCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                CamryCan.access$3608();
                                if (CamryCan.iCanCar_button == 1) {
                                    int unused24 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused25 = CamryCan.g_byKeyVal = 18;
                                } else if (CamryCan.iCanCar_button == 2) {
                                    int unused26 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused27 = CamryCan.g_byKeyVal = 19;
                                } else if (CamryCan.iCanCar_button != 7) {
                                    if (CamryCan.iCanCar_button == 3) {
                                        if (CamryCan.receive_can_key_time == 3) {
                                            int unused28 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                            int unused29 = CamryCan.g_byKeyVal = 7;
                                        }
                                    } else if (CamryCan.iCanCar_button == 4) {
                                        if (CamryCan.receive_can_key_time == 3) {
                                            int unused30 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                            int unused31 = CamryCan.g_byKeyVal = 8;
                                        }
                                    } else {
                                        int unused32 = CamryCan.g_byKeyVal = 0;
                                    }
                                }
                            }
                            if (CamryCan.iCAN_RECE_BUTTON_FLAG != 0 || CamryCan.g_byKeyVal == 0) {
                                return;
                            }
                            if (CamryCan.mApp != null) {
                                CamryCan.sendBroadcastCanKeyExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", CamryCan.g_byKeyVal);
                            }
                            int unused33 = CamryCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanRockerInfoCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanRockerInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                int unused = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused2 = CamryCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused3 = CamryCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(CamryCan.TAG, "iCanCar_button == " + CamryCan.iCanCar_button);
                                    int unused4 = CamryCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused5 = CamryCan.receive_can_key_time = 0;
                                if (CamryCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused6 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (CamryCan.iCanCar_button <= 255) {
                                        if (CamryCan.iCanCar_button == 16) {
                                            int unused7 = CamryCan.g_byKeyVal = 18;
                                        } else if (CamryCan.iCanCar_button == 17) {
                                            int unused8 = CamryCan.g_byKeyVal = 19;
                                        } else if (CamryCan.iCanCar_button == 1 || CamryCan.iCanCar_button == 6 || CamryCan.iCanCar_button == 7 || CamryCan.iCanCar_button == 8) {
                                            int unused9 = CamryCan.g_byKeyVal = 3;
                                        } else if (CamryCan.iCanCar_button == 2 || CamryCan.iCanCar_button == 3 || CamryCan.iCanCar_button == 4 || CamryCan.iCanCar_button == 5) {
                                            int unused10 = CamryCan.g_byKeyVal = 2;
                                        } else if (CamryCan.iCanCar_button == 18) {
                                            int unused11 = CamryCan.g_byKeyVal = 6;
                                        } else if (CamryCan.iCanCar_button == 19) {
                                            int unused12 = CamryCan.g_byKeyVal = 85;
                                        } else if (CamryCan.iCanCar_button == 20) {
                                            int unused13 = CamryCan.g_byKeyVal = 9;
                                        } else if (CamryCan.iCanCar_button == 21) {
                                            int unused14 = CamryCan.g_byKeyVal = 242;
                                        } else if (CamryCan.iCanCar_button == 22) {
                                            int unused15 = CamryCan.g_byKeyVal = 55;
                                        }
                                        int unused16 = CamryCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                CamryCan.access$3608();
                                if (CamryCan.iCanCar_button != 1 && CamryCan.iCanCar_button != 2) {
                                    int unused17 = CamryCan.g_byKeyVal = 0;
                                } else {
                                    int unused18 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                }
                            }
                            if (CamryCan.iCAN_RECE_BUTTON_FLAG != 0 || CamryCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(CamryCan.TAG, "Can key Num == " + CamryCan.g_byKeyVal);
                            if (CamryCan.mApp != null) {
                                CamryCan.sendBroadcastCanKeyExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", CamryCan.g_byKeyVal);
                            }
                            int unused19 = CamryCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanMileFuelInfoCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanMileFuelInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            CamryCan.m_stBasicInfo.strInstantaneousFuelConsumption = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[4] & 255) * 256) + (bydata[3] & 255)) * 0.1f)) + " L/100KM";
                            CamryCan.m_stBasicInfo.strAverageFuelConsumptionAfterRefuelingk = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[6] & 255) * 256) + (bydata[5] & 255)) * 0.1f)) + " L/100KM";
                            CamryCan.m_stBasicInfo.strContinuousMileage = (((bydata[8] & 255) * 256) + (bydata[7] & 255)) + "KM";
                            CamryCan.m_stBasicInfo.strDrivenDistance = (((bydata[10] & 255) * 256) + (bydata[9] & 255)) + "KM";
                            CamryCan.m_stBasicInfo.strAverageSpeed = (bydata[11] & 255) + "KM/H";
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanMileFuelInfoCmd_LZ(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanMileFuelInfoCmd_LZ: " + EventUtils.bytesToHexString(bydata));
                            CamryCan.this.bCarSpeedUnitkmh = CamryCan.this.mProvider.getRecordBoolean("Sys_Car_Speed_Unit", true);
                            if (CamryCan.this.bCarSpeedUnitkmh) {
                                CamryCan.m_stBasicInfo.strInstantaneousFuelConsumption = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[3] & 255) * 256) + (bydata[4] & 255)) * 0.1f)) + " L/100KM";
                                CamryCan.m_stBasicInfo.strAverageFuelConsumptionAfterRefuelingk = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[5] & 255) * 256) + (bydata[6] & 255)) * 0.1f)) + " L/100KM";
                                CamryCan.m_stBasicInfo.strContinuousMileage = (((bydata[7] & 255) * 256) + (bydata[8] & 255)) + "KM";
                                CamryCan.m_stBasicInfo.strAverageSpeed = (((bydata[9] & 255) * 256) + (bydata[10] & 255)) + "KM/H";
                                CamryCan.m_stBasicInfo.strDrivenDistance = (((bydata[11] & 255) * 256) + (bydata[12] & 255)) + "KM";
                            } else {
                                CamryCan.m_stBasicInfo.strInstantaneousFuelConsumption = String.format(Locale.US, "%.1f", Float.valueOf(235.2f / ((((bydata[3] & 255) * 256) + (bydata[4] & 255)) * 0.1f))) + " MPG";
                                CamryCan.m_stBasicInfo.strAverageFuelConsumptionAfterRefuelingk = String.format(Locale.US, "%.1f", Float.valueOf(235.2f / ((((bydata[5] & 255) * 256) + (bydata[6] & 255)) * 0.1f))) + " MPG";
                                CamryCan.m_stBasicInfo.strContinuousMileage = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[7] & 255) * 256) + (bydata[8] & 255)) * 0.62f)) + " MILE";
                                CamryCan.m_stBasicInfo.strAverageSpeed = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[9] & 255) * 256) + (bydata[10] & 255)) * 0.62f)) + " MPH";
                                CamryCan.m_stBasicInfo.strDrivenDistance = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[11] & 255) * 256) + (bydata[12] & 255)) * 0.62f)) + " MILE";
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanBackScreenInfoCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanBackScreenInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) > 0) {
                                CamryCan.m_stBasicInfo.bRearSystem = true;
                            } else {
                                CamryCan.m_stBasicInfo.bRearSystem = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                CamryCan.m_stBasicInfo.bRearSystemLock = true;
                            } else {
                                CamryCan.m_stBasicInfo.bRearSystemLock = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanRX5TurnLightCmd(byte[] bydata) {
                            int i;
                            Log.i(CamryCan.TAG, "OnHandleCanRX5TurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 3) == 2) {
                                i = 128;
                                Log.i(CamryCan.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(CamryCan.TAG, "TurnLight Right Off: ");
                                i = 0;
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanPwrAMPInfoXFYDaQieCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanPwrAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 10) {
                                return;
                            }
                            CamryCan.m_stBasicInfo.iBass = bydata[3] & 255;
                            CamryCan.m_stBasicInfo.iMiddle = bydata[4] & 255;
                            CamryCan.m_stBasicInfo.iTreble = bydata[5] & 255;
                            CamryCan.m_stBasicInfo.iFader = bydata[6] & 255;
                            CamryCan.m_stBasicInfo.iBalance = bydata[7] & 255;
                            CamryCan.m_stBasicInfo.iVolume = bydata[8];
                            if ((bydata[9] & 16) > 0) {
                                CamryCan.m_stBasicInfo.iMuteSwitch = 1;
                            } else {
                                CamryCan.m_stBasicInfo.iMuteSwitch = 0;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanDaQieVehicleControlSetCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanDaQieVehicleControlSetCmd: " + EventUtils.bytesToHexString(bydata));
                            CamryCan.m_stBasicInfo.byLanSet = bydata[3];
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanBNRHuangguanDriverAssistInfoCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanBNRHuangguanDriverAssistInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                CamryCan.m_stBasicInfo.bSnowOn = true;
                            } else {
                                CamryCan.m_stBasicInfo.bSnowOn = false;
                            }
                            CamryCan.m_stBasicInfo.bDriverAssistOn = 3 & bydata[3];
                            if ((bydata[4] & 128) > 0) {
                                CamryCan.m_stBasicInfo.bRangingRadarOn = true;
                            } else {
                                CamryCan.m_stBasicInfo.bRangingRadarOn = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                CamryCan.m_stBasicInfo.bPreCrashSafeOn = true;
                            } else {
                                CamryCan.m_stBasicInfo.bPreCrashSafeOn = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                CamryCan.m_stBasicInfo.bESPOn = true;
                            } else {
                                CamryCan.m_stBasicInfo.bESPOn = false;
                            }
                            if ((bydata[5] & 128) > 0) {
                                CamryCan.m_stBasicInfo.bStopStartOn = true;
                            } else {
                                CamryCan.m_stBasicInfo.bStopStartOn = false;
                            }
                            if ((bydata[5] & 64) > 0) {
                                CamryCan.m_stBasicInfo.bAutoStopStartOn = true;
                            } else {
                                CamryCan.m_stBasicInfo.bAutoStopStartOn = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            CamryCan.this.mHandler.sendEmptyMessage(4096);
                        }

                        public void OnHandleCanPradaoRearScreenInfoCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanPradaoRearScreenInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null || bydata.length < 5) {
                                return;
                            }
                            CamryCan.m_stBasicInfo.m_byPradaoPlayMode = (byte) (bydata[3] & 255);
                            CamryCan.m_stBasicInfo.m_byPradaoPlayStatus = (byte) ((bydata[4] >> 4) & 15);
                            CamryCan.m_stBasicInfo.m_byPradaoErrorkey = (byte) (bydata[4] & 15);
                            if ((bydata[5] & 128) > 0) {
                                CamryCan.m_stBasicInfo.bPowerOn = true;
                            } else {
                                CamryCan.m_stBasicInfo.bPowerOn = false;
                            }
                            if ((bydata[5] & 64) > 0) {
                                CamryCan.m_stBasicInfo.bLockOn = true;
                            } else {
                                CamryCan.m_stBasicInfo.bLockOn = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPajieluoTpmsInfoCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanPajieluoTpmsInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[3] & 15;
                            if (i == 1) {
                                CamryCan.m_stBasicInfo.m_byFLTmpsDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[5] & 255) / 2.94f));
                                CamryCan.m_stBasicInfo.m_byFLTempDataSport = (bydata[6] & 255) - 50;
                                CamryCan.m_stBasicInfo.m_byFLPowerDataSport = bydata[7] & 15;
                            } else if (i == 2) {
                                CamryCan.m_stBasicInfo.m_byFRTmpsDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[5] & 255) / 2.94f));
                                CamryCan.m_stBasicInfo.m_byFRTempDataSport = (bydata[6] & 255) - 50;
                                CamryCan.m_stBasicInfo.m_byFRPowerDataSport = bydata[7] & 15;
                            } else if (i == 3) {
                                CamryCan.m_stBasicInfo.m_byRRTmpsDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[5] & 255) / 2.94f));
                                CamryCan.m_stBasicInfo.m_byRRTempDataSport = (bydata[6] & 255) - 50;
                                CamryCan.m_stBasicInfo.m_byRRPowerDataSport = bydata[7] & 15;
                            } else if (i == 4) {
                                CamryCan.m_stBasicInfo.m_byRLTmpsDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[5] & 255) / 2.94f));
                                CamryCan.m_stBasicInfo.m_byRLTempDataSport = (bydata[6] & 255) - 50;
                                CamryCan.m_stBasicInfo.m_byRLPowerDataSport = bydata[7] & 15;
                            } else if (i == 5) {
                                CamryCan.m_stBasicInfo.m_bySpareTmpsDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[5] & 255) / 2.94f));
                                CamryCan.m_stBasicInfo.m_bySpareTempDataSport = (bydata[6] & 255) - 50;
                                CamryCan.m_stBasicInfo.m_bySparePowerDataSport = bydata[7] & 15;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPajieluoVoltageInfoCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanPajieluoVoltageInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[6] & 255) == 255) {
                                CamryCan.m_stBasicInfo.m_byCellVoltageDataSport = "";
                            } else {
                                CamryCan.m_stBasicInfo.m_byCellVoltageDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[6] & 255) * 0.1f));
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanAmpInforCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanAmpInforCmd: " + EventUtils.bytesToHexString(bydata));
                            CamryCan.m_stBasicInfo.iFader = bydata[3] & 255;
                            CamryCan.m_stBasicInfo.iBalance = bydata[4] & 255;
                            CamryCan.m_stBasicInfo.bEqualizer = bydata[5] & 255;
                            CamryCan.m_stBasicInfo.iBass = bydata[6] & 255;
                            CamryCan.m_stBasicInfo.iTreble = bydata[7] & 255;
                            CamryCan.m_stBasicInfo.iMiddle = bydata[8] & 255;
                            CamryCan.m_stBasicInfo.bPunch = bydata[9] & 255;
                            CamryCan.m_stBasicInfo.iVolume = bydata[10] & 255;
                            CamryCan.m_stBasicInfo.bSurroundType = bydata[11] & 255;
                            CamryCan.m_stBasicInfo.bListeningPosition = bydata[12] & 255;
                            CamryCan.m_stBasicInfo.bPremidiaHD = bydata[13] & 255;
                            CamryCan.m_stBasicInfo.bSCV = bydata[14] & 255;
                            CamryCan.m_stBasicInfo.bDolbyVolume = bydata[15] & 255;
                            if ((bydata[16] & 1) > 0) {
                                CamryCan.m_stBasicInfo.bAmplifier = true;
                            } else {
                                CamryCan.m_stBasicInfo.bAmplifier = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        private void onXbsMidiaInfoEvt(byte[] bydata) {
                            if (bydata.length < 3) {
                                return;
                            }
                            if (bydata[3] != 6 && bydata[3] != 16) {
                                CamryCan.this.mContext.sendBroadcastAsUser(new Intent("startConsole"), UserHandle.ALL);
                            }
                            CamryCan.this.mHandler.removeMessages(4152);
                            CamryCan.this.mHandler.removeMessages(4153);
                            if (bydata[3] == 16) {
                                Intent intent = new Intent("showGongFang");
                                intent.putExtra("shownum", true);
                                CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                if (CamryCan.mApp != null && CamryCan.mApp.getEvtService() != null) {
                                    try {
                                        int validMode = CamryCan.mApp.getEvtService().getValidMode();
                                        Log.i(CamryCan.TAG, "onXbsMidiaInfoEvt: " + validMode);
                                        if (validMode != 30) {
                                            for (int i = 0; i < 2; i++) {
                                                if (CamryCan.mApp != null) {
                                                    CamryCan.sendBroadcastCanKeyExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 85);
                                                }
                                                try {
                                                    Thread.sleep(100L);
                                                } catch (InterruptedException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        }
                                    } catch (RemoteException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                CamryCan.this.mHandler.sendEmptyMessageDelayed(4152, 0L);
                                return;
                            }
                            Intent intent2 = new Intent("showGongFang");
                            intent2.putExtra("shownum", false);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            CamryCan.this.mHandler.sendEmptyMessageDelayed(4153, 0L);
                        }

                        private void onXbsCommandInfiKeyEvt(byte[] bydata) {
                            Log.i(CamryCan.TAG, "***onXbsCommandInfiKeyEvt***: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                int unused = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused2 = CamryCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused3 = CamryCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(CamryCan.TAG, "iCanCar_button == " + CamryCan.iCanCar_button);
                                    int unused4 = CamryCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused5 = CamryCan.receive_can_key_time = 0;
                                if (CamryCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused6 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (CamryCan.iCanCar_button <= 255) {
                                        if (CamryCan.iCanCar_button != 1 && CamryCan.iCanCar_button != 2) {
                                            if (CamryCan.iCanCar_button == 3) {
                                                int unused7 = CamryCan.g_byKeyVal = 2;
                                            } else if (CamryCan.iCanCar_button != 4 && CamryCan.iCanCar_button != 5) {
                                                if (CamryCan.iCanCar_button == 6) {
                                                    int unused8 = CamryCan.g_byKeyVal = 2;
                                                } else if (CamryCan.iCanCar_button == 7) {
                                                    int unused9 = CamryCan.g_byKeyVal = 16;
                                                } else if (CamryCan.iCanCar_button == 8) {
                                                    int unused10 = CamryCan.g_byKeyVal = 85;
                                                } else if (CamryCan.iCanCar_button == 11) {
                                                    int unused11 = CamryCan.g_byKeyVal = 55;
                                                } else if (CamryCan.iCanCar_button == 13) {
                                                    if ((CamryCan.this.mCustomerType == 61 && (CamryCan.this.mLogoType == 34 || CamryCan.this.mLogoType == 35)) || CamryCan.this.mLogoType == 33 || CamryCan.this.mLogoType == 36) {
                                                        try {
                                                            Intent intent = new Intent();
                                                            intent.addCategory("android.intent.category.LAUNCHER");
                                                            Intent intent2 = new Intent(EventUtils.NAV_SET_GOTO_PAGE);
                                                            intent2.putExtra("GotoPageNum", 5);
                                                            CamryCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                                            intent.setComponent(new ComponentName(EventUtils.SET_MODE_PACKAGE_NAME, EventUtils.SET_MODE_CLASS_NAME));
                                                            Bundle bundle = new Bundle();
                                                            bundle.putInt("GotoPageNum", 5);
                                                            intent.putExtras(bundle);
                                                            intent.setFlags(270532608);
                                                            CamryCan.this.mContext.startActivity(intent);
                                                        } catch (Exception unused12) {
                                                        }
                                                    }
                                                } else if (CamryCan.iCanCar_button == 80 || CamryCan.iCanCar_button == 81) {
                                                    if (CamryCan.iCanCar_button == 80) {
                                                        int unused13 = CamryCan.iCanCar_button50 = 1;
                                                    }
                                                    int unused14 = CamryCan.g_byKeyVal = 114;
                                                } else if (CamryCan.iCanCar_button == 32) {
                                                    int unused15 = CamryCan.g_byKeyVal = EventUtils.CARTYPE_2016EXLORER_LO;
                                                }
                                            } else {
                                                int unused16 = CamryCan.g_byKeyVal = 3;
                                            }
                                        }
                                        int unused17 = CamryCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                CamryCan.access$3608();
                                if (CamryCan.iCanCar_button == 13) {
                                    int unused18 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (CamryCan.this.mLogoType == 33 || CamryCan.this.mLogoType == 36) {
                                        try {
                                            Intent intent3 = new Intent();
                                            intent3.addCategory("android.intent.category.LAUNCHER");
                                            Intent intent4 = new Intent(EventUtils.NAV_SET_GOTO_PAGE);
                                            intent4.putExtra("GotoPageNum", 5);
                                            CamryCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                                            intent3.setComponent(new ComponentName(EventUtils.SET_MODE_PACKAGE_NAME, EventUtils.SET_MODE_CLASS_NAME));
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putInt("GotoPageNum", 5);
                                            intent3.putExtras(bundle2);
                                            intent3.setFlags(270532608);
                                            CamryCan.this.mContext.startActivity(intent3);
                                        } catch (Exception unused19) {
                                        }
                                    }
                                } else {
                                    int unused20 = CamryCan.g_byKeyVal = 0;
                                }
                            }
                            if (CamryCan.iCAN_RECE_BUTTON_FLAG != 0 || CamryCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(CamryCan.TAG, "Can key Num == " + CamryCan.g_byKeyVal);
                            if (CamryCan.iCanCar_button50 == 1 && CamryCan.g_byKeyVal == 114) {
                                int unused21 = CamryCan.iCanCar_button50 = 0;
                                CamryCan.this.sendINFITICarKey(17, (byte) 1);
                                CamryCan.this.sendINFITICarKey(17, (byte) 0);
                            }
                            if (CamryCan.mApp != null) {
                                CamryCan.sendBroadcastCanKeyExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", CamryCan.g_byKeyVal);
                            }
                            int unused22 = CamryCan.g_byKeyVal = 0;
                        }

                        private void onXbsInfiCarVolEvt(byte[] bydata) {
                            int i = bydata[6] & 255;
                            if ((i < 0 || i > 40) && i != 255) {
                                return;
                            }
                            Intent intent = new Intent(EventUtils.CAR_MAIN_VOL_EVT);
                            intent.putExtra(EventUtils.CAR_MAIN_VOL_EVT_TRA, i & 255);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            if (CamryCan.this.mProvider != null) {
                                CamryCan.this.mProvider.updateRecord("infiQ50Volume", i + "");
                            }
                        }

                        private void onXbsInfi360InfoEvt(byte[] bydata) {
                            Log.i(CamryCan.TAG, "onXbsInfi360InfoEvt: " + EventUtils.bytesToHexString(bydata));
                            if (CamryCan.mApp == null || CamryCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (!CamryCan.mApp.getEvtService().IsBackCarConneted()) {
                                    if (CamryCan.this.mLogoType != 40) {
                                        if ((bydata[3] & 255 & 2) > 0) {
                                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 8);
                                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                            CamryCan.this.mCheckInCam = false;
                                        } else {
                                            Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                            intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                            CamryCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                            CamryCan.this.mCheckInCam = true;
                                        }
                                        try {
                                            Thread.sleep(1000L);
                                        } catch (InterruptedException e) {
                                            e.printStackTrace();
                                        }
                                    }
                                    EventUtils.sendBroadcast(CamryCan.this.mContext, EventUtils.ZXW_CAN_XBS_INF_360_EVT, bydata);
                                    return;
                                }
                                EventUtils.sendBroadcast(CamryCan.this.mContext, EventUtils.ZXW_CAN_XBS_INF_360_EVT, bydata);
                            } catch (RemoteException e2) {
                                e2.printStackTrace();
                            }
                        }

                        private void onCrownCarAirInforEvt(byte[] byData) {
                            boolean z;
                            boolean z2;
                            Log.i("onCrownCarAirInforEvt", "onCrownCarAirInforEvt " + EventUtils.bytesToHexString(byData));
                            if (byData == null || byData.length < 5) {
                                return;
                            }
                            int i = 0;
                            while (true) {
                                if (i >= 5) {
                                    z = false;
                                    z2 = false;
                                    break;
                                } else {
                                    if (byData[i + 2] != CamryCan.this.mAirData_Crown[i]) {
                                        z = i != 4;
                                        z2 = true;
                                        break;
                                    }
                                    i++;
                                }
                            }
                            if (z2) {
                                Log.i("recAirData", "recAirData: " + EventUtils.bytesToHexString(byData));
                                if (z) {
                                    boolean unused = CamryCan.this.mFirstTimer;
                                }
                                CamryCan.this.mFirstTimer = false;
                                ArrayCopyUtil.arraycopy(byData, 3, CamryCan.this.mAirData_Crown, 0, 5);
                                if (CamryCan.this.mAirSupplierID != 1) {
                                    EventUtils.sendBroadcast(CamryCan.this.mContext, EventUtils.MCU_CAR_AIR_INFO_CROWN, CamryCan.this.mAirData_Crown);
                                }
                            }
                        }

                        private void onCrownCarAirInforEvt_Other(byte[] byData) {
                            boolean z;
                            boolean z2;
                            Log.i(CamryCan.TAG, "onCrownCarAirInforEvt_Other " + EventUtils.bytesToHexString(byData));
                            if (byData == null || byData.length < 5) {
                                return;
                            }
                            int i = 0;
                            while (true) {
                                if (i >= 5) {
                                    z = false;
                                    z2 = false;
                                    break;
                                } else {
                                    if (byData[i + 2] != CamryCan.this.mAirData_Crown_other[i]) {
                                        z = i != 4;
                                        z2 = true;
                                        break;
                                    }
                                    i++;
                                }
                            }
                            if (z2) {
                                if (z) {
                                    boolean unused = CamryCan.this.mFirstTimer;
                                }
                                CamryCan.this.mFirstTimer = false;
                                ArrayCopyUtil.arraycopy(byData, 3, CamryCan.this.mAirData_Crown_other, 0, 5);
                                if (CamryCan.this.mAirSupplierID != 1) {
                                    EventUtils.sendBroadcast(CamryCan.this.mContext, EventUtils.MCU_CAR_AIR_INFO_CROWN_OTHER, CamryCan.this.mAirData_Crown_other);
                                }
                            }
                        }

                        public void OnHandleXfyCarAirInfo(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleXfyCarAirInfo: " + EventUtils.bytesToHexString(bydata));
                            boolean z = false;
                            if (bydata[2] == 9) {
                                ArrayCopyUtil.arraycopy(bydata, 3, CamryCan.this.mXBSAirData, 0, 9);
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 3, CamryCan.this.mXBSAirData, 0, 8);
                            }
                            if (!Arrays.equals(CamryCan.this.mXBSAirData, CamryCan.this.mXBSAirDataOld)) {
                                ArrayCopyUtil.arraycopy(CamryCan.this.mXBSAirData, 0, CamryCan.this.mXBSAirDataOld, 0, CamryCan.this.mXBSAirData.length);
                                z = true;
                            }
                            if (z) {
                                CamryCan.this.refreshCamryAirInfor(CamryCan.this.mXBSAirData);
                                CamryCan.this.mHandler.sendEmptyMessage(4096);
                            }
                        }

                        private void OnHandleMACanCarSetInfoCmdCs95(byte[] bydata) {
                            Log.e(CamryCan.TAG, "-----------------OnHandleMACanCarSetInfoCmdCs95-------------" + EventUtils.bytesToHexString(bydata));
                            CamryCan.this.mContext.sendBroadcast(new Intent(EventUtils.CS75_CAR_SET_INFO_CMD).putExtra(EventUtils.CS75_CAR_SET_INFO, bydata));
                        }

                        public void OnHandleCanWheelTrackCmdK3(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(CamryCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            int unused = CamryCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = CamryCan.m_iWheelTrackData & 32767;
                            if ((CamryCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = CamryCan.BIT_ON((SupportMenu.USER_MASK - CamryCan.m_iWheelTrackData) / 138, 7);
                            } else {
                                iBIT_ON = i / 138;
                            }
                            if (CamryCan.mApp != null) {
                                CamryCan.sendBroadcastCanDataExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            int i;
                            Log.i(CamryCan.TAG, "***OnHandleCanKeyCmd***: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                int unused = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused2 = CamryCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused3 = CamryCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(CamryCan.TAG, "iCanCar_button == " + CamryCan.iCanCar_button);
                                    int unused4 = CamryCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused5 = CamryCan.receive_can_key_time = 0;
                                if (CamryCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused6 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (CamryCan.iCanCar_button <= 255) {
                                        if (CamryCan.iCanCar_button == 1) {
                                            if (CamryCan.this.mCarType == 93 || CamryCan.this.mCarType == 92) {
                                                int unused7 = CamryCan.g_byKeyVal = 0;
                                            } else {
                                                int unused8 = CamryCan.g_byKeyVal = 18;
                                            }
                                        } else if (CamryCan.iCanCar_button == 2) {
                                            if (CamryCan.this.mCarType == 93 || CamryCan.this.mCarType == 92) {
                                                int unused9 = CamryCan.g_byKeyVal = 0;
                                            } else {
                                                int unused10 = CamryCan.g_byKeyVal = 19;
                                            }
                                        } else if (CamryCan.iCanCar_button == 3) {
                                            int unused11 = CamryCan.g_byKeyVal = 2;
                                        } else if (CamryCan.iCanCar_button == 4) {
                                            int unused12 = CamryCan.g_byKeyVal = 3;
                                        } else {
                                            if (CamryCan.iCanCar_button == 5) {
                                                if (CamryCan.this.mAirSupplierID == 17) {
                                                    int unused13 = CamryCan.g_byKeyVal = 16;
                                                } else {
                                                    int unused14 = CamryCan.g_byKeyVal = 17;
                                                }
                                            } else {
                                                if (CamryCan.iCanCar_button == 6) {
                                                    if (CamryCan.this.mAirSupplierID != 11 || (CamryCan.this.mCarType != 30 && CamryCan.this.mCarType != 31)) {
                                                        if ((CamryCan.this.mAirSupplierID != 11 || (CamryCan.this.mCarType != 277 && CamryCan.this.mCarType != 72 && CamryCan.this.mCarType != 333)) && CamryCan.this.mAirSupplierID != 17) {
                                                            int unused15 = CamryCan.g_byKeyVal = 22;
                                                        } else {
                                                            int unused16 = CamryCan.g_byKeyVal = 17;
                                                        }
                                                    } else {
                                                        int unused17 = CamryCan.g_byKeyVal = 116;
                                                    }
                                                } else if (CamryCan.iCanCar_button == 7) {
                                                    if (CamryCan.this.mAirSupplierID == 17) {
                                                        int unused18 = CamryCan.g_byKeyVal = 116;
                                                    } else {
                                                        int unused19 = CamryCan.g_byKeyVal = 16;
                                                    }
                                                } else if (CamryCan.iCanCar_button == 8) {
                                                    if (CamryCan.this.mAirSupplierID == 17) {
                                                        int unused20 = CamryCan.g_byKeyVal = 23;
                                                    } else {
                                                        int unused21 = CamryCan.g_byKeyVal = 116;
                                                    }
                                                } else if (CamryCan.iCanCar_button == 9) {
                                                    if (CamryCan.this.mAirSupplierID != 11 || (CamryCan.this.mLogoType != 35 && CamryCan.this.mLogoType != 34 && CamryCan.this.mLogoType != 33)) {
                                                        if (CamryCan.this.mAirSupplierID == 17) {
                                                            int unused22 = CamryCan.g_byKeyVal = 22;
                                                        } else {
                                                            int unused23 = CamryCan.g_byKeyVal = 23;
                                                        }
                                                    } else {
                                                        try {
                                                            if (CamryCan.mApp != null && CamryCan.mApp.getEvtService() != null && CamryCan.mApp.getEvtService().GetBTStatus() > 3) {
                                                                int unused24 = CamryCan.g_byKeyVal = 23;
                                                            }
                                                        } catch (RemoteException e) {
                                                            e.printStackTrace();
                                                        }
                                                    }
                                                } else if (CamryCan.iCanCar_button == 10) {
                                                    if (CamryCan.this.mAirSupplierID == 17) {
                                                        int unused25 = CamryCan.g_byKeyVal = 9;
                                                    } else {
                                                        int unused26 = CamryCan.g_byKeyVal = 22;
                                                    }
                                                } else if (CamryCan.iCanCar_button == 11) {
                                                    int unused27 = CamryCan.g_byKeyVal = 9;
                                                } else if (CamryCan.iCanCar_button == 16) {
                                                    if (CamryCan.this.mAirSupplierID == 11 && (CamryCan.this.mCarType == 277 || CamryCan.this.mCarType == 72 || CamryCan.this.mCarType == 333)) {
                                                        int unused28 = CamryCan.g_byKeyVal = EventUtils.CARTYPE_2016EXLORER_LO;
                                                    }
                                                } else if (CamryCan.iCanCar_button == 17) {
                                                    int unused29 = CamryCan.g_byKeyVal = 23;
                                                } else if (CamryCan.iCanCar_button == 19) {
                                                    int unused30 = CamryCan.g_byKeyVal = 3;
                                                } else if (CamryCan.iCanCar_button == 20) {
                                                    int unused31 = CamryCan.g_byKeyVal = 2;
                                                } else if (CamryCan.iCanCar_button == 21) {
                                                    if (CamryCan.this.mAirSupplierID != 11 || (CamryCan.this.mCarType != 30 && CamryCan.this.mCarType != 31)) {
                                                        int unused32 = CamryCan.g_byKeyVal = 9;
                                                    } else {
                                                        int unused33 = CamryCan.g_byKeyVal = 85;
                                                    }
                                                } else if (CamryCan.iCanCar_button == 22) {
                                                    if (CamryCan.this.mAirSupplierID != 11 || (CamryCan.this.mCarType != 30 && CamryCan.this.mCarType != 31)) {
                                                        int unused34 = CamryCan.g_byKeyVal = 6;
                                                    } else {
                                                        int unused35 = CamryCan.g_byKeyVal = 16;
                                                    }
                                                } else if (CamryCan.iCanCar_button == 23) {
                                                    if (CamryCan.this.mCarType == 93 || CamryCan.this.mCarType == 92) {
                                                        i = 0;
                                                        int unused36 = CamryCan.g_byKeyVal = 0;
                                                    } else {
                                                        int unused37 = CamryCan.g_byKeyVal = 17;
                                                    }
                                                } else if (CamryCan.iCanCar_button == 24) {
                                                    if (CamryCan.this.mAirSupplierID == 25) {
                                                        int unused38 = CamryCan.g_byKeyVal = 9;
                                                    } else {
                                                        i = 0;
                                                        int unused39 = CamryCan.g_byKeyVal = 0;
                                                    }
                                                } else if (CamryCan.iCanCar_button == 25) {
                                                    if (CamryCan.this.mAirSupplierID == 25) {
                                                        int unused40 = CamryCan.g_byKeyVal = EventUtils.CARTYPE_2016EXLORER_LO;
                                                    } else {
                                                        i = 0;
                                                        int unused41 = CamryCan.g_byKeyVal = 0;
                                                    }
                                                } else if (CamryCan.iCanCar_button == 96) {
                                                    int unused42 = CamryCan.g_byKeyVal = 116;
                                                } else if (CamryCan.iCanCar_button == 97) {
                                                    int unused43 = CamryCan.g_byKeyVal = 6;
                                                } else if (CamryCan.iCanCar_button == 129) {
                                                    int unused44 = CamryCan.g_byKeyVal = 18;
                                                } else if (CamryCan.iCanCar_button == 130) {
                                                    int unused45 = CamryCan.g_byKeyVal = 19;
                                                } else if (CamryCan.iCanCar_button == 131) {
                                                    int unused46 = CamryCan.g_byKeyVal = 3;
                                                } else if (CamryCan.iCanCar_button == 132) {
                                                    int unused47 = CamryCan.g_byKeyVal = 2;
                                                } else if (CamryCan.iCanCar_button == 133) {
                                                    int unused48 = CamryCan.g_byKeyVal = 3;
                                                } else if (CamryCan.iCanCar_button == 134) {
                                                    int unused49 = CamryCan.g_byKeyVal = 2;
                                                } else if (CamryCan.iCanCar_button == 135) {
                                                    if (CamryCan.this.mCarType == 240 || CamryCan.this.mCarType == 252 || CamryCan.this.mCarType == 249 || CamryCan.this.mCarType == 241 || CamryCan.this.mCarType == 269 || CamryCan.this.mCarType == 272 || CamryCan.this.mCarType == 279) {
                                                        int unused50 = CamryCan.g_byKeyVal = 17;
                                                    } else {
                                                        int unused51 = CamryCan.g_byKeyVal = 1;
                                                    }
                                                } else if (CamryCan.iCanCar_button == 136) {
                                                    int unused52 = CamryCan.g_byKeyVal = 16;
                                                } else if (CamryCan.iCanCar_button != 144 && CamryCan.iCanCar_button != 145) {
                                                    if (CamryCan.iCanCar_button == 146) {
                                                        int unused53 = CamryCan.g_byKeyVal = 9;
                                                    } else if (CamryCan.iCanCar_button == 147) {
                                                        int unused54 = CamryCan.g_byKeyVal = 6;
                                                    } else if (CamryCan.iCanCar_button == 148) {
                                                        int unused55 = CamryCan.g_byKeyVal = 12;
                                                    } else if (CamryCan.iCanCar_button == 149) {
                                                        int unused56 = CamryCan.g_byKeyVal = 17;
                                                    } else if (CamryCan.iCanCar_button == 170) {
                                                        int unused57 = CamryCan.g_byKeyVal = 15;
                                                    } else if (CamryCan.iCanCar_button == 177) {
                                                        int unused58 = CamryCan.g_byKeyVal = EventUtils.CARTYPE_TOYOTA_ALPHA_HI;
                                                    } else if (CamryCan.iCanCar_button == 178) {
                                                        int unused59 = CamryCan.g_byKeyVal = 242;
                                                    } else if (CamryCan.iCanCar_button == 179) {
                                                        int unused60 = CamryCan.g_byKeyVal = EventUtils.CARTYPE_FORD_RANGER_LO;
                                                    } else if (CamryCan.iCanCar_button == 180) {
                                                        int unused61 = CamryCan.g_byKeyVal = EventUtils.CARTYPE_FORD_RANGER_HI;
                                                    } else if (CamryCan.iCanCar_button == 181) {
                                                        int unused62 = CamryCan.g_byKeyVal = 6;
                                                    } else if (CamryCan.iCanCar_button == 182) {
                                                        int unused63 = CamryCan.g_byKeyVal = 17;
                                                    } else if (CamryCan.iCanCar_button == 183) {
                                                        int unused64 = CamryCan.g_byKeyVal = 0;
                                                        CamryCan.this.mHandler.removeMessages(CamryCan.WHAT_CAN_CAR_CONSOLE_EVT);
                                                        Message messageObtainMessage = CamryCan.this.mHandler.obtainMessage();
                                                        messageObtainMessage.what = CamryCan.WHAT_CAN_CAR_CONSOLE_EVT;
                                                        messageObtainMessage.arg1 = 100;
                                                        CamryCan.this.mHandler.sendMessage(messageObtainMessage);
                                                    } else if (CamryCan.iCanCar_button == 184) {
                                                        int unused65 = CamryCan.g_byKeyVal = 12;
                                                    }
                                                } else {
                                                    int unused66 = CamryCan.g_byKeyVal = 14;
                                                }
                                                i = 0;
                                            }
                                            int unused67 = CamryCan.iCanCar_button = i;
                                        }
                                        i = 0;
                                        int unused68 = CamryCan.iCanCar_button = i;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                CamryCan.access$3608();
                                if (CamryCan.iCanCar_button == 1) {
                                    int unused69 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused70 = CamryCan.g_byKeyVal = 18;
                                } else if (CamryCan.iCanCar_button == 2) {
                                    int unused71 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused72 = CamryCan.g_byKeyVal = 19;
                                } else if (CamryCan.iCanCar_button == 7) {
                                    if (CamryCan.receive_can_key_time == 3) {
                                        int unused73 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        if (CamryCan.this.mLogoType == 243 || CamryCan.this.mLogoType == 243) {
                                            int unused74 = CamryCan.g_byKeyVal = 21;
                                        } else {
                                            int unused75 = CamryCan.g_byKeyVal = 17;
                                        }
                                    }
                                } else if (CamryCan.iCanCar_button == 3) {
                                    if (CamryCan.receive_can_key_time == 3) {
                                        int unused76 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused77 = CamryCan.g_byKeyVal = 7;
                                    }
                                } else if (CamryCan.iCanCar_button == 4) {
                                    if (CamryCan.receive_can_key_time == 3) {
                                        int unused78 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused79 = CamryCan.g_byKeyVal = 8;
                                    }
                                } else if (CamryCan.iCanCar_button == 129) {
                                    int unused80 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused81 = CamryCan.g_byKeyVal = 18;
                                } else if (CamryCan.iCanCar_button == 130) {
                                    int unused82 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused83 = CamryCan.g_byKeyVal = 19;
                                } else if (CamryCan.iCanCar_button == 131) {
                                    if (CamryCan.receive_can_key_time == 3) {
                                        int unused84 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused85 = CamryCan.g_byKeyVal = 8;
                                    }
                                } else if (CamryCan.iCanCar_button == 132) {
                                    if (CamryCan.receive_can_key_time == 3) {
                                        int unused86 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused87 = CamryCan.g_byKeyVal = 7;
                                    }
                                } else if (CamryCan.iCanCar_button == 133) {
                                    if (CamryCan.receive_can_key_time == 3) {
                                        int unused88 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused89 = CamryCan.g_byKeyVal = 8;
                                    }
                                } else if (CamryCan.iCanCar_button == 134) {
                                    if (CamryCan.receive_can_key_time == 3) {
                                        int unused90 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused91 = CamryCan.g_byKeyVal = 7;
                                    }
                                } else if (CamryCan.iCanCar_button == 135) {
                                    int unused92 = CamryCan.g_byKeyVal = 1;
                                } else {
                                    int unused93 = CamryCan.g_byKeyVal = 0;
                                }
                            }
                            if (CamryCan.iCAN_RECE_BUTTON_FLAG != 0 || CamryCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(CamryCan.TAG, "Can key Num == " + CamryCan.g_byKeyVal);
                            if (CamryCan.mApp != null) {
                                CamryCan.sendBroadcastCanKeyExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", CamryCan.g_byKeyVal);
                            }
                            int unused94 = CamryCan.g_byKeyVal = 0;
                        }

                        public void OnHandleInFiCanKeyCmd(byte[] bydata) {
                            int unused = CamryCan.receive_can_key_time = 0;
                            if (bydata[4] <= 255) {
                                if (bydata[4] == 31) {
                                    int unused2 = CamryCan.g_byKeyVal = 18;
                                } else if (bydata[4] == 30) {
                                    int unused3 = CamryCan.g_byKeyVal = 19;
                                } else if (bydata[4] == 6) {
                                    int unused4 = CamryCan.g_byKeyVal = 3;
                                } else if (bydata[4] == 7) {
                                    int unused5 = CamryCan.g_byKeyVal = 2;
                                } else if (bydata[4] == 33) {
                                    int unused6 = CamryCan.g_byKeyVal = 16;
                                } else if (bydata[4] == 32) {
                                    int unused7 = CamryCan.g_byKeyVal = 17;
                                } else if (bydata[4] == 13) {
                                    int unused8 = CamryCan.g_byKeyVal = 23;
                                } else if (bydata[4] == 14) {
                                    int unused9 = CamryCan.g_byKeyVal = 22;
                                } else if (bydata[4] == 1) {
                                    int unused10 = CamryCan.g_byKeyVal = 3;
                                } else if (bydata[4] == 2) {
                                    int unused11 = CamryCan.g_byKeyVal = 2;
                                } else if (bydata[4] == 8) {
                                    int unused12 = CamryCan.g_byKeyVal = 9;
                                } else if (bydata[4] == 9) {
                                    int unused13 = CamryCan.g_byKeyVal = 51;
                                } else if (bydata[4] == 33) {
                                    int unused14 = CamryCan.g_byKeyVal = 16;
                                }
                                if (CamryCan.g_byKeyVal != 0) {
                                    Log.i(CamryCan.TAG, "Can key Num == " + CamryCan.g_byKeyVal);
                                    if (CamryCan.mApp != null) {
                                        CamryCan.sendBroadcastCanKeyExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", CamryCan.g_byKeyVal);
                                    }
                                    int unused15 = CamryCan.g_byKeyVal = 0;
                                }
                            }
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            CamryCan.mbyDoorData = (byte) (bydata[3] & 241);
                            if (CamryCan.this.bYouTaiCar) {
                                if ((bydata[3] & 128) > 0) {
                                    CamryCan.m_stBasicInfo.bDoorFLeftOn = true;
                                } else {
                                    CamryCan.m_stBasicInfo.bDoorFLeftOn = false;
                                }
                                if ((bydata[3] & 64) > 0) {
                                    CamryCan.m_stBasicInfo.bDoorFRightOn = true;
                                } else {
                                    CamryCan.m_stBasicInfo.bDoorFRightOn = false;
                                }
                            } else {
                                if ((bydata[3] & 128) > 0) {
                                    CamryCan.m_stBasicInfo.bDoorFRightOn = true;
                                } else {
                                    CamryCan.m_stBasicInfo.bDoorFRightOn = false;
                                }
                                if ((bydata[3] & 64) > 0) {
                                    CamryCan.m_stBasicInfo.bDoorFLeftOn = true;
                                } else {
                                    CamryCan.m_stBasicInfo.bDoorFLeftOn = false;
                                }
                            }
                            if ((bydata[3] & 32) > 0) {
                                CamryCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                CamryCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                CamryCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                CamryCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                CamryCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                CamryCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (CamryCan.this.mLogoType == 335) {
                                if ((bydata[4] & 128) > 0) {
                                    CamryCan.m_stBasicInfo.bFrontCoverOn = true;
                                } else {
                                    CamryCan.m_stBasicInfo.bFrontCoverOn = false;
                                }
                            }
                            if (CamryCan.this.mLogoType == 335) {
                                if (CamryCan.m_stBasicInfo.bFrontCoverOn) {
                                    CamryCan.mbyDoorData = (byte) (CamryCan.BIT_ON(CamryCan.mbyDoorData, 2) & 255);
                                } else {
                                    CamryCan.mbyDoorData = (byte) (CamryCan.BIT_OFF(CamryCan.mbyDoorData, 2) & 255);
                                }
                            }
                            if (CamryCan.this.mAirSupplierID == 4 && Build.VERSION.SDK_INT >= 25 && (CamryCan.this.mCarType == 73 || CamryCan.this.mCarType == 74 || CamryCan.this.mCarType == 75)) {
                                if ((bydata[3] & 2) > 0) {
                                    CamryCan.m_stBasicInfo.bDoorFRightOn = true;
                                } else {
                                    CamryCan.m_stBasicInfo.bDoorFRightOn = false;
                                }
                                if ((bydata[3] & 1) > 0) {
                                    CamryCan.m_stBasicInfo.bDoorFLeftOn = true;
                                } else {
                                    CamryCan.m_stBasicInfo.bDoorFLeftOn = false;
                                }
                                if ((bydata[3] & 8) > 0) {
                                    CamryCan.m_stBasicInfo.bDoorRRightOn = true;
                                } else {
                                    CamryCan.m_stBasicInfo.bDoorRRightOn = false;
                                }
                                if ((bydata[3] & 4) > 0) {
                                    CamryCan.m_stBasicInfo.bDoorRLeftOn = true;
                                } else {
                                    CamryCan.m_stBasicInfo.bDoorRLeftOn = false;
                                }
                                if ((bydata[3] & 16) > 0) {
                                    CamryCan.m_stBasicInfo.bBCMCoverOn = true;
                                } else {
                                    CamryCan.m_stBasicInfo.bBCMCoverOn = false;
                                }
                                if ((bydata[3] & 32) > 0) {
                                    CamryCan.m_stBasicInfo.bFrontCoverOn = true;
                                } else {
                                    CamryCan.m_stBasicInfo.bFrontCoverOn = false;
                                }
                                if (CamryCan.m_stBasicInfo.bFrontCoverOn) {
                                    CamryCan.mbyDoorData = (byte) (CamryCan.BIT_ON(CamryCan.mbyDoorData, 2) & 255);
                                } else {
                                    CamryCan.mbyDoorData = (byte) (CamryCan.BIT_OFF(CamryCan.mbyDoorData, 2) & 255);
                                }
                            }
                            if (CamryCan.this.mAirSupplierID == 5 && (CamryCan.this.mCarType == 126 || CamryCan.this.mCarType == 127 || CamryCan.this.mCarType == 198 || CamryCan.this.mCarType == 44 || CamryCan.this.mCarType == 73 || CamryCan.this.mCarType == 74 || CamryCan.this.mCarType == 75)) {
                                if ((bydata[3] & 1) > 0) {
                                    CamryCan.m_stBasicInfo.bFrontCoverOn = true;
                                } else {
                                    CamryCan.m_stBasicInfo.bFrontCoverOn = false;
                                }
                                if (CamryCan.m_stBasicInfo.bFrontCoverOn) {
                                    CamryCan.mbyDoorData = (byte) (CamryCan.BIT_ON(CamryCan.mbyDoorData, 2) & 255);
                                } else {
                                    CamryCan.mbyDoorData = (byte) (CamryCan.BIT_OFF(CamryCan.mbyDoorData, 2) & 255);
                                }
                                if (CamryCan.this.mCarType != 198) {
                                    int i = bydata[4] & 16;
                                    Intent intent = new Intent(EventUtils.CAN_BASIC_EVT);
                                    intent.putExtra(EventUtils.CAR_BASIC_DATA, i);
                                    CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                            }
                            if (CamryCan.m_stBasicInfo.bDoorFLeftOn) {
                                CamryCan.mbyDoorData = (byte) (CamryCan.BIT_ON(CamryCan.mbyDoorData, 7) & 255);
                            } else {
                                CamryCan.mbyDoorData = (byte) (CamryCan.BIT_OFF(CamryCan.mbyDoorData, 7) & 255);
                            }
                            if (CamryCan.m_stBasicInfo.bDoorFRightOn) {
                                CamryCan.mbyDoorData = (byte) (CamryCan.BIT_ON(CamryCan.mbyDoorData, 6) & 255);
                            } else {
                                CamryCan.mbyDoorData = (byte) (CamryCan.BIT_OFF(CamryCan.mbyDoorData, 6) & 255);
                            }
                            if (CamryCan.m_stBasicInfo.bDoorRLeftOn) {
                                CamryCan.mbyDoorData = (byte) (CamryCan.BIT_ON(CamryCan.mbyDoorData, 5) & 255);
                            } else {
                                CamryCan.mbyDoorData = (byte) (CamryCan.BIT_OFF(CamryCan.mbyDoorData, 5) & 255);
                            }
                            if (CamryCan.m_stBasicInfo.bDoorRRightOn) {
                                CamryCan.mbyDoorData = (byte) (CamryCan.BIT_ON(CamryCan.mbyDoorData, 4) & 255);
                            } else {
                                CamryCan.mbyDoorData = (byte) (CamryCan.BIT_OFF(CamryCan.mbyDoorData, 4) & 255);
                            }
                            if (CamryCan.m_stBasicInfo.bBCMCoverOn) {
                                CamryCan.mbyDoorData = (byte) (CamryCan.BIT_ON(CamryCan.mbyDoorData, 3) & 255);
                            } else {
                                CamryCan.mbyDoorData = (byte) (CamryCan.BIT_OFF(CamryCan.mbyDoorData, 3) & 255);
                            }
                            if (CamryCan.mbyDoorDataOld != CamryCan.mbyDoorData) {
                                CamryCan.mbyDoorDataOld = CamryCan.mbyDoorData;
                                Intent intent2 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent2.putExtra(EventUtils.CAR_DOOR_DATA, CamryCan.mbyDoorData);
                                CamryCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                            if ((CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 18) && ((CamryCan.this.mCarType == 182 || CamryCan.this.mCarType == 183 || CamryCan.this.mCarType == 74 || CamryCan.this.mCarType == 73 || CamryCan.this.mCarType == 75 || CamryCan.this.mLogoType == 25 || CamryCan.this.mLogoType == 24) && bydata[4] != 0 && (CamryCan.this.mCustomerType != 13 || ((CamryCan.this.mCarType != 74 && CamryCan.this.mCarType != 73 && CamryCan.this.mCarType != 75) || CamryCan.this.iLandekuluzeYearType != 1)))) {
                                int i2 = bydata[4] & 16;
                                Intent intent3 = new Intent(EventUtils.CAN_BASIC_EVT);
                                intent3.putExtra(EventUtils.CAR_BASIC_DATA, i2);
                                CamryCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                            }
                            if (CamryCan.this.mCustomerType != 4 || bydata.length < 5) {
                                return;
                            }
                            byte b = bydata[4];
                            Intent intent4 = new Intent(EventUtils.CAN_BASIC_EVT);
                            intent4.putExtra(EventUtils.CAR_BASIC_DATA, (int) b);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                            Log.i(CamryCan.TAG, "CAN_BASIC_EVT: " + ((int) b));
                        }

                        public void OnHandleCanWheelTrackCmdCyt(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(CamryCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            int unused = CamryCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = CamryCan.m_iWheelTrackData & 2047;
                            if ((CamryCan.m_iWheelTrackData & 2048) > 0) {
                                Log.i(CamryCan.TAG, "right ===  " + i);
                                iBIT_ON = i / 10;
                            } else {
                                iBIT_ON = CamryCan.BIT_ON(i / 10, 7);
                                Log.i(CamryCan.TAG, "==== iTrackTmp ===  " + iBIT_ON);
                            }
                            if (CamryCan.mApp != null) {
                                CamryCan.sendBroadcastCanDataExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            int i;
                            int unused = CamryCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            if ((CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 18) && CamryCan.this.mCarType == 334) {
                                int unused2 = CamryCan.m_iWheelTrackData;
                                if (CamryCan.m_iWheelTrackData <= 32768) {
                                    iBIT_ON = 38 - ((CamryCan.m_iWheelTrackData - 24576) / EventUtils.CARTYPE_XIANDAI_IX35_2018);
                                } else {
                                    iBIT_ON = CamryCan.BIT_ON(38 - ((40959 - CamryCan.m_iWheelTrackData) / EventUtils.CARTYPE_XIANDAI_IX35_2018), 7);
                                }
                            } else {
                                int i2 = CamryCan.m_iWheelTrackData & 2047;
                                if ((CamryCan.m_iWheelTrackData & 2048) > 0) {
                                    if (CamryCan.this.mLogoType != 119 && CamryCan.this.mLogoType != 2520 && CamryCan.this.mLogoType != 120 && CamryCan.this.mLogoType != 160 && CamryCan.this.mLogoType != 159 && CamryCan.this.mLogoType != 2250 && CamryCan.this.mLogoType != 2260 && CamryCan.this.mCarType != 235 && CamryCan.this.mCarType != 236 && CamryCan.this.mLogoType != 3500 && CamryCan.this.mLogoType != 3510) {
                                        if ((CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26) && (CamryCan.this.mLogoType == 136 || CamryCan.this.mLogoType == 138 || CamryCan.this.mLogoType == 137 || CamryCan.this.mLogoType == 182 || CamryCan.this.mLogoType == 183 || CamryCan.this.mLogoType == 277)) {
                                            iBIT_ON = (4095 - CamryCan.m_iWheelTrackData) / 13;
                                        } else {
                                            iBIT_ON = (4095 - CamryCan.m_iWheelTrackData) / 10;
                                        }
                                    } else {
                                        iBIT_ON = i2 / 10;
                                    }
                                } else {
                                    if ((CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26) && (CamryCan.this.mLogoType == 136 || CamryCan.this.mLogoType == 138 || CamryCan.this.mLogoType == 137 || CamryCan.this.mLogoType == 182 || CamryCan.this.mLogoType == 183 || CamryCan.this.mLogoType == 277)) {
                                        i = i2 / 13;
                                    } else {
                                        i = i2 / 10;
                                    }
                                    iBIT_ON = CamryCan.BIT_ON(i, 7);
                                }
                            }
                            Log.i(CamryCan.TAG, "==== iTrackTmp ===  " + iBIT_ON);
                            if (CamryCan.mApp != null) {
                                CamryCan.sendBroadcastCanDataExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd_K3(byte[] bydata) {
                            int iBIT_ON;
                            int unused = CamryCan.m_iWheelTrackData = bydata[3] & 255;
                            int i = CamryCan.m_iWheelTrackData & 255;
                            if ((CamryCan.m_iWheelTrackData & 128) > 0) {
                                iBIT_ON = (255 - CamryCan.m_iWheelTrackData) / 2;
                            } else {
                                iBIT_ON = CamryCan.BIT_ON(i / 2, 7);
                            }
                            if (CamryCan.mApp != null) {
                                CamryCan.sendBroadcastCanDataExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanRadarInfoCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                CamryCan.m_stHeadRadarInfo[0] = (byte) CamryCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                CamryCan.m_stHeadRadarInfo[1] = (byte) CamryCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                CamryCan.m_stHeadRadarInfo[2] = (byte) CamryCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                CamryCan.m_stHeadRadarInfo[3] = (byte) CamryCan.this.iRadarArray[bydata[6]];
                            }
                            if (bydata[7] >= 0 && bydata[7] <= 4) {
                                CamryCan.m_stBackRadarInfo[0] = (byte) CamryCan.this.iRadarArray[bydata[7]];
                            }
                            if (bydata[8] >= 0 && bydata[8] <= 4) {
                                CamryCan.m_stBackRadarInfo[1] = (byte) CamryCan.this.iRadarArray[bydata[8]];
                            }
                            if (bydata[9] >= 0 && bydata[9] <= 4) {
                                CamryCan.m_stBackRadarInfo[2] = (byte) CamryCan.this.iRadarArray[bydata[9]];
                            }
                            if (bydata[10] >= 0 && bydata[10] <= 4) {
                                CamryCan.m_stBackRadarInfo[3] = (byte) CamryCan.this.iRadarArray[bydata[10]];
                            }
                            byte[] bArr = {1, CamryCan.m_stHeadRadarInfo[0], CamryCan.m_stHeadRadarInfo[1], CamryCan.m_stHeadRadarInfo[2], CamryCan.m_stHeadRadarInfo[3], CamryCan.m_stBackRadarInfo[0], CamryCan.m_stBackRadarInfo[1], CamryCan.m_stBackRadarInfo[2], CamryCan.m_stBackRadarInfo[3]};
                            if (CamryCan.mApp == null || CamryCan.mApp.getEvtService() == null) {
                                return;
                            }
                            EventUtils.sendBroadcastRadar(CamryCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                        }

                        public void OnHandleCanBackRadarPajieluoInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 7) {
                                CamryCan.m_stBackRadarInfo[0] = (byte) CamryCan.this.iRadarArray3[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 7) {
                                CamryCan.m_stBackRadarInfo[1] = (byte) CamryCan.this.iRadarArray3[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 7) {
                                CamryCan.m_stBackRadarInfo[2] = (byte) CamryCan.this.iRadarArray3[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 7) {
                                CamryCan.m_stBackRadarInfo[3] = (byte) CamryCan.this.iRadarArray3[bydata[6]];
                            }
                            byte[] bArr = {1, -96, -96, -96, -96, CamryCan.m_stBackRadarInfo[0], CamryCan.m_stBackRadarInfo[1], CamryCan.m_stBackRadarInfo[2], CamryCan.m_stBackRadarInfo[3]};
                            if (CamryCan.mApp == null || CamryCan.mApp.getEvtService() == null) {
                                return;
                            }
                            EventUtils.sendBroadcastRadar(CamryCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                        }

                        public void OnHandleCanBackRadarOulandInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 2) {
                                CamryCan.m_stBackRadarInfo[0] = (byte) CamryCan.this.iRadarArray2[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 2) {
                                CamryCan.m_stBackRadarInfo[1] = (byte) CamryCan.this.iRadarArray2[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 2) {
                                CamryCan.m_stBackRadarInfo[2] = (byte) CamryCan.this.iRadarArray2[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 2) {
                                CamryCan.m_stBackRadarInfo[3] = (byte) CamryCan.this.iRadarArray2[bydata[6]];
                            }
                            byte[] bArr = {1, -96, -96, -96, -96, CamryCan.m_stBackRadarInfo[0], CamryCan.m_stBackRadarInfo[1], CamryCan.m_stBackRadarInfo[2], CamryCan.m_stBackRadarInfo[3]};
                            if (CamryCan.mApp == null || CamryCan.mApp.getEvtService() == null) {
                                return;
                            }
                            EventUtils.sendBroadcastRadar(CamryCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                        }

                        public void OnHandleCanInfiQ50LBackRadarInfoCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanInfiQ50LBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 8) {
                                CamryCan.m_stBackRadarInfo[0] = (byte) CamryCan.this.iRadarArray3[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 8) {
                                CamryCan.m_stBackRadarInfo[1] = (byte) CamryCan.this.iRadarArray3[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 8) {
                                CamryCan.m_stBackRadarInfo[2] = (byte) CamryCan.this.iRadarArray3[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 8) {
                                CamryCan.m_stBackRadarInfo[3] = (byte) CamryCan.this.iRadarArray3[bydata[6]];
                            }
                            byte[] bArr = {1, CamryCan.m_stHeadRadarInfo[0], CamryCan.m_stHeadRadarInfo[1], CamryCan.m_stHeadRadarInfo[2], CamryCan.m_stHeadRadarInfo[3], CamryCan.m_stBackRadarInfo[0], CamryCan.m_stBackRadarInfo[1], CamryCan.m_stBackRadarInfo[2], CamryCan.m_stBackRadarInfo[3]};
                            if (CamryCan.mApp == null || CamryCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (CamryCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(CamryCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                } else {
                                    EventUtils.sendBroadcastRadar(CamryCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            if (CamryCan.this.mAirSupplierID == 5 && CamryCan.this.mCarType == 236) {
                                if (bydata[3] >= 0 && bydata[3] <= 10) {
                                    CamryCan.m_stBackRadarInfo[0] = (byte) CamryCan.this.iRadarArray2[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 10) {
                                    CamryCan.m_stBackRadarInfo[1] = (byte) CamryCan.this.iRadarArray2[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 10) {
                                    CamryCan.m_stBackRadarInfo[2] = (byte) CamryCan.this.iRadarArray2[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 10) {
                                    CamryCan.m_stBackRadarInfo[3] = (byte) CamryCan.this.iRadarArray2[bydata[6]];
                                }
                            } else {
                                if (bydata[3] >= 0 && bydata[3] <= 4) {
                                    CamryCan.m_stBackRadarInfo[0] = (byte) CamryCan.this.iRadarArray[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 4) {
                                    CamryCan.m_stBackRadarInfo[1] = (byte) CamryCan.this.iRadarArray[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 4) {
                                    CamryCan.m_stBackRadarInfo[2] = (byte) CamryCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 4) {
                                    CamryCan.m_stBackRadarInfo[3] = (byte) CamryCan.this.iRadarArray[bydata[6]];
                                }
                            }
                            if ((bydata[7] & 128) > 0) {
                                CamryCan.m_stBasicInfo.bRadarShowOn = 1;
                            } else {
                                CamryCan.m_stBasicInfo.bRadarShowOn = 0;
                            }
                            if ((bydata[7] & 64) > 0) {
                                CamryCan.m_stBasicInfo.bRadarDistanceFar = 1;
                            } else {
                                CamryCan.m_stBasicInfo.bRadarDistanceFar = 0;
                            }
                            if ((bydata[7] & 32) > 0) {
                                CamryCan.m_stBasicInfo.bRadarPower = 1;
                            } else {
                                CamryCan.m_stBasicInfo.bRadarPower = 0;
                            }
                            if (CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26) {
                                CamryCan.m_stBasicInfo.bRadarSound = (bydata[7] & 16) > 0;
                            } else if ((bydata[7] & 16) > 0) {
                                CamryCan.m_stBasicInfo.bFrontRadarDistanceFar = 1;
                            } else {
                                CamryCan.m_stBasicInfo.bFrontRadarDistanceFar = 0;
                            }
                            CamryCan.m_stBasicInfo.byRadarVolVal = bydata[7] & 7;
                            byte[] bArr = {1, CamryCan.m_stHeadRadarInfo[0], CamryCan.m_stHeadRadarInfo[1], CamryCan.m_stHeadRadarInfo[2], CamryCan.m_stHeadRadarInfo[3], CamryCan.m_stBackRadarInfo[0], CamryCan.m_stBackRadarInfo[1], CamryCan.m_stBackRadarInfo[2], CamryCan.m_stBackRadarInfo[3]};
                            if (CamryCan.mApp != null && CamryCan.mApp.getEvtService() != null) {
                                EventUtils.sendBroadcastRadar(CamryCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                CamryCan.this.SetRadarData(bArr);
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanBackRadarInfoRX5Cmd(byte[] bydata) {
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                CamryCan.m_stBackRadarInfo[0] = (byte) CamryCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                CamryCan.m_stBackRadarInfo[1] = (byte) CamryCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                CamryCan.m_stBackRadarInfo[2] = (byte) CamryCan.this.iRadarArray[bydata[6]];
                            }
                            if (bydata[7] >= 0 && bydata[7] <= 4) {
                                CamryCan.m_stBackRadarInfo[3] = (byte) CamryCan.this.iRadarArray[bydata[7]];
                            }
                            byte[] bArr = {1, CamryCan.m_stHeadRadarInfo[0], CamryCan.m_stHeadRadarInfo[1], CamryCan.m_stHeadRadarInfo[2], CamryCan.m_stHeadRadarInfo[3], CamryCan.m_stBackRadarInfo[0], CamryCan.m_stBackRadarInfo[1], CamryCan.m_stBackRadarInfo[2], CamryCan.m_stBackRadarInfo[3]};
                            if (CamryCan.mApp == null || CamryCan.mApp.getEvtService() == null) {
                                return;
                            }
                            EventUtils.sendBroadcastRadar(CamryCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                        }

                        public void OnHandleCanInfiQ50LFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanInfiQ50LFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 8) {
                                CamryCan.m_stHeadRadarInfo[0] = (byte) CamryCan.this.iRadarArray3[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 8) {
                                CamryCan.m_stHeadRadarInfo[1] = (byte) CamryCan.this.iRadarArray3[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 8) {
                                CamryCan.m_stHeadRadarInfo[2] = (byte) CamryCan.this.iRadarArray3[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 8) {
                                CamryCan.m_stHeadRadarInfo[3] = (byte) CamryCan.this.iRadarArray3[bydata[6]];
                            }
                            byte[] bArr = {1, CamryCan.m_stHeadRadarInfo[0], CamryCan.m_stHeadRadarInfo[1], CamryCan.m_stHeadRadarInfo[2], CamryCan.m_stHeadRadarInfo[3], CamryCan.m_stBackRadarInfo[0], CamryCan.m_stBackRadarInfo[1], CamryCan.m_stBackRadarInfo[2], CamryCan.m_stBackRadarInfo[3]};
                            if (CamryCan.mApp == null || CamryCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (CamryCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(CamryCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                } else {
                                    EventUtils.sendBroadcastRadar(CamryCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (CamryCan.this.mAirSupplierID == 5 && (CamryCan.this.mCarType == 126 || CamryCan.this.mCarType == 127 || CamryCan.this.mCarType == 198)) {
                                return;
                            }
                            if (CamryCan.this.mAirSupplierID == 5 && CamryCan.this.mCarType == 236) {
                                if (bydata[3] >= 0 && bydata[3] <= 10) {
                                    CamryCan.m_stHeadRadarInfo[0] = (byte) CamryCan.this.iRadarArray2[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 10) {
                                    CamryCan.m_stHeadRadarInfo[1] = (byte) CamryCan.this.iRadarArray2[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 10) {
                                    CamryCan.m_stHeadRadarInfo[2] = (byte) CamryCan.this.iRadarArray2[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 10) {
                                    CamryCan.m_stHeadRadarInfo[3] = (byte) CamryCan.this.iRadarArray2[bydata[6]];
                                }
                            } else {
                                if (bydata[3] >= 0 && bydata[3] <= 4) {
                                    CamryCan.m_stHeadRadarInfo[0] = (byte) CamryCan.this.iRadarArray[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 4) {
                                    CamryCan.m_stHeadRadarInfo[1] = (byte) CamryCan.this.iRadarArray[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 4) {
                                    CamryCan.m_stHeadRadarInfo[2] = (byte) CamryCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 4) {
                                    CamryCan.m_stHeadRadarInfo[3] = (byte) CamryCan.this.iRadarArray[bydata[6]];
                                }
                            }
                            byte[] bArr = {1, CamryCan.m_stHeadRadarInfo[0], CamryCan.m_stHeadRadarInfo[1], CamryCan.m_stHeadRadarInfo[2], CamryCan.m_stHeadRadarInfo[3], CamryCan.m_stBackRadarInfo[0], CamryCan.m_stBackRadarInfo[1], CamryCan.m_stBackRadarInfo[2], CamryCan.m_stBackRadarInfo[3]};
                            if (CamryCan.mApp == null || CamryCan.mApp.getEvtService() == null) {
                                return;
                            }
                            EventUtils.sendBroadcastRadar(CamryCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                            CamryCan.this.SetRadarData(bArr);
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            int i;
                            String str;
                            boolean z;
                            Log.i(CamryCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            Log.i(CamryCan.TAG, "******mAirSupplierID*****: " + CamryCan.this.mAirSupplierID);
                            boolean z2 = true;
                            if (CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 17 || CamryCan.this.mAirSupplierID == 18 || (((CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 25 || CamryCan.this.mAirSupplierID == 26) && (CamryCan.this.mLogoType == 136 || CamryCan.this.mLogoType == 138 || CamryCan.this.mLogoType == 137 || CamryCan.this.mLogoType == 182 || CamryCan.this.mLogoType == 183 || CamryCan.this.mCarType == 277)) || ((CamryCan.this.mAirSupplierID == 11 && (CamryCan.this.mCarType == 277 || CamryCan.this.mCarType == 333 || CamryCan.this.mCarType == 339 || CamryCan.this.mCarType == 350)) || CamryCan.this.mAirSupplierID == 14 || (CamryCan.this.mAirSupplierID == 11 && CamryCan.this.mCarType == 72)))) {
                                if ((bydata[3] & 128) > 0) {
                                    CamryCan.this.mCarAirState.bAirOn = true;
                                } else {
                                    CamryCan.this.mCarAirState.bAirOn = false;
                                }
                                if ((bydata[3] & 64) > 0) {
                                    CamryCan.this.mCarAirState.bAcOn = true;
                                } else {
                                    CamryCan.this.mCarAirState.bAcOn = false;
                                }
                                if ((bydata[3] & 32) > 0) {
                                    CamryCan.this.mCarAirState.bOutCircleOn = true;
                                } else {
                                    CamryCan.this.mCarAirState.bOutCircleOn = false;
                                }
                                if (CamryCan.this.mLogoType == 25 || CamryCan.this.mLogoType == 24 || CamryCan.this.mLogoType == 226 || CamryCan.this.mLogoType == 227 || CamryCan.this.mLogoType == 255 || CamryCan.this.mCarType == 243 || CamryCan.this.mCarType == 242) {
                                    if ((bydata[3] & 16) > 0) {
                                        CamryCan.this.mCarAirState.bNanoeOn = true;
                                    } else {
                                        CamryCan.this.mCarAirState.bNanoeOn = false;
                                    }
                                } else if (!CamryCan.this.isLunarSetting()) {
                                    if ((bydata[3] & 16) > 0) {
                                        CamryCan.this.mCarAirState.bNanoeOn = true;
                                    } else {
                                        CamryCan.this.mCarAirState.bNanoeOn = false;
                                    }
                                } else if ((bydata[3] & 16) > 0) {
                                    CamryCan.this.mCarAirState.bBigAutoOn = true;
                                } else {
                                    CamryCan.this.mCarAirState.bBigAutoOn = false;
                                }
                                int i2 = 8;
                                if ((bydata[3] & 8) > 0) {
                                    CamryCan.this.mCarAirState.bSmallAutoOn = true;
                                } else {
                                    CamryCan.this.mCarAirState.bSmallAutoOn = false;
                                }
                                if ((bydata[3] & 4) > 0) {
                                    CamryCan.this.mCarAirState.bDualOn = true;
                                } else {
                                    CamryCan.this.mCarAirState.bDualOn = false;
                                }
                                if ((bydata[3] & 2) > 0) {
                                    CamryCan.this.mCarAirState.bMaxFrontOn = true;
                                } else {
                                    CamryCan.this.mCarAirState.bMaxFrontOn = false;
                                }
                                if (CamryCan.this.mAirSupplierID == 14) {
                                    if ((bydata[3] & 16) > 0) {
                                        CamryCan.this.mCarAirState.bSmallAutoOn = true;
                                    } else {
                                        CamryCan.this.mCarAirState.bSmallAutoOn = false;
                                    }
                                    if ((bydata[7] & 128) > 0) {
                                        CamryCan.this.mCarAirState.bMaxFrontOn = true;
                                    } else {
                                        CamryCan.this.mCarAirState.bMaxFrontOn = false;
                                    }
                                }
                                if (CamryCan.this.mLogoType == 214 || CamryCan.this.mLogoType == 253) {
                                    if ((bydata[3] & 1) > 0) {
                                        CamryCan.this.mCarAirState.bAutoBaiDong = true;
                                    } else {
                                        CamryCan.this.mCarAirState.bAutoBaiDong = false;
                                    }
                                }
                                if ((bydata[7] & 128) > 0) {
                                    CamryCan.this.mCarAirState.bHuaFenOn = true;
                                } else {
                                    CamryCan.this.mCarAirState.bHuaFenOn = false;
                                }
                                if ((bydata[7] & 16) > 0) {
                                    CamryCan.this.mCarAirState.bAQSInCircle = true;
                                } else {
                                    CamryCan.this.mCarAirState.bAQSInCircle = false;
                                }
                                if ((bydata[7] & 4) > 0) {
                                    CamryCan.this.mCarAirState.bRearLock = true;
                                } else {
                                    CamryCan.this.mCarAirState.bRearLock = false;
                                }
                                if (CamryCan.this.mLogoType != 147 && CamryCan.this.mCarType != 180) {
                                    if (CamryCan.this.mCarType != 164 && CamryCan.this.mCarType != 165 && CamryCan.this.mCarType != 285 && CamryCan.this.mLogoType != 166 && CamryCan.this.mLogoType != 167 && CamryCan.this.mCarType != 269 && CamryCan.this.mCarType != 272) {
                                        if (CamryCan.this.mCarType != 43 && CamryCan.this.mCarType != 42) {
                                            if (CamryCan.this.mAirSupplierID != 26) {
                                                if ((bydata[3] & 1) > 0) {
                                                    CamryCan.this.mCarAirState.bRearOn = true;
                                                } else {
                                                    CamryCan.this.mCarAirState.bRearOn = false;
                                                }
                                            }
                                        } else if ((bydata[7] & 64) > 0) {
                                            CamryCan.this.mCarAirState.bRearOn = true;
                                        } else {
                                            CamryCan.this.mCarAirState.bRearOn = false;
                                        }
                                    } else {
                                        if ((bydata[7] & 64) > 0) {
                                            CamryCan.this.mCarAirState.bRearOn = true;
                                        } else {
                                            CamryCan.this.mCarAirState.bRearOn = false;
                                        }
                                        if ((bydata[7] & 32) > 0) {
                                            CamryCan.this.mCarAirState.bAQSInCircle = true;
                                        } else {
                                            CamryCan.this.mCarAirState.bAQSInCircle = false;
                                        }
                                    }
                                } else if ((bydata[7] & 64) > 0) {
                                    CamryCan.this.mCarAirState.bRearOn = true;
                                } else {
                                    CamryCan.this.mCarAirState.bRearOn = false;
                                }
                                if (CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 17 || CamryCan.this.mAirSupplierID == 18 || CamryCan.this.mAirSupplierID == 25) {
                                    if ((bydata[7] & 64) > 0) {
                                        CamryCan.this.mCarAirState.bRearOn = true;
                                    } else {
                                        CamryCan.this.mCarAirState.bRearOn = false;
                                    }
                                    if ((bydata[3] & 1) > 0) {
                                        CamryCan.this.mCarAirState.bFrontHotOn = true;
                                    } else {
                                        CamryCan.this.mCarAirState.bFrontHotOn = false;
                                    }
                                }
                                if (((CamryCan.this.mCustomerType == 4 && (CamryCan.this.mLogoType == 136 || CamryCan.this.mLogoType == 137)) || CamryCan.this.mCarType == 277 || CamryCan.this.mCarType == 333 || CamryCan.this.mCarType == 339 || CamryCan.this.mCarType == 350 || (CamryCan.this.mAirSupplierID == 11 && CamryCan.this.mCarType == 72)) && CamryCan.this.mAirSupplierID != 26) {
                                    if ((bydata[3] & 1) > 0) {
                                        CamryCan.this.mCarAirState.bRearOn = true;
                                    } else {
                                        CamryCan.this.mCarAirState.bRearOn = false;
                                    }
                                }
                                if ((bydata[4] & 128) > 0) {
                                    CamryCan.this.mCarAirState.bFunDirectHead = true;
                                } else {
                                    CamryCan.this.mCarAirState.bFunDirectHead = false;
                                }
                                if ((bydata[4] & 64) > 0) {
                                    CamryCan.this.mCarAirState.bFunDirectLevel = true;
                                } else {
                                    CamryCan.this.mCarAirState.bFunDirectLevel = false;
                                }
                                if ((bydata[4] & 32) > 0) {
                                    CamryCan.this.mCarAirState.bFunDirectFoot = true;
                                } else {
                                    CamryCan.this.mCarAirState.bFunDirectFoot = false;
                                }
                                if ((bydata[4] & 16) > 0) {
                                    CamryCan.this.mCarAirState.bRequestShowAirInfo = true;
                                } else {
                                    CamryCan.this.mCarAirState.bRequestShowAirInfo = false;
                                }
                                CamryCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                                if (CamryCan.this.mLogoType == 147 || CamryCan.this.mCarType == 249 || CamryCan.this.mCarType == 241 || CamryCan.this.mLogoType == 166 || CamryCan.this.mLogoType == 167 || CamryCan.this.mCarType == 269 || ((CamryCan.this.mCarType == 272 && CamryCan.this.mAirSupplierID == 17 && CamryCan.this.mCarYear == 0) || CamryCan.this.mCarType == 279 || CamryCan.this.mCarType == 285)) {
                                    CamryCan.this.mCarAirState.byMaxFunStrengthStall = 5;
                                }
                                if (CamryCan.this.mLogoType == 240 || CamryCan.this.mCarType == 252 || ((CamryCan.this.mCarType == 277 || CamryCan.this.mCarType == 333 || CamryCan.this.mCarType == 339 || CamryCan.this.mCarType == 350) && CamryCan.this.mCarYear == 1)) {
                                    CamryCan.this.mCarAirState.byMaxFunStrengthStall = 4;
                                }
                                if ((CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 18) && CamryCan.this.mCarType == 334) {
                                    CamryCan.this.mCarAirState.byMaxFunStrengthStall = 6;
                                }
                                if (CamryCan.this.mLogoType == 22) {
                                    CamryCan.this.mCarAirState.bSmallAutoHide = true;
                                }
                                CamryCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                                if (!CamryCan.this.mChangeAirButtonOrder && (!CamryCan.this.bYouTaiCarNew || (CamryCan.this.mCustomerType != 3 && CamryCan.this.mLogoType != 255))) {
                                    if (CamryCan.this.bYouTaiCarNew && CamryCan.this.mCustomerType != 13 && (CamryCan.this.mCarType == 243 || CamryCan.this.mCarType == 242)) {
                                        CamryCan.this.setCanAirTempInfo(bydata[6] & 255, bydata[5] & 255);
                                    } else {
                                        CamryCan.this.setCanAirTempInfo(bydata[5] & 255, bydata[6] & 255);
                                    }
                                } else {
                                    CamryCan.this.setCanAirTempInfo(bydata[6] & 255, bydata[5] & 255);
                                }
                                if ((bydata[7] & 8) > 0) {
                                    CamryCan.this.mCarAirState.bAcMax = true;
                                } else {
                                    CamryCan.this.mCarAirState.bAcMax = false;
                                }
                                if ((bydata[7] & 128) > 0) {
                                    CamryCan.this.mCarAirState.bHuaFenOn = true;
                                } else {
                                    CamryCan.this.mCarAirState.bHuaFenOn = false;
                                }
                                if ((bydata[7] & 4) > 0) {
                                    CamryCan.this.mCarAirState.bRearLock = true;
                                } else {
                                    CamryCan.this.mCarAirState.bRearLock = false;
                                }
                                if (CamryCan.this.mAirSupplierID == 17) {
                                    if ((bydata[3] & 16) > 0) {
                                        CamryCan.this.mCarAirState.bRearviewMirrorOn = true;
                                    } else {
                                        CamryCan.this.mCarAirState.bRearviewMirrorOn = false;
                                    }
                                    if ((bydata[3] & 1) > 0) {
                                        CamryCan.this.mCarAirState.bRearLock = true;
                                    } else {
                                        CamryCan.this.mCarAirState.bRearLock = false;
                                    }
                                }
                                if ((CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26) && (CamryCan.this.mLogoType == 136 || CamryCan.this.mLogoType == 138 || CamryCan.this.mLogoType == 137 || CamryCan.this.mLogoType == 182 || CamryCan.this.mLogoType == 183 || CamryCan.this.mLogoType == 277)) {
                                    if ((bydata[7] & 128) > 0) {
                                        CamryCan.this.mCarAirState.bMaxFrontOn = true;
                                    } else {
                                        CamryCan.this.mCarAirState.bMaxFrontOn = false;
                                    }
                                    if (CamryCan.this.mAirSupplierID != 26) {
                                        if ((bydata[7] & 64) > 0) {
                                            CamryCan.this.mCarAirState.bRearOn = true;
                                        } else {
                                            CamryCan.this.mCarAirState.bRearOn = false;
                                        }
                                    }
                                }
                                if (CamryCan.this.mCarType == 43 || CamryCan.this.mCarType == 42 || CamryCan.this.mCarType == 74 || CamryCan.this.mCarType == 73 || CamryCan.this.mCarType == 75 || CamryCan.this.mCarType == 165 || CamryCan.this.mCarType == 285 || CamryCan.this.mCarType == 164 || CamryCan.this.mCarType == 180 || CamryCan.this.mCarType == 182 || CamryCan.this.mCarType == 183 || CamryCan.this.mCarType == 234 || CamryCan.this.mCarType == 233 || CamryCan.this.mCarType == 223 || CamryCan.this.mCarType == 226 || CamryCan.this.mCarType == 227 || CamryCan.this.mCarType == 231 || CamryCan.this.mCarType == 246 || CamryCan.this.mCarType == 240 || CamryCan.this.mCarType == 252 || CamryCan.this.mCarType == 249 || CamryCan.this.mCarType == 241 || CamryCan.this.mCarType == 243 || CamryCan.this.mCarType == 242 || CamryCan.this.mCarType == 267 || CamryCan.this.mCarType == 269 || CamryCan.this.mCarType == 272 || CamryCan.this.mCarType == 279 || (CamryCan.this.mAirSupplierID != 12 && CamryCan.this.mAirSupplierID != 26 && CamryCan.this.mCarType == 277)) {
                                    if (CamryCan.this.mAirSupplierID == 25) {
                                        if (CamryCan.this.mCarAirState.m_byTempUnit == 1) {
                                            i = (bydata[8] & 255) - 40;
                                            str = i + "℉";
                                        } else {
                                            i = (int) (((bydata[8] & 255) - 80) * 0.5f);
                                            str = i + "℃";
                                        }
                                        if (CamryCan.this.mCarAirState.m_OutSideTemp != i) {
                                            CamryCan.this.mCarAirState.m_OutSideTemp = i;
                                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                            intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, str);
                                            intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                        }
                                    } else {
                                        int i3 = (int) (((bydata[8] & 255) - 80) * 0.5f);
                                        String strLoadTempText = EventUtils.LoadTempText(CamryCan.this.mContext, i3 + "℃", CamryCan.this.mbTmpUnitC);
                                        if (CamryCan.this.mCarAirState.m_OutSideTemp != i3) {
                                            CamryCan.this.mCarAirState.m_OutSideTemp = i3;
                                            Intent intent2 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                            intent2.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                            intent2.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i3);
                                            CamryCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                        }
                                    }
                                }
                                if ((CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26) && (CamryCan.this.mLogoType == 138 || CamryCan.this.mLogoType == 137 || CamryCan.this.mLogoType == 136 || CamryCan.this.mLogoType == 182 || CamryCan.this.mLogoType == 183 || CamryCan.this.mLogoType == 277)) {
                                    CamryCan.this.mCarAirState.bLeftSeatHotLevel = bydata[8] & 3;
                                    CamryCan.this.mCarAirState.bRightSeatHotLevel = (bydata[8] >> 2) & 3;
                                    CamryCan.this.mCarAirState.byLeftColdLevel = (bydata[8] >> 4) & 3;
                                    CamryCan.this.mCarAirState.byRightColdLevel = (bydata[8] >> 6) & 3;
                                }
                                if (bydata.length >= 11) {
                                    CamryCan.this.mCarAirState.byRearFunStrength = bydata[10] & 15;
                                    setCanRearAirTempInfo(bydata[9] & 255, bydata[11] & 255);
                                    if (CamryCan.this.mCarType == 231 || CamryCan.this.mCarType == 246) {
                                        CamryCan.this.mCarAirState.m_byRearRighTemp = CamryCan.this.mCarAirState.m_byRearLeftTemp;
                                    }
                                    if ((bydata[10] & 128) > 0) {
                                        CamryCan.this.mCarAirState.bRearAirOn = true;
                                    } else {
                                        CamryCan.this.mCarAirState.bRearAirOn = false;
                                    }
                                    if ((bydata[10] & 64) > 0) {
                                        CamryCan.this.mCarAirState.bRearFunDirectLevel = true;
                                    } else {
                                        CamryCan.this.mCarAirState.bRearFunDirectLevel = false;
                                    }
                                    if ((bydata[10] & 32) > 0) {
                                        CamryCan.this.mCarAirState.bRearFunDirectFoot = true;
                                    } else {
                                        CamryCan.this.mCarAirState.bRearFunDirectFoot = false;
                                    }
                                    if ((bydata[10] & 16) > 0) {
                                        CamryCan.this.mCarAirState.bRearAutoOn = true;
                                    } else {
                                        CamryCan.this.mCarAirState.bRearAutoOn = false;
                                    }
                                    if ((CamryCan.this.mLogoType == 214 || CamryCan.this.mLogoType == 253 || CamryCan.this.mLogoType == 255 || CamryCan.this.mLogoType == 75 || CamryCan.this.mLogoType == 239) && bydata.length > 12) {
                                        int i4 = bydata[12] & 3;
                                        if (i4 == 0) {
                                            CamryCan.this.mCarAirState.bFunDirectHead = false;
                                            CamryCan.this.mCarAirState.bFunDirectLevel = false;
                                            CamryCan.this.mCarAirState.bFunDirectFoot = false;
                                        } else if (i4 == 1) {
                                            CamryCan.this.mCarAirState.bFunDirectHead = false;
                                            CamryCan.this.mCarAirState.bFunDirectLevel = true;
                                            CamryCan.this.mCarAirState.bFunDirectFoot = false;
                                        } else if (i4 == 2) {
                                            CamryCan.this.mCarAirState.bFunDirectHead = false;
                                            CamryCan.this.mCarAirState.bFunDirectLevel = true;
                                            CamryCan.this.mCarAirState.bFunDirectFoot = true;
                                        } else if (i4 == 3) {
                                            CamryCan.this.mCarAirState.bFunDirectHead = false;
                                            CamryCan.this.mCarAirState.bFunDirectLevel = false;
                                            CamryCan.this.mCarAirState.bFunDirectFoot = true;
                                        }
                                        int i5 = (bydata[12] >> 2) & 3;
                                        if (i5 == 0) {
                                            CamryCan.this.mCarAirState.bFunDirectHeadRight = false;
                                            CamryCan.this.mCarAirState.bFunDirectLevelRight = false;
                                            CamryCan.this.mCarAirState.bFunDirectFootRight = false;
                                        } else if (i5 == 1) {
                                            CamryCan.this.mCarAirState.bFunDirectHeadRight = false;
                                            CamryCan.this.mCarAirState.bFunDirectLevelRight = true;
                                            CamryCan.this.mCarAirState.bFunDirectFootRight = false;
                                        } else if (i5 == 2) {
                                            CamryCan.this.mCarAirState.bFunDirectHeadRight = false;
                                            CamryCan.this.mCarAirState.bFunDirectLevelRight = true;
                                            CamryCan.this.mCarAirState.bFunDirectFootRight = true;
                                        } else if (i5 == 3) {
                                            CamryCan.this.mCarAirState.bFunDirectHeadRight = false;
                                            CamryCan.this.mCarAirState.bFunDirectLevelRight = false;
                                            CamryCan.this.mCarAirState.bFunDirectFootRight = true;
                                        }
                                        if ((bydata[12] & 16) > 0) {
                                            CamryCan.this.mCarAirState.bFunDirectHead = true;
                                            CamryCan.this.mCarAirState.bFunDirectFoot = true;
                                            CamryCan.this.mCarAirState.bFunDirectHeadRight = true;
                                            CamryCan.this.mCarAirState.bFunDirectFootRight = true;
                                        }
                                    }
                                    if (bydata.length > 12) {
                                        if ((bydata[12] & 32) > 0) {
                                            CamryCan.this.mCarAirState.bRearviewMirrorOn = true;
                                        } else {
                                            CamryCan.this.mCarAirState.bRearviewMirrorOn = false;
                                        }
                                        if (CamryCan.this.mAirSupplierID == 18 && CamryCan.this.mCarType == 279) {
                                            if ((bydata[12] & 64) > 0) {
                                                CamryCan.this.mCarAirState.bAutoBaiDong = true;
                                            } else {
                                                CamryCan.this.mCarAirState.bAutoBaiDong = false;
                                            }
                                        }
                                    }
                                    if (bydata.length > 13) {
                                        boolean z3 = (bydata[13] & 1) > 0;
                                        boolean z4 = (bydata[13] & 2) > 0;
                                        if (z4 && !z3) {
                                            CamryCan.this.mCarAirState.bRearHI_LO = 2;
                                        } else if (z4 || !z3) {
                                            CamryCan.this.mCarAirState.bRearHI_LO = 0;
                                        } else {
                                            CamryCan.this.mCarAirState.bRearHI_LO = 1;
                                        }
                                        if (CamryCan.this.mAirSupplierID == 18) {
                                            if ((bydata[13] & 4) > 0) {
                                                CamryCan.this.mCarAirState.bRearAcOn = true;
                                            } else {
                                                CamryCan.this.mCarAirState.bRearAcOn = false;
                                            }
                                        }
                                    }
                                }
                                if (CamryCan.this.mAirSupplierID == 17 && bydata.length > 10) {
                                    boolean z5 = (bydata[10] & 128) > 0;
                                    boolean z6 = (bydata[10] & 32) > 0;
                                    if (z6 && !z5) {
                                        CamryCan.this.mCarAirState.bRearHI_LO = 2;
                                    } else if (z6 || !z5) {
                                        CamryCan.this.mCarAirState.bRearHI_LO = 0;
                                    } else {
                                        CamryCan.this.mCarAirState.bRearHI_LO = 1;
                                    }
                                    if ((bydata[10] & 64) > 0) {
                                        CamryCan.this.mCarAirState.bRearAcOn = true;
                                    } else {
                                        CamryCan.this.mCarAirState.bRearAcOn = false;
                                    }
                                }
                                if (CamryCan.this.mCustomerType == 13 && CamryCan.this.mCarType == 42 && CamryCan.this.iAirPannelType == 3) {
                                    CamryCan.this.mCarAirState.bSmallAutoHide = true;
                                    CamryCan.this.mCarAirState.bDualHide = true;
                                }
                                if (CamryCan.this.mLogoType == 22) {
                                    CamryCan.this.mCarAirState.bSmallAutoHide = true;
                                }
                                if (CamryCan.this.mCarType == 21 || CamryCan.this.mLogoType == 24 || CamryCan.this.mLogoType == 324) {
                                    CamryCan.this.mCarAirState.bDualHide = true;
                                    CamryCan.this.mCarAirState.bSmallAutoHide = true;
                                }
                                if (CamryCan.this.mLogoType == 214 || CamryCan.this.mLogoType == 253 || CamryCan.this.mLogoType == 255 || CamryCan.this.mLogoType == 239 || CamryCan.this.mCarType == 279 || (CamryCan.this.mCarYear == 3 && (CamryCan.this.mLogoType == 80 || CamryCan.this.mLogoType == 81))) {
                                    CamryCan.this.mCarAirState.bDualHide = true;
                                }
                                if (CamryCan.this.mCarType == 233) {
                                    CamryCan.this.mCarAirState.bSmallAutoHide = true;
                                }
                                if (CamryCan.this.mCarType == 267) {
                                    CamryCan.this.mCarAirState.bMaxFrontOnHide = true;
                                    CamryCan.this.mCarAirState.bSmallAutoHide = true;
                                    CamryCan.this.mCarAirState.bDualHide = true;
                                }
                                if ((CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26) && (CamryCan.this.mLogoType == 136 || CamryCan.this.mLogoType == 138 || CamryCan.this.mLogoType == 137 || CamryCan.this.mLogoType == 182 || CamryCan.this.mLogoType == 183 || CamryCan.this.mLogoType == 277)) {
                                    i2 = 9;
                                }
                                boolean z7 = false;
                                for (int i6 = 0; i6 < i2; i6++) {
                                    if ((CamryCan.this.mAirSupplierID != 12 && CamryCan.this.mAirSupplierID != 26) || i6 != 4 || ((bydata[4] & 16) != 0 && (bydata[4] & 16) != 1)) {
                                        if (bydata[i6] != CamryCan.mAirDataold[i6]) {
                                            z7 = true;
                                        }
                                        CamryCan.mAirDataold[i6] = bydata[i6];
                                    }
                                }
                                if (bydata.length >= 12) {
                                    int length = bydata.length - 1;
                                    ArrayCopyUtil.arraycopy(bydata, 0, CamryCan.this.mCarAirState.mAirDataWithRear, 0, 11);
                                    for (int i7 = 0; i7 < length; i7++) {
                                        if ((CamryCan.this.mAirSupplierID != 12 && CamryCan.this.mAirSupplierID != 26) || i7 != 4 || ((bydata[4] & 16) != 0 && (bydata[4] & 16) != 1)) {
                                            if (bydata[i7] != CamryCan.mAirDataoldWithRear[i7]) {
                                                z7 = true;
                                            }
                                            CamryCan.mAirDataoldWithRear[i7] = bydata[i7];
                                        }
                                    }
                                }
                                Log.i(CamryCan.TAG, "******brefreshUI*****: " + z7);
                                if (z7) {
                                    if (((CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26) && (CamryCan.this.mLogoType == 136 || CamryCan.this.mLogoType == 138 || CamryCan.this.mLogoType == 137 || CamryCan.this.mLogoType == 182 || CamryCan.this.mLogoType == 183)) || (CamryCan.this.mCustomerType == 53 && CamryCan.this.mCarType == 277)) {
                                        if (CamryCan.bFirstRecAir) {
                                            boolean unused = CamryCan.bFirstRecAir = false;
                                        } else {
                                            boolean z8 = CamryCan.this.mCarAirState.bSmallAutoOn;
                                        }
                                    }
                                    if (CamryCan.this.mCustomerType == 13 || !CamryCan.mApp.isHorizontal()) {
                                        z = false;
                                    } else if (CamryCan.bFirstRecAir) {
                                        z = false;
                                        boolean unused2 = CamryCan.bFirstRecAir = false;
                                    } else {
                                        z = false;
                                        CamryCan.this.mHandler.sendEmptyMessage(4099);
                                    }
                                    CamryCan.this.mHandler.sendEmptyMessage(4096);
                                    Intent intent3 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                    intent3.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, CamryCan.this.mCarAirState);
                                    CamryCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                    Intent intent4 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT2);
                                    intent4.putExtra("bAcOn", CamryCan.this.mCarAirState.bAcOn);
                                    if (CamryCan.this.mCarAirState.byRearFunStrength <= 0 && CamryCan.this.mCarAirState.byFunStrength <= 0) {
                                        z2 = z;
                                    }
                                    intent4.putExtra("byRearFunStrength", z2);
                                    intent4.putExtra("bOutCircleOn", CamryCan.this.mCarAirState.bOutCircleOn);
                                    intent4.putExtra("bRearOn", CamryCan.this.mCarAirState.bRearOn);
                                    intent4.putExtra("bHuaFenOn", CamryCan.this.mCarAirState.bHuaFenOn);
                                    CamryCan.this.mContext.sendBroadcast(intent4);
                                }
                            }
                        }

                        public void setCanRearAirTempInfo(int iLeft, int iRight) {
                            String string;
                            String string2;
                            String string3;
                            String string4 = "--";
                            if (CamryCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iLeft == 0) {
                                    string3 = CamryCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iLeft == 31) {
                                    string3 = CamryCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iLeft < 1 || iLeft > 254) {
                                    string3 = "";
                                } else if ((CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 17 || CamryCan.this.mAirSupplierID == 18 || CamryCan.this.mAirSupplierID == 25) && iLeft >= 33 && iLeft <= 38) {
                                    string3 = (((double) (iLeft - 3)) * 0.5d) + "°C";
                                } else {
                                    string3 = (CamryCan.this.mAirSupplierID != 8 || !(CamryCan.this.mCarType == 126 || CamryCan.this.mCarType == 127) || iLeft < 32 || iLeft > 35) ? ((((double) (iLeft - 1)) * 0.5d) + 18.0d) + "°C" : (((double) iLeft) * 0.5d) + "°C";
                                }
                                string = EventUtils.LoadTempText(CamryCan.this.mContext, string3, CamryCan.this.mbTmpUnitC);
                            } else if (iLeft == 0) {
                                string = CamryCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft == 31 || iLeft == 255) {
                                string = CamryCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (CamryCan.this.mAirSupplierID != 1 && CamryCan.this.mAirSupplierID != 17 && CamryCan.this.mAirSupplierID != 18 && CamryCan.this.mAirSupplierID != 25) {
                                string = iLeft + "°F";
                            } else if (iLeft >= 1 && iLeft <= 29) {
                                string = (iLeft + 64) + "°F";
                            } else {
                                string = (iLeft < 33 || iLeft > 38) ? "--" : (iLeft + 26) + "°F";
                            }
                            if (CamryCan.this.mCarAirState.byRearFunStrength == 0) {
                                string = "";
                            }
                            CamryCan.this.mCarAirState.m_byRearLeftTemp = string;
                            if (CamryCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRight == 0) {
                                    string2 = CamryCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRight == 31) {
                                    string2 = CamryCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iRight < 1 || iRight > 254) {
                                    string2 = "";
                                } else {
                                    string2 = ((CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 17 || CamryCan.this.mAirSupplierID == 18) && iRight >= 33 && iRight <= 38) ? (((double) (iRight - 3)) * 0.5d) + "°C" : ((((double) (iRight - 1)) * 0.5d) + 18.0d) + "°C";
                                }
                                string4 = EventUtils.LoadTempText(CamryCan.this.mContext, string2, CamryCan.this.mbTmpUnitC);
                            } else if (iRight == 0) {
                                string4 = CamryCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRight != 255) {
                                if (CamryCan.this.mAirSupplierID != 1 && CamryCan.this.mAirSupplierID != 17 && CamryCan.this.mAirSupplierID != 18) {
                                    string4 = iRight + "°F";
                                } else if (iRight >= 1 && iRight <= 29) {
                                    string4 = (iRight + 64) + "°F";
                                } else if (iRight >= 33 && iRight <= 38) {
                                    string4 = (iRight + 26) + "°F";
                                } else if (iRight == 31) {
                                    string4 = CamryCan.this.mContext.getString(R.string.lbl_hi);
                                }
                            } else {
                                string4 = CamryCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (CamryCan.this.mCarAirState.byRearFunStrength == 0) {
                                string4 = "";
                            }
                            CamryCan.this.mCarAirState.m_byRearRighTemp = string4;
                        }

                        public void OnHandleCanAirCmd_RX5(byte[] bydata) {
                            Log.i(CamryCan.TAG, "******OnHandleCanAirCmd_RX5*****: " + EventUtils.bytesToHexString(bydata));
                            if (CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 18) {
                                if ((bydata[3] & 128) > 0) {
                                    CamryCan.mCarAirStruct.bAirOn = true;
                                    CamryCan.this.mCarAirState.bAirOn = true;
                                } else {
                                    CamryCan.mCarAirStruct.bAirOn = false;
                                    CamryCan.this.mCarAirState.bAirOn = false;
                                }
                                if ((bydata[3] & 64) > 0) {
                                    CamryCan.mCarAirStruct.bAcOn = true;
                                    CamryCan.this.mCarAirState.bAcOn = true;
                                } else {
                                    CamryCan.mCarAirStruct.bAcOn = false;
                                    CamryCan.this.mCarAirState.bAcOn = false;
                                }
                                if ((bydata[3] & 32) > 0) {
                                    CamryCan.mCarAirStruct.bOutCircleOn = true;
                                    CamryCan.this.mCarAirState.bOutCircleOn = true;
                                } else {
                                    CamryCan.mCarAirStruct.bOutCircleOn = false;
                                    CamryCan.this.mCarAirState.bOutCircleOn = false;
                                }
                                if ((bydata[3] & 16) > 0) {
                                    CamryCan.mCarAirStruct.bBigAutoOn = true;
                                    CamryCan.this.mCarAirState.bBigAutoOn = true;
                                } else {
                                    CamryCan.mCarAirStruct.bBigAutoOn = false;
                                    CamryCan.this.mCarAirState.bBigAutoOn = false;
                                }
                                if ((bydata[3] & 8) > 0) {
                                    CamryCan.mCarAirStruct.bSmallAutoOn = true;
                                    CamryCan.this.mCarAirState.bSmallAutoOn = true;
                                } else {
                                    CamryCan.mCarAirStruct.bSmallAutoOn = false;
                                    CamryCan.this.mCarAirState.bSmallAutoOn = false;
                                }
                                if ((bydata[3] & 4) > 0) {
                                    CamryCan.mCarAirStruct.bDualOn = true;
                                    CamryCan.this.mCarAirState.bDualOn = true;
                                } else {
                                    CamryCan.mCarAirStruct.bDualOn = false;
                                    CamryCan.this.mCarAirState.bDualOn = false;
                                }
                                if ((bydata[3] & 2) > 0) {
                                    CamryCan.mCarAirStruct.bMaxFrontOn = true;
                                    CamryCan.this.mCarAirState.bMaxFrontOn = true;
                                } else {
                                    CamryCan.mCarAirStruct.bMaxFrontOn = false;
                                    CamryCan.this.mCarAirState.bMaxFrontOn = false;
                                }
                                if ((bydata[4] & 128) > 0) {
                                    CamryCan.mCarAirStruct.bFunDirectLevelFoot = true;
                                    CamryCan.this.mCarAirState.bFunDirectLevelFoot = true;
                                } else {
                                    CamryCan.mCarAirStruct.bFunDirectLevelFoot = false;
                                    CamryCan.this.mCarAirState.bFunDirectLevelFoot = false;
                                }
                                if ((bydata[4] & 64) > 0) {
                                    CamryCan.mCarAirStruct.bFunDirectLevel = true;
                                    CamryCan.this.mCarAirState.bFunDirectLevel = true;
                                } else {
                                    CamryCan.mCarAirStruct.bFunDirectLevel = false;
                                    CamryCan.this.mCarAirState.bFunDirectLevel = false;
                                }
                                if ((bydata[4] & 32) > 0) {
                                    CamryCan.mCarAirStruct.bFunDirectFoot = true;
                                    CamryCan.this.mCarAirState.bFunDirectFoot = true;
                                } else {
                                    CamryCan.mCarAirStruct.bFunDirectFoot = false;
                                    CamryCan.this.mCarAirState.bFunDirectFoot = false;
                                }
                                if ((bydata[4] & 16) > 0) {
                                    CamryCan.mCarAirStruct.bFunDirectHeadFoot = true;
                                    CamryCan.this.mCarAirState.bFunDirectHeadFoot = true;
                                } else {
                                    CamryCan.mCarAirStruct.bFunDirectHeadFoot = false;
                                    CamryCan.this.mCarAirState.bFunDirectHeadFoot = false;
                                }
                                CamryCan.mCarAirStruct.byFunStrength = bydata[4] & 15;
                                CamryCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                                CamryCan.this.mCarAirState.bDualHide = true;
                                CamryCan.this.mCarAirState.bSmallAutoHide = true;
                                CamryCan.mCarAirStruct.m_byTempUnit = bydata[7] & 1;
                                CamryCan.mCarAirStruct.m_byLeftTemp = bydata[5] & 255;
                                CamryCan.mCarAirStruct.m_byRighTemp = bydata[5] & 255;
                                OnRefreshCanAirTempRX5Info(bydata[5] & 255, bydata[5] & 255);
                                if ((bydata[7] & 8) > 0) {
                                    CamryCan.mCarAirStruct.bAcMax = true;
                                    CamryCan.this.mCarAirState.bAcMax = true;
                                } else {
                                    CamryCan.mCarAirStruct.bAcMax = false;
                                    CamryCan.this.mCarAirState.bAcMax = false;
                                }
                                if ((bydata[7] & 64) > 0) {
                                    CamryCan.mCarAirStruct.bRearOn = true;
                                    CamryCan.this.mCarAirState.bRearOn = true;
                                } else {
                                    CamryCan.mCarAirStruct.bRearOn = false;
                                    CamryCan.this.mCarAirState.bRearOn = false;
                                }
                                if ((bydata[7] & 16) > 0) {
                                    CamryCan.this.mCarAirState.bECOModeOn = true;
                                } else {
                                    CamryCan.this.mCarAirState.bECOModeOn = false;
                                }
                                ArrayCopyUtil.arraycopy(bydata, 0, CamryCan.mCarAirStruct.mAirData, 0, 9);
                                boolean z = false;
                                for (int i = 0; i < 8; i++) {
                                    if (bydata[i] != CamryCan.mAirDataold[i]) {
                                        z = true;
                                    }
                                    CamryCan.mAirDataold[i] = bydata[i];
                                }
                                if (z) {
                                    CamryCan.this.mHandler.sendEmptyMessage(4096);
                                    Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                    intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, CamryCan.this.mCarAirState);
                                    CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                                if (z) {
                                    EventUtils.sendBroadcast(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bydata);
                                }
                            }
                        }

                        public void OnHandleCanAirPajieluoCmd_haoshouyin(byte[] bydata) {
                            Log.i(CamryCan.TAG, "******OnHandleCanAirPajieluoCmd_haoshouyin*****: " + EventUtils.bytesToHexString(bydata));
                            Log.i(CamryCan.TAG, "******mAirSupplierID*****: " + CamryCan.this.mAirSupplierID);
                            if (CamryCan.this.mAirSupplierID != 8) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                CamryCan.mCarAirStruct.bAirOn = true;
                                CamryCan.this.mCarAirState.bAirOn = true;
                            } else {
                                CamryCan.mCarAirStruct.bAirOn = false;
                                CamryCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CamryCan.mCarAirStruct.bAcOn = true;
                                CamryCan.this.mCarAirState.bAcOn = true;
                            } else {
                                CamryCan.mCarAirStruct.bAcOn = false;
                                CamryCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                CamryCan.mCarAirStruct.bOutCircleOn = true;
                                CamryCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                CamryCan.mCarAirStruct.bOutCircleOn = false;
                                CamryCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                CamryCan.mCarAirStruct.bSmallAutoOn = true;
                                CamryCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                CamryCan.mCarAirStruct.bSmallAutoOn = false;
                                CamryCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                CamryCan.mCarAirStruct.bDualOn = true;
                                CamryCan.this.mCarAirState.bDualOn = true;
                            } else {
                                CamryCan.mCarAirStruct.bDualOn = false;
                                CamryCan.this.mCarAirState.bDualOn = false;
                            }
                            if (CamryCan.this.mAirSupplierID == 8 && (CamryCan.this.mCarType == 126 || CamryCan.this.mCarType == 127)) {
                                CamryCan.this.mCarAirState.bDualHide = true;
                            }
                            if ((bydata[4] & 128) > 0) {
                                CamryCan.mCarAirStruct.bFunDirectHead = true;
                                CamryCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                CamryCan.mCarAirStruct.bFunDirectHead = false;
                                CamryCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                CamryCan.mCarAirStruct.bFunDirectLevel = true;
                                CamryCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                CamryCan.mCarAirStruct.bFunDirectLevel = false;
                                CamryCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                CamryCan.mCarAirStruct.bFunDirectFoot = true;
                                CamryCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                CamryCan.mCarAirStruct.bFunDirectFoot = false;
                                CamryCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                CamryCan.mCarAirStruct.bRequestShowAirInfo = true;
                            } else {
                                CamryCan.mCarAirStruct.bRequestShowAirInfo = false;
                            }
                            CamryCan.mCarAirStruct.byFunStrength = bydata[4] & 15;
                            CamryCan.this.mCarAirState.byFunStrength = CamryCan.mCarAirStruct.byFunStrength;
                            CamryCan.mCarAirStruct.m_byLeftTemp = bydata[5] & 255;
                            CamryCan.mCarAirStruct.m_byRighTemp = bydata[6] & 255;
                            CamryCan.mCarAirStruct.m_byRearLeftTemp = bydata[8] & 255;
                            if ((bydata[7] & 128) > 0) {
                                CamryCan.mCarAirStruct.bMaxFrontOn = true;
                                CamryCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                CamryCan.mCarAirStruct.bMaxFrontOn = false;
                                CamryCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                CamryCan.mCarAirStruct.bRearOn = true;
                                CamryCan.this.mCarAirState.bRearOn = true;
                            } else {
                                CamryCan.mCarAirStruct.bRearOn = false;
                                CamryCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                CamryCan.mCarAirStruct.bRearLock = true;
                            } else {
                                CamryCan.mCarAirStruct.bRearLock = false;
                            }
                            if ((bydata[9] & 128) > 0) {
                                CamryCan.this.mCarAirState.bRearFunDirectHead = true;
                            } else {
                                CamryCan.this.mCarAirState.bRearFunDirectHead = false;
                            }
                            if ((bydata[9] & 64) > 0) {
                                CamryCan.this.mCarAirState.bRearFunDirectLevel = true;
                                CamryCan.mCarAirStruct.bRearFunDirectLevel = true;
                            } else {
                                CamryCan.this.mCarAirState.bRearFunDirectLevel = false;
                                CamryCan.mCarAirStruct.bRearFunDirectLevel = false;
                            }
                            if ((bydata[9] & 32) > 0) {
                                CamryCan.this.mCarAirState.bRearFunDirectFoot = true;
                                CamryCan.mCarAirStruct.bRearFunDirectFoot = true;
                            } else {
                                CamryCan.this.mCarAirState.bRearFunDirectFoot = false;
                                CamryCan.mCarAirStruct.bRearFunDirectFoot = false;
                            }
                            CamryCan.mCarAirStruct.byRearFunStrength = bydata[9] & 15;
                            CamryCan.this.mCarAirState.byRearFunStrength = CamryCan.mCarAirStruct.byRearFunStrength;
                            if (CamryCan.this.mCarAirState.byRearFunStrength > 0) {
                                CamryCan.mCarAirStruct.bRearAirOn = true;
                                CamryCan.this.mCarAirState.bRearAirOn = true;
                            } else {
                                CamryCan.mCarAirStruct.bRearAirOn = false;
                                CamryCan.this.mCarAirState.bRearAirOn = false;
                            }
                            CamryCan.mCarAirStruct.m_byTempUnit = bydata[7] & 1;
                            CamryCan.this.mCarAirState.m_byTempUnit = CamryCan.mCarAirStruct.m_byTempUnit;
                            OnRefreshCanAirTempInfo_pjl(CamryCan.mCarAirStruct.m_byLeftTemp, CamryCan.mCarAirStruct.m_byRighTemp, CamryCan.mCarAirStruct.m_byRearLeftTemp);
                            boolean z = false;
                            for (int i = 0; i < 10; i++) {
                                if (bydata[i] != CamryCan.mAirDataold[i]) {
                                    z = true;
                                }
                                CamryCan.mAirDataold[i] = bydata[i];
                            }
                            if (z) {
                                CamryCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, CamryCan.this.mCarAirState);
                                CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanAirCmd_Crown_old(byte[] bydata) {
                            Log.i(CamryCan.TAG, "******OnHandleCanAirCmd_Crown_old*****: " + EventUtils.bytesToHexString(bydata));
                            Log.i(CamryCan.TAG, "******mAirSupplierID*****: " + CamryCan.this.mAirSupplierID);
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                CamryCan.this.mCarAirState.bAirOn = true;
                            } else {
                                CamryCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CamryCan.this.mCarAirState.bAcOn = true;
                            } else {
                                CamryCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                CamryCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                CamryCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                CamryCan.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                CamryCan.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                CamryCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                CamryCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                CamryCan.this.mCarAirState.bDualOn = true;
                            } else {
                                CamryCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                CamryCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                CamryCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                CamryCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                CamryCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                CamryCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                CamryCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                CamryCan.mCarAirStruct.bRequestShowAirInfo = true;
                            } else {
                                CamryCan.mCarAirStruct.bRequestShowAirInfo = false;
                            }
                            CamryCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            CamryCan.mCarAirStruct.m_byLeftTemp = bydata[5] & 255;
                            CamryCan.mCarAirStruct.m_byRighTemp = bydata[6] & 255;
                            if ((bydata[7] & 8) > 0) {
                                CamryCan.this.mCarAirState.bAcMax = true;
                            } else {
                                CamryCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[7] & 128) > 0) {
                                CamryCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                CamryCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                CamryCan.this.mCarAirState.bRearOn = true;
                            } else {
                                CamryCan.this.mCarAirState.bRearOn = false;
                            }
                            if (CamryCan.this.mLogoType == 335) {
                                if ((bydata[9] & 7) > 0) {
                                    CamryCan.this.mCarAirState.bRearAirOn = true;
                                } else {
                                    CamryCan.this.mCarAirState.bRearAirOn = true;
                                }
                            }
                            CamryCan.mCarAirStruct.m_byTempUnit = bydata[7] & 1;
                            CamryCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            OnRefreshCanAirTempInfo(CamryCan.mCarAirStruct.m_byLeftTemp, CamryCan.mCarAirStruct.m_byRighTemp);
                            if (CamryCan.this.mLogoType == 335) {
                                CamryCan.mCarAirStruct.m_byRearLeftTemp = bydata[8];
                                if ((bydata[9] & 128) > 0) {
                                    CamryCan.mCarAirStruct.bRearAutoOn = true;
                                } else {
                                    CamryCan.mCarAirStruct.bRearAutoOn = false;
                                }
                                if ((bydata[9] & 64) > 0) {
                                    CamryCan.mCarAirStruct.bRearFunDirectLevel = true;
                                } else {
                                    CamryCan.mCarAirStruct.bRearFunDirectLevel = false;
                                }
                                if ((bydata[9] & 32) > 0) {
                                    CamryCan.mCarAirStruct.bRearFunDirectFoot = true;
                                } else {
                                    CamryCan.mCarAirStruct.bRearFunDirectFoot = false;
                                }
                                CamryCan.mCarAirStruct.byRearFunStrength = bydata[9] & 15;
                            }
                            if (CamryCan.this.mLogoType != 335) {
                                ArrayCopyUtil.arraycopy(bydata, 0, CamryCan.mCarAirStruct.mAirData, 0, 9);
                                boolean z2 = false;
                                for (int i = 0; i < 8; i++) {
                                    if (bydata[i] != CamryCan.mAirDataold[i]) {
                                        z2 = true;
                                    }
                                    CamryCan.mAirDataold[i] = bydata[i];
                                }
                                z = z2;
                            }
                            if (z) {
                                CamryCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, CamryCan.this.mCarAirState);
                                CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if (z) {
                                EventUtils.sendBroadcast(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bydata);
                            }
                            if (CamryCan.this.mLogoType == 125 || CamryCan.this.mLogoType == 124) {
                                Log.i(CamryCan.TAG, "OnHandleCanAirCmd_Crown_old: brefreshUIaaaa" + z);
                                if (z) {
                                    EventUtils.sendBroadcast(CamryCan.this.mContext, EventUtils.SHOW_CAR_AIR_EVT, bydata);
                                    Log.i(CamryCan.TAG, "OnHandleCanAirCmd_Crown_old: brefreshUI");
                                }
                            }
                        }

                        public void OnRefreshCanAirTempInfo(int iLeft, int iRight) {
                            String string;
                            String string2;
                            String string3;
                            String string4 = "--";
                            if (CamryCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iLeft == 0) {
                                    string3 = CamryCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iLeft == 31) {
                                    string3 = CamryCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iLeft < 1 || iLeft > 254) {
                                    string3 = "";
                                } else {
                                    string3 = ((CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 17 || CamryCan.this.mAirSupplierID == 18) && iLeft >= 33 && iLeft <= 38) ? (((double) (iLeft - 3)) * 0.5d) + "°C" : ((((double) (iLeft - 1)) * 0.5d) + 18.0d) + "°C";
                                }
                                string = EventUtils.LoadTempText(CamryCan.this.mContext, string3, CamryCan.this.mbTmpUnitC);
                            } else if (iLeft == 0) {
                                string = CamryCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft != 255) {
                                if (CamryCan.this.mAirSupplierID != 1 && CamryCan.this.mAirSupplierID != 17 && CamryCan.this.mAirSupplierID != 18) {
                                    string = iLeft + "°F";
                                } else if (iLeft >= 1 && iLeft <= 29) {
                                    string = (iLeft + 64) + "°F";
                                } else if (iLeft < 33 || iLeft > 38) {
                                    string = iLeft == 31 ? CamryCan.this.mContext.getString(R.string.lbl_hi) : "--";
                                } else {
                                    string = (iLeft + 26) + "°F";
                                }
                            } else {
                                string = CamryCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!CamryCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            CamryCan.this.mCarAirState.m_byLeftTemp = string;
                            if (CamryCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRight == 0) {
                                    string2 = CamryCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRight == 31) {
                                    string2 = CamryCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iRight < 1 || iRight > 254) {
                                    string2 = "";
                                } else {
                                    string2 = ((CamryCan.this.mAirSupplierID == 1 || CamryCan.this.mAirSupplierID == 17 || CamryCan.this.mAirSupplierID == 18) && iRight >= 33 && iRight <= 38) ? (((double) (iRight - 3)) * 0.5d) + "°C" : ((((double) (iRight - 1)) * 0.5d) + 18.0d) + "°C";
                                }
                                string4 = EventUtils.LoadTempText(CamryCan.this.mContext, string2, CamryCan.this.mbTmpUnitC);
                            } else if (iRight == 0) {
                                string4 = CamryCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRight != 255) {
                                if (CamryCan.this.mAirSupplierID != 1 && CamryCan.this.mAirSupplierID != 17 && CamryCan.this.mAirSupplierID != 18) {
                                    string4 = iRight + "°F";
                                } else if (iRight >= 1 && iRight <= 29) {
                                    string4 = (iRight + 64) + "°F";
                                } else if (iRight >= 33 && iRight <= 38) {
                                    string4 = (iRight + 26) + "°F";
                                } else if (iRight == 31) {
                                    string4 = CamryCan.this.mContext.getString(R.string.lbl_hi);
                                }
                            } else {
                                string4 = CamryCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!CamryCan.this.mCarAirState.bAirOn) {
                                string4 = "";
                            }
                            CamryCan.this.mCarAirState.m_byRighTemp = string4;
                        }

                        public void OnRefreshCanAirTempRX5Info(int iLeft, int iRight) {
                            String string;
                            String string2;
                            String string3;
                            String string4 = "--";
                            if (CamryCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iLeft == 0) {
                                    string3 = CamryCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iLeft == 31) {
                                    string3 = CamryCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string3 = (iLeft < 1 || iLeft > 254) ? "" : ((((double) (iLeft - 1)) * 1.0d) + 18.0d) + "°C";
                                }
                                string = EventUtils.LoadTempText(CamryCan.this.mContext, string3, CamryCan.this.mbTmpUnitC);
                            } else if (iLeft == 0) {
                                string = CamryCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft != 255) {
                                if (CamryCan.this.mAirSupplierID != 1 && CamryCan.this.mAirSupplierID != 17 && CamryCan.this.mAirSupplierID != 18) {
                                    string = iLeft + "°F";
                                } else if (iLeft >= 1 && iLeft <= 29) {
                                    string = (iLeft + 64) + "°F";
                                } else if (iLeft < 33 || iLeft > 38) {
                                    string = iLeft == 31 ? CamryCan.this.mContext.getString(R.string.lbl_hi) : "--";
                                } else {
                                    string = (iLeft + 26) + "°F";
                                }
                            } else {
                                string = CamryCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!CamryCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            CamryCan.this.mCarAirState.m_byLeftTemp = string;
                            if (CamryCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRight == 0) {
                                    string2 = CamryCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRight == 31) {
                                    string2 = CamryCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string2 = (iRight < 1 || iRight > 254) ? "" : ((((double) (iRight - 1)) * 1.0d) + 18.0d) + "°C";
                                }
                                string4 = EventUtils.LoadTempText(CamryCan.this.mContext, string2, CamryCan.this.mbTmpUnitC);
                            } else if (iRight == 0) {
                                string4 = CamryCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRight != 255) {
                                if (CamryCan.this.mAirSupplierID != 1 && CamryCan.this.mAirSupplierID != 17 && CamryCan.this.mAirSupplierID != 18) {
                                    string4 = iRight + "°F";
                                } else if (iRight >= 1 && iRight <= 29) {
                                    string4 = (iRight + 64) + "°F";
                                } else if (iRight >= 33 && iRight <= 38) {
                                    string4 = (iRight + 26) + "°F";
                                } else if (iRight == 31) {
                                    string4 = CamryCan.this.mContext.getString(R.string.lbl_hi);
                                }
                            } else {
                                string4 = CamryCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!CamryCan.this.mCarAirState.bAirOn) {
                                string4 = "";
                            }
                            CamryCan.this.mCarAirState.m_byRighTemp = string4;
                        }

                        public void OnRefreshCanAirTempInfo_pjl(int iLeft, int iRight, int iRearLeft) {
                            String string;
                            String string2;
                            String string3;
                            String string4;
                            String string5;
                            String string6;
                            if (CamryCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iLeft == 0) {
                                    string6 = CamryCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iLeft == 31) {
                                    string6 = CamryCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iLeft < 1 || iLeft > 254) {
                                    string6 = "";
                                } else {
                                    string6 = (iLeft < 32 || iLeft > 35) ? ((((double) (iLeft - 1)) * 0.5d) + 18.0d) + "°C" : (((double) iLeft) * 0.5d) + "°C";
                                }
                                string = EventUtils.LoadTempText(CamryCan.this.mContext, string6, CamryCan.this.mbTmpUnitC);
                            } else if (iLeft == 0) {
                                string = CamryCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string = iLeft != 255 ? iLeft + "°F" : CamryCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!CamryCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            CamryCan.this.mCarAirState.m_byLeftTemp = string;
                            if (CamryCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRight == 0) {
                                    string5 = CamryCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRight == 31) {
                                    string5 = CamryCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iRight < 1 || iRight > 254) {
                                    string5 = "";
                                } else {
                                    string5 = (iRight < 32 || iRight > 35) ? ((((double) (iRight - 1)) * 0.5d) + 18.0d) + "°C" : (((double) iRight) * 0.5d) + "°C";
                                }
                                string2 = EventUtils.LoadTempText(CamryCan.this.mContext, string5, CamryCan.this.mbTmpUnitC);
                            } else if (iRight == 0) {
                                string2 = CamryCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = iRight != 255 ? iRight + "°F" : CamryCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!CamryCan.this.mCarAirState.bAirOn) {
                                string2 = "";
                            }
                            CamryCan.this.mCarAirState.m_byRighTemp = string2;
                            if (CamryCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRearLeft == 0) {
                                    string4 = CamryCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRearLeft == 31) {
                                    string4 = CamryCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iRearLeft < 1 || iRearLeft > 254) {
                                    string4 = "";
                                } else {
                                    string4 = (iRearLeft < 33 || iRearLeft > 35) ? ((((double) (iRearLeft - 1)) * 0.5d) + 18.0d) + "°C" : (((double) iRearLeft) * 0.5d) + "°C";
                                }
                                string3 = EventUtils.LoadTempText(CamryCan.this.mContext, string4, CamryCan.this.mbTmpUnitC);
                            } else if (iRearLeft == 0) {
                                string3 = CamryCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string3 = iRearLeft != 255 ? iRearLeft + "°F" : CamryCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!CamryCan.this.mCarAirState.bRearAirOn) {
                                string3 = "";
                            }
                            CamryCan.this.mCarAirState.m_byRearLeftTemp = string3;
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            boolean z;
                            Log.i(CamryCan.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(CamryCan.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if ((bydata[3] & 128) > 0) {
                                Log.i(CamryCan.TAG, "TurnLight Right On: ");
                                z = true;
                            } else {
                                Log.i(CamryCan.TAG, "TurnLight Right Off: ");
                                z = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                Log.i(CamryCan.TAG, "TurnLight Left On: ");
                                z = true;
                            } else {
                                Log.i(CamryCan.TAG, "TurnLight Left Off: ");
                            }
                            if (CamryCan.this.mAirSupplierID == 18 || CamryCan.this.mAirSupplierID == 1) {
                                if (z) {
                                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                                    CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                                CamryCan.this.mHandler.removeMessages(CamryCan.WHAT_DELAY_TURN_LIGHT_INFO_EVT);
                                CamryCan.this.mHandler.sendEmptyMessageDelayed(CamryCan.WHAT_DELAY_TURN_LIGHT_INFO_EVT, 2500L);
                                return;
                            }
                            Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            CamryCan camryCan = CamryCan.this;
                            stBasicInfo stbasicinfo = CamryCan.m_stBasicInfo;
                            int i = (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)) / 16;
                            stbasicinfo.iSpeedVal = i;
                            camryCan.iCarSpeed = i;
                            byte[] bArr = {(byte) CamryCan.this.iCarSpeed, CamryCan.this.byEngineSpeedH, CamryCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            if (bydata.length < 5) {
                                return;
                            }
                            CamryCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            CamryCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) CamryCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarPaJieLuoSpeedInfoCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanCarPaJieLuoSpeedInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            byte[] bArr = {(byte) (bydata[5] & 255), (byte) (bydata[3] & 255), (byte) (bydata[4] & 255)};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd1(byte[] lpCmdData) {
                            if ((CamryCan.this.mAirSupplierID != 1 && CamryCan.this.mAirSupplierID != 18) || CamryCan.this.mCarType != 334) {
                                if (CamryCan.this.mAirSupplierID != 11 || (CamryCan.this.mCarType != 30 && CamryCan.this.mCarType != 31)) {
                                    if (CamryCan.this.mCarType == 103 || CamryCan.this.mCarType == 104) {
                                        CamryCan camryCan = CamryCan.this;
                                        stBasicInfo stbasicinfo = CamryCan.m_stBasicInfo;
                                        int i = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                                        stbasicinfo.iSpeedVal = i;
                                        camryCan.iCarSpeed = i;
                                    } else {
                                        CamryCan camryCan2 = CamryCan.this;
                                        stBasicInfo stbasicinfo2 = CamryCan.m_stBasicInfo;
                                        int i2 = (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)) / 16;
                                        stbasicinfo2.iSpeedVal = i2;
                                        camryCan2.iCarSpeed = i2;
                                    }
                                } else {
                                    CamryCan camryCan3 = CamryCan.this;
                                    stBasicInfo stbasicinfo3 = CamryCan.m_stBasicInfo;
                                    int i3 = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                                    stbasicinfo3.iSpeedVal = i3;
                                    camryCan3.iCarSpeed = i3;
                                }
                            } else {
                                CamryCan camryCan4 = CamryCan.this;
                                stBasicInfo stbasicinfo4 = CamryCan.m_stBasicInfo;
                                int i4 = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                                stbasicinfo4.iSpeedVal = i4;
                                camryCan4.iCarSpeed = i4;
                            }
                            byte[] bArr = {(byte) CamryCan.this.iCarSpeed, CamryCan.this.byEngineSpeedH, CamryCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd1(byte[] bydata) {
                            if (bydata.length < 6) {
                                return;
                            }
                            CamryCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            CamryCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) CamryCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarAirAndBackCarCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanCarAirAndBackCarCmd: " + EventUtils.bytesToHexString(bydata));
                            CamryCan.m_stBasicInfo.i360BackCarYear = (bydata[3] & 2) >> 1;
                            CamryCan.m_stBasicInfo.iAirButton = (bydata[3] & 4) >> 2;
                            CamryCan.m_stBasicInfo.iAirStatus = (bydata[3] & 8) >> 3;
                            CamryCan.m_stBasicInfo.iForcedAirCelsius = (bydata[3] & 16) >> 4;
                            CamryCan.m_stBasicInfo.iLancu08AirBtnAbn = (bydata[3] & 32) >> 5;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleMACanCarEngineSpeedCmd(byte[] bydata) {
                            CamryCan.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                            CamryCan.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            CamryCan.this.iCarSpeed = bydata[5] & 255;
                            byte[] bArr = {(byte) CamryCan.this.iCarSpeed, bydata[3], bydata[4]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTripInfoCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanTripInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[2] < 7) {
                                return;
                            }
                            CamryCan.m_stBasicInfo.m_iAverageSpeed = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            CamryCan.m_stBasicInfo.m_iElapsedTime = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                            CamryCan.m_stBasicInfo.m_iCrusingRange = ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            CamryCan.m_stBasicInfo.m_byUnitType = bydata[9];
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            Intent intent = new Intent(EventUtils.MCU_CAR_CAN_CURTRIP_PAJERO_INFO);
                            intent.putExtra(EventUtils.CAR_CAN_CUSFUEL_PAJERO_DATA, bydata);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            Intent intent2 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_KEY_FUEL_INFO");
                            intent2.putExtra("AverageSpeed", CamryCan.m_stBasicInfo.m_iAverageSpeed);
                            intent2.putExtra("CrusingRange", CamryCan.m_stBasicInfo.m_iCrusingRange);
                            intent2.putExtra("byUnitType", CamryCan.m_stBasicInfo.m_byUnitType);
                            CamryCan.this.mContext.sendBroadcast(intent2);
                        }

                        public void OnHandleCanCurrentTripInfoCmd(byte[] bydata) {
                            CamryCan.m_stBasicInfo.m_byInstantFuelUnit = bydata[3];
                            CamryCan.m_stBasicInfo.m_iMinFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            CamryCan.m_stBasicInfo.m_iInstantfuel = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            Intent intent = new Intent(EventUtils.MCU_CAR_CAN_CUSFUEL_PAJERO_INFO);
                            intent.putExtra(EventUtils.CAR_CAN_CUSFUEL_PAJERO_DATA, bydata);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanHistoryTripInfoCmd(byte[] bydata) {
                            CamryCan.m_stBasicInfo.m_byHistoryFuelUnit = bydata[3];
                            CamryCan.m_stBasicInfo.m_iHistoryFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            CamryCan.m_stBasicInfo.m_iHistoryFuelarray[1] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            CamryCan.m_stBasicInfo.m_iHistoryFuelarray[2] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            CamryCan.m_stBasicInfo.m_iHistoryFuelarray[3] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            CamryCan.m_stBasicInfo.m_iHistoryFuelarray[4] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            CamryCan.m_stBasicInfo.m_iHistoryFuelarray[5] = (bydata[15] & 255) | ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPastFifteenHistoryTripInfoCmd(byte[] bydata) {
                            CamryCan.m_stBasicInfo.m_byMinFuelUnit = bydata[3];
                            CamryCan.m_stBasicInfo.m_iMinFuelarray[1] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            CamryCan.m_stBasicInfo.m_iMinFuelarray[2] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            CamryCan.m_stBasicInfo.m_iMinFuelarray[3] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            CamryCan.m_stBasicInfo.m_iMinFuelarray[4] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            CamryCan.m_stBasicInfo.m_iMinFuelarray[5] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            CamryCan.m_stBasicInfo.m_iMinFuelarray[6] = ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[15] & 255);
                            CamryCan.m_stBasicInfo.m_iMinFuelarray[7] = ((bydata[16] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[17] & 255);
                            CamryCan.m_stBasicInfo.m_iMinFuelarray[8] = ((bydata[18] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[19] & 255);
                            CamryCan.m_stBasicInfo.m_iMinFuelarray[9] = ((bydata[20] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[21] & 255);
                            CamryCan.m_stBasicInfo.m_iMinFuelarray[10] = ((bydata[22] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[23] & 255);
                            CamryCan.m_stBasicInfo.m_iMinFuelarray[11] = ((bydata[24] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[25] & 255);
                            CamryCan.m_stBasicInfo.m_iMinFuelarray[12] = ((bydata[26] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[27] & 255);
                            CamryCan.m_stBasicInfo.m_iMinFuelarray[13] = ((bydata[28] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[29] & 255);
                            CamryCan.m_stBasicInfo.m_iMinFuelarray[14] = ((bydata[30] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[31] & 255);
                            CamryCan.m_stBasicInfo.m_iMinFuelarray[15] = (bydata[33] & 255) | ((bydata[32] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                CamryCan.m_stBasicInfo.m_bHaveTPMS = 1;
                            } else {
                                CamryCan.m_stBasicInfo.m_bHaveTPMS = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                CamryCan.m_stBasicInfo.m_bTPMSShowStyle = 1;
                            } else {
                                CamryCan.m_stBasicInfo.m_bTPMSShowStyle = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                CamryCan.m_stBasicInfo.m_bSpareHaveTPMS = 1;
                            } else {
                                CamryCan.m_stBasicInfo.m_bSpareHaveTPMS = 0;
                            }
                            CamryCan.m_stBasicInfo.m_byTPMSUnit = 3 & bydata[3];
                            CamryCan.m_stBasicInfo.m_byFLTmpsData = bydata[4] & 255;
                            CamryCan.m_stBasicInfo.m_byFRTmpsData = bydata[5] & 255;
                            CamryCan.m_stBasicInfo.m_byRLTmpsData = bydata[6] & 255;
                            CamryCan.m_stBasicInfo.m_byRRTmpsData = bydata[7] & 255;
                            CamryCan.m_stBasicInfo.m_bySpareTmpsData = bydata[8] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanVehicleControlSetCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                CamryCan.m_stBasicInfo.bDatimeRunninglights = 1;
                            } else {
                                CamryCan.m_stBasicInfo.bDatimeRunninglights = 0;
                            }
                            CamryCan.m_stBasicInfo.byHeadLampsOnSensitivity = (bydata[3] & 112) >> 4;
                            CamryCan.m_stBasicInfo.bySetCarlightofftime = (bydata[3] & 12) >> 2;
                            CamryCan.m_stBasicInfo.byHeadlampsAutotimer = bydata[3] & 3;
                            if ((bydata[4] & 128) > 0) {
                                CamryCan.m_stBasicInfo.bAutoLockbySpeed = 1;
                            } else {
                                CamryCan.m_stBasicInfo.bAutoLockbySpeed = 0;
                            }
                            if ((bydata[4] & 64) > 0) {
                                CamryCan.m_stBasicInfo.bAutoLockbyshiftFromP = 1;
                            } else {
                                CamryCan.m_stBasicInfo.bAutoLockbyshiftFromP = 0;
                            }
                            if ((bydata[4] & 32) > 0) {
                                CamryCan.m_stBasicInfo.bAutoLockbyshiftToP = 1;
                            } else {
                                CamryCan.m_stBasicInfo.bAutoLockbyshiftToP = 0;
                            }
                            if ((bydata[4] & 16) > 0) {
                                CamryCan.m_stBasicInfo.bRemotepressUnlock = 1;
                            } else {
                                CamryCan.m_stBasicInfo.bRemotepressUnlock = 0;
                            }
                            if (CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26) {
                                if ((bydata[4] & 8) > 0) {
                                    CamryCan.m_stBasicInfo.bUnitMeasurement = 1;
                                } else {
                                    CamryCan.m_stBasicInfo.bUnitMeasurement = 0;
                                }
                            }
                            CamryCan.m_stBasicInfo.byLockUnlockFeekBackTone = bydata[4] & 7;
                            if ((bydata[5] & 128) > 0) {
                                CamryCan.m_stBasicInfo.bKeyPressUnlock = 1;
                            } else {
                                CamryCan.m_stBasicInfo.bKeyPressUnlock = 0;
                            }
                            if ((bydata[5] & 64) > 0) {
                                CamryCan.m_stBasicInfo.bDriverDoorUnLock = 1;
                            } else {
                                CamryCan.m_stBasicInfo.bDriverDoorUnLock = 0;
                            }
                            if ((bydata[5] & 32) > 0) {
                                CamryCan.m_stBasicInfo.bZhiNengDoorLock = 1;
                            } else {
                                CamryCan.m_stBasicInfo.bZhiNengDoorLock = 0;
                            }
                            if ((bydata[5] & 16) > 0) {
                                CamryCan.m_stBasicInfo.bZhiNengLockOnKeyRun = 1;
                            } else {
                                CamryCan.m_stBasicInfo.bZhiNengLockOnKeyRun = 0;
                            }
                            if ((bydata[5] & 8) > 0) {
                                CamryCan.m_stBasicInfo.bLockUnlockFeekBackByLights = 1;
                            } else {
                                CamryCan.m_stBasicInfo.bLockUnlockFeekBackByLights = 0;
                            }
                            if (CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26) {
                                CamryCan.m_stBasicInfo.iRearDoorAdjustment = bydata[5] & 7;
                            }
                            if ((bydata[6] & 128) > 0) {
                                CamryCan.m_stBasicInfo.bAcAutoShift = 1;
                            } else {
                                CamryCan.m_stBasicInfo.bAcAutoShift = 0;
                            }
                            if ((bydata[6] & 64) > 0) {
                                CamryCan.m_stBasicInfo.bIntOutAUTOshift = 1;
                            } else {
                                CamryCan.m_stBasicInfo.bIntOutAUTOshift = 0;
                            }
                            CamryCan.m_stBasicInfo.byAutoRelockTimer = bydata[6] & 3;
                            if ((CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26) && ((CamryCan.this.mLogoType == 136 || CamryCan.this.mLogoType == 138 || CamryCan.this.mLogoType == 137 || CamryCan.this.mLogoType == 277) && bydata.length > 7)) {
                                CamryCan.m_stBasicInfo.bAutomaticDoorUnlock = bydata[7] & 3;
                                CamryCan.m_stBasicInfo.bAutomaticDoorLock = (bydata[7] & 12) >> 2;
                            }
                            if (CamryCan.this.mCarType == 182 || CamryCan.this.mCarType == 183) {
                                CamryCan.m_stBasicInfo.iAfterCameraGuideLine = (bydata[7] & 192) >> 6;
                            }
                            if (CamryCan.this.mAirSupplierID == 25 && bydata.length > 9) {
                                CamryCan.m_stBasicInfo.bWirelessLockWhenDoorOpened = (bydata[7] & 4) > 0;
                                CamryCan.m_stBasicInfo.bUnitMeasurement = (bydata[7] >> 3) & 3;
                                CamryCan.m_stBasicInfo.bDriversSeatEasyExit = (bydata[8] >> 3) & 3;
                                CamryCan.m_stBasicInfo.bExteriorLightsAutooffTimer = (bydata[8] >> 5) & 3;
                            }
                            if ((CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26) && bydata.length > 9) {
                                CamryCan.m_stBasicInfo.bSmallScreenColorSetting = (bydata[6] >> 4) & 3;
                                CamryCan.m_stBasicInfo.bConvenienceServices = (bydata[7] >> 5) & 3;
                                CamryCan.m_stBasicInfo.bWirelessLockWhenDoorOpened = (bydata[7] & 16) > 0;
                                CamryCan.m_stBasicInfo.bAutoDoorUnlock = (bydata[7] >> 2) & 3;
                                CamryCan.m_stBasicInfo.bAutoDoorLock = bydata[7] & 3;
                                CamryCan.m_stBasicInfo.bSmallScreenFuelConsumptionUnit = (bydata[8] >> 6) & 3;
                                CamryCan.m_stBasicInfo.bDriversSeatEasyExit = 3 & (bydata[8] >> 4);
                                CamryCan.m_stBasicInfo.bLanguage = bydata[8] & 15;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanHybridIndicateCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanHybridIndicateCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                CamryCan.m_stBasicInfo.bHyBridOn = true;
                            } else {
                                CamryCan.m_stBasicInfo.bHyBridOn = false;
                            }
                            CamryCan.m_stBasicInfo.byFunbattery = (byte) (bydata[3] & 15);
                            if ((bydata[4] & 1) > 0) {
                                CamryCan.m_stBasicInfo.bDevicebattery = true;
                            } else {
                                CamryCan.m_stBasicInfo.bDevicebattery = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                CamryCan.m_stBasicInfo.bDevicewheel = true;
                            } else {
                                CamryCan.m_stBasicInfo.bDevicewheel = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                CamryCan.m_stBasicInfo.bEnginemotor = true;
                            } else {
                                CamryCan.m_stBasicInfo.bEnginemotor = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                CamryCan.m_stBasicInfo.bEnginewheels = true;
                            } else {
                                CamryCan.m_stBasicInfo.bEnginewheels = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                CamryCan.m_stBasicInfo.bBatterymotor = true;
                            } else {
                                CamryCan.m_stBasicInfo.bBatterymotor = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                CamryCan.m_stBasicInfo.bWheelmotor = true;
                            } else {
                                CamryCan.m_stBasicInfo.bWheelmotor = false;
                            }
                            Log.i(CamryCan.TAG, "bEnginewheels: " + CamryCan.m_stBasicInfo.bEnginewheels);
                            Log.i(CamryCan.TAG, "bEnginemotor: " + CamryCan.m_stBasicInfo.bEnginemotor);
                            Log.i(CamryCan.TAG, "bDevicewheel: " + CamryCan.m_stBasicInfo.bDevicewheel);
                            Log.i(CamryCan.TAG, "bDevicebattery: " + CamryCan.m_stBasicInfo.bDevicebattery);
                            Log.i(CamryCan.TAG, "byFunbattery: " + ((int) CamryCan.m_stBasicInfo.byFunbattery));
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                            if (CamryCan.this.mCarType == 164 || CamryCan.this.mCarType == 165 || CamryCan.this.mCarType == 285 || CamryCan.this.mCarType == 269 || CamryCan.this.mCarType == 272) {
                                return;
                            }
                            Log.i(CamryCan.TAG, "OnHandleCanPwrAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            CamryCan.m_stBasicInfo.iFADVol = (bydata[3] & 240) >> 4;
                            CamryCan.m_stBasicInfo.iBALVol = bydata[3] & 15;
                            CamryCan.m_stBasicInfo.iBassVol = (bydata[4] & 240) >> 4;
                            CamryCan.m_stBasicInfo.iTrebleVol = bydata[4] & 15;
                            CamryCan.m_stBasicInfo.iMiddleVol = (bydata[5] & 240) >> 4;
                            CamryCan.m_stBasicInfo.byASLVal = bydata[5] & 15;
                            Log.i(CamryCan.TAG, "byASLVal: " + CamryCan.m_stBasicInfo.byASLVal);
                            Log.i(CamryCan.TAG, "bydata[6]: " + ((int) bydata[6]));
                            CamryCan.m_stBasicInfo.iMainVol = bydata[6];
                            if (CamryCan.this.mAirSupplierID != 25) {
                                if (CamryCan.this.mAirSupplierID == 11 && CamryCan.this.mCarType == 350) {
                                    CamryCan.m_stBasicInfo.byLoopbacksoundVal = bydata[7] & 1;
                                    CamryCan.m_stBasicInfo.bDSP_SLR = ((bydata[7] >> 2) & 1) == 1;
                                    CamryCan.m_stBasicInfo.bDriverSeat_SLR = ((bydata[7] >> 3) & 1) == 1;
                                    CamryCan.m_stBasicInfo.bSpacious_SLR = ((bydata[7] >> 4) & 1) == 1;
                                    CamryCan.m_stBasicInfo.bTalk_SLR = ((bydata[7] >> 5) & 1) == 1;
                                } else {
                                    CamryCan.m_stBasicInfo.byLoopbacksoundVal = bydata[7];
                                    CamryCan.m_stBasicInfo.pselState = (bydata[7] >> 4) & 3;
                                }
                            } else {
                                CamryCan.m_stBasicInfo.byLoopbacksoundVal = (bydata[7] >> 2) & 1;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            if (CamryCan.this.mCarType == 231 || CamryCan.this.mCarType == 246 || CamryCan.this.mLogoType == 214 || CamryCan.this.mLogoType == 253) {
                                int i = bydata[6] & 255;
                                Intent intent = new Intent(EventUtils.CAR_MAIN_VOL_EVT);
                                intent.putExtra(EventUtils.CAR_MAIN_VOL_EVT_TRA, i);
                                CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanPwrAMPSysInfoCmd(byte[] bydata) {
                            if (CamryCan.this.mCarType == 164 || CamryCan.this.mCarType == 165 || CamryCan.this.mCarType == 285 || CamryCan.this.mCarType == 269 || CamryCan.this.mCarType == 272) {
                                return;
                            }
                            if ((bydata[3] & 1) > 0) {
                                CamryCan.m_stBasicInfo.byOriginalAMPNode = 1;
                            } else {
                                CamryCan.m_stBasicInfo.byOriginalAMPNode = 0;
                            }
                            if ((bydata[3] & 2) > 0) {
                                CamryCan.m_stBasicInfo.byBackseatNode = 1;
                            } else {
                                CamryCan.m_stBasicInfo.byBackseatNode = 0;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CamryCan.m_stBasicInfo.byAMPPwrOnoff = 1;
                            } else {
                                CamryCan.m_stBasicInfo.byAMPPwrOnoff = 0;
                            }
                            if ((bydata[3] & 128) > 0) {
                                CamryCan.m_stBasicInfo.byMuteOn = 1;
                            } else {
                                CamryCan.m_stBasicInfo.byMuteOn = 0;
                            }
                            if (CamryCan.this.mLogoType == 193 || CamryCan.this.mLogoType == 192) {
                                try {
                                    if (CamryCan.mApp.getEvtService() != null && !CamryCan.mApp.getEvtService().IsBackCarConneted()) {
                                        if ((bydata[3] & 8) > 0) {
                                            if (!CamryCan.this.bTacoma360Enable) {
                                                CamryCan.this.bTacoma360Enable = true;
                                                EventUtils.startActivityIfNotRuning(CamryCan.this.getContext(), "com.szchoiceway.navigation", EventUtils.CAM_MODE_CLASS_NAME);
                                            }
                                        } else if (CamryCan.this.bTacoma360Enable) {
                                            CamryCan.this.bTacoma360Enable = false;
                                            EventUtils.sendVoiceCtrlEvt(CamryCan.mApp.getApplicationContext(), "关闭车外监控", 0.0f);
                                        }
                                    }
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                            if (CamryCan.this.mCustomerType == 53) {
                                boolean recordBoolean = CamryCan.this.mProvider.getRecordBoolean("Sys_360_Set", false);
                                try {
                                    if (CamryCan.mApp.getEvtService() != null && !CamryCan.mApp.getEvtService().IsBackCarConneted() && recordBoolean) {
                                        if ((bydata[3] & 16) > 0) {
                                            if (!CamryCan.this.bTacoma360Enable) {
                                                CamryCan.this.bTacoma360Enable = true;
                                                EventUtils.startActivityIfNotRuning(CamryCan.this.getContext(), "com.szchoiceway.navigation", EventUtils.CAM_MODE_CLASS_NAME);
                                            }
                                        } else if (CamryCan.this.bTacoma360Enable) {
                                            CamryCan.this.bTacoma360Enable = false;
                                            EventUtils.sendVoiceCtrlEvt(CamryCan.mApp.getApplicationContext(), "关闭车外监控", 0.0f);
                                        }
                                    }
                                } catch (RemoteException e2) {
                                    throw new RuntimeException(e2);
                                }
                            }
                            if ((bydata[3] & 8) > 0) {
                                CamryCan.m_stBasicInfo.byCarFullSwitch = 1;
                            } else {
                                CamryCan.m_stBasicInfo.byCarFullSwitch = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                CamryCan.m_stBasicInfo.byCarFullCamaraNode = 1;
                            } else {
                                CamryCan.m_stBasicInfo.byCarFullCamaraNode = 0;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            if (CamryCan.mApp == null || CamryCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                CamryCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanSeatHotCmd(byte[] bydata) {
                            if (CamryCan.this.mCarType == 80 || CamryCan.this.mCarType == 81) {
                                CamryCan.this.mCarAirState.bLeftSeatHotLevel = bydata[3] & 7;
                                if ((bydata[3] & 8) > 0) {
                                    CamryCan.this.mCarAirState.byLeftSeatHotAuto = true;
                                } else {
                                    CamryCan.this.mCarAirState.byLeftSeatHotAuto = false;
                                }
                                CamryCan.this.mCarAirState.byLeftColdLevel = (bydata[3] >> 4) & 7;
                                if ((bydata[3] & 128) > 0) {
                                    CamryCan.this.mCarAirState.byLeftSeatColdAuto = true;
                                } else {
                                    CamryCan.this.mCarAirState.byLeftSeatColdAuto = false;
                                }
                                CamryCan.this.mCarAirState.bRightSeatHotLevel = bydata[4] & 7;
                                if ((bydata[4] & 8) > 0) {
                                    CamryCan.this.mCarAirState.byRightSeatHotAuto = true;
                                } else {
                                    CamryCan.this.mCarAirState.byRightSeatHotAuto = false;
                                }
                                CamryCan.this.mCarAirState.byRightColdLevel = 7 & (bydata[4] >> 4);
                                if ((bydata[4] & 128) > 0) {
                                    CamryCan.this.mCarAirState.byRightSeatColdAuto = true;
                                } else {
                                    CamryCan.this.mCarAirState.byRightSeatColdAuto = false;
                                }
                            } else {
                                CamryCan.this.mCarAirState.bLeftSeatHotLevel = bydata[3] & 15;
                                CamryCan.this.mCarAirState.byLeftColdLevel = (bydata[3] >> 4) & 15;
                                CamryCan.this.mCarAirState.bRightSeatHotLevel = bydata[4] & 15;
                                CamryCan.this.mCarAirState.byRightColdLevel = (bydata[4] >> 4) & 15;
                                if (bydata.length >= 7) {
                                    CamryCan.this.mCarAirState.byLeftColdLevel = bydata[5];
                                    CamryCan.this.mCarAirState.byRightColdLevel = bydata[6];
                                }
                            }
                            if (CamryCan.this.mCustomerType == 4 && CamryCan.this.mProvider != null) {
                                CamryCan.this.mProvider.updateRecord(SysProviderOpt.SYS_LEFT_SET_HOT_KEY, CamryCan.this.mCarAirState.bLeftSeatHotLevel + "");
                                CamryCan.this.mProvider.updateRecord(SysProviderOpt.SYS_RIGHT_SET_HOT_KEY, CamryCan.this.mCarAirState.bRightSeatHotLevel + "");
                            }
                            CamryCan.this.mHandler.sendEmptyMessage(4096);
                            Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                            intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, CamryCan.this.mCarAirState);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanRWRX5VehicleControlSetCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                CamryCan.m_stBasicInfo.bFollowGohome = true;
                            } else {
                                CamryCan.m_stBasicInfo.bFollowGohome = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CamryCan.m_stBasicInfo.bSearchCarIndi = true;
                            } else {
                                CamryCan.m_stBasicInfo.bSearchCarIndi = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                CamryCan.m_stBasicInfo.bRemoteUnlockMode = true;
                            } else {
                                CamryCan.m_stBasicInfo.bRemoteUnlockMode = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                CamryCan.m_stBasicInfo.bSmartUnlockNear = true;
                            } else {
                                CamryCan.m_stBasicInfo.bSmartUnlockNear = false;
                            }
                            if (bydata.length >= 7) {
                                if ((bydata[5] & 128) > 0) {
                                    CamryCan.m_stBasicInfo.bEconomicdriving = true;
                                } else {
                                    CamryCan.m_stBasicInfo.bEconomicdriving = false;
                                }
                                if ((bydata[6] & 128) > 0) {
                                    CamryCan.m_stBasicInfo.bSystemtone = true;
                                } else {
                                    CamryCan.m_stBasicInfo.bSystemtone = false;
                                }
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCan408CarStatusCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                CamryCan.m_stBasicInfo.bAutomatic_wiper_after_backing_out = true;
                            } else {
                                CamryCan.m_stBasicInfo.bAutomatic_wiper_after_backing_out = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                CamryCan.m_stBasicInfo.bBackRadarSwitchOn = true;
                            } else {
                                CamryCan.m_stBasicInfo.bBackRadarSwitchOn = false;
                            }
                            CamryCan.m_stBasicInfo.byMoodlightingValue = (byte) (((bydata[4] & 255) >> 5) & 7);
                            CamryCan.m_stBasicInfo.byIgohomelightingValue = (byte) (((bydata[5] & 255) >> 6) & 3);
                            Log.i(CamryCan.TAG, "m_stBasicInfo.byIgohomelightingValue: " + ((int) CamryCan.m_stBasicInfo.byIgohomelightingValue));
                            CamryCan.m_stBasicInfo.byWelcomelightingValue = (byte) (((bydata[5] & 255) >> 4) & 3);
                            if ((bydata[5] & 8) > 0) {
                                CamryCan.m_stBasicInfo.bDaytimerunninglights = true;
                            } else {
                                CamryCan.m_stBasicInfo.bDaytimerunninglights = false;
                            }
                            CamryCan.m_stBasicInfo.bySndSetType = (byte) (((bydata[5] & 255) >> 1) & 3);
                            Log.i(CamryCan.TAG, "m_stBasicInfo.bySndSetType: " + ((int) CamryCan.m_stBasicInfo.bySndSetType));
                            if ((bydata[6] & 128) > 0) {
                                CamryCan.m_stBasicInfo.bBlindSpotDetection = true;
                            } else {
                                CamryCan.m_stBasicInfo.bBlindSpotDetection = false;
                            }
                            if ((bydata[6] & 64) > 0) {
                                CamryCan.m_stBasicInfo.bEngineFunOn = true;
                            } else {
                                CamryCan.m_stBasicInfo.bEngineFunOn = false;
                            }
                            if ((bydata[6] & 32) > 0) {
                                CamryCan.m_stBasicInfo.bWelcomeFunOn = true;
                            } else {
                                CamryCan.m_stBasicInfo.bWelcomeFunOn = false;
                            }
                            if ((bydata[6] & 8) > 0) {
                                CamryCan.m_stBasicInfo.bCarDoorOpen = true;
                            } else {
                                CamryCan.m_stBasicInfo.bCarDoorOpen = false;
                            }
                            CamryCan.m_stBasicInfo.byLanSet = (byte) ((bydata[6] >> 0) & 15);
                            CamryCan.m_stBasicInfo.byFuelUnitSet = (byte) (((bydata[7] & 255) >> 6) & 3);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanRearAirInfoCmd(byte[] bydata) {
                            String string;
                            Log.i(CamryCan.TAG, "OnHandleCanRearAirInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            CamryCan.mCarAirStruct.m_byRearLeftTemp = bydata[3] & 255;
                            CamryCan.mCarAirStruct.m_byRearRighTemp = bydata[4] & 255;
                            int i = CamryCan.mCarAirStruct.m_byRearLeftTemp;
                            String string2 = "";
                            if (i == 0) {
                                string = CamryCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (i == 31) {
                                string = CamryCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (CamryCan.mCarAirStruct.m_byRearLeftTemp < 1 || CamryCan.mCarAirStruct.m_byRearLeftTemp > 254) ? "" : ((((double) (CamryCan.mCarAirStruct.m_byRearLeftTemp - 1)) * 0.5d) + 18.0d) + "°C";
                            }
                            CamryCan.this.mCarAirState.m_byRearLeftTemp = string;
                            if (CamryCan.mCarAirStruct.m_byRearLeftTemp != 0 && CamryCan.mCarAirStruct.m_byRearLeftTemp != 255) {
                                if (CamryCan.mCarAirStruct.m_byRearLeftTemp == 16) {
                                    string2 = CamryCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (CamryCan.mCarAirStruct.m_byRearLeftTemp == 80) {
                                    string2 = CamryCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    int i2 = CamryCan.mCarAirStruct.m_byRearLeftTemp * 5;
                                    string2 = Integer.toString(i2 / 10) + "." + Integer.toString(i2 % 10) + "°C";
                                }
                            }
                            CamryCan.this.mCarAirState.m_byRearLeftTemp = string2;
                            CamryCan.this.mCarAirState.byRearFunStrength = bydata[5] & 15;
                            int i3 = ((bydata[5] & 240) >> 4) & 255;
                            if (i3 == 0) {
                                CamryCan.this.mCarAirState.bRearFunDirectLevel = false;
                                CamryCan.this.mCarAirState.bRearFunDirectFoot = false;
                            } else if (i3 == 1) {
                                CamryCan.this.mCarAirState.bRearFunDirectLevel = true;
                                CamryCan.this.mCarAirState.bRearFunDirectFoot = false;
                            } else if (i3 == 2) {
                                CamryCan.this.mCarAirState.bRearFunDirectLevel = true;
                                CamryCan.this.mCarAirState.bRearFunDirectFoot = true;
                            } else if (i3 != 3) {
                                CamryCan.this.mCarAirState.bRearFunDirectLevel = false;
                                CamryCan.this.mCarAirState.bRearFunDirectFoot = false;
                            } else {
                                CamryCan.this.mCarAirState.bRearFunDirectLevel = false;
                                CamryCan.this.mCarAirState.bRearFunDirectFoot = true;
                            }
                            if ((bydata[7] & 1) > 0) {
                                CamryCan.this.mCarAirState.bRearAutoOn = true;
                            } else {
                                CamryCan.this.mCarAirState.bRearAutoOn = false;
                            }
                            if (CamryCan.this.mCarAirState.byRearFunStrength > 0) {
                                CamryCan.this.mCarAirState.bRearAirOn = true;
                            } else {
                                CamryCan.this.mCarAirState.bRearAirOn = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                CamryCan.this.mCarAirState.bRearDualOn = true;
                            } else {
                                CamryCan.this.mCarAirState.bRearDualOn = false;
                            }
                            CamryCan.this.mHandler.sendEmptyMessage(CamryCan.WHAT_REAR_AIR_DATA);
                            Log.i(CamryCan.TAG, "m_byRearLeftTemp: " + CamryCan.this.mCarAirState.m_byRearLeftTemp);
                        }

                        public void OnHandleCanCrownCarbodyInforCmd(byte[] bydata) {
                            String str;
                            Log.i(CamryCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                            if (CamryCan.this.mLogoType == 335 && bydata[3] == 1) {
                                if ((bydata[8] & 32) > 0) {
                                    Log.i(CamryCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                    CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                } else {
                                    Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                    CamryCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                }
                            }
                            if (CamryCan.this.mCarType != 1700 && CamryCan.this.mCarType != 1710 && (((CamryCan.this.mCarType != 42 && CamryCan.this.mCarType != 43) || (CamryCan.this.mSpecialEdition && CamryCan.this.mCustomerType == 2 && (CamryCan.this.mLogoType == 136 || CamryCan.this.mLogoType == 138 || CamryCan.this.mLogoType == 137))) && CamryCan.this.mCarType != 235 && CamryCan.this.mCarType != 236 && CamryCan.this.mCarType != 100 && CamryCan.this.mCarType != 99 && ((CamryCan.this.mAirSupplierID == 12 || CamryCan.this.mAirSupplierID == 26 || CamryCan.this.mCarType != 277) && CamryCan.this.mCarType != 333 && CamryCan.this.mCarType != 339 && CamryCan.this.mCarType != 350))) {
                                if (CamryCan.this.mAirSupplierID == 4 && Build.VERSION.SDK_INT >= 25 && (CamryCan.this.mCarType == 73 || CamryCan.this.mCarType == 74 || CamryCan.this.mCarType == 75)) {
                                    CamryCan.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                                    CamryCan.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                                    CamryCan.this.iCarSpeed = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                                    byte[] bArr = {(byte) CamryCan.this.iCarSpeed, CamryCan.this.byEngineSpeedH, CamryCan.this.byEngineSpeedL};
                                    Intent intent3 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                    intent3.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                                    CamryCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                    return;
                                }
                                byte b = bydata[3];
                                if (b == 1) {
                                    Intent intent4 = new Intent(EventUtils.CAR_LIGHT_STATE);
                                    if ((bydata[8] & 32) > 0) {
                                        Log.i(CamryCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                                        Intent intent5 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                        intent5.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                        CamryCan.this.mContext.sendBroadcastAsUser(intent5, UserHandle.ALL);
                                        intent4.putExtra(EventUtils.CAR_LIGHT_STATE_RIGHT, true);
                                    } else {
                                        Intent intent6 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                        intent6.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                        CamryCan.this.mContext.sendBroadcastAsUser(intent6, UserHandle.ALL);
                                        intent4.putExtra(EventUtils.CAR_LIGHT_STATE_RIGHT, false);
                                    }
                                    if ((bydata[8] & 16) > 0) {
                                        intent4.putExtra(EventUtils.CAR_LIGHT_STATE_LEFT, true);
                                    } else {
                                        intent4.putExtra(EventUtils.CAR_LIGHT_STATE_LEFT, false);
                                    }
                                    if (CamryCan.this.mCarType == 127 || CamryCan.this.mCarType == 126) {
                                        CamryCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                                        return;
                                    }
                                    return;
                                }
                                if (b == 2) {
                                    Log.i(CamryCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                                    CamryCan camryCan = CamryCan.this;
                                    stBasicInfo stbasicinfo = CamryCan.m_stBasicInfo;
                                    int i = (((bydata[15] & 255) * 256) + (bydata[16] & 255)) / 100;
                                    stbasicinfo.iSpeedVal = i;
                                    camryCan.iCarSpeed = i;
                                    byte[] bArr2 = {(byte) CamryCan.this.iCarSpeed, CamryCan.this.byEngineSpeedH, CamryCan.this.byEngineSpeedL};
                                    Intent intent7 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                    intent7.putExtra("EventUtils.CAR_CAN_DATA", bArr2);
                                    CamryCan.this.mContext.sendBroadcastAsUser(intent7, UserHandle.ALL);
                                    return;
                                }
                                if (b != 3) {
                                    return;
                                }
                                CamryCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                                CamryCan.this.byEngineSpeedL = (byte) (bydata[5] & 255);
                                byte[] bArr3 = {(byte) CamryCan.this.iCarSpeed, CamryCan.this.byEngineSpeedH, CamryCan.this.byEngineSpeedL};
                                Intent intent8 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent8.putExtra("EventUtils.CAR_CAN_DATA", bArr3);
                                CamryCan.this.mContext.sendBroadcastAsUser(intent8, UserHandle.ALL);
                                int i2 = bydata[10] & 255;
                                if ((bydata[10] & 128) > 0) {
                                    str = ((i2 - 255) - 1) + "°C";
                                } else {
                                    str = i2 + "℃";
                                }
                                if (CamryCan.this.iOutsideTmpBK != i2) {
                                    CamryCan.this.iOutsideTmpBK = i2;
                                    String strLoadTempOutsideText = EventUtils.LoadTempOutsideText(CamryCan.mApp.getApplicationContext(), str, CamryCan.this.mbTmpUnitC);
                                    Intent intent9 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                    intent9.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempOutsideText);
                                    CamryCan.this.mContext.sendBroadcastAsUser(intent9, UserHandle.ALL);
                                    return;
                                }
                                return;
                            }
                            CamryCan.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                            CamryCan.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            CamryCan.this.iCarSpeed = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                            byte[] bArr4 = {(byte) CamryCan.this.iCarSpeed, CamryCan.this.byEngineSpeedH, CamryCan.this.byEngineSpeedL};
                            Intent intent10 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent10.putExtra("EventUtils.CAR_CAN_DATA", bArr4);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent10, UserHandle.ALL);
                        }

                        public void OnHandleMACanCarBTStatusInfoCmd(byte[] bydata) {
                            byte b = bydata[3];
                            if (((b & 4) >> 2) == 1) {
                                Intent intent = new Intent(EventUtils.HBCP_EVT_HSHF_STATUS);
                                intent.putExtra("com.szchoiceway.btsuite.DATA_INT", 3);
                                CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            } else {
                                Intent intent2 = new Intent(EventUtils.HBCP_EVT_HSHF_STATUS);
                                intent2.putExtra("com.szchoiceway.btsuite.DATA_INT", 1);
                                CamryCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                            if (((b & 2) >> 1) == 1) {
                                if (!CamryCan.bBTCALLStatus) {
                                    try {
                                        if (CamryCan.mApp != null && CamryCan.mApp.getEvtService() != null) {
                                            int unused = CamryCan.iValidMode = CamryCan.mApp.getEvtService().getValidMode();
                                        }
                                    } catch (RemoteException e) {
                                        e.printStackTrace();
                                    }
                                }
                                boolean unused2 = CamryCan.bBTCALLStatus = true;
                                EventUtils.startActivityIfNotRuning(CamryCan.this.mContext, "com.szchoiceway.canbus", EventUtils.PORSCHE_CONSOLE_CLASS_NAME);
                            }
                            if ((b & 1) == 1) {
                                if (CamryCan.bBTCALLStatus) {
                                    CamryCan.this.startLastModeActivity(CamryCan.iValidMode);
                                }
                                boolean unused3 = CamryCan.bBTCALLStatus = false;
                            }
                        }

                        public void OnHandleMACanCarPlayInfoCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleMACanCarPlayInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 4) {
                                return;
                            }
                            if (bydata[3] != -1 && bydata[4] != -1) {
                                if (bydata.length > 3) {
                                    CamryCan.this.songTitle = CamryCan.this.mContext.getString(R.string.lb_tracks) + String.format(Locale.CHINA, " %d", Integer.valueOf((bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)));
                                    Log.d(CamryCan.TAG, "songTitle: " + CamryCan.this.songTitle);
                                }
                            } else {
                                if (bydata.length < 6) {
                                    return;
                                }
                                int i = bydata[5] & 255;
                                if (i == 255) {
                                    CamryCan.this.songTitle = "";
                                    CamryCan.this.strOtherInfor = "";
                                } else if (i == 0) {
                                    try {
                                        CamryCan.this.songTitle = "";
                                        CamryCan.this.songTitle = new String(bydata, 6, bydata.length - 7, "utf-8");
                                        Log.d(CamryCan.TAG, "songTitle 0 : " + CamryCan.this.songTitle);
                                    } catch (UnsupportedEncodingException e) {
                                        e.printStackTrace();
                                    }
                                } else if (i == 1) {
                                    try {
                                        CamryCan.this.strOtherInfor = new String(bydata, 6, bydata.length - 7, "utf-8");
                                        Log.d(CamryCan.TAG, "strOtherInfor 1 : " + CamryCan.this.strOtherInfor);
                                    } catch (UnsupportedEncodingException e2) {
                                        e2.printStackTrace();
                                    }
                                } else if (i == 2) {
                                    try {
                                        CamryCan.this.strOtherInfor += new String(bydata, 6, bydata.length - 7, "utf-8");
                                        Log.d(CamryCan.TAG, "strOtherInfor 2 : " + CamryCan.this.strOtherInfor);
                                    } catch (UnsupportedEncodingException e3) {
                                        e3.printStackTrace();
                                    }
                                }
                            }
                            try {
                                if (CamryCan.mApp == null || CamryCan.mApp.getEvtService() == null) {
                                    return;
                                }
                                if (CamryCan.mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue()) {
                                    CamryCan.mApp.getEvtService().setValidModeInfor(CamryCan.this.songTitle, CamryCan.this.strOtherInfor, true);
                                } else {
                                    CamryCan.this.songTitle = "";
                                    CamryCan.this.strOtherInfor = "";
                                }
                            } catch (RemoteException e4) {
                                e4.printStackTrace();
                            }
                        }

                        public void OnHandleCanTantuLanSetCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanTantuLanSetCmd: " + EventUtils.bytesToHexString(bydata));
                            CamryCan.m_stBasicInfo.byLanSet = (byte) (bydata[3] & 255);
                        }

                        public void OnHandleCanBadaoDiscInfo1Cmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanBadaoDiscInfo1Cmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent("badao_disc_info1");
                            intent.putExtra("info1", bydata);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanBadaoDiscInfo2Cmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanBadaoDiscInfo2Cmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent("badao_disc_info2");
                            intent.putExtra("info2", bydata);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanBadaoDiscInfo3Cmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanBadaoDiscInfo3Cmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent("badao_disc_info3");
                            intent.putExtra("info3", bydata);
                            CamryCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanBadaoPanelKeyCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "***OnHandleCanBadaoPanelKeyCmd***: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                int unused = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused2 = CamryCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused3 = CamryCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(CamryCan.TAG, "iCanCar_button == " + CamryCan.iCanCar_button);
                                    int unused4 = CamryCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused5 = CamryCan.receive_can_key_time = 0;
                                if (CamryCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused6 = CamryCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (CamryCan.iCanCar_button <= 255) {
                                        if (CamryCan.iCanCar_button == 1 || CamryCan.iCanCar_button == 2 || CamryCan.iCanCar_button == 3 || CamryCan.iCanCar_button == 5) {
                                            int unused7 = CamryCan.g_byKeyVal = 14;
                                        } else if (CamryCan.iCanCar_button == 4) {
                                            int unused8 = CamryCan.g_byKeyVal = 105;
                                        } else if (CamryCan.iCanCar_button == 6) {
                                            int unused9 = CamryCan.g_byKeyVal = 13;
                                        } else if (CamryCan.iCanCar_button == 16) {
                                            int unused10 = CamryCan.g_byKeyVal = 8;
                                        } else if (CamryCan.iCanCar_button == 17) {
                                            int unused11 = CamryCan.g_byKeyVal = 7;
                                        } else if (CamryCan.iCanCar_button == 18) {
                                            int unused12 = CamryCan.g_byKeyVal = 3;
                                        } else if (CamryCan.iCanCar_button == 19) {
                                            int unused13 = CamryCan.g_byKeyVal = 2;
                                        } else if (CamryCan.iCanCar_button == 20) {
                                            int unused14 = CamryCan.g_byKeyVal = 12;
                                        } else if (CamryCan.iCanCar_button == 21) {
                                            int unused15 = CamryCan.g_byKeyVal = 1;
                                        }
                                        int unused16 = CamryCan.iCanCar_button = 0;
                                    }
                                }
                            }
                            if (CamryCan.iCAN_RECE_BUTTON_FLAG != 0 || CamryCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(CamryCan.TAG, "Can key Num == " + CamryCan.g_byKeyVal);
                            if (CamryCan.mApp != null) {
                                CamryCan.sendBroadcastCanKeyExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", CamryCan.g_byKeyVal);
                            }
                            int unused17 = CamryCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanCarMediaCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanCarMediaCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 3) {
                                return;
                            }
                            int i = bydata[3] & 255;
                            switch (i) {
                                case 0:
                                    CamryCan.this.songTitle = "AM";
                                    if (CamryCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(CamryCan.this.mContext, ChUIUtil.RADIO_PACKAGE_NAME, ChUIUtil.RADIO_CLASS_NAME);
                                        if (CamryCan.mApp != null) {
                                            CamryCan.sendBroadcastCanKeyExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 31);
                                        }
                                    }
                                    break;
                                case 1:
                                    CamryCan.this.songTitle = "FM";
                                    if (CamryCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(CamryCan.this.mContext, ChUIUtil.RADIO_PACKAGE_NAME, ChUIUtil.RADIO_CLASS_NAME);
                                        if (CamryCan.mApp != null) {
                                            CamryCan.sendBroadcastCanKeyExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 30);
                                        }
                                    }
                                    break;
                                case 2:
                                    CamryCan.this.songTitle = "CD";
                                    if (CamryCan.this.m_iPlayOldMode != i && CamryCan.mApp != null) {
                                        CamryCan.sendBroadcastCanKeyExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", EventUtils.CARTYPE_TOYOTA_ALPHA_HI);
                                    }
                                    break;
                                case 3:
                                    CamryCan.this.songTitle = "USB";
                                    if (CamryCan.this.m_iPlayOldMode != i && CamryCan.mApp != null) {
                                        CamryCan.sendBroadcastCanKeyExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 242);
                                    }
                                    break;
                                case 4:
                                    CamryCan.this.songTitle = "A2DP";
                                    if (CamryCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(CamryCan.this.mContext, ChUIUtil.BTMUSIC_MODE_PACKAGE_NAME, ChUIUtil.BTMUSIC_MODE_CLASS_NAME);
                                    }
                                    break;
                                case 5:
                                    CamryCan.this.songTitle = "AUX";
                                    if (CamryCan.this.m_iPlayOldMode != i && CamryCan.mApp != null) {
                                        CamryCan.sendBroadcastCanKeyExtra(CamryCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 105);
                                    }
                                    break;
                                case 6:
                                    CamryCan.this.songTitle = "TV";
                                    if (CamryCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(CamryCan.this.mContext, "com.szchoiceway.navigation", "com.szchoiceway.navigation.TVActivity");
                                    }
                                    break;
                                default:
                                    CamryCan.this.songTitle = "OFF";
                                    break;
                            }
                            CamryCan.this.strOtherInfor = "";
                        }

                        public void OnHandleCanODOMileageInfoCmd(byte[] bydata) {
                            Log.i(CamryCan.TAG, "OnHandleCanODOMileageInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 6) {
                                return;
                            }
                            CamryCan.m_stBasicInfo.iODOMileage = ((bydata[3] & 255) * 65536) + ((bydata[4] & 255) * 256) + (bydata[5] & 255);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        private void onHandleCANPOWERAMPLIFIERSTATECMD(byte[] bydata) {
                            Log.i(CamryCan.TAG, "onHandle_CAN_POWER_AMPLIFIER_STATE_CMD_sanling: " + EventUtils.bytesToHexString(bydata));
                            CamryCan.powerEntity.currentFAD = (bydata[3] & 255) - 11;
                            Log.e(CamryCan.TAG, CamryCan.powerEntity.currentFAD + "------------------");
                            CamryCan.powerEntity.currentBAL = (bydata[4] & 255) - 11;
                            CamryCan.powerEntity.equalizer = bydata[5] & 255;
                            CamryCan.powerEntity.currentBASS = (bydata[6] & 255) - 7;
                            CamryCan.powerEntity.currentTRE = (bydata[7] & 255) - 7;
                            CamryCan.powerEntity.currentMTD = (bydata[8] & 255) - 7;
                            CamryCan.powerEntity.currentPUNCH = (bydata[9] & 255) - 5;
                            CamryCan.powerEntity.vol = bydata[10] & 255;
                            CamryCan.powerEntity.currentSurrondType = bydata[11] & 255;
                            CamryCan.powerEntity.currentListenPosition = bydata[12] & 255;
                            CamryCan.powerEntity.currentPrimidiaHD = bydata[13] & 255;
                            CamryCan.powerEntity.currentSCV = bydata[14] & 255;
                            CamryCan.powerEntity.currentDolbyVolume = bydata[15] & 255;
                            CamryCan.powerEntity.powerState = bydata[16] & 1;
                            CamryCan.this.mContext.sendBroadcastAsUser(new Intent("com.szchoiceway.canbus.test.PowerEntity"), UserHandle.ALL);
                        }
                    };
                    Looper.loop();
                }
            }).start();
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
        if (czData == null || czData.length == 0) {
            return;
        }
        if (this.mCustomerType == 13 && this.mUINumber == 126) {
            SendCmdLstToCanbus(czData, false);
            if ((czData[0] & 255) != 132) {
                return;
            }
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
            mApp.setOutputData(bArr2);
            Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr2));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendCmdLstToCanbus(byte[] czData, boolean mIsWXSP) {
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
        if (mIsWXSP) {
            bArr = new byte[length + 2];
            bArr[0] = 13;
            bArr[1] = 8;
            ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 2, length);
        } else {
            bArr = new byte[length + 1];
            bArr[0] = 48;
            ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, length);
        }
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null || bArr == null) {
                return;
            }
            Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
            mApp.getEvtService().sendCanbusData(bArr);
            mApp.setOutputData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void refreshTacomaDsAirInfor(byte[] bydata) {
        Log.i(TAG, "******refreshTacomaDsAirInfor*****: " + EventUtils.bytesToHexString(bydata));
        Log.e(TAG, "refreshTacomaDsAirInfor: bydata.length = " + bydata.length);
        boolean z = true;
        if (this.mCarYear == 0) {
            if ((bydata[7] & 64) > 0) {
                this.mCarAirState.bRearOn = true;
            } else {
                this.mCarAirState.bRearOn = false;
            }
        } else {
            if ((bydata[3] & 128) > 0) {
                this.mCarAirState.bAirOn = true;
            } else {
                this.mCarAirState.bAirOn = false;
            }
            if ((bydata[3] & 64) > 0) {
                this.mCarAirState.bAcOn = true;
            } else {
                this.mCarAirState.bAcOn = false;
            }
            if ((bydata[3] & 32) > 0) {
                this.mCarAirState.bOutCircleOn = true;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
            if (this.mCarType == 277 && this.mCarYear == 1) {
                this.mCarAirState.bSmallAutoHide = true;
                this.mCarAirState.bDualHide = true;
            }
            if ((bydata[3] & 2) > 0) {
                this.mCarAirState.bAcMax = true;
            } else {
                this.mCarAirState.bAcMax = false;
            }
            if ((bydata[4] & 128) > 0) {
                this.mCarAirState.bFunDirectHead = true;
            } else {
                this.mCarAirState.bFunDirectHead = false;
            }
            if ((bydata[4] & 64) > 0) {
                this.mCarAirState.bFunDirectLevel = true;
            } else {
                this.mCarAirState.bFunDirectLevel = false;
            }
            if ((bydata[4] & 32) > 0) {
                this.mCarAirState.bFunDirectFoot = true;
            } else {
                this.mCarAirState.bFunDirectFoot = false;
            }
            if ((bydata[4] & 16) > 0) {
                this.mCarAirState.bRequestShowAirInfo = true;
            } else {
                this.mCarAirState.bRequestShowAirInfo = false;
            }
            this.mCarAirState.byFunStrength = bydata[4] & 7;
            this.mCarAirState.byMaxFunStrengthStall = 4;
            setCanAirTempInfo(bydata[5] & 255, bydata[6] & 255);
            if ((bydata[7] & 128) > 0) {
                this.mCarAirState.bMaxFrontOn = true;
            } else {
                this.mCarAirState.bMaxFrontOn = false;
            }
            if ((bydata[7] & 64) > 0) {
                this.mCarAirState.bRearOn = true;
            } else {
                this.mCarAirState.bRearOn = false;
            }
            if (Arrays.equals(bydata, mAirDataold)) {
                z = false;
            } else {
                ArrayCopyUtil.arraycopy(bydata, 0, mAirDataold, 0, 11);
            }
            if (z) {
                if (bFirstRecAir) {
                    bFirstRecAir = false;
                } else if (!this.mCarAirState.bSmallAutoOn && AirUIRefreshModel.getInstance().onCarAirChangeShowSiyi(this.mCarAirState, this.mCustomerType, this.mCarType, this.mAirSupplierID, this.mWidthPixels, this.mHeightPixels)) {
                    int delayTimeOut = getDelayTimeOut();
                    Log.i(TAG, "iDelayTime: " + delayTimeOut);
                    if (delayTimeOut != 0) {
                        this.mHandler.sendEmptyMessage(4099);
                    }
                }
            }
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0211  */
    public void setCanAirTempInfo(int iLeft, int iRight) {
        int i;
        int i2;
        String string;
        int i3;
        int i4;
        int i5;
        String string2;
        int i6;
        int i7;
        int i8;
        String string3;
        int i9;
        int i10;
        String string4;
        int i11;
        int i12;
        String string5;
        int i13;
        int i14;
        Log.i(TAG, "setCanAirTempInfo iLeft : " + iLeft + ", iRight = " + iRight);
        if (this.mCarAirState.m_byTempUnit == 0) {
            if ((this.mCustomerType == 4 && ((i14 = this.mLogoType) == 136 || i14 == 137)) || (((i11 = this.mAirSupplierID) == 11 && i11 == 1 && this.mCarType == 277) || (i12 = this.mCarType) == 333 || i12 == 339 || i12 == 350 || (i11 == 11 && i12 == 72))) {
                if (iLeft == 0) {
                    string5 = this.mContext.getString(R.string.lbl_lo);
                } else if (iLeft == 31) {
                    string5 = this.mContext.getString(R.string.lbl_hi);
                } else if (iLeft < 1 || iLeft > 254) {
                    string5 = "";
                } else if (iLeft >= 32 && iLeft <= 35) {
                    string5 = (((double) iLeft) * 0.5d) + "°C";
                } else if (iLeft >= 36 && iLeft <= 37) {
                    string5 = ((((double) iLeft) * 0.5d) - 3.0d) + "°C";
                } else {
                    string5 = ((((double) (iLeft - 1)) * 0.5d) + 18.0d) + "°C";
                }
            } else if (iLeft == 0) {
                string5 = this.mContext.getString(R.string.lbl_lo);
            } else if (iLeft == 31 || iLeft == 255) {
                string5 = this.mContext.getString(R.string.lbl_hi);
            } else if (iLeft < 1 || iLeft > 254) {
                string5 = "";
            } else if ((i11 == 1 || i11 == 18) && i12 == 334) {
                string5 = ((((double) (iLeft - 1)) * 1.0d) + 18.0d) + "°C";
            } else if ((i11 == 1 || i11 == 17 || i11 == 18 || i11 == 25) && iLeft >= 33 && iLeft <= 38) {
                string5 = (((double) (iLeft - 3)) * 0.5d) + "°C";
            } else if ((i11 == 12 || i11 == 26) && (((i13 = this.mLogoType) == 136 || i13 == 138 || i13 == 137 || i13 == 182 || i13 == 183 || i13 == 277) && iLeft >= 32 && iLeft <= 35)) {
                string5 = (((double) iLeft) * 0.5d) + "°C";
            } else if (i11 == 8 && ((i12 == 126 || i12 == 127) && iLeft >= 32 && iLeft <= 35)) {
                string5 = (((double) iLeft) * 0.5d) + "°C";
            } else if (i11 == 14 && iLeft >= 32 && iLeft <= 35) {
                string5 = (((double) iLeft) * 0.5d) + "°C";
            } else if (i11 == 14 && iLeft >= 36 && iLeft <= 37) {
                string5 = ((((double) iLeft) * 0.5d) - 3.0d) + "°C";
            } else {
                string5 = ((((double) (iLeft - 1)) * 0.5d) + 18.0d) + "°C";
            }
            string = EventUtils.LoadTempText(this.mContext, string5, this.mbTmpUnitC);
        } else if ((this.mCustomerType == 4 && ((i3 = this.mLogoType) == 136 || i3 == 137)) || (((i = this.mAirSupplierID) == 11 && i == 1 && this.mCarType == 277) || (i2 = this.mCarType) == 333 || i2 == 339 || i2 == 350 || (i == 11 && i2 == 72))) {
            if (iLeft == 0) {
                string = this.mContext.getString(R.string.lbl_lo);
            } else if (iLeft == 31) {
                string = this.mContext.getString(R.string.lbl_hi);
            } else {
                string = iLeft + "°F";
            }
        } else if (iLeft == 0) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (iLeft == 31 || iLeft == 255) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else if (i != 1 && i != 17 && i != 18 && i != 25) {
            string = iLeft + "°F";
        } else if (iLeft >= 1 && iLeft <= 29) {
            string = (iLeft + 64) + "°F";
        } else if (iLeft >= 33 && iLeft <= 38) {
            string = (iLeft + 26) + "°F";
        } else {
            string = iLeft == 31 ? this.mContext.getString(R.string.lbl_hi) : "--";
        }
        if (this.mAirSupplierID == 26 && this.mLogoType == 277 && this.mCarYear == 1) {
            if (iLeft == 0) {
                string4 = this.mContext.getString(R.string.lbl_lo);
            } else if (iLeft == 255) {
                string4 = this.mContext.getString(R.string.lbl_hi);
            } else {
                string = EventUtils.LoadTempText(this.mContext, (((double) iLeft) * 0.5d) + "°C", this.mbTmpUnitC);
            }
            string = string4;
        }
        if (!this.mCarAirState.bAirOn) {
            string = "";
        }
        this.mCarAirState.m_byLeftTemp = string;
        if (this.mCarAirState.m_byTempUnit == 0) {
            if ((this.mCustomerType == 4 && ((i10 = this.mLogoType) == 136 || i10 == 137)) || (((i7 = this.mAirSupplierID) == 11 && i7 == 1 && this.mCarType == 277) || (i8 = this.mCarType) == 333 || i8 == 339 || i8 == 350 || (i7 == 11 && i8 == 72))) {
                if (iRight == 0) {
                    string3 = this.mContext.getString(R.string.lbl_lo);
                } else if (iRight == 31) {
                    string3 = this.mContext.getString(R.string.lbl_hi);
                } else {
                    if (iRight < 1 || iRight > 254) {
                        string3 = "";
                    } else if (iRight >= 32 && iRight <= 35) {
                        string3 = (((double) iRight) * 0.5d) + "°C";
                    } else if (iRight >= 36 && iRight <= 37) {
                        string3 = ((((double) iRight) * 0.5d) - 3.0d) + "°C";
                    } else {
                        string3 = ((((double) (iRight - 1)) * 0.5d) + 18.0d) + "°C";
                    }
                    Log.i(TAG, "setCanAirTempInfo strRightAirTemp: " + string3);
                }
            } else if (iRight == 0) {
                string3 = this.mContext.getString(R.string.lbl_lo);
            } else if (iRight == 31 || iRight == 255) {
                string3 = this.mContext.getString(R.string.lbl_hi);
            } else if (iRight < 1 || iRight > 254) {
                string3 = "";
            } else if ((i7 == 1 || i7 == 17 || i7 == 18 || i7 == 25) && i8 == 334) {
                string3 = ((((double) (iRight - 1)) * 1.0d) + 18.0d) + "°C";
            } else if ((i7 == 1 || i7 == 17 || i7 == 18) && iRight >= 33 && iRight <= 38) {
                string3 = (((double) (iRight - 3)) * 0.5d) + "°C";
            } else if ((i7 == 12 || i7 == 26) && (((i9 = this.mLogoType) == 136 || i9 == 138 || i9 == 137 || i9 == 182 || i9 == 183 || i9 == 277) && iRight >= 32 && iRight <= 35)) {
                string3 = (((double) iRight) * 0.5d) + "°C";
            } else if (i7 == 8 && ((i8 == 126 || i8 == 127) && iRight >= 32 && iRight <= 35)) {
                string3 = (((double) iRight) * 0.5d) + "°C";
            } else if (i7 == 14 && iRight >= 32 && iRight <= 35) {
                string3 = (((double) iRight) * 0.5d) + "°C";
            } else if (i7 == 14 && iRight >= 36 && iRight <= 37) {
                string3 = ((((double) iRight) * 0.5d) - 3.0d) + "°C";
            } else {
                string3 = ((((double) (iRight - 1)) * 0.5d) + 18.0d) + "°C";
            }
            string2 = EventUtils.LoadTempText(this.mContext, string3, this.mbTmpUnitC);
        } else if ((this.mCustomerType == 4 && ((i6 = this.mLogoType) == 136 || i6 == 137)) || (((i4 = this.mAirSupplierID) == 11 && i4 == 1 && this.mCarType == 277) || (i5 = this.mCarType) == 333 || i5 == 339 || i5 == 350 || (i4 == 11 && i5 == 72))) {
            if (iRight == 0) {
                string2 = this.mContext.getString(R.string.lbl_lo);
            } else if (iRight == 31) {
                string2 = this.mContext.getString(R.string.lbl_hi);
            } else {
                string2 = iRight + "°F";
            }
        } else if (iRight == 0) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (iRight == 31 || iRight == 255) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else if (i4 != 1 && i4 != 17 && i4 != 18 && i4 != 25) {
            string2 = iRight + "°F";
        } else if (iRight >= 1 && iRight <= 29) {
            string2 = (iRight + 64) + "°F";
        } else {
            string2 = (iRight < 33 || iRight > 38) ? "--" : (iRight + 26) + "°F";
        }
        if (this.mAirSupplierID == 26 && this.mLogoType == 277 && this.mCarYear == 1) {
            if (iRight == 0) {
                string2 = this.mContext.getString(R.string.lbl_lo);
            } else if (iRight == 255) {
                string2 = this.mContext.getString(R.string.lbl_hi);
            } else {
                string2 = EventUtils.LoadTempText(this.mContext, (((double) iRight) * 0.5d) + "°C", this.mbTmpUnitC);
            }
        }
        this.mCarAirState.m_byRighTemp = this.mCarAirState.bAirOn ? string2 : "";
        if (this.mAirSupplierID == 12 && this.mLogoType == 136) {
            CarAirState carAirState = this.mCarAirState;
            carAirState.m_byRighTemp = carAirState.m_byLeftTemp;
        }
    }

    public void SetRadarData(byte[] byData) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(HANDLER_RADAR_DATA, byData));
    }

    public void sendSysRTCTimerToCan() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        if (this.mAirSupplierID == 18) {
            byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 6, 0, 0, 0, 0, 0, 0};
            bArr[2] = (byte) (i <= 2000 ? 0 : i - 2000);
            bArr[3] = (byte) (i2 + 1);
            bArr[4] = (byte) i3;
            bArr[5] = (byte) calendar.get(11);
            bArr[6] = (byte) calendar.get(12);
            SendCmdLstToCanbus(bArr);
        }
    }

    public void sendSysRTCTimerToRWRX5Can() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        int i4 = this.mAirSupplierID;
        if (i4 == 1 || i4 == 18) {
            byte[] bArr = {-90, 7, 0, 0, 0, 0, 0, 0, 0};
            bArr[2] = (byte) (i <= 2000 ? 0 : i - 2000);
            bArr[3] = (byte) (i2 + 1);
            bArr[4] = (byte) i3;
            if (DateFormat.is24HourFormat(this.mContext)) {
                bArr[5] = (byte) calendar.get(11);
            } else {
                bArr[5] = (byte) (calendar.get(10) | 128);
            }
            bArr[6] = (byte) calendar.get(12);
            SendCmdLstToCanbus(bArr);
            return;
        }
        byte[] bArr2 = {-58, 5, 0, 0, 0, 0, 0};
        bArr2[2] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr2[3] = (byte) (i2 + 1);
        bArr2[4] = (byte) i3;
        bArr2[5] = (byte) calendar.get(11);
        bArr2[6] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr2);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public static CarAirStruct GetstCarAirStruct() {
        Log.i(TAG, "GetstCarAirStruct.bMaxFrontOn: " + mCarAirStruct.bMaxFrontOn);
        return mCarAirStruct;
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    public void OnRefreshRearCanAirInfo() {
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwRearLeftTemp);
        String str = this.mCarAirState.m_byRearLeftTemp;
        if (tempView != null) {
            tempView.setText(str);
        }
        setAirBtnColor(R.id.btnRearAuto, this.mCarAirState.bRearAutoOn);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        setAirBtnColor(R.id.btnRearDual, this.mCarAirState.bRearDualOn);
        setRearAirFanLevel(this.mCarAirState.byRearFunStrength);
    }

    public void OnRefreshCanAirInfo() {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        SysProviderOpt sysProviderOpt;
        Log.i(TAG, "OnRefreshCanAirInfo" + mCarAirStruct.m_OutSideTemp);
        View view = this.mCarAirView;
        if (view == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.tvOutSideTemp);
        if (this.mShowOutTemp == 1) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (textView != null) {
                textView.setText((this.mCarAirState.m_OutSideTemp / 2) + "℃");
            }
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnCarInnerLoop);
        if (imageButton != null) {
            int i7 = this.mCarType;
            if (i7 == 231 || i7 == 246 || i7 == 243 || i7 == 242) {
                if (this.mCarAirState.bAQSInCircle) {
                    imageButton.setImageLevel(2);
                    setAirBtnColor(R.id.btnCarInnerLoop, true);
                } else {
                    imageButton.setImageLevel(this.mCarAirState.bOutCircleOn ? 1 : 0);
                    setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
                }
            } else {
                imageButton.setImageLevel(this.mCarAirState.bOutCircleOn ? 1 : 0);
                setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
            }
        }
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnFanMid, this.mCarAirState.bFunDirectLevel);
        setAirBtnColor(R.id.btnFanDown, this.mCarAirState.bFunDirectFoot);
        setAirBtnColor(R.id.btnFWndDefrost, this.mCarAirState.bFunDirectHead);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton2 != null) {
            if (imageButton2 instanceof DayNightImageButton) {
                ((DayNightImageButton) imageButton2).onBtnSelect(this.mCarAirState.bAirOn);
            } else {
                imageButton2.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
            }
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        CheckBox checkBox = (CheckBox) this.mCarAirView.findViewById(R.id.chkManIcon);
        if (this.mCarAirState.bFunDirectLevel || this.mCarAirState.bFunDirectHead || this.mCarAirState.bFunDirectFoot) {
            if (checkBox != null) {
                checkBox.setChecked(true);
            }
        } else if (checkBox != null) {
            checkBox.setChecked(false);
        }
        if (this.mCarAirState.bFunDirectHead && this.mCarAirState.bFunDirectFoot) {
            setAirBtnColor(R.id.btnDownUp, true);
        } else {
            setAirBtnColor(R.id.btnDownUp, false);
        }
        if (this.mCarAirState.bFunDirectLevel && this.mCarAirState.bFunDirectFoot) {
            setAirBtnColor(R.id.btnDownMid, true);
        } else {
            setAirBtnColor(R.id.btnDownMid, false);
        }
        int i8 = this.mLogoType;
        if (i8 == 75 || i8 == 214 || i8 == 253 || i8 == 239 || i8 == 255) {
            if (this.mCarAirState.bFunDirectHead || this.mCarAirState.bFunDirectHeadRight) {
                setAirBtnColor(R.id.btnMode, true);
            } else {
                setAirBtnColor(R.id.btnMode, false);
            }
        } else if (this.mCarAirState.bFunDirectLevel || this.mCarAirState.bFunDirectHead || this.mCarAirState.bFunDirectFoot) {
            setAirBtnColor(R.id.btnMode, true);
        } else {
            setAirBtnColor(R.id.btnMode, false);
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
        boolean z4 = z3;
        if (this.bFunRightHeadOld != this.mCarAirState.bFunDirectLevelRight) {
            this.bFunRightHeadOld = this.mCarAirState.bFunDirectLevelRight;
            z4 = true;
        }
        boolean z5 = z4;
        if (this.bFunRightLevelOld != this.mCarAirState.bFunDirectFootRight) {
            this.bFunRightLevelOld = this.mCarAirState.bFunDirectFootRight;
            z5 = true;
        }
        boolean z6 = z5;
        if (this.bFunRightFootOld != this.mCarAirState.bFunDirectHeadRight) {
            this.bFunRightFootOld = this.mCarAirState.bFunDirectHeadRight;
            z6 = true;
        }
        if (z6) {
            setAirWindModeAnimStart(0);
        }
        setAirBtnColor(R.id.btnFanMidSub, this.mCarAirState.bFunDirectLevelRight);
        setAirBtnColor(R.id.btnFanDownSub, this.mCarAirState.bFunDirectFootRight);
        setAirBtnColor(R.id.btnFWndDefrostSub, this.mCarAirState.bFunDirectHeadRight);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        if (this.mCustomerType == 53) {
            setAirBtnColor(R.id.btnSync, this.mCarAirState.bDualOn);
        } else {
            setAirBtnColor(R.id.btnSync, !this.mCarAirState.bDualOn);
        }
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnHuafen, this.mCarAirState.bHuaFenOn);
        Log.i(TAG, "mCarAirState.m_byLeftTemp = " + this.mCarAirState.m_byLeftTemp);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftTemp);
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvRightTemp);
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        TempView tempView3 = (TempView) this.mCarAirView.findViewById(R.id.vwRearLeftTemp);
        TempView tempView4 = (TempView) this.mCarAirView.findViewById(R.id.vwRearRightTemp);
        String str = this.mCarAirState.m_byLeftTemp;
        if (textView2 != null) {
            textView2.setText(str);
        }
        if (tempView != null) {
            tempView.setText(str);
        }
        String str2 = this.mCarAirState.m_byRighTemp;
        if (textView3 != null) {
            textView3.setText(str2);
        }
        if (tempView2 != null) {
            tempView2.setText(str2);
        }
        String str3 = this.mCarAirState.m_byRearLeftTemp;
        if (tempView3 != null) {
            tempView3.setText(str3);
        }
        String str4 = this.mCarAirState.m_byRearRighTemp;
        if (tempView4 != null) {
            tempView4.setText(str4);
        }
        setAirBtnColor(R.id.btnRearAuto, this.mCarAirState.bRearAutoOn);
        ImageButton imageButton3 = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton3 != null) {
            imageButton3.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        setAirFanLevel(this.mCarAirState.byFunStrength);
        setRearAirFanLevel(this.mCarAirState.byRearFunStrength);
        if (this.mCustomerType == 4 && (sysProviderOpt = this.mProvider) != null) {
            this.mCarAirState.bLeftSeatHotLevel = sysProviderOpt.getRecordInteger(SysProviderOpt.SYS_LEFT_SET_HOT_KEY, 0);
            this.mCarAirState.bRightSeatHotLevel = this.mProvider.getRecordInteger(SysProviderOpt.SYS_RIGHT_SET_HOT_KEY, 0);
        }
        if (this.mAirSupplierID == 11 && this.mCarType == 350) {
            ImageButton imageButton4 = (ImageButton) this.mCarAirView.findViewById(R.id.btnLeftSeatHot);
            if (imageButton4 == null) {
                i = 0;
            } else if (this.mCarAirState.byLeftColdLevel > 0) {
                imageButton4.setImageResource(R.drawable.svg_left_cold);
                i = this.mCarAirState.byLeftColdLevel;
            } else {
                imageButton4.setImageResource(R.drawable.svg_left_hot);
                i = this.mCarAirState.bLeftSeatHotLevel;
            }
        } else {
            i = this.mCarAirState.bLeftSeatHotLevel;
        }
        setAirBtnColor(R.id.btnLeftSeatHot, i > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i != 0) {
            if ((i == 1 || i == 2 || i == 3) && textView4 != null) {
                textView4.setText(i + "");
            }
        } else if (textView4 != null) {
            textView4.setText("");
        }
        int i9 = this.mAirSupplierID;
        if ((i9 == 1 || i9 == 18) && (((i2 = this.mCarType) == 80 || i2 == 81) && this.mCarAirState.byLeftSeatHotAuto && textView4 != null)) {
            textView4.setText("A");
        }
        if (this.mAirSupplierID == 11 && this.mCarType == 350) {
            ImageButton imageButton5 = (ImageButton) this.mCarAirView.findViewById(R.id.btnRightSeatHot);
            if (imageButton5 == null) {
                i3 = 0;
            } else if (this.mCarAirState.byRightColdLevel > 0) {
                imageButton5.setImageResource(R.drawable.svg_right_cold);
                i3 = this.mCarAirState.byRightColdLevel;
            } else {
                imageButton5.setImageResource(R.drawable.svg_right_hot);
                i3 = this.mCarAirState.bRightSeatHotLevel;
            }
        } else {
            i3 = this.mCarAirState.bRightSeatHotLevel;
        }
        setAirBtnColor(R.id.btnRightSeatHot, i3 > 0);
        TextView textView5 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i3 != 0) {
            if ((i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) && textView5 != null) {
                textView5.setText("" + i3);
            }
        } else if (textView5 != null) {
            textView5.setText("");
        }
        int i10 = this.mAirSupplierID;
        if ((i10 == 1 || i10 == 18) && (((i4 = this.mCarType) == 80 || i4 == 81) && this.mCarAirState.byRightSeatHotAuto && textView5 != null)) {
            textView5.setText("A");
        }
        int i11 = this.mCarAirState.byLeftColdLevel;
        setAirBtnColor(R.id.btnLeftSeatCold, this.mCarAirState.byLeftColdLevel > 0);
        TextView textView6 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i11 != 0) {
            if ((i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) && textView6 != null) {
                textView6.setText("" + i11);
            }
        } else if (textView6 != null) {
            textView6.setText("");
        }
        int i12 = this.mAirSupplierID;
        if ((i12 == 1 || i12 == 18) && (((i5 = this.mCarType) == 80 || i5 == 81) && this.mCarAirState.byLeftSeatColdAuto && textView6 != null)) {
            textView6.setText("A");
        }
        int i13 = this.mCarAirState.byRightColdLevel;
        setAirBtnColor(R.id.btnRightSeatCold, this.mCarAirState.byRightColdLevel > 0);
        TextView textView7 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i13 != 0) {
            if ((i13 == 1 || i13 == 2 || i13 == 3 || i13 == 4) && textView7 != null) {
                textView7.setText("" + i13);
            }
        } else if (textView7 != null) {
            textView7.setText("");
        }
        int i14 = this.mAirSupplierID;
        if ((i14 == 1 || i14 == 18) && (((i6 = this.mCarType) == 80 || i6 == 81) && this.mCarAirState.byRightSeatColdAuto && textView7 != null)) {
            textView7.setText("A");
        }
        setAirBtnColor(R.id.btnFWndWiperHeat, this.mCarAirState.bFWndWiperHeat);
        setAirBtnColor(R.id.btnNanoe, this.mCarAirState.bNanoeOn);
        setAirBtnColor(R.id.btnECOMode, this.mCarAirState.bECOModeOn);
        DayNightTextView dayNightTextView = (DayNightTextView) this.mCarAirView.findViewById(R.id.TvAirPurifier);
        if (dayNightTextView != null) {
            dayNightTextView.setSelect(this.mCarAirState.bNanoeOn);
        }
        int i15 = this.mAirSupplierID;
        if ((i15 == 1 || i15 == 18) && this.mCarType == 334) {
            setAirBtnColor(R.id.btnDownUp, this.mCarAirState.bFunDirectHeadFoot);
            setAirBtnColor(R.id.btnDownMid, this.mCarAirState.bFunDirectLevelFoot);
        }
        setAirBtnColor(R.id.btnAQS, this.mCarAirState.bAQSInCircle);
        setAirBtnColor(R.id.btnRearviewMirrorHot, this.mCarAirState.bRearviewMirrorOn);
        setAirBtnColor(R.id.btnRearHI_LO, this.mCarAirState.bRearHI_LO > 0);
        DayNightTextView dayNightTextView2 = (DayNightTextView) this.mCarAirView.findViewById(R.id.TvRearAirHI_LO);
        if (dayNightTextView2 != null) {
            dayNightTextView2.setSelect(this.mCarAirState.bRearHI_LO > 0);
            int i16 = this.mCarAirState.bRearHI_LO;
            if (i16 == 1) {
                dayNightTextView2.setText("LO");
            } else if (i16 == 2) {
                dayNightTextView2.setText("HI");
            } else {
                dayNightTextView2.setText("");
            }
        }
        setAirBtnColor(R.id.btnFWndHot, this.mCarAirState.bFrontHotOn);
        setAirBtnColor(R.id.btnBaiDong, this.mCarAirState.bAutoBaiDong);
        setAirBtnColor(R.id.btnAutoStartStop, m_stBasicInfo.bStopStartOn);
        setAirBtnColor(R.id.btnESP, m_stBasicInfo.bESPOn);
        setAirBtnColor(R.id.btnSnowMode, m_stBasicInfo.bSnowOn);
        ImageButton imageButton6 = (ImageButton) this.mCarAirView.findViewById(R.id.btnRunMode);
        if (imageButton6 != null) {
            int i17 = m_stBasicInfo.bDriverAssistOn;
            if (i17 == 1) {
                imageButton6.setImageResource(R.drawable.svg_eco_n);
                setAirBtnColor(R.id.btnRunMode, true);
            } else if (i17 == 2) {
                imageButton6.setImageResource(R.drawable.svg_power_huangguang_n);
                setAirBtnColor(R.id.btnRunMode, true);
            } else {
                imageButton6.setImageResource(R.drawable.svg_normal_n);
                setAirBtnColor(R.id.btnRunMode, true);
            }
        }
        DayNightTextView dayNightTextView3 = (DayNightTextView) this.mCarAirView.findViewById(R.id.TvRearAirLO);
        DayNightTextView dayNightTextView4 = (DayNightTextView) this.mCarAirView.findViewById(R.id.TvRearAirHI);
        if (dayNightTextView3 != null && dayNightTextView4 != null) {
            dayNightTextView3.setSelect(this.mCarAirState.bRearHI_LO == 1);
            dayNightTextView4.setSelect(this.mCarAirState.bRearHI_LO == 2);
        }
        DayNightTextView dayNightTextView5 = (DayNightTextView) this.mCarAirView.findViewById(R.id.TvRearAC);
        if (dayNightTextView5 != null) {
            dayNightTextView5.setSelect(this.mCarAirState.bRearAcOn);
        }
        setAirBtnColor(R.id.btnRearCool, this.mCarAirState.bRearAcOn);
        ImageView imageView = (ImageView) this.mCarAirView.findViewById(R.id.imgLeftSeatHot);
        if (imageView != null && i <= 3) {
            imageView.setImageLevel(i);
        }
        ImageView imageView2 = (ImageView) this.mCarAirView.findViewById(R.id.imgRightSeatHot);
        if (imageView2 != null && i3 <= 3) {
            imageView2.setImageLevel(i3);
        }
        ImageView imageView3 = (ImageView) this.mCarAirView.findViewById(R.id.imgLeftSeatHotColdBig);
        ImageView imageView4 = (ImageView) this.mCarAirView.findViewById(R.id.imgRightSeatHotColdBig);
        if (imageView3 != null) {
            if (this.mCarAirState.bLeftSeatHotLevel == 0 && this.mCarAirState.byLeftColdLevel == 0) {
                imageView3.setVisibility(8);
            }
            if (this.mCarAirState.bLeftSeatHotLevel > 0 && this.mCarAirState.bLeftSeatHotLevel < 4) {
                imageView3.setVisibility(0);
                imageView3.setImageLevel(this.mCarAirState.bLeftSeatHotLevel - 1);
            }
            if (this.mCarAirState.byLeftColdLevel > 0 && this.mCarAirState.byLeftColdLevel < 4) {
                imageView3.setVisibility(0);
                imageView3.setImageLevel(this.mCarAirState.byLeftColdLevel + 2);
            }
        }
        if (imageView4 != null) {
            if (this.mCarAirState.bRightSeatHotLevel == 0 && this.mCarAirState.byRightColdLevel == 0) {
                imageView4.setVisibility(8);
            }
            if (this.mCarAirState.bRightSeatHotLevel > 0 && this.mCarAirState.bRightSeatHotLevel < 4) {
                imageView4.setVisibility(0);
                imageView4.setImageLevel(this.mCarAirState.bRightSeatHotLevel - 1);
            }
            if (this.mCarAirState.byRightColdLevel <= 0 || this.mCarAirState.byRightColdLevel >= 4) {
                return;
            }
            imageView4.setVisibility(0);
            imageView4.setImageLevel(this.mCarAirState.byRightColdLevel + 2);
        }
    }

    private void setAirFanLevel(int level) {
        int i;
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (horizonSeekBar != null) {
            int i2 = this.mCarType;
            if (i2 == 279 || (i = this.mLogoType) == 147 || i == 241 || i == 249) {
                horizonSeekBar.setMax(5);
            } else if (i == 240 || i == 252 || ((i2 == 277 || i2 == 333 || i2 == 339 || i2 == 350) && this.mCarYear == 1)) {
                horizonSeekBar.setMax(4);
            } else if (i == 166 || i == 167 || i2 == 269 || ((i2 == 272 && this.mAirSupplierID == 17 && this.mCarYear == 0) || i2 == 285)) {
                horizonSeekBar.setMax(5);
                SysProviderOpt sysProviderOpt = this.mProvider;
                if (sysProviderOpt != null) {
                    sysProviderOpt.updateRecord(SysProviderOpt.SYS_AIR_FANLEVEL_KEY, "" + level);
                }
            } else {
                int i3 = this.mAirSupplierID;
                if ((i3 == 1 || i3 == 18) && i2 == 334) {
                    horizonSeekBar.setMax(6);
                }
            }
            if (level >= 8) {
                horizonSeekBar.setDrawText("A");
            } else {
                horizonSeekBar.setDrawText("" + level);
            }
            horizonSeekBar.setProgress(level);
        }
    }

    private void setRearAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbRearAirLevel);
        if (horizonSeekBar != null) {
            if (level >= 8) {
                horizonSeekBar.setDrawText("A");
            } else {
                horizonSeekBar.setDrawText("" + level);
            }
            horizonSeekBar.setProgress(level);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:123:0x0238  */
    /* JADX WARN: Code duplicated, block: B:145:0x02b7  */
    public void refreshQx50CarAirInfor(byte[] bydata) {
        boolean z;
        String string;
        String strLoadTempTextQ50L;
        String string2;
        String strLoadTempTextQ50L2;
        if (bydata != null && bydata.length >= 7) {
            if ((bydata[1] & 128) > 0) {
                this.mCarAirState.bAirOn = true;
                z = true;
            } else {
                this.mCarAirState.bAirOn = false;
                z = false;
            }
            this.mCarAirState.bAQSInCircle = false;
            byte b = (byte) (bydata[0] & 3);
            if ((bydata[1] & 128) > 0) {
                if (b == 0) {
                    this.mCarAirState.bOutCircleOn = false;
                } else if (b == 1) {
                    this.mCarAirState.bOutCircleOn = true;
                } else if (b == 2) {
                    this.mCarAirState.bOutCircleOn = false;
                    this.mCarAirState.bAQSInCircle = true;
                } else {
                    this.mCarAirState.bOutCircleOn = false;
                }
            }
            if ((bydata[0] & 4) > 0) {
                this.mCarAirState.bWheelHeat = true;
            } else {
                this.mCarAirState.bWheelHeat = false;
            }
            if (z && (bydata[0] & 8) > 0) {
                int i = this.mCarType;
                if (i == 31 || i == 30) {
                    this.mCarAirState.bMaxFrontOn = true;
                } else {
                    this.mCarAirState.bFunDirectHead = true;
                }
            } else {
                int i2 = this.mCarType;
                if (i2 == 31 || i2 == 30) {
                    this.mCarAirState.bMaxFrontOn = false;
                } else {
                    this.mCarAirState.bFunDirectHead = false;
                }
            }
            boolean z2 = (bydata[0] & 64) <= 0;
            boolean z3 = (bydata[0] & 128) <= 0;
            if ((bydata[1] & 64) > 0) {
                this.mCarAirState.bRearAirOn = false;
            } else {
                this.mCarAirState.bRearAirOn = true;
            }
            if (z && (bydata[1] & 32) > 0) {
                this.mCarAirState.bRearOn = true;
            } else {
                this.mCarAirState.bRearOn = false;
            }
            if (z && (bydata[1] & 16) > 0) {
                this.mCarAirState.bAcMax = true;
            } else {
                this.mCarAirState.bAcMax = false;
            }
            if (z && (bydata[1] & 8) > 0) {
                this.mCarAirState.bDualOn = true;
            } else {
                this.mCarAirState.bDualOn = false;
            }
            if (z && (bydata[1] & 4) > 0) {
                this.mCarAirState.bRearLock = false;
            } else {
                this.mCarAirState.bRearLock = true;
            }
            if (z && (bydata[1] & 2) > 0) {
                this.mCarAirState.bAcOn = true;
            } else {
                this.mCarAirState.bAcOn = false;
            }
            if (z && (bydata[1] & 1) > 0) {
                this.mCarAirState.bSmallAutoOn = true;
            } else {
                this.mCarAirState.bSmallAutoOn = false;
            }
            if (!z) {
                bydata[2] = 0;
            }
            int i3 = this.mCarType;
            if (i3 == 7 || i3 == 8) {
                byte b2 = (byte) (bydata[2] & 15);
                this.mCarAirState.byFunStrength = b2 & 255;
                if (b2 == 0) {
                    this.mCarAirState.bAirOn = false;
                } else {
                    this.mCarAirState.bAirOn = true;
                }
            } else if (i3 == 1230 || i3 == 1240) {
                this.mCarAirState.byFunStrength = ((byte) (bydata[8] & 15)) & 255;
                this.mCarAirState.byMaxFunStrengthStall = 8;
            } else {
                this.mCarAirState.byFunStrength = ((byte) (7 & bydata[2])) & 255;
                if ((bydata[2] & 8) > 0) {
                    this.mCarAirState.byFunStrength = 9;
                }
            }
            switch ((byte) ((bydata[2] >> 4) & 15)) {
                case 0:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = false;
                    break;
                case 1:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = true;
                    break;
                case 2:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = false;
                    break;
                case 3:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = true;
                    break;
                case 4:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = false;
                    break;
                case 5:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = true;
                    break;
                case 6:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = false;
                    break;
                case 7:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = true;
                    break;
                case 8:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = false;
                    break;
            }
            if (!z) {
                bydata[3] = 0;
            }
            int i4 = bydata[3] & 255;
            if (i4 != 0) {
                switch (i4) {
                    case EventUtils.CARTYPE_LEXUS_LX5700 /* 253 */:
                        string = this.mContext.getString(R.string.lbl_auto);
                        break;
                    case EventUtils.CARTYPE_TITAN /* 254 */:
                        string = this.mContext.getString(R.string.lbl_lo);
                        break;
                    case 255:
                        string = this.mContext.getString(R.string.lbl_hi);
                        break;
                    default:
                        if (i4 >= 1 && i4 <= 240) {
                            int i5 = i4 * 5;
                            string = Integer.toString(i5 / 10) + "." + Integer.toString(i5 % 10) + "°C";
                        } else {
                            string = "";
                        }
                        break;
                }
            } else {
                string = "";
            }
            int i6 = this.mLogoType;
            if (i6 == 35 || i6 == 34 || i6 == 33) {
                strLoadTempTextQ50L = EventUtils.LoadTempTextQ50L(mApp.getApplicationContext(), string, this.mbTmpUnitC);
            } else {
                strLoadTempTextQ50L = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
            }
            this.mCarAirState.m_byLeftTemp = strLoadTempTextQ50L;
            if (!z) {
                bydata[4] = 0;
            }
            int i7 = bydata[4] & 255;
            if (i7 != 0) {
                switch (i7) {
                    case EventUtils.CARTYPE_LEXUS_LX5700 /* 253 */:
                        string2 = this.mContext.getString(R.string.lbl_auto);
                        break;
                    case EventUtils.CARTYPE_TITAN /* 254 */:
                        string2 = this.mContext.getString(R.string.lbl_lo);
                        break;
                    case 255:
                        string2 = this.mContext.getString(R.string.lbl_hi);
                        break;
                    default:
                        if (i7 >= 1 && i7 <= 240) {
                            int i8 = i7 * 5;
                            string2 = Integer.toString(i8 / 10) + "." + Integer.toString(i8 % 10) + "°C";
                        } else {
                            string2 = "";
                        }
                        break;
                }
            } else {
                string2 = "";
            }
            int i9 = this.mLogoType;
            if (i9 == 35 || i9 == 34 || i9 == 33) {
                strLoadTempTextQ50L2 = EventUtils.LoadTempTextQ50L(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
            } else {
                strLoadTempTextQ50L2 = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
            }
            this.mCarAirState.m_byRighTemp = strLoadTempTextQ50L2;
            int i10 = bydata[5] & 15;
            if (i10 >= 0 && i10 <= 4) {
                if (z2) {
                    this.mCarAirState.bLeftSeatHotLevel = i10;
                    this.mCarAirState.byLeftColdLevel = 0;
                } else {
                    this.mCarAirState.bLeftSeatHotLevel = 0;
                    this.mCarAirState.byLeftColdLevel = i10;
                }
            }
            int i11 = (bydata[5] >> 4) & 15;
            if (i11 >= 0 && i11 <= 4) {
                if (z3) {
                    this.mCarAirState.bRightSeatHotLevel = i11;
                    this.mCarAirState.byRightColdLevel = 0;
                } else {
                    this.mCarAirState.bRightSeatHotLevel = 0;
                    this.mCarAirState.byRightColdLevel = i11;
                }
            }
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bAcMax = false;
            this.mCarAirState.bDualOn = false;
            this.mCarAirState.bAcOn = false;
            this.mCarAirState.bSmallAutoOn = false;
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Log.i(TAG, "mCarAirState.m_byLeftTemp = " + this.mCarAirState.m_byLeftTemp);
        Log.i(TAG, "mCarAirState.m_byRighTemp = " + this.mCarAirState.m_byRighTemp);
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshQx50CarAirInfor() {
        boolean z;
        Log.i(TAG, "refreshQx50CarAirInfor: ");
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
        setVWAirFanLvl(this.mCarAirState.byFunStrength);
        if (this.mCarAirState.byFunStrength == 0) {
            if (tempView != null) {
                tempView.setText("");
            }
            if (tempView2 != null) {
                tempView2.setText("");
            }
            this.mCarAirState.m_byLeftTemp = "";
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
        int i = this.mCarAirState.bLeftSeatHotLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.bLeftSeatHotLevel > 0);
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i != 0) {
            if (i == 1 || i == 2 || i == 3) {
                if (textView != null) {
                    textView.setText(i + "");
                }
            } else if (i == 4 && textView != null) {
                textView.setText("A");
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 != 0) {
            if (i2 == 1 || i2 == 2 || i2 == 3) {
                if (textView2 != null) {
                    textView2.setText(i2 + "");
                }
            } else if (i2 == 4 && textView2 != null) {
                textView2.setText("A");
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        int i3 = this.mCarAirState.byLeftColdLevel;
        setAirBtnColor(R.id.btnLeftSeatCold, this.mCarAirState.byLeftColdLevel > 0);
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i3 != 0) {
            if (i3 == 1 || i3 == 2 || i3 == 3) {
                if (textView3 != null) {
                    textView3.setText("" + i3);
                }
            } else if (i3 == 4 && textView3 != null) {
                textView3.setText("A");
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        int i4 = this.mCarAirState.byRightColdLevel;
        setAirBtnColor(R.id.btnRightSeatCold, this.mCarAirState.byRightColdLevel > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i4 != 0) {
            if (i4 == 1 || i4 == 2 || i4 == 3) {
                if (textView4 != null) {
                    textView4.setText("" + i4);
                }
            } else if (i4 == 4 && textView4 != null) {
                textView4.setText("A");
            }
        } else if (textView4 != null) {
            textView4.setText("");
        }
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        if (this.mCustomerType == 53) {
            setAirBtnColor(R.id.btnSync, this.mCarAirState.bDualOn);
        } else {
            setAirBtnColor(R.id.btnSync, !this.mCarAirState.bDualOn);
        }
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnHuafen, this.mCarAirState.bHuaFenOn);
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(R.id.btnCarInnerLoop);
        if (imageButton2 != null) {
            if (this.mCarAirState.bAQSInCircle) {
                imageButton2.setImageLevel(2);
                setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bAQSInCircle);
            } else {
                imageButton2.setImageLevel(this.mCarAirState.bOutCircleOn ? 1 : 0);
                setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCamryAirInfor(byte[] bydata) {
        String string;
        String strLoadTempText;
        String string2;
        String strLoadTempText2;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        boolean z5;
        int i2;
        boolean z6;
        boolean z7;
        char c;
        boolean z8;
        int i3;
        boolean z9;
        int i4;
        int i5;
        char c2;
        String str;
        int i6;
        int i7;
        Log.i(TAG, "refreshCamryAirInfor: " + EventUtils.bytesToHexString(bydata));
        if (bydata == null) {
            return;
        }
        int i8 = bydata[0] & 255;
        if (this.mOulandCarType == 1 && ((i7 = this.mCarType) == 143 || i7 == 144 || i7 == 146 || i7 == 145)) {
            i8 = bydata[1] & 255;
        }
        if (this.mAirSupplierID != 11 || (bydata[6] & 2) <= 0) {
            if (i8 == 0 || i8 == 255) {
                string = "";
            } else if (i8 == 16) {
                string = this.mContext.getString(R.string.lbl_lo);
            } else if (i8 == 80) {
                string = this.mContext.getString(R.string.lbl_hi);
            } else {
                int i9 = i8 * 5;
                string = Integer.toString(i9 / 10) + "." + Integer.toString(i9 % 10) + "°C";
            }
            strLoadTempText = EventUtils.LoadTempText(this.mContext, string, this.mbTmpUnitC);
        } else if (i8 == 16) {
            strLoadTempText = this.mContext.getString(R.string.lbl_lo);
        } else if (i8 == 128) {
            strLoadTempText = this.mContext.getString(R.string.lbl_hi);
        } else {
            strLoadTempText = Integer.toString(i8) + "°F";
        }
        this.mCarAirState.m_byLeftTemp = strLoadTempText;
        int i10 = bydata[1] & 255;
        if (this.bYouTaiCarNew && this.mCustomerType == 3) {
            i10 = bydata[0] & 255;
        }
        int i11 = this.mCarType;
        if (i11 == 8300 || i11 == 8400 || i11 == 84 || i11 == 85 || i11 == 334) {
            i10 = bydata[0] & 255;
        }
        if (this.mOulandCarType == 1 && (i11 == 143 || i11 == 144 || i11 == 146 || i11 == 145)) {
            i10 = bydata[0] & 255;
        }
        if (this.mAirSupplierID != 11 || (bydata[6] & 2) <= 0) {
            if (i10 == 0 || i10 == 255) {
                string2 = "";
            } else if (i10 <= 16) {
                string2 = this.mContext.getString(R.string.lbl_lo);
            } else if (i10 >= 80) {
                string2 = this.mContext.getString(R.string.lbl_hi);
            } else {
                int i12 = i10 * 5;
                string2 = Integer.toString(i12 / 10) + "." + Integer.toString(i12 % 10) + "°C";
            }
            strLoadTempText2 = EventUtils.LoadTempText(this.mContext, string2, this.mbTmpUnitC);
        } else if (i10 == 16) {
            strLoadTempText2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i10 == 128) {
            strLoadTempText2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            strLoadTempText2 = Integer.toString(i10) + "°F";
        }
        int i13 = this.mLogoType;
        if (i13 != 119 && i13 != 120 && i13 != 2520 && i13 != 136 && i13 != 3310) {
            strLoadTempText = strLoadTempText2;
        }
        this.mCarAirState.m_byRighTemp = strLoadTempText;
        int i14 = bydata[2] & 15;
        this.mCarAirState.byFunStrength = i14;
        int i15 = this.mCarType;
        if (i15 != 1620 && i15 != 1630 && ((i6 = this.mAirSupplierID) != 5 || (i15 != 126 && i15 != 127 && i15 != 198))) {
            int i16 = this.mLogoType;
            if (i16 == 159 || i16 == 160 || i16 == 3500 || i16 == 3510) {
                if (i16 == 159 || i16 == 3500) {
                    if (i14 >= 0 && i14 <= 4) {
                        this.mCarAirState.byMaxFunStrengthStall = 4;
                    }
                } else if (i14 >= 0 && i14 <= 8) {
                    this.mCarAirState.byMaxFunStrengthStall = 8;
                }
            } else if (i16 == 192 || i16 == 193) {
                int i17 = this.mFortunerYear;
                if (i17 == 1) {
                    this.mCarAirState.byMaxFunStrengthStall = 5;
                } else if (i17 == 2 || i17 == 3) {
                    this.mCarAirState.byMaxFunStrengthStall = 4;
                    this.mCarAirState.bSmallAutoHide = true;
                    this.mCarAirState.bMaxFrontOnHide = true;
                }
                if (this.mLogoType == 192) {
                    this.mCarAirState.bDualHide = true;
                }
            } else if (i6 == 5 && i16 == 166) {
                this.mCarAirState.byMaxFunStrengthStall = 5;
            }
        } else if (i14 >= 0 && i14 <= 8) {
            this.mCarAirState.byMaxFunStrengthStall = 8;
        }
        if (i14 == 0) {
            this.mCarAirState.m_byLeftTemp = "";
            this.mCarAirState.m_byRighTemp = "";
        }
        if (i14 > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
        }
        int i18 = ((bydata[2] & 240) >> 4) & 255;
        if (!this.mCarAirState.bAirOn) {
            i18 = 0;
        }
        this.mCarAirState.bFunDirectHead = false;
        this.mCarAirState.bFunDirectLevel = false;
        this.mCarAirState.bFunDirectFoot = false;
        this.mCarAirState.bFunDirectHeadFoot = false;
        this.mCarAirState.bFunDirectLevelFoot = false;
        switch (i18) {
            case 0:
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = false;
                this.mCarAirState.bFunDirectHeadFoot = false;
                this.mCarAirState.bFunDirectLevelFoot = false;
                break;
            case 1:
                this.mCarAirState.bFunDirectLevel = true;
                break;
            case 2:
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = true;
                this.mCarAirState.bFunDirectLevelFoot = true;
                if (this.mLogoType == 3310) {
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = false;
                }
                break;
            case 3:
                this.mCarAirState.bFunDirectFoot = true;
                break;
            case 4:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectFoot = true;
                this.mCarAirState.bFunDirectHeadFoot = true;
                if (this.mLogoType == 3310) {
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectFoot = false;
                }
                break;
            case 5:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = true;
                break;
            case 6:
                this.mCarAirState.bFunDirectHead = true;
                break;
            case 7:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = true;
                break;
        }
        this.mCarAirState.bLeftSeatHotLevel = bydata[3] & 3;
        if (this.mAirSupplierID == 11 && ((i5 = this.mCarType) == 31 || i5 == 30)) {
            if ((bydata[3] & 8) > 0) {
                this.mCarAirState.bLeftSeatHotLevel = 15;
            }
            if ((bydata[6] & 2) > 0) {
                c2 = 5;
                str = ((bydata[5] & 255) - 40) + "°F";
            } else {
                c2 = 5;
                str = ((bydata[5] & 255) - 40) + "°C";
            }
            if ((bydata[c2] & 255) == 0) {
                str = "--";
            }
            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
            intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, str);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
        this.mCarAirState.bRightSeatHotLevel = (bydata[3] >> 4) & 3;
        if (this.mAirSupplierID == 11 && (((i4 = this.mCarType) == 31 || i4 == 30) && (bydata[3] & 128) > 0)) {
            this.mCarAirState.bRightSeatHotLevel = 15;
        }
        this.mCarAirState.byLeftColdLevel = (bydata[3] & 12) >> 2;
        this.mCarAirState.byRightColdLevel = (bydata[3] >> 6) & 3;
        if ((bydata[4] & 1) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
            z = false;
        } else {
            z = false;
            this.mCarAirState.bSmallAutoOn = false;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bSmallAutoOn = z;
        }
        if ((bydata[4] & 2) > 0) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = z;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bAcOn = z;
        }
        if (this.mIsXFYCanBox) {
            if ((bydata[3] & 4) > 0) {
                this.mCarAirState.bRearLock = true;
                z2 = false;
            } else {
                z2 = false;
                this.mCarAirState.bRearLock = false;
            }
            if ((bydata[3] & 8) > 0) {
                this.mCarAirState.bFWndWiperHeat = true;
            } else {
                this.mCarAirState.bFWndWiperHeat = z2;
            }
        } else {
            z2 = false;
            if ((bydata[5] & 8) > 0) {
                this.mCarAirState.bRearLock = true;
            } else {
                this.mCarAirState.bRearLock = false;
            }
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bRearLock = z2;
        }
        if (this.mIsXFYCanBox) {
            if ((bydata[4] & 4) > 0) {
                this.mCarAirState.bDualOn = true;
                z3 = false;
            } else {
                z3 = false;
                this.mCarAirState.bDualOn = false;
            }
        } else {
            int i19 = this.mCarType;
            if (i19 == 53 || i19 == 54) {
                if ((bydata[4] & 4) > 0) {
                    this.mCarAirState.bDualOn = true;
                    z3 = false;
                } else {
                    z3 = false;
                    this.mCarAirState.bDualOn = false;
                }
            } else if (i19 == 78 || i19 == 79 || i19 == 21 || i19 == 23 || i19 == 103 || i19 == 104 || i19 == 168 || i19 == 169 || i19 == 99 || i19 == 100 || i19 == 73 || i19 == 74 || i19 == 75 || i19 == 43 || i19 == 42 || i19 == 277 || i19 == 333 || i19 == 339 || i19 == 350 || ((this.mAirSupplierID == 11 && i19 == 72) || i19 == 1710 || i19 == 1700 || (i = this.mLogoType) == 102 || i == 101)) {
                if ((bydata[4] & 4) > 0) {
                    z3 = false;
                    this.mCarAirState.bDualOn = false;
                } else {
                    this.mCarAirState.bDualOn = true;
                    z3 = false;
                }
            } else if ((bydata[4] & 4) > 0) {
                this.mCarAirState.bDualOn = true;
                z3 = false;
            } else {
                z3 = false;
                this.mCarAirState.bDualOn = false;
            }
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bDualOn = z3;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bAcMax = true;
        } else {
            this.mCarAirState.bAcMax = z3;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bAcMax = z3;
        }
        if (!this.mIsXFYCanBox) {
            if ((bydata[5] & 4) > 0) {
                this.mCarAirState.bHuaFenOn = true;
                z4 = false;
            } else {
                z4 = false;
                this.mCarAirState.bHuaFenOn = false;
            }
        } else {
            z4 = false;
            if ((bydata[4] & 16) > 0) {
                this.mCarAirState.bHuaFenOn = true;
            } else {
                this.mCarAirState.bHuaFenOn = false;
            }
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bHuaFenOn = z4;
        }
        if (this.mIsXFYCanBox) {
            if ((bydata[4] & 128) > 0) {
                this.mCarAirState.bMaxFrontOn = true;
                z9 = false;
            } else {
                z9 = false;
                this.mCarAirState.bMaxFrontOn = false;
            }
            if (!this.mCarAirState.bAirOn) {
                this.mCarAirState.bMaxFrontOn = z9;
            }
        } else if (this.mAirSupplierID == 11 && ((i2 = this.mCarType) == 31 || i2 == 30)) {
            if ((bydata[4] & 128) > 0) {
                this.mCarAirState.bMaxFrontOn = true;
            } else {
                this.mCarAirState.bMaxFrontOn = false;
            }
        } else {
            int i20 = this.mCarType;
            if (i20 == 21 || i20 == 23 || i20 == 84 || i20 == 85 || i20 == 168 || i20 == 169) {
                if ((bydata[4] & 32) > 0) {
                    this.mCarAirState.bMaxFrontOn = true;
                    z5 = false;
                } else {
                    z5 = false;
                    this.mCarAirState.bMaxFrontOn = false;
                }
            } else {
                int i21 = this.mLogoType;
                if (i21 == 2250 || i21 == 2260) {
                    z5 = false;
                    if ((bydata[4] & 128) > 0) {
                        this.mCarAirState.bMaxFrontOn = true;
                    } else {
                        this.mCarAirState.bMaxFrontOn = false;
                    }
                } else if ((bydata[4] & 32) > 0) {
                    this.mCarAirState.bMaxFrontOn = true;
                    z5 = false;
                } else {
                    z5 = false;
                    this.mCarAirState.bMaxFrontOn = false;
                }
            }
            if (!this.mCarAirState.bAirOn) {
                this.mCarAirState.bMaxFrontOn = z5;
            }
        }
        if (this.mCarType == 44 && !this.mIsXFYCanBox) {
            if ((bydata[4] & 32) > 0) {
                this.mCarAirState.bMaxFrontOn = true;
            } else {
                this.mCarAirState.bMaxFrontOn = false;
            }
        }
        if (this.mLogoType != 3310) {
            z6 = false;
        } else if ((bydata[4] & 32) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
            z6 = false;
        } else {
            z6 = false;
            this.mCarAirState.bMaxFrontOn = false;
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = z6;
        }
        Log.i(TAG, "GetstCarAirStruct.chkCarInnerLoop: " + (bydata[4] & 8));
        Log.i(TAG, "GetstCarAirStruct.mIsXFYCanBox: " + this.mIsXFYCanBox);
        if (this.mIsXFYCanBox) {
            if ((bydata[4] & 8) > 0) {
                this.mCarAirState.bOutCircleOn = true;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        } else {
            if (this.mAirSupplierID == 11) {
                int i22 = this.mCarType;
                if (i22 == 31 || i22 == 30) {
                    if ((bydata[4] & 8) > 0) {
                        this.mCarAirState.bOutCircleOn = true;
                        z8 = false;
                    } else {
                        z8 = false;
                        this.mCarAirState.bOutCircleOn = false;
                    }
                    if ((bydata[6] & 1) > 0) {
                        this.mCarAirState.bAQSInCircle = true;
                    } else {
                        this.mCarAirState.bAQSInCircle = z8;
                    }
                } else {
                    c = 5;
                    z7 = false;
                }
            } else {
                z7 = false;
                c = 5;
            }
            int i23 = bydata[c] & 3;
            if (i23 == 1) {
                this.mCarAirState.bOutCircleOn = true;
            } else if (i23 != 2 && i23 == 3) {
                this.mCarAirState.bOutCircleOn = z7;
            } else {
                this.mCarAirState.bOutCircleOn = z7;
            }
        }
        if (this.mAirSupplierID == 5 && this.iOusideTempOld != (i3 = bydata[5] & 255)) {
            this.iOusideTempOld = i3;
            Intent intent2 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
            intent2.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i3 - 40);
            this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
        }
        Intent intent3 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent3.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCamryAirInfor() {
        boolean z;
        Log.i(TAG, "refreshCamryAirInfor: ");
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
        setVWAirFanLvl(this.mCarAirState.byFunStrength);
        if (this.mCarAirState.byFunStrength == 0) {
            if (tempView != null) {
                tempView.setText("");
            }
            if (tempView2 != null) {
                tempView2.setText("");
            }
            this.mCarAirState.m_byLeftTemp = "";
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
        int i = this.mCarAirState.bLeftSeatHotLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.bLeftSeatHotLevel > 0);
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i != 0) {
            if (i == 1 || i == 2 || i == 3) {
                if (textView != null) {
                    textView.setText(i + "");
                }
            } else if (i == 15 && textView != null) {
                textView.setText("A");
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 != 0) {
            if (i2 == 1 || i2 == 2 || i2 == 3) {
                if (textView2 != null) {
                    textView2.setText(i2 + "");
                }
            } else if (i2 == 15 && textView2 != null) {
                textView2.setText("A");
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        int i3 = this.mCarAirState.byLeftColdLevel;
        setAirBtnColor(R.id.btnLeftSeatCold, this.mCarAirState.byLeftColdLevel > 0);
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i3 != 0) {
            if ((i3 == 1 || i3 == 2 || i3 == 3) && textView3 != null) {
                textView3.setText("" + i3);
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        int i4 = this.mCarAirState.byRightColdLevel;
        setAirBtnColor(R.id.btnRightSeatCold, this.mCarAirState.byRightColdLevel > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i4 != 0) {
            if ((i4 == 1 || i4 == 2 || i4 == 3) && textView4 != null) {
                textView4.setText("" + i4);
            }
        } else if (textView4 != null) {
            textView4.setText("");
        }
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        if (this.mCustomerType == 53) {
            setAirBtnColor(R.id.btnSync, this.mCarAirState.bDualOn);
        } else {
            setAirBtnColor(R.id.btnSync, !this.mCarAirState.bDualOn);
        }
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnHuafen, this.mCarAirState.bHuaFenOn);
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(R.id.btnCarInnerLoop);
        if (imageButton2 != null) {
            if (this.mCarAirState.bAQSInCircle) {
                imageButton2.setImageLevel(2);
                setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bAQSInCircle);
            } else {
                imageButton2.setImageLevel(this.mCarAirState.bOutCircleOn ? 1 : 0);
                setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
            }
        }
    }

    private void setVWAirFanLvl(int level) {
        int i;
        Log.i(TAG, "setVWAirFanLvl level = " + level);
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (horizonSeekBar != null) {
            int i2 = this.mCarType;
            if (i2 == 1620 || i2 == 1630 || ((i = this.mAirSupplierID) == 5 && (i2 == 126 || i2 == 127 || i2 == 198))) {
                horizonSeekBar.setMax(8);
            } else {
                int i3 = this.mLogoType;
                if (i3 == 159 || i3 == 160 || i3 == 3500 || i3 == 3510) {
                    if (i3 == 159 || i3 == 3500) {
                        horizonSeekBar.setMax(4);
                    } else {
                        horizonSeekBar.setMax(8);
                    }
                } else if (i3 == 192 || i3 == 193) {
                    int i4 = this.mFortunerYear;
                    if (i4 == 1) {
                        horizonSeekBar.setMax(5);
                    } else if (i4 == 2 || i4 == 3) {
                        horizonSeekBar.setMax(4);
                    } else {
                        horizonSeekBar.setMax(7);
                    }
                } else if (i == 5 && i3 == 166) {
                    horizonSeekBar.setMax(5);
                } else if (i2 == 103) {
                    horizonSeekBar.setMax(4);
                } else if (i2 == 1230 || i2 == 1240) {
                    horizonSeekBar.setMax(8);
                }
            }
            if (level >= 9) {
                horizonSeekBar.setDrawText("A");
            } else {
                horizonSeekBar.setDrawText("" + level);
            }
            horizonSeekBar.setProgress(level);
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:220:0x03ce  */
    public void upgradeCrownAirInfor(byte[] bydata) {
        String string;
        String string2;
        boolean z;
        String string3;
        int i;
        int i2;
        String string4;
        int i3;
        int i4;
        Log.i(TAG, "upgradeCrownAirInfor: " + EventUtils.bytesToHexString(bydata));
        if (bydata == null || bydata.length <= 0) {
            return;
        }
        if ((bydata[0] & 128) > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
        }
        if ((bydata[0] & 64) > 0) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = false;
        }
        if ((bydata[0] & 32) > 0) {
            this.mCarAirState.bOutCircleOn = true;
        } else {
            this.mCarAirState.bOutCircleOn = false;
        }
        if ((bydata[0] & 16) > 0) {
            this.mCarAirState.bBigAutoOn = true;
        } else {
            this.mCarAirState.bBigAutoOn = false;
        }
        if ((bydata[0] & 8) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
        } else {
            this.mCarAirState.bSmallAutoOn = false;
        }
        if ((bydata[0] & 4) > 0) {
            this.mCarAirState.bDualOn = true;
        } else {
            this.mCarAirState.bDualOn = false;
        }
        if ((bydata[1] & 128) > 0) {
            this.mCarAirState.bFunDirectHead = true;
        } else {
            this.mCarAirState.bFunDirectHead = false;
        }
        if ((bydata[1] & 64) > 0) {
            this.mCarAirState.bFunDirectLevel = true;
        } else {
            this.mCarAirState.bFunDirectLevel = false;
        }
        if ((bydata[1] & 32) > 0) {
            this.mCarAirState.bFunDirectFoot = true;
        } else {
            this.mCarAirState.bFunDirectFoot = false;
        }
        if ((bydata[1] & 16) > 0) {
            this.mCarAirState.bRequestShowAirInfo = true;
        } else {
            this.mCarAirState.bRequestShowAirInfo = false;
        }
        this.mCarAirState.byFunStrength = bydata[1] & 15;
        int i5 = bydata[2] & 255;
        int i6 = bydata[3] & 255;
        if (this.mCarAirState.m_byTempUnit == 0) {
            if (i5 == 0) {
                string4 = this.mContext.getString(R.string.lbl_lo);
            } else if (i5 == 31) {
                string4 = this.mContext.getString(R.string.lbl_hi);
            } else if (i5 < 1 || i5 > 254) {
                string4 = "";
            } else {
                int i7 = this.mAirSupplierID;
                if ((i7 == 1 || i7 == 18) && this.mCarType == 334) {
                    string4 = ((((double) (i5 - 1)) * 1.0d) + 18.0d) + "°C";
                } else if ((i7 == 1 || i7 == 17 || i7 == 18 || i7 == 25) && i5 >= 33 && i5 <= 38) {
                    string4 = (((double) (i5 - 3)) * 0.5d) + "°C";
                } else if ((i7 == 12 || i7 == 26) && (((i3 = this.mLogoType) == 136 || i3 == 138 || i3 == 137 || i3 == 182 || i3 == 183 || i3 == 277) && i5 >= 32 && i5 <= 35)) {
                    string4 = (((double) i5) * 0.5d) + "°C";
                } else if (i7 != 8 || (!((i4 = this.mCarType) == 126 || i4 == 127) || i5 < 32 || i5 > 35)) {
                    int i8 = 14;
                    if (i7 != 14) {
                        if (i7 != i8 && i5 >= 36 && i5 <= 37) {
                            string4 = ((((double) i5) * 0.5d) - 3.0d) + "°C";
                        } else {
                            string4 = ((((double) (i5 - 1)) * 0.5d) + 18.0d) + "°C";
                        }
                    } else if (i5 < 32 || i5 > 35) {
                        i8 = 14;
                        if (i7 != i8) {
                            string4 = ((((double) (i5 - 1)) * 0.5d) + 18.0d) + "°C";
                        } else {
                            string4 = ((((double) (i5 - 1)) * 0.5d) + 18.0d) + "°C";
                        }
                    } else {
                        string4 = (((double) i5) * 0.5d) + "°C";
                    }
                } else {
                    string4 = (((double) i5) * 0.5d) + "°C";
                }
            }
            string = EventUtils.LoadTempText(this.mContext, string4, this.mbTmpUnitC);
        } else if (i5 == 0) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (i5 == 31) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i9 = this.mAirSupplierID;
            if (i9 != 1 && i9 != 17 && i9 != 18 && i9 != 25) {
                string = i5 + "°F";
            } else if (i5 >= 1 && i5 <= 29) {
                string = (i5 + 64) + "°F";
            } else if (i5 >= 33 && i5 <= 38) {
                string = (i5 + 26) + "°F";
            } else {
                string = i5 == 31 ? this.mContext.getString(R.string.lbl_hi) : "--";
            }
        }
        if (!this.mCarAirState.bAirOn) {
            string = "";
        }
        this.mCarAirState.m_byLeftTemp = string;
        if (this.mCarAirState.m_byTempUnit == 0) {
            if (i6 == 0) {
                string3 = this.mContext.getString(R.string.lbl_lo);
            } else if (i6 == 31) {
                string3 = this.mContext.getString(R.string.lbl_hi);
            } else if (i6 < 1 || i6 > 254) {
                string3 = "";
            } else {
                int i10 = this.mAirSupplierID;
                if ((i10 == 1 || i10 == 17 || i10 == 18 || i10 == 25) && this.mCarType == 334) {
                    string3 = ((((double) (i6 - 1)) * 1.0d) + 18.0d) + "°C";
                } else if ((i10 == 1 || i10 == 17 || i10 == 18) && i6 >= 33 && i6 <= 38) {
                    string3 = (((double) (i6 - 3)) * 0.5d) + "°C";
                } else if ((i10 == 12 || i10 == 26) && (((i = this.mLogoType) == 136 || i == 138 || i == 137 || i == 182 || i == 183 || i == 277) && i6 >= 32 && i6 <= 35)) {
                    string3 = (((double) i6) * 0.5d) + "°C";
                } else if (i10 != 8 || (!((i2 = this.mCarType) == 126 || i2 == 127) || i6 < 32 || i6 > 35)) {
                    int i11 = 14;
                    if (i10 != 14) {
                        if (i10 != i11 && i6 >= 36 && i6 <= 37) {
                            string3 = ((((double) i6) * 0.5d) - 3.0d) + "°C";
                        } else {
                            string3 = ((((double) (i6 - 1)) * 0.5d) + 18.0d) + "°C";
                        }
                    } else if (i6 < 32 || i6 > 35) {
                        i11 = 14;
                        if (i10 != i11) {
                            string3 = ((((double) (i6 - 1)) * 0.5d) + 18.0d) + "°C";
                        } else {
                            string3 = ((((double) (i6 - 1)) * 0.5d) + 18.0d) + "°C";
                        }
                    } else {
                        string3 = (((double) i6) * 0.5d) + "°C";
                    }
                } else {
                    string3 = (((double) i6) * 0.5d) + "°C";
                }
            }
            string2 = EventUtils.LoadTempText(this.mContext, string3, this.mbTmpUnitC);
        } else if (i6 == 0) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i6 == 31) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i12 = this.mAirSupplierID;
            if (i12 != 1 && i12 != 17 && i12 != 18 && i12 != 25) {
                string2 = i6 + "°F";
            } else if (i6 >= 1 && i6 <= 29) {
                string2 = (i6 + 64) + "°F";
            } else {
                string2 = (i6 < 33 || i6 > 38) ? "--" : (i6 + 26) + "°F";
            }
        }
        if (!this.mCarAirState.bAirOn) {
            string2 = "";
        }
        this.mCarAirState.m_byRighTemp = string2;
        if ((bydata[4] & 128) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
            z = false;
        } else {
            z = false;
            this.mCarAirState.bMaxFrontOn = false;
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = z;
        }
        this.mHandler.sendEmptyMessage(4096);
    }

    public void upgradeCrownAirInfor_other(byte[] bydata) {
        if (bydata == null || bydata.length <= 0) {
            return;
        }
        this.mCarAirState.bLeftSeatHotLevel = (bydata[0] & 224) >> 5;
        this.mCarAirState.byLeftColdLevel = (bydata[0] >> 2) & 7;
        this.mCarAirState.bRightSeatHotLevel = (bydata[1] & 224) >> 5;
        this.mCarAirState.byRightColdLevel = (bydata[1] >> 2) & 7;
        Log.i(TAG, "mCarAirState.bLeftSeatHotLevel == " + this.mCarAirState.bLeftSeatHotLevel);
        Log.i(TAG, "mCarAirState.bRightSeatHotLevel == " + this.mCarAirState.bRightSeatHotLevel);
        if ((bydata[2] & 128) > 0) {
            this.mCarAirState.bFWndWiperHeat = true;
        } else {
            this.mCarAirState.bFWndWiperHeat = false;
        }
        if ((bydata[2] & 64) > 0) {
            this.mCarAirState.bHuaFenOn = true;
        } else {
            this.mCarAirState.bHuaFenOn = false;
        }
        if ((bydata[2] & 32) > 0) {
            this.mCarAirState.bNanoeOn = true;
        } else {
            this.mCarAirState.bNanoeOn = false;
        }
        if ((bydata[3] & 128) > 0) {
            this.mCarAirState.bESPOn = true;
        } else {
            this.mCarAirState.bESPOn = false;
        }
        if ((bydata[3] & 64) > 0) {
            this.mCarAirState.bAutoStart_Stop_On = true;
        } else {
            this.mCarAirState.bAutoStart_Stop_On = false;
        }
        if ((bydata[3] & 32) > 0) {
            this.mCarAirState.bSportModeOn = true;
        } else {
            this.mCarAirState.bSportModeOn = false;
        }
        if ((bydata[3] & 16) > 0) {
            this.mCarAirState.bNormalModeOn = true;
        } else {
            this.mCarAirState.bNormalModeOn = false;
        }
        if ((bydata[3] & 8) > 0) {
            this.mCarAirState.bECOModeOn = true;
        } else {
            this.mCarAirState.bECOModeOn = false;
        }
        if ((bydata[3] & 4) > 0) {
            this.mCarAirState.bSnowModeOn = true;
        } else {
            this.mCarAirState.bSnowModeOn = false;
        }
        if ((2 & bydata[3]) > 0) {
            this.mCarAirState.bRadarOn = false;
        } else {
            this.mCarAirState.bRadarOn = true;
        }
        if ((bydata[3] & 1) > 0) {
            this.mCarAirState.bPrecollisionsystemOn = true;
        } else {
            this.mCarAirState.bPrecollisionsystemOn = false;
        }
        if ((bydata[4] & 128) > 0) {
            this.mCarAirState.bCarLockOn = true;
        } else {
            this.mCarAirState.bCarLockOn = false;
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bStop_start_On = true;
        } else {
            this.mCarAirState.bStop_start_On = false;
        }
        this.mHandler.sendEmptyMessage(4096);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startLastModeActivity(int mode) {
        Log.i(TAG, "mode = " + mode);
        if (mode == 42) {
            return;
        }
        if (mode == EventUtils.eSrcMode.SRC_MUSIC.getIntValue()) {
            EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.musicplayer", "com.szchoiceway.musicplayer.MainActivity");
            return;
        }
        if (mode == EventUtils.eSrcMode.SRC_MOVIE.getIntValue()) {
            EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.videoplayer", "com.szchoiceway.videoplayer.MainActivity");
            return;
        }
        if (mode == EventUtils.eSrcMode.SRC_EXPLORER.getIntValue()) {
            EventUtils.startActivityIfNotRuning(this.mContext, EventUtils.EXPLORER_MODE_PACKAGE_NAME, EventUtils.EXPLORER_MODE_CLASS_NAME);
            EventUtils.startActivityIfNotRuning(this.mContext, EventUtils.EXPLORER_MODE_PACKAGE_NAME, EventUtils.EXPLORER_MODE_CLASS_NAME_NEW);
            return;
        }
        if (mode == EventUtils.eSrcMode.SRC_PHONELINK.getIntValue()) {
            Log.i("changemode", "");
            EventUtils.startActivityIfNotRuning(this.mContext, EventUtils.PHONEAPP_MODE_PACKAGE_NAME, EventUtils.PHONEAPP_MODE_CLASS_NAME);
            return;
        }
        if (mode == EventUtils.eSrcMode.SRC_SETUP.getIntValue()) {
            EventUtils.startActivityIfNotRuning(this.mContext, EventUtils.SET_MODE_PACKAGE_NAME, EventUtils.SET_MODE_CLASS_NAME);
            return;
        }
        if (mode == EventUtils.eSrcMode.SRC_APPLIST.getIntValue()) {
            EventUtils.startActivityIfNotRuning(this.mContext, EventUtils.APPLIST_MODE_PACKAGE_NAME, EventUtils.APPLIST_MODE_CLASS_NAME);
            return;
        }
        if (mode == EventUtils.eSrcMode.SRC_DVR.getIntValue()) {
            EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.navigation", EventUtils.DVR_MODE_CLASS_NAME);
            return;
        }
        if (mode == EventUtils.eSrcMode.SRC_FILE_MANAGER.getIntValue()) {
            EventUtils.startActivityIfNotRuning(this.mContext, EventUtils.FILE_MANAGER_PACKAGE_NAME, EventUtils.FILE_MANAGER_CLASS_NAME);
        } else if (mode == EventUtils.eSrcMode.SRC_PIC.getIntValue()) {
            EventUtils.startActivityIfNotRuning(this.mContext, EventUtils.PICTURE_MODE_PACKAGE_NAME, EventUtils.PICTURE_MODE_CLASS_NAME);
        } else if (mode != EventUtils.eSrcMode.SRC_NONE.getIntValue()) {
            EventUtils.eSrcMode.SRC_NULL.getIntValue();
        }
    }

    void LoadCanSndSetLkss() {
        SysProviderOpt sysProviderOpt = this.mProvider;
        if (sysProviderOpt != null) {
            m_stBasicInfo.iMainVol = sysProviderOpt.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 35);
            m_stBasicInfo.iBALVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 7);
            m_stBasicInfo.iFADVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 7);
            m_stBasicInfo.iBassVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 0);
            m_stBasicInfo.iMiddleVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 0);
            m_stBasicInfo.iTrebleVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 0);
            m_stBasicInfo.byASLVal = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_BYSPEED_CAN, 0);
            m_stBasicInfo.pselState = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_P_SEL_STATE_KEY, 0);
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

    /* JADX WARN: Code duplicated, block: B:65:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:68:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:71:0x0204 A[Catch: RemoteException -> 0x025f, TryCatch #0 {RemoteException -> 0x025f, blocks: (B:3:0x0002, B:5:0x0006, B:7:0x000c, B:11:0x0021, B:13:0x0074, B:15:0x0090, B:18:0x009b, B:17:0x0099, B:21:0x00b6, B:23:0x00ef, B:25:0x00fb, B:29:0x0102, B:32:0x0114, B:34:0x011c, B:36:0x0122, B:37:0x0126, B:45:0x0156, B:38:0x0129, B:40:0x012f, B:42:0x0135, B:43:0x013a, B:46:0x0179, B:51:0x0189, B:53:0x0191, B:55:0x0199, B:57:0x019f, B:58:0x01a3, B:63:0x01c8, B:69:0x01fc, B:71:0x0204, B:73:0x020c, B:75:0x0212, B:79:0x023b, B:76:0x021a, B:78:0x0220, B:59:0x01a6, B:61:0x01ac, B:22:0x00d4), top: B:84:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x021a A[Catch: RemoteException -> 0x025f, TryCatch #0 {RemoteException -> 0x025f, blocks: (B:3:0x0002, B:5:0x0006, B:7:0x000c, B:11:0x0021, B:13:0x0074, B:15:0x0090, B:18:0x009b, B:17:0x0099, B:21:0x00b6, B:23:0x00ef, B:25:0x00fb, B:29:0x0102, B:32:0x0114, B:34:0x011c, B:36:0x0122, B:37:0x0126, B:45:0x0156, B:38:0x0129, B:40:0x012f, B:42:0x0135, B:43:0x013a, B:46:0x0179, B:51:0x0189, B:53:0x0191, B:55:0x0199, B:57:0x019f, B:58:0x01a3, B:63:0x01c8, B:69:0x01fc, B:71:0x0204, B:73:0x020c, B:75:0x0212, B:79:0x023b, B:76:0x021a, B:78:0x0220, B:59:0x01a6, B:61:0x01ac, B:22:0x00d4), top: B:84:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0220 A[Catch: RemoteException -> 0x025f, TryCatch #0 {RemoteException -> 0x025f, blocks: (B:3:0x0002, B:5:0x0006, B:7:0x000c, B:11:0x0021, B:13:0x0074, B:15:0x0090, B:18:0x009b, B:17:0x0099, B:21:0x00b6, B:23:0x00ef, B:25:0x00fb, B:29:0x0102, B:32:0x0114, B:34:0x011c, B:36:0x0122, B:37:0x0126, B:45:0x0156, B:38:0x0129, B:40:0x012f, B:42:0x0135, B:43:0x013a, B:46:0x0179, B:51:0x0189, B:53:0x0191, B:55:0x0199, B:57:0x019f, B:58:0x01a3, B:63:0x01c8, B:69:0x01fc, B:71:0x0204, B:73:0x020c, B:75:0x0212, B:79:0x023b, B:76:0x021a, B:78:0x0220, B:59:0x01a6, B:61:0x01ac, B:22:0x00d4), top: B:84:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public void SendMediaInforToCan() {
        int i;
        int length;
        String validModeArtistAllInfor;
        int i2;
        int length2;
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
                int hourFromPosition = getHourFromPosition(mApp.getEvtService().getValidCurTime());
                if (this.mAirSupplierID == 18) {
                    byte[] bArr = {-64, 8, 8, 33, 0, 0, 0, 0, 0, 0};
                    if (validMode == 7) {
                        bArr[2] = 11;
                        bArr[3] = 0;
                    } else if (validMode == 10) {
                        bArr[2] = 3;
                    }
                    bArr[4] = (byte) validCurTrack;
                    bArr[5] = (byte) validTotTrack;
                    bArr[6] = 0;
                    bArr[7] = (byte) hourFromPosition;
                    bArr[8] = (byte) minFromPosition;
                    bArr[9] = (byte) secFromPosition;
                    SendCmdLstToCanbus(bArr);
                    return;
                }
                if (validMode == 7) {
                    SendCmdLstToCanbus(new byte[]{-64, 8, 11, -1, 0, 0, 0, 0, 0, 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{-64, 8, 8, -1, 0, 0, 0, 0, 0, 0});
                }
                String validModeTitleAllInfor = mApp.getEvtService().getValidModeTitleAllInfor();
                if (validMode == 7) {
                    validModeTitleAllInfor = this.btSong;
                }
                String str = "";
                if (validModeTitleAllInfor == null) {
                    validModeTitleAllInfor = "";
                }
                boolean zEquals = this.mStrTitleOld.equals(validModeTitleAllInfor);
                String str2 = EnvironmentCompat.MEDIA_UNKNOWN;
                int length3 = 14;
                if (!zEquals) {
                    this.mStrTitleOld = validModeTitleAllInfor;
                    if (validModeTitleAllInfor.length() > 0 && validModeTitleAllInfor.length() <= 14) {
                        length2 = validModeTitleAllInfor.length();
                    } else {
                        if (validModeTitleAllInfor.length() <= 14) {
                            validModeTitleAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                            i2 = 14;
                        } else if (this.mAirSupplierID == 25) {
                            length2 = validModeTitleAllInfor.length();
                        } else {
                            validModeTitleAllInfor = validModeTitleAllInfor.substring(0, 12) + "..";
                            length2 = validModeTitleAllInfor.length();
                        }
                        byte[] bArr2 = new byte[i2 + 3];
                        bArr2[0] = 112;
                        bArr2[1] = (byte) ((validModeTitleAllInfor.length() * 2) + 1);
                        bArr2[2] = 17;
                        ArrayCopyUtil.arraycopy(stringToUnicode0(validModeTitleAllInfor), 0, bArr2, 3, validModeTitleAllInfor.length() * 2);
                        SendCmdLstToCanbus(bArr2);
                    }
                    i2 = length2 * 2;
                    byte[] bArr3 = new byte[i2 + 3];
                    bArr3[0] = 112;
                    bArr3[1] = (byte) ((validModeTitleAllInfor.length() * 2) + 1);
                    bArr3[2] = 17;
                    ArrayCopyUtil.arraycopy(stringToUnicode0(validModeTitleAllInfor), 0, bArr3, 3, validModeTitleAllInfor.length() * 2);
                    SendCmdLstToCanbus(bArr3);
                }
                String validModeAblumAllInfor = mApp.getEvtService().getValidModeAblumAllInfor();
                if (validMode == 7) {
                    validModeAblumAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                if (validModeAblumAllInfor == null) {
                    validModeAblumAllInfor = "";
                }
                if (this.mStrAblumOld.equals(validModeAblumAllInfor)) {
                    return;
                }
                this.mStrAblumOld = validModeAblumAllInfor;
                if (validModeAblumAllInfor.length() > 0 && validModeAblumAllInfor.length() <= 14) {
                    length = validModeAblumAllInfor.length();
                } else {
                    if (validModeAblumAllInfor.length() > 14) {
                        validModeAblumAllInfor = validModeAblumAllInfor.substring(0, 12) + "..";
                        length = validModeAblumAllInfor.length();
                    } else {
                        validModeAblumAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                        i = 14;
                    }
                    byte[] bArr4 = new byte[i + 3];
                    bArr4[0] = 113;
                    bArr4[1] = (byte) ((validModeAblumAllInfor.length() * 2) + 1);
                    bArr4[2] = 17;
                    ArrayCopyUtil.arraycopy(stringToUnicode0(validModeAblumAllInfor), 0, bArr4, 3, validModeAblumAllInfor.length() * 2);
                    SendCmdLstToCanbus(bArr4);
                    validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                    if (validMode == 7) {
                        validModeArtistAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                    }
                    if (validModeArtistAllInfor == null) {
                        str = validModeArtistAllInfor;
                    }
                    if (this.mStrArtistOld.equals(str)) {
                    }
                    this.mStrArtistOld = str;
                    if (str.length() <= 0 && str.length() <= 14) {
                        length3 = str.length() * 2;
                        str2 = str;
                    } else if (str.length() > 14) {
                        str2 = str.substring(0, 12) + "..";
                        length3 = str2.length() * 2;
                    }
                    byte[] bArr5 = new byte[length3 + 3];
                    bArr5[0] = 114;
                    bArr5[1] = (byte) ((str2.length() * 2) + 1);
                    bArr5[2] = 17;
                    ArrayCopyUtil.arraycopy(stringToUnicode0(str2), 0, bArr5, 3, str2.length() * 2);
                    SendCmdLstToCanbus(bArr5);
                }
                i = length * 2;
                byte[] bArr6 = new byte[i + 3];
                bArr6[0] = 113;
                bArr6[1] = (byte) ((validModeAblumAllInfor.length() * 2) + 1);
                bArr6[2] = 17;
                ArrayCopyUtil.arraycopy(stringToUnicode0(validModeAblumAllInfor), 0, bArr6, 3, validModeAblumAllInfor.length() * 2);
                SendCmdLstToCanbus(bArr6);
                validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                if (validMode == 7) {
                    validModeArtistAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                if (validModeArtistAllInfor == null) {
                    str = validModeArtistAllInfor;
                }
                if (this.mStrArtistOld.equals(str)) {
                    this.mStrArtistOld = str;
                    if (str.length() <= 0) {
                        if (str.length() > 14) {
                            str2 = str.substring(0, 12) + "..";
                            length3 = str2.length() * 2;
                        }
                    } else if (str.length() > 14) {
                        str2 = str.substring(0, 12) + "..";
                        length3 = str2.length() * 2;
                    }
                    byte[] bArr7 = new byte[length3 + 3];
                    bArr7[0] = 114;
                    bArr7[1] = (byte) ((str2.length() * 2) + 1);
                    bArr7[2] = 17;
                    ArrayCopyUtil.arraycopy(stringToUnicode0(str2), 0, bArr7, 3, str2.length() * 2);
                    SendCmdLstToCanbus(bArr7);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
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

    public void OnStartActivity() {
        Log.i(TAG, "OnStartActivity mCarType = " + this.mCarType + ", mLogoType = " + this.mLogoType);
        EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.TOYOTA_CAR_CLASS_NAME);
    }

    public boolean needSaveAmpInfo() {
        int i = this.mCustomerType;
        if (i != 13 && i != 60 && i != 52) {
            return false;
        }
        int i2 = this.mLogoType;
        return i2 == 23 || i2 == 21 || i2 == 22 || i2 == 169 || i2 == 168 || i2 == 167 || i2 == 166 || i2 == 25 || i2 == 24 || i2 == 43 || i2 == 42 || i2 == 74 || i2 == 73 || i2 == 75 || i2 == 255 || i2 == 239 || i2 == 174 || i2 == 175 || i2 == 226 || i2 == 227 || i2 == 84 || i2 == 85 || i2 == 44 || i2 == 234 || i2 == 233 || this.mCarType == 267;
    }

    public void sendTouchPosTangDu(int x, int y, int downUpState) {
        SendCmdLstToCanbus(new byte[]{-123, 3, (byte) (x & 255), (byte) (y & 255), (byte) (downUpState & 255)});
    }

    public void sendTouchPosXinpu(int x, int y, int downUpState) {
        if (downUpState == 1) {
            return;
        }
        SendCmdLstToCanbus(new byte[]{-123, 5, (byte) ((x >> 8) & 255), (byte) (x & 255), (byte) ((y >> 8) & 255), (byte) (y & 255), 0});
    }

    public void setCarVolToCan(int iKey, byte ikeyState) {
        int i;
        int i2 = this.mCarType;
        if (i2 == 231 || i2 == 246 || (i = this.mLogoType) == 214 || i == 253) {
            if (ikeyState == 1) {
                int i3 = m_stBasicInfo.iMainVol;
                this.iVol = i3;
                if (iKey == 2) {
                    int i4 = i3 + 1;
                    this.iVol = i4;
                    if (i4 > 63) {
                        this.iVol = 63;
                        return;
                    }
                    return;
                }
                if (iKey == 3) {
                    int i5 = i3 - 1;
                    this.iVol = i5;
                    if (i5 < 0) {
                        this.iVol = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if (ikeyState != 2) {
                if (ikeyState == 0) {
                    if (iKey == 2 || iKey == 3) {
                        sendCarAmpMainVolTD(this.iVol);
                        return;
                    }
                    return;
                }
                return;
            }
            int i6 = m_stBasicInfo.iMainVol;
            this.iVol = i6;
            if (iKey == 2) {
                int i7 = i6 + 1;
                this.iVol = i7;
                if (i7 > 63) {
                    this.iVol = 63;
                }
                sendCarAmpMainVolTD(this.iVol);
                return;
            }
            if (iKey == 3) {
                int i8 = i6 - 1;
                this.iVol = i8;
                if (i8 < 0) {
                    this.iVol = 0;
                }
                sendCarAmpMainVolTD(this.iVol);
                return;
            }
            return;
        }
        if (ikeyState != 1 && ikeyState != 2) {
            if (ikeyState == 0) {
                if ((i == 35 || i == 33 || i == 34 || i == 37 || i == 36) && this.mAirSupplierID == 11) {
                    sendINFITICarKey(this.iHostBtnKey, (byte) 0);
                    return;
                }
                return;
            }
            return;
        }
        if (iKey == 2) {
            this.iHostBtnKey = 11;
        } else if (iKey == 3) {
            this.iHostBtnKey = 12;
        } else if (iKey == 4 || iKey == 1) {
            this.iHostBtnKey = 7;
        }
        if (i == 35 || i == 33 || i == 34 || i == 37 || i == 36) {
            int i9 = this.mAirSupplierID;
            if (i9 == 11) {
                sendINFITICarKey(this.iHostBtnKey, (byte) 1);
                return;
            }
            if (iKey == 2) {
                if (i9 == 11) {
                    return;
                }
                sendCarKey(32);
                return;
            }
            if (iKey == 3) {
                if (i9 == 11) {
                    return;
                }
                sendCarKey(33);
            } else {
                if (iKey == 4) {
                    if (i9 == 11) {
                        return;
                    }
                    sendCarKey(1);
                    sendCarKey(0);
                    return;
                }
                if (iKey != 1 || i9 == 11) {
                    return;
                }
                sendCarKey(1);
                sendCarKey(0);
            }
        }
    }

    public void sendCarAmpMainVolTD(int iVol) {
        SendCmdLstToCanbus(new byte[]{-124, 2, 7, (byte) iVol});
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
            message.what = CamryCan.MSG_REFRESH_COMPASS;
            CamryCan.this.mHandler.sendMessage(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAirWindModeAnimStart(int delaytime) {
        this.mHandler.removeMessages(4169);
        this.mHandler.sendEmptyMessageDelayed(4169, delaytime);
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
        } else {
            setImageButtonColor(imageButton, ContextCompat.getColor(this.mContext, getThemeColors(bBtnSelect)));
        }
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
        if (this.mCustomerType != 53 || this.mUINumber != 137) {
            if (bSelect) {
                return this.mNightMode ? R.color.color_airBtn_select_night : R.color.color_airBtn_select;
            }
            return this.mNightMode ? R.color.color_airBtn_normal_night : R.color.color_airBtn_normal;
        }
        if (bSelect) {
            return R.color.color_airBtn_select_siyi_ui4;
        }
        boolean z = this.mNightMode;
        return R.color.color_airBtn_normal_siyi;
    }

    public SpannableString changTextsize(String value) {
        SpannableString spannableString = new SpannableString(value);
        if (value.contains(".")) {
            spannableString.setSpan(new RelativeSizeSpan(0.6f), value.indexOf("."), value.length(), 33);
        }
        return spannableString;
    }

    public void setRearAirShowHide() {
        RelativeLayout relativeLayout = this.mlytHighLanderRearAir;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() == 8) {
                WgtSetShowHide(R.id.btnRearAir, false);
                WgtSetShowHide(R.id.layFrontFanShow, false);
                WgtSetShowHide(R.id.tvFrontSeatControl, false);
                WgtSetShowHide(R.id.layLeftFrontFanShow, false);
                WgtSetShowHide(R.id.layRightFrontFanShow, false);
                WgtSetShowHide(R.id.layFrontAutoShow, false);
                this.mlytHighLanderRearAir.setVisibility(0);
                return;
            }
            WgtSetShowHide(R.id.btnRearAir, true);
            WgtSetShowHide(R.id.layFrontFanShow, true);
            WgtSetShowHide(R.id.tvFrontSeatControl, true);
            WgtSetShowHide(R.id.layLeftFrontFanShow, true);
            WgtSetShowHide(R.id.layRightFrontFanShow, true);
            WgtSetShowHide(R.id.layFrontAutoShow, true);
            this.mlytHighLanderRearAir.setVisibility(8);
        }
    }

    private void initSVGA() {
        SVGAImageView sVGAImageView = this.mSvgaCarAirBlow;
        if (sVGAImageView != null) {
            if (this.mSvgaParser == null) {
                SVGAParser sVGAParser = new SVGAParser(this.mContext);
                this.mSvgaParser = sVGAParser;
                sVGAParser.decodeFromAssets("carair_blow.svga", new SVGAParser.ParseCompletion() { // from class: com.szchoiceway.canbus.FengTian.CamryCan.5
                    @Override // com.opensource.svgaplayer.SVGAParser.ParseCompletion
                    public void onComplete(SVGAVideoEntity videoItem) {
                        Log.i(CamryCan.TAG, "onComplete: ");
                        CamryCan.this.mSvgaDrawable = new SVGADrawable(videoItem);
                        CamryCan.this.mSvgaCarAirBlow.setImageDrawable(CamryCan.this.mSvgaDrawable);
                        CamryCan.this.mSvgaCarAirBlow.startAnimation();
                    }

                    @Override // com.opensource.svgaplayer.SVGAParser.ParseCompletion
                    public void onError() {
                        Log.i(CamryCan.TAG, "onError: ");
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
}
