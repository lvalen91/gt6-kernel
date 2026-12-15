package com.szchoiceway.canbus.FocusCanbus;

import android.content.Context;
import android.content.Intent;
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
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class FordYemaXPCan extends BaseCanNew {
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_CAR_BASIC_INFO_CMD = 36;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_SPPEED_INFO_CMD = 65;
    public static final byte CAN_VERSION_INFO_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 38;
    private static final String TAG = "FordYemaXPCan";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static int mCurLamp;
    private boolean bSimple360Switch;
    private int iLeftTempVal;
    int iOutsideTmpBK;
    public int[] iRadarArray;
    public int[] iRadarArray3;
    private int iRightTempVal;
    private Handler mHandler;
    private boolean mIsManualAir;
    private boolean mLeftLightOn;
    private int mRequestNum;
    private boolean mRightLightOn;
    private boolean mShowRearAir;
    public int m_byRearLeftTemp;
    private View mlytHighLanderRearAir;
    private String outsideTempOld;
    private static byte[] mAirDataold = new byte[12];
    private static byte[] mAirData = new byte[12];
    private static byte[] mSeatData = new byte[14];
    public static com.szchoiceway.canbus.FengTian.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FengTian.stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];

    static /* synthetic */ int access$208(FordYemaXPCan fordYemaXPCan) {
        int i = fordYemaXPCan.mRequestNum;
        fordYemaXPCan.mRequestNum = i + 1;
        return i;
    }

    public FordYemaXPCan(Context context) {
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
        this.iRadarArray3 = new int[9];
        this.mRequestNum = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FordYemaXPCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                switch (msg.what) {
                    case 4146:
                        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                        intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                        FordYemaXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        FordYemaXPCan.this.mHandler.removeMessages(4146);
                        break;
                    case FordYemaXPCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                        if (FordYemaXPCan.this.bFirstPowerOn) {
                            FordYemaXPCan.this.bFirstPowerOn = false;
                            FordYemaXPCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                            FordYemaXPCan.this.sendQToCan((byte) 41, (byte) 0);
                            FordYemaXPCan.this.sendQToCan((byte) 36, (byte) 0);
                            FordYemaXPCan.this.sendQToCan((byte) 65, (byte) 0);
                            FordYemaXPCan.this.LoadCanSndSetLkss();
                            FordYemaXPCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 7, (byte) FordYemaXPCan.m_stBasicInfo.iMainVol});
                            FordYemaXPCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 1, (byte) FordYemaXPCan.m_stBasicInfo.iFADVol});
                            FordYemaXPCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 2, (byte) FordYemaXPCan.m_stBasicInfo.iBALVol});
                            FordYemaXPCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 4, (byte) FordYemaXPCan.m_stBasicInfo.iBassVol});
                            FordYemaXPCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 5, (byte) FordYemaXPCan.m_stBasicInfo.iTrebleVol});
                            FordYemaXPCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 6, (byte) FordYemaXPCan.m_stBasicInfo.iMiddleVol});
                            FordYemaXPCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 9, (byte) FordYemaXPCan.m_stBasicInfo.byLoopbacksoundVal});
                        }
                        if (FordYemaXPCan.this.mRequestNum < 3) {
                            FordYemaXPCan.access$208(FordYemaXPCan.this);
                            FordYemaXPCan.this.sendQToCan((byte) 41, (byte) 0);
                            FordYemaXPCan.this.sendQToCan((byte) 36, (byte) 0);
                            FordYemaXPCan.this.sendQToCan((byte) 65, (byte) 0);
                        }
                        FordYemaXPCan.this.mHandler.removeMessages(FordYemaXPCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                        FordYemaXPCan.this.mHandler.sendEmptyMessageDelayed(FordYemaXPCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                        break;
                    case FordYemaXPCan.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                        FordYemaXPCan.this.sendSysRTCTimerToCan();
                        FordYemaXPCan.this.mHandler.removeMessages(FordYemaXPCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                        FordYemaXPCan.this.mHandler.sendEmptyMessageDelayed(FordYemaXPCan.WHAT_SEND_ARM_SYS_TIME_EVT, 60000L);
                        break;
                }
            }
        };
        int[] iArr = this.iRadarArray3;
        iArr[0] = 160;
        iArr[1] = 20;
        iArr[2] = 40;
        iArr[3] = 60;
        iArr[4] = 80;
        iArr[5] = 110;
        iArr[6] = 140;
        iArr[7] = 140;
        iArr[8] = 140;
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 2000L);
        Log.i(TAG, "***Create****");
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
    public int getAirLayoutId() {
        return (this.mCarType == 46 || this.mLogoType == 163) ? R.layout.activity_yema_air_hi : R.layout.activity_yema_air_low;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendSysRTCTimerToCan() {
        byte[] bArr = {EventUtils.MCU_KEY_RAIDO_BND, 3, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[2] = (byte) calendar.get(11);
        bArr[3] = (byte) calendar.get(12);
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[4] = 0;
        } else {
            if (calendar.get(9) == 0) {
                bArr[4] = (byte) (bArr[4] | 0);
            } else {
                bArr[4] = (byte) (bArr[4] | 128);
            }
            bArr[4] = (byte) (bArr[4] | 64);
        }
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.FordYemaXPCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    FordYemaXPCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FordYemaXPCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                FordYemaXPCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(FordYemaXPCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 32) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 38) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b != 65) {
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
                                }
                                return;
                            }
                            OnHandleCanCarSpeedInfoCmd(bydata);
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(FordYemaXPCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCanNew.BIT_ON((SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData) / 138, 7);
                            } else {
                                iBIT_ON = i / 138;
                            }
                            if (BaseCanNew.mApp != null) {
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(FordYemaXPCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0) {
                                    BaseCanNew.m_stBackRadarInfo[i] = (byte) FordYemaXPCan.this.iRadarArray3[0];
                                } else if (b == 1) {
                                    BaseCanNew.m_stBackRadarInfo[i] = (byte) FordYemaXPCan.this.iRadarArray3[1];
                                } else if (b == 7) {
                                    BaseCanNew.m_stBackRadarInfo[i] = (byte) FordYemaXPCan.this.iRadarArray3[2];
                                } else if (b == 13) {
                                    BaseCanNew.m_stBackRadarInfo[i] = (byte) FordYemaXPCan.this.iRadarArray3[3];
                                } else if (b == 19) {
                                    BaseCanNew.m_stBackRadarInfo[i] = (byte) FordYemaXPCan.this.iRadarArray3[4];
                                } else if (b == 25) {
                                    BaseCanNew.m_stBackRadarInfo[i] = (byte) FordYemaXPCan.this.iRadarArray3[5];
                                } else if (b == 31) {
                                    BaseCanNew.m_stBackRadarInfo[i] = (byte) FordYemaXPCan.this.iRadarArray3[6];
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3], BaseCanNew.m_stLeftRadarInfo[0], BaseCanNew.m_stLeftRadarInfo[1], BaseCanNew.m_stLeftRadarInfo[2], BaseCanNew.m_stLeftRadarInfo[3], BaseCanNew.m_stRightRadarInfo[0], BaseCanNew.m_stRightRadarInfo[1], BaseCanNew.m_stRightRadarInfo[2], BaseCanNew.m_stRightRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(FordYemaXPCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(FordYemaXPCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0) {
                                    BaseCanNew.m_stHeadRadarInfo[i] = (byte) FordYemaXPCan.this.iRadarArray3[0];
                                } else if (b == 1) {
                                    BaseCanNew.m_stHeadRadarInfo[i] = (byte) FordYemaXPCan.this.iRadarArray3[1];
                                } else if (b == 7) {
                                    BaseCanNew.m_stHeadRadarInfo[i] = (byte) FordYemaXPCan.this.iRadarArray3[2];
                                } else if (b == 13) {
                                    BaseCanNew.m_stHeadRadarInfo[i] = (byte) FordYemaXPCan.this.iRadarArray3[3];
                                } else if (b == 19) {
                                    BaseCanNew.m_stHeadRadarInfo[i] = (byte) FordYemaXPCan.this.iRadarArray3[4];
                                } else if (b == 25) {
                                    BaseCanNew.m_stHeadRadarInfo[i] = (byte) FordYemaXPCan.this.iRadarArray3[5];
                                } else if (b == 31) {
                                    BaseCanNew.m_stHeadRadarInfo[i] = (byte) FordYemaXPCan.this.iRadarArray3[6];
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3], BaseCanNew.m_stLeftRadarInfo[0], BaseCanNew.m_stLeftRadarInfo[1], BaseCanNew.m_stLeftRadarInfo[2], BaseCanNew.m_stLeftRadarInfo[3], BaseCanNew.m_stRightRadarInfo[0], BaseCanNew.m_stRightRadarInfo[1], BaseCanNew.m_stRightRadarInfo[2], BaseCanNew.m_stRightRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(FordYemaXPCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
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
                                    Log.i(FordYemaXPCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                            try {
                                                if (BaseCanNew.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCanNew.g_byKeyVal = 22;
                                                } else {
                                                    BaseCanNew.g_byKeyVal = 2;
                                                }
                                            } catch (RemoteException e) {
                                                e.printStackTrace();
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            try {
                                                if (BaseCanNew.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCanNew.g_byKeyVal = 23;
                                                } else {
                                                    BaseCanNew.g_byKeyVal = 3;
                                                }
                                            } catch (RemoteException e2) {
                                                e2.printStackTrace();
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            try {
                                                if (BaseCanNew.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCanNew.g_byKeyVal = 23;
                                                } else {
                                                    BaseCanNew.g_byKeyVal = 3;
                                                }
                                            } catch (RemoteException e3) {
                                                e3.printStackTrace();
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            try {
                                                if (BaseCanNew.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCanNew.g_byKeyVal = 22;
                                                } else {
                                                    BaseCanNew.g_byKeyVal = 3;
                                                }
                                            } catch (RemoteException e4) {
                                                e4.printStackTrace();
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 14) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 15) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 16) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 17) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 18) {
                                            BaseCanNew.g_byKeyVal = 28;
                                        } else if (BaseCanNew.iCanCar_button == 19) {
                                            BaseCanNew.g_byKeyVal = 116;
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
                            Log.i(FordYemaXPCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                FordYemaXPCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(FordYemaXPCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                FordYemaXPCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                FordYemaXPCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                FordYemaXPCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                FordYemaXPCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                FordYemaXPCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                FordYemaXPCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                FordYemaXPCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                FordYemaXPCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                FordYemaXPCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                FordYemaXPCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                FordYemaXPCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                FordYemaXPCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (FordYemaXPCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (FordYemaXPCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (FordYemaXPCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (FordYemaXPCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (FordYemaXPCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (FordYemaXPCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2) & 255);
                            }
                            Log.i(FordYemaXPCan.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                FordYemaXPCan.this.mContext.sendBroadcast(intent);
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            Log.i(FordYemaXPCan.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            if (b == 1) {
                                if ((bydata[8] & 32) > 0) {
                                    Log.i(FordYemaXPCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                    FordYemaXPCan.this.mContext.sendBroadcast(intent);
                                    return;
                                }
                                Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                FordYemaXPCan.this.mContext.sendBroadcast(intent2);
                                return;
                            }
                            if (b != 2) {
                                if (b != 3) {
                                    return;
                                }
                                FordYemaXPCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                                FordYemaXPCan.this.byEngineSpeedL = (byte) (bydata[5] & 255);
                                byte[] bArr = {(byte) FordYemaXPCan.this.iCarSpeed, FordYemaXPCan.this.byEngineSpeedH, FordYemaXPCan.this.byEngineSpeedL};
                                Intent intent3 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent3.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                                FordYemaXPCan.this.mContext.sendBroadcast(intent3);
                                return;
                            }
                            Log.i(FordYemaXPCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                            FordYemaXPCan fordYemaXPCan = FordYemaXPCan.this;
                            com.szchoiceway.canbus.FengTian.stBasicInfo stbasicinfo = FordYemaXPCan.m_stBasicInfo;
                            int i = (((bydata[15] & 255) * 256) + (bydata[16] & 255)) / 100;
                            stbasicinfo.iSpeedVal = i;
                            fordYemaXPCan.iCarSpeed = i;
                            byte[] bArr2 = {(byte) FordYemaXPCan.this.iCarSpeed, FordYemaXPCan.this.byEngineSpeedH, FordYemaXPCan.this.byEngineSpeedL};
                            Intent intent4 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent4.putExtra("EventUtils.CAR_CAN_DATA", bArr2);
                            FordYemaXPCan.this.mContext.sendBroadcast(intent4);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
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

    public static com.szchoiceway.canbus.FengTian.stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        switch (key) {
            case 0:
                sendVWAirKey(1);
                break;
            case 1:
                sendVWAirKey(20);
                break;
            case 2:
                sendVWAirKey(21);
                break;
            case 3:
                sendVWAirKey(9);
                break;
            case 4:
                sendVWAirKey(10);
                break;
            case 5:
                if (this.mCarType == 45) {
                    sendVWAirKey(9);
                } else {
                    sendVWAirKey(11);
                }
                break;
            case 6:
                if (this.mCarType == 45) {
                    sendVWAirKey(10);
                } else {
                    sendVWAirKey(12);
                }
                break;
            case 7:
                sendVWAirKey(2);
                break;
            case 8:
                sendVWAirKey(16);
                break;
            case 9:
                sendVWAirKey(39);
                break;
            case 10:
                sendVWAirKey(8);
                break;
            case 12:
                sendVWAirKey(35);
                break;
            case 15:
                sendVWAirKey(38);
                break;
            case 16:
                sendVWAirKey(4);
                break;
            case 17:
                sendVWAirKey(45);
                break;
            case 18:
                sendVWAirKey(13);
                break;
            case 19:
                sendVWAirKey(46);
                break;
            case 20:
                sendVWAirKey(14);
                break;
            case 22:
                sendVWAirKey(3);
                break;
            case 23:
                sendVWAirKey(29);
                break;
            case 24:
                sendVWAirKey(31);
                break;
        }
    }

    void sendVWAirKey(int key) {
        Log.i(TAG, "sendVWAirKey == " + key);
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.VW_KEY_DATA, key);
        this.mContext.sendBroadcast(intent);
    }

    void LoadCanSndSetLkss() {
        if (this.mProvider != null) {
            m_stBasicInfo.iMainVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            m_stBasicInfo.iBALVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 10);
            m_stBasicInfo.iFADVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 10);
            m_stBasicInfo.iBassVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 9);
            m_stBasicInfo.iMiddleVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 9);
            m_stBasicInfo.iTrebleVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 9);
            m_stBasicInfo.byLoopbacksoundVal = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_LOOP_BACK_SOUND_KEY, 0);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void paraseAirDataFromBroadcast(byte[] bydata) {
        String string;
        String string2;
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
        this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        int i3 = bydata[1] & 255;
        Log.i("startAirVoiceStepCtrl", "leftAirData = " + i);
        Log.i("startAirVoiceStepCtrl", "rightAirData = " + i3);
        if (this.mCarType == 45) {
            i3 = bydata[0] & 255;
        }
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
        this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
        int i5 = bydata[2] & 15;
        if (i5 >= 0 && i5 <= 7) {
            this.mCarAirState.byFunStrength = i5;
        }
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
        this.mCarAirState.byLeftColdLevel = (bydata[3] >> 2) & 3;
        this.mCarAirState.byRightColdLevel = (bydata[3] >> 6) & 3;
        this.mCarAirState.bSmallAutoOn = (bydata[4] & 1) > 0;
        this.mCarAirState.bAcOn = (bydata[4] & 2) > 0;
        this.mCarAirState.bDualOn = (bydata[4] & 4) > 0;
        this.mCarAirState.bAcMax = (bydata[4] & 16) > 0;
        this.mCarAirState.bMaxFrontOn = (bydata[4] & 128) > 0;
        this.mCarAirState.bRearOn = (bydata[4] & 64) > 0;
        int i6 = bydata[5] & 3;
        if (i6 == 1) {
            this.mCarAirState.bOutCircleOn = true;
        } else if (i6 != 2 && i6 == 3) {
            this.mCarAirState.bOutCircleOn = false;
        } else {
            this.mCarAirState.bOutCircleOn = false;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.m_byLeftTemp = "";
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.bDualOn = false;
        }
        if (this.mCarType == 45) {
            if ((bydata[5] & 32) > 0) {
                iCAN_RECE_BUTTON_FLAG = 1;
                receive_can_key_time++;
                g_byKeyVal = 16;
                if (receive_can_key_time == 4) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                    g_byKeyVal = 17;
                }
                if (iCAN_RECE_BUTTON_FLAG != 0 || g_byKeyVal == 0) {
                    return;
                }
                Log.i(TAG, "Yema Can key Num == " + g_byKeyVal);
                if (mApp != null) {
                    sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                }
                g_byKeyVal = 0;
                return;
            }
            receive_can_key_time = 0;
            if (iCAN_RECE_BUTTON_FLAG == 1) {
                iCAN_RECE_BUTTON_FLAG = 0;
            }
            if (iCAN_RECE_BUTTON_FLAG != 0 || g_byKeyVal == 0) {
                return;
            }
            Log.i(TAG, "Yema Can key Num release == " + g_byKeyVal);
            if (mApp != null) {
                sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
            }
            g_byKeyVal = 0;
        }
    }
}
