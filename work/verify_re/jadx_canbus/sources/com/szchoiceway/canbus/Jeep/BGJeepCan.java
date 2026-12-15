package com.szchoiceway.canbus.Jeep;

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
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class BGJeepCan extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 5;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 8;
    public static final byte CAN_BASIC_INFO_CMD = 10;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 3;
    public static final byte CAN_CD_INFO_CMD = 16;
    public static final byte CAN_CD_TEXT_INFO_CMD = 17;
    public static final byte CAN_DAQIE_DOOR_INFO_CMD = 6;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 4;
    public static final byte CAN_PWR_AMP_INFO_CMD = 49;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 82;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 7;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD1 = 23;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD2 = 24;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 20;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_VERSION_CMD_DAQIE = 113;
    public static final byte CAN_WHEEL_KEY_CMD = 1;
    public static final byte CAN_WHEEL_TRACK_CMD = 9;
    public static final byte CAN_XFY_CAR_AIR_INFO_CMD = 85;
    private static final int SEND_LINK_KEY = 4352;
    protected static final String TAG = "BGJeepCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4153;
    private static final int WHAT_CONNETED_CAN_EVT = 4152;
    private static final int WHAT_Chk_LEFT_KEY_DOWN_EVT = 4148;
    private static final int WHAT_Chk_RIGHT_KEY_DOWN_EVT = 4149;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_MEDIA_INRO_EVT = 4150;
    private static final int WHAT_SHOW_WND = 4099;
    int iCurHourTime;
    int iCurMinTime;
    int iCurSecTime;
    int iCurTrack;
    public int[] iRadarArray;
    int iTotTrack;
    private int iTotalTrackBk;
    int iValidMode;
    private Handler mHandler;
    private JeepClickEvent mJeepClickEvt;
    protected SysInforModule mModel;
    private int mSendNumber;
    private boolean mVWAirkeyState;
    private VWClickEvent mVWClickEvt;
    private int m_byLeftTemp;
    private int m_byRighTemp;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static byte[] mAirData = new byte[9];
    private static byte[] mAirDataold = new byte[10];

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    static /* synthetic */ int access$008(BGJeepCan bGJeepCan) {
        int i = bGJeepCan.m_byLeftTemp;
        bGJeepCan.m_byLeftTemp = i + 1;
        return i;
    }

    static /* synthetic */ int access$010(BGJeepCan bGJeepCan) {
        int i = bGJeepCan.m_byLeftTemp;
        bGJeepCan.m_byLeftTemp = i - 1;
        return i;
    }

    static /* synthetic */ int access$208(BGJeepCan bGJeepCan) {
        int i = bGJeepCan.m_byRighTemp;
        bGJeepCan.m_byRighTemp = i + 1;
        return i;
    }

    static /* synthetic */ int access$210(BGJeepCan bGJeepCan) {
        int i = bGJeepCan.m_byRighTemp;
        bGJeepCan.m_byRighTemp = i - 1;
        return i;
    }

    static /* synthetic */ int access$2708(BGJeepCan bGJeepCan) {
        int i = bGJeepCan.mSendNumber;
        bGJeepCan.mSendNumber = i + 1;
        return i;
    }

    public BGJeepCan(Context context) {
        super(context);
        this.mJeepClickEvt = new JeepClickEvent();
        this.mVWClickEvt = new VWClickEvent();
        this.mModel = new SysInforModule();
        this.iRadarArray = new int[7];
        this.iTotalTrackBk = 0;
        this.iCurTrack = 0;
        this.iTotTrack = 0;
        this.iCurSecTime = 0;
        this.iCurMinTime = 0;
        this.iCurHourTime = 0;
        this.iValidMode = 0;
        this.mSendNumber = 0;
        this.m_byLeftTemp = 0;
        this.m_byRighTemp = 0;
        this.mVWAirkeyState = true;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.BGJeepCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    if (BGJeepCan.this.mAirSupplierID == 1) {
                        BGJeepCan.this.OnRefreshCanAirInfo();
                        return;
                    }
                    byte[] bArr = (byte[]) msg.obj;
                    if (bArr != null) {
                        BGJeepCan.this.refreshCamryAirInfor(bArr);
                        BGJeepCan.this.OnRefreshCanAirInfo();
                        return;
                    } else {
                        BGJeepCan.this.OnRefreshCanAirInfo();
                        return;
                    }
                }
                if (i == 4099) {
                    BGJeepCan.this.showCarAirWnd();
                    BGJeepCan.this.mHandler.sendEmptyMessageDelayed(4096, 20L);
                    return;
                }
                if (i == 4152) {
                    BGJeepCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    return;
                }
                if (i != 4352) {
                    switch (i) {
                        case 4146:
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                            BGJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            break;
                        case BGJeepCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            if (BGJeepCan.this.mCarType == 97 || BGJeepCan.this.mCarType == 98) {
                                BGJeepCan.this.sendSysRTCTimerToBGDAQIECan();
                            } else {
                                BGJeepCan.this.sendSysRTCTimerToCan();
                            }
                            BGJeepCan.this.sendVWAirKey(7);
                            if (BGJeepCan.this.mSendNumber < 15) {
                                BGJeepCan.access$2708(BGJeepCan.this);
                                BGJeepCan.this.LoadCanSndSet();
                                BGJeepCan.this.SendSndSetToCan();
                            }
                            BGJeepCan.this.mHandler.removeMessages(BGJeepCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                            BGJeepCan.this.mHandler.sendEmptyMessageDelayed(BGJeepCan.WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
                            if (BGJeepCan.this.bFirstPowerOn) {
                                BGJeepCan.this.mSendNumber = 0;
                                BGJeepCan.this.LoadCanSndSet();
                                BGJeepCan.this.SendSndSetToCan();
                                BGJeepCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                BGJeepCan.this.bFirstPowerOn = false;
                                byte[] bArr2 = {-30, 1, 0};
                                if (BGJeepCan.this.mCarYear == 2) {
                                    bArr2[1] = 1;
                                }
                                BGJeepCan.this.SendCmdLstToCanbus(bArr2);
                                BGJeepCan.this.sendQToCan_RZC((byte) 5);
                                BGJeepCan.this.sendQToCan_RZC((byte) 48);
                                BGJeepCan.this.sendQToCan_RZC((byte) 113);
                                BGJeepCan.this.sendQToCan_RZC((byte) 10);
                                BGJeepCan.this.sendQToCan_RZC((byte) 7);
                                BGJeepCan.this.sendQToCan_RZC((byte) 23);
                                BGJeepCan.this.sendQToCan_RZC((byte) 49);
                            }
                            break;
                        case BGJeepCan.WHAT_Chk_LEFT_KEY_DOWN_EVT /* 4148 */:
                            Log.i(BGJeepCan.TAG, "******WHAT_Chk_LEFT_KEY_DOWN_EVT*****: " + BGJeepCan.this.m_byLeftTemp);
                            if (BGJeepCan.this.m_byLeftTemp < 13 || BGJeepCan.this.m_byLeftTemp > 30) {
                                if (BGJeepCan.this.m_byLeftTemp == 127) {
                                    byte[] bArr3 = {-107, 2, 28, 1};
                                    bArr3[2] = 34;
                                    bArr3[3] = 127;
                                    BGJeepCan.this.SendCmdLstToCanbus(bArr3);
                                    Log.i(BGJeepCan.TAG, "******11111*****: ");
                                } else {
                                    byte[] bArr4 = {-107, 2, 28, 1};
                                    bArr4[2] = 34;
                                    bArr4[3] = 0;
                                    BGJeepCan.this.SendCmdLstToCanbus(bArr4);
                                    Log.i(BGJeepCan.TAG, "******2222*****: ");
                                }
                            } else {
                                byte[] bArr5 = {-107, 2, 28, 1};
                                bArr5[2] = 34;
                                bArr5[3] = (byte) BGJeepCan.this.m_byLeftTemp;
                                BGJeepCan.this.SendCmdLstToCanbus(bArr5);
                                Log.i(BGJeepCan.TAG, "******000000*****: ");
                            }
                            break;
                        case BGJeepCan.WHAT_Chk_RIGHT_KEY_DOWN_EVT /* 4149 */:
                            Log.i(BGJeepCan.TAG, "******WHAT_Chk_RIGHT_KEY_DOWN_EVT*****: " + BGJeepCan.this.m_byLeftTemp);
                            if (BGJeepCan.this.m_byRighTemp < 13 || BGJeepCan.this.m_byRighTemp > 30) {
                                if (BGJeepCan.this.m_byRighTemp == 127) {
                                    byte[] bArr6 = {-107, 2, 28, 1};
                                    bArr6[2] = 35;
                                    bArr6[3] = 127;
                                    BGJeepCan.this.SendCmdLstToCanbus(bArr6);
                                    Log.i(BGJeepCan.TAG, "******11111*****: ");
                                } else {
                                    byte[] bArr7 = {-107, 2, 28, 1};
                                    bArr7[2] = 35;
                                    bArr7[3] = 0;
                                    BGJeepCan.this.SendCmdLstToCanbus(bArr7);
                                    Log.i(BGJeepCan.TAG, "******2222*****: ");
                                }
                            } else {
                                byte[] bArr8 = {-107, 2, 28, 1};
                                bArr8[2] = 35;
                                bArr8[3] = (byte) BGJeepCan.this.m_byRighTemp;
                                BGJeepCan.this.SendCmdLstToCanbus(bArr8);
                                Log.i(BGJeepCan.TAG, "******000000*****: ");
                            }
                            break;
                        case BGJeepCan.WHAT_SEND_MEDIA_INRO_EVT /* 4150 */:
                            if (BGJeepCan.this.iValidMode != 10) {
                                int i2 = BGJeepCan.this.iValidMode;
                            }
                            BGJeepCan bGJeepCan = BGJeepCan.this;
                            bGJeepCan.SendModeInfo(bGJeepCan.iValidMode);
                            BGJeepCan.this.mHandler.removeMessages(BGJeepCan.WHAT_SEND_MEDIA_INRO_EVT);
                            BGJeepCan.this.mHandler.sendEmptyMessageDelayed(BGJeepCan.WHAT_SEND_MEDIA_INRO_EVT, 2000L);
                            break;
                    }
                    return;
                }
                BGJeepCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                BGJeepCan.this.mHandler.removeMessages(4352);
                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(4352, 2000L);
            }
        };
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 2;
        iArr[2] = 30;
        iArr[3] = 40;
        iArr[4] = 70;
        iArr[5] = 90;
        iArr[6] = 110;
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_MEDIA_INRO_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(4352, 2000L);
        Log.i(TAG, "***BGJeepCan****");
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
        if (this.mCarType == 47) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_jeep_cherokee_hi);
        } else if (this.mCarType == 97 || this.mCarType == 98) {
            if (this.mLogoType == 210 || this.mLogoType == 212) {
                this.mCarAirView = setCarAirWnd(R.layout.zxw_air_daoqi_lo);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.zxw_air_daqie_air_hi_new);
            }
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_jeep_cherokee_hi);
        }
        initView();
    }

    private void initView() {
        if (this.mCarAirView == null) {
            return;
        }
        if (this.bYouTai) {
            View viewFindViewById = this.mCarAirView.findViewById(R.id.btnLeftAirAdd);
            View viewFindViewById2 = this.mCarAirView.findViewById(R.id.btnLeftAirSub);
            View viewFindViewById3 = this.mCarAirView.findViewById(R.id.btnRightAirAdd);
            View viewFindViewById4 = this.mCarAirView.findViewById(R.id.btnRightAirSub);
            View viewFindViewById5 = this.mCarAirView.findViewById(R.id.vwLeftTemp);
            View viewFindViewById6 = this.mCarAirView.findViewById(R.id.vwRightTemp);
            if (viewFindViewById6 != null) {
                viewFindViewById6.setId(R.id.tvLeftTemp);
            }
            if (viewFindViewById != null) {
                viewFindViewById.setId(R.id.btnRightAirAdd);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setId(R.id.btnRightAirSub);
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setId(R.id.btnLeftAirAdd);
            }
            if (viewFindViewById4 != null) {
                viewFindViewById4.setId(R.id.btnLeftAirSub);
            }
            if (viewFindViewById5 != null) {
                viewFindViewById5.setId(R.id.tvRightTemp);
            }
        }
        int[] iArr = {R.id.btnFanMid, R.id.btnFanDown, R.id.btnPower, R.id.btnFWndDefrost, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnRWnd, R.id.btnDual, R.id.btnFWndMaxDefrost, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnHuafen, R.id.btnWheelHot, R.id.btnManIcon, R.id.btnDownMid, R.id.btnDownUp, R.id.btnAutoStartStop, R.id.btnAntiSlip, R.id.btnParkAssist, R.id.btnSteepSlope, R.id.btnAutoParking, R.id.btnPOff, R.id.btnLaneDeparture, R.id.btnECO, R.id.btnSportMode, R.id.btnESP, R.id.btnPCS, R.id.btnRearAir, R.id.btnExitRearAir, R.id.btnRearFWndDefrost, R.id.btnRearFanMid, R.id.btnRearManIcon, R.id.btnRearFanDown, R.id.btnRearPower, R.id.btnRearRearLock, R.id.btnRearAuto};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 40; i++) {
            View viewFindViewById7 = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById7 != null) {
                if (this.mAirSupplierID != 1) {
                    viewFindViewById7.setOnClickListener(this.mVWClickEvt);
                } else {
                    viewFindViewById7.setOnClickListener(this.mJeepClickEvt);
                }
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById8 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById8 != null) {
                if (this.mAirSupplierID != 1) {
                    viewFindViewById8.setOnClickListener(this.mVWClickEvt);
                } else {
                    viewFindViewById8.setOnClickListener(this.mJeepClickEvt);
                }
            }
        }
        View viewFindViewById9 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById9 != null) {
            viewFindViewById9.setVisibility(0);
            viewFindViewById9.setOnTouchListener(this);
        }
    }

    class JeepClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        JeepClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (BGJeepCan.this.mBtnDelLongClick != null) {
                    BGJeepCan.this.mBtnDelLongClick.exitThread();
                    BGJeepCan.this.mBtnDelLongClick = null;
                }
                BGJeepCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                BGJeepCan.this.mBtnDelLongClick.setView(v, this, this);
                BGJeepCan.this.mBtnDelLongClick.start();
                BGJeepCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (BGJeepCan.this.mBtnDelLongClick != null) {
                return BGJeepCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:92:0x0286  */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            byte b;
            Log.i(BGJeepCan.TAG, "v.getId()=" + v.getId());
            byte[] bArr = {-107, 2, 28, 1};
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    bArr[2] = 17;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused) {
                    }
                    bArr[2] = 17;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    bArr[2] = 18;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused2) {
                    }
                    bArr[2] = 18;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    bArr[2] = 20;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused3) {
                    }
                    bArr[2] = 20;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    bArr[2] = 19;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused4) {
                    }
                    bArr[2] = 19;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    bArr[2] = 23;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused5) {
                    }
                    bArr[2] = 23;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    bArr[2] = 21;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused6) {
                    }
                    bArr[2] = 21;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    bArr[2] = 21;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused7) {
                    }
                    bArr[2] = 21;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[2] = 29;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused8) {
                    }
                    bArr[2] = 29;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    BGJeepCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    bArr[2] = 26;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused9) {
                    }
                    bArr[2] = 26;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    bArr[2] = 24;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused10) {
                    }
                    bArr[2] = 24;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 28;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused11) {
                    }
                    bArr[2] = 28;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    BGJeepCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    BGJeepCan.this.sendVWAirKey(15);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (BGJeepCan.this.mCarType == 47 || BGJeepCan.this.mCarType == 48) {
                        if (BGJeepCan.this.m_byLeftTemp != 127) {
                            if (BGJeepCan.this.m_byLeftTemp == 0) {
                                BGJeepCan.this.m_byLeftTemp = 14;
                                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(4096, 20L);
                                BGJeepCan.this.mHandler.removeMessages(BGJeepCan.WHAT_Chk_LEFT_KEY_DOWN_EVT);
                                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(BGJeepCan.WHAT_Chk_LEFT_KEY_DOWN_EVT, 1000L);
                            } else {
                                BGJeepCan.access$008(BGJeepCan.this);
                                if (BGJeepCan.this.m_byLeftTemp > 30) {
                                    BGJeepCan.this.m_byLeftTemp = 127;
                                }
                                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(4096, 20L);
                                BGJeepCan.this.mHandler.removeMessages(BGJeepCan.WHAT_Chk_LEFT_KEY_DOWN_EVT);
                                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(BGJeepCan.WHAT_Chk_LEFT_KEY_DOWN_EVT, 1000L);
                            }
                            break;
                        }
                    } else {
                        bArr[2] = 31;
                        bArr[3] = 1;
                        BGJeepCan.this.SendCmdLstToCanbus(bArr);
                        try {
                            Thread.sleep(30L);
                            break;
                        } catch (InterruptedException unused12) {
                        }
                        bArr[2] = 31;
                        bArr[3] = 0;
                        BGJeepCan.this.SendCmdLstToCanbus(bArr);
                        break;
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if (BGJeepCan.this.mCarType == 47 || BGJeepCan.this.mCarType == 48) {
                        if (BGJeepCan.this.m_byLeftTemp != 0) {
                            if (BGJeepCan.this.m_byLeftTemp == 127) {
                                BGJeepCan.this.m_byLeftTemp = 30;
                                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(4096, 20L);
                                BGJeepCan.this.mHandler.removeMessages(BGJeepCan.WHAT_Chk_LEFT_KEY_DOWN_EVT);
                                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(BGJeepCan.WHAT_Chk_LEFT_KEY_DOWN_EVT, 1000L);
                            } else {
                                BGJeepCan.access$010(BGJeepCan.this);
                                if (BGJeepCan.this.m_byLeftTemp < 13) {
                                    BGJeepCan.this.m_byLeftTemp = 0;
                                }
                                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(4096, 20L);
                                BGJeepCan.this.mHandler.removeMessages(BGJeepCan.WHAT_Chk_LEFT_KEY_DOWN_EVT);
                                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(BGJeepCan.WHAT_Chk_LEFT_KEY_DOWN_EVT, 1000L);
                            }
                            break;
                        }
                    } else {
                        bArr[2] = 30;
                        bArr[3] = 1;
                        BGJeepCan.this.SendCmdLstToCanbus(bArr);
                        try {
                            Thread.sleep(30L);
                            break;
                        } catch (InterruptedException unused13) {
                        }
                        bArr[2] = 30;
                        bArr[3] = 0;
                        BGJeepCan.this.SendCmdLstToCanbus(bArr);
                        break;
                    }
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    bArr[2] = 49;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused14) {
                    }
                    bArr[2] = 49;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    bArr[2] = 48;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused15) {
                    }
                    bArr[2] = 48;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (!BGJeepCan.this.mCarAirState.bFunDirectLevel && BGJeepCan.this.mCarAirState.bFunDirectHead && BGJeepCan.this.mCarAirState.bFunDirectFoot) {
                        b = 24;
                    } else if (BGJeepCan.this.mCarAirState.bFunDirectLevel && !BGJeepCan.this.mCarAirState.bFunDirectHead && !BGJeepCan.this.mCarAirState.bFunDirectFoot) {
                        b = 25;
                    } else if (BGJeepCan.this.mCarAirState.bFunDirectLevel && !BGJeepCan.this.mCarAirState.bFunDirectHead && BGJeepCan.this.mCarAirState.bFunDirectFoot) {
                        b = 26;
                    } else if (BGJeepCan.this.mCarAirState.bFunDirectLevel || BGJeepCan.this.mCarAirState.bFunDirectHead || !BGJeepCan.this.mCarAirState.bFunDirectFoot) {
                        b = 24;
                    } else {
                        b = 27;
                    }
                    bArr[2] = b;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused16) {
                    }
                    bArr[2] = b;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    if (BGJeepCan.this.mCarAirState.bAcOn) {
                        bArr[2] = 16;
                        bArr[3] = 1;
                        BGJeepCan.this.SendCmdLstToCanbus(bArr);
                        try {
                            Thread.sleep(30L);
                            break;
                        } catch (InterruptedException unused17) {
                        }
                        bArr[2] = 16;
                        bArr[3] = 0;
                        BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    } else {
                        bArr[2] = 9;
                        bArr[3] = 1;
                        BGJeepCan.this.SendCmdLstToCanbus(bArr);
                        try {
                            Thread.sleep(30L);
                            break;
                        } catch (InterruptedException unused18) {
                        }
                        bArr[2] = 9;
                        bArr[3] = 0;
                        BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    }
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    bArr[2] = 22;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused19) {
                    }
                    bArr[2] = 22;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (BGJeepCan.this.mCarType == 47 || BGJeepCan.this.mCarType == 48) {
                        if (BGJeepCan.this.m_byRighTemp != 127) {
                            if (BGJeepCan.this.m_byRighTemp == 0) {
                                BGJeepCan.this.m_byRighTemp = 14;
                                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(4096, 20L);
                                BGJeepCan.this.mHandler.removeMessages(BGJeepCan.WHAT_Chk_RIGHT_KEY_DOWN_EVT);
                                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(BGJeepCan.WHAT_Chk_RIGHT_KEY_DOWN_EVT, 1000L);
                            } else {
                                BGJeepCan.access$208(BGJeepCan.this);
                                if (BGJeepCan.this.m_byRighTemp > 30) {
                                    BGJeepCan.this.m_byRighTemp = 127;
                                }
                                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(4096, 20L);
                                BGJeepCan.this.mHandler.removeMessages(BGJeepCan.WHAT_Chk_RIGHT_KEY_DOWN_EVT);
                                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(BGJeepCan.WHAT_Chk_RIGHT_KEY_DOWN_EVT, 1000L);
                            }
                            break;
                        }
                    } else {
                        bArr[2] = 33;
                        bArr[3] = 1;
                        BGJeepCan.this.SendCmdLstToCanbus(bArr);
                        try {
                            Thread.sleep(30L);
                            break;
                        } catch (InterruptedException unused20) {
                        }
                        bArr[2] = 33;
                        bArr[3] = 0;
                        BGJeepCan.this.SendCmdLstToCanbus(bArr);
                        break;
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (BGJeepCan.this.mCarType == 47 || BGJeepCan.this.mCarType == 48) {
                        if (BGJeepCan.this.m_byRighTemp != 0) {
                            if (BGJeepCan.this.m_byRighTemp == 127) {
                                BGJeepCan.this.m_byRighTemp = 30;
                                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(4096, 20L);
                                BGJeepCan.this.mHandler.removeMessages(BGJeepCan.WHAT_Chk_RIGHT_KEY_DOWN_EVT);
                                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(BGJeepCan.WHAT_Chk_RIGHT_KEY_DOWN_EVT, 1000L);
                            } else {
                                BGJeepCan.access$210(BGJeepCan.this);
                                if (BGJeepCan.this.m_byRighTemp < 13) {
                                    BGJeepCan.this.m_byRighTemp = 0;
                                }
                                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(4096, 20L);
                                BGJeepCan.this.mHandler.removeMessages(BGJeepCan.WHAT_Chk_RIGHT_KEY_DOWN_EVT);
                                BGJeepCan.this.mHandler.sendEmptyMessageDelayed(BGJeepCan.WHAT_Chk_RIGHT_KEY_DOWN_EVT, 1000L);
                            }
                            break;
                        }
                    } else {
                        bArr[2] = 32;
                        bArr[3] = 1;
                        BGJeepCan.this.SendCmdLstToCanbus(bArr);
                        try {
                            Thread.sleep(30L);
                            break;
                        } catch (InterruptedException unused21) {
                        }
                        bArr[2] = 32;
                        bArr[3] = 0;
                        BGJeepCan.this.SendCmdLstToCanbus(bArr);
                        break;
                    }
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    bArr[2] = 51;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused22) {
                    }
                    bArr[2] = 51;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    bArr[2] = 50;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused23) {
                    }
                    bArr[2] = 50;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    bArr[2] = 52;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused24) {
                    }
                    bArr[2] = 52;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            byte[] bArr = {-107, 2, 28, 1};
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[2] = 29;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused) {
                    }
                    bArr[2] = 29;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 28;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused2) {
                    }
                    bArr[2] = 28;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = 31;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused3) {
                    }
                    bArr[2] = 31;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = 30;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused4) {
                    }
                    bArr[2] = 30;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[2] = 33;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused5) {
                    }
                    bArr[2] = 33;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[2] = 32;
                    bArr[3] = 1;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused6) {
                    }
                    bArr[2] = 32;
                    bArr[3] = 0;
                    BGJeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                default:
                    return false;
            }
        }
    }

    class VWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        VWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (BGJeepCan.this.mBtnDelLongClick != null) {
                    BGJeepCan.this.mBtnDelLongClick.exitThread();
                    BGJeepCan.this.mBtnDelLongClick = null;
                }
                BGJeepCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                BGJeepCan.this.mBtnDelLongClick.setView(v, this, this);
                BGJeepCan.this.mBtnDelLongClick.start();
                BGJeepCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (BGJeepCan.this.mBtnDelLongClick != null) {
                return BGJeepCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(BGJeepCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    BGJeepCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    BGJeepCan.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    BGJeepCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnAutoParking /* -1609955026 */:
                    BGJeepCan.this.sendVWAirKey(61);
                    break;
                case R.id.btnAutoStartStop /* -1609955024 */:
                    BGJeepCan.this.sendVWAirKey(56);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    BGJeepCan.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    BGJeepCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnECO /* -1609954841 */:
                    BGJeepCan.this.sendVWAirKey(60);
                    break;
                case R.id.btnESP /* -1609954839 */:
                    BGJeepCan.this.sendVWAirKey(58);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    if (BGJeepCan.this.mCarType == 44) {
                        BGJeepCan.this.sendVWAirKey(17);
                    } else {
                        BGJeepCan.this.sendVWAirKey(17);
                    }
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    if (BGJeepCan.this.mAirSupplierID == 3 || BGJeepCan.this.mAirSupplierID == 4 || BGJeepCan.this.mAirSupplierID == 6 || BGJeepCan.this.mAirSupplierID == 7) {
                        BGJeepCan.this.sendVWAirKey(3);
                    } else {
                        BGJeepCan.this.sendVWAirKey(38);
                    }
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    BGJeepCan.this.sendVWAirKey(20);
                    BGJeepCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    if (BGJeepCan.this.mCarType == 44) {
                        BGJeepCan.this.sendVWAirKey(17);
                    } else {
                        BGJeepCan.this.sendVWAirKey(36);
                    }
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    if (BGJeepCan.this.mCarType == 44) {
                        BGJeepCan.this.sendVWAirKey(17);
                    } else {
                        BGJeepCan.this.sendVWAirKey(17);
                    }
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    BGJeepCan.this.sendVWAirKey(21);
                    BGJeepCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    BGJeepCan.this.sendVWAirKey(15);
                    break;
                case R.id.btnLaneDeparture /* -1609954746 */:
                    BGJeepCan.this.sendVWAirKey(57);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    BGJeepCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    BGJeepCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    BGJeepCan.this.sendVWAirKey(45);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    BGJeepCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    BGJeepCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnPCS /* -1609954640 */:
                    BGJeepCan.this.sendVWAirKey(54);
                    break;
                case R.id.btnPOff /* -1609954639 */:
                    BGJeepCan.this.sendVWAirKey(59);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    BGJeepCan.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    BGJeepCan.this.sendVWAirKey(4);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    BGJeepCan.this.sendVWAirKey(43);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    BGJeepCan.this.sendVWAirKey(44);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    BGJeepCan.this.sendVWAirKey(37);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (BGJeepCan.this.mCarType == 8300 || BGJeepCan.this.mCarType == 8400) {
                        BGJeepCan.this.sendVWAirKey(9);
                    } else {
                        BGJeepCan.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (BGJeepCan.this.mCarType == 8300 || BGJeepCan.this.mCarType == 8400) {
                        BGJeepCan.this.sendVWAirKey(10);
                    } else {
                        BGJeepCan.this.sendVWAirKey(12);
                    }
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    BGJeepCan.this.sendVWAirKey(46);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    BGJeepCan.this.sendVWAirKey(14);
                    break;
                case R.id.btnSportMode /* -1609954424 */:
                    BGJeepCan.this.sendVWAirKey(55);
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    BGJeepCan.this.sendVWAirKey(61);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    BGJeepCan.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    BGJeepCan.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    BGJeepCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    BGJeepCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (BGJeepCan.this.mCarType == 8300 || BGJeepCan.this.mCarType == 8400) {
                        BGJeepCan.this.sendVWAirKey(9);
                    } else {
                        BGJeepCan.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (BGJeepCan.this.mCarType == 8300 || BGJeepCan.this.mCarType == 8400) {
                        BGJeepCan.this.sendVWAirKey(10);
                    } else {
                        BGJeepCan.this.sendVWAirKey(12);
                    }
                    break;
            }
            return false;
        }
    }

    public void sendDaQieModeInfo(int iMode) {
        byte[] bArr = {-112, 1, 0};
        if (iMode == 1) {
            bArr[2] = 1;
        } else if (iMode == 40) {
            bArr[2] = 3;
        } else if (iMode == 10 || iMode == 11) {
            bArr[2] = 2;
        }
        SendCmdLstToCanbus(bArr);
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {-112, 31, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        if (iMode != 1) {
            if (iMode == 17) {
                bArr[2] = 3;
                ArrayCopyUtil.arraycopy(stringToUnicode("DISC"), 0, bArr, 3, 8);
            } else if (iMode == 40) {
                bArr[2] = 7;
                ArrayCopyUtil.arraycopy(stringToUnicode("AUX"), 0, bArr, 3, 6);
            } else if (iMode == 6) {
                bArr[2] = 5;
                ArrayCopyUtil.arraycopy(stringToUnicode("BT Phone"), 0, bArr, 3, 16);
            } else if (iMode == 7) {
                bArr[2] = 5;
                ArrayCopyUtil.arraycopy(stringToUnicode("A2DP"), 0, bArr, 3, 8);
            } else if (iMode == 10) {
                bArr[2] = 4;
                ArrayCopyUtil.arraycopy(stringToUnicode("Movie"), 0, bArr, 3, 10);
            } else if (iMode == 11) {
                bArr[2] = 4;
                ArrayCopyUtil.arraycopy(stringToUnicode("Music"), 0, bArr, 3, 10);
            } else {
                bArr[2] = 7;
                ArrayCopyUtil.arraycopy(stringToUnicode("AUX"), 0, bArr, 3, 6);
            }
        }
        SendCmdLstToCanbus(bArr);
        SendRadioInfo(iMode);
    }

    public void SendRadioInfo(int iMode) {
        byte[] bArr;
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            if (this.mLogoType == 116 || this.mLogoType == 115) {
                bArr = new byte[]{-111, 4, 0, 0, 0, 0};
                byte radioBand = (byte) mApp.getEvtService().getRadioBand();
                int radioFreq = mApp.getEvtService().getRadioFreq();
                int radioNum = mApp.getEvtService().getRadioNum();
                if (radioBand <= 2) {
                    bArr[2] = 0;
                    int i = (int) ((((radioFreq * 0.01f) - 87.5f) * 10.0f) + 1.0f);
                    bArr[3] = (byte) ((i >> 8) & 255);
                    bArr[4] = (byte) (i & 255);
                } else {
                    bArr[2] = 1;
                    int i2 = ((radioFreq - 522) / 9) + 1;
                    bArr[3] = (byte) ((i2 >> 8) & 255);
                    bArr[4] = (byte) (i2 & 255);
                }
                bArr[5] = (byte) radioNum;
            } else {
                bArr = new byte[]{-112, 31, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
                if (((byte) mApp.getEvtService().getRadioBand()) <= 2) {
                    bArr[2] = 1;
                    String str = String.format("CH%d-%d.%02dMhz", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq() / 100), Integer.valueOf(mApp.getEvtService().getRadioFreq() % 100));
                    ArrayCopyUtil.arraycopy(stringToUnicode(str), 0, bArr, 3, str.length() * 2);
                } else {
                    bArr[2] = 2;
                    String str2 = String.format("CH%d-%dKhz", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq()));
                    ArrayCopyUtil.arraycopy(stringToUnicode(str2), 0, bArr, 3, str2.length() * 2);
                }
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

    public void SendVolInfo(int iMainVol) {
        byte[] bArr = {-60, 1, 0};
        bArr[2] = (byte) iMainVol;
        SendCmdLstToCanbus(bArr);
    }

    public void SendPhoneInfo(int iBtStatus) {
        byte[] bArr = {-59, 7, 0, 0, 0, 0, 0, 0, 0};
        bArr[2] = (byte) iBtStatus;
        SendCmdLstToCanbus(bArr);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_START_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_END_EVT);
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

    void sendVWAirKey(int key) {
        byte[] bArr = new byte[7];
        bArr[0] = 51;
        bArr[1] = 5;
        bArr[2] = (byte) (key & 255);
        bArr[3] = (byte) (this.mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 1;
        if (mApp.getLogoType() == 210 || mApp.getLogoType() == 212 || mApp.getLogoType() == 211 || mApp.getLogoType() == 213) {
            if (mApp.getLogoType() == 210) {
                bArr[5] = 1;
            } else if (mApp.getLogoType() == 212) {
                bArr[5] = 2;
            } else {
                bArr[5] = 3;
            }
        }
        bArr[6] = -86;
        this.mVWAirkeyState = !this.mVWAirkeyState;
        SendAirCmdToCanbus(bArr);
        try {
            Thread.sleep(5L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        SendAirCmdToCanbus(bArr);
        try {
            Thread.sleep(5L);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        SendAirCmdToCanbus(bArr);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                Log.i(BGJeepCan.TAG, "****ZXW_RADIO_INFO_EVT****");
                BGJeepCan.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                        BGJeepCan.this.iValidMode = BaseCan.mApp.getEvtService().getValidMode();
                        if (BGJeepCan.this.mLogoType == 116 || BGJeepCan.this.mLogoType == 115) {
                            BGJeepCan bGJeepCan = BGJeepCan.this;
                            bGJeepCan.sendDaQieModeInfo(bGJeepCan.iValidMode);
                        } else {
                            BGJeepCan bGJeepCan2 = BGJeepCan.this;
                            bGJeepCan2.SendModeInfo(bGJeepCan2.iValidMode);
                        }
                    }
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode = BaseCan.mApp.getEvtService().getValidMode();
                    if (validMode == 10 || validMode == 11) {
                        BGJeepCan.this.iCurTrack = BaseCan.mApp.getEvtService().getValidCurTrack() + 1;
                        BGJeepCan.this.iTotTrack = BaseCan.mApp.getEvtService().getValidTotTrack();
                        BGJeepCan bGJeepCan3 = BGJeepCan.this;
                        bGJeepCan3.iCurSecTime = bGJeepCan3.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        BGJeepCan bGJeepCan4 = BGJeepCan.this;
                        bGJeepCan4.iCurMinTime = bGJeepCan4.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        BGJeepCan bGJeepCan5 = BGJeepCan.this;
                        bGJeepCan5.iCurHourTime = bGJeepCan5.getHourFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        if (BGJeepCan.this.mLogoType == 116 || BGJeepCan.this.mLogoType == 115) {
                            byte[] bArr = {-110, 3, 0, 0, 0};
                            bArr[2] = (byte) BGJeepCan.this.iCurTrack;
                            bArr[3] = (byte) BGJeepCan.this.iCurMinTime;
                            bArr[4] = (byte) BGJeepCan.this.iCurSecTime;
                            BGJeepCan.this.SendCmdLstToCanbus(bArr);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                BGJeepCan.this.mBaseHandler.removeMessages(4097);
                BGJeepCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(BGJeepCan.TAG, "onReceive WHAT_SHOW_WND");
                BGJeepCan.this.mHandler.sendEmptyMessage(4099);
            } else {
                if (action.equals(EventUtils.WND_IN_TOP_EVENT) || action.equals("android.intent.action.LOCALE_CHANGED")) {
                    return;
                }
                if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                    BGJeepCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                    BGJeepCan.this.mHandler.sendEmptyMessage(4102);
                }
            }
        }

        public void Sleep(int iDelay) {
            try {
                Thread.sleep(iDelay);
            } catch (InterruptedException unused) {
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Jeep.BGJeepCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    BGJeepCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.BGJeepCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                BGJeepCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(BGJeepCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 1) {
                                OnHandleCanWheelKeyCmd(bydata);
                                return;
                            }
                            if (b == 20) {
                                OnHandleCanCarEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b == 35) {
                                OnHandleCanFrontRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 82) {
                                OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b == 85) {
                                OnHandleCytXfyCarAirInfo(bydata);
                                return;
                            }
                            if (b == 113) {
                                OnHandleCanVersionCmd_DAQIE(bydata);
                                return;
                            }
                            if (b == 16) {
                                OnHandleCanCDStatusCmd(bydata);
                                return;
                            }
                            if (b == 17) {
                                OnHandleCanCDSTextInfoCmd(bydata);
                                return;
                            }
                            if (b == 23) {
                                OnHandleCanVehicleControlSetCmd1(bydata);
                                return;
                            }
                            if (b == 24) {
                                OnHandleCanVehicleControlSetCmd2(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b != 49) {
                                switch (b) {
                                    case 3:
                                        OnHandleCanCarSpeedInfoCmd(bydata);
                                        break;
                                    case 4:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 5:
                                        if (BGJeepCan.this.mLogoType == 115 || BGJeepCan.this.mLogoType == 116) {
                                            OnHandleCanWheelTrackCmd(bydata);
                                        } else {
                                            OnHandleCanAirCmd(bydata);
                                        }
                                        break;
                                    case 6:
                                        if (BGJeepCan.this.mLogoType == 115 || BGJeepCan.this.mLogoType == 116) {
                                            OnHandleCanDaQieDoorCmd(bydata);
                                        } else if (BGJeepCan.this.mLogoType == 98 || BGJeepCan.this.mLogoType == 97) {
                                            OnHandleOutSideCmd(bydata);
                                        }
                                        break;
                                    case 7:
                                        OnHandleCanVehicleControlSetCmd(bydata);
                                        break;
                                    case 8:
                                        OnHandleCanBackRadarInfoCmd(bydata);
                                        break;
                                    case 9:
                                        OnHandleCanWheelTrackCmd(bydata);
                                        break;
                                    case 10:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanPwrAMPInfoCmd(bydata);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(BGJeepCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (BGJeepCan.this.mLogoType == 115 || BGJeepCan.this.mLogoType == 116) {
                                if (bydata[3] != 0) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.receive_can_key_time = 0;
                                    if (bydata[3] != 0) {
                                        BaseCan.iCanCar_button = bydata[3] & 255;
                                        Log.i(BGJeepCan.TAG, "OnHandleCanWheelKeyCmd iCanCar_button == " + BaseCan.iCanCar_button);
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                    }
                                } else if (bydata[3] == 0) {
                                    BaseCan.receive_can_key_time = 0;
                                    if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        if (BaseCan.iCanCar_button <= 255) {
                                            if (BaseCan.iCanCar_button == 1) {
                                                BaseCan.g_byKeyVal = 3;
                                            } else if (BaseCan.iCanCar_button == 2) {
                                                BaseCan.g_byKeyVal = 2;
                                            } else if (BaseCan.iCanCar_button == 3) {
                                                BaseCan.g_byKeyVal = 3;
                                            } else if (BaseCan.iCanCar_button == 4) {
                                                BaseCan.g_byKeyVal = 2;
                                            } else if (BaseCan.iCanCar_button == 5) {
                                                BaseCan.g_byKeyVal = 6;
                                            } else if (BaseCan.iCanCar_button == 6) {
                                                BaseCan.g_byKeyVal = 85;
                                            } else if (BaseCan.iCanCar_button == 7) {
                                                BaseCan.g_byKeyVal = 9;
                                            } else if (BaseCan.iCanCar_button == 8) {
                                                BaseCan.g_byKeyVal = 16;
                                            } else if (BaseCan.iCanCar_button == 9) {
                                                BaseCan.g_byKeyVal = 6;
                                            } else if (BaseCan.iCanCar_button == 10) {
                                                BaseCan.g_byKeyVal = 5;
                                            } else if (BaseCan.iCanCar_button != 11 && BaseCan.iCanCar_button != 12) {
                                                int i = BaseCan.iCanCar_button;
                                            }
                                            BaseCan.iCanCar_button = 0;
                                        }
                                    }
                                }
                            } else if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(BGJeepCan.TAG, "OnHandleCanKeyCmd iCanCar_button == " + BaseCan.iCanCar_button);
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
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 3) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 4) {
                                            BaseCan.g_byKeyVal = 13;
                                        } else if (BaseCan.iCanCar_button == 5) {
                                            BaseCan.g_byKeyVal = 19;
                                        } else if (BaseCan.iCanCar_button == 6) {
                                            BaseCan.g_byKeyVal = 18;
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 8) {
                                            BaseCan.g_byKeyVal = 2;
                                        }
                                        BaseCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCan.receive_can_key_time++;
                                if (BaseCan.iCanCar_button == 6) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 18;
                                } else if (BaseCan.iCanCar_button == 5) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 19;
                                } else if (BaseCan.iCanCar_button == 8) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 8;
                                    }
                                } else if (BaseCan.iCanCar_button == 7) {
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
                            Log.i(BGJeepCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                BGJeepCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanWheelKeyCmd(byte[] bydata) {
                            Log.i(BGJeepCan.TAG, "OnHandleCanWheelKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (BGJeepCan.this.mLogoType == 115 || BGJeepCan.this.mLogoType == 116) {
                                if (bydata[3] != 0) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.receive_can_key_time = 0;
                                    if (bydata[3] != 0) {
                                        BaseCan.iCanCar_button = bydata[3] & 255;
                                        Log.i(BGJeepCan.TAG, "OnHandleCanWheelKeyCmd iCanCar_button == " + BaseCan.iCanCar_button);
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                    }
                                } else if (bydata[3] == 0) {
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
                                                BaseCan.g_byKeyVal = 14;
                                            } else if (BaseCan.iCanCar_button == 7) {
                                                BaseCan.g_byKeyVal = 116;
                                            } else if (BaseCan.iCanCar_button == 8) {
                                                BaseCan.g_byKeyVal = 23;
                                            }
                                            BaseCan.iCanCar_button = 0;
                                        }
                                    }
                                }
                            } else if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(BGJeepCan.TAG, "OnHandleCanWheelKeyCmd iCanCar_button == " + BaseCan.iCanCar_button);
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCan.receive_can_key_time = 0;
                                if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCan.iCanCar_button <= 255) {
                                        if (BaseCan.iCanCar_button == 17) {
                                            BaseCan.g_byKeyVal = 18;
                                        } else if (BaseCan.iCanCar_button == 18) {
                                            BaseCan.g_byKeyVal = 19;
                                        } else if (BaseCan.iCanCar_button == 19) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 20) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 21) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 22) {
                                            BaseCan.g_byKeyVal = 14;
                                        } else if (BaseCan.iCanCar_button == 23) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 24) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 25) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 26) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 27) {
                                            BaseCan.g_byKeyVal = 14;
                                        } else if (BaseCan.iCanCar_button == 28) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 29) {
                                            BaseCan.g_byKeyVal = 2;
                                        }
                                        BaseCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCan.receive_can_key_time++;
                                if (BaseCan.iCanCar_button == 17) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 18;
                                } else if (BaseCan.iCanCar_button == 18) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 19;
                                } else if (BaseCan.iCanCar_button == 23) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 17;
                                    }
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(BGJeepCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                BGJeepCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleOutSideCmd(byte[] bydata) {
                            Log.i(BGJeepCan.TAG, "OnHandleOutSideCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[3] & 255;
                            String strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), (i - 40) + "℃", BGJeepCan.this.mbTmpUnitC);
                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                            intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                            BGJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanDaQieDoorCmd(byte[] bydata) {
                            Log.i(BGJeepCan.TAG, "OnHandleCanDaQieDoorCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                BGJeepCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                BGJeepCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                BGJeepCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                BGJeepCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                BGJeepCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                BGJeepCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (BGJeepCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                            }
                            if (BGJeepCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (BGJeepCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (BGJeepCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (BGJeepCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (BGJeepCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                BGJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCan.mbyDoorData = (byte) (bydata[4] & 241);
                            if ((bydata[4] & 128) > 0) {
                                BGJeepCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                BGJeepCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                BGJeepCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                BGJeepCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                BGJeepCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (BGJeepCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (BGJeepCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (BGJeepCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (BGJeepCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (BGJeepCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                BGJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(BGJeepCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = bydata[3] & 255;
                            if (BaseCan.m_iWheelTrackData == 128) {
                                return;
                            }
                            int i = BaseCan.m_iWheelTrackData;
                            if (BaseCan.m_iWheelTrackData >= 0 && BaseCan.m_iWheelTrackData <= 127) {
                                iBIT_ON = BaseCan.BIT_ON((127 - BaseCan.m_iWheelTrackData) / 3, 7);
                                Log.i(BGJeepCan.TAG, "right ===  " + iBIT_ON);
                            } else if (BaseCan.m_iWheelTrackData < 247) {
                                iBIT_ON = (BaseCan.m_iWheelTrackData - 128) / 3;
                                Log.i(BGJeepCan.TAG, "left ===  " + iBIT_ON);
                            } else {
                                BaseCan.m_iWheelTrackData = 247;
                                iBIT_ON = (BaseCan.m_iWheelTrackData - 128) / 3;
                                Log.i(BGJeepCan.TAG, "left ===  " + iBIT_ON);
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            if (bydata == null || bydata.length < 11) {
                                return;
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 6) {
                                BaseCan.m_stBackRadarInfo[0] = (byte) BGJeepCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 6) {
                                BaseCan.m_stBackRadarInfo[1] = (byte) BGJeepCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 6) {
                                BaseCan.m_stBackRadarInfo[2] = (byte) BGJeepCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 6) {
                                BaseCan.m_stBackRadarInfo[3] = (byte) BGJeepCan.this.iRadarArray[bydata[6]];
                            }
                            if (bydata[7] >= 0 && bydata[7] <= 6) {
                                BaseCan.m_stHeadRadarInfo[0] = (byte) BGJeepCan.this.iRadarArray[bydata[7]];
                            }
                            if (bydata[8] >= 0 && bydata[8] <= 6) {
                                BaseCan.m_stHeadRadarInfo[1] = (byte) BGJeepCan.this.iRadarArray[bydata[8]];
                            }
                            if (bydata[8] >= 0 && bydata[8] <= 6) {
                                BaseCan.m_stHeadRadarInfo[2] = (byte) BGJeepCan.this.iRadarArray[bydata[8]];
                            }
                            if (bydata[9] >= 0 && bydata[9] <= 6) {
                                BaseCan.m_stHeadRadarInfo[3] = (byte) BGJeepCan.this.iRadarArray[bydata[9]];
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(BaseCan.mApp.getApplicationContext(), EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCan.m_stHeadRadarInfo[0] = (byte) BGJeepCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCan.m_stHeadRadarInfo[1] = (byte) BGJeepCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCan.m_stHeadRadarInfo[2] = (byte) BGJeepCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCan.m_stHeadRadarInfo[3] = (byte) BGJeepCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(BaseCan.mApp.getApplicationContext(), EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            if (BGJeepCan.this.mAirSupplierID != 1) {
                                return;
                            }
                            Log.i(BGJeepCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                BGJeepCan.this.mCarAirState.bAirOn = true;
                            } else {
                                BGJeepCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                BGJeepCan.this.mCarAirState.bAcOn = true;
                            } else {
                                BGJeepCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                BGJeepCan.this.mCarAirState.bAcMax = true;
                            } else {
                                BGJeepCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                BGJeepCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                BGJeepCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                BGJeepCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                BGJeepCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                BGJeepCan.this.mCarAirState.bRearOn = true;
                            } else {
                                BGJeepCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                BGJeepCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                BGJeepCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[5] & 16) > 0) {
                                BGJeepCan.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                BGJeepCan.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            if ((bydata[5] & 64) > 0) {
                                BGJeepCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                BGJeepCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[5] & 16) > 0) {
                                BGJeepCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                BGJeepCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[5] & 32) > 0) {
                                BGJeepCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                BGJeepCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if (((bydata[4] & 192) >> 6) > 0) {
                                BGJeepCan.this.mCarAirState.bDualOn = false;
                            } else {
                                BGJeepCan.this.mCarAirState.bDualOn = true;
                            }
                            BGJeepCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            BGJeepCan.this.mCarAirState.byLeftAQSLevel = (bydata[8] & 192) >> 6;
                            if (BGJeepCan.this.mCarAirState.byLeftAQSLevel == 3) {
                                BGJeepCan.this.mCarAirState.byLeftAQSLevel = 2;
                            }
                            BGJeepCan.this.mCarAirState.byRightAQSLevel = (bydata[8] & 12) >> 2;
                            if (BGJeepCan.this.mCarAirState.byRightAQSLevel == 3) {
                                BGJeepCan.this.mCarAirState.byRightAQSLevel = 2;
                            }
                            BGJeepCan.this.mCarAirState.byLeftColdLevel = (bydata[8] & 48) >> 4;
                            if (BGJeepCan.this.mCarAirState.byLeftColdLevel == 3) {
                                BGJeepCan.this.mCarAirState.byLeftColdLevel = 2;
                            }
                            BGJeepCan.this.mCarAirState.byRightColdLevel = (bydata[8] & 3) >> 0;
                            if (BGJeepCan.this.mCarAirState.byRightColdLevel == 3) {
                                BGJeepCan.this.mCarAirState.byRightColdLevel = 2;
                            }
                            if ((bydata[9] & 128) > 0) {
                                BGJeepCan.this.mCarAirState.bWheelHeat = true;
                            } else {
                                BGJeepCan.this.mCarAirState.bWheelHeat = false;
                            }
                            if (BGJeepCan.m_stBasicInfo.byUnitSet == 1) {
                                BGJeepCan.this.mCarAirState.m_byTempUnit = 1;
                            } else {
                                BGJeepCan.this.mCarAirState.m_byTempUnit = 0;
                            }
                            BGJeepCan.this.m_byLeftTemp = bydata[6] & 255;
                            BGJeepCan.this.m_byRighTemp = bydata[7] & 255;
                            setSwitchTemp(BGJeepCan.this.m_byLeftTemp, BGJeepCan.this.m_byRighTemp);
                            boolean z = false;
                            for (int i = 0; i < 10; i++) {
                                if (bydata[i] != BGJeepCan.mAirDataold[i]) {
                                    z = true;
                                }
                                BGJeepCan.mAirDataold[i] = bydata[i];
                            }
                            if (z) {
                                BGJeepCan.this.mHandler.sendEmptyMessage(4096);
                            }
                            if (z) {
                                if (!BGJeepCan.this.mCarAirState.bAirOn) {
                                    BGJeepCan.this.mCarAirState.bHuaFenOn = false;
                                    BGJeepCan.this.mCarAirState.bAcMax = false;
                                    BGJeepCan.this.mCarAirState.bDualOn = false;
                                    BGJeepCan.this.mCarAirState.bAcOn = false;
                                    BGJeepCan.this.mCarAirState.m_byRighTemp = "";
                                    BGJeepCan.this.mCarAirState.m_byLeftTemp = "";
                                }
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, BGJeepCan.this.mCarAirState);
                                if (BaseCan.mApp != null) {
                                    BaseCan.mApp.getApplicationContext().sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:22:0x00a4  */
                        /* JADX WARN: Code duplicated, block: B:44:0x0141 A[PHI: r11
                          0x0141: PHI (r11v35 java.lang.String) = (r11v23 java.lang.String), (r11v41 java.lang.String) binds: [B:42:0x013e, B:34:0x0104] A[DONT_GENERATE, DONT_INLINE]] */
                        public void setSwitchTemp(int iLeft, int iRight) {
                            String string;
                            String string2;
                            String string3;
                            String string4;
                            String str = "";
                            if (BGJeepCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iLeft == 0) {
                                    string4 = BGJeepCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iLeft == 127) {
                                    string4 = BGJeepCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string4 = (iLeft < 1 || iLeft > 254) ? "" : iLeft + "°C";
                                }
                                string = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string4, BGJeepCan.this.mbTmpUnitC);
                                if (!BGJeepCan.this.mCarAirState.bAirOn) {
                                    string = "";
                                }
                            } else {
                                if (iLeft == 0) {
                                    string = BGJeepCan.this.mContext.getString(R.string.lbl_lo);
                                } else {
                                    string = iLeft != 127 ? iLeft + "°F" : BGJeepCan.this.mContext.getString(R.string.lbl_hi);
                                }
                                if (!BGJeepCan.this.mCarAirState.bAirOn) {
                                    string = "";
                                }
                            }
                            BGJeepCan.this.mCarAirState.m_byLeftTemp = string;
                            if (BGJeepCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRight == 0) {
                                    string3 = BGJeepCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRight == 127) {
                                    string3 = BGJeepCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string3 = (iRight < 1 || iRight > 254) ? "" : iRight + "°C";
                                }
                                string2 = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string3, BGJeepCan.this.mbTmpUnitC);
                                if (BGJeepCan.this.mCarAirState.bAirOn) {
                                    str = string2;
                                }
                            } else {
                                if (iRight == 0) {
                                    string2 = BGJeepCan.this.mContext.getString(R.string.lbl_lo);
                                } else {
                                    string2 = iRight != 127 ? iRight + "°F" : BGJeepCan.this.mContext.getString(R.string.lbl_hi);
                                }
                                if (BGJeepCan.this.mCarAirState.bAirOn) {
                                    str = string2;
                                }
                            }
                            BGJeepCan.this.mCarAirState.m_byRighTemp = str;
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            Log.i(BGJeepCan.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(BGJeepCan.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if ((bydata[3] & 128) > 0) {
                                Log.i(BGJeepCan.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(BGJeepCan.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            BGJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            Log.i(BGJeepCan.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            BGJeepCan bGJeepCan = BGJeepCan.this;
                            stBasicInfo stbasicinfo = BGJeepCan.m_stBasicInfo;
                            int i = ((lpCmdData[3] & 255) * 256) + (lpCmdData[4] & 255);
                            stbasicinfo.iSpeedVal = i;
                            bGJeepCan.iCarSpeed = i;
                            byte[] bArr = {(byte) BGJeepCan.this.iCarSpeed, BGJeepCan.this.byEngineSpeedH, BGJeepCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BGJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            int i = bydata[3] * 64;
                            BGJeepCan.this.byEngineSpeedH = (byte) ((i >> 8) & 255);
                            BGJeepCan.this.byEngineSpeedL = (byte) (i & 255);
                            byte[] bArr = {(byte) BGJeepCan.this.iCarSpeed, BGJeepCan.this.byEngineSpeedH, BGJeepCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BGJeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVehicleControlSetCmd(byte[] bydata) {
                            Log.i(BGJeepCan.TAG, "OnHandleCanVehicleControlSetCmd: " + EventUtils.bytesToHexString(bydata));
                            BGJeepCan.m_stBasicInfo.byParkingRadarParksense = (byte) (((bydata[3] & 255) & EventUtils.CARTYPE_TOYOTA_FORTUNE_LO) >> 6);
                            BGJeepCan.m_stBasicInfo.byVolumeAgoParksense = (byte) (((bydata[3] & 255) & 48) >> 4);
                            BGJeepCan.m_stBasicInfo.byAfterParksenseVolume = (byte) (((bydata[3] & 255) & 12) >> 2);
                            if ((bydata[3] & 2) > 0) {
                                BGJeepCan.m_stBasicInfo.bReversingRearviewMirror = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bReversingRearviewMirror = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                BGJeepCan.m_stBasicInfo.bParkingGuideLinesParkview = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bParkingGuideLinesParkview = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                BGJeepCan.m_stBasicInfo.bRain_sensingWipers = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bRain_sensingWipers = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                BGJeepCan.m_stBasicInfo.bHill_StartAssist = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bHill_StartAssist = false;
                            }
                            BGJeepCan.m_stBasicInfo.byHeadlightsOffDelay = (byte) (((bydata[5] & 255) & EventUtils.CARTYPE_TOYOTA_FORTUNE_LO) >> 6);
                            BGJeepCan.m_stBasicInfo.byHeadlightsAutomaticallyTurnOn = (byte) (((bydata[5] & 255) & 48) >> 4);
                            Log.d(BGJeepCan.TAG, "****m_stBasicInfo.byHeadlightsOffDelay*** ===" + ((int) BGJeepCan.m_stBasicInfo.byHeadlightsOffDelay));
                            if ((bydata[5] & 8) > 0) {
                                BGJeepCan.m_stBasicInfo.bHeadlightWipersStartAutomatically = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bHeadlightWipersStartAutomatically = false;
                            }
                            if ((bydata[5] & 4) > 0) {
                                BGJeepCan.m_stBasicInfo.bDaytimeRunningLights = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bDaytimeRunningLights = false;
                            }
                            if ((bydata[5] & 2) > 0) {
                                BGJeepCan.m_stBasicInfo.bLockCarTurningLightsFlashing = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bLockCarTurningLightsFlashing = false;
                            }
                            if ((bydata[6] & 128) > 0) {
                                BGJeepCan.m_stBasicInfo.bAutomaticDoorLocking = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bAutomaticDoorLocking = false;
                            }
                            if ((bydata[6] & 64) > 0) {
                                BGJeepCan.m_stBasicInfo.bAutomaticallyUnlock = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bAutomaticallyUnlock = false;
                            }
                            if ((bydata[6] & 16) > 0) {
                                BGJeepCan.m_stBasicInfo.bCarLockToneSounds = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bCarLockToneSounds = false;
                            }
                            if ((bydata[6] & 8) > 0) {
                                BGJeepCan.m_stBasicInfo.bFirstCarkeysToUnlock = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bFirstCarkeysToUnlock = false;
                            }
                            if ((bydata[6] & 4) > 0) {
                                BGJeepCan.m_stBasicInfo.bKeylessEntry = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bKeylessEntry = false;
                            }
                            if ((bydata[6] & 2) > 0) {
                                BGJeepCan.m_stBasicInfo.bSmartKeyPersonalization = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bSmartKeyPersonalization = false;
                            }
                            if ((bydata[6] & 1) > 0) {
                                BGJeepCan.m_stBasicInfo.bPowerTailgateAlarm = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bPowerTailgateAlarm = false;
                            }
                            if ((bydata[7] & 128) > 0) {
                                BGJeepCan.m_stBasicInfo.bSeatConvenientAccess = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bSeatConvenientAccess = false;
                            }
                            BGJeepCan.m_stBasicInfo.byEnginePowerOffDelay = (byte) (((bydata[7] & 255) & 96) >> 5);
                            if ((bydata[8] & 128) > 0) {
                                BGJeepCan.m_stBasicInfo.bOnOffAutomaticallyAdjust = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bOnOffAutomaticallyAdjust = false;
                            }
                            if ((bydata[8] & 64) > 0) {
                                BGJeepCan.m_stBasicInfo.bSuspensionInforDisplay = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bSuspensionInforDisplay = false;
                            }
                            if ((bydata[8] & 32) > 0) {
                                BGJeepCan.m_stBasicInfo.bTireJack = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bTireJack = false;
                            }
                            if ((bydata[8] & 16) > 0) {
                                BGJeepCan.m_stBasicInfo.bTransportMode = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bTransportMode = false;
                            }
                            if ((bydata[8] & 8) > 0) {
                                BGJeepCan.m_stBasicInfo.bWheelCalibrationMode = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bWheelCalibrationMode = false;
                            }
                            if ((bydata[9] & 128) > 0) {
                                BGJeepCan.m_stBasicInfo.bDimmingRearviewMirror = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bDimmingRearviewMirror = false;
                            }
                            BGJeepCan.m_stBasicInfo.byUnitSet = (byte) (((bydata[9] & 255) & 64) >> 6);
                            if (BGJeepCan.m_stBasicInfo.byUnitSet == 0) {
                                BGJeepCan.this.mProvider.updateRecord("unitSet_info", AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                            } else {
                                BGJeepCan.this.mProvider.updateRecord("unitSet_info", AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                            }
                            BGJeepCan.m_stBasicInfo.byLanguageSet = (byte) (((bydata[9] & 255) & 32) >> 5);
                            if ((bydata[9] & 16) > 0) {
                                BGJeepCan.m_stBasicInfo.bAutomaticComfortSystem = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bAutomaticComfortSystem = false;
                            }
                            if (BGJeepCan.this.mLogoType == 210 || BGJeepCan.this.mLogoType == 212 || BGJeepCan.this.mLogoType == 211 || BGJeepCan.this.mLogoType == 213) {
                                BGJeepCan.m_stBasicInfo.byLockCarWhistle = (byte) ((bydata[9] & 12) >> 2);
                            }
                            if (BGJeepCan.this.mLogoType == 211 || BGJeepCan.this.mLogoType == 213) {
                                if ((bydata[9] & 2) > 0) {
                                    BGJeepCan.m_stBasicInfo.byRemoteStartsWhistle = true;
                                } else {
                                    BGJeepCan.m_stBasicInfo.byRemoteStartsWhistle = false;
                                }
                            }
                            BGJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanVehicleControlSetCmd1(byte[] bydata) {
                            Log.i(BGJeepCan.TAG, "OnHandleCanVehicleControlSetCmd1: " + EventUtils.bytesToHexString(bydata));
                            if (BGJeepCan.this.mLogoType != 210 && BGJeepCan.this.mLogoType != 212 && BGJeepCan.this.mLogoType != 211) {
                                BGJeepCan.m_stBasicInfo.byParkingRadarParksense = (byte) (((bydata[3] & 255) & EventUtils.CARTYPE_TOYOTA_FORTUNE_LO) >> 6);
                                BGJeepCan.m_stBasicInfo.byVolumeAgoParksense = (byte) (((bydata[3] & 255) & 48) >> 4);
                                BGJeepCan.m_stBasicInfo.byAfterParksenseVolume = (byte) (((bydata[3] & 255) & 12) >> 2);
                            }
                            if ((bydata[3] & 2) > 0) {
                                BGJeepCan.m_stBasicInfo.bRearBrakeAssist = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bRearBrakeAssist = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                BGJeepCan.m_stBasicInfo.bHill_StartAssist = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bHill_StartAssist = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                BGJeepCan.m_stBasicInfo.bAllowsAutomaticAtartService = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bAllowsAutomaticAtartService = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                BGJeepCan.m_stBasicInfo.bAutomaticParkingBrake = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bAutomaticParkingBrake = false;
                            }
                            BGJeepCan.m_stBasicInfo.byHeadlightsOffDelay = (byte) (((bydata[5] & 255) & EventUtils.CARTYPE_TOYOTA_FORTUNE_LO) >> 6);
                            BGJeepCan.m_stBasicInfo.byHeadlightsAutomaticallyTurnOn = (byte) (((bydata[5] & 255) & 48) >> 4);
                            if ((bydata[5] & 8) > 0) {
                                BGJeepCan.m_stBasicInfo.bUnlockTurnlights = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bUnlockTurnlights = false;
                            }
                            if ((bydata[5] & 4) > 0) {
                                BGJeepCan.m_stBasicInfo.bDaytimeRunningLights = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bDaytimeRunningLights = false;
                            }
                            if ((bydata[5] & 2) > 0) {
                                BGJeepCan.m_stBasicInfo.bLockCarTurningLightsFlashing = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bLockCarTurningLightsFlashing = false;
                            }
                            if ((bydata[5] & 1) > 0) {
                                BGJeepCan.m_stBasicInfo.bCornerassistlamp = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bCornerassistlamp = false;
                            }
                            if ((bydata[6] & 128) > 0) {
                                BGJeepCan.m_stBasicInfo.bDrivingAutomaticlatch = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bDrivingAutomaticlatch = false;
                            }
                            if ((bydata[6] & 64) > 0) {
                                BGJeepCan.m_stBasicInfo.bAutomaticallyUnlock = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bAutomaticallyUnlock = false;
                            }
                            BGJeepCan.m_stBasicInfo.byLockcarhorn = (byte) (((bydata[6] & 255) & EventUtils.CARTYPE_TOYOTA_FORTUNE_LO) >> 6);
                            if ((bydata[6] & 8) > 0) {
                                BGJeepCan.m_stBasicInfo.bFirstCarkeysToUnlock = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bFirstCarkeysToUnlock = false;
                            }
                            if ((bydata[6] & 4) > 0) {
                                BGJeepCan.m_stBasicInfo.bKeylessEntry = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bKeylessEntry = false;
                            }
                            if ((bydata[6] & 2) > 0) {
                                BGJeepCan.m_stBasicInfo.bSmartKeyPersonalization = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bSmartKeyPersonalization = false;
                            }
                            BGJeepCan.m_stBasicInfo.byEnginePowerOffDelay = (byte) (((bydata[7] & 255) & 96) >> 5);
                            BGJeepCan.m_stBasicInfo.byCompassdeviation = (byte) (bydata[8] & 15);
                            if ((bydata[9] & 32) > 0) {
                                BGJeepCan.m_stBasicInfo.byLanguageSet = (byte) 1;
                            } else {
                                BGJeepCan.m_stBasicInfo.byLanguageSet = (byte) 0;
                            }
                            BGJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanVehicleControlSetCmd2(byte[] bydata) {
                            Log.i(BGJeepCan.TAG, "OnHandleCanVehicleControlSetCmd2: " + EventUtils.bytesToHexString(bydata));
                            if (((byte) ((bydata[3] & 192) >> 6)) == 1) {
                                BGJeepCan.m_stBasicInfo.bForwardCollisionWarning = false;
                            } else {
                                BGJeepCan.m_stBasicInfo.bForwardCollisionWarning = true;
                            }
                            if (((byte) ((bydata[3] & 48) >> 4)) == 1) {
                                BGJeepCan.m_stBasicInfo.bForwardWarningAutomaticBraking = false;
                            } else {
                                BGJeepCan.m_stBasicInfo.bForwardWarningAutomaticBraking = true;
                            }
                            BGJeepCan.m_stBasicInfo.byLaneDepartureWarning = (byte) ((bydata[3] & 12) >> 2);
                            BGJeepCan.m_stBasicInfo.byLaneDepartureReadjustment = (byte) ((3 & bydata[3]) >> 0);
                            BGJeepCan.m_stBasicInfo.byBusySpotAlert = (byte) ((bydata[4] & 192) >> 6);
                            if ((bydata[4] & 32) > 0) {
                                BGJeepCan.m_stBasicInfo.bParkingGuideLinesParkview = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bParkingGuideLinesParkview = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                BGJeepCan.m_stBasicInfo.bParkingParkViewImageLine = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bParkingParkViewImageLine = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                BGJeepCan.m_stBasicInfo.bRain_sensingWipers = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bRain_sensingWipers = false;
                            }
                            if ((bydata[5] & 128) > 0) {
                                BGJeepCan.m_stBasicInfo.bHeadlightWipersStartAutomatically = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bHeadlightWipersStartAutomatically = false;
                            }
                            if ((bydata[5] & 64) > 0) {
                                BGJeepCan.m_stBasicInfo.bAuto_DimmingHighBeams = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bAuto_DimmingHighBeams = false;
                            }
                            if ((bydata[6] & 128) > 0) {
                                BGJeepCan.m_stBasicInfo.bDoorAlarm = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bDoorAlarm = false;
                            }
                            BGJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                            Log.i(BGJeepCan.TAG, "OnHandleCanPwrAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                BGJeepCan.m_stBasicInfo.bMute = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bMute = false;
                            }
                            BGJeepCan.m_stBasicInfo.iVolume = bydata[3] & 255 & 127;
                            BGJeepCan.m_stBasicInfo.iBalance = bydata[4] & 255;
                            BGJeepCan.m_stBasicInfo.iFader = bydata[5] & 255;
                            BGJeepCan.m_stBasicInfo.iBass = bydata[6] & 255;
                            BGJeepCan.m_stBasicInfo.iMiddle = bydata[7] & 255;
                            BGJeepCan.m_stBasicInfo.iTreble = bydata[8] & 255;
                            BGJeepCan.m_stBasicInfo.bySpeed = (byte) ((6 & (bydata[9] & 255)) >> 1);
                            if ((bydata[9] & 1) > 0) {
                                BGJeepCan.m_stBasicInfo.bSurround_Sound = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bSurround_Sound = false;
                            }
                            if ((bydata[10] & 128) > 0) {
                                BGJeepCan.m_stBasicInfo.bAmplifier = true;
                            } else {
                                BGJeepCan.m_stBasicInfo.bAmplifier = false;
                            }
                            BGJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = bydata.length > 11 ? ((int) bydata[3]) + "" + ((int) bydata[4]) + "" + (((bydata[5] / 16) * 10) + (bydata[5] % 16)) + "-" + (((bydata[6] / 16) * 10) + (bydata[6] % 16)) + "-" + (((bydata[7] / 16) * 10) + (bydata[7] % 16)) + "V" + ((int) bydata[9]) + ((int) bydata[10]) + ((int) bydata[11]) : "";
                            Log.i(BGJeepCan.TAG, "strCanVer: " + str);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanVersionCmd_DAQIE(byte[] bydata) {
                            String str = bydata.length > 11 ? ((int) bydata[3]) + "" + ((int) bydata[4]) + "" + (((bydata[5] / 16) * 10) + (bydata[5] % 16)) + "-" + (((bydata[6] / 16) * 10) + (bydata[6] % 16)) + "-" + (((bydata[7] / 16) * 10) + (bydata[7] % 16)) + "V" + ((int) bydata[9]) + ((int) bydata[10]) + ((int) bydata[11]) : "";
                            Log.i(BGJeepCan.TAG, "strCanVer: " + str);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanCDStatusCmd(byte[] bydata) {
                            Log.i(BGJeepCan.TAG, "OnHandleCanCDStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BGJeepCan.m_stBasicInfo.byPlayMode = (byte) ((bydata[3] & 240) >> 4);
                            BGJeepCan.m_stBasicInfo.byPlayState = (byte) (bydata[3] & 15);
                            BGJeepCan.m_stBasicInfo.iTotal = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            BGJeepCan.m_stBasicInfo.iCurrentTotal = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            BGJeepCan.m_stBasicInfo.iCurrTotalTimer = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            BGJeepCan.m_stBasicInfo.iCurrentHour = bydata[10] & 255;
                            BGJeepCan.m_stBasicInfo.iCurrentMin = bydata[11] & 255;
                            BGJeepCan.m_stBasicInfo.iCurrentSec = bydata[12] & 255;
                            int i = 0;
                            if (BGJeepCan.m_stBasicInfo.iTotal == 0) {
                                BGJeepCan.this.iTotalTrackBk = 0;
                                if (BaseCan.mApp != null) {
                                    BaseCan.mApp.ClearCDLstRecord();
                                }
                            } else if (BGJeepCan.this.iTotalTrackBk != BGJeepCan.m_stBasicInfo.iTotal) {
                                BGJeepCan.this.iTotalTrackBk = BGJeepCan.m_stBasicInfo.iTotal;
                                while (i < BGJeepCan.m_stBasicInfo.iTotal) {
                                    stJeepCDInfo.CDInforListHolder cDInforListHolder = new stJeepCDInfo.CDInforListHolder();
                                    i++;
                                    cDInforListHolder.miCurrTrackNum = i + ".";
                                    cDInforListHolder.mTrackName = "曲目  " + i;
                                    if (BaseCan.mApp != null) {
                                        BaseCan.mApp.addCDLstRecord(cDInforListHolder);
                                    }
                                }
                            }
                            BGJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCDSTextInfoCmd(byte[] bydata) {
                            Log.i(BGJeepCan.TAG, "OnHandleCanCDStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BGJeepCan.m_stBasicInfo.iInforType = bydata[3] & 255;
                            BGJeepCan.m_stBasicInfo.iPlayingTracks = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            if (BGJeepCan.m_stBasicInfo.iInforType == 1) {
                                if (bydata[2] > 3) {
                                    try {
                                        BGJeepCan.m_stBasicInfo.strSongInfort = new String(bydata, 6, bydata.length - 7, "unicode");
                                    } catch (UnsupportedEncodingException e) {
                                        e.printStackTrace();
                                    }
                                } else {
                                    BGJeepCan.m_stBasicInfo.strSongInfort = "";
                                }
                            } else if (BGJeepCan.m_stBasicInfo.iInforType == 2) {
                                if (bydata[2] > 3) {
                                    try {
                                        BGJeepCan.m_stBasicInfo.strAlbumInfort = new String(bydata, 6, bydata.length - 7, "unicode");
                                    } catch (UnsupportedEncodingException e2) {
                                        e2.printStackTrace();
                                    }
                                } else {
                                    BGJeepCan.m_stBasicInfo.strAlbumInfort = "";
                                }
                            } else if (BGJeepCan.m_stBasicInfo.iInforType == 3) {
                                if (bydata[2] > 3) {
                                    try {
                                        BGJeepCan.m_stBasicInfo.strsingerInfort = new String(bydata, 6, bydata.length - 7, "unicode");
                                    } catch (UnsupportedEncodingException e3) {
                                        e3.printStackTrace();
                                    }
                                } else {
                                    BGJeepCan.m_stBasicInfo.strsingerInfort = "";
                                }
                            }
                            Log.i(BGJeepCan.TAG, "m_stCherCDInfo.byInforType = " + BGJeepCan.m_stBasicInfo.iInforType);
                            Log.i(BGJeepCan.TAG, "m_stCherCDInfo.iPlayingTracks = " + BGJeepCan.m_stBasicInfo.iPlayingTracks);
                            Log.i(BGJeepCan.TAG, "m_stCherCDInfo.iPlayingTracks = " + BGJeepCan.m_stBasicInfo.iPlayingTracks);
                            Log.i(BGJeepCan.TAG, "m_stCherCDInfo.strSongInfort: " + BGJeepCan.m_stBasicInfo.strSongInfort);
                            Log.i(BGJeepCan.TAG, "m_stCherCDInfo.strSongInfort: " + BGJeepCan.m_stBasicInfo.strCurTrackInfor);
                            BGJeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCytXfyCarAirInfo(byte[] bydata) {
                            Log.i(BGJeepCan.TAG, "OnHandleCytXfyCarAirInfo: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[2] == 9) {
                                ArrayCopyUtil.arraycopy(bydata, 3, BGJeepCan.mAirData, 0, 9);
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 3, BGJeepCan.mAirData, 0, 8);
                            }
                            boolean z = false;
                            for (int i = 0; i < 9; i++) {
                                if (BGJeepCan.mAirData[i] != BGJeepCan.mAirDataold[i]) {
                                    z = true;
                                }
                                BGJeepCan.mAirDataold[i] = BGJeepCan.mAirData[i];
                            }
                            if (z) {
                                BGJeepCan.this.mHandler.sendMessage(BGJeepCan.this.mHandler.obtainMessage(4096, BGJeepCan.mAirData));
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

    public void sendSysRTCTimerToBGDAQIECan() {
        byte[] bArr = {-80, 6, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        calendar.get(11);
        calendar.get(12);
        calendar.get(13);
        bArr[2] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        bArr[5] = (byte) calendar.get(11);
        bArr[6] = (byte) calendar.get(12);
        bArr[7] = (byte) calendar.get(13);
        SendCmdLstToCanbus(bArr);
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {-58, 4, 80, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[3] = (byte) calendar.get(11);
        bArr[4] = (byte) calendar.get(12);
        bArr[5] = (byte) calendar.get(13);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan_RZC(byte byItem) {
        byte[] bArr = {-15, 1, 5};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void refreshCamryAirInfor(byte[] bydata) {
        String strLoadTempText;
        String strLoadTempText2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        char c;
        boolean z7;
        int i;
        int i2 = bydata[0] & 255;
        if (i2 == 0 || i2 == 255) {
            strLoadTempText = "";
        } else if (i2 == 16) {
            strLoadTempText = this.mContext.getString(R.string.lbl_lo);
        } else if (i2 == 80) {
            strLoadTempText = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i3 = i2 * 5;
            if (this.mLogoType == 211 || this.mLogoType == 213 || this.mLogoType == 212 || this.mLogoType == 210) {
                if (!this.mbTmpUnitC) {
                    strLoadTempText = Integer.toString((i3 / 10) + 47) + "°F";
                } else {
                    strLoadTempText = Integer.toString(i3 / 10) + "." + Integer.toString(i3 % 10) + "°C";
                }
            } else if ((this.mLogoType == 98 || this.mLogoType == 97) && i2 / 10 > 40) {
                strLoadTempText = Integer.toString(i3 / 10) + "°F";
            } else {
                strLoadTempText = Integer.toString(i3 / 10) + "." + Integer.toString(i3 % 10) + "°C";
            }
        }
        if (this.mLogoType != 211 && this.mLogoType != 213 && this.mLogoType != 212 && this.mLogoType != 210 && ((this.mLogoType != 98 && this.mLogoType != 97) || i2 <= 80)) {
            strLoadTempText = EventUtils.LoadTempText(mApp.getApplicationContext(), strLoadTempText, this.mbTmpUnitC);
        }
        this.mCarAirState.m_byLeftTemp = strLoadTempText;
        int i4 = bydata[1] & 255;
        if (i4 == 0 || i4 == 255) {
            strLoadTempText2 = "";
        } else if (i4 <= 16) {
            strLoadTempText2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i4 >= 80) {
            strLoadTempText2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i5 = i4 * 5;
            if (this.mLogoType == 211 || this.mLogoType == 213 || this.mLogoType == 212 || this.mLogoType == 210) {
                if (!this.mbTmpUnitC) {
                    strLoadTempText2 = Integer.toString((i5 / 10) + 47) + "°F";
                } else {
                    strLoadTempText2 = Integer.toString(i5 / 10) + "." + Integer.toString(i5 % 10) + "°C";
                }
            } else if ((this.mLogoType == 98 || this.mLogoType == 97) && (i = i5 / 10) > 40) {
                strLoadTempText2 = Integer.toString(i) + "°F";
            } else {
                strLoadTempText2 = Integer.toString(i5 / 10) + "." + Integer.toString(i5 % 10) + "°C";
            }
        }
        if (this.mLogoType != 211 && this.mLogoType != 213 && this.mLogoType != 212 && this.mLogoType != 210 && ((this.mLogoType != 98 && this.mLogoType != 97) || i2 <= 80)) {
            strLoadTempText2 = EventUtils.LoadTempText(mApp.getApplicationContext(), strLoadTempText2, this.mbTmpUnitC);
        }
        this.mCarAirState.m_byRighTemp = strLoadTempText2;
        int i6 = bydata[2] & 15;
        this.mCarAirState.byFunStrength = i6;
        if (i6 > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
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
        this.mCarAirState.bLeftSeatHotLevel = bydata[3] & 3;
        this.mCarAirState.bRightSeatHotLevel = (bydata[3] >> 4) & 3;
        this.mCarAirState.byLeftColdLevel = (bydata[3] >> 2) & 3;
        this.mCarAirState.byRightColdLevel = (bydata[3] >> 6) & 3;
        if ((bydata[4] & 1) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
            z = false;
        } else {
            z = false;
            this.mCarAirState.bSmallAutoOn = false;
        }
        if ((bydata[4] & 2) > 0) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = z;
        }
        if ((bydata[4] & 4) > 0) {
            this.mCarAirState.bDualOn = z;
            z2 = true;
        } else {
            z2 = true;
            this.mCarAirState.bDualOn = true;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bAcMax = z2;
            z3 = false;
        } else {
            z3 = false;
            this.mCarAirState.bAcMax = false;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bHuaFenOn = z2;
        } else {
            this.mCarAirState.bHuaFenOn = z3;
        }
        if (this.mCarType == 97 || this.mCarType == 98) {
            z4 = true;
            z5 = false;
            if ((bydata[4] & 32) > 0) {
                this.mCarAirState.bMaxFrontOn = true;
            } else {
                this.mCarAirState.bMaxFrontOn = false;
            }
        } else if ((bydata[4] & 128) > 0) {
            z4 = true;
            this.mCarAirState.bMaxFrontOn = true;
            z5 = false;
        } else {
            z4 = true;
            z5 = false;
            this.mCarAirState.bMaxFrontOn = false;
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bRearOn = z4;
        } else {
            this.mCarAirState.bRearOn = z5;
        }
        if (this.mAirSupplierID == 5) {
            if ((bydata[4] & 8) > 0) {
                this.mCarAirState.bOutCircleOn = true;
                c = 5;
                z6 = false;
            } else {
                z6 = false;
                this.mCarAirState.bOutCircleOn = false;
                c = 5;
            }
        } else {
            z6 = false;
            int i7 = bydata[5] & 3;
            if (i7 == 1) {
                this.mCarAirState.bOutCircleOn = true;
            } else if (i7 != 2 && i7 == 3) {
                this.mCarAirState.bOutCircleOn = false;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
            c = 5;
        }
        if ((bydata[c] & 128) > 0) {
            z7 = 1;
            this.mCarAirState.bWheelHeat = true;
        } else {
            z7 = 1;
            this.mCarAirState.bWheelHeat = z6;
        }
        if (bydata.length > 6) {
            if ((bydata[6] & z7) > 0) {
                this.mCarAirState.bPCSOn = z7;
            } else {
                this.mCarAirState.bPCSOn = z6;
            }
            if ((2 & bydata[6]) > 0) {
                this.mCarAirState.bSportModeOn = z7;
            } else {
                this.mCarAirState.bSportModeOn = z6;
            }
            if ((bydata[6] & 4) > 0) {
                this.mCarAirState.bAutoStart_Stop_On = z7;
            } else {
                this.mCarAirState.bAutoStart_Stop_On = z6;
            }
            if ((bydata[6] & 8) > 0) {
                this.mCarAirState.bLaneDepartureOn = z7;
            } else {
                this.mCarAirState.bLaneDepartureOn = z6;
            }
            if ((bydata[6] & 16) > 0) {
                this.mCarAirState.bESPOn = z7;
            } else {
                this.mCarAirState.bESPOn = z6;
            }
            if ((bydata[6] & 32) > 0) {
                this.mCarAirState.bPOffOn = z7;
            } else {
                this.mCarAirState.bPOffOn = z6;
            }
            if ((bydata[6] & 64) > 0) {
                this.mCarAirState.bECOOn = z7;
            } else {
                this.mCarAirState.bECOOn = z6;
            }
            if ((bydata[6] & 128) > 0) {
                this.mCarAirState.bAutoParkingOn = z7;
            } else {
                this.mCarAirState.bAutoParkingOn = z6;
            }
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bHuaFenOn = z6;
            this.mCarAirState.bAcMax = z6;
            this.mCarAirState.bDualOn = z6;
            this.mCarAirState.bAcOn = z6;
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnRefreshCanAirInfo() {
        boolean z;
        Log.i(TAG, "OnRefreshCanAirInfo");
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
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnWheelHot, this.mCarAirState.bWheelHeat);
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
        setAirFanLevel(this.mCarAirState.byFunStrength);
        int i = this.mCarAirState.bLeftSeatHotLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.bLeftSeatHotLevel > 0);
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i != 0) {
            if ((i == 1 || i == 2 || i == 3) && textView != null) {
                textView.setText(i + "");
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 != 0) {
            if ((i2 == 1 || i2 == 2 || i2 == 3) && textView2 != null) {
                textView2.setText("" + i2);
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
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i4 != 0) {
            if ((i4 == 1 || i4 == 2 || i4 == 3) && textView4 != null) {
                textView4.setText("" + i4);
            }
        } else if (textView4 != null) {
            textView4.setText("");
        }
        setAirBtnColor(R.id.btnPCS, this.mCarAirState.bPCSOn);
        setAirBtnColor(R.id.btnSportMode, this.mCarAirState.bSportModeOn);
        setAirBtnColor(R.id.btnAutoStartStop, this.mCarAirState.bAutoStart_Stop_On);
        setAirBtnColor(R.id.btnLaneDeparture, this.mCarAirState.bLaneDepartureOn);
        setAirBtnColor(R.id.btnESP, this.mCarAirState.bESPOn);
        setAirBtnColor(R.id.btnPOff, this.mCarAirState.bPOffOn);
        setAirBtnColor(R.id.btnECO, this.mCarAirState.bECOOn);
        setAirBtnColor(R.id.btnAutoParking, this.mCarAirState.bAutoParkingOn);
    }

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        Log.i(TAG, "setAirFanLevel: ");
        if (horizonSeekBar == null) {
            return;
        }
        if (this.mLogoType == 210) {
            horizonSeekBar.setMax(4);
        }
        if (level < 0) {
            level = 0;
        }
        if (level > 8) {
            level = 8;
        }
        if (level >= 8 || this.mCarAirState.bSmallAutoOn) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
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

    public void SendMediaInforToCan() {
        byte[] bArr = {-112, 31, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        String str = String.format("T%02d-%02d:%02d:%02d", Integer.valueOf(this.iCurTrack), Integer.valueOf(this.iCurHourTime), Integer.valueOf(this.iCurMinTime), Integer.valueOf(this.iCurSecTime));
        ArrayCopyUtil.arraycopy(stringToUnicode(str), 0, bArr, 3, str.length() * 2);
        SendCmdLstToCanbus(bArr);
    }

    void LoadCanSndSet() {
        if (this.mProvider != null) {
            m_stBasicInfo.iVolume = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            m_stBasicInfo.iBalance = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 10);
            m_stBasicInfo.iFader = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 10);
            m_stBasicInfo.iBass = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 9);
            m_stBasicInfo.iMiddle = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 9);
            m_stBasicInfo.iTreble = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 9);
            m_stBasicInfo.bySpeed = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_BYSPEED_CAN, 0);
            if (this.mProvider.getRecordInteger(SysProviderOpt.SET_SURROUND_SOUND_CAN, 0) == 0) {
                m_stBasicInfo.bSurround_Sound = false;
            } else {
                m_stBasicInfo.bSurround_Sound = true;
            }
        }
    }

    void SendSndSetToCan() {
        int iBIT_OFF;
        if (this.mLogoType == 116 || this.mLogoType == 115) {
            byte[] bArr = {-109, 6, 20, 10, 10, 10, 10, 10};
            bArr[2] = (byte) m_stBasicInfo.iVolume;
            bArr[3] = (byte) m_stBasicInfo.iBalance;
            bArr[4] = (byte) m_stBasicInfo.iFader;
            bArr[5] = (byte) m_stBasicInfo.iBass;
            bArr[6] = (byte) m_stBasicInfo.iMiddle;
            bArr[7] = (byte) m_stBasicInfo.iTreble;
            SendCmdLstToCanbus(bArr);
            return;
        }
        byte[] bArr2 = {-109, 7, 20, 10, 10, 10, 10, 10, 0};
        bArr2[2] = (byte) m_stBasicInfo.iVolume;
        bArr2[3] = (byte) m_stBasicInfo.iBalance;
        bArr2[4] = (byte) m_stBasicInfo.iFader;
        bArr2[5] = (byte) m_stBasicInfo.iBass;
        bArr2[6] = (byte) m_stBasicInfo.iMiddle;
        bArr2[7] = (byte) m_stBasicInfo.iTreble;
        int i = m_stBasicInfo.bySpeed << 1;
        if (m_stBasicInfo.bSurround_Sound) {
            iBIT_OFF = BIT_ON(i, 0);
        } else {
            iBIT_OFF = BIT_OFF(i, 0);
        }
        bArr2[8] = (byte) iBIT_OFF;
        SendCmdLstToCanbus(bArr2);
    }

    public void OnStartActivity() {
        if (this.mCarType == 47 || this.mCarType == 48 || this.mCarType == 97 || this.mCarType == 98) {
            if (this.mLogoType == 210 || this.mLogoType == 213) {
                EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.DAOQI_CONSOLE_CLASS_NAME);
            } else {
                EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.JEEP_CONSOLE_CLASS_NAME);
            }
        }
    }
}
