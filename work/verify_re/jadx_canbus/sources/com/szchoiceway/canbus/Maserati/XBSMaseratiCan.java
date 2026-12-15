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
import android.os.UserHandle;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.view.GPSMonitor;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Calendar;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class XBSMaseratiCan extends BaseCan {
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_AIR_INFO_CMD = 33;
    public static final byte CAN_CAR_AMP_INFO_CMD = 23;
    public static final byte CAN_CAR_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_CAR_REAR_RADAR_INFO_CMD = 34;
    public static final byte CAN_CAR_STATE_INFO_CMD = 64;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_MAINTEN_INFO_CMD = 57;
    public static final byte CAN_METER_INFO_CMD = 40;
    public static final byte CAN_MIL_INFO_CMD = 82;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 41;
    private static final int MSG_REFRESH_COMPASS = 4167;
    protected static final String TAG = "XBSMaseratiCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private static byte[] mAirDataold = new byte[12];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private int iLeftMode;
    public int[] iRadarArray;
    private GPSMonitor mGPSMonitor;
    private Handler mHandler;
    protected SysInforModule mModel;
    private int mOldTrack;
    public int mOutSideTempOld;
    private XBSClickEvent mXBSClickEvt;
    byte oldByte3;
    byte oldByte7;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public XBSMaseratiCan(Context context) {
        super(context);
        this.mModel = new SysInforModule();
        this.iRadarArray = new int[7];
        this.mOldTrack = -1;
        this.mOutSideTempOld = -1;
        this.mXBSClickEvt = new XBSClickEvent();
        this.iLeftMode = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Maserati.XBSMaseratiCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    XBSMaseratiCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4097) {
                    Log.i(XBSMaseratiCan.TAG, "WHAT_AUTO_EXIT");
                    XBSMaseratiCan.this.hideCarAirWnd();
                    return;
                }
                if (i == 4099) {
                    XBSMaseratiCan.this.showCarAirWnd();
                    return;
                }
                if (i != XBSMaseratiCan.MSG_REFRESH_COMPASS) {
                    if (i != XBSMaseratiCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                        if (i != XBSMaseratiCan.WHAT_SEND_ARM_SYS_TIME_EVT) {
                            return;
                        }
                        XBSMaseratiCan.this.sendSysRTCTimerToCan();
                        XBSMaseratiCan.this.mHandler.removeMessages(XBSMaseratiCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                        XBSMaseratiCan.this.mHandler.sendEmptyMessageDelayed(XBSMaseratiCan.WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
                        XBSMaseratiCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 1, 1});
                        return;
                    }
                    if (XBSMaseratiCan.this.bFirstPowerOn) {
                        XBSMaseratiCan.this.bFirstPowerOn = false;
                        XBSMaseratiCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                        XBSMaseratiCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 48});
                        XBSMaseratiCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 23});
                        XBSMaseratiCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 33});
                        XBSMaseratiCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 64});
                        XBSMaseratiCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 82});
                        return;
                    }
                    return;
                }
                double dDoubleValue = ((Double) msg.obj).doubleValue();
                byte[] bArr = {-55, 2, 0, 0};
                if (dDoubleValue <= 15.0d || dDoubleValue >= 345.0d) {
                    bArr[2] = 0;
                } else if (dDoubleValue > 15.0d && dDoubleValue < 75.0d) {
                    bArr[2] = 8;
                } else if (dDoubleValue >= 75.0d && dDoubleValue <= 105.0d) {
                    bArr[2] = 16;
                } else if (dDoubleValue > 105.0d && dDoubleValue < 165.0d) {
                    bArr[2] = 24;
                } else if (dDoubleValue >= 165.0d && dDoubleValue <= 195.0d) {
                    bArr[2] = 32;
                } else if (dDoubleValue > 195.0d && dDoubleValue < 255.0d) {
                    bArr[2] = 40;
                } else if (dDoubleValue >= 255.0d && dDoubleValue <= 285.0d) {
                    bArr[2] = 48;
                } else if (dDoubleValue <= 285.0d || dDoubleValue >= 345.0d) {
                    bArr[2] = 64;
                } else {
                    bArr[2] = 56;
                }
                XBSMaseratiCan.this.SendCmdLstToCanbus(bArr);
                removeMessages(XBSMaseratiCan.MSG_REFRESH_COMPASS);
                Message messageObtainMessage = obtainMessage();
                messageObtainMessage.what = XBSMaseratiCan.MSG_REFRESH_COMPASS;
                messageObtainMessage.obj = Double.valueOf(dDoubleValue);
                sendMessageDelayed(messageObtainMessage, 5000L);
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
        iArr[3] = 30;
        iArr[4] = 50;
        iArr[5] = 70;
        iArr[6] = 110;
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
        GPSMonitors gPSMonitors = new GPSMonitors();
        this.mGPSMonitor = gPSMonitors;
        gPSMonitors.GPSMonitor(this.mContext);
        Log.i(TAG, "***XBSMaseratiCan****");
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
        this.mCarAirView = setCarAirWnd(R.layout.activity_air_maserati_gt_xbs);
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
                viewFindViewById.setOnClickListener(this.mXBSClickEvt);
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mXBSClickEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    class XBSClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            return false;
        }

        XBSClickEvent() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(XBSMaseratiCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    XBSMaseratiCan.this.sendVWAirKey(1);
                    break;
                case R.id.btnAutoLeft /* -1609955029 */:
                    XBSMaseratiCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnAutoRight /* -1609955025 */:
                    XBSMaseratiCan.this.sendVWAirKey(32);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    XBSMaseratiCan.this.sendVWAirKey(3);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    XBSMaseratiCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    XBSMaseratiCan.this.sendVWAirKey(11);
                    break;
                case R.id.btnFWndDefrostSub /* -1609954826 */:
                    XBSMaseratiCan.this.sendVWAirKey(35);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    XBSMaseratiCan.this.sendVWAirKey(12);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    XBSMaseratiCan.this.sendVWAirKey(6);
                    XBSMaseratiCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    XBSMaseratiCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnFanDownSub /* -1609954816 */:
                    XBSMaseratiCan.this.sendVWAirKey(34);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    XBSMaseratiCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnFanMidSub /* -1609954814 */:
                    XBSMaseratiCan.this.sendVWAirKey(33);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    XBSMaseratiCan.this.sendVWAirKey(7);
                    XBSMaseratiCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    XBSMaseratiCan.this.sendVWAirKey(4);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    XBSMaseratiCan.this.sendVWAirKey(5);
                    break;
                case R.id.btnMONO /* -1609954715 */:
                    XBSMaseratiCan.this.sendVWAirKey(25);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    XBSMaseratiCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    XBSMaseratiCan.this.sendVWAirKey(14);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    XBSMaseratiCan.this.sendVWAirKey(38);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    XBSMaseratiCan.this.sendVWAirKey(20);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    XBSMaseratiCan.this.sendVWAirKey(21);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            int id = v.getId();
            if (id == R.id.btnFanAdd) {
                XBSMaseratiCan.this.sendVWAirKey(6);
                return false;
            }
            if (id != R.id.btnFanSub) {
                return false;
            }
            XBSMaseratiCan.this.sendVWAirKey(7);
            return false;
        }
    }

    public void sendVWAirKey(int key) {
        Log.i(TAG, "sendVWAirKey key = " + key);
        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 1, (byte) (key & 255)});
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
                XBSMaseratiCan.this.SendRadioInfo(1);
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
                        int validTotTrack = BaseCan.mApp.getEvtService().getValidTotTrack();
                        int secFromPosition = XBSMaseratiCan.this.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        int minFromPosition = XBSMaseratiCan.this.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        XBSMaseratiCan.this.getHourFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        byte[] bArr = {-64, 8, 8, 19, 0, 0, 0, 0, 0, 0};
                        bArr[4] = (byte) (validCurTrack & 255);
                        bArr[5] = (byte) ((validCurTrack >> 8) & 255);
                        bArr[6] = (byte) (validTotTrack & 255);
                        bArr[7] = (byte) ((validTotTrack >> 8) & 255);
                        bArr[8] = (byte) minFromPosition;
                        bArr[9] = (byte) secFromPosition;
                        XBSMaseratiCan.this.SendCmdLstToCanbus(bArr);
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
                    Log.i(XBSMaseratiCan.TAG, "****iValidMode**** == " + validMode2);
                    XBSMaseratiCan.this.SendModeInfo(validMode2);
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS)) {
                XBSMaseratiCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                XBSMaseratiCan.this.mHandler.sendEmptyMessage(4102);
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                XBSMaseratiCan.this.mBaseHandler.removeMessages(4097);
                XBSMaseratiCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(XBSMaseratiCan.TAG, "onReceive WHAT_SHOW_WND");
                XBSMaseratiCan.this.mHandler.sendEmptyMessage(4099);
            } else if (action.equals("android.intent.action.DATE_CHANGED")) {
                Log.i(XBSMaseratiCan.TAG, "onReceive Intent.ACTION_DATE_CHANGED");
                XBSMaseratiCan.this.mHandler.sendEmptyMessageDelayed(XBSMaseratiCan.WHAT_SEND_ARM_SYS_TIME_EVT, 0L);
            } else if (action.equals("android.intent.action.TIME_SET")) {
                Log.i(XBSMaseratiCan.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
                XBSMaseratiCan.this.mHandler.sendEmptyMessageDelayed(XBSMaseratiCan.WHAT_SEND_ARM_SYS_TIME_EVT, 0L);
            }
        }
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {-64, 8, 0, 0, 0, 0, 0, 0, 0, 0};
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
            bArr[3] = 16;
        } else {
            bArr[2] = 7;
            bArr[3] = 48;
        }
        SendCmdLstToCanbus(bArr);
        SendRadioInfo(iMode);
    }

    public void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte[] bArr = {-64, 8, 1, 1, 0, 0, 0, 0, 0, 0};
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            if (radioBand <= 2) {
                if (radioBand == 2) {
                    bArr[4] = 0;
                } else {
                    bArr[4] = (byte) (radioBand + 1);
                }
                bArr[5] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[6] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[7] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            } else {
                bArr[4] = 16;
                bArr[5] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[6] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[7] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            }
            SendCmdLstToCanbus(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Maserati.XBSMaseratiCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    XBSMaseratiCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Maserati.XBSMaseratiCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                XBSMaseratiCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(XBSMaseratiCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            Log.i(XBSMaseratiCan.TAG, "***processCmd***: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[1];
                            if (b == 23) {
                                OnHandleCarAMPInfoCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 57) {
                                OnHandleCanCarMaintenInfoCmd(bydata);
                                return;
                            }
                            if (b == 64) {
                                OnHandleCanCarStateInfoCmd(bydata);
                                return;
                            }
                            if (b == 82) {
                                OnHandleCanCarMilInfoCmd(bydata);
                                return;
                            }
                            if (b == 40) {
                                OnHandleCanCarMeterInfoCmd(bydata);
                                return;
                            }
                            if (b != 41) {
                                switch (b) {
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        OnHandleCanAirCmd(bydata);
                                        break;
                                    case 34:
                                        OnHandleCanRearRadarInfoCmd(bydata);
                                        break;
                                    case 35:
                                        OnHandleCanFrontRadarInfoCmd(bydata);
                                        break;
                                    case 36:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanWheelTrackCmd(bydata);
                        }

                        public void OnHandleCarAMPInfoCmd(byte[] bydata) {
                            Log.i(XBSMaseratiCan.TAG, "OnHandleAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 11) {
                                return;
                            }
                            XBSMaseratiCan.m_stBasicInfo.bVOLUME = bydata[4] & 255;
                            XBSMaseratiCan.m_stBasicInfo.bFAD = bydata[5] & 255;
                            XBSMaseratiCan.m_stBasicInfo.bBAL = bydata[6] & 255;
                            XBSMaseratiCan.m_stBasicInfo.bBASS = bydata[7] & 255;
                            XBSMaseratiCan.m_stBasicInfo.bTREBLE = bydata[8] & 255;
                            XBSMaseratiCan.m_stBasicInfo.bMIDDLE = bydata[9] & 255;
                            XBSMaseratiCan.m_stBasicInfo.bSpeedCompensatedVolume = bydata[10] & 15;
                            if ((bydata[10] & 128) > 0) {
                                XBSMaseratiCan.m_stBasicInfo.bAmplifier = true;
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bAmplifier = false;
                            }
                            if ((bydata[10] & 64) > 0) {
                                XBSMaseratiCan.m_stBasicInfo.bSurroundVolume = 1;
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bSurroundVolume = 0;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanCarMaintenInfoCmd(byte[] bydata) {
                            Log.i(XBSMaseratiCan.TAG, "OnHandleCanCarMaintenInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 6) {
                                return;
                            }
                            XBSMaseratiCan.m_stBasicInfo.bServiceCycle = (((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255)) + "";
                            XBSMaseratiCan.m_stBasicInfo.bMaintenanceDays = bydata[5];
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanCarStateInfoCmd(byte[] bydata) {
                            Log.i(XBSMaseratiCan.TAG, "OnHandleCanCarStateInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            XBSMaseratiCan.m_stBasicInfo.bLanguage = bydata[3];
                            if ((bydata[4] & 16) > 0) {
                                XBSMaseratiCan.m_stBasicInfo.bTempUnit = true;
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bTempUnit = false;
                            }
                            XBSMaseratiCan.m_stBasicInfo.bConsumptionUnit = bydata[4] & 15;
                            if ((bydata[5] & 128) > 0) {
                                XBSMaseratiCan.m_stBasicInfo.bAutomaticDoorLocking = true;
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bAutomaticDoorLocking = false;
                            }
                            if ((bydata[5] & 64) > 0) {
                                XBSMaseratiCan.m_stBasicInfo.bIndependentUnlockingOfDriverDoor = true;
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bIndependentUnlockingOfDriverDoor = false;
                            }
                            if ((bydata[5] & 32) > 0) {
                                XBSMaseratiCan.m_stBasicInfo.bIndependentTrunkLidUnlocking = true;
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bIndependentTrunkLidUnlocking = false;
                            }
                            if ((bydata[5] & 16) > 0) {
                                XBSMaseratiCan.m_stBasicInfo.bInfoRepetitionOninstrumentpanel_Radio = true;
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bInfoRepetitionOninstrumentpanel_Radio = false;
                            }
                            if ((8 & bydata[5]) > 0) {
                                XBSMaseratiCan.m_stBasicInfo.bInfoRepetitionOninstrumentpanel_Telephone = true;
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bInfoRepetitionOninstrumentpanel_Telephone = false;
                            }
                            if ((4 & bydata[5]) > 0) {
                                XBSMaseratiCan.m_stBasicInfo.bInfoRepetitionOninstrumentpanel_Navigation = true;
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bInfoRepetitionOninstrumentpanel_Navigation = false;
                            }
                            XBSMaseratiCan.m_stBasicInfo.bTwilightSensorSensitivity = bydata[5] & 3;
                            if ((bydata[7] & 128) > 0) {
                                XBSMaseratiCan.m_stBasicInfo.bStop_goParkingSensorsActivation = true;
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bStop_goParkingSensorsActivation = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                XBSMaseratiCan.m_stBasicInfo.bDayRunningLightActivation = true;
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bDayRunningLightActivation = false;
                            }
                            XBSMaseratiCan.m_stBasicInfo.bSpeedLimit = bydata[6];
                            if ((bydata[7] & 32) > 0) {
                                XBSMaseratiCan.m_stBasicInfo.bSpeedLimitActivation = true;
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bSpeedLimitActivation = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanCarMilInfoCmd(byte[] bydata) {
                            Log.i(XBSMaseratiCan.TAG, "OnHandleCanCarMilInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 24) {
                                return;
                            }
                            int i = (((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255)) & 16383;
                            int i2 = (bydata[3] >> 6) & 3;
                            if (i == 16383) {
                                XBSMaseratiCan.m_stBasicInfo.bDrivingRange = "--";
                            } else if (i2 == 1) {
                                XBSMaseratiCan.m_stBasicInfo.bDrivingRange = i + " mile";
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bDrivingRange = i + " km";
                            }
                            Log.i(XBSMaseratiCan.TAG, "OnHandleCanCarMilInfoCmd:bDrivingRange== " + XBSMaseratiCan.m_stBasicInfo.bDrivingRange);
                            int i3 = (((bydata[5] & 63) << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bydata[6] << 16) & 16711680) | ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            int i4 = (bydata[5] >> 6) & 3;
                            if (i3 == 1073741823) {
                                XBSMaseratiCan.m_stBasicInfo.bTotalDistance = "--";
                            } else if (i4 == 1) {
                                XBSMaseratiCan.m_stBasicInfo.bTotalDistance = i3 + " mile";
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bTotalDistance = i3 + " km";
                            }
                            Log.i(XBSMaseratiCan.TAG, "OnHandleCanCarMilInfoCmd:bTotalDistance== " + XBSMaseratiCan.m_stBasicInfo.bTotalDistance);
                            int i5 = (((bydata[9] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[10] & 255)) & 16383;
                            int i6 = (bydata[9] >> 6) & 3;
                            if (i5 == 16383) {
                                XBSMaseratiCan.m_stBasicInfo.bMilA_Average_Travel_Distance = "--";
                            } else if (i6 == 1) {
                                XBSMaseratiCan.m_stBasicInfo.bMilA_Average_Travel_Distance = i5 + " mile";
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bMilA_Average_Travel_Distance = i5 + " km";
                            }
                            int i7 = (((bydata[11] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[12] & 255)) & 16383;
                            int i8 = (bydata[11] >> 6) & 3;
                            if (i7 == 16383) {
                                XBSMaseratiCan.m_stBasicInfo.bMilA_Average_Fuel_Consumption = "--";
                            } else if (i8 == 1) {
                                XBSMaseratiCan.m_stBasicInfo.bMilA_Average_Fuel_Consumption = String.format(Locale.US, "%.1f km/L", Float.valueOf(i7 * 0.1f));
                            } else if (i8 == 2) {
                                XBSMaseratiCan.m_stBasicInfo.bMilA_Average_Fuel_Consumption = String.format(Locale.US, "%.1f MPG", Float.valueOf(i7 * 0.1f));
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bMilA_Average_Fuel_Consumption = String.format(Locale.US, "%.1f L/100km", Float.valueOf(i7 * 0.1f));
                            }
                            XBSMaseratiCan.m_stBasicInfo.iMilA_Average_Speed = ((bydata[13] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[14] & 255);
                            XBSMaseratiCan.m_stBasicInfo.iMilA_Time = ((bydata[15] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[16] & 255);
                            int i9 = (((bydata[17] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[18] & 255)) & 16383;
                            int i10 = (bydata[17] >> 6) & 3;
                            if (i9 == 16383) {
                                XBSMaseratiCan.m_stBasicInfo.bMilB_Average_Travel_Distance = "--";
                            } else if (i10 == 1) {
                                XBSMaseratiCan.m_stBasicInfo.bMilB_Average_Travel_Distance = i9 + " mile";
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bMilB_Average_Travel_Distance = i9 + " km";
                            }
                            int i11 = (((bydata[19] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[20] & 255)) & 16383;
                            int i12 = (bydata[19] >> 6) & 3;
                            if (i11 == 16383) {
                                XBSMaseratiCan.m_stBasicInfo.bMilB_Average_Fuel_Consumption = "--";
                            } else if (i12 == 1) {
                                XBSMaseratiCan.m_stBasicInfo.bMilB_Average_Fuel_Consumption = String.format(Locale.US, "%.1f km/L", Float.valueOf(i11 * 0.1f));
                            } else if (i12 == 2) {
                                XBSMaseratiCan.m_stBasicInfo.bMilB_Average_Fuel_Consumption = String.format(Locale.US, "%.1f MPG", Float.valueOf(i11 * 0.1f));
                            } else {
                                XBSMaseratiCan.m_stBasicInfo.bMilB_Average_Fuel_Consumption = String.format(Locale.US, "%.1f L/100km", Float.valueOf(i11 * 0.1f));
                            }
                            XBSMaseratiCan.m_stBasicInfo.iMilB_Average_Speed = ((bydata[21] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[22] & 255);
                            XBSMaseratiCan.m_stBasicInfo.iMilB_Time = (bydata[24] & 255) | ((bydata[23] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanCarMeterInfoCmd(byte[] bydata) {
                            Log.i(XBSMaseratiCan.TAG, "OnHandleCanCarMeterInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 6) {
                                return;
                            }
                            XBSMaseratiCan.this.iCarSpeed = ((bydata[4] & 255) * 256) + (bydata[3] & 255);
                            XBSMaseratiCan.this.byEngineSpeedH = (byte) (bydata[6] & 255);
                            XBSMaseratiCan.this.byEngineSpeedL = (byte) (bydata[5] & 255);
                            byte[] bArr = {(byte) XBSMaseratiCan.this.iCarSpeed, XBSMaseratiCan.this.byEngineSpeedH, XBSMaseratiCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            XBSMaseratiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String string;
                            String string2;
                            Log.i(XBSMaseratiCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bAirOn = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bAcOn = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bLeftAuto = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bLeftAuto = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bRightAuto = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bRightAuto = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bDualOn = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bAQSInCircle = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bAQSInCircle = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bRearLock = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            XBSMaseratiCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            XBSMaseratiCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            int i = bydata[5] & 255;
                            if (i == 0) {
                                string = XBSMaseratiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (i == 255) {
                                string = XBSMaseratiCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = XBSMaseratiCan.this.mCarAirState.m_byTempUnit == 1 ? (bydata[5] & 255) + "°F" : ((bydata[5] & 255) * 0.5f) + "°C";
                            }
                            if (XBSMaseratiCan.this.mCarAirState.m_byTempUnit == 0) {
                                string = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, XBSMaseratiCan.this.mbTmpUnitC);
                            }
                            XBSMaseratiCan.this.mCarAirState.m_byLeftTemp = string;
                            int i2 = bydata[6] & 255;
                            if (i2 == 0) {
                                string2 = XBSMaseratiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (i2 == 255) {
                                string2 = XBSMaseratiCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = XBSMaseratiCan.this.mCarAirState.m_byTempUnit == 1 ? (bydata[6] & 255) + "°F" : ((bydata[6] & 255) * 0.5f) + "°C";
                            }
                            if (XBSMaseratiCan.this.mCarAirState.m_byTempUnit == 0) {
                                string2 = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, XBSMaseratiCan.this.mbTmpUnitC);
                            }
                            XBSMaseratiCan.this.mCarAirState.m_byRighTemp = string2;
                            Log.i(XBSMaseratiCan.TAG, "OnHandleCanAirCmd: " + XBSMaseratiCan.this.mCarAirState.m_byRighTemp);
                            if ((bydata[7] & 128) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bRearOn = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[7] & 16) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bMONO = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bMONO = false;
                            }
                            if ((bydata[9] & 128) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bFunDirectHead_Right = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bFunDirectHead_Right = false;
                            }
                            if ((bydata[9] & 64) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bFunDirectLevel_Right = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bFunDirectLevel_Right = false;
                            }
                            if ((bydata[9] & 32) > 0) {
                                XBSMaseratiCan.this.mCarAirState.bFunDirectFoot_Right = true;
                            } else {
                                XBSMaseratiCan.this.mCarAirState.bFunDirectFoot_Right = false;
                            }
                            boolean z = false;
                            for (int i3 = 0; i3 < 10; i3++) {
                                if (bydata[i3] != XBSMaseratiCan.mAirDataold[i3]) {
                                    z = true;
                                }
                                XBSMaseratiCan.mAirDataold[i3] = bydata[i3];
                            }
                            Log.i(XBSMaseratiCan.TAG, "OnHandleCanAirCmd: " + z);
                            if (z) {
                                XBSMaseratiCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, XBSMaseratiCan.this.mCarAirState);
                                XBSMaseratiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(XBSMaseratiCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 32767;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCan.BIT_ON((SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / 121, 7);
                            } else {
                                iBIT_ON = i / 121;
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(XBSMaseratiCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(XBSMaseratiCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 8) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 18) {
                                            BaseCan.g_byKeyVal = 6;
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
                            Log.i(XBSMaseratiCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                XBSMaseratiCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(XBSMaseratiCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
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
                                XBSMaseratiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanRearRadarInfoCmd(byte[] bydata) {
                            Log.i(XBSMaseratiCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0 || b > 6) {
                                    BaseCan.m_stBackRadarInfo[i] = -96;
                                } else {
                                    BaseCan.m_stBackRadarInfo[i] = (byte) XBSMaseratiCan.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(XBSMaseratiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    Log.i(XBSMaseratiCan.TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bArr));
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(XBSMaseratiCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0 || b > 4) {
                                    BaseCan.m_stHeadRadarInfo[i] = -96;
                                } else {
                                    BaseCan.m_stHeadRadarInfo[i] = (byte) XBSMaseratiCan.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(XBSMaseratiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    Log.i(XBSMaseratiCan.TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bArr));
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            Log.i(XBSMaseratiCan.TAG, "OnHandleCanVersionCmd: " + EventUtils.bytesToHexString(bydata));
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
        byte[] bArr = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        bArr[2] = (byte) ((i <= 2000 ? 0 : i - 2000) & 255);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[5] = (byte) (((byte) calendar.get(11)) | 0);
        } else {
            bArr[5] = (byte) (((byte) calendar.get(11)) | 128);
        }
        bArr[6] = (byte) calendar.get(12);
        bArr[7] = (byte) calendar.get(13);
        SendCmdLstToCanbus(bArr);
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
            XBSMaseratiCan.this.mHandler.removeMessages(XBSMaseratiCan.MSG_REFRESH_COMPASS);
            Message message = new Message();
            message.obj = Double.valueOf(degree);
            message.what = XBSMaseratiCan.MSG_REFRESH_COMPASS;
            XBSMaseratiCan.this.mHandler.sendMessage(message);
        }
    }
}
