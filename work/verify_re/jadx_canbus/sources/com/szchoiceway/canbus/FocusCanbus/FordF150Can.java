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
import com.szchoiceway.view.DayNightImageButton;
import com.szchoiceway.view.GPSMonitor;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class FordF150Can extends BaseCan {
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
    private static final int MSG_REFRESH_COMPASS = 4167;
    private static final String TAG = "FordF150Can";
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
    private int iManIconNumber;
    private int iRightTempVal;
    private CYTVWClickEvent mCytVWClickEvt;
    private FordTaurusClickEvent mFordTaurusClickEvt;
    private GPSMonitor mGPSMonitor;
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

    static /* synthetic */ int access$1708(FordF150Can fordF150Can) {
        int i = fordF150Can.iLeftTempVal;
        fordF150Can.iLeftTempVal = i + 1;
        return i;
    }

    static /* synthetic */ int access$1710(FordF150Can fordF150Can) {
        int i = fordF150Can.iLeftTempVal;
        fordF150Can.iLeftTempVal = i - 1;
        return i;
    }

    static /* synthetic */ int access$1808(FordF150Can fordF150Can) {
        int i = fordF150Can.iRightTempVal;
        fordF150Can.iRightTempVal = i + 1;
        return i;
    }

    static /* synthetic */ int access$1810(FordF150Can fordF150Can) {
        int i = fordF150Can.iRightTempVal;
        fordF150Can.iRightTempVal = i - 1;
        return i;
    }

    public FordF150Can(Context context) {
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
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FordF150Can.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                boolean z;
                int i = msg.what;
                if (i == 4096) {
                    byte[] bArr = (byte[]) msg.obj;
                    if (bArr != null) {
                        ArrayCopyUtil.arraycopy(bArr, 0, FordF150Can.mAirVWData, 0, 6);
                        if (FordF150Can.this.mCarType == 45 || FordF150Can.this.mCarType == 46) {
                            if (FordF150Can.this.mCarType == 45) {
                                if ((bArr[5] & 32) > 0) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                    BaseCan.g_byKeyVal = 16;
                                } else {
                                    BaseCan.receive_can_key_time = 0;
                                    if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    }
                                    if (BaseCan.iCAN_RECE_BUTTON_FLAG == 0 && BaseCan.g_byKeyVal != 0) {
                                        Log.i(FordF150Can.TAG, "Yema Can key Num release == " + BaseCan.g_byKeyVal);
                                        if (BaseCan.mApp != null) {
                                            FordF150Can fordF150Can = FordF150Can.this;
                                            fordF150Can.sendBroadcastCanKeyExtra(fordF150Can.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                        }
                                        BaseCan.g_byKeyVal = 0;
                                    }
                                }
                            }
                            for (int i2 = 0; i2 < 6; i2++) {
                                if (i2 == 5 && ((FordF150Can.mAirVWData[i2] & 32) >> 5) == 1) {
                                    FordF150Can.mAirVWData[5] = (byte) (FordF150Can.mAirVWData[5] ^ 32);
                                }
                            }
                        }
                        if (Arrays.equals(FordF150Can.mAirVWData, FordF150Can.mAirVWDataold)) {
                            z = false;
                        } else {
                            ArrayCopyUtil.arraycopy(FordF150Can.mAirVWData, 0, FordF150Can.mAirVWDataold, 0, 6);
                            z = true;
                        }
                        if (z) {
                            if (FordF150Can.this.mCustomerType == 53 && (FordF150Can.this.mCarType == 45 || FordF150Can.this.mCarType == 46 || FordF150Can.this.mCarType == 162 || FordF150Can.this.mCarType == 161 || FordF150Can.this.mCarType == 208 || FordF150Can.this.mCarType == 209)) {
                                if (FordF150Can.bFirstRecVWAir) {
                                    boolean unused = FordF150Can.bFirstRecVWAir = false;
                                } else if ((bArr[4] & 1) <= 0 && AirUIRefreshModel.getInstance().onCarAirChangeShowSiyi(FordF150Can.this.mCarAirState, FordF150Can.this.mCustomerType, FordF150Can.this.mCarType, FordF150Can.this.mAirSupplierID, FordF150Can.this.mWidthPixels, FordF150Can.this.mHeightPixels)) {
                                    int delayTimeOut = FordF150Can.this.getDelayTimeOut();
                                    Log.i(FordF150Can.TAG, "iDelayTime: " + delayTimeOut);
                                    if (delayTimeOut != 0) {
                                        FordF150Can.this.mHandler.sendEmptyMessage(4099);
                                    }
                                }
                            }
                            FordF150Can.this.refreshVWAirInfor(bArr);
                            FordF150Can.this.refreshCarAirInfo();
                            return;
                        }
                        return;
                    }
                    FordF150Can.this.refreshCarAirInfo();
                    return;
                }
                if (i == 4099) {
                    FordF150Can.this.showCarAirWnd();
                    return;
                }
                if (i == FordF150Can.MSG_REFRESH_COMPASS) {
                    double dDoubleValue = ((Double) msg.obj).doubleValue();
                    byte[] bArr2 = {-55, 2, -80, 0};
                    if (dDoubleValue <= 15.0d || dDoubleValue >= 345.0d) {
                        bArr2[2] = 0;
                    } else if (dDoubleValue > 15.0d && dDoubleValue < 75.0d) {
                        bArr2[2] = 8;
                    } else if (dDoubleValue >= 75.0d && dDoubleValue <= 105.0d) {
                        bArr2[2] = 16;
                    } else if (dDoubleValue > 105.0d && dDoubleValue < 165.0d) {
                        bArr2[2] = 24;
                    } else if (dDoubleValue >= 165.0d && dDoubleValue <= 195.0d) {
                        bArr2[2] = 32;
                    } else if (dDoubleValue > 195.0d && dDoubleValue < 255.0d) {
                        bArr2[2] = 40;
                    } else if (dDoubleValue >= 255.0d && dDoubleValue <= 285.0d) {
                        bArr2[2] = 48;
                    } else if (dDoubleValue <= 285.0d || dDoubleValue >= 345.0d) {
                        bArr2[2] = 64;
                    } else {
                        bArr2[2] = 56;
                    }
                    FordF150Can.this.SendCmdLstToCanbus(bArr2);
                    removeMessages(FordF150Can.MSG_REFRESH_COMPASS);
                    Message messageObtainMessage = obtainMessage();
                    messageObtainMessage.what = FordF150Can.MSG_REFRESH_COMPASS;
                    messageObtainMessage.obj = Double.valueOf(dDoubleValue);
                    sendMessageDelayed(messageObtainMessage, 2000L);
                    return;
                }
                if (i == FordF150Can.WHAT_REQUEST_SPEED_INFO_EVT) {
                    FordF150Can.this.sendQToCan((byte) 22, (byte) 0);
                    FordF150Can.this.mHandler.removeMessages(FordF150Can.WHAT_REQUEST_SPEED_INFO_EVT);
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    FordF150Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    FordF150Can.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i == FordF150Can.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    if (FordF150Can.this.mAirSupplierID != 12) {
                        FordF150Can.this.sendVWAirKey(7);
                    }
                    FordF150Can.this.sendQToCan((byte) 48, (byte) 0);
                    if (FordF150Can.this.mAirSupplierID == 12) {
                        FordF150Can.this.sendQToCan((byte) 36, (byte) 0);
                    }
                    FordF150Can.this.mHandler.removeMessages(FordF150Can.WHAT_SEND_CAN_SYS_TIME_EVT);
                    FordF150Can.this.mHandler.sendEmptyMessageDelayed(FordF150Can.WHAT_SEND_CAN_SYS_TIME_EVT, 10000L);
                    if (FordF150Can.this.bFirstPowerOn) {
                        FordF150Can.this.bFirstPowerOn = false;
                        FordF150Can.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                        FordF150Can.this.sendQToCan((byte) 22, (byte) 0);
                        FordF150Can.this.sendQToCan((byte) 34, (byte) 0);
                        FordF150Can.this.sendQToCan((byte) 35, (byte) 0);
                        FordF150Can.this.sendQToCan((byte) 41, (byte) 0);
                        FordF150Can.this.sendQToCan((byte) 48, (byte) 0);
                        FordF150Can.this.sendQToCan((byte) 36, (byte) 0);
                        FordF150Can.this.sendQToCan((byte) 72, (byte) 0);
                        FordF150Can.this.sendQToCan((byte) 73, (byte) 0);
                        FordF150Can.this.sendQToCan((byte) 96, (byte) 0);
                        return;
                    }
                    return;
                }
                if (i == FordF150Can.WHAT_CAN_CAR_CONSOLE_EVT) {
                    FordF150Can.this.OnStartActivity();
                    return;
                }
                if (i == 4152) {
                    byte[] bArr3 = (byte[]) msg.obj;
                    if (bArr3 == null) {
                        return;
                    }
                    FordF150Can.this.refreshVWAirRearInfor(bArr3);
                    FordF150Can.this.refreshCarAirInfo();
                    return;
                }
                if (i != FordF150Can.WHAT_REQUEST_SPEED_ENGINH_INFO_EVT) {
                    if (i != FordF150Can.WHAT_REFRESH_XP_AIR) {
                        return;
                    }
                    FordF150Can.this.refreshCarAirInfo();
                    return;
                }
                FordF150Can.this.sendQToCan((byte) 65, (byte) 2);
                FordF150Can.this.sendQToCan((byte) 65, (byte) 3);
                int recordInteger = FordF150Can.this.mProvider.getRecordInteger("Sys_CarInfor_ID", 0);
                int recordInteger2 = FordF150Can.this.mProvider.getRecordInteger("Sys_CarType", 0);
                if (FordF150Can.this.mCarType != recordInteger2 || FordF150Can.this.mCarYear != recordInteger) {
                    FordF150Can.this.mCarYear = recordInteger;
                    FordF150Can.this.mCarType = recordInteger2;
                    if (recordInteger == 2) {
                        if (FordF150Can.this.mCarType == 162) {
                            FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_Badao_HI_HI, 30);
                        } else if (FordF150Can.this.mCarType == 161) {
                            FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_OLD_HUANGGUAN_LO, 0);
                        }
                    }
                }
                FordF150Can.this.mHandler.removeMessages(FordF150Can.WHAT_REQUEST_SPEED_ENGINH_INFO_EVT);
            }
        };
        this.iManIconNumber = 0;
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
        Log.i(TAG, "***FordF150Can****");
        GPSMonitors gPSMonitors = new GPSMonitors();
        this.mGPSMonitor = gPSMonitors;
        gPSMonitors.GPSMonitor(this.mContext);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.unregisterReceiver();
        }
        GPSMonitor gPSMonitor = this.mGPSMonitor;
        if (gPSMonitor != null) {
            gPSMonitor.releaseGPSResource();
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
            this.bFirstPowerOn = true;
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 500L);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (v.getId() == R.id.vwTouchHook) {
            if (this.mCustomerType == 53) {
                setAirDelayTimeOut();
            } else {
                this.mBaseHandler.removeMessages(4097);
                this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
            }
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
        if (this.mCarType == 161 || this.mCarType == 4 || this.mCarType == 237 || this.mCarType == 208) {
            if (mApp.getmCustomerType() == 53) {
                Log.i(TAG, "initCarAirWnd: mbChangeAirUI" + this.mbChangeAirUI);
                if (this.mUINumber == 137) {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_hi_siyi_ui4);
                } else {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_hi_siyi);
                }
            } else if (this.mbChangeAirUI) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_lo_lo);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_lo);
            }
        } else if (this.mCarType == 229 || this.mCarType == 229) {
            if (mApp.getmCustomerType() == 53) {
                if (this.mUINumber == 137) {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_hi_siyi_ui4);
                } else {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_hi_siyi);
                }
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_ford_everest_hi_lo);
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
        } else if (this.mCustomerType == 5) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_main_ford_everest_hi_lo);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_main_hi_mkc);
        }
        initView();
    }

    public void initView() {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        View viewFindViewById4;
        if (this.mCarAirView == null) {
            return;
        }
        this.mlytHighLanderRearAir = this.mCarAirView.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnManIcon, R.id.btnExitRearAir, R.id.btnRearAir, R.id.btnAQS, R.id.btnRearRearLock, R.id.btnRearLock, R.id.btnWheelHot, R.id.btnRearPower, R.id.btnRearAuto, R.id.btnRearFanMid, R.id.btnRearFanDown, R.id.imgLeftSeatHot, R.id.imgRightSeatHot, R.id.btnFWndFront};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 29; i++) {
            View viewFindViewById5 = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById5 != null) {
                if (this.mAirSupplierID == 12) {
                    viewFindViewById5.setOnClickListener(this.mFordTaurusClickEvt);
                } else {
                    viewFindViewById5.setOnClickListener(this.mCytVWClickEvt);
                }
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById6 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById6 != null) {
                if (this.mAirSupplierID == 12) {
                    viewFindViewById6.setOnClickListener(this.mFordTaurusClickEvt);
                } else {
                    viewFindViewById6.setOnClickListener(this.mCytVWClickEvt);
                }
            }
        }
        View viewFindViewById7 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById7 != null) {
            viewFindViewById7.setVisibility(0);
            viewFindViewById7.setOnTouchListener(this);
        }
        View viewFindViewById8 = this.mCarAirView.findViewById(R.id.btnRearAir);
        if (this.mShowRearAir) {
            if (viewFindViewById8 != null) {
                viewFindViewById8.setVisibility(0);
            }
            WgtSetShowHide(R.id.btnRearAir, true);
            WgtSetShowHide(R.id.tvFrontSeatControl, true);
            WgtSetShowHide(R.id.layout_FrontClimate, true);
            WgtSetShowHide(R.id.layout_RearClimate, true);
        }
        if ((this.mCarType == 161 || this.mCarType == 237 || this.mCarType == 208) && (viewFindViewById = this.mCarAirView.findViewById(R.id.btnRearAuto)) != null) {
            viewFindViewById.setVisibility(4);
        }
        if (mApp.getmCustomerType() != 53 || this.mProvider == null) {
            return;
        }
        View viewFindViewById9 = this.mCarAirView.findViewById(R.id.btnWheelHot);
        View viewFindViewById10 = this.mCarAirView.findViewById(R.id.btnLeftSeatHot);
        View viewFindViewById11 = this.mCarAirView.findViewById(R.id.btnLeftSeatCold);
        View viewFindViewById12 = this.mCarAirView.findViewById(R.id.btnRightSeatHot);
        View viewFindViewById13 = this.mCarAirView.findViewById(R.id.btnRightSeatCold);
        boolean recordBoolean = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_WHEEL_HOT_KEY, false);
        boolean recordBoolean2 = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_HOT_KEY, false);
        boolean recordBoolean3 = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_COLD_KEY, false);
        if (viewFindViewById9 != null) {
            viewFindViewById9.setVisibility(recordBoolean ? 0 : 4);
        }
        if (viewFindViewById10 != null) {
            viewFindViewById10.setVisibility(recordBoolean2 ? 0 : 8);
        }
        if (viewFindViewById12 != null) {
            viewFindViewById12.setVisibility(recordBoolean2 ? 0 : 8);
        }
        if (viewFindViewById11 != null) {
            viewFindViewById11.setVisibility(recordBoolean3 ? 0 : 8);
        }
        if (viewFindViewById13 != null) {
            viewFindViewById13.setVisibility(recordBoolean3 ? 0 : 8);
        }
        View viewFindViewById14 = this.mCarAirView.findViewById(R.id.vwLeftSeatHot);
        View viewFindViewById15 = this.mCarAirView.findViewById(R.id.vwLeftSeatCold);
        View viewFindViewById16 = this.mCarAirView.findViewById(R.id.vwRightSeatHot);
        View viewFindViewById17 = this.mCarAirView.findViewById(R.id.vwRightSeatCold);
        if (viewFindViewById14 != null) {
            viewFindViewById14.setVisibility(recordBoolean2 ? 0 : 8);
        }
        if (viewFindViewById16 != null) {
            viewFindViewById16.setVisibility(recordBoolean2 ? 0 : 8);
        }
        if (viewFindViewById15 != null) {
            viewFindViewById15.setVisibility(recordBoolean3 ? 0 : 8);
        }
        if (viewFindViewById17 != null) {
            viewFindViewById17.setVisibility(recordBoolean3 ? 0 : 8);
        }
        if (this.mCarType == 161 && this.mCarYear == 2 && (viewFindViewById4 = this.mCarAirView.findViewById(R.id.btnAuto)) != null) {
            viewFindViewById4.setVisibility(8);
        }
        if ((this.mCarType == 161 || this.mCarType == 162) && this.mCarYear == 2 && (viewFindViewById2 = this.mCarAirView.findViewById(R.id.btnManIcon)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if ((this.mCarType == 161 || this.mCarType == 45 || this.mCarType == 237 || this.mCarType == 208) && (viewFindViewById3 = this.mCarAirView.findViewById(R.id.btnDual)) != null) {
            viewFindViewById3.setVisibility(8);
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
                Log.i(FordF150Can.TAG, "MCU_MSG_MAIL_VOL MCU_MSG_MAIL_VOL");
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS)) {
                FordF150Can.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                Log.i(FordF150Can.TAG, "onReceive MCU_CAR_CANBUS_AIR_INFO");
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra != null) {
                    FordF150Can.this.mHandler.sendMessage(FordF150Can.this.mHandler.obtainMessage(4096, byteArrayExtra));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CAN_AIR_REAR_INFO)) {
                Log.i(FordF150Can.TAG, "onReceive MCU_CAR_CAN_AIR_REAR_INFO");
                byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra2 != null) {
                    FordF150Can.this.mHandler.sendMessage(FordF150Can.this.mHandler.obtainMessage(4152, byteArrayExtra2));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                FordF150Can.this.mBaseHandler.removeMessages(4097);
                FordF150Can.this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(FordF150Can.TAG, "onReceive WHAT_SHOW_WND");
                FordF150Can.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals("android.intent.action.DATE_CHANGED")) {
                Log.i(FordF150Can.TAG, "onReceive Intent.ACTION_DATE_CHANGED");
                return;
            }
            if (action.equals("android.intent.action.TIME_SET")) {
                Log.i(FordF150Can.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT)) {
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_START)) {
                FordF150Can.this.sendQToCan((byte) 96, (byte) 0);
                return;
            }
            if (action.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                String stringExtra = intent.getStringExtra(EventUtils.SYSTEM_DIALOG_REASON_KEY);
                if (EventUtils.SYSTEM_DIALOG_REASON_HOME_KEY.equals(stringExtra) || EventUtils.SYSTEM_DIALOG_REASON_RECENT_APPS.equals(stringExtra)) {
                    Log.i(FordF150Can.TAG, EventUtils.SYSTEM_DIALOG_REASON_HOME_KEY);
                    if (FordF150Can.this.mIsCarAirShow) {
                        FordF150Can.this.mBaseHandler.removeMessages(4097);
                        FordF150Can.this.mBaseHandler.sendEmptyMessageDelayed(4097, 0L);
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
            if (imageButton instanceof DayNightImageButton) {
                ((DayNightImageButton) imageButton).onBtnSelect(this.mCarAirState.bAirOn);
            } else {
                imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
            }
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnWheelHot, this.mCarAirState.bWheelHeat);
        setAirBtnColor(R.id.btnHuafen, this.mCarAirState.bHuaFenOn);
        setAirBtnColor(R.id.btnFWndFront, this.mCarAirState.bFrontHotOn);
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
            if (imageButton2 instanceof DayNightImageButton) {
                ((DayNightImageButton) imageButton2).onBtnSelect(this.mCarAirState.bRearAirOn);
            } else {
                imageButton2.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
            }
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
        Log.i(TAG, "refreshCarAirInfo mAirSupplierID: " + this.mAirSupplierID);
        if (this.mAirSupplierID == 4 || this.mAirSupplierID == 12) {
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
            if ((this.mCarType == 162 || this.mCarType == 3 || this.mCarType == 238 || this.mCarType == 209) && horizonSeekBar != null) {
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.FordF150Can.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    FordF150Can.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FordF150Can.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                FordF150Can.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(FordF150Can.TAG, "processCmd error: " + e.toString());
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
                            Log.i(FordF150Can.TAG, "OnHandleCan360InfoCmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent(EventUtils.ZXW_ACTION_XP_F150_360_EVT);
                            intent.putExtra(EventUtils.ZXW_ACTION_XP_F150_360_EVT_DATA, bydata);
                            FordF150Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanFrontCameraCmd(byte[] bydata) {
                            Log.i(FordF150Can.TAG, "OnHandleCanFrontCameraCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 4) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                FordF150Can.m_stBasicInfo.bFrontCameraDevStatus = true;
                            } else {
                                FordF150Can.m_stBasicInfo.bFrontCameraDevStatus = false;
                            }
                            FordF150Can.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanSimple360InfoCmd(byte[] bydata) {
                            Log.i(FordF150Can.TAG, "OnHandleCanSimple360InfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (FordF150Can.this.bSimple360Switch) {
                                if ((bydata[3] & 1) > 0) {
                                    if (!FordF150Can.this.mRightLightOn) {
                                        FordF150Can.this.mRightLightOn = true;
                                        Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                        intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                        FordF150Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                    }
                                } else {
                                    FordF150Can.this.mRightLightOn = false;
                                    Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                    FordF150Can.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                }
                                Intent intent3 = new Intent(EventUtils.ZXW_ACTION_XP_F150_360_EVT);
                                intent3.putExtra(EventUtils.ZXW_ACTION_XP_F150_360_EVT_DATA, bydata);
                                FordF150Can.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:111:0x02f4  */
                        /* JADX WARN: Code duplicated, block: B:113:0x0302  */
                        public void OnHandleCanAirInfoCmd(byte[] bydata) {
                            Log.i(FordF150Can.TAG, "OnHandleCanAirInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (!(FordF150Can.this.mAirSupplierID == 4 && (FordF150Can.this.mCarType == 45 || FordF150Can.this.mCarType == 46)) && bydata.length >= 8) {
                                if (FordF150Can.this.mAirSupplierID != 4) {
                                    if ((bydata[3] & 128) > 0) {
                                        FordF150Can.this.mCarAirState.bAirOn = true;
                                    } else {
                                        FordF150Can.this.mCarAirState.bAirOn = false;
                                    }
                                    if ((bydata[3] & 64) > 0) {
                                        FordF150Can.this.mCarAirState.bAcOn = true;
                                    } else {
                                        FordF150Can.this.mCarAirState.bAcOn = false;
                                    }
                                    if ((bydata[3] & 32) > 0) {
                                        FordF150Can.this.mCarAirState.bOutCircleOn = true;
                                    } else {
                                        FordF150Can.this.mCarAirState.bOutCircleOn = false;
                                    }
                                    if ((bydata[3] & 8) > 0) {
                                        FordF150Can.this.mCarAirState.bSmallAutoOn = true;
                                    } else {
                                        FordF150Can.this.mCarAirState.bSmallAutoOn = false;
                                    }
                                    if ((bydata[3] & 4) > 0) {
                                        FordF150Can.this.mCarAirState.bDualOn = true;
                                    } else {
                                        FordF150Can.this.mCarAirState.bDualOn = false;
                                    }
                                    if (BaseCan.mApp.getmCustomerType() == 53 && (FordF150Can.this.mCarType == 161 || FordF150Can.this.mCarType == 237 || FordF150Can.this.mCarType == 45 || FordF150Can.this.mCarType == 208)) {
                                        FordF150Can.this.mCarAirState.bDualHide = true;
                                    }
                                    if ((bydata[3] & 2) > 0) {
                                        FordF150Can.this.mCarAirState.bMaxFrontOn = true;
                                    } else {
                                        FordF150Can.this.mCarAirState.bMaxFrontOn = false;
                                    }
                                    if ((bydata[3] & 1) > 0) {
                                        FordF150Can.this.mCarAirState.bRearOn = true;
                                    } else {
                                        FordF150Can.this.mCarAirState.bRearOn = false;
                                    }
                                    if ((bydata[4] & 128) > 0) {
                                        FordF150Can.this.mCarAirState.bFunDirectHead = true;
                                    } else {
                                        FordF150Can.this.mCarAirState.bFunDirectHead = false;
                                    }
                                    if ((bydata[4] & 64) > 0) {
                                        FordF150Can.this.mCarAirState.bFunDirectLevel = true;
                                    } else {
                                        FordF150Can.this.mCarAirState.bFunDirectLevel = false;
                                    }
                                    if ((bydata[4] & 32) > 0) {
                                        FordF150Can.this.mCarAirState.bFunDirectFoot = true;
                                    } else {
                                        FordF150Can.this.mCarAirState.bFunDirectFoot = false;
                                    }
                                    FordF150Can.this.mCarAirState.byFunStrength = bydata[4] & 7;
                                    if ((bydata[7] & 1) > 0) {
                                        FordF150Can.this.mCarAirState.bRearLock = true;
                                    } else {
                                        FordF150Can.this.mCarAirState.bRearLock = false;
                                    }
                                    if ((bydata[7] & 4) > 0) {
                                        FordF150Can.this.mCarAirState.bAcMax = true;
                                    } else {
                                        FordF150Can.this.mCarAirState.bAcMax = false;
                                    }
                                    if ((bydata[7] & 8) > 0) {
                                        FordF150Can.this.mIsManualAir = false;
                                    } else {
                                        FordF150Can.this.mIsManualAir = true;
                                    }
                                    if ((bydata[7] & 16) > 0) {
                                        FordF150Can.this.mCarAirState.bFanAuto = true;
                                    } else {
                                        FordF150Can.this.mCarAirState.bFanAuto = false;
                                    }
                                    if ((bydata[7] & 32) > 0) {
                                        FordF150Can.this.mCarAirState.bFanDirection = true;
                                    } else {
                                        FordF150Can.this.mCarAirState.bFanDirection = false;
                                    }
                                    FordF150Can.this.mCarAirState.m_byTempUnit = (bydata[7] >> 6) & 1;
                                }
                                if ((bydata[7] & 128) > 0) {
                                    FordF150Can.this.mCarAirState.bWheelHeat = true;
                                } else {
                                    FordF150Can.this.mCarAirState.bWheelHeat = false;
                                }
                                if (FordF150Can.this.mAirSupplierID != 4) {
                                    FordF150Can.this.mCarAirState.bLeftSeatHotLevel = bydata[10] & 3;
                                    FordF150Can.this.mCarAirState.bRightSeatHotLevel = (bydata[10] >> 2) & 3;
                                    FordF150Can.this.mCarAirState.byLeftColdLevel = (bydata[10] >> 4) & 3;
                                    FordF150Can.this.mCarAirState.byRightColdLevel = (bydata[10] >> 6) & 3;
                                    if ((bydata[6] & 128) > 0) {
                                        FordF150Can.this.mCarAirState.bRearAirOn = true;
                                    } else {
                                        FordF150Can.this.mCarAirState.bRearAirOn = false;
                                    }
                                    int i = bydata[5] & 255;
                                    int i2 = bydata[9] & 255;
                                    int i3 = bydata[6] & 15;
                                    FordF150Can.this.iLeftTempVal = i;
                                    FordF150Can.this.iRightTempVal = i2;
                                    switchAirTemp(i, i2, i3, 0);
                                    FordF150Can.this.mCarAirState.byRearFunStrength = (bydata[6] >> 4) & 7;
                                    FordF150Can.this.m_byRearLeftTemp = bydata[6] & 15;
                                    if (!FordF150Can.this.mCarAirState.bAirOn) {
                                        FordF150Can.this.mCarAirState.bAcOn = false;
                                        FordF150Can.this.mCarAirState.bOutCircleOn = false;
                                        FordF150Can.this.mCarAirState.bSmallAutoOn = false;
                                        FordF150Can.this.mCarAirState.bDualOn = false;
                                        FordF150Can.this.mCarAirState.bMaxFrontOn = false;
                                        FordF150Can.this.mCarAirState.bAcMax = false;
                                    }
                                }
                                ArrayCopyUtil.arraycopy(bydata, 0, FordF150Can.mAirData, 0, 11);
                                boolean z = false;
                                for (int i4 = 0; i4 < 11; i4++) {
                                    if (i4 == 4) {
                                        if (((FordF150Can.mAirData[i4] & 16) != 0 && (FordF150Can.mAirData[i4] & 16) != 1) || FordF150Can.this.mIsCarAirShow) {
                                            if (FordF150Can.mAirDataold[i4] != FordF150Can.mAirData[i4]) {
                                                z = true;
                                            }
                                            FordF150Can.mAirDataold[i4] = FordF150Can.mAirData[i4];
                                        }
                                    } else if (i4 != 8) {
                                        if (FordF150Can.mAirDataold[i4] != FordF150Can.mAirData[i4]) {
                                            z = true;
                                        }
                                        FordF150Can.mAirDataold[i4] = FordF150Can.mAirData[i4];
                                    }
                                }
                                if (z) {
                                    if (FordF150Can.this.mAirSupplierID == 12 && BaseCan.mApp.getmCustomerType() == 53) {
                                        if (BaseCan.bFirstRecAir) {
                                            BaseCan.bFirstRecAir = false;
                                        } else if (!FordF150Can.this.mCarAirState.bSmallAutoOn && AirUIRefreshModel.getInstance().onCarAirChangeShowSiyi(FordF150Can.this.mCarAirState, FordF150Can.this.mCustomerType, FordF150Can.this.mCarType, FordF150Can.this.mAirSupplierID, FordF150Can.this.mWidthPixels, FordF150Can.this.mHeightPixels)) {
                                            int delayTimeOut = FordF150Can.this.getDelayTimeOut();
                                            Log.i(FordF150Can.TAG, "iDelayTime: " + delayTimeOut);
                                            if (delayTimeOut != 0) {
                                                FordF150Can.this.mHandler.sendEmptyMessage(4099);
                                            }
                                        }
                                    }
                                    FordF150Can.this.mHandler.sendEmptyMessage(FordF150Can.WHAT_REFRESH_XP_AIR);
                                    if (FordF150Can.this.mAirSupplierID != 4) {
                                        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, FordF150Can.this.mCarAirState);
                                        FordF150Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                    }
                                }
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:18:0x0088  */
                        /* JADX WARN: Code duplicated, block: B:48:0x018c  */
                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String strLoadTempText;
                            String str = "";
                            if (!FordF150Can.this.mIsManualAir) {
                                if (FordF150Can.this.mCarAirState.m_byTempUnit == 0) {
                                    if (leftTemp == 30) {
                                        strLoadTempText = FordF150Can.this.mContext.getString(R.string.lbl_lo);
                                    } else if (leftTemp == 60) {
                                        strLoadTempText = FordF150Can.this.mContext.getString(R.string.lbl_hi);
                                    } else if (leftTemp <= 30 || leftTemp >= 60) {
                                        strLoadTempText = "";
                                    } else {
                                        strLoadTempText = (((double) leftTemp) * 0.5d) + "°C";
                                    }
                                } else if (leftTemp == 119) {
                                    strLoadTempText = FordF150Can.this.mContext.getString(R.string.lbl_lo);
                                } else if (leftTemp == 171) {
                                    strLoadTempText = FordF150Can.this.mContext.getString(R.string.lbl_hi);
                                } else if (leftTemp <= 119 || leftTemp >= 171) {
                                    strLoadTempText = "";
                                } else {
                                    strLoadTempText = ((int) (((double) (leftTemp & 255)) * 0.5d)) + "℉";
                                }
                            } else {
                                strLoadTempText = ((((double) leftTemp) * 0.5d) + 17.0d) + "°C";
                            }
                            if (!FordF150Can.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            if (!FordF150Can.this.tempEndWithF(strLoadTempText)) {
                                strLoadTempText = EventUtils.LoadTempText(FordF150Can.this.mContext, strLoadTempText, FordF150Can.this.mbTmpUnitC);
                            }
                            FordF150Can.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            Log.i(FordF150Can.TAG, "switchAirTemp: " + FordF150Can.this.mCarAirState.m_byLeftTemp + "mCarAirState.bAirOn  " + FordF150Can.this.mCarAirState.bAirOn);
                            if (!FordF150Can.this.mIsManualAir) {
                                if (FordF150Can.this.mCarAirState.m_byTempUnit == 0) {
                                    if (rightTemp == 30) {
                                        strLoadTempText = FordF150Can.this.mContext.getString(R.string.lbl_lo);
                                    } else if (rightTemp == 60) {
                                        strLoadTempText = FordF150Can.this.mContext.getString(R.string.lbl_hi);
                                    } else if (rightTemp <= 30 || rightTemp >= 60) {
                                        strLoadTempText = "";
                                    } else {
                                        strLoadTempText = (((double) rightTemp) * 0.5d) + "°C";
                                    }
                                } else if (rightTemp == 119) {
                                    strLoadTempText = FordF150Can.this.mContext.getString(R.string.lbl_lo);
                                } else if (rightTemp == 171) {
                                    strLoadTempText = FordF150Can.this.mContext.getString(R.string.lbl_hi);
                                } else if (rightTemp <= 119 || rightTemp >= 171) {
                                    strLoadTempText = "";
                                } else {
                                    strLoadTempText = ((int) (((double) (rightTemp & 255)) * 0.5d)) + "℉";
                                }
                            }
                            if (!FordF150Can.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            if (!FordF150Can.this.tempEndWithF(strLoadTempText)) {
                                strLoadTempText = EventUtils.LoadTempText(FordF150Can.this.mContext, strLoadTempText, FordF150Can.this.mbTmpUnitC);
                            }
                            FordF150Can.this.mCarAirState.m_byRighTemp = strLoadTempText;
                            if (rearLeftTemp != 9 && rearLeftTemp >= 0 && rearLeftTemp < 9) {
                                str = "Level" + (rearLeftTemp + 1);
                            }
                            FordF150Can.this.mCarAirState.m_byRearLeftTemp = str;
                        }

                        public void OnHandleCanSpeedEngineInfoCmd(byte[] bydata) {
                            byte b = bydata[3];
                            if (b == 1) {
                                if (bydata.length < 9) {
                                    return;
                                }
                                if ((bydata[8] & 32) > 0) {
                                    if (FordF150Can.this.mRightLightOn) {
                                        return;
                                    }
                                    FordF150Can.this.mRightLightOn = true;
                                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                    FordF150Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                    return;
                                }
                                if ((bydata[8] & 16) > 0) {
                                    if (FordF150Can.this.mLeftLightOn) {
                                        return;
                                    }
                                    FordF150Can.this.mLeftLightOn = true;
                                    Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 64);
                                    FordF150Can.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                    return;
                                }
                                if (FordF150Can.this.mRightLightOn || FordF150Can.this.mLeftLightOn) {
                                    Intent intent3 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent3.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                    FordF150Can.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                }
                                FordF150Can.this.mRightLightOn = false;
                                FordF150Can.this.mLeftLightOn = false;
                                return;
                            }
                            if (b == 2) {
                                if (bydata.length < 16) {
                                    return;
                                }
                                FordF150Can.this.iCarSpeed = (((bydata[15] & 255) * 256) + (bydata[16] & 255)) / 100;
                                byte[] bArr = {(byte) FordF150Can.this.iCarSpeed, FordF150Can.this.byEngineSpeedH, FordF150Can.this.byEngineSpeedL};
                                Intent intent4 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent4.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                                FordF150Can.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                                return;
                            }
                            if (b == 3 && bydata.length >= 5) {
                                FordF150Can.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                                FordF150Can.this.byEngineSpeedL = (byte) (bydata[5] & 255);
                                byte[] bArr2 = {(byte) FordF150Can.this.iCarSpeed, FordF150Can.this.byEngineSpeedH, FordF150Can.this.byEngineSpeedL};
                                Intent intent5 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent5.putExtra("EventUtils.CAR_CAN_DATA", bArr2);
                                FordF150Can.this.mContext.sendBroadcastAsUser(intent5, UserHandle.ALL);
                                int i = (bydata[11] & 255) | ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                                if (i - 32768 > 0) {
                                    i -= SupportMenu.USER_MASK;
                                }
                                String str = String.format(Locale.CHINA, "%.1f℃", Float.valueOf(i * 0.1f));
                                if (!str.equals(FordF150Can.this.outsideTempOld) || FordF150Can.this.mCustomerType == 53) {
                                    FordF150Can.this.outsideTempOld = str;
                                    String strLoadTempOutsideText = EventUtils.LoadTempOutsideText(BaseCan.mApp.getApplicationContext(), str, FordF150Can.this.mbTmpUnitC);
                                    Intent intent6 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                    intent6.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempOutsideText);
                                    FordF150Can.this.mContext.sendBroadcastAsUser(intent6, UserHandle.ALL);
                                }
                            }
                        }

                        public void OnHandleCanLampSeatInfoCmd(byte[] bydata) {
                            Log.i(FordF150Can.TAG, "OnHandleCanLampSeatInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            FordF150Can.this.setmCurLamp(bydata[3] & 15);
                            Intent intent = new Intent(EventUtils.MCU_CAR_LAMP_INFO);
                            intent.putExtra(EventUtils.MCU_CAR_LAMP_DATA_INFO, bydata);
                            FordF150Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            FordF150Can.mSeatData[0] = (byte) (bydata[4] & 15);
                            FordF150Can.mSeatData[1] = (byte) ((bydata[5] >> 4) & 15);
                            FordF150Can.mSeatData[2] = (byte) (bydata[5] & 15);
                            FordF150Can.mSeatData[3] = 0;
                            FordF150Can.mSeatData[4] = 0;
                            FordF150Can.mSeatData[5] = (byte) ((bydata[4] >> 6) & 3);
                            FordF150Can.mSeatData[6] = (byte) ((bydata[4] >> 4) & 3);
                            FordF150Can.mSeatData[7] = (byte) (bydata[6] & 15);
                            FordF150Can.mSeatData[8] = (byte) ((bydata[7] >> 4) & 15);
                            FordF150Can.mSeatData[9] = (byte) (bydata[7] & 15);
                            FordF150Can.mSeatData[10] = 0;
                            FordF150Can.mSeatData[11] = 0;
                            FordF150Can.mSeatData[12] = (byte) ((bydata[6] >> 6) & 3);
                            FordF150Can.mSeatData[13] = (byte) ((bydata[6] >> 4) & 3);
                            Intent intent2 = new Intent("com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT");
                            intent2.putExtra("CAN_SEAT_DATA", FordF150Can.mSeatData);
                            FordF150Can.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            if (bydata.length > 11) {
                                FordF150Can.m_stBasicInfo.bTREBLE = (bydata[8] >> 4) & 15;
                                FordF150Can.m_stBasicInfo.bMIDDLE = bydata[8] & 15;
                                FordF150Can.m_stBasicInfo.bBASS = bydata[9] & 15;
                                FordF150Can.m_stBasicInfo.bFAD = (bydata[10] >> 4) & 15;
                                FordF150Can.m_stBasicInfo.bBAL = bydata[10] & 15;
                                FordF150Can.m_stBasicInfo.bSpeedCompensatedVolume = 3 & (bydata[11] >> 6);
                                FordF150Can.m_stBasicInfo.bSoundMode = bydata[11] & 1;
                                FordF150Can.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            }
                            if (bydata.length > 12) {
                                FordF150Can.m_stBasicInfo.iAMbientLight = bydata[12] & 255;
                                FordF150Can.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(FordF150Can.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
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
                                    BaseCan.sendBroadcastCanDataExtra(FordF150Can.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(FordF150Can.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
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
                                EventUtils.sendBroadcastRadar(FordF150Can.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(FordF150Can.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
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
                                EventUtils.sendBroadcastRadar(FordF150Can.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanSpeedInfoCmd(byte[] bydata) {
                            FordF150Can.this.iCarSpeed = ((bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) / 100;
                            byte[] bArr = {(byte) FordF150Can.this.iCarSpeed, FordF150Can.this.byEngineSpeedH, FordF150Can.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            FordF150Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(FordF150Can.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(FordF150Can.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                            if (BaseCan.mApp.getmCustomerType() == 53 || FordF150Can.this.isLunarSetting()) {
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
                                        } else if (BaseCan.iCanCar_button == 18) {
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
                            Log.i(FordF150Can.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                FordF150Can.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(FordF150Can.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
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
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                FordF150Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            boolean recordBoolean = FordF150Can.this.mProvider.getRecordBoolean(SysProviderOpt.SYS_PASSENGER_AIRBAG_LIGHT_AIR_PANEL_KEY, false);
                            Log.i(FordF150Can.TAG, "OnHandleCanBasicStatusCmd bPassengerAirbag: " + recordBoolean);
                            if (recordBoolean) {
                                return;
                            }
                            Intent intent2 = new Intent(EventUtils.ZXW_ACTION_XP_F150_CAM_ZOOM_EVT);
                            intent2.putExtra(EventUtils.ZXW_ACTION_XP_F150_CAM_ZOOM_EVT_DATA, bydata);
                            FordF150Can.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                        }

                        public void OnHandleCanRadarInfoCmd(byte[] bydata) {
                            byte b = bydata[3];
                            byte b2 = bydata[3];
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            Log.i(FordF150Can.TAG, "OnHandleCanVersionCmd: " + EventUtils.bytesToHexString(bydata));
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(FordF150Can.TAG, "strCanVer: " + str);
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
        if (mApp.getmCustomerType() == 53 && (this.mCarType == 161 || this.mCarType == 237 || this.mCarType == 45 || this.mCarType == 208)) {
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
        if ((bydata[5] & 32) > 0) {
            this.mCarAirState.bFrontHotOn = true;
        } else {
            this.mCarAirState.bFrontHotOn = z3;
        }
        boolean recordBoolean = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_PASSENGER_AIRBAG_LIGHT_AIR_PANEL_KEY, z3);
        Log.i(TAG, "refreshVWAirInfor bPassengerAirbag: " + recordBoolean);
        if (recordBoolean) {
            byte b = (bydata[5] & 64) <= 0 ? (byte) 0 : (byte) 32;
            Intent intent = new Intent(EventUtils.ZXW_ACTION_XP_F150_CAM_ZOOM_EVT);
            intent.putExtra(EventUtils.ZXW_ACTION_XP_F150_CAM_ZOOM_EVT_DATA, new byte[]{46, 0, 5, 0, b});
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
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
        this.mCarAirState.m_byRearLeftTemp = EventUtils.LoadTempTextF150_Rear_siyi(mApp.getApplicationContext(), string, this.mbTmpUnitC);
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
                if (FordF150Can.this.mBtnDelLongClick != null) {
                    FordF150Can.this.mBtnDelLongClick.exitThread();
                    FordF150Can.this.mBtnDelLongClick = null;
                }
                FordF150Can.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                FordF150Can.this.mBtnDelLongClick.setView(v, this, this);
                FordF150Can.this.mBtnDelLongClick.start();
                FordF150Can.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (FordF150Can.this.mBtnDelLongClick != null) {
                return FordF150Can.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            int i;
            Log.i(FordF150Can.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 2);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 4);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 23);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 3);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 24);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (FordF150Can.this.mlytHighLanderRearAir != null) {
                        if (FordF150Can.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            FordF150Can.this.WgtSetShowHide(R.id.btnRearAir, false);
                            if (FordF150Can.this.mCustomerType != 53 || (FordF150Can.this.mLogoType != 161 && FordF150Can.this.mLogoType != 162)) {
                                FordF150Can.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                                FordF150Can.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            }
                            FordF150Can.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            FordF150Can.this.WgtSetShowHide(R.id.btnRearAir, true);
                            if (FordF150Can.this.mCustomerType != 53 || (FordF150Can.this.mLogoType != 161 && FordF150Can.this.mLogoType != 162)) {
                                FordF150Can.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                                FordF150Can.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            }
                            FordF150Can.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 32);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 5);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    if (FordF150Can.this.mAirSupplierID == 12 && FordF150Can.this.mCarYear == 2) {
                        int i2 = FordF150Can.this.mCarAirState.byFunStrength + 1;
                        FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_HI, i2 > 7 ? 7 : i2);
                    } else {
                        FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 40);
                    }
                    FordF150Can.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 34);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 33);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    if (FordF150Can.this.mAirSupplierID == 12 && FordF150Can.this.mCarYear == 2) {
                        int i3 = FordF150Can.this.mCarAirState.byFunStrength - 1;
                        FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_HI, i3 >= 0 ? i3 : 0);
                    } else {
                        FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 39);
                    }
                    FordF150Can.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (FordF150Can.this.mAirSupplierID == 12 && FordF150Can.this.mCarYear == 2) {
                        if (FordF150Can.this.mCarType == 162) {
                            FordF150Can.access$1708(FordF150Can.this);
                            if (FordF150Can.this.mCarAirState.m_byTempUnit == 0) {
                                if (FordF150Can.this.iLeftTempVal > 60) {
                                    FordF150Can.this.iLeftTempVal = 60;
                                }
                            } else if (FordF150Can.this.iLeftTempVal > 171) {
                                FordF150Can.this.iLeftTempVal = EventUtils.CARTYPE_KOLEOS_LO_LO;
                            }
                            FordF150Can fordF150Can = FordF150Can.this;
                            fordF150Can.sendVWAirKey(EventUtils.CARTYPE_Badao_HI_HI, fordF150Can.iLeftTempVal);
                        } else if (FordF150Can.this.mCarType == 161) {
                            FordF150Can.access$1708(FordF150Can.this);
                            if (FordF150Can.this.iLeftTempVal > 30) {
                                FordF150Can.this.iLeftTempVal = 30;
                            }
                            FordF150Can fordF150Can2 = FordF150Can.this;
                            fordF150Can2.sendVWAirKey(EventUtils.CARTYPE_OLD_HUANGGUAN_LO, fordF150Can2.iLeftTempVal);
                        }
                    } else {
                        FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 36);
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if (FordF150Can.this.mAirSupplierID == 12 && FordF150Can.this.mCarYear == 2) {
                        if (FordF150Can.this.mCarType == 162) {
                            FordF150Can.access$1710(FordF150Can.this);
                            if (FordF150Can.this.mCarAirState.m_byTempUnit == 0) {
                                if (FordF150Can.this.iLeftTempVal < 30) {
                                    FordF150Can.this.iLeftTempVal = 30;
                                }
                            } else if (FordF150Can.this.iLeftTempVal < 119) {
                                FordF150Can.this.iLeftTempVal = 119;
                            }
                            FordF150Can fordF150Can3 = FordF150Can.this;
                            fordF150Can3.sendVWAirKey(EventUtils.CARTYPE_Badao_HI_HI, fordF150Can3.iLeftTempVal);
                        } else if (FordF150Can.this.mCarType == 161) {
                            FordF150Can.access$1710(FordF150Can.this);
                            if (FordF150Can.this.iLeftTempVal < 0) {
                                FordF150Can.this.iLeftTempVal = 0;
                            }
                            FordF150Can fordF150Can4 = FordF150Can.this;
                            fordF150Can4.sendVWAirKey(EventUtils.CARTYPE_OLD_HUANGGUAN_LO, fordF150Can4.iLeftTempVal);
                        }
                    } else {
                        FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 35);
                    }
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    if (FordF150Can.this.mAirSupplierID == 12 && FordF150Can.this.mCarYear == 2) {
                        int i4 = FordF150Can.this.mCarAirState.byLeftColdLevel + 1;
                        i = i4 <= 3 ? i4 : 0;
                        FordF150Can fordF150Can5 = FordF150Can.this;
                        fordF150Can5.setSeatHotColdLevel(3, i, fordF150Can5.mCarAirState.byRightColdLevel);
                    } else {
                        FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 44);
                    }
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                case R.id.imgLeftSeatHot /* -1609953803 */:
                    if (FordF150Can.this.mAirSupplierID == 12 && FordF150Can.this.mCarYear == 2) {
                        int i5 = FordF150Can.this.mCarAirState.bLeftSeatHotLevel + 1;
                        i = i5 <= 3 ? i5 : 0;
                        FordF150Can fordF150Can6 = FordF150Can.this;
                        fordF150Can6.setSeatHotColdLevel(1, i, fordF150Can6.mCarAirState.bRightSeatHotLevel);
                    } else {
                        FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 43);
                    }
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 7);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 6);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 22);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 21);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 20);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 19);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 17);
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 18);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (FordF150Can.this.mAirSupplierID != 12 || FordF150Can.this.mCarYear != 2) {
                        if (!FordF150Can.this.mIsManualAir) {
                            FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 38);
                        } else {
                            FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 36);
                        }
                    } else if (FordF150Can.this.mCarType == 162) {
                        FordF150Can.access$1808(FordF150Can.this);
                        if (FordF150Can.this.mCarAirState.m_byTempUnit == 0) {
                            if (FordF150Can.this.iRightTempVal > 60) {
                                FordF150Can.this.iRightTempVal = 60;
                            }
                        } else if (FordF150Can.this.iRightTempVal > 171) {
                            FordF150Can.this.iRightTempVal = EventUtils.CARTYPE_KOLEOS_LO_LO;
                        }
                        FordF150Can fordF150Can7 = FordF150Can.this;
                        fordF150Can7.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO_LO, fordF150Can7.iRightTempVal);
                    } else if (FordF150Can.this.mCarType == 161) {
                        FordF150Can.access$1708(FordF150Can.this);
                        if (FordF150Can.this.iLeftTempVal > 30) {
                            FordF150Can.this.iLeftTempVal = 30;
                        }
                        FordF150Can fordF150Can8 = FordF150Can.this;
                        fordF150Can8.sendVWAirKey(EventUtils.CARTYPE_OLD_HUANGGUAN_LO, fordF150Can8.iLeftTempVal);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    Log.i(FordF150Can.TAG, "onClick: btnRightAirSub  " + FordF150Can.this.mIsManualAir);
                    if (FordF150Can.this.mAirSupplierID != 12 || FordF150Can.this.mCarYear != 2) {
                        if (!FordF150Can.this.mIsManualAir) {
                            FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 37);
                        } else {
                            FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 35);
                        }
                    } else if (FordF150Can.this.mCarType == 162) {
                        FordF150Can.access$1810(FordF150Can.this);
                        if (FordF150Can.this.mCarAirState.m_byTempUnit == 0) {
                            if (FordF150Can.this.iRightTempVal < 30) {
                                FordF150Can.this.iRightTempVal = 30;
                            }
                        } else if (FordF150Can.this.iRightTempVal < 119) {
                            FordF150Can.this.iRightTempVal = 119;
                        }
                        FordF150Can fordF150Can9 = FordF150Can.this;
                        fordF150Can9.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO_LO, fordF150Can9.iRightTempVal);
                    } else if (FordF150Can.this.mCarType == 161) {
                        FordF150Can.access$1710(FordF150Can.this);
                        if (FordF150Can.this.iLeftTempVal < 0) {
                            FordF150Can.this.iLeftTempVal = 0;
                        }
                        FordF150Can fordF150Can10 = FordF150Can.this;
                        fordF150Can10.sendVWAirKey(EventUtils.CARTYPE_OLD_HUANGGUAN_LO, fordF150Can10.iLeftTempVal);
                    }
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    if (FordF150Can.this.mAirSupplierID == 12 && FordF150Can.this.mCarYear == 2) {
                        int i6 = FordF150Can.this.mCarAirState.byRightColdLevel + 1;
                        i = i6 <= 3 ? i6 : 0;
                        FordF150Can fordF150Can11 = FordF150Can.this;
                        fordF150Can11.setSeatHotColdLevel(4, fordF150Can11.mCarAirState.byLeftColdLevel, i);
                    } else {
                        FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 46);
                    }
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                case R.id.imgRightSeatHot /* -1609953762 */:
                    if (FordF150Can.this.mAirSupplierID == 12 && FordF150Can.this.mCarYear == 2) {
                        int i7 = FordF150Can.this.mCarAirState.bRightSeatHotLevel + 1;
                        i = i7 <= 3 ? i7 : 0;
                        FordF150Can fordF150Can12 = FordF150Can.this;
                        fordF150Can12.setSeatHotColdLevel(2, fordF150Can12.mCarAirState.bLeftSeatHotLevel, i);
                    } else {
                        FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 45);
                    }
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    FordF150Can.this.sendVWAirKey(EventUtils.CARTYPE_KOLEOS_LO, 42);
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
                if (FordF150Can.this.mBtnDelLongClick != null) {
                    FordF150Can.this.mBtnDelLongClick.exitThread();
                    FordF150Can.this.mBtnDelLongClick = null;
                }
                FordF150Can.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                FordF150Can.this.mBtnDelLongClick.setView(v, this, this);
                FordF150Can.this.mBtnDelLongClick.start();
                FordF150Can.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (FordF150Can.this.mBtnDelLongClick != null) {
                return FordF150Can.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(FordF150Can.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    FordF150Can.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    FordF150Can.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    FordF150Can.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    FordF150Can.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    FordF150Can.this.sendVWAirKey(8);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (FordF150Can.this.mlytHighLanderRearAir != null) {
                        if (FordF150Can.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            FordF150Can.this.WgtSetShowHide(R.id.btnRearAir, false);
                            if (FordF150Can.this.mCustomerType != 53 || (FordF150Can.this.mLogoType != 161 && FordF150Can.this.mLogoType != 162)) {
                                FordF150Can.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                                FordF150Can.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            }
                            FordF150Can.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            FordF150Can.this.WgtSetShowHide(R.id.btnRearAir, true);
                            if (FordF150Can.this.mCustomerType != 53 || (FordF150Can.this.mLogoType != 161 && FordF150Can.this.mLogoType != 162)) {
                                FordF150Can.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                                FordF150Can.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            }
                            FordF150Can.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    FordF150Can.this.sendVWAirKey(3);
                    break;
                case R.id.btnFWndFront /* -1609954825 */:
                    FordF150Can.this.sendVWAirKey(86);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    FordF150Can.this.sendVWAirKey(38);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    FordF150Can.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    FordF150Can.this.sendVWAirKey(31);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    FordF150Can.this.sendVWAirKey(29);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    FordF150Can.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    FordF150Can.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    FordF150Can.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    FordF150Can.this.sendVWAirKey(45);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                case R.id.imgLeftSeatHot /* -1609953803 */:
                    FordF150Can.this.sendVWAirKey(13);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (FordF150Can.this.iManIconNumber == 1) {
                        FordF150Can.this.iManIconNumber = 2;
                        FordF150Can.this.sendVWAirKey(3);
                    } else if (FordF150Can.this.iManIconNumber == 2) {
                        FordF150Can.this.iManIconNumber = 0;
                        FordF150Can.this.sendVWAirKey(31);
                    } else {
                        FordF150Can.this.sendVWAirKey(29);
                        FordF150Can.this.iManIconNumber = 1;
                    }
                    break;
                case R.id.btnPower /* -1609954624 */:
                    FordF150Can.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    FordF150Can.this.sendVWAirKey(4);
                    break;
                case R.id.btnRearAuto /* -1609954536 */:
                    FordF150Can.this.sendVWAirKey(58);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    if (FordF150Can.this.mCarType == 161 || FordF150Can.this.mCarType == 162 || FordF150Can.this.mCarType == 237 || FordF150Can.this.mCarType == 238 || FordF150Can.this.mCarType == 208 || FordF150Can.this.mCarType == 209) {
                        FordF150Can.this.sendVWAirKey(51);
                    } else {
                        FordF150Can.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 22});
                    }
                    break;
                case R.id.btnRearFanDown /* -1609954530 */:
                    FordF150Can.this.sendVWAirKey(57);
                    break;
                case R.id.btnRearFanMid /* -1609954529 */:
                    FordF150Can.this.sendVWAirKey(56);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    if (FordF150Can.this.mCarType == 161 || FordF150Can.this.mCarType == 162 || FordF150Can.this.mCarType == 237 || FordF150Can.this.mCarType == 238 || FordF150Can.this.mCarType == 208 || FordF150Can.this.mCarType == 209) {
                        FordF150Can.this.sendVWAirKey(52);
                    } else {
                        FordF150Can.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 21});
                    }
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    if (FordF150Can.this.mCarType == 161 || FordF150Can.this.mCarType == 162 || FordF150Can.this.mCarType == 237 || FordF150Can.this.mCarType == 238 || FordF150Can.this.mCarType == 208 || FordF150Can.this.mCarType == 209) {
                        FordF150Can.this.sendVWAirKey(49);
                    } else {
                        FordF150Can.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 20});
                    }
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    if (FordF150Can.this.mCarType == 161 || FordF150Can.this.mCarType == 162 || FordF150Can.this.mCarType == 237 || FordF150Can.this.mCarType == 238 || FordF150Can.this.mCarType == 208 || FordF150Can.this.mCarType == 209) {
                        FordF150Can.this.sendVWAirKey(50);
                    } else {
                        FordF150Can.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 19});
                    }
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    FordF150Can.this.sendVWAirKey(37);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    if (FordF150Can.this.mCarType == 161 || FordF150Can.this.mCarType == 162 || FordF150Can.this.mCarType == 237 || FordF150Can.this.mCarType == 238 || FordF150Can.this.mCarType == 208 || FordF150Can.this.mCarType == 209) {
                        FordF150Can.this.sendVWAirKey(48);
                    } else {
                        FordF150Can.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 17});
                    }
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    if (FordF150Can.this.mCarType == 161 || FordF150Can.this.mCarType == 162 || FordF150Can.this.mCarType == 237 || FordF150Can.this.mCarType == 238 || FordF150Can.this.mCarType == 208 || FordF150Can.this.mCarType == 209) {
                        FordF150Can.this.sendVWAirKey(37);
                    } else {
                        FordF150Can.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 18});
                    }
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    FordF150Can.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    FordF150Can.this.sendVWAirKey(12);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    FordF150Can.this.sendVWAirKey(46);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                case R.id.imgRightSeatHot /* -1609953762 */:
                    FordF150Can.this.sendVWAirKey(14);
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    FordF150Can.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 42});
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    FordF150Can.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    FordF150Can.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    FordF150Can.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    FordF150Can.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    FordF150Can.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    FordF150Can.this.sendVWAirKey(12);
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
        if (this.mCarType == 162 || this.mCarType == 161 || this.mCarType == 208 || this.mCarType == 209 || this.mCarType == 229 || this.mCarType == 228) {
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
        if (this.mCarType == 162 || this.mCarType == 238 || this.mCarType == 3) {
            bArr[6] = 18;
        } else if (this.mCarType == 46) {
            if (this.bYouTai) {
                bArr[6] = 19;
            } else {
                bArr[6] = 18;
            }
        } else if (this.mCarType == 45 && this.bYouTai) {
            bArr[6] = 20;
        } else if (this.mCarType == 209 || this.mCarType == 229) {
            bArr[6] = 2;
        } else if (this.mCarType == 208 || this.mCarType == 228) {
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
                mApp.setOutputData(bArr);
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
            FordF150Can.this.mHandler.removeMessages(FordF150Can.MSG_REFRESH_COMPASS);
            Message message = new Message();
            message.obj = Double.valueOf(degree);
            message.what = FordF150Can.MSG_REFRESH_COMPASS;
            FordF150Can.this.mHandler.sendMessage(message);
        }
    }
}
