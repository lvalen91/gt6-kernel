package com.szchoiceway.canbus.Chrysler;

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
import android.text.format.DateFormat;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.view.GPSMonitor;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Calendar;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class ChryslerCan extends BaseCan {
    public static final byte CAN_BASIC_INFO_CMD = 1;
    public static final byte CAN_CAR_AIR_INFO_CMD = 3;
    public static final byte CAN_CAR_DOOR_INFO_CMD = 6;
    public static final byte CAN_CAR_FRONT_RADAR_INFO_CMD = 5;
    public static final byte CAN_CAR_REAR_RADAR_INFO_CMD = 4;
    public static final byte CAN_CAR_STATE_INFO_CMD = 56;
    public static final byte CAN_KEY_CMD = 2;
    public static final byte CAN_MAINTEN_INFO_CMD = 57;
    public static final byte CAN_METER_INFO_CMD = 53;
    public static final byte CAN_MIL_INFO_CMD = 55;
    public static final byte CAN_VERSION_CMD = 127;
    public static final byte CAN_WHEEL_INFO_CMD = 10;
    private static final int MSG_REFRESH_COMPASS = 4167;
    private static final int MSG_REFRESH_GPS_DATA = 4168;
    protected static final String TAG = "ChryslerCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_REFRESH_ESP_SUNVISOR_EVT = 4233;
    private static final int WHAT_REQUEST_SPEED_ENGINH_INFO_EVT = 4232;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private static byte[] mAirDataold = new byte[13];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private boolean bSportOld;
    public String btSong;
    public int[] iRadarArray;
    private GPSMonitor mGPSMonitor;
    private Handler mHandler;
    private LZClickEvent mLZClickEvt;
    protected SysInforModule mModel;
    private int mOldTrack;
    private int mOutSideTempOld;
    private View mlytHighLanderRearAir;
    byte oldByte3;
    byte oldByte7;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public ChryslerCan(Context context) {
        super(context);
        this.iRadarArray = new int[5];
        this.mModel = new SysInforModule();
        this.mLZClickEvt = new LZClickEvent();
        this.mlytHighLanderRearAir = null;
        this.btSong = "";
        this.mOldTrack = -1;
        this.mOutSideTempOld = -1;
        this.bSportOld = false;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Chrysler.ChryslerCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    ChryslerCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4099) {
                    ChryslerCan.this.showCarAirWnd();
                    return;
                }
                if (i == ChryslerCan.MSG_REFRESH_COMPASS) {
                    double dDoubleValue = ((Double) msg.obj).doubleValue();
                    byte[] bArr = {-58, 2, 25, 0};
                    if (dDoubleValue <= 15.0d || dDoubleValue >= 345.0d) {
                        bArr[3] = 1;
                    } else if (dDoubleValue > 15.0d && dDoubleValue < 75.0d) {
                        bArr[3] = 2;
                    } else if (dDoubleValue >= 75.0d && dDoubleValue <= 105.0d) {
                        bArr[3] = 3;
                    } else if (dDoubleValue > 105.0d && dDoubleValue < 165.0d) {
                        bArr[3] = 4;
                    } else if (dDoubleValue >= 165.0d && dDoubleValue <= 195.0d) {
                        bArr[3] = 5;
                    } else if (dDoubleValue > 195.0d && dDoubleValue < 255.0d) {
                        bArr[3] = 6;
                    } else if (dDoubleValue >= 255.0d && dDoubleValue <= 285.0d) {
                        bArr[3] = 7;
                    } else if (dDoubleValue <= 285.0d || dDoubleValue >= 345.0d) {
                        bArr[3] = 0;
                    } else {
                        bArr[3] = 8;
                    }
                    ChryslerCan.this.SendCmdLstToCanbus(bArr);
                    removeMessages(ChryslerCan.MSG_REFRESH_COMPASS);
                    Message messageObtainMessage = obtainMessage();
                    messageObtainMessage.what = ChryslerCan.MSG_REFRESH_COMPASS;
                    messageObtainMessage.obj = Double.valueOf(dDoubleValue);
                    sendMessageDelayed(messageObtainMessage, 2000L);
                    return;
                }
                if (i != ChryslerCan.WHAT_REQUEST_SPEED_ENGINH_INFO_EVT) {
                    switch (i) {
                        case 4146:
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                            ChryslerCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            ChryslerCan.this.mHandler.removeMessages(4146);
                            return;
                        case ChryslerCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            if (ChryslerCan.this.bFirstPowerOn) {
                                ChryslerCan.this.bFirstPowerOn = false;
                                ChryslerCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                ChryslerCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 56});
                                ChryslerCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 3});
                                ChryslerCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 127});
                                ChryslerCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 53});
                                byte[] bArr2 = {-58, 2, 42, 0};
                                if (ChryslerCan.this.mCarType == 288) {
                                    bArr2[3] = 1;
                                }
                                ChryslerCan.this.SendCmdLstToCanbus(bArr2);
                                ChryslerCan.this.LoadCanSndSet();
                                ChryslerCan.this.sendAmpData();
                            }
                            ChryslerCan.this.mHandler.removeMessages(ChryslerCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                            ChryslerCan.this.mHandler.sendEmptyMessageDelayed(ChryslerCan.WHAT_SEND_CAN_SYS_TIME_EVT, 5000L);
                            return;
                        case ChryslerCan.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                            ChryslerCan.this.sendSysRTCTimerToCan();
                            ChryslerCan.this.mHandler.removeMessages(ChryslerCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                            ChryslerCan.this.mHandler.sendEmptyMessageDelayed(ChryslerCan.WHAT_SEND_ARM_SYS_TIME_EVT, 5000L);
                            return;
                        default:
                            return;
                    }
                }
                ChryslerCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 10});
                ChryslerCan.this.mHandler.removeMessages(ChryslerCan.WHAT_REQUEST_SPEED_ENGINH_INFO_EVT);
                try {
                    if (BaseCan.mApp.getEvtService() == null || !BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                        ChryslerCan.this.mHandler.sendEmptyMessageDelayed(ChryslerCan.WHAT_REQUEST_SPEED_ENGINH_INFO_EVT, 300L);
                    } else {
                        ChryslerCan.this.mHandler.sendEmptyMessageDelayed(ChryslerCan.WHAT_REQUEST_SPEED_ENGINH_INFO_EVT, 2000L);
                    }
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        this.oldByte7 = (byte) -1;
        this.oldByte3 = (byte) -1;
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_ENGINH_INFO_EVT, 1000L);
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 30;
        iArr[2] = 80;
        iArr[3] = 110;
        iArr[4] = 110;
        GPSMonitors gPSMonitors = new GPSMonitors();
        this.mGPSMonitor = gPSMonitors;
        gPSMonitors.GPSMonitor(this.mContext);
        Log.i(TAG, "***ChryslerCan****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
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
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_ENGINH_INFO_EVT, 1000L);
            this.bAccAnimStatus = true;
            return;
        }
        this.bAccAnimStatus = false;
        mbyDoorData = (byte) 0;
        this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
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
        if (this.mCarType == 288) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_maserati_levante);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_chrysler_330c_air);
        }
        initView();
    }

    private void initView() {
        View viewFindViewById;
        if (this.mCarAirView == null) {
            return;
        }
        this.mlytHighLanderRearAir = this.mCarAirView.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnExitRearAir, R.id.btnFanMid, R.id.btnFanDown, R.id.btnPower, R.id.btnFWndDefrost, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnRWnd, R.id.btnDual, R.id.btnFWndMaxDefrost, R.id.btnLeftSeatHot, R.id.btnRightSeatHot, R.id.btnHuafen, R.id.btnAirRest, R.id.btnManIcon, R.id.btnAQS, R.id.btnRearRearLock, R.id.btnRearLock, R.id.btnLeftSeatCold, R.id.btnRightSeatCold, R.id.btnWheelHot, R.id.btnDownUp, R.id.btnDownMid, R.id.btnRearDual, R.id.btnRearAuto, R.id.btnRearAC, R.id.btnRearPower, R.id.btnRearFanDown, R.id.btnRearFanMid, R.id.btnRearFWndDefrost, R.id.btnRearDownMid, R.id.btnAutoRight, R.id.btnManIconSub, R.id.btnFWndDefrostSub, R.id.btnFanMidSub, R.id.btnFanDownSub, R.id.btnSport, R.id.btnRearAir, R.id.btnExitRearAir, R.id.btnSunvisor};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub, R.id.btnRearRightAirAdd, R.id.btnRearRightAirSub};
        for (int i = 0; i < 42; i++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mLZClickEvt);
            }
        }
        for (int i2 = 0; i2 < 12; i2++) {
            View viewFindViewById3 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setOnClickListener(this.mLZClickEvt);
            }
        }
        View viewFindViewById4 = this.mCarAirView.findViewById(R.id.btnESP);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnTouchListener(this.mLZClickEvt);
        }
        if (this.mLogoType == 230 && (viewFindViewById = this.mCarAirView.findViewById(R.id.btnRearAir)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (this.mCarType == 232) {
            View viewFindViewById5 = this.mCarAirView.findViewById(R.id.btnSport);
            if (viewFindViewById5 != null) {
                viewFindViewById5.setVisibility(0);
            }
            View viewFindViewById6 = this.mCarAirView.findViewById(R.id.vwBtnSport);
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(0);
            }
        }
        View viewFindViewById7 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById7 != null) {
            viewFindViewById7.setVisibility(0);
            viewFindViewById7.setOnTouchListener(this);
        }
    }

    class LZClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            return false;
        }

        LZClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            byte[] bArr = {-58, 2, 23, 0};
            if (v.getId() == R.id.btnESP) {
                if (event.getAction() == 1) {
                    bArr[3] = 0;
                    ChryslerCan.this.SendCmdLstToCanbus(bArr);
                } else if (event.getAction() == 0) {
                    bArr[3] = 1;
                    ChryslerCan.this.SendCmdLstToCanbus(bArr);
                }
            }
            return false;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Log.i(ChryslerCan.TAG, "v.getId()=" + view.getId());
            byte[] bArr = {-58, 2, 24, 0};
            boolean z = true;
            if (view instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) view;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (view.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    bArr[3] = 10;
                    z = false;
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    bArr[3] = 9;
                    z = false;
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    bArr[3] = 12;
                    z = false;
                    break;
                case R.id.btnAutoRight /* -1609955025 */:
                    bArr[3] = 43;
                    z = false;
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    bArr[3] = 11;
                    z = false;
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    bArr[3] = 16;
                    z = false;
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    bArr[3] = 18;
                    z = false;
                    break;
                case R.id.btnDual /* -1609954843 */:
                    bArr[3] = 8;
                    z = false;
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    ChryslerCan.this.setRearAirShowHide();
                    z = false;
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    if (ChryslerCan.this.mCarType == 288) {
                        bArr[3] = 39;
                    }
                    z = false;
                    break;
                case R.id.btnFWndDefrostSub /* -1609954826 */:
                    bArr[3] = 42;
                    z = false;
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    if (ChryslerCan.this.mCarType == 288) {
                        bArr[3] = 44;
                    } else {
                        bArr[3] = 13;
                    }
                    z = false;
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[3] = 5;
                    ChryslerCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    z = false;
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    bArr[3] = 17;
                    z = false;
                    break;
                case R.id.btnFanDownSub /* -1609954816 */:
                    bArr[3] = 41;
                    z = false;
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    bArr[3] = 15;
                    z = false;
                    break;
                case R.id.btnFanMidSub /* -1609954814 */:
                    bArr[3] = 40;
                    z = false;
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[3] = 6;
                    ChryslerCan.this.setRotateAnimStart(R.id.btnFanSub);
                    z = false;
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (ChryslerCan.this.mChangeAirButtonOrder) {
                        bArr[3] = 3;
                    } else {
                        bArr[3] = 1;
                    }
                    z = false;
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if (ChryslerCan.this.mChangeAirButtonOrder) {
                        bArr[3] = 4;
                    } else {
                        bArr[3] = 2;
                    }
                    z = false;
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    bArr[3] = 23;
                    z = false;
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    bArr[3] = 22;
                    z = false;
                    break;
                case R.id.btnPower /* -1609954624 */:
                    bArr[3] = 7;
                    z = false;
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    bArr[3] = 14;
                    z = false;
                    break;
                case R.id.btnRearAC /* -1609954538 */:
                    bArr[3] = 33;
                    z = false;
                    break;
                case R.id.btnRearAuto /* -1609954536 */:
                    bArr[3] = 34;
                    z = false;
                    break;
                case R.id.btnRearDownMid /* -1609954534 */:
                    bArr[3] = 36;
                    z = false;
                    break;
                case R.id.btnRearDual /* -1609954533 */:
                    bArr[3] = 32;
                    z = false;
                    break;
                case R.id.btnRearFWndDefrost /* -1609954532 */:
                    bArr[3] = 35;
                    z = false;
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    bArr[3] = 29;
                    ChryslerCan.this.setRotateAnimStart(R.id.btnRearFanAdd);
                    z = false;
                    break;
                case R.id.btnRearFanDown /* -1609954530 */:
                    bArr[3] = 37;
                    z = false;
                    break;
                case R.id.btnRearFanMid /* -1609954529 */:
                    bArr[3] = 35;
                    z = false;
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    bArr[3] = 30;
                    ChryslerCan.this.setRotateAnimStart(R.id.btnRearFanSub);
                    z = false;
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    bArr[3] = 25;
                    z = false;
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    bArr[3] = 26;
                    z = false;
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    bArr[3] = 38;
                    z = false;
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    bArr[3] = 31;
                    z = false;
                    break;
                case R.id.btnRearRightAirAdd /* -1609954513 */:
                    bArr[3] = 27;
                    z = false;
                    break;
                case R.id.btnRearRightAirSub /* -1609954512 */:
                    bArr[3] = 28;
                    z = false;
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (ChryslerCan.this.mChangeAirButtonOrder) {
                        bArr[3] = 1;
                    } else {
                        bArr[3] = 3;
                    }
                    z = false;
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (ChryslerCan.this.mChangeAirButtonOrder) {
                        bArr[3] = 2;
                    } else {
                        bArr[3] = 4;
                    }
                    z = false;
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    bArr[3] = 21;
                    z = false;
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    bArr[3] = 20;
                    z = false;
                    break;
                case R.id.btnSport /* -1609954425 */:
                    ChryslerCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, 38, (byte) (!ChryslerCan.m_stBasicInfo.bSport ? 1 : 0)});
                    break;
                case R.id.btnSunvisor /* -1609954417 */:
                    bArr[3] = 19;
                    z = false;
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    bArr[3] = 24;
                    z = false;
                    break;
                default:
                    z = false;
                    break;
            }
            if (z) {
                return;
            }
            ChryslerCan.this.SendCmdLstToCanbus(bArr);
            bArr[3] = 0;
            ChryslerCan.this.SendCmdLstToCanbus(bArr);
        }
    }

    public void setRearAirShowHide() {
        View view = this.mlytHighLanderRearAir;
        if (view != null) {
            if (view.getVisibility() == 8) {
                WgtSetShowHide(R.id.btnRearAir, false);
                WgtSetShowHide(R.id.layFrontFanShow, false);
                WgtSetShowHide(R.id.tvFrontSeatControl, false);
                WgtSetShowHide(R.id.layLeftFrontFanShow, false);
                WgtSetShowHide(R.id.layRightFrontFanShow, false);
                WgtSetShowHide(R.id.layFrontAutoShow, false);
                this.mlytHighLanderRearAir.setVisibility(0);
                return;
            }
            WgtSetShowHide(R.id.btnRearAir, true);
            WgtSetShowHide(R.id.layFrontFanShow, true);
            WgtSetShowHide(R.id.tvFrontSeatControl, true);
            WgtSetShowHide(R.id.layLeftFrontFanShow, true);
            WgtSetShowHide(R.id.layRightFrontFanShow, true);
            WgtSetShowHide(R.id.layFrontAutoShow, true);
            this.mlytHighLanderRearAir.setVisibility(8);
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
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.DATE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_SET");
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
                ChryslerCan.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode = BaseCan.mApp.getEvtService().getValidMode();
                    if (validMode == 11 || validMode == 10) {
                        int validCurTrack = BaseCan.mApp.getEvtService().getValidCurTrack() + 1;
                        BaseCan.mApp.getEvtService().getValidTotTrack();
                        ChryslerCan.this.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        ChryslerCan.this.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        ChryslerCan.this.getHourFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        byte[] bArr = {-64, 5, 0, 0, 0, 0, 0};
                        bArr[2] = 8;
                        bArr[3] = (byte) (((byte) validCurTrack) & 255);
                        if (ChryslerCan.this.mOldTrack != validCurTrack) {
                            ChryslerCan.this.mOldTrack = validCurTrack;
                            ChryslerCan.this.SendCmdLstToCanbus(bArr);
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
                Log.i(ChryslerCan.TAG, "MCU_MSG_MAIL_VOL MCU_MSG_MAIL_VOL");
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode2 = BaseCan.mApp.getEvtService().getValidMode();
                    Log.i(ChryslerCan.TAG, "****iValidMode**** == " + validMode2);
                    ChryslerCan.this.SendModeInfo(validMode2);
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS)) {
                ChryslerCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                ChryslerCan.this.mBaseHandler.removeMessages(4097);
                ChryslerCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(ChryslerCan.TAG, "onReceive WHAT_SHOW_WND");
                ChryslerCan.this.mHandler.sendEmptyMessage(4099);
            } else if (action.equals("android.intent.action.DATE_CHANGED")) {
                Log.i(ChryslerCan.TAG, "onReceive Intent.ACTION_DATE_CHANGED");
            } else if (action.equals("android.intent.action.TIME_SET")) {
                Log.i(ChryslerCan.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
            } else {
                action.equals(EventUtils.WND_IN_TOP_EVENT);
            }
        }
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {-64, 5, 0, 0, 0, 0, 0};
        if (iMode == 1) {
            bArr[2] = 1;
        } else if (iMode == 40) {
            bArr[2] = 7;
        } else if (iMode == 6 || iMode == 7) {
            bArr[2] = 12;
        } else if (iMode == 10 || iMode == 11) {
            bArr[2] = 8;
        } else {
            bArr[2] = 7;
        }
        SendCmdLstToCanbus(bArr);
        SendRadioInfo(iMode);
    }

    public void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte[] bArr = {-64, 5, 0, 0, 0, 0, 0};
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            bArr[2] = 1;
            if (radioBand <= 2) {
                if (radioBand == 2) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = (byte) (radioBand + 1);
                }
                bArr[4] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[6] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            } else {
                bArr[3] = 16;
                bArr[4] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[6] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            }
            SendCmdLstToCanbus(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendQToCan(byte byItem, byte byItemArgument) {
        byte[] bArr = {-112, 2, 51, 0};
        bArr[2] = byItem;
        bArr[3] = byItemArgument;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******2" + EventUtils.bytesToHexString(bArr));
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Chrysler.ChryslerCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    ChryslerCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Chrysler.ChryslerCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                ChryslerCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(ChryslerCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 2) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 3) {
                                OnHandleCanAirCmd(bydata);
                                return;
                            }
                            if (b == 4) {
                                OnHandleCanRearRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 5) {
                                OnHandleCanFrontRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 6) {
                                OnHandleCanBasicStatusCmd(bydata);
                                return;
                            }
                            if (b == 10) {
                                OnHandleCanWheelTrackCmdCyt(bydata);
                                return;
                            }
                            if (b == 53) {
                                OnHandleCanCarMeterInfoCmd(bydata);
                            } else if (b == 56) {
                                OnHandleCanCarStateInfoCmd(bydata);
                            } else {
                                if (b != 127) {
                                    return;
                                }
                                OnHandleCanVersionCmd(bydata);
                            }
                        }

                        public void OnHandleCanCarStateInfoCmd(byte[] bydata) {
                            Log.i(ChryslerCan.TAG, "OnHandleCanCarStateInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                ChryslerCan.m_stBasicInfo.bTheMeterShowsTheFuelSavingMode = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bTheMeterShowsTheFuelSavingMode = false;
                            }
                            ChryslerCan.m_stBasicInfo.bParkingAuxiliary = ((bydata[3] & 255) >> 5) & 3;
                            if ((bydata[3] & 16) > 0) {
                                ChryslerCan.m_stBasicInfo.bRearViewMirrorReversingAssistAdjustment = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bRearViewMirrorReversingAssistAdjustment = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                ChryslerCan.m_stBasicInfo.bRainSensorWiper = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bRainSensorWiper = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                ChryslerCan.m_stBasicInfo.bHillStartAssist = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bHillStartAssist = false;
                            }
                            ChryslerCan.m_stBasicInfo.bHeadlightOffDelay = bydata[3] & 255 & 3;
                            ChryslerCan.m_stBasicInfo.bTurnOnTheHeadlightsWhenTheRemoteControlKeyIsUnlocked = ((bydata[4] & 255) >> 6) & 3;
                            if ((bydata[4] & 32) > 0) {
                                ChryslerCan.m_stBasicInfo.bStartTheWiperToTurnOnTheHeadlightsAutomatically = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bStartTheWiperToTurnOnTheHeadlightsAutomatically = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                ChryslerCan.m_stBasicInfo.bHighBeamAssist = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bHighBeamAssist = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                ChryslerCan.m_stBasicInfo.bDaytimeRunningLamps = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bDaytimeRunningLamps = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                ChryslerCan.m_stBasicInfo.bHeadlightFollower = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bHeadlightFollower = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                ChryslerCan.m_stBasicInfo.bTheCarLightsFlashWhenLocked = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bTheCarLightsFlashWhenLocked = false;
                            }
                            if ((bydata[4] & 1) > 0) {
                                ChryslerCan.m_stBasicInfo.bAutomaticPadlock = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bAutomaticPadlock = false;
                            }
                            if ((bydata[5] & 128) > 0) {
                                ChryslerCan.m_stBasicInfo.bCarDoorAlarm = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bCarDoorAlarm = false;
                            }
                            if ((bydata[5] & 64) > 0) {
                                ChryslerCan.m_stBasicInfo.bAutoUnlocking = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bAutoUnlocking = false;
                            }
                            if ((bydata[5] & 32) > 0) {
                                ChryslerCan.m_stBasicInfo.bKeylessEntry = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bKeylessEntry = false;
                            }
                            if ((bydata[5] & 16) > 0) {
                                ChryslerCan.m_stBasicInfo.bIntelligentKeyPersonalizedSettings = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bIntelligentKeyPersonalizedSettings = false;
                            }
                            if ((bydata[5] & 8) > 0) {
                                ChryslerCan.m_stBasicInfo.bPressTheKeyOnceToUnlockIt = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bPressTheKeyOnceToUnlockIt = false;
                            }
                            if ((bydata[5] & 4) > 0) {
                                ChryslerCan.m_stBasicInfo.bTurnOnHeatingAssist = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bTurnOnHeatingAssist = false;
                            }
                            if ((bydata[5] & 2) > 0) {
                                ChryslerCan.m_stBasicInfo.bDistanceUnit = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bDistanceUnit = false;
                            }
                            if ((bydata[5] & 1) > 0) {
                                ChryslerCan.m_stBasicInfo.bEasyAccessToSeats = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bEasyAccessToSeats = false;
                            }
                            ChryslerCan.m_stBasicInfo.bEnginePowerOffDelay = ((bydata[6] & 255) >> 6) & 3;
                            ChryslerCan.m_stBasicInfo.bEngineOffHeadlightOffDelay = ((bydata[6] & 255) >> 4) & 3;
                            if ((bydata[6] & 8) > 0) {
                                ChryslerCan.m_stBasicInfo.bLockcarhorn = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bLockcarhorn = false;
                            }
                            if ((bydata[6] & 4) > 0) {
                                ChryslerCan.m_stBasicInfo.bWhistleOnRemoteStart = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bWhistleOnRemoteStart = false;
                            }
                            if ((bydata[6] & 2) > 0) {
                                ChryslerCan.m_stBasicInfo.bLoweringAngleHeadlight = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bLoweringAngleHeadlight = false;
                            }
                            if ((bydata[6] & 1) > 0) {
                                ChryslerCan.m_stBasicInfo.bSurroundCarGuidanceLine = true;
                            } else {
                                ChryslerCan.m_stBasicInfo.bSurroundCarGuidanceLine = false;
                            }
                            ChryslerCan.m_stBasicInfo.bLanguage = bydata[7] & 255;
                            if (bydata.length > 10) {
                                ChryslerCan.m_stBasicInfo.bDimmingRearviewMirror = (bydata[8] & 128) > 0;
                                ChryslerCan.m_stBasicInfo.bForwardWarningAutomaticBraking = (bydata[8] & 64) > 0;
                                ChryslerCan.m_stBasicInfo.bForwardCollisionWarning = (bydata[8] & 32) > 0;
                                ChryslerCan.m_stBasicInfo.bParkingGuideLinesParkview = (bydata[8] & 16) > 0;
                                ChryslerCan.m_stBasicInfo.bSport = (bydata[8] & 8) > 0;
                                ChryslerCan.m_stBasicInfo.bLaneDepartureWarning = (bydata[8] & 4) > 0;
                                ChryslerCan.m_stBasicInfo.bForwardCollisionWarning2 = (bydata[8] & 2) > 0;
                                ChryslerCan.m_stBasicInfo.bPKey = (bydata[8] & 1) > 0;
                                ChryslerCan.m_stBasicInfo.iVolumeAgoParksense = ((bydata[9] & 255) >> 6) & 3;
                                ChryslerCan.m_stBasicInfo.iAfterParksenseVolume = ((bydata[9] & 255) >> 4) & 3;
                                ChryslerCan.m_stBasicInfo.iLanesenseWarning = ((bydata[9] & 255) >> 2) & 3;
                                ChryslerCan.m_stBasicInfo.iLanesenseIntensity = bydata[9] & 3;
                                ChryslerCan.m_stBasicInfo.iPowerSteering = ((bydata[10] & 255) >> 6) & 3;
                                ChryslerCan.m_stBasicInfo.iBusySpotAlert = ((bydata[10] & 255) >> 4) & 3;
                            }
                            if (bydata.length > 11) {
                                if ((bydata[10] & 8) > 0) {
                                    ChryslerCan.m_stBasicInfo.bStartStop = true;
                                } else {
                                    ChryslerCan.m_stBasicInfo.bStartStop = false;
                                }
                                if ((bydata[10] & 4) > 0) {
                                    ChryslerCan.m_stBasicInfo.bPowerMirrors = true;
                                } else {
                                    ChryslerCan.m_stBasicInfo.bPowerMirrors = false;
                                }
                                if ((bydata[10] & 2) > 0) {
                                    ChryslerCan.m_stBasicInfo.bFrontSensorDriving = true;
                                } else {
                                    ChryslerCan.m_stBasicInfo.bFrontSensorDriving = false;
                                }
                                if ((bydata[10] & 1) > 0) {
                                    ChryslerCan.m_stBasicInfo.bPowerTailgate = true;
                                } else {
                                    ChryslerCan.m_stBasicInfo.bPowerTailgate = false;
                                }
                                if ((bydata[11] & 128) > 0) {
                                    ChryslerCan.m_stBasicInfo.bOnOffAutomaticallyAdjust = true;
                                } else {
                                    ChryslerCan.m_stBasicInfo.bOnOffAutomaticallyAdjust = false;
                                }
                                if ((bydata[11] & 64) > 0) {
                                    ChryslerCan.m_stBasicInfo.bSuspensionInforDisplay = true;
                                } else {
                                    ChryslerCan.m_stBasicInfo.bSuspensionInforDisplay = false;
                                }
                                if ((bydata[11] & 32) > 0) {
                                    ChryslerCan.m_stBasicInfo.bTireJack = true;
                                } else {
                                    ChryslerCan.m_stBasicInfo.bTireJack = false;
                                }
                                if ((bydata[11] & 16) > 0) {
                                    ChryslerCan.m_stBasicInfo.bTransportMode = true;
                                } else {
                                    ChryslerCan.m_stBasicInfo.bTransportMode = false;
                                }
                                if ((bydata[11] & 8) > 0) {
                                    ChryslerCan.m_stBasicInfo.bWheelCalibrationMode = true;
                                } else {
                                    ChryslerCan.m_stBasicInfo.bWheelCalibrationMode = false;
                                }
                                if ((bydata[11] & 4) > 0) {
                                    ChryslerCan.m_stBasicInfo.bSpeedUnit = true;
                                } else {
                                    ChryslerCan.m_stBasicInfo.bSpeedUnit = false;
                                }
                                ChryslerCan.m_stBasicInfo.iFuelUnit = bydata[11] & 255 & 3;
                            }
                            if (bydata.length > 12) {
                                ChryslerCan.m_stBasicInfo.iVolumetricUnit = (bydata[12] >> 6) & 3;
                                ChryslerCan.m_stBasicInfo.iPressureUnit = (bydata[12] >> 4) & 3;
                                if ((8 & bydata[12]) > 0) {
                                    ChryslerCan.m_stBasicInfo.bTempUnit = true;
                                } else {
                                    ChryslerCan.m_stBasicInfo.bTempUnit = false;
                                }
                                ChryslerCan.m_stBasicInfo.iPowerUnit = bydata[12] & 3;
                            }
                            if (ChryslerCan.m_stBasicInfo.bSport != ChryslerCan.this.bSportOld) {
                                ChryslerCan.this.bSportOld = ChryslerCan.m_stBasicInfo.bSport;
                                ChryslerCan.this.mHandler.sendEmptyMessage(4096);
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanCarMeterInfoCmd(byte[] bydata) {
                            Log.i(ChryslerCan.TAG, "OnHandleCanCarMeterInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 14) {
                                return;
                            }
                            ChryslerCan.this.iCarSpeed = bydata[4] & 255;
                            ChryslerCan.this.byEngineSpeedH = (byte) (bydata[7] & 255);
                            ChryslerCan.this.byEngineSpeedL = (byte) (bydata[8] & 255);
                            int i = 0;
                            byte[] bArr = {(byte) ChryslerCan.this.iCarSpeed, ChryslerCan.this.byEngineSpeedH, ChryslerCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            ChryslerCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            ChryslerCan.this.mCarAirState.m_OutSideTemp = bydata[9] & 255;
                            if (ChryslerCan.this.mOutSideTempOld != ChryslerCan.this.mCarAirState.m_OutSideTemp) {
                                ChryslerCan.this.mOutSideTempOld = ChryslerCan.this.mCarAirState.m_OutSideTemp;
                                String strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), String.format(Locale.US, "%.1f", Float.valueOf((ChryslerCan.this.mCarAirState.m_OutSideTemp * 0.5f) - 40.0f)) + "℃", ChryslerCan.this.mbTmpUnitC);
                                Intent intent2 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent2.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                ChryslerCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                            if ((bydata[3] & 32) > 0) {
                                i = 128;
                                Log.i(ChryslerCan.TAG, "TurnLight Right On: ");
                            } else if ((bydata[3] & 16) > 0) {
                                i = 64;
                                Log.i(ChryslerCan.TAG, "TurnLight Left On: ");
                            } else {
                                Log.i(ChryslerCan.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent3 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent3.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                            ChryslerCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                        }

                        /* JADX WARN: Code duplicated, block: B:171:0x051d  */
                        /* JADX WARN: Code duplicated, block: B:173:0x0520  */
                        /* JADX WARN: Code duplicated, block: B:175:0x052a  */
                        /* JADX WARN: Code duplicated, block: B:177:0x0536  */
                        /* JADX WARN: Code duplicated, block: B:179:0x053c  */
                        /* JADX WARN: Code duplicated, block: B:182:0x0541  */
                        /* JADX WARN: Code duplicated, block: B:184:0x054b  */
                        /* JADX WARN: Code duplicated, block: B:186:0x0557  */
                        /* JADX WARN: Code duplicated, block: B:188:0x055a  */
                        /* JADX WARN: Code duplicated, block: B:190:0x0564  */
                        /* JADX WARN: Code duplicated, block: B:195:0x058b  */
                        /* JADX WARN: Code duplicated, block: B:199:0x052b A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:202:0x054c A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:205:0x0565 A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:206:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r6v12 */
                        /* JADX WARN: Type inference failed for: r6v8 */
                        public void OnHandleCanAirCmd(byte[] bArr) {
                            String string;
                            String string2;
                            int i;
                            char c;
                            int i2;
                            int i3;
                            int i4;
                            boolean z;
                            int i5;
                            int i6;
                            boolean z2;
                            String string3;
                            Log.i(ChryslerCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bArr));
                            if ((bArr[3] & 128) > 0) {
                                ChryslerCan.this.mCarAirState.bAirOn = true;
                            } else {
                                ChryslerCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bArr[3] & 64) > 0) {
                                ChryslerCan.this.mCarAirState.bAcOn = true;
                            } else {
                                ChryslerCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bArr[3] & 32) > 0) {
                                ChryslerCan.this.mCarAirState.bOutCircleOn = false;
                            } else {
                                ChryslerCan.this.mCarAirState.bOutCircleOn = true;
                            }
                            if ((bArr[3] & 16) > 0) {
                                ChryslerCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                ChryslerCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bArr[3] & 8) > 0) {
                                ChryslerCan.this.mCarAirState.bAutoOn2 = true;
                            } else {
                                ChryslerCan.this.mCarAirState.bAutoOn2 = false;
                            }
                            if ((bArr[3] & 4) > 0) {
                                ChryslerCan.this.mCarAirState.bDualOn = false;
                            } else {
                                ChryslerCan.this.mCarAirState.bDualOn = true;
                            }
                            if ((bArr[3] & 2) > 0) {
                                ChryslerCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                ChryslerCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if (ChryslerCan.this.mCarType == 288) {
                                if ((bArr[7] & 4) > 0) {
                                    ChryslerCan.this.mCarAirState.bMaxFrontOn = true;
                                } else {
                                    ChryslerCan.this.mCarAirState.bMaxFrontOn = false;
                                }
                            }
                            if ((bArr[3] & 1) > 0) {
                                ChryslerCan.this.mCarAirState.bRearOn = true;
                            } else {
                                ChryslerCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bArr[4] & 128) > 0) {
                                ChryslerCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                ChryslerCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bArr[4] & 64) > 0) {
                                ChryslerCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                ChryslerCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bArr[4] & 32) > 0) {
                                ChryslerCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                ChryslerCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            ChryslerCan.this.mCarAirState.byFunStrength = bArr[4] & 15;
                            if (ChryslerCan.this.mCarType == 288) {
                                ChryslerCan.this.mCarAirState.byMaxFunStrengthStall = 8;
                            }
                            ChryslerCan.this.mCarAirState.m_byTempUnit = 1;
                            int i7 = bArr[5] & 255;
                            String string4 = "--";
                            if (i7 == 0) {
                                string = ChryslerCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (i7 == 127) {
                                string = "--";
                            } else if (i7 == 255) {
                                string = ChryslerCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = ChryslerCan.m_stBasicInfo.bDistanceUnit ? ((bArr[5] & 255) * 0.5f) + "°F" : ((bArr[5] & 255) * 0.5f) + "°C";
                            }
                            Log.i(ChryslerCan.TAG, "OnHandleCanAirCmd: " + ChryslerCan.this.mCarAirState.m_byTempUnit + " | " + ChryslerCan.this.mCarAirState.m_byLeftTemp);
                            ChryslerCan.this.mCarAirState.m_byLeftTemp = string;
                            int i8 = bArr[6] & 255;
                            if (i8 == 0) {
                                string2 = ChryslerCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (i8 == 127) {
                                string2 = "--";
                            } else if (i8 == 255) {
                                string2 = ChryslerCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = ChryslerCan.m_stBasicInfo.bDistanceUnit ? ((bArr[6] & 255) * 0.5f) + "°F" : ((bArr[6] & 255) * 0.5f) + "°C";
                            }
                            ChryslerCan.this.mCarAirState.m_byRighTemp = string2;
                            if (ChryslerCan.this.mChangeAirButtonOrder) {
                                ChryslerCan.this.mCarAirState.m_byLeftTemp = string2;
                                ChryslerCan.this.mCarAirState.m_byRighTemp = string;
                            }
                            if (!ChryslerCan.this.mCarAirState.bAirOn) {
                                ChryslerCan.this.mCarAirState.m_byLeftTemp = "";
                                ChryslerCan.this.mCarAirState.m_byRighTemp = "";
                            }
                            ChryslerCan.this.mCarAirState.byRearFunStrength = (bArr[7] & 240) >> 4;
                            if ((bArr[7] & 8) > 0) {
                                ChryslerCan.this.mCarAirState.bAcMax = true;
                            } else {
                                ChryslerCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bArr[7] & 2) > 0) {
                                ChryslerCan.this.mCarAirState.bWheelHeat = true;
                            } else {
                                ChryslerCan.this.mCarAirState.bWheelHeat = false;
                            }
                            ChryslerCan.this.mCarAirState.byLeftColdLevel = ((bArr[8] & 255) >> 6) & 3;
                            ChryslerCan.this.mCarAirState.bLeftSeatHotLevel = ((bArr[8] & 255) >> 4) & 3;
                            ChryslerCan.this.mCarAirState.byRightColdLevel = ((bArr[8] & 255) >> 2) & 3;
                            ChryslerCan.this.mCarAirState.bRightSeatHotLevel = bArr[8] & 255 & 3;
                            if (bArr.length > 11) {
                                if ((bArr[9] & 128) > 0) {
                                    ChryslerCan.this.mCarAirState.bRearAirOn = true;
                                } else {
                                    ChryslerCan.this.mCarAirState.bRearAirOn = false;
                                }
                                if ((bArr[9] & 64) > 0) {
                                    ChryslerCan.this.mCarAirState.bRearAcOn = true;
                                } else {
                                    ChryslerCan.this.mCarAirState.bRearAcOn = false;
                                }
                                if ((bArr[9] & 32) > 0) {
                                    ChryslerCan.this.mCarAirState.bRearAutoOn = true;
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    ChryslerCan.this.mCarAirState.bRearAutoOn = false;
                                }
                                if ((bArr[9] & 16) > 0) {
                                    ChryslerCan.this.mCarAirState.bRearDualOn = z2;
                                } else {
                                    ChryslerCan.this.mCarAirState.bRearDualOn = true;
                                }
                                if ((bArr[9] & 8) > 0) {
                                    ChryslerCan.this.mCarAirState.bRearLock = true;
                                } else {
                                    ChryslerCan.this.mCarAirState.bRearLock = false;
                                }
                                if ((bArr[9] & 4) > 0) {
                                    ChryslerCan.this.mCarAirState.bRearFunDirectHead = true;
                                } else {
                                    ChryslerCan.this.mCarAirState.bRearFunDirectHead = false;
                                }
                                if ((bArr[9] & 2) > 0) {
                                    ChryslerCan.this.mCarAirState.bRearFunDirectLevel = true;
                                } else {
                                    ChryslerCan.this.mCarAirState.bRearFunDirectLevel = false;
                                }
                                if ((bArr[9] & 1) > 0) {
                                    ChryslerCan.this.mCarAirState.bRearFunDirectFoot = true;
                                } else {
                                    ChryslerCan.this.mCarAirState.bRearFunDirectFoot = false;
                                }
                                int i9 = bArr[10] & 255;
                                if (i9 == 0) {
                                    string3 = ChryslerCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i9 == 127) {
                                    string3 = "--";
                                } else if (i9 == 255) {
                                    string3 = ChryslerCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string3 = ChryslerCan.m_stBasicInfo.bDistanceUnit ? ((bArr[10] & 255) * 0.5f) + "°F" : ((bArr[10] & 255) * 0.5f) + "°C";
                                }
                                ChryslerCan.this.mCarAirState.m_byRearLeftTemp = string3;
                                int i10 = bArr[11] & 255;
                                if (i10 == 0) {
                                    string4 = ChryslerCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i10 != 127) {
                                    string4 = i10 == 255 ? ChryslerCan.this.mContext.getString(R.string.lbl_hi) : ChryslerCan.m_stBasicInfo.bDistanceUnit ? ((bArr[11] & 255) * 0.5f) + "°F" : ((bArr[11] & 255) * 0.5f) + "°C";
                                }
                                ChryslerCan.this.mCarAirState.m_byRearRighTemp = string4;
                            }
                            if (bArr.length > 12) {
                                if ((bArr[12] & 128) > 0) {
                                    ChryslerCan.this.mCarAirState.bFunDirectHead_Right = true;
                                } else {
                                    ChryslerCan.this.mCarAirState.bFunDirectHead_Right = false;
                                }
                                if ((bArr[12] & 64) > 0) {
                                    ChryslerCan.this.mCarAirState.bFunDirectLevel_Right = true;
                                } else {
                                    ChryslerCan.this.mCarAirState.bFunDirectLevel_Right = false;
                                }
                                if ((bArr[12] & 32) > 0) {
                                    ChryslerCan.this.mCarAirState.bFunDirectFoot_Right = true;
                                } else {
                                    ChryslerCan.this.mCarAirState.bFunDirectFoot_Right = false;
                                }
                                if ((bArr[12] & 16) > 0) {
                                    ChryslerCan.this.mCarAirState.bAQSInCircle = true;
                                    c = 2;
                                    i2 = 0;
                                } else {
                                    i = 0;
                                    ChryslerCan.this.mCarAirState.bAQSInCircle = false;
                                }
                                if ((bArr[c] & 255) == 9) {
                                    i6 = i2;
                                    z = i2;
                                    while (i6 < 12) {
                                        if (bArr[i6] != ChryslerCan.mAirDataold[i6]) {
                                            z = 1;
                                        }
                                        ChryslerCan.mAirDataold[i6] = bArr[i6];
                                        i6++;
                                        z = z;
                                    }
                                } else if ((bArr[2] & 255) == 10) {
                                    i5 = i2;
                                    z = i2;
                                    while (i5 < 13) {
                                        if (bArr[i5] != ChryslerCan.mAirDataold[i5]) {
                                            z = 1;
                                        }
                                        ChryslerCan.mAirDataold[i5] = bArr[i5];
                                        i5++;
                                        z = z;
                                    }
                                } else {
                                    i3 = i2;
                                    for (i4 = i2; i4 < 10; i4++) {
                                        if (bArr[i4] != ChryslerCan.mAirDataold[i4]) {
                                            i3 = 1;
                                        }
                                        ChryslerCan.mAirDataold[i4] = bArr[i4];
                                        i3 = i3;
                                    }
                                    z = i3 == true ? 1 : 0;
                                }
                                Log.i(ChryslerCan.TAG, "OnHandleCanAirCmd: " + z);
                                if (z != 0) {
                                    ChryslerCan.this.mHandler.sendEmptyMessage(4096);
                                    Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                    intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, ChryslerCan.this.mCarAirState);
                                    ChryslerCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                            }
                            i = 0;
                            c = 2;
                            i2 = i;
                            if ((bArr[c] & 255) == 9) {
                                i6 = i2;
                                z = i2;
                                while (i6 < 12) {
                                    if (bArr[i6] != ChryslerCan.mAirDataold[i6]) {
                                        z = 1;
                                    }
                                    ChryslerCan.mAirDataold[i6] = bArr[i6];
                                    i6++;
                                    z = z;
                                }
                            } else if ((bArr[2] & 255) == 10) {
                                i5 = i2;
                                z = i2;
                                while (i5 < 13) {
                                    if (bArr[i5] != ChryslerCan.mAirDataold[i5]) {
                                        z = 1;
                                    }
                                    ChryslerCan.mAirDataold[i5] = bArr[i5];
                                    i5++;
                                    z = z;
                                }
                            } else {
                                i3 = i2;
                                while (i4 < 10) {
                                    if (bArr[i4] != ChryslerCan.mAirDataold[i4]) {
                                        i3 = 1;
                                    }
                                    ChryslerCan.mAirDataold[i4] = bArr[i4];
                                    i3 = i3;
                                }
                                z = i3 == true ? 1 : 0;
                            }
                            Log.i(ChryslerCan.TAG, "OnHandleCanAirCmd: " + z);
                            if (z != 0) {
                                ChryslerCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, ChryslerCan.this.mCarAirState);
                                ChryslerCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmdCyt(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(ChryslerCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            int i = BaseCan.m_iWheelTrackData & 2047;
                            if (i > 480) {
                                i = 480;
                            }
                            if ((bydata[3] & 1) > 0) {
                                iBIT_ON = BaseCan.BIT_ON(i / 12, 7);
                            } else {
                                iBIT_ON = i / 12;
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(ChryslerCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(ChryslerCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 11) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 13) {
                                            BaseCan.g_byKeyVal = 6;
                                        } else if (BaseCan.iCanCar_button == 16) {
                                            BaseCan.g_byKeyVal = 85;
                                        } else if (BaseCan.iCanCar_button == 24) {
                                            BaseCan.g_byKeyVal = 1;
                                        } else if (BaseCan.iCanCar_button == 25) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 28) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 29) {
                                            BaseCan.g_byKeyVal = 21;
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
                            if (bydata[4] >= 1) {
                                int i = bydata[3] & 255;
                                Log.i(ChryslerCan.TAG, "iButton == " + BaseCan.iCanCar_button);
                                if (i == 17) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 18;
                                } else if (i == 18) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 19;
                                } else if (i == 19) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 2;
                                } else if (i == 20) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 3;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(ChryslerCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                ChryslerCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(ChryslerCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 4) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 2);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2);
                            }
                            if ((bydata[3] & 8) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 3);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3);
                            }
                            if ((bydata[3] & 16) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 5);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5);
                            }
                            if ((bydata[3] & 32) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 4);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4);
                            }
                            if ((bydata[3] & 64) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 7);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7);
                            }
                            if ((bydata[3] & 128) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 6);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                ChryslerCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanRearRadarInfoCmd(byte[] bydata) {
                            Log.i(ChryslerCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0 || b > 4) {
                                    BaseCan.m_stBackRadarInfo[i] = -96;
                                } else {
                                    BaseCan.m_stBackRadarInfo[i] = (byte) ChryslerCan.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(ChryslerCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    Log.i(ChryslerCan.TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bArr));
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(ChryslerCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0 || b > 4) {
                                    BaseCan.m_stHeadRadarInfo[i] = -96;
                                } else {
                                    BaseCan.m_stHeadRadarInfo[i] = (byte) ChryslerCan.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(ChryslerCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    Log.i(ChryslerCan.TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bArr));
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            Log.i(ChryslerCan.TAG, "OnHandleCanVersionCmd: " + EventUtils.bytesToHexString(bydata));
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

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar;
        if (this.mCarAirView == null || (horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel)) == null) {
            return;
        }
        if (this.mCarType == 288) {
            horizonSeekBar.setMax(8);
        }
        if (level >= 9 || this.mCarAirState.bSmallAutoOn) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCanAirInfo() {
        boolean z;
        String str = this.mCarAirState.m_byLeftTemp;
        String str2 = this.mCarAirState.m_byRighTemp;
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        if (tempView != null) {
            tempView.setText(str);
        }
        if (tempView2 != null) {
            tempView2.setText(str2);
        }
        setAirFanLevel(this.mCarAirState.byFunStrength);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(R.id.btnCarInnerLoop);
        if (this.mCarAirState.bAQSInCircle) {
            if (imageButton2 != null) {
                imageButton2.setImageLevel(2);
            }
            setAirBtnColor(R.id.btnCarInnerLoop, true);
        } else {
            if (imageButton2 != null) {
                imageButton2.setImageLevel(this.mCarAirState.bOutCircleOn ? 1 : 0);
            }
            setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        }
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        setAirBtnColor(R.id.btnFanMid, this.mCarAirState.bFunDirectLevel);
        setAirBtnColor(R.id.btnFanDown, this.mCarAirState.bFunDirectFoot);
        setAirBtnColor(R.id.btnFWndDefrost, this.mCarAirState.bFunDirectHead);
        setAirBtnColor(R.id.btnFanMidSub, this.mCarAirState.bFunDirectLevel_Right);
        setAirBtnColor(R.id.btnFanDownSub, this.mCarAirState.bFunDirectFoot_Right);
        setAirBtnColor(R.id.btnFWndDefrostSub, this.mCarAirState.bFunDirectHead_Right);
        if (this.mCarAirState.bFunDirectHead && this.mCarAirState.bFunDirectFoot) {
            setAirBtnColor(R.id.btnDownUp, true);
        } else {
            setAirBtnColor(R.id.btnDownUp, false);
        }
        if (this.mCarAirState.bFunDirectLevel && this.mCarAirState.bFunDirectFoot) {
            setAirBtnColor(R.id.btnDownMid, true);
        } else {
            setAirBtnColor(R.id.btnDownMid, false);
        }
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
        if (this.bFunHeadRightOld != this.mCarAirState.bFunDirectHead_Right) {
            this.bFunHeadRightOld = this.mCarAirState.bFunDirectHead_Right;
            z = true;
        }
        if (this.bFunLevelRightOld != this.mCarAirState.bFunDirectLevel_Right) {
            this.bFunLevelRightOld = this.mCarAirState.bFunDirectLevel_Right;
            z = true;
        }
        if (this.bFunFootRightOld != this.mCarAirState.bFunDirectFoot_Right) {
            this.bFunFootRightOld = this.mCarAirState.bFunDirectFoot_Right;
            z = true;
        }
        Log.i(TAG, "OnRefreshCanAirInfo: bFunChange = " + z);
        if (z) {
            setAirWindModeAnimStart(0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnMONO, this.mCarAirState.bMONO);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnAutoRight, this.mCarAirState.bAutoOn2);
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
        setAirBtnColor(R.id.btnWheelHot, this.mCarAirState.bWheelHeat);
        setAirBtnColor(R.id.btnRearDual, this.mCarAirState.bRearDualOn);
        setAirBtnColor(R.id.btnRearAuto, this.mCarAirState.bRearAutoOn);
        setAirBtnColor(R.id.btnRearAC, this.mCarAirState.bRearAcOn);
        ImageButton imageButton3 = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton3 != null) {
            imageButton3.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnRearFWndDefrost, this.mCarAirState.bRearFunDirectHead);
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        if (this.mCarAirState.bRearFunDirectLevel && this.mCarAirState.bRearFunDirectFoot) {
            setAirBtnColor(R.id.btnRearDownMid, true);
        } else {
            setAirBtnColor(R.id.btnRearDownMid, false);
        }
        setAirBtnColor(R.id.btnSport, m_stBasicInfo.bSport);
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
        setRearAirFanLevel(this.mCarAirState.byRearFunStrength);
    }

    private void setRearAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbRearAirLevel);
        if (horizonSeekBar != null) {
            if (level >= 8 || this.mCarAirState.bRearAutoOn) {
                horizonSeekBar.setDrawText("A");
            } else {
                horizonSeekBar.setDrawText("" + level);
            }
            horizonSeekBar.setProgress(level);
        }
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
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

    public void sendAmpData() {
        SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_WAKE_UP, 7, (byte) m_stBasicInfo.iMainVol, (byte) m_stBasicInfo.iBALVol, (byte) m_stBasicInfo.iFADVol, (byte) m_stBasicInfo.iBassVol, (byte) m_stBasicInfo.iMiddleVol, (byte) m_stBasicInfo.iTrebleVol, (byte) (((m_stBasicInfo.byLoopbacksoundVal << 7) & 128) | m_stBasicInfo.byASLVal)});
    }

    public void LoadCanSndSet() {
        if (this.mProvider != null) {
            m_stBasicInfo.iMainVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 25);
            m_stBasicInfo.iBALVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 7);
            m_stBasicInfo.iFADVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 7);
            m_stBasicInfo.iBassVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 9);
            m_stBasicInfo.iMiddleVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 9);
            m_stBasicInfo.iTrebleVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 9);
            m_stBasicInfo.byASLVal = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_BYSPEED_CAN, 0);
            m_stBasicInfo.byLoopbacksoundVal = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_LOOP_BACK_SOUND_KEY, 0);
        }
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
            ChryslerCan.this.mHandler.removeMessages(ChryslerCan.MSG_REFRESH_COMPASS);
            Message message = new Message();
            message.obj = Double.valueOf(degree);
            message.what = ChryslerCan.MSG_REFRESH_COMPASS;
            ChryslerCan.this.mHandler.sendMessage(message);
        }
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
}
