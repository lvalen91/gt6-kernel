package com.szchoiceway.canbus.BENZ;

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
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class TangduBenchiCan extends BaseCan {
    public static final byte CAN_BACK_RADAR_INFO_CMD_WT = 5;
    public static final byte CAN_BASIC_INFO_CMD_WT = 3;
    public static final byte CAN_CAR_AIR_INFO_CMD = 9;
    public static final byte CAN_CAR_SPEED_INFO_CMD_WT = 6;
    public static final byte CAN_KEY_CMD_WT = 2;
    public static final byte CAN_OUTSIDE_TEMP_CMD = 10;
    public static final byte CAN_SEAT_BELT_CMD_MACAN = 7;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD_WT = 8;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD_WT = 4;
    protected static final String TAG = "TangduBenchiCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_BT_STATUS_EVT = 4148;
    private static final int WHAT_SEND_CAN_MAIL_VOL_EVT = 4149;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    public int[] iRadarArray_WT;
    private Handler mHandler;
    protected SysInforModule mModel;
    private VWClickEvent mVWClickEvt;
    private static byte[] m_stBackRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stHeadRadarInfo = {-96, -96, -96, -96};
    private static byte[] mAirDataold = new byte[8];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public TangduBenchiCan(Context context) {
        super(context);
        this.mModel = new SysInforModule();
        this.mVWClickEvt = new VWClickEvent();
        this.iRadarArray_WT = new int[8];
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.TangduBenchiCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    TangduBenchiCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4099) {
                    TangduBenchiCan.this.showCarAirWnd();
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    TangduBenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    TangduBenchiCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i == TangduBenchiCan.WHAT_SEND_CAN_SYS_TIME_EVT && TangduBenchiCan.this.bFirstPowerOn) {
                    TangduBenchiCan.this.bFirstPowerOn = false;
                    TangduBenchiCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    TangduBenchiCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 48});
                    TangduBenchiCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 6});
                    TangduBenchiCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 7});
                    TangduBenchiCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 8});
                    TangduBenchiCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 9});
                    byte[] bArr = {-30, 1, 0};
                    if (TangduBenchiCan.this.mCarYear == 0) {
                        bArr[2] = 0;
                    } else {
                        bArr[2] = 1;
                    }
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                }
            }
        };
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_BT_STATUS_EVT, 1000L);
        int[] iArr = this.iRadarArray_WT;
        iArr[0] = 160;
        iArr[1] = 20;
        iArr[2] = 40;
        iArr[3] = 60;
        iArr[4] = 80;
        iArr[5] = 100;
        iArr[6] = 120;
        iArr[7] = 159;
        Log.i(TAG, "***TangduBenchiCan****");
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
        Log.i(TAG, "***processCmd***: " + EventUtils.bytesToHexString(byData));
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
                if (TangduBenchiCan.this.mBtnDelLongClick != null) {
                    TangduBenchiCan.this.mBtnDelLongClick.exitThread();
                    TangduBenchiCan.this.mBtnDelLongClick = null;
                }
                TangduBenchiCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                TangduBenchiCan.this.mBtnDelLongClick.setView(v, this, this);
                TangduBenchiCan.this.mBtnDelLongClick.start();
                TangduBenchiCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (TangduBenchiCan.this.mBtnDelLongClick != null) {
                return TangduBenchiCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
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
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    bArr[3] = 23;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    bArr[3] = 3;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    bArr[3] = 24;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    bArr[3] = 5;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[3] = 40;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    TangduBenchiCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[3] = 39;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    TangduBenchiCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[3] = 36;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[3] = 35;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    bArr[3] = 32;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    bArr[3] = 1;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    bArr[3] = 6;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[3] = 38;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[3] = 37;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            byte[] bArr = {-58, 2, -84, 1};
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[3] = 40;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[3] = 39;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[3] = 36;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[3] = 35;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[3] = 38;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[3] = 37;
                    TangduBenchiCan.this.SendCmdLstToCanbus(bArr);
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
                Log.i(TangduBenchiCan.TAG, "****VALID_MODE_INFOR_CHANGE****");
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL) || action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                TangduBenchiCan.this.mBaseHandler.removeMessages(4097);
                TangduBenchiCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(TangduBenchiCan.TAG, "onReceive WHAT_SHOW_WND");
                TangduBenchiCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT) || action.equals("com.szchoiceway.eventservice.navmode")) {
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                TangduBenchiCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                TangduBenchiCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                TangduBenchiCan.this.mHandler.sendEmptyMessage(4102);
            } else if (action.equals(EventUtils.HBCP_EVT_CONTACT_NUM)) {
                String stringExtra = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                Log.i(TangduBenchiCan.TAG, "ConTract num 0 = " + stringExtra);
                if (stringExtra == null) {
                    stringExtra = "";
                }
                Log.i(TangduBenchiCan.TAG, "ConTract num = " + stringExtra);
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.TangduBenchiCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    TangduBenchiCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.TangduBenchiCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                TangduBenchiCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(TangduBenchiCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b != 48) {
                                switch (b) {
                                    case 2:
                                        OnHandleCanKeyCmd_WT(bydata);
                                        break;
                                    case 3:
                                        OnHandleCanBasicStatusCmd_WT(bydata);
                                        break;
                                    case 4:
                                        OnHandleCanWheelTrackCmd_WT(bydata);
                                        break;
                                    case 5:
                                        OnHandleCanBackRadarInfoCmd_WT(bydata);
                                        break;
                                    case 6:
                                        OnHandleCanCarSpeedInfoCmd_WT(bydata);
                                        break;
                                    case 7:
                                        OnHandleCanSeatBeltInfoCmd(bydata);
                                        break;
                                    case 8:
                                        OnHandleCanCarEngineSpeedCmd_WT(bydata);
                                        break;
                                    case 9:
                                        OnHandleCanAirCmd(bydata);
                                        break;
                                    case 10:
                                        OnHandleCanOutsideTempCmd(bydata);
                                        break;
                                }
                            }
                            OnHandleCanVersionCmd(bydata);
                        }

                        public void OnHandleCanSeatBeltInfoCmd(byte[] bydata) {
                            Log.i(TangduBenchiCan.TAG, "OnHandleCanSeatBeltInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[3] & 255;
                            Intent intent = new Intent(EventUtils.CAN_BASIC_EVT);
                            intent.putExtra(EventUtils.CAR_BASIC_DATA, i);
                            TangduBenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanOutsideTempCmd(byte[] bydata) {
                            Log.i(TangduBenchiCan.TAG, "OnHandleCanOutsideTempCmd: " + EventUtils.bytesToHexString(bydata));
                            String strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), (((bydata[3] & 255) * 0.5f) - 40.0f) + "℃", TangduBenchiCan.this.mbTmpUnitC);
                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                            TangduBenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd_WT(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(TangduBenchiCan.TAG, "iCanCar_button WT == " + BaseCan.iCanCar_button);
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
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 4) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 6) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 8) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            BaseCan.g_byKeyVal = 2;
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
                            Log.i(TangduBenchiCan.TAG, "Can key Num WT== " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                TangduBenchiCan.this.sendBroadcastCanKeyExtra(TangduBenchiCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(TangduBenchiCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                TangduBenchiCan.this.mCarAirState.bAirOn = true;
                            } else {
                                TangduBenchiCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TangduBenchiCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                TangduBenchiCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TangduBenchiCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                TangduBenchiCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                TangduBenchiCan.this.mCarAirState.bRearOn = true;
                            } else {
                                TangduBenchiCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TangduBenchiCan.this.mCarAirState.bDualOn = false;
                            } else {
                                TangduBenchiCan.this.mCarAirState.bDualOn = true;
                            }
                            if ((bydata[3] & 4) > 0) {
                                TangduBenchiCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                TangduBenchiCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                TangduBenchiCan.this.mCarAirState.bAcOn = true;
                            } else {
                                TangduBenchiCan.this.mCarAirState.bAcOn = false;
                            }
                            switch ((bydata[4] >> 4) & 15) {
                                case 0:
                                    TangduBenchiCan.this.mCarAirState.bFunDirectHead = true;
                                    TangduBenchiCan.this.mCarAirState.bFunDirectLevel = true;
                                    TangduBenchiCan.this.mCarAirState.bFunDirectFoot = false;
                                    break;
                                case 1:
                                    TangduBenchiCan.this.mCarAirState.bFunDirectHead = true;
                                    TangduBenchiCan.this.mCarAirState.bFunDirectLevel = true;
                                    TangduBenchiCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 2:
                                    TangduBenchiCan.this.mCarAirState.bFunDirectHead = true;
                                    TangduBenchiCan.this.mCarAirState.bFunDirectLevel = false;
                                    TangduBenchiCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 3:
                                    TangduBenchiCan.this.mCarAirState.bFunDirectHead = false;
                                    TangduBenchiCan.this.mCarAirState.bFunDirectLevel = false;
                                    TangduBenchiCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 4:
                                    TangduBenchiCan.this.mCarAirState.bFunDirectHead = false;
                                    TangduBenchiCan.this.mCarAirState.bFunDirectLevel = true;
                                    TangduBenchiCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 5:
                                    TangduBenchiCan.this.mCarAirState.bFunDirectHead = false;
                                    TangduBenchiCan.this.mCarAirState.bFunDirectLevel = true;
                                    TangduBenchiCan.this.mCarAirState.bFunDirectFoot = false;
                                    break;
                                case 6:
                                    TangduBenchiCan.this.mCarAirState.bFunDirectHead = true;
                                    TangduBenchiCan.this.mCarAirState.bFunDirectLevel = false;
                                    TangduBenchiCan.this.mCarAirState.bFunDirectFoot = false;
                                    break;
                                default:
                                    TangduBenchiCan.this.mCarAirState.bFunDirectHead = false;
                                    TangduBenchiCan.this.mCarAirState.bFunDirectLevel = false;
                                    TangduBenchiCan.this.mCarAirState.bFunDirectFoot = false;
                                    break;
                            }
                            TangduBenchiCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            TangduBenchiCan.this.mCarAirState.byMaxFunStrengthStall = 5;
                            switchAirTemp(bydata[5] & 255, bydata[6] & 255, bydata[7] & 255, 0);
                            if (Arrays.equals(bydata, TangduBenchiCan.mAirDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 0, TangduBenchiCan.mAirDataold, 0, 8);
                            }
                            Log.i(TangduBenchiCan.TAG, "OnHandleCanAirCmd: " + z);
                            if (z) {
                                TangduBenchiCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TangduBenchiCan.this.mCarAirState);
                                TangduBenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String string;
                            String string2;
                            Log.i(TangduBenchiCan.TAG, "switchAirTemp:leftTemp " + leftTemp + " rightTemp  " + rightTemp + " rearLeftTemp  " + rearLeftTemp);
                            String string3 = "";
                            if (leftTemp == 0) {
                                string = TangduBenchiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 14) {
                                string = TangduBenchiCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (leftTemp <= 0 || leftTemp >= 14) ? "" : (leftTemp + 15) + "°C";
                            }
                            if (!TangduBenchiCan.this.tempEndWithF(string)) {
                                string = EventUtils.LoadTempText(TangduBenchiCan.this.mContext, string, TangduBenchiCan.this.mbTmpUnitC);
                            }
                            if (!TangduBenchiCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            TangduBenchiCan.this.mCarAirState.m_byLeftTemp = string;
                            Log.i(TangduBenchiCan.TAG, "switchAirTemp: " + TangduBenchiCan.this.mCarAirState.m_byLeftTemp + "mCarAirState.bAirOn  " + TangduBenchiCan.this.mCarAirState.bAirOn);
                            if (rightTemp == 0) {
                                string2 = TangduBenchiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 14) {
                                string2 = TangduBenchiCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = (rightTemp <= 0 || rightTemp >= 14) ? "" : (rightTemp + 15) + "°C";
                            }
                            if (!TangduBenchiCan.this.tempEndWithF(string2)) {
                                string2 = EventUtils.LoadTempText(TangduBenchiCan.this.mContext, string2, TangduBenchiCan.this.mbTmpUnitC);
                            }
                            if (!TangduBenchiCan.this.mCarAirState.bAirOn) {
                                string2 = "";
                            }
                            TangduBenchiCan.this.mCarAirState.m_byRighTemp = string2;
                            if (rearLeftTemp == 0) {
                                string3 = TangduBenchiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rearLeftTemp == 14) {
                                string3 = TangduBenchiCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (rearLeftTemp > 0 && rearLeftTemp < 14) {
                                string3 = (rearLeftTemp + 15) + "°C";
                            }
                            if (!TangduBenchiCan.this.tempEndWithF(string3)) {
                                string3 = EventUtils.LoadTempText(TangduBenchiCan.this.mContext, string3, TangduBenchiCan.this.mbTmpUnitC);
                            }
                            TangduBenchiCan.this.mCarAirState.m_byRearLeftTemp = string3;
                        }

                        public void OnHandleCanBasicStatusCmd_WT(byte[] bydata) {
                            Log.i(TangduBenchiCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 252);
                            if ((bydata[3] & 128) > 0) {
                                TangduBenchiCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                TangduBenchiCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TangduBenchiCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                TangduBenchiCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TangduBenchiCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                TangduBenchiCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                TangduBenchiCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                TangduBenchiCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TangduBenchiCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                TangduBenchiCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                TangduBenchiCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                TangduBenchiCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (TangduBenchiCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (TangduBenchiCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (TangduBenchiCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (TangduBenchiCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (TangduBenchiCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (TangduBenchiCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                TangduBenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd_WT(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(TangduBenchiCan.TAG, "OnHandleCanWheelTrackCmd_WT: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = bydata[3] & 255;
                            if (BaseCan.m_iWheelTrackData == 128) {
                                return;
                            }
                            int i = BaseCan.m_iWheelTrackData;
                            if (BaseCan.m_iWheelTrackData >= 0 && BaseCan.m_iWheelTrackData <= 127) {
                                iBIT_ON = BaseCan.BIT_ON((127 - BaseCan.m_iWheelTrackData) / 3, 7);
                                Log.i(TangduBenchiCan.TAG, "right ===  " + iBIT_ON);
                            } else if (BaseCan.m_iWheelTrackData < 247) {
                                iBIT_ON = (BaseCan.m_iWheelTrackData - 128) / 3;
                                Log.i(TangduBenchiCan.TAG, "left ===  " + iBIT_ON);
                            } else {
                                BaseCan.m_iWheelTrackData = 247;
                                iBIT_ON = (BaseCan.m_iWheelTrackData - 128) / 3;
                                Log.i(TangduBenchiCan.TAG, "left ===  " + iBIT_ON);
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(TangduBenchiCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd_WT(byte[] bydata) {
                            Log.i(TangduBenchiCan.TAG, "OnHandleCanBackRadarInfoCmd_WT: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] >= 0 && bydata[4] < 8) {
                                TangduBenchiCan.m_stHeadRadarInfo[0] = (byte) TangduBenchiCan.this.iRadarArray_WT[bydata[4]];
                                TangduBenchiCan.m_stHeadRadarInfo[1] = (byte) TangduBenchiCan.this.iRadarArray_WT[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] < 8) {
                                TangduBenchiCan.m_stHeadRadarInfo[2] = (byte) TangduBenchiCan.this.iRadarArray_WT[bydata[5]];
                                TangduBenchiCan.m_stHeadRadarInfo[3] = (byte) TangduBenchiCan.this.iRadarArray_WT[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] < 8) {
                                TangduBenchiCan.m_stBackRadarInfo[0] = (byte) TangduBenchiCan.this.iRadarArray_WT[bydata[6]];
                                TangduBenchiCan.m_stBackRadarInfo[1] = (byte) TangduBenchiCan.this.iRadarArray_WT[bydata[6]];
                            }
                            if (bydata[7] >= 0 && bydata[7] < 8) {
                                TangduBenchiCan.m_stBackRadarInfo[2] = (byte) TangduBenchiCan.this.iRadarArray_WT[bydata[7]];
                                TangduBenchiCan.m_stBackRadarInfo[3] = (byte) TangduBenchiCan.this.iRadarArray_WT[bydata[7]];
                            }
                            byte[] bArr = {1, TangduBenchiCan.m_stHeadRadarInfo[0], TangduBenchiCan.m_stHeadRadarInfo[1], TangduBenchiCan.m_stHeadRadarInfo[2], TangduBenchiCan.m_stHeadRadarInfo[3], TangduBenchiCan.m_stBackRadarInfo[0], TangduBenchiCan.m_stBackRadarInfo[1], TangduBenchiCan.m_stBackRadarInfo[2], TangduBenchiCan.m_stBackRadarInfo[3]};
                            if ((bydata[3] & 1) <= 0 || BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(TangduBenchiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd_WT(byte[] lpCmdData) {
                            TangduBenchiCan.this.iCarSpeed = lpCmdData[3] & 255;
                            if (TangduBenchiCan.this.byEngineSpeedH == 0 && TangduBenchiCan.this.byEngineSpeedL == 0) {
                                TangduBenchiCan.this.iCarSpeed = 0;
                            }
                            byte[] bArr = {(byte) TangduBenchiCan.this.iCarSpeed, TangduBenchiCan.this.byEngineSpeedH, TangduBenchiCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TangduBenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd_WT(byte[] bydata) {
                            int i = (bydata[3] & 255) * 64;
                            TangduBenchiCan.this.byEngineSpeedH = (byte) ((i >> 8) & 255);
                            TangduBenchiCan.this.byEngineSpeedL = (byte) (i & 255);
                            if (i > 8000) {
                                TangduBenchiCan.this.byEngineSpeedH = (byte) 0;
                                TangduBenchiCan.this.byEngineSpeedL = (byte) 0;
                            }
                            if (TangduBenchiCan.this.byEngineSpeedH == 0 && TangduBenchiCan.this.byEngineSpeedL == 0) {
                                TangduBenchiCan.this.iCarSpeed = 0;
                            }
                            byte[] bArr = {(byte) TangduBenchiCan.this.iCarSpeed, TangduBenchiCan.this.byEngineSpeedH, TangduBenchiCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TangduBenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(TangduBenchiCan.TAG, "strCanVer: " + str);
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
        setAirFanLevel(this.mCarAirState.byFunStrength);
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
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        int i = this.mCarAirState.byLeftAQSLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.byLeftAQSLevel > 0);
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i != 0) {
            if ((i == 1 || i == 2 || i == 3) && textView != null) {
                textView.setText(i + "");
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = this.mCarAirState.byRightAQSLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.byRightAQSLevel > 0);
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
        return !TextUtils.isEmpty(strTemp) && (strTemp.endsWith("F") || strTemp.endsWith("f") || strTemp.endsWith("Ｆ") || strTemp.endsWith("ｆ") || strTemp.endsWith("℉"));
    }
}
