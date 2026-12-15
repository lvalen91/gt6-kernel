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
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.ChUIUtil;
import com.szchoiceway.utils.MultipleUtils;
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
public class TacomaCan extends View implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener, CanbusRecDataService.OnCanProcessCmd {
    public static final byte CAM_RADAR_INFO_CMD = 3;
    public static final byte CAN_408_CAR_STATUS_CMD = 56;
    public static final byte CAN_AIR_INFO_CMD = 41;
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
    private static final String TAG = "TacomaCan";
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
    private int mBTConnectState;
    private int mBTstateOld;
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
    private float mCurPosX;
    private float mCurPosY;
    private int mCustomerType;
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
    private int mSystemTitleHeight;
    private SparseArray<View> mSysuiBtnList;
    private TacomaClickEvent mTacomaClickEvt;
    private String mTopActClassName;
    private int mTundraYear;
    private int mUINumber;
    private int mUserHeight;
    private MediaInfoView mVwMediaInfo;
    private int mWidth;
    public int mWidthPixels;
    int mX;
    private byte[] mXBSAirData;
    private byte[] mXBSAirDataOld;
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

    static /* synthetic */ int access$22608(TacomaCan tacomaCan) {
        int i = tacomaCan.mCheckAirDataCount;
        tacomaCan.mCheckAirDataCount = i + 1;
        return i;
    }

    static /* synthetic */ int access$2908() {
        int i = receive_can_key_time;
        receive_can_key_time = i + 1;
        return i;
    }

    public static PowerEntity getpowerEntity() {
        return powerEntity;
    }

    public TacomaCan(Context context) {
        int i;
        int i2;
        super(context);
        this.mSysuiBtnList = new SparseArray<>();
        this.mProcessHandler = null;
        this.mVwMediaInfo = null;
        this.mTacomaClickEvt = new TacomaClickEvent();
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
        this.mMyTouchEvt = new View.OnTouchListener() { // from class: com.szchoiceway.canbus.FengTian.TacomaCan.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                int action = event.getAction();
                if (action == 0) {
                    TacomaCan.this.mPosX = event.getX();
                    TacomaCan.this.mPosY = event.getY();
                    return false;
                }
                if (action != 1) {
                    if (action != 2) {
                        return false;
                    }
                    TacomaCan.this.mCurPosX = event.getX();
                    TacomaCan.this.mCurPosY = event.getY();
                    return false;
                }
                TacomaCan.this.mCurPosX = event.getX();
                TacomaCan.this.mCurPosY = event.getY();
                Log.i(TacomaCan.TAG, "mCarAirView mCurPosX = " + TacomaCan.this.mCurPosX + ", mCurPosY = " + TacomaCan.this.mCurPosY);
                if (TacomaCan.this.mCurPosY - TacomaCan.this.mPosY > 0.0f && Math.abs(TacomaCan.this.mCurPosY - TacomaCan.this.mPosY) > 250.0f) {
                    Log.i(TacomaCan.TAG, "向下滑動");
                    if (!TacomaCan.this.mIsCarAirShow) {
                        return false;
                    }
                    TacomaCan.this.mHandler.removeMessages(4097);
                    TacomaCan.this.mHandler.sendEmptyMessageDelayed(4097, 0L);
                    return false;
                }
                if (TacomaCan.this.mCurPosY - TacomaCan.this.mPosY < 0.0f && Math.abs(TacomaCan.this.mCurPosY - TacomaCan.this.mPosY) > 250.0f) {
                    Log.i(TacomaCan.TAG, "向上滑动");
                    return false;
                }
                if (TacomaCan.this.mCurPosX - TacomaCan.this.mPosX > 0.0f && Math.abs(TacomaCan.this.mCurPosX - TacomaCan.this.mPosX) > 250.0f) {
                    Log.i(TacomaCan.TAG, "向右滑动");
                    return false;
                }
                if (TacomaCan.this.mCurPosX - TacomaCan.this.mPosX >= 0.0f || Math.abs(TacomaCan.this.mCurPosX - TacomaCan.this.mPosX) <= 250.0f) {
                    return false;
                }
                Log.i(TacomaCan.TAG, "向左滑动");
                return false;
            }
        };
        this.iHostBtnKey = 0;
        this.mCheckAirDataCount = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.TacomaCan.4
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                byte mainVolval;
                int i3;
                int i4 = msg.what;
                if (i4 == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    if (messageObtainMessage.arg2 == 1) {
                        TacomaCan.this.sendBuickCarKey(msg.arg1, (byte) 2);
                    } else {
                        TacomaCan.this.sendBuickAirkey(msg.arg1, (byte) 2);
                    }
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                    return;
                }
                if (i4 == TacomaCan.WHAT_REAR_AIR_DATA) {
                    TacomaCan.this.OnRefreshRearCanAirInfo();
                    return;
                }
                if (i4 == TacomaCan.WHAT_HIDE_AIR_WND) {
                    Log.i(TacomaCan.TAG, "Hide Air Wnd");
                    return;
                }
                if (i4 != TacomaCan.WHAT_VOL_CHANGE) {
                    switch (i4) {
                        case 4096:
                            if (TacomaCan.this.mCarType != 1230 && TacomaCan.this.mCarType != 1240 && TacomaCan.this.mCarType != 51 && TacomaCan.this.mCarType != 52) {
                                if (TacomaCan.this.mCarType != 31 && TacomaCan.this.mCarType != 30) {
                                    if (TacomaCan.this.mCarType == 174 || TacomaCan.this.mCarType == 175) {
                                        if (TacomaCan.this.mAirSupplierID == 8) {
                                            byte[] bArr = (byte[]) msg.obj;
                                            if (bArr == null) {
                                                TacomaCan.this.refreshCamryAirInfor();
                                            } else {
                                                TacomaCan.this.refreshCamryAirInfor(bArr);
                                                TacomaCan.this.refreshCamryAirInfor();
                                            }
                                        } else {
                                            TacomaCan.this.OnRefreshCanAirInfo();
                                        }
                                    } else if (TacomaCan.this.mCarType != 80 && TacomaCan.this.mCarType != 81) {
                                        if (TacomaCan.this.mAirSupplierID != 12 || (TacomaCan.this.mLogoType != 136 && TacomaCan.this.mLogoType != 138 && TacomaCan.this.mLogoType != 137 && TacomaCan.this.mLogoType != 182 && TacomaCan.this.mLogoType != 183)) {
                                            if (TacomaCan.this.mAirSupplierID != 8 || (TacomaCan.this.mLogoType != 126 && TacomaCan.this.mLogoType != 127)) {
                                                if (TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 17 || TacomaCan.this.mAirSupplierID == 18 || TacomaCan.this.mAirSupplierID == 25 || ((TacomaCan.this.mAirSupplierID == 11 && (TacomaCan.this.mCarType == 277 || TacomaCan.this.mCarType == 333 || TacomaCan.this.mCarType == 339)) || TacomaCan.this.mAirSupplierID == 14 || (TacomaCan.this.mAirSupplierID == 11 && TacomaCan.this.mCarType == 72))) {
                                                    TacomaCan.this.OnRefreshCanAirInfo();
                                                } else {
                                                    byte[] bArr2 = (byte[]) msg.obj;
                                                    if (bArr2 == null) {
                                                        TacomaCan.this.refreshCamryAirInfor();
                                                    } else {
                                                        TacomaCan.this.refreshCamryAirInfor(bArr2);
                                                        TacomaCan.this.refreshCamryAirInfor();
                                                    }
                                                }
                                            } else {
                                                TacomaCan.this.OnRefreshCanAirInfo();
                                            }
                                        } else {
                                            TacomaCan.this.OnRefreshCanAirInfo();
                                        }
                                    } else {
                                        TacomaCan.this.OnRefreshCanAirInfo();
                                    }
                                } else {
                                    byte[] bArr3 = (byte[]) msg.obj;
                                    if (bArr3 == null) {
                                        if (TacomaCan.this.mAirSupplierID == 11) {
                                            TacomaCan.this.refreshCamryAirInfor();
                                        } else {
                                            TacomaCan.this.refreshQx50CarAirInfor();
                                        }
                                    } else if (TacomaCan.this.mAirSupplierID == 11) {
                                        TacomaCan.this.refreshCamryAirInfor(bArr3);
                                        TacomaCan.this.refreshCamryAirInfor();
                                    } else {
                                        TacomaCan.this.refreshQx50CarAirInfor(bArr3);
                                        TacomaCan.this.refreshQx50CarAirInfor();
                                    }
                                }
                                break;
                            } else if (((byte[]) msg.obj) == null) {
                            }
                            break;
                        case 4097:
                            Log.i(TacomaCan.TAG, "WHAT_AUTO_EXIT");
                            TacomaCan.this.hideCarAirWnd();
                            break;
                        case 4098:
                            TacomaCan.this.sendAirKey(0);
                            break;
                        case 4099:
                            TacomaCan.this.showCarAirWnd();
                            break;
                        case 4100:
                            TacomaCan.this.checkTopActivtyChange();
                            break;
                        case 4101:
                            View unused = TacomaCan.this.mCarAirView;
                            break;
                        case 4102:
                            TacomaCan.this.updateCarAirWnd();
                            break;
                        case 4103:
                            TacomaCan.this.checkTopActivtySrcChange();
                            break;
                        default:
                            switch (i4) {
                                case 4146:
                                    if (TacomaCan.this.mCarType == 174 || TacomaCan.this.mCarType == 175) {
                                        if (TacomaCan.this.mAirSupplierID == 8) {
                                            TacomaCan.this.sendOldCrownAmp();
                                        } else {
                                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                        }
                                    }
                                    if (TacomaCan.this.mCarType == 80 || TacomaCan.this.mCarType == 81) {
                                        TacomaCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                    }
                                    if (TacomaCan.this.mLogoType == 75 || TacomaCan.this.mLogoType == 74 || TacomaCan.this.mLogoType == 73) {
                                        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                        intent.putExtra(EventUtils.CAR_DOOR_DATA, TacomaCan.mbyDoorData);
                                        TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                        TacomaCan.this.mHandler.removeMessages(4146);
                                    }
                                    if (TacomaCan.this.mAirSupplierID == 11 && (TacomaCan.this.mLogoType == 35 || TacomaCan.this.mLogoType == 33 || TacomaCan.this.mLogoType == 34 || TacomaCan.this.mLogoType == 37 || TacomaCan.this.mLogoType == 36)) {
                                        Intent intent2 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                        intent2.putExtra(EventUtils.CAR_DOOR_DATA, TacomaCan.mbyDoorData);
                                        TacomaCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                        Log.i(TacomaCan.TAG, "handleMessage: mLogoType");
                                        TacomaCan.this.mHandler.removeMessages(4146);
                                    }
                                    if (!TacomaCan.this.mIsXFYCanBox) {
                                        if (TacomaCan.this.mCarType != 1700 && TacomaCan.this.mCarType != 1710) {
                                            Intent intent3 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                            intent3.putExtra(EventUtils.CAR_DOOR_DATA, TacomaCan.mbyDoorData);
                                            TacomaCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                        }
                                        if (TacomaCan.this.mCarType != 1230 && TacomaCan.this.mCarType != 1240 && TacomaCan.this.mCarType != 31 && TacomaCan.this.mCarType != 30 && TacomaCan.this.mCarType != 51 && TacomaCan.this.mCarType != 52) {
                                            if ((TacomaCan.this.mCarType != 174 && TacomaCan.this.mCarType != 175) || TacomaCan.this.mAirSupplierID != 8) {
                                                if (TacomaCan.this.mCarType != 92 && TacomaCan.this.mCarType != 93) {
                                                    TacomaCan.this.mHandler.removeMessages(4146);
                                                } else {
                                                    TacomaCan.this.sendQToCan((byte) 48, (byte) 0);
                                                    TacomaCan.this.mHandler.removeMessages(4146);
                                                }
                                                break;
                                            }
                                        }
                                    } else {
                                        if (TacomaCan.this.mCarType != 23 && TacomaCan.this.mCarType != 21) {
                                            if (TacomaCan.this.mCarType != 92 && TacomaCan.this.mCarType != 93) {
                                                if (TacomaCan.this.mAirSupplierID == 5 && (TacomaCan.this.mCarType == 126 || TacomaCan.this.mCarType == 127 || TacomaCan.this.mCarType == 198)) {
                                                    Intent intent4 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                                    intent4.putExtra(EventUtils.CAR_DOOR_DATA, TacomaCan.mbyDoorData);
                                                    TacomaCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                                                    TacomaCan.this.mHandler.removeMessages(4146);
                                                }
                                            } else {
                                                Intent intent5 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                                intent5.putExtra(EventUtils.CAR_DOOR_DATA, TacomaCan.mbyDoorData);
                                                TacomaCan.this.mContext.sendBroadcastAsUser(intent5, UserHandle.ALL);
                                                if (TacomaCan.mApp != null && TacomaCan.mApp.getEvtService() != null) {
                                                    try {
                                                        TacomaCan.mApp.getEvtService().getCanVer();
                                                    } catch (RemoteException e) {
                                                        e.printStackTrace();
                                                    }
                                                }
                                                TacomaCan.this.sendQToCan((byte) 48, (byte) 0);
                                                TacomaCan.this.sendQToCan((byte) 83, (byte) 0);
                                                TacomaCan.this.mHandler.removeMessages(4146);
                                            }
                                        } else {
                                            Intent intent6 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                            intent6.putExtra(EventUtils.CAR_DOOR_DATA, TacomaCan.mbyDoorData);
                                            TacomaCan.this.mContext.sendBroadcastAsUser(intent6, UserHandle.ALL);
                                            TacomaCan.this.sendQToCan((byte) 36, (byte) 0);
                                            TacomaCan.this.sendQToCan((byte) 48, (byte) 0);
                                            TacomaCan.this.sendQToCan((byte) 85, (byte) 0);
                                            TacomaCan.this.mHandler.removeMessages(4146);
                                        }
                                        if (TacomaCan.this.mCarType == 43 || TacomaCan.this.mCarType == 42 || TacomaCan.this.mCarType == 277) {
                                            Intent intent7 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                            intent7.putExtra(EventUtils.CAR_DOOR_DATA, TacomaCan.mbyDoorData);
                                            TacomaCan.this.mContext.sendBroadcastAsUser(intent7, UserHandle.ALL);
                                            TacomaCan.this.mHandler.removeMessages(4146);
                                        }
                                        break;
                                    }
                                    break;
                                case TacomaCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                                    try {
                                        if (TacomaCan.mApp != null && TacomaCan.mApp.getEvtService() != null) {
                                            if (TacomaCan.mApp.getEvtService().IsBackCarConneted()) {
                                                if (TacomaCan.this.mCarType == 103 || TacomaCan.this.mCarType == 104) {
                                                    TacomaCan.this.sendQToCan((byte) 38, (byte) 0);
                                                } else {
                                                    TacomaCan.this.sendQToCan((byte) 41, (byte) 0);
                                                }
                                                if (TacomaCan.this.mAirSupplierID != 0) {
                                                    TacomaCan.this.mHandler.removeMessages(TacomaCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                                                    TacomaCan.this.mHandler.sendEmptyMessageDelayed(TacomaCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                                                }
                                            } else {
                                                if (TacomaCan.this.mAirSupplierID == 12) {
                                                    TacomaCan.this.sendQToCan((byte) 65, (byte) 2);
                                                    TacomaCan.this.sendQToCan((byte) 65, (byte) 3);
                                                }
                                                if (TacomaCan.this.mAirSupplierID != 0) {
                                                    TacomaCan.this.mHandler.removeMessages(TacomaCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                                                    TacomaCan.this.mHandler.sendEmptyMessageDelayed(TacomaCan.WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
                                                }
                                            }
                                        }
                                    } catch (RemoteException e2) {
                                        e2.printStackTrace();
                                    }
                                    if (TacomaCan.this.mCheckAirDataCount < 10) {
                                        TacomaCan.access$22608(TacomaCan.this);
                                        if (TacomaCan.this.mAirSupplierID == 11 && (TacomaCan.this.mCarType == 31 || TacomaCan.this.mCarType == 30)) {
                                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{-112, 2, 85, 0});
                                        }
                                        if (TacomaCan.this.mAirSupplierID == 8 && (TacomaCan.this.mCarType == 127 || TacomaCan.this.mCarType == 126)) {
                                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                        }
                                    }
                                    if (TacomaCan.bFirstPowerOn) {
                                        boolean unused2 = TacomaCan.bFirstPowerOn = false;
                                        TacomaCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                        if (TacomaCan.this.mAirSupplierID == 11 && (TacomaCan.this.mCarType == 31 || TacomaCan.this.mCarType == 30)) {
                                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                            Log.i(TacomaCan.TAG, "bFirstPowerOn SendCmdLstToCanbus 0x81, 0x01, 0x01");
                                            TacomaCan.this.sendQToCan((byte) 120, (byte) 0);
                                        }
                                        if (TacomaCan.this.mAirSupplierID == 8) {
                                            byte[] bArr4 = new byte[6];
                                            bArr4[0] = -1;
                                            bArr4[1] = 85;
                                            bArr4[2] = -114;
                                            bArr4[3] = 1;
                                            if (TacomaCan.this.mLogoType != 148) {
                                                if (TacomaCan.this.mLogoType != 157) {
                                                    if (TacomaCan.this.mLogoType != 158) {
                                                        if (TacomaCan.this.mLogoType == 175 || TacomaCan.this.mLogoType == 174) {
                                                            bArr4[4] = 27;
                                                            bArr4[5] = (byte) (bArr4[2] + bArr4[3] + bArr4[4]);
                                                            TacomaCan.this.sendCanbusData(bArr4);
                                                        }
                                                    } else {
                                                        bArr4[4] = 29;
                                                        bArr4[5] = (byte) (bArr4[2] + bArr4[3] + bArr4[4]);
                                                        TacomaCan.this.sendCanbusData(bArr4);
                                                    }
                                                } else {
                                                    bArr4[4] = 28;
                                                    bArr4[5] = (byte) (bArr4[2] + bArr4[3] + bArr4[4]);
                                                    TacomaCan.this.sendCanbusData(bArr4);
                                                }
                                            } else {
                                                bArr4[4] = 30;
                                                bArr4[5] = (byte) (bArr4[2] + bArr4[3] + bArr4[4]);
                                                TacomaCan.this.sendCanbusData(bArr4);
                                            }
                                            Log.i(TacomaCan.TAG, "handleMessage: bydata" + EventUtils.bytesToHexString(bArr4));
                                        }
                                        if (TacomaCan.this.mAirSupplierID == 0 && (TacomaCan.this.mLogoType == 33 || TacomaCan.this.mLogoType == 34 || TacomaCan.this.mLogoType == 35 || TacomaCan.this.mLogoType == 31 || TacomaCan.this.mLogoType == 30 || TacomaCan.this.mLogoType == 32 || TacomaCan.this.mLogoType == 40 || TacomaCan.this.mLogoType == 41)) {
                                            byte[] bArr5 = new byte[6];
                                            bArr5[0] = -1;
                                            bArr5[1] = 85;
                                            bArr5[2] = -114;
                                            bArr5[3] = 1;
                                            if (TacomaCan.this.mLogoType == 35) {
                                                bArr5[4] = 35;
                                            } else if (TacomaCan.this.mLogoType == 33) {
                                                bArr5[4] = 33;
                                            } else if (TacomaCan.this.mLogoType == 34) {
                                                bArr5[4] = 34;
                                            } else if (TacomaCan.this.mLogoType == 40) {
                                                if (TacomaCan.this.mInfinintFx35Year == 1) {
                                                    bArr5[4] = 45;
                                                } else if (TacomaCan.this.mInfinintFx35Year == 2) {
                                                    bArr5[4] = 56;
                                                } else {
                                                    bArr5[4] = 46;
                                                }
                                            } else if (TacomaCan.this.mLogoType == 32) {
                                                if (TacomaCan.this.mInfinitiYear == 1) {
                                                    bArr5[4] = 45;
                                                } else {
                                                    bArr5[4] = 24;
                                                }
                                            } else if (TacomaCan.this.mLogoType == 30) {
                                                bArr5[4] = 25;
                                            } else if (TacomaCan.this.mLogoType == 31) {
                                                bArr5[4] = 26;
                                            } else if (TacomaCan.this.mLogoType == 41) {
                                                bArr5[4] = 59;
                                            }
                                            bArr5[5] = (byte) (bArr5[2] + bArr5[3] + bArr5[4]);
                                            if (TacomaCan.this.mLogoType == 40 || TacomaCan.this.mLogoType == 32 || TacomaCan.this.mLogoType == 31 || TacomaCan.this.mLogoType == 30 || TacomaCan.this.mLogoType == 41) {
                                                TacomaCan.this.sendCanbusDataOther(bArr5);
                                            } else {
                                                TacomaCan.this.sendCanbusData(bArr5);
                                            }
                                            Log.i(TacomaCan.TAG, "handleMessage: bydata" + EventUtils.bytesToHexString(bArr5));
                                        }
                                        if (TacomaCan.this.mAirSupplierID == 11) {
                                            int recordInteger = TacomaCan.this.mProvider != null ? TacomaCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_ORIGINAL_CAR_AUX, 1) : 1;
                                            byte[] bArr6 = {-30, 3, 0, 0, 0};
                                            if (TacomaCan.this.mLogoType == 33) {
                                                bArr6[2] = 82;
                                                if (TacomaCan.this.mInfinitiYear == 1) {
                                                    bArr6[3] = 2;
                                                } else if (TacomaCan.this.mInfinitiYear == 2) {
                                                    bArr6[3] = 6;
                                                } else {
                                                    bArr6[3] = 0;
                                                }
                                            } else if (TacomaCan.this.mLogoType == 35) {
                                                bArr6[2] = 82;
                                                if (TacomaCan.this.mInfinitiYear == 1) {
                                                    bArr6[3] = 3;
                                                } else if (TacomaCan.this.mInfinitiYear == 2) {
                                                    bArr6[3] = 4;
                                                } else {
                                                    bArr6[3] = 1;
                                                }
                                            } else if (TacomaCan.this.mLogoType == 34) {
                                                bArr6[2] = 82;
                                                if (TacomaCan.this.mInfinitiYear == 2) {
                                                    bArr6[3] = 5;
                                                }
                                            } else if (TacomaCan.this.mLogoType == 36) {
                                                bArr6[2] = 83;
                                                if (TacomaCan.this.mInfinitiYear == 1) {
                                                    bArr6[3] = 3;
                                                } else {
                                                    bArr6[3] = 0;
                                                }
                                            } else if (TacomaCan.this.mLogoType == 37) {
                                                bArr6[2] = 83;
                                                if (TacomaCan.this.mInfinitiYear == 1) {
                                                    bArr6[3] = 2;
                                                } else {
                                                    bArr6[3] = 1;
                                                }
                                            }
                                            bArr6[4] = (byte) recordInteger;
                                            TacomaCan.this.SendCmdLstToCanbus(bArr6);
                                            byte[] bArr7 = {-48, 1, 0};
                                            if (TacomaCan.this.bYouTaiCarNew) {
                                                bArr7[2] = 1;
                                            }
                                            TacomaCan.this.SendCmdLstToCanbus(bArr7);
                                        } else {
                                            byte[] bArr8 = {-30, 1, 0};
                                            if (TacomaCan.this.mCarType != 42 && TacomaCan.this.mCarType != 43) {
                                                if (TacomaCan.this.mCarType == 277 || TacomaCan.this.mCarType == 333 || TacomaCan.this.mCarType == 339) {
                                                    if (TacomaCan.this.mCarYear == 1) {
                                                        bArr8[2] = 17;
                                                    } else {
                                                        bArr8[2] = 80;
                                                    }
                                                } else if (TacomaCan.this.mAirSupplierID != 11 || TacomaCan.this.mCarType != 72) {
                                                    if (TacomaCan.this.mLogoType == 147) {
                                                        bArr8[2] = 14;
                                                    } else if (TacomaCan.this.mLogoType == 44) {
                                                        if (TacomaCan.this.mRuiZhiCarType == 1) {
                                                            bArr8[2] = 3;
                                                        } else {
                                                            bArr8[2] = 1;
                                                        }
                                                    } else if (TacomaCan.this.mCarType != 73 && TacomaCan.this.mCarType != 74 && TacomaCan.this.mCarType != 75) {
                                                        if (TacomaCan.this.mCarType == 21 || TacomaCan.this.mCarType == 168 || TacomaCan.this.mCarType == 24) {
                                                            if (((TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 18) && TacomaCan.this.mLogoType == 24) || TacomaCan.this.mCarYear == 1) {
                                                                bArr8[2] = 19;
                                                            } else {
                                                                bArr8[2] = 6;
                                                            }
                                                        } else if (TacomaCan.this.mCarType == 182) {
                                                            if (TacomaCan.this.mIsXFYCanBox) {
                                                                if (TacomaCan.this.iHighlanderYearType == 0) {
                                                                    bArr8[2] = 112;
                                                                } else if (TacomaCan.this.iHighlanderYearType == 1) {
                                                                    bArr8[2] = 113;
                                                                }
                                                            } else if (TacomaCan.this.iHighlanderYearType == 0) {
                                                                bArr8[2] = 10;
                                                            } else if (TacomaCan.this.iHighlanderYearType == 1) {
                                                                bArr8[2] = 11;
                                                            }
                                                        } else if (TacomaCan.this.mCarType == 183) {
                                                            if (TacomaCan.this.mIsXFYCanBox) {
                                                                if (TacomaCan.this.iHighlanderYearType == 2) {
                                                                    bArr8[2] = 114;
                                                                } else if (TacomaCan.this.iHighlanderYearType == 3) {
                                                                    bArr8[2] = 115;
                                                                }
                                                            } else if (TacomaCan.this.iHighlanderYearType == 2) {
                                                                bArr8[2] = 9;
                                                            } else if (TacomaCan.this.iHighlanderYearType == 3) {
                                                                bArr8[2] = 8;
                                                            }
                                                        } else if (TacomaCan.this.mLogoType == 118 || TacomaCan.this.mLogoType == 117) {
                                                            bArr8[2] = 12;
                                                        } else if (TacomaCan.this.mLogoType == 85 || TacomaCan.this.mLogoType == 84) {
                                                            bArr8[2] = 13;
                                                        } else if (TacomaCan.this.mAirSupplierID != 5 || (TacomaCan.this.mLogoType != 143 && TacomaCan.this.mLogoType != 144)) {
                                                            if (TacomaCan.this.mAirSupplierID != 5 || (TacomaCan.this.mLogoType != 145 && TacomaCan.this.mLogoType != 146)) {
                                                                if ((TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 17 || TacomaCan.this.mAirSupplierID == 18) && TacomaCan.this.mLogoType == 164) {
                                                                    bArr8[2] = 49;
                                                                } else if ((TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 17 || TacomaCan.this.mAirSupplierID == 18) && TacomaCan.this.mLogoType == 165) {
                                                                    bArr8[2] = 48;
                                                                } else if (((TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 18) && TacomaCan.this.mLogoType == 25) || (TacomaCan.this.mLogoType == 23 && TacomaCan.this.mCarYear == 1)) {
                                                                    bArr8[2] = 18;
                                                                } else if ((TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 18) && TacomaCan.this.mLogoType == 22) {
                                                                    bArr8[2] = 6;
                                                                } else if (TacomaCan.this.mCarType == 180) {
                                                                    if (TacomaCan.this.mAirSupplierID == 14) {
                                                                        bArr8[2] = 22;
                                                                    } else {
                                                                        bArr8[2] = 15;
                                                                    }
                                                                } else if (TacomaCan.this.mCarType == 234) {
                                                                    bArr8[2] = 25;
                                                                } else if (TacomaCan.this.mCarType == 233) {
                                                                    bArr8[2] = 26;
                                                                } else if ((TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 18) && (TacomaCan.this.mCarType == 243 || TacomaCan.this.mCarType == 242)) {
                                                                    bArr8[2] = 22;
                                                                    if (TacomaCan.this.mAirSupplierID == 1 && TacomaCan.this.mCarYear == 1) {
                                                                        bArr8[2] = 23;
                                                                    }
                                                                } else if (TacomaCan.this.mCarType == 231) {
                                                                    bArr8[2] = 28;
                                                                } else if (TacomaCan.this.mCarType == 246) {
                                                                    bArr8[2] = 29;
                                                                } else if (TacomaCan.this.mCarType == 240) {
                                                                    bArr8[2] = 3;
                                                                } else if (TacomaCan.this.mCarType == 241) {
                                                                    bArr8[2] = 1;
                                                                } else if (TacomaCan.this.mCarType == 249) {
                                                                    bArr8[2] = 2;
                                                                } else if (TacomaCan.this.mCarType == 252) {
                                                                    bArr8[2] = 4;
                                                                } else if (TacomaCan.this.mLogoType == 80 || TacomaCan.this.mLogoType == 81) {
                                                                    if (TacomaCan.this.mCarYear == 1 && TacomaCan.this.mLogoType == 80) {
                                                                        bArr8[2] = 36;
                                                                    } else {
                                                                        if (TacomaCan.this.mCarYear == 1) {
                                                                            i3 = 81;
                                                                            if (TacomaCan.this.mLogoType == 81) {
                                                                                bArr8[2] = 38;
                                                                            }
                                                                        } else {
                                                                            i3 = 81;
                                                                        }
                                                                        if (TacomaCan.this.mCarYear == 2 && TacomaCan.this.mLogoType == i3) {
                                                                            bArr8[2] = 37;
                                                                        }
                                                                    }
                                                                } else if (TacomaCan.this.mAirSupplierID != 17 || TacomaCan.this.mCarType != 272) {
                                                                    if (TacomaCan.this.mAirSupplierID != 18 || TacomaCan.this.mLogoType != 272) {
                                                                        if (TacomaCan.this.mAirSupplierID == 17 && TacomaCan.this.mCarType == 269) {
                                                                            if (TacomaCan.this.mCarYear == 1) {
                                                                                bArr8[2] = 99;
                                                                            } else {
                                                                                bArr8[2] = 98;
                                                                            }
                                                                        }
                                                                    } else if (TacomaCan.this.mCarYear == 0) {
                                                                        bArr8[2] = 1;
                                                                    } else {
                                                                        bArr8[2] = 0;
                                                                    }
                                                                } else if (TacomaCan.this.mCarYear == 0) {
                                                                    bArr8[2] = 80;
                                                                } else {
                                                                    bArr8[2] = 81;
                                                                }
                                                            } else if (TacomaCan.this.mLogoType == 145) {
                                                                bArr8[2] = 4;
                                                            } else {
                                                                bArr8[2] = 1;
                                                            }
                                                        } else if (TacomaCan.this.mLogoType == 143) {
                                                            bArr8[2] = 3;
                                                        } else {
                                                            bArr8[2] = 0;
                                                        }
                                                    } else {
                                                        if (TacomaCan.this.iLandekuluzeYearType == 0) {
                                                            bArr8[2] = 2;
                                                        } else {
                                                            bArr8[2] = 3;
                                                        }
                                                        if (TacomaCan.this.mLogoType == 214 || TacomaCan.this.mLogoType == 253 || TacomaCan.this.mLogoType == 255 || TacomaCan.this.mLogoType == 75 || TacomaCan.this.mLogoType == 239) {
                                                            if (TacomaCan.this.mCarYear == 1) {
                                                                bArr8[2] = 27;
                                                            } else {
                                                                bArr8[2] = 20;
                                                            }
                                                            if (TacomaCan.this.mLogoType == 253 && TacomaCan.mApp.isHorizontal()) {
                                                                if (TacomaCan.this.mCarYear == 1) {
                                                                    bArr8[2] = 2;
                                                                } else {
                                                                    bArr8[2] = 1;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (TacomaCan.this.mCarYear == 1 || TacomaCan.this.mLogoType == 233) {
                                                    bArr8[2] = 97;
                                                } else {
                                                    bArr8[2] = 98;
                                                }
                                            } else {
                                                if (TacomaCan.this.iAirPannelType == 2) {
                                                    bArr8[2] = 1;
                                                } else if (TacomaCan.this.iAirPannelType == 3) {
                                                    if (TacomaCan.this.mCarType == 42) {
                                                        bArr8[2] = 30;
                                                    } else {
                                                        bArr8[2] = 5;
                                                    }
                                                } else if (TacomaCan.this.iAirPannelType == 4) {
                                                    bArr8[2] = 21;
                                                }
                                                if (TacomaCan.this.mLogoType == 193) {
                                                    if (TacomaCan.this.mCarYear == 1) {
                                                        bArr8[2] = 23;
                                                    } else {
                                                        bArr8[2] = 33;
                                                    }
                                                } else if (TacomaCan.this.mLogoType == 192) {
                                                    bArr8[2] = 24;
                                                }
                                                if (TacomaCan.this.mCustomerType == 4) {
                                                    if (TacomaCan.this.iAirPannelType == 3) {
                                                        bArr8[2] = 5;
                                                    }
                                                    if (TacomaCan.this.mLogoType == 136) {
                                                        if (TacomaCan.this.mTundraYear == 1) {
                                                            bArr8[2] = 81;
                                                        } else {
                                                            bArr8[2] = 17;
                                                        }
                                                    } else if (TacomaCan.this.mLogoType == 137) {
                                                        if (TacomaCan.this.mTundraYear == 1) {
                                                            bArr8[2] = 82;
                                                        } else {
                                                            bArr8[2] = 80;
                                                        }
                                                    }
                                                }
                                            }
                                            if (TacomaCan.this.mAirSupplierID != 12) {
                                                TacomaCan.this.SendCmdLstToCanbus(bArr8);
                                            }
                                        }
                                        if (TacomaCan.this.mAirSupplierID != 12) {
                                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                                            SystemClock.sleep(5L);
                                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                                            SystemClock.sleep(5L);
                                        }
                                        TacomaCan.this.sendQToCan((byte) 48, (byte) 0);
                                        SystemClock.sleep(5L);
                                        TacomaCan.this.sendQToCan((byte) 82, (byte) 0);
                                        SystemClock.sleep(5L);
                                        TacomaCan.this.sendQToCan((byte) 36, (byte) 0);
                                        SystemClock.sleep(5L);
                                        if (TacomaCan.this.mAirSupplierID != 12) {
                                            TacomaCan.this.sendQToCan((byte) 85, (byte) 0);
                                            SystemClock.sleep(5L);
                                        }
                                        TacomaCan.this.sendQToCan((byte) 38, (byte) 0);
                                        SystemClock.sleep(5L);
                                        TacomaCan.this.sendQToCan((byte) 40, (byte) 0);
                                        SystemClock.sleep(5L);
                                        TacomaCan.this.sendQToCan((byte) 56, (byte) 0);
                                        SystemClock.sleep(5L);
                                        TacomaCan.this.sendQToCan((byte) 33, (byte) 0);
                                        SystemClock.sleep(5L);
                                        TacomaCan.this.sendQToCan((byte) 34, (byte) 0);
                                        SystemClock.sleep(5L);
                                        TacomaCan.this.sendQToCan((byte) 53, (byte) 0);
                                        if (TacomaCan.this.mCustomerType == 2 && (TacomaCan.this.mLogoType == 73 || TacomaCan.this.mLogoType == 74 || TacomaCan.this.mLogoType == 75)) {
                                            int recordInteger2 = TacomaCan.this.mProvider.getRecordInteger(SysProviderOpt.DG_R_VALUES, 0);
                                            int recordInteger3 = TacomaCan.this.mProvider.getRecordInteger(SysProviderOpt.DG_G_VALUES, 0);
                                            int recordInteger4 = TacomaCan.this.mProvider.getRecordInteger(SysProviderOpt.DG_B_VALUES, 0);
                                            Log.i(TacomaCan.TAG, "handleMessage: " + recordInteger2 + " | " + recordInteger3 + " | " + recordInteger4);
                                            byte[] bArr9 = {65, -51, (byte) recordInteger2, (byte) recordInteger3, (byte) recordInteger4};
                                            Intent intent8 = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
                                            intent8.putExtra(EventUtils.MCU_CMD_DATA, bArr9);
                                            TacomaCan.this.mContext.sendBroadcastAsUser(intent8, UserHandle.ALL);
                                        }
                                        if (TacomaCan.this.mAirSupplierID == 5 && TacomaCan.this.mCarType == 198) {
                                            if (TacomaCan.this.bYouTaiCarNew) {
                                                byte[] bArr10 = {-18, 2, 1, 0};
                                                TacomaCan.this.SendCmdLstToCanbus(bArr10);
                                                TacomaCan.this.SendCmdLstToCanbus(bArr10);
                                                TacomaCan.this.SendCmdLstToCanbus(bArr10);
                                            } else {
                                                byte[] bArr11 = {-18, 2, 0, 0};
                                                TacomaCan.this.SendCmdLstToCanbus(bArr11);
                                                TacomaCan.this.SendCmdLstToCanbus(bArr11);
                                                TacomaCan.this.SendCmdLstToCanbus(bArr11);
                                            }
                                        }
                                        if (TacomaCan.this.mAirSupplierID == 12 && (TacomaCan.this.mCarType == 126 || TacomaCan.this.mCarType == 127)) {
                                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 9, 1});
                                        }
                                        if (TacomaCan.this.mAirSupplierID == 12 && (TacomaCan.this.mLogoType == 136 || TacomaCan.this.mLogoType == 138 || TacomaCan.this.mLogoType == 137 || TacomaCan.this.mLogoType == 182 || TacomaCan.this.mLogoType == 183)) {
                                            byte[] bArr12 = {-54, 1, 0};
                                            if (TacomaCan.this.mLogoType == 183) {
                                                bArr12[2] = 4;
                                            } else if (TacomaCan.this.mLogoType == 182) {
                                                bArr12[2] = 3;
                                            } else if (TacomaCan.this.mLogoType == 137 || TacomaCan.this.mLogoType == 138) {
                                                bArr12[2] = 6;
                                            } else {
                                                bArr12[2] = 5;
                                            }
                                            TacomaCan.this.SendCmdLstToCanbus(bArr12);
                                        }
                                        TacomaCan.this.sendQToCan((byte) 49, (byte) 0);
                                        SystemClock.sleep(5L);
                                        TacomaCan.this.sendQToCan((byte) 50, (byte) 0);
                                        if (TacomaCan.this.mAirSupplierID == 12) {
                                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 8, 1});
                                        }
                                    }
                                    break;
                                case TacomaCan.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                                    if (TacomaCan.this.mCarType == 334) {
                                        TacomaCan.this.sendSysRTCTimerToRWRX5Can();
                                        TacomaCan.this.mHandler.removeMessages(TacomaCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                                        TacomaCan.this.mHandler.sendEmptyMessageDelayed(TacomaCan.WHAT_SEND_ARM_SYS_TIME_EVT, 5000L);
                                    } else {
                                        TacomaCan.this.sendSysRTCTimerToCan();
                                    }
                                    break;
                                case TacomaCan.WHAT_SEND_CROWNOLD_AMP_EVT /* 4149 */:
                                    if ((TacomaCan.this.mCarType != 174 && TacomaCan.this.mCarType != 175) || TacomaCan.this.mAirSupplierID != 8) {
                                        if (TacomaCan.this.mCarType != 165 && TacomaCan.this.mCarType != 164 && TacomaCan.this.mCarType != 285 && TacomaCan.this.mCarType != 269 && TacomaCan.this.mCarType != 272 && !TacomaCan.this.needSaveAmpInfo()) {
                                            if (TacomaCan.this.mAirSupplierID != 6 || TacomaCan.this.mLogoType != 160) {
                                                if (TacomaCan.this.mCustomerType != 13 || TacomaCan.this.mAirSupplierID != 18 || TacomaCan.this.mCarAmpVolMemory != 1) {
                                                    if (TacomaCan.this.mCustomerType == 4 || TacomaCan.this.mCustomerType == 61) {
                                                        byte[] bArr13 = {-30, 1, 0};
                                                        if (TacomaCan.this.mCarType != 42 && TacomaCan.this.mCarType != 43) {
                                                            if (TacomaCan.this.mCarType != 73 && TacomaCan.this.mCarType != 74 && TacomaCan.this.mCarType != 75) {
                                                                if (TacomaCan.this.mCarType != 21) {
                                                                    if (TacomaCan.this.mCarType == 182) {
                                                                        if (TacomaCan.this.iHighlanderYearType == 0) {
                                                                            bArr13[2] = 10;
                                                                        } else if (TacomaCan.this.iHighlanderYearType == 1) {
                                                                            bArr13[2] = 11;
                                                                        }
                                                                        TacomaCan.this.SendCmdLstToCanbus(bArr13);
                                                                    } else if (TacomaCan.this.mCarType == 183) {
                                                                        if (TacomaCan.this.iHighlanderYearType == 2) {
                                                                            bArr13[2] = 9;
                                                                        } else if (TacomaCan.this.iHighlanderYearType == 3) {
                                                                            bArr13[2] = 8;
                                                                        }
                                                                        TacomaCan.this.SendCmdLstToCanbus(bArr13);
                                                                    } else if (TacomaCan.this.mLogoType != 118 && TacomaCan.this.mLogoType != 117) {
                                                                        if (TacomaCan.this.mCarType == 44) {
                                                                            if (TacomaCan.this.mCustomerType == 4) {
                                                                                bArr13[2] = 16;
                                                                            } else {
                                                                                bArr13[2] = 3;
                                                                            }
                                                                            TacomaCan.this.SendCmdLstToCanbus(bArr13);
                                                                        } else if (TacomaCan.this.mAirSupplierID != 11 || (TacomaCan.this.mLogoType != 33 && TacomaCan.this.mLogoType != 35 && TacomaCan.this.mLogoType != 34 && TacomaCan.this.mLogoType != 37 && TacomaCan.this.mLogoType != 36)) {
                                                                            if (TacomaCan.this.mCarType == 277 || TacomaCan.this.mCarType == 333 || TacomaCan.this.mCarType == 339) {
                                                                                if (TacomaCan.this.mCarYear == 1) {
                                                                                    bArr13[2] = 17;
                                                                                } else {
                                                                                    bArr13[2] = 80;
                                                                                }
                                                                                TacomaCan.this.SendCmdLstToCanbus(bArr13);
                                                                            } else if (TacomaCan.this.mAirSupplierID == 11 && TacomaCan.this.mCarType == 72) {
                                                                                if (TacomaCan.this.mCarYear == 1 || TacomaCan.this.mLogoType == 233) {
                                                                                    bArr13[2] = 97;
                                                                                } else {
                                                                                    bArr13[2] = 98;
                                                                                }
                                                                                TacomaCan.this.SendCmdLstToCanbus(bArr13);
                                                                            }
                                                                        } else {
                                                                            int recordInteger5 = TacomaCan.this.mProvider != null ? TacomaCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_ORIGINAL_CAR_AUX, 1) : 1;
                                                                            byte[] bArr14 = {-30, 3, 0, 0, 0};
                                                                            if (TacomaCan.this.mLogoType == 33) {
                                                                                bArr14[2] = 82;
                                                                                if (TacomaCan.this.mInfinitiYear == 1) {
                                                                                    bArr14[3] = 2;
                                                                                } else if (TacomaCan.this.mInfinitiYear == 2) {
                                                                                    bArr14[3] = 6;
                                                                                } else {
                                                                                    bArr14[3] = 0;
                                                                                }
                                                                            } else if (TacomaCan.this.mLogoType == 35) {
                                                                                bArr14[2] = 82;
                                                                                if (TacomaCan.this.mInfinitiYear == 1) {
                                                                                    bArr14[3] = 3;
                                                                                } else if (TacomaCan.this.mInfinitiYear == 2) {
                                                                                    bArr14[3] = 4;
                                                                                } else {
                                                                                    bArr14[3] = 1;
                                                                                }
                                                                            } else if (TacomaCan.this.mLogoType == 34) {
                                                                                bArr14[2] = 82;
                                                                                if (TacomaCan.this.mInfinitiYear == 2) {
                                                                                    bArr14[3] = 5;
                                                                                }
                                                                            } else if (TacomaCan.this.mLogoType == 36) {
                                                                                bArr14[2] = 83;
                                                                                if (TacomaCan.this.mInfinitiYear == 1) {
                                                                                    bArr14[3] = 3;
                                                                                } else {
                                                                                    bArr14[3] = 0;
                                                                                }
                                                                            } else if (TacomaCan.this.mLogoType == 37) {
                                                                                bArr14[2] = 83;
                                                                                if (TacomaCan.this.mInfinitiYear == 1) {
                                                                                    bArr14[3] = 2;
                                                                                } else {
                                                                                    bArr14[3] = 1;
                                                                                }
                                                                            }
                                                                            bArr14[4] = (byte) recordInteger5;
                                                                            TacomaCan.this.SendCmdLstToCanbus(bArr14);
                                                                        }
                                                                    } else {
                                                                        bArr13[2] = 12;
                                                                        TacomaCan.this.SendCmdLstToCanbus(bArr13);
                                                                    }
                                                                } else {
                                                                    bArr13[2] = 6;
                                                                    TacomaCan.this.SendCmdLstToCanbus(bArr13);
                                                                }
                                                            } else {
                                                                if (TacomaCan.this.iLandekuluzeYearType == 0) {
                                                                    bArr13[2] = 2;
                                                                } else {
                                                                    bArr13[2] = 3;
                                                                }
                                                                TacomaCan.this.SendCmdLstToCanbus(bArr13);
                                                            }
                                                        } else {
                                                            if (TacomaCan.this.iAirPannelType == 2) {
                                                                bArr13[2] = 1;
                                                            } else if (TacomaCan.this.iAirPannelType == 3) {
                                                                bArr13[2] = 5;
                                                            }
                                                            if (TacomaCan.this.mLogoType == 136) {
                                                                if (TacomaCan.this.mTundraYear == 1) {
                                                                    bArr13[2] = 81;
                                                                } else {
                                                                    bArr13[2] = 17;
                                                                }
                                                            } else if (TacomaCan.this.mLogoType == 137) {
                                                                if (TacomaCan.this.mTundraYear == 1) {
                                                                    bArr13[2] = 82;
                                                                } else {
                                                                    bArr13[2] = 80;
                                                                }
                                                            }
                                                            TacomaCan.this.SendCmdLstToCanbus(bArr13);
                                                        }
                                                        byte[] bArr15 = {-124, 2, 8, 1};
                                                        if (TacomaCan.this.bmuteState) {
                                                            bArr15[3] = 0;
                                                        } else {
                                                            bArr15[3] = 1;
                                                        }
                                                        TacomaCan.this.SendCmdLstToCanbus(bArr15);
                                                        TacomaCan.this.mHandler.removeMessages(TacomaCan.WHAT_SEND_CROWNOLD_AMP_EVT);
                                                        TacomaCan.this.mHandler.sendEmptyMessageDelayed(TacomaCan.WHAT_SEND_CROWNOLD_AMP_EVT, 3000L);
                                                    }
                                                } else {
                                                    if (TacomaCan.this.mProvider != null) {
                                                        TacomaCan.m_stBasicInfo.iMainVol = TacomaCan.this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 45);
                                                    }
                                                    Log.i(TacomaCan.TAG, "mCarAmpVolMemory MainVol = " + TacomaCan.m_stBasicInfo.iMainVol);
                                                    TacomaCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 7, (byte) TacomaCan.m_stBasicInfo.iMainVol});
                                                    TacomaCan.this.mHandler.removeMessages(TacomaCan.WHAT_SEND_CROWNOLD_AMP_EVT);
                                                    TacomaCan.this.mHandler.sendEmptyMessageDelayed(TacomaCan.WHAT_SEND_CROWNOLD_AMP_EVT, 5000L);
                                                }
                                            } else {
                                                TacomaCan.this.LoadCanSndSet();
                                                TacomaCan.this.sendK5Amp();
                                            }
                                        } else {
                                            TacomaCan.this.LoadCanSndSetLkss();
                                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 7, (byte) TacomaCan.m_stBasicInfo.iMainVol});
                                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 1, (byte) TacomaCan.m_stBasicInfo.iFADVol});
                                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 2, (byte) TacomaCan.m_stBasicInfo.iBALVol});
                                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 3, (byte) TacomaCan.m_stBasicInfo.byASLVal});
                                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 4, (byte) TacomaCan.m_stBasicInfo.iBassVol});
                                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 5, (byte) TacomaCan.m_stBasicInfo.iTrebleVol});
                                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 6, (byte) TacomaCan.m_stBasicInfo.iMiddleVol});
                                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 12, (byte) TacomaCan.m_stBasicInfo.pselState});
                                        }
                                    } else {
                                        TacomaCan.this.LoadCanSndSet();
                                        TacomaCan.this.sendOldCrownAmp();
                                        TacomaCan.this.mHandler.removeMessages(TacomaCan.WHAT_SEND_CROWNOLD_AMP_EVT);
                                        TacomaCan.this.mHandler.sendEmptyMessageDelayed(TacomaCan.WHAT_SEND_CROWNOLD_AMP_EVT, 2000L);
                                    }
                                    break;
                                case TacomaCan.WHAT_CHECK_CYT_VERSION_EVT /* 4150 */:
                                    if ((TacomaCan.this.mCarType == 43 || TacomaCan.this.mCarType == 42 || TacomaCan.this.mCarType == 73 || TacomaCan.this.mCarType == 74 || TacomaCan.this.mCarType == 75 || TacomaCan.this.mCarType == 99 || TacomaCan.this.mCarType == 100 || TacomaCan.this.mCarType == 169 || TacomaCan.this.mCarType == 168 || TacomaCan.this.mCarType == 23 || TacomaCan.this.mCarType == 21 || TacomaCan.this.mCarType == 78 || TacomaCan.this.mCarType == 79 || TacomaCan.this.mCarType == 235 || TacomaCan.this.mCarType == 236 || TacomaCan.this.mCarType == 103 || TacomaCan.this.mCarType == 104 || TacomaCan.this.mCarType == 277 || TacomaCan.this.mCarType == 333 || TacomaCan.this.mCarType == 339) && TacomaCan.this.mAirSupplierID != 1 && TacomaCan.this.mAirSupplierID != 11 && TacomaCan.this.mAirSupplierID != 17 && TacomaCan.this.mAirSupplierID != 18 && TacomaCan.this.mAirSupplierID != 5 && !TacomaCan.this.mIsXFYCanBox) {
                                        TacomaCan.this.sendVWAirKey(7);
                                        TacomaCan.this.mHandler.removeMessages(TacomaCan.WHAT_CHECK_CYT_VERSION_EVT);
                                        TacomaCan.this.mHandler.sendEmptyMessageDelayed(TacomaCan.WHAT_CHECK_CYT_VERSION_EVT, 10000L);
                                    }
                                    break;
                                case TacomaCan.WHAT_CAN_CAR_CONSOLE_EVT /* 4151 */:
                                    Log.i(TacomaCan.TAG, "msg.arg1 = " + msg.arg1);
                                    if (msg.arg1 == 100) {
                                        if (TacomaCan.this.mAirSupplierID == 18) {
                                            if (TacomaCan.this.mCarType == 231 || TacomaCan.this.mCarType == 246 || TacomaCan.this.mLogoType == 214 || TacomaCan.this.mLogoType == 253) {
                                                EventUtils.startActivityIfNotRuning(TacomaCan.this.mContext, "com.szchoiceway.canbus", EventUtils.BADAO_CONSOLE_CLASS_NAME);
                                            }
                                        }
                                    } else {
                                        TacomaCan.this.OnStartActivity();
                                    }
                                    break;
                                case 4152:
                                    TacomaCan.this.showCarSrcWnd();
                                    break;
                                case 4153:
                                    TacomaCan.this.hideCarSrcWnd();
                                    break;
                                default:
                                    switch (i4) {
                                        case 4160:
                                            if (TacomaCan.this.mAirSupplierID == 18) {
                                                if (TacomaCan.this.mCarType == 231 || TacomaCan.this.mCarType == 246 || TacomaCan.this.mLogoType == 214 || TacomaCan.this.mLogoType == 253) {
                                                    try {
                                                        if (TacomaCan.mApp != null && TacomaCan.mApp.getEvtService() != null) {
                                                            byte[] bArr16 = {-29, 1, 0};
                                                            if (TacomaCan.mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue()) {
                                                                bArr16[2] = 1;
                                                            }
                                                            TacomaCan.this.SendCmdLstToCanbus(bArr16);
                                                        }
                                                    } catch (RemoteException e3) {
                                                        e3.printStackTrace();
                                                    }
                                                    removeMessages(4160);
                                                    sendEmptyMessageDelayed(4160, 1000L);
                                                }
                                            }
                                            break;
                                        case TacomaCan.HANDLER_RADAR_DATA /* 4161 */:
                                            Log.i(TacomaCan.TAG, "HANDLER_RADAR_DATA");
                                            try {
                                                if (TacomaCan.mApp != null && TacomaCan.mApp.getEvtService() != null) {
                                                    TacomaCan.mApp.getEvtService().IsBackCarConneted();
                                                }
                                            } catch (RemoteException e4) {
                                                e4.printStackTrace();
                                            }
                                            removeMessages(TacomaCan.HANDLER_DELAY_CLOSED_RADAR_EVENT);
                                            break;
                                        case TacomaCan.HANDLER_DELAY_CLOSED_RADAR_EVENT /* 4162 */:
                                            removeMessages(TacomaCan.HANDLER_DELAY_CLOSED_RADAR_EVENT);
                                            Log.i(TacomaCan.TAG, " HANDLER_DELAY_CLOSED_RADAR_EVENT");
                                            break;
                                        case TacomaCan.WHAT_DELAY_TURN_LIGHT_INFO_EVT /* 4163 */:
                                            Intent intent9 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                            intent9.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                            TacomaCan.this.mContext.sendBroadcastAsUser(intent9, UserHandle.ALL);
                                            break;
                                        default:
                                            switch (i4) {
                                                case TacomaCan.MSG_REFRESH_COMPASS /* 4167 */:
                                                    double dDoubleValue = ((Double) msg.obj).doubleValue();
                                                    if (TacomaCan.this.mAirSupplierID == 25) {
                                                        if (TacomaCan.this.mLogoType == 136 || TacomaCan.this.mLogoType == 138 || TacomaCan.this.mLogoType == 137) {
                                                            byte[] bArr17 = {-111, 1, 0};
                                                            if (dDoubleValue <= 15.0d || dDoubleValue >= 345.0d) {
                                                                bArr17[2] = 0;
                                                            } else if (dDoubleValue > 15.0d && dDoubleValue < 75.0d) {
                                                                bArr17[2] = 3;
                                                            } else if (dDoubleValue >= 75.0d && dDoubleValue <= 105.0d) {
                                                                bArr17[2] = 6;
                                                            } else if (dDoubleValue > 105.0d && dDoubleValue < 165.0d) {
                                                                bArr17[2] = 9;
                                                            } else if (dDoubleValue >= 165.0d && dDoubleValue <= 195.0d) {
                                                                bArr17[2] = 12;
                                                            } else if (dDoubleValue > 195.0d && dDoubleValue < 255.0d) {
                                                                bArr17[2] = 15;
                                                            } else if (dDoubleValue >= 255.0d && dDoubleValue <= 285.0d) {
                                                                bArr17[2] = 18;
                                                            } else if (dDoubleValue <= 285.0d || dDoubleValue >= 345.0d) {
                                                                bArr17[2] = 0;
                                                            } else {
                                                                bArr17[2] = 21;
                                                            }
                                                            TacomaCan.this.SendCmdLstToCanbus(bArr17);
                                                            removeMessages(TacomaCan.MSG_REFRESH_COMPASS);
                                                            Message messageObtainMessage2 = obtainMessage();
                                                            messageObtainMessage2.what = TacomaCan.MSG_REFRESH_COMPASS;
                                                            messageObtainMessage2.obj = Double.valueOf(dDoubleValue);
                                                            sendMessageDelayed(messageObtainMessage2, 2000L);
                                                        }
                                                    }
                                                    break;
                                                case 4168:
                                                    if (TacomaCan.this.mAnimCarDrawable != null && !TacomaCan.this.mAnimCarDrawable.isRunning() && TacomaCan.this.bAccAnimStatus) {
                                                        TacomaCan.this.bAccAnimStatus = false;
                                                        TacomaCan.this.mAnimCarDrawable.start();
                                                        TacomaCan tacomaCan = TacomaCan.this;
                                                        tacomaCan.setAirWindModeAnimStart(tacomaCan.iCarAirDuration);
                                                        break;
                                                    }
                                                    break;
                                                case 4169:
                                                    if (TacomaCan.this.mAnimCarDrawable != null && TacomaCan.this.mAnimCarDrawable.isRunning()) {
                                                        TacomaCan.this.mAnimCarDrawable.stop();
                                                    }
                                                    if (TacomaCan.this.mCarAirState.bFunDirectLevel || TacomaCan.this.mCarAirState.bFunDirectHead || TacomaCan.this.mCarAirState.bFunDirectFoot) {
                                                        if (TacomaCan.this.mimgCarAirBlowAmin != null) {
                                                            TacomaCan.this.mimgCarAirBlowAmin.setVisibility(0);
                                                        }
                                                        if (TacomaCan.this.mAnimAirBlowDrawable != null && !TacomaCan.this.mAnimAirBlowDrawable.isRunning()) {
                                                            TacomaCan.this.mAnimAirBlowDrawable.start();
                                                        }
                                                    } else if (TacomaCan.this.mimgCarAirBlowAmin != null) {
                                                        TacomaCan.this.mimgCarAirBlowAmin.setVisibility(8);
                                                    }
                                                    removeMessages(4170);
                                                    sendEmptyMessageDelayed(4170, 3000L);
                                                    break;
                                                case 4170:
                                                    if (TacomaCan.this.mAnimAirBlowDrawable != null && TacomaCan.this.mAnimAirBlowDrawable.isRunning()) {
                                                        TacomaCan.this.mAnimAirBlowDrawable.stop();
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
                if (TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 2 || TacomaCan.this.mAirSupplierID == 18) {
                    try {
                        mainVolval = (TacomaCan.mApp == null || TacomaCan.mApp.getEvtService() == null) ? (byte) 0 : TacomaCan.mApp.getEvtService().getMainVolval();
                    } catch (RemoteException e5) {
                        e5.printStackTrace();
                    }
                    TacomaCan.m_stBasicInfo.iMainVol = mainVolval + 20;
                    TacomaCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 7, (byte) TacomaCan.m_stBasicInfo.iMainVol});
                    TacomaCan.this.mProvider.updateRecord(SysProviderOpt.SET_MAIN_VOL_CAN, "" + TacomaCan.m_stBasicInfo.iMainVol);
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
            mCarAirStruct.byLeftAQSLevel = this.mProvider.getRecordInteger(SysProviderOpt.SET_PLUGIN_LEFT_HOT_SET, 0);
            mCarAirStruct.byRightAQSLevel = this.mProvider.getRecordInteger(SysProviderOpt.SET_PLUGIN_RIGHT_HOT_SET, 0);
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
        int i3 = this.mLogoType;
        if (i3 == 193 || i3 == 192) {
            SendCmdLstToCanbus(new byte[]{Golf7CanService.DT_GOLF7_UNIT_INFOR, 1, 107});
        }
        this.mHandler.sendEmptyMessageDelayed(4160, 2000L);
        if (this.mCustomerType == 13) {
            int i4 = this.mCarType;
        }
        if (this.mAirSupplierID == 25 && ((i = this.mLogoType) == 136 || i == 138 || i == 137)) {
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
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 0});
            SendCmdLstToCanbus(new byte[]{-112, 1, 1});
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            this.mHandler.removeMessages(WHAT_SEND_CROWNOLD_AMP_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CROWNOLD_AMP_EVT, 3500L);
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
                    this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_tacoma_xp_siyi, null);
                } else if (this.mCarYear == 1) {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_tantu_low, null);
                } else {
                    this.mCarAirView = View.inflate(this.mContext, R.layout.zxw_air_tantu_hi, null);
                }
            } else {
                int i6 = this.mAirSupplierID;
                if (i6 == 11 && i2 == 72) {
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
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_tantu_xp_siyi, null);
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
                            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_tantu_xp_siyi, null);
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
        this.mCarAirView.setOnKeyListener(new View.OnKeyListener() { // from class: com.szchoiceway.canbus.FengTian.TacomaCan.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (keyCode != 4) {
                    return true;
                }
                TacomaCan.this.mHandler.sendEmptyMessage(4097);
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

    private void initCamryView() {
        Log.i(TAG, "initCamryView start");
        View view = this.mCarAirView;
        if (view == null) {
            return;
        }
        this.mlytHighLanderRearAir = (RelativeLayout) view.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnRWnd, R.id.btnRearLock, R.id.btnHuafen, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnFWndHot, R.id.btnManIcon, R.id.btnFWndDefrostSub, R.id.btnFanDownSub, R.id.btnFanMidSub, R.id.btnManIconSub, R.id.btnLeftSeatHot, R.id.btnRightSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatCold, R.id.btnBaiDong, R.id.btnDownMid, R.id.btnDownUp, R.id.btnAutoStartStop, R.id.btnESP, R.id.btnSnowMode, R.id.btnRunMode, R.id.btnNanoe, R.id.btnModeAdd, R.id.btnModeSub, R.id.btnRearAir, R.id.btnExitRearAir};
        for (int i = 0; i < 33; i++) {
            ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(iArr[i]);
            if (imageButton != null) {
                setImageButtonColor(imageButton, ContextCompat.getColor(this.mContext, this.mNightMode ? R.color.color_airBtn_normal_night : R.color.color_airBtn_normal));
            }
        }
        int[] iArr2 = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnRearLock, R.id.btnHuafen, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnRightSeatHot, R.id.btnFWndHot, R.id.btnFWndWiperHeat, R.id.btnLeftSeatCold, R.id.btnRightSeatCold, R.id.btnDownMid, R.id.btnDownUp, R.id.btnManIcon, R.id.btnManIconSub, R.id.btnBaiDong, R.id.btnAutoStartStop, R.id.btnESP, R.id.btnSnowMode, R.id.btnRunMode, R.id.btnNanoe, R.id.btnModeAdd, R.id.btnModeSub, R.id.btnMode, R.id.btnRearPower, R.id.btnRearAir, R.id.btnExitRearAir, R.id.btnRearManIcon, R.id.btnRearFanMid, R.id.btnRearFanDown, R.id.btnRearAuto, R.id.btnRearDual, R.id.btnRearManual, R.id.btnAQS, R.id.btnRearCool, R.id.btnRearHI_LO, R.id.btnRearviewMirrorHot, R.id.btnECOMode};
        int[] iArr3 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearRightAirAdd, R.id.btnRearRightAirSub};
        for (int i2 = 0; i2 < 12; i2++) {
            ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(iArr3[i2]);
            if (imageButton2 != null) {
                setImageButtonColor(imageButton2, ContextCompat.getColor(this.mContext, this.mNightMode ? R.color.color_airtext_normal_night : R.color.color_airtext_normal));
            }
        }
        for (int i3 = 0; i3 < 46; i3++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr2[i3]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mTacomaClickEvt);
            }
        }
        for (int i4 = 0; i4 < 12; i4++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr3[i4]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mTacomaClickEvt);
            }
        }
        int i5 = this.mLogoType;
        if (i5 == 214 || i5 == 253) {
            int[] iArr4 = {R.id.btnFWndDefrost, R.id.btnFanDown, R.id.btnFanMid};
            for (int i6 = 0; i6 < 3; i6++) {
                View viewFindViewById3 = this.mCarAirView.findViewById(iArr4[i6]);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setClickable(false);
                }
            }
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
        View viewFindViewById4 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(0);
            viewFindViewById4.setOnTouchListener(this);
        }
        MediaInfoView mediaInfoView = (MediaInfoView) this.mCarAirView.findViewById(R.id.vwMediaInfo);
        this.mVwMediaInfo = mediaInfoView;
        if (mediaInfoView != null) {
            mediaInfoView.startMediaInfo(mApp);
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
            this.mHandler.removeMessages(4097);
            this.mHandler.sendEmptyMessageDelayed(4097, 12000L);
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

    class TacomaClickEvent implements View.OnClickListener {
        TacomaClickEvent() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(TacomaCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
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
                case R.id.btnFWndDefrost /* -1609954827 */:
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
                case R.id.btnMode /* -1609954699 */:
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
            TacomaCan.this.SendCmdLstToCanbus(bArr);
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
        this.mHandler.removeMessages(4097);
        this.mHandler.sendEmptyMessageDelayed(4097, 12000L);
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
        bArr[6] = 0;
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
                SystemClock.sleep(50L);
                mApp.getEvtService().sendCanbusData(bArr);
                SystemClock.sleep(50L);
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

        /* JADX WARN: Type inference failed for: r4v34 */
        /* JADX WARN: Type inference failed for: r4v35, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r4v39 */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z;
            boolean z2;
            int i;
            boolean z3;
            boolean z4;
            boolean z5;
            ?? r4;
            boolean z6;
            boolean z7;
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_CAR_AIR_INFO)) {
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra != null) {
                    Log.i(TacomaCan.TAG, "onReceive :" + EventUtils.bytesToHexString(byteArrayExtra));
                    if ((TacomaCan.this.mAirSupplierID == 11 || (TacomaCan.this.mCarType != 31 && TacomaCan.this.mCarType != 30)) && TacomaCan.this.mCarType != 1230 && TacomaCan.this.mCarType != 1240 && TacomaCan.this.mCarType != 51 && TacomaCan.this.mCarType != 52) {
                        byte[] bArr = new byte[byteArrayExtra.length + 4];
                        bArr[0] = 46;
                        bArr[1] = 85;
                        bArr[2] = (byte) (byteArrayExtra.length + 1);
                        bArr[byteArrayExtra.length + 3] = 34;
                        ArrayCopyUtil.arraycopy(byteArrayExtra, 0, bArr, 3, byteArrayExtra.length);
                    }
                    TacomaCan.this.mHandler.sendMessage(TacomaCan.this.mHandler.obtainMessage(4096, byteArrayExtra));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_408_INFO0)) {
                byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                Log.i(TacomaCan.TAG, "onReceive MCU_408_INFO0 = " + EventUtils.bytesToHexString(byteArrayExtra2));
                if ((byteArrayExtra2[2] & 255) != 255 || (byteArrayExtra2[3] & 255) == 255) {
                    TacomaCan.m_stBasicInfo.iInstantaneousOffuel = ((byteArrayExtra2[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra2[3] & 255);
                } else {
                    TacomaCan.m_stBasicInfo.iInstantaneousOffuel = ((byteArrayExtra2[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra2[3] & 255);
                }
                if ((byteArrayExtra2[4] & 255) == 255 && (byteArrayExtra2[5] & 255) == 255) {
                    TacomaCan.m_stBasicInfo.iDrivingOfrange = SupportMenu.USER_MASK;
                } else {
                    TacomaCan.m_stBasicInfo.iDrivingOfrange = ((byteArrayExtra2[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra2[5] & 255);
                }
                TacomaCan.m_stBasicInfo.iTripHours = byteArrayExtra2[8];
                TacomaCan.m_stBasicInfo.iTripMins = byteArrayExtra2[9];
                TacomaCan.m_stBasicInfo.iTripSec = byteArrayExtra2[10];
                Log.i(TacomaCan.TAG, "m_stBasicInfo.iInstantaneousOffuel = " + TacomaCan.m_stBasicInfo.iInstantaneousOffuel);
                Log.i(TacomaCan.TAG, "m_stBasicInfo.iDrivingOfrange = " + TacomaCan.m_stBasicInfo.iDrivingOfrange);
                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                return;
            }
            if (action.equals(EventUtils.MCU_408_INFO1)) {
                byte[] byteArrayExtra3 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                Log.i(TacomaCan.TAG, "onReceive MCU_408_INFO1 = " + EventUtils.bytesToHexString(byteArrayExtra3));
                if ((byteArrayExtra3[2] & 255) == 255 && (byteArrayExtra3[3] & 255) == 255) {
                    TacomaCan.m_stBasicInfo.iTripInfo1Hundredkilometers = SupportMenu.USER_MASK;
                } else {
                    TacomaCan.m_stBasicInfo.iTripInfo1Hundredkilometers = ((byteArrayExtra3[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra3[3] & 255);
                }
                if ((byteArrayExtra3[4] & 255) == 255 && (byteArrayExtra3[5] & 255) == 255) {
                    TacomaCan.m_stBasicInfo.iTripInfo1AverageSpeed = SupportMenu.USER_MASK;
                } else {
                    TacomaCan.m_stBasicInfo.iTripInfo1AverageSpeed = (((byteArrayExtra3[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra3[5] & 255)) * 1;
                }
                if ((byteArrayExtra3[6] & 255) == 255 && (byteArrayExtra3[7] & 255) == 255) {
                    TacomaCan.m_stBasicInfo.iTripInfo1Accumulatedmileage = SupportMenu.USER_MASK;
                } else {
                    TacomaCan.m_stBasicInfo.iTripInfo1Accumulatedmileage = ((byteArrayExtra3[7] & 255) | ((byteArrayExtra3[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) * 1;
                }
                Log.i(TacomaCan.TAG, "m_stBasicInfo.iTripInfo1AverageSpeed = " + TacomaCan.m_stBasicInfo.iTripInfo1AverageSpeed);
                Log.i(TacomaCan.TAG, "m_stBasicInfo.iTripInfo1Accumulatedmileage = " + TacomaCan.m_stBasicInfo.iTripInfo1Accumulatedmileage);
                Log.i(TacomaCan.TAG, "m_stBasicInfo.iTripInfo1Hundredkilometers = " + TacomaCan.m_stBasicInfo.iTripInfo1Hundredkilometers);
                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                return;
            }
            if (action.equals(EventUtils.MCU_408_INFO2)) {
                byte[] byteArrayExtra4 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                Log.i(TacomaCan.TAG, "onReceive MCU_408_INFO2 = " + EventUtils.bytesToHexString(byteArrayExtra4));
                if ((byteArrayExtra4[2] & 255) == 255 && (byteArrayExtra4[3] & 255) == 255) {
                    TacomaCan.m_stBasicInfo.iTripInfo2Hundredkilometers = SupportMenu.USER_MASK;
                } else {
                    TacomaCan.m_stBasicInfo.iTripInfo2Hundredkilometers = ((byteArrayExtra4[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra4[3] & 255);
                }
                if ((byteArrayExtra4[4] & 255) == 255 && (byteArrayExtra4[5] & 255) == 255) {
                    TacomaCan.m_stBasicInfo.iTripInfo2AverageSpeed = SupportMenu.USER_MASK;
                } else {
                    TacomaCan.m_stBasicInfo.iTripInfo2AverageSpeed = ((byteArrayExtra4[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra4[5] & 255);
                }
                if ((byteArrayExtra4[6] & 255) == 255 && (byteArrayExtra4[7] & 255) == 255) {
                    TacomaCan.m_stBasicInfo.iTripInfo2Accumulatedmileage = SupportMenu.USER_MASK;
                } else {
                    TacomaCan.m_stBasicInfo.iTripInfo2Accumulatedmileage = (byteArrayExtra4[7] & 255) | ((byteArrayExtra4[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                }
                Log.i(TacomaCan.TAG, "m_stBasicInfo.iTripInfo2Hundredkilometers = " + TacomaCan.m_stBasicInfo.iTripInfo2Hundredkilometers);
                Log.i(TacomaCan.TAG, "m_stBasicInfo.iTripInfo2AverageSpeed = " + TacomaCan.m_stBasicInfo.iTripInfo2AverageSpeed);
                Log.i(TacomaCan.TAG, "m_stBasicInfo.iTripInfo2Accumulatedmileage = " + TacomaCan.m_stBasicInfo.iTripInfo2Accumulatedmileage);
                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                return;
            }
            if (action.equals(EventUtils.MCU_408_CAR_STATUS)) {
                byte[] byteArrayExtra5 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if ((byteArrayExtra5[3] & 128) > 0) {
                    z = true;
                    TacomaCan.m_stBasicInfo.bAutomatic_wiper_after_backing_out = true;
                    z2 = false;
                } else {
                    z = true;
                    z2 = false;
                    TacomaCan.m_stBasicInfo.bAutomatic_wiper_after_backing_out = false;
                }
                if ((byteArrayExtra5[4] & 8) > 0) {
                    TacomaCan.m_stBasicInfo.bBackRadarSwitchOn = z;
                } else {
                    TacomaCan.m_stBasicInfo.bBackRadarSwitchOn = z2;
                }
                TacomaCan.m_stBasicInfo.byMoodlightingValue = (byte) (((byteArrayExtra5[4] & 255) >> 5) & 7);
                TacomaCan.m_stBasicInfo.byIgohomelightingValue = (byte) (((byteArrayExtra5[5] & 255) >> 6) & 3);
                Log.i(TacomaCan.TAG, "m_stBasicInfo.byIgohomelightingValue: " + ((int) TacomaCan.m_stBasicInfo.byIgohomelightingValue));
                TacomaCan.m_stBasicInfo.byWelcomelightingValue = (byte) (((byteArrayExtra5[5] & 255) >> 4) & 3);
                if ((byteArrayExtra5[5] & 8) > 0) {
                    i = 1;
                    TacomaCan.m_stBasicInfo.bDaytimerunninglights = true;
                } else {
                    i = 1;
                    TacomaCan.m_stBasicInfo.bDaytimerunninglights = false;
                }
                TacomaCan.m_stBasicInfo.bySndSetType = (byte) (((byteArrayExtra5[5] & 255) >> i) & 3);
                Log.i(TacomaCan.TAG, "m_stBasicInfo.bySndSetType: " + ((int) TacomaCan.m_stBasicInfo.bySndSetType));
                if ((byteArrayExtra5[6] & 128) > 0) {
                    z3 = true;
                    TacomaCan.m_stBasicInfo.bBlindSpotDetection = true;
                    z4 = false;
                } else {
                    z3 = true;
                    z4 = false;
                    TacomaCan.m_stBasicInfo.bBlindSpotDetection = false;
                }
                if ((byteArrayExtra5[6] & 64) > 0) {
                    TacomaCan.m_stBasicInfo.bEngineFunOn = z3;
                } else {
                    TacomaCan.m_stBasicInfo.bEngineFunOn = z4;
                }
                Log.i(TacomaCan.TAG, "m_stBasicInfo.bEngineFunOn: " + TacomaCan.m_stBasicInfo.bEngineFunOn);
                if ((byteArrayExtra5[6] & 32) > 0) {
                    z5 = true;
                    TacomaCan.m_stBasicInfo.bWelcomeFunOn = true;
                    r4 = 0;
                } else {
                    z5 = true;
                    r4 = 0;
                    TacomaCan.m_stBasicInfo.bWelcomeFunOn = false;
                }
                if ((byteArrayExtra5[6] & 8) > 0) {
                    TacomaCan.m_stBasicInfo.bCarDoorOpen = z5;
                } else {
                    TacomaCan.m_stBasicInfo.bCarDoorOpen = r4;
                }
                TacomaCan.m_stBasicInfo.byLanSet = (byte) ((byteArrayExtra5[6] >> r4) & 15);
                TacomaCan.m_stBasicInfo.byFuelUnitSet = (byte) (((byteArrayExtra5[7] & 255) >> 6) & 3);
                if ((byteArrayExtra5[7] & 32) > 0) {
                    z6 = true;
                    TacomaCan.m_stBasicInfo.byTmpUnitSet = (byte) 1;
                    z7 = false;
                } else {
                    z6 = true;
                    z7 = false;
                    TacomaCan.m_stBasicInfo.byTmpUnitSet = (byte) 0;
                }
                if ((byteArrayExtra5[7] & 16) > 0) {
                    TacomaCan.m_stBasicInfo.bBlindWarning = z6;
                } else {
                    TacomaCan.m_stBasicInfo.bBlindWarning = z7;
                }
                if ((byteArrayExtra5[7] & 8) > 0) {
                    TacomaCan.m_stBasicInfo.bPathwayDeflected = z6;
                } else {
                    TacomaCan.m_stBasicInfo.bPathwayDeflected = z7;
                }
                if ((byteArrayExtra5[7] & 4) > 0) {
                    TacomaCan.m_stBasicInfo.bCollisionAvoidanceSystem = z6;
                } else {
                    TacomaCan.m_stBasicInfo.bCollisionAvoidanceSystem = z7;
                }
                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                return;
            }
            if (action.equals(EventUtils.MCU_408_CRUISE_SPEED)) {
                byte[] byteArrayExtra6 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                TacomaCan.m_stBasicInfo.byCruiseSpeed1 = byteArrayExtra6[2];
                TacomaCan.m_stBasicInfo.byCruiseSpeed2 = byteArrayExtra6[3];
                TacomaCan.m_stBasicInfo.byCruiseSpeed3 = byteArrayExtra6[4];
                TacomaCan.m_stBasicInfo.byCruiseSpeed4 = byteArrayExtra6[5];
                TacomaCan.m_stBasicInfo.byCruiseSpeed5 = byteArrayExtra6[6];
                TacomaCan.m_stBasicInfo.byCruiseSpeed6 = byteArrayExtra6[7];
                TacomaCan.m_stBasicInfo.byCruiseLimitSpeed1 = byteArrayExtra6[8];
                TacomaCan.m_stBasicInfo.byCruiseLimitSpeed2 = byteArrayExtra6[9];
                TacomaCan.m_stBasicInfo.byCruiseLimitSpeed3 = byteArrayExtra6[10];
                TacomaCan.m_stBasicInfo.byCruiseLimitSpeed4 = byteArrayExtra6[11];
                TacomaCan.m_stBasicInfo.byCruiseLimitSpeed5 = byteArrayExtra6[12];
                TacomaCan.m_stBasicInfo.byCruiseLimitSpeed6 = byteArrayExtra6[13];
                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                return;
            }
            if (action.equals(EventUtils.MCU_408_MEM_SPEED)) {
                byte[] byteArrayExtra7 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if ((byteArrayExtra7[2] & 128) > 0) {
                    TacomaCan.m_stBasicInfo.bMemSpeedOn = true;
                } else {
                    TacomaCan.m_stBasicInfo.bMemSpeedOn = false;
                }
                TacomaCan.m_stBasicInfo.byCurMemSpeedSel = (byte) (((byteArrayExtra7[2] & 255) >> 2) & 31);
                if ((byteArrayExtra7[2] & 2) > 0) {
                    TacomaCan.m_stBasicInfo.bRequestShowMemSpeedFlag = true;
                } else {
                    TacomaCan.m_stBasicInfo.bRequestShowMemSpeedFlag = false;
                }
                TacomaCan.m_stBasicInfo.byMemSpeed1 = byteArrayExtra7[3];
                TacomaCan.m_stBasicInfo.byMemSpeed2 = byteArrayExtra7[4];
                TacomaCan.m_stBasicInfo.byMemSpeed3 = byteArrayExtra7[5];
                TacomaCan.m_stBasicInfo.byMemSpeed4 = byteArrayExtra7[6];
                TacomaCan.m_stBasicInfo.byMemSpeed5 = byteArrayExtra7[7];
                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_INFO_CROWN)) {
                TacomaCan.this.upgradeCrownAirInfor(intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA));
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_INFO_CROWN_OTHER)) {
                TacomaCan.this.upgradeCrownAirInfor_other(intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA));
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                TacomaCan.this.mHandler.removeMessages(4097);
                TacomaCan.this.mHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(TacomaCan.TAG, "onReceive WHAT_SHOW_WND");
                TacomaCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT) || action.equals("com.szchoiceway.eventservice.navmode")) {
                TacomaCan.this.updateCarAirWnd();
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                TacomaCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                int intExtra = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                TacomaCan.this.mBTConnectState = intExtra;
                TacomaCan.this.mHandler.sendEmptyMessage(4102);
                if (TacomaCan.this.mLogoType == 193 || TacomaCan.this.mLogoType == 192) {
                    byte[] bArr2 = {Golf7CanService.DT_GOLF7_UNIT_INFOR, 1, 107};
                    if (TacomaCan.this.mBTConnectState >= 3) {
                        bArr2[2] = 123;
                    } else {
                        bArr2[2] = 107;
                    }
                    TacomaCan.this.SendCmdLstToCanbus(bArr2);
                    return;
                }
                if (TacomaCan.this.mAirSupplierID != 25 || intExtra == TacomaCan.this.mBTstateOld) {
                    return;
                }
                TacomaCan.this.mBTstateOld = intExtra;
                TacomaCan.this.SendPhoneInfo(intExtra);
                return;
            }
            if (action.equals("AUTONAVI_STANDARD_BROADCAST_SEND")) {
                int intExtra2 = intent.getIntExtra("KEY_TYPE", 0);
                int intExtra3 = intent.getIntExtra(GuideInfoExtraKey.EXTRA_STATE, 0);
                if (intExtra2 != 10001) {
                    if (intExtra3 == 9 || intExtra3 == 12) {
                        TacomaCan.this.SendCmdLstToCanbus(new byte[]{-106, 4, 17, 0, 0, 0});
                        return;
                    }
                    return;
                }
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    int i2 = extras.getInt("TYPE");
                    Log.i(TacomaCan.TAG, "type *** = " + i2);
                    if (i2 == 1 || i2 == 0) {
                        byte[] bArr3 = {-106, 4, 0, 0, 0, 0};
                        extras.getString("CUR_ROAD_NAME");
                        extras.getString("NEXT_ROAD_NAME");
                        int i3 = extras.getInt("ICON");
                        extras.getInt("ROUTE_REMAIN_DIS");
                        extras.getInt("ROUTE_REMAIN_TIME");
                        extras.getInt("ROUTE_ALL_TIME");
                        int i4 = extras.getInt("SEG_REMAIN_DIS");
                        extras.getInt("CAR_DIRECTION");
                        bArr3[2] = 17;
                        if (i3 < 0 || i3 > 32) {
                            bArr3[3] = -1;
                        } else {
                            bArr3[3] = (byte) i3;
                        }
                        switch (i3) {
                            case 2:
                                bArr3[3] = 19;
                                break;
                            case 3:
                                bArr3[3] = 20;
                                break;
                            case 4:
                                bArr3[3] = 18;
                                break;
                            case 5:
                                bArr3[3] = 19;
                                break;
                            case 6:
                                bArr3[3] = 21;
                                break;
                            case 7:
                                bArr3[3] = 22;
                                break;
                            case 8:
                                bArr3[3] = 23;
                                break;
                            case 9:
                                bArr3[3] = 16;
                                break;
                            case 10:
                            default:
                                bArr3[3] = 0;
                                break;
                            case 11:
                                bArr3[3] = 54;
                                break;
                            case 12:
                                bArr3[3] = 40;
                                break;
                            case 13:
                                bArr3[3] = 15;
                                break;
                            case 14:
                                bArr3[3] = 11;
                                break;
                            case 15:
                                bArr3[3] = 3;
                                break;
                            case 16:
                                bArr3[3] = 13;
                                break;
                        }
                        TacomaCan.this.SendCmdLstToCanbus(bArr3);
                        bArr3[2] = 18;
                        bArr3[3] = (byte) ((i4 >> 8) & 255);
                        bArr3[4] = (byte) (i4 & 255);
                        TacomaCan.this.SendCmdLstToCanbus(bArr3);
                        return;
                    }
                    return;
                }
                return;
            }
            if (action.equals("infi360")) {
                TacomaCan.this.mCheckInCam = true;
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                if (TacomaCan.this.mCustomerType == 4 || TacomaCan.this.mCarType == 277 || TacomaCan.this.mCarType == 333 || TacomaCan.this.mCarType == 339) {
                    try {
                        if (TacomaCan.mApp != null && TacomaCan.mApp.getEvtService() != null) {
                            TacomaCan.this.bmuteState = TacomaCan.mApp.getEvtService().IsMuteOn();
                        }
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                    TacomaCan.this.mHandler.removeMessages(TacomaCan.WHAT_SEND_CROWNOLD_AMP_EVT);
                    TacomaCan.this.mHandler.sendEmptyMessageDelayed(TacomaCan.WHAT_SEND_CROWNOLD_AMP_EVT, 1000L);
                    byte[] bArr4 = {-124, 2, 8, 1};
                    if (TacomaCan.this.bmuteState) {
                        bArr4[3] = 0;
                    } else {
                        bArr4[3] = 1;
                    }
                    TacomaCan.this.SendCmdLstToCanbus(bArr4);
                    return;
                }
                return;
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                if (TacomaCan.this.mLogoType != 193 && TacomaCan.this.mLogoType != 192 && ((TacomaCan.this.mLandCruiserYear != 2 || TacomaCan.this.mAirSupplierID != 5 || (TacomaCan.this.mCarType != 75 && TacomaCan.this.mCarType != 74 && TacomaCan.this.mCarType != 73)) && ((TacomaCan.this.mAirSupplierID != 5 || (TacomaCan.this.mCarType != 97 && TacomaCan.this.mCarType != 98)) && ((TacomaCan.this.mCustomerType != 4 || (TacomaCan.this.mLogoType != 136 && TacomaCan.this.mLogoType != 137)) && TacomaCan.this.mAirSupplierID != 18 && TacomaCan.this.mCarType != 277 && TacomaCan.this.mCarType != 333 && TacomaCan.this.mCarType != 339 && (TacomaCan.this.mAirSupplierID != 11 || TacomaCan.this.mCarType != 72))))) {
                    if (TacomaCan.this.mCustomerType == 2) {
                        if (TacomaCan.this.mLogoType == 136 || TacomaCan.this.mLogoType == 138 || TacomaCan.this.mLogoType == 137) {
                            TacomaCan.this.SendRadioInfo_CK(1);
                            return;
                        }
                        return;
                    }
                    return;
                }
                TacomaCan.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                if (TacomaCan.this.mLogoType != 193 && TacomaCan.this.mLogoType != 192 && ((TacomaCan.this.mLandCruiserYear != 2 || TacomaCan.this.mAirSupplierID != 5 || (TacomaCan.this.mCarType != 75 && TacomaCan.this.mCarType != 74 && TacomaCan.this.mCarType != 73)) && ((TacomaCan.this.mAirSupplierID != 5 || (TacomaCan.this.mCarType != 97 && TacomaCan.this.mCarType != 98)) && ((TacomaCan.this.mCustomerType != 4 || (TacomaCan.this.mLogoType != 136 && TacomaCan.this.mLogoType != 137)) && TacomaCan.this.mAirSupplierID != 18 && TacomaCan.this.mCarType != 277 && TacomaCan.this.mCarType != 333 && TacomaCan.this.mCarType != 339 && (TacomaCan.this.mAirSupplierID != 11 || TacomaCan.this.mCarType != 72))))) {
                    if (TacomaCan.this.mCustomerType == 2) {
                        if (TacomaCan.this.mLogoType == 136 || TacomaCan.this.mLogoType == 138 || TacomaCan.this.mLogoType == 137) {
                            TacomaCan.this.SendMediaInforToCan_CK();
                            return;
                        }
                        return;
                    }
                    return;
                }
                TacomaCan.this.SendMediaInforToCan();
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (TacomaCan.mApp == null || TacomaCan.mApp.getEvtService() == null) {
                        return;
                    }
                    TacomaCan.this.miValidMode = TacomaCan.mApp.getEvtService().getValidMode();
                    Log.i(TacomaCan.TAG, "****iValidMode**** == " + TacomaCan.this.miValidMode);
                    if (TacomaCan.this.mLogoType != 193 && TacomaCan.this.mLogoType != 192 && ((TacomaCan.this.mLandCruiserYear != 2 || TacomaCan.this.mAirSupplierID != 5 || (TacomaCan.this.mCarType != 75 && TacomaCan.this.mCarType != 74 && TacomaCan.this.mCarType != 73)) && ((TacomaCan.this.mCustomerType != 4 || (TacomaCan.this.mLogoType != 136 && TacomaCan.this.mLogoType != 137)) && TacomaCan.this.mAirSupplierID != 18 && TacomaCan.this.mCarType != 277 && TacomaCan.this.mCarType != 333 && TacomaCan.this.mCarType != 339 && (TacomaCan.this.mAirSupplierID != 11 || TacomaCan.this.mCarType != 72)))) {
                        if (TacomaCan.this.mCustomerType == 2) {
                            if (TacomaCan.this.mLogoType == 136 || TacomaCan.this.mLogoType == 138 || TacomaCan.this.mLogoType == 137) {
                                TacomaCan tacomaCan = TacomaCan.this;
                                tacomaCan.SendModeInfo_CK(tacomaCan.miValidMode);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TacomaCan tacomaCan2 = TacomaCan.this;
                    tacomaCan2.SendModeInfo(tacomaCan2.miValidMode);
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals("btmusictitle")) {
                TacomaCan.this.btMusicTitle = intent.getStringExtra("musictitle");
                TacomaCan.this.SendMediaInforToCan();
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_AV_STATUS)) {
                TacomaCan.this.btSong = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                Log.i(TacomaCan.TAG, "btSong: " + TacomaCan.this.btSong);
                return;
            }
            if (action.equals(EventUtils.Q50_CAR_AVM_INFO)) {
                byte[] byteArrayExtra8 = intent.getByteArrayExtra(EventUtils.Q50_CAR_AVM);
                byte[] bArr5 = new byte[byteArrayExtra8.length + 2];
                bArr5[1] = 120;
                ArrayCopyUtil.arraycopy(byteArrayExtra8, 1, bArr5, 2, byteArrayExtra8.length - 1);
                Log.i(TacomaCan.TAG, "onReceive: Q50_CAR_AVM_INFO" + EventUtils.bytesToHexString(bArr5));
                if (TacomaCan.this.mProcessHandler != null) {
                    TacomaCan.this.mProcessHandler.sendMessage(TacomaCan.this.mProcessHandler.obtainMessage(bArr5[1], bArr5));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.CAN_CAR_ORIGINAL_CD_EVT)) {
                Log.i(TacomaCan.TAG, EventUtils.CAN_CAR_ORIGINAL_CD_EVT);
                TacomaCan.this.mHandler.removeMessages(TacomaCan.WHAT_CAN_CAR_CONSOLE_EVT);
                Message messageObtainMessage = TacomaCan.this.mHandler.obtainMessage();
                messageObtainMessage.what = TacomaCan.WHAT_CAN_CAR_CONSOLE_EVT;
                messageObtainMessage.arg1 = 100;
                TacomaCan.this.mHandler.sendMessage(messageObtainMessage);
                return;
            }
            if (action.equals("Youtai_State")) {
                TacomaCan tacomaCan3 = TacomaCan.this;
                tacomaCan3.bYouTaiCarNew = tacomaCan3.mProvider.getRecordBoolean("Sys_YouTai_Car_Set", TacomaCan.this.bYouTaiCarNew);
                if (TacomaCan.this.bYouTaiCarNew) {
                    byte[] bArr6 = {-18, 2, 1, 0};
                    TacomaCan.this.SendCmdLstToCanbus(bArr6);
                    TacomaCan.this.SendCmdLstToCanbus(bArr6);
                    TacomaCan.this.SendCmdLstToCanbus(bArr6);
                    return;
                }
                byte[] bArr7 = {-18, 2, 0, 0};
                TacomaCan.this.SendCmdLstToCanbus(bArr7);
                TacomaCan.this.SendCmdLstToCanbus(bArr7);
                TacomaCan.this.SendCmdLstToCanbus(bArr7);
                return;
            }
            if (action.equals(EventUtils.ACTION_HOST_MCU_BUTTON_KEY)) {
                int intExtra4 = intent.getIntExtra(EventUtils.EXTRA_HOST_KEY, 0);
                byte byteExtra = intent.getByteExtra(EventUtils.EXTRA_HOST_STATUS_KEY, (byte) 0);
                Log.i(TacomaCan.TAG, "iKey ikeyState = " + intExtra4 + " | " + ((int) byteExtra));
                TacomaCan.this.setCarVolToCan(intExtra4, byteExtra);
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                TacomaCan.this.mX = intent.getIntExtra("xx", 0);
                TacomaCan.this.mY = intent.getIntExtra("yy", 0);
                TacomaCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                TacomaCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                TacomaCan.this.downUpState = intent.getIntExtra("State", 0);
                Log.i(TacomaCan.TAG, "mX = " + TacomaCan.this.mX + ", mY = " + TacomaCan.this.mY);
                if ((TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 18) && TacomaCan.this.mCustomerType == 13) {
                    TacomaCan tacomaCan4 = TacomaCan.this;
                    tacomaCan4.mXpos = (int) (((((double) tacomaCan4.mX) * 1.0d) / ((double) TacomaCan.this.mScreenWidth)) * 255.0d);
                    TacomaCan tacomaCan5 = TacomaCan.this;
                    tacomaCan5.mYpos = (int) (((((double) tacomaCan5.mY) * 1.0d) / ((double) TacomaCan.this.mScreenHeight)) * 255.0d);
                    TacomaCan tacomaCan6 = TacomaCan.this;
                    tacomaCan6.sendTouchPosTangDu(tacomaCan6.mXpos, TacomaCan.this.mYpos, TacomaCan.this.downUpState);
                    return;
                }
                return;
            }
            if (action.equals("android.intent.action.TIME_TICK")) {
                Log.i(TacomaCan.TAG, "onReceive Intent.ACTION_TIME_TICK");
                TacomaCan.this.mHandler.sendEmptyMessageDelayed(TacomaCan.WHAT_SEND_ARM_SYS_TIME_EVT, 0L);
                return;
            }
            if (action.equals("android.intent.action.TIME_SET")) {
                Log.i(TacomaCan.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
                TacomaCan.this.mHandler.sendEmptyMessageDelayed(TacomaCan.WHAT_SEND_ARM_SYS_TIME_EVT, 0L);
                return;
            }
            if (action.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                String stringExtra = intent.getStringExtra("reason");
                if ("homekey".equals(stringExtra) || "recentapps".equals(stringExtra)) {
                    Log.i(TacomaCan.TAG, "homekey");
                    if (TacomaCan.this.mIsCarAirShow) {
                        TacomaCan.this.mHandler.removeMessages(4097);
                        TacomaCan.this.mHandler.sendEmptyMessageDelayed(4097, 0L);
                    }
                    try {
                        if (TacomaCan.mApp.getEvtService() == null || !TacomaCan.mApp.getEvtService().IsBackCarConneted()) {
                            return;
                        }
                        if ((TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 18) && TacomaCan.this.mCustomerType == 13) {
                            TacomaCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 32, 0});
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
                Log.i(TacomaCan.TAG, "ConTract num 0 = " + stringExtra2);
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                Log.i(TacomaCan.TAG, "ConTract num = " + stringExtra2);
                TacomaCan.this.mStrTelNum = stringExtra2;
                TacomaCan.this.SendBTDataToCan();
                return;
            }
            if (action.equals("UI_NUM_CHWY_UI4_NAVI_sendCarAirKey")) {
                byte[] bArr8 = {-32, 2, 0, 1};
                byte intExtra5 = (byte) intent.getIntExtra("CAN_KEY_CODE", 0);
                bArr8[2] = intExtra5;
                TacomaCan.this.SendCmdLstToCanbus(bArr8);
                SystemClock.sleep(50L);
                byte[] bArr9 = {-32, 2, 0, 0};
                bArr9[2] = intExtra5;
                TacomaCan.this.SendCmdLstToCanbus(bArr9);
                return;
            }
            if (action.equals(EventUtils.ACTION_CAR_AIR_DATA_REQUEST)) {
                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TacomaCan.this.mCarAirState);
                TacomaCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FengTian.TacomaCan.3
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    TacomaCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.TacomaCan.3.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                TacomaCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(TacomaCan.TAG, "processCmd error: " + e.toString());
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
                            if (b == 41) {
                                Log.e(TacomaCan.TAG, "************CAN_AIR_INFO_CMD**********");
                                if (TacomaCan.this.mCarType == 80 || TacomaCan.this.mCarType == 81) {
                                    if (TacomaCan.this.mAirSupplierID == 8) {
                                        onCrownCarAirInforEvt(bydata);
                                        return;
                                    } else {
                                        OnHandleCanAirCmd(bydata);
                                        return;
                                    }
                                }
                                if (TacomaCan.this.mCarType != 174 && TacomaCan.this.mCarType != 175) {
                                    if (TacomaCan.this.mAirSupplierID == 8 && (TacomaCan.this.mCarType == 127 || TacomaCan.this.mCarType == 126)) {
                                        OnHandleCanAirPajieluoCmd_haoshouyin(bydata);
                                        return;
                                    } else {
                                        OnHandleCanAirCmd(bydata);
                                        return;
                                    }
                                }
                                OnHandleCanAirCmd_Crown_old(bydata);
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
                                if (TacomaCan.this.mAirSupplierID != 12) {
                                    if (TacomaCan.this.mAirSupplierID == 5 && TacomaCan.this.mCustomerType == 5) {
                                        if (TacomaCan.this.mCarType == 143 || TacomaCan.this.mCarType == 144 || TacomaCan.this.mCarType == 145 || TacomaCan.this.mCarType == 146) {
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
                                if (TacomaCan.this.mLogoType == 35 || TacomaCan.this.mLogoType == 34 || TacomaCan.this.mLogoType == 37 || TacomaCan.this.mLogoType == 40) {
                                    onXbsInfi360InfoEvt(bydata);
                                    return;
                                }
                                return;
                            }
                            if (b != 121) {
                                switch (b) {
                                    case 29:
                                        if (TacomaCan.this.mAirSupplierID == 11 && (TacomaCan.this.mCarType == 30 || TacomaCan.this.mCarType == 31)) {
                                            OnHandleCanInfiQ50LFrontRadarInfoCmd(bydata);
                                        } else {
                                            OnHandleCanFrontRadarInfoCmd(bydata);
                                        }
                                        break;
                                    case 30:
                                        if (TacomaCan.this.mAirSupplierID != 5 || (TacomaCan.this.mCarType != 143 && TacomaCan.this.mCarType != 144 && TacomaCan.this.mCarType != 145 && TacomaCan.this.mCarType != 146)) {
                                            if (TacomaCan.this.mAirSupplierID != 11 || (TacomaCan.this.mCarType != 31 && TacomaCan.this.mCarType != 30)) {
                                                if (TacomaCan.this.mAirSupplierID == 5 && (TacomaCan.this.mCarType == 126 || TacomaCan.this.mCarType == 127 || TacomaCan.this.mCarType == 198)) {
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
                                        if ((TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 18) && TacomaCan.this.mCarType == 334) {
                                            OnHandleCanAirCmd_RX5(bydata);
                                        } else {
                                            OnHandleCanTripInfoCmd(bydata);
                                        }
                                        break;
                                    case 34:
                                        if ((TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 18) && TacomaCan.this.mCarType == 334) {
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
                                        if (TacomaCan.this.mCarType == 334) {
                                            if (TacomaCan.this.mAirSupplierID != 1) {
                                                OnHandleCanRWRX5VehicleControlSetCmd(bydata);
                                            }
                                        } else if (TacomaCan.this.mCarType != 103 && TacomaCan.this.mCarType != 104) {
                                            if (TacomaCan.this.mAirSupplierID != 5 || (TacomaCan.this.mCarType != 98 && TacomaCan.this.mCarType != 97)) {
                                                try {
                                                    if (TacomaCan.mApp.getEvtService().IsBackCarConneted()) {
                                                        if ((TacomaCan.this.mCarType == 43 || TacomaCan.this.mCarType == 42 || TacomaCan.this.mCarType == 235 || TacomaCan.this.mCarType == 100 || TacomaCan.this.mCarType == 99 || TacomaCan.this.mCarType == 277) && bydata.length < 7) {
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
                                    default:
                                        switch (b) {
                                            case 48:
                                                OnHandleCanVersionCmd(bydata);
                                                break;
                                            case 49:
                                                if (TacomaCan.this.mAirSupplierID == 11 && (TacomaCan.this.mCarType == 30 || TacomaCan.this.mCarType == 31)) {
                                                    onXbsCommandInfiKeyEvt(bydata);
                                                } else {
                                                    OnHandleCanPwrAMPInfoCmd(bydata);
                                                }
                                                break;
                                            case 50:
                                                if (TacomaCan.this.mAirSupplierID == 11 && (TacomaCan.this.mCarType == 30 || TacomaCan.this.mCarType == 31)) {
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
                                                        if (TacomaCan.this.mCarType != 92 && TacomaCan.this.mCarType != 93) {
                                                            if (TacomaCan.this.mAirSupplierID != 5 || (TacomaCan.this.mCarType != 126 && TacomaCan.this.mCarType != 127 && TacomaCan.this.mCarType != 198)) {
                                                                if (TacomaCan.this.mAirSupplierID != 17 || (TacomaCan.this.mCarType != 269 && TacomaCan.this.mCarType != 272)) {
                                                                    if (TacomaCan.this.mAirSupplierID == 5) {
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
                                                        if (TacomaCan.this.mLogoType == 192 || TacomaCan.this.mLogoType == 193) {
                                                            OnHandleCanCarMediaCmd(bydata);
                                                        } else {
                                                            OnHandleCanTantuLanSetCmd(bydata);
                                                        }
                                                        break;
                                                    case 55:
                                                        OnHandleCanBackScreenInfoCmd(bydata);
                                                        break;
                                                    case 56:
                                                        if (TacomaCan.this.mAirSupplierID == 8) {
                                                            if (TacomaCan.this.mCarType == 80 || TacomaCan.this.mCarType == 81) {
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
                                                                if (TacomaCan.this.mAirSupplierID != 5 || (TacomaCan.this.mCarType != 126 && TacomaCan.this.mCarType != 127 && TacomaCan.this.mCarType != 198)) {
                                                                    if (TacomaCan.this.mAirSupplierID != 5 || (TacomaCan.this.mCarType != 143 && TacomaCan.this.mCarType != 144 && TacomaCan.this.mCarType != 145 && TacomaCan.this.mCarType != 146)) {
                                                                        if (TacomaCan.this.mAirSupplierID == 5 && (TacomaCan.this.mCarType == 97 || TacomaCan.this.mCarType == 98)) {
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
                                                                        if (TacomaCan.this.mCarType != 92 && TacomaCan.this.mCarType != 93) {
                                                                            if (TacomaCan.this.mCarType == 80 || TacomaCan.this.mCarType == 81) {
                                                                                OnHandleCanBNRHuangguanDriverAssistInfoCmd(bydata);
                                                                            }
                                                                        } else {
                                                                            OnHandleMACanCarBTStatusInfoCmd(bydata);
                                                                        }
                                                                        break;
                                                                    case 84:
                                                                        if (TacomaCan.this.mCarType == 92 || TacomaCan.this.mCarType == 93) {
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
                                                                                if (TacomaCan.this.mAirSupplierID != 18) {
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
                                                                                        if (TacomaCan.this.mCarType == 164 || TacomaCan.this.mCarType == 165 || TacomaCan.this.mCarType == 285 || TacomaCan.this.mCarType == 272 || TacomaCan.this.mCarType == 269) {
                                                                                            OnHandleCanRockerInfoCmd(bydata);
                                                                                        } else {
                                                                                            OnHandleCanBadaoDiscInfo3Cmd(bydata);
                                                                                        }
                                                                                        break;
                                                                                    case 102:
                                                                                        if (TacomaCan.this.mCarType == 334) {
                                                                                            if (TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 18) {
                                                                                                OnHandleCanRWRX5VehicleControlSetCmd(bydata);
                                                                                            }
                                                                                        } else {
                                                                                            OnHandleCanPradaoRearScreenInfoCmd(bydata);
                                                                                        }
                                                                                        break;
                                                                                    case 103:
                                                                                        if (TacomaCan.this.mAirSupplierID == 1) {
                                                                                            OnHandleCanRX5TurnLightCmd(bydata);
                                                                                        }
                                                                                        break;
                                                                                    case 104:
                                                                                        if (TacomaCan.this.mAirSupplierID == 18) {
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
                            if (TacomaCan.this.mAirSupplierID == 11) {
                                onXbsInfiCarVolEvt(bydata);
                            }
                        }

                        public void OnHandleGyroInfoCmd(byte[] byData) {
                            Log.i(TacomaCan.TAG, "OnHandleGyroInfoCmd: " + EventUtils.bytesToHexString(byData));
                        }

                        public void OnHandleCkMICSelectInfoCmd(byte[] byData) {
                            Log.i(TacomaCan.TAG, "OnHandleCkMICSelectInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if ((byData[3] & 1) > 0) {
                                TacomaCan.m_stBasicInfo.bMicSelect = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bMicSelect = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCkSourceInfoCmd(byte[] byData) {
                            Log.i(TacomaCan.TAG, "OnHandleCkSourceInfoCmd: " + EventUtils.bytesToHexString(byData));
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
                                TacomaCan.this.mContext.sendBroadcast(intent);
                            } else if (byData[3] == 6) {
                                i = 105;
                            } else if (byData[3] == 7) {
                                i = 55;
                            } else if (byData[3] == 8) {
                                EventUtils.startActivityIfNotRuning(TacomaCan.this.mContext, CanbusStartService.ACTION_CARPLAY_MESSAGE, "com.zjinnova.zlink.main.view.SplashActivity");
                            }
                            if (i != 0) {
                                Log.i(TacomaCan.TAG, "SourceInfo key Num == " + i);
                                if (TacomaCan.mApp != null) {
                                    TacomaCan.sendBroadcastCanKeyExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i);
                                }
                            }
                        }

                        public void OnHandleCkAmbientLightInfoCmd(byte[] byData) {
                            Log.i(TacomaCan.TAG, "OnHandleCkAmbientLightInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if (byData.length < 7) {
                                return;
                            }
                            Intent intent = new Intent("CanUtils.CAN_CK_AMBIENT_LIGHT_DATA_INFO_EVT");
                            intent.putExtra("info1", byData);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            if ((byData[3] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.bLightSpeed = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bLightSpeed = false;
                            }
                            if ((byData[3] & 64) > 0) {
                                TacomaCan.m_stBasicInfo.bLightRotateSpeed = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bLightRotateSpeed = false;
                            }
                            if ((byData[3] & 32) > 0) {
                                TacomaCan.m_stBasicInfo.bLightAccelerator = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bLightAccelerator = false;
                            }
                            if ((byData[3] & 16) > 0) {
                                TacomaCan.m_stBasicInfo.bLightRadar = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bLightRadar = false;
                            }
                            if ((byData[3] & 8) > 0) {
                                TacomaCan.m_stBasicInfo.bAuto7ColorGradient = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bAuto7ColorGradient = false;
                            }
                            if ((byData[3] & 4) > 0) {
                                TacomaCan.m_stBasicInfo.bAuto7ColorJump = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bAuto7ColorJump = false;
                            }
                            if ((byData[3] & 2) > 0) {
                                TacomaCan.m_stBasicInfo.bAuto3ColorGradient = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bAuto3ColorGradient = false;
                            }
                            if ((byData[3] & 1) > 0) {
                                TacomaCan.m_stBasicInfo.bAuto3ColorJump = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bAuto3ColorJump = false;
                            }
                            TacomaCan.m_stBasicInfo.iFixedColorSet = byData[4] & 255;
                            TacomaCan.m_stBasicInfo.iRValue = byData[5] & 255;
                            TacomaCan.m_stBasicInfo.iGValue = byData[6] & 255;
                            TacomaCan.m_stBasicInfo.iBValue = byData[7] & 255;
                        }

                        public void OnHandleCanKeyCmdXP(byte[] bydata) {
                            if (bydata[4] == 1) {
                                int unused = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused2 = TacomaCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused3 = TacomaCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(TacomaCan.TAG, "iCanCar_button == " + TacomaCan.iCanCar_button);
                                    int unused4 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused5 = TacomaCan.receive_can_key_time = 0;
                                if (TacomaCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused6 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (TacomaCan.iCanCar_button <= 255) {
                                        if (TacomaCan.iCanCar_button == 1) {
                                            int unused7 = TacomaCan.g_byKeyVal = 18;
                                        } else if (TacomaCan.iCanCar_button == 2) {
                                            int unused8 = TacomaCan.g_byKeyVal = 19;
                                        } else if (TacomaCan.iCanCar_button == 3) {
                                            int unused9 = TacomaCan.g_byKeyVal = 2;
                                        } else if (TacomaCan.iCanCar_button == 4) {
                                            int unused10 = TacomaCan.g_byKeyVal = 3;
                                        } else if (TacomaCan.iCanCar_button == 5) {
                                            int unused11 = TacomaCan.g_byKeyVal = 16;
                                        } else if (TacomaCan.iCanCar_button == 6) {
                                            try {
                                                if (TacomaCan.mApp != null && TacomaCan.mApp.getEvtService() != null) {
                                                    if (TacomaCan.mApp.getEvtService().GetBTStatus() == 4 || TacomaCan.mApp.getEvtService().GetBTStatus() == 5) {
                                                        int unused12 = TacomaCan.g_byKeyVal = 23;
                                                    } else {
                                                        int unused13 = TacomaCan.g_byKeyVal = 116;
                                                    }
                                                }
                                            } catch (RemoteException e) {
                                                e.printStackTrace();
                                            }
                                        } else if (TacomaCan.iCanCar_button == 7) {
                                            try {
                                                if (TacomaCan.mApp != null && TacomaCan.mApp.getEvtService() != null) {
                                                    if (TacomaCan.mApp.getEvtService().GetBTStatus() == 6 || TacomaCan.mApp.getCarPlayPhoneCallStatus()) {
                                                        int unused14 = TacomaCan.g_byKeyVal = 22;
                                                    } else {
                                                        int unused15 = TacomaCan.g_byKeyVal = 17;
                                                    }
                                                }
                                            } catch (RemoteException e2) {
                                                e2.printStackTrace();
                                            }
                                        } else if (TacomaCan.iCanCar_button == 8) {
                                            int unused16 = TacomaCan.g_byKeyVal = 23;
                                        } else if (TacomaCan.iCanCar_button == 9) {
                                            int unused17 = TacomaCan.g_byKeyVal = 17;
                                        } else if (TacomaCan.iCanCar_button == 10) {
                                            int unused18 = TacomaCan.g_byKeyVal = 23;
                                        } else if (TacomaCan.iCanCar_button == 15) {
                                            int unused19 = TacomaCan.g_byKeyVal = 247;
                                        } else if (TacomaCan.iCanCar_button == 16) {
                                            int unused20 = TacomaCan.g_byKeyVal = 22;
                                        } else if (TacomaCan.iCanCar_button == 23) {
                                            int unused21 = TacomaCan.g_byKeyVal = 9;
                                        } else if (TacomaCan.iCanCar_button == 24) {
                                            int unused22 = TacomaCan.g_byKeyVal = 6;
                                        }
                                        int unused23 = TacomaCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                TacomaCan.access$2908();
                                if (TacomaCan.iCanCar_button == 1) {
                                    int unused24 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused25 = TacomaCan.g_byKeyVal = 18;
                                } else if (TacomaCan.iCanCar_button == 2) {
                                    int unused26 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused27 = TacomaCan.g_byKeyVal = 19;
                                } else if (TacomaCan.iCanCar_button != 7) {
                                    if (TacomaCan.iCanCar_button == 3) {
                                        if (TacomaCan.receive_can_key_time == 3) {
                                            int unused28 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                            int unused29 = TacomaCan.g_byKeyVal = 7;
                                        }
                                    } else if (TacomaCan.iCanCar_button == 4) {
                                        if (TacomaCan.receive_can_key_time == 3) {
                                            int unused30 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                            int unused31 = TacomaCan.g_byKeyVal = 8;
                                        }
                                    } else {
                                        int unused32 = TacomaCan.g_byKeyVal = 0;
                                    }
                                }
                            }
                            if (TacomaCan.iCAN_RECE_BUTTON_FLAG != 0 || TacomaCan.g_byKeyVal == 0) {
                                return;
                            }
                            if (TacomaCan.mApp != null) {
                                TacomaCan.sendBroadcastCanKeyExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", TacomaCan.g_byKeyVal);
                            }
                            int unused33 = TacomaCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanRockerInfoCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanRockerInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                int unused = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused2 = TacomaCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused3 = TacomaCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(TacomaCan.TAG, "iCanCar_button == " + TacomaCan.iCanCar_button);
                                    int unused4 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused5 = TacomaCan.receive_can_key_time = 0;
                                if (TacomaCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused6 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (TacomaCan.iCanCar_button <= 255) {
                                        if (TacomaCan.iCanCar_button == 16) {
                                            int unused7 = TacomaCan.g_byKeyVal = 18;
                                        } else if (TacomaCan.iCanCar_button == 17) {
                                            int unused8 = TacomaCan.g_byKeyVal = 19;
                                        } else if (TacomaCan.iCanCar_button == 1 || TacomaCan.iCanCar_button == 6 || TacomaCan.iCanCar_button == 7 || TacomaCan.iCanCar_button == 8) {
                                            int unused9 = TacomaCan.g_byKeyVal = 3;
                                        } else if (TacomaCan.iCanCar_button == 2 || TacomaCan.iCanCar_button == 3 || TacomaCan.iCanCar_button == 4 || TacomaCan.iCanCar_button == 5) {
                                            int unused10 = TacomaCan.g_byKeyVal = 2;
                                        } else if (TacomaCan.iCanCar_button == 18) {
                                            int unused11 = TacomaCan.g_byKeyVal = 6;
                                        } else if (TacomaCan.iCanCar_button == 19) {
                                            int unused12 = TacomaCan.g_byKeyVal = 85;
                                        } else if (TacomaCan.iCanCar_button == 20) {
                                            int unused13 = TacomaCan.g_byKeyVal = 9;
                                        } else if (TacomaCan.iCanCar_button == 21) {
                                            int unused14 = TacomaCan.g_byKeyVal = 242;
                                        } else if (TacomaCan.iCanCar_button == 22) {
                                            int unused15 = TacomaCan.g_byKeyVal = 55;
                                        }
                                        int unused16 = TacomaCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                TacomaCan.access$2908();
                                if (TacomaCan.iCanCar_button != 1 && TacomaCan.iCanCar_button != 2) {
                                    int unused17 = TacomaCan.g_byKeyVal = 0;
                                } else {
                                    int unused18 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                }
                            }
                            if (TacomaCan.iCAN_RECE_BUTTON_FLAG != 0 || TacomaCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(TacomaCan.TAG, "Can key Num == " + TacomaCan.g_byKeyVal);
                            if (TacomaCan.mApp != null) {
                                TacomaCan.sendBroadcastCanKeyExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", TacomaCan.g_byKeyVal);
                            }
                            int unused19 = TacomaCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanMileFuelInfoCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanMileFuelInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            TacomaCan.m_stBasicInfo.strInstantaneousFuelConsumption = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[4] & 255) * 256) + (bydata[3] & 255)) * 0.1f)) + " L/100KM";
                            TacomaCan.m_stBasicInfo.strAverageFuelConsumptionAfterRefuelingk = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[6] & 255) * 256) + (bydata[5] & 255)) * 0.1f)) + " L/100KM";
                            TacomaCan.m_stBasicInfo.strContinuousMileage = (((bydata[8] & 255) * 256) + (bydata[7] & 255)) + "KM";
                            TacomaCan.m_stBasicInfo.strDrivenDistance = (((bydata[10] & 255) * 256) + (bydata[9] & 255)) + "KM";
                            TacomaCan.m_stBasicInfo.strAverageSpeed = (bydata[11] & 255) + "KM/H";
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanMileFuelInfoCmd_LZ(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanMileFuelInfoCmd_LZ: " + EventUtils.bytesToHexString(bydata));
                            TacomaCan.this.bCarSpeedUnitkmh = TacomaCan.this.mProvider.getRecordBoolean("Sys_Car_Speed_Unit", true);
                            if (TacomaCan.this.bCarSpeedUnitkmh) {
                                TacomaCan.m_stBasicInfo.strInstantaneousFuelConsumption = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[3] & 255) * 256) + (bydata[4] & 255)) * 0.1f)) + " L/100KM";
                                TacomaCan.m_stBasicInfo.strAverageFuelConsumptionAfterRefuelingk = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[5] & 255) * 256) + (bydata[6] & 255)) * 0.1f)) + " L/100KM";
                                TacomaCan.m_stBasicInfo.strContinuousMileage = (((bydata[7] & 255) * 256) + (bydata[8] & 255)) + "KM";
                                TacomaCan.m_stBasicInfo.strAverageSpeed = (((bydata[9] & 255) * 256) + (bydata[10] & 255)) + "KM/H";
                                TacomaCan.m_stBasicInfo.strDrivenDistance = (((bydata[11] & 255) * 256) + (bydata[12] & 255)) + "KM";
                            } else {
                                TacomaCan.m_stBasicInfo.strInstantaneousFuelConsumption = String.format(Locale.US, "%.1f", Float.valueOf(235.2f / ((((bydata[3] & 255) * 256) + (bydata[4] & 255)) * 0.1f))) + " MPG";
                                TacomaCan.m_stBasicInfo.strAverageFuelConsumptionAfterRefuelingk = String.format(Locale.US, "%.1f", Float.valueOf(235.2f / ((((bydata[5] & 255) * 256) + (bydata[6] & 255)) * 0.1f))) + " MPG";
                                TacomaCan.m_stBasicInfo.strContinuousMileage = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[7] & 255) * 256) + (bydata[8] & 255)) * 0.62f)) + " MILE";
                                TacomaCan.m_stBasicInfo.strAverageSpeed = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[9] & 255) * 256) + (bydata[10] & 255)) * 0.62f)) + " MPH";
                                TacomaCan.m_stBasicInfo.strDrivenDistance = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[11] & 255) * 256) + (bydata[12] & 255)) * 0.62f)) + " MILE";
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanBackScreenInfoCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanBackScreenInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) > 0) {
                                TacomaCan.m_stBasicInfo.bRearSystem = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bRearSystem = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                TacomaCan.m_stBasicInfo.bRearSystemLock = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bRearSystemLock = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanRX5TurnLightCmd(byte[] bydata) {
                            int i;
                            Log.i(TacomaCan.TAG, "OnHandleCanRX5TurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 3) == 2) {
                                i = 128;
                                Log.i(TacomaCan.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(TacomaCan.TAG, "TurnLight Right Off: ");
                                i = 0;
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanPwrAMPInfoXFYDaQieCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanPwrAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 10) {
                                return;
                            }
                            TacomaCan.m_stBasicInfo.iBass = bydata[3] & 255;
                            TacomaCan.m_stBasicInfo.iMiddle = bydata[4] & 255;
                            TacomaCan.m_stBasicInfo.iTreble = bydata[5] & 255;
                            TacomaCan.m_stBasicInfo.iFader = bydata[6] & 255;
                            TacomaCan.m_stBasicInfo.iBalance = bydata[7] & 255;
                            TacomaCan.m_stBasicInfo.iVolume = bydata[8];
                            if ((bydata[9] & 16) > 0) {
                                TacomaCan.m_stBasicInfo.iMuteSwitch = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.iMuteSwitch = 0;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanDaQieVehicleControlSetCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanDaQieVehicleControlSetCmd: " + EventUtils.bytesToHexString(bydata));
                            TacomaCan.m_stBasicInfo.byLanSet = bydata[3];
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanBNRHuangguanDriverAssistInfoCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanBNRHuangguanDriverAssistInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.bSnowOn = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bSnowOn = false;
                            }
                            TacomaCan.m_stBasicInfo.bDriverAssistOn = 3 & bydata[3];
                            if ((bydata[4] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.bRangingRadarOn = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bRangingRadarOn = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                TacomaCan.m_stBasicInfo.bPreCrashSafeOn = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bPreCrashSafeOn = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                TacomaCan.m_stBasicInfo.bESPOn = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bESPOn = false;
                            }
                            if ((bydata[5] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.bStopStartOn = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bStopStartOn = false;
                            }
                            if ((bydata[5] & 64) > 0) {
                                TacomaCan.m_stBasicInfo.bAutoStopStartOn = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bAutoStopStartOn = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            TacomaCan.this.mHandler.sendEmptyMessage(4096);
                        }

                        public void OnHandleCanPradaoRearScreenInfoCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanPradaoRearScreenInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null || bydata.length < 5) {
                                return;
                            }
                            TacomaCan.m_stBasicInfo.m_byPradaoPlayMode = (byte) (bydata[3] & 255);
                            TacomaCan.m_stBasicInfo.m_byPradaoPlayStatus = (byte) ((bydata[4] >> 4) & 15);
                            TacomaCan.m_stBasicInfo.m_byPradaoErrorkey = (byte) (bydata[4] & 15);
                            if ((bydata[5] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.bPowerOn = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bPowerOn = false;
                            }
                            if ((bydata[5] & 64) > 0) {
                                TacomaCan.m_stBasicInfo.bLockOn = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bLockOn = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPajieluoTpmsInfoCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanPajieluoTpmsInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[3] & 15;
                            if (i == 1) {
                                TacomaCan.m_stBasicInfo.m_byFLTmpsDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[5] & 255) / 2.94f));
                                TacomaCan.m_stBasicInfo.m_byFLTempDataSport = (bydata[6] & 255) - 50;
                                TacomaCan.m_stBasicInfo.m_byFLPowerDataSport = bydata[7] & 15;
                            } else if (i == 2) {
                                TacomaCan.m_stBasicInfo.m_byFRTmpsDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[5] & 255) / 2.94f));
                                TacomaCan.m_stBasicInfo.m_byFRTempDataSport = (bydata[6] & 255) - 50;
                                TacomaCan.m_stBasicInfo.m_byFRPowerDataSport = bydata[7] & 15;
                            } else if (i == 3) {
                                TacomaCan.m_stBasicInfo.m_byRRTmpsDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[5] & 255) / 2.94f));
                                TacomaCan.m_stBasicInfo.m_byRRTempDataSport = (bydata[6] & 255) - 50;
                                TacomaCan.m_stBasicInfo.m_byRRPowerDataSport = bydata[7] & 15;
                            } else if (i == 4) {
                                TacomaCan.m_stBasicInfo.m_byRLTmpsDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[5] & 255) / 2.94f));
                                TacomaCan.m_stBasicInfo.m_byRLTempDataSport = (bydata[6] & 255) - 50;
                                TacomaCan.m_stBasicInfo.m_byRLPowerDataSport = bydata[7] & 15;
                            } else if (i == 5) {
                                TacomaCan.m_stBasicInfo.m_bySpareTmpsDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[5] & 255) / 2.94f));
                                TacomaCan.m_stBasicInfo.m_bySpareTempDataSport = (bydata[6] & 255) - 50;
                                TacomaCan.m_stBasicInfo.m_bySparePowerDataSport = bydata[7] & 15;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPajieluoVoltageInfoCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanPajieluoVoltageInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[6] & 255) == 255) {
                                TacomaCan.m_stBasicInfo.m_byCellVoltageDataSport = "";
                            } else {
                                TacomaCan.m_stBasicInfo.m_byCellVoltageDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[6] & 255) * 0.1f));
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanAmpInforCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanAmpInforCmd: " + EventUtils.bytesToHexString(bydata));
                            TacomaCan.m_stBasicInfo.iFader = bydata[3] & 255;
                            TacomaCan.m_stBasicInfo.iBalance = bydata[4] & 255;
                            TacomaCan.m_stBasicInfo.bEqualizer = bydata[5] & 255;
                            TacomaCan.m_stBasicInfo.iBass = bydata[6] & 255;
                            TacomaCan.m_stBasicInfo.iTreble = bydata[7] & 255;
                            TacomaCan.m_stBasicInfo.iMiddle = bydata[8] & 255;
                            TacomaCan.m_stBasicInfo.bPunch = bydata[9] & 255;
                            TacomaCan.m_stBasicInfo.iVolume = bydata[10] & 255;
                            TacomaCan.m_stBasicInfo.bSurroundType = bydata[11] & 255;
                            TacomaCan.m_stBasicInfo.bListeningPosition = bydata[12] & 255;
                            TacomaCan.m_stBasicInfo.bPremidiaHD = bydata[13] & 255;
                            TacomaCan.m_stBasicInfo.bSCV = bydata[14] & 255;
                            TacomaCan.m_stBasicInfo.bDolbyVolume = bydata[15] & 255;
                            if ((bydata[16] & 1) > 0) {
                                TacomaCan.m_stBasicInfo.bAmplifier = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bAmplifier = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        private void onXbsMidiaInfoEvt(byte[] bydata) {
                            if (bydata.length < 3) {
                                return;
                            }
                            if (bydata[3] != 6 && bydata[3] != 16) {
                                TacomaCan.this.mContext.sendBroadcastAsUser(new Intent("startConsole"), UserHandle.ALL);
                            }
                            TacomaCan.this.mHandler.removeMessages(4152);
                            TacomaCan.this.mHandler.removeMessages(4153);
                            if (bydata[3] == 16) {
                                Intent intent = new Intent("showGongFang");
                                intent.putExtra("shownum", true);
                                TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                if (TacomaCan.mApp != null && TacomaCan.mApp.getEvtService() != null) {
                                    try {
                                        int validMode = TacomaCan.mApp.getEvtService().getValidMode();
                                        Log.i(TacomaCan.TAG, "onXbsMidiaInfoEvt: " + validMode);
                                        if (validMode != 30) {
                                            for (int i = 0; i < 2; i++) {
                                                if (TacomaCan.mApp != null) {
                                                    TacomaCan.sendBroadcastCanKeyExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 85);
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
                                TacomaCan.this.mHandler.sendEmptyMessageDelayed(4152, 0L);
                                return;
                            }
                            Intent intent2 = new Intent("showGongFang");
                            intent2.putExtra("shownum", false);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            TacomaCan.this.mHandler.sendEmptyMessageDelayed(4153, 0L);
                        }

                        private void onXbsCommandInfiKeyEvt(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "***onXbsCommandInfiKeyEvt***: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                int unused = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused2 = TacomaCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused3 = TacomaCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(TacomaCan.TAG, "iCanCar_button == " + TacomaCan.iCanCar_button);
                                    int unused4 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused5 = TacomaCan.receive_can_key_time = 0;
                                if (TacomaCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused6 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (TacomaCan.iCanCar_button <= 255) {
                                        if (TacomaCan.iCanCar_button != 1 && TacomaCan.iCanCar_button != 2) {
                                            if (TacomaCan.iCanCar_button == 3) {
                                                int unused7 = TacomaCan.g_byKeyVal = 2;
                                            } else if (TacomaCan.iCanCar_button != 4 && TacomaCan.iCanCar_button != 5) {
                                                if (TacomaCan.iCanCar_button == 6) {
                                                    int unused8 = TacomaCan.g_byKeyVal = 2;
                                                } else if (TacomaCan.iCanCar_button == 7) {
                                                    int unused9 = TacomaCan.g_byKeyVal = 16;
                                                } else if (TacomaCan.iCanCar_button == 8) {
                                                    int unused10 = TacomaCan.g_byKeyVal = 85;
                                                } else if (TacomaCan.iCanCar_button == 11) {
                                                    int unused11 = TacomaCan.g_byKeyVal = 55;
                                                } else if (TacomaCan.iCanCar_button == 13) {
                                                    if ((TacomaCan.this.mCustomerType == 61 && (TacomaCan.this.mLogoType == 34 || TacomaCan.this.mLogoType == 35)) || TacomaCan.this.mLogoType == 33 || TacomaCan.this.mLogoType == 36) {
                                                        try {
                                                            Intent intent = new Intent();
                                                            intent.addCategory("android.intent.category.LAUNCHER");
                                                            Intent intent2 = new Intent(EventUtils.NAV_SET_GOTO_PAGE);
                                                            intent2.putExtra("GotoPageNum", 5);
                                                            TacomaCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                                            intent.setComponent(new ComponentName(EventUtils.SET_MODE_PACKAGE_NAME, EventUtils.SET_MODE_CLASS_NAME));
                                                            Bundle bundle = new Bundle();
                                                            bundle.putInt("GotoPageNum", 5);
                                                            intent.putExtras(bundle);
                                                            intent.setFlags(270532608);
                                                            TacomaCan.this.mContext.startActivity(intent);
                                                        } catch (Exception unused12) {
                                                        }
                                                    }
                                                } else if (TacomaCan.iCanCar_button == 80 || TacomaCan.iCanCar_button == 81) {
                                                    if (TacomaCan.iCanCar_button == 80) {
                                                        int unused13 = TacomaCan.iCanCar_button50 = 1;
                                                    }
                                                    int unused14 = TacomaCan.g_byKeyVal = 114;
                                                } else if (TacomaCan.iCanCar_button == 32) {
                                                    int unused15 = TacomaCan.g_byKeyVal = EventUtils.CARTYPE_2016EXLORER_LO;
                                                }
                                            } else {
                                                int unused16 = TacomaCan.g_byKeyVal = 3;
                                            }
                                        }
                                        int unused17 = TacomaCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                TacomaCan.access$2908();
                                if (TacomaCan.iCanCar_button == 13) {
                                    int unused18 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (TacomaCan.this.mLogoType == 33 || TacomaCan.this.mLogoType == 36) {
                                        try {
                                            Intent intent3 = new Intent();
                                            intent3.addCategory("android.intent.category.LAUNCHER");
                                            Intent intent4 = new Intent(EventUtils.NAV_SET_GOTO_PAGE);
                                            intent4.putExtra("GotoPageNum", 5);
                                            TacomaCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                                            intent3.setComponent(new ComponentName(EventUtils.SET_MODE_PACKAGE_NAME, EventUtils.SET_MODE_CLASS_NAME));
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putInt("GotoPageNum", 5);
                                            intent3.putExtras(bundle2);
                                            intent3.setFlags(270532608);
                                            TacomaCan.this.mContext.startActivity(intent3);
                                        } catch (Exception unused19) {
                                        }
                                    }
                                } else {
                                    int unused20 = TacomaCan.g_byKeyVal = 0;
                                }
                            }
                            if (TacomaCan.iCAN_RECE_BUTTON_FLAG != 0 || TacomaCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(TacomaCan.TAG, "Can key Num == " + TacomaCan.g_byKeyVal);
                            if (TacomaCan.iCanCar_button50 == 1 && TacomaCan.g_byKeyVal == 114) {
                                int unused21 = TacomaCan.iCanCar_button50 = 0;
                                TacomaCan.this.sendINFITICarKey(17, (byte) 1);
                                TacomaCan.this.sendINFITICarKey(17, (byte) 0);
                            }
                            if (TacomaCan.mApp != null) {
                                TacomaCan.sendBroadcastCanKeyExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", TacomaCan.g_byKeyVal);
                            }
                            int unused22 = TacomaCan.g_byKeyVal = 0;
                        }

                        private void onXbsInfiCarVolEvt(byte[] bydata) {
                            int i = bydata[6] & 255;
                            if ((i < 0 || i > 40) && i != 255) {
                                return;
                            }
                            Intent intent = new Intent(EventUtils.CAR_MAIN_VOL_EVT);
                            intent.putExtra(EventUtils.CAR_MAIN_VOL_EVT_TRA, i & 255);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            if (TacomaCan.this.mProvider != null) {
                                TacomaCan.this.mProvider.updateRecord("infiQ50Volume", i + "");
                            }
                        }

                        private void onXbsInfi360InfoEvt(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "onXbsInfi360InfoEvt: " + EventUtils.bytesToHexString(bydata));
                            if (TacomaCan.mApp == null || TacomaCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (!TacomaCan.mApp.getEvtService().IsBackCarConneted()) {
                                    if (TacomaCan.this.mLogoType != 40) {
                                        if ((bydata[3] & 255 & 2) > 0) {
                                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 8);
                                            TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                            TacomaCan.this.mCheckInCam = false;
                                        } else {
                                            Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                            intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                            TacomaCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                            TacomaCan.this.mCheckInCam = true;
                                        }
                                        try {
                                            Thread.sleep(1000L);
                                        } catch (InterruptedException e) {
                                            e.printStackTrace();
                                        }
                                    }
                                    EventUtils.sendBroadcast(TacomaCan.this.mContext, EventUtils.ZXW_CAN_XBS_INF_360_EVT, bydata);
                                    return;
                                }
                                EventUtils.sendBroadcast(TacomaCan.this.mContext, EventUtils.ZXW_CAN_XBS_INF_360_EVT, bydata);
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
                                    if (byData[i + 2] != TacomaCan.this.mAirData_Crown[i]) {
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
                                    boolean unused = TacomaCan.this.mFirstTimer;
                                }
                                TacomaCan.this.mFirstTimer = false;
                                ArrayCopyUtil.arraycopy(byData, 3, TacomaCan.this.mAirData_Crown, 0, 5);
                                if (TacomaCan.this.mAirSupplierID != 1) {
                                    EventUtils.sendBroadcast(TacomaCan.this.mContext, EventUtils.MCU_CAR_AIR_INFO_CROWN, TacomaCan.this.mAirData_Crown);
                                }
                            }
                        }

                        private void onCrownCarAirInforEvt_Other(byte[] byData) {
                            boolean z;
                            boolean z2;
                            Log.i(TacomaCan.TAG, "onCrownCarAirInforEvt_Other " + EventUtils.bytesToHexString(byData));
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
                                    if (byData[i + 2] != TacomaCan.this.mAirData_Crown_other[i]) {
                                        z = i != 4;
                                        z2 = true;
                                        break;
                                    }
                                    i++;
                                }
                            }
                            if (z2) {
                                if (z) {
                                    boolean unused = TacomaCan.this.mFirstTimer;
                                }
                                TacomaCan.this.mFirstTimer = false;
                                ArrayCopyUtil.arraycopy(byData, 3, TacomaCan.this.mAirData_Crown_other, 0, 5);
                                if (TacomaCan.this.mAirSupplierID != 1) {
                                    EventUtils.sendBroadcast(TacomaCan.this.mContext, EventUtils.MCU_CAR_AIR_INFO_CROWN_OTHER, TacomaCan.this.mAirData_Crown_other);
                                }
                            }
                        }

                        public void OnHandleXfyCarAirInfo(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleXfyCarAirInfo: " + EventUtils.bytesToHexString(bydata));
                            boolean z = false;
                            if (bydata[2] == 9) {
                                ArrayCopyUtil.arraycopy(bydata, 3, TacomaCan.this.mXBSAirData, 0, 9);
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 3, TacomaCan.this.mXBSAirData, 0, 8);
                            }
                            if (!Arrays.equals(TacomaCan.this.mXBSAirData, TacomaCan.this.mXBSAirDataOld)) {
                                ArrayCopyUtil.arraycopy(TacomaCan.this.mXBSAirData, 0, TacomaCan.this.mXBSAirDataOld, 0, TacomaCan.this.mXBSAirData.length);
                                z = true;
                            }
                            if (z) {
                                TacomaCan.this.refreshCamryAirInfor(TacomaCan.this.mXBSAirData);
                                TacomaCan.this.mHandler.sendEmptyMessage(4096);
                            }
                        }

                        private void OnHandleMACanCarSetInfoCmdCs95(byte[] bydata) {
                            Log.e(TacomaCan.TAG, "-----------------OnHandleMACanCarSetInfoCmdCs95-------------" + EventUtils.bytesToHexString(bydata));
                            TacomaCan.this.mContext.sendBroadcast(new Intent(EventUtils.CS75_CAR_SET_INFO_CMD).putExtra(EventUtils.CS75_CAR_SET_INFO, bydata));
                        }

                        public void OnHandleCanWheelTrackCmdK3(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(TacomaCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            int unused = TacomaCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = TacomaCan.m_iWheelTrackData & 32767;
                            if ((TacomaCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = TacomaCan.BIT_ON((SupportMenu.USER_MASK - TacomaCan.m_iWheelTrackData) / 138, 7);
                            } else {
                                iBIT_ON = i / 138;
                            }
                            if (TacomaCan.mApp != null) {
                                TacomaCan.sendBroadcastCanDataExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "***OnHandleCanKeyCmd***: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                int unused = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused2 = TacomaCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused3 = TacomaCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(TacomaCan.TAG, "iCanCar_button == " + TacomaCan.iCanCar_button);
                                    int unused4 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused5 = TacomaCan.receive_can_key_time = 0;
                                if (TacomaCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused6 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (TacomaCan.iCanCar_button <= 255) {
                                        if (TacomaCan.iCanCar_button == 1) {
                                            if (TacomaCan.this.mCarType == 93 || TacomaCan.this.mCarType == 92) {
                                                int unused7 = TacomaCan.g_byKeyVal = 0;
                                            } else {
                                                int unused8 = TacomaCan.g_byKeyVal = 18;
                                            }
                                        } else if (TacomaCan.iCanCar_button == 2) {
                                            if (TacomaCan.this.mCarType == 93 || TacomaCan.this.mCarType == 92) {
                                                int unused9 = TacomaCan.g_byKeyVal = 0;
                                            } else {
                                                int unused10 = TacomaCan.g_byKeyVal = 19;
                                            }
                                        } else if (TacomaCan.iCanCar_button == 3) {
                                            if ((TacomaCan.this.mAirSupplierID != 1 || TacomaCan.this.mCarType != 334) && TacomaCan.this.mCustomerType == 4 && TacomaCan.this.mLogoType != 137 && TacomaCan.this.mLogoType == 136) {
                                                int unused11 = TacomaCan.g_byKeyVal = 2;
                                            } else {
                                                int unused12 = TacomaCan.g_byKeyVal = 2;
                                            }
                                        } else if (TacomaCan.iCanCar_button == 4) {
                                            if ((TacomaCan.this.mAirSupplierID != 1 || TacomaCan.this.mCarType != 334) && TacomaCan.this.mCustomerType == 4 && TacomaCan.this.mLogoType != 137 && TacomaCan.this.mLogoType != 136) {
                                                int unused13 = TacomaCan.g_byKeyVal = 3;
                                            } else {
                                                int unused14 = TacomaCan.g_byKeyVal = 3;
                                            }
                                        } else if (TacomaCan.iCanCar_button == 5) {
                                            int unused15 = TacomaCan.g_byKeyVal = 17;
                                        } else if (TacomaCan.iCanCar_button == 6) {
                                            if (TacomaCan.this.mAirSupplierID != 11 || (TacomaCan.this.mCarType != 30 && TacomaCan.this.mCarType != 31)) {
                                                int unused16 = TacomaCan.g_byKeyVal = 22;
                                            } else {
                                                int unused17 = TacomaCan.g_byKeyVal = 116;
                                            }
                                        } else if (TacomaCan.iCanCar_button == 7) {
                                            int unused18 = TacomaCan.g_byKeyVal = 16;
                                        } else if (TacomaCan.iCanCar_button == 8) {
                                            if (TacomaCan.this.mLogoType == 335) {
                                                int unused19 = TacomaCan.g_byKeyVal = 116;
                                            } else if (TacomaCan.this.mAirSupplierID != 5 || (TacomaCan.this.mCarType != 143 && TacomaCan.this.mCarType != 144 && TacomaCan.this.mCarType != 145 && TacomaCan.this.mCarType != 146)) {
                                                if ((TacomaCan.this.mAirSupplierID == 17 || TacomaCan.this.mLogoType == 166) && TacomaCan.this.isLunarSetting()) {
                                                    int unused20 = TacomaCan.g_byKeyVal = 116;
                                                } else {
                                                    int unused21 = TacomaCan.g_byKeyVal = 17;
                                                }
                                            } else {
                                                int unused22 = TacomaCan.g_byKeyVal = 116;
                                            }
                                        } else if (TacomaCan.iCanCar_button == 9) {
                                            if (TacomaCan.this.mAirSupplierID != 11 || (TacomaCan.this.mLogoType != 35 && TacomaCan.this.mLogoType != 34 && TacomaCan.this.mLogoType != 33)) {
                                                int unused23 = TacomaCan.g_byKeyVal = 23;
                                            } else {
                                                try {
                                                    if (TacomaCan.mApp != null && TacomaCan.mApp.getEvtService() != null && TacomaCan.mApp.getEvtService().GetBTStatus() > 3) {
                                                        int unused24 = TacomaCan.g_byKeyVal = 23;
                                                    }
                                                } catch (RemoteException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        } else if (TacomaCan.iCanCar_button == 10) {
                                            int unused25 = TacomaCan.g_byKeyVal = 22;
                                        } else if (TacomaCan.iCanCar_button == 11) {
                                            int unused26 = TacomaCan.g_byKeyVal = 9;
                                        } else if (TacomaCan.iCanCar_button == 17) {
                                            int unused27 = TacomaCan.g_byKeyVal = 23;
                                        } else if (TacomaCan.iCanCar_button == 19) {
                                            int unused28 = TacomaCan.g_byKeyVal = 3;
                                        } else if (TacomaCan.iCanCar_button == 20) {
                                            int unused29 = TacomaCan.g_byKeyVal = 2;
                                        } else if (TacomaCan.iCanCar_button == 21) {
                                            if (TacomaCan.this.mAirSupplierID != 11 || (TacomaCan.this.mCarType != 30 && TacomaCan.this.mCarType != 31)) {
                                                int unused30 = TacomaCan.g_byKeyVal = 9;
                                            } else {
                                                int unused31 = TacomaCan.g_byKeyVal = 85;
                                            }
                                        } else if (TacomaCan.iCanCar_button == 22) {
                                            if (TacomaCan.this.mAirSupplierID != 11 || (TacomaCan.this.mCarType != 30 && TacomaCan.this.mCarType != 31)) {
                                                int unused32 = TacomaCan.g_byKeyVal = 6;
                                            } else {
                                                int unused33 = TacomaCan.g_byKeyVal = 16;
                                            }
                                        } else if (TacomaCan.iCanCar_button == 23) {
                                            if (TacomaCan.this.mCarType == 93 || TacomaCan.this.mCarType == 92) {
                                                int unused34 = TacomaCan.g_byKeyVal = 0;
                                            } else {
                                                int unused35 = TacomaCan.g_byKeyVal = 17;
                                            }
                                        } else if (TacomaCan.iCanCar_button == 24) {
                                            if (TacomaCan.this.mAirSupplierID == 25) {
                                                int unused36 = TacomaCan.g_byKeyVal = 9;
                                            } else {
                                                int unused37 = TacomaCan.g_byKeyVal = 0;
                                            }
                                        } else if (TacomaCan.iCanCar_button == 25) {
                                            if (TacomaCan.this.mAirSupplierID == 25) {
                                                int unused38 = TacomaCan.g_byKeyVal = EventUtils.CARTYPE_2016EXLORER_LO;
                                            } else {
                                                int unused39 = TacomaCan.g_byKeyVal = 0;
                                            }
                                        } else if (TacomaCan.iCanCar_button == 96) {
                                            int unused40 = TacomaCan.g_byKeyVal = 116;
                                        } else if (TacomaCan.iCanCar_button == 97) {
                                            int unused41 = TacomaCan.g_byKeyVal = 6;
                                        } else if (TacomaCan.iCanCar_button == 129) {
                                            int unused42 = TacomaCan.g_byKeyVal = 18;
                                        } else if (TacomaCan.iCanCar_button == 130) {
                                            int unused43 = TacomaCan.g_byKeyVal = 19;
                                        } else if (TacomaCan.iCanCar_button == 131) {
                                            int unused44 = TacomaCan.g_byKeyVal = 3;
                                        } else if (TacomaCan.iCanCar_button == 132) {
                                            int unused45 = TacomaCan.g_byKeyVal = 2;
                                        } else if (TacomaCan.iCanCar_button == 133) {
                                            int unused46 = TacomaCan.g_byKeyVal = 3;
                                        } else if (TacomaCan.iCanCar_button == 134) {
                                            int unused47 = TacomaCan.g_byKeyVal = 2;
                                        } else if (TacomaCan.iCanCar_button == 135) {
                                            if (TacomaCan.this.mCarType == 240 || TacomaCan.this.mCarType == 252 || TacomaCan.this.mCarType == 249 || TacomaCan.this.mCarType == 241 || TacomaCan.this.mCarType == 269 || TacomaCan.this.mCarType == 272 || TacomaCan.this.mCarType == 279) {
                                                int unused48 = TacomaCan.g_byKeyVal = 17;
                                            } else {
                                                int unused49 = TacomaCan.g_byKeyVal = 1;
                                            }
                                        } else if (TacomaCan.iCanCar_button == 136) {
                                            int unused50 = TacomaCan.g_byKeyVal = 16;
                                        } else if (TacomaCan.iCanCar_button != 144 && TacomaCan.iCanCar_button != 145) {
                                            if (TacomaCan.iCanCar_button == 146) {
                                                int unused51 = TacomaCan.g_byKeyVal = 9;
                                            } else if (TacomaCan.iCanCar_button == 147) {
                                                int unused52 = TacomaCan.g_byKeyVal = 6;
                                            } else if (TacomaCan.iCanCar_button == 148) {
                                                int unused53 = TacomaCan.g_byKeyVal = 12;
                                            } else if (TacomaCan.iCanCar_button == 149) {
                                                int unused54 = TacomaCan.g_byKeyVal = 17;
                                            } else if (TacomaCan.iCanCar_button == 170) {
                                                int unused55 = TacomaCan.g_byKeyVal = 15;
                                            } else if (TacomaCan.iCanCar_button == 177) {
                                                int unused56 = TacomaCan.g_byKeyVal = EventUtils.CARTYPE_TOYOTA_ALPHA_HI;
                                            } else if (TacomaCan.iCanCar_button == 178) {
                                                int unused57 = TacomaCan.g_byKeyVal = 242;
                                            } else if (TacomaCan.iCanCar_button == 179) {
                                                int unused58 = TacomaCan.g_byKeyVal = EventUtils.CARTYPE_FORD_RANGER_LO;
                                            } else if (TacomaCan.iCanCar_button == 180) {
                                                int unused59 = TacomaCan.g_byKeyVal = EventUtils.CARTYPE_FORD_RANGER_HI;
                                            } else if (TacomaCan.iCanCar_button == 181) {
                                                int unused60 = TacomaCan.g_byKeyVal = 6;
                                            } else if (TacomaCan.iCanCar_button == 182) {
                                                int unused61 = TacomaCan.g_byKeyVal = 17;
                                            } else if (TacomaCan.iCanCar_button == 183) {
                                                int unused62 = TacomaCan.g_byKeyVal = 0;
                                                TacomaCan.this.mHandler.removeMessages(TacomaCan.WHAT_CAN_CAR_CONSOLE_EVT);
                                                Message messageObtainMessage = TacomaCan.this.mHandler.obtainMessage();
                                                messageObtainMessage.what = TacomaCan.WHAT_CAN_CAR_CONSOLE_EVT;
                                                messageObtainMessage.arg1 = 100;
                                                TacomaCan.this.mHandler.sendMessage(messageObtainMessage);
                                            } else if (TacomaCan.iCanCar_button == 184) {
                                                int unused63 = TacomaCan.g_byKeyVal = 12;
                                            }
                                        } else {
                                            int unused64 = TacomaCan.g_byKeyVal = 14;
                                        }
                                        int unused65 = TacomaCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                TacomaCan.access$2908();
                                if (TacomaCan.iCanCar_button == 1) {
                                    int unused66 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused67 = TacomaCan.g_byKeyVal = 18;
                                } else if (TacomaCan.iCanCar_button == 2) {
                                    int unused68 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused69 = TacomaCan.g_byKeyVal = 19;
                                } else if (TacomaCan.iCanCar_button == 7) {
                                    if (TacomaCan.receive_can_key_time == 3) {
                                        int unused70 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        if (TacomaCan.this.mLogoType == 243 || TacomaCan.this.mLogoType == 243) {
                                            int unused71 = TacomaCan.g_byKeyVal = 21;
                                        } else {
                                            int unused72 = TacomaCan.g_byKeyVal = 17;
                                        }
                                    }
                                } else if (TacomaCan.iCanCar_button == 3) {
                                    if (TacomaCan.receive_can_key_time == 3) {
                                        int unused73 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused74 = TacomaCan.g_byKeyVal = 7;
                                    }
                                } else if (TacomaCan.iCanCar_button == 4) {
                                    if (TacomaCan.receive_can_key_time == 3) {
                                        int unused75 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused76 = TacomaCan.g_byKeyVal = 8;
                                    }
                                } else if (TacomaCan.iCanCar_button == 129) {
                                    int unused77 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused78 = TacomaCan.g_byKeyVal = 18;
                                } else if (TacomaCan.iCanCar_button == 130) {
                                    int unused79 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused80 = TacomaCan.g_byKeyVal = 19;
                                } else if (TacomaCan.iCanCar_button == 131) {
                                    if (TacomaCan.receive_can_key_time == 3) {
                                        int unused81 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused82 = TacomaCan.g_byKeyVal = 8;
                                    }
                                } else if (TacomaCan.iCanCar_button == 132) {
                                    if (TacomaCan.receive_can_key_time == 3) {
                                        int unused83 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused84 = TacomaCan.g_byKeyVal = 7;
                                    }
                                } else if (TacomaCan.iCanCar_button == 133) {
                                    if (TacomaCan.receive_can_key_time == 3) {
                                        int unused85 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused86 = TacomaCan.g_byKeyVal = 8;
                                    }
                                } else if (TacomaCan.iCanCar_button == 134) {
                                    if (TacomaCan.receive_can_key_time == 3) {
                                        int unused87 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused88 = TacomaCan.g_byKeyVal = 7;
                                    }
                                } else if (TacomaCan.iCanCar_button == 135) {
                                    int unused89 = TacomaCan.g_byKeyVal = 1;
                                } else {
                                    int unused90 = TacomaCan.g_byKeyVal = 0;
                                }
                            }
                            if (TacomaCan.iCAN_RECE_BUTTON_FLAG != 0 || TacomaCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(TacomaCan.TAG, "Can key Num == " + TacomaCan.g_byKeyVal);
                            if (TacomaCan.mApp != null) {
                                TacomaCan.sendBroadcastCanKeyExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", TacomaCan.g_byKeyVal);
                            }
                            int unused91 = TacomaCan.g_byKeyVal = 0;
                        }

                        public void OnHandleInFiCanKeyCmd(byte[] bydata) {
                            int unused = TacomaCan.receive_can_key_time = 0;
                            if (bydata[4] <= 255) {
                                if (bydata[4] == 31) {
                                    int unused2 = TacomaCan.g_byKeyVal = 18;
                                } else if (bydata[4] == 30) {
                                    int unused3 = TacomaCan.g_byKeyVal = 19;
                                } else if (bydata[4] == 6) {
                                    int unused4 = TacomaCan.g_byKeyVal = 3;
                                } else if (bydata[4] == 7) {
                                    int unused5 = TacomaCan.g_byKeyVal = 2;
                                } else if (bydata[4] == 33) {
                                    int unused6 = TacomaCan.g_byKeyVal = 16;
                                } else if (bydata[4] == 32) {
                                    int unused7 = TacomaCan.g_byKeyVal = 17;
                                } else if (bydata[4] == 13) {
                                    int unused8 = TacomaCan.g_byKeyVal = 23;
                                } else if (bydata[4] == 14) {
                                    int unused9 = TacomaCan.g_byKeyVal = 22;
                                } else if (bydata[4] == 1) {
                                    int unused10 = TacomaCan.g_byKeyVal = 3;
                                } else if (bydata[4] == 2) {
                                    int unused11 = TacomaCan.g_byKeyVal = 2;
                                } else if (bydata[4] == 8) {
                                    int unused12 = TacomaCan.g_byKeyVal = 9;
                                } else if (bydata[4] == 9) {
                                    int unused13 = TacomaCan.g_byKeyVal = 51;
                                } else if (bydata[4] == 33) {
                                    int unused14 = TacomaCan.g_byKeyVal = 16;
                                }
                                if (TacomaCan.g_byKeyVal != 0) {
                                    Log.i(TacomaCan.TAG, "Can key Num == " + TacomaCan.g_byKeyVal);
                                    if (TacomaCan.mApp != null) {
                                        TacomaCan.sendBroadcastCanKeyExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", TacomaCan.g_byKeyVal);
                                    }
                                    int unused15 = TacomaCan.g_byKeyVal = 0;
                                }
                            }
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            TacomaCan.mbyDoorData = (byte) (bydata[3] & 241);
                            if (TacomaCan.this.bYouTaiCar) {
                                if ((bydata[3] & 128) > 0) {
                                    TacomaCan.m_stBasicInfo.bDoorFLeftOn = true;
                                } else {
                                    TacomaCan.m_stBasicInfo.bDoorFLeftOn = false;
                                }
                                if ((bydata[3] & 64) > 0) {
                                    TacomaCan.m_stBasicInfo.bDoorFRightOn = true;
                                } else {
                                    TacomaCan.m_stBasicInfo.bDoorFRightOn = false;
                                }
                            } else {
                                if ((bydata[3] & 128) > 0) {
                                    TacomaCan.m_stBasicInfo.bDoorFRightOn = true;
                                } else {
                                    TacomaCan.m_stBasicInfo.bDoorFRightOn = false;
                                }
                                if ((bydata[3] & 64) > 0) {
                                    TacomaCan.m_stBasicInfo.bDoorFLeftOn = true;
                                } else {
                                    TacomaCan.m_stBasicInfo.bDoorFLeftOn = false;
                                }
                            }
                            if ((bydata[3] & 32) > 0) {
                                TacomaCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                TacomaCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TacomaCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (TacomaCan.this.mLogoType == 335) {
                                if ((bydata[4] & 128) > 0) {
                                    TacomaCan.m_stBasicInfo.bFrontCoverOn = true;
                                } else {
                                    TacomaCan.m_stBasicInfo.bFrontCoverOn = false;
                                }
                            }
                            if (TacomaCan.this.mLogoType == 335) {
                                if (TacomaCan.m_stBasicInfo.bFrontCoverOn) {
                                    TacomaCan.mbyDoorData = (byte) (TacomaCan.BIT_ON(TacomaCan.mbyDoorData, 2) & 255);
                                } else {
                                    TacomaCan.mbyDoorData = (byte) (TacomaCan.BIT_OFF(TacomaCan.mbyDoorData, 2) & 255);
                                }
                            }
                            if (TacomaCan.this.mAirSupplierID == 4 && Build.VERSION.SDK_INT >= 25 && (TacomaCan.this.mCarType == 73 || TacomaCan.this.mCarType == 74 || TacomaCan.this.mCarType == 75)) {
                                if ((bydata[3] & 2) > 0) {
                                    TacomaCan.m_stBasicInfo.bDoorFRightOn = true;
                                } else {
                                    TacomaCan.m_stBasicInfo.bDoorFRightOn = false;
                                }
                                if ((bydata[3] & 1) > 0) {
                                    TacomaCan.m_stBasicInfo.bDoorFLeftOn = true;
                                } else {
                                    TacomaCan.m_stBasicInfo.bDoorFLeftOn = false;
                                }
                                if ((bydata[3] & 8) > 0) {
                                    TacomaCan.m_stBasicInfo.bDoorRRightOn = true;
                                } else {
                                    TacomaCan.m_stBasicInfo.bDoorRRightOn = false;
                                }
                                if ((bydata[3] & 4) > 0) {
                                    TacomaCan.m_stBasicInfo.bDoorRLeftOn = true;
                                } else {
                                    TacomaCan.m_stBasicInfo.bDoorRLeftOn = false;
                                }
                                if ((bydata[3] & 16) > 0) {
                                    TacomaCan.m_stBasicInfo.bBCMCoverOn = true;
                                } else {
                                    TacomaCan.m_stBasicInfo.bBCMCoverOn = false;
                                }
                                if ((bydata[3] & 32) > 0) {
                                    TacomaCan.m_stBasicInfo.bFrontCoverOn = true;
                                } else {
                                    TacomaCan.m_stBasicInfo.bFrontCoverOn = false;
                                }
                                if (TacomaCan.m_stBasicInfo.bFrontCoverOn) {
                                    TacomaCan.mbyDoorData = (byte) (TacomaCan.BIT_ON(TacomaCan.mbyDoorData, 2) & 255);
                                } else {
                                    TacomaCan.mbyDoorData = (byte) (TacomaCan.BIT_OFF(TacomaCan.mbyDoorData, 2) & 255);
                                }
                            }
                            if (TacomaCan.this.mAirSupplierID == 5 && (TacomaCan.this.mCarType == 126 || TacomaCan.this.mCarType == 127 || TacomaCan.this.mCarType == 198 || TacomaCan.this.mCarType == 44 || TacomaCan.this.mCarType == 73 || TacomaCan.this.mCarType == 74 || TacomaCan.this.mCarType == 75)) {
                                if ((bydata[3] & 1) > 0) {
                                    TacomaCan.m_stBasicInfo.bFrontCoverOn = true;
                                } else {
                                    TacomaCan.m_stBasicInfo.bFrontCoverOn = false;
                                }
                                if (TacomaCan.m_stBasicInfo.bFrontCoverOn) {
                                    TacomaCan.mbyDoorData = (byte) (TacomaCan.BIT_ON(TacomaCan.mbyDoorData, 2) & 255);
                                } else {
                                    TacomaCan.mbyDoorData = (byte) (TacomaCan.BIT_OFF(TacomaCan.mbyDoorData, 2) & 255);
                                }
                                if (TacomaCan.this.mCarType != 198) {
                                    int i = bydata[4] & 16;
                                    Intent intent = new Intent(EventUtils.CAN_BASIC_EVT);
                                    intent.putExtra(EventUtils.CAR_BASIC_DATA, i);
                                    TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                            }
                            if (TacomaCan.m_stBasicInfo.bDoorFLeftOn) {
                                TacomaCan.mbyDoorData = (byte) (TacomaCan.BIT_ON(TacomaCan.mbyDoorData, 7) & 255);
                            } else {
                                TacomaCan.mbyDoorData = (byte) (TacomaCan.BIT_OFF(TacomaCan.mbyDoorData, 7) & 255);
                            }
                            if (TacomaCan.m_stBasicInfo.bDoorFRightOn) {
                                TacomaCan.mbyDoorData = (byte) (TacomaCan.BIT_ON(TacomaCan.mbyDoorData, 6) & 255);
                            } else {
                                TacomaCan.mbyDoorData = (byte) (TacomaCan.BIT_OFF(TacomaCan.mbyDoorData, 6) & 255);
                            }
                            if (TacomaCan.m_stBasicInfo.bDoorRLeftOn) {
                                TacomaCan.mbyDoorData = (byte) (TacomaCan.BIT_ON(TacomaCan.mbyDoorData, 5) & 255);
                            } else {
                                TacomaCan.mbyDoorData = (byte) (TacomaCan.BIT_OFF(TacomaCan.mbyDoorData, 5) & 255);
                            }
                            if (TacomaCan.m_stBasicInfo.bDoorRRightOn) {
                                TacomaCan.mbyDoorData = (byte) (TacomaCan.BIT_ON(TacomaCan.mbyDoorData, 4) & 255);
                            } else {
                                TacomaCan.mbyDoorData = (byte) (TacomaCan.BIT_OFF(TacomaCan.mbyDoorData, 4) & 255);
                            }
                            if (TacomaCan.m_stBasicInfo.bBCMCoverOn) {
                                TacomaCan.mbyDoorData = (byte) (TacomaCan.BIT_ON(TacomaCan.mbyDoorData, 3) & 255);
                            } else {
                                TacomaCan.mbyDoorData = (byte) (TacomaCan.BIT_OFF(TacomaCan.mbyDoorData, 3) & 255);
                            }
                            if (TacomaCan.mbyDoorDataOld != TacomaCan.mbyDoorData) {
                                TacomaCan.mbyDoorDataOld = TacomaCan.mbyDoorData;
                                Intent intent2 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent2.putExtra(EventUtils.CAR_DOOR_DATA, TacomaCan.mbyDoorData);
                                TacomaCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                            if ((TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 18) && ((TacomaCan.this.mCarType == 182 || TacomaCan.this.mCarType == 183 || TacomaCan.this.mCarType == 74 || TacomaCan.this.mCarType == 73 || TacomaCan.this.mCarType == 75 || TacomaCan.this.mLogoType == 25 || TacomaCan.this.mLogoType == 24) && bydata[4] != 0 && (TacomaCan.this.mCustomerType != 13 || ((TacomaCan.this.mCarType != 74 && TacomaCan.this.mCarType != 73 && TacomaCan.this.mCarType != 75) || TacomaCan.this.iLandekuluzeYearType != 1)))) {
                                int i2 = bydata[4] & 16;
                                Intent intent3 = new Intent(EventUtils.CAN_BASIC_EVT);
                                intent3.putExtra(EventUtils.CAR_BASIC_DATA, i2);
                                TacomaCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                            }
                            if (TacomaCan.this.mCustomerType != 4 || bydata.length < 5) {
                                return;
                            }
                            byte b = bydata[4];
                            Intent intent4 = new Intent(EventUtils.CAN_BASIC_EVT);
                            intent4.putExtra(EventUtils.CAR_BASIC_DATA, (int) b);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                            Log.i(TacomaCan.TAG, "CAN_BASIC_EVT: " + ((int) b));
                        }

                        public void OnHandleCanWheelTrackCmdCyt(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(TacomaCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            int unused = TacomaCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = TacomaCan.m_iWheelTrackData & 2047;
                            if ((TacomaCan.m_iWheelTrackData & 2048) > 0) {
                                Log.i(TacomaCan.TAG, "right ===  " + i);
                                iBIT_ON = i / 10;
                            } else {
                                iBIT_ON = TacomaCan.BIT_ON(i / 10, 7);
                                Log.i(TacomaCan.TAG, "==== iTrackTmp ===  " + iBIT_ON);
                            }
                            if (TacomaCan.mApp != null) {
                                TacomaCan.sendBroadcastCanDataExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            int i;
                            int unused = TacomaCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            if ((TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 18) && TacomaCan.this.mCarType == 334) {
                                int unused2 = TacomaCan.m_iWheelTrackData;
                                if (TacomaCan.m_iWheelTrackData <= 32768) {
                                    iBIT_ON = 38 - ((TacomaCan.m_iWheelTrackData - 24576) / EventUtils.CARTYPE_XIANDAI_IX35_2018);
                                } else {
                                    iBIT_ON = TacomaCan.BIT_ON(38 - ((40959 - TacomaCan.m_iWheelTrackData) / EventUtils.CARTYPE_XIANDAI_IX35_2018), 7);
                                }
                            } else {
                                int i2 = TacomaCan.m_iWheelTrackData & 2047;
                                if ((TacomaCan.m_iWheelTrackData & 2048) > 0) {
                                    if (TacomaCan.this.mLogoType != 119 && TacomaCan.this.mLogoType != 2520 && TacomaCan.this.mLogoType != 120 && TacomaCan.this.mLogoType != 160 && TacomaCan.this.mLogoType != 159 && TacomaCan.this.mLogoType != 2250 && TacomaCan.this.mLogoType != 2260 && TacomaCan.this.mCarType != 235 && TacomaCan.this.mLogoType != 3500 && TacomaCan.this.mLogoType != 3510) {
                                        if (TacomaCan.this.mAirSupplierID == 12 && (TacomaCan.this.mLogoType == 136 || TacomaCan.this.mLogoType == 138 || TacomaCan.this.mLogoType == 137 || TacomaCan.this.mLogoType == 182 || TacomaCan.this.mLogoType == 183)) {
                                            iBIT_ON = (4095 - TacomaCan.m_iWheelTrackData) / 13;
                                        } else {
                                            iBIT_ON = (4095 - TacomaCan.m_iWheelTrackData) / 10;
                                        }
                                    } else {
                                        iBIT_ON = i2 / 10;
                                    }
                                } else {
                                    if (TacomaCan.this.mAirSupplierID == 12 && (TacomaCan.this.mLogoType == 136 || TacomaCan.this.mLogoType == 138 || TacomaCan.this.mLogoType == 137 || TacomaCan.this.mLogoType == 182 || TacomaCan.this.mLogoType == 183)) {
                                        i = i2 / 13;
                                    } else {
                                        i = i2 / 10;
                                    }
                                    iBIT_ON = TacomaCan.BIT_ON(i, 7);
                                }
                            }
                            Log.i(TacomaCan.TAG, "==== iTrackTmp ===  " + iBIT_ON);
                            if (TacomaCan.mApp != null) {
                                TacomaCan.sendBroadcastCanDataExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd_K3(byte[] bydata) {
                            int iBIT_ON;
                            int unused = TacomaCan.m_iWheelTrackData = bydata[3] & 255;
                            int i = TacomaCan.m_iWheelTrackData & 255;
                            if ((TacomaCan.m_iWheelTrackData & 128) > 0) {
                                iBIT_ON = (255 - TacomaCan.m_iWheelTrackData) / 2;
                            } else {
                                iBIT_ON = TacomaCan.BIT_ON(i / 2, 7);
                            }
                            if (TacomaCan.mApp != null) {
                                TacomaCan.sendBroadcastCanDataExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanRadarInfoCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                TacomaCan.m_stHeadRadarInfo[0] = (byte) TacomaCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                TacomaCan.m_stHeadRadarInfo[1] = (byte) TacomaCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                TacomaCan.m_stHeadRadarInfo[2] = (byte) TacomaCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                TacomaCan.m_stHeadRadarInfo[3] = (byte) TacomaCan.this.iRadarArray[bydata[6]];
                            }
                            if (bydata[7] >= 0 && bydata[7] <= 4) {
                                TacomaCan.m_stBackRadarInfo[0] = (byte) TacomaCan.this.iRadarArray[bydata[7]];
                            }
                            if (bydata[8] >= 0 && bydata[8] <= 4) {
                                TacomaCan.m_stBackRadarInfo[1] = (byte) TacomaCan.this.iRadarArray[bydata[8]];
                            }
                            if (bydata[9] >= 0 && bydata[9] <= 4) {
                                TacomaCan.m_stBackRadarInfo[2] = (byte) TacomaCan.this.iRadarArray[bydata[9]];
                            }
                            if (bydata[10] >= 0 && bydata[10] <= 4) {
                                TacomaCan.m_stBackRadarInfo[3] = (byte) TacomaCan.this.iRadarArray[bydata[10]];
                            }
                            byte[] bArr = {1, TacomaCan.m_stHeadRadarInfo[0], TacomaCan.m_stHeadRadarInfo[1], TacomaCan.m_stHeadRadarInfo[2], TacomaCan.m_stHeadRadarInfo[3], TacomaCan.m_stBackRadarInfo[0], TacomaCan.m_stBackRadarInfo[1], TacomaCan.m_stBackRadarInfo[2], TacomaCan.m_stBackRadarInfo[3]};
                            if (TacomaCan.mApp == null || TacomaCan.mApp.getEvtService() == null) {
                                return;
                            }
                            EventUtils.sendBroadcastRadar(TacomaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                        }

                        public void OnHandleCanBackRadarPajieluoInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 7) {
                                TacomaCan.m_stBackRadarInfo[0] = (byte) TacomaCan.this.iRadarArray3[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 7) {
                                TacomaCan.m_stBackRadarInfo[1] = (byte) TacomaCan.this.iRadarArray3[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 7) {
                                TacomaCan.m_stBackRadarInfo[2] = (byte) TacomaCan.this.iRadarArray3[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 7) {
                                TacomaCan.m_stBackRadarInfo[3] = (byte) TacomaCan.this.iRadarArray3[bydata[6]];
                            }
                            byte[] bArr = {1, -96, -96, -96, -96, TacomaCan.m_stBackRadarInfo[0], TacomaCan.m_stBackRadarInfo[1], TacomaCan.m_stBackRadarInfo[2], TacomaCan.m_stBackRadarInfo[3]};
                            if (TacomaCan.mApp == null || TacomaCan.mApp.getEvtService() == null) {
                                return;
                            }
                            EventUtils.sendBroadcastRadar(TacomaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                        }

                        public void OnHandleCanBackRadarOulandInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 2) {
                                TacomaCan.m_stBackRadarInfo[0] = (byte) TacomaCan.this.iRadarArray2[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 2) {
                                TacomaCan.m_stBackRadarInfo[1] = (byte) TacomaCan.this.iRadarArray2[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 2) {
                                TacomaCan.m_stBackRadarInfo[2] = (byte) TacomaCan.this.iRadarArray2[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 2) {
                                TacomaCan.m_stBackRadarInfo[3] = (byte) TacomaCan.this.iRadarArray2[bydata[6]];
                            }
                            byte[] bArr = {1, -96, -96, -96, -96, TacomaCan.m_stBackRadarInfo[0], TacomaCan.m_stBackRadarInfo[1], TacomaCan.m_stBackRadarInfo[2], TacomaCan.m_stBackRadarInfo[3]};
                            if (TacomaCan.mApp == null || TacomaCan.mApp.getEvtService() == null) {
                                return;
                            }
                            EventUtils.sendBroadcastRadar(TacomaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                        }

                        public void OnHandleCanInfiQ50LBackRadarInfoCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanInfiQ50LBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 8) {
                                TacomaCan.m_stBackRadarInfo[0] = (byte) TacomaCan.this.iRadarArray3[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 8) {
                                TacomaCan.m_stBackRadarInfo[1] = (byte) TacomaCan.this.iRadarArray3[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 8) {
                                TacomaCan.m_stBackRadarInfo[2] = (byte) TacomaCan.this.iRadarArray3[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 8) {
                                TacomaCan.m_stBackRadarInfo[3] = (byte) TacomaCan.this.iRadarArray3[bydata[6]];
                            }
                            byte[] bArr = {1, TacomaCan.m_stHeadRadarInfo[0], TacomaCan.m_stHeadRadarInfo[1], TacomaCan.m_stHeadRadarInfo[2], TacomaCan.m_stHeadRadarInfo[3], TacomaCan.m_stBackRadarInfo[0], TacomaCan.m_stBackRadarInfo[1], TacomaCan.m_stBackRadarInfo[2], TacomaCan.m_stBackRadarInfo[3]};
                            if (TacomaCan.mApp == null || TacomaCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (TacomaCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(TacomaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                } else {
                                    EventUtils.sendBroadcastRadar(TacomaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            if (TacomaCan.this.mAirSupplierID == 5 && TacomaCan.this.mCarType == 236) {
                                if (bydata[3] >= 0 && bydata[3] <= 10) {
                                    TacomaCan.m_stBackRadarInfo[0] = (byte) TacomaCan.this.iRadarArray2[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 10) {
                                    TacomaCan.m_stBackRadarInfo[1] = (byte) TacomaCan.this.iRadarArray2[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 10) {
                                    TacomaCan.m_stBackRadarInfo[2] = (byte) TacomaCan.this.iRadarArray2[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 10) {
                                    TacomaCan.m_stBackRadarInfo[3] = (byte) TacomaCan.this.iRadarArray2[bydata[6]];
                                }
                            } else {
                                if (bydata[3] >= 0 && bydata[3] <= 4) {
                                    TacomaCan.m_stBackRadarInfo[0] = (byte) TacomaCan.this.iRadarArray[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 4) {
                                    TacomaCan.m_stBackRadarInfo[1] = (byte) TacomaCan.this.iRadarArray[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 4) {
                                    TacomaCan.m_stBackRadarInfo[2] = (byte) TacomaCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 4) {
                                    TacomaCan.m_stBackRadarInfo[3] = (byte) TacomaCan.this.iRadarArray[bydata[6]];
                                }
                            }
                            if ((bydata[7] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.bRadarShowOn = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.bRadarShowOn = 0;
                            }
                            if ((bydata[7] & 64) > 0) {
                                TacomaCan.m_stBasicInfo.bRadarDistanceFar = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.bRadarDistanceFar = 0;
                            }
                            if ((bydata[7] & 32) > 0) {
                                TacomaCan.m_stBasicInfo.bRadarPower = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.bRadarPower = 0;
                            }
                            if (TacomaCan.this.mAirSupplierID == 12) {
                                TacomaCan.m_stBasicInfo.bRadarSound = (bydata[7] & 16) > 0;
                            } else if ((bydata[7] & 16) > 0) {
                                TacomaCan.m_stBasicInfo.bFrontRadarDistanceFar = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.bFrontRadarDistanceFar = 0;
                            }
                            TacomaCan.m_stBasicInfo.byRadarVolVal = bydata[7] & 7;
                            byte[] bArr = {1, TacomaCan.m_stHeadRadarInfo[0], TacomaCan.m_stHeadRadarInfo[1], TacomaCan.m_stHeadRadarInfo[2], TacomaCan.m_stHeadRadarInfo[3], TacomaCan.m_stBackRadarInfo[0], TacomaCan.m_stBackRadarInfo[1], TacomaCan.m_stBackRadarInfo[2], TacomaCan.m_stBackRadarInfo[3]};
                            if (TacomaCan.mApp != null && TacomaCan.mApp.getEvtService() != null) {
                                EventUtils.sendBroadcastRadar(TacomaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                TacomaCan.this.SetRadarData(bArr);
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanBackRadarInfoRX5Cmd(byte[] bydata) {
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                TacomaCan.m_stBackRadarInfo[0] = (byte) TacomaCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                TacomaCan.m_stBackRadarInfo[1] = (byte) TacomaCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                TacomaCan.m_stBackRadarInfo[2] = (byte) TacomaCan.this.iRadarArray[bydata[6]];
                            }
                            if (bydata[7] >= 0 && bydata[7] <= 4) {
                                TacomaCan.m_stBackRadarInfo[3] = (byte) TacomaCan.this.iRadarArray[bydata[7]];
                            }
                            byte[] bArr = {1, TacomaCan.m_stHeadRadarInfo[0], TacomaCan.m_stHeadRadarInfo[1], TacomaCan.m_stHeadRadarInfo[2], TacomaCan.m_stHeadRadarInfo[3], TacomaCan.m_stBackRadarInfo[0], TacomaCan.m_stBackRadarInfo[1], TacomaCan.m_stBackRadarInfo[2], TacomaCan.m_stBackRadarInfo[3]};
                            if (TacomaCan.mApp == null || TacomaCan.mApp.getEvtService() == null) {
                                return;
                            }
                            EventUtils.sendBroadcastRadar(TacomaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                        }

                        public void OnHandleCanInfiQ50LFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanInfiQ50LFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 8) {
                                TacomaCan.m_stHeadRadarInfo[0] = (byte) TacomaCan.this.iRadarArray3[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 8) {
                                TacomaCan.m_stHeadRadarInfo[1] = (byte) TacomaCan.this.iRadarArray3[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 8) {
                                TacomaCan.m_stHeadRadarInfo[2] = (byte) TacomaCan.this.iRadarArray3[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 8) {
                                TacomaCan.m_stHeadRadarInfo[3] = (byte) TacomaCan.this.iRadarArray3[bydata[6]];
                            }
                            byte[] bArr = {1, TacomaCan.m_stHeadRadarInfo[0], TacomaCan.m_stHeadRadarInfo[1], TacomaCan.m_stHeadRadarInfo[2], TacomaCan.m_stHeadRadarInfo[3], TacomaCan.m_stBackRadarInfo[0], TacomaCan.m_stBackRadarInfo[1], TacomaCan.m_stBackRadarInfo[2], TacomaCan.m_stBackRadarInfo[3]};
                            if (TacomaCan.mApp == null || TacomaCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (TacomaCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(TacomaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                } else {
                                    EventUtils.sendBroadcastRadar(TacomaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (TacomaCan.this.mAirSupplierID == 5 && (TacomaCan.this.mCarType == 126 || TacomaCan.this.mCarType == 127 || TacomaCan.this.mCarType == 198)) {
                                return;
                            }
                            if (TacomaCan.this.mAirSupplierID == 5 && TacomaCan.this.mCarType == 236) {
                                if (bydata[3] >= 0 && bydata[3] <= 10) {
                                    TacomaCan.m_stHeadRadarInfo[0] = (byte) TacomaCan.this.iRadarArray2[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 10) {
                                    TacomaCan.m_stHeadRadarInfo[1] = (byte) TacomaCan.this.iRadarArray2[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 10) {
                                    TacomaCan.m_stHeadRadarInfo[2] = (byte) TacomaCan.this.iRadarArray2[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 10) {
                                    TacomaCan.m_stHeadRadarInfo[3] = (byte) TacomaCan.this.iRadarArray2[bydata[6]];
                                }
                            } else {
                                if (bydata[3] >= 0 && bydata[3] <= 4) {
                                    TacomaCan.m_stHeadRadarInfo[0] = (byte) TacomaCan.this.iRadarArray[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 4) {
                                    TacomaCan.m_stHeadRadarInfo[1] = (byte) TacomaCan.this.iRadarArray[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 4) {
                                    TacomaCan.m_stHeadRadarInfo[2] = (byte) TacomaCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 4) {
                                    TacomaCan.m_stHeadRadarInfo[3] = (byte) TacomaCan.this.iRadarArray[bydata[6]];
                                }
                            }
                            byte[] bArr = {1, TacomaCan.m_stHeadRadarInfo[0], TacomaCan.m_stHeadRadarInfo[1], TacomaCan.m_stHeadRadarInfo[2], TacomaCan.m_stHeadRadarInfo[3], TacomaCan.m_stBackRadarInfo[0], TacomaCan.m_stBackRadarInfo[1], TacomaCan.m_stBackRadarInfo[2], TacomaCan.m_stBackRadarInfo[3]};
                            if (TacomaCan.mApp == null || TacomaCan.mApp.getEvtService() == null) {
                                return;
                            }
                            EventUtils.sendBroadcastRadar(TacomaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                            TacomaCan.this.SetRadarData(bArr);
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                TacomaCan.this.mCarAirState.bAirOn = true;
                            } else {
                                TacomaCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TacomaCan.this.mCarAirState.bAcOn = true;
                            } else {
                                TacomaCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TacomaCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                TacomaCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                TacomaCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                TacomaCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                TacomaCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                TacomaCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                TacomaCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                TacomaCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                TacomaCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                TacomaCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                TacomaCan.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                TacomaCan.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            TacomaCan.this.mCarAirState.byFunStrength = bydata[4] & 7;
                            setCanAirTempInfo(bydata[5] & 255, bydata[6] & 255);
                            if ((bydata[7] & 128) > 0) {
                                TacomaCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                TacomaCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                TacomaCan.this.mCarAirState.bRearOn = true;
                            } else {
                                TacomaCan.this.mCarAirState.bRearOn = false;
                            }
                            boolean z = false;
                            for (int i = 0; i < 9; i++) {
                                if (TacomaCan.this.mAirSupplierID != 12 || i != 4 || ((bydata[4] & 16) != 0 && (bydata[4] & 16) != 1)) {
                                    if (bydata[i] != TacomaCan.mAirDataold[i]) {
                                        z = true;
                                    }
                                    TacomaCan.mAirDataold[i] = bydata[i];
                                }
                            }
                            if (bydata.length >= 12) {
                                int length = bydata.length - 1;
                                ArrayCopyUtil.arraycopy(bydata, 0, TacomaCan.this.mCarAirState.mAirDataWithRear, 0, 11);
                                for (int i2 = 0; i2 < length; i2++) {
                                    if (i2 != 4 || ((bydata[4] & 16) != 0 && (bydata[4] & 16) != 1)) {
                                        if (bydata[i2] != TacomaCan.mAirDataoldWithRear[i2]) {
                                            z = true;
                                        }
                                        TacomaCan.mAirDataoldWithRear[i2] = bydata[i2];
                                    }
                                }
                            }
                            Log.i(TacomaCan.TAG, "******brefreshUI*****: " + z);
                            if (z) {
                                if (TacomaCan.bFirstRecAir) {
                                    boolean unused = TacomaCan.bFirstRecAir = false;
                                } else if (!TacomaCan.this.mCarAirState.bSmallAutoOn) {
                                    TacomaCan.this.mHandler.sendEmptyMessage(4099);
                                }
                                TacomaCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TacomaCan.this.mCarAirState);
                                TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT2);
                                intent2.putExtra("bAcOn", TacomaCan.this.mCarAirState.bAcOn);
                                intent2.putExtra("byRearFunStrength", TacomaCan.this.mCarAirState.byRearFunStrength > 0 || TacomaCan.this.mCarAirState.byFunStrength > 0);
                                intent2.putExtra("bOutCircleOn", TacomaCan.this.mCarAirState.bOutCircleOn);
                                intent2.putExtra("bRearOn", TacomaCan.this.mCarAirState.bRearOn);
                                intent2.putExtra("bHuaFenOn", TacomaCan.this.mCarAirState.bHuaFenOn);
                                TacomaCan.this.mContext.sendBroadcast(intent2);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:109:0x02b5  */
                        /* JADX WARN: Code duplicated, block: B:277:0x06ef  */
                        public void setCanAirTempInfo(int iLeft, int iRight) {
                            String string;
                            int i;
                            String string2;
                            int i2;
                            String string3;
                            String string4;
                            if (TacomaCan.this.mCarAirState.m_byTempUnit == 0) {
                                if ((TacomaCan.this.mCustomerType == 4 && (TacomaCan.this.mLogoType == 136 || TacomaCan.this.mLogoType == 137)) || TacomaCan.this.mCarType == 277 || TacomaCan.this.mCarType == 333 || TacomaCan.this.mCarType == 339 || (TacomaCan.this.mAirSupplierID == 11 && TacomaCan.this.mCarType == 72)) {
                                    if (iLeft == 0) {
                                        string4 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                                    } else if (iLeft == 31) {
                                        string4 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                    } else if (iLeft < 1 || iLeft > 254) {
                                        string4 = "";
                                    } else if (iLeft >= 32 && iLeft <= 35) {
                                        string4 = (((double) iLeft) * 0.5d) + "°C";
                                    } else {
                                        string4 = (iLeft < 36 || iLeft > 37) ? ((((double) (iLeft - 1)) * 0.5d) + 18.0d) + "°C" : ((((double) iLeft) * 0.5d) - 3.0d) + "°C";
                                    }
                                } else if (iLeft == 0) {
                                    string4 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iLeft == 31) {
                                    string4 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iLeft < 1 || iLeft > 254) {
                                    string4 = "";
                                } else if ((TacomaCan.this.mAirSupplierID != 1 && TacomaCan.this.mAirSupplierID != 18) || TacomaCan.this.mCarType != 334) {
                                    if ((TacomaCan.this.mAirSupplierID != 1 && TacomaCan.this.mAirSupplierID != 17 && TacomaCan.this.mAirSupplierID != 18 && TacomaCan.this.mAirSupplierID != 25) || iLeft < 33 || iLeft > 38) {
                                        if (TacomaCan.this.mAirSupplierID != 12 || ((TacomaCan.this.mLogoType != 136 && TacomaCan.this.mLogoType != 138 && TacomaCan.this.mLogoType != 137 && TacomaCan.this.mLogoType != 182 && TacomaCan.this.mLogoType != 183) || iLeft < 32 || iLeft > 35)) {
                                            if (TacomaCan.this.mAirSupplierID != 8 || ((TacomaCan.this.mCarType != 126 && TacomaCan.this.mCarType != 127) || iLeft < 32 || iLeft > 35)) {
                                                if (TacomaCan.this.mAirSupplierID == 14 && iLeft >= 32 && iLeft <= 35) {
                                                    string4 = (((double) iLeft) * 0.5d) + "°C";
                                                } else {
                                                    string4 = (TacomaCan.this.mAirSupplierID != 14 || iLeft < 36 || iLeft > 37) ? ((((double) (iLeft - 1)) * 0.5d) + 18.0d) + "°C" : ((((double) iLeft) * 0.5d) - 3.0d) + "°C";
                                                }
                                            } else {
                                                string4 = (((double) iLeft) * 0.5d) + "°C";
                                            }
                                        } else {
                                            string4 = (((double) iLeft) * 0.5d) + "°C";
                                        }
                                    } else {
                                        string4 = (((double) (iLeft - 3)) * 0.5d) + "°C";
                                    }
                                } else {
                                    string4 = ((((double) (iLeft - 1)) * 1.0d) + 18.0d) + "°C";
                                }
                                string = EventUtils.LoadTempText(TacomaCan.this.mContext, string4, TacomaCan.this.mbTmpUnitC);
                            } else if ((TacomaCan.this.mCustomerType == 4 && (TacomaCan.this.mLogoType == 136 || TacomaCan.this.mLogoType == 137)) || TacomaCan.this.mCarType == 277 || TacomaCan.this.mCarType == 333 || TacomaCan.this.mCarType == 339 || (TacomaCan.this.mAirSupplierID == 11 && TacomaCan.this.mCarType == 72)) {
                                if (iLeft == 0) {
                                    string = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                                } else {
                                    string = iLeft != 31 ? iLeft + "°F" : TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                }
                            } else if (iLeft == 0) {
                                string = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft == 31 || iLeft == 255) {
                                string = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                if (TacomaCan.this.mAirSupplierID == 1) {
                                    i = 1;
                                } else if (TacomaCan.this.mAirSupplierID == 17 || TacomaCan.this.mAirSupplierID == 18 || TacomaCan.this.mAirSupplierID == 25) {
                                    i = 1;
                                } else {
                                    string = iLeft + "°F";
                                }
                                if (iLeft >= i && iLeft <= 29) {
                                    string = (iLeft + 64) + "°F";
                                } else if (iLeft < 33 || iLeft > 38) {
                                    string = iLeft == 31 ? TacomaCan.this.mContext.getString(R.string.lbl_hi) : "--";
                                } else {
                                    string = (iLeft + 26) + "°F";
                                }
                            }
                            if (!TacomaCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            TacomaCan.this.mCarAirState.m_byLeftTemp = string;
                            if (TacomaCan.this.mCarAirState.m_byTempUnit == 0) {
                                if ((TacomaCan.this.mCustomerType == 4 && (TacomaCan.this.mLogoType == 136 || TacomaCan.this.mLogoType == 137)) || TacomaCan.this.mCarType == 277 || TacomaCan.this.mCarType == 333 || TacomaCan.this.mCarType == 339 || (TacomaCan.this.mAirSupplierID == 11 && TacomaCan.this.mCarType == 72)) {
                                    if (iRight == 0) {
                                        string3 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                                    } else if (iRight == 31) {
                                        string3 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                    } else if (iRight < 1 || iRight > 254) {
                                        string3 = "";
                                    } else if (iRight >= 32 && iRight <= 35) {
                                        string3 = (((double) iRight) * 0.5d) + "°C";
                                    } else {
                                        string3 = (iRight < 36 || iRight > 37) ? ((((double) (iRight - 1)) * 0.5d) + 18.0d) + "°C" : ((((double) iLeft) * 0.5d) - 3.0d) + "°C";
                                    }
                                } else if (iRight == 0) {
                                    string3 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRight == 31) {
                                    string3 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iRight < 1 || iRight > 254) {
                                    string3 = "";
                                } else if ((TacomaCan.this.mAirSupplierID != 1 && TacomaCan.this.mAirSupplierID != 17 && TacomaCan.this.mAirSupplierID != 18 && TacomaCan.this.mAirSupplierID != 25) || TacomaCan.this.mCarType != 334) {
                                    if ((TacomaCan.this.mAirSupplierID != 1 && TacomaCan.this.mAirSupplierID != 17 && TacomaCan.this.mAirSupplierID != 18) || iRight < 33 || iRight > 38) {
                                        if (TacomaCan.this.mAirSupplierID != 12 || ((TacomaCan.this.mLogoType != 136 && TacomaCan.this.mLogoType != 138 && TacomaCan.this.mLogoType != 137 && TacomaCan.this.mLogoType != 182 && TacomaCan.this.mLogoType != 183) || iRight < 32 || iRight > 35)) {
                                            if (TacomaCan.this.mAirSupplierID != 8 || ((TacomaCan.this.mCarType != 126 && TacomaCan.this.mCarType != 127) || iRight < 32 || iRight > 35)) {
                                                if (TacomaCan.this.mAirSupplierID == 14 && iRight >= 32 && iRight <= 35) {
                                                    string3 = (((double) iRight) * 0.5d) + "°C";
                                                } else {
                                                    string3 = (TacomaCan.this.mAirSupplierID != 14 || iRight < 36 || iRight > 37) ? ((((double) (iRight - 1)) * 0.5d) + 18.0d) + "°C" : ((((double) iRight) * 0.5d) - 3.0d) + "°C";
                                                }
                                            } else {
                                                string3 = (((double) iRight) * 0.5d) + "°C";
                                            }
                                        } else {
                                            string3 = (((double) iRight) * 0.5d) + "°C";
                                        }
                                    } else {
                                        string3 = (((double) (iRight - 3)) * 0.5d) + "°C";
                                    }
                                } else {
                                    string3 = ((((double) (iRight - 1)) * 1.0d) + 18.0d) + "°C";
                                }
                                string2 = EventUtils.LoadTempText(TacomaCan.this.mContext, string3, TacomaCan.this.mbTmpUnitC);
                            } else if ((TacomaCan.this.mCustomerType == 4 && (TacomaCan.this.mLogoType == 136 || TacomaCan.this.mLogoType == 137)) || TacomaCan.this.mCarType == 277 || TacomaCan.this.mCarType == 333 || TacomaCan.this.mCarType == 339 || (TacomaCan.this.mAirSupplierID == 11 && TacomaCan.this.mCarType == 72)) {
                                if (iRight == 0) {
                                    string2 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                                } else {
                                    string2 = iRight != 31 ? iRight + "°F" : TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                }
                            } else if (iRight == 0) {
                                string2 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRight == 31 || iRight == 255) {
                                string2 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                if (TacomaCan.this.mAirSupplierID == 1) {
                                    i2 = 1;
                                } else if (TacomaCan.this.mAirSupplierID == 17 || TacomaCan.this.mAirSupplierID == 18 || TacomaCan.this.mAirSupplierID == 25) {
                                    i2 = 1;
                                } else {
                                    string2 = iRight + "°F";
                                }
                                if (iRight >= i2 && iRight <= 29) {
                                    string2 = (iRight + 64) + "°F";
                                } else {
                                    string2 = (iRight < 33 || iRight > 38) ? "--" : (iRight + 26) + "°F";
                                }
                            }
                            TacomaCan.this.mCarAirState.m_byRighTemp = TacomaCan.this.mCarAirState.bAirOn ? string2 : "";
                        }

                        public void setCanRearAirTempInfo(int iLeft, int iRight) {
                            String string;
                            String string2 = "--";
                            if (TacomaCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iLeft == 0) {
                                    string = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iLeft == 31) {
                                    string = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iLeft < 1 || iLeft > 254) {
                                    string = "";
                                } else if ((TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 17 || TacomaCan.this.mAirSupplierID == 18 || TacomaCan.this.mAirSupplierID == 25) && iLeft >= 33 && iLeft <= 38) {
                                    string = (((double) (iLeft - 3)) * 0.5d) + "°C";
                                } else {
                                    string = (TacomaCan.this.mAirSupplierID != 8 || !(TacomaCan.this.mCarType == 126 || TacomaCan.this.mCarType == 127) || iLeft < 32 || iLeft > 35) ? ((((double) (iLeft - 1)) * 0.5d) + 18.0d) + "°C" : (((double) iLeft) * 0.5d) + "°C";
                                }
                            } else if (iLeft == 0) {
                                string = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft == 31 || iLeft == 255) {
                                string = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (TacomaCan.this.mAirSupplierID != 1 && TacomaCan.this.mAirSupplierID != 17 && TacomaCan.this.mAirSupplierID != 18 && TacomaCan.this.mAirSupplierID != 25) {
                                string = iLeft + "°F";
                            } else if (iLeft >= 1 && iLeft <= 29) {
                                string = (iLeft + 64) + "°F";
                            } else {
                                string = (iLeft < 33 || iLeft > 38) ? "--" : (iLeft + 26) + "°F";
                            }
                            TacomaCan.this.mCarAirState.m_byRearLeftTemp = TacomaCan.this.mCarAirState.byRearFunStrength == 0 ? "" : EventUtils.LoadTempText(TacomaCan.this.mContext, string, TacomaCan.this.mbTmpUnitC);
                            if (TacomaCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRight == 0) {
                                    string2 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRight == 31) {
                                    string2 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iRight < 1 || iRight > 254) {
                                    string2 = "";
                                } else {
                                    string2 = ((TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 17 || TacomaCan.this.mAirSupplierID == 18) && iRight >= 33 && iRight <= 38) ? (((double) (iRight - 3)) * 0.5d) + "°C" : ((((double) (iRight - 1)) * 0.5d) + 18.0d) + "°C";
                                }
                            } else if (iRight == 0) {
                                string2 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRight != 255) {
                                if (TacomaCan.this.mAirSupplierID != 1 && TacomaCan.this.mAirSupplierID != 17 && TacomaCan.this.mAirSupplierID != 18) {
                                    string2 = iRight + "°F";
                                } else if (iRight >= 1 && iRight <= 29) {
                                    string2 = (iRight + 64) + "°F";
                                } else if (iRight >= 33 && iRight <= 38) {
                                    string2 = (iRight + 26) + "°F";
                                } else if (iRight == 31) {
                                    string2 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                }
                            } else {
                                string2 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            TacomaCan.this.mCarAirState.m_byRearRighTemp = TacomaCan.this.mCarAirState.byRearFunStrength != 0 ? EventUtils.LoadTempText(TacomaCan.this.mContext, string2, TacomaCan.this.mbTmpUnitC) : "";
                        }

                        public void OnHandleCanAirCmd_RX5(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "******OnHandleCanAirCmd_RX5*****: " + EventUtils.bytesToHexString(bydata));
                            if (TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 18) {
                                if ((bydata[3] & 128) > 0) {
                                    TacomaCan.mCarAirStruct.bAirOn = true;
                                    TacomaCan.this.mCarAirState.bAirOn = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bAirOn = false;
                                    TacomaCan.this.mCarAirState.bAirOn = false;
                                }
                                if ((bydata[3] & 64) > 0) {
                                    TacomaCan.mCarAirStruct.bAcOn = true;
                                    TacomaCan.this.mCarAirState.bAcOn = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bAcOn = false;
                                    TacomaCan.this.mCarAirState.bAcOn = false;
                                }
                                if ((bydata[3] & 32) > 0) {
                                    TacomaCan.mCarAirStruct.bOutCircleOn = true;
                                    TacomaCan.this.mCarAirState.bOutCircleOn = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bOutCircleOn = false;
                                    TacomaCan.this.mCarAirState.bOutCircleOn = false;
                                }
                                if ((bydata[3] & 16) > 0) {
                                    TacomaCan.mCarAirStruct.bBigAutoOn = true;
                                    TacomaCan.this.mCarAirState.bBigAutoOn = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bBigAutoOn = false;
                                    TacomaCan.this.mCarAirState.bBigAutoOn = false;
                                }
                                if ((bydata[3] & 8) > 0) {
                                    TacomaCan.mCarAirStruct.bSmallAutoOn = true;
                                    TacomaCan.this.mCarAirState.bSmallAutoOn = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bSmallAutoOn = false;
                                    TacomaCan.this.mCarAirState.bSmallAutoOn = false;
                                }
                                if ((bydata[3] & 4) > 0) {
                                    TacomaCan.mCarAirStruct.bDualOn = true;
                                    TacomaCan.this.mCarAirState.bDualOn = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bDualOn = false;
                                    TacomaCan.this.mCarAirState.bDualOn = false;
                                }
                                if ((bydata[3] & 2) > 0) {
                                    TacomaCan.mCarAirStruct.bMaxFrontOn = true;
                                    TacomaCan.this.mCarAirState.bMaxFrontOn = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bMaxFrontOn = false;
                                    TacomaCan.this.mCarAirState.bMaxFrontOn = false;
                                }
                                if ((bydata[4] & 128) > 0) {
                                    TacomaCan.mCarAirStruct.bFunDirectLevelFoot = true;
                                    TacomaCan.this.mCarAirState.bFunDirectLevelFoot = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bFunDirectLevelFoot = false;
                                    TacomaCan.this.mCarAirState.bFunDirectLevelFoot = false;
                                }
                                if ((bydata[4] & 64) > 0) {
                                    TacomaCan.mCarAirStruct.bFunDirectLevel = true;
                                    TacomaCan.this.mCarAirState.bFunDirectLevel = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bFunDirectLevel = false;
                                    TacomaCan.this.mCarAirState.bFunDirectLevel = false;
                                }
                                if ((bydata[4] & 32) > 0) {
                                    TacomaCan.mCarAirStruct.bFunDirectFoot = true;
                                    TacomaCan.this.mCarAirState.bFunDirectFoot = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bFunDirectFoot = false;
                                    TacomaCan.this.mCarAirState.bFunDirectFoot = false;
                                }
                                if ((bydata[4] & 16) > 0) {
                                    TacomaCan.mCarAirStruct.bFunDirectHeadFoot = true;
                                    TacomaCan.this.mCarAirState.bFunDirectHeadFoot = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bFunDirectHeadFoot = false;
                                    TacomaCan.this.mCarAirState.bFunDirectHeadFoot = false;
                                }
                                TacomaCan.mCarAirStruct.byFunStrength = bydata[4] & 15;
                                TacomaCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                                TacomaCan.this.mCarAirState.bDualHide = true;
                                TacomaCan.this.mCarAirState.bSmallAutoHide = true;
                                TacomaCan.mCarAirStruct.m_byTempUnit = bydata[7] & 1;
                                TacomaCan.mCarAirStruct.m_byLeftTemp = bydata[5] & 255;
                                TacomaCan.mCarAirStruct.m_byRighTemp = bydata[5] & 255;
                                OnRefreshCanAirTempRX5Info(bydata[5] & 255, bydata[5] & 255);
                                if ((bydata[7] & 8) > 0) {
                                    TacomaCan.mCarAirStruct.bAcMax = true;
                                    TacomaCan.this.mCarAirState.bAcMax = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bAcMax = false;
                                    TacomaCan.this.mCarAirState.bAcMax = false;
                                }
                                if ((bydata[7] & 64) > 0) {
                                    TacomaCan.mCarAirStruct.bRearOn = true;
                                    TacomaCan.this.mCarAirState.bRearOn = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bRearOn = false;
                                    TacomaCan.this.mCarAirState.bRearOn = false;
                                }
                                if ((bydata[7] & 16) > 0) {
                                    TacomaCan.this.mCarAirState.bECOModeOn = true;
                                } else {
                                    TacomaCan.this.mCarAirState.bECOModeOn = false;
                                }
                                ArrayCopyUtil.arraycopy(bydata, 0, TacomaCan.mCarAirStruct.mAirData, 0, 9);
                                boolean z = false;
                                for (int i = 0; i < 8; i++) {
                                    if (bydata[i] != TacomaCan.mAirDataold[i]) {
                                        z = true;
                                    }
                                    TacomaCan.mAirDataold[i] = bydata[i];
                                }
                                if (z) {
                                    TacomaCan.this.mHandler.sendEmptyMessage(4096);
                                    Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                    intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TacomaCan.this.mCarAirState);
                                    TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                                if (z) {
                                    EventUtils.sendBroadcast(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bydata);
                                }
                            }
                        }

                        public void OnHandleCanAirPajieluoCmd_haoshouyin(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "******OnHandleCanAirPajieluoCmd_haoshouyin*****: " + EventUtils.bytesToHexString(bydata));
                            Log.i(TacomaCan.TAG, "******mAirSupplierID*****: " + TacomaCan.this.mAirSupplierID);
                            if (TacomaCan.this.mAirSupplierID != 8) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                TacomaCan.mCarAirStruct.bAirOn = true;
                                TacomaCan.this.mCarAirState.bAirOn = true;
                            } else {
                                TacomaCan.mCarAirStruct.bAirOn = false;
                                TacomaCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TacomaCan.mCarAirStruct.bAcOn = true;
                                TacomaCan.this.mCarAirState.bAcOn = true;
                            } else {
                                TacomaCan.mCarAirStruct.bAcOn = false;
                                TacomaCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TacomaCan.mCarAirStruct.bOutCircleOn = true;
                                TacomaCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                TacomaCan.mCarAirStruct.bOutCircleOn = false;
                                TacomaCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TacomaCan.mCarAirStruct.bSmallAutoOn = true;
                                TacomaCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                TacomaCan.mCarAirStruct.bSmallAutoOn = false;
                                TacomaCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                TacomaCan.mCarAirStruct.bDualOn = true;
                                TacomaCan.this.mCarAirState.bDualOn = true;
                            } else {
                                TacomaCan.mCarAirStruct.bDualOn = false;
                                TacomaCan.this.mCarAirState.bDualOn = false;
                            }
                            if (TacomaCan.this.mAirSupplierID == 8 && (TacomaCan.this.mCarType == 126 || TacomaCan.this.mCarType == 127)) {
                                TacomaCan.this.mCarAirState.bDualHide = true;
                            }
                            if ((bydata[4] & 128) > 0) {
                                TacomaCan.mCarAirStruct.bFunDirectHead = true;
                                TacomaCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                TacomaCan.mCarAirStruct.bFunDirectHead = false;
                                TacomaCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                TacomaCan.mCarAirStruct.bFunDirectLevel = true;
                                TacomaCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                TacomaCan.mCarAirStruct.bFunDirectLevel = false;
                                TacomaCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                TacomaCan.mCarAirStruct.bFunDirectFoot = true;
                                TacomaCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                TacomaCan.mCarAirStruct.bFunDirectFoot = false;
                                TacomaCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                TacomaCan.mCarAirStruct.bRequestShowAirInfo = true;
                            } else {
                                TacomaCan.mCarAirStruct.bRequestShowAirInfo = false;
                            }
                            TacomaCan.mCarAirStruct.byFunStrength = bydata[4] & 15;
                            TacomaCan.this.mCarAirState.byFunStrength = TacomaCan.mCarAirStruct.byFunStrength;
                            TacomaCan.mCarAirStruct.m_byLeftTemp = bydata[5] & 255;
                            TacomaCan.mCarAirStruct.m_byRighTemp = bydata[6] & 255;
                            TacomaCan.mCarAirStruct.m_byRearLeftTemp = bydata[8] & 255;
                            if ((bydata[7] & 128) > 0) {
                                TacomaCan.mCarAirStruct.bMaxFrontOn = true;
                                TacomaCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                TacomaCan.mCarAirStruct.bMaxFrontOn = false;
                                TacomaCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                TacomaCan.mCarAirStruct.bRearOn = true;
                                TacomaCan.this.mCarAirState.bRearOn = true;
                            } else {
                                TacomaCan.mCarAirStruct.bRearOn = false;
                                TacomaCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                TacomaCan.mCarAirStruct.bRearLock = true;
                            } else {
                                TacomaCan.mCarAirStruct.bRearLock = false;
                            }
                            if ((bydata[9] & 128) > 0) {
                                TacomaCan.this.mCarAirState.bRearFunDirectHead = true;
                            } else {
                                TacomaCan.this.mCarAirState.bRearFunDirectHead = false;
                            }
                            if ((bydata[9] & 64) > 0) {
                                TacomaCan.this.mCarAirState.bRearFunDirectLevel = true;
                                TacomaCan.mCarAirStruct.bRearFunDirectLevel = true;
                            } else {
                                TacomaCan.this.mCarAirState.bRearFunDirectLevel = false;
                                TacomaCan.mCarAirStruct.bRearFunDirectLevel = false;
                            }
                            if ((bydata[9] & 32) > 0) {
                                TacomaCan.this.mCarAirState.bRearFunDirectFoot = true;
                                TacomaCan.mCarAirStruct.bRearFunDirectFoot = true;
                            } else {
                                TacomaCan.this.mCarAirState.bRearFunDirectFoot = false;
                                TacomaCan.mCarAirStruct.bRearFunDirectFoot = false;
                            }
                            TacomaCan.mCarAirStruct.byRearFunStrength = bydata[9] & 15;
                            TacomaCan.this.mCarAirState.byRearFunStrength = TacomaCan.mCarAirStruct.byRearFunStrength;
                            if (TacomaCan.this.mCarAirState.byRearFunStrength > 0) {
                                TacomaCan.mCarAirStruct.bRearAirOn = true;
                                TacomaCan.this.mCarAirState.bRearAirOn = true;
                            } else {
                                TacomaCan.mCarAirStruct.bRearAirOn = false;
                                TacomaCan.this.mCarAirState.bRearAirOn = false;
                            }
                            TacomaCan.mCarAirStruct.m_byTempUnit = bydata[7] & 1;
                            TacomaCan.this.mCarAirState.m_byTempUnit = TacomaCan.mCarAirStruct.m_byTempUnit;
                            OnRefreshCanAirTempInfo_pjl(TacomaCan.mCarAirStruct.m_byLeftTemp, TacomaCan.mCarAirStruct.m_byRighTemp, TacomaCan.mCarAirStruct.m_byRearLeftTemp);
                            boolean z = false;
                            for (int i = 0; i < 10; i++) {
                                if (bydata[i] != TacomaCan.mAirDataold[i]) {
                                    z = true;
                                }
                                TacomaCan.mAirDataold[i] = bydata[i];
                            }
                            if (z) {
                                TacomaCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TacomaCan.this.mCarAirState);
                                TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanAirCmd_Crown_old(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "******OnHandleCanAirCmd_Crown_old*****: " + EventUtils.bytesToHexString(bydata));
                            Log.i(TacomaCan.TAG, "******mAirSupplierID*****: " + TacomaCan.this.mAirSupplierID);
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                TacomaCan.mCarAirStruct.bAirOn = true;
                                TacomaCan.this.mCarAirState.bAirOn = true;
                            } else {
                                TacomaCan.mCarAirStruct.bAirOn = false;
                                TacomaCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TacomaCan.mCarAirStruct.bAcOn = true;
                                TacomaCan.this.mCarAirState.bAcOn = true;
                            } else {
                                TacomaCan.mCarAirStruct.bAcOn = false;
                                TacomaCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TacomaCan.mCarAirStruct.bOutCircleOn = true;
                                TacomaCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                TacomaCan.mCarAirStruct.bOutCircleOn = false;
                                TacomaCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                TacomaCan.mCarAirStruct.bBigAutoOn = true;
                                TacomaCan.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                TacomaCan.mCarAirStruct.bBigAutoOn = false;
                                TacomaCan.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TacomaCan.mCarAirStruct.bSmallAutoOn = true;
                                TacomaCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                TacomaCan.mCarAirStruct.bSmallAutoOn = false;
                                TacomaCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                TacomaCan.mCarAirStruct.bDualOn = true;
                                TacomaCan.this.mCarAirState.bDualOn = true;
                            } else {
                                TacomaCan.mCarAirStruct.bDualOn = false;
                                TacomaCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                TacomaCan.mCarAirStruct.bFunDirectHead = true;
                                TacomaCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                TacomaCan.mCarAirStruct.bFunDirectHead = false;
                                TacomaCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                TacomaCan.mCarAirStruct.bFunDirectLevel = true;
                                TacomaCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                TacomaCan.mCarAirStruct.bFunDirectLevel = false;
                                TacomaCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                TacomaCan.mCarAirStruct.bFunDirectFoot = true;
                                TacomaCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                TacomaCan.mCarAirStruct.bFunDirectFoot = false;
                                TacomaCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                TacomaCan.mCarAirStruct.bRequestShowAirInfo = true;
                            } else {
                                TacomaCan.mCarAirStruct.bRequestShowAirInfo = false;
                            }
                            TacomaCan.mCarAirStruct.byFunStrength = bydata[4] & 15;
                            TacomaCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            TacomaCan.mCarAirStruct.m_byLeftTemp = bydata[5] & 255;
                            TacomaCan.mCarAirStruct.m_byRighTemp = bydata[6] & 255;
                            if ((bydata[7] & 8) > 0) {
                                TacomaCan.mCarAirStruct.bAcMax = true;
                                TacomaCan.this.mCarAirState.bAcMax = true;
                            } else {
                                TacomaCan.mCarAirStruct.bAcMax = false;
                                TacomaCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[7] & 128) > 0) {
                                TacomaCan.mCarAirStruct.bMaxFrontOn = true;
                                TacomaCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                TacomaCan.mCarAirStruct.bMaxFrontOn = false;
                                TacomaCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                TacomaCan.mCarAirStruct.bRearOn = true;
                                TacomaCan.this.mCarAirState.bRearOn = true;
                            } else {
                                TacomaCan.mCarAirStruct.bRearOn = false;
                                TacomaCan.this.mCarAirState.bRearOn = false;
                            }
                            if (TacomaCan.this.mLogoType == 335) {
                                if ((bydata[9] & 7) > 0) {
                                    TacomaCan.mCarAirStruct.bRearAirOn = true;
                                    TacomaCan.this.mCarAirState.bRearAirOn = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bRearAirOn = false;
                                    TacomaCan.this.mCarAirState.bRearAirOn = true;
                                }
                            }
                            TacomaCan.mCarAirStruct.m_byTempUnit = bydata[7] & 1;
                            TacomaCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            OnRefreshCanAirTempInfo(TacomaCan.mCarAirStruct.m_byLeftTemp, TacomaCan.mCarAirStruct.m_byRighTemp);
                            if (TacomaCan.this.mLogoType == 335) {
                                TacomaCan.mCarAirStruct.m_byRearLeftTemp = bydata[8];
                                if ((bydata[9] & 128) > 0) {
                                    TacomaCan.mCarAirStruct.bRearAutoOn = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bRearAutoOn = false;
                                }
                                if ((bydata[9] & 64) > 0) {
                                    TacomaCan.mCarAirStruct.bRearFunDirectLevel = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bRearFunDirectLevel = false;
                                }
                                if ((bydata[9] & 32) > 0) {
                                    TacomaCan.mCarAirStruct.bRearFunDirectFoot = true;
                                } else {
                                    TacomaCan.mCarAirStruct.bRearFunDirectFoot = false;
                                }
                                TacomaCan.mCarAirStruct.byRearFunStrength = bydata[9] & 15;
                            }
                            if (TacomaCan.this.mLogoType != 335) {
                                ArrayCopyUtil.arraycopy(bydata, 0, TacomaCan.mCarAirStruct.mAirData, 0, 9);
                                boolean z2 = false;
                                for (int i = 0; i < 8; i++) {
                                    if (bydata[i] != TacomaCan.mAirDataold[i]) {
                                        z2 = true;
                                    }
                                    TacomaCan.mAirDataold[i] = bydata[i];
                                }
                                z = z2;
                            }
                            if (z) {
                                TacomaCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TacomaCan.this.mCarAirState);
                                TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if (z) {
                                EventUtils.sendBroadcast(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bydata);
                            }
                            if (TacomaCan.this.mLogoType == 125 || TacomaCan.this.mLogoType == 124) {
                                Log.i(TacomaCan.TAG, "OnHandleCanAirCmd_Crown_old: brefreshUIaaaa" + z);
                                if (z) {
                                    EventUtils.sendBroadcast(TacomaCan.this.mContext, EventUtils.SHOW_CAR_AIR_EVT, bydata);
                                    Log.i(TacomaCan.TAG, "OnHandleCanAirCmd_Crown_old: brefreshUI");
                                }
                            }
                        }

                        public void OnRefreshCanAirTempInfo(int iLeft, int iRight) {
                            String string;
                            String string2;
                            String string3;
                            String string4 = "--";
                            if (TacomaCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iLeft == 0) {
                                    string3 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iLeft == 31) {
                                    string3 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iLeft < 1 || iLeft > 254) {
                                    string3 = "";
                                } else {
                                    string3 = ((TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 17 || TacomaCan.this.mAirSupplierID == 18) && iLeft >= 33 && iLeft <= 38) ? (((double) (iLeft - 3)) * 0.5d) + "°C" : ((((double) (iLeft - 1)) * 0.5d) + 18.0d) + "°C";
                                }
                                string = EventUtils.LoadTempText(TacomaCan.this.mContext, string3, TacomaCan.this.mbTmpUnitC);
                            } else if (iLeft == 0) {
                                string = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft != 255) {
                                if (TacomaCan.this.mAirSupplierID != 1 && TacomaCan.this.mAirSupplierID != 17 && TacomaCan.this.mAirSupplierID != 18) {
                                    string = iLeft + "°F";
                                } else if (iLeft >= 1 && iLeft <= 29) {
                                    string = (iLeft + 64) + "°F";
                                } else if (iLeft < 33 || iLeft > 38) {
                                    string = iLeft == 31 ? TacomaCan.this.mContext.getString(R.string.lbl_hi) : "--";
                                } else {
                                    string = (iLeft + 26) + "°F";
                                }
                            } else {
                                string = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!TacomaCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            TacomaCan.this.mCarAirState.m_byLeftTemp = string;
                            if (TacomaCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRight == 0) {
                                    string2 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRight == 31) {
                                    string2 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iRight < 1 || iRight > 254) {
                                    string2 = "";
                                } else {
                                    string2 = ((TacomaCan.this.mAirSupplierID == 1 || TacomaCan.this.mAirSupplierID == 17 || TacomaCan.this.mAirSupplierID == 18) && iRight >= 33 && iRight <= 38) ? (((double) (iRight - 3)) * 0.5d) + "°C" : ((((double) (iRight - 1)) * 0.5d) + 18.0d) + "°C";
                                }
                                string4 = EventUtils.LoadTempText(TacomaCan.this.mContext, string2, TacomaCan.this.mbTmpUnitC);
                            } else if (iRight == 0) {
                                string4 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRight != 255) {
                                if (TacomaCan.this.mAirSupplierID != 1 && TacomaCan.this.mAirSupplierID != 17 && TacomaCan.this.mAirSupplierID != 18) {
                                    string4 = iRight + "°F";
                                } else if (iRight >= 1 && iRight <= 29) {
                                    string4 = (iRight + 64) + "°F";
                                } else if (iRight >= 33 && iRight <= 38) {
                                    string4 = (iRight + 26) + "°F";
                                } else if (iRight == 31) {
                                    string4 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                }
                            } else {
                                string4 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!TacomaCan.this.mCarAirState.bAirOn) {
                                string4 = "";
                            }
                            TacomaCan.this.mCarAirState.m_byRighTemp = string4;
                        }

                        public void OnRefreshCanAirTempRX5Info(int iLeft, int iRight) {
                            String string;
                            String string2;
                            String string3;
                            String string4 = "--";
                            if (TacomaCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iLeft == 0) {
                                    string3 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iLeft == 31) {
                                    string3 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string3 = (iLeft < 1 || iLeft > 254) ? "" : ((((double) (iLeft - 1)) * 1.0d) + 18.0d) + "°C";
                                }
                                string = EventUtils.LoadTempText(TacomaCan.this.mContext, string3, TacomaCan.this.mbTmpUnitC);
                            } else if (iLeft == 0) {
                                string = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft != 255) {
                                if (TacomaCan.this.mAirSupplierID != 1 && TacomaCan.this.mAirSupplierID != 17 && TacomaCan.this.mAirSupplierID != 18) {
                                    string = iLeft + "°F";
                                } else if (iLeft >= 1 && iLeft <= 29) {
                                    string = (iLeft + 64) + "°F";
                                } else if (iLeft < 33 || iLeft > 38) {
                                    string = iLeft == 31 ? TacomaCan.this.mContext.getString(R.string.lbl_hi) : "--";
                                } else {
                                    string = (iLeft + 26) + "°F";
                                }
                            } else {
                                string = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!TacomaCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            TacomaCan.this.mCarAirState.m_byLeftTemp = string;
                            if (TacomaCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRight == 0) {
                                    string2 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRight == 31) {
                                    string2 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string2 = (iRight < 1 || iRight > 254) ? "" : ((((double) (iRight - 1)) * 1.0d) + 18.0d) + "°C";
                                }
                                string4 = EventUtils.LoadTempText(TacomaCan.this.mContext, string2, TacomaCan.this.mbTmpUnitC);
                            } else if (iRight == 0) {
                                string4 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRight != 255) {
                                if (TacomaCan.this.mAirSupplierID != 1 && TacomaCan.this.mAirSupplierID != 17 && TacomaCan.this.mAirSupplierID != 18) {
                                    string4 = iRight + "°F";
                                } else if (iRight >= 1 && iRight <= 29) {
                                    string4 = (iRight + 64) + "°F";
                                } else if (iRight >= 33 && iRight <= 38) {
                                    string4 = (iRight + 26) + "°F";
                                } else if (iRight == 31) {
                                    string4 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                }
                            } else {
                                string4 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!TacomaCan.this.mCarAirState.bAirOn) {
                                string4 = "";
                            }
                            TacomaCan.this.mCarAirState.m_byRighTemp = string4;
                        }

                        public void OnRefreshCanAirTempInfo_pjl(int iLeft, int iRight, int iRearLeft) {
                            String string;
                            String string2;
                            String string3;
                            String string4;
                            String string5;
                            String string6;
                            if (TacomaCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iLeft == 0) {
                                    string6 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iLeft == 31) {
                                    string6 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iLeft < 1 || iLeft > 254) {
                                    string6 = "";
                                } else {
                                    string6 = (iLeft < 32 || iLeft > 35) ? ((((double) (iLeft - 1)) * 0.5d) + 18.0d) + "°C" : (((double) iLeft) * 0.5d) + "°C";
                                }
                                string = EventUtils.LoadTempText(TacomaCan.this.mContext, string6, TacomaCan.this.mbTmpUnitC);
                            } else if (iLeft == 0) {
                                string = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string = iLeft != 255 ? iLeft + "°F" : TacomaCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!TacomaCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            TacomaCan.this.mCarAirState.m_byLeftTemp = string;
                            if (TacomaCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRight == 0) {
                                    string5 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRight == 31) {
                                    string5 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iRight < 1 || iRight > 254) {
                                    string5 = "";
                                } else {
                                    string5 = (iRight < 32 || iRight > 35) ? ((((double) (iRight - 1)) * 0.5d) + 18.0d) + "°C" : (((double) iRight) * 0.5d) + "°C";
                                }
                                string2 = EventUtils.LoadTempText(TacomaCan.this.mContext, string5, TacomaCan.this.mbTmpUnitC);
                            } else if (iRight == 0) {
                                string2 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = iRight != 255 ? iRight + "°F" : TacomaCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!TacomaCan.this.mCarAirState.bAirOn) {
                                string2 = "";
                            }
                            TacomaCan.this.mCarAirState.m_byRighTemp = string2;
                            if (TacomaCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRearLeft == 0) {
                                    string4 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRearLeft == 31) {
                                    string4 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iRearLeft < 1 || iRearLeft > 254) {
                                    string4 = "";
                                } else {
                                    string4 = (iRearLeft < 33 || iRearLeft > 35) ? ((((double) (iRearLeft - 1)) * 0.5d) + 18.0d) + "°C" : (((double) iRearLeft) * 0.5d) + "°C";
                                }
                                string3 = EventUtils.LoadTempText(TacomaCan.this.mContext, string4, TacomaCan.this.mbTmpUnitC);
                            } else if (iRearLeft == 0) {
                                string3 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string3 = iRearLeft != 255 ? iRearLeft + "°F" : TacomaCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!TacomaCan.this.mCarAirState.bRearAirOn) {
                                string3 = "";
                            }
                            TacomaCan.this.mCarAirState.m_byRearLeftTemp = string3;
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            boolean z;
                            Log.i(TacomaCan.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(TacomaCan.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if ((bydata[3] & 128) > 0) {
                                Log.i(TacomaCan.TAG, "TurnLight Right On: ");
                                z = true;
                            } else {
                                Log.i(TacomaCan.TAG, "TurnLight Right Off: ");
                                z = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                Log.i(TacomaCan.TAG, "TurnLight Left On: ");
                                z = true;
                            } else {
                                Log.i(TacomaCan.TAG, "TurnLight Left Off: ");
                            }
                            if (TacomaCan.this.mAirSupplierID == 18 || TacomaCan.this.mAirSupplierID == 1) {
                                if (z) {
                                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                                    TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                                TacomaCan.this.mHandler.removeMessages(TacomaCan.WHAT_DELAY_TURN_LIGHT_INFO_EVT);
                                TacomaCan.this.mHandler.sendEmptyMessageDelayed(TacomaCan.WHAT_DELAY_TURN_LIGHT_INFO_EVT, 2500L);
                                return;
                            }
                            Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            TacomaCan tacomaCan = TacomaCan.this;
                            stBasicInfo stbasicinfo = TacomaCan.m_stBasicInfo;
                            int i = (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)) / 16;
                            stbasicinfo.iSpeedVal = i;
                            tacomaCan.iCarSpeed = i;
                            byte[] bArr = {(byte) TacomaCan.this.iCarSpeed, TacomaCan.this.byEngineSpeedH, TacomaCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            if (bydata.length < 5) {
                                return;
                            }
                            TacomaCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            TacomaCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) TacomaCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarPaJieLuoSpeedInfoCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanCarPaJieLuoSpeedInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            byte[] bArr = {(byte) (bydata[5] & 255), (byte) (bydata[3] & 255), (byte) (bydata[4] & 255)};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd1(byte[] lpCmdData) {
                            if ((TacomaCan.this.mAirSupplierID != 1 && TacomaCan.this.mAirSupplierID != 18) || TacomaCan.this.mCarType != 334) {
                                if (TacomaCan.this.mAirSupplierID != 11 || (TacomaCan.this.mCarType != 30 && TacomaCan.this.mCarType != 31)) {
                                    if (TacomaCan.this.mCarType == 103 || TacomaCan.this.mCarType == 104) {
                                        TacomaCan tacomaCan = TacomaCan.this;
                                        stBasicInfo stbasicinfo = TacomaCan.m_stBasicInfo;
                                        int i = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                                        stbasicinfo.iSpeedVal = i;
                                        tacomaCan.iCarSpeed = i;
                                    } else {
                                        TacomaCan tacomaCan2 = TacomaCan.this;
                                        stBasicInfo stbasicinfo2 = TacomaCan.m_stBasicInfo;
                                        int i2 = (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)) / 16;
                                        stbasicinfo2.iSpeedVal = i2;
                                        tacomaCan2.iCarSpeed = i2;
                                    }
                                } else {
                                    TacomaCan tacomaCan3 = TacomaCan.this;
                                    stBasicInfo stbasicinfo3 = TacomaCan.m_stBasicInfo;
                                    int i3 = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                                    stbasicinfo3.iSpeedVal = i3;
                                    tacomaCan3.iCarSpeed = i3;
                                }
                            } else {
                                TacomaCan tacomaCan4 = TacomaCan.this;
                                stBasicInfo stbasicinfo4 = TacomaCan.m_stBasicInfo;
                                int i4 = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                                stbasicinfo4.iSpeedVal = i4;
                                tacomaCan4.iCarSpeed = i4;
                            }
                            byte[] bArr = {(byte) TacomaCan.this.iCarSpeed, TacomaCan.this.byEngineSpeedH, TacomaCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd1(byte[] bydata) {
                            if (bydata.length < 6) {
                                return;
                            }
                            TacomaCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            TacomaCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) TacomaCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarAirAndBackCarCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanCarAirAndBackCarCmd: " + EventUtils.bytesToHexString(bydata));
                            TacomaCan.m_stBasicInfo.i360BackCarYear = (bydata[3] & 2) >> 1;
                            TacomaCan.m_stBasicInfo.iAirButton = (bydata[3] & 4) >> 2;
                            TacomaCan.m_stBasicInfo.iAirStatus = (bydata[3] & 8) >> 3;
                            TacomaCan.m_stBasicInfo.iForcedAirCelsius = (bydata[3] & 16) >> 4;
                            TacomaCan.m_stBasicInfo.iLancu08AirBtnAbn = (bydata[3] & 32) >> 5;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleMACanCarEngineSpeedCmd(byte[] bydata) {
                            TacomaCan.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                            TacomaCan.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            TacomaCan.this.iCarSpeed = bydata[5] & 255;
                            byte[] bArr = {(byte) TacomaCan.this.iCarSpeed, bydata[3], bydata[4]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTripInfoCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanTripInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[2] < 7) {
                                return;
                            }
                            TacomaCan.m_stBasicInfo.m_iAverageSpeed = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            TacomaCan.m_stBasicInfo.m_iElapsedTime = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                            TacomaCan.m_stBasicInfo.m_iCrusingRange = ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            TacomaCan.m_stBasicInfo.m_byUnitType = bydata[9];
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            Intent intent = new Intent(EventUtils.MCU_CAR_CAN_CURTRIP_PAJERO_INFO);
                            intent.putExtra(EventUtils.CAR_CAN_CUSFUEL_PAJERO_DATA, bydata);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            Intent intent2 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_KEY_FUEL_INFO");
                            intent2.putExtra("AverageSpeed", TacomaCan.m_stBasicInfo.m_iAverageSpeed);
                            intent2.putExtra("CrusingRange", TacomaCan.m_stBasicInfo.m_iCrusingRange);
                            intent2.putExtra("byUnitType", TacomaCan.m_stBasicInfo.m_byUnitType);
                            TacomaCan.this.mContext.sendBroadcast(intent2);
                        }

                        public void OnHandleCanCurrentTripInfoCmd(byte[] bydata) {
                            TacomaCan.m_stBasicInfo.m_byInstantFuelUnit = bydata[3];
                            TacomaCan.m_stBasicInfo.m_iMinFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            TacomaCan.m_stBasicInfo.m_iInstantfuel = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            Intent intent = new Intent(EventUtils.MCU_CAR_CAN_CUSFUEL_PAJERO_INFO);
                            intent.putExtra(EventUtils.CAR_CAN_CUSFUEL_PAJERO_DATA, bydata);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanHistoryTripInfoCmd(byte[] bydata) {
                            TacomaCan.m_stBasicInfo.m_byHistoryFuelUnit = bydata[3];
                            TacomaCan.m_stBasicInfo.m_iHistoryFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            TacomaCan.m_stBasicInfo.m_iHistoryFuelarray[1] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            TacomaCan.m_stBasicInfo.m_iHistoryFuelarray[2] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            TacomaCan.m_stBasicInfo.m_iHistoryFuelarray[3] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            TacomaCan.m_stBasicInfo.m_iHistoryFuelarray[4] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            TacomaCan.m_stBasicInfo.m_iHistoryFuelarray[5] = (bydata[15] & 255) | ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPastFifteenHistoryTripInfoCmd(byte[] bydata) {
                            TacomaCan.m_stBasicInfo.m_byMinFuelUnit = bydata[3];
                            TacomaCan.m_stBasicInfo.m_iMinFuelarray[1] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            TacomaCan.m_stBasicInfo.m_iMinFuelarray[2] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            TacomaCan.m_stBasicInfo.m_iMinFuelarray[3] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            TacomaCan.m_stBasicInfo.m_iMinFuelarray[4] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            TacomaCan.m_stBasicInfo.m_iMinFuelarray[5] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            TacomaCan.m_stBasicInfo.m_iMinFuelarray[6] = ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[15] & 255);
                            TacomaCan.m_stBasicInfo.m_iMinFuelarray[7] = ((bydata[16] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[17] & 255);
                            TacomaCan.m_stBasicInfo.m_iMinFuelarray[8] = ((bydata[18] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[19] & 255);
                            TacomaCan.m_stBasicInfo.m_iMinFuelarray[9] = ((bydata[20] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[21] & 255);
                            TacomaCan.m_stBasicInfo.m_iMinFuelarray[10] = ((bydata[22] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[23] & 255);
                            TacomaCan.m_stBasicInfo.m_iMinFuelarray[11] = ((bydata[24] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[25] & 255);
                            TacomaCan.m_stBasicInfo.m_iMinFuelarray[12] = ((bydata[26] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[27] & 255);
                            TacomaCan.m_stBasicInfo.m_iMinFuelarray[13] = ((bydata[28] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[29] & 255);
                            TacomaCan.m_stBasicInfo.m_iMinFuelarray[14] = ((bydata[30] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[31] & 255);
                            TacomaCan.m_stBasicInfo.m_iMinFuelarray[15] = (bydata[33] & 255) | ((bydata[32] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.m_bHaveTPMS = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.m_bHaveTPMS = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                TacomaCan.m_stBasicInfo.m_bTPMSShowStyle = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.m_bTPMSShowStyle = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TacomaCan.m_stBasicInfo.m_bSpareHaveTPMS = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.m_bSpareHaveTPMS = 0;
                            }
                            TacomaCan.m_stBasicInfo.m_byTPMSUnit = 3 & bydata[3];
                            TacomaCan.m_stBasicInfo.m_byFLTmpsData = bydata[4] & 255;
                            TacomaCan.m_stBasicInfo.m_byFRTmpsData = bydata[5] & 255;
                            TacomaCan.m_stBasicInfo.m_byRLTmpsData = bydata[6] & 255;
                            TacomaCan.m_stBasicInfo.m_byRRTmpsData = bydata[7] & 255;
                            TacomaCan.m_stBasicInfo.m_bySpareTmpsData = bydata[8] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanVehicleControlSetCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.bDatimeRunninglights = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.bDatimeRunninglights = 0;
                            }
                            TacomaCan.m_stBasicInfo.byHeadLampsOnSensitivity = (bydata[3] & 112) >> 4;
                            TacomaCan.m_stBasicInfo.bySetCarlightofftime = (bydata[3] & 12) >> 2;
                            TacomaCan.m_stBasicInfo.byHeadlampsAutotimer = bydata[3] & 3;
                            if ((bydata[4] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.bAutoLockbySpeed = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.bAutoLockbySpeed = 0;
                            }
                            if ((bydata[4] & 64) > 0) {
                                TacomaCan.m_stBasicInfo.bAutoLockbyshiftFromP = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.bAutoLockbyshiftFromP = 0;
                            }
                            if ((bydata[4] & 32) > 0) {
                                TacomaCan.m_stBasicInfo.bAutoLockbyshiftToP = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.bAutoLockbyshiftToP = 0;
                            }
                            if ((bydata[4] & 16) > 0) {
                                TacomaCan.m_stBasicInfo.bRemotepressUnlock = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.bRemotepressUnlock = 0;
                            }
                            if (TacomaCan.this.mAirSupplierID == 12) {
                                if ((bydata[4] & 8) > 0) {
                                    TacomaCan.m_stBasicInfo.bUnitMeasurement = 1;
                                } else {
                                    TacomaCan.m_stBasicInfo.bUnitMeasurement = 0;
                                }
                            }
                            TacomaCan.m_stBasicInfo.byLockUnlockFeekBackTone = bydata[4] & 7;
                            if ((bydata[5] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.bKeyPressUnlock = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.bKeyPressUnlock = 0;
                            }
                            if ((bydata[5] & 64) > 0) {
                                TacomaCan.m_stBasicInfo.bDriverDoorUnLock = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.bDriverDoorUnLock = 0;
                            }
                            if ((bydata[5] & 32) > 0) {
                                TacomaCan.m_stBasicInfo.bZhiNengDoorLock = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.bZhiNengDoorLock = 0;
                            }
                            if ((bydata[5] & 16) > 0) {
                                TacomaCan.m_stBasicInfo.bZhiNengLockOnKeyRun = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.bZhiNengLockOnKeyRun = 0;
                            }
                            if ((bydata[5] & 8) > 0) {
                                TacomaCan.m_stBasicInfo.bLockUnlockFeekBackByLights = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.bLockUnlockFeekBackByLights = 0;
                            }
                            if (TacomaCan.this.mAirSupplierID == 12) {
                                TacomaCan.m_stBasicInfo.iRearDoorAdjustment = bydata[5] & 7;
                            }
                            if ((bydata[6] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.bAcAutoShift = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.bAcAutoShift = 0;
                            }
                            if ((bydata[6] & 64) > 0) {
                                TacomaCan.m_stBasicInfo.bIntOutAUTOshift = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.bIntOutAUTOshift = 0;
                            }
                            TacomaCan.m_stBasicInfo.byAutoRelockTimer = bydata[6] & 3;
                            if (TacomaCan.this.mAirSupplierID == 12 && ((TacomaCan.this.mLogoType == 136 || TacomaCan.this.mLogoType == 138 || TacomaCan.this.mLogoType == 137) && bydata.length > 7)) {
                                TacomaCan.m_stBasicInfo.bAutomaticDoorUnlock = bydata[7] & 3;
                                TacomaCan.m_stBasicInfo.bAutomaticDoorLock = (bydata[7] & 12) >> 2;
                            }
                            if (TacomaCan.this.mCarType == 182 || TacomaCan.this.mCarType == 183) {
                                TacomaCan.m_stBasicInfo.iAfterCameraGuideLine = (bydata[7] & 192) >> 6;
                            }
                            if (TacomaCan.this.mAirSupplierID == 25 && bydata.length > 9) {
                                TacomaCan.m_stBasicInfo.bWirelessLockWhenDoorOpened = (bydata[7] & 4) > 0;
                                TacomaCan.m_stBasicInfo.bUnitMeasurement = (bydata[7] >> 3) & 3;
                                TacomaCan.m_stBasicInfo.bDriversSeatEasyExit = (bydata[8] >> 3) & 3;
                                TacomaCan.m_stBasicInfo.bExteriorLightsAutooffTimer = (bydata[8] >> 5) & 3;
                            }
                            if (TacomaCan.this.mAirSupplierID == 12 && bydata.length > 9) {
                                TacomaCan.m_stBasicInfo.bSmallScreenColorSetting = (bydata[6] >> 4) & 3;
                                TacomaCan.m_stBasicInfo.bConvenienceServices = (bydata[7] >> 5) & 3;
                                TacomaCan.m_stBasicInfo.bWirelessLockWhenDoorOpened = (bydata[7] & 16) > 0;
                                TacomaCan.m_stBasicInfo.bAutoDoorUnlock = (bydata[7] >> 2) & 3;
                                TacomaCan.m_stBasicInfo.bAutoDoorLock = bydata[7] & 3;
                                TacomaCan.m_stBasicInfo.bSmallScreenFuelConsumptionUnit = (bydata[8] >> 6) & 3;
                                TacomaCan.m_stBasicInfo.bDriversSeatEasyExit = 3 & (bydata[8] >> 4);
                                TacomaCan.m_stBasicInfo.bLanguage = bydata[8] & 15;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanHybridIndicateCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanHybridIndicateCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.bHyBridOn = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bHyBridOn = false;
                            }
                            TacomaCan.m_stBasicInfo.byFunbattery = (byte) (bydata[3] & 15);
                            if ((bydata[4] & 1) > 0) {
                                TacomaCan.m_stBasicInfo.bDevicebattery = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bDevicebattery = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                TacomaCan.m_stBasicInfo.bDevicewheel = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bDevicewheel = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                TacomaCan.m_stBasicInfo.bEnginemotor = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bEnginemotor = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                TacomaCan.m_stBasicInfo.bEnginewheels = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bEnginewheels = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                TacomaCan.m_stBasicInfo.bBatterymotor = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bBatterymotor = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                TacomaCan.m_stBasicInfo.bWheelmotor = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bWheelmotor = false;
                            }
                            Log.i(TacomaCan.TAG, "bEnginewheels: " + TacomaCan.m_stBasicInfo.bEnginewheels);
                            Log.i(TacomaCan.TAG, "bEnginemotor: " + TacomaCan.m_stBasicInfo.bEnginemotor);
                            Log.i(TacomaCan.TAG, "bDevicewheel: " + TacomaCan.m_stBasicInfo.bDevicewheel);
                            Log.i(TacomaCan.TAG, "bDevicebattery: " + TacomaCan.m_stBasicInfo.bDevicebattery);
                            Log.i(TacomaCan.TAG, "byFunbattery: " + ((int) TacomaCan.m_stBasicInfo.byFunbattery));
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                            if (TacomaCan.this.mCarType == 164 || TacomaCan.this.mCarType == 165 || TacomaCan.this.mCarType == 285 || TacomaCan.this.mCarType == 269 || TacomaCan.this.mCarType == 272) {
                                return;
                            }
                            Log.i(TacomaCan.TAG, "OnHandleCanPwrAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            TacomaCan.m_stBasicInfo.iFADVol = (bydata[3] & 240) >> 4;
                            TacomaCan.m_stBasicInfo.iBALVol = bydata[3] & 15;
                            TacomaCan.m_stBasicInfo.iBassVol = (bydata[4] & 240) >> 4;
                            TacomaCan.m_stBasicInfo.iTrebleVol = bydata[4] & 15;
                            TacomaCan.m_stBasicInfo.iMiddleVol = (bydata[5] & 240) >> 4;
                            TacomaCan.m_stBasicInfo.byASLVal = bydata[5] & 15;
                            Log.i(TacomaCan.TAG, "byASLVal: " + TacomaCan.m_stBasicInfo.byASLVal);
                            Log.i(TacomaCan.TAG, "bydata[6]: " + ((int) bydata[6]));
                            TacomaCan.m_stBasicInfo.iMainVol = bydata[6];
                            if (TacomaCan.this.mAirSupplierID == 25) {
                                TacomaCan.m_stBasicInfo.byLoopbacksoundVal = (bydata[7] >> 2) & 1;
                            } else {
                                TacomaCan.m_stBasicInfo.byLoopbacksoundVal = bydata[7];
                                TacomaCan.m_stBasicInfo.pselState = (bydata[7] >> 4) & 3;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            if (TacomaCan.this.mCarType == 231 || TacomaCan.this.mCarType == 246 || TacomaCan.this.mLogoType == 214 || TacomaCan.this.mLogoType == 253) {
                                int i = bydata[6] & 255;
                                Intent intent = new Intent(EventUtils.CAR_MAIN_VOL_EVT);
                                intent.putExtra(EventUtils.CAR_MAIN_VOL_EVT_TRA, i);
                                TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanPwrAMPSysInfoCmd(byte[] bydata) {
                            if (TacomaCan.this.mCarType == 164 || TacomaCan.this.mCarType == 165 || TacomaCan.this.mCarType == 285 || TacomaCan.this.mCarType == 269 || TacomaCan.this.mCarType == 272) {
                                return;
                            }
                            if ((bydata[3] & 1) > 0) {
                                TacomaCan.m_stBasicInfo.byOriginalAMPNode = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.byOriginalAMPNode = 0;
                            }
                            if ((bydata[3] & 2) > 0) {
                                TacomaCan.m_stBasicInfo.byBackseatNode = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.byBackseatNode = 0;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TacomaCan.m_stBasicInfo.byAMPPwrOnoff = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.byAMPPwrOnoff = 0;
                            }
                            if ((bydata[3] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.byMuteOn = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.byMuteOn = 0;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TacomaCan.m_stBasicInfo.byCarFullSwitch = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.byCarFullSwitch = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                TacomaCan.m_stBasicInfo.byCarFullCamaraNode = 1;
                            } else {
                                TacomaCan.m_stBasicInfo.byCarFullCamaraNode = 0;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            if (TacomaCan.mApp == null || TacomaCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                TacomaCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanSeatHotCmd(byte[] bydata) {
                            if (TacomaCan.this.mCarType == 80 || TacomaCan.this.mCarType == 81) {
                                TacomaCan.this.mCarAirState.byLeftAQSLevel = bydata[3] & 7;
                                if ((bydata[3] & 8) > 0) {
                                    TacomaCan.this.mCarAirState.byLeftSeatHotAuto = true;
                                } else {
                                    TacomaCan.this.mCarAirState.byLeftSeatHotAuto = false;
                                }
                                TacomaCan.this.mCarAirState.byLeftColdLevel = (bydata[3] >> 4) & 7;
                                if ((bydata[3] & 128) > 0) {
                                    TacomaCan.this.mCarAirState.byLeftSeatColdAuto = true;
                                } else {
                                    TacomaCan.this.mCarAirState.byLeftSeatColdAuto = false;
                                }
                                TacomaCan.this.mCarAirState.byRightAQSLevel = bydata[4] & 7;
                                if ((bydata[4] & 8) > 0) {
                                    TacomaCan.this.mCarAirState.byRightSeatHotAuto = true;
                                } else {
                                    TacomaCan.this.mCarAirState.byRightSeatHotAuto = false;
                                }
                                TacomaCan.this.mCarAirState.byRightColdLevel = 7 & (bydata[4] >> 4);
                                if ((bydata[4] & 128) > 0) {
                                    TacomaCan.this.mCarAirState.byRightSeatColdAuto = true;
                                } else {
                                    TacomaCan.this.mCarAirState.byRightSeatColdAuto = false;
                                }
                            } else {
                                TacomaCan.this.mCarAirState.byLeftAQSLevel = bydata[3] & 15;
                                TacomaCan.this.mCarAirState.byLeftColdLevel = (bydata[3] >> 4) & 15;
                                TacomaCan.this.mCarAirState.byRightAQSLevel = bydata[4] & 15;
                                TacomaCan.this.mCarAirState.byRightColdLevel = (bydata[4] >> 4) & 15;
                                if (bydata.length >= 7) {
                                    TacomaCan.this.mCarAirState.byLeftColdLevel = bydata[5];
                                    TacomaCan.this.mCarAirState.byRightColdLevel = bydata[6];
                                }
                            }
                            if (TacomaCan.this.mCustomerType == 4 && TacomaCan.this.mProvider != null) {
                                TacomaCan.this.mProvider.updateRecord(SysProviderOpt.SYS_LEFT_SET_HOT_KEY, TacomaCan.this.mCarAirState.byLeftAQSLevel + "");
                                TacomaCan.this.mProvider.updateRecord(SysProviderOpt.SYS_RIGHT_SET_HOT_KEY, TacomaCan.this.mCarAirState.byRightAQSLevel + "");
                            }
                            TacomaCan.this.mHandler.sendEmptyMessage(4096);
                            Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                            intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TacomaCan.this.mCarAirState);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanRWRX5VehicleControlSetCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.bFollowGohome = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bFollowGohome = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TacomaCan.m_stBasicInfo.bSearchCarIndi = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bSearchCarIndi = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.bRemoteUnlockMode = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bRemoteUnlockMode = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                TacomaCan.m_stBasicInfo.bSmartUnlockNear = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bSmartUnlockNear = false;
                            }
                            if (bydata.length >= 7) {
                                if ((bydata[5] & 128) > 0) {
                                    TacomaCan.m_stBasicInfo.bEconomicdriving = true;
                                } else {
                                    TacomaCan.m_stBasicInfo.bEconomicdriving = false;
                                }
                                if ((bydata[6] & 128) > 0) {
                                    TacomaCan.m_stBasicInfo.bSystemtone = true;
                                } else {
                                    TacomaCan.m_stBasicInfo.bSystemtone = false;
                                }
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCan408CarStatusCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.bAutomatic_wiper_after_backing_out = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bAutomatic_wiper_after_backing_out = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                TacomaCan.m_stBasicInfo.bBackRadarSwitchOn = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bBackRadarSwitchOn = false;
                            }
                            TacomaCan.m_stBasicInfo.byMoodlightingValue = (byte) (((bydata[4] & 255) >> 5) & 7);
                            TacomaCan.m_stBasicInfo.byIgohomelightingValue = (byte) (((bydata[5] & 255) >> 6) & 3);
                            Log.i(TacomaCan.TAG, "m_stBasicInfo.byIgohomelightingValue: " + ((int) TacomaCan.m_stBasicInfo.byIgohomelightingValue));
                            TacomaCan.m_stBasicInfo.byWelcomelightingValue = (byte) (((bydata[5] & 255) >> 4) & 3);
                            if ((bydata[5] & 8) > 0) {
                                TacomaCan.m_stBasicInfo.bDaytimerunninglights = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bDaytimerunninglights = false;
                            }
                            TacomaCan.m_stBasicInfo.bySndSetType = (byte) (((bydata[5] & 255) >> 1) & 3);
                            Log.i(TacomaCan.TAG, "m_stBasicInfo.bySndSetType: " + ((int) TacomaCan.m_stBasicInfo.bySndSetType));
                            if ((bydata[6] & 128) > 0) {
                                TacomaCan.m_stBasicInfo.bBlindSpotDetection = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bBlindSpotDetection = false;
                            }
                            if ((bydata[6] & 64) > 0) {
                                TacomaCan.m_stBasicInfo.bEngineFunOn = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bEngineFunOn = false;
                            }
                            if ((bydata[6] & 32) > 0) {
                                TacomaCan.m_stBasicInfo.bWelcomeFunOn = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bWelcomeFunOn = false;
                            }
                            if ((bydata[6] & 8) > 0) {
                                TacomaCan.m_stBasicInfo.bCarDoorOpen = true;
                            } else {
                                TacomaCan.m_stBasicInfo.bCarDoorOpen = false;
                            }
                            TacomaCan.m_stBasicInfo.byLanSet = (byte) ((bydata[6] >> 0) & 15);
                            TacomaCan.m_stBasicInfo.byFuelUnitSet = (byte) (((bydata[7] & 255) >> 6) & 3);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanRearAirInfoCmd(byte[] bydata) {
                            String string;
                            Log.i(TacomaCan.TAG, "OnHandleCanRearAirInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            TacomaCan.mCarAirStruct.m_byRearLeftTemp = bydata[3] & 255;
                            TacomaCan.mCarAirStruct.m_byRearRighTemp = bydata[4] & 255;
                            int i = TacomaCan.mCarAirStruct.m_byRearLeftTemp;
                            String string2 = "";
                            if (i == 0) {
                                string = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (i == 31) {
                                string = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (TacomaCan.mCarAirStruct.m_byRearLeftTemp < 1 || TacomaCan.mCarAirStruct.m_byRearLeftTemp > 254) ? "" : ((((double) (TacomaCan.mCarAirStruct.m_byRearLeftTemp - 1)) * 0.5d) + 18.0d) + "°C";
                            }
                            TacomaCan.this.mCarAirState.m_byRearLeftTemp = string;
                            if (TacomaCan.mCarAirStruct.m_byRearLeftTemp != 0 && TacomaCan.mCarAirStruct.m_byRearLeftTemp != 255) {
                                if (TacomaCan.mCarAirStruct.m_byRearLeftTemp == 16) {
                                    string2 = TacomaCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (TacomaCan.mCarAirStruct.m_byRearLeftTemp == 80) {
                                    string2 = TacomaCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    int i2 = TacomaCan.mCarAirStruct.m_byRearLeftTemp * 5;
                                    string2 = Integer.toString(i2 / 10) + "." + Integer.toString(i2 % 10) + "°C";
                                }
                            }
                            TacomaCan.this.mCarAirState.m_byRearLeftTemp = string2;
                            TacomaCan.this.mCarAirState.byRearFunStrength = bydata[5] & 15;
                            int i3 = ((bydata[5] & 240) >> 4) & 255;
                            if (i3 == 0) {
                                TacomaCan.this.mCarAirState.bRearFunDirectLevel = false;
                                TacomaCan.this.mCarAirState.bRearFunDirectFoot = false;
                            } else if (i3 == 1) {
                                TacomaCan.this.mCarAirState.bRearFunDirectLevel = true;
                                TacomaCan.this.mCarAirState.bRearFunDirectFoot = false;
                            } else if (i3 == 2) {
                                TacomaCan.this.mCarAirState.bRearFunDirectLevel = true;
                                TacomaCan.this.mCarAirState.bRearFunDirectFoot = true;
                            } else if (i3 != 3) {
                                TacomaCan.this.mCarAirState.bRearFunDirectLevel = false;
                                TacomaCan.this.mCarAirState.bRearFunDirectFoot = false;
                            } else {
                                TacomaCan.this.mCarAirState.bRearFunDirectLevel = false;
                                TacomaCan.this.mCarAirState.bRearFunDirectFoot = true;
                            }
                            if ((bydata[7] & 1) > 0) {
                                TacomaCan.this.mCarAirState.bRearAutoOn = true;
                            } else {
                                TacomaCan.this.mCarAirState.bRearAutoOn = false;
                            }
                            if (TacomaCan.this.mCarAirState.byRearFunStrength > 0) {
                                TacomaCan.this.mCarAirState.bRearAirOn = true;
                            } else {
                                TacomaCan.this.mCarAirState.bRearAirOn = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                TacomaCan.this.mCarAirState.bRearDualOn = true;
                            } else {
                                TacomaCan.this.mCarAirState.bRearDualOn = false;
                            }
                            TacomaCan.this.mHandler.sendEmptyMessage(TacomaCan.WHAT_REAR_AIR_DATA);
                            Log.i(TacomaCan.TAG, "m_byRearLeftTemp: " + TacomaCan.this.mCarAirState.m_byRearLeftTemp);
                        }

                        public void OnHandleCanCrownCarbodyInforCmd(byte[] bydata) {
                            int i;
                            Log.i(TacomaCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                            if (TacomaCan.this.mLogoType == 335 && bydata[3] == 1) {
                                if ((bydata[8] & 32) > 0) {
                                    Log.i(TacomaCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                    TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                } else {
                                    Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                    TacomaCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                }
                            }
                            if (TacomaCan.this.mCarType != 1700 && TacomaCan.this.mCarType != 1710 && (((TacomaCan.this.mCarType != 42 && TacomaCan.this.mCarType != 43) || (TacomaCan.this.mSpecialEdition && TacomaCan.this.mCustomerType == 2 && (TacomaCan.this.mLogoType == 136 || TacomaCan.this.mLogoType == 138 || TacomaCan.this.mLogoType == 137))) && TacomaCan.this.mCarType != 235 && TacomaCan.this.mCarType != 100 && TacomaCan.this.mCarType != 99 && TacomaCan.this.mCarType != 277 && TacomaCan.this.mCarType != 333 && TacomaCan.this.mCarType != 339)) {
                                if (TacomaCan.this.mAirSupplierID == 4 && Build.VERSION.SDK_INT >= 25 && (TacomaCan.this.mCarType == 73 || TacomaCan.this.mCarType == 74 || TacomaCan.this.mCarType == 75)) {
                                    TacomaCan.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                                    TacomaCan.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                                    TacomaCan.this.iCarSpeed = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                                    byte[] bArr = {(byte) TacomaCan.this.iCarSpeed, TacomaCan.this.byEngineSpeedH, TacomaCan.this.byEngineSpeedL};
                                    Intent intent3 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                    intent3.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                                    TacomaCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                    return;
                                }
                                byte b = bydata[3];
                                if (b == 1) {
                                    Intent intent4 = new Intent(EventUtils.CAR_LIGHT_STATE);
                                    if ((bydata[8] & 32) > 0) {
                                        Log.i(TacomaCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                                        Intent intent5 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                        intent5.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                        TacomaCan.this.mContext.sendBroadcastAsUser(intent5, UserHandle.ALL);
                                        intent4.putExtra(EventUtils.CAR_LIGHT_STATE_RIGHT, true);
                                    } else {
                                        Intent intent6 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                        intent6.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                        TacomaCan.this.mContext.sendBroadcastAsUser(intent6, UserHandle.ALL);
                                        intent4.putExtra(EventUtils.CAR_LIGHT_STATE_RIGHT, false);
                                    }
                                    if ((bydata[8] & 16) > 0) {
                                        intent4.putExtra(EventUtils.CAR_LIGHT_STATE_LEFT, true);
                                    } else {
                                        intent4.putExtra(EventUtils.CAR_LIGHT_STATE_LEFT, false);
                                    }
                                    if (TacomaCan.this.mCarType == 127 || TacomaCan.this.mCarType == 126) {
                                        TacomaCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                                        return;
                                    }
                                    return;
                                }
                                if (b == 2) {
                                    Log.i(TacomaCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                                    TacomaCan tacomaCan = TacomaCan.this;
                                    stBasicInfo stbasicinfo = TacomaCan.m_stBasicInfo;
                                    int i2 = (((bydata[15] & 255) * 256) + (bydata[16] & 255)) / 100;
                                    stbasicinfo.iSpeedVal = i2;
                                    tacomaCan.iCarSpeed = i2;
                                    byte[] bArr2 = {(byte) TacomaCan.this.iCarSpeed, TacomaCan.this.byEngineSpeedH, TacomaCan.this.byEngineSpeedL};
                                    Intent intent7 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                    intent7.putExtra("EventUtils.CAR_CAN_DATA", bArr2);
                                    TacomaCan.this.mContext.sendBroadcastAsUser(intent7, UserHandle.ALL);
                                    return;
                                }
                                if (b != 3) {
                                    return;
                                }
                                TacomaCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                                TacomaCan.this.byEngineSpeedL = (byte) (bydata[5] & 255);
                                byte[] bArr3 = {(byte) TacomaCan.this.iCarSpeed, TacomaCan.this.byEngineSpeedH, TacomaCan.this.byEngineSpeedL};
                                Intent intent8 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent8.putExtra("EventUtils.CAR_CAN_DATA", bArr3);
                                TacomaCan.this.mContext.sendBroadcastAsUser(intent8, UserHandle.ALL);
                                if ((bydata[10] & 128) > 0) {
                                    i = ((bydata[10] & 255) - 255) - 1;
                                } else {
                                    i = bydata[10] & 255;
                                }
                                if (TacomaCan.this.iOutsideTmpBK != i) {
                                    TacomaCan.this.iOutsideTmpBK = i;
                                    Intent intent9 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                    intent9.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                                    TacomaCan.this.mContext.sendBroadcastAsUser(intent9, UserHandle.ALL);
                                    return;
                                }
                                return;
                            }
                            TacomaCan.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                            TacomaCan.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            TacomaCan.this.iCarSpeed = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                            byte[] bArr4 = {(byte) TacomaCan.this.iCarSpeed, TacomaCan.this.byEngineSpeedH, TacomaCan.this.byEngineSpeedL};
                            Intent intent10 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent10.putExtra("EventUtils.CAR_CAN_DATA", bArr4);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent10, UserHandle.ALL);
                        }

                        public void OnHandleMACanCarBTStatusInfoCmd(byte[] bydata) {
                            byte b = bydata[3];
                            if (((b & 4) >> 2) == 1) {
                                Intent intent = new Intent(EventUtils.HBCP_EVT_HSHF_STATUS);
                                intent.putExtra("com.szchoiceway.btsuite.DATA_INT", 3);
                                TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            } else {
                                Intent intent2 = new Intent(EventUtils.HBCP_EVT_HSHF_STATUS);
                                intent2.putExtra("com.szchoiceway.btsuite.DATA_INT", 1);
                                TacomaCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                            if (((b & 2) >> 1) == 1) {
                                if (!TacomaCan.bBTCALLStatus) {
                                    try {
                                        if (TacomaCan.mApp != null && TacomaCan.mApp.getEvtService() != null) {
                                            int unused = TacomaCan.iValidMode = TacomaCan.mApp.getEvtService().getValidMode();
                                        }
                                    } catch (RemoteException e) {
                                        e.printStackTrace();
                                    }
                                }
                                boolean unused2 = TacomaCan.bBTCALLStatus = true;
                                EventUtils.startActivityIfNotRuning(TacomaCan.this.mContext, "com.szchoiceway.canbus", EventUtils.PORSCHE_CONSOLE_CLASS_NAME);
                            }
                            if ((b & 1) == 1) {
                                if (TacomaCan.bBTCALLStatus) {
                                    TacomaCan.this.startLastModeActivity(TacomaCan.iValidMode);
                                }
                                boolean unused3 = TacomaCan.bBTCALLStatus = false;
                            }
                        }

                        public void OnHandleMACanCarPlayInfoCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleMACanCarPlayInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 4) {
                                return;
                            }
                            if (bydata[3] != -1 && bydata[4] != -1) {
                                if (bydata.length > 3) {
                                    TacomaCan.this.songTitle = TacomaCan.this.mContext.getString(R.string.lb_tracks) + String.format(Locale.CHINA, " %d", Integer.valueOf((bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)));
                                    Log.d(TacomaCan.TAG, "songTitle: " + TacomaCan.this.songTitle);
                                }
                            } else {
                                if (bydata.length < 6) {
                                    return;
                                }
                                int i = bydata[5] & 255;
                                if (i == 255) {
                                    TacomaCan.this.songTitle = "";
                                    TacomaCan.this.strOtherInfor = "";
                                } else if (i == 0) {
                                    try {
                                        TacomaCan.this.songTitle = "";
                                        TacomaCan.this.songTitle = new String(bydata, 6, bydata.length - 7, "utf-8");
                                        Log.d(TacomaCan.TAG, "songTitle 0 : " + TacomaCan.this.songTitle);
                                    } catch (UnsupportedEncodingException e) {
                                        e.printStackTrace();
                                    }
                                } else if (i == 1) {
                                    try {
                                        TacomaCan.this.strOtherInfor = new String(bydata, 6, bydata.length - 7, "utf-8");
                                        Log.d(TacomaCan.TAG, "strOtherInfor 1 : " + TacomaCan.this.strOtherInfor);
                                    } catch (UnsupportedEncodingException e2) {
                                        e2.printStackTrace();
                                    }
                                } else if (i == 2) {
                                    try {
                                        TacomaCan.this.strOtherInfor += new String(bydata, 6, bydata.length - 7, "utf-8");
                                        Log.d(TacomaCan.TAG, "strOtherInfor 2 : " + TacomaCan.this.strOtherInfor);
                                    } catch (UnsupportedEncodingException e3) {
                                        e3.printStackTrace();
                                    }
                                }
                            }
                            try {
                                if (TacomaCan.mApp == null || TacomaCan.mApp.getEvtService() == null) {
                                    return;
                                }
                                if (TacomaCan.mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue()) {
                                    TacomaCan.mApp.getEvtService().setValidModeInfor(TacomaCan.this.songTitle, TacomaCan.this.strOtherInfor, true);
                                } else {
                                    TacomaCan.this.songTitle = "";
                                    TacomaCan.this.strOtherInfor = "";
                                }
                            } catch (RemoteException e4) {
                                e4.printStackTrace();
                            }
                        }

                        public void OnHandleCanTantuLanSetCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanTantuLanSetCmd: " + EventUtils.bytesToHexString(bydata));
                            TacomaCan.m_stBasicInfo.byLanSet = (byte) (bydata[3] & 255);
                        }

                        public void OnHandleCanBadaoDiscInfo1Cmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanBadaoDiscInfo1Cmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent("badao_disc_info1");
                            intent.putExtra("info1", bydata);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanBadaoDiscInfo2Cmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanBadaoDiscInfo2Cmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent("badao_disc_info2");
                            intent.putExtra("info2", bydata);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanBadaoDiscInfo3Cmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanBadaoDiscInfo3Cmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent("badao_disc_info3");
                            intent.putExtra("info3", bydata);
                            TacomaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanBadaoPanelKeyCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "***OnHandleCanBadaoPanelKeyCmd***: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                int unused = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused2 = TacomaCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused3 = TacomaCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(TacomaCan.TAG, "iCanCar_button == " + TacomaCan.iCanCar_button);
                                    int unused4 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused5 = TacomaCan.receive_can_key_time = 0;
                                if (TacomaCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused6 = TacomaCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (TacomaCan.iCanCar_button <= 255) {
                                        if (TacomaCan.iCanCar_button == 1 || TacomaCan.iCanCar_button == 2 || TacomaCan.iCanCar_button == 3 || TacomaCan.iCanCar_button == 5) {
                                            int unused7 = TacomaCan.g_byKeyVal = 14;
                                        } else if (TacomaCan.iCanCar_button == 4) {
                                            int unused8 = TacomaCan.g_byKeyVal = 105;
                                        } else if (TacomaCan.iCanCar_button == 6) {
                                            int unused9 = TacomaCan.g_byKeyVal = 13;
                                        } else if (TacomaCan.iCanCar_button == 16) {
                                            int unused10 = TacomaCan.g_byKeyVal = 8;
                                        } else if (TacomaCan.iCanCar_button == 17) {
                                            int unused11 = TacomaCan.g_byKeyVal = 7;
                                        } else if (TacomaCan.iCanCar_button == 18) {
                                            int unused12 = TacomaCan.g_byKeyVal = 3;
                                        } else if (TacomaCan.iCanCar_button == 19) {
                                            int unused13 = TacomaCan.g_byKeyVal = 2;
                                        } else if (TacomaCan.iCanCar_button == 20) {
                                            int unused14 = TacomaCan.g_byKeyVal = 12;
                                        } else if (TacomaCan.iCanCar_button == 21) {
                                            int unused15 = TacomaCan.g_byKeyVal = 1;
                                        }
                                        int unused16 = TacomaCan.iCanCar_button = 0;
                                    }
                                }
                            }
                            if (TacomaCan.iCAN_RECE_BUTTON_FLAG != 0 || TacomaCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(TacomaCan.TAG, "Can key Num == " + TacomaCan.g_byKeyVal);
                            if (TacomaCan.mApp != null) {
                                TacomaCan.sendBroadcastCanKeyExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", TacomaCan.g_byKeyVal);
                            }
                            int unused17 = TacomaCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanCarMediaCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanCarMediaCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 3) {
                                return;
                            }
                            int i = bydata[3] & 255;
                            switch (i) {
                                case 0:
                                    TacomaCan.this.songTitle = "AM";
                                    if (TacomaCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(TacomaCan.this.mContext, ChUIUtil.RADIO_PACKAGE_NAME, ChUIUtil.RADIO_CLASS_NAME);
                                        if (TacomaCan.mApp != null) {
                                            TacomaCan.sendBroadcastCanKeyExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 31);
                                        }
                                    }
                                    break;
                                case 1:
                                    TacomaCan.this.songTitle = "FM";
                                    if (TacomaCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(TacomaCan.this.mContext, ChUIUtil.RADIO_PACKAGE_NAME, ChUIUtil.RADIO_CLASS_NAME);
                                        if (TacomaCan.mApp != null) {
                                            TacomaCan.sendBroadcastCanKeyExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 30);
                                        }
                                    }
                                    break;
                                case 2:
                                    TacomaCan.this.songTitle = "CD";
                                    if (TacomaCan.this.m_iPlayOldMode != i && TacomaCan.mApp != null) {
                                        TacomaCan.sendBroadcastCanKeyExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", EventUtils.CARTYPE_TOYOTA_ALPHA_HI);
                                    }
                                    break;
                                case 3:
                                    TacomaCan.this.songTitle = "USB";
                                    if (TacomaCan.this.m_iPlayOldMode != i && TacomaCan.mApp != null) {
                                        TacomaCan.sendBroadcastCanKeyExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 242);
                                    }
                                    break;
                                case 4:
                                    TacomaCan.this.songTitle = "A2DP";
                                    if (TacomaCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(TacomaCan.this.mContext, ChUIUtil.BTMUSIC_MODE_PACKAGE_NAME, ChUIUtil.BTMUSIC_MODE_CLASS_NAME);
                                    }
                                    break;
                                case 5:
                                    TacomaCan.this.songTitle = "AUX";
                                    if (TacomaCan.this.m_iPlayOldMode != i && TacomaCan.mApp != null) {
                                        TacomaCan.sendBroadcastCanKeyExtra(TacomaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 105);
                                    }
                                    break;
                                case 6:
                                    TacomaCan.this.songTitle = "TV";
                                    if (TacomaCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(TacomaCan.this.mContext, "com.szchoiceway.navigation", "com.szchoiceway.navigation.TVActivity");
                                    }
                                    break;
                                default:
                                    TacomaCan.this.songTitle = "OFF";
                                    break;
                            }
                            TacomaCan.this.strOtherInfor = "";
                        }

                        public void OnHandleCanODOMileageInfoCmd(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "OnHandleCanODOMileageInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 6) {
                                return;
                            }
                            TacomaCan.m_stBasicInfo.iODOMileage = ((bydata[3] & 255) * 65536) + ((bydata[4] & 255) * 256) + (bydata[5] & 255);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        private void onHandleCANPOWERAMPLIFIERSTATECMD(byte[] bydata) {
                            Log.i(TacomaCan.TAG, "onHandle_CAN_POWER_AMPLIFIER_STATE_CMD_sanling: " + EventUtils.bytesToHexString(bydata));
                            TacomaCan.powerEntity.currentFAD = (bydata[3] & 255) - 11;
                            Log.e(TacomaCan.TAG, TacomaCan.powerEntity.currentFAD + "------------------");
                            TacomaCan.powerEntity.currentBAL = (bydata[4] & 255) - 11;
                            TacomaCan.powerEntity.equalizer = bydata[5] & 255;
                            TacomaCan.powerEntity.currentBASS = (bydata[6] & 255) - 7;
                            TacomaCan.powerEntity.currentTRE = (bydata[7] & 255) - 7;
                            TacomaCan.powerEntity.currentMTD = (bydata[8] & 255) - 7;
                            TacomaCan.powerEntity.currentPUNCH = (bydata[9] & 255) - 5;
                            TacomaCan.powerEntity.vol = bydata[10] & 255;
                            TacomaCan.powerEntity.currentSurrondType = bydata[11] & 255;
                            TacomaCan.powerEntity.currentListenPosition = bydata[12] & 255;
                            TacomaCan.powerEntity.currentPrimidiaHD = bydata[13] & 255;
                            TacomaCan.powerEntity.currentSCV = bydata[14] & 255;
                            TacomaCan.powerEntity.currentDolbyVolume = bydata[15] & 255;
                            TacomaCan.powerEntity.powerState = bydata[16] & 1;
                            TacomaCan.this.mContext.sendBroadcastAsUser(new Intent("com.szchoiceway.canbus.test.PowerEntity"), UserHandle.ALL);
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
        if (this.mCustomerType == 13 && this.mUINumber == 126) {
            SendCmdLstToCanbus(czData, false);
            return;
        }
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
        SysProviderOpt sysProviderOpt;
        Log.i(TAG, "OnRefreshCanAirInfo" + mCarAirStruct.m_OutSideTemp);
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvOutSideTemp);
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
            int i5 = this.mCarType;
            if (i5 == 231 || i5 == 246 || i5 == 243 || i5 == 242) {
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
            imageButton2.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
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
        int i6 = this.mLogoType;
        if (i6 == 75 || i6 == 214 || i6 == 253 || i6 == 239 || i6 == 255) {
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
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnHuafen, this.mCarAirState.bHuaFenOn);
        Log.i(TAG, "mCarAirState.m_byLeftTemp = " + this.mCarAirState.m_byLeftTemp);
        if (this.mAirSupplierID == 12 && this.mLogoType == 136) {
            CarAirState carAirState = this.mCarAirState;
            carAirState.m_byRighTemp = carAirState.m_byLeftTemp;
        }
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
            mCarAirStruct.byLeftAQSLevel = sysProviderOpt.getRecordInteger(SysProviderOpt.SYS_LEFT_SET_HOT_KEY, 0);
            mCarAirStruct.byRightAQSLevel = this.mProvider.getRecordInteger(SysProviderOpt.SYS_RIGHT_SET_HOT_KEY, 0);
        }
        int i7 = this.mCarAirState.byLeftAQSLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.byLeftAQSLevel > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i7 != 0) {
            if ((i7 == 1 || i7 == 2 || i7 == 3) && textView4 != null) {
                textView4.setText(i7 + "");
            }
        } else if (textView4 != null) {
            textView4.setText("");
        }
        int i8 = this.mAirSupplierID;
        if ((i8 == 1 || i8 == 18) && (((i = this.mCarType) == 80 || i == 81) && this.mCarAirState.byLeftSeatHotAuto && textView4 != null)) {
            textView4.setText("A");
        }
        int i9 = this.mCarAirState.byRightAQSLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.byRightAQSLevel > 0);
        TextView textView5 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i9 != 0) {
            if ((i9 == 1 || i9 == 2 || i9 == 3 || i9 == 4) && textView5 != null) {
                textView5.setText("" + i9);
            }
        } else if (textView5 != null) {
            textView5.setText("");
        }
        int i10 = this.mAirSupplierID;
        if ((i10 == 1 || i10 == 18) && (((i2 = this.mCarType) == 80 || i2 == 81) && this.mCarAirState.byRightSeatHotAuto && textView5 != null)) {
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
        if ((i12 == 1 || i12 == 18) && (((i3 = this.mCarType) == 80 || i3 == 81) && this.mCarAirState.byLeftSeatColdAuto && textView6 != null)) {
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
        if ((i14 == 1 || i14 == 18) && (((i4 = this.mCarType) == 80 || i4 == 81) && this.mCarAirState.byRightSeatColdAuto && textView7 != null)) {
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
        ImageButton imageButton4 = (ImageButton) this.mCarAirView.findViewById(R.id.btnRunMode);
        if (imageButton4 != null) {
            int i17 = m_stBasicInfo.bDriverAssistOn;
            if (i17 == 1) {
                imageButton4.setImageResource(R.drawable.svg_eco_n);
                setAirBtnColor(R.id.btnRunMode, true);
            } else if (i17 == 2) {
                imageButton4.setImageResource(R.drawable.svg_power_huangguang_n);
                setAirBtnColor(R.id.btnRunMode, true);
            } else {
                imageButton4.setImageResource(R.drawable.svg_normal_n);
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
    }

    private void setAirFanLevel(int level) {
        int i;
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (horizonSeekBar != null) {
            int i2 = this.mCarType;
            if (i2 == 279 || (i = this.mLogoType) == 147 || i == 241 || i == 249) {
                horizonSeekBar.setMax(5);
            } else if (i == 240 || i == 252 || ((i2 == 277 || i2 == 333 || i2 == 339) && this.mCarYear == 1)) {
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
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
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
            } else if (i19 == 78 || i19 == 79 || i19 == 21 || i19 == 23 || i19 == 103 || i19 == 104 || i19 == 168 || i19 == 169 || i19 == 99 || i19 == 100 || i19 == 73 || i19 == 74 || i19 == 75 || i19 == 43 || i19 == 42 || i19 == 277 || i19 == 333 || i19 == 339 || ((this.mAirSupplierID == 11 && i19 == 72) || i19 == 1710 || i19 == 1700 || (i = this.mLogoType) == 102 || i == 101)) {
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
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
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

    /* JADX WARN: Code duplicated, block: B:111:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:210:0x03b9  */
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
                } else if (i7 == 12 && (((i4 = this.mLogoType) == 136 || i4 == 138 || i4 == 137 || i4 == 182 || i4 == 183) && i5 >= 32 && i5 <= 35)) {
                    string4 = (((double) i5) * 0.5d) + "°C";
                } else if (i7 != 8 || (!((i3 = this.mCarType) == 126 || i3 == 127) || i5 < 32 || i5 > 35)) {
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
                } else if (i10 == 12 && (((i2 = this.mLogoType) == 136 || i2 == 138 || i2 == 137 || i2 == 182 || i2 == 183) && i6 >= 32 && i6 <= 35)) {
                    string3 = (((double) i6) * 0.5d) + "°C";
                } else if (i10 != 8 || (!((i = this.mCarType) == 126 || i == 127) || i6 < 32 || i6 > 35)) {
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
        this.mCarAirState.byLeftAQSLevel = (bydata[0] & 224) >> 5;
        this.mCarAirState.byLeftColdLevel = (bydata[0] >> 2) & 7;
        this.mCarAirState.byRightAQSLevel = (bydata[1] & 224) >> 5;
        this.mCarAirState.byRightColdLevel = (bydata[1] >> 2) & 7;
        Log.i(TAG, "mCarAirState.byLeftAQSLevel == " + this.mCarAirState.byLeftAQSLevel);
        Log.i(TAG, "mCarAirState.byRightAQSLevel == " + this.mCarAirState.byRightAQSLevel);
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
            message.what = TacomaCan.MSG_REFRESH_COMPASS;
            TacomaCan.this.mHandler.sendMessage(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAirWindModeAnimStart(int delaytime) {
        this.mHandler.removeMessages(4169);
        this.mHandler.sendEmptyMessageDelayed(4169, delaytime);
    }

    private void setRotateAnimStart(int id) {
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
        setImageButtonColor(imageButton, ContextCompat.getColor(this.mContext, getThemeColors(bBtnSelect)));
    }

    private void setSystemUIBtnColor(int color) {
        for (int size = this.mSysuiBtnList.size() - 1; size >= 0; size--) {
            setImageButtonColor((ImageButton) this.mSysuiBtnList.valueAt(size), color);
        }
    }

    private void setImageButtonColor(ImageButton btn, int color) {
        Drawable drawable = btn.getDrawable();
        if (drawable != null) {
            btn.setImageDrawable(tintDrawable(drawable, ColorStateList.valueOf(color)));
        }
    }

    public Drawable tintDrawable(Drawable drawable, ColorStateList colors) {
        Drawable drawableWrap = DrawableCompat.wrap(drawable);
        DrawableCompat.setTintList(drawableWrap, colors);
        return drawableWrap;
    }

    public int getThemeColors(boolean bSelect) {
        if (bSelect) {
            return this.mNightMode ? R.color.color_airBtn_select_night : R.color.color_airBtn_select;
        }
        return this.mNightMode ? R.color.color_airBtn_normal_night : R.color.color_airBtn_normal;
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
}
