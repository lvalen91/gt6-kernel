package com.szchoiceway.canbus.FordCanbus;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.DaZhong.Golf7CanService;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class LuZhengFordMaxCan extends BaseCanNew {
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_BOCHE_INFO_CMD = 37;
    public static final byte CAN_CAR_AIR_INFO_CMD = 33;
    public static final byte CAN_CAR_MODE_INFO_CMD = 64;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_SPEED_ENGINE_INFO_CMD = 53;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 38;
    private static final String TAG = "LuZhengFordMaxCan";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_REQUEST_SPEED_ENGINH_INFO_EVT = 4232;
    private static final int WHAT_REQUEST_SPEED_INFO_EVT = 4240;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static int mCurLamp;
    private boolean bSimple360Switch;
    private int iLeftTempVal;
    int iOutsideTmpBK;
    public int[] iRadarArray;
    private int iRightTempVal;
    private boolean mBoCheState;
    private Handler mHandler;
    private boolean mIsManualAir;
    private boolean mLeftLightOn;
    private boolean mRightLightOn;
    private boolean mShowRearAir;
    private boolean mVWAirkeyState;
    public int m_byRearLeftTemp;
    private View mlytHighLanderRearAir;
    byte oldByte7;
    private String outsideTempOld;
    private static byte[] mAirDataold = new byte[12];
    private static byte[] mAirData = new byte[12];
    private static byte[] mSeatData = new byte[14];
    public static com.szchoiceway.canbus.FengTian.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FengTian.stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_ford_s_max;
    }

    public LuZhengFordMaxCan(Context context) {
        super(context);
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
        this.iRadarArray = new int[5];
        this.iOutsideTmpBK = 0;
        this.mBoCheState = false;
        this.oldByte7 = (byte) -1;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.LuZhengFordMaxCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    LuZhengFordMaxCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    LuZhengFordMaxCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != LuZhengFordMaxCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                    try {
                        if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                            LuZhengFordMaxCan.this.sendQToCan((byte) 38, (byte) 0);
                            LuZhengFordMaxCan.this.mHandler.removeMessages(LuZhengFordMaxCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                            LuZhengFordMaxCan.this.mHandler.sendEmptyMessageDelayed(LuZhengFordMaxCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                        }
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                if (LuZhengFordMaxCan.this.bFirstPowerOn) {
                    LuZhengFordMaxCan.this.bFirstPowerOn = false;
                    LuZhengFordMaxCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    LuZhengFordMaxCan.this.sendQToCan((byte) 53, (byte) 0);
                    LuZhengFordMaxCan.this.sendQToCan((byte) 33, (byte) 0);
                    LuZhengFordMaxCan.this.sendQToCan((byte) 34, (byte) 0);
                    LuZhengFordMaxCan.this.sendQToCan((byte) 35, (byte) 0);
                    LuZhengFordMaxCan.this.sendQToCan((byte) 48, (byte) 0);
                }
            }
        };
        this.mVWAirkeyState = true;
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 30;
        iArr[2] = 60;
        iArr[3] = 90;
        iArr[4] = 110;
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_ENGINH_INFO_EVT, 800L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_INFO_EVT, 800L);
        Log.i(TAG, "***LuZhengFordMaxCan****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.unregisterReceiver();
        }
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void processCmd(byte[] byData) {
        try {
            if (this.mProcessHandler != null) {
                this.mProcessHandler.sendMessage(this.mProcessHandler.obtainMessage(0, byData));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte[] bArr = {Golf7CanService.CAN_GOLF7_TIMER_INFO, 4, 0, 0, 0, 0};
            if (((byte) mApp.getEvtService().getRadioBand()) <= 2) {
                bArr[2] = 0;
                bArr[3] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[4] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[5] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            } else {
                bArr[2] = 16;
                bArr[3] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[4] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[5] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            }
            SendCmdLstToCanbus(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendMediaInfoToCan() {
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            int validMode = mApp.getEvtService().getValidMode();
            if (validMode == 11 || validMode == 10) {
                int validCurFolder = mApp.getEvtService().getValidCurFolder() + 1;
                int validCurTrack = mApp.getEvtService().getValidCurTrack() + 1;
                int validTotTrack = mApp.getEvtService().getValidTotTrack();
                int secFromPosition = getSecFromPosition(mApp.getEvtService().getValidCurTime());
                int minFromPosition = getMinFromPosition(mApp.getEvtService().getValidCurTime());
                getHourFromPosition(mApp.getEvtService().getValidCurTime());
                byte[] bArr = {-61, 6, 0, 0, 0, 0, 0, 0};
                bArr[2] = (byte) (((byte) validCurFolder) & 255);
                bArr[3] = (byte) (validCurTrack & 255);
                bArr[4] = (byte) (((byte) validTotTrack) & 255);
                bArr[5] = (byte) ((validTotTrack >> 8) & 255);
                bArr[6] = (byte) minFromPosition;
                bArr[7] = (byte) secFromPosition;
                SendCmdLstToCanbus(bArr);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendVolInfoToCan() {
        byte mainVolval;
        boolean z;
        byte b = 0;
        boolean zIsMuteOn = false;
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                z = false;
            } else {
                mainVolval = mApp.getEvtService().getMainVolval();
                try {
                    zIsMuteOn = mApp.getEvtService().IsMuteOn();
                } catch (RemoteException e) {
                    e = e;
                    e.printStackTrace();
                }
                byte b2 = mainVolval;
                z = zIsMuteOn;
                b = b2;
            }
        } catch (RemoteException e2) {
            e = e2;
            mainVolval = 0;
        }
        if (b > 30) {
            b = 30;
        }
        byte[] bArr = {-60, 1, 0};
        if (z) {
            bArr[2] = (byte) BIT_ON(b, 7);
        } else {
            bArr[2] = b;
        }
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendModeInfoToCan() {
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            int validMode = mApp.getEvtService().getValidMode();
            Log.i(TAG, "****iValidMode**** == " + validMode);
            SendModeInfo(validMode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {-64, 2, 0, 0};
        if (iMode == 1) {
            bArr[2] = 1;
            bArr[3] = 1;
        } else if (iMode != 40) {
            bArr[2] = 7;
            bArr[3] = 48;
        } else {
            bArr[2] = 7;
            bArr[3] = 48;
        }
        SendCmdLstToCanbus(bArr);
        SendRadioInfo(iMode);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendSysRTCTimerToCan() {
        byte[] bArr = {-58, 6, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        bArr[2] = (byte) ((i <= 2000 ? 0 : i - 2000) & 255);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        bArr[5] = (byte) calendar.get(11);
        bArr[6] = (byte) calendar.get(12);
        if (bArr[6] != this.oldByte7) {
            SendCmdLstToCanbus(bArr);
            this.oldByte7 = bArr[6];
        }
    }

    public void sendQToCan(byte byItem, byte byItemArgument) {
        byte[] bArr = {-112, 2, 51, 0};
        bArr[2] = byItem;
        bArr[3] = byItemArgument;
        SendCmdLstToCanbus(bArr);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FordCanbus.LuZhengFordMaxCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    LuZhengFordMaxCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.LuZhengFordMaxCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                LuZhengFordMaxCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(LuZhengFordMaxCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 53) {
                                OnHandleCanSpeedEngineInfoCmd(bydata);
                                return;
                            }
                            if (b != 64) {
                                switch (b) {
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        OnHandleCanAirInfoCmd(bydata);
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
                                        OnHandleCanBoCheInfoCmd(bydata);
                                        break;
                                    case 38:
                                        OnHandleCanWheelTrackCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanModeInfoCmd(bydata);
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(LuZhengFordMaxCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & SupportMenu.USER_MASK;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = (SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData) / EventUtils.CARTYPE_Siyu2016_MID;
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON(i / EventUtils.CARTYPE_Siyu2016_MID, 7);
                            }
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    BaseCanNew.sendBroadcastCanDataExtra(LuZhengFordMaxCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanSpeedEngineInfoCmd(byte[] bydata) {
                            Log.i(LuZhengFordMaxCan.TAG, "OnHandleCanSpeedEngineInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 9) {
                                return;
                            }
                            LuZhengFordMaxCan.this.iCarSpeed = bydata[4] & 255;
                            LuZhengFordMaxCan.this.byEngineSpeedH = bydata[7];
                            LuZhengFordMaxCan.this.byEngineSpeedL = bydata[8];
                            byte[] bArr = {(byte) LuZhengFordMaxCan.this.iCarSpeed, LuZhengFordMaxCan.this.byEngineSpeedH, LuZhengFordMaxCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            LuZhengFordMaxCan.this.mContext.sendBroadcast(intent);
                        }

                        public void OnHandleCanAirInfoCmd(byte[] bydata) {
                            Log.i(LuZhengFordMaxCan.TAG, "OnHandleCanAirInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            LuZhengFordMaxCan.this.mCarAirState.bAirOn = (bydata[3] & 128) > 0;
                            LuZhengFordMaxCan.this.mCarAirState.bAcOn = (bydata[3] & 64) > 0;
                            LuZhengFordMaxCan.this.mCarAirState.bOutCircleOn = (bydata[3] & 32) > 0;
                            LuZhengFordMaxCan.this.mCarAirState.bSmallAutoOn = (8 & bydata[3]) > 0;
                            LuZhengFordMaxCan.this.mCarAirState.bDualOn = (bydata[3] & 4) > 0;
                            LuZhengFordMaxCan.this.mCarAirState.bMaxFrontOn = (bydata[3] & 2) > 0;
                            LuZhengFordMaxCan.this.mCarAirState.bFunDirectHead = (bydata[4] & 128) > 0;
                            LuZhengFordMaxCan.this.mCarAirState.bFunDirectLevel = (bydata[4] & 64) > 0;
                            LuZhengFordMaxCan.this.mCarAirState.bFunDirectFoot = (bydata[4] & 32) > 0;
                            LuZhengFordMaxCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            switchAirTemp(bydata[5] & 255, bydata[6] & 255, 0, 0);
                            boolean z = false;
                            for (int i = 0; i < 7; i++) {
                                if (bydata[i] != LuZhengFordMaxCan.mAirDataold[i]) {
                                    z = true;
                                }
                                LuZhengFordMaxCan.mAirDataold[i] = bydata[i];
                            }
                            if (z) {
                                LuZhengFordMaxCan.this.mBaseHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, LuZhengFordMaxCan.this.mCarAirState);
                                LuZhengFordMaxCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String string;
                            String string2;
                            if (leftTemp == 31) {
                                string = LuZhengFordMaxCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 57) {
                                string = LuZhengFordMaxCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (leftTemp < 32 || leftTemp > 56) ? "" : (((double) leftTemp) * 0.5d) + "°C";
                            }
                            if (!LuZhengFordMaxCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            LuZhengFordMaxCan.this.mCarAirState.m_byLeftTemp = string;
                            if (rightTemp == 31) {
                                string2 = LuZhengFordMaxCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 57) {
                                string2 = LuZhengFordMaxCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = (rightTemp < 32 || rightTemp > 56) ? "" : (((double) rightTemp) * 0.5d) + "°C";
                            }
                            LuZhengFordMaxCan.this.mCarAirState.m_byRighTemp = LuZhengFordMaxCan.this.mCarAirState.bAirOn ? string2 : "";
                        }

                        public void OnHandleCanBoCheInfoCmd(byte[] bydata) {
                            Log.i(LuZhengFordMaxCan.TAG, "OnHandleCanBoCheInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            LuZhengFordMaxCan.this.mBoCheState = (bydata[3] & 2) > 0;
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (LuZhengFordMaxCan.this.mBoCheState || BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    return;
                                }
                                EventUtils.sendBroadcastRadar(LuZhengFordMaxCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, new byte[]{1, -96, -96, -96, -96, -96, -96, -96, -96});
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanModeInfoCmd(byte[] bydata) {
                            Log.i(LuZhengFordMaxCan.TAG, "OnHandleCanModeInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[3] & 255;
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                int validMode = BaseCanNew.mApp.getEvtService().getValidMode();
                                if (i == 0) {
                                    if (validMode != EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                                        Intent intent = new Intent(EventUtils.ACTION_CHANGE_MODE_EVENT);
                                        intent.putExtra(EventUtils.ACTION_MODE_DATA, EventUtils.eSrcMode.SRC_RADIO.getIntValue());
                                        LuZhengFordMaxCan.this.mContext.sendBroadcast(intent);
                                    }
                                } else if (i == 2 && validMode != EventUtils.eSrcMode.SRC_AUX.getIntValue()) {
                                    Intent intent2 = new Intent(EventUtils.ACTION_CHANGE_MODE_EVENT);
                                    intent2.putExtra(EventUtils.ACTION_MODE_DATA, EventUtils.eSrcMode.SRC_AUX.getIntValue());
                                    LuZhengFordMaxCan.this.mContext.sendBroadcast(intent2);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(LuZhengFordMaxCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 7) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0) {
                                    BaseCanNew.m_stBackRadarInfo[i] = -96;
                                } else {
                                    BaseCanNew.m_stBackRadarInfo[i] = (byte) (b * 5);
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (LuZhengFordMaxCan.this.mBoCheState || BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(LuZhengFordMaxCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(LuZhengFordMaxCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 7) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0) {
                                    BaseCanNew.m_stHeadRadarInfo[i] = -96;
                                } else {
                                    BaseCanNew.m_stHeadRadarInfo[i] = (byte) (b * 5);
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (LuZhengFordMaxCan.this.mBoCheState || BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(LuZhengFordMaxCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(LuZhengFordMaxCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(LuZhengFordMaxCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCanNew.receive_can_key_time = 0;
                                if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCanNew.iCanCar_button <= 255) {
                                        if (BaseCanNew.iCanCar_button == 1) {
                                            BaseCanNew.g_byKeyVal = 18;
                                        } else if (BaseCanNew.iCanCar_button == 2) {
                                            BaseCanNew.g_byKeyVal = 19;
                                        } else if (BaseCanNew.iCanCar_button == 3) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 11) {
                                            if (LuZhengFordMaxCan.this.isLunarSetting()) {
                                                BaseCanNew.g_byKeyVal = 116;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 17;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCanNew.receive_can_key_time++;
                                if (BaseCanNew.iCanCar_button == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 18;
                                } else if (BaseCanNew.iCanCar_button == 2) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 19;
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(LuZhengFordMaxCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                LuZhengFordMaxCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(LuZhengFordMaxCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 4) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2);
                            }
                            if ((bydata[3] & 8) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3);
                            }
                            if ((bydata[3] & 32) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4);
                            }
                            if ((bydata[3] & 16) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5);
                            }
                            if ((bydata[3] & 128) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6);
                            }
                            if ((bydata[3] & 64) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                LuZhengFordMaxCan.this.mContext.sendBroadcast(intent);
                            }
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            Log.i(LuZhengFordMaxCan.TAG, "OnHandleCanVersionCmd: " + EventUtils.bytesToHexString(bydata));
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(LuZhengFordMaxCan.TAG, "strCanVer: " + str);
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCanNew.mApp.getEvtService().SetCanVer(str);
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

    void sendVWAirKey(int key) {
        byte[] bArr = {-58, 2, 0, 0};
        bArr[3] = (byte) key;
        SendCmdLstToCanbus(bArr);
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

    public static com.szchoiceway.canbus.FengTian.stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        if (key == 10) {
            sendVWAirKey(8);
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            sendVWAirKey(0);
            return;
        }
        if (key == 12) {
            sendVWAirKey(11);
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            sendVWAirKey(0);
            return;
        }
        if (key != 15) {
            switch (key) {
                case 0:
                    sendVWAirKey(7);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e3) {
                        e3.printStackTrace();
                    }
                    sendVWAirKey(0);
                    break;
                case 1:
                    sendVWAirKey(5);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e4) {
                        e4.printStackTrace();
                    }
                    sendVWAirKey(0);
                    break;
                case 2:
                    sendVWAirKey(6);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e5) {
                        e5.printStackTrace();
                    }
                    sendVWAirKey(0);
                    break;
                case 3:
                    sendVWAirKey(1);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e6) {
                        e6.printStackTrace();
                    }
                    sendVWAirKey(0);
                    break;
                case 4:
                    sendVWAirKey(2);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e7) {
                        e7.printStackTrace();
                    }
                    sendVWAirKey(0);
                    break;
                case 5:
                    sendVWAirKey(3);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e8) {
                        e8.printStackTrace();
                    }
                    sendVWAirKey(0);
                    break;
                case 6:
                    sendVWAirKey(4);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e9) {
                        e9.printStackTrace();
                    }
                    sendVWAirKey(0);
                    break;
                case 7:
                    sendVWAirKey(12);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e10) {
                        e10.printStackTrace();
                    }
                    sendVWAirKey(0);
                    break;
                case 8:
                    sendVWAirKey(10);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                    sendVWAirKey(0);
                    break;
                default:
                    switch (key) {
                        case 22:
                            sendVWAirKey(16);
                            try {
                                Thread.sleep(100L);
                            } catch (InterruptedException e12) {
                                e12.printStackTrace();
                            }
                            sendVWAirKey(0);
                            break;
                        case 23:
                            sendVWAirKey(15);
                            try {
                                Thread.sleep(100L);
                            } catch (InterruptedException e13) {
                                e13.printStackTrace();
                            }
                            sendVWAirKey(0);
                            break;
                        case 24:
                            sendVWAirKey(17);
                            try {
                                Thread.sleep(100L);
                            } catch (InterruptedException e14) {
                                e14.printStackTrace();
                            }
                            sendVWAirKey(0);
                            break;
                    }
                    break;
            }
            return;
        }
        sendVWAirKey(13);
        try {
            Thread.sleep(100L);
        } catch (InterruptedException e15) {
            e15.printStackTrace();
        }
        sendVWAirKey(0);
    }
}
