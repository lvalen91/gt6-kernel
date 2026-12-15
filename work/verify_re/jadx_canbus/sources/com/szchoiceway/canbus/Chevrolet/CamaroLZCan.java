package com.szchoiceway.canbus.Chevrolet;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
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
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Calendar;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class CamaroLZCan extends BaseCan {
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_AIR_INFO_CMD = 39;
    public static final byte CAN_CAR_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_CAR_REAR_RADAR_INFO_CMD = 34;
    public static final byte CAN_CAR_STATE_INFO_CMD = 56;
    public static final byte CAN_DIAL_INFO_CMD = 54;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_METER_INFO_CMD = 53;
    public static final byte CAN_ONESTAR_STATUS_INFO_CMD = 57;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 55;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 41;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final String TAG = "CamaroLZCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4153;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private static byte[] mAirDataold = new byte[9];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private boolean bSafetyBelt;
    private int iCurTrackOld;
    private int iManIconMode;
    public int[] iRadarArray;
    private Configuration mConfiguration;
    private Handler mHandler;
    private LZClickEvent mLZClickEvt;
    protected SysInforModule mModel;
    private int mOutSideTempOld;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public CamaroLZCan(Context context) {
        super(context);
        this.mLZClickEvt = new LZClickEvent();
        this.mOutSideTempOld = -1;
        this.iCurTrackOld = -1;
        this.bSafetyBelt = false;
        this.mModel = new SysInforModule();
        this.iRadarArray = new int[5];
        this.iManIconMode = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Chevrolet.CamaroLZCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    CamaroLZCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4099) {
                    CamaroLZCan.this.showCarAirWnd();
                    return;
                }
                if (i != 4153) {
                    switch (i) {
                        case 4146:
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                            CamaroLZCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            CamaroLZCan.this.mHandler.removeMessages(4146);
                            break;
                        case CamaroLZCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            CamaroLZCan.this.mHandler.removeMessages(CamaroLZCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                            if (CamaroLZCan.this.bFirstPowerOn) {
                                CamaroLZCan.this.bFirstPowerOn = false;
                                CamaroLZCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                CamaroLZCan.this.sendQToCan((byte) 48, (byte) 0);
                                CamaroLZCan.this.sendQToCan((byte) 53, (byte) 0);
                                CamaroLZCan.this.sendQToCan((byte) 36, (byte) 0);
                                CamaroLZCan.this.sendQToCan((byte) 39, (byte) 0);
                                CamaroLZCan.this.sendQToCan((byte) 41, (byte) 0);
                                CamaroLZCan.this.sendQToCan((byte) 55, (byte) 0);
                                CamaroLZCan.this.sendQToCan((byte) 56, (byte) 0);
                                CamaroLZCan.this.sendQToCan((byte) 57, (byte) 0);
                                CamaroLZCan.this.sendQToCan((byte) 54, (byte) 0);
                            }
                            break;
                        case CamaroLZCan.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                            CamaroLZCan.this.sendSysRTCTimerToCan();
                            CamaroLZCan.this.mHandler.removeMessages(CamaroLZCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                            break;
                    }
                    return;
                }
                CamaroLZCan.this.OnStartActivity();
            }
        };
        startProcessCmdThread();
        registerReceiver();
        initCarAirWnd();
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 1;
        iArr[2] = 30;
        iArr[3] = 40;
        iArr[4] = 50;
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mConfiguration = new Configuration(this.mContext.getResources().getConfiguration());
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
        v.getId();
    }

    class LZClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        LZClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (CamaroLZCan.this.mBtnDelLongClick != null) {
                    CamaroLZCan.this.mBtnDelLongClick.exitThread();
                    CamaroLZCan.this.mBtnDelLongClick = null;
                }
                CamaroLZCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                CamaroLZCan.this.mBtnDelLongClick.setView(v, this, this);
                CamaroLZCan.this.mBtnDelLongClick.start();
                CamaroLZCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (CamaroLZCan.this.mBtnDelLongClick != null) {
                return CamaroLZCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(CamaroLZCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    CamaroLZCan.this.sendLZAirKey(10);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    CamaroLZCan.this.sendLZAirKey(9);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    CamaroLZCan.this.sendLZAirKey(12);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    CamaroLZCan.this.sendLZAirKey(11);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    CamaroLZCan.this.sendLZAirKey(8);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    CamaroLZCan.this.sendLZAirKey(18);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    CamaroLZCan.this.sendLZAirKey(13);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    CamaroLZCan.this.sendLZAirKey(5);
                    CamaroLZCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    CamaroLZCan.this.sendLZAirKey(17);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    CamaroLZCan.this.sendLZAirKey(15);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    CamaroLZCan.this.sendLZAirKey(6);
                    CamaroLZCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    CamaroLZCan.this.sendLZAirKey(1);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    CamaroLZCan.this.sendLZAirKey(2);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    CamaroLZCan.this.sendLZAirKey(21);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (CamaroLZCan.this.iManIconMode == 1) {
                        CamaroLZCan.this.iManIconMode = 2;
                        CamaroLZCan.this.sendLZAirKey(16);
                    } else if (CamaroLZCan.this.iManIconMode == 2) {
                        CamaroLZCan.this.iManIconMode = 3;
                        CamaroLZCan.this.sendLZAirKey(17);
                    } else if (CamaroLZCan.this.iManIconMode == 3) {
                        CamaroLZCan.this.iManIconMode = 0;
                        CamaroLZCan.this.sendLZAirKey(18);
                    } else {
                        CamaroLZCan.this.iManIconMode = 1;
                        CamaroLZCan.this.sendLZAirKey(15);
                    }
                    break;
                case R.id.btnPower /* -1609954624 */:
                    CamaroLZCan.this.sendLZAirKey(7);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    CamaroLZCan.this.sendLZAirKey(14);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    CamaroLZCan.this.sendLZAirKey(3);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    CamaroLZCan.this.sendLZAirKey(4);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    CamaroLZCan.this.sendLZAirKey(19);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            v.getId();
            return false;
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction("android.intent.action.TIME_TICK");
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
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(CamaroLZCan.TAG, "onReceive WHAT_SHOW_WND");
                CamaroLZCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT) || action.equals("com.szchoiceway.eventservice.navmode")) {
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                CamaroLZCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                CamaroLZCan.this.mHandler.sendEmptyMessage(4102);
                return;
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                CamaroLZCan.this.SendRadioInfo(1);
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
                        if (CamaroLZCan.this.iCurTrackOld != validCurTrack) {
                            CamaroLZCan.this.iCurTrackOld = validCurTrack;
                            byte[] bArr = {-64, 5, 8, 0, 0, 0, 0};
                            bArr[3] = (byte) validCurTrack;
                            CamaroLZCan.this.SendCmdLstToCanbus(bArr);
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
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode2 = BaseCan.mApp.getEvtService().getValidMode();
                    Log.i(CamaroLZCan.TAG, "****iValidMode**** == " + validMode2);
                    CamaroLZCan.this.SendModeInfo(validMode2);
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals("android.intent.action.TIME_TICK")) {
                Log.i(CamaroLZCan.TAG, "onReceive Intent.ACTION_TIME_TICK");
                CamaroLZCan.this.mHandler.sendEmptyMessageDelayed(CamaroLZCan.WHAT_SEND_ARM_SYS_TIME_EVT, 0L);
            } else if (action.equals("android.intent.action.TIME_SET")) {
                Log.i(CamaroLZCan.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
                CamaroLZCan.this.mHandler.sendEmptyMessageDelayed(CamaroLZCan.WHAT_SEND_ARM_SYS_TIME_EVT, 0L);
            }
        }
    }

    public void SendModeInfo(int iMode) {
        SendMediaInfo(iMode);
        SendRadioInfo(iMode);
    }

    public void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte[] bArr = {-64, 5, 1, 0, 0, 0, 0};
            if (((byte) mApp.getEvtService().getRadioBand()) <= 2) {
                bArr[3] = 0;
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

    public void SendMediaInfo(int iMode) {
        byte[] bArr = {-64, 5, 0, 0, 0, 0, 0};
        if (iMode == 1) {
            bArr[2] = 1;
        } else if (iMode == 40) {
            bArr[2] = 7;
        } else if (iMode == 10 || iMode == 11) {
            bArr[2] = 8;
        } else {
            bArr[2] = 12;
        }
        SendCmdLstToCanbus(bArr);
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {-58, 6, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        bArr[2] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        bArr[5] = (byte) calendar.get(11);
        bArr[6] = (byte) calendar.get(12);
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[7] = 0;
        } else {
            bArr[7] = 1;
        }
        SendCmdLstToCanbus(bArr);
    }

    private void initCarAirWnd() {
        this.mCarAirView = setCarAirWnd(R.layout.activity_air_camaro_lz);
        initView();
    }

    private void initView() {
        Log.i(TAG, "initQijunView");
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnManIcon, R.id.btnAQS, R.id.btnECO};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub};
        for (int i = 0; i < 18; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mLZClickEvt);
            }
        }
        for (int i2 = 0; i2 < 6; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnTouchListener(this.mLZClickEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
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
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            this.bFirstPowerOn = true;
            this.iCurTrackOld = -1;
            this.bAccAnimStatus = true;
            return;
        }
        mbyDoorData = (byte) 0;
        this.bAccAnimStatus = false;
        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
        intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onStartActivity(int iMode) {
        Log.i(TAG, "onStartActivity = " + iMode);
        this.mHandler.removeMessages(4153);
        this.mHandler.sendEmptyMessage(4153);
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

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Chevrolet.CamaroLZCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    CamaroLZCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Chevrolet.CamaroLZCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                CamaroLZCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                ProcessCmd(bArr);
                            } catch (Exception e) {
                                Log.i(CamaroLZCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void ProcessCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 32) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 39) {
                                OnHandleCanAirCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b != 48) {
                                switch (b) {
                                    case 34:
                                        OnHandleCanBackRadarInfoCmd(bydata);
                                        break;
                                    case 35:
                                        OnHandleCanFrontRadarInfoCmd(bydata);
                                        break;
                                    case 36:
                                        OnHandleCanBasicCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 53:
                                                OnHandleCanMeterInfoCmd(bydata);
                                                break;
                                            case 54:
                                                OnHandleCanDialInfoCmd(bydata);
                                                break;
                                            case 55:
                                                OnHandleCanVehicleControlSetCmd(bydata);
                                                break;
                                            case 56:
                                                OnHandleCanCarStateInfoCmd(bydata);
                                                break;
                                            case 57:
                                                OnHandleCanOneStarStatusInfoCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanVersionCmd(bydata);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(CamaroLZCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(CamaroLZCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                        } else if (BaseCan.iCanCar_button == 5) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 6) {
                                            try {
                                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                    if (BaseCan.mApp.getEvtService().GetBTStatus() == 4 || BaseCan.mApp.getEvtService().GetBTStatus() == 5) {
                                                        BaseCan.g_byKeyVal = 23;
                                                    } else {
                                                        BaseCan.g_byKeyVal = 116;
                                                    }
                                                }
                                            } catch (RemoteException e) {
                                                e.printStackTrace();
                                            }
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            try {
                                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                    if (BaseCan.mApp.getEvtService().GetBTStatus() > 3) {
                                                        BaseCan.g_byKeyVal = 22;
                                                    } else {
                                                        BaseCan.g_byKeyVal = 17;
                                                    }
                                                }
                                            } catch (RemoteException e2) {
                                                e2.printStackTrace();
                                            }
                                        } else if (BaseCan.iCanCar_button == 8) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            BaseCan.g_byKeyVal = 242;
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            BaseCan.g_byKeyVal = 55;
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
                            Log.i(CamaroLZCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                CamaroLZCan.this.sendBroadcastCanKeyExtra(CamaroLZCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicCmd(byte[] bydata) {
                            Log.i(CamaroLZCan.TAG, "OnHandleCanBasicCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) == 1) {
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
                                if ((bydata[3] & 8) > 0 || (bydata[3] & 2) > 0) {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 3);
                                } else {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3);
                                }
                                if ((bydata[3] & 4) > 0) {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 2);
                                } else {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2);
                                }
                                if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                    BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                    CamaroLZCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                            }
                            if (bydata.length >= 5) {
                                if ((bydata[4] & 8) > 0) {
                                    CamaroLZCan.this.bSafetyBelt = true;
                                } else {
                                    CamaroLZCan.this.bSafetyBelt = false;
                                }
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(CamaroLZCan.TAG, "OnHandleCanAirCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 10) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                CamaroLZCan.this.mCarAirState.bAirOn = true;
                            } else {
                                CamaroLZCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CamaroLZCan.this.mCarAirState.bAcOn = true;
                            } else {
                                CamaroLZCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                CamaroLZCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                CamaroLZCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                CamaroLZCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                CamaroLZCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                CamaroLZCan.this.mCarAirState.bDualOn = true;
                            } else {
                                CamaroLZCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                CamaroLZCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                CamaroLZCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                CamaroLZCan.this.mCarAirState.bRearOn = true;
                            } else {
                                CamaroLZCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                CamaroLZCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                CamaroLZCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                CamaroLZCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                CamaroLZCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                CamaroLZCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                CamaroLZCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                CamaroLZCan.this.mCarAirState.bFanDirection = true;
                            } else {
                                CamaroLZCan.this.mCarAirState.bFanDirection = false;
                            }
                            CamaroLZCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            CamaroLZCan.this.mCarAirState.byMaxFunStrengthStall = 12;
                            CamaroLZCan.this.mCarAirState.m_byTempUnit = (bydata[7] >> 3) & 1;
                            setAirTemp(bydata[5] & 255, bydata[6] & 255);
                            if ((bydata[7] & 128) > 0) {
                                CamaroLZCan.this.mCarAirState.bAQSInCircle = true;
                            } else {
                                CamaroLZCan.this.mCarAirState.bAQSInCircle = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                CamaroLZCan.this.mCarAirState.bECOOn = true;
                            } else {
                                CamaroLZCan.this.mCarAirState.bECOOn = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                CamaroLZCan.this.mCarAirState.bFunStrengthAuto = true;
                            } else {
                                CamaroLZCan.this.mCarAirState.bFunStrengthAuto = false;
                            }
                            if ((bydata[7] & 16) > 0) {
                                CamaroLZCan.this.mCarAirState.bAcAuto = true;
                                CamaroLZCan.this.mCarAirState.bAcOn = true;
                            } else {
                                CamaroLZCan.this.mCarAirState.bAcAuto = false;
                            }
                            CamaroLZCan.this.mCarAirState.bLeftSeatHotLevel = (bydata[8] >> 4) & 15;
                            CamaroLZCan.this.mCarAirState.bRightSeatHotLevel = bydata[8] & 15;
                            boolean z = false;
                            for (int i = 0; i < 9; i++) {
                                if (bydata[i] != CamaroLZCan.mAirDataold[i]) {
                                    z = true;
                                }
                                CamaroLZCan.mAirDataold[i] = bydata[i];
                            }
                            if (z) {
                                CamaroLZCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, CamaroLZCan.this.mCarAirState);
                                CamaroLZCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:16:0x007e  */
                        public void setAirTemp(int iLeft, int iRight) {
                            String string;
                            String string2 = "";
                            if (iLeft == 0) {
                                string = CamaroLZCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft == 127) {
                                string = "";
                            } else if (iLeft == 255) {
                                string = CamaroLZCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (CamaroLZCan.this.mCarAirState.m_byTempUnit == 1) {
                                string = iLeft + "°F";
                            } else if (iLeft >= 30 && iLeft <= 64) {
                                string = (iLeft * 0.5f) + "°C";
                            } else if (iLeft < 1 || iLeft > 16) {
                                string = "";
                            } else {
                                string = (iLeft + 15) + "°C";
                            }
                            if (CamaroLZCan.this.mCarAirState.m_byTempUnit == 0) {
                                string = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, CamaroLZCan.this.mbTmpUnitC);
                            }
                            CamaroLZCan.this.mCarAirState.m_byLeftTemp = string;
                            if (iRight == 0) {
                                string2 = CamaroLZCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRight != 127) {
                                if (iRight == 255) {
                                    string2 = CamaroLZCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (CamaroLZCan.this.mCarAirState.m_byTempUnit == 1) {
                                    string2 = iRight + "°F";
                                } else if (iRight >= 30 && iRight <= 64) {
                                    string2 = (iRight * 0.5f) + "°C";
                                } else if (iRight >= 1 && iRight <= 16) {
                                    string2 = (iRight + 15) + "°C";
                                }
                            }
                            if (CamaroLZCan.this.mCarAirState.m_byTempUnit == 0) {
                                string2 = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, CamaroLZCan.this.mbTmpUnitC);
                            }
                            CamaroLZCan.this.mCarAirState.m_byRighTemp = string2;
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            if (bydata.length < 6) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                int i2 = bydata[i + 3] & 255;
                                if (i2 >= 0 && i2 <= 4) {
                                    BaseCan.m_stBackRadarInfo[i] = (byte) CamaroLZCan.this.iRadarArray[i2];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(CamaroLZCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata.length < 6) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                int i2 = bydata[i + 3] & 255;
                                if (i2 >= 0 && i2 <= 4) {
                                    BaseCan.m_stHeadRadarInfo[i] = (byte) CamaroLZCan.this.iRadarArray[i2];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(CamaroLZCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(CamaroLZCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & SupportMenu.USER_MASK;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = ((SupportMenu.USER_MASK - i) + 1) / EventUtils.CARTYPE_M650_LO;
                            } else {
                                iBIT_ON = BaseCan.BIT_ON(i / EventUtils.CARTYPE_M650_LO, 7);
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    BaseCan.sendBroadcastCanDataExtra(CamaroLZCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanVehicleControlSetCmd(byte[] bydata) {
                            Log.i(CamaroLZCan.TAG, "OnHandleCanVehicleControlSetCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 9) {
                                return;
                            }
                            if ((bydata[3] & 1) > 0) {
                                CamaroLZCan.m_stBasicInfo.bAutoModeAirEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bAutoModeAirEnable = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                CamaroLZCan.m_stBasicInfo.bAirSensorEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bAirSensorEnable = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                CamaroLZCan.m_stBasicInfo.bAiStartModeEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bAiStartModeEnable = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                CamaroLZCan.m_stBasicInfo.bAutoDefogFrontEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bAutoDefogFrontEnable = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                CamaroLZCan.m_stBasicInfo.bAutoDefogRearEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bAutoDefogRearEnable = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                CamaroLZCan.m_stBasicInfo.bAirZoneTempEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bAirZoneTempEnable = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CamaroLZCan.m_stBasicInfo.bRemoteStartAutoSeatHotEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bRemoteStartAutoSeatHotEnable = false;
                            }
                            if ((bydata[6] & 1) > 0) {
                                CamaroLZCan.m_stBasicInfo.bFindLightsSetEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bFindLightsSetEnable = false;
                            }
                            if ((bydata[6] & 2) > 0) {
                                CamaroLZCan.m_stBasicInfo.bLockHeadlightDelayEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bLockHeadlightDelayEnable = false;
                            }
                            if ((bydata[7] & 1) > 0) {
                                CamaroLZCan.m_stBasicInfo.bPreventAutoLockOpenDoorEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bPreventAutoLockOpenDoorEnable = false;
                            }
                            if ((bydata[7] & 2) > 0) {
                                CamaroLZCan.m_stBasicInfo.bAutoParkingUnlockEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bAutoParkingUnlockEnable = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                CamaroLZCan.m_stBasicInfo.bAutoLockAtStartEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bAutoLockAtStartEnable = false;
                            }
                            if ((bydata[7] & 8) > 0) {
                                CamaroLZCan.m_stBasicInfo.bLockoutDelayEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bLockoutDelayEnable = false;
                            }
                            if ((bydata[8] & 1) > 0) {
                                CamaroLZCan.m_stBasicInfo.bRemoteUnlockLightFeedbackEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bRemoteUnlockLightFeedbackEnable = false;
                            }
                            if ((bydata[8] & 2) > 0) {
                                CamaroLZCan.m_stBasicInfo.bRemoteDoorLightsHornEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bRemoteDoorLightsHornEnable = false;
                            }
                            if ((bydata[8] & 4) > 0) {
                                CamaroLZCan.m_stBasicInfo.bRemoteUnlockSetEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bRemoteUnlockSetEnable = false;
                            }
                            if ((bydata[8] & 8) > 0) {
                                CamaroLZCan.m_stBasicInfo.bBackCarAssistRadarEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bBackCarAssistRadarEnable = false;
                            }
                            if ((bydata[8] & 16) > 0) {
                                CamaroLZCan.m_stBasicInfo.bAfterReversingWipeEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bAfterReversingWipeEnable = false;
                            }
                            if ((bydata[8] & 32) > 0) {
                                CamaroLZCan.m_stBasicInfo.bRemoteCarWindowEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bRemoteCarWindowEnable = false;
                            }
                            if ((bydata[8] & 64) > 0) {
                                CamaroLZCan.m_stBasicInfo.bPassiveDoorUnlockEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bPassiveDoorUnlockEnable = false;
                            }
                            if ((bydata[8] & 128) > 0) {
                                CamaroLZCan.m_stBasicInfo.bRemoteLeftVehicleAlertEnable = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bRemoteLeftVehicleAlertEnable = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanCarStateInfoCmd(byte[] bydata) {
                            Log.i(CamaroLZCan.TAG, "OnHandleCanCarStateInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 9) {
                                return;
                            }
                            if ((bydata[3] & 1) > 0) {
                                CamaroLZCan.m_stBasicInfo.bAutoDefogFrontWindow = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bAutoDefogFrontWindow = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                CamaroLZCan.m_stBasicInfo.bAutoDefogRearWindow = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bAutoDefogRearWindow = false;
                            }
                            CamaroLZCan.m_stBasicInfo.iAirZoneTemp = (bydata[3] >> 2) & 3;
                            CamaroLZCan.m_stBasicInfo.iAirQualitySensor = (bydata[3] >> 4) & 3;
                            CamaroLZCan.m_stBasicInfo.iAutoModeAirSet = (bydata[3] >> 6) & 3;
                            CamaroLZCan.m_stBasicInfo.iAiStartModeSet = bydata[4] & 3;
                            if ((bydata[4] & 8) > 0) {
                                CamaroLZCan.m_stBasicInfo.bRemoteStartAutoSeatHot = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bRemoteStartAutoSeatHot = false;
                            }
                            if ((bydata[5] & 1) > 0) {
                                CamaroLZCan.m_stBasicInfo.bLockoutDelay = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bLockoutDelay = false;
                            }
                            CamaroLZCan.m_stBasicInfo.iAutoParkingUnlock = (bydata[5] >> 1) & 3;
                            if ((bydata[5] & 8) > 0) {
                                CamaroLZCan.m_stBasicInfo.bAutoLockAtStart = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bAutoLockAtStart = false;
                            }
                            if ((bydata[5] & 16) > 0) {
                                CamaroLZCan.m_stBasicInfo.bPreventAutoLockOpenDoor = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bPreventAutoLockOpenDoor = false;
                            }
                            CamaroLZCan.m_stBasicInfo.iLockHeadlightDelay = (bydata[5] >> 5) & 3;
                            if ((bydata[5] & 128) > 0) {
                                CamaroLZCan.m_stBasicInfo.bFindLightsSet = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bFindLightsSet = false;
                            }
                            if ((bydata[6] & 1) > 0) {
                                CamaroLZCan.m_stBasicInfo.bRemoteCarWindow = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bRemoteCarWindow = false;
                            }
                            if ((bydata[6] & 2) > 0) {
                                CamaroLZCan.m_stBasicInfo.bPassiveDoorUnlock = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bPassiveDoorUnlock = false;
                            }
                            if ((4 & bydata[6]) > 0) {
                                CamaroLZCan.m_stBasicInfo.bRemoteLeftVehicleAlert = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bRemoteLeftVehicleAlert = false;
                            }
                            if ((bydata[6] & 8) > 0) {
                                CamaroLZCan.m_stBasicInfo.bAfterReversingWipe = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bAfterReversingWipe = false;
                            }
                            if ((bydata[6] & 16) > 0) {
                                CamaroLZCan.m_stBasicInfo.bRemoteUnlockSet = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bRemoteUnlockSet = false;
                            }
                            CamaroLZCan.m_stBasicInfo.iRemoteDoorLightsHorn = 3 & (bydata[6] >> 5);
                            if ((bydata[6] & 128) > 0) {
                                CamaroLZCan.m_stBasicInfo.bRemoteUnlockLightFeedback = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bRemoteUnlockLightFeedback = false;
                            }
                            if ((bydata[7] & 1) > 0) {
                                CamaroLZCan.m_stBasicInfo.bBackCarAssistRadar = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bBackCarAssistRadar = false;
                            }
                            CamaroLZCan.m_stBasicInfo.iLanguage = bydata[8] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanOneStarStatusInfoCmd(byte[] bydata) {
                            Log.i(CamaroLZCan.TAG, "OnHandleCanOneStarStatusInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            CamaroLZCan.m_stBasicInfo.byOneStarStatus = bydata[3] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            if (CamaroLZCan.m_stBasicInfo.byOneStarStatus >= 1) {
                                EventUtils.startCanbusActivityPage(CamaroLZCan.this.mContext, "GM_ONE_STAR_INFO");
                            }
                        }

                        public void OnHandleCanMeterInfoCmd(byte[] bArr) {
                            Log.i(CamaroLZCan.TAG, "OnHandleCanMeterInfoCmd: " + EventUtils.bytesToHexString(bArr));
                            if (bArr.length < 15) {
                                return;
                            }
                            CamaroLZCan.this.iCarSpeed = bArr[4] & 255;
                            CamaroLZCan.this.byEngineSpeedH = (byte) (bArr[7] & 255);
                            CamaroLZCan.this.byEngineSpeedL = (byte) (bArr[8] & 255);
                            byte[] bArr2 = {(byte) CamaroLZCan.this.iCarSpeed, bArr[7], bArr[8]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr2);
                            CamaroLZCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            CamaroLZCan.m_stBasicInfo.iOilMile = ((bArr[5] & 255) * 256) + (bArr[6] & 255);
                            CamaroLZCan.m_stBasicInfo.iTotalMile = ((bArr[10] << 16) & 16711680) | ((bArr[11] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bArr[12] & 255);
                            if ((bArr[14] & 128) > 0) {
                                CamaroLZCan.m_stBasicInfo.bTempUnit = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bTempUnit = false;
                            }
                            if ((bArr[14] & 64) > 0) {
                                CamaroLZCan.m_stBasicInfo.bDistanceUnit = true;
                            } else {
                                CamaroLZCan.m_stBasicInfo.bDistanceUnit = false;
                            }
                            CamaroLZCan.m_stBasicInfo.iBatteryVoltage = bArr[13] & 255;
                            byte[] bArr3 = {(byte) ((CamaroLZCan.m_stBasicInfo.iEngineOilPressure >> 8) & 255), (byte) (CamaroLZCan.m_stBasicInfo.iEngineOilPressure & 255), (byte) CamaroLZCan.m_stBasicInfo.iEngineOilTemp, (byte) CamaroLZCan.m_stBasicInfo.iBatteryVoltage, (byte) CamaroLZCan.m_stBasicInfo.iCoolantTemp, (byte) ((CamaroLZCan.m_stBasicInfo.iOilMile >> 8) & 255), (byte) (CamaroLZCan.m_stBasicInfo.iOilMile & 255), CamaroLZCan.this.bSafetyBelt ? (byte) 1 : (byte) 0};
                            Intent intent2 = new Intent(EventUtils.CAN_CAR_METER_CAMARO_INFO);
                            intent2.putExtra("EventUtils.CAR_CAN_DATA", bArr3);
                            CamaroLZCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            CamaroLZCan.this.mCarAirState.m_OutSideTemp = bArr[9] & 255;
                            if (CamaroLZCan.this.mOutSideTempOld != CamaroLZCan.this.mCarAirState.m_OutSideTemp) {
                                CamaroLZCan.this.mOutSideTempOld = CamaroLZCan.this.mCarAirState.m_OutSideTemp;
                                String strLoadTempText = (bArr[14] & 128) > 0 ? String.format(Locale.US, "%.1f", Double.valueOf((((double) CamaroLZCan.this.mCarAirState.m_OutSideTemp) * 0.5d) - 40.0d)) + "°F" : EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), String.format(Locale.US, "%.1f", Double.valueOf((((double) CamaroLZCan.this.mCarAirState.m_OutSideTemp) * 0.5d) - 40.0d)) + "℃", CamaroLZCan.this.mbTmpUnitC);
                                Intent intent3 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent3.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                CamaroLZCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanDialInfoCmd(byte[] bArr) {
                            Log.i(CamaroLZCan.TAG, "OnHandleCanDialInfoCmd: " + EventUtils.bytesToHexString(bArr));
                            if (bArr.length < 10) {
                                return;
                            }
                            CamaroLZCan.m_stBasicInfo.iEngineOilPressure = ((bArr[3] & 255) * 256) + (bArr[4] & 255);
                            CamaroLZCan.m_stBasicInfo.iEngineOilTemp = bArr[5] & 255;
                            CamaroLZCan.m_stBasicInfo.iWaterTemp = bArr[6] & 255;
                            CamaroLZCan.m_stBasicInfo.iCoolantTemp = bArr[7] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            byte[] bArr2 = new byte[7];
                            bArr2[0] = bArr[3];
                            bArr2[1] = bArr[4];
                            bArr2[2] = bArr[5];
                            bArr2[3] = (byte) CamaroLZCan.m_stBasicInfo.iBatteryVoltage;
                            bArr2[4] = bArr[7];
                            bArr2[5] = (byte) ((CamaroLZCan.m_stBasicInfo.iOilMile >> 8) & 255);
                            bArr2[6] = (byte) (CamaroLZCan.m_stBasicInfo.iOilMile & 255);
                            bArr2[7] = CamaroLZCan.this.bSafetyBelt ? (byte) 1 : (byte) 0;
                            Intent intent = new Intent(EventUtils.CAN_CAR_METER_CAMARO_INFO);
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr2);
                            CamaroLZCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(CamaroLZCan.TAG, "strCanVer: " + str);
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

    public void sendQToCan(byte byCmd, byte byItem) {
        SendCmdLstToCanbus(new byte[]{-112, 2, byCmd, byItem});
    }

    public void sendLZAirKey(int key) {
        byte[] bArr = {-58, 2, 39, (byte) (key & 255)};
        SendCmdLstToCanbus(bArr);
        SystemClock.sleep(50L);
        bArr[3] = 0;
        SendCmdLstToCanbus(bArr);
    }

    public void OnRefreshCanAirInfo() {
        boolean z;
        Log.i(TAG, "OnRefreshCanAirInfo");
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
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvACAuto);
        if (this.mCarAirState.bAcAuto) {
            textView.setText("A");
        } else {
            textView.setText("");
        }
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
        if (this.bFunLevelOld != this.mCarAirState.bFunDirectLevel) {
            this.bFunLevelOld = this.mCarAirState.bFunDirectLevel;
            z = true;
        }
        if (this.bFunFootOld != this.mCarAirState.bFunDirectFoot) {
            this.bFunFootOld = this.mCarAirState.bFunDirectFoot;
            z = true;
        }
        Log.i(TAG, "OnRefreshCanAirInfo: bFunChange = " + z);
        if (z) {
            setAirWindModeAnimStart(0);
        }
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnECO, this.mCarAirState.bECOOn);
        setAirBtnColor(R.id.btnAQS, this.mCarAirState.bAQSInCircle);
        int i = this.mCarAirState.bLeftSeatHotLevel;
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.bLeftSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i == 1 || i == 2 || i == 3) {
            if (textView2 != null) {
                textView2.setText("" + i);
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            if (textView3 != null) {
                textView3.setText("" + i2);
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        setAirFanLevel(this.mCarAirState.byFunStrength);
    }

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (horizonSeekBar != null) {
            if (this.mCarAirState.bFunStrengthAuto) {
                horizonSeekBar.setDrawText("A");
            } else {
                horizonSeekBar.setDrawText("" + level);
            }
            horizonSeekBar.setProgress(level);
        }
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvFanLevel);
        if (textView != null) {
            if (this.mCarAirState.bFunStrengthAuto) {
                textView.setText("A");
            } else {
                textView.setText(Integer.toString(level));
            }
        }
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    public void OnStartActivity() {
        EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", "com.szchoiceway.canbus.Chevrolet.LZCamaroOnStarActivity");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onConfigurationChanged(Configuration newConfig) {
        Log.d(TAG, "onConfigurationChanged" + newConfig);
        if (newConfig.screenHeightDp != this.mConfiguration.screenHeightDp || newConfig.screenWidthDp != this.mConfiguration.screenWidthDp) {
            Log.d(TAG, "onConfigurationChanged" + newConfig);
            hideCarAirWnd();
            initCarAirWnd();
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
}
