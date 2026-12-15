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
import android.text.format.DateFormat;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.timepicker.TimeModel;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.CanParase.PlugInRadar;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.M650.M650CUSPCan;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.DayNightTextView;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class Golf7CanService extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BACKLIGHT_INFO_CMD = 20;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_BODY_CONV_CONSUMERS_WARNING_INFO_CMD = 98;
    public static final byte CAN_BODY_REPORTS_WARNING_INFO_CMD = 97;
    public static final byte CAN_BODY_WARNING_INFO_CMD = 96;
    public static final byte CAN_CAR_BODY_STATUS_INFO_CMD = 64;
    public static final byte CAN_DRIVING_DATA_INFO_CMD = 80;
    public static final byte CAN_ENGINE_SPEED_CMD = 81;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_GOLF7_CANBUSVER_INFO = -16;
    private static final byte CAN_GOLF7_CAR_BODY_STATUS_INFO_CMD = 69;
    public static final byte CAN_GOLF7_DCC_DRIVING_MODE_INFO = -122;
    public static final byte CAN_GOLF7_ESC_SYSTEM_INFO = -123;
    public static final byte CAN_GOLF7_LIGHT2_INFO = 103;
    public static final byte CAN_GOLF7_LIGHT_INFO = 104;
    public static final byte CAN_GOLF7_MFD_INFO = 118;
    public static final byte CAN_GOLF7_MIRRORS_WIPERS_INFO = 105;
    public static final byte CAN_GOLF7_OPEN_CLOSE_INFO = 100;
    public static final byte CAN_GOLF7_TIMER_INFO = -62;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_KEY_CMD2 = 47;
    public static final byte CAN_LIGHT_INFO_CMD = 112;
    public static final byte CAN_OUSIDE_TEMP_CMD = 39;
    public static final byte CAN_RADAR_INFO_CMD = 37;
    public static final byte CAN_REAR_AIR_INFO_CMD = 40;
    public static final byte CAN_SERVICE_INFO_CMD = 99;
    public static final byte CAN_SPEED_INFO_CMD = 22;
    public static final byte CAN_TIMER_INFO_CMD = 38;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 41;
    private static final int DT_AIR_INFOR = 115;
    private static final int DT_CAR_INFOR = 114;
    private static final int DT_GOLF7_AIR_INFOR = 49;
    private static final int DT_GOLF7_Assistance_INFOR = 71;
    private static final int DT_GOLF7_CAR_INFOR = 17;
    private static final int DT_GOLF7_CONVCON_SUMERS = 22;
    private static final int DT_GOLF7_DOOR_INFOR = 18;
    private static final int DT_GOLF7_ENGINE_SPEED = 25;
    private static final int DT_GOLF7_LONG_TIMER = 20;
    private static final int DT_GOLF7_SERVICE_DEV = 30;
    private static final int DT_GOLF7_SERVICE_NUM = 31;
    private static final int DT_GOLF7_SINCE_REFUELL = 21;
    private static final int DT_GOLF7_SINCE_START = 19;
    private static final int DT_GOLF7_Typres_INFOR = 70;
    public static final byte DT_GOLF7_UNIT_INFOR = -63;
    private static final int DT_RADAR_INFOR = 66;
    private static final int DT_RADAR_INFOR1 = 65;
    public static final int HANDLER_DELAY_CLOSED_RADAR_EVENT = 4153;
    public static final int HANDLER_RADAR_DATA = 4152;
    protected static final String TAG = "Golf7CanService";
    public static final int VW_CAN_MODE_A2DP = 35;
    public static final int VW_CAN_MODE_AM1 = 4;
    public static final int VW_CAN_MODE_AM2 = 5;
    public static final int VW_CAN_MODE_AUX = 12;
    public static final int VW_CAN_MODE_CAMERA = 16;
    public static final int VW_CAN_MODE_CD = 6;
    public static final int VW_CAN_MODE_DVB = 20;
    public static final int VW_CAN_MODE_DVD = 7;
    public static final int VW_CAN_MODE_DVDC = 15;
    public static final int VW_CAN_MODE_FM1 = 1;
    public static final int VW_CAN_MODE_FM2 = 2;
    public static final int VW_CAN_MODE_FM3 = 3;
    public static final int VW_CAN_MODE_IPOD = 11;
    public static final int VW_CAN_MODE_MCARD = 14;
    public static final int VW_CAN_MODE_NAVI = 9;
    public static final int VW_CAN_MODE_OBDII = 18;
    public static final int VW_CAN_MODE_OFF = 0;
    public static final int VW_CAN_MODE_PHONE = 10;
    public static final int VW_CAN_MODE_RADIO_DISK = 32;
    public static final int VW_CAN_MODE_RADIO_USB1 = 33;
    public static final int VW_CAN_MODE_RADIO_USB2 = 34;
    public static final int VW_CAN_MODE_TPMS = 17;
    public static final int VW_CAN_MODE_TV = 8;
    public static final int VW_CAN_MODE_USB = 13;
    public static final int VW_CAN_MODE_XM = 19;
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private boolean bCytGolf7VWAir;
    private boolean bRightSighOn;
    public String btSong;
    private int iOutsideTmpBK;
    public int[] iRadarArray;
    byte keyData;
    private DayNightTextView mAutoLevel;
    private long mCurTick;
    private CYTVWClickEvent mCytVWClickEvt;
    private Handler mHandler;
    protected SysInforModule mModel;
    private byte[] mPhoneNum;
    public byte[] mPhoneNumData;
    public PlugInRadar mPlugInRadar;
    private RZCClickEvent mRZCClickEvt;
    private byte[] mSpeakTimer;
    private VWClickEvent mVWClickEvt;
    private XPClickEvent mXPClickEvt;
    private View mlytHighLanderRearAir;
    public byte[] myTimerData;
    public static CarAirStruct mCarAirStruct = new CarAirStruct();
    public static stGolf7DrivingDataInfo m_stDrivingDataInfo = new stGolf7DrivingDataInfo();
    public static stServiceInfo m_stServiceInfo = new stServiceInfo();
    public static stGolf7TimerInfo m_Golf7TimerInfo = new stGolf7TimerInfo();
    public static stGolf7CarBodyStatusInfo m_stCarBodyStatusInfo = new stGolf7CarBodyStatusInfo();
    public static byte[] mAirData = new byte[12];
    private static byte[] mAirDataold = new byte[12];
    private static byte[] mAirRearDataold = new byte[7];
    private static int HEAD_CHAR0 = 90;
    private static int HEAD_CHAR1 = EventUtils.CARTYPE_LKSS_ES240;
    private static boolean bGolf7Enable = false;
    private static String m_stMusicInfoOld = "";
    private static boolean mVWAirkeyState = true;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public Golf7CanService(Context context) {
        super(context);
        this.mModel = new SysInforModule();
        this.iRadarArray = new int[11];
        this.bRightSighOn = false;
        this.mCytVWClickEvt = new CYTVWClickEvent();
        this.mVWClickEvt = new VWClickEvent();
        this.mRZCClickEvt = new RZCClickEvent();
        this.mXPClickEvt = new XPClickEvent();
        this.mlytHighLanderRearAir = null;
        this.myTimerData = null;
        this.mPhoneNumData = null;
        this.btSong = "";
        this.mAutoLevel = null;
        this.mPlugInRadar = null;
        this.iOutsideTmpBK = -1;
        this.bCytGolf7VWAir = false;
        this.mPhoneNum = null;
        this.mSpeakTimer = null;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.DaZhong.Golf7CanService.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    if (!Golf7CanService.bGolf7Enable && Golf7CanService.this.mAirSupplierID != 6 && Golf7CanService.this.mAirSupplierID != 4) {
                        Golf7CanService.this.refreshGolf7AirInfor();
                        return;
                    }
                    byte[] bArr = (byte[]) msg.obj;
                    if (bArr == null) {
                        Golf7CanService.this.refreshGolf7AirInfor();
                        return;
                    } else {
                        Golf7CanService.this.refreshVWAirInfor(bArr);
                        Golf7CanService.this.refreshGolf7AirInfor();
                        return;
                    }
                }
                if (i == 4099) {
                    Golf7CanService.this.showCarAirWnd();
                    return;
                }
                if (i == 4152) {
                    Log.i(Golf7CanService.TAG, "HANDLER_RADAR_DATA");
                    try {
                        if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && !BaseCan.mApp.getEvtService().IsBackCarConneted() && Golf7CanService.this.mPlugInRadar != null) {
                            Golf7CanService.this.mPlugInRadar.setRadarData((byte[]) msg.obj);
                        }
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                    removeMessages(4153);
                    sendEmptyMessageDelayed(4153, 5000L);
                    return;
                }
                if (i != 4153) {
                    switch (i) {
                        case 4146:
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                            Golf7CanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            Golf7CanService.this.mHandler.removeMessages(4146);
                            break;
                        case Golf7CanService.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            try {
                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    Golf7CanService.this.sendQToCan((byte) 41);
                                }
                            } catch (RemoteException e2) {
                                e2.printStackTrace();
                            }
                            Golf7CanService.this.mHandler.removeMessages(Golf7CanService.WHAT_SEND_CAN_SYS_TIME_EVT);
                            Golf7CanService.this.mHandler.sendEmptyMessageDelayed(Golf7CanService.WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
                            if (Golf7CanService.this.mAirSupplierID == 9 || Golf7CanService.this.mAirSupplierID == 6 || Golf7CanService.this.mAirSupplierID == 4) {
                                Golf7CanService.this.sendVWAirKey(7);
                            }
                            if (Golf7CanService.this.bFirstPowerOn) {
                                Golf7CanService.this.bFirstPowerOn = false;
                                Golf7CanService.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                Golf7CanService.this.sendQToCan((byte) 22);
                                Golf7CanService.this.sendQToCan((byte) 34);
                                Golf7CanService.this.sendQToCan((byte) 35);
                                Golf7CanService.this.sendQToCan((byte) 65);
                                Golf7CanService.this.sendQToCan((byte) 39);
                                Golf7CanService.this.sendQToCan((byte) 48);
                                Golf7CanService.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                                Golf7CanService.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                            }
                            break;
                        case Golf7CanService.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                            if (Golf7CanService.bGolf7Enable || Golf7CanService.this.mAirSupplierID == 14) {
                                Golf7CanService.this.mHandler.removeMessages(Golf7CanService.WHAT_SEND_ARM_SYS_TIME_EVT);
                                Golf7CanService.this.mHandler.sendEmptyMessageDelayed(Golf7CanService.WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
                            }
                            Golf7CanService.this.sendSysRTCTimerToCan();
                            break;
                    }
                    return;
                }
                removeMessages(4153);
                if (Golf7CanService.this.mPlugInRadar != null) {
                    Golf7CanService.this.mPlugInRadar.hideRadarWnd();
                }
                Log.i(Golf7CanService.TAG, " HANDLER_DELAY_CLOSED_RADAR_EVENT");
            }
        };
        this.keyData = (byte) 0;
        this.mCurTick = 0L;
        if (this.mAirSupplierID == 9) {
            bGolf7Enable = true;
        }
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 16;
        iArr[2] = 30;
        iArr[3] = 40;
        iArr[4] = 50;
        iArr[5] = 60;
        iArr[6] = 90;
        iArr[7] = 110;
        if (this.mAirSupplierID == 14) {
            int[] iArr2 = this.iRadarArray;
            iArr2[0] = 16;
            iArr2[1] = 16;
            iArr2[2] = 30;
            iArr2[3] = 40;
            iArr2[4] = 60;
            iArr2[5] = 80;
            iArr2[6] = 110;
            iArr2[7] = 160;
        }
        m_stHeadRadarInfo[0] = (byte) this.iRadarArray[0];
        m_stHeadRadarInfo[1] = (byte) this.iRadarArray[0];
        m_stHeadRadarInfo[2] = (byte) this.iRadarArray[0];
        m_stHeadRadarInfo[3] = (byte) this.iRadarArray[0];
        if (this.mLogoType == 19 || this.mLogoType == 131 || this.mLogoType == 132 || this.mLogoType == 128 || this.mLogoType == 129 || ((this.mLogoType == 114 || this.mLogoType == 113) && this.mAirSupplierID == 9)) {
            HEAD_CHAR0 = EventUtils.CARTYPE_Badao_HI_HI;
            HEAD_CHAR1 = 85;
        }
        this.mConfiguration = new Configuration(getResources().getConfiguration());
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        if (!bGolf7Enable && this.mProvider != null) {
            stGolf7TimerInfo.iFormat = this.mProvider.getRecordInteger(SysProviderOpt.SYS_TIMER_FORMAT_KEY, stGolf7TimerInfo.iFormat);
        }
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        if (this.mCarType == 142 || this.mCarType == 141) {
            this.mPlugInRadar = new PlugInRadar(this.mContext);
        }
        Log.i(TAG, "***Golf7CanService****");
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
        if (bGolf7Enable) {
            if (this.mLogoType == 113) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_2017magotan_vw_lo);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_2017magotan_vw);
            }
        } else if (this.mLogoType == 149) {
            if (this.mAirSupplierID == 6) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_golf7_with_seathot_lo_cyt);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_golf7_with_seathot_lo);
            }
        } else if (this.mLogoType == 142 || this.mLogoType == 141) {
            this.mCarAirView = setCarAirWnd(R.layout.dasauto_activity_air_main_low);
        } else if (this.mAirSupplierID == 6 && (this.mLogoType == 114 || this.mLogoType == 113)) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_golf7_with_seathot_hi_cyt);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_golf7_with_seathot_hi);
        }
        initView();
    }

    private void initView() {
        if (this.mCarAirView == null) {
            return;
        }
        this.mAutoLevel = (DayNightTextView) this.mCarAirView.findViewById(R.id.tv_auto_level);
        this.mlytHighLanderRearAir = this.mCarAirView.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnExitRearAir, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnRearAir, R.id.BtnAirStrength, R.id.btnExitRearAir, R.id.btnAirRest, R.id.btnRearLock, R.id.btnAQS, R.id.btnRearRearLock, R.id.btnRearPower, R.id.btnRearAuto, R.id.btnRearLeftSeatHot, R.id.btnRearFWndDefrost, R.id.btnRearFanMid, R.id.btnRearFanDown, R.id.btnRearManIcon, R.id.btnRearRightSeatHot};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 32; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                if (bGolf7Enable || this.mAirSupplierID == 6 || this.mAirSupplierID == 4) {
                    viewFindViewById.setOnClickListener(this.mCytVWClickEvt);
                } else if (this.mAirSupplierID == 12) {
                    viewFindViewById.setOnClickListener(this.mXPClickEvt);
                } else {
                    viewFindViewById.setOnClickListener(this.mVWClickEvt);
                }
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                if (bGolf7Enable || this.mAirSupplierID == 6 || this.mAirSupplierID == 4) {
                    viewFindViewById2.setOnClickListener(this.mCytVWClickEvt);
                } else if (this.mAirSupplierID == 12) {
                    viewFindViewById2.setOnClickListener(this.mXPClickEvt);
                } else {
                    viewFindViewById2.setOnClickListener(this.mVWClickEvt);
                }
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        intentFilter.addAction(EventUtils.MCU_MSG_MUTE_STATE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_CAN_ALL_INFO);
        intentFilter.addAction(EventUtils.MCU_CAR_AIR_INFO);
        intentFilter.addAction(EventUtils.MCU_CAR_CANBUS_AIR_INFO);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.ACTION_MCU_CMD_EVENT);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.DATE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction(EventUtils.HBCP_EVT_AV_STATUS);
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
            byte[] byteArrayExtra;
            byte mainVolval;
            String action = intent.getAction();
            boolean zIsMuteOn = false;
            if (action.equals(EventUtils.MCU_MSG_CAN_ALL_INFO)) {
                if (Golf7CanService.this.mAirSupplierID == 9) {
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                    Golf7CanService.this.bufArray.put(byteArrayExtra2, 1, byteArrayExtra2.length - 2);
                    Golf7CanService.this.bufArray.flip();
                    byte b = -1;
                    int iPosition = 0;
                    boolean z = false;
                    boolean z2 = false;
                    int iPosition2 = 0;
                    while (Golf7CanService.this.bufArray.hasRemaining()) {
                        byte b2 = Golf7CanService.this.bufArray.get();
                        int i = b2 & 255;
                        if (i == Golf7CanService.HEAD_CHAR0) {
                            if (!z && !z2) {
                                z = true;
                                z2 = false;
                            } else if (!z && !z2) {
                                z = false;
                            } else if (!z2 && iPosition2 + 1 == Golf7CanService.this.bufArray.position()) {
                                b = b2;
                            } else if (b < 0 && Golf7CanService.this.bufArray.position() == iPosition2 + b + 3) {
                                iPosition = Golf7CanService.this.bufArray.position();
                                int iLimit = Golf7CanService.this.bufArray.limit();
                                Golf7CanService.this.bufArray.position(iPosition2);
                                Golf7CanService.this.bufArray.limit(iPosition);
                                int iRemaining = Golf7CanService.this.bufArray.remaining();
                                byte[] bArr = new byte[iRemaining];
                                Golf7CanService.this.bufArray.get(bArr, 0, iRemaining);
                                parseCmdEvt(bArr);
                                Golf7CanService.this.bufArray.position(iPosition);
                                Golf7CanService.this.bufArray.limit(iLimit);
                                b = -1;
                                iPosition2 = iPosition;
                                z = false;
                                z2 = false;
                            }
                        } else if (i == Golf7CanService.HEAD_CHAR1 && z && !z2) {
                            iPosition2 = Golf7CanService.this.bufArray.position();
                            z2 = true;
                        } else {
                            if (!z) {
                            }
                            if (!z2) {
                            }
                            if (b < 0) {
                            }
                        }
                    }
                    Golf7CanService.this.bufArray.position(iPosition);
                    Golf7CanService.this.bufArray.compact();
                    if (Golf7CanService.this.bufArray.remaining() < 256) {
                        Golf7CanService.this.bufArray.clear();
                        return;
                    }
                    return;
                }
                return;
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                Golf7CanService.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                try {
                    if (Golf7CanService.this.mLogoType != 19 && Golf7CanService.this.mLogoType != 131 && Golf7CanService.this.mLogoType != 132 && Golf7CanService.this.mLogoType != 128 && Golf7CanService.this.mLogoType != 129 && ((Golf7CanService.this.mLogoType != 114 && Golf7CanService.this.mLogoType != 113) || Golf7CanService.this.mAirSupplierID != 9)) {
                        if (Golf7CanService.this.mAirSupplierID == 14) {
                            Golf7CanService.this.SendMediaInforToCan();
                            return;
                        }
                        if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                            return;
                        }
                        int validMode = BaseCan.mApp.getEvtService().getValidMode();
                        if (validMode == 11 || validMode == 10) {
                            if (Golf7CanService.bGolf7Enable) {
                                int validCurTrack = BaseCan.mApp.getEvtService().getValidCurTrack() + 1;
                                BaseCan.mApp.getEvtService().getValidTotTrack();
                                int secFromPosition = Golf7CanService.this.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                                int minFromPosition = Golf7CanService.this.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                                String validModeTitleInfor = BaseCan.mApp.getEvtService().getValidModeTitleInfor();
                                Golf7CanService.this.sendGolf7StatusInfor1(13, String.format("%02d-%02d:%02d", Integer.valueOf(validCurTrack), Integer.valueOf(minFromPosition), Integer.valueOf(secFromPosition)));
                                if (validModeTitleInfor == null || validModeTitleInfor.equals(Golf7CanService.m_stMusicInfoOld)) {
                                    return;
                                }
                                String unused = Golf7CanService.m_stMusicInfoOld = validModeTitleInfor;
                                Golf7CanService.this.sendGolf7StatusInfor2(validModeTitleInfor);
                                return;
                            }
                            int validCurTrack2 = BaseCan.mApp.getEvtService().getValidCurTrack() + 1;
                            BaseCan.mApp.getEvtService().getValidTotTrack();
                            int secFromPosition2 = Golf7CanService.this.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                            int minFromPosition2 = Golf7CanService.this.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                            int hourFromPosition = Golf7CanService.this.getHourFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                            byte[] bArr2 = {-64, 8, 8, 19, 0, 0, 0, 0, 0, 0};
                            bArr2[4] = (byte) (((byte) validCurTrack2) & 255);
                            bArr2[5] = (byte) ((validCurTrack2 >> 8) & 255);
                            bArr2[7] = (byte) hourFromPosition;
                            bArr2[8] = (byte) minFromPosition2;
                            bArr2[9] = (byte) secFromPosition2;
                            Golf7CanService.this.SendCmdLstToCanbus(bArr2);
                            return;
                        }
                        return;
                    }
                    if (BaseCan.mApp.getEvtService() != null) {
                        int validMode2 = BaseCan.mApp.getEvtService().getValidMode();
                        if (validMode2 == 10 || validMode2 == 11) {
                            int validCurTrack3 = BaseCan.mApp.getEvtService().getValidCurTrack() + 1;
                            BaseCan.mApp.getEvtService().getValidTotTrack();
                            Golf7CanService.this.sendVWModeState(13, String.format("T-%02d-%02d:%02d", Integer.valueOf(validCurTrack3), Integer.valueOf(Golf7CanService.this.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime())), Integer.valueOf(Golf7CanService.this.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime()))));
                            return;
                        }
                        return;
                    }
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                Log.i(Golf7CanService.TAG, "MCU_MSG_MAIL_VOL MCU_MSG_MAIL_VOL");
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
                if (!Golf7CanService.bGolf7Enable) {
                    byte[] bArr3 = {-60, 1, 0};
                    if (zIsMuteOn) {
                        bArr3[2] = (byte) BaseCan.BIT_ON(mainVolval, 7);
                    } else {
                        bArr3[2] = mainVolval;
                    }
                    Golf7CanService.this.SendCmdLstToCanbus(bArr3);
                    return;
                }
                Golf7CanService.this.sendGolf7StatusInfor3(zIsMuteOn ? "    MUTE    " : " VOLUME: " + ((int) mainVolval));
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (Golf7CanService.this.mLogoType != 19 && Golf7CanService.this.mLogoType != 131 && Golf7CanService.this.mLogoType != 132 && Golf7CanService.this.mLogoType != 128 && Golf7CanService.this.mLogoType != 129 && ((Golf7CanService.this.mLogoType != 114 && Golf7CanService.this.mLogoType != 113) || Golf7CanService.this.mAirSupplierID != 9)) {
                        if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                            return;
                        }
                        int validMode3 = BaseCan.mApp.getEvtService().getValidMode();
                        Log.i(Golf7CanService.TAG, "****iValidMode**** == " + validMode3);
                        Golf7CanService.this.SendModeInfo(validMode3);
                        try {
                            Thread.sleep(200L);
                        } catch (InterruptedException e4) {
                            e4.printStackTrace();
                        }
                        if (validMode3 == 11 || validMode3 == 10) {
                            return;
                        }
                        Golf7CanService.this.sendGolf7StatusInfor2("");
                        return;
                    }
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    Golf7CanService.this.SendModeInfoWc(BaseCan.mApp.getEvtService().getValidMode());
                    return;
                } catch (RemoteException e5) {
                    e5.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS)) {
                intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                int intExtra = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                Golf7CanService.this.myTimerData = null;
                Golf7CanService.this.mPhoneNum = null;
                Golf7CanService.this.mSpeakTimer = null;
                Golf7CanService.this.sendBTState(null, null);
                if (intExtra >= 0 && intExtra <= 6) {
                    int i2 = intExtra & 255;
                    Golf7CanService.this.sendGolf7BTConnectedInfor(i2 >= 3);
                    Golf7CanService.this.SendPhoneInfo(i2);
                }
                Golf7CanService.this.mBTConnectState = intExtra;
                Golf7CanService.this.mHandler.sendEmptyMessage(4102);
                return;
            }
            if (action.equals(EventUtils.ACTION_MCU_CMD_EVENT)) {
                byte[] byteArrayExtra3 = intent.getByteArrayExtra(EventUtils.MCU_CMD_DATA);
                if (byteArrayExtra3 == null || byteArrayExtra3.length <= 0) {
                    return;
                }
                if (byteArrayExtra3[0] == 60) {
                    String str = new String(byteArrayExtra3, 1, byteArrayExtra3.length - 2);
                    Log.i(Golf7CanService.TAG, "strPhoneNum = " + str);
                    Golf7CanService.this.sendbnrPhoneInfor2(str);
                    if (str.length() > 0) {
                        Golf7CanService.this.mPhoneNumData = new byte[str.length()];
                        ArrayCopyUtil.arraycopy(byteArrayExtra3, 1, Golf7CanService.this.mPhoneNumData, 0, str.length());
                    }
                }
                if (byteArrayExtra3[0] == 61) {
                    Golf7CanService.this.myTimerData = new byte[3];
                    ArrayCopyUtil.arraycopy(byteArrayExtra3, 0, Golf7CanService.this.myTimerData, 0, 3);
                }
                Golf7CanService golf7CanService = Golf7CanService.this;
                golf7CanService.sendBTState(golf7CanService.mPhoneNumData, Golf7CanService.this.myTimerData);
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_INFO)) {
                if (Build.VERSION.SDK_INT >= 25) {
                    return;
                }
                if ((Golf7CanService.bGolf7Enable || Golf7CanService.this.mAirSupplierID == 6) && Golf7CanService.this.mIsCarAirShow && (byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA)) != null) {
                    Golf7CanService.this.mHandler.sendMessage(Golf7CanService.this.mHandler.obtainMessage(4096, byteArrayExtra));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                byte[] byteArrayExtra4 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra4 != null) {
                    Golf7CanService.this.bCytGolf7VWAir = true;
                    Golf7CanService.this.mHandler.sendMessage(Golf7CanService.this.mHandler.obtainMessage(4096, byteArrayExtra4));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                Golf7CanService.this.mBaseHandler.removeMessages(4097);
                Golf7CanService.this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(Golf7CanService.TAG, "onReceive WHAT_SHOW_WND");
                Golf7CanService.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals("android.intent.action.DATE_CHANGED")) {
                Log.i(Golf7CanService.TAG, "onReceive Intent.ACTION_DATE_CHANGED");
                return;
            }
            if (action.equals("android.intent.action.TIME_SET")) {
                Log.i(Golf7CanService.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
                Golf7CanService.this.sendSysRTCTimerToCan();
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT) || action.equals("com.szchoiceway.eventservice.navmode")) {
                Golf7CanService.this.updateCarAirWnd();
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_AV_STATUS)) {
                if (Golf7CanService.this.mAirSupplierID == 14) {
                    Golf7CanService.this.btSong = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                    return;
                }
                int intExtra2 = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                String stringExtra = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                if (stringExtra == null) {
                    stringExtra = "";
                }
                if (intExtra2 >= 3) {
                    Golf7CanService.this.sendGolf7PhoneInfor1("BTMUSIC");
                    Golf7CanService.this.sendGolf7BTMusicInfor1(stringExtra);
                } else {
                    Golf7CanService.this.sendGolf7PhoneInfor1("");
                    Golf7CanService.this.sendGolf7BTMusicInfor1("");
                }
            }
        }

        public boolean checkSum(byte[] byData) {
            if (byData != null && byData.length >= 2) {
                if (Golf7CanService.this.mAirSupplierID == 9) {
                    byte b = 0;
                    for (int i = 0; i < byData.length - 1; i++) {
                        b = (byte) (b + byData[i]);
                    }
                    if (((byte) ((b - 1) & 255)) == byData[byData.length - 1]) {
                        return true;
                    }
                } else {
                    byte b2 = 0;
                    for (int i2 = 1; i2 < byData.length - 1; i2++) {
                        b2 = (byte) (b2 + byData[i2]);
                    }
                    if (((byte) (b2 ^ 255)) == byData[byData.length - 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void parseCmdEvt(byte[] bybuf) {
            if (!checkSum(bybuf)) {
                Log.i(Golf7CanService.TAG, "check sum =error:: " + EventUtils.bytesToHexString(bybuf));
                return;
            }
            try {
                if (Golf7CanService.this.mProcessHandler != null) {
                    Golf7CanService.this.mProcessHandler.sendMessage(Golf7CanService.this.mProcessHandler.obtainMessage(bybuf[1], bybuf));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {-64, 8, 12, 48, 0, 0, 0, 0, 0, 0};
        if (iMode != 1) {
            if (iMode != 40) {
                if (iMode != 6) {
                    if (iMode != 7) {
                        if (iMode == 10 || iMode == 11) {
                            bArr[2] = 8;
                            bArr[3] = 19;
                        }
                    } else if (bGolf7Enable) {
                        sendGolf7StatusInfor1(35, "");
                    } else {
                        bArr[2] = 11;
                        bArr[3] = 64;
                    }
                } else if (bGolf7Enable) {
                    sendGolf7StatusInfor1(10, "");
                } else {
                    bArr[2] = 5;
                    bArr[3] = 64;
                }
            } else if (bGolf7Enable) {
                sendGolf7StatusInfor1(12, "");
            } else {
                bArr[2] = 7;
                bArr[3] = 48;
            }
        } else if (!bGolf7Enable) {
            bArr[2] = 1;
            bArr[3] = 1;
        }
        if (!bGolf7Enable) {
            SendCmdLstToCanbus(bArr);
        }
        SendRadioInfo(iMode);
    }

    public void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            if (this.mLogoType != 19 && this.mLogoType != 131 && this.mLogoType != 132 && this.mLogoType != 128 && this.mLogoType != 129 && ((this.mLogoType != 114 && this.mLogoType != 113) || this.mAirSupplierID != 9)) {
                if (iMode == 1) {
                    if (bGolf7Enable) {
                        byte radioBand = (byte) mApp.getEvtService().getRadioBand();
                        if (radioBand <= 2) {
                            sendGolf7StatusInfor1((byte) (radioBand + 1), String.format("%02d.%02d", Integer.valueOf(mApp.getEvtService().getRadioFreq() / 100), Integer.valueOf(mApp.getEvtService().getRadioFreq() % 100)));
                            return;
                        } else {
                            sendGolf7StatusInfor1((byte) (radioBand + 1), String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(mApp.getEvtService().getRadioFreq())));
                            return;
                        }
                    }
                    byte[] bArr = {-64, 8, 1, 1, 0, 0, 0, 0, 0, 0};
                    byte radioBand2 = (byte) mApp.getEvtService().getRadioBand();
                    if (radioBand2 <= 2) {
                        bArr[4] = (byte) (radioBand2 + 1);
                        bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                        bArr[6] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                        bArr[7] = (byte) (mApp.getEvtService().getRadioNum() + 1);
                    } else {
                        if (radioBand2 == 3) {
                            bArr[4] = 17;
                        } else {
                            bArr[4] = 18;
                        }
                        bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                        bArr[6] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                        bArr[7] = (byte) (mApp.getEvtService().getRadioNum() + 1);
                    }
                    SendCmdLstToCanbus(bArr);
                    return;
                }
                return;
            }
            if (iMode == 1) {
                byte[] bArr2 = {-124, 5, 1, 0, 0, 0, 0};
                boolean radioSteroIconState = mApp.getEvtService().getRadioSteroIconState();
                bArr2[3] = 0;
                if (radioSteroIconState) {
                    bArr2[3] = (byte) BIT_ON(bArr2[3], 0);
                }
                byte radioBand3 = (byte) mApp.getEvtService().getRadioBand();
                if (radioBand3 <= 2) {
                    sendVWModeState(radioBand3 + 1, String.format("CH%d %02d.%02d", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq() / 100), Integer.valueOf(mApp.getEvtService().getRadioFreq() % 100)));
                } else {
                    sendVWModeState(radioBand3 + 1, String.format("CH%d %d", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq())));
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendGolf7StatusInfor1(int mode, String strInfor) {
        if (bGolf7Enable) {
            if (mode == 1) {
                strInfor = "FM1 " + strInfor;
            } else if (mode == 2) {
                strInfor = "FM2 " + strInfor;
            } else if (mode == 3) {
                strInfor = "FM3 " + strInfor;
            } else if (mode == 4) {
                strInfor = "AM1 " + strInfor;
            } else if (mode == 5) {
                strInfor = "AM2 " + strInfor;
            } else if (mode != 35) {
                switch (mode) {
                    case 10:
                        if (!strInfor.equals("BLUETOOTH") && !strInfor.equals("BT MUSIC")) {
                            strInfor.equals("PHONE LINK");
                        }
                        strInfor = "PHONE " + strInfor;
                        break;
                    case 11:
                        strInfor = "IPod " + strInfor;
                        break;
                    case 12:
                        strInfor = "AUX " + strInfor;
                        break;
                    case 13:
                        if (!strInfor.equals("MUSIC")) {
                            strInfor.equals("MOVIE");
                        }
                        break;
                    case 14:
                        strInfor = strInfor + " SDCard";
                        break;
                }
            } else {
                strInfor = "A2DP " + strInfor;
            }
            byte[] bArr = new byte[27];
            bArr[0] = -111;
            bArr[1] = 0;
            bArr[2] = 0;
            byte[] bytes = null;
            try {
                bytes = strInfor.getBytes("UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            for (int i = 0; i <= 23; i++) {
                if (bytes != null && bytes.length > i) {
                    bArr[i + 3] = bytes[i];
                } else {
                    bArr[i + 3] = 32;
                }
            }
            bArr[26] = 0;
            sendVWCanData(bArr);
        }
    }

    public void sendGolf7StatusInfor2(String strInfor) {
        byte[] bytes;
        byte[] bArr = new byte[26];
        bArr[0] = -110;
        bArr[1] = 0;
        try {
            bytes = strInfor.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            bytes = null;
        }
        for (int i = 0; i <= 23; i++) {
            if (bytes != null && bytes.length > i) {
                bArr[i + 2] = bytes[i];
            } else {
                bArr[i + 2] = 32;
            }
        }
        bArr[25] = 0;
        sendVWCanData(bArr);
    }

    public void sendGolf7StatusInfor3(String strInfor) {
        if (bGolf7Enable) {
            byte[] bArr = new byte[26];
            bArr[0] = -109;
            bArr[1] = 0;
            byte[] bytes = null;
            try {
                bytes = strInfor.getBytes("UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            for (int i = 0; i <= 23; i++) {
                if (bytes != null && bytes.length > i) {
                    bArr[i + 2] = bytes[i];
                } else {
                    bArr[i + 2] = 32;
                }
            }
            bArr[25] = 0;
            sendVWCanData(bArr);
        }
    }

    public void sendGolf7StatusInfor4(String strInfor) {
        if (bGolf7Enable) {
            byte[] bArr = new byte[26];
            bArr[0] = -108;
            bArr[1] = 0;
            byte[] bytes = null;
            try {
                bytes = strInfor.getBytes("UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            for (int i = 0; i <= 23; i++) {
                if (bytes != null && bytes.length > i) {
                    bArr[i + 2] = bytes[i];
                } else {
                    bArr[i + 2] = 32;
                }
            }
            bArr[25] = 0;
            sendVWCanData(bArr);
        }
    }

    public void sendGolf7BTConnectedInfor(boolean connected) {
        if (bGolf7Enable) {
            byte[] bArr = new byte[11];
            bArr[0] = -26;
            if (connected) {
                bArr[1] = 64;
                bArr[3] = 5;
                bArr[4] = 5;
            }
            sendVWCanData(bArr);
        }
    }

    public void sendBTState(byte[] byPhoneNum, byte[] byTimer) {
        if (!bGolf7Enable || mApp == null || mApp.getEvtService() == null) {
            return;
        }
        if (byPhoneNum != null) {
            this.mPhoneNum = (byte[]) byPhoneNum.clone();
        }
        if (byTimer != null) {
            this.mSpeakTimer = (byte[]) byTimer.clone();
        }
        try {
            String string = "";
            if (bGolf7Enable && mApp.getEvtService().GetBTStatus() <= 3) {
                if (mApp.getEvtService().getBTMusicStatus() < 3) {
                    sendGolf7PhoneInfor1("");
                    sendGolf7PhoneInfor2(null);
                    return;
                }
                return;
            }
            if (mApp.getEvtService().GetBTStatus() >= 4) {
                byte[] bArr = this.mSpeakTimer;
                if (bArr == null) {
                    int iGetBTStatus = mApp.getEvtService().GetBTStatus();
                    if (iGetBTStatus == 4) {
                        string = this.mContext.getString(R.string.lbl_outgoing);
                    } else if (iGetBTStatus == 5) {
                        string = this.mContext.getString(R.string.lbl_incoming);
                    } else if (iGetBTStatus == 6) {
                        string = this.mContext.getString(R.string.lbl_speaking);
                    }
                } else if (bArr.length >= 2) {
                    string = String.format("%02d:%02d", Byte.valueOf(bArr[1]), Byte.valueOf(this.mSpeakTimer[2]));
                }
                sendGolf7PhoneInfor1(string);
            }
            byte[] bArr2 = this.mPhoneNum;
            if (bArr2 != null) {
                sendGolf7PhoneInfor2(bArr2);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void clearPhoneNumTimer() {
        this.mPhoneNum = null;
        this.mSpeakTimer = null;
    }

    public void sendGolf7PhoneInfor1(String strPhoneInfor) {
        byte[] bytes;
        byte[] bArr = new byte[26];
        bArr[0] = -107;
        bArr[1] = 0;
        try {
            bytes = strPhoneInfor.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            bytes = null;
        }
        for (int i = 0; i <= 23; i++) {
            if (bytes != null && bytes.length > i) {
                bArr[i + 2] = bytes[i];
            } else {
                bArr[i + 2] = 32;
            }
        }
        bArr[25] = 0;
        sendVWCanData(bArr);
    }

    public void sendGolf7BTMusicInfor1(String strPhoneInfor) {
        byte[] bytes;
        byte[] bArr = new byte[26];
        bArr[0] = -106;
        bArr[1] = 0;
        try {
            bytes = strPhoneInfor.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            bytes = null;
        }
        for (int i = 0; i <= 23; i++) {
            if (bytes != null && bytes.length > i) {
                bArr[i + 2] = bytes[i];
            } else {
                bArr[i + 2] = 32;
            }
        }
        bArr[25] = 0;
        sendVWCanData(bArr);
    }

    public void sendGolf7PhoneInfor2(byte[] phoneNum) {
        byte[] bArr = new byte[26];
        bArr[0] = -106;
        bArr[1] = 0;
        for (int i = 0; i <= 23; i++) {
            if (phoneNum != null && phoneNum.length > i) {
                bArr[i + 2] = phoneNum[i];
            } else {
                bArr[i + 2] = 32;
            }
        }
        bArr[25] = 0;
        sendVWCanData(bArr);
    }

    public void SendPhoneInfo(int iBtStatus) {
        if (bGolf7Enable) {
            return;
        }
        if (iBtStatus <= 3) {
            sendbnrPhoneInfor2("");
        }
        byte[] bArr = {-59, 2, 84, 0};
        if (iBtStatus < 3) {
            bArr[2] = 0;
            bArr[3] = 0;
        } else if (iBtStatus == 3) {
            bArr[3] = 48;
        } else if (iBtStatus == 4) {
            bArr[3] = 50;
        } else if (iBtStatus == 5) {
            bArr[3] = 49;
        } else if (iBtStatus == 6) {
            bArr[3] = 52;
        }
        SendCmdLstToCanbus(bArr);
    }

    public void sendbnrPhoneInfor2(String strphoneNum) {
        if (bGolf7Enable) {
            return;
        }
        int i = 0;
        if (this.mAirSupplierID == 14) {
            byte[] bArr = new byte[(strphoneNum.length() * 2) + 4];
            bArr[0] = -54;
            bArr[1] = (byte) ((strphoneNum.length() * 2) + 2);
            bArr[2] = 3;
            bArr[3] = 1;
            byte[] bArrChartoASCII = ChartoASCII(strphoneNum);
            while (i < bArrChartoASCII.length) {
                bArr[i + 4] = bArrChartoASCII[i];
                i++;
            }
            SendCmdLstToCanbus(bArr);
            return;
        }
        byte[] bArr2 = new byte[15];
        bArr2[0] = -54;
        bArr2[1] = 13;
        bArr2[2] = 3;
        bArr2[3] = 3;
        byte[] bytes = null;
        try {
            bytes = strphoneNum.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        while (i <= 10) {
            if (bytes != null && bytes.length > i) {
                bArr2[i + 4] = bytes[i];
            } else {
                bArr2[i + 4] = 32;
            }
            i++;
        }
        SendCmdLstToCanbus(bArr2);
    }

    public void SetRadarData(byte[] byData) {
        if (this.mCarType == 142 || this.mCarType == 141) {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(4152, byData));
        }
    }

    public void sendSysRTCTimerToCan() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        calendar.get(13);
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        if (bGolf7Enable) {
            byte[] bArr = {-53, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};
            bArr[2] = (byte) i;
            bArr[3] = (byte) i2;
            bArr[4] = 0;
            bArr[5] = 0;
            if (DateFormat.is24HourFormat(this.mContext)) {
                bArr[6] = 1;
            } else {
                bArr[6] = 0;
            }
            bArr[7] = (byte) ((i3 <= 2000 ? 0 : i3 - 2000) & 255);
            bArr[8] = (byte) (i4 + 1);
            bArr[9] = (byte) i5;
            bArr[10] = (byte) (stGolf7TimerInfo.iFormat + 1);
            sendVWCanData(bArr);
            return;
        }
        byte[] bArr2 = {-90, 7, 0, 0, 0, 0, 0, 0, 1};
        bArr2[2] = (byte) (i3 <= 2000 ? 0 : i3 - 2000);
        bArr2[3] = (byte) (i4 + 1);
        bArr2[4] = (byte) i5;
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr2[5] = (byte) calendar.get(11);
        } else {
            bArr2[5] = (byte) (calendar.get(11) | 128);
        }
        bArr2[6] = (byte) calendar.get(12);
        bArr2[7] = (byte) calendar.get(13);
        bArr2[8] = (byte) stGolf7TimerInfo.iFormat;
        SendCmdLstToCanbus(bArr2);
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 2, 51, 0};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.DaZhong.Golf7CanService.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    Golf7CanService.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.DaZhong.Golf7CanService.2.1
                        public void OnHandleCanBackLightInfoCmd(byte[] bydata) {
                        }

                        public void OnHandleCanBodyConv_ConsumersWarningInfoCmd(byte[] bydata) {
                        }

                        public void OnHandleCanBodyReportsWarningInfoCmd(byte[] bydata) {
                        }

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                Golf7CanService.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            if (Golf7CanService.this.mAirSupplierID == 9 && bArr.length > 2) {
                                Golf7CanService.this.SendHiworldAck(bArr[1]);
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(Golf7CanService.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            if (Golf7CanService.this.mLogoType == 19 || Golf7CanService.this.mLogoType == 131 || Golf7CanService.this.mLogoType == 132 || Golf7CanService.this.mLogoType == 128 || Golf7CanService.this.mLogoType == 129 || ((Golf7CanService.this.mLogoType == 114 || Golf7CanService.this.mLogoType == 113) && Golf7CanService.this.mAirSupplierID == 9)) {
                                byte b = bydata[1];
                                if (b == -16) {
                                    Golf7CanService.onGolf7CanBusVerInfo(bydata);
                                    return;
                                }
                                if (b == 18) {
                                    onWCCarInfor(bydata);
                                    return;
                                }
                                if (b == 19) {
                                    onCarSpeedEvt(bydata);
                                    return;
                                } else if (b == 114) {
                                    onCarInforEvt(bydata);
                                    return;
                                } else {
                                    if (b != 115) {
                                        return;
                                    }
                                    onAirInforEvt(bydata);
                                    return;
                                }
                            }
                            byte b2 = bydata[1];
                            if (b2 == -123) {
                                Golf7CanService.onGolf7ESCSystemInfo(bydata);
                                return;
                            }
                            if (b2 == -122) {
                                Golf7CanService.onGolf7DrivingModeInfo(bydata);
                                return;
                            }
                            if (b2 == -63) {
                                Golf7CanService.onGolf7UnitInfo(bydata);
                                return;
                            }
                            if (b2 == -62) {
                                Golf7CanService.onGolf7TimerInfo(bydata);
                                return;
                            }
                            if (b2 == 80) {
                                OnHandleCanDrivingDataInfoCmd(bydata);
                                return;
                            }
                            if (b2 != 81) {
                                switch (b2) {
                                    case -16:
                                        Golf7CanService.onGolf7CanBusVerInfo(bydata);
                                        break;
                                    case 25:
                                        Golf7CanService.this.onGolf7EngineSpeed(bydata);
                                        break;
                                    case 30:
                                        Golf7CanService.onGolf7ServiceDev(bydata);
                                        break;
                                    case 31:
                                        Golf7CanService.onGolf7ServiceNumer(bydata);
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
                                        OnHandleCanRadarInfoCmd(bydata);
                                        break;
                                    case 38:
                                        OnHandleCanTimerInfoCmd(bydata);
                                        break;
                                    case 39:
                                        OnHandleCanOusideTempCmd(bydata);
                                        break;
                                    case 40:
                                        OnHandleCanRearAirCmd(bydata);
                                        break;
                                    case 41:
                                        OnHandleCanWheelTrackCmd(bydata);
                                        break;
                                    case 112:
                                        OnHandleCanTurnLightCmd(bydata);
                                        break;
                                    case 118:
                                        Golf7CanService.onGolf7MFDInfo(bydata);
                                        break;
                                    default:
                                        switch (b2) {
                                            case 17:
                                                Golf7CanService.this.onGolf7CarInfor(bydata);
                                                break;
                                            case 18:
                                                Golf7CanService.this.onGolf7DoorInfor(bydata);
                                                break;
                                            case 19:
                                                Golf7CanService.onGolf7SinceStart(bydata);
                                                break;
                                            case 20:
                                                Golf7CanService.onGolf7LongTime(bydata);
                                                break;
                                            case 21:
                                                Golf7CanService.onGolf7SinceRefuelling(bydata);
                                                break;
                                            case 22:
                                                if (Golf7CanService.bGolf7Enable) {
                                                    Golf7CanService.onGolf7Convconsumers(bydata);
                                                } else {
                                                    OnHandleCanSpeedInfoCmd(bydata);
                                                }
                                                break;
                                            default:
                                                switch (b2) {
                                                    case 47:
                                                        OnHandleCanKeyCmd2(bydata);
                                                        break;
                                                    case 48:
                                                        OnHandleCanVersionCmd(bydata);
                                                        break;
                                                    case 49:
                                                        onGolf7AirInfo(bydata);
                                                        break;
                                                    default:
                                                        switch (b2) {
                                                            case 64:
                                                                OnHandleCanCarBodyStatusInfoCmd(bydata);
                                                                break;
                                                            case 65:
                                                                Golf7CanService.this.onRadarInforEvt1(bydata);
                                                                break;
                                                            case 66:
                                                                Golf7CanService.this.onRadarInforEvt(bydata);
                                                                break;
                                                            default:
                                                                switch (b2) {
                                                                    case 69:
                                                                        Golf7CanService.onGolf7CarStatusnfo(bydata);
                                                                        break;
                                                                    case 70:
                                                                        Golf7CanService.onGolf7CarTypresInfo(bydata);
                                                                        break;
                                                                    case 71:
                                                                        Golf7CanService.onGolf7AssistanceInfo(bydata);
                                                                        break;
                                                                    default:
                                                                        switch (b2) {
                                                                            case 96:
                                                                                OnHandleCanBodyMessageWarningCmd(bydata);
                                                                                break;
                                                                            case 97:
                                                                                OnHandleCanBodyReportsWarningInfoCmd(bydata);
                                                                                break;
                                                                            case 98:
                                                                                OnHandleCanBodyConv_ConsumersWarningInfoCmd(bydata);
                                                                                break;
                                                                            case 99:
                                                                                OnHandleCanServiceInfoCmd(bydata);
                                                                                break;
                                                                            case 100:
                                                                                Golf7CanService.onGolf7OpenClosingInfo(bydata);
                                                                                break;
                                                                            default:
                                                                                switch (b2) {
                                                                                    case 103:
                                                                                        Golf7CanService.onGolf7LightInfo2(bydata);
                                                                                        break;
                                                                                    case 104:
                                                                                        Golf7CanService.onGolf7LightInfo(bydata);
                                                                                        break;
                                                                                    case 105:
                                                                                        Golf7CanService.onGolf7MirrorsWipersInfo(bydata);
                                                                                        break;
                                                                                }
                                                                                break;
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanCarEngineSpeedCmd(bydata);
                        }

                        /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:85:0x0304  */
                        /* JADX WARN: Code duplicated, block: B:88:0x0323  */
                        /* JADX WARN: Code duplicated, block: B:89:0x032d  */
                        /* JADX WARN: Code duplicated, block: B:91:0x0330  */
                        /* JADX WARN: Code duplicated, block: B:93:0x0347  */
                        /* JADX WARN: Code duplicated, block: B:96:0x036d  */
                        /* JADX WARN: Code duplicated, block: B:99:0x0387  */
                        private void onGolf7AirInfo(byte[] bydata) {
                            String strLoadTempText;
                            boolean z;
                            String strLoadTempText2;
                            int i;
                            Intent intent;
                            Log.i(Golf7CanService.TAG, "onGolf7AirInfo " + EventUtils.bytesToHexString(bydata));
                            if (Golf7CanService.this.mLogoType == 153 || Golf7CanService.this.mLogoType == 154) {
                                Log.i(Golf7CanService.TAG, "onGolf7AirInfo bCytGolf7VWAir = " + Golf7CanService.this.bCytGolf7VWAir);
                                if (Golf7CanService.this.bCytGolf7VWAir || bydata.length < 14) {
                                    return;
                                }
                                if ((bydata[2] & 64) > 0) {
                                    Golf7CanService.this.mCarAirState.bAirOn = true;
                                } else {
                                    Golf7CanService.this.mCarAirState.bAirOn = false;
                                }
                                if ((bydata[2] & 32) > 0) {
                                    Golf7CanService.this.mCarAirState.bAcMax = true;
                                } else {
                                    Golf7CanService.this.mCarAirState.bAcMax = false;
                                }
                                if ((bydata[2] & 8) > 0) {
                                    Golf7CanService.this.mCarAirState.bSmallAutoOn = true;
                                } else {
                                    Golf7CanService.this.mCarAirState.bSmallAutoOn = false;
                                }
                                if ((bydata[2] & 4) > 0) {
                                    Golf7CanService.this.mCarAirState.bDualOn = true;
                                } else {
                                    Golf7CanService.this.mCarAirState.bDualOn = false;
                                }
                                if ((bydata[3] & 128) > 0) {
                                    Golf7CanService.this.mCarAirState.bRearLock = true;
                                } else {
                                    Golf7CanService.this.mCarAirState.bRearLock = false;
                                }
                                if ((bydata[3] & 64) > 0) {
                                    Golf7CanService.this.mCarAirState.bAcOn = true;
                                } else {
                                    Golf7CanService.this.mCarAirState.bAcOn = false;
                                }
                                Golf7CanService.this.mCarAirState.m_byTempUnit = (bydata[3] >> 5) & 1;
                                if ((bydata[3] & 16) > 0) {
                                    Golf7CanService.this.mCarAirState.bOutCircleOn = true;
                                } else {
                                    Golf7CanService.this.mCarAirState.bOutCircleOn = false;
                                }
                                if ((bydata[4] & 32) > 0) {
                                    Golf7CanService.this.mCarAirState.bRearOn = true;
                                } else {
                                    Golf7CanService.this.mCarAirState.bRearOn = false;
                                }
                                Golf7CanService.this.mCarAirState.byRightAQSLevel = (bydata[4] >> 2) & 3;
                                Golf7CanService.this.mCarAirState.byLeftAQSLevel = bydata[4] & 3;
                                Golf7CanService.this.mCarAirState.bFanDirection = false;
                                Golf7CanService.this.mCarAirState.bMaxFrontOn = false;
                                Golf7CanService.this.mCarAirState.bFunDirectHead = false;
                                Golf7CanService.this.mCarAirState.bFunDirectLevel = false;
                                Golf7CanService.this.mCarAirState.bFunDirectFoot = false;
                                byte b = bydata[6];
                                if (b == 1) {
                                    Golf7CanService.this.mCarAirState.bFanDirection = true;
                                } else if (b == 2) {
                                    Golf7CanService.this.mCarAirState.bMaxFrontOn = true;
                                } else if (b == 3) {
                                    Golf7CanService.this.mCarAirState.bFunDirectFoot = true;
                                } else if (b == 5) {
                                    Golf7CanService.this.mCarAirState.bFunDirectLevel = true;
                                    Golf7CanService.this.mCarAirState.bFunDirectFoot = true;
                                } else if (b == 6) {
                                    Golf7CanService.this.mCarAirState.bFunDirectLevel = true;
                                } else {
                                    switch (b) {
                                        case 11:
                                            Golf7CanService.this.mCarAirState.bFunDirectHead = true;
                                            break;
                                        case 12:
                                            Golf7CanService.this.mCarAirState.bFunDirectHead = true;
                                            Golf7CanService.this.mCarAirState.bFunDirectFoot = true;
                                            break;
                                        case 13:
                                            Golf7CanService.this.mCarAirState.bFunDirectHead = true;
                                            Golf7CanService.this.mCarAirState.bFunDirectLevel = true;
                                            break;
                                        case 14:
                                            Golf7CanService.this.mCarAirState.bFunDirectHead = true;
                                            Golf7CanService.this.mCarAirState.bFunDirectLevel = true;
                                            Golf7CanService.this.mCarAirState.bFunDirectFoot = true;
                                            break;
                                    }
                                }
                                Golf7CanService.this.mCarAirState.byFunStrength = (byte) (bydata[7] & 15);
                                int i2 = bydata[8] & 255;
                                int i3 = bydata[9] & 255;
                                if (i2 == 254) {
                                    strLoadTempText = Golf7CanService.this.mContext.getString(R.string.lbl_lo);
                                } else if (i2 == 255) {
                                    strLoadTempText = Golf7CanService.this.mContext.getString(R.string.lbl_hi);
                                } else if (Golf7CanService.this.mCarAirState.m_byTempUnit == 1) {
                                    strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), (((double) i2) * 0.5d) + "°C", Golf7CanService.this.mbTmpUnitC);
                                } else {
                                    strLoadTempText = ((int) (((double) i2) * 0.5d)) + "°F";
                                }
                                if (!Golf7CanService.this.mCarAirState.bAirOn) {
                                    strLoadTempText = "";
                                }
                                Golf7CanService.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                                if (i3 == 254) {
                                    strLoadTempText2 = Golf7CanService.this.mContext.getString(R.string.lbl_lo);
                                } else {
                                    if (i3 == 255) {
                                        strLoadTempText2 = Golf7CanService.this.mContext.getString(R.string.lbl_hi);
                                    } else {
                                        z = true;
                                        if (Golf7CanService.this.mCarAirState.m_byTempUnit == 1) {
                                            strLoadTempText2 = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), (((double) i3) * 0.5d) + "°C", Golf7CanService.this.mbTmpUnitC);
                                        } else {
                                            strLoadTempText2 = ((int) (((double) i3) * 0.5d)) + "°F";
                                        }
                                    }
                                    if (!Golf7CanService.this.mCarAirState.bAirOn) {
                                        strLoadTempText2 = "";
                                    }
                                    Golf7CanService.this.mCarAirState.m_byRighTemp = strLoadTempText2;
                                    ArrayCopyUtil.arraycopy(bydata, 0, Golf7CanService.mAirDataold, 0, 12);
                                    if (Arrays.equals(Golf7CanService.mAirData, Golf7CanService.mAirDataold)) {
                                        z = false;
                                    } else {
                                        ArrayCopyUtil.arraycopy(Golf7CanService.mAirDataold, 0, Golf7CanService.mAirData, 0, 12);
                                    }
                                    if (z) {
                                        Golf7CanService.this.mHandler.sendEmptyMessage(4096);
                                        if (!Golf7CanService.this.mCarAirState.bAirOn) {
                                            Golf7CanService.this.mCarAirState.m_byRighTemp = "";
                                            Golf7CanService.this.mCarAirState.m_byLeftTemp = "";
                                        }
                                        intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, Golf7CanService.this.mCarAirState);
                                        if (BaseCan.mApp != null) {
                                            BaseCan.mApp.getApplicationContext().sendBroadcastAsUser(intent, UserHandle.ALL);
                                        }
                                    }
                                    i = bydata[13] & 255;
                                    if (Golf7CanService.this.iOutsideTmpBK != i) {
                                        Golf7CanService.this.iOutsideTmpBK = i;
                                        String str = ((((double) i) * 0.5d) - 40.0d) + "℃";
                                        Log.i(Golf7CanService.TAG, "outsideTemp = " + str);
                                        String strLoadTempText3 = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), str, Golf7CanService.this.mbTmpUnitC);
                                        Intent intent2 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                        intent2.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText3);
                                        Golf7CanService.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                    }
                                }
                                z = true;
                                if (!Golf7CanService.this.mCarAirState.bAirOn) {
                                    strLoadTempText2 = "";
                                }
                                Golf7CanService.this.mCarAirState.m_byRighTemp = strLoadTempText2;
                                ArrayCopyUtil.arraycopy(bydata, 0, Golf7CanService.mAirDataold, 0, 12);
                                if (Arrays.equals(Golf7CanService.mAirData, Golf7CanService.mAirDataold)) {
                                    ArrayCopyUtil.arraycopy(Golf7CanService.mAirDataold, 0, Golf7CanService.mAirData, 0, 12);
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    Golf7CanService.this.mHandler.sendEmptyMessage(4096);
                                    if (!Golf7CanService.this.mCarAirState.bAirOn) {
                                        Golf7CanService.this.mCarAirState.m_byRighTemp = "";
                                        Golf7CanService.this.mCarAirState.m_byLeftTemp = "";
                                    }
                                    intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                    intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, Golf7CanService.this.mCarAirState);
                                    if (BaseCan.mApp != null) {
                                        BaseCan.mApp.getApplicationContext().sendBroadcastAsUser(intent, UserHandle.ALL);
                                    }
                                }
                                i = bydata[13] & 255;
                                if (Golf7CanService.this.iOutsideTmpBK != i) {
                                    Golf7CanService.this.iOutsideTmpBK = i;
                                    String str2 = ((((double) i) * 0.5d) - 40.0d) + "℃";
                                    Log.i(Golf7CanService.TAG, "outsideTemp = " + str2);
                                    String strLoadTempText4 = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), str2, Golf7CanService.this.mbTmpUnitC);
                                    Intent intent3 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                    intent3.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText4);
                                    Golf7CanService.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                }
                            }
                        }

                        private void onWCCarInfor(byte[] bydata) {
                            if (bydata.length < 11) {
                                return;
                            }
                            if (Golf7CanService.this.mLogoType == 19 || Golf7CanService.this.mLogoType == 131 || Golf7CanService.this.mLogoType == 132 || Golf7CanService.this.mLogoType == 128 || Golf7CanService.this.mLogoType == 129 || ((Golf7CanService.this.mLogoType == 114 || Golf7CanService.this.mLogoType == 113) && Golf7CanService.this.mAirSupplierID == 9)) {
                                if ((bydata[8] & 128) > 0) {
                                    Golf7CanService.mCarAirStruct.bLowResidualOilContent = true;
                                } else {
                                    Golf7CanService.mCarAirStruct.bLowResidualOilContent = false;
                                }
                                if ((bydata[8] & 64) > 0) {
                                    Golf7CanService.mCarAirStruct.bLowBatteryVoltage = true;
                                } else {
                                    Golf7CanService.mCarAirStruct.bLowBatteryVoltage = false;
                                }
                                if ((bydata[8] & 32) > 0) {
                                    Golf7CanService.mCarAirStruct.bNotDrivingBelt = true;
                                } else {
                                    Golf7CanService.mCarAirStruct.bNotDrivingBelt = false;
                                }
                                Log.i(Golf7CanService.TAG, "onRefreshWcCarInfo:service " + Golf7CanService.mCarAirStruct.bNotDrivingBelt);
                                if ((bydata[8] & 16) > 0) {
                                    Golf7CanService.mCarAirStruct.bLowCleaning_Solution = true;
                                } else {
                                    Golf7CanService.mCarAirStruct.bLowCleaning_Solution = false;
                                }
                                Golf7CanService.mCarAirStruct.dwBatteryVoltage = (int) ((((double) (bydata[10] & 255)) + (((double) (bydata[11] & 255)) * 0.01d)) * 100.0d);
                                Golf7CanService.mCarAirStruct.dwResidualOilContent = bydata[9] & 255;
                                Intent intent = new Intent(CanUtils.CAN_CAR_BASIC_EX_INFO);
                                if (Golf7CanService.this.mContext != null) {
                                    Golf7CanService.this.mContext.sendBroadcast(intent);
                                }
                            }
                        }

                        private void onCarSpeedEvt(byte[] byData) {
                            if ((Golf7CanService.this.mLogoType == 19 || Golf7CanService.this.mLogoType == 131 || Golf7CanService.this.mLogoType == 132 || Golf7CanService.this.mLogoType == 128 || Golf7CanService.this.mLogoType == 129 || ((Golf7CanService.this.mLogoType == 114 || Golf7CanService.this.mLogoType == 113) && Golf7CanService.this.mAirSupplierID == 9)) && byData.length >= 12) {
                                Golf7CanService.this.byEngineSpeedH = byData[10];
                                Golf7CanService.this.byEngineSpeedL = byData[11];
                                byte[] bArr = {(byte) Golf7CanService.this.iCarSpeed, Golf7CanService.this.byEngineSpeedH, Golf7CanService.this.byEngineSpeedL};
                                Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                                Golf7CanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                Golf7CanService.mCarAirStruct.dwmileage = ((byData[2] & 255) * 65536) + ((byData[3] & 255) * 256) + (byData[4] & 255);
                                Intent intent2 = new Intent(CanUtils.CAN_CAR_BASIC_EX_INFO);
                                if (Golf7CanService.this.mContext != null) {
                                    Golf7CanService.this.mContext.sendBroadcast(intent2);
                                }
                            }
                        }

                        private void onAirInforEvt(byte[] bydata) {
                            if (bydata.length < 10) {
                                return;
                            }
                            int i = (int) ((((double) (bydata[8] & 255)) * 0.5d) - 40.0d);
                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                            Golf7CanService.this.mContext.sendBroadcast(intent);
                            Golf7CanService.mCarAirStruct.outsideTemp = i;
                            if ((bydata[9] & 4) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 2);
                                Golf7CanService.mCarAirStruct.bFrontCoverOn = true;
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2);
                                Golf7CanService.mCarAirStruct.bFrontCoverOn = false;
                            }
                            if ((8 & bydata[9]) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 3);
                                Golf7CanService.mCarAirStruct.bRearCoverOn = true;
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3);
                                Golf7CanService.mCarAirStruct.bRearCoverOn = false;
                            }
                            if ((bydata[9] & 16) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 4);
                                Golf7CanService.mCarAirStruct.bRightRearOn = true;
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4);
                                Golf7CanService.mCarAirStruct.bRightRearOn = false;
                            }
                            if ((bydata[9] & 32) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 5);
                                Golf7CanService.mCarAirStruct.bLeftRearOn = true;
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5);
                                Golf7CanService.mCarAirStruct.bLeftRearOn = false;
                            }
                            if ((bydata[9] & 128) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 6);
                                Golf7CanService.mCarAirStruct.bRightFrontOn = true;
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6);
                                Golf7CanService.mCarAirStruct.bRightFrontOn = false;
                            }
                            if ((bydata[9] & 64) > 0) {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_ON(BaseCan.mbyDoorData, 7);
                                Golf7CanService.mCarAirStruct.bLeftFrontOn = true;
                            } else {
                                BaseCan.mbyDoorData = (byte) BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7);
                                Golf7CanService.mCarAirStruct.bLeftFrontOn = false;
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent2 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent2.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                Golf7CanService.this.mContext.sendBroadcast(intent2);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:101:0x02e6  */
                        /* JADX WARN: Code duplicated, block: B:104:0x02ee  */
                        /* JADX WARN: Code duplicated, block: B:107:0x02f6  */
                        /* JADX WARN: Code duplicated, block: B:110:0x02fe  */
                        /* JADX WARN: Code duplicated, block: B:113:0x0306  */
                        /* JADX WARN: Code duplicated, block: B:116:0x030e  */
                        /* JADX WARN: Code duplicated, block: B:120:0x0347 A[Catch: RemoteException -> 0x0355, TRY_LEAVE, TryCatch #1 {RemoteException -> 0x0355, blocks: (B:118:0x033b, B:120:0x0347), top: B:127:0x033b }] */
                        /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:95:0x02d6  */
                        /* JADX WARN: Code duplicated, block: B:98:0x02de  */
                        private void onCarInforEvt(byte[] byData) {
                            byte b;
                            byte[] bArr;
                            Log.i(Golf7CanService.TAG, "onCarInforEvt: " + EventUtils.bytesToHexString(byData));
                            if (byData.length < 16) {
                                return;
                            }
                            if ((byData[2] & 8) > 0) {
                                Golf7CanService.mCarAirStruct.bHandbrakeOn = true;
                            } else {
                                Golf7CanService.mCarAirStruct.bHandbrakeOn = false;
                            }
                            Golf7CanService.this.iCarSpeed = byData[3];
                            byte[] bArr2 = {(byte) Golf7CanService.this.iCarSpeed, Golf7CanService.this.byEngineSpeedH, Golf7CanService.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr2);
                            Golf7CanService.this.mContext.sendBroadcast(intent);
                            switch (byData[4]) {
                                case 1:
                                    if (SystemClock.elapsedRealtime() - Golf7CanService.this.mCurTick > 200) {
                                        BaseCan.g_byKeyVal = 18;
                                        if (Golf7CanService.this.mContext != null) {
                                            Golf7CanService.this.sendBroadcastCanKeyExtra(Golf7CanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                        }
                                        Golf7CanService.this.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 2:
                                    if (SystemClock.elapsedRealtime() - Golf7CanService.this.mCurTick > 200) {
                                        BaseCan.g_byKeyVal = 19;
                                        if (Golf7CanService.this.mContext != null) {
                                            Golf7CanService.this.sendBroadcastCanKeyExtra(Golf7CanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                        }
                                        Golf7CanService.this.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 3:
                                    if (SystemClock.elapsedRealtime() - Golf7CanService.this.mCurTick > 400) {
                                        BaseCan.g_byKeyVal = 17;
                                        if (Golf7CanService.this.mContext != null) {
                                            Golf7CanService.this.sendBroadcastCanKeyExtra(Golf7CanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                        }
                                        Golf7CanService.this.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 5:
                                    if (SystemClock.elapsedRealtime() - Golf7CanService.this.mCurTick > 200) {
                                        BaseCan.g_byKeyVal = 23;
                                        if (Golf7CanService.this.mContext != null) {
                                            Golf7CanService.this.sendBroadcastCanKeyExtra(Golf7CanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                        }
                                        Golf7CanService.this.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 6:
                                    if (SystemClock.elapsedRealtime() - Golf7CanService.this.mCurTick > 200) {
                                        BaseCan.g_byKeyVal = 22;
                                        if (Golf7CanService.this.mContext != null) {
                                            Golf7CanService.this.sendBroadcastCanKeyExtra(Golf7CanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                        }
                                        Golf7CanService.this.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 8:
                                    if (SystemClock.elapsedRealtime() - Golf7CanService.this.mCurTick > 400) {
                                        BaseCan.g_byKeyVal = 3;
                                        if (Golf7CanService.this.mContext != null) {
                                            Golf7CanService.this.sendBroadcastCanKeyExtra(Golf7CanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                        }
                                        Golf7CanService.this.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 9:
                                    if (SystemClock.elapsedRealtime() - Golf7CanService.this.mCurTick > 400) {
                                        BaseCan.g_byKeyVal = 2;
                                        if (Golf7CanService.this.mContext != null) {
                                            Golf7CanService.this.sendBroadcastCanKeyExtra(Golf7CanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                        }
                                        Golf7CanService.this.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 10:
                                    if (SystemClock.elapsedRealtime() - Golf7CanService.this.mCurTick > 400) {
                                        BaseCan.g_byKeyVal = 16;
                                        if (Golf7CanService.this.mContext != null) {
                                            Golf7CanService.this.sendBroadcastCanKeyExtra(Golf7CanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                        }
                                        Golf7CanService.this.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                            }
                            if ((byData[6] & 255) == 0 && (byData[7] & 255) == 0) {
                                b = 0;
                            } else if ((byData[6] & 255) != 0) {
                                byte b2 = byData[6];
                                b = (byte) (((byte) ((((b2 & 255) <= 120 ? b2 : (byte) 120) & 255) / 3)) | 128);
                            } else {
                                byte b3 = byData[7];
                                b = (byte) (((b3 & 255) <= 120 ? b3 : (byte) 120) / 3);
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted() && Golf7CanService.this.mContext != null) {
                                    BaseCan.sendBroadcastCanDataExtra(Golf7CanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", b & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            try {
                                for (int i = 0; i < 8; i++) {
                                    int i2 = i + 8;
                                    if ((byData[i2] & 255) > 0 && (byData[i2] & 255) < 255) {
                                        if (byData[8] == 255) {
                                            byData[8] = -96;
                                        }
                                        if (byData[9] == 255) {
                                            byData[9] = -96;
                                        }
                                        if (byData[10] == 255) {
                                            byData[10] = -96;
                                        }
                                        if (byData[11] == 255) {
                                            byData[11] = -96;
                                        }
                                        if (byData[12] == 255) {
                                            byData[12] = -96;
                                        }
                                        if (byData[13] == 255) {
                                            byData[13] = -96;
                                        }
                                        if (byData[14] == 255) {
                                            byData[14] = -96;
                                        }
                                        if (byData[15] == 255) {
                                            byData[15] = -96;
                                        }
                                        bArr = new byte[]{1, byData[12], byData[13], byData[14], byData[15], byData[8], byData[9], byData[10], byData[11]};
                                        if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                            EventUtils.sendBroadcastRadar(Golf7CanService.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(Golf7CanService.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    return;
                                }
                                return;
                            } catch (RemoteException e2) {
                                e2.printStackTrace();
                                return;
                            }
                            if (byData[8] == 255) {
                                byData[8] = -96;
                            }
                            if (byData[9] == 255) {
                                byData[9] = -96;
                            }
                            if (byData[10] == 255) {
                                byData[10] = -96;
                            }
                            if (byData[11] == 255) {
                                byData[11] = -96;
                            }
                            if (byData[12] == 255) {
                                byData[12] = -96;
                            }
                            if (byData[13] == 255) {
                                byData[13] = -96;
                            }
                            if (byData[14] == 255) {
                                byData[14] = -96;
                            }
                            if (byData[15] == 255) {
                                byData[15] = -96;
                            }
                            bArr = new byte[]{1, byData[12], byData[13], byData[14], byData[15], byData[8], byData[9], byData[10], byData[11]};
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            if (bydata[3] == 2) {
                                Golf7CanService.this.bRightSighOn = true;
                            } else {
                                Golf7CanService.this.bRightSighOn = false;
                            }
                            int i = Golf7CanService.this.bRightSighOn ? 128 : 0;
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                            Golf7CanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanOusideTempCmd(byte[] bydata) {
                            String str;
                            Log.i(Golf7CanService.TAG, "OnHandleCanOusideTempCmd: " + EventUtils.bytesToHexString(bydata));
                            Golf7CanService.mCarAirStruct.m_byTempUnit = bydata[3] & 1;
                            Log.i(Golf7CanService.TAG, "m_Golf7OutSideInfo.iTempUnit = " + Golf7CanService.mCarAirStruct.m_byTempUnit);
                            int i = bydata[3] & 1;
                            Log.i(Golf7CanService.TAG, "iTempUnit = " + i);
                            int i2 = (((bydata[5] & 255) << 8) | (bydata[4] & 255)) & SupportMenu.USER_MASK;
                            Golf7CanService.mCarAirStruct.m_byOutSideTemp = ((bydata[4] & 255) | ((bydata[5] & 255) << 8)) & SupportMenu.USER_MASK;
                            if ((Golf7CanService.mCarAirStruct.m_byOutSideTemp & 32768) > 0) {
                                Golf7CanService.mCarAirStruct.m_byOutSideTemp = ((~(Golf7CanService.mCarAirStruct.m_byOutSideTemp & 32767)) + 1) & SupportMenu.USER_MASK;
                            }
                            Golf7CanService.mCarAirStruct.m_byOutSideTemp = (Golf7CanService.mCarAirStruct.m_byOutSideTemp & 32767) / 10;
                            if ((i2 & 32768) > 0) {
                                Golf7CanService.mCarAirStruct.m_byOutSideTemp *= -1;
                            }
                            if (i == 1) {
                                str = Golf7CanService.mCarAirStruct.m_byOutSideTemp + "°F";
                            } else {
                                str = Golf7CanService.mCarAirStruct.m_byOutSideTemp + "℃";
                            }
                            Log.i(Golf7CanService.TAG, "mCarAirStruct.m_byOutSideTemp = " + Golf7CanService.mCarAirStruct.m_byOutSideTemp);
                            if (Golf7CanService.this.iOutsideTmpBK != Golf7CanService.mCarAirStruct.m_byOutSideTemp) {
                                Golf7CanService.this.iOutsideTmpBK = Golf7CanService.mCarAirStruct.m_byOutSideTemp;
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", Golf7CanService.mCarAirStruct.m_byOutSideTemp);
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, str);
                                Golf7CanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & SupportMenu.USER_MASK;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCan.BIT_ON((SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / 524, 7);
                            } else {
                                iBIT_ON = i / 524;
                            }
                            BaseCan.sendBroadcastCanDataExtra(Golf7CanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        /* JADX WARN: Code duplicated, block: B:44:0x00f3  */
                        /* JADX WARN: Code duplicated, block: B:45:0x00fb  */
                        /* JADX WARN: Code duplicated, block: B:47:0x0105  */
                        /* JADX WARN: Code duplicated, block: B:49:0x010d  */
                        /* JADX WARN: Code duplicated, block: B:53:0x0122  */
                        /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            boolean z;
                            boolean z2;
                            int i;
                            int i2 = 0;
                            while (true) {
                                z = true;
                                if (i2 >= 4) {
                                    break;
                                }
                                if (i2 == 1 || i2 == 2) {
                                    i = (bydata[i2 + 3] & 255) / 23;
                                } else {
                                    i = bydata[i2 + 3] / 8;
                                }
                                if (i > 7) {
                                    i = 7;
                                }
                                if (i >= 0 && i <= 7) {
                                    BaseCan.m_stBackRadarInfo[i2] = (byte) Golf7CanService.this.iRadarArray[i];
                                } else {
                                    BaseCan.m_stBackRadarInfo[i2] = (byte) Golf7CanService.this.iRadarArray[0];
                                }
                                i2++;
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            if (Golf7CanService.this.mCarType == 142 || Golf7CanService.this.mCarType == 141) {
                                if (BaseCan.m_stBackRadarInfoOld == null) {
                                    BaseCan.m_stBackRadarInfoOld = new byte[BaseCan.m_stBackRadarInfo.length];
                                } else {
                                    if (!Arrays.equals(BaseCan.m_stBackRadarInfo, BaseCan.m_stBackRadarInfoOld)) {
                                        if (BaseCan.m_stBackRadarInfo.length != BaseCan.m_stBackRadarInfoOld.length) {
                                            BaseCan.m_stBackRadarInfoOld = new byte[BaseCan.m_stBackRadarInfo.length];
                                        }
                                        ArrayCopyUtil.arraycopy(BaseCan.m_stBackRadarInfo, 0, BaseCan.m_stBackRadarInfoOld, 0, BaseCan.m_stBackRadarInfo.length);
                                        z2 = true;
                                    }
                                    if (BaseCan.m_stHeadRadarInfoOld == null) {
                                        BaseCan.m_stHeadRadarInfoOld = new byte[BaseCan.m_stHeadRadarInfo.length];
                                    } else {
                                        if (!Arrays.equals(BaseCan.m_stHeadRadarInfo, BaseCan.m_stHeadRadarInfoOld)) {
                                            if (BaseCan.m_stHeadRadarInfo.length != BaseCan.m_stHeadRadarInfoOld.length) {
                                                BaseCan.m_stHeadRadarInfoOld = new byte[BaseCan.m_stHeadRadarInfo.length];
                                            }
                                            ArrayCopyUtil.arraycopy(BaseCan.m_stHeadRadarInfo, 0, BaseCan.m_stHeadRadarInfoOld, 0, BaseCan.m_stHeadRadarInfo.length);
                                        }
                                        if (z) {
                                            EventUtils.sendBroadcastRadar(Golf7CanService.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                            Golf7CanService.this.SetRadarData(bArr);
                                            Log.i(Golf7CanService.TAG, "MCU_CAR_CAN_RADAR_INFO: " + EventUtils.bytesToHexString(bArr));
                                            return;
                                        }
                                        return;
                                    }
                                    z = z2;
                                    if (z) {
                                        EventUtils.sendBroadcastRadar(Golf7CanService.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                        Golf7CanService.this.SetRadarData(bArr);
                                        Log.i(Golf7CanService.TAG, "MCU_CAR_CAN_RADAR_INFO: " + EventUtils.bytesToHexString(bArr));
                                        return;
                                    }
                                    return;
                                }
                                z2 = false;
                                if (BaseCan.m_stHeadRadarInfoOld == null) {
                                    BaseCan.m_stHeadRadarInfoOld = new byte[BaseCan.m_stHeadRadarInfo.length];
                                } else {
                                    if (!Arrays.equals(BaseCan.m_stHeadRadarInfo, BaseCan.m_stHeadRadarInfoOld)) {
                                        if (BaseCan.m_stHeadRadarInfo.length != BaseCan.m_stHeadRadarInfoOld.length) {
                                            BaseCan.m_stHeadRadarInfoOld = new byte[BaseCan.m_stHeadRadarInfo.length];
                                        }
                                        ArrayCopyUtil.arraycopy(BaseCan.m_stHeadRadarInfo, 0, BaseCan.m_stHeadRadarInfoOld, 0, BaseCan.m_stHeadRadarInfo.length);
                                    }
                                    if (z) {
                                        EventUtils.sendBroadcastRadar(Golf7CanService.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                        Golf7CanService.this.SetRadarData(bArr);
                                        Log.i(Golf7CanService.TAG, "MCU_CAR_CAN_RADAR_INFO: " + EventUtils.bytesToHexString(bArr));
                                        return;
                                    }
                                    return;
                                }
                                z = z2;
                                if (z) {
                                    EventUtils.sendBroadcastRadar(Golf7CanService.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    Golf7CanService.this.SetRadarData(bArr);
                                    Log.i(Golf7CanService.TAG, "MCU_CAR_CAN_RADAR_INFO: " + EventUtils.bytesToHexString(bArr));
                                    return;
                                }
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(Golf7CanService.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:72:0x0184  */
                        /* JADX WARN: Code duplicated, block: B:73:0x018c  */
                        /* JADX WARN: Code duplicated, block: B:75:0x0196  */
                        /* JADX WARN: Code duplicated, block: B:77:0x019e  */
                        /* JADX WARN: Code duplicated, block: B:81:0x01b3  */
                        /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            boolean z;
                            boolean z2;
                            int i;
                            int i2 = 0;
                            while (true) {
                                z = true;
                                if (i2 >= 4) {
                                    break;
                                }
                                if (Golf7CanService.this.mAirSupplierID == 14 && (Golf7CanService.this.mCarType == 142 || Golf7CanService.this.mCarType == 141)) {
                                    if (i2 == 1 || i2 == 2) {
                                        i = (bydata[i2 + 3] & 255) / 17;
                                    } else {
                                        i = bydata[i2 + 3] / 8;
                                    }
                                    if (i > 7) {
                                        i = 7;
                                    }
                                } else if (i2 == 1 || i2 == 2) {
                                    if (Golf7CanService.this.mAirSupplierID == 12 || Golf7CanService.this.mAirSupplierID == 4) {
                                        i = (bydata[i2 + 3] & 255) / 17;
                                    } else {
                                        i = (bydata[i2 + 3] & 255) / 23;
                                    }
                                } else {
                                    i = bydata[i2 + 3] / 8;
                                }
                                if (i >= 0 && i <= 7) {
                                    BaseCan.m_stHeadRadarInfo[i2] = (byte) Golf7CanService.this.iRadarArray[i];
                                } else {
                                    BaseCan.m_stHeadRadarInfo[i2] = (byte) Golf7CanService.this.iRadarArray[0];
                                }
                                i2++;
                            }
                            if (((bydata[8] & 255) == 255) & ((bydata[7] & 255) == 255)) {
                                BaseCan.m_stHeadRadarInfo[0] = (byte) Golf7CanService.this.iRadarArray[0];
                                BaseCan.m_stHeadRadarInfo[1] = (byte) Golf7CanService.this.iRadarArray[0];
                                BaseCan.m_stHeadRadarInfo[2] = (byte) Golf7CanService.this.iRadarArray[0];
                                BaseCan.m_stHeadRadarInfo[3] = (byte) Golf7CanService.this.iRadarArray[0];
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            if (Golf7CanService.this.mCarType == 142 || Golf7CanService.this.mCarType == 141) {
                                if (BaseCan.m_stBackRadarInfoOld == null) {
                                    BaseCan.m_stBackRadarInfoOld = new byte[BaseCan.m_stBackRadarInfo.length];
                                } else {
                                    if (!Arrays.equals(BaseCan.m_stBackRadarInfo, BaseCan.m_stBackRadarInfoOld)) {
                                        if (BaseCan.m_stBackRadarInfo.length != BaseCan.m_stBackRadarInfoOld.length) {
                                            BaseCan.m_stBackRadarInfoOld = new byte[BaseCan.m_stBackRadarInfo.length];
                                        }
                                        ArrayCopyUtil.arraycopy(BaseCan.m_stBackRadarInfo, 0, BaseCan.m_stBackRadarInfoOld, 0, BaseCan.m_stBackRadarInfo.length);
                                        z2 = true;
                                    }
                                    if (BaseCan.m_stHeadRadarInfoOld == null) {
                                        BaseCan.m_stHeadRadarInfoOld = new byte[BaseCan.m_stHeadRadarInfo.length];
                                    } else {
                                        if (!Arrays.equals(BaseCan.m_stHeadRadarInfo, BaseCan.m_stHeadRadarInfoOld)) {
                                            if (BaseCan.m_stHeadRadarInfo.length != BaseCan.m_stHeadRadarInfoOld.length) {
                                                BaseCan.m_stHeadRadarInfoOld = new byte[BaseCan.m_stHeadRadarInfo.length];
                                            }
                                            ArrayCopyUtil.arraycopy(BaseCan.m_stHeadRadarInfo, 0, BaseCan.m_stHeadRadarInfoOld, 0, BaseCan.m_stHeadRadarInfo.length);
                                        }
                                        if (z) {
                                            EventUtils.sendBroadcastRadar(Golf7CanService.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                            Golf7CanService.this.SetRadarData(bArr);
                                            Log.i(Golf7CanService.TAG, "MCU_CAR_CAN_RADAR_INFO: " + EventUtils.bytesToHexString(bArr));
                                            return;
                                        }
                                        return;
                                    }
                                    z = z2;
                                    if (z) {
                                        EventUtils.sendBroadcastRadar(Golf7CanService.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                        Golf7CanService.this.SetRadarData(bArr);
                                        Log.i(Golf7CanService.TAG, "MCU_CAR_CAN_RADAR_INFO: " + EventUtils.bytesToHexString(bArr));
                                        return;
                                    }
                                    return;
                                }
                                z2 = false;
                                if (BaseCan.m_stHeadRadarInfoOld == null) {
                                    BaseCan.m_stHeadRadarInfoOld = new byte[BaseCan.m_stHeadRadarInfo.length];
                                } else {
                                    if (!Arrays.equals(BaseCan.m_stHeadRadarInfo, BaseCan.m_stHeadRadarInfoOld)) {
                                        if (BaseCan.m_stHeadRadarInfo.length != BaseCan.m_stHeadRadarInfoOld.length) {
                                            BaseCan.m_stHeadRadarInfoOld = new byte[BaseCan.m_stHeadRadarInfo.length];
                                        }
                                        ArrayCopyUtil.arraycopy(BaseCan.m_stHeadRadarInfo, 0, BaseCan.m_stHeadRadarInfoOld, 0, BaseCan.m_stHeadRadarInfo.length);
                                    }
                                    if (z) {
                                        EventUtils.sendBroadcastRadar(Golf7CanService.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                        Golf7CanService.this.SetRadarData(bArr);
                                        Log.i(Golf7CanService.TAG, "MCU_CAR_CAN_RADAR_INFO: " + EventUtils.bytesToHexString(bArr));
                                        return;
                                    }
                                    return;
                                }
                                z = z2;
                                if (z) {
                                    EventUtils.sendBroadcastRadar(Golf7CanService.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    Golf7CanService.this.SetRadarData(bArr);
                                    Log.i(Golf7CanService.TAG, "MCU_CAR_CAN_RADAR_INFO: " + EventUtils.bytesToHexString(bArr));
                                    return;
                                }
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(Golf7CanService.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanSpeedInfoCmd(byte[] bydata) {
                            Golf7CanService.this.iCarSpeed = ((bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) / 16;
                            byte[] bArr = {(byte) Golf7CanService.this.iCarSpeed, Golf7CanService.this.byEngineSpeedH, Golf7CanService.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            Golf7CanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            Golf7CanService.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            Golf7CanService.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) Golf7CanService.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            Golf7CanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(Golf7CanService.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(Golf7CanService.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                            if (!Golf7CanService.this.isLunarSetting()) {
                                                BaseCan.g_byKeyVal = 17;
                                            } else {
                                                BaseCan.g_byKeyVal = 116;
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
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(Golf7CanService.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                Golf7CanService.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanKeyCmd2(byte[] bydata) {
                            Log.i(Golf7CanService.TAG, "OnHandleCanKeyCmd2: " + EventUtils.bytesToHexString(bydata));
                            if (Golf7CanService.bGolf7Enable) {
                                return;
                            }
                            byte b = bydata[3];
                            if (b != 1) {
                                if (b == 2 || b == 3) {
                                    if (SystemClock.elapsedRealtime() - Golf7CanService.this.mCurTick > 400) {
                                        BaseCan.g_byKeyVal = 2;
                                        if (BaseCan.mApp != null) {
                                            Golf7CanService.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                        }
                                        Golf7CanService.this.mCurTick = SystemClock.elapsedRealtime();
                                        return;
                                    }
                                    return;
                                }
                                if (b != 4) {
                                    if (b == 5 || b == 17) {
                                        if (SystemClock.elapsedRealtime() - Golf7CanService.this.mCurTick > 200) {
                                            try {
                                                if (BaseCan.mApp.getEvtService().GetBTStatus() <= 3 || BaseCan.mApp.getEvtService().GetBTStatus() == 5) {
                                                    BaseCan.g_byKeyVal = 23;
                                                } else if (BaseCan.mApp.getEvtService().GetBTStatus() == 4) {
                                                    BaseCan.g_byKeyVal = 22;
                                                } else {
                                                    BaseCan.g_byKeyVal = 22;
                                                }
                                                if (BaseCan.mApp != null) {
                                                    Golf7CanService.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                                }
                                            } catch (RemoteException e) {
                                                e.printStackTrace();
                                            }
                                            Golf7CanService.this.mCurTick = SystemClock.elapsedRealtime();
                                            return;
                                        }
                                        return;
                                    }
                                    if (b == 18) {
                                        if (SystemClock.elapsedRealtime() - Golf7CanService.this.mCurTick > 400) {
                                            BaseCan.g_byKeyVal = 22;
                                            if (BaseCan.mApp != null) {
                                                Golf7CanService.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                            }
                                            Golf7CanService.this.mCurTick = SystemClock.elapsedRealtime();
                                            return;
                                        }
                                        return;
                                    }
                                    if (b == 20 && SystemClock.elapsedRealtime() - Golf7CanService.this.mCurTick > 400) {
                                        BaseCan.g_byKeyVal = 23;
                                        if (BaseCan.mApp != null) {
                                            Golf7CanService.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                        }
                                        Golf7CanService.this.mCurTick = SystemClock.elapsedRealtime();
                                        return;
                                    }
                                    return;
                                }
                            }
                            if (SystemClock.elapsedRealtime() - Golf7CanService.this.mCurTick > 400) {
                                BaseCan.g_byKeyVal = 3;
                                if (BaseCan.mApp != null) {
                                    Golf7CanService.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                                }
                                Golf7CanService.this.mCurTick = SystemClock.elapsedRealtime();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(Golf7CanService.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 12) {
                                return;
                            }
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                Golf7CanService.this.mCarAirState.bAirOn = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                Golf7CanService.this.mCarAirState.bAcOn = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                Golf7CanService.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                Golf7CanService.this.mCarAirState.bAutoOn2 = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bAutoOn2 = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                Golf7CanService.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                Golf7CanService.this.mCarAirState.bDualOn = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                Golf7CanService.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                Golf7CanService.this.mCarAirState.bRearLock = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bRearLock = false;
                            }
                            byte b = (byte) (bydata[4] & 15);
                            if (b < 8) {
                                Golf7CanService.this.mCarAirState.byFunStrength = b;
                            }
                            if (Golf7CanService.this.mCarType == 153 || Golf7CanService.this.mCarType == 154) {
                                Golf7CanService.this.mCarAirState.byMaxFunStrengthStall = 6;
                            } else {
                                Golf7CanService.this.mCarAirState.byMaxFunStrengthStall = 7;
                            }
                            if ((bydata[4] & 128) > 0) {
                                Golf7CanService.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                Golf7CanService.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                Golf7CanService.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bFunDirectFoot = false;
                            }
                            byte b2 = bydata[4];
                            int i = bydata[5] & 255;
                            int i2 = bydata[6] & 255;
                            Golf7CanService.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            setSwitchTemp(i, i2, -1);
                            if ((bydata[7] & 64) > 0) {
                                Golf7CanService.this.mCarAirState.bRearOn = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                Golf7CanService.this.mCarAirState.bAQSCircle = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bAQSCircle = false;
                            }
                            if ((bydata[7] & 16) > 0) {
                                Golf7CanService.this.mCarAirState.bECOModeOn = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bECOModeOn = false;
                            }
                            if ((bydata[7] & 8) > 0) {
                                Golf7CanService.this.mCarAirState.bAcMax = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bAcMax = false;
                            }
                            Golf7CanService.this.mCarAirState.bLeftSeatHotLevel = (bydata[8] >> 4) & 3;
                            Golf7CanService.this.mCarAirState.bRightSeatHotLevel = bydata[8] & 3;
                            Golf7CanService.this.mCarAirState.iAirStrength = 3 & bydata[9];
                            if (Golf7CanService.this.mAirSupplierID != 14) {
                                setSwitchTemp(i, i2, bydata[10] & 255);
                                if ((bydata[11] & 32) > 0) {
                                    Golf7CanService.mCarAirStruct.bIsThreeTmp = true;
                                } else {
                                    Golf7CanService.mCarAirStruct.bIsThreeTmp = false;
                                }
                                if (Golf7CanService.this.mAirSupplierID == 12) {
                                    Golf7CanService.mCarAirStruct.bIsThreeTmp = true;
                                }
                                Golf7CanService.this.mCarAirState.byRearFunStrength = bydata[11] & 15;
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, Golf7CanService.mAirDataold, 0, 12);
                            if (Arrays.equals(Golf7CanService.mAirData, Golf7CanService.mAirDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(Golf7CanService.mAirDataold, 0, Golf7CanService.mAirData, 0, 12);
                            }
                            if (z) {
                                if (BaseCan.mApp.getVerticalToHorizontal()) {
                                    Golf7CanService.this.mHandler.sendEmptyMessage(4099);
                                }
                                Golf7CanService.this.mHandler.sendEmptyMessage(4096);
                                if (!Golf7CanService.this.mCarAirState.bAirOn) {
                                    Golf7CanService.this.mCarAirState.m_byRighTemp = "";
                                    Golf7CanService.this.mCarAirState.m_byLeftTemp = "";
                                }
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, Golf7CanService.this.mCarAirState);
                                if (BaseCan.mApp != null) {
                                    BaseCan.mApp.getApplicationContext().sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                                if (Golf7CanService.this.mCustomerType != 13 || Golf7CanService.this.mLogoType == 154) {
                                    return;
                                }
                                int i3 = Golf7CanService.this.mLogoType;
                            }
                        }

                        public void OnHandleCanRearAirCmd(byte[] bydata) {
                            String string;
                            if (Golf7CanService.this.mAirSupplierID != 14) {
                                return;
                            }
                            Log.i(Golf7CanService.TAG, "******OnHandleCanRearAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                Golf7CanService.this.mCarAirState.bRearAirOn = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bRearAirOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                Golf7CanService.this.mCarAirState.bRearAutoOn = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bRearAutoOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                Golf7CanService.this.mCarAirState.bRearFunDirectHead = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bRearFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                Golf7CanService.this.mCarAirState.bRearFunDirectLevel = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bRearFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                Golf7CanService.this.mCarAirState.bRearFunDirectFoot = true;
                            } else {
                                Golf7CanService.this.mCarAirState.bRearFunDirectFoot = false;
                            }
                            Golf7CanService.this.mCarAirState.byRearFunStrength = bydata[4] & 15;
                            Golf7CanService.this.mCarAirState.bRearLeftSeatheatLevel = (bydata[5] & 112) >> 4;
                            Golf7CanService.this.mCarAirState.bRearRightSeatheatLevel = bydata[5] & 7;
                            int i = bydata[6] & 255;
                            if (i == 0) {
                                string = Golf7CanService.this.mContext.getString(R.string.lbl_lo);
                            } else if (i == 31) {
                                string = Golf7CanService.this.mContext.getString(R.string.lbl_hi);
                            } else if (Golf7CanService.this.mCarAirState.m_byTempUnit == 0) {
                                string = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), (((double) ((i - 1) * 0.5f)) + 16.0d) + "°C", Golf7CanService.this.mbTmpUnitC);
                            } else {
                                string = (i + 59) + "°F";
                            }
                            if (!Golf7CanService.this.mCarAirState.bIsThreeTmp || !Golf7CanService.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            Golf7CanService.this.mCarAirState.m_byRearLeftTemp = string;
                            if (Arrays.equals(bydata, Golf7CanService.mAirRearDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 0, Golf7CanService.mAirRearDataold, 0, 7);
                            }
                            if (z) {
                                Golf7CanService.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, Golf7CanService.this.mCarAirState);
                                if (BaseCan.mApp != null) {
                                    BaseCan.mApp.getApplicationContext().sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                            }
                        }

                        public void setSwitchTemp(int iLeft, int iRight, int iRearLeftTemp) {
                            String string;
                            String string2;
                            String string3;
                            if (iLeft == 0) {
                                string = Golf7CanService.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft == 31) {
                                string = Golf7CanService.this.mContext.getString(R.string.lbl_hi);
                            } else if (Golf7CanService.this.mCarAirState.m_byTempUnit == 0) {
                                string = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), (((double) ((iLeft - 1) * 0.5f)) + 16.0d) + "°C", Golf7CanService.this.mbTmpUnitC);
                            } else {
                                string = (iLeft + 59) + "°F";
                            }
                            String str = "";
                            if (!Golf7CanService.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            Golf7CanService.this.mCarAirState.m_byLeftTemp = string;
                            if (iRight == 0) {
                                string2 = Golf7CanService.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRight == 31) {
                                string2 = Golf7CanService.this.mContext.getString(R.string.lbl_hi);
                            } else if (Golf7CanService.this.mCarAirState.m_byTempUnit == 0) {
                                string2 = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), (((double) ((iRight - 1) * 0.5f)) + 16.0d) + "°C", Golf7CanService.this.mbTmpUnitC);
                            } else {
                                string2 = (iRight + 59) + "°F";
                            }
                            if (!Golf7CanService.this.mCarAirState.bAirOn) {
                                string2 = "";
                            }
                            Golf7CanService.this.mCarAirState.m_byRighTemp = string2;
                            if (iRearLeftTemp == -1) {
                                return;
                            }
                            if (iRearLeftTemp == 0) {
                                string3 = Golf7CanService.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRearLeftTemp == 31) {
                                string3 = Golf7CanService.this.mContext.getString(R.string.lbl_hi);
                            } else if (Golf7CanService.this.mCarAirState.m_byTempUnit == 0) {
                                string3 = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), (((double) ((iRearLeftTemp - 1) * 0.5f)) + 16.0d) + "°C", Golf7CanService.this.mbTmpUnitC);
                            } else {
                                string3 = (iRearLeftTemp + 59) + "°F";
                            }
                            if (Golf7CanService.this.mCarAirState.bIsThreeTmp && Golf7CanService.this.mCarAirState.bAirOn) {
                                str = string3;
                            }
                            Golf7CanService.this.mCarAirState.m_byRearLeftTemp = str;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(Golf7CanService.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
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
                            byte b = bydata[4];
                            byte b2 = bydata[4];
                            byte b3 = bydata[4];
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                Golf7CanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanRadarInfoCmd(byte[] bydata) {
                            byte b = bydata[3];
                            byte b2 = bydata[3];
                        }

                        public void OnHandleCanDrivingDataInfoCmd(byte[] bydata) {
                            Log.i(Golf7CanService.TAG, "OnHandleCanDrivingDataInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            switch (bydata[3]) {
                                case 16:
                                    if ((bydata[4] & 1) > 0) {
                                        stGolf7DrivingDataInfo stgolf7drivingdatainfo = Golf7CanService.m_stDrivingDataInfo;
                                        stGolf7DrivingDataInfo.byRangeUnit = (byte) 1;
                                    } else {
                                        stGolf7DrivingDataInfo stgolf7drivingdatainfo2 = Golf7CanService.m_stDrivingDataInfo;
                                        stGolf7DrivingDataInfo.byRangeUnit = (byte) 0;
                                    }
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo3 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.iRangeValue = (bydata[5] & 255) | ((bydata[6] << 8) & SupportMenu.USER_MASK);
                                    break;
                                case 32:
                                    if ((bydata[4] & 1) > 0) {
                                        stGolf7DrivingDataInfo stgolf7drivingdatainfo4 = Golf7CanService.m_stDrivingDataInfo;
                                        stGolf7DrivingDataInfo.byDistance_Since_startUnit = (byte) 1;
                                    } else {
                                        stGolf7DrivingDataInfo stgolf7drivingdatainfo5 = Golf7CanService.m_stDrivingDataInfo;
                                        stGolf7DrivingDataInfo.byDistance_Since_startUnit = (byte) 0;
                                    }
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo6 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.iDistance_Since_startValue = ((bydata[5] & 255) | ((((bydata[8] << 24) & (-1)) | ((bydata[7] << 16) & ViewCompat.MEASURED_SIZE_MASK)) | ((bydata[6] << 8) & SupportMenu.USER_MASK))) / 10;
                                    break;
                                case 33:
                                    if ((bydata[4] & 1) > 0) {
                                        stGolf7DrivingDataInfo stgolf7drivingdatainfo7 = Golf7CanService.m_stDrivingDataInfo;
                                        stGolf7DrivingDataInfo.byDistance_Since_refuelingUnit = (byte) 1;
                                    } else {
                                        stGolf7DrivingDataInfo stgolf7drivingdatainfo8 = Golf7CanService.m_stDrivingDataInfo;
                                        stGolf7DrivingDataInfo.byDistance_Since_refuelingUnit = (byte) 0;
                                    }
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo9 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.iDistance_Since_refuelingValue = ((bydata[5] & 255) | ((((bydata[8] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bydata[7] << 16) & 16711680)) | ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK))) / 10;
                                    break;
                                case 34:
                                    if ((bydata[4] & 1) > 0) {
                                        stGolf7DrivingDataInfo stgolf7drivingdatainfo10 = Golf7CanService.m_stDrivingDataInfo;
                                        stGolf7DrivingDataInfo.byDistance_Long_termUnit = (byte) 1;
                                    } else {
                                        stGolf7DrivingDataInfo stgolf7drivingdatainfo11 = Golf7CanService.m_stDrivingDataInfo;
                                        stGolf7DrivingDataInfo.byDistance_Long_termUnit = (byte) 0;
                                    }
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo12 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.iDistance_Long_termValue = ((bydata[5] & 255) | ((((bydata[8] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bydata[7] << 16) & 16711680)) | ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK))) / 10;
                                    break;
                                case 48:
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo13 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.byavg_consumption_Since_startUnit = (byte) (3 & bydata[4]);
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo14 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.iavg_consumption_Since_startValue = ((bydata[5] & 255) | ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) / 10;
                                    break;
                                case 49:
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo15 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.byAvg_consumption_Since_refuelingUnit = (byte) (3 & bydata[4]);
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo16 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.iAvg_consumption_Since_refuelingValue = ((bydata[5] & 255) | ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) / 10;
                                    break;
                                case 50:
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo17 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.byAvg_consumption_Long_termUnit = (byte) (3 & bydata[4]);
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo18 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.iAvg_consumption_Long_termValue = ((bydata[5] & 255) | ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) / 10;
                                    break;
                                case 64:
                                    if ((bydata[4] & 1) > 0) {
                                        stGolf7DrivingDataInfo stgolf7drivingdatainfo19 = Golf7CanService.m_stDrivingDataInfo;
                                        stGolf7DrivingDataInfo.byavg_speed_Since_startUnit = (byte) 1;
                                    } else {
                                        stGolf7DrivingDataInfo stgolf7drivingdatainfo20 = Golf7CanService.m_stDrivingDataInfo;
                                        stGolf7DrivingDataInfo.byavg_speed_Since_startUnit = (byte) 0;
                                    }
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo21 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.iavg_speed_Since_startValue = ((bydata[5] & 255) | ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) / 10;
                                    break;
                                case 65:
                                    if ((bydata[4] & 1) > 0) {
                                        stGolf7DrivingDataInfo stgolf7drivingdatainfo22 = Golf7CanService.m_stDrivingDataInfo;
                                        stGolf7DrivingDataInfo.byAvg_speed_Since_refuelingUnit = (byte) 1;
                                    } else {
                                        stGolf7DrivingDataInfo stgolf7drivingdatainfo23 = Golf7CanService.m_stDrivingDataInfo;
                                        stGolf7DrivingDataInfo.byAvg_speed_Since_refuelingUnit = (byte) 0;
                                    }
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo24 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.iAvg_speed_Since_refuelingValue = ((bydata[5] & 255) | ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) / 10;
                                    break;
                                case 66:
                                    if ((bydata[4] & 1) > 0) {
                                        stGolf7DrivingDataInfo stgolf7drivingdatainfo25 = Golf7CanService.m_stDrivingDataInfo;
                                        stGolf7DrivingDataInfo.byAvg_speed_Long_termUnit = (byte) 1;
                                    } else {
                                        stGolf7DrivingDataInfo stgolf7drivingdatainfo26 = Golf7CanService.m_stDrivingDataInfo;
                                        stGolf7DrivingDataInfo.byAvg_speed_Long_termUnit = (byte) 0;
                                    }
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo27 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.iAvg_speed_Long_termValue = ((bydata[5] & 255) | ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) / 10;
                                    break;
                                case 80:
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo28 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.iavg_Travellingtime_Since_startValue = (bydata[4] & 255) | ((bydata[6] << 16) & 16711680) | ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                                    break;
                                case 81:
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo29 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.iAvg_Travellingtime_Since_refuelingValue = (bydata[4] & 255) | ((bydata[6] << 16) & ViewCompat.MEASURED_SIZE_MASK) | ((bydata[5] << 8) & SupportMenu.USER_MASK);
                                    break;
                                case 82:
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo30 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.iAvg_Travellingtime_Long_termValue = (bydata[4] & 255) | ((bydata[6] << 16) & ViewCompat.MEASURED_SIZE_MASK) | ((bydata[5] << 8) & SupportMenu.USER_MASK);
                                    break;
                                case 96:
                                    if ((bydata[4] & 1) > 0) {
                                        stGolf7DrivingDataInfo stgolf7drivingdatainfo31 = Golf7CanService.m_stDrivingDataInfo;
                                        stGolf7DrivingDataInfo.byConvconsumersUnit = (byte) 1;
                                    } else {
                                        stGolf7DrivingDataInfo stgolf7drivingdatainfo32 = Golf7CanService.m_stDrivingDataInfo;
                                        stGolf7DrivingDataInfo.byConvconsumersUnit = (byte) 0;
                                    }
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo33 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.iConvconsumersValue = (bydata[5] & 255) | ((bydata[6] << 8) & SupportMenu.USER_MASK);
                                    break;
                                case 97:
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo34 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.byInstantaneous_fuel_consumptionUnit = (byte) (3 & bydata[4] & 255);
                                    stGolf7DrivingDataInfo stgolf7drivingdatainfo35 = Golf7CanService.m_stDrivingDataInfo;
                                    stGolf7DrivingDataInfo.iInstantaneous_fuel_consumptionValue = ((bydata[5] & 255) | ((bydata[6] << 8) & SupportMenu.USER_MASK)) / 10;
                                    break;
                            }
                            Golf7CanService.notifyToRefreshConsole();
                        }

                        public void OnHandleCanBodyMessageWarningCmd(byte[] bydata) {
                            byte b = bydata[10];
                        }

                        public void OnHandleCanServiceInfoCmd(byte[] bydata) {
                            if (bydata[3] == 0) {
                                try {
                                    stServiceInfo stserviceinfo = Golf7CanService.m_stServiceInfo;
                                    stServiceInfo.cVehicleNO = new String(bydata, 4, bydata.length - 5, "CP936");
                                } catch (UnsupportedEncodingException e) {
                                    e.printStackTrace();
                                }
                                StringBuilder sbAppend = new StringBuilder().append("m_stServiceInfo.cVehicleNO = ");
                                stServiceInfo stserviceinfo2 = Golf7CanService.m_stServiceInfo;
                                Log.i(Golf7CanService.TAG, sbAppend.append(stServiceInfo.cVehicleNO).toString());
                            } else if (bydata[3] == 16) {
                                stServiceInfo stserviceinfo3 = Golf7CanService.m_stServiceInfo;
                                stServiceInfo.byVolkswageninspectionDaysMode = (byte) (bydata[4] & 255 & 15);
                                stServiceInfo stserviceinfo4 = Golf7CanService.m_stServiceInfo;
                                stServiceInfo.iVolkswageninspectionDays = (bydata[5] & 255) + ((bydata[6] & 255) * 256);
                            } else if (bydata[3] == 17) {
                                if (Golf7CanService.this.mAirSupplierID == 14) {
                                    stServiceInfo stserviceinfo5 = Golf7CanService.m_stServiceInfo;
                                    stServiceInfo.byVolkswageninspectionDistanceUnit = (byte) (((bydata[4] & 255) >> 4) & 15);
                                } else {
                                    stServiceInfo stserviceinfo6 = Golf7CanService.m_stServiceInfo;
                                    stServiceInfo.byVolkswageninspectionDistanceUnit = (byte) (((bydata[4] & 255) & 15) >> 4);
                                }
                                stServiceInfo stserviceinfo7 = Golf7CanService.m_stServiceInfo;
                                stServiceInfo.byVolkswageninspectionDistanceMode = (byte) (bydata[4] & 255 & 15);
                                stServiceInfo stserviceinfo8 = Golf7CanService.m_stServiceInfo;
                                stServiceInfo.iVolkswageninspectionDistance = ((bydata[5] & 255) + ((bydata[6] & 255) * 256)) * 100;
                            } else if (bydata[3] == 32) {
                                stServiceInfo stserviceinfo9 = Golf7CanService.m_stServiceInfo;
                                stServiceInfo.byOil_change_service_DaysMode = (byte) (bydata[4] & 255 & 15);
                                stServiceInfo stserviceinfo10 = Golf7CanService.m_stServiceInfo;
                                stServiceInfo.iOil_change_service_Days = (bydata[5] & 255) + ((bydata[6] & 255) * 256);
                            } else if (bydata[3] == 33) {
                                stServiceInfo stserviceinfo11 = Golf7CanService.m_stServiceInfo;
                                stServiceInfo.byOil_change_service_DistanceUnit = (byte) (((bydata[4] & 255) & 15) >> 4);
                                stServiceInfo stserviceinfo12 = Golf7CanService.m_stServiceInfo;
                                stServiceInfo.byOil_change_service_DistanceMode = (byte) (bydata[4] & 255 & 15);
                                stServiceInfo stserviceinfo13 = Golf7CanService.m_stServiceInfo;
                                stServiceInfo.iOil_change_service_Distance = ((bydata[5] & 255) + ((bydata[6] & 255) * 256)) * 100;
                            } else if (bydata[3] == 34) {
                                if ((bydata[4] & 1) > 0) {
                                    stServiceInfo stserviceinfo14 = Golf7CanService.m_stServiceInfo;
                                    stServiceInfo.bMaintenance_position = true;
                                } else {
                                    stServiceInfo stserviceinfo15 = Golf7CanService.m_stServiceInfo;
                                    stServiceInfo.bMaintenance_position = false;
                                }
                            }
                            Golf7CanService.notifyToRefreshConsole();
                        }

                        public void OnHandleCanCarBodyStatusInfoCmd(byte[] bydata) {
                            if (bydata[2] < 5) {
                                return;
                            }
                            byte b = bydata[3];
                            if (b != -128) {
                                if (b != -112) {
                                    if (b != 0) {
                                        if (b != 16) {
                                            if (b != 32) {
                                                if (b != 64) {
                                                    if (b != 96) {
                                                        if (b != 112) {
                                                            if (b != 48) {
                                                                if (b == 49) {
                                                                    if ((bydata[4] & 1) > 0) {
                                                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo = Golf7CanService.m_stCarBodyStatusInfo;
                                                                        stGolf7CarBodyStatusInfo.bLastdistanceOn = true;
                                                                    } else {
                                                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo2 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                        stGolf7CarBodyStatusInfo.bLastdistanceOn = false;
                                                                    }
                                                                    if ((2 & bydata[4]) > 0) {
                                                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo3 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                        stGolf7CarBodyStatusInfo.bFrontAssistActiveOn = true;
                                                                    } else {
                                                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo4 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                        stGolf7CarBodyStatusInfo.bFrontAssistActiveOn = false;
                                                                    }
                                                                    if ((bydata[4] & 4) > 0) {
                                                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo5 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                        stGolf7CarBodyStatusInfo.bFrontAssistAdvancewarningOn = true;
                                                                    } else {
                                                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo6 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                        stGolf7CarBodyStatusInfo.bFrontAssistAdvancewarningOn = false;
                                                                    }
                                                                    if ((bydata[4] & 8) > 0) {
                                                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo7 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                        stGolf7CarBodyStatusInfo.bFrontAssistDisplaydistancewarning = true;
                                                                    } else {
                                                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo8 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                        stGolf7CarBodyStatusInfo.bFrontAssistDisplaydistancewarning = false;
                                                                    }
                                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo9 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                    stGolf7CarBodyStatusInfo.byACCDriveprogram = (byte) (bydata[5] & 255 & 15);
                                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo10 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                    stGolf7CarBodyStatusInfo.byACCDistance = (byte) (((bydata[5] & 255) & EventUtils.CARTYPE_Cruiser_100_LO) >> 4);
                                                                } else {
                                                                    switch (b) {
                                                                        case 80:
                                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo11 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                            stGolf7CarBodyStatusInfo.iSwitchontime = bydata[4] & 255 & 15;
                                                                            if ((bydata[4] & 16) > 0) {
                                                                                stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo12 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                                stGolf7CarBodyStatusInfo.bAutomatic_headlight_control_in_rain = true;
                                                                            } else {
                                                                                stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo13 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                                stGolf7CarBodyStatusInfo.bAutomatic_headlight_control_in_rain = false;
                                                                            }
                                                                            if ((bydata[4] & 32) > 0) {
                                                                                stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo14 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                                stGolf7CarBodyStatusInfo.bLanechangeflash = true;
                                                                            } else {
                                                                                stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo15 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                                stGolf7CarBodyStatusInfo.bLanechangeflash = false;
                                                                            }
                                                                            if (Golf7CanService.this.mAirSupplierID == 14) {
                                                                                if ((bydata[4] & 64) > 0) {
                                                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo16 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                                    stGolf7CarBodyStatusInfo.bDaytimeRunningLamps = true;
                                                                                } else {
                                                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo17 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                                    stGolf7CarBodyStatusInfo.bDaytimeRunningLamps = false;
                                                                                }
                                                                            }
                                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo18 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                            stGolf7CarBodyStatusInfo.byInstrument_or_switch_lighting = bydata[5];
                                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo19 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                            stGolf7CarBodyStatusInfo.byComing_home_function = bydata[6];
                                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo20 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                            stGolf7CarBodyStatusInfo.byLeaving_home_Function = bydata[7];
                                                                            break;
                                                                        case 81:
                                                                            if ((bydata[4] & 1) > 0) {
                                                                                stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo21 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                                stGolf7CarBodyStatusInfo.byTravelmode = (byte) 1;
                                                                            } else {
                                                                                stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo22 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                                stGolf7CarBodyStatusInfo.byTravelmode = (byte) 0;
                                                                            }
                                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo23 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                            stGolf7CarBodyStatusInfo.byDoor_ambient_light = bydata[5];
                                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo24 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                            stGolf7CarBodyStatusInfo.byFootwell_light = bydata[6];
                                                                            if ((2 & bydata[7]) > 0) {
                                                                                stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo25 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                                stGolf7CarBodyStatusInfo.bDynamic_Light_Assist = true;
                                                                            } else {
                                                                                stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo26 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                                stGolf7CarBodyStatusInfo.bDynamic_Light_Assist = false;
                                                                            }
                                                                            if ((bydata[7] & 1) > 0) {
                                                                                stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo27 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                                stGolf7CarBodyStatusInfo.bDynamic_Bend_Light = true;
                                                                            } else {
                                                                                stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo28 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                                stGolf7CarBodyStatusInfo.bDynamic_Bend_Light = false;
                                                                            }
                                                                            break;
                                                                        case 82:
                                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo29 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                            stGolf7CarBodyStatusInfo.byMood_lighting = (byte) (bydata[4] & 255);
                                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo30 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                            stGolf7CarBodyStatusInfo.byRight_front_room_lighting_adjustment = (byte) (bydata[5] & 255);
                                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo31 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                            stGolf7CarBodyStatusInfo.byAmbient_lighting_color = (byte) (bydata[6] & 255);
                                                                            break;
                                                                    }
                                                                }
                                                            } else {
                                                                if ((bydata[4] & 1) > 0) {
                                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo32 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                    stGolf7CarBodyStatusInfo.bLaneAssistOn = true;
                                                                } else {
                                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo33 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                    stGolf7CarBodyStatusInfo.bLaneAssistOn = false;
                                                                }
                                                                if ((bydata[4] & 2) > 0) {
                                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo34 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                    stGolf7CarBodyStatusInfo.bDriverAlertSystemOn = true;
                                                                } else {
                                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo35 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                    stGolf7CarBodyStatusInfo.bDriverAlertSystemOn = false;
                                                                }
                                                            }
                                                        } else {
                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo36 = Golf7CanService.m_stCarBodyStatusInfo;
                                                            stGolf7CarBodyStatusInfo.byConvOpening = (byte) (bydata[4] & 255 & 15);
                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo37 = Golf7CanService.m_stCarBodyStatusInfo;
                                                            stGolf7CarBodyStatusInfo.byDoor_unlocking = (byte) (((bydata[4] & 255) & EventUtils.CARTYPE_Cruiser_100_LO) >> 4);
                                                            if ((bydata[5] & 1) > 0) {
                                                                stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo38 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                stGolf7CarBodyStatusInfo.bAutomatic_locking = true;
                                                            } else {
                                                                stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo39 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                stGolf7CarBodyStatusInfo.bAutomatic_locking = false;
                                                            }
                                                            if (Golf7CanService.this.mAirSupplierID == 14) {
                                                                if ((2 & bydata[5]) > 0) {
                                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo40 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                    stGolf7CarBodyStatusInfo.bInductionRearTrunk = true;
                                                                } else {
                                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo41 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                    stGolf7CarBodyStatusInfo.bInductionRearTrunk = false;
                                                                }
                                                                if ((bydata[5] & 4) > 0) {
                                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo42 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                    stGolf7CarBodyStatusInfo.bFrontWindow = true;
                                                                } else {
                                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo43 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                    stGolf7CarBodyStatusInfo.bFrontWindow = false;
                                                                }
                                                                if ((bydata[5] & 8) > 0) {
                                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo44 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                    stGolf7CarBodyStatusInfo.bRearWindow = true;
                                                                } else {
                                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo45 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                    stGolf7CarBodyStatusInfo.bRearWindow = false;
                                                                }
                                                                if ((bydata[5] & 16) > 0) {
                                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo46 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                    stGolf7CarBodyStatusInfo.bSlidingWindow = true;
                                                                } else {
                                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo47 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                    stGolf7CarBodyStatusInfo.bSlidingWindow = false;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        if ((bydata[4] & 1) > 0) {
                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo48 = Golf7CanService.m_stCarBodyStatusInfo;
                                                            stGolf7CarBodyStatusInfo.bSynchronous_adjustment = true;
                                                        } else {
                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo49 = Golf7CanService.m_stCarBodyStatusInfo;
                                                            stGolf7CarBodyStatusInfo.bSynchronous_adjustment = false;
                                                        }
                                                        if ((2 & bydata[4]) > 0) {
                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo50 = Golf7CanService.m_stCarBodyStatusInfo;
                                                            stGolf7CarBodyStatusInfo.bLower_while_reversing = true;
                                                        } else {
                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo51 = Golf7CanService.m_stCarBodyStatusInfo;
                                                            stGolf7CarBodyStatusInfo.bLower_while_reversing = false;
                                                        }
                                                        if ((bydata[4] & 4) > 0) {
                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo52 = Golf7CanService.m_stCarBodyStatusInfo;
                                                            stGolf7CarBodyStatusInfo.bAutomatic_wiping_in_rain = true;
                                                        } else {
                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo53 = Golf7CanService.m_stCarBodyStatusInfo;
                                                            stGolf7CarBodyStatusInfo.bAutomatic_wiping_in_rain = false;
                                                        }
                                                        if ((bydata[4] & 8) > 0) {
                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo54 = Golf7CanService.m_stCarBodyStatusInfo;
                                                            stGolf7CarBodyStatusInfo.bRear_window_wiping_in_reverse_gear = true;
                                                        } else {
                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo55 = Golf7CanService.m_stCarBodyStatusInfo;
                                                            stGolf7CarBodyStatusInfo.bRear_window_wiping_in_reverse_gear = false;
                                                        }
                                                        if (Golf7CanService.this.mAirSupplierID == 14) {
                                                            if ((bydata[4] & 16) > 0) {
                                                                stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo56 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                stGolf7CarBodyStatusInfo.bFoldedRearviewMirror = true;
                                                            } else {
                                                                stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo57 = Golf7CanService.m_stCarBodyStatusInfo;
                                                                stGolf7CarBodyStatusInfo.bFoldedRearviewMirror = false;
                                                            }
                                                        }
                                                        if ((bydata[5] & 1) > 0) {
                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo58 = Golf7CanService.m_stCarBodyStatusInfo;
                                                            stGolf7CarBodyStatusInfo.bParking_inside_the_car = true;
                                                        } else {
                                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo59 = Golf7CanService.m_stCarBodyStatusInfo;
                                                            stGolf7CarBodyStatusInfo.bParking_inside_the_car = false;
                                                        }
                                                    }
                                                } else {
                                                    if ((bydata[4] & 1) > 0) {
                                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo60 = Golf7CanService.m_stCarBodyStatusInfo;
                                                        stGolf7CarBodyStatusInfo.bActivateautomaticallyOn = true;
                                                    } else {
                                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo61 = Golf7CanService.m_stCarBodyStatusInfo;
                                                        stGolf7CarBodyStatusInfo.bActivateautomaticallyOn = false;
                                                    }
                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo62 = Golf7CanService.m_stCarBodyStatusInfo;
                                                    stGolf7CarBodyStatusInfo.byFrontvolume = (byte) (bydata[5] & 255 & 15);
                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo63 = Golf7CanService.m_stCarBodyStatusInfo;
                                                    stGolf7CarBodyStatusInfo.byFronttonesetting = (byte) (((bydata[5] & 255) & EventUtils.CARTYPE_Cruiser_100_LO) >> 4);
                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo64 = Golf7CanService.m_stCarBodyStatusInfo;
                                                    stGolf7CarBodyStatusInfo.byRearvolume = (byte) (bydata[6] & 255 & 15);
                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo65 = Golf7CanService.m_stCarBodyStatusInfo;
                                                    stGolf7CarBodyStatusInfo.byReartonesetting = (byte) (((bydata[6] & 255) & EventUtils.CARTYPE_Cruiser_100_LO) >> 4);
                                                }
                                            } else {
                                                if ((bydata[4] & 1) > 0) {
                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo66 = Golf7CanService.m_stCarBodyStatusInfo;
                                                    stGolf7CarBodyStatusInfo.bSpeedwarningOn = true;
                                                } else {
                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo67 = Golf7CanService.m_stCarBodyStatusInfo;
                                                    stGolf7CarBodyStatusInfo.bSpeedwarningOn = false;
                                                }
                                                if ((2 & bydata[4]) > 0) {
                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo68 = Golf7CanService.m_stCarBodyStatusInfo;
                                                    stGolf7CarBodyStatusInfo.bySpeed_Unit = (byte) 1;
                                                } else {
                                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo69 = Golf7CanService.m_stCarBodyStatusInfo;
                                                    stGolf7CarBodyStatusInfo.bySpeed_Unit = (byte) 0;
                                                }
                                                stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo70 = Golf7CanService.m_stCarBodyStatusInfo;
                                                stGolf7CarBodyStatusInfo.iSpeed = bydata[5] & 255;
                                            }
                                        } else {
                                            stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo71 = Golf7CanService.m_stCarBodyStatusInfo;
                                            stGolf7CarBodyStatusInfo.byESCsystemOn = (byte) (bydata[4] & 3);
                                        }
                                    } else {
                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo72 = Golf7CanService.m_stCarBodyStatusInfo;
                                        stGolf7CarBodyStatusInfo.byLang = bydata[4];
                                    }
                                } else {
                                    if ((bydata[4] & 1) > 0) {
                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo73 = Golf7CanService.m_stCarBodyStatusInfo;
                                        stGolf7CarBodyStatusInfo.iDistanceUnit = 1;
                                    } else {
                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo74 = Golf7CanService.m_stCarBodyStatusInfo;
                                        stGolf7CarBodyStatusInfo.iDistanceUnit = 0;
                                    }
                                    if ((2 & bydata[4]) > 0) {
                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo75 = Golf7CanService.m_stCarBodyStatusInfo;
                                        stGolf7CarBodyStatusInfo.iSpeedUnit = 1;
                                    } else {
                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo76 = Golf7CanService.m_stCarBodyStatusInfo;
                                        stGolf7CarBodyStatusInfo.iSpeedUnit = 0;
                                    }
                                    if ((bydata[4] & 4) > 0) {
                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo77 = Golf7CanService.m_stCarBodyStatusInfo;
                                        stGolf7CarBodyStatusInfo.iTemperatureUnit = 1;
                                    } else {
                                        stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo78 = Golf7CanService.m_stCarBodyStatusInfo;
                                        stGolf7CarBodyStatusInfo.iTemperatureUnit = 0;
                                    }
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo79 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.iVolumeUnit = ((bydata[4] & 240) & 255) >> 4;
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo80 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.iConsumptionUnit = bydata[5] & 255 & 15;
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo81 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.iPressureUnit = ((bydata[5] & 240) & 255) >> 4;
                                }
                            } else {
                                if ((bydata[4] & 1) > 0) {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo82 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bCurrentconsumptionOn = true;
                                } else {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo83 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bCurrentconsumptionOn = false;
                                }
                                if ((bydata[4] & 2) > 0) {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo84 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bAverageconsumptionOn = true;
                                } else {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo85 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bAverageconsumptionOn = false;
                                }
                                if ((bydata[4] & 4) > 0) {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo86 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bConvenience_consumersOn = true;
                                } else {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo87 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bConvenience_consumersOn = false;
                                }
                                if ((bydata[4] & 8) > 0) {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo88 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bEco_tipsOn = true;
                                } else {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo89 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bEco_tipsOn = false;
                                }
                                if ((bydata[4] & 16) > 0) {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo90 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bTravellingtimeOn = true;
                                } else {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo91 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bTravellingtimeOn = false;
                                }
                                if ((bydata[4] & 32) > 0) {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo92 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bDistance_traveledOn = true;
                                } else {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo93 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bDistance_traveledOn = false;
                                }
                                if ((bydata[4] & 64) > 0) {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo94 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bAveragespeedOn = true;
                                } else {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo95 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bAveragespeedOn = false;
                                }
                                if ((bydata[4] & 128) > 0) {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo96 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bDigital_speed_displayOn = true;
                                } else {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo97 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bDigital_speed_displayOn = false;
                                }
                                if ((bydata[5] & 1) > 0) {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo98 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bSpeed_warningOn = true;
                                } else {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo99 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bSpeed_warningOn = false;
                                }
                                if ((bydata[5] & 2) > 0) {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo100 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bOiltemperatureOn = true;
                                } else {
                                    stGolf7CarBodyStatusInfo stgolf7carbodystatusinfo101 = Golf7CanService.m_stCarBodyStatusInfo;
                                    stGolf7CarBodyStatusInfo.bOiltemperatureOn = false;
                                }
                            }
                            Golf7CanService.notifyToRefreshConsole();
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(Golf7CanService.TAG, "strCanVer: " + str);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanTimerInfoCmd(byte[] bydata) {
                            Log.i(Golf7CanService.TAG, "OnHandleCanTimerInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            stGolf7TimerInfo stgolf7timerinfo = Golf7CanService.m_Golf7TimerInfo;
                            stGolf7TimerInfo.iYear = (bydata[3] & 255) + 2000;
                            stGolf7TimerInfo stgolf7timerinfo2 = Golf7CanService.m_Golf7TimerInfo;
                            stGolf7TimerInfo.iMon = bydata[4] & 255;
                            stGolf7TimerInfo stgolf7timerinfo3 = Golf7CanService.m_Golf7TimerInfo;
                            stGolf7TimerInfo.iDay = bydata[5] & 255;
                            stGolf7TimerInfo stgolf7timerinfo4 = Golf7CanService.m_Golf7TimerInfo;
                            stGolf7TimerInfo.i24HourMode = bydata[6] & 128;
                            stGolf7TimerInfo stgolf7timerinfo5 = Golf7CanService.m_Golf7TimerInfo;
                            stGolf7TimerInfo.iHour = bydata[6] & 127;
                            stGolf7TimerInfo stgolf7timerinfo6 = Golf7CanService.m_Golf7TimerInfo;
                            stGolf7TimerInfo.iMin = bydata[7] & 255;
                            stGolf7TimerInfo stgolf7timerinfo7 = Golf7CanService.m_Golf7TimerInfo;
                            stGolf7TimerInfo.iSec = bydata[8] & 255;
                            stGolf7TimerInfo stgolf7timerinfo8 = Golf7CanService.m_Golf7TimerInfo;
                            stGolf7TimerInfo.iFormat = bydata[9] & 127;
                            if (Golf7CanService.this.mProvider != null) {
                                SysProviderOpt sysProviderOpt = Golf7CanService.this.mProvider;
                                StringBuilder sb = new StringBuilder();
                                stGolf7TimerInfo stgolf7timerinfo9 = Golf7CanService.m_Golf7TimerInfo;
                                sysProviderOpt.updateRecord(SysProviderOpt.SYS_TIMER_FORMAT_KEY, sb.append(stGolf7TimerInfo.iFormat).append("").toString());
                            }
                            Golf7CanService.notifyToRefreshConsole();
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGolf7CarInfor(byte[] byData) {
        int i;
        if (!bGolf7Enable || byData.length < 11) {
            return;
        }
        this.iCarSpeed = byData[3] & 255;
        byte[] bArr = {(byte) this.iCarSpeed, this.byEngineSpeedH, this.byEngineSpeedL};
        Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        if ((byData[5] & 255) == 1) {
            this.keyData = byData[4];
        }
        if (this.keyData == byData[4]) {
            switch (byData[4]) {
                case 1:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                        g_byKeyVal = 18;
                        if (mApp != null) {
                            sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    break;
                case 2:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                        g_byKeyVal = 19;
                        if (mApp != null) {
                            sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    break;
                case 3:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        g_byKeyVal = 17;
                        if (mApp != null) {
                            sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    break;
                case 4:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        g_byKeyVal = 116;
                        if (mApp != null) {
                            sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    break;
                case 5:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                        try {
                            if (mApp.getEvtService().GetBTStatus() <= 3 || mApp.getEvtService().GetBTStatus() <= 5) {
                                g_byKeyVal = 23;
                            } else {
                                g_byKeyVal = 22;
                            }
                            if (mApp != null) {
                                sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                            }
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    break;
                case 6:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                        g_byKeyVal = 22;
                        if (mApp != null) {
                            sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    break;
                case 8:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        g_byKeyVal = 2;
                        if (mApp != null) {
                            sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    break;
                case 9:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        g_byKeyVal = 3;
                        if (mApp != null) {
                            sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    break;
                case 11:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        g_byKeyVal = 16;
                        if (mApp != null) {
                            sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    break;
            }
        }
        if ((byData[5] & 255) == 0) {
            this.keyData = (byte) 0;
        }
        int i2 = (byData[9] & 255 & SupportMenu.USER_MASK) | ((byData[8] & 255) << 8);
        Log.i(TAG, "usWheel = " + i2);
        if (i2 >= 64995) {
            int i3 = 540 - (i2 - 64995);
            Log.i(TAG, "usWheel2 = " + i3);
            i = ((byte) (i3 / 14)) | 128;
        } else {
            i = i2 / 14;
        }
        int i4 = ((byte) i) & 255;
        Log.i(TAG, "wheel = " + i4);
        try {
            if (mApp == null || mApp.getEvtService() == null || !mApp.getEvtService().IsBackCarConneted()) {
                return;
            }
            sendBroadcastCanDataExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", i4);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGolf7DoorInfor(byte[] byData) {
        if (!bGolf7Enable || byData.length < 11) {
            return;
        }
        if ((byData[4] & 4) > 0) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 2) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 2) & 255);
        }
        if ((byData[4] & 8) > 0) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 3) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 3) & 255);
        }
        if ((byData[4] & 16) > 0) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 4) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 4) & 255);
        }
        if ((byData[4] & 32) > 0) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 5) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 5) & 255);
        }
        if ((byData[4] & 64) > 0) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 6) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 6) & 255);
        }
        if ((byData[4] & 128) > 0) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 7) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 7) & 255);
        }
        if (mbyDoorDataOld != mbyDoorData) {
            mbyDoorDataOld = mbyDoorData;
            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
            intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGolf7EngineSpeed(byte[] byData) {
        if (!bGolf7Enable || byData.length < 11) {
            return;
        }
        this.byEngineSpeedH = (byte) (byData[10] & 255);
        this.byEngineSpeedL = (byte) (byData[11] & 255);
        byte[] bArr = {(byte) this.iCarSpeed, byData[10], byData[11]};
        Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRadarInforEvt(byte[] byData) {
        if (!bGolf7Enable || byData.length < 17) {
            return;
        }
        for (int i = 0; i < 8; i++) {
            int i2 = i + 2;
            if ((byData[i2] & 255) > 0 && (byData[i2] & 255) < 255) {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRadarInforEvt1(byte[] byData) {
        if (!bGolf7Enable || byData.length < 17) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = (byData[i + 2] & 255) / 23;
            if (i2 >= 0 && i2 <= 7) {
                m_stBackRadarInfo[i] = (byte) this.iRadarArray[i2];
            } else {
                m_stBackRadarInfo[i] = (byte) this.iRadarArray[0];
            }
        }
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = (byData[i3 + 6] & 255) / 23;
            if (i4 >= 0 && i4 <= 7) {
                m_stHeadRadarInfo[i3] = (byte) this.iRadarArray[i4];
            } else {
                m_stHeadRadarInfo[i3] = (byte) this.iRadarArray[0];
            }
        }
        byte[] bArr = {1, m_stHeadRadarInfo[0], m_stHeadRadarInfo[1], m_stHeadRadarInfo[2], m_stHeadRadarInfo[3], m_stBackRadarInfo[0], m_stBackRadarInfo[1], m_stBackRadarInfo[2], m_stBackRadarInfo[3]};
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            if (mApp.getEvtService().IsBackCarConneted()) {
                EventUtils.sendBroadcastRadar(this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7SinceStart(byte[] byData) {
        if (!bGolf7Enable || byData.length < 11) {
            return;
        }
        stGolf7DrivingDataInfo.iavg_consumption_Since_startValue = ((byData[2] & 255) << 8) | (byData[3] & 255);
        stGolf7DrivingDataInfo.iRangeValue = ((byData[4] & 65535) << 8) | (byData[5] & 255);
        stGolf7DrivingDataInfo.iDistance_Since_startValue = ((byData[6] & 65535) << 8) | (byData[7] & 255);
        stGolf7DrivingDataInfo.iavg_Travellingtime_Since_startValue = ((byData[8] & 65535) << 8) | (byData[9] & 255);
        stGolf7DrivingDataInfo.iavg_speed_Since_startValue = byData[10] & 255;
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7LongTime(byte[] byData) {
        if (!bGolf7Enable || byData.length < 11) {
            return;
        }
        stGolf7DrivingDataInfo.iAvg_consumption_Long_termValue = ((byData[2] & 255) << 8) | (byData[3] & 255);
        stGolf7DrivingDataInfo.iRangeValue = ((byData[4] & 65535) << 8) | (byData[5] & 255);
        stGolf7DrivingDataInfo.iDistance_Long_termValue = ((byData[6] & 65535) << 8) | (byData[7] & 255);
        stGolf7DrivingDataInfo.iAvg_Travellingtime_Long_termValue = ((byData[8] & 65535) << 8) | (byData[9] & 255);
        stGolf7DrivingDataInfo.iAvg_speed_Long_termValue = byData[10] & 255;
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7SinceRefuelling(byte[] byData) {
        if (!bGolf7Enable || byData.length < 11) {
            return;
        }
        stGolf7DrivingDataInfo.iAvg_consumption_Since_refuelingValue = ((byData[2] & 255) << 8) | (byData[3] & 255);
        stGolf7DrivingDataInfo.iRangeValue = ((byData[4] & 65535) << 8) | (byData[5] & 255);
        stGolf7DrivingDataInfo.iDistance_Since_refuelingValue = ((byData[6] & 65535) << 8) | (byData[7] & 255);
        stGolf7DrivingDataInfo.iAvg_Travellingtime_Since_refuelingValue = ((byData[8] & 65535) << 8) | (byData[9] & 255);
        stGolf7DrivingDataInfo.iAvg_speed_Since_refuelingValue = byData[10] & 255;
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7Convconsumers(byte[] byData) {
        if (!bGolf7Enable || byData.length < 11) {
            return;
        }
        stGolf7DrivingDataInfo.iConvconsumersValue = byData[2] & 255;
        stGolf7DrivingDataInfo.byConvconsumersUnit = (byte) (byData[11] & 255);
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7ServiceNumer(byte[] byData) {
        if (!bGolf7Enable || byData.length < 21) {
            return;
        }
        try {
            stServiceInfo.cVehicleNO = new String(byData, 2, byData.length - 3, "CP936");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        Log.i(TAG, "m_stServiceInfo.cVehicleNO = " + stServiceInfo.cVehicleNO);
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7ServiceDev(byte[] byData) {
        if (!bGolf7Enable || byData.length < 11) {
            return;
        }
        stServiceInfo.byVolkswageninspectionDistanceUnit = (byte) (byData[2] & 255);
        stServiceInfo.byOil_change_service_DistanceUnit = (byte) (byData[2] & 255);
        stServiceInfo.byVolkswageninspectionDaysMode = (byte) ((byData[3] & 192) >> 6);
        stServiceInfo.byVolkswageninspectionDistanceMode = (byte) ((byData[3] & 48) >> 4);
        stServiceInfo.byOil_change_service_DaysMode = (byte) ((byData[3] & 12) >> 2);
        stServiceInfo.byOil_change_service_DistanceMode = (byte) (byData[3] & 3);
        stServiceInfo.iVolkswageninspectionDays = (byData[5] & 255) + ((byData[4] & 255) * 256);
        stServiceInfo.iVolkswageninspectionDistance = ((byData[7] & 255) + ((byData[6] & 255) * 256)) * 100;
        stServiceInfo.iOil_change_service_Days = (byData[9] & 255) + ((byData[8] & 255) * 256);
        stServiceInfo.iOil_change_service_Distance = ((byData[11] & 255) + ((byData[10] & 255) * 256)) * 100;
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7CarStatusnfo(byte[] byData) {
        if (!bGolf7Enable || byData.length < 8) {
            return;
        }
        if ((byData[3] & 128) > 0) {
            stGolf7CarBodyStatusInfo.bActivateautomaticallyOn = true;
        } else {
            stGolf7CarBodyStatusInfo.bActivateautomaticallyOn = false;
        }
        stGolf7CarBodyStatusInfo.byFrontvolume = (byte) (byData[4] & 255);
        stGolf7CarBodyStatusInfo.byFronttonesetting = (byte) (byData[5] & 255);
        stGolf7CarBodyStatusInfo.byRearvolume = (byte) (byData[6] & 255);
        stGolf7CarBodyStatusInfo.byReartonesetting = (byte) (byData[7] & 255);
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7CarTypresInfo(byte[] byData) {
        if (!bGolf7Enable || byData.length < 4) {
            return;
        }
        if ((byData[3] & 128) > 0) {
            stGolf7CarBodyStatusInfo.bSpeedwarningOn = true;
        } else {
            stGolf7CarBodyStatusInfo.bSpeedwarningOn = false;
        }
        stGolf7CarBodyStatusInfo.iSpeed = byData[4] & 255;
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7AssistanceInfo(byte[] byData) {
        if (!bGolf7Enable || byData.length < 4) {
            return;
        }
        if ((byData[9] & 32) > 0) {
            stGolf7CarBodyStatusInfo.bLastdistanceOn = true;
        } else {
            stGolf7CarBodyStatusInfo.bLastdistanceOn = false;
        }
        if ((byData[10] & 128) > 0) {
            stGolf7CarBodyStatusInfo.bFrontAssistActiveOn = true;
        } else {
            stGolf7CarBodyStatusInfo.bFrontAssistActiveOn = false;
        }
        if ((byData[10] & 64) > 0) {
            stGolf7CarBodyStatusInfo.bFrontAssistAdvancewarningOn = true;
        } else {
            stGolf7CarBodyStatusInfo.bFrontAssistAdvancewarningOn = false;
        }
        if ((byData[10] & 32) > 0) {
            stGolf7CarBodyStatusInfo.bFrontAssistDisplaydistancewarning = true;
        } else {
            stGolf7CarBodyStatusInfo.bFrontAssistDisplaydistancewarning = false;
        }
        stGolf7CarBodyStatusInfo.byACCDriveprogram = (byte) (((byData[9] & 255) & EventUtils.CARTYPE_TOYOTA_FORTUNE_LO) >> 6);
        Log.i(TAG, "m_stCarBodyStatusInfo.byACCDriveprogram = " + ((int) stGolf7CarBodyStatusInfo.byACCDriveprogram));
        stGolf7CarBodyStatusInfo.byACCDistance = (byte) (byData[9] & 255 & 31);
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7OpenClosingInfo(byte[] byData) {
        if (!bGolf7Enable || byData.length < 5) {
            return;
        }
        stGolf7CarBodyStatusInfo.byConvOpening = (byte) (((byData[4] & 255) & EventUtils.CARTYPE_TOYOTA_FORTUNE_LO) >> 6);
        stGolf7CarBodyStatusInfo.byDoor_unlocking = (byte) (((byData[5] & 255) & EventUtils.CARTYPE_TOYOTA_FORTUNE_LO) >> 6);
        if ((byData[5] & 32) > 0) {
            stGolf7CarBodyStatusInfo.bAutomatic_locking = true;
        } else {
            stGolf7CarBodyStatusInfo.bAutomatic_locking = false;
        }
        if ((byData[5] & 16) > 0) {
            stGolf7CarBodyStatusInfo.bSeat_remote_key_Memory_Match = true;
        } else {
            stGolf7CarBodyStatusInfo.bSeat_remote_key_Memory_Match = false;
        }
        if ((byData[5] & 8) > 0) {
            stGolf7CarBodyStatusInfo.bInductive_trunk_lid = true;
        } else {
            stGolf7CarBodyStatusInfo.bInductive_trunk_lid = false;
        }
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7LightInfo2(byte[] byData) {
        if (!bGolf7Enable || byData.length < 9) {
            return;
        }
        stGolf7CarBodyStatusInfo.byAmbient_lighting_color = (byte) (byData[4] & 255);
        stGolf7CarBodyStatusInfo.byMood_lighting = (byte) (byData[5] & 255);
        stGolf7CarBodyStatusInfo.byRight_front_room_lighting_adjustment = (byte) (byData[6] & 255);
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7LightInfo(byte[] byData) {
        if (!bGolf7Enable || byData.length < 10) {
            return;
        }
        if ((byData[5] & 128) > 0) {
            stGolf7CarBodyStatusInfo.bDynamic_Light_Assist = true;
        } else {
            stGolf7CarBodyStatusInfo.bDynamic_Light_Assist = false;
        }
        if ((byData[5] & 64) > 0) {
            stGolf7CarBodyStatusInfo.bDynamic_Bend_Light = true;
        } else {
            stGolf7CarBodyStatusInfo.bDynamic_Bend_Light = false;
        }
        stGolf7CarBodyStatusInfo.iSwitchontime = ((byData[5] & 255) & 48) >> 4;
        if ((byData[5] & 8) > 0) {
            stGolf7CarBodyStatusInfo.bAutomatic_headlight_control_in_rain = true;
        } else {
            stGolf7CarBodyStatusInfo.bAutomatic_headlight_control_in_rain = false;
        }
        if ((byData[5] & 4) > 0) {
            stGolf7CarBodyStatusInfo.bLanechangeflash = true;
        } else {
            stGolf7CarBodyStatusInfo.bLanechangeflash = false;
        }
        if ((byData[5] & 2) > 0) {
            stGolf7CarBodyStatusInfo.byTravelmode = (byte) 1;
        } else {
            stGolf7CarBodyStatusInfo.byTravelmode = (byte) 0;
        }
        stGolf7CarBodyStatusInfo.byInstrument_or_switch_lighting = (byte) (byData[6] & 255);
        stGolf7CarBodyStatusInfo.byDoor_ambient_light = (byte) (byData[7] & 255);
        stGolf7CarBodyStatusInfo.byFootwell_light = (byte) (byData[8] & 255);
        stGolf7CarBodyStatusInfo.byComing_home_function = (byte) (byData[9] & 255);
        stGolf7CarBodyStatusInfo.byLeaving_home_Function = (byte) (byData[10] & 255);
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7MirrorsWipersInfo(byte[] byData) {
        if (!bGolf7Enable || byData.length < 5) {
            return;
        }
        if ((byData[4] & 128) > 0) {
            stGolf7CarBodyStatusInfo.bSynchronous_adjustment = true;
        } else {
            stGolf7CarBodyStatusInfo.bSynchronous_adjustment = false;
        }
        if ((byData[4] & 64) > 0) {
            stGolf7CarBodyStatusInfo.bLower_while_reversing = true;
        } else {
            stGolf7CarBodyStatusInfo.bLower_while_reversing = false;
        }
        if ((byData[4] & 32) > 0) {
            stGolf7CarBodyStatusInfo.bParking_inside_the_car = true;
        } else {
            stGolf7CarBodyStatusInfo.bParking_inside_the_car = false;
        }
        if ((byData[5] & 128) > 0) {
            stGolf7CarBodyStatusInfo.bAutomatic_wiping_in_rain = true;
        } else {
            stGolf7CarBodyStatusInfo.bAutomatic_wiping_in_rain = false;
        }
        if ((byData[5] & 64) > 0) {
            stGolf7CarBodyStatusInfo.bRear_window_wiping_in_reverse_gear = true;
        } else {
            stGolf7CarBodyStatusInfo.bRear_window_wiping_in_reverse_gear = false;
        }
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7MFDInfo(byte[] byData) {
        if (!bGolf7Enable || byData.length < 5) {
            return;
        }
        if ((byData[4] & 128) > 0) {
            stGolf7CarBodyStatusInfo.bCurrentconsumptionOn = true;
        } else {
            stGolf7CarBodyStatusInfo.bCurrentconsumptionOn = false;
        }
        if ((byData[4] & 64) > 0) {
            stGolf7CarBodyStatusInfo.bAverageconsumptionOn = true;
        } else {
            stGolf7CarBodyStatusInfo.bAverageconsumptionOn = false;
        }
        if ((byData[4] & 32) > 0) {
            stGolf7CarBodyStatusInfo.bConvenience_consumersOn = true;
        } else {
            stGolf7CarBodyStatusInfo.bConvenience_consumersOn = false;
        }
        if ((byData[4] & 16) > 0) {
            stGolf7CarBodyStatusInfo.bEco_tipsOn = true;
        } else {
            stGolf7CarBodyStatusInfo.bEco_tipsOn = false;
        }
        if ((byData[4] & 8) > 0) {
            stGolf7CarBodyStatusInfo.bTravellingtimeOn = true;
        } else {
            stGolf7CarBodyStatusInfo.bTravellingtimeOn = false;
        }
        if ((byData[4] & 4) > 0) {
            stGolf7CarBodyStatusInfo.bDistance_traveledOn = true;
        } else {
            stGolf7CarBodyStatusInfo.bDistance_traveledOn = false;
        }
        if ((byData[4] & 2) > 0) {
            stGolf7CarBodyStatusInfo.bAveragespeedOn = true;
        } else {
            stGolf7CarBodyStatusInfo.bAveragespeedOn = false;
        }
        if ((byData[4] & 1) > 0) {
            stGolf7CarBodyStatusInfo.bDigital_speed_displayOn = true;
        } else {
            stGolf7CarBodyStatusInfo.bDigital_speed_displayOn = false;
        }
        if ((byData[5] & 128) > 0) {
            stGolf7CarBodyStatusInfo.bSpeed_warningOn = true;
        } else {
            stGolf7CarBodyStatusInfo.bSpeed_warningOn = false;
        }
        if ((byData[5] & 64) > 0) {
            stGolf7CarBodyStatusInfo.bOiltemperatureOn = true;
        } else {
            stGolf7CarBodyStatusInfo.bOiltemperatureOn = false;
        }
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7ESCSystemInfo(byte[] byData) {
        if (!bGolf7Enable || byData.length < 3) {
            return;
        }
        stGolf7CarBodyStatusInfo.byESCsystemOn = (byte) ((byData[3] & 96) >> 5);
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7DrivingModeInfo(byte[] byData) {
        if (!bGolf7Enable || byData.length < 4) {
            return;
        }
        if ((byData[3] & 128) > 0) {
            stGolf7CarBodyStatusInfo.bComfort = true;
        } else {
            stGolf7CarBodyStatusInfo.bComfort = false;
        }
        if ((byData[3] & 64) > 0) {
            stGolf7CarBodyStatusInfo.bNormal = true;
        } else {
            stGolf7CarBodyStatusInfo.bNormal = false;
        }
        if ((byData[3] & 32) > 0) {
            stGolf7CarBodyStatusInfo.bSport = true;
        } else {
            stGolf7CarBodyStatusInfo.bSport = false;
        }
        if ((byData[3] & 16) > 0) {
            stGolf7CarBodyStatusInfo.bEco = true;
        } else {
            stGolf7CarBodyStatusInfo.bEco = false;
        }
        if ((byData[3] & 8) > 0) {
            stGolf7CarBodyStatusInfo.bIndivdual = true;
        } else {
            stGolf7CarBodyStatusInfo.bIndivdual = false;
        }
        stGolf7CarBodyStatusInfo.iDCC = (byData[4] & 192) >> 6;
        stGolf7CarBodyStatusInfo.iDynamic_Bend_lighting = (byData[4] & 48) >> 4;
        stGolf7CarBodyStatusInfo.iEngine = (byData[4] & 12) >> 2;
        stGolf7CarBodyStatusInfo.iACC = 3 & byData[4];
        stGolf7CarBodyStatusInfo.iAir_Conditioning = (byData[5] & 128) >> 7;
        stGolf7CarBodyStatusInfo.iSteering = (byData[5] & 64) >> 6;
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7UnitInfo(byte[] byData) {
        if (!bGolf7Enable || byData.length < 4) {
            return;
        }
        if ((byData[3] & 128) > 0) {
            stGolf7CarBodyStatusInfo.iDistanceUnit = 1;
        } else {
            stGolf7CarBodyStatusInfo.iDistanceUnit = 0;
        }
        if ((byData[3] & 64) > 0) {
            stGolf7CarBodyStatusInfo.iSpeedUnit = 1;
        } else {
            stGolf7CarBodyStatusInfo.iSpeedUnit = 0;
        }
        if ((byData[3] & 32) > 0) {
            stGolf7CarBodyStatusInfo.iTemperatureUnit = 1;
        } else {
            stGolf7CarBodyStatusInfo.iTemperatureUnit = 0;
        }
        stGolf7CarBodyStatusInfo.iVolumeUnit = ((byData[3] & 24) & 255) >> 3;
        Log.i(TAG, "m_stCarBodyStatusInfo.iVolumeUnit = " + stGolf7CarBodyStatusInfo.iVolumeUnit);
        stGolf7CarBodyStatusInfo.iConsumptionUnit = ((byData[3] & 255) & 6) >> 1;
        Log.i(TAG, "m_stCarBodyStatusInfo.iConsumptionUnit = " + stGolf7CarBodyStatusInfo.iConsumptionUnit);
        stGolf7CarBodyStatusInfo.iPressureUnit = ((byData[4] & 192) & 255) >> 6;
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7TimerInfo(byte[] byData) {
        if (!bGolf7Enable || byData.length < 11) {
            return;
        }
        stGolf7TimerInfo.iYear = (byData[8] & 255) + 2000;
        stGolf7TimerInfo.iMon = byData[9] & 255;
        stGolf7TimerInfo.iDay = byData[10] & 255;
        stGolf7TimerInfo.i24HourMode = byData[6] & 128;
        stGolf7TimerInfo.iHour = byData[3] & 127;
        stGolf7TimerInfo.iMin = byData[4] & 255;
        stGolf7TimerInfo.iFormat = (byData[11] & 127) - 1;
        notifyToRefreshConsole();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7CanBusVerInfo(byte[] byData) {
        if (!bGolf7Enable || byData.length < 18) {
            return;
        }
        String str = new String(byData, 2, byData.length - 3);
        Log.i(TAG, "strCanVer = " + str);
        if (byData.length < 4 || mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            mApp.getEvtService().SetCanVer(str);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshGolf7AirInfor() {
        boolean z;
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        if (this.mAirSupplierID == 14 && (this.mCarType == 142 || this.mCarType == 141)) {
            setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bAQSCircle);
        } else {
            setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        }
        if (this.mAirSupplierID == 14 && (this.mCarType == 142 || this.mCarType == 141)) {
            if (this.mCarAirState.bSmallAutoOn || this.mCarAirState.bAutoOn2) {
                setAirBtnColor(R.id.btnAuto, true);
                DayNightTextView dayNightTextView = this.mAutoLevel;
                if (dayNightTextView != null) {
                    dayNightTextView.setSelect(true);
                    if (this.mCarAirState.bAutoOn2) {
                        this.mAutoLevel.setText(AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
                    } else {
                        this.mAutoLevel.setText(AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                    }
                }
            } else {
                setAirBtnColor(R.id.btnAuto, false);
                DayNightTextView dayNightTextView2 = this.mAutoLevel;
                if (dayNightTextView2 != null) {
                    dayNightTextView2.setSelect(false);
                    this.mAutoLevel.setText(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                }
            }
        } else {
            setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
            if (this.mCarAirState.bAutoOn2) {
                setAirBtnColor(R.id.btnAuto, true);
                DayNightTextView dayNightTextView3 = this.mAutoLevel;
                if (dayNightTextView3 != null) {
                    dayNightTextView3.setSelect(true);
                    this.mAutoLevel.setText(AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
                }
            } else {
                DayNightTextView dayNightTextView4 = this.mAutoLevel;
                if (dayNightTextView4 != null) {
                    dayNightTextView4.setSelect(false);
                    this.mAutoLevel.setText("");
                }
            }
        }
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
        setAirBtnColor(R.id.btnRearRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnAQS, this.mCarAirState.bAQSCircle);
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
        TempView tempView3 = (TempView) this.mCarAirView.findViewById(R.id.vwRearLeftTemp);
        String str3 = this.mCarAirState.m_byRearLeftTemp;
        if (tempView3 != null) {
            tempView3.setText(str3);
        }
        TempView tempView4 = (TempView) this.mCarAirView.findViewById(R.id.vwRearRightTemp);
        String str4 = this.mCarAirState.m_byRearLeftTemp;
        if (tempView4 != null) {
            tempView4.setText(str4);
        }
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
        DayNightTextView dayNightTextView5 = (DayNightTextView) this.mCarAirView.findViewById(R.id.tvAirStrength);
        if (dayNightTextView5 != null) {
            if (this.mCarAirState.iAirStrength == 1) {
                dayNightTextView5.setText(R.string.lbl_mi);
            } else if (this.mCarAirState.iAirStrength == 2) {
                dayNightTextView5.setText(R.string.lbl_hi);
            } else {
                dayNightTextView5.setText(R.string.lbl_lo);
            }
        }
        setAirFanLevel(this.mCarAirState.byFunStrength);
        setRearAirFanLevel(this.mCarAirState.byRearFunStrength);
        ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton2 != null) {
            imageButton2.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        setAirBtnColor(R.id.btnRearFWndDefrost, this.mCarAirState.bRearFunDirectHead);
        setAirBtnColor(R.id.btnRearAuto, this.mCarAirState.bRearAutoOn);
        int i5 = this.mCarAirState.bRearLeftSeatheatLevel;
        setAirBtnColor(R.id.btnRearLeftSeatHot, this.mCarAirState.bRearLeftSeatheatLevel > 0);
        TextView textView5 = (TextView) this.mCarAirView.findViewById(R.id.tvRearLeftSeatHot);
        if (i5 != 0) {
            if ((i5 == 1 || i5 == 2 || i5 == 3) && textView5 != null) {
                textView5.setText("" + i5);
            }
        } else if (textView5 != null) {
            textView5.setText("");
        }
        int i6 = this.mCarAirState.bRearRightSeatheatLevel;
        setAirBtnColor(R.id.btnRearRightSeatHot, this.mCarAirState.bRearRightSeatheatLevel > 0);
        TextView textView6 = (TextView) this.mCarAirView.findViewById(R.id.tvRearRightSeatHot);
        if (i6 == 0) {
            if (textView6 != null) {
                textView6.setText("");
            }
        } else if ((i6 == 1 || i6 == 2 || i6 == 3) && textView6 != null) {
            textView6.setText("" + i2);
        }
    }

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (horizonSeekBar != null) {
            if (level >= 8) {
                horizonSeekBar.setDrawText("A");
            } else {
                horizonSeekBar.setDrawText("" + level);
            }
            horizonSeekBar.setProgress(level);
        }
    }

    private void setRearAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbRearAirLevel);
        Log.i(TAG, "setRearLeftAirFanLevel: ");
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

    private void setVWAirFanLvl(int level) {
        HorizonSeekBar horizonSeekBar;
        if (this.mCarAirView == null || (horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel)) == null) {
            return;
        }
        if (this.mLogoType == 113 && this.mCarYear == 1) {
            if (horizonSeekBar != null) {
                horizonSeekBar.setMax(6);
            }
        } else if (this.mLogoType == 128 && horizonSeekBar != null) {
            horizonSeekBar.setMax(4);
        }
        if (level >= 8) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    public void stopProcessCmdThread() {
        if (this.mProcessHandler != null) {
            this.mProcessHandler.sendEmptyMessage(256);
        }
    }

    class RZCClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        RZCClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (Golf7CanService.this.mBtnDelLongClick != null) {
                    Golf7CanService.this.mBtnDelLongClick.exitThread();
                    Golf7CanService.this.mBtnDelLongClick = null;
                }
                Golf7CanService.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                Golf7CanService.this.mBtnDelLongClick.setView(v, this, this);
                Golf7CanService.this.mBtnDelLongClick.start();
                Golf7CanService.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (Golf7CanService.this.mBtnDelLongClick != null) {
                return Golf7CanService.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            byte[] bArr = {-58, 2, 0, 0};
            switch (v.getId()) {
                case R.id.BtnAirStrength /* -1609957365 */:
                    if (Golf7CanService.this.mCarAirState.iAirStrength == 0) {
                        bArr[2] = 51;
                        bArr[3] = 0;
                        Golf7CanService.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 51;
                        bArr[3] = 1;
                        Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    } else if (Golf7CanService.this.mCarAirState.iAirStrength == 1) {
                        bArr[2] = 52;
                        bArr[3] = 0;
                        Golf7CanService.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 52;
                        bArr[3] = 1;
                        Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    } else {
                        bArr[2] = 50;
                        bArr[3] = 0;
                        Golf7CanService.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 50;
                        bArr[3] = 1;
                        Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    }
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    bArr[2] = 21;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 21;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    if (Golf7CanService.this.mCarAirState.bAQSCircle) {
                        bArr[2] = -80;
                        bArr[3] = 0;
                    } else {
                        bArr[2] = -80;
                        bArr[3] = 1;
                    }
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    bArr[2] = 16;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 16;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                    if (Golf7CanService.this.mlytHighLanderRearAir != null) {
                        if (Golf7CanService.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            Golf7CanService.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            Golf7CanService.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    if (Golf7CanService.this.mCarAirState.bFunDirectHead) {
                        bArr[2] = EventUtils.MCU_KEY_XING;
                        bArr[3] = 0;
                    } else {
                        bArr[2] = EventUtils.MCU_KEY_XING;
                        bArr[3] = 1;
                    }
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    Golf7CanService.this.mCarAirState.byFunStrength++;
                    if (Golf7CanService.this.mCarAirState.byFunStrength > 7) {
                        Golf7CanService.this.mCarAirState.byFunStrength = 7;
                    }
                    bArr[2] = EventUtils.MCU_KEY_JING;
                    bArr[3] = (byte) Golf7CanService.this.mCarAirState.byFunStrength;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    if (Golf7CanService.this.mCarAirState.bFunDirectFoot) {
                        bArr[2] = EventUtils.MCU_KEY_PAUSE;
                        bArr[3] = 0;
                    } else {
                        bArr[2] = EventUtils.MCU_KEY_PAUSE;
                        bArr[3] = 1;
                    }
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    if (Golf7CanService.this.mCarAirState.bFunDirectLevel) {
                        bArr[2] = EventUtils.CMD_CAR_INFO;
                        bArr[3] = 0;
                    } else {
                        bArr[2] = EventUtils.CMD_CAR_INFO;
                        bArr[3] = 1;
                    }
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    Golf7CanService.this.mCarAirState.byFunStrength--;
                    if (Golf7CanService.this.mCarAirState.byFunStrength < 0) {
                        Golf7CanService.this.mCarAirState.byFunStrength = 0;
                    }
                    bArr[2] = EventUtils.MCU_KEY_JING;
                    bArr[3] = (byte) Golf7CanService.this.mCarAirState.byFunStrength;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = EventUtils.MCU_KEY_APPLIST;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = EventUtils.MCU_KEY_APPLIST;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    bArr[2] = 11;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 11;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    if (Golf7CanService.this.mCarAirState.bAirOn) {
                        bArr[2] = -78;
                        bArr[3] = 0;
                    } else {
                        bArr[2] = -78;
                        bArr[3] = 1;
                    }
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    bArr[2] = 20;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 20;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearAir /* -1609954537 */:
                    if (Golf7CanService.this.mlytHighLanderRearAir != null) {
                        if (Golf7CanService.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            Golf7CanService.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            Golf7CanService.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    bArr[2] = 41;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 41;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    bArr[2] = 40;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 40;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    bArr[2] = 39;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 39;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    bArr[2] = 38;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 38;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    bArr[2] = 42;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 42;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[2] = -71;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[2] = -80;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    bArr[2] = 13;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 13;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 2, -84, 1};
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[2] = 6;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 7;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = 12;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = 13;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[2] = 14;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[2] = 15;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
            }
            return false;
        }
    }

    class VWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        VWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (Golf7CanService.this.mBtnDelLongClick != null) {
                    Golf7CanService.this.mBtnDelLongClick.exitThread();
                    Golf7CanService.this.mBtnDelLongClick = null;
                }
                Golf7CanService.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                Golf7CanService.this.mBtnDelLongClick.setView(v, this, this);
                Golf7CanService.this.mBtnDelLongClick.start();
                Golf7CanService.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (Golf7CanService.this.mBtnDelLongClick != null) {
                return Golf7CanService.this.mBtnDelLongClick.dispatchTouchEvent(event);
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
                case R.id.BtnAirStrength /* -1609957365 */:
                    if (Golf7CanService.this.mCarAirState.iAirStrength == 0) {
                        bArr[2] = 51;
                        bArr[3] = 0;
                        Golf7CanService.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 51;
                        bArr[3] = 1;
                        Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    } else if (Golf7CanService.this.mCarAirState.iAirStrength == 1) {
                        bArr[2] = 52;
                        bArr[3] = 0;
                        Golf7CanService.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 52;
                        bArr[3] = 1;
                        Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    } else {
                        bArr[2] = 50;
                        bArr[3] = 0;
                        Golf7CanService.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 50;
                        bArr[3] = 1;
                        Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    }
                    break;
                case R.id.btnAC /* -1609955064 */:
                    bArr[2] = 23;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 23;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    bArr[2] = 24;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 24;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAQS /* -1609955061 */:
                    bArr[2] = 49;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 49;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    bArr[2] = 21;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 21;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    bArr[2] = 25;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 25;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    bArr[2] = 16;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 16;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                    if (Golf7CanService.this.mlytHighLanderRearAir != null) {
                        if (Golf7CanService.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            Golf7CanService.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            Golf7CanService.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    bArr[2] = 55;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 55;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    bArr[2] = 19;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 19;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[2] = 10;
                    bArr[3] = 10;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 10;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    Golf7CanService.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    bArr[2] = 57;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 57;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    bArr[2] = 56;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 56;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 9;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 9;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    Golf7CanService.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = 3;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 3;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = 2;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 2;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    bArr[2] = 11;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 11;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    bArr[2] = 1;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 1;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    bArr[2] = 20;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 20;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearAir /* -1609954537 */:
                    if (Golf7CanService.this.mlytHighLanderRearAir != null) {
                        if (Golf7CanService.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            Golf7CanService.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            Golf7CanService.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    bArr[2] = 41;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 41;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    bArr[2] = 40;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 40;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    bArr[2] = 39;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 39;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    bArr[2] = 38;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 38;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    bArr[2] = 42;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 42;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[2] = 5;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 5;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[2] = 4;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 4;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    bArr[2] = 13;
                    bArr[3] = 0;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 13;
                    bArr[3] = 1;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 2, -84, 1};
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[2] = 6;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 7;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = 12;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = 13;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[2] = 14;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[2] = 15;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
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
                if (Golf7CanService.this.mBtnDelLongClick != null) {
                    Golf7CanService.this.mBtnDelLongClick.exitThread();
                    Golf7CanService.this.mBtnDelLongClick = null;
                }
                Golf7CanService.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                Golf7CanService.this.mBtnDelLongClick.setView(v, this, this);
                Golf7CanService.this.mBtnDelLongClick.start();
                Golf7CanService.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (Golf7CanService.this.mBtnDelLongClick != null) {
                return Golf7CanService.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(Golf7CanService.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    Golf7CanService.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    Golf7CanService.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    Golf7CanService.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    Golf7CanService.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    Golf7CanService.this.sendVWAirKey(8);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    Golf7CanService.this.sendVWAirKey(3);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    Golf7CanService.this.sendVWAirKey(38);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    Golf7CanService.this.sendVWAirKey(20);
                    Golf7CanService.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    Golf7CanService.this.sendVWAirKey(31);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    Golf7CanService.this.sendVWAirKey(29);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    Golf7CanService.this.sendVWAirKey(21);
                    Golf7CanService.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    Golf7CanService.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    Golf7CanService.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    Golf7CanService.this.sendVWAirKey(45);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    Golf7CanService.this.sendVWAirKey(13);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    Golf7CanService.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    Golf7CanService.this.sendVWAirKey(4);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    Golf7CanService.this.sendVWAirKey(37);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    Golf7CanService.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    Golf7CanService.this.sendVWAirKey(12);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    Golf7CanService.this.sendVWAirKey(46);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    Golf7CanService.this.sendVWAirKey(14);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    Golf7CanService.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    Golf7CanService.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    Golf7CanService.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    Golf7CanService.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    Golf7CanService.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    Golf7CanService.this.sendVWAirKey(12);
                    break;
            }
            return false;
        }
    }

    class XPClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        XPClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (Golf7CanService.this.mBtnDelLongClick != null) {
                    Golf7CanService.this.mBtnDelLongClick.exitThread();
                    Golf7CanService.this.mBtnDelLongClick = null;
                }
                Golf7CanService.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                Golf7CanService.this.mBtnDelLongClick.setView(v, this, this);
                Golf7CanService.this.mBtnDelLongClick.start();
                Golf7CanService.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (Golf7CanService.this.mBtnDelLongClick != null) {
                return Golf7CanService.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            int i2;
            if (view instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) view;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (view.getId()) {
                case R.id.BtnAirStrength /* -1609957365 */:
                    int i3 = Golf7CanService.this.mCarAirState.iAirStrength + 1;
                    i = i3 <= 2 ? i3 : 0;
                    byte[] bArr = {-58, 2, -79, 1};
                    bArr[3] = (byte) i;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAC /* -1609955064 */:
                    byte[] bArr2 = {-58, 2, -66, 1};
                    bArr2[3] = (byte) (!Golf7CanService.this.mCarAirState.bAcOn ? 1 : 0);
                    Golf7CanService.this.SendCmdLstToCanbus(bArr2);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    Golf7CanService.this.SendCmdLstToCanbus(new byte[]{-58, 2, -69, 2});
                    break;
                case R.id.btnAQS /* -1609955061 */:
                    byte[] bArr3 = {-58, 2, -80, 1};
                    bArr3[3] = (byte) (!Golf7CanService.this.mCarAirState.bAQSCircle ? 1 : 0);
                    Golf7CanService.this.SendCmdLstToCanbus(bArr3);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    Golf7CanService.this.SendCmdLstToCanbus(new byte[]{-58, 2, -69, 1});
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    byte[] bArr4 = {-58, 2, -65, 1};
                    bArr4[3] = (byte) (!Golf7CanService.this.mCarAirState.bOutCircleOn ? 1 : 0);
                    Golf7CanService.this.SendCmdLstToCanbus(bArr4);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    byte[] bArr5 = {-58, 2, -77, 1};
                    bArr5[3] = (byte) (!Golf7CanService.this.mCarAirState.bDualOn ? 1 : 0);
                    Golf7CanService.this.SendCmdLstToCanbus(bArr5);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                    if (Golf7CanService.this.mlytHighLanderRearAir != null) {
                        if (Golf7CanService.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            Golf7CanService.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            Golf7CanService.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    int i4 = !Golf7CanService.this.mCarAirState.bFunDirectHead ? 1 : 0;
                    byte[] bArr6 = {-58, 2, EventUtils.MCU_KEY_XING, 1};
                    bArr6[3] = (byte) i4;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr6);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    Golf7CanService.this.SendCmdLstToCanbus(new byte[]{-58, 2, -69, 3});
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    int i5 = Golf7CanService.this.mCarAirState.byFunStrength + 1;
                    i2 = i5 < 7 ? i5 : 7;
                    byte[] bArr7 = {-58, 2, EventUtils.MCU_KEY_JING, 0};
                    bArr7[3] = (byte) i2;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr7);
                    Golf7CanService.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    int i6 = !Golf7CanService.this.mCarAirState.bFunDirectFoot ? 1 : 0;
                    byte[] bArr8 = {-58, 2, EventUtils.MCU_KEY_PAUSE, 1};
                    bArr8[3] = (byte) i6;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr8);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    int i7 = !Golf7CanService.this.mCarAirState.bFunDirectLevel ? 1 : 0;
                    byte[] bArr9 = {-58, 2, EventUtils.CMD_CAR_INFO, 1};
                    bArr9[3] = (byte) i7;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr9);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    int i8 = Golf7CanService.this.mCarAirState.byFunStrength - 1;
                    i = i8 > 0 ? i8 : 0;
                    byte[] bArr10 = {-58, 2, EventUtils.MCU_KEY_JING, 0};
                    bArr10[3] = (byte) i;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr10);
                    Golf7CanService.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    Golf7CanService.this.SendCmdLstToCanbus(new byte[]{-58, 2, EventUtils.MCU_KEY_APPLIST, 1});
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    Golf7CanService.this.SendCmdLstToCanbus(new byte[]{-58, 2, EventUtils.MCU_KEY_APPLIST, 0});
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    int i9 = Golf7CanService.this.mCarAirState.bLeftSeatHotLevel + 1;
                    i = i9 <= 3 ? i9 : 0;
                    byte[] bArr11 = {-58, 2, -83, 1};
                    bArr11[3] = (byte) i;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr11);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    byte[] bArr12 = {-58, 2, -78, 1};
                    bArr12[3] = (byte) (!Golf7CanService.this.mCarAirState.bAirOn ? 1 : 0);
                    Golf7CanService.this.SendCmdLstToCanbus(bArr12);
                    break;
                case R.id.btnRearAir /* -1609954537 */:
                    if (Golf7CanService.this.mlytHighLanderRearAir != null) {
                        if (Golf7CanService.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            Golf7CanService.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            Golf7CanService.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    int i10 = Golf7CanService.this.mCarAirState.byRearFunStrength + 1;
                    i2 = i10 < 7 ? i10 : 7;
                    byte[] bArr13 = {-58, 2, -90, 1};
                    bArr13[3] = (byte) i2;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr13);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    int i11 = Golf7CanService.this.mCarAirState.byRearFunStrength - 1;
                    i = i11 > 0 ? i11 : 0;
                    byte[] bArr14 = {-58, 2, -90, 1};
                    bArr14[3] = (byte) i;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr14);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    Golf7CanService.this.SendCmdLstToCanbus(new byte[]{-58, 2, -70, 1});
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    Golf7CanService.this.SendCmdLstToCanbus(new byte[]{-58, 2, -70, 0});
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    int i12 = !Golf7CanService.this.mCarAirState.bRearLock ? 1 : 0;
                    byte[] bArr15 = {-58, 2, M650CUSPCan.CAN_ORIGINAL_INSTALL_STATE_CMD, 1};
                    bArr15[3] = (byte) i12;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr15);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    Golf7CanService.this.SendCmdLstToCanbus(new byte[]{-58, 2, -71, 1});
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    Golf7CanService.this.SendCmdLstToCanbus(new byte[]{-58, 2, -71, 0});
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    int i13 = Golf7CanService.this.mCarAirState.bRightSeatHotLevel + 1;
                    i = i13 <= 3 ? i13 : 0;
                    byte[] bArr16 = {-58, 2, -82, 1};
                    bArr16[3] = (byte) i;
                    Golf7CanService.this.SendCmdLstToCanbus(bArr16);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            v.getId();
            return false;
        }
    }

    void sendVWAirKey(int key) {
        Log.i(TAG, "sendVWAirKey == " + key);
        if (Build.VERSION.SDK_INT >= 25) {
            sendVWAirKeyData(key);
            return;
        }
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.VW_KEY_DATA, key);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendVWAirKeyData(int key) {
        byte[] bArr = new byte[7];
        bArr[0] = 51;
        bArr[1] = 5;
        bArr[2] = (byte) (key & 255);
        bArr[3] = (byte) (mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        if (this.mCarYear == 2 && (this.mLogoType == 113 || this.mLogoType == 114)) {
            bArr[5] = 2;
        } else {
            bArr[5] = 0;
        }
        bArr[6] = -86;
        mVWAirkeyState = !mVWAirkeyState;
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[8];
            bArr2[0] = 48;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 1, 7);
            mApp.getEvtService().sendCanbusData(bArr2);
            mApp.getEvtService().sendCanbusData(bArr2);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public static stGolf7TimerInfo GetstGolf7TimerInfo() {
        return m_Golf7TimerInfo;
    }

    public static stGolf7DrivingDataInfo GetstGolf7DrivingDataInfo() {
        return m_stDrivingDataInfo;
    }

    public static stServiceInfo GetstServiceInfo() {
        return m_stServiceInfo;
    }

    public static stGolf7CarBodyStatusInfo GetstGolf7CarBodyStatusInfo() {
        return m_stCarBodyStatusInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void SendHiworldAck(byte byData) {
        sendVWCanData(new byte[]{-1, byData});
    }

    public void sendVWCanData(byte[] bydata) {
        int length = bydata.length + 4;
        byte[] bArr = new byte[length];
        bArr[0] = (byte) HEAD_CHAR0;
        bArr[1] = (byte) HEAD_CHAR1;
        bArr[2] = (byte) (bydata.length - 1);
        byte b = bArr[2];
        for (int i = 0; i < bydata.length; i++) {
            bArr[i + 3] = bydata[i];
            b = (byte) (b + bydata[i]);
        }
        bArr[length - 1] = (byte) ((b & 255) - 1);
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 25) {
                byte[] bArr2 = new byte[length + 2];
                bArr2[0] = 13;
                bArr2[1] = 8;
                for (int i2 = 0; i2 < length; i2++) {
                    bArr2[i2 + 2] = bArr[i2];
                }
                mApp.getEvtService().sendCanbusData(bArr2);
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendVWModeState(int mode, String strModeInfor) {
        int length;
        if (this.mLogoType == 19 || this.mLogoType == 131 || this.mLogoType == 132 || this.mLogoType == 128 || this.mLogoType == 129 || ((this.mLogoType == 114 || this.mLogoType == 113) && this.mAirSupplierID == 9)) {
            byte[] bArr = new byte[14];
            bArr[0] = -46;
            bArr[1] = (byte) mode;
            char[] charArray = null;
            if (strModeInfor == null || strModeInfor.length() <= 0) {
                length = 0;
            } else {
                charArray = strModeInfor.toCharArray();
                length = charArray.length;
                if (length > 12) {
                    length = 12;
                }
            }
            for (int i = 0; i < 12; i++) {
                if (length > i) {
                    bArr[i + 2] = (byte) charArray[i];
                } else {
                    bArr[i + 2] = 32;
                }
            }
            sendVWCanData(bArr);
        }
    }

    public void SendModeInfoWc(int iMode) {
        if (iMode == 6) {
            sendVWModeState(10, "Phone");
        } else if (iMode == 7) {
            sendVWModeState(10, "A2DP");
        } else {
            if (iMode != 40) {
                return;
            }
            sendVWModeState(12, "AUX");
        }
    }

    public static CarAirStruct getmCarAirStruct() {
        return mCarAirStruct;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0107  */
    /* JADX WARN: Code duplicated, block: B:37:0x011a A[Catch: RemoteException -> 0x01c1, TryCatch #0 {RemoteException -> 0x01c1, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000c, B:10:0x0021, B:12:0x005d, B:14:0x0090, B:16:0x009c, B:17:0x009e, B:20:0x00ac, B:22:0x00b2, B:23:0x00b6, B:28:0x00da, B:31:0x0108, B:33:0x010e, B:35:0x0114, B:36:0x0118, B:41:0x013c, B:44:0x016a, B:46:0x0170, B:48:0x0176, B:52:0x019f, B:49:0x017e, B:51:0x0184, B:37:0x011a, B:39:0x0120, B:24:0x00b8, B:26:0x00be, B:13:0x0077), top: B:57:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0120 A[Catch: RemoteException -> 0x01c1, TryCatch #0 {RemoteException -> 0x01c1, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000c, B:10:0x0021, B:12:0x005d, B:14:0x0090, B:16:0x009c, B:17:0x009e, B:20:0x00ac, B:22:0x00b2, B:23:0x00b6, B:28:0x00da, B:31:0x0108, B:33:0x010e, B:35:0x0114, B:36:0x0118, B:41:0x013c, B:44:0x016a, B:46:0x0170, B:48:0x0176, B:52:0x019f, B:49:0x017e, B:51:0x0184, B:37:0x011a, B:39:0x0120, B:24:0x00b8, B:26:0x00be, B:13:0x0077), top: B:57:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x013a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0169  */
    /* JADX WARN: Code duplicated, block: B:46:0x0170 A[Catch: RemoteException -> 0x01c1, TryCatch #0 {RemoteException -> 0x01c1, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000c, B:10:0x0021, B:12:0x005d, B:14:0x0090, B:16:0x009c, B:17:0x009e, B:20:0x00ac, B:22:0x00b2, B:23:0x00b6, B:28:0x00da, B:31:0x0108, B:33:0x010e, B:35:0x0114, B:36:0x0118, B:41:0x013c, B:44:0x016a, B:46:0x0170, B:48:0x0176, B:52:0x019f, B:49:0x017e, B:51:0x0184, B:37:0x011a, B:39:0x0120, B:24:0x00b8, B:26:0x00be, B:13:0x0077), top: B:57:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x017e A[Catch: RemoteException -> 0x01c1, TryCatch #0 {RemoteException -> 0x01c1, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000c, B:10:0x0021, B:12:0x005d, B:14:0x0090, B:16:0x009c, B:17:0x009e, B:20:0x00ac, B:22:0x00b2, B:23:0x00b6, B:28:0x00da, B:31:0x0108, B:33:0x010e, B:35:0x0114, B:36:0x0118, B:41:0x013c, B:44:0x016a, B:46:0x0170, B:48:0x0176, B:52:0x019f, B:49:0x017e, B:51:0x0184, B:37:0x011a, B:39:0x0120, B:24:0x00b8, B:26:0x00be, B:13:0x0077), top: B:57:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0184 A[Catch: RemoteException -> 0x01c1, TryCatch #0 {RemoteException -> 0x01c1, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000c, B:10:0x0021, B:12:0x005d, B:14:0x0090, B:16:0x009c, B:17:0x009e, B:20:0x00ac, B:22:0x00b2, B:23:0x00b6, B:28:0x00da, B:31:0x0108, B:33:0x010e, B:35:0x0114, B:36:0x0118, B:41:0x013c, B:44:0x016a, B:46:0x0170, B:48:0x0176, B:52:0x019f, B:49:0x017e, B:51:0x0184, B:37:0x011a, B:39:0x0120, B:24:0x00b8, B:26:0x00be, B:13:0x0077), top: B:57:0x0000 }] */
    public void SendMediaInforToCan() {
        int i;
        int length;
        String validModeAblumAllInfor;
        int i2;
        int length2;
        String validModeArtistAllInfor;
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            int validMode = mApp.getEvtService().getValidMode();
            if (validMode == 11 || validMode == 10 || validMode == 7) {
                mApp.getEvtService().getValidCurTrack();
                mApp.getEvtService().getValidTotTrack();
                getSecFromPosition(mApp.getEvtService().getValidCurTime());
                getMinFromPosition(mApp.getEvtService().getValidCurTime());
                if (validMode == 7) {
                    SendCmdLstToCanbus(new byte[]{-64, 8, 11, -1, 0, 0, 0, 0, 0, 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{-64, 8, 8, -1, 0, 0, 0, 0, 0, 0});
                }
                String validModeTitleAllInfor = mApp.getEvtService().getValidModeTitleAllInfor();
                if (validMode == 7) {
                    validModeTitleAllInfor = this.btSong;
                }
                int length3 = validModeTitleAllInfor.length();
                String str = EnvironmentCompat.MEDIA_UNKNOWN;
                int length4 = 14;
                if (length3 > 0 && validModeTitleAllInfor.length() <= 14) {
                    length = validModeTitleAllInfor.length();
                } else {
                    if (validModeTitleAllInfor.length() > 14) {
                        validModeTitleAllInfor = validModeTitleAllInfor.substring(0, 12) + "..";
                        length = validModeTitleAllInfor.length();
                    } else {
                        validModeTitleAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                        i = 14;
                    }
                    byte[] bArr = new byte[i + 3];
                    bArr[0] = 112;
                    bArr[1] = (byte) ((validModeTitleAllInfor.length() * 2) + 1);
                    bArr[2] = 1;
                    ArrayCopyUtil.arraycopy(ChartoASCII(validModeTitleAllInfor), 0, bArr, 3, validModeTitleAllInfor.length() * 2);
                    SendCmdLstToCanbus(bArr);
                    validModeAblumAllInfor = mApp.getEvtService().getValidModeAblumAllInfor();
                    if (validMode == 7) {
                        validModeAblumAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                    }
                    if (validModeAblumAllInfor.length() <= 0 && validModeAblumAllInfor.length() <= 14) {
                        length2 = validModeAblumAllInfor.length();
                    } else {
                        if (validModeAblumAllInfor.length() > 14) {
                            validModeAblumAllInfor = validModeAblumAllInfor.substring(0, 12) + "..";
                            length2 = validModeAblumAllInfor.length();
                        } else {
                            validModeAblumAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                            i2 = 14;
                        }
                        byte[] bArr2 = new byte[i2 + 3];
                        bArr2[0] = 113;
                        bArr2[1] = (byte) ((validModeAblumAllInfor.length() * 2) + 1);
                        bArr2[2] = 1;
                        ArrayCopyUtil.arraycopy(ChartoASCII(validModeAblumAllInfor), 0, bArr2, 3, validModeAblumAllInfor.length() * 2);
                        SendCmdLstToCanbus(bArr2);
                        validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                        if (validMode == 7) {
                            validModeArtistAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                        }
                        if (validModeArtistAllInfor.length() <= 0 && validModeArtistAllInfor.length() <= 14) {
                            length4 = validModeArtistAllInfor.length() * 2;
                            str = validModeArtistAllInfor;
                        } else if (validModeArtistAllInfor.length() > 14) {
                            str = validModeArtistAllInfor.substring(0, 12) + "..";
                            length4 = str.length() * 2;
                        }
                        byte[] bArr3 = new byte[length4 + 3];
                        bArr3[0] = 114;
                        bArr3[1] = (byte) ((str.length() * 2) + 1);
                        bArr3[2] = 1;
                        ArrayCopyUtil.arraycopy(ChartoASCII(str), 0, bArr3, 3, str.length() * 2);
                        SendCmdLstToCanbus(bArr3);
                    }
                    i2 = length2 * 2;
                    byte[] bArr4 = new byte[i2 + 3];
                    bArr4[0] = 113;
                    bArr4[1] = (byte) ((validModeAblumAllInfor.length() * 2) + 1);
                    bArr4[2] = 1;
                    ArrayCopyUtil.arraycopy(ChartoASCII(validModeAblumAllInfor), 0, bArr4, 3, validModeAblumAllInfor.length() * 2);
                    SendCmdLstToCanbus(bArr4);
                    validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                    if (validMode == 7) {
                        validModeArtistAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                    }
                    if (validModeArtistAllInfor.length() <= 0) {
                        if (validModeArtistAllInfor.length() > 14) {
                            str = validModeArtistAllInfor.substring(0, 12) + "..";
                            length4 = str.length() * 2;
                        }
                    } else if (validModeArtistAllInfor.length() > 14) {
                        str = validModeArtistAllInfor.substring(0, 12) + "..";
                        length4 = str.length() * 2;
                    }
                    byte[] bArr5 = new byte[length4 + 3];
                    bArr5[0] = 114;
                    bArr5[1] = (byte) ((str.length() * 2) + 1);
                    bArr5[2] = 1;
                    ArrayCopyUtil.arraycopy(ChartoASCII(str), 0, bArr5, 3, str.length() * 2);
                    SendCmdLstToCanbus(bArr5);
                }
                i = length * 2;
                byte[] bArr6 = new byte[i + 3];
                bArr6[0] = 112;
                bArr6[1] = (byte) ((validModeTitleAllInfor.length() * 2) + 1);
                bArr6[2] = 1;
                ArrayCopyUtil.arraycopy(ChartoASCII(validModeTitleAllInfor), 0, bArr6, 3, validModeTitleAllInfor.length() * 2);
                SendCmdLstToCanbus(bArr6);
                validModeAblumAllInfor = mApp.getEvtService().getValidModeAblumAllInfor();
                if (validMode == 7) {
                    validModeAblumAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                if (validModeAblumAllInfor.length() <= 0) {
                    if (validModeAblumAllInfor.length() > 14) {
                        validModeAblumAllInfor = validModeAblumAllInfor.substring(0, 12) + "..";
                        length2 = validModeAblumAllInfor.length();
                        i2 = length2 * 2;
                    } else {
                        validModeAblumAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                        i2 = 14;
                    }
                } else if (validModeAblumAllInfor.length() > 14) {
                    validModeAblumAllInfor = validModeAblumAllInfor.substring(0, 12) + "..";
                    length2 = validModeAblumAllInfor.length();
                    i2 = length2 * 2;
                } else {
                    validModeAblumAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                    i2 = 14;
                }
                byte[] bArr7 = new byte[i2 + 3];
                bArr7[0] = 113;
                bArr7[1] = (byte) ((validModeAblumAllInfor.length() * 2) + 1);
                bArr7[2] = 1;
                ArrayCopyUtil.arraycopy(ChartoASCII(validModeAblumAllInfor), 0, bArr7, 3, validModeAblumAllInfor.length() * 2);
                SendCmdLstToCanbus(bArr7);
                validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                if (validMode == 7) {
                    validModeArtistAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                if (validModeArtistAllInfor.length() <= 0) {
                    if (validModeArtistAllInfor.length() > 14) {
                        str = validModeArtistAllInfor.substring(0, 12) + "..";
                        length4 = str.length() * 2;
                    }
                } else if (validModeArtistAllInfor.length() > 14) {
                    str = validModeArtistAllInfor.substring(0, 12) + "..";
                    length4 = str.length() * 2;
                }
                byte[] bArr8 = new byte[length4 + 3];
                bArr8[0] = 114;
                bArr8[1] = (byte) ((str.length() * 2) + 1);
                bArr8[2] = 1;
                ArrayCopyUtil.arraycopy(ChartoASCII(str), 0, bArr8, 3, str.length() * 2);
                SendCmdLstToCanbus(bArr8);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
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

    public static byte[] ChartoASCII(String s) {
        char[] charArray = s.toCharArray();
        byte[] bArr = new byte[s.length() * 2];
        for (int i = 0; i < charArray.length; i++) {
            int i2 = i * 2;
            bArr[i2] = (byte) ((charArray[i] >> '\b') & 255);
            bArr[i2 + 1] = (byte) (charArray[i] & 255);
        }
        return bArr;
    }

    public void OnStartActivity() {
        if (this.mCarType == 113 || this.mCarType == 114) {
            EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.GOLF7_CONSOLE_CLASS_NAME);
        } else if ((this.mCarType == 141 || this.mCarType == 142) && this.mAirSupplierID == 14) {
            EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.TuRui_CONSOLE_CLASS_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:64:0x016e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0213  */
    public void refreshVWAirInfor(byte[] bydata) {
        boolean z;
        String string;
        String string2;
        boolean z2;
        boolean z3;
        boolean z4;
        if (bydata == null || bydata.length < 5) {
            return;
        }
        int i = bydata[2] & 15;
        if (this.mAirSupplierID == 6 && this.mLogoType == 113 && this.mCarYear == 1) {
            if (i >= 0 && i <= 6) {
                this.mCarAirState.byFunStrength = i;
                this.mCarAirState.byMaxFunStrengthStall = 6;
            }
        } else if (this.mLogoType == 128) {
            if (i >= 0 && i <= 4) {
                this.mCarAirState.byFunStrength = i;
                this.mCarAirState.byMaxFunStrengthStall = 4;
            }
        } else if (i >= 0 && i <= 7) {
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
        if (bGolf7Enable || this.mAirSupplierID == 6) {
            if (!z || i2 < 16 || i2 == 255) {
                string = "";
            } else if (i2 == 16) {
                string = this.mContext.getString(R.string.lbl_lo);
            } else if (i2 >= 80) {
                string = this.mContext.getString(R.string.lbl_hi);
            } else {
                int i3 = i2 * 5;
                string = Integer.toString(i3 / 10) + "." + Integer.toString(i3 % 10) + "°C";
            }
        } else if (!z || i2 == 0 || i2 == 255) {
            string = "";
        } else if (i2 <= 35) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (i2 >= 53) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i4 = i2 * 5;
            string = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
        }
        this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        int i5 = bydata[1] & 255;
        if (bGolf7Enable || this.mAirSupplierID == 6) {
            if (!z || i5 < 16 || i5 == 255) {
                string2 = "";
            } else if (i5 == 16) {
                string2 = this.mContext.getString(R.string.lbl_lo);
            } else if (i5 >= 80) {
                string2 = this.mContext.getString(R.string.lbl_hi);
            } else {
                int i6 = i5 * 5;
                string2 = Integer.toString(i6 / 10) + "." + Integer.toString(i6 % 10) + "°C";
            }
        } else if (!z || i5 == 0 || i5 == 255) {
            string2 = "";
        } else if (i5 <= 35) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i5 >= 53) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i7 = i5 * 5;
            string2 = Integer.toString(i7 / 10) + "." + Integer.toString(i7 % 10) + "°C";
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
        if (this.mAirSupplierID == 6) {
            if ((bydata[4] & 4) > 0) {
                this.mCarAirState.bDualOn = z2;
                z3 = true;
            } else {
                z3 = true;
                this.mCarAirState.bDualOn = true;
                z2 = false;
            }
        } else {
            z3 = true;
            if ((bydata[4] & 4) > 0) {
                this.mCarAirState.bDualOn = true;
                z2 = false;
            } else {
                z2 = false;
                this.mCarAirState.bDualOn = false;
            }
        }
        if ((bydata[4] & 255 & 8) > 0) {
            this.mCarAirState.bOutCircleOn = z3;
        } else {
            this.mCarAirState.bOutCircleOn = z2;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bAcMax = z3;
        } else {
            this.mCarAirState.bAcMax = z2;
        }
        if ((bydata[4] & 128) > 0) {
            this.mCarAirState.bMaxFrontOn = z3;
        } else {
            this.mCarAirState.bMaxFrontOn = z2;
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bRearOn = z3;
        } else {
            this.mCarAirState.bRearOn = z2;
        }
        if (this.mAirSupplierID == 6 || this.mAirSupplierID == 4) {
            int i8 = bydata[5] & 3;
            if (i8 == 1) {
                this.mCarAirState.bOutCircleOn = true;
                z4 = false;
            } else if (i8 == 2) {
                z4 = false;
                this.mCarAirState.bOutCircleOn = false;
            } else {
                z4 = false;
                if (i8 == 3) {
                    this.mCarAirState.bOutCircleOn = false;
                } else {
                    this.mCarAirState.bOutCircleOn = false;
                }
            }
        } else {
            z4 = false;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bAcMax = z4;
            this.mCarAirState.bDualOn = z4;
            this.mCarAirState.bAcOn = z4;
            this.mCarAirState.bSmallAutoOn = z4;
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        if (mApp != null) {
            mApp.getApplicationContext().sendBroadcastAsUser(intent, UserHandle.ALL);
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

    public static void notifyToRefreshConsole() {
        EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
    }
}
