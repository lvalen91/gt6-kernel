package com.szchoiceway.canbus.RiChan;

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
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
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
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.CarAirClickWithVoice;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.CanbusRecDataService;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.ChUIUtil;
import com.szchoiceway.utils.MultipleUtils;
import com.szchoiceway.view.GPSMonitor;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class RichanCan extends View implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener, CanbusRecDataService.OnCanProcessCmd {
    public static final byte CAN_360_LOOK_AROUND_CMD = 115;
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 30;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_DRIVE_MODE_CMD = 117;
    public static final byte CAN_CAR_INFOR_CMD_RZC = 125;
    public static final byte CAN_CAR_MEDIA_MODE_CMD_RZC = 64;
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
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 82;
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
    public static final byte CAN_XP_ENGINE_SPEED_CMD = 80;
    public static final byte CAN_XP_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_XP_GLONASS_INFO_CMD = -107;
    public static final byte CAN_XP_WHEEL_KEY_CMD = 47;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final int MSG_REFRESH_COMPASS = 4167;
    private static final int MSG_START_ANIM_CAR_EVENT = 4168;
    private static final int MSG_START_ANIM_EVENT = 4169;
    private static final int MSG_STOP_ANIM_EVENT = 4170;
    private static final String TAG = "RichanCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_BT_STATUS_EVT = 4148;
    private static final int WHAT_SEND_CAN_MAIL_VOL_EVT = 4149;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_SYS_TIME_TOCAN_EVT = 4152;
    private static final int WHAT_SHOW_WND = 4099;
    private static int g_byKeyVal;
    private static int iCAN_RECE_BUTTON_FLAG;
    private static int iCanCar_button;
    private static CanApp mApp;
    private static int m_iWheelTrackData;
    public static byte mbyDoorData;
    public static byte mbyDoorDataOld;
    private static int receive_can_key_time;
    private double GpsbearOld;
    private boolean bAccAnimStatus;
    private boolean bFunFootOld;
    private boolean bFunHeadOld;
    private boolean bFunLevelOld;
    private boolean bMoveFanlevelPosition;
    private boolean bYouTaiCar;
    byte byEngineSpeedH;
    byte byEngineSpeedL;
    private int iCarAirDuration;
    int iCarSpeed;
    private int iOusideTempOld;
    private int iOutsideTmpBK;
    public int[] iRadarArray;
    public int[] iRadarArray2;
    public int[] iRadarArray3;
    private int iRecAirDate0x55Length;
    private int mAirSupplierID;
    private AnimationDrawable mAnimAirBlowDrawable;
    private AnimationDrawable mAnimCarDrawable;
    private boolean mAutoStateChange;
    private int mBTConnectOldState;
    private int mBTConnectState;
    private BnrRichanClickEvent mBnrRichanEvt;
    private EventUtils.LongClickThread mBtnDelLongClick;
    private CarAirClickWithVoice mCarAirClickWithVoice;
    private CarAirState mCarAirState;
    private View mCarAirView;
    private int mCarType;
    private int mCarYear;
    private boolean mChangeAirButtonOrder;
    private Configuration mConfiguration;
    private float mCurPosX;
    private float mCurPosY;
    private int mCustomerType;
    private GPSMonitor mGPSMonitor;
    private Handler mHandler;
    private int mHeight;
    public int mHeightPixels;
    private boolean mIsCarAirShow;
    private boolean mIsXFYCanBox;
    private int mLogoType;
    protected SysInforModule mModel;
    private View.OnTouchListener mMyTouchEvt;
    private boolean mNightMode;
    private float mPosX;
    private float mPosY;
    protected Handler mProcessHandler;
    private SysProviderOpt mProvider;
    private RZCClickEvent mRZCClickEvt;
    private byte[] mRecAirDataOld;
    private int mRetractPos;
    private int mSystemTitleHeight;
    private SparseArray<View> mSysuiBtnList;
    private String mTopActClassName;
    private int mTudaCarType;
    private int mUINumber;
    private VWClickEvent mVWClickEvt;
    private int mWidth;
    public int mWidthPixels;
    private XPClickEvent mXPClickEvt;
    private int m_iPlayOldMode;
    private boolean mbTmpUnitC;
    private int miValidMode;
    private ImageView mimgCarAirAmin;
    private ImageView mimgCarAirBlowAmin;
    private String songTitle;
    private String strAblumInfoOld;
    private String strOtherInfor;
    private String strTitleInfoOld;
    private WindowManager wm;
    private WindowManager.LayoutParams wmCarAirParams;
    private static Object mObject = new Object();
    private static byte[] mAirData = new byte[9];
    private static byte[] m_stBackRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stHeadRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stBackRadarInfoOld = null;
    private static byte[] m_stHeadRadarInfoOld = null;
    private static byte[] mAirDataold = new byte[9];
    private static boolean bFirstRecAir = true;
    private static boolean bFirstPowerOn = true;
    public static byte mbyTurnRightData = 0;
    public static byte mbyTurnRightDataOld = 0;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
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

    static /* synthetic */ int access$6208() {
        int i = receive_can_key_time;
        receive_can_key_time = i + 1;
        return i;
    }

    public RichanCan(Context context) {
        int i;
        super(context);
        this.mSysuiBtnList = new SparseArray<>();
        this.mProcessHandler = null;
        this.mTopActClassName = "";
        this.mBTConnectState = 0;
        this.mBTConnectOldState = 0;
        this.mModel = new SysInforModule();
        this.iCarSpeed = 0;
        this.byEngineSpeedH = (byte) 0;
        this.byEngineSpeedL = (byte) 0;
        this.wmCarAirParams = new WindowManager.LayoutParams();
        this.wm = null;
        this.mCarAirView = null;
        this.mIsCarAirShow = false;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
        this.mProvider = null;
        this.mCarType = 0;
        this.mCustomerType = 0;
        this.mRetractPos = 0;
        this.mLogoType = 0;
        this.mBnrRichanEvt = new BnrRichanClickEvent();
        this.mVWClickEvt = new VWClickEvent();
        this.mXPClickEvt = new XPClickEvent();
        this.mRZCClickEvt = new RZCClickEvent();
        this.mBtnDelLongClick = null;
        this.mAirSupplierID = 0;
        this.iRadarArray = new int[9];
        this.iRadarArray2 = new int[]{EventUtils.CARTYPE_K5_HI, 110, 90, 60, 30};
        this.iRadarArray3 = new int[]{EventUtils.CARTYPE_K5_HI, 30, 60, 90, 110};
        this.mIsXFYCanBox = false;
        this.bYouTaiCar = false;
        this.mbTmpUnitC = true;
        this.m_iPlayOldMode = -1;
        this.songTitle = "";
        this.strOtherInfor = "";
        this.mChangeAirButtonOrder = false;
        this.mAutoStateChange = false;
        this.iOusideTempOld = 0;
        this.mTudaCarType = 0;
        this.mCarAirState = CarAirState.getCarAirStateInstance();
        this.GpsbearOld = 0.0d;
        this.strTitleInfoOld = "";
        this.strAblumInfoOld = "";
        this.mUINumber = 0;
        this.bMoveFanlevelPosition = true;
        this.mCarYear = 0;
        this.miValidMode = 0;
        this.mWidthPixels = 0;
        this.mHeightPixels = 0;
        this.mimgCarAirAmin = null;
        this.mimgCarAirBlowAmin = null;
        this.mAnimCarDrawable = null;
        this.mAnimAirBlowDrawable = null;
        this.iCarAirDuration = 0;
        this.bAccAnimStatus = true;
        this.iRecAirDate0x55Length = 0;
        this.mRecAirDataOld = new byte[8];
        this.mPosX = 0.0f;
        this.mPosY = 0.0f;
        this.mCurPosX = 0.0f;
        this.mCurPosY = 0.0f;
        this.iOutsideTmpBK = -1;
        this.mMyTouchEvt = new View.OnTouchListener() { // from class: com.szchoiceway.canbus.RiChan.RichanCan.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                int action = event.getAction();
                if (action == 0) {
                    RichanCan.this.mPosX = event.getX();
                    RichanCan.this.mPosY = event.getY();
                    return false;
                }
                if (action != 1) {
                    if (action != 2) {
                        return false;
                    }
                    RichanCan.this.mCurPosX = event.getX();
                    RichanCan.this.mCurPosY = event.getY();
                    return false;
                }
                RichanCan.this.mCurPosX = event.getX();
                RichanCan.this.mCurPosY = event.getY();
                Log.i(RichanCan.TAG, "mCarAirView mCurPosX = " + RichanCan.this.mCurPosX + ", mCurPosY = " + RichanCan.this.mCurPosY);
                if (RichanCan.this.mCurPosY - RichanCan.this.mPosY > 0.0f && Math.abs(RichanCan.this.mCurPosY - RichanCan.this.mPosY) > 250.0f) {
                    Log.i(RichanCan.TAG, "向下滑動");
                    if (!RichanCan.this.mIsCarAirShow) {
                        return false;
                    }
                    RichanCan.this.mHandler.removeMessages(4097);
                    RichanCan.this.mHandler.sendEmptyMessageDelayed(4097, 0L);
                    return false;
                }
                if (RichanCan.this.mCurPosY - RichanCan.this.mPosY < 0.0f && Math.abs(RichanCan.this.mCurPosY - RichanCan.this.mPosY) > 250.0f) {
                    Log.i(RichanCan.TAG, "向上滑动");
                    return false;
                }
                if (RichanCan.this.mCurPosX - RichanCan.this.mPosX > 0.0f && Math.abs(RichanCan.this.mCurPosX - RichanCan.this.mPosX) > 250.0f) {
                    Log.i(RichanCan.TAG, "向右滑动");
                    return false;
                }
                if (RichanCan.this.mCurPosX - RichanCan.this.mPosX >= 0.0f || Math.abs(RichanCan.this.mCurPosX - RichanCan.this.mPosX) <= 250.0f) {
                    return false;
                }
                Log.i(RichanCan.TAG, "向左滑动");
                return false;
            }
        };
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.RichanCan.3
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i2;
                int i3 = msg.what;
                if (i3 == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    if (messageObtainMessage.arg2 == 1) {
                        RichanCan.this.sendBuickCarKey(msg.arg1, (byte) 2);
                    } else {
                        RichanCan.this.sendBuickAirkey(msg.arg1, (byte) 2);
                    }
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                    return;
                }
                if (i3 == RichanCan.WHAT_HIDE_AIR_WND) {
                    Log.i(RichanCan.TAG, "Hide Air Wnd");
                    return;
                }
                if (i3 == 4096) {
                    if (RichanCan.this.mAirSupplierID != 1 && RichanCan.this.mAirSupplierID != 18 && RichanCan.this.mAirSupplierID != 12 && RichanCan.this.mAirSupplierID != 14) {
                        if (RichanCan.this.mCarType == 302) {
                            RichanCan.this.OnRefreshCanAirInfo();
                            return;
                        }
                        byte[] bArr = (byte[]) msg.obj;
                        if (bArr == null) {
                            return;
                        }
                        if (RichanCan.this.iRecAirDate0x55Length != bArr.length) {
                            RichanCan.this.iRecAirDate0x55Length = bArr.length;
                            RichanCan.this.mRecAirDataOld = new byte[bArr.length];
                        }
                        if (!Arrays.equals(bArr, RichanCan.this.mRecAirDataOld)) {
                            ArrayCopyUtil.arraycopy(bArr, 0, RichanCan.this.mRecAirDataOld, 0, RichanCan.this.mRecAirDataOld.length);
                        }
                        RichanCan.this.refreshCamryAirInfor(bArr);
                        return;
                    }
                    RichanCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i3 == 4097) {
                    Log.i(RichanCan.TAG, "WHAT_AUTO_EXIT");
                    RichanCan.this.hideCarAirWnd();
                    return;
                }
                if (i3 == RichanCan.WHAT_CAN_CAR_CONSOLE_EVT) {
                    RichanCan.this.OnStartActivity();
                    return;
                }
                if (i3 != 4152) {
                    switch (i3) {
                        case 4099:
                            RichanCan.this.showCarAirWnd();
                            break;
                        case 4100:
                            RichanCan.this.checkTopActivtyChange();
                            break;
                        case 4101:
                            if (RichanCan.this.mAirSupplierID != 12) {
                                if (RichanCan.this.mAirSupplierID == 14) {
                                    RichanCan.this.setCarLanguageRZC();
                                }
                            } else {
                                RichanCan.this.setCarLanguageXP();
                            }
                            break;
                        default:
                            switch (i3) {
                                case 4146:
                                    if (!RichanCan.this.mIsXFYCanBox) {
                                        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                        intent.putExtra(EventUtils.CAR_DOOR_DATA, RichanCan.mbyDoorData);
                                        RichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                        if (RichanCan.this.mAirSupplierID != 4 && RichanCan.this.mAirSupplierID != 12 && RichanCan.this.mAirSupplierID != 14) {
                                            RichanCan.this.sendQToCan((byte) 36, (byte) 0);
                                            RichanCan.this.sendQToCan((byte) 48, (byte) 0);
                                            RichanCan.this.sendQToCan((byte) 85, (byte) 0);
                                        }
                                        RichanCan.this.mHandler.removeMessages(4146);
                                        RichanCan.this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
                                    }
                                    break;
                                case RichanCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                                    try {
                                        if (RichanCan.mApp != null && RichanCan.mApp.getEvtService() != null && RichanCan.mApp.getEvtService().IsBackCarConneted()) {
                                            RichanCan.this.sendQToCan((byte) 41, (byte) 0);
                                            if ((RichanCan.this.mAirSupplierID == 4 || RichanCan.this.mAirSupplierID == 12 || RichanCan.this.mAirSupplierID == 14) && RichanCan.this.mCarType == 29) {
                                                RichanCan.this.sendQToCan((byte) -108, (byte) 0);
                                            }
                                        }
                                    } catch (RemoteException e) {
                                        e.printStackTrace();
                                    }
                                    if (RichanCan.this.mAirSupplierID != 4 && RichanCan.this.mAirSupplierID != 12 && RichanCan.this.mAirSupplierID != 14) {
                                        RichanCan.this.sendQToCan((byte) 104, (byte) 0);
                                        RichanCan.this.sendQToCan((byte) 106, (byte) 0);
                                    }
                                    RichanCan.this.mHandler.removeMessages(RichanCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                                    RichanCan.this.mHandler.sendEmptyMessageDelayed(RichanCan.WHAT_SEND_CAN_SYS_TIME_EVT, 20000L);
                                    if (RichanCan.this.mAirSupplierID != 1 && RichanCan.this.mAirSupplierID != 18 && RichanCan.this.mAirSupplierID != 12) {
                                        RichanCan.this.sendVWAirKey(7);
                                    }
                                    if (RichanCan.this.mAirSupplierID == 14 && (RichanCan.this.mCarType == 28 || RichanCan.this.mCarType == 29)) {
                                        i2 = 3;
                                        RichanCan.this.SendCmdLstToCanbus(new byte[]{-30, 2, 0, (byte) RichanCan.this.mProvider.getRecordInteger(SysProviderOpt.SET_LZ_ALPHA_CLIMATE_TYPE_KEY, 0)});
                                    } else {
                                        i2 = 3;
                                    }
                                    if (RichanCan.bFirstPowerOn) {
                                        boolean unused = RichanCan.bFirstPowerOn = false;
                                        byte[] bArr2 = new byte[i2];
                                        // fill-array-data instruction
                                        bArr2[0] = -127;
                                        bArr2[1] = 1;
                                        bArr2[2] = 1;
                                        RichanCan.this.SendCmdLstToCanbus(bArr2);
                                        if (RichanCan.this.mAirSupplierID == 4 || RichanCan.this.mAirSupplierID == 12 || RichanCan.this.mAirSupplierID == 14) {
                                            RichanCan.this.sendQToCan((byte) 33, (byte) 0);
                                            if (RichanCan.this.mAirSupplierID != 14) {
                                                RichanCan.this.sendQToCan((byte) 34, (byte) 0);
                                                RichanCan.this.sendQToCan((byte) 35, (byte) 0);
                                            }
                                            RichanCan.this.sendQToCan((byte) 40, (byte) 0);
                                            RichanCan.this.sendQToCan((byte) 48, (byte) 0);
                                            RichanCan.this.sendQToCan((byte) -108, (byte) 0);
                                            RichanCan.this.sendQToCan((byte) 80, (byte) 0);
                                            if (RichanCan.this.mAirSupplierID == 14) {
                                                RichanCan.this.sendQToCan((byte) 34, (byte) 3);
                                                RichanCan.this.sendQToCan((byte) 35, (byte) 3);
                                                RichanCan.this.SendCmdLstToCanbus(new byte[]{104, 1, 1});
                                                RichanCan.this.SendCmdLstToCanbus(new byte[]{106, 1, 1});
                                                RichanCan.this.SendCmdLstToCanbus(new byte[]{-18, 2, 89, 0});
                                            }
                                        } else {
                                            RichanCan.this.sendQToCan((byte) 33, (byte) 0);
                                            RichanCan.this.sendQToCan((byte) 36, (byte) 0);
                                            RichanCan.this.sendQToCan((byte) 85, (byte) 0);
                                            RichanCan.this.sendQToCan((byte) 48, (byte) 0);
                                            RichanCan.this.SendCmdLstToCanbus(new byte[]{104, 1, 1});
                                            RichanCan.this.SendCmdLstToCanbus(new byte[]{106, 1, 1});
                                            byte[] bArr3 = {-30, 1, 0};
                                            if (RichanCan.this.mLogoType == 187) {
                                                bArr3[2] = 4;
                                            } else if (RichanCan.this.mLogoType == 186) {
                                                bArr3[2] = 1;
                                            } else if (RichanCan.this.mCarType == 78 && RichanCan.this.mAirSupplierID == 18) {
                                                bArr3[2] = 11;
                                            } else if (RichanCan.this.mCarType == 79 && RichanCan.this.mAirSupplierID == 18) {
                                                bArr3[2] = 10;
                                            } else if (RichanCan.this.mLogoType == 29 && RichanCan.this.mCarYear == 2 && RichanCan.this.mAirSupplierID == 18) {
                                                bArr3[2] = 16;
                                            } else if (RichanCan.this.mLogoType == 28 && RichanCan.this.mCarYear == 2 && RichanCan.this.mAirSupplierID == 18) {
                                                bArr3[2] = 17;
                                            }
                                            RichanCan.this.SendCmdLstToCanbus(bArr3);
                                            if (RichanCan.this.mLogoType == 188 || RichanCan.this.mLogoType == 219) {
                                                if (RichanCan.this.mAirSupplierID == 1 || RichanCan.this.mAirSupplierID == 18) {
                                                    if (RichanCan.this.mCarType == 219 || RichanCan.this.mCarType == 188) {
                                                        if (RichanCan.this.mTudaCarType == 1) {
                                                            bArr3[2] = 10;
                                                        } else if (RichanCan.this.mTudaCarType == 2) {
                                                            bArr3[2] = 19;
                                                        } else if (RichanCan.this.mTudaCarType == 3) {
                                                            bArr3[2] = 18;
                                                        } else {
                                                            bArr3[2] = 11;
                                                        }
                                                    }
                                                    RichanCan.this.SendCmdLstToCanbus(bArr3);
                                                } else {
                                                    RichanCan.this.SendCmdLstToCanbus(new byte[]{-30, 2, 3, 0});
                                                }
                                            }
                                            if (Build.MODEL.equals("Full AOSP on Sofia") && RichanCan.this.mLogoType == 3210) {
                                                RichanCan.this.SendCmdLstToCanbus(new byte[]{-30, 2, 3, 0});
                                            }
                                            if (RichanCan.this.mAirSupplierID == 1 || RichanCan.this.mAirSupplierID == 18) {
                                                RichanCan.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                                                RichanCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                                                RichanCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 1, 3});
                                                RichanCan.this.SendCmdLstToCanbus(new byte[]{-116, 1, 3});
                                                RichanCan.this.SendCmdLstToCanbus(new byte[]{-115, 1, 3});
                                                RichanCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 115});
                                            }
                                            if (RichanCan.this.mAirSupplierID == 1 || RichanCan.this.mAirSupplierID == 18) {
                                                if (RichanCan.this.mCarType == 219 || RichanCan.this.mCarType == 188 || RichanCan.this.mCarType == 78) {
                                                    if (RichanCan.this.mTudaCarType == 0 || RichanCan.this.mCarType == 78) {
                                                        RichanCan.this.mCarAirState.bSmallAutoHide = true;
                                                        RichanCan.this.mCarAirState.bDualHide = true;
                                                        Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                                        intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, RichanCan.this.mCarAirState);
                                                        RichanCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    break;
                                case RichanCan.WHAT_SEND_CAN_BT_STATUS_EVT /* 4148 */:
                                    RichanCan.this.SendPhoneInfo();
                                    RichanCan.this.mHandler.removeMessages(RichanCan.WHAT_SEND_CAN_BT_STATUS_EVT);
                                    RichanCan.this.mHandler.sendEmptyMessageDelayed(RichanCan.WHAT_SEND_CAN_BT_STATUS_EVT, 2000L);
                                    break;
                                case RichanCan.WHAT_SEND_CAN_MAIL_VOL_EVT /* 4149 */:
                                    RichanCan.this.SendPhoneInfo();
                                    RichanCan.this.mHandler.removeMessages(RichanCan.WHAT_SEND_CAN_MAIL_VOL_EVT);
                                    RichanCan.this.mHandler.sendEmptyMessageDelayed(RichanCan.WHAT_SEND_CAN_MAIL_VOL_EVT, 2000L);
                                    break;
                                default:
                                    switch (i3) {
                                        case RichanCan.MSG_REFRESH_COMPASS /* 4167 */:
                                            double dDoubleValue = ((Double) msg.obj).doubleValue();
                                            byte[] bArr4 = {-48, 1, 1};
                                            if (dDoubleValue == 0.0d || dDoubleValue == 360.0d) {
                                                bArr4[2] = 1;
                                            } else if (dDoubleValue > 0.0d && dDoubleValue < 90.0d) {
                                                bArr4[2] = 8;
                                            } else if (dDoubleValue == 90.0d) {
                                                bArr4[2] = 7;
                                            } else if (dDoubleValue > 90.0d && dDoubleValue < 180.0d) {
                                                bArr4[2] = 6;
                                            } else if (dDoubleValue == 180.0d) {
                                                bArr4[2] = 5;
                                            } else if (dDoubleValue > 180.0d && dDoubleValue < 270.0d) {
                                                bArr4[2] = 4;
                                            } else if (dDoubleValue == 270.0d) {
                                                bArr4[2] = 3;
                                            } else if (dDoubleValue > 270.0d && dDoubleValue < 360.0d) {
                                                bArr4[2] = 2;
                                            }
                                            RichanCan.this.SendCmdLstToCanbus(bArr4);
                                            break;
                                        case 4168:
                                            if (RichanCan.this.mAnimCarDrawable != null && !RichanCan.this.mAnimCarDrawable.isRunning() && RichanCan.this.bAccAnimStatus) {
                                                RichanCan.this.bAccAnimStatus = false;
                                                RichanCan.this.mAnimCarDrawable.start();
                                                RichanCan richanCan = RichanCan.this;
                                                richanCan.setAirWindModeAnimStart(richanCan.iCarAirDuration);
                                                break;
                                            }
                                            break;
                                        case 4169:
                                            if (RichanCan.this.mAnimCarDrawable != null && RichanCan.this.mAnimCarDrawable.isRunning()) {
                                                RichanCan.this.mAnimCarDrawable.stop();
                                            }
                                            if (RichanCan.this.mCarAirState.bFunDirectLevel || RichanCan.this.mCarAirState.bFunDirectHead || RichanCan.this.mCarAirState.bFunDirectFoot) {
                                                if (RichanCan.this.mimgCarAirBlowAmin != null) {
                                                    RichanCan.this.mimgCarAirBlowAmin.setVisibility(0);
                                                }
                                                if (RichanCan.this.mAnimAirBlowDrawable != null && !RichanCan.this.mAnimAirBlowDrawable.isRunning()) {
                                                    RichanCan.this.mAnimAirBlowDrawable.start();
                                                }
                                            } else if (RichanCan.this.mimgCarAirBlowAmin != null) {
                                                RichanCan.this.mimgCarAirBlowAmin.setVisibility(8);
                                            }
                                            removeMessages(4170);
                                            sendEmptyMessageDelayed(4170, 3000L);
                                            break;
                                        case 4170:
                                            if (RichanCan.this.mAnimAirBlowDrawable != null && RichanCan.this.mAnimAirBlowDrawable.isRunning()) {
                                                RichanCan.this.mAnimAirBlowDrawable.stop();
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
                if (RichanCan.this.mCarType == 60 || RichanCan.this.mCarType == 76 || RichanCan.this.mCarType == 77) {
                    return;
                }
                if (RichanCan.this.mAirSupplierID != 4 && RichanCan.this.mAirSupplierID != 12) {
                    if (RichanCan.this.mAirSupplierID == 14) {
                        RichanCan.this.sendSysRTCTimerToCanRZC();
                        return;
                    } else {
                        RichanCan.this.sendSysRTCTimerToCan();
                        return;
                    }
                }
                RichanCan.this.sendXPSysRTCTimerToCan();
            }
        };
        this.bFunHeadOld = false;
        this.bFunLevelOld = false;
        this.bFunFootOld = false;
        CanApp canApp = (CanApp) this.mContext.getApplicationContext();
        mApp = canApp;
        this.mProvider = canApp.getProvider();
        this.mCarType = mApp.getCanCarType();
        this.mAirSupplierID = mApp.getAirSupplierID();
        this.mbTmpUnitC = this.mProvider.getRecordBoolean("Sys_Tmp_Unit_set", this.mbTmpUnitC);
        this.mCustomerType = mApp.getmCustomerType();
        this.mLogoType = mApp.getLogoType();
        this.mCarYear = mApp.getCarYear();
        this.mbTmpUnitC = this.mProvider.getRecordBoolean("Sys_Tmp_Unit_set", this.mbTmpUnitC);
        this.mChangeAirButtonOrder = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_CHANGE_AIR_BUTTON_ORDER_KEY, this.mChangeAirButtonOrder);
        this.mTudaCarType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_TUDA_CARTYPE_KEY, this.mTudaCarType);
        this.mUINumber = this.mProvider.getRecordInteger("Sys_UINumber", 0);
        if (this.mSystemTitleHeight == 160) {
            this.mRetractPos = 0;
        }
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 10;
        iArr[2] = 20;
        iArr[3] = 40;
        iArr[4] = 60;
        iArr[5] = 80;
        iArr[6] = 100;
        iArr[7] = 120;
        iArr[8] = 149;
        this.mSystemTitleHeight = mApp.getStatusBarHeight();
        this.mCarAirClickWithVoice = new CarAirClickWithVoice(this.mContext);
        CanbusRecDataService.setOnCanProcessCmd(this);
        startProcessCmdThread();
        registerReceiver();
        initCarAirWnd();
        int i2 = this.mAirSupplierID;
        if (i2 != 0 && (i = this.mCarType) != 302 && i != 302 && (i2 != 10 || (i != 29 && i != 28))) {
            this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        }
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_BT_STATUS_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4152, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4101, 1000L);
        this.mConfiguration = new Configuration(this.mContext.getResources().getConfiguration());
        if (this.mAirSupplierID == 5) {
            this.mIsXFYCanBox = true;
        } else {
            this.mIsXFYCanBox = false;
        }
        if (this.mCustomerType == 4) {
            GPSMonitors gPSMonitors = new GPSMonitors();
            this.mGPSMonitor = gPSMonitors;
            gPSMonitors.GPSMonitor(this.mContext);
        }
    }

    @Override // com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        unregisterReceiver();
        CarAirClickWithVoice carAirClickWithVoice = this.mCarAirClickWithVoice;
        if (carAirClickWithVoice != null) {
            carAirClickWithVoice.unregisterReceiver();
        }
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void setAccSleepStatus(int iStatus) {
        Log.i(TAG, "setAccSleepStatus = " + iStatus);
        if (iStatus == 1) {
            bFirstPowerOn = true;
            this.iOusideTempOld = 0;
            SendCmdLstToCanbus(new byte[]{-127, 1, 1});
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            return;
        }
        mbyDoorData = (byte) 0;
        SendCmdLstToCanbus(new byte[]{-120, 5, 0, 0, 0, 0, 0});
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
            byte[] bArr = this.mRecAirDataOld;
            if (bArr != null) {
                this.mHandler.sendMessage(this.mHandler.obtainMessage(4096, bArr));
            }
        }
    }

    private void initCarAirWnd() {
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
        this.wmCarAirParams.type = 2038;
        this.wmCarAirParams.format = 1;
        this.wmCarAirParams.flags = EventUtils.CARTYPE_MASERATI_LEVANTE;
        this.wmCarAirParams.gravity = 51;
        this.wmCarAirParams.x = 0;
        this.wmCarAirParams.width = this.mWidth;
        this.wmCarAirParams.height = this.mHeight;
        this.wmCarAirParams.y = this.mSystemTitleHeight;
        this.wmCarAirParams.windowAnimations = R.style.sec_down;
        int i = this.mCarType;
        if (i == 77 || i == 76) {
            if (!this.mIsXFYCanBox) {
                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_sonata_hi_cyt, null);
            } else {
                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_sonata_hi, null);
            }
        } else if (i == 60) {
            if (!this.mIsXFYCanBox) {
                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_sonata_low_cyt, null);
            } else {
                this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_sonata_low, null);
            }
        } else if (this.mLogoType == 186) {
            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_koleos_lo_lo_2, null);
        } else if (((i == 188 || i == 219) && this.mTudaCarType == 0) || i == 78) {
            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_tuda_low, null);
        } else {
            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_camry_low, null);
        }
        this.mCarAirView.setFocusable(true);
        this.mCarAirView.setFocusableInTouchMode(true);
        this.mCarAirView.requestFocus();
        this.mCarAirView.setOnKeyListener(new View.OnKeyListener() { // from class: com.szchoiceway.canbus.RiChan.RichanCan.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (keyCode != 4) {
                    return true;
                }
                RichanCan.this.mHandler.sendEmptyMessage(4097);
                return true;
            }
        });
        this.mCarAirView.setOnTouchListener(this.mMyTouchEvt);
        CarAirClickWithVoice carAirClickWithVoice = this.mCarAirClickWithVoice;
        if (carAirClickWithVoice != null) {
            carAirClickWithVoice.registerReceiver();
            this.mCarAirClickWithVoice.initCarAirKey(this.mCarAirView);
        }
        initQijunView();
    }

    private void initQijunView() {
        Log.i(TAG, "initQijunView start");
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnRWnd, R.id.btnRearLock, R.id.btnHuafen, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon};
        for (int i = 0; i < 12; i++) {
            ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(iArr[i]);
            if (imageButton != null) {
                setImageButtonColor(imageButton, ContextCompat.getColor(this.mContext, this.mNightMode ? R.color.color_airBtn_normal_night : R.color.color_airBtn_normal));
            }
        }
        int[] iArr2 = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnRearLock, R.id.btnHuafen, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon};
        int[] iArr3 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub};
        for (int i2 = 0; i2 < 14; i2++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById != null) {
                int i3 = this.mAirSupplierID;
                if (i3 != 1 && i3 != 18 && i3 != 12 && i3 != 14) {
                    viewFindViewById.setOnClickListener(this.mVWClickEvt);
                } else if (this.mCarType == 302) {
                    viewFindViewById.setOnClickListener(this.mVWClickEvt);
                } else if (i3 == 12) {
                    viewFindViewById.setOnClickListener(this.mXPClickEvt);
                } else if (i3 == 14) {
                    viewFindViewById.setOnClickListener(this.mRZCClickEvt);
                } else {
                    Log.i(TAG, "mBnrRichanEvt 0");
                    viewFindViewById.setOnClickListener(this.mBnrRichanEvt);
                }
            }
        }
        for (int i4 = 0; i4 < 6; i4++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr3[i4]);
            if (viewFindViewById2 != null) {
                setImageButtonColor((ImageButton) viewFindViewById2, ContextCompat.getColor(this.mContext, this.mNightMode ? R.color.color_airtext_normal_night : R.color.color_airtext_normal));
                int i5 = this.mAirSupplierID;
                if (i5 != 1 && i5 != 18 && i5 != 12 && i5 != 14) {
                    viewFindViewById2.setOnClickListener(this.mVWClickEvt);
                } else if (i5 == 12) {
                    viewFindViewById2.setOnClickListener(this.mXPClickEvt);
                } else if (i5 == 14) {
                    viewFindViewById2.setOnClickListener(this.mRZCClickEvt);
                } else {
                    viewFindViewById2.setOnClickListener(this.mBnrRichanEvt);
                    Log.i(TAG, "mBnrRichanEvt 1");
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
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
        Log.i(TAG, "initQijunView end");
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

    class BnrRichanClickEvent implements View.OnClickListener, View.OnTouchListener {
        BnrRichanClickEvent() {
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0041  */
        /* JADX WARN: Code duplicated, block: B:49:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:55:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:58:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:60:0x0100  */
        /* JADX WARN: Code duplicated, block: B:62:0x010b  */
        /* JADX WARN: Code duplicated, block: B:64:0x0112  */
        /* JADX WARN: Code duplicated, block: B:65:0x011b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:66:0x011d  */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            int i = 4;
            int i2 = 5;
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    i = 10;
                    if (event.getAction() == 0) {
                        RichanCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            RichanCan.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage = RichanCan.this.mHandler.obtainMessage();
                            messageObtainMessage.what = 508;
                            messageObtainMessage.arg1 = i;
                            messageObtainMessage.arg2 = 2;
                            RichanCan.this.mHandler.sendMessageDelayed(messageObtainMessage, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        RichanCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            RichanCan.this.sendBuickAirkey(i, (byte) 0);
                        }
                        if (i == 9) {
                            RichanCan.this.setRotateAnimStart(R.id.btnFanSub);
                        } else if (i == 10) {
                            RichanCan.this.setRotateAnimStart(R.id.btnFanAdd);
                        }
                    }
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    i = 9;
                    if (event.getAction() == 0) {
                        RichanCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            RichanCan.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage2 = RichanCan.this.mHandler.obtainMessage();
                            messageObtainMessage2.what = 508;
                            messageObtainMessage2.arg1 = i;
                            messageObtainMessage2.arg2 = 2;
                            RichanCan.this.mHandler.sendMessageDelayed(messageObtainMessage2, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        RichanCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            RichanCan.this.sendBuickAirkey(i, (byte) 0);
                        }
                        if (i == 9) {
                            RichanCan.this.setRotateAnimStart(R.id.btnFanSub);
                        } else if (i == 10) {
                            RichanCan.this.setRotateAnimStart(R.id.btnFanAdd);
                        }
                    }
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (!RichanCan.this.bYouTaiCar || (RichanCan.this.mCarType != 219 && RichanCan.this.mCarType != 188 && RichanCan.this.mCarType != 78 && RichanCan.this.mCarType != 79)) {
                        i2 = 3;
                    }
                    i = i2;
                    if (event.getAction() == 0) {
                        RichanCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            RichanCan.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage3 = RichanCan.this.mHandler.obtainMessage();
                            messageObtainMessage3.what = 508;
                            messageObtainMessage3.arg1 = i;
                            messageObtainMessage3.arg2 = 2;
                            RichanCan.this.mHandler.sendMessageDelayed(messageObtainMessage3, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        RichanCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            RichanCan.this.sendBuickAirkey(i, (byte) 0);
                        }
                        if (i == 9) {
                            RichanCan.this.setRotateAnimStart(R.id.btnFanSub);
                        } else if (i == 10) {
                            RichanCan.this.setRotateAnimStart(R.id.btnFanAdd);
                        }
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if (!RichanCan.this.bYouTaiCar || (RichanCan.this.mCarType != 219 && RichanCan.this.mCarType != 188 && RichanCan.this.mCarType != 78 && RichanCan.this.mCarType != 79)) {
                        i = 2;
                    }
                    if (event.getAction() == 0) {
                        RichanCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            RichanCan.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage4 = RichanCan.this.mHandler.obtainMessage();
                            messageObtainMessage4.what = 508;
                            messageObtainMessage4.arg1 = i;
                            messageObtainMessage4.arg2 = 2;
                            RichanCan.this.mHandler.sendMessageDelayed(messageObtainMessage4, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        RichanCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            RichanCan.this.sendBuickAirkey(i, (byte) 0);
                        }
                        if (i == 9) {
                            RichanCan.this.setRotateAnimStart(R.id.btnFanSub);
                        } else if (i == 10) {
                            RichanCan.this.setRotateAnimStart(R.id.btnFanAdd);
                        }
                    }
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (RichanCan.this.bYouTaiCar && (RichanCan.this.mCarType == 219 || RichanCan.this.mCarType == 188 || RichanCan.this.mCarType == 78 || RichanCan.this.mCarType == 79)) {
                        i2 = 3;
                    }
                    i = i2;
                    if (event.getAction() == 0) {
                        RichanCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            RichanCan.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage5 = RichanCan.this.mHandler.obtainMessage();
                            messageObtainMessage5.what = 508;
                            messageObtainMessage5.arg1 = i;
                            messageObtainMessage5.arg2 = 2;
                            RichanCan.this.mHandler.sendMessageDelayed(messageObtainMessage5, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        RichanCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            RichanCan.this.sendBuickAirkey(i, (byte) 0);
                        }
                        if (i == 9) {
                            RichanCan.this.setRotateAnimStart(R.id.btnFanSub);
                        } else if (i == 10) {
                            RichanCan.this.setRotateAnimStart(R.id.btnFanAdd);
                        }
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (RichanCan.this.bYouTaiCar && (RichanCan.this.mCarType == 219 || RichanCan.this.mCarType == 188 || RichanCan.this.mCarType == 78 || RichanCan.this.mCarType == 79)) {
                        i = 2;
                    }
                    if (event.getAction() == 0) {
                        RichanCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            RichanCan.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage6 = RichanCan.this.mHandler.obtainMessage();
                            messageObtainMessage6.what = 508;
                            messageObtainMessage6.arg1 = i;
                            messageObtainMessage6.arg2 = 2;
                            RichanCan.this.mHandler.sendMessageDelayed(messageObtainMessage6, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        RichanCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            RichanCan.this.sendBuickAirkey(i, (byte) 0);
                        }
                        if (i == 9) {
                            RichanCan.this.setRotateAnimStart(R.id.btnFanSub);
                        } else if (i == 10) {
                            RichanCan.this.setRotateAnimStart(R.id.btnFanAdd);
                        }
                    }
                    break;
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(RichanCan.TAG, "onClick == " + v.getId());
            int i = 4;
            int i2 = 5;
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    RichanCan.this.sendBuickAirkey(23, (byte) 1);
                    RichanCan.this.sendBuickAirkey(23, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    RichanCan.this.sendBuickAirkey(21, (byte) 1);
                    RichanCan.this.sendBuickAirkey(21, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    if (RichanCan.this.mLogoType == 187 || RichanCan.this.mCarType == 219 || RichanCan.this.mCarType == 188) {
                        if (RichanCan.this.mCarType != 219 && RichanCan.this.mCarType != 188) {
                            if (RichanCan.this.mCarAirState.bOutCircleOn) {
                                RichanCan.this.sendBuickAirkey(35, (byte) 1);
                                RichanCan.this.sendBuickAirkey(35, (byte) 0);
                            } else {
                                RichanCan.this.sendBuickAirkey(34, (byte) 1);
                                RichanCan.this.sendBuickAirkey(34, (byte) 0);
                            }
                        } else {
                            RichanCan.this.sendBuickAirkey(25, (byte) 1);
                            RichanCan.this.sendBuickAirkey(25, (byte) 0);
                        }
                    } else {
                        RichanCan.this.sendBuickAirkey(25, (byte) 1);
                        RichanCan.this.sendBuickAirkey(25, (byte) 0);
                    }
                    break;
                case R.id.btnDual /* -1609954843 */:
                    RichanCan.this.sendBuickAirkey(16, (byte) 1);
                    RichanCan.this.sendBuickAirkey(16, (byte) 0);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    RichanCan.this.sendBuickAirkey(18, (byte) 1);
                    RichanCan.this.sendBuickAirkey(18, (byte) 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    RichanCan.this.sendBuickAirkey(19, (byte) 1);
                    RichanCan.this.sendBuickAirkey(19, (byte) 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    RichanCan.this.sendBuickAirkey(10, (byte) 1);
                    RichanCan.this.sendBuickAirkey(10, (byte) 0);
                    RichanCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    RichanCan.this.sendBuickAirkey(8, (byte) 1);
                    RichanCan.this.sendBuickAirkey(8, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    RichanCan.this.sendBuickAirkey(7, (byte) 1);
                    RichanCan.this.sendBuickAirkey(7, (byte) 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    RichanCan.this.sendBuickAirkey(9, (byte) 1);
                    RichanCan.this.sendBuickAirkey(9, (byte) 0);
                    RichanCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (!RichanCan.this.bYouTaiCar || (RichanCan.this.mCarType != 219 && RichanCan.this.mCarType != 188 && RichanCan.this.mCarType != 78 && RichanCan.this.mCarType != 79)) {
                        i2 = 3;
                    }
                    RichanCan.this.sendBuickAirkey(i2, (byte) 1);
                    RichanCan.this.sendBuickAirkey(i2, (byte) 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if (!RichanCan.this.bYouTaiCar || (RichanCan.this.mCarType != 219 && RichanCan.this.mCarType != 188 && RichanCan.this.mCarType != 78 && RichanCan.this.mCarType != 79)) {
                        i = 2;
                    }
                    RichanCan.this.sendBuickAirkey(i, (byte) 1);
                    RichanCan.this.sendBuickAirkey(i, (byte) 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                case R.id.chkManIcon /* -1609954200 */:
                    RichanCan.this.sendBuickAirkey(36, (byte) 1);
                    RichanCan.this.sendBuickAirkey(36, (byte) 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    RichanCan.this.sendBuickAirkey(1, (byte) 1);
                    RichanCan.this.sendBuickAirkey(1, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    RichanCan.this.sendBuickAirkey(20, (byte) 1);
                    RichanCan.this.sendBuickAirkey(20, (byte) 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (RichanCan.this.bYouTaiCar && (RichanCan.this.mCarType == 219 || RichanCan.this.mCarType == 188 || RichanCan.this.mCarType == 78 || RichanCan.this.mCarType == 79)) {
                        i2 = 3;
                    }
                    RichanCan.this.sendBuickAirkey(i2, (byte) 1);
                    RichanCan.this.sendBuickAirkey(i2, (byte) 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (RichanCan.this.bYouTaiCar && (RichanCan.this.mCarType == 219 || RichanCan.this.mCarType == 188 || RichanCan.this.mCarType == 78 || RichanCan.this.mCarType == 79)) {
                        i = 2;
                    }
                    RichanCan.this.sendBuickAirkey(i, (byte) 1);
                    RichanCan.this.sendBuickAirkey(i, (byte) 0);
                    break;
                case R.id.chkLeftSeatHot /* -1609954204 */:
                    CheckBox checkBox = (CheckBox) v;
                    checkBox.setChecked(!checkBox.isChecked());
                    RichanCan.this.sendBuickAirkey(11, (byte) 1);
                    RichanCan.this.sendBuickAirkey(11, (byte) 0);
                    break;
                case R.id.chkRightSeatHot /* -1609954163 */:
                    CheckBox checkBox2 = (CheckBox) v;
                    checkBox2.setChecked(!checkBox2.isChecked());
                    RichanCan.this.sendBuickAirkey(13, (byte) 1);
                    RichanCan.this.sendBuickAirkey(13, (byte) 0);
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
                if (RichanCan.this.mBtnDelLongClick != null) {
                    return RichanCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                }
                return false;
            }
            if (RichanCan.this.mBtnDelLongClick != null) {
                RichanCan.this.mBtnDelLongClick.exitThread();
                RichanCan.this.mBtnDelLongClick = null;
            }
            RichanCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
            RichanCan.this.mBtnDelLongClick.setView(v, this, this);
            RichanCan.this.mBtnDelLongClick.start();
            RichanCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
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
                    RichanCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    RichanCan.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    RichanCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    RichanCan.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    RichanCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    if (RichanCan.this.mCarType == 76 || RichanCan.this.mCarType == 60 || RichanCan.this.mCarType == 77) {
                        if (!RichanCan.this.mIsXFYCanBox) {
                            RichanCan.this.sendVWAirKey(3);
                        } else {
                            RichanCan.this.sendVWAirKey(17);
                        }
                    } else {
                        RichanCan.this.sendVWAirKey(17);
                    }
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    if (RichanCan.this.mIsXFYCanBox) {
                        RichanCan.this.sendVWAirKey(38);
                    } else {
                        RichanCan.this.sendVWAirKey(3);
                    }
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    if (RichanCan.this.mChangeAirButtonOrder) {
                        RichanCan.this.sendVWAirKey(21);
                    } else {
                        RichanCan.this.sendVWAirKey(20);
                    }
                    RichanCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    if (RichanCan.this.mCarType == 76 || RichanCan.this.mCarType == 60 || RichanCan.this.mCarType == 77) {
                        if (!RichanCan.this.mIsXFYCanBox) {
                            RichanCan.this.sendVWAirKey(31);
                        } else {
                            RichanCan.this.sendVWAirKey(17);
                        }
                    } else {
                        RichanCan.this.sendVWAirKey(17);
                    }
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    if (RichanCan.this.mCarType == 76 || RichanCan.this.mCarType == 60 || RichanCan.this.mCarType == 77) {
                        if (!RichanCan.this.mIsXFYCanBox) {
                            RichanCan.this.sendVWAirKey(29);
                        } else {
                            RichanCan.this.sendVWAirKey(17);
                        }
                    } else {
                        RichanCan.this.sendVWAirKey(17);
                    }
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    if (RichanCan.this.mChangeAirButtonOrder) {
                        RichanCan.this.sendVWAirKey(20);
                    } else {
                        RichanCan.this.sendVWAirKey(21);
                    }
                    RichanCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (RichanCan.this.mChangeAirButtonOrder) {
                        RichanCan.this.sendVWAirKey(10);
                    } else {
                        RichanCan.this.sendVWAirKey(9);
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if (RichanCan.this.mChangeAirButtonOrder) {
                        RichanCan.this.sendVWAirKey(9);
                    } else {
                        RichanCan.this.sendVWAirKey(10);
                    }
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    RichanCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    RichanCan.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    RichanCan.this.sendVWAirKey(4);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (RichanCan.this.mChangeAirButtonOrder) {
                        RichanCan.this.sendVWAirKey(12);
                    } else {
                        RichanCan.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (RichanCan.this.mChangeAirButtonOrder) {
                        RichanCan.this.sendVWAirKey(11);
                    } else {
                        RichanCan.this.sendVWAirKey(12);
                    }
                    break;
                case R.id.chkLeftSeatHot /* -1609954204 */:
                    RichanCan.this.sendVWAirKey(13);
                    break;
                case R.id.chkRightSeatHot /* -1609954163 */:
                    RichanCan.this.sendVWAirKey(14);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    RichanCan.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    RichanCan.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    RichanCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    RichanCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    RichanCan.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    RichanCan.this.sendVWAirKey(12);
                    break;
            }
            return false;
        }
    }

    class XPClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        XPClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() != 0) {
                if (RichanCan.this.mBtnDelLongClick != null) {
                    return RichanCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                }
                return false;
            }
            if (RichanCan.this.mBtnDelLongClick != null) {
                RichanCan.this.mBtnDelLongClick.exitThread();
                RichanCan.this.mBtnDelLongClick = null;
            }
            RichanCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
            RichanCan.this.mBtnDelLongClick.setView(v, this, this);
            RichanCan.this.mBtnDelLongClick.start();
            RichanCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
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
                    RichanCan.this.sendXPAirkey(17, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(17, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    RichanCan.this.sendXPAirkey(20, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(20, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    RichanCan.this.sendXPAirkey(19, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(19, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    RichanCan.this.sendXPAirkey(23, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(23, (byte) 0);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    RichanCan.this.sendXPAirkey(27, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(27, (byte) 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    RichanCan.this.sendXPAirkey(21, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(21, (byte) 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    RichanCan.this.sendXPAirkey(29, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(29, (byte) 0);
                    RichanCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    RichanCan.this.sendXPAirkey(26, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(26, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    RichanCan.this.sendXPAirkey(24, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(24, (byte) 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    RichanCan.this.sendXPAirkey(28, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(28, (byte) 0);
                    RichanCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    RichanCan.this.sendXPAirkey(31, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(31, (byte) 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    RichanCan.this.sendXPAirkey(30, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(30, (byte) 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    RichanCan.this.sendXPAirkey(25, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(25, (byte) 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    RichanCan.this.sendXPAirkey(16, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(16, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    RichanCan.this.sendXPAirkey(22, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(22, (byte) 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    RichanCan.this.sendXPAirkey(33, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(33, (byte) 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    RichanCan.this.sendXPAirkey(32, (byte) 1);
                    SystemClock.sleep(50L);
                    RichanCan.this.sendXPAirkey(32, (byte) 0);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    RichanCan.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    RichanCan.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    RichanCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    RichanCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    RichanCan.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    RichanCan.this.sendVWAirKey(12);
                    break;
            }
            return false;
        }
    }

    class RZCClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        RZCClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() != 0) {
                if (RichanCan.this.mBtnDelLongClick != null) {
                    return RichanCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                }
                return false;
            }
            if (RichanCan.this.mBtnDelLongClick != null) {
                RichanCan.this.mBtnDelLongClick.exitThread();
                RichanCan.this.mBtnDelLongClick = null;
            }
            RichanCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
            RichanCan.this.mBtnDelLongClick.setView(v, this, this);
            RichanCan.this.mBtnDelLongClick.start();
            RichanCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    RichanCan.this.sendRZCAirkey(2, 0, 0, 0, 0, 0);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    RichanCan.this.sendRZCAirkey(1, 0, 0, 0, 0, 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    RichanCan.this.sendRZCAirkey(32, 0, 0, 0, 0, 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    if (RichanCan.this.mCarAirState.bOutCircleOn) {
                        RichanCan.this.sendRZCAirkey(8, 0, 0, 0, 0, 0);
                    } else {
                        RichanCan.this.sendRZCAirkey(4, 0, 0, 0, 0, 0);
                    }
                    break;
                case R.id.btnDual /* -1609954843 */:
                    RichanCan.this.sendRZCAirkey(0, 8, 0, 0, 0, 0);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    RichanCan.this.sendRZCAirkey(0, 0, 1, 0, 0, 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    RichanCan.this.sendRZCAirkey(16, 0, 0, 0, 0, 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    RichanCan.this.sendRZCAirkey(0, 2, 0, 0, 0, 0);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    RichanCan.this.sendRZCAirkey(0, 0, 8, 0, 0, 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    RichanCan.this.sendRZCAirkey(0, 0, 2, 0, 0, 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    RichanCan.this.sendRZCAirkey(0, 1, 0, 0, 0, 0);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    RichanCan.this.sendRZCAirkey(0, 0, 0, 2, 0, 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    RichanCan.this.sendRZCAirkey(0, 0, 0, 1, 0, 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    RichanCan.this.sendRZCAirkey(64, 0, 0, 0, 0, 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    RichanCan.this.sendRZCAirkey(128, 0, 0, 0, 0, 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    RichanCan.this.sendRZCAirkey(0, 4, 0, 0, 0, 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    RichanCan.this.sendRZCAirkey(0, 0, 0, 0, 2, 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    RichanCan.this.sendRZCAirkey(0, 0, 0, 0, 1, 0);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    RichanCan.this.sendRZCAirkey(0, 2, 0, 0, 0, 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    RichanCan.this.sendRZCAirkey(0, 1, 0, 0, 0, 0);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    RichanCan.this.sendRZCAirkey(0, 0, 0, 2, 0, 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    RichanCan.this.sendRZCAirkey(0, 0, 0, 1, 0, 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    RichanCan.this.sendRZCAirkey(0, 0, 0, 0, 2, 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    RichanCan.this.sendRZCAirkey(0, 0, 0, 0, 1, 0);
                    break;
            }
            return false;
        }
    }

    public void sendRZCAirkey(int key0, int key1, int key2, int key3, int key4, int key5) {
        SendCmdLstToCanbus(new byte[]{-31, 6, (byte) key0, (byte) key1, (byte) key2, (byte) key3, (byte) key4, (byte) key5});
        SystemClock.sleep(50L);
        SendCmdLstToCanbus(new byte[]{-31, 6, 0, 0, 0, 0, 0, 0});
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
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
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
            mApp.setOutputData(bArr2);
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
            mApp.setOutputData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendXPAirkey(int key, byte keyState) {
        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, (byte) (key & 255), keyState});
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
            CanApp canApp = mApp;
            if (canApp != null && canApp.getEvtService() != null) {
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
                mApp.setOutputData(bArr);
            }
            Log.i("SendCmdLstToCanbus ", "" + EventUtils.bytesToHexString(bArr2));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendCmdLstToAirCanbus(byte[] czData) {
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
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendAvmMode(int iAvmMode) {
        if (this.mAirSupplierID == 14) {
            SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_WAKE_UP, 1, 1});
        } else {
            byte[] bArr = {-58, 2, 2, 1};
            bArr[3] = (byte) iAvmMode;
            SendCmdLstToCanbus(bArr);
        }
        Log.i(TAG, "SendAvmMode == " + iAvmMode);
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {-58, 4, 1, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[3] = (byte) calendar.get(11);
        } else {
            bArr[3] = (byte) calendar.get(10);
        }
        bArr[4] = (byte) calendar.get(12);
        Log.i(TAG, "sendSysRTCTimerToCan: " + calendar.get(9) + " | " + DateFormat.is24HourFormat(this.mContext));
        if (calendar.get(9) == 0) {
            bArr[5] = (byte) (bArr[5] | 0);
        } else {
            bArr[5] = (byte) (bArr[5] | 128);
        }
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[5] = (byte) (bArr[5] | 0);
        } else {
            bArr[5] = (byte) (bArr[5] | 64);
        }
        SendCmdLstToCanbus(bArr);
    }

    public void sendXPSysRTCTimerToCan() {
        byte[] bArr = {-58, 4, 1, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[3] = (byte) calendar.get(11);
        } else {
            bArr[3] = (byte) calendar.get(10);
        }
        bArr[4] = (byte) calendar.get(12);
        Log.i(TAG, "sendXPSysRTCTimerToCan: " + calendar.get(9) + " | " + DateFormat.is24HourFormat(this.mContext));
        if (calendar.get(9) == 0) {
            bArr[5] = (byte) (bArr[5] | 0);
        } else {
            bArr[5] = (byte) (bArr[5] | 128);
        }
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[5] = (byte) (bArr[5] | 0);
        } else {
            bArr[5] = (byte) (bArr[5] | 64);
        }
        SendCmdLstToCanbus(bArr);
    }

    public void sendSysRTCTimerToCanRZC() {
        byte[] bArr = {EventUtils.MCU_KEY_RAIDO_BND, 4, 1, 0, 1, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[3] = (byte) calendar.get(11);
        bArr[2] = (byte) calendar.get(12);
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[4] = 1;
        } else {
            bArr[4] = 0;
        }
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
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
        if (this.mAirSupplierID == 14) {
            return;
        }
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

    private void updateCarAirWnd() {
        View view;
        if (this.mIsCarAirShow) {
            if (this.mBTConnectState >= 4) {
                try {
                    mApp.getEvtService().getValidMode();
                } catch (Exception unused) {
                }
            }
            this.wmCarAirParams.y = this.mSystemTitleHeight;
            this.wmCarAirParams.windowAnimations = R.style.sec_up;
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
        this.mHandler.sendEmptyMessageDelayed(4100, 400L);
    }

    public void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        intentFilter.addAction(EventUtils.MCU_MSG_MUTE_STATE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.MCU_CAR_CANBUS_AIR_INFO);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    void sendVWAirKey(int key) {
        Log.i(TAG, "send AirKey key: " + key);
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

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                RichanCan.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                try {
                    if (RichanCan.mApp == null || RichanCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode = RichanCan.mApp.getEvtService().getValidMode();
                    if (validMode == 11 || validMode == 10) {
                        int validCurTrack = RichanCan.mApp.getEvtService().getValidCurTrack() + 1;
                        int validTotTrack = RichanCan.mApp.getEvtService().getValidTotTrack();
                        int secFromPosition = RichanCan.this.getSecFromPosition(RichanCan.mApp.getEvtService().getValidCurTime());
                        int minFromPosition = RichanCan.this.getMinFromPosition(RichanCan.mApp.getEvtService().getValidCurTime());
                        byte[] bArr = {-64, 8, 8, 19, 0, 0, 0, 0, 0, 0};
                        if (RichanCan.this.mAirSupplierID == 4 || RichanCan.this.mAirSupplierID == 12 || RichanCan.this.mAirSupplierID == 14) {
                            bArr[3] = -1;
                        }
                        bArr[4] = (byte) (validCurTrack & 255);
                        bArr[5] = (byte) ((validCurTrack >> 8) & 255);
                        bArr[6] = (byte) (validTotTrack & 255);
                        bArr[7] = (byte) ((validTotTrack >> 8) & 255);
                        bArr[8] = (byte) minFromPosition;
                        bArr[9] = (byte) secFromPosition;
                        RichanCan.this.SendCmdLstToCanbus(bArr);
                        if (RichanCan.this.mAirSupplierID == 4 || RichanCan.this.mAirSupplierID == 12 || RichanCan.this.mAirSupplierID == 14) {
                            String validModeTitleAllInfor = RichanCan.mApp.getEvtService().getValidModeTitleAllInfor();
                            if (validMode == 7) {
                                validModeTitleAllInfor = "BTMusic";
                            }
                            String str = EnvironmentCompat.MEDIA_UNKNOWN;
                            if (validModeTitleAllInfor == null) {
                                validModeTitleAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                            }
                            RichanCan.this.strTitleInfoOld = validModeTitleAllInfor;
                            if (validModeTitleAllInfor.length() > 0 && validModeTitleAllInfor.length() <= 14) {
                                validModeTitleAllInfor.length();
                            } else if (validModeTitleAllInfor.length() > 14) {
                                validModeTitleAllInfor = validModeTitleAllInfor.substring(0, 12) + "..";
                                validModeTitleAllInfor.length();
                            } else {
                                validModeTitleAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                            }
                            int length = RichanCan.stringToUnicode0(validModeTitleAllInfor).length;
                            byte[] bArr2 = new byte[length + 3];
                            bArr2[0] = 112;
                            bArr2[1] = (byte) (length + 1);
                            bArr2[2] = 17;
                            ArrayCopyUtil.arraycopy(RichanCan.stringToUnicode0(validModeTitleAllInfor), 0, bArr2, 3, length);
                            RichanCan.this.SendCmdLstToCanbus(bArr2);
                            String validModeAblumAllInfor = RichanCan.mApp.getEvtService().getValidModeAblumAllInfor();
                            if (validModeAblumAllInfor == null) {
                                validModeAblumAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                            }
                            RichanCan.this.strAblumInfoOld = validModeAblumAllInfor;
                            if (validModeAblumAllInfor.length() > 0 && validModeAblumAllInfor.length() <= 14) {
                                str = validModeAblumAllInfor;
                            } else if (validModeAblumAllInfor.length() > 14) {
                                str = validModeAblumAllInfor.substring(0, 12) + "..";
                            }
                            int length2 = RichanCan.stringToUnicode0(str).length;
                            byte[] bArr3 = new byte[length2 + 3];
                            bArr3[0] = 113;
                            bArr3[1] = (byte) (length2 + 1);
                            bArr3[2] = 17;
                            ArrayCopyUtil.arraycopy(RichanCan.stringToUnicode0(str), 0, bArr3, 3, length2);
                            RichanCan.this.SendCmdLstToCanbus(bArr3);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                RichanCan.this.SendVolInfo();
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (RichanCan.mApp == null || RichanCan.mApp.getEvtService() == null) {
                        return;
                    }
                    RichanCan.this.miValidMode = RichanCan.mApp.getEvtService().getValidMode();
                    Log.i(RichanCan.TAG, "****iValidMode**** == " + RichanCan.this.miValidMode);
                    RichanCan richanCan = RichanCan.this;
                    richanCan.SendModeInfo(richanCan.miValidMode);
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra != null) {
                    Log.i(RichanCan.TAG, "onReceive :" + EventUtils.bytesToHexString(byteArrayExtra));
                    RichanCan.this.mHandler.sendMessage(RichanCan.this.mHandler.obtainMessage(4096, byteArrayExtra));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                RichanCan.this.mHandler.removeMessages(4097);
                RichanCan.this.mHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(RichanCan.TAG, "onReceive WHAT_SHOW_WND");
                RichanCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                RichanCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                RichanCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                RichanCan.this.mHandler.sendEmptyMessage(4102);
                if (RichanCan.this.mBTConnectOldState != RichanCan.this.mBTConnectState) {
                    RichanCan richanCan2 = RichanCan.this;
                    richanCan2.mBTConnectOldState = richanCan2.mBTConnectState;
                    if (RichanCan.this.mBTConnectState == 3) {
                        try {
                            if (RichanCan.mApp == null || RichanCan.mApp.getEvtService() == null) {
                                return;
                            }
                            RichanCan.this.miValidMode = RichanCan.mApp.getEvtService().getValidMode();
                            Log.i(RichanCan.TAG, "****mBTConnectState**** == " + RichanCan.this.mBTConnectState);
                            Log.i(RichanCan.TAG, "****miValidMode**** == " + RichanCan.this.miValidMode);
                            RichanCan richanCan3 = RichanCan.this;
                            richanCan3.SendModeInfo(richanCan3.miValidMode);
                            return;
                        } catch (RemoteException e3) {
                            e3.printStackTrace();
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.ACTION_ACC_SLEEP_STATUS_EVT)) {
                int intExtra = intent.getIntExtra("ACC_Status", 0);
                Log.i(RichanCan.TAG, "iAccSleepStatus = " + intExtra);
                if (intExtra == 1) {
                    boolean unused = RichanCan.bFirstPowerOn = true;
                    RichanCan.this.iOusideTempOld = 0;
                    RichanCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    RichanCan.this.mHandler.removeMessages(RichanCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                    RichanCan.this.mHandler.sendEmptyMessageDelayed(RichanCan.WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
                    return;
                }
                RichanCan.mbyDoorData = (byte) 0;
                RichanCan.this.SendCmdLstToCanbus(new byte[]{-120, 5, 0, 0, 0, 0, 0});
                return;
            }
            if (action.equals("android.intent.action.TIME_TICK")) {
                Log.i(RichanCan.TAG, "onReceive Intent.ACTION_TIME_TICK");
                RichanCan.this.mHandler.sendEmptyMessage(4152);
                return;
            }
            if (action.equals("android.intent.action.TIME_SET")) {
                Log.i(RichanCan.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
                RichanCan.this.mHandler.sendEmptyMessage(4152);
                return;
            }
            if (action.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                String stringExtra = intent.getStringExtra(EventUtils.SYSTEM_DIALOG_REASON_KEY);
                if (EventUtils.SYSTEM_DIALOG_REASON_HOME_KEY.equals(stringExtra) || EventUtils.SYSTEM_DIALOG_REASON_RECENT_APPS.equals(stringExtra)) {
                    Log.i(RichanCan.TAG, EventUtils.SYSTEM_DIALOG_REASON_HOME_KEY);
                    if (RichanCan.this.mIsCarAirShow) {
                        RichanCan.this.mHandler.removeMessages(4097);
                        RichanCan.this.mHandler.sendEmptyMessageDelayed(4097, 0L);
                    }
                }
            }
        }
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

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.RichanCan.4
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    RichanCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.RichanCan.4.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                RichanCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(RichanCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -108) {
                                if (RichanCan.this.mAirSupplierID == 4 || RichanCan.this.mAirSupplierID == 12 || RichanCan.this.mAirSupplierID == 14) {
                                    OnHandleCanAutoParkingInfoCmd(bydata);
                                    return;
                                }
                                return;
                            }
                            if (b == -107) {
                                if (RichanCan.this.mAirSupplierID == 4 || RichanCan.this.mAirSupplierID == 12) {
                                    OnHandleCanXPGlonassCmd(bydata);
                                    return;
                                }
                                return;
                            }
                            if (b == -48) {
                                if (RichanCan.this.mAirSupplierID == 4 || RichanCan.this.mAirSupplierID == 12) {
                                    OnHandleCanXPConsoleCmd(bydata);
                                    return;
                                }
                                return;
                            }
                            if (b == 3) {
                                OnHandleCanRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 80) {
                                if (RichanCan.this.mAirSupplierID == 14) {
                                    OnHandCarBTAnswerCmdRZC(bydata);
                                    return;
                                } else {
                                    OnHandleCanXPEngineSpeedCmd(bydata);
                                    return;
                                }
                            }
                            if (b == 82) {
                                OnHandleCanTurnLightCmd0x52(bydata);
                                return;
                            }
                            if (b == 106) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 117) {
                                OnHandCarDriveModeCmd(bydata);
                                return;
                            }
                            if (b == 125) {
                                OnHandCarInforCmdRZC(bydata);
                                return;
                            }
                            if (b == 127) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 29) {
                                OnHandleCanFrontRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 30) {
                                OnHandleCanBackRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 47) {
                                if (RichanCan.this.mAirSupplierID == 4 || RichanCan.this.mAirSupplierID == 12) {
                                    OnHandleCanXPWheelKeyCmd(bydata);
                                    return;
                                }
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 64) {
                                OnHandCarMediaModeCmdRZC(bydata);
                                return;
                            }
                            if (b == 65) {
                                OnHandleCanCrownCarbodyInforCmd(bydata);
                                return;
                            }
                            if (b == 103) {
                                OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b != 104) {
                                switch (b) {
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        if (RichanCan.this.mAirSupplierID == 14) {
                                            OnHandleCanAirCmdRzc(bydata);
                                        } else {
                                            OnHandleCanAirCmd(bydata);
                                        }
                                        break;
                                    case 34:
                                        OnHandleCanXPBackRadarInfoCmd(bydata);
                                        break;
                                    case 35:
                                        OnHandleCanXPFrontRadarInfoCmd(bydata);
                                        break;
                                    case 36:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                    case 37:
                                        OnHandleCanTurnLightCmd_0x25(bydata);
                                        break;
                                    case 38:
                                        if (RichanCan.this.mAirSupplierID == 10) {
                                            OnHandleCanWheelTrackCmdCyt(bydata);
                                        } else {
                                            OnHandleCanPressureInforCmd(bydata);
                                        }
                                        break;
                                    case 39:
                                        if (RichanCan.this.mAirSupplierID == 14) {
                                            OnHandleCanFuelInfoCmdRZC(bydata);
                                        } else {
                                            OnHandleCanEngineCoolantTempInforCmd(bydata);
                                        }
                                        break;
                                    case 40:
                                        if (RichanCan.this.mAirSupplierID == 4 || RichanCan.this.mAirSupplierID == 12 || RichanCan.this.mAirSupplierID == 14) {
                                            OnHandleCanBasicStatusCmd(bydata);
                                        } else {
                                            OnHandleCanOutsideTempInforCmd(bydata);
                                        }
                                        break;
                                    case 41:
                                        if (RichanCan.this.mAirSupplierID == 4 || RichanCan.this.mAirSupplierID == 12 || RichanCan.this.mAirSupplierID == 14) {
                                            OnHandleCanXPWheelTrackCmd(bydata);
                                        } else {
                                            OnHandleCanWheelTrackCmd(bydata);
                                        }
                                        break;
                                    default:
                                        switch (b) {
                                            case 112:
                                                OnHandleCanTPMSInfoCmd(bydata);
                                                break;
                                            case 113:
                                                OnHandleCanFuelInfoCmd(bydata);
                                                break;
                                            case 114:
                                                OnHandInstantFuelConsumptionCmd(bydata);
                                                break;
                                            case 115:
                                                OnHand360LookAroundCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanEngineSpeedCmd(bydata);
                        }

                        public void OnHandCarInforCmdRZC(byte[] bydata) {
                            if (RichanCan.this.mAirSupplierID != 14) {
                                return;
                            }
                            Log.i(RichanCan.TAG, "OnHandCarInforCmdRZC: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            if (b == 5) {
                                OnHandleCanDoorStatusCmdRZC(bydata);
                            } else {
                                if (b != 8) {
                                    return;
                                }
                                wheelInfo(bydata);
                            }
                        }

                        public void wheelInfo(byte[] bydata) {
                            int iBIT_ON;
                            int unused = RichanCan.m_iWheelTrackData = (bydata[4] & 255) | ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = RichanCan.m_iWheelTrackData & 32767;
                            if ((RichanCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = RichanCan.BIT_ON(i / 14, 7);
                            } else {
                                iBIT_ON = i / 14;
                            }
                            RichanCan.sendBroadcastCanDataExtra(RichanCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanDoorStatusCmdRZC(byte[] bydata) {
                            RichanCan.mbyDoorData = (byte) (bydata[4] & 252);
                            if ((bydata[4] & 128) > 0) {
                                RichanCan.mbyDoorData = (byte) RichanCan.BIT_ON(RichanCan.mbyDoorData, 6);
                            } else {
                                RichanCan.mbyDoorData = (byte) RichanCan.BIT_OFF(RichanCan.mbyDoorData, 6);
                            }
                            if ((bydata[4] & 64) > 0) {
                                RichanCan.mbyDoorData = (byte) RichanCan.BIT_ON(RichanCan.mbyDoorData, 7);
                            } else {
                                RichanCan.mbyDoorData = (byte) RichanCan.BIT_OFF(RichanCan.mbyDoorData, 7);
                            }
                            if ((bydata[4] & 32) > 0) {
                                RichanCan.mbyDoorData = (byte) RichanCan.BIT_ON(RichanCan.mbyDoorData, 4);
                            } else {
                                RichanCan.mbyDoorData = (byte) RichanCan.BIT_OFF(RichanCan.mbyDoorData, 4);
                            }
                            if ((bydata[4] & 16) > 0) {
                                RichanCan.mbyDoorData = (byte) RichanCan.BIT_ON(RichanCan.mbyDoorData, 5);
                            } else {
                                RichanCan.mbyDoorData = (byte) RichanCan.BIT_OFF(RichanCan.mbyDoorData, 5);
                            }
                            Log.i(RichanCan.TAG, "mbyDoorData: " + ((int) RichanCan.mbyDoorData));
                            if (RichanCan.mbyDoorDataOld != RichanCan.mbyDoorData) {
                                RichanCan.mbyDoorDataOld = RichanCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, RichanCan.mbyDoorData);
                                RichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandCarBTAnswerCmdRZC(byte[] bydata) {
                            int i;
                            Log.i(RichanCan.TAG, "OnHandCarBTAnswerCmdRZC: " + EventUtils.bytesToHexString(bydata));
                            int i2 = bydata[3] & 255;
                            if (i2 == 1) {
                                i = 23;
                            } else {
                                i = (i2 == 2 || i2 == 3) ? 22 : 0;
                            }
                            if (i != 0) {
                                Log.i(RichanCan.TAG, "OnHandCarBTAnswerCmdRZC key Num == " + i);
                                if (RichanCan.mApp != null) {
                                    RichanCan.sendBroadcastCanKeyExtra(RichanCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i);
                                }
                            }
                        }

                        public void OnHandCarMediaModeCmdRZC(byte[] bydata) {
                            int i;
                            Log.i(RichanCan.TAG, "OnHandCarMediaModeCmdRZC: " + EventUtils.bytesToHexString(bydata));
                            switch (bydata[3] & 255) {
                                case 1:
                                    i = EventUtils.CARTYPE_FORD_RANGER_HI;
                                    break;
                                case 2:
                                case 3:
                                case 9:
                                    i = EventUtils.CARTYPE_FORD_RANGER_LO;
                                    break;
                                case 4:
                                case 5:
                                case 6:
                                    i = 242;
                                    break;
                                case 7:
                                    i = 59;
                                    break;
                                case 8:
                                    i = 105;
                                    break;
                                case 10:
                                    i = EventUtils.CARTYPE_TOYOTA_ALPHA_HI;
                                    break;
                                case 11:
                                    i = EventUtils.CARTYPE_2016EXLORER_LO;
                                    break;
                                default:
                                    i = 0;
                                    break;
                            }
                            if (i != 0) {
                                Log.i(RichanCan.TAG, "OnHandCarMediaModeCmdRZC key Num == " + i);
                                if (RichanCan.mApp != null) {
                                    RichanCan.sendBroadcastCanKeyExtra(RichanCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i);
                                }
                            }
                        }

                        public void OnHandleCanXPEngineSpeedCmd(byte[] bydata) {
                            RichanCan.this.iCarSpeed = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[3] & 255);
                            RichanCan.this.byEngineSpeedH = (byte) (bydata[6] & 255);
                            RichanCan.this.byEngineSpeedL = (byte) (bydata[5] & 255);
                            byte[] bArr = {(byte) RichanCan.this.iCarSpeed, bydata[6], bydata[5]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            RichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandCarDriveModeCmd(byte[] bydata) {
                            Log.i(RichanCan.TAG, "OnHandCarDriveModeCmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent(EventUtils.ACTION_TULE_DRIVEMODE_EVT);
                            intent.putExtra(EventUtils.ACTION_TULE_DRIVEMODE_DATA, bydata[3] & 255);
                            RichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHand360LookAroundCmd(byte[] bydata) {
                            Log.i(RichanCan.TAG, "OnHand360LookAroundCmd: " + EventUtils.bytesToHexString(bydata));
                            RichanCan.m_stBasicInfo.bActivate360 = (bydata[3] & 128) > 0;
                            RichanCan.m_stBasicInfo.bForbid360 = (bydata[3] & 64) > 0;
                            Intent intent = new Intent(EventUtils.ZXW_ACTION_TULE_360_EVT);
                            intent.putExtra(EventUtils.ZXW_ACTION_TULE_360_EVT_DATA, bydata);
                            RichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandInstantFuelConsumptionCmd(byte[] bydata) {
                            Log.i(RichanCan.TAG, "OnHandInstantFuelConsumptionCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[3] & 255);
                            if (i == 0 || i == 65535) {
                                RichanCan.m_stBasicInfo.sInstantaneousFuel = "----";
                            } else {
                                RichanCan.m_stBasicInfo.sInstantaneousFuel = String.format(Locale.US, "%.1f", Float.valueOf(i * 0.1f));
                            }
                            if ((bydata[5] & 1) > 0) {
                                StringBuilder sb = new StringBuilder();
                                stBasicInfo stbasicinfo = RichanCan.m_stBasicInfo;
                                stbasicinfo.sInstantaneousFuel = sb.append(stbasicinfo.sInstantaneousFuel).append(" L/100km").toString();
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                stBasicInfo stbasicinfo2 = RichanCan.m_stBasicInfo;
                                stbasicinfo2.sInstantaneousFuel = sb2.append(stbasicinfo2.sInstantaneousFuel).append(" L/H").toString();
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanTPMSInfoCmd(byte[] bydata) {
                            Log.i(RichanCan.TAG, "OnHandleCanTPMSInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                RichanCan.m_stBasicInfo.byTireStatus[0] = 3;
                            }
                            if ((bydata[3] & 8) > 0) {
                                RichanCan.m_stBasicInfo.byTireStatus[0] = 1;
                            }
                            if ((bydata[3] & 128) == 0 && (bydata[3] & 8) == 0) {
                                RichanCan.m_stBasicInfo.byTireStatus[0] = 0;
                            }
                            if ((bydata[3] & 64) > 0) {
                                RichanCan.m_stBasicInfo.byTireStatus[1] = 3;
                            }
                            if ((bydata[3] & 4) > 0) {
                                RichanCan.m_stBasicInfo.byTireStatus[1] = 1;
                            }
                            if ((bydata[3] & 64) == 0 && (bydata[3] & 4) == 0) {
                                RichanCan.m_stBasicInfo.byTireStatus[1] = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                RichanCan.m_stBasicInfo.byTireStatus[2] = 3;
                            }
                            if ((bydata[3] & 2) > 0) {
                                RichanCan.m_stBasicInfo.byTireStatus[2] = 1;
                            }
                            if ((bydata[3] & 32) == 0 && (bydata[3] & 2) == 0) {
                                RichanCan.m_stBasicInfo.byTireStatus[2] = 0;
                            }
                            if ((bydata[3] & 16) > 0) {
                                RichanCan.m_stBasicInfo.byTireStatus[3] = 3;
                            }
                            if ((bydata[3] & 1) > 0) {
                                RichanCan.m_stBasicInfo.byTireStatus[3] = 1;
                            }
                            if ((bydata[3] & 16) == 0 && (bydata[3] & 1) == 0) {
                                RichanCan.m_stBasicInfo.byTireStatus[3] = 0;
                            }
                            RichanCan.m_stBasicInfo.iTirePressure[0] = (bydata[4] & 255) + ((bydata[5] & 255) * 256);
                            RichanCan.m_stBasicInfo.iTirePressure[1] = (bydata[6] & 255) + ((bydata[7] & 255) * 256);
                            RichanCan.m_stBasicInfo.iTirePressure[2] = (bydata[8] & 255) + ((bydata[9] & 255) * 256);
                            RichanCan.m_stBasicInfo.iTirePressure[3] = (bydata[10] & 255) + ((bydata[11] & 255) * 256);
                            if ((bydata[12] & 128) == 0) {
                                RichanCan.m_stBasicInfo.iTirePressure[0] = 65535;
                            }
                            if ((bydata[12] & 64) == 0) {
                                RichanCan.m_stBasicInfo.iTirePressure[1] = 65535;
                            }
                            if ((bydata[12] & 32) == 0) {
                                RichanCan.m_stBasicInfo.iTirePressure[2] = 65535;
                            }
                            if ((bydata[12] & 16) == 0) {
                                RichanCan.m_stBasicInfo.iTirePressure[3] = 65535;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            Intent intent = new Intent(EventUtils.ACTION_TULE_TPMS_EVT);
                            intent.putExtra(EventUtils.ACTION_TULE_TPMS_STATUS_DATA, RichanCan.m_stBasicInfo.byTireStatus);
                            intent.putExtra(EventUtils.ACTION_TULE_TPMS_VALUE_DATA, RichanCan.m_stBasicInfo.iTirePressure);
                            RichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanFuelInfoCmd(byte[] bydata) {
                            Log.i(RichanCan.TAG, "OnHandleCanFuelInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            RichanCan.m_stBasicInfo.iTotalDistance = (bydata[7] & 255) + ((bydata[8] & 255) * 256) + ((bydata[9] & 255) * 65536);
                            RichanCan.m_stBasicInfo.iMileagemay = (bydata[3] & 255) + ((bydata[4] & 255) * 256);
                            RichanCan.m_stBasicInfo.iAveragefuelconsumption = (bydata[5] & 255) + ((bydata[6] & 255) * 256);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanFuelInfoCmdRZC(byte[] bydata) {
                            Log.i(RichanCan.TAG, "OnHandleCanFuelInfoCmdRZC: " + EventUtils.bytesToHexString(bydata));
                            RichanCan.m_stBasicInfo.iTotalDistance = (bydata[6] & 255) + ((bydata[5] & 255) * 256) + ((bydata[4] & 255) * 65536);
                            RichanCan.m_stBasicInfo.iMileagemay = (bydata[8] & 255) + ((bydata[7] & 255) * 256);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanOutsideTempInforCmd(byte[] bydata) {
                            int i;
                            Log.i(RichanCan.TAG, "OnHandleCanOutsideTempInforCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                i = ((bydata[3] & 255) - 255) - 1;
                            } else {
                                i = bydata[3] & 255;
                            }
                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                            RichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanEngineCoolantTempInforCmd(byte[] bydata) {
                            int i;
                            Log.i(RichanCan.TAG, "OnHandleCanEngineCoolantTempInforCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                i = ((bydata[3] & 255) - 255) - 1;
                            } else {
                                i = bydata[3] & 255;
                            }
                            RichanCan.m_stBasicInfo.bEngineCoolantTemp = i + "℃";
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPressureInforCmd(byte[] bydata) {
                            Log.i(RichanCan.TAG, "OnHandleCanPressureInforCmd: " + EventUtils.bytesToHexString(bydata));
                            RichanCan.m_stBasicInfo.bPressure = (bydata[3] & 255) + "kPa";
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanXPConsoleCmd(byte[] bydata) {
                            Log.i(RichanCan.TAG, "OnHandleCanXPConsoleCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            if (b != 1) {
                                if (b == 2) {
                                    if ((bydata[4] & 255) == 1) {
                                        RichanCan.m_stBasicInfo.bDISPState = true;
                                    } else {
                                        RichanCan.m_stBasicInfo.bDISPState = false;
                                    }
                                }
                            } else if ((bydata[4] & 255) == 1) {
                                RichanCan.m_stBasicInfo.bTimeSetOk = true;
                            } else {
                                RichanCan.m_stBasicInfo.bTimeSetOk = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanAutoParkingInfoCmd(byte[] bydata) {
                            Log.i(RichanCan.TAG, "OnHandleCanAutoParkingInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent(EventUtils.CAR_RICHAN_QIJUN19_360_EVT);
                            intent.putExtra(EventUtils.CAR_RICHAN_QIJUN19_360_EVT_TRA, bydata);
                            RichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanXPGlonassCmd(byte[] bydata) {
                            Log.i(RichanCan.TAG, "OnHandleCanXPGlonassCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 255) == 1) {
                                RichanCan.m_stBasicInfo.bGLONASSState = true;
                            } else {
                                RichanCan.m_stBasicInfo.bGLONASSState = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanXPWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(RichanCan.TAG, "OnHandleCanXPWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            int unused = RichanCan.m_iWheelTrackData = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = RichanCan.m_iWheelTrackData & 32767;
                            if (RichanCan.this.mAirSupplierID == 14) {
                                i = (int) (((double) i) * 0.1d);
                            }
                            if ((RichanCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = i / 14;
                            } else {
                                iBIT_ON = RichanCan.BIT_ON(i / 14, 7);
                            }
                            RichanCan.sendBroadcastCanDataExtra(RichanCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanXPFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata.length < 6) {
                                return;
                            }
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                RichanCan.m_stHeadRadarInfo[0] = (byte) RichanCan.this.iRadarArray2[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                RichanCan.m_stHeadRadarInfo[1] = (byte) RichanCan.this.iRadarArray2[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                RichanCan.m_stHeadRadarInfo[2] = (byte) RichanCan.this.iRadarArray2[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                RichanCan.m_stHeadRadarInfo[3] = (byte) RichanCan.this.iRadarArray2[bydata[6]];
                            }
                            EventUtils.sendBroadcastRadar(RichanCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, new byte[]{1, RichanCan.m_stHeadRadarInfo[0], RichanCan.m_stHeadRadarInfo[1], RichanCan.m_stHeadRadarInfo[2], RichanCan.m_stHeadRadarInfo[3], RichanCan.m_stBackRadarInfo[0], RichanCan.m_stBackRadarInfo[1], RichanCan.m_stBackRadarInfo[2], RichanCan.m_stBackRadarInfo[3]});
                        }

                        public void OnHandleCanXPBackRadarInfoCmd(byte[] bydata) {
                            if (bydata.length < 6) {
                                return;
                            }
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                RichanCan.m_stBackRadarInfo[0] = (byte) RichanCan.this.iRadarArray2[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                RichanCan.m_stBackRadarInfo[1] = (byte) RichanCan.this.iRadarArray2[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                RichanCan.m_stBackRadarInfo[2] = (byte) RichanCan.this.iRadarArray2[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                RichanCan.m_stBackRadarInfo[3] = (byte) RichanCan.this.iRadarArray2[bydata[6]];
                            }
                            EventUtils.sendBroadcastRadar(RichanCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, new byte[]{1, RichanCan.m_stHeadRadarInfo[0], RichanCan.m_stHeadRadarInfo[1], RichanCan.m_stHeadRadarInfo[2], RichanCan.m_stHeadRadarInfo[3], RichanCan.m_stBackRadarInfo[0], RichanCan.m_stBackRadarInfo[1], RichanCan.m_stBackRadarInfo[2], RichanCan.m_stBackRadarInfo[3]});
                        }

                        public void OnHandleCanXPWheelKeyCmd(byte[] bydata) {
                            Log.i(RichanCan.TAG, "OnHandleCanXPWheelKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 3) {
                                return;
                            }
                            int i = bydata[3] & 255;
                            switch (i) {
                                case 1:
                                    RichanCan.this.songTitle = "AM";
                                    if (RichanCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(RichanCan.mApp.getApplicationContext(), ChUIUtil.RADIO_PACKAGE_NAME, ChUIUtil.RADIO_CLASS_NAME);
                                        if (RichanCan.mApp != null) {
                                            RichanCan.sendBroadcastCanKeyExtra(RichanCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 31);
                                        }
                                    }
                                    break;
                                case 2:
                                case 3:
                                case 9:
                                case 11:
                                case 12:
                                case 13:
                                    RichanCan.this.songTitle = "FM";
                                    if (RichanCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(RichanCan.mApp.getApplicationContext(), ChUIUtil.RADIO_PACKAGE_NAME, ChUIUtil.RADIO_CLASS_NAME);
                                        if (RichanCan.mApp != null) {
                                            RichanCan.sendBroadcastCanKeyExtra(RichanCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 30);
                                        }
                                    }
                                    break;
                                case 4:
                                    RichanCan.this.songTitle = "CD";
                                    if (RichanCan.this.m_iPlayOldMode != i && RichanCan.mApp != null) {
                                        RichanCan.sendBroadcastCanKeyExtra(RichanCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", EventUtils.CARTYPE_TOYOTA_ALPHA_HI);
                                    }
                                    break;
                                case 5:
                                case 6:
                                case 10:
                                    RichanCan.this.songTitle = "USB";
                                    if (RichanCan.this.m_iPlayOldMode != i && RichanCan.mApp != null) {
                                        RichanCan.sendBroadcastCanKeyExtra(RichanCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 242);
                                    }
                                    break;
                                case 7:
                                    RichanCan.this.songTitle = "A2DP";
                                    if (RichanCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(RichanCan.mApp.getApplicationContext(), ChUIUtil.BTMUSIC_MODE_PACKAGE_NAME, ChUIUtil.BTMUSIC_MODE_CLASS_NAME);
                                    }
                                    break;
                                case 8:
                                    RichanCan.this.songTitle = "AUX";
                                    if (RichanCan.this.m_iPlayOldMode != i && RichanCan.mApp != null) {
                                        RichanCan.sendBroadcastCanKeyExtra(RichanCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 105);
                                    }
                                    break;
                                case 14:
                                    RichanCan.this.songTitle = "TV";
                                    if (RichanCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(RichanCan.mApp.getApplicationContext(), "com.szchoiceway.navigation", "com.szchoiceway.navigation.TVActivity");
                                    }
                                    break;
                                case 15:
                                default:
                                    RichanCan.this.songTitle = "OFF";
                                    break;
                                case 16:
                                    if (RichanCan.this.m_iPlayOldMode != i && RichanCan.mApp != null) {
                                        RichanCan.sendBroadcastCanKeyExtra(RichanCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", EventUtils.CARTYPE_2016EXLORER_LO);
                                    }
                                    break;
                                case 17:
                                    if (RichanCan.this.m_iPlayOldMode != i && RichanCan.mApp != null) {
                                        RichanCan.sendBroadcastCanKeyExtra(RichanCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 23);
                                    }
                                    break;
                                case 18:
                                    if (RichanCan.this.m_iPlayOldMode != i && RichanCan.mApp != null) {
                                        RichanCan.sendBroadcastCanKeyExtra(RichanCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 22);
                                    }
                                    break;
                            }
                            RichanCan.this.strOtherInfor = "";
                        }

                        public void OnHandleCanRadarInfoCmd(byte[] bydata) {
                            Log.i(RichanCan.TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                RichanCan.m_stHeadRadarInfo[0] = (byte) RichanCan.this.iRadarArray3[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                RichanCan.m_stHeadRadarInfo[1] = (byte) RichanCan.this.iRadarArray3[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                RichanCan.m_stHeadRadarInfo[2] = (byte) RichanCan.this.iRadarArray3[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                RichanCan.m_stHeadRadarInfo[3] = (byte) RichanCan.this.iRadarArray3[bydata[6]];
                            }
                            if (bydata[7] >= 0 && bydata[7] <= 4) {
                                RichanCan.m_stBackRadarInfo[0] = (byte) RichanCan.this.iRadarArray3[bydata[7]];
                            }
                            if (bydata[8] >= 0 && bydata[8] <= 4) {
                                RichanCan.m_stBackRadarInfo[1] = (byte) RichanCan.this.iRadarArray3[bydata[8]];
                            }
                            if (bydata[9] >= 0 && bydata[9] <= 4) {
                                RichanCan.m_stBackRadarInfo[2] = (byte) RichanCan.this.iRadarArray3[bydata[9]];
                            }
                            if (bydata[10] >= 0 && bydata[10] <= 4) {
                                RichanCan.m_stBackRadarInfo[3] = (byte) RichanCan.this.iRadarArray3[bydata[10]];
                            }
                            byte[] bArr = {1, RichanCan.m_stHeadRadarInfo[0], RichanCan.m_stHeadRadarInfo[1], RichanCan.m_stHeadRadarInfo[2], RichanCan.m_stHeadRadarInfo[3], RichanCan.m_stBackRadarInfo[0], RichanCan.m_stBackRadarInfo[1], RichanCan.m_stBackRadarInfo[2], RichanCan.m_stBackRadarInfo[3]};
                            if (RichanCan.mApp == null || RichanCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (RichanCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(RichanCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanWheelTrackCmdCyt(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(RichanCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            int unused = RichanCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = RichanCan.m_iWheelTrackData & 2047;
                            if ((RichanCan.m_iWheelTrackData & 2048) > 0) {
                                Log.i(RichanCan.TAG, "right ===  " + i);
                                iBIT_ON = i / 10;
                            } else {
                                iBIT_ON = RichanCan.BIT_ON(i / 10, 7);
                                Log.i(RichanCan.TAG, "==== iTrackTmp ===  " + iBIT_ON);
                            }
                            if (RichanCan.mApp != null) {
                                RichanCan.sendBroadcastCanDataExtra(RichanCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanCrownCarbodyInforCmd(byte[] bydata) {
                            RichanCan.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                            RichanCan.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            RichanCan.this.iCarSpeed = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                            byte[] bArr = {(byte) RichanCan.this.iCarSpeed, RichanCan.this.byEngineSpeedH, RichanCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            RichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(RichanCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                int unused = RichanCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused2 = RichanCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused3 = RichanCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(RichanCan.TAG, "iCanCar_button == " + RichanCan.iCanCar_button);
                                    int unused4 = RichanCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused5 = RichanCan.receive_can_key_time = 0;
                                if (RichanCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused6 = RichanCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (RichanCan.iCanCar_button <= 255) {
                                        if (RichanCan.iCanCar_button == 1) {
                                            int unused7 = RichanCan.g_byKeyVal = 18;
                                        } else if (RichanCan.iCanCar_button == 2) {
                                            int unused8 = RichanCan.g_byKeyVal = 19;
                                        } else if (RichanCan.iCanCar_button == 3) {
                                            int unused9 = RichanCan.g_byKeyVal = 2;
                                        } else if (RichanCan.iCanCar_button == 4) {
                                            int unused10 = RichanCan.g_byKeyVal = 3;
                                        } else if (RichanCan.iCanCar_button == 5) {
                                            int unused11 = RichanCan.g_byKeyVal = 23;
                                        } else if (RichanCan.iCanCar_button == 6) {
                                            int unused12 = RichanCan.g_byKeyVal = 17;
                                        } else if (RichanCan.iCanCar_button == 7) {
                                            int unused13 = RichanCan.g_byKeyVal = 16;
                                        } else if (RichanCan.iCanCar_button == 8) {
                                            int unused14 = RichanCan.g_byKeyVal = 116;
                                        } else if (RichanCan.iCanCar_button == 16) {
                                            int unused15 = RichanCan.g_byKeyVal = 22;
                                        } else if (RichanCan.iCanCar_button == 18) {
                                            int unused16 = RichanCan.g_byKeyVal = 116;
                                        } else if (RichanCan.iCanCar_button == 9) {
                                            if (RichanCan.this.mBTConnectState >= 4) {
                                                int unused17 = RichanCan.g_byKeyVal = 23;
                                            } else {
                                                int unused18 = RichanCan.g_byKeyVal = 116;
                                            }
                                        } else if (RichanCan.iCanCar_button == 10) {
                                            int unused19 = RichanCan.g_byKeyVal = 22;
                                        } else if (RichanCan.iCanCar_button == 21) {
                                            int unused20 = RichanCan.g_byKeyVal = 9;
                                        } else if (RichanCan.iCanCar_button == 22) {
                                            int unused21 = RichanCan.g_byKeyVal = 6;
                                        } else if (RichanCan.iCanCar_button == 135) {
                                            int unused22 = RichanCan.g_byKeyVal = 1;
                                        }
                                        int unused23 = RichanCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                RichanCan.access$6208();
                                if (RichanCan.iCanCar_button == 1) {
                                    int unused24 = RichanCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused25 = RichanCan.g_byKeyVal = 18;
                                } else if (RichanCan.iCanCar_button == 2) {
                                    int unused26 = RichanCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused27 = RichanCan.g_byKeyVal = 19;
                                } else if (RichanCan.iCanCar_button == 7 || RichanCan.iCanCar_button == 21) {
                                    if (RichanCan.receive_can_key_time == 5) {
                                        int unused28 = RichanCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        RichanCan.this.SendAvmMode(1);
                                    } else if (RichanCan.receive_can_key_time == 40) {
                                        int unused29 = RichanCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        RichanCan.this.SendAvmMode(2);
                                    }
                                } else if (RichanCan.iCanCar_button == 9 || RichanCan.iCanCar_button == 10) {
                                    if (RichanCan.receive_can_key_time == 5) {
                                        int unused30 = RichanCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        RichanCan.this.SendAvmMode(1);
                                    } else if (RichanCan.receive_can_key_time == 40) {
                                        int unused31 = RichanCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        RichanCan.this.SendAvmMode(2);
                                    }
                                } else if (RichanCan.iCanCar_button == 3) {
                                    if (RichanCan.receive_can_key_time == 3) {
                                        int unused32 = RichanCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused33 = RichanCan.g_byKeyVal = 7;
                                    }
                                } else if (RichanCan.iCanCar_button == 4) {
                                    if (RichanCan.receive_can_key_time == 3) {
                                        int unused34 = RichanCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused35 = RichanCan.g_byKeyVal = 8;
                                    }
                                } else {
                                    int unused36 = RichanCan.g_byKeyVal = 0;
                                }
                            }
                            if (RichanCan.iCAN_RECE_BUTTON_FLAG != 0 || RichanCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(RichanCan.TAG, "Can key Num == " + RichanCan.g_byKeyVal);
                            if (RichanCan.mApp != null) {
                                RichanCan.sendBroadcastCanKeyExtra(RichanCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", RichanCan.g_byKeyVal);
                            }
                            int unused37 = RichanCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(RichanCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            boolean z = false;
                            if ((bydata[3] & 128) > 0) {
                                RichanCan.this.mCarAirState.bAirOn = true;
                            } else {
                                RichanCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                RichanCan.this.mCarAirState.bAcOn = true;
                            } else {
                                RichanCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                RichanCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                RichanCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                RichanCan.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                RichanCan.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                RichanCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                RichanCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                RichanCan.this.mCarAirState.bDualOn = true;
                            } else {
                                RichanCan.this.mCarAirState.bDualOn = false;
                            }
                            if (RichanCan.this.mCarType == 302) {
                                if ((bydata[3] & 1) > 0) {
                                    RichanCan.this.mCarAirState.bMaxFrontOn = true;
                                } else {
                                    RichanCan.this.mCarAirState.bMaxFrontOn = false;
                                }
                                if ((bydata[7] & 4) > 0) {
                                    RichanCan.this.mCarAirState.bRearOn = true;
                                } else {
                                    RichanCan.this.mCarAirState.bRearOn = false;
                                }
                            } else {
                                if ((bydata[3] & 2) > 0) {
                                    RichanCan.this.mCarAirState.bMaxFrontOn = true;
                                } else {
                                    RichanCan.this.mCarAirState.bMaxFrontOn = false;
                                }
                                if ((bydata[3] & 16) > 0) {
                                    RichanCan.this.mCarAirState.bRearOn = true;
                                } else {
                                    RichanCan.this.mCarAirState.bRearOn = false;
                                }
                            }
                            if ((bydata[4] & 128) > 0) {
                                RichanCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                RichanCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                RichanCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                RichanCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                RichanCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                RichanCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            RichanCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if ((bydata[7] & 4) > 0) {
                                RichanCan.this.mCarAirState.bAcMax = true;
                            } else {
                                RichanCan.this.mCarAirState.bAcMax = false;
                            }
                            if (RichanCan.this.mAirSupplierID != 12) {
                                RichanCan.this.mCarAirState.m_byTempUnit = (bydata[7] & 64) >> 5;
                            } else {
                                if ((bydata[7] & 128) > 0) {
                                    RichanCan.this.mCarAirState.bMaxFrontOn = true;
                                } else {
                                    RichanCan.this.mCarAirState.bMaxFrontOn = false;
                                }
                                if ((bydata[7] & 64) > 0) {
                                    RichanCan.this.mCarAirState.bRearOn = true;
                                } else {
                                    RichanCan.this.mCarAirState.bRearOn = false;
                                }
                            }
                            if (RichanCan.this.bYouTaiCar && (RichanCan.this.mCarType == 219 || RichanCan.this.mCarType == 188 || RichanCan.this.mCarType == 78 || RichanCan.this.mCarType == 79)) {
                                setAirTemp(bydata[6] & 255, bydata[5] & 255);
                            } else {
                                setAirTemp(bydata[5] & 255, bydata[6] & 255);
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, RichanCan.mAirDataold, 0, 8);
                            if (!Arrays.equals(RichanCan.mAirData, RichanCan.mAirDataold)) {
                                ArrayCopyUtil.arraycopy(RichanCan.mAirDataold, 0, RichanCan.mAirData, 0, 8);
                                z = true;
                            }
                            if (z) {
                                if (RichanCan.this.mAirSupplierID == 1 || RichanCan.this.mAirSupplierID == 18 || RichanCan.this.mAirSupplierID == 12 || RichanCan.this.mCarType == 302) {
                                    RichanCan.this.mHandler.sendEmptyMessage(4096);
                                }
                                EventUtils.sendBroadcast(RichanCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bydata);
                            }
                        }

                        public void setAirTemp(int iLeftTemp, int iRightTemp) {
                            String str;
                            String string;
                            String string2;
                            String string3;
                            String string4;
                            if (RichanCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (RichanCan.this.mCarType != 302) {
                                    str = "";
                                    if (iLeftTemp == 0) {
                                        string4 = RichanCan.this.mContext.getString(R.string.lbl_lo);
                                    } else {
                                        string4 = (iLeftTemp == 127 || iLeftTemp == 255) ? RichanCan.this.mContext.getString(R.string.lbl_hi) : (((double) iLeftTemp) * 0.5d) + "°C";
                                    }
                                } else if (iLeftTemp == 0) {
                                    str = "";
                                    string4 = RichanCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iLeftTemp == 30) {
                                    str = "";
                                    string4 = RichanCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iLeftTemp != 255) {
                                    str = "";
                                    string4 = ((((double) iLeftTemp) * 0.5d) + 17.0d) + "°C";
                                } else {
                                    str = "";
                                    string4 = str;
                                }
                                string = EventUtils.LoadTempText(RichanCan.mApp.getApplicationContext(), string4, RichanCan.this.mbTmpUnitC);
                            } else {
                                str = "";
                                if (iLeftTemp == 0) {
                                    string = RichanCan.this.mContext.getString(R.string.lbl_lo);
                                } else {
                                    string = (iLeftTemp == 127 || iLeftTemp == 255) ? RichanCan.this.mContext.getString(R.string.lbl_hi) : iLeftTemp + "°F";
                                }
                            }
                            if (!RichanCan.this.mCarAirState.bAirOn) {
                                string = str;
                            }
                            RichanCan.this.mCarAirState.m_byLeftTemp = string;
                            if (RichanCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (RichanCan.this.mCarType == 302) {
                                    if (iRightTemp == 0) {
                                        string3 = RichanCan.this.mContext.getString(R.string.lbl_lo);
                                    } else if (iRightTemp == 30) {
                                        string3 = RichanCan.this.mContext.getString(R.string.lbl_hi);
                                    } else {
                                        string3 = iRightTemp != 255 ? ((((double) iRightTemp) * 0.5d) + 17.0d) + "°C" : str;
                                    }
                                } else if (iRightTemp == 0) {
                                    string3 = RichanCan.this.mContext.getString(R.string.lbl_lo);
                                } else {
                                    string3 = (iRightTemp == 127 || iRightTemp == 255) ? RichanCan.this.mContext.getString(R.string.lbl_hi) : (((double) iRightTemp) * 0.5d) + "°C";
                                }
                                string2 = EventUtils.LoadTempText(RichanCan.mApp.getApplicationContext(), string3, RichanCan.this.mbTmpUnitC);
                            } else if (iRightTemp == 0) {
                                string2 = RichanCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = (iRightTemp == 127 || iRightTemp == 255) ? RichanCan.this.mContext.getString(R.string.lbl_hi) : iRightTemp + "°F";
                            }
                            RichanCan.this.mCarAirState.m_byRighTemp = !RichanCan.this.mCarAirState.bAirOn ? str : string2;
                        }

                        public void OnHandleCanAirCmdRzc(byte[] bydata) {
                            Log.i(RichanCan.TAG, "******OnHandleCanAirCmdRzc*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            boolean z = true;
                            if ((bydata[3] & 1) > 0) {
                                RichanCan.this.mCarAirState.bAirOn = true;
                            } else {
                                RichanCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                RichanCan.this.mCarAirState.bAcOn = true;
                            } else {
                                RichanCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 4) <= 0 || (bydata[3] & 8) != 0) {
                                RichanCan.this.mCarAirState.bOutCircleOn = false;
                            } else {
                                RichanCan.this.mCarAirState.bOutCircleOn = true;
                            }
                            if ((bydata[3] & 16) > 0) {
                                RichanCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                RichanCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            RichanCan.this.mCarAirState.bFunDirectHead = false;
                            RichanCan.this.mCarAirState.bFunDirectLevel = false;
                            RichanCan.this.mCarAirState.bFunDirectFoot = false;
                            switch ((bydata[3] >> 5) & 15) {
                                case 1:
                                    RichanCan.this.mCarAirState.bFunDirectLevel = true;
                                    break;
                                case 2:
                                    RichanCan.this.mCarAirState.bFunDirectLevel = true;
                                    RichanCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 3:
                                    RichanCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 4:
                                    RichanCan.this.mCarAirState.bFunDirectHead = true;
                                    RichanCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 5:
                                    RichanCan.this.mCarAirState.bFunDirectHead = true;
                                    break;
                                case 6:
                                    RichanCan.this.mCarAirState.bFunDirectHead = true;
                                    RichanCan.this.mCarAirState.bFunDirectLevel = true;
                                    break;
                                case 7:
                                    RichanCan.this.mCarAirState.bFunDirectHead = true;
                                    RichanCan.this.mCarAirState.bFunDirectLevel = true;
                                    RichanCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                            }
                            RichanCan.this.mCarAirState.byFunStrength = (bydata[4] >> 4) & 15;
                            if ((bydata[4] & 1) > 0) {
                                RichanCan.this.mCarAirState.bDualOn = true;
                            } else {
                                RichanCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                RichanCan.this.mCarAirState.bRearOn = true;
                            } else {
                                RichanCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                RichanCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                RichanCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            RichanCan.this.mCarAirState.m_byTempUnit = (bydata[6] >> 1) & 1;
                            if (RichanCan.this.bYouTaiCar) {
                                setAirTempRzc((bydata[6] >> 2) & 63, (bydata[5] >> 2) & 63);
                            } else {
                                setAirTempRzc((bydata[5] >> 2) & 63, (bydata[6] >> 2) & 63);
                            }
                            int i = bydata[7] & 255;
                            if (RichanCan.this.iOutsideTmpBK != i) {
                                RichanCan.this.iOutsideTmpBK = i;
                                String str = (i == 0 || i == 255) ? "" : ((((double) i) * 0.5d) - 40.0d) + "℃";
                                Log.i(RichanCan.TAG, "outsideTemp = " + str);
                                String strLoadTempText = EventUtils.LoadTempText(RichanCan.mApp.getApplicationContext(), str, RichanCan.this.mbTmpUnitC);
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                RichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, RichanCan.mAirDataold, 0, 8);
                            if (Arrays.equals(RichanCan.mAirData, RichanCan.mAirDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(RichanCan.mAirDataold, 0, RichanCan.mAirData, 0, 8);
                            }
                            if (z) {
                                RichanCan.this.mHandler.sendEmptyMessage(4096);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:24:0x00b3  */
                        /* JADX WARN: Code duplicated, block: B:53:0x0169  */
                        public void setAirTempRzc(int iLeftTemp, int iRightTemp) {
                            String string;
                            String string2;
                            String string3;
                            String string4;
                            if (RichanCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iLeftTemp == 0) {
                                    string4 = "";
                                } else if (iLeftTemp >= 1 && iLeftTemp <= 15) {
                                    string4 = RichanCan.this.mContext.getString(R.string.lbl_lo);
                                } else {
                                    string4 = (iLeftTemp < 49 || iLeftTemp > 63) ? String.format(Locale.CHINA, "%.1f °C", Double.valueOf((((double) iLeftTemp) * 0.5d) + 8.0d)) : RichanCan.this.mContext.getString(R.string.lbl_hi);
                                }
                                string = EventUtils.LoadTempText(RichanCan.mApp.getApplicationContext(), string4, RichanCan.this.mbTmpUnitC);
                            } else if (iLeftTemp == 0) {
                                string = "";
                            } else if (iLeftTemp == 1) {
                                string = RichanCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeftTemp == 255) {
                                string = RichanCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (iLeftTemp < 1 || iLeftTemp > 48) {
                                string = "";
                            } else {
                                string = (iLeftTemp + 44) + "°F";
                            }
                            if (!RichanCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            RichanCan.this.mCarAirState.m_byLeftTemp = string;
                            if (RichanCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRightTemp == 0) {
                                    string3 = "";
                                } else if (iRightTemp >= 1 && iRightTemp <= 15) {
                                    string3 = RichanCan.this.mContext.getString(R.string.lbl_lo);
                                } else {
                                    string3 = (iRightTemp < 49 || iRightTemp > 63) ? String.format(Locale.CHINA, "%.1f °C", Double.valueOf((((double) iRightTemp) * 0.5d) + 8.0d)) : RichanCan.this.mContext.getString(R.string.lbl_hi);
                                }
                                string2 = EventUtils.LoadTempText(RichanCan.mApp.getApplicationContext(), string3, RichanCan.this.mbTmpUnitC);
                            } else if (iRightTemp == 0) {
                                string2 = "";
                            } else if (iRightTemp == 1) {
                                string2 = RichanCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRightTemp == 255) {
                                string2 = RichanCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (iRightTemp < 1 || iRightTemp > 48) {
                                string2 = "";
                            } else {
                                string2 = (iRightTemp + 44) + "°F";
                            }
                            if (!RichanCan.this.mCarAirState.bAirOn) {
                                string2 = "";
                            }
                            RichanCan.this.mCarAirState.m_byRighTemp = string2;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            RichanCan.mbyDoorData = (byte) (bydata[3] & 252);
                            if (RichanCan.this.mCarType == 60 || RichanCan.this.mCarType == 76 || RichanCan.this.mCarType == 77) {
                                RichanCan.mbyDoorData = (byte) (RichanCan.mbyDoorData & 248);
                            }
                            int i = 128;
                            if (RichanCan.this.bYouTaiCar && (RichanCan.this.mCarType == 219 || RichanCan.this.mCarType == 188 || RichanCan.this.mCarType == 78 || RichanCan.this.mCarType == 79)) {
                                if ((bydata[3] & 128) > 0) {
                                    RichanCan.mbyDoorData = (byte) RichanCan.BIT_ON(RichanCan.mbyDoorData, 7);
                                } else {
                                    RichanCan.mbyDoorData = (byte) RichanCan.BIT_OFF(RichanCan.mbyDoorData, 7);
                                }
                                if ((bydata[3] & 64) > 0) {
                                    RichanCan.mbyDoorData = (byte) RichanCan.BIT_ON(RichanCan.mbyDoorData, 6);
                                } else {
                                    RichanCan.mbyDoorData = (byte) RichanCan.BIT_OFF(RichanCan.mbyDoorData, 6);
                                }
                            } else {
                                if ((bydata[3] & 128) > 0) {
                                    RichanCan.mbyDoorData = (byte) RichanCan.BIT_ON(RichanCan.mbyDoorData, 6);
                                } else {
                                    RichanCan.mbyDoorData = (byte) RichanCan.BIT_OFF(RichanCan.mbyDoorData, 6);
                                }
                                if ((bydata[3] & 64) > 0) {
                                    RichanCan.mbyDoorData = (byte) RichanCan.BIT_ON(RichanCan.mbyDoorData, 7);
                                } else {
                                    RichanCan.mbyDoorData = (byte) RichanCan.BIT_OFF(RichanCan.mbyDoorData, 7);
                                }
                            }
                            if ((bydata[3] & 32) > 0) {
                                RichanCan.mbyDoorData = (byte) RichanCan.BIT_ON(RichanCan.mbyDoorData, 4);
                            } else {
                                RichanCan.mbyDoorData = (byte) RichanCan.BIT_OFF(RichanCan.mbyDoorData, 4);
                            }
                            if ((bydata[3] & 16) > 0) {
                                RichanCan.mbyDoorData = (byte) RichanCan.BIT_ON(RichanCan.mbyDoorData, 5);
                            } else {
                                RichanCan.mbyDoorData = (byte) RichanCan.BIT_OFF(RichanCan.mbyDoorData, 5);
                            }
                            Log.i(RichanCan.TAG, "mbyDoorData: " + ((int) RichanCan.mbyDoorData));
                            if (RichanCan.mbyDoorDataOld != RichanCan.mbyDoorData) {
                                RichanCan.mbyDoorDataOld = RichanCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, RichanCan.mbyDoorData);
                                RichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if (RichanCan.this.mAirSupplierID == 14) {
                                if ((bydata[4] & 2) > 0) {
                                    Log.i(RichanCan.TAG, "TurnLight Right On: ");
                                } else {
                                    Log.i(RichanCan.TAG, "TurnLight Right Off: ");
                                    i = 0;
                                }
                                if ((bydata[4] & 4) > 0) {
                                    Log.i(RichanCan.TAG, "TurnLight Right On: ");
                                    i |= 64;
                                } else {
                                    Log.i(RichanCan.TAG, "TurnLight Right Off: ");
                                }
                                Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                                RichanCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            int unused = RichanCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = RichanCan.m_iWheelTrackData & 32767;
                            if ((RichanCan.m_iWheelTrackData & 32768) > 0) {
                                int i2 = SupportMenu.USER_MASK - RichanCan.m_iWheelTrackData;
                                iBIT_ON = RichanCan.BIT_ON(i2 / EventUtils.CARTYPE_OULANDE_NEW_HI, 7);
                                int i3 = i2 / 63;
                            } else {
                                iBIT_ON = i / EventUtils.CARTYPE_OULANDE_NEW_HI;
                                int i4 = i / 63;
                            }
                            RichanCan.sendBroadcastCanDataExtra(RichanCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(RichanCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 8) {
                                RichanCan.m_stBackRadarInfo[0] = (byte) RichanCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 8) {
                                RichanCan.m_stBackRadarInfo[1] = (byte) RichanCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 8) {
                                RichanCan.m_stBackRadarInfo[2] = (byte) RichanCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 8) {
                                RichanCan.m_stBackRadarInfo[3] = (byte) RichanCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, RichanCan.m_stHeadRadarInfo[0], RichanCan.m_stHeadRadarInfo[1], RichanCan.m_stHeadRadarInfo[2], RichanCan.m_stHeadRadarInfo[3], RichanCan.m_stBackRadarInfo[0], RichanCan.m_stBackRadarInfo[1], RichanCan.m_stBackRadarInfo[2], RichanCan.m_stBackRadarInfo[3]};
                            if (RichanCan.mApp == null || RichanCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                EventUtils.sendBroadcastRadar(RichanCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(RichanCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 8) {
                                RichanCan.m_stHeadRadarInfo[0] = (byte) RichanCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 8) {
                                RichanCan.m_stHeadRadarInfo[1] = (byte) RichanCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 8) {
                                RichanCan.m_stHeadRadarInfo[2] = (byte) RichanCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 8) {
                                RichanCan.m_stHeadRadarInfo[3] = (byte) RichanCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, RichanCan.m_stHeadRadarInfo[0], RichanCan.m_stHeadRadarInfo[1], RichanCan.m_stHeadRadarInfo[2], RichanCan.m_stHeadRadarInfo[3], RichanCan.m_stBackRadarInfo[0], RichanCan.m_stBackRadarInfo[1], RichanCan.m_stBackRadarInfo[2], RichanCan.m_stBackRadarInfo[3]};
                            if (RichanCan.mApp == null || RichanCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                EventUtils.sendBroadcastRadar(RichanCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanTurnLightCmd0x52(byte[] bydata) {
                            byte b = bydata[3];
                            byte b2 = bydata[3];
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            RichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            Intent intent2 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_STATE_INFO_LANDROVER_EVT");
                            intent2.putExtra("iGear", (bydata[3] & 32) > 0 ? 8 : 0);
                            RichanCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            byte b = bydata[3];
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            RichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTurnLightCmd_0x25(byte[] bydata) {
                            Log.i(RichanCan.TAG, "OnHandleCanTurnLightCmd_0x25: " + EventUtils.bytesToHexString(bydata));
                            int i = ((bydata[4] & 255) >> 3) & 3;
                            if (i == 2) {
                                Log.i(RichanCan.TAG, "TurnLight Right On: ");
                                i = 128;
                            } else {
                                Log.i(RichanCan.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                            RichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            RichanCan.this.iCarSpeed = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            byte[] bArr = {(byte) RichanCan.this.iCarSpeed, RichanCan.this.byEngineSpeedH, RichanCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            RichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            RichanCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            RichanCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) RichanCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            RichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(RichanCan.TAG, "strCanVer: " + str);
                            if (RichanCan.mApp == null || RichanCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                RichanCan.mApp.getEvtService().SetCanVer(str);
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
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        boolean z2 = true;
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
        } else {
            z2 = z;
        }
        if (z2) {
            setAirWindModeAnimStart(0);
        }
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        Log.i(TAG, "mCarAirState.m_byLeftTemp = " + this.mCarAirState.m_byLeftTemp);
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
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (horizonSeekBar != null) {
            if (level < 0) {
                level = 0;
            }
            if (level > 8) {
                level = 8;
            }
            int i = this.mCarType;
            if (i == 60) {
                horizonSeekBar.setMax(4);
            } else if (i == 302 || i == 76 || i == 77) {
                horizonSeekBar.setMax(8);
            }
            horizonSeekBar.setDrawText("" + level);
            horizonSeekBar.setProgress(level);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCamryAirInfor(byte[] bArr) {
        String string;
        String string2;
        boolean z;
        Log.i(TAG, "******refreshCamryAirInfor*****: " + EventUtils.bytesToHexString(bArr));
        if (bArr.length <= 0) {
            return;
        }
        int i = bArr[0] & 255;
        if (i == 0 || i == 255) {
            string = "";
        } else if (i == 16) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (i == 80) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i2 = i * 5;
            string = Integer.toString(i2 / 10) + "." + Integer.toString(i2 % 10) + "°C";
        }
        String strLoadTempText = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        this.mCarAirState.m_byLeftTemp = strLoadTempText;
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        if (tempView != null) {
            tempView.setText(strLoadTempText);
        }
        int i3 = bArr[1] & 255;
        if (i3 == 0 || i3 == 255) {
            string2 = "";
        } else if (i3 <= 16) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i3 >= 80) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i4 = i3 * 5;
            string2 = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
        }
        String strLoadTempText2 = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
        this.mCarAirState.m_byRighTemp = strLoadTempText2;
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        if (tempView2 != null) {
            tempView2.setText(strLoadTempText2);
        }
        int i5 = bArr[2] & 15;
        setAirFanLevel(i5);
        this.mCarAirState.byFunStrength = i5;
        if (i5 == 0) {
            if (tempView != null) {
                tempView.setText("");
            }
            if (tempView2 != null) {
                tempView2.setText("");
            }
        }
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (i5 > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
        }
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        switch (255 & ((bArr[2] & 240) >> 4)) {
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
        if ((bArr[4] & 1) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
        } else {
            this.mCarAirState.bSmallAutoOn = false;
        }
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        if ((bArr[4] & 2) > 0) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = false;
        }
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        if (this.mAirSupplierID == 6) {
            if ((bArr[4] & 4) > 0) {
                this.mCarAirState.bDualOn = false;
            } else {
                this.mCarAirState.bDualOn = true;
            }
        } else if ((bArr[4] & 4) > 0) {
            this.mCarAirState.bDualOn = true;
        } else {
            this.mCarAirState.bDualOn = false;
        }
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        if ((bArr[4] & 16) > 0) {
            this.mCarAirState.bAcMax = true;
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
        if (this.mIsXFYCanBox) {
            if ((bArr[4] & 128) > 0) {
                this.mCarAirState.bMaxFrontOn = true;
            } else {
                this.mCarAirState.bMaxFrontOn = false;
            }
        } else if ((bArr[4] & 32) > 0) {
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
        if (this.mCarType == 44 || this.mIsXFYCanBox) {
            if ((bArr[4] & 8) > 0) {
                this.mCarAirState.bOutCircleOn = true;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        } else {
            int i6 = bArr[5] & 3;
            if (i6 == 1) {
                this.mCarAirState.bOutCircleOn = true;
            } else if (i6 != 2 && i6 == 3) {
                this.mCarAirState.bOutCircleOn = false;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        }
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bMaxFrontOn = false;
            this.mCarAirState.bHuaFenOn = false;
            this.mCarAirState.bAcMax = false;
            this.mCarAirState.bDualOn = false;
            this.mCarAirState.bAcOn = false;
            this.mCarAirState.bSmallAutoOn = false;
            this.mCarAirState.bFunDirectHead = false;
            this.mCarAirState.bFunDirectLevel = false;
            this.mCarAirState.bFunDirectFoot = false;
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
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
            message.what = RichanCan.MSG_REFRESH_COMPASS;
            RichanCan.this.mHandler.sendMessage(message);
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

    public void setCarLanguageXP() {
        byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 2, 49, 0};
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        String lowerCase = locale.getCountry().toLowerCase();
        Log.i(TAG, "language = " + language);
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
        SendCmdLstToCanbus(bArr);
    }

    public void setCarLanguageRZC() {
        byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 2, 49, 0};
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        String lowerCase = locale.getCountry().toLowerCase();
        Log.i(TAG, "language = " + language);
        if ("zh".equals(language)) {
            if ("cn".equals(lowerCase)) {
                bArr[3] = EventUtils.MCU_KEY_CAR_Gauges;
            } else if ("tw".equals(lowerCase)) {
                bArr[3] = -119;
            }
        } else if ("en".equals(language)) {
            bArr[3] = -115;
        } else if ("pt".equals(language)) {
            bArr[3] = -122;
        } else if ("fr".equals(language)) {
            bArr[3] = EventUtils.CMD_DISC_AUTO_IN;
        } else if ("de".equals(language)) {
            bArr[3] = -124;
        } else if ("ru".equals(language)) {
            bArr[3] = EventUtils.MCU_KEY_CAR_INDEX8;
        } else if ("tr".equals(language)) {
            bArr[3] = -111;
        } else if ("es".equals(language)) {
            bArr[3] = -127;
        } else if ("fa".equals(language)) {
            bArr[3] = -108;
        } else if ("it".equals(language)) {
            bArr[3] = -123;
        } else {
            bArr[3] = 1;
        }
        SendCmdLstToCanbus(bArr);
    }

    public void OnStartActivity() {
        int i;
        int i2 = this.mCarType;
        if (i2 == 178 || ((((i = this.mAirSupplierID) == 4 || i == 12) && (i2 == 28 || i2 == 29)) || i2 == 179)) {
            EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.RICHAN_CAR_CLASS_NAME);
        }
    }
}
