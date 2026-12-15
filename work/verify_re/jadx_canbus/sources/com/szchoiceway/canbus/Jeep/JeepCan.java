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
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class JeepCan extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 5;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 8;
    public static final byte CAN_BASIC_INFO_CMD = 10;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 3;
    public static final byte CAN_CD_INFO_CMD = 16;
    public static final byte CAN_CD_TEXT_INFO_CMD = 17;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 4;
    public static final byte CAN_PWR_AMP_INFO_CMD = 49;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 82;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 7;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD1 = 23;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD2 = 24;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 80;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_KEY_CMD = 1;
    public static final byte CAN_WHEEL_TRACK_CMD = 9;
    protected static final String TAG = "JeepCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private int iOusideTempbk;
    public int[] iRadarArray;
    private int iTotalTrackBk;
    private Handler mHandler;
    private JeepClickEvent mJeepClickEvt;
    protected SysInforModule mModel;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static byte[] mAirDataold = new byte[10];

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public void sendQToCan(byte byItem, byte byCmd) {
    }

    public JeepCan(Context context) {
        super(context);
        this.mJeepClickEvt = new JeepClickEvent();
        this.mModel = new SysInforModule();
        this.iRadarArray = new int[7];
        this.iTotalTrackBk = 0;
        this.iOusideTempbk = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.JeepCan.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 4096) {
                    JeepCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4099) {
                    JeepCan.this.showCarAirWnd();
                    JeepCan.this.mHandler.sendEmptyMessageDelayed(4096, 20L);
                    return;
                }
                if (i == 4101) {
                    View view = JeepCan.this.mCarAirView;
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    JeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    JeepCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != JeepCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                JeepCan.this.sendSysRTCTimerToCan();
                JeepCan.this.mHandler.removeMessages(JeepCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                JeepCan.this.mHandler.sendEmptyMessageDelayed(JeepCan.WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
                if (JeepCan.this.bFirstPowerOn) {
                    JeepCan.this.bFirstPowerOn = false;
                    byte[] bArr = {-30, 1, 0};
                    if (JeepCan.this.mCarYear == 2) {
                        bArr[1] = 1;
                    }
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    JeepCan.this.sendQToCan_RZC((byte) 5);
                    JeepCan.this.sendQToCan_RZC((byte) 48);
                    JeepCan.this.sendQToCan_RZC((byte) 10);
                    JeepCan.this.sendQToCan_RZC((byte) 7);
                    JeepCan.this.sendQToCan_RZC((byte) 23);
                    if (JeepCan.this.mCarType == 47 || JeepCan.this.mCarType == 48) {
                        boolean recordBoolean = JeepCan.this.mProvider.getRecordBoolean(SysProviderOpt.SYS_BACK_RADAR_AUTO_PARKING_KEY, false);
                        Log.i(JeepCan.TAG, "bBackRadarAutoParking = " + recordBoolean);
                        byte[] bArr2 = {-105, 2, 9, 0};
                        bArr2[3] = (byte) (recordBoolean ? 2 : 1);
                        if (JeepCan.this.mAirSupplierID == 12) {
                            bArr2 = new byte[]{-58, 2, -16, 0};
                            bArr2[3] = recordBoolean ? (byte) 1 : (byte) 0;
                        }
                        JeepCan.this.SendCmdLstToCanbus(bArr2);
                    }
                }
            }
        };
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 0;
        iArr[2] = 30;
        iArr[3] = 40;
        iArr[4] = 50;
        iArr[5] = 60;
        iArr[6] = 110;
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        Log.i(TAG, "***JeepCan****");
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
        if (this.mCarType == 47) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_camry_with_seathot);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_jeep_cherokee_hi_rzc);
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
                viewFindViewById.setOnClickListener(this.mJeepClickEvt);
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mJeepClickEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    class JeepClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        JeepClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (JeepCan.this.mBtnDelLongClick != null) {
                    JeepCan.this.mBtnDelLongClick.exitThread();
                    JeepCan.this.mBtnDelLongClick = null;
                }
                JeepCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                JeepCan.this.mBtnDelLongClick.setView(v, this, this);
                JeepCan.this.mBtnDelLongClick.start();
                JeepCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (JeepCan.this.mBtnDelLongClick != null) {
                return JeepCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:62:0x0189  */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(JeepCan.TAG, "v.getId()=" + v.getId());
            byte[] bArr = {-107, 2, 28, 1};
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            byte b = 26;
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    bArr[2] = 17;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused) {
                    }
                    bArr[2] = 17;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    bArr[2] = 18;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused2) {
                    }
                    bArr[2] = 18;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    bArr[2] = 20;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused3) {
                    }
                    bArr[2] = 20;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    bArr[2] = 19;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused4) {
                    }
                    bArr[2] = 19;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    bArr[2] = 23;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused5) {
                    }
                    bArr[2] = 23;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    bArr[2] = 27;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused6) {
                    }
                    bArr[2] = 27;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    bArr[2] = 21;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused7) {
                    }
                    bArr[2] = 21;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[2] = 29;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused8) {
                    }
                    bArr[2] = 29;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    bArr[2] = 26;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused9) {
                    }
                    bArr[2] = 26;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    bArr[2] = 24;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused10) {
                    }
                    bArr[2] = 24;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 28;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused11) {
                    }
                    bArr[2] = 28;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = 31;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused12) {
                    }
                    bArr[2] = 31;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = 30;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused13) {
                    }
                    bArr[2] = 30;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    bArr[2] = 49;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused14) {
                    }
                    bArr[2] = 49;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    bArr[2] = 48;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused15) {
                    }
                    bArr[2] = 48;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (!JeepCan.this.mCarAirState.bFunDirectLevel && JeepCan.this.mCarAirState.bFunDirectHead && JeepCan.this.mCarAirState.bFunDirectFoot) {
                        b = 24;
                    } else if (JeepCan.this.mCarAirState.bFunDirectLevel && !JeepCan.this.mCarAirState.bFunDirectHead && !JeepCan.this.mCarAirState.bFunDirectFoot) {
                        b = 25;
                    } else if (!JeepCan.this.mCarAirState.bFunDirectLevel || JeepCan.this.mCarAirState.bFunDirectHead || !JeepCan.this.mCarAirState.bFunDirectFoot) {
                        if (JeepCan.this.mCarAirState.bFunDirectLevel || JeepCan.this.mCarAirState.bFunDirectHead || !JeepCan.this.mCarAirState.bFunDirectFoot) {
                            b = 24;
                        } else {
                            b = 27;
                        }
                    }
                    bArr[2] = b;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused16) {
                    }
                    bArr[2] = b;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    if (JeepCan.this.mCarAirState.bAcOn) {
                        bArr[2] = 16;
                        bArr[3] = 1;
                        JeepCan.this.SendCmdLstToCanbus(bArr);
                        try {
                            Thread.sleep(30L);
                            break;
                        } catch (InterruptedException unused17) {
                        }
                        bArr[2] = 16;
                        bArr[3] = 0;
                        JeepCan.this.SendCmdLstToCanbus(bArr);
                    } else {
                        bArr[2] = 9;
                        bArr[3] = 1;
                        JeepCan.this.SendCmdLstToCanbus(bArr);
                        try {
                            Thread.sleep(30L);
                            break;
                        } catch (InterruptedException unused18) {
                        }
                        bArr[2] = 9;
                        bArr[3] = 0;
                        JeepCan.this.SendCmdLstToCanbus(bArr);
                    }
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    bArr[2] = 22;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused19) {
                    }
                    bArr[2] = 22;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[2] = 33;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused20) {
                    }
                    bArr[2] = 33;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[2] = 32;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused21) {
                    }
                    bArr[2] = 32;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    bArr[2] = 51;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused22) {
                    }
                    bArr[2] = 51;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    bArr[2] = 50;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused23) {
                    }
                    bArr[2] = 50;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    bArr[2] = 52;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused24) {
                    }
                    bArr[2] = 52;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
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
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused) {
                    }
                    bArr[2] = 29;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 28;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused2) {
                    }
                    bArr[2] = 28;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = 31;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused3) {
                    }
                    bArr[2] = 31;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = 30;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused4) {
                    }
                    bArr[2] = 30;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[2] = 33;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused5) {
                    }
                    bArr[2] = 33;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[2] = 32;
                    bArr[3] = 1;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused6) {
                    }
                    bArr[2] = 32;
                    bArr[3] = 0;
                    JeepCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                default:
                    return false;
            }
        }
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
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte[] bArr = {-112, 31, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
            if (((byte) mApp.getEvtService().getRadioBand()) <= 2) {
                bArr[2] = 1;
                String str = String.format("CH%d-%d.%02dMhz", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq() / 100), Integer.valueOf(mApp.getEvtService().getRadioFreq() % 100));
                ArrayCopyUtil.arraycopy(stringToUnicode(str), 0, bArr, 3, str.length() * 2);
            } else {
                bArr[2] = 2;
                String str2 = String.format("CH%d-%dKhz", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq()));
                ArrayCopyUtil.arraycopy(stringToUnicode(str2), 0, bArr, 3, str2.length() * 2);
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

    public void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.MCU_CAR_AIR_INFO);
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
            byte[] byteArrayExtra;
            String action = intent.getAction();
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                Log.i(JeepCan.TAG, "****ZXW_RADIO_INFO_EVT****");
                JeepCan.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    JeepCan.this.SendModeInfo(BaseCan.mApp.getEvtService().getValidMode());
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
                        int validCurTrack = BaseCan.mApp.getEvtService().getValidCurTrack() + 1;
                        BaseCan.mApp.getEvtService().getValidTotTrack();
                        byte[] bArr = {-112, 31, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
                        String str = String.format("T%02d-%02d:%02d:%02d", Integer.valueOf(validCurTrack), Integer.valueOf(JeepCan.this.getHourFromPosition(BaseCan.mApp.getEvtService().getValidCurTime())), Integer.valueOf(JeepCan.this.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime())), Integer.valueOf(JeepCan.this.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime())));
                        ArrayCopyUtil.arraycopy(JeepCan.stringToUnicode(str), 0, bArr, 3, str.length() * 2);
                        JeepCan.this.SendCmdLstToCanbus(bArr);
                        return;
                    }
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_INFO)) {
                if (!JeepCan.this.mIsCarAirShow || (byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA)) == null) {
                    return;
                }
                JeepCan.this.mHandler.sendMessage(JeepCan.this.mHandler.obtainMessage(4096, byteArrayExtra));
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                JeepCan.this.mBaseHandler.removeMessages(4097);
                JeepCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(JeepCan.TAG, "onReceive WHAT_SHOW_WND");
                JeepCan.this.mHandler.sendEmptyMessage(4099);
            } else {
                if (action.equals(EventUtils.WND_IN_TOP_EVENT)) {
                    return;
                }
                if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                    JeepCan.this.mHandler.sendEmptyMessage(4101);
                } else if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                    JeepCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                    JeepCan.this.mHandler.sendEmptyMessage(4102);
                }
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Jeep.JeepCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    JeepCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.JeepCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                JeepCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(JeepCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 1) {
                                OnHandleCanWheelKeyCmd(bydata);
                                return;
                            }
                            if (b == 35) {
                                OnHandleCanFrontRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 80) {
                                OnHandleCanCarEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b == 82) {
                                OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b == 3) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 4) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 5) {
                                OnHandleCanAirCmd(bydata);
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
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(JeepCan.TAG, "OnHandleCanKeyCmd iCanCar_button == " + BaseCan.iCanCar_button);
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
                            Log.i(JeepCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                JeepCan.this.sendBroadcastCanKeyExtra(JeepCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanWheelKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(JeepCan.TAG, "OnHandleCanWheelKeyCmd iCanCar_button == " + BaseCan.iCanCar_button);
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
                                        } else if (BaseCan.iCanCar_button != 19 && BaseCan.iCanCar_button != 20 && BaseCan.iCanCar_button != 30 && BaseCan.iCanCar_button != 31) {
                                            if (BaseCan.iCanCar_button == 32) {
                                                BaseCan.g_byKeyVal = 28;
                                            } else if (BaseCan.iCanCar_button == 24) {
                                                BaseCan.g_byKeyVal = 23;
                                            } else if (BaseCan.iCanCar_button == 25) {
                                                BaseCan.g_byKeyVal = 22;
                                            } else if (BaseCan.iCanCar_button == 23) {
                                                BaseCan.g_byKeyVal = 116;
                                            } else if (BaseCan.iCanCar_button == 22) {
                                                BaseCan.g_byKeyVal = 14;
                                            } else if (BaseCan.iCanCar_button == 21 || BaseCan.iCanCar_button == 26) {
                                                BaseCan.g_byKeyVal = 16;
                                            } else if (BaseCan.iCanCar_button == 27) {
                                                BaseCan.g_byKeyVal = 14;
                                            } else if (BaseCan.iCanCar_button == 28) {
                                                BaseCan.g_byKeyVal = 3;
                                            } else if (BaseCan.iCanCar_button == 29) {
                                                BaseCan.g_byKeyVal = 2;
                                            }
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
                            Log.i(JeepCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                JeepCan.this.sendBroadcastCanKeyExtra(JeepCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCan.mbyDoorData = (byte) (bydata[4] & 241);
                            if ((bydata[4] & 128) > 0) {
                                JeepCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                JeepCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                JeepCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                JeepCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                JeepCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                JeepCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                JeepCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                JeepCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                JeepCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                JeepCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (JeepCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (JeepCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (JeepCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (JeepCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (JeepCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                JeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCan.m_iWheelTrackData = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 32767;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = (SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / 28;
                            } else {
                                iBIT_ON = BaseCan.BIT_ON(i / 28, 7);
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(JeepCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(JeepCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null || bydata.length < 11) {
                                return;
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 6) {
                                BaseCan.m_stBackRadarInfo[0] = (byte) JeepCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 6) {
                                BaseCan.m_stBackRadarInfo[1] = (byte) JeepCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 6) {
                                BaseCan.m_stBackRadarInfo[2] = (byte) JeepCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 6) {
                                BaseCan.m_stBackRadarInfo[3] = (byte) JeepCan.this.iRadarArray[bydata[6]];
                            }
                            if (bydata[7] >= 0 && bydata[7] <= 6) {
                                BaseCan.m_stHeadRadarInfo[0] = (byte) JeepCan.this.iRadarArray[bydata[7]];
                            }
                            if (bydata[8] >= 0 && bydata[8] <= 6) {
                                BaseCan.m_stHeadRadarInfo[1] = (byte) JeepCan.this.iRadarArray[bydata[8]];
                            }
                            if (bydata[8] >= 0 && bydata[8] <= 6) {
                                BaseCan.m_stHeadRadarInfo[2] = (byte) JeepCan.this.iRadarArray[bydata[8]];
                            }
                            if (bydata[9] >= 0 && bydata[9] <= 6) {
                                BaseCan.m_stHeadRadarInfo[3] = (byte) JeepCan.this.iRadarArray[bydata[9]];
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(JeepCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCan.m_stHeadRadarInfo[0] = (byte) JeepCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCan.m_stHeadRadarInfo[1] = (byte) JeepCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCan.m_stHeadRadarInfo[2] = (byte) JeepCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCan.m_stHeadRadarInfo[3] = (byte) JeepCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(JeepCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(JeepCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                JeepCan.this.mCarAirState.bAirOn = true;
                            } else {
                                JeepCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                JeepCan.this.mCarAirState.bAcOn = true;
                            } else {
                                JeepCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                JeepCan.this.mCarAirState.bAcMax = true;
                            } else {
                                JeepCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                JeepCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                JeepCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                JeepCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                JeepCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                JeepCan.this.mCarAirState.bRearOn = true;
                            } else {
                                JeepCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                JeepCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                JeepCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[5] & 16) > 0) {
                                JeepCan.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                JeepCan.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            if ((bydata[5] & 64) > 0) {
                                JeepCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                JeepCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[5] & 16) > 0) {
                                JeepCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                JeepCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[5] & 32) > 0) {
                                JeepCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                JeepCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if (((bydata[4] & 192) >> 6) > 0) {
                                JeepCan.this.mCarAirState.bDualOn = true;
                            } else {
                                JeepCan.this.mCarAirState.bDualOn = false;
                            }
                            JeepCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            JeepCan.this.mCarAirState.byLeftAQSLevel = (bydata[8] & 192) >> 6;
                            JeepCan.this.mCarAirState.byRightAQSLevel = (bydata[8] & 12) >> 2;
                            JeepCan.this.mCarAirState.byLeftColdLevel = (bydata[8] & 48) >> 4;
                            JeepCan.this.mCarAirState.byRightColdLevel = (3 & bydata[8]) >> 0;
                            if (JeepCan.m_stBasicInfo.byUnitSet == 1) {
                                JeepCan.this.mCarAirState.m_byTempUnit = 1;
                            } else {
                                JeepCan.this.mCarAirState.m_byTempUnit = 0;
                            }
                            setCarAirTemp(bydata[6] & 255, bydata[7] & 255);
                            if ((bydata[9] & 128) > 0) {
                                JeepCan.this.mCarAirState.bWheelHeat = true;
                            } else {
                                JeepCan.this.mCarAirState.bWheelHeat = false;
                            }
                            int i = (bydata[10] & 255) - 40;
                            if (i != JeepCan.this.iOusideTempbk) {
                                JeepCan.this.iOusideTempbk = i;
                                String strLoadTempText = EventUtils.LoadTempText(JeepCan.this.mContext, i + "°C", JeepCan.this.mbTmpUnitC);
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                JeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            boolean z = false;
                            for (int i2 = 0; i2 < 10; i2++) {
                                if (bydata[i2] != JeepCan.mAirDataold[i2]) {
                                    z = true;
                                }
                                JeepCan.mAirDataold[i2] = bydata[i2];
                            }
                            if (z) {
                                JeepCan.this.printOutAirData(bydata);
                                JeepCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, JeepCan.this.mCarAirState);
                                JeepCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void setCarAirTemp(int leftAirData, int rightAirData) {
                            String string;
                            String string2 = "--";
                            if (leftAirData == 0) {
                                string = JeepCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftAirData == 127) {
                                string = JeepCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (leftAirData >= 13 && leftAirData <= 31) {
                                string = leftAirData + "°C";
                            } else {
                                string = (leftAirData < 60 || leftAirData > 84) ? "--" : leftAirData + "°F";
                            }
                            if (BaseCan.mApp != null) {
                                string = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, JeepCan.this.mbTmpUnitC);
                            }
                            if (!JeepCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            JeepCan.this.mCarAirState.m_byLeftTemp = string;
                            if (rightAirData == 0) {
                                string2 = JeepCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightAirData == 127) {
                                string2 = JeepCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (rightAirData >= 13 && rightAirData <= 31) {
                                string2 = rightAirData + "°C";
                            } else if (rightAirData >= 60 && rightAirData <= 84) {
                                string2 = rightAirData + "°F";
                            }
                            JeepCan.this.mCarAirState.m_byRighTemp = JeepCan.this.mCarAirState.bAirOn ? EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, JeepCan.this.mbTmpUnitC) : "";
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            Log.i(JeepCan.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(JeepCan.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if ((bydata[3] & 128) > 0) {
                                Log.i(JeepCan.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(JeepCan.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            JeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            Log.i(JeepCan.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            JeepCan jeepCan = JeepCan.this;
                            stBasicInfo stbasicinfo = JeepCan.m_stBasicInfo;
                            int i = ((lpCmdData[3] & 255) * 256) + (lpCmdData[4] & 255);
                            stbasicinfo.iSpeedVal = i;
                            jeepCan.iCarSpeed = i;
                            byte[] bArr = {(byte) JeepCan.this.iCarSpeed, JeepCan.this.byEngineSpeedH, JeepCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            JeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            JeepCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            JeepCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) JeepCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            JeepCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVehicleControlSetCmd(byte[] bydata) {
                            Log.i(JeepCan.TAG, "OnHandleCanVehicleControlSetCmd: " + EventUtils.bytesToHexString(bydata));
                            JeepCan.m_stBasicInfo.byParkingRadarParksense = (byte) (((bydata[3] & 255) & EventUtils.CARTYPE_TOYOTA_FORTUNE_LO) >> 6);
                            JeepCan.m_stBasicInfo.byVolumeAgoParksense = (byte) (((bydata[3] & 255) & 48) >> 4);
                            JeepCan.m_stBasicInfo.byAfterParksenseVolume = (byte) (((bydata[3] & 255) & 12) >> 2);
                            if ((bydata[3] & 2) > 0) {
                                JeepCan.m_stBasicInfo.bReversingRearviewMirror = true;
                            } else {
                                JeepCan.m_stBasicInfo.bReversingRearviewMirror = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                JeepCan.m_stBasicInfo.bParkingGuideLinesParkview = true;
                            } else {
                                JeepCan.m_stBasicInfo.bParkingGuideLinesParkview = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                JeepCan.m_stBasicInfo.bRain_sensingWipers = true;
                            } else {
                                JeepCan.m_stBasicInfo.bRain_sensingWipers = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                JeepCan.m_stBasicInfo.bHill_StartAssist = true;
                            } else {
                                JeepCan.m_stBasicInfo.bHill_StartAssist = false;
                            }
                            JeepCan.m_stBasicInfo.byHeadlightsOffDelay = (byte) (((bydata[5] & 255) & EventUtils.CARTYPE_TOYOTA_FORTUNE_LO) >> 6);
                            if ((bydata[5] & 8) > 0) {
                                JeepCan.m_stBasicInfo.bHeadlightWipersStartAutomatically = true;
                            } else {
                                JeepCan.m_stBasicInfo.bHeadlightWipersStartAutomatically = false;
                            }
                            if ((bydata[5] & 4) > 0) {
                                JeepCan.m_stBasicInfo.bDaytimeRunningLights = true;
                            } else {
                                JeepCan.m_stBasicInfo.bDaytimeRunningLights = false;
                            }
                            if ((bydata[5] & 2) > 0) {
                                JeepCan.m_stBasicInfo.bLockCarTurningLightsFlashing = true;
                            } else {
                                JeepCan.m_stBasicInfo.bLockCarTurningLightsFlashing = false;
                            }
                            if ((bydata[6] & 128) > 0) {
                                JeepCan.m_stBasicInfo.bAutomaticDoorLocking = true;
                            } else {
                                JeepCan.m_stBasicInfo.bAutomaticDoorLocking = false;
                            }
                            if ((bydata[6] & 64) > 0) {
                                JeepCan.m_stBasicInfo.bAutomaticallyUnlock = true;
                            } else {
                                JeepCan.m_stBasicInfo.bAutomaticallyUnlock = false;
                            }
                            if ((bydata[6] & 32) > 0) {
                                JeepCan.m_stBasicInfo.bDrivingAutomaticlatch = true;
                            } else {
                                JeepCan.m_stBasicInfo.bDrivingAutomaticlatch = false;
                            }
                            if ((bydata[6] & 16) > 0) {
                                JeepCan.m_stBasicInfo.bCarLockToneSounds = true;
                            } else {
                                JeepCan.m_stBasicInfo.bCarLockToneSounds = false;
                            }
                            if ((bydata[6] & 8) > 0) {
                                JeepCan.m_stBasicInfo.bFirstCarkeysToUnlock = true;
                            } else {
                                JeepCan.m_stBasicInfo.bFirstCarkeysToUnlock = false;
                            }
                            if ((bydata[6] & 4) > 0) {
                                JeepCan.m_stBasicInfo.bKeylessEntry = true;
                            } else {
                                JeepCan.m_stBasicInfo.bKeylessEntry = false;
                            }
                            if ((bydata[6] & 2) > 0) {
                                JeepCan.m_stBasicInfo.bSmartKeyPersonalization = true;
                            } else {
                                JeepCan.m_stBasicInfo.bSmartKeyPersonalization = false;
                            }
                            if ((bydata[6] & 1) > 0) {
                                JeepCan.m_stBasicInfo.bPowerTailgateAlarm = true;
                            } else {
                                JeepCan.m_stBasicInfo.bPowerTailgateAlarm = false;
                            }
                            if ((bydata[7] & 128) > 0) {
                                JeepCan.m_stBasicInfo.bSeatConvenientAccess = true;
                            } else {
                                JeepCan.m_stBasicInfo.bSeatConvenientAccess = false;
                            }
                            JeepCan.m_stBasicInfo.byEnginePowerOffDelay = (byte) (((bydata[7] & 255) & 96) >> 5);
                            if ((bydata[8] & 128) > 0) {
                                JeepCan.m_stBasicInfo.bOnOffAutomaticallyAdjust = true;
                            } else {
                                JeepCan.m_stBasicInfo.bOnOffAutomaticallyAdjust = false;
                            }
                            if ((bydata[8] & 64) > 0) {
                                JeepCan.m_stBasicInfo.bSuspensionInforDisplay = true;
                            } else {
                                JeepCan.m_stBasicInfo.bSuspensionInforDisplay = false;
                            }
                            if ((bydata[8] & 32) > 0) {
                                JeepCan.m_stBasicInfo.bTireJack = true;
                            } else {
                                JeepCan.m_stBasicInfo.bTireJack = false;
                            }
                            if ((bydata[8] & 16) > 0) {
                                JeepCan.m_stBasicInfo.bTransportMode = true;
                            } else {
                                JeepCan.m_stBasicInfo.bTransportMode = false;
                            }
                            if ((8 & bydata[8]) > 0) {
                                JeepCan.m_stBasicInfo.bWheelCalibrationMode = true;
                            } else {
                                JeepCan.m_stBasicInfo.bWheelCalibrationMode = false;
                            }
                            if ((bydata[9] & 128) > 0) {
                                JeepCan.m_stBasicInfo.bDimmingRearviewMirror = true;
                            } else {
                                JeepCan.m_stBasicInfo.bDimmingRearviewMirror = false;
                            }
                            JeepCan.m_stBasicInfo.byUnitSet = (byte) (((bydata[9] & 255) & 64) >> 6);
                            JeepCan.m_stBasicInfo.byLanguageSet = (byte) (((bydata[9] & 255) & 32) >> 5);
                            if ((bydata[10] & 128) > 0) {
                                JeepCan.m_stBasicInfo.bParkingParkViewImageLine = true;
                            } else {
                                JeepCan.m_stBasicInfo.bParkingParkViewImageLine = false;
                            }
                            if ((bydata[10] & 64) > 0) {
                                JeepCan.m_stBasicInfo.bBackRadarAutomaticParking = true;
                            } else {
                                JeepCan.m_stBasicInfo.bBackRadarAutomaticParking = false;
                            }
                            if ((bydata[10] & 32) > 0) {
                                JeepCan.m_stBasicInfo.bAllowsAutomaticAtartService = true;
                            } else {
                                JeepCan.m_stBasicInfo.bAllowsAutomaticAtartService = false;
                            }
                            if ((bydata[10] & 16) > 0) {
                                JeepCan.m_stBasicInfo.bAutomaticParkingBrake = true;
                            } else {
                                JeepCan.m_stBasicInfo.bAutomaticParkingBrake = false;
                            }
                            JeepCan.m_stBasicInfo.byLaneDepartureReadjustment = (byte) (7 & bydata[10] & 255);
                            if ((bydata[11] & 128) > 0) {
                                JeepCan.m_stBasicInfo.bBusySpotAlert = true;
                            } else {
                                JeepCan.m_stBasicInfo.bBusySpotAlert = false;
                            }
                            if ((bydata[11] & 64) > 0) {
                                JeepCan.m_stBasicInfo.bForwardWarningAutomaticBraking = true;
                            } else {
                                JeepCan.m_stBasicInfo.bForwardWarningAutomaticBraking = false;
                            }
                            if ((bydata[11] & 32) > 0) {
                                JeepCan.m_stBasicInfo.bForwardCollisionWarning = true;
                            } else {
                                JeepCan.m_stBasicInfo.bForwardCollisionWarning = false;
                            }
                            if ((bydata[11] & 16) > 0) {
                                JeepCan.m_stBasicInfo.bAuto_DimmingHighBeams = true;
                            } else {
                                JeepCan.m_stBasicInfo.bAuto_DimmingHighBeams = false;
                            }
                            if ((bydata[11] & 4) > 0) {
                                JeepCan.m_stBasicInfo.bDoorAlarm = true;
                            } else {
                                JeepCan.m_stBasicInfo.bDoorAlarm = false;
                            }
                            if ((bydata[11] & 3) > 0) {
                                JeepCan.m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating = true;
                            } else {
                                JeepCan.m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating = false;
                            }
                            if ((bydata[12] & 128) > 0) {
                                JeepCan.m_stBasicInfo.bPARKVIEWFixedGuideWire = true;
                            } else {
                                JeepCan.m_stBasicInfo.bPARKVIEWFixedGuideWire = false;
                            }
                            JeepCan.m_stBasicInfo.byHeadlightsAutomaticallyTurnOn = (byte) (((bydata[12] & 255) & 96) >> 5);
                            Log.i(JeepCan.TAG, "m_stBasicInfo.byHeadlightsAutomaticallyTurnOn: " + ((int) JeepCan.m_stBasicInfo.byHeadlightsAutomaticallyTurnOn));
                            JeepCan.m_stBasicInfo.byLaneDepartureWarning = (byte) (((bydata[12] & 255) & 24) >> 3);
                            JeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanVehicleControlSetCmd1(byte[] bydata) {
                            Log.i(JeepCan.TAG, "OnHandleCanVehicleControlSetCmd1: " + EventUtils.bytesToHexString(bydata));
                            JeepCan.m_stBasicInfo.byParkingRadarParksense = (byte) (((bydata[3] & 255) & EventUtils.CARTYPE_TOYOTA_FORTUNE_LO) >> 6);
                            JeepCan.m_stBasicInfo.byVolumeAgoParksense = (byte) (((bydata[3] & 255) & 48) >> 4);
                            JeepCan.m_stBasicInfo.byAfterParksenseVolume = (byte) (((bydata[3] & 255) & 12) >> 2);
                            if ((bydata[3] & 2) > 0) {
                                JeepCan.m_stBasicInfo.bRearBrakeAssist = true;
                            } else {
                                JeepCan.m_stBasicInfo.bRearBrakeAssist = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                JeepCan.m_stBasicInfo.bHill_StartAssist = true;
                            } else {
                                JeepCan.m_stBasicInfo.bHill_StartAssist = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                JeepCan.m_stBasicInfo.bAllowsAutomaticAtartService = true;
                            } else {
                                JeepCan.m_stBasicInfo.bAllowsAutomaticAtartService = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                JeepCan.m_stBasicInfo.bAutomaticParkingBrake = true;
                            } else {
                                JeepCan.m_stBasicInfo.bAutomaticParkingBrake = false;
                            }
                            JeepCan.m_stBasicInfo.byHeadlightsOffDelay = (byte) (((bydata[5] & 255) & EventUtils.CARTYPE_TOYOTA_FORTUNE_LO) >> 6);
                            JeepCan.m_stBasicInfo.byHeadlightsAutomaticallyTurnOn = (byte) (((bydata[5] & 255) & 48) >> 4);
                            if ((bydata[5] & 8) > 0) {
                                JeepCan.m_stBasicInfo.bUnlockTurnlights = true;
                            } else {
                                JeepCan.m_stBasicInfo.bUnlockTurnlights = false;
                            }
                            if ((bydata[5] & 4) > 0) {
                                JeepCan.m_stBasicInfo.bDaytimeRunningLights = true;
                            } else {
                                JeepCan.m_stBasicInfo.bDaytimeRunningLights = false;
                            }
                            if ((bydata[5] & 2) > 0) {
                                JeepCan.m_stBasicInfo.bLockCarTurningLightsFlashing = true;
                            } else {
                                JeepCan.m_stBasicInfo.bLockCarTurningLightsFlashing = false;
                            }
                            if ((bydata[5] & 1) > 0) {
                                JeepCan.m_stBasicInfo.bCornerassistlamp = true;
                            } else {
                                JeepCan.m_stBasicInfo.bCornerassistlamp = false;
                            }
                            if ((bydata[6] & 128) > 0) {
                                JeepCan.m_stBasicInfo.bDrivingAutomaticlatch = true;
                            } else {
                                JeepCan.m_stBasicInfo.bDrivingAutomaticlatch = false;
                            }
                            if ((bydata[6] & 64) > 0) {
                                JeepCan.m_stBasicInfo.bAutomaticallyUnlock = true;
                            } else {
                                JeepCan.m_stBasicInfo.bAutomaticallyUnlock = false;
                            }
                            JeepCan.m_stBasicInfo.byLockcarhorn = (byte) (((bydata[6] & 255) & EventUtils.CARTYPE_TOYOTA_FORTUNE_LO) >> 6);
                            if ((bydata[6] & 8) > 0) {
                                JeepCan.m_stBasicInfo.bFirstCarkeysToUnlock = true;
                            } else {
                                JeepCan.m_stBasicInfo.bFirstCarkeysToUnlock = false;
                            }
                            if ((bydata[6] & 4) > 0) {
                                JeepCan.m_stBasicInfo.bKeylessEntry = true;
                            } else {
                                JeepCan.m_stBasicInfo.bKeylessEntry = false;
                            }
                            if ((bydata[6] & 2) > 0) {
                                JeepCan.m_stBasicInfo.bSmartKeyPersonalization = true;
                            } else {
                                JeepCan.m_stBasicInfo.bSmartKeyPersonalization = false;
                            }
                            JeepCan.m_stBasicInfo.byEnginePowerOffDelay = (byte) (((bydata[7] & 255) & 96) >> 5);
                            JeepCan.m_stBasicInfo.byCompassdeviation = (byte) (bydata[8] & 15);
                            if ((bydata[9] & 32) > 0) {
                                JeepCan.m_stBasicInfo.byLanguageSet = (byte) 1;
                            } else {
                                JeepCan.m_stBasicInfo.byLanguageSet = (byte) 0;
                            }
                            JeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanVehicleControlSetCmd2(byte[] bydata) {
                            Log.i(JeepCan.TAG, "OnHandleCanVehicleControlSetCmd2: " + EventUtils.bytesToHexString(bydata));
                            if (((byte) ((bydata[3] & 192) >> 6)) == 1) {
                                JeepCan.m_stBasicInfo.bForwardCollisionWarning = false;
                            } else {
                                JeepCan.m_stBasicInfo.bForwardCollisionWarning = true;
                            }
                            if (((byte) ((bydata[3] & 48) >> 4)) == 1) {
                                JeepCan.m_stBasicInfo.bForwardWarningAutomaticBraking = false;
                            } else {
                                JeepCan.m_stBasicInfo.bForwardWarningAutomaticBraking = true;
                            }
                            JeepCan.m_stBasicInfo.byLaneDepartureWarning = (byte) ((bydata[3] & 12) >> 2);
                            JeepCan.m_stBasicInfo.byLaneDepartureReadjustment = (byte) ((3 & bydata[3]) >> 0);
                            JeepCan.m_stBasicInfo.byBusySpotAlert = (byte) ((bydata[4] & 192) >> 6);
                            if ((bydata[4] & 32) > 0) {
                                JeepCan.m_stBasicInfo.bParkingGuideLinesParkview = true;
                            } else {
                                JeepCan.m_stBasicInfo.bParkingGuideLinesParkview = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                JeepCan.m_stBasicInfo.bParkingParkViewImageLine = true;
                            } else {
                                JeepCan.m_stBasicInfo.bParkingParkViewImageLine = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                JeepCan.m_stBasicInfo.bRain_sensingWipers = true;
                            } else {
                                JeepCan.m_stBasicInfo.bRain_sensingWipers = false;
                            }
                            if ((bydata[5] & 128) > 0) {
                                JeepCan.m_stBasicInfo.bHeadlightWipersStartAutomatically = true;
                            } else {
                                JeepCan.m_stBasicInfo.bHeadlightWipersStartAutomatically = false;
                            }
                            if ((bydata[5] & 64) > 0) {
                                JeepCan.m_stBasicInfo.bAuto_DimmingHighBeams = true;
                            } else {
                                JeepCan.m_stBasicInfo.bAuto_DimmingHighBeams = false;
                            }
                            if ((bydata[6] & 128) > 0) {
                                JeepCan.m_stBasicInfo.bDoorAlarm = true;
                            } else {
                                JeepCan.m_stBasicInfo.bDoorAlarm = false;
                            }
                            JeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                            Log.i(JeepCan.TAG, "OnHandleCanPwrAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                JeepCan.m_stBasicInfo.bMute = true;
                            } else {
                                JeepCan.m_stBasicInfo.bMute = false;
                            }
                            JeepCan.m_stBasicInfo.iVolume = bydata[3] & 255 & 127;
                            JeepCan.m_stBasicInfo.iBalance = bydata[4] & 255;
                            JeepCan.m_stBasicInfo.iFader = bydata[5] & 255;
                            JeepCan.m_stBasicInfo.iBass = bydata[6] & 255;
                            JeepCan.m_stBasicInfo.iMiddle = bydata[7] & 255;
                            JeepCan.m_stBasicInfo.iTreble = bydata[8] & 255;
                            JeepCan.m_stBasicInfo.bySpeed = (byte) ((6 & (bydata[9] & 255)) >> 1);
                            if ((bydata[9] & 1) > 0) {
                                JeepCan.m_stBasicInfo.bSurround_Sound = true;
                            } else {
                                JeepCan.m_stBasicInfo.bSurround_Sound = false;
                            }
                            if ((bydata[10] & 128) > 0) {
                                JeepCan.m_stBasicInfo.bAmplifier = true;
                            } else {
                                JeepCan.m_stBasicInfo.bAmplifier = false;
                            }
                            JeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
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

                        public void OnHandleCanCDStatusCmd(byte[] bydata) {
                            Log.i(JeepCan.TAG, "OnHandleCanCDStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            JeepCan.m_stBasicInfo.byPlayMode = (byte) ((bydata[3] & 240) >> 4);
                            JeepCan.m_stBasicInfo.byPlayState = (byte) (bydata[3] & 15);
                            JeepCan.m_stBasicInfo.iTotal = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            JeepCan.m_stBasicInfo.iCurrentTotal = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            JeepCan.m_stBasicInfo.iCurrTotalTimer = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            JeepCan.m_stBasicInfo.iCurrentHour = bydata[10] & 255;
                            JeepCan.m_stBasicInfo.iCurrentMin = bydata[11] & 255;
                            JeepCan.m_stBasicInfo.iCurrentSec = bydata[12] & 255;
                            int i = 0;
                            if (JeepCan.m_stBasicInfo.iTotal == 0) {
                                JeepCan.this.iTotalTrackBk = 0;
                                if (BaseCan.mApp != null) {
                                    BaseCan.mApp.ClearCDLstRecord();
                                }
                            } else if (JeepCan.this.iTotalTrackBk != JeepCan.m_stBasicInfo.iTotal) {
                                JeepCan.this.iTotalTrackBk = JeepCan.m_stBasicInfo.iTotal;
                                while (i < JeepCan.m_stBasicInfo.iTotal) {
                                    stJeepCDInfo.CDInforListHolder cDInforListHolder = new stJeepCDInfo.CDInforListHolder();
                                    i++;
                                    cDInforListHolder.miCurrTrackNum = i + ".";
                                    cDInforListHolder.mTrackName = "曲目  " + i;
                                    if (BaseCan.mApp != null) {
                                        BaseCan.mApp.addCDLstRecord(cDInforListHolder);
                                    }
                                }
                            }
                            JeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCDSTextInfoCmd(byte[] bydata) {
                            Log.i(JeepCan.TAG, "OnHandleCanCDStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            JeepCan.m_stBasicInfo.iInforType = bydata[3] & 255;
                            JeepCan.m_stBasicInfo.iPlayingTracks = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            if (JeepCan.m_stBasicInfo.iInforType == 1) {
                                if (bydata[2] > 3) {
                                    try {
                                        JeepCan.m_stBasicInfo.strSongInfort = new String(bydata, 6, bydata.length - 7, "unicode");
                                    } catch (UnsupportedEncodingException e) {
                                        e.printStackTrace();
                                    }
                                } else {
                                    JeepCan.m_stBasicInfo.strSongInfort = "";
                                }
                            } else if (JeepCan.m_stBasicInfo.iInforType == 2) {
                                if (bydata[2] > 3) {
                                    try {
                                        JeepCan.m_stBasicInfo.strAlbumInfort = new String(bydata, 6, bydata.length - 7, "unicode");
                                    } catch (UnsupportedEncodingException e2) {
                                        e2.printStackTrace();
                                    }
                                } else {
                                    JeepCan.m_stBasicInfo.strAlbumInfort = "";
                                }
                            } else if (JeepCan.m_stBasicInfo.iInforType == 3) {
                                if (bydata[2] > 3) {
                                    try {
                                        JeepCan.m_stBasicInfo.strsingerInfort = new String(bydata, 6, bydata.length - 7, "unicode");
                                    } catch (UnsupportedEncodingException e3) {
                                        e3.printStackTrace();
                                    }
                                } else {
                                    JeepCan.m_stBasicInfo.strsingerInfort = "";
                                }
                            }
                            Log.i(JeepCan.TAG, "m_stCherCDInfo.byInforType = " + JeepCan.m_stBasicInfo.iInforType);
                            Log.i(JeepCan.TAG, "m_stCherCDInfo.iPlayingTracks = " + JeepCan.m_stBasicInfo.iPlayingTracks);
                            Log.i(JeepCan.TAG, "m_stCherCDInfo.iPlayingTracks = " + JeepCan.m_stBasicInfo.iPlayingTracks);
                            Log.i(JeepCan.TAG, "m_stCherCDInfo.strSongInfort: " + JeepCan.m_stBasicInfo.strSongInfort);
                            Log.i(JeepCan.TAG, "m_stCherCDInfo.strSongInfort: " + JeepCan.m_stBasicInfo.strCurTrackInfor);
                            JeepCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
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
        setAirBtnColor(R.id.btnWheelHot, this.mCarAirState.bWheelHeat);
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
            if ((i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) && textView2 != null) {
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
        if (i4 == 0) {
            if (textView4 != null) {
                textView4.setText("");
            }
        } else if ((i4 == 1 || i4 == 2 || i4 == 3) && textView4 != null) {
            textView4.setText("" + i4);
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
}
