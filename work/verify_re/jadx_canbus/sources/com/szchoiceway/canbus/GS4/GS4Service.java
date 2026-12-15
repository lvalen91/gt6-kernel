package com.szchoiceway.canbus.GS4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.M650.M650CUSPCan;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Calendar;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class GS4Service extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 16;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 50;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_ENERGY_FLOW_INFO_CMD = 109;
    public static final byte CAN_CAR_ENERGY_RECOVERY_GRADE_INFO_CMD = 107;
    public static final byte CAN_CAR_RESERVE_CHARGING_INFO_CMD = 108;
    public static final byte CAN_CAR_SOS_INFO_CMD = 81;
    public static final byte CAN_CAR_SPEEDANDROUNDSPEED_INFO_CMD = 65;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 106;
    public static final byte CAN_CAR_START_TIME_INFO_CMD = 110;
    public static final byte CAN_CAR_TPMS_INFO_CMD = -46;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 51;
    public static final byte CAN_KEY_CMD = 18;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 103;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 82;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 104;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_KEY_CMD = 80;
    public static final byte CAN_WHEEL_TRACK_CMD = 49;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final String TAG = "GS4Service";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_CONNECT_SRV = 4103;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private static final int WHAT_SOS_CONNECT = 4360;
    private static final int WHAT_SOS_END = 4361;
    public int[] iRadarArray;
    private BnrCamryClickEvent mBnrCamryEvt;
    private int mCarSideAssistSysSeCurity;
    private Context mContext;
    private int mFrontRadarVol;
    private View mHLMsgView;
    private Handler mHandler;
    private boolean mIsHLMsgShow;
    private ICallbackfn.Stub mModeCallback;
    protected SysInforModule mModel;
    private int mOldState;
    private int mState;
    private int mTime;
    private TextView mTvConnectState;
    private TextView mTvConnectTime;
    private TextView mTvSpeakingState;
    private int mU6LeftRightSigh;
    private int mU6ShowSpeed;
    private VWClickEvent mVWClickEvt;
    private WindowManager.LayoutParams wmHLMsgParams;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static byte[] mAirDataold = new byte[9];
    private static boolean mVWAirkeyState = true;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    static /* synthetic */ int access$908(GS4Service gS4Service) {
        int i = gS4Service.mTime;
        gS4Service.mTime = i + 1;
        return i;
    }

    public GS4Service(Context context) {
        super(context);
        this.mContext = null;
        this.mVWClickEvt = new VWClickEvent();
        this.mModel = new SysInforModule();
        this.iRadarArray = new int[6];
        this.mBnrCamryEvt = new BnrCamryClickEvent();
        this.mU6ShowSpeed = 1;
        this.mFrontRadarVol = 1;
        this.mCarSideAssistSysSeCurity = 1;
        this.mU6LeftRightSigh = 0;
        this.wmHLMsgParams = new WindowManager.LayoutParams();
        this.mHLMsgView = null;
        this.mIsHLMsgShow = false;
        this.mTvSpeakingState = null;
        this.mTvConnectState = null;
        this.mTvConnectTime = null;
        this.mTime = 0;
        this.mState = 0;
        this.mOldState = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.GS4.GS4Service.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    if (messageObtainMessage.arg2 == 1) {
                        GS4Service.this.sendBuickCarKey(msg.arg1, (byte) 2);
                    } else {
                        GS4Service.this.sendBuickAirkey(msg.arg1, (byte) 2);
                    }
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                    return;
                }
                if (i == 4102) {
                    GS4Service.this.updateCarAirWnd();
                    return;
                }
                if (i == 4096) {
                    if (GS4Service.this.mAirSupplierID == 1 || GS4Service.this.mAirSupplierID == 2) {
                        Log.i(GS4Service.TAG, "mCarAirState.byLeftAQSLevel 0 = " + GS4Service.this.mCarAirState.byLeftAQSLevel);
                        GS4Service.this.OnRefreshCanAirInfo();
                        return;
                    }
                    if (GS4Service.this.mLogoType == 305) {
                        byte[] bArr = (byte[]) msg.obj;
                        if (bArr == null) {
                            GS4Service.this.OnRefreshYage7CanAirInfo();
                            return;
                        } else {
                            GS4Service.this.OnHandleCytCarAirInfo(bArr);
                            GS4Service.this.OnRefreshYage7CanAirInfo();
                            return;
                        }
                    }
                    byte[] bArr2 = (byte[]) msg.obj;
                    if (bArr2 == null) {
                        GS4Service.this.refreshCamryAirInfor();
                        return;
                    } else {
                        GS4Service.this.OnHandleCytCarAirInfo(bArr2);
                        GS4Service.this.refreshCamryAirInfor();
                        return;
                    }
                }
                if (i == 4097) {
                    Log.i(GS4Service.TAG, "WHAT_AUTO_EXIT");
                    GS4Service.this.hideCarAirWnd();
                    return;
                }
                if (i == 4099) {
                    GS4Service.this.showCarAirWnd();
                    return;
                }
                if (i == 4100) {
                    GS4Service.this.checkTopActivtyChange();
                    return;
                }
                if (i == GS4Service.WHAT_SOS_CONNECT) {
                    GS4Service.this.showHLMsgWnd();
                    StringBuffer stringBuffer = new StringBuffer();
                    if (GS4Service.this.mState != 0) {
                        if (GS4Service.this.mState != GS4Service.this.mOldState) {
                            GS4Service gS4Service = GS4Service.this;
                            gS4Service.mOldState = gS4Service.mState;
                            GS4Service.this.mTime = 0;
                        }
                        GS4Service.access$908(GS4Service.this);
                        int i2 = (GS4Service.this.mTime / 60) / 60;
                        if (i2 < 10) {
                            stringBuffer.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                        }
                        stringBuffer.append(i2);
                        stringBuffer.append(" : ");
                        int i3 = (GS4Service.this.mTime - ((i2 * 60) * 60)) / 60;
                        if (i3 < 10) {
                            stringBuffer.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                        }
                        stringBuffer.append(i3);
                        stringBuffer.append(" : ");
                        int i4 = GS4Service.this.mTime % 60;
                        if (i4 < 10) {
                            stringBuffer.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                        }
                        stringBuffer.append(i4);
                        GS4Service gS4Service2 = GS4Service.this;
                        gS4Service2.refreshConnectInfo(gS4Service2.mState, stringBuffer.toString());
                        GS4Service.this.mHandler.removeMessages(GS4Service.WHAT_SOS_CONNECT);
                        GS4Service.this.mHandler.sendEmptyMessageDelayed(GS4Service.WHAT_SOS_CONNECT, 1000L);
                        return;
                    }
                    GS4Service.this.refreshConnectInfo(0, "");
                    GS4Service.this.mHandler.removeMessages(GS4Service.WHAT_SOS_CONNECT);
                    GS4Service.this.mHandler.removeMessages(GS4Service.WHAT_SOS_END);
                    GS4Service.this.mHandler.sendEmptyMessageDelayed(GS4Service.WHAT_SOS_END, 3000L);
                    return;
                }
                if (i != GS4Service.WHAT_SOS_END) {
                    switch (i) {
                        case 4146:
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                            GS4Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            GS4Service.this.sendQToCan((byte) 36, (byte) 0);
                            GS4Service.this.mHandler.removeMessages(4146);
                            GS4Service.this.mHandler.sendEmptyMessageDelayed(4146, 5000L);
                            break;
                        case GS4Service.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            try {
                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    GS4Service.this.sendQToCan((byte) 49, (byte) 0);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            GS4Service.this.mHandler.removeMessages(GS4Service.WHAT_SEND_CAN_SYS_TIME_EVT);
                            GS4Service.this.mHandler.sendEmptyMessageDelayed(GS4Service.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                            if (GS4Service.this.bFirstPowerOn) {
                                GS4Service.this.bFirstPowerOn = false;
                                GS4Service.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                GS4Service.this.SendCmdLstToCanbus(new byte[]{-30, 1, 0});
                                GS4Service.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                                GS4Service.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                                GS4Service.this.sendQToCan((byte) 49, (byte) 0);
                                GS4Service.this.sendQToCan((byte) 82, (byte) 0);
                                GS4Service.this.sendQToCan((byte) 36, (byte) 0);
                                GS4Service.this.sendQToCan((byte) 16, (byte) 0);
                                if (GS4Service.this.mCarType == 82) {
                                    GS4Service.this.SendSetParm();
                                    GS4Service.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 0});
                                } else if (GS4Service.this.mCarType == 83) {
                                    GS4Service.this.SendSetParm();
                                    GS4Service.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, -1});
                                }
                            }
                            break;
                        case GS4Service.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                            GS4Service.this.sendSysRTCTimerToCan();
                            GS4Service.this.mHandler.removeMessages(GS4Service.WHAT_SEND_ARM_SYS_TIME_EVT);
                            GS4Service.this.mHandler.sendEmptyMessageDelayed(GS4Service.WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
                            break;
                    }
                    return;
                }
                try {
                    if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                        BaseCan.mApp.getEvtService().exitCurMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue());
                    }
                } catch (Exception e2) {
                    Log.e(GS4Service.TAG, "stopConntectService error " + e2.toString());
                }
                GS4Service.this.hideHLMsgWnd();
            }
        };
        this.mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.GS4.GS4Service.3
            @Override // com.szchoiceway.eventcenter.ICallbackfn
            public boolean checkIsActive() throws RemoteException {
                return false;
            }

            @Override // com.szchoiceway.eventcenter.ICallbackfn
            public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
                if (iEvtMsgid == 4097) {
                    GS4Service.this.mHandler.sendEmptyMessage(iEvtMsgid);
                    return;
                }
                if (iEvtMsgid == 4098) {
                    Message messageObtainMessage = GS4Service.this.mHandler.obtainMessage();
                    messageObtainMessage.what = 4098;
                    messageObtainMessage.arg1 = lParam;
                    GS4Service.this.mHandler.sendMessage(messageObtainMessage);
                    return;
                }
                if (iEvtMsgid == 4101 || iEvtMsgid == 4102) {
                    Message messageObtainMessage2 = GS4Service.this.mHandler.obtainMessage();
                    messageObtainMessage2.what = iEvtMsgid;
                    messageObtainMessage2.arg1 = wParam;
                    messageObtainMessage2.arg2 = lParam;
                    GS4Service.this.mHandler.sendMessage(messageObtainMessage2);
                }
            }
        };
        this.mContext = context;
        this.mU6ShowSpeed = this.mProvider.getRecordInteger(SysProviderOpt.SYS_U6_SHOW_SPEED, this.mU6ShowSpeed);
        this.mFrontRadarVol = this.mProvider.getRecordInteger(SysProviderOpt.SYS_FRONT_RADAR_VOL, this.mFrontRadarVol);
        this.mCarSideAssistSysSeCurity = this.mProvider.getRecordInteger(SysProviderOpt.SYS_Car_Side_Assist_Sys_SeCurity, this.mCarSideAssistSysSeCurity);
        this.mU6LeftRightSigh = this.mProvider.getRecordInteger(SysProviderOpt.SYS_U6_LEFT_RIGHT_SIGH, this.mU6LeftRightSigh);
        int[] iArr = this.iRadarArray;
        iArr[0] = 30;
        iArr[1] = 60;
        iArr[2] = 90;
        iArr[3] = 120;
        iArr[4] = 160;
        iArr[5] = 160;
        m_stHeadRadarInfo[0] = -96;
        m_stHeadRadarInfo[1] = -96;
        m_stHeadRadarInfo[2] = -96;
        m_stHeadRadarInfo[3] = -96;
        initCarAirWnd();
        initHLMsgWnd();
        startProcessCmdThread();
        registerReceiver();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
        Log.i(TAG, "***GS4Service****");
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
        if (v.getId() == R.id.vwTouchHook) {
            this.mBaseHandler.removeMessages(4097);
            this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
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

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
        if (v.getId() != R.id.btnHangup) {
            return;
        }
        SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_INSTALL_STATE_CMD, 1, 1});
        this.mState = 0;
        refreshConnectInfo(0, "");
        this.mHandler.removeMessages(WHAT_SOS_END);
        this.mHandler.removeMessages(WHAT_SOS_CONNECT);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SOS_END, 3000L);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.unregisterReceiver();
        }
        unregisterReceiver();
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void setAccSleepStatus(int iStatus) {
        Log.i(TAG, "setAccSleepStatus = " + iStatus);
        if (iStatus == 1) {
            this.bFirstPowerOn = true;
            bFirstRecAir = true;
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
            return;
        }
        mbyDoorData = (byte) 0;
        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
        intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onStartActivity(int iMode) {
        Log.i(TAG, "onStartActivity = " + iMode);
        this.mHandler.removeMessages(WHAT_CAN_CAR_CONSOLE_EVT);
        this.mHandler.sendEmptyMessage(WHAT_CAN_CAR_CONSOLE_EVT);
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

    private void initCarAirWnd() {
        if (this.mCarType == 71 && this.mCarYear == 2) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_camry_with_seathot);
        } else if (this.mCarType == 82 || this.mCarType == 83) {
            this.mCarAirView = setCarAirWnd(R.layout.u6_activity_air_main);
        } else if (this.mCarType == 71 && this.mCarYear == 1) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_gs4_mid);
        } else if (this.mCarType == 305) {
            this.mCarAirView = setCarAirWnd(R.layout.yage7_air_main_layout);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_gs4_low);
        }
        initCamryView();
    }

    private void initCamryView() {
        Log.i(TAG, "initCamryView");
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnManIcon};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub};
        for (int i = 0; i < 16; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                if (this.mAirSupplierID == 1) {
                    viewFindViewById.setOnClickListener(this.mBnrCamryEvt);
                } else {
                    viewFindViewById.setOnClickListener(this.mVWClickEvt);
                }
            }
        }
        for (int i2 = 0; i2 < 6; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                if (this.mAirSupplierID == 1) {
                    viewFindViewById2.setOnClickListener(this.mBnrCamryEvt);
                } else {
                    viewFindViewById2.setOnClickListener(this.mVWClickEvt);
                }
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    class VWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        VWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (GS4Service.this.mBtnDelLongClick != null) {
                    GS4Service.this.mBtnDelLongClick.exitThread();
                    GS4Service.this.mBtnDelLongClick = null;
                }
                GS4Service.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                GS4Service.this.mBtnDelLongClick.setView(v, this, this);
                GS4Service.this.mBtnDelLongClick.start();
                GS4Service.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (GS4Service.this.mBtnDelLongClick != null) {
                return GS4Service.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(GS4Service.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    GS4Service.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    GS4Service.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    GS4Service.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    GS4Service.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    GS4Service.this.sendVWAirKey(8);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    GS4Service.this.sendVWAirKey(17);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    if (GS4Service.this.mCustomerType == 2) {
                        GS4Service.this.sendVWAirKey(38);
                    } else if (GS4Service.this.mCarType == 82 || GS4Service.this.mCarType == 83) {
                        GS4Service.this.sendVWAirKey(3);
                    } else {
                        GS4Service.this.sendVWAirKey(38);
                    }
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    GS4Service.this.sendVWAirKey(20);
                    GS4Service.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    if (GS4Service.this.mCarType == 44) {
                        GS4Service.this.sendVWAirKey(17);
                    } else {
                        GS4Service.this.sendVWAirKey(36);
                    }
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    if (GS4Service.this.mCarType == 44) {
                        GS4Service.this.sendVWAirKey(17);
                    } else {
                        GS4Service.this.sendVWAirKey(17);
                    }
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    GS4Service.this.sendVWAirKey(21);
                    GS4Service.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    GS4Service.this.sendVWAirKey(15);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    GS4Service.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    GS4Service.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    GS4Service.this.sendVWAirKey(13);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    GS4Service.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    GS4Service.this.sendVWAirKey(4);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    GS4Service.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    GS4Service.this.sendVWAirKey(12);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    GS4Service.this.sendVWAirKey(14);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    GS4Service.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    GS4Service.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    GS4Service.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    GS4Service.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    GS4Service.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    GS4Service.this.sendVWAirKey(12);
                    break;
            }
            return false;
        }
    }

    class BnrCamryClickEvent implements View.OnClickListener, View.OnTouchListener {
        BnrCamryClickEvent() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:16:0x0033  */
        /* JADX WARN: Code duplicated, block: B:18:0x003e  */
        /* JADX WARN: Code duplicated, block: B:19:0x005f  */
        /* JADX WARN: Code duplicated, block: B:21:0x0065  */
        /* JADX WARN: Code duplicated, block: B:23:0x0070  */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            int i = 3;
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    i = 10;
                    if (event.getAction() == 0) {
                        GS4Service.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            GS4Service.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage = GS4Service.this.mHandler.obtainMessage();
                            messageObtainMessage.what = 508;
                            messageObtainMessage.arg1 = i;
                            messageObtainMessage.arg2 = 2;
                            GS4Service.this.mHandler.sendMessageDelayed(messageObtainMessage, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        GS4Service.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            GS4Service.this.sendBuickAirkey(i, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    i = 9;
                    if (event.getAction() == 0) {
                        GS4Service.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            GS4Service.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage2 = GS4Service.this.mHandler.obtainMessage();
                            messageObtainMessage2.what = 508;
                            messageObtainMessage2.arg1 = i;
                            messageObtainMessage2.arg2 = 2;
                            GS4Service.this.mHandler.sendMessageDelayed(messageObtainMessage2, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        GS4Service.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            GS4Service.this.sendBuickAirkey(i, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (event.getAction() == 0) {
                        GS4Service.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            GS4Service.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage3 = GS4Service.this.mHandler.obtainMessage();
                            messageObtainMessage3.what = 508;
                            messageObtainMessage3.arg1 = i;
                            messageObtainMessage3.arg2 = 2;
                            GS4Service.this.mHandler.sendMessageDelayed(messageObtainMessage3, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        GS4Service.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            GS4Service.this.sendBuickAirkey(i, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    i = 2;
                    if (event.getAction() == 0) {
                        GS4Service.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            GS4Service.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage4 = GS4Service.this.mHandler.obtainMessage();
                            messageObtainMessage4.what = 508;
                            messageObtainMessage4.arg1 = i;
                            messageObtainMessage4.arg2 = 2;
                            GS4Service.this.mHandler.sendMessageDelayed(messageObtainMessage4, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        GS4Service.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            GS4Service.this.sendBuickAirkey(i, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (GS4Service.this.mCarType == 71) {
                        int i2 = GS4Service.this.mCarYear;
                    }
                    if (event.getAction() == 0) {
                        GS4Service.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            GS4Service.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage5 = GS4Service.this.mHandler.obtainMessage();
                            messageObtainMessage5.what = 508;
                            messageObtainMessage5.arg1 = i;
                            messageObtainMessage5.arg2 = 2;
                            GS4Service.this.mHandler.sendMessageDelayed(messageObtainMessage5, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        GS4Service.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            GS4Service.this.sendBuickAirkey(i, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (GS4Service.this.mCarType == 71) {
                        int i3 = GS4Service.this.mCarYear;
                    }
                    i = 2;
                    if (event.getAction() == 0) {
                        GS4Service.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            GS4Service.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage6 = GS4Service.this.mHandler.obtainMessage();
                            messageObtainMessage6.what = 508;
                            messageObtainMessage6.arg1 = i;
                            messageObtainMessage6.arg2 = 2;
                            GS4Service.this.mHandler.sendMessageDelayed(messageObtainMessage6, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        GS4Service.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            GS4Service.this.sendBuickAirkey(i, (byte) 0);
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
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    GS4Service.this.sendBuickAirkey(23, (byte) 1);
                    GS4Service.this.sendBuickAirkey(23, (byte) 0);
                    break;
                case R.id.btnAQSInout /* -1609955060 */:
                    GS4Service.this.sendBuickAirkey(25, (byte) 1);
                    GS4Service.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    GS4Service.this.sendBuickAirkey(21, (byte) 1);
                    GS4Service.this.sendBuickAirkey(21, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    GS4Service.this.sendBuickAirkey(25, (byte) 1);
                    GS4Service.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    GS4Service.this.sendBuickAirkey(33, (byte) 1);
                    GS4Service.this.sendBuickAirkey(33, (byte) 0);
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    GS4Service.this.sendBuickAirkey(32, (byte) 1);
                    GS4Service.this.sendBuickAirkey(32, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    GS4Service.this.sendBuickAirkey(16, (byte) 1);
                    GS4Service.this.sendBuickAirkey(16, (byte) 0);
                    break;
                case R.id.btnECO /* -1609954841 */:
                    GS4Service.this.sendBuickAirkey(28, (byte) 1);
                    GS4Service.this.sendBuickAirkey(28, (byte) 0);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    GS4Service.this.sendBuickAirkey(18, (byte) 1);
                    GS4Service.this.sendBuickAirkey(18, (byte) 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    GS4Service.this.sendBuickAirkey(19, (byte) 1);
                    GS4Service.this.sendBuickAirkey(19, (byte) 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    GS4Service.this.sendBuickAirkey(10, (byte) 1);
                    SystemClock.sleep(100L);
                    GS4Service.this.sendBuickAirkey(10, (byte) 0);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    GS4Service.this.sendBuickAirkey(8, (byte) 1);
                    GS4Service.this.sendBuickAirkey(8, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    GS4Service.this.sendBuickAirkey(7, (byte) 1);
                    GS4Service.this.sendBuickAirkey(7, (byte) 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    GS4Service.this.sendBuickAirkey(9, (byte) 1);
                    SystemClock.sleep(100L);
                    GS4Service.this.sendBuickAirkey(9, (byte) 0);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    GS4Service.this.sendBuickAirkey(3, (byte) 1);
                    SystemClock.sleep(100L);
                    GS4Service.this.sendBuickAirkey(3, (byte) 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    GS4Service.this.sendBuickAirkey(2, (byte) 1);
                    SystemClock.sleep(100L);
                    GS4Service.this.sendBuickAirkey(2, (byte) 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    GS4Service.this.sendBuickAirkey(11, (byte) 1);
                    GS4Service.this.sendBuickAirkey(11, (byte) 0);
                    byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 2, 22, 2};
                    GS4Service.this.SendCmdLstToCanbus(bArr);
                    bArr[3] = 1;
                    GS4Service.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    GS4Service.this.sendBuickAirkey(36, (byte) 1);
                    GS4Service.this.sendBuickAirkey(36, (byte) 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    GS4Service.this.sendBuickAirkey(1, (byte) 1);
                    GS4Service.this.sendBuickAirkey(1, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    GS4Service.this.sendBuickAirkey(20, (byte) 1);
                    GS4Service.this.sendBuickAirkey(20, (byte) 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    int i = (GS4Service.this.mCarType == 71 && GS4Service.this.mCarYear == 0) ? 3 : 5;
                    GS4Service.this.sendBuickAirkey(i, (byte) 1);
                    SystemClock.sleep(100L);
                    GS4Service.this.sendBuickAirkey(i, (byte) 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    int i2 = (GS4Service.this.mCarType == 71 && GS4Service.this.mCarYear == 0) ? 2 : 4;
                    GS4Service.this.sendBuickAirkey(i2, (byte) 1);
                    SystemClock.sleep(100L);
                    GS4Service.this.sendBuickAirkey(i2, (byte) 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    GS4Service.this.sendBuickAirkey(13, (byte) 1);
                    GS4Service.this.sendBuickAirkey(13, (byte) 0);
                    byte[] bArr2 = {EventUtils.CMD_SYS_RTC_TIME, 2, 23, 2};
                    GS4Service.this.SendCmdLstToCanbus(bArr2);
                    bArr2[3] = 1;
                    GS4Service.this.SendCmdLstToCanbus(bArr2);
                    break;
            }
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
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[8];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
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
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[8];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_START_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_END_EVT);
        intentFilter.addAction(EventUtils.MCU_CAR_CANBUS_AIR_INFO);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    void sendVWAirKey(int key) {
        byte[] bArr = new byte[10];
        bArr[0] = 48;
        bArr[1] = 46;
        bArr[2] = 51;
        bArr[3] = 5;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[6] = 0;
        bArr[7] = 0;
        bArr[8] = -86;
        byte b = 0;
        for (int i = 0; i < 7; i++) {
            b = (byte) (b + bArr[i + 2]);
        }
        bArr[9] = (byte) (b ^ 255);
        mVWAirkeyState = !mVWAirkeyState;
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                mApp.getEvtService().sendCanbusData(bArr);
                SystemClock.sleep(50L);
                mApp.getEvtService().sendCanbusData(bArr);
                SystemClock.sleep(50L);
                mApp.getEvtService().sendCanbusData(bArr);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        Log.i("sendVWAirKey CYT", "" + EventUtils.bytesToHexString(bArr));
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
                    GS4Service.this.mHandler.sendMessage(GS4Service.this.mHandler.obtainMessage(4096, byteArrayExtra));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                GS4Service.this.mBaseHandler.removeMessages(4097);
                GS4Service.this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
            } else if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(GS4Service.TAG, "onReceive WHAT_SHOW_WND");
                GS4Service.this.mHandler.sendEmptyMessage(4099);
            } else if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                GS4Service.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                GS4Service.this.mHandler.sendEmptyMessage(4102);
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.GS4.GS4Service.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    GS4Service.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.GS4.GS4Service.1.1
                        StringBuffer sbTime = new StringBuffer();

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                GS4Service.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(GS4Service.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -46) {
                                OnHandleCanTpmsCmd(bydata);
                            }
                            if (b == 16) {
                                OnHandleCanAirCmd(bydata);
                                return;
                            }
                            if (b == 18) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 36) {
                                if (GS4Service.this.mLogoType == 305) {
                                    OnHandleYage7CanBasicStatusCmd(bydata);
                                    return;
                                } else {
                                    OnHandleCanBasicStatusCmd(bydata);
                                    return;
                                }
                            }
                            if (b == 65) {
                                OnHandleCanYageSpeedAndRoundSpeedCmd(bydata);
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
                            switch (b) {
                                case 48:
                                    OnHandleCanVersionCmd(bydata);
                                    break;
                                case 49:
                                    OnHandleCanWheelTrackCmd(bydata);
                                    break;
                                case 50:
                                    OnHandleCanBackRadarInfoCmd(bydata);
                                    break;
                                case 51:
                                    OnHandleCanFrontRadarInfoCmd(bydata);
                                    break;
                                default:
                                    switch (b) {
                                        case 80:
                                            OnHandleCanWheelKeyCmd(bydata);
                                            break;
                                        case 81:
                                            OnhandleCanSOSInfoCmd(bydata);
                                            break;
                                        case 82:
                                            OnHandleCanVehicleControlSetCmd(bydata);
                                            break;
                                        default:
                                            switch (b) {
                                                case 106:
                                                    OnHandleCanCarSpeedInfoCmd(bydata);
                                                    break;
                                                case 107:
                                                    OnHandleCanEnergyRecoveryGradeCmd(bydata);
                                                    break;
                                                case 108:
                                                    OnHandleCanReserveChangingCmd(bydata);
                                                    break;
                                                case 109:
                                                    OnhandleCanEnergyFlowInfoCmd(bydata);
                                                    break;
                                                case 110:
                                                    OnhandleCanStartTimeInfoCmd(bydata);
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                        }

                        private void OnhandleCanStartTimeInfoCmd(byte[] bydata) {
                            if ((bydata[3] & 255) == 255) {
                                this.sbTime.append("--");
                            } else {
                                this.sbTime.append(bydata[3] & 255);
                            }
                            this.sbTime.append(" ");
                            this.sbTime.append(GS4Service.this.mContext.getString(R.string.lbl_day));
                            this.sbTime.append(" ");
                            if ((bydata[4] & 255) == 255) {
                                this.sbTime.append("--");
                            } else {
                                int i = bydata[4] & 255;
                                if (i < 10) {
                                    this.sbTime.append(0);
                                }
                                this.sbTime.append(i);
                            }
                            this.sbTime.append(" ");
                            this.sbTime.append(GS4Service.this.mContext.getString(R.string.lbl_hour));
                            this.sbTime.append(" ");
                            if ((bydata[5] & 255) == 255) {
                                this.sbTime.append("--");
                            } else {
                                int i2 = bydata[5] & 255;
                                if (i2 < 10) {
                                    this.sbTime.append(0);
                                }
                                this.sbTime.append(i2);
                            }
                            this.sbTime.append(" ");
                            this.sbTime.append(GS4Service.this.mContext.getString(R.string.lbl_minute));
                            stBasicInfo stbasicinfo = GS4Service.m_stBasicInfo;
                            stBasicInfo.sStartTime = this.sbTime.toString();
                            if (this.sbTime.length() > 0) {
                                StringBuffer stringBuffer = this.sbTime;
                                stringBuffer.delete(0, stringBuffer.length());
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        private void OnhandleCanEnergyFlowInfoCmd(byte[] bydata) {
                            Log.i(GS4Service.TAG, "OnhandleCanEnergyFlowInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 4) {
                                return;
                            }
                            stBasicInfo stbasicinfo = GS4Service.m_stBasicInfo;
                            stBasicInfo.byChargingState = bydata[3] & 15;
                            stBasicInfo stbasicinfo2 = GS4Service.m_stBasicInfo;
                            stBasicInfo.byEnergyFlow = bydata[4] & 15;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        private void OnhandleCanSOSInfoCmd(byte[] bydata) {
                            Log.i(GS4Service.TAG, "OnhandleCanSOSInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            GS4Service.this.mState = bydata[3] & 3;
                            if (GS4Service.this.mState != 0) {
                                try {
                                    if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                        BaseCan.mApp.getEvtService().setCurModeCallback(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), GS4Service.this.mModeCallback);
                                        BaseCan.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
                                    }
                                } catch (Exception e) {
                                    Log.e(GS4Service.TAG, "startConnectService error " + e.toString());
                                }
                            }
                            GS4Service.this.mHandler.sendEmptyMessage(GS4Service.WHAT_SOS_CONNECT);
                        }

                        private void OnHandleCanReserveChangingCmd(byte[] bydata) {
                            Log.i(GS4Service.TAG, "OnHandleCanReserveChangingCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 9) {
                                return;
                            }
                            stBasicInfo stbasicinfo = GS4Service.m_stBasicInfo;
                            stBasicInfo.byCharging_method = 3 & bydata[3];
                            stBasicInfo stbasicinfo2 = GS4Service.m_stBasicInfo;
                            stBasicInfo.byReserve_charging_start_time_h = bydata[4] & 255;
                            stBasicInfo stbasicinfo3 = GS4Service.m_stBasicInfo;
                            stBasicInfo.byReserve_charging_start_time_m = bydata[5] & 255;
                            stBasicInfo stbasicinfo4 = GS4Service.m_stBasicInfo;
                            stBasicInfo.byReserve_charging_over_time_h = bydata[6] & 255;
                            stBasicInfo stbasicinfo5 = GS4Service.m_stBasicInfo;
                            stBasicInfo.byReserve_charging_over_time_m = bydata[7] & 255;
                            if ((bydata[8] & 128) > 0) {
                                stBasicInfo stbasicinfo6 = GS4Service.m_stBasicInfo;
                                stBasicInfo.byCycle_date_sunday = true;
                            } else {
                                stBasicInfo stbasicinfo7 = GS4Service.m_stBasicInfo;
                                stBasicInfo.byCycle_date_sunday = false;
                            }
                            if ((bydata[8] & 64) > 0) {
                                stBasicInfo stbasicinfo8 = GS4Service.m_stBasicInfo;
                                stBasicInfo.byCycle_date_saturday = true;
                            } else {
                                stBasicInfo stbasicinfo9 = GS4Service.m_stBasicInfo;
                                stBasicInfo.byCycle_date_saturday = false;
                            }
                            if ((bydata[8] & 32) > 0) {
                                stBasicInfo stbasicinfo10 = GS4Service.m_stBasicInfo;
                                stBasicInfo.byCycle_date_friday = true;
                            } else {
                                stBasicInfo stbasicinfo11 = GS4Service.m_stBasicInfo;
                                stBasicInfo.byCycle_date_friday = false;
                            }
                            if ((bydata[8] & 16) > 0) {
                                stBasicInfo stbasicinfo12 = GS4Service.m_stBasicInfo;
                                stBasicInfo.byCycle_date_thursday = true;
                            } else {
                                stBasicInfo stbasicinfo13 = GS4Service.m_stBasicInfo;
                                stBasicInfo.byCycle_date_thursday = false;
                            }
                            if ((bydata[8] & 8) > 0) {
                                stBasicInfo stbasicinfo14 = GS4Service.m_stBasicInfo;
                                stBasicInfo.byCycle_date_wednesday = true;
                            } else {
                                stBasicInfo stbasicinfo15 = GS4Service.m_stBasicInfo;
                                stBasicInfo.byCycle_date_wednesday = false;
                            }
                            if ((4 & bydata[8]) > 0) {
                                stBasicInfo stbasicinfo16 = GS4Service.m_stBasicInfo;
                                stBasicInfo.byCycle_date_tuesday = true;
                            } else {
                                stBasicInfo stbasicinfo17 = GS4Service.m_stBasicInfo;
                                stBasicInfo.byCycle_date_tuesday = false;
                            }
                            if ((bydata[8] & 2) > 0) {
                                stBasicInfo stbasicinfo18 = GS4Service.m_stBasicInfo;
                                stBasicInfo.byCycle_date_monday = true;
                            } else {
                                stBasicInfo stbasicinfo19 = GS4Service.m_stBasicInfo;
                                stBasicInfo.byCycle_date_monday = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        private void OnHandleCanEnergyRecoveryGradeCmd(byte[] bydata) {
                            Log.i(GS4Service.TAG, "OnHandleCanEnergyRecoveryGradeCmd: " + EventUtils.bytesToHexString(bydata));
                            stBasicInfo stbasicinfo = GS4Service.m_stBasicInfo;
                            stBasicInfo.byRecovery_level = bydata[3] & 3;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        private void OnHandleCanYageSpeedAndRoundSpeedCmd(byte[] bydata) {
                            byte[] bArr = new byte[8];
                            byte[] bArr2 = new byte[8];
                            bArr[4] = bydata[5];
                            bArr[3] = bydata[6];
                            bArr2[4] = bydata[3];
                            bArr2[3] = bydata[4];
                            OnHandleCanCarSpeedInfoCmd(bArr);
                            OnHandleCanCarEngineSpeedCmd(bArr2);
                        }

                        public void OnHandleCanTpmsCmd(byte[] bydata) {
                            Log.i(GS4Service.TAG, "OnHandleCanTpmsCmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent(EventUtils.CAN_CENTER_CONSOLE_INFOR);
                            intent.putExtra(EventUtils.CAN_INFOR_DATA, bydata);
                            GS4Service.this.mContext.sendBroadcast(intent);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[3] > 0) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(GS4Service.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[3] == 0) {
                                BaseCan.receive_can_key_time = 0;
                                if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCan.iCanCar_button <= 255) {
                                        if (BaseCan.iCanCar_button == 17) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 18) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 19) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 20) {
                                            BaseCan.g_byKeyVal = 18;
                                        } else if (BaseCan.iCanCar_button == 21) {
                                            BaseCan.g_byKeyVal = 19;
                                        } else if (BaseCan.iCanCar_button == 22) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 48) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 49) {
                                            BaseCan.g_byKeyVal = 22;
                                        }
                                        BaseCan.iCanCar_button = 0;
                                    }
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(GS4Service.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                GS4Service.this.sendBroadcastCanKeyExtra(GS4Service.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanWheelKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(GS4Service.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCan.receive_can_key_time = 0;
                                if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCan.iCanCar_button <= 255) {
                                        if (BaseCan.iCanCar_button == 20) {
                                            BaseCan.g_byKeyVal = 18;
                                        } else if (BaseCan.iCanCar_button == 21) {
                                            BaseCan.g_byKeyVal = 19;
                                        } else if (BaseCan.iCanCar_button == 19) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 18) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 17) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 16) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 49) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 48) {
                                            BaseCan.g_byKeyVal = 22;
                                        }
                                        BaseCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCan.receive_can_key_time++;
                                if (BaseCan.iCanCar_button == 20) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 18;
                                } else if (BaseCan.iCanCar_button == 21) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 19;
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(GS4Service.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                GS4Service.this.sendBroadcastCanKeyExtra(GS4Service.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                GS4Service.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                GS4Service.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                GS4Service.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                GS4Service.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                GS4Service.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                GS4Service.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                GS4Service.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                GS4Service.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                GS4Service.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                GS4Service.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                GS4Service.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                GS4Service.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (GS4Service.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (GS4Service.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (GS4Service.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (GS4Service.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (GS4Service.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (GS4Service.m_stBasicInfo.bFrontCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                GS4Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleYage7CanBasicStatusCmd(byte[] bydata) {
                            Log.i(GS4Service.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 2) > 0) {
                                GS4Service.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                GS4Service.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                GS4Service.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                GS4Service.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                GS4Service.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                GS4Service.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                GS4Service.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                GS4Service.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                GS4Service.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                GS4Service.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                GS4Service.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                GS4Service.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (GS4Service.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (GS4Service.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (GS4Service.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (GS4Service.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (GS4Service.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (GS4Service.m_stBasicInfo.bFrontCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                GS4Service.this.mContext.sendBroadcast(intent);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(GS4Service.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            if (GS4Service.this.mCarType == 82 || GS4Service.this.mCarType == 83) {
                                BaseCan.m_iWheelTrackData = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                                int i = BaseCan.m_iWheelTrackData;
                                if (BaseCan.m_iWheelTrackData - 8992 > 0) {
                                    iBIT_ON = (BaseCan.m_iWheelTrackData - 8992) / EventUtils.CARTYPE_GOLF7_HI;
                                    Log.i(GS4Service.TAG, "iTrackTmp right : " + iBIT_ON);
                                } else {
                                    iBIT_ON = BaseCan.BIT_ON((8992 - BaseCan.m_iWheelTrackData) / EventUtils.CARTYPE_GOLF7_HI, 7);
                                    Log.i(GS4Service.TAG, "iTrackTmp left : " + iBIT_ON);
                                }
                            } else if (GS4Service.this.mLogoType == 2400 || GS4Service.this.mLogoType == 2390) {
                                BaseCan.m_iWheelTrackData = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                                int i2 = BaseCan.m_iWheelTrackData;
                                if (BaseCan.m_iWheelTrackData - 7680 > 0) {
                                    iBIT_ON = (MotionEventCompat.ACTION_POINTER_INDEX_MASK - BaseCan.m_iWheelTrackData) / 128;
                                    Log.i(GS4Service.TAG, "OnHandleCanWheelTrackCmd:right " + iBIT_ON);
                                } else {
                                    int i3 = i2 / 128;
                                    Log.i(GS4Service.TAG, "OnHandleCanWheelTrackCmd:left " + i3);
                                    iBIT_ON = BaseCan.BIT_ON(i3, 7);
                                }
                            } else {
                                BaseCan.m_iWheelTrackData = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                                int i4 = BaseCan.m_iWheelTrackData;
                                if (BaseCan.m_iWheelTrackData - 7680 > 0) {
                                    iBIT_ON = (BaseCan.m_iWheelTrackData - 7680) / 128;
                                } else {
                                    iBIT_ON = BaseCan.BIT_ON((7680 - BaseCan.m_iWheelTrackData) / 128, 7);
                                }
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(GS4Service.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(GS4Service.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] == 0) {
                                if (bydata[5] >= 0 && bydata[4] <= 5) {
                                    BaseCan.m_stBackRadarInfo[0] = (byte) GS4Service.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 4) {
                                    BaseCan.m_stBackRadarInfo[1] = (byte) GS4Service.this.iRadarArray[bydata[6]];
                                }
                                if (bydata[7] >= 0 && bydata[7] <= 4) {
                                    BaseCan.m_stBackRadarInfo[2] = (byte) GS4Service.this.iRadarArray[bydata[7]];
                                }
                                if (bydata[8] >= 0 && bydata[8] <= 4) {
                                    BaseCan.m_stBackRadarInfo[3] = (byte) GS4Service.this.iRadarArray[bydata[8]];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(GS4Service.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] == 0) {
                                if (bydata[5] >= 0 && bydata[5] <= 4) {
                                    BaseCan.m_stHeadRadarInfo[0] = (byte) GS4Service.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 4) {
                                    BaseCan.m_stHeadRadarInfo[1] = (byte) GS4Service.this.iRadarArray[bydata[6]];
                                }
                                if (bydata[7] >= 0 && bydata[7] <= 4) {
                                    BaseCan.m_stHeadRadarInfo[2] = (byte) GS4Service.this.iRadarArray[bydata[7]];
                                }
                                if (bydata[8] >= 0 && bydata[8] <= 4) {
                                    BaseCan.m_stHeadRadarInfo[3] = (byte) GS4Service.this.iRadarArray[bydata[8]];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(GS4Service.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String string;
                            String string2;
                            boolean z;
                            int i;
                            boolean z2;
                            boolean z3;
                            Log.i(GS4Service.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            Log.i(GS4Service.TAG, "******mAirSupplierID*****: " + GS4Service.this.mAirSupplierID);
                            if (GS4Service.this.mAirSupplierID == 1 || GS4Service.this.mAirSupplierID == 2) {
                                if ((bydata[4] & 128) > 0) {
                                    GS4Service.this.mCarAirState.bOutCircleOn = false;
                                } else {
                                    GS4Service.this.mCarAirState.bOutCircleOn = true;
                                }
                                if ((bydata[4] & 64) > 0) {
                                    GS4Service.this.mCarAirState.bFunDirectHead = true;
                                    GS4Service.this.mCarAirState.bMaxFrontOn = true;
                                } else {
                                    GS4Service.this.mCarAirState.bFunDirectHead = false;
                                    GS4Service.this.mCarAirState.bMaxFrontOn = false;
                                }
                                if ((bydata[4] & 32) > 0) {
                                    GS4Service.this.mCarAirState.bRearOn = true;
                                } else {
                                    GS4Service.this.mCarAirState.bRearOn = false;
                                }
                                if ((bydata[4] & 16) > 0) {
                                    GS4Service.this.mCarAirState.bFunDirectFoot = true;
                                } else {
                                    GS4Service.this.mCarAirState.bFunDirectFoot = false;
                                }
                                if ((bydata[4] & 8) > 0) {
                                    GS4Service.this.mCarAirState.bFunDirectLevel = true;
                                } else {
                                    GS4Service.this.mCarAirState.bFunDirectLevel = false;
                                }
                                if ((bydata[4] & 4) > 0) {
                                    GS4Service.this.mCarAirState.bSmallAutoOn = true;
                                } else {
                                    GS4Service.this.mCarAirState.bSmallAutoOn = false;
                                }
                                if ((bydata[4] & 32) > 0) {
                                    GS4Service.this.mCarAirState.bRearOn = true;
                                } else {
                                    GS4Service.this.mCarAirState.bRearOn = false;
                                }
                                if ((bydata[4] & 1) > 0) {
                                    GS4Service.this.mCarAirState.bAcOn = true;
                                } else {
                                    GS4Service.this.mCarAirState.bAcOn = false;
                                }
                                GS4Service.this.mCarAirState.byFunStrength = bydata[5] & 15;
                                if (GS4Service.this.mCarAirState.byFunStrength > 0) {
                                    GS4Service.this.mCarAirState.bAirOn = true;
                                } else {
                                    GS4Service.this.mCarAirState.bAirOn = false;
                                }
                                int i2 = bydata[6] & 255;
                                if (i2 == 1) {
                                    string = GS4Service.this.mContext.getString(R.string.lbl_lo);
                                } else if (i2 == 57) {
                                    string = GS4Service.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string = (i2 < 1 || i2 > 254) ? "" : ((((double) ((i2 - 1) / 2)) * 0.5d) + 18.0d) + "°C";
                                }
                                if (BaseCan.mApp != null) {
                                    string = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, GS4Service.this.mbTmpUnitC);
                                }
                                GS4Service.this.mCarAirState.m_byLeftTemp = string;
                                int i3 = bydata[6] & 255;
                                if (i3 == 1) {
                                    string2 = GS4Service.this.mContext.getString(R.string.lbl_lo);
                                } else if (i3 == 57) {
                                    string2 = GS4Service.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string2 = (i3 < 1 || i3 > 254) ? "" : ((((double) ((i3 - 1) / 2)) * 0.5d) + 18.0d) + "°C";
                                }
                                if (BaseCan.mApp != null) {
                                    string2 = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, GS4Service.this.mbTmpUnitC);
                                }
                                GS4Service.this.mCarAirState.m_byRighTemp = string2;
                                if ((bydata[5] & 128) > 0) {
                                    GS4Service.this.mCarAirState.bAcMax = true;
                                } else {
                                    GS4Service.this.mCarAirState.bAcMax = false;
                                }
                                if ((bydata[5] & 64) > 0) {
                                    z = true;
                                    GS4Service.this.mCarAirState.bDualOn = true;
                                } else {
                                    z = true;
                                    GS4Service.this.mCarAirState.bDualOn = false;
                                }
                                if (!GS4Service.this.mCarAirState.bAirOn) {
                                    GS4Service.this.mCarAirState.m_byRighTemp = "";
                                    GS4Service.this.mCarAirState.m_byLeftTemp = "";
                                }
                                ArrayCopyUtil.arraycopy(bydata, 0, GS4Service.this.mCarAirState.mAirData, 0, 9);
                                boolean z4 = false;
                                for (int i4 = 0; i4 < 8; i4++) {
                                    if (bydata[i4] != GS4Service.mAirDataold[i4]) {
                                        z4 = z;
                                    }
                                    GS4Service.mAirDataold[i4] = bydata[i4];
                                }
                                if (BaseCan.bFirstRecAir) {
                                    i = 2;
                                    if (GS4Service.this.mAirSupplierID == 2) {
                                        z3 = false;
                                        z2 = false;
                                    } else {
                                        z2 = z4;
                                        z3 = false;
                                    }
                                    BaseCan.bFirstRecAir = z3;
                                    z4 = z2;
                                } else {
                                    i = 2;
                                }
                                if (z4) {
                                    if (GS4Service.this.mAirSupplierID == i) {
                                        GS4Service.this.mHandler.sendEmptyMessage(4099);
                                    }
                                    GS4Service.this.mHandler.sendEmptyMessage(4096);
                                    Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                    intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, GS4Service.this.mCarAirState);
                                    GS4Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                                if (z4) {
                                    EventUtils.sendBroadcast(GS4Service.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bydata);
                                }
                            }
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            Log.i(GS4Service.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(GS4Service.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if (GS4Service.this.mLogoType == 2400 || GS4Service.this.mLogoType == 2390) {
                                int i = bydata[3] != 2 ? 0 : 128;
                                Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                                GS4Service.this.mContext.sendBroadcast(intent);
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                Log.i(GS4Service.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(GS4Service.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            GS4Service.this.mContext.sendBroadcast(intent2);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            GS4Service gS4Service = GS4Service.this;
                            stBasicInfo stbasicinfo = GS4Service.m_stBasicInfo;
                            int i = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                            stbasicinfo.iSpeedVal = i;
                            gS4Service.iCarSpeed = i;
                            byte[] bArr = {(byte) GS4Service.this.iCarSpeed, GS4Service.this.byEngineSpeedH, GS4Service.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            GS4Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            GS4Service.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            GS4Service.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) GS4Service.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            GS4Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVehicleControlSetCmd(byte[] bydata) {
                            Log.i(GS4Service.TAG, "OnHandleCanVehicleControlSetCmd: " + EventUtils.bytesToHexString(bydata));
                            switch (bydata[3]) {
                                case 1:
                                    stBasicInfo stbasicinfo = GS4Service.m_stBasicInfo;
                                    stBasicInfo.iLan_Idx = bydata[4];
                                    StringBuilder sbAppend = new StringBuilder().append("m_stBasicInfo.byLanguage = ");
                                    stBasicInfo stbasicinfo2 = GS4Service.m_stBasicInfo;
                                    Log.i(GS4Service.TAG, sbAppend.append(stBasicInfo.iLan_Idx).toString());
                                    break;
                                case 2:
                                    if (bydata[4] == 1) {
                                        stBasicInfo stbasicinfo3 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bAuto_compressor_status = true;
                                    } else if (bydata[4] == 2) {
                                        stBasicInfo stbasicinfo4 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bAuto_compressor_status = false;
                                    }
                                    break;
                                case 3:
                                    stBasicInfo stbasicinfo5 = GS4Service.m_stBasicInfo;
                                    stBasicInfo.byAutoAQSStatus = (byte) (bydata[4] & 255);
                                    break;
                                case 4:
                                    stBasicInfo stbasicinfo6 = GS4Service.m_stBasicInfo;
                                    stBasicInfo.byAir_comfort_curve_set = bydata[4];
                                    break;
                                case 5:
                                    if (bydata[4] == 1) {
                                        stBasicInfo stbasicinfo7 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bDrive_seat_automatic_heat_set = true;
                                    } else if (bydata[4] == 2) {
                                        stBasicInfo stbasicinfo8 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bDrive_seat_automatic_heat_set = false;
                                    }
                                    break;
                                case 6:
                                    if (bydata[4] == 1) {
                                        stBasicInfo stbasicinfo9 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bPassenger_seat_automatic_heat_set = true;
                                    } else if (bydata[4] == 2) {
                                        stBasicInfo stbasicinfo10 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bPassenger_seat_automatic_heat_set = false;
                                    }
                                    break;
                                case 7:
                                    stBasicInfo stbasicinfo11 = GS4Service.m_stBasicInfo;
                                    stBasicInfo.iSpeed_alarm = bydata[4] & 255;
                                    break;
                                case 8:
                                    stBasicInfo stbasicinfo12 = GS4Service.m_stBasicInfo;
                                    stBasicInfo.iAlarm_volume = bydata[4] & 255;
                                    break;
                                case 9:
                                    stBasicInfo stbasicinfo13 = GS4Service.m_stBasicInfo;
                                    stBasicInfo.iPowerUp_time = bydata[4] & 255;
                                    break;
                                case 10:
                                    stBasicInfo stbasicinfo14 = GS4Service.m_stBasicInfo;
                                    stBasicInfo.iStart_time = bydata[4] & 255;
                                    break;
                                case 11:
                                    stBasicInfo stbasicinfo15 = GS4Service.m_stBasicInfo;
                                    stBasicInfo.bySteering_mode = (byte) (bydata[4] & 255);
                                    break;
                                case 12:
                                    stBasicInfo stbasicinfo16 = GS4Service.m_stBasicInfo;
                                    stBasicInfo.byRemote_Unlock = (byte) (bydata[4] & 255);
                                    break;
                                case 13:
                                    if (bydata[4] == 1) {
                                        stBasicInfo stbasicinfo17 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bSpeed_Lock = true;
                                    } else if (bydata[4] == 2) {
                                        stBasicInfo stbasicinfo18 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bSpeed_Lock = false;
                                    }
                                    break;
                                case 14:
                                    if (bydata[4] == 1) {
                                        stBasicInfo stbasicinfo19 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bAuto_Unlock = true;
                                    } else if (bydata[4] == 2) {
                                        stBasicInfo stbasicinfo20 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bAuto_Unlock = false;
                                    }
                                    break;
                                case 15:
                                    if (bydata[4] == 1) {
                                        stBasicInfo stbasicinfo21 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bRemote_left_front_window_and_skylight = true;
                                    } else if (bydata[4] == 2) {
                                        stBasicInfo stbasicinfo22 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bRemote_left_front_window_and_skylight = false;
                                    }
                                    break;
                                case 16:
                                    if (bydata[4] == 1) {
                                        stBasicInfo stbasicinfo23 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bFront_wiper_maintenance_functions = true;
                                    } else if (bydata[4] == 2) {
                                        stBasicInfo stbasicinfo24 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bFront_wiper_maintenance_functions = false;
                                    }
                                    break;
                                case 17:
                                    if (bydata[4] == 1) {
                                        stBasicInfo stbasicinfo25 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bRear_wiper_reverse_automatic_wiper = true;
                                    } else if (bydata[4] == 2) {
                                        stBasicInfo stbasicinfo26 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bRear_wiper_reverse_automatic_wiper = false;
                                    }
                                    break;
                                case 18:
                                    stBasicInfo stbasicinfo27 = GS4Service.m_stBasicInfo;
                                    stBasicInfo.byWith_my_home = (byte) (bydata[4] & 255);
                                    break;
                                case 19:
                                    if (bydata[4] == 1) {
                                        stBasicInfo stbasicinfo28 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bFog_lamps_and_auxiliary_steering = true;
                                    } else if (bydata[4] == 2) {
                                        stBasicInfo stbasicinfo29 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bFog_lamps_and_auxiliary_steering = false;
                                    }
                                    break;
                                case 20:
                                    if (bydata[4] == 1) {
                                        stBasicInfo stbasicinfo30 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bDaytime_running_lights = true;
                                    } else if (bydata[4] == 2) {
                                        stBasicInfo stbasicinfo31 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bDaytime_running_lights = false;
                                    }
                                    break;
                                case 21:
                                    stBasicInfo stbasicinfo32 = GS4Service.m_stBasicInfo;
                                    stBasicInfo.byAutomatic_light_sensitivity = (byte) (bydata[4] & 255);
                                    break;
                                case 22:
                                    if (GS4Service.this.mAirSupplierID == 1) {
                                        GS4Service.this.mCarAirState.bLeftSeatHotLevel = bydata[4];
                                        GS4Service.this.mHandler.sendEmptyMessage(4096);
                                    }
                                    break;
                                case 23:
                                    if (GS4Service.this.mAirSupplierID == 1) {
                                        GS4Service.this.mCarAirState.bRightSeatHotLevel = bydata[4];
                                        GS4Service.this.mHandler.sendEmptyMessage(4096);
                                    }
                                    break;
                                case 24:
                                    if (bydata[4] == 1) {
                                        stBasicInfo stbasicinfo33 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bNegative_ion_mode = true;
                                    } else if (bydata[4] == 2) {
                                        stBasicInfo stbasicinfo34 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bNegative_ion_mode = false;
                                    }
                                    break;
                                case 25:
                                    if (bydata[4] == 1) {
                                        stBasicInfo stbasicinfo35 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bSeat_welcome_feature_set = true;
                                    } else if (bydata[4] == 2) {
                                        stBasicInfo stbasicinfo36 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bSeat_welcome_feature_set = false;
                                    }
                                    break;
                                case 26:
                                    if (bydata[4] == 1) {
                                        stBasicInfo stbasicinfo37 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bIntelligent_Key_automatically_identify_seating_positions = true;
                                    } else if (bydata[4] == 2) {
                                        stBasicInfo stbasicinfo38 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bIntelligent_Key_automatically_identify_seating_positions = false;
                                    }
                                    break;
                                case 27:
                                    if (bydata[4] == 1) {
                                        stBasicInfo stbasicinfo39 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bAutomatic_folding_exterior_mirrors = true;
                                    } else if (bydata[4] == 2) {
                                        stBasicInfo stbasicinfo40 = GS4Service.m_stBasicInfo;
                                        stBasicInfo.bAutomatic_folding_exterior_mirrors = false;
                                    }
                                    break;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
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
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    public void stopProcessCmdThread() {
        if (this.mProcessHandler != null) {
            this.mProcessHandler.sendEmptyMessage(256);
        }
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 6, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        bArr[2] = (byte) ((i <= 2000 ? 0 : i - 2000) & 255);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        bArr[5] = (byte) calendar.get(11);
        bArr[6] = (byte) calendar.get(12);
        bArr[7] = (byte) calendar.get(13);
        SendCmdLstToCanbus(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshYage7CanAirInfo() {
        boolean z;
        Log.i(TAG, "OnRefreshYage7CanAirInfo()");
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
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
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

    public void OnHandleCytCarAirInfo(byte[] bydata) {
        String strLoadTempText;
        String strLoadTempText2;
        Log.i(TAG, "OnHandleCytCarAirInfo: " + EventUtils.bytesToHexString(bydata));
        if (bydata == null) {
            return;
        }
        int i = bydata[0] & 255;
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
        int i3 = bydata[0] & 255;
        if (i3 == 0 || i3 == 255) {
            strLoadTempText2 = "";
        } else if (i3 <= 16) {
            strLoadTempText2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i3 >= 80) {
            strLoadTempText2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i4 = i3 * 5;
            strLoadTempText2 = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
        }
        if (mApp != null) {
            strLoadTempText2 = EventUtils.LoadTempText(mApp.getApplicationContext(), strLoadTempText2, this.mbTmpUnitC);
        }
        this.mCarAirState.m_byRighTemp = strLoadTempText2;
        int i5 = bydata[2] & 15;
        this.mCarAirState.byFunStrength = i5;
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
        this.mCarAirState.byLeftColdLevel = (bydata[3] & 12) >> 2;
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
        if (this.mCarType == 71) {
            if ((bydata[4] & 4) > 0) {
                this.mCarAirState.bDualOn = true;
            } else {
                this.mCarAirState.bDualOn = false;
            }
        } else if ((bydata[4] & 4) > 0) {
            this.mCarAirState.bDualOn = false;
        } else {
            this.mCarAirState.bDualOn = true;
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
        if ((bydata[4] & 32) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = false;
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = false;
        }
        Log.i(TAG, "GetstCarAirStruct.chkCarInnerLoop: " + (bydata[7] & 8));
        if (this.mCarType == 44 || this.mCustomerType == 2) {
            if ((bydata[4] & 8) > 0) {
                this.mCarAirState.bOutCircleOn = true;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        } else {
            int i6 = bydata[5] & 3;
            if (i6 == 1) {
                this.mCarAirState.bOutCircleOn = true;
            } else if (i6 != 2 && i6 == 3) {
                this.mCarAirState.bOutCircleOn = false;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        }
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
        if (mApp != null) {
            mApp.getApplicationContext().sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCamryAirInfor() {
        boolean z;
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
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnHuafen, this.mCarAirState.bHuaFenOn);
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
    }

    private void setVWAirFanLvl(int level) {
        if (this.mCarAirView == null) {
            return;
        }
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (level < 0) {
            level = 0;
        }
        if (level > 8) {
            level = 8;
        }
        if (horizonSeekBar != null) {
            if (level >= 8) {
                horizonSeekBar.setDrawText("A");
            } else {
                horizonSeekBar.setDrawText("" + level);
            }
            horizonSeekBar.setProgress(level);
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
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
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
        if (i2 == 0) {
            if (textView2 != null) {
                textView2.setText("");
            }
        } else if ((i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) && textView2 != null) {
            textView2.setText("" + i2);
        }
    }

    private void setAirFanLevel(int level) {
        if (this.mCarAirView == null) {
            return;
        }
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (level < 0) {
            level = 0;
        }
        if (level > 8) {
            level = 8;
        }
        if (horizonSeekBar != null) {
            if (level >= 8) {
                horizonSeekBar.setDrawText("A");
            } else {
                horizonSeekBar.setDrawText("" + level);
            }
            horizonSeekBar.setProgress(level);
        }
    }

    public void SendSetParm() {
        int iBIT_OFF;
        int iBIT_OFF2;
        int iBIT_OFF3;
        int iBIT_OFF4;
        if (this.mU6ShowSpeed == 1) {
            iBIT_OFF = BIT_ON(0, 7);
        } else {
            iBIT_OFF = BIT_OFF(0, 7);
        }
        if (this.mFrontRadarVol == 1) {
            iBIT_OFF2 = BIT_ON(iBIT_OFF, 6);
        } else {
            iBIT_OFF2 = BIT_OFF(iBIT_OFF, 6);
        }
        if (this.mCarSideAssistSysSeCurity == 1) {
            iBIT_OFF3 = BIT_ON(iBIT_OFF2, 5);
        } else {
            iBIT_OFF3 = BIT_OFF(iBIT_OFF2, 5);
        }
        if (this.mU6LeftRightSigh == 1) {
            iBIT_OFF4 = BIT_ON(iBIT_OFF3, 4);
        } else {
            iBIT_OFF4 = BIT_OFF(iBIT_OFF3, 4);
        }
        byte[] bArr = {-124, 1, 0};
        bArr[2] = (byte) iBIT_OFF4;
        SendCmdLstToCanbus(bArr);
    }

    private void initHLMsgWnd() {
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        this.mWidth = this.wm.getDefaultDisplay().getWidth();
        this.mHeight = this.wm.getDefaultDisplay().getHeight() - this.mSystemTitleHeight;
        this.mHLMsgView = View.inflate(this.mContext, R.layout.gs4_sos, null);
        this.wmHLMsgParams.type = 2008;
        this.wmHLMsgParams.format = 1;
        this.wmHLMsgParams.flags = EventUtils.CARTYPE_LC70_LC76;
        this.wmHLMsgParams.gravity = 49;
        this.wmHLMsgParams.x = 14;
        this.wmHLMsgParams.width = 740;
        this.wmHLMsgParams.y = EventUtils.CARTYPE_DACIA_SANDERO;
        this.wmHLMsgParams.height = 364;
        InitHLMsgView();
    }

    public void InitHLMsgView() {
        View view = this.mHLMsgView;
        if (view != null) {
            this.mTvSpeakingState = (TextView) view.findViewById(R.id.linkInfo);
            this.mTvConnectState = (TextView) this.mHLMsgView.findViewById(R.id.linkState);
            this.mTvConnectTime = (TextView) this.mHLMsgView.findViewById(R.id.linkTime);
            View viewFindViewById = this.mHLMsgView.findViewById(R.id.btnHangup);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    public void refreshConnectInfo(int state, String time) {
        if (state == 1) {
            TextView textView = this.mTvSpeakingState;
            if (textView != null) {
                textView.setText(this.mContext.getString(R.string.lbl_b_call));
            }
            TextView textView2 = this.mTvConnectState;
            if (textView2 != null) {
                textView2.setText(this.mContext.getString(R.string.lbl_service_link));
            }
            TextView textView3 = this.mTvConnectTime;
            if (textView3 != null) {
                textView3.setText(time);
                return;
            }
            return;
        }
        if (state == 2) {
            TextView textView4 = this.mTvSpeakingState;
            if (textView4 != null) {
                textView4.setText(this.mContext.getString(R.string.lbl_e_call));
            }
            TextView textView5 = this.mTvConnectState;
            if (textView5 != null) {
                textView5.setText(this.mContext.getString(R.string.lbl_sos_link));
            }
            TextView textView6 = this.mTvConnectTime;
            if (textView6 != null) {
                textView6.setText(time);
                return;
            }
            return;
        }
        TextView textView7 = this.mTvSpeakingState;
        if (textView7 != null) {
            textView7.setText(this.mContext.getString(R.string.lbl_hang_up));
        }
        TextView textView8 = this.mTvConnectState;
        if (textView8 != null) {
            textView8.setText("");
        }
        TextView textView9 = this.mTvConnectTime;
        if (textView9 != null) {
            textView9.setText("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showHLMsgWnd() {
        if (this.mIsHLMsgShow || this.wm == null || this.mHLMsgView == null) {
            return;
        }
        this.wm.addView(this.mHLMsgView, this.wmHLMsgParams);
        this.mIsHLMsgShow = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideHLMsgWnd() {
        if (!this.mIsHLMsgShow || this.wm == null || this.mHLMsgView == null) {
            return;
        }
        this.wm.removeView(this.mHLMsgView);
        this.mIsHLMsgShow = false;
    }
}
