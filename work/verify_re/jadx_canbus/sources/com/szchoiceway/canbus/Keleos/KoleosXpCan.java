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
import android.widget.ImageButton;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;

/* JADX INFO: loaded from: classes.dex */
public class KoleosXpCan extends BaseCan {
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_AIR_INFO_CMD = 33;
    public static final byte CAN_CAR_ERA_GLONASS_CMD_XP = -107;
    public static final byte CAN_CAR_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_CAR_FUEL_INFO_CMD = 51;
    public static final byte CAN_CAR_INFO_CMD = 40;
    public static final byte CAN_CAR_REAR_RADAR_INFO_CMD = 34;
    public static final byte CAN_CAR_SET_INFO_CMD = 64;
    public static final byte CAN_CAR_STATE_INFO_CMD = 37;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_OUTSIDE_TEMP_CMD = 39;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 41;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final String TAG = "KoleosXpCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4153;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_CONNETED_CAN_EVT = 4152;
    private static final int WHAT_Chk_LEFT_KEY_DOWN_EVT = 4148;
    private static final int WHAT_Chk_RIGHT_KEY_DOWN_EVT = 4149;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_NOTIFY_SEND_UPDATE_EVT = 4151;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_MEDIA_INRO_EVT = 4150;
    private static final int WHAT_SHOW_WND = 4099;
    private static byte[] mAirDataold = new byte[8];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public int[] iRadarArray;
    private int mBTStateOld;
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

    public KoleosXpCan(Context context) {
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
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Keleos.KoleosXpCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    KoleosXpCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4099) {
                    KoleosXpCan.this.showCarAirWnd();
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    KoleosXpCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    KoleosXpCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != KoleosXpCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                KoleosXpCan.this.mHandler.removeMessages(KoleosXpCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                    try {
                        if (!BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                            KoleosXpCan.this.mHandler.sendEmptyMessageDelayed(KoleosXpCan.WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
                        } else {
                            KoleosXpCan.this.sendQToCan((byte) 41, (byte) 0);
                            KoleosXpCan.this.mHandler.sendEmptyMessageDelayed(KoleosXpCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                        }
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                if (KoleosXpCan.this.bFirstPowerOn) {
                    KoleosXpCan.this.bFirstPowerOn = false;
                    KoleosXpCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    KoleosXpCan.this.sendQToCan((byte) 33, (byte) 0);
                    KoleosXpCan.this.sendQToCan((byte) 39, (byte) 0);
                    KoleosXpCan.this.sendQToCan((byte) 40, (byte) 0);
                    KoleosXpCan.this.sendQToCan((byte) 48, (byte) 0);
                    KoleosXpCan.this.sendQToCan((byte) 51, (byte) 0);
                    KoleosXpCan.this.sendQToCan((byte) 64, (byte) 0);
                    KoleosXpCan.this.sendQToCan((byte) -107, (byte) 0);
                    byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 1, 0};
                    if (KoleosXpCan.this.mLogoType == 173) {
                        bArr[2] = 2;
                    } else if (KoleosXpCan.this.mLogoType == 171) {
                        bArr[2] = 1;
                    } else {
                        bArr[2] = 0;
                    }
                    KoleosXpCan.this.SendCmdLstToCanbus(bArr);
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
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
    }

    private void initCarAirWnd() {
        if (this.mLogoType == 171) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_koleos_lo_lo_2);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_clio);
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
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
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
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 17);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 20);
                    break;
                case R.id.btnAutoInoutKeleos /* -1609955030 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 34);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 19);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 23);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 27);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 21);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 29);
                    KoleosXpCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 26);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 24);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 28);
                    KoleosXpCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnFastKeleos /* -1609954812 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 66);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 31);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 30);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 25);
                    break;
                case R.id.btnNormalMode /* -1609954645 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 65);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 16);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 22);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (KoleosXpCan.this.mLogoType == 171) {
                        KoleosXpCan.this.sendAirKeyToMcu((byte) 31);
                    } else {
                        KoleosXpCan.this.sendAirKeyToMcu((byte) 33);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (KoleosXpCan.this.mLogoType == 171) {
                        KoleosXpCan.this.sendAirKeyToMcu((byte) 30);
                    } else {
                        KoleosXpCan.this.sendAirKeyToMcu((byte) 32);
                    }
                    break;
                case R.id.btnSoftKeleos /* -1609954427 */:
                    KoleosXpCan.this.sendAirKeyToMcu((byte) 64);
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
                Log.i(KoleosXpCan.TAG, "onReceive WHAT_SHOW_WND");
                KoleosXpCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                KoleosXpCan.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                KoleosXpCan.this.SendMediaInforToCan();
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    KoleosXpCan.this.miValidMode = BaseCan.mApp.getEvtService().getValidMode();
                    KoleosXpCan koleosXpCan = KoleosXpCan.this;
                    koleosXpCan.SendModeInfo(koleosXpCan.miValidMode);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                KoleosXpCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                KoleosXpCan.this.mHandler.sendEmptyMessage(4102);
                KoleosXpCan.this.SendPhoneInfo();
            } else if (action.equals(EventUtils.HBCP_EVT_CONTACT_NUM)) {
                KoleosXpCan.this.mPhoneNum = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                KoleosXpCan.this.SendPhoneInfo();
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Keleos.KoleosXpCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    KoleosXpCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Keleos.KoleosXpCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                KoleosXpCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                ProcessCmd(bArr);
                            } catch (Exception e) {
                                Log.i(KoleosXpCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void ProcessCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -107) {
                                OnHandleEra_GlonassXPCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 51) {
                                OnHandleCarFuelInfoCmd(bydata);
                                return;
                            }
                            if (b != 64) {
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
                                        OnHandleCanBasicCmd(bydata);
                                        break;
                                    case 37:
                                        OnHandleCanCarStateInfoCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 39:
                                                OnHandleOutSideCmd(bydata);
                                                break;
                                            case 40:
                                                OnHandleCarInfoCmd(bydata);
                                                break;
                                            case 41:
                                                OnHandleCanWheelTrackCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCarSetInfoCmd(bydata);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(KoleosXpCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(KoleosXpCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 9 || BaseCan.iCanCar_button == 10) {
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
                                            } catch (RemoteException e) {
                                                e.printStackTrace();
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
                                } else if (BaseCan.iCanCar_button == 3) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 8;
                                    }
                                } else if (BaseCan.iCanCar_button == 4) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 7;
                                    }
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                if (BaseCan.iCanCar_button == 3) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 3;
                                } else if (BaseCan.iCanCar_button == 4) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 2;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(KoleosXpCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                KoleosXpCan.this.sendBroadcastCanKeyExtra(KoleosXpCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(KoleosXpCan.TAG, "OnHandleCanAirCmd: " + EventUtils.bytesToHexString(bydata));
                            boolean z = false;
                            if ((bydata[3] & 128) > 0) {
                                KoleosXpCan.this.mCarAirState.bAirOn = true;
                            } else {
                                KoleosXpCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                KoleosXpCan.this.mCarAirState.bAcOn = true;
                            } else {
                                KoleosXpCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                KoleosXpCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                KoleosXpCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                KoleosXpCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                KoleosXpCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                KoleosXpCan.this.mCarAirState.bDualOn = true;
                            } else {
                                KoleosXpCan.this.mCarAirState.bDualOn = false;
                            }
                            if (KoleosXpCan.this.mLogoType == 171) {
                                KoleosXpCan.this.mCarAirState.bSmallAutoHide = true;
                                KoleosXpCan.this.mCarAirState.bDualHide = true;
                            }
                            if ((bydata[3] & 2) > 0) {
                                KoleosXpCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                KoleosXpCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                KoleosXpCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                KoleosXpCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                KoleosXpCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                KoleosXpCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                KoleosXpCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                KoleosXpCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            KoleosXpCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if (KoleosXpCan.this.mCarType == 172 || KoleosXpCan.this.mCarType == 173) {
                                KoleosXpCan.this.mCarAirState.byMaxFunStrengthStall = 8;
                            }
                            if (KoleosXpCan.this.mLogoType == 171) {
                                setAirTemp(bydata[5] & 255, bydata[5] & 255);
                            } else {
                                setAirTemp(bydata[5] & 255, bydata[6] & 255);
                            }
                            if ((bydata[7] & 64) > 0) {
                                KoleosXpCan.this.mCarAirState.bRearOn = true;
                            } else {
                                KoleosXpCan.this.mCarAirState.bRearOn = false;
                            }
                            int i = 3 & (bydata[7] >> 2);
                            KoleosXpCan.this.mCarAirState.bAjustAirSoft = i == 0;
                            KoleosXpCan.this.mCarAirState.bAjustAirFast = i == 2;
                            KoleosXpCan.this.mCarAirState.bAjustAirNormal = i == 1;
                            if ((bydata[7] & 2) > 0) {
                                KoleosXpCan.this.mCarAirState.bAjustAirAutoInOut = true;
                            } else {
                                KoleosXpCan.this.mCarAirState.bAjustAirAutoInOut = false;
                            }
                            boolean z2 = false;
                            for (int i2 = 0; i2 < 8; i2++) {
                                if (bydata[i2] != KoleosXpCan.mAirDataold[i2]) {
                                    z2 = true;
                                }
                                KoleosXpCan.mAirDataold[i2] = bydata[i2];
                            }
                            if (BaseCan.bFirstRecAir) {
                                BaseCan.bFirstRecAir = false;
                                KoleosXpCan.this.mHandler.sendEmptyMessage(4096);
                            } else {
                                z = z2;
                            }
                            if (z) {
                                KoleosXpCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, KoleosXpCan.this.mCarAirState);
                                KoleosXpCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void setAirTemp(int iLeft, int iRight) {
                            String string;
                            String string2;
                            if (iLeft == 0) {
                                string = KoleosXpCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string = iLeft != 255 ? (iLeft * 0.5f) + "°C" : KoleosXpCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            String strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, KoleosXpCan.this.mbTmpUnitC);
                            if (!KoleosXpCan.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            KoleosXpCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            if (iRight == 0) {
                                string2 = KoleosXpCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = iRight != 255 ? (iRight * 0.5f) + "°C" : KoleosXpCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            KoleosXpCan.this.mCarAirState.m_byRighTemp = KoleosXpCan.this.mCarAirState.bAirOn ? EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, KoleosXpCan.this.mbTmpUnitC) : "";
                        }

                        public void OnHandleCanBasicCmd(byte[] bydata) {
                            Log.i(KoleosXpCan.TAG, "OnHandleCanBasicCmd: " + EventUtils.bytesToHexString(bydata));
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
                                    KoleosXpCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                            }
                        }

                        public void OnHandleCanRearRadarInfoCmd(byte[] bydata) {
                            Log.i(KoleosXpCan.TAG, "OnHandleCanRearRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0 || b > 4) {
                                    BaseCan.m_stBackRadarInfo[i] = -96;
                                } else {
                                    BaseCan.m_stBackRadarInfo[i] = (byte) KoleosXpCan.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(KoleosXpCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(KoleosXpCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0 || b > 4) {
                                    BaseCan.m_stHeadRadarInfo[i] = -96;
                                } else {
                                    BaseCan.m_stHeadRadarInfo[i] = (byte) KoleosXpCan.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(KoleosXpCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanCarStateInfoCmd(byte[] bydata) {
                            Log.i(KoleosXpCan.TAG, "OnHandleCanCarStateInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 2) > 0) {
                                KoleosXpCan.m_stBasicInfo.bParkAssist = true;
                            } else {
                                KoleosXpCan.m_stBasicInfo.bParkAssist = false;
                            }
                            if (KoleosXpCan.this.mCarType == 244 && KoleosXpCan.this.mAirSupplierID == 12) {
                                if ((bydata[3] & 1) > 0) {
                                    KoleosXpCan.m_stBasicInfo.bRABStatus = true;
                                } else {
                                    KoleosXpCan.m_stBasicInfo.bRABStatus = false;
                                }
                            }
                            BaseCan.sendBroadcastCanDataExtra(KoleosXpCan.this.mContext, "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", (String) null, 0);
                        }

                        public void OnHandleOutSideCmd(byte[] bydata) {
                            Log.i(KoleosXpCan.TAG, "OnHandleOutSideCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[3] & 255;
                            String strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), i == 0 ? "--" : (((double) (i - 79)) * 0.5d) + "℃", KoleosXpCan.this.mbTmpUnitC);
                            if (strLoadTempText.equals(KoleosXpCan.this.sOutsideTempBk)) {
                                return;
                            }
                            KoleosXpCan.this.sOutsideTempBk = strLoadTempText;
                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                            intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                            KoleosXpCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCarInfoCmd(byte[] bydata) {
                            Log.i(KoleosXpCan.TAG, "OnHandleCarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            KoleosXpCan.this.iCarSpeed = ((bydata[4] & 255) * 256) + (bydata[3] & 255);
                            KoleosXpCan.this.byEngineSpeedL = bydata[5];
                            KoleosXpCan.this.byEngineSpeedH = bydata[6];
                            byte[] bArr = {(byte) KoleosXpCan.this.iCarSpeed, KoleosXpCan.this.byEngineSpeedH, KoleosXpCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            KoleosXpCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(KoleosXpCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 32767;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCan.BIT_ON((SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / 141, 7);
                            } else {
                                iBIT_ON = i / 141;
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
                            Log.i(KoleosXpCan.TAG, "strCanVer: " + str);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCarFuelInfoCmd(byte[] bydata) {
                            Log.i(KoleosXpCan.TAG, "OnHandleCarFuelInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            KoleosXpCan.m_stBasicInfo.iAverageFuel = ((bydata[3] & 255) * 256) + (bydata[4] & 255);
                            KoleosXpCan.m_stBasicInfo.iTripInfo1AverageSpeed = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                            KoleosXpCan.m_stBasicInfo.iDistance = ((bydata[7] & 255) * 65536) + ((bydata[8] & 255) * 256) + (bydata[9] & 255);
                            BaseCan.sendBroadcastCanDataExtra(KoleosXpCan.this.mContext, "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", (String) null, 0);
                        }

                        public void OnHandleCarSetInfoCmd(byte[] bydata) {
                            Log.i(KoleosXpCan.TAG, "OnHandleCarSetInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 9) {
                                return;
                            }
                            KoleosXpCan.m_stBasicInfo.byLanSet = (byte) (bydata[3] & 255);
                            KoleosXpCan.m_stBasicInfo.iTurnSoundVolume = (bydata[4] >> 6) & 3;
                            KoleosXpCan.m_stBasicInfo.bAutoDoorLockDriving = (bydata[4] & 32) > 0;
                            KoleosXpCan.m_stBasicInfo.bHandsFreeKeyFunctions = (bydata[4] & 16) > 0;
                            KoleosXpCan.m_stBasicInfo.bApproachUnlocking_WalkAwayLocking = (bydata[4] & 8) > 0;
                            KoleosXpCan.m_stBasicInfo.bSilentMode = (bydata[4] & 4) > 0;
                            KoleosXpCan.m_stBasicInfo.bAutoRelock = (bydata[4] & 2) > 0;
                            KoleosXpCan.m_stBasicInfo.iVibration = (bydata[5] >> 6) & 3;
                            KoleosXpCan.m_stBasicInfo.iWarning = 3 & (bydata[5] >> 4);
                            KoleosXpCan.m_stBasicInfo.bActiveBraking = (bydata[5] & 8) > 0;
                            KoleosXpCan.m_stBasicInfo.bFollowingDistanceWarning = (bydata[5] & 4) > 0;
                            KoleosXpCan.m_stBasicInfo.bTrafficSigns = (bydata[5] & 2) > 0;
                            KoleosXpCan.m_stBasicInfo.bOverspeedSoundAlert = (bydata[5] & 1) > 0;
                            KoleosXpCan.m_stBasicInfo.bRiskAreaDisplay = (bydata[6] & 128) > 0;
                            KoleosXpCan.m_stBasicInfo.bRiskAreaSoundAlert = (bydata[6] & 64) > 0;
                            KoleosXpCan.m_stBasicInfo.bRearWiperReverseGear = (bydata[6] & 4) > 0;
                            KoleosXpCan.m_stBasicInfo.bAutoFrontWiper = (bydata[6] & 2) > 0;
                            KoleosXpCan.m_stBasicInfo.bFront_RearWiperDrop = (bydata[6] & 1) > 0;
                            KoleosXpCan.m_stBasicInfo.bExternalWelcome = (bydata[7] & 128) > 0;
                            KoleosXpCan.m_stBasicInfo.bAutoMirrorsUnfolding = (bydata[7] & 64) > 0;
                            KoleosXpCan.m_stBasicInfo.bInternalWelcome = (bydata[7] & 32) > 0;
                            KoleosXpCan.m_stBasicInfo.bAutoCabinLight = (bydata[7] & 16) > 0;
                            KoleosXpCan.m_stBasicInfo.bRearParkingSensors = (bydata[8] & 128) > 0;
                            KoleosXpCan.m_stBasicInfo.bFrontParkingSensors = (bydata[8] & 64) > 0;
                            KoleosXpCan.m_stBasicInfo.iTirePressureStatus = bydata[8] & 1;
                            BaseCan.sendBroadcastCanDataExtra(KoleosXpCan.this.mContext, "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", (String) null, 0);
                        }

                        public void OnHandleEra_GlonassXPCmd(byte[] bydata) {
                            Log.i(KoleosXpCan.TAG, "OnHandleEra_GlonassXPCmd: " + EventUtils.bytesToHexString(bydata));
                            KoleosXpCan.m_stBasicInfo.iERA_GLONASS = bydata[3] & 255;
                            BaseCan.sendBroadcastCanDataExtra(KoleosXpCan.this.mContext, "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", (String) null, 0);
                        }
                    };
                    Looper.loop();
                }
            }).start();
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
        } else if (iMode == 10 || iMode == 11) {
            bArr[2] = 8;
            bArr[3] = 19;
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
                bArr[4] = (byte) (radioBand + 1);
                bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[6] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[7] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            } else {
                bArr[4] = 16;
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
                byte[] bArr = {-64, 8, 8, 19, 0, 0, 0, 0, 0, 0};
                bArr[4] = (byte) (validCurTrack & 255);
                bArr[5] = (byte) ((validCurTrack >> 8) & 255);
                bArr[6] = (byte) validTotTrack;
                bArr[7] = (byte) hourFromPosition;
                bArr[8] = (byte) minFromPosition;
                bArr[9] = (byte) secFromPosition;
                SendCmdLstToCanbus(bArr);
                String validModeTitleAllInfor = mApp.getEvtService().getValidModeTitleAllInfor();
                if (validModeTitleAllInfor == null) {
                    validModeTitleAllInfor = "";
                }
                if (this.mStrTitleOld.equals(validModeTitleAllInfor)) {
                    return;
                }
                this.mStrTitleOld = validModeTitleAllInfor;
                byte[] bArrStringToUnicode = stringToUnicode(validModeTitleAllInfor);
                int length = bArrStringToUnicode.length + 3;
                byte[] bArr2 = new byte[length];
                bArr2[0] = -53;
                bArr2[1] = (byte) (length - 2);
                bArr2[2] = 2;
                ArrayCopyUtil.arraycopy(bArrStringToUnicode, 0, bArr2, 3, bArrStringToUnicode.length);
                SendCmdLstToCanbus(bArr2);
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
