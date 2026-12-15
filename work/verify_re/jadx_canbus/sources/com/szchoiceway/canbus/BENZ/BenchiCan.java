package com.szchoiceway.canbus.BENZ;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class BenchiCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 41;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 30;
    public static final byte CAN_BACK_RADAR_INFO_CMD_WT = 5;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_BASIC_INFO_CMD_SSWT = 17;
    public static final byte CAN_BASIC_INFO_CMD_WT = 3;
    public static final byte CAN_CAR_INFO_CMD_SSWT = 50;
    public static final byte CAN_CAR_SPEED_INFO_CMD1 = 106;
    public static final byte CAN_CAR_SPEED_INFO_CMD_WT = 6;
    public static final byte CAN_DETIL_INFO_CMD_SSWT = 18;
    public static final byte CAN_ENGINE_SPEED_CMD1 = 104;
    public static final byte CAN_ENGINE_SPEED_CMD_MACAN = 7;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 29;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_KEY_CMD_WT = 2;
    public static final byte CAN_RADAR_SSWT = 65;
    public static final byte CAN_TURN_LIGHT_INFO_CMD1 = 103;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD_WT = 8;
    public static final byte CAN_VERSION_CMD = 113;
    public static final byte CAN_VERSION_SSWT = -16;
    public static final byte CAN_WHEEL_TRACK_CMD = 38;
    public static final byte CAN_WHEEL_TRACK_CMD_WT = 4;
    private static final int SEND_LINK_KEY = 4352;
    private static final String TAG = "BenchiCan";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_KSP_PORSCHE_CAR_KEY_EVT = 4161;
    private static final int WHAT_REQUEST_SPEED_ENGINH_INFO_EVT = 4232;
    private static final int WHAT_REQUEST_SPEED_INFO_EVT = 4240;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 8248;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static int mCurLamp;
    private int SEND_8836_ARM;
    private int SEND_8836_BACK;
    private int SEND_8836_BACK_LVDS;
    private int SEND_8836_DVR;
    private int SEND_8836_FRONT;
    private int SEND_8836_RIGHT;
    private boolean bSimple360Switch;
    public int iHostBtnKey;
    private int iLeftTempVal;
    int iOutsideTmpBK;
    public int[] iRadarArray;
    public int[] iRadarArray_WT;
    private int iRightTempVal;
    private Handler mHandler;
    private boolean mIsManualAir;
    private boolean mLeftLightOn;
    private boolean mRightLightOn;
    private boolean mShowRearAir;
    private String mStrTelNum;
    public int m_byRearLeftTemp;
    private int miValidMode;
    private View mlytHighLanderRearAir;
    private String outsideTempOld;
    private static byte[] mAirDataold = new byte[12];
    private static byte[] mAirData = new byte[12];
    private static byte[] mSeatData = new byte[14];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_benchi;
    }

    public BenchiCan(Context context) {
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
        this.iRadarArray = new int[9];
        this.iRadarArray_WT = new int[8];
        this.iOutsideTmpBK = 0;
        this.miValidMode = 0;
        this.mStrTelNum = "";
        this.iHostBtnKey = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.BenchiCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    BenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    BenchiCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != BenchiCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    if (i == BenchiCan.WHAT_KSP_PORSCHE_CAR_KEY_EVT) {
                        int i2 = msg.arg1;
                        Log.i(BenchiCan.TAG, "MACAN keyValue = " + i2);
                        BenchiCan.this.sendKspPorschekey(i2, (byte) 1);
                        BenchiCan.this.sendKspPorschekey(i2, (byte) 0);
                        return;
                    }
                    if (i == 4352) {
                        BenchiCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                        BenchiCan.this.mHandler.removeMessages(4352);
                        BenchiCan.this.mHandler.sendEmptyMessageDelayed(4352, 2000L);
                        return;
                    }
                    if (i != BenchiCan.WHAT_SEND_ARM_SYS_TIME_EVT) {
                        return;
                    }
                    BenchiCan.this.mHandler.removeMessages(BenchiCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                    BenchiCan.this.mHandler.sendEmptyMessageDelayed(BenchiCan.WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
                    if (BenchiCan.this.mAirSupplierID != 3) {
                        BenchiCan.this.sendSysRTCTimerToRWRX5Can();
                        return;
                    }
                    return;
                }
                try {
                    if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                        BenchiCan.this.sendQToCan((byte) 38, (byte) 0);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                if (BenchiCan.this.mAirSupplierID != 15 && BenchiCan.this.mAirSupplierID != 3) {
                    BenchiCan.this.SendSSWTCmdLstToCanbus(new byte[]{3, 106, 5, 1, 50});
                }
                BenchiCan.this.mHandler.removeMessages(BenchiCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                BenchiCan.this.mHandler.sendEmptyMessageDelayed(BenchiCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                if (BenchiCan.this.bFirstPowerOn) {
                    BenchiCan.this.bFirstPowerOn = false;
                    if (BenchiCan.this.mAirSupplierID != 3) {
                        return;
                    }
                    BenchiCan.this.sendQToCan((byte) 41, (byte) 0);
                    BenchiCan.this.sendQToCan((byte) 36, (byte) 0);
                    BenchiCan.this.sendQToCan((byte) 48, (byte) 0);
                    BenchiCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    BenchiCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 113});
                    BenchiCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 6});
                    BenchiCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 8});
                }
            }
        };
        this.SEND_8836_ARM = 0;
        this.SEND_8836_BACK_LVDS = 1;
        this.SEND_8836_DVR = 2;
        this.SEND_8836_FRONT = 3;
        this.SEND_8836_RIGHT = 4;
        this.SEND_8836_BACK = 5;
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 20;
        iArr[2] = 40;
        iArr[3] = 60;
        iArr[4] = 80;
        iArr[5] = 100;
        iArr[6] = 120;
        iArr[7] = 140;
        iArr[8] = 159;
        int[] iArr2 = this.iRadarArray_WT;
        iArr2[0] = 160;
        iArr2[1] = 20;
        iArr2[2] = 40;
        iArr2[3] = 60;
        iArr2[4] = 80;
        iArr2[5] = 100;
        iArr2[6] = 120;
        iArr2[7] = 159;
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_ENGINH_INFO_EVT, 800L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_INFO_EVT, 800L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4352, 2000L);
        Log.i(TAG, "***LuZhengAlphaCan****");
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
    public void sendSysRTCTimerToCan() {
        byte[] bArr = {-123, 6, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        calendar.get(11);
        calendar.get(12);
        calendar.get(13);
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        calendar.get(9);
        bArr[2] = (byte) ((i <= 2000 ? 0 : i - 2000) & 255);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[5] = (byte) calendar.get(11);
        } else {
            bArr[5] = (byte) (((byte) calendar.get(10)) | (-128));
        }
        bArr[6] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byItemArgument) {
        byte[] bArr = {-112, 2, 51, 0};
        bArr[2] = byItem;
        bArr[3] = byItemArgument;
        SendCmdLstToCanbus(bArr);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.BenchiCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    BenchiCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.BenchiCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                BenchiCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(BenchiCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -16) {
                                OnHandleCanSswtVersionCmd(bydata);
                                return;
                            }
                            if (b == 32) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 36) {
                                OnHandleCanBasicStatusCmd(bydata);
                                return;
                            }
                            if (b == 38) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanAirCmd(bydata);
                                return;
                            }
                            if (b == 50) {
                                OnHandleCanCarSswtCmd(bydata);
                                return;
                            }
                            if (b == 65) {
                                OnHandleCanSswtRadarCmd(bydata);
                                return;
                            }
                            if (b == 106) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 113) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 17) {
                                OnHandleCanBasicSswtCmd(bydata);
                                return;
                            }
                            if (b == 18) {
                                OnHandleCanDetilSswtCmd(bydata);
                                return;
                            }
                            if (b == 29) {
                                OnHandleCanFrontRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 30) {
                                OnHandleCanBackRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 103) {
                                OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b != 104) {
                                switch (b) {
                                    case 2:
                                        if (BenchiCan.this.mCarType == 92 || BenchiCan.this.mCarType == 93) {
                                            OnHandleCanKeyCmd_Macan(bydata);
                                        } else {
                                            OnHandleCanKeyCmd_WT(bydata);
                                        }
                                        break;
                                    case 3:
                                        if (BenchiCan.this.mCarType == 92 || BenchiCan.this.mCarType == 93) {
                                            OnHandleCanBackRadarInfoCmd_Macan(bydata);
                                        } else {
                                            OnHandleCanBasicStatusCmd_WT(bydata);
                                        }
                                        break;
                                    case 4:
                                        if (BenchiCan.this.mCarType == 92 || BenchiCan.this.mCarType == 93) {
                                            OnHandleCanBasicStatusCmd_Macan(bydata);
                                        } else {
                                            OnHandleCanWheelTrackCmd_WT(bydata);
                                        }
                                        break;
                                    case 5:
                                        OnHandleCanBackRadarInfoCmd_WT(bydata);
                                        break;
                                    case 6:
                                        if (BenchiCan.this.mCarType == 92 || BenchiCan.this.mCarType == 93) {
                                            OnHandleCanWheelTrackCmd_Macan(bydata);
                                        } else {
                                            OnHandleCanCarSpeedInfoCmd_WT(bydata);
                                        }
                                        break;
                                    case 7:
                                        OnHandleCanCarEngineSpeedCmd_MACAN(bydata);
                                        break;
                                    case 8:
                                        if (BenchiCan.this.mCarType == 92 || BenchiCan.this.mCarType == 93) {
                                            OnHandleCanCarSpeedInfoCmd_WT(bydata);
                                        } else {
                                            OnHandleCanCarEngineSpeedCmd_WT(bydata);
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanEngineSpeedCmd(bydata);
                        }

                        public void OnHandleCanCarEngineSpeedCmd_MACAN(byte[] bydata) {
                            BenchiCan.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                            BenchiCan.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            byte[] bArr = {(byte) BenchiCan.this.iCarSpeed, BenchiCan.this.byEngineSpeedH, BenchiCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd_WT(byte[] bydata) {
                            int i = (bydata[3] & 255) * 64;
                            BenchiCan.this.byEngineSpeedH = (byte) ((i >> 8) & 255);
                            BenchiCan.this.byEngineSpeedL = (byte) (i & 255);
                            if (i > 8000) {
                                BenchiCan.this.byEngineSpeedH = (byte) 0;
                                BenchiCan.this.byEngineSpeedL = (byte) 0;
                            }
                            if (BenchiCan.this.byEngineSpeedH == 0 && BenchiCan.this.byEngineSpeedL == 0) {
                                BenchiCan.this.iCarSpeed = 0;
                            }
                            byte[] bArr = {(byte) BenchiCan.this.iCarSpeed, BenchiCan.this.byEngineSpeedH, BenchiCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd_WT(byte[] lpCmdData) {
                            if (BenchiCan.this.mCarType == 59 && BenchiCan.this.mCarYear == 2) {
                                BenchiCan.this.iCarSpeed = (lpCmdData[3] & 255) - 51;
                            } else {
                                BenchiCan.this.iCarSpeed = lpCmdData[3] & 255;
                            }
                            if (BenchiCan.this.byEngineSpeedH == 0 && BenchiCan.this.byEngineSpeedL == 0) {
                                BenchiCan.this.iCarSpeed = 0;
                            }
                            byte[] bArr = {(byte) BenchiCan.this.iCarSpeed, BenchiCan.this.byEngineSpeedH, BenchiCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanWheelTrackCmd_Macan(byte[] bydata) {
                            int iBIT_ON;
                            BaseCanNew.m_iWheelTrackData = bydata[3] & 255;
                            int i = BaseCanNew.m_iWheelTrackData;
                            if ((BaseCanNew.m_iWheelTrackData & 128) > 0) {
                                iBIT_ON = (127 - (255 - BaseCanNew.m_iWheelTrackData)) / 3;
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON((127 - BaseCanNew.m_iWheelTrackData) / 3, 7);
                            }
                            BaseCanNew.sendBroadcastCanDataExtra(BenchiCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            byte b = bydata[4];
                            byte b2 = bydata[3];
                            BenchiCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            BenchiCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) BenchiCan.this.iCarSpeed, BenchiCan.this.byEngineSpeedH, BenchiCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            byte b = bydata[3];
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            BenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanWheelTrackCmd_WT(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(BenchiCan.TAG, "OnHandleCanWheelTrackCmd_WT: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = bydata[3] & 255;
                            if (BaseCanNew.m_iWheelTrackData == 128) {
                                return;
                            }
                            int i = BaseCanNew.m_iWheelTrackData;
                            if (BaseCanNew.m_iWheelTrackData >= 0 && BaseCanNew.m_iWheelTrackData <= 127) {
                                iBIT_ON = BaseCanNew.BIT_ON((127 - BaseCanNew.m_iWheelTrackData) / 3, 7);
                                Log.i(BenchiCan.TAG, "right ===  " + iBIT_ON);
                            } else if (BaseCanNew.m_iWheelTrackData < 247) {
                                iBIT_ON = (BaseCanNew.m_iWheelTrackData - 128) / 3;
                                Log.i(BenchiCan.TAG, "left ===  " + iBIT_ON);
                            } else {
                                BaseCanNew.m_iWheelTrackData = 247;
                                iBIT_ON = (BaseCanNew.m_iWheelTrackData - 128) / 3;
                                Log.i(BenchiCan.TAG, "left ===  " + iBIT_ON);
                            }
                            if (BaseCanNew.mApp != null) {
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBasicStatusCmd_Macan(byte[] bydata) {
                            if ((bydata[3] & 2) > 0) {
                                BenchiCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                BenchiCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                BenchiCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                BenchiCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                BenchiCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                BenchiCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                BenchiCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                BenchiCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                BenchiCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                BenchiCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (BenchiCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (BenchiCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (BenchiCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (BenchiCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (BenchiCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                BenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd_WT(byte[] bydata) {
                            Log.i(BenchiCan.TAG, "OnHandleCanBackRadarInfoCmd_WT: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] >= 0 && bydata[4] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) BenchiCan.this.iRadarArray_WT[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) BenchiCan.this.iRadarArray_WT[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) BenchiCan.this.iRadarArray_WT[bydata[6]];
                            }
                            if (bydata[7] >= 0 && bydata[7] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) BenchiCan.this.iRadarArray_WT[bydata[7]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(BenchiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanSswtRadarCmd(byte[] bydata) {
                            Log.i(BenchiCan.TAG, "OnHandleCanSswtRadarCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[6] > 0 && bydata[6] <= 8) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) BenchiCan.this.iRadarArray_WT[bydata[6]];
                            } else if (bydata[6] == -1) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) BenchiCan.this.iRadarArray_WT[0];
                            }
                            if (bydata[7] >= 0 && bydata[7] <= 8) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) BenchiCan.this.iRadarArray_WT[bydata[7]];
                            } else if (bydata[7] == -1) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) BenchiCan.this.iRadarArray_WT[0];
                            }
                            if (bydata[8] >= 0 && bydata[8] <= 8) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) BenchiCan.this.iRadarArray_WT[bydata[8]];
                            } else if (bydata[8] == -1) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) BenchiCan.this.iRadarArray_WT[0];
                            }
                            if (bydata[9] >= 0 && bydata[9] <= 8) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) BenchiCan.this.iRadarArray_WT[bydata[9]];
                            } else if (bydata[9] == -1) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) BenchiCan.this.iRadarArray_WT[0];
                            }
                            if (bydata[2] > 0 && bydata[2] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) BenchiCan.this.iRadarArray_WT[bydata[2]];
                            } else if (bydata[2] == -1) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) BenchiCan.this.iRadarArray_WT[0];
                            }
                            if (bydata[3] > 0 && bydata[3] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) BenchiCan.this.iRadarArray_WT[bydata[3]];
                            } else if (bydata[3] == -1) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) BenchiCan.this.iRadarArray_WT[0];
                            }
                            if (bydata[4] > 0 && bydata[4] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) BenchiCan.this.iRadarArray_WT[bydata[4]];
                            } else if (bydata[4] == -1) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) BenchiCan.this.iRadarArray_WT[0];
                            }
                            if (bydata[5] > 0 && bydata[5] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) BenchiCan.this.iRadarArray_WT[bydata[5]];
                            } else if (bydata[5] == -1) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) BenchiCan.this.iRadarArray_WT[0];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                Log.i(BenchiCan.TAG, "OnHandleCanSswtRadarCmd: " + BaseCanNew.mApp.getEvtService().IsBackCarConneted());
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(BenchiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    Log.i(BenchiCan.TAG, "OnHandleCanSswtRadarCmdwwwwwww" + EventUtils.bytesToHexString(bArr));
                                }
                            } catch (RemoteException e2) {
                                e2.printStackTrace();
                            }
                        }

                        public void OnHandleCanSswtVersionCmd(byte[] bydata) {
                            Log.i(BenchiCan.TAG, "OnHandleCanSswtVersionCmd: " + EventUtils.bytesToHexString(bydata));
                            String str = new String(bydata, 3, bydata.length - 4);
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCanNew.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanCarSswtCmd(byte[] bydata) {
                            BenchiCan.this.iCarSpeed = ((bydata[6] & 255) * 256) + (bydata[7] & 255);
                            byte[] bArr = {(byte) BenchiCan.this.iCarSpeed, bydata[4], bydata[5]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanDetilSswtCmd(byte[] bydata) {
                            Log.i(BenchiCan.TAG, "OnHandleCanDetilSswtCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[4] & 128) > 0) {
                                BenchiCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                BenchiCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                BenchiCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                BenchiCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                BenchiCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                BenchiCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                BenchiCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                BenchiCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                BenchiCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                BenchiCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (BenchiCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (BenchiCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (BenchiCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (BenchiCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (BenchiCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                BenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanBasicSswtCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(BenchiCan.TAG, "OnHandleCanBasicSswtCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[5] == 1) {
                                if (bydata[4] == 0) {
                                    BaseCanNew.g_byKeyVal = 0;
                                } else if (bydata[4] == 1) {
                                    BaseCanNew.g_byKeyVal = 18;
                                } else if (bydata[4] == 2) {
                                    BaseCanNew.g_byKeyVal = 19;
                                } else if (bydata[4] == 3) {
                                    BaseCanNew.g_byKeyVal = 17;
                                } else if (bydata[4] == 4) {
                                    BaseCanNew.g_byKeyVal = 55;
                                } else if (bydata[4] == 5) {
                                    BaseCanNew.g_byKeyVal = 23;
                                } else if (bydata[4] == 6) {
                                    BaseCanNew.g_byKeyVal = 22;
                                } else if (bydata[4] == 8) {
                                    BaseCanNew.g_byKeyVal = 3;
                                } else if (bydata[4] == 9) {
                                    BaseCanNew.g_byKeyVal = 2;
                                } else if (bydata[4] == 16) {
                                    BaseCanNew.g_byKeyVal = 9;
                                } else if (bydata[4] == 15) {
                                    BaseCanNew.g_byKeyVal = 6;
                                }
                            }
                            if (BaseCanNew.g_byKeyVal != 0) {
                                Log.i(BenchiCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                                if (BaseCanNew.mApp != null) {
                                    BenchiCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                }
                                BaseCanNew.g_byKeyVal = 0;
                            }
                            BaseCanNew.m_iWheelTrackData = (bydata[9] & 255) | ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            Log.i(BenchiCan.TAG, "WheelTrackTmp: " + i);
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCanNew.BIT_ON((SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData) / 14, 7);
                                Log.i(BenchiCan.TAG, "OnHandleCanBasicSswtCmdsss:1 " + iBIT_ON);
                            } else {
                                iBIT_ON = i / 14;
                                Log.i(BenchiCan.TAG, "OnHandleCanBasicSswtCmdsss:2 " + iBIT_ON);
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

                        public void OnHandleCanBasicStatusCmd_WT(byte[] bydata) {
                            Log.i(BenchiCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 252);
                            if (BenchiCan.this.mCustomerType != 1 && BenchiCan.this.mCustomerType != 2) {
                                if ((bydata[4] & 128) > 0) {
                                    BenchiCan.m_stBasicInfo.bDoorFRightOn = false;
                                } else {
                                    BenchiCan.m_stBasicInfo.bDoorFRightOn = true;
                                }
                                if ((bydata[4] & 64) > 0) {
                                    BenchiCan.m_stBasicInfo.bDoorFLeftOn = false;
                                } else {
                                    BenchiCan.m_stBasicInfo.bDoorFLeftOn = true;
                                }
                                if ((bydata[4] & 32) > 0) {
                                    BenchiCan.m_stBasicInfo.bDoorRRightOn = false;
                                } else {
                                    BenchiCan.m_stBasicInfo.bDoorRRightOn = true;
                                }
                                if ((bydata[4] & 16) > 0) {
                                    BenchiCan.m_stBasicInfo.bDoorRLeftOn = false;
                                } else {
                                    BenchiCan.m_stBasicInfo.bDoorRLeftOn = true;
                                }
                                if ((bydata[4] & 8) > 0) {
                                    BenchiCan.m_stBasicInfo.bBCMCoverOn = false;
                                } else {
                                    BenchiCan.m_stBasicInfo.bBCMCoverOn = true;
                                }
                            } else {
                                if ((bydata[4] & 128) > 0) {
                                    BenchiCan.m_stBasicInfo.bDoorFRightOn = true;
                                } else {
                                    BenchiCan.m_stBasicInfo.bDoorFRightOn = false;
                                }
                                if ((bydata[4] & 64) > 0) {
                                    BenchiCan.m_stBasicInfo.bDoorFLeftOn = true;
                                } else {
                                    BenchiCan.m_stBasicInfo.bDoorFLeftOn = false;
                                }
                                if ((bydata[4] & 32) > 0) {
                                    BenchiCan.m_stBasicInfo.bDoorRRightOn = true;
                                } else {
                                    BenchiCan.m_stBasicInfo.bDoorRRightOn = false;
                                }
                                if ((bydata[4] & 16) > 0) {
                                    BenchiCan.m_stBasicInfo.bDoorRLeftOn = true;
                                } else {
                                    BenchiCan.m_stBasicInfo.bDoorRLeftOn = false;
                                }
                                if ((bydata[4] & 8) > 0) {
                                    BenchiCan.m_stBasicInfo.bBCMCoverOn = true;
                                } else {
                                    BenchiCan.m_stBasicInfo.bBCMCoverOn = false;
                                }
                            }
                            if (BenchiCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (BenchiCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (BenchiCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (BenchiCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (BenchiCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                BenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd_Macan(byte[] bydata) {
                            Log.i(BenchiCan.TAG, "OnHandleCanBackRadarInfoCmd_Macan: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_stHeadRadarInfo[0] = (byte) (((double) (bydata[3] & 255)) / 1.5d);
                            BaseCanNew.m_stHeadRadarInfo[1] = (byte) (((double) (bydata[4] & 255)) / 1.5d);
                            BaseCanNew.m_stHeadRadarInfo[2] = (byte) (((double) (bydata[5] & 255)) / 1.5d);
                            BaseCanNew.m_stHeadRadarInfo[3] = (byte) (((double) (bydata[6] & 255)) / 1.5d);
                            BaseCanNew.m_stBackRadarInfo[0] = (byte) (((double) (bydata[7] & 255)) / 1.5d);
                            BaseCanNew.m_stBackRadarInfo[1] = (byte) (((double) (bydata[8] & 255)) / 1.5d);
                            BaseCanNew.m_stBackRadarInfo[2] = (byte) (((double) (bydata[9] & 255)) / 1.5d);
                            BaseCanNew.m_stBackRadarInfo[3] = (byte) (((double) (bydata[10] & 255)) / 1.5d);
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                                try {
                                    if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                        try {
                                            EventUtils.sendBroadcastRadar(BenchiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                        } catch (RemoteException e) {
                                            e = e;
                                            e.printStackTrace();
                                        }
                                    }
                                } catch (RemoteException e2) {
                                    e = e2;
                                }
                            }
                        }

                        public void OnHandleCanKeyCmd_Macan(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(BenchiCan.TAG, "iCanCar_button Macan == " + BaseCanNew.iCanCar_button);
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
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 6;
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
                                } else if (BaseCanNew.iCanCar_button == 4) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 114;
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(BenchiCan.TAG, "Can key Num WT== " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                BenchiCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanKeyCmd_WT(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(BenchiCan.TAG, "iCanCar_button WT == " + BaseCanNew.iCanCar_button);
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
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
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
                            Log.i(BenchiCan.TAG, "Can key Num WT== " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                BenchiCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(BenchiCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCanNew.BIT_ON((SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData) / EventUtils.CARTYPE_OULANDE_NEW_HI, 7);
                            } else {
                                iBIT_ON = i / EventUtils.CARTYPE_OULANDE_NEW_HI;
                            }
                            BaseCanNew.sendBroadcastCanDataExtra(BenchiCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(BenchiCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) BenchiCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) BenchiCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) BenchiCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) BenchiCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(BenchiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(BenchiCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 8) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) BenchiCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 8) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) BenchiCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 8) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) BenchiCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 8) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) BenchiCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(BenchiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(BenchiCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 21) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 22) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 82) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 83) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 90) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 135) {
                                            BaseCanNew.g_byKeyVal = 1;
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
                                } else if (BaseCanNew.iCanCar_button == 7) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BenchiCan.this.SendAvmMode(1);
                                    } else if (BaseCanNew.receive_can_key_time == 30) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BenchiCan.this.SendAvmMode(2);
                                    }
                                } else if (BaseCanNew.iCanCar_button == 3) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 8;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 4) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 7;
                                    }
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(BenchiCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                BenchiCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 252);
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
                            Log.i(BenchiCan.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if ((bydata[7] & 128) > 0) {
                                BenchiCan.m_stBasicInfo.bBenzLeftDoorOn = true;
                            } else {
                                BenchiCan.m_stBasicInfo.bBenzLeftDoorOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                BenchiCan.m_stBasicInfo.bBenzRightDoorOn = true;
                            } else {
                                BenchiCan.m_stBasicInfo.bBenzRightDoorOn = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                BenchiCan.m_stBasicInfo.bBenzAKeyOn = true;
                            } else {
                                BenchiCan.m_stBasicInfo.bBenzAKeyOn = false;
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                BenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            BenchiCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String string;
                            String string2;
                            int i;
                            int i2;
                            int i3;
                            String string3;
                            Log.i(BenchiCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 12) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                BenchiCan.this.mCarAirState.bAirOn = true;
                            } else {
                                BenchiCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                BenchiCan.this.mCarAirState.bAcOn = true;
                            } else {
                                BenchiCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                BenchiCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                BenchiCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                BenchiCan.this.mCarAirState.bRest = true;
                            } else {
                                BenchiCan.this.mCarAirState.bRest = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                BenchiCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                BenchiCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                BenchiCan.this.mCarAirState.bDualOn = true;
                            } else {
                                BenchiCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                BenchiCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                BenchiCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            Log.i(BenchiCan.TAG, "******bydata[3] *****: " + ((int) ((byte) (bydata[3] & 255))));
                            Log.i(BenchiCan.TAG, "mCarAirState.bMaxFrontOn: " + BenchiCan.this.mCarAirState.bMaxFrontOn);
                            if ((bydata[3] & 1) > 0) {
                                BenchiCan.this.mCarAirState.bRearOn = true;
                            } else {
                                BenchiCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                BenchiCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                BenchiCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                BenchiCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                BenchiCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                BenchiCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                BenchiCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            BenchiCan.this.mCarAirState.byMaxFunStrengthStall = 5;
                            BenchiCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            int i4 = bydata[5] & 255;
                            int i5 = bydata[9] & 255;
                            String string4 = "--";
                            if (BenchiCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (i4 == 30) {
                                    string3 = BenchiCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i4 == 60) {
                                    string3 = BenchiCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string3 = i4 != 255 ? (((double) i4) * 0.5d) + "°C" : "--";
                                }
                                String strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string3, BenchiCan.this.mbTmpUnitC);
                                if (!BenchiCan.this.mCarAirState.bAirOn) {
                                    strLoadTempText = "";
                                }
                                BenchiCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            } else {
                                if (i4 == 30) {
                                    string = BenchiCan.this.mContext.getString(R.string.lbl_lo);
                                } else {
                                    string = i4 != 60 ? i4 + "°F" : BenchiCan.this.mContext.getString(R.string.lbl_hi);
                                }
                                if (!BenchiCan.this.mCarAirState.bAirOn) {
                                    string = "";
                                }
                                BenchiCan.this.mCarAirState.m_byLeftTemp = string;
                            }
                            if (BenchiCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (i5 == 30) {
                                    string4 = BenchiCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i5 == 60) {
                                    string4 = BenchiCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (i5 != 255) {
                                    string4 = (((double) i5) * 0.5d) + "°C";
                                }
                                BenchiCan.this.mCarAirState.m_byRighTemp = BenchiCan.this.mCarAirState.bAirOn ? EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string4, BenchiCan.this.mbTmpUnitC) : "";
                            } else {
                                if (i5 == 30) {
                                    string2 = BenchiCan.this.mContext.getString(R.string.lbl_lo);
                                } else {
                                    string2 = i5 != 60 ? i5 + "°F" : BenchiCan.this.mContext.getString(R.string.lbl_hi);
                                }
                                BenchiCan.this.mCarAirState.m_byRighTemp = BenchiCan.this.mCarAirState.bAirOn ? string2 : "";
                            }
                            if ((bydata[7] & 4) > 0) {
                                i = 1;
                                BenchiCan.this.mCarAirState.bAcMax = true;
                                i2 = 0;
                            } else {
                                i = 1;
                                i2 = 0;
                                BenchiCan.this.mCarAirState.bAcMax = false;
                            }
                            ArrayCopyUtil.arraycopy(bydata, i2, BenchiCan.mAirDataold, i2, 12);
                            if (Arrays.equals(BenchiCan.mAirData, BenchiCan.mAirDataold)) {
                                i3 = i2;
                            } else {
                                ArrayCopyUtil.arraycopy(BenchiCan.mAirDataold, i2, BenchiCan.mAirData, i2, 12);
                                i3 = i;
                            }
                            if (i3 != 0) {
                                BenchiCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            BenchiCan.this.iCarSpeed = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            byte[] bArr = {(byte) BenchiCan.this.iCarSpeed, BenchiCan.this.byEngineSpeedH, BenchiCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = "";
                            if (BenchiCan.this.mCarType == 92 || BenchiCan.this.mCarType == 93) {
                                if (bydata.length > 11) {
                                    str = ((int) bydata[3]) + "" + ((int) bydata[4]) + "" + (((bydata[5] / 16) * 10) + (bydata[5] % 16)) + "-" + (((bydata[6] / 16) * 10) + (bydata[6] % 16)) + "-" + (((bydata[7] / 16) * 10) + (bydata[7] % 16)) + "V" + ((int) bydata[9]) + ((int) bydata[10]) + ((int) bydata[11]);
                                }
                            } else if (BenchiCan.this.mCustomerType == 2) {
                                str = new String(bydata, 3, bydata.length - 4);
                            } else if (bydata.length > 11) {
                                str = ((int) bydata[3]) + "" + ((int) bydata[4]) + "" + (((bydata[5] / 16) * 10) + (bydata[5] % 16)) + "-" + (((bydata[6] / 16) * 10) + (bydata[6] % 16)) + "-" + (((bydata[7] / 16) * 10) + (bydata[7] % 16)) + "V" + ((int) bydata[9]) + ((int) bydata[10]) + ((int) bydata[11]);
                            }
                            Log.i(BenchiCan.TAG, "strCanVer: " + str);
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

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        byte[] bArr = {-58, 2, -84, 1};
        if (key == 10) {
            bArr[3] = 24;
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (key == 12) {
            bArr[3] = 3;
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (key == 21) {
            bArr[3] = 32;
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (key == 54) {
            bArr[3] = 25;
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (key == 15) {
            bArr[3] = 5;
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (key != 16) {
            switch (key) {
                case 0:
                    bArr[3] = 1;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 1:
                    bArr[3] = 40;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 2:
                    bArr[3] = 39;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 3:
                    bArr[3] = 36;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 4:
                    bArr[3] = 35;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 5:
                    bArr[3] = 38;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 6:
                    bArr[3] = 37;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 7:
                    bArr[3] = 23;
                    SendCmdLstToCanbus(bArr);
                    break;
                case 8:
                    bArr[3] = 1;
                    SendCmdLstToCanbus(bArr);
                    break;
            }
            return;
        }
        bArr[3] = 6;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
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
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[length + 2];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendAvmMode(int iAvmMode) {
        if (this.mAirSupplierID == 1) {
            byte[] bArr = {-58, 2, 2, 1};
            bArr[3] = (byte) iAvmMode;
            SendCmdLstToCanbus(bArr);
        }
        SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_WAKE_UP, 1, 1});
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
        SendMediaInfo(iMode);
        SendRadioInfo(iMode);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            if (this.mAirSupplierID == 9) {
                byte[] bArr = {32, -111, 1, 0, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
                byte radioBand = (byte) mApp.getEvtService().getRadioBand();
                if (radioBand <= 2) {
                    bArr[3] = (byte) (radioBand + 1);
                    String str = String.format("%02d %02d.%02dMHz", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq() / 100), Integer.valueOf(mApp.getEvtService().getRadioFreq() % 100));
                    try {
                        ArrayCopyUtil.arraycopy(str.getBytes("UTF-8"), 0, bArr, 4, str.getBytes("UTF-8").length);
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                    }
                } else {
                    bArr[3] = (byte) (radioBand + 1);
                    String str2 = String.format("%02d %02dKHz", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq()));
                    try {
                        ArrayCopyUtil.arraycopy(str2.getBytes("UTF-8"), 0, bArr, 4, str2.getBytes("UTF-8").length);
                    } catch (UnsupportedEncodingException e2) {
                        e2.printStackTrace();
                    }
                }
                SendSSWTCmdLstToCanbus(bArr);
                return;
            }
            byte[] bArr2 = {EventUtils.CMD_SYS_RTC_TIME, 4, 0, 0, 0, 0};
            if (((byte) mApp.getEvtService().getRadioBand()) <= 2) {
                bArr2[2] = 0;
                bArr2[3] = (byte) mApp.getEvtService().getRadioNum();
                bArr2[4] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr2[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
            } else {
                bArr2[2] = 1;
                bArr2[3] = (byte) mApp.getEvtService().getRadioNum();
                bArr2[4] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr2[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
            }
            SendCmdLstToCanbus(bArr2);
        } catch (RemoteException e3) {
            e3.printStackTrace();
        }
    }

    public void SendSSWTCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        try {
            if (mApp != null && mApp.getEvtService() != null && mApp.getEvtService().isCanUpgradeMode()) {
                return;
            }
        } catch (RemoteException e) {
            e.printStackTrace();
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
        bArr[czData.length + 2] = (byte) (b - 1);
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[length + 2];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    public void SendMediaInfo(int iMode) {
        byte[] bArr = {32, -111, 1, 12, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
        String str = "USB";
        if (iMode == 40) {
            if (this.mAirSupplierID == 9) {
                bArr[3] = 12;
                str = "AUX";
            } else {
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 7});
                str = "";
            }
        } else if (iMode == 1) {
            if (this.mAirSupplierID == 9) {
                bArr[3] = 1;
                str = "Radio";
            } else {
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 1});
                str = "";
            }
        } else if (iMode == 10) {
            if (this.mAirSupplierID == 9) {
                bArr[3] = 13;
            } else {
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 2});
                str = "";
            }
        } else if (iMode == 11) {
            if (this.mAirSupplierID == 9) {
                bArr[3] = 13;
            } else {
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 2});
                str = "";
            }
        } else if (iMode == 6) {
            if (this.mAirSupplierID == 9) {
                bArr[3] = 10;
                str = "Phone";
            } else {
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 7});
                str = "";
            }
        } else if (iMode != 7) {
            if (iMode == 9) {
                if (this.mAirSupplierID == 9) {
                    bArr[3] = 8;
                    str = "TV";
                } else {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 7});
                }
            } else if (this.mAirSupplierID == 9) {
                bArr[3] = 12;
                str = "AUX";
            } else {
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 7});
            }
            str = "";
        } else if (this.mAirSupplierID == 9) {
            bArr[3] = 10;
            str = "AD2P";
        } else {
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 7});
            str = "";
        }
        if (this.mAirSupplierID == 9) {
            try {
                ArrayCopyUtil.arraycopy(str.getBytes("UTF-8"), 0, bArr, 4, str.getBytes("UTF-8").length);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            SendSSWTCmdLstToCanbus(bArr);
        }
    }

    public void SendBTDataToCan() {
        if (this.mCarType == 92 || this.mCarType == 93) {
            return;
        }
        Log.i(TAG, "ConTract num mStrTelNum len = " + this.mStrTelNum.length());
        byte[] bArr = new byte[this.mStrTelNum.length() + 4];
        bArr[0] = -123;
        bArr[1] = (byte) (this.mStrTelNum.length() + 2);
        if (this.mBTConnectState >= 4) {
            bArr[2] = 1;
        } else {
            bArr[2] = 0;
        }
        bArr[3] = -1;
        byte[] bytes = null;
        try {
            bytes = this.mStrTelNum.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        if (bytes != null) {
            Log.i(TAG, "ConTract num data len = " + bytes.length);
            ArrayCopyUtil.arraycopy(bytes, 0, bArr, 4, this.mStrTelNum.length());
            SendCmdLstToCanbus(bArr);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleBTPhoneNumEvent(String phoneNum) {
        this.mStrTelNum = phoneNum;
        SendBTDataToCan();
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleMCUButtonKeyEvent(int key, int state) {
        Log.i(TAG, "key state = " + key + " | " + state);
        if (state != 1 && state != 2) {
            if (state == 0) {
                sendKspPorschekey(this.iHostBtnKey, (byte) 0);
                return;
            }
            return;
        }
        if (key == 2) {
            this.iHostBtnKey = 15;
        } else if (key == 3) {
            this.iHostBtnKey = 16;
        } else if (key == 4) {
            this.iHostBtnKey = 13;
        } else if (key == 1) {
            this.iHostBtnKey = 24;
        }
        if (state == 1) {
            sendKspPorschekey(this.iHostBtnKey, (byte) 1);
        } else if (state == 2) {
            sendKspPorschekey(this.iHostBtnKey, (byte) 2);
        }
    }

    public void sendKspPorschekey(int key, byte keyState) {
        SendCmdLstToCanbus(new byte[]{-124, 2, (byte) (key & 255), keyState});
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleKSPPorscheCarKeyEvent(int key) {
        Message messageObtainMessage = this.mHandler.obtainMessage();
        messageObtainMessage.what = WHAT_KSP_PORSCHE_CAR_KEY_EVT;
        messageObtainMessage.arg1 = key;
        this.mHandler.sendMessage(messageObtainMessage);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendBackcarInfoToCan() {
        if (this.mProvider.getRecordInteger("Sys_Backcar_type_key_set", 0) == 0) {
            sendCar8836Info(this.SEND_8836_BACK_LVDS);
        } else {
            sendCar8836Info(this.SEND_8836_BACK);
        }
    }

    public void sendCar8836Info(int key) {
        Log.i(TAG, "sendCar8836Info:" + key);
        SendCmdLstToCanbus(new byte[]{-123, 1, (byte) (key & 255)});
    }

    public void sendSysRTCTimerToRWRX5Can() {
        byte[] bArr = {10, -53, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        bArr[8] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr[9] = (byte) (i2 + 1);
        bArr[10] = (byte) i3;
        bArr[3] = (byte) calendar.get(11);
        bArr[4] = (byte) calendar.get(12);
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[7] = 1;
        } else {
            bArr[7] = 0;
        }
        bArr[11] = 1;
        SendSSWTCmdLstToCanbus(bArr);
    }
}
