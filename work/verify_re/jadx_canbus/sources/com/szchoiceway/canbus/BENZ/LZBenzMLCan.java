package com.szchoiceway.canbus.BENZ;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.text.format.DateFormat;
import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.google.android.material.timepicker.TimeModel;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class LZBenzMLCan extends BaseCanNew {
    public static final byte CAN_360_LOOK_AROUND_CMD = 55;
    public static final byte CAN_AIR_INFO_CMD = 3;
    public static final byte CAN_AIR_SEAT_INFO_CMD = 39;
    public static final byte CAN_CAR_DOOR_INFO_CMD = 6;
    public static final byte CAN_CAR_FRONT_RADAR_INFO_CMD = 5;
    public static final byte CAN_CAR_REAR_RADAR_INFO_CMD = 4;
    public static final byte CAN_ENGINE_SPEED_CMD = 54;
    public static final byte CAN_KEY_CMD = 2;
    public static final byte CAN_METER_INFO_CMD = 53;
    public static final byte CAN_VERSION_CMD = 127;
    public static final byte CAN_VERSION_INFO_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 10;
    private static final int EVENT_SEND_KEEPUP = 4160;
    private static final String TAG = "LZBenzMLCan";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_REFRESH_RADIO_INFO = 4161;
    private static final int WHAT_REQUEST_SPEED_ENGINH_INFO_EVT = 4232;
    private static final int WHAT_REQUEST_SPEED_INFO_EVT = 4240;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static int mCurLamp;
    private static long mCurTick;
    public static byte mbyTurnRightData;
    public static byte mbyTurnRightDataOld;
    private boolean bPower;
    private boolean bPowerWakeUp;
    private boolean bRightCamera;
    private int i360Camera;
    public int iHostBtnKey;
    private int mBenzMLCarYear;
    boolean mFirstSetTime;
    private Handler mHandler;
    private int mOldBTConnectState;
    private int mOutSideTempOld;
    private String mStrRadioInfo;
    private String mStrTelNum;
    public int m_byRearLeftTemp;
    private int miValidMode;
    private static byte[] mAirDataold = new byte[12];
    private static byte[] mAirData = new byte[12];
    private static byte[] mSeatData = new byte[14];
    private static byte[] mAirSeatDataold = new byte[4];
    private static byte[] mAirSeatData = new byte[4];

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_benz_ml_lz;
    }

    public void sendBenchiCarKey(int key, byte keyState) {
    }

    public LZBenzMLCan(Context context) {
        super(context);
        this.m_byRearLeftTemp = 0;
        this.i360Camera = 0;
        this.bRightCamera = false;
        this.mOutSideTempOld = -1;
        this.mBenzMLCarYear = 0;
        this.miValidMode = 0;
        this.mStrTelNum = "";
        this.mStrRadioInfo = "";
        this.mOldBTConnectState = 0;
        this.mFirstSetTime = true;
        this.iHostBtnKey = 0;
        this.bPower = false;
        this.bPowerWakeUp = false;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.LZBenzMLCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    LZBenzMLCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    LZBenzMLCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i == LZBenzMLCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    if (LZBenzMLCan.this.bFirstPowerOn) {
                        LZBenzMLCan.this.bFirstPowerOn = false;
                        LZBenzMLCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                        LZBenzMLCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1}, false);
                        LZBenzMLCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 3});
                        LZBenzMLCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 53});
                        LZBenzMLCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 54});
                        LZBenzMLCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 55});
                        LZBenzMLCan.this.SendCmdLstToCanbus(new byte[]{-1, 1, 127});
                        LZBenzMLCan.this.sendQToCan((byte) 39, (byte) 0);
                        LZBenzMLCan.this.sendQToCan((byte) 48, (byte) 0);
                        return;
                    }
                    return;
                }
                if (i == 4160) {
                    if (LZBenzMLCan.this.bPower && LZBenzMLCan.this.iHostBtnKey == 29) {
                        LZBenzMLCan.this.bPower = false;
                        LZBenzMLCan.this.bPowerWakeUp = true;
                    }
                    LZBenzMLCan lZBenzMLCan = LZBenzMLCan.this;
                    lZBenzMLCan.sendBenchiCarKey(lZBenzMLCan.iHostBtnKey, (byte) 0);
                    return;
                }
                if (i != LZBenzMLCan.WHAT_REFRESH_RADIO_INFO || BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                    return;
                }
                try {
                    if (BaseCanNew.mApp.getEvtService().getValidMode() != 1) {
                        LZBenzMLCan.this.mStrRadioInfo = "";
                        LZBenzMLCan.this.mHandler.removeMessages(LZBenzMLCan.WHAT_REFRESH_RADIO_INFO);
                        LZBenzMLCan.this.mHandler.sendEmptyMessageDelayed(LZBenzMLCan.WHAT_REFRESH_RADIO_INFO, 1500L);
                        return;
                    }
                    if (((byte) BaseCanNew.mApp.getEvtService().getRadioBand()) <= 2) {
                        String str = String.format("CH%d %02d.%02d MHz", Integer.valueOf(BaseCanNew.mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(BaseCanNew.mApp.getEvtService().getRadioFreq() / 100), Integer.valueOf(BaseCanNew.mApp.getEvtService().getRadioFreq() % 100));
                        if (!LZBenzMLCan.this.mStrRadioInfo.equals(str)) {
                            LZBenzMLCan.this.mStrRadioInfo = str;
                            LZBenzMLCan.this.sendMediaInfo(str);
                        }
                    } else {
                        String str2 = String.format("CH%d %d KHz", Integer.valueOf(BaseCanNew.mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(BaseCanNew.mApp.getEvtService().getRadioFreq()));
                        if (!LZBenzMLCan.this.mStrRadioInfo.equals(str2)) {
                            LZBenzMLCan.this.mStrRadioInfo = str2;
                            LZBenzMLCan.this.sendMediaInfo(str2);
                        }
                    }
                    LZBenzMLCan.this.mHandler.removeMessages(LZBenzMLCan.WHAT_REFRESH_RADIO_INFO);
                    LZBenzMLCan.this.mHandler.sendEmptyMessageDelayed(LZBenzMLCan.WHAT_REFRESH_RADIO_INFO, 500L);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
        this.mBenzMLCarYear = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BENZ_ML_CAR_TYPE_YEAR_KEY, this.mBenzMLCarYear);
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_ENGINH_INFO_EVT, 800L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_INFO_EVT, 800L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REFRESH_RADIO_INFO, 1000L);
        Log.i(TAG, "***onCreate****");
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
    public void sendSysRTCTimerToCan() {
        if (this.mFirstSetTime) {
            this.mFirstSetTime = false;
            return;
        }
        byte[] bArr = {-124, 7, 0, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        bArr[2] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        bArr[5] = (byte) ((DateFormat.is24HourFormat(this.mContext) ? (byte) 0 : (byte) 128) | ((byte) calendar.get(11)));
        bArr[6] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 39, 0};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr, false);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.LZBenzMLCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    LZBenzMLCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.LZBenzMLCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                LZBenzMLCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(LZBenzMLCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 2) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 3) {
                                OnHandleCanAirCmd(bydata);
                                return;
                            }
                            if (b == 4) {
                                OnHandleCanBackRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 5) {
                                OnHandleCanFrontRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 6) {
                                OnHandleCanBasicStatusCmd(bydata);
                                return;
                            }
                            if (b == 10) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 39) {
                                OnHandleCanAirSeatCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCan2VersionCmd(bydata);
                                return;
                            }
                            if (b != 127) {
                                switch (b) {
                                    case 53:
                                        OnHandleCanCarMeterInfoCmd(bydata);
                                        break;
                                    case 54:
                                        OnHandleCanEngineSpeedCmd(bydata);
                                        break;
                                    case 55:
                                        OnHand360LookAroundCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanVersionCmd(bydata);
                        }

                        public void OnHandleCan2VersionCmd(byte[] bydata) {
                            if (bydata.length < 5) {
                                return;
                            }
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(LZBenzMLCan.TAG, "strCanVer2: " + str);
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCanNew.mApp.getEvtService().SetCanVer2(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirSeatCmd(byte[] bydata) {
                            Log.i(LZBenzMLCan.TAG, "OnHandleCanAirSeatCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 4) {
                                return;
                            }
                            LZBenzMLCan.this.mCarAirState.byLeftColdLevel = (bydata[3] & 192) >> 6;
                            LZBenzMLCan.this.mCarAirState.byRightColdLevel = (bydata[3] & 48) >> 4;
                            LZBenzMLCan.this.mCarAirState.bLeftSeatHotLevel = (bydata[3] & 12) >> 2;
                            LZBenzMLCan.this.mCarAirState.bRightSeatHotLevel = bydata[3] & 3;
                            boolean z = false;
                            ArrayCopyUtil.arraycopy(bydata, 3, LZBenzMLCan.mAirSeatData, 0, 1);
                            if (!Arrays.equals(LZBenzMLCan.mAirSeatData, LZBenzMLCan.mAirSeatDataold)) {
                                ArrayCopyUtil.arraycopy(LZBenzMLCan.mAirSeatData, 0, LZBenzMLCan.mAirSeatDataold, 0, 1);
                                z = true;
                            }
                            if (z) {
                                LZBenzMLCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void OnHand360LookAroundCmd(byte[] bydata) {
                            LZBenzMLCan.this.i360Camera = bydata[3] & 255;
                            Intent intent = new Intent(EventUtils.ZXW_ACTION_TULE_360_EVT);
                            intent.putExtra(EventUtils.ZXW_ACTION_TULE_360_EVT_DATA, bydata);
                            LZBenzMLCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            LZBenzMLCan.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                            LZBenzMLCan.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            LZBenzMLCan.this.iCarSpeed = bydata[5] & 255;
                            byte[] bArr = {(byte) LZBenzMLCan.this.iCarSpeed, LZBenzMLCan.this.byEngineSpeedH, LZBenzMLCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            LZBenzMLCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarMeterInfoCmd(byte[] bydata) {
                            Log.i(LZBenzMLCan.TAG, "OnHandleCanCarMeterInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 14) {
                                return;
                            }
                            LZBenzMLCan.this.mCarAirState.m_OutSideTemp = bydata[9] & 255;
                            int i = 0;
                            if (LZBenzMLCan.this.mOutSideTempOld != LZBenzMLCan.this.mCarAirState.m_OutSideTemp) {
                                LZBenzMLCan.this.mOutSideTempOld = LZBenzMLCan.this.mCarAirState.m_OutSideTemp;
                                String strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), String.format(Locale.US, TimeModel.NUMBER_FORMAT, Integer.valueOf((LZBenzMLCan.this.mCarAirState.m_OutSideTemp / 2) - 40)) + "℃", LZBenzMLCan.this.mbTmpUnitC);
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                LZBenzMLCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if ((bydata[3] & 32) > 0) {
                                i = 128;
                                Log.i(LZBenzMLCan.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(LZBenzMLCan.TAG, "TurnLight Right Off: ");
                            }
                            LZBenzMLCan.mbyTurnRightData = (byte) i;
                            if (LZBenzMLCan.mbyTurnRightDataOld != LZBenzMLCan.mbyTurnRightData) {
                                LZBenzMLCan.mbyTurnRightDataOld = LZBenzMLCan.mbyTurnRightData;
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(LZBenzMLCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            int i = BaseCanNew.m_iWheelTrackData & SupportMenu.USER_MASK;
                            if ((bydata[3] & 1) > 0) {
                                iBIT_ON = BaseCanNew.BIT_ON(i / 111, 7);
                            } else {
                                iBIT_ON = i / 111;
                            }
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            if (bydata.length < 6) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                int i2 = bydata[i + 3] & 255;
                                if (i2 >= 106) {
                                    BaseCanNew.m_stBackRadarInfo[i] = -96;
                                } else {
                                    BaseCanNew.m_stBackRadarInfo[i] = (byte) i2;
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(LZBenzMLCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(LZBenzMLCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 6) {
                                return;
                            }
                            for (int i = 0; i < 4; i++) {
                                int i2 = bydata[i + 3] & 255;
                                if (i2 >= 106) {
                                    BaseCanNew.m_stHeadRadarInfo[i] = -96;
                                } else {
                                    BaseCanNew.m_stHeadRadarInfo[i] = (byte) i2;
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(LZBenzMLCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            int i;
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(LZBenzMLCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 16) {
                                            if (LZBenzMLCan.this.mCarType == 191 && LZBenzMLCan.this.i360Camera != 0) {
                                                BaseCanNew.g_byKeyVal = 0;
                                                LZBenzMLCan.this.SendCmdLstToCanbus(new byte[]{-123, 2, 0, 0});
                                            } else {
                                                BaseCanNew.g_byKeyVal = 85;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 17) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 18) {
                                            if (LZBenzMLCan.this.mCarType == 191) {
                                                BaseCanNew.g_byKeyVal = 0;
                                                byte[] bArr = {-123, 2, 1, 1};
                                                if (LZBenzMLCan.this.i360Camera == 1) {
                                                    bArr[3] = 2;
                                                } else if (LZBenzMLCan.this.i360Camera == 2) {
                                                    bArr[3] = 3;
                                                } else if (LZBenzMLCan.this.i360Camera == 3) {
                                                    bArr[3] = 4;
                                                } else if (LZBenzMLCan.this.i360Camera == 4) {
                                                    bArr[3] = 5;
                                                } else if (LZBenzMLCan.this.i360Camera == 5) {
                                                    bArr[3] = 6;
                                                } else if (LZBenzMLCan.this.i360Camera == 6) {
                                                    bArr[3] = 7;
                                                } else if (LZBenzMLCan.this.i360Camera == 7) {
                                                    bArr[3] = 8;
                                                } else if (LZBenzMLCan.this.i360Camera == 8) {
                                                    bArr[2] = 0;
                                                    bArr[3] = 0;
                                                }
                                                LZBenzMLCan.this.SendCmdLstToCanbus(bArr);
                                            } else {
                                                BaseCanNew.g_byKeyVal = 55;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 19) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 20) {
                                            BaseCanNew.g_byKeyVal = 0;
                                            if (SystemClock.elapsedRealtime() - LZBenzMLCan.mCurTick > 1000) {
                                                long unused = LZBenzMLCan.mCurTick = SystemClock.elapsedRealtime();
                                                if (!LZBenzMLCan.this.bRightCamera) {
                                                    LZBenzMLCan.this.bRightCamera = true;
                                                    i = 128;
                                                    Log.i(LZBenzMLCan.TAG, "TurnLight Right On: ");
                                                } else {
                                                    LZBenzMLCan.this.bRightCamera = false;
                                                    Log.i(LZBenzMLCan.TAG, "TurnLight Right Off: ");
                                                    i = 0;
                                                }
                                                Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                                intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                                                LZBenzMLCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 32 || BaseCanNew.iCanCar_button == 34) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 33 || BaseCanNew.iCanCar_button == 35) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 36) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 37) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 38) {
                                            BaseCanNew.g_byKeyVal = 2;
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
                            if (BaseCanNew.iCanCar_button == 32 || BaseCanNew.iCanCar_button == 34) {
                                BaseCanNew.g_byKeyVal = 3;
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.iCanCar_button = 0;
                            } else if (BaseCanNew.iCanCar_button == 33 || BaseCanNew.iCanCar_button == 35) {
                                BaseCanNew.g_byKeyVal = 2;
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.iCanCar_button = 0;
                            } else if (BaseCanNew.iCanCar_button == 36) {
                                BaseCanNew.g_byKeyVal = 6;
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.iCanCar_button = 0;
                            } else if (BaseCanNew.iCanCar_button == 37) {
                                BaseCanNew.g_byKeyVal = 3;
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.iCanCar_button = 0;
                            } else if (BaseCanNew.iCanCar_button == 38) {
                                BaseCanNew.g_byKeyVal = 2;
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.iCanCar_button = 0;
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(LZBenzMLCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                LZBenzMLCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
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
                            if ((bydata[3] & 16) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5);
                            }
                            if ((bydata[3] & 32) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4);
                            }
                            if ((bydata[3] & 64) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7);
                            }
                            if ((bydata[3] & 128) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                LZBenzMLCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(LZBenzMLCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 10) {
                                return;
                            }
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                LZBenzMLCan.this.mCarAirState.bAirOn = true;
                            } else {
                                LZBenzMLCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                LZBenzMLCan.this.mCarAirState.bAcOn = true;
                            } else {
                                LZBenzMLCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                LZBenzMLCan.this.mCarAirState.bOutCircleOn = false;
                            } else {
                                LZBenzMLCan.this.mCarAirState.bOutCircleOn = true;
                            }
                            if ((bydata[3] & 8) > 0) {
                                LZBenzMLCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                LZBenzMLCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                LZBenzMLCan.this.mCarAirState.bDualOn = true;
                            } else {
                                LZBenzMLCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[7] & 128) > 0) {
                                LZBenzMLCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                LZBenzMLCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                LZBenzMLCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                LZBenzMLCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                LZBenzMLCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                LZBenzMLCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                LZBenzMLCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                LZBenzMLCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                LZBenzMLCan.this.mCarAirState.bRearOn = true;
                            } else {
                                LZBenzMLCan.this.mCarAirState.bRearOn = false;
                            }
                            LZBenzMLCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            setAirTemp(bydata[5] & 255, bydata[6] & 255);
                            LZBenzMLCan.this.mCarAirState.byFunStrength = bydata[9] & 15;
                            ArrayCopyUtil.arraycopy(bydata, 0, LZBenzMLCan.mAirDataold, 0, 10);
                            if (Arrays.equals(LZBenzMLCan.mAirData, LZBenzMLCan.mAirDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(LZBenzMLCan.mAirDataold, 0, LZBenzMLCan.mAirData, 0, 10);
                            }
                            if (z) {
                                LZBenzMLCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void setAirTemp(int iLeftTemp, int iRightTemp) {
                            String string;
                            String string2;
                            if (iLeftTemp == 0) {
                                string = LZBenzMLCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string = iLeftTemp != 31 ? (((iLeftTemp - 1) * 0.5f) + 16.0f) + "°C" : LZBenzMLCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (LZBenzMLCan.this.mCarAirState.m_byTempUnit == 1) {
                                string = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string, LZBenzMLCan.this.mbTmpUnitC);
                            }
                            LZBenzMLCan.this.mCarAirState.m_byLeftTemp = string;
                            if (iRightTemp == 0) {
                                string2 = LZBenzMLCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = iRightTemp != 31 ? (((iRightTemp - 1) * 0.5f) + 16.0f) + "°C" : LZBenzMLCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (LZBenzMLCan.this.mCarAirState.m_byTempUnit == 1) {
                                string2 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string2, LZBenzMLCan.this.mbTmpUnitC);
                            }
                            LZBenzMLCan.this.mCarAirState.m_byRighTemp = string2;
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            if (bydata.length < 5) {
                                return;
                            }
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(LZBenzMLCan.TAG, "strCanVer: " + str);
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        switch (key) {
            case 17:
                byte[] bArr = {-59, 2, 1, 1};
                SendCmdLstToCanbus(bArr, false);
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr, false);
                break;
            case 18:
                byte[] bArr2 = {-59, 2, 3, 1};
                SendCmdLstToCanbus(bArr2, false);
                bArr2[3] = 0;
                SendCmdLstToCanbus(bArr2, false);
                break;
            case 19:
                byte[] bArr3 = {-59, 2, 2, 1};
                SendCmdLstToCanbus(bArr3, false);
                bArr3[3] = 0;
                SendCmdLstToCanbus(bArr3, false);
                break;
            case 20:
                byte[] bArr4 = {-59, 2, 4, 1};
                SendCmdLstToCanbus(bArr4, false);
                bArr4[3] = 0;
                SendCmdLstToCanbus(bArr4, false);
                break;
        }
    }

    public void SendCmdLstToCanbus(byte[] czData, boolean mIsWXSP) {
        byte[] bArr;
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr2 = new byte[length];
        bArr2[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr2[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr2[i3]);
        }
        bArr2[czData.length + 1] = (byte) (b ^ 255);
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            if (mIsWXSP) {
                bArr = new byte[length + 2];
                bArr[0] = 13;
                bArr[1] = 8;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 2, length);
            } else {
                bArr = new byte[length + 1];
                bArr[0] = 48;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, length);
            }
            mApp.getEvtService().sendCanbusData(bArr);
            mApp.setOutputData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendRadioInfo(int mode) {
        if (this.mCarType == 92 || this.mCarType == 93 || this.mLogoType == 181 || this.mBenzMLCarYear <= 5) {
            return;
        }
        SendRadioInfo(1);
        if (this.mBenzMLCarYear > 5 && mApp != null && mApp.getEvtService() != null && mode == 1) {
            try {
                byte radioBand = (byte) mApp.getEvtService().getRadioBand();
                if (radioBand <= 2) {
                    sendMediaSource(1, (byte) ((radioBand + 1) | 16), (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255), (byte) (mApp.getEvtService().getRadioFreq() & 255), (byte) (mApp.getEvtService().getRadioNum() + 1), 255, 255);
                } else {
                    sendMediaSource(1, radioBand == 3 ? (byte) 33 : (byte) 34, (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255), (byte) (mApp.getEvtService().getRadioFreq() & 255), (byte) (mApp.getEvtService().getRadioNum() + 1), 255, 255);
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public void sendMediaSource(int Source, byte band, byte CurrNumH, byte CurrNumL, byte RadioNum, int iCurMinTime, int iCurSecTime) {
        boolean zIsMuteOn;
        try {
            zIsMuteOn = (mApp == null || mApp.getEvtService() == null) ? false : mApp.getEvtService().IsMuteOn();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        byte[] bArr = new byte[11];
        bArr[0] = EventUtils.CMD_DISC_AUTO_IN;
        bArr[1] = 9;
        bArr[2] = (byte) Source;
        bArr[3] = -1;
        bArr[4] = band;
        bArr[5] = CurrNumH;
        bArr[6] = CurrNumL;
        bArr[7] = RadioNum;
        if (zIsMuteOn) {
            bArr[8] = 1;
        } else {
            bArr[8] = 0;
        }
        bArr[9] = (byte) iCurMinTime;
        bArr[10] = (byte) iCurSecTime;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendMediaInfoToCan() {
        if (this.mBenzMLCarYear <= 5) {
            return;
        }
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            int validMode = mApp.getEvtService().getValidMode();
            if (validMode == 11 || validMode == 10) {
                int validCurTrack = mApp.getEvtService().getValidCurTrack() + 1;
                mApp.getEvtService().getValidTotTrack();
                int secFromPosition = getSecFromPosition(mApp.getEvtService().getValidCurTime());
                int minFromPosition = getMinFromPosition(mApp.getEvtService().getValidCurTime());
                sendMediaSource(4, (byte) -1, (byte) ((validCurTrack >> 8) & 255), (byte) validCurTrack, (byte) -1, minFromPosition, secFromPosition);
                sendMediaInfo(String.format("T-%02d-%02d:%02d", Integer.valueOf(validCurTrack), Integer.valueOf(minFromPosition), Integer.valueOf(secFromPosition)));
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendMediaInfo(String strInfor) {
        if (strInfor == null) {
            return;
        }
        byte[] bytes = null;
        try {
            bytes = strInfor.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        byte[] bArr = new byte[bytes.length + 2];
        bArr[0] = EventUtils.CMD_SYS_RTC_TIME;
        bArr[1] = (byte) bytes.length;
        ArrayCopyUtil.arraycopy(bytes, 0, bArr, 2, bytes.length);
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendModeInfoToCan() {
        if (this.mCarType == 92 || this.mCarType == 93) {
            return;
        }
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            this.miValidMode = mApp.getEvtService().getValidMode();
            Log.i(TAG, "****iValidMode**** == " + this.miValidMode);
            SendModeInfo(this.miValidMode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendModeInfo(int iMode) {
        if (this.mBenzMLCarYear <= 5) {
            return;
        }
        SendMediaInfo(iMode);
        SendRadioInfo(iMode);
    }

    public void SendMediaInfo(int iMode) {
        if (iMode == 40) {
            sendMediaSource(7, (byte) -1, (byte) -1, (byte) -1, (byte) -1, 255, 255);
            sendMediaInfo(" ");
            return;
        }
        if (iMode == 1 || iMode == 10 || iMode == 11) {
            return;
        }
        if (iMode == 6) {
            sendMediaSource(9, (byte) -1, (byte) -1, (byte) -1, (byte) -1, 255, 255);
            sendMediaInfo(" ");
        } else if (iMode == 7) {
            sendMediaSource(9, (byte) -1, (byte) -1, (byte) -1, (byte) -1, 255, 255);
            sendMediaInfo(" ");
        } else if (iMode == 9) {
            sendMediaSource(15, (byte) -1, (byte) -1, (byte) -1, (byte) -1, 255, 255);
            sendMediaInfo(" ");
        } else {
            sendMediaSource(15, (byte) -1, (byte) -1, (byte) -1, (byte) -1, 255, 255);
            sendMediaInfo(" ");
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleBTStateEvent() {
        if (this.mOldBTConnectState != this.mBTConnectState) {
            this.mOldBTConnectState = this.mBTConnectState;
            SendBTDataToCan();
        }
    }

    public void SendBTDataToCan() {
        Log.i(TAG, "ConTract num mStrTelNum len = " + this.mStrTelNum.length() + ", " + this.mBTConnectState);
        if (this.mBTConnectState == 4) {
            this.mStrTelNum = "Tell " + this.mStrTelNum;
        } else if (this.mBTConnectState == 5) {
            this.mStrTelNum = "Call " + this.mStrTelNum;
        } else if (this.mBTConnectState >= 6) {
            this.mStrTelNum = "Called " + this.mStrTelNum;
        } else if (this.mBTConnectState == 3) {
            this.mStrTelNum = "BT Conencted";
            this.mStrRadioInfo = "";
        } else {
            this.mStrTelNum = "BT Ready";
        }
        sendMediaInfo(this.mStrTelNum);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleBTPhoneNumEvent(String phoneNum) {
        this.mStrTelNum = phoneNum;
        SendBTDataToCan();
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleMCUButtonKeyEvent(int key, int state) {
        if ((state == 1 || state == 2) && SystemClock.elapsedRealtime() - mCurTick > 130) {
            mCurTick = SystemClock.elapsedRealtime();
            if (key == 2) {
                this.iHostBtnKey = 32;
            } else if (key == 3) {
                this.iHostBtnKey = 33;
            } else if (key == 4) {
                this.iHostBtnKey = 21;
            } else if (key == 1) {
                if (state == 2) {
                    this.bPower = true;
                    this.iHostBtnKey = 29;
                } else {
                    this.bPower = false;
                    this.iHostBtnKey = 0;
                }
                if (this.bPowerWakeUp) {
                    this.bPowerWakeUp = false;
                    this.iHostBtnKey = 29;
                }
            }
            if (state == 1) {
                sendBenchiCarKey(this.iHostBtnKey, (byte) 1);
                this.mHandler.removeMessages(4160);
                this.mHandler.sendEmptyMessageDelayed(4160, 80L);
            }
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleMCUKeyEvent(int key) {
        byte[] bArr = {114, 0, 0};
        bArr[1] = (byte) key;
        OnHandleCanMcuKeyCmd(bArr);
    }

    public void OnHandleCanMcuKeyCmd(byte[] bydata) {
        if (bydata == null || bydata.length < 3 || bydata[0] != 114) {
            return;
        }
        Log.i(TAG, "OnHandleCanMcuKeyCmd: " + EventUtils.bytesToHexString(bydata));
        if (bydata[1] != 117) {
            return;
        }
        this.iHostBtnKey = 25;
        sendBenchiCarKey(25, (byte) 1);
        this.mHandler.removeMessages(4160);
        this.mHandler.sendEmptyMessageDelayed(4160, 50L);
    }
}
