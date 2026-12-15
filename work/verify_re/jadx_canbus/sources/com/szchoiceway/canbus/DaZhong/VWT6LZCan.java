package com.szchoiceway.canbus.DaZhong;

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
import java.io.UnsupportedEncodingException;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class VWT6LZCan extends BaseCan {
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_RADAR_INFO_CMD = 37;
    public static final byte CAN_SPEED_ENGINE_INFO_CMD = 65;
    public static final byte CAN_SPEED_INFO_CMD = 22;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 38;
    protected static final String TAG = "VWT6LZCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private static boolean bGolf7Enable = false;
    private static boolean mVWAirkeyState = true;
    public String btSong;
    private int iManIconMode;
    public int[] iRadarArray;
    private CYTVWClickEvent mCytVWClickEvt;
    private Handler mHandler;
    protected SysInforModule mModel;
    private boolean mRightLightOn;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public VWT6LZCan(Context context) {
        super(context);
        this.mModel = new SysInforModule();
        this.mCytVWClickEvt = new CYTVWClickEvent();
        this.btSong = "";
        this.mRightLightOn = false;
        this.iRadarArray = new int[11];
        this.iManIconMode = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.DaZhong.VWT6LZCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    byte[] bArr = (byte[]) msg.obj;
                    if (bArr == null) {
                        VWT6LZCan.this.refreshVWAirInfor();
                        return;
                    } else {
                        VWT6LZCan.this.refreshVWAirInfor(bArr);
                        VWT6LZCan.this.refreshVWAirInfor();
                        return;
                    }
                }
                if (i == 4097) {
                    Log.i(VWT6LZCan.TAG, "WHAT_AUTO_EXIT");
                    VWT6LZCan.this.hideCarAirWnd();
                    return;
                }
                if (i == 4099) {
                    VWT6LZCan.this.showCarAirWnd();
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    VWT6LZCan.this.mContext.sendBroadcast(intent);
                    VWT6LZCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != VWT6LZCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                VWT6LZCan.this.sendVWAirKey(7);
                VWT6LZCan.this.mHandler.removeMessages(VWT6LZCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                VWT6LZCan.this.mHandler.sendEmptyMessageDelayed(VWT6LZCan.WHAT_SEND_CAN_SYS_TIME_EVT, 10000L);
                if (VWT6LZCan.this.bFirstPowerOn) {
                    VWT6LZCan.this.bFirstPowerOn = false;
                    VWT6LZCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    VWT6LZCan.this.sendQToCan((byte) 22);
                    VWT6LZCan.this.sendQToCan((byte) 34);
                    VWT6LZCan.this.sendQToCan((byte) 35);
                    VWT6LZCan.this.sendQToCan((byte) 48);
                }
            }
        };
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 2;
        iArr[2] = 30;
        iArr[3] = 40;
        iArr[4] = 50;
        iArr[5] = 60;
        iArr[6] = 70;
        iArr[7] = 80;
        iArr[8] = 90;
        iArr[9] = 100;
        iArr[10] = 110;
        Log.i(TAG, "***VWT6LZCan****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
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
        this.mCarAirView = setCarAirWnd(R.layout.activity_air_vw_t6_seathot);
        initView();
    }

    private void initView() {
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnManIcon, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnRearLock, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub};
        for (int i = 0; i < 17; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mCytVWClickEvt);
            }
        }
        for (int i2 = 0; i2 < 6; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mCytVWClickEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    class CYTVWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        CYTVWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (VWT6LZCan.this.mBtnDelLongClick != null) {
                    VWT6LZCan.this.mBtnDelLongClick.exitThread();
                    VWT6LZCan.this.mBtnDelLongClick = null;
                }
                VWT6LZCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                VWT6LZCan.this.mBtnDelLongClick.setView(v, this, this);
                VWT6LZCan.this.mBtnDelLongClick.start();
                VWT6LZCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (VWT6LZCan.this.mBtnDelLongClick != null) {
                return VWT6LZCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(VWT6LZCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    VWT6LZCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    VWT6LZCan.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    VWT6LZCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    VWT6LZCan.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    VWT6LZCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    VWT6LZCan.this.sendVWAirKey(3);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    VWT6LZCan.this.sendVWAirKey(38);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    VWT6LZCan.this.sendVWAirKey(20);
                    VWT6LZCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    VWT6LZCan.this.sendVWAirKey(31);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    VWT6LZCan.this.sendVWAirKey(29);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    VWT6LZCan.this.sendVWAirKey(21);
                    VWT6LZCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    VWT6LZCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    VWT6LZCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    VWT6LZCan.this.sendVWAirKey(45);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    VWT6LZCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (VWT6LZCan.this.iManIconMode == 1) {
                        VWT6LZCan.this.iManIconMode = 2;
                        VWT6LZCan.this.sendVWAirKey(31);
                    } else if (VWT6LZCan.this.iManIconMode == 2) {
                        VWT6LZCan.this.iManIconMode = 0;
                        VWT6LZCan.this.sendVWAirKey(3);
                    } else {
                        VWT6LZCan.this.iManIconMode = 1;
                        VWT6LZCan.this.sendVWAirKey(29);
                    }
                    break;
                case R.id.btnPower /* -1609954624 */:
                    VWT6LZCan.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    VWT6LZCan.this.sendVWAirKey(4);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    VWT6LZCan.this.sendVWAirKey(37);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    VWT6LZCan.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    VWT6LZCan.this.sendVWAirKey(12);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    VWT6LZCan.this.sendVWAirKey(46);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    VWT6LZCan.this.sendVWAirKey(14);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    VWT6LZCan.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    VWT6LZCan.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    VWT6LZCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    VWT6LZCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    VWT6LZCan.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    VWT6LZCan.this.sendVWAirKey(12);
                    break;
            }
            return false;
        }
    }

    void sendVWAirKey(int key) {
        Log.i(TAG, "sendVWAirKey == " + key);
        sendCamryAirKey(key);
    }

    public void sendCamryAirKey(int key) {
        byte[] bArr = new byte[8];
        bArr[0] = 48;
        bArr[1] = 51;
        bArr[2] = 5;
        bArr[3] = (byte) (key & 255);
        bArr[4] = (byte) (mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[5] = 0;
        if (this.mCarType == 217) {
            bArr[6] = 7;
        }
        bArr[7] = -86;
        mVWAirkeyState = !mVWAirkeyState;
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                mApp.getEvtService().sendCanbusData(bArr);
                SystemClock.sleep(10L);
                mApp.getEvtService().sendCanbusData(bArr);
                SystemClock.sleep(10L);
                mApp.getEvtService().sendCanbusData(bArr);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        Log.i("sendCamryAirKey CYT", "" + EventUtils.bytesToHexString(bArr));
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        intentFilter.addAction(EventUtils.MCU_MSG_MUTE_STATE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.MCU_CAR_CANBUS_AIR_INFO);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction("com.szchoiceway.eventservice.navmode");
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
        public void onReceive(Context context, Intent intent) throws RemoteException {
            byte mainVolval;
            String action = intent.getAction();
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                VWT6LZCan.this.SendRadioInfo(1);
                return;
            }
            boolean zIsMuteOn = false;
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode = BaseCan.mApp.getEvtService().getValidMode();
                    if (validMode == 11 || validMode == 10) {
                        int validCurTrack = BaseCan.mApp.getEvtService().getValidCurTrack() + 1;
                        int validTotTrack = BaseCan.mApp.getEvtService().getValidTotTrack();
                        int secFromPosition = VWT6LZCan.this.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        int minFromPosition = VWT6LZCan.this.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        VWT6LZCan.this.getHourFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        byte[] bArr = {-61, 6, 0, 0, 0, 0, 0, 0};
                        bArr[2] = (byte) (((byte) validCurTrack) & 255);
                        bArr[3] = (byte) ((validCurTrack >> 8) & 255);
                        bArr[4] = (byte) (((byte) validTotTrack) & 255);
                        bArr[5] = (byte) ((validTotTrack >> 8) & 255);
                        bArr[6] = (byte) minFromPosition;
                        bArr[7] = (byte) secFromPosition;
                        VWT6LZCan.this.SendCmdLstToCanbus(bArr);
                        return;
                    }
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                Log.i(VWT6LZCan.TAG, "MCU_MSG_MAIL_VOL MCU_MSG_MAIL_VOL");
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        mainVolval = 0;
                    } else {
                        mainVolval = BaseCan.mApp.getEvtService().getMainVolval();
                        try {
                            zIsMuteOn = BaseCan.mApp.getEvtService().IsMuteOn();
                        } catch (RemoteException e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    }
                } catch (RemoteException e3) {
                    e = e3;
                    mainVolval = 0;
                }
                byte[] bArr2 = {-60, 1, 0};
                if (zIsMuteOn) {
                    bArr2[2] = (byte) BaseCan.BIT_ON(mainVolval, 7);
                } else {
                    bArr2[2] = mainVolval;
                }
                VWT6LZCan.this.SendCmdLstToCanbus(bArr2);
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                        int validMode2 = BaseCan.mApp.getEvtService().getValidMode();
                        Log.i(VWT6LZCan.TAG, "****iValidMode**** == " + validMode2);
                        VWT6LZCan.this.SendModeInfo(validMode2);
                        try {
                            Thread.sleep(200L);
                        } catch (InterruptedException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return;
                } catch (RemoteException e5) {
                    e5.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS)) {
                VWT6LZCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra != null) {
                    VWT6LZCan.this.mHandler.sendMessage(VWT6LZCan.this.mHandler.obtainMessage(4096, byteArrayExtra));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                VWT6LZCan.this.mBaseHandler.removeMessages(4097);
                VWT6LZCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(VWT6LZCan.TAG, "onReceive WHAT_SHOW_WND");
                VWT6LZCan.this.mHandler.sendEmptyMessage(4099);
            } else if (action.equals("android.intent.action.DATE_CHANGED")) {
                Log.i(VWT6LZCan.TAG, "onReceive Intent.ACTION_DATE_CHANGED");
            } else if (action.equals("android.intent.action.TIME_SET")) {
                Log.i(VWT6LZCan.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
            } else {
                action.equals(EventUtils.WND_IN_TOP_EVENT);
            }
        }
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {-64, 2, 0, 0};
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
            bArr[2] = 8;
            bArr[3] = 17;
        }
        SendCmdLstToCanbus(bArr);
        SendRadioInfo(iMode);
    }

    public void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte[] bArr = {Golf7CanService.CAN_GOLF7_TIMER_INFO, 4, 0, 0, 0, 0};
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            if (radioBand <= 2) {
                bArr[2] = (byte) (radioBand + 1);
                bArr[3] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[4] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[5] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            } else {
                if (radioBand == 3) {
                    bArr[2] = 17;
                } else {
                    bArr[2] = 18;
                }
                bArr[3] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[4] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[5] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            }
            SendCmdLstToCanbus(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendPhoneInfo(int iBtStatus) {
        if (bGolf7Enable) {
            return;
        }
        if (iBtStatus <= 3) {
            sendbnrPhoneInfor2("");
        }
        byte[] bArr = {-59, 2, 84, 0};
        if (iBtStatus < 3) {
            bArr[2] = 0;
            bArr[3] = 0;
        } else if (iBtStatus == 3) {
            bArr[3] = 48;
        } else if (iBtStatus == 4) {
            bArr[3] = 50;
        } else if (iBtStatus == 5) {
            bArr[3] = 49;
        } else if (iBtStatus == 6) {
            bArr[3] = 52;
        }
        SendCmdLstToCanbus(bArr);
    }

    public void sendbnrPhoneInfor2(String strphoneNum) {
        if (bGolf7Enable) {
            return;
        }
        int i = 0;
        if (this.mAirSupplierID == 14) {
            byte[] bArr = new byte[(strphoneNum.length() * 2) + 4];
            bArr[0] = -54;
            bArr[1] = (byte) ((strphoneNum.length() * 2) + 2);
            bArr[2] = 3;
            bArr[3] = 1;
            byte[] bArrChartoASCII = ChartoASCII(strphoneNum);
            while (i < bArrChartoASCII.length) {
                bArr[i + 4] = bArrChartoASCII[i];
                i++;
            }
            SendCmdLstToCanbus(bArr);
            return;
        }
        byte[] bArr2 = new byte[15];
        bArr2[0] = -54;
        bArr2[1] = 13;
        bArr2[2] = 3;
        bArr2[3] = 3;
        byte[] bytes = null;
        try {
            bytes = strphoneNum.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        while (i <= 10) {
            if (bytes != null && bytes.length > i) {
                bArr2[i + 4] = bytes[i];
            } else {
                bArr2[i + 4] = 32;
            }
            i++;
        }
        SendCmdLstToCanbus(bArr2);
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 2, 51, 0};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******2" + EventUtils.bytesToHexString(bArr));
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.DaZhong.VWT6LZCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    VWT6LZCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.DaZhong.VWT6LZCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                VWT6LZCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(VWT6LZCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            Log.i(VWT6LZCan.TAG, "***processCmd***: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[1];
                            if (b == 22) {
                                OnHandleCanSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 32) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b != 65) {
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
                                    case 37:
                                        OnHandleCanRadarInfoCmd(bydata);
                                        break;
                                    case 38:
                                        OnHandleCanWheelTrackCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanSpeedEngineInfoCmd(bydata);
                        }

                        public void OnHandleCanSpeedEngineInfoCmd(byte[] bydata) {
                            Log.i(VWT6LZCan.TAG, "OnHandleCanSpeedEngineInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            if (b == 1) {
                                if (bydata.length < 9) {
                                    return;
                                }
                                if ((bydata[8] & 32) > 0) {
                                    if (VWT6LZCan.this.mRightLightOn) {
                                        return;
                                    }
                                    VWT6LZCan.this.mRightLightOn = true;
                                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                    VWT6LZCan.this.mContext.sendBroadcast(intent);
                                    return;
                                }
                                VWT6LZCan.this.mRightLightOn = false;
                                Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                VWT6LZCan.this.mContext.sendBroadcast(intent2);
                                return;
                            }
                            if (b == 2 && bydata.length >= 7) {
                                VWT6LZCan.this.iCarSpeed = (((bydata[6] & 255) * 256) + (bydata[7] & 255)) / 100;
                                VWT6LZCan.this.byEngineSpeedH = bydata[4];
                                VWT6LZCan.this.byEngineSpeedL = bydata[5];
                                byte[] bArr = {(byte) VWT6LZCan.this.iCarSpeed, VWT6LZCan.this.byEngineSpeedH, VWT6LZCan.this.byEngineSpeedL};
                                Intent intent3 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent3.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                                VWT6LZCan.this.mContext.sendBroadcast(intent3);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(VWT6LZCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & SupportMenu.USER_MASK;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = (SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / EventUtils.CARTYPE_FORD_S_MAX;
                            } else {
                                iBIT_ON = BaseCan.BIT_ON(i / EventUtils.CARTYPE_FORD_S_MAX, 7);
                            }
                            BaseCan.sendBroadcastCanDataExtra(VWT6LZCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(VWT6LZCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b < VWT6LZCan.this.iRadarArray.length - 1) {
                                    BaseCan.m_stBackRadarInfo[i] = (byte) VWT6LZCan.this.iRadarArray[b];
                                } else {
                                    BaseCan.m_stBackRadarInfo[i] = (byte) VWT6LZCan.this.iRadarArray[0];
                                }
                            }
                            EventUtils.sendBroadcastRadar(VWT6LZCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, new byte[]{1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]});
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(VWT6LZCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b < VWT6LZCan.this.iRadarArray.length) {
                                    BaseCan.m_stHeadRadarInfo[i] = (byte) VWT6LZCan.this.iRadarArray[b];
                                } else {
                                    BaseCan.m_stHeadRadarInfo[i] = (byte) VWT6LZCan.this.iRadarArray[0];
                                }
                            }
                            EventUtils.sendBroadcastRadar(VWT6LZCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, new byte[]{1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]});
                        }

                        public void OnHandleCanSpeedInfoCmd(byte[] bydata) {
                            VWT6LZCan.this.iCarSpeed = ((bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) / 16;
                            byte[] bArr = {(byte) VWT6LZCan.this.iCarSpeed, VWT6LZCan.this.byEngineSpeedH, VWT6LZCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            VWT6LZCan.this.mContext.sendBroadcast(intent);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(VWT6LZCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(VWT6LZCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                        } else if (BaseCan.iCanCar_button == 8) {
                                            if (VWT6LZCan.this.isLunarSetting()) {
                                                BaseCan.g_byKeyVal = 116;
                                            } else {
                                                BaseCan.g_byKeyVal = 17;
                                            }
                                        } else if (BaseCan.iCanCar_button == 19) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 20) {
                                            BaseCan.g_byKeyVal = 3;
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
                            Log.i(VWT6LZCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                VWT6LZCan.this.sendBroadcastCanKeyExtra(VWT6LZCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(VWT6LZCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[4] & 32) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 2);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2);
                            }
                            if ((bydata[4] & 16) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 3);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3);
                            }
                            if ((bydata[4] & 8) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 4);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4);
                            }
                            if ((bydata[4] & 4) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 5);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5);
                            }
                            if ((bydata[4] & 2) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 6);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6);
                            }
                            if ((bydata[4] & 1) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 7);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                VWT6LZCan.this.mContext.sendBroadcast(intent);
                            }
                        }

                        public void OnHandleCanRadarInfoCmd(byte[] bydata) {
                            byte b = bydata[3];
                            byte b2 = bydata[3];
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            Log.i(VWT6LZCan.TAG, "OnHandleCanVersionCmd: " + EventUtils.bytesToHexString(bydata));
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(VWT6LZCan.TAG, "strCanVer: " + str);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshVWAirInfor(byte[] bydata) {
        boolean z;
        String string;
        boolean z2;
        if (bydata == null || bydata.length < 5) {
            return;
        }
        Log.i(TAG, "refreshVWAirInfor == " + EventUtils.bytesToHexString(bydata));
        int i = bydata[2] & 15;
        if (i >= 0 && i <= 7) {
            this.mCarAirState.byFunStrength = i;
        }
        if (i > 0) {
            this.mCarAirState.bAirOn = true;
            z = true;
        } else {
            this.mCarAirState.bAirOn = false;
            z = false;
        }
        String string2 = "";
        if (i == 0) {
            this.mCarAirState.m_byLeftTemp = "";
            this.mCarAirState.m_byRighTemp = "";
        }
        switch (((bydata[2] & 240) >> 4) & 255) {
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
        int i2 = bydata[0] & 255;
        if (!z || i2 < 16 || i2 == 255) {
            string = "";
        } else if (i2 == 16) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (i2 >= 80) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i3 = i2 * 5;
            string = Integer.toString(i3 / 10) + "." + Integer.toString(i3 % 10) + "°C";
        }
        this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        int i4 = bydata[1] & 255;
        if (z && i4 >= 16 && i4 != 255) {
            if (i4 == 16) {
                string2 = this.mContext.getString(R.string.lbl_lo);
            } else if (i4 >= 80) {
                string2 = this.mContext.getString(R.string.lbl_hi);
            } else {
                int i5 = i4 * 5;
                string2 = Integer.toString(i5 / 10) + "." + Integer.toString(i5 % 10) + "°C";
            }
        }
        this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
        if ((bydata[3] & 4) > 0) {
            this.mCarAirState.bRearLock = true;
        } else {
            this.mCarAirState.bRearLock = false;
        }
        this.mCarAirState.byLeftAQSLevel = bydata[3] & 3;
        this.mCarAirState.byRightAQSLevel = (bydata[3] >> 4) & 3;
        this.mCarAirState.byLeftColdLevel = (bydata[3] >> 2) & 3;
        this.mCarAirState.byRightColdLevel = (bydata[3] >> 6) & 3;
        if ((bydata[4] & 1) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
            z2 = false;
        } else {
            z2 = false;
            this.mCarAirState.bSmallAutoOn = false;
        }
        if ((bydata[4] & 2) > 0) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = z2;
        }
        if ((bydata[4] & 4) > 0) {
            this.mCarAirState.bDualOn = true;
        } else {
            this.mCarAirState.bDualOn = z2;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bAcMax = true;
        } else {
            this.mCarAirState.bAcMax = z2;
        }
        if ((bydata[4] & 128) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = z2;
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = z2;
        }
        int i6 = bydata[5] & 3;
        if (i6 == 1) {
            this.mCarAirState.bOutCircleOn = true;
        } else if (i6 != 2 && i6 == 3) {
            this.mCarAirState.bOutCircleOn = z2;
        } else {
            this.mCarAirState.bOutCircleOn = z2;
        }
        Log.i(TAG, "refreshVWAirInfor end == " + EventUtils.bytesToHexString(bydata));
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshVWAirInfor() {
        boolean z;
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
        setVWAirFanLvl(this.mCarAirState.byFunStrength);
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
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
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
        if (i2 != 0) {
            if ((i2 == 1 || i2 == 2 || i2 == 3) && textView2 != null) {
                textView2.setText(i2 + "");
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
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
    }

    private void setVWAirFanLvl(int level) {
        HorizonSeekBar horizonSeekBar;
        if (this.mCarAirView == null || (horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel)) == null) {
            return;
        }
        if (level < 0) {
            level = 0;
        }
        if (level > 8) {
            level = 8;
        }
        horizonSeekBar.setProgress(level);
        if (level >= 8 || this.mCarAirState.bSmallAutoOn) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
    }

    public static byte[] ChartoASCII(String s) {
        char[] charArray = s.toCharArray();
        byte[] bArr = new byte[s.length() * 2];
        for (int i = 0; i < charArray.length; i++) {
            int i2 = i * 2;
            bArr[i2] = (byte) ((charArray[i] >> '\b') & 255);
            bArr[i2 + 1] = (byte) (charArray[i] & 255);
        }
        Log.i(TAG, "ChartoASCII: " + EventUtils.bytesToHexString(bArr));
        return bArr;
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
