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

/* JADX INFO: loaded from: classes.dex */
public class CamaroOudiCan extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 3;
    public static final byte CAN_AIR_INFO_CMD_KLD = 33;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_BASIC_INFO_CMD_KLD = 65;
    public static final byte CAN_CAR_PANNEL_KEY_CMD = 2;
    public static final byte CAN_CAR_PANNEL_KEY_CMD_kaileide = 80;
    public static final byte CAN_ENGINE_SPEED_CMD = 101;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 1;
    public static final byte CAN_KEY_CMD_kaileide = 32;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 38;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final String TAG = "CamaroOudiCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private static byte[] mAirDataold = new byte[10];
    public int[] iRadarArray;
    public int[] iRadarArray_KLD;
    private Configuration mConfiguration;
    private Handler mHandler;
    protected SysInforModule mModel;
    private OudiClickEvent mOudiClickEvt;
    private String sOutsideTempBk;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onStartActivity(int iMode) {
    }

    public CamaroOudiCan(Context context) {
        super(context);
        this.iRadarArray = new int[8];
        this.iRadarArray_KLD = new int[11];
        this.mOudiClickEvt = new OudiClickEvent();
        this.sOutsideTempBk = "";
        this.mModel = new SysInforModule();
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Chevrolet.CamaroOudiCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    CamaroOudiCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4099) {
                    CamaroOudiCan.this.showCarAirWnd();
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    CamaroOudiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    CamaroOudiCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != CamaroOudiCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                CamaroOudiCan.this.mHandler.removeMessages(CamaroOudiCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                    try {
                        if (!BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                            CamaroOudiCan.this.mHandler.sendEmptyMessageDelayed(CamaroOudiCan.WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
                        } else {
                            CamaroOudiCan.this.sendQToCan((byte) 38, (byte) 0);
                            CamaroOudiCan.this.mHandler.sendEmptyMessageDelayed(CamaroOudiCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                        }
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                if (CamaroOudiCan.this.bFirstPowerOn) {
                    CamaroOudiCan.this.bFirstPowerOn = false;
                    CamaroOudiCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    CamaroOudiCan.this.sendQToCan((byte) 3, (byte) 0);
                    CamaroOudiCan.this.sendQToCan((byte) 34, (byte) 0);
                    CamaroOudiCan.this.sendQToCan((byte) 35, (byte) 0);
                    CamaroOudiCan.this.sendQToCan((byte) 48, (byte) 0);
                    CamaroOudiCan.this.sendQToCan((byte) 101, (byte) 0);
                    CamaroOudiCan.this.sendQToCan((byte) 33, (byte) 0);
                    CamaroOudiCan.this.sendQToCan((byte) 65, (byte) 0);
                    CamaroOudiCan.this.SendCmdLstToCanbus(new byte[]{-111, 1, 0});
                }
            }
        };
        initCarAirWnd();
        startProcessCmdThread();
        registerReceiver();
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 2;
        iArr[2] = 30;
        iArr[3] = 40;
        iArr[4] = 70;
        iArr[5] = 90;
        iArr[6] = 110;
        iArr[7] = 130;
        int[] iArr2 = this.iRadarArray_KLD;
        iArr2[0] = 160;
        iArr2[1] = 2;
        iArr2[2] = 30;
        iArr2[3] = 40;
        iArr2[4] = 50;
        iArr2[5] = 60;
        iArr2[6] = 70;
        iArr2[7] = 90;
        iArr2[8] = 100;
        iArr2[9] = 110;
        iArr2[10] = 130;
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
        this.mConfiguration = new Configuration(this.mContext.getResources().getConfiguration());
    }

    private void initCarAirWnd() {
        this.mCarAirView = setCarAirWnd(R.layout.activity_air_camaro_oudi);
        initView();
    }

    private void initView() {
        Log.i(TAG, "initView");
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnManIcon};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub};
        for (int i = 0; i < 16; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mOudiClickEvt);
            }
        }
        for (int i2 = 0; i2 < 6; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mOudiClickEvt);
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

    class OudiClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            return false;
        }

        OudiClickEvent() {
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
                    CamaroOudiCan.this.sendCarAirKey(8, 1);
                    CamaroOudiCan.this.sendCarAirKey(8, 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    CamaroOudiCan.this.sendCarAirKey(1, 1);
                    CamaroOudiCan.this.sendCarAirKey(1, 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    CamaroOudiCan.this.sendCarAirKey(3, 1);
                    CamaroOudiCan.this.sendCarAirKey(3, 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    CamaroOudiCan.this.sendCarAirKey(2, 1);
                    CamaroOudiCan.this.sendCarAirKey(2, 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    CamaroOudiCan.this.sendCarAirKey(4, 1);
                    CamaroOudiCan.this.sendCarAirKey(4, 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    CamaroOudiCan.this.sendCarAirKey(6, 1);
                    CamaroOudiCan.this.sendCarAirKey(6, 0);
                    CamaroOudiCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    CamaroOudiCan.this.sendCarAirKey(17, 1);
                    CamaroOudiCan.this.sendCarAirKey(17, 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    CamaroOudiCan.this.sendCarAirKey(16, 1);
                    CamaroOudiCan.this.sendCarAirKey(16, 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    CamaroOudiCan.this.sendCarAirKey(7, 1);
                    CamaroOudiCan.this.sendCarAirKey(7, 0);
                    CamaroOudiCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    CamaroOudiCan.this.sendCarAirKey(12, 1);
                    CamaroOudiCan.this.sendCarAirKey(12, 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    CamaroOudiCan.this.sendCarAirKey(13, 1);
                    CamaroOudiCan.this.sendCarAirKey(13, 0);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    CamaroOudiCan.this.sendCarAirKey(38, 1);
                    CamaroOudiCan.this.sendCarAirKey(38, 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    CamaroOudiCan.this.sendCarAirKey(36, 1);
                    CamaroOudiCan.this.sendCarAirKey(36, 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    CamaroOudiCan.this.sendCarAirKey(16, 1);
                    CamaroOudiCan.this.sendCarAirKey(16, 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    CamaroOudiCan.this.sendCarAirKey(10, 1);
                    CamaroOudiCan.this.sendCarAirKey(10, 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    CamaroOudiCan.this.sendCarAirKey(5, 1);
                    CamaroOudiCan.this.sendCarAirKey(5, 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    CamaroOudiCan.this.sendCarAirKey(14, 1);
                    CamaroOudiCan.this.sendCarAirKey(14, 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    CamaroOudiCan.this.sendCarAirKey(15, 1);
                    CamaroOudiCan.this.sendCarAirKey(15, 0);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    CamaroOudiCan.this.sendCarAirKey(39, 1);
                    CamaroOudiCan.this.sendCarAirKey(39, 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    CamaroOudiCan.this.sendCarAirKey(37, 1);
                    CamaroOudiCan.this.sendCarAirKey(37, 0);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendCarAirKey(int key, int status) {
        byte[] bArr = {113, 2, 0, 0};
        bArr[2] = (byte) key;
        bArr[3] = (byte) status;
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
        } else {
            mbyDoorData = (byte) 0;
            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
            intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    public void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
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
            if (intent.getAction().equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(CamaroOudiCan.TAG, "onReceive WHAT_SHOW_WND");
                CamaroOudiCan.this.mHandler.sendEmptyMessage(4099);
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Chevrolet.CamaroOudiCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    CamaroOudiCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Chevrolet.CamaroOudiCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                CamaroOudiCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                if (CamaroOudiCan.this.mCarType == 248) {
                                    ProcessCmd_kaileide(bArr);
                                } else {
                                    ProcessCmd(bArr);
                                }
                            } catch (Exception e) {
                                Log.i(CamaroOudiCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void ProcessCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 1) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 2) {
                                OnHandleCanCarPannelKeyCmd(bydata);
                                return;
                            }
                            if (b == 3) {
                                OnHandleCanAirCmd(bydata);
                                return;
                            }
                            if (b == 38) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b != 101) {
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
                                }
                                return;
                            }
                            OnHandleCarSpeedCmd(bydata);
                        }

                        public void ProcessCmd_kaileide(byte[] bydata) {
                            Log.i(CamaroOudiCan.TAG, "ProcessCmd_kaileide: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[1];
                            if (b == 38) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 65) {
                                OnHandleCanBasicCmd_KLD(bydata);
                                return;
                            }
                            if (b != 80) {
                                switch (b) {
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        OnHandleCanAirCmd_KLD(bydata);
                                        break;
                                    case 34:
                                        OnHandleCanBackRadarInfoCmd(bydata);
                                        break;
                                    case 35:
                                        OnHandleCanFrontRadarInfoCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanCarPannelKeyCmd_kld(bydata);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(CamaroOudiCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(CamaroOudiCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                            if (CamaroOudiCan.this.mCarType == 248) {
                                                BaseCan.g_byKeyVal = 23;
                                            } else {
                                                BaseCan.g_byKeyVal = 16;
                                            }
                                        } else if (BaseCan.iCanCar_button == 6) {
                                            if (CamaroOudiCan.this.mCarType == 248) {
                                                BaseCan.g_byKeyVal = 17;
                                            } else {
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
                                            }
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            if (CamaroOudiCan.this.mCarType == 248) {
                                                BaseCan.g_byKeyVal = 16;
                                            } else {
                                                try {
                                                    if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                        if (BaseCan.mApp.getEvtService().GetBTStatus() == 6) {
                                                            BaseCan.g_byKeyVal = 22;
                                                        } else {
                                                            BaseCan.g_byKeyVal = 17;
                                                        }
                                                    }
                                                } catch (RemoteException e2) {
                                                    e2.printStackTrace();
                                                }
                                            }
                                        } else if (BaseCan.iCanCar_button == 8) {
                                            try {
                                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                    if (BaseCan.mApp.getEvtService().GetBTStatus() == 4 || BaseCan.mApp.getEvtService().GetBTStatus() == 5) {
                                                        BaseCan.g_byKeyVal = 23;
                                                    } else {
                                                        BaseCan.g_byKeyVal = 116;
                                                    }
                                                }
                                            } catch (RemoteException e3) {
                                                e3.printStackTrace();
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
                            if (BaseCan.mApp != null) {
                                CamaroOudiCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanCarPannelKeyCmd(byte[] bydata) {
                            Log.i(CamaroOudiCan.TAG, "OnHandleCanCarPannelKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                    if (bydata[3] == 23 || bydata[3] == 24 || bydata[3] == 25 || bydata[3] == 26 || bydata[3] == 52 || bydata[3] == 53) {
                                        BaseCan.receive_can_key_time = 0;
                                        if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                            BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                            if (BaseCan.iCanCar_button == 23) {
                                                BaseCan.g_byKeyVal = 18;
                                            } else if (BaseCan.iCanCar_button == 24) {
                                                BaseCan.g_byKeyVal = 19;
                                            } else if (BaseCan.iCanCar_button == 52 || BaseCan.iCanCar_button == 25) {
                                                BaseCan.g_byKeyVal = 2;
                                            } else if (BaseCan.iCanCar_button == 53 || BaseCan.iCanCar_button == 26) {
                                                BaseCan.g_byKeyVal = 3;
                                            }
                                        }
                                    }
                                }
                            } else if (bydata[4] == 0) {
                                BaseCan.receive_can_key_time = 0;
                                if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCan.iCanCar_button <= 255) {
                                        if (BaseCan.iCanCar_button == 1) {
                                            BaseCan.g_byKeyVal = 1;
                                        } else if (BaseCan.iCanCar_button == 2) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 3) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 4) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 5) {
                                            BaseCan.g_byKeyVal = 54;
                                        } else if (BaseCan.iCanCar_button == 6) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 14;
                                        } else if (BaseCan.iCanCar_button == 8) {
                                            BaseCan.g_byKeyVal = 242;
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            BaseCan.g_byKeyVal = 37;
                                        } else if (BaseCan.iCanCar_button == 11) {
                                            BaseCan.g_byKeyVal = 38;
                                        } else if (BaseCan.iCanCar_button == 12) {
                                            BaseCan.g_byKeyVal = 39;
                                        } else if (BaseCan.iCanCar_button == 13) {
                                            BaseCan.g_byKeyVal = 40;
                                        } else if (BaseCan.iCanCar_button == 14) {
                                            BaseCan.g_byKeyVal = 41;
                                        } else if (BaseCan.iCanCar_button == 15) {
                                            BaseCan.g_byKeyVal = 42;
                                        } else if (BaseCan.iCanCar_button == 16) {
                                            BaseCan.g_byKeyVal = 55;
                                        } else if (BaseCan.iCanCar_button == 17) {
                                            BaseCan.g_byKeyVal = 21;
                                        } else if (BaseCan.iCanCar_button == 18) {
                                            BaseCan.g_byKeyVal = 20;
                                        } else if (BaseCan.iCanCar_button == 19) {
                                            BaseCan.g_byKeyVal = 73;
                                        } else if (BaseCan.iCanCar_button == 20) {
                                            BaseCan.g_byKeyVal = 102;
                                        } else if (BaseCan.iCanCar_button == 21) {
                                            BaseCan.g_byKeyVal = EventUtils.CARTYPE_TOYOTA_ALPHA_HI;
                                        } else if (BaseCan.iCanCar_button == 22) {
                                            BaseCan.g_byKeyVal = 6;
                                        } else if (BaseCan.iCanCar_button == 23) {
                                            BaseCan.g_byKeyVal = 18;
                                        } else if (BaseCan.iCanCar_button == 24) {
                                            BaseCan.g_byKeyVal = 19;
                                        } else if (BaseCan.iCanCar_button == 25) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 26) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 27) {
                                            BaseCan.g_byKeyVal = 6;
                                        } else if (BaseCan.iCanCar_button == 28) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 29) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 64) {
                                            BaseCan.g_byKeyVal = 105;
                                        } else if (BaseCan.iCanCar_button == 52) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 53) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 80 || BaseCan.iCanCar_button == 82 || BaseCan.iCanCar_button == 83) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 81) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 84) {
                                            BaseCan.g_byKeyVal = 242;
                                        }
                                        BaseCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCan.receive_can_key_time++;
                                if (BaseCan.iCanCar_button == 23) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 18;
                                } else if (BaseCan.iCanCar_button == 24) {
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
                            Log.i(CamaroOudiCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                CamaroOudiCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(CamaroOudiCan.TAG, "OnHandleCanAirCmd: " + EventUtils.bytesToHexString(bydata));
                            boolean z = false;
                            if ((bydata[3] & 128) > 0) {
                                CamaroOudiCan.this.mCarAirState.bAirOn = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CamaroOudiCan.this.mCarAirState.bAcOn = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                CamaroOudiCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                CamaroOudiCan.this.mCarAirState.bRearOn = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                CamaroOudiCan.this.mCarAirState.bAQSInCircle = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bAQSInCircle = false;
                            }
                            CamaroOudiCan.this.mCarAirState.bFunDirectHead = false;
                            CamaroOudiCan.this.mCarAirState.bFunDirectLevel = false;
                            CamaroOudiCan.this.mCarAirState.bFunDirectFoot = false;
                            CamaroOudiCan.this.mCarAirState.bBigAutoOn = false;
                            CamaroOudiCan.this.mCarAirState.bMaxFrontOn = false;
                            switch (bydata[4] & 15) {
                                case 1:
                                    CamaroOudiCan.this.mCarAirState.bBigAutoOn = true;
                                    break;
                                case 2:
                                    CamaroOudiCan.this.mCarAirState.bMaxFrontOn = true;
                                    break;
                                case 3:
                                    CamaroOudiCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 4:
                                    CamaroOudiCan.this.mCarAirState.bFunDirectLevel = true;
                                    CamaroOudiCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 5:
                                    CamaroOudiCan.this.mCarAirState.bFunDirectLevel = true;
                                    break;
                                case 6:
                                    CamaroOudiCan.this.mCarAirState.bFunDirectHead = true;
                                    CamaroOudiCan.this.mCarAirState.bFunDirectLevel = true;
                                    break;
                                case 7:
                                    CamaroOudiCan.this.mCarAirState.bFunDirectHead = true;
                                    break;
                                case 8:
                                    CamaroOudiCan.this.mCarAirState.bFunDirectHead = true;
                                    CamaroOudiCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 9:
                                    CamaroOudiCan.this.mCarAirState.bFunDirectHead = true;
                                    CamaroOudiCan.this.mCarAirState.bFunDirectLevel = true;
                                    CamaroOudiCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                            }
                            CamaroOudiCan.this.mCarAirState.byFunStrength = bydata[3] & 7;
                            if ((bydata[4] & 16) > 0) {
                                CamaroOudiCan.this.mCarAirState.byFunStrength = 8;
                            }
                            if (CamaroOudiCan.this.mCarAirState.byFunStrength > 0) {
                                CamaroOudiCan.this.mCarAirState.bAirOn = true;
                            }
                            if ((bydata[4] & 32) > 0) {
                                CamaroOudiCan.this.mCarAirState.bDualOn = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                CamaroOudiCan.this.mCarAirState.bECOOn = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bECOOn = false;
                            }
                            setAirTemp(bydata[5] & 255, bydata[6] & 255);
                            CamaroOudiCan.this.mCarAirState.byLeftAQSLevel = (bydata[7] >> 4) & 15;
                            CamaroOudiCan.this.mCarAirState.byRightAQSLevel = bydata[7] & 15;
                            if ((bydata[9] & 4) > 0) {
                                CamaroOudiCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[9] & 2) > 0) {
                                CamaroOudiCan.this.mCarAirState.bESP = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bESP = false;
                            }
                            if ((bydata[9] & 1) > 0) {
                                CamaroOudiCan.this.mCarAirState.bFanAuto = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bFanAuto = false;
                            }
                            CamaroOudiCan.this.mCarAirState.byLeftColdLevel = (bydata[10] >> 4) & 15;
                            CamaroOudiCan.this.mCarAirState.byRightColdLevel = bydata[10] & 15;
                            String str = ((bydata[8] & 255) - 40) + "℃";
                            if (!str.equals(CamaroOudiCan.this.sOutsideTempBk)) {
                                CamaroOudiCan.this.sOutsideTempBk = str;
                                String strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), str, CamaroOudiCan.this.mbTmpUnitC);
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                CamaroOudiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            boolean z2 = false;
                            for (int i = 0; i < 10; i++) {
                                if (i != 8) {
                                    if (bydata[i] != CamaroOudiCan.mAirDataold[i]) {
                                        z2 = true;
                                    }
                                    CamaroOudiCan.mAirDataold[i] = bydata[i];
                                }
                            }
                            if (BaseCan.bFirstRecAir) {
                                BaseCan.bFirstRecAir = false;
                                CamaroOudiCan.this.mHandler.sendEmptyMessage(4096);
                            } else {
                                z = z2;
                            }
                            if (z) {
                                CamaroOudiCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, CamaroOudiCan.this.mCarAirState);
                                CamaroOudiCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void setAirTemp(int iLeft, int iRight) {
                            String string;
                            String string2 = "--";
                            if (iLeft == 0) {
                                string = CamaroOudiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft != 255) {
                                switch (iLeft) {
                                    case 29:
                                        string = "16°C";
                                        break;
                                    case 30:
                                        string = CamaroOudiCan.this.mContext.getString(R.string.lbl_hi);
                                        break;
                                    case 31:
                                        string = "16.5°C";
                                        break;
                                    case 32:
                                        string = "15°C";
                                        break;
                                    case 33:
                                        string = "15.5°C";
                                        break;
                                    case 34:
                                        string = "31°C";
                                        break;
                                    case 35:
                                        string = "31.5°C";
                                        break;
                                    case 36:
                                        string = "32°C";
                                        break;
                                    default:
                                        string = (((iLeft - 1) * 0.5f) + 17.0f) + "°C";
                                        break;
                                }
                            } else {
                                string = "--";
                            }
                            String strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, CamaroOudiCan.this.mbTmpUnitC);
                            if (!CamaroOudiCan.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            CamaroOudiCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            if (iRight == 0) {
                                string2 = CamaroOudiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRight != 255) {
                                switch (iRight) {
                                    case 29:
                                        string2 = "16°C";
                                        break;
                                    case 30:
                                        string2 = CamaroOudiCan.this.mContext.getString(R.string.lbl_hi);
                                        break;
                                    case 31:
                                        string2 = "16.5°C";
                                        break;
                                    case 32:
                                        string2 = "15°C";
                                        break;
                                    case 33:
                                        string2 = "15.5°C";
                                        break;
                                    case 34:
                                        string2 = "31°C";
                                        break;
                                    case 35:
                                        string2 = "31.5°C";
                                        break;
                                    case 36:
                                        string2 = "32°C";
                                        break;
                                    default:
                                        string2 = (((iRight - 1) * 0.5f) + 17.0f) + "°C";
                                        break;
                                }
                            }
                            CamaroOudiCan.this.mCarAirState.m_byRighTemp = CamaroOudiCan.this.mCarAirState.bAirOn ? EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, CamaroOudiCan.this.mbTmpUnitC) : "";
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(CamaroOudiCan.TAG, "Back Radar :" + EventUtils.bytesToHexString(bydata));
                            if (CamaroOudiCan.this.mCarType == 248) {
                                if (bydata[3] >= 0 && bydata[3] <= 10) {
                                    BaseCan.m_stBackRadarInfo[0] = (byte) CamaroOudiCan.this.iRadarArray_KLD[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 10) {
                                    BaseCan.m_stBackRadarInfo[1] = (byte) CamaroOudiCan.this.iRadarArray_KLD[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 10) {
                                    BaseCan.m_stBackRadarInfo[2] = (byte) CamaroOudiCan.this.iRadarArray_KLD[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 10) {
                                    BaseCan.m_stBackRadarInfo[3] = (byte) CamaroOudiCan.this.iRadarArray_KLD[bydata[6]];
                                }
                            } else {
                                if (bydata[3] >= 0 && bydata[3] <= 7) {
                                    BaseCan.m_stBackRadarInfo[0] = (byte) CamaroOudiCan.this.iRadarArray[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 6) {
                                    BaseCan.m_stBackRadarInfo[1] = (byte) CamaroOudiCan.this.iRadarArray[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 6) {
                                    BaseCan.m_stBackRadarInfo[2] = (byte) CamaroOudiCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 6) {
                                    BaseCan.m_stBackRadarInfo[3] = (byte) CamaroOudiCan.this.iRadarArray[bydata[6]];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(CamaroOudiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(CamaroOudiCan.TAG, "Front Radar：" + EventUtils.bytesToHexString(bydata));
                            if (CamaroOudiCan.this.mCarType == 248) {
                                if (bydata[3] >= 0 && bydata[3] <= 10) {
                                    BaseCan.m_stHeadRadarInfo[0] = (byte) CamaroOudiCan.this.iRadarArray_KLD[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 10) {
                                    BaseCan.m_stHeadRadarInfo[1] = (byte) CamaroOudiCan.this.iRadarArray_KLD[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 10) {
                                    BaseCan.m_stHeadRadarInfo[2] = (byte) CamaroOudiCan.this.iRadarArray_KLD[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 10) {
                                    BaseCan.m_stHeadRadarInfo[3] = (byte) CamaroOudiCan.this.iRadarArray_KLD[bydata[6]];
                                }
                            } else {
                                if (bydata[3] >= 0 && bydata[3] <= 7) {
                                    BaseCan.m_stHeadRadarInfo[0] = (byte) CamaroOudiCan.this.iRadarArray[bydata[3]];
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 6) {
                                    BaseCan.m_stHeadRadarInfo[1] = (byte) CamaroOudiCan.this.iRadarArray[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 6) {
                                    BaseCan.m_stHeadRadarInfo[2] = (byte) CamaroOudiCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 6) {
                                    BaseCan.m_stHeadRadarInfo[3] = (byte) CamaroOudiCan.this.iRadarArray[bydata[6]];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(CamaroOudiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBasicCmd(byte[] bydata) {
                            Log.i(CamaroOudiCan.TAG, "OnHandleCanBasicCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[4] & 128) > 0) {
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
                                CamaroOudiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCarSpeedCmd(byte[] bydata) {
                            Log.i(CamaroOudiCan.TAG, "OnHandleCarInfoBGCmd: " + EventUtils.bytesToHexString(bydata));
                            CamaroOudiCan.this.iCarSpeed = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                            CamaroOudiCan.this.byEngineSpeedL = bydata[4];
                            CamaroOudiCan.this.byEngineSpeedH = bydata[3];
                            byte[] bArr = {(byte) CamaroOudiCan.this.iCarSpeed, CamaroOudiCan.this.byEngineSpeedH, CamaroOudiCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            CamaroOudiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int i;
                            int iBIT_ON;
                            Log.i(CamaroOudiCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i2 = BaseCan.m_iWheelTrackData & 32767;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                int i3 = SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData;
                                if (CamaroOudiCan.this.mCarType == 248) {
                                    iBIT_ON = i3 / 14;
                                } else {
                                    iBIT_ON = i3 / EventUtils.CARTYPE_M650_LO;
                                }
                            } else {
                                if (CamaroOudiCan.this.mCarType == 248) {
                                    i = i2 / 14;
                                } else {
                                    i = i2 / EventUtils.CARTYPE_M650_LO;
                                }
                                iBIT_ON = BaseCan.BIT_ON(i, 7);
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
                            Log.i(CamaroOudiCan.TAG, "strCanVer: " + str);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanCarPannelKeyCmd_kld(byte[] bydata) {
                            Log.i(CamaroOudiCan.TAG, "OnHandleCanCarPannelKeyCmd_kld: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCan.receive_can_key_time = 0;
                                if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCan.iCanCar_button <= 255) {
                                        if (BaseCan.iCanCar_button == 1) {
                                            BaseCan.g_byKeyVal = 1;
                                        } else if (BaseCan.iCanCar_button == 2) {
                                            BaseCan.g_byKeyVal = 242;
                                        } else if (BaseCan.iCanCar_button == 3) {
                                            BaseCan.g_byKeyVal = 85;
                                        } else if (BaseCan.iCanCar_button == 4) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 5) {
                                            BaseCan.g_byKeyVal = 14;
                                        } else if (BaseCan.iCanCar_button == 6) {
                                            BaseCan.g_byKeyVal = 8;
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 7;
                                        } else if (BaseCan.iCanCar_button == 8) {
                                            BaseCan.g_byKeyVal = 20;
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            BaseCan.g_byKeyVal = 55;
                                        } else if (BaseCan.iCanCar_button == 11) {
                                            BaseCan.g_byKeyVal = 58;
                                        } else if (BaseCan.iCanCar_button == 13) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 14) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 16) {
                                            BaseCan.g_byKeyVal = 18;
                                        } else if (BaseCan.iCanCar_button == 17) {
                                            BaseCan.g_byKeyVal = 19;
                                        } else if (BaseCan.iCanCar_button == 18) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 19) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 33) {
                                            BaseCan.g_byKeyVal = 37;
                                        } else if (BaseCan.iCanCar_button == 34) {
                                            BaseCan.g_byKeyVal = 38;
                                        } else if (BaseCan.iCanCar_button == 35) {
                                            BaseCan.g_byKeyVal = 39;
                                        } else if (BaseCan.iCanCar_button == 36) {
                                            BaseCan.g_byKeyVal = 40;
                                        } else if (BaseCan.iCanCar_button == 37) {
                                            BaseCan.g_byKeyVal = 41;
                                        } else if (BaseCan.iCanCar_button == 38) {
                                            BaseCan.g_byKeyVal = 42;
                                        } else if (BaseCan.iCanCar_button == 39) {
                                            BaseCan.g_byKeyVal = 13;
                                        } else if (BaseCan.iCanCar_button == 40) {
                                            BaseCan.g_byKeyVal = 87;
                                        } else if (BaseCan.iCanCar_button == 41) {
                                            BaseCan.g_byKeyVal = 59;
                                        } else if (BaseCan.iCanCar_button == 42) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 43) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 44) {
                                            BaseCan.g_byKeyVal = 3;
                                        }
                                        BaseCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCan.receive_can_key_time++;
                                if (BaseCan.iCanCar_button == 16) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 18;
                                } else if (BaseCan.iCanCar_button == 17) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 19;
                                } else if (BaseCan.iCanCar_button == 18) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 7;
                                    }
                                } else if (BaseCan.iCanCar_button == 19) {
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
                            Log.i(CamaroOudiCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                CamaroOudiCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd_KLD(byte[] bydata) {
                            Log.i(CamaroOudiCan.TAG, "OnHandleCanAirCmd_KLD: " + EventUtils.bytesToHexString(bydata));
                            boolean z = false;
                            if ((bydata[3] & 128) > 0) {
                                CamaroOudiCan.this.mCarAirState.bAirOn = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CamaroOudiCan.this.mCarAirState.bAcOn = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                CamaroOudiCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                CamaroOudiCan.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                CamaroOudiCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                CamaroOudiCan.this.mCarAirState.bDualOn = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                CamaroOudiCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                CamaroOudiCan.this.mCarAirState.bRearOn = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                CamaroOudiCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                CamaroOudiCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                CamaroOudiCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                CamaroOudiCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            CamaroOudiCan.this.mCarAirState.byFunStrength = bydata[4] & 7;
                            if (CamaroOudiCan.this.mCarAirState.byFunStrength > 0) {
                                CamaroOudiCan.this.mCarAirState.bAirOn = true;
                            }
                            setAirTemp_KLD(bydata[5] & 255, bydata[6] & 255);
                            CamaroOudiCan.this.mCarAirState.byLeftAQSLevel = (bydata[7] >> 4) & 3;
                            CamaroOudiCan.this.mCarAirState.byRightAQSLevel = 3 & bydata[7];
                            boolean z2 = false;
                            for (int i = 0; i < 8; i++) {
                                if (bydata[i] != CamaroOudiCan.mAirDataold[i]) {
                                    z2 = true;
                                }
                                CamaroOudiCan.mAirDataold[i] = bydata[i];
                            }
                            if (BaseCan.bFirstRecAir) {
                                BaseCan.bFirstRecAir = false;
                                CamaroOudiCan.this.mHandler.sendEmptyMessage(4096);
                            } else {
                                z = z2;
                            }
                            if (z) {
                                CamaroOudiCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, CamaroOudiCan.this.mCarAirState);
                                CamaroOudiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void setAirTemp_KLD(int iLeft, int iRight) {
                            String string;
                            String string2;
                            if (iLeft == 0) {
                                string = CamaroOudiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft == 31) {
                                string = CamaroOudiCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (iLeft < 1 || iLeft > 29) ? "" : (((iLeft - 1) * 0.5f) + 18.0f) + "°C";
                            }
                            String strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, CamaroOudiCan.this.mbTmpUnitC);
                            if (!CamaroOudiCan.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            CamaroOudiCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            if (iRight == 0) {
                                string2 = CamaroOudiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRight == 31) {
                                string2 = CamaroOudiCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = (iRight < 1 || iRight > 29) ? "" : (((iRight - 1) * 0.5f) + 18.0f) + "°C";
                            }
                            CamaroOudiCan.this.mCarAirState.m_byRighTemp = CamaroOudiCan.this.mCarAirState.bAirOn ? EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, CamaroOudiCan.this.mbTmpUnitC) : "";
                        }

                        public void OnHandleCanBasicCmd_KLD(byte[] bydata) {
                            Log.i(CamaroOudiCan.TAG, "OnHandleCanBasicCmd_KLD: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 255) == 1) {
                                if ((bydata[4] & 16) > 0) {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 3);
                                } else {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3);
                                }
                                if ((bydata[4] & 4) > 0) {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 5);
                                } else {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5);
                                }
                                if ((bydata[4] & 8) > 0) {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 4);
                                } else {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4);
                                }
                                if ((bydata[4] & 1) > 0) {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 7);
                                } else {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7);
                                }
                                if ((bydata[4] & 2) > 0) {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 6);
                                } else {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6);
                                }
                                if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                    BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                    CamaroOudiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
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
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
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
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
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
        if (i4 == 0) {
            if (textView4 != null) {
                textView4.setText("");
            }
        } else if ((i4 == 1 || i4 == 2 || i4 == 3) && textView4 != null) {
            textView4.setText("" + i4);
        }
    }

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (horizonSeekBar != null) {
            if (level >= 9 || this.mCarAirState.bFanAuto) {
                horizonSeekBar.setDrawText("A");
            } else {
                horizonSeekBar.setDrawText("" + level);
            }
            horizonSeekBar.setProgress(level);
        }
    }

    public void sendQToCan(byte byItem, byte byItemArgument) {
        byte[] bArr = {-112, 1, 3};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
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
