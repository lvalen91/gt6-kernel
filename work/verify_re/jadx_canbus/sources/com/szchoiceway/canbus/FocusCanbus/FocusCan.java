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
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class FocusCan extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_AUTOMATIC_PARKING_CMD = 40;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 22;
    public static final byte CAN_CAR_SPEED_INFO_CMD1 = 106;
    public static final byte CAN_ENGINE_SPEED_CMD = -119;
    public static final byte CAN_ENGINE_SPEED_CMD1 = 104;
    public static final byte CAN_ENGINE_SPEED_DJ_CMD = 101;
    public static final byte CAN_FUEL_AND_MILEAGE_CMD = 51;
    public static final byte CAN_LANGUAGE_SET_CMD = 39;
    public static final byte CAN_SYNCV3_MEDIA_PLAYTIME_INFO_CMD = 82;
    public static final byte CAN_SYNCV3_MENU_INFO_CMD = 80;
    public static final byte CAN_SYNCV3_MENU_ITEM_INFO_CMD = 81;
    public static final byte CAN_SYNCV3_PHONE_CALLTIME_INFO_CMD = 83;
    public static final byte CAN_SYNC_AUDIO_SWITCH_REQUEST_CMD = 121;
    public static final byte CAN_SYNC_SRT_DOWN_CMD = 113;
    public static final byte CAN_SYNC_SRT_UP_CMD = 112;
    public static final byte CAN_SYNC_STATUS_CMD = 120;
    public static final byte CAN_SYNC_STR_SOFT_CMD = 114;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = -120;
    public static final byte CAN_TURN_LIGHT_INFO_CMD1 = 103;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 50;
    public static final byte CAN_VEHICLE_SET_ACK_CMD = -48;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    public static final byte CAN_WHEEL_TRACK_CMD1 = 102;
    public static final byte CAN_WHEEL_TRACK_CMD_XP = 53;
    protected static final String TAG = "FocusCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTOMATIC_PARKING = 4104;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_CHECK_CALL_PLAY_EVT = 4149;
    private static final int WHAT_CONNECT_SRV = 4103;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_REQUEST_XP_ENGINE_SPEED_EVT = 4232;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_CAN_WHEEL_CHECK_EVT = 4148;
    private static final int WHAT_SHOW_WND = 4099;
    private int iFanMode;
    private int iSpeedUnit;
    private byte[] mAutoMatpicParkingByte;
    private DaojunClickEvent mDaojunEvt;
    private boolean mDataFromA6;
    private FocusClickEvent mFocusEvt;
    private Handler mHandler;
    public HeadlightMsg_5 mHeadlightMsg5;
    protected CanBusModule mModel;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public static com.szchoiceway.canbus.FengTian.stBasicInfo m_stBasicInfo2 = new com.szchoiceway.canbus.FengTian.stBasicInfo();
    public static stFocusSetInfo m_stCarSetStatus = new stFocusSetInfo();
    public static stSyncInfo m_stSyncInfo = new stSyncInfo();
    public static stSyncV3MenuInfo m_stSyncV3MenuInfo = new stSyncV3MenuInfo();
    public static stSyncV3MenuItemInfo m_stSyncV3MenuItemInfo = new stSyncV3MenuItemInfo();
    public static stSyncV3MediaPlayTimeInfo m_stSyncV3MediaPlayTimeInfo = new stSyncV3MediaPlayTimeInfo();
    public static stSyncV3PhoneCallInfo m_stSyncV3PhoneCallInfo = new stSyncV3PhoneCallInfo();
    public static byte mbyTurnRightData = 0;
    public static byte mbyTurnRightDataOld = 0;
    private static byte[] mAirDataold = new byte[8];

    public void SendRadioInfo(int iMode) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public FocusCan(Context context) {
        super(context);
        this.mFocusEvt = new FocusClickEvent();
        this.mDaojunEvt = new DaojunClickEvent();
        this.iSpeedUnit = 0;
        this.mDataFromA6 = false;
        this.mAutoMatpicParkingByte = null;
        this.mHeadlightMsg5 = null;
        this.mModel = new CanBusModule();
        this.iFanMode = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FocusCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    FocusCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4099) {
                    FocusCan.this.showCarAirWnd();
                    return;
                }
                if (i == FocusCan.WHAT_AUTOMATIC_PARKING) {
                    if (FocusCan.this.mAutoMatpicParkingByte != null) {
                        Intent intent = new Intent(EventUtils.CAR_AUTOMATIC_PARKING);
                        intent.putExtra(EventUtils.CAR_AUTOMATIC_PARKING_INFO, FocusCan.this.mAutoMatpicParkingByte);
                        FocusCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                            try {
                                if (!BaseCan.mApp.getEvtService().IsBackCarConneted() && FocusCan.this.mHeadlightMsg5 != null) {
                                    FocusCan.this.mHeadlightMsg5.setNotiyData(FocusCan.this.mAutoMatpicParkingByte);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }
                        FocusCan.this.mHandler.removeMessages(FocusCan.WHAT_AUTOMATIC_PARKING);
                        if (FocusCan.this.mAutoMatpicParkingByte[4] < 2 || (FocusCan.this.mAutoMatpicParkingByte[3] & 1) == 0) {
                            return;
                        }
                        FocusCan.this.mHandler.sendEmptyMessageDelayed(FocusCan.WHAT_AUTOMATIC_PARKING, 1000L);
                        return;
                    }
                    return;
                }
                if (i == FocusCan.WHAT_HIDE_AIR_WND) {
                    Log.i(FocusCan.TAG, "Hide Air Wnd");
                    return;
                }
                if (i == FocusCan.WHAT_REQUEST_XP_ENGINE_SPEED_EVT) {
                    try {
                        if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && !BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                            FocusCan.this.sendQToCan((byte) 41, (byte) 2);
                        }
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                    FocusCan.this.mHandler.removeMessages(FocusCan.WHAT_REQUEST_XP_ENGINE_SPEED_EVT);
                    FocusCan.this.mHandler.sendEmptyMessageDelayed(FocusCan.WHAT_REQUEST_XP_ENGINE_SPEED_EVT, 500L);
                    return;
                }
                if (i == 4101) {
                    View view = FocusCan.this.mCarAirView;
                    return;
                }
                if (i != 4102) {
                    switch (i) {
                        case 4146:
                            if (BaseCan.mbyDoorData != BaseCan.mbyDoorDataOld) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                            }
                            if (BaseCan.mbyDoorData != 0) {
                                Intent intent2 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent2.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                FocusCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                            break;
                        case FocusCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            byte[] bArr = {-127, 1, 0};
                            FocusCan.this.SendCmdLstToCanbus(bArr);
                            FocusCan.this.SendCmdLstToCanbus(bArr);
                            bArr[2] = 1;
                            FocusCan.this.SendCmdLstToCanbus(bArr);
                            FocusCan.this.SendCmdLstToCanbus(bArr);
                            FocusCan.this.mHandler.removeMessages(FocusCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                            FocusCan.this.sendQToCan((byte) 33, (byte) 0);
                            FocusCan.this.sendQToCan((byte) 48, (byte) 0);
                            FocusCan.this.sendQToCan((byte) 39, (byte) 0);
                            if (FocusCan.this.mAirSupplierID == 1) {
                                if (FocusCan.this.mCarType == 1 || FocusCan.this.mCarType == 2) {
                                    FocusCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 1, 1});
                                }
                            }
                            break;
                        case FocusCan.WHAT_SEND_CAN_WHEEL_CHECK_EVT /* 4148 */:
                            try {
                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    if (FocusCan.this.mAirSupplierID == 20) {
                                        FocusCan.this.sendQToCan((byte) 102, (byte) -1);
                                    } else {
                                        FocusCan.this.sendQToCan((byte) 102, (byte) 0);
                                    }
                                }
                            } catch (RemoteException e3) {
                                e3.printStackTrace();
                            }
                            if (FocusCan.this.mAirSupplierID == 20) {
                                FocusCan.this.sendQToCan((byte) 101, (byte) -1);
                                FocusCan.this.sendQToCan((byte) 22, (byte) -1);
                            } else {
                                FocusCan.this.sendQToCan((byte) 103, (byte) 0);
                                FocusCan.this.sendQToCan((byte) 104, (byte) 0);
                                FocusCan.this.sendQToCan((byte) 106, (byte) 0);
                            }
                            FocusCan.this.mHandler.removeMessages(FocusCan.WHAT_SEND_CAN_WHEEL_CHECK_EVT);
                            FocusCan.this.mHandler.sendEmptyMessageDelayed(FocusCan.WHAT_SEND_CAN_WHEEL_CHECK_EVT, 500L);
                            break;
                        case FocusCan.WHAT_CHECK_CALL_PLAY_EVT /* 4149 */:
                            FocusCan.m_stSyncInfo.bDeviceInPlaying = false;
                            FocusCan.this.mHandler.removeMessages(FocusCan.WHAT_CHECK_CALL_PLAY_EVT);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            break;
                    }
                    return;
                }
                FocusCan.this.updateCarAirWnd();
            }
        };
        if (this.mCarType == 12 || this.mCarType == 14 || this.mCarType == 11) {
            this.mHeadlightMsg5 = new HeadlightMsg_5(this.mContext);
        }
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        if (this.mAirSupplierID == 12) {
            this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_XP_ENGINE_SPEED_EVT, 500L);
        } else {
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_WHEEL_CHECK_EVT, 500L);
        }
        Log.i(TAG, "***FocusCan****");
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
        if (this.mCarType == 70) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_mondeo_zhisheng_lo);
        } else if (this.mCarType == 69) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_mondeo_zhisheng);
        } else if (this.mAirSupplierID == 20 && this.mCarType == 12) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_focus_dj);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_main);
        }
        initFocusView();
    }

    private void initFocusView() {
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnExitRearAir, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnRearAir, R.id.btnRearLock};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 19; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                if (this.mAirSupplierID == 1 && (this.mCarType == 1 || this.mCarType == 2)) {
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(this.mFocusEvt);
                    }
                } else if (this.mAirSupplierID == 1 && (this.mCarType == 69 || this.mCarType == 70)) {
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(this.mFocusEvt);
                    }
                } else if (this.mLogoType == 216) {
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(this.mFocusEvt);
                    }
                } else if (this.mAirSupplierID == 20) {
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(this.mDaojunEvt);
                    }
                } else if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(this.mFocusEvt);
                }
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                if (this.mAirSupplierID == 1 && (this.mCarType == 1 || this.mCarType == 2)) {
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setOnClickListener(this.mFocusEvt);
                    }
                } else if (this.mAirSupplierID == 1 && (this.mCarType == 69 || this.mCarType == 70)) {
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setOnClickListener(this.mFocusEvt);
                    }
                } else if (this.mLogoType == 216) {
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setOnClickListener(this.mFocusEvt);
                    }
                } else if (this.mAirSupplierID == 20) {
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setOnClickListener(this.mDaojunEvt);
                    }
                } else if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnClickListener(this.mFocusEvt);
                }
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    class FocusClickEvent implements View.OnClickListener, View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            return false;
        }

        FocusClickEvent() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            int i = 56;
            int i2 = 57;
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 2);
                    SystemClock.sleep(300L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 4);
                    SystemClock.sleep(300L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 23);
                    SystemClock.sleep(300L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 3);
                    SystemClock.sleep(300L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 24);
                    SystemClock.sleep(300L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    if (FocusCan.this.mLogoType == 216 || (FocusCan.this.mAirSupplierID == 12 && (FocusCan.this.mCarType == 12 || FocusCan.this.mCarType == 11 || FocusCan.this.mCarType == 14))) {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 32);
                    } else {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 55);
                    }
                    SystemClock.sleep(300L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    if (FocusCan.this.mLogoType == 216 || (FocusCan.this.mAirSupplierID == 12 && (FocusCan.this.mCarType == 12 || FocusCan.this.mCarType == 11 || FocusCan.this.mCarType == 14))) {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 25);
                    } else {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 62);
                    }
                    SystemClock.sleep(300L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    if (FocusCan.this.mLogoType == 216 || (FocusCan.this.mAirSupplierID == 12 && (FocusCan.this.mCarType == 12 || FocusCan.this.mCarType == 11 || FocusCan.this.mCarType == 14))) {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 30);
                    } else {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 53);
                    }
                    SystemClock.sleep(300L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    FocusCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    if (FocusCan.this.mLogoType == 216 || (FocusCan.this.mAirSupplierID == 12 && (FocusCan.this.mCarType == 12 || FocusCan.this.mCarType == 11 || FocusCan.this.mCarType == 14))) {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 34);
                    } else {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 57);
                    }
                    SystemClock.sleep(300L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    if (FocusCan.this.mLogoType == 216 || (FocusCan.this.mAirSupplierID == 12 && (FocusCan.this.mCarType == 12 || FocusCan.this.mCarType == 11 || FocusCan.this.mCarType == 14))) {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 33);
                    } else {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 56);
                    }
                    SystemClock.sleep(300L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    if (FocusCan.this.mLogoType == 216 || (FocusCan.this.mAirSupplierID == 12 && (FocusCan.this.mCarType == 12 || FocusCan.this.mCarType == 11 || FocusCan.this.mCarType == 14))) {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 31);
                    } else {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 54);
                    }
                    SystemClock.sleep(300L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    FocusCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (FocusCan.this.mLogoType == 216 || (FocusCan.this.mAirSupplierID == 12 && (FocusCan.this.mCarType == 12 || FocusCan.this.mCarType == 11 || FocusCan.this.mCarType == 14))) {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 26);
                    } else {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 49);
                    }
                    SystemClock.sleep(100L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if (FocusCan.this.mLogoType == 216 || (FocusCan.this.mAirSupplierID == 12 && (FocusCan.this.mCarType == 12 || FocusCan.this.mCarType == 11 || FocusCan.this.mCarType == 14))) {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 27);
                    } else {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 50);
                    }
                    SystemClock.sleep(100L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 58);
                    SystemClock.sleep(300L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (FocusCan.this.iFanMode != 1) {
                        if (FocusCan.this.iFanMode == 2) {
                            if (FocusCan.this.mLogoType == 216 || (FocusCan.this.mAirSupplierID == 12 && (FocusCan.this.mCarType == 12 || FocusCan.this.mCarType == 11 || FocusCan.this.mCarType == 14))) {
                                i2 = 34;
                            }
                            FocusCan.this.iFanMode = 0;
                            i = i2;
                        } else {
                            int i3 = (FocusCan.this.mLogoType == 216 || (FocusCan.this.mAirSupplierID == 12 && (FocusCan.this.mCarType == 12 || FocusCan.this.mCarType == 11 || FocusCan.this.mCarType == 14))) ? 32 : 55;
                            FocusCan.this.iFanMode = 1;
                            i = i3;
                        }
                    } else {
                        if (FocusCan.this.mLogoType == 216 || (FocusCan.this.mAirSupplierID == 12 && (FocusCan.this.mCarType == 12 || FocusCan.this.mCarType == 11 || FocusCan.this.mCarType == 14))) {
                            i = 33;
                        }
                        FocusCan.this.iFanMode = 2;
                    }
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) i);
                    SystemClock.sleep(300L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 1);
                    SystemClock.sleep(300L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 6);
                    SystemClock.sleep(300L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (FocusCan.this.mLogoType == 216 || (FocusCan.this.mAirSupplierID == 12 && (FocusCan.this.mCarType == 12 || FocusCan.this.mCarType == 11 || FocusCan.this.mCarType == 14))) {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 28);
                    } else {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 51);
                    }
                    SystemClock.sleep(100L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (FocusCan.this.mLogoType == 216 || (FocusCan.this.mAirSupplierID == 12 && (FocusCan.this.mCarType == 12 || FocusCan.this.mCarType == 11 || FocusCan.this.mCarType == 14))) {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 29);
                    } else {
                        FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 52);
                    }
                    SystemClock.sleep(100L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 59);
                    SystemClock.sleep(300L);
                    FocusCan.this.sendFocusAirkey(EventUtils.CARTYPE_KOLEOS_LO, (byte) 0);
                    break;
            }
        }
    }

    public void sendFocusAirkey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -58;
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

    class DaojunClickEvent implements View.OnClickListener, View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            return false;
        }

        DaojunClickEvent() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    FocusCan.this.sendDaojunAirkey(8, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(8, (byte) 0);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    FocusCan.this.sendDaojunAirkey(11, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(11, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    FocusCan.this.sendDaojunAirkey(1, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(1, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    FocusCan.this.sendDaojunAirkey(3, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(3, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    FocusCan.this.sendDaojunAirkey(2, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(2, (byte) 0);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    FocusCan.this.sendDaojunAirkey(33, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(33, (byte) 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    FocusCan.this.sendDaojunAirkey(4, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(4, (byte) 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    FocusCan.this.sendDaojunAirkey(6, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(6, (byte) 0);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    FocusCan.this.sendDaojunAirkey(35, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(35, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    FocusCan.this.sendDaojunAirkey(34, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(34, (byte) 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    FocusCan.this.sendDaojunAirkey(7, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(7, (byte) 0);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    FocusCan.this.sendDaojunAirkey(12, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(12, (byte) 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    FocusCan.this.sendDaojunAirkey(13, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(13, (byte) 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    FocusCan.this.sendDaojunAirkey(36, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(36, (byte) 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    FocusCan.this.sendDaojunAirkey(9, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(9, (byte) 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    FocusCan.this.sendDaojunAirkey(10, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(10, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    FocusCan.this.sendDaojunAirkey(5, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(5, (byte) 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (FocusCan.this.mCarType == 12) {
                        FocusCan.this.sendDaojunAirkey(12, (byte) 1);
                        SystemClock.sleep(50L);
                        FocusCan.this.sendDaojunAirkey(12, (byte) 0);
                    } else {
                        FocusCan.this.sendDaojunAirkey(14, (byte) 1);
                        SystemClock.sleep(50L);
                        FocusCan.this.sendDaojunAirkey(14, (byte) 0);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (FocusCan.this.mCarType == 12) {
                        FocusCan.this.sendDaojunAirkey(13, (byte) 1);
                        SystemClock.sleep(50L);
                        FocusCan.this.sendDaojunAirkey(13, (byte) 0);
                    } else {
                        FocusCan.this.sendDaojunAirkey(15, (byte) 1);
                        SystemClock.sleep(50L);
                        FocusCan.this.sendDaojunAirkey(15, (byte) 0);
                    }
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    FocusCan.this.sendDaojunAirkey(37, (byte) 1);
                    SystemClock.sleep(50L);
                    FocusCan.this.sendDaojunAirkey(37, (byte) 0);
                    break;
            }
        }
    }

    public void sendDaojunAirkey(int key, byte keyState) {
        SendCmdLstToCanbus(new byte[]{113, 2, (byte) (key & 255), keyState});
    }

    public void SendReadyCmd() {
        SendCmdLstToCanbus(new byte[]{-58, 2, -95, EventUtils.CMD_SYS_RTC_TIME});
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    public class CanBusModule extends BroadcastReceiver {
        public CanBusModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                if (FocusCan.this.mCustomerType == 1 && (FocusCan.this.mCarType == 14 || FocusCan.this.mCarType == 11)) {
                    return;
                }
                Log.i(FocusCan.TAG, "onReceive WHAT_SHOW_WND");
                FocusCan.this.mHandler.sendEmptyMessage(4099);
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
                Log.i(FocusCan.TAG, "check sum =error:: " + EventUtils.bytesToHexString(bybuf));
                return;
            }
            try {
                if (FocusCan.this.mProcessHandler != null) {
                    FocusCan.this.mProcessHandler.sendMessage(FocusCan.this.mProcessHandler.obtainMessage(bybuf[1], bybuf));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {-64, 2, 1, 1};
        if (iMode == 1) {
            bArr[2] = 1;
            bArr[3] = 1;
        } else if (iMode == 40) {
            bArr[2] = 7;
            bArr[3] = 48;
        } else if (iMode == 6) {
            bArr[2] = 5;
            bArr[3] = 64;
        } else if (iMode == 7) {
            bArr[2] = 11;
            bArr[3] = 64;
        } else if (iMode == 10 || iMode == 11) {
            bArr[2] = 12;
            bArr[3] = 48;
        }
        SendCmdLstToCanbus(bArr);
        SendMediaInfo(iMode);
        SendRadioInfo(iMode);
    }

    public void SendMediaInfo(int iMode) {
        if (iMode == 40 || iMode == 10 || iMode == 11) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
        } else if (iMode == 6) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
        } else if (iMode == 7) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
        }
    }

    public void SendVolInfo(int iMainVol) {
        byte[] bArr = {-60, 1, 0};
        bArr[2] = (byte) iMainVol;
        SendCmdLstToCanbus(bArr);
    }

    public void SendPhoneInfo(int iBtStatus) {
        byte[] bArr = {-59, 7, 0, 0, 0, 0, 0, 0, 0};
        bArr[2] = (byte) iBtStatus;
        SendCmdLstToCanbus(bArr);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.FocusCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    FocusCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FocusCan.2.1
                        public int BIT_OFF(int val, int pos) {
                            return val & (~(1 << pos));
                        }

                        public int BIT_ON(int val, int pos) {
                            return val | (1 << pos);
                        }

                        public int read_bit(int Data, int pos) {
                            int i = 1 << pos;
                            return (Data & i) == i ? 1 : 0;
                        }

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                FocusCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            FocusCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(FocusCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -120) {
                                OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b == -119) {
                                OnHandleCanEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b == 22) {
                                if (FocusCan.this.mAirSupplierID == 12 || FocusCan.this.mAirSupplierID == 20) {
                                    OnHandleCanCarSpeedInfoXPCmd(bydata);
                                    return;
                                } else {
                                    OnHandleCanCarSpeedInfoCmd(bydata);
                                    return;
                                }
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 53) {
                                if (FocusCan.this.mAirSupplierID == 12) {
                                    OnHandleCanWheelTrackXPCmd(bydata);
                                    return;
                                } else {
                                    OnHandleCanTpmsInfoCmd(bydata);
                                    return;
                                }
                            }
                            if (b == 106) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 120) {
                                OnHandleCanSyncStatus(bydata);
                                return;
                            }
                            if (b != 121) {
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
                                            case 39:
                                                OnHandleCanLanSetCmd(bydata);
                                                break;
                                            case 40:
                                                OnHandleCanAutomaticParkingCmd(bydata);
                                                break;
                                            case 41:
                                                if (FocusCan.this.mAirSupplierID == 12) {
                                                    OnHandleCanCarEngineSpeedInfoXPCmd(bydata);
                                                } else {
                                                    OnHandleCanWheelTrackCmd(bydata);
                                                }
                                                break;
                                            default:
                                                switch (b) {
                                                    case 80:
                                                        OnHandleCanSync_V3MenuInfo(bydata);
                                                        break;
                                                    case 81:
                                                        OnHandleCanSync_V3MenuItemInfo(bydata);
                                                        break;
                                                    case 82:
                                                        OnHandleCanSync_V3CurrMediaPlayTimeInfo(bydata);
                                                        break;
                                                    case 83:
                                                        OnHandleCanSync_V3CurrPhoneCallTimeInfo(bydata);
                                                        break;
                                                    default:
                                                        switch (b) {
                                                            case 101:
                                                                OnHandleCanEngineSpeedCmd(bydata);
                                                                break;
                                                            case 102:
                                                                if (FocusCan.this.mAirSupplierID == 20) {
                                                                    OnHandleCanWheelTrackDJCmd(bydata);
                                                                } else {
                                                                    OnHandleCanWheelTrackCmd(bydata);
                                                                }
                                                                break;
                                                            case 103:
                                                                OnHandleCanTurnLightCmd(bydata);
                                                                break;
                                                            case 104:
                                                                OnHandleCanEngineSpeedCmd(bydata);
                                                                break;
                                                            default:
                                                                switch (b) {
                                                                    case 112:
                                                                        OnHandleCanSyncSrtUp(bydata);
                                                                        break;
                                                                    case 113:
                                                                        OnHandleCanSyncSrtDown(bydata);
                                                                        break;
                                                                    case 114:
                                                                        OnHandleCanSyncStrShort(bydata);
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
                            OnHandleCanAutoParkingassistSysStatus(bydata);
                        }

                        public void OnHandleCanLanSetCmd(byte[] bydata) {
                            if (bydata == null) {
                                return;
                            }
                            Log.i(FocusCan.TAG, "OnHandleCanLanSetCmd: " + EventUtils.bytesToHexString(bydata));
                            FocusCan.m_stBasicInfo.byLanSet = (byte) (bydata[3] & 255);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            if (bydata == null) {
                                return;
                            }
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(FocusCan.TAG, "strCanVer: " + str);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAutomaticParkingCmd(byte[] bydata) {
                            Log.i(FocusCan.TAG, "OnHandleCanAutomaticParkingCmd: " + EventUtils.bytesToHexString(bydata));
                            FocusCan.this.mAutoMatpicParkingByte = bydata;
                            FocusCan.this.mHandler.removeMessages(FocusCan.WHAT_AUTOMATIC_PARKING);
                            FocusCan.this.mHandler.sendEmptyMessage(FocusCan.WHAT_AUTOMATIC_PARKING);
                        }

                        public void OnHandleCanVehicleControlSetCmd(byte[] bydata) {
                            FocusCan.this.mContext.sendBroadcastAsUser(new Intent(CanUtils.CAN_CAR_FUEL_INFO), UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(FocusCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 6) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 24) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 14) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 15) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 16) {
                                            if (FocusCan.this.mAirSupplierID == 1 && (FocusCan.this.mCarType == 1 || FocusCan.this.mCarType == 2)) {
                                                BaseCan.g_byKeyVal = 23;
                                            } else {
                                                BaseCan.g_byKeyVal = 3;
                                            }
                                        } else if (BaseCan.iCanCar_button == 17) {
                                            if (FocusCan.this.mAirSupplierID == 1 && (FocusCan.this.mCarType == 1 || FocusCan.this.mCarType == 2)) {
                                                BaseCan.g_byKeyVal = 22;
                                            } else {
                                                BaseCan.g_byKeyVal = 2;
                                            }
                                        } else if (BaseCan.iCanCar_button == 18) {
                                            if (FocusCan.this.mAirSupplierID == 1 && (FocusCan.this.mCarType == 1 || FocusCan.this.mCarType == 2)) {
                                                BaseCan.g_byKeyVal = 116;
                                            } else {
                                                BaseCan.g_byKeyVal = 6;
                                            }
                                        } else if (BaseCan.iCanCar_button == 29 || BaseCan.iCanCar_button == 31) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 30) {
                                            BaseCan.g_byKeyVal = 242;
                                        } else if (BaseCan.iCanCar_button == 56) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 82) {
                                            if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                try {
                                                    if (BaseCan.mApp.getEvtService().GetBTStatus() == 5) {
                                                        BaseCan.g_byKeyVal = 23;
                                                    } else {
                                                        BaseCan.g_byKeyVal = 3;
                                                    }
                                                } catch (RemoteException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        } else if (BaseCan.iCanCar_button == 83) {
                                            if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                try {
                                                    if (BaseCan.mApp.getEvtService().GetBTStatus() == 5 || BaseCan.mApp.getEvtService().GetBTStatus() == 4 || BaseCan.mApp.getEvtService().GetBTStatus() == 6) {
                                                        BaseCan.g_byKeyVal = 22;
                                                    } else {
                                                        BaseCan.g_byKeyVal = 2;
                                                    }
                                                } catch (RemoteException e2) {
                                                    e2.printStackTrace();
                                                }
                                            }
                                        } else if (BaseCan.iCanCar_button == 90) {
                                            BaseCan.g_byKeyVal = 17;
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
                                } else if (BaseCan.iCanCar_button == 7) {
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
                            Log.i(FocusCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            FocusCan.this.sendBroadcastCanKeyExtra(FocusCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            int i;
                            byte b;
                            int i2;
                            int i3;
                            byte b2;
                            Log.i(FocusCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                FocusCan.this.mCarAirState.bAirOn = true;
                            } else {
                                FocusCan.this.mCarAirState.bAirOn = false;
                                bydata[3] = 0;
                                bydata[4] = 0;
                            }
                            if ((bydata[3] & 64) > 0) {
                                FocusCan.this.mCarAirState.bAcOn = true;
                            } else {
                                FocusCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                FocusCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                FocusCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if (FocusCan.this.mAirSupplierID == 1 && (FocusCan.this.mCarType == 69 || FocusCan.this.mCarType == 70)) {
                                if ((bydata[3] & 16) > 0) {
                                    FocusCan.this.mCarAirState.bRearOn = true;
                                } else {
                                    FocusCan.this.mCarAirState.bRearOn = false;
                                }
                            } else if ((bydata[3] & 16) > 0) {
                                FocusCan.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                FocusCan.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                FocusCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                FocusCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                FocusCan.this.mCarAirState.bDualOn = true;
                            } else {
                                FocusCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                FocusCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                FocusCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            Log.i(FocusCan.TAG, "******bydata[3] *****: " + ((int) ((byte) (bydata[3] & 255))));
                            Log.i(FocusCan.TAG, "mCarAirState.bMaxFrontOn: " + FocusCan.this.mCarAirState.bMaxFrontOn);
                            if (FocusCan.this.mAirSupplierID == 1 && (FocusCan.this.mCarType == 69 || FocusCan.this.mCarType == 70)) {
                                i2 = bydata[5] & 127;
                                i3 = bydata[6] & 127;
                            } else {
                                if (FocusCan.this.bYouTai) {
                                    i = bydata[6] & 255;
                                    b = bydata[5];
                                } else {
                                    i = bydata[5] & 255;
                                    b = bydata[6];
                                }
                                int i4 = b & 255;
                                if (FocusCan.this.mAirSupplierID == 20 && FocusCan.this.mCarType == 12) {
                                    i4 = bydata[5] & 255;
                                }
                                if ((bydata[3] & 1) > 0) {
                                    FocusCan.this.mCarAirState.bRearOn = true;
                                } else {
                                    FocusCan.this.mCarAirState.bRearOn = false;
                                }
                                i2 = i;
                                i3 = i4;
                            }
                            FocusCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            setCarAirTemp(i2, i3);
                            if ((bydata[4] & 128) > 0) {
                                FocusCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                FocusCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                FocusCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                FocusCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                FocusCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                FocusCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                FocusCan.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                FocusCan.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            FocusCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if ((bydata[7] & 4) > 0) {
                                FocusCan.this.mCarAirState.bAcMax = true;
                            } else {
                                FocusCan.this.mCarAirState.bAcMax = false;
                            }
                            if (FocusCan.this.mAirSupplierID == 20 && FocusCan.this.mCarType == 12) {
                                FocusCan.this.mCarAirState.bSmallAutoHide = true;
                                FocusCan.this.mCarAirState.bDualHide = true;
                                FocusCan.this.mCarAirState.bMaxFrontOnHide = true;
                            }
                            if (FocusCan.this.mCarType == 12 && BaseCan.mApp.getmCustomerType() == 53) {
                                FocusCan.this.mCarAirState.bDualHide = true;
                            }
                            boolean z = false;
                            for (int i5 = 0; i5 < 8; i5++) {
                                if (i5 != 4 || ((bydata[4] & 16) != 0 && (bydata[4] & 16) != 1)) {
                                    if (FocusCan.mAirDataold[i5] != bydata[i5]) {
                                        z = true;
                                    }
                                    FocusCan.mAirDataold[i5] = bydata[i5];
                                }
                            }
                            if (BaseCan.bFirstRecAir) {
                                if ((FocusCan.this.mAirSupplierID != 1 || (FocusCan.this.mCarType != 69 && FocusCan.this.mCarType != 70)) && FocusCan.this.mLogoType != 216 && ((FocusCan.this.mCustomerType != 13 || (FocusCan.this.mLogoType != 208 && FocusCan.this.mLogoType != 209)) && FocusCan.this.mAirSupplierID != 20)) {
                                    z = false;
                                }
                                BaseCan.bFirstRecAir = false;
                            }
                            if (z) {
                                if ((FocusCan.this.mAirSupplierID != 1 || (FocusCan.this.mCarType != 69 && FocusCan.this.mCarType != 70)) && FocusCan.this.mLogoType != 216 && ((FocusCan.this.mCustomerType != 13 || (FocusCan.this.mLogoType != 208 && FocusCan.this.mLogoType != 209)) && FocusCan.this.mAirSupplierID != 20 && !FocusCan.this.mCarAirState.bSmallAutoOn)) {
                                    FocusCan.this.mHandler.sendEmptyMessage(4099);
                                }
                                FocusCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, FocusCan.this.mCarAirState);
                                FocusCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if (bydata.length <= 8 || FocusCan.this.mCarAirState.m_OutSideTemp == (b2 = bydata[8])) {
                                return;
                            }
                            FocusCan.this.mCarAirState.m_OutSideTemp = b2;
                            String strLoadTempText = EventUtils.LoadTempText(FocusCan.this.mContext, ((int) b2) + "°C", FocusCan.this.mbTmpUnitC);
                            Intent intent2 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent2.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", (int) b2);
                            intent2.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                            FocusCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                        }

                        public void setCarAirTemp(int iLeftTemp, int iRightTemp) {
                            String string;
                            String string2;
                            String string3 = "";
                            if (FocusCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iLeftTemp == 0) {
                                    string2 = FocusCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iLeftTemp == 127) {
                                    string2 = FocusCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string2 = iLeftTemp != 255 ? (((double) iLeftTemp) * 0.5d) + "°C" : "";
                                }
                                string = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, FocusCan.this.mbTmpUnitC);
                            } else if (iLeftTemp == 0) {
                                string = FocusCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeftTemp == 127) {
                                string = FocusCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = iLeftTemp != 255 ? (((double) iLeftTemp) * 0.5d) + "°F" : "";
                            }
                            FocusCan.this.mCarAirState.m_byLeftTemp = string;
                            if (FocusCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRightTemp == 0) {
                                    string3 = FocusCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRightTemp == 127) {
                                    string3 = FocusCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iRightTemp != 255) {
                                    string3 = (((double) iRightTemp) * 0.5d) + "°C";
                                }
                                string3 = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string3, FocusCan.this.mbTmpUnitC);
                            } else if (iRightTemp == 0) {
                                string3 = FocusCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRightTemp == 127) {
                                string3 = FocusCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (iRightTemp != 255) {
                                string3 = (((double) iRightTemp) * 0.5d) + "°F";
                            }
                            FocusCan.this.mCarAirState.m_byRighTemp = string3;
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            ArrayCopyUtil.arraycopy(bydata, 3, BaseCan.m_stBackRadarInfo, 0, 4);
                            byte[] bArr = {1, (byte) (BaseCan.m_stHeadRadarInfo[0] * 5), (byte) (BaseCan.m_stHeadRadarInfo[1] * 5), (byte) (BaseCan.m_stHeadRadarInfo[2] * 5), (byte) (BaseCan.m_stHeadRadarInfo[3] * 5), (byte) (BaseCan.m_stBackRadarInfo[0] * 5), (byte) (BaseCan.m_stBackRadarInfo[1] * 5), (byte) (BaseCan.m_stBackRadarInfo[2] * 5), (byte) (BaseCan.m_stBackRadarInfo[3] * 5)};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(FocusCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            ArrayCopyUtil.arraycopy(bydata, 3, BaseCan.m_stHeadRadarInfo, 0, 4);
                            byte[] bArr = {1, (byte) (BaseCan.m_stHeadRadarInfo[0] * 5), (byte) (BaseCan.m_stHeadRadarInfo[1] * 5), (byte) (BaseCan.m_stHeadRadarInfo[2] * 5), (byte) (BaseCan.m_stHeadRadarInfo[3] * 5), (byte) (BaseCan.m_stBackRadarInfo[0] * 5), (byte) (BaseCan.m_stBackRadarInfo[1] * 5), (byte) (BaseCan.m_stBackRadarInfo[2] * 5), (byte) (BaseCan.m_stBackRadarInfo[3] * 5)};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(FocusCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(FocusCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(FocusCan.TAG, "OnHandleCanWheelTrackCmd: " + FocusCan.this.mDataFromA6);
                            if (FocusCan.this.mAirSupplierID != 1 || (!(FocusCan.this.mCarType == 11 || FocusCan.this.mCarType == 14 || FocusCan.this.mCarType == 12) || FocusCan.this.mDataFromA6)) {
                                BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                                int i = BaseCan.m_iWheelTrackData & 32767;
                                if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                    int i2 = SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData;
                                    if (FocusCan.this.mAirSupplierID == 1 && (FocusCan.this.mCarType == 11 || FocusCan.this.mCarType == 14 || FocusCan.this.mCarType == 12)) {
                                        iBIT_ON = i2 / EventUtils.CARTYPE_MAITENG2017_MANUAL_LO;
                                    } else {
                                        iBIT_ON = i2 / 121;
                                    }
                                    if (FocusCan.this.mAirSupplierID != 1 || (FocusCan.this.mCarType != 1 && FocusCan.this.mCarType != 2 && FocusCan.this.mCarType != 69 && FocusCan.this.mCarType != 70)) {
                                        iBIT_ON = BIT_ON(iBIT_ON, 7);
                                    }
                                    Log.i(FocusCan.TAG, "==== iTrackTmp ==right=  " + iBIT_ON);
                                } else {
                                    if (FocusCan.this.mAirSupplierID == 1 && (FocusCan.this.mCarType == 11 || FocusCan.this.mCarType == 14 || FocusCan.this.mCarType == 12)) {
                                        iBIT_ON = i / EventUtils.CARTYPE_MAITENG2017_MANUAL_LO;
                                    } else {
                                        iBIT_ON = i / 121;
                                    }
                                    Log.i(FocusCan.TAG, "==== iTrackTmp left===  " + iBIT_ON);
                                    if (FocusCan.this.mAirSupplierID == 1 && (FocusCan.this.mCarType == 1 || FocusCan.this.mCarType == 2 || FocusCan.this.mCarType == 69 || FocusCan.this.mCarType == 70)) {
                                        iBIT_ON = BIT_ON(iBIT_ON, 7);
                                    }
                                }
                                try {
                                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null || !BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                        return;
                                    }
                                    sendBroadcastCanDataExtra(FocusCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                } catch (RemoteException e) {
                                    e.printStackTrace();
                                }
                            }
                        }

                        public void OnHandleCanWheelTrackXPCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(FocusCan.TAG, "OnHandleCanWheelTrackXPCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 32767;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BIT_ON((SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / 526, 7);
                                Log.i(FocusCan.TAG, "==== iTrackTmp ==right=  " + iBIT_ON);
                            } else {
                                iBIT_ON = i / 526;
                                Log.i(FocusCan.TAG, "==== iTrackTmp left===  " + iBIT_ON);
                            }
                            try {
                                if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null || !BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    return;
                                }
                                sendBroadcastCanDataExtra(FocusCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanWheelTrackDJCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(FocusCan.TAG, "OnHandleCanWheelTrackDJCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData;
                            if (BaseCan.m_iWheelTrackData > 48767) {
                                iBIT_ON = BIT_ON((BaseCan.m_iWheelTrackData - 48767) / 126, 7);
                                Log.i(FocusCan.TAG, "==== iTrackTmp ==right=  " + iBIT_ON);
                            } else {
                                iBIT_ON = (48767 - i) / 126;
                                Log.i(FocusCan.TAG, "==== iTrackTmp left===  " + iBIT_ON);
                            }
                            try {
                                if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null || !BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    return;
                                }
                                sendBroadcastCanDataExtra(FocusCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            Log.i(FocusCan.TAG, "OnHandleCanTpmsInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 14) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                FocusCan.m_stBasicInfo2.m_bHaveTPMS = 1;
                            } else {
                                FocusCan.m_stBasicInfo2.m_bHaveTPMS = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                FocusCan.m_stBasicInfo2.m_bTPMSShowStyle = 1;
                            } else {
                                FocusCan.m_stBasicInfo2.m_bTPMSShowStyle = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                FocusCan.m_stBasicInfo2.m_bSpareHaveTPMS = 1;
                            } else {
                                FocusCan.m_stBasicInfo2.m_bSpareHaveTPMS = 0;
                            }
                            FocusCan.m_stBasicInfo2.m_byTPMSUnit = 3 & bydata[3];
                            FocusCan.m_stBasicInfo2.m_byFLTmpsData = (bydata[4] & 255) + ((bydata[9] & 255) * 256);
                            FocusCan.m_stBasicInfo2.m_byFRTmpsData = (bydata[5] & 255) + ((bydata[10] & 255) * 256);
                            FocusCan.m_stBasicInfo2.m_byRLTmpsData = (bydata[6] & 255) + ((bydata[11] & 255) * 256);
                            FocusCan.m_stBasicInfo2.m_byRRTmpsData = (bydata[7] & 255) + ((bydata[12] & 255) * 256);
                            FocusCan.m_stBasicInfo2.m_bySpareTmpsData = (bydata[8] & 255) + ((bydata[13] & 255) * 256);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void sendBroadcastCanDataExtra(Context context, String action, String extra, int iExtraData) {
                            if (context == null) {
                                return;
                            }
                            Intent intent = new Intent(action);
                            intent.putExtra(extra, iExtraData);
                            context.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] lpCmdData) {
                            BaseCan.mbyDoorData = (byte) (lpCmdData[3] & 252);
                            Log.i(FocusCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            Log.i(FocusCan.TAG, "OnHandleCanBasicStatusCmd: " + FocusCan.this.bYouTai);
                            if ((lpCmdData[3] & 128) > 0) {
                                FocusCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                FocusCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((lpCmdData[3] & 64) > 0) {
                                FocusCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                FocusCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((lpCmdData[3] & 32) > 0) {
                                FocusCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                FocusCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((lpCmdData[3] & 16) > 0) {
                                FocusCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                FocusCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((lpCmdData[3] & 8) > 0) {
                                FocusCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                FocusCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((lpCmdData[3] & 4) > 0) {
                                FocusCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                FocusCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (FocusCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (FocusCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (FocusCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (FocusCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (FocusCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (FocusCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                            }
                            if ((lpCmdData[4] & 1) > 0) {
                                FocusCan.m_stBasicInfo.bDaoDang = true;
                            } else {
                                FocusCan.m_stBasicInfo.bDaoDang = false;
                            }
                            if ((lpCmdData[4] & 2) > 0) {
                                FocusCan.m_stBasicInfo.bCarKeyOn = true;
                            } else {
                                FocusCan.m_stBasicInfo.bCarKeyOn = false;
                            }
                            if ((lpCmdData[4] & 4) > 0) {
                                FocusCan.m_stBasicInfo.bLightInfoOn = true;
                            } else {
                                FocusCan.m_stBasicInfo.bLightInfoOn = false;
                            }
                            if ((lpCmdData[4] & 8) > 0) {
                                FocusCan.m_stBasicInfo.bHandbrakeOn = true;
                            } else {
                                FocusCan.m_stBasicInfo.bHandbrakeOn = false;
                            }
                            if ((lpCmdData[4] & 32) > 0) {
                                FocusCan.m_stBasicInfo.bPassengerairbagOn = true;
                            } else {
                                FocusCan.m_stBasicInfo.bPassengerairbagOn = false;
                            }
                            if ((lpCmdData[4] & 64) > 0) {
                                FocusCan.m_stBasicInfo.bKeyVolOFF = true;
                            } else {
                                FocusCan.m_stBasicInfo.bKeyVolOFF = false;
                            }
                            if ((lpCmdData[4] & 128) > 0) {
                                FocusCan.m_stBasicInfo.bKeyMuteOn = true;
                            } else {
                                FocusCan.m_stBasicInfo.bKeyMuteOn = false;
                            }
                            if (lpCmdData.length > 6) {
                                if ((lpCmdData[5] & 1) > 0) {
                                    FocusCan.m_stBasicInfo.bTractionControlSystemOn = true;
                                } else {
                                    FocusCan.m_stBasicInfo.bTractionControlSystemOn = false;
                                }
                                if ((lpCmdData[5] & 2) > 0) {
                                    FocusCan.m_stBasicInfo.bTurnlightsFlashThreeOn = true;
                                } else {
                                    FocusCan.m_stBasicInfo.bTurnlightsFlashThreeOn = false;
                                }
                                if ((lpCmdData[5] & 4) > 0) {
                                    FocusCan.m_stBasicInfo.bMessageBeepOn = true;
                                } else {
                                    FocusCan.m_stBasicInfo.bMessageBeepOn = false;
                                }
                                if ((lpCmdData[5] & 8) > 0) {
                                    FocusCan.m_stBasicInfo.bWarningBeepOn = true;
                                } else {
                                    FocusCan.m_stBasicInfo.bWarningBeepOn = false;
                                }
                                FocusCan.m_stBasicInfo.byCurrentsoundmode = (byte) ((lpCmdData[5] & 112) >> 4);
                                if ((lpCmdData[5] & 128) > 0) {
                                    FocusCan.m_stBasicInfo.byMileageUnit = (byte) 1;
                                } else {
                                    FocusCan.m_stBasicInfo.byMileageUnit = (byte) 0;
                                }
                                FocusCan.m_stBasicInfo.bySaveModeofTravelplan = (byte) (lpCmdData[6] & 7);
                                FocusCan.m_stBasicInfo.bySaveModeofCarSpeep = (byte) ((lpCmdData[6] & 56) >> 3);
                                if ((lpCmdData[6] & 128) > 0) {
                                    FocusCan.m_stBasicInfo.bLightAutoAjust = true;
                                } else {
                                    FocusCan.m_stBasicInfo.bLightAutoAjust = false;
                                }
                                FocusCan.m_stBasicInfo.byPercentofEngineNotHot = (byte) (lpCmdData[7] & 127);
                                if ((lpCmdData[7] & 128) > 0) {
                                    FocusCan.m_stBasicInfo.bShowEngineNotHot = true;
                                } else {
                                    FocusCan.m_stBasicInfo.bShowEngineNotHot = false;
                                }
                            }
                            if (lpCmdData.length > 8 && FocusCan.this.mAirSupplierID == 12 && FocusCan.this.mCarYear == 1 && FocusCan.this.mCarType == 11) {
                                if ((lpCmdData[8] & 8) > 0) {
                                    FocusCan.m_stBasicInfo.bAMbientLight = true;
                                } else {
                                    FocusCan.m_stBasicInfo.bAMbientLight = false;
                                }
                            }
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                            FocusCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            byte b = bydata[3];
                            if (FocusCan.mbyTurnRightData != bydata[3]) {
                                FocusCan.mbyTurnRightData = bydata[3];
                                if (FocusCan.this.mAirSupplierID == 1 && (FocusCan.this.mCarType == 70 || FocusCan.this.mCarType == 69)) {
                                    if (bydata[3] == 2) {
                                        bydata[3] = -128;
                                    } else {
                                        bydata[3] = 0;
                                    }
                                }
                                Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                                FocusCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanCarSpeedInfoXPCmd(byte[] bydata) {
                            Log.i(FocusCan.TAG, "OnHandleCanCarSpeedInfoXPCmd: " + EventUtils.bytesToHexString(bydata));
                            FocusCan.this.iCarSpeed = ((bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) / 100;
                            if (FocusCan.this.iSpeedUnit == 1) {
                                FocusCan.this.iCarSpeed = (int) (((double) FocusCan.this.iCarSpeed) / 0.62d);
                            }
                            byte[] bArr = {(byte) FocusCan.this.iCarSpeed, FocusCan.this.byEngineSpeedH, FocusCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            FocusCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedInfoXPCmd(byte[] bydata) {
                            Log.i(FocusCan.TAG, "OnHandleCanCarEngineSpeedInfoXPCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null) {
                                return;
                            }
                            byte b = bydata[3];
                            if (bydata[3] != 2 || bydata.length < 11) {
                                return;
                            }
                            FocusCan.this.iSpeedUnit = bydata[4] & 1;
                            FocusCan.this.iCarSpeed = (((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255)) / 100;
                            FocusCan.this.byEngineSpeedH = (byte) (bydata[8] & 255);
                            FocusCan.this.byEngineSpeedL = (byte) (bydata[7] & 255);
                            if (FocusCan.this.iSpeedUnit == 1) {
                                FocusCan.this.iCarSpeed = (int) (((double) FocusCan.this.iCarSpeed) / 0.62d);
                            }
                            byte[] bArr = {(byte) FocusCan.this.iCarSpeed, FocusCan.this.byEngineSpeedH, FocusCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            FocusCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            if (FocusCan.this.mAirSupplierID == 12) {
                                return;
                            }
                            FocusCan.this.iCarSpeed = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            byte[] bArr = {(byte) FocusCan.this.iCarSpeed, FocusCan.this.byEngineSpeedH, FocusCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            FocusCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            if (FocusCan.this.mAirSupplierID == 12) {
                                return;
                            }
                            byte b = bydata[4];
                            byte b2 = bydata[3];
                            FocusCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            FocusCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) FocusCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            FocusCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanSync_V3MenuInfo(byte[] lpCmdData) {
                            FocusCan.m_stSyncV3MenuInfo.byCurrMenuType = lpCmdData[3] & 255;
                            FocusCan.m_stSyncV3MenuInfo.byCurrItemIdxofMenu = lpCmdData[4] & 255;
                            FocusCan.m_stSyncV3MenuInfo.byPercentofMenuItem = lpCmdData[5] & 255;
                            FocusCan.m_stSyncV3MenuInfo.byCurrDialogType = lpCmdData[6] & 255;
                            FocusCan.m_stSyncV3MenuInfo.byCurrItemIdxofDialog = lpCmdData[7] & 255;
                            FocusCan.m_stSyncV3MenuInfo.byCurrBigIconIdxofMenu = lpCmdData[8] & 255;
                            FocusCan.m_stSyncV3MenuInfo.byMenuBarPercent = lpCmdData[9] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSync_V3MenuItemInfo(byte[] lpCmdData) {
                            FocusCan.m_stSyncV3MenuItemInfo.byLineNum = lpCmdData[3] & 255;
                            FocusCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx = lpCmdData[5] & 255;
                            FocusCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx = lpCmdData[6] & 255;
                            int i = lpCmdData[2] - 4;
                            byte[] bArr = new byte[i];
                            ArrayCopyUtil.arraycopy(lpCmdData, 7, bArr, 0, i);
                            Log.i(FocusCan.TAG, "m_stSyncV3MenuItemInfo.byLineNum = " + FocusCan.m_stSyncV3MenuItemInfo.byLineNum);
                            Log.i(FocusCan.TAG, "m_stSyncV3MenuItemInfo.byCurrLineATT = " + (lpCmdData[4] & 255));
                            if (FocusCan.m_stSyncV3MenuItemInfo.byLineNum >= 1 && FocusCan.m_stSyncV3MenuItemInfo.byLineNum <= 5) {
                                if (FocusCan.m_stSyncV3MenuItemInfo.byLineNum == 1) {
                                    FocusCan.m_stSyncV3MenuItemInfo.wcMenuInfo[0] = "";
                                    FocusCan.m_stSyncV3MenuItemInfo.wcMenuInfo[1] = "";
                                    FocusCan.m_stSyncV3MenuItemInfo.wcMenuInfo[2] = "";
                                    FocusCan.m_stSyncV3MenuItemInfo.wcMenuInfo[3] = "";
                                    FocusCan.m_stSyncV3MenuItemInfo.wcMenuInfo[4] = "";
                                }
                                FocusCan.m_stSyncV3MenuItemInfo.byCurrLineATT0[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 1] = lpCmdData[4] & 255;
                                FocusCan.m_stSyncV3MenuItemInfo.m_byLeftIconType0[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 1] = (byte) (FocusCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx & 255);
                                Log.i(FocusCan.TAG, "m_stSyncV3MenuItemInfo.m_byLeftIconType0[1] = " + (FocusCan.m_stSyncV3MenuItemInfo.m_byLeftIconType0[1] & 255));
                                FocusCan.m_stSyncV3MenuItemInfo.m_byRightIconType0[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 1] = (byte) (FocusCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx & 255);
                                try {
                                    FocusCan.m_stSyncV3MenuItemInfo.wcMenuInfo[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 1] = new String(bArr, 0, i, "unicode");
                                    Log.i(FocusCan.TAG, "m_stSyncV3MenuItemInfo.wcMenuInfo: " + FocusCan.m_stSyncV3MenuItemInfo.wcMenuInfo[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 1]);
                                } catch (UnsupportedEncodingException e) {
                                    e.printStackTrace();
                                }
                            } else if (FocusCan.m_stSyncV3MenuItemInfo.byLineNum >= 6 && FocusCan.m_stSyncV3MenuItemInfo.byLineNum <= 10) {
                                if (FocusCan.m_stSyncV3MenuItemInfo.byLineNum == 6) {
                                    FocusCan.m_stSyncV3MenuItemInfo.wcDialogInfo[0] = "";
                                    FocusCan.m_stSyncV3MenuItemInfo.wcDialogInfo[1] = "";
                                    FocusCan.m_stSyncV3MenuItemInfo.wcDialogInfo[2] = "";
                                    FocusCan.m_stSyncV3MenuItemInfo.wcDialogInfo[3] = "";
                                    FocusCan.m_stSyncV3MenuItemInfo.wcDialogInfo[4] = "";
                                }
                                FocusCan.m_stSyncV3MenuItemInfo.byCurrLineATT1[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 6] = lpCmdData[4] & 255;
                                FocusCan.m_stSyncV3MenuItemInfo.m_byLeftIconType1[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 6] = (byte) (FocusCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx & 255);
                                FocusCan.m_stSyncV3MenuItemInfo.m_byRightIconType1[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 6] = (byte) (FocusCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx & 255);
                                try {
                                    FocusCan.m_stSyncV3MenuItemInfo.wcDialogInfo[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 6] = new String(bArr, 0, i, "unicode");
                                    Log.i(FocusCan.TAG, "m_stSyncV3MenuItemInfo.wcDialogInfo: " + FocusCan.m_stSyncV3MenuItemInfo.wcDialogInfo[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 6]);
                                } catch (UnsupportedEncodingException e2) {
                                    e2.printStackTrace();
                                }
                            } else if (FocusCan.m_stSyncV3MenuItemInfo.byLineNum >= 11 && FocusCan.m_stSyncV3MenuItemInfo.byLineNum <= 14) {
                                if (FocusCan.m_stSyncV3MenuItemInfo.byLineNum == 11) {
                                    FocusCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[0] = "";
                                    FocusCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[1] = "";
                                    FocusCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[2] = "";
                                    FocusCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[3] = "";
                                    FocusCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[4] = "";
                                }
                                FocusCan.m_stSyncV3MenuItemInfo.byCurrLineATT2[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 11] = lpCmdData[4] & 255;
                                FocusCan.m_stSyncV3MenuItemInfo.m_byLeftIconType2[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 11] = (byte) (FocusCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx & 255);
                                FocusCan.m_stSyncV3MenuItemInfo.m_byRightIconType2[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 11] = (byte) (FocusCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx & 255);
                                try {
                                    FocusCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 11] = new String(bArr, 0, i, "unicode");
                                    Log.i(FocusCan.TAG, "m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo: " + FocusCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 11]);
                                } catch (UnsupportedEncodingException e3) {
                                    e3.printStackTrace();
                                }
                            } else if (FocusCan.m_stSyncV3MenuItemInfo.byLineNum >= 15 && FocusCan.m_stSyncV3MenuItemInfo.byLineNum <= 18) {
                                if (FocusCan.m_stSyncV3MenuItemInfo.byLineNum == 15) {
                                    FocusCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[0] = "";
                                    FocusCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[1] = "";
                                    FocusCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[2] = "";
                                    FocusCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[3] = "";
                                    FocusCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[4] = "";
                                }
                                FocusCan.m_stSyncV3MenuItemInfo.byCurrLineATT3[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 15] = lpCmdData[4] & 255;
                                FocusCan.m_stSyncV3MenuItemInfo.m_byLeftIconType3[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 15] = (byte) (FocusCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx & 255);
                                FocusCan.m_stSyncV3MenuItemInfo.m_byRightIconType3[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 15] = (byte) (FocusCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx & 255);
                                try {
                                    FocusCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 15] = new String(bArr, 0, i, "unicode");
                                    Log.i(FocusCan.TAG, "m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo: " + FocusCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[FocusCan.m_stSyncV3MenuItemInfo.byLineNum - 15]);
                                } catch (UnsupportedEncodingException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSync_V3CurrMediaPlayTimeInfo(byte[] lpCmdData) {
                            FocusCan.m_stSyncInfo.bInCallTime = false;
                            FocusCan.m_stSyncV3MediaPlayTimeInfo.byCurrHour = lpCmdData[3] & 255;
                            FocusCan.m_stSyncV3MediaPlayTimeInfo.byMin = lpCmdData[4] & 255;
                            FocusCan.m_stSyncV3MediaPlayTimeInfo.bySec = lpCmdData[5] & 255;
                            FocusCan.m_stSyncInfo.bDeviceInPlaying = true;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            if (FocusCan.this.mHandler != null) {
                                FocusCan.this.mHandler.removeMessages(FocusCan.WHAT_CHECK_CALL_PLAY_EVT);
                                FocusCan.this.mHandler.sendEmptyMessageDelayed(FocusCan.WHAT_CHECK_CALL_PLAY_EVT, 2000L);
                            }
                        }

                        public void OnHandleCanSync_V3CurrPhoneCallTimeInfo(byte[] lpCmdData) {
                            FocusCan.m_stSyncInfo.bInCallTime = true;
                            FocusCan.m_stSyncV3PhoneCallInfo.byMin = lpCmdData[4] & 255;
                            FocusCan.m_stSyncV3PhoneCallInfo.bySec = lpCmdData[5] & 255;
                            FocusCan.m_stSyncInfo.bDeviceInPlaying = true;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            if (FocusCan.this.mHandler != null) {
                                FocusCan.this.mHandler.removeMessages(FocusCan.WHAT_CHECK_CALL_PLAY_EVT);
                                FocusCan.this.mHandler.sendEmptyMessageDelayed(FocusCan.WHAT_CHECK_CALL_PLAY_EVT, 2000L);
                            }
                        }

                        public void OnHandleCanSyncSrtUp(byte[] lpCmdData) {
                            Log.i(FocusCan.TAG, "OnHandleCanSyncSrtUp: " + EventUtils.bytesToHexString(lpCmdData));
                            try {
                                FocusCan.m_stSyncInfo.wcSyncSrtUpStr = new String(lpCmdData, 3, lpCmdData[2], "GB2312");
                                Log.i(FocusCan.TAG, "m_stSyncInfo.wcSyncSrtUpStr: " + FocusCan.m_stSyncInfo.wcSyncSrtUpStr);
                            } catch (UnsupportedEncodingException e) {
                                e.printStackTrace();
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSyncSrtDown(byte[] lpCmdData) {
                            try {
                                FocusCan.m_stSyncInfo.wcSyncSrtDownStr = new String(lpCmdData, 3, lpCmdData[2], "GB2312");
                                Log.i(FocusCan.TAG, "m_stSyncInfo.wcSyncSrtDownStr: " + FocusCan.m_stSyncInfo.wcSyncSrtDownStr);
                            } catch (UnsupportedEncodingException e) {
                                e.printStackTrace();
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSyncStrShort(byte[] lpCmdData) {
                            try {
                                FocusCan.m_stSyncInfo.wcSyncSrtShortStr = new String(lpCmdData, 3, lpCmdData[2], "GB2312");
                                Log.i(FocusCan.TAG, "m_stSyncInfo.wcSyncSrtShortStr: " + FocusCan.m_stSyncInfo.wcSyncSrtShortStr);
                            } catch (UnsupportedEncodingException e) {
                                e.printStackTrace();
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSyncStatus(byte[] lpCmdData) {
                            if ((lpCmdData[4] & 1) > 0) {
                                FocusCan.m_stSyncInfo.bSyncModuleExist = true;
                            } else {
                                FocusCan.m_stSyncInfo.bSyncModuleExist = false;
                            }
                            if ((lpCmdData[4] & 2) > 0) {
                                FocusCan.m_stSyncInfo.bBTConneted = true;
                            } else {
                                FocusCan.m_stSyncInfo.bBTConneted = false;
                            }
                            if ((lpCmdData[4] & 8) > 0) {
                                FocusCan.m_stSyncInfo.bShowShortMessage = true;
                            } else {
                                FocusCan.m_stSyncInfo.bShowShortMessage = false;
                            }
                            if ((lpCmdData[4] & 16) > 0) {
                                FocusCan.m_stSyncInfo.bSyncVoiceWorking = true;
                            } else {
                                FocusCan.m_stSyncInfo.bSyncVoiceWorking = false;
                            }
                            if ((lpCmdData[4] & 32) > 0) {
                                FocusCan.m_stSyncInfo.bBTCalling = true;
                            } else {
                                FocusCan.m_stSyncInfo.bBTCalling = false;
                            }
                            if ((lpCmdData[4] & 64) > 0) {
                                FocusCan.m_stSyncInfo.bSyncMediaCanUse = true;
                            } else {
                                FocusCan.m_stSyncInfo.bSyncMediaCanUse = false;
                            }
                            FocusCan.m_stSyncInfo.byPhoneSignalLevel = lpCmdData[5] & 15;
                            FocusCan.m_stSyncInfo.byPhoneBatteryLevel = (lpCmdData[5] & 240) >> 4;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanAutoParkingassistSysStatus(byte[] lpCmdData) {
                            FocusCan.this.SendReadyCmd();
                            if (lpCmdData[3] == 1 || lpCmdData[3] == 2 || lpCmdData[3] == 3 || lpCmdData[3] == 4) {
                                EventUtils.startCanbusActivityPage(FocusCan.this.mContext, "FOCUS_SYNC");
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

    @Override // com.szchoiceway.canbus.Base.BaseCan
    public void SendAck() {
        byte[] bArr = {-1};
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = {13, 8, 0};
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 1);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {-119, 2, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[2] = (byte) calendar.get(11);
        bArr[3] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendSysRTCTimerToCan ******");
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public static stFocusSetInfo GetstFocusSetInfo() {
        return m_stCarSetStatus;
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

    public static stBasicInfo GetstBasicInfoInfo() {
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
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnHuafen, this.mCarAirState.bHuaFenOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
    }
}
