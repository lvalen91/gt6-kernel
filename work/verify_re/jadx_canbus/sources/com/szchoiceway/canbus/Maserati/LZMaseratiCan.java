package com.szchoiceway.canbus.Maserati;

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
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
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
public class LZMaseratiCan extends BaseCan {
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
    protected static final String TAG = "LZMaseratiCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_OPEN_AMP_EVT = 4149;
    private static final int WHAT_RZC_ATMOSPHERE_EVT = 4150;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private static byte[] mAirDataold = new byte[12];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private int iLeftMode;
    public int[] iRadarArray;
    private Handler mHandler;
    private LZClickEvent mLZClickEvt;
    protected SysInforModule mModel;
    private int mOldTrack;
    public int mOutSideTempOld;
    byte oldByte3;
    byte oldByte7;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public LZMaseratiCan(Context context) {
        super(context);
        this.mModel = new SysInforModule();
        this.iRadarArray = new int[5];
        this.mOldTrack = -1;
        this.mOutSideTempOld = -1;
        this.mLZClickEvt = new LZClickEvent();
        this.iLeftMode = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Maserati.LZMaseratiCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    LZMaseratiCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4097) {
                    Log.i(LZMaseratiCan.TAG, "WHAT_AUTO_EXIT");
                    LZMaseratiCan.this.hideCarAirWnd();
                    return;
                }
                if (i == 4099) {
                    LZMaseratiCan.this.showCarAirWnd();
                    return;
                }
                if (i == LZMaseratiCan.WHAT_RZC_ATMOSPHERE_EVT) {
                    byte[] bArr = (byte[]) msg.obj;
                    if (bArr == null) {
                        return;
                    }
                    LZMaseratiCan.this.OnHandleCanAtmosphereInfoCmd(bArr);
                    return;
                }
                if (i != LZMaseratiCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    if (i != LZMaseratiCan.WHAT_SEND_ARM_SYS_TIME_EVT) {
                        return;
                    }
                    LZMaseratiCan.this.sendSysRTCTimerToCan();
                    LZMaseratiCan.this.mHandler.removeMessages(LZMaseratiCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                    return;
                }
                if (LZMaseratiCan.this.bFirstPowerOn) {
                    LZMaseratiCan.this.bFirstPowerOn = false;
                    LZMaseratiCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    LZMaseratiCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 127});
                    LZMaseratiCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 3});
                }
            }
        };
        this.oldByte7 = (byte) -1;
        this.oldByte3 = (byte) -1;
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 2;
        iArr[2] = 30;
        iArr[3] = 60;
        iArr[4] = 110;
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
        Log.i(TAG, "***LZMaseratiCan****");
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
        this.mCarAirView = setCarAirWnd(R.layout.activity_air_quattroporte);
        initView();
    }

    private void initView() {
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnExitRearAir, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnRearAir, R.id.btnFWndDefrostSub, R.id.btnFanMidSub, R.id.btnFanDownSub, R.id.btnManIconSub, R.id.btnAutoLeft, R.id.btnAutoRight, R.id.btnFullLeft, R.id.btnFullRight, R.id.btnRearLock, R.id.btnMONO};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 28; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mLZClickEvt);
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mLZClickEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    class LZClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            return false;
        }

        LZClickEvent() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(LZMaseratiCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    LZMaseratiCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnAutoLeft /* -1609955029 */:
                    LZMaseratiCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnAutoRight /* -1609955025 */:
                    LZMaseratiCan.this.sendVWAirKey(11);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    LZMaseratiCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    LZMaseratiCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnFWndDefrostSub /* -1609954826 */:
                    LZMaseratiCan.this.sendVWAirKey(19);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    LZMaseratiCan.this.sendVWAirKey(12);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    LZMaseratiCan.this.sendVWAirKey(5);
                    LZMaseratiCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    LZMaseratiCan.this.sendVWAirKey(15);
                    break;
                case R.id.btnFanDownSub /* -1609954816 */:
                    LZMaseratiCan.this.sendVWAirKey(18);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    LZMaseratiCan.this.sendVWAirKey(14);
                    break;
                case R.id.btnFanMidSub /* -1609954814 */:
                    LZMaseratiCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    LZMaseratiCan.this.sendVWAirKey(6);
                    LZMaseratiCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    LZMaseratiCan.this.sendVWAirKey(1);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    LZMaseratiCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnMONO /* -1609954715 */:
                    LZMaseratiCan.this.sendVWAirKey(7);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (LZMaseratiCan.this.iLeftMode == 1) {
                        LZMaseratiCan.this.iLeftMode = 2;
                        LZMaseratiCan.this.sendVWAirKey(15);
                    } else if (LZMaseratiCan.this.iLeftMode == 2) {
                        LZMaseratiCan.this.iLeftMode = 0;
                        LZMaseratiCan.this.sendVWAirKey(16);
                    } else {
                        LZMaseratiCan.this.iLeftMode = 1;
                        LZMaseratiCan.this.sendVWAirKey(14);
                    }
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    LZMaseratiCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    LZMaseratiCan.this.sendVWAirKey(20);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    LZMaseratiCan.this.sendVWAirKey(3);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    LZMaseratiCan.this.sendVWAirKey(4);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            int id = v.getId();
            if (id == R.id.btnFanAdd) {
                LZMaseratiCan.this.sendVWAirKey(5);
                return false;
            }
            if (id != R.id.btnFanSub) {
                return false;
            }
            LZMaseratiCan.this.sendVWAirKey(6);
            return false;
        }
    }

    public void sendVWAirKey(int key) {
        Log.i(TAG, "sendVWAirKey key = " + key);
        SendCmdLstToCanbus(new byte[]{-58, 2, 14, (byte) (key & 255)});
        SystemClock.sleep(100L);
        SendCmdLstToCanbus(new byte[]{-58, 2, 14, 0});
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.MCU_MSG_MUTE_STATE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.DATE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_RZC_ATMOSPHERE_INFO");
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
            byte[] byteArrayExtra;
            String action = intent.getAction();
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                LZMaseratiCan.this.SendRadioInfo(1);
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
                        LZMaseratiCan.this.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        LZMaseratiCan.this.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        LZMaseratiCan.this.getHourFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        byte[] bArr = {-64, 5, 0, 0, 0, 0, 0};
                        bArr[2] = 8;
                        bArr[3] = (byte) (((byte) validCurTrack) & 255);
                        if (LZMaseratiCan.this.mOldTrack != validCurTrack) {
                            LZMaseratiCan.this.mOldTrack = validCurTrack;
                            LZMaseratiCan.this.SendCmdLstToCanbus(bArr);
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
                    if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                        int validMode2 = BaseCan.mApp.getEvtService().getValidMode();
                        Log.i(LZMaseratiCan.TAG, "****iValidMode**** == " + validMode2);
                        LZMaseratiCan.this.SendModeInfo(validMode2);
                        try {
                            Thread.sleep(200L);
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                    }
                    return;
                } catch (RemoteException e3) {
                    e3.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS)) {
                LZMaseratiCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                LZMaseratiCan.this.mHandler.sendEmptyMessage(4102);
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                LZMaseratiCan.this.mBaseHandler.removeMessages(4097);
                LZMaseratiCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(LZMaseratiCan.TAG, "onReceive WHAT_SHOW_WND");
                LZMaseratiCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals("android.intent.action.DATE_CHANGED")) {
                Log.i(LZMaseratiCan.TAG, "onReceive Intent.ACTION_DATE_CHANGED");
                LZMaseratiCan.this.mHandler.sendEmptyMessageDelayed(LZMaseratiCan.WHAT_SEND_ARM_SYS_TIME_EVT, 0L);
            } else if (action.equals("android.intent.action.TIME_SET")) {
                Log.i(LZMaseratiCan.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
                LZMaseratiCan.this.mHandler.sendEmptyMessageDelayed(LZMaseratiCan.WHAT_SEND_ARM_SYS_TIME_EVT, 0L);
            } else {
                if (!action.equals("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_RZC_ATMOSPHERE_INFO") || (byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA)) == null) {
                    return;
                }
                Log.i(LZMaseratiCan.TAG, "onReceive MCU_CAR_RZC_ATMOSPHERE_INFO :" + EventUtils.bytesToHexString(byteArrayExtra));
                LZMaseratiCan.this.mHandler.sendMessage(LZMaseratiCan.this.mHandler.obtainMessage(LZMaseratiCan.WHAT_RZC_ATMOSPHERE_EVT, byteArrayExtra));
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

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Maserati.LZMaseratiCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    LZMaseratiCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Maserati.LZMaseratiCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                LZMaseratiCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(LZMaseratiCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            Log.i(LZMaseratiCan.TAG, "***processCmd***: " + EventUtils.bytesToHexString(bydata));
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
                                return;
                            }
                            if (b != 127) {
                                switch (b) {
                                    case 55:
                                        OnHandleCanCarMilInfoCmd(bydata);
                                        break;
                                    case 56:
                                        OnHandleCanCarStateInfoCmd(bydata);
                                        break;
                                    case 57:
                                        OnHandleCanCarMaintenInfoCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanVersionCmd(bydata);
                        }

                        public void OnHandleCanCarMaintenInfoCmd(byte[] bydata) {
                            Log.i(LZMaseratiCan.TAG, "OnHandleCanCarMaintenInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 6) {
                                return;
                            }
                            LZMaseratiCan.m_stBasicInfo.bServiceCycle = (((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255)) + "";
                            LZMaseratiCan.m_stBasicInfo.bMaintenanceDays = bydata[5];
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanCarStateInfoCmd(byte[] bydata) {
                            Log.i(LZMaseratiCan.TAG, "OnHandleCanCarStateInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            LZMaseratiCan.m_stBasicInfo.bSpeedLimit = bydata[3];
                            if ((bydata[4] & 128) > 0) {
                                LZMaseratiCan.m_stBasicInfo.bSpeedLimitActivation = true;
                            } else {
                                LZMaseratiCan.m_stBasicInfo.bSpeedLimitActivation = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                LZMaseratiCan.m_stBasicInfo.bTempUnit = true;
                            } else {
                                LZMaseratiCan.m_stBasicInfo.bTempUnit = false;
                            }
                            LZMaseratiCan.m_stBasicInfo.bConsumptionUnit = 3 & (bydata[4] >> 4);
                            LZMaseratiCan.m_stBasicInfo.bInstrumentPanelBuzzerVolume = bydata[4] & 15;
                            if ((bydata[5] & 128) > 0) {
                                LZMaseratiCan.m_stBasicInfo.bAutomaticDoorLocking = true;
                            } else {
                                LZMaseratiCan.m_stBasicInfo.bAutomaticDoorLocking = false;
                            }
                            if ((bydata[5] & 64) > 0) {
                                LZMaseratiCan.m_stBasicInfo.bIndependentUnlockingOfDriverDoor = true;
                            } else {
                                LZMaseratiCan.m_stBasicInfo.bIndependentUnlockingOfDriverDoor = false;
                            }
                            if ((bydata[5] & 32) > 0) {
                                LZMaseratiCan.m_stBasicInfo.bIndependentTrunkLidUnlocking = true;
                            } else {
                                LZMaseratiCan.m_stBasicInfo.bIndependentTrunkLidUnlocking = false;
                            }
                            if ((bydata[5] & 16) > 0) {
                                LZMaseratiCan.m_stBasicInfo.bStop_goParkingSensorsActivation = true;
                            } else {
                                LZMaseratiCan.m_stBasicInfo.bStop_goParkingSensorsActivation = false;
                            }
                            if ((8 & bydata[5]) > 0) {
                                LZMaseratiCan.m_stBasicInfo.bEasyEntryActivation = true;
                            } else {
                                LZMaseratiCan.m_stBasicInfo.bEasyEntryActivation = false;
                            }
                            if ((4 & bydata[5]) > 0) {
                                LZMaseratiCan.m_stBasicInfo.bDayRunningLightActivation = true;
                            } else {
                                LZMaseratiCan.m_stBasicInfo.bDayRunningLightActivation = false;
                            }
                            if ((bydata[5] & 2) > 0) {
                                LZMaseratiCan.m_stBasicInfo.bDistanceUnit = false;
                            } else {
                                LZMaseratiCan.m_stBasicInfo.bDistanceUnit = true;
                            }
                            LZMaseratiCan.m_stBasicInfo.bTwilightSensorSensitivity = bydata[6] & 15;
                            LZMaseratiCan.m_stBasicInfo.bLanguage = bydata[7];
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanCarMilInfoCmd(byte[] bydata) {
                            Log.i(LZMaseratiCan.TAG, "OnHandleCanCarMilInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 17) {
                                return;
                            }
                            LZMaseratiCan.m_stBasicInfo.bMilA_Hour = bydata[3];
                            LZMaseratiCan.m_stBasicInfo.bMilA_Min = bydata[4];
                            LZMaseratiCan.m_stBasicInfo.iMilA_Average_Speed = bydata[5] & 255;
                            LZMaseratiCan.m_stBasicInfo.bMilA_Average_Travel_Distance = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[6] & 255) << 8) | (bydata[7] & 255)) * 0.1f));
                            LZMaseratiCan.m_stBasicInfo.bMilA_Average_Fuel_Consumption = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[8] & 255) << 8) | (bydata[9] & 255)) * 0.1f));
                            LZMaseratiCan.m_stBasicInfo.bMilB_Hour = bydata[10];
                            LZMaseratiCan.m_stBasicInfo.bMilB_Min = bydata[11];
                            LZMaseratiCan.m_stBasicInfo.iMilB_Average_Speed = bydata[12] & 255;
                            LZMaseratiCan.m_stBasicInfo.bMilB_Average_Travel_Distance = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[13] & 255) << 8) | (bydata[14] & 255)) * 0.1f));
                            LZMaseratiCan.m_stBasicInfo.bMilB_Average_Fuel_Consumption = String.format(Locale.US, "%.1f", Float.valueOf(((bydata[16] & 255) | ((bydata[15] & 255) << 8)) * 0.1f));
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanCarMeterInfoCmd(byte[] bydata) {
                            Log.i(LZMaseratiCan.TAG, "OnHandleCanCarMeterInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 14) {
                                return;
                            }
                            LZMaseratiCan.this.iCarSpeed = bydata[4] & 255;
                            LZMaseratiCan.this.byEngineSpeedH = (byte) (bydata[7] & 255);
                            LZMaseratiCan.this.byEngineSpeedL = (byte) (bydata[8] & 255);
                            int i = 0;
                            byte[] bArr = {(byte) LZMaseratiCan.this.iCarSpeed, LZMaseratiCan.this.byEngineSpeedH, LZMaseratiCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            LZMaseratiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            LZMaseratiCan.m_stBasicInfo.bDrivingRange = (((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255)) + "";
                            Log.i(LZMaseratiCan.TAG, "OnHandleCanCarMeterInfoCmd:bDrivingRange== " + LZMaseratiCan.m_stBasicInfo.bDrivingRange);
                            Log.i(LZMaseratiCan.TAG, "OnHandleCanCarMeterInfoCmd:bDrivingRange== " + Integer.toHexString((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK));
                            LZMaseratiCan.m_stBasicInfo.bTotalDistance = (((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ((bydata[10] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bydata[11] << 16) & 16711680) | (bydata[13] & 255)) + "";
                            Log.i(LZMaseratiCan.TAG, "OnHandleCanCarMeterInfoCmd:bTotalDistance== " + LZMaseratiCan.m_stBasicInfo.bTotalDistance);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            LZMaseratiCan.this.mCarAirState.m_OutSideTemp = bydata[9] & 255;
                            if (LZMaseratiCan.this.mOutSideTempOld != LZMaseratiCan.this.mCarAirState.m_OutSideTemp) {
                                LZMaseratiCan.this.mOutSideTempOld = LZMaseratiCan.this.mCarAirState.m_OutSideTemp;
                                String strLoadTempText = EventUtils.LoadTempText(LZMaseratiCan.this.mContext, String.format(Locale.CHINA, "%.1f°C", Double.valueOf((((double) LZMaseratiCan.this.mCarAirState.m_OutSideTemp) * 0.5d) - 40.0d)), LZMaseratiCan.this.mCarAirState.m_byTempUnit == 0);
                                Intent intent2 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent2.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                LZMaseratiCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                            if ((bydata[3] & 32) > 0) {
                                i = 128;
                                Log.i(LZMaseratiCan.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(LZMaseratiCan.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent3 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent3.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                            LZMaseratiCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String string;
                            String string2;
                            Log.i(LZMaseratiCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                LZMaseratiCan.this.mCarAirState.bAirOn = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                LZMaseratiCan.this.mCarAirState.bAcOn = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                LZMaseratiCan.this.mCarAirState.bOutCircleOn = false;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bOutCircleOn = true;
                            }
                            if ((bydata[3] & 16) > 0) {
                                LZMaseratiCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                LZMaseratiCan.this.mCarAirState.bDualOn = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                LZMaseratiCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                LZMaseratiCan.this.mCarAirState.bRearLock = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                LZMaseratiCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                LZMaseratiCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                LZMaseratiCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                LZMaseratiCan.this.mCarAirState.bLeftAuto = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bLeftAuto = false;
                            }
                            LZMaseratiCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            LZMaseratiCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            int i = bydata[5] & 255;
                            if (i == 0) {
                                string = LZMaseratiCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string = i != 255 ? ((bydata[5] & 255) * 0.5f) + "°C" : LZMaseratiCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            LZMaseratiCan.this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, LZMaseratiCan.this.mCarAirState.m_byTempUnit == 0);
                            int i2 = bydata[6] & 255;
                            if (i2 == 0) {
                                string2 = LZMaseratiCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = i2 != 255 ? ((bydata[6] & 255) * 0.5f) + "°C" : LZMaseratiCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            LZMaseratiCan.this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, LZMaseratiCan.this.mCarAirState.m_byTempUnit == 0);
                            Log.i(LZMaseratiCan.TAG, "OnHandleCanAirCmd: " + LZMaseratiCan.this.mCarAirState.m_byRighTemp);
                            if ((bydata[7] & 128) > 0) {
                                LZMaseratiCan.this.mCarAirState.bLeftFULL = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bLeftFULL = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                LZMaseratiCan.this.mCarAirState.bRightFULL = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bRightFULL = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                LZMaseratiCan.this.mCarAirState.bAQSInCircle = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bAQSInCircle = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                LZMaseratiCan.this.mCarAirState.bRearOn = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[7] & 2) > 0) {
                                LZMaseratiCan.this.mCarAirState.bMONO = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bMONO = false;
                            }
                            if ((bydata[9] & 128) > 0) {
                                LZMaseratiCan.this.mCarAirState.bFunDirectHead_Right = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bFunDirectHead_Right = false;
                            }
                            if ((bydata[9] & 64) > 0) {
                                LZMaseratiCan.this.mCarAirState.bFunDirectLevel_Right = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bFunDirectLevel_Right = false;
                            }
                            if ((bydata[9] & 32) > 0) {
                                LZMaseratiCan.this.mCarAirState.bFunDirectFoot_Right = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bFunDirectFoot_Right = false;
                            }
                            if ((bydata[9] & 16) > 0) {
                                LZMaseratiCan.this.mCarAirState.bRightAuto = true;
                            } else {
                                LZMaseratiCan.this.mCarAirState.bRightAuto = false;
                            }
                            boolean z = false;
                            for (int i3 = 0; i3 < 10; i3++) {
                                if (bydata[i3] != LZMaseratiCan.mAirDataold[i3]) {
                                    z = true;
                                }
                                LZMaseratiCan.mAirDataold[i3] = bydata[i3];
                            }
                            Log.i(LZMaseratiCan.TAG, "OnHandleCanAirCmd: " + z);
                            if (z) {
                                LZMaseratiCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, LZMaseratiCan.this.mCarAirState);
                                LZMaseratiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmdCyt(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(LZMaseratiCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            int i = BaseCan.m_iWheelTrackData & 2047;
                            if ((bydata[3] & 1) > 0) {
                                iBIT_ON = BaseCan.BIT_ON(i / 12, 7);
                            } else {
                                iBIT_ON = i / 12;
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(LZMaseratiCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(LZMaseratiCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                        } else if (BaseCan.iCanCar_button == 25) {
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
                            Log.i(LZMaseratiCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                LZMaseratiCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(LZMaseratiCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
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
                                LZMaseratiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanRearRadarInfoCmd(byte[] bydata) {
                            Log.i(LZMaseratiCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0 || b > 4) {
                                    BaseCan.m_stBackRadarInfo[i] = -96;
                                } else {
                                    BaseCan.m_stBackRadarInfo[i] = (byte) LZMaseratiCan.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(LZMaseratiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    Log.i(LZMaseratiCan.TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bArr));
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(LZMaseratiCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0 || b > 4) {
                                    BaseCan.m_stHeadRadarInfo[i] = -96;
                                } else {
                                    BaseCan.m_stHeadRadarInfo[i] = (byte) LZMaseratiCan.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(LZMaseratiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    Log.i(LZMaseratiCan.TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bArr));
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            Log.i(LZMaseratiCan.TAG, "OnHandleCanVersionCmd: " + EventUtils.bytesToHexString(bydata));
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

    public void OnHandleCanAtmosphereInfoCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanAtmosphereInfoCmd: " + EventUtils.bytesToHexString(bydata));
        int i = bydata[2] & 255;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 143) {
                        String str = new String(bydata, 3, bydata.length - 4);
                        Log.i(TAG, "OnHandleCanAtmosphereInfoCmd: strVer = " + str);
                        m_stBasicInfo.iEdition = str;
                    }
                } else {
                    if (bydata.length < 7) {
                        return;
                    }
                    m_stBasicInfo.iSoundSensorSensitivity = 7 & (bydata[3] >> 4);
                    m_stBasicInfo.iMode2Color = bydata[4] & 255;
                    if (m_stBasicInfo.iMode2Color == 2) {
                        m_stBasicInfo.iBreatheMode = bydata[5] & 255;
                    } else if (m_stBasicInfo.iMode2Color == 3) {
                        m_stBasicInfo.iBurstMode = bydata[5] & 255;
                    } else {
                        m_stBasicInfo.iCometTailMode = bydata[5] & 255;
                    }
                    m_stBasicInfo.iSpeed = bydata[6] & 255;
                }
            } else if (bydata.length < 10) {
                return;
            } else {
                m_stBasicInfo.iColorLevel = bydata[4] & 255;
            }
        } else {
            if (bydata.length < 6) {
                return;
            }
            m_stBasicInfo.bLightPower = ((bydata[3] >> 6) & 3) == 1;
            m_stBasicInfo.iLightPower = (bydata[3] >> 6) & 3;
            m_stBasicInfo.iBrightness = bydata[4] & 255;
        }
        EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
    }

    public void sendQToCan(byte byItem, byte byItemArgument) {
        byte[] bArr = {-112, 2, 51, 0};
        bArr[2] = byItem;
        bArr[3] = byItemArgument;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******2" + EventUtils.bytesToHexString(bArr));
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
        boolean z2 = true;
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
        Log.i(TAG, "OnRefreshCanAirInfo: bFunFootRightOld = " + this.bFunFootRightOld);
        Log.i(TAG, "OnRefreshCanAirInfo: bFunDirectFoot_Right = " + this.mCarAirState.bFunDirectFoot_Right);
        if (this.bFunFootRightOld != this.mCarAirState.bFunDirectFoot_Right) {
            this.bFunFootRightOld = this.mCarAirState.bFunDirectFoot_Right;
        } else {
            z2 = z;
        }
        Log.i(TAG, "OnRefreshCanAirInfo: bFunChange = " + z2);
        if (z2) {
            setAirWindModeAnimStart(0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnMONO, this.mCarAirState.bMONO);
        setAirBtnColor(R.id.btnAutoLeft, this.mCarAirState.bLeftAuto);
        setAirBtnColor(R.id.btnAutoRight, this.mCarAirState.bRightAuto);
        setAirBtnColor(R.id.btnFullLeft, this.mCarAirState.bLeftFULL);
        setAirBtnColor(R.id.btnFullRight, this.mCarAirState.bRightFULL);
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
}
