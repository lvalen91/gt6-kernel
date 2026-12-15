package com.szchoiceway.canbus.FocusCanbus;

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
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.DaZhong.Golf7CanService;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.model.AirUIRefreshModel;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class FordYemaDSCan extends BaseCan {
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_LAMP_SEAT_INFO_CMD = 72;
    public static final byte CAN_RADAR_INFO_CMD = 37;
    public static final byte CAN_SPEED_ENGINE_INFO_CMD = 65;
    public static final byte CAN_SPEED_INFO_CMD = 22;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 38;
    public static final byte CAN_XP_CAR_360_INFO_CMD = 73;
    public static final byte CAN_XP_CAR_AIR_INFO_CMD = 41;
    public static final byte CAN_XP_CAR_FRONT_CAMERA_CMD = 74;
    public static final byte CAN_XP_COMMON_360_INFO_CMD = 96;
    private static final String TAG = "FordYemaDSCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AIR_REAR_DATA = 4152;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_REFRESH_XP_AIR = 4233;
    private static final int WHAT_REQUEST_SPEED_ENGINH_INFO_EVT = 4232;
    private static final int WHAT_REQUEST_SPEED_INFO_EVT = 4240;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private static int mCurLamp;
    private boolean bSimple360Switch;
    private int iLeftTempVal;
    private int iRightTempVal;
    private CYTVWClickEvent mCytVWClickEvt;
    private FordTaurusClickEvent mFordTaurusClickEvt;
    private Handler mHandler;
    private boolean mIsManualAir;
    private boolean mLeftLightOn;
    protected SysInforModule mModel;
    private boolean mRightLightOn;
    private boolean mShowRearAir;
    private boolean mVWAirkeyState;
    public int m_byRearLeftTemp;
    private View mlytHighLanderRearAir;
    private String outsideTempOld;
    private static byte[] mAirDataold = new byte[12];
    private static byte[] mAirData = new byte[12];
    private static byte[] mSeatData = new byte[14];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public FordYemaDSCan(Context context) {
        super(context);
        this.mModel = new SysInforModule();
        this.mCytVWClickEvt = new CYTVWClickEvent();
        this.mFordTaurusClickEvt = new FordTaurusClickEvent();
        this.mRightLightOn = false;
        this.mLeftLightOn = false;
        this.mShowRearAir = false;
        this.bSimple360Switch = false;
        this.outsideTempOld = "--";
        this.mIsManualAir = false;
        this.iLeftTempVal = -1;
        this.iRightTempVal = -1;
        this.mlytHighLanderRearAir = null;
        this.m_byRearLeftTemp = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FordYemaDSCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                int i2 = 1;
                if (i == 4096) {
                    byte[] bArr = (byte[]) msg.obj;
                    if (bArr != null) {
                        ArrayCopyUtil.arraycopy(bArr, 0, FordYemaDSCan.mAirVWData, 0, 6);
                        if (FordYemaDSCan.this.mCarType == 45 || FordYemaDSCan.this.mCarType == 46) {
                            if (FordYemaDSCan.this.mCarType == 45) {
                                if ((bArr[5] & 32) > 0) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                    BaseCan.g_byKeyVal = 16;
                                } else {
                                    BaseCan.receive_can_key_time = 0;
                                    if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    }
                                    if (BaseCan.iCAN_RECE_BUTTON_FLAG == 0 && BaseCan.g_byKeyVal != 0) {
                                        Log.i(FordYemaDSCan.TAG, "Yema Can key Num release == " + BaseCan.g_byKeyVal);
                                        if (BaseCan.mApp != null) {
                                            FordYemaDSCan fordYemaDSCan = FordYemaDSCan.this;
                                            fordYemaDSCan.sendBroadcastCanKeyExtra(fordYemaDSCan.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                        }
                                        BaseCan.g_byKeyVal = 0;
                                    }
                                }
                            }
                            for (int i3 = 0; i3 < 6; i3++) {
                                if (i3 == 5 && ((FordYemaDSCan.mAirVWData[i3] & 32) >> 5) == 1) {
                                    FordYemaDSCan.mAirVWData[5] = (byte) (FordYemaDSCan.mAirVWData[5] ^ 32);
                                }
                            }
                        }
                        if (Arrays.equals(FordYemaDSCan.mAirVWData, FordYemaDSCan.mAirVWDataold)) {
                            i2 = 0;
                        } else {
                            ArrayCopyUtil.arraycopy(FordYemaDSCan.mAirVWData, 0, FordYemaDSCan.mAirVWDataold, 0, 6);
                        }
                        if (i2 != 0) {
                            if (FordYemaDSCan.this.mCustomerType == 53 && (FordYemaDSCan.this.mCarType == 45 || FordYemaDSCan.this.mCarType == 46 || FordYemaDSCan.this.mCarType == 162 || FordYemaDSCan.this.mCarType == 161 || FordYemaDSCan.this.mCarType == 208 || FordYemaDSCan.this.mCarType == 209)) {
                                if (FordYemaDSCan.bFirstRecVWAir) {
                                    boolean unused = FordYemaDSCan.bFirstRecVWAir = false;
                                } else {
                                    byte b = bArr[4];
                                }
                            }
                            FordYemaDSCan.this.refreshVWAirInfor(bArr);
                            FordYemaDSCan.this.refreshCarAirInfo();
                            return;
                        }
                        return;
                    }
                    FordYemaDSCan.this.refreshCarAirInfo();
                    return;
                }
                if (i == 4099) {
                    FordYemaDSCan.this.showCarAirWnd();
                    return;
                }
                if (i == FordYemaDSCan.WHAT_REQUEST_SPEED_INFO_EVT) {
                    FordYemaDSCan.this.sendQToCan((byte) 22, (byte) 0);
                    FordYemaDSCan.this.mHandler.removeMessages(FordYemaDSCan.WHAT_REQUEST_SPEED_INFO_EVT);
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    FordYemaDSCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != FordYemaDSCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    if (i == FordYemaDSCan.WHAT_CAN_CAR_CONSOLE_EVT) {
                        FordYemaDSCan.this.OnStartActivity();
                        return;
                    }
                    if (i == 4152) {
                        byte[] bArr2 = (byte[]) msg.obj;
                        if (bArr2 == null) {
                            return;
                        }
                        FordYemaDSCan.this.refreshVWAirRearInfor(bArr2);
                        FordYemaDSCan.this.refreshCarAirInfo();
                        return;
                    }
                    if (i != FordYemaDSCan.WHAT_REQUEST_SPEED_ENGINH_INFO_EVT) {
                        if (i != FordYemaDSCan.WHAT_REFRESH_XP_AIR) {
                            return;
                        }
                        FordYemaDSCan.this.refreshCarAirInfo();
                        return;
                    }
                    FordYemaDSCan.this.sendQToCan((byte) 65, (byte) 2);
                    FordYemaDSCan.this.sendQToCan((byte) 65, (byte) 3);
                    int recordInteger = FordYemaDSCan.this.mProvider.getRecordInteger("Sys_CarInfor_ID", 0);
                    int recordInteger2 = FordYemaDSCan.this.mProvider.getRecordInteger("Sys_CarType", 0);
                    if (FordYemaDSCan.this.mCarType != recordInteger2 || FordYemaDSCan.this.mCarYear != recordInteger) {
                        FordYemaDSCan.this.mCarYear = recordInteger;
                        FordYemaDSCan.this.mCarType = recordInteger2;
                        if (recordInteger == 2) {
                            if (FordYemaDSCan.this.mCarType == 162) {
                                FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_Badao_HI_HI, 30);
                            } else if (FordYemaDSCan.this.mCarType == 161) {
                                FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_OLD_HUANGGUAN_LO, 0);
                            }
                        }
                    }
                    FordYemaDSCan.this.mHandler.removeMessages(FordYemaDSCan.WHAT_REQUEST_SPEED_ENGINH_INFO_EVT);
                    return;
                }
                if (FordYemaDSCan.this.mAirSupplierID != 12 && FordYemaDSCan.this.mAirSupplierID != 26) {
                    FordYemaDSCan.this.sendVWAirKey(7);
                }
                FordYemaDSCan.this.sendQToCan((byte) 48, (byte) 0);
                if (FordYemaDSCan.this.mAirSupplierID == 12 || FordYemaDSCan.this.mAirSupplierID == 26) {
                    FordYemaDSCan.this.sendQToCan((byte) 36, (byte) 0);
                }
                FordYemaDSCan.this.mHandler.removeMessages(FordYemaDSCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                FordYemaDSCan.this.mHandler.sendEmptyMessageDelayed(FordYemaDSCan.WHAT_SEND_CAN_SYS_TIME_EVT, 10000L);
                if (FordYemaDSCan.this.bFirstPowerOn) {
                    FordYemaDSCan.this.bFirstPowerOn = false;
                    FordYemaDSCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    FordYemaDSCan.this.sendQToCan((byte) 22, (byte) 0);
                    FordYemaDSCan.this.sendQToCan((byte) 34, (byte) 0);
                    FordYemaDSCan.this.sendQToCan((byte) 35, (byte) 0);
                    FordYemaDSCan.this.sendQToCan((byte) 41, (byte) 0);
                    FordYemaDSCan.this.sendQToCan((byte) 48, (byte) 0);
                    FordYemaDSCan.this.sendQToCan((byte) 36, (byte) 0);
                    FordYemaDSCan.this.sendQToCan((byte) 72, (byte) 0);
                    FordYemaDSCan.this.sendQToCan((byte) 73, (byte) 0);
                    FordYemaDSCan.this.sendQToCan((byte) 96, (byte) 0);
                    if (FordYemaDSCan.this.mCarYear == 1) {
                        try {
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            byte mainVolval = BaseCan.mApp.getEvtService().getMainVolval();
                            boolean zIsMuteOn = BaseCan.mApp.getEvtService().IsMuteOn();
                            FordYemaDSCan fordYemaDSCan2 = FordYemaDSCan.this;
                            if (!zIsMuteOn && mainVolval != 0) {
                                i2 = 0;
                            }
                            fordYemaDSCan2.sendVWAirKey(EventUtils.CARTYPE_PAJIELUO_SPORT_HI, i2);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        };
        this.mVWAirkeyState = true;
        this.mShowRearAir = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_REAR_AIR, this.mShowRearAir);
        this.bSimple360Switch = this.mProvider.getRecordBoolean("Sys_Simple_360_Switch_Set", false);
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_ENGINH_INFO_EVT, 800L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_INFO_EVT, 800L);
        Log.i(TAG, "***FordYemaDSCan****");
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
            bFirstRecVWAir = true;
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

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
        v.getId();
    }

    private void initCarAirWnd() {
        if (this.mCarType == 161 || this.mCarType == 4 || this.mCarType == 208) {
            if (mApp.getmCustomerType() == 53) {
                Log.i(TAG, "initCarAirWnd: mbChangeAirUI" + this.mbChangeAirUI);
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_hi_siyi);
            } else if (this.mbChangeAirUI) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_lo_lo);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_lo);
            }
        } else if (mApp.getmCustomerType() == 53) {
            if (this.mUINumber == 137) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_hi_siyi_ui4);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_hi_siyi);
            }
        } else if (this.mCarType == 46) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_yema_air_hi);
        } else if (this.mCarType == 45) {
            if (this.mLogoType == 163) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_yema_air_hi);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_yema_air_low);
            }
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_main_hi_mkc);
        }
        initView();
    }

    public void initView() {
        View viewFindViewById;
        View viewFindViewById2;
        if (this.mCarAirView == null) {
            return;
        }
        this.mlytHighLanderRearAir = this.mCarAirView.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnManIcon, R.id.btnExitRearAir, R.id.btnRearAir, R.id.btnAQS, R.id.btnRearRearLock, R.id.btnRearLock, R.id.btnWheelHot, R.id.btnRearPower, R.id.btnRearAuto, R.id.btnRearFanMid, R.id.btnRearFanDown, R.id.imgLeftSeatHot, R.id.imgRightSeatHot};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 28; i++) {
            View viewFindViewById3 = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById3 != null) {
                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 26) {
                    viewFindViewById3.setOnClickListener(this.mFordTaurusClickEvt);
                } else {
                    viewFindViewById3.setOnClickListener(this.mCytVWClickEvt);
                }
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById4 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById4 != null) {
                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 26) {
                    viewFindViewById4.setOnClickListener(this.mFordTaurusClickEvt);
                } else {
                    viewFindViewById4.setOnClickListener(this.mCytVWClickEvt);
                }
            }
        }
        View viewFindViewById5 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setVisibility(0);
            viewFindViewById5.setOnTouchListener(this);
        }
        View viewFindViewById6 = this.mCarAirView.findViewById(R.id.btnRearAir);
        if (this.mShowRearAir) {
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(0);
            }
            WgtSetShowHide(R.id.btnRearAir, true);
            WgtSetShowHide(R.id.tvFrontSeatControl, true);
        }
        if ((this.mCarType == 161 || this.mCarType == 208) && (viewFindViewById = this.mCarAirView.findViewById(R.id.btnRearAuto)) != null) {
            viewFindViewById.setVisibility(4);
        }
        if (mApp.getmCustomerType() != 53 || this.mProvider == null) {
            return;
        }
        View viewFindViewById7 = this.mCarAirView.findViewById(R.id.btnWheelHot);
        View viewFindViewById8 = this.mCarAirView.findViewById(R.id.btnLeftSeatHot);
        View viewFindViewById9 = this.mCarAirView.findViewById(R.id.btnLeftSeatCold);
        View viewFindViewById10 = this.mCarAirView.findViewById(R.id.btnRightSeatHot);
        View viewFindViewById11 = this.mCarAirView.findViewById(R.id.btnRightSeatCold);
        boolean recordBoolean = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_WHEEL_HOT_KEY, false);
        boolean recordBoolean2 = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_HOT_KEY, false);
        boolean recordBoolean3 = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_COLD_KEY, false);
        if (viewFindViewById7 != null) {
            viewFindViewById7.setVisibility(recordBoolean ? 0 : 4);
        }
        if (viewFindViewById8 != null) {
            viewFindViewById8.setVisibility(recordBoolean2 ? 0 : 8);
        }
        if (viewFindViewById10 != null) {
            viewFindViewById10.setVisibility(recordBoolean2 ? 0 : 8);
        }
        if (viewFindViewById9 != null) {
            viewFindViewById9.setVisibility(recordBoolean3 ? 0 : 8);
        }
        if (viewFindViewById11 != null) {
            viewFindViewById11.setVisibility(recordBoolean3 ? 0 : 8);
        }
        View viewFindViewById12 = this.mCarAirView.findViewById(R.id.vwLeftSeatHot);
        View viewFindViewById13 = this.mCarAirView.findViewById(R.id.vwLeftSeatCold);
        View viewFindViewById14 = this.mCarAirView.findViewById(R.id.vwRightSeatHot);
        View viewFindViewById15 = this.mCarAirView.findViewById(R.id.vwRightSeatCold);
        if (viewFindViewById12 != null) {
            viewFindViewById12.setVisibility(recordBoolean2 ? 0 : 8);
        }
        if (viewFindViewById14 != null) {
            viewFindViewById14.setVisibility(recordBoolean2 ? 0 : 8);
        }
        if (viewFindViewById13 != null) {
            viewFindViewById13.setVisibility(recordBoolean3 ? 0 : 8);
        }
        if (viewFindViewById15 != null) {
            viewFindViewById15.setVisibility(recordBoolean3 ? 0 : 8);
        }
        if (this.mCarType == 161 && this.mCarYear == 2 && (viewFindViewById2 = this.mCarAirView.findViewById(R.id.btnAuto)) != null) {
            viewFindViewById2.setVisibility(8);
        }
        View viewFindViewById16 = this.mCarAirView.findViewById(R.id.btnManIcon);
        if (viewFindViewById16 != null) {
            viewFindViewById16.setVisibility(0);
        }
        if (this.mCarType == 161 || this.mCarType == 45 || this.mCarType == 208) {
            View viewFindViewById17 = this.mCarAirView.findViewById(R.id.btnDual);
            if (viewFindViewById17 != null) {
                viewFindViewById17.setVisibility(8);
            }
            View viewFindViewById18 = this.mCarAirView.findViewById(R.id.btnAuto);
            if (viewFindViewById18 != null) {
                viewFindViewById18.setVisibility(8);
            }
            this.mCarAirState.bSmallAutoHide = true;
            Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
            intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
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
        intentFilter.addAction(EventUtils.MCU_CAR_CAN_AIR_REAR_INFO);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.DATE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_START);
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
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
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT") || action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                Log.i(FordYemaDSCan.TAG, "MCU_MSG_MAIL_VOL MCU_MSG_MAIL_VOL");
                try {
                    if (FordYemaDSCan.this.mCarYear != 1 || BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    byte mainVolval = BaseCan.mApp.getEvtService().getMainVolval();
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_PAJIELUO_SPORT_HI, (BaseCan.mApp.getEvtService().IsMuteOn() || mainVolval == 0) ? 1 : 0);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS)) {
                FordYemaDSCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                Log.i(FordYemaDSCan.TAG, "onReceive MCU_CAR_CANBUS_AIR_INFO");
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra != null) {
                    FordYemaDSCan.this.mHandler.sendMessage(FordYemaDSCan.this.mHandler.obtainMessage(4096, byteArrayExtra));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CAN_AIR_REAR_INFO)) {
                Log.i(FordYemaDSCan.TAG, "onReceive MCU_CAR_CAN_AIR_REAR_INFO");
                byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra2 != null) {
                    FordYemaDSCan.this.mHandler.sendMessage(FordYemaDSCan.this.mHandler.obtainMessage(4152, byteArrayExtra2));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                FordYemaDSCan.this.mBaseHandler.removeMessages(4097);
                FordYemaDSCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(FordYemaDSCan.TAG, "onReceive WHAT_SHOW_WND");
                FordYemaDSCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals("android.intent.action.DATE_CHANGED")) {
                Log.i(FordYemaDSCan.TAG, "onReceive Intent.ACTION_DATE_CHANGED");
                return;
            }
            if (action.equals("android.intent.action.TIME_SET")) {
                Log.i(FordYemaDSCan.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT)) {
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_START)) {
                FordYemaDSCan.this.sendQToCan((byte) 96, (byte) 0);
                return;
            }
            if (action.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                String stringExtra = intent.getStringExtra(EventUtils.SYSTEM_DIALOG_REASON_KEY);
                if (EventUtils.SYSTEM_DIALOG_REASON_HOME_KEY.equals(stringExtra) || EventUtils.SYSTEM_DIALOG_REASON_RECENT_APPS.equals(stringExtra)) {
                    Log.i(FordYemaDSCan.TAG, EventUtils.SYSTEM_DIALOG_REASON_HOME_KEY);
                    if (FordYemaDSCan.this.mIsCarAirShow) {
                        FordYemaDSCan.this.mBaseHandler.removeMessages(4097);
                        FordYemaDSCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 0L);
                    }
                }
            }
        }
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {-64, 2, 0, 0};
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
            bArr[3] = 17;
        }
        SendCmdLstToCanbus(bArr);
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

    public void refreshCarAirInfo() {
        boolean z;
        Log.i(TAG, "refreshCarAirInfo()");
        if (this.mCarAirView == null) {
            return;
        }
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnFWndDefrost, this.mCarAirState.bFunDirectHead);
        setAirBtnColor(R.id.btnFanMid, this.mCarAirState.bFunDirectLevel);
        setAirBtnColor(R.id.btnFanDown, this.mCarAirState.bFunDirectFoot);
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
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnWheelHot, this.mCarAirState.bWheelHeat);
        setAirBtnColor(R.id.btnHuafen, this.mCarAirState.bHuaFenOn);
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
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnRearRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnRearAuto, this.mCarAirState.bRearAutoOn);
        ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton2 != null) {
            imageButton2.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        setAirBtnColor(R.id.btnRearFWndDefrost, this.mCarAirState.bRearFunDirectHead);
        setAirFanLevel(this.mCarAirState.byFunStrength);
        setRearAirFanLevel(this.mCarAirState.byRearFunStrength);
        int i = this.mCarAirState.bLeftSeatHotLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.bLeftSeatHotLevel > 0);
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i != 0) {
            if ((i == 1 || i == 2 || i == 3 || i == 4) && textView != null) {
                textView.setText("" + i);
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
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
            if ((i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) && textView3 != null) {
                textView3.setText("" + i3);
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        int i4 = this.mCarAirState.byRightColdLevel;
        setAirBtnColor(R.id.btnRightSeatCold, this.mCarAirState.byRightColdLevel > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i4 != 0) {
            if ((i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4) && textView4 != null) {
                textView4.setText("" + i4);
            }
        } else if (textView4 != null) {
            textView4.setText("");
        }
        setAirBtnColor(R.id.btnNanoe, this.mCarAirState.bNanoeOn);
        setAirBtnColor(R.id.btnDownUp, this.mCarAirState.bFunDirectHeadFoot);
        setAirBtnColor(R.id.btnDownMid, this.mCarAirState.bFunDirectLevelFoot);
        setAirBtnColor(R.id.btnAQS, this.mCarAirState.bAQSInCircle);
        TextView textView5 = (TextView) this.mCarAirView.findViewById(R.id.tvFanAuto);
        if (this.mCarAirState.bFanDirection) {
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
        } else if (textView5 != null) {
            textView5.setVisibility(8);
        }
        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 26) {
            TextView textView6 = (TextView) this.mCarAirView.findViewById(R.id.tvRearLeftTemp);
            if (textView6 != null) {
                if (this.mCarAirState.byRearFunStrength == 0) {
                    textView6.setText("");
                } else {
                    textView6.setText(this.mCarAirState.m_byRearLeftTemp);
                }
            }
        } else {
            TextView textView7 = (TextView) this.mCarAirView.findViewById(R.id.tvRearLeftTemp);
            if (textView7 != null) {
                if (this.m_byRearLeftTemp > 8) {
                    textView7.setText("");
                } else {
                    textView7.setText("Level " + this.m_byRearLeftTemp);
                }
            }
        }
        ImageView imageView = (ImageView) this.mCarAirView.findViewById(R.id.imgLeftSeatHot);
        if (imageView != null && i <= 3) {
            imageView.setImageLevel(i);
        }
        ImageView imageView2 = (ImageView) this.mCarAirView.findViewById(R.id.imgRightSeatHot);
        if (imageView2 != null && i2 <= 3) {
            imageView2.setImageLevel(i2);
        }
        ImageView imageView3 = (ImageView) this.mCarAirView.findViewById(R.id.imgLeftSeatHotColdBig);
        ImageView imageView4 = (ImageView) this.mCarAirView.findViewById(R.id.imgRightSeatHotColdBig);
        if (imageView3 != null) {
            if (this.mCarAirState.bLeftSeatHotLevel == 0 && this.mCarAirState.byLeftColdLevel == 0) {
                imageView3.setVisibility(8);
            }
            if (this.mCarAirState.bLeftSeatHotLevel > 0 && this.mCarAirState.bLeftSeatHotLevel < 4) {
                imageView3.setVisibility(0);
                imageView3.setImageLevel(this.mCarAirState.bLeftSeatHotLevel - 1);
            }
            if (this.mCarAirState.byLeftColdLevel > 0 && this.mCarAirState.byLeftColdLevel < 4) {
                imageView3.setVisibility(0);
                imageView3.setImageLevel(this.mCarAirState.byLeftColdLevel + 2);
            }
        }
        if (imageView4 != null) {
            if (this.mCarAirState.bRightSeatHotLevel == 0 && this.mCarAirState.byRightColdLevel == 0) {
                imageView4.setVisibility(8);
            }
            if (this.mCarAirState.bRightSeatHotLevel > 0 && this.mCarAirState.bRightSeatHotLevel < 4) {
                imageView4.setVisibility(0);
                imageView4.setImageLevel(this.mCarAirState.bRightSeatHotLevel - 1);
            }
            if (this.mCarAirState.byRightColdLevel <= 0 || this.mCarAirState.byRightColdLevel >= 4) {
                return;
            }
            imageView4.setVisibility(0);
            imageView4.setImageLevel(this.mCarAirState.byRightColdLevel + 2);
        }
    }

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (horizonSeekBar != null) {
            if ((this.mCarType == 162 || this.mCarType == 3 || this.mCarType == 209) && horizonSeekBar != null) {
                horizonSeekBar.setMax(7);
            }
            if (level >= 8 || this.mCarAirState.bFanAuto) {
                horizonSeekBar.setDrawText("A");
            } else {
                horizonSeekBar.setDrawText("" + level);
            }
            horizonSeekBar.setProgress(level);
        }
    }

    public boolean tempEndWithF(String strTemp) {
        return !TextUtils.isEmpty(strTemp) && (strTemp.endsWith("F") || strTemp.endsWith("f") || strTemp.endsWith("Ｆ") || strTemp.endsWith("ｆ") || strTemp.endsWith("℉"));
    }

    private void setRearAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbRearAirLevel);
        if (horizonSeekBar == null) {
            return;
        }
        if (level < 0) {
            level = 0;
        }
        if (level > 8) {
            level = 8;
        }
        if (level == 8) {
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
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.FordYemaDSCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    FordYemaDSCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FordYemaDSCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                FordYemaDSCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(FordYemaDSCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 22) {
                                OnHandleCanSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 32) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanAirInfoCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 65) {
                                OnHandleCanSpeedEngineInfoCmd(bydata);
                                return;
                            }
                            if (b != 96) {
                                switch (b) {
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
                                    default:
                                        switch (b) {
                                            case 72:
                                                OnHandleCanLampSeatInfoCmd(bydata);
                                                break;
                                            case 73:
                                                OnHandleCan360InfoCmd(bydata);
                                                break;
                                            case 74:
                                                OnHandleCanFrontCameraCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanSimple360InfoCmd(bydata);
                        }

                        public void OnHandleCan360InfoCmd(byte[] bydata) {
                            Log.i(FordYemaDSCan.TAG, "OnHandleCan360InfoCmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent(EventUtils.ZXW_ACTION_XP_F150_360_EVT);
                            intent.putExtra(EventUtils.ZXW_ACTION_XP_F150_360_EVT_DATA, bydata);
                            FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanFrontCameraCmd(byte[] bydata) {
                            Log.i(FordYemaDSCan.TAG, "OnHandleCanFrontCameraCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 4) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                FordYemaDSCan.m_stBasicInfo.bFrontCameraDevStatus = true;
                            } else {
                                FordYemaDSCan.m_stBasicInfo.bFrontCameraDevStatus = false;
                            }
                            FordYemaDSCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanSimple360InfoCmd(byte[] bydata) {
                            Log.i(FordYemaDSCan.TAG, "OnHandleCanSimple360InfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (FordYemaDSCan.this.bSimple360Switch) {
                                if ((bydata[3] & 1) > 0) {
                                    if (!FordYemaDSCan.this.mRightLightOn) {
                                        FordYemaDSCan.this.mRightLightOn = true;
                                        Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                        intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                        FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                    }
                                } else {
                                    FordYemaDSCan.this.mRightLightOn = false;
                                    Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                    FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                }
                                Intent intent3 = new Intent(EventUtils.ZXW_ACTION_XP_F150_360_EVT);
                                intent3.putExtra(EventUtils.ZXW_ACTION_XP_F150_360_EVT_DATA, bydata);
                                FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:120:0x033b  */
                        /* JADX WARN: Code duplicated, block: B:122:0x0349  */
                        public void OnHandleCanAirInfoCmd(byte[] bydata) {
                            Log.i(FordYemaDSCan.TAG, "OnHandleCanAirInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (!(FordYemaDSCan.this.mAirSupplierID == 4 && (FordYemaDSCan.this.mCarType == 45 || FordYemaDSCan.this.mCarType == 46)) && bydata.length >= 8) {
                                if (FordYemaDSCan.this.mAirSupplierID != 4) {
                                    if ((bydata[3] & 128) > 0) {
                                        FordYemaDSCan.this.mCarAirState.bAirOn = true;
                                    } else {
                                        FordYemaDSCan.this.mCarAirState.bAirOn = false;
                                    }
                                    if ((bydata[3] & 64) > 0) {
                                        FordYemaDSCan.this.mCarAirState.bAcOn = true;
                                    } else {
                                        FordYemaDSCan.this.mCarAirState.bAcOn = false;
                                    }
                                    if ((bydata[3] & 32) > 0) {
                                        FordYemaDSCan.this.mCarAirState.bOutCircleOn = true;
                                    } else {
                                        FordYemaDSCan.this.mCarAirState.bOutCircleOn = false;
                                    }
                                    if ((bydata[3] & 8) > 0) {
                                        FordYemaDSCan.this.mCarAirState.bSmallAutoOn = true;
                                    } else {
                                        FordYemaDSCan.this.mCarAirState.bSmallAutoOn = false;
                                    }
                                    if ((bydata[3] & 4) > 0) {
                                        FordYemaDSCan.this.mCarAirState.bDualOn = true;
                                    } else {
                                        FordYemaDSCan.this.mCarAirState.bDualOn = false;
                                    }
                                    if (BaseCan.mApp.getmCustomerType() == 53 && (FordYemaDSCan.this.mCarType == 161 || FordYemaDSCan.this.mCarType == 45 || FordYemaDSCan.this.mCarType == 208)) {
                                        FordYemaDSCan.this.mCarAirState.bDualHide = true;
                                    }
                                    if ((bydata[3] & 2) > 0) {
                                        FordYemaDSCan.this.mCarAirState.bMaxFrontOn = true;
                                    } else {
                                        FordYemaDSCan.this.mCarAirState.bMaxFrontOn = false;
                                    }
                                    if ((bydata[3] & 1) > 0) {
                                        FordYemaDSCan.this.mCarAirState.bRearOn = true;
                                    } else {
                                        FordYemaDSCan.this.mCarAirState.bRearOn = false;
                                    }
                                    if ((bydata[4] & 128) > 0) {
                                        FordYemaDSCan.this.mCarAirState.bFunDirectHead = true;
                                    } else {
                                        FordYemaDSCan.this.mCarAirState.bFunDirectHead = false;
                                    }
                                    if ((bydata[4] & 64) > 0) {
                                        FordYemaDSCan.this.mCarAirState.bFunDirectLevel = true;
                                    } else {
                                        FordYemaDSCan.this.mCarAirState.bFunDirectLevel = false;
                                    }
                                    if ((bydata[4] & 32) > 0) {
                                        FordYemaDSCan.this.mCarAirState.bFunDirectFoot = true;
                                    } else {
                                        FordYemaDSCan.this.mCarAirState.bFunDirectFoot = false;
                                    }
                                    FordYemaDSCan.this.mCarAirState.byFunStrength = bydata[4] & 7;
                                    if ((bydata[7] & 1) > 0) {
                                        FordYemaDSCan.this.mCarAirState.bRearLock = true;
                                    } else {
                                        FordYemaDSCan.this.mCarAirState.bRearLock = false;
                                    }
                                    if ((bydata[7] & 4) > 0) {
                                        FordYemaDSCan.this.mCarAirState.bAcMax = true;
                                    } else {
                                        FordYemaDSCan.this.mCarAirState.bAcMax = false;
                                    }
                                    if ((bydata[7] & 8) > 0) {
                                        FordYemaDSCan.this.mIsManualAir = false;
                                    } else {
                                        FordYemaDSCan.this.mIsManualAir = true;
                                    }
                                    if ((bydata[7] & 16) > 0) {
                                        FordYemaDSCan.this.mCarAirState.bFanAuto = true;
                                    } else {
                                        FordYemaDSCan.this.mCarAirState.bFanAuto = false;
                                    }
                                    if ((bydata[7] & 32) > 0) {
                                        FordYemaDSCan.this.mCarAirState.bFanDirection = true;
                                    } else {
                                        FordYemaDSCan.this.mCarAirState.bFanDirection = false;
                                    }
                                    FordYemaDSCan.this.mCarAirState.m_byTempUnit = (bydata[7] >> 6) & 1;
                                }
                                if ((bydata[7] & 128) > 0) {
                                    FordYemaDSCan.this.mCarAirState.bWheelHeat = true;
                                } else {
                                    FordYemaDSCan.this.mCarAirState.bWheelHeat = false;
                                }
                                if (FordYemaDSCan.this.mAirSupplierID != 4) {
                                    FordYemaDSCan.this.mCarAirState.bLeftSeatHotLevel = bydata[10] & 3;
                                    FordYemaDSCan.this.mCarAirState.bRightSeatHotLevel = (bydata[10] >> 2) & 3;
                                    FordYemaDSCan.this.mCarAirState.byLeftColdLevel = (bydata[10] >> 4) & 3;
                                    FordYemaDSCan.this.mCarAirState.byRightColdLevel = 3 & (bydata[10] >> 6);
                                    if ((bydata[6] & 128) > 0) {
                                        FordYemaDSCan.this.mCarAirState.bRearAirOn = true;
                                    } else {
                                        FordYemaDSCan.this.mCarAirState.bRearAirOn = false;
                                    }
                                    int i = bydata[5] & 255;
                                    int i2 = bydata[9] & 255;
                                    int i3 = bydata[6] & 15;
                                    FordYemaDSCan.this.iLeftTempVal = i;
                                    FordYemaDSCan.this.iRightTempVal = i2;
                                    switchAirTemp(i, i2, i3, 0);
                                    FordYemaDSCan.this.mCarAirState.byRearFunStrength = 7 & (bydata[6] >> 4);
                                    FordYemaDSCan.this.m_byRearLeftTemp = bydata[6] & 15;
                                    if (!FordYemaDSCan.this.mCarAirState.bAirOn) {
                                        FordYemaDSCan.this.mCarAirState.bAcOn = false;
                                        FordYemaDSCan.this.mCarAirState.bOutCircleOn = false;
                                        FordYemaDSCan.this.mCarAirState.bSmallAutoOn = false;
                                        FordYemaDSCan.this.mCarAirState.bDualOn = false;
                                        FordYemaDSCan.this.mCarAirState.bMaxFrontOn = false;
                                        FordYemaDSCan.this.mCarAirState.bAcMax = false;
                                    }
                                    if (bydata.length > 11) {
                                        String str = ((bydata[8] & 2) > 0 ? "-" : "") + (bydata[11] & 255) + ((bydata[8] & 1) > 0 ? "℃" : "°F");
                                        FordYemaDSCan.this.outsideTempOld = str;
                                        Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                        intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, str);
                                        FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                    }
                                }
                                ArrayCopyUtil.arraycopy(bydata, 0, FordYemaDSCan.mAirData, 0, 11);
                                boolean z = false;
                                for (int i4 = 0; i4 < 11; i4++) {
                                    if (i4 == 4) {
                                        if (((FordYemaDSCan.mAirData[i4] & 16) != 0 && (FordYemaDSCan.mAirData[i4] & 16) != 1) || FordYemaDSCan.this.mIsCarAirShow) {
                                            if (FordYemaDSCan.mAirDataold[i4] != FordYemaDSCan.mAirData[i4]) {
                                                z = true;
                                            }
                                            FordYemaDSCan.mAirDataold[i4] = FordYemaDSCan.mAirData[i4];
                                        }
                                    } else if (i4 != 8) {
                                        if (FordYemaDSCan.mAirDataold[i4] != FordYemaDSCan.mAirData[i4]) {
                                            z = true;
                                        }
                                        FordYemaDSCan.mAirDataold[i4] = FordYemaDSCan.mAirData[i4];
                                    }
                                }
                                if (z) {
                                    if ((FordYemaDSCan.this.mAirSupplierID == 12 || FordYemaDSCan.this.mAirSupplierID == 26) && BaseCan.mApp.getmCustomerType() == 53) {
                                        if (BaseCan.bFirstRecAir) {
                                            BaseCan.bFirstRecAir = false;
                                        } else if (!FordYemaDSCan.this.mCarAirState.bSmallAutoOn && AirUIRefreshModel.getInstance().onCarAirChangeShowSiyi(FordYemaDSCan.this.mCarAirState, FordYemaDSCan.this.mCustomerType, FordYemaDSCan.this.mCarType, FordYemaDSCan.this.mAirSupplierID, FordYemaDSCan.this.mWidthPixels, FordYemaDSCan.this.mHeightPixels)) {
                                            FordYemaDSCan.this.mHandler.sendEmptyMessage(4099);
                                        }
                                    }
                                    FordYemaDSCan.this.mHandler.sendEmptyMessage(FordYemaDSCan.WHAT_REFRESH_XP_AIR);
                                    if (FordYemaDSCan.this.mAirSupplierID != 4) {
                                        Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                        intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, FordYemaDSCan.this.mCarAirState);
                                        FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                    }
                                }
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String string;
                            String string2;
                            String str = "";
                            if (leftTemp == 0) {
                                string = FordYemaDSCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 255) {
                                string = FordYemaDSCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (leftTemp < 1 || leftTemp > 254) ? "" : (((double) leftTemp) * 0.5d) + "°C";
                            }
                            String strLoadTempText = EventUtils.LoadTempText(FordYemaDSCan.this.mContext, string, FordYemaDSCan.this.mbTmpUnitC);
                            if (!FordYemaDSCan.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            FordYemaDSCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            Log.i(FordYemaDSCan.TAG, "switchAirTemp: " + FordYemaDSCan.this.mCarAirState.m_byLeftTemp + "mCarAirState.bAirOn  " + FordYemaDSCan.this.mCarAirState.bAirOn);
                            if (rightTemp == 0) {
                                string2 = FordYemaDSCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 255) {
                                string2 = FordYemaDSCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = (rightTemp < 1 || rightTemp > 254) ? "" : (((double) rightTemp) * 0.5d) + "°C";
                            }
                            String strLoadTempText2 = EventUtils.LoadTempText(FordYemaDSCan.this.mContext, string2, FordYemaDSCan.this.mbTmpUnitC);
                            if (!FordYemaDSCan.this.mCarAirState.bAirOn) {
                                strLoadTempText2 = "";
                            }
                            FordYemaDSCan.this.mCarAirState.m_byRighTemp = strLoadTempText2;
                            if (rearLeftTemp != 9 && rearLeftTemp >= 0 && rearLeftTemp < 9) {
                                str = "Level" + (rearLeftTemp + 1);
                            }
                            FordYemaDSCan.this.mCarAirState.m_byRearLeftTemp = str;
                        }

                        public void OnHandleCanSpeedEngineInfoCmd(byte[] bydata) {
                            byte b = bydata[3];
                            if (b != 1) {
                                if (b == 2) {
                                    if (bydata.length < 16) {
                                        return;
                                    }
                                    FordYemaDSCan.this.iCarSpeed = (((bydata[15] & 255) * 256) + (bydata[16] & 255)) / 100;
                                    byte[] bArr = {(byte) FordYemaDSCan.this.iCarSpeed, FordYemaDSCan.this.byEngineSpeedH, FordYemaDSCan.this.byEngineSpeedL};
                                    Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                    intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                                    FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                    return;
                                }
                                if (b == 3 && bydata.length >= 5) {
                                    FordYemaDSCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                                    FordYemaDSCan.this.byEngineSpeedL = (byte) (bydata[5] & 255);
                                    byte[] bArr2 = {(byte) FordYemaDSCan.this.iCarSpeed, FordYemaDSCan.this.byEngineSpeedH, FordYemaDSCan.this.byEngineSpeedL};
                                    Intent intent2 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                    intent2.putExtra("EventUtils.CAR_CAN_DATA", bArr2);
                                    FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                    return;
                                }
                                return;
                            }
                            if (bydata.length < 9) {
                                return;
                            }
                            if ((bydata[8] & 32) > 0) {
                                if (FordYemaDSCan.this.mRightLightOn) {
                                    return;
                                }
                                FordYemaDSCan.this.mRightLightOn = true;
                                Intent intent3 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent3.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                return;
                            }
                            if ((bydata[8] & 16) > 0) {
                                if (FordYemaDSCan.this.mLeftLightOn) {
                                    return;
                                }
                                FordYemaDSCan.this.mLeftLightOn = true;
                                Intent intent4 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent4.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 16);
                                FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                                return;
                            }
                            if (FordYemaDSCan.this.mRightLightOn || FordYemaDSCan.this.mLeftLightOn) {
                                Intent intent5 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent5.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent5, UserHandle.ALL);
                            }
                            FordYemaDSCan.this.mRightLightOn = false;
                            FordYemaDSCan.this.mLeftLightOn = false;
                        }

                        public void OnHandleCanLampSeatInfoCmd(byte[] bydata) {
                            Log.i(FordYemaDSCan.TAG, "OnHandleCanLampSeatInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            FordYemaDSCan.this.setmCurLamp(bydata[3] & 15);
                            Intent intent = new Intent(EventUtils.MCU_CAR_LAMP_INFO);
                            intent.putExtra(EventUtils.MCU_CAR_LAMP_DATA_INFO, bydata);
                            FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            FordYemaDSCan.mSeatData[0] = (byte) (bydata[4] & 15);
                            FordYemaDSCan.mSeatData[1] = (byte) ((bydata[5] >> 4) & 15);
                            FordYemaDSCan.mSeatData[2] = (byte) (bydata[5] & 15);
                            FordYemaDSCan.mSeatData[3] = 0;
                            FordYemaDSCan.mSeatData[4] = 0;
                            FordYemaDSCan.mSeatData[5] = (byte) ((bydata[4] >> 6) & 3);
                            FordYemaDSCan.mSeatData[6] = (byte) ((bydata[4] >> 4) & 3);
                            FordYemaDSCan.mSeatData[7] = (byte) (bydata[6] & 15);
                            FordYemaDSCan.mSeatData[8] = (byte) ((bydata[7] >> 4) & 15);
                            FordYemaDSCan.mSeatData[9] = (byte) (bydata[7] & 15);
                            FordYemaDSCan.mSeatData[10] = 0;
                            FordYemaDSCan.mSeatData[11] = 0;
                            FordYemaDSCan.mSeatData[12] = (byte) ((bydata[6] >> 6) & 3);
                            FordYemaDSCan.mSeatData[13] = (byte) ((bydata[6] >> 4) & 3);
                            Intent intent2 = new Intent("com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT");
                            intent2.putExtra("CAN_SEAT_DATA", FordYemaDSCan.mSeatData);
                            FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            if (bydata.length > 11) {
                                FordYemaDSCan.m_stBasicInfo.bTREBLE = (bydata[8] >> 4) & 15;
                                FordYemaDSCan.m_stBasicInfo.bMIDDLE = bydata[8] & 15;
                                FordYemaDSCan.m_stBasicInfo.bBASS = bydata[9] & 15;
                                FordYemaDSCan.m_stBasicInfo.bFAD = (bydata[10] >> 4) & 15;
                                FordYemaDSCan.m_stBasicInfo.bBAL = bydata[10] & 15;
                                FordYemaDSCan.m_stBasicInfo.bSpeedCompensatedVolume = 3 & (bydata[11] >> 6);
                                FordYemaDSCan.m_stBasicInfo.bSoundMode = bydata[11] & 1;
                                FordYemaDSCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            }
                            if (bydata.length > 12) {
                                FordYemaDSCan.m_stBasicInfo.iAMbientLight = bydata[12] & 255;
                                FordYemaDSCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(FordYemaDSCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & SupportMenu.USER_MASK;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = (SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / EventUtils.CARTYPE_FORD_S_MAX;
                            } else {
                                iBIT_ON = BaseCan.BIT_ON(i / EventUtils.CARTYPE_FORD_S_MAX, 7);
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    BaseCan.sendBroadcastCanDataExtra(FordYemaDSCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(FordYemaDSCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0) {
                                    BaseCan.m_stBackRadarInfo[i] = -96;
                                } else {
                                    BaseCan.m_stBackRadarInfo[i] = (byte) (b * 5);
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(FordYemaDSCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    Log.i(FordYemaDSCan.TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bArr));
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(FordYemaDSCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0) {
                                    BaseCan.m_stHeadRadarInfo[i] = -96;
                                } else {
                                    BaseCan.m_stHeadRadarInfo[i] = (byte) (b * 5);
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(FordYemaDSCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanSpeedInfoCmd(byte[] bydata) {
                            FordYemaDSCan.this.iCarSpeed = ((bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) / 100;
                            byte[] bArr = {(byte) FordYemaDSCan.this.iCarSpeed, FordYemaDSCan.this.byEngineSpeedH, FordYemaDSCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(FordYemaDSCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(FordYemaDSCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                            if (BaseCan.mApp.getmCustomerType() == 53 || FordYemaDSCan.this.isLunarSetting()) {
                                                BaseCan.g_byKeyVal = 116;
                                            } else {
                                                BaseCan.g_byKeyVal = 17;
                                            }
                                        } else if (BaseCan.iCanCar_button == 19) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 20) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 14) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 15) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 16) {
                                            BaseCan.g_byKeyVal = 24;
                                        } else if (BaseCan.iCanCar_button == 17) {
                                            BaseCan.g_byKeyVal = 27;
                                        } else if (BaseCan.iCanCar_button == 18 || BaseCan.iCanCar_button == 98) {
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
                            Log.i(FordYemaDSCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                FordYemaDSCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(FordYemaDSCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            if ((bydata[3] & 4) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 2);
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2);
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
                            Log.e(FordYemaDSCan.TAG, "OnHandleCanBasicStatusCmd: bydata[7] = " + ((int) bydata[7]));
                            String str = "";
                            if (bydata[7] >= 0) {
                                switch (bydata[7]) {
                                    case 1:
                                        str = "N";
                                        break;
                                    case 2:
                                        str = "NE";
                                        break;
                                    case 3:
                                        str = "E";
                                        break;
                                    case 4:
                                        str = "SE";
                                        break;
                                    case 5:
                                        str = "W";
                                        break;
                                    case 6:
                                        str = "NW";
                                        break;
                                    case 7:
                                        str = "S";
                                        break;
                                    case 8:
                                        str = "SW";
                                        break;
                                }
                            }
                            Intent intent = new Intent(EventUtils.STATUS_DIRECTION);
                            intent.putExtra(EventUtils.KEY_DIRECTION, str);
                            FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent2 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent2.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                            Intent intent3 = new Intent(EventUtils.ZXW_ACTION_XP_F150_CAM_ZOOM_EVT);
                            intent3.putExtra(EventUtils.ZXW_ACTION_XP_F150_CAM_ZOOM_EVT_DATA, bydata);
                            FordYemaDSCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                        }

                        public void OnHandleCanRadarInfoCmd(byte[] bydata) {
                            byte b = bydata[3];
                            byte b2 = bydata[3];
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            Log.i(FordYemaDSCan.TAG, "OnHandleCanVersionCmd: " + EventUtils.bytesToHexString(bydata));
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(FordYemaDSCan.TAG, "strCanVer: " + str);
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
        int i2 = ((bydata[2] & 240) >> 4) & 255;
        this.mCarAirState.bFunDirectHead = false;
        this.mCarAirState.bFunDirectLevel = false;
        this.mCarAirState.bFunDirectFoot = false;
        switch (i2) {
            case 1:
                this.mCarAirState.bFunDirectLevel = true;
                break;
            case 2:
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = true;
                break;
            case 3:
                this.mCarAirState.bFunDirectFoot = true;
                break;
            case 4:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectFoot = true;
                break;
            case 5:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = true;
                break;
            case 6:
                this.mCarAirState.bFunDirectHead = true;
                break;
            case 7:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = true;
                break;
        }
        int i3 = bydata[0] & 255;
        if (!z || i3 < 16 || i3 == 255) {
            string = "";
        } else if (i3 == 16) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (i3 == 80) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i4 = i3 * 5;
            string = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
        }
        this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempTextF150_siyi(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        int i5 = bydata[1] & 255;
        if (!z || i5 < 16 || i5 == 255) {
            string2 = "";
        } else if (i5 == 16) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i5 == 80) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i6 = i5 * 5;
            string2 = Integer.toString(i6 / 10) + "." + Integer.toString(i6 % 10) + "°C";
        }
        this.mCarAirState.m_byRighTemp = EventUtils.LoadTempTextF150_siyi(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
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
            this.mCarAirState.bDualOn = z2;
        } else {
            this.mCarAirState.bDualOn = true;
        }
        if (mApp.getmCustomerType() == 53 && (this.mCarType == 161 || this.mCarType == 45 || this.mCarType == 208)) {
            this.mCarAirState.bDualHide = true;
        }
        if ((16 & bydata[4]) > 0) {
            this.mCarAirState.bAcMax = true;
            z3 = false;
        } else {
            z3 = false;
            this.mCarAirState.bAcMax = false;
        }
        if ((bydata[4] & 128) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = z3;
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = z3;
        }
        int i7 = bydata[5] & 3;
        if (i7 == 1) {
            this.mCarAirState.bOutCircleOn = true;
        } else if (i7 != 2 && i7 == 3) {
            this.mCarAirState.bOutCircleOn = z3;
        } else {
            this.mCarAirState.bOutCircleOn = z3;
        }
        if ((bydata[5] & 8) > 0) {
            this.mCarAirState.bRearLock = true;
        } else {
            this.mCarAirState.bRearLock = z3;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        Log.i(TAG, "refreshVWAirInfor end == " + EventUtils.bytesToHexString(bydata));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshVWAirRearInfor(byte[] bydata) {
        boolean z;
        String string;
        if (bydata == null || bydata.length < 5) {
            return;
        }
        Log.i(TAG, "refreshVWAirRearInfor == " + EventUtils.bytesToHexString(bydata));
        int i = bydata[2] & 15;
        if (i >= 0 && i <= 7) {
            this.mCarAirState.byRearFunStrength = i;
        }
        if (i > 0) {
            this.mCarAirState.bRearAirOn = true;
            z = true;
        } else {
            this.mCarAirState.bRearAirOn = false;
            z = false;
        }
        int i2 = ((bydata[2] & 240) >> 4) & 255;
        this.mCarAirState.bRearFunDirectHead = false;
        this.mCarAirState.bRearFunDirectLevel = false;
        this.mCarAirState.bRearFunDirectFoot = false;
        if (i2 == 1) {
            this.mCarAirState.bRearFunDirectLevel = true;
        } else if (i2 == 2) {
            this.mCarAirState.bRearFunDirectLevel = true;
            this.mCarAirState.bRearFunDirectFoot = true;
        } else if (i2 == 3) {
            this.mCarAirState.bRearFunDirectFoot = true;
        }
        int i3 = bydata[0] & 255;
        if (!z || i3 < 16 || i3 == 255) {
            string = "";
        } else if (i3 == 16) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (i3 == 80) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i4 = i3 * 5;
            string = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
        }
        this.mCarAirState.m_byRearLeftTemp = EventUtils.LoadTempTextF150_siyi(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        int i5 = bydata[1] & 255;
        if (z && i5 >= 16 && i5 != 255) {
            if (i5 == 16) {
                this.mContext.getString(R.string.lbl_lo);
            } else if (i5 == 80) {
                this.mContext.getString(R.string.lbl_hi);
            } else {
                int i6 = i5 * 5;
                String str = Integer.toString(i6 / 10) + "." + Integer.toString(i6 % 10) + "°C";
            }
        }
        if ((bydata[4] & 1) > 0) {
            this.mCarAirState.bRearAutoOn = true;
        } else {
            this.mCarAirState.bRearAutoOn = false;
        }
    }

    class FordTaurusClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            return false;
        }

        FordTaurusClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (FordYemaDSCan.this.mBtnDelLongClick != null) {
                    FordYemaDSCan.this.mBtnDelLongClick.exitThread();
                    FordYemaDSCan.this.mBtnDelLongClick = null;
                }
                FordYemaDSCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                FordYemaDSCan.this.mBtnDelLongClick.setView(v, this, this);
                FordYemaDSCan.this.mBtnDelLongClick.start();
                FordYemaDSCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (FordYemaDSCan.this.mBtnDelLongClick != null) {
                return FordYemaDSCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            int i;
            Log.i(FordYemaDSCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 2);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 4);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 23);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 3);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 24);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (FordYemaDSCan.this.mlytHighLanderRearAir != null) {
                        if (FordYemaDSCan.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            FordYemaDSCan.this.WgtSetShowHide(R.id.btnRearAir, false);
                            FordYemaDSCan.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                            FordYemaDSCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            FordYemaDSCan.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            FordYemaDSCan.this.WgtSetShowHide(R.id.btnRearAir, true);
                            FordYemaDSCan.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                            FordYemaDSCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            FordYemaDSCan.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 32);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 5);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    if ((FordYemaDSCan.this.mAirSupplierID == 12 || FordYemaDSCan.this.mAirSupplierID == 26) && FordYemaDSCan.this.mCarYear == 2) {
                        int i2 = FordYemaDSCan.this.mCarAirState.byFunStrength + 1;
                        FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_HI, i2 <= 7 ? i2 : 7);
                    } else {
                        FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 40);
                    }
                    FordYemaDSCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 34);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 33);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    if ((FordYemaDSCan.this.mAirSupplierID == 12 || FordYemaDSCan.this.mAirSupplierID == 26) && FordYemaDSCan.this.mCarYear == 2) {
                        int i3 = FordYemaDSCan.this.mCarAirState.byFunStrength - 1;
                        FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_HI, i3 >= 0 ? i3 : 0);
                    } else {
                        FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 39);
                    }
                    FordYemaDSCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 36);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 35);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    if ((FordYemaDSCan.this.mAirSupplierID == 12 || FordYemaDSCan.this.mAirSupplierID == 26) && FordYemaDSCan.this.mCarYear == 2) {
                        int i4 = FordYemaDSCan.this.mCarAirState.byLeftColdLevel + 1;
                        i = i4 <= 3 ? i4 : 0;
                        FordYemaDSCan fordYemaDSCan = FordYemaDSCan.this;
                        fordYemaDSCan.setSeatHotColdLevel(3, i, fordYemaDSCan.mCarAirState.byRightColdLevel);
                    } else {
                        FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 44);
                    }
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                case R.id.imgLeftSeatHot /* -1609953803 */:
                    if ((FordYemaDSCan.this.mAirSupplierID == 12 || FordYemaDSCan.this.mAirSupplierID == 26) && FordYemaDSCan.this.mCarYear == 2) {
                        int i5 = FordYemaDSCan.this.mCarAirState.bLeftSeatHotLevel + 1;
                        i = i5 <= 3 ? i5 : 0;
                        FordYemaDSCan fordYemaDSCan2 = FordYemaDSCan.this;
                        fordYemaDSCan2.setSeatHotColdLevel(1, i, fordYemaDSCan2.mCarAirState.bRightSeatHotLevel);
                    } else {
                        FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 43);
                    }
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 7);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 6);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 22);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 21);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 20);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 19);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 17);
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 18);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 38);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    Log.i(FordYemaDSCan.TAG, "onClick: btnRightAirSub  " + FordYemaDSCan.this.mIsManualAir);
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 37);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    if ((FordYemaDSCan.this.mAirSupplierID == 12 || FordYemaDSCan.this.mAirSupplierID == 26) && FordYemaDSCan.this.mCarYear == 2) {
                        int i6 = FordYemaDSCan.this.mCarAirState.byRightColdLevel + 1;
                        i = i6 <= 3 ? i6 : 0;
                        FordYemaDSCan fordYemaDSCan3 = FordYemaDSCan.this;
                        fordYemaDSCan3.setSeatHotColdLevel(4, fordYemaDSCan3.mCarAirState.byLeftColdLevel, i);
                    } else {
                        FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 46);
                    }
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                case R.id.imgRightSeatHot /* -1609953762 */:
                    if ((FordYemaDSCan.this.mAirSupplierID == 12 || FordYemaDSCan.this.mAirSupplierID == 26) && FordYemaDSCan.this.mCarYear == 2) {
                        int i7 = FordYemaDSCan.this.mCarAirState.bRightSeatHotLevel + 1;
                        i = i7 <= 3 ? i7 : 0;
                        FordYemaDSCan fordYemaDSCan4 = FordYemaDSCan.this;
                        fordYemaDSCan4.setSeatHotColdLevel(2, fordYemaDSCan4.mCarAirState.bLeftSeatHotLevel, i);
                    } else {
                        FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 45);
                    }
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    FordYemaDSCan.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 42);
                    break;
            }
        }
    }

    void sendVWAirKey(int key, int key1) {
        byte[] bArr = {-58, 2, 0, 0};
        bArr[2] = (byte) key;
        bArr[3] = (byte) key1;
        SendCmdLstToCanbus(bArr);
    }

    public void setSeatHotColdLevel(int iSeat, int iLSeatLevel, int iRSeatLevel) {
        int iBIT_ON = 0;
        if (iSeat == 1) {
            if (this.mCarAirState.byRightColdLevel > 0) {
                iBIT_ON = BIT_ON(0, 7);
                iRSeatLevel = this.mCarAirState.byRightColdLevel;
            } else {
                iRSeatLevel = this.mCarAirState.bRightSeatHotLevel;
            }
        } else if (iSeat == 2) {
            if (this.mCarAirState.byLeftColdLevel > 0) {
                iBIT_ON = BIT_ON(0, 6);
                iLSeatLevel = this.mCarAirState.byLeftColdLevel;
            } else {
                iLSeatLevel = this.mCarAirState.bLeftSeatHotLevel;
            }
        } else if (iSeat == 3) {
            iBIT_ON = BIT_ON(0, 6);
            if (this.mCarAirState.byRightColdLevel > 0) {
                iBIT_ON = BIT_ON(iBIT_ON, 7);
                iRSeatLevel = this.mCarAirState.byRightColdLevel;
            } else {
                iRSeatLevel = this.mCarAirState.bRightSeatHotLevel;
            }
        } else if (iSeat == 4) {
            iBIT_ON = BIT_ON(0, 7);
            if (this.mCarAirState.byLeftColdLevel > 0) {
                iBIT_ON = BIT_ON(iBIT_ON, 6);
                iLSeatLevel = this.mCarAirState.byLeftColdLevel;
            } else {
                iLSeatLevel = this.mCarAirState.bLeftSeatHotLevel;
            }
        }
        Log.i(TAG, "iSeat = " + iSeat + ", iLSeatLevel = " + iLSeatLevel + ", iRSeatLevel = " + iRSeatLevel);
        Log.i(TAG, "iSeatStatus = 0x" + Integer.toHexString(iBIT_ON));
        int i = (iRSeatLevel << 2) | iBIT_ON | iLSeatLevel;
        Log.i(TAG, "iSeatData = 0x" + Integer.toHexString(i));
        sendVWAirKey(EventUtils.CARTYPE_Badao_HI_Old, i);
    }

    class CYTVWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        CYTVWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (FordYemaDSCan.this.mBtnDelLongClick != null) {
                    FordYemaDSCan.this.mBtnDelLongClick.exitThread();
                    FordYemaDSCan.this.mBtnDelLongClick = null;
                }
                FordYemaDSCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                FordYemaDSCan.this.mBtnDelLongClick.setView(v, this, this);
                FordYemaDSCan.this.mBtnDelLongClick.start();
                FordYemaDSCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (FordYemaDSCan.this.mBtnDelLongClick != null) {
                return FordYemaDSCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(FordYemaDSCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    FordYemaDSCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    FordYemaDSCan.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    FordYemaDSCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    FordYemaDSCan.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    FordYemaDSCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (FordYemaDSCan.this.mlytHighLanderRearAir != null) {
                        if (FordYemaDSCan.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            FordYemaDSCan.this.WgtSetShowHide(R.id.btnRearAir, false);
                            FordYemaDSCan.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                            FordYemaDSCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            FordYemaDSCan.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            FordYemaDSCan.this.WgtSetShowHide(R.id.btnRearAir, true);
                            FordYemaDSCan.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                            FordYemaDSCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            FordYemaDSCan.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    FordYemaDSCan.this.sendVWAirKey(3);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    FordYemaDSCan.this.sendVWAirKey(38);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    FordYemaDSCan.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    FordYemaDSCan.this.sendVWAirKey(31);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    FordYemaDSCan.this.sendVWAirKey(29);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    FordYemaDSCan.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    FordYemaDSCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    FordYemaDSCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    FordYemaDSCan.this.sendVWAirKey(45);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                case R.id.imgLeftSeatHot /* -1609953803 */:
                    FordYemaDSCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    FordYemaDSCan.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    FordYemaDSCan.this.sendVWAirKey(4);
                    break;
                case R.id.btnRearAuto /* -1609954536 */:
                    FordYemaDSCan.this.sendVWAirKey(58);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    if (FordYemaDSCan.this.mCarType == 161 || FordYemaDSCan.this.mCarType == 162 || FordYemaDSCan.this.mCarType == 208 || FordYemaDSCan.this.mCarType == 209) {
                        FordYemaDSCan.this.sendVWAirKey(51);
                    } else {
                        FordYemaDSCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 22});
                    }
                    break;
                case R.id.btnRearFanDown /* -1609954530 */:
                    FordYemaDSCan.this.sendVWAirKey(57);
                    break;
                case R.id.btnRearFanMid /* -1609954529 */:
                    FordYemaDSCan.this.sendVWAirKey(56);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    if (FordYemaDSCan.this.mCarType == 161 || FordYemaDSCan.this.mCarType == 162 || FordYemaDSCan.this.mCarType == 208 || FordYemaDSCan.this.mCarType == 209) {
                        FordYemaDSCan.this.sendVWAirKey(52);
                    } else {
                        FordYemaDSCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 21});
                    }
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    if (FordYemaDSCan.this.mCarType == 161 || FordYemaDSCan.this.mCarType == 162 || FordYemaDSCan.this.mCarType == 208 || FordYemaDSCan.this.mCarType == 209) {
                        FordYemaDSCan.this.sendVWAirKey(49);
                    } else {
                        FordYemaDSCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 20});
                    }
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    if (FordYemaDSCan.this.mCarType == 161 || FordYemaDSCan.this.mCarType == 162 || FordYemaDSCan.this.mCarType == 208 || FordYemaDSCan.this.mCarType == 209) {
                        FordYemaDSCan.this.sendVWAirKey(50);
                    } else {
                        FordYemaDSCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 19});
                    }
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    FordYemaDSCan.this.sendVWAirKey(37);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    if (FordYemaDSCan.this.mCarType == 161 || FordYemaDSCan.this.mCarType == 162 || FordYemaDSCan.this.mCarType == 208 || FordYemaDSCan.this.mCarType == 209) {
                        FordYemaDSCan.this.sendVWAirKey(48);
                    } else {
                        FordYemaDSCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 17});
                    }
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    if (FordYemaDSCan.this.mCarType == 161 || FordYemaDSCan.this.mCarType == 162 || FordYemaDSCan.this.mCarType == 208 || FordYemaDSCan.this.mCarType == 209) {
                        FordYemaDSCan.this.sendVWAirKey(37);
                    } else {
                        FordYemaDSCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 18});
                    }
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    FordYemaDSCan.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    FordYemaDSCan.this.sendVWAirKey(12);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    FordYemaDSCan.this.sendVWAirKey(46);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                case R.id.imgRightSeatHot /* -1609953762 */:
                    FordYemaDSCan.this.sendVWAirKey(14);
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    FordYemaDSCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 42});
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    FordYemaDSCan.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    FordYemaDSCan.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    FordYemaDSCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    FordYemaDSCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    FordYemaDSCan.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    FordYemaDSCan.this.sendVWAirKey(12);
                    break;
            }
            return false;
        }
    }

    void sendVWAirKey(int key) {
        Log.i(TAG, "sendVWAirKey == " + key);
        if (Build.VERSION.SDK_INT >= 25) {
            sendYemaAirKey(key);
            return;
        }
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.VW_KEY_DATA, key);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendYemaAirKey(int key) {
        byte[] bArr = new byte[8];
        bArr[0] = 48;
        bArr[1] = 51;
        bArr[2] = 5;
        bArr[3] = (byte) (key & 255);
        bArr[4] = (byte) (this.mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        if (this.mCarType == 162 || this.mCarType == 161 || this.mCarType == 208 || this.mCarType == 209) {
            int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_BAG_LIGHT_KEY, 1);
            if (recordInteger == 1) {
                bArr[5] = 16;
            } else if (recordInteger == 2) {
                bArr[5] = 32;
            } else {
                bArr[5] = 0;
            }
        } else {
            bArr[5] = 0;
        }
        if (this.mCarType == 162 || this.mCarType == 3) {
            bArr[6] = 18;
        } else if (this.mCarType == 46) {
            if (this.bYouTai) {
                bArr[6] = 19;
            } else {
                bArr[6] = 18;
            }
        } else if (this.mCarType == 45 && this.bYouTai) {
            bArr[6] = 20;
        } else if (this.mCarType == 209) {
            bArr[6] = 2;
        } else if (this.mCarType == 208) {
            bArr[6] = 1;
        } else {
            bArr[6] = 17;
        }
        bArr[7] = -86;
        this.mVWAirkeyState = !this.mVWAirkeyState;
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                mApp.getEvtService().sendCanbusData(bArr);
                SystemClock.sleep(5L);
                mApp.getEvtService().sendCanbusData(bArr);
                SystemClock.sleep(5L);
                mApp.getEvtService().sendCanbusData(bArr);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        Log.i(TAG, "sendYemaAirKey: " + EventUtils.bytesToHexString(bArr));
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

    public static int getmCurLamp() {
        return mCurLamp;
    }

    public void setmCurLamp(int mCurLamp2) {
        mCurLamp = mCurLamp2;
    }

    public static byte[] getmSeatData() {
        return mSeatData;
    }

    public static stBasicInfo GetstBasicInfoInfo() {
        return m_stBasicInfo;
    }

    public void OnStartActivity() {
        if (this.mCarType == 162 || this.mCarType == 161 || this.mCarType == 3 || this.mCarType == 4 || this.mCarType == 45 || this.mCarType == 46 || this.mCarType == 208 || this.mCarType == 209) {
            EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.F150_CONSOLE_CLASS_NAME);
        }
    }
}
