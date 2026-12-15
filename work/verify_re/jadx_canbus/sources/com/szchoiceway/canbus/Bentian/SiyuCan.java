package com.szchoiceway.canbus.Bentian;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.media.SoundPool;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.DaZhong.Golf7CanService;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class SiyuCan extends BaseCan {
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_SPEED_INFO_CMD1 = 22;
    public static final byte CAN_ENGINE_SPEED_CMD1 = 113;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_FUEL_AND_MILEAGE_CMD = 51;
    public static final byte CAN_GONGFANG_INFO = 49;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_MEDIA_INFO_CMD = 33;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = -47;
    public static final byte CAN_TURN_LIGHT_INFO_CMD1 = 112;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 50;
    public static final byte CAN_VEHICLE_SET_ACK_CMD = -48;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    protected static final String TAG = "SiyuCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_SEND_CAN_BT_STATUS_EVT = 4148;
    private static final int WHAT_SEND_CAN_CAR_TYPE_EVT = 4150;
    private static final int WHAT_SEND_CAN_MAIL_VOL_EVT = 4149;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private boolean bFunDirectFootSu;
    private boolean bFunDirectHeatSu;
    private boolean bFunDirectLevelSu;
    private boolean bRightSighOn;
    int downUpState;
    int iCarSpeedWarnVal;
    public int[] iRadarArray;
    private int iTmpbk;
    private int iTmpbk70;
    private int mBackCarAngle;
    private BnrRichanClickEvent mBnrRichanEvt;
    private DaoJunClickEvent mDaoJunClickEvt;
    private Handler mHandler;
    protected SysInforModule mModel;
    int mScreenHeight;
    int mScreenWidth;
    private boolean mSendBackCarAngle;
    private int mTmp;
    private VWClickEvent mVWClickEvt;
    int mX;
    int mXpos;
    int mY;
    int mYpos;
    private boolean mbInitSndPoolComplete;
    private SoundPool pool;
    private int sourceid;
    private static byte[] mAirDataold = new byte[13];
    private static byte[] mAirData = new byte[13];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public static stYouhaolichengInfoIdx1 m_stYouhaolichengInfoIdx1 = new stYouhaolichengInfoIdx1();
    public static stYouhaolichengInfoIdx2 m_stYouhaolichengInfoIdx2 = new stYouhaolichengInfoIdx2();
    public static stYageSetInfo m_stCarSetStatus = new stYageSetInfo();
    private static boolean mVWAirkeyState = true;

    void initSoundPool() {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public SiyuCan(Context context) {
        super(context);
        this.mModel = new SysInforModule();
        this.mBnrRichanEvt = new BnrRichanClickEvent();
        this.mVWClickEvt = new VWClickEvent();
        this.mDaoJunClickEvt = new DaoJunClickEvent();
        this.iRadarArray = new int[5];
        this.bRightSighOn = false;
        this.bFunDirectHeatSu = false;
        this.bFunDirectLevelSu = false;
        this.bFunDirectFootSu = false;
        this.sourceid = 0;
        this.iCarSpeedWarnVal = 0;
        this.mbInitSndPoolComplete = false;
        this.iTmpbk = 255;
        this.mBackCarAngle = 0;
        this.mSendBackCarAngle = true;
        this.iTmpbk70 = 255;
        this.mTmp = 0;
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Bentian.SiyuCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    if (messageObtainMessage.arg2 == 1) {
                        SiyuCan.this.sendBuickCarKey(msg.arg1, (byte) 2);
                    } else {
                        SiyuCan.this.sendBuickAirkey(msg.arg1, (byte) 2);
                    }
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                    return;
                }
                if (i == 4096) {
                    if (SiyuCan.this.mAirSupplierID != 1 && SiyuCan.this.mAirSupplierID != 12 && SiyuCan.this.mAirSupplierID != 14 && SiyuCan.this.mAirSupplierID != 18) {
                        SiyuCan.this.refreshCamryAirInfor((byte[]) msg.obj);
                        SiyuCan.this.OnRefreshCanAirInfo();
                        return;
                    } else {
                        SiyuCan.this.OnRefreshCanAirInfo();
                        return;
                    }
                }
                if (i != 4099) {
                    switch (i) {
                        case 4146:
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                            SiyuCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            SiyuCan.this.mHandler.removeMessages(4146);
                            break;
                        case SiyuCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            if (SiyuCan.this.mCarType == 56 || SiyuCan.this.mCarType == 86 || SiyuCan.this.mCarType == 87 || SiyuCan.this.mCarType == 323 || SiyuCan.this.mCarType == 325 || SiyuCan.this.mCarType == 326 || SiyuCan.this.mCarType == 337) {
                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                    try {
                                        if (!BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                            SiyuCan.this.sendSiyuRTCTimerToCan();
                                        }
                                    } catch (RemoteException e) {
                                        e.printStackTrace();
                                    }
                                }
                            } else {
                                SiyuCan.this.sendSysRTCTimerToCan();
                            }
                            try {
                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                    if (!BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                        SiyuCan.this.mSendBackCarAngle = true;
                                        SiyuCan.this.sendQToCan((byte) 22, (byte) 0);
                                        SiyuCan.this.sendQToCan((byte) 113, (byte) 0);
                                    } else {
                                        SiyuCan.this.sendQToCan((byte) 41, (byte) 0);
                                        if (SiyuCan.this.mCustomerType == 1 && SiyuCan.this.mSendBackCarAngle) {
                                            SiyuCan siyuCan = SiyuCan.this;
                                            siyuCan.mBackCarAngle = siyuCan.mProvider.getRecordInteger("SYS_BACKCAR_ANGLE", SiyuCan.this.mBackCarAngle);
                                            byte[] bArr = {-58, 2, 64, 1};
                                            Log.i(SiyuCan.TAG, "handleMessage: " + SiyuCan.this.mBackCarAngle);
                                            bArr[3] = (byte) SiyuCan.this.mBackCarAngle;
                                            SiyuCan.this.SendCmdLstToCanbus(bArr);
                                            SiyuCan.this.mSendBackCarAngle = false;
                                        }
                                    }
                                }
                            } catch (RemoteException e2) {
                                e2.printStackTrace();
                            }
                            SiyuCan.this.mHandler.removeMessages(SiyuCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                            SiyuCan.this.mHandler.sendEmptyMessageDelayed(SiyuCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                            if (SiyuCan.this.bFirstPowerOn) {
                                SiyuCan.this.bFirstPowerOn = false;
                                SiyuCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                SiyuCan.this.sendQToCan((byte) 33, (byte) 0);
                                SiyuCan.this.sendQToCan((byte) 36, (byte) 0);
                                SiyuCan.this.sendQToCan((byte) 85, (byte) 0);
                                SiyuCan.this.sendQToCan((byte) 48, (byte) 0);
                                SiyuCan.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                                SiyuCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                                if (SiyuCan.this.mProvider != null) {
                                    if ((SiyuCan.this.mAirSupplierID == 1 || SiyuCan.this.mAirSupplierID == 12) && SiyuCan.this.mLogoType == 337) {
                                        SiyuCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 9, (byte) SiyuCan.this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20)});
                                    }
                                }
                            }
                            break;
                        case SiyuCan.WHAT_SEND_CAN_BT_STATUS_EVT /* 4148 */:
                            SiyuCan.this.SendPhoneInfo();
                            SiyuCan.this.mHandler.removeMessages(SiyuCan.WHAT_SEND_CAN_BT_STATUS_EVT);
                            SiyuCan.this.mHandler.sendEmptyMessageDelayed(SiyuCan.WHAT_SEND_CAN_BT_STATUS_EVT, 2000L);
                            break;
                        case SiyuCan.WHAT_SEND_CAN_MAIL_VOL_EVT /* 4149 */:
                            SiyuCan.this.SendPhoneInfo();
                            SiyuCan.this.mHandler.removeMessages(SiyuCan.WHAT_SEND_CAN_MAIL_VOL_EVT);
                            SiyuCan.this.mHandler.sendEmptyMessageDelayed(SiyuCan.WHAT_SEND_CAN_MAIL_VOL_EVT, 2000L);
                            break;
                        case SiyuCan.WHAT_SEND_CAN_CAR_TYPE_EVT /* 4150 */:
                            if (SiyuCan.this.mCarType == 55) {
                                SiyuCan.this.SendCmdLstToCanbus(new byte[]{-30, 1, 82});
                                SiyuCan.this.mHandler.removeMessages(SiyuCan.WHAT_SEND_CAN_CAR_TYPE_EVT);
                                SiyuCan.this.mHandler.sendEmptyMessageDelayed(SiyuCan.WHAT_SEND_CAN_CAR_TYPE_EVT, 3000L);
                            } else {
                                SiyuCan.this.SendCmdLstToCanbus(new byte[]{-30, 1, 83});
                                SiyuCan.this.mHandler.removeMessages(SiyuCan.WHAT_SEND_CAN_CAR_TYPE_EVT);
                                SiyuCan.this.mHandler.sendEmptyMessageDelayed(SiyuCan.WHAT_SEND_CAN_CAR_TYPE_EVT, 3000L);
                            }
                            break;
                    }
                    return;
                }
                SiyuCan.this.showCarAirWnd();
            }
        };
        this.iCarSpeedWarnVal = this.mProvider.getRecordInteger(SysProviderOpt.SYS_CAR_SPEED_WARN_KEY, this.iCarSpeedWarnVal);
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 20;
        iArr[2] = 60;
        iArr[3] = 100;
        iArr[4] = 150;
        this.mConfiguration = new Configuration(getResources().getConfiguration());
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_BT_STATUS_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_CAR_TYPE_EVT, 3000L);
        initSoundPool();
        Log.i(TAG, "***SiyuCan****");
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
        if (this.mCarType == 55) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_siyu_low);
        } else if (this.mCarType == 56) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_siyu_hi);
        } else if (this.mCarType == 337) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_guandao_with_seathot);
        } else if (this.mCustomerType != 53 || (this.mCarType != 87 && this.mCarType != 86)) {
            if (this.mAirSupplierID == 12) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_siyu_hi_2016_xp);
            } else if (this.mAirSupplierID == 14) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_siyu2016_hi_rzc);
            } else if (this.mCarType == 87 || this.mCarType == 323) {
                if (this.mCarYear == 1) {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_air_siyu_hi_taiguo);
                } else if (this.mLogoType == 324) {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_air_siyu2017_low);
                } else if (this.mCarType == 323) {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_air_siyu2016_mid_seathot_ocar);
                } else {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_air_siyu2016_hi_seathot);
                }
            } else if (this.mCarYear == 1) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_siyu_low_taiguo);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_siyu_hi_2016);
            }
        }
        initView();
    }

    private void initView() {
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnRearAir, R.id.BtnAirStrength, R.id.btnExitRearAir, R.id.btnAirRest, R.id.btnRearLock, R.id.btnAQS, R.id.btnRearRearLock, R.id.btnRearPower, R.id.btnRearAuto, R.id.btnRearLeftSeatHot, R.id.btnRearFWndDefrost, R.id.btnRearFanMid, R.id.btnRearFanDown, R.id.btnRearManIcon, R.id.btnRearRightSeatHot, R.id.btnRearDual, R.id.btnNanoe, R.id.btnManIconSub};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 34; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                if (this.mAirSupplierID != 1 && this.mAirSupplierID != 18) {
                    if (this.mAirSupplierID == 20) {
                        viewFindViewById.setOnClickListener(this.mDaoJunClickEvt);
                    } else {
                        viewFindViewById.setOnClickListener(this.mVWClickEvt);
                    }
                } else {
                    viewFindViewById.setOnClickListener(this.mBnrRichanEvt);
                }
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                if (this.mAirSupplierID != 1 && this.mAirSupplierID != 18) {
                    if (this.mAirSupplierID == 20) {
                        viewFindViewById2.setOnClickListener(this.mDaoJunClickEvt);
                    } else {
                        viewFindViewById2.setOnClickListener(this.mVWClickEvt);
                    }
                } else {
                    viewFindViewById2.setOnClickListener(this.mBnrRichanEvt);
                }
            }
        }
        if (mApp.getmCustomerType() == 53 && this.mProvider != null) {
            View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwLeftSeatHot);
            View viewFindViewById4 = this.mCarAirView.findViewById(R.id.vwLeftSeatCold);
            View viewFindViewById5 = this.mCarAirView.findViewById(R.id.vwRightSeatHot);
            View viewFindViewById6 = this.mCarAirView.findViewById(R.id.vwRightSeatCold);
            boolean recordBoolean = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_HOT_KEY, false);
            boolean recordBoolean2 = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_COLD_KEY, false);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(recordBoolean ? 0 : 8);
            }
            if (viewFindViewById5 != null) {
                viewFindViewById5.setVisibility(recordBoolean ? 0 : 8);
            }
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(recordBoolean2 ? 0 : 8);
            }
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(recordBoolean2 ? 0 : 8);
            }
        }
        View viewFindViewById7 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById7 != null) {
            viewFindViewById7.setVisibility(0);
            viewFindViewById7.setOnTouchListener(this);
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
            bArr[2] = 8;
            bArr[3] = 19;
        } else {
            bArr[2] = 7;
            bArr[3] = 48;
        }
        SendCmdLstToCanbus(bArr);
        SendMediaInfo(iMode);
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
                if (radioBand == 2) {
                    radioBand = 1;
                }
                bArr[2] = (byte) (radioBand + 1);
                bArr[3] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[4] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[5] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            } else {
                if (radioBand == 3) {
                    bArr[2] = 16;
                } else {
                    bArr[2] = 16;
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

    public void SendMediaInfo(int iMode) {
        if (iMode == 40 || iMode == 10 || iMode == 11) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
        } else if (iMode == 6) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
        } else if (iMode == 7) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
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

    public void SendPhoneInfo() {
        RemoteException e;
        int i;
        if (this.mCarType == 86 || this.mCarType == 87 || this.mCarType == 323 || this.mCarType == 337 || this.mCarType == 325 || this.mCarType == 326) {
            byte[] bArr = {-59, 7, 0, 0, 0, 0, 0, 0, 0};
            int i2 = 0;
            if (mApp != null && mApp.getEvtService() != null) {
                try {
                    i = mApp.getEvtService().GetBTStatus() == 4 ? 1 : 0;
                    try {
                        if (mApp.getEvtService().GetBTStatus() == 5 || mApp.getEvtService().GetBTStatus() == 6) {
                            i2 = 1;
                        } else if (mApp.getEvtService().GetBTStatus() == 3) {
                            i2 = 2;
                        }
                    } catch (RemoteException e2) {
                        e = e2;
                        e.printStackTrace();
                        i2 = i;
                    }
                } catch (RemoteException e3) {
                    e = e3;
                    i = 0;
                }
            }
            bArr[2] = (byte) i2;
            SendCmdLstToCanbus(bArr);
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        intentFilter.addAction(EventUtils.MCU_MSG_MUTE_STATE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.MCU_CAR_AIR_INFO);
        intentFilter.addAction(EventUtils.MCU_CAR_CANBUS_AIR_INFO);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(EventUtils.CAN_CAR_CONSOLE_EVT);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    void sendVWAirKey(int key) {
        Log.i(TAG, "send AirKey key: " + key);
        if (Build.VERSION.SDK_INT >= 25) {
            if (this.mAirSupplierID == 6) {
                sendNewSylphyAirKey(key);
                return;
            } else {
                sendCamryAirKey(key);
                return;
            }
        }
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.VW_KEY_DATA, key);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendNewSylphyAirKey(int key) {
        byte[] bArr = new byte[10];
        bArr[0] = 48;
        bArr[1] = 46;
        bArr[2] = 51;
        bArr[3] = 5;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[6] = 0;
        bArr[7] = 1;
        bArr[8] = -86;
        byte b = 0;
        for (int i = 0; i < 7; i++) {
            b = (byte) (b + bArr[i + 2]);
        }
        bArr[9] = (byte) (b ^ 255);
        mVWAirkeyState = !mVWAirkeyState;
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
            SystemClock.sleep(50L);
            mApp.getEvtService().sendCanbusData(bArr);
            SystemClock.sleep(50L);
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendCamryAirKey(int key) {
        byte[] bArr = new byte[9];
        bArr[0] = 48;
        bArr[1] = 46;
        bArr[2] = 51;
        bArr[3] = 4;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[6] = 0;
        bArr[7] = 0;
        byte b = 0;
        for (int i = 0; i < 6; i++) {
            b = (byte) (b + bArr[i + 2]);
        }
        bArr[8] = (byte) (b ^ 255);
        mVWAirkeyState = !mVWAirkeyState;
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            byte[] byteArrayExtra;
            String action = intent.getAction();
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                SiyuCan.this.SendRadioInfo(1);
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
                        BaseCan.mApp.getEvtService().getValidTotTrack();
                        int secFromPosition = SiyuCan.this.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        int minFromPosition = SiyuCan.this.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        int validCurFolder = BaseCan.mApp.getEvtService().getValidCurFolder();
                        int validCurTime = (int) (((BaseCan.mApp.getEvtService().getValidCurTime() * 1.0f) * 100.0f) / (BaseCan.mApp.getEvtService().getValidTotTime() * 1.0f));
                        SiyuCan.this.SendCmdLstToCanbus(new byte[]{-64, 2, 8, 19});
                        byte[] bArr = {-61, 6, 0, 0, 0, 0, 0, 0};
                        bArr[2] = (byte) validCurFolder;
                        bArr[3] = (byte) validCurTime;
                        bArr[4] = (byte) (validCurTrack & 255);
                        bArr[5] = (byte) ((validCurTrack >> 8) & 255);
                        bArr[6] = (byte) minFromPosition;
                        bArr[7] = (byte) secFromPosition;
                        SiyuCan.this.SendCmdLstToCanbus(bArr);
                        return;
                    }
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                Log.i(SiyuCan.TAG, "MCU_MSG_MAIL_VOL MCU_MSG_MAIL_VOL");
                if (SiyuCan.this.mCarType != 337) {
                    SiyuCan.this.SendVolInfo();
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode2 = BaseCan.mApp.getEvtService().getValidMode();
                    Log.i(SiyuCan.TAG, "****iValidMode**** == " + validMode2);
                    SiyuCan.this.SendModeInfo(validMode2);
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                    SiyuCan.this.SendMediaInfo(validMode2);
                    return;
                } catch (RemoteException e3) {
                    e3.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_INFO)) {
                if (Build.VERSION.SDK_INT < 25 && SiyuCan.this.mIsCarAirShow && (byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA)) != null) {
                    SiyuCan.this.mHandler.sendMessage(SiyuCan.this.mHandler.obtainMessage(4096, byteArrayExtra));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra2 != null) {
                    SiyuCan.this.mHandler.sendMessage(SiyuCan.this.mHandler.obtainMessage(4096, byteArrayExtra2));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                SiyuCan.this.mBaseHandler.removeMessages(4097);
                SiyuCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(SiyuCan.TAG, "onReceive WHAT_SHOW_WND");
                SiyuCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT)) {
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                SiyuCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                SiyuCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                SiyuCan.this.mHandler.sendEmptyMessage(4102);
                return;
            }
            if (action.equals(EventUtils.CAN_CAR_CONSOLE_EVT)) {
                Log.i(SiyuCan.TAG, EventUtils.CAN_CAR_CONSOLE_EVT);
                SiyuCan.this.mHandler.removeMessages(SiyuCan.WHAT_CAN_CAR_CONSOLE_EVT);
                SiyuCan.this.mHandler.sendEmptyMessage(SiyuCan.WHAT_CAN_CAR_CONSOLE_EVT);
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                SiyuCan.this.mX = intent.getIntExtra("xx", 0);
                SiyuCan.this.mY = intent.getIntExtra("yy", 0);
                SiyuCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                SiyuCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                SiyuCan.this.downUpState = intent.getIntExtra("State", 0);
                Log.i(SiyuCan.TAG, "mX = " + SiyuCan.this.mX + ", mY = " + SiyuCan.this.mY);
                if ((SiyuCan.this.mAirSupplierID == 1 || SiyuCan.this.mAirSupplierID == 18) && SiyuCan.this.mCustomerType == 13) {
                    SiyuCan siyuCan = SiyuCan.this;
                    siyuCan.mXpos = (int) (((((double) siyuCan.mX) * 1.0d) / ((double) SiyuCan.this.mScreenWidth)) * 255.0d);
                    SiyuCan siyuCan2 = SiyuCan.this;
                    siyuCan2.mYpos = (int) (((((double) siyuCan2.mY) * 1.0d) / ((double) SiyuCan.this.mScreenHeight)) * 255.0d);
                    SiyuCan siyuCan3 = SiyuCan.this;
                    siyuCan3.sendTouchPosTangDu(siyuCan3.mXpos, SiyuCan.this.mYpos, SiyuCan.this.downUpState);
                }
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Bentian.SiyuCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    SiyuCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Bentian.SiyuCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                SiyuCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            SiyuCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(SiyuCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -47) {
                                OnHandleCanTurnLightCmd_siyu2016(bydata);
                                return;
                            }
                            if (b == 22) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 112) {
                                OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b != 113) {
                                switch (b) {
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        if (SiyuCan.this.mCarType == 86 || SiyuCan.this.mCarType == 87 || SiyuCan.this.mCarType == 323 || SiyuCan.this.mCarType == 337 || SiyuCan.this.mCarType == 325 || SiyuCan.this.mCarType == 326) {
                                            OnHandleCanAirCmd(bydata);
                                        } else if (SiyuCan.this.mAirSupplierID == 20 && (SiyuCan.this.mCarType == 55 || SiyuCan.this.mCarType == 56)) {
                                            OnHandleCanAirCmdDaoJun(bydata);
                                        } else {
                                            OnHandleCanMediaCmd(bydata);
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
                                    default:
                                        switch (b) {
                                            case 48:
                                                OnHandleCanVersionCmd(bydata);
                                                break;
                                            case 49:
                                                OnHandleCanGuanDaoGongFang(bydata);
                                                break;
                                            case 50:
                                                OnHandleCanCarSetStatusCmd(bydata);
                                                break;
                                            case 51:
                                                Log.i(SiyuCan.TAG, "CAN_FUEL_AND_MILEAGE_CMD: " + EventUtils.bytesToHexString(bydata));
                                                if (bydata[3] == 1) {
                                                    OnHandleCanFuelAndMileageCmd1(bydata);
                                                } else if (bydata[3] == 2) {
                                                    OnHandleCanFuelAndMileageCmd2(bydata);
                                                }
                                                SiyuCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanEngineSpeedCmd(bydata);
                        }

                        public void OnHandleCanGuanDaoGongFang(byte[] bydata) {
                            Intent intent = new Intent();
                            intent.setAction(EventUtils.CAR_AMPLIFIER_EVT);
                            intent.putExtra(EventUtils.CAR_AMPLIFIER_EVT_TRA, bydata);
                            SiyuCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(SiyuCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCan.receive_can_key_time = 0;
                                if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCan.iCanCar_button <= 255) {
                                        if (BaseCan.iCanCar_button == 1 || BaseCan.iCanCar_button == 129) {
                                            BaseCan.g_byKeyVal = 18;
                                        } else if (BaseCan.iCanCar_button == 2 || BaseCan.iCanCar_button == 130) {
                                            BaseCan.g_byKeyVal = 19;
                                        } else if (BaseCan.iCanCar_button == 3) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 4) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 8) {
                                            if (!SiyuCan.this.isLunarSetting()) {
                                                BaseCan.g_byKeyVal = 17;
                                            } else {
                                                BaseCan.g_byKeyVal = 116;
                                            }
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            try {
                                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                    if (BaseCan.mApp.getEvtService().GetBTStatus() >= 4 || BaseCan.mApp.getCarPlayPhoneCallStatus()) {
                                                        BaseCan.g_byKeyVal = 22;
                                                    } else {
                                                        BaseCan.g_byKeyVal = 85;
                                                    }
                                                }
                                            } catch (RemoteException e) {
                                                e.printStackTrace();
                                            }
                                        } else if (BaseCan.iCanCar_button == 19) {
                                            if (SiyuCan.this.mCustomerType == 1 && (SiyuCan.this.mCarType == 87 || SiyuCan.this.mCarType == 86 || SiyuCan.this.mCarType == 323)) {
                                                BaseCan.g_byKeyVal = 25;
                                            } else {
                                                BaseCan.g_byKeyVal = 3;
                                            }
                                        } else if (BaseCan.iCanCar_button == 20) {
                                            if (SiyuCan.this.mCustomerType == 1 && (SiyuCan.this.mCarType == 87 || SiyuCan.this.mCarType == 86 || SiyuCan.this.mCarType == 323)) {
                                                BaseCan.g_byKeyVal = 16;
                                            } else {
                                                BaseCan.g_byKeyVal = 2;
                                            }
                                        } else if (BaseCan.iCanCar_button == 22) {
                                            BaseCan.g_byKeyVal = 6;
                                        } else if (BaseCan.iCanCar_button == 23) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 24) {
                                            BaseCan.g_byKeyVal = 6;
                                        } else if (BaseCan.iCanCar_button == 25) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 48 || BaseCan.iCanCar_button == 134) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 49) {
                                            BaseCan.g_byKeyVal = 1;
                                        } else if (BaseCan.iCanCar_button == 50) {
                                            BaseCan.g_byKeyVal = 85;
                                        } else if (BaseCan.iCanCar_button == 51) {
                                            BaseCan.g_byKeyVal = EventUtils.CARTYPE_FORD_RANGER_LO;
                                        } else if (BaseCan.iCanCar_button == 52) {
                                            BaseCan.g_byKeyVal = EventUtils.CARTYPE_FORD_RANGER_HI;
                                        } else if (BaseCan.iCanCar_button == 53) {
                                            BaseCan.g_byKeyVal = 242;
                                        } else if (BaseCan.iCanCar_button == 54) {
                                            BaseCan.g_byKeyVal = 105;
                                        } else if (BaseCan.iCanCar_button == 55) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 56) {
                                            BaseCan.g_byKeyVal = 37;
                                        } else if (BaseCan.iCanCar_button == 57) {
                                            BaseCan.g_byKeyVal = 38;
                                        } else if (BaseCan.iCanCar_button == 58) {
                                            BaseCan.g_byKeyVal = 39;
                                        } else if (BaseCan.iCanCar_button == 59) {
                                            BaseCan.g_byKeyVal = 40;
                                        } else if (BaseCan.iCanCar_button == 60) {
                                            BaseCan.g_byKeyVal = 41;
                                        } else if (BaseCan.iCanCar_button == 61) {
                                            BaseCan.g_byKeyVal = 42;
                                        } else if (BaseCan.iCanCar_button == 62 || BaseCan.iCanCar_button == 63) {
                                            BaseCan.g_byKeyVal = 20;
                                        }
                                        BaseCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCan.receive_can_key_time++;
                                if (BaseCan.iCanCar_button == 1 || BaseCan.iCanCar_button == 129) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 18;
                                } else if (BaseCan.iCanCar_button == 2 || BaseCan.iCanCar_button == 130) {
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
                            Log.i(SiyuCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                SiyuCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmdDaoJun(byte[] bydata) {
                            Log.i(SiyuCan.TAG, "******OnHandleCanAirCmdDaoJun*****: " + EventUtils.bytesToHexString(bydata));
                            boolean z = true;
                            boolean z2 = false;
                            if ((bydata[3] & 128) > 0) {
                                SiyuCan.this.mCarAirState.bAirOn = true;
                            } else {
                                SiyuCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                SiyuCan.this.mCarAirState.bAcOn = true;
                            } else {
                                SiyuCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                SiyuCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                SiyuCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                SiyuCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                SiyuCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                SiyuCan.this.mCarAirState.bDualOn = true;
                            } else {
                                SiyuCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                SiyuCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                SiyuCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                SiyuCan.this.mCarAirState.bRearOn = true;
                            } else {
                                SiyuCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                SiyuCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                SiyuCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                SiyuCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                SiyuCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                SiyuCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                SiyuCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                SiyuCan.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                SiyuCan.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            SiyuCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if ((bydata[7] & 4) > 0) {
                                SiyuCan.this.mCarAirState.bAcMax = true;
                            } else {
                                SiyuCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[7] & 1) > 0) {
                                SiyuCan.this.mCarAirState.bAcAuto = true;
                            } else {
                                SiyuCan.this.mCarAirState.bAcAuto = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                SiyuCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                SiyuCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            SiyuCan.this.mCarAirState.m_byTempUnit = bydata[7] & 64;
                            SiyuCan.this.OnHandleCanAirDaoJunTemp(bydata[5] & 255, bydata[6] & 255);
                            ArrayCopyUtil.arraycopy(bydata, 0, SiyuCan.mAirDataold, 0, 8);
                            if (Arrays.equals(SiyuCan.mAirData, SiyuCan.mAirDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(SiyuCan.mAirDataold, 0, SiyuCan.mAirData, 0, 8);
                            }
                            if (BaseCan.bFirstRecAir) {
                                BaseCan.bFirstRecAir = false;
                                SiyuCan.this.mHandler.sendEmptyMessage(4096);
                            } else {
                                z2 = z;
                            }
                            if (z2) {
                                if (BaseCan.mApp.getVerticalToHorizontal() || BaseCan.mApp.getmCustomerType() == 53) {
                                    SiyuCan.this.mHandler.sendEmptyMessage(4099);
                                }
                                SiyuCan.this.mHandler.sendEmptyMessage(4096);
                            }
                            if (z2 || !BaseCan.bFirstRecAir) {
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, SiyuCan.this.mCarAirState);
                                SiyuCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:86:0x0292  */
                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(SiyuCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            boolean z = true;
                            boolean z2 = false;
                            if ((bydata[3] & 128) > 0) {
                                SiyuCan.this.mCarAirState.bAirOn = true;
                            } else {
                                SiyuCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                SiyuCan.this.mCarAirState.bAcOn = true;
                            } else {
                                SiyuCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                SiyuCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                SiyuCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                SiyuCan.this.mCarAirState.bDualOn = false;
                            } else {
                                SiyuCan.this.mCarAirState.bDualOn = true;
                            }
                            if ((bydata[3] & 8) > 0) {
                                SiyuCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                SiyuCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if (SiyuCan.this.mAirSupplierID == 12) {
                                if ((bydata[3] & 4) > 0) {
                                    SiyuCan.this.mCarAirState.bDualOn = true;
                                } else {
                                    SiyuCan.this.mCarAirState.bDualOn = false;
                                }
                            }
                            if ((bydata[3] & 2) > 0) {
                                SiyuCan.this.mCarAirState.bRearOn = true;
                            } else {
                                SiyuCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                SiyuCan.this.mCarAirState.bRearLock = true;
                            } else {
                                SiyuCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                SiyuCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                SiyuCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                SiyuCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                SiyuCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                SiyuCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                SiyuCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                SiyuCan.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                SiyuCan.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            SiyuCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if ((bydata[7] & 4) > 0) {
                                SiyuCan.this.mCarAirState.bAcMax = true;
                            } else {
                                SiyuCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[7] & 128) > 0) {
                                SiyuCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                SiyuCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            byte b = bydata[7];
                            if (SiyuCan.this.mCarType == 337) {
                                if ((bydata[8] & 4) > 0) {
                                    SiyuCan.this.bFunDirectHeatSu = true;
                                } else {
                                    SiyuCan.this.bFunDirectHeatSu = false;
                                }
                                if ((bydata[8] & 2) > 0) {
                                    SiyuCan.this.bFunDirectLevelSu = true;
                                } else {
                                    SiyuCan.this.bFunDirectLevelSu = false;
                                }
                                if ((bydata[8] & 1) > 0) {
                                    SiyuCan.this.bFunDirectFootSu = true;
                                } else {
                                    SiyuCan.this.bFunDirectFootSu = false;
                                }
                                SiyuCan.this.mCarAirState.byLeftColdLevel = (bydata[12] & 192) >> 6;
                                SiyuCan.this.mCarAirState.bLeftSeatHotLevel = (bydata[12] & 48) >> 4;
                                SiyuCan.this.mCarAirState.byRightColdLevel = (bydata[12] & 12) >> 2;
                                SiyuCan.this.mCarAirState.bRightSeatHotLevel = bydata[12] & 3;
                            }
                            if (bydata.length > 13) {
                                SiyuCan.this.mCarAirState.byLeftColdLevel = (bydata[12] & 192) >> 6;
                                SiyuCan.this.mCarAirState.bLeftSeatHotLevel = (bydata[12] & 48) >> 4;
                                SiyuCan.this.mCarAirState.byRightColdLevel = (bydata[12] & 12) >> 2;
                                SiyuCan.this.mCarAirState.bRightSeatHotLevel = 3 & bydata[12];
                            }
                            SiyuCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            SiyuCan.this.OnHandleCanAirNavBarCmd(bydata[5] & 255, bydata[6] & 255);
                            if (SiyuCan.this.mAirSupplierID == 14) {
                                ArrayCopyUtil.arraycopy(bydata, 0, SiyuCan.mAirDataold, 0, 13);
                                if (Arrays.equals(SiyuCan.mAirData, SiyuCan.mAirDataold)) {
                                    z = false;
                                } else {
                                    ArrayCopyUtil.arraycopy(SiyuCan.mAirDataold, 0, SiyuCan.mAirData, 0, 13);
                                }
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 0, SiyuCan.mAirDataold, 0, 8);
                                if (Arrays.equals(SiyuCan.mAirData, SiyuCan.mAirDataold)) {
                                    z = false;
                                } else {
                                    ArrayCopyUtil.arraycopy(SiyuCan.mAirDataold, 0, SiyuCan.mAirData, 0, 8);
                                }
                            }
                            if (BaseCan.bFirstRecAir) {
                                BaseCan.bFirstRecAir = false;
                                SiyuCan.this.mHandler.sendEmptyMessage(4096);
                            } else {
                                z2 = z;
                            }
                            if (z2) {
                                if (BaseCan.mApp.getVerticalToHorizontal() || BaseCan.mApp.getmCustomerType() == 53) {
                                    SiyuCan.this.mHandler.sendEmptyMessage(4099);
                                }
                                SiyuCan.this.mHandler.sendEmptyMessage(4096);
                            }
                            if (z2 || !BaseCan.bFirstRecAir) {
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, SiyuCan.this.mCarAirState);
                                SiyuCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 252);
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
                            if (SiyuCan.this.bYouTai) {
                                if ((bydata[3] & 32) > 0) {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 5);
                                } else {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5);
                                }
                                if ((bydata[3] & 16) > 0) {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 4);
                                } else {
                                    BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4);
                                }
                            } else {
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
                            }
                            Log.i(SiyuCan.TAG, "mbyDoorData: " + ((int) BaseCan.mbyDoorData));
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                SiyuCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(SiyuCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 32767;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCan.BIT_ON((SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / EventUtils.CARTYPE_OULANDE_NEW_HI, 7);
                                Log.i(SiyuCan.TAG, "==== iTrackTmp ==right=  " + iBIT_ON);
                            } else {
                                iBIT_ON = i / EventUtils.CARTYPE_OULANDE_NEW_HI;
                                Log.i(SiyuCan.TAG, "==== iTrackTmp left===  " + iBIT_ON);
                            }
                            try {
                                if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null || !BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    return;
                                }
                                BaseCan.sendBroadcastCanDataExtra(SiyuCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCan.m_stBackRadarInfo[0] = (byte) SiyuCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCan.m_stBackRadarInfo[1] = (byte) SiyuCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCan.m_stBackRadarInfo[2] = (byte) SiyuCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCan.m_stBackRadarInfo[3] = (byte) SiyuCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(SiyuCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCan.m_stHeadRadarInfo[0] = (byte) SiyuCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCan.m_stHeadRadarInfo[1] = (byte) SiyuCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCan.m_stHeadRadarInfo[2] = (byte) SiyuCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCan.m_stHeadRadarInfo[3] = (byte) SiyuCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(SiyuCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            Log.i(SiyuCan.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            if (SiyuCan.this.mCarType == 86 || SiyuCan.this.mCarType == 87 || SiyuCan.this.mCarType == 323 || SiyuCan.this.mCarType == 56 || SiyuCan.this.mCarType == 337 || SiyuCan.this.mCarType == 326) {
                                return;
                            }
                            if ((bydata[4] & 128) > 0) {
                                SiyuCan.this.bRightSighOn = true;
                            } else {
                                SiyuCan.this.bRightSighOn = false;
                            }
                            int i = SiyuCan.this.bRightSighOn ? 128 : 0;
                            if (SiyuCan.this.iTmpbk70 != i) {
                                SiyuCan.this.iTmpbk70 = i;
                                Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                                SiyuCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanTurnLightCmd_siyu2016(byte[] bydata) {
                            Log.i(SiyuCan.TAG, "OnHandleCanTurnLightCmd_siyu2016: " + EventUtils.bytesToHexString(bydata));
                            if (SiyuCan.this.mCarType == 325) {
                                return;
                            }
                            int i = 0;
                            if (SiyuCan.this.mCarType != 326) {
                                if (SiyuCan.this.iTmpbk != bydata[4]) {
                                    SiyuCan.this.iTmpbk = bydata[4];
                                    if (SiyuCan.this.bYouTai) {
                                        if ((bydata[4] & 64) > 0) {
                                            Log.i(SiyuCan.TAG, "bYouTaiCar TurnLight Right On: ");
                                            i = 128;
                                        } else {
                                            Log.i(SiyuCan.TAG, "bYouTaiCar TurnLight Right Off: ");
                                        }
                                    } else if ((bydata[4] & 128) > 0) {
                                        Log.i(SiyuCan.TAG, "TurnLight Right On: ");
                                        i = 128;
                                    } else {
                                        Log.i(SiyuCan.TAG, "TurnLight Right Off: ");
                                    }
                                    if ((bydata[4] & 64) > 0) {
                                        SiyuCan.this.bRightSighOn = !SiyuCan.this.bRightSighOn;
                                    } else if (SiyuCan.this.bRightSighOn) {
                                        return;
                                    }
                                    Log.i(SiyuCan.TAG, "bRightSighOn = " + SiyuCan.this.bRightSighOn);
                                    if (SiyuCan.this.bRightSighOn) {
                                        i = 128;
                                    }
                                    int i2 = (bydata[4] & 8) <= 0 ? i : 128;
                                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i2);
                                    SiyuCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                    return;
                                }
                                return;
                            }
                            if ((bydata[4] & 128) > 0 || (bydata[4] & 64) > 0) {
                                if (SiyuCan.this.mTmp != 128) {
                                    SiyuCan.this.mTmp = 128;
                                    Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, SiyuCan.this.mTmp);
                                    SiyuCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                    return;
                                }
                                return;
                            }
                            if ((bydata[4] & 128) == 0 && (bydata[4] & 64) == 0) {
                                SiyuCan.this.mTmp = 0;
                                Intent intent3 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent3.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, SiyuCan.this.mTmp);
                                SiyuCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            SiyuCan.this.iCarSpeed = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            if ((SiyuCan.this.mCarType == 325 || SiyuCan.this.mCarType == 326) && SiyuCan.this.iCarSpeed > 70) {
                                SiyuCan.this.iCarSpeed += 6;
                            }
                            byte[] bArr = {(byte) SiyuCan.this.iCarSpeed, SiyuCan.this.byEngineSpeedH, SiyuCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            SiyuCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            byte b = bydata[4];
                            byte b2 = bydata[3];
                            SiyuCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            SiyuCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) SiyuCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            SiyuCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(SiyuCan.TAG, "strCanVer: " + str);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanMediaCmd(byte[] bydata) {
                            SiyuCan.m_stBasicInfo.m_byCanDeviceStatus = bydata[3] & 15;
                            SiyuCan.m_stBasicInfo.m_byCanDeviceStyte = (bydata[3] >> 4) & 3;
                            SiyuCan.m_stBasicInfo.m_bySiYuMin = bydata[5] & 255;
                            SiyuCan.m_stBasicInfo.m_bySiYuSec = bydata[6] & 255;
                            SiyuCan.m_stBasicInfo.m_iSiYuCurTrack = ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (bydata[8] & 255);
                            SiyuCan.m_stBasicInfo.m_iSiYuTotTrack = ((bydata[9] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (bydata[10] & 255);
                            SiyuCan.m_stBasicInfo.m_bySiYuFolder = bydata[11] & 255;
                            SiyuCan.m_stBasicInfo.m_bySiYuPlayPercent = bydata[12] & 255;
                            if (SiyuCan.m_stBasicInfo.m_byCanDeviceStyte == 1) {
                                SiyuCan.this.SendMediaInfo(5);
                            } else if (SiyuCan.m_stBasicInfo.m_byCanDeviceStyte == 2) {
                                SiyuCan.this.SendMediaInfo(3);
                            }
                            try {
                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && BaseCan.mApp.getEvtService().getValidMode() == 17) {
                                    SiyuCan.this.SendCmdLstToCanbus(new byte[]{-64, 2, 8, 19});
                                    byte[] bArr = {-61, 6, 0, 0, 0, 0, 0, 0};
                                    bArr[2] = (byte) SiyuCan.m_stBasicInfo.m_bySiYuFolder;
                                    bArr[3] = (byte) SiyuCan.m_stBasicInfo.m_bySiYuPlayPercent;
                                    bArr[4] = (byte) (SiyuCan.m_stBasicInfo.m_iSiYuCurTrack & 255);
                                    bArr[5] = (byte) ((SiyuCan.m_stBasicInfo.m_iSiYuCurTrack >> 8) & 255);
                                    bArr[6] = (byte) SiyuCan.m_stBasicInfo.m_bySiYuMin;
                                    bArr[7] = (byte) SiyuCan.m_stBasicInfo.m_bySiYuSec;
                                    SiyuCan.this.SendCmdLstToCanbus(bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            SiyuCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCarSetStatusCmd(byte[] lpCmdData) {
                            Log.i(SiyuCan.TAG, "OnHandleCanCarSetStatusCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            SiyuCan.m_stCarSetStatus.byTripBResetTiming = (lpCmdData[3] & 192) >> 6;
                            SiyuCan.m_stCarSetStatus.byTripAResetTiming = (lpCmdData[3] & 48) >> 4;
                            SiyuCan.m_stCarSetStatus.byAjustOutSideTemp = lpCmdData[3] & 15;
                            if ((lpCmdData[4] & 128) > 0) {
                                SiyuCan.m_stCarSetStatus.byFuelbacklight = 1;
                            } else {
                                SiyuCan.m_stCarSetStatus.byFuelbacklight = 0;
                            }
                            SiyuCan.m_stCarSetStatus.byAutolightSensitivity = (lpCmdData[4] & 112) >> 4;
                            SiyuCan.m_stCarSetStatus.byHeadLightautoofftime = (lpCmdData[4] & 12) >> 2;
                            SiyuCan.m_stCarSetStatus.byInteriorLightDimmingTime = lpCmdData[4] & 3;
                            if ((lpCmdData[5] & 128) > 0) {
                                SiyuCan.m_stCarSetStatus.byKeylesslockanswerback = 1;
                            } else {
                                SiyuCan.m_stCarSetStatus.byKeylesslockanswerback = 0;
                            }
                            if ((lpCmdData[5] & 64) > 0) {
                                SiyuCan.m_stCarSetStatus.byKeyandremoteunlockmode = 1;
                            } else {
                                SiyuCan.m_stCarSetStatus.byKeyandremoteunlockmode = 0;
                            }
                            SiyuCan.m_stCarSetStatus.bySecurityrelocktimer = (lpCmdData[5] & 48) >> 4;
                            SiyuCan.m_stCarSetStatus.byAutoDoorUnLockWith = (lpCmdData[5] & 12) >> 2;
                            SiyuCan.m_stCarSetStatus.byAutoDoorLockWith = lpCmdData[5] & 3;
                            if ((lpCmdData[6] & 128) > 0) {
                                SiyuCan.m_stCarSetStatus.byKeylessaccessbeepvolume = 1;
                            } else {
                                SiyuCan.m_stCarSetStatus.byKeylessaccessbeepvolume = 0;
                            }
                            Log.i(SiyuCan.TAG, "m_stCarSetStatus.byKeylessaccessbeepvolume = " + SiyuCan.m_stCarSetStatus.byKeylessaccessbeepvolume);
                            if ((lpCmdData[6] & 64) > 0) {
                                SiyuCan.m_stCarSetStatus.byKeylessaccessbeep = 1;
                            } else {
                                SiyuCan.m_stCarSetStatus.byKeylessaccessbeep = 0;
                            }
                            if ((lpCmdData[6] & 32) > 0) {
                                SiyuCan.m_stCarSetStatus.bRemoteStartSystemOnOff = true;
                            } else {
                                SiyuCan.m_stCarSetStatus.bRemoteStartSystemOnOff = false;
                            }
                            if ((lpCmdData[6] & 16) > 0) {
                                SiyuCan.m_stCarSetStatus.bDoorUnlockMode = true;
                            } else {
                                SiyuCan.m_stCarSetStatus.bDoorUnlockMode = false;
                            }
                            if ((lpCmdData[6] & 8) > 0) {
                                SiyuCan.m_stCarSetStatus.bKeylessAccessLightFlash = true;
                            } else {
                                SiyuCan.m_stCarSetStatus.bKeylessAccessLightFlash = false;
                            }
                            SiyuCan.m_stCarSetStatus.iAutoInteriorIlluminationSensitivity = lpCmdData[6] & 7;
                            SiyuCan.m_stCarSetStatus.iAdjustAlarmVolume = (lpCmdData[7] & 192) >> 6;
                            if ((lpCmdData[7] & 32) > 0) {
                                SiyuCan.m_stCarSetStatus.bFuelEfficiencyBacklight = true;
                            } else {
                                SiyuCan.m_stCarSetStatus.bFuelEfficiencyBacklight = false;
                            }
                            if ((lpCmdData[7] & 16) > 0) {
                                SiyuCan.m_stCarSetStatus.bNewMessageNotifications = true;
                            } else {
                                SiyuCan.m_stCarSetStatus.bNewMessageNotifications = false;
                            }
                            if ((lpCmdData[7] & 8) > 0) {
                                SiyuCan.m_stCarSetStatus.bSpeedDistanceUnits = true;
                            } else {
                                SiyuCan.m_stCarSetStatus.bSpeedDistanceUnits = false;
                            }
                            if ((lpCmdData[7] & 4) > 0) {
                                SiyuCan.m_stCarSetStatus.bTachometor = true;
                            } else {
                                SiyuCan.m_stCarSetStatus.bTachometor = false;
                            }
                            if ((lpCmdData[7] & 2) > 0) {
                                SiyuCan.m_stCarSetStatus.bWalkAwayAutoLock = true;
                            } else {
                                SiyuCan.m_stCarSetStatus.bWalkAwayAutoLock = false;
                            }
                            if ((lpCmdData[7] & 1) > 0) {
                                SiyuCan.m_stCarSetStatus.bAutoHeadlightOnWithWiperOn = true;
                            } else {
                                SiyuCan.m_stCarSetStatus.bAutoHeadlightOnWithWiperOn = false;
                            }
                            if ((lpCmdData[8] & 128) > 0) {
                                SiyuCan.m_stCarSetStatus.bVolumeVoiceAlarmSystem = true;
                            } else {
                                SiyuCan.m_stCarSetStatus.bVolumeVoiceAlarmSystem = false;
                            }
                            if ((lpCmdData[8] & 64) > 0) {
                                SiyuCan.m_stCarSetStatus.bEnergySavingAutomaticStart = true;
                            } else {
                                SiyuCan.m_stCarSetStatus.bEnergySavingAutomaticStart = false;
                            }
                            if ((lpCmdData[8] & 32) > 0) {
                                SiyuCan.m_stCarSetStatus.bACCFrontAscertainTone = true;
                            } else {
                                SiyuCan.m_stCarSetStatus.bACCFrontAscertainTone = false;
                            }
                            if ((lpCmdData[8] & 16) > 0) {
                                SiyuCan.m_stCarSetStatus.bPauseLKASTone = true;
                            } else {
                                SiyuCan.m_stCarSetStatus.bPauseLKASTone = false;
                            }
                            SiyuCan.m_stCarSetStatus.iSetFrontWarningDistance = (lpCmdData[8] & 12) >> 2;
                            SiyuCan.m_stCarSetStatus.iMinorLaneSystemSettings = 3 & lpCmdData[8];
                            if ((lpCmdData[9] & 128) > 0) {
                                SiyuCan.m_stCarSetStatus.Speedtips = true;
                            } else {
                                SiyuCan.m_stCarSetStatus.Speedtips = false;
                            }
                            Log.i(SiyuCan.TAG, "m_stCarSetStatus.byKeylessaccessbeep = " + SiyuCan.m_stCarSetStatus.byKeylessaccessbeep);
                            SiyuCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanFuelAndMileageCmd1(byte[] bydata) {
                            Log.i(SiyuCan.TAG, "OnHandleCanFuelAndMileageCmd1: " + EventUtils.bytesToHexString(bydata));
                            SiyuCan.m_stYouhaolichengInfoIdx1.byJishiYouHao = bydata[4] & 255;
                            SiyuCan.m_stYouhaolichengInfoIdx1.iDangqianPinjunYouhao = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                            SiyuCan.m_stYouhaolichengInfoIdx1.iLishipingjunYouhao = ((bydata[7] & 255) * 256) + (bydata[8] & 255);
                            SiyuCan.m_stYouhaolichengInfoIdx1.iPingjunYouhao = ((bydata[9] & 255) * 256) + (bydata[10] & 255);
                            SiyuCan.m_stYouhaolichengInfoIdx1.iTrip = ((bydata[11] & 255) * 65536) + ((bydata[12] & 255) * 256) + (bydata[13] & 255);
                            SiyuCan.m_stYouhaolichengInfoIdx1.iXuhangjuli = ((bydata[14] & 255) * 256) + (bydata[15] & 255);
                            SiyuCan.m_stYouhaolichengInfoIdx1.byJishiYouhaodanwei = bydata[16] & 255 & 3;
                            SiyuCan.m_stYouhaolichengInfoIdx1.byDangqianlishiYouhaodanwei = (12 & (bydata[16] & 255)) >> 2;
                            SiyuCan.m_stYouhaolichengInfoIdx1.byPingjunYouhaodanwei = ((bydata[16] & 255) & 48) >> 4;
                            Log.i(SiyuCan.TAG, "byDangqianlishiYouhaodanwei: Evt == " + SiyuCan.m_stYouhaolichengInfoIdx1.byDangqianlishiYouhaodanwei);
                            if ((bydata[16] & 64) > 0) {
                                SiyuCan.m_stYouhaolichengInfoIdx1.byTripDangwei = 1;
                            } else {
                                SiyuCan.m_stYouhaolichengInfoIdx1.byTripDangwei = 0;
                            }
                            if ((bydata[16] & 128) > 0) {
                                SiyuCan.m_stYouhaolichengInfoIdx1.byXuhangDanwei = 1;
                            } else {
                                SiyuCan.m_stYouhaolichengInfoIdx1.byXuhangDanwei = 0;
                            }
                            SiyuCan.m_stYouhaolichengInfoIdx1.iYouhaoliangcheng = bydata[17] & 255;
                        }

                        public void OnHandleCanFuelAndMileageCmd2(byte[] bydata) {
                            Log.i(SiyuCan.TAG, "OnHandleCanFuelAndMileageCmd2: " + EventUtils.bytesToHexString(bydata));
                            SiyuCan.m_stYouhaolichengInfoIdx2.iFirstTripaRecord = ((bydata[4] & 255) * 256 * 256) + ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                            SiyuCan.m_stYouhaolichengInfoIdx2.iFirstPingjunYouhaoVal = ((bydata[7] & 255) * 256) + (bydata[8] & 255);
                            SiyuCan.m_stYouhaolichengInfoIdx2.iSecondTripaRecord = ((bydata[9] & 255) * 256 * 256) + ((bydata[10] & 255) * 256) + (bydata[11] & 255);
                            SiyuCan.m_stYouhaolichengInfoIdx2.iSecondtPingjunYouhaoVal = ((bydata[12] & 255) * 256) + (bydata[13] & 255);
                            SiyuCan.m_stYouhaolichengInfoIdx2.iThreeTripaRecord = ((bydata[14] & 255) * 256 * 256) + ((bydata[15] & 255) * 256) + (bydata[16] & 255);
                            SiyuCan.m_stYouhaolichengInfoIdx2.iThreetPingjunYouhaoVal = ((bydata[17] & 255) * 256) + (bydata[18] & 255);
                            SiyuCan.m_stYouhaolichengInfoIdx2.byJishiYouhaodanwei = bydata[19] & 3;
                            SiyuCan.m_stYouhaolichengInfoIdx2.byDangqianlishiYouhaodanwei = (12 & bydata[19]) >> 2;
                            SiyuCan.m_stYouhaolichengInfoIdx2.byPingjunYouhaodanwei = (bydata[19] & 192) >> 4;
                            if ((bydata[19] & 64) > 0) {
                                SiyuCan.m_stYouhaolichengInfoIdx2.byTripDangwei = 1;
                            } else {
                                SiyuCan.m_stYouhaolichengInfoIdx2.byTripDangwei = 0;
                            }
                            if ((bydata[19] & 128) > 0) {
                                SiyuCan.m_stYouhaolichengInfoIdx2.byXuhangDanwei = 1;
                            } else {
                                SiyuCan.m_stYouhaolichengInfoIdx2.byXuhangDanwei = 0;
                            }
                            SiyuCan.m_stYouhaolichengInfoIdx2.iYouhaoliangcheng = bydata[20] & 255;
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

    public void sendTouchPosTangDu(int x, int y, int downUpState) {
        SendCmdLstToCanbus(new byte[]{-123, 3, (byte) (x & 255), (byte) (y & 255), (byte) (downUpState & 255)});
    }

    public void SendAvmMode(int iAvmMode) {
        if (this.mAirSupplierID == 1 || this.mAirSupplierID == 12 || this.mAirSupplierID == 18) {
            byte[] bArr = {-58, 2, 2, 1};
            bArr[3] = (byte) iAvmMode;
            SendCmdLstToCanbus(bArr);
        }
        SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_WAKE_UP, 1, 1});
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {EventUtils.MCU_KEY_RAIDO_BND, 4, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[3] = 0;
        bArr[4] = (byte) calendar.get(11);
        bArr[5] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendSiyuRTCTimerToCan() {
        byte[] bArr = {-58, 4, 80, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[3] = (byte) calendar.get(11);
        } else {
            bArr[3] = (byte) (calendar.get(10) | 128);
        }
        bArr[4] = (byte) calendar.get(12);
        bArr[5] = (byte) calendar.get(13);
        SendCmdLstToCanbus(bArr);
    }

    public void sendSysRTCTimerToCanRZC() {
        byte[] bArr = {EventUtils.MCU_KEY_RAIDO_BND, 3, 1, 0, 1};
        Calendar calendar = Calendar.getInstance();
        bArr[3] = (byte) calendar.get(11);
        bArr[2] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public static stYouhaolichengInfoIdx1 GetstYouhaolichengInfoIdx1() {
        return m_stYouhaolichengInfoIdx1;
    }

    public static stYouhaolichengInfoIdx2 GetstYouhaolichengInfoIdx2() {
        return m_stYouhaolichengInfoIdx2;
    }

    public static stYageSetInfo GetstYageSetInfo() {
        return m_stCarSetStatus;
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    class DaoJunClickEvent implements View.OnClickListener, View.OnTouchListener {
        DaoJunClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            int i;
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    i = 6;
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    i = 7;
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    i = 12;
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    i = 13;
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    i = 14;
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    i = 15;
                    break;
                default:
                    return false;
            }
            if (event.getAction() == 0) {
                SiyuCan.this.mHandler.removeMessages(508);
                if (i > 0) {
                    SiyuCan.this.sendBuickAirkey(i, (byte) 1);
                    Message messageObtainMessage = SiyuCan.this.mHandler.obtainMessage();
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = i;
                    messageObtainMessage.arg2 = 2;
                    SiyuCan.this.mHandler.sendMessageDelayed(messageObtainMessage, 400L);
                }
            } else if (event.getAction() == 1) {
                SiyuCan.this.mHandler.removeMessages(508);
                if (i > 0) {
                    SiyuCan.this.sendBuickAirkey(i, (byte) 0);
                }
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            int i;
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    i = 8;
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    i = 1;
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    i = 3;
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    i = 18;
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    i = 19;
                    break;
                case R.id.btnDual /* -1609954843 */:
                    i = 2;
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    i = 33;
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    i = 4;
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    i = 6;
                    SiyuCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    i = 35;
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    i = 34;
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    i = 7;
                    SiyuCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    i = 12;
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    i = 13;
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    i = 9;
                    break;
                case R.id.btnPower /* -1609954624 */:
                    i = 10;
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    i = 5;
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    i = 14;
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    i = 15;
                    break;
                default:
                    i = 0;
                    break;
            }
            SiyuCan.this.sendDaoJunAirkey(i, (byte) 1);
            SiyuCan.this.sendDaoJunAirkey(i, (byte) 0);
        }
    }

    class BnrRichanClickEvent implements View.OnClickListener, View.OnTouchListener {
        BnrRichanClickEvent() {
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0039  */
        /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
        /* JADX WARN: Code duplicated, block: B:65:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:66:0x00de  */
        /* JADX WARN: Code duplicated, block: B:68:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:70:0x00ef  */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            int i = 4;
            int i2 = 5;
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    i = 10;
                    if (event.getAction() == 0) {
                        SiyuCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            SiyuCan.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage = SiyuCan.this.mHandler.obtainMessage();
                            messageObtainMessage.what = 508;
                            messageObtainMessage.arg1 = i;
                            messageObtainMessage.arg2 = 2;
                            SiyuCan.this.mHandler.sendMessageDelayed(messageObtainMessage, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        SiyuCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            SiyuCan.this.sendBuickAirkey(i, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    i = 9;
                    if (event.getAction() == 0) {
                        SiyuCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            SiyuCan.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage2 = SiyuCan.this.mHandler.obtainMessage();
                            messageObtainMessage2.what = 508;
                            messageObtainMessage2.arg1 = i;
                            messageObtainMessage2.arg2 = 2;
                            SiyuCan.this.mHandler.sendMessageDelayed(messageObtainMessage2, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        SiyuCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            SiyuCan.this.sendBuickAirkey(i, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if ((SiyuCan.this.mCarType != 86 && SiyuCan.this.mCarType != 323 && SiyuCan.this.mCarType != 87) || !SiyuCan.this.bYouTai) {
                        i2 = 3;
                    }
                    i = i2;
                    if (event.getAction() == 0) {
                        SiyuCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            SiyuCan.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage3 = SiyuCan.this.mHandler.obtainMessage();
                            messageObtainMessage3.what = 508;
                            messageObtainMessage3.arg1 = i;
                            messageObtainMessage3.arg2 = 2;
                            SiyuCan.this.mHandler.sendMessageDelayed(messageObtainMessage3, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        SiyuCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            SiyuCan.this.sendBuickAirkey(i, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if ((SiyuCan.this.mCarType != 86 && SiyuCan.this.mCarType != 323 && SiyuCan.this.mCarType != 87) || !SiyuCan.this.bYouTai) {
                        i = 2;
                    }
                    if (event.getAction() == 0) {
                        SiyuCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            SiyuCan.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage4 = SiyuCan.this.mHandler.obtainMessage();
                            messageObtainMessage4.what = 508;
                            messageObtainMessage4.arg1 = i;
                            messageObtainMessage4.arg2 = 2;
                            SiyuCan.this.mHandler.sendMessageDelayed(messageObtainMessage4, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        SiyuCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            SiyuCan.this.sendBuickAirkey(i, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if ((SiyuCan.this.mCarType == 86 || SiyuCan.this.mCarType == 323 || SiyuCan.this.mCarType == 87) && ((SiyuCan.this.mCarYear == 1 && SiyuCan.this.mCarType == 86) || SiyuCan.this.mCarType == 323 || SiyuCan.this.bYouTai)) {
                        i2 = 3;
                    }
                    i = i2;
                    if (event.getAction() == 0) {
                        SiyuCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            SiyuCan.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage5 = SiyuCan.this.mHandler.obtainMessage();
                            messageObtainMessage5.what = 508;
                            messageObtainMessage5.arg1 = i;
                            messageObtainMessage5.arg2 = 2;
                            SiyuCan.this.mHandler.sendMessageDelayed(messageObtainMessage5, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        SiyuCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            SiyuCan.this.sendBuickAirkey(i, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if ((SiyuCan.this.mCarType == 86 || SiyuCan.this.mCarType == 323 || SiyuCan.this.mCarType == 87) && ((SiyuCan.this.mCarYear == 1 && SiyuCan.this.mCarType == 86) || SiyuCan.this.mCarType == 323 || SiyuCan.this.bYouTai)) {
                        i = 2;
                    }
                    if (event.getAction() == 0) {
                        SiyuCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            SiyuCan.this.sendBuickAirkey(i, (byte) 1);
                            Message messageObtainMessage6 = SiyuCan.this.mHandler.obtainMessage();
                            messageObtainMessage6.what = 508;
                            messageObtainMessage6.arg1 = i;
                            messageObtainMessage6.arg2 = 2;
                            SiyuCan.this.mHandler.sendMessageDelayed(messageObtainMessage6, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        SiyuCan.this.mHandler.removeMessages(508);
                        if (i > 0) {
                            SiyuCan.this.sendBuickAirkey(i, (byte) 0);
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
            int i = 4;
            int i2 = 5;
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    SiyuCan.this.sendBuickAirkey(23, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(23, (byte) 0);
                    break;
                case R.id.btnAQS /* -1609955061 */:
                    SiyuCan.this.sendBuickAirkey(27, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(27, (byte) 0);
                    break;
                case R.id.btnAQSInout /* -1609955060 */:
                    SiyuCan.this.sendBuickAirkey(25, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    SiyuCan.this.sendBuickAirkey(21, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(21, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    SiyuCan.this.sendBuickAirkey(25, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    SiyuCan.this.sendBuickAirkey(33, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(33, (byte) 0);
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    SiyuCan.this.sendBuickAirkey(32, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(32, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    SiyuCan.this.sendBuickAirkey(16, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(16, (byte) 0);
                    break;
                case R.id.btnECO /* -1609954841 */:
                    SiyuCan.this.sendBuickAirkey(28, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(28, (byte) 0);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    SiyuCan.this.sendBuickAirkey(18, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(18, (byte) 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    SiyuCan.this.sendBuickAirkey(19, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(19, (byte) 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    SiyuCan.this.sendBuickAirkey(10, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(10, (byte) 0);
                    SiyuCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    SiyuCan.this.sendBuickAirkey(8, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(8, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    SiyuCan.this.sendBuickAirkey(7, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(7, (byte) 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    SiyuCan.this.sendBuickAirkey(9, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(9, (byte) 0);
                    SiyuCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    i2 = ((SiyuCan.this.mCarType == 86 || SiyuCan.this.mCarType == 323 || SiyuCan.this.mCarType == 87) && SiyuCan.this.bYouTai) ? 5 : 3;
                    SiyuCan.this.sendBuickAirkey(i2, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(i2, (byte) 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    i = ((SiyuCan.this.mCarType == 86 || SiyuCan.this.mCarType == 323 || SiyuCan.this.mCarType == 87) && SiyuCan.this.bYouTai) ? 4 : 2;
                    SiyuCan.this.sendBuickAirkey(i, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(i, (byte) 0);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    SiyuCan.this.sendBuickAirkey(12, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(12, (byte) 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    SiyuCan.this.sendBuickAirkey(11, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(11, (byte) 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    SiyuCan.this.sendBuickAirkey(36, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(36, (byte) 0);
                    break;
                case R.id.btnManIconSub /* -1609954712 */:
                    SiyuCan.this.sendBuickAirkey(37, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(37, (byte) 0);
                    Log.i(SiyuCan.TAG, "onClick: 2");
                    break;
                case R.id.btnPower /* -1609954624 */:
                    SiyuCan.this.sendBuickAirkey(1, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(1, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    SiyuCan.this.sendBuickAirkey(20, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(20, (byte) 0);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    SiyuCan.this.sendBuickAirkey(41, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(41, (byte) 0);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    SiyuCan.this.sendBuickAirkey(40, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(40, (byte) 0);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    SiyuCan.this.sendBuickAirkey(39, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(39, (byte) 0);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    SiyuCan.this.sendBuickAirkey(38, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(38, (byte) 0);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    SiyuCan.this.sendBuickAirkey(42, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(42, (byte) 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if ((SiyuCan.this.mCarType == 86 || SiyuCan.this.mCarType == 323 || SiyuCan.this.mCarType == 87) && ((SiyuCan.this.mCarYear == 1 && SiyuCan.this.mCarType == 86) || SiyuCan.this.mCarType == 323 || SiyuCan.this.bYouTai)) {
                        i2 = 3;
                    }
                    SiyuCan.this.sendBuickAirkey(i2, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(i2, (byte) 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if ((SiyuCan.this.mCarType == 86 || SiyuCan.this.mCarType == 323 || SiyuCan.this.mCarType == 87) && ((SiyuCan.this.mCarYear == 1 && SiyuCan.this.mCarType == 86) || SiyuCan.this.mCarType == 323 || SiyuCan.this.bYouTai)) {
                        i = 2;
                    }
                    SiyuCan.this.sendBuickAirkey(i, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(i, (byte) 0);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    SiyuCan.this.sendBuickAirkey(14, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(14, (byte) 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    SiyuCan.this.sendBuickAirkey(13, (byte) 1);
                    SiyuCan.this.sendBuickAirkey(13, (byte) 0);
                    break;
            }
        }
    }

    class VWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        VWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (SiyuCan.this.mBtnDelLongClick != null) {
                    SiyuCan.this.mBtnDelLongClick.exitThread();
                    SiyuCan.this.mBtnDelLongClick = null;
                }
                SiyuCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                SiyuCan.this.mBtnDelLongClick.setView(v, this, this);
                SiyuCan.this.mBtnDelLongClick.start();
                SiyuCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (SiyuCan.this.mBtnDelLongClick != null) {
                return SiyuCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(SiyuCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    SiyuCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    SiyuCan.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    SiyuCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    SiyuCan.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    SiyuCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    if (SiyuCan.this.mCarType == 44) {
                        SiyuCan.this.sendVWAirKey(17);
                    } else {
                        SiyuCan.this.sendVWAirKey(17);
                    }
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    if (SiyuCan.this.mAirSupplierID == 6 && (SiyuCan.this.mCarType == 55 || SiyuCan.this.mCarType == 56)) {
                        SiyuCan.this.sendVWAirKey(3);
                    } else {
                        SiyuCan.this.sendVWAirKey(38);
                    }
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    SiyuCan.this.sendVWAirKey(20);
                    SiyuCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    SiyuCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    SiyuCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    SiyuCan.this.sendVWAirKey(21);
                    SiyuCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    SiyuCan.this.sendVWAirKey(15);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    SiyuCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    SiyuCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    SiyuCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    SiyuCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    SiyuCan.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    SiyuCan.this.sendVWAirKey(4);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (SiyuCan.this.mCarType == 323) {
                        SiyuCan.this.sendVWAirKey(9);
                    } else {
                        SiyuCan.this.sendVWAirKey(9);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (SiyuCan.this.mCarType == 323) {
                        SiyuCan.this.sendVWAirKey(10);
                    } else {
                        SiyuCan.this.sendVWAirKey(10);
                    }
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    SiyuCan.this.sendVWAirKey(14);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    SiyuCan.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    SiyuCan.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    SiyuCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    SiyuCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    SiyuCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    SiyuCan.this.sendVWAirKey(10);
                    break;
            }
            return false;
        }
    }

    void sendDaoJunAirkey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -123;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[7];
                    bArr2[0] = 48;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 1, 6);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    void sendBuickAirkey(int key, byte keyState) {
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

    void sendBuickCarKey(int key, byte keyState) {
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

    public void OnRefreshCanAirInfo() {
        boolean z;
        Log.i(TAG, "OnRefreshCanAirInfo");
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
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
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
        Log.i(TAG, "mCarAirState.m_byLeftTemp = " + this.mCarAirState.m_byLeftTemp);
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
        if (this.mCarType == 55 || this.mCarType == 56) {
            setAirFanLevel8(this.mCarAirState.byFunStrength);
        } else {
            setAirFanLevel(this.mCarAirState.byFunStrength);
        }
        setAirBtnColor(R.id.btnFanMidSub, this.bFunDirectLevelSu);
        setAirBtnColor(R.id.btnFanDownSub, this.bFunDirectFootSu);
        setAirBtnColor(R.id.btnFWndDefrostSub, this.bFunDirectHeatSu);
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (horizonSeekBar != null) {
            if (level >= 9) {
                horizonSeekBar.setDrawText("A");
            } else {
                horizonSeekBar.setDrawText("" + level);
            }
            horizonSeekBar.setProgress(level);
        }
    }

    private void setAirFanLevel8(int level) {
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

    class CheckCarSpeedRb implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }

        CheckCarSpeedRb() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCamryAirInfor(byte[] bydata) {
        String string;
        String string2;
        if (bydata == null || bydata.length == 0) {
            return;
        }
        int i = bydata[0] & 255;
        if (i == 0 || i == 255) {
            string = "";
        } else if (i == 16) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (i == 80) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i2 = i * 5;
            string = Integer.toString(i2 / 10) + "." + Integer.toString(i2 % 10) + "°C";
        }
        String strLoadTempText = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        this.mCarAirState.m_byLeftTemp = strLoadTempText;
        int i3 = bydata[1] & 255;
        if (i3 == 0 || i3 == 255) {
            string2 = "";
        } else if (i3 <= 16) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i3 >= 80) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i4 = i3 * 5;
            string2 = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
        }
        String strLoadTempText2 = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
        if (this.mCarType != 55 && this.mCarType != 56) {
            strLoadTempText = strLoadTempText2;
        }
        this.mCarAirState.m_byRighTemp = strLoadTempText;
        int i5 = bydata[2] & 15;
        this.mCarAirState.byFunStrength = i5;
        if (i5 > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
        }
        switch (255 & ((bydata[2] & 240) >> 4)) {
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
        if ((bydata[4] & 1) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
        } else {
            this.mCarAirState.bSmallAutoOn = false;
        }
        if ((bydata[4] & 2) > 0) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = false;
        }
        if ((bydata[4] & 4) > 0) {
            this.mCarAirState.bDualOn = true;
        } else {
            this.mCarAirState.bDualOn = false;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bAcMax = true;
        } else {
            this.mCarAirState.bAcMax = false;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bHuaFenOn = true;
        } else {
            this.mCarAirState.bHuaFenOn = false;
        }
        if (this.mAirSupplierID == 6) {
            if ((bydata[4] & 32) > 0) {
                this.mCarAirState.bMaxFrontOn = true;
            } else {
                this.mCarAirState.bMaxFrontOn = false;
            }
        } else if ((bydata[4] & 128) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = false;
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = false;
        }
        if (this.mAirSupplierID != 6) {
            if ((bydata[4] & 8) > 0) {
                this.mCarAirState.bOutCircleOn = true;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        } else {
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
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleCanAirDaoJunTemp(int iLeftTemp, int iRightTemp) {
        String string;
        String string2;
        if (iLeftTemp == 0) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (iLeftTemp == 31) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            string = ((((double) (iLeftTemp - 1)) * 0.5d) + 18.0d) + "℃";
        }
        if (mApp != null) {
            string = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        }
        this.mCarAirState.m_byLeftTemp = string;
        if (iRightTemp == 0) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (iRightTemp == 31) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            string2 = ((((double) (iRightTemp - 1)) * 0.5d) + 18.0d) + "℃";
        }
        if (mApp != null) {
            string2 = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
        }
        this.mCarAirState.m_byRighTemp = string2;
        if (this.mCarAirState.bAirOn) {
            return;
        }
        this.mCarAirState.m_byRighTemp = "";
        this.mCarAirState.m_byLeftTemp = "";
    }

    public void OnHandleCanAirNavBarCmd(int iLeftTemp, int iRightTemp) {
        String string;
        String string2;
        if (this.mCarType == 55 || this.mCarType == 56) {
            this.mCarAirState.byMaxFunStrengthStall = 8;
        }
        if ((this.mCarType == 86 || this.mCarType == 87 || this.mCarType == 323) && this.bYouTai) {
            iRightTemp = iLeftTemp;
            iLeftTemp = iRightTemp;
        }
        if (this.mCarAirState.m_byTempUnit == 0) {
            if (iLeftTemp == 0) {
                string = this.mContext.getString(R.string.lbl_lo);
            } else if (iLeftTemp == 255) {
                string = this.mContext.getString(R.string.lbl_hi);
            } else {
                string = (((double) iLeftTemp) * 0.5d) + "℃";
            }
            if (mApp != null) {
                string = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
            }
        } else if (iLeftTemp == 0) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (iLeftTemp == 255) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            string = iLeftTemp + "°F";
        }
        this.mCarAirState.m_byLeftTemp = string;
        if (this.mCarYear != 1 || this.mCarType != 86) {
            iLeftTemp = iRightTemp;
        }
        if (this.mCarAirState.m_byTempUnit == 0) {
            if (iLeftTemp == 0) {
                string2 = this.mContext.getString(R.string.lbl_lo);
            } else if (iLeftTemp == 255) {
                string2 = this.mContext.getString(R.string.lbl_hi);
            } else {
                string2 = (((double) iLeftTemp) * 0.5d) + "℃";
            }
            if (mApp != null) {
                string2 = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
            }
        } else if (iLeftTemp == 0) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (iLeftTemp == 255) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            string2 = (((double) iLeftTemp) * 0.5d) + "°F";
        }
        if (this.mCarType == 323) {
            string2 = this.mCarAirState.m_byLeftTemp;
        }
        this.mCarAirState.m_byRighTemp = string2;
        if (this.mCarAirState.bAirOn) {
            return;
        }
        this.mCarAirState.m_byRighTemp = "";
        this.mCarAirState.m_byLeftTemp = "";
    }

    public void OnStartActivity() {
        if (this.mCarType == 55 || this.mCarType == 325 || this.mCarType == 326) {
            if (this.mAirSupplierID == 12 && this.mCarType == 55) {
                EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.SIYU2016_CONSOLE_CLASS_NAME);
                return;
            } else {
                EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.SIYU_CONSOLE_CLASS_NAME);
                return;
            }
        }
        if (this.mCarType == 56 || this.mCarType == 86 || this.mCarType == 323 || this.mCarType == 87) {
            EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.SIYU2016_CONSOLE_CLASS_NAME);
            return;
        }
        if (this.mCarType == 337) {
            if (this.mAirSupplierID == 1 || this.mAirSupplierID == 12) {
                EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.SIYU2016_CONSOLE_CLASS_NAME);
                Log.i(TAG, "startModeActivity: GUANDAO");
            } else {
                EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.GUANDAO_CONSOLE_CLASS_NAME);
                Log.i(TAG, "startModeActivity: GUANDAO1111");
            }
        }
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
