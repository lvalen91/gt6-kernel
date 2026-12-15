package com.szchoiceway.canbus.Haval;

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
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class H2Service extends BaseCan {
    public static final byte CAM_RADAR_INFO_CMD = 3;
    public static final byte CAN_AIR_INFO_CMD = 40;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 30;
    public static final byte CAN_BACK_RADAR_INFO_CMD_wc = 65;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_BASIC_INFO_CMD_wc = 17;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 22;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 29;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_LIGHT_SETUP_INFO_CMD_wc = 103;
    public static final byte CAN_RADAR_INFO_rzc = 38;
    public static final byte CAN_RIGHT_CAMERA_CMD_wc = -24;
    public static final byte CAN_SEAT_HOT_CMD = 53;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 82;
    public static final byte CAN_VEHICLE_DETAIL_STATUS_CMD_wc = 18;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 80;
    public static final byte CAN_VEHICLE_PANEL_KEY_CMD_wc = 33;
    public static final byte CAN_VEHICLE_ROTARY_KNOB_CMD_wc = 34;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_VERSION_CMD_rzc = 127;
    public static final byte CAN_VERSION_CMD_wc = -16;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    protected static final String TAG = "H2Service";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    public int[] iRadarArray;
    private BnrCamryClickEvent mBnrCamryEvt;
    private Handler mHandler;
    private boolean mIsXFYCanBox;
    protected SysInforModule mModel;
    private VWClickEvent mVWClickEvt;
    int oldVol;
    private boolean rightV;
    public static com.szchoiceway.canbus.FengTian.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FengTian.stBasicInfo();
    private static byte[] mAirDataold = new byte[9];
    private static boolean mVWAirkeyState = true;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public H2Service(Context context) {
        super(context);
        this.oldVol = 0;
        this.rightV = false;
        this.mVWClickEvt = new VWClickEvent();
        this.mModel = new SysInforModule();
        this.iRadarArray = new int[5];
        this.mBnrCamryEvt = new BnrCamryClickEvent();
        this.mIsXFYCanBox = false;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Haval.H2Service.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    if (messageObtainMessage.arg2 == 1) {
                        H2Service.this.sendBuickCarKey(msg.arg1, (byte) 2);
                    } else {
                        H2Service.this.sendBuickAirkey(msg.arg1, (byte) 2);
                    }
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                    return;
                }
                if (i == 4096) {
                    if (H2Service.this.mAirSupplierID == 1) {
                        H2Service.this.OnRefreshCanAirInfo();
                        return;
                    }
                    byte[] bArr = (byte[]) msg.obj;
                    if (bArr != null) {
                        H2Service.this.refreshCamryAirInfor(bArr);
                        H2Service.this.OnRefreshCanAirInfo();
                        return;
                    } else {
                        H2Service.this.OnRefreshCanAirInfo();
                        return;
                    }
                }
                if (i == 4099) {
                    H2Service.this.showCarAirWnd();
                    return;
                }
                if (i == 4101) {
                    View view = H2Service.this.mCarAirView;
                    return;
                }
                if (i != H2Service.WHAT_HIDE_AIR_WND) {
                    switch (i) {
                        case 4146:
                            if (!H2Service.this.mIsXFYCanBox) {
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                H2Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                if (H2Service.this.mAirSupplierID != 10) {
                                    H2Service.this.sendQToCan((byte) 36, (byte) 0);
                                    H2Service.this.sendQToCan((byte) 48, (byte) 0);
                                    H2Service.this.sendQToCan((byte) 85, (byte) 0);
                                }
                                H2Service.this.mHandler.removeMessages(4146);
                            }
                            break;
                        case H2Service.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            try {
                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    H2Service.this.sendQToCan((byte) 41, (byte) 0);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            if (H2Service.this.mCustomerType != 2 && H2Service.this.mAirSupplierID != 10) {
                                H2Service.this.mHandler.removeMessages(H2Service.WHAT_SEND_CAN_SYS_TIME_EVT);
                                H2Service.this.mHandler.sendEmptyMessageDelayed(H2Service.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                            }
                            if (H2Service.this.bFirstPowerOn) {
                                H2Service.this.bFirstPowerOn = false;
                                if (H2Service.this.mAirSupplierID != 10) {
                                    byte[] bArr2 = {-30, 1, 0};
                                    if (H2Service.this.mCarYear == 2) {
                                        bArr2[2] = 1;
                                    }
                                    H2Service.this.SendCmdLstToCanbus(bArr2);
                                    H2Service.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                                    H2Service.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                                    H2Service.this.sendQToCan((byte) 48, (byte) 0);
                                    H2Service.this.sendQToCan((byte) 82, (byte) 0);
                                    H2Service.this.sendQToCan((byte) 36, (byte) 0);
                                    H2Service.this.sendQToCan((byte) 85, (byte) 0);
                                }
                            }
                            break;
                        case H2Service.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                            H2Service.this.mHandler.removeMessages(H2Service.WHAT_SEND_ARM_SYS_TIME_EVT);
                            if (H2Service.this.mCustomerType != 1 && H2Service.this.mCustomerType != 13 && H2Service.this.mAirSupplierID != 10) {
                                H2Service.this.mHandler.sendEmptyMessageDelayed(H2Service.WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
                            } else {
                                if (H2Service.this.mAirSupplierID == 10) {
                                    H2Service.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 3, 1, 1, 0});
                                }
                                H2Service.this.mHandler.sendEmptyMessageDelayed(H2Service.WHAT_SEND_ARM_SYS_TIME_EVT, 60000L);
                            }
                            H2Service.this.sendVWAirKey(7);
                            H2Service.this.sendSysRTCTimerToRWRX5Can();
                            break;
                    }
                    return;
                }
                Log.i(H2Service.TAG, "Hide Air Wnd");
            }
        };
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 30;
        iArr[2] = 60;
        iArr[3] = 90;
        iArr[4] = 110;
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        if (this.mAirSupplierID != 10) {
            this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        }
        if (this.mAirSupplierID == 5) {
            this.mIsXFYCanBox = true;
        } else {
            this.mIsXFYCanBox = false;
        }
        Log.i(TAG, "***H2Service****");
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
        if (this.mCarType == 312 && this.mAirSupplierID == 10) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_ec7);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_h2_with_seathot);
        }
        initView();
    }

    private void initView() {
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnExitRearAir, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnRearAir, R.id.btnSportMode, R.id.btnNormalMode, R.id.btnECO, R.id.btnRearLock};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 22; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                if (this.mAirSupplierID == 1) {
                    viewFindViewById.setOnClickListener(this.mBnrCamryEvt);
                } else {
                    viewFindViewById.setOnClickListener(this.mVWClickEvt);
                }
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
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
                if (H2Service.this.mBtnDelLongClick != null) {
                    H2Service.this.mBtnDelLongClick.exitThread();
                    H2Service.this.mBtnDelLongClick = null;
                }
                H2Service.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                H2Service.this.mBtnDelLongClick.setView(v, this, this);
                H2Service.this.mBtnDelLongClick.start();
                H2Service.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (H2Service.this.mBtnDelLongClick != null) {
                return H2Service.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(H2Service.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    H2Service.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    H2Service.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    H2Service.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    H2Service.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    H2Service.this.sendVWAirKey(8);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    if (H2Service.this.mCarType == 44) {
                        H2Service.this.sendVWAirKey(17);
                    } else {
                        H2Service.this.sendVWAirKey(17);
                    }
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    if (H2Service.this.mCustomerType == 1 || H2Service.this.mCustomerType == 13) {
                        H2Service.this.sendVWAirKey(3);
                    } else {
                        H2Service.this.sendVWAirKey(38);
                    }
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    H2Service.this.sendVWAirKey(20);
                    H2Service.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    if (H2Service.this.mCarType == 44) {
                        H2Service.this.sendVWAirKey(17);
                    } else {
                        H2Service.this.sendVWAirKey(36);
                    }
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    if (H2Service.this.mCarType == 44) {
                        H2Service.this.sendVWAirKey(17);
                    } else {
                        H2Service.this.sendVWAirKey(17);
                    }
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    H2Service.this.sendVWAirKey(21);
                    H2Service.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    H2Service.this.sendVWAirKey(15);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    H2Service.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    H2Service.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    H2Service.this.sendVWAirKey(13);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    H2Service.this.sendVWAirKey(17);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    H2Service.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    H2Service.this.sendVWAirKey(4);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (H2Service.this.mCarType == 312) {
                        H2Service.this.sendVWAirKey(9);
                    } else {
                        H2Service.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (H2Service.this.mCarType == 312) {
                        H2Service.this.sendVWAirKey(10);
                    } else {
                        H2Service.this.sendVWAirKey(12);
                    }
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    H2Service.this.sendVWAirKey(14);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    H2Service.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    H2Service.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    H2Service.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    H2Service.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (H2Service.this.mCarType == 312) {
                        H2Service.this.sendVWAirKey(9);
                    } else {
                        H2Service.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (H2Service.this.mCarType == 312) {
                        H2Service.this.sendVWAirKey(10);
                    } else {
                        H2Service.this.sendVWAirKey(12);
                    }
                    break;
            }
            return false;
        }
    }

    class BnrCamryClickEvent implements View.OnClickListener, View.OnTouchListener {
        BnrCamryClickEvent() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:14:0x0020  */
        /* JADX WARN: Code duplicated, block: B:19:0x0030  */
        /* JADX WARN: Code duplicated, block: B:21:0x003b  */
        /* JADX WARN: Code duplicated, block: B:22:0x005c  */
        /* JADX WARN: Code duplicated, block: B:24:0x0062  */
        /* JADX WARN: Code duplicated, block: B:26:0x006d  */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            int i;
            int i2 = 3;
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    i2 = 10;
                    if (event.getAction() == 0) {
                        H2Service.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            H2Service.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage = H2Service.this.mHandler.obtainMessage();
                            messageObtainMessage.what = 508;
                            messageObtainMessage.arg1 = i2;
                            messageObtainMessage.arg2 = 2;
                            H2Service.this.mHandler.sendMessageDelayed(messageObtainMessage, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        H2Service.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            H2Service.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    i2 = 9;
                    if (event.getAction() == 0) {
                        H2Service.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            H2Service.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage2 = H2Service.this.mHandler.obtainMessage();
                            messageObtainMessage2.what = 508;
                            messageObtainMessage2.arg1 = i2;
                            messageObtainMessage2.arg2 = 2;
                            H2Service.this.mHandler.sendMessageDelayed(messageObtainMessage2, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        H2Service.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            H2Service.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (event.getAction() == 0) {
                        H2Service.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            H2Service.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage3 = H2Service.this.mHandler.obtainMessage();
                            messageObtainMessage3.what = 508;
                            messageObtainMessage3.arg1 = i2;
                            messageObtainMessage3.arg2 = 2;
                            H2Service.this.mHandler.sendMessageDelayed(messageObtainMessage3, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        H2Service.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            H2Service.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    i2 = 2;
                    if (event.getAction() == 0) {
                        H2Service.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            H2Service.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage4 = H2Service.this.mHandler.obtainMessage();
                            messageObtainMessage4.what = 508;
                            messageObtainMessage4.arg1 = i2;
                            messageObtainMessage4.arg2 = 2;
                            H2Service.this.mHandler.sendMessageDelayed(messageObtainMessage4, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        H2Service.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            H2Service.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (H2Service.this.mCarType != 17) {
                        i = 5;
                        i2 = i;
                    }
                    if (event.getAction() == 0) {
                        H2Service.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            H2Service.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage5 = H2Service.this.mHandler.obtainMessage();
                            messageObtainMessage5.what = 508;
                            messageObtainMessage5.arg1 = i2;
                            messageObtainMessage5.arg2 = 2;
                            H2Service.this.mHandler.sendMessageDelayed(messageObtainMessage5, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        H2Service.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            H2Service.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (H2Service.this.mCarType == 17) {
                        i2 = 2;
                    } else {
                        i = 4;
                        i2 = i;
                    }
                    if (event.getAction() == 0) {
                        H2Service.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            H2Service.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage6 = H2Service.this.mHandler.obtainMessage();
                            messageObtainMessage6.what = 508;
                            messageObtainMessage6.arg1 = i2;
                            messageObtainMessage6.arg2 = 2;
                            H2Service.this.mHandler.sendMessageDelayed(messageObtainMessage6, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        H2Service.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            H2Service.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    H2Service.this.sendBuickAirkey(23, (byte) 1);
                    H2Service.this.sendBuickAirkey(23, (byte) 0);
                    break;
                case R.id.btnAQS /* -1609955061 */:
                    H2Service.this.sendBuickAirkey(27, (byte) 1);
                    H2Service.this.sendBuickAirkey(27, (byte) 0);
                    break;
                case R.id.btnAQSInout /* -1609955060 */:
                    H2Service.this.sendBuickAirkey(25, (byte) 1);
                    H2Service.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    H2Service.this.sendBuickAirkey(21, (byte) 1);
                    H2Service.this.sendBuickAirkey(21, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    H2Service.this.sendBuickAirkey(25, (byte) 1);
                    H2Service.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    H2Service.this.sendBuickAirkey(33, (byte) 1);
                    H2Service.this.sendBuickAirkey(33, (byte) 0);
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    H2Service.this.sendBuickAirkey(32, (byte) 1);
                    H2Service.this.sendBuickAirkey(32, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    H2Service.this.sendBuickAirkey(16, (byte) 1);
                    H2Service.this.sendBuickAirkey(16, (byte) 0);
                    break;
                case R.id.btnECO /* -1609954841 */:
                    H2Service.this.sendBuickAirkey(28, (byte) 1);
                    H2Service.this.sendBuickAirkey(28, (byte) 0);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    H2Service.this.sendBuickAirkey(18, (byte) 1);
                    H2Service.this.sendBuickAirkey(18, (byte) 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    H2Service.this.sendBuickAirkey(19, (byte) 1);
                    H2Service.this.sendBuickAirkey(19, (byte) 0);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    H2Service.this.sendBuickAirkey(8, (byte) 1);
                    H2Service.this.sendBuickAirkey(8, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    H2Service.this.sendBuickAirkey(7, (byte) 1);
                    H2Service.this.sendBuickAirkey(7, (byte) 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    H2Service.this.sendBuickAirkey(11, (byte) 1);
                    H2Service.this.sendBuickAirkey(11, (byte) 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    H2Service.this.sendBuickAirkey(7, (byte) 1);
                    H2Service.this.sendBuickAirkey(7, (byte) 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    H2Service.this.sendBuickAirkey(1, (byte) 1);
                    H2Service.this.sendBuickAirkey(1, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    H2Service.this.sendBuickAirkey(20, (byte) 1);
                    H2Service.this.sendBuickAirkey(20, (byte) 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    H2Service.this.sendBuickAirkey(13, (byte) 1);
                    H2Service.this.sendBuickAirkey(13, (byte) 0);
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
            if (mApp == null || mApp.getEvtService() == null) {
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

    void sendBuickCarKey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -31;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        try {
            if (mApp == null || mApp.getEvtService() == null) {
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

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_MSG_CAN_ALL_INFO);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_START_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_END_EVT);
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        intentFilter.addAction(EventUtils.MCU_CAR_CANBUS_AIR_INFO);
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

    void sendVWAirKey(int key) {
        if (Build.VERSION.SDK_INT >= 25) {
            if (this.mAirSupplierID == 10) {
                sendNewSylphyAirKey(key);
                return;
            } else {
                sendCamryAirKey(key);
                return;
            }
        }
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.VW_KEY_DATA, key);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendNewSylphyAirKey(int key) {
        Log.i("sendNewSylphy = ", "" + key);
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_PANNEL_TYPE_KEY, 1);
        byte[] bArr = new byte[10];
        bArr[0] = 48;
        bArr[1] = 46;
        bArr[2] = 51;
        bArr[3] = 5;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[6] = 0;
        if (recordInteger != 0 && recordInteger == 2) {
            bArr[7] = 1;
        } else {
            bArr[7] = 1;
        }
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
        Log.i("sendNewSylphyAirKey CYT", "" + EventUtils.bytesToHexString(bArr));
    }

    public void sendCamryAirKey(int key) {
        Log.i(TAG, "sendCamryAirKey: " + key + " | " + this.mIsXFYCanBox);
        byte[] bArr = new byte[6];
        bArr[0] = 51;
        bArr[1] = 4;
        bArr[2] = (byte) (key & 255);
        bArr[3] = (byte) (mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 0;
        SendCmdLstToCanbus(bArr);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
            Log.i(H2Service.TAG, "bydata***: " + EventUtils.bytesToHexString(byteArrayExtra));
            if (action.equals(EventUtils.MCU_MSG_CAN_ALL_INFO)) {
                if ((H2Service.this.mCustomerType == 1 || H2Service.this.mCustomerType == 13) && H2Service.this.mAirSupplierID != 10) {
                    recCanData(byteArrayExtra);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra2 != null) {
                    H2Service.this.mHandler.sendMessage(H2Service.this.mHandler.obtainMessage(4096, byteArrayExtra2));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                H2Service.this.mBaseHandler.removeMessages(4097);
                H2Service.this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(H2Service.TAG, "onReceive WHAT_SHOW_WND");
                H2Service.this.mHandler.sendEmptyMessage(4099);
            } else {
                if (action.equals(EventUtils.WND_IN_TOP_EVENT)) {
                    return;
                }
                if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                    H2Service.this.mHandler.sendEmptyMessage(4101);
                } else if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                    H2Service.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                    H2Service.this.mHandler.sendEmptyMessage(4102);
                }
            }
        }

        public void recCanData(byte[] bydata) {
            Log.i(H2Service.TAG, "recCanData WC: " + EventUtils.bytesToHexString(bydata));
            if (bydata.length >= 2) {
                H2Service.this.bufArray.put(bydata, 1, bydata.length - 1);
                H2Service.this.bufArray.flip();
                int i = -1;
                int iPosition = 0;
                boolean z = false;
                boolean z2 = false;
                int iPosition2 = 0;
                while (H2Service.this.bufArray.hasRemaining()) {
                    int i2 = H2Service.this.bufArray.get() & 255;
                    if (i2 == 90) {
                        if (!z && !z2) {
                            z2 = false;
                            z = true;
                        } else if (!z && !z2) {
                            z = false;
                        } else if (!z2 && iPosition2 + 1 == H2Service.this.bufArray.position()) {
                            i = i2;
                        } else if (i < 0 && H2Service.this.bufArray.position() == iPosition2 + i + 3) {
                            iPosition = H2Service.this.bufArray.position();
                            int iLimit = H2Service.this.bufArray.limit();
                            H2Service.this.bufArray.position(iPosition2);
                            H2Service.this.bufArray.limit(iPosition);
                            int iRemaining = H2Service.this.bufArray.remaining();
                            byte[] bArr = new byte[iRemaining];
                            H2Service.this.bufArray.get(bArr, 0, iRemaining);
                            Log.i(H2Service.TAG, "recCanData WC **********bybuf: " + EventUtils.bytesToHexString(bArr));
                            Log.i(H2Service.TAG, "recCanDataWC: " + checkSum(bArr));
                            if (checkSum(bArr)) {
                                parseCmdEvt(bArr);
                            }
                            H2Service.this.bufArray.position(iPosition);
                            H2Service.this.bufArray.limit(iLimit);
                            i = -1;
                            z = false;
                            z2 = false;
                            iPosition2 = iPosition;
                        }
                    } else if (i2 == 165 && z && !z2) {
                        iPosition2 = H2Service.this.bufArray.position();
                        z2 = true;
                    } else {
                        if (!z) {
                        }
                        if (!z2) {
                        }
                        if (i < 0) {
                        }
                    }
                }
                H2Service.this.bufArray.position(iPosition);
                H2Service.this.bufArray.compact();
                if (H2Service.this.bufArray.remaining() < 256) {
                    H2Service.this.bufArray.clear();
                }
            }
        }

        public boolean checkSum(byte[] byData) {
            byte b;
            if (byData != null && byData.length >= 2) {
                if (H2Service.this.mCustomerType == 1 || H2Service.this.mCustomerType == 13) {
                    byte b2 = 0;
                    for (int i = 0; i < byData.length - 1; i++) {
                        b2 = (byte) (b2 + byData[i]);
                    }
                    b = (byte) (b2 - 1);
                } else {
                    byte b3 = 0;
                    for (int i2 = 1; i2 < byData.length - 1; i2++) {
                        b3 = (byte) (b3 + byData[i2]);
                    }
                    b = (byte) (b3 ^ 255);
                }
                if (b == byData[byData.length - 1]) {
                    return true;
                }
            }
            return false;
        }

        public void parseCmdEvt(byte[] bybuf) {
            if (!checkSum(bybuf)) {
                Log.i(H2Service.TAG, "check sum =error:: " + EventUtils.bytesToHexString(bybuf));
            }
            try {
                if (H2Service.this.mProcessHandler != null) {
                    H2Service.this.mProcessHandler.sendMessage(H2Service.this.mProcessHandler.obtainMessage(bybuf[1], bybuf));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Haval.H2Service.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    H2Service.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Haval.H2Service.1.1
                        public void OnHandleCanLightSetupInfoCmd_wc(byte[] bydata) {
                        }

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                H2Service.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                if ((H2Service.this.mCustomerType == 1 || H2Service.this.mCustomerType == 13) && H2Service.this.mAirSupplierID != 10) {
                                    processCmd_wc(bArr);
                                } else {
                                    processCmd(bArr);
                                }
                            } catch (Exception e) {
                                Log.i(H2Service.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 3) {
                                OnHandleCanRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 22) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 32) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 36) {
                                OnHandleCanBasicStatusCmd(bydata);
                                return;
                            }
                            if (b == 38) {
                                OnHandleCanWheelTrackCmdCyt(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 53) {
                                OnHandleCanSeatHotCmd(bydata);
                                return;
                            }
                            if (b == 65) {
                                OnHandleCytSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 80) {
                                OnHandleCanCarEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b == 82) {
                                OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b == 29) {
                                OnHandleCanFrontRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 30) {
                                OnHandleCanBackRadarInfoCmd(bydata);
                            } else if (b == 40) {
                                OnHandleCanAirCmd(bydata);
                            } else {
                                if (b != 41) {
                                    return;
                                }
                                OnHandleCanWheelTrackCmd(bydata);
                            }
                        }

                        public void processCmd_wc(byte[] bydata) {
                            Log.i(H2Service.TAG, "***processCmd_wc***: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[1];
                            if (b == -24) {
                                OnHandleCanRightCameraCmd_wc(bydata);
                                return;
                            }
                            if (b == -16) {
                                OnHandleCanVersionCmd_wc(bydata);
                                return;
                            }
                            if (b == 65) {
                                OnHandleCanBackRadarInfoCmd_wc(bydata);
                                return;
                            }
                            if (b == 103) {
                                OnHandleCanLightSetupInfoCmd_wc(bydata);
                                return;
                            }
                            if (b == 17) {
                                OnHandleCanBasicInfoCmd_wc(bydata);
                                return;
                            }
                            if (b == 18) {
                                OnHandleCanVehicleDetailStatusCmd_wc(bydata);
                            } else if (b == 33) {
                                OnHandleCanVehiclePanelKeyCmd_wc(bydata);
                            } else {
                                if (b != 34) {
                                    return;
                                }
                                OnHandleCanVehicleRotaryKnobCmd_wc(bydata);
                            }
                        }

                        public void OnHandleCanRadarInfoCmd(byte[] bydata) {
                            Log.i(H2Service.TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCan.m_stHeadRadarInfo[0] = (byte) H2Service.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCan.m_stHeadRadarInfo[1] = (byte) H2Service.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCan.m_stHeadRadarInfo[2] = (byte) H2Service.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCan.m_stHeadRadarInfo[3] = (byte) H2Service.this.iRadarArray[bydata[6]];
                            }
                            if (bydata[7] >= 0 && bydata[7] <= 4) {
                                BaseCan.m_stBackRadarInfo[0] = (byte) H2Service.this.iRadarArray[bydata[7]];
                            }
                            if (bydata[8] >= 0 && bydata[8] <= 4) {
                                BaseCan.m_stBackRadarInfo[1] = (byte) H2Service.this.iRadarArray[bydata[8]];
                            }
                            if (bydata[9] >= 0 && bydata[9] <= 4) {
                                BaseCan.m_stBackRadarInfo[2] = (byte) H2Service.this.iRadarArray[bydata[9]];
                            }
                            if (bydata[10] >= 0 && bydata[10] <= 4) {
                                BaseCan.m_stBackRadarInfo[3] = (byte) H2Service.this.iRadarArray[bydata[10]];
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(H2Service.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanWheelTrackCmdCyt(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(H2Service.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 2047;
                            if ((BaseCan.m_iWheelTrackData & 2048) > 0) {
                                Log.i(H2Service.TAG, "right ===  " + i);
                                iBIT_ON = i / 10;
                            } else {
                                iBIT_ON = BaseCan.BIT_ON(i / 10, 7);
                                Log.i(H2Service.TAG, "==== iTrackTmp ===  " + iBIT_ON);
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCytSpeedInfoCmd(byte[] bydata) {
                            Log.i(H2Service.TAG, "OnHandleCytSpeedInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            H2Service.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                            H2Service.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            H2Service.this.iCarSpeed = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                            byte[] bArr = {(byte) H2Service.this.iCarSpeed, H2Service.this.byEngineSpeedH, H2Service.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            H2Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanRightCameraCmd_wc(byte[] bydata) {
                            Log.i(H2Service.TAG, "OnHandleCanRightCameraCmd_wc: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[2] == 0) {
                                H2Service.this.rightV = false;
                            }
                            if (bydata[2] != 1 || H2Service.this.rightV) {
                                return;
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                            H2Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            H2Service.this.rightV = true;
                        }

                        public void OnHandleCanVehicleRotaryKnobCmd_wc(byte[] bydata) {
                            Log.i(H2Service.TAG, "OnHandleCanVehicleRotaryKnobCmd_wc: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[2] == 1) {
                                if (bydata[3] > H2Service.this.oldVol) {
                                    for (int i = 0; i < bydata[3] - H2Service.this.oldVol; i++) {
                                        BaseCan.g_byKeyVal = 18;
                                        if (BaseCan.g_byKeyVal != 0) {
                                            H2Service.this.sendBroadcastCanKeyExtra(H2Service.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                            BaseCan.g_byKeyVal = 0;
                                        }
                                    }
                                    H2Service.this.oldVol = bydata[3];
                                    return;
                                }
                                for (int i2 = 0; i2 < H2Service.this.oldVol - bydata[3]; i2++) {
                                    BaseCan.g_byKeyVal = 19;
                                    if (BaseCan.g_byKeyVal != 0) {
                                        H2Service.this.sendBroadcastCanKeyExtra(H2Service.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                        BaseCan.g_byKeyVal = 0;
                                    }
                                }
                                H2Service.this.oldVol = bydata[3];
                            }
                        }

                        public void OnHandleCanVehiclePanelKeyCmd_wc(byte[] bydata) {
                            Log.i(H2Service.TAG, "OnHandleCanVehiclePanelKeyCmd_wc: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] == 1) {
                                byte b = bydata[2];
                                if (b == 1) {
                                    BaseCan.g_byKeyVal = 1;
                                } else if (b == 2) {
                                    BaseCan.g_byKeyVal = 3;
                                } else if (b == 3) {
                                    BaseCan.g_byKeyVal = 2;
                                } else if (b == 44) {
                                    BaseCan.g_byKeyVal = 103;
                                } else if (b == 63) {
                                    BaseCan.g_byKeyVal = 9;
                                } else if (b == 67) {
                                    BaseCan.g_byKeyVal = 17;
                                } else {
                                    switch (b) {
                                        case 71:
                                            BaseCan.g_byKeyVal = 23;
                                            break;
                                        case 72:
                                            BaseCan.g_byKeyVal = 22;
                                            break;
                                        case 73:
                                            BaseCan.g_byKeyVal = 51;
                                            break;
                                        case 74:
                                            BaseCan.g_byKeyVal = 20;
                                            break;
                                        case 75:
                                            BaseCan.g_byKeyVal = 55;
                                            break;
                                    }
                                }
                            }
                            if (bydata[3] == 2) {
                                byte b2 = bydata[2];
                                if (b2 == 2) {
                                    BaseCan.g_byKeyVal = 8;
                                } else if (b2 == 3) {
                                    BaseCan.g_byKeyVal = 7;
                                } else if (b2 == 67) {
                                    BaseCan.g_byKeyVal = 17;
                                }
                            }
                            if (BaseCan.g_byKeyVal != 0) {
                                H2Service.this.sendBroadcastCanKeyExtra(H2Service.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                BaseCan.g_byKeyVal = 0;
                            }
                        }

                        public void OnHandleCanBasicInfoCmd_wc(byte[] bydata) {
                            int iBIT_ON;
                            H2Service.this.iCarSpeed = bydata[3] & 255;
                            Log.i(H2Service.TAG, "OnHandleCanBasicInfoCmd_wc: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[2];
                            byte b2 = bydata[2];
                            byte b3 = bydata[2];
                            if (bydata[5] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[4] != 0) {
                                    BaseCan.iCanCar_button = bydata[4] & 255;
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[5] == 0) {
                                BaseCan.receive_can_key_time = 0;
                                if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCan.iCanCar_button <= 255) {
                                        if (BaseCan.iCanCar_button == 1) {
                                            BaseCan.g_byKeyVal = 18;
                                        } else if (BaseCan.iCanCar_button == 2) {
                                            BaseCan.g_byKeyVal = 19;
                                        } else if (BaseCan.iCanCar_button == 5) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 6) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button != 7 && BaseCan.iCanCar_button != 8 && BaseCan.iCanCar_button != 9 && BaseCan.iCanCar_button != 10) {
                                            if (BaseCan.iCanCar_button == 12) {
                                                BaseCan.g_byKeyVal = 16;
                                            } else if (BaseCan.iCanCar_button == 13) {
                                                BaseCan.g_byKeyVal = 2;
                                            } else if (BaseCan.iCanCar_button == 14) {
                                                BaseCan.g_byKeyVal = 3;
                                            }
                                        }
                                        BaseCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[5] == 2) {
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
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG == 0 && BaseCan.g_byKeyVal != 0) {
                                H2Service.this.sendBroadcastCanKeyExtra(H2Service.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                BaseCan.g_byKeyVal = 0;
                            }
                            BaseCan.m_iWheelTrackData = (bydata[9] & 255) | ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 32767;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCan.BIT_ON((SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / 121, 7);
                                Log.i(H2Service.TAG, "==== iTrackTmp ==right=  " + iBIT_ON);
                            } else {
                                iBIT_ON = i / 121;
                                Log.i(H2Service.TAG, "==== iTrackTmp left===  " + iBIT_ON);
                            }
                            BaseCan.sendBroadcastCanDataExtra(H2Service.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanVehicleDetailStatusCmd_wc(byte[] bydata) {
                            Log.i(H2Service.TAG, "OnHandleCanVehicleDetailStatusCmd_wc: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.mbyDoorData = bydata[4];
                            if ((bydata[4] & 16) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 4);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4);
                            }
                            if ((bydata[4] & 32) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 5);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5);
                            }
                            if ((bydata[4] & 128) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 7);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7);
                            }
                            if ((bydata[4] & 64) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 6);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6);
                            }
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                            H2Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanBackRadarInfoCmd_wc(byte[] bydata) {
                            if (bydata[2] >= 0 && bydata[2] <= 7) {
                                BaseCan.m_stBackRadarInfo[0] = (byte) H2Service.this.iRadarArray[bydata[2]];
                            }
                            if (bydata[3] >= 0 && bydata[3] <= 7) {
                                BaseCan.m_stBackRadarInfo[1] = (byte) H2Service.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 7) {
                                BaseCan.m_stBackRadarInfo[2] = (byte) H2Service.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 7) {
                                BaseCan.m_stBackRadarInfo[3] = (byte) H2Service.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 7) {
                                BaseCan.m_stHeadRadarInfo[0] = (byte) H2Service.this.iRadarArray[bydata[6]];
                            }
                            if (bydata[7] >= 0 && bydata[7] <= 7) {
                                BaseCan.m_stHeadRadarInfo[1] = (byte) H2Service.this.iRadarArray[bydata[7]];
                            }
                            if (bydata[8] >= 0 && bydata[8] <= 7) {
                                BaseCan.m_stHeadRadarInfo[2] = (byte) H2Service.this.iRadarArray[bydata[8]];
                            }
                            if (bydata[9] >= 0 && bydata[9] <= 7) {
                                BaseCan.m_stHeadRadarInfo[3] = (byte) H2Service.this.iRadarArray[bydata[9]];
                            }
                            byte b = bydata[12];
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(H2Service.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanVersionCmd_wc(byte[] bydata) {
                            String str = new String(bydata, 2, bydata.length - 3);
                            Log.i(H2Service.TAG, "strCanVer: " + str);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd_RzcPanel(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(H2Service.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCan.receive_can_key_time = 0;
                                if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCan.iCanCar_button <= 255) {
                                        if (BaseCan.iCanCar_button == 1) {
                                            BaseCan.g_byKeyVal = 1;
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 14;
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 33) {
                                            BaseCan.g_byKeyVal = 18;
                                        } else if (BaseCan.iCanCar_button == 34) {
                                            BaseCan.g_byKeyVal = 19;
                                        } else if (BaseCan.iCanCar_button == 41) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 48) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 49) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 50) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 51) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 52) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 53) {
                                            BaseCan.g_byKeyVal = 20;
                                        } else if (BaseCan.iCanCar_button == 54) {
                                            BaseCan.g_byKeyVal = 55;
                                        }
                                        BaseCan.iCanCar_button = 0;
                                    }
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(H2Service.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                H2Service.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            int i;
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(H2Service.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                        } else if (BaseCan.iCanCar_button == 8) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else {
                                            if (BaseCan.iCanCar_button == 9) {
                                                BaseCan.g_byKeyVal = 23;
                                            } else {
                                                if (BaseCan.iCanCar_button == 10) {
                                                    BaseCan.g_byKeyVal = 22;
                                                } else if (BaseCan.iCanCar_button == 11) {
                                                    BaseCan.g_byKeyVal = 3;
                                                } else if (BaseCan.iCanCar_button == 12 || BaseCan.iCanCar_button == 13) {
                                                    BaseCan.g_byKeyVal = 2;
                                                } else if (BaseCan.iCanCar_button == 14 || BaseCan.iCanCar_button == 19) {
                                                    BaseCan.g_byKeyVal = 3;
                                                } else if (BaseCan.iCanCar_button == 20) {
                                                    BaseCan.g_byKeyVal = 2;
                                                } else if (BaseCan.iCanCar_button == 21) {
                                                    BaseCan.g_byKeyVal = 9;
                                                } else if (BaseCan.iCanCar_button == 22) {
                                                    BaseCan.g_byKeyVal = 6;
                                                } else if (BaseCan.iCanCar_button == 23) {
                                                    BaseCan.g_byKeyVal = 17;
                                                } else if (BaseCan.iCanCar_button == 129) {
                                                    BaseCan.g_byKeyVal = 18;
                                                } else if (BaseCan.iCanCar_button == 130) {
                                                    BaseCan.g_byKeyVal = 19;
                                                } else if (BaseCan.iCanCar_button == 131) {
                                                    BaseCan.g_byKeyVal = 3;
                                                } else if (BaseCan.iCanCar_button == 132) {
                                                    BaseCan.g_byKeyVal = 2;
                                                } else if (BaseCan.iCanCar_button == 133) {
                                                    BaseCan.g_byKeyVal = 3;
                                                } else if (BaseCan.iCanCar_button == 134) {
                                                    BaseCan.g_byKeyVal = 2;
                                                } else if (BaseCan.iCanCar_button == 135) {
                                                    BaseCan.g_byKeyVal = 1;
                                                } else if (BaseCan.iCanCar_button == 136) {
                                                    BaseCan.g_byKeyVal = 16;
                                                }
                                                i = 0;
                                            }
                                            BaseCan.iCanCar_button = i;
                                        }
                                        i = 0;
                                        BaseCan.iCanCar_button = i;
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
                                } else if (BaseCan.iCanCar_button == 129) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 18;
                                } else if (BaseCan.iCanCar_button == 130) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 19;
                                } else if (BaseCan.iCanCar_button == 131) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 8;
                                    }
                                } else if (BaseCan.iCanCar_button == 132) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 7;
                                    }
                                } else if (BaseCan.iCanCar_button == 133) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 8;
                                    }
                                } else if (BaseCan.iCanCar_button == 134) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 7;
                                    }
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(H2Service.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                H2Service.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                H2Service.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                H2Service.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                H2Service.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                H2Service.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                H2Service.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                H2Service.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                H2Service.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                H2Service.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                H2Service.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                H2Service.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (H2Service.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (H2Service.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (H2Service.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (H2Service.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (H2Service.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                H2Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackRzcCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(H2Service.TAG, "OnHandleCanWheelTrackRzcCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 32767;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCan.BIT_ON((SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / 144, 7);
                            } else {
                                iBIT_ON = i / 144;
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 2047;
                            if ((BaseCan.m_iWheelTrackData & 2048) > 0) {
                                iBIT_ON = (4095 - BaseCan.m_iWheelTrackData) / 10;
                            } else {
                                iBIT_ON = BaseCan.BIT_ON(i / 10, 7);
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCan.m_stBackRadarInfo[0] = (byte) H2Service.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCan.m_stBackRadarInfo[1] = (byte) H2Service.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCan.m_stBackRadarInfo[2] = (byte) H2Service.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCan.m_stBackRadarInfo[3] = (byte) H2Service.this.iRadarArray[bydata[6]];
                            }
                            if (H2Service.this.mAirSupplierID == 10) {
                                BaseCan.m_stHeadRadarInfo[0] = -96;
                                BaseCan.m_stHeadRadarInfo[1] = -96;
                                BaseCan.m_stHeadRadarInfo[2] = -96;
                                BaseCan.m_stHeadRadarInfo[3] = -96;
                            } else {
                                if ((bydata[7] & 128) > 0) {
                                    H2Service.m_stBasicInfo.bRadarShowOn = 1;
                                } else {
                                    H2Service.m_stBasicInfo.bRadarShowOn = 0;
                                }
                                if ((bydata[7] & 64) > 0) {
                                    H2Service.m_stBasicInfo.bRadarDistanceFar = 1;
                                } else {
                                    H2Service.m_stBasicInfo.bRadarDistanceFar = 0;
                                }
                                H2Service.m_stBasicInfo.byRadarVolVal = bydata[7] & 7;
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(H2Service.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCan.m_stHeadRadarInfo[0] = (byte) H2Service.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCan.m_stHeadRadarInfo[1] = (byte) H2Service.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCan.m_stHeadRadarInfo[2] = (byte) H2Service.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCan.m_stHeadRadarInfo[3] = (byte) H2Service.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(H2Service.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(H2Service.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            Log.i(H2Service.TAG, "******mAirSupplierID*****: " + H2Service.this.mAirSupplierID);
                            if (H2Service.this.mAirSupplierID != 1) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                H2Service.this.mCarAirState.bAirOn = true;
                            } else {
                                H2Service.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                H2Service.this.mCarAirState.bAcOn = true;
                            } else {
                                H2Service.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                H2Service.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                H2Service.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                H2Service.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                H2Service.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                H2Service.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                H2Service.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                H2Service.this.mCarAirState.bDualOn = true;
                            } else {
                                H2Service.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                H2Service.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                H2Service.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                H2Service.this.mCarAirState.bRearOn = true;
                            } else {
                                H2Service.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                H2Service.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                H2Service.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                H2Service.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                H2Service.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                H2Service.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                H2Service.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                H2Service.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                H2Service.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            H2Service.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if ((bydata[7] & 8) > 0) {
                                H2Service.this.mCarAirState.bAcMax = true;
                            } else {
                                H2Service.this.mCarAirState.bAcMax = false;
                            }
                            H2Service.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            setSwitchTemp(bydata[5] & 255, bydata[6] & 255);
                            if (!H2Service.this.mCarAirState.bAirOn) {
                                H2Service.this.mCarAirState.bAcMax = false;
                                H2Service.this.mCarAirState.bAcOn = false;
                                H2Service.this.mCarAirState.m_byRighTemp = "";
                                H2Service.this.mCarAirState.m_byLeftTemp = "";
                            }
                            boolean z = false;
                            for (int i = 0; i < 8; i++) {
                                if (bydata[i] != H2Service.mAirDataold[i]) {
                                    z = true;
                                }
                                H2Service.mAirDataold[i] = bydata[i];
                            }
                            if (BaseCan.bFirstRecAir) {
                                BaseCan.bFirstRecAir = false;
                            }
                            if (z) {
                                H2Service.this.mHandler.sendEmptyMessage(4096);
                            }
                            if (z) {
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, H2Service.this.mCarAirState);
                                H2Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void setSwitchTemp(int iLeft, int iRight) {
                            String str;
                            String string;
                            String string2;
                            String string3;
                            String string4;
                            if (H2Service.this.mCarAirState.m_byTempUnit == 0) {
                                if (iLeft == 0) {
                                    string4 = H2Service.this.mContext.getString(R.string.lbl_lo);
                                } else if (iLeft == 31) {
                                    string4 = H2Service.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string4 = (iLeft < 1 || iLeft > 254) ? "" : ((((double) (iLeft - 1)) * 0.5d) + 18.0d) + "°C";
                                }
                                string = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string4, H2Service.this.mbTmpUnitC);
                                str = "°F";
                            } else if (iLeft == 0) {
                                str = "°F";
                                string = H2Service.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft != 255) {
                                str = "°F";
                                string = iLeft + str;
                            } else {
                                str = "°F";
                                string = H2Service.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!H2Service.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            H2Service.this.mCarAirState.m_byLeftTemp = string;
                            if (H2Service.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRight == 0) {
                                    string3 = H2Service.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRight == 31) {
                                    string3 = H2Service.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string3 = (iRight < 1 || iRight > 254) ? "" : ((((double) (iRight - 1)) * 0.5d) + 18.0d) + "°C";
                                }
                                string2 = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string3, H2Service.this.mbTmpUnitC);
                            } else if (iRight == 0) {
                                string2 = H2Service.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = iRight != 255 ? iRight + str : H2Service.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!H2Service.this.mCarAirState.bAirOn) {
                                string2 = "";
                            }
                            H2Service.this.mCarAirState.m_byRighTemp = string2;
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            Log.i(H2Service.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(H2Service.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if ((bydata[3] & 128) > 0) {
                                Log.i(H2Service.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(H2Service.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            H2Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            Log.i(H2Service.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            H2Service h2Service = H2Service.this;
                            com.szchoiceway.canbus.FengTian.stBasicInfo stbasicinfo = H2Service.m_stBasicInfo;
                            int i = (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)) / 16;
                            stbasicinfo.iSpeedVal = i;
                            h2Service.iCarSpeed = i;
                            byte[] bArr = {(byte) H2Service.this.iCarSpeed, H2Service.this.byEngineSpeedH, H2Service.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            H2Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            Log.i(H2Service.TAG, "OnHandleCanCarEngineSpeedCmd: " + EventUtils.bytesToHexString(bydata));
                            H2Service.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            H2Service.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) H2Service.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            H2Service.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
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

                        public void OnHandleCanSeatHotCmd(byte[] bydata) {
                            H2Service.this.mCarAirState.bLeftSeatHotLevel = bydata[3];
                            H2Service.this.mCarAirState.bRightSeatHotLevel = bydata[4];
                            H2Service.this.mHandler.sendEmptyMessage(4096);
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

    public void SendH2WCCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        try {
            if (mApp != null && mApp.getEvtService() != null && mApp.getEvtService().isCanUpgradeMode()) {
                return;
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        int length = czData.length + 3;
        byte[] bArr = new byte[length];
        bArr[0] = 90;
        bArr[1] = EventUtils.CMD_CANBUS_ALL_ADD;
        for (int i = 0; i < czData.length; i++) {
            bArr[i + 2] = czData[i];
        }
        byte b = 0;
        for (int i2 = 2; i2 < czData.length + 2; i2++) {
            b = (byte) (b + bArr[i2]);
        }
        bArr[czData.length + 2] = (byte) (b - 1);
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                byte[] bArr2 = new byte[length + 2];
                bArr2[0] = 13;
                bArr2[1] = 8;
                ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
                mApp.getEvtService().sendCanbusData(bArr2);
            }
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
        Log.i(TAG, "SendH2WCCmdLstToCanbus:" + EventUtils.bytesToHexString(bArr));
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {EventUtils.MCU_KEY_RAIDO_BND, 4, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[4] = (byte) calendar.get(11);
        bArr[5] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendSysRTCTimerToRWRX5Can() {
        if (this.mCustomerType == 1 || this.mCustomerType == 13 || this.mAirSupplierID == 10) {
            if (this.mAirSupplierID == 10) {
                byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 3, 3, 0, 0};
                Calendar calendar = Calendar.getInstance();
                bArr[3] = (byte) calendar.get(11);
                bArr[4] = (byte) calendar.get(12);
                SendCmdLstToCanbus(bArr);
                return;
            }
            byte[] bArr2 = {3, EventUtils.MCU_KEY_PAUSE, 0, 0, 0};
            Calendar calendar2 = Calendar.getInstance();
            bArr2[2] = (byte) calendar2.get(11);
            bArr2[3] = (byte) calendar2.get(12);
            bArr2[4] = (byte) calendar2.get(13);
            SendH2WCCmdLstToCanbus(bArr2);
            return;
        }
        byte[] bArr3 = {-58, 5, 0, 0, 0, 0, 0};
        Calendar calendar3 = Calendar.getInstance();
        int i = calendar3.get(1);
        int i2 = calendar3.get(2);
        int i3 = calendar3.get(5);
        bArr3[2] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr3[3] = (byte) (i2 + 1);
        bArr3[4] = (byte) i3;
        bArr3[5] = (byte) calendar3.get(11);
        bArr3[6] = (byte) calendar3.get(12);
        SendCmdLstToCanbus(bArr3);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCamryAirInfor(byte[] bydata) {
        String string;
        String string2;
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
        this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        int i3 = bydata[1] & 255;
        if (this.mCarType == 312) {
            i3 = bydata[0] & 255;
        }
        if (i3 == 0 || i3 == 255) {
            string2 = "";
        } else if (i3 <= 16) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i3 >= 80) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i4 = i3 * 5;
            string2 = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
        }
        this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
        int i5 = bydata[2] & 15;
        this.mCarAirState.byFunStrength = i5;
        if (i5 == 0) {
            this.mCarAirState.m_byLeftTemp = "";
            this.mCarAirState.m_byRighTemp = "";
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
        int i6 = bydata[3] & 3;
        this.mCarAirState.bLeftSeatHotLevel = i6;
        byte b = bydata[3];
        this.mCarAirState.bRightSeatHotLevel = i6;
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
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bHuaFenOn = true;
        } else {
            this.mCarAirState.bHuaFenOn = false;
        }
        if (this.mIsXFYCanBox) {
            if ((bydata[4] & 128) > 0) {
                this.mCarAirState.bMaxFrontOn = true;
            } else {
                this.mCarAirState.bMaxFrontOn = false;
            }
        } else if ((bydata[4] & 32) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = false;
        }
        if (this.mCustomerType == 1 || this.mCustomerType == 13) {
            if ((bydata[4] & 32) > 0) {
                this.mCarAirState.bMaxFrontOn = true;
            } else {
                this.mCarAirState.bMaxFrontOn = false;
            }
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = false;
        }
        if (this.mIsXFYCanBox) {
            if ((bydata[4] & 8) > 0) {
                this.mCarAirState.bOutCircleOn = true;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        } else {
            int i7 = bydata[5] & 3;
            if (i7 == 1) {
                this.mCarAirState.bOutCircleOn = true;
            } else if (i7 != 2 && i7 == 3) {
                this.mCarAirState.bOutCircleOn = false;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bAcMax = false;
            this.mCarAirState.bAcOn = false;
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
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
        if (tempView != null) {
            tempView.setText(this.mCarAirState.m_byLeftTemp);
        }
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        if (tempView2 != null) {
            tempView2.setText(this.mCarAirState.m_byRighTemp);
        }
        setVWAirFanLvl(this.mCarAirState.byFunStrength);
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
        if (level >= 8) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }
}
