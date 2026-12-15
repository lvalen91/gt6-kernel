package com.szchoiceway.canbus.Haval;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;

/* JADX INFO: loaded from: classes.dex */
public class TDH6Service extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 2;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 9;
    public static final byte CAN_BASIC_INFO_CMD = 3;
    public static final byte CAN_CAR_AMPLIFIER_INFO_CMD = 49;
    public static final byte CAN_CAR_SLOPE_INFO_CMD = 17;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 106;
    public static final byte CAN_CAR_STATUS_INFO_CMD = 16;
    public static final byte CAN_KEY_CMD = 1;
    public static final byte CAN_LIGHT_SETUP_INFO_CMD = 4;
    public static final byte CAN_SEAT_STATUE_CMD = 19;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 103;
    public static final byte CAN_TURN_RIGHT_INFO_CMD = 11;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 104;
    public static final byte CAN_VERSION_CMD = 127;
    public static final byte CAN_WHEEL_TRACK_CMD = 6;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    protected static final String TAG = "TDH6Service";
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
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private static byte[] mAirDataold = new byte[11];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public int iAirMode;
    int iOutsideTmpBK;
    public int[] iRadarArray;
    private Handler mHandler;
    protected SysInforModule mModel;
    private TDClickEvent mTDClickEvt;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public TDH6Service(Context context) {
        super(context);
        this.mModel = new SysInforModule();
        this.iRadarArray = new int[8];
        this.mTDClickEvt = new TDClickEvent();
        this.iAirMode = 0;
        this.iOutsideTmpBK = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Haval.TDH6Service.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    TDH6Service.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4099) {
                    TDH6Service.this.showCarAirWnd();
                    return;
                }
                if (i == 4101) {
                    View view = TDH6Service.this.mCarAirView;
                    return;
                }
                if (i == TDH6Service.WHAT_HIDE_AIR_WND) {
                    Log.i(TDH6Service.TAG, "Hide Air Wnd");
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    TDH6Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    TDH6Service.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != TDH6Service.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                try {
                    if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                        TDH6Service.this.sendQToCan((byte) 6, (byte) 0);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                TDH6Service.this.mHandler.removeMessages(TDH6Service.WHAT_SEND_CAN_SYS_TIME_EVT);
                TDH6Service.this.mHandler.sendEmptyMessageDelayed(TDH6Service.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                if (TDH6Service.this.bFirstPowerOn) {
                    TDH6Service.this.bFirstPowerOn = false;
                    TDH6Service.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                    TDH6Service.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                    TDH6Service.this.sendQToCan((byte) 2, (byte) 0);
                    TDH6Service.this.sendQToCan((byte) 3, (byte) 0);
                    TDH6Service.this.sendQToCan((byte) 4, (byte) 0);
                    TDH6Service.this.sendQToCan((byte) 127, (byte) 0);
                    TDH6Service.this.SendCmdLstToCanbus(new byte[]{-1, 1, 127});
                }
            }
        };
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 2;
        iArr[2] = 30;
        iArr[3] = 40;
        iArr[4] = 50;
        iArr[5] = 60;
        iArr[6] = 80;
        iArr[7] = 110;
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        Log.i(TAG, "***TDH6Service****");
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
            bFirstRecAir = true;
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

    private void initCarAirWnd() {
        this.mCarAirView = setCarAirWnd(R.layout.activity_air_camry_low);
        initView();
    }

    private void initView() {
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnExitRearAir, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnRearAir, R.id.btnSportMode, R.id.btnNormalMode, R.id.btnAutoStartStop};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 21; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mTDClickEvt);
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mTDClickEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    class TDClickEvent implements View.OnClickListener, View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            return false;
        }

        TDClickEvent() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    TDH6Service.this.sendBuickAirkey(23, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(23, (byte) 0);
                    break;
                case R.id.btnAQS /* -1609955061 */:
                    TDH6Service.this.sendBuickAirkey(27, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(27, (byte) 0);
                    break;
                case R.id.btnAQSInout /* -1609955060 */:
                    TDH6Service.this.sendBuickAirkey(25, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    TDH6Service.this.sendBuickAirkey(21, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(21, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    TDH6Service.this.sendBuickAirkey(25, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    TDH6Service.this.sendBuickAirkey(33, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(33, (byte) 0);
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    TDH6Service.this.sendBuickAirkey(32, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(32, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    TDH6Service.this.sendBuickAirkey(16, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(16, (byte) 0);
                    break;
                case R.id.btnECO /* -1609954841 */:
                    TDH6Service.this.sendBuickAirkey(28, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(28, (byte) 0);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    TDH6Service.this.sendBuickAirkey(18, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(18, (byte) 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    TDH6Service.this.sendBuickAirkey(19, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(19, (byte) 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    TDH6Service.this.sendBuickAirkey(10, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(10, (byte) 0);
                    TDH6Service.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    TDH6Service.this.sendBuickAirkey(8, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(8, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    TDH6Service.this.sendBuickAirkey(7, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(7, (byte) 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    TDH6Service.this.sendBuickAirkey(9, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(9, (byte) 0);
                    TDH6Service.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    TDH6Service.this.sendBuickAirkey(3, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(3, (byte) 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    TDH6Service.this.sendBuickAirkey(2, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(2, (byte) 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    TDH6Service.this.sendBuickAirkey(11, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(11, (byte) 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (TDH6Service.this.iAirMode == 1) {
                        TDH6Service.this.iAirMode = 2;
                        TDH6Service.this.sendBuickAirkey(8, (byte) 1);
                        TDH6Service.this.sendBuickAirkey(8, (byte) 0);
                    } else if (TDH6Service.this.iAirMode == 2) {
                        TDH6Service.this.iAirMode = 3;
                        TDH6Service.this.sendBuickAirkey(6, (byte) 1);
                        TDH6Service.this.sendBuickAirkey(6, (byte) 0);
                    } else if (TDH6Service.this.iAirMode == 3) {
                        TDH6Service.this.iAirMode = 0;
                        TDH6Service.this.sendBuickAirkey(26, (byte) 1);
                        TDH6Service.this.sendBuickAirkey(26, (byte) 0);
                    } else {
                        TDH6Service.this.iAirMode = 1;
                        TDH6Service.this.sendBuickAirkey(7, (byte) 1);
                        TDH6Service.this.sendBuickAirkey(7, (byte) 0);
                    }
                    break;
                case R.id.btnPower /* -1609954624 */:
                    TDH6Service.this.sendBuickAirkey(1, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(1, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    TDH6Service.this.sendBuickAirkey(20, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(20, (byte) 0);
                    break;
                case R.id.btnRearAuto /* -1609954536 */:
                    TDH6Service.this.sendBuickAirkey(37, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(37, (byte) 0);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    TDH6Service.this.sendBuickAirkey(36, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(36, (byte) 0);
                    break;
                case R.id.btnRearFanDown /* -1609954530 */:
                    TDH6Service.this.sendBuickAirkey(39, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(39, (byte) 0);
                    break;
                case R.id.btnRearFanMid /* -1609954529 */:
                    TDH6Service.this.sendBuickAirkey(38, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(38, (byte) 0);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    TDH6Service.this.sendBuickAirkey(35, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(35, (byte) 0);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    TDH6Service.this.sendBuickAirkey(34, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(34, (byte) 0);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    TDH6Service.this.sendBuickAirkey(33, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(33, (byte) 0);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    TDH6Service.this.sendBuickAirkey(32, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(32, (byte) 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    TDH6Service.this.sendBuickAirkey(5, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(5, (byte) 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    TDH6Service.this.sendBuickAirkey(4, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(4, (byte) 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    TDH6Service.this.sendBuickAirkey(13, (byte) 1);
                    TDH6Service.this.sendBuickAirkey(13, (byte) 0);
                    break;
            }
        }
    }

    void sendBuickAirkey(int key, byte keyState) {
        SendCmdLstToCanbus(new byte[]{-32, 2, (byte) (key & 255), keyState});
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_START_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_END_EVT);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(TDH6Service.TAG, "onReceive WHAT_SHOW_WND");
                TDH6Service.this.mHandler.sendEmptyMessage(4099);
            } else {
                if (action.equals(EventUtils.WND_IN_TOP_EVENT)) {
                    return;
                }
                if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                    TDH6Service.this.mHandler.sendEmptyMessage(4101);
                } else if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                    TDH6Service.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                    TDH6Service.this.mHandler.sendEmptyMessage(4102);
                }
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Haval.TDH6Service.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    TDH6Service.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Haval.TDH6Service.1.1
                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                        }

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                TDH6Service.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(TDH6Service.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 1) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 2) {
                                OnHandleCanAirCmd(bydata);
                                return;
                            }
                            if (b == 3) {
                                OnHandleCanBasicStatusCmd(bydata);
                                return;
                            }
                            if (b == 4) {
                                OnHandleCanLightSetupInfoCmd(bydata);
                                return;
                            }
                            if (b == 6) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 9) {
                                OnHandleCanBackRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 11) {
                                OnHandleCanTurnRightCmd(bydata);
                                return;
                            }
                            if (b == 106) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 127) {
                                OnHandleCanVersionCmd(bydata);
                            } else if (b == 103) {
                                OnHandleCanTurnLightCmd(bydata);
                            } else {
                                if (b != 104) {
                                    return;
                                }
                                OnHandleCanCarEngineSpeedCmd(bydata);
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(TDH6Service.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 4) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 5) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 11) {
                                            BaseCan.g_byKeyVal = 116;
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
                                } else if (BaseCan.iCanCar_button == 5) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 17;
                                    }
                                } else if (BaseCan.iCanCar_button == 3) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 7;
                                    }
                                } else if (BaseCan.iCanCar_button == 4) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 8;
                                    }
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(TDH6Service.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                TDH6Service.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                TDH6Service.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                TDH6Service.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TDH6Service.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                TDH6Service.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TDH6Service.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                TDH6Service.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                TDH6Service.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                TDH6Service.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TDH6Service.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                TDH6Service.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (TDH6Service.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (TDH6Service.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (TDH6Service.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (TDH6Service.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (TDH6Service.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                TDH6Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & SupportMenu.USER_MASK;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = (SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / 141;
                            } else {
                                iBIT_ON = BaseCan.BIT_ON(i / 141, 7);
                                Log.i(TDH6Service.TAG, "==== iTrackTmp ===  " + iBIT_ON);
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            for (int i = 0; i <= 3; i++) {
                                int i2 = bydata[i + 4] / 2;
                                if (i2 >= 0 && i2 <= 7) {
                                    BaseCan.m_stHeadRadarInfo[i] = (byte) TDH6Service.this.iRadarArray[i2];
                                } else {
                                    BaseCan.m_stHeadRadarInfo[i] = (byte) TDH6Service.this.iRadarArray[0];
                                }
                            }
                            for (int i3 = 0; i3 <= 3; i3++) {
                                int i4 = bydata[i3 + 8] / 2;
                                if (i4 >= 0 && i4 <= 7) {
                                    BaseCan.m_stBackRadarInfo[i3] = (byte) TDH6Service.this.iRadarArray[i4];
                                } else {
                                    BaseCan.m_stBackRadarInfo[i3] = (byte) TDH6Service.this.iRadarArray[0];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(TDH6Service.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCan.m_stHeadRadarInfo[0] = (byte) TDH6Service.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCan.m_stHeadRadarInfo[1] = (byte) TDH6Service.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCan.m_stHeadRadarInfo[2] = (byte) TDH6Service.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCan.m_stHeadRadarInfo[3] = (byte) TDH6Service.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(TDH6Service.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(TDH6Service.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            boolean z = false;
                            if ((bydata[3] & 128) > 0) {
                                TDH6Service.this.mCarAirState.bAirOn = true;
                            } else {
                                TDH6Service.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TDH6Service.this.mCarAirState.bAcOn = true;
                            } else {
                                TDH6Service.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TDH6Service.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                TDH6Service.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TDH6Service.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                TDH6Service.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                TDH6Service.this.mCarAirState.bDualOn = true;
                            } else {
                                TDH6Service.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                TDH6Service.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                TDH6Service.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                TDH6Service.this.mCarAirState.bRearOn = true;
                            } else {
                                TDH6Service.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                TDH6Service.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                TDH6Service.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                TDH6Service.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                TDH6Service.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                TDH6Service.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                TDH6Service.this.mCarAirState.bFunDirectFoot = false;
                            }
                            TDH6Service.this.mCarAirState.byFunStrength = bydata[4] & 31;
                            setSwitchCanAirTemp(bydata[5] & 255, bydata[6] & 255);
                            if ((bydata[7] & 128) > 0) {
                                TDH6Service.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                TDH6Service.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            if (TDH6Service.this.iOutsideTmpBK != (bydata[8] & 255)) {
                                TDH6Service.this.iOutsideTmpBK = bydata[8] & 255;
                                String strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), (((double) ((bydata[8] & 255) - 80)) * 0.5d) + "°C", TDH6Service.this.mbTmpUnitC);
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                TDH6Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            boolean z2 = false;
                            for (int i = 0; i < 8; i++) {
                                if (i != 7 || ((bydata[7] & 128) != 0 && (bydata[7] & 128) != 1)) {
                                    if (bydata[i] != TDH6Service.mAirDataold[i]) {
                                        z2 = true;
                                    }
                                    TDH6Service.mAirDataold[i] = bydata[i];
                                }
                            }
                            if (BaseCan.bFirstRecAir) {
                                BaseCan.bFirstRecAir = false;
                            } else {
                                z = z2;
                            }
                            if (z) {
                                if (BaseCan.mApp.isHorizontal()) {
                                    TDH6Service.this.mHandler.sendEmptyMessage(4099);
                                }
                                TDH6Service.this.mHandler.sendEmptyMessage(4096);
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TDH6Service.this.mCarAirState);
                                TDH6Service.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        private void setSwitchCanAirTemp(int m_byLeftTemp, int m_byRighTemp) {
                            String string;
                            String string2;
                            if (m_byLeftTemp == 0) {
                                string = TDH6Service.this.mContext.getString(R.string.lbl_lo);
                            } else if (m_byLeftTemp == 32) {
                                string = TDH6Service.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (m_byLeftTemp < 1 || m_byLeftTemp > 31) ? "" : ((((double) m_byLeftTemp) * 0.5d) + 16.0d) + "°C";
                            }
                            String strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, TDH6Service.this.mbTmpUnitC);
                            if (!TDH6Service.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            TDH6Service.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            if (m_byRighTemp == 0) {
                                string2 = TDH6Service.this.mContext.getString(R.string.lbl_lo);
                            } else if (m_byRighTemp == 32) {
                                string2 = TDH6Service.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = (m_byRighTemp < 1 || m_byRighTemp > 31) ? "" : ((((double) m_byRighTemp) * 0.5d) + 16.0d) + "°C";
                            }
                            TDH6Service.this.mCarAirState.m_byRighTemp = TDH6Service.this.mCarAirState.bAirOn ? EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, TDH6Service.this.mbTmpUnitC) : "";
                        }

                        public void OnHandleCanTurnRightCmd(byte[] bydata) {
                            if ((bydata[3] & 255) == 1) {
                                Log.i(TDH6Service.TAG, "TurnLight Right On: ");
                                bydata[3] = -128;
                            } else if ((bydata[3] & 255) == 2) {
                                if (EventUtils.checkActivityIsRuning(TDH6Service.this.mContext, "com.szchoiceway.navigation", EventUtils.CAM_MODE_CLASS_NAME)) {
                                    bydata[3] = 0;
                                    Log.i(TDH6Service.TAG, "TurnLight Right Off 2: ");
                                } else {
                                    bydata[3] = -128;
                                    Log.i(TDH6Service.TAG, "TurnLight Right On 2: ");
                                }
                            } else {
                                Log.i(TDH6Service.TAG, "TurnLight Right Off: ");
                                bydata[3] = 0;
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            TDH6Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            TDH6Service tDH6Service = TDH6Service.this;
                            stBasicInfo stbasicinfo = TDH6Service.m_stBasicInfo;
                            int i = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                            stbasicinfo.iSpeedVal = i;
                            tDH6Service.iCarSpeed = i;
                            byte[] bArr = {(byte) TDH6Service.this.iCarSpeed, TDH6Service.this.byEngineSpeedH, TDH6Service.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TDH6Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            TDH6Service.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            TDH6Service.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) TDH6Service.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TDH6Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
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

                        public void OnHandleCanLightSetupInfoCmd(byte[] bydata) {
                            Log.i(TDH6Service.TAG, "OnHandleCanLightSetupInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            TDH6Service.m_stBasicInfo.iDomeLightDelayTimeSet = bydata[3] & 255;
                            TDH6Service.m_stBasicInfo.iFollowGohomeDelayTime = bydata[4] & 255;
                            TDH6Service.m_stBasicInfo.iSavingElecSet = bydata[5] & 255;
                            if ((bydata[6] & 1) > 0) {
                                TDH6Service.m_stBasicInfo.bRightViewAfterReversing = true;
                            } else {
                                TDH6Service.m_stBasicInfo.bRightViewAfterReversing = false;
                            }
                            if ((bydata[6] & 2) > 0) {
                                TDH6Service.m_stBasicInfo.bRightLightRight = true;
                            } else {
                                TDH6Service.m_stBasicInfo.bRightLightRight = false;
                            }
                            TDH6Service.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCarStatusInfoCmd(byte[] bydata) {
                            Log.i(TDH6Service.TAG, "OnHandleCanCarStatusInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            TDH6Service.m_stBasicInfo.iAtmosphericPressure = ((bydata[3] & 255) * 256) + (bydata[4] & 255);
                            TDH6Service.m_stBasicInfo.iEngineWaterTemperature = bydata[5] & 255;
                            TDH6Service.m_stBasicInfo.iTransmissionOilTemperature = bydata[6] & 255;
                            TDH6Service.m_stBasicInfo.iBatteryVoltage = bydata[7] & 255;
                            TDH6Service.m_stBasicInfo.iFrontWheelTorqueRatio = bydata[8] & 255;
                            if ((bydata[9] & 255) == 1) {
                                TDH6Service.m_stBasicInfo.bTrailer = true;
                            } else {
                                TDH6Service.m_stBasicInfo.bTrailer = false;
                            }
                            TDH6Service.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCarSlopeInfoCmd(byte[] bydata) {
                            Log.i(TDH6Service.TAG, "OnHandleCanCarSlopeInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                TDH6Service.m_stBasicInfo.bLRInclination = true;
                            } else {
                                TDH6Service.m_stBasicInfo.bLRInclination = false;
                            }
                            TDH6Service.m_stBasicInfo.iLRSlope = bydata[3] & 127;
                            if ((bydata[4] & 128) > 0) {
                                TDH6Service.m_stBasicInfo.bSteeringWheelSteeringAngle = true;
                            } else {
                                TDH6Service.m_stBasicInfo.bSteeringWheelSteeringAngle = false;
                            }
                            TDH6Service.m_stBasicInfo.iSteeringAngle = bydata[4] & 127;
                            if ((bydata[5] & 128) > 0) {
                                TDH6Service.m_stBasicInfo.bUpDownInclination = true;
                            } else {
                                TDH6Service.m_stBasicInfo.bUpDownInclination = false;
                            }
                            TDH6Service.m_stBasicInfo.bUpDownSlope = bydata[5] & 127;
                            TDH6Service.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanSeatStatusInfoCmd(byte[] bydata) {
                            Log.i(TDH6Service.TAG, "OnHandleCanSeatStatusInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            TDH6Service.m_stBasicInfo.iLeftSeatHot = bydata[3] & 15;
                            TDH6Service.m_stBasicInfo.iLeftSeatVentilation = (bydata[3] & 240) >> 4;
                            TDH6Service.m_stBasicInfo.iLeftMassage = bydata[4] & 15;
                            TDH6Service.m_stBasicInfo.iLeftLumbarSupport = (bydata[4] & 240) >> 4;
                            TDH6Service.m_stBasicInfo.iRightSeatHot = bydata[5] & 15;
                            TDH6Service.m_stBasicInfo.iRightSeatVentilation = (bydata[5] & 240) >> 4;
                            TDH6Service.m_stBasicInfo.iRightMassage = bydata[6] & 15;
                            TDH6Service.m_stBasicInfo.iRightLumbarSupport = (bydata[6] & 240) >> 4;
                            TDH6Service.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCarAmplifierInfoCmd(byte[] bydata) {
                            Log.i(TDH6Service.TAG, "OnHandleCanCarAmplifierInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            TDH6Service.m_stBasicInfo.iVolume = bydata[3] & 255;
                            TDH6Service.m_stBasicInfo.iBass = bydata[4] & 255;
                            TDH6Service.m_stBasicInfo.iMiddle = bydata[5] & 255;
                            TDH6Service.m_stBasicInfo.iTreble = bydata[6] & 255;
                            TDH6Service.m_stBasicInfo.iVolumeSpeed = bydata[7] & 255;
                            TDH6Service.m_stBasicInfo.iSurroundSound = bydata[8] & 255;
                            TDH6Service.m_stBasicInfo.iFader = bydata[9] & 255;
                            TDH6Service.m_stBasicInfo.iBalance = bydata[10] & 255;
                            TDH6Service.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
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

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 2, 51, 0};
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
        Log.i(TAG, "mCarAirState.m_byLeftTemp = " + this.mCarAirState.m_byLeftTemp);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        if (tempView != null) {
            tempView.setText(this.mCarAirState.m_byLeftTemp);
        }
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        if (tempView2 != null) {
            tempView2.setText(this.mCarAirState.m_byRighTemp);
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
        HorizonSeekBar horizonSeekBar;
        if (this.mCarAirView == null || (horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel)) == null) {
            return;
        }
        horizonSeekBar.setMax(8);
        if (level >= 9) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    public void OnStartActivity() {
        EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.H6_CONSOLE_CLASS_NAME);
    }
}
