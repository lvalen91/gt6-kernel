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
import android.widget.SeekBar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.internal.view.SupportMenu;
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
import com.szchoiceway.utils.MultipleUtils;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempPickerView;
import com.szchoiceway.view.TempView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class XBSRichanRuiQiCan extends View implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener, TempPickerView.onSelectListener, SeekBar.OnSeekBarChangeListener, CanbusRecDataService.OnCanProcessCmd {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_ALARM_PROMPT_INFO_CMD = 65;
    public static final byte CAN_CAR_CONTROL_INFO_CMD = 64;
    public static final byte CAN_CAR_SILENT_SIGNAL_INFO_CMD = 66;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 40;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final int MSG_START_ANIM_CAR_EVENT = 4168;
    private static final int MSG_START_ANIM_EVENT = 4169;
    private static final int MSG_STOP_ANIM_EVENT = 4170;
    protected static final String TAG = "XBSRichanRuiQiCan";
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
    private boolean bMoveFanlevelPosition;
    private boolean bYouTaiCar;
    ByteBuffer bufArray;
    byte byEngineSpeedH;
    byte byEngineSpeedL;
    private byte byMuteData;
    int downUpState;
    private int iBackCarStatusOld;
    private int iCarAirDuration;
    int iCarSpeed;
    private int iCarTemp;
    private int iOusideTempOld;
    int iOutsideTmpBK;
    public int[] iRadarArray;
    private int iRecAirDate0x55Length;
    TempPickerView leftTemp;
    private int mAirSupplierID;
    private AnimationDrawable mAnimAirBlowDrawable;
    private AnimationDrawable mAnimCarDrawable;
    private int mBTConnectOldState;
    private int mBTConnectState;
    private BnrRichanClickEvent mBnrRichanEvt;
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
    TempPickerView rightTemp;
    private WindowManager wm;
    private WindowManager.LayoutParams wmCarAirParams;
    private static Object mObject = new Object();
    private static byte[] mAirData = new byte[10];
    private static byte[] m_stBackRadarInfo = new byte[4];
    private static byte[] m_stHeadRadarInfo = new byte[4];
    private static byte[] mAirDataold = new byte[10];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public static boolean mInNightMode = false;

    public static int BIT_OFF(int val, int pos) {
        return val & (~(1 << pos));
    }

    public static int BIT_ON(int val, int pos) {
        return val | (1 << pos);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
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

    public XBSRichanRuiQiCan(Context context) {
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
        this.iCarTemp = 0;
        this.mBnrRichanEvt = new BnrRichanClickEvent();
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
        this.bMoveFanlevelPosition = true;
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
        this.iOusideTempOld = -1;
        this.mMyTouchEvt = new View.OnTouchListener() { // from class: com.szchoiceway.canbus.RiChan.XBSRichanRuiQiCan.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                int action = event.getAction();
                if (action == 0) {
                    XBSRichanRuiQiCan.this.mPosX = event.getX();
                    XBSRichanRuiQiCan.this.mPosY = event.getY();
                    return false;
                }
                if (action != 1) {
                    if (action != 2) {
                        return false;
                    }
                    XBSRichanRuiQiCan.this.mCurPosX = event.getX();
                    XBSRichanRuiQiCan.this.mCurPosY = event.getY();
                    return false;
                }
                XBSRichanRuiQiCan.this.mCurPosX = event.getX();
                XBSRichanRuiQiCan.this.mCurPosY = event.getY();
                Log.i(XBSRichanRuiQiCan.TAG, "mCarAirView mCurPosX = " + XBSRichanRuiQiCan.this.mCurPosX + ", mCurPosY = " + XBSRichanRuiQiCan.this.mCurPosY);
                if (XBSRichanRuiQiCan.this.mCurPosY - XBSRichanRuiQiCan.this.mPosY > 0.0f && Math.abs(XBSRichanRuiQiCan.this.mCurPosY - XBSRichanRuiQiCan.this.mPosY) > 250.0f) {
                    Log.i(XBSRichanRuiQiCan.TAG, "向下滑動");
                    if (!XBSRichanRuiQiCan.this.mIsCarAirShow) {
                        return false;
                    }
                    XBSRichanRuiQiCan.this.mHandler.removeMessages(4097);
                    XBSRichanRuiQiCan.this.mHandler.sendEmptyMessageDelayed(4097, 0L);
                    return false;
                }
                if (XBSRichanRuiQiCan.this.mCurPosY - XBSRichanRuiQiCan.this.mPosY < 0.0f && Math.abs(XBSRichanRuiQiCan.this.mCurPosY - XBSRichanRuiQiCan.this.mPosY) > 250.0f) {
                    Log.i(XBSRichanRuiQiCan.TAG, "向上滑动");
                    return false;
                }
                if (XBSRichanRuiQiCan.this.mCurPosX - XBSRichanRuiQiCan.this.mPosX > 0.0f && Math.abs(XBSRichanRuiQiCan.this.mCurPosX - XBSRichanRuiQiCan.this.mPosX) > 250.0f) {
                    Log.i(XBSRichanRuiQiCan.TAG, "向右滑动");
                    return false;
                }
                if (XBSRichanRuiQiCan.this.mCurPosX - XBSRichanRuiQiCan.this.mPosX >= 0.0f || Math.abs(XBSRichanRuiQiCan.this.mCurPosX - XBSRichanRuiQiCan.this.mPosX) <= 250.0f) {
                    return false;
                }
                Log.i(XBSRichanRuiQiCan.TAG, "向左滑动");
                return false;
            }
        };
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.XBSRichanRuiQiCan.4
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    if (messageObtainMessage.arg2 == 1) {
                        XBSRichanRuiQiCan.this.sendBuickCarKey(msg.arg1, (byte) 2);
                    } else {
                        XBSRichanRuiQiCan.this.sendBuickAirkey(msg.arg1, (byte) 2);
                    }
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                    return;
                }
                if (i == XBSRichanRuiQiCan.WHAT_HIDE_AIR_WND) {
                    Log.i(XBSRichanRuiQiCan.TAG, "Hide Air Wnd");
                    return;
                }
                if (i == XBSRichanRuiQiCan.WHAT_CAN_CAR_CONSOLE_EVT) {
                    XBSRichanRuiQiCan.this.OnStartActivity();
                    return;
                }
                if (i == 4096) {
                    XBSRichanRuiQiCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4097) {
                    Log.i(XBSRichanRuiQiCan.TAG, "WHAT_AUTO_EXIT");
                    XBSRichanRuiQiCan.this.hideCarAirWnd();
                    return;
                }
                if (i == 4099) {
                    XBSRichanRuiQiCan.this.showCarAirWnd();
                    return;
                }
                if (i != 4100) {
                    switch (i) {
                        case 4146:
                            if (!XBSRichanRuiQiCan.this.mIsXFYCanBox) {
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, XBSRichanRuiQiCan.mbyDoorData);
                                XBSRichanRuiQiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                XBSRichanRuiQiCan.this.sendQToCan((byte) 36);
                                XBSRichanRuiQiCan.this.sendQToCan((byte) 48);
                                XBSRichanRuiQiCan.this.sendQToCan((byte) 33);
                                XBSRichanRuiQiCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                            }
                            break;
                        case XBSRichanRuiQiCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            XBSRichanRuiQiCan.this.sendSysRTCTimerToCan();
                            try {
                                if (XBSRichanRuiQiCan.mApp != null && XBSRichanRuiQiCan.mApp.getEvtService() != null && XBSRichanRuiQiCan.mApp.getEvtService().IsBackCarConneted()) {
                                    XBSRichanRuiQiCan.this.sendQToCan((byte) 41);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            XBSRichanRuiQiCan.this.mHandler.removeMessages(XBSRichanRuiQiCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                            XBSRichanRuiQiCan.this.mHandler.sendEmptyMessageDelayed(XBSRichanRuiQiCan.WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
                            if (XBSRichanRuiQiCan.bFirstPowerOn) {
                                boolean unused = XBSRichanRuiQiCan.bFirstPowerOn = false;
                                XBSRichanRuiQiCan.this.sendQToCan((byte) 33);
                                XBSRichanRuiQiCan.this.sendQToCan((byte) 36);
                                XBSRichanRuiQiCan.this.sendQToCan((byte) 40);
                                XBSRichanRuiQiCan.this.sendQToCan((byte) 41);
                                XBSRichanRuiQiCan.this.sendQToCan((byte) 48);
                                XBSRichanRuiQiCan.this.sendQToCan((byte) 34);
                                XBSRichanRuiQiCan.this.sendQToCan((byte) 35);
                                XBSRichanRuiQiCan.this.sendQToCan((byte) 64);
                                XBSRichanRuiQiCan.this.sendQToCan((byte) 65);
                                XBSRichanRuiQiCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                            }
                            break;
                        case XBSRichanRuiQiCan.WHAT_SEND_CAN_BT_STATUS_EVT /* 4148 */:
                            XBSRichanRuiQiCan.this.SendPhoneInfo();
                            XBSRichanRuiQiCan.this.mHandler.removeMessages(XBSRichanRuiQiCan.WHAT_SEND_CAN_BT_STATUS_EVT);
                            XBSRichanRuiQiCan.this.mHandler.sendEmptyMessageDelayed(XBSRichanRuiQiCan.WHAT_SEND_CAN_BT_STATUS_EVT, 2000L);
                            break;
                        case XBSRichanRuiQiCan.WHAT_SEND_CAN_MAIL_VOL_EVT /* 4149 */:
                            XBSRichanRuiQiCan.this.SendPhoneInfo();
                            XBSRichanRuiQiCan.this.mHandler.removeMessages(XBSRichanRuiQiCan.WHAT_SEND_CAN_MAIL_VOL_EVT);
                            XBSRichanRuiQiCan.this.mHandler.sendEmptyMessageDelayed(XBSRichanRuiQiCan.WHAT_SEND_CAN_MAIL_VOL_EVT, 2000L);
                            break;
                        default:
                            switch (i) {
                                case 4168:
                                    if (XBSRichanRuiQiCan.this.mAnimCarDrawable != null && !XBSRichanRuiQiCan.this.mAnimCarDrawable.isRunning() && XBSRichanRuiQiCan.this.bAccAnimStatus) {
                                        XBSRichanRuiQiCan.this.bAccAnimStatus = false;
                                        XBSRichanRuiQiCan.this.mAnimCarDrawable.start();
                                        XBSRichanRuiQiCan xBSRichanRuiQiCan = XBSRichanRuiQiCan.this;
                                        xBSRichanRuiQiCan.setAirWindModeAnimStart(xBSRichanRuiQiCan.iCarAirDuration);
                                        break;
                                    }
                                    break;
                                case 4169:
                                    if (XBSRichanRuiQiCan.this.mAnimCarDrawable != null && XBSRichanRuiQiCan.this.mAnimCarDrawable.isRunning()) {
                                        XBSRichanRuiQiCan.this.mAnimCarDrawable.stop();
                                    }
                                    if (XBSRichanRuiQiCan.this.mCarAirState.bFunDirectLevel || XBSRichanRuiQiCan.this.mCarAirState.bFunDirectHead || XBSRichanRuiQiCan.this.mCarAirState.bFunDirectFoot || XBSRichanRuiQiCan.this.mCarAirState.bFunDirectHeadFoot || XBSRichanRuiQiCan.this.mCarAirState.bFunDirectLevelFoot) {
                                        if (XBSRichanRuiQiCan.this.mimgCarAirBlowAmin != null) {
                                            XBSRichanRuiQiCan.this.mimgCarAirBlowAmin.setVisibility(0);
                                        }
                                        if (XBSRichanRuiQiCan.this.mAnimAirBlowDrawable != null && !XBSRichanRuiQiCan.this.mAnimAirBlowDrawable.isRunning()) {
                                            XBSRichanRuiQiCan.this.mAnimAirBlowDrawable.start();
                                        }
                                    } else if (XBSRichanRuiQiCan.this.mimgCarAirBlowAmin != null) {
                                        XBSRichanRuiQiCan.this.mimgCarAirBlowAmin.setVisibility(8);
                                    }
                                    removeMessages(4170);
                                    sendEmptyMessageDelayed(4170, 3000L);
                                    break;
                                case 4170:
                                    if (XBSRichanRuiQiCan.this.mAnimAirBlowDrawable != null && XBSRichanRuiQiCan.this.mAnimAirBlowDrawable.isRunning()) {
                                        XBSRichanRuiQiCan.this.mAnimAirBlowDrawable.stop();
                                        break;
                                    }
                                    break;
                            }
                            break;
                    }
                    return;
                }
                XBSRichanRuiQiCan.this.checkTopActivtyChange();
            }
        };
        this.leftTemp = null;
        this.rightTemp = null;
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
        this.mUINumber = this.mProvider.getRecordInteger("Sys_UINumber", 0);
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 20;
        iArr[2] = 50;
        iArr[3] = 80;
        iArr[4] = 100;
        iArr[5] = 120;
        iArr[6] = 149;
        this.mSystemTitleHeight = mApp.getStatusBarHeight();
        this.mCarAirClickWithVoice = new CarAirClickWithVoice(this.mContext);
        CanbusRecDataService.setOnCanProcessCmd(this);
        startProcessCmdThread();
        registerReceiver();
        initCarAirWnd();
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mConfiguration = new Configuration(this.mContext.getResources().getConfiguration());
        Log.i(TAG, "XBSRichanRuiQiCan: list == 000");
        if (this.mbTmpUnitC) {
            initWheelText(EventUtils.CARTYPE_2016EXLORER_HI, EventUtils.CARTYPE_LISHI, 5, true, true, false);
        } else {
            initWheelText(660, 920, 10, false, true, false);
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
        boolean z2 = this.mNightMode;
        mInNightMode = z2;
        if (z != z2) {
            this.mNightMode = z;
            mInNightMode = z;
            this.bAccAnimStatus = true;
            hideCarAirWnd();
            initCarAirWnd();
            this.mHandler.sendEmptyMessage(4096);
            if (this.mbTmpUnitC) {
                initWheelText(EventUtils.CARTYPE_2016EXLORER_HI, EventUtils.CARTYPE_LISHI, 5, true, true, false);
            } else {
                initWheelText(660, 920, 10, false, true, false);
            }
            sendQToCan((byte) 33);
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
        View viewInflate = View.inflate(this.mContext, R.layout.activity_air_ruiqi_7, null);
        this.mCarAirView = viewInflate;
        viewInflate.setFocusable(true);
        this.mCarAirView.setFocusableInTouchMode(true);
        this.mCarAirView.requestFocus();
        this.mCarAirView.setOnKeyListener(new View.OnKeyListener() { // from class: com.szchoiceway.canbus.RiChan.XBSRichanRuiQiCan.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (keyCode != 4) {
                    return true;
                }
                XBSRichanRuiQiCan.this.mHandler.sendEmptyMessage(4097);
                return true;
            }
        });
        this.mCarAirView.setOnTouchListener(this.mMyTouchEvt);
        CarAirClickWithVoice carAirClickWithVoice = this.mCarAirClickWithVoice;
        if (carAirClickWithVoice != null) {
            carAirClickWithVoice.registerReceiver();
            this.mCarAirClickWithVoice.initCarAirKey(this.mCarAirView);
        }
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (horizonSeekBar != null) {
            horizonSeekBar.setOnSeekBarChangeListener(this);
        }
        initQijunView();
    }

    private void initQijunView() {
        Log.i(TAG, "initQijunView");
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnRWnd, R.id.btnRearLock, R.id.btnRUpWnd, R.id.btnHuafen, R.id.btnFanDown, R.id.btnDownMid, R.id.btnDownUp, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnRightSeatHot, R.id.btnFWndWiperHeat};
        for (int i = 0; i < 19; i++) {
            ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(iArr[i]);
            if (imageButton != null) {
                setImageButtonColor(imageButton, ContextCompat.getColor(this.mContext, this.mNightMode ? R.color.color_airBtn_normal_night : R.color.color_airBtn_normal));
            }
        }
        int[] iArr2 = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnRearLock, R.id.btnRUpWnd, R.id.btnDownMid, R.id.btnDownUp, R.id.btnLeftSeatHot, R.id.btnRightSeatHot, R.id.btnManIcon, R.id.btnFWndWiperHeat};
        int[] iArr3 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub};
        for (int i2 = 0; i2 < 19; i2++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById != null) {
                if (this.mAirSupplierID != 1) {
                    viewFindViewById.setOnClickListener(this.mVWClickEvt);
                } else {
                    viewFindViewById.setOnClickListener(this.mBnrRichanEvt);
                }
            }
        }
        for (int i3 = 0; i3 < 6; i3++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr3[i3]);
            if (viewFindViewById2 != null) {
                setImageButtonColor((ImageButton) viewFindViewById2, ContextCompat.getColor(this.mContext, this.mNightMode ? R.color.color_airtext_normal_night : R.color.color_airtext_normal));
                if (this.mAirSupplierID != 1) {
                    viewFindViewById2.setOnClickListener(this.mVWClickEvt);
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

    @Override // com.szchoiceway.view.TempPickerView.onSelectListener
    public void onSelect(View v, String text, int curSelect) {
        Log.i(TAG, "onSelect: curSelect == " + curSelect + "| text == " + text);
        sendTuleAirKey(3, (byte) (64 - curSelect));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        if (fromUser && seekBar.getId() == R.id.HZSbAirLevel) {
            Log.i(TAG, "onProgressChanged: progress == " + progress);
            sendTuleAirKey(2, (byte) progress);
        }
    }

    class BnrRichanClickEvent implements View.OnClickListener, View.OnTouchListener {
        BnrRichanClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            int i;
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    i = 6;
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    i = 7;
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                case R.id.btnRightAirAdd /* -1609954486 */:
                    i = 4;
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                case R.id.btnRightAirSub /* -1609954485 */:
                    i = 5;
                    break;
                default:
                    return false;
            }
            if (event.getAction() == 0) {
                XBSRichanRuiQiCan.this.mHandler.removeMessages(508);
                if (i > 0) {
                    XBSRichanRuiQiCan.this.sendBuickAirkey(i, (byte) 1);
                    Message messageObtainMessage = XBSRichanRuiQiCan.this.mHandler.obtainMessage();
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = i;
                    messageObtainMessage.arg2 = 2;
                    XBSRichanRuiQiCan.this.mHandler.sendMessageDelayed(messageObtainMessage, 400L);
                }
            } else if (event.getAction() == 1) {
                XBSRichanRuiQiCan.this.mHandler.removeMessages(508);
                if (i == 9) {
                    XBSRichanRuiQiCan.this.setRotateAnimStart(R.id.btnFanSub);
                } else if (i == 10) {
                    XBSRichanRuiQiCan.this.setRotateAnimStart(R.id.btnFanAdd);
                }
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(XBSRichanRuiQiCan.TAG, "onClick == " + v.getId());
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    XBSRichanRuiQiCan.this.sendBuickAirkey(1, (byte) 1);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    XBSRichanRuiQiCan.this.sendBuickAirkey(2, (byte) 1);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    XBSRichanRuiQiCan.this.sendBuickAirkey(3, (byte) 1);
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    XBSRichanRuiQiCan.this.sendBuickAirkey(9, (byte) 1);
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    XBSRichanRuiQiCan.this.sendBuickAirkey(11, (byte) 1);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    XBSRichanRuiQiCan.this.sendBuickAirkey(12, (byte) 1);
                    break;
                case R.id.btnFWndWiperHeat /* -1609954822 */:
                    XBSRichanRuiQiCan.this.sendBuickAirkey(26, (byte) 1);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    XBSRichanRuiQiCan.this.sendBuickAirkey(6, (byte) 1);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    XBSRichanRuiQiCan.this.sendBuickAirkey(10, (byte) 1);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    XBSRichanRuiQiCan.this.sendBuickAirkey(8, (byte) 1);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    XBSRichanRuiQiCan.this.sendBuickAirkey(7, (byte) 1);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    XBSRichanRuiQiCan.this.sendBuickAirkey(25, (byte) 1);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    XBSRichanRuiQiCan.this.sendBuickAirkey(16, (byte) 1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    XBSRichanRuiQiCan.this.sendBuickAirkey(14, (byte) 1);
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
                if (XBSRichanRuiQiCan.this.mBtnDelLongClick != null) {
                    return XBSRichanRuiQiCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                }
                return false;
            }
            if (XBSRichanRuiQiCan.this.mBtnDelLongClick != null) {
                XBSRichanRuiQiCan.this.mBtnDelLongClick.exitThread();
                XBSRichanRuiQiCan.this.mBtnDelLongClick = null;
            }
            XBSRichanRuiQiCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
            XBSRichanRuiQiCan.this.mBtnDelLongClick.setView(v, this, this);
            XBSRichanRuiQiCan.this.mBtnDelLongClick.start();
            XBSRichanRuiQiCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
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
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 1);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 3);
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 9);
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 11);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 12);
                    break;
                case R.id.btnFWndWiperHeat /* -1609954822 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 26);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 6);
                    XBSRichanRuiQiCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 10);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 8);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 7);
                    XBSRichanRuiQiCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                case R.id.btnRightAirAdd /* -1609954486 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 4);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                case R.id.btnRightAirSub /* -1609954485 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 5);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 25);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 16);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 14);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 6);
                    XBSRichanRuiQiCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 7);
                    XBSRichanRuiQiCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                case R.id.btnRightAirAdd /* -1609954486 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 4);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                case R.id.btnRightAirSub /* -1609954485 */:
                    XBSRichanRuiQiCan.this.sendVWAirKey(1, 5);
                    break;
            }
            return false;
        }
    }

    void sendBuickAirkey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = EventUtils.CMD_DISC_AUTO_IN;
        bArr[2] = 2;
        bArr[3] = keyState;
        bArr[4] = (byte) (key & 255);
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

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        intentFilter.addAction(EventUtils.MCU_MSG_MUTE_STATE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    void sendVWAirKey(int key, int AirState) {
        Log.i(TAG, "send AirKey key: " + key);
        sendTuleAirKey(key, AirState);
    }

    public void sendTuleAirKey(int key, int AirState) {
        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, (byte) (key & 255), (byte) (AirState & 255)});
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                XBSRichanRuiQiCan.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                try {
                    if (XBSRichanRuiQiCan.mApp == null || XBSRichanRuiQiCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode = XBSRichanRuiQiCan.mApp.getEvtService().getValidMode();
                    if (validMode == 11 || validMode == 10) {
                        int validCurTrack = XBSRichanRuiQiCan.mApp.getEvtService().getValidCurTrack() + 1;
                        int validTotTrack = XBSRichanRuiQiCan.mApp.getEvtService().getValidTotTrack();
                        int secFromPosition = XBSRichanRuiQiCan.this.getSecFromPosition(XBSRichanRuiQiCan.mApp.getEvtService().getValidCurTime());
                        int minFromPosition = XBSRichanRuiQiCan.this.getMinFromPosition(XBSRichanRuiQiCan.mApp.getEvtService().getValidCurTime());
                        byte[] bArr = {-64, 8, 8, 19, 0, 0, 0, 0, 0, 0};
                        bArr[4] = (byte) (validCurTrack & 255);
                        bArr[5] = (byte) ((validCurTrack >> 8) & 255);
                        bArr[6] = (byte) (validTotTrack & 255);
                        bArr[7] = (byte) ((validTotTrack >> 8) & 255);
                        bArr[8] = (byte) minFromPosition;
                        bArr[9] = (byte) secFromPosition;
                        XBSRichanRuiQiCan.this.SendCmdLstToCanbus(bArr);
                        return;
                    }
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                XBSRichanRuiQiCan.this.SendVolInfo();
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (XBSRichanRuiQiCan.mApp == null || XBSRichanRuiQiCan.mApp.getEvtService() == null) {
                        return;
                    }
                    XBSRichanRuiQiCan.this.miValidMode = XBSRichanRuiQiCan.mApp.getEvtService().getValidMode();
                    Log.i(XBSRichanRuiQiCan.TAG, "****iValidMode**** == " + XBSRichanRuiQiCan.this.miValidMode);
                    XBSRichanRuiQiCan xBSRichanRuiQiCan = XBSRichanRuiQiCan.this;
                    xBSRichanRuiQiCan.SendModeInfo(xBSRichanRuiQiCan.miValidMode);
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(XBSRichanRuiQiCan.TAG, "onReceive WHAT_SHOW_WND");
                XBSRichanRuiQiCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                int intExtra = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                XBSRichanRuiQiCan.this.mBTConnectState = intExtra;
                XBSRichanRuiQiCan.this.mHandler.sendEmptyMessage(4102);
                if (XBSRichanRuiQiCan.this.mBTConnectOldState != XBSRichanRuiQiCan.this.mBTConnectState) {
                    XBSRichanRuiQiCan xBSRichanRuiQiCan2 = XBSRichanRuiQiCan.this;
                    xBSRichanRuiQiCan2.mBTConnectOldState = xBSRichanRuiQiCan2.mBTConnectState;
                    if (XBSRichanRuiQiCan.this.mBTConnectState == 3) {
                        try {
                            if (XBSRichanRuiQiCan.mApp != null && XBSRichanRuiQiCan.mApp.getEvtService() != null) {
                                XBSRichanRuiQiCan.this.miValidMode = XBSRichanRuiQiCan.mApp.getEvtService().getValidMode();
                                Log.i(XBSRichanRuiQiCan.TAG, "****mBTConnectState**** == " + XBSRichanRuiQiCan.this.mBTConnectState);
                                Log.i(XBSRichanRuiQiCan.TAG, "****miValidMode**** == " + XBSRichanRuiQiCan.this.miValidMode);
                                XBSRichanRuiQiCan xBSRichanRuiQiCan3 = XBSRichanRuiQiCan.this;
                                xBSRichanRuiQiCan3.SendModeInfo(xBSRichanRuiQiCan3.miValidMode);
                            }
                        } catch (RemoteException e3) {
                            e3.printStackTrace();
                        }
                    }
                }
                boolean z = (intExtra & 255) >= 4;
                if (z != XBSRichanRuiQiCan.this.mIsSpeakingMode) {
                    XBSRichanRuiQiCan.this.mIsSpeakingMode = z;
                    XBSRichanRuiQiCan xBSRichanRuiQiCan4 = XBSRichanRuiQiCan.this;
                    xBSRichanRuiQiCan4.sendKspBTStatus(xBSRichanRuiQiCan4.mIsSpeakingMode);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                XBSRichanRuiQiCan.this.mX = intent.getIntExtra("xx", 0);
                XBSRichanRuiQiCan.this.mY = intent.getIntExtra("yy", 0);
                XBSRichanRuiQiCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                XBSRichanRuiQiCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                XBSRichanRuiQiCan.this.downUpState = intent.getIntExtra("State", 0);
                Log.i(XBSRichanRuiQiCan.TAG, "mX = " + XBSRichanRuiQiCan.this.mX + ", mY = " + XBSRichanRuiQiCan.this.mY);
                XBSRichanRuiQiCan xBSRichanRuiQiCan5 = XBSRichanRuiQiCan.this;
                xBSRichanRuiQiCan5.mXpos = (int) (((((double) xBSRichanRuiQiCan5.mX) * 1.0d) / ((double) XBSRichanRuiQiCan.this.mScreenWidth)) * 800.0d);
                XBSRichanRuiQiCan xBSRichanRuiQiCan6 = XBSRichanRuiQiCan.this;
                xBSRichanRuiQiCan6.mYpos = (int) (((((double) xBSRichanRuiQiCan6.mY) * 1.0d) / ((double) XBSRichanRuiQiCan.this.mScreenHeight)) * 480.0d);
                if (XBSRichanRuiQiCan.this.mAirSupplierID == 15) {
                    XBSRichanRuiQiCan xBSRichanRuiQiCan7 = XBSRichanRuiQiCan.this;
                    xBSRichanRuiQiCan7.sendTouchPosCusp(xBSRichanRuiQiCan7.mXpos, XBSRichanRuiQiCan.this.mYpos, XBSRichanRuiQiCan.this.downUpState);
                } else {
                    XBSRichanRuiQiCan xBSRichanRuiQiCan8 = XBSRichanRuiQiCan.this;
                    xBSRichanRuiQiCan8.sendTouchPos(xBSRichanRuiQiCan8.mXpos, XBSRichanRuiQiCan.this.mYpos, XBSRichanRuiQiCan.this.downUpState);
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

        public void parseCmdEvt(byte[] bybuf) {
            if (!checkSum(bybuf)) {
                Log.i(XBSRichanRuiQiCan.TAG, "check sum =error:: " + EventUtils.bytesToHexString(bybuf));
            }
            try {
                if (XBSRichanRuiQiCan.this.mProcessHandler != null) {
                    XBSRichanRuiQiCan.this.mProcessHandler.sendMessage(XBSRichanRuiQiCan.this.mProcessHandler.obtainMessage(bybuf[1], bybuf));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.XBSRichanRuiQiCan.3
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    XBSRichanRuiQiCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.XBSRichanRuiQiCan.3.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                XBSRichanRuiQiCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            XBSRichanRuiQiCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(XBSRichanRuiQiCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 40) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b != 48) {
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
                                            case 64:
                                                OnHandleCanControlCmd(bydata);
                                                break;
                                            case 65:
                                                OnHandleCanAlarmPromptInfoCmd(bydata);
                                                break;
                                            case 66:
                                                OnHandleCanSilentSignalInfoCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanVersionCmd(bydata);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(XBSRichanRuiQiCan.TAG, "******OnHandleCanKeyCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                int unused = XBSRichanRuiQiCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused2 = XBSRichanRuiQiCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused3 = XBSRichanRuiQiCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(XBSRichanRuiQiCan.TAG, "iCanCar_button == " + XBSRichanRuiQiCan.iCanCar_button);
                                    int unused4 = XBSRichanRuiQiCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused5 = XBSRichanRuiQiCan.receive_can_key_time = 0;
                                if (XBSRichanRuiQiCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused6 = XBSRichanRuiQiCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (XBSRichanRuiQiCan.iCanCar_button <= 255) {
                                        if (XBSRichanRuiQiCan.iCanCar_button == 1) {
                                            int unused7 = XBSRichanRuiQiCan.g_byKeyVal = 18;
                                        } else if (XBSRichanRuiQiCan.iCanCar_button == 2) {
                                            int unused8 = XBSRichanRuiQiCan.g_byKeyVal = 19;
                                        } else if (XBSRichanRuiQiCan.iCanCar_button == 3) {
                                            int unused9 = XBSRichanRuiQiCan.g_byKeyVal = 2;
                                        } else if (XBSRichanRuiQiCan.iCanCar_button == 4) {
                                            int unused10 = XBSRichanRuiQiCan.g_byKeyVal = 3;
                                        } else if (XBSRichanRuiQiCan.iCanCar_button == 6) {
                                            int unused11 = XBSRichanRuiQiCan.g_byKeyVal = 17;
                                        } else if (XBSRichanRuiQiCan.iCanCar_button == 7) {
                                            int unused12 = XBSRichanRuiQiCan.g_byKeyVal = 16;
                                        } else if (XBSRichanRuiQiCan.iCanCar_button == 8) {
                                            int unused13 = XBSRichanRuiQiCan.g_byKeyVal = 116;
                                        } else if (XBSRichanRuiQiCan.iCanCar_button == 9) {
                                            int unused14 = XBSRichanRuiQiCan.g_byKeyVal = 23;
                                        } else if (XBSRichanRuiQiCan.iCanCar_button == 10) {
                                            int unused15 = XBSRichanRuiQiCan.g_byKeyVal = 22;
                                        } else if (XBSRichanRuiQiCan.iCanCar_button == 18) {
                                            int unused16 = XBSRichanRuiQiCan.g_byKeyVal = 6;
                                        } else if (XBSRichanRuiQiCan.iCanCar_button == 19) {
                                            int unused17 = XBSRichanRuiQiCan.g_byKeyVal = 14;
                                        } else if (XBSRichanRuiQiCan.iCanCar_button == 20) {
                                            int unused18 = XBSRichanRuiQiCan.g_byKeyVal = 55;
                                        } else if (XBSRichanRuiQiCan.iCanCar_button == 21) {
                                            int unused19 = XBSRichanRuiQiCan.g_byKeyVal = 250;
                                        } else if (XBSRichanRuiQiCan.iCanCar_button == 22) {
                                            int unused20 = XBSRichanRuiQiCan.g_byKeyVal = 9;
                                        } else if (XBSRichanRuiQiCan.iCanCar_button == 23) {
                                            int unused21 = XBSRichanRuiQiCan.g_byKeyVal = EventUtils.CARTYPE_2016EXLORER_LO;
                                        }
                                        int unused22 = XBSRichanRuiQiCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                XBSRichanRuiQiCan.access$1608();
                                if (XBSRichanRuiQiCan.iCanCar_button == 1) {
                                    int unused23 = XBSRichanRuiQiCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused24 = XBSRichanRuiQiCan.g_byKeyVal = 18;
                                } else if (XBSRichanRuiQiCan.iCanCar_button == 2) {
                                    int unused25 = XBSRichanRuiQiCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused26 = XBSRichanRuiQiCan.g_byKeyVal = 19;
                                } else if (XBSRichanRuiQiCan.iCanCar_button == 7) {
                                    if (XBSRichanRuiQiCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                        int unused27 = XBSRichanRuiQiCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused28 = XBSRichanRuiQiCan.g_byKeyVal = 0;
                                        XBSRichanRuiQiCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_WAKE_UP, 1, 1});
                                    }
                                } else if (XBSRichanRuiQiCan.iCanCar_button == 3) {
                                    if (XBSRichanRuiQiCan.receive_can_key_time == 3) {
                                        int unused29 = XBSRichanRuiQiCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused30 = XBSRichanRuiQiCan.g_byKeyVal = 8;
                                    }
                                } else if (XBSRichanRuiQiCan.iCanCar_button == 4) {
                                    if (XBSRichanRuiQiCan.receive_can_key_time == 3) {
                                        int unused31 = XBSRichanRuiQiCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused32 = XBSRichanRuiQiCan.g_byKeyVal = 7;
                                    }
                                } else {
                                    int unused33 = XBSRichanRuiQiCan.g_byKeyVal = 0;
                                }
                            }
                            if (XBSRichanRuiQiCan.iCAN_RECE_BUTTON_FLAG != 0 || XBSRichanRuiQiCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(XBSRichanRuiQiCan.TAG, "Can key Num == " + XBSRichanRuiQiCan.g_byKeyVal);
                            if (XBSRichanRuiQiCan.mApp != null) {
                                XBSRichanRuiQiCan.sendBroadcastCanKeyExtra(XBSRichanRuiQiCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", XBSRichanRuiQiCan.g_byKeyVal);
                            }
                            int unused34 = XBSRichanRuiQiCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(XBSRichanRuiQiCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                XBSRichanRuiQiCan.this.mCarAirState.bAirOn = true;
                            } else {
                                XBSRichanRuiQiCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XBSRichanRuiQiCan.this.mCarAirState.bAcOn = true;
                            } else {
                                XBSRichanRuiQiCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XBSRichanRuiQiCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                XBSRichanRuiQiCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XBSRichanRuiQiCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                XBSRichanRuiQiCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[7] & 128) > 0) {
                                XBSRichanRuiQiCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                XBSRichanRuiQiCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                XBSRichanRuiQiCan.this.mCarAirState.bRearOn = true;
                            } else {
                                XBSRichanRuiQiCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                XBSRichanRuiQiCan.this.mCarAirState.bFrontHotOn = true;
                            } else {
                                XBSRichanRuiQiCan.this.mCarAirState.bFrontHotOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                XBSRichanRuiQiCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                XBSRichanRuiQiCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                XBSRichanRuiQiCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                XBSRichanRuiQiCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                XBSRichanRuiQiCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                XBSRichanRuiQiCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if (!XBSRichanRuiQiCan.this.mCarAirState.bFunDirectHead || !XBSRichanRuiQiCan.this.mCarAirState.bFunDirectFoot) {
                                XBSRichanRuiQiCan.this.mCarAirState.bFunDirectHeadFoot = false;
                            } else {
                                XBSRichanRuiQiCan.this.mCarAirState.bFunDirectHeadFoot = true;
                                XBSRichanRuiQiCan.this.mCarAirState.bFunDirectHead = false;
                                XBSRichanRuiQiCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if (!XBSRichanRuiQiCan.this.mCarAirState.bFunDirectLevel || !XBSRichanRuiQiCan.this.mCarAirState.bFunDirectFoot) {
                                XBSRichanRuiQiCan.this.mCarAirState.bFunDirectLevelFoot = false;
                            } else {
                                XBSRichanRuiQiCan.this.mCarAirState.bFunDirectLevelFoot = true;
                                XBSRichanRuiQiCan.this.mCarAirState.bFunDirectLevel = false;
                                XBSRichanRuiQiCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            XBSRichanRuiQiCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            XBSRichanRuiQiCan.this.mCarAirState.bFunStrengthAuto = (bydata[4] & 15) == 15;
                            XBSRichanRuiQiCan.this.iCarTemp = bydata[5] & 255;
                            if (XBSRichanRuiQiCan.this.iCarTemp >= 36 && XBSRichanRuiQiCan.this.iCarTemp <= 64) {
                                Log.i(XBSRichanRuiQiCan.TAG, "OnHandleCanAirCmd: iCarTemp == " + XBSRichanRuiQiCan.this.iCarTemp);
                                XBSRichanRuiQiCan.this.mCarAirState.iTempLevel = 64 - XBSRichanRuiQiCan.this.iCarTemp;
                                if (XBSRichanRuiQiCan.this.leftTemp != null) {
                                    XBSRichanRuiQiCan.this.leftTemp.setSelected(64 - XBSRichanRuiQiCan.this.iCarTemp);
                                }
                                if (XBSRichanRuiQiCan.this.rightTemp != null) {
                                    XBSRichanRuiQiCan.this.rightTemp.setSelected(64 - XBSRichanRuiQiCan.this.iCarTemp);
                                }
                            }
                            setAirTemp(bydata[5] & 255, bydata[5] & 255);
                            int i = (bydata[8] & 255) - 40;
                            if (XBSRichanRuiQiCan.this.iOutsideTmpBK != i) {
                                XBSRichanRuiQiCan.this.iOutsideTmpBK = i;
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                                XBSRichanRuiQiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, XBSRichanRuiQiCan.mAirDataold, 0, 8);
                            if (!Arrays.equals(XBSRichanRuiQiCan.mAirData, XBSRichanRuiQiCan.mAirDataold)) {
                                ArrayCopyUtil.arraycopy(XBSRichanRuiQiCan.mAirDataold, 0, XBSRichanRuiQiCan.mAirData, 0, 8);
                                XBSRichanRuiQiCan.this.mHandler.sendEmptyMessage(4099);
                            }
                            XBSRichanRuiQiCan.this.mHandler.sendEmptyMessage(4096);
                            Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                            intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, XBSRichanRuiQiCan.this.mCarAirState);
                            XBSRichanRuiQiCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            EventUtils.sendBroadcast(XBSRichanRuiQiCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bydata);
                        }

                        public void setAirTemp(int iLeftTemp, int iRightTemp) {
                            String string;
                            String string2;
                            if (iLeftTemp == 36) {
                                string = XBSRichanRuiQiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeftTemp == 64) {
                                string = XBSRichanRuiQiCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (iLeftTemp == 255 || iLeftTemp <= 36 || iLeftTemp >= 64) ? "" : (((double) iLeftTemp) * 0.5d) + "°C";
                            }
                            String strLoadTempText = EventUtils.LoadTempText(XBSRichanRuiQiCan.mApp.getApplicationContext(), string, XBSRichanRuiQiCan.this.mbTmpUnitC);
                            if (!XBSRichanRuiQiCan.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            XBSRichanRuiQiCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            if (iRightTemp == 36) {
                                string2 = XBSRichanRuiQiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRightTemp == 64) {
                                string2 = XBSRichanRuiQiCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = iRightTemp != 255 ? (((double) iRightTemp) * 0.5d) + "°C" : "";
                            }
                            XBSRichanRuiQiCan.this.mCarAirState.m_byRighTemp = XBSRichanRuiQiCan.this.mCarAirState.bAirOn ? EventUtils.LoadTempText(XBSRichanRuiQiCan.mApp.getApplicationContext(), string2, XBSRichanRuiQiCan.this.mbTmpUnitC) : "";
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(XBSRichanRuiQiCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            XBSRichanRuiQiCan.mbyDoorData = (byte) (bydata[3] & 252);
                            if ((bydata[3] & 128) > 0) {
                                XBSRichanRuiQiCan.mbyDoorData = (byte) XBSRichanRuiQiCan.BIT_ON(XBSRichanRuiQiCan.mbyDoorData, 6);
                            } else {
                                XBSRichanRuiQiCan.mbyDoorData = (byte) XBSRichanRuiQiCan.BIT_OFF(XBSRichanRuiQiCan.mbyDoorData, 6);
                            }
                            if ((bydata[3] & 64) > 0) {
                                XBSRichanRuiQiCan.mbyDoorData = (byte) XBSRichanRuiQiCan.BIT_ON(XBSRichanRuiQiCan.mbyDoorData, 7);
                            } else {
                                XBSRichanRuiQiCan.mbyDoorData = (byte) XBSRichanRuiQiCan.BIT_OFF(XBSRichanRuiQiCan.mbyDoorData, 7);
                            }
                            if ((bydata[3] & 32) > 0) {
                                XBSRichanRuiQiCan.mbyDoorData = (byte) XBSRichanRuiQiCan.BIT_ON(XBSRichanRuiQiCan.mbyDoorData, 4);
                            } else {
                                XBSRichanRuiQiCan.mbyDoorData = (byte) XBSRichanRuiQiCan.BIT_OFF(XBSRichanRuiQiCan.mbyDoorData, 4);
                            }
                            if ((bydata[3] & 16) > 0) {
                                XBSRichanRuiQiCan.mbyDoorData = (byte) XBSRichanRuiQiCan.BIT_ON(XBSRichanRuiQiCan.mbyDoorData, 5);
                            } else {
                                XBSRichanRuiQiCan.mbyDoorData = (byte) XBSRichanRuiQiCan.BIT_OFF(XBSRichanRuiQiCan.mbyDoorData, 5);
                            }
                            if ((bydata[3] & 8) > 0) {
                                XBSRichanRuiQiCan.mbyDoorData = (byte) XBSRichanRuiQiCan.BIT_ON(XBSRichanRuiQiCan.mbyDoorData, 3);
                            } else {
                                XBSRichanRuiQiCan.mbyDoorData = (byte) XBSRichanRuiQiCan.BIT_OFF(XBSRichanRuiQiCan.mbyDoorData, 3);
                            }
                            if ((bydata[3] & 4) > 0) {
                                XBSRichanRuiQiCan.mbyDoorData = (byte) XBSRichanRuiQiCan.BIT_ON(XBSRichanRuiQiCan.mbyDoorData, 2);
                            } else {
                                XBSRichanRuiQiCan.mbyDoorData = (byte) XBSRichanRuiQiCan.BIT_OFF(XBSRichanRuiQiCan.mbyDoorData, 2);
                            }
                            Log.i(XBSRichanRuiQiCan.TAG, "mbyDoorData: " + ((int) XBSRichanRuiQiCan.mbyDoorData));
                            XBSRichanRuiQiCan.m_stBasicInfo.Gear = bydata[4] & 15;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            if (XBSRichanRuiQiCan.mbyDoorDataOld != XBSRichanRuiQiCan.mbyDoorData) {
                                XBSRichanRuiQiCan.mbyDoorDataOld = XBSRichanRuiQiCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, XBSRichanRuiQiCan.mbyDoorData);
                                XBSRichanRuiQiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            int unused = XBSRichanRuiQiCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = XBSRichanRuiQiCan.m_iWheelTrackData & 32767;
                            if ((XBSRichanRuiQiCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = XBSRichanRuiQiCan.BIT_ON((SupportMenu.USER_MASK - XBSRichanRuiQiCan.m_iWheelTrackData) / 242, 7);
                            } else {
                                iBIT_ON = i / 242;
                            }
                            if (XBSRichanRuiQiCan.mApp == null || XBSRichanRuiQiCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (XBSRichanRuiQiCan.mApp.getEvtService().IsBackCarConneted()) {
                                    XBSRichanRuiQiCan.sendBroadcastCanDataExtra(XBSRichanRuiQiCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(XBSRichanRuiQiCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 6) {
                                XBSRichanRuiQiCan.m_stBackRadarInfo[0] = (byte) XBSRichanRuiQiCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 6) {
                                XBSRichanRuiQiCan.m_stBackRadarInfo[1] = (byte) XBSRichanRuiQiCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 6) {
                                XBSRichanRuiQiCan.m_stBackRadarInfo[2] = (byte) XBSRichanRuiQiCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 6) {
                                XBSRichanRuiQiCan.m_stBackRadarInfo[3] = (byte) XBSRichanRuiQiCan.this.iRadarArray[bydata[6]];
                            }
                            EventUtils.sendBroadcastRadar(XBSRichanRuiQiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, new byte[]{1, XBSRichanRuiQiCan.m_stHeadRadarInfo[0], XBSRichanRuiQiCan.m_stHeadRadarInfo[1], XBSRichanRuiQiCan.m_stHeadRadarInfo[2], XBSRichanRuiQiCan.m_stHeadRadarInfo[3], XBSRichanRuiQiCan.m_stBackRadarInfo[0], XBSRichanRuiQiCan.m_stBackRadarInfo[1], XBSRichanRuiQiCan.m_stBackRadarInfo[2], XBSRichanRuiQiCan.m_stBackRadarInfo[3]});
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(XBSRichanRuiQiCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 6) {
                                XBSRichanRuiQiCan.m_stHeadRadarInfo[0] = (byte) XBSRichanRuiQiCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 6) {
                                XBSRichanRuiQiCan.m_stHeadRadarInfo[1] = (byte) XBSRichanRuiQiCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 6) {
                                XBSRichanRuiQiCan.m_stHeadRadarInfo[2] = (byte) XBSRichanRuiQiCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 6) {
                                XBSRichanRuiQiCan.m_stHeadRadarInfo[3] = (byte) XBSRichanRuiQiCan.this.iRadarArray[bydata[6]];
                            }
                            EventUtils.sendBroadcastRadar(XBSRichanRuiQiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, new byte[]{1, XBSRichanRuiQiCan.m_stHeadRadarInfo[0], XBSRichanRuiQiCan.m_stHeadRadarInfo[1], XBSRichanRuiQiCan.m_stHeadRadarInfo[2], XBSRichanRuiQiCan.m_stHeadRadarInfo[3], XBSRichanRuiQiCan.m_stBackRadarInfo[0], XBSRichanRuiQiCan.m_stBackRadarInfo[1], XBSRichanRuiQiCan.m_stBackRadarInfo[2], XBSRichanRuiQiCan.m_stBackRadarInfo[3]});
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            XBSRichanRuiQiCan.this.iCarSpeed = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[3] & 255);
                            Log.i(XBSRichanRuiQiCan.TAG, "****CarSpeed ****: " + XBSRichanRuiQiCan.this.iCarSpeed);
                            byte[] bArr = {(byte) XBSRichanRuiQiCan.this.iCarSpeed, (byte) (bydata[6] & 255), (byte) (bydata[5] & 255)};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            XBSRichanRuiQiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(XBSRichanRuiQiCan.TAG, "strCanVer: " + str);
                            if (XBSRichanRuiQiCan.mApp == null || XBSRichanRuiQiCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                XBSRichanRuiQiCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanControlCmd(byte[] bydata) {
                            Log.i(XBSRichanRuiQiCan.TAG, "OnHandleCanControlCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) > 0) {
                                XBSRichanRuiQiCan.m_stBasicInfo.bAutomaticSpeedLock = true;
                            } else {
                                XBSRichanRuiQiCan.m_stBasicInfo.bAutomaticSpeedLock = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                XBSRichanRuiQiCan.m_stBasicInfo.bFoldBackMirror = true;
                            } else {
                                XBSRichanRuiQiCan.m_stBasicInfo.bFoldBackMirror = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XBSRichanRuiQiCan.m_stBasicInfo.bShutDownAutoUnlock = true;
                            } else {
                                XBSRichanRuiQiCan.m_stBasicInfo.bShutDownAutoUnlock = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XBSRichanRuiQiCan.m_stBasicInfo.bTurnSignalAssistLight = true;
                            } else {
                                XBSRichanRuiQiCan.m_stBasicInfo.bTurnSignalAssistLight = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XBSRichanRuiQiCan.m_stBasicInfo.bFollowHomeWithTheLights = true;
                            } else {
                                XBSRichanRuiQiCan.m_stBasicInfo.bFollowHomeWithTheLights = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanAlarmPromptInfoCmd(byte[] bydata) {
                            Log.i(XBSRichanRuiQiCan.TAG, "OnHandleCanAlarmPromptInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            XBSRichanRuiQiCan.m_stBasicInfo.iAlarmPrompt = bydata[3] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSilentSignalInfoCmd(byte[] bydata) {
                            Log.i(XBSRichanRuiQiCan.TAG, "OnHandleCanSilentSignalInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            boolean zIsMuteOn = false;
                            try {
                                if (XBSRichanRuiQiCan.mApp != null && XBSRichanRuiQiCan.mApp.getEvtService() != null) {
                                    zIsMuteOn = XBSRichanRuiQiCan.mApp.getEvtService().IsMuteOn();
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            if ((bydata[3] & 1) > 0) {
                                if (zIsMuteOn) {
                                    return;
                                }
                                XBSRichanRuiQiCan.sendBroadcastCanKeyExtra(XBSRichanRuiQiCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 17);
                            } else if (zIsMuteOn) {
                                XBSRichanRuiQiCan.sendBroadcastCanKeyExtra(XBSRichanRuiQiCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 17);
                            }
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
        Log.i(TAG, "bydata***: " + EventUtils.bytesToHexString(czData));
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

    public void initWheelText(final int min, final int max, final int step, final boolean isC, final boolean loHi, boolean showTempLevel) {
        Log.i(TAG, "initWheelText: " + min + " | " + max);
        this.leftTemp = (TempPickerView) this.mCarAirView.findViewById(R.id.leftTemp);
        this.rightTemp = (TempPickerView) this.mCarAirView.findViewById(R.id.rightTemp);
        TempPickerView tempPickerView = this.leftTemp;
        if (tempPickerView != null) {
            tempPickerView.setOnSelectListener(this);
        }
        TempPickerView tempPickerView2 = this.rightTemp;
        if (tempPickerView2 != null) {
            tempPickerView2.setOnSelectListener(this);
        }
        Log.i(TAG, "initWheelText: leftTemp == " + this.leftTemp);
        TempPickerView tempPickerView3 = this.leftTemp;
        if (tempPickerView3 != null) {
            tempPickerView3.post(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.XBSRichanRuiQiCan.5
                @Override // java.lang.Runnable
                public void run() {
                    ArrayList arrayList = new ArrayList();
                    if (loHi) {
                        arrayList.add(XBSRichanRuiQiCan.this.mContext.getString(R.string.lbl_hi));
                    }
                    int i = max;
                    while (i >= min) {
                        if (isC) {
                            arrayList.add((i * 0.1f) + "℃");
                        } else {
                            arrayList.add((i / 10) + "℉");
                        }
                        i -= step;
                    }
                    if (loHi) {
                        arrayList.add(XBSRichanRuiQiCan.this.mContext.getString(R.string.lbl_lo));
                    }
                    Log.i(XBSRichanRuiQiCan.TAG, "run: list == " + arrayList);
                    if (XBSRichanRuiQiCan.this.leftTemp != null) {
                        XBSRichanRuiQiCan.this.leftTemp.setData(arrayList);
                    }
                    if (XBSRichanRuiQiCan.this.rightTemp != null) {
                        XBSRichanRuiQiCan.this.rightTemp.setData(arrayList);
                    }
                }
            });
        }
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = 0;
        if (getContext() != null && !DateFormat.is24HourFormat(getContext())) {
            i = -128;
        }
        bArr[2] = (byte) (calendar.get(1) - 2000);
        bArr[3] = (byte) (calendar.get(2) + 1);
        bArr[4] = (byte) calendar.get(5);
        bArr[5] = (byte) (calendar.get(11) + i);
        bArr[6] = (byte) calendar.get(12);
        bArr[7] = (byte) calendar.get(13);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 1, 51};
        if (this.mAirSupplierID == 15) {
            bArr[0] = -109;
        }
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
    }

    public void OnRefreshCanAirInfo() {
        boolean z;
        Log.i(TAG, "OnRefreshCanAirInfo");
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnFWndWiperHeat, this.mCarAirState.bFrontHotOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnFanMid, this.mCarAirState.bFunDirectLevel);
        setAirBtnColor(R.id.btnFanDown, this.mCarAirState.bFunDirectFoot);
        setAirBtnColor(R.id.btnDownUp, this.mCarAirState.bFunDirectHeadFoot);
        setAirBtnColor(R.id.btnDownMid, this.mCarAirState.bFunDirectLevelFoot);
        setAirBtnColor(R.id.btnFWndDefrost, this.mCarAirState.bFunDirectHead);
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
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnRUpWnd, this.mCarAirState.bRUpWnd);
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
    }

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        Log.i(TAG, "setAirFanLevel: ");
        if (level < 0) {
            level = 0;
        }
        if (level > 7) {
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

    public void sendTouchPos(int x, int y, int downUpState) {
        byte[] bArr = new byte[9];
        bArr[0] = 46;
        bArr[1] = EventUtils.MCU_KEY_SPLIT_SCREEN;
        bArr[2] = 5;
        bArr[3] = (byte) ((x & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
        bArr[4] = (byte) (x & 255);
        bArr[5] = (byte) ((y & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
        bArr[6] = (byte) (y & 255);
        bArr[7] = (byte) downUpState;
        bArr[8] = (byte) (((((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) + bArr[5]) + bArr[6]) + bArr[7]) ^ 255);
        CanApp canApp = mApp;
        if (canApp == null || canApp.getEvtService() == null) {
            return;
        }
        try {
            byte[] bArr2 = new byte[11];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 9);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendTouchPosCusp(int x, int y, int downUpState) {
        byte[] bArr = new byte[9];
        bArr[0] = 46;
        bArr[1] = EventUtils.CMD_SYS_RTC_TIME;
        bArr[2] = 5;
        bArr[3] = (byte) downUpState;
        bArr[4] = (byte) ((x & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
        bArr[5] = (byte) (x & 255);
        bArr[6] = (byte) ((y & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
        bArr[7] = (byte) (y & 255);
        bArr[8] = (byte) (((((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) + bArr[5]) + bArr[6]) + bArr[7]) ^ 255);
        CanApp canApp = mApp;
        if (canApp == null || canApp.getEvtService() == null) {
            return;
        }
        try {
            byte[] bArr2 = new byte[11];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 9);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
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
}
