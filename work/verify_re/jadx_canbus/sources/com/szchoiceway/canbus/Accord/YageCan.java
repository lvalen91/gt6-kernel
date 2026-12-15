package com.szchoiceway.canbus.Accord;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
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
import android.widget.ImageButton;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Arrays;
import java.util.Calendar;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class YageCan extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_RADIO_INFO_CMD = -47;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 22;
    public static final byte CAN_ENGINE_SPEED_CMD = 113;
    public static final byte CAN_FUEL_AND_MILEAGE_CMD = 51;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 112;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 50;
    public static final byte CAN_VEHICLE_SET_ACK_CMD = -48;
    public static final byte CAN_VERSION_CMD_BNR = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    protected static final String TAG = "YageCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_DELAY_CHECK_CAN_DATA_EVT = 4149;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_CAN_WHEEL_CHECK_EVT = 4148;
    private static final int WHAT_SHOW_WND = 4099;
    final byte CAN_AIR_INFO_CMD_DAOJUN;
    final byte CAN_BACK_RADAR_INFO_CMD;
    final byte CAN_CUR_FUEL_AND_MILEAGE_CMD;
    final byte CAN_DOOR_LOCK_SET_STATUS_CMD;
    final byte CAN_HIS_FUEL_AND_MILEAGE_CMD;
    final byte CAN_LIGHT_SET_STATUS_CMD;
    final byte CAN_OUTSIDE_SET_STATUS_CMD;
    final byte CAN_REMOTE_SET_STATUS_CMD;
    final byte CAN_TRIP_SET_STATUS_CMD;
    final byte CAN_VEHICLE_DETAIL_STATUS_CMD;
    final byte CAN_VEHICLE_STATUS_CMD;
    final byte CAN_VERSION_CMD;
    private String[] StrAmList;
    private String[] StrFmList;
    private boolean bRightSighOn;
    int downUpState;
    int iCarSpeed;
    int iEngineSpeed;
    public int[] iRadarArray;
    private long mCurTick;
    private Handler mHandler;
    protected CanBusModule mModel;
    int mScreenHeight;
    int mScreenWidth;
    int mX;
    int mXpos;
    int mY;
    int mYpos;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public static stBenTianCarSetItem m_stBenTianCarSetItem = new stBenTianCarSetItem();
    public static stYouhaolichengInfoIdx1 m_stYouhaolichengInfoIdx1 = new stYouhaolichengInfoIdx1();
    public static stYouhaolichengInfoIdx2 m_stYouhaolichengInfoIdx2 = new stYouhaolichengInfoIdx2();
    public static stYageSetInfo m_stCarSetStatus = new stYageSetInfo();
    public static stYageRadioInfo m_stYageRadioInfo = new stYageRadioInfo();
    private static byte[] mAirData = new byte[9];
    private static byte[] mAirDataold = new byte[9];
    private static byte[] m_stBackRadarInfo = new byte[4];
    private static byte[] m_stHeadRadarInfo = new byte[4];
    private static byte[] m_stBackRadarInfoOld = null;
    private static byte[] m_stHeadRadarInfoOld = null;
    private static byte byBandBK = 0;
    public static boolean bInBackCarMode = false;
    public static boolean bInitFinish = false;

    public YageCan(Context context) {
        super(context);
        this.mModel = new CanBusModule();
        this.StrFmList = new String[]{"87.5 Mhz", "87.5 Mhz", "87.5 Mhz", "87.5 Mhz", "87.5 Mhz", "87.5 Mhz", "87.5 Mhz", "87.5 Mhz", "87.5 Mhz", "87.5 Mhz", "87.5 Mhz", "87.5 Mhz"};
        this.StrAmList = new String[]{"1062 Khz", "1062 Khz", "1062 Khz", "1062 Khz", "1062 Khz", "1062 Khz"};
        this.CAN_VEHICLE_STATUS_CMD = (byte) 17;
        this.CAN_VEHICLE_DETAIL_STATUS_CMD = (byte) 18;
        this.CAN_CUR_FUEL_AND_MILEAGE_CMD = (byte) 22;
        this.CAN_HIS_FUEL_AND_MILEAGE_CMD = (byte) 23;
        this.CAN_AIR_INFO_CMD_DAOJUN = (byte) 49;
        this.CAN_BACK_RADAR_INFO_CMD = (byte) 65;
        this.CAN_DOOR_LOCK_SET_STATUS_CMD = (byte) 101;
        this.CAN_REMOTE_SET_STATUS_CMD = (byte) 102;
        this.CAN_LIGHT_SET_STATUS_CMD = (byte) 103;
        this.CAN_OUTSIDE_SET_STATUS_CMD = (byte) 104;
        this.CAN_TRIP_SET_STATUS_CMD = (byte) 105;
        this.CAN_VERSION_CMD = (byte) -16;
        this.iRadarArray = new int[5];
        this.bRightSighOn = false;
        this.iCarSpeed = 0;
        this.iEngineSpeed = 0;
        this.mCurTick = 0L;
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Accord.YageCan.1
            /* JADX WARN: Code duplicated, block: B:49:0x012e  */
            /* JADX WARN: Code duplicated, block: B:52:0x0144  */
            /* JADX WARN: Code duplicated, block: B:53:0x014f  */
            /* JADX WARN: Code duplicated, block: B:55:0x015d  */
            /* JADX WARN: Code duplicated, block: B:57:0x0169  */
            /* JADX WARN: Code duplicated, block: B:58:0x0174  */
            /* JADX WARN: Code duplicated, block: B:60:0x0177  */
            /* JADX WARN: Code duplicated, block: B:62:0x0189  */
            /* JADX WARN: Code duplicated, block: B:77:? A[ADDED_TO_REGION, REMOVE, RETURN, SYNTHETIC] */
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                boolean z;
                int i = msg.what;
                if (i == 4096) {
                    YageCan.this.OnRefreshCanAirInfo();
                }
                if (i == 4099) {
                    YageCan.this.showCarAirWnd();
                    return;
                }
                boolean z2 = true;
                if (i == YageCan.WHAT_CAN_AIR_EVT) {
                    if ((YageCan.this.mCarAirState.mAirData[4] & 16) > 0) {
                        YageCan.this.mCarAirState.bRequestShowAirInfo = true;
                        return;
                    } else {
                        YageCan.this.mCarAirState.bRequestShowAirInfo = false;
                        YageCan.this.mHandler.sendEmptyMessageDelayed(YageCan.WHAT_HIDE_AIR_WND, 10L);
                        return;
                    }
                }
                if (i == YageCan.WHAT_CAN_RADAR_EVT) {
                    if (YageCan.m_stBackRadarInfoOld == null) {
                        byte[] unused = YageCan.m_stBackRadarInfoOld = new byte[YageCan.m_stBackRadarInfo.length];
                    } else {
                        if (Arrays.equals(YageCan.m_stBackRadarInfo, YageCan.m_stBackRadarInfoOld)) {
                            z = false;
                        } else if (YageCan.m_stBackRadarInfo.length != YageCan.m_stBackRadarInfoOld.length) {
                            byte[] unused2 = YageCan.m_stBackRadarInfoOld = new byte[YageCan.m_stBackRadarInfo.length];
                        }
                        if (z) {
                            ArrayCopyUtil.arraycopy(YageCan.m_stBackRadarInfo, 0, YageCan.m_stBackRadarInfoOld, 0, YageCan.m_stBackRadarInfo.length);
                        }
                        if (YageCan.m_stHeadRadarInfoOld == null) {
                            byte[] unused3 = YageCan.m_stHeadRadarInfoOld = new byte[YageCan.m_stHeadRadarInfo.length];
                        } else if (!Arrays.equals(YageCan.m_stHeadRadarInfo, YageCan.m_stHeadRadarInfoOld)) {
                            z2 = z;
                        } else if (YageCan.m_stHeadRadarInfo.length != YageCan.m_stHeadRadarInfoOld.length) {
                            byte[] unused4 = YageCan.m_stHeadRadarInfoOld = new byte[YageCan.m_stHeadRadarInfo.length];
                        }
                        if (z2) {
                            ArrayCopyUtil.arraycopy(YageCan.m_stHeadRadarInfo, 0, YageCan.m_stHeadRadarInfoOld, 0, YageCan.m_stHeadRadarInfo.length);
                        }
                        if (z2) {
                            YageCan.this.mHandler.sendEmptyMessageDelayed(YageCan.WHAT_HIDE_RADAR_WND, 3000L);
                            return;
                        }
                        return;
                    }
                    z = true;
                    if (z) {
                        ArrayCopyUtil.arraycopy(YageCan.m_stBackRadarInfo, 0, YageCan.m_stBackRadarInfoOld, 0, YageCan.m_stBackRadarInfo.length);
                    }
                    if (YageCan.m_stHeadRadarInfoOld == null) {
                        byte[] unused5 = YageCan.m_stHeadRadarInfoOld = new byte[YageCan.m_stHeadRadarInfo.length];
                    } else if (!Arrays.equals(YageCan.m_stHeadRadarInfo, YageCan.m_stHeadRadarInfoOld)) {
                        z2 = z;
                    } else if (YageCan.m_stHeadRadarInfo.length != YageCan.m_stHeadRadarInfoOld.length) {
                        byte[] unused6 = YageCan.m_stHeadRadarInfoOld = new byte[YageCan.m_stHeadRadarInfo.length];
                    }
                    if (z2) {
                        ArrayCopyUtil.arraycopy(YageCan.m_stHeadRadarInfo, 0, YageCan.m_stHeadRadarInfoOld, 0, YageCan.m_stHeadRadarInfo.length);
                    }
                    if (z2) {
                        YageCan.this.mHandler.sendEmptyMessageDelayed(YageCan.WHAT_HIDE_RADAR_WND, 3000L);
                        return;
                    }
                    return;
                }
                switch (i) {
                    case 4146:
                        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                        intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                        YageCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        YageCan.this.mHandler.removeMessages(4146);
                        break;
                    case YageCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                        if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                            try {
                                if (!BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    YageCan.this.sendQToCan((byte) 22, (byte) 0);
                                    YageCan.this.sendQToCan((byte) 113, (byte) 0);
                                    YageCan.this.sendSysRTCTimerToCan();
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }
                        if (YageCan.this.bFirstPowerOn) {
                            YageCan.this.bFirstPowerOn = false;
                            YageCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                            YageCan.this.sendQToCan((byte) 33, (byte) 0);
                            YageCan.this.sendQToCan((byte) 36, (byte) 0);
                            YageCan.this.sendQToCan((byte) 50, (byte) 0);
                            YageCan.this.sendQToCan((byte) 51, (byte) 0);
                        }
                        YageCan.this.mHandler.removeMessages(YageCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                        YageCan.this.mHandler.sendEmptyMessageDelayed(YageCan.WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
                        break;
                    case YageCan.WHAT_SEND_CAN_WHEEL_CHECK_EVT /* 4148 */:
                        if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    YageCan.this.sendQToCan((byte) 41, (byte) 0);
                                }
                            } catch (RemoteException e2) {
                                e2.printStackTrace();
                            }
                        }
                        YageCan.this.mHandler.removeMessages(YageCan.WHAT_SEND_CAN_WHEEL_CHECK_EVT);
                        YageCan.this.mHandler.sendEmptyMessageDelayed(YageCan.WHAT_SEND_CAN_WHEEL_CHECK_EVT, 300L);
                        break;
                }
            }
        };
        registerReceiver();
        startProcessCmdThread();
        initCarAirWnd();
        if (this.mCarType != 58) {
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_WHEEL_CHECK_EVT, 300L);
        }
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 2;
        iArr[2] = 30;
        iArr[3] = 60;
        iArr[4] = 110;
        Log.i(TAG, "***YageCan****");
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

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr = {2, 59, 11, 1};
        switch (v.getId()) {
            case R.id.btnAC /* -1609955064 */:
                bArr[2] = 2;
                if (this.mCarAirState.bAcOn) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = 1;
                }
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnACMax /* -1609955063 */:
                bArr[2] = 3;
                if (this.mCarAirState.bAcMax) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = 1;
                }
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnAuto /* -1609955031 */:
                bArr[2] = 4;
                if (this.mCarAirState.bSmallAutoOn) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = 1;
                }
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnCarInnerLoop /* -1609954992 */:
                bArr[2] = 7;
                if (this.mCarAirState.bOutCircleOn) {
                    bArr[3] = 1;
                } else {
                    bArr[3] = 0;
                }
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnDual /* -1609954843 */:
                bArr[2] = 15;
                if (this.mCarAirState.bDualOn) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = 1;
                }
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnFWndDefrost /* -1609954827 */:
                bArr[2] = 5;
                if (this.mCarAirState.bFunDirectHead) {
                    bArr[3] = -1;
                } else {
                    bArr[3] = -1;
                }
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnFWndMaxDefrost /* -1609954823 */:
                bArr[2] = 5;
                if (this.mCarAirState.bFunDirectHead) {
                    bArr[3] = -1;
                } else {
                    bArr[3] = -1;
                }
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnFanAdd /* -1609954818 */:
                Log.i(TAG, "btnFanAdd");
                bArr[2] = 11;
                bArr[3] = 1;
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnFanDown /* -1609954817 */:
                bArr[2] = 10;
                if (this.mCarAirState.bFunDirectFoot) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = 1;
                }
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnFanMid /* -1609954815 */:
                bArr[2] = 9;
                if (this.mCarAirState.bFunDirectLevel) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = 1;
                }
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnFanSub /* -1609954813 */:
                Log.i(TAG, "btnFanSub");
                bArr[2] = 11;
                bArr[3] = 2;
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnLeftAirAdd /* -1609954741 */:
                bArr[2] = 12;
                bArr[3] = 1;
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnLeftAirSub /* -1609954740 */:
                bArr[2] = 12;
                bArr[3] = 2;
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnPower /* -1609954624 */:
                bArr[2] = 1;
                if (this.mCarAirState.bAirOn) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = 1;
                }
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnRWnd /* -1609954545 */:
                bArr[2] = 6;
                if (this.mCarAirState.bRearOn) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = 1;
                }
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnRightAirAdd /* -1609954486 */:
                bArr[2] = 13;
                bArr[3] = 1;
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnRightAirSub /* -1609954485 */:
                bArr[2] = 13;
                bArr[3] = 2;
                SendCmdLstToCanbus_daojun(bArr);
                break;
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        byte[] bArr = {2, 59, 11, 1};
        switch (v.getId()) {
            case R.id.btnFanAdd /* -1609954818 */:
                Log.i(TAG, "btnFanAdd");
                bArr[2] = 11;
                bArr[3] = 1;
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnFanSub /* -1609954813 */:
                Log.i(TAG, "btnFanSub");
                bArr[2] = 11;
                bArr[3] = 2;
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnLeftAirAdd /* -1609954741 */:
                bArr[2] = 12;
                bArr[3] = 1;
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnLeftAirSub /* -1609954740 */:
                bArr[2] = 12;
                bArr[3] = 2;
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnRightAirAdd /* -1609954486 */:
                bArr[2] = 13;
                bArr[3] = 1;
                SendCmdLstToCanbus_daojun(bArr);
                break;
            case R.id.btnRightAirSub /* -1609954485 */:
                bArr[2] = 13;
                bArr[3] = 2;
                SendCmdLstToCanbus_daojun(bArr);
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
        this.mCarAirView = setCarAirWnd(R.layout.yage_activity_air_main);
        initView();
    }

    private void initView() {
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub};
        for (int i = 0; i < 16; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null && viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        for (int i2 = 0; i2 < 6; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null && viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    public void InitRadioStruct() {
        if (bInitFinish) {
            return;
        }
        stYageRadioInfo.PresetStationListHolder presetStationListHolder = new stYageRadioInfo.PresetStationListHolder();
        int i = 0;
        if (m_stYageRadioInfo.byBand == 16) {
            while (i < 6) {
                int i2 = i + 1;
                presetStationListHolder.mPresetNum = i2 + ".";
                presetStationListHolder.mPresetFrequency = this.StrAmList[i];
                mApp.addPresetStationRecord(presetStationListHolder);
                i = i2;
            }
        } else {
            while (i < 12) {
                int i3 = i + 1;
                presetStationListHolder.mPresetNum = i3 + ".";
                presetStationListHolder.mPresetFrequency = this.StrFmList[i];
                mApp.addPresetStationRecord(presetStationListHolder);
                i = i3;
            }
        }
        bInitFinish = true;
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

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_START_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_END_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    public class CanBusModule extends BroadcastReceiver {
        public CanBusModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_MSG_BACKCAR_START_EVT)) {
                YageCan.this.mHandler.sendEmptyMessageDelayed(YageCan.WHAT_HIDE_RADAR_WND, 5L);
                YageCan.bInBackCarMode = true;
                YageCan.this.mHandler.sendEmptyMessageDelayed(YageCan.WHAT_SEND_CAN_WHEEL_CHECK_EVT, 300L);
                Log.i(YageCan.TAG, "backcar start event......");
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_BACKCAR_END_EVT)) {
                Log.i(YageCan.TAG, "backcar end event......");
                YageCan.this.mHandler.sendEmptyMessageDelayed(YageCan.WHAT_HIDE_RADAR_WND, 5L);
                YageCan.bInBackCarMode = false;
                YageCan.this.mHandler.removeMessages(YageCan.WHAT_SEND_CAN_WHEEL_CHECK_EVT);
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                YageCan.this.SendVolInfo();
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(YageCan.TAG, "onReceive WHAT_SHOW_WND");
                YageCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                YageCan.this.mX = intent.getIntExtra("xx", 0);
                YageCan.this.mY = intent.getIntExtra("yy", 0);
                YageCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                YageCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                YageCan.this.downUpState = intent.getIntExtra("State", 0);
                Log.i(YageCan.TAG, "mX = " + YageCan.this.mX + ", mY = " + YageCan.this.mY);
                if ((YageCan.this.mAirSupplierID == 1 || YageCan.this.mAirSupplierID == 18) && BaseCan.mApp.getmCustomerType() == 13) {
                    YageCan yageCan = YageCan.this;
                    yageCan.mXpos = (int) (((((double) yageCan.mX) * 1.0d) / ((double) YageCan.this.mScreenWidth)) * 255.0d);
                    YageCan yageCan2 = YageCan.this;
                    yageCan2.mYpos = (int) (((((double) yageCan2.mY) * 1.0d) / ((double) YageCan.this.mScreenHeight)) * 255.0d);
                    YageCan yageCan3 = YageCan.this;
                    yageCan3.sendTouchPosTangDu(yageCan3.mXpos, YageCan.this.mYpos, YageCan.this.downUpState);
                }
            }
        }
    }

    public void sendTouchPosTangDu(int x, int y, int downUpState) {
        SendCmdLstToCanbus(new byte[]{-123, 3, (byte) (x & 255), (byte) (y & 255), (byte) (downUpState & 255)});
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr;
        Calendar calendar = Calendar.getInstance();
        if (this.mAirSupplierID == 18) {
            bArr = new byte[]{-58, 4, 80, 0, 0, 0};
            if (DateFormat.is24HourFormat(this.mContext)) {
                bArr[3] = (byte) calendar.get(11);
            } else {
                bArr[3] = (byte) (calendar.get(10) | 128);
            }
            bArr[4] = (byte) calendar.get(12);
            bArr[5] = (byte) calendar.get(13);
        } else {
            bArr = new byte[]{-119, 2, 0, 0};
            if (DateFormat.is24HourFormat(this.mContext)) {
                bArr[2] = (byte) calendar.get(11);
            } else {
                bArr[2] = (byte) (calendar.get(11) | 128);
            }
            bArr[3] = (byte) calendar.get(12);
        }
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendSysRTCTimerToCan ******");
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public void OnHandleCanVehicleStatusCmd_daojun(byte[] bydata) {
        int iBIT_ON;
        this.iCarSpeed = bydata[3] & 255;
        Log.i(TAG, "OnHandleCanVehicleStatusCmd_daojun: " + EventUtils.bytesToHexString(bydata));
        if (bydata[5] == 1) {
            iCAN_RECE_BUTTON_FLAG = 0;
            receive_can_key_time = 0;
            if (bydata[4] != 0) {
                iCanCar_button = bydata[4] & 255;
                iCAN_RECE_BUTTON_FLAG = 1;
            }
        } else if (bydata[5] == 0) {
            receive_can_key_time = 0;
            if (iCAN_RECE_BUTTON_FLAG == 1) {
                iCAN_RECE_BUTTON_FLAG = 0;
                if (iCanCar_button <= 255) {
                    if (iCanCar_button == 1) {
                        g_byKeyVal = 18;
                    } else if (iCanCar_button == 2) {
                        g_byKeyVal = 19;
                    } else if (iCanCar_button == 3) {
                        g_byKeyVal = 2;
                    } else if (iCanCar_button == 4) {
                        g_byKeyVal = 3;
                    } else if (iCanCar_button == 7) {
                        g_byKeyVal = 16;
                    } else if (iCanCar_button == 8) {
                        g_byKeyVal = 3;
                    } else if (iCanCar_button == 9) {
                        g_byKeyVal = 2;
                    } else if (iCanCar_button == 10) {
                        g_byKeyVal = 16;
                    } else if (iCanCar_button == 12) {
                        g_byKeyVal = EventUtils.CARTYPE_LEXUS_GX_14;
                    } else if (iCanCar_button == 23) {
                        g_byKeyVal = 9;
                    } else if (iCanCar_button == 24) {
                        g_byKeyVal = 6;
                    }
                    iCanCar_button = 0;
                }
            }
        } else if (bydata[5] == 2) {
            receive_can_key_time++;
            if (iCanCar_button == 1) {
                iCAN_RECE_BUTTON_FLAG = 0;
                g_byKeyVal = 18;
            } else if (iCanCar_button == 2) {
                iCAN_RECE_BUTTON_FLAG = 0;
                g_byKeyVal = 19;
            } else if (iCanCar_button == 7) {
                if (receive_can_key_time == 3) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                    g_byKeyVal = 17;
                }
            } else if (iCanCar_button == 3) {
                if (receive_can_key_time == 3) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                    g_byKeyVal = 7;
                }
            } else if (iCanCar_button == 4) {
                if (receive_can_key_time == 3) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                    g_byKeyVal = 8;
                }
            } else {
                g_byKeyVal = 0;
            }
        }
        if (iCAN_RECE_BUTTON_FLAG == 0 && g_byKeyVal != 0) {
            sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
            g_byKeyVal = 0;
        }
        m_iWheelTrackData = (bydata[7] & 255) | ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        int i = m_iWheelTrackData & 32767;
        if ((m_iWheelTrackData & 32768) > 0) {
            iBIT_ON = BIT_ON((SupportMenu.USER_MASK - m_iWheelTrackData) / 121, 7);
            Log.i(TAG, "==== iTrackTmp ==right=  " + iBIT_ON);
        } else {
            iBIT_ON = i / 121;
            Log.i(TAG, "==== iTrackTmp left===  " + iBIT_ON);
        }
        sendBroadcastCanDataExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
        int i2 = this.iEngineSpeed;
        byte[] bArr = {(byte) this.iCarSpeed, (byte) ((i2 << 8) & 255), (byte) (i2 & 255)};
        Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleCanVehicleDetailStatusCmd_daojun(byte[] bydata) {
        Log.i(TAG, "OnHandleCanVehicleDetailStatusCmd_daojun: " + EventUtils.bytesToHexString(bydata));
        mbyDoorData = bydata[4];
        if ((bydata[4] & 16) > 0) {
            mbyDoorData = (byte) BIT_ON(mbyDoorData, 4);
        } else {
            mbyDoorData = (byte) BIT_OFF(mbyDoorData, 4);
        }
        if ((bydata[4] & 32) > 0) {
            mbyDoorData = (byte) BIT_ON(mbyDoorData, 5);
        } else {
            mbyDoorData = (byte) BIT_OFF(mbyDoorData, 5);
        }
        if ((bydata[4] & 128) > 0) {
            mbyDoorData = (byte) BIT_ON(mbyDoorData, 7);
        } else {
            mbyDoorData = (byte) BIT_OFF(mbyDoorData, 7);
        }
        if ((bydata[4] & 64) > 0) {
            mbyDoorData = (byte) BIT_ON(mbyDoorData, 6);
        } else {
            mbyDoorData = (byte) BIT_OFF(mbyDoorData, 6);
        }
        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
        intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        if ((bydata[5] & 128) > 0) {
            Log.i(TAG, "TurnLight Right On: ");
        } else {
            Log.i(TAG, "TurnLight Right Off: ");
        }
        if (bydata[5] == 1) {
            bydata[5] = (byte) BIT_ON(bydata[5], 7);
        }
        if (bydata[5] == 2) {
            bydata[5] = (byte) BIT_ON(bydata[5], 6);
        }
        Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
        intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[5]);
        this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
        int i = ((bydata[9] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[10] & 255);
        byte[] bArr = {(byte) this.iCarSpeed, bydata[9], bydata[10]};
        this.iEngineSpeed = i;
        Intent intent3 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent3.putExtra("EventUtils.CAR_CAN_DATA", bArr);
        this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
    }

    public void OnHandleCanCurFuelAndMileageoCmd_daojun(byte[] bydata) {
        m_stYouhaolichengInfoIdx1.byJishiYouHao = bydata[2] & 255;
        m_stYouhaolichengInfoIdx1.iDangqianPinjunYouhao = ((bydata[3] & 255) * 256) + (bydata[4] & 255);
        m_stYouhaolichengInfoIdx1.iLishipingjunYouhao = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
        m_stYouhaolichengInfoIdx1.iPingjunYouhao = ((bydata[7] & 255) * 256) + (bydata[8] & 255);
        m_stYouhaolichengInfoIdx1.iTrip = ((bydata[9] & 255) * 65536) + ((bydata[10] & 255) * 256) + (bydata[11] & 255);
        m_stYouhaolichengInfoIdx1.iXuhangjuli = ((bydata[12] & 255) * 256) + (bydata[13] & 255);
        m_stYouhaolichengInfoIdx1.byJishiYouhaodanwei = 3 & bydata[14] & 255;
        m_stYouhaolichengInfoIdx1.byDangqianlishiYouhaodanwei = ((bydata[14] & 255) & 12) >> 2;
        m_stYouhaolichengInfoIdx1.byPingjunYouhaodanwei = ((bydata[14] & 255) & 48) >> 4;
        Log.i(TAG, "byDangqianlishiYouhaodanwei: Evt == " + m_stYouhaolichengInfoIdx1.byDangqianlishiYouhaodanwei);
        if ((bydata[14] & 64) > 0) {
            m_stYouhaolichengInfoIdx1.byTripDangwei = 1;
        } else {
            m_stYouhaolichengInfoIdx1.byTripDangwei = 0;
        }
        if ((bydata[14] & 128) > 0) {
            m_stYouhaolichengInfoIdx1.byXuhangDanwei = 1;
        } else {
            m_stYouhaolichengInfoIdx1.byXuhangDanwei = 0;
        }
        m_stYouhaolichengInfoIdx1.iYouhaoliangcheng = bydata[17] & 255;
        EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
    }

    public void OnHandleCanHisFuelAndMileageoCmd_daojun(byte[] bydata) {
        m_stYouhaolichengInfoIdx2.iFirstTripaRecord = ((bydata[2] & 255) * 256 * 256) + ((bydata[3] & 255) * 256) + (bydata[4] & 255);
        m_stYouhaolichengInfoIdx2.iFirstPingjunYouhaoVal = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
        m_stYouhaolichengInfoIdx2.iSecondTripaRecord = ((bydata[7] & 255) * 256 * 256) + ((bydata[8] & 255) * 256) + (bydata[9] & 255);
        m_stYouhaolichengInfoIdx2.iSecondtPingjunYouhaoVal = ((bydata[10] & 255) * 256) + (bydata[11] & 255);
        m_stYouhaolichengInfoIdx2.iThreeTripaRecord = ((bydata[12] & 255) * 256 * 256) + ((bydata[13] & 255) * 256) + (bydata[14] & 255);
        m_stYouhaolichengInfoIdx2.iThreetPingjunYouhaoVal = ((bydata[15] & 255) * 256) + (bydata[16] & 255);
        m_stYouhaolichengInfoIdx2.byJishiYouhaodanwei = 3 & bydata[17];
        m_stYouhaolichengInfoIdx2.byDangqianlishiYouhaodanwei = (12 & bydata[17]) >> 2;
        m_stYouhaolichengInfoIdx2.byPingjunYouhaodanwei = (bydata[17] & 192) >> 4;
        if ((bydata[17] & 64) > 0) {
            m_stYouhaolichengInfoIdx2.byTripDangwei = 1;
        } else {
            m_stYouhaolichengInfoIdx2.byTripDangwei = 0;
        }
        if ((bydata[17] & 128) > 0) {
            m_stYouhaolichengInfoIdx2.byXuhangDanwei = 1;
        } else {
            m_stYouhaolichengInfoIdx2.byXuhangDanwei = 0;
        }
        m_stYouhaolichengInfoIdx2.iYouhaoliangcheng = bydata[18] & 255;
        EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
    }

    public void OnHandleCanAirInfoCmd_daojun(byte[] bydata) {
        if ((bydata[2] & 64) > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
        }
        if ((bydata[2] & 8) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
        } else {
            this.mCarAirState.bSmallAutoOn = false;
        }
        if ((bydata[2] & 4) > 0) {
            this.mCarAirState.bDualOn = true;
        } else {
            this.mCarAirState.bDualOn = false;
        }
        if ((bydata[2] & 3) == 1) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = false;
        }
        Log.i(TAG, "mCarAirState.bAcOn == " + this.mCarAirState.bAcOn);
        if ((bydata[3] & 16) > 0) {
            this.mCarAirState.bOutCircleOn = true;
        } else {
            this.mCarAirState.bOutCircleOn = false;
        }
        Log.i(TAG, "mCarAirState.bOutCircleOn == " + this.mCarAirState.bOutCircleOn);
        if ((bydata[4] & 32) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = false;
        }
        switch (bydata[6] & 255) {
            case 2:
                this.mCarAirState.bMaxFrontOn = true;
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = false;
                break;
            case 3:
                this.mCarAirState.bMaxFrontOn = false;
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = true;
                break;
            case 4:
                this.mCarAirState.bMaxFrontOn = false;
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = true;
                break;
            case 5:
                this.mCarAirState.bMaxFrontOn = false;
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = true;
                break;
            case 6:
                this.mCarAirState.bMaxFrontOn = false;
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = false;
                break;
            case 7:
                this.mCarAirState.bMaxFrontOn = false;
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = false;
                break;
            case 8:
                this.mCarAirState.bMaxFrontOn = false;
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = false;
                break;
            case 10:
                this.mCarAirState.bMaxFrontOn = false;
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = false;
                break;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = false;
        }
        Log.i(TAG, "mCarAirState.bMaxFrontOn == " + this.mCarAirState.bMaxFrontOn);
        Log.i(TAG, "mCarAirState.bFunDirectHead == " + this.mCarAirState.bFunDirectHead);
        Log.i(TAG, "mCarAirState.bFunDirectLevel == " + this.mCarAirState.bFunDirectLevel);
        Log.i(TAG, "mCarAirState.bFunDirectFoot == " + this.mCarAirState.bFunDirectFoot);
        this.mCarAirState.byFunStrength = bydata[7] & 15;
        onSwitchCarAir(bydata[8] & 255, bydata[9] & 255);
        Log.i(TAG, "mCarAirState.byFunStrength == " + this.mCarAirState.byFunStrength);
        Log.i(TAG, "mCarAirState.m_byLeftTemp == " + this.mCarAirState.m_byLeftTemp);
        Log.i(TAG, "mCarAirState.m_byRighTemp == " + this.mCarAirState.m_byRighTemp);
        EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", CanUtils.YAGE_AIR_CLASS_NAME);
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleCanBackRadarInfoCmd_daojun(byte[] bydata) {
        Log.i(TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
        ArrayCopyUtil.arraycopy(bydata, 2, m_stBackRadarInfo, 0, 4);
        byte[] bArr = m_stBackRadarInfo;
        EventUtils.sendBroadcastRadar(this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, new byte[]{bydata[12], 0, 0, 0, 0, (byte) (bArr[0] * 22), (byte) (bArr[1] * 22), (byte) (bArr[2] * 22), (byte) (bArr[3] * 22)});
    }

    public void OnHandleCanDoorLockSetStatusCmd_daojun(byte[] bydata) {
        if ((bydata[3] & 64) > 0) {
            m_stCarSetStatus.byKeylesslockanswerback = 1;
        } else {
            m_stCarSetStatus.byKeylesslockanswerback = 0;
        }
        m_stCarSetStatus.bySecurityrelocktimer = (bydata[3] & 48) >> 4;
    }

    public void OnHandleCanRemoteSetStatusCmd_daojun(byte[] bydata) {
        if ((bydata[3] & 128) > 0) {
            m_stCarSetStatus.byKeylessaccessbeep = 1;
        } else {
            m_stCarSetStatus.byKeylessaccessbeep = 0;
        }
    }

    public void OnHandleCanLightSetStatusCmd_daojun(byte[] bydata) {
        m_stCarSetStatus.byHeadLightautoofftime = (bydata[3] & 12) >> 2;
        m_stCarSetStatus.byInteriorLightDimmingTime = bydata[3] & 3;
    }

    public void OnHandleCanOutsideSetStatusCmd_daojun(byte[] bydata) {
        m_stCarSetStatus.byAjustOutSideTemp = bydata[3] & 15;
    }

    public void OnHandleCanTirpSetStatusCmd_daojun(byte[] bydata) {
        m_stCarSetStatus.byTripBResetTiming = (bydata[3] & 192) >> 6;
        m_stCarSetStatus.byTripAResetTiming = (bydata[3] & 48) >> 4;
        if ((bydata[3] & 128) > 0) {
            m_stCarSetStatus.byFuelbacklight = 1;
        } else {
            m_stCarSetStatus.byFuelbacklight = 0;
        }
    }

    public void OnHandleCanVersionCmd(byte[] bydata) {
        String str = new String(bydata, 2, bydata.length - 4);
        Log.i(TAG, "strCanVer: " + str);
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            mApp.getEvtService().SetCanVer(str);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void OnHandleCanKeyCmd(byte[] bydata) {
        if (bydata[4] == 1) {
            iCAN_RECE_BUTTON_FLAG = 0;
            receive_can_key_time = 0;
            if (bydata[3] != 0) {
                iCanCar_button = bydata[3] & 255;
                Log.i(TAG, "iCanCar_button == " + iCanCar_button);
                iCAN_RECE_BUTTON_FLAG = 1;
            }
        } else if (bydata[4] == 0) {
            receive_can_key_time = 0;
            if (iCAN_RECE_BUTTON_FLAG == 1) {
                iCAN_RECE_BUTTON_FLAG = 0;
                if (iCanCar_button <= 255) {
                    if (iCanCar_button == 1) {
                        g_byKeyVal = 18;
                    } else if (iCanCar_button == 2) {
                        g_byKeyVal = 19;
                    } else if (iCanCar_button == 3) {
                        g_byKeyVal = 2;
                    } else if (iCanCar_button == 4) {
                        g_byKeyVal = 3;
                    } else if (iCanCar_button == 7) {
                        g_byKeyVal = 16;
                    } else if (iCanCar_button == 8) {
                        g_byKeyVal = 116;
                    } else if (iCanCar_button == 9) {
                        g_byKeyVal = 23;
                    } else if (iCanCar_button == 10) {
                        try {
                            if (mApp != null && mApp.getEvtService() != null) {
                                if (mApp.getEvtService().GetBTStatus() >= 4 || mApp.getCarPlayPhoneCallStatus()) {
                                    g_byKeyVal = 22;
                                } else {
                                    g_byKeyVal = 85;
                                }
                            }
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                    } else if (iCanCar_button == 11) {
                        if (SystemClock.elapsedRealtime() - this.mCurTick > 1000) {
                            EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.YAGE_CONSOLE_CLASS_NAME);
                            this.mCurTick = SystemClock.elapsedRealtime();
                        }
                        g_byKeyVal = 0;
                    } else if (iCanCar_button == 12 || iCanCar_button == 23) {
                        g_byKeyVal = 9;
                    } else if (iCanCar_button == 24) {
                        g_byKeyVal = 6;
                    }
                    iCanCar_button = 0;
                }
            }
        } else if (bydata[4] == 2) {
            receive_can_key_time++;
            if (iCanCar_button == 1) {
                iCAN_RECE_BUTTON_FLAG = 0;
                g_byKeyVal = 18;
            } else if (iCanCar_button == 2) {
                iCAN_RECE_BUTTON_FLAG = 0;
                g_byKeyVal = 19;
            } else if (iCanCar_button == 7) {
                if (receive_can_key_time == 3) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                    g_byKeyVal = 17;
                }
            } else if (iCanCar_button == 3) {
                if (receive_can_key_time == 3) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                    g_byKeyVal = 7;
                }
            } else if (iCanCar_button == 4) {
                if (receive_can_key_time == 3) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                    g_byKeyVal = 8;
                }
            } else {
                g_byKeyVal = 0;
            }
        }
        if (iCAN_RECE_BUTTON_FLAG != 0 || g_byKeyVal == 0) {
            return;
        }
        Log.i(TAG, "Can key Num == " + g_byKeyVal);
        sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
        g_byKeyVal = 0;
    }

    public void OnHandleCanAirCmd(byte[] bydata) {
        boolean z = true;
        if ((bydata[3] & 128) > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
        }
        if ((bydata[3] & 64) > 0) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = false;
        }
        if ((bydata[3] & 32) > 0) {
            this.mCarAirState.bOutCircleOn = true;
        } else {
            this.mCarAirState.bOutCircleOn = false;
        }
        if ((bydata[3] & 16) > 0) {
            this.mCarAirState.bBigAutoOn = true;
        } else {
            this.mCarAirState.bBigAutoOn = false;
        }
        if ((bydata[3] & 8) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
        } else {
            this.mCarAirState.bSmallAutoOn = false;
        }
        if ((bydata[3] & 4) > 0) {
            this.mCarAirState.bDualOn = true;
        } else {
            this.mCarAirState.bDualOn = false;
        }
        if ((bydata[3] & 2) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = false;
        }
        if ((bydata[4] & 128) > 0) {
            this.mCarAirState.bFunDirectHead = true;
        } else {
            this.mCarAirState.bFunDirectHead = false;
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bFunDirectLevel = true;
        } else {
            this.mCarAirState.bFunDirectLevel = false;
        }
        if ((bydata[4] & 32) > 0) {
            this.mCarAirState.bFunDirectFoot = true;
        } else {
            this.mCarAirState.bFunDirectFoot = false;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bRequestShowAirInfo = true;
        } else {
            this.mCarAirState.bRequestShowAirInfo = false;
        }
        this.mCarAirState.byFunStrength = bydata[4] & 15;
        if ((bydata[7] & 8) > 0) {
            this.mCarAirState.bAcMax = true;
        } else {
            this.mCarAirState.bAcMax = false;
        }
        if ((bydata[7] & 128) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = false;
        }
        this.mCarAirState.m_byTempUnit = bydata[7] & 1;
        onSwitchCarAir(bydata[5] & 255, bydata[6] & 255);
        ArrayCopyUtil.arraycopy(bydata, 0, mAirDataold, 0, 9);
        if (Arrays.equals(mAirData, mAirDataold)) {
            z = false;
        } else {
            ArrayCopyUtil.arraycopy(mAirDataold, 0, mAirData, 0, 9);
        }
        if (z) {
            this.mHandler.sendEmptyMessage(4099);
            this.mHandler.sendEmptyMessage(4096);
            Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
            intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc A[PHI: r12
      0x00cc: PHI (r12v23 java.lang.String) = (r12v15 java.lang.String), (r12v26 java.lang.String) binds: [B:36:0x00c9, B:28:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    public void onSwitchCarAir(int leftAirData, int rightAirData) {
        String string;
        String string2;
        String str = "";
        if (this.mCarAirState.m_byTempUnit == 0) {
            if (leftAirData == 0) {
                string = this.mContext.getString(R.string.lbl_lo);
            } else if (leftAirData == 255) {
                string = this.mContext.getString(R.string.lbl_hi);
            } else {
                string = (((double) leftAirData) * 0.5d) + "°C";
            }
            if (!this.mCarAirState.bAirOn) {
                string = "";
            }
        } else {
            if (leftAirData == 0) {
                string = this.mContext.getString(R.string.lbl_lo);
            } else if (leftAirData == 255) {
                string = this.mContext.getString(R.string.lbl_hi);
            } else {
                string = leftAirData + "°F";
            }
            if (!this.mCarAirState.bAirOn) {
                string = "";
            }
        }
        this.mCarAirState.m_byLeftTemp = string;
        if (this.mCarAirState.m_byTempUnit == 0) {
            if (rightAirData == 0) {
                string2 = this.mContext.getString(R.string.lbl_lo);
            } else if (rightAirData == 255) {
                string2 = this.mContext.getString(R.string.lbl_hi);
            } else {
                string2 = (((double) rightAirData) * 0.5d) + "°C";
            }
            if (this.mCarAirState.bAirOn) {
                str = string2;
            }
        } else {
            if (rightAirData == 0) {
                string2 = this.mContext.getString(R.string.lbl_lo);
            } else if (rightAirData == 255) {
                string2 = this.mContext.getString(R.string.lbl_hi);
            } else {
                string2 = rightAirData + "°F";
            }
            if (this.mCarAirState.bAirOn) {
                str = string2;
            }
        }
        this.mCarAirState.m_byRighTemp = str;
    }

    public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
        ArrayCopyUtil.arraycopy(bydata, 3, m_stBackRadarInfo, 0, 4);
        if (bydata[3] >= 0 && bydata[3] <= 4) {
            m_stBackRadarInfo[0] = (byte) this.iRadarArray[bydata[3]];
        }
        if (bydata[4] >= 0 && bydata[4] <= 4) {
            m_stBackRadarInfo[1] = (byte) this.iRadarArray[bydata[4]];
        }
        if (bydata[5] >= 0 && bydata[5] <= 4) {
            m_stBackRadarInfo[2] = (byte) this.iRadarArray[bydata[5]];
        }
        if (bydata[6] >= 0 && bydata[6] <= 4) {
            m_stBackRadarInfo[3] = (byte) this.iRadarArray[bydata[6]];
        }
        byte[] bArr = m_stHeadRadarInfo;
        byte[] bArr2 = m_stBackRadarInfo;
        byte[] bArr3 = {1, bArr[0], bArr[1], bArr[2], bArr[3], bArr2[0], bArr2[1], bArr2[2], bArr2[3]};
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            if (mApp.getEvtService().IsBackCarConneted()) {
                EventUtils.sendBroadcastRadar(this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr3);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
        ArrayCopyUtil.arraycopy(bydata, 3, m_stHeadRadarInfo, 0, 4);
        if (bydata[3] >= 0 && bydata[3] <= 4) {
            m_stHeadRadarInfo[0] = (byte) this.iRadarArray[bydata[3]];
        }
        if (bydata[4] >= 0 && bydata[4] <= 4) {
            m_stHeadRadarInfo[1] = (byte) this.iRadarArray[bydata[4]];
        }
        if (bydata[5] >= 0 && bydata[5] <= 4) {
            m_stHeadRadarInfo[2] = (byte) this.iRadarArray[bydata[5]];
        }
        if (bydata[6] >= 0 && bydata[6] <= 4) {
            m_stHeadRadarInfo[3] = (byte) this.iRadarArray[bydata[6]];
        }
        byte[] bArr = m_stHeadRadarInfo;
        byte[] bArr2 = m_stBackRadarInfo;
        byte[] bArr3 = {1, bArr[0], bArr[1], bArr[2], bArr[3], bArr2[0], bArr2[1], bArr2[2], bArr2[3]};
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            if (mApp.getEvtService().IsBackCarConneted()) {
                EventUtils.sendBroadcastRadar(this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr3);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void OnHandleCanWheelTrackCmd(byte[] bydata) {
        int iBIT_ON;
        m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        int i = m_iWheelTrackData & 32767;
        if ((m_iWheelTrackData & 32768) > 0) {
            iBIT_ON = BIT_ON((SupportMenu.USER_MASK - m_iWheelTrackData) / 121, 7);
            Log.i(TAG, "==== iTrackTmp ==right=  " + iBIT_ON);
        } else {
            iBIT_ON = i / 121;
            Log.i(TAG, "==== iTrackTmp left===  " + iBIT_ON);
        }
        sendBroadcastCanDataExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
    }

    public void OnHandleCanBasicStatusCmd(byte[] bydata) {
        mbyDoorData = bydata[3];
        Log.i(TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
        if (this.mCarType == 10) {
            if ((bydata[3] & 32) > 0) {
                mbyDoorData = (byte) BIT_ON(mbyDoorData, 4);
            } else {
                mbyDoorData = (byte) BIT_OFF(mbyDoorData, 4);
            }
            if ((bydata[3] & 16) > 0) {
                mbyDoorData = (byte) BIT_ON(mbyDoorData, 5);
            } else {
                mbyDoorData = (byte) BIT_OFF(mbyDoorData, 5);
            }
        } else if (this.mCarType == 9 || this.mCarType == 13) {
            if ((bydata[3] & 32) > 0) {
                mbyDoorData = (byte) BIT_ON(mbyDoorData, 4);
            } else {
                mbyDoorData = (byte) BIT_OFF(mbyDoorData, 4);
            }
            if ((bydata[3] & 16) > 0) {
                mbyDoorData = (byte) BIT_ON(mbyDoorData, 5);
            } else {
                mbyDoorData = (byte) BIT_OFF(mbyDoorData, 5);
            }
        }
        if ((bydata[3] & 64) > 0) {
            mbyDoorData = (byte) BIT_ON(mbyDoorData, 7);
        } else {
            mbyDoorData = (byte) BIT_OFF(mbyDoorData, 7);
        }
        if ((bydata[3] & 128) > 0) {
            mbyDoorData = (byte) BIT_ON(mbyDoorData, 6);
        } else {
            mbyDoorData = (byte) BIT_OFF(mbyDoorData, 6);
        }
        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
        intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        Log.i(TAG, "mbyDoorData: " + ((int) mbyDoorData));
    }

    public void OnHandleCanTurnLightCmd(byte[] bydata) {
        int i;
        Log.i(TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
        Log.i(TAG, "TurnLight Type: " + ((int) bydata[4]));
        int i2 = 128;
        if ((bydata[4] & 128) > 0) {
            Log.i(TAG, "TurnLight Right On: ");
            i = 128;
        } else {
            Log.i(TAG, "TurnLight Right Off: ");
            i = 0;
        }
        if ((bydata[4] & 64) > 0) {
            this.bRightSighOn = !this.bRightSighOn;
        } else {
            i2 = i;
        }
        Log.i(TAG, "iTmp Type: " + i2);
        Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
        intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i2);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
        this.iCarSpeed = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        Log.i(TAG, "****CarSpeed ****: " + this.iCarSpeed);
    }

    public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
        Log.i(TAG, "****CarEngine Speed ****: " + (((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[3] & 255)));
        byte[] bArr = {(byte) this.iCarSpeed, bydata[4], bydata[3]};
        Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    /* JADX WARN: Code duplicated, block: B:66:0x021b  */
    /* JADX WARN: Code duplicated, block: B:67:0x021e  */
    public void OnHandleCanCarRadioInfoCmd(byte[] bydata) {
        String str;
        String str2;
        m_stYageRadioInfo.byStationValid = bydata[3];
        if (byBandBK != bydata[4] && mApp != null) {
            mApp.ClearFreqRecord();
            mApp.ClearPresetStationRecord();
        }
        m_stYageRadioInfo.byBand = bydata[4];
        InitRadioStruct();
        m_stYageRadioInfo.iFrequency = ((bydata[6] & 255) << 8) | (bydata[5] & 255);
        int i = 0;
        if ((bydata[7] & 128) > 0) {
            m_stYageRadioInfo.bStereo = true;
        } else {
            m_stYageRadioInfo.bStereo = false;
        }
        if ((bydata[7] & 64) > 0) {
            m_stYageRadioInfo.bScanOrRefresh = true;
        } else {
            m_stYageRadioInfo.bScanOrRefresh = false;
        }
        if ((bydata[7] & 32) > 0) {
            m_stYageRadioInfo.bScan = true;
        } else {
            m_stYageRadioInfo.bScan = false;
        }
        if ((bydata[7] & 16) > 0) {
            m_stYageRadioInfo.bRefresh = true;
        } else {
            m_stYageRadioInfo.bRefresh = false;
        }
        m_stYageRadioInfo.iPresetStation = bydata[7] & 15;
        m_stYageRadioInfo.iCurrentStation = bydata[8] & 255;
        m_stYageRadioInfo.iTotalStation = bydata[9] & 255;
        if (m_stYageRadioInfo.byStationValid == 2) {
            stYageRadioInfo.FrequencyListHolder frequencyListHolder = new stYageRadioInfo.FrequencyListHolder();
            if (m_stYageRadioInfo.iFrequency != 0) {
                if (m_stYageRadioInfo.iCurrentStation == 0 && mApp != null) {
                    mApp.ClearFreqRecord();
                }
                frequencyListHolder.miCurrentNum = (m_stYageRadioInfo.iCurrentStation + 1) + ".";
                if (m_stYageRadioInfo.byBand == 0) {
                    frequencyListHolder.mFrequency = (((double) m_stYageRadioInfo.iFrequency) / 10.0d) + " MHz";
                } else if (m_stYageRadioInfo.byBand == 16) {
                    frequencyListHolder.mFrequency = m_stYageRadioInfo.iFrequency + " KHz";
                }
                if (mApp != null) {
                    mApp.addFreqRecord(frequencyListHolder);
                }
            }
        }
        if (m_stYageRadioInfo.byStationValid == 3) {
            stYageRadioInfo.PresetStationListHolder presetStationListHolder = new stYageRadioInfo.PresetStationListHolder();
            if (m_stYageRadioInfo.iFrequency != 0) {
                int i2 = m_stYageRadioInfo.iCurrentStation;
                presetStationListHolder.mPresetNum = (m_stYageRadioInfo.iCurrentStation + 1) + ".";
                if (m_stYageRadioInfo.byBand == 0) {
                    int i3 = m_stYageRadioInfo.iCurrentStation;
                    String[] strArr = this.StrFmList;
                    if (i3 < strArr.length) {
                        str2 = ".";
                        strArr[m_stYageRadioInfo.iCurrentStation] = (((double) m_stYageRadioInfo.iFrequency) / 10.0d) + " MHz";
                    } else {
                        str2 = ".";
                    }
                } else {
                    str2 = ".";
                    if (m_stYageRadioInfo.byBand == 16) {
                        int i4 = m_stYageRadioInfo.iCurrentStation;
                        String[] strArr2 = this.StrAmList;
                        if (i4 < strArr2.length) {
                            strArr2[m_stYageRadioInfo.iCurrentStation] = m_stYageRadioInfo.iFrequency + " KHz";
                        }
                    }
                }
                if (mApp == null) {
                    str = str2;
                } else if (m_stYageRadioInfo.byBand == 0) {
                    if (mApp.getPresetStationRecCount() == 12) {
                        str = str2;
                        presetStationListHolder.mPresetNum = (m_stYageRadioInfo.iCurrentStation + 1) + str;
                        presetStationListHolder.mPresetFrequency = this.StrFmList[m_stYageRadioInfo.iCurrentStation];
                        mApp.setElement(presetStationListHolder, m_stYageRadioInfo.iCurrentStation);
                    } else {
                        str = str2;
                    }
                } else {
                    str = str2;
                    if (m_stYageRadioInfo.byBand == 16) {
                        presetStationListHolder.mPresetNum = (m_stYageRadioInfo.iCurrentStation + 1) + str;
                        presetStationListHolder.mPresetFrequency = this.StrAmList[m_stYageRadioInfo.iCurrentStation];
                        mApp.setElement(presetStationListHolder, m_stYageRadioInfo.iCurrentStation);
                    }
                }
            } else {
                str = ".";
            }
        } else {
            str = ".";
        }
        if (byBandBK != bydata[4]) {
            if (mApp != null) {
                mApp.ClearFreqRecord();
                mApp.ClearPresetStationRecord();
            }
            byBandBK = bydata[4];
            byte[] bArr = {-112, 2, -47, 1};
            SendCmdLstToCanbus(bArr);
            bArr[3] = 2;
            SendCmdLstToCanbus(bArr);
            bArr[3] = 3;
            SendCmdLstToCanbus(bArr);
            if (m_stYageRadioInfo.byBand == 0) {
                stYageRadioInfo.PresetStationListHolder presetStationListHolder2 = new stYageRadioInfo.PresetStationListHolder();
                while (i < 12) {
                    int i5 = i + 1;
                    presetStationListHolder2.mPresetNum = i5 + str;
                    presetStationListHolder2.mPresetFrequency = this.StrFmList[i];
                    mApp.addPresetStationRecord(presetStationListHolder2);
                    i = i5;
                }
            } else if (m_stYageRadioInfo.byBand == 16) {
                stYageRadioInfo.PresetStationListHolder presetStationListHolder3 = new stYageRadioInfo.PresetStationListHolder();
                while (i < 6) {
                    int i6 = i + 1;
                    presetStationListHolder3.mPresetNum = i6 + str;
                    presetStationListHolder3.mPresetFrequency = this.StrAmList[i];
                    mApp.addPresetStationRecord(presetStationListHolder3);
                    i = i6;
                }
            }
        }
        EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
    }

    public void OnHandleCanFuelAndMileageCmd1(byte[] bydata) {
        Log.i(TAG, "OnHandleCanFuelAndMileageCmd1: " + EventUtils.bytesToHexString(bydata));
        m_stYouhaolichengInfoIdx1.byJishiYouHao = bydata[4] & 255;
        m_stYouhaolichengInfoIdx1.iDangqianPinjunYouhao = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
        m_stYouhaolichengInfoIdx1.iLishipingjunYouhao = ((bydata[7] & 255) * 256) + (bydata[8] & 255);
        m_stYouhaolichengInfoIdx1.iPingjunYouhao = ((bydata[9] & 255) * 256) + (bydata[10] & 255);
        m_stYouhaolichengInfoIdx1.iTrip = ((bydata[11] & 255) * 65536) + ((bydata[12] & 255) * 256) + (bydata[13] & 255);
        m_stYouhaolichengInfoIdx1.iXuhangjuli = ((bydata[14] & 255) * 256) + (bydata[15] & 255);
        m_stYouhaolichengInfoIdx1.byJishiYouhaodanwei = bydata[16] & 255 & 3;
        m_stYouhaolichengInfoIdx1.byDangqianlishiYouhaodanwei = (12 & (bydata[16] & 255)) >> 2;
        m_stYouhaolichengInfoIdx1.byPingjunYouhaodanwei = ((bydata[16] & 255) & 48) >> 4;
        Log.i(TAG, "byDangqianlishiYouhaodanwei: Evt == " + m_stYouhaolichengInfoIdx1.byDangqianlishiYouhaodanwei);
        if ((bydata[16] & 64) > 0) {
            m_stYouhaolichengInfoIdx1.byTripDangwei = 1;
        } else {
            m_stYouhaolichengInfoIdx1.byTripDangwei = 0;
        }
        if ((bydata[16] & 128) > 0) {
            m_stYouhaolichengInfoIdx1.byXuhangDanwei = 1;
        } else {
            m_stYouhaolichengInfoIdx1.byXuhangDanwei = 0;
        }
        m_stYouhaolichengInfoIdx1.iYouhaoliangcheng = bydata[17] & 255;
    }

    public void OnHandleCanFuelAndMileageCmd2(byte[] bydata) {
        Log.i(TAG, "OnHandleCanFuelAndMileageCmd2: " + EventUtils.bytesToHexString(bydata));
        m_stYouhaolichengInfoIdx2.iFirstTripaRecord = ((bydata[4] & 255) * 256 * 256) + ((bydata[5] & 255) * 256) + (bydata[6] & 255);
        m_stYouhaolichengInfoIdx2.iFirstPingjunYouhaoVal = ((bydata[7] & 255) * 256) + (bydata[8] & 255);
        m_stYouhaolichengInfoIdx2.iSecondTripaRecord = ((bydata[9] & 255) * 256 * 256) + ((bydata[10] & 255) * 256) + (bydata[11] & 255);
        m_stYouhaolichengInfoIdx2.iSecondtPingjunYouhaoVal = ((bydata[12] & 255) * 256) + (bydata[13] & 255);
        m_stYouhaolichengInfoIdx2.iThreeTripaRecord = ((bydata[14] & 255) * 256 * 256) + ((bydata[15] & 255) * 256) + (bydata[16] & 255);
        m_stYouhaolichengInfoIdx2.iThreetPingjunYouhaoVal = ((bydata[17] & 255) * 256) + (bydata[18] & 255);
        m_stYouhaolichengInfoIdx2.byJishiYouhaodanwei = bydata[19] & 3;
        m_stYouhaolichengInfoIdx2.byDangqianlishiYouhaodanwei = (12 & bydata[19]) >> 2;
        m_stYouhaolichengInfoIdx2.byPingjunYouhaodanwei = (bydata[19] & 192) >> 4;
        if ((bydata[19] & 64) > 0) {
            m_stYouhaolichengInfoIdx2.byTripDangwei = 1;
        } else {
            m_stYouhaolichengInfoIdx2.byTripDangwei = 0;
        }
        if ((bydata[19] & 128) > 0) {
            m_stYouhaolichengInfoIdx2.byXuhangDanwei = 1;
        } else {
            m_stYouhaolichengInfoIdx2.byXuhangDanwei = 0;
        }
        m_stYouhaolichengInfoIdx2.iYouhaoliangcheng = bydata[20] & 255;
    }

    public void OnHandleCanCarSetStatusCmd(byte[] lpCmdData) {
        Log.i(TAG, "OnHandleCanCarSetStatusCmd: " + EventUtils.bytesToHexString(lpCmdData));
        m_stCarSetStatus.byTripBResetTiming = (lpCmdData[3] & 192) >> 6;
        m_stCarSetStatus.byTripAResetTiming = (lpCmdData[3] & 48) >> 4;
        m_stCarSetStatus.byAjustOutSideTemp = lpCmdData[3] & 15;
        if ((lpCmdData[4] & 128) > 0) {
            m_stCarSetStatus.byFuelbacklight = 1;
        } else {
            m_stCarSetStatus.byFuelbacklight = 0;
        }
        m_stCarSetStatus.byAutolightSensitivity = (lpCmdData[4] & 112) >> 4;
        m_stCarSetStatus.byHeadLightautoofftime = (lpCmdData[4] & 12) >> 2;
        m_stCarSetStatus.byInteriorLightDimmingTime = lpCmdData[4] & 3;
        if ((lpCmdData[5] & 128) > 0) {
            m_stCarSetStatus.byKeylesslockanswerback = 1;
        } else {
            m_stCarSetStatus.byKeylesslockanswerback = 0;
        }
        if ((lpCmdData[5] & 64) > 0) {
            m_stCarSetStatus.byKeyandremoteunlockmode = 1;
        } else {
            m_stCarSetStatus.byKeyandremoteunlockmode = 0;
        }
        m_stCarSetStatus.bySecurityrelocktimer = (lpCmdData[5] & 48) >> 4;
        m_stCarSetStatus.byAutoDoorUnLockWith = (lpCmdData[5] & 12) >> 2;
        m_stCarSetStatus.byAutoDoorLockWith = lpCmdData[5] & 3;
        if ((lpCmdData[6] & 128) > 0) {
            m_stCarSetStatus.byKeylessaccessbeepvolume = 1;
        } else {
            m_stCarSetStatus.byKeylessaccessbeepvolume = 0;
        }
        Log.i(TAG, "m_stCarSetStatus.byKeylessaccessbeepvolume = " + m_stCarSetStatus.byKeylessaccessbeepvolume);
        if ((lpCmdData[6] & 64) > 0) {
            m_stCarSetStatus.byKeylessaccessbeep = 1;
        } else {
            m_stCarSetStatus.byKeylessaccessbeep = 0;
        }
        Log.i(TAG, "m_stCarSetStatus.byKeylessaccessbeep = " + m_stCarSetStatus.byKeylessaccessbeep);
        if ((lpCmdData[6] & 32) > 0) {
            m_stCarSetStatus.bRemoteStartSystemOnOff = true;
        } else {
            m_stCarSetStatus.bRemoteStartSystemOnOff = false;
        }
        if ((lpCmdData[6] & 16) > 0) {
            m_stCarSetStatus.bDoorUnlockMode = true;
        } else {
            m_stCarSetStatus.bDoorUnlockMode = false;
        }
        if ((lpCmdData[6] & 8) > 0) {
            m_stCarSetStatus.bKeylessAccessLightFlash = true;
        } else {
            m_stCarSetStatus.bKeylessAccessLightFlash = false;
        }
        m_stCarSetStatus.iAutoInteriorIlluminationSensitivity = lpCmdData[6] & 7;
        m_stCarSetStatus.iAdjustAlarmVolume = (lpCmdData[7] & 192) >> 6;
        if ((lpCmdData[7] & 32) > 0) {
            m_stCarSetStatus.bFuelEfficiencyBacklight = true;
        } else {
            m_stCarSetStatus.bFuelEfficiencyBacklight = false;
        }
        if ((lpCmdData[7] & 16) > 0) {
            m_stCarSetStatus.bNewMessageNotifications = true;
        } else {
            m_stCarSetStatus.bNewMessageNotifications = false;
        }
        if ((lpCmdData[7] & 8) > 0) {
            m_stCarSetStatus.bSpeedDistanceUnits = true;
        } else {
            m_stCarSetStatus.bSpeedDistanceUnits = false;
        }
        if ((lpCmdData[7] & 4) > 0) {
            m_stCarSetStatus.bTachometor = true;
        } else {
            m_stCarSetStatus.bTachometor = false;
        }
        if ((lpCmdData[7] & 2) > 0) {
            m_stCarSetStatus.bWalkAwayAutoLock = true;
        } else {
            m_stCarSetStatus.bWalkAwayAutoLock = false;
        }
        if ((lpCmdData[7] & 1) > 0) {
            m_stCarSetStatus.bAutoHeadlightOnWithWiperOn = true;
        } else {
            m_stCarSetStatus.bAutoHeadlightOnWithWiperOn = false;
        }
        if ((lpCmdData[8] & 128) > 0) {
            m_stCarSetStatus.bVolumeVoiceAlarmSystem = true;
        } else {
            m_stCarSetStatus.bVolumeVoiceAlarmSystem = false;
        }
        if ((lpCmdData[8] & 64) > 0) {
            m_stCarSetStatus.bEnergySavingAutomaticStart = true;
        } else {
            m_stCarSetStatus.bEnergySavingAutomaticStart = false;
        }
        if ((lpCmdData[8] & 32) > 0) {
            m_stCarSetStatus.bACCFrontAscertainTone = true;
        } else {
            m_stCarSetStatus.bACCFrontAscertainTone = false;
        }
        if ((lpCmdData[8] & 16) > 0) {
            m_stCarSetStatus.bPauseLKASTone = true;
        } else {
            m_stCarSetStatus.bPauseLKASTone = false;
        }
        m_stCarSetStatus.iSetFrontWarningDistance = (lpCmdData[8] & 12) >> 2;
        m_stCarSetStatus.iMinorLaneSystemSettings = 3 & lpCmdData[8];
        if ((lpCmdData[9] & 128) > 0) {
            m_stCarSetStatus.Speedtips = true;
        } else {
            m_stCarSetStatus.Speedtips = false;
        }
        if (this.mAirSupplierID == 18 && lpCmdData.length > 11) {
            if ((lpCmdData[9] & 64) > 0) {
                m_stCarSetStatus.bReversetone = true;
            } else {
                m_stCarSetStatus.bReversetone = false;
            }
            if ((lpCmdData[9] & 8) > 0) {
                m_stCarSetStatus.bDrivestyle = true;
            } else {
                m_stCarSetStatus.bDrivestyle = false;
            }
            if ((lpCmdData[9] & 2) > 0) {
                m_stCarSetStatus.bHeadUpWarning = true;
            } else {
                m_stCarSetStatus.bHeadUpWarning = false;
            }
            if ((lpCmdData[9] & 1) > 0) {
                m_stCarSetStatus.bTrafficSignRecognitionSystem = true;
            } else {
                m_stCarSetStatus.bTrafficSignRecognitionSystem = false;
            }
            m_stCarSetStatus.iDriverAttentionMonitor = (lpCmdData[10] & 192) >> 6;
            if ((lpCmdData[10] & 8) > 0) {
                m_stCarSetStatus.bReverseStorageMode = true;
            } else {
                m_stCarSetStatus.bReverseStorageMode = false;
            }
            if ((lpCmdData[10] & 4) > 0) {
                m_stCarSetStatus.bFrontViewAfterBackCarExit = true;
            } else {
                m_stCarSetStatus.bFrontViewAfterBackCarExit = false;
            }
            if ((lpCmdData[10] & 2) > 0) {
                m_stCarSetStatus.bLaneKeepAssistSystemTemporarilyStopped = true;
            } else {
                m_stCarSetStatus.bLaneKeepAssistSystemTemporarilyStopped = false;
            }
            if ((lpCmdData[10] & 1) > 0) {
                m_stCarSetStatus.bMoveUpdownSeatPosition = true;
            } else {
                m_stCarSetStatus.bMoveUpdownSeatPosition = false;
            }
            m_stCarSetStatus.iLaneDeviationsuppressionSystem = (lpCmdData[11] & 192) >> 6;
            if ((lpCmdData[11] & 32) > 0) {
                m_stCarSetStatus.bSmartEntrytoneVolume = true;
            } else {
                m_stCarSetStatus.bSmartEntrytoneVolume = false;
            }
            if ((lpCmdData[11] & 16) > 0) {
                m_stCarSetStatus.bSmartEntrytone = true;
            } else {
                m_stCarSetStatus.bSmartEntrytone = false;
            }
        }
        EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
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

    public static stYageRadioInfo GetstYageRadioInfo() {
        return m_stYageRadioInfo;
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Accord.YageCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    YageCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Accord.YageCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                YageCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            YageCan.this.SendAck();
                            try {
                                Log.i(YageCan.TAG, "***processCmd processCmd****: ");
                                if (YageCan.this.mCarType == 58) {
                                    processCmd_daoJun(bArr);
                                } else {
                                    processCmd(bArr);
                                }
                            } catch (Exception e) {
                                Log.i(YageCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd_daoJun(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -16) {
                                YageCan.this.OnHandleCanVersionCmd(bydata);
                            }
                            if (b == 49) {
                                YageCan.this.OnHandleCanAirInfoCmd_daojun(bydata);
                                return;
                            }
                            if (b == 65) {
                                YageCan.this.OnHandleCanBackRadarInfoCmd_daojun(bydata);
                                return;
                            }
                            if (b == 17) {
                                YageCan.this.OnHandleCanVehicleStatusCmd_daojun(bydata);
                                return;
                            }
                            if (b == 18) {
                                YageCan.this.OnHandleCanVehicleDetailStatusCmd_daojun(bydata);
                                return;
                            }
                            if (b == 22) {
                                YageCan.this.OnHandleCanCurFuelAndMileageoCmd_daojun(bydata);
                                return;
                            }
                            if (b == 23) {
                                YageCan.this.OnHandleCanHisFuelAndMileageoCmd_daojun(bydata);
                                return;
                            }
                            switch (b) {
                                case 101:
                                    YageCan.this.OnHandleCanDoorLockSetStatusCmd_daojun(bydata);
                                    break;
                                case 102:
                                    YageCan.this.OnHandleCanRemoteSetStatusCmd_daojun(bydata);
                                    break;
                                case 103:
                                    YageCan.this.OnHandleCanLightSetStatusCmd_daojun(bydata);
                                    break;
                                case 104:
                                    YageCan.this.OnHandleCanOutsideSetStatusCmd_daojun(bydata);
                                    break;
                                case 105:
                                    YageCan.this.OnHandleCanTirpSetStatusCmd_daojun(bydata);
                                    break;
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -47) {
                                YageCan.this.OnHandleCanCarRadioInfoCmd(bydata);
                                return;
                            }
                            if (b == 22) {
                                YageCan.this.OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                YageCan.this.OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                YageCan.this.OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 50) {
                                YageCan.this.OnHandleCanCarSetStatusCmd(bydata);
                                return;
                            }
                            if (b == 51) {
                                Log.i(YageCan.TAG, "CAN_FUEL_AND_MILEAGE_CMD: " + EventUtils.bytesToHexString(bydata));
                                if (bydata[3] == 1) {
                                    YageCan.this.OnHandleCanFuelAndMileageCmd1(bydata);
                                } else if (bydata[3] == 2) {
                                    YageCan.this.OnHandleCanFuelAndMileageCmd2(bydata);
                                }
                                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                                return;
                            }
                            if (b == 112) {
                                YageCan.this.OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b != 113) {
                                switch (b) {
                                    case 32:
                                        YageCan.this.OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        YageCan.this.OnHandleCanAirCmd(bydata);
                                        break;
                                    case 34:
                                        YageCan.this.OnHandleCanBackRadarInfoCmd(bydata);
                                        break;
                                    case 35:
                                        YageCan.this.OnHandleCanFrontRadarInfoCmd(bydata);
                                        break;
                                    case 36:
                                        YageCan.this.OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            YageCan.this.OnHandleCanEngineSpeedCmd(bydata);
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
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = {13, 8, 0};
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 1);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendCmdLstToCanbus_daojun(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 3;
        byte[] bArr = new byte[length];
        bArr[0] = 90;
        bArr[1] = EventUtils.CMD_CANBUS_ALL_ADD;
        for (int i = 0; i < czData.length; i++) {
            bArr[i + 2] = czData[i];
        }
        byte b = 0;
        for (int i2 = 2; i2 < czData.length + 2; i2++) {
            b = (byte) (b + bArr[i2]);
        }
        bArr[czData.length + 2] = (byte) ((b - 1) & 255);
        Log.i(TAG, "SendCmdLstToCanbus_daojun: " + EventUtils.bytesToHexString(bArr));
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private void setVWAirFanLvl(int level) {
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

    /* JADX INFO: Access modifiers changed from: private */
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
        setVWAirFanLvl(this.mCarAirState.byFunStrength);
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
        boolean z2 = true;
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
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
    }
}
