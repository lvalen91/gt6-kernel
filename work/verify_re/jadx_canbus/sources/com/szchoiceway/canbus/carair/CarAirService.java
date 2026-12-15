package com.szchoiceway.canbus.carair;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;

/* JADX INFO: loaded from: classes.dex */
public class CarAirService extends BaseCan {
    public static final String CAN_CAR_DATA_INFO_EVT = "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT";
    private static final int EVENT_SEND_KEEPDOWN = 508;
    public static final String F150_CAR_SET = "F150_CAR_SET_INFO";
    public static final String F150_CAR_SET_INFO = "EventUtils.F150_CAR_SET_INFO";
    private static final int REQUEST_CYT_VERSION = 4352;
    private static final String TAG = "CarAirService";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4353;
    private static final int WHAT_CAN_TIP_SHOW_EVT = 4354;
    private static final int WHAT_CONNECT_SRV = 4103;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SHOW_WND = 4099;
    public byte SLS_AM1;
    public byte SLS_AM2;
    public byte SLS_BT;
    public byte SLS_CD;
    public byte SLS_FM1;
    public byte SLS_FM2;
    public byte SLS_FM3;
    public byte SLS_MOVIE;
    public byte SLS_MUSIC;
    public byte SLS_OTHER;
    private boolean bFunFootOld;
    private boolean bFunHeadOld;
    private boolean bFunLevelOld;
    private AtslClickEvent mAtslClckEvt;
    private BuickClickEvent mBuickEvt;
    private boolean mF150AmpOn;
    private int mF150CarYear;
    private int mICadillacCarType;
    private int mLastOldMode;
    private AirSrvModule mModule;
    protected Toast mTip;
    private VWClickEvent mVWClickEvt;
    private Handler mhandler;
    private int miValidMode;
    private RelativeLayout mlytHighLanderRearAir;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean bGolf7Enable = false;
    private static boolean mVWAirkeyState = true;

    public CarAirService(Context context) {
        super(context);
        this.mAtslClckEvt = new AtslClickEvent();
        this.mBuickEvt = new BuickClickEvent();
        this.mVWClickEvt = new VWClickEvent();
        this.mModule = new AirSrvModule();
        this.mlytHighLanderRearAir = null;
        this.mICadillacCarType = 0;
        this.mF150AmpOn = false;
        this.mF150CarYear = 0;
        this.mTip = null;
        this.mLastOldMode = 0;
        this.miValidMode = 0;
        this.SLS_AM1 = (byte) 0;
        this.SLS_AM2 = (byte) 1;
        this.SLS_FM1 = (byte) 2;
        this.SLS_FM2 = (byte) 3;
        this.SLS_FM3 = (byte) 4;
        this.SLS_CD = (byte) 5;
        this.SLS_MUSIC = (byte) 6;
        this.SLS_MOVIE = (byte) 7;
        this.SLS_BT = (byte) 8;
        this.SLS_OTHER = (byte) 9;
        this.mhandler = new Handler() { // from class: com.szchoiceway.canbus.carair.CarAirService.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    if (messageObtainMessage.arg2 == 1) {
                        CarAirService.this.sendBuickCarKey(msg.arg1, (byte) 2);
                    } else {
                        CarAirService.this.sendBuickAirkey(msg.arg1, (byte) 2);
                    }
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                }
                if (i == 4096) {
                    byte[] bArr = (byte[]) msg.obj;
                    CarAirService.this.printOutAirData(bArr);
                    if (CarAirService.this.mCarType == 15 || CarAirService.this.mCarType == 16 || CarAirService.this.mCarType == 17 || CarAirService.this.mCarType == 18 || CarAirService.this.mCarType == 1470 || CarAirService.this.mCarType == 1460 || CarAirService.this.mCarType == 318 || CarAirService.this.mCarType == 176 || CarAirService.this.mCarType == 177) {
                        CarAirService.this.refreshBuickAirInfor(bArr);
                    } else if (CarAirService.this.mCarType == 19 || CarAirService.this.mCarType == 113 || CarAirService.this.mCarType == 114 || CarAirService.this.mCarType == 111 || CarAirService.this.mCarType == 112) {
                        CarAirService.this.refreshVWAirInfor(bArr);
                    } else if ((CarAirService.this.mCarType != 4 || CarAirService.this.mLogoType != 25) && CarAirService.this.mCarType != 161) {
                        CarAirService.this.refreshCarAirInfor(bArr);
                    } else {
                        CarAirService.this.refreshVWAirInfor(bArr);
                    }
                    CarAirService.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4103) {
                    if (BaseCan.mApp.getEvtService() == null) {
                        CarAirService.this.mhandler.removeMessages(4103);
                        CarAirService.this.mhandler.sendEmptyMessageDelayed(4103, 1000L);
                    }
                    int recordInteger = CarAirService.this.mProvider.getRecordInteger("Sys_CarInfor_ID", 0);
                    if (CarAirService.this.mLogoType == 200 && recordInteger == 1) {
                        CarAirService.this.sendCarType(62);
                    }
                    try {
                        if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                            return;
                        }
                        CarAirService.this.mLastOldMode = BaseCan.mApp.getEvtService().getValidMode();
                        Log.i(CarAirService.TAG, "mLastOldMode = " + CarAirService.this.mLastOldMode);
                        return;
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                if (i == 4098) {
                    CarAirService.this.sendAirKey(0);
                    return;
                }
                if (i == 4099) {
                    CarAirService.this.showCarAirWnd();
                    return;
                }
                switch (i) {
                    case 4352:
                        if (CarAirService.this.mCarType == 161) {
                            CarAirService.this.sendVWAirKey(7);
                            CarAirService.this.mhandler.removeMessages(4352);
                            CarAirService.this.mhandler.sendEmptyMessageDelayed(4352, 3000L);
                        }
                        break;
                    case CarAirService.WHAT_CAN_CAR_CONSOLE_EVT /* 4353 */:
                        Log.i(CarAirService.TAG, "WHAT_CAN_CAR_CONSOLE_EVT mCarType = " + CarAirService.this.mCarType);
                        if (CarAirService.this.mCarType == 5 || CarAirService.this.mCarType == 6 || CarAirService.this.mCarType == 90 || CarAirService.this.mCarType == 91 || CarAirService.this.mCarType == 184 || CarAirService.this.mCarType == 185) {
                            EventUtils.startActivityIfNotRuning(CarAirService.this.mContext, "com.szchoiceway.canbus", EventUtils.SEAT_MODE_CLASS_NAME);
                        } else if (CarAirService.this.mCarType == 202) {
                            EventUtils.startActivityIfNotRuning(CarAirService.this.mContext, "com.szchoiceway.canbus", EventUtils.SEAT_MODE_CLASS_NAME);
                        } else if (CarAirService.this.mCarType == 111 || CarAirService.this.mCarType == 112) {
                            EventUtils.startActivityIfNotRuning(CarAirService.this.mContext, "com.szchoiceway.canbus", EventUtils.TUGUAN_CONSOLE_CLASS_NAME);
                        } else if (CarAirService.this.mCarType == 7 || CarAirService.this.mCarType == 8 || CarAirService.this.mCarType == 15 || CarAirService.this.mCarType == 16 || CarAirService.this.mCarType == 17 || CarAirService.this.mCarType == 18) {
                            if (CarAirService.this.mCustomerType != 4 || (CarAirService.this.mCarType != 15 && CarAirService.this.mCarType != 16 && CarAirService.this.mCarType != 17 && CarAirService.this.mCarType != 18)) {
                                if (CarAirService.this.mCarType != 16 || (CarAirService.this.mICadillacCarType != 3 && CarAirService.this.mICadillacCarType != 4 && CarAirService.this.mICadillacCarType != 5)) {
                                    EventUtils.startActivityIfNotRuning(CarAirService.this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                                }
                            }
                        } else if ((CarAirService.this.mCarType == 162 || CarAirService.this.mCarType == 250 || CarAirService.this.mCarType == 161) && CarAirService.this.mF150AmpOn) {
                            EventUtils.startActivityIfNotRuning(CarAirService.this.mContext, "com.szchoiceway.canbus", "com.szchoiceway.carair.F150AmpActivity");
                        } else {
                            EventUtils.startActivityIfNotRuning(CarAirService.this.mContext, "com.szchoiceway.canbus", "com.szchoiceway.carair.TPMSActivity");
                        }
                        break;
                    case CarAirService.WHAT_CAN_TIP_SHOW_EVT /* 4354 */:
                        try {
                            if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                CarAirService.this.miValidMode = BaseCan.mApp.getEvtService().getValidMode();
                                Log.i(CarAirService.TAG, "****iValidMode**** == " + CarAirService.this.miValidMode + ", mLastOldMode = " + CarAirService.this.mLastOldMode);
                                if (CarAirService.this.mLastOldMode == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue() && CarAirService.this.mLastOldMode != CarAirService.this.miValidMode) {
                                    CarAirService.this.showTipString(R.string.lbl_switch_cue_aux);
                                }
                                CarAirService carAirService = CarAirService.this;
                                carAirService.mLastOldMode = carAirService.miValidMode;
                                break;
                            }
                        } catch (RemoteException e2) {
                            e2.printStackTrace();
                            return;
                        }
                        break;
                }
            }
        };
        this.bFunHeadOld = false;
        this.bFunLevelOld = false;
        this.bFunFootOld = false;
        this.mICadillacCarType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_CADILLAC_CAR_TYPE_KEY, this.mICadillacCarType);
        this.mF150AmpOn = this.mProvider.getRecordBoolean("Sys_f150_amp", false);
        this.mF150CarYear = this.mProvider.getRecordInteger(SysProviderOpt.SYS_F150_YEAR_KEY, this.mF150CarYear);
        Log.i(TAG, "onCreate: " + this.mLogoType + " | " + this.mICadillacCarType);
        initCarAirWnd();
        registerReceiver();
        this.mhandler.sendEmptyMessageDelayed(4103, 1000L);
        if (this.mCarType == 161) {
            this.mhandler.sendEmptyMessageDelayed(4352, 1000L);
        }
        Log.i(TAG, "***CarAirService****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.unregisterReceiver();
        }
        this.mhandler.removeCallbacksAndMessages(null);
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void setAccSleepStatus(int iStatus) {
        Log.i(TAG, "setAccSleepStatus = " + iStatus);
        if (iStatus == 1) {
            this.bFirstPowerOn = true;
            bFirstRecAir = true;
            this.mhandler.removeMessages(4103);
            this.mhandler.sendEmptyMessageDelayed(4103, 3000L);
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
            this.mhandler.sendEmptyMessage(4096);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
        int i;
        Log.i(TAG, "v.getId()=" + v.getId());
        switch (v.getId()) {
            case R.id.btnAC /* -1609955064 */:
                sendAirKey(23);
                break;
            case R.id.btnACMax /* -1609955063 */:
                sendAirKey(24);
                break;
            case R.id.btnAuto /* -1609955031 */:
                sendAirKey(21);
                break;
            case R.id.btnCarInnerLoop /* -1609954992 */:
                sendAirKey(25);
                break;
            case R.id.btnDownMid /* -1609954847 */:
                sendAirKey(33);
                break;
            case R.id.btnDownUp /* -1609954846 */:
                if (this.mAirSupplierID == 0 && (((i = this.mF150CarYear) == 1 || i == 2) && this.mCarType == 162)) {
                    sendAirKey(35);
                } else {
                    sendAirKey(6);
                }
                break;
            case R.id.btnDual /* -1609954843 */:
                sendAirKey(16);
                break;
            case R.id.btnExitRearAir /* -1609954830 */:
            case R.id.btnRearAir /* -1609954537 */:
                RelativeLayout relativeLayout = this.mlytHighLanderRearAir;
                if (relativeLayout != null) {
                    if (relativeLayout.getVisibility() == 8) {
                        WgtSetShowHide(R.id.btnRearAir, false);
                        WgtSetShowHide(R.id.layFrontFanShow, false);
                        WgtSetShowHide(R.id.tvFrontSeatControl, false);
                        this.mlytHighLanderRearAir.setVisibility(0);
                    } else {
                        WgtSetShowHide(R.id.btnRearAir, true);
                        WgtSetShowHide(R.id.layFrontFanShow, true);
                        WgtSetShowHide(R.id.tvFrontSeatControl, true);
                        this.mlytHighLanderRearAir.setVisibility(8);
                    }
                }
                break;
            case R.id.btnFWndDefrost /* -1609954827 */:
                sendAirKey(18);
                break;
            case R.id.btnFWndMaxDefrost /* -1609954823 */:
                sendAirKey(19);
                break;
            case R.id.btnFanAdd /* -1609954818 */:
                Log.i(TAG, "btnFanAdd");
                sendAirKey(10);
                setRotateAnimStart(R.id.btnFanAdd);
                break;
            case R.id.btnFanDown /* -1609954817 */:
                sendAirKey(8);
                break;
            case R.id.btnFanMid /* -1609954815 */:
                sendAirKey(7);
                break;
            case R.id.btnFanSub /* -1609954813 */:
                Log.i(TAG, "btnFanSub");
                sendAirKey(9);
                setRotateAnimStart(R.id.btnFanSub);
                break;
            case R.id.btnLeftAirAdd /* -1609954741 */:
                sendAirKey(3);
                break;
            case R.id.btnLeftAirSub /* -1609954740 */:
                sendAirKey(2);
                break;
            case R.id.btnLeftSeatCold /* -1609954731 */:
                sendAirKey(12);
                break;
            case R.id.btnLeftSeatHot /* -1609954730 */:
                sendAirKey(11);
                break;
            case R.id.btnPower /* -1609954624 */:
                sendAirKey(1);
                break;
            case R.id.btnRWnd /* -1609954545 */:
                sendAirKey(20);
                break;
            case R.id.btnRearFanAdd /* -1609954531 */:
                sendAirKey(27);
                setRotateAnimStart(R.id.btnRearFanAdd);
                break;
            case R.id.btnRearFanSub /* -1609954528 */:
                sendAirKey(28);
                setRotateAnimStart(R.id.btnRearFanSub);
                break;
            case R.id.btnRearLeftAirAdd /* -1609954526 */:
                sendAirKey(30);
                break;
            case R.id.btnRearLeftAirSub /* -1609954525 */:
                sendAirKey(31);
                break;
            case R.id.btnRearLock /* -1609954522 */:
                sendAirKey(42);
                break;
            case R.id.btnRearPower /* -1609954518 */:
                sendAirKey(29);
                break;
            case R.id.btnRightAirAdd /* -1609954486 */:
                if (this.mLogoType == 200) {
                    sendAirKey(3);
                } else {
                    sendAirKey(5);
                }
                break;
            case R.id.btnRightAirSub /* -1609954485 */:
                if (this.mLogoType == 200) {
                    sendAirKey(2);
                } else {
                    sendAirKey(4);
                }
                break;
            case R.id.btnRightSeatCold /* -1609954470 */:
                sendAirKey(14);
                break;
            case R.id.btnRightSeatHot /* -1609954469 */:
                sendAirKey(13);
                break;
            case R.id.btnWheelHot /* -1609954376 */:
                sendAirKey(34);
                break;
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        switch (v.getId()) {
            case R.id.btnFanAdd /* -1609954818 */:
                Log.i(TAG, "btnFanAdd");
                sendAirKey(10);
                break;
            case R.id.btnFanSub /* -1609954813 */:
                Log.i(TAG, "btnFanSub");
                sendAirKey(9);
                break;
            case R.id.btnLeftAirAdd /* -1609954741 */:
                sendAirKey(3);
                break;
            case R.id.btnLeftAirSub /* -1609954740 */:
                sendAirKey(2);
                break;
            case R.id.btnRightAirAdd /* -1609954486 */:
                sendAirKey(5);
                break;
            case R.id.btnRightAirSub /* -1609954485 */:
                sendAirKey(4);
                break;
        }
        return false;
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
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (this.mCarType == 91 || this.mCarType == 90) {
            this.mCarAirView = setCarAirWnd(R.layout.explorer_main_hi);
        } else if (this.mCarType == 1470 || this.mCarType == 1460 || this.mCarType == 318) {
            this.mCarAirView = setCarAirWnd(R.layout.srx_main_hi);
        } else if (this.mCarType == 3 || this.mCarType == 5 || this.mCarType == 6 || this.mLogoType == 20 || this.mCarType == 16 || this.mCarType == 3030 || this.mCarType == 3020 || this.mLogoType == 25 || this.mLogoType == 184 || this.mLogoType == 185 || this.mLogoType == 200 || this.mCarType == 177 || this.mCarType == 289) {
            if ((this.mLogoType == 7 || this.mLogoType == 8) && ((i = this.mICadillacCarType) == 3 || i == 4 || i == 5)) {
                this.mCarAirView = setCarAirWnd(R.layout.srx_main_hi);
            } else if (this.mCarType == 4 && this.mLogoType == 25) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_lo);
            } else if (this.mCarType == 3030 || this.mCarType == 3020) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_hi_mkc);
            } else if (this.mLogoType == 25) {
                if (this.mCarType == 161) {
                    if (this.mAirSupplierID == 0 && ((i3 = this.mF150CarYear) == 1 || i3 == 2 || i3 == 3)) {
                        if (i3 == 1 || i3 == 2) {
                            this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_lo_seathot);
                        } else {
                            this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_lo_lo_shoudong);
                        }
                    } else if (this.mbChangeAirUI) {
                        this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_lo_lo);
                    } else {
                        this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_lo);
                    }
                } else if (this.mAirSupplierID == 0 && ((i2 = this.mF150CarYear) == 1 || i2 == 2)) {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_lo_amp);
                } else {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_main_hi_mkc);
                }
            } else if (this.mLogoType == 200) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_explore_low);
            } else if (this.mLogoType == 5) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_edge_hi);
            } else if (this.mLogoType == 6) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_edge_lo);
            } else if (this.mbChangeAirUI && this.mCarType == 3) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_hi_mkc);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_explore_hi);
            }
        } else if (this.mCarType == 161) {
            if (this.mAirSupplierID == 0 && ((i5 = this.mF150CarYear) == 1 || i5 == 2 || i5 == 3)) {
                if (i5 == 1 || i5 == 2) {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_lo_seathot);
                } else {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_lo_lo_shoudong);
                }
            } else if (this.mbChangeAirUI) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_lo_lo);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_lo);
            }
        } else if (this.mCarType == 162) {
            if (this.mAirSupplierID == 0 && ((i4 = this.mF150CarYear) == 1 || i4 == 2)) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_f150_lo_amp);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_hi_mkc);
            }
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_main_carair);
        }
        initInflateView();
    }

    private void initInflateView() {
        if (this.mCarAirView == null) {
            return;
        }
        if (this.mCarType == 7 || this.mCarType == 8) {
            initATSLView();
        } else if (this.mCarType == 15 || this.mCarType == 16 || this.mCarType == 17 || this.mCarType == 18 || this.mCarType == 1470 || this.mCarType == 1460 || this.mCarType == 318 || this.mCarType == 176 || this.mCarType == 177) {
            initBuickView();
        } else if (this.mCarType == 19 || this.mCarType == 113 || this.mCarType == 114 || this.mCarType == 111 || this.mCarType == 112) {
            initVWView();
        } else if ((this.mCarType == 4 && this.mLogoType == 25) || this.mCarType == 161) {
            initVWView();
        } else {
            initView();
        }
        if (this.mCustomerType != 53 || this.mProvider == null) {
            return;
        }
        View viewFindViewById = this.mCarAirView.findViewById(R.id.btnWheelHot);
        View viewFindViewById2 = this.mCarAirView.findViewById(R.id.btnLeftSeatHot);
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.btnLeftSeatCold);
        View viewFindViewById4 = this.mCarAirView.findViewById(R.id.btnRightSeatHot);
        View viewFindViewById5 = this.mCarAirView.findViewById(R.id.btnRightSeatCold);
        boolean recordBoolean = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_WHEEL_HOT_KEY, false);
        boolean recordBoolean2 = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_HOT_KEY, false);
        boolean recordBoolean3 = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_COLD_KEY, false);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(recordBoolean ? 0 : 8);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(recordBoolean2 ? 0 : 8);
        }
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(recordBoolean2 ? 0 : 8);
        }
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(recordBoolean3 ? 0 : 8);
        }
        if (viewFindViewById5 != null) {
            viewFindViewById5.setVisibility(recordBoolean3 ? 0 : 8);
        }
    }

    private void initView() {
        Log.i(TAG, "initView");
        if (this.mCarAirView == null) {
            return;
        }
        this.mlytHighLanderRearAir = (RelativeLayout) this.mCarAirView.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnWheelHot, R.id.btnDownUp, R.id.btnDownMid, R.id.btnRearLock, R.id.btnExitRearAir, R.id.btnRearAir, R.id.btnRearRearLock, R.id.btnRearPower};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 23; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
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
        if (this.mCarType == 5 || this.mCarType == 6 || this.mCarType == 91 || this.mCarType == 90 || this.mLogoType == 20 || this.mLogoType == 184 || this.mLogoType == 185 || this.mLogoType == 200 || this.mCarType == 289) {
            View viewFindViewById4 = this.mCarAirView.findViewById(R.id.btnRearAir);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(0);
            }
            TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvFrontSeatControl);
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    private void initATSLView() {
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnFWndMaxDefrost, R.id.btnAuto, R.id.btnAC, R.id.btnCarInnerLoop, R.id.btnRWnd, R.id.btnDual, R.id.btnPower, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold};
        for (int i = 0; i < 11; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mAtslClckEvt);
            }
        }
        int[] iArr2 = {R.id.btnFanSub, R.id.btnFanAdd, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub};
        for (int i2 = 0; i2 < 6; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mAtslClckEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    private void initBuickView() {
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnFWndMaxDefrost, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnFanMid, R.id.btnFanDown, R.id.btnFWndDefrost, R.id.btnCarInnerLoop, R.id.btnRWnd, R.id.btnDual, R.id.btnPower, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnCarOutsideLoop, R.id.btnDownMid, R.id.btnDownUp, R.id.btnAQS};
        for (int i = 0; i < 19; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mBuickEvt);
            }
        }
        int[] iArr2 = {R.id.btnFanSub, R.id.btnFanAdd, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub};
        for (int i2 = 0; i2 < 6; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mBuickEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    private void initVWView() {
        Log.i(TAG, "initView");
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnRearLock, R.id.btnManIcon, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub};
        for (int i = 0; i < 17; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mVWClickEvt);
            }
        }
        for (int i2 = 0; i2 < 6; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mVWClickEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
        bGolf7Enable = this.mProvider.getRecordBoolean(SysProviderOpt.CAN_GOLF7_ENABLE, bGolf7Enable);
    }

    class AtslClickEvent implements View.OnClickListener, View.OnTouchListener {
        AtslClickEvent() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                switch (v.getId()) {
                    case R.id.btnFanAdd /* -1609954818 */:
                        CarAirService.this.sendAirKey(10);
                        break;
                    case R.id.btnFanSub /* -1609954813 */:
                        CarAirService.this.sendAirKey(9);
                        break;
                    case R.id.btnLeftAirAdd /* -1609954741 */:
                        CarAirService.this.sendAirKey(3);
                        break;
                    case R.id.btnLeftAirSub /* -1609954740 */:
                        CarAirService.this.sendAirKey(2);
                        break;
                    case R.id.btnRightAirAdd /* -1609954486 */:
                        if (CarAirService.this.mCarType == 17) {
                            CarAirService.this.sendAirKey(3);
                        } else {
                            CarAirService.this.sendAirKey(5);
                        }
                        break;
                    case R.id.btnRightAirSub /* -1609954485 */:
                        if (CarAirService.this.mCarType == 17) {
                            CarAirService.this.sendAirKey(2);
                        } else {
                            CarAirService.this.sendAirKey(4);
                        }
                        break;
                }
            } else if (event.getAction() == 1) {
                switch (v.getId()) {
                    case R.id.btnFanAdd /* -1609954818 */:
                    case R.id.btnFanSub /* -1609954813 */:
                    case R.id.btnLeftAirAdd /* -1609954741 */:
                    case R.id.btnLeftAirSub /* -1609954740 */:
                    case R.id.btnRightAirAdd /* -1609954486 */:
                    case R.id.btnRightAirSub /* -1609954485 */:
                        CarAirService.this.sendAirKey(0);
                        break;
                    default:
                        CarAirService.this.sendCarKey(0);
                        break;
                }
            }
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
                    CarAirService.this.sendAirKey(23);
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    CarAirService.this.sendAirKey(21);
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    CarAirService.this.sendAirKey(25);
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    CarAirService.this.sendAirKey(16);
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    CarAirService.this.sendAirKey(19);
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    CarAirService.this.sendAirKey(10);
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 50L);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    CarAirService.this.sendAirKey(9);
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 50L);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    CarAirService.this.sendAirKey(3);
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 50L);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    CarAirService.this.sendAirKey(2);
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 50L);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    CarAirService.this.sendAirKey(12);
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    CarAirService.this.sendAirKey(11);
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    CarAirService.this.sendAirKey(1);
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    CarAirService.this.sendAirKey(20);
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (CarAirService.this.mCarType == 17) {
                        CarAirService.this.sendAirKey(3);
                    } else {
                        CarAirService.this.sendAirKey(5);
                    }
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 50L);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (CarAirService.this.mCarType == 17) {
                        CarAirService.this.sendAirKey(2);
                    } else {
                        CarAirService.this.sendAirKey(4);
                    }
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 50L);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    CarAirService.this.sendAirKey(14);
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    CarAirService.this.sendAirKey(13);
                    CarAirService.this.mhandler.sendEmptyMessageDelayed(4098, 300L);
                    break;
            }
        }
    }

    class BuickClickEvent implements View.OnClickListener, View.OnTouchListener {
        BuickClickEvent() {
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0026  */
        /* JADX WARN: Code duplicated, block: B:17:0x0031 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:18:0x0033  */
        /* JADX WARN: Code duplicated, block: B:19:0x0039  */
        /* JADX WARN: Code duplicated, block: B:21:0x005a  */
        /* JADX WARN: Code duplicated, block: B:23:0x0060  */
        /* JADX WARN: Code duplicated, block: B:25:0x006b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:26:0x006d  */
        /* JADX WARN: Code duplicated, block: B:27:0x0073  */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            int i;
            int i2;
            int i3 = 2;
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    i = 10;
                    i3 = i;
                    i2 = 2;
                    if (event.getAction() == 0) {
                        CarAirService.this.mhandler.removeMessages(508);
                        if (i3 > 0) {
                            if (i2 == 1) {
                                CarAirService.this.sendBuickCarKey(i3, (byte) 1);
                            } else {
                                CarAirService.this.sendBuickAirkey(i3, (byte) 1);
                            }
                            Message messageObtainMessage = CarAirService.this.mhandler.obtainMessage();
                            messageObtainMessage.what = 508;
                            messageObtainMessage.arg1 = i3;
                            messageObtainMessage.arg2 = i2;
                            CarAirService.this.mhandler.sendMessageDelayed(messageObtainMessage, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CarAirService.this.mhandler.removeMessages(508);
                        if (i3 > 0) {
                            if (i2 == 1) {
                                CarAirService.this.sendBuickCarKey(i3, (byte) 0);
                            } else {
                                CarAirService.this.sendBuickAirkey(i3, (byte) 0);
                            }
                        }
                    }
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    i = 9;
                    i3 = i;
                    i2 = 2;
                    if (event.getAction() == 0) {
                        CarAirService.this.mhandler.removeMessages(508);
                        if (i3 > 0) {
                            if (i2 == 1) {
                                CarAirService.this.sendBuickCarKey(i3, (byte) 1);
                            } else {
                                CarAirService.this.sendBuickAirkey(i3, (byte) 1);
                            }
                            Message messageObtainMessage2 = CarAirService.this.mhandler.obtainMessage();
                            messageObtainMessage2.what = 508;
                            messageObtainMessage2.arg1 = i3;
                            messageObtainMessage2.arg2 = i2;
                            CarAirService.this.mhandler.sendMessageDelayed(messageObtainMessage2, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CarAirService.this.mhandler.removeMessages(508);
                        if (i3 > 0) {
                            if (i2 == 1) {
                                CarAirService.this.sendBuickCarKey(i3, (byte) 0);
                            } else {
                                CarAirService.this.sendBuickAirkey(i3, (byte) 0);
                            }
                        }
                    }
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    i = 3;
                    i3 = i;
                    i2 = 2;
                    if (event.getAction() == 0) {
                        CarAirService.this.mhandler.removeMessages(508);
                        if (i3 > 0) {
                            if (i2 == 1) {
                                CarAirService.this.sendBuickCarKey(i3, (byte) 1);
                            } else {
                                CarAirService.this.sendBuickAirkey(i3, (byte) 1);
                            }
                            Message messageObtainMessage3 = CarAirService.this.mhandler.obtainMessage();
                            messageObtainMessage3.what = 508;
                            messageObtainMessage3.arg1 = i3;
                            messageObtainMessage3.arg2 = i2;
                            CarAirService.this.mhandler.sendMessageDelayed(messageObtainMessage3, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CarAirService.this.mhandler.removeMessages(508);
                        if (i3 > 0) {
                            if (i2 == 1) {
                                CarAirService.this.sendBuickCarKey(i3, (byte) 0);
                            } else {
                                CarAirService.this.sendBuickAirkey(i3, (byte) 0);
                            }
                        }
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    i2 = 2;
                    if (event.getAction() == 0) {
                        CarAirService.this.mhandler.removeMessages(508);
                        if (i3 > 0) {
                            if (i2 == 1) {
                                CarAirService.this.sendBuickCarKey(i3, (byte) 1);
                            } else {
                                CarAirService.this.sendBuickAirkey(i3, (byte) 1);
                            }
                            Message messageObtainMessage4 = CarAirService.this.mhandler.obtainMessage();
                            messageObtainMessage4.what = 508;
                            messageObtainMessage4.arg1 = i3;
                            messageObtainMessage4.arg2 = i2;
                            CarAirService.this.mhandler.sendMessageDelayed(messageObtainMessage4, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CarAirService.this.mhandler.removeMessages(508);
                        if (i3 > 0) {
                            if (i2 == 1) {
                                CarAirService.this.sendBuickCarKey(i3, (byte) 0);
                            } else {
                                CarAirService.this.sendBuickAirkey(i3, (byte) 0);
                            }
                        }
                    }
                    break;
                case R.id.btnPower /* -1609954624 */:
                    i2 = 1;
                    i3 = 1;
                    if (event.getAction() == 0) {
                        CarAirService.this.mhandler.removeMessages(508);
                        if (i3 > 0) {
                            if (i2 == 1) {
                                CarAirService.this.sendBuickCarKey(i3, (byte) 1);
                            } else {
                                CarAirService.this.sendBuickAirkey(i3, (byte) 1);
                            }
                            Message messageObtainMessage5 = CarAirService.this.mhandler.obtainMessage();
                            messageObtainMessage5.what = 508;
                            messageObtainMessage5.arg1 = i3;
                            messageObtainMessage5.arg2 = i2;
                            CarAirService.this.mhandler.sendMessageDelayed(messageObtainMessage5, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CarAirService.this.mhandler.removeMessages(508);
                        if (i3 > 0) {
                            if (i2 == 1) {
                                CarAirService.this.sendBuickCarKey(i3, (byte) 0);
                            } else {
                                CarAirService.this.sendBuickAirkey(i3, (byte) 0);
                            }
                        }
                    }
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    i = 5;
                    i3 = i;
                    i2 = 2;
                    if (event.getAction() == 0) {
                        CarAirService.this.mhandler.removeMessages(508);
                        if (i3 > 0) {
                            if (i2 == 1) {
                                CarAirService.this.sendBuickCarKey(i3, (byte) 1);
                            } else {
                                CarAirService.this.sendBuickAirkey(i3, (byte) 1);
                            }
                            Message messageObtainMessage6 = CarAirService.this.mhandler.obtainMessage();
                            messageObtainMessage6.what = 508;
                            messageObtainMessage6.arg1 = i3;
                            messageObtainMessage6.arg2 = i2;
                            CarAirService.this.mhandler.sendMessageDelayed(messageObtainMessage6, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CarAirService.this.mhandler.removeMessages(508);
                        if (i3 > 0) {
                            if (i2 == 1) {
                                CarAirService.this.sendBuickCarKey(i3, (byte) 0);
                            } else {
                                CarAirService.this.sendBuickAirkey(i3, (byte) 0);
                            }
                        }
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    i = 4;
                    i3 = i;
                    i2 = 2;
                    if (event.getAction() == 0) {
                        CarAirService.this.mhandler.removeMessages(508);
                        if (i3 > 0) {
                            if (i2 == 1) {
                                CarAirService.this.sendBuickCarKey(i3, (byte) 1);
                            } else {
                                CarAirService.this.sendBuickAirkey(i3, (byte) 1);
                            }
                            Message messageObtainMessage7 = CarAirService.this.mhandler.obtainMessage();
                            messageObtainMessage7.what = 508;
                            messageObtainMessage7.arg1 = i3;
                            messageObtainMessage7.arg2 = i2;
                            CarAirService.this.mhandler.sendMessageDelayed(messageObtainMessage7, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        CarAirService.this.mhandler.removeMessages(508);
                        if (i3 > 0) {
                            if (i2 == 1) {
                                CarAirService.this.sendBuickCarKey(i3, (byte) 0);
                            } else {
                                CarAirService.this.sendBuickAirkey(i3, (byte) 0);
                            }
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
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    CarAirService.this.sendBuickAirkey(23, (byte) 1);
                    CarAirService.this.sendBuickAirkey(23, (byte) 0);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    CarAirService.this.sendBuickAirkey(24, (byte) 1);
                    CarAirService.this.sendBuickAirkey(24, (byte) 0);
                    break;
                case R.id.btnAQS /* -1609955061 */:
                    if (CarAirService.this.mCarAirState.bAQSInCircle) {
                        CarAirService.this.sendBuickAirkey(25, (byte) 1);
                        CarAirService.this.sendBuickAirkey(25, (byte) 0);
                    }
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    CarAirService.this.sendBuickAirkey(21, (byte) 1);
                    CarAirService.this.sendBuickAirkey(21, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    if (CarAirService.this.mCarType == 1470 || CarAirService.this.mCarType == 1460 || CarAirService.this.mCarType == 318) {
                        CarAirService.this.sendBuickAirkey(34, (byte) 1);
                        CarAirService.this.sendBuickAirkey(34, (byte) 0);
                    } else {
                        CarAirService.this.sendBuickAirkey(25, (byte) 1);
                        CarAirService.this.sendBuickAirkey(25, (byte) 0);
                    }
                    break;
                case R.id.btnCarOutsideLoop /* -1609954991 */:
                    CarAirService.this.sendBuickAirkey(35, (byte) 1);
                    CarAirService.this.sendBuickAirkey(35, (byte) 0);
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    CarAirService.this.sendBuickAirkey(80, (byte) 1);
                    CarAirService.this.sendBuickAirkey(80, (byte) 0);
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    CarAirService.this.sendBuickAirkey(32, (byte) 1);
                    CarAirService.this.sendBuickAirkey(32, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    CarAirService.this.sendBuickAirkey(16, (byte) 1);
                    CarAirService.this.sendBuickAirkey(16, (byte) 0);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    CarAirService.this.sendBuickAirkey(18, (byte) 1);
                    CarAirService.this.sendBuickAirkey(18, (byte) 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    CarAirService.this.sendBuickAirkey(19, (byte) 1);
                    CarAirService.this.sendBuickAirkey(19, (byte) 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    CarAirService.this.sendBuickAirkey(10, (byte) 1);
                    CarAirService.this.sendBuickAirkey(10, (byte) 0);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    CarAirService.this.sendBuickAirkey(8, (byte) 1);
                    CarAirService.this.sendBuickAirkey(8, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    CarAirService.this.sendBuickAirkey(7, (byte) 1);
                    CarAirService.this.sendBuickAirkey(7, (byte) 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    CarAirService.this.sendBuickAirkey(9, (byte) 1);
                    CarAirService.this.sendBuickAirkey(9, (byte) 0);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    CarAirService.this.sendBuickAirkey(3, (byte) 1);
                    CarAirService.this.sendBuickAirkey(3, (byte) 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    CarAirService.this.sendBuickAirkey(2, (byte) 1);
                    CarAirService.this.sendBuickAirkey(2, (byte) 0);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    CarAirService.this.sendBuickAirkey(12, (byte) 1);
                    CarAirService.this.sendBuickAirkey(12, (byte) 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    CarAirService.this.sendBuickAirkey(11, (byte) 1);
                    CarAirService.this.sendBuickAirkey(11, (byte) 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    CarAirService.this.sendBuickAirkey(1, (byte) 1);
                    CarAirService.this.sendBuickAirkey(1, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    CarAirService.this.sendBuickAirkey(20, (byte) 1);
                    CarAirService.this.sendBuickAirkey(20, (byte) 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    CarAirService.this.sendBuickAirkey(5, (byte) 1);
                    CarAirService.this.sendBuickAirkey(5, (byte) 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    CarAirService.this.sendBuickAirkey(4, (byte) 1);
                    CarAirService.this.sendBuickAirkey(4, (byte) 0);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    CarAirService.this.sendBuickAirkey(14, (byte) 1);
                    CarAirService.this.sendBuickAirkey(14, (byte) 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    CarAirService.this.sendBuickAirkey(13, (byte) 1);
                    CarAirService.this.sendBuickAirkey(13, (byte) 0);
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
                if (CarAirService.this.mBtnDelLongClick != null) {
                    CarAirService.this.mBtnDelLongClick.exitThread();
                    CarAirService.this.mBtnDelLongClick = null;
                }
                CarAirService.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                CarAirService.this.mBtnDelLongClick.setView(v, this, this);
                CarAirService.this.mBtnDelLongClick.start();
                CarAirService.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (CarAirService.this.mBtnDelLongClick != null) {
                return CarAirService.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(CarAirService.TAG, "VWClickEvent v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    CarAirService.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    CarAirService.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    CarAirService.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    CarAirService.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    CarAirService.this.sendVWAirKey(8);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    CarAirService.this.sendVWAirKey(3);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    CarAirService.this.sendVWAirKey(38);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    CarAirService.this.sendVWAirKey(20);
                    CarAirService.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    CarAirService.this.sendVWAirKey(31);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    CarAirService.this.sendVWAirKey(29);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    CarAirService.this.sendVWAirKey(21);
                    CarAirService.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    CarAirService.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    CarAirService.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    CarAirService.this.sendVWAirKey(45);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    CarAirService.this.sendVWAirKey(13);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    CarAirService.this.sendVWAirKey(17);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    CarAirService.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    CarAirService.this.sendVWAirKey(4);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    CarAirService.this.sendVWAirKey(37);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    CarAirService.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    CarAirService.this.sendVWAirKey(12);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    CarAirService.this.sendVWAirKey(46);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    CarAirService.this.sendVWAirKey(14);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    CarAirService.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    CarAirService.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    CarAirService.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    CarAirService.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    CarAirService.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    CarAirService.this.sendVWAirKey(12);
                    break;
            }
            return false;
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_CAR_AIR_INFO);
        intentFilter.addAction(EventUtils.MCU_CAR_CANBUS_AIR_INFO);
        intentFilter.addAction(EventUtils.MCU_CAR_AIR_CLICK);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.HIDE_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(EventUtils.CAN_TPMS_DATA_EVT);
        intentFilter.addAction("com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT");
        intentFilter.addAction("EventUtils.F150_CAR_SET_INFO");
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        this.mContext.registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModule);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:133:0x0233  */
    /* JADX WARN: Code duplicated, block: B:154:0x02c5  */
    public void refreshCarAirInfor(byte[] bydata) {
        boolean z;
        String strLoadTempText;
        String strLoadTempText2;
        int i;
        int i2;
        if (bydata == null) {
            return;
        }
        if (bydata != null) {
            if (bydata.length >= 7) {
                if ((bydata[1] & 128) > 0) {
                    this.mCarAirState.bAirOn = true;
                    z = true;
                } else {
                    this.mCarAirState.bAirOn = false;
                    z = false;
                }
                if (((byte) (bydata[0] & 3)) == 1) {
                    this.mCarAirState.bOutCircleOn = true;
                } else {
                    this.mCarAirState.bOutCircleOn = false;
                }
                if ((bydata[0] & 4) > 0) {
                    this.mCarAirState.bWheelHeat = true;
                } else {
                    this.mCarAirState.bWheelHeat = false;
                }
                if (z && (bydata[0] & 8) > 0) {
                    this.mCarAirState.bFunDirectHead = true;
                } else {
                    this.mCarAirState.bFunDirectHead = false;
                }
                if (z && (bydata[0] & 16) > 0) {
                    this.mCarAirState.bMaxFrontOn = true;
                } else {
                    this.mCarAirState.bMaxFrontOn = false;
                }
                if (z) {
                    byte b = bydata[0];
                }
                boolean z2 = (bydata[0] & 64) <= 0;
                boolean z3 = (bydata[0] & 128) <= 0;
                if ((bydata[1] & 64) > 0) {
                    this.mCarAirState.bRearAirOn = false;
                } else {
                    this.mCarAirState.bRearAirOn = true;
                }
                if ((bydata[1] & 32) > 0) {
                    this.mCarAirState.bRearOn = true;
                } else {
                    this.mCarAirState.bRearOn = false;
                }
                if (z && (bydata[1] & 16) > 0) {
                    this.mCarAirState.bAcMax = true;
                } else {
                    this.mCarAirState.bAcMax = false;
                }
                if (z && (bydata[1] & 8) > 0) {
                    this.mCarAirState.bDualOn = true;
                } else {
                    this.mCarAirState.bDualOn = false;
                }
                if (z && (bydata[1] & 4) > 0) {
                    this.mCarAirState.bRearLock = true;
                } else {
                    this.mCarAirState.bRearLock = false;
                }
                if (z && (bydata[1] & 2) > 0) {
                    this.mCarAirState.bAcOn = true;
                } else {
                    this.mCarAirState.bAcOn = false;
                }
                if (z && (bydata[1] & 1) > 0) {
                    this.mCarAirState.bSmallAutoOn = true;
                } else {
                    this.mCarAirState.bSmallAutoOn = false;
                }
                if (!z) {
                    bydata[2] = 0;
                }
                this.mCarAirState.bFunStrengthAuto = false;
                if (this.mCarType == 7 || this.mCarType == 8) {
                    byte b2 = (byte) (bydata[2] & 15);
                    if (b2 == 15) {
                        this.mCarAirState.byFunStrength = 0;
                        this.mCarAirState.bFunStrengthAuto = true;
                    } else {
                        this.mCarAirState.byFunStrength = b2 & 255;
                    }
                    if (b2 == 0) {
                        this.mCarAirState.bAirOn = false;
                    } else {
                        this.mCarAirState.bAirOn = true;
                    }
                } else {
                    this.mCarAirState.byFunStrength = ((byte) (bydata[2] & 7)) & 255;
                    if ((bydata[2] & 8) > 0) {
                        this.mCarAirState.bFunStrengthAuto = true;
                    }
                }
                byte b3 = (byte) ((bydata[2] >> 4) & 15);
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = false;
                this.mCarAirState.bFanDirection = false;
                switch (b3) {
                    case 1:
                        this.mCarAirState.bFunDirectFoot = true;
                        break;
                    case 2:
                        this.mCarAirState.bFunDirectLevel = true;
                        break;
                    case 3:
                        this.mCarAirState.bFunDirectLevel = true;
                        this.mCarAirState.bFunDirectFoot = true;
                        break;
                    case 4:
                        if (this.mAirSupplierID != 0 || (((i = this.mF150CarYear) != 1 && i != 2) || this.mCarType != 162)) {
                            this.mCarAirState.bFunDirectHead = true;
                        }
                        break;
                    case 5:
                        this.mCarAirState.bFunDirectHead = true;
                        this.mCarAirState.bFunDirectFoot = true;
                        break;
                    case 6:
                        if (this.mAirSupplierID != 0 || (((i2 = this.mF150CarYear) != 1 && i2 != 2) || this.mCarType != 162)) {
                            this.mCarAirState.bFunDirectHead = true;
                            this.mCarAirState.bFunDirectLevel = true;
                        }
                        break;
                    case 7:
                        this.mCarAirState.bFunDirectHead = true;
                        this.mCarAirState.bFunDirectLevel = true;
                        this.mCarAirState.bFunDirectFoot = true;
                        break;
                    case 8:
                        this.mCarAirState.bFanDirection = true;
                        break;
                }
                if (!z) {
                    bydata[3] = 0;
                }
                int i3 = bydata[3] & 255;
                if (i3 != 0) {
                    switch (i3) {
                        case EventUtils.CARTYPE_LEXUS_LX5700 /* 253 */:
                            strLoadTempText = this.mContext.getString(R.string.lbl_auto);
                            break;
                        case EventUtils.CARTYPE_TITAN /* 254 */:
                            strLoadTempText = this.mContext.getString(R.string.lbl_lo);
                            break;
                        case 255:
                            strLoadTempText = this.mContext.getString(R.string.lbl_hi);
                            break;
                        default:
                            if (i3 >= 1 && i3 <= 240) {
                                int i4 = i3 * 5;
                                if (this.mbTmpUnitC) {
                                    strLoadTempText = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
                                } else {
                                    strLoadTempText = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "℉";
                                }
                            } else {
                                strLoadTempText = "";
                            }
                            break;
                    }
                } else {
                    strLoadTempText = "";
                }
                if (!isFordCarType()) {
                    strLoadTempText = EventUtils.LoadTempText(this.mContext, strLoadTempText, this.mbTmpUnitC);
                }
                this.mCarAirState.m_byLeftTemp = strLoadTempText;
                if (!z) {
                    bydata[4] = 0;
                }
                int i5 = bydata[4] & 255;
                if (i5 != 0) {
                    switch (i5) {
                        case EventUtils.CARTYPE_LEXUS_LX5700 /* 253 */:
                            strLoadTempText2 = this.mContext.getString(R.string.lbl_auto);
                            break;
                        case EventUtils.CARTYPE_TITAN /* 254 */:
                            strLoadTempText2 = this.mContext.getString(R.string.lbl_lo);
                            break;
                        case 255:
                            strLoadTempText2 = this.mContext.getString(R.string.lbl_hi);
                            break;
                        default:
                            if (i5 >= 1 && i5 <= 240) {
                                int i6 = i5 * 5;
                                if (!this.mbTmpUnitC) {
                                    strLoadTempText2 = Integer.toString(i6 / 10) + "." + Integer.toString(i6 % 10) + "℉";
                                } else {
                                    strLoadTempText2 = Integer.toString(i6 / 10) + "." + Integer.toString(i6 % 10) + "°C";
                                }
                            } else {
                                strLoadTempText2 = "";
                            }
                            break;
                    }
                } else {
                    strLoadTempText2 = "";
                }
                if (!isFordCarType()) {
                    strLoadTempText2 = EventUtils.LoadTempText(this.mContext, strLoadTempText2, this.mbTmpUnitC);
                }
                if (this.mLogoType != 200) {
                    strLoadTempText = strLoadTempText2;
                }
                this.mCarAirState.m_byRighTemp = strLoadTempText;
                int i7 = bydata[5] & 15;
                if (i7 >= 0 && i7 < 4) {
                    if (z2) {
                        this.mCarAirState.bLeftSeatHotLevel = i7;
                        this.mCarAirState.byLeftColdLevel = 0;
                    } else {
                        this.mCarAirState.bLeftSeatHotLevel = 0;
                        this.mCarAirState.byLeftColdLevel = i7;
                    }
                }
                int i8 = (bydata[5] >> 4) & 15;
                if (i8 >= 0 && i8 < 4) {
                    if (z3) {
                        this.mCarAirState.bRightSeatHotLevel = i8;
                        this.mCarAirState.byRightColdLevel = 0;
                    } else {
                        this.mCarAirState.bRightSeatHotLevel = 0;
                        this.mCarAirState.byRightColdLevel = i8;
                    }
                }
            }
            if (bydata.length >= 8) {
                this.mCarAirState.byRearFunStrength = 15 & bydata[7];
                String[] strArr = {"", "-4", "-3", "-2", "-1", AtmosphereMainActivity.FRAGMENT_COLOR_PAGE, "+1", "+2", "+3", "+4"};
                int i9 = (bydata[7] & 240) >> 4;
                if (i9 >= 0 && i9 < 10) {
                    this.mCarAirState.m_byRearLeftTemp = strArr[i9];
                }
            }
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bHuaFenOn = false;
            this.mCarAirState.bAcMax = false;
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        if (mApp != null) {
            mApp.getApplicationContext().sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:128:0x0264  */
    /* JADX WARN: Code duplicated, block: B:130:0x026b  */
    /* JADX WARN: Code duplicated, block: B:180:0x033c  */
    public void refreshBuickAirInfor(byte[] bydata) {
        boolean z;
        boolean z2;
        String string;
        char c;
        int i;
        int i2;
        if (bydata == null || bydata.length == 0) {
            return;
        }
        if (bydata != null && bydata.length >= 7) {
            if ((bydata[0] & 128) > 0) {
                this.mCarAirState.bAirOn = true;
                z = true;
            } else {
                this.mCarAirState.bAirOn = false;
                z = false;
            }
            if (z && (bydata[0] & 64) > 0) {
                this.mCarAirState.bAcOn = true;
            } else {
                this.mCarAirState.bAcOn = false;
            }
            if ((bydata[0] & 16) > 0) {
                this.mCarAirState.bRearOn = true;
            } else {
                this.mCarAirState.bRearOn = false;
            }
            if (z && (bydata[6] & 2) > 0) {
                this.mCarAirState.bSmallAutoOn = true;
            } else {
                this.mCarAirState.bSmallAutoOn = false;
            }
            if ((bydata[0] & 32) > 0) {
                this.mCarAirState.bOutCircleOn = true;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
            if ((bydata[0] & 8) > 0) {
                this.mCarAirState.bAQSInCircle = true;
                this.mCarAirState.bOutCircleOn = false;
            } else {
                this.mCarAirState.bAQSInCircle = false;
            }
            byte b = (byte) (bydata[0] & 7);
            if ((bydata[1] & 16) > 0) {
                b = (byte) (b | 8);
            }
            if (!z) {
                b = 0;
            }
            this.mCarAirState.bFunStrengthAuto = false;
            if ((bydata[6] & 1) > 0) {
                this.mCarAirState.bFunStrengthAuto = true;
            } else if (b == 0) {
                this.mCarAirState.byFunStrength = 0;
            } else {
                this.mCarAirState.byFunStrength = b & 255;
            }
            if (z && (bydata[1] & 32) > 0) {
                this.mCarAirState.bDualOn = true;
            } else {
                this.mCarAirState.bDualOn = false;
            }
            byte b2 = (byte) (bydata[1] & 15);
            if (b2 != 2) {
                this.mCarAirState.bMaxFrontOn = false;
            }
            this.mCarAirState.bFanDirection = false;
            switch (b2) {
                case 0:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = false;
                    z2 = false;
                    break;
                case 1:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = false;
                    this.mCarAirState.bFanDirection = true;
                    z2 = true;
                    break;
                case 2:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = false;
                    this.mCarAirState.bMaxFrontOn = true;
                    z2 = false;
                    break;
                case 3:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = true;
                    z2 = false;
                    break;
                case 4:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = true;
                    z2 = false;
                    break;
                case 5:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = false;
                    z2 = false;
                    break;
                case 6:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = false;
                    z2 = false;
                    break;
                case 7:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = false;
                    z2 = false;
                    break;
                case 8:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = true;
                    z2 = false;
                    break;
                case 9:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = true;
                    z2 = false;
                    break;
                default:
                    z2 = false;
                    break;
            }
            if (this.mCarType == 1470 || this.mCarType == 1460 || this.mCarType == 318) {
                if (z && z2 && (bydata[6] & 1) > 0) {
                    this.mCarAirState.bSmallAutoOn = true;
                } else {
                    this.mCarAirState.bSmallAutoOn = false;
                }
            } else if ((this.mLogoType == 7 || this.mLogoType == 8) && ((i2 = this.mICadillacCarType) == 3 || i2 == 4 || i2 == 5)) {
                if (z && z2 && (bydata[6] & 1) > 0) {
                    this.mCarAirState.bSmallAutoOn = true;
                } else {
                    this.mCarAirState.bSmallAutoOn = false;
                }
            }
            if (!z) {
                bydata[2] = -1;
            }
            int i3 = bydata[2] & 255;
            String string2 = "15.5°C";
            if (this.mCarType == 17 || this.mCarType == 18) {
                if (this.mCustomerType == 4) {
                    if (i3 == 0) {
                        string = this.mContext.getString(R.string.lbl_lo);
                    } else if (i3 != 255) {
                        switch (i3) {
                            case 29:
                                string = "16°C";
                                break;
                            case 30:
                                string = this.mContext.getString(R.string.lbl_hi);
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
                            default:
                                if (i3 >= 1 && i3 <= 28) {
                                    int i4 = (i3 * 5) + EventUtils.CARTYPE_LKSS_ES240;
                                    string = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
                                } else {
                                    string = "";
                                }
                                break;
                        }
                    } else {
                        string = "";
                    }
                } else if (i3 == 0) {
                    string = this.mContext.getString(R.string.lbl_lo);
                } else if (i3 != 30) {
                    switch (i3) {
                        case 4:
                            string = "17°C";
                            break;
                        case 5:
                            string = "18°C";
                            break;
                        case 6:
                            string = "19°C";
                            break;
                        case 7:
                            string = "20°C";
                            break;
                        case 8:
                            string = "21°C";
                            break;
                        case 9:
                            string = "22°C";
                            break;
                        case 10:
                            string = "23°C";
                            break;
                        case 11:
                            string = "24°C";
                            break;
                        case 12:
                            string = "25°C";
                            break;
                        case 13:
                            string = "26°C";
                            break;
                        case 14:
                            string = "27°C";
                            break;
                        case 15:
                            string = "28°C";
                            break;
                        case 16:
                            string = "29°C";
                            break;
                        case 17:
                            string = "30°C";
                            break;
                        case 18:
                            string = "31°C";
                            break;
                        default:
                            string = "";
                            break;
                    }
                } else {
                    string = this.mContext.getString(R.string.lbl_hi);
                }
            } else if (i3 == 0) {
                string = this.mContext.getString(R.string.lbl_lo);
            } else if (i3 != 255) {
                switch (i3) {
                    case 29:
                        string = "16.0°C";
                        break;
                    case 30:
                        string = this.mContext.getString(R.string.lbl_hi);
                        break;
                    case 31:
                        string = "16.5°C";
                        break;
                    case 32:
                        string = "15.0°C";
                        break;
                    case 33:
                        string = "15.5°C";
                        break;
                    case 34:
                        string = "31.0°C";
                        break;
                    case 35:
                        string = "31.5°C";
                        break;
                    default:
                        if (i3 >= 1 && i3 <= 28) {
                            int i5 = (i3 * 5) + EventUtils.CARTYPE_LKSS_ES240;
                            string = Integer.toString(i5 / 10) + "." + Integer.toString(i5 % 10) + "°C";
                        } else {
                            string = "";
                        }
                        break;
                }
            } else {
                string = "";
            }
            String strLoadTempText = EventUtils.LoadTempText(this.mContext, string, this.mbTmpUnitC);
            this.mCarAirState.m_byLeftTemp = strLoadTempText;
            if ((this.mCarType == 17 || this.mCarType == 18) && this.mCustomerType != 4) {
                this.mCarAirState.m_byRighTemp = strLoadTempText;
            }
            if (z) {
                c = 3;
            } else {
                c = 3;
                bydata[3] = -1;
            }
            int i6 = bydata[c] & 255;
            if (i6 == 0) {
                string2 = this.mContext.getString(R.string.lbl_lo);
            } else if (i6 != 255) {
                switch (i6) {
                    case 29:
                        string2 = "16.0°C";
                        break;
                    case 30:
                        string2 = this.mContext.getString(R.string.lbl_hi);
                        break;
                    case 31:
                        string2 = "16.5°C";
                        break;
                    case 32:
                        string2 = "15.0°C";
                        break;
                    case 33:
                        break;
                    case 34:
                        string2 = "31.0°C";
                        break;
                    case 35:
                        string2 = "31.5°C";
                        break;
                    default:
                        if (i6 >= 1 && i6 <= 28) {
                            int i7 = (i6 * 5) + EventUtils.CARTYPE_LKSS_ES240;
                            string2 = Integer.toString(i7 / 10) + "." + Integer.toString(i7 % 10) + "°C";
                        } else {
                            string2 = "";
                        }
                        break;
                }
            } else {
                string2 = "";
            }
            String strLoadTempText2 = EventUtils.LoadTempText(this.mContext, string2, this.mbTmpUnitC);
            if (this.mCarType != 17 && this.mCarType != 18) {
                this.mCarAirState.m_byRighTemp = strLoadTempText2;
                i = 4;
            } else {
                i = 4;
                if (this.mCustomerType == 4) {
                    this.mCarAirState.m_byRighTemp = strLoadTempText2;
                }
            }
            this.mCarAirState.bLeftSeatHotLevel = (bydata[i] & 255) >> i;
            this.mCarAirState.bRightSeatHotLevel = bydata[i] & 15;
            this.mCarAirState.byLeftColdLevel = (255 & bydata[7]) >> i;
            this.mCarAirState.byRightColdLevel = bydata[7] & 15;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bAcMax = false;
            this.mCarAirState.bDualOn = false;
            this.mCarAirState.bAcOn = false;
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:54:0x0185  */
    /* JADX WARN: Code duplicated, block: B:76:0x021f  */
    public void refreshVWAirInfor(byte[] bydata) {
        boolean z;
        String string;
        String string2;
        boolean z2;
        boolean z3;
        int i;
        Log.i(TAG, "refreshVWAirInfor == " + EventUtils.bytesToHexString(bydata));
        if (bydata == null || bydata.length < 5) {
            return;
        }
        int i2 = bydata[2] & 15;
        if (i2 >= 0 && i2 <= 7) {
            this.mCarAirState.byFunStrength = i2;
        }
        if (this.mLogoType == 128 || (this.mCarType == 161 && this.mF150CarYear == 3)) {
            this.mCarAirState.byMaxFunStrengthStall = 4;
        }
        Log.i(TAG, "mCarAirState.byFunStrength = " + this.mCarAirState.byFunStrength);
        if (i2 > 0) {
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
        int i3 = bydata[0] & 255;
        if (bGolf7Enable) {
            if (!z || i3 < 16 || i3 == 255) {
                string = "";
            } else if (i3 == 16) {
                string = this.mContext.getString(R.string.lbl_lo);
            } else if (i3 >= 80) {
                string = this.mContext.getString(R.string.lbl_hi);
            } else {
                int i4 = i3 * 5;
                string = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
            }
        } else if (!z || i3 == 0 || i3 == 255) {
            string = "";
        } else if (i3 <= 35) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (i3 >= 65) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i5 = i3 * 5;
            string = Integer.toString(i5 / 10) + "." + Integer.toString(i5 % 10) + "°C";
        }
        this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(this.mContext, string, this.mbTmpUnitC);
        int i6 = bydata[1] & 255;
        if (bGolf7Enable) {
            if (!z || i6 < 16 || i6 == 255) {
                string2 = "";
            } else if (i6 == 16) {
                string2 = this.mContext.getString(R.string.lbl_lo);
            } else if (i6 >= 80) {
                string2 = this.mContext.getString(R.string.lbl_hi);
            } else {
                int i7 = i6 * 5;
                string2 = Integer.toString(i7 / 10) + "." + Integer.toString(i7 % 10) + "°C";
            }
        } else if (!z || i6 == 0 || i6 == 255) {
            string2 = "";
        } else if (i6 <= 35) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i6 >= 65) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i8 = i6 * 5;
            string2 = Integer.toString(i8 / 10) + "." + Integer.toString(i8 % 10) + "°C";
        }
        this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(this.mContext, string2, this.mbTmpUnitC);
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
        if (this.mCarType == 161) {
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
        if ((bydata[4] & 8) > 0) {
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
        if ((this.mCarType == 4 && this.mLogoType == 25) || this.mCarType == 161) {
            i = 3;
            int i9 = bydata[5] & 3;
            if (i9 == 1) {
                this.mCarAirState.bOutCircleOn = true;
            } else if (i9 != 2 && i9 == 3) {
                this.mCarAirState.bOutCircleOn = false;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        } else {
            i = 3;
        }
        int i10 = this.mF150CarYear;
        if ((i10 == 1 || i10 == 2 || i10 == i) && this.mCarType == 161) {
            this.mCarAirState.bDualHide = true;
            if (this.mF150CarYear == i) {
                this.mCarAirState.bSmallAutoHide = true;
            }
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bAcMax = false;
            this.mCarAirState.bDualOn = false;
            this.mCarAirState.bAcOn = false;
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnRefreshCanAirInfo() {
        boolean z;
        Log.i(TAG, "OnRefreshCanAirInfo" + this.mCarAirState.m_byLeftTemp);
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnCarOutsideLoop, !this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAQS, this.mCarAirState.bAQSInCircle);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvFanAuto);
        if (textView != null) {
            if (this.mCarAirState.bFanDirection || this.mCarAirState.bSmallAutoOn) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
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
        if (this.mCarAirState.bFanAuto) {
            setAirFanLevel(0);
        }
        int i = this.mCarAirState.bLeftSeatHotLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.bLeftSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i != 0) {
            if ((i == 1 || i == 2 || i == 3 || i == 4) && textView2 != null) {
                textView2.setText("" + i);
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 != 0) {
            if ((i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) && textView3 != null) {
                textView3.setText("" + i2);
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        int i3 = this.mCarAirState.byLeftColdLevel;
        setAirBtnColor(R.id.btnLeftSeatCold, this.mCarAirState.byLeftColdLevel > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i3 != 0) {
            if ((i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) && textView4 != null) {
                textView4.setText("" + i3);
            }
        } else if (textView4 != null) {
            textView4.setText("");
        }
        int i4 = this.mCarAirState.byRightColdLevel;
        setAirBtnColor(R.id.btnRightSeatCold, this.mCarAirState.byRightColdLevel > 0);
        TextView textView5 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i4 != 0) {
            if ((i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4) && textView5 != null) {
                textView5.setText("" + i4);
            }
        } else if (textView5 != null) {
            textView5.setText("");
        }
        setAirBtnColor(R.id.btnRearRearLock, this.mCarAirState.bRearRearLock);
        String str3 = this.mCarAirState.m_byRearLeftTemp;
        TextView textView6 = (TextView) this.mCarAirView.findViewById(R.id.tvRearLeftTemp);
        if (textView6 != null) {
            textView6.setText(str3);
        }
        ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton2 != null) {
            imageButton2.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        setRearAirFanLevel(this.mCarAirState.byRearFunStrength);
    }

    private void setAirFanLevel(int level) {
        if (this.mCarAirView == null) {
            return;
        }
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        Log.i(TAG, "setAirFanLevel: ");
        if (horizonSeekBar == null) {
            return;
        }
        if ((this.mCarType == 162 || this.mCarType == 250 || this.mLogoType == 200 || this.mLogoType == 91 || this.mLogoType == 90 || this.mLogoType == 185 || this.mLogoType == 184 || this.mCarType == 289) && horizonSeekBar != null) {
            horizonSeekBar.setMax(7);
        }
        if ((this.mLogoType == 128 || (this.mCarType == 161 && this.mF150CarYear == 3)) && horizonSeekBar != null) {
            horizonSeekBar.setMax(4);
        }
        if (level < 0) {
            level = 0;
        }
        if (level > 8) {
            level = 8;
        }
        horizonSeekBar.setProgress(level);
        if (level >= 8 || this.mCarAirState.bSmallAutoOn || this.mCarAirState.bFunStrengthAuto) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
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

    void sendAirKey(int key) {
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -115;
        bArr[3] = 1;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        sendCanbusData(bArr);
    }

    public void sendCarKey(int key) {
        Log.i(TAG, "sendCarKey:" + key);
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -113;
        bArr[3] = 1;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        sendCanbusData(bArr);
    }

    void sendBuickAirkey(int key, byte keyState) {
        int i;
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -32;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        if ((this.mLogoType == 7 || this.mLogoType == 8) && ((i = this.mICadillacCarType) == 3 || i == 4 || i == 5)) {
            sendCanbusDataOther(bArr);
        } else {
            sendCanbusData(bArr);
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
        sendCanbusData(bArr);
    }

    void sendVWAirKey(int key) {
        if (Build.VERSION.SDK_INT >= 25) {
            if (this.mLogoType == 153 || this.mLogoType == 154 || this.mCarType == 161) {
                sendF150LOVWAirKey(key);
                return;
            } else if (this.mCarType == 19 || this.mCarType == 113 || this.mCarType == 114 || this.mCarType == 112 || this.mCarType == 111) {
                sendVWNewAirKey(key);
                return;
            }
        }
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.VW_KEY_DATA, key);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    void sendF150LOVWAirKey(int key) {
        byte[] bArr = new byte[7];
        bArr[0] = 51;
        bArr[1] = 5;
        bArr[2] = (byte) (key & 255);
        boolean z = mVWAirkeyState;
        bArr[3] = (byte) (z ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 0;
        bArr[6] = -86;
        mVWAirkeyState = !z;
        sendCanbusDataOther(bArr);
        SystemClock.sleep(5L);
        sendCanbusDataOther(bArr);
        SystemClock.sleep(5L);
        sendCanbusDataOther(bArr);
    }

    public void sendVWNewAirKey(int key) {
        if (this.mAirSupplierID == 5) {
            byte[] bArr = new byte[9];
            bArr[0] = -86;
            bArr[1] = 85;
            bArr[2] = 4;
            bArr[3] = 51;
            bArr[4] = (byte) (key & 255);
            bArr[5] = (byte) (mVWAirkeyState ? 34 : 204);
            bArr[6] = 0;
            bArr[7] = 0;
            byte b = 0;
            for (int i = 3; i < 8; i++) {
                b = (byte) (b + bArr[i]);
            }
            bArr[8] = (byte) ((b & 255) - 1);
            sendCanbusDataOther(bArr);
            try {
                Thread.sleep(5L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            sendCanbusDataOther(bArr);
            try {
                Thread.sleep(5L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            sendCanbusDataOther(bArr);
            mVWAirkeyState = !mVWAirkeyState;
            Log.i("sendVWAirKey", "" + EventUtils.bytesToHexString(bArr));
            return;
        }
        byte[] bArr2 = new byte[8];
        bArr2[0] = 51;
        bArr2[1] = 5;
        bArr2[2] = (byte) (key & 255);
        boolean z = mVWAirkeyState;
        bArr2[3] = (byte) (z ? 34 : 204);
        bArr2[4] = 0;
        bArr2[5] = 0;
        bArr2[6] = 0;
        bArr2[7] = -86;
        mVWAirkeyState = !z;
        sendCanbusDataOther(bArr2);
        sendCanbusDataOther(bArr2);
        sendCanbusDataOther(bArr2);
        Log.i("sendVWAirKey", "" + EventUtils.bytesToHexString(bArr2));
    }

    public void sendCarType(int iCarType) {
        Log.i(TAG, "sendCarType:" + iCarType);
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -114;
        bArr[3] = 1;
        bArr[4] = (byte) (iCarType & 255);
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        sendCanbusData(bArr);
    }

    public void sendCanbusData(byte[] byData) {
        if (byData == null) {
            return;
        }
        Log.i(TAG, "sendCanbusData: " + EventUtils.bytesToHexString(byData));
        byte[] bArr = new byte[byData.length + 2];
        bArr[0] = 13;
        bArr[1] = 8;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 2, byData.length);
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
            mApp.setOutputData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendCanbusDataOther(byte[] byData) {
        if (byData == null) {
            return;
        }
        byte[] bArr = new byte[byData.length + 1];
        bArr[0] = 48;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 1, byData.length);
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
            mApp.setOutputData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    class AirSrvModule extends BroadcastReceiver {
        AirSrvModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            byte[] byteArrayExtra;
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_CAR_AIR_INFO)) {
                Log.i(CarAirService.TAG, "onReceive MCU_CAR_AIR_INFO");
                if (Build.VERSION.SDK_INT < 25 && (byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA)) != null) {
                    Log.i(CarAirService.TAG, "onReceive bydata:" + EventUtils.bytesToHexString(byteArrayExtra));
                    if (CarAirService.this.mIsCarAirShow) {
                        Log.i(CarAirService.TAG, "onReceive :" + EventUtils.bytesToHexString(byteArrayExtra));
                        CarAirService.this.mhandler.sendMessage(CarAirService.this.mhandler.obtainMessage(4096, byteArrayExtra));
                        return;
                    }
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra2 != null) {
                    Log.i(CarAirService.TAG, "onReceive :" + EventUtils.bytesToHexString(byteArrayExtra2));
                    CarAirService.this.mhandler.sendMessage(CarAirService.this.mhandler.obtainMessage(4096, byteArrayExtra2));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                CarAirService.this.mBaseHandler.removeMessages(4097);
                CarAirService.this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                CarAirService.this.mhandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.HIDE_CAR_AIR_EVT)) {
                CarAirService.this.mBaseHandler.removeMessages(4097);
                CarAirService.this.mBaseHandler.sendEmptyMessage(4097);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT)) {
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                CarAirService.this.mhandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                CarAirService.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                CarAirService.this.mhandler.sendEmptyMessage(4102);
                return;
            }
            if (action.equals(EventUtils.CAN_TPMS_DATA_EVT)) {
                byte[] byteArrayExtra3 = intent.getByteArrayExtra(EventUtils.CAN_TPMS_DATA);
                if (byteArrayExtra3 == null || byteArrayExtra3.length < 10) {
                    return;
                }
                BaseCan.mApp.savaTPMSData(byteArrayExtra3);
                return;
            }
            if (action.equals("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO")) {
                byte[] byteArrayExtra4 = intent.getByteArrayExtra("EventUtils.CAR_CAN_DATA");
                if (byteArrayExtra4.length >= 4) {
                    BaseCan.mApp.setLampIndex(byteArrayExtra4[3] & 255);
                    return;
                }
                return;
            }
            if (action.equals("com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT")) {
                byte[] byteArrayExtra5 = intent.getByteArrayExtra("CAN_SEAT_DATA");
                if (byteArrayExtra5 == null || byteArrayExtra5.length < 10) {
                    return;
                }
                if (byteArrayExtra5[0] == 62) {
                    if (BaseCan.mApp.savaDriverData(byteArrayExtra5)) {
                        CarAirService.this.mContext.sendBroadcastAsUser(new Intent(EventUtils.ACTION_SEAT_STATE_CHANGE), UserHandle.ALL);
                        EventUtils.startActivityIfNotRuning(context, EventUtils.SEAT_MODE_PACKAGE_NAME, EventUtils.SEAT_MODE_CLASS_NAME);
                        return;
                    }
                    return;
                }
                if (byteArrayExtra5[0] == 63 && BaseCan.mApp.savaCustomerData(byteArrayExtra5)) {
                    CarAirService.this.mContext.sendBroadcastAsUser(new Intent(EventUtils.ACTION_SEAT_STATE_CHANGE), UserHandle.ALL);
                    EventUtils.startActivityIfNotRuning(context, EventUtils.SEAT_MODE_PACKAGE_NAME, EventUtils.SEAT_MODE_CLASS_NAME);
                    return;
                }
                return;
            }
            if (action.equals("EventUtils.F150_CAR_SET_INFO")) {
                byte[] byteArrayExtra6 = intent.getByteArrayExtra("F150_CAR_SET_INFO");
                Log.i(CarAirService.TAG, "onReceive:F150_CAR_SET_INFO   " + EventUtils.bytesToHexString(byteArrayExtra6));
                CarAirService.this.onReciveAmpInfo(byteArrayExtra6);
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                if (CarAirService.this.mCustomerType == 53 && (CarAirService.this.mCarType == 8 || CarAirService.this.mCarType == 7)) {
                    CarAirService.this.mhandler.sendEmptyMessage(CarAirService.WHAT_CAN_TIP_SHOW_EVT);
                }
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode = BaseCan.mApp.getEvtService().getValidMode();
                    Log.i(CarAirService.TAG, "****iValidMode**** == " + validMode);
                    CarAirService.this.SendMediaInfo(validMode);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                CarAirService.this.SendRadioInfo(EventUtils.eSrcMode.SRC_RADIO.getIntValue());
            } else {
                action.equals(EventUtils.VALID_MODE_INFOR_CHANGE);
            }
        }
    }

    public void onReciveAmpInfo(byte[] bydata) {
        if (bydata.length < 11) {
            return;
        }
        m_stBasicInfo.bBASS = bydata[5] & 255;
        m_stBasicInfo.bTREBLE = bydata[3] & 255;
        m_stBasicInfo.bFAD = bydata[6] & 255;
        m_stBasicInfo.bBAL = bydata[7] & 255;
        m_stBasicInfo.bSCV = bydata[10] & 255;
        this.mContext.sendBroadcast(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
    }

    public boolean isFordCarType() {
        return this.mCarType == 161 || this.mCarType == 250 || this.mCarType == 162 || this.mCarType == 3 || this.mCarType == 4 || this.mCarType == 184 || this.mCarType == 91 || this.mCarType == 200 || this.mCarType == 90 || this.mCarType == 185 || this.mCarType == 2 || this.mCarType == 1 || this.mCarType == 5 || this.mCarType == 6 || this.mLogoType == 161 || this.mLogoType == 250 || this.mLogoType == 162 || this.mLogoType == 3 || this.mLogoType == 4 || this.mLogoType == 184 || this.mLogoType == 91 || this.mLogoType == 200 || this.mLogoType == 90 || this.mLogoType == 185 || this.mLogoType == 2 || this.mLogoType == 1 || this.mLogoType == 5 || this.mLogoType == 6 || this.mCarType == 289;
    }

    public static stBasicInfo GetstBasicInfoInfo() {
        return m_stBasicInfo;
    }

    public void showTipString(int resId) {
        Toast toast = this.mTip;
        if (toast != null) {
            toast.cancel();
        }
        View viewInflate = ((LayoutInflater) this.mContext.getSystemService("layout_inflater")).inflate(R.layout.tip_toast_page, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.tvTextToast)).setText(resId);
        Toast toast2 = new Toast(this.mContext);
        this.mTip = toast2;
        toast2.setGravity(17, 0, 0);
        this.mTip.setDuration(1);
        this.mTip.setView(viewInflate);
        this.mTip.show();
    }

    public void SendRadioInfo(int iMode) {
        if ((this.mCarType != 90 && this.mCarType != 91 && this.mCarType != 184 && this.mCarType != 185 && this.mCarType != 289) || mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            if (iMode == EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                byte[] bArr = new byte[9];
                bArr[0] = -1;
                bArr[1] = 85;
                bArr[2] = -108;
                bArr[3] = 4;
                byte[] bArr2 = {4, 5, 6, 1, 2};
                int radioNum = mApp.getEvtService().getRadioNum();
                if (radioNum < 0) {
                    radioNum = 0;
                }
                if (radioNum >= 5) {
                    radioNum = 4;
                }
                bArr[4] = bArr2[radioNum];
                bArr[5] = (byte) ((mApp.getEvtService().getRadioNum() + 1) & 255);
                bArr[6] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[7] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[8] = (byte) (bArr[2] + bArr[3] + bArr[4] + bArr[5] + bArr[6] + bArr[7]);
                sendCanbusData(bArr);
                sendCurSourceState(new byte[]{this.SLS_FM1, this.SLS_FM2, this.SLS_FM3, this.SLS_AM1, this.SLS_AM2}[radioNum]);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendMediaInfo(int iMode) {
        if (this.mCarType == 90 || this.mCarType == 91 || this.mCarType == 184 || this.mCarType == 185 || this.mCarType == 289) {
            if (iMode == EventUtils.eSrcMode.SRC_BT.getIntValue()) {
                sendCurSourceState(this.SLS_BT);
                return;
            }
            if (iMode == EventUtils.eSrcMode.SRC_BTMUSIC.getIntValue()) {
                sendCurSourceState(this.SLS_BT);
                return;
            }
            if (iMode == EventUtils.eSrcMode.SRC_PHONELINK.getIntValue()) {
                sendCurSourceState(this.SLS_BT);
                return;
            }
            if (iMode == EventUtils.eSrcMode.SRC_CMMB.getIntValue() || iMode == EventUtils.eSrcMode.SRC_TV.getIntValue()) {
                sendCurSourceState(this.SLS_OTHER);
                return;
            }
            if (iMode == EventUtils.eSrcMode.SRC_MOVIE.getIntValue()) {
                sendCurSourceState(this.SLS_MOVIE);
                return;
            }
            if (iMode == EventUtils.eSrcMode.SRC_MUSIC.getIntValue()) {
                sendCurSourceState(this.SLS_MUSIC);
                return;
            }
            if (iMode == EventUtils.eSrcMode.SRC_AUX.getIntValue()) {
                sendCurSourceState(this.SLS_OTHER);
            } else if (iMode == EventUtils.eSrcMode.SRC_DVD.getIntValue()) {
                sendCurSourceState(this.SLS_CD);
            } else {
                sendCurSourceState(this.SLS_OTHER);
            }
        }
    }

    public void sendCurSourceState(byte source) {
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -110;
        bArr[3] = 1;
        bArr[4] = source;
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        sendCanbusData(bArr);
    }
}
