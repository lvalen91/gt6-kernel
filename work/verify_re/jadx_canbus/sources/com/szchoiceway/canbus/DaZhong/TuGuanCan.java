package com.szchoiceway.canbus.DaZhong;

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
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Arrays;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class TuGuanCan extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BACKLIGHT_INFO_CMD = 20;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_BODY_INFO_CMD = 65;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_GONFANG_INFO_CMD = 39;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_LIGHT_INFO_CMD = 112;
    public static final byte CAN_RADAR_INFO_CMD = 37;
    public static final byte CAN_SPEED_INFO_CMD = 22;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 38;
    public static final byte CAN__CMD = 126;
    protected static final String TAG = "TuGuanCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_REQUEST_RZC_AIR_INFO = 4232;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private static byte[] mAirDataold = new byte[9];
    private static boolean mVWAirkeyState = true;
    private boolean bHorizontally;
    private boolean bRearAirShowOld;
    private boolean bRightSighOn;
    private int iFanMode;
    public int[] iRadarArray;
    private int mBass;
    private boolean mBoseCenterpoint;
    private CYTVWClickEvent mCytVWClickEvt;
    private int mFRBalance;
    private Handler mHandler;
    private int mLRBalance;
    private int mLinkSpeed;
    private int mMid;
    protected SysInforModule mModel;
    private RzcVWClickEvent mRzcVWClickEvt;
    private int mSurroundVolume;
    private int mTreble;
    private VWClickEvent mVWClickEvt;
    private int mVolume;
    private View mlytHighLanderRearAir;
    private String strCanVerOld;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public TuGuanCan(Context context) {
        super(context);
        this.iRadarArray = new int[11];
        this.bRightSighOn = false;
        this.mModel = new SysInforModule();
        this.mVolume = 20;
        this.mBass = 0;
        this.mTreble = 0;
        this.mFRBalance = 0;
        this.mLRBalance = 0;
        this.mBoseCenterpoint = false;
        this.mSurroundVolume = 0;
        this.mLinkSpeed = 0;
        this.mMid = 0;
        this.mVWClickEvt = new VWClickEvent();
        this.mCytVWClickEvt = new CYTVWClickEvent();
        this.mRzcVWClickEvt = new RzcVWClickEvent();
        this.mlytHighLanderRearAir = null;
        this.bHorizontally = false;
        this.strCanVerOld = "";
        this.bRearAirShowOld = false;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.DaZhong.TuGuanCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    if (TuGuanCan.this.mAirSupplierID == 6 || TuGuanCan.this.mAirSupplierID == 4) {
                        TuGuanCan.this.refreshVWAirInfor((byte[]) msg.obj);
                        TuGuanCan.this.refreshTuGuanAirInfor();
                        return;
                    } else {
                        if (TuGuanCan.this.mAirSupplierID != 14 || BaseCan.mApp.getVerticalToHorizontal()) {
                            TuGuanCan.this.refreshTuGuanAirInfor();
                            return;
                        }
                        TuGuanCan.this.refreshRZCVWAirInfor((byte[]) msg.obj);
                        TuGuanCan.this.refreshTuGuanAirInfor();
                        return;
                    }
                }
                if (i == 4099) {
                    TuGuanCan.this.showCarAirWnd();
                    return;
                }
                if (i == TuGuanCan.WHAT_REQUEST_RZC_AIR_INFO) {
                    TuGuanCan.this.SendAirCmdToCanbus(new byte[]{-112, 1, 33});
                    TuGuanCan.this.mHandler.removeMessages(TuGuanCan.WHAT_REQUEST_RZC_AIR_INFO);
                    TuGuanCan.this.mHandler.sendEmptyMessageDelayed(TuGuanCan.WHAT_REQUEST_RZC_AIR_INFO, 1000L);
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    TuGuanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    TuGuanCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != TuGuanCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                try {
                    if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                        TuGuanCan.this.sendQToCan((byte) 38);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                TuGuanCan.this.mHandler.removeMessages(TuGuanCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                TuGuanCan.this.mHandler.sendEmptyMessageDelayed(TuGuanCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                if (TuGuanCan.this.bFirstPowerOn) {
                    TuGuanCan.this.bFirstPowerOn = false;
                    TuGuanCan.this.sendQToCan((byte) 22);
                    TuGuanCan.this.sendQToCan((byte) 34);
                    TuGuanCan.this.sendQToCan((byte) 35);
                    TuGuanCan.this.sendQToCan((byte) 65);
                    TuGuanCan.this.sendQToCan((byte) 48);
                    TuGuanCan.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                    TuGuanCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                    TuGuanCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    TuGuanCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 2});
                    TuGuanCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 3});
                    TuGuanCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 4});
                    TuGuanCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 48});
                    if (TuGuanCan.this.mCustomerType == 13) {
                        TuGuanCan.this.LoadCanSndSet();
                        Log.i(TuGuanCan.TAG, "handleMessage: mCustomerType" + TuGuanCan.this.mVolume + " | " + TuGuanCan.this.mBass + " | " + TuGuanCan.this.mTreble);
                        byte[] bArr = {-96, 2, 1, 0};
                        bArr[2] = 0;
                        bArr[3] = (byte) TuGuanCan.this.mVolume;
                        TuGuanCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 2;
                        bArr[3] = (byte) TuGuanCan.this.mFRBalance;
                        TuGuanCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 1;
                        bArr[3] = (byte) TuGuanCan.this.mLRBalance;
                        TuGuanCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 3;
                        bArr[3] = (byte) TuGuanCan.this.mBass;
                        TuGuanCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 5;
                        bArr[3] = (byte) TuGuanCan.this.mMid;
                        TuGuanCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 4;
                        bArr[3] = (byte) TuGuanCan.this.mTreble;
                        TuGuanCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 6;
                        bArr[3] = (byte) TuGuanCan.this.mLinkSpeed;
                        TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    }
                    TuGuanCan.this.SendAirCmdToCanbus(new byte[]{-127, 1, 1});
                    TuGuanCan.this.SendAirCmdToCanbus(new byte[]{-112, 1, 33});
                }
            }
        };
        this.iFanMode = 0;
        if (mApp.getVerticalToHorizontal()) {
            this.bHorizontally = true;
        } else {
            this.bHorizontally = false;
        }
        this.mConfiguration = new Configuration(getResources().getConfiguration());
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 16;
        iArr[2] = 32;
        iArr[3] = 48;
        iArr[4] = 64;
        iArr[5] = 80;
        iArr[6] = 96;
        iArr[7] = 112;
        iArr[8] = 128;
        iArr[9] = 144;
        iArr[10] = 160;
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_RZC_AIR_INFO, 1000L);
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
        if (this.mAirSupplierID == 9) {
            return;
        }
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
        if (this.mLogoType == 179) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_tule_hi);
        } else if (this.mLogoType == 19 && this.mAirSupplierID == 14 && !mApp.getVerticalToHorizontal()) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_golf7_with_seathot_hi_rzc);
        } else if (this.mLogoType == 19 && this.mCarYear == 1) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_passat_hi);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_tuguan_with_seathot_lo);
        }
        initView();
    }

    private void initView() {
        View viewFindViewById;
        if (this.mCarAirView == null) {
            return;
        }
        this.mlytHighLanderRearAir = this.mCarAirView.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnRearAir, R.id.BtnAirStrength, R.id.btnExitRearAir, R.id.btnAirRest, R.id.btnRearLock, R.id.btnAQS, R.id.btnRearRearLock, R.id.btnRearPower, R.id.btnRearAuto, R.id.btnRearLeftSeatHot, R.id.btnRearFWndDefrost, R.id.btnRearFanMid, R.id.btnRearFanDown, R.id.btnRearManIcon, R.id.btnRearRightSeatHot, R.id.btnRearDual, R.id.btnNanoe};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 33; i++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById2 != null) {
                if (this.mAirSupplierID == 6 || this.mAirSupplierID == 4) {
                    viewFindViewById2.setOnClickListener(this.mCytVWClickEvt);
                } else if (this.mAirSupplierID == 14 && !mApp.getVerticalToHorizontal()) {
                    viewFindViewById2.setOnClickListener(this.mRzcVWClickEvt);
                } else {
                    viewFindViewById2.setOnClickListener(this.mVWClickEvt);
                }
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById3 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById3 != null) {
                if (this.mAirSupplierID == 6 || this.mAirSupplierID == 4) {
                    viewFindViewById3.setOnClickListener(this.mCytVWClickEvt);
                } else if (this.mAirSupplierID == 14 && !mApp.getVerticalToHorizontal()) {
                    viewFindViewById3.setOnClickListener(this.mRzcVWClickEvt);
                } else {
                    viewFindViewById3.setOnClickListener(this.mVWClickEvt);
                }
            }
        }
        if (this.mLogoType == 19 && this.mAirSupplierID == 14 && mApp.getVerticalToHorizontal() && (viewFindViewById = this.mCarAirView.findViewById(R.id.btnACMax)) != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById4 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(0);
            viewFindViewById4.setOnTouchListener(this);
        }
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
        intentFilter.addAction(EventUtils.CAN_CAR_CONSOLE_EVT);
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
                TuGuanCan.this.SendRadioInfo(1);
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
                        int secFromPosition = TuGuanCan.this.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        int minFromPosition = TuGuanCan.this.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        BaseCan.mApp.getEvtService().getValidCurFolder();
                        BaseCan.mApp.getEvtService().getValidCurTime();
                        BaseCan.mApp.getEvtService().getValidTotTime();
                        byte[] bArr = {-61, 6, 0, 0, 0, 0, 0, 0};
                        if (validMode == 11) {
                            bArr[2] = (byte) (validTotTrack & 255);
                            bArr[3] = (byte) ((validTotTrack >> 8) & 255);
                            bArr[4] = (byte) (validCurTrack & 255);
                            bArr[5] = (byte) ((validCurTrack >> 8) & 255);
                            bArr[6] = (byte) minFromPosition;
                            bArr[7] = (byte) secFromPosition;
                        } else {
                            bArr[2] = (byte) validCurTrack;
                            bArr[3] = (byte) validTotTrack;
                            bArr[6] = (byte) minFromPosition;
                            bArr[7] = (byte) secFromPosition;
                        }
                        TuGuanCan.this.SendCmdLstToCanbus(bArr);
                        return;
                    }
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                Log.i(TuGuanCan.TAG, "MCU_MSG_MAIL_VOL MCU_MSG_MAIL_VOL");
                byte[] bArr2 = {-60, 1, 0};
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
                if (zIsMuteOn) {
                    bArr2[2] = (byte) BaseCan.BIT_ON(mainVolval, 7);
                } else {
                    bArr2[2] = mainVolval;
                }
                TuGuanCan.this.SendCmdLstToCanbus(bArr2);
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode2 = BaseCan.mApp.getEvtService().getValidMode();
                    Log.i(TuGuanCan.TAG, "****iValidMode**** == " + validMode2);
                    TuGuanCan.this.SendModeInfo(validMode2);
                    return;
                } catch (RemoteException e4) {
                    e4.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra != null) {
                    TuGuanCan.this.mHandler.sendMessage(TuGuanCan.this.mHandler.obtainMessage(4096, byteArrayExtra));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                TuGuanCan.this.mBaseHandler.removeMessages(4097);
                TuGuanCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                TuGuanCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT)) {
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                TuGuanCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                TuGuanCan.this.mHandler.sendEmptyMessage(4102);
            } else if (action.equals(EventUtils.CAN_CAR_CONSOLE_EVT)) {
                Log.i(TuGuanCan.TAG, EventUtils.CAN_CAR_CONSOLE_EVT);
                TuGuanCan.this.mHandler.removeMessages(TuGuanCan.WHAT_CAN_CAR_CONSOLE_EVT);
                TuGuanCan.this.mHandler.sendEmptyMessage(TuGuanCan.WHAT_CAN_CAR_CONSOLE_EVT);
            }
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
        } else if (iMode == 10) {
            bArr[2] = 8;
            bArr[3] = 33;
        } else if (iMode == 11) {
            bArr[2] = 8;
            bArr[3] = 17;
        }
        SendCmdLstToCanbus(bArr);
    }

    public void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte[] bArr = {Golf7CanService.CAN_GOLF7_TIMER_INFO, 4, 1, 1, 0, 0};
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            Log.i(TAG, "SendRadioInfo: " + mApp.getEvtService().getRadioFreq());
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

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.DaZhong.TuGuanCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    TuGuanCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.DaZhong.TuGuanCan.1.1
                        public void OnHandleCanBackLightInfoCmd(byte[] bydata) {
                        }

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                TuGuanCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            TuGuanCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(TuGuanCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 20) {
                                OnHandleCanBackLightInfoCmd(bydata);
                                return;
                            }
                            if (b == 22) {
                                OnHandleCanSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 65) {
                                OnHandleCanCarBodyCmd(bydata);
                                return;
                            }
                            if (b != 112) {
                                switch (b) {
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        if (TuGuanCan.this.mAirSupplierID != 14 || BaseCan.mApp.getVerticalToHorizontal()) {
                                            OnHandleCanAirCmd(bydata);
                                        }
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
                                        OnHandleCanRadarInfoCmd(bydata);
                                        break;
                                    case 38:
                                        OnHandleCanWheelTrackCmd(bydata);
                                        break;
                                    case 39:
                                        OnHandleCanCarGongFangInfoCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanTurnLightCmd(bydata);
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            if (bydata[3] == 2) {
                                TuGuanCan.this.bRightSighOn = true;
                            } else {
                                TuGuanCan.this.bRightSighOn = false;
                            }
                            int i = TuGuanCan.this.bRightSighOn ? 128 : 0;
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                            TuGuanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarBodyCmd(byte[] bydata) {
                            int i;
                            int i2;
                            byte b = bydata[3];
                            if (b == 1) {
                                byte b2 = bydata[4];
                                byte b3 = bydata[4];
                                byte b4 = bydata[4];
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
                            } else if (b == 2) {
                                TuGuanCan.this.iCarSpeed = (int) (((bydata[7] & 255) | ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) * 0.01f);
                                TuGuanCan.this.byEngineSpeedH = bydata[4];
                                TuGuanCan.this.byEngineSpeedL = bydata[5];
                                byte[] bArr = {(byte) TuGuanCan.this.iCarSpeed, TuGuanCan.this.byEngineSpeedH, TuGuanCan.this.byEngineSpeedL};
                                Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                                TuGuanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                byte b5 = bydata[8];
                                byte b6 = bydata[9];
                                if ((bydata[10] & 128) > 0) {
                                    i = (bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK;
                                    i2 = (bydata[11] & 255) - SupportMenu.USER_MASK;
                                } else {
                                    i = (bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK;
                                    i2 = bydata[11] & 255;
                                }
                                int i3 = (int) ((i | i2) * 0.1f);
                                if (TuGuanCan.this.mAirSupplierID != 6) {
                                    Intent intent2 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                    intent2.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i3);
                                    TuGuanCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                }
                                byte b7 = bydata[12];
                                byte b8 = bydata[13];
                                byte b9 = bydata[14];
                                byte b10 = bydata[15];
                            } else if (b == 3) {
                                byte b11 = bydata[4];
                                byte b12 = bydata[4];
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent3 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent3.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                TuGuanCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                            }
                            Intent intent4 = new Intent(EventUtils.MCU_TUGUAN_CAR_BODY_CAN_INFO);
                            intent4.putExtra(EventUtils.TUGUAN_CAR_BODY_CAN_INFO, bydata);
                            TuGuanCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                        }

                        public void OnHandleCanCarGongFangInfoCmd(byte[] bydata) {
                            Intent intent = new Intent();
                            intent.setAction(EventUtils.CAR_AMPLIFIER_EVT);
                            intent.putExtra(EventUtils.CAR_AMPLIFIER_EVT_TRA, bydata);
                            TuGuanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int i;
                            int iBIT_ON;
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i2 = BaseCan.m_iWheelTrackData & SupportMenu.USER_MASK;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                int i3 = SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData;
                                Log.i(TuGuanCan.TAG, "right ===  " + i3);
                                if (TuGuanCan.this.mAirSupplierID == 14) {
                                    iBIT_ON = i3 / 16;
                                } else {
                                    iBIT_ON = i3 / 256;
                                }
                            } else {
                                if (TuGuanCan.this.mAirSupplierID == 14) {
                                    i = i2 / 16;
                                } else {
                                    i = i2 / 256;
                                }
                                iBIT_ON = BaseCan.BIT_ON(i, 7);
                            }
                            BaseCan.sendBroadcastCanDataExtra(TuGuanCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(TuGuanCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            for (int i = 0; i < 4; i++) {
                                int i2 = i + 3;
                                if (bydata[i2] >= 0 && bydata[i2] <= 10) {
                                    BaseCan.m_stBackRadarInfo[i] = (byte) TuGuanCan.this.iRadarArray[bydata[i2]];
                                } else {
                                    BaseCan.m_stBackRadarInfo[i] = (byte) TuGuanCan.this.iRadarArray[0];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(TuGuanCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    Log.i(TuGuanCan.TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bArr));
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            for (int i = 0; i < 4; i++) {
                                int i2 = i + 3;
                                if (bydata[i2] >= 0 && bydata[i2] <= 10) {
                                    BaseCan.m_stHeadRadarInfo[i] = (byte) TuGuanCan.this.iRadarArray[bydata[i2]];
                                } else {
                                    BaseCan.m_stHeadRadarInfo[i] = (byte) TuGuanCan.this.iRadarArray[0];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(TuGuanCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    Log.i(TuGuanCan.TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bArr));
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanSpeedInfoCmd(byte[] bydata) {
                            TuGuanCan.this.iCarSpeed = ((bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) / 16;
                            byte[] bArr = {(byte) TuGuanCan.this.iCarSpeed, TuGuanCan.this.byEngineSpeedH, TuGuanCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TuGuanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(TuGuanCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(TuGuanCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                            BaseCan.g_byKeyVal = 116;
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
                            Log.i(TuGuanCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                TuGuanCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(TuGuanCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (TuGuanCan.this.mAirSupplierID == 6 || TuGuanCan.this.mAirSupplierID == 4 || bydata == null || bydata.length == 0) {
                                return;
                            }
                            boolean z = false;
                            if ((bydata[3] & 128) > 0) {
                                TuGuanCan.this.mCarAirState.bAirOn = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TuGuanCan.this.mCarAirState.bAcOn = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TuGuanCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                TuGuanCan.this.mCarAirState.bAutoOn2 = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bAutoOn2 = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TuGuanCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                TuGuanCan.this.mCarAirState.bDualOn = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                TuGuanCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                TuGuanCan.this.mCarAirState.bRearLock = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bRearLock = false;
                            }
                            byte b = (byte) (bydata[4] & 15);
                            if (b < 8) {
                                TuGuanCan.this.mCarAirState.byFunStrength = b;
                            }
                            if (b > 0) {
                                TuGuanCan.this.mCarAirState.bAirOn = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                TuGuanCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                TuGuanCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                TuGuanCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            byte b2 = bydata[4];
                            setCarAirTemp(bydata[5] & 255, bydata[6] & 255);
                            if ((bydata[7] & 128) > 0) {
                                TuGuanCan.this.mCarAirState.bAQSCircle = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bAQSCircle = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                TuGuanCan.this.mCarAirState.bRearOn = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bRearOn = false;
                            }
                            if (TuGuanCan.this.mAirSupplierID == 12 || TuGuanCan.this.mAirSupplierID == 14) {
                                if ((bydata[3] & 1) > 0) {
                                    TuGuanCan.this.mCarAirState.bRearOn = true;
                                } else {
                                    TuGuanCan.this.mCarAirState.bRearOn = false;
                                }
                            }
                            TuGuanCan.this.mCarAirState.bLeftSeatHotLevel = (bydata[7] >> 4) & 3;
                            TuGuanCan.this.mCarAirState.bRightSeatHotLevel = 3 & bydata[7];
                            if ((bydata[7] & 8) > 0) {
                                TuGuanCan.this.mCarAirState.bRUpWnd = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bRUpWnd = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                TuGuanCan.this.mCarAirState.bAcMax = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[8] & 128) > 0) {
                                TuGuanCan.this.mCarAirState.bHandControl = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bHandControl = false;
                                if ((bydata[8] & 32) > 0) {
                                    TuGuanCan.this.mCarAirState.bIsThreeTmp = true;
                                } else {
                                    TuGuanCan.this.mCarAirState.bIsThreeTmp = false;
                                }
                            }
                            if ((bydata[8] & 64) > 0) {
                                TuGuanCan.this.mCarAirState.bHaveRealLock = true;
                            } else {
                                TuGuanCan.this.mCarAirState.bHaveRealLock = false;
                            }
                            if (!TuGuanCan.this.mCarAirState.bAirOn) {
                                TuGuanCan.this.mCarAirState.bHuaFenOn = false;
                                TuGuanCan.this.mCarAirState.bAcMax = false;
                                TuGuanCan.this.mCarAirState.m_byRighTemp = "";
                                TuGuanCan.this.mCarAirState.m_byLeftTemp = "";
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, TuGuanCan.mAirDataold, 0, 8);
                            if (!Arrays.equals(TuGuanCan.this.mCarAirState.mAirData, TuGuanCan.mAirDataold)) {
                                ArrayCopyUtil.arraycopy(TuGuanCan.mAirDataold, 0, TuGuanCan.this.mCarAirState.mAirData, 0, 8);
                                z = true;
                            }
                            if (z) {
                                if (TuGuanCan.this.mAirSupplierID != 6 && TuGuanCan.this.mAirSupplierID != 4) {
                                    Message messageObtain = Message.obtain();
                                    messageObtain.what = 4096;
                                    messageObtain.obj = bydata;
                                    TuGuanCan.this.mHandler.sendMessage(messageObtain);
                                    Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                    intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TuGuanCan.this.mCarAirState);
                                    TuGuanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                                if (TuGuanCan.this.bHorizontally || BaseCan.mApp.isHorizontal()) {
                                    TuGuanCan.this.mHandler.sendEmptyMessage(4099);
                                }
                            }
                            if ((TuGuanCan.this.mLogoType == 111 || TuGuanCan.this.mLogoType == 112 || TuGuanCan.this.mLogoType == 179) && z && TuGuanCan.this.mAirSupplierID == 1) {
                                EventUtils.sendBroadcast(TuGuanCan.this.mContext, EventUtils.SHOW_CAR_AIR_EVT, bydata);
                            }
                        }

                        public void setCarAirTemp(int leftAirData, int rightAirData) {
                            String string;
                            String string2;
                            if (leftAirData == 0) {
                                string = TuGuanCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string = leftAirData != 31 ? (((double) (leftAirData * 0.5f)) + 17.5d) + "°C" : TuGuanCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            TuGuanCan.this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, TuGuanCan.this.mbTmpUnitC);
                            if (rightAirData == 0) {
                                string2 = TuGuanCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = rightAirData != 31 ? (((double) (rightAirData * 0.5f)) + 17.5d) + "°C" : TuGuanCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            TuGuanCan.this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, TuGuanCan.this.mbTmpUnitC);
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(TuGuanCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            byte b2 = bydata[3];
                            byte b3 = bydata[3];
                            if (TuGuanCan.this.mAirSupplierID != 12) {
                                if ((bydata[4] & 32) > 0) {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 2);
                                } else {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2);
                                }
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
                                TuGuanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanRadarInfoCmd(byte[] bydata) {
                            Log.i(TuGuanCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            byte b2 = bydata[3];
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(TuGuanCan.TAG, "strCanVer: " + str);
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

    @Override // com.szchoiceway.canbus.Base.BaseCan
    public void SendAck() {
        byte[] bArr = {-1};
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = {13, 8, 0};
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 1);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 1, 51};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshTuGuanAirInfor() {
        boolean z;
        Log.i(TAG, "refreshTuGuanAirInfor: ");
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
        int i = this.mCarAirState.bLeftSeatHotLevel;
        boolean z2 = true;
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
        setAirFanLevel(this.mCarAirState.byFunStrength);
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
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        setAirBtnColor(R.id.btnAQS, this.mCarAirState.bAQSCircle);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnRearRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnRUpWnd, this.mCarAirState.bRUpWnd);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setRearAirFanLevel(this.mCarAirState.byRearFunStrength);
        setAirBtnColor(R.id.btnRearDual, this.mCarAirState.bRearDualOn);
        setAirBtnColor(R.id.btnNanoe, this.mCarAirState.bIon);
        setAirBtnColor(R.id.btnIon, this.mCarAirState.bIon);
        String str3 = this.mCarAirState.m_byRearLeftTemp;
        TextView textView5 = (TextView) this.mCarAirView.findViewById(R.id.tvRearLeftTemp);
        if (textView5 != null) {
            textView5.setText(str3);
        }
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        setAirBtnColor(R.id.btnRearFWndDefrost, this.mCarAirState.bRearFunDirectHead);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshVWAirInfor(byte[] bydata) {
        boolean z;
        String string;
        String string2;
        boolean z2;
        boolean z3;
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
        if (!z || i2 == 0 || i2 == 255) {
            string = "";
        } else if (i2 <= 35) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (i2 >= 53) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i3 = i2 * 5;
            string = Integer.toString(i3 / 10) + "." + Integer.toString(i3 % 10) + "°C";
        }
        this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        int i4 = bydata[1] & 255;
        if (!z || i4 == 0 || i4 == 255) {
            string2 = "";
        } else if (i4 <= 35) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i4 >= 53) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i5 = i4 * 5;
            string2 = Integer.toString(i5 / 10) + "." + Integer.toString(i5 % 10) + "°C";
        }
        this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
        if ((bydata[3] & 4) > 0) {
            this.mCarAirState.bRearLock = true;
        } else {
            this.mCarAirState.bRearLock = false;
        }
        this.mCarAirState.bLeftSeatHotLevel = bydata[3] & 3;
        this.mCarAirState.bRightSeatHotLevel = (bydata[3] >> 4) & 3;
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
        if (this.mLogoType == 19) {
            if ((bydata[4] & 8) > 0) {
                this.mCarAirState.bOutCircleOn = true;
                z3 = false;
            } else {
                z3 = false;
                this.mCarAirState.bOutCircleOn = false;
            }
        } else {
            z3 = false;
            int i6 = bydata[5] & 3;
            if (i6 == 1) {
                this.mCarAirState.bOutCircleOn = true;
            } else if (i6 != 2 && i6 == 3) {
                this.mCarAirState.bOutCircleOn = false;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bHuaFenOn = z3;
            this.mCarAirState.bAcMax = z3;
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        Log.i(TAG, "refreshVWAirInfor end == " + EventUtils.bytesToHexString(bydata));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:119:0x0295  */
    /* JADX WARN: Code duplicated, block: B:45:0x0127  */
    /* JADX WARN: Code duplicated, block: B:66:0x019e  */
    public void refreshRZCVWAirInfor(byte[] bydata) {
        boolean z;
        String strLoadTempText;
        String strLoadTempText2;
        boolean z2;
        String string;
        if (bydata == null || bydata.length < 5) {
            return;
        }
        Log.i(TAG, "refreshRZCVWAirInfor == " + EventUtils.bytesToHexString(bydata));
        int i = (bydata[1] & 240) >> 4;
        if (i >= 0 && i <= 8) {
            this.mCarAirState.byMaxFunStrengthStall = 8;
            this.mCarAirState.byFunStrength = i;
        }
        if ((bydata[0] & 1) > 0) {
            this.mCarAirState.bAirOn = false;
            z = false;
        } else {
            this.mCarAirState.bAirOn = true;
            z = true;
        }
        int i2 = ((bydata[0] & 224) >> 5) & 255;
        if (i2 == 0) {
            this.mCarAirState.bFunDirectHead = false;
            this.mCarAirState.bFunDirectLevel = false;
            this.mCarAirState.bFunDirectFoot = false;
        } else if (i2 == 1) {
            this.mCarAirState.bFunDirectHead = false;
            this.mCarAirState.bFunDirectLevel = true;
            this.mCarAirState.bFunDirectFoot = false;
        } else if (i2 == 2) {
            this.mCarAirState.bFunDirectHead = false;
            this.mCarAirState.bFunDirectLevel = true;
            this.mCarAirState.bFunDirectFoot = true;
        } else if (i2 == 3) {
            this.mCarAirState.bFunDirectHead = false;
            this.mCarAirState.bFunDirectLevel = false;
            this.mCarAirState.bFunDirectFoot = true;
        } else if (i2 == 4) {
            this.mCarAirState.bFunDirectHead = true;
            this.mCarAirState.bFunDirectLevel = false;
            this.mCarAirState.bFunDirectFoot = true;
        } else if (i2 == 5) {
            this.mCarAirState.bFunDirectHead = true;
            this.mCarAirState.bFunDirectLevel = false;
            this.mCarAirState.bFunDirectFoot = false;
        }
        int i3 = (bydata[2] & 252) >> 2;
        this.mCarAirState.m_byTempUnit = bydata[6] & 1;
        if (!z || i3 == 0) {
            strLoadTempText = "";
        } else if (i3 >= 1 && i3 <= 15) {
            strLoadTempText = this.mContext.getString(R.string.lbl_lo);
        } else if (i3 >= 49 && i3 <= 63) {
            strLoadTempText = this.mContext.getString(R.string.lbl_hi);
        } else if (i3 < 16 || i3 > 48) {
            strLoadTempText = "";
        } else if (this.mCarAirState.m_byTempUnit == 0) {
            strLoadTempText = (((double) (i3 * 0.5f)) + 8.0d) + "°C";
        } else {
            strLoadTempText = (i3 + 48) + "°F";
        }
        if (this.mCarAirState.m_byTempUnit == 0) {
            strLoadTempText = EventUtils.LoadTempText(mApp.getApplicationContext(), strLoadTempText, this.mbTmpUnitC);
        }
        this.mCarAirState.m_byLeftTemp = strLoadTempText;
        int i4 = (bydata[3] & 252) >> 2;
        if (!z || i4 == 0) {
            strLoadTempText2 = "";
        } else if (i4 >= 1 && i4 <= 15) {
            strLoadTempText2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i4 >= 49 && i4 <= 63) {
            strLoadTempText2 = this.mContext.getString(R.string.lbl_hi);
        } else if (i4 < 16 || i4 > 48) {
            strLoadTempText2 = "";
        } else if (this.mCarAirState.m_byTempUnit == 0) {
            strLoadTempText2 = (((double) (i4 * 0.5f)) + 8.0d) + "°C";
        } else {
            strLoadTempText2 = (i4 + 48) + "°F";
        }
        if (this.mCarAirState.m_byTempUnit == 0) {
            strLoadTempText2 = EventUtils.LoadTempText(mApp.getApplicationContext(), strLoadTempText2, this.mbTmpUnitC);
        }
        this.mCarAirState.m_byRighTemp = strLoadTempText2;
        this.mCarAirState.bLeftSeatHotLevel = bydata[2] & 3;
        this.mCarAirState.bRightSeatHotLevel = bydata[3] & 3;
        this.mCarAirState.byLeftColdLevel = 0;
        this.mCarAirState.byRightColdLevel = 0;
        if ((bydata[5] & 4) > 0) {
            this.mCarAirState.bRearLock = true;
        } else {
            this.mCarAirState.bRearLock = false;
        }
        if ((bydata[0] & 16) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
        } else {
            this.mCarAirState.bSmallAutoOn = false;
        }
        if ((bydata[0] & 2) > 0) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = false;
        }
        if ((bydata[1] & 1) > 0) {
            this.mCarAirState.bDualOn = true;
        } else {
            this.mCarAirState.bDualOn = false;
        }
        if ((bydata[0] & 4) > 0) {
            this.mCarAirState.bOutCircleOn = true;
        } else {
            this.mCarAirState.bOutCircleOn = false;
        }
        if ((bydata[0] & 8) > 0) {
            this.mCarAirState.bOutCircleOn = false;
        }
        if ((bydata[1] & 8) > 0) {
            this.mCarAirState.bAcMax = true;
        } else {
            this.mCarAirState.bAcMax = false;
        }
        if ((bydata[1] & 4) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = false;
        }
        if ((bydata[1] & 2) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = false;
        }
        this.mCarAirState.byRearFunStrength = (bydata[5] & 240) >> 4;
        if ((bydata[5] & 8) > 0) {
            this.mCarAirState.bRearDualOn = true;
            z2 = false;
        } else {
            z2 = false;
            this.mCarAirState.bRearDualOn = false;
        }
        if ((bydata[5] & 2) > 0) {
            this.mCarAirState.bAQSCircle = true;
        } else {
            this.mCarAirState.bAQSCircle = z2;
        }
        if ((bydata[5] & 1) > 0) {
            this.mCarAirState.bIon = true;
        } else {
            this.mCarAirState.bIon = z2;
        }
        int i5 = (bydata[6] & 252) >> 2;
        if (i5 == 0) {
            string = "";
        } else if (i5 >= 1 && i5 <= 15) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (i5 >= 49 && i5 <= 63) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else if (i5 < 16 || i5 > 48) {
            string = "";
        } else if (this.mCarAirState.m_byTempUnit == 0) {
            string = (((double) (i5 * 0.5f)) + 8.0d) + "°C";
        } else {
            string = (i5 + 48) + "°F";
        }
        if (this.mCarAirState.m_byTempUnit == 0) {
            string = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        }
        this.mCarAirState.m_byRearLeftTemp = string;
        boolean z3 = (bydata[6] & 2) > 0;
        if (this.bRearAirShowOld != z3) {
            this.bRearAirShowOld = z3;
            WgtSetShowHide(R.id.btnRearAir, z3);
            WgtSetShowHide(R.id.tvFrontSeatControl, z3);
        }
        int i6 = ((bydata[7] & 224) >> 5) & 255;
        if (i6 == 0) {
            this.mCarAirState.bRearFunDirectHead = false;
            this.mCarAirState.bRearFunDirectLevel = false;
            this.mCarAirState.bRearFunDirectFoot = false;
        } else if (i6 == 1) {
            this.mCarAirState.bRearFunDirectHead = false;
            this.mCarAirState.bRearFunDirectLevel = true;
            this.mCarAirState.bRearFunDirectFoot = false;
        } else if (i6 == 2) {
            this.mCarAirState.bRearFunDirectHead = false;
            this.mCarAirState.bRearFunDirectLevel = true;
            this.mCarAirState.bRearFunDirectFoot = true;
        } else if (i6 == 3) {
            this.mCarAirState.bRearFunDirectHead = false;
            this.mCarAirState.bRearFunDirectLevel = false;
            this.mCarAirState.bRearFunDirectFoot = true;
        } else if (i6 == 4) {
            this.mCarAirState.bRearFunDirectHead = true;
            this.mCarAirState.bRearFunDirectLevel = false;
            this.mCarAirState.bRearFunDirectFoot = true;
        } else if (i6 == 5) {
            this.mCarAirState.bRearFunDirectHead = true;
            this.mCarAirState.bRearFunDirectLevel = false;
            this.mCarAirState.bRearFunDirectFoot = false;
        }
        String str = (bydata[10] & 255) + "";
        if (str != null && !this.strCanVerOld.equals(str)) {
            this.strCanVerOld = str;
            if (mApp != null && mApp.getEvtService() != null) {
                try {
                    mApp.getEvtService().SetCanVer2(str);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    private void setRearAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbRearAirLevel);
        if (horizonSeekBar != null) {
            if (this.mAirSupplierID == 14) {
                horizonSeekBar.setMax(8);
            }
            horizonSeekBar.setDrawText("" + level);
            if (level > 8) {
                horizonSeekBar.setDrawText("A");
            }
            horizonSeekBar.setProgress(level);
        }
    }

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (horizonSeekBar != null) {
            int i = 8;
            if (this.mAirSupplierID == 14) {
                horizonSeekBar.setMax(8);
                i = 9;
            }
            if (level >= i) {
                horizonSeekBar.setDrawText("A");
            } else {
                horizonSeekBar.setDrawText("" + level);
            }
            horizonSeekBar.setProgress(level);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan
    public void WgtSetShowHide(int iResID, boolean bShow) {
        View viewFindViewById;
        if (this.mCarAirView == null || (viewFindViewById = this.mCarAirView.findViewById(iResID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    class VWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        VWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (TuGuanCan.this.mBtnDelLongClick != null) {
                    TuGuanCan.this.mBtnDelLongClick.exitThread();
                    TuGuanCan.this.mBtnDelLongClick = null;
                }
                TuGuanCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                TuGuanCan.this.mBtnDelLongClick.setView(v, this, this);
                TuGuanCan.this.mBtnDelLongClick.start();
                TuGuanCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (TuGuanCan.this.mBtnDelLongClick != null) {
                return TuGuanCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            byte[] bArr = {-32, 2, 0, 0};
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    bArr[2] = 23;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 23;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    bArr[2] = 24;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 24;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    bArr[2] = 21;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 21;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    bArr[2] = 25;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 25;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    bArr[2] = 16;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 16;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    bArr[2] = 55;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 55;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    bArr[2] = 19;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 19;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[2] = 10;
                    bArr[3] = 10;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 10;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    bArr[2] = 57;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 57;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    bArr[2] = 56;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 56;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 9;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 9;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = 3;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 3;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = 2;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 2;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    bArr[2] = 11;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 11;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    bArr[2] = 1;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 1;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    bArr[2] = 20;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 20;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[2] = 5;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 5;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[2] = 4;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 4;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    bArr[2] = 13;
                    bArr[3] = 0;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 13;
                    bArr[3] = 1;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 2, -84, 1};
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[2] = 6;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 7;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = 12;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = 13;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[2] = 14;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[2] = 15;
                    TuGuanCan.this.SendCmdLstToCanbus(bArr);
                    break;
            }
            return false;
        }
    }

    class CYTVWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        CYTVWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (TuGuanCan.this.mBtnDelLongClick != null) {
                    TuGuanCan.this.mBtnDelLongClick.exitThread();
                    TuGuanCan.this.mBtnDelLongClick = null;
                }
                TuGuanCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                TuGuanCan.this.mBtnDelLongClick.setView(v, this, this);
                TuGuanCan.this.mBtnDelLongClick.start();
                TuGuanCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (TuGuanCan.this.mBtnDelLongClick != null) {
                return TuGuanCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(TuGuanCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    TuGuanCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    TuGuanCan.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    TuGuanCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    TuGuanCan.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    TuGuanCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    TuGuanCan.this.sendVWAirKey(3);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    TuGuanCan.this.sendVWAirKey(38);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    TuGuanCan.this.sendVWAirKey(20);
                    TuGuanCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    TuGuanCan.this.sendVWAirKey(31);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    TuGuanCan.this.sendVWAirKey(29);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    TuGuanCan.this.sendVWAirKey(21);
                    TuGuanCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    TuGuanCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    TuGuanCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    TuGuanCan.this.sendVWAirKey(45);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    TuGuanCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (TuGuanCan.this.iFanMode == 1) {
                        TuGuanCan.this.iFanMode = 2;
                        TuGuanCan.this.sendVWAirKey(3);
                    } else if (TuGuanCan.this.iFanMode == 2) {
                        TuGuanCan.this.iFanMode = 0;
                        TuGuanCan.this.sendVWAirKey(31);
                    } else {
                        TuGuanCan.this.iFanMode = 1;
                        TuGuanCan.this.sendVWAirKey(29);
                    }
                    break;
                case R.id.btnPower /* -1609954624 */:
                    TuGuanCan.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    TuGuanCan.this.sendVWAirKey(4);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    TuGuanCan.this.sendVWAirKey(37);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    TuGuanCan.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    TuGuanCan.this.sendVWAirKey(12);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    TuGuanCan.this.sendVWAirKey(46);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    TuGuanCan.this.sendVWAirKey(14);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    TuGuanCan.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    TuGuanCan.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    TuGuanCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    TuGuanCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    TuGuanCan.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    TuGuanCan.this.sendVWAirKey(12);
                    break;
            }
            return false;
        }
    }

    class RzcVWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        RzcVWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (TuGuanCan.this.mBtnDelLongClick != null) {
                    TuGuanCan.this.mBtnDelLongClick.exitThread();
                    TuGuanCan.this.mBtnDelLongClick = null;
                }
                TuGuanCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                TuGuanCan.this.mBtnDelLongClick.setView(v, this, this);
                TuGuanCan.this.mBtnDelLongClick.start();
                TuGuanCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (TuGuanCan.this.mBtnDelLongClick != null) {
                return TuGuanCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(TuGuanCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    byte[] bArr = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr[2] = 2;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr);
                    SystemClock.sleep(70L);
                    bArr[2] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    byte[] bArr2 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr2[2] = 1;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr2);
                    SystemClock.sleep(70L);
                    bArr2[2] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr2);
                    break;
                case R.id.btnAQS /* -1609955061 */:
                    byte[] bArr3 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr3[7] = 64;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr3);
                    SystemClock.sleep(70L);
                    bArr3[7] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr3);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    byte[] bArr4 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr4[2] = 32;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr4);
                    SystemClock.sleep(70L);
                    bArr4[2] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr4);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    byte[] bArr5 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr5[4] = 1;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr5);
                    SystemClock.sleep(70L);
                    bArr5[4] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr5);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    byte[] bArr6 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr6[3] = 8;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr6);
                    SystemClock.sleep(70L);
                    bArr6[3] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr6);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (TuGuanCan.this.mlytHighLanderRearAir != null) {
                        if (TuGuanCan.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            TuGuanCan.this.WgtSetShowHide(R.id.btnRearAir, false);
                            TuGuanCan.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                            TuGuanCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            TuGuanCan.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            TuGuanCan.this.WgtSetShowHide(R.id.btnRearAir, true);
                            TuGuanCan.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                            TuGuanCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            TuGuanCan.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    byte[] bArr7 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr7[4] = 16;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr7);
                    SystemClock.sleep(70L);
                    bArr7[4] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr7);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    byte[] bArr8 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr8[2] = 16;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr8);
                    SystemClock.sleep(70L);
                    bArr8[2] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr8);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    byte[] bArr9 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr9[3] = 2;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr9);
                    SystemClock.sleep(70L);
                    bArr9[3] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr9);
                    TuGuanCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    byte[] bArr10 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr10[4] = 8;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr10);
                    SystemClock.sleep(70L);
                    bArr10[4] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr10);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    byte[] bArr11 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr11[4] = 2;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr11);
                    SystemClock.sleep(70L);
                    bArr11[4] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr11);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    byte[] bArr12 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr12[3] = 1;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr12);
                    SystemClock.sleep(70L);
                    bArr12[3] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr12);
                    TuGuanCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    byte[] bArr13 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr13[5] = 2;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr13);
                    SystemClock.sleep(70L);
                    bArr13[5] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr13);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    byte[] bArr14 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr14[5] = 1;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr14);
                    SystemClock.sleep(70L);
                    bArr14[5] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr14);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    byte[] bArr15 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr15[7] = 1;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr15);
                    SystemClock.sleep(70L);
                    bArr15[7] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr15);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    byte[] bArr16 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr16[2] = 64;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr16);
                    SystemClock.sleep(70L);
                    bArr16[2] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr16);
                    break;
                case R.id.btnNanoe /* -1609954692 */:
                    byte[] bArr17 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr17[7] = 32;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr17);
                    SystemClock.sleep(70L);
                    bArr17[7] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr17);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    byte[] bArr18 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr18[2] = -128;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr18);
                    SystemClock.sleep(70L);
                    bArr18[2] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr18);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    byte[] bArr19 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr19[3] = 4;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr19);
                    SystemClock.sleep(70L);
                    bArr19[3] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr19);
                    break;
                case R.id.btnRearFWndDefrost /* -1609954532 */:
                    byte[] bArr20 = {-55, 3, 0, 0, 0};
                    bArr20[3] = 8;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr20);
                    SystemClock.sleep(70L);
                    bArr20[3] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr20);
                    break;
                case R.id.btnRearFanDown /* -1609954530 */:
                    byte[] bArr21 = {-55, 3, 0, 0, 0};
                    bArr21[3] = 16;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr21);
                    SystemClock.sleep(70L);
                    bArr21[3] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr21);
                    break;
                case R.id.btnRearFanMid /* -1609954529 */:
                    byte[] bArr22 = {-55, 3, 0, 0, 0};
                    bArr22[3] = 4;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr22);
                    SystemClock.sleep(70L);
                    bArr22[3] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr22);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    byte[] bArr23 = {-55, 3, 0, 0, 0};
                    bArr23[2] = 2;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr23);
                    SystemClock.sleep(70L);
                    bArr23[2] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr23);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    byte[] bArr24 = {-55, 3, 0, 0, 0};
                    bArr24[2] = 1;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr24);
                    SystemClock.sleep(70L);
                    bArr24[2] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr24);
                    break;
                case R.id.btnRearManIcon /* -1609954521 */:
                    byte[] bArr25 = {-55, 3, 0, 0, 0};
                    bArr25[2] = 2;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr25);
                    SystemClock.sleep(70L);
                    bArr25[2] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr25);
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    byte[] bArr26 = {-55, 3, 0, 0, 0};
                    bArr26[3] = 1;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr26);
                    SystemClock.sleep(70L);
                    bArr26[3] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr26);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    byte[] bArr27 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr27[6] = 2;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr27);
                    SystemClock.sleep(70L);
                    bArr27[6] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr27);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    byte[] bArr28 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr28[6] = 1;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr28);
                    SystemClock.sleep(70L);
                    bArr28[6] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr28);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    byte[] bArr29 = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
                    bArr29[7] = 2;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr29);
                    SystemClock.sleep(70L);
                    bArr29[7] = 0;
                    TuGuanCan.this.SendAirCmdToCanbus(bArr29);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            v.getId();
            return false;
        }
    }

    public void sendSysRTCTimerToRWRX5Can() {
        byte[] bArr = {-124, 7, 0, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        bArr[2] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        bArr[5] = (byte) calendar.get(11);
        bArr[6] = (byte) calendar.get(12);
        bArr[7] = (byte) calendar.get(13);
        bArr[8] = (byte) calendar.get(3);
        SendCmdLstToCanbus(bArr);
    }

    public void sendVWAirKey(int key) {
        byte[] bArr = new byte[8];
        bArr[0] = 48;
        bArr[1] = 51;
        bArr[2] = 5;
        bArr[3] = (byte) (key & 255);
        boolean z = mVWAirkeyState;
        bArr[4] = (byte) (z ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[5] = 0;
        bArr[6] = 0;
        bArr[7] = -86;
        mVWAirkeyState = !z;
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                mApp.getEvtService().sendCanbusData(bArr);
                mApp.getEvtService().sendCanbusData(bArr);
                mApp.getEvtService().sendCanbusData(bArr);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        Log.i("sendVWAirKey", "" + EventUtils.bytesToHexString(bArr));
    }

    void LoadCanSndSet() {
        if (this.mProvider != null) {
            this.mVolume = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            this.mLRBalance = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 10);
            this.mFRBalance = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 10);
            this.mBass = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 9);
            this.mMid = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 9);
            this.mTreble = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 9);
            this.mLinkSpeed = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_BYSPEED_CAN, 0);
        }
    }

    public void OnStartActivity() {
        EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.TUGUAN_CONSOLE_CLASS_NAME);
    }
}
