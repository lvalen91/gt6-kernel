package com.szchoiceway.canbus.FordCanbus;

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
import android.text.format.DateFormat;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.EnvironmentCompat;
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
public class FordF450Can extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_AIR_REAR_INFO_CMD = 81;
    public static final byte CAN_AIR_TYPE_INFO_CMD = 82;
    public static final byte CAN_AMP_STATE_CMD = 23;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 40;
    public static final byte CAN_CD_INFO_CMD = 66;
    public static final byte CAN_CD_TEXT_INFO_CMD = 68;
    public static final byte CAN_CD_TIME_INFO_CMD = 67;
    public static final byte CAN_CONSOLE_INFO_CMD = 64;
    public static final byte CAN_FRONT_RADAR_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_RADAR_VOLUME_CMD = 80;
    public static final byte CAN_SEAT_INFO1_CMD = 62;
    public static final byte CAN_SEAT_INFO2_CMD = 63;
    public static final byte CAN_TPMS_INFO_CMD = 47;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final String TAG = "FordF450Can";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4153;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_NEW_AIR_INFO_EVT = 4163;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_NOTIFY_SEND_UPDATE_EVT = 4151;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_CAR_TYPE_EVT = 4161;
    private static final int WHAT_SEND_MEDIA_INRO_EVT = 4150;
    private static final int WHAT_SHOW_WND = 4099;
    private static int m_iWheelTrackData;
    private boolean bPower;
    private boolean bPowerWakeUp;
    public String btSong;
    public byte byEngineSpeedH;
    public byte byEngineSpeedL;
    int downUpState;
    public int iCarSpeed;
    public int iHostBtnKey;
    public int[] iRadarArray;
    private byte[] mAirRearData;
    private byte[] mAirRearDataOld;
    private int mBTstateOld;
    private Context mContext;
    boolean mFirstSetTime;
    private FordClickEvent mFordClickEvt;
    private Handler mHandler;
    protected SysInforModule mModel;
    private String mOusideTempOld;
    private int mOutSideTempOld;
    int mScreenHeight;
    int mScreenWidth;
    public String mStrArtistOld;
    private String mStrTelNum;
    public String mStrTmpOld;
    int mX;
    int mXpos;
    int mY;
    int mYpos;
    private RelativeLayout mlytHighLanderRearAir;
    private static byte[] m_stBackRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stHeadRadarInfo = {-96, -96, -96, -96};
    private static byte[] mAirDataold = new byte[11];
    private static long mCurTick = 0;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public static int iClickNum = 0;

    public static int BIT_OFF(int val, int pos) {
        return val & (~(1 << pos));
    }

    public static int BIT_ON(int val, int pos) {
        return val | (1 << pos);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public FordF450Can(Context context) {
        super(context);
        this.mContext = null;
        this.iCarSpeed = 0;
        this.byEngineSpeedH = (byte) 0;
        this.byEngineSpeedL = (byte) 0;
        this.mOutSideTempOld = -1;
        this.mAirRearData = new byte[4];
        this.mAirRearDataOld = new byte[4];
        this.iRadarArray = new int[7];
        this.mFordClickEvt = new FordClickEvent();
        this.mModel = new SysInforModule();
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
        this.iHostBtnKey = 0;
        this.bPower = false;
        this.bPowerWakeUp = false;
        this.mFirstSetTime = true;
        this.mOusideTempOld = "";
        this.mStrTmpOld = "";
        this.btSong = "";
        this.mStrTelNum = "";
        this.mStrArtistOld = "";
        this.mBTstateOld = -1;
        this.mlytHighLanderRearAir = null;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.FordF450Can.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    FordF450Can.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4097) {
                    Log.i(FordF450Can.TAG, "WHAT_AUTO_EXIT");
                    FordF450Can.this.hideCarAirWnd();
                    return;
                }
                if (i == 4099) {
                    FordF450Can.this.showCarAirWnd();
                    FordF450Can.this.mHandler.sendEmptyMessageDelayed(4096, 20L);
                    return;
                }
                if (i == 4101) {
                    View view = FordF450Can.this.mCarAirView;
                    return;
                }
                if (i != FordF450Can.WHAT_SEND_CAR_TYPE_EVT) {
                    switch (i) {
                        case 4146:
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                            FordF450Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            FordF450Can.this.mHandler.removeMessages(4146);
                            FordF450Can.this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
                            break;
                        case FordF450Can.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            try {
                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    FordF450Can.this.sendQToCan((byte) 41, (byte) -1);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            FordF450Can.this.mHandler.removeMessages(FordF450Can.WHAT_SEND_CAN_SYS_TIME_EVT);
                            FordF450Can.this.mHandler.sendEmptyMessageDelayed(FordF450Can.WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
                            if (FordF450Can.this.bFirstPowerOn) {
                                FordF450Can.this.bFirstPowerOn = false;
                                FordF450Can.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                FordF450Can.this.sendQToCan((byte) 36, (byte) -1);
                                FordF450Can.this.sendQToCan((byte) 33, (byte) -1);
                                FordF450Can.this.sendQToCan((byte) 34, (byte) -1);
                                FordF450Can.this.sendQToCan((byte) 35, (byte) -1);
                                FordF450Can.this.sendQToCan((byte) 40, (byte) -1);
                                FordF450Can.this.sendQToCan((byte) 41, (byte) -1);
                                FordF450Can.this.sendQToCan((byte) 48, (byte) -1);
                                FordF450Can.this.sendQToCan((byte) -46, (byte) -1);
                                byte[] bArr = {-54, 2, 0, 16};
                                if (FordF450Can.this.mCarType == 291) {
                                    if (FordF450Can.this.mCarYear == 1) {
                                        bArr[2] = 1;
                                    } else {
                                        bArr[2] = 0;
                                    }
                                    bArr[3] = 16;
                                }
                                FordF450Can.this.SendCmdLstToCanbus(bArr);
                                FordF450Can.this.sendCarLightInfor(FordF450Can.this.mProvider.getRecordInteger(SysProviderOpt.SYS_CAN_F150_AMBIENT_LIGHT_KEY, 0));
                            }
                            break;
                        case FordF450Can.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                            FordF450Can.this.sendSysRTCTimerToCan();
                            FordF450Can.this.mHandler.removeMessages(FordF450Can.WHAT_SEND_ARM_SYS_TIME_EVT);
                            FordF450Can.this.mHandler.sendEmptyMessageDelayed(FordF450Can.WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
                            break;
                    }
                    return;
                }
                byte[] bArr2 = {-54, 2, 0, 16};
                if (FordF450Can.this.mCarType == 291) {
                    if (FordF450Can.this.mCarYear == 1) {
                        bArr2[2] = 1;
                    } else {
                        bArr2[2] = 0;
                    }
                    bArr2[3] = 16;
                }
                FordF450Can.this.SendCmdLstToCanbus(bArr2);
                FordF450Can.this.mHandler.removeMessages(FordF450Can.WHAT_SEND_CAR_TYPE_EVT);
                FordF450Can.this.mHandler.sendEmptyMessageDelayed(FordF450Can.WHAT_SEND_CAR_TYPE_EVT, 3000L);
            }
        };
        this.mContext = context;
        initCarAirWnd();
        startProcessCmdThread();
        registerReceiver();
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 2;
        iArr[2] = 30;
        iArr[3] = 40;
        iArr[4] = 70;
        iArr[5] = 90;
        iArr[6] = 110;
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAR_TYPE_EVT, 3000L);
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
        if (this.mCarType == 45 || (this.mCarYear == 0 && this.mCarType == 4)) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_ford_f150_with_seathot_xbs);
        } else if (this.mCarType == 184 || this.mCarType == 185 || this.mCarType == 238 || this.mCarType == 237) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_focus_hi_seathot);
        } else if (this.mCarType == 291) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_f450_air);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_ford_f150_with_seathot_xbs);
        }
        initJeepView();
    }

    private void initJeepView() {
        Log.i(TAG, "initJeepView mHeight = " + this.mHeight);
        if (this.mCarAirView == null) {
            return;
        }
        Log.i(TAG, "initJeepView: " + this.bYouTai);
        if (this.bYouTai) {
            View viewFindViewById = this.mCarAirView.findViewById(R.id.btnLeftAirAdd);
            View viewFindViewById2 = this.mCarAirView.findViewById(R.id.btnLeftAirSub);
            View viewFindViewById3 = this.mCarAirView.findViewById(R.id.btnRightAirAdd);
            View viewFindViewById4 = this.mCarAirView.findViewById(R.id.btnRightAirSub);
            View viewFindViewById5 = this.mCarAirView.findViewById(R.id.tvLeftTemp);
            View viewFindViewById6 = this.mCarAirView.findViewById(R.id.tvRightTemp);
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
        this.mlytHighLanderRearAir = (RelativeLayout) this.mCarAirView.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnManIcon, R.id.btnRearAir, R.id.btnExitRearAir, R.id.btnAutoStartStop, R.id.btnWheelHot, R.id.btnRearLock, R.id.btnRearFWndDefrost, R.id.btnRearFanMid, R.id.btnRearFanDown, R.id.btnRearAuto, R.id.btnRearManIcon, R.id.btnRearPower};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 27; i++) {
            View viewFindViewById7 = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById7 != null) {
                viewFindViewById7.setOnClickListener(this.mFordClickEvt);
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById8 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById8 != null) {
                viewFindViewById8.setOnClickListener(this.mFordClickEvt);
            }
        }
        View viewFindViewById9 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById9 != null) {
            viewFindViewById9.setVisibility(0);
            viewFindViewById9.setOnTouchListener(this);
        }
        if (this.mCarType == 184 || this.mCarType == 185) {
            WgtSetShowHide(R.id.btnRearAir, true);
            WgtSetShowHide(R.id.tvFrontSeatControl, true);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.unregisterReceiver();
        }
        unregisterReceiver();
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void setAccSleepStatus(int iStatus) {
        Log.i(TAG, "setAccSleepStatus = " + iStatus);
        if (iStatus == 1) {
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            this.bFirstPowerOn = true;
        } else {
            mbyDoorData = (byte) 0;
            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
            intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onStartActivity(int iMode) {
        Log.i(TAG, "onStartActivity = " + iMode);
        this.mHandler.removeMessages(4153);
        this.mHandler.sendEmptyMessage(4153);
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

    class FordClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            return false;
        }

        FordClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (FordF450Can.this.mBtnDelLongClick != null) {
                    FordF450Can.this.mBtnDelLongClick.exitThread();
                    FordF450Can.this.mBtnDelLongClick = null;
                }
                FordF450Can.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                FordF450Can.this.mBtnDelLongClick.setView(v, this, this);
                FordF450Can.this.mBtnDelLongClick.start();
                FordF450Can.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (FordF450Can.this.mBtnDelLongClick != null) {
                return FordF450Can.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:54:0x017a  */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(FordF450Can.TAG, "v.getId()=" + v.getId());
            byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 2, 1, 1};
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            byte b = 11;
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    bArr[3] = 1;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    bArr[3] = 15;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    bArr[3] = 2;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    bArr[3] = 3;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    bArr[3] = 9;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    bArr[3] = 11;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    bArr[3] = 13;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (FordF450Can.this.mlytHighLanderRearAir != null) {
                        if (FordF450Can.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            FordF450Can.this.WgtSetShowHide(R.id.btnRearAir, false);
                            FordF450Can.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                            FordF450Can.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            FordF450Can.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            FordF450Can.this.WgtSetShowHide(R.id.btnRearAir, true);
                            FordF450Can.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                            FordF450Can.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            FordF450Can.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    bArr[3] = 29;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    bArr[3] = 12;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[3] = 6;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    FordF450Can.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    bArr[3] = 31;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    bArr[3] = 30;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[3] = 7;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    FordF450Can.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[3] = 4;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[3] = 5;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    bArr[3] = 22;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    bArr[3] = 17;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (!FordF450Can.this.mCarAirState.bFunDirectLevel && FordF450Can.this.mCarAirState.bFunDirectHead && FordF450Can.this.mCarAirState.bFunDirectFoot) {
                        b = 8;
                    } else if (FordF450Can.this.mCarAirState.bFunDirectLevel && !FordF450Can.this.mCarAirState.bFunDirectHead && !FordF450Can.this.mCarAirState.bFunDirectFoot) {
                        b = 9;
                    } else if (FordF450Can.this.mCarAirState.bFunDirectLevel && !FordF450Can.this.mCarAirState.bFunDirectHead && FordF450Can.this.mCarAirState.bFunDirectFoot) {
                        b = 10;
                    } else if (FordF450Can.this.mCarAirState.bFunDirectLevel || FordF450Can.this.mCarAirState.bFunDirectHead || !FordF450Can.this.mCarAirState.bFunDirectFoot) {
                        b = 8;
                    }
                    bArr[3] = b;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    bArr[3] = 16;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    bArr[3] = 14;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearAuto /* -1609954536 */:
                    FordF450Can.this.SendCmdLstToCanbus(new byte[]{-51, 1, 1});
                    break;
                case R.id.btnRearFWndDefrost /* -1609954532 */:
                    FordF450Can.this.SendCmdLstToCanbus(new byte[]{-51, 1, 8});
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    FordF450Can.this.SendCmdLstToCanbus(new byte[]{-51, 1, 4});
                    break;
                case R.id.btnRearFanDown /* -1609954530 */:
                    FordF450Can.this.SendCmdLstToCanbus(new byte[]{-51, 1, 8});
                    break;
                case R.id.btnRearFanMid /* -1609954529 */:
                    FordF450Can.this.SendCmdLstToCanbus(new byte[]{-51, 1, 8});
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    FordF450Can.this.SendCmdLstToCanbus(new byte[]{-51, 1, 5});
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    FordF450Can.this.SendCmdLstToCanbus(new byte[]{-51, 1, 2});
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    FordF450Can.this.SendCmdLstToCanbus(new byte[]{-51, 1, 3});
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    FordF450Can.this.SendCmdLstToCanbus(new byte[]{-51, 1, 9});
                    break;
                case R.id.btnRearManIcon /* -1609954521 */:
                    FordF450Can.this.SendCmdLstToCanbus(new byte[]{-51, 1, 8});
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    FordF450Can.this.SendCmdLstToCanbus(new byte[]{-51, 1, 10});
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[3] = 20;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[3] = 21;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    bArr[3] = 23;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    bArr[3] = 18;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    bArr[3] = 24;
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    break;
            }
        }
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
        intentFilter.addAction("com.szchoiceway.eventservice.navmode");
        intentFilter.addAction(EventUtils.HBCP_EVT_AV_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_CONTACT_NUM);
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
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                Log.i(FordF450Can.TAG, "****ZXW_RADIO_INFO_EVT****");
                FordF450Can.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode = BaseCan.mApp.getEvtService().getValidMode();
                    FordF450Can.this.SendModeInfo(validMode);
                    if (validMode == 11 || validMode == 10 || validMode == 7) {
                        return;
                    }
                    FordF450Can.this.mStrTmpOld = "";
                    FordF450Can.this.mStrArtistOld = "";
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                FordF450Can.this.SendMediaInforToCan();
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(FordF450Can.TAG, "onReceive WHAT_SHOW_WND");
                FordF450Can.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT) || action.equals("com.szchoiceway.eventservice.navmode")) {
                FordF450Can.this.updateCarAirWnd();
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                FordF450Can.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                int intExtra = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                FordF450Can.this.mBTConnectState = intExtra;
                FordF450Can.this.mHandler.sendEmptyMessage(4102);
                if (intExtra != FordF450Can.this.mBTstateOld) {
                    FordF450Can.this.mBTstateOld = intExtra;
                    byte[] bArr = {-59, 2, 0, 0};
                    bArr[2] = 84;
                    if (intExtra <= 3) {
                        bArr[3] = 0;
                    } else if (intExtra == 4) {
                        bArr[3] = 18;
                    } else if (intExtra == 5) {
                        bArr[3] = 17;
                    } else if (intExtra == 6) {
                        bArr[3] = 20;
                    }
                    FordF450Can.this.SendCmdLstToCanbus(bArr);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_CONTACT_NUM)) {
                String stringExtra = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                Log.i(FordF450Can.TAG, "ConTract num 0 = " + stringExtra);
                String str = stringExtra != null ? stringExtra : "";
                Log.i(FordF450Can.TAG, "ConTract num = " + str);
                FordF450Can.this.mStrTelNum = str;
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_AV_STATUS)) {
                FordF450Can.this.btSong = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                Log.i(FordF450Can.TAG, "btSong: " + FordF450Can.this.btSong);
            }
        }
    }

    public void SendModeInfo(int iMode) {
        Log.i(TAG, "SendModeInfo: " + iMode);
        byte[] bArr = {-64, 8, 1, 1, 0, 0, 0, 0, 0, 0};
        if (iMode != 1) {
            if (iMode == 40) {
                bArr[2] = 7;
            } else if (iMode == 6) {
                bArr[2] = 5;
                bArr[3] = 64;
            } else if (iMode == 7) {
                bArr[2] = 11;
                bArr[3] = 64;
            } else if (iMode == 10 || iMode == 11) {
                bArr[2] = 8;
            } else {
                bArr[2] = 7;
            }
        }
        SendCmdLstToCanbus(bArr);
        SendRadioInfo(iMode);
    }

    public void SendMediaInforToCan() {
        int length;
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            int validMode = mApp.getEvtService().getValidMode();
            if (validMode == 11 || validMode == 10 || validMode == 7) {
                int validCurTrack = mApp.getEvtService().getValidCurTrack() + 1;
                int validTotTrack = mApp.getEvtService().getValidTotTrack();
                int secFromPosition = getSecFromPosition(mApp.getEvtService().getValidCurTime());
                int minFromPosition = getMinFromPosition(mApp.getEvtService().getValidCurTime());
                if (validMode == 7) {
                    SendCmdLstToCanbus(new byte[]{-64, 8, 11, -1, 0, 0, 0, 0, 0, 0});
                } else {
                    byte[] bArr = {-64, 8, 8, 17, 0, 0, 0, 0, 0, 0};
                    int i = validCurTrack & 255;
                    bArr[4] = (byte) i;
                    bArr[5] = (byte) (i << 8);
                    int i2 = validTotTrack & 255;
                    bArr[6] = (byte) i2;
                    bArr[7] = (byte) (i2 << 8);
                    bArr[8] = (byte) (minFromPosition & 255);
                    bArr[9] = (byte) (secFromPosition & 255);
                    SendCmdLstToCanbus(bArr);
                }
                String validModeTitleAllInfor = mApp.getEvtService().getValidModeTitleAllInfor();
                String str = "";
                if (validModeTitleAllInfor == null) {
                    validModeTitleAllInfor = "";
                }
                if (validMode == 7) {
                    validModeTitleAllInfor = this.btSong;
                }
                if (validModeTitleAllInfor != null) {
                    str = validModeTitleAllInfor;
                }
                if (this.mStrTmpOld.equals(str)) {
                    return;
                }
                this.mStrTmpOld = str;
                int i3 = 14;
                if (str.length() > 0 && str.length() <= 14) {
                    length = str.length();
                } else {
                    if (str.length() > 14) {
                        str = str.substring(0, 12) + "..";
                        length = str.length();
                    } else {
                        str = EnvironmentCompat.MEDIA_UNKNOWN;
                    }
                    Log.i(TAG, "SendMediaInforToCan: " + str);
                    byte[] bArr2 = new byte[i3 + 3];
                    bArr2[0] = 112;
                    bArr2[1] = (byte) ((str.length() * 2) + 1);
                    bArr2[2] = 16;
                    ArrayCopyUtil.arraycopy(stringToUnicode0(str), 0, bArr2, 3, str.length() * 2);
                    SendCmdLstToCanbus(bArr2);
                }
                i3 = length * 2;
                Log.i(TAG, "SendMediaInforToCan: " + str);
                byte[] bArr3 = new byte[i3 + 3];
                bArr3[0] = 112;
                bArr3[1] = (byte) ((str.length() * 2) + 1);
                bArr3[2] = 16;
                ArrayCopyUtil.arraycopy(stringToUnicode0(str), 0, bArr3, 3, str.length() * 2);
                SendCmdLstToCanbus(bArr3);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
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

    @Override // com.szchoiceway.canbus.Base.BaseCan
    public int getSecFromPosition(int position) {
        int i = position / 60;
        if ((i / 60) / 1000 > 0) {
            int i2 = (position / 1000) % 60;
            int i3 = (position / 60000) % 60;
            int i4 = (position / 3600000) % 24;
            return i2;
        }
        if (i / 1000 > 0) {
            int i5 = (position / 1000) % 60;
            int i6 = (position / 60000) % 60;
            return i5;
        }
        return (position / 1000) % 60;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan
    public int getMinFromPosition(int position) {
        int i = position / 60;
        if ((i / 60) / 1000 > 0) {
            int i2 = (position / 1000) % 60;
            int i3 = (position / 60000) % 60;
            int i4 = (position / 3600000) % 24;
            return i3;
        }
        if (i / 1000 > 0) {
            int i5 = (position / 1000) % 60;
            return (position / 60000) % 60;
        }
        int i6 = (position / 1000) % 60;
        return 0;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan
    public int getHourFromPosition(int position) {
        int i = position / 60;
        if ((i / 60) / 1000 > 0) {
            int i2 = (position / 1000) % 60;
            int i3 = (position / 60000) % 60;
            return (position / 3600000) % 24;
        }
        if (i / 1000 > 0) {
            int i4 = (position / 1000) % 60;
            int i5 = (position / 60000) % 60;
            return 0;
        }
        int i6 = (position / 1000) % 60;
        return 0;
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        int i4 = calendar.get(11);
        int i5 = calendar.get(12);
        int i6 = calendar.get(13);
        bArr[2] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[5] = (byte) i4;
        } else {
            bArr[5] = (byte) (calendar.get(10) | 128);
        }
        bArr[6] = (byte) i5;
        bArr[7] = (byte) i6;
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 1, 0};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******2");
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FordCanbus.FordF450Can.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    FordF450Can.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.FordF450Can.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                FordF450Can.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                ProcessCmd(bArr);
                            } catch (Exception e) {
                                Log.i(FordF450Can.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void ProcessCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 40) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 47) {
                                OnHandleCanTpmsInfoCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 62 || b == 63) {
                                OnHandleCanSeatCmd(bydata);
                                return;
                            }
                            if (b == 81) {
                                OnHandleCanRearAirCmd(bydata);
                                return;
                            }
                            if (b != 82) {
                                switch (b) {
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
                                }
                                return;
                            }
                            OnHandleCanAirTypeInfoCmd(bydata);
                        }

                        public void OnHandleCanAirTypeInfoCmd(byte[] bydata) {
                            Log.i(FordF450Can.TAG, "OnHandleCanAirTypeInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 3) {
                                return;
                            }
                            FordF450Can.m_stBasicInfo.iCarAirTypeInfo = bydata[3] & 255;
                            FordF450Can.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanSeatCmd(byte[] bydata) {
                            Log.i(FordF450Can.TAG, "OnHandleCanSeatCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null) {
                                return;
                            }
                            int length = bydata.length - 1;
                            byte[] bArr = new byte[length];
                            ArrayCopyUtil.arraycopy(bydata, 1, bArr, 0, length);
                            if (length >= 10) {
                                if (bArr[0] == 62) {
                                    if (BaseCan.mApp.savaDriverData(bArr)) {
                                        FordF450Can.this.mContext.sendBroadcastAsUser(new Intent(EventUtils.ACTION_SEAT_STATE_CHANGE), UserHandle.ALL);
                                    }
                                } else if (bArr[0] == 63 && BaseCan.mApp.savaCustomerData(bArr)) {
                                    FordF450Can.this.mContext.sendBroadcastAsUser(new Intent(EventUtils.ACTION_SEAT_STATE_CHANGE), UserHandle.ALL);
                                }
                            }
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT");
                            intent.putExtra("CAN_SEAT_DATA", bArr);
                            FordF450Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            Log.i(FordF450Can.TAG, "OnHandleCanTpmsInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null) {
                                return;
                            }
                            int length = bydata.length - 1;
                            byte[] bArr = new byte[length];
                            ArrayCopyUtil.arraycopy(bydata, 1, bArr, 0, length);
                            if (length >= 10) {
                                BaseCan.mApp.savaTPMSData(bArr);
                            }
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT");
                            intent.putExtra(EventUtils.CAN_TPMS_DATA, bArr);
                            FordF450Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(FordF450Can.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(FordF450Can.TAG, "OnHandleCanWheelKeyCmd iCanCar_button == " + BaseCan.iCanCar_button);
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
                                        } else if (BaseCan.iCanCar_button == 5 || BaseCan.iCanCar_button == 6) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 8) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 16) {
                                            BaseCan.g_byKeyVal = 54;
                                        } else if (BaseCan.iCanCar_button == 18) {
                                            BaseCan.g_byKeyVal = 6;
                                        } else if (BaseCan.iCanCar_button == 19) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 20) {
                                            BaseCan.g_byKeyVal = 1;
                                        } else if (BaseCan.iCanCar_button == 21) {
                                            BaseCan.g_byKeyVal = 85;
                                        } else if (BaseCan.iCanCar_button == 22) {
                                            BaseCan.g_byKeyVal = 6;
                                        } else if (BaseCan.iCanCar_button == 27) {
                                            BaseCan.g_byKeyVal = 1;
                                        } else if (BaseCan.iCanCar_button == 28) {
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
                            if ((bydata[3] == 23 || bydata[3] == 24 || bydata[3] == 25 || bydata[3] == 26) && BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                if (BaseCan.iCanCar_button == 23) {
                                    BaseCan.g_byKeyVal = 18;
                                } else if (BaseCan.iCanCar_button == 24) {
                                    BaseCan.g_byKeyVal = 19;
                                } else if (BaseCan.iCanCar_button == 25) {
                                    try {
                                        if (BaseCan.mApp.getEvtService().getValidMode() == 1) {
                                            BaseCan.g_byKeyVal = 7;
                                        } else {
                                            BaseCan.g_byKeyVal = 2;
                                        }
                                    } catch (RemoteException e) {
                                        e.printStackTrace();
                                    }
                                } else if (BaseCan.iCanCar_button == 26) {
                                    try {
                                        if (BaseCan.mApp.getEvtService().getValidMode() == 1) {
                                            BaseCan.g_byKeyVal = 8;
                                        } else {
                                            BaseCan.g_byKeyVal = 3;
                                        }
                                    } catch (RemoteException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                BaseCan.iCanCar_button = 0;
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(FordF450Can.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                FordF450Can.this.sendBroadcastCanKeyExtra(FordF450Can.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(FordF450Can.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 11) {
                                return;
                            }
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                FordF450Can.this.mCarAirState.bAirOn = true;
                            } else {
                                FordF450Can.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                FordF450Can.this.mCarAirState.bAcOn = true;
                            } else {
                                FordF450Can.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                FordF450Can.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                FordF450Can.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                FordF450Can.this.mCarAirState.bSmallAutoOn = true;
                                FordF450Can.this.mCarAirState.bFunStrengthAuto = true;
                            } else {
                                FordF450Can.this.mCarAirState.bSmallAutoOn = false;
                                FordF450Can.this.mCarAirState.bFunStrengthAuto = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                FordF450Can.this.mCarAirState.bDualOn = true;
                            } else {
                                FordF450Can.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                FordF450Can.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                FordF450Can.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                FordF450Can.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                FordF450Can.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                FordF450Can.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                FordF450Can.this.mCarAirState.bFunDirectFoot = false;
                            }
                            FordF450Can.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if ((bydata[7] & 128) > 0) {
                                FordF450Can.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                FordF450Can.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                FordF450Can.this.mCarAirState.bRearOn = true;
                            } else {
                                FordF450Can.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[7] & 8) > 0) {
                                FordF450Can.this.mCarAirState.bAcMax = true;
                            } else {
                                FordF450Can.this.mCarAirState.bAcMax = false;
                            }
                            FordF450Can.this.mCarAirState.bLeftSeatHotLevel = (bydata[8] >> 4) & 7;
                            FordF450Can.this.mCarAirState.bRightSeatHotLevel = bydata[8] & 7;
                            FordF450Can.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            switchAirTemp(bydata[5] & 255, bydata[6] & 255);
                            FordF450Can.this.mCarAirState.byLeftColdLevel = (bydata[10] >> 4) & 7;
                            FordF450Can.this.mCarAirState.byRightColdLevel = 7 & bydata[10];
                            if ((bydata[10] & 128) > 0) {
                                FordF450Can.this.mCarAirState.bWheelHeat = true;
                            } else {
                                FordF450Can.this.mCarAirState.bWheelHeat = false;
                            }
                            if (Arrays.equals(FordF450Can.mAirDataold, bydata)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 0, FordF450Can.mAirDataold, 0, 11);
                            }
                            Log.i(FordF450Can.TAG, "******brefreshUI*****: " + z);
                            if (z) {
                                FordF450Can.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, FordF450Can.this.mCarAirState);
                                FordF450Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp) {
                            String string;
                            String string2;
                            if (leftTemp == 0) {
                                string = FordF450Can.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 255) {
                                string = FordF450Can.this.mContext.getString(R.string.lbl_hi);
                            } else if (FordF450Can.this.mCarAirState.m_byTempUnit == 1) {
                                string = leftTemp + "°F";
                            } else {
                                string = (leftTemp < 1 || leftTemp > 254) ? "" : (leftTemp * 0.5f) + "°C";
                            }
                            if (FordF450Can.this.mCarAirState.m_byTempUnit == 0) {
                                string = EventUtils.LoadTempText(FordF450Can.this.mContext, string, FordF450Can.this.mbTmpUnitC);
                            }
                            if (!FordF450Can.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            if (FordF450Can.this.bYouTai) {
                                FordF450Can.this.mCarAirState.m_byRighTemp = string;
                            } else {
                                FordF450Can.this.mCarAirState.m_byLeftTemp = string;
                            }
                            if (rightTemp == 0) {
                                string2 = FordF450Can.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 255) {
                                string2 = FordF450Can.this.mContext.getString(R.string.lbl_hi);
                            } else if (FordF450Can.this.mCarAirState.m_byTempUnit == 1) {
                                string2 = rightTemp + "°F";
                            } else {
                                string2 = (rightTemp < 1 || rightTemp > 254) ? "" : (rightTemp * 0.5f) + "°C";
                            }
                            if (FordF450Can.this.mCarAirState.m_byTempUnit == 0) {
                                string2 = EventUtils.LoadTempText(FordF450Can.this.mContext, string2, FordF450Can.this.mbTmpUnitC);
                            }
                            String str = FordF450Can.this.mCarAirState.bAirOn ? string2 : "";
                            if (FordF450Can.this.bYouTai) {
                                FordF450Can.this.mCarAirState.m_byLeftTemp = str;
                            } else {
                                FordF450Can.this.mCarAirState.m_byRighTemp = str;
                            }
                        }

                        public void OnHandleCanRearAirCmd(byte[] bydata) {
                            String string;
                            Log.i(FordF450Can.TAG, "******OnHandleCanRearAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 7) {
                                return;
                            }
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                FordF450Can.this.mCarAirState.bRearAirOn = true;
                            } else {
                                FordF450Can.this.mCarAirState.bRearAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                FordF450Can.this.mCarAirState.bRearAutoOn = true;
                            } else {
                                FordF450Can.this.mCarAirState.bRearAutoOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                FordF450Can.this.mCarAirState.bRearLock = true;
                            } else {
                                FordF450Can.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                FordF450Can.this.mCarAirState.bRearFunDirectHead = true;
                            } else {
                                FordF450Can.this.mCarAirState.bRearFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                FordF450Can.this.mCarAirState.bRearFunDirectLevel = true;
                            } else {
                                FordF450Can.this.mCarAirState.bRearFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                FordF450Can.this.mCarAirState.bRearFunDirectFoot = true;
                            } else {
                                FordF450Can.this.mCarAirState.bRearFunDirectFoot = false;
                            }
                            FordF450Can.this.mCarAirState.byRearFunStrength = bydata[4] & 15;
                            FordF450Can.this.mCarAirState.bRearMaxFanLevel = 7;
                            int i = bydata[5] & 255;
                            if (i == 0) {
                                string = FordF450Can.this.mContext.getString(R.string.lbl_lo);
                            } else if (i == 255) {
                                string = FordF450Can.this.mContext.getString(R.string.lbl_hi);
                            } else if ((bydata[6] & 1) > 0) {
                                string = i + "°F";
                            } else {
                                string = (i < 1 || i > 254) ? "" : (i * 0.5f) + "°C";
                            }
                            if ((bydata[6] & 1) <= 0) {
                                string = EventUtils.LoadTempText(FordF450Can.this.mContext, string, FordF450Can.this.mbTmpUnitC);
                            }
                            FordF450Can.this.mCarAirState.m_byRearLeftTemp = FordF450Can.this.mCarAirState.bAirOn ? string : "";
                            ArrayCopyUtil.arraycopy(bydata, 3, FordF450Can.this.mAirRearData, 0, 4);
                            if (Arrays.equals(FordF450Can.this.mAirRearData, FordF450Can.this.mAirRearDataOld)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(FordF450Can.this.mAirRearData, 0, FordF450Can.this.mAirRearDataOld, 0, 4);
                            }
                            if (z) {
                                FordF450Can.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, FordF450Can.this.mCarAirState);
                                FordF450Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(FordF450Can.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null) {
                                return;
                            }
                            if (bydata[3] >= 0 && bydata[3] <= 6) {
                                FordF450Can.m_stBackRadarInfo[0] = (byte) FordF450Can.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 6) {
                                FordF450Can.m_stBackRadarInfo[1] = (byte) FordF450Can.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 6) {
                                FordF450Can.m_stBackRadarInfo[2] = (byte) FordF450Can.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 6) {
                                FordF450Can.m_stBackRadarInfo[3] = (byte) FordF450Can.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, FordF450Can.m_stHeadRadarInfo[0], FordF450Can.m_stHeadRadarInfo[1], FordF450Can.m_stHeadRadarInfo[2], FordF450Can.m_stHeadRadarInfo[3], FordF450Can.m_stBackRadarInfo[0], FordF450Can.m_stBackRadarInfo[1], FordF450Can.m_stBackRadarInfo[2], FordF450Can.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(FordF450Can.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0 || b > 6) {
                                    FordF450Can.m_stHeadRadarInfo[i] = (byte) FordF450Can.this.iRadarArray[0];
                                } else {
                                    FordF450Can.m_stHeadRadarInfo[i] = (byte) FordF450Can.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, FordF450Can.m_stHeadRadarInfo[0], FordF450Can.m_stHeadRadarInfo[1], FordF450Can.m_stHeadRadarInfo[2], FordF450Can.m_stHeadRadarInfo[3], FordF450Can.m_stBackRadarInfo[0], FordF450Can.m_stBackRadarInfo[1], FordF450Can.m_stBackRadarInfo[2], FordF450Can.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(FordF450Can.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(FordF450Can.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 4) > 0) {
                                BaseCan.mbyDoorData = (byte) FordF450Can.BIT_ON(BaseCan.mbyDoorData, 2);
                            } else {
                                BaseCan.mbyDoorData = (byte) FordF450Can.BIT_OFF(BaseCan.mbyDoorData, 2);
                            }
                            if ((bydata[3] & 8) > 0) {
                                BaseCan.mbyDoorData = (byte) FordF450Can.BIT_ON(BaseCan.mbyDoorData, 3);
                            } else {
                                BaseCan.mbyDoorData = (byte) FordF450Can.BIT_OFF(BaseCan.mbyDoorData, 3);
                            }
                            if ((bydata[3] & 16) > 0) {
                                BaseCan.mbyDoorData = (byte) FordF450Can.BIT_ON(BaseCan.mbyDoorData, 5);
                            } else {
                                BaseCan.mbyDoorData = (byte) FordF450Can.BIT_OFF(BaseCan.mbyDoorData, 5);
                            }
                            if ((bydata[3] & 32) > 0) {
                                BaseCan.mbyDoorData = (byte) FordF450Can.BIT_ON(BaseCan.mbyDoorData, 4);
                            } else {
                                BaseCan.mbyDoorData = (byte) FordF450Can.BIT_OFF(BaseCan.mbyDoorData, 4);
                            }
                            if ((bydata[3] & 64) > 0) {
                                BaseCan.mbyDoorData = (byte) FordF450Can.BIT_ON(BaseCan.mbyDoorData, 7);
                            } else {
                                BaseCan.mbyDoorData = (byte) FordF450Can.BIT_OFF(BaseCan.mbyDoorData, 7);
                            }
                            if ((bydata[3] & 128) > 0) {
                                BaseCan.mbyDoorData = (byte) FordF450Can.BIT_ON(BaseCan.mbyDoorData, 6);
                            } else {
                                BaseCan.mbyDoorData = (byte) FordF450Can.BIT_OFF(BaseCan.mbyDoorData, 6);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                FordF450Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if (bydata.length > 4) {
                                int i = (bydata[4] & 64) > 0 ? 1 : 0;
                                if ((bydata[4] & 128) > 0) {
                                    i = 3;
                                }
                                int i2 = ((bydata[4] >> 7) & 1) | (((bydata[4] >> 6) & 1) << 1);
                                Log.i(FordF450Can.TAG, "OnHandleCanBasicStatusCmd newData: " + i2);
                                FordF450Can.this.mProvider.updateRecord(SysProviderOpt.SYS_PASSENGERON_AIRBAG_LIGHT_KEY, i + "");
                                byte[] bArr = {46, 0, 5, 0, (byte) (i2 & 3)};
                                Intent intent2 = new Intent(EventUtils.ZXW_ACTION_XP_F150_CAM_ZOOM_EVT);
                                intent2.putExtra(EventUtils.ZXW_ACTION_XP_F150_CAM_ZOOM_EVT_DATA, bArr);
                                FordF450Can.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            byte[] bArr = {(byte) (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)), (byte) (lpCmdData[6] & 255), (byte) (lpCmdData[5] & 255)};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            FordF450Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(FordF450Can.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            int unused = FordF450Can.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = FordF450Can.m_iWheelTrackData & 32767;
                            if ((FordF450Can.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = FordF450Can.BIT_ON((SupportMenu.USER_MASK - FordF450Can.m_iWheelTrackData) / 121, 7);
                            } else {
                                iBIT_ON = i / 121;
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    FordF450Can.sendBroadcastCanDataExtra(FordF450Can.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(FordF450Can.TAG, "strCanVer: " + str);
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
        ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton2 != null) {
            imageButton2.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnRearAuto, this.mCarAirState.bRearAutoOn);
        setAirBtnColor(R.id.btnRearFWndDefrost, this.mCarAirState.bRearFunDirectHead);
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        TextView textView5 = (TextView) this.mCarAirView.findViewById(R.id.tvRearLeftTemp);
        if (textView5 != null) {
            textView5.setText(this.mCarAirState.m_byRearLeftTemp);
        }
        setRearAirFanLevel(this.mCarAirState.byRearFunStrength);
    }

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        Log.i(TAG, "setAirFanLevel: ");
        if (horizonSeekBar == null) {
            return;
        }
        if (level < 0) {
            level = 0;
        }
        if (level > 8) {
            level = 8;
        }
        if (level >= 8 || this.mCarAirState.bSmallAutoOn || this.mCarAirState.bFanAuto) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    private void setRearAirFanLevel(int level) {
        if (this.mCarAirView == null) {
            return;
        }
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbRearAirLevel);
        Log.i(TAG, "setRearAirFanLevel: ");
        if (horizonSeekBar == null) {
            return;
        }
        if (level < 0) {
            level = 0;
        }
        if (level > 8) {
            level = 8;
        }
        if (level >= 8) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan
    public void sendBroadcastCanKeyExtra(Context context, String action, int iExtraData) {
        if (context == null) {
            return;
        }
        if (this.mProvider.getRecordBoolean(SysProviderOpt.SYS_BT_LAUNCH_SOUND_KEY, false) && "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT".equals(action) && (iExtraData == 3 || iExtraData == 2 || iExtraData == 6)) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra("com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA", iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void sendBroadcastCanDataExtra(Context context, String action, String extra, int iExtraData) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra(extra, iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan
    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr = new byte[length];
        bArr[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr[i3]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            mApp.getEvtService().sendCanbusData(bArr2);
            mApp.setOutputData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    public void sendCarLightInfor(int lamp) {
        Log.i(TAG, "sendCarLightInfor:" + lamp);
        SendCmdLstToCanbus(new byte[]{-58, 2, -67, (byte) (lamp & 255)});
    }
}
