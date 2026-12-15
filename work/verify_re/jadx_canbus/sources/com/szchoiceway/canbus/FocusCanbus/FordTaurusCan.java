package com.szchoiceway.canbus.FocusCanbus;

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
import android.os.UserHandle;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Arrays;
import java.util.Calendar;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class FordTaurusCan extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 41;
    public static final byte CAN_AUTOMATIC_PARKING_CMD = 72;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_CAR_BASIC_INFO_CMD = 36;
    public static final byte CAN_CUSTOMER_MASSAGE_INFO_CMD = 63;
    public static final byte CAN_DRIVER_MASSAGE_INFO_CMD = 62;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_LEFT_RIGHT_RADAR_INFO_CMD = 29;
    public static final byte CAN_LIGHT_INFO_CMD = 54;
    public static final byte CAN_PWR_AMP_INFO_CMD = 49;
    public static final byte CAN_PWR_AMP_SYS_INFO_CMD = 50;
    public static final String CAN_SEAT_DATA = "CAN_SEAT_DATA";
    public static final String CAN_SEAT_DATA_EVT = "com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT";
    public static final byte CAN_SPPEED_INFO_CMD = 65;
    public static final byte CAN_TPMS_INFO_CMD = 53;
    public static final byte CAN_VERSION_INFO_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 38;
    protected static final String TAG = "FordTaurusCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTOMATIC_PARKING = 4104;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    public int[] iRadarArray3;
    private byte[] mAutoMatpicParkingByte;
    private FordTaurusClickEvent mFordTaurusClickEvt;
    private Handler mHandler;
    protected SysInforModule mModel;
    private int mRequestNum;
    RelativeLayout mlytHighLanderRearAir;
    public static com.szchoiceway.canbus.FengTian.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FengTian.stBasicInfo();
    private static byte[] m_stBackRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stHeadRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stLeftRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stRightRadarInfo = {-96, -96, -96, -96};
    private static byte[] mAirData = new byte[11];
    private static byte[] mAirDataold = new byte[11];

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    static /* synthetic */ int access$3608(FordTaurusCan fordTaurusCan) {
        int i = fordTaurusCan.mRequestNum;
        fordTaurusCan.mRequestNum = i + 1;
        return i;
    }

    public FordTaurusCan(Context context) {
        super(context);
        this.mFordTaurusClickEvt = new FordTaurusClickEvent();
        this.mModel = new SysInforModule();
        this.iRadarArray3 = new int[9];
        this.mRequestNum = 0;
        this.mAutoMatpicParkingByte = null;
        this.mlytHighLanderRearAir = null;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FordTaurusCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    FordTaurusCan.this.OnRefreshCanAirInfo();
                }
                if (i == 4099) {
                    FordTaurusCan.this.showCarAirWnd();
                    return;
                }
                if (i == 4101) {
                    View view = FordTaurusCan.this.mCarAirView;
                    return;
                }
                if (i == FordTaurusCan.WHAT_AUTOMATIC_PARKING) {
                    if (FordTaurusCan.this.mAutoMatpicParkingByte != null) {
                        Intent intent = new Intent(EventUtils.CAR_AUTOMATIC_PARKING);
                        intent.putExtra(EventUtils.CAR_AUTOMATIC_PARKING_INFO, FordTaurusCan.this.mAutoMatpicParkingByte);
                        FordTaurusCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        FordTaurusCan.this.mHandler.removeMessages(FordTaurusCan.WHAT_AUTOMATIC_PARKING);
                        if (FordTaurusCan.this.mAutoMatpicParkingByte[4] < 2 || (FordTaurusCan.this.mAutoMatpicParkingByte[3] & 1) == 0) {
                            return;
                        }
                        FordTaurusCan.this.mHandler.sendEmptyMessageDelayed(FordTaurusCan.WHAT_AUTOMATIC_PARKING, 1000L);
                        return;
                    }
                    return;
                }
                switch (i) {
                    case 4146:
                        Intent intent2 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                        intent2.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                        FordTaurusCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                        break;
                    case FordTaurusCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                        if (FordTaurusCan.this.bFirstPowerOn) {
                            FordTaurusCan.this.bFirstPowerOn = false;
                            FordTaurusCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                            FordTaurusCan.this.sendQToCan((byte) 41, (byte) 0);
                            FordTaurusCan.this.sendQToCan((byte) 36, (byte) 0);
                            FordTaurusCan.this.sendQToCan((byte) 65, (byte) 0);
                            FordTaurusCan.this.LoadCanSndSetLkss();
                            FordTaurusCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 7, (byte) FordTaurusCan.m_stBasicInfo.iMainVol});
                            FordTaurusCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 1, (byte) FordTaurusCan.m_stBasicInfo.iFADVol});
                            FordTaurusCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 2, (byte) FordTaurusCan.m_stBasicInfo.iBALVol});
                            FordTaurusCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 4, (byte) FordTaurusCan.m_stBasicInfo.iBassVol});
                            FordTaurusCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 5, (byte) FordTaurusCan.m_stBasicInfo.iTrebleVol});
                            FordTaurusCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 6, (byte) FordTaurusCan.m_stBasicInfo.iMiddleVol});
                            FordTaurusCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 9, (byte) FordTaurusCan.m_stBasicInfo.byLoopbacksoundVal});
                        }
                        if (FordTaurusCan.this.mRequestNum < 3) {
                            FordTaurusCan.access$3608(FordTaurusCan.this);
                            FordTaurusCan.this.sendQToCan((byte) 41, (byte) 0);
                            FordTaurusCan.this.sendQToCan((byte) 36, (byte) 0);
                            FordTaurusCan.this.sendQToCan((byte) 65, (byte) 0);
                        }
                        FordTaurusCan.this.mHandler.removeMessages(FordTaurusCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                        FordTaurusCan.this.mHandler.sendEmptyMessageDelayed(FordTaurusCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                        break;
                    case FordTaurusCan.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                        FordTaurusCan.this.sendSysRTCTimerToCan();
                        FordTaurusCan.this.mHandler.removeMessages(FordTaurusCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                        FordTaurusCan.this.mHandler.sendEmptyMessageDelayed(FordTaurusCan.WHAT_SEND_ARM_SYS_TIME_EVT, 60000L);
                        break;
                }
            }
        };
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2500L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 2000L);
        int[] iArr = this.iRadarArray3;
        iArr[0] = 160;
        iArr[1] = 2;
        iArr[2] = 20;
        iArr[3] = 40;
        iArr[4] = 50;
        iArr[5] = 60;
        iArr[6] = 80;
        iArr[7] = 90;
        iArr[8] = 120;
        Log.i(TAG, "***FordTaurusCan****");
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
        if (this.mCarType == 216) {
            if (this.mCarYear == 1) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_old_yema_with_seathot);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_old_yema_with_seathot_lo);
            }
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_ford_taurus_air_hi);
        }
        initFocusView();
    }

    private void initFocusView() {
        if (this.mCarAirView == null) {
            return;
        }
        this.mlytHighLanderRearAir = (RelativeLayout) this.mCarAirView.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnExitRearAir, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnRearAir, R.id.btnRearRearLock, R.id.btnRearPower, R.id.btnRearLock};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 21; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null && viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mFordTaurusClickEvt);
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null && viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mFordTaurusClickEvt);
            }
        }
        if (this.mCarType == 202) {
            View viewFindViewById3 = this.mCarAirView.findViewById(R.id.btnRearAir);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(0);
            }
            View viewFindViewById4 = this.mCarAirView.findViewById(R.id.tvFrontSeatControl);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(0);
            }
        }
        View viewFindViewById5 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setVisibility(0);
            viewFindViewById5.setOnTouchListener(this);
        }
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
            if (event.getAction() == 0) {
                if (FordTaurusCan.this.mBtnDelLongClick != null) {
                    FordTaurusCan.this.mBtnDelLongClick.exitThread();
                    FordTaurusCan.this.mBtnDelLongClick = null;
                }
                FordTaurusCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                FordTaurusCan.this.mBtnDelLongClick.setView(v, this, this);
                FordTaurusCan.this.mBtnDelLongClick.start();
                FordTaurusCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (FordTaurusCan.this.mBtnDelLongClick != null) {
                return FordTaurusCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(FordTaurusCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 2);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 4);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 23);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 3);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 24);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (FordTaurusCan.this.mlytHighLanderRearAir != null) {
                        if (FordTaurusCan.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            FordTaurusCan.this.WgtSetShowHide(R.id.btnRearAir, false);
                            FordTaurusCan.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                            FordTaurusCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            FordTaurusCan.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            FordTaurusCan.this.WgtSetShowHide(R.id.btnRearAir, true);
                            FordTaurusCan.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                            FordTaurusCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            FordTaurusCan.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    FordTaurusCan.this.OnRefreshCanAirInfo();
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 32);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 5);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 40);
                    FordTaurusCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 34);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 33);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 39);
                    FordTaurusCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 36);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 35);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 44);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 43);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 7);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 6);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 22);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 21);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 20);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 19);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 17);
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 18);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 38);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 37);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 46);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 45);
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    FordTaurusCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 42);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendVWAirKey(int key, int key1) {
        byte[] bArr = {-58, 2, 0, 0};
        bArr[2] = (byte) key;
        bArr[3] = (byte) key1;
        SendCmdLstToCanbus(bArr);
    }

    public void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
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
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                FordTaurusCan.this.mBaseHandler.removeMessages(4097);
                FordTaurusCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(FordTaurusCan.TAG, "onReceive WHAT_SHOW_WND");
                FordTaurusCan.this.mHandler.sendEmptyMessage(4099);
            } else if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                FordTaurusCan.this.mHandler.sendEmptyMessage(4101);
            } else if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                FordTaurusCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.FordTaurusCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    FordTaurusCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FordTaurusCan.1.1
                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                        }

                        public void OnHandleCanPwrAMPSysInfoCmd(byte[] bydata) {
                        }

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                FordTaurusCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            FordTaurusCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(FordTaurusCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 29) {
                                OnHandleCanLeftRightRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 32) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 38) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanAirCmd(bydata);
                                return;
                            }
                            if (b == 65) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 72) {
                                OnHandleCanAutomaticParkingCmd(bydata);
                                return;
                            }
                            if (b == 53) {
                                OnHandleCanTpmsInfoCmd(bydata);
                                return;
                            }
                            if (b == 54) {
                                OnHandleCanLightInfoCmd(bydata);
                                return;
                            }
                            if (b == 62) {
                                OnHandleCanDriverMassageInfoCmd(bydata);
                                return;
                            }
                            if (b != 63) {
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
                                    default:
                                        switch (b) {
                                            case 48:
                                                OnHandleCanVersionCmd(bydata);
                                                break;
                                            case 49:
                                                OnHandleCanPwrAMPInfoCmd(bydata);
                                                break;
                                            case 50:
                                                OnHandleCanPwrAMPSysInfoCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanDriverMassageInfoCmd(bydata);
                        }

                        public void OnHandleCanLeftRightRadarInfoCmd(byte[] bydata) {
                            Log.i(FordTaurusCan.TAG, "OnHandleCanLeftRightRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            for (int i = 0; i < 8; i++) {
                                if (i < 4) {
                                    int i2 = i + 3;
                                    if (bydata[i2] > 0 && bydata[i2] < 5) {
                                        FordTaurusCan.m_stLeftRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[2];
                                    } else if (bydata[i2] <= 4 || bydata[i2] >= 9) {
                                        FordTaurusCan.m_stLeftRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[0];
                                    } else {
                                        FordTaurusCan.m_stLeftRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[5];
                                    }
                                } else {
                                    int i3 = i + 3;
                                    if (bydata[i3] > 0 && bydata[i3] < 5) {
                                        FordTaurusCan.m_stRightRadarInfo[i - 4] = (byte) FordTaurusCan.this.iRadarArray3[2];
                                    } else if (bydata[i3] <= 4 || bydata[i3] >= 9) {
                                        FordTaurusCan.m_stRightRadarInfo[i - 4] = (byte) FordTaurusCan.this.iRadarArray3[0];
                                    } else {
                                        FordTaurusCan.m_stRightRadarInfo[i - 4] = (byte) FordTaurusCan.this.iRadarArray3[5];
                                    }
                                }
                            }
                            byte[] bArr = {1, FordTaurusCan.m_stHeadRadarInfo[0], FordTaurusCan.m_stHeadRadarInfo[1], FordTaurusCan.m_stHeadRadarInfo[2], FordTaurusCan.m_stHeadRadarInfo[3], FordTaurusCan.m_stBackRadarInfo[0], FordTaurusCan.m_stBackRadarInfo[1], FordTaurusCan.m_stBackRadarInfo[2], FordTaurusCan.m_stBackRadarInfo[3], FordTaurusCan.m_stLeftRadarInfo[0], FordTaurusCan.m_stLeftRadarInfo[1], FordTaurusCan.m_stLeftRadarInfo[2], FordTaurusCan.m_stLeftRadarInfo[3], FordTaurusCan.m_stRightRadarInfo[0], FordTaurusCan.m_stRightRadarInfo[1], FordTaurusCan.m_stRightRadarInfo[2], FordTaurusCan.m_stRightRadarInfo[3]};
                            if (FordTaurusCan.this.mCarType == 202) {
                                EventUtils.sendBroadcastRadar(FordTaurusCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                return;
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(FordTaurusCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanDriverMassageInfoCmd(byte[] bydata) {
                            Log.i(FordTaurusCan.TAG, "OnHandleCanDriverMassageInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int length = bydata.length - 1;
                            byte[] bArr = new byte[length];
                            ArrayCopyUtil.arraycopy(bydata, 1, bArr, 0, length);
                            Log.i(FordTaurusCan.TAG, "OnHandleCanDriverMassageInfoCmd:massageInfo " + EventUtils.bytesToHexString(bArr));
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT");
                            intent.putExtra("CAN_SEAT_DATA", bArr);
                            FordTaurusCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanAutomaticParkingCmd(byte[] bydata) {
                            Log.i(FordTaurusCan.TAG, "OnHandleCanAutomaticParkingCmd: " + EventUtils.bytesToHexString(bydata));
                            FordTaurusCan.this.mAutoMatpicParkingByte = bydata;
                            FordTaurusCan.this.mHandler.removeMessages(FordTaurusCan.WHAT_AUTOMATIC_PARKING);
                            FordTaurusCan.this.mHandler.sendEmptyMessage(FordTaurusCan.WHAT_AUTOMATIC_PARKING);
                        }

                        public void OnHandleCanLightInfoCmd(byte[] bydata) {
                            Log.i(FordTaurusCan.TAG, "OnHandleCanLightInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            FordTaurusCan.m_stBasicInfo.bColor = ((bydata[3] & 255) >> 4) & 15;
                            Log.i(FordTaurusCan.TAG, "OnHandleCanLightInfoCmd: " + FordTaurusCan.m_stBasicInfo.bColor);
                            FordTaurusCan.m_stBasicInfo.bLightLevel = (bydata[4] & 255) / 20;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            Log.i(FordTaurusCan.TAG, "OnHandleCanTpmsInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 14) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                FordTaurusCan.m_stBasicInfo.m_bHaveTPMS = 1;
                            } else {
                                FordTaurusCan.m_stBasicInfo.m_bHaveTPMS = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                FordTaurusCan.m_stBasicInfo.m_bTPMSShowStyle = 1;
                            } else {
                                FordTaurusCan.m_stBasicInfo.m_bTPMSShowStyle = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                FordTaurusCan.m_stBasicInfo.m_bSpareHaveTPMS = 1;
                            } else {
                                FordTaurusCan.m_stBasicInfo.m_bSpareHaveTPMS = 0;
                            }
                            FordTaurusCan.m_stBasicInfo.m_byTPMSUnit = 3 & bydata[3];
                            FordTaurusCan.m_stBasicInfo.m_byFLTmpsData = bydata[4] & (((bydata[9] & 255) * 256) + 255);
                            FordTaurusCan.m_stBasicInfo.m_byFRTmpsData = bydata[5] & (((bydata[10] & 255) * 256) + 255);
                            FordTaurusCan.m_stBasicInfo.m_byRLTmpsData = bydata[6] & (((bydata[11] & 255) * 256) + 255);
                            FordTaurusCan.m_stBasicInfo.m_byRRTmpsData = bydata[7] & (((bydata[12] & 255) * 256) + 255);
                            FordTaurusCan.m_stBasicInfo.m_bySpareTmpsData = (((bydata[13] & 255) * 256) + 255) & bydata[8];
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

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(FordTaurusCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                            try {
                                                if (BaseCan.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCan.g_byKeyVal = 22;
                                                } else {
                                                    BaseCan.g_byKeyVal = 2;
                                                }
                                            } catch (RemoteException e) {
                                                e.printStackTrace();
                                            }
                                        } else if (BaseCan.iCanCar_button == 4) {
                                            try {
                                                if (BaseCan.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCan.g_byKeyVal = 23;
                                                } else {
                                                    BaseCan.g_byKeyVal = 3;
                                                }
                                            } catch (RemoteException e2) {
                                                e2.printStackTrace();
                                            }
                                        } else if (BaseCan.iCanCar_button == 5) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 6) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            try {
                                                if (BaseCan.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCan.g_byKeyVal = 23;
                                                } else {
                                                    BaseCan.g_byKeyVal = 3;
                                                }
                                            } catch (RemoteException e3) {
                                                e3.printStackTrace();
                                            }
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            try {
                                                if (BaseCan.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCan.g_byKeyVal = 22;
                                                } else {
                                                    BaseCan.g_byKeyVal = 3;
                                                }
                                            } catch (RemoteException e4) {
                                                e4.printStackTrace();
                                            }
                                        } else if (BaseCan.iCanCar_button == 14) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 15) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 16) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 17) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 18) {
                                            BaseCan.g_byKeyVal = 28;
                                        } else if (BaseCan.iCanCar_button == 19) {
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
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(FordTaurusCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                FordTaurusCan.this.sendBroadcastCanKeyExtra(FordTaurusCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(FordTaurusCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                FordTaurusCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                FordTaurusCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                FordTaurusCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                FordTaurusCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                FordTaurusCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                FordTaurusCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                FordTaurusCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                FordTaurusCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                FordTaurusCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                FordTaurusCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                FordTaurusCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                FordTaurusCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (FordTaurusCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (FordTaurusCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (FordTaurusCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (FordTaurusCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (FordTaurusCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (FordTaurusCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                            }
                            Log.i(FordTaurusCan.TAG, "mbyDoorData: " + ((int) BaseCan.mbyDoorData));
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                FordTaurusCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(FordTaurusCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 32767;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCan.BIT_ON((SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / 138, 7);
                            } else {
                                iBIT_ON = i / 138;
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(FordTaurusCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0) {
                                    FordTaurusCan.m_stBackRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[0];
                                } else if (b == 1) {
                                    FordTaurusCan.m_stBackRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[1];
                                } else if (b == 7) {
                                    FordTaurusCan.m_stBackRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[2];
                                } else if (b == 13) {
                                    FordTaurusCan.m_stBackRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[3];
                                } else if (b == 19) {
                                    FordTaurusCan.m_stBackRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[4];
                                } else if (b == 25) {
                                    FordTaurusCan.m_stBackRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[5];
                                } else if (b == 31) {
                                    FordTaurusCan.m_stBackRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[6];
                                }
                            }
                            byte[] bArr = {1, FordTaurusCan.m_stHeadRadarInfo[0], FordTaurusCan.m_stHeadRadarInfo[1], FordTaurusCan.m_stHeadRadarInfo[2], FordTaurusCan.m_stHeadRadarInfo[3], FordTaurusCan.m_stBackRadarInfo[0], FordTaurusCan.m_stBackRadarInfo[1], FordTaurusCan.m_stBackRadarInfo[2], FordTaurusCan.m_stBackRadarInfo[3], FordTaurusCan.m_stLeftRadarInfo[0], FordTaurusCan.m_stLeftRadarInfo[1], FordTaurusCan.m_stLeftRadarInfo[2], FordTaurusCan.m_stLeftRadarInfo[3], FordTaurusCan.m_stRightRadarInfo[0], FordTaurusCan.m_stRightRadarInfo[1], FordTaurusCan.m_stRightRadarInfo[2], FordTaurusCan.m_stRightRadarInfo[3]};
                            if (FordTaurusCan.this.mCarType == 202) {
                                EventUtils.sendBroadcastRadar(FordTaurusCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                return;
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(FordTaurusCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(FordTaurusCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0) {
                                    FordTaurusCan.m_stHeadRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[0];
                                } else if (b == 1) {
                                    FordTaurusCan.m_stHeadRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[1];
                                } else if (b == 7) {
                                    FordTaurusCan.m_stHeadRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[2];
                                } else if (b == 13) {
                                    FordTaurusCan.m_stHeadRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[3];
                                } else if (b == 19) {
                                    FordTaurusCan.m_stHeadRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[4];
                                } else if (b == 25) {
                                    FordTaurusCan.m_stHeadRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[5];
                                } else if (b == 31) {
                                    FordTaurusCan.m_stHeadRadarInfo[i] = (byte) FordTaurusCan.this.iRadarArray3[6];
                                }
                            }
                            byte[] bArr = {1, FordTaurusCan.m_stHeadRadarInfo[0], FordTaurusCan.m_stHeadRadarInfo[1], FordTaurusCan.m_stHeadRadarInfo[2], FordTaurusCan.m_stHeadRadarInfo[3], FordTaurusCan.m_stBackRadarInfo[0], FordTaurusCan.m_stBackRadarInfo[1], FordTaurusCan.m_stBackRadarInfo[2], FordTaurusCan.m_stBackRadarInfo[3], FordTaurusCan.m_stLeftRadarInfo[0], FordTaurusCan.m_stLeftRadarInfo[1], FordTaurusCan.m_stLeftRadarInfo[2], FordTaurusCan.m_stLeftRadarInfo[3], FordTaurusCan.m_stRightRadarInfo[0], FordTaurusCan.m_stRightRadarInfo[1], FordTaurusCan.m_stRightRadarInfo[2], FordTaurusCan.m_stRightRadarInfo[3]};
                            if (FordTaurusCan.this.mCarType == 202) {
                                EventUtils.sendBroadcastRadar(FordTaurusCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                return;
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(FordTaurusCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String string;
                            String string2;
                            String string3;
                            String string4;
                            Log.i(FordTaurusCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                FordTaurusCan.this.mCarAirState.bAirOn = true;
                            } else {
                                FordTaurusCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                FordTaurusCan.this.mCarAirState.bAcOn = true;
                            } else {
                                FordTaurusCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                FordTaurusCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                FordTaurusCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                FordTaurusCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                FordTaurusCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                FordTaurusCan.this.mCarAirState.bDualOn = true;
                            } else {
                                FordTaurusCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                FordTaurusCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                FordTaurusCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                FordTaurusCan.this.mCarAirState.bRearOn = true;
                            } else {
                                FordTaurusCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                FordTaurusCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                FordTaurusCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                FordTaurusCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                FordTaurusCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                FordTaurusCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                FordTaurusCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            FordTaurusCan.this.mCarAirState.byFunStrength = bydata[4] & 7;
                            if ((bydata[7] & 1) > 0) {
                                FordTaurusCan.this.mCarAirState.bRearLock = true;
                            } else {
                                FordTaurusCan.this.mCarAirState.bRearLock = false;
                            }
                            byte b = bydata[7];
                            if ((bydata[7] & 4) > 0) {
                                FordTaurusCan.this.mCarAirState.bAcMax = true;
                            } else {
                                FordTaurusCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[7] & 16) > 0) {
                                FordTaurusCan.this.mCarAirState.bFanAuto = true;
                            } else {
                                FordTaurusCan.this.mCarAirState.bFanAuto = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                FordTaurusCan.this.mCarAirState.bFanDirection = true;
                            } else {
                                FordTaurusCan.this.mCarAirState.bFanDirection = false;
                            }
                            FordTaurusCan.this.mCarAirState.m_byTempUnit = (bydata[7] >> 6) & 1;
                            if ((bydata[7] & 128) > 0) {
                                FordTaurusCan.this.mCarAirState.bWheelHeat = true;
                            } else {
                                FordTaurusCan.this.mCarAirState.bWheelHeat = false;
                            }
                            FordTaurusCan.this.mCarAirState.bLeftSeatHotLevel = bydata[10] & 3;
                            FordTaurusCan.this.mCarAirState.bRightSeatHotLevel = (bydata[10] >> 2) & 3;
                            FordTaurusCan.this.mCarAirState.byLeftColdLevel = (bydata[10] >> 4) & 3;
                            FordTaurusCan.this.mCarAirState.byRightColdLevel = 3 & (bydata[10] >> 6);
                            int i = bydata[8] & 255;
                            FordTaurusCan.this.mCarAirState.m_OutSideTemp = i;
                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                            FordTaurusCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            FordTaurusCan.this.mCarAirState.byRearFunStrength = (bydata[6] >> 4) & 7;
                            FordTaurusCan.this.mCarAirState.bRearAirOn = (bydata[6] & 128) > 0;
                            int i2 = bydata[6] & 15;
                            int i3 = bydata[5] & 255;
                            int i4 = bydata[9] & 255;
                            if (FordTaurusCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (i3 == 30) {
                                    string4 = FordTaurusCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i3 == 60) {
                                    string4 = FordTaurusCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string4 = (i3 <= 30 || i3 >= 60) ? "" : (((double) i3) * 0.5d) + "°C";
                                }
                                string = EventUtils.LoadTempText(FordTaurusCan.this.mContext, string4, FordTaurusCan.this.mbTmpUnitC);
                                FordTaurusCan.this.mCarAirState.m_byLeftTemp = string;
                            } else {
                                i4 = i4;
                                if (i3 == 119) {
                                    string = FordTaurusCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i3 == 171) {
                                    string = FordTaurusCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string = (i3 <= 119 || i3 >= 171) ? "" : (((double) (i3 & 255)) * 0.5d) + "°F";
                                }
                            }
                            FordTaurusCan.this.mCarAirState.m_byLeftTemp = string;
                            if (FordTaurusCan.this.mCarAirState.m_byTempUnit == 0) {
                                int i5 = i4;
                                if (i5 == 30) {
                                    string3 = FordTaurusCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i5 == 60) {
                                    string3 = FordTaurusCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string3 = (i5 <= 30 || i5 >= 60) ? "" : (((double) i5) * 0.5d) + "°C";
                                }
                                string2 = EventUtils.LoadTempText(FordTaurusCan.this.mContext, string3, FordTaurusCan.this.mbTmpUnitC);
                            } else {
                                int i6 = i4;
                                if (i6 == 119) {
                                    string2 = FordTaurusCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i6 == 171) {
                                    string2 = FordTaurusCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string2 = (i6 <= 119 || i6 >= 171) ? "" : (((double) (i6 & 255)) * 0.5d) + "°F";
                                }
                            }
                            FordTaurusCan.this.mCarAirState.m_byRighTemp = string2;
                            if (!FordTaurusCan.this.mCarAirState.bAirOn) {
                                FordTaurusCan.this.mCarAirState.m_byRighTemp = "";
                                FordTaurusCan.this.mCarAirState.m_byLeftTemp = "";
                            }
                            FordTaurusCan.this.mCarAirState.m_byRearLeftTemp = FordTaurusCan.this.mCarAirState.byRearFunStrength != 0 ? (i2 == 9 || i2 < 0 || i2 >= 9) ? "" : "Level" + i2 : "";
                            boolean z = false;
                            ArrayCopyUtil.arraycopy(bydata, 0, FordTaurusCan.mAirData, 0, 11);
                            if (!Arrays.equals(FordTaurusCan.mAirData, FordTaurusCan.mAirDataold)) {
                                ArrayCopyUtil.arraycopy(FordTaurusCan.mAirData, 0, FordTaurusCan.mAirDataold, 0, 11);
                                z = true;
                            }
                            if (z) {
                                FordTaurusCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, FordTaurusCan.this.mCarAirState);
                                FordTaurusCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            Log.i(FordTaurusCan.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            if (b == 1) {
                                if ((bydata[8] & 32) > 0) {
                                    Log.i(FordTaurusCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                    FordTaurusCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                    return;
                                }
                                Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                FordTaurusCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                return;
                            }
                            if (b != 2) {
                                if (b != 3) {
                                    return;
                                }
                                FordTaurusCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                                FordTaurusCan.this.byEngineSpeedL = (byte) (bydata[5] & 255);
                                byte[] bArr = {(byte) FordTaurusCan.this.iCarSpeed, FordTaurusCan.this.byEngineSpeedH, FordTaurusCan.this.byEngineSpeedL};
                                Intent intent3 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent3.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                                FordTaurusCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                return;
                            }
                            Log.i(FordTaurusCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                            FordTaurusCan fordTaurusCan = FordTaurusCan.this;
                            com.szchoiceway.canbus.FengTian.stBasicInfo stbasicinfo = FordTaurusCan.m_stBasicInfo;
                            int i = (((bydata[15] & 255) * 256) + (bydata[16] & 255)) / 100;
                            stbasicinfo.iSpeedVal = i;
                            fordTaurusCan.iCarSpeed = i;
                            byte[] bArr2 = {(byte) FordTaurusCan.this.iCarSpeed, FordTaurusCan.this.byEngineSpeedH, FordTaurusCan.this.byEngineSpeedL};
                            Intent intent4 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent4.putExtra("EventUtils.CAR_CAN_DATA", bArr2);
                            FordTaurusCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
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

    @Override // com.szchoiceway.canbus.Base.BaseCan
    public void SendAck() {
        byte[] bArr = {-1};
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = {13, 8, 0};
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 1);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {EventUtils.MCU_KEY_RAIDO_BND, 3, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[2] = (byte) calendar.get(11);
        bArr[3] = (byte) calendar.get(12);
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[4] = 0;
        } else {
            if (calendar.get(9) == 0) {
                bArr[4] = (byte) (bArr[4] | 0);
            } else {
                bArr[4] = (byte) (bArr[4] | 128);
            }
            bArr[4] = (byte) (bArr[4] | 64);
        }
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public static com.szchoiceway.canbus.FengTian.stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    private void setVWAirFanLvl(int level) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCanAirInfo() {
        boolean z;
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        if (tempView != null) {
            tempView.setText(this.mCarAirState.m_byLeftTemp);
        }
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        if (tempView2 != null) {
            tempView2.setText(this.mCarAirState.m_byRighTemp);
        }
        setVWAirFanLvl(this.mCarAirState.byFunStrength);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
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
                textView.setText(i + "");
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 != 0) {
            if ((i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) && textView2 != null) {
                textView2.setText(i2 + "");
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
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnHuafen, this.mCarAirState.bHuaFenOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setRearAirFanLevel(this.mCarAirState.byRearFunStrength);
        setAirBtnColor(R.id.btnRearRearLock, this.mCarAirState.bRearLock);
        ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton2 != null) {
            imageButton2.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
        }
        String str = this.mCarAirState.m_byRearLeftTemp;
        TextView textView5 = (TextView) this.mCarAirView.findViewById(R.id.tvRearLeftTemp);
        if (textView5 != null) {
            textView5.setText(str);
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

    public void LoadCanSndSetLkss() {
        if (this.mProvider != null) {
            m_stBasicInfo.iMainVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            m_stBasicInfo.iBALVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 10);
            m_stBasicInfo.iFADVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 10);
            m_stBasicInfo.iBassVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 9);
            m_stBasicInfo.iMiddleVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 9);
            m_stBasicInfo.iTrebleVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 9);
            m_stBasicInfo.byLoopbacksoundVal = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_LOOP_BACK_SOUND_KEY, 0);
        }
    }
}
