package com.szchoiceway.canbus.Bentley;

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
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.szchoiceway.CarAirClickWithVoice;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.CanbusRecDataService;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.MultipleUtils;
import com.szchoiceway.view.GPSMonitor;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class BentleyXBSCan extends View implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener, CanbusRecDataService.OnCanProcessCmd {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_AMPLFIER_INFO = 23;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_CD_INFO_CMD = 86;
    public static final byte CAN_CAR_CONTROL_INFO_CMD = 64;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_MSG_MILE_INFO_CMD = 82;
    public static final byte CAN_MSG_SUSPENSION_INFO_CMD = 83;
    public static final byte CAN_MSG_TPMS_INFO_CMD = 84;
    public static final byte CAN_REAR_AIR_INFO_CMD = 81;
    public static final byte CAN_REAR_MEDIA_INFO_CMD = 87;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final int MSG_REFRESH_COMPASS = 4167;
    private static final int MSG_START_ANIM_CAR_EVENT = 4168;
    private static final int MSG_START_ANIM_EVENT = 4169;
    private static final int MSG_STOP_ANIM_EVENT = 4170;
    protected static final String TAG = "BentleyXBSCan";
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
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4160;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_BT_STATUS_EVT = 4148;
    private static final int WHAT_SEND_CAN_MAIL_VOL_EVT = 4149;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private static boolean bFirstPowerOn = true;
    private static boolean bFirstRecAir = true;
    private static int g_byKeyVal;
    private static int iCAN_RECE_BUTTON_FLAG;
    private static int iCanCar_button;
    private static CanApp mApp;
    private static int m_iWheelTrackData;
    private static byte[] m_stBackRadarInfoOld;
    private static byte[] m_stHeadRadarInfoOld;
    public static byte mbyDoorData;
    public static byte mbyDoorDataOld;
    public static byte mbyTurnRightData;
    public static byte mbyTurnRightDataOld;
    private static int receive_can_key_time;
    private boolean bAccAnimStatus;
    private boolean bFunFootOld;
    private boolean bFunHeadOld;
    private boolean bFunLevelOld;
    private boolean bYouTaiCar;
    ByteBuffer bufArray;
    byte byEngineSpeedH;
    byte byEngineSpeedL;
    private byte byMuteData;
    int downUpState;
    private int iBackCarStatusOld;
    private int iCarAirDuration;
    int iCarSpeed;
    int iOutsideTmpBK;
    public int[] iRadarArray;
    private int iRecAirDate0x55Length;
    private int mAirSupplierID;
    private AnimationDrawable mAnimAirBlowDrawable;
    private AnimationDrawable mAnimCarDrawable;
    private int mBTConnectOldState;
    private int mBTConnectState;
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
    private GPSMonitor mGPSMonitor;
    private Handler mHandler;
    private int mHeight;
    private boolean mIsCarAirShow;
    private boolean mIsSpeakingMode;
    private boolean mIsXFYCanBox;
    private int mLogoType;
    protected SysInforModule mModel;
    private boolean mMuteState;
    private View.OnTouchListener mMyTouchEvt;
    private boolean mNightMode;
    private float mPosX;
    private float mPosY;
    protected Handler mProcessHandler;
    private SysProviderOpt mProvider;
    private byte[] mRecAirDataOld;
    private int mRetractPos;
    int mScreenHeight;
    int mScreenWidth;
    private int mSystemTitleHeight;
    private SparseArray<View> mSysuiBtnList;
    private String mTopActClassName;
    private int mUINumber;
    private VWClickEvent mVWClickEvt;
    private int mWidth;
    int mX;
    int mXpos;
    int mY;
    int mYpos;
    protected boolean mbExitRecThread;
    private boolean mbTmpUnitC;
    private int miValidMode;
    private ImageView mimgCarAirAmin;
    private ImageView mimgCarAirBlowAmin;
    RelativeLayout mlytHighLanderRearAir;
    private WindowManager wm;
    private WindowManager.LayoutParams wmCarAirParams;
    private static Object mObject = new Object();
    private static byte[] mAirData = new byte[10];
    private static byte[] m_stBackRadarInfo = new byte[4];
    private static byte[] m_stHeadRadarInfo = new byte[4];
    private static byte[] mAirDataold = new byte[10];
    private static byte[] mAirRearData = new byte[9];
    private static byte[] mAirRearDataold = new byte[9];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();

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

    static /* synthetic */ int access$1608() {
        int i = receive_can_key_time;
        receive_can_key_time = i + 1;
        return i;
    }

    public BentleyXBSCan(Context context) {
        super(context);
        this.mSysuiBtnList = new SparseArray<>();
        this.mTopActClassName = "";
        this.mBTConnectState = 0;
        this.mBTConnectOldState = 0;
        this.mIsSpeakingMode = false;
        this.mModel = new SysInforModule();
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
        this.mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
        this.mProvider = null;
        this.mCarType = 0;
        this.mCustomerType = 0;
        this.mRetractPos = 0;
        this.mLogoType = 0;
        this.mCarYear = 0;
        this.byMuteData = (byte) 0;
        this.mMuteState = false;
        this.miValidMode = 0;
        this.mVWClickEvt = new VWClickEvent();
        this.mBtnDelLongClick = null;
        this.mAirSupplierID = 0;
        this.iRadarArray = new int[7];
        this.mIsXFYCanBox = false;
        this.bYouTaiCar = false;
        this.iBackCarStatusOld = 0;
        this.mbTmpUnitC = true;
        this.mCarAirState = CarAirState.getCarAirStateInstance();
        this.mUINumber = 0;
        this.mlytHighLanderRearAir = null;
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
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
        this.mMyTouchEvt = new View.OnTouchListener() { // from class: com.szchoiceway.canbus.Bentley.BentleyXBSCan.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                int action = event.getAction();
                if (action == 0) {
                    BentleyXBSCan.this.mPosX = event.getX();
                    BentleyXBSCan.this.mPosY = event.getY();
                    return false;
                }
                if (action != 1) {
                    if (action != 2) {
                        return false;
                    }
                    BentleyXBSCan.this.mCurPosX = event.getX();
                    BentleyXBSCan.this.mCurPosY = event.getY();
                    return false;
                }
                BentleyXBSCan.this.mCurPosX = event.getX();
                BentleyXBSCan.this.mCurPosY = event.getY();
                Log.i(BentleyXBSCan.TAG, "mCarAirView mCurPosX = " + BentleyXBSCan.this.mCurPosX + ", mCurPosY = " + BentleyXBSCan.this.mCurPosY);
                if (BentleyXBSCan.this.mCurPosY - BentleyXBSCan.this.mPosY > 0.0f && Math.abs(BentleyXBSCan.this.mCurPosY - BentleyXBSCan.this.mPosY) > 250.0f) {
                    Log.i(BentleyXBSCan.TAG, "向下滑動");
                    if (!BentleyXBSCan.this.mIsCarAirShow) {
                        return false;
                    }
                    BentleyXBSCan.this.mHandler.removeMessages(4097);
                    BentleyXBSCan.this.mHandler.sendEmptyMessageDelayed(4097, 0L);
                    return false;
                }
                if (BentleyXBSCan.this.mCurPosY - BentleyXBSCan.this.mPosY < 0.0f && Math.abs(BentleyXBSCan.this.mCurPosY - BentleyXBSCan.this.mPosY) > 250.0f) {
                    Log.i(BentleyXBSCan.TAG, "向上滑动");
                    return false;
                }
                if (BentleyXBSCan.this.mCurPosX - BentleyXBSCan.this.mPosX > 0.0f && Math.abs(BentleyXBSCan.this.mCurPosX - BentleyXBSCan.this.mPosX) > 250.0f) {
                    Log.i(BentleyXBSCan.TAG, "向右滑动");
                    return false;
                }
                if (BentleyXBSCan.this.mCurPosX - BentleyXBSCan.this.mPosX >= 0.0f || Math.abs(BentleyXBSCan.this.mCurPosX - BentleyXBSCan.this.mPosX) <= 250.0f) {
                    return false;
                }
                Log.i(BentleyXBSCan.TAG, "向左滑动");
                return false;
            }
        };
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Bentley.BentleyXBSCan.4
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    if (messageObtainMessage.arg2 == 1) {
                        BentleyXBSCan.this.sendBuickCarKey(msg.arg1, (byte) 2);
                    } else {
                        BentleyXBSCan.this.sendBuickAirkey(msg.arg1, (byte) 2);
                    }
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                }
                if (i == BentleyXBSCan.WHAT_HIDE_AIR_WND) {
                    Log.i(BentleyXBSCan.TAG, "Hide Air Wnd");
                    return;
                }
                if (i == BentleyXBSCan.WHAT_CAN_CAR_CONSOLE_EVT) {
                    BentleyXBSCan.this.OnStartActivity();
                    return;
                }
                if (i == 4160) {
                    BentleyXBSCan.this.sendSysRTCTimerToCan();
                    BentleyXBSCan.this.mHandler.removeMessages(4160);
                    BentleyXBSCan.this.mHandler.sendEmptyMessageDelayed(4160, 1000L);
                    return;
                }
                if (i == 4096) {
                    BentleyXBSCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4097) {
                    Log.i(BentleyXBSCan.TAG, "WHAT_AUTO_EXIT");
                    BentleyXBSCan.this.hideCarAirWnd();
                    return;
                }
                if (i == 4099) {
                    BentleyXBSCan.this.showCarAirWnd();
                    return;
                }
                if (i == 4100) {
                    BentleyXBSCan.this.checkTopActivtyChange();
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BentleyXBSCan.mbyDoorData);
                    BentleyXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    BentleyXBSCan.this.sendQToCan((byte) 48);
                    BentleyXBSCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i == BentleyXBSCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    try {
                        if (BentleyXBSCan.mApp != null && BentleyXBSCan.mApp.getEvtService() != null && BentleyXBSCan.mApp.getEvtService().IsBackCarConneted()) {
                            BentleyXBSCan.this.sendQToCan((byte) 41);
                        }
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                    BentleyXBSCan.this.mHandler.removeMessages(BentleyXBSCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                    BentleyXBSCan.this.mHandler.sendEmptyMessageDelayed(BentleyXBSCan.WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
                    if (BentleyXBSCan.bFirstPowerOn) {
                        boolean unused = BentleyXBSCan.bFirstPowerOn = false;
                        BentleyXBSCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                        BentleyXBSCan.this.sendQToCan((byte) 48);
                        BentleyXBSCan.this.sendQToCan((byte) 33);
                        BentleyXBSCan.this.sendQToCan((byte) 81);
                        BentleyXBSCan.this.sendQToCan((byte) 23);
                    }
                    BentleyXBSCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 1, 1});
                    return;
                }
                switch (i) {
                    case BentleyXBSCan.MSG_REFRESH_COMPASS /* 4167 */:
                        double dDoubleValue = ((Double) msg.obj).doubleValue();
                        byte[] bArr = {-55, 2, 0, 0};
                        if (dDoubleValue == 0.0d || dDoubleValue == 360.0d) {
                            bArr[2] = 0;
                        } else if (dDoubleValue > 0.0d && dDoubleValue < 90.0d) {
                            bArr[2] = 8;
                        } else if (dDoubleValue == 90.0d) {
                            bArr[2] = 16;
                        } else if (dDoubleValue > 90.0d && dDoubleValue < 180.0d) {
                            bArr[2] = 24;
                        } else if (dDoubleValue == 180.0d) {
                            bArr[2] = 32;
                        } else if (dDoubleValue > 180.0d && dDoubleValue < 270.0d) {
                            bArr[2] = 40;
                        } else if (dDoubleValue == 270.0d) {
                            bArr[2] = 48;
                        } else if (dDoubleValue > 270.0d && dDoubleValue < 360.0d) {
                            bArr[2] = 56;
                        }
                        BentleyXBSCan.this.SendCmdLstToCanbus(bArr);
                        break;
                    case 4168:
                        if (BentleyXBSCan.this.mAnimCarDrawable != null && !BentleyXBSCan.this.mAnimCarDrawable.isRunning() && BentleyXBSCan.this.bAccAnimStatus) {
                            BentleyXBSCan.this.bAccAnimStatus = false;
                            BentleyXBSCan.this.mAnimCarDrawable.start();
                            BentleyXBSCan bentleyXBSCan = BentleyXBSCan.this;
                            bentleyXBSCan.setAirWindModeAnimStart(bentleyXBSCan.iCarAirDuration);
                            break;
                        }
                        break;
                    case 4169:
                        if (BentleyXBSCan.this.mAnimCarDrawable != null && BentleyXBSCan.this.mAnimCarDrawable.isRunning()) {
                            BentleyXBSCan.this.mAnimCarDrawable.stop();
                            BentleyXBSCan.this.mAnimCarDrawable = null;
                        }
                        if (BentleyXBSCan.this.mCarAirState.bFunDirectLevel || BentleyXBSCan.this.mCarAirState.bFunDirectHead || BentleyXBSCan.this.mCarAirState.bFunDirectFoot) {
                            if (BentleyXBSCan.this.mimgCarAirBlowAmin != null) {
                                BentleyXBSCan.this.mimgCarAirBlowAmin.setVisibility(0);
                            }
                            if (BentleyXBSCan.this.mAnimAirBlowDrawable != null && !BentleyXBSCan.this.mAnimAirBlowDrawable.isRunning()) {
                                BentleyXBSCan.this.mAnimAirBlowDrawable.start();
                            }
                        } else if (BentleyXBSCan.this.mimgCarAirBlowAmin != null) {
                            BentleyXBSCan.this.mimgCarAirBlowAmin.setVisibility(8);
                        }
                        removeMessages(4170);
                        sendEmptyMessageDelayed(4170, 3000L);
                        break;
                    case 4170:
                        if (BentleyXBSCan.this.mAnimAirBlowDrawable != null && BentleyXBSCan.this.mAnimAirBlowDrawable.isRunning()) {
                            BentleyXBSCan.this.mAnimAirBlowDrawable.stop();
                            break;
                        }
                        break;
                }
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
        this.bYouTaiCar = this.mProvider.getRecordBoolean("Sys_YouTai_Car_Set", this.bYouTaiCar);
        this.mUINumber = mApp.getmUINumber();
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 10;
        iArr[2] = 30;
        iArr[3] = 50;
        iArr[4] = 70;
        iArr[5] = 90;
        iArr[6] = 110;
        this.mSystemTitleHeight = mApp.getStatusBarHeight();
        this.mCarAirClickWithVoice = new CarAirClickWithVoice(this.mContext);
        CanbusRecDataService.setOnCanProcessCmd(this);
        startProcessCmdThread();
        registerReceiver();
        initCarAirWnd();
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4160, 2000L);
        this.mConfiguration = new Configuration(this.mContext.getResources().getConfiguration());
        GPSMonitors gPSMonitors = new GPSMonitors();
        this.mGPSMonitor = gPSMonitors;
        gPSMonitors.GPSMonitor(this.mContext);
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
            SendCmdLstToCanbus(new byte[]{-127, 1, 1});
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            return;
        }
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
        }
    }

    private void initCarAirWnd() {
        MultipleUtils.setCustomDensity(null, getResources(), 1);
        this.mNightMode = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        Log.i(TAG, "init mUINumber: " + this.mUINumber + ", mNightMode = " + this.mNightMode);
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
        Log.i(TAG, "mWidth = " + this.mWidth + ", mHeight = " + this.mHeight);
        View viewInflate = View.inflate(this.mContext, R.layout.zxw_air_bentley_xbs, null);
        this.mCarAirView = viewInflate;
        viewInflate.setFocusable(true);
        this.mCarAirView.setFocusableInTouchMode(true);
        this.mCarAirView.requestFocus();
        this.mCarAirView.setOnKeyListener(new View.OnKeyListener() { // from class: com.szchoiceway.canbus.Bentley.BentleyXBSCan.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (keyCode != 4) {
                    return true;
                }
                BentleyXBSCan.this.mHandler.sendEmptyMessage(4097);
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
        Log.i(TAG, "initQijunView");
        View view = this.mCarAirView;
        if (view == null) {
            return;
        }
        this.mlytHighLanderRearAir = (RelativeLayout) view.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnRearLock, R.id.btnRightFWndDefrost, R.id.btnRightFanMid, R.id.btnRightFanDown, R.id.btnLeftSeatHot, R.id.btnRightSeatHot, R.id.btnManIcon, R.id.btnLeftAuto, R.id.btnRightAuto, R.id.btnRearAir, R.id.btnExitRearAir, R.id.btnAQSInout, R.id.btnRest, R.id.btnRearFWndDefrost, R.id.btnRearFanMid, R.id.btnRearFanDown, R.id.btnRearRightFWndDefrost, R.id.btnRearRightFanMid, R.id.btnRearRightFanDown, R.id.btnRearLeftAuto, R.id.btnRearRightAuto, R.id.btnRearPower};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub, R.id.btnRearRightAirAdd, R.id.btnRearRightAirSub, R.id.btnRearFanSub, R.id.btnRearFanAdd, R.id.btnRearRightFanSub, R.id.btnRearRightFanAdd};
        for (int i = 0; i < 33; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mVWClickEvt);
            }
        }
        for (int i2 = 0; i2 < 14; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mVWClickEvt);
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
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (v.getId() == R.id.vwTouchHook) {
            this.mHandler.removeMessages(4097);
            this.mHandler.sendEmptyMessageDelayed(4097, 10000L);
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

    class VWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        VWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() != 0) {
                if (BentleyXBSCan.this.mBtnDelLongClick != null) {
                    return BentleyXBSCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                }
                return false;
            }
            if (BentleyXBSCan.this.mBtnDelLongClick != null) {
                BentleyXBSCan.this.mBtnDelLongClick.exitThread();
                BentleyXBSCan.this.mBtnDelLongClick = null;
            }
            BentleyXBSCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
            BentleyXBSCan.this.mBtnDelLongClick.setView(v, this, this);
            BentleyXBSCan.this.mBtnDelLongClick.start();
            BentleyXBSCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            int id = v.getId();
            switch (id) {
                case R.id.btnAC /* -1609955064 */:
                    BentleyXBSCan.this.sendVWAirKey(1);
                    break;
                case R.id.btnAQSInout /* -1609955060 */:
                    BentleyXBSCan.this.sendVWAirKey(37);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    BentleyXBSCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    BentleyXBSCan.this.sendVWAirKey(3);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    BentleyXBSCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (BentleyXBSCan.this.mlytHighLanderRearAir != null) {
                        if (BentleyXBSCan.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            BentleyXBSCan.this.WgtSetShowHide(R.id.btnRearAir, false);
                            BentleyXBSCan.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                            BentleyXBSCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            BentleyXBSCan.this.WgtSetShowHide(R.id.layLeftFrontFanShow, false);
                            BentleyXBSCan.this.WgtSetShowHide(R.id.layRightFrontFanShow, false);
                            BentleyXBSCan.this.WgtSetShowHide(R.id.layFrontAutoShow, false);
                            BentleyXBSCan.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            BentleyXBSCan.this.WgtSetShowHide(R.id.btnRearAir, true);
                            BentleyXBSCan.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                            BentleyXBSCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            BentleyXBSCan.this.WgtSetShowHide(R.id.layLeftFrontFanShow, true);
                            BentleyXBSCan.this.WgtSetShowHide(R.id.layRightFrontFanShow, true);
                            BentleyXBSCan.this.WgtSetShowHide(R.id.layFrontAutoShow, true);
                            BentleyXBSCan.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    BentleyXBSCan.this.sendVWAirKey(11);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    BentleyXBSCan.this.sendVWAirKey(12);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    BentleyXBSCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    BentleyXBSCan.this.sendVWAirKey(7);
                    BentleyXBSCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    BentleyXBSCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    BentleyXBSCan.this.sendVWAirKey(14);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    BentleyXBSCan.this.sendVWAirKey(38);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    BentleyXBSCan.this.sendVWRearAirKey(16);
                    break;
                case R.id.btnRest /* -1609954491 */:
                    BentleyXBSCan.this.sendVWAirKey(36);
                    break;
                default:
                    switch (id) {
                        case R.id.btnFanAdd /* -1609954818 */:
                            BentleyXBSCan.this.sendVWAirKey(6);
                            BentleyXBSCan.this.setRotateAnimStart(R.id.btnFanAdd);
                            break;
                        case R.id.btnFanDown /* -1609954817 */:
                            BentleyXBSCan.this.sendVWAirKey(10);
                            break;
                        default:
                            switch (id) {
                                case R.id.btnLeftAirAdd /* -1609954741 */:
                                    if (BentleyXBSCan.this.bYouTaiCar) {
                                        BentleyXBSCan.this.sendVWAirKey(20);
                                    } else {
                                        BentleyXBSCan.this.sendVWAirKey(4);
                                    }
                                    break;
                                case R.id.btnLeftAirSub /* -1609954740 */:
                                    if (BentleyXBSCan.this.bYouTaiCar) {
                                        BentleyXBSCan.this.sendVWAirKey(21);
                                    } else {
                                        BentleyXBSCan.this.sendVWAirKey(5);
                                    }
                                    break;
                                case R.id.btnLeftAuto /* -1609954739 */:
                                    BentleyXBSCan.this.sendVWAirKey(2);
                                    break;
                                default:
                                    switch (id) {
                                        case R.id.btnRearFWndDefrost /* -1609954532 */:
                                            BentleyXBSCan.this.sendVWRearAirKey(11);
                                            break;
                                        case R.id.btnRearFanAdd /* -1609954531 */:
                                            BentleyXBSCan.this.sendVWRearAirKey(6);
                                            BentleyXBSCan.this.setRotateAnimStart(R.id.btnRearFanAdd);
                                            break;
                                        case R.id.btnRearFanDown /* -1609954530 */:
                                            BentleyXBSCan.this.sendVWRearAirKey(10);
                                            break;
                                        case R.id.btnRearFanMid /* -1609954529 */:
                                            BentleyXBSCan.this.sendVWRearAirKey(8);
                                            break;
                                        case R.id.btnRearFanSub /* -1609954528 */:
                                            BentleyXBSCan.this.sendVWRearAirKey(7);
                                            BentleyXBSCan.this.setRotateAnimStart(R.id.btnRearFanSub);
                                            break;
                                        default:
                                            switch (id) {
                                                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                                                    BentleyXBSCan.this.sendVWRearAirKey(4);
                                                    break;
                                                case R.id.btnRearLeftAirSub /* -1609954525 */:
                                                    BentleyXBSCan.this.sendVWRearAirKey(5);
                                                    break;
                                                case R.id.btnRearLeftAuto /* -1609954524 */:
                                                    BentleyXBSCan.this.sendVWRearAirKey(2);
                                                    break;
                                                default:
                                                    switch (id) {
                                                        case R.id.btnRearRightAirAdd /* -1609954513 */:
                                                            BentleyXBSCan.this.sendVWRearAirKey(20);
                                                            break;
                                                        case R.id.btnRearRightAirSub /* -1609954512 */:
                                                            BentleyXBSCan.this.sendVWRearAirKey(21);
                                                            break;
                                                        case R.id.btnRearRightAuto /* -1609954511 */:
                                                            BentleyXBSCan.this.sendVWRearAirKey(32);
                                                            break;
                                                        case R.id.btnRearRightFWndDefrost /* -1609954510 */:
                                                            BentleyXBSCan.this.sendVWRearAirKey(35);
                                                            break;
                                                        case R.id.btnRearRightFanAdd /* -1609954509 */:
                                                            BentleyXBSCan.this.sendVWRearAirKey(39);
                                                            BentleyXBSCan.this.setRotateAnimStart(R.id.btnRearRightFanAdd);
                                                            break;
                                                        case R.id.btnRearRightFanDown /* -1609954508 */:
                                                            BentleyXBSCan.this.sendVWRearAirKey(34);
                                                            break;
                                                        case R.id.btnRearRightFanMid /* -1609954507 */:
                                                            BentleyXBSCan.this.sendVWRearAirKey(33);
                                                            break;
                                                        case R.id.btnRearRightFanSub /* -1609954506 */:
                                                            BentleyXBSCan.this.sendVWRearAirKey(40);
                                                            BentleyXBSCan.this.setRotateAnimStart(R.id.btnRearRightFanSub);
                                                            break;
                                                        default:
                                                            switch (id) {
                                                                case R.id.btnRightAirAdd /* -1609954486 */:
                                                                    if (BentleyXBSCan.this.bYouTaiCar) {
                                                                        BentleyXBSCan.this.sendVWAirKey(4);
                                                                    } else {
                                                                        BentleyXBSCan.this.sendVWAirKey(20);
                                                                    }
                                                                    break;
                                                                case R.id.btnRightAirSub /* -1609954485 */:
                                                                    if (BentleyXBSCan.this.bYouTaiCar) {
                                                                        BentleyXBSCan.this.sendVWAirKey(5);
                                                                    } else {
                                                                        BentleyXBSCan.this.sendVWAirKey(21);
                                                                    }
                                                                    break;
                                                                case R.id.btnRightAuto /* -1609954484 */:
                                                                    BentleyXBSCan.this.sendVWAirKey(32);
                                                                    break;
                                                                case R.id.btnRightFWndDefrost /* -1609954483 */:
                                                                    BentleyXBSCan.this.sendVWAirKey(35);
                                                                    break;
                                                                default:
                                                                    switch (id) {
                                                                        case R.id.btnRightFanDown /* -1609954481 */:
                                                                            BentleyXBSCan.this.sendVWAirKey(34);
                                                                            break;
                                                                        case R.id.btnRightFanMid /* -1609954480 */:
                                                                            BentleyXBSCan.this.sendVWAirKey(33);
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
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    BentleyXBSCan.this.sendVWAirKey(20);
                    BentleyXBSCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    BentleyXBSCan.this.sendVWAirKey(21);
                    BentleyXBSCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (BentleyXBSCan.this.bYouTaiCar) {
                        BentleyXBSCan.this.sendVWAirKey(11);
                    } else {
                        BentleyXBSCan.this.sendVWAirKey(9);
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if (BentleyXBSCan.this.bYouTaiCar) {
                        BentleyXBSCan.this.sendVWAirKey(12);
                    } else {
                        BentleyXBSCan.this.sendVWAirKey(10);
                    }
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (BentleyXBSCan.this.bYouTaiCar) {
                        BentleyXBSCan.this.sendVWAirKey(9);
                    } else {
                        BentleyXBSCan.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (BentleyXBSCan.this.bYouTaiCar) {
                        BentleyXBSCan.this.sendVWAirKey(10);
                    } else {
                        BentleyXBSCan.this.sendVWAirKey(12);
                    }
                    break;
            }
            return false;
        }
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
            mApp.getEvtService().sendCanbusData(bArr);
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
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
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
            SendCmdLstToCanbus(new byte[]{-64, 8, 8, 19, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 11) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 8, 19, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 6) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 5, 64, 0, 0, 0, 0, 0, 0});
        } else if (iMode == 7) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 11, 48, 0, 0, 0, 0, 0, 0});
        } else {
            if (iMode == 17) {
                return;
            }
            SendCmdLstToCanbus(new byte[]{-64, 8, 7, 48, 0, 0, 0, 0, 0, 0});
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
                this.mAnimCarDrawable = null;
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

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    public void sendVWAirKey(int key) {
        Log.i(TAG, "sendVWAirKey: " + key);
        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 1, (byte) (key & 255)});
    }

    public void sendVWRearAirKey(int key) {
        Log.i(TAG, "sendVWRearAirKey: " + key);
        SendCmdLstToCanbus(new byte[]{-53, 1, (byte) (key & 255)});
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                BentleyXBSCan.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                try {
                    if (BentleyXBSCan.mApp == null || BentleyXBSCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode = BentleyXBSCan.mApp.getEvtService().getValidMode();
                    if (validMode == 11 || validMode == 10) {
                        int validCurTrack = BentleyXBSCan.mApp.getEvtService().getValidCurTrack() + 1;
                        int validTotTrack = BentleyXBSCan.mApp.getEvtService().getValidTotTrack();
                        int secFromPosition = BentleyXBSCan.this.getSecFromPosition(BentleyXBSCan.mApp.getEvtService().getValidCurTime());
                        int minFromPosition = BentleyXBSCan.this.getMinFromPosition(BentleyXBSCan.mApp.getEvtService().getValidCurTime());
                        byte[] bArr = {-64, 8, 8, 19, 0, 0, 0, 0, 0, 0};
                        bArr[4] = (byte) (validCurTrack & 255);
                        bArr[5] = (byte) ((validCurTrack >> 8) & 255);
                        bArr[6] = (byte) (validTotTrack & 255);
                        bArr[7] = (byte) ((validTotTrack >> 8) & 255);
                        bArr[8] = (byte) minFromPosition;
                        bArr[9] = (byte) secFromPosition;
                        BentleyXBSCan.this.SendCmdLstToCanbus(bArr);
                        return;
                    }
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BentleyXBSCan.mApp == null || BentleyXBSCan.mApp.getEvtService() == null) {
                        return;
                    }
                    BentleyXBSCan.this.miValidMode = BentleyXBSCan.mApp.getEvtService().getValidMode();
                    Log.i(BentleyXBSCan.TAG, "****iValidMode**** == " + BentleyXBSCan.this.miValidMode);
                    BentleyXBSCan bentleyXBSCan = BentleyXBSCan.this;
                    bentleyXBSCan.SendModeInfo(bentleyXBSCan.miValidMode);
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(BentleyXBSCan.TAG, "onReceive WHAT_SHOW_WND");
                BentleyXBSCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                BentleyXBSCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                BentleyXBSCan.this.mHandler.sendEmptyMessage(4102);
                if (BentleyXBSCan.this.mBTConnectOldState != BentleyXBSCan.this.mBTConnectState) {
                    BentleyXBSCan bentleyXBSCan2 = BentleyXBSCan.this;
                    bentleyXBSCan2.mBTConnectOldState = bentleyXBSCan2.mBTConnectState;
                    if (BentleyXBSCan.this.mBTConnectState == 3) {
                        try {
                            if (BentleyXBSCan.mApp == null || BentleyXBSCan.mApp.getEvtService() == null) {
                                return;
                            }
                            BentleyXBSCan.this.miValidMode = BentleyXBSCan.mApp.getEvtService().getValidMode();
                            Log.i(BentleyXBSCan.TAG, "****mBTConnectState**** == " + BentleyXBSCan.this.mBTConnectState);
                            Log.i(BentleyXBSCan.TAG, "****miValidMode**** == " + BentleyXBSCan.this.miValidMode);
                            BentleyXBSCan bentleyXBSCan3 = BentleyXBSCan.this;
                            bentleyXBSCan3.SendModeInfo(bentleyXBSCan3.miValidMode);
                        } catch (RemoteException e3) {
                            e3.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Bentley.BentleyXBSCan.3
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    BentleyXBSCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Bentley.BentleyXBSCan.3.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                BentleyXBSCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            BentleyXBSCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(BentleyXBSCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 23) {
                                OnHandleAmplifierCmd(bydata);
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
                            if (b == 64) {
                                OnHandleCanControlCmd(bydata);
                                return;
                            }
                            if (b == 86) {
                                OnHandleCanCarCDInfoCmd(bydata);
                                return;
                            }
                            if (b != 87) {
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
                                            case 81:
                                                OnHandleCanRearAirCmd(bydata);
                                                break;
                                            case 82:
                                                OnHandleCanMileInfoCmd(bydata);
                                                break;
                                            case 83:
                                                OnHandleCanSuspensionInfoCmd(bydata);
                                                break;
                                            case 84:
                                                OnHandleCanTpmsInfoCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanRearMediaInfoCmd(bydata);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                int unused = BentleyXBSCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused2 = BentleyXBSCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused3 = BentleyXBSCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(BentleyXBSCan.TAG, "iCanCar_button == " + BentleyXBSCan.iCanCar_button);
                                    int unused4 = BentleyXBSCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused5 = BentleyXBSCan.receive_can_key_time = 0;
                                if (BentleyXBSCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused6 = BentleyXBSCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BentleyXBSCan.iCanCar_button <= 255) {
                                        if (BentleyXBSCan.iCanCar_button == 1) {
                                            int unused7 = BentleyXBSCan.g_byKeyVal = 18;
                                        } else if (BentleyXBSCan.iCanCar_button == 2) {
                                            int unused8 = BentleyXBSCan.g_byKeyVal = 19;
                                        } else if (BentleyXBSCan.iCanCar_button == 3) {
                                            int unused9 = BentleyXBSCan.g_byKeyVal = 2;
                                        } else if (BentleyXBSCan.iCanCar_button == 4) {
                                            int unused10 = BentleyXBSCan.g_byKeyVal = 3;
                                        } else if (BentleyXBSCan.iCanCar_button == 5) {
                                            int unused11 = BentleyXBSCan.g_byKeyVal = 23;
                                        } else if (BentleyXBSCan.iCanCar_button == 6) {
                                            int unused12 = BentleyXBSCan.g_byKeyVal = 17;
                                        } else if (BentleyXBSCan.iCanCar_button == 7) {
                                            int unused13 = BentleyXBSCan.g_byKeyVal = 16;
                                        } else if (BentleyXBSCan.iCanCar_button == 8) {
                                            int unused14 = BentleyXBSCan.g_byKeyVal = 116;
                                        } else if (BentleyXBSCan.iCanCar_button == 9) {
                                            int unused15 = BentleyXBSCan.g_byKeyVal = 23;
                                        } else if (BentleyXBSCan.iCanCar_button == 10) {
                                            int unused16 = BentleyXBSCan.g_byKeyVal = 22;
                                        } else if (BentleyXBSCan.iCanCar_button == 18) {
                                            int unused17 = BentleyXBSCan.g_byKeyVal = 6;
                                        }
                                        int unused18 = BentleyXBSCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BentleyXBSCan.access$1608();
                                if (BentleyXBSCan.iCanCar_button == 1) {
                                    int unused19 = BentleyXBSCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused20 = BentleyXBSCan.g_byKeyVal = 18;
                                } else if (BentleyXBSCan.iCanCar_button == 2) {
                                    int unused21 = BentleyXBSCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused22 = BentleyXBSCan.g_byKeyVal = 19;
                                } else if (BentleyXBSCan.iCanCar_button == 3) {
                                    if (BentleyXBSCan.receive_can_key_time == 3) {
                                        int unused23 = BentleyXBSCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused24 = BentleyXBSCan.g_byKeyVal = 7;
                                    }
                                } else if (BentleyXBSCan.iCanCar_button == 4) {
                                    if (BentleyXBSCan.receive_can_key_time == 3) {
                                        int unused25 = BentleyXBSCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused26 = BentleyXBSCan.g_byKeyVal = 8;
                                    }
                                } else {
                                    int unused27 = BentleyXBSCan.g_byKeyVal = 0;
                                }
                            }
                            if (BentleyXBSCan.iCAN_RECE_BUTTON_FLAG != 0 || BentleyXBSCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(BentleyXBSCan.TAG, "Can key Num == " + BentleyXBSCan.g_byKeyVal);
                            if (BentleyXBSCan.mApp != null) {
                                BentleyXBSCan.sendBroadcastCanKeyExtra(BentleyXBSCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BentleyXBSCan.g_byKeyVal);
                            }
                            int unused28 = BentleyXBSCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(BentleyXBSCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 10) {
                                return;
                            }
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                BentleyXBSCan.this.mCarAirState.bAirOn = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                BentleyXBSCan.this.mCarAirState.bAcOn = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                BentleyXBSCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                BentleyXBSCan.this.mCarAirState.bRightAuto = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bRightAuto = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                BentleyXBSCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                BentleyXBSCan.this.mCarAirState.bDualOn = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                BentleyXBSCan.this.mCarAirState.bAQSInCircle = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bAQSInCircle = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                BentleyXBSCan.this.mCarAirState.bRearLock = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                BentleyXBSCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                BentleyXBSCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                BentleyXBSCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            BentleyXBSCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            BentleyXBSCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            setAirTemp(bydata[5] & 255, bydata[6] & 255);
                            if ((bydata[7] & 128) > 0) {
                                BentleyXBSCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                BentleyXBSCan.this.mCarAirState.bRearOn = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                BentleyXBSCan.this.mCarAirState.bRest = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bRest = false;
                            }
                            if ((bydata[9] & 128) > 0) {
                                BentleyXBSCan.this.mCarAirState.bFunDirectHead_Right = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bFunDirectHead_Right = false;
                            }
                            if ((bydata[9] & 64) > 0) {
                                BentleyXBSCan.this.mCarAirState.bFunDirectLevel_Right = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bFunDirectLevel_Right = false;
                            }
                            if ((bydata[9] & 32) > 0) {
                                BentleyXBSCan.this.mCarAirState.bFunDirectFoot_Right = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bFunDirectFoot_Right = false;
                            }
                            if (!BentleyXBSCan.this.mCarAirState.bAirOn) {
                                BentleyXBSCan.this.mCarAirState.m_byRighTemp = "";
                                BentleyXBSCan.this.mCarAirState.m_byLeftTemp = "";
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, BentleyXBSCan.mAirDataold, 0, 10);
                            if (Arrays.equals(BentleyXBSCan.mAirData, BentleyXBSCan.mAirDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(BentleyXBSCan.mAirDataold, 0, BentleyXBSCan.mAirData, 0, 10);
                            }
                            if (z) {
                                BentleyXBSCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, BentleyXBSCan.this.mCarAirState);
                                BentleyXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void setAirTemp(int iLeft, int iRight) {
                            String string;
                            String string2;
                            int i = BentleyXBSCan.this.bYouTaiCar ? iRight : iLeft;
                            if (i == 0) {
                                string = BentleyXBSCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (i == 255) {
                                string = BentleyXBSCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = BentleyXBSCan.this.mCarAirState.m_byTempUnit == 1 ? i + "°F" : (((double) i) * 0.5d) + "°C";
                            }
                            if (BentleyXBSCan.this.mCarAirState.m_byTempUnit == 0) {
                                string = EventUtils.LoadTempText(BentleyXBSCan.mApp.getApplicationContext(), string, BentleyXBSCan.this.mbTmpUnitC);
                            }
                            BentleyXBSCan.this.mCarAirState.m_byLeftTemp = string;
                            if (!BentleyXBSCan.this.bYouTaiCar) {
                                iLeft = iRight;
                            }
                            if (iLeft == 0) {
                                string2 = BentleyXBSCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft == 255) {
                                string2 = BentleyXBSCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = BentleyXBSCan.this.mCarAirState.m_byTempUnit == 1 ? iLeft + "°F" : (((double) iLeft) * 0.5d) + "°C";
                            }
                            if (BentleyXBSCan.this.mCarAirState.m_byTempUnit == 0) {
                                string2 = EventUtils.LoadTempText(BentleyXBSCan.mApp.getApplicationContext(), string2, BentleyXBSCan.this.mbTmpUnitC);
                            }
                            BentleyXBSCan.this.mCarAirState.m_byRighTemp = string2;
                        }

                        public void OnHandleCanRearAirCmd(byte[] bydata) {
                            Log.i(BentleyXBSCan.TAG, "******OnHandleCanRearAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                BentleyXBSCan.this.mCarAirState.bRearAirOn = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bRearAirOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                BentleyXBSCan.this.mCarAirState.bRearRightAuto = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bRearRightAuto = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                BentleyXBSCan.this.mCarAirState.bRearAutoOn = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bRearAutoOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                BentleyXBSCan.this.mCarAirState.bRearFunDirectHead = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bRearFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                BentleyXBSCan.this.mCarAirState.bRearFunDirectLevel = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bRearFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                BentleyXBSCan.this.mCarAirState.bRearFunDirectFoot = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bRearFunDirectFoot = false;
                            }
                            BentleyXBSCan.this.mCarAirState.byRearFunStrength = bydata[4] & 15;
                            BentleyXBSCan.this.mCarAirState.m_byRearTempUnit = bydata[6] & 1;
                            setRearAirTemp(bydata[5] & 255, bydata[8] & 255);
                            if ((bydata[7] & 128) > 0) {
                                BentleyXBSCan.this.mCarAirState.bRearFunDirectHead_Right = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bRearFunDirectHead_Right = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                BentleyXBSCan.this.mCarAirState.bRearFunDirectLevel_Right = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bRearFunDirectLevel_Right = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                BentleyXBSCan.this.mCarAirState.bRearFunDirectFoot_Right = true;
                            } else {
                                BentleyXBSCan.this.mCarAirState.bRearFunDirectFoot_Right = false;
                            }
                            BentleyXBSCan.this.mCarAirState.byRearFunStrength_Right = bydata[7] & 15;
                            ArrayCopyUtil.arraycopy(bydata, 0, BentleyXBSCan.mAirRearDataold, 0, 9);
                            if (Arrays.equals(BentleyXBSCan.mAirRearData, BentleyXBSCan.mAirRearDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(BentleyXBSCan.mAirRearDataold, 0, BentleyXBSCan.mAirRearData, 0, 9);
                            }
                            if (z) {
                                BentleyXBSCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, BentleyXBSCan.this.mCarAirState);
                                BentleyXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void setRearAirTemp(int iLeft, int iRight) {
                            String string;
                            String string2;
                            if (iLeft == 0) {
                                string = BentleyXBSCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft == 255) {
                                string = BentleyXBSCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = BentleyXBSCan.this.mCarAirState.m_byRearTempUnit == 1 ? iLeft + "°F" : (((double) iLeft) * 0.5d) + "°C";
                            }
                            if (BentleyXBSCan.this.mCarAirState.m_byRearTempUnit == 0) {
                                string = EventUtils.LoadTempText(BentleyXBSCan.mApp.getApplicationContext(), string, BentleyXBSCan.this.mbTmpUnitC);
                            }
                            BentleyXBSCan.this.mCarAirState.m_byRearLeftTemp = string;
                            if (iRight == 0) {
                                string2 = BentleyXBSCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRight == 255) {
                                string2 = BentleyXBSCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = BentleyXBSCan.this.mCarAirState.m_byRearTempUnit == 1 ? iRight + "°F" : (((double) iRight) * 0.5d) + "°C";
                            }
                            if (BentleyXBSCan.this.mCarAirState.m_byRearTempUnit == 0) {
                                string2 = EventUtils.LoadTempText(BentleyXBSCan.mApp.getApplicationContext(), string2, BentleyXBSCan.this.mbTmpUnitC);
                            }
                            BentleyXBSCan.this.mCarAirState.m_byRearRighTemp = string2;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(BentleyXBSCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BentleyXBSCan.mbyDoorData = (byte) (bydata[3] & 252);
                            if ((bydata[3] & 128) > 0) {
                                BentleyXBSCan.mbyDoorData = (byte) BentleyXBSCan.BIT_ON(BentleyXBSCan.mbyDoorData, 6);
                            } else {
                                BentleyXBSCan.mbyDoorData = (byte) BentleyXBSCan.BIT_OFF(BentleyXBSCan.mbyDoorData, 6);
                            }
                            if ((bydata[3] & 64) > 0) {
                                BentleyXBSCan.mbyDoorData = (byte) BentleyXBSCan.BIT_ON(BentleyXBSCan.mbyDoorData, 7);
                            } else {
                                BentleyXBSCan.mbyDoorData = (byte) BentleyXBSCan.BIT_OFF(BentleyXBSCan.mbyDoorData, 7);
                            }
                            if ((bydata[3] & 32) > 0) {
                                BentleyXBSCan.mbyDoorData = (byte) BentleyXBSCan.BIT_ON(BentleyXBSCan.mbyDoorData, 4);
                            } else {
                                BentleyXBSCan.mbyDoorData = (byte) BentleyXBSCan.BIT_OFF(BentleyXBSCan.mbyDoorData, 4);
                            }
                            if ((bydata[3] & 16) > 0) {
                                BentleyXBSCan.mbyDoorData = (byte) BentleyXBSCan.BIT_ON(BentleyXBSCan.mbyDoorData, 5);
                            } else {
                                BentleyXBSCan.mbyDoorData = (byte) BentleyXBSCan.BIT_OFF(BentleyXBSCan.mbyDoorData, 5);
                            }
                            if ((bydata[3] & 8) > 0) {
                                BentleyXBSCan.mbyDoorData = (byte) BentleyXBSCan.BIT_ON(BentleyXBSCan.mbyDoorData, 3);
                            } else {
                                BentleyXBSCan.mbyDoorData = (byte) BentleyXBSCan.BIT_OFF(BentleyXBSCan.mbyDoorData, 3);
                            }
                            if ((bydata[3] & 4) > 0) {
                                BentleyXBSCan.mbyDoorData = (byte) BentleyXBSCan.BIT_ON(BentleyXBSCan.mbyDoorData, 2);
                            } else {
                                BentleyXBSCan.mbyDoorData = (byte) BentleyXBSCan.BIT_OFF(BentleyXBSCan.mbyDoorData, 2);
                            }
                            Log.i(BentleyXBSCan.TAG, "mbyDoorData: " + ((int) BentleyXBSCan.mbyDoorData));
                            if (BentleyXBSCan.mbyDoorDataOld != BentleyXBSCan.mbyDoorData) {
                                BentleyXBSCan.mbyDoorDataOld = BentleyXBSCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BentleyXBSCan.mbyDoorData);
                                BentleyXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            int unused = BentleyXBSCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BentleyXBSCan.m_iWheelTrackData & 32767;
                            if ((BentleyXBSCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BentleyXBSCan.BIT_ON((SupportMenu.USER_MASK - BentleyXBSCan.m_iWheelTrackData) / 121, 7);
                            } else {
                                iBIT_ON = i / 121;
                            }
                            if (BentleyXBSCan.mApp == null || BentleyXBSCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BentleyXBSCan.mApp.getEvtService().IsBackCarConneted()) {
                                    BentleyXBSCan.sendBroadcastCanDataExtra(BentleyXBSCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(BentleyXBSCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 2) {
                                BentleyXBSCan.m_stBackRadarInfo[0] = (byte) BentleyXBSCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 6) {
                                BentleyXBSCan.m_stBackRadarInfo[1] = (byte) BentleyXBSCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 6) {
                                BentleyXBSCan.m_stBackRadarInfo[2] = (byte) BentleyXBSCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 2) {
                                BentleyXBSCan.m_stBackRadarInfo[3] = (byte) BentleyXBSCan.this.iRadarArray[bydata[6]];
                            }
                            EventUtils.sendBroadcastRadar(BentleyXBSCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, new byte[]{1, BentleyXBSCan.m_stHeadRadarInfo[0], BentleyXBSCan.m_stHeadRadarInfo[1], BentleyXBSCan.m_stHeadRadarInfo[2], BentleyXBSCan.m_stHeadRadarInfo[3], BentleyXBSCan.m_stBackRadarInfo[0], BentleyXBSCan.m_stBackRadarInfo[1], BentleyXBSCan.m_stBackRadarInfo[2], BentleyXBSCan.m_stBackRadarInfo[3]});
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(BentleyXBSCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 2) {
                                BentleyXBSCan.m_stHeadRadarInfo[0] = (byte) BentleyXBSCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 6) {
                                BentleyXBSCan.m_stHeadRadarInfo[1] = (byte) BentleyXBSCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 6) {
                                BentleyXBSCan.m_stHeadRadarInfo[2] = (byte) BentleyXBSCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 2) {
                                BentleyXBSCan.m_stHeadRadarInfo[3] = (byte) BentleyXBSCan.this.iRadarArray[bydata[6]];
                            }
                            EventUtils.sendBroadcastRadar(BentleyXBSCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, new byte[]{1, BentleyXBSCan.m_stHeadRadarInfo[0], BentleyXBSCan.m_stHeadRadarInfo[1], BentleyXBSCan.m_stHeadRadarInfo[2], BentleyXBSCan.m_stHeadRadarInfo[3], BentleyXBSCan.m_stBackRadarInfo[0], BentleyXBSCan.m_stBackRadarInfo[1], BentleyXBSCan.m_stBackRadarInfo[2], BentleyXBSCan.m_stBackRadarInfo[3]});
                        }

                        public void OnHandleCanMileInfoCmd(byte[] bydata) {
                            Log.i(BentleyXBSCan.TAG, "OnHandleCanMileInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 25) {
                                return;
                            }
                            BentleyXBSCan.m_stBasicInfo.iMileagemay = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            BentleyXBSCan.m_stBasicInfo.iTotalDistance = ((bydata[5] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bydata[6] << 16) & 16711680) | ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            BentleyXBSCan.m_stBasicInfo.iBatteryvoltage = bydata[9] & 255;
                            BentleyXBSCan.m_stBasicInfo.iLong_term_Long_mileage = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            BentleyXBSCan.m_stBasicInfo.iLong_term_Fuel_Info = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            BentleyXBSCan.m_stBasicInfo.iLong_term_Average_Speed = ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[15] & 255);
                            BentleyXBSCan.m_stBasicInfo.iFrom_Start_Mileage = ((bydata[16] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[17] & 255);
                            BentleyXBSCan.m_stBasicInfo.iFrom_Start_Fuel_Info = ((bydata[18] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[19] & 255);
                            BentleyXBSCan.m_stBasicInfo.iFrom_Start_Average_Fuel_Info = ((bydata[20] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[21] & 255);
                            BentleyXBSCan.m_stBasicInfo.iFrom_Start_Average_Speed = ((bydata[22] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[23] & 255);
                            BentleyXBSCan.m_stBasicInfo.iFrom_Start_Time = (bydata[25] & 255) | ((bydata[24] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSuspensionInfoCmd(byte[] bydata) {
                            String str;
                            Log.i(BentleyXBSCan.TAG, "OnHandleCanSuspensionInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 3) {
                                return;
                            }
                            boolean z = true;
                            BentleyXBSCan.m_stBasicInfo.iCarGrade = (bydata[3] >> 7) & 1;
                            BentleyXBSCan.m_stBasicInfo.iDamping = bydata[3] & 7;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            if ((bydata[4] & 255) == 1) {
                                str = FragmentBentleyMain.FRAGMENT_TAG_BENTLEY_GRADE;
                            } else if ((bydata[4] & 255) == 2) {
                                str = FragmentBentleyMain.FRAGMENT_TAG_BENTLEY_DAMPING;
                            } else {
                                str = "";
                                z = false;
                            }
                            if (z) {
                                Intent intent = new Intent("android.intent.action.MAIN");
                                intent.addCategory("android.intent.category.LAUNCHER");
                                intent.putExtra("FragmentPageNum", str);
                                intent.setComponent(new ComponentName("com.szchoiceway.canbus", "com.szchoiceway.canbus.MainActivity"));
                                intent.setFlags(335544320);
                                try {
                                    BentleyXBSCan.this.mContext.startActivity(intent);
                                } catch (Exception unused) {
                                }
                            }
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            Log.i(BentleyXBSCan.TAG, "OnHandleCanTpmsInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 16) {
                                return;
                            }
                            BentleyXBSCan.m_stBasicInfo.iTireSpeed = (bydata[3] >> 6) & 3;
                            if ((bydata[3] & 32) > 0) {
                                BentleyXBSCan.m_stBasicInfo.bTireMonitoring = true;
                            } else {
                                BentleyXBSCan.m_stBasicInfo.bTireMonitoring = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                BentleyXBSCan.m_stBasicInfo.bTireCalibration = true;
                            } else {
                                BentleyXBSCan.m_stBasicInfo.bTireCalibration = false;
                            }
                            BentleyXBSCan.m_stBasicInfo.bTireModel = bydata[3] & 15;
                            BentleyXBSCan.m_stBasicInfo.bTireUnit = bydata[4] & 3;
                            BentleyXBSCan.m_stBasicInfo.iTirePressure[0] = (bydata[6] & 255) | ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            BentleyXBSCan.m_stBasicInfo.iTirePressure[1] = ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            BentleyXBSCan.m_stBasicInfo.iTirePressure[2] = ((bydata[9] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[10] & 255);
                            BentleyXBSCan.m_stBasicInfo.iTirePressure[3] = ((bydata[11] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[12] & 255);
                            BentleyXBSCan.m_stBasicInfo.iTirePressure[4] = ((bydata[13] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[14] & 255);
                            BentleyXBSCan.m_stBasicInfo.iTirePressure[5] = (bydata[16] & 255) | ((bydata[15] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(BentleyXBSCan.TAG, "strCanVer: " + str);
                            if (BentleyXBSCan.mApp == null || BentleyXBSCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BentleyXBSCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanControlCmd(byte[] bydata) {
                            Log.i(BentleyXBSCan.TAG, "OnHandleCanControlCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 7) {
                                return;
                            }
                            if ((bydata[3] & 2) > 0) {
                                BentleyXBSCan.m_stBasicInfo.bRadarSound = true;
                            } else {
                                BentleyXBSCan.m_stBasicInfo.bRadarSound = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                BentleyXBSCan.m_stBasicInfo.bParkingMethod = true;
                            } else {
                                BentleyXBSCan.m_stBasicInfo.bParkingMethod = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                BentleyXBSCan.m_stBasicInfo.bTempUnit = true;
                            } else {
                                BentleyXBSCan.m_stBasicInfo.bTempUnit = false;
                            }
                            BentleyXBSCan.m_stBasicInfo.iTireUnit = (bydata[4] >> 2) & 3;
                            BentleyXBSCan.m_stBasicInfo.iFuelUnit = 3 & bydata[4];
                            if ((4 & bydata[5]) > 0) {
                                BentleyXBSCan.m_stBasicInfo.bWaterDispensing = true;
                            } else {
                                BentleyXBSCan.m_stBasicInfo.bWaterDispensing = false;
                            }
                            if ((bydata[5] & 2) > 0) {
                                BentleyXBSCan.m_stBasicInfo.bInternalEnteringAlarm = true;
                            } else {
                                BentleyXBSCan.m_stBasicInfo.bInternalEnteringAlarm = false;
                            }
                            if ((bydata[5] & 1) > 0) {
                                BentleyXBSCan.m_stBasicInfo.bIllegalCarAlarm = true;
                            } else {
                                BentleyXBSCan.m_stBasicInfo.bIllegalCarAlarm = false;
                            }
                            BentleyXBSCan.m_stBasicInfo.iAutoTopLightOffdelay = bydata[6] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanCarCDInfoCmd(byte[] bydata) {
                            Log.i(BentleyXBSCan.TAG, "OnHandleCanCarCDInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 9) {
                                return;
                            }
                            BentleyXBSCan.m_stBasicInfo.iPlayStatus = (bydata[3] >> 4) & 15;
                            BentleyXBSCan.m_stBasicInfo.iCurPlayDisc = bydata[3] & 15;
                            if ((bydata[4] & 128) > 0) {
                                BentleyXBSCan.m_stBasicInfo.bDisc6 = true;
                            } else {
                                BentleyXBSCan.m_stBasicInfo.bDisc6 = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                BentleyXBSCan.m_stBasicInfo.bDisc5 = true;
                            } else {
                                BentleyXBSCan.m_stBasicInfo.bDisc5 = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                BentleyXBSCan.m_stBasicInfo.bDisc4 = true;
                            } else {
                                BentleyXBSCan.m_stBasicInfo.bDisc4 = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                BentleyXBSCan.m_stBasicInfo.bDisc3 = true;
                            } else {
                                BentleyXBSCan.m_stBasicInfo.bDisc3 = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                BentleyXBSCan.m_stBasicInfo.bDisc2 = true;
                            } else {
                                BentleyXBSCan.m_stBasicInfo.bDisc2 = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                BentleyXBSCan.m_stBasicInfo.bDisc1 = true;
                            } else {
                                BentleyXBSCan.m_stBasicInfo.bDisc1 = false;
                            }
                            if ((bydata[5] & 8) > 0) {
                                BentleyXBSCan.m_stBasicInfo.bDiscScan = true;
                            } else {
                                BentleyXBSCan.m_stBasicInfo.bDiscScan = false;
                            }
                            if ((4 & bydata[5]) > 0) {
                                BentleyXBSCan.m_stBasicInfo.bDiscShuffle = true;
                            } else {
                                BentleyXBSCan.m_stBasicInfo.bDiscShuffle = false;
                            }
                            BentleyXBSCan.m_stBasicInfo.bDiscRpt = bydata[5] & 3;
                            BentleyXBSCan.m_stBasicInfo.bPlayTrackNumber = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            BentleyXBSCan.m_stBasicInfo.bPlayTime = (bydata[9] & 255) | ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanRearMediaInfoCmd(byte[] bydata) {
                            Log.i(BentleyXBSCan.TAG, "OnHandleCanRearMediaInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 3) {
                                return;
                            }
                            BentleyXBSCan.m_stBasicInfo.iRearPlaysource = bydata[3] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleAmplifierCmd(byte[] bydata) {
                            Log.i(BentleyXBSCan.TAG, "OnHandleAmplifierCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 10) {
                                return;
                            }
                            BentleyXBSCan.m_stBasicInfo.byAMPPwrOnoff = bydata[3] & 1;
                            BentleyXBSCan.m_stBasicInfo.iMainVol = bydata[4] & 255;
                            BentleyXBSCan.m_stBasicInfo.iFADVol = bydata[5] & 255;
                            BentleyXBSCan.m_stBasicInfo.iBALVol = bydata[6] & 255;
                            BentleyXBSCan.m_stBasicInfo.iBassVol = bydata[7] & 255;
                            BentleyXBSCan.m_stBasicInfo.iTrebleVol = bydata[8] & 255;
                            BentleyXBSCan.m_stBasicInfo.iMiddleVol = bydata[9] & 255;
                            BentleyXBSCan.m_stBasicInfo.byOriginalAMPNode = (bydata[10] >> 7) & 1;
                            BentleyXBSCan.m_stBasicInfo.byLoopbacksoundVal = (bydata[10] >> 6) & 1;
                            BentleyXBSCan.m_stBasicInfo.byASLVal = bydata[10] & 15;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }
                    };
                    Looper.loop();
                }
            }).start();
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
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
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
            bArr[5] = (byte) (((byte) calendar.get(10)) | 128);
        }
        bArr[6] = (byte) calendar.get(12);
        bArr[7] = (byte) calendar.get(13);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byCmd) {
        byte[] bArr = {-112, 1, 48};
        bArr[2] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public void OnRefreshCanAirInfo() {
        boolean z;
        Log.i(TAG, "OnRefreshCanAirInfo");
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAQSInout, this.mCarAirState.bAQSInCircle);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnLeftAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnRightAuto, this.mCarAirState.bRightAuto);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnFanMid, this.mCarAirState.bFunDirectLevel);
        setAirBtnColor(R.id.btnFanDown, this.mCarAirState.bFunDirectFoot);
        setAirBtnColor(R.id.btnFWndDefrost, this.mCarAirState.bFunDirectHead);
        setAirBtnColor(R.id.btnRightFanMid, this.mCarAirState.bFunDirectLevel_Right);
        setAirBtnColor(R.id.btnRightFanDown, this.mCarAirState.bFunDirectFoot_Right);
        setAirBtnColor(R.id.btnRightFWndDefrost, this.mCarAirState.bFunDirectHead_Right);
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
            z = true;
        }
        if (this.bFunHeadOld != this.mCarAirState.bFunDirectHead_Right) {
            this.bFunHeadOld = this.mCarAirState.bFunDirectHead;
            z = true;
        }
        if (this.bFunLevelOld != this.mCarAirState.bFunDirectLevel_Right) {
            this.bFunLevelOld = this.mCarAirState.bFunDirectLevel;
            z = true;
        }
        if (this.bFunFootOld != this.mCarAirState.bFunDirectFoot_Right) {
            this.bFunFootOld = this.mCarAirState.bFunDirectFoot;
        } else {
            z2 = z;
        }
        if (z2) {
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
        setAirBtnColor(R.id.btnRest, this.mCarAirState.bRest);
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
        setAirBtnColor(R.id.btnRearFWndDefrost, this.mCarAirState.bRearFunDirectHead);
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        setAirBtnColor(R.id.btnRearRightFWndDefrost, this.mCarAirState.bRearFunDirectHead_Right);
        setAirBtnColor(R.id.btnRearRightFanMid, this.mCarAirState.bRearFunDirectLevel_Right);
        setAirBtnColor(R.id.btnRearRightFanDown, this.mCarAirState.bRearFunDirectFoot_Right);
        setAirBtnColor(R.id.btnRearLeftAuto, this.mCarAirState.bRearAutoOn);
        setAirBtnColor(R.id.btnRearRightAuto, this.mCarAirState.bRearRightAuto);
        ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton2 != null) {
            imageButton2.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
        }
        TempView tempView3 = (TempView) this.mCarAirView.findViewById(R.id.vwRearLeftTemp);
        TempView tempView4 = (TempView) this.mCarAirView.findViewById(R.id.vwRearRightTemp);
        String str3 = this.mCarAirState.m_byRearLeftTemp;
        if (tempView3 != null) {
            tempView3.setText(str3);
        }
        String str4 = this.mCarAirState.m_byRearRighTemp;
        if (tempView4 != null) {
            tempView4.setText(str4);
        }
        setRearLeftAirFanLevel(this.mCarAirState.byRearFunStrength);
        setRearRightAirFanLevel(this.mCarAirState.byRearFunStrength_Right);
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
        if (level == 15) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    private void setRearLeftAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbRearAirLevel);
        Log.i(TAG, "setRearLeftAirFanLevel: ");
        if (horizonSeekBar == null) {
            return;
        }
        if (level < 0) {
            level = 0;
        }
        if (level == 15) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    private void setRearRightAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbRearRightAirLevel);
        Log.i(TAG, "setRearRightAirFanLevel: ");
        if (horizonSeekBar == null) {
            return;
        }
        if (level < 0) {
            level = 0;
        }
        if (level == 15) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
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

    public void OnStartActivity() {
        EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.RICHAN_CAR_CLASS_NAME);
    }

    public void sendKspBTStatus(boolean z) {
        if (this.mAirSupplierID != 15) {
            return;
        }
        SendCmdLstToCanbus(new byte[]{-110, 1, z ? (byte) 1 : (byte) 0});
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
            message.what = BentleyXBSCan.MSG_REFRESH_COMPASS;
            BentleyXBSCan.this.mHandler.sendMessage(message);
        }
    }
}
