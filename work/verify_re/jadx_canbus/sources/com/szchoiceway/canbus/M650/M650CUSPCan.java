package com.szchoiceway.canbus.M650;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Handler;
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
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class M650CUSPCan extends BaseCan {
    public static final byte CAN_AMPLFIER_INFO_CMD = 115;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_AMP_INFO_CMD = -116;
    public static final byte CAN_CAR_OnStar_System_CMD_XBS = 47;
    public static final byte CAN_CAR_SPEED_INFO_CMD1 = 106;
    public static final byte CAN_COMMAND_KEY_CMD = 49;
    public static final byte CAN_ENGINE_SPEED_CMD1 = 104;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_FUEL_INFO_DISPLAY_CMD = 107;
    public static final byte CAN_HYBRID_INFO_CMD = 54;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_METER_REQ_CMD = 50;
    public static final byte CAN_ORIGINAL_INSTALL_STATE_CMD = -94;
    public static final byte CAN_ORIGINAL_WARNING_INFO_CMD = -93;
    public static final byte CAN_TPMS_INFO_CMD = 53;
    public static final byte CAN_TURN_LIGHT_INFO_CMD1 = 103;
    public static final byte CAN_TURN_RIGHT_INFO = 82;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WARNING_MESSAGE_CMD = -96;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    public static final byte CAN_XFY_CAR_AIR_INFO_CMD = 85;
    public static final byte CAN_XFY_CAR_AIR_INFO_CMD_REAR = 86;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final int SEND_LINK_KEY = 4352;
    protected static final String TAG = "M650CUSPCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AIR_DATA_REAR = 4368;
    private static final int WHAT_BACKCAR_END_EVT = 4160;
    private static final int WHAT_BACKCAR_START_EVT = 4153;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_LANGUAGE_TEMP_UNIT_TO_CAN_EVT = 4162;
    private static final int WHAT_SEND_TIME_TO_CAN_EVT = 4161;
    private static final int WHAT_SHOW_HIDE_WARNING_ICON_WND = 4152;
    private static final int WHAT_SHOW_WND = 4099;
    private static final int WHAT_WARNING_CHECK_ACTIVITY = 4103;
    private static boolean bOriginalStatus = false;
    private ImageView ImgCarWarningIcon;
    public boolean bIconShowsStatus;
    public boolean bInBackCarMode;
    private boolean bOnStar;
    private int iLeftTempVal;
    private int iOusideTempOld;
    public int[] iRadarArray;
    private int iRightTempVal;
    public int iWarningIconCode;
    private int leftTempLevel;
    private int mBackCarLastMode;
    Button mBtnFrontAir;
    Button mBtnRearAir;
    private View mCarWarningIconView;
    private boolean mCurAuxStauts;
    private int mExpditionYear;
    private int mF150LanguageSendNum;
    private int mF150Year;
    private Handler mHandler;
    private boolean mIsCarWarningIconShow;
    private boolean mIsSpeakingMode;
    protected SysInforModule mModel;
    private int mTaurusYear;
    protected Toast mTip;
    private String mTopClassName;
    private String mTopPackageName;
    private VWClickEvent mVWClickEvt;
    RelativeLayout mlytHighLanderRearAir;
    private WindowManager.LayoutParams wmCarWarningIconParams;
    private static byte[] mAirData = new byte[9];
    private static byte[] mAirDataOld = new byte[9];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static long mCurTick = 0;
    private static boolean mVWAirkeyState = true;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    static /* synthetic */ int access$4108(M650CUSPCan m650CUSPCan) {
        int i = m650CUSPCan.mF150LanguageSendNum;
        m650CUSPCan.mF150LanguageSendNum = i + 1;
        return i;
    }

    public M650CUSPCan(Context context) {
        super(context);
        this.wmCarWarningIconParams = new WindowManager.LayoutParams();
        this.mCarWarningIconView = null;
        this.mIsCarWarningIconShow = false;
        this.mModel = new SysInforModule();
        this.mTopPackageName = "";
        this.mTopClassName = "";
        this.iWarningIconCode = 0;
        this.bIconShowsStatus = false;
        this.mVWClickEvt = new VWClickEvent();
        this.iRadarArray = new int[9];
        this.mTip = null;
        this.ImgCarWarningIcon = null;
        this.mCurAuxStauts = false;
        this.bInBackCarMode = false;
        this.mBackCarLastMode = 0;
        this.mIsSpeakingMode = false;
        this.iOusideTempOld = -1;
        this.iLeftTempVal = -1;
        this.iRightTempVal = -1;
        this.mlytHighLanderRearAir = null;
        this.mBtnFrontAir = null;
        this.mBtnRearAir = null;
        this.mF150LanguageSendNum = 0;
        this.mF150Year = 0;
        this.mTaurusYear = 0;
        this.mExpditionYear = 0;
        this.leftTempLevel = 0;
        this.bOnStar = false;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.M650.M650CUSPCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i;
                int i2 = msg.what;
                if (i2 == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    int i3 = messageObtainMessage.arg2;
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                    return;
                }
                if (i2 == 4096) {
                    byte[] bArr = (byte[]) msg.obj;
                    if (bArr == null) {
                        M650CUSPCan.this.OnRefreshCanAirInfo();
                        return;
                    } else {
                        M650CUSPCan.this.refreshCamryAirInfor(bArr);
                        M650CUSPCan.this.OnRefreshCanAirInfo();
                        return;
                    }
                }
                if (i2 == 4099) {
                    M650CUSPCan.this.showCarAirWnd();
                    return;
                }
                if (i2 == M650CUSPCan.WHAT_HIDE_AIR_WND) {
                    Log.i(M650CUSPCan.TAG, "Hide Air Wnd");
                    return;
                }
                if (i2 == 4352) {
                    if (M650CUSPCan.this.mCarType != 45 && M650CUSPCan.this.mCarType != 46 && M650CUSPCan.this.mCarType != 247 && M650CUSPCan.this.mCarType != 248 && M650CUSPCan.this.mCarType != 127 && M650CUSPCan.this.mCarType != 126) {
                        M650CUSPCan.this.SendCmdLstToAirCanbus(new byte[]{-127, 1, 1});
                    }
                    M650CUSPCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    if (M650CUSPCan.this.mCarType == 205) {
                        if (M650CUSPCan.this.mProvider.getRecordInteger("Sys_CarInfor_ID", 0) == 1) {
                            M650CUSPCan.this.SendCmdLstToAirCanbus(new byte[]{-108, 2, 82, 0});
                        } else {
                            M650CUSPCan.this.SendCmdLstToAirCanbus(new byte[]{-108, 2, 80, 0});
                        }
                    }
                    M650CUSPCan.this.mHandler.removeMessages(4352);
                    M650CUSPCan.this.mHandler.sendEmptyMessageDelayed(4352, 2000L);
                    return;
                }
                if (i2 == 4368) {
                    M650CUSPCan.this.refreshRearAir();
                    return;
                }
                if (i2 == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    M650CUSPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    M650CUSPCan.this.mHandler.removeMessages(4146);
                    M650CUSPCan.this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
                    return;
                }
                if (i2 != M650CUSPCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    switch (i2) {
                        case 4101:
                            String languageEnv = M650CUSPCan.this.getLanguageEnv();
                            if (M650CUSPCan.this.mCarType == 162 || M650CUSPCan.this.mCarType == 250 || M650CUSPCan.this.mCarType == 161) {
                                return;
                            }
                            if (M650CUSPCan.this.mTaurusYear == 0 && (M650CUSPCan.this.mCarType == 201 || M650CUSPCan.this.mCarType == 202)) {
                                return;
                            }
                            if (M650CUSPCan.this.mExpditionYear == 0 && (M650CUSPCan.this.mCarType == 237 || M650CUSPCan.this.mCarType == 238)) {
                                return;
                            }
                            byte[] bArr2 = {-16, 1, 0};
                            if (languageEnv != null) {
                                if (languageEnv.trim().equals("zh-CN") || languageEnv.trim().equals("zh-TW")) {
                                    bArr2[2] = 0;
                                } else if (languageEnv.trim().equals("en")) {
                                    bArr2[2] = 1;
                                } else {
                                    bArr2[2] = 2;
                                }
                            }
                            M650CUSPCan.this.SendCmdLstToAirCanbus(bArr2);
                            return;
                        case 4102:
                            break;
                        case 4103:
                            M650CUSPCan.this.checkTopActivtyWarningChange();
                            return;
                        default:
                            switch (i2) {
                                case M650CUSPCan.WHAT_CAN_CAR_CONSOLE_EVT /* 4151 */:
                                    M650CUSPCan.this.OnStartActivity();
                                    break;
                                case 4152:
                                    break;
                                case 4153:
                                    if ((M650CUSPCan.this.mCarType == 206 || M650CUSPCan.this.mCarType == 207) && BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                        try {
                                            if (BaseCan.mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_MOVIE.getIntValue()) {
                                                M650CUSPCan.this.mBackCarLastMode = BaseCan.mApp.getEvtService().getValidMode();
                                                M650CUSPCan.this.mContext.sendBroadcastAsUser(new Intent(EventUtils.EXIT_VIDEO_PLAYER_MODE), UserHandle.ALL);
                                            }
                                        } catch (RemoteException e) {
                                            e.printStackTrace();
                                            return;
                                        }
                                    }
                                    break;
                                default:
                                    switch (i2) {
                                        case 4160:
                                            if ((M650CUSPCan.this.mCarType == 206 || M650CUSPCan.this.mCarType == 207) && M650CUSPCan.this.mBackCarLastMode == EventUtils.eSrcMode.SRC_MOVIE.getIntValue()) {
                                                M650CUSPCan.this.mBackCarLastMode = 0;
                                                EventUtils.postRunModeActivity(M650CUSPCan.this.mContext, EventUtils.eSrcMode.SRC_MOVIE.getIntValue());
                                            }
                                            break;
                                        case M650CUSPCan.WHAT_SEND_TIME_TO_CAN_EVT /* 4161 */:
                                            M650CUSPCan.this.sendSysRTCTimerToCan();
                                            M650CUSPCan.this.mHandler.removeMessages(M650CUSPCan.WHAT_SEND_TIME_TO_CAN_EVT);
                                            M650CUSPCan.this.mHandler.sendEmptyMessageDelayed(M650CUSPCan.WHAT_SEND_TIME_TO_CAN_EVT, 1000L);
                                            break;
                                        case M650CUSPCan.WHAT_SEND_LANGUAGE_TEMP_UNIT_TO_CAN_EVT /* 4162 */:
                                            M650CUSPCan.this.SendCmdLstToCanbus(new byte[]{-16, 1, (byte) M650CUSPCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_F150_LANGUAGE_KEY, 0)});
                                            M650CUSPCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, (byte) M650CUSPCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_F150_TEMP_UNIT_KEY, 0)});
                                            M650CUSPCan.this.SendCmdLstToCanbus(new byte[]{-27, 1, 1});
                                            M650CUSPCan.access$4108(M650CUSPCan.this);
                                            if (M650CUSPCan.this.mF150LanguageSendNum < 3) {
                                                M650CUSPCan.this.mHandler.removeMessages(M650CUSPCan.WHAT_SEND_LANGUAGE_TEMP_UNIT_TO_CAN_EVT);
                                                M650CUSPCan.this.mHandler.sendEmptyMessageDelayed(M650CUSPCan.WHAT_SEND_LANGUAGE_TEMP_UNIT_TO_CAN_EVT, 2000L);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            return;
                    }
                    M650CUSPCan.this.OnRefreshCarWarningInfo();
                    return;
                }
                try {
                    if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                        M650CUSPCan.this.sendQToCan((byte) 41);
                    }
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
                M650CUSPCan.this.mHandler.removeMessages(M650CUSPCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                M650CUSPCan.this.mHandler.sendEmptyMessageDelayed(M650CUSPCan.WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
                if (M650CUSPCan.this.bFirstPowerOn) {
                    M650CUSPCan.this.bFirstPowerOn = false;
                    int recordInteger = M650CUSPCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_YEMA_CARTYPE_KEY, 0);
                    M650CUSPCan.this.SendCmdLstToAirCanbus(new byte[]{-127, 1, 1});
                    M650CUSPCan.this.sendQToCan((byte) 48);
                    M650CUSPCan.this.SendCmdLstToAirCanbus(new byte[]{-127, 1, 1});
                    if (M650CUSPCan.this.mCarType == 205) {
                        if (M650CUSPCan.this.mProvider.getRecordInteger("Sys_CarInfor_ID", 0) == 1) {
                            i = 4;
                            M650CUSPCan.this.SendCmdLstToAirCanbus(new byte[]{-108, 2, 82, 0});
                        } else {
                            i = 4;
                            M650CUSPCan.this.SendCmdLstToAirCanbus(new byte[]{-108, 2, 80, 0});
                        }
                    } else {
                        i = 4;
                        if (M650CUSPCan.this.mCarType == 206) {
                            M650CUSPCan.this.SendCmdLstToAirCanbus(new byte[]{-108, 2, 81, 0});
                        } else if (M650CUSPCan.this.mCarType == 207) {
                            M650CUSPCan.this.SendCmdLstToAirCanbus(new byte[]{-108, 2, 82, 0});
                        } else {
                            if (M650CUSPCan.this.mCarType == 45) {
                                if (recordInteger == 1) {
                                    byte[] bArr3 = {-108, 2, 80, 10};
                                    if (M650CUSPCan.this.mLogoType == 163) {
                                        bArr3[2] = 81;
                                    }
                                    M650CUSPCan.this.SendCmdLstToAirCanbus(bArr3);
                                } else {
                                    byte[] bArr4 = {-108, 2, 80, 14};
                                    if (M650CUSPCan.this.mLogoType == 163) {
                                        bArr4[2] = 81;
                                    }
                                    M650CUSPCan.this.SendCmdLstToAirCanbus(bArr4);
                                }
                            } else if (M650CUSPCan.this.mCarType == 46) {
                                if (recordInteger == 1) {
                                    i = 4;
                                    M650CUSPCan.this.SendCmdLstToAirCanbus(new byte[]{-108, 2, 82, 10});
                                } else {
                                    i = 4;
                                    M650CUSPCan.this.SendCmdLstToAirCanbus(new byte[]{-108, 2, 82, 14});
                                }
                            } else if (M650CUSPCan.this.mCarType == 201) {
                                byte[] bArr5 = {-108, 2, 80, 0};
                                if (M650CUSPCan.this.mTaurusYear == 1) {
                                    bArr5[3] = 16;
                                } else {
                                    bArr5[3] = 18;
                                }
                                M650CUSPCan.this.SendCmdLstToAirCanbus(bArr5);
                            } else if (M650CUSPCan.this.mCarType == 202) {
                                byte[] bArr6 = {-108, 2, 82, 0};
                                if (M650CUSPCan.this.mTaurusYear == 1) {
                                    bArr6[3] = 16;
                                } else {
                                    bArr6[3] = 18;
                                }
                                M650CUSPCan.this.SendCmdLstToAirCanbus(bArr6);
                            } else if (M650CUSPCan.this.mCarType == 237) {
                                byte[] bArr7 = {-108, 2, 80, 0};
                                if (M650CUSPCan.this.mExpditionYear == 1) {
                                    bArr7[3] = 16;
                                } else {
                                    bArr7[3] = 18;
                                }
                                M650CUSPCan.this.SendCmdLstToAirCanbus(bArr7);
                            } else if (M650CUSPCan.this.mCarType == 238) {
                                byte[] bArr8 = {-108, 2, 82, 0};
                                if (M650CUSPCan.this.mExpditionYear == 1) {
                                    bArr8[3] = 16;
                                } else {
                                    bArr8[3] = 18;
                                }
                                M650CUSPCan.this.SendCmdLstToAirCanbus(bArr8);
                            } else if (M650CUSPCan.this.mCarType == 162) {
                                byte[] bArr9 = {-108, 2, 82, 0};
                                if (M650CUSPCan.this.mF150Year == 1) {
                                    bArr9[3] = 16;
                                } else {
                                    bArr9[3] = 18;
                                }
                                M650CUSPCan.this.SendCmdLstToAirCanbus(bArr9);
                            } else if (M650CUSPCan.this.mCarType == 250) {
                                byte[] bArr10 = {-108, 2, 81, 0};
                                if (M650CUSPCan.this.mF150Year == 1) {
                                    bArr10[3] = 16;
                                } else {
                                    bArr10[3] = 18;
                                }
                                M650CUSPCan.this.SendCmdLstToAirCanbus(bArr10);
                            } else if (M650CUSPCan.this.mCarType == 161) {
                                byte[] bArr11 = {-108, 2, 80, 0};
                                if (M650CUSPCan.this.mF150Year == 1) {
                                    bArr11[3] = 16;
                                } else {
                                    bArr11[3] = 18;
                                }
                                M650CUSPCan.this.SendCmdLstToAirCanbus(bArr11);
                            }
                            i = 4;
                        }
                    }
                    byte[] bArr12 = new byte[i];
                    // fill-array-data instruction
                    bArr12[0] = -109;
                    bArr12[1] = 2;
                    bArr12[2] = 107;
                    bArr12[3] = 0;
                    M650CUSPCan.this.SendCmdLstToAirCanbus(bArr12);
                    byte[] bArr13 = new byte[i];
                    // fill-array-data instruction
                    bArr13[0] = -109;
                    bArr13[1] = 2;
                    bArr13[2] = 85;
                    bArr13[3] = 0;
                    M650CUSPCan.this.SendCmdLstToAirCanbus(bArr13);
                    byte[] bArr14 = new byte[i];
                    // fill-array-data instruction
                    bArr14[0] = -109;
                    bArr14[1] = 2;
                    bArr14[2] = 86;
                    bArr14[3] = 0;
                    M650CUSPCan.this.SendCmdLstToAirCanbus(bArr14);
                    M650CUSPCan.this.sendCarSubType();
                    if (M650CUSPCan.this.mCarType == 247 || M650CUSPCan.this.mCarType == 248 || M650CUSPCan.this.mCarType == 127 || M650CUSPCan.this.mCarType == 126) {
                        M650CUSPCan.this.LoadCanSndSet();
                    }
                    M650CUSPCan.this.SendCmdLstToAirCanbus(new byte[]{-11, 1, (byte) M650CUSPCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_KSP_LAMP_INFO_KEY, 0)});
                }
            }
        };
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 20;
        iArr[2] = 40;
        iArr[3] = 60;
        iArr[4] = 80;
        iArr[5] = 100;
        iArr[6] = 120;
        iArr[7] = 140;
        iArr[8] = 160;
        initCarAirWnd();
        initCarIconWarningWnd();
        registerReceiver();
        startProcessCmdThread();
        if (this.mCarType == 45 || this.mCarType == 46 || this.mCarType == 202 || this.mCarType == 201 || this.mCarType == 237 || this.mCarType == 238 || this.mCarType == 161 || this.mCarType == 250 || this.mCarType == 162 || this.mCarType == 247 || this.mCarType == 248 || this.mCarType == 127 || this.mCarType == 126) {
            this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        }
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(4352, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4101, 2000L);
        if (this.mCarType == 161 || this.mCarType == 250 || this.mCarType == 162 || ((this.mTaurusYear == 0 && (this.mCarType == 201 || this.mCarType == 202)) || (this.mExpditionYear == 0 && (this.mCarType == 237 || this.mCarType == 238)))) {
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_TIME_TO_CAN_EVT, 1000L);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_LANGUAGE_TEMP_UNIT_TO_CAN_EVT, 3000L);
        }
        Log.i(TAG, "***M650CUSPCan****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.unregisterReceiver();
        }
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void setAccSleepStatus(int iStatus) {
        Log.i(TAG, "setAccSleepStatus = " + iStatus);
        if (iStatus == 1) {
            this.bFirstPowerOn = true;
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

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void processCmd(byte[] byData) {
        try {
            if (this.mProcessHandler != null) {
                this.mProcessHandler.sendMessage(this.mProcessHandler.obtainMessage(0, byData));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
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

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        Log.i(TAG, "vwTouchHook onTouch");
        if (v.getId() == R.id.vwTouchHook) {
            this.mBaseHandler.removeMessages(4097);
            this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
            return false;
        }
        if (event.getAction() == 0) {
            if (this.mBtnDelLongClick != null) {
                this.mBtnDelLongClick.exitThread();
                this.mBtnDelLongClick = null;
            }
            this.mBtnDelLongClick = new EventUtils.LongClickThread();
            this.mBtnDelLongClick.setView(v, this, this);
            this.mBtnDelLongClick.start();
            this.mBtnDelLongClick.dispatchTouchEvent(event);
            return false;
        }
        if (this.mBtnDelLongClick != null) {
            return this.mBtnDelLongClick.dispatchTouchEvent(event);
        }
        return false;
    }

    public void sendCarSubType() {
        if (this.mCarType == 45 || this.mCarType == 46) {
            byte[] bArr = {78, (byte) this.mAirSupplierID, 0, 0, 0};
            try {
                if (mApp == null || mApp.getEvtService() == null) {
                    return;
                }
                Log.i(TAG, "sendCarSubType : " + EventUtils.bytesToHexString(bArr));
                mApp.getEvtService().sendCanbusData(bArr);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkTopActivtyWarningChange() {
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) this.mContext.getSystemService("activity")).getRunningTasks(1);
        String className = (runningTasks == null || runningTasks.size() <= 0) ? "" : runningTasks.get(0).topActivity.getClassName();
        this.mHandler.sendEmptyMessageDelayed(4103, 600L);
        if (className != null) {
            if (className.startsWith("com.android.atslcarconsole.MainActivity")) {
                hideCarWarningIconWnd();
            } else {
                showCarWarningIconWnd();
            }
        }
    }

    private void showCarWarningIconWnd() {
        if (this.mIsCarWarningIconShow) {
            return;
        }
        if (this.wm != null && this.mCarWarningIconView != null) {
            this.wm.addView(this.mCarWarningIconView, this.wmCarWarningIconParams);
        }
        this.mIsCarWarningIconShow = true;
        this.mHandler.sendEmptyMessageAtTime(4103, 300L);
    }

    private void hideCarWarningIconWnd() {
        if (this.mIsCarWarningIconShow) {
            this.mHandler.removeMessages(4103);
            if (this.wm != null && this.mCarWarningIconView != null) {
                this.wm.removeView(this.mCarWarningIconView);
            }
            this.mIsCarWarningIconShow = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarWarningInfo() {
        int i;
        int[] iArr = {R.drawable.m650_dadengkai, R.drawable.m650_dadengguan, R.drawable.m650_yushuakai, R.drawable.m650_yushuaguan, R.drawable.m650_yaoshibuzaichenei, R.drawable.m650_anquandai};
        ImageView imageView = this.ImgCarWarningIcon;
        if (imageView != null && (i = this.iWarningIconCode) < 6) {
            imageView.setBackgroundResource(iArr[i]);
        }
        if (this.bIconShowsStatus) {
            showCarWarningIconWnd();
        } else {
            hideCarWarningIconWnd();
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_MSG_CAN_ALL_INFO);
        intentFilter.addAction(EventUtils.MCU_CAR_AIR_INFO);
        intentFilter.addAction(EventUtils.MCU_CAR_CANBUS_AIR_INFO);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.BROADCAST_EXIT_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.ACTION_NOTIFY_NAVI_SOUND_STATUS);
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_START_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_END_EVT);
        intentFilter.addAction(EventUtils.ACTION_ACC_SLEEP_STATUS_EVT);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    void sendVWAirKey(int key) {
        Log.i(TAG, "send AirKey key: " + key);
        if (Build.VERSION.SDK_INT >= 25) {
            sendCUSPAirKey(key);
            return;
        }
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.VW_KEY_DATA, key);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    void sendVWRearAirKey(int key, int state) {
        Log.i(TAG, "send RearAirKey key: " + key);
        SendCmdLstToAirCanbus(new byte[]{52, 2, (byte) (key & 255), (byte) state});
    }

    void sendCUSPAirKey(int key) {
        byte[] bArr = new byte[6];
        bArr[0] = 51;
        bArr[1] = 4;
        bArr[2] = (byte) (key & 255);
        boolean z = mVWAirkeyState;
        bArr[3] = (byte) (z ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 0;
        mVWAirkeyState = !z;
        SendCmdLstToAirCanbus(bArr);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_CAR_AIR_INFO)) {
                if (M650CUSPCan.this.mIsCarAirShow) {
                    intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                    return;
                }
                return;
            }
            boolean z = true;
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra != null) {
                    ArrayCopyUtil.arraycopy(byteArrayExtra, 3, M650CUSPCan.mAirData, 0, 8);
                    if (Arrays.equals(M650CUSPCan.mAirData, M650CUSPCan.mAirDataOld)) {
                        z = false;
                    } else {
                        ArrayCopyUtil.arraycopy(M650CUSPCan.mAirData, 0, M650CUSPCan.mAirDataOld, 0, M650CUSPCan.mAirData.length);
                    }
                    if (z) {
                        M650CUSPCan.this.mHandler.sendMessage(M650CUSPCan.this.mHandler.obtainMessage(4096, M650CUSPCan.mAirData));
                        return;
                    }
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                M650CUSPCan.this.mBaseHandler.removeMessages(4097);
                M650CUSPCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(M650CUSPCan.TAG, "onReceive WHAT_SHOW_WND");
                M650CUSPCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT) || action.equals("com.szchoiceway.eventservice.navmode")) {
                M650CUSPCan.this.updateCarAirWnd();
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                M650CUSPCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                int intExtra = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                M650CUSPCan.this.mBTConnectState = intExtra;
                M650CUSPCan.this.mHandler.sendEmptyMessage(4102);
                z = (intExtra & 255) >= 4;
                if (z != M650CUSPCan.this.mIsSpeakingMode) {
                    M650CUSPCan.this.mIsSpeakingMode = z;
                    M650CUSPCan m650CUSPCan = M650CUSPCan.this;
                    m650CUSPCan.sendKspM650BTStatus(m650CUSPCan.mIsSpeakingMode);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode = BaseCan.mApp.getEvtService().getValidMode();
                    Log.i(M650CUSPCan.TAG, "****iValidMode**** == " + validMode);
                    if (M650CUSPCan.this.mCarType != 162 && M650CUSPCan.this.mCarType != 250 && M650CUSPCan.this.mCarType != 161 && ((M650CUSPCan.this.mTaurusYear != 0 || (M650CUSPCan.this.mCarType != 201 && M650CUSPCan.this.mCarType != 202)) && ((M650CUSPCan.this.mExpditionYear != 0 || (M650CUSPCan.this.mCarType != 237 && M650CUSPCan.this.mCarType != 238)) && ((M650CUSPCan.this.mCarType != 247 || M650CUSPCan.this.mAirSupplierID != 11) && (M650CUSPCan.this.mCarType != 248 || M650CUSPCan.this.mAirSupplierID != 11))))) {
                        if (validMode == EventUtils.eSrcMode.SRC_AUX.getIntValue()) {
                            M650CUSPCan.this.mCurAuxStauts = true;
                            M650CUSPCan.this.sendKspM650AuxStatus(true);
                            return;
                        } else {
                            M650CUSPCan.this.mCurAuxStauts = false;
                            M650CUSPCan.this.sendKspM650AuxStatus(false);
                            return;
                        }
                    }
                    SendModeInfo(validMode);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.BROADCAST_EXIT_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    Log.i(M650CUSPCan.TAG, "Exit iValidMode == " + BaseCan.mApp.getEvtService().getValidMode());
                    if (M650CUSPCan.this.mCurAuxStauts) {
                        M650CUSPCan.this.mCurAuxStauts = false;
                        M650CUSPCan.this.sendKspM650AuxStatus(false);
                        return;
                    }
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.ACTION_NOTIFY_NAVI_SOUND_STATUS)) {
                return;
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode2 = BaseCan.mApp.getEvtService().getValidMode();
                    if (validMode2 == 11 || validMode2 == 10) {
                        int validCurTrack = BaseCan.mApp.getEvtService().getValidCurTrack() + 1;
                        BaseCan.mApp.getEvtService().getValidTotTrack();
                        int secFromPosition = M650CUSPCan.this.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        int minFromPosition = M650CUSPCan.this.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        int hourFromPosition = M650CUSPCan.this.getHourFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        byte[] bArr = {-64, 8, 8, 19, 0, 0, 0, 0, 0, 0};
                        bArr[4] = (byte) (validCurTrack & 255);
                        bArr[5] = (byte) ((validCurTrack >> 8) & 255);
                        bArr[6] = 0;
                        bArr[7] = (byte) hourFromPosition;
                        bArr[8] = (byte) minFromPosition;
                        bArr[9] = (byte) secFromPosition;
                        M650CUSPCan.this.SendCmdLstToCanbus(bArr);
                        return;
                    }
                    return;
                } catch (RemoteException e3) {
                    e3.printStackTrace();
                    return;
                }
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_BACKCAR_START_EVT)) {
                M650CUSPCan.this.mHandler.removeMessages(4153);
                M650CUSPCan.this.mHandler.removeMessages(4160);
                M650CUSPCan.this.bInBackCarMode = true;
                M650CUSPCan.this.mHandler.sendEmptyMessageDelayed(4153, 0L);
                Log.i(M650CUSPCan.TAG, "backcar start event......");
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_BACKCAR_END_EVT)) {
                Log.i(M650CUSPCan.TAG, "backcar end event......");
                M650CUSPCan.this.mHandler.removeMessages(4153);
                M650CUSPCan.this.mHandler.removeMessages(4160);
                M650CUSPCan.this.bInBackCarMode = false;
                M650CUSPCan.this.mHandler.sendEmptyMessageDelayed(4160, 100L);
                return;
            }
            if (action.equals(EventUtils.ACTION_ACC_SLEEP_STATUS_EVT)) {
                int intExtra2 = intent.getIntExtra("ACC_Status", 0);
                Log.i(M650CUSPCan.TAG, "iAccSleepStatus = " + intExtra2);
                if (intExtra2 == 1) {
                    M650CUSPCan.this.mHandler.removeMessages(M650CUSPCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                    M650CUSPCan.this.mHandler.sendEmptyMessageDelayed(M650CUSPCan.WHAT_SEND_CAN_SYS_TIME_EVT, 4000L);
                    M650CUSPCan.this.bFirstPowerOn = true;
                    M650CUSPCan.this.iOusideTempOld = 0;
                    return;
                }
                BaseCan.mbyDoorData = (byte) 0;
            }
        }

        public void SendModeInfo(int iMode) {
            SendMediaInfo(iMode);
            SendRadioInfo(iMode);
        }

        public void SendRadioInfo(int iMode) {
            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null || iMode != 1) {
                return;
            }
            try {
                byte[] bArr = {-64, 8, 1, 1, 0, 0, 0, 0, 0, 0};
                byte radioBand = (byte) BaseCan.mApp.getEvtService().getRadioBand();
                if (radioBand <= 2) {
                    bArr[4] = (byte) (radioBand + 1);
                    bArr[5] = (byte) (BaseCan.mApp.getEvtService().getRadioFreq() & 255);
                    bArr[6] = (byte) ((BaseCan.mApp.getEvtService().getRadioFreq() >> 8) & 255);
                    bArr[7] = (byte) (BaseCan.mApp.getEvtService().getRadioNum() + 1);
                } else {
                    if (radioBand == 3) {
                        bArr[4] = 17;
                    } else {
                        bArr[4] = 18;
                    }
                    bArr[5] = (byte) (BaseCan.mApp.getEvtService().getRadioFreq() & 255);
                    bArr[6] = (byte) ((BaseCan.mApp.getEvtService().getRadioFreq() >> 8) & 255);
                    bArr[7] = (byte) (BaseCan.mApp.getEvtService().getRadioNum() + 1);
                }
                M650CUSPCan.this.SendCmdLstToCanbus(bArr);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        public void SendMediaInfo(int iMode) {
            if (iMode == 40) {
                M650CUSPCan.this.SendCmdLstToCanbus(new byte[]{-64, 8, 7, 48, 0, 0, 0, 0, 0, 0});
                return;
            }
            if (iMode == 10) {
                M650CUSPCan.this.SendCmdLstToCanbus(new byte[]{-64, 8, 8, 19, 0, 0, 0, 0, 0, 0});
                return;
            }
            if (iMode == 11) {
                M650CUSPCan.this.SendCmdLstToCanbus(new byte[]{-64, 8, 8, 19, 0, 0, 0, 0, 0, 0});
                return;
            }
            if (iMode == 6) {
                M650CUSPCan.this.SendCmdLstToCanbus(new byte[]{-64, 8, 5, 64, 0, 0, 0, 0, 0, 0});
            } else if (iMode == 7) {
                M650CUSPCan.this.SendCmdLstToCanbus(new byte[]{-64, 8, 11, 48, 0, 0, 0, 0, 0, 0});
            } else if (iMode == 9) {
                M650CUSPCan.this.SendCmdLstToCanbus(new byte[]{-64, 8, 3, 34, 0, 0, 0, 0, 0, 0});
            } else {
                M650CUSPCan.this.SendCmdLstToCanbus(new byte[]{-64, 8, 7, 48, 0, 0, 0, 0, 0, 0});
            }
        }

        public void Sleep(int iDelay) {
            try {
                Thread.sleep(iDelay);
            } catch (InterruptedException unused) {
            }
        }

        public boolean checkSum(byte[] byData) {
            if (byData != null && byData.length >= 2) {
                byte b = 0;
                for (int i = 1; i < byData.length - 1; i++) {
                    b = (byte) (b + byData[i]);
                }
                byte b2 = (byte) (b ^ 255);
                Log.i(M650CUSPCan.TAG, "checkSum: " + ((int) b2));
                if (b2 == byData[byData.length - 1]) {
                    return true;
                }
            }
            return false;
        }

        public void parseCmdEvt(byte[] bybuf) {
            if (!checkSum(bybuf)) {
                Log.i(M650CUSPCan.TAG, "check sum =error:: " + EventUtils.bytesToHexString(bybuf));
            }
            try {
                if (M650CUSPCan.this.mProcessHandler != null) {
                    M650CUSPCan.this.mProcessHandler.sendMessage(M650CUSPCan.this.mProcessHandler.obtainMessage(bybuf[1], bybuf));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.M650.M650CUSPCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    M650CUSPCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.M650.M650CUSPCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                M650CUSPCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            M650CUSPCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(M650CUSPCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -116) {
                                OnHandleCanAMPInfoCmd(bydata);
                                return;
                            }
                            if (b == -96) {
                                OnHandleCanWarningMessageCmd(bydata);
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
                            if (b == 115) {
                                OnHandleAmplifierCmd(bydata);
                                return;
                            }
                            if (b == -94) {
                                OnHandleCanOriginalInstallStateCmd(bydata);
                                return;
                            }
                            if (b == -93) {
                                OnHandleCanOriginalWarningInfoCmd(bydata);
                                return;
                            }
                            if (b == 47) {
                                OnHandleCanOnStarSystemCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 53) {
                                OnHandleCanTpmsInfoCmd(bydata);
                                return;
                            }
                            if (b == 54) {
                                OnHandleCanHybridInfoCmd(bydata);
                                return;
                            }
                            if (b == 85) {
                                OnHandleXfyCarAirInfo(bydata);
                                return;
                            }
                            if (b == 86) {
                                OnHandleCanRearAirCmd(bydata);
                                return;
                            }
                            if (b == 103) {
                                OnHandleCanTurnLightCmd(bydata);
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
                            if (b != 107) {
                                switch (b) {
                                    case 34:
                                        OnHandleCanBackRadarInfoCmd(bydata);
                                        break;
                                    case 35:
                                        OnHandleCanFrontRadarInfoCmd(bydata);
                                        break;
                                    case 36:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanFuelInfoCmd(bydata);
                        }

                        public void OnHandleCanHybridInfoCmd(byte[] bydata) {
                            Log.i(M650CUSPCan.TAG, "OnHandleCanHybridInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 4) {
                                return;
                            }
                            M650CUSPCan.m_stBasicInfo.iHybridStatus = bydata[3] & 255;
                            M650CUSPCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            String str;
                            char c;
                            String str2;
                            Log.i(M650CUSPCan.TAG, "OnHandleCanTpmsInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 11) {
                                return;
                            }
                            if ((bydata[11] & 255) == 1) {
                                str = "psi";
                            } else {
                                str = (bydata[11] & 255) == 2 ? "bar" : "kpa";
                            }
                            int i = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            Log.i(M650CUSPCan.TAG, "OnHandleCanTpmsInfoCmd: idata = " + i);
                            M650CUSPCan.m_stBasicInfo.strTirePressure[0] = i == 65535 ? "--" : String.format(Locale.CHINA, "%.1f " + str, Double.valueOf(((double) i) * 0.1d));
                            int i2 = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                            if (i2 == 65535) {
                                str2 = "--";
                                c = 1;
                            } else {
                                c = 1;
                                str2 = String.format(Locale.CHINA, "%.1f " + str, Double.valueOf(((double) i2) * 0.1d));
                            }
                            M650CUSPCan.m_stBasicInfo.strTirePressure[c] = str2;
                            int i3 = ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            M650CUSPCan.m_stBasicInfo.strTirePressure[2] = i3 == 65535 ? "--" : String.format(Locale.CHINA, "%.1f " + str, Double.valueOf(((double) i3) * 0.1d));
                            int i4 = (bydata[10] & 255) | ((bydata[9] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            M650CUSPCan.m_stBasicInfo.strTirePressure[3] = i4 != 65535 ? String.format(Locale.CHINA, "%.1f " + str, Double.valueOf(((double) i4) * 0.1d)) : "--";
                            M650CUSPCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanOnStarSystemCmd(byte[] bydata) {
                            Log.i(M650CUSPCan.TAG, "OnHandleCanOnStarSystemCmd: " + EventUtils.bytesToHexString(bydata));
                            if (M650CUSPCan.this.mAirSupplierID != 11) {
                                return;
                            }
                            if (bydata[3] == 1) {
                                if (M650CUSPCan.this.bOnStar) {
                                    return;
                                }
                                M650CUSPCan.this.bOnStar = true;
                                try {
                                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                        return;
                                    }
                                    BaseCan.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CMMB.getIntValue(), false);
                                    Log.i(M650CUSPCan.TAG, "--->>> 进入 OnStar");
                                    return;
                                } catch (Exception e) {
                                    Log.e(M650CUSPCan.TAG, "startConnectService error " + e.toString());
                                    return;
                                }
                            }
                            if (bydata[3] == 0 && M650CUSPCan.this.bOnStar) {
                                M650CUSPCan.this.bOnStar = false;
                                try {
                                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                        return;
                                    }
                                    BaseCan.mApp.getEvtService().sendMode(BaseCan.mApp.getEvtService().getValidMode(), false);
                                    Log.i(M650CUSPCan.TAG, "--->>> 退出 OnStar");
                                } catch (Exception e2) {
                                    Log.e(M650CUSPCan.TAG, "startConnectService error " + e2.toString());
                                }
                            }
                        }

                        public void OnHandleCanAMPInfoCmd(byte[] bydata) {
                            Log.i(M650CUSPCan.TAG, "OnHandleCanAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 5) {
                                return;
                            }
                            int i = bydata[3] & 255;
                            if (i == 42) {
                                int i2 = bydata[4] & 255;
                                if ((bydata[4] & 128) > 0) {
                                    M650CUSPCan.m_stBasicInfo.iMiddle = i2 + InputDeviceCompat.SOURCE_ANY;
                                } else {
                                    M650CUSPCan.m_stBasicInfo.iMiddle = i2;
                                }
                            } else if (i == 46) {
                                int i3 = bydata[4] & 255;
                                if ((bydata[4] & 128) > 0) {
                                    M650CUSPCan.m_stBasicInfo.iDspOccupancy = i3 + InputDeviceCompat.SOURCE_ANY;
                                } else {
                                    M650CUSPCan.m_stBasicInfo.iDspOccupancy = i3;
                                }
                            } else if (i != 47) {
                                switch (i) {
                                    case 34:
                                        int i4 = bydata[4] & 255;
                                        if ((bydata[4] & 128) > 0) {
                                            M650CUSPCan.m_stBasicInfo.iBass = i4 + InputDeviceCompat.SOURCE_ANY;
                                        } else {
                                            M650CUSPCan.m_stBasicInfo.iBass = i4;
                                        }
                                        break;
                                    case 35:
                                        int i5 = bydata[4] & 255;
                                        if ((bydata[4] & 128) > 0) {
                                            M650CUSPCan.m_stBasicInfo.iTreble = i5 + InputDeviceCompat.SOURCE_ANY;
                                        } else {
                                            M650CUSPCan.m_stBasicInfo.iTreble = i5;
                                        }
                                        break;
                                    case 36:
                                        int i6 = bydata[4] & 255;
                                        if ((bydata[4] & 128) > 0) {
                                            M650CUSPCan.m_stBasicInfo.iBalanceLR = i6 + InputDeviceCompat.SOURCE_ANY;
                                        } else {
                                            M650CUSPCan.m_stBasicInfo.iBalanceLR = i6;
                                        }
                                        break;
                                    case 37:
                                        int i7 = bydata[4] & 255;
                                        if ((bydata[4] & 128) > 0) {
                                            M650CUSPCan.m_stBasicInfo.iBalanceFR = i7 + InputDeviceCompat.SOURCE_ANY;
                                        } else {
                                            M650CUSPCan.m_stBasicInfo.iBalanceFR = i7;
                                        }
                                        break;
                                }
                            } else {
                                int i8 = bydata[4] & 255;
                                if ((bydata[4] & 128) > 0) {
                                    M650CUSPCan.m_stBasicInfo.iAdaptiveVolume = i8 + InputDeviceCompat.SOURCE_ANY;
                                } else {
                                    M650CUSPCan.m_stBasicInfo.iAdaptiveVolume = i8;
                                }
                            }
                            M650CUSPCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanRearAirCmd(byte[] bydata) {
                            Log.i(M650CUSPCan.TAG, "OnHandleCanRearAirCmd: " + EventUtils.bytesToHexString(bydata));
                            M650CUSPCan.this.mCarAirState.byRearFunStrength = bydata[3] & 15;
                            switch ((bydata[3] >> 4) & 15) {
                                case 1:
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectHead = false;
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectLevel = true;
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectFoot = false;
                                    break;
                                case 2:
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectHead = false;
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectLevel = true;
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectFoot = true;
                                    break;
                                case 3:
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectHead = false;
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectLevel = false;
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectFoot = true;
                                    break;
                                case 4:
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectHead = true;
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectLevel = false;
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectFoot = true;
                                    break;
                                case 5:
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectHead = true;
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectLevel = true;
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectFoot = false;
                                    break;
                                case 6:
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectHead = true;
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectLevel = false;
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectFoot = false;
                                    break;
                                case 7:
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectHead = true;
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectLevel = true;
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectFoot = true;
                                    break;
                                default:
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectHead = false;
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectLevel = false;
                                    M650CUSPCan.this.mCarAirState.bRearFunDirectFoot = false;
                                    break;
                            }
                            String strLoadTempText = EventUtils.LoadTempText(M650CUSPCan.this.mContext, ((bydata[4] & 255) * 0.5f) + "", M650CUSPCan.this.mbTmpUnitC);
                            M650CUSPCan.this.mCarAirState.m_byRearLeftTemp = strLoadTempText;
                            M650CUSPCan.this.mCarAirState.m_byRearRighTemp = strLoadTempText;
                            if (bydata.length > 6) {
                                M650CUSPCan.this.mCarAirState.bRearRearLock = (bydata[5] & 2) > 0;
                                M650CUSPCan.this.mCarAirState.bRearAirOn = (4 & bydata[5]) > 0;
                                M650CUSPCan.this.mCarAirState.bRearAutoOn = (bydata[5] & 1) > 0;
                            }
                            if (M650CUSPCan.this.mAirSupplierID == 11) {
                                if (M650CUSPCan.this.mCarAirState.byRearFunStrength > 0) {
                                    M650CUSPCan.this.mCarAirState.bRearAirOn = true;
                                } else {
                                    M650CUSPCan.this.mCarAirState.bRearAirOn = false;
                                }
                            }
                            if (bydata.length > 7) {
                                M650CUSPCan.this.leftTempLevel = bydata[6] & 255;
                                if (M650CUSPCan.this.mCarType == 162 || ((M650CUSPCan.this.mF150Year == 0 && M650CUSPCan.this.mCarType == 161) || ((M650CUSPCan.this.mExpditionYear == 0 && M650CUSPCan.this.mCarType == 237) || ((M650CUSPCan.this.mExpditionYear == 0 && M650CUSPCan.this.mCarType == 238) || M650CUSPCan.this.mCarType == 250 || M650CUSPCan.this.mCarType == 161)))) {
                                    M650CUSPCan.this.mCarAirState.m_byRearLeftTemp = M650CUSPCan.this.leftTempLevel + "";
                                    M650CUSPCan.this.mCarAirState.m_byRearRighTemp = M650CUSPCan.this.mCarAirState.m_byRearLeftTemp;
                                }
                            }
                            M650CUSPCan.this.mHandler.sendEmptyMessage(4368);
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            byte b = bydata[3];
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            M650CUSPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            M650CUSPCan.this.iCarSpeed = (lpCmdData[3] & 255) | ((lpCmdData[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            byte[] bArr = {(byte) M650CUSPCan.this.iCarSpeed, M650CUSPCan.this.byEngineSpeedH, M650CUSPCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            M650CUSPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(M650CUSPCan.TAG, "iCanCar_button Macan == " + BaseCan.iCanCar_button);
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCan.receive_can_key_time = 0;
                                if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCan.iCanCar_button <= 255) {
                                        if (BaseCan.iCanCar_button == 1) {
                                            BaseCan.g_byKeyVal = 18;
                                        } else if (BaseCan.iCanCar_button == 2) {
                                            BaseCan.g_byKeyVal = 19;
                                        } else if (BaseCan.iCanCar_button == 3) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 4) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 6) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 11) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 16) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 17) {
                                            BaseCan.g_byKeyVal = 8;
                                        } else if (BaseCan.iCanCar_button == 18) {
                                            BaseCan.g_byKeyVal = 7;
                                        } else if (BaseCan.iCanCar_button == 19) {
                                            BaseCan.g_byKeyVal = 55;
                                        } else if (BaseCan.iCanCar_button == 20) {
                                            BaseCan.g_byKeyVal = 242;
                                        } else if (BaseCan.iCanCar_button == 21) {
                                            BaseCan.g_byKeyVal = 54;
                                        } else if (BaseCan.iCanCar_button == 22) {
                                            BaseCan.g_byKeyVal = EventUtils.CARTYPE_TOYOTA_ALPHA_HI;
                                        } else if (BaseCan.iCanCar_button == 23) {
                                            BaseCan.g_byKeyVal = 51;
                                        } else if (BaseCan.iCanCar_button == 24) {
                                            BaseCan.g_byKeyVal = 1;
                                        } else if (BaseCan.iCanCar_button == 25) {
                                            BaseCan.g_byKeyVal = 6;
                                        } else if (BaseCan.iCanCar_button == 135) {
                                            BaseCan.g_byKeyVal = 1;
                                        }
                                        BaseCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCan.receive_can_key_time++;
                                if (BaseCan.iCanCar_button == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 18;
                                } else if (BaseCan.iCanCar_button == 2) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 19;
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(M650CUSPCan.TAG, "Can key Num WT== " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                M650CUSPCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            if (M650CUSPCan.this.mCarType == 202 || M650CUSPCan.this.mCarType == 201 || M650CUSPCan.this.mCarType == 237 || M650CUSPCan.this.mCarType == 238 || M650CUSPCan.this.mCarType == 161 || M650CUSPCan.this.mCarType == 250 || M650CUSPCan.this.mCarType == 162) {
                                int i = bydata[3] & 255;
                                if (i == 1) {
                                    BaseCan.m_stBackRadarInfo[0] = (byte) M650CUSPCan.this.iRadarArray[1];
                                } else if (i == 2) {
                                    BaseCan.m_stBackRadarInfo[0] = (byte) M650CUSPCan.this.iRadarArray[4];
                                } else if (i == 3) {
                                    BaseCan.m_stBackRadarInfo[0] = (byte) M650CUSPCan.this.iRadarArray[7];
                                } else {
                                    BaseCan.m_stBackRadarInfo[0] = (byte) M650CUSPCan.this.iRadarArray[0];
                                }
                                int i2 = bydata[4] & 255;
                                if (i2 == 1) {
                                    BaseCan.m_stBackRadarInfo[1] = (byte) M650CUSPCan.this.iRadarArray[1];
                                } else if (i2 == 2) {
                                    BaseCan.m_stBackRadarInfo[1] = (byte) M650CUSPCan.this.iRadarArray[4];
                                } else if (i2 == 3) {
                                    BaseCan.m_stBackRadarInfo[1] = (byte) M650CUSPCan.this.iRadarArray[7];
                                } else {
                                    BaseCan.m_stBackRadarInfo[1] = (byte) M650CUSPCan.this.iRadarArray[0];
                                }
                                int i3 = bydata[5] & 255;
                                if (i3 == 1) {
                                    BaseCan.m_stBackRadarInfo[2] = (byte) M650CUSPCan.this.iRadarArray[1];
                                } else if (i3 == 2) {
                                    BaseCan.m_stBackRadarInfo[2] = (byte) M650CUSPCan.this.iRadarArray[4];
                                } else if (i3 == 3) {
                                    BaseCan.m_stBackRadarInfo[2] = (byte) M650CUSPCan.this.iRadarArray[7];
                                } else {
                                    BaseCan.m_stBackRadarInfo[2] = (byte) M650CUSPCan.this.iRadarArray[0];
                                }
                                int i4 = bydata[6] & 255;
                                if (i4 == 1) {
                                    BaseCan.m_stBackRadarInfo[3] = (byte) M650CUSPCan.this.iRadarArray[1];
                                } else if (i4 == 2) {
                                    BaseCan.m_stBackRadarInfo[3] = (byte) M650CUSPCan.this.iRadarArray[4];
                                } else if (i4 == 3) {
                                    BaseCan.m_stBackRadarInfo[3] = (byte) M650CUSPCan.this.iRadarArray[7];
                                } else {
                                    BaseCan.m_stBackRadarInfo[3] = (byte) M650CUSPCan.this.iRadarArray[0];
                                }
                            } else {
                                if (bydata[3] >= 0 && bydata[3] <= 8) {
                                    BaseCan.m_stBackRadarInfo[0] = (byte) M650CUSPCan.this.iRadarArray[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 8) {
                                    BaseCan.m_stBackRadarInfo[1] = (byte) M650CUSPCan.this.iRadarArray[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 8) {
                                    BaseCan.m_stBackRadarInfo[2] = (byte) M650CUSPCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 8) {
                                    BaseCan.m_stBackRadarInfo[3] = (byte) M650CUSPCan.this.iRadarArray[bydata[6]];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(M650CUSPCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(M650CUSPCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (M650CUSPCan.this.mCarType == 202 || M650CUSPCan.this.mCarType == 201 || M650CUSPCan.this.mCarType == 237 || M650CUSPCan.this.mCarType == 238 || M650CUSPCan.this.mCarType == 161 || M650CUSPCan.this.mCarType == 250 || M650CUSPCan.this.mCarType == 162) {
                                int i = bydata[3] & 255;
                                if (i == 1) {
                                    BaseCan.m_stHeadRadarInfo[0] = (byte) M650CUSPCan.this.iRadarArray[1];
                                } else if (i == 2) {
                                    BaseCan.m_stHeadRadarInfo[0] = (byte) M650CUSPCan.this.iRadarArray[4];
                                } else if (i == 3) {
                                    BaseCan.m_stHeadRadarInfo[0] = (byte) M650CUSPCan.this.iRadarArray[7];
                                } else {
                                    BaseCan.m_stHeadRadarInfo[0] = (byte) M650CUSPCan.this.iRadarArray[0];
                                }
                                int i2 = bydata[4] & 255;
                                if (i2 == 1) {
                                    BaseCan.m_stHeadRadarInfo[1] = (byte) M650CUSPCan.this.iRadarArray[1];
                                } else if (i2 == 2) {
                                    BaseCan.m_stHeadRadarInfo[1] = (byte) M650CUSPCan.this.iRadarArray[4];
                                } else if (i2 == 3) {
                                    BaseCan.m_stHeadRadarInfo[1] = (byte) M650CUSPCan.this.iRadarArray[7];
                                } else {
                                    BaseCan.m_stHeadRadarInfo[1] = (byte) M650CUSPCan.this.iRadarArray[0];
                                }
                                int i3 = bydata[5] & 255;
                                if (i3 == 1) {
                                    BaseCan.m_stHeadRadarInfo[2] = (byte) M650CUSPCan.this.iRadarArray[1];
                                } else if (i3 == 2) {
                                    BaseCan.m_stHeadRadarInfo[2] = (byte) M650CUSPCan.this.iRadarArray[4];
                                } else if (i3 == 3) {
                                    BaseCan.m_stHeadRadarInfo[2] = (byte) M650CUSPCan.this.iRadarArray[7];
                                } else {
                                    BaseCan.m_stHeadRadarInfo[2] = (byte) M650CUSPCan.this.iRadarArray[0];
                                }
                                int i4 = bydata[6] & 255;
                                if (i4 == 1) {
                                    BaseCan.m_stHeadRadarInfo[3] = (byte) M650CUSPCan.this.iRadarArray[1];
                                } else if (i4 == 2) {
                                    BaseCan.m_stHeadRadarInfo[3] = (byte) M650CUSPCan.this.iRadarArray[4];
                                } else if (i4 == 3) {
                                    BaseCan.m_stHeadRadarInfo[3] = (byte) M650CUSPCan.this.iRadarArray[7];
                                } else {
                                    BaseCan.m_stHeadRadarInfo[3] = (byte) M650CUSPCan.this.iRadarArray[0];
                                }
                            } else {
                                if (bydata[3] >= 0 && bydata[3] <= 8) {
                                    BaseCan.m_stHeadRadarInfo[0] = (byte) M650CUSPCan.this.iRadarArray[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 8) {
                                    BaseCan.m_stHeadRadarInfo[1] = (byte) M650CUSPCan.this.iRadarArray[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 8) {
                                    BaseCan.m_stHeadRadarInfo[2] = (byte) M650CUSPCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 8) {
                                    BaseCan.m_stHeadRadarInfo[3] = (byte) M650CUSPCan.this.iRadarArray[bydata[6]];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(M650CUSPCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 252);
                            if ((bydata[3] & 128) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 6);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6);
                            }
                            if ((bydata[3] & 64) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 7);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7);
                            }
                            if ((bydata[3] & 32) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 4);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4);
                            }
                            if ((bydata[3] & 16) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 5);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5);
                            }
                            if ((bydata[3] & 8) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 3);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3);
                            }
                            if ((bydata[3] & 1) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 2);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2);
                            }
                            Log.i(M650CUSPCan.TAG, "mbyDoorData: " + ((int) BaseCan.mbyDoorData));
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                M650CUSPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if (bydata.length > 4) {
                                M650CUSPCan.m_stBasicInfo.bRadarSwitch = (bydata[4] & 64) > 0;
                                if (bydata.length > 5) {
                                    M650CUSPCan.m_stBasicInfo.bQingxieye = (bydata[5] & 1) > 0;
                                    M650CUSPCan.m_stBasicInfo.bCleaningLiquidLow = (2 & bydata[5]) > 0;
                                    M650CUSPCan.m_stBasicInfo.bJingzhihuadong = (bydata[5] & 4) > 0;
                                }
                                M650CUSPCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            }
                        }

                        public void OnHandleXfyCarAirInfo(byte[] bydata) {
                            Log.i(M650CUSPCan.TAG, "OnHandleXfyCarAirInfo: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[8] & 255;
                            if (M650CUSPCan.this.iOusideTempOld != i) {
                                M650CUSPCan.this.iOusideTempOld = i;
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i - 40);
                                M650CUSPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            boolean z = false;
                            ArrayCopyUtil.arraycopy(bydata, 3, M650CUSPCan.mAirData, 0, 8);
                            if (!Arrays.equals(M650CUSPCan.mAirData, M650CUSPCan.mAirDataOld)) {
                                ArrayCopyUtil.arraycopy(M650CUSPCan.mAirData, 0, M650CUSPCan.mAirDataOld, 0, M650CUSPCan.mAirData.length);
                                z = true;
                            }
                            if (z) {
                                M650CUSPCan.this.mHandler.sendMessage(M650CUSPCan.this.mHandler.obtainMessage(4096, M650CUSPCan.mAirData));
                                EventUtils.sendBroadcast(M650CUSPCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", M650CUSPCan.mAirData);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 32767;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCan.BIT_ON((SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / EventUtils.CARTYPE_OULANDE_NEW_HI, 7);
                            } else {
                                iBIT_ON = i / EventUtils.CARTYPE_OULANDE_NEW_HI;
                            }
                            try {
                                if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null || !BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    return;
                                }
                                BaseCan.sendBroadcastCanDataExtra(M650CUSPCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            M650CUSPCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            M650CUSPCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) M650CUSPCan.this.iCarSpeed, M650CUSPCan.this.byEngineSpeedH, M650CUSPCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            M650CUSPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanWarningMessageCmd(byte[] bydata) {
                            Log.i(M650CUSPCan.TAG, "OnHandleCanWarningMessageCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 5) {
                                return;
                            }
                            StringBuffer stringBuffer = new StringBuffer();
                            for (int i = 0; i < (bydata.length - 4) / 2; i++) {
                                stringBuffer.append("\\u");
                                int i2 = i * 2;
                                int i3 = i2 + 3;
                                if ((bydata[i3] & 255) < 15) {
                                    stringBuffer.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                }
                                stringBuffer.append(Integer.toHexString(bydata[i3] & 255));
                                int i4 = i2 + 4;
                                if ((bydata[i4] & 255) < 15) {
                                    stringBuffer.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                }
                                stringBuffer.append(Integer.toHexString(bydata[i4] & 255));
                            }
                            Log.i(M650CUSPCan.TAG, "unicode Cmd:" + stringBuffer.toString());
                            Log.i(M650CUSPCan.TAG, "WarningMessage = " + M650CUSPCan.this.unicode2String(stringBuffer.toString()));
                            M650CUSPCan.this.showTipStrString(M650CUSPCan.this.unicode2String(stringBuffer.toString()));
                        }

                        public void OnHandleCanOriginalInstallStateCmd(byte[] bydata) {
                            Log.i(M650CUSPCan.TAG, "OnHandleCanOriginalInstallStateCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length >= 4 && M650CUSPCan.this.mCarType != 205) {
                                int i = bydata[3] & 255;
                                if (i == 1) {
                                    if (!M650CUSPCan.bOriginalStatus) {
                                        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) M650CUSPCan.this.mContext.getSystemService("activity")).getRunningTasks(1);
                                        if (runningTasks != null && runningTasks.size() > 0) {
                                            ComponentName componentName = runningTasks.get(0).topActivity;
                                            M650CUSPCan.this.mTopPackageName = componentName.getPackageName();
                                            M650CUSPCan.this.mTopClassName = componentName.getClassName();
                                        }
                                        Log.i(M650CUSPCan.TAG, "mTopPackageName = " + M650CUSPCan.this.mTopPackageName);
                                        Log.i(M650CUSPCan.TAG, "mTopClassName = " + M650CUSPCan.this.mTopClassName);
                                    }
                                    boolean unused = M650CUSPCan.bOriginalStatus = true;
                                    if (Build.VERSION.SDK_INT >= 25) {
                                        EventUtils.startActivityIfNotRuning(M650CUSPCan.this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                                    } else {
                                        EventUtils.startActivityIfNotRuning(M650CUSPCan.this.mContext, "com.szchoiceway.canbus", "com.szchoiceway.canbus.M650.M650KspMainActivity");
                                    }
                                }
                                if (i == 0) {
                                    if (M650CUSPCan.bOriginalStatus) {
                                        if (M650CUSPCan.this.mTopPackageName != null && M650CUSPCan.this.mTopClassName != null && M650CUSPCan.this.mTopPackageName.length() > 0 && M650CUSPCan.this.mTopClassName.length() > 0) {
                                            EventUtils.startActivityIfNotRuning(M650CUSPCan.this.mContext, M650CUSPCan.this.mTopPackageName, M650CUSPCan.this.mTopClassName);
                                        }
                                    } else {
                                        EventUtils.startActivityIfNotRuning(M650CUSPCan.this.mContext, "com.szchoiceway.musicplayer", "com.szchoiceway.musicplayer.MainActivity");
                                    }
                                    M650CUSPCan.this.mTopPackageName = "";
                                    M650CUSPCan.this.mTopClassName = "";
                                    boolean unused2 = M650CUSPCan.bOriginalStatus = false;
                                }
                            }
                        }

                        public void OnHandleCanOriginalWarningInfoCmd(byte[] bydata) {
                            Log.i(M650CUSPCan.TAG, "OnHandleCanOriginalWarningInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 4) {
                                return;
                            }
                            M650CUSPCan.this.iWarningIconCode = bydata[3] & 255;
                            if ((bydata[4] & 255) == 1) {
                                M650CUSPCan.this.bIconShowsStatus = true;
                            } else {
                                M650CUSPCan.this.bIconShowsStatus = false;
                            }
                            M650CUSPCan.this.mHandler.sendEmptyMessage(4152);
                        }

                        public void OnHandleCanFuelInfoCmd(byte[] bydata) {
                            Log.i(M650CUSPCan.TAG, "OnHandleCanFuelInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 6) {
                                return;
                            }
                            M650CUSPCan.m_stBasicInfo.iMileagemay = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[3] & 255);
                            M650CUSPCan.m_stBasicInfo.iAveragefuelconsumption = bydata[5] & 255;
                            M650CUSPCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleAmplifierCmd(byte[] bydata) {
                            Intent intent = new Intent(EventUtils.CAR_AMPLIFIER_EVT);
                            intent.putExtra(EventUtils.CAR_AMPLIFIER_EVT_TRA, bydata);
                            M650CUSPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    public void SendCmdLstToAirCanbus(byte[] czData) {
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
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            if (this.mCarType == 45 || this.mCarType == 46 || this.mCarType == 202 || this.mCarType == 201 || this.mCarType == 237 || this.mCarType == 238 || this.mCarType == 161 || this.mCarType == 250 || this.mCarType == 162 || this.mCarType == 247 || this.mCarType == 248 || this.mCarType == 127 || this.mCarType == 126) {
                bArr = new byte[length + 2];
                bArr[0] = 13;
                bArr[1] = 8;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 2, length);
            } else {
                bArr = new byte[length + 1];
                bArr[0] = 48;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, length);
            }
            mApp.getEvtService().sendCanbusData(bArr);
            mApp.setOutputData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendQToCan(byte byCmd) {
        byte[] bArr = {-109, 2, 52, 0};
        bArr[2] = byCmd;
        SendCmdLstToAirCanbus(bArr);
    }

    private void initCarAirWnd() {
        if (this.mCarType == 46) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_yema_air_hi_cusp);
        } else if (this.mCarType == 45) {
            if (this.mLogoType == 163) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_yema_air_hi_cusp);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_yema_air_low_cusp);
            }
        } else if (this.mCarType == 247) {
            if (this.mAirSupplierID == 11) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_gmc_old_xbs);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_gmc_old);
            }
        } else if (this.mCarType == 248 && this.mAirSupplierID == 11) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_escalade_old_xbs);
        } else if (this.mCarType == 126 || this.mCarType == 127) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_pajro_ksp);
        } else if (this.mCarType == 162 || ((this.mTaurusYear == 0 && this.mCarType == 202) || (this.mExpditionYear == 0 && this.mCarType == 238))) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_f150_air_hi);
        } else if ((this.mF150Year == 0 && this.mCarType == 161) || (this.mExpditionYear == 0 && this.mCarType == 237)) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_f150_air_lo_seat_hot);
        } else if (this.mCarType == 250 || this.mCarType == 161 || (this.mTaurusYear == 0 && this.mCarType == 201)) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_f150_air_lo);
        } else if (this.mCarType == 202 || this.mCarType == 201 || this.mCarType == 238 || this.mCarType == 237) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_taurus_air_hi);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_m650_hi);
        }
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.registerReceiver();
            this.mCarAirClickWithVoice.initCarAirKey(this.mCarAirView);
        }
        initQijunView();
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    private void initQijunView() {
        Log.i(TAG, "initQijunView");
        if (this.mCarAirView == null) {
            return;
        }
        this.mlytHighLanderRearAir = (RelativeLayout) this.mCarAirView.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnManIcon, R.id.btnExitRearAir, R.id.btnRearAir, R.id.btnFWndFront, R.id.btnHuafen, R.id.btnAirRest, R.id.btnRearLock, R.id.btnRearManIcon, R.id.btnRearFWndDefrost, R.id.btnRearFanMid, R.id.btnRearFanDown, R.id.btnRear, R.id.btnRearPower, R.id.btnRearRearLock, R.id.btnWheelHot, R.id.btnRearAuto, R.id.btnRearAC, R.id.btnAux, R.id.btnLeftSeatBackHot, R.id.btnRightSeatBackHot};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearRightAirSub, R.id.btnRearRightAirAdd, R.id.btnRearLeftAirSub, R.id.btnRearLeftAirAdd, R.id.btnRearFanAdd, R.id.btnRearFanSub};
        for (int i = 0; i < 35; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mVWClickEvt);
            }
        }
        for (int i2 = 0; i2 < 12; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mVWClickEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    private void initCarIconWarningWnd() {
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        this.mWidth = this.wm.getDefaultDisplay().getWidth();
        this.mHeight = this.wm.getDefaultDisplay().getHeight() - this.mSystemTitleHeight;
        this.wmCarWarningIconParams.type = 2003;
        this.wmCarWarningIconParams.format = 1;
        this.wmCarWarningIconParams.flags = EventUtils.CARTYPE_LC70_LC76;
        this.wmCarWarningIconParams.gravity = 51;
        this.wmCarWarningIconParams.x = EventUtils.CARTYPE_INFINITE_QX70;
        this.wmCarWarningIconParams.width = 247;
        this.wmCarWarningIconParams.height = EventUtils.CARTYPE_OLD_HUANGGUAN_HI_LEFT;
        this.wmCarWarningIconParams.y = this.mSystemTitleHeight + EventUtils.CARTYPE_RAV4;
        if (this.wm.getDefaultDisplay().getHeight() == 1645) {
            this.wmCarWarningIconParams.x = 416;
            this.wmCarWarningIconParams.width = 247;
            this.wmCarWarningIconParams.height = EventUtils.CARTYPE_OLD_HUANGGUAN_HI_LEFT;
            this.wmCarWarningIconParams.y = this.mSystemTitleHeight + EventUtils.CARTYPE_RAV4;
        }
        View viewInflate = View.inflate(this.mContext, R.layout.activity_car_warning_info_m650, null);
        this.mCarWarningIconView = viewInflate;
        if (viewInflate != null) {
            this.ImgCarWarningIcon = (ImageView) viewInflate.findViewById(R.id.ImgCarWarningIcon);
        }
    }

    class VWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        VWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (M650CUSPCan.this.mBtnDelLongClick != null) {
                    M650CUSPCan.this.mBtnDelLongClick.exitThread();
                    M650CUSPCan.this.mBtnDelLongClick = null;
                }
                M650CUSPCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                M650CUSPCan.this.mBtnDelLongClick.setView(v, this, this);
                M650CUSPCan.this.mBtnDelLongClick.start();
                M650CUSPCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (M650CUSPCan.this.mBtnDelLongClick != null) {
                return M650CUSPCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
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
                    M650CUSPCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    M650CUSPCan.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    M650CUSPCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnAux /* -1609955023 */:
                    M650CUSPCan.this.sendVWAirKey(50);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    M650CUSPCan.this.sendVWAirKey(35);
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    M650CUSPCan.this.sendVWAirKey(30);
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    M650CUSPCan.this.sendVWAirKey(32);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    M650CUSPCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (M650CUSPCan.this.mlytHighLanderRearAir != null) {
                        if (M650CUSPCan.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            M650CUSPCan.this.WgtSetShowHide(R.id.btnRearAir, false);
                            M650CUSPCan.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                            M650CUSPCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            M650CUSPCan.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            M650CUSPCan.this.WgtSetShowHide(R.id.btnRearAir, true);
                            M650CUSPCan.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                            M650CUSPCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            M650CUSPCan.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    M650CUSPCan.this.sendVWAirKey(32);
                    break;
                case R.id.btnFWndFront /* -1609954825 */:
                    M650CUSPCan.this.sendVWAirKey(3);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    M650CUSPCan.this.sendVWAirKey(38);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    M650CUSPCan.this.sendVWAirKey(20);
                    M650CUSPCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    M650CUSPCan.this.sendVWAirKey(31);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    M650CUSPCan.this.sendVWAirKey(29);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    M650CUSPCan.this.sendVWAirKey(21);
                    M650CUSPCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    M650CUSPCan.this.sendVWAirKey(15);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (M650CUSPCan.this.mCarType != 45 && M650CUSPCan.this.mCarType != 46) {
                        M650CUSPCan.this.sendVWAirKey(9);
                    } else if (SystemClock.elapsedRealtime() - M650CUSPCan.mCurTick > 500) {
                        long unused = M650CUSPCan.mCurTick = SystemClock.elapsedRealtime();
                        if (M650CUSPCan.this.iLeftTempVal < 60) {
                            M650CUSPCan.this.sendVWAirKey(9);
                        }
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    M650CUSPCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatBackHot /* -1609954732 */:
                    M650CUSPCan.this.sendVWAirKey(52);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    if (M650CUSPCan.this.mCarType == 248 || M650CUSPCan.this.mAirSupplierID == 11) {
                        M650CUSPCan.this.sendVWAirKey(54);
                    } else {
                        M650CUSPCan.this.sendVWAirKey(53);
                    }
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    M650CUSPCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    M650CUSPCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnMode /* -1609954699 */:
                    M650CUSPCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    M650CUSPCan.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    M650CUSPCan.this.sendVWAirKey(4);
                    break;
                case R.id.btnRear /* -1609954539 */:
                    M650CUSPCan.this.sendVWAirKey(48);
                    break;
                case R.id.btnRearAC /* -1609954538 */:
                    M650CUSPCan.this.sendVWAirKey(48);
                    break;
                case R.id.btnRearAuto /* -1609954536 */:
                    M650CUSPCan.this.sendVWRearAirKey(9, 1);
                    M650CUSPCan.this.sendVWRearAirKey(9, 0);
                    break;
                case R.id.btnRearFWndDefrost /* -1609954532 */:
                    M650CUSPCan.this.sendVWRearAirKey(8, 1);
                    M650CUSPCan.this.sendVWRearAirKey(8, 0);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    M650CUSPCan.this.sendVWRearAirKey(2, 1);
                    M650CUSPCan.this.sendVWRearAirKey(2, 0);
                    break;
                case R.id.btnRearFanDown /* -1609954530 */:
                    M650CUSPCan.this.sendVWRearAirKey(7, 1);
                    M650CUSPCan.this.sendVWRearAirKey(7, 0);
                    break;
                case R.id.btnRearFanMid /* -1609954529 */:
                    M650CUSPCan.this.sendVWRearAirKey(5, 1);
                    M650CUSPCan.this.sendVWRearAirKey(5, 0);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    M650CUSPCan.this.sendVWRearAirKey(3, 1);
                    M650CUSPCan.this.sendVWRearAirKey(3, 0);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    M650CUSPCan.this.sendVWRearAirKey(0, 1);
                    M650CUSPCan.this.sendVWRearAirKey(0, 0);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    M650CUSPCan.this.sendVWRearAirKey(1, 1);
                    M650CUSPCan.this.sendVWRearAirKey(1, 0);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    M650CUSPCan.this.sendVWAirKey(37);
                    break;
                case R.id.btnRearManIcon /* -1609954521 */:
                    M650CUSPCan.this.sendVWRearAirKey(4, 1);
                    M650CUSPCan.this.sendVWRearAirKey(4, 0);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    M650CUSPCan.this.sendVWRearAirKey(11, 1);
                    M650CUSPCan.this.sendVWRearAirKey(11, 0);
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    M650CUSPCan.this.sendVWRearAirKey(12, 1);
                    M650CUSPCan.this.sendVWRearAirKey(12, 0);
                    break;
                case R.id.btnRearRightAirAdd /* -1609954513 */:
                    M650CUSPCan.this.sendVWRearAirKey(0, 1);
                    M650CUSPCan.this.sendVWRearAirKey(0, 0);
                    break;
                case R.id.btnRearRightAirSub /* -1609954512 */:
                    M650CUSPCan.this.sendVWRearAirKey(1, 1);
                    M650CUSPCan.this.sendVWRearAirKey(1, 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (M650CUSPCan.this.mCarType == 161 || M650CUSPCan.this.mCarType == 250 || ((M650CUSPCan.this.mTaurusYear == 0 && M650CUSPCan.this.mCarType == 201) || (M650CUSPCan.this.mExpditionYear == 0 && M650CUSPCan.this.mCarType == 237))) {
                        M650CUSPCan.this.sendVWAirKey(9);
                    } else if (M650CUSPCan.this.mCarType != 45 && M650CUSPCan.this.mCarType != 46) {
                        M650CUSPCan.this.sendVWAirKey(11);
                    } else if (SystemClock.elapsedRealtime() - M650CUSPCan.mCurTick > 500) {
                        long unused2 = M650CUSPCan.mCurTick = SystemClock.elapsedRealtime();
                        if (M650CUSPCan.this.iRightTempVal < 60) {
                            M650CUSPCan.this.sendVWAirKey(11);
                        }
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (M650CUSPCan.this.mCarType == 161 || M650CUSPCan.this.mCarType == 250 || ((M650CUSPCan.this.mTaurusYear == 0 && M650CUSPCan.this.mCarType == 201) || (M650CUSPCan.this.mExpditionYear == 0 && M650CUSPCan.this.mCarType == 237))) {
                        M650CUSPCan.this.sendVWAirKey(10);
                    } else {
                        M650CUSPCan.this.sendVWAirKey(12);
                    }
                    break;
                case R.id.btnRightSeatBackHot /* -1609954471 */:
                    M650CUSPCan.this.sendVWAirKey(53);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    if (M650CUSPCan.this.mCarType == 248 || M650CUSPCan.this.mAirSupplierID == 11) {
                        M650CUSPCan.this.sendVWAirKey(55);
                    } else {
                        M650CUSPCan.this.sendVWAirKey(54);
                    }
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    M650CUSPCan.this.sendVWAirKey(14);
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    M650CUSPCan.this.sendVWAirKey(52);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            byte[] bArr = {-58, 2, -84, 1};
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[3] = 40;
                    M650CUSPCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[3] = 39;
                    M650CUSPCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[3] = 36;
                    M650CUSPCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[3] = 35;
                    M650CUSPCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[3] = 38;
                    M650CUSPCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[3] = 37;
                    M650CUSPCan.this.SendCmdLstToCanbus(bArr);
                    break;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshRearAir() {
        Button button = this.mBtnRearAir;
        if (button != null) {
            button.setVisibility(0);
        }
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvRearLeftTemp);
        if (textView != null) {
            textView.setText(this.mCarAirState.m_byRearLeftTemp);
        }
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRearRightTemp);
        if (textView2 != null) {
            textView2.setText(this.mCarAirState.m_byRearRighTemp);
        }
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        setAirBtnColor(R.id.btnRearFWndDefrost, this.mCarAirState.bRearFunDirectHead);
        setVWAirRearFanLvl(this.mCarAirState.byRearFunStrength);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnRearRearLock, this.mCarAirState.bRearRearLock);
        setAirBtnColor(R.id.btnRearAuto, this.mCarAirState.bRearAutoOn);
    }

    public void refreshCamryAirInfor(byte[] bydata) {
        String strLoadTempText;
        String strLoadTempText2;
        if (bydata == null || bydata.length <= 0) {
            return;
        }
        int i = bydata[0] & 255;
        this.iLeftTempVal = i;
        if (i == 0 || i == 255) {
            strLoadTempText = "";
        } else if (i == 16) {
            strLoadTempText = this.mContext.getString(R.string.lbl_lo);
        } else if (i == 80) {
            strLoadTempText = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i2 = i * 5;
            strLoadTempText = Integer.toString(i2 / 10) + "." + Integer.toString(i2 % 10) + "°C";
        }
        if (mApp != null) {
            strLoadTempText = EventUtils.LoadTempText(mApp.getApplicationContext(), strLoadTempText, this.mbTmpUnitC);
        }
        this.mCarAirState.m_byLeftTemp = strLoadTempText;
        int i3 = bydata[1] & 255;
        this.iRightTempVal = i3;
        if (i3 == 0 || i3 == 255) {
            strLoadTempText2 = "";
        } else if (i3 == 16) {
            strLoadTempText2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i3 == 80) {
            strLoadTempText2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i4 = i3 * 5;
            strLoadTempText2 = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
        }
        if (mApp != null) {
            strLoadTempText2 = EventUtils.LoadTempText(mApp.getApplicationContext(), strLoadTempText2, this.mbTmpUnitC);
        }
        if (this.mCarType != 161 && this.mCarType != 250 && ((this.mTaurusYear != 0 || this.mCarType != 201) && (this.mExpditionYear != 0 || this.mCarType != 237))) {
            strLoadTempText = strLoadTempText2;
        }
        this.mCarAirState.m_byRighTemp = strLoadTempText;
        int i5 = bydata[2] & 15;
        this.mCarAirState.byFunStrength = i5;
        if (this.mCarType == 205) {
            if (this.mProvider.getRecordInteger("Sys_CarInfor_ID", 0) == 0) {
                this.mCarAirState.byMaxFunStrengthStall = 4;
            }
        } else if (this.mCarType == 202 || this.mCarType == 201 || this.mCarType == 237 || this.mCarType == 238) {
            this.mCarAirState.byMaxFunStrengthStall = 7;
        } else if ((this.mCarType == 247 || this.mCarType == 248) && this.mAirSupplierID == 11) {
            if (this.mCarType == 248) {
                this.mCarAirState.byMaxFunStrengthStall = 6;
            } else {
                this.mCarAirState.byMaxFunStrengthStall = 8;
            }
            if (i5 == 15) {
                this.mCarAirState.bFunStrengthAuto = true;
            } else {
                this.mCarAirState.bFunStrengthAuto = false;
            }
        }
        if (i5 > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
            this.mCarAirState.m_byLeftTemp = "";
            this.mCarAirState.m_byRighTemp = "";
        }
        switch (((bydata[2] & 240) >> 4) & 255) {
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
        this.mCarAirState.byLeftColdLevel = (bydata[3] & 12) >> 2;
        this.mCarAirState.byRightColdLevel = (bydata[3] >> 6) & 3;
        if ((bydata[3] & 4) > 0) {
            this.mCarAirState.bRearLock = true;
        } else {
            this.mCarAirState.bRearLock = false;
        }
        if (this.mLogoType == 207 || this.mLogoType == 206 || this.mLogoType == 205) {
            if ((bydata[3] & 4) > 0) {
                this.mCarAirState.bRearAcOn = true;
            } else {
                this.mCarAirState.bRearAcOn = false;
            }
        }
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
            this.mCarAirState.bDualOn = true;
        } else {
            this.mCarAirState.bDualOn = false;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bAcMax = true;
        } else {
            this.mCarAirState.bAcMax = false;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bHuaFenOn = true;
        } else {
            this.mCarAirState.bHuaFenOn = false;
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
        if ((bydata[4] & 32) > 0) {
            this.mCarAirState.bFrontHotOn = true;
        } else {
            this.mCarAirState.bFrontHotOn = false;
        }
        Log.i(TAG, "GetstCarAirStruct.chkCarInnerLoop: " + (bydata[7] & 8));
        if ((bydata[4] & 8) > 0) {
            this.mCarAirState.bOutCircleOn = true;
        } else {
            this.mCarAirState.bOutCircleOn = false;
        }
        if (bydata.length > 6) {
            byte b = bydata[6];
            byte b2 = bydata[6];
            if ((bydata[6] & 4) > 0) {
                this.mCarAirState.bAux = true;
            } else {
                this.mCarAirState.bAux = false;
            }
            if ((bydata[6] & 32) > 0) {
                this.mCarAirState.bWheelHeat = true;
            } else {
                this.mCarAirState.bWheelHeat = false;
            }
            if (this.mCarType == 248 || this.mAirSupplierID == 11) {
                this.mCarAirState.iLeftSeatBackHot = (bydata[3] >> 2) & 3;
                this.mCarAirState.iRightSeatBackHot = (bydata[3] >> 6) & 3;
                this.mCarAirState.byLeftColdLevel = (bydata[6] >> 4) & 3;
                this.mCarAirState.byRightColdLevel = (bydata[6] >> 6) & 3;
            }
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        if (mApp != null) {
            mApp.getApplicationContext().sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCanAirInfo() {
        boolean z;
        Log.i(TAG, "******OnRefreshCanAirInfo*****");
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
        setVWAirFanLvl(this.mCarAirState.byFunStrength);
        if (this.mCarAirState.bFanAuto) {
            setVWAirFanLvl(0);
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
            if ((i == 1 || i == 2 || i == 3 || i == 4) && textView != null) {
                textView.setText("" + i);
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 != 0) {
            if ((i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) && textView2 != null) {
                textView2.setText("" + i2);
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        int i3 = this.mCarAirState.byLeftColdLevel;
        setAirBtnColor(R.id.btnLeftSeatCold, this.mCarAirState.byLeftColdLevel > 0);
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i3 != 0) {
            if ((i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) && textView3 != null) {
                textView3.setText("" + i3);
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        int i4 = this.mCarAirState.byRightColdLevel;
        setAirBtnColor(R.id.btnRightSeatCold, this.mCarAirState.byRightColdLevel > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i4 != 0) {
            if ((i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4) && textView4 != null) {
                textView4.setText("" + i4);
            }
        } else if (textView4 != null) {
            textView4.setText("");
        }
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnRearAC, this.mCarAirState.bRearAcOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnHuafen, this.mCarAirState.bHuaFenOn);
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnFWndFront, this.mCarAirState.bFrontHotOn);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAux, this.mCarAirState.bAux);
        setAirBtnColor(R.id.btnWheelHot, this.mCarAirState.bWheelHeat);
        int i5 = this.mCarAirState.iLeftSeatBackHot;
        setAirBtnColor(R.id.btnLeftSeatBackHot, this.mCarAirState.iLeftSeatBackHot > 0);
        TextView textView5 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatBackHot);
        if (i5 != 0) {
            if ((i5 == 1 || i5 == 2 || i5 == 3) && textView5 != null) {
                textView5.setText("" + i5);
            }
        } else if (textView5 != null) {
            textView5.setText("");
        }
        int i6 = this.mCarAirState.iRightSeatBackHot;
        setAirBtnColor(R.id.btnRightSeatBackHot, this.mCarAirState.iRightSeatBackHot > 0);
        TextView textView6 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatBackHot);
        if (i6 == 0) {
            if (textView6 != null) {
                textView6.setText("");
            }
        } else if ((i6 == 1 || i6 == 2 || i6 == 3) && textView6 != null) {
            textView6.setText("" + i6);
        }
    }

    private void setVWAirFanLvl(int level) {
        HorizonSeekBar horizonSeekBar;
        if (this.mCarAirView == null || (horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel)) == null) {
            return;
        }
        if (this.mCarType == 205) {
            if (this.mProvider.getRecordInteger("Sys_CarInfor_ID", 0) == 0) {
                horizonSeekBar.setMax(4);
                if (level > 4) {
                    level = 4;
                }
            }
        } else if ((this.mCarType == 247 || this.mCarType == 248) && this.mAirSupplierID == 11) {
            if (this.mCarType == 248) {
                horizonSeekBar.setMax(6);
            } else {
                horizonSeekBar.setMax(8);
            }
        }
        if (level >= 9 || this.mCarAirState.bFunStrengthAuto) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    private void setVWAirRearFanLvl(int level) {
        if (this.mCarAirView == null) {
            return;
        }
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbRearAirLevel);
        Log.i(TAG, "setRearLeftAirFanLevel: ");
        if (horizonSeekBar == null) {
            return;
        }
        if (this.mCarType == 205) {
            if (horizonSeekBar != null) {
                horizonSeekBar.setMax(4);
            }
        } else if ((this.mCarType == 202 || this.mCarType == 201 || this.mCarType == 237 || this.mCarType == 238) && horizonSeekBar != null) {
            horizonSeekBar.setMax(8);
        }
        if (level < 0) {
            level = 0;
        }
        int i = level <= 8 ? level : 8;
        if (i == 9) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + i);
        }
        horizonSeekBar.setProgress(i);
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

    public void showTipStrString(String str) {
        Toast toast = this.mTip;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText(this.mContext, str, 1);
        this.mTip = toastMakeText;
        LinearLayout linearLayout = (LinearLayout) toastMakeText.getView();
        linearLayout.setPadding(50, 50, 50, 50);
        linearLayout.setBackgroundColor(Color.parseColor("#494949"));
        TextView textView = (TextView) this.mTip.getView().findViewById(android.R.id.message);
        textView.setTextColor(InputDeviceCompat.SOURCE_ANY);
        textView.setTextSize(38.0f);
        WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
        int height = windowManager != null ? windowManager.getDefaultDisplay().getHeight() / 4 : 50;
        if (this.mProvider.getRecordBoolean("Sys_Wnd_In_Top", true)) {
            this.mTip.setGravity(48, 0, height - 50);
        } else {
            this.mTip.setGravity(48, 0, ((int) (((double) height) * 2.5d)) - 50);
        }
        this.mTip.show();
    }

    public String unicode2String(String unicode) {
        StringBuffer stringBuffer = new StringBuffer();
        String[] strArrSplit = unicode.split("\\\\u");
        for (int i = 1; i < strArrSplit.length; i++) {
            stringBuffer.append((char) Integer.parseInt(strArrSplit[i], 16));
        }
        return stringBuffer.toString();
    }

    public void sendKspM650NotifyNaviSound(boolean z) {
        SendCmdLstToAirCanbus(new byte[]{-112, 1, z ? (byte) 1 : (byte) 0});
    }

    public void sendKspM650AuxStatus(boolean z) {
        SendCmdLstToAirCanbus(new byte[]{-111, 1, z ? (byte) 1 : (byte) 0});
    }

    public void sendKspM650BTStatus(boolean z) {
        SendCmdLstToAirCanbus(new byte[]{-110, 1, z ? (byte) 1 : (byte) 0});
    }

    public void OnStartActivity() {
        if (this.mCarType == 205) {
            EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.M650KSP_OIL_CONSOLE_CLASS_NAME);
            return;
        }
        if (this.mCarType == 247 || this.mCarType == 248 || this.mCarType == 127 || this.mCarType == 126) {
            EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.GMC_AMP_CONSOLE_CLASS_NAME);
            return;
        }
        if (this.mCarType != 162 && this.mCarType != 250 && this.mCarType != 161) {
            if (this.mAirSupplierID != 15) {
                return;
            }
            if (this.mTaurusYear != 0 || (this.mCarType != 202 && this.mCarType != 201)) {
                if (this.mExpditionYear != 0) {
                    return;
                }
                if (this.mCarType != 237 && this.mCarType != 238) {
                    return;
                }
            }
        }
        EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.CUSP_F150_SET_CLASS_NAME);
    }

    public boolean isLunarSetting() {
        String languageEnv = getLanguageEnv();
        if (languageEnv != null) {
            return languageEnv.trim().equals("zh-CN") || languageEnv.trim().equals("zh-TW");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getLanguageEnv() {
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        String lowerCase = locale.getCountry().toLowerCase();
        if ("zh".equals(language)) {
            if ("cn".equals(lowerCase)) {
                return "zh-CN";
            }
            return "tw".equals(lowerCase) ? "zh-TW" : language;
        }
        if ("en".equals(language)) {
            return "en";
        }
        if (!"pt".equals(language)) {
            return language;
        }
        if ("br".equals(lowerCase)) {
            return "pt-BR";
        }
        return "pt".equals(lowerCase) ? "pt-PT" : language;
    }

    public void sendSysRTCTimerToCan() {
        Calendar calendar = Calendar.getInstance();
        byte[] bArr = {-14, 3, 0, 0, 0};
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[2] = (byte) calendar.get(11);
        } else {
            int i = calendar.get(10);
            if (i == 0) {
                i = 12;
            }
            bArr[2] = (byte) i;
        }
        bArr[3] = (byte) calendar.get(12);
        bArr[4] = (byte) calendar.get(13);
        SendCmdLstToCanbus(bArr);
    }

    public void LoadCanSndSet() {
        if (this.mProvider != null) {
            int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            int recordInteger2 = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 10);
            int recordInteger3 = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 10);
            int recordInteger4 = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 9);
            int recordInteger5 = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 9);
            int recordInteger6 = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 9);
            int recordInteger7 = this.mProvider.getRecordInteger(SysProviderOpt.SET_BYSPEED_CAN, 0);
            int recordInteger8 = this.mProvider.getRecordInteger(SysProviderOpt.SET_SURROUND_SOUND_CAN, 0);
            boolean recordBoolean = this.mProvider.getRecordBoolean(SysProviderOpt.SET_BOSE_CENTERPOINT_CAN, false);
            boolean recordBoolean2 = this.mProvider.getRecordBoolean(SysProviderOpt.SET_DRIVERS_FIELD_CAN, false);
            boolean recordBoolean3 = this.mProvider.getRecordBoolean(SysProviderOpt.SET_REAR_SOUND_FIELD_CAN, false);
            boolean recordBoolean4 = this.mProvider.getRecordBoolean(SysProviderOpt.SET_NORMAL_SOUND_FIELD_CAN, false);
            boolean recordBoolean5 = this.mProvider.getRecordBoolean(SysProviderOpt.SET_REAR_SEAT_AUDIO_CAN, false);
            byte[] bArr = {EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 33, 0};
            bArr[2] = 33;
            bArr[3] = (byte) recordInteger;
            SendCmdLstToCanbus(bArr);
            bArr[2] = 34;
            bArr[3] = (byte) recordInteger4;
            SendCmdLstToCanbus(bArr);
            bArr[2] = 35;
            bArr[3] = (byte) recordInteger6;
            SendCmdLstToCanbus(bArr);
            bArr[2] = 36;
            bArr[3] = (byte) recordInteger2;
            SendCmdLstToCanbus(bArr);
            bArr[2] = 37;
            bArr[3] = (byte) recordInteger3;
            SendCmdLstToCanbus(bArr);
            bArr[2] = 38;
            bArr[3] = (byte) recordInteger7;
            SendCmdLstToCanbus(bArr);
            bArr[2] = 39;
            bArr[3] = recordBoolean ? (byte) 1 : (byte) 0;
            SendCmdLstToCanbus(bArr);
            bArr[2] = 40;
            bArr[3] = (byte) recordInteger8;
            SendCmdLstToCanbus(bArr);
            bArr[2] = 41;
            bArr[3] = recordBoolean2 ? (byte) 1 : (byte) 0;
            SendCmdLstToCanbus(bArr);
            bArr[2] = 42;
            bArr[3] = (byte) recordInteger5;
            SendCmdLstToCanbus(bArr);
            bArr[2] = 43;
            bArr[3] = recordBoolean3 ? (byte) 1 : (byte) 0;
            SendCmdLstToCanbus(bArr);
            bArr[2] = 44;
            bArr[3] = recordBoolean4 ? (byte) 1 : (byte) 0;
            SendCmdLstToCanbus(bArr);
            bArr[2] = 45;
            bArr[3] = recordBoolean5 ? (byte) 1 : (byte) 0;
            SendCmdLstToCanbus(bArr);
        }
    }
}
