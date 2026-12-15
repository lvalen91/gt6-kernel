package com.szchoiceway.canbus.Subaru;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.view.HorizonSeekBar;

/* JADX INFO: loaded from: classes.dex */
public class SubaruXvCan extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD_OD = 17;
    public static final byte CAN_BACK_RADAR_INFO_CMD_OD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_BASIC_INFO_CMD_OD = 40;
    public static final byte CAN_ENGINE_SPEED_CMD1 = 53;
    public static final byte CAN_FRONT_RADAR_INFO_CMD_OD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_KEY_CMD_OD = 33;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_VERSION_CMD_OD = 127;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    public static final byte CAN_WHEEL_TRACK_CMD_OD = 48;
    protected static final String TAG = "SubaruXvCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    public int[] iRadarArray;
    private Handler mHandler;
    protected SysInforModule mModel;
    private String strOutsideTmpBK;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static byte[] mAirDataold = new byte[9];

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public SubaruXvCan(Context context) {
        super(context);
        this.mModel = new SysInforModule();
        this.strOutsideTmpBK = "";
        this.iRadarArray = new int[5];
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Subaru.SubaruXvCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    SubaruXvCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4099) {
                    SubaruXvCan.this.showCarAirWnd();
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    SubaruXvCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    SubaruXvCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i == SubaruXvCan.WHAT_SEND_CAN_SYS_TIME_EVT && SubaruXvCan.this.bFirstPowerOn) {
                    SubaruXvCan.this.bFirstPowerOn = false;
                    SubaruXvCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    SubaruXvCan.this.sendQToCan((byte) 36, (byte) 0);
                    SubaruXvCan.this.sendQToCan((byte) 41, (byte) 0);
                    SubaruXvCan.this.sendQToCan((byte) 48, (byte) 0);
                }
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
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        Log.i(TAG, "***SubaruXvCan****");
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
        this.mCarAirView = setCarAirWnd(R.layout.activity_air_subaruxv_oudi);
        initView();
    }

    private void initView() {
        Log.i(TAG, "initView");
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnFanMid, R.id.btnFanDown, R.id.btnPower, R.id.btnFWndDefrost, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnRWnd, R.id.btnDual, R.id.btnFWndMaxDefrost, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnHuafen, R.id.btnRearLock, R.id.btnRUpWnd, R.id.btnManIcon, R.id.btnAQSInout, R.id.btnRearRearLock};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub, R.id.btnRearManIcon};
        for (int i = 0; i < 21; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        for (int i2 = 0; i2 < 11; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    public boolean isHorizontal() {
        return getResources().getConfiguration().orientation == 2;
    }

    private int getStatusBarHeight() {
        Resources resources = getResources();
        if (resources.getConfiguration().orientation == 1) {
            return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
        }
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height_landscape", "dimen", "android"));
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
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

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(SubaruXvCan.TAG, "onReceive WHAT_SHOW_WND");
                SubaruXvCan.this.mHandler.sendEmptyMessage(4099);
            } else {
                if (action.equals(EventUtils.WND_IN_TOP_EVENT) || action.equals("android.intent.action.LOCALE_CHANGED")) {
                    return;
                }
                if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                    SubaruXvCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                    SubaruXvCan.this.mHandler.sendEmptyMessage(4102);
                }
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Subaru.SubaruXvCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    SubaruXvCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Subaru.SubaruXvCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                SubaruXvCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(SubaruXvCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 17) {
                                OnHandleCanAirInfoCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                if (SubaruXvCan.this.mAirSupplierID == 21) {
                                    OnHandleCanWheelTrackODCmd(bydata);
                                    return;
                                } else {
                                    OnHandleCanVersionCmd(bydata);
                                    return;
                                }
                            }
                            if (b == 53) {
                                OnHandleCanEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b == 127) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 40) {
                                OnHandleCanBasicStatusCmd(bydata);
                                return;
                            }
                            if (b != 41) {
                                switch (b) {
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        OnHandleCanKeyCmd(bydata);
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
                                }
                                return;
                            }
                            OnHandleCanWheelTrackCmd(bydata);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(SubaruXvCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(SubaruXvCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                        } else if (BaseCan.iCanCar_button == 6) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 11) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 12) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 19) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 20) {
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
                                } else if (BaseCan.iCanCar_button == 19) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 8;
                                    }
                                } else if (BaseCan.iCanCar_button == 20) {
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
                            Log.i(SubaruXvCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                SubaruXvCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 255);
                            if ((bydata[3] & 128) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 6);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6);
                            }
                            if ((bydata[3] & 64) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 7);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7);
                            }
                            if ((bydata[3] & 32) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 4);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4);
                            }
                            if ((bydata[3] & 16) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 5);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5);
                            }
                            if ((bydata[3] & 8) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 3);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3);
                            }
                            if (SubaruXvCan.this.mAirSupplierID == 21) {
                                if ((bydata[3] & 4) > 0) {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 2);
                                } else {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2);
                                }
                            } else if ((bydata[3] & 1) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 2);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2);
                            }
                            Log.i(SubaruXvCan.TAG, "mbyDoorData: " + ((int) BaseCan.mbyDoorData));
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                SubaruXvCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCan.m_iWheelTrackData = ((bydata[4] & 127 & 255) * 256) + (bydata[3] & 255);
                            int i = BaseCan.m_iWheelTrackData;
                            if ((bydata[4] & 128) > 0) {
                                iBIT_ON = BaseCan.BIT_ON(i / 18, 7);
                            } else {
                                iBIT_ON = (4096 - i) / 18;
                            }
                            if (BaseCan.m_iWheelTrackData == 0) {
                                iBIT_ON = 0;
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    BaseCan.sendBroadcastCanDataExtra(SubaruXvCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            SubaruXvCan.this.iCarSpeed = bydata[5] & 255;
                            SubaruXvCan.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                            SubaruXvCan.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            byte[] bArr = {(byte) SubaruXvCan.this.iCarSpeed, bydata[3], bydata[4]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            SubaruXvCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCan.m_stBackRadarInfo[0] = (byte) SubaruXvCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCan.m_stBackRadarInfo[1] = (byte) SubaruXvCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCan.m_stBackRadarInfo[2] = (byte) SubaruXvCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCan.m_stBackRadarInfo[3] = (byte) SubaruXvCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(SubaruXvCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCan.m_stHeadRadarInfo[0] = (byte) SubaruXvCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCan.m_stHeadRadarInfo[1] = (byte) SubaruXvCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCan.m_stHeadRadarInfo[2] = (byte) SubaruXvCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCan.m_stHeadRadarInfo[3] = (byte) SubaruXvCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(SubaruXvCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(SubaruXvCan.TAG, "strCanVer: " + str);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirInfoCmd(byte[] bydata) {
                            String string;
                            String strLoadTempText;
                            Log.i(SubaruXvCan.TAG, "OnHandleCanAirInfoCmd:" + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            if ((bydata[3] & 64) > 0) {
                                SubaruXvCan.this.mCarAirState.bAcOn = true;
                            } else {
                                SubaruXvCan.this.mCarAirState.bAcOn = false;
                            }
                            if (((bydata[3] & 48) >> 4) == 1) {
                                SubaruXvCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                SubaruXvCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                SubaruXvCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                SubaruXvCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                SubaruXvCan.this.mCarAirState.bRearOn = true;
                            } else {
                                SubaruXvCan.this.mCarAirState.bRearOn = false;
                            }
                            byte b = bydata[4];
                            if (b == 1) {
                                SubaruXvCan.this.mCarAirState.bFunDirectHead = false;
                                SubaruXvCan.this.mCarAirState.bFunDirectLevel = true;
                                SubaruXvCan.this.mCarAirState.bFunDirectFoot = false;
                            } else if (b == 2) {
                                SubaruXvCan.this.mCarAirState.bFunDirectHead = false;
                                SubaruXvCan.this.mCarAirState.bFunDirectLevel = true;
                                SubaruXvCan.this.mCarAirState.bFunDirectFoot = true;
                            } else if (b == 3) {
                                SubaruXvCan.this.mCarAirState.bFunDirectHead = false;
                                SubaruXvCan.this.mCarAirState.bFunDirectLevel = false;
                                SubaruXvCan.this.mCarAirState.bFunDirectFoot = true;
                            } else if (b == 4) {
                                SubaruXvCan.this.mCarAirState.bFunDirectHead = true;
                                SubaruXvCan.this.mCarAirState.bFunDirectLevel = false;
                                SubaruXvCan.this.mCarAirState.bFunDirectFoot = true;
                            } else if (b == 5) {
                                SubaruXvCan.this.mCarAirState.bFunDirectHead = true;
                                SubaruXvCan.this.mCarAirState.bFunDirectLevel = false;
                                SubaruXvCan.this.mCarAirState.bFunDirectFoot = false;
                            } else {
                                SubaruXvCan.this.mCarAirState.bFunDirectHead = false;
                                SubaruXvCan.this.mCarAirState.bFunDirectLevel = false;
                                SubaruXvCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            SubaruXvCan.this.mCarAirState.byFunStrength = bydata[5] & 255;
                            if (SubaruXvCan.this.mCarAirState.byFunStrength > 0) {
                                SubaruXvCan.this.mCarAirState.bAirOn = true;
                            } else {
                                SubaruXvCan.this.mCarAirState.bAirOn = false;
                            }
                            int i = bydata[6] & 255;
                            int i2 = bydata[7] & 255;
                            String string2 = "";
                            if (i == 0) {
                                string = SubaruXvCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (i == 30) {
                                string = SubaruXvCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (i < 1 || i > 29) ? "" : ((((double) i) * 0.5d) + 17.0d) + "°C";
                            }
                            SubaruXvCan.this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, SubaruXvCan.this.mbTmpUnitC);
                            if (i2 == 0) {
                                string2 = SubaruXvCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (i2 == 30) {
                                string2 = SubaruXvCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (i2 >= 1 && i2 <= 29) {
                                string2 = ((((double) i2) * 0.5d) + 17.0d) + "°C";
                            }
                            SubaruXvCan.this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, SubaruXvCan.this.mbTmpUnitC);
                            if ((bydata[8] & 255) == 255) {
                                strLoadTempText = "--°C";
                            } else if ((bydata[8] & 255) == 254) {
                                strLoadTempText = " ";
                            } else {
                                strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), ((bydata[8] & 255) - 40) + "°C", SubaruXvCan.this.mbTmpUnitC);
                            }
                            if (!SubaruXvCan.this.strOutsideTmpBK.equals(strLoadTempText)) {
                                SubaruXvCan.this.strOutsideTmpBK = strLoadTempText;
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                SubaruXvCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            boolean z = false;
                            for (int i3 = 0; i3 < 8; i3++) {
                                if (bydata[i3] != SubaruXvCan.mAirDataold[i3]) {
                                    z = true;
                                }
                                SubaruXvCan.mAirDataold[i3] = bydata[i3];
                            }
                            if (z) {
                                SubaruXvCan.this.mHandler.sendEmptyMessage(4099);
                                SubaruXvCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, SubaruXvCan.this.mCarAirState);
                                SubaruXvCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackODCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCan.m_iWheelTrackData = ((bydata[3] & 127 & 255) * 256) + (bydata[4] & 255);
                            int i = BaseCan.m_iWheelTrackData & 32767;
                            if ((bydata[3] & 128) > 0) {
                                iBIT_ON = i / EventUtils.CARTYPE_LISHI;
                            } else {
                                iBIT_ON = BaseCan.BIT_ON(i / EventUtils.CARTYPE_LISHI, 7);
                            }
                            if (BaseCan.m_iWheelTrackData == 0) {
                                iBIT_ON = 0;
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    BaseCan.sendBroadcastCanDataExtra(SubaruXvCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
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

    public void OnRefreshCanAirInfo() {
        boolean z;
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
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
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftTemp);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightTemp);
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.m_byLeftTemp = "";
            this.mCarAirState.m_byRighTemp = "";
        }
        if (textView != null) {
            textView.setText(this.mCarAirState.m_byLeftTemp);
        }
        if (textView2 != null) {
            textView2.setText(this.mCarAirState.m_byRighTemp);
        }
        setAirFanLevel(this.mCarAirState.byFunStrength);
    }

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar;
        if (this.mCarAirView == null || (horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel)) == null) {
            return;
        }
        if (level >= 9) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }
}
