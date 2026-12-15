package com.szchoiceway.canbus.BENZ;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.provider.Settings;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.timepicker.TimeModel;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.FengTian.FragmentToyotaMainHorizontal;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class TDLandRoverCan extends BaseCan {
    public static final byte CAN_CHEK_SCREEN_MODE = 114;
    public static final String CAN_EXIT_SYNC_EVT = "com.choiceway.eventcenter.CanUtils.CAN_EXIT_SYNC_EVT";
    public static final byte CAN_METER_INFO_CMD = 53;
    public static final byte CAN_MSG_AIR_INFO_CMD = 3;
    public static final byte CAN_MSG_AIR_SEAT_INFO_CMD = 7;
    public static final byte CAN_MSG_AIR_SET_INFO_CMD = 11;
    public static final byte CAN_MSG_BASIC_INFO = 1;
    public static final byte CAN_MSG_CAR_STATE = 56;
    public static final byte CAN_MSG_CAR_TYPE = 113;
    public static final byte CAN_MSG_CLIMATE_SEAT = 112;
    public static final byte CAN_MSG_DOOR_INFO = 6;
    public static final byte CAN_MSG_ECO_DATA_FUEL = 101;
    public static final byte CAN_MSG_ECO_DRIVE_MODE = 102;
    public static final byte CAN_MSG_ECO_JOURNEY_1 = 103;
    public static final byte CAN_MSG_ECO_JOURNEY_2 = 104;
    public static final byte CAN_MSG_ECO_JOURNEY_3 = 105;
    public static final byte CAN_MSG_ECO_JOURNEY_4 = 106;
    public static final byte CAN_MSG_ECO_JOURNEY_5 = 107;
    public static final byte CAN_MSG_ECO_JOURNEY_6 = 108;
    public static final byte CAN_MSG_ECO_JOURNEY_7 = 109;
    public static final byte CAN_MSG_FRONT_RADAR_INFO_CMD = 5;
    public static final byte CAN_MSG_OIL = 55;
    public static final byte CAN_MSG_REAR_RADAR_INFO_CMD = 4;
    public static final byte CAN_MSG_SWC_KEY = 2;
    public static final byte CAN_MSG_WHEEL_TRACK_CMD = 10;
    public static final byte CAN_VERSION_CMD = 48;
    private static final String REQUEST_DATA = "requestData";
    private static final int START_CLIMATE_FRAGMENT = 4151;
    private static final int START_SEAT_FRAGMENT = 4152;
    private static final int STAT_DRIVINGMODE_ACTIVITY = 13346;
    protected static final String TAG = "TDLandRoverCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_DELAY_TURN_LIGHT_INFO_EVT = 4163;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4150;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_BT_STATUS_EVT = 4148;
    private static final int WHAT_SEND_CAN_MAIL_VOL_EVT = 4149;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private boolean bFristDrivingMode;
    int downUpState;
    public int[] iRadarArray;
    private int idriveMode;
    private Handler mHandler;
    private Handler mHandlerr;
    protected SysInforModule mModel;
    public int mOutSideTempOld;
    int mScreenHeight;
    int mScreenWidth;
    private VWClickEvent mVWClickEvt;
    int mX;
    int mXpos;
    int mY;
    int mYpos;
    byte oldByte3;
    byte oldByte7;
    private static byte[] mAirDataold = new byte[16];
    private static byte[] mAirSeatDataold = new byte[12];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public static CarAirState mCarAirState = CarAirState.getCarAirStateInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public void languageSettings() {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public void setCarAmpSwitch(boolean bAmpOpen) {
    }

    public TDLandRoverCan(Context context) throws Throwable {
        super(context);
        this.mModel = new SysInforModule();
        this.mVWClickEvt = new VWClickEvent();
        this.iRadarArray = new int[11];
        this.mOutSideTempOld = -1;
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
        this.bFristDrivingMode = false;
        this.mHandlerr = new Handler(Looper.getMainLooper()) { // from class: com.szchoiceway.canbus.BENZ.TDLandRoverCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                if (msg.what == TDLandRoverCan.STAT_DRIVINGMODE_ACTIVITY) {
                    Intent intent = new Intent(TDLandRoverCan.this.mContext, (Class<?>) CarDriveModeActivity.class);
                    intent.putExtra(CarDriveModeActivity.drivingMode, msg.arg1);
                    intent.setFlags(268435456);
                    TDLandRoverCan.this.mContext.startActivity(intent);
                    return;
                }
                try {
                    if (msg.what == TDLandRoverCan.START_CLIMATE_FRAGMENT) {
                        Intent intent2 = new Intent("android.intent.action.MAIN");
                        intent2.addCategory("android.intent.category.LAUNCHER");
                        intent2.putExtra("FragmentPageNum", FragmentToyotaMainHorizontal.FRAGMENT_AIR_FANMODE);
                        intent2.putExtra("clearCache", true);
                        intent2.setComponent(new ComponentName("com.szchoiceway.canbus", "com.szchoiceway.canbus.MainActivity"));
                        intent2.setFlags(335544320);
                        TDLandRoverCan.this.mContext.startActivity(intent2);
                    } else {
                        if (msg.what != 4152) {
                            return;
                        }
                        Intent intent3 = new Intent("android.intent.action.MAIN");
                        intent3.addCategory("android.intent.category.LAUNCHER");
                        intent3.putExtra("FragmentPageNum", "LandRover_AirSeat");
                        intent3.putExtra("clearCache", true);
                        intent3.setComponent(new ComponentName("com.szchoiceway.canbus", "com.szchoiceway.canbus.MainActivity"));
                        intent3.setFlags(335544320);
                        TDLandRoverCan.this.mContext.startActivity(intent3);
                    }
                } catch (Exception unused) {
                }
            }
        };
        this.idriveMode = -88;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.TDLandRoverCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    TDLandRoverCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4099) {
                    TDLandRoverCan.this.showCarAirWnd();
                    return;
                }
                if (i == 4101) {
                    TDLandRoverCan.this.languageSettings();
                    return;
                }
                if (i != TDLandRoverCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    if (i == TDLandRoverCan.WHAT_SEND_ARM_SYS_TIME_EVT) {
                        TDLandRoverCan.this.sendSysRTCTimerToCan();
                        TDLandRoverCan.this.mHandler.removeMessages(TDLandRoverCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                        return;
                    } else {
                        if (i != TDLandRoverCan.WHAT_DELAY_TURN_LIGHT_INFO_EVT) {
                            return;
                        }
                        Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                        intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                        TDLandRoverCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        return;
                    }
                }
                if (TDLandRoverCan.this.bFirstPowerOn) {
                    TDLandRoverCan.this.bFirstPowerOn = false;
                    TDLandRoverCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    TDLandRoverCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 48});
                    TDLandRoverCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 6});
                    TDLandRoverCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 7});
                    TDLandRoverCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 8});
                    TDLandRoverCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 9});
                    byte[] bArr = {-47, 2, 0, 0};
                    if (TDLandRoverCan.this.mCarYear == 0) {
                        bArr[2] = 1;
                        bArr[3] = 13;
                    } else if (TDLandRoverCan.this.mCarYear == 1) {
                        bArr[2] = 1;
                        bArr[3] = 14;
                    } else if (TDLandRoverCan.this.mCarYear == 2) {
                        bArr[2] = 1;
                        bArr[3] = 17;
                    } else if (TDLandRoverCan.this.mCarYear == 3) {
                        bArr[2] = 1;
                        bArr[3] = -1;
                    } else if (TDLandRoverCan.this.mCarYear == 4) {
                        bArr[2] = 2;
                        bArr[3] = 10;
                    } else if (TDLandRoverCan.this.mCarYear == 5) {
                        bArr[2] = 2;
                        bArr[3] = 14;
                    } else if (TDLandRoverCan.this.mCarYear == 6) {
                        bArr[2] = 2;
                        bArr[3] = 17;
                    } else if (TDLandRoverCan.this.mCarYear == 7) {
                        bArr[2] = 2;
                        bArr[3] = -1;
                    } else if (TDLandRoverCan.this.mCarYear == 8) {
                        bArr[2] = 3;
                        bArr[3] = 12;
                    } else if (TDLandRoverCan.this.mCarYear == 9) {
                        bArr[2] = 3;
                        bArr[3] = 13;
                    } else if (TDLandRoverCan.this.mCarYear == 10) {
                        bArr[2] = 3;
                        bArr[3] = 16;
                    } else if (TDLandRoverCan.this.mCarYear == 11) {
                        bArr[2] = 3;
                        bArr[3] = 17;
                    } else if (TDLandRoverCan.this.mCarYear == 12) {
                        bArr[2] = 3;
                        bArr[3] = -1;
                    } else if (TDLandRoverCan.this.mCarYear == 13) {
                        bArr[2] = 2;
                        bArr[3] = 14;
                    } else if (TDLandRoverCan.this.mCarYear == 14) {
                        bArr[2] = 2;
                        bArr[3] = 17;
                    } else if (TDLandRoverCan.this.mCarYear == 15) {
                        bArr[2] = 3;
                        bArr[3] = 13;
                    } else if (TDLandRoverCan.this.mCarYear == 16) {
                        bArr[2] = 3;
                        bArr[3] = 17;
                    }
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    TDLandRoverCan.this.setCarAmpSwitch(true);
                    TDLandRoverCan.this.SendAirCmdToCanbus(bArr);
                }
            }
        };
        this.oldByte7 = (byte) -1;
        this.oldByte3 = (byte) -1;
        mApp.getConfig().loadConfig(mApp.getCanCarType(), mApp.getAirSupplierID(), mApp.getmCustomerType(), mApp.getCarYear());
        Log.i(TAG, "handleMessage getCarSoundType(): " + mApp.getConfig().getCarSoundType());
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_BT_STATUS_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 2;
        iArr[2] = 10;
        iArr[3] = 30;
        iArr[4] = 40;
        iArr[5] = 50;
        iArr[6] = 60;
        iArr[7] = 80;
        iArr[8] = 100;
        iArr[9] = 120;
        iArr[10] = 159;
        Log.i(TAG, "***TDLandRoverCan****");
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
        setCarAmpSwitch(false);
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
        this.mCarAirView = setCarAirWnd(R.layout.activity_air_benchi_chwy);
        initView();
    }

    private void initView() {
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnExitRearAir, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnRearAir, R.id.btnHuafen, R.id.btnNormalMode, R.id.btnRearLock};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 21; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mVWClickEvt);
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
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

    class VWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        VWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (TDLandRoverCan.this.mBtnDelLongClick != null) {
                    TDLandRoverCan.this.mBtnDelLongClick.exitThread();
                    TDLandRoverCan.this.mBtnDelLongClick = null;
                }
                TDLandRoverCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                TDLandRoverCan.this.mBtnDelLongClick.setView(v, this, this);
                TDLandRoverCan.this.mBtnDelLongClick.start();
                TDLandRoverCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (TDLandRoverCan.this.mBtnDelLongClick != null) {
                return TDLandRoverCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            byte[] bArr = {-58, 2, -84, 1};
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    bArr[3] = 1;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    bArr[3] = 23;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    bArr[3] = 3;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    bArr[3] = 24;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    bArr[3] = 5;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[3] = 40;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    TDLandRoverCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[3] = 39;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    TDLandRoverCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[3] = 36;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[3] = 35;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    bArr[3] = 32;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    bArr[3] = 1;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    bArr[3] = 6;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[3] = 38;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[3] = 37;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            byte[] bArr = {-58, 2, -84, 1};
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[3] = 40;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[3] = 39;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[3] = 36;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[3] = 35;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[3] = 38;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[3] = 37;
                    TDLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    break;
            }
            return false;
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        intentFilter.addAction(EventUtils.MCU_MSG_MUTE_STATE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_CONTACT_NUM);
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.DATE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
        intentFilter.addAction(EventUtils.ACTION_ACC_OPEN_CLOSE_EVT);
        intentFilter.addAction(REQUEST_DATA);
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
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                return;
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                Log.i(TDLandRoverCan.TAG, "****VALID_MODE_INFOR_CHANGE****");
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL) || action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                TDLandRoverCan.this.mBaseHandler.removeMessages(4097);
                TDLandRoverCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(TDLandRoverCan.TAG, "onReceive WHAT_SHOW_WND");
                TDLandRoverCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT) || action.equals("com.szchoiceway.eventservice.navmode")) {
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                TDLandRoverCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                TDLandRoverCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                TDLandRoverCan.this.mHandler.sendEmptyMessage(4102);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_CONTACT_NUM)) {
                String stringExtra = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                Log.i(TDLandRoverCan.TAG, "ConTract num 0 = " + stringExtra);
                if (stringExtra == null) {
                    stringExtra = "";
                }
                Log.i(TDLandRoverCan.TAG, "ConTract num = " + stringExtra);
                return;
            }
            if (action.equals("android.intent.action.TIME_TICK")) {
                Log.i(TDLandRoverCan.TAG, "onReceive Intent.ACTION_TIME_TICK");
                TDLandRoverCan.this.mHandler.sendEmptyMessageDelayed(TDLandRoverCan.WHAT_SEND_ARM_SYS_TIME_EVT, 0L);
                return;
            }
            if (action.equals("android.intent.action.TIME_SET")) {
                Log.i(TDLandRoverCan.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
                TDLandRoverCan.this.mHandler.sendEmptyMessageDelayed(TDLandRoverCan.WHAT_SEND_ARM_SYS_TIME_EVT, 0L);
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                TDLandRoverCan.this.mX = intent.getIntExtra("xx", 0);
                TDLandRoverCan.this.mY = intent.getIntExtra("yy", 0);
                TDLandRoverCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                TDLandRoverCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                TDLandRoverCan.this.downUpState = intent.getIntExtra("State", 0);
                TDLandRoverCan tDLandRoverCan = TDLandRoverCan.this;
                tDLandRoverCan.mXpos = (int) (((((double) tDLandRoverCan.mX) * 1.0d) / ((double) TDLandRoverCan.this.mScreenWidth)) * 255.0d);
                TDLandRoverCan tDLandRoverCan2 = TDLandRoverCan.this;
                tDLandRoverCan2.mYpos = (int) (((((double) (tDLandRoverCan2.mScreenHeight - TDLandRoverCan.this.mY)) * 1.0d) / ((double) TDLandRoverCan.this.mScreenHeight)) * 255.0d);
                TDLandRoverCan tDLandRoverCan3 = TDLandRoverCan.this;
                tDLandRoverCan3.sendTouchPosTDFord(tDLandRoverCan3.mXpos, TDLandRoverCan.this.mYpos, TDLandRoverCan.this.downUpState);
                return;
            }
            if (action.equals(EventUtils.ACTION_ACC_OPEN_CLOSE_EVT)) {
                Log.i(TDLandRoverCan.TAG, "iAccStatus = " + intent.getIntExtra("ACC_Status", 0));
            } else if (TDLandRoverCan.REQUEST_DATA.equals(action)) {
                Log.i(TDLandRoverCan.TAG, "onReceive: REQUEST_DATA");
                TDLandRoverCan.this.sendCanCarFuelInfoCustomerui();
                TDLandRoverCan.this.sendCanNewCarAirDataInfoEvt();
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.TDLandRoverCan.3
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    TDLandRoverCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.TDLandRoverCan.3.1
                        private byte byRightData = 0;

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                TDLandRoverCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(TDLandRoverCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            Log.i(TDLandRoverCan.TAG, "***processCmd***: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[1];
                            if (b == 10) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 11) {
                                OnHandleCanAirSetInfoCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 53) {
                                OnHandleCanCarMeterInfoCmd(bydata);
                                return;
                            }
                            if (b == 112) {
                                OnHandleCanClimateSeat(bydata);
                                return;
                            }
                            if (b == 114) {
                                OnHandleCanScreenMode(bydata);
                                return;
                            }
                            if (b == 55) {
                                OnHandleCanOilInfoCmd(bydata);
                                return;
                            }
                            if (b != 56) {
                                switch (b) {
                                    case 1:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                    case 2:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 3:
                                        OnHandleCanAirCmd(bydata);
                                        break;
                                    case 4:
                                        OnHandleCanBackRadarInfoCmd(bydata);
                                        break;
                                    case 5:
                                        OnHandleCanFrontRadarInfoCmd(bydata);
                                        break;
                                    case 6:
                                        OnHandleCanDoorStatusCmd(bydata);
                                        break;
                                    case 7:
                                        OnHandleCanAirSeatInfoCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 101:
                                                OnHandleCanEcoDataFuelCmd(bydata);
                                                break;
                                            case 102:
                                                OnHandleCanEcoDriveModeCmd(bydata);
                                                break;
                                            case 103:
                                                OnHandleCanEcoJoureny1Cmd(bydata);
                                                break;
                                            case 104:
                                                OnHandleCanEcoJoureny2Cmd(bydata);
                                                break;
                                            case 105:
                                                OnHandleCanEcoJoureny3Cmd(bydata);
                                                break;
                                            case 106:
                                                OnHandleCanEcoJoureny4Cmd(bydata);
                                                break;
                                            case 107:
                                                OnHandleCanEcoJoureny5Cmd(bydata);
                                                break;
                                            case 108:
                                                OnHandleCanEcoJoureny6Cmd(bydata);
                                                break;
                                            case 109:
                                                OnHandleCanEcoJoureny7Cmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanCarStateInfoCmd(bydata);
                        }

                        public void OnHandleCanScreenMode(byte[] bydata) {
                            Log.i(TDLandRoverCan.TAG, "OnHandleCanScreenMode: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 255) == 1) {
                                TDLandRoverCan.this.sendBroadcastCanKeyExtra(TDLandRoverCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 114);
                            } else {
                                TDLandRoverCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_EXIT_SYNC_EVT"), UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bArr) {
                            if (bArr == null || bArr.length < 7) {
                                return;
                            }
                            Log.i(TDLandRoverCan.TAG, "******OnHandleCanBasicStatusCmd*****: " + EventUtils.bytesToHexString(bArr));
                            if ((bArr[6] & 128) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bBackRadarSwitchOn = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bBackRadarSwitchOn = false;
                            }
                            if ((bArr[6] & 64) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bParkingAide = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bParkingAide = false;
                            }
                            Settings.System.putInt(TDLandRoverCan.this.mContext.getContentResolver(), "BackRadarSwitch", TDLandRoverCan.m_stBasicInfo.bBackRadarSwitchOn ? 1 : 0);
                            Settings.System.putInt(TDLandRoverCan.this.mContext.getContentResolver(), "ParkingAide", TDLandRoverCan.m_stBasicInfo.bParkingAide ? 1 : 0);
                            TDLandRoverCan.this.mContext.sendBroadcast(new Intent("refreshPark"));
                            TDLandRoverCan.m_stBasicInfo.iRadarSound2 = bArr[7] & 255;
                            Intent intent = new Intent(EventUtils.ZXW_TD_LANDROVER_ACTION_CAR_360_EVT);
                            intent.putExtra(EventUtils.ZXW_TD_LANDROVER_ACTION_CAR_360_EVT_DATA, bArr);
                            TDLandRoverCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            Intent intent2 = new Intent(EventUtils.ZXW_TD_LANDROVER_ACTION_CAR_RADAR_EVT);
                            intent2.putExtra("radarSound", TDLandRoverCan.m_stBasicInfo.iRadarSound2);
                            TDLandRoverCan.this.mContext.sendBroadcast(intent2);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata == null || bydata.length < 5) {
                                return;
                            }
                            Log.i(TDLandRoverCan.TAG, "******OnHandleCanKeyCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(TDLandRoverCan.TAG, "iCanCar_button WT == " + BaseCan.iCanCar_button);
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
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 6) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 7 || BaseCan.iCanCar_button == 8) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 11) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 12) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 13) {
                                            BaseCan.g_byKeyVal = 6;
                                        } else if (BaseCan.iCanCar_button == 14) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 15) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 16) {
                                            BaseCan.g_byKeyVal = 85;
                                        } else if (BaseCan.iCanCar_button == 21) {
                                            BaseCan.g_byKeyVal = 54;
                                        } else if (BaseCan.iCanCar_button == 22) {
                                            BaseCan.g_byKeyVal = 55;
                                        } else if (BaseCan.iCanCar_button == 23) {
                                            BaseCan.g_byKeyVal = 242;
                                        } else if (BaseCan.iCanCar_button == 24) {
                                            BaseCan.g_byKeyVal = 1;
                                        } else if (BaseCan.iCanCar_button == 25) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 26) {
                                            BaseCan.g_byKeyVal = 85;
                                        } else if (BaseCan.iCanCar_button == 27) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 28) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 32) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 33) {
                                            BaseCan.g_byKeyVal = 54;
                                        } else if (BaseCan.iCanCar_button == 34) {
                                            BaseCan.g_byKeyVal = 9;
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
                            if (bydata[3] == 17) {
                                BaseCan.g_byKeyVal = 0;
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                TDLandRoverCan.this.setMainVol(true, bydata[4]);
                            } else if (bydata[3] == 18) {
                                BaseCan.g_byKeyVal = 0;
                                TDLandRoverCan.this.setMainVol(false, bydata[4]);
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                            } else if (bydata[3] == 19) {
                                BaseCan.g_byKeyVal = 2;
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                            } else if (bydata[3] == 20) {
                                BaseCan.g_byKeyVal = 3;
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(TDLandRoverCan.TAG, "Can key Num WT== " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                TDLandRoverCan.this.sendBroadcastCanKeyExtra(TDLandRoverCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(TDLandRoverCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null || bydata.length < 15) {
                                return;
                            }
                            boolean z = false;
                            if ((bydata[3] & 128) > 0) {
                                TDLandRoverCan.mCarAirState.bAirOn = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TDLandRoverCan.mCarAirState.bAcOn = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bAcOn = false;
                            }
                            int i = (bydata[3] >> 4) & 3;
                            if (i == 1) {
                                TDLandRoverCan.mCarAirState.bOutCircleOn = true;
                            } else if (i != 2 && i == 3) {
                                TDLandRoverCan.mCarAirState.bOutCircleOn = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TDLandRoverCan.mCarAirState.bSmallAutoOn = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                TDLandRoverCan.mCarAirState.bDualOn = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                TDLandRoverCan.mCarAirState.bMaxFrontOn = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                TDLandRoverCan.mCarAirState.bAcMax = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                TDLandRoverCan.mCarAirState.bFunDirectHead = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                TDLandRoverCan.mCarAirState.bFunDirectLevel = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                TDLandRoverCan.mCarAirState.bFunDirectFoot = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bFunDirectFoot = false;
                            }
                            TDLandRoverCan.mCarAirState.byFunStrength = bydata[4] & 15;
                            if ((bydata[7] & 64) > 0) {
                                TDLandRoverCan.mCarAirState.bFrontHotOn = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bFrontHotOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                TDLandRoverCan.mCarAirState.bRearOn = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bRearOn = false;
                            }
                            TDLandRoverCan.mCarAirState.iAInOutCircleOn = (bydata[7] >> 4) & 3;
                            if ((bydata[7] & 8) > 0) {
                                TDLandRoverCan.mCarAirState.m_byTempUnit = 1;
                            } else {
                                TDLandRoverCan.mCarAirState.m_byTempUnit = 0;
                            }
                            if ((bydata[7] & 4) > 0) {
                                TDLandRoverCan.mCarAirState.iAAirCircleOn = 1;
                            } else {
                                TDLandRoverCan.mCarAirState.iAAirCircleOn = 0;
                            }
                            byte b = bydata[7];
                            byte b2 = bydata[7];
                            switchAirTemp(bydata[5] & 255, bydata[6] & 255, bydata[10] & 255, bydata[11] & 255);
                            TDLandRoverCan.mCarAirState.m_OutSideTemp = bydata[8] & 255;
                            if ((bydata[9] & 128) > 0) {
                                TDLandRoverCan.mCarAirState.bRearAirOn = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bRearAirOn = false;
                            }
                            if ((bydata[9] & 64) > 0) {
                                TDLandRoverCan.mCarAirState.bRearFunDirectLevel = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bRearFunDirectLevel = false;
                            }
                            if ((bydata[9] & 32) > 0) {
                                TDLandRoverCan.mCarAirState.bRearFunDirectFoot = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bRearFunDirectFoot = false;
                            }
                            if ((bydata[9] & 16) > 0) {
                                TDLandRoverCan.mCarAirState.bRearAutoOn = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bRearAutoOn = false;
                            }
                            TDLandRoverCan.mCarAirState.byRearFunStrength = 15 & bydata[9];
                            int i2 = bydata[12] & 3;
                            if (i2 == 1) {
                                TDLandRoverCan.mCarAirState.bFunDirectLevel = true;
                                TDLandRoverCan.mCarAirState.bFunDirectFoot = false;
                            } else if (i2 == 2) {
                                TDLandRoverCan.mCarAirState.bFunDirectLevel = true;
                                TDLandRoverCan.mCarAirState.bFunDirectFoot = true;
                            } else if (i2 == 3) {
                                TDLandRoverCan.mCarAirState.bFunDirectLevel = false;
                                TDLandRoverCan.mCarAirState.bFunDirectFoot = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bFunDirectLevel = false;
                                TDLandRoverCan.mCarAirState.bFunDirectFoot = false;
                            }
                            int i3 = (bydata[12] >> 2) & 3;
                            if (i3 == 1) {
                                TDLandRoverCan.mCarAirState.bFunDirectLevel_Right = true;
                                TDLandRoverCan.mCarAirState.bFunDirectFoot_Right = false;
                            } else if (i3 == 2) {
                                TDLandRoverCan.mCarAirState.bFunDirectLevel_Right = true;
                                TDLandRoverCan.mCarAirState.bFunDirectFoot_Right = true;
                            } else if (i3 == 3) {
                                TDLandRoverCan.mCarAirState.bFunDirectLevel_Right = false;
                                TDLandRoverCan.mCarAirState.bFunDirectFoot_Right = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bFunDirectLevel_Right = false;
                                TDLandRoverCan.mCarAirState.bFunDirectFoot_Right = false;
                            }
                            if ((bydata[12] & 16) > 0) {
                                TDLandRoverCan.mCarAirState.bFunDirectHead = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[12] & 32) > 0) {
                                TDLandRoverCan.mCarAirState.bRearviewMirrorOn = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bRearviewMirrorOn = false;
                            }
                            if ((bydata[12] & 64) > 0) {
                                TDLandRoverCan.mCarAirState.bLeftAuto = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bLeftAuto = false;
                            }
                            if ((bydata[12] & 128) > 0) {
                                TDLandRoverCan.mCarAirState.bRightAuto = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bRightAuto = false;
                            }
                            int i4 = bydata[13] & 3;
                            if (i4 == 1) {
                                TDLandRoverCan.mCarAirState.bRearFunDirectLevel = true;
                                TDLandRoverCan.mCarAirState.bRearFunDirectFoot = false;
                            } else if (i4 == 2) {
                                TDLandRoverCan.mCarAirState.bRearFunDirectLevel = true;
                                TDLandRoverCan.mCarAirState.bRearFunDirectFoot = true;
                            } else if (i4 == 3) {
                                TDLandRoverCan.mCarAirState.bRearFunDirectLevel = false;
                                TDLandRoverCan.mCarAirState.bRearFunDirectFoot = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bRearFunDirectLevel = false;
                                TDLandRoverCan.mCarAirState.bRearFunDirectFoot = false;
                            }
                            int i5 = (bydata[13] >> 2) & 3;
                            if (i5 == 1) {
                                TDLandRoverCan.mCarAirState.bRearFunDirectLevel_Right = true;
                                TDLandRoverCan.mCarAirState.bRearFunDirectFoot_Right = false;
                            } else if (i5 == 2) {
                                TDLandRoverCan.mCarAirState.bRearFunDirectLevel_Right = true;
                                TDLandRoverCan.mCarAirState.bRearFunDirectFoot_Right = true;
                            } else if (i5 == 3) {
                                TDLandRoverCan.mCarAirState.bRearFunDirectLevel_Right = false;
                                TDLandRoverCan.mCarAirState.bRearFunDirectFoot_Right = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bRearFunDirectLevel_Right = false;
                                TDLandRoverCan.mCarAirState.bRearFunDirectFoot_Right = false;
                            }
                            if ((bydata[13] & 32) > 0) {
                                TDLandRoverCan.mCarAirState.bRearLock = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[13] & 64) > 0) {
                                TDLandRoverCan.mCarAirState.bRearLeftAuto = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bRearLeftAuto = false;
                            }
                            if ((bydata[13] & 128) > 0) {
                                TDLandRoverCan.mCarAirState.bRearRightAuto = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bRearRightAuto = false;
                            }
                            if ((bydata[14] & 1) > 0) {
                                TDLandRoverCan.mCarAirState.bRearMode = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bRearMode = false;
                            }
                            if ((bydata[14] & 2) > 0) {
                                TDLandRoverCan.mCarAirState.bECOOn = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bECOOn = false;
                            }
                            if ((bydata[14] & 4) > 0) {
                                TDLandRoverCan.mCarAirState.bMONO = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bMONO = false;
                            }
                            if ((bydata[14] & 8) > 0) {
                                TDLandRoverCan.mCarAirState.bNanoeOn = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bNanoeOn = false;
                            }
                            if (!Arrays.equals(bydata, TDLandRoverCan.mAirDataold)) {
                                ArrayCopyUtil.arraycopy(bydata, 0, TDLandRoverCan.mAirDataold, 0, bydata.length);
                                z = true;
                            }
                            Log.i(TDLandRoverCan.TAG, "OnHandleCanAirCmd: " + z);
                            if (z) {
                                TDLandRoverCan.this.mHandler.sendEmptyMessage(4096);
                                TDLandRoverCan.this.sendCanNewCarAirDataInfoEvt();
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:14:0x0092  */
                        /* JADX WARN: Code duplicated, block: B:38:0x0101  */
                        /* JADX WARN: Code duplicated, block: B:62:0x016f  */
                        /* JADX WARN: Code duplicated, block: B:83:0x01d6  */
                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String strLoadTempText;
                            String strLoadTempText2;
                            String strLoadTempText3;
                            Log.i(TDLandRoverCan.TAG, "switchAirTemp:leftTemp " + leftTemp + " rightTemp  " + rightTemp + " rearLeftTemp  " + rearLeftTemp + " rearRightTemp " + rearRightTemp);
                            String strLoadTempText4 = "HI";
                            if (leftTemp == 0) {
                                strLoadTempText = "LO";
                            } else if (leftTemp == 127) {
                                strLoadTempText = "HI";
                            } else if (leftTemp == 255) {
                                strLoadTempText = "";
                            } else if (TDLandRoverCan.mCarAirState.m_byTempUnit == 1) {
                                if (leftTemp < 1 || leftTemp > 90) {
                                    strLoadTempText = "";
                                } else {
                                    strLoadTempText = leftTemp + "°F";
                                }
                            } else if (leftTemp < 30 || leftTemp > 64) {
                                strLoadTempText = "";
                            } else {
                                strLoadTempText = (((double) leftTemp) * 0.5d) + "°C";
                            }
                            if (!TDLandRoverCan.this.tempEndWithF(strLoadTempText)) {
                                strLoadTempText = EventUtils.LoadTempText(TDLandRoverCan.this.mContext, strLoadTempText, TDLandRoverCan.this.mbTmpUnitC);
                            }
                            if (!TDLandRoverCan.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            TDLandRoverCan.mCarAirState.m_byLeftTemp = strLoadTempText;
                            if (rightTemp == 0) {
                                strLoadTempText2 = "LO";
                            } else if (rightTemp == 127) {
                                strLoadTempText2 = "HI";
                            } else if (rightTemp == 255) {
                                strLoadTempText2 = "";
                            } else if (TDLandRoverCan.mCarAirState.m_byTempUnit == 1) {
                                if (rightTemp < 1 || rightTemp > 90) {
                                    strLoadTempText2 = "";
                                } else {
                                    strLoadTempText2 = rightTemp + "°F";
                                }
                            } else if (rightTemp < 30 || rightTemp > 64) {
                                strLoadTempText2 = "";
                            } else {
                                strLoadTempText2 = (((double) rightTemp) * 0.5d) + "°C";
                            }
                            if (!TDLandRoverCan.this.tempEndWithF(strLoadTempText2)) {
                                strLoadTempText2 = EventUtils.LoadTempText(TDLandRoverCan.this.mContext, strLoadTempText2, TDLandRoverCan.this.mbTmpUnitC);
                            }
                            if (!TDLandRoverCan.mCarAirState.bAirOn) {
                                strLoadTempText2 = "";
                            }
                            TDLandRoverCan.mCarAirState.m_byRighTemp = strLoadTempText2;
                            if (rearLeftTemp == 0) {
                                strLoadTempText3 = "LO";
                            } else if (rearLeftTemp == 127) {
                                strLoadTempText3 = "HI";
                            } else if (rearLeftTemp == 255) {
                                strLoadTempText3 = "";
                            } else if (TDLandRoverCan.mCarAirState.m_byTempUnit == 1) {
                                if (rearLeftTemp < 1 || rearLeftTemp > 90) {
                                    strLoadTempText3 = "";
                                } else {
                                    strLoadTempText3 = rearLeftTemp + "°F";
                                }
                            } else if (rearLeftTemp < 30 || rearLeftTemp > 64) {
                                strLoadTempText3 = "";
                            } else {
                                strLoadTempText3 = (((double) rearLeftTemp) * 0.5d) + "°C";
                            }
                            if (!TDLandRoverCan.this.tempEndWithF(strLoadTempText3)) {
                                strLoadTempText3 = EventUtils.LoadTempText(TDLandRoverCan.this.mContext, strLoadTempText3, TDLandRoverCan.this.mbTmpUnitC);
                            }
                            TDLandRoverCan.mCarAirState.m_byRearLeftTemp = strLoadTempText3;
                            if (rearRightTemp == 0) {
                                strLoadTempText4 = "LO";
                            } else if (rearRightTemp != 127) {
                                if (rearRightTemp == 255) {
                                    strLoadTempText4 = "";
                                } else if (TDLandRoverCan.mCarAirState.m_byTempUnit == 1) {
                                    if (rearRightTemp < 1 || rearRightTemp > 90) {
                                        strLoadTempText4 = "";
                                    } else {
                                        strLoadTempText4 = rearRightTemp + "°F";
                                    }
                                } else if (rearRightTemp < 30 || rearRightTemp > 64) {
                                    strLoadTempText4 = "";
                                } else {
                                    strLoadTempText4 = (((double) rearRightTemp) * 0.5d) + "°C";
                                }
                            }
                            if (!TDLandRoverCan.this.tempEndWithF(strLoadTempText4)) {
                                strLoadTempText4 = EventUtils.LoadTempText(TDLandRoverCan.this.mContext, strLoadTempText4, TDLandRoverCan.this.mbTmpUnitC);
                            }
                            TDLandRoverCan.mCarAirState.m_byRearRighTemp = strLoadTempText4;
                        }

                        public void OnHandleCanAirSetInfoCmd(byte[] bydata) {
                            if (bydata == null || bydata.length < 7) {
                                return;
                            }
                            Log.i(TDLandRoverCan.TAG, "OnHandleCanAirSetInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bAutoHeatedWindshieldFrontWindow = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bAutoHeatedWindshieldFrontWindow = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bAutoHeatedWindshieldRearWindow = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bAutoHeatedWindshieldRearWindow = false;
                            }
                            TDLandRoverCan.m_stBasicInfo.iAutoSupplyElectricOrAutoPowerSupply = (bydata[3] >> 2) & 3;
                            TDLandRoverCan.m_stBasicInfo.iSensitivity = (bydata[3] >> 4) & 3;
                            TDLandRoverCan.m_stBasicInfo.iAutoAirVolume = (bydata[3] >> 6) & 3;
                            TDLandRoverCan.m_stBasicInfo.iAirCleaningOrAutoSensing = bydata[4] & 3;
                            TDLandRoverCan.m_stBasicInfo.iAutoVentilation = 3 & (bydata[4] >> 2);
                            if ((bydata[4] & 128) > 0) {
                                TDLandRoverCan.m_stBasicInfo.iLeftRightRudder = 1;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.iLeftRightRudder = 0;
                            }
                            if ((bydata[5] & 1) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bFrontAirWindDirection = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bFrontAirWindDirection = false;
                            }
                            if ((bydata[5] & 2) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bFrontAirWindSeatHot = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bFrontAirWindSeatHot = false;
                            }
                            if ((bydata[5] & 4) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bFrontAirWindSeatCold = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bFrontAirWindSeatCold = false;
                            }
                            if ((bydata[5] & 8) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bFrontAirWindSeatMassage = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bFrontAirWindSeatMassage = false;
                            }
                            if ((bydata[5] & 16) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bRearAirConditioner = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bRearAirConditioner = false;
                            }
                            if ((bydata[5] & 32) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bRearAirSeatHot = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bRearAirSeatHot = false;
                            }
                            if ((bydata[5] & 64) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bRearAirSeatCold = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bRearAirSeatCold = false;
                            }
                            if ((bydata[5] & 128) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bRearAirSeatMassage = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bRearAirSeatMassage = false;
                            }
                            if ((bydata[6] & 1) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bFRAirFunLevelSynchronousControlOrNot = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bFRAirFunLevelSynchronousControlOrNot = false;
                            }
                            if ((bydata[6] & 2) > 0) {
                                TDLandRoverCan.m_stBasicInfo.b3or4TempZone = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.b3or4TempZone = false;
                            }
                            TDLandRoverCan.this.getContext().sendBroadcastAsUser(new Intent(CanUtils.CAN_CAR_AIR_SETTING_INFO_EVT), UserHandle.ALL);
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(TDLandRoverCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null || bydata.length < 6) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                int i2 = bydata[i + 3] & 255;
                                if (i2 >= 0 && i2 <= 10) {
                                    BaseCan.m_stBackRadarInfo[i] = (byte) TDLandRoverCan.this.iRadarArray[i2];
                                }
                            }
                            TDLandRoverCan.m_stBasicInfo.iRadarSound = bydata[7] & 255;
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            EventUtils.sendBroadcastRadar(BaseCan.mApp.getApplicationContext(), EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(TDLandRoverCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null || bydata.length < 6) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                int i2 = bydata[i + 3] & 255;
                                if (i2 >= 0 && i2 <= 10) {
                                    BaseCan.m_stHeadRadarInfo[i] = (byte) TDLandRoverCan.this.iRadarArray[i2];
                                }
                            }
                            EventUtils.sendBroadcastRadar(BaseCan.mApp.getApplicationContext(), EventUtils.MCU_CAR_CAN_RADAR_INFO, new byte[]{1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]});
                        }

                        public void OnHandleCanDoorStatusCmd(byte[] bydata) {
                            if (bydata == null || bydata.length < 4) {
                                return;
                            }
                            Log.i(TDLandRoverCan.TAG, "OnHandleCanDoorStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 255);
                            if ((bydata[3] & 128) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (TDLandRoverCan.this.bYouTai) {
                                if (TDLandRoverCan.m_stBasicInfo.bDoorFLeftOn) {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                                } else {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                                }
                                if (TDLandRoverCan.m_stBasicInfo.bDoorFRightOn) {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                                } else {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                                }
                            } else {
                                if (TDLandRoverCan.m_stBasicInfo.bDoorFLeftOn) {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                                } else {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                                }
                                if (TDLandRoverCan.m_stBasicInfo.bDoorFRightOn) {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                                } else {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                                }
                            }
                            if (TDLandRoverCan.this.bRearDoorSet) {
                                if (TDLandRoverCan.m_stBasicInfo.bDoorRLeftOn) {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                                } else {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                                }
                                if (TDLandRoverCan.m_stBasicInfo.bDoorRRightOn) {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                                } else {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                                }
                            } else {
                                if (TDLandRoverCan.m_stBasicInfo.bDoorRLeftOn) {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                                } else {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                                }
                                if (TDLandRoverCan.m_stBasicInfo.bDoorRRightOn) {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                                } else {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                                }
                            }
                            if (TDLandRoverCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (TDLandRoverCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                TDLandRoverCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                Intent intent2 = new Intent(EventUtils.ACCORD_DOOR_INFO2);
                                intent2.putExtra(EventUtils.CAR_DOOR_DATA, bydata[3]);
                                TDLandRoverCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanAirSeatInfoCmd(byte[] bydata) {
                            Log.i(TDLandRoverCan.TAG, "OnHandleCanAirSeatInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null || bydata.length < 11) {
                                return;
                            }
                            TDLandRoverCan.mCarAirState.bLeftSeatHotLevel = bydata[3] & 3;
                            TDLandRoverCan.mCarAirState.bRightSeatHotLevel = (bydata[3] >> 2) & 3;
                            TDLandRoverCan.mCarAirState.bRearLeftSeatheatLevel = (bydata[3] >> 4) & 3;
                            TDLandRoverCan.mCarAirState.bRearRightSeatheatLevel = (bydata[3] >> 6) & 3;
                            TDLandRoverCan.mCarAirState.byLeftColdLevel = bydata[4] & 3;
                            TDLandRoverCan.mCarAirState.byRightColdLevel = (bydata[4] >> 2) & 3;
                            TDLandRoverCan.mCarAirState.bRearLeftSeatColdLevel = (bydata[4] >> 4) & 3;
                            TDLandRoverCan.mCarAirState.bRearRightSeatColdLevel = (bydata[4] >> 6) & 3;
                            TDLandRoverCan.mCarAirState.bLeftSeatHips = bydata[5] & 3;
                            TDLandRoverCan.mCarAirState.bRightSeatHips = (bydata[5] >> 2) & 3;
                            TDLandRoverCan.mCarAirState.bRearLeftSeatHips = (bydata[5] >> 4) & 3;
                            TDLandRoverCan.mCarAirState.bRearRightSeatHips = 3 & (bydata[5] >> 6);
                            TDLandRoverCan.mCarAirState.bLeftSeatMassageevel = bydata[6] & 7;
                            boolean z = true;
                            if ((bydata[6] & 8) > 0) {
                                TDLandRoverCan.mCarAirState.bLeftSeatMassage = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bLeftSeatMassage = false;
                            }
                            TDLandRoverCan.mCarAirState.bRightSeatMassageevel = (bydata[6] >> 4) & 7;
                            if ((bydata[6] & 128) > 0) {
                                TDLandRoverCan.mCarAirState.bRightSeatMassage = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bRightSeatMassage = false;
                            }
                            TDLandRoverCan.mCarAirState.byLeftSeatMassageProgram = bydata[7] & 7;
                            TDLandRoverCan.mCarAirState.byRightSeatMassageProgram = (bydata[7] >> 4) & 7;
                            TDLandRoverCan.mCarAirState.bRearLeftSeatMassageevel = bydata[8] & 7;
                            if ((bydata[8] & 8) > 0) {
                                TDLandRoverCan.mCarAirState.bRearLeftSeatMassage = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bRearLeftSeatMassage = false;
                            }
                            TDLandRoverCan.mCarAirState.bRearRightSeatMassageevel = (bydata[8] >> 4) & 7;
                            if ((bydata[8] & 128) > 0) {
                                TDLandRoverCan.mCarAirState.bRearRightSeatMassage = true;
                            } else {
                                TDLandRoverCan.mCarAirState.bRearRightSeatMassage = false;
                            }
                            TDLandRoverCan.mCarAirState.byRearLeftSeatMassageProgram = bydata[9] & 7;
                            TDLandRoverCan.mCarAirState.byRearRightSeatMassageProgram = (bydata[9] >> 4) & 7;
                            TDLandRoverCan.m_stBasicInfo.iAutoMassage_TimeDelay_Start = bydata[10] & 127;
                            TDLandRoverCan.m_stBasicInfo.iAutoMassage_DriversSeatAutoMassage = (bydata[10] >> 7) & 1;
                            if (Arrays.equals(bydata, TDLandRoverCan.mAirSeatDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 0, TDLandRoverCan.mAirSeatDataold, 0, bydata.length);
                            }
                            Log.i(TDLandRoverCan.TAG, "OnHandleCanAirSeatInfoCmd: " + z);
                            if (z) {
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TDLandRoverCan.mCarAirState);
                                TDLandRoverCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            if (bydata == null || bydata.length < 6) {
                                return;
                            }
                            TDLandRoverCan.m_stBasicInfo.isLeftWheel = (bydata[3] & 1) == 1;
                            TDLandRoverCan.m_stBasicInfo.mWheelReal = ((bydata[5] & 255) << 8) + (bydata[4] & 255);
                            Log.i(TDLandRoverCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            int i = BaseCan.m_iWheelTrackData & SupportMenu.USER_MASK;
                            if ((bydata[3] & 1) > 0) {
                                iBIT_ON = BaseCan.BIT_ON(i / 12, 7);
                            } else {
                                iBIT_ON = i / 12;
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanCarMeterInfoCmd(byte[] bydata) {
                            Log.i(TDLandRoverCan.TAG, "OnHandleCanCarMeterInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null || bydata.length < 14) {
                                return;
                            }
                            int i = bydata[9] & 255;
                            boolean z = false;
                            boolean z2 = true;
                            if (TDLandRoverCan.this.mOutSideTempOld != i) {
                                TDLandRoverCan.this.mOutSideTempOld = i;
                                String str = TDLandRoverCan.m_stBasicInfo.bTempUnit ? String.format(Locale.US, TimeModel.NUMBER_FORMAT, Integer.valueOf((i / 2) - 40)) + "°F" : String.format(Locale.US, "%.1f", Double.valueOf((((double) i) * 0.5d) - 40.0d)) + "℃";
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, str);
                                TDLandRoverCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            TDLandRoverCan.this.iCarSpeed = bydata[4] & 255;
                            TDLandRoverCan.this.byEngineSpeedH = (byte) (bydata[7] & 255);
                            TDLandRoverCan.this.byEngineSpeedL = (byte) (bydata[8] & 255);
                            byte[] bArr = {(byte) TDLandRoverCan.this.iCarSpeed, TDLandRoverCan.this.byEngineSpeedH, TDLandRoverCan.this.byEngineSpeedL};
                            Intent intent2 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent2.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TDLandRoverCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            TDLandRoverCan.m_stBasicInfo.iOilMile = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                            TDLandRoverCan.m_stBasicInfo.iTotalMile = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ((bydata[10] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bydata[11] << 16) & 16711680) | (bydata[13] & 255);
                            TDLandRoverCan.m_stBasicInfo.mFrontWDelcy = ((bydata[3] & 255) & 1) == 1;
                            TDLandRoverCan.m_stBasicInfo.mRearWDelcy = (((bydata[3] & 255) >> 1) & 1) == 1;
                            TDLandRoverCan.m_stBasicInfo.mSearWDelcy = (((bydata[3] & 255) >> 2) & 1) == 1;
                            TDLandRoverCan.m_stBasicInfo.mAfterWDelcy = (((bydata[3] & 255) >> 3) & 1) == 1;
                            TDLandRoverCan.m_stBasicInfo.mLeftWDelcy = (((bydata[3] & 255) >> 4) & 1) == 1;
                            TDLandRoverCan.m_stBasicInfo.mRightWDelcy = (((bydata[3] & 255) >> 5) & 1) == 1;
                            this.byRightData = (byte) 0;
                            if (TDLandRoverCan.m_stBasicInfo.mRightWDelcy) {
                                Log.i(TDLandRoverCan.TAG, "TurnLight Right On: ");
                                this.byRightData = (byte) (this.byRightData | 128);
                                z = true;
                            } else {
                                Log.i(TDLandRoverCan.TAG, "TurnLight Right Off: ");
                            }
                            if (TDLandRoverCan.m_stBasicInfo.mLeftWDelcy) {
                                Log.i(TDLandRoverCan.TAG, "TurnLight Left On: ");
                                this.byRightData = (byte) (this.byRightData | 64);
                            } else {
                                Log.i(TDLandRoverCan.TAG, "TurnLight Left Off: ");
                                z2 = z;
                            }
                            if (z2) {
                                Intent intent3 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent3.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, this.byRightData & 255);
                                TDLandRoverCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                TDLandRoverCan.this.mHandler.removeMessages(TDLandRoverCan.WHAT_DELAY_TURN_LIGHT_INFO_EVT);
                                TDLandRoverCan.this.mHandler.sendEmptyMessageDelayed(TDLandRoverCan.WHAT_DELAY_TURN_LIGHT_INFO_EVT, 2500L);
                            }
                        }

                        public void OnHandleCanOilInfoCmd(byte[] bydata) {
                            Log.i(TDLandRoverCan.TAG, "OnHandleCanOilInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null || bydata.length < 9) {
                                return;
                            }
                            TDLandRoverCan.m_stBasicInfo.iFuelConsumption1 = ((bydata[3] & 255) * 256) + (bydata[4] & 255);
                            TDLandRoverCan.m_stBasicInfo.iFuelConsumption2 = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                            TDLandRoverCan.m_stBasicInfo.iAverageSpeed = ((bydata[7] & 255) * 256) + (bydata[8] & 255);
                            TDLandRoverCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCarStateInfoCmd(byte[] bydata) {
                            if (bydata == null || bydata.length < 16) {
                                return;
                            }
                            Log.i(TDLandRoverCan.TAG, "OnHandleCanCarStateInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            TDLandRoverCan.m_stBasicInfo.iSpeedWarning = bydata[3] & 255;
                            if ((bydata[4] & 128) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bSpeedWarningOff = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bSpeedWarningOff = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bTempUnit = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bTempUnit = false;
                            }
                            TDLandRoverCan.m_stBasicInfo.iOilConsumptionUnit = (bydata[4] & 48) >> 4;
                            if ((bydata[4] & 8) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bDistanceUnit = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bDistanceUnit = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bHDC = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bHDC = false;
                            }
                            TDLandRoverCan.m_stBasicInfo.iLow_High_Gear = bydata[4] & 3;
                            if ((bydata[5] & 128) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bLimit = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bLimit = false;
                            }
                            if ((bydata[5] & 64) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bRange = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bRange = false;
                            }
                            if ((bydata[5] & 32) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bTime = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bTime = false;
                            }
                            if ((bydata[5] & 16) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bConsumption1 = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bConsumption1 = false;
                            }
                            if ((bydata[5] & 8) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bConsumption2 = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bConsumption2 = false;
                            }
                            if ((bydata[5] & 4) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bAverageSpeed = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bAverageSpeed = false;
                            }
                            if ((bydata[5] & 2) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bDate = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bDate = false;
                            }
                            TDLandRoverCan.m_stBasicInfo.iLanguage = bydata[6] & 255;
                            TDLandRoverCan.m_stBasicInfo.iDrivingMode = (bydata[7] & 240) >> 4;
                            TDLandRoverCan.m_stBasicInfo.iAirSuspensionMode = bydata[7] & 15;
                            TDLandRoverCan.m_stBasicInfo.iGear = bydata[8] & 255;
                            Log.i(TDLandRoverCan.TAG, "OnHandleCanCarStateInfoCmd: iGear = " + TDLandRoverCan.m_stBasicInfo.iGear);
                            TDLandRoverCan.m_stBasicInfo.iTire1iDistance = bydata[9] & 255;
                            TDLandRoverCan.m_stBasicInfo.iTire2iDistance = bydata[10] & 255;
                            TDLandRoverCan.m_stBasicInfo.iTire3iDistance = bydata[11] & 255;
                            TDLandRoverCan.m_stBasicInfo.iTire4iDistance = bydata[12] & 255;
                            TDLandRoverCan.m_stBasicInfo.iAmbientLightBrightness = (bydata[13] >> 4) & 15;
                            TDLandRoverCan.m_stBasicInfo.iAmbientLightColor = bydata[13] & 15;
                            if ((16 & bydata[14]) > 0) {
                                TDLandRoverCan.m_stBasicInfo.bRearMountedRadarSoundEnable = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.bRearMountedRadarSoundEnable = false;
                            }
                            TDLandRoverCan.m_stBasicInfo.iCarAmpType = bydata[14] & 15;
                            TDLandRoverCan.m_stBasicInfo.iCenterDifferentialLock = (bydata[15] >> 6) & 3;
                            TDLandRoverCan.m_stBasicInfo.iRearDifferentialLock = (bydata[15] >> 4) & 3;
                            TDLandRoverCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            if (!TDLandRoverCan.this.bFristDrivingMode && TDLandRoverCan.this.idriveMode != TDLandRoverCan.m_stBasicInfo.iDrivingMode) {
                                TDLandRoverCan.this.idriveMode = TDLandRoverCan.m_stBasicInfo.iDrivingMode;
                                Message.obtain(TDLandRoverCan.this.mHandlerr, TDLandRoverCan.STAT_DRIVINGMODE_ACTIVITY, TDLandRoverCan.this.idriveMode, 0).sendToTarget();
                            }
                            if (TDLandRoverCan.this.bFristDrivingMode) {
                                TDLandRoverCan.this.idriveMode = TDLandRoverCan.m_stBasicInfo.iDrivingMode;
                                TDLandRoverCan.this.bFristDrivingMode = false;
                            }
                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_STATE_INFO_LANDROVER_EVT");
                            intent.putExtra("iCenterDifferentialLock", TDLandRoverCan.m_stBasicInfo.iCenterDifferentialLock);
                            intent.putExtra("iRearDifferentialLock", TDLandRoverCan.m_stBasicInfo.iRearDifferentialLock);
                            intent.putExtra("iGear", TDLandRoverCan.m_stBasicInfo.iGear);
                            intent.putExtra("iTire1iDistance", TDLandRoverCan.m_stBasicInfo.iTire1iDistance);
                            intent.putExtra("iTire2iDistance", TDLandRoverCan.m_stBasicInfo.iTire2iDistance);
                            intent.putExtra("iTire3iDistance", TDLandRoverCan.m_stBasicInfo.iTire3iDistance);
                            intent.putExtra("iTire4iDistance", TDLandRoverCan.m_stBasicInfo.iTire4iDistance);
                            TDLandRoverCan.this.mContext.sendBroadcast(intent);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(TDLandRoverCan.TAG, "strCanVer: " + str);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanEcoDataFuelCmd(byte[] bydata) {
                            if (bydata == null || bydata.length < 6) {
                                return;
                            }
                            Log.i(TDLandRoverCan.TAG, "OnHandleCanEcoDataFuelCmd: bydata=" + EventUtils.bytesToHexString(bydata));
                            if (((bydata[3] >> 2) & 1) > 0) {
                                TDLandRoverCan.m_stBasicInfo.mAfterRearWindowHeating = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.mAfterRearWindowHeating = false;
                            }
                            if (((bydata[3] >> 3) & 1) > 0) {
                                TDLandRoverCan.m_stBasicInfo.mSteeringWheelHeating = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.mSteeringWheelHeating = false;
                            }
                            if (((bydata[3] >> 4) & 1) > 0) {
                                TDLandRoverCan.m_stBasicInfo.mFrontRearWindowHeating = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.mFrontRearWindowHeating = false;
                            }
                            if (((bydata[3] >> 5) & 1) > 0) {
                                TDLandRoverCan.m_stBasicInfo.mFrontFogLamp = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.mFrontFogLamp = false;
                            }
                            if (((bydata[3] >> 6) & 1) > 0) {
                                TDLandRoverCan.m_stBasicInfo.mFan = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.mFan = false;
                            }
                            if (((bydata[3] >> 7) & 1) > 0) {
                                TDLandRoverCan.m_stBasicInfo.mACON = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.mACON = false;
                            }
                            if (((bydata[4] >> 4) & 1) > 0) {
                                TDLandRoverCan.m_stBasicInfo.mRightRearChairFuel = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.mRightRearChairFuel = false;
                            }
                            if (((bydata[4] >> 5) & 1) > 0) {
                                TDLandRoverCan.m_stBasicInfo.mLeftRearChairFuel = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.mLeftRearChairFuel = false;
                            }
                            if (((bydata[4] >> 6) & 1) > 0) {
                                TDLandRoverCan.m_stBasicInfo.mRightFrontChairFuel = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.mRightFrontChairFuel = false;
                            }
                            if (((bydata[4] >> 7) & 1) > 0) {
                                TDLandRoverCan.m_stBasicInfo.mLeftFrontChairFuel = true;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.mLeftFrontChairFuel = false;
                            }
                            TDLandRoverCan.m_stBasicInfo.mFuelConsumption = bydata[5] & 255;
                            TDLandRoverCan.this.sendCanCarFuelInfoCustomerui();
                        }

                        public void OnHandleCanEcoDriveModeCmd(byte[] bydata) {
                            if (bydata == null || bydata.length < 10) {
                                return;
                            }
                            TDLandRoverCan.m_stBasicInfo.mJourneyAcceleratorVal = (bydata[3] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripAverageVal = (bydata[4] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripBrakeVal = (bydata[5] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mDriveModeDisplayMode = (bydata[6] >> 7) & 1;
                            TDLandRoverCan.m_stBasicInfo.mTripDriveMode = (byte) (bydata[6] & 127);
                            TDLandRoverCan.m_stBasicInfo.mTripAcceleratorSVal = (bydata[7] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripAverageSVal = (bydata[8] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripBrakeSVal = (bydata[9] & 63) / 10.0f;
                            TDLandRoverCan.this.getContext().sendBroadcastAsUser(new Intent(CanUtils.CAN_CAR_ECO_DRIVE_MODE), UserHandle.ALL);
                        }

                        public void OnHandleCanEcoJoureny1Cmd(byte[] bydata) {
                            if (bydata == null || bydata.length < 19) {
                                return;
                            }
                            Log.i(TDLandRoverCan.TAG, "OnHandleCanEcoJoureny1Cmd: bydata:" + EventUtils.bytesToHexString(bydata));
                            if (((bydata[3] >> 6) & 1) == 0) {
                                TDLandRoverCan.m_stBasicInfo.mJourenyInfoer = false;
                            } else {
                                TDLandRoverCan.m_stBasicInfo.mJourenyInfoer = true;
                            }
                            TDLandRoverCan.m_stBasicInfo.mDistanceUnit = (bydata[3] >> 5) & 1;
                            TDLandRoverCan.m_stBasicInfo.mSpeedUnit = (bydata[3] >> 4) & 1;
                            TDLandRoverCan.m_stBasicInfo.mFuelUnit = (bydata[3] >> 2) & 3;
                            TDLandRoverCan.m_stBasicInfo.mTirpDistance = (((((bydata[3] & 3) & 255) << 16) + ((bydata[4] & 255) << 8)) + (bydata[5] & 255)) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripDriveMode1 = (bydata[6] & 255) >> 1;
                            TDLandRoverCan.m_stBasicInfo.mTripSpeed = ((bydata[6] & 1) << 8) + (bydata[7] & 255);
                            TDLandRoverCan.m_stBasicInfo.mTripFuel = (((bydata[8] & 3) << 8) + (bydata[9] & 255)) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripTimerStop = (((bydata[10] & 63) & 255) << 16) + ((bydata[11] & 255) << 8) + (bydata[12] & 255);
                            TDLandRoverCan.m_stBasicInfo.mTripAcceleratorVal = (bydata[13] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripAverageVal1 = (bydata[14] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripBrakeVal1 = (bydata[15] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripDriveMode2 = bydata[16];
                            TDLandRoverCan.m_stBasicInfo.mTripFuel1 = ((3 & bydata[17]) << (bydata[18] + 8)) / 10.0f;
                            TDLandRoverCan.this.getContext().sendBroadcastAsUser(new Intent(CanUtils.CAN_CAR_TIRP_INFO), UserHandle.ALL);
                            Intent intent = new Intent("com.szchoiceway.canbus.CanUtils.CAN_CAR_ECO_DRIVE_MODE_TO_CUSTOMERUI");
                            intent.putExtra("driveMode", TDLandRoverCan.m_stBasicInfo.mTripDriveMode1);
                            intent.putExtra("tripFuel", TDLandRoverCan.m_stBasicInfo.mTripFuel);
                            intent.putExtra("fuelUnit", TDLandRoverCan.m_stBasicInfo.mFuelUnit);
                            TDLandRoverCan.this.getContext().sendBroadcast(intent);
                        }

                        public void OnHandleCanEcoJoureny2Cmd(byte[] bydata) {
                            if (bydata == null || bydata.length < 21) {
                                return;
                            }
                            TDLandRoverCan.m_stBasicInfo.mDistanceUnit1 = (bydata[3] >> 5) & 1;
                            TDLandRoverCan.m_stBasicInfo.mSpeedUnit1 = (bydata[3] >> 4) & 1;
                            TDLandRoverCan.m_stBasicInfo.mFuelUnit1 = (bydata[3] >> 2) & 3;
                            TDLandRoverCan.m_stBasicInfo.mTirpDistance1 = (((((bydata[3] & 3) & 255) << 16) + ((bydata[4] & 255) << 8)) + (bydata[5] & 255)) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripDriveMode3 = (bydata[6] & 255) >> 1;
                            TDLandRoverCan.m_stBasicInfo.mTripSpeed1 = ((bydata[6] & 1) << 8) + (bydata[7] & 255);
                            TDLandRoverCan.m_stBasicInfo.mTripFuel2 = (((3 & bydata[8]) << 8) + (bydata[9] & 255)) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripTimerStop1 = (((bydata[10] & 63) & 255) << 16) + ((bydata[11] & 255) << 8) + (bydata[12] & 255);
                            TDLandRoverCan.m_stBasicInfo.mTripAcceleratorVal1 = (bydata[13] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripAverageVal2 = (bydata[14] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripBrakeVal2 = (bydata[15] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mYear = (bydata[16] & 255 & 127) + 2011;
                            TDLandRoverCan.m_stBasicInfo.mMouth = (byte) (15 & bydata[17]);
                            TDLandRoverCan.m_stBasicInfo.mDay = (byte) (bydata[18] & 63);
                            TDLandRoverCan.m_stBasicInfo.mHour = (byte) (bydata[19] & 63);
                            TDLandRoverCan.m_stBasicInfo.mMinth = (byte) (bydata[20] & 63);
                            TDLandRoverCan.this.getContext().sendBroadcastAsUser(new Intent(CanUtils.CAN_CAR_TIRP_INFO), UserHandle.ALL);
                        }

                        public void OnHandleCanEcoJoureny3Cmd(byte[] bydata) {
                            if (bydata == null || bydata.length < 21) {
                                return;
                            }
                            Log.i(TDLandRoverCan.TAG, "OnHandleCanEcoJoureny3Cmd: bydata:" + EventUtils.bytesToHexString(bydata));
                            TDLandRoverCan.m_stBasicInfo.mDistanceUnit2 = (bydata[3] >> 5) & 1;
                            TDLandRoverCan.m_stBasicInfo.mSpeedUnit2 = (bydata[3] >> 4) & 1;
                            TDLandRoverCan.m_stBasicInfo.mFuelUnit2 = (bydata[3] >> 2) & 3;
                            TDLandRoverCan.m_stBasicInfo.mTirpDistance2 = (((((bydata[3] & 3) & 255) << 16) + ((bydata[4] & 255) << 8)) + (bydata[5] & 255)) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripDriveMode4 = (bydata[6] & 255) >> 1;
                            TDLandRoverCan.m_stBasicInfo.mTripSpeed2 = ((bydata[6] & 1) << 8) + (bydata[7] & 255);
                            TDLandRoverCan.m_stBasicInfo.mTripFuelA = (((3 & bydata[8]) << 8) + (bydata[9] & 255)) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripTimerStop2 = (((bydata[10] & 63) & 255) << 16) + ((bydata[11] & 255) << 8) + (bydata[12] & 255);
                            TDLandRoverCan.m_stBasicInfo.mTripAcceleratorVal2 = (bydata[13] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripAverageVal3 = (bydata[14] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripBrakeVal3 = (bydata[15] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mYear1 = (bydata[16] & 255 & 127) + 2011;
                            TDLandRoverCan.m_stBasicInfo.mMouth1 = (byte) (15 & bydata[17]);
                            TDLandRoverCan.m_stBasicInfo.mDay1 = (byte) (bydata[18] & 63);
                            TDLandRoverCan.m_stBasicInfo.mHour1 = (byte) (bydata[19] & 63);
                            TDLandRoverCan.m_stBasicInfo.mMinth1 = (byte) (bydata[20] & 63);
                            TDLandRoverCan.this.getContext().sendBroadcastAsUser(new Intent(CanUtils.CAN_CAR_TIRP_INFO), UserHandle.ALL);
                        }

                        public void OnHandleCanEcoJoureny4Cmd(byte[] bydata) {
                            if (bydata == null || bydata.length < 21) {
                                return;
                            }
                            TDLandRoverCan.m_stBasicInfo.mDistanceUnit3 = (bydata[3] >> 5) & 1;
                            TDLandRoverCan.m_stBasicInfo.mSpeedUnit3 = (bydata[3] >> 4) & 1;
                            TDLandRoverCan.m_stBasicInfo.mFuelUnit3 = (bydata[3] >> 2) & 3;
                            TDLandRoverCan.m_stBasicInfo.mTirpDistance3 = (((((bydata[3] & 3) & 255) << 16) + ((bydata[4] & 255) << 8)) + (bydata[5] & 255)) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripDriveMode5 = (bydata[6] & 255) >> 1;
                            TDLandRoverCan.m_stBasicInfo.mTripSpeed3 = ((bydata[6] & 1) << 8) + (bydata[7] & 255);
                            TDLandRoverCan.m_stBasicInfo.mTripFuelB = (((3 & bydata[8]) << 8) + (bydata[9] & 255)) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripTimerStop3 = (((bydata[10] & 63) & 255) << 16) + ((bydata[11] & 255) << 8) + (bydata[12] & 255);
                            TDLandRoverCan.m_stBasicInfo.mTripAcceleratorVal3 = (bydata[13] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripAverageVal4 = (bydata[14] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripBrakeVal4 = (bydata[15] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mYear2 = (bydata[16] & 255 & 127) + 2011;
                            TDLandRoverCan.m_stBasicInfo.mMouth2 = (byte) (15 & bydata[17]);
                            TDLandRoverCan.m_stBasicInfo.mDay2 = (byte) (bydata[18] & 63);
                            TDLandRoverCan.m_stBasicInfo.mHour2 = (byte) (bydata[19] & 63);
                            TDLandRoverCan.m_stBasicInfo.mMinth2 = (byte) (bydata[20] & 63);
                            TDLandRoverCan.this.getContext().sendBroadcastAsUser(new Intent(CanUtils.CAN_CAR_TIRP_INFO), UserHandle.ALL);
                        }

                        public void OnHandleCanEcoJoureny5Cmd(byte[] bydata) {
                            if (bydata == null || bydata.length < 21) {
                                return;
                            }
                            TDLandRoverCan.m_stBasicInfo.mDistanceUnit4 = (bydata[3] >> 5) & 1;
                            TDLandRoverCan.m_stBasicInfo.mSpeedUnit4 = (bydata[3] >> 4) & 1;
                            TDLandRoverCan.m_stBasicInfo.mFuelUnit4 = (bydata[3] >> 2) & 3;
                            TDLandRoverCan.m_stBasicInfo.mTirpDistance4 = (((((bydata[3] & 3) & 255) << 16) + ((bydata[4] & 255) << 8)) + (bydata[5] & 255)) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripDriveMode6 = (bydata[6] & 255) >> 1;
                            TDLandRoverCan.m_stBasicInfo.mTripSpeed4 = ((bydata[6] & 1) << 8) + (bydata[7] & 255);
                            TDLandRoverCan.m_stBasicInfo.mTripFuel5 = (((3 & bydata[8]) << 8) + (bydata[9] & 255)) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripTimerStop4 = (((bydata[10] & 63) & 255) << 16) + ((bydata[11] & 255) << 8) + (bydata[12] & 255);
                            TDLandRoverCan.m_stBasicInfo.mTripAcceleratorVal4 = (bydata[13] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripAverageVal5 = (bydata[14] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripBrakeVal5 = (bydata[15] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mYear3 = (bydata[16] & 255 & 127) + 2011;
                            TDLandRoverCan.m_stBasicInfo.mMouth3 = (byte) (15 & bydata[17]);
                            TDLandRoverCan.m_stBasicInfo.mDay3 = (byte) (bydata[18] & 63);
                            TDLandRoverCan.m_stBasicInfo.mHour3 = (byte) (bydata[19] & 63);
                            TDLandRoverCan.m_stBasicInfo.mMinth3 = (byte) (bydata[20] & 63);
                            TDLandRoverCan.this.getContext().sendBroadcastAsUser(new Intent(CanUtils.CAN_CAR_TIRP_INFO), UserHandle.ALL);
                        }

                        public void OnHandleCanEcoJoureny6Cmd(byte[] bydata) {
                            if (bydata == null || bydata.length < 21) {
                                return;
                            }
                            TDLandRoverCan.m_stBasicInfo.mDistanceUnit5 = (bydata[3] >> 5) & 1;
                            TDLandRoverCan.m_stBasicInfo.mSpeedUnit5 = (bydata[3] >> 4) & 1;
                            TDLandRoverCan.m_stBasicInfo.mFuelUnit5 = (bydata[3] >> 2) & 3;
                            TDLandRoverCan.m_stBasicInfo.mTirpDistance5 = (((((bydata[3] & 3) & 255) << 16) + ((bydata[4] & 255) << 8)) + (bydata[5] & 255)) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripDriveMode7 = (bydata[6] & 255) >> 1;
                            TDLandRoverCan.m_stBasicInfo.mTripSpeed5 = ((bydata[6] & 1) << 8) + (bydata[7] & 255);
                            TDLandRoverCan.m_stBasicInfo.mTripFuel6 = (((3 & bydata[8]) << 8) + (bydata[9] & 255)) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripTimerStop5 = (((bydata[10] & 63) & 255) << 16) + ((bydata[11] & 255) << 8) + (bydata[12] & 255);
                            TDLandRoverCan.m_stBasicInfo.mTripAcceleratorVal5 = (bydata[13] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripAverageVal6 = (bydata[14] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripBrakeVal6 = (bydata[15] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mYear4 = (bydata[16] & 255 & 127) + 2011;
                            TDLandRoverCan.m_stBasicInfo.mMouth4 = (byte) (15 & bydata[17]);
                            TDLandRoverCan.m_stBasicInfo.mDay4 = (byte) (bydata[18] & 63);
                            TDLandRoverCan.m_stBasicInfo.mHour4 = (byte) (bydata[19] & 63);
                            TDLandRoverCan.m_stBasicInfo.mMinth4 = (byte) (bydata[20] & 63);
                            TDLandRoverCan.this.getContext().sendBroadcastAsUser(new Intent(CanUtils.CAN_CAR_TIRP_INFO), UserHandle.ALL);
                        }

                        public void OnHandleCanEcoJoureny7Cmd(byte[] bydata) {
                            if (bydata == null || bydata.length < 21) {
                                return;
                            }
                            TDLandRoverCan.m_stBasicInfo.mDistanceUnit6 = (bydata[3] >> 5) & 1;
                            TDLandRoverCan.m_stBasicInfo.mSpeedUnit6 = (bydata[3] >> 4) & 1;
                            TDLandRoverCan.m_stBasicInfo.mFuelUnit6 = (bydata[3] >> 2) & 3;
                            Log.e(TDLandRoverCan.TAG, "mStBasicInfo.mFuelUnit6=" + TDLandRoverCan.m_stBasicInfo.mFuelUnit6);
                            TDLandRoverCan.m_stBasicInfo.mTirpDistance6 = (((((bydata[3] & 3) & 255) << 16) + ((bydata[4] & 255) << 8)) + (bydata[5] & 255)) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripDriveMode8 = (bydata[6] & 255) >> 1;
                            TDLandRoverCan.m_stBasicInfo.mTripSpeed6 = ((bydata[6] & 1) << 8) + (bydata[7] & 255);
                            TDLandRoverCan.m_stBasicInfo.mTripFuel7 = (((3 & bydata[8]) << 8) + (bydata[9] & 255)) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripTimerStop6 = (((bydata[10] & 63) & 255) << 16) + ((bydata[11] & 255) << 8) + (bydata[12] & 255);
                            TDLandRoverCan.m_stBasicInfo.mTripAcceleratorVal6 = (bydata[13] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripAverageVal7 = (bydata[14] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mTripBrakeVal7 = (bydata[15] & 63) / 10.0f;
                            TDLandRoverCan.m_stBasicInfo.mYear5 = (bydata[16] & 255 & 127) + 2011;
                            TDLandRoverCan.m_stBasicInfo.mMouth5 = (byte) (15 & bydata[17]);
                            TDLandRoverCan.m_stBasicInfo.mDay5 = (byte) (bydata[18] & 63);
                            TDLandRoverCan.m_stBasicInfo.mHour5 = (byte) (bydata[19] & 63);
                            TDLandRoverCan.m_stBasicInfo.mMinth5 = (byte) (bydata[20] & 63);
                            TDLandRoverCan.this.getContext().sendBroadcastAsUser(new Intent(CanUtils.CAN_CAR_TIRP_INFO), UserHandle.ALL);
                        }

                        private void OnHandleCanClimateSeat(byte[] bydata) {
                            if (bydata == null || bydata.length < 4) {
                                return;
                            }
                            if (bydata[3] == 1) {
                                TDLandRoverCan.this.mHandlerr.sendEmptyMessage(TDLandRoverCan.START_CLIMATE_FRAGMENT);
                            } else if (bydata[3] == 2) {
                                TDLandRoverCan.this.mHandlerr.sendEmptyMessage(4152);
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
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        if (tempView != null) {
            tempView.setText(mCarAirState.m_byLeftTemp);
        }
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        if (tempView2 != null) {
            tempView2.setText(mCarAirState.m_byRighTemp);
        }
        setAirFanLevel(mCarAirState.byFunStrength);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnAC, mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnDual, mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnRWnd, mCarAirState.bRearOn);
        setAirBtnColor(R.id.btnFanMid, mCarAirState.bFunDirectLevel);
        setAirBtnColor(R.id.btnFanDown, mCarAirState.bFunDirectFoot);
        setAirBtnColor(R.id.btnFWndDefrost, mCarAirState.bFunDirectHead);
        if (this.bFunHeadOld != mCarAirState.bFunDirectHead) {
            this.bFunHeadOld = mCarAirState.bFunDirectHead;
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        if (this.bFunLevelOld != mCarAirState.bFunDirectLevel) {
            this.bFunLevelOld = mCarAirState.bFunDirectLevel;
            z2 = true;
        }
        boolean z3 = z2;
        if (this.bFunFootOld != mCarAirState.bFunDirectFoot) {
            this.bFunFootOld = mCarAirState.bFunDirectFoot;
            z3 = true;
        }
        if (z3) {
            setAirWindModeAnimStart(0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRearLock, mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnACMax, mCarAirState.bAcMax);
        int i = mCarAirState.byLeftAQSLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, mCarAirState.byLeftAQSLevel > 0);
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i != 0) {
            if ((i == 1 || i == 2 || i == 3) && textView != null) {
                textView.setText(i + "");
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = mCarAirState.byRightAQSLevel;
        setAirBtnColor(R.id.btnRightSeatHot, mCarAirState.byRightAQSLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 == 0) {
            if (textView2 != null) {
                textView2.setText("");
            }
        } else if ((i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) && textView2 != null) {
            textView2.setText("" + i2);
        }
    }

    public void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar;
        if (this.mCarAirView == null || (horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel)) == null) {
            return;
        }
        if (level >= 8) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    public boolean tempEndWithF(String strTemp) {
        return !TextUtils.isEmpty(strTemp) && (strTemp.endsWith("F") || strTemp.endsWith("f") || strTemp.endsWith("Ｆ") || strTemp.endsWith("ｆ") || strTemp.endsWith("°F") || strTemp.endsWith("℉"));
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    public static CarAirState GetCarAirState() {
        return mCarAirState;
    }

    public void setMainVol(boolean bAdd, byte byCurData) {
        if (mApp.getConfig().getCarSoundType() != 0) {
            return;
        }
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte mainVolval = mApp.getEvtService().getMainVolval();
            boolean zIsMuteOn = mApp.getEvtService().IsMuteOn();
            Log.i(TAG, "vol = " + ((int) mainVolval) + ", byCurData = " + ((int) byCurData));
            int i = 40;
            if (bAdd) {
                int i2 = mainVolval + byCurData;
                if (i2 <= 40) {
                    i = i2;
                }
            } else {
                i = mainVolval - byCurData;
                if (i < 0) {
                    i = 0;
                }
            }
            mApp.getEvtService().sendVolState(zIsMuteOn, i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sendTouchPosTDFord(int x, int y, int touchState) {
        SendCmdLstToCanbus(new byte[]{-89, 5, (byte) touchState, 0, (byte) (x & 255), 0, (byte) (y & 255)});
    }

    public void startCanbusActivityPage(String strPage) {
        Log.i(TAG, "startCanbusActivityPage: strPage = " + strPage);
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.putExtra("FragmentPageNum", strPage);
        intent.setComponent(new ComponentName("com.szchoiceway.canbus", "com.szchoiceway.canbus.MainActivity"));
        intent.setFlags(335544320);
        try {
            this.mContext.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {-58, 6, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        bArr[2] = 0;
        if (DateFormat.is24HourFormat(this.mContext)) {
            Log.i(TAG, "sendSysRTCTimerToCan: ");
            bArr[3] = 0;
        } else {
            bArr[3] = 1;
        }
        if (bArr[3] != this.oldByte3) {
            SendCmdLstToCanbus(bArr);
            this.oldByte3 = bArr[3];
        }
        bArr[2] = 1;
        bArr[3] = (byte) ((i > 2000 ? i - 2000 : 0) & 255);
        bArr[4] = (byte) (i2 + 1);
        bArr[5] = (byte) i3;
        bArr[6] = (byte) calendar.get(11);
        bArr[7] = (byte) calendar.get(12);
        if (bArr[7] != this.oldByte7) {
            SendCmdLstToCanbus(bArr);
            this.oldByte7 = bArr[7];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendCanCarFuelInfoCustomerui() {
        getContext().sendBroadcastAsUser(new Intent(CanUtils.CAN_CAR_ECO_FUEL_INFO_EVT), UserHandle.ALL);
        Intent intent = new Intent(CanUtils.CAN_CAR_FUEL_INFO_CUSTOMERUI);
        intent.putExtra("ac", m_stBasicInfo.mACON);
        intent.putExtra("afterRearWindowHeating", m_stBasicInfo.mAfterRearWindowHeating);
        intent.putExtra("frontFogLamp", m_stBasicInfo.mFrontFogLamp);
        intent.putExtra("leftFrontChairFuel", m_stBasicInfo.mLeftFrontChairFuel);
        getContext().sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendCanNewCarAirDataInfoEvt() {
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }
}
