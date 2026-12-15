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
import android.os.UserHandle;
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
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.szchoiceway.CarAirClickWithVoice;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.CanbusRecDataService;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.MultipleUtils;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class RichanXBSCan extends View implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener, CanbusRecDataService.OnCanProcessCmd {
    public static final byte CAN_AIR_INFO_CMD = 85;
    public static final byte CAN_AMPLFIER_INFO = -109;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 30;
    public static final byte CAN_BACK_RADAR_INFO_CUSP_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_ACCELERATION_BRAKING_STATUS_INFO = -46;
    public static final byte CAN_CAR_ACCEL_BRAKING_G_INFO = -45;
    public static final byte CAN_CAR_CONTROL_INFO_CMD1 = 109;
    public static final byte CAN_CAR_CORNERING_G_INFO = -44;
    public static final byte CAN_CAR_RADAR_INFO_CMD1 = 108;
    public static final byte CAN_CAR_SPEED_INFO_CMD1 = 106;
    public static final byte CAN_CAR_STATUS_INFO = -47;
    public static final byte CAN_COMMAND_KEY_CMD = 49;
    public static final byte CAN_ENGINE_SPEED_CMD1 = 104;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 29;
    public static final byte CAN_FRONT_RADAR_INFO_CUSP_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_MSG_AVM_INFO = 111;
    public static final byte CAN_MSG_CONTROL_INFO_CMD1 = 113;
    public static final byte CAN_MSG_MILE_INFO_CMD = 107;
    public static final byte CAN_MSG_REAR_DISPLAY_INFO_CMD = 114;
    public static final byte CAN_MSG_REAR_DISPLAY_INFO_CMD2 = 115;
    public static final byte CAN_MSG_SONAR_INFO = 112;
    public static final byte CAN_MSG_TYRE_INFO_CMD = 110;
    public static final byte CAN_TURN_LIGHT_INFO_CMD1 = 82;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_VERSION_CMD_0x7F = 127;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final int MSG_START_ANIM_CAR_EVENT = 4168;
    private static final int MSG_START_ANIM_EVENT = 4169;
    private static final int MSG_STOP_ANIM_EVENT = 4170;
    protected static final String TAG = "RichanXBSCan";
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
    int iOutsideTmpBK;
    public int[] iRadarArray;
    private int iRecAirDate0x55Length;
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
    private WindowManager wm;
    private WindowManager.LayoutParams wmCarAirParams;
    private static Object mObject = new Object();
    private static byte[] mAirData = new byte[10];
    private static byte[] m_stBackRadarInfo = new byte[4];
    private static byte[] m_stHeadRadarInfo = new byte[4];
    private static byte[] mAirDataold = new byte[10];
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

    static /* synthetic */ int access$2108() {
        int i = receive_can_key_time;
        receive_can_key_time = i + 1;
        return i;
    }

    public RichanXBSCan(Context context) {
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
        this.mBnrRichanEvt = new BnrRichanClickEvent();
        this.mVWClickEvt = new VWClickEvent();
        this.mBtnDelLongClick = null;
        this.mAirSupplierID = 0;
        this.iRadarArray = new int[9];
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
        this.mMyTouchEvt = new View.OnTouchListener() { // from class: com.szchoiceway.canbus.RiChan.RichanXBSCan.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                int action = event.getAction();
                if (action == 0) {
                    RichanXBSCan.this.mPosX = event.getX();
                    RichanXBSCan.this.mPosY = event.getY();
                    return false;
                }
                if (action != 1) {
                    if (action != 2) {
                        return false;
                    }
                    RichanXBSCan.this.mCurPosX = event.getX();
                    RichanXBSCan.this.mCurPosY = event.getY();
                    return false;
                }
                RichanXBSCan.this.mCurPosX = event.getX();
                RichanXBSCan.this.mCurPosY = event.getY();
                Log.i(RichanXBSCan.TAG, "mCarAirView mCurPosX = " + RichanXBSCan.this.mCurPosX + ", mCurPosY = " + RichanXBSCan.this.mCurPosY);
                if (RichanXBSCan.this.mCurPosY - RichanXBSCan.this.mPosY > 0.0f && Math.abs(RichanXBSCan.this.mCurPosY - RichanXBSCan.this.mPosY) > 250.0f) {
                    Log.i(RichanXBSCan.TAG, "向下滑動");
                    if (!RichanXBSCan.this.mIsCarAirShow) {
                        return false;
                    }
                    RichanXBSCan.this.mHandler.removeMessages(4097);
                    RichanXBSCan.this.mHandler.sendEmptyMessageDelayed(4097, 0L);
                    return false;
                }
                if (RichanXBSCan.this.mCurPosY - RichanXBSCan.this.mPosY < 0.0f && Math.abs(RichanXBSCan.this.mCurPosY - RichanXBSCan.this.mPosY) > 250.0f) {
                    Log.i(RichanXBSCan.TAG, "向上滑动");
                    return false;
                }
                if (RichanXBSCan.this.mCurPosX - RichanXBSCan.this.mPosX > 0.0f && Math.abs(RichanXBSCan.this.mCurPosX - RichanXBSCan.this.mPosX) > 250.0f) {
                    Log.i(RichanXBSCan.TAG, "向右滑动");
                    return false;
                }
                if (RichanXBSCan.this.mCurPosX - RichanXBSCan.this.mPosX >= 0.0f || Math.abs(RichanXBSCan.this.mCurPosX - RichanXBSCan.this.mPosX) <= 250.0f) {
                    return false;
                }
                Log.i(RichanXBSCan.TAG, "向左滑动");
                return false;
            }
        };
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.RichanXBSCan.4
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    if (messageObtainMessage.arg2 == 1) {
                        RichanXBSCan.this.sendBuickCarKey(msg.arg1, (byte) 2);
                    } else {
                        RichanXBSCan.this.sendBuickAirkey(msg.arg1, (byte) 2);
                    }
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                    return;
                }
                if (i == RichanXBSCan.WHAT_HIDE_AIR_WND) {
                    Log.i(RichanXBSCan.TAG, "Hide Air Wnd");
                    return;
                }
                if (i == RichanXBSCan.WHAT_CAN_CAR_CONSOLE_EVT) {
                    RichanXBSCan.this.OnStartActivity();
                    return;
                }
                if (i == 4096) {
                    RichanXBSCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4097) {
                    Log.i(RichanXBSCan.TAG, "WHAT_AUTO_EXIT");
                    RichanXBSCan.this.hideCarAirWnd();
                    return;
                }
                if (i == 4099) {
                    RichanXBSCan.this.showCarAirWnd();
                    return;
                }
                if (i != 4100) {
                    switch (i) {
                        case 4146:
                            if (!RichanXBSCan.this.mIsXFYCanBox) {
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, RichanXBSCan.mbyDoorData);
                                RichanXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                RichanXBSCan.this.sendQToCan((byte) 36, (byte) 0);
                                RichanXBSCan.this.sendQToCan((byte) 48, (byte) 0);
                                RichanXBSCan.this.sendQToCan((byte) 85, (byte) 0);
                                if (RichanXBSCan.this.mAirSupplierID == 15) {
                                    RichanXBSCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                }
                            }
                            break;
                        case RichanXBSCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            try {
                                if (RichanXBSCan.mApp != null && RichanXBSCan.mApp.getEvtService() != null && RichanXBSCan.mApp.getEvtService().IsBackCarConneted()) {
                                    RichanXBSCan.this.sendQToCan((byte) 41, (byte) 0);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            RichanXBSCan.this.sendQToCan((byte) 104, (byte) 0);
                            RichanXBSCan.this.sendQToCan((byte) 106, (byte) 0);
                            RichanXBSCan.this.mHandler.removeMessages(RichanXBSCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                            RichanXBSCan.this.mHandler.sendEmptyMessageDelayed(RichanXBSCan.WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
                            if (RichanXBSCan.bFirstPowerOn) {
                                boolean unused = RichanXBSCan.bFirstPowerOn = false;
                                RichanXBSCan.this.sendQToCan((byte) 85, (byte) 0);
                                RichanXBSCan.this.sendQToCan((byte) 36, (byte) 0);
                                RichanXBSCan.this.sendQToCan((byte) 82, (byte) 0);
                                RichanXBSCan.this.sendQToCan((byte) 48, (byte) 0);
                                RichanXBSCan.this.sendQToCan((byte) 108, (byte) 0);
                                RichanXBSCan.this.sendQToCan((byte) 109, (byte) 0);
                                RichanXBSCan.this.sendQToCan((byte) 111, (byte) 0);
                                RichanXBSCan.this.sendQToCan((byte) 113, (byte) 0);
                                RichanXBSCan.this.SendCmdLstToCanbus(new byte[]{104, 1, 1});
                                RichanXBSCan.this.SendCmdLstToCanbus(new byte[]{106, 1, 1});
                                if (RichanXBSCan.this.mAirSupplierID != 15) {
                                    if (RichanXBSCan.this.mAirSupplierID == 5) {
                                        int recordInteger = RichanXBSCan.this.mProvider.getRecordInteger("Sys_CarInfor_ID", 0);
                                        byte[] bArr = {-30, 1, 0};
                                        if (RichanXBSCan.this.mCarType == 179) {
                                            if (recordInteger == 1) {
                                                bArr[2] = 7;
                                            } else if (recordInteger == 2) {
                                                bArr[2] = 11;
                                            } else {
                                                bArr[2] = 5;
                                            }
                                        } else if (RichanXBSCan.this.mCarType == 178) {
                                            if (recordInteger == 1) {
                                                bArr[2] = 6;
                                            } else if (recordInteger == 2) {
                                                bArr[2] = 10;
                                            } else {
                                                bArr[2] = 4;
                                            }
                                        }
                                        RichanXBSCan.this.SendCmdLstToCanbus(bArr);
                                    } else if (RichanXBSCan.this.mAirSupplierID == 11) {
                                        int recordInteger2 = RichanXBSCan.this.mProvider.getRecordInteger("Sys_CarInfor_ID", 0);
                                        byte[] bArr2 = {-49, 2, 96, 0};
                                        if (recordInteger2 == 1 || recordInteger2 == 2) {
                                            bArr2[3] = 1;
                                        } else {
                                            bArr2[3] = 0;
                                        }
                                        RichanXBSCan.this.SendCmdLstToCanbus(bArr2);
                                    }
                                } else {
                                    RichanXBSCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                    byte[] bArr3 = {-108, 1, 80};
                                    if (RichanXBSCan.this.mCarType == 179) {
                                        bArr3[2] = 82;
                                    }
                                    RichanXBSCan.this.SendCmdLstToCanbus(bArr3);
                                }
                            }
                            break;
                        case RichanXBSCan.WHAT_SEND_CAN_BT_STATUS_EVT /* 4148 */:
                            RichanXBSCan.this.SendPhoneInfo();
                            RichanXBSCan.this.mHandler.removeMessages(RichanXBSCan.WHAT_SEND_CAN_BT_STATUS_EVT);
                            RichanXBSCan.this.mHandler.sendEmptyMessageDelayed(RichanXBSCan.WHAT_SEND_CAN_BT_STATUS_EVT, 2000L);
                            break;
                        case RichanXBSCan.WHAT_SEND_CAN_MAIL_VOL_EVT /* 4149 */:
                            RichanXBSCan.this.SendPhoneInfo();
                            RichanXBSCan.this.mHandler.removeMessages(RichanXBSCan.WHAT_SEND_CAN_MAIL_VOL_EVT);
                            RichanXBSCan.this.mHandler.sendEmptyMessageDelayed(RichanXBSCan.WHAT_SEND_CAN_MAIL_VOL_EVT, 2000L);
                            break;
                        default:
                            switch (i) {
                                case 4168:
                                    if (RichanXBSCan.this.mAnimCarDrawable != null && !RichanXBSCan.this.mAnimCarDrawable.isRunning() && RichanXBSCan.this.bAccAnimStatus) {
                                        RichanXBSCan.this.bAccAnimStatus = false;
                                        RichanXBSCan.this.mAnimCarDrawable.start();
                                        RichanXBSCan richanXBSCan = RichanXBSCan.this;
                                        richanXBSCan.setAirWindModeAnimStart(richanXBSCan.iCarAirDuration);
                                        break;
                                    }
                                    break;
                                case 4169:
                                    if (RichanXBSCan.this.mAnimCarDrawable != null && RichanXBSCan.this.mAnimCarDrawable.isRunning()) {
                                        RichanXBSCan.this.mAnimCarDrawable.stop();
                                    }
                                    if (RichanXBSCan.this.mCarAirState.bFunDirectLevel || RichanXBSCan.this.mCarAirState.bFunDirectHead || RichanXBSCan.this.mCarAirState.bFunDirectFoot) {
                                        if (RichanXBSCan.this.mimgCarAirBlowAmin != null) {
                                            RichanXBSCan.this.mimgCarAirBlowAmin.setVisibility(0);
                                        }
                                        if (RichanXBSCan.this.mAnimAirBlowDrawable != null && !RichanXBSCan.this.mAnimAirBlowDrawable.isRunning()) {
                                            RichanXBSCan.this.mAnimAirBlowDrawable.start();
                                        }
                                    } else if (RichanXBSCan.this.mimgCarAirBlowAmin != null) {
                                        RichanXBSCan.this.mimgCarAirBlowAmin.setVisibility(8);
                                    }
                                    removeMessages(4170);
                                    sendEmptyMessageDelayed(4170, 3000L);
                                    break;
                                case 4170:
                                    if (RichanXBSCan.this.mAnimAirBlowDrawable != null && RichanXBSCan.this.mAnimAirBlowDrawable.isRunning()) {
                                        RichanXBSCan.this.mAnimAirBlowDrawable.stop();
                                        break;
                                    }
                                    break;
                            }
                            break;
                    }
                    return;
                }
                RichanXBSCan.this.checkTopActivtyChange();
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
        this.mUINumber = this.mProvider.getRecordInteger("Sys_UINumber", 0);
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
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mConfiguration = new Configuration(this.mContext.getResources().getConfiguration());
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
        if (this.mCarType == 178) {
            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_camry_low, null);
        } else {
            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_tule_hi, null);
        }
        this.mCarAirView.setFocusable(true);
        this.mCarAirView.setFocusableInTouchMode(true);
        this.mCarAirView.requestFocus();
        this.mCarAirView.setOnKeyListener(new View.OnKeyListener() { // from class: com.szchoiceway.canbus.RiChan.RichanXBSCan.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (keyCode != 4) {
                    return true;
                }
                RichanXBSCan.this.mHandler.sendEmptyMessage(4097);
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
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnRWnd, R.id.btnRearLock, R.id.btnRUpWnd, R.id.btnHuafen, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnRightSeatHot};
        for (int i = 0; i < 16; i++) {
            ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(iArr[i]);
            if (imageButton != null) {
                setImageButtonColor(imageButton, ContextCompat.getColor(this.mContext, this.mNightMode ? R.color.color_airBtn_normal_night : R.color.color_airBtn_normal));
            }
        }
        int[] iArr2 = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnRearLock, R.id.btnRUpWnd, R.id.btnLeftSeatHot, R.id.btnRightSeatHot, R.id.btnManIcon};
        int[] iArr3 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub};
        for (int i2 = 0; i2 < 16; i2++) {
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

    class BnrRichanClickEvent implements View.OnClickListener, View.OnTouchListener {
        BnrRichanClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            int i;
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    i = 10;
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    i = 9;
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    i = 3;
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    i = 2;
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    i = 5;
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    i = 4;
                    break;
                default:
                    return false;
            }
            if (event.getAction() == 0) {
                RichanXBSCan.this.mHandler.removeMessages(508);
                if (i > 0) {
                    RichanXBSCan.this.sendBuickAirkey(i, (byte) 1);
                    Message messageObtainMessage = RichanXBSCan.this.mHandler.obtainMessage();
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = i;
                    messageObtainMessage.arg2 = 2;
                    RichanXBSCan.this.mHandler.sendMessageDelayed(messageObtainMessage, 400L);
                }
            } else if (event.getAction() == 1) {
                RichanXBSCan.this.mHandler.removeMessages(508);
                if (i > 0) {
                    RichanXBSCan.this.sendBuickAirkey(i, (byte) 0);
                }
                if (i == 9) {
                    RichanXBSCan.this.setRotateAnimStart(R.id.btnFanSub);
                } else if (i == 10) {
                    RichanXBSCan.this.setRotateAnimStart(R.id.btnFanAdd);
                }
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(RichanXBSCan.TAG, "onClick == " + v.getId());
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    RichanXBSCan.this.sendBuickAirkey(23, (byte) 1);
                    RichanXBSCan.this.sendBuickAirkey(23, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    RichanXBSCan.this.sendBuickAirkey(21, (byte) 1);
                    RichanXBSCan.this.sendBuickAirkey(21, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    RichanXBSCan.this.sendBuickAirkey(25, (byte) 1);
                    RichanXBSCan.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    RichanXBSCan.this.sendBuickAirkey(16, (byte) 1);
                    RichanXBSCan.this.sendBuickAirkey(16, (byte) 0);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    RichanXBSCan.this.sendBuickAirkey(18, (byte) 1);
                    RichanXBSCan.this.sendBuickAirkey(18, (byte) 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    RichanXBSCan.this.sendBuickAirkey(19, (byte) 1);
                    RichanXBSCan.this.sendBuickAirkey(19, (byte) 0);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    RichanXBSCan.this.sendBuickAirkey(8, (byte) 1);
                    RichanXBSCan.this.sendBuickAirkey(8, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    RichanXBSCan.this.sendBuickAirkey(7, (byte) 1);
                    RichanXBSCan.this.sendBuickAirkey(7, (byte) 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    RichanXBSCan.this.sendBuickAirkey(11, (byte) 1);
                    RichanXBSCan.this.sendBuickAirkey(11, (byte) 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    RichanXBSCan.this.sendBuickAirkey(36, (byte) 1);
                    RichanXBSCan.this.sendBuickAirkey(36, (byte) 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    RichanXBSCan.this.sendBuickAirkey(1, (byte) 1);
                    RichanXBSCan.this.sendBuickAirkey(1, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    RichanXBSCan.this.sendBuickAirkey(20, (byte) 1);
                    RichanXBSCan.this.sendBuickAirkey(20, (byte) 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    RichanXBSCan.this.sendBuickAirkey(13, (byte) 1);
                    RichanXBSCan.this.sendBuickAirkey(13, (byte) 0);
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
                if (RichanXBSCan.this.mBtnDelLongClick != null) {
                    return RichanXBSCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                }
                return false;
            }
            if (RichanXBSCan.this.mBtnDelLongClick != null) {
                RichanXBSCan.this.mBtnDelLongClick.exitThread();
                RichanXBSCan.this.mBtnDelLongClick = null;
            }
            RichanXBSCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
            RichanXBSCan.this.mBtnDelLongClick.setView(v, this, this);
            RichanXBSCan.this.mBtnDelLongClick.start();
            RichanXBSCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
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
                    RichanXBSCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    RichanXBSCan.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    RichanXBSCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    RichanXBSCan.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    RichanXBSCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    RichanXBSCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    if (RichanXBSCan.this.mAirSupplierID == 11 || RichanXBSCan.this.mAirSupplierID == 5 || RichanXBSCan.this.mAirSupplierID == 15) {
                        RichanXBSCan.this.sendVWAirKey(38);
                    } else {
                        RichanXBSCan.this.sendVWAirKey(3);
                    }
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    RichanXBSCan.this.sendVWAirKey(20);
                    RichanXBSCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    RichanXBSCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    RichanXBSCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    RichanXBSCan.this.sendVWAirKey(21);
                    RichanXBSCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    RichanXBSCan.this.sendVWAirKey(15);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (RichanXBSCan.this.bYouTaiCar) {
                        RichanXBSCan.this.sendVWAirKey(11);
                    } else {
                        RichanXBSCan.this.sendVWAirKey(9);
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if (RichanXBSCan.this.bYouTaiCar) {
                        RichanXBSCan.this.sendVWAirKey(12);
                    } else {
                        RichanXBSCan.this.sendVWAirKey(10);
                    }
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    RichanXBSCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    RichanXBSCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    RichanXBSCan.this.sendVWAirKey(1);
                    break;
                case R.id.btnRUpWnd /* -1609954546 */:
                    RichanXBSCan.this.sendVWAirKey(49);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    RichanXBSCan.this.sendVWAirKey(4);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    RichanXBSCan.this.sendVWAirKey(48);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (RichanXBSCan.this.bYouTaiCar) {
                        RichanXBSCan.this.sendVWAirKey(9);
                    } else {
                        RichanXBSCan.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (RichanXBSCan.this.bYouTaiCar) {
                        RichanXBSCan.this.sendVWAirKey(10);
                    } else {
                        RichanXBSCan.this.sendVWAirKey(12);
                    }
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    RichanXBSCan.this.sendVWAirKey(14);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    RichanXBSCan.this.sendVWAirKey(20);
                    RichanXBSCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    RichanXBSCan.this.sendVWAirKey(21);
                    RichanXBSCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (RichanXBSCan.this.bYouTaiCar) {
                        RichanXBSCan.this.sendVWAirKey(11);
                    } else {
                        RichanXBSCan.this.sendVWAirKey(9);
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if (RichanXBSCan.this.bYouTaiCar) {
                        RichanXBSCan.this.sendVWAirKey(12);
                    } else {
                        RichanXBSCan.this.sendVWAirKey(10);
                    }
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (RichanXBSCan.this.bYouTaiCar) {
                        RichanXBSCan.this.sendVWAirKey(9);
                    } else {
                        RichanXBSCan.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (RichanXBSCan.this.bYouTaiCar) {
                        RichanXBSCan.this.sendVWAirKey(10);
                    } else {
                        RichanXBSCan.this.sendVWAirKey(12);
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

    void sendVWAirKey(int key) {
        Log.i(TAG, "send AirKey key: " + key);
        sendTuleAirKey(key);
    }

    public void sendTuleAirKey(int key) {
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

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                RichanXBSCan.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                try {
                    if (RichanXBSCan.mApp == null || RichanXBSCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode = RichanXBSCan.mApp.getEvtService().getValidMode();
                    if (validMode == 11 || validMode == 10) {
                        int validCurTrack = RichanXBSCan.mApp.getEvtService().getValidCurTrack() + 1;
                        int validTotTrack = RichanXBSCan.mApp.getEvtService().getValidTotTrack();
                        int secFromPosition = RichanXBSCan.this.getSecFromPosition(RichanXBSCan.mApp.getEvtService().getValidCurTime());
                        int minFromPosition = RichanXBSCan.this.getMinFromPosition(RichanXBSCan.mApp.getEvtService().getValidCurTime());
                        byte[] bArr = {-64, 8, 8, 19, 0, 0, 0, 0, 0, 0};
                        bArr[4] = (byte) (validCurTrack & 255);
                        bArr[5] = (byte) ((validCurTrack >> 8) & 255);
                        bArr[6] = (byte) (validTotTrack & 255);
                        bArr[7] = (byte) ((validTotTrack >> 8) & 255);
                        bArr[8] = (byte) minFromPosition;
                        bArr[9] = (byte) secFromPosition;
                        RichanXBSCan.this.SendCmdLstToCanbus(bArr);
                        return;
                    }
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                RichanXBSCan.this.SendVolInfo();
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (RichanXBSCan.mApp == null || RichanXBSCan.mApp.getEvtService() == null) {
                        return;
                    }
                    RichanXBSCan.this.miValidMode = RichanXBSCan.mApp.getEvtService().getValidMode();
                    Log.i(RichanXBSCan.TAG, "****iValidMode**** == " + RichanXBSCan.this.miValidMode);
                    RichanXBSCan richanXBSCan = RichanXBSCan.this;
                    richanXBSCan.SendModeInfo(richanXBSCan.miValidMode);
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(RichanXBSCan.TAG, "onReceive WHAT_SHOW_WND");
                RichanXBSCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                int intExtra = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                RichanXBSCan.this.mBTConnectState = intExtra;
                RichanXBSCan.this.mHandler.sendEmptyMessage(4102);
                if (RichanXBSCan.this.mBTConnectOldState != RichanXBSCan.this.mBTConnectState) {
                    RichanXBSCan richanXBSCan2 = RichanXBSCan.this;
                    richanXBSCan2.mBTConnectOldState = richanXBSCan2.mBTConnectState;
                    if (RichanXBSCan.this.mBTConnectState == 3) {
                        try {
                            if (RichanXBSCan.mApp != null && RichanXBSCan.mApp.getEvtService() != null) {
                                RichanXBSCan.this.miValidMode = RichanXBSCan.mApp.getEvtService().getValidMode();
                                Log.i(RichanXBSCan.TAG, "****mBTConnectState**** == " + RichanXBSCan.this.mBTConnectState);
                                Log.i(RichanXBSCan.TAG, "****miValidMode**** == " + RichanXBSCan.this.miValidMode);
                                RichanXBSCan richanXBSCan3 = RichanXBSCan.this;
                                richanXBSCan3.SendModeInfo(richanXBSCan3.miValidMode);
                            }
                        } catch (RemoteException e3) {
                            e3.printStackTrace();
                        }
                    }
                }
                boolean z = (intExtra & 255) >= 4;
                if (z != RichanXBSCan.this.mIsSpeakingMode) {
                    RichanXBSCan.this.mIsSpeakingMode = z;
                    RichanXBSCan richanXBSCan4 = RichanXBSCan.this;
                    richanXBSCan4.sendKspBTStatus(richanXBSCan4.mIsSpeakingMode);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                RichanXBSCan.this.mX = intent.getIntExtra("xx", 0);
                RichanXBSCan.this.mY = intent.getIntExtra("yy", 0);
                RichanXBSCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                RichanXBSCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                RichanXBSCan.this.downUpState = intent.getIntExtra("State", 0);
                Log.i(RichanXBSCan.TAG, "mX = " + RichanXBSCan.this.mX + ", mY = " + RichanXBSCan.this.mY);
                RichanXBSCan richanXBSCan5 = RichanXBSCan.this;
                richanXBSCan5.mXpos = (int) (((((double) richanXBSCan5.mX) * 1.0d) / ((double) RichanXBSCan.this.mScreenWidth)) * 800.0d);
                RichanXBSCan richanXBSCan6 = RichanXBSCan.this;
                richanXBSCan6.mYpos = (int) (((((double) richanXBSCan6.mY) * 1.0d) / ((double) RichanXBSCan.this.mScreenHeight)) * 480.0d);
                if (RichanXBSCan.this.mAirSupplierID == 15) {
                    RichanXBSCan richanXBSCan7 = RichanXBSCan.this;
                    richanXBSCan7.sendTouchPosCusp(richanXBSCan7.mXpos, RichanXBSCan.this.mYpos, RichanXBSCan.this.downUpState);
                } else {
                    RichanXBSCan richanXBSCan8 = RichanXBSCan.this;
                    richanXBSCan8.sendTouchPos(richanXBSCan8.mXpos, RichanXBSCan.this.mYpos, RichanXBSCan.this.downUpState);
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
                Log.i(RichanXBSCan.TAG, "check sum =error:: " + EventUtils.bytesToHexString(bybuf));
            }
            try {
                if (RichanXBSCan.this.mProcessHandler != null) {
                    RichanXBSCan.this.mProcessHandler.sendMessage(RichanXBSCan.this.mProcessHandler.obtainMessage(bybuf[1], bybuf));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.RichanXBSCan.3
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    RichanXBSCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.RichanXBSCan.3.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                RichanXBSCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            RichanXBSCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(RichanXBSCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -109) {
                                OnHandleAmplifierCmd(bydata);
                                return;
                            }
                            if (b == 32) {
                                OnHandleCanKeyCmd(bydata);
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
                            if (b == 82) {
                                OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b == 85) {
                                OnHandleCanAirCmd(bydata);
                                return;
                            }
                            if (b == 104) {
                                OnHandleCanEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b != 127) {
                                if (b != 29) {
                                    if (b != 30) {
                                        switch (b) {
                                            case -47:
                                                OnHandleCanUnitsInfoCmd(bydata);
                                                break;
                                            case -46:
                                                OnHandleCanbrakingInfoCmd(bydata);
                                                break;
                                            case -45:
                                                onhandlecanaccelinfocmd(bydata);
                                                break;
                                            case -44:
                                                onhandlecanCorneringinfocmd(bydata);
                                                break;
                                            default:
                                                switch (b) {
                                                    case 34:
                                                        break;
                                                    case 35:
                                                        break;
                                                    case 36:
                                                        OnHandleCanBasicStatusCmd(bydata);
                                                        break;
                                                    default:
                                                        switch (b) {
                                                            case 106:
                                                                OnHandleCanCarSpeedInfoCmd(bydata);
                                                                break;
                                                            case 107:
                                                                OnHandleCanMileInfoCmd(bydata);
                                                                break;
                                                            case 108:
                                                                OnHandleCanRadarSetInfoCmd(bydata);
                                                                break;
                                                            case 109:
                                                                OnHandleCanControlCmd(bydata);
                                                                break;
                                                            case 110:
                                                                OnHandleCanTyreInfoCmd(bydata);
                                                                break;
                                                            case 111:
                                                                OnHandleCanAVMInfoCmd(bydata);
                                                                break;
                                                            case 112:
                                                                OnHandleCanSonarInfoCmd(bydata);
                                                                break;
                                                            case 113:
                                                                OnHandleMsgControlInfoCmd(bydata);
                                                                break;
                                                            case 114:
                                                                OnHandleMsgRearDisplayInfoCmd(bydata);
                                                                break;
                                                            case 115:
                                                                if (RichanXBSCan.this.mAirSupplierID == 15) {
                                                                    OnHandleAmplifierCmd(bydata);
                                                                } else {
                                                                    OnHandleRearDisplayInfoCmd2(bydata);
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        return;
                                    }
                                    OnHandleCanBackRadarInfoCmd(bydata);
                                    return;
                                }
                                OnHandleCanFrontRadarInfoCmd(bydata);
                                return;
                            }
                            OnHandleCanVersionCmd(bydata);
                        }

                        public void OnHandleCanUnitsInfoCmd(byte[] bydata) {
                            Log.i(RichanXBSCan.TAG, "OnHandleCanUnitsInfoCmd: 单位刷新");
                            if ((bydata[3] & 3) == 0) {
                                RichanXBSCan.m_stBasicInfo.pressure_unit = 0;
                            } else if ((bydata[3] & 3) == 1) {
                                RichanXBSCan.m_stBasicInfo.pressure_unit = 1;
                            } else if ((bydata[3] & 3) == 2) {
                                RichanXBSCan.m_stBasicInfo.pressure_unit = 2;
                            }
                            if (((bydata[3] & 4) >> 2) == 0) {
                                RichanXBSCan.m_stBasicInfo.temperature_unit = 0;
                            } else {
                                RichanXBSCan.m_stBasicInfo.temperature_unit = 1;
                            }
                            if (((bydata[3] & 8) >> 3) == 0) {
                                RichanXBSCan.m_stBasicInfo.distance_unit = 0;
                            } else {
                                RichanXBSCan.m_stBasicInfo.distance_unit = 1;
                            }
                            if (((bydata[3] & 48) >> 4) == 0) {
                                RichanXBSCan.m_stBasicInfo.consumption_unit = 0;
                            } else if (((bydata[3] & 48) >> 4) == 1) {
                                RichanXBSCan.m_stBasicInfo.consumption_unit = 1;
                            } else {
                                RichanXBSCan.m_stBasicInfo.consumption_unit = 2;
                            }
                            if (((bydata[3] & 64) >> 6) == 0) {
                                RichanXBSCan.m_stBasicInfo.speed_unit = 0;
                            } else {
                                RichanXBSCan.m_stBasicInfo.speed_unit = 1;
                            }
                            RichanXBSCan.m_stBasicInfo.units = RichanXBSCan.m_stBasicInfo.pressure_unit + (RichanXBSCan.m_stBasicInfo.temperature_unit * 4) + (RichanXBSCan.m_stBasicInfo.distance_unit * 8) + (RichanXBSCan.m_stBasicInfo.consumption_unit * 16) + (RichanXBSCan.m_stBasicInfo.speed_unit * 64);
                            RichanXBSCan.m_stBasicInfo.Boost = (((bydata[4] << 8) | (bydata[5] & 255)) / 100.0f) - 20.0f;
                            RichanXBSCan.m_stBasicInfo.Coolant_Temp = ((bydata[6] & 255) << 8) | (bydata[7] & 255);
                            RichanXBSCan.m_stBasicInfo.Engine_Oil_Temp = ((bydata[8] & 255) << 8) | (bydata[9] & 255);
                            RichanXBSCan.m_stBasicInfo.Trans_Oil_Temp = ((bydata[10] & 255) << 8) | (bydata[11] & 255);
                            RichanXBSCan.m_stBasicInfo.Engine_Oil_Pres = (((bydata[12] & 255) << 8) | (bydata[13] & 255)) / 10.0f;
                            RichanXBSCan.m_stBasicInfo.Trans_Oil_Pres = bydata[14] & 255;
                            RichanXBSCan.m_stBasicInfo.Fuel_Flow = bydata[15] & 255;
                            RichanXBSCan.m_stBasicInfo.Fuel_Efficiency = bydata[16] & 255;
                            RichanXBSCan.m_stBasicInfo.Fuel_Range_Fuel = bydata[17] & 255;
                            RichanXBSCan.m_stBasicInfo.Fuel_Range_Range = ((bydata[18] & 255) << 8) | (bydata[19] & 255);
                            RichanXBSCan.m_stBasicInfo.Gear = (bydata[20] >> 4) & 15;
                            RichanXBSCan.m_stBasicInfo.Speed = (((15 & bydata[20]) & 255) << 8) | (bydata[21] & 255);
                            RichanXBSCan.m_stBasicInfo.Fuel_Econ = (((bydata[22] & 255) << 8) | (bydata[23] & 255)) / 100.0f;
                            if (RichanXBSCan.m_stBasicInfo.pressure_unit == 0 || RichanXBSCan.m_stBasicInfo.pressure_unit == 2) {
                                if (RichanXBSCan.m_stBasicInfo.Boost <= -1.0f) {
                                    RichanXBSCan.m_stBasicInfo.Boost = -1.0f;
                                } else if (RichanXBSCan.m_stBasicInfo.Boost >= 1.5d) {
                                    RichanXBSCan.m_stBasicInfo.Boost = 1.5f;
                                }
                                if (RichanXBSCan.m_stBasicInfo.Engine_Oil_Pres <= 0.0f) {
                                    RichanXBSCan.m_stBasicInfo.Engine_Oil_Pres = 0.0f;
                                } else if (RichanXBSCan.m_stBasicInfo.Engine_Oil_Pres >= 8.0f) {
                                    RichanXBSCan.m_stBasicInfo.Engine_Oil_Pres = 8.0f;
                                }
                            } else if (RichanXBSCan.m_stBasicInfo.Engine_Oil_Pres <= 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Engine_Oil_Pres = 0.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Engine_Oil_Pres >= 120.0f) {
                                RichanXBSCan.m_stBasicInfo.Engine_Oil_Pres = 120.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.temperature_unit == 0) {
                                if (RichanXBSCan.m_stBasicInfo.Coolant_Temp <= 50.0f) {
                                    RichanXBSCan.m_stBasicInfo.Coolant_Temp1 = 50.0f;
                                } else if (RichanXBSCan.m_stBasicInfo.Coolant_Temp >= 130.0f) {
                                    RichanXBSCan.m_stBasicInfo.Coolant_Temp1 = 130.0f;
                                } else {
                                    RichanXBSCan.m_stBasicInfo.Coolant_Temp1 = RichanXBSCan.m_stBasicInfo.Coolant_Temp;
                                }
                                if (RichanXBSCan.m_stBasicInfo.Engine_Oil_Temp <= 70.0f) {
                                    RichanXBSCan.m_stBasicInfo.Engine_Oil_Temp1 = 70.0f;
                                } else if (RichanXBSCan.m_stBasicInfo.Engine_Oil_Temp >= 150.0f) {
                                    RichanXBSCan.m_stBasicInfo.Engine_Oil_Temp1 = 150.0f;
                                } else {
                                    RichanXBSCan.m_stBasicInfo.Engine_Oil_Temp1 = RichanXBSCan.m_stBasicInfo.Engine_Oil_Temp;
                                }
                                if (RichanXBSCan.m_stBasicInfo.Trans_Oil_Temp <= 40.0f) {
                                    RichanXBSCan.m_stBasicInfo.Trans_Oil_Temp1 = 40.0f;
                                } else if (RichanXBSCan.m_stBasicInfo.Trans_Oil_Temp >= 160.0f) {
                                    RichanXBSCan.m_stBasicInfo.Trans_Oil_Temp1 = 160.0f;
                                } else {
                                    RichanXBSCan.m_stBasicInfo.Trans_Oil_Temp1 = RichanXBSCan.m_stBasicInfo.Trans_Oil_Temp;
                                }
                            } else {
                                if (RichanXBSCan.m_stBasicInfo.Coolant_Temp <= 120.0f) {
                                    RichanXBSCan.m_stBasicInfo.Coolant_Temp1 = 120.0f;
                                } else if (RichanXBSCan.m_stBasicInfo.Coolant_Temp >= 270.0f) {
                                    RichanXBSCan.m_stBasicInfo.Coolant_Temp1 = 270.0f;
                                } else {
                                    RichanXBSCan.m_stBasicInfo.Coolant_Temp1 = RichanXBSCan.m_stBasicInfo.Coolant_Temp;
                                }
                                if (RichanXBSCan.m_stBasicInfo.Engine_Oil_Temp <= 150.0f) {
                                    RichanXBSCan.m_stBasicInfo.Engine_Oil_Temp1 = 150.0f;
                                } else if (RichanXBSCan.m_stBasicInfo.Engine_Oil_Temp >= 300.0f) {
                                    RichanXBSCan.m_stBasicInfo.Engine_Oil_Temp1 = 300.0f;
                                } else {
                                    RichanXBSCan.m_stBasicInfo.Engine_Oil_Temp1 = RichanXBSCan.m_stBasicInfo.Engine_Oil_Temp;
                                }
                                if (RichanXBSCan.m_stBasicInfo.Trans_Oil_Temp <= 120.0f) {
                                    RichanXBSCan.m_stBasicInfo.Trans_Oil_Temp1 = 120.0f;
                                } else if (RichanXBSCan.m_stBasicInfo.Trans_Oil_Temp >= 320.0f) {
                                    RichanXBSCan.m_stBasicInfo.Trans_Oil_Temp1 = 320.0f;
                                } else {
                                    RichanXBSCan.m_stBasicInfo.Trans_Oil_Temp1 = RichanXBSCan.m_stBasicInfo.Trans_Oil_Temp;
                                }
                            }
                            if (RichanXBSCan.m_stBasicInfo.Trans_Oil_Pres <= 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Trans_Oil_Pres = 0.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Trans_Oil_Pres >= 100.0f) {
                                RichanXBSCan.m_stBasicInfo.Trans_Oil_Pres = 100.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Fuel_Flow <= 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Fuel_Flow = 0.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Fuel_Flow >= 100.0f) {
                                RichanXBSCan.m_stBasicInfo.Fuel_Flow = 100.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Fuel_Efficiency <= 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Fuel_Efficiency = 0.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Fuel_Efficiency >= 20.0f) {
                                RichanXBSCan.m_stBasicInfo.Fuel_Efficiency = 20.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Fuel_Range_Fuel <= 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Fuel_Range_Fuel = 0.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Fuel_Range_Fuel >= 100.0f) {
                                RichanXBSCan.m_stBasicInfo.Fuel_Range_Fuel = 100.0f;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            Intent intent = new Intent(EventUtils.ACTION_GTR_DASHBOARD_UNITS_INFOR_EVT);
                            intent.putExtra(EventUtils.GTR_DASHBOARD_INFOR_DATA, bydata);
                            RichanXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanbrakingInfoCmd(byte[] bydata) {
                            Log.i(RichanXBSCan.TAG, "OnRefreshCarSetInfo: " + EventUtils.bytesToHexString(bydata));
                            RichanXBSCan.m_stBasicInfo.Brake_Pedal = bydata[3] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Pedal = bydata[4] & 255;
                            RichanXBSCan.m_stBasicInfo.Toroue_Split = bydata[5] & 255;
                            RichanXBSCan.m_stBasicInfo.Steering = bydata[6] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G = bydata[7] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G = bydata[8] & 255;
                            RichanXBSCan.m_stBasicInfo.Total_G = (bydata[9] & 255) / 100.0f;
                            if (RichanXBSCan.m_stBasicInfo.Brake_Pedal > 100.0f) {
                                RichanXBSCan.m_stBasicInfo.Brake_Pedal1 = 100.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Brake_Pedal < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Brake_Pedal1 = 0.0f;
                            } else {
                                RichanXBSCan.m_stBasicInfo.Brake_Pedal1 = RichanXBSCan.m_stBasicInfo.Brake_Pedal;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Pedal > 100.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Pedal1 = 100.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Pedal < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Pedal1 = 0.0f;
                            } else {
                                RichanXBSCan.m_stBasicInfo.Accel_Pedal1 = RichanXBSCan.m_stBasicInfo.Accel_Pedal;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Toroue_Split > 40.0f) {
                                RichanXBSCan.m_stBasicInfo.Toroue_Split = 40.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Toroue_Split < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Toroue_Split = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Steering > 40.0f) {
                                RichanXBSCan.m_stBasicInfo.Steering = 40.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Steering < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Steering = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G = 0.0f;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            Intent intent = new Intent(EventUtils.ACTION_GTR_DASHBOARD_ACCELERATION_BRAKING_INFOR_EVT);
                            intent.putExtra(EventUtils.GTR_DASHBOARD_INFOR_DATA, bydata);
                            RichanXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void onhandlecanaccelinfocmd(byte[] bydata) {
                            Log.i(RichanXBSCan.TAG, "OnRefreshCarSetInfo: bydata[6] ==" + (bydata[6] & 255));
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_0 = bydata[3] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_1 = bydata[4] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_2 = bydata[5] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_3 = bydata[6] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_4 = bydata[7] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_5 = bydata[8] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_6 = bydata[9] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_7 = bydata[10] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_8 = bydata[11] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_9 = bydata[12] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_10 = bydata[13] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_11 = bydata[14] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_12 = bydata[15] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_13 = bydata[16] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_14 = bydata[17] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_15 = bydata[18] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_16 = bydata[19] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_17 = bydata[20] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_18 = bydata[21] & 255;
                            RichanXBSCan.m_stBasicInfo.Accel_Braking_G_19 = bydata[22] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_0 = bydata[3] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_1 = bydata[4] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_2 = bydata[5] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_3 = bydata[6] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_4 = bydata[7] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_5 = bydata[8] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_6 = bydata[9] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_7 = bydata[10] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_8 = bydata[11] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_9 = bydata[12] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_10 = bydata[13] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_11 = bydata[14] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_12 = bydata[15] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_13 = bydata[16] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_14 = bydata[17] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_15 = bydata[18] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_16 = bydata[19] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_17 = bydata[20] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_18 = bydata[21] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_19 = bydata[22] & 255;
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_0 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_0 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_0 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_0 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_1 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_1 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_1 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_1 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_2 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_2 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_2 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_2 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_3 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_3 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_3 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_3 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_4 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_4 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_4 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_4 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_5 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_5 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_5 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_5 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_6 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_6 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_6 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_6 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_7 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_7 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_7 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_7 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_8 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_8 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_8 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_8 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_9 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_9 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_9 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_9 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_10 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_10 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_10 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_10 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_11 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_11 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_11 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_11 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_12 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_12 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_12 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_12 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_13 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_13 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_13 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_13 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_14 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_14 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_14 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_14 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_15 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_15 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_15 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_15 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_16 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_16 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_16 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_16 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_17 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_17 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_17 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_17 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_18 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_18 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_18 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_18 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_19 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_19 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Accel_Braking_G_19 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Accel_Braking_G_19 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_0 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_0 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_0 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_0 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_1 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_1 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_1 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_1 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_2 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_2 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_2 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_2 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_3 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_3 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_3 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_3 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_4 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_4 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_4 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_4 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_5 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_5 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_5 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_5 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_6 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_6 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_6 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_6 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_7 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_7 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_7 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_7 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_8 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_8 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_8 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_8 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_9 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_9 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_9 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_9 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_10 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_10 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_10 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_10 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_11 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_11 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_11 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_11 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_12 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_12 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_12 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_12 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_13 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_13 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_13 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_13 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_14 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_14 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_14 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_14 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_15 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_15 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_15 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_15 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_16 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_16 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_16 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_16 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_17 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_17 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_17 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_17 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_18 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_18 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_18 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_18 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_19 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_19 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_19 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_19 = 0.0f;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            Intent intent = new Intent(EventUtils.ACTION_GTR_DASHBOARD_ACCEL_BRAKING_G_INFOR_EVT);
                            intent.putExtra(EventUtils.GTR_DASHBOARD_INFOR_DATA, bydata);
                            RichanXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void onhandlecanCorneringinfocmd(byte[] bydata) {
                            RichanXBSCan.m_stBasicInfo.Cornering_G_0 = bydata[3] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_1 = bydata[4] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_2 = bydata[5] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_3 = bydata[6] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_4 = bydata[7] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_5 = bydata[8] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_6 = bydata[9] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_7 = bydata[10] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_8 = bydata[11] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_9 = bydata[12] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_10 = bydata[13] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_11 = bydata[14] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_12 = bydata[15] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_13 = bydata[16] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_14 = bydata[17] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_15 = bydata[18] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_16 = bydata[19] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_17 = bydata[20] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_18 = bydata[21] & 255;
                            RichanXBSCan.m_stBasicInfo.Cornering_G_19 = bydata[22] & 255;
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_0 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_0 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_0 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_0 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_1 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_1 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_1 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_1 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_2 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_2 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_2 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_2 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_3 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_3 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_3 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_3 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_4 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_4 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_4 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_4 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_5 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_5 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_5 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_5 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_6 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_6 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_6 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_6 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_7 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_7 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_7 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_7 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_8 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_8 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_8 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_8 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_9 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_9 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_9 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_9 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_10 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_10 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_10 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_10 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_11 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_11 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_11 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_11 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_12 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_12 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_12 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_12 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_13 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_13 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_13 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_13 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_14 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_14 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_14 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_14 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_15 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_15 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_15 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_15 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_16 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_16 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_16 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_16 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_17 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_17 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_17 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_17 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_18 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_18 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_18 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_18 = 0.0f;
                            }
                            if (RichanXBSCan.m_stBasicInfo.Cornering_G_19 > 200.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_19 = 200.0f;
                            } else if (RichanXBSCan.m_stBasicInfo.Cornering_G_19 < 0.0f) {
                                RichanXBSCan.m_stBasicInfo.Cornering_G_19 = 0.0f;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            Intent intent = new Intent(EventUtils.ACTION_GTR_DASHBOARD_CORNERING_G_INFOR_EVT);
                            intent.putExtra(EventUtils.GTR_DASHBOARD_INFOR_DATA, bydata);
                            RichanXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleRearDisplayInfoCmd2(byte[] bydata) {
                            Log.i(RichanXBSCan.TAG, "OnHandleRearDisplayInfoCmd2: " + EventUtils.bytesToHexString(bydata));
                            int i = 0;
                            if ((bydata[3] & 128) > 0) {
                                RichanXBSCan.m_stBasicInfo.bLeftOrRearDisplsy = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.bLeftOrRearDisplsy = false;
                            }
                            int i2 = (bydata[3] >> 5) & 3;
                            if (i2 == 0) {
                                StringBuffer stringBuffer = new StringBuffer();
                                while (i < (bydata.length - 5) / 2) {
                                    stringBuffer.append("\\u");
                                    int i3 = i * 2;
                                    int i4 = i3 + 5;
                                    if ((bydata[i4] & 255) < 15) {
                                        stringBuffer.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                    }
                                    stringBuffer.append(Integer.toHexString(bydata[i4] & 255));
                                    int i5 = i3 + 4;
                                    if ((bydata[i5] & 255) < 15) {
                                        stringBuffer.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                    }
                                    stringBuffer.append(Integer.toHexString(bydata[i5] & 255));
                                    i++;
                                }
                                Log.i(RichanXBSCan.TAG, "OnHandleCanCDSTextInfoCmd:" + stringBuffer.toString());
                                RichanXBSCan.m_stBasicInfo.bSongName = "Song: " + RichanXBSCan.this.unicode2String(stringBuffer.toString());
                            } else if (i2 == 1) {
                                StringBuffer stringBuffer2 = new StringBuffer();
                                while (i < (bydata.length - 5) / 2) {
                                    stringBuffer2.append("\\u");
                                    int i6 = i * 2;
                                    int i7 = i6 + 5;
                                    if ((bydata[i7] & 255) < 15) {
                                        stringBuffer2.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                    }
                                    stringBuffer2.append(Integer.toHexString(bydata[i7] & 255));
                                    int i8 = i6 + 4;
                                    if ((bydata[i8] & 255) < 15) {
                                        stringBuffer2.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                    }
                                    stringBuffer2.append(Integer.toHexString(bydata[i8] & 255));
                                    i++;
                                }
                                RichanXBSCan.m_stBasicInfo.bArtistName = "Artist: " + RichanXBSCan.this.unicode2String(stringBuffer2.toString());
                            } else if (i2 == 2) {
                                StringBuffer stringBuffer3 = new StringBuffer();
                                while (i < (bydata.length - 5) / 2) {
                                    stringBuffer3.append("\\u");
                                    int i9 = i * 2;
                                    int i10 = i9 + 5;
                                    if ((bydata[i10] & 255) < 15) {
                                        stringBuffer3.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                    }
                                    stringBuffer3.append(Integer.toHexString(bydata[i10] & 255));
                                    int i11 = i9 + 4;
                                    if ((bydata[i11] & 255) < 15) {
                                        stringBuffer3.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                    }
                                    stringBuffer3.append(Integer.toHexString(bydata[i11] & 255));
                                    i++;
                                }
                                RichanXBSCan.m_stBasicInfo.bAlbumName = "Album: " + RichanXBSCan.this.unicode2String(stringBuffer3.toString());
                            } else if (i2 == 3) {
                                if (bydata[4] == 255 || bydata[5] == 255) {
                                    RichanXBSCan.m_stBasicInfo.bPlayTime = "__";
                                } else {
                                    StringBuffer stringBuffer4 = new StringBuffer();
                                    if ((bydata[4] & 255) < 10) {
                                        stringBuffer4.append(0);
                                    }
                                    stringBuffer4.append(bydata[4] & 255);
                                    stringBuffer4.append(" : ");
                                    if ((bydata[5] & 255) < 10) {
                                        stringBuffer4.append(0);
                                    }
                                    stringBuffer4.append(bydata[5] & 255);
                                    RichanXBSCan.m_stBasicInfo.bPlayTime = stringBuffer4.toString();
                                }
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            int i;
                            if (bydata[4] == 1) {
                                int unused = RichanXBSCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused2 = RichanXBSCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused3 = RichanXBSCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(RichanXBSCan.TAG, "iCanCar_button == " + RichanXBSCan.iCanCar_button);
                                    int unused4 = RichanXBSCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused5 = RichanXBSCan.receive_can_key_time = 0;
                                if (RichanXBSCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused6 = RichanXBSCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (RichanXBSCan.iCanCar_button <= 255) {
                                        if (RichanXBSCan.iCanCar_button == 1) {
                                            int unused7 = RichanXBSCan.g_byKeyVal = 18;
                                        } else if (RichanXBSCan.iCanCar_button == 2) {
                                            int unused8 = RichanXBSCan.g_byKeyVal = 19;
                                        } else if (RichanXBSCan.iCanCar_button == 3) {
                                            int unused9 = RichanXBSCan.g_byKeyVal = 3;
                                        } else if (RichanXBSCan.iCanCar_button == 4) {
                                            int unused10 = RichanXBSCan.g_byKeyVal = 2;
                                        } else if (RichanXBSCan.iCanCar_button == 5) {
                                            int unused11 = RichanXBSCan.g_byKeyVal = 23;
                                        } else {
                                            if (RichanXBSCan.iCanCar_button == 6) {
                                                if (RichanXBSCan.this.mAirSupplierID == 15) {
                                                    int unused12 = RichanXBSCan.g_byKeyVal = 17;
                                                } else {
                                                    int unused13 = RichanXBSCan.g_byKeyVal = 116;
                                                }
                                            } else {
                                                if (RichanXBSCan.iCanCar_button == 7) {
                                                    int unused14 = RichanXBSCan.g_byKeyVal = 16;
                                                } else if (RichanXBSCan.iCanCar_button == 8) {
                                                    int unused15 = RichanXBSCan.g_byKeyVal = 116;
                                                } else if (RichanXBSCan.iCanCar_button == 9) {
                                                    int unused16 = RichanXBSCan.g_byKeyVal = 23;
                                                } else if (RichanXBSCan.iCanCar_button == 10) {
                                                    int unused17 = RichanXBSCan.g_byKeyVal = 22;
                                                } else if (RichanXBSCan.iCanCar_button == 11) {
                                                    int unused18 = RichanXBSCan.g_byKeyVal = 116;
                                                } else if (RichanXBSCan.iCanCar_button == 16) {
                                                    int unused19 = RichanXBSCan.g_byKeyVal = 22;
                                                } else if (RichanXBSCan.iCanCar_button == 17) {
                                                    int unused20 = RichanXBSCan.g_byKeyVal = 8;
                                                } else if (RichanXBSCan.iCanCar_button == 18) {
                                                    if (RichanXBSCan.this.mAirSupplierID == 15) {
                                                        int unused21 = RichanXBSCan.g_byKeyVal = 7;
                                                    } else {
                                                        int unused22 = RichanXBSCan.g_byKeyVal = 116;
                                                    }
                                                } else if (RichanXBSCan.iCanCar_button == 19) {
                                                    int unused23 = RichanXBSCan.g_byKeyVal = 55;
                                                } else if (RichanXBSCan.iCanCar_button == 20) {
                                                    int unused24 = RichanXBSCan.g_byKeyVal = 242;
                                                } else if (RichanXBSCan.iCanCar_button == 21) {
                                                    if (RichanXBSCan.this.mAirSupplierID == 15) {
                                                        int unused25 = RichanXBSCan.g_byKeyVal = 54;
                                                    } else if (RichanXBSCan.this.mCustomerType == 1) {
                                                        int unused26 = RichanXBSCan.g_byKeyVal = 85;
                                                    } else {
                                                        int unused27 = RichanXBSCan.g_byKeyVal = 9;
                                                    }
                                                } else if (RichanXBSCan.iCanCar_button == 22) {
                                                    if (RichanXBSCan.this.mAirSupplierID == 15) {
                                                        int unused28 = RichanXBSCan.g_byKeyVal = EventUtils.CARTYPE_TOYOTA_ALPHA_HI;
                                                    } else {
                                                        int unused29 = RichanXBSCan.g_byKeyVal = 6;
                                                    }
                                                } else if (RichanXBSCan.iCanCar_button == 23) {
                                                    int unused30 = RichanXBSCan.g_byKeyVal = 51;
                                                } else if (RichanXBSCan.iCanCar_button == 24) {
                                                    int unused31 = RichanXBSCan.g_byKeyVal = 1;
                                                } else if (RichanXBSCan.iCanCar_button == 32) {
                                                    int unused32 = RichanXBSCan.g_byKeyVal = 54;
                                                } else if (RichanXBSCan.iCanCar_button == 33) {
                                                    int unused33 = RichanXBSCan.g_byKeyVal = 105;
                                                } else if (RichanXBSCan.iCanCar_button == 34) {
                                                    int unused34 = RichanXBSCan.g_byKeyVal = 242;
                                                } else if (RichanXBSCan.iCanCar_button == 35) {
                                                    int unused35 = RichanXBSCan.g_byKeyVal = 2;
                                                } else if (RichanXBSCan.iCanCar_button == 36) {
                                                    int unused36 = RichanXBSCan.g_byKeyVal = 3;
                                                } else if (RichanXBSCan.iCanCar_button == 37) {
                                                    int unused37 = RichanXBSCan.g_byKeyVal = 2;
                                                } else if (RichanXBSCan.iCanCar_button == 38) {
                                                    int unused38 = RichanXBSCan.g_byKeyVal = 3;
                                                } else if (RichanXBSCan.iCanCar_button == 39) {
                                                    int unused39 = RichanXBSCan.g_byKeyVal = 105;
                                                } else if (RichanXBSCan.iCanCar_button == 40) {
                                                    int unused40 = RichanXBSCan.g_byKeyVal = 55;
                                                } else if (RichanXBSCan.iCanCar_button == 41) {
                                                    int unused41 = RichanXBSCan.g_byKeyVal = EventUtils.CARTYPE_TANTU_LO;
                                                } else if (RichanXBSCan.iCanCar_button == 42) {
                                                    int unused42 = RichanXBSCan.g_byKeyVal = 51;
                                                } else if (RichanXBSCan.iCanCar_button == 43) {
                                                    int unused43 = RichanXBSCan.g_byKeyVal = 12;
                                                } else if (RichanXBSCan.iCanCar_button == 49) {
                                                    int unused44 = RichanXBSCan.g_byKeyVal = 37;
                                                } else if (RichanXBSCan.iCanCar_button == 50) {
                                                    int unused45 = RichanXBSCan.g_byKeyVal = 38;
                                                } else if (RichanXBSCan.iCanCar_button == 51) {
                                                    int unused46 = RichanXBSCan.g_byKeyVal = 39;
                                                } else if (RichanXBSCan.iCanCar_button == 52) {
                                                    int unused47 = RichanXBSCan.g_byKeyVal = 40;
                                                } else if (RichanXBSCan.iCanCar_button == 53) {
                                                    int unused48 = RichanXBSCan.g_byKeyVal = 41;
                                                } else if (RichanXBSCan.iCanCar_button == 54) {
                                                    int unused49 = RichanXBSCan.g_byKeyVal = 42;
                                                } else if (RichanXBSCan.iCanCar_button == 135) {
                                                    int unused50 = RichanXBSCan.g_byKeyVal = 1;
                                                }
                                                i = 0;
                                            }
                                            int unused51 = RichanXBSCan.iCanCar_button = i;
                                        }
                                        i = 0;
                                        int unused52 = RichanXBSCan.iCanCar_button = i;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                RichanXBSCan.access$2108();
                                if (RichanXBSCan.iCanCar_button == 1) {
                                    int unused53 = RichanXBSCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused54 = RichanXBSCan.g_byKeyVal = 18;
                                } else if (RichanXBSCan.iCanCar_button == 2) {
                                    int unused55 = RichanXBSCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused56 = RichanXBSCan.g_byKeyVal = 19;
                                } else if (RichanXBSCan.iCanCar_button == 7) {
                                    if (RichanXBSCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                        int unused57 = RichanXBSCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused58 = RichanXBSCan.g_byKeyVal = 0;
                                        RichanXBSCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_WAKE_UP, 1, 1});
                                    }
                                } else if (RichanXBSCan.iCanCar_button == 3) {
                                    if (RichanXBSCan.receive_can_key_time == 3) {
                                        int unused59 = RichanXBSCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused60 = RichanXBSCan.g_byKeyVal = 8;
                                    }
                                } else if (RichanXBSCan.iCanCar_button == 4) {
                                    if (RichanXBSCan.receive_can_key_time == 3) {
                                        int unused61 = RichanXBSCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        int unused62 = RichanXBSCan.g_byKeyVal = 7;
                                    }
                                } else {
                                    int unused63 = RichanXBSCan.g_byKeyVal = 0;
                                }
                            }
                            if (RichanXBSCan.iCAN_RECE_BUTTON_FLAG != 0 || RichanXBSCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(RichanXBSCan.TAG, "Can key Num == " + RichanXBSCan.g_byKeyVal);
                            if (RichanXBSCan.mApp != null) {
                                RichanXBSCan.sendBroadcastCanKeyExtra(RichanXBSCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", RichanXBSCan.g_byKeyVal);
                            }
                            int unused64 = RichanXBSCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String strLoadTempText;
                            String strLoadTempText2;
                            boolean z;
                            Log.i(RichanXBSCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[5] & 15) > 0) {
                                RichanXBSCan.this.mCarAirState.bAirOn = true;
                            } else {
                                RichanXBSCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[7] & 2) > 0) {
                                RichanXBSCan.this.mCarAirState.bAcOn = true;
                            } else {
                                RichanXBSCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[7] & 8) > 0) {
                                RichanXBSCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                RichanXBSCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[7] & 1) > 0) {
                                RichanXBSCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                RichanXBSCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                RichanXBSCan.this.mCarAirState.bDualOn = true;
                            } else {
                                RichanXBSCan.this.mCarAirState.bDualOn = false;
                            }
                            Log.i(RichanXBSCan.TAG, "******bydata[3] *****: " + ((int) ((byte) (bydata[7] & 255))));
                            if ((bydata[7] & 128) > 0) {
                                RichanXBSCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                RichanXBSCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                RichanXBSCan.this.mCarAirState.bRearOn = true;
                            } else {
                                RichanXBSCan.this.mCarAirState.bRearOn = false;
                            }
                            Log.i(RichanXBSCan.TAG, "mCarAirState.bMaxFrontOn: " + RichanXBSCan.this.mCarAirState.bMaxFrontOn);
                            if ((bydata[9] & 1) > 0) {
                                RichanXBSCan.this.mCarAirState.bRearLock = true;
                            } else {
                                RichanXBSCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[9] & 2) > 0) {
                                RichanXBSCan.this.mCarAirState.bRUpWnd = true;
                            } else {
                                RichanXBSCan.this.mCarAirState.bRUpWnd = false;
                            }
                            RichanXBSCan.this.mCarAirState.bFunDirectHead = false;
                            RichanXBSCan.this.mCarAirState.bFunDirectLevel = false;
                            RichanXBSCan.this.mCarAirState.bFunDirectFoot = false;
                            switch ((bydata[5] & 240) >> 4) {
                                case 1:
                                    RichanXBSCan.this.mCarAirState.bFunDirectLevel = true;
                                    break;
                                case 2:
                                    RichanXBSCan.this.mCarAirState.bFunDirectLevel = true;
                                    RichanXBSCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 3:
                                    RichanXBSCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 4:
                                    RichanXBSCan.this.mCarAirState.bFunDirectHead = true;
                                    RichanXBSCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 5:
                                    RichanXBSCan.this.mCarAirState.bFunDirectHead = true;
                                    RichanXBSCan.this.mCarAirState.bFunDirectLevel = true;
                                    break;
                                case 6:
                                    RichanXBSCan.this.mCarAirState.bFunDirectHead = true;
                                    break;
                                case 7:
                                    RichanXBSCan.this.mCarAirState.bFunDirectHead = true;
                                    RichanXBSCan.this.mCarAirState.bFunDirectLevel = true;
                                    RichanXBSCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                default:
                                    RichanXBSCan.this.mCarAirState.bFunDirectHead = false;
                                    RichanXBSCan.this.mCarAirState.bFunDirectLevel = false;
                                    RichanXBSCan.this.mCarAirState.bFunDirectFoot = false;
                                    break;
                            }
                            RichanXBSCan.this.mCarAirState.byFunStrength = bydata[5] & 15;
                            if ((bydata[7] & 16) > 0) {
                                RichanXBSCan.this.mCarAirState.bAcMax = true;
                            } else {
                                RichanXBSCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[7] & 16) > 0) {
                                RichanXBSCan.this.mCarAirState.bHuaFenOn = true;
                            } else {
                                RichanXBSCan.this.mCarAirState.bHuaFenOn = false;
                            }
                            int i = bydata[3] & 255;
                            if (RichanXBSCan.this.bYouTaiCar) {
                                i = bydata[4] & 255;
                            }
                            if (i == 0 || i == 255) {
                                strLoadTempText = "";
                            } else if (i == 16) {
                                strLoadTempText = RichanXBSCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (i == 80) {
                                strLoadTempText = RichanXBSCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                int i2 = i * 5;
                                strLoadTempText = Integer.toString(i2 / 10) + "." + Integer.toString(i2 % 10) + "°C";
                            }
                            if (RichanXBSCan.mApp != null) {
                                strLoadTempText = EventUtils.LoadTempText(RichanXBSCan.mApp.getApplicationContext(), strLoadTempText, RichanXBSCan.this.mbTmpUnitC);
                            }
                            RichanXBSCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            int i3 = bydata[4] & 255;
                            if (RichanXBSCan.this.bYouTaiCar) {
                                i3 = bydata[3] & 255;
                            }
                            if (i3 == 0 || i3 == 255) {
                                strLoadTempText2 = "";
                            } else if (i3 <= 16) {
                                strLoadTempText2 = RichanXBSCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (i3 >= 80) {
                                strLoadTempText2 = RichanXBSCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                int i4 = i3 * 5;
                                strLoadTempText2 = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
                            }
                            if (RichanXBSCan.mApp != null) {
                                strLoadTempText2 = EventUtils.LoadTempText(RichanXBSCan.mApp.getApplicationContext(), strLoadTempText2, RichanXBSCan.this.mbTmpUnitC);
                            }
                            RichanXBSCan.this.mCarAirState.m_byRighTemp = strLoadTempText2;
                            RichanXBSCan.this.mCarAirState.bLeftSeatHotLevel = bydata[6] & 3;
                            RichanXBSCan.this.mCarAirState.bRightSeatHotLevel = (bydata[6] >> 4) & 3;
                            RichanXBSCan.this.mCarAirState.byLeftColdLevel = (bydata[6] & 12) >> 2;
                            RichanXBSCan.this.mCarAirState.byRightColdLevel = (bydata[6] >> 6) & 3;
                            if (!RichanXBSCan.this.mCarAirState.bAirOn) {
                                RichanXBSCan.this.mCarAirState.m_byRighTemp = "";
                                RichanXBSCan.this.mCarAirState.m_byLeftTemp = "";
                            }
                            int i5 = (bydata[8] & 255) - 40;
                            if (RichanXBSCan.this.iOutsideTmpBK != i5) {
                                RichanXBSCan.this.iOutsideTmpBK = i5;
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i5);
                                RichanXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, RichanXBSCan.mAirDataold, 0, 10);
                            if (Arrays.equals(RichanXBSCan.mAirData, RichanXBSCan.mAirDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(RichanXBSCan.mAirDataold, 0, RichanXBSCan.mAirData, 0, 10);
                                z = true;
                            }
                            if (z) {
                                RichanXBSCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, RichanXBSCan.this.mCarAirState);
                                RichanXBSCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            RichanXBSCan.mbyDoorData = (byte) (bydata[3] & 252);
                            if (RichanXBSCan.this.mCarType == 60 || RichanXBSCan.this.mCarType == 76 || RichanXBSCan.this.mCarType == 77) {
                                RichanXBSCan.mbyDoorData = (byte) (RichanXBSCan.mbyDoorData & 248);
                            }
                            if (RichanXBSCan.this.bYouTaiCar) {
                                if (Build.VERSION.SDK_INT >= 27) {
                                    if ((bydata[3] & 128) > 0) {
                                        RichanXBSCan.mbyDoorData = (byte) RichanXBSCan.BIT_ON(RichanXBSCan.mbyDoorData, 6);
                                    } else {
                                        RichanXBSCan.mbyDoorData = (byte) RichanXBSCan.BIT_OFF(RichanXBSCan.mbyDoorData, 6);
                                    }
                                    if ((bydata[3] & 64) > 0) {
                                        RichanXBSCan.mbyDoorData = (byte) RichanXBSCan.BIT_ON(RichanXBSCan.mbyDoorData, 7);
                                    } else {
                                        RichanXBSCan.mbyDoorData = (byte) RichanXBSCan.BIT_OFF(RichanXBSCan.mbyDoorData, 7);
                                    }
                                }
                                if ((bydata[3] & 32) > 0) {
                                    RichanXBSCan.mbyDoorData = (byte) RichanXBSCan.BIT_ON(RichanXBSCan.mbyDoorData, 4);
                                } else {
                                    RichanXBSCan.mbyDoorData = (byte) RichanXBSCan.BIT_OFF(RichanXBSCan.mbyDoorData, 4);
                                }
                                if ((bydata[3] & 16) > 0) {
                                    RichanXBSCan.mbyDoorData = (byte) RichanXBSCan.BIT_ON(RichanXBSCan.mbyDoorData, 5);
                                } else {
                                    RichanXBSCan.mbyDoorData = (byte) RichanXBSCan.BIT_OFF(RichanXBSCan.mbyDoorData, 5);
                                }
                            } else {
                                if ((bydata[3] & 128) > 0) {
                                    RichanXBSCan.mbyDoorData = (byte) RichanXBSCan.BIT_ON(RichanXBSCan.mbyDoorData, 6);
                                } else {
                                    RichanXBSCan.mbyDoorData = (byte) RichanXBSCan.BIT_OFF(RichanXBSCan.mbyDoorData, 6);
                                }
                                if ((bydata[3] & 64) > 0) {
                                    RichanXBSCan.mbyDoorData = (byte) RichanXBSCan.BIT_ON(RichanXBSCan.mbyDoorData, 7);
                                } else {
                                    RichanXBSCan.mbyDoorData = (byte) RichanXBSCan.BIT_OFF(RichanXBSCan.mbyDoorData, 7);
                                }
                                if ((bydata[3] & 32) > 0) {
                                    RichanXBSCan.mbyDoorData = (byte) RichanXBSCan.BIT_ON(RichanXBSCan.mbyDoorData, 4);
                                } else {
                                    RichanXBSCan.mbyDoorData = (byte) RichanXBSCan.BIT_OFF(RichanXBSCan.mbyDoorData, 4);
                                }
                                if ((bydata[3] & 16) > 0) {
                                    RichanXBSCan.mbyDoorData = (byte) RichanXBSCan.BIT_ON(RichanXBSCan.mbyDoorData, 5);
                                } else {
                                    RichanXBSCan.mbyDoorData = (byte) RichanXBSCan.BIT_OFF(RichanXBSCan.mbyDoorData, 5);
                                }
                            }
                            Log.i(RichanXBSCan.TAG, "mbyDoorData: " + ((int) RichanXBSCan.mbyDoorData));
                            int i = (bydata[4] & 2) >> 1;
                            if (i != RichanXBSCan.this.iBackCarStatusOld) {
                                RichanXBSCan.this.iBackCarStatusOld = i;
                                Log.i(RichanXBSCan.TAG, "iBackCarStatus = " + i);
                                RichanXBSCan.this.mProvider.updateRecord("Sys_Tule_XFY_Backcar_state", i + "");
                            }
                            if (RichanXBSCan.mbyDoorDataOld != RichanXBSCan.mbyDoorData) {
                                RichanXBSCan.mbyDoorDataOld = RichanXBSCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, RichanXBSCan.mbyDoorData);
                                RichanXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            int unused = RichanXBSCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = RichanXBSCan.m_iWheelTrackData & 32767;
                            if ((RichanXBSCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = RichanXBSCan.BIT_ON((SupportMenu.USER_MASK - RichanXBSCan.m_iWheelTrackData) / EventUtils.CARTYPE_OULANDE_NEW_HI, 7);
                            } else {
                                iBIT_ON = i / EventUtils.CARTYPE_OULANDE_NEW_HI;
                            }
                            if (RichanXBSCan.mApp == null || RichanXBSCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (RichanXBSCan.mApp.getEvtService().IsBackCarConneted()) {
                                    RichanXBSCan.sendBroadcastCanDataExtra(RichanXBSCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(RichanXBSCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 8) {
                                RichanXBSCan.m_stBackRadarInfo[0] = (byte) RichanXBSCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 8) {
                                RichanXBSCan.m_stBackRadarInfo[1] = (byte) RichanXBSCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 8) {
                                RichanXBSCan.m_stBackRadarInfo[2] = (byte) RichanXBSCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 8) {
                                RichanXBSCan.m_stBackRadarInfo[3] = (byte) RichanXBSCan.this.iRadarArray[bydata[6]];
                            }
                            EventUtils.sendBroadcastRadar(RichanXBSCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, new byte[]{1, RichanXBSCan.m_stHeadRadarInfo[0], RichanXBSCan.m_stHeadRadarInfo[1], RichanXBSCan.m_stHeadRadarInfo[2], RichanXBSCan.m_stHeadRadarInfo[3], RichanXBSCan.m_stBackRadarInfo[0], RichanXBSCan.m_stBackRadarInfo[1], RichanXBSCan.m_stBackRadarInfo[2], RichanXBSCan.m_stBackRadarInfo[3]});
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(RichanXBSCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 8) {
                                RichanXBSCan.m_stHeadRadarInfo[0] = (byte) RichanXBSCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 8) {
                                RichanXBSCan.m_stHeadRadarInfo[1] = (byte) RichanXBSCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 8) {
                                RichanXBSCan.m_stHeadRadarInfo[2] = (byte) RichanXBSCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 8) {
                                RichanXBSCan.m_stHeadRadarInfo[3] = (byte) RichanXBSCan.this.iRadarArray[bydata[6]];
                            }
                            EventUtils.sendBroadcastRadar(RichanXBSCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, new byte[]{1, RichanXBSCan.m_stHeadRadarInfo[0], RichanXBSCan.m_stHeadRadarInfo[1], RichanXBSCan.m_stHeadRadarInfo[2], RichanXBSCan.m_stHeadRadarInfo[3], RichanXBSCan.m_stBackRadarInfo[0], RichanXBSCan.m_stBackRadarInfo[1], RichanXBSCan.m_stBackRadarInfo[2], RichanXBSCan.m_stBackRadarInfo[3]});
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            byte b = bydata[3];
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            RichanXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            RichanXBSCan.this.iCarSpeed = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            Log.i(RichanXBSCan.TAG, "****CarSpeed ****: " + RichanXBSCan.this.iCarSpeed);
                            byte[] bArr = {(byte) RichanXBSCan.this.iCarSpeed, RichanXBSCan.this.byEngineSpeedH, RichanXBSCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            RichanXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            byte b = bydata[4];
                            byte b2 = bydata[3];
                            RichanXBSCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            RichanXBSCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) RichanXBSCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            RichanXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanMileInfoCmd(byte[] bydata) {
                            Log.i(RichanXBSCan.TAG, "OnHandleCanMileInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 11) {
                                return;
                            }
                            if (RichanXBSCan.this.mAirSupplierID == 15) {
                                RichanXBSCan.m_stBasicInfo.iMileagemay = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[3] & 255);
                                RichanXBSCan.m_stBasicInfo.iAveragefuelconsumption = ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                                RichanXBSCan.m_stBasicInfo.iTotalDistance = ((bydata[11] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bydata[10] << 16) & 16711680) | ((bydata[9] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            } else {
                                RichanXBSCan.m_stBasicInfo.iTotalDistance = ((bydata[6] << 24) & ViewCompat.MEASURED_STATE_MASK) | (16711680 & (bydata[5] << 16)) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[3] & 255);
                                RichanXBSCan.m_stBasicInfo.iMileagemay = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                                RichanXBSCan.m_stBasicInfo.iAveragefuelconsumption = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            }
                            if (bydata.length > 11 && (RichanXBSCan.this.mCustomerType == 4 || RichanXBSCan.this.mCustomerType == 61)) {
                                if ((bydata[11] & 8) > 0) {
                                    RichanXBSCan.m_stBasicInfo.distance_unit = 1;
                                } else {
                                    RichanXBSCan.m_stBasicInfo.distance_unit = 0;
                                }
                                if (((bydata[11] >> 4) & 3) == 1) {
                                    RichanXBSCan.m_stBasicInfo.consumption_unit = 1;
                                } else if (((bydata[11] >> 4) & 3) == 2) {
                                    RichanXBSCan.m_stBasicInfo.consumption_unit = 2;
                                } else {
                                    RichanXBSCan.m_stBasicInfo.consumption_unit = 0;
                                }
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(RichanXBSCan.TAG, "strCanVer: " + str);
                            if (RichanXBSCan.mApp == null || RichanXBSCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                RichanXBSCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanControlCmd(byte[] bydata) {
                            Log.i(RichanXBSCan.TAG, "OnHandleCanControlCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) > 0) {
                                RichanXBSCan.m_stBasicInfo.bAutoInteriorIllumination = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.bAutoInteriorIllumination = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                RichanXBSCan.m_stBasicInfo.bSpeedSensingWiperInterval = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.bSpeedSensingWiperInterval = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                RichanXBSCan.m_stBasicInfo.bSelectiveDoorUnlock = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.bSelectiveDoorUnlock = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                RichanXBSCan.m_stBasicInfo.bIntelligentKeyLockUnlock = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.bIntelligentKeyLockUnlock = false;
                            }
                            RichanXBSCan.m_stBasicInfo.iLightSensitivity = bydata[4] & 255;
                            RichanXBSCan.m_stBasicInfo.iLightOffdelay = bydata[5] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanRadarSetInfoCmd(byte[] bydata) {
                            Log.i(RichanXBSCan.TAG, "OnHandleCanRadarSetInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] == 1) {
                                RichanXBSCan.m_stBasicInfo.bParkingSensorDisplay = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.bParkingSensorDisplay = false;
                            }
                            RichanXBSCan.m_stBasicInfo.iCornerSensorSensitivity = bydata[4] & 255;
                            RichanXBSCan.m_stBasicInfo.iCentreSensorSensitivity = bydata[5] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanTyreInfoCmd(byte[] bydata) {
                            Log.i(RichanXBSCan.TAG, "OnHandleCanTyreInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            RichanXBSCan.m_stBasicInfo.iTirePressure[0] = ((bydata[4] & 255) << 8) | (bydata[3] & 255);
                            RichanXBSCan.m_stBasicInfo.iTirePressure[1] = ((bydata[6] & 255) << 8) | (bydata[5] & 255);
                            RichanXBSCan.m_stBasicInfo.iTirePressure[2] = ((bydata[8] & 255) << 8) | (bydata[7] & 255);
                            RichanXBSCan.m_stBasicInfo.iTirePressure[3] = ((bydata[10] & 255) << 8) | (bydata[9] & 255);
                            RichanXBSCan.m_stBasicInfo.byTireStatus[0] = bydata[11] & 15;
                            RichanXBSCan.m_stBasicInfo.byTireStatus[1] = (bydata[11] & 240) >> 4;
                            RichanXBSCan.m_stBasicInfo.byTireStatus[2] = bydata[12] & 15;
                            RichanXBSCan.m_stBasicInfo.byTireStatus[3] = (bydata[12] & 240) >> 4;
                            if (RichanXBSCan.m_stBasicInfo.byTireStatus[0] == 1 || RichanXBSCan.m_stBasicInfo.byTireStatus[0] == 3 || RichanXBSCan.m_stBasicInfo.byTireStatus[1] == 1 || RichanXBSCan.m_stBasicInfo.byTireStatus[1] == 3 || RichanXBSCan.m_stBasicInfo.byTireStatus[2] == 1 || RichanXBSCan.m_stBasicInfo.byTireStatus[2] == 3 || RichanXBSCan.m_stBasicInfo.byTireStatus[3] == 1 || RichanXBSCan.m_stBasicInfo.byTireStatus[3] == 3) {
                                EventUtils.sendBroadcastTpmsWaring(RichanXBSCan.this.mContext, 1);
                            } else {
                                EventUtils.sendBroadcastTpmsWaring(RichanXBSCan.this.mContext, 0);
                            }
                            if (RichanXBSCan.m_stBasicInfo.byTireStatus[0] == 2 || RichanXBSCan.m_stBasicInfo.byTireStatus[1] == 2 || RichanXBSCan.m_stBasicInfo.byTireStatus[2] == 2 || RichanXBSCan.m_stBasicInfo.byTireStatus[3] == 2) {
                                EventUtils.sendBroadcastTpmsLouqi(RichanXBSCan.this.mContext, 1);
                            } else {
                                EventUtils.sendBroadcastTpmsLouqi(RichanXBSCan.this.mContext, 0);
                            }
                            if (bydata.length > 13 && (RichanXBSCan.this.mCustomerType == 4 || RichanXBSCan.this.mCustomerType == 61)) {
                                RichanXBSCan.m_stBasicInfo.pressure_unit = bydata[13] & 15;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanAVMInfoCmd(byte[] bydata) {
                            Intent intent = new Intent(EventUtils.CAR_TULE_AVM_EVT);
                            intent.putExtra(EventUtils.CAR_TULE_AVM_EVT_TRA, bydata);
                            RichanXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanSonarInfoCmd(byte[] bydata) {
                            Log.i(RichanXBSCan.TAG, "OnHandleCanSonarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] == 1) {
                                RichanXBSCan.m_stBasicInfo.bSonar = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.bSonar = false;
                            }
                            if (bydata[4] == 1) {
                                RichanXBSCan.m_stBasicInfo.bFRSensorOnly = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.bFRSensorOnly = false;
                            }
                            if (bydata[5] == 1) {
                                RichanXBSCan.m_stBasicInfo.binterruptdisplay = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.binterruptdisplay = false;
                            }
                            RichanXBSCan.m_stBasicInfo.isonar_sensitviry = bydata[6] & 255;
                            RichanXBSCan.m_stBasicInfo.isonar_volume = bydata[7] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleMsgControlInfoCmd(byte[] bydata) {
                            Log.i(RichanXBSCan.TAG, "OnHandleMsgControlInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) > 0) {
                                RichanXBSCan.m_stBasicInfo.bDistanceControlAssist = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.bDistanceControlAssist = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                RichanXBSCan.m_stBasicInfo.bLaneDeparturePrevention = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.bLaneDeparturePrevention = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                RichanXBSCan.m_stBasicInfo.bBlindSpotIntervention = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.bBlindSpotIntervention = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                RichanXBSCan.m_stBasicInfo.bForwardCollisionWarning = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.bForwardCollisionWarning = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                RichanXBSCan.m_stBasicInfo.bLaneDepartureWarning = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.bLaneDepartureWarning = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                RichanXBSCan.m_stBasicInfo.bBlindSpotWarning = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.bBlindSpotWarning = false;
                            }
                            Intent intent = new Intent(EventUtils.CAR_TULE_XFY360_EVT);
                            intent.putExtra(EventUtils.CAR_TULE_XFY360_EVT_TRA, bydata);
                            RichanXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleMsgRearDisplayInfoCmd(byte[] bydata) {
                            Log.i(RichanXBSCan.TAG, "OnHandleMsgRearDisplayInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) > 0) {
                                RichanXBSCan.m_stBasicInfo.bLeftheadrestshow = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.bLeftheadrestshow = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                RichanXBSCan.m_stBasicInfo.bRightheadrestdisplay = true;
                            } else {
                                RichanXBSCan.m_stBasicInfo.bRightheadrestdisplay = false;
                            }
                            if (RichanXBSCan.this.mAirSupplierID == 5) {
                                RichanXBSCan.m_stBasicInfo.bLeftReardisplaySource = (bydata[3] >> 2) & 3;
                                RichanXBSCan.m_stBasicInfo.bRightReardisplaySource = (bydata[3] >> 4) & 3;
                                RichanXBSCan.m_stBasicInfo.bRearAudioControl = 3 & (bydata[3] >> 6);
                                if ((bydata[4] & 128) > 0) {
                                    RichanXBSCan.m_stBasicInfo.bRearMute = true;
                                } else {
                                    RichanXBSCan.m_stBasicInfo.bRearMute = false;
                                }
                                if ((bydata[4] & 64) > 0) {
                                    RichanXBSCan.m_stBasicInfo.bRemoteControlLock = true;
                                } else {
                                    RichanXBSCan.m_stBasicInfo.bRemoteControlLock = false;
                                }
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleAmplifierCmd(byte[] bydata) {
                            Intent intent = new Intent(EventUtils.CAR_AMPLIFIER_EVT);
                            intent.putExtra(EventUtils.CAR_AMPLIFIER_EVT_TRA, bydata);
                            RichanXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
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
        byte[] bArr = {-58, 4, 1, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[3] = (byte) calendar.get(11);
        bArr[4] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        if (this.mAirSupplierID == 15) {
            bArr[0] = -109;
        }
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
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
