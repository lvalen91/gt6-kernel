package com.szchoiceway.canbus.Keleos;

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
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.GPSMonitor;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;

/* JADX INFO: loaded from: classes.dex */
public class RenaultXpCan extends BaseCan {
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_360_CAMERA_CMD_XP = -108;
    public static final byte CAN_CAR_AIR_INFO_CMD = 33;
    public static final byte CAN_CAR_AMP_INFO_CMD = 49;
    public static final byte CAN_CAR_ERA_GLONASS_CMD_XP = -107;
    public static final byte CAN_CAR_INFO_CMD_BG = 40;
    public static final byte CAN_CAR_INFO_CMD_XP = 56;
    public static final byte CAN_CAR_LANG_CMD_XP = 51;
    public static final byte CAN_CAR_REAR_RADAR_INFO_CMD = 34;
    public static final byte CAN_CAR_SET_INFO_CMD_SUBURU_XP = 64;
    public static final byte CAN_CAR_STATE_INFO_CMD = 37;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_OUTSIDE_TEMP_CMD = 39;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 41;
    private static final int MSG_REFRESH_COMPASS = 4167;
    private static final String TAG = "RenaultXpCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4153;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private static byte[] mAirDataold = new byte[8];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public int[] iRadarArray;
    private int mBTStateOld;
    private GPSMonitor mGPSMonitor;
    private Handler mHandler;
    protected SysInforModule mModel;
    private String mPhoneNum;
    private String mPhoneNumOld;
    private String mStrTitleOld;
    private XPClickEvent mXPClickEvt;
    private int miValidMode;
    private String sOutsideTempBk;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public RenaultXpCan(Context context) {
        super(context);
        this.iRadarArray = new int[5];
        this.mXPClickEvt = new XPClickEvent();
        this.sOutsideTempBk = "";
        this.mModel = new SysInforModule();
        this.miValidMode = 0;
        this.mPhoneNum = "";
        this.mPhoneNumOld = "";
        this.mBTStateOld = -1;
        this.mStrTitleOld = "";
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Keleos.RenaultXpCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    RenaultXpCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4099) {
                    RenaultXpCan.this.showCarAirWnd();
                    return;
                }
                if (i == RenaultXpCan.MSG_REFRESH_COMPASS) {
                    double dDoubleValue = ((Double) msg.obj).doubleValue();
                    byte[] bArr = {-55, 2, -80, 0};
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
                    RenaultXpCan.this.SendCmdLstToCanbus(bArr);
                    removeMessages(RenaultXpCan.MSG_REFRESH_COMPASS);
                    Message messageObtainMessage = obtainMessage();
                    messageObtainMessage.what = RenaultXpCan.MSG_REFRESH_COMPASS;
                    messageObtainMessage.obj = Double.valueOf(dDoubleValue);
                    sendMessageDelayed(messageObtainMessage, 2000L);
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    RenaultXpCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    RenaultXpCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != RenaultXpCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                RenaultXpCan.this.mHandler.removeMessages(RenaultXpCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                    try {
                        if (!BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                            RenaultXpCan.this.mHandler.sendEmptyMessageDelayed(RenaultXpCan.WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
                        } else {
                            RenaultXpCan.this.sendQToCan((byte) 41, (byte) 0);
                            RenaultXpCan.this.mHandler.sendEmptyMessageDelayed(RenaultXpCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                        }
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                if (RenaultXpCan.this.bFirstPowerOn) {
                    RenaultXpCan.this.bFirstPowerOn = false;
                    RenaultXpCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    RenaultXpCan.this.sendQToCan((byte) 33, (byte) 0);
                    RenaultXpCan.this.sendQToCan((byte) 37, (byte) 0);
                    RenaultXpCan.this.sendQToCan((byte) 39, (byte) 0);
                    RenaultXpCan.this.sendQToCan((byte) 48, (byte) 0);
                    RenaultXpCan.this.sendQToCan((byte) 51, (byte) 0);
                    RenaultXpCan.this.sendQToCan((byte) 56, (byte) 0);
                    RenaultXpCan.this.sendQToCan((byte) 64, (byte) 0);
                    RenaultXpCan.this.sendQToCan((byte) 49, (byte) 0);
                    if (RenaultXpCan.this.mAirSupplierID == 24) {
                        byte[] bArr2 = {EventUtils.CMD_SYS_RTC_TIME, 1, 0};
                        if (RenaultXpCan.this.mCarYear == 1) {
                            bArr2[2] = 1;
                        } else {
                            bArr2[2] = 0;
                        }
                        RenaultXpCan.this.SendCmdLstToCanbus(bArr2);
                    }
                    if (RenaultXpCan.this.mAirSupplierID == 12 && RenaultXpCan.this.mCarType == 244) {
                        RenaultXpCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 1, 1});
                    }
                }
            }
        };
        initCarAirWnd();
        startProcessCmdThread();
        registerReceiver();
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 110;
        iArr[2] = 60;
        iArr[3] = 40;
        iArr[4] = 1;
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
        if (this.mAirSupplierID == 12 && this.mCarType == 244) {
            GPSMonitors gPSMonitors = new GPSMonitors();
            this.mGPSMonitor = gPSMonitors;
            gPSMonitors.GPSMonitor(this.mContext);
            m_stBasicInfo.iFADVol = 10;
            m_stBasicInfo.iBALVol = 10;
            m_stBasicInfo.iBassVol = 10;
            m_stBasicInfo.iTrebleVol = 10;
            m_stBasicInfo.iMiddleVol = 10;
        }
    }

    private void initCarAirWnd() {
        if (this.mAirSupplierID == 24 && this.mCarType == 281) {
            if (this.mCarYear == 0) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_clio);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_clio_manual);
            }
        } else if (this.mAirSupplierID == 12 && this.mCarType == 244) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_subaru_xp);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_camry_low);
        }
        initView();
    }

    private void initView() {
        Log.i(TAG, "initView");
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnFanMid, R.id.btnFanDown, R.id.btnPower, R.id.btnFWndDefrost, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnRWnd, R.id.btnDual, R.id.btnFWndMaxDefrost, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnManIcon, R.id.btnNormalMode, R.id.btnSoftKeleos, R.id.btnFastKeleos, R.id.btnAutoInoutKeleos};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub};
        for (int i = 0; i < 20; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mXPClickEvt);
            }
        }
        for (int i2 = 0; i2 < 6; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mXPClickEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.btnDual);
        if ((this.mAirSupplierID != 12 || this.mCarType != 244) && this.mAirSupplierID != 24 && viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(8);
        }
        View viewFindViewById4 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(0);
            viewFindViewById4.setOnTouchListener(this);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (v.getId() == R.id.vwTouchHook) {
            this.mBaseHandler.removeMessages(4097);
            this.mBaseHandler.sendEmptyMessageDelayed(4097, 6000L);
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

    class XPClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            return false;
        }

        XPClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            v.getId();
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 17);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 20);
                    break;
                case R.id.btnAutoInoutKeleos /* -1609955030 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 34);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 19);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 23);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 27);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 21);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 29);
                    RenaultXpCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 26);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 24);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 28);
                    RenaultXpCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnFastKeleos /* -1609954812 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 66);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 31);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 30);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 25);
                    break;
                case R.id.btnNormalMode /* -1609954645 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 65);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 22);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 33);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 32);
                    break;
                case R.id.btnSoftKeleos /* -1609954427 */:
                    RenaultXpCan.this.sendAirKeyToMcu((byte) 64);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendAirKeyToMcu(byte value) {
        byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 2, 0, 1};
        bArr[2] = value;
        SendCmdLstToCanbus(bArr);
        try {
            Thread.sleep(50L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        bArr[3] = 0;
        SendCmdLstToCanbus(bArr);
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

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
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
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            this.bFirstPowerOn = true;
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
    public void onStartActivity(int iMode) {
        this.mHandler.removeMessages(4153);
        this.mHandler.sendEmptyMessage(4153);
    }

    public void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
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
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(RenaultXpCan.TAG, "onReceive WHAT_SHOW_WND");
                RenaultXpCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                RenaultXpCan.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                RenaultXpCan.this.SendMediaInforToCan();
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    RenaultXpCan.this.miValidMode = BaseCan.mApp.getEvtService().getValidMode();
                    RenaultXpCan renaultXpCan = RenaultXpCan.this;
                    renaultXpCan.SendModeInfo(renaultXpCan.miValidMode);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                RenaultXpCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                RenaultXpCan.this.mHandler.sendEmptyMessage(4102);
                RenaultXpCan.this.SendPhoneInfo();
            } else if (action.equals(EventUtils.HBCP_EVT_CONTACT_NUM)) {
                RenaultXpCan.this.mPhoneNum = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                RenaultXpCan.this.SendPhoneInfo();
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Keleos.RenaultXpCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    RenaultXpCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Keleos.RenaultXpCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                RenaultXpCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            RenaultXpCan.this.SendAck();
                            try {
                                ProcessCmd(bArr);
                            } catch (Exception e) {
                                Log.i(RenaultXpCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void ProcessCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -107) {
                                OnHandleEra_GlonassXPCmd(bydata);
                                return;
                            }
                            if (b == 51) {
                                OnHandleCarLangXPCmd(bydata);
                                return;
                            }
                            if (b == 56) {
                                OnHandleCarInfoXPCmd(bydata);
                                return;
                            }
                            if (b == 64) {
                                OnHandleCarSetSuburuXPCmd(bydata);
                                return;
                            }
                            if (b == 36) {
                                OnHandleCanBasicCmd(bydata);
                                return;
                            }
                            if (b == 37) {
                                OnHandleCanCarStateInfoCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b != 49) {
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
                                    default:
                                        switch (b) {
                                            case 39:
                                                OnHandleOutSideCmd(bydata);
                                                break;
                                            case 40:
                                                OnHandleCarInfoBGCmd(bydata);
                                                break;
                                            case 41:
                                                OnHandleCanWheelTrackCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCarAmpInfoXPCmd(bydata);
                        }

                        public void OnHandleCarAmpInfoXPCmd(byte[] bydata) {
                            Log.i(RenaultXpCan.TAG, "OnHandleCarAmpInfoXPCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 2) > 0) {
                                RenaultXpCan.m_stBasicInfo.bOriginalCarAmp = true;
                            } else {
                                RenaultXpCan.m_stBasicInfo.bOriginalCarAmp = false;
                            }
                            RenaultXpCan.m_stBasicInfo.byAMPPwrOnoff = bydata[3] & 1;
                            RenaultXpCan.m_stBasicInfo.iMainVol = bydata[4] & 255;
                            RenaultXpCan.m_stBasicInfo.iFADVol = bydata[5] & 255;
                            RenaultXpCan.m_stBasicInfo.iBALVol = bydata[6] & 255;
                            RenaultXpCan.m_stBasicInfo.iBassVol = bydata[7] & 255;
                            RenaultXpCan.m_stBasicInfo.iTrebleVol = bydata[8] & 255;
                            RenaultXpCan.m_stBasicInfo.iMiddleVol = bydata[9] & 255;
                            BaseCan.sendBroadcastCanDataExtra(RenaultXpCan.this.mContext, "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", (String) null, 0);
                        }

                        public void OnHandleCarSetSuburuXPCmd(byte[] bydata) {
                            Log.i(RenaultXpCan.TAG, "OnHandleCarSetSuburuXPCmd: " + EventUtils.bytesToHexString(bydata));
                            RenaultXpCan.m_stBasicInfo.iInteriorLight = (bydata[3] >> 6) & 3;
                            if ((bydata[3] & 32) > 0) {
                                RenaultXpCan.m_stBasicInfo.bDefogger = true;
                            } else {
                                RenaultXpCan.m_stBasicInfo.bDefogger = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                RenaultXpCan.m_stBasicInfo.bOneTouchLaneChanger = true;
                            } else {
                                RenaultXpCan.m_stBasicInfo.bOneTouchLaneChanger = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                RenaultXpCan.m_stBasicInfo.bHazardWarningFlasher = true;
                            } else {
                                RenaultXpCan.m_stBasicInfo.bHazardWarningFlasher = false;
                            }
                            RenaultXpCan.m_stBasicInfo.iSecurityReLocking = bydata[3] & 7;
                            RenaultXpCan.m_stBasicInfo.iAutoDoorLock = (bydata[4] >> 6) & 3;
                            RenaultXpCan.m_stBasicInfo.iAutoDoorUnlock = 3 & (bydata[4] >> 4);
                            if ((bydata[4] & 1) > 0) {
                                RenaultXpCan.m_stBasicInfo.bSteeringWheelType = true;
                            } else {
                                RenaultXpCan.m_stBasicInfo.bSteeringWheelType = false;
                            }
                            BaseCan.sendBroadcastCanDataExtra(RenaultXpCan.this.mContext, "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", (String) null, 0);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(RenaultXpCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(RenaultXpCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                        } else if (BaseCan.iCanCar_button == 6) {
                                            if (RenaultXpCan.this.mCarYear == 2) {
                                                try {
                                                    if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                        if (BaseCan.mApp.getEvtService().GetBTStatus() >= 4) {
                                                            BaseCan.g_byKeyVal = 23;
                                                        } else {
                                                            BaseCan.g_byKeyVal = 2;
                                                        }
                                                    }
                                                } catch (RemoteException e) {
                                                    e.printStackTrace();
                                                }
                                            } else {
                                                BaseCan.g_byKeyVal = 17;
                                            }
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 8) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 9 || BaseCan.iCanCar_button == 10) {
                                            if (RenaultXpCan.this.mCarYear == 2) {
                                                BaseCan.g_byKeyVal = 17;
                                            } else {
                                                try {
                                                    if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                        if (BaseCan.mApp.getEvtService().GetBTStatus() == 4 || BaseCan.mApp.getEvtService().GetBTStatus() == 6) {
                                                            BaseCan.g_byKeyVal = 22;
                                                        } else if (BaseCan.mApp.getEvtService().GetBTStatus() == 5) {
                                                            BaseCan.g_byKeyVal = 23;
                                                        } else {
                                                            BaseCan.g_byKeyVal = 23;
                                                        }
                                                    }
                                                } catch (RemoteException e2) {
                                                    e2.printStackTrace();
                                                }
                                            }
                                        } else if (BaseCan.iCanCar_button == 11) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 19) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 20) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 21) {
                                            BaseCan.g_byKeyVal = 85;
                                        } else if (BaseCan.iCanCar_button == 22) {
                                            if (RenaultXpCan.this.mCarYear == 2) {
                                                try {
                                                    if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                        if (BaseCan.mApp.getEvtService().GetBTStatus() >= 4) {
                                                            BaseCan.g_byKeyVal = 22;
                                                        } else {
                                                            BaseCan.g_byKeyVal = 3;
                                                        }
                                                    }
                                                } catch (RemoteException e3) {
                                                    e3.printStackTrace();
                                                }
                                            } else {
                                                BaseCan.g_byKeyVal = 6;
                                            }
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
                            Log.i(RenaultXpCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                RenaultXpCan.this.sendBroadcastCanKeyExtra(RenaultXpCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(RenaultXpCan.TAG, "OnHandleCanAirCmd: " + EventUtils.bytesToHexString(bydata));
                            boolean z = false;
                            if ((bydata[3] & 128) > 0) {
                                RenaultXpCan.this.mCarAirState.bAirOn = true;
                            } else {
                                RenaultXpCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                RenaultXpCan.this.mCarAirState.bAcOn = true;
                            } else {
                                RenaultXpCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                RenaultXpCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                RenaultXpCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                RenaultXpCan.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                RenaultXpCan.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                RenaultXpCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                RenaultXpCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                RenaultXpCan.this.mCarAirState.bDualOn = true;
                            } else {
                                RenaultXpCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((RenaultXpCan.this.mAirSupplierID != 12 || RenaultXpCan.this.mCarType != 244) && RenaultXpCan.this.mAirSupplierID != 24) {
                                RenaultXpCan.this.mCarAirState.bDualHide = true;
                            }
                            if (RenaultXpCan.this.mAirSupplierID == 24 && RenaultXpCan.this.mCarYear == 1 && RenaultXpCan.this.mCarType == 281) {
                                RenaultXpCan.this.mCarAirState.bSmallAutoHide = true;
                                RenaultXpCan.this.mCarAirState.bDualHide = true;
                            }
                            if (RenaultXpCan.this.mAirSupplierID == 12 && RenaultXpCan.this.mCarType == 244) {
                                if ((bydata[3] & 2) > 0) {
                                    RenaultXpCan.this.mCarAirState.bAcMax = true;
                                } else {
                                    RenaultXpCan.this.mCarAirState.bAcMax = false;
                                }
                            } else if ((bydata[3] & 2) > 0) {
                                RenaultXpCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                RenaultXpCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                RenaultXpCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                RenaultXpCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                RenaultXpCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                RenaultXpCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                RenaultXpCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                RenaultXpCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            RenaultXpCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if (RenaultXpCan.this.mCarType != 244) {
                                RenaultXpCan.this.mCarAirState.byMaxFunStrengthStall = 8;
                            }
                            if (RenaultXpCan.this.mAirSupplierID == 12 && RenaultXpCan.this.mCarType == 244) {
                                RenaultXpCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            }
                            if (RenaultXpCan.this.mAirSupplierID == 24) {
                                setAirTemp(bydata[5] & 255, bydata[6] & 255);
                            } else if (RenaultXpCan.this.mAirSupplierID == 12 && RenaultXpCan.this.mCarType == 244) {
                                setAirSuburuTemp(bydata[5] & 255, bydata[6] & 255);
                            } else {
                                setAirTemp(bydata[5] & 255, bydata[5] & 255);
                            }
                            if ((bydata[7] & 64) > 0) {
                                RenaultXpCan.this.mCarAirState.bRearOn = true;
                            } else {
                                RenaultXpCan.this.mCarAirState.bRearOn = false;
                            }
                            if (RenaultXpCan.this.mAirSupplierID == 12 && RenaultXpCan.this.mCarType == 244) {
                                if ((bydata[7] & 128) > 0) {
                                    RenaultXpCan.this.mCarAirState.bMaxFrontOn = true;
                                } else {
                                    RenaultXpCan.this.mCarAirState.bMaxFrontOn = false;
                                }
                            } else {
                                if ((bydata[7] & 32) > 0) {
                                    RenaultXpCan.this.mCarAirState.bECOOn = true;
                                } else {
                                    RenaultXpCan.this.mCarAirState.bECOOn = false;
                                }
                                int i = 3 & (bydata[7] >> 2);
                                RenaultXpCan.this.mCarAirState.bAjustAirSoft = i == 0;
                                RenaultXpCan.this.mCarAirState.bAjustAirFast = i == 2;
                                RenaultXpCan.this.mCarAirState.bAjustAirNormal = i == 1;
                                if ((bydata[7] & 2) > 0) {
                                    RenaultXpCan.this.mCarAirState.bAjustAirAutoInOut = true;
                                } else {
                                    RenaultXpCan.this.mCarAirState.bAjustAirAutoInOut = false;
                                }
                            }
                            boolean z2 = false;
                            for (int i2 = 0; i2 < 8; i2++) {
                                if (bydata[i2] != RenaultXpCan.mAirDataold[i2]) {
                                    z2 = true;
                                }
                                RenaultXpCan.mAirDataold[i2] = bydata[i2];
                            }
                            if (BaseCan.bFirstRecAir) {
                                BaseCan.bFirstRecAir = false;
                                RenaultXpCan.this.mHandler.sendEmptyMessage(4096);
                            } else {
                                z = z2;
                            }
                            if (z) {
                                if (RenaultXpCan.this.mAirSupplierID == 24 && RenaultXpCan.this.mCarYear == 1 && RenaultXpCan.this.mCarType == 281) {
                                    RenaultXpCan.this.mHandler.sendEmptyMessage(4099);
                                }
                                RenaultXpCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, RenaultXpCan.this.mCarAirState);
                                RenaultXpCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void setAirTemp(int iLeft, int iRight) {
                            String string;
                            String string2;
                            if (iLeft == 0) {
                                string = RenaultXpCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string = iLeft != 255 ? (iLeft * 0.5f) + "°C" : RenaultXpCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            String strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, RenaultXpCan.this.mbTmpUnitC);
                            if (!RenaultXpCan.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            RenaultXpCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            if (iRight == 0) {
                                string2 = RenaultXpCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = iRight != 255 ? (iRight * 0.5f) + "°C" : RenaultXpCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            RenaultXpCan.this.mCarAirState.m_byRighTemp = RenaultXpCan.this.mCarAirState.bAirOn ? EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, RenaultXpCan.this.mbTmpUnitC) : "";
                        }

                        public void setAirSuburuTemp(int iLeft, int iRight) {
                            String string;
                            String string2;
                            if (iLeft == 0) {
                                string = RenaultXpCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft == 255) {
                                string = RenaultXpCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = RenaultXpCan.this.mCarAirState.m_byTempUnit == 1 ? iLeft + "°F" : (iLeft * 0.5f) + "°C";
                            }
                            if (RenaultXpCan.this.mCarAirState.m_byTempUnit == 0) {
                                string = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, RenaultXpCan.this.mbTmpUnitC);
                            }
                            if (!RenaultXpCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            RenaultXpCan.this.mCarAirState.m_byLeftTemp = string;
                            if (iRight == 0) {
                                string2 = RenaultXpCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRight == 255) {
                                string2 = RenaultXpCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = RenaultXpCan.this.mCarAirState.m_byTempUnit == 1 ? iRight + "°F" : (iRight * 0.5f) + "°C";
                            }
                            if (RenaultXpCan.this.mCarAirState.m_byTempUnit == 0) {
                                string2 = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, RenaultXpCan.this.mbTmpUnitC);
                            }
                            RenaultXpCan.this.mCarAirState.m_byRighTemp = RenaultXpCan.this.mCarAirState.bAirOn ? string2 : "";
                        }

                        public void OnHandleCanBasicCmd(byte[] bydata) {
                            Log.i(RenaultXpCan.TAG, "OnHandleCanBasicCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) == 1) {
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
                                    RenaultXpCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                            }
                        }

                        public void OnHandleCanRearRadarInfoCmd(byte[] bydata) {
                            Log.i(RenaultXpCan.TAG, "OnHandleCanRearRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0 || b > 4) {
                                    BaseCan.m_stBackRadarInfo[i] = -96;
                                } else {
                                    BaseCan.m_stBackRadarInfo[i] = (byte) RenaultXpCan.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(RenaultXpCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanCarStateInfoCmd(byte[] bydata) {
                            Log.i(RenaultXpCan.TAG, "OnHandleCanCarStateInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 2) > 0) {
                                RenaultXpCan.m_stBasicInfo.bParkAssist = true;
                            } else {
                                RenaultXpCan.m_stBasicInfo.bParkAssist = false;
                            }
                            if (RenaultXpCan.this.mCarType == 244 && RenaultXpCan.this.mAirSupplierID == 12) {
                                if ((bydata[3] & 1) > 0) {
                                    RenaultXpCan.m_stBasicInfo.bRABStatus = true;
                                } else {
                                    RenaultXpCan.m_stBasicInfo.bRABStatus = false;
                                }
                            }
                            BaseCan.sendBroadcastCanDataExtra(RenaultXpCan.this.mContext, "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", (String) null, 0);
                        }

                        public void OnHandleOutSideCmd(byte[] bydata) {
                            String str;
                            Log.i(RenaultXpCan.TAG, "OnHandleOutSideCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[3] & 127;
                            if (RenaultXpCan.this.mAirSupplierID == 24) {
                                i = bydata[3] & 255;
                                str = i == 0 ? "--" : (((double) (i - 79)) * 0.5d) + "℃";
                            } else if (((bydata[3] & 128) >> 7) == 1) {
                                str = "-" + (((double) i) * 0.5d) + "℃";
                            } else {
                                str = (((double) i) * 0.5d) + "℃";
                            }
                            String strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), str, RenaultXpCan.this.mbTmpUnitC);
                            if (strLoadTempText.equals(RenaultXpCan.this.sOutsideTempBk)) {
                                return;
                            }
                            RenaultXpCan.this.sOutsideTempBk = strLoadTempText;
                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                            intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                            RenaultXpCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCarInfoBGCmd(byte[] bydata) {
                            Log.i(RenaultXpCan.TAG, "OnHandleCarInfoBGCmd: " + EventUtils.bytesToHexString(bydata));
                            RenaultXpCan.this.iCarSpeed = ((bydata[4] & 255) * 256) + (bydata[3] & 255);
                            RenaultXpCan.this.byEngineSpeedL = bydata[5];
                            RenaultXpCan.this.byEngineSpeedH = bydata[6];
                            byte[] bArr = {(byte) RenaultXpCan.this.iCarSpeed, RenaultXpCan.this.byEngineSpeedH, RenaultXpCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            RenaultXpCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            int i;
                            Log.i(RenaultXpCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i2 = BaseCan.m_iWheelTrackData & 32767;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                int i3 = SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData;
                                if (RenaultXpCan.this.mAirSupplierID == 24) {
                                    i = i3 / 141;
                                } else if (RenaultXpCan.this.mCarType == 244 && RenaultXpCan.this.mAirSupplierID == 12) {
                                    i = i3 / 128;
                                } else {
                                    i = i3 / EventUtils.CARTYPE_GOLF7_HI;
                                }
                                iBIT_ON = BaseCan.BIT_ON(i, 7);
                            } else if (RenaultXpCan.this.mAirSupplierID == 24) {
                                iBIT_ON = i2 / 141;
                            } else if (RenaultXpCan.this.mCarType == 244 && RenaultXpCan.this.mAirSupplierID == 12) {
                                iBIT_ON = i2 / 128;
                            } else {
                                iBIT_ON = i2 / EventUtils.CARTYPE_GOLF7_HI;
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(RenaultXpCan.TAG, "strCanVer: " + str);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCarInfoXPCmd(byte[] bydata) {
                            Log.i(RenaultXpCan.TAG, "OnHandleCarInfoXPCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 8) > 0) {
                                RenaultXpCan.m_stBasicInfo.iMileageUnit = 1;
                            } else {
                                RenaultXpCan.m_stBasicInfo.iMileageUnit = 0;
                            }
                            RenaultXpCan.m_stBasicInfo.byFuelUnitSet = (byte) (3 & bydata[3]);
                            RenaultXpCan.m_stBasicInfo.iAverageFuel = ((bydata[4] & 255) * 256) + (bydata[5] & 255);
                            RenaultXpCan.m_stBasicInfo.iDistance = ((bydata[6] & 255) * 65536) + ((bydata[7] & 255) * 256) + (bydata[8] & 255);
                            RenaultXpCan.m_stBasicInfo.iConsumption = ((bydata[9] & 255) * 256) + (bydata[10] & 255);
                            RenaultXpCan.m_stBasicInfo.iTripInfo1AverageSpeed = ((bydata[11] & 255) * 256) + (bydata[12] & 255);
                            BaseCan.sendBroadcastCanDataExtra(RenaultXpCan.this.mContext, "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", (String) null, 0);
                        }

                        public void OnHandleCarLangXPCmd(byte[] bydata) {
                            Log.i(RenaultXpCan.TAG, "OnHandleCarLangXPCmd: " + EventUtils.bytesToHexString(bydata));
                            RenaultXpCan.m_stBasicInfo.byLanSet = (byte) (bydata[3] & 255);
                            BaseCan.sendBroadcastCanDataExtra(RenaultXpCan.this.mContext, "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", (String) null, 0);
                        }

                        public void OnHandleEra_GlonassXPCmd(byte[] bydata) {
                            Log.i(RenaultXpCan.TAG, "OnHandleEra_GlonassXPCmd: " + EventUtils.bytesToHexString(bydata));
                            RenaultXpCan.m_stBasicInfo.iERA_GLONASS = bydata[3] & 255;
                            BaseCan.sendBroadcastCanDataExtra(RenaultXpCan.this.mContext, "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", (String) null, 0);
                        }
                    };
                    Looper.loop();
                }
            }).start();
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

    public void OnRefreshCanAirInfo() {
        boolean z;
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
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
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        if (tempView != null) {
            tempView.setText(this.mCarAirState.m_byLeftTemp);
        }
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        if (tempView2 != null) {
            tempView2.setText(this.mCarAirState.m_byRighTemp);
        }
        setAirFanLevel(this.mCarAirState.byFunStrength);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnNormalMode, this.mCarAirState.bAjustAirNormal);
        setAirBtnColor(R.id.btnSoftKeleos, this.mCarAirState.bAjustAirSoft);
        setAirBtnColor(R.id.btnFastKeleos, this.mCarAirState.bAjustAirFast);
        setAirBtnColor(R.id.btnAutoInoutKeleos, this.mCarAirState.bAjustAirAutoInOut);
    }

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar;
        if (this.mCarAirView == null || (horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel)) == null) {
            return;
        }
        horizonSeekBar.setMax(8);
        if (level >= 9) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    public void sendQToCan(byte byItem, byte byItemArgument) {
        byte[] bArr = {-112, 2, 51, 0};
        bArr[2] = byItem;
        bArr[3] = byItemArgument;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ****** " + EventUtils.bytesToHexString(bArr));
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan
    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr = new byte[length];
        bArr[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr[i3]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            mApp.getEvtService().sendCanbusData(bArr2);
            mApp.setOutputData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {-64, 8, 1, 1, 0, 0, 0, 0, 0, 0};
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
        } else if (iMode == 10) {
            bArr[2] = 8;
            if (this.mAirSupplierID == 12) {
                bArr[3] = 16;
            } else {
                bArr[3] = 19;
            }
        } else if (iMode == 11) {
            bArr[2] = 8;
            if (this.mAirSupplierID == 12) {
                bArr[3] = 16;
            } else {
                bArr[3] = 19;
            }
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
                if (this.mAirSupplierID == 12) {
                    bArr[4] = 0;
                } else {
                    bArr[4] = (byte) (radioBand + 1);
                }
                bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[6] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[7] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            } else {
                if (this.mAirSupplierID == 12) {
                    bArr[4] = 16;
                } else if (radioBand == 3) {
                    bArr[4] = 17;
                } else {
                    bArr[4] = 18;
                }
                bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[6] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[7] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            }
            SendCmdLstToCanbus(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendMediaInforToCan() {
        byte[] bArr;
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            int validMode = mApp.getEvtService().getValidMode();
            if (validMode == 11 || validMode == 10) {
                int validCurTrack = mApp.getEvtService().getValidCurTrack() + 1;
                int validTotTrack = mApp.getEvtService().getValidTotTrack();
                int secFromPosition = getSecFromPosition(mApp.getEvtService().getValidCurTime());
                int minFromPosition = getMinFromPosition(mApp.getEvtService().getValidCurTime());
                int hourFromPosition = getHourFromPosition(mApp.getEvtService().getValidCurTime());
                byte[] bArr2 = {-64, 8, 8, 19, 0, 0, 0, 0, 0, 0};
                if (this.mAirSupplierID == 12) {
                    bArr2[3] = 16;
                }
                bArr2[4] = (byte) (validCurTrack & 255);
                bArr2[5] = (byte) ((validCurTrack >> 8) & 255);
                bArr2[6] = (byte) validTotTrack;
                bArr2[7] = (byte) hourFromPosition;
                bArr2[8] = (byte) minFromPosition;
                bArr2[9] = (byte) secFromPosition;
                SendCmdLstToCanbus(bArr2);
                String validModeTitleAllInfor = mApp.getEvtService().getValidModeTitleAllInfor();
                if (validModeTitleAllInfor == null) {
                    validModeTitleAllInfor = "";
                }
                if (this.mStrTitleOld.equals(validModeTitleAllInfor)) {
                    return;
                }
                this.mStrTitleOld = validModeTitleAllInfor;
                byte[] bArrStringToUnicode = stringToUnicode(validModeTitleAllInfor);
                if (this.mAirSupplierID == 12) {
                    bArrStringToUnicode = stringToUnicode0(validModeTitleAllInfor);
                }
                if (this.mAirSupplierID == 12) {
                    int length = bArrStringToUnicode.length + 4;
                    bArr = new byte[length];
                    bArr[0] = EventUtils.MCU_KEY_RAIDO_BND;
                    bArr[1] = (byte) (length - 2);
                    bArr[2] = 16;
                    bArr[3] = 3;
                    ArrayCopyUtil.arraycopy(bArrStringToUnicode, 0, bArr, 4, bArrStringToUnicode.length);
                } else {
                    int length2 = bArrStringToUnicode.length + 3;
                    bArr = new byte[length2];
                    bArr[0] = -53;
                    bArr[1] = (byte) (length2 - 2);
                    bArr[2] = 2;
                    ArrayCopyUtil.arraycopy(bArrStringToUnicode, 0, bArr, 3, bArrStringToUnicode.length);
                }
                SendCmdLstToCanbus(bArr);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    public void SendPhoneInfo() {
        int i;
        int i2;
        byte[] bArr;
        byte[] bArr2 = {-53, 1, 0};
        if (mApp == null || mApp.getEvtService() == null) {
            i = 0;
            i2 = i;
        } else {
            try {
                int iGetBTStatus = mApp.getEvtService().GetBTStatus();
                if (iGetBTStatus == 4) {
                    i2 = 3;
                } else if (iGetBTStatus == 5) {
                    i = 1;
                    i2 = i;
                } else if (iGetBTStatus == 6) {
                    i2 = 2;
                } else if (iGetBTStatus == 3) {
                    i2 = 4;
                    i = 2;
                } else {
                    i = 0;
                    i2 = i;
                }
                i = 1;
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        if (i == 1) {
            if (this.mAirSupplierID == 12) {
                byte[] bArrStringToUnicode0 = stringToUnicode0(this.mPhoneNum);
                int length = bArrStringToUnicode0.length + 4;
                bArr = new byte[length];
                bArr[0] = EventUtils.MCU_KEY_RAIDO_BND;
                bArr[1] = (byte) (length - 2);
                bArr[2] = 16;
                bArr[3] = 1;
                ArrayCopyUtil.arraycopy(bArrStringToUnicode0, 0, bArr, 4, bArrStringToUnicode0.length);
            } else {
                byte[] bArrStringToAscii = stringToAscii(this.mPhoneNum);
                int length2 = bArrStringToAscii.length + 3;
                bArr = new byte[length2];
                bArr[0] = -53;
                bArr[1] = (byte) (length2 - 2);
                bArr[2] = 1;
                ArrayCopyUtil.arraycopy(bArrStringToAscii, 0, bArr, 3, bArrStringToAscii.length);
            }
            bArr2 = bArr;
        }
        bArr2[2] = (byte) i;
        if (this.miValidMode == 6) {
            byte[] bArr3 = {-64, 8, 5, 64, 0, 0, 0, 0, 0, 0};
            bArr3[4] = (byte) i2;
            SendCmdLstToCanbus(bArr3);
        }
        if (i == this.mBTStateOld && this.mPhoneNum.equals(this.mPhoneNumOld)) {
            return;
        }
        this.mBTStateOld = i;
        this.mPhoneNumOld = this.mPhoneNum;
        SendCmdLstToCanbus(bArr2);
    }

    public static byte[] stringToUnicode(String s) {
        byte[] bArr = new byte[s.length() * 2];
        for (int i = 0; i < s.length(); i++) {
            char cCharAt = s.charAt(i);
            int i2 = i * 2;
            bArr[i2] = (byte) ((cCharAt >> '\b') & 255);
            bArr[i2 + 1] = (byte) (cCharAt & 255);
        }
        return bArr;
    }

    public static byte[] stringToUnicode0(String s) {
        byte[] bArr = new byte[s.length() * 2];
        for (int i = 0; i < s.length(); i++) {
            char cCharAt = s.charAt(i);
            int i2 = i * 2;
            bArr[i2 + 1] = (byte) ((cCharAt >> '\b') & 255);
            bArr[i2] = (byte) (cCharAt & 255);
        }
        return bArr;
    }

    public static byte[] stringToAscii(String value) {
        char[] charArray = value.toCharArray();
        byte[] bArr = new byte[charArray.length];
        for (int i = 0; i < charArray.length; i++) {
            bArr[i] = (byte) charArray[i];
        }
        return bArr;
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    public void OnStartActivity() {
        EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", "com.szchoiceway.canbus.Keleos.XPClioSetActivity");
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
            Message message = new Message();
            message.obj = Double.valueOf(degree);
            message.what = RenaultXpCan.MSG_REFRESH_COMPASS;
            RenaultXpCan.this.mHandler.sendMessage(message);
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
}
