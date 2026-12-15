package com.szchoiceway.canbus.XianDai;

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
import android.os.UserHandle;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Calendar;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class BnrSonataCan extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_AVM_INFO_CMD = 107;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_AIR_CLEAR_INFO_CMD = 108;
    public static final byte CAN_CAR_SEAT_INFO_CMD = 42;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 106;
    public static final byte CAN_CUR_TRIP_INFO_CMD = 30;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_HIS_TRIP_INFO_CMD = 29;
    public static final byte CAN_HYBRID_INDICATE_CMD = 31;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_PAST_FIFTEEN_TRIP_INFO_CMD = 39;
    public static final byte CAN_PWR_AMP_INFO_CMD = 49;
    public static final byte CAN_PWR_AMP_SYS_INFO_CMD = 50;
    public static final byte CAN_SEAT_HOT_CMD = 53;
    public static final byte CAN_SPEED_CMD = 22;
    public static final byte CAN_TPMS_INFO_CMD = 37;
    public static final byte CAN_TRIP_INFO_CMD = 40;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 103;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 38;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 104;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    protected static final String TAG = "BnrSonataCan";
    private static final int WHAT_360_CAMERA_STATE = 4358;
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private boolean b360Enable;
    int downUpState;
    public int[] iRadarArray;
    private BnrCamryClickEvent mBnrCamryEvt;
    private Handler mHandler;
    protected SysInforModule mModel;
    int mScreenHeight;
    int mScreenWidth;
    int mX;
    int mXpos;
    int mY;
    int mYpos;
    public static com.szchoiceway.canbus.FengTian.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FengTian.stBasicInfo();
    private static byte[] m_stBackRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stHeadRadarInfo = {-96, -96, -96, -96};
    private static byte[] mAirDataold = new byte[9];

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public BnrSonataCan(Context context) {
        super(context);
        this.mModel = new SysInforModule();
        this.iRadarArray = new int[5];
        this.mBnrCamryEvt = new BnrCamryClickEvent();
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
        this.b360Enable = false;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.XianDai.BnrSonataCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    if (messageObtainMessage.arg2 == 1) {
                        BnrSonataCan.this.sendBuickCarKey(msg.arg1, (byte) 2);
                    } else {
                        BnrSonataCan.this.sendBuickAirkey(msg.arg1, (byte) 2);
                    }
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                    return;
                }
                if (i == 4099) {
                    BnrSonataCan.this.showCarAirWnd();
                    return;
                }
                if (i == 4101) {
                    View view = BnrSonataCan.this.mCarAirView;
                    return;
                }
                if (i == BnrSonataCan.WHAT_360_CAMERA_STATE) {
                    BnrSonataCan.this.startCAMActivity(true);
                    return;
                }
                if (i == 4096) {
                    BnrSonataCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i != 4097) {
                    switch (i) {
                        case 4146:
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                            BnrSonataCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            BnrSonataCan.this.sendQToCan((byte) 36, (byte) 0);
                            BnrSonataCan.this.sendQToCan((byte) 48, (byte) 0);
                            BnrSonataCan.this.sendQToCan((byte) 85, (byte) 0);
                            break;
                        case BnrSonataCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            try {
                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    BnrSonataCan.this.sendQToCanbnr((byte) 38);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            if (BnrSonataCan.this.mAirSupplierID != 0) {
                                BnrSonataCan.this.mHandler.removeMessages(BnrSonataCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                                BnrSonataCan.this.mHandler.sendEmptyMessageDelayed(BnrSonataCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                            }
                            if (BnrSonataCan.this.bFirstPowerOn) {
                                BnrSonataCan.this.bFirstPowerOn = false;
                                BnrSonataCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                BnrSonataCan.this.SendCmdLstToCanbus(new byte[]{-30, 1, 0});
                                BnrSonataCan.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                                BnrSonataCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                                BnrSonataCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                BnrSonataCan.this.sendQToCan((byte) 48, (byte) 0);
                                BnrSonataCan.this.sendQToCan((byte) 82, (byte) 0);
                                BnrSonataCan.this.sendQToCan((byte) 36, (byte) 0);
                                BnrSonataCan.this.sendQToCan((byte) 85, (byte) 0);
                                BnrSonataCan.this.sendQToCan((byte) 33, (byte) 0);
                                BnrSonataCan.this.LoadCanSndSet();
                                BnrSonataCan.this.sendOldCrownAmp();
                            }
                            break;
                        case BnrSonataCan.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                            BnrSonataCan.this.mHandler.removeMessages(BnrSonataCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                            BnrSonataCan.this.mHandler.sendEmptyMessageDelayed(BnrSonataCan.WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
                            if (BnrSonataCan.this.mCarType == 203 || BnrSonataCan.this.mCarType == 204) {
                                BnrSonataCan.this.sendSysRTCTimerToIX45Can();
                            } else {
                                BnrSonataCan.this.sendSysRTCTimerToRWRX5Can();
                            }
                            break;
                    }
                    return;
                }
                Log.i(BnrSonataCan.TAG, "WHAT_AUTO_EXIT");
                BnrSonataCan.this.hideCarAirWnd();
            }
        };
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 2;
        iArr[2] = 30;
        iArr[3] = 60;
        iArr[4] = 110;
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        if (this.mCarType == 334 || this.mCarType == 203 || this.mCarType == 204) {
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
        }
        Log.i(TAG, "***BnrSonataCan****");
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
        if (this.mCarType == 103) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_sonata_low);
        } else if (this.mCarType == 77 || this.mCarType == 76) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_sonata_hi);
        } else if (this.mCarType == 60) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_sonata_low);
        } else if (this.mCarType == 104 || this.mCarType == 79) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_camry_low);
        } else if (this.mCarType == 1600 || this.mCarType == 1610) {
            this.mCarAirView = setCarAirWnd(R.layout.u3_air_main);
        } else if (this.mCarType == 215) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_ix35_2018_with_seathot);
        } else if (this.mCarType == 203 || this.mCarType == 204) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_ix45_bnr);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_camry_low);
        }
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
                viewFindViewById.setOnClickListener(this.mBnrCamryEvt);
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mBnrCamryEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    class BnrCamryClickEvent implements View.OnClickListener, View.OnTouchListener {
        BnrCamryClickEvent() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:23:0x003e  */
        /* JADX WARN: Code duplicated, block: B:25:0x0049  */
        /* JADX WARN: Code duplicated, block: B:26:0x006a  */
        /* JADX WARN: Code duplicated, block: B:28:0x0070  */
        /* JADX WARN: Code duplicated, block: B:30:0x007b  */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            int i;
            int i2 = 3;
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    i2 = 10;
                    if (event.getAction() == 0) {
                        BnrSonataCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            BnrSonataCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage = BnrSonataCan.this.mHandler.obtainMessage();
                            messageObtainMessage.what = 508;
                            messageObtainMessage.arg1 = i2;
                            messageObtainMessage.arg2 = 2;
                            BnrSonataCan.this.mHandler.sendMessageDelayed(messageObtainMessage, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        BnrSonataCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            BnrSonataCan.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    i2 = 9;
                    if (event.getAction() == 0) {
                        BnrSonataCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            BnrSonataCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage2 = BnrSonataCan.this.mHandler.obtainMessage();
                            messageObtainMessage2.what = 508;
                            messageObtainMessage2.arg1 = i2;
                            messageObtainMessage2.arg2 = 2;
                            BnrSonataCan.this.mHandler.sendMessageDelayed(messageObtainMessage2, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        BnrSonataCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            BnrSonataCan.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (event.getAction() == 0) {
                        BnrSonataCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            BnrSonataCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage3 = BnrSonataCan.this.mHandler.obtainMessage();
                            messageObtainMessage3.what = 508;
                            messageObtainMessage3.arg1 = i2;
                            messageObtainMessage3.arg2 = 2;
                            BnrSonataCan.this.mHandler.sendMessageDelayed(messageObtainMessage3, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        BnrSonataCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            BnrSonataCan.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    i2 = 2;
                    if (event.getAction() == 0) {
                        BnrSonataCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            BnrSonataCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage4 = BnrSonataCan.this.mHandler.obtainMessage();
                            messageObtainMessage4.what = 508;
                            messageObtainMessage4.arg1 = i2;
                            messageObtainMessage4.arg2 = 2;
                            BnrSonataCan.this.mHandler.sendMessageDelayed(messageObtainMessage4, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        BnrSonataCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            BnrSonataCan.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (BnrSonataCan.this.mCarType != 17 && BnrSonataCan.this.mCarType != 71) {
                        i = 5;
                        i2 = i;
                    }
                    if (event.getAction() == 0) {
                        BnrSonataCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            BnrSonataCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage5 = BnrSonataCan.this.mHandler.obtainMessage();
                            messageObtainMessage5.what = 508;
                            messageObtainMessage5.arg1 = i2;
                            messageObtainMessage5.arg2 = 2;
                            BnrSonataCan.this.mHandler.sendMessageDelayed(messageObtainMessage5, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        BnrSonataCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            BnrSonataCan.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (BnrSonataCan.this.mCarType == 17 || BnrSonataCan.this.mCarType == 71) {
                        i2 = 2;
                    } else {
                        i = 4;
                        i2 = i;
                    }
                    if (event.getAction() == 0) {
                        BnrSonataCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            BnrSonataCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage6 = BnrSonataCan.this.mHandler.obtainMessage();
                            messageObtainMessage6.what = 508;
                            messageObtainMessage6.arg1 = i2;
                            messageObtainMessage6.arg2 = 2;
                            BnrSonataCan.this.mHandler.sendMessageDelayed(messageObtainMessage6, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        BnrSonataCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            BnrSonataCan.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            int i = 2;
            int i2 = 3;
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    BnrSonataCan.this.sendBuickAirkey(23, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(23, (byte) 0);
                    break;
                case R.id.btnAQS /* -1609955061 */:
                    BnrSonataCan.this.sendBuickAirkey(27, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(27, (byte) 0);
                    break;
                case R.id.btnAQSInout /* -1609955060 */:
                    BnrSonataCan.this.sendBuickAirkey(25, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    BnrSonataCan.this.sendBuickAirkey(21, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(21, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    BnrSonataCan.this.sendBuickAirkey(25, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    BnrSonataCan.this.sendBuickAirkey(33, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(33, (byte) 0);
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    BnrSonataCan.this.sendBuickAirkey(32, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(32, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    BnrSonataCan.this.sendBuickAirkey(16, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(16, (byte) 0);
                    break;
                case R.id.btnECO /* -1609954841 */:
                    BnrSonataCan.this.sendBuickAirkey(28, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(28, (byte) 0);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    BnrSonataCan.this.sendBuickAirkey(18, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(18, (byte) 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    BnrSonataCan.this.sendBuickAirkey(19, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(19, (byte) 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    BnrSonataCan.this.sendBuickAirkey(10, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(10, (byte) 0);
                    BnrSonataCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    BnrSonataCan.this.sendBuickAirkey(8, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(8, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    BnrSonataCan.this.sendBuickAirkey(7, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(7, (byte) 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    BnrSonataCan.this.sendBuickAirkey(9, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(9, (byte) 0);
                    BnrSonataCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    if (BnrSonataCan.this.mCarType == 215) {
                        BnrSonataCan.this.sendBuickAirkey(37, (byte) 1);
                        BnrSonataCan.this.sendBuickAirkey(37, (byte) 0);
                    } else {
                        BnrSonataCan.this.sendBuickAirkey(32, (byte) 1);
                        BnrSonataCan.this.sendBuickAirkey(32, (byte) 0);
                    }
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    BnrSonataCan.this.sendBuickAirkey(3, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(3, (byte) 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    BnrSonataCan.this.sendBuickAirkey(2, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(2, (byte) 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    if (BnrSonataCan.this.mCarType == 215) {
                        BnrSonataCan.this.sendBuickAirkey(33, (byte) 1);
                        BnrSonataCan.this.sendBuickAirkey(33, (byte) 0);
                    } else {
                        BnrSonataCan.this.sendBuickAirkey(11, (byte) 1);
                        BnrSonataCan.this.sendBuickAirkey(11, (byte) 0);
                    }
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    BnrSonataCan.this.sendBuickAirkey(7, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(7, (byte) 0);
                    break;
                case R.id.btnMode /* -1609954699 */:
                    BnrSonataCan.this.sendBuickAirkey(7, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(7, (byte) 0);
                    break;
                case R.id.btnNanoe /* -1609954692 */:
                    BnrSonataCan.this.sendBuickAirkey(33, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(33, (byte) 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    BnrSonataCan.this.sendBuickAirkey(1, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(1, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    BnrSonataCan.this.sendBuickAirkey(20, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(20, (byte) 0);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    BnrSonataCan.this.sendBuickAirkey(41, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(41, (byte) 0);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    BnrSonataCan.this.sendBuickAirkey(40, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(40, (byte) 0);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    BnrSonataCan.this.sendBuickAirkey(39, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(39, (byte) 0);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    BnrSonataCan.this.sendBuickAirkey(38, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(38, (byte) 0);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    BnrSonataCan.this.sendBuickAirkey(42, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(42, (byte) 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (BnrSonataCan.this.mCarType != 17 && BnrSonataCan.this.mCarType != 71) {
                        i2 = 5;
                    }
                    BnrSonataCan.this.sendBuickAirkey(i2, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(i2, (byte) 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (BnrSonataCan.this.mCarType != 17 && BnrSonataCan.this.mCarType != 71) {
                        i = 4;
                    }
                    BnrSonataCan.this.sendBuickAirkey(i, (byte) 1);
                    BnrSonataCan.this.sendBuickAirkey(i, (byte) 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    if (BnrSonataCan.this.mCarType == 215) {
                        BnrSonataCan.this.sendBuickAirkey(35, (byte) 1);
                        BnrSonataCan.this.sendBuickAirkey(35, (byte) 0);
                    } else {
                        BnrSonataCan.this.sendBuickAirkey(13, (byte) 1);
                        BnrSonataCan.this.sendBuickAirkey(13, (byte) 0);
                    }
                    break;
            }
        }
    }

    public void sendBuickAirkey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -32;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[8];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendBuickCarKey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -31;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[8];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {-64, 2, 1, 1};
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
            bArr[2] = 12;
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
                bArr[4] = (byte) (radioBand + 1);
                bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[6] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[7] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            } else {
                if (radioBand == 3) {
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

    public void SendMediaInfo(int iMode) {
        if (iMode == 40 || iMode == 10 || iMode == 11) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 6) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 7) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 5) {
            SendCmdLstToCanbus(new byte[]{-64, 2, 6, 18});
            try {
                Thread.sleep(100L);
                return;
            } catch (Exception e) {
                Log.e(TAG, "SendMediaInfo error " + e.toString());
                return;
            }
        }
        if (iMode == 3) {
            SendCmdLstToCanbus(new byte[]{-64, 2, 8, 19});
            try {
                Thread.sleep(100L);
            } catch (Exception e2) {
                Log.e(TAG, "SendMediaInfo error " + e2.toString());
            }
        }
    }

    public void SendVolInfo() {
        byte mainVolval;
        byte[] bArr = {-60, 1, 0};
        boolean zIsMuteOn = false;
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                mainVolval = 0;
            } else {
                mainVolval = mApp.getEvtService().getMainVolval();
                try {
                    zIsMuteOn = mApp.getEvtService().IsMuteOn();
                } catch (RemoteException e) {
                    e = e;
                    e.printStackTrace();
                }
            }
        } catch (RemoteException e2) {
            e = e2;
            mainVolval = 0;
        }
        if (zIsMuteOn) {
            bArr[2] = (byte) BIT_ON(mainVolval, 7);
        } else {
            bArr[2] = mainVolval;
        }
        SendCmdLstToCanbus(bArr);
    }

    public void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_START_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_END_EVT);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        intentFilter.addAction(EventUtils.MCU_MSG_MUTE_STATE);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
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
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                BnrSonataCan.this.mBaseHandler.removeMessages(4097);
                BnrSonataCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(BnrSonataCan.TAG, "onReceive WHAT_SHOW_WND");
                BnrSonataCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                BnrSonataCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                BnrSonataCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                BnrSonataCan.this.mHandler.sendEmptyMessage(4102);
                return;
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                BnrSonataCan.this.SendRadioInfo(1);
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
                        int secFromPosition = BnrSonataCan.this.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        int minFromPosition = BnrSonataCan.this.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        byte[] bArr = {-64, 8, 8, 19, 0, 0, 0, 0, 0, 0};
                        bArr[4] = (byte) (validCurTrack & 255);
                        bArr[5] = (byte) ((validCurTrack >> 8) & 255);
                        bArr[6] = (byte) (validTotTrack & 255);
                        bArr[7] = (byte) ((validTotTrack >> 8) & 255);
                        bArr[8] = (byte) minFromPosition;
                        bArr[9] = (byte) secFromPosition;
                        BnrSonataCan.this.SendCmdLstToCanbus(bArr);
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
                    Log.i(BnrSonataCan.TAG, "****iValidMode**** == " + validMode2);
                    BnrSonataCan.this.SendModeInfo(validMode2);
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                BnrSonataCan.this.SendVolInfo();
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                BnrSonataCan.this.mX = intent.getIntExtra("xx", 0);
                BnrSonataCan.this.mY = intent.getIntExtra("yy", 0);
                BnrSonataCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                BnrSonataCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                BnrSonataCan.this.downUpState = intent.getIntExtra("State", 0);
                Log.i(BnrSonataCan.TAG, "mX = " + BnrSonataCan.this.mX + ", mY = " + BnrSonataCan.this.mY);
                if (BnrSonataCan.this.mCustomerType == 10) {
                    if (BnrSonataCan.this.mCarType == 77 || BnrSonataCan.this.mCarType == 76 || BnrSonataCan.this.mCarType == 60) {
                        BnrSonataCan bnrSonataCan = BnrSonataCan.this;
                        bnrSonataCan.mXpos = (int) (((((double) bnrSonataCan.mX) * 1.0d) / ((double) BnrSonataCan.this.mScreenWidth)) * 255.0d);
                        BnrSonataCan bnrSonataCan2 = BnrSonataCan.this;
                        bnrSonataCan2.mYpos = (int) (((((double) bnrSonataCan2.mY) * 1.0d) / ((double) BnrSonataCan.this.mScreenHeight)) * 255.0d);
                        BnrSonataCan bnrSonataCan3 = BnrSonataCan.this;
                        bnrSonataCan3.SendDvdIR(bnrSonataCan3.mXpos, BnrSonataCan.this.mYpos);
                    }
                }
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.XianDai.BnrSonataCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    BnrSonataCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.XianDai.BnrSonataCan.1.1
                        public void OnHandleCanPastFifteenHistoryTripInfoCmd(byte[] bydata) {
                        }

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                BnrSonataCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(BnrSonataCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 22) {
                                OnHandleCanSpeedIx35Cmd(bydata);
                            }
                            if (b == 53) {
                                OnHandleCanSeatHotCmd(bydata);
                                return;
                            }
                            if (b == 103) {
                                OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b == 104) {
                                OnHandleCanCarEngineSpeedCmd(bydata);
                                return;
                            }
                            switch (b) {
                                case 29:
                                    OnHandleCanHistoryTripInfoCmd(bydata);
                                    break;
                                case 30:
                                    OnHandleCanCurrentTripInfoCmd(bydata);
                                    break;
                                case 31:
                                    OnHandleCanHybridIndicateCmd(bydata);
                                    break;
                                case 32:
                                    OnHandleCanKeyCmd(bydata);
                                    break;
                                case 33:
                                    OnHandleCanAirCmd(bydata);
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
                                case 37:
                                    OnHandleCanTpmsInfoCmd(bydata);
                                    break;
                                case 38:
                                    if (BnrSonataCan.this.mCarType != 334) {
                                        OnHandleCanWheelTrackCmd(bydata);
                                        break;
                                    }
                                    break;
                                case 39:
                                    if (BnrSonataCan.this.mCarType == 123 || BnrSonataCan.this.mCarType == 215 || BnrSonataCan.this.mCarType == 203 || BnrSonataCan.this.mCarType == 204) {
                                        OnHandleCanOutSideTempCmd(bydata);
                                    } else {
                                        OnHandleCanPastFifteenHistoryTripInfoCmd(bydata);
                                    }
                                    break;
                                case 40:
                                    OnHandleCanTripInfoCmd(bydata);
                                    break;
                                case 41:
                                    if (BnrSonataCan.this.mCarType != 123) {
                                        OnHandleCanWheelTrackCmd(bydata);
                                    }
                                    break;
                                case 42:
                                    OnHandleCanSeatIx35Cmd(bydata);
                                    break;
                                default:
                                    switch (b) {
                                        case 48:
                                            OnHandleCanVersionCmd(bydata);
                                            break;
                                        case 49:
                                            OnHandleCanPwrAMPInfoCmd(bydata);
                                            break;
                                        case 50:
                                            OnHandleCanPwrAMPSysInfoCmd(bydata);
                                            break;
                                        default:
                                            switch (b) {
                                                case 106:
                                                    OnHandleCanCarSpeedInfoCmd(bydata);
                                                    break;
                                                case 107:
                                                    OnHandleCan360InfoCmd(bydata);
                                                    break;
                                                case 108:
                                                    OnHandleCanAirClearIx35Cmd(bydata);
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                        }

                        public void OnHandleCan360InfoCmd(byte[] bydata) {
                            Log.i(BnrSonataCan.TAG, "OnHandleCan360InfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null || bydata.length < 4) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                BnrSonataCan.this.mHandler.removeMessages(BnrSonataCan.WHAT_360_CAMERA_STATE);
                                BnrSonataCan.this.mHandler.sendEmptyMessageDelayed(BnrSonataCan.WHAT_360_CAMERA_STATE, 800L);
                            } else {
                                BnrSonataCan.this.mHandler.removeMessages(BnrSonataCan.WHAT_360_CAMERA_STATE);
                                BnrSonataCan.this.startCAMActivity(false);
                            }
                            Intent intent = new Intent(EventUtils.ZXW_ACTION_CAR_360_EVT);
                            intent.putExtra(EventUtils.ZXW_ACTION_CAR_360_EVT_DATA, bydata);
                            BnrSonataCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanAirClearIx35Cmd(byte[] bydata) {
                            Log.i(BnrSonataCan.TAG, "OnHandleCanAirClearIx35Cmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) > 0) {
                                BnrSonataCan.this.mCarAirState.bHuaFenOn = true;
                            } else {
                                BnrSonataCan.this.mCarAirState.bHuaFenOn = false;
                            }
                            BnrSonataCan.this.mHandler.sendEmptyMessage(4096);
                        }

                        public void OnHandleCanSeatIx35Cmd(byte[] bydata) {
                            Log.i(BnrSonataCan.TAG, "OnHandleCanSeatIx35Cmd: " + EventUtils.bytesToHexString(bydata));
                            BnrSonataCan.this.mCarAirState.byLeftAQSLevel = bydata[3] & 7;
                            BnrSonataCan.this.mCarAirState.byRightAQSLevel = bydata[4] & 7;
                            BnrSonataCan.this.mHandler.sendEmptyMessage(4096);
                        }

                        public void OnHandleCanSpeedIx35Cmd(byte[] bydata) {
                            Log.i(BnrSonataCan.TAG, "OnHandleCanSpeedIx35Cmd: " + EventUtils.bytesToHexString(bydata));
                            BnrSonataCan bnrSonataCan = BnrSonataCan.this;
                            com.szchoiceway.canbus.FengTian.stBasicInfo stbasicinfo = BnrSonataCan.m_stBasicInfo;
                            int i = (((bydata[4] & 255) * 256) + (bydata[3] & 255)) / 16;
                            stbasicinfo.iSpeedVal = i;
                            bnrSonataCan.iCarSpeed = i;
                            byte[] bArr = {(byte) BnrSonataCan.this.iCarSpeed, BnrSonataCan.this.byEngineSpeedH, BnrSonataCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BnrSonataCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanOutSideTempCmd(byte[] bydata) {
                            int i;
                            Log.i(BnrSonataCan.TAG, "OnHandleCanOutSideTempCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                i = ((bydata[3] & 255) - 255) - 1;
                            } else {
                                i = bydata[3];
                            }
                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                            BnrSonataCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(BnrSonataCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(BnrSonataCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                        } else if (BaseCan.iCanCar_button == 8 || BaseCan.iCanCar_button == 9 || BaseCan.iCanCar_button == 10) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 13) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 14) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 15) {
                                            BaseCan.g_byKeyVal = 1;
                                        } else if (BaseCan.iCanCar_button == 16) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 18) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 23) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 24) {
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
                            Log.i(BnrSonataCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                BnrSonataCan.this.sendBroadcastCanKeyExtra(BnrSonataCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCan.mbyDoorData = (byte) (bydata[4] & 248);
                            if (BnrSonataCan.this.bYouTai) {
                                if ((bydata[4] & 1) > 0) {
                                    BnrSonataCan.m_stBasicInfo.bDoorFLeftOn = true;
                                } else {
                                    BnrSonataCan.m_stBasicInfo.bDoorFLeftOn = false;
                                }
                                if ((bydata[4] & 2) > 0) {
                                    BnrSonataCan.m_stBasicInfo.bDoorFRightOn = true;
                                } else {
                                    BnrSonataCan.m_stBasicInfo.bDoorFRightOn = false;
                                }
                            } else {
                                if ((bydata[4] & 2) > 0) {
                                    BnrSonataCan.m_stBasicInfo.bDoorFRightOn = true;
                                } else {
                                    BnrSonataCan.m_stBasicInfo.bDoorFRightOn = false;
                                }
                                if ((bydata[4] & 1) > 0) {
                                    BnrSonataCan.m_stBasicInfo.bDoorFLeftOn = true;
                                } else {
                                    BnrSonataCan.m_stBasicInfo.bDoorFLeftOn = false;
                                }
                            }
                            if ((bydata[4] & 8) > 0) {
                                BnrSonataCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                BnrSonataCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                BnrSonataCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                BnrSonataCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                BnrSonataCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                BnrSonataCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                BnrSonataCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                BnrSonataCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                BnrSonataCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                BnrSonataCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (BnrSonataCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                            }
                            if (BnrSonataCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (BnrSonataCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (BnrSonataCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (BnrSonataCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (BnrSonataCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                BnrSonataCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(BnrSonataCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = bydata[3] & 255;
                            int i = BaseCan.m_iWheelTrackData & 255;
                            if ((BaseCan.m_iWheelTrackData & 128) > 0) {
                                iBIT_ON = (255 - BaseCan.m_iWheelTrackData) / 3;
                            } else {
                                iBIT_ON = BaseCan.BIT_ON(i / 3, 7);
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BnrSonataCan.m_stBackRadarInfo[0] = (byte) BnrSonataCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BnrSonataCan.m_stBackRadarInfo[1] = (byte) BnrSonataCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BnrSonataCan.m_stBackRadarInfo[2] = (byte) BnrSonataCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BnrSonataCan.m_stBackRadarInfo[3] = (byte) BnrSonataCan.this.iRadarArray[bydata[6]];
                            }
                            if ((bydata[7] & 128) > 0) {
                                BnrSonataCan.m_stBasicInfo.bRadarShowOn = 1;
                            } else {
                                BnrSonataCan.m_stBasicInfo.bRadarShowOn = 0;
                            }
                            if ((bydata[7] & 64) > 0) {
                                BnrSonataCan.m_stBasicInfo.bRadarDistanceFar = 1;
                            } else {
                                BnrSonataCan.m_stBasicInfo.bRadarDistanceFar = 0;
                            }
                            BnrSonataCan.m_stBasicInfo.byRadarVolVal = bydata[7] & 7;
                            byte[] bArr = {1, BnrSonataCan.m_stHeadRadarInfo[0], BnrSonataCan.m_stHeadRadarInfo[1], BnrSonataCan.m_stHeadRadarInfo[2], BnrSonataCan.m_stHeadRadarInfo[3], BnrSonataCan.m_stBackRadarInfo[0], BnrSonataCan.m_stBackRadarInfo[1], BnrSonataCan.m_stBackRadarInfo[2], BnrSonataCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(BnrSonataCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BnrSonataCan.m_stHeadRadarInfo[0] = (byte) BnrSonataCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BnrSonataCan.m_stHeadRadarInfo[1] = (byte) BnrSonataCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BnrSonataCan.m_stHeadRadarInfo[2] = (byte) BnrSonataCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BnrSonataCan.m_stHeadRadarInfo[3] = (byte) BnrSonataCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BnrSonataCan.m_stHeadRadarInfo[0], BnrSonataCan.m_stHeadRadarInfo[1], BnrSonataCan.m_stHeadRadarInfo[2], BnrSonataCan.m_stHeadRadarInfo[3], BnrSonataCan.m_stBackRadarInfo[0], BnrSonataCan.m_stBackRadarInfo[1], BnrSonataCan.m_stBackRadarInfo[2], BnrSonataCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(BnrSonataCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(BnrSonataCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            Log.i(BnrSonataCan.TAG, "******mAirSupplierID*****: " + BnrSonataCan.this.mAirSupplierID);
                            if (BnrSonataCan.this.mAirSupplierID == 1 || BnrSonataCan.this.mAirSupplierID == 18 || BnrSonataCan.this.mAirSupplierID == 12) {
                                if ((bydata[3] & 128) > 0) {
                                    BnrSonataCan.this.mCarAirState.bAirOn = true;
                                } else {
                                    BnrSonataCan.this.mCarAirState.bAirOn = false;
                                }
                                if ((bydata[3] & 64) > 0) {
                                    BnrSonataCan.this.mCarAirState.bAcOn = true;
                                } else {
                                    BnrSonataCan.this.mCarAirState.bAcOn = false;
                                }
                                if ((bydata[3] & 32) > 0) {
                                    BnrSonataCan.this.mCarAirState.bOutCircleOn = true;
                                } else {
                                    BnrSonataCan.this.mCarAirState.bOutCircleOn = false;
                                }
                                if ((bydata[3] & 16) > 0) {
                                    BnrSonataCan.this.mCarAirState.bBigAutoOn = true;
                                } else {
                                    BnrSonataCan.this.mCarAirState.bBigAutoOn = false;
                                }
                                if ((bydata[3] & 8) > 0) {
                                    BnrSonataCan.this.mCarAirState.bSmallAutoOn = true;
                                } else {
                                    BnrSonataCan.this.mCarAirState.bSmallAutoOn = false;
                                }
                                if ((bydata[3] & 4) > 0) {
                                    BnrSonataCan.this.mCarAirState.bDualOn = true;
                                } else {
                                    BnrSonataCan.this.mCarAirState.bDualOn = false;
                                }
                                if ((bydata[3] & 1) > 0) {
                                    BnrSonataCan.this.mCarAirState.bMaxFrontOn = true;
                                } else {
                                    BnrSonataCan.this.mCarAirState.bMaxFrontOn = false;
                                }
                                if ((bydata[4] & 128) > 0) {
                                    BnrSonataCan.this.mCarAirState.bFunDirectHead = true;
                                } else {
                                    BnrSonataCan.this.mCarAirState.bFunDirectHead = false;
                                }
                                if ((bydata[4] & 64) > 0) {
                                    BnrSonataCan.this.mCarAirState.bFunDirectLevel = true;
                                } else {
                                    BnrSonataCan.this.mCarAirState.bFunDirectLevel = false;
                                }
                                if ((bydata[4] & 32) > 0) {
                                    BnrSonataCan.this.mCarAirState.bFunDirectFoot = true;
                                } else {
                                    BnrSonataCan.this.mCarAirState.bFunDirectFoot = false;
                                }
                                if ((bydata[4] & 16) > 0) {
                                    BnrSonataCan.this.mCarAirState.bRequestShowAirInfo = true;
                                } else {
                                    BnrSonataCan.this.mCarAirState.bRequestShowAirInfo = false;
                                }
                                BnrSonataCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                                if (BnrSonataCan.this.mCarType == 76 || BnrSonataCan.this.mCarType == 77 || BnrSonataCan.this.mCarType == 60 || BnrSonataCan.this.mCarType == 215) {
                                    if (BnrSonataCan.this.mCarType == 76 || BnrSonataCan.this.mCarType == 77 || BnrSonataCan.this.mCarType == 215) {
                                        BnrSonataCan.this.mCarAirState.byMaxFunStrengthStall = 8;
                                    } else {
                                        BnrSonataCan.this.mCarAirState.byMaxFunStrengthStall = 4;
                                    }
                                } else {
                                    BnrSonataCan.this.mCarAirState.byMaxFunStrengthStall = 7;
                                }
                                setSwitch(bydata[5] & 255, bydata[6] & 255);
                                if ((bydata[7] & 8) > 0) {
                                    BnrSonataCan.this.mCarAirState.bAcMax = true;
                                } else {
                                    BnrSonataCan.this.mCarAirState.bAcMax = false;
                                }
                                if ((bydata[7] & 128) > 0) {
                                    BnrSonataCan.this.mCarAirState.bHuaFenOn = true;
                                } else {
                                    BnrSonataCan.this.mCarAirState.bHuaFenOn = false;
                                }
                                if ((bydata[7] & 4) > 0) {
                                    BnrSonataCan.this.mCarAirState.bRearLock = true;
                                } else {
                                    BnrSonataCan.this.mCarAirState.bRearLock = false;
                                }
                                if ((bydata[7] & 4) > 0) {
                                    BnrSonataCan.this.mCarAirState.bRearOn = true;
                                } else {
                                    BnrSonataCan.this.mCarAirState.bRearOn = false;
                                }
                                BnrSonataCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                                ArrayCopyUtil.arraycopy(bydata, 0, BnrSonataCan.this.mCarAirState.mAirData, 0, 9);
                                boolean z = false;
                                for (int i = 0; i < 8; i++) {
                                    if (bydata[i] != BnrSonataCan.mAirDataold[i]) {
                                        z = true;
                                    }
                                    BnrSonataCan.mAirDataold[i] = bydata[i];
                                }
                                if (z) {
                                    if (BnrSonataCan.this.mCarType == 203 || BnrSonataCan.this.mCarType == 204) {
                                        BnrSonataCan.this.mHandler.sendEmptyMessage(4099);
                                    }
                                    BnrSonataCan.this.mHandler.sendEmptyMessage(4096);
                                }
                                if (z) {
                                    if (!BnrSonataCan.this.mCarAirState.bAirOn) {
                                        BnrSonataCan.this.mCarAirState.m_byRighTemp = "";
                                        BnrSonataCan.this.mCarAirState.m_byLeftTemp = "";
                                    }
                                    Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                    intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, BnrSonataCan.this.mCarAirState);
                                    BnrSonataCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                            }
                        }

                        public void setSwitch(int leftAirData, int rightAirData) {
                            String str;
                            String string;
                            String string2;
                            if (leftAirData == 0) {
                                str = "";
                                string = BnrSonataCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftAirData == 30) {
                                str = "";
                                string = BnrSonataCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (leftAirData < 1 || leftAirData > 254) {
                                str = "";
                                string = str;
                            } else {
                                str = "";
                                string = ((((double) (leftAirData - 1)) * 0.5d) + 17.5d) + "°C";
                            }
                            BnrSonataCan.this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(BnrSonataCan.this.mContext, string, BnrSonataCan.this.mbTmpUnitC);
                            if (rightAirData == 0) {
                                string2 = BnrSonataCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightAirData == 30) {
                                string2 = BnrSonataCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = (rightAirData < 1 || rightAirData > 254) ? str : ((((double) (rightAirData - 1)) * 0.5d) + 17.5d) + "°C";
                            }
                            BnrSonataCan.this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(BnrSonataCan.this.mContext, string2, BnrSonataCan.this.mbTmpUnitC);
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            int i;
                            Log.i(BnrSonataCan.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(BnrSonataCan.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if (bydata[3] == 2) {
                                i = 128;
                                Log.i(BnrSonataCan.TAG, "TurnLight Right On: ");
                            } else {
                                i = 0;
                                Log.i(BnrSonataCan.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                            BnrSonataCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            BnrSonataCan bnrSonataCan = BnrSonataCan.this;
                            com.szchoiceway.canbus.FengTian.stBasicInfo stbasicinfo = BnrSonataCan.m_stBasicInfo;
                            int i = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                            stbasicinfo.iSpeedVal = i;
                            bnrSonataCan.iCarSpeed = i;
                            byte[] bArr = {(byte) BnrSonataCan.this.iCarSpeed, BnrSonataCan.this.byEngineSpeedH, BnrSonataCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BnrSonataCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            BnrSonataCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            BnrSonataCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) BnrSonataCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BnrSonataCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTripInfoCmd(byte[] bydata) {
                            if (bydata[2] < 7) {
                                return;
                            }
                            BnrSonataCan.m_stBasicInfo.m_iAverageSpeed = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            BnrSonataCan.m_stBasicInfo.m_iElapsedTime = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                            BnrSonataCan.m_stBasicInfo.m_iCrusingRange = ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            BnrSonataCan.m_stBasicInfo.m_byUnitType = bydata[9];
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanCurrentTripInfoCmd(byte[] bydata) {
                            BnrSonataCan.m_stBasicInfo.m_byInstantFuelUnit = bydata[3];
                            BnrSonataCan.m_stBasicInfo.m_iMinFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            BnrSonataCan.m_stBasicInfo.m_iInstantfuel = (bydata[5] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanHistoryTripInfoCmd(byte[] bydata) {
                            BnrSonataCan.m_stBasicInfo.m_byHistoryFuelUnit = bydata[3];
                            BnrSonataCan.m_stBasicInfo.m_iHistoryFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            BnrSonataCan.m_stBasicInfo.m_iHistoryFuelarray[1] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            BnrSonataCan.m_stBasicInfo.m_iHistoryFuelarray[2] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            BnrSonataCan.m_stBasicInfo.m_iHistoryFuelarray[3] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            BnrSonataCan.m_stBasicInfo.m_iHistoryFuelarray[4] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            BnrSonataCan.m_stBasicInfo.m_iHistoryFuelarray[5] = (bydata[15] & 255) | ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                BnrSonataCan.m_stBasicInfo.m_bHaveTPMS = 1;
                            } else {
                                BnrSonataCan.m_stBasicInfo.m_bHaveTPMS = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                BnrSonataCan.m_stBasicInfo.m_bTPMSShowStyle = 1;
                            } else {
                                BnrSonataCan.m_stBasicInfo.m_bTPMSShowStyle = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                BnrSonataCan.m_stBasicInfo.m_bSpareHaveTPMS = 1;
                            } else {
                                BnrSonataCan.m_stBasicInfo.m_bSpareHaveTPMS = 0;
                            }
                            BnrSonataCan.m_stBasicInfo.m_byTPMSUnit = 3 & bydata[3];
                            BnrSonataCan.m_stBasicInfo.m_byFLTmpsData = bydata[4] & 255;
                            BnrSonataCan.m_stBasicInfo.m_byFRTmpsData = bydata[5] & 255;
                            BnrSonataCan.m_stBasicInfo.m_byRLTmpsData = bydata[6] & 255;
                            BnrSonataCan.m_stBasicInfo.m_byRRTmpsData = bydata[7] & 255;
                            BnrSonataCan.m_stBasicInfo.m_bySpareTmpsData = bydata[8] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanHybridIndicateCmd(byte[] bydata) {
                            Log.i(BnrSonataCan.TAG, "OnHandleCanHybridIndicateCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                BnrSonataCan.m_stBasicInfo.bHyBridOn = true;
                            } else {
                                BnrSonataCan.m_stBasicInfo.bHyBridOn = false;
                            }
                            BnrSonataCan.m_stBasicInfo.byFunbattery = (byte) (bydata[3] & 7);
                            if ((bydata[4] & 1) > 0) {
                                BnrSonataCan.m_stBasicInfo.bDevicebattery = true;
                            } else {
                                BnrSonataCan.m_stBasicInfo.bDevicebattery = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                BnrSonataCan.m_stBasicInfo.bDevicewheel = true;
                            } else {
                                BnrSonataCan.m_stBasicInfo.bDevicewheel = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                BnrSonataCan.m_stBasicInfo.bEnginemotor = true;
                            } else {
                                BnrSonataCan.m_stBasicInfo.bEnginemotor = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                BnrSonataCan.m_stBasicInfo.bEnginewheels = true;
                            } else {
                                BnrSonataCan.m_stBasicInfo.bEnginewheels = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                BnrSonataCan.m_stBasicInfo.bBatterymotor = true;
                            } else {
                                BnrSonataCan.m_stBasicInfo.bBatterymotor = false;
                            }
                            Log.i(BnrSonataCan.TAG, "bEnginewheels: " + BnrSonataCan.m_stBasicInfo.bEnginewheels);
                            Log.i(BnrSonataCan.TAG, "bEnginemotor: " + BnrSonataCan.m_stBasicInfo.bEnginemotor);
                            Log.i(BnrSonataCan.TAG, "bDevicewheel: " + BnrSonataCan.m_stBasicInfo.bDevicewheel);
                            Log.i(BnrSonataCan.TAG, "bDevicebattery: " + BnrSonataCan.m_stBasicInfo.bDevicebattery);
                            Log.i(BnrSonataCan.TAG, "byFunbattery: " + ((int) BnrSonataCan.m_stBasicInfo.byFunbattery));
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                            Log.i(BnrSonataCan.TAG, "OnHandleCanPwrAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            BnrSonataCan.m_stBasicInfo.iFADVol = (bydata[3] & 240) >> 4;
                            BnrSonataCan.m_stBasicInfo.iBALVol = bydata[3] & 15;
                            BnrSonataCan.m_stBasicInfo.iBassVol = (bydata[4] & 240) >> 4;
                            BnrSonataCan.m_stBasicInfo.iTrebleVol = bydata[4] & 15;
                            BnrSonataCan.m_stBasicInfo.iMiddleVol = (bydata[5] & 240) >> 4;
                            BnrSonataCan.m_stBasicInfo.byASLVal = bydata[5] & 15;
                            Log.i(BnrSonataCan.TAG, "byASLVal: " + BnrSonataCan.m_stBasicInfo.byASLVal);
                            Log.i(BnrSonataCan.TAG, "bydata[5]: " + ((int) bydata[5]));
                            BnrSonataCan.m_stBasicInfo.iMainVol = bydata[6];
                            BnrSonataCan.m_stBasicInfo.byLoopbacksoundVal = bydata[7];
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPwrAMPSysInfoCmd(byte[] bydata) {
                            Log.i(BnrSonataCan.TAG, "OnHandleCanPwrAMPSysInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) > 0) {
                                BnrSonataCan.m_stBasicInfo.byOriginalAMPNode = 1;
                            } else {
                                BnrSonataCan.m_stBasicInfo.byOriginalAMPNode = 0;
                            }
                            if ((bydata[3] & 2) > 0) {
                                BnrSonataCan.m_stBasicInfo.byBackseatNode = 1;
                            } else {
                                BnrSonataCan.m_stBasicInfo.byBackseatNode = 0;
                            }
                            if ((bydata[3] & 64) > 0) {
                                BnrSonataCan.m_stBasicInfo.byAMPPwrOnoff = 1;
                            } else {
                                BnrSonataCan.m_stBasicInfo.byAMPPwrOnoff = 0;
                            }
                            if ((bydata[3] & 128) > 0) {
                                BnrSonataCan.m_stBasicInfo.byMuteOn = 1;
                            } else {
                                BnrSonataCan.m_stBasicInfo.byMuteOn = 0;
                            }
                            if ((bydata[3] & 8) > 0) {
                                BnrSonataCan.m_stBasicInfo.byCarFullSwitch = 1;
                            } else {
                                BnrSonataCan.m_stBasicInfo.byCarFullSwitch = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                BnrSonataCan.m_stBasicInfo.byCarFullCamaraNode = 1;
                            } else {
                                BnrSonataCan.m_stBasicInfo.byCarFullCamaraNode = 0;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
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
                            BnrSonataCan.this.mCarAirState.byLeftAQSLevel = bydata[3];
                            BnrSonataCan.this.mCarAirState.byRightAQSLevel = bydata[4];
                            BnrSonataCan.this.mHandler.sendEmptyMessage(4096);
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    public void sendSysRTCTimerToRWRX5Can() {
        byte[] bArr = {-58, 5, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        bArr[2] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        bArr[5] = (byte) calendar.get(11);
        bArr[6] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendSysRTCTimerToIX45Can() {
        byte[] bArr = {-58, 8, 1, 0, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        bArr[3] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr[4] = (byte) (i2 + 1);
        bArr[5] = (byte) i3;
        if (!DateFormat.is24HourFormat(this.mContext)) {
            bArr[6] = (byte) (calendar.get(10) | 128);
        } else {
            bArr[6] = (byte) calendar.get(11);
        }
        bArr[7] = (byte) calendar.get(12);
        bArr[8] = (byte) calendar.get(13);
        if (calendar.get(9) == 0) {
            bArr[9] = 0;
        } else {
            bArr[9] = -128;
        }
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCanbnr(byte byItem) {
        byte[] bArr = {-112, 1, 38};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
    }

    public static com.szchoiceway.canbus.FengTian.stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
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
        setAirBtnColor(R.id.btnHuafen, this.mCarAirState.bHuaFenOn);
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
        if (this.mCarType == 76 || this.mCarType == 77 || this.mCarType == 60 || this.mCarType == 215) {
            if (this.mCarType == 76 || this.mCarType == 77 || this.mCarType == 215) {
                horizonSeekBar.setMax(8);
            } else {
                horizonSeekBar.setMax(4);
            }
        }
        if (level >= 9) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    void LoadCanSndSet() {
        if (this.mProvider != null) {
            m_stBasicInfo.iVolume = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            m_stBasicInfo.iBalance = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 10);
            m_stBasicInfo.iFader = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 10);
            m_stBasicInfo.iBass = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 10);
            m_stBasicInfo.iMiddle = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 10);
            m_stBasicInfo.iTreble = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 10);
        }
    }

    public void sendOldCrownAmp() {
        Log.i(TAG, "sendOldCrownAmp:");
        byte[] bArr = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 10, 10, 10, 10, 10};
        if (m_stBasicInfo.bAmplifier) {
            bArr[2] = 0;
        } else {
            bArr[2] = 0;
        }
        bArr[3] = (byte) m_stBasicInfo.iFader;
        bArr[4] = (byte) m_stBasicInfo.iBalance;
        bArr[5] = (byte) m_stBasicInfo.iTreble;
        bArr[6] = (byte) m_stBasicInfo.iMiddle;
        bArr[7] = (byte) m_stBasicInfo.iBass;
        SendCmdLstToCanbus(bArr);
        byte[] bArr2 = {-60, 1, 0};
        if (m_stBasicInfo.iVolume == 0) {
            bArr2[2] = -128;
        } else {
            bArr2[2] = (byte) m_stBasicInfo.iVolume;
        }
        SendCmdLstToCanbus(bArr2);
    }

    public void SendDvdIR(int x, int y) {
        byte[] bArr = {65, -69, 102, (byte) (x & 255), (byte) (y & 255)};
        try {
            Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
            intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startCAMActivity(boolean show) {
        Log.i(TAG, "startCAMActivity show: " + show);
        if (show) {
            try {
                if (mApp.getEvtService() == null || mApp.getEvtService().IsBackCarConneted() || this.b360Enable) {
                    return;
                }
                this.b360Enable = true;
                EventUtils.startCamActivityRuning(this.mContext, "com.szchoiceway.navigation", EventUtils.CAM_MODE_CLASS_NAME, 2);
                return;
            } catch (RemoteException e) {
                e.printStackTrace();
                return;
            }
        }
        if (this.b360Enable) {
            this.b360Enable = false;
            if (EventUtils.checkActivityIsRuning(this.mContext, "com.szchoiceway.navigation", EventUtils.CAM_MODE_CLASS_NAME)) {
                EventUtils.sendVoiceCtrlEvt(mApp.getApplicationContext(), "关闭车外监控", 0.0f);
            }
        }
    }
}
