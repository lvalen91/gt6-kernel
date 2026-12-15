package com.szchoiceway.canbus.FordCanbus;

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
import android.provider.Settings;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.util.Log;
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
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.CarAirClickWithVoice;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.CanbusRecDataService;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.FocusCanbus.stSyncInfo;
import com.szchoiceway.canbus.FocusCanbus.stSyncV3MediaPlayTimeInfo;
import com.szchoiceway.canbus.FocusCanbus.stSyncV3MenuInfo;
import com.szchoiceway.canbus.FocusCanbus.stSyncV3MenuItemInfo;
import com.szchoiceway.canbus.FocusCanbus.stSyncV3PhoneCallInfo;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.MultipleUtils;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.nio.ByteBuffer;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class TDFordCan extends View implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener, CanbusRecDataService.OnCanProcessCmd {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_CAR_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_LAMP_INFO_CMD = 105;
    public static final byte CAN_CAR_RADIO_INFO_CMD = 98;
    public static final byte CAN_ENGINE_SPPEED_INFO_CMD = 104;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_LANGUAGE_INFO_CMD = 39;
    public static final byte CAN_ORIGINAL_CAR_VOL_INFO_CMD = 124;
    public static final byte CAN_RADAR_STATE_CMD = 37;
    public static final byte CAN_REAR_AIR_INFO_CMD = 107;
    public static final String CAN_SEAT_DATA = "CAN_SEAT_DATA";
    public static final String CAN_SEAT_DATA_EVT = "com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT";
    public static final byte CAN_SPPEED_INFO_CMD = 106;
    public static final byte CAN_SYNCV3_MEDIA_PLAYTIME_INFO_CMD = 82;
    public static final byte CAN_SYNCV3_MENU_INFO_CMD = 80;
    public static final byte CAN_SYNCV3_MENU_ITEM_INFO_CMD = 81;
    public static final byte CAN_SYNCV3_PHONE_CALLTIME_INFO_CMD = 83;
    public static final byte CAN_SYNC_AUDIO_SWITCH_REQUEST_CMD = 121;
    public static final byte CAN_SYNC_CONTROL_RADIO_INFO_CMD = 86;
    public static final byte CAN_SYNC_SRT_DOWN_CMD = 113;
    public static final byte CAN_SYNC_SRT_UP_CMD = 112;
    public static final byte CAN_SYNC_STATUS_CMD = 120;
    public static final byte CAN_SYNC_STR_SOFT_CMD = 114;
    public static final byte CAN_SYNC_VEDIO_SWITCH_REQUEST_CMD = 123;
    public static final byte CAN_TIME_SET_STATE_CMD = 38;
    public static final byte CAN_VERSION_INFO_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 102;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final int MSG_START_ANIM_CAR_EVENT = 4168;
    private static final int MSG_START_ANIM_EVENT = 4169;
    private static final int MSG_STOP_ANIM_EVENT = 4170;
    protected static final String TAG = "TDFordCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AIR_REAR_CYT_DATA = 4152;
    private static final int WHAT_AUTOMATIC_PARKING = 4104;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_NEW_AIR_INFO_EVT = 4163;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_CAN_SWITCH_PACKAGE_INFO_EVT = 4164;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_CHECK_CALL_PLAY_EVT = 4149;
    private static final int WHAT_CONNECT_SRV = 4103;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REAR_AIR_DATA = 4105;
    private static final int WHAT_REFRESH_AIR_DATA = 4106;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_REQUEST_VERSION_EVT = 4162;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private static int g_byKeyVal;
    private static int iCAN_RECE_BUTTON_FLAG;
    private static int iCanCar_button;
    private static CanApp mApp;
    private static int receive_can_key_time;
    private boolean autoSwitch;
    private boolean bAccAnimStatus;
    private boolean bCarCallAutoSwitch;
    private boolean bFunFootOld;
    private boolean bFunHeadOld;
    private boolean bFunLevelOld;
    private boolean bModeSwitch;
    private boolean bMoveFanlevelPosition;
    private boolean bPower;
    private boolean bPowerWakeUp;
    private boolean bYouTai;
    ByteBuffer bufArray;
    byte byEngineSpeedH;
    byte byEngineSpeedL;
    int downUpState;
    private int iAirMode;
    private int iAirRearMode;
    private int iCarAirDuration;
    int iCarSpeed;
    public int iHostBtnKey;
    int iOutsideTmpBK;
    public int[] iRadarArray3;
    private int iVerRequestConut;
    private int lastMode;
    private int mAirSupplierID;
    private AnimationDrawable mAnimAirBlowDrawable;
    private AnimationDrawable mAnimCarDrawable;
    private byte[] mAutoMatpicParkingByte;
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
    private FordTaurusClickEvent mFordTaurusClickEvt;
    private Handler mHandler;
    private int mHeight;
    private boolean mIsCarAirShow;
    private boolean mIsManualAir;
    private int mLogoType;
    protected SysInforModule mModel;
    private View.OnTouchListener mMyTouchEvt;
    private boolean mNightMode;
    private float mPosX;
    private float mPosY;
    protected Handler mProcessHandler;
    private SysProviderOpt mProvider;
    private int mRadioBndNum;
    private int mRadioMaxFreq;
    private int mRadioMinFreq;
    private int mRadioStepFreq;
    private int mRequestNum;
    private int mRetractPos;
    int mScreenHeight;
    int mScreenWidth;
    private boolean mShowRearAir;
    private int mSystemTitleHeight;
    private String mTopActClassName;
    private String mTopClassName;
    private String mTopPackageName;
    private boolean mVWAirkeyState;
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
    private String sOutsideTempOld;
    private WindowManager wm;
    private WindowManager.LayoutParams wmCarAirParams;
    public static stSyncInfo m_stSyncInfo = new stSyncInfo();
    public static stSyncV3MenuInfo m_stSyncV3MenuInfo = new stSyncV3MenuInfo();
    public static stSyncV3MenuItemInfo m_stSyncV3MenuItemInfo = new stSyncV3MenuItemInfo();
    public static stSyncV3MediaPlayTimeInfo m_stSyncV3MediaPlayTimeInfo = new stSyncV3MediaPlayTimeInfo();
    public static stSyncV3PhoneCallInfo m_stSyncV3PhoneCallInfo = new stSyncV3PhoneCallInfo();
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public static byte mbyDoorData = 0;
    public static byte mbyDoorDataOld = 0;
    private static int m_iWheelTrackData = 0;
    private static byte[] mAirData = new byte[9];
    private static byte[] m_stBackRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stHeadRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stLeftRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stRightRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stBackRadarInfoOld = null;
    private static byte[] m_stHeadRadarInfoOld = null;
    private static byte[] mAirDataold = new byte[20];
    private static byte[] mAirDataoldRear = new byte[20];
    private static boolean bFirstRecAir = true;
    private static boolean bFirstPowerOn = true;
    public static byte mbyTurnRightData = 0;
    public static byte mbyTurnRightDataOld = 0;
    private static long mCurTick = 0;

    public static int BIT_OFF(int val, int pos) {
        return val & (~(1 << pos));
    }

    public static int BIT_ON(int val, int pos) {
        return val | (1 << pos);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public int read_bit(int Data, int pos) {
        int i = 1 << pos;
        return (Data & i) == i ? 1 : 0;
    }

    public void sendMuteTime(int time) {
    }

    static /* synthetic */ int access$4508() {
        int i = receive_can_key_time;
        receive_can_key_time = i + 1;
        return i;
    }

    static /* synthetic */ int access$7508(TDFordCan tDFordCan) {
        int i = tDFordCan.mRequestNum;
        tDFordCan.mRequestNum = i + 1;
        return i;
    }

    static /* synthetic */ int access$8808(TDFordCan tDFordCan) {
        int i = tDFordCan.iVerRequestConut;
        tDFordCan.iVerRequestConut = i + 1;
        return i;
    }

    public TDFordCan(Context context) {
        super(context);
        this.mFordTaurusClickEvt = new FordTaurusClickEvent();
        this.mVWClickEvt = new VWClickEvent();
        this.mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
        this.mBtnDelLongClick = null;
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
        this.mProvider = null;
        this.mCarType = 0;
        this.mTopActClassName = "";
        this.mBTConnectState = 0;
        this.mRetractPos = 0;
        this.mbTmpUnitC = true;
        this.iRadarArray3 = new int[9];
        this.mlytHighLanderRearAir = null;
        this.mRequestNum = 0;
        this.mAutoMatpicParkingByte = null;
        this.mCarAirState = CarAirState.getCarAirStateInstance();
        this.miValidMode = 0;
        this.mShowRearAir = false;
        this.mIsManualAir = false;
        this.mRadioBndNum = 0;
        this.mRadioMaxFreq = 0;
        this.mRadioMinFreq = 0;
        this.mRadioStepFreq = 0;
        this.lastMode = 99;
        this.autoSwitch = false;
        this.bModeSwitch = false;
        this.mTopPackageName = "";
        this.mTopClassName = "";
        this.mCarYear = 0;
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
        this.iHostBtnKey = 0;
        this.bPower = false;
        this.bPowerWakeUp = false;
        this.sOutsideTempOld = "";
        this.mLogoType = 0;
        this.mAirSupplierID = 0;
        this.bMoveFanlevelPosition = true;
        this.iAirMode = 0;
        this.iAirRearMode = 0;
        this.bCarCallAutoSwitch = false;
        this.bYouTai = false;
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
        this.iVerRequestConut = 0;
        this.mMyTouchEvt = new View.OnTouchListener() { // from class: com.szchoiceway.canbus.FordCanbus.TDFordCan.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                int action = event.getAction();
                if (action == 0) {
                    TDFordCan.this.mPosX = event.getX();
                    TDFordCan.this.mPosY = event.getY();
                    return false;
                }
                if (action != 1) {
                    if (action != 2) {
                        return false;
                    }
                    TDFordCan.this.mCurPosX = event.getX();
                    TDFordCan.this.mCurPosY = event.getY();
                    return false;
                }
                TDFordCan.this.mCurPosX = event.getX();
                TDFordCan.this.mCurPosY = event.getY();
                Log.i(TDFordCan.TAG, "mCarAirView mCurPosX = " + TDFordCan.this.mCurPosX + ", mCurPosY = " + TDFordCan.this.mCurPosY);
                if (TDFordCan.this.mCurPosY - TDFordCan.this.mPosY > 0.0f && Math.abs(TDFordCan.this.mCurPosY - TDFordCan.this.mPosY) > 250.0f) {
                    Log.i(TDFordCan.TAG, "向下滑動");
                    if (!TDFordCan.this.mIsCarAirShow) {
                        return false;
                    }
                    TDFordCan.this.mHandler.removeMessages(4097);
                    TDFordCan.this.mHandler.sendEmptyMessageDelayed(4097, 0L);
                    return false;
                }
                if (TDFordCan.this.mCurPosY - TDFordCan.this.mPosY < 0.0f && Math.abs(TDFordCan.this.mCurPosY - TDFordCan.this.mPosY) > 250.0f) {
                    Log.i(TDFordCan.TAG, "向上滑动");
                    return false;
                }
                if (TDFordCan.this.mCurPosX - TDFordCan.this.mPosX > 0.0f && Math.abs(TDFordCan.this.mCurPosX - TDFordCan.this.mPosX) > 250.0f) {
                    Log.i(TDFordCan.TAG, "向右滑动");
                    return false;
                }
                if (TDFordCan.this.mCurPosX - TDFordCan.this.mPosX >= 0.0f || Math.abs(TDFordCan.this.mCurPosX - TDFordCan.this.mPosX) <= 250.0f) {
                    return false;
                }
                Log.i(TDFordCan.TAG, "向左滑动");
                return false;
            }
        };
        this.mVWAirkeyState = true;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.TDFordCan.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int recordInteger;
                int i = message.what;
                if (i == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    int i2 = messageObtainMessage.arg2;
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = message.arg1;
                    messageObtainMessage.arg2 = message.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                    return;
                }
                if (i == TDFordCan.WHAT_HIDE_AIR_WND) {
                    Log.i(TDFordCan.TAG, "Hide Air Wnd");
                    return;
                }
                if (i == TDFordCan.WHAT_CHECK_CALL_PLAY_EVT) {
                    TDFordCan.m_stSyncInfo.bDeviceInPlaying = false;
                    TDFordCan.this.mHandler.removeMessages(TDFordCan.WHAT_CHECK_CALL_PLAY_EVT);
                    TDFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                    return;
                }
                int i3 = 22;
                if (i == 4096) {
                    if (TDFordCan.this.mAirSupplierID == 22) {
                        TDFordCan.this.refreshFordCytAirInfor();
                        return;
                    } else {
                        TDFordCan.this.OnRefreshCanAirInfo();
                        return;
                    }
                }
                if (i == 4097) {
                    Log.i(TDFordCan.TAG, "WHAT_AUTO_EXIT");
                    TDFordCan.this.hideCarAirWnd();
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, TDFordCan.mbyDoorData);
                    TDFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    TDFordCan.this.mHandler.removeMessages(4146);
                    TDFordCan.this.mHandler.sendEmptyMessageDelayed(4146, 5000L);
                    return;
                }
                if (i == TDFordCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    if (TDFordCan.bFirstPowerOn) {
                        boolean unused = TDFordCan.bFirstPowerOn = false;
                        TDFordCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                        TDFordCan.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                        TDFordCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                        TDFordCan.this.mRequestNum = 0;
                    }
                    if (TDFordCan.this.mRequestNum < 3) {
                        TDFordCan.access$7508(TDFordCan.this);
                        TDFordCan.this.sendQToCan((byte) 48, (byte) 0);
                        TDFordCan.this.sendQToCan((byte) 36, (byte) 0);
                        if (Build.VERSION.SDK_INT >= 27) {
                            recordInteger = TDFordCan.this.mProvider.getRecordInteger("Sys_Backcar_type_key_set", 0);
                        } else {
                            recordInteger = !TDFordCan.this.mProvider.getRecordBoolean("Sys_Backcar_type_key_set", false) ? 1 : 0;
                        }
                        byte[] bArr = {EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 2, 0};
                        if (TDFordCan.this.mCarType == 3 || TDFordCan.this.mCarType == 4) {
                            if (TDFordCan.this.mCarYear == 1) {
                                bArr[2] = 3;
                            } else if (TDFordCan.this.mCarYear == 2) {
                                bArr[2] = 28;
                            } else {
                                bArr[2] = 2;
                            }
                        } else if (TDFordCan.this.mLogoType == 256) {
                            if (TDFordCan.this.mCarYear == 1 || TDFordCan.this.mCarYear == 5) {
                                bArr[2] = 6;
                            } else if (TDFordCan.this.mCarYear == 2) {
                                bArr[2] = 20;
                            } else if (TDFordCan.this.mCarYear == 3) {
                                bArr[2] = 29;
                            } else {
                                bArr[2] = 5;
                            }
                        } else if (TDFordCan.this.mCarType == 1 || TDFordCan.this.mCarType == 2) {
                            if (TDFordCan.this.mLogoType == 11) {
                                if (TDFordCan.this.mCarYear == 1) {
                                    bArr[2] = 12;
                                } else {
                                    bArr[2] = 11;
                                }
                            } else if (TDFordCan.this.mCarYear == 1) {
                                bArr[2] = 10;
                            } else {
                                bArr[2] = 9;
                            }
                        } else if (TDFordCan.this.mLogoType == 161) {
                            if (TDFordCan.this.mCarYear == 0) {
                                bArr[2] = 17;
                            } else if (TDFordCan.this.mCarYear == 1) {
                                bArr[2] = 27;
                            } else if (TDFordCan.this.mCarYear == 2) {
                                bArr[2] = 8;
                            } else if (TDFordCan.this.mCarYear == 3) {
                                bArr[2] = 18;
                            } else if (TDFordCan.this.mCarYear == 4) {
                                bArr[2] = 19;
                            }
                        } else if (TDFordCan.this.mLogoType == 162) {
                            if (TDFordCan.this.mCarYear == 0) {
                                bArr[2] = 17;
                            } else if (TDFordCan.this.mCarYear == 1 || TDFordCan.this.mCarYear == 5) {
                                bArr[2] = 7;
                            } else if (TDFordCan.this.mCarYear == 2) {
                                bArr[2] = 8;
                            } else if (TDFordCan.this.mCarYear == 3) {
                                bArr[2] = 18;
                            } else if (TDFordCan.this.mCarYear == 4) {
                                bArr[2] = 19;
                            }
                        } else if (TDFordCan.this.mCarType == 5) {
                            if (TDFordCan.this.mCarYear == 1) {
                                bArr[2] = 16;
                            } else if (TDFordCan.this.mCarYear == 2) {
                                bArr[2] = 31;
                            } else if (TDFordCan.this.mCarYear == 4) {
                                bArr[2] = 35;
                            } else {
                                bArr[2] = 15;
                            }
                        } else if (TDFordCan.this.mCarType == 6) {
                            if (TDFordCan.this.mCarYear == 2) {
                                bArr[2] = 32;
                            } else if (TDFordCan.this.mCarYear == 3) {
                                bArr[2] = 15;
                            } else if (TDFordCan.this.mCarYear == 4) {
                                bArr[2] = 35;
                            } else {
                                bArr[2] = 16;
                            }
                        } else if (TDFordCan.this.mCarType == 45) {
                            if (TDFordCan.this.mCarYear == 1) {
                                bArr[2] = 23;
                            } else {
                                bArr[2] = 21;
                            }
                        } else if (TDFordCan.this.mCarType == 46) {
                            if (TDFordCan.this.mCarYear == 1) {
                                bArr[2] = 13;
                            } else if (TDFordCan.this.mCarYear == 2) {
                                bArr[2] = 14;
                            } else {
                                bArr[2] = 22;
                            }
                        } else if (TDFordCan.this.mCarType == 200) {
                            if (TDFordCan.this.mCarYear == 0) {
                                bArr[2] = 26;
                            } else if (TDFordCan.this.mCarYear == 2) {
                                bArr[2] = 30;
                            }
                        } else if (TDFordCan.this.mCarType == 228 || TDFordCan.this.mCarType == 229) {
                            if (TDFordCan.this.mCarYear == 1) {
                                bArr[2] = 25;
                            } else {
                                bArr[2] = 24;
                            }
                        } else if (TDFordCan.this.mCarType == 202) {
                            bArr[2] = 5;
                        } else if (TDFordCan.this.mCarType == 201) {
                            bArr[2] = 26;
                        } else if (TDFordCan.this.mCarType == 238) {
                            bArr[2] = 5;
                        } else if (TDFordCan.this.mCarType == 237) {
                            bArr[2] = 26;
                        }
                        if (recordInteger == 0) {
                            bArr[3] = 0;
                        } else {
                            bArr[3] = 1;
                        }
                        TDFordCan.this.SendCmdLstToCanbus(bArr);
                    }
                    TDFordCan.this.mHandler.removeMessages(TDFordCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                    TDFordCan.this.mHandler.sendEmptyMessageDelayed(TDFordCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                    return;
                }
                if (i == TDFordCan.WHAT_CAN_CAR_CONSOLE_EVT) {
                    Log.i(TDFordCan.TAG, "msg.arg1 = " + message.arg1);
                    TDFordCan.this.OnStartActivity(message.arg1);
                    return;
                }
                if (i != 4152) {
                    switch (i) {
                        case 4099:
                            TDFordCan.this.showCarAirWnd();
                            break;
                        case 4100:
                            TDFordCan.this.checkTopActivtyChange();
                            break;
                        case 4101:
                            Locale locale = Locale.getDefault();
                            String language = locale.getLanguage();
                            String lowerCase = locale.getCountry().toLowerCase();
                            Log.i(TDFordCan.TAG, "onReceive: ACTION_LOCALE_CHANGED == " + language + " | country ==  " + lowerCase);
                            if ("zh".equals(language)) {
                                i3 = 27;
                            } else if ("us".equals(lowerCase)) {
                                i3 = 3;
                            } else if ("de".equals(language)) {
                                i3 = 4;
                            } else if ("it".equals(lowerCase)) {
                                i3 = 5;
                            } else if ("fr".equals(language)) {
                                i3 = "fr".equals(lowerCase) ? 6 : 7;
                            } else if ("es".equals(language)) {
                                i3 = "es".equals(lowerCase) ? 8 : 9;
                            } else if ("tr".equals(language)) {
                                i3 = 10;
                            } else if ("ru".equals(language)) {
                                i3 = 11;
                            } else if ("nl".equals(language)) {
                                i3 = 12;
                            } else if ("pl".equals(language)) {
                                i3 = 14;
                            } else if ("se".equals(language)) {
                                i3 = 18;
                            } else if (!"pt".equals(language)) {
                                i3 = 2;
                            }
                            TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_LKSS, i3);
                            break;
                        case 4102:
                            TDFordCan.this.updateCarAirWnd();
                            break;
                        default:
                            switch (i) {
                                case TDFordCan.WHAT_AUTOMATIC_PARKING /* 4104 */:
                                    if (TDFordCan.this.mAutoMatpicParkingByte != null) {
                                        Intent intent2 = new Intent(EventUtils.CAR_AUTOMATIC_PARKING);
                                        intent2.putExtra(EventUtils.CAR_AUTOMATIC_PARKING_INFO, TDFordCan.this.mAutoMatpicParkingByte);
                                        TDFordCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                        TDFordCan.this.mHandler.removeMessages(TDFordCan.WHAT_AUTOMATIC_PARKING);
                                        if (TDFordCan.this.mAutoMatpicParkingByte[4] >= 2 && (TDFordCan.this.mAutoMatpicParkingByte[3] & 1) != 0) {
                                            TDFordCan.this.mHandler.sendEmptyMessageDelayed(TDFordCan.WHAT_AUTOMATIC_PARKING, 1000L);
                                            break;
                                        }
                                    }
                                    break;
                                case TDFordCan.WHAT_REAR_AIR_DATA /* 4105 */:
                                    TDFordCan.this.refreshRearAirInfo();
                                    break;
                                case TDFordCan.WHAT_REFRESH_AIR_DATA /* 4106 */:
                                    byte[] bArr2 = (byte[]) message.obj;
                                    if (bArr2 != null) {
                                        TDFordCan.this.refreshFordAirInfor(bArr2);
                                        TDFordCan.this.refreshFordCytAirInfor();
                                        break;
                                    }
                                    break;
                                default:
                                    switch (i) {
                                        case TDFordCan.WHAT_REQUEST_VERSION_EVT /* 4162 */:
                                            TDFordCan.access$8808(TDFordCan.this);
                                            if (TDFordCan.this.mAirSupplierID == 22 && TDFordCan.this.iVerRequestConut < 3) {
                                                TDFordCan.this.sendVWAirKey(7);
                                                TDFordCan.this.mHandler.removeMessages(TDFordCan.WHAT_REQUEST_VERSION_EVT);
                                                TDFordCan.this.mHandler.sendEmptyMessageDelayed(TDFordCan.WHAT_REQUEST_VERSION_EVT, 10000L);
                                                break;
                                            }
                                            break;
                                        case TDFordCan.WHAT_CAN_NEW_AIR_INFO_EVT /* 4163 */:
                                            Intent intent3 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                            intent3.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TDFordCan.this.mCarAirState);
                                            TDFordCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                            break;
                                        case TDFordCan.WHAT_CAN_SWITCH_PACKAGE_INFO_EVT /* 4164 */:
                                            if (TDFordCan.this.mTopPackageName != null && TDFordCan.this.mTopClassName != null && !TDFordCan.this.mTopPackageName.equals("com.szchoiceway.musicplayer") && !TDFordCan.this.mTopPackageName.equals("com.szchoiceway.videoplayer") && !TDFordCan.this.mTopPackageName.equals("com.android.atslcarconsole") && TDFordCan.this.mTopPackageName.length() > 0 && TDFordCan.this.mTopClassName.length() > 0) {
                                                EventUtils.startActivityIfNotRuning(TDFordCan.this.mContext, TDFordCan.this.mTopPackageName, TDFordCan.this.mTopClassName);
                                            }
                                            TDFordCan.this.mTopPackageName = "";
                                            TDFordCan.this.mTopClassName = "";
                                            break;
                                        default:
                                            switch (i) {
                                                case 4168:
                                                    if (TDFordCan.this.mAnimCarDrawable != null && !TDFordCan.this.mAnimCarDrawable.isRunning() && TDFordCan.this.bAccAnimStatus) {
                                                        TDFordCan.this.bAccAnimStatus = false;
                                                        TDFordCan.this.mAnimCarDrawable.start();
                                                        TDFordCan tDFordCan = TDFordCan.this;
                                                        tDFordCan.setAirWindModeAnimStart(tDFordCan.iCarAirDuration);
                                                        break;
                                                    }
                                                    break;
                                                case 4169:
                                                    if (TDFordCan.this.mAnimCarDrawable != null && TDFordCan.this.mAnimCarDrawable.isRunning()) {
                                                        TDFordCan.this.mAnimCarDrawable.stop();
                                                    }
                                                    if (TDFordCan.this.mCarAirState.bFunDirectLevel || TDFordCan.this.mCarAirState.bFunDirectHead || TDFordCan.this.mCarAirState.bFunDirectFoot) {
                                                        if (TDFordCan.this.mimgCarAirBlowAmin != null) {
                                                            TDFordCan.this.mimgCarAirBlowAmin.setVisibility(0);
                                                        }
                                                        if (TDFordCan.this.mAnimAirBlowDrawable != null && !TDFordCan.this.mAnimAirBlowDrawable.isRunning()) {
                                                            TDFordCan.this.mAnimAirBlowDrawable.start();
                                                        }
                                                    } else if (TDFordCan.this.mimgCarAirBlowAmin != null) {
                                                        TDFordCan.this.mimgCarAirBlowAmin.setVisibility(8);
                                                    }
                                                    removeMessages(4170);
                                                    sendEmptyMessageDelayed(4170, 3000L);
                                                    break;
                                                case 4170:
                                                    if (TDFordCan.this.mAnimAirBlowDrawable != null && TDFordCan.this.mAnimAirBlowDrawable.isRunning()) {
                                                        TDFordCan.this.mAnimAirBlowDrawable.stop();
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
                byte[] bArr3 = (byte[]) message.obj;
                if (bArr3 == null) {
                    return;
                }
                TDFordCan.this.refreshVWAirRearInfor(bArr3);
                TDFordCan.this.refreshVWAirRearInfor();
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
        this.mShowRearAir = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_REAR_AIR, this.mShowRearAir);
        this.mLogoType = mApp.getLogoType();
        this.mCarYear = mApp.getCarYear();
        this.mProvider.updateRecord(SysProviderOpt.MONDEO_CAR_PHONE_CALL_STATE, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
        this.bYouTai = this.mProvider.getRecordBoolean("Sys_YouTai_Car_Set", false);
        int[] iArr = this.iRadarArray3;
        iArr[0] = 160;
        iArr[1] = 20;
        iArr[2] = 40;
        iArr[3] = 60;
        iArr[4] = 80;
        iArr[5] = 110;
        iArr[6] = 140;
        iArr[7] = 140;
        iArr[8] = 140;
        this.mCarAirClickWithVoice = new CarAirClickWithVoice(this.mContext);
        this.mConfiguration = new Configuration(this.mContext.getResources().getConfiguration());
        initCarAirWnd();
        registerReceiver();
        CanbusRecDataService.setOnCanProcessCmd(this);
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2500L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_VERSION_EVT, 2000L);
        Log.i(TAG, "***TDFordCan****");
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
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            this.iVerRequestConut = 0;
            this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_VERSION_EVT, 4000L);
            bFirstPowerOn = true;
            this.bCarCallAutoSwitch = false;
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
        Message messageObtainMessage = this.mHandler.obtainMessage();
        messageObtainMessage.what = WHAT_CAN_CAR_CONSOLE_EVT;
        messageObtainMessage.arg1 = iMode;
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

    private void initCarAirWnd() {
        MultipleUtils.setCustomDensity(null, getResources(), 1);
        this.mNightMode = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        Log.i(TAG, "initCarAirWnd: mNightMode = " + this.mNightMode);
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
        int i = this.mCarType;
        if ((i == 161 || i == 228) && this.mAirSupplierID == 22) {
            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_f150_lo_td, null);
        } else if (i == 162 && (this.mAirSupplierID == 22 || this.mCarYear == 0)) {
            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_f150_lo_auto_td, null);
        } else if (i == 6 && this.mAirSupplierID == 22) {
            this.mCarAirView = View.inflate(this.mContext, R.layout.edgellow_activity_air_main, null);
        } else if (i == 46 && this.mAirSupplierID == 22) {
            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_yema_air_hi, null);
        } else if (i == 45 && this.mAirSupplierID == 22) {
            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_yema_air_low, null);
        } else if (i == 200) {
            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_explore_lo_td, null);
        } else if (i == 237) {
            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_ford_expedition_air_lo_td, null);
        } else if (i == 229) {
            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_ford_everest_air_hi_td, null);
        } else {
            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_main_mengdeo_td, null);
        }
        this.mCarAirView.setFocusable(true);
        this.mCarAirView.setFocusableInTouchMode(true);
        this.mCarAirView.requestFocus();
        this.mCarAirView.setOnKeyListener(new View.OnKeyListener() { // from class: com.szchoiceway.canbus.FordCanbus.TDFordCan.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (keyCode != 4) {
                    return true;
                }
                TDFordCan.this.mHandler.sendEmptyMessage(4097);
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
        int i;
        Log.i(TAG, "initCamryView");
        View view = this.mCarAirView;
        if (view == null) {
            return;
        }
        this.mlytHighLanderRearAir = (RelativeLayout) view.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnExitRearAir, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnRearAir, R.id.btnRearRearLock, R.id.btnRearPower, R.id.btnFWndWiperHeat};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i2 = 0; i2 < 21; i2++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i2]);
            if (viewFindViewById != null) {
                if (this.mAirSupplierID == 22) {
                    viewFindViewById.setOnClickListener(this.mVWClickEvt);
                } else {
                    viewFindViewById.setOnClickListener(this.mFordTaurusClickEvt);
                }
            }
        }
        for (int i3 = 0; i3 < 10; i3++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i3]);
            if (viewFindViewById2 != null) {
                if (this.mAirSupplierID == 22) {
                    viewFindViewById2.setOnClickListener(this.mVWClickEvt);
                } else {
                    viewFindViewById2.setOnClickListener(this.mFordTaurusClickEvt);
                }
            }
        }
        if (this.mLogoType == 256 || (i = this.mCarType) == 5 || i == 6 || i == 200 || i == 228 || i == 202 || i == 201 || i == 238 || i == 237) {
            View viewFindViewById3 = this.mCarAirView.findViewById(R.id.btnRearAir);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(0);
            }
            TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvFrontSeatControl);
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
        View viewFindViewById4 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(0);
            viewFindViewById4.setOnTouchListener(this);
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

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (v.getId() == R.id.vwTouchHook) {
            Log.i(TAG, "vwTouchHook onTouch");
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

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Log.i(TAG, "v.getId()=" + v.getId());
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
            if (event.getAction() != 0) {
                if (TDFordCan.this.mBtnDelLongClick != null) {
                    return TDFordCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                }
                return false;
            }
            if (TDFordCan.this.mBtnDelLongClick != null) {
                TDFordCan.this.mBtnDelLongClick.exitThread();
                TDFordCan.this.mBtnDelLongClick = null;
            }
            TDFordCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
            TDFordCan.this.mBtnDelLongClick.setView(v, this, this);
            TDFordCan.this.mBtnDelLongClick.start();
            TDFordCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(TDFordCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 2);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 4);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 23);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 3);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 24);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (TDFordCan.this.mlytHighLanderRearAir != null) {
                        if (TDFordCan.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            TDFordCan.this.WgtSetShowHide(R.id.btnRearAir, false);
                            TDFordCan.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                            TDFordCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            TDFordCan.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            TDFordCan.this.WgtSetShowHide(R.id.btnRearAir, true);
                            TDFordCan.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                            TDFordCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            TDFordCan.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    TDFordCan.this.refreshRearAirInfo();
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 55);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 62);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 53);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    TDFordCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 57);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 56);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 54);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    TDFordCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 49);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 50);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 60);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 58);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 7);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 1);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 6);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 22);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    TDFordCan.this.setRotateAnimStart(R.id.btnRearFanAdd);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 21);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    TDFordCan.this.setRotateAnimStart(R.id.btnRearFanSub);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 20);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 19);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 17);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 18);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 51);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 52);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 61);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 59);
                    TDFordCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 0);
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
                if (TDFordCan.this.mBtnDelLongClick != null) {
                    return TDFordCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                }
                return false;
            }
            if (TDFordCan.this.mBtnDelLongClick != null) {
                TDFordCan.this.mBtnDelLongClick.exitThread();
                TDFordCan.this.mBtnDelLongClick = null;
            }
            TDFordCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
            TDFordCan.this.mBtnDelLongClick.setView(v, this, this);
            TDFordCan.this.mBtnDelLongClick.start();
            TDFordCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(TDFordCan.TAG, "VWClickEvent v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    TDFordCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    TDFordCan.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    TDFordCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    TDFordCan.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    TDFordCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (TDFordCan.this.mlytHighLanderRearAir != null) {
                        if (TDFordCan.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            TDFordCan.this.WgtSetShowHide(R.id.btnRearAir, false);
                            TDFordCan.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                            TDFordCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            TDFordCan.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            TDFordCan.this.WgtSetShowHide(R.id.btnRearAir, true);
                            TDFordCan.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                            TDFordCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            TDFordCan.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    TDFordCan.this.sendVWAirKey(3);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    TDFordCan.this.sendVWAirKey(38);
                    break;
                case R.id.btnFWndWiperHeat /* -1609954822 */:
                    TDFordCan.this.sendVWAirKey(86);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    TDFordCan.this.sendVWAirKey(20);
                    TDFordCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    TDFordCan.this.sendVWAirKey(31);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    TDFordCan.this.sendVWAirKey(29);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    TDFordCan.this.sendVWAirKey(21);
                    TDFordCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    TDFordCan.this.sendVWAirKey(15);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    TDFordCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    TDFordCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    TDFordCan.this.sendVWAirKey(45);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    TDFordCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if ((TDFordCan.this.mCarType != 161 && TDFordCan.this.mCarType != 162) || TDFordCan.this.mCarYear != 0) {
                        if (TDFordCan.this.iAirMode == 1) {
                            TDFordCan.this.iAirMode = 2;
                            TDFordCan.this.sendVWAirKey(29);
                        } else if (TDFordCan.this.iAirMode == 2) {
                            TDFordCan.this.iAirMode = 0;
                            TDFordCan.this.sendVWAirKey(31);
                        } else {
                            TDFordCan.this.iAirMode = 1;
                            TDFordCan.this.sendVWAirKey(3);
                        }
                    } else {
                        TDFordCan.this.sendVWAirKey(17);
                    }
                    break;
                case R.id.btnPower /* -1609954624 */:
                    TDFordCan.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    TDFordCan.this.sendVWAirKey(4);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    TDFordCan.this.sendVWAirKey(51);
                    TDFordCan.this.setRotateAnimStart(R.id.btnRearFanAdd);
                    break;
                case R.id.btnRearFanDown /* -1609954530 */:
                    TDFordCan.this.sendVWAirKey(57);
                    break;
                case R.id.btnRearFanMid /* -1609954529 */:
                    TDFordCan.this.sendVWAirKey(56);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    TDFordCan.this.sendVWAirKey(52);
                    TDFordCan.this.setRotateAnimStart(R.id.btnRearFanSub);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    TDFordCan.this.sendVWAirKey(49);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    TDFordCan.this.sendVWAirKey(50);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    TDFordCan.this.sendVWAirKey(37);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    TDFordCan.this.sendVWAirKey(48);
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    TDFordCan.this.sendVWAirKey(37);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (TDFordCan.this.mCarType == 45) {
                        TDFordCan.this.sendVWAirKey(9);
                    } else {
                        TDFordCan.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (TDFordCan.this.mCarType == 45) {
                        TDFordCan.this.sendVWAirKey(10);
                    } else {
                        TDFordCan.this.sendVWAirKey(12);
                    }
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    TDFordCan.this.sendVWAirKey(46);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    TDFordCan.this.sendVWAirKey(14);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    TDFordCan.this.sendVWAirKey(20);
                    TDFordCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    TDFordCan.this.sendVWAirKey(21);
                    TDFordCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    TDFordCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    TDFordCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    TDFordCan.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    TDFordCan.this.sendVWAirKey(12);
                    break;
            }
            return false;
        }
    }

    void sendVWAirKey(int key) {
        byte[] bArr = new byte[8];
        bArr[0] = 48;
        bArr[1] = 51;
        bArr[2] = 5;
        bArr[3] = (byte) (key & 255);
        bArr[4] = (byte) (this.mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        int i = this.mCarType;
        if (i == 161 || i == 208 || i == 209 || i == 228 || i == 229) {
            int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_BAG_LIGHT_KEY, 1);
            if (recordInteger == 1) {
                bArr[5] = 16;
            } else if (recordInteger == 2) {
                bArr[5] = 32;
            } else {
                bArr[5] = 0;
            }
        } else {
            bArr[5] = 0;
        }
        int i2 = this.mCarType;
        if (i2 == 161 && this.mCarYear == 0) {
            bArr[6] = 1;
        } else if (i2 == 6) {
            bArr[6] = 19;
        } else if (i2 == 46) {
            if (this.bYouTai) {
                bArr[6] = 19;
            } else {
                bArr[6] = 18;
            }
        } else if (i2 == 45) {
            if (this.bYouTai) {
                bArr[6] = 20;
            } else {
                bArr[6] = 17;
            }
        } else if (i2 == 228) {
            bArr[6] = 1;
        } else if (i2 == 229) {
            bArr[6] = 2;
        } else {
            bArr[6] = 2;
        }
        bArr[7] = -86;
        this.mVWAirkeyState = !this.mVWAirkeyState;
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
            Log.i(TAG, "sendVWAirKey = " + EventUtils.bytesToHexString(bArr));
            mApp.setOutputData(bArr);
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
            Log.i(TAG, "showCarAirWnd mTopActClassName: " + this.mTopActClassName);
            if (this.mTopActClassName.startsWith("com.android.atslcarconsole.MainActivity")) {
                EventUtils.sendShowCarAirWndBroadcast(this.mContext, 0);
                return;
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
        this.mHandler.sendEmptyMessageDelayed(4097, 10000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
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

    /* JADX INFO: Access modifiers changed from: private */
    public void hideCarAirWnd() {
        View view;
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
        this.mHandler.sendEmptyMessageDelayed(4100, 400L);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_START);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_END);
        intentFilter.addAction(EventUtils.MCU_CAR_CANBUS_AIR_INFO);
        intentFilter.addAction(EventUtils.MCU_CAR_CAN_AIR_REAR_INFO);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
        intentFilter.addAction(EventUtils.ACTION_HOST_MCU_BUTTON_KEY);
        intentFilter.addAction(EventUtils.ACTION_NOTIFY_NAVI_SOUND_STATUS);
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

    void sendVWAirKey(int key, int key1) {
        byte[] bArr = {-58, 2, 0, 0};
        bArr[2] = (byte) key;
        bArr[3] = (byte) key1;
        SendCmdLstToCanbus(bArr);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra != null) {
                    TDFordCan.this.mHandler.sendMessage(TDFordCan.this.mHandler.obtainMessage(TDFordCan.WHAT_REFRESH_AIR_DATA, byteArrayExtra));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CAN_AIR_REAR_INFO)) {
                byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra2 != null) {
                    Log.i(TDFordCan.TAG, "onReceive REAR AIR:" + EventUtils.bytesToHexString(byteArrayExtra2));
                    TDFordCan.this.mHandler.sendMessage(TDFordCan.this.mHandler.obtainMessage(4152, byteArrayExtra2));
                    return;
                }
                return;
            }
            int i = 0;
            if (action.equals(EventUtils.ACTION_BACKCAR_START)) {
                if (TDFordCan.this.mProvider.getRecordInteger("Sys_Backcar_type_key_set", 0) == 0) {
                    TDFordCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, -89, 1});
                    return;
                } else {
                    TDFordCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, -89, 2});
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                TDFordCan.this.mHandler.removeMessages(4097);
                TDFordCan.this.mHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(TDFordCan.TAG, "onReceive WHAT_SHOW_WND");
                TDFordCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                TDFordCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                TDFordCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                TDFordCan.this.mHandler.sendEmptyMessage(4102);
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (TDFordCan.mApp == null || TDFordCan.mApp.getEvtService() == null) {
                        return;
                    }
                    TDFordCan.this.miValidMode = TDFordCan.mApp.getEvtService().getValidMode();
                    Log.i(TDFordCan.TAG, "****iValidMode**** == " + TDFordCan.this.miValidMode);
                    if (TDFordCan.this.miValidMode == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue() || TDFordCan.this.miValidMode == EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue()) {
                        boolean unused = TDFordCan.bFirstRecAir = true;
                        TDFordCan.this.mHandler.sendEmptyMessageDelayed(TDFordCan.WHAT_CAN_NEW_AIR_INFO_EVT, 500L);
                    }
                    TDFordCan tDFordCan = TDFordCan.this;
                    tDFordCan.SendModeInfo(tDFordCan.miValidMode);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                return;
            }
            if (action.equals(EventUtils.ACTION_NOTIFY_NAVI_SOUND_STATUS)) {
                int intExtra = intent.getIntExtra(EventUtils.ACTION_NAVI_SOUND_DATA, 0);
                Log.i(TDFordCan.TAG, "ACTION_NOTIFY_NAVI_SOUND_STATUS iNavSoundPlaying = " + intExtra);
                try {
                    if (TDFordCan.mApp == null || TDFordCan.mApp.getEvtService() == null) {
                        return;
                    }
                    TDFordCan.this.miValidMode = TDFordCan.mApp.getEvtService().getValidMode();
                    Log.i(TDFordCan.TAG, "****iValidMode**** == " + TDFordCan.this.miValidMode);
                    if (TDFordCan.mApp.getEvtService().GetBTStatus() < 4 && TDFordCan.this.miValidMode == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue()) {
                        TDFordCan tDFordCan2 = TDFordCan.this;
                        if (intExtra != 1) {
                            i = 1;
                        }
                        tDFordCan2.sendTDFordAirKey(EventUtils.CARTYPE_OLD_BADAO_LO_LO, i);
                        return;
                    }
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                TDFordCan.this.mX = intent.getIntExtra("xx", 0);
                TDFordCan.this.mY = intent.getIntExtra("yy", 0);
                TDFordCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                TDFordCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                TDFordCan.this.downUpState = intent.getIntExtra("State", 0);
                TDFordCan tDFordCan3 = TDFordCan.this;
                tDFordCan3.mXpos = (int) (((((double) tDFordCan3.mX) * 1.0d) / ((double) TDFordCan.this.mScreenWidth)) * 800.0d);
                TDFordCan tDFordCan4 = TDFordCan.this;
                tDFordCan4.mYpos = (int) (((((double) tDFordCan4.mY) * 1.0d) / ((double) TDFordCan.this.mScreenHeight)) * 480.0d);
                TDFordCan tDFordCan5 = TDFordCan.this;
                tDFordCan5.sendTouchPosTDFord(tDFordCan5.mXpos, TDFordCan.this.mYpos, TDFordCan.this.downUpState);
                return;
            }
            if (action.equals(EventUtils.ACTION_HOST_MCU_BUTTON_KEY)) {
                int intExtra2 = intent.getIntExtra(EventUtils.EXTRA_HOST_KEY, 0);
                byte byteExtra = intent.getByteExtra(EventUtils.EXTRA_HOST_STATUS_KEY, (byte) 0);
                Log.i(TDFordCan.TAG, "iKey ikeyState = " + intExtra2 + " | " + ((int) byteExtra));
                if (byteExtra == 1 || byteExtra == 2) {
                    if (SystemClock.elapsedRealtime() - TDFordCan.mCurTick > 200) {
                        long unused2 = TDFordCan.mCurTick = SystemClock.elapsedRealtime();
                    } else if (intExtra2 != 1) {
                        return;
                    }
                    if (intExtra2 == 2) {
                        TDFordCan.this.iHostBtnKey = 104;
                    } else if (intExtra2 == 3) {
                        TDFordCan.this.iHostBtnKey = 105;
                    } else if (intExtra2 == 4) {
                        TDFordCan.this.iHostBtnKey = 106;
                    } else if (intExtra2 == 1) {
                        if (byteExtra == 2) {
                            TDFordCan.this.bPower = true;
                            TDFordCan.this.iHostBtnKey = 96;
                        } else {
                            TDFordCan.this.bPower = false;
                            TDFordCan.this.iHostBtnKey = 0;
                        }
                        if (TDFordCan.this.bPowerWakeUp) {
                            TDFordCan.this.bPowerWakeUp = false;
                            TDFordCan.this.iHostBtnKey = 96;
                        }
                    }
                    if (byteExtra != 1) {
                        if (byteExtra == 2 && TDFordCan.this.bPower && TDFordCan.this.iHostBtnKey == 96) {
                            TDFordCan tDFordCan6 = TDFordCan.this;
                            tDFordCan6.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, tDFordCan6.iHostBtnKey);
                            return;
                        }
                        return;
                    }
                    TDFordCan tDFordCan7 = TDFordCan.this;
                    tDFordCan7.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, tDFordCan7.iHostBtnKey);
                }
            }
        }
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {-64, 8, 0, 0, 0, 0, 0, 0, 0, 0};
        if (iMode == 1) {
            sendMuteTime(30);
            bArr[2] = 1;
            SendCmdLstToCanbus(bArr);
        } else if (iMode != 17) {
            if (iMode == 6) {
                sendMuteTime(30);
                bArr[2] = 5;
                SendCmdLstToCanbus(bArr);
            } else if (iMode == 7) {
                sendMuteTime(30);
                bArr[2] = 11;
                SendCmdLstToCanbus(bArr);
            } else {
                bArr[2] = 12;
                SendCmdLstToCanbus(bArr);
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FordCanbus.TDFordCan.3
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    TDFordCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.TDFordCan.3.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                TDFordCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            TDFordCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(TDFordCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 38) {
                                OnHandleCanTimeSetStateCmd(bydata);
                                return;
                            }
                            if (b == 39) {
                                OnHandleCanSetLanguageCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 98) {
                                OnHandleCanCarRadioInfoCmd(bydata);
                                return;
                            }
                            if (b == 102) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 121) {
                                OnHandleCanAutoParkingassistSysStatus(bydata);
                                return;
                            }
                            if (b == 123) {
                                OnHandleCanVideoSwitchCmd(bydata);
                                return;
                            }
                            if (b != 124) {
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
                                            case 104:
                                                OnHandleCanCarEngineSpeedCmd(bydata);
                                                break;
                                            case 105:
                                                OnHandleLampSetInfoCmd(bydata);
                                                break;
                                            case 106:
                                                OnHandleCanCarSpeedInfoCmd(bydata);
                                                break;
                                            case 107:
                                                OnHandleCanRearAirInfoCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanOriginalCarVolInfoCmd(bydata);
                        }

                        public void OnHandleCanCarRadioInfoCmd(byte[] bydata) {
                            Log.i(TDFordCan.TAG, "OnHandleCanCarRadioInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent(EventUtils.ACTION_CAR_RADIO_INFO_EDGE_TD);
                            intent.putExtra(EventUtils.ACTION_CAR_RADIO_INFO_EDGE_TD_DATA, bydata);
                            TDFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTimeSetStateCmd(byte[] bydata) {
                            if (bydata.length < 10) {
                                return;
                            }
                            if ((bydata[9] & 255) == 2) {
                                if (DateFormat.is24HourFormat(TDFordCan.this.mContext)) {
                                    return;
                                }
                                Settings.System.putString(TDFordCan.this.mContext.getContentResolver(), "time_12_24", "24");
                                TDFordCan.this.mContext.sendBroadcastAsUser(new Intent("android.intent.action.TIME_TICK"), UserHandle.ALL);
                                return;
                            }
                            if (DateFormat.is24HourFormat(TDFordCan.this.mContext)) {
                                Settings.System.putString(TDFordCan.this.mContext.getContentResolver(), "time_12_24", "12");
                                TDFordCan.this.mContext.sendBroadcastAsUser(new Intent("android.intent.action.TIME_TICK"), UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanOriginalCarVolInfoCmd(byte[] bydata) {
                            Log.i(TDFordCan.TAG, "OnHandleCanOriginalCarVolInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (TDFordCan.this.mCarType == 6 && (TDFordCan.this.mCarYear == 0 || TDFordCan.this.mCarYear == 2 || TDFordCan.this.mCarYear == 3)) {
                                return;
                            }
                            if ((TDFordCan.this.mCarType == 5 && (TDFordCan.this.mCarYear == 0 || TDFordCan.this.mCarYear == 2)) || TDFordCan.this.mCarType == 202 || TDFordCan.this.mCarType == 201 || TDFordCan.this.mCarType == 200) {
                                return;
                            }
                            if (TDFordCan.this.mCarType == 161 && (TDFordCan.this.mCarYear == 1 || TDFordCan.this.mCarYear == 3)) {
                                return;
                            }
                            if ((TDFordCan.this.mCarType == 162 && TDFordCan.this.mCarYear == 5) || TDFordCan.this.mCarType == 228 || TDFordCan.this.mCarType == 1 || TDFordCan.this.mCarType == 2 || TDFordCan.this.mCarType == 4 || TDFordCan.this.mCarType == 45 || TDFordCan.this.mCarType == 46 || TDFordCan.this.mCarType == 238 || TDFordCan.this.mCarType == 237) {
                                return;
                            }
                            int i = (bydata[3] >> 6) & 3;
                            int i2 = bydata[3] & 63;
                            int i3 = bydata[4] & 255;
                            if (i == 1) {
                                i3 = 0;
                            }
                            Intent intent = new Intent(EventUtils.CAR_MAIN_VOL_EVT);
                            intent.putExtra(EventUtils.CAR_MAIN_VOL_EVT_TRA, i3);
                            intent.putExtra(EventUtils.CAR_MAIN_VOL_MAX_EVT_TRA, i2);
                            TDFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVideoSwitchCmd(byte[] bydata) {
                            Log.i(TDFordCan.TAG, "OnHandleCanVideoSwitchCmd: " + EventUtils.bytesToHexString(bydata));
                            if (TDFordCan.this.mCarType == 6 && (TDFordCan.this.mCarYear == 0 || TDFordCan.this.mCarYear == 2 || TDFordCan.this.mCarYear == 3)) {
                                return;
                            }
                            if ((TDFordCan.this.mCarType == 5 && (TDFordCan.this.mCarYear == 0 || TDFordCan.this.mCarYear == 2)) || TDFordCan.this.mCarType == 202 || TDFordCan.this.mCarType == 201 || TDFordCan.this.mCarType == 200) {
                                return;
                            }
                            if (TDFordCan.this.mCarType == 161 && (TDFordCan.this.mCarYear == 1 || TDFordCan.this.mCarYear == 3)) {
                                return;
                            }
                            if ((TDFordCan.this.mCarType == 162 && TDFordCan.this.mCarYear == 5) || TDFordCan.this.mCarType == 228 || TDFordCan.this.mCarType == 1 || TDFordCan.this.mCarType == 2 || TDFordCan.this.mCarType == 4 || TDFordCan.this.mCarType == 45 || TDFordCan.this.mCarType == 46 || TDFordCan.this.mCarType == 238 || TDFordCan.this.mCarType == 237) {
                                return;
                            }
                            try {
                                if (TDFordCan.mApp.getEvtService().IsBackCarConneted()) {
                                    return;
                                }
                                if ((bydata[3] & 255) == 1) {
                                    if (!TDFordCan.this.autoSwitch && !TDFordCan.this.bModeSwitch) {
                                        TDFordCan.this.mHandler.removeMessages(TDFordCan.WHAT_CAN_SWITCH_PACKAGE_INFO_EVT);
                                        TDFordCan.this.autoSwitch = true;
                                        TDFordCan.this.sendMuteTime(30);
                                        try {
                                            TDFordCan.this.lastMode = TDFordCan.mApp.getEvtService().getValidMode();
                                        } catch (RemoteException e) {
                                            e.printStackTrace();
                                        }
                                        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) TDFordCan.this.mContext.getSystemService("activity")).getRunningTasks(1);
                                        if (runningTasks != null && runningTasks.size() > 0) {
                                            ComponentName componentName = runningTasks.get(0).topActivity;
                                            TDFordCan.this.mTopPackageName = componentName.getPackageName();
                                            TDFordCan.this.mTopClassName = componentName.getClassName();
                                        }
                                        Log.i(TDFordCan.TAG, "mTopPackageName = " + TDFordCan.this.mTopPackageName);
                                        Log.i(TDFordCan.TAG, "mTopClassName = " + TDFordCan.this.mTopClassName);
                                    }
                                    TDFordCan.this.bModeSwitch = false;
                                    EventUtils.startActivityIfNotRuning(TDFordCan.mApp, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                                    return;
                                }
                                if ((bydata[3] & 255) == 0) {
                                    Log.i(TDFordCan.TAG, "OnHandleCanVideoSwitchCmd: lastMode     " + TDFordCan.this.lastMode);
                                    if (TDFordCan.this.autoSwitch) {
                                        if (TDFordCan.this.lastMode != EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue()) {
                                            Intent intent = new Intent(EventUtils.ACTION_CHANGE_MODE_EVENT);
                                            intent.putExtra(EventUtils.ACTION_MODE_DATA, TDFordCan.this.lastMode);
                                            TDFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                        }
                                        TDFordCan.this.mHandler.removeMessages(TDFordCan.WHAT_CAN_SWITCH_PACKAGE_INFO_EVT);
                                        TDFordCan.this.mHandler.sendEmptyMessageDelayed(TDFordCan.WHAT_CAN_SWITCH_PACKAGE_INFO_EVT, 1200L);
                                    }
                                    TDFordCan.this.autoSwitch = false;
                                }
                            } catch (RemoteException e2) {
                                e2.printStackTrace();
                            }
                        }

                        public void OnHandleCanSetLanguageCmd(byte[] bydata) {
                            Log.i(TDFordCan.TAG, "OnHandleCanSetLanguageCmd: " + EventUtils.bytesToHexString(bydata));
                            TDFordCan.m_stBasicInfo.iLanguage = bydata[3] & 255;
                            TDFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            byte b = bydata[3];
                        }

                        public void OnHandleCanRearAirInfoCmd(byte[] bydata) {
                            Log.i(TDFordCan.TAG, "OnHandleCanRearAirInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length >= 7 && TDFordCan.this.mAirSupplierID != 22) {
                                TDFordCan.this.mCarAirState.bLeftSeatHotLevel = bydata[3] & 3;
                                TDFordCan.this.mCarAirState.bRightSeatHotLevel = (bydata[3] >> 2) & 3;
                                TDFordCan.this.mCarAirState.byLeftColdLevel = (bydata[3] >> 4) & 3;
                                TDFordCan.this.mCarAirState.byRightColdLevel = (bydata[3] >> 6) & 3;
                                TDFordCan.this.mCarAirState.bFrontHotOn = (bydata[4] & 1) > 0;
                                TDFordCan.this.mCarAirState.bRearRearLock = (bydata[5] & 128) > 0;
                                TDFordCan.this.mCarAirState.bRearAirOn = (bydata[5] & 64) > 0;
                                TDFordCan.this.mCarAirState.byRearFunStrength = bydata[5] & 15;
                                TDFordCan.this.mCarAirState.bRearTempState = 3 & (bydata[6] >> 6);
                                TDFordCan.this.mCarAirState.bRearTempLevel = bydata[6] & 63;
                                boolean z = false;
                                for (int i = 0; i < 7; i++) {
                                    if (bydata[i] != TDFordCan.mAirDataoldRear[i]) {
                                        z = true;
                                    }
                                    TDFordCan.mAirDataoldRear[i] = bydata[i];
                                }
                                if (z) {
                                    TDFordCan.this.mHandler.sendEmptyMessage(TDFordCan.WHAT_REAR_AIR_DATA);
                                    Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                    intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TDFordCan.this.mCarAirState);
                                    TDFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            TDFordCan tDFordCan = TDFordCan.this;
                            stBasicInfo stbasicinfo = TDFordCan.m_stBasicInfo;
                            int i = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                            stbasicinfo.iSpeedVal = i;
                            tDFordCan.iCarSpeed = i;
                            byte[] bArr = {(byte) TDFordCan.this.iCarSpeed, TDFordCan.this.byEngineSpeedH, TDFordCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TDFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            TDFordCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            TDFordCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) TDFordCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TDFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanAutoParkingassistSysStatus(byte[] lpCmdData) {
                            Log.i(TDFordCan.TAG, "OnHandleCanAutoParkingassistSysStatus: " + EventUtils.bytesToHexString(lpCmdData));
                            try {
                                TDFordCan.mApp.getEvtService().getValidMode();
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            if (lpCmdData[3] == 1) {
                                if (TDFordCan.this.bCarCallAutoSwitch) {
                                    return;
                                }
                                TDFordCan.this.bCarCallAutoSwitch = true;
                                try {
                                    TDFordCan.this.lastMode = TDFordCan.mApp.getEvtService().getValidMode();
                                } catch (RemoteException e2) {
                                    e2.printStackTrace();
                                }
                                List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) TDFordCan.this.mContext.getSystemService("activity")).getRunningTasks(1);
                                if (runningTasks != null && runningTasks.size() > 0) {
                                    ComponentName componentName = runningTasks.get(0).topActivity;
                                    TDFordCan.this.mTopPackageName = componentName.getPackageName();
                                    TDFordCan.this.mTopClassName = componentName.getClassName();
                                }
                                Log.i(TDFordCan.TAG, "lastMode = " + TDFordCan.this.lastMode);
                                Log.i(TDFordCan.TAG, "mTopPackageName = " + TDFordCan.this.mTopPackageName + ",mTopClassName = " + TDFordCan.this.mTopClassName);
                                return;
                            }
                            TDFordCan.this.bCarCallAutoSwitch = false;
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            if (TDFordCan.mApp == null || TDFordCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                TDFordCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                int unused = TDFordCan.iCAN_RECE_BUTTON_FLAG = 0;
                                int unused2 = TDFordCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    int unused3 = TDFordCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(TDFordCan.TAG, "iCanCar_button == " + TDFordCan.iCanCar_button);
                                    int unused4 = TDFordCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                int unused5 = TDFordCan.receive_can_key_time = 0;
                                if (TDFordCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    int unused6 = TDFordCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (TDFordCan.iCanCar_button <= 255) {
                                        if (TDFordCan.iCanCar_button == 1) {
                                            int unused7 = TDFordCan.g_byKeyVal = 18;
                                        } else if (TDFordCan.iCanCar_button == 2) {
                                            int unused8 = TDFordCan.g_byKeyVal = 19;
                                        } else if (TDFordCan.iCanCar_button == 3) {
                                            try {
                                                if (TDFordCan.mApp.getEvtService().GetBTStatus() > 3) {
                                                    int unused9 = TDFordCan.g_byKeyVal = 22;
                                                } else {
                                                    int unused10 = TDFordCan.g_byKeyVal = 2;
                                                }
                                            } catch (RemoteException e) {
                                                e.printStackTrace();
                                            }
                                        } else if (TDFordCan.iCanCar_button == 4) {
                                            try {
                                                if (TDFordCan.mApp.getEvtService().GetBTStatus() > 3) {
                                                    int unused11 = TDFordCan.g_byKeyVal = 23;
                                                } else {
                                                    int unused12 = TDFordCan.g_byKeyVal = 3;
                                                }
                                            } catch (Exception e2) {
                                                e2.printStackTrace();
                                            }
                                        } else if (TDFordCan.iCanCar_button == 5) {
                                            int unused13 = TDFordCan.g_byKeyVal = 23;
                                        } else if (TDFordCan.iCanCar_button == 7) {
                                            int unused14 = TDFordCan.g_byKeyVal = 16;
                                        } else if (TDFordCan.iCanCar_button == 14) {
                                            int unused15 = TDFordCan.g_byKeyVal = 3;
                                        } else if (TDFordCan.iCanCar_button == 15) {
                                            int unused16 = TDFordCan.g_byKeyVal = 2;
                                        } else if (TDFordCan.iCanCar_button == 16) {
                                            int unused17 = TDFordCan.g_byKeyVal = 3;
                                        } else if (TDFordCan.iCanCar_button == 17) {
                                            int unused18 = TDFordCan.g_byKeyVal = 2;
                                        } else if (TDFordCan.iCanCar_button == 18) {
                                            int unused19 = TDFordCan.g_byKeyVal = 6;
                                        } else if (TDFordCan.iCanCar_button == 24) {
                                            int unused20 = TDFordCan.g_byKeyVal = 116;
                                        } else if (TDFordCan.iCanCar_button == 90) {
                                            int unused21 = TDFordCan.g_byKeyVal = 17;
                                        } else if (TDFordCan.iCanCar_button == 96) {
                                            int unused22 = TDFordCan.g_byKeyVal = 0;
                                            if (TDFordCan.this.mAirSupplierID == 22 && (TDFordCan.this.mCarType == 3 || TDFordCan.this.mCarType == 4)) {
                                                if (!TDFordCan.this.mCarAirState.bFunDirectLevel) {
                                                    if (TDFordCan.this.mCarAirState.bFunDirectFoot) {
                                                        TDFordCan.this.sendVWAirKey(3);
                                                    } else {
                                                        TDFordCan.this.sendVWAirKey(29);
                                                    }
                                                } else {
                                                    TDFordCan.this.sendVWAirKey(31);
                                                }
                                            }
                                        } else if (TDFordCan.iCanCar_button == 97) {
                                            int unused23 = TDFordCan.g_byKeyVal = 0;
                                            if (TDFordCan.this.mAirSupplierID == 22 && (TDFordCan.this.mCarType == 3 || TDFordCan.this.mCarType == 4)) {
                                                TDFordCan.this.sendVWAirKey(16);
                                            }
                                        } else if (TDFordCan.iCanCar_button == 98) {
                                            int unused24 = TDFordCan.g_byKeyVal = 0;
                                            if (TDFordCan.this.mAirSupplierID == 22 && (TDFordCan.this.mCarType == 3 || TDFordCan.this.mCarType == 4)) {
                                                TDFordCan.this.sendVWAirKey(35);
                                            }
                                        } else if (TDFordCan.iCanCar_button == 99) {
                                            int unused25 = TDFordCan.g_byKeyVal = 0;
                                            if (TDFordCan.this.mAirSupplierID == 22 && (TDFordCan.this.mCarType == 3 || TDFordCan.this.mCarType == 4)) {
                                                TDFordCan.this.sendVWAirKey(1);
                                            }
                                        } else if (TDFordCan.iCanCar_button == 100) {
                                            int unused26 = TDFordCan.g_byKeyVal = 0;
                                            if (TDFordCan.this.mAirSupplierID == 22 && (TDFordCan.this.mCarType == 3 || TDFordCan.this.mCarType == 4)) {
                                                TDFordCan.this.sendVWAirKey(38);
                                            }
                                        } else if (TDFordCan.iCanCar_button == 101) {
                                            int unused27 = TDFordCan.g_byKeyVal = 0;
                                            if (TDFordCan.this.mAirSupplierID == 22 && (TDFordCan.this.mCarType == 3 || TDFordCan.this.mCarType == 4)) {
                                                TDFordCan.this.sendVWAirKey(4);
                                            }
                                        } else if (TDFordCan.iCanCar_button == 102) {
                                            int unused28 = TDFordCan.g_byKeyVal = 0;
                                            if (TDFordCan.this.mAirSupplierID == 22 && (TDFordCan.this.mCarType == 3 || TDFordCan.this.mCarType == 4)) {
                                                TDFordCan.this.sendVWAirKey(20);
                                            }
                                        } else if (TDFordCan.iCanCar_button == 103) {
                                            int unused29 = TDFordCan.g_byKeyVal = 0;
                                            if (TDFordCan.this.mAirSupplierID == 22 && (TDFordCan.this.mCarType == 3 || TDFordCan.this.mCarType == 4)) {
                                                TDFordCan.this.sendVWAirKey(21);
                                            }
                                        } else if (TDFordCan.iCanCar_button == 104) {
                                            int unused30 = TDFordCan.g_byKeyVal = 0;
                                            if (TDFordCan.this.mAirSupplierID == 22 && (TDFordCan.this.mCarType == 3 || TDFordCan.this.mCarType == 4)) {
                                                TDFordCan.this.sendVWAirKey(9);
                                            }
                                        } else if (TDFordCan.iCanCar_button == 105) {
                                            int unused31 = TDFordCan.g_byKeyVal = 0;
                                            if (TDFordCan.this.mAirSupplierID == 22 && (TDFordCan.this.mCarType == 3 || TDFordCan.this.mCarType == 4)) {
                                                TDFordCan.this.sendVWAirKey(10);
                                            }
                                        } else if (TDFordCan.iCanCar_button == 106) {
                                            int unused32 = TDFordCan.g_byKeyVal = 0;
                                            if (TDFordCan.this.mAirSupplierID == 22 && (TDFordCan.this.mCarType == 3 || TDFordCan.this.mCarType == 4)) {
                                                TDFordCan.this.sendVWAirKey(11);
                                            }
                                        } else if (TDFordCan.iCanCar_button == 107) {
                                            int unused33 = TDFordCan.g_byKeyVal = 0;
                                            if (TDFordCan.this.mAirSupplierID == 22 && (TDFordCan.this.mCarType == 3 || TDFordCan.this.mCarType == 4)) {
                                                TDFordCan.this.sendVWAirKey(12);
                                            }
                                        } else if (TDFordCan.iCanCar_button == 112) {
                                            int unused34 = TDFordCan.g_byKeyVal = 2;
                                        } else if (TDFordCan.iCanCar_button == 113) {
                                            int unused35 = TDFordCan.g_byKeyVal = 3;
                                        } else if (TDFordCan.iCanCar_button == 114) {
                                            int unused36 = TDFordCan.g_byKeyVal = 22;
                                        } else if (TDFordCan.iCanCar_button == 115) {
                                            int unused37 = TDFordCan.g_byKeyVal = 23;
                                        } else if (TDFordCan.iCanCar_button == 116) {
                                            int unused38 = TDFordCan.g_byKeyVal = 9;
                                        }
                                        int unused39 = TDFordCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                TDFordCan.access$4508();
                                if (TDFordCan.iCanCar_button == 1) {
                                    int unused40 = TDFordCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused41 = TDFordCan.g_byKeyVal = 18;
                                } else if (TDFordCan.iCanCar_button == 2) {
                                    int unused42 = TDFordCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    int unused43 = TDFordCan.g_byKeyVal = 19;
                                } else {
                                    int unused44 = TDFordCan.g_byKeyVal = 0;
                                }
                            }
                            if (TDFordCan.iCAN_RECE_BUTTON_FLAG != 0 || TDFordCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(TDFordCan.TAG, "Can key Num == " + TDFordCan.g_byKeyVal);
                            if (TDFordCan.mApp != null) {
                                TDFordCan.sendBroadcastCanKeyExtra(TDFordCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", TDFordCan.g_byKeyVal);
                            }
                            int unused45 = TDFordCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            TDFordCan.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                TDFordCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                TDFordCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TDFordCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                TDFordCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TDFordCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                TDFordCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                TDFordCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                TDFordCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TDFordCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                TDFordCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (TDFordCan.m_stBasicInfo.bDoorFLeftOn) {
                                TDFordCan.mbyDoorData = (byte) (TDFordCan.BIT_ON(TDFordCan.mbyDoorData, 7) & 255);
                            } else {
                                TDFordCan.mbyDoorData = (byte) (TDFordCan.BIT_OFF(TDFordCan.mbyDoorData, 7) & 255);
                            }
                            if (TDFordCan.m_stBasicInfo.bDoorFRightOn) {
                                TDFordCan.mbyDoorData = (byte) (TDFordCan.BIT_ON(TDFordCan.mbyDoorData, 6) & 255);
                            } else {
                                TDFordCan.mbyDoorData = (byte) (TDFordCan.BIT_OFF(TDFordCan.mbyDoorData, 6) & 255);
                            }
                            if (TDFordCan.m_stBasicInfo.bDoorRLeftOn) {
                                TDFordCan.mbyDoorData = (byte) (TDFordCan.BIT_ON(TDFordCan.mbyDoorData, 5) & 255);
                            } else {
                                TDFordCan.mbyDoorData = (byte) (TDFordCan.BIT_OFF(TDFordCan.mbyDoorData, 5) & 255);
                            }
                            if (TDFordCan.m_stBasicInfo.bDoorRRightOn) {
                                TDFordCan.mbyDoorData = (byte) (TDFordCan.BIT_ON(TDFordCan.mbyDoorData, 4) & 255);
                            } else {
                                TDFordCan.mbyDoorData = (byte) (TDFordCan.BIT_OFF(TDFordCan.mbyDoorData, 4) & 255);
                            }
                            if (TDFordCan.m_stBasicInfo.bBCMCoverOn) {
                                TDFordCan.mbyDoorData = (byte) (TDFordCan.BIT_ON(TDFordCan.mbyDoorData, 3) & 255);
                            } else {
                                TDFordCan.mbyDoorData = (byte) (TDFordCan.BIT_OFF(TDFordCan.mbyDoorData, 3) & 255);
                            }
                            Log.i(TDFordCan.TAG, "mbyDoorData: " + ((int) TDFordCan.mbyDoorData));
                            if (TDFordCan.mbyDoorDataOld != TDFordCan.mbyDoorData) {
                                TDFordCan.mbyDoorDataOld = TDFordCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, TDFordCan.mbyDoorData);
                                TDFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if ((bydata[4] & 2) == 0) {
                                TDFordCan.this.bCarCallAutoSwitch = false;
                            }
                            if (bydata.length > 5) {
                                if ((bydata[5] & 128) > 0) {
                                    TDFordCan.m_stBasicInfo.bMileUnit = true;
                                } else {
                                    TDFordCan.m_stBasicInfo.bMileUnit = false;
                                }
                                TDFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(TDFordCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            int unused = TDFordCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = TDFordCan.m_iWheelTrackData & 32767;
                            if ((TDFordCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = (SupportMenu.USER_MASK - TDFordCan.m_iWheelTrackData) / 125;
                            } else {
                                iBIT_ON = TDFordCan.BIT_ON(i / 125, 7);
                            }
                            if (TDFordCan.mApp != null) {
                                TDFordCan.sendBroadcastCanDataExtra(TDFordCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(TDFordCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = 3;
                            while (true) {
                                char c = 6;
                                if (i >= 7) {
                                    break;
                                }
                                if (bydata[i] > 1 && bydata[i] < 8) {
                                    c = 2;
                                } else if (bydata[i] > 7 && bydata[i] < 14) {
                                    c = 3;
                                } else if (bydata[i] > 13 && bydata[i] < 20) {
                                    c = 4;
                                } else if (bydata[i] > 19 && bydata[i] < 26) {
                                    c = 5;
                                } else if (bydata[i] <= 25 || bydata[i] > 31) {
                                    c = bydata[i] == 1 ? (char) 1 : (char) 0;
                                }
                                TDFordCan.m_stBackRadarInfo[i - 3] = (byte) TDFordCan.this.iRadarArray3[c];
                                i++;
                            }
                            byte[] bArr = {1, TDFordCan.m_stHeadRadarInfo[0], TDFordCan.m_stHeadRadarInfo[1], TDFordCan.m_stHeadRadarInfo[2], TDFordCan.m_stHeadRadarInfo[3], TDFordCan.m_stBackRadarInfo[0], TDFordCan.m_stBackRadarInfo[1], TDFordCan.m_stBackRadarInfo[2], TDFordCan.m_stBackRadarInfo[3]};
                            if (TDFordCan.mApp == null || TDFordCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (TDFordCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(TDFordCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(TDFordCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = 3;
                            while (true) {
                                char c = 6;
                                if (i >= 7) {
                                    break;
                                }
                                if (bydata[i] > 1 && bydata[i] < 8) {
                                    c = 2;
                                } else if (bydata[i] > 7 && bydata[i] < 14) {
                                    c = 3;
                                } else if (bydata[i] > 13 && bydata[i] < 20) {
                                    c = 4;
                                } else if (bydata[i] > 19 && bydata[i] < 26) {
                                    c = 5;
                                } else if (bydata[i] <= 25 || bydata[i] > 31) {
                                    c = bydata[i] == 1 ? (char) 1 : (char) 0;
                                }
                                TDFordCan.m_stHeadRadarInfo[i - 3] = (byte) TDFordCan.this.iRadarArray3[c];
                                i++;
                            }
                            byte[] bArr = {1, TDFordCan.m_stHeadRadarInfo[0], TDFordCan.m_stHeadRadarInfo[1], TDFordCan.m_stHeadRadarInfo[2], TDFordCan.m_stHeadRadarInfo[3], TDFordCan.m_stBackRadarInfo[0], TDFordCan.m_stBackRadarInfo[1], TDFordCan.m_stBackRadarInfo[2], TDFordCan.m_stBackRadarInfo[3]};
                            if (TDFordCan.mApp == null || TDFordCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (TDFordCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(TDFordCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String str;
                            Log.i(TDFordCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (TDFordCan.this.mAirSupplierID == 22) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                TDFordCan.this.mCarAirState.bAirOn = true;
                            } else {
                                TDFordCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TDFordCan.this.mCarAirState.bAcOn = true;
                            } else {
                                TDFordCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TDFordCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                TDFordCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                TDFordCan.this.mCarAirState.bRearOn = true;
                            } else {
                                TDFordCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TDFordCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                TDFordCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                TDFordCan.this.mCarAirState.bDualOn = true;
                            } else {
                                TDFordCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                TDFordCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                TDFordCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                TDFordCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                TDFordCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                TDFordCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                TDFordCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                TDFordCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                TDFordCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            TDFordCan.this.mCarAirState.byFunStrength = bydata[4] & 7;
                            TDFordCan.this.mCarAirState.m_byTempUnit = (bydata[7] >> 6) & 1;
                            switchAirTemp(bydata[5] & 255, bydata[6] & 255, 0, 0);
                            if ((bydata[7] & 16) > 0) {
                                TDFordCan.this.mCarAirState.bFanAuto = true;
                            } else {
                                TDFordCan.this.mCarAirState.bFanAuto = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                TDFordCan.this.mCarAirState.bFanDirection = true;
                            } else {
                                TDFordCan.this.mCarAirState.bFanDirection = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                TDFordCan.this.mCarAirState.bAcMax = true;
                            } else {
                                TDFordCan.this.mCarAirState.bAcMax = false;
                            }
                            if (TDFordCan.this.mCarType == 200) {
                                TDFordCan.this.mCarAirState.bSmallAutoHide = true;
                                TDFordCan.this.mCarAirState.bDualHide = true;
                            } else if (TDFordCan.this.mCarType == 237) {
                                TDFordCan.this.mCarAirState.bSmallAutoHide = true;
                            }
                            int i = bydata[8] & 255;
                            if ((bydata[8] & 128) > 0) {
                                str = (i + InputDeviceCompat.SOURCE_ANY) + "℃";
                            } else {
                                str = i + "℃";
                            }
                            String strLoadTempText = TDFordCan.this.mCarAirState.m_byTempUnit == 1 ? EventUtils.LoadTempText(TDFordCan.mApp, str, false) : EventUtils.LoadTempText(TDFordCan.mApp, str, TDFordCan.this.mbTmpUnitC);
                            if (!TDFordCan.this.sOutsideTempOld.equals(strLoadTempText)) {
                                TDFordCan.this.sOutsideTempOld = strLoadTempText;
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                TDFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            boolean z = false;
                            for (int i2 = 0; i2 < 9; i2++) {
                                if (bydata[i2] != TDFordCan.mAirDataold[i2]) {
                                    z = true;
                                }
                                TDFordCan.mAirDataold[i2] = bydata[i2];
                            }
                            Log.i(TDFordCan.TAG, "bFirstRecAir = " + TDFordCan.bFirstRecAir);
                            if (z || TDFordCan.bFirstRecAir) {
                                boolean unused = TDFordCan.bFirstRecAir = false;
                                TDFordCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TDFordCan.this.mCarAirState);
                                TDFordCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:16:0x0080  */
                        /* JADX WARN: Code duplicated, block: B:41:0x0136  */
                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String string;
                            String string2;
                            if (TDFordCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (leftTemp == 0) {
                                    string = TDFordCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (leftTemp == 127) {
                                    string = TDFordCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (leftTemp <= 30 || leftTemp >= 63) {
                                    string = "";
                                } else {
                                    string = (((double) leftTemp) * 0.5d) + "°C";
                                }
                            } else if (leftTemp == 119) {
                                string = TDFordCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 171) {
                                string = TDFordCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (leftTemp <= 119 || leftTemp >= 174) {
                                string = "";
                            } else {
                                string = (((double) (leftTemp & 255)) * 0.5d) + "℉";
                            }
                            if (!TDFordCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            if (!TDFordCan.this.tempEndWithF(string)) {
                                string = EventUtils.LoadTempText(TDFordCan.this.mContext, string, TDFordCan.this.mbTmpUnitC);
                            }
                            TDFordCan.this.mCarAirState.m_byLeftTemp = string;
                            if (TDFordCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (rightTemp == 0) {
                                    string2 = TDFordCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (rightTemp == 127) {
                                    string2 = TDFordCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (rightTemp <= 30 || rightTemp >= 63) {
                                    string2 = "";
                                } else {
                                    string2 = (((double) rightTemp) * 0.5d) + "°C";
                                }
                            } else if (rightTemp == 119) {
                                string2 = TDFordCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 171) {
                                string2 = TDFordCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (rightTemp <= 119 || rightTemp >= 174) {
                                string2 = "";
                            } else {
                                string2 = (((double) (rightTemp & 255)) * 0.5d) + "℉";
                            }
                            if (!TDFordCan.this.mCarAirState.bAirOn) {
                                string2 = "";
                            }
                            if (!TDFordCan.this.tempEndWithF(string2)) {
                                string2 = EventUtils.LoadTempText(TDFordCan.this.mContext, string2, TDFordCan.this.mbTmpUnitC);
                            }
                            TDFordCan.this.mCarAirState.m_byRighTemp = string2;
                        }

                        public void OnHandleLampSetInfoCmd(byte[] bydata) {
                            Log.i(TDFordCan.TAG, "OnHandleCanCarSetInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 5) {
                                return;
                            }
                            TDFordCan.m_stBasicInfo.iAMbientLight = bydata[3] & 255;
                            TDFordCan.m_stBasicInfo.iLamp = bydata[4] & 127;
                            TDFordCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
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
            Log.e(TAG, "sendCanbusData：" + EventUtils.bytesToHexString(bArr2));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {38, 7, 0, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        bArr[2] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        bArr[5] = (byte) calendar.get(11);
        bArr[6] = (byte) calendar.get(12);
        bArr[7] = (byte) calendar.get(13);
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[8] = 2;
        } else {
            bArr[8] = 1;
        }
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public static stBasicInfo GetstBasicInfo() {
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
        Log.i(TAG, "setAirFanLevel: ");
        if (horizonSeekBar == null) {
            return;
        }
        if (level < 0) {
            level = 0;
        }
        if (level > 8) {
            level = 8;
        }
        if (this.mCarType == 161 && this.mCarYear == 0) {
            horizonSeekBar.setMax(4);
        }
        horizonSeekBar.setProgress(level);
        if (level >= 8 || this.mCarAirState.bSmallAutoOn || this.mCarAirState.bFanAuto) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
    }

    public boolean tempEndWithF(String strTemp) {
        return !TextUtils.isEmpty(strTemp) && (strTemp.endsWith("F") || strTemp.endsWith("f") || strTemp.endsWith("Ｆ") || strTemp.endsWith("ｆ") || strTemp.endsWith("℉"));
    }

    public void OnRefreshCanAirInfo() {
        boolean z;
        Log.i(TAG, "OnRefreshCanAirInfo" + this.mCarAirState.m_byLeftTemp);
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvFanAuto);
        if (textView != null) {
            if (this.mCarAirState.bFanDirection || this.mCarAirState.bSmallAutoOn) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }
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
        setAirBtnColor(R.id.btnFWndWiperHeat, this.mCarAirState.bFrontHotOn);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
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
        if (this.mCarAirState.bFanAuto) {
            setAirFanLevel(0);
        }
    }

    public void refreshRearAirInfo() {
        String string;
        setAirBtnColor(R.id.btnRearRearLock, this.mCarAirState.bRearRearLock);
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvRearLeftTemp);
        int i = this.mCarAirState.bRearTempState;
        if (i == 0) {
            string = this.mContext.getString(R.string.lbl_m);
        } else if (i == 1) {
            string = this.mContext.getString(R.string.lbl_cold) + " " + this.mCarAirState.bRearTempLevel;
        } else {
            string = i != 2 ? "" : this.mContext.getString(R.string.lbl_hot) + " " + this.mCarAirState.bRearTempLevel;
        }
        int i2 = this.mCarType;
        if ((i2 == 256 || i2 == 5 || i2 == 6 || i2 == 200 || i2 == 228 || i2 == 202 || i2 == 201 || i2 == 238 || i2 == 237) && !this.mCarAirState.bRearAirOn) {
            string = this.mContext.getString(R.string.lb_off);
        }
        if (textView != null) {
            textView.setText(string);
        }
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        setRearAirFanLevel(this.mCarAirState.byRearFunStrength);
        int i3 = this.mCarAirState.bLeftSeatHotLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.bLeftSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i3 != 0) {
            if ((i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) && textView2 != null) {
                textView2.setText("" + i3);
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        int i4 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i4 != 0) {
            if ((i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4) && textView3 != null) {
                textView3.setText("" + i4);
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        int i5 = this.mCarAirState.byLeftColdLevel;
        setAirBtnColor(R.id.btnLeftSeatCold, this.mCarAirState.byLeftColdLevel > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i5 != 0) {
            if ((i5 == 1 || i5 == 2 || i5 == 3 || i5 == 4) && textView4 != null) {
                textView4.setText("" + i5);
            }
        } else if (textView4 != null) {
            textView4.setText("");
        }
        int i6 = this.mCarAirState.byRightColdLevel;
        setAirBtnColor(R.id.btnRightSeatCold, this.mCarAirState.byRightColdLevel > 0);
        TextView textView5 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i6 == 0) {
            if (textView5 != null) {
                textView5.setText("");
            }
        } else if ((i6 == 1 || i6 == 2 || i6 == 3 || i6 == 4) && textView5 != null) {
            textView5.setText("" + i6);
        }
    }

    private void setRearAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbRearAirLevel);
        Log.i(TAG, "setRearLeftAirFanLevel: ");
        if (horizonSeekBar == null) {
            return;
        }
        if (level < 0) {
            level = 0;
        }
        if (level > 8) {
            level = 8;
        }
        if (level == 8) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshFordAirInfor(byte[] bydata) {
        String string;
        String string2;
        Log.i(TAG, "refreshFordAirInfor: " + EventUtils.bytesToHexString(bydata));
        int i = bydata[0] & 255;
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
        this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(this.mContext, string, this.mbTmpUnitC);
        int i3 = bydata[1] & 255;
        if (this.mCarType == 45) {
            i3 = bydata[0] & 255;
        }
        if (i3 == 0 || i3 == 255) {
            string2 = "";
        } else if (i3 == 16) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i3 == 80) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i4 = i3 * 5;
            string2 = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
        }
        this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(this.mContext, string2, this.mbTmpUnitC);
        int i5 = bydata[2] & 15;
        if (i5 >= 0 && i5 <= 7) {
            this.mCarAirState.byFunStrength = i5;
        }
        int i6 = this.mCarType;
        if (i6 != 162 || this.mCarYear != 0) {
            if (i6 == 161 && this.mCarYear == 0) {
                this.mCarAirState.byMaxFunStrengthStall = 4;
                this.mCarAirState.bSmallAutoHide = true;
                this.mCarAirState.bDualHide = true;
            } else if (i6 == 6 || i6 == 45) {
                this.mCarAirState.bDualHide = true;
            } else if (i6 == 228) {
                this.mCarAirState.bSmallAutoHide = true;
            }
        }
        if (i5 > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
        }
        switch (255 & ((bydata[2] & 240) >> 4)) {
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
        this.mCarAirState.bLeftSeatHotLevel = bydata[3] & 3;
        this.mCarAirState.bRightSeatHotLevel = (bydata[3] >> 4) & 3;
        this.mCarAirState.byLeftColdLevel = (bydata[3] >> 2) & 3;
        this.mCarAirState.byRightColdLevel = (bydata[3] >> 6) & 3;
        if ((bydata[4] & 1) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
        } else {
            this.mCarAirState.bSmallAutoOn = false;
        }
        if ((bydata[4] & 2) > 0) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = false;
        }
        if ((bydata[4] & 4) > 0) {
            this.mCarAirState.bDualOn = false;
        } else {
            this.mCarAirState.bDualOn = true;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bAcMax = true;
        } else {
            this.mCarAirState.bAcMax = false;
        }
        if ((bydata[4] & 128) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = false;
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = false;
        }
        int i7 = bydata[5] & 3;
        if (i7 == 1) {
            this.mCarAirState.bOutCircleOn = true;
        } else if (i7 != 2 && i7 == 3) {
            this.mCarAirState.bOutCircleOn = false;
        } else {
            this.mCarAirState.bOutCircleOn = false;
        }
        if ((bydata[5] & 8) > 0) {
            this.mCarAirState.bRearRearLock = true;
        } else {
            this.mCarAirState.bRearRearLock = false;
        }
        if ((bydata[5] & 32) > 0) {
            this.mCarAirState.bFrontHotOn = true;
        } else {
            this.mCarAirState.bFrontHotOn = false;
        }
        if (this.mCarType == 45) {
            if ((bydata[5] & 32) > 0) {
                iCAN_RECE_BUTTON_FLAG = 1;
                int i8 = receive_can_key_time + 1;
                receive_can_key_time = i8;
                g_byKeyVal = 16;
                if (i8 == 4) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                    g_byKeyVal = 17;
                }
                if (iCAN_RECE_BUTTON_FLAG == 0 && g_byKeyVal != 0) {
                    Log.i(TAG, "Yema Can key Num == " + g_byKeyVal);
                    if (mApp != null) {
                        sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                    }
                    g_byKeyVal = 0;
                }
            } else {
                receive_can_key_time = 0;
                if (iCAN_RECE_BUTTON_FLAG == 1) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                }
                if (iCAN_RECE_BUTTON_FLAG == 0 && g_byKeyVal != 0) {
                    Log.i(TAG, "Yema Can key Num release == " + g_byKeyVal);
                    if (mApp != null) {
                        sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                    }
                    g_byKeyVal = 0;
                }
            }
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshFordCytAirInfor() {
        boolean z;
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
            if ((i == 1 || i == 2 || i == 3) && textView != null) {
                textView.setText(i + "");
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 != 0) {
            if ((i2 == 1 || i2 == 2 || i2 == 3) && textView2 != null) {
                textView2.setText(i2 + "");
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
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        setAirBtnColor(R.id.btnFWndWiperHeat, this.mCarAirState.bFrontHotOn);
        ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(R.id.btnCarInnerLoop);
        if (imageButton2 != null) {
            if (this.mCarAirState.bAQSInCircle) {
                imageButton2.setImageLevel(2);
            } else {
                imageButton2.setImageLevel(this.mCarAirState.bOutCircleOn ? 1 : 0);
            }
        }
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnRearRearLock, this.mCarAirState.bRearRearLock);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshVWAirRearInfor(byte[] bydata) {
        boolean z;
        String string;
        if (bydata == null || bydata.length < 5) {
            return;
        }
        Log.i(TAG, "refreshVWAirRearInfor == " + EventUtils.bytesToHexString(bydata));
        int i = bydata[2] & 15;
        if (i >= 0 && i <= 7) {
            this.mCarAirState.byRearFunStrength = i;
        }
        if (i > 0) {
            this.mCarAirState.bRearAirOn = true;
            z = true;
        } else {
            this.mCarAirState.bRearAirOn = false;
            z = false;
        }
        int i2 = ((bydata[2] & 240) >> 4) & 255;
        if (i2 == 0) {
            this.mCarAirState.bRearFunDirectHead = false;
            this.mCarAirState.bRearFunDirectLevel = false;
            this.mCarAirState.bRearFunDirectFoot = false;
        } else if (i2 == 1) {
            this.mCarAirState.bRearFunDirectHead = false;
            this.mCarAirState.bRearFunDirectLevel = true;
            this.mCarAirState.bRearFunDirectFoot = false;
        } else if (i2 == 2) {
            this.mCarAirState.bRearFunDirectHead = false;
            this.mCarAirState.bRearFunDirectLevel = true;
            this.mCarAirState.bRearFunDirectFoot = true;
        } else if (i2 == 3) {
            this.mCarAirState.bRearFunDirectHead = false;
            this.mCarAirState.bRearFunDirectLevel = false;
            this.mCarAirState.bRearFunDirectFoot = true;
        }
        int i3 = bydata[0] & 255;
        if (!z || i3 < 16 || i3 == 255) {
            string = "";
        } else if (i3 == 16) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (i3 >= 80) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i4 = i3 * 5;
            string = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
        }
        this.mCarAirState.m_byRearLeftTemp = EventUtils.LoadTempTextF150_siyi(this.mContext, string, this.mbTmpUnitC);
        if ((bydata[4] & 1) > 0) {
            this.mCarAirState.bRearAutoOn = true;
        } else {
            this.mCarAirState.bRearAutoOn = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshVWAirRearInfor() {
        setRearAirFanLevel(this.mCarAirState.byRearFunStrength);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        setAirBtnColor(R.id.btnRearFWndDefrost, this.mCarAirState.bRearFunDirectHead);
        String str = this.mCarAirState.m_byRearLeftTemp;
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvRearLeftTemp);
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void SendReadyCmd() {
        SendCmdLstToCanbus(new byte[]{-58, 2, -95, EventUtils.CMD_SYS_RTC_TIME});
    }

    public void sendTouchPosTDFord(int x, int y, int touchState) {
        byte[] bArr = new byte[9];
        bArr[0] = 46;
        bArr[1] = -52;
        bArr[2] = 5;
        bArr[3] = (byte) touchState;
        bArr[4] = (byte) ((x >> 8) & 255);
        bArr[5] = (byte) (x & 255);
        bArr[6] = (byte) ((y >> 8) & 255);
        bArr[7] = (byte) (y & 255);
        bArr[8] = (byte) (((((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) + bArr[5]) + bArr[6]) + bArr[7]) ^ 255);
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[11];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 9);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    void sendTDFordAirKey(int key, int key1) {
        if (this.mCarYear == 1 && this.mCarType == 6) {
            Log.i(TAG, "sendTDFordAirKey key = " + key + ", key1 = " + key1);
            byte[] bArr = new byte[6];
            bArr[0] = 46;
            bArr[1] = -58;
            bArr[2] = 2;
            bArr[3] = (byte) key;
            bArr[4] = (byte) key1;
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
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public void OnStartActivity(int iMode) {
        byte[] bArr = {-64, 8, 0, 0, 0, 0, 0, 0, 0, 0};
        if (iMode == EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
            sendMuteTime(30);
            bArr[2] = 1;
            SendCmdLstToCanbus(bArr);
            this.bModeSwitch = true;
            return;
        }
        if (iMode == EventUtils.eSrcMode.SRC_BT.getIntValue()) {
            sendMuteTime(30);
            bArr[2] = 5;
            SendCmdLstToCanbus(bArr);
            this.bModeSwitch = true;
            return;
        }
        if (iMode == EventUtils.eSrcMode.SRC_BTMUSIC.getIntValue()) {
            sendMuteTime(30);
            bArr[2] = 11;
            SendCmdLstToCanbus(bArr);
            this.bModeSwitch = true;
            return;
        }
        this.bModeSwitch = false;
        EventUtils.startActivityIfNotRuning(this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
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
