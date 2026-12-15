package com.szchoiceway.canbus.XianDai;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class XinChengXianDaiCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 106;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_OUTSIDE_TEMP_INFO_CMD = 39;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 103;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 104;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 38;
    private static final String TAG = "XinChengXianDaiCan";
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
    private Handler mHandler;
    private boolean mIsManualAir;
    private boolean mLeftLightOn;
    private boolean mRightLightOn;
    private boolean mShowRearAir;
    public int m_byRearLeftTemp;
    private View mlytHighLanderRearAir;
    private String outsideTempOld;
    private static byte[] mAirDataold = new byte[9];
    private static byte[] mAirData = new byte[9];
    private static byte[] mSeatData = new byte[14];
    public static com.szchoiceway.canbus.FengTian.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FengTian.stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_xiandai_xc;
    }

    public XinChengXianDaiCan(Context context) {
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
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.XianDai.XinChengXianDaiCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    XinChengXianDaiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    XinChengXianDaiCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != XinChengXianDaiCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                try {
                    if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                        XinChengXianDaiCan.this.sendQToCanbnr((byte) 38);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                if (XinChengXianDaiCan.this.mAirSupplierID != 0) {
                    XinChengXianDaiCan.this.mHandler.removeMessages(XinChengXianDaiCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                    XinChengXianDaiCan.this.mHandler.sendEmptyMessageDelayed(XinChengXianDaiCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                }
                if (XinChengXianDaiCan.this.bFirstPowerOn) {
                    XinChengXianDaiCan.this.bFirstPowerOn = false;
                    XinChengXianDaiCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    XinChengXianDaiCan.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                    XinChengXianDaiCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                    XinChengXianDaiCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    XinChengXianDaiCan.this.sendQToCan((byte) 48, (byte) 0);
                    XinChengXianDaiCan.this.sendQToCan((byte) 36, (byte) 0);
                    XinChengXianDaiCan.this.sendQToCan((byte) 33, (byte) 0);
                    XinChengXianDaiCan.this.LoadCanSndSet();
                    XinChengXianDaiCan.this.sendOldCrownAmp();
                }
            }
        };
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

    void LoadCanSndSet() {
        if (this.mProvider != null) {
            m_stBasicInfo.iVolume = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            m_stBasicInfo.iBalance = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 10);
            m_stBasicInfo.iFader = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 10);
            m_stBasicInfo.iBass = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 10);
            m_stBasicInfo.iMiddle = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 10);
            m_stBasicInfo.iTreble = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 10);
        }
    }

    public void sendOldCrownAmp() {
        Log.i(TAG, "sendOldCrownAmp:");
        byte[] bArr = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 10, 10, 10, 10, 10};
        if (m_stBasicInfo.bAmplifier) {
            bArr[2] = 0;
        } else {
            bArr[2] = 0;
        }
        bArr[3] = (byte) m_stBasicInfo.iFader;
        bArr[4] = (byte) m_stBasicInfo.iBalance;
        bArr[5] = (byte) m_stBasicInfo.iTreble;
        bArr[6] = (byte) m_stBasicInfo.iMiddle;
        bArr[7] = (byte) m_stBasicInfo.iBass;
        SendCmdLstToCanbus(bArr);
        byte[] bArr2 = {-60, 1, 0};
        if (m_stBasicInfo.iVolume == 0) {
            bArr2[2] = -128;
        } else {
            bArr2[2] = (byte) m_stBasicInfo.iVolume;
        }
        SendCmdLstToCanbus(bArr2);
    }

    public void sendQToCan(byte byItem, byte byItemArgument) {
        byte[] bArr = {-112, 2, 51, 0};
        bArr[2] = byItem;
        bArr[3] = byItemArgument;
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCanbnr(byte byItem) {
        byte[] bArr = {-112, 1, 38};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.XianDai.XinChengXianDaiCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    XinChengXianDaiCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.XianDai.XinChengXianDaiCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                XinChengXianDaiCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(XinChengXianDaiCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 38) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 39) {
                                OnHandleCanOutSideTempCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 106) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 103) {
                                OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b != 104) {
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
                            OnHandleCanCarEngineSpeedCmd(bydata);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            XinChengXianDaiCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            XinChengXianDaiCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) XinChengXianDaiCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            XinChengXianDaiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            int i;
                            Log.i(XinChengXianDaiCan.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(XinChengXianDaiCan.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if (bydata[3] == 2) {
                                i = 128;
                                Log.i(XinChengXianDaiCan.TAG, "TurnLight Right On: ");
                            } else {
                                i = 0;
                                Log.i(XinChengXianDaiCan.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                            XinChengXianDaiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanOutSideTempCmd(byte[] bydata) {
                            int i;
                            Log.i(XinChengXianDaiCan.TAG, "OnHandleCanOutSideTempCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                i = ((bydata[3] & 255) - 255) - 1;
                            } else {
                                i = bydata[3];
                            }
                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, i + "℃");
                            XinChengXianDaiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(XinChengXianDaiCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = bydata[3] & 255;
                            int i = BaseCanNew.m_iWheelTrackData & 255;
                            if ((BaseCanNew.m_iWheelTrackData & 128) > 0) {
                                iBIT_ON = (255 - BaseCanNew.m_iWheelTrackData) / 3;
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON(i / 3, 7);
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
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) XinChengXianDaiCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) XinChengXianDaiCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) XinChengXianDaiCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) XinChengXianDaiCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(XinChengXianDaiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) XinChengXianDaiCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) XinChengXianDaiCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) XinChengXianDaiCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) XinChengXianDaiCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(XinChengXianDaiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(XinChengXianDaiCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(XinChengXianDaiCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                        } else if (BaseCanNew.iCanCar_button == 8 || BaseCanNew.iCanCar_button == 9 || BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 13) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 14) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 15) {
                                            BaseCanNew.g_byKeyVal = 1;
                                        } else if (BaseCanNew.iCanCar_button == 16) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 18) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 23) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 24) {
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
                                } else if (BaseCanNew.iCanCar_button == 7) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 17;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 3) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 7;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 4) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 8;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 129) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 18;
                                } else if (BaseCanNew.iCanCar_button == 130) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 19;
                                } else if (BaseCanNew.iCanCar_button == 131) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 8;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 132) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 7;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 133) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 8;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 134) {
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
                            Log.i(XinChengXianDaiCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                XinChengXianDaiCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) (bydata[4] & 248);
                            if ((bydata[4] & 2) > 0) {
                                XinChengXianDaiCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                XinChengXianDaiCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[4] & 1) > 0) {
                                XinChengXianDaiCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                XinChengXianDaiCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                XinChengXianDaiCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                XinChengXianDaiCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                XinChengXianDaiCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                XinChengXianDaiCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                XinChengXianDaiCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                XinChengXianDaiCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                XinChengXianDaiCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                XinChengXianDaiCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (XinChengXianDaiCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2) & 255);
                            }
                            if (XinChengXianDaiCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (XinChengXianDaiCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (XinChengXianDaiCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (XinChengXianDaiCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (XinChengXianDaiCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                XinChengXianDaiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(XinChengXianDaiCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                XinChengXianDaiCan.this.mCarAirState.bAirOn = true;
                            } else {
                                XinChengXianDaiCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XinChengXianDaiCan.this.mCarAirState.bAcOn = true;
                            } else {
                                XinChengXianDaiCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XinChengXianDaiCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                XinChengXianDaiCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XinChengXianDaiCan.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                XinChengXianDaiCan.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XinChengXianDaiCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                XinChengXianDaiCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XinChengXianDaiCan.this.mCarAirState.bDualOn = true;
                            } else {
                                XinChengXianDaiCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                XinChengXianDaiCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                XinChengXianDaiCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                XinChengXianDaiCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                XinChengXianDaiCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                XinChengXianDaiCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                XinChengXianDaiCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                XinChengXianDaiCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                XinChengXianDaiCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                XinChengXianDaiCan.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                XinChengXianDaiCan.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            XinChengXianDaiCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if (XinChengXianDaiCan.this.mCarType == 76 || XinChengXianDaiCan.this.mCarType == 77 || XinChengXianDaiCan.this.mCarType == 215 || XinChengXianDaiCan.this.mCarType == 275) {
                                XinChengXianDaiCan.this.mCarAirState.byMaxFunStrengthStall = 8;
                            }
                            setSwitch(bydata[5] & 255, bydata[6] & 255);
                            if ((bydata[7] & 128) > 0) {
                                XinChengXianDaiCan.this.mCarAirState.bAQSInCircle = true;
                            } else {
                                XinChengXianDaiCan.this.mCarAirState.bAQSInCircle = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                XinChengXianDaiCan.this.mCarAirState.bRearOn = true;
                            } else {
                                XinChengXianDaiCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[7] & 2) > 0) {
                                XinChengXianDaiCan.this.mCarAirState.bRearLock = true;
                            } else {
                                XinChengXianDaiCan.this.mCarAirState.bRearLock = false;
                            }
                            boolean z = false;
                            for (int i = 0; i < 8; i++) {
                                if (bydata[i] != XinChengXianDaiCan.mAirDataold[i]) {
                                    z = true;
                                }
                                XinChengXianDaiCan.mAirDataold[i] = bydata[i];
                            }
                            if (z) {
                                if (!XinChengXianDaiCan.this.mCarAirState.bAirOn) {
                                    XinChengXianDaiCan.this.mCarAirState.m_byRighTemp = "";
                                    XinChengXianDaiCan.this.mCarAirState.m_byLeftTemp = "";
                                }
                                XinChengXianDaiCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void setSwitch(int leftAirData, int rightAirData) {
                            String str;
                            String string;
                            String string2;
                            if (leftAirData == 0) {
                                str = "";
                                string = XinChengXianDaiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftAirData == 30) {
                                str = "";
                                string = XinChengXianDaiCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (leftAirData < 1 || leftAirData > 29) {
                                str = "";
                                string = str;
                            } else {
                                str = "";
                                string = ((((double) (leftAirData - 1)) * 0.5d) + 17.5d) + "°C";
                            }
                            XinChengXianDaiCan.this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(XinChengXianDaiCan.this.mContext, string, XinChengXianDaiCan.this.mbTmpUnitC);
                            if (rightAirData == 0) {
                                string2 = XinChengXianDaiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightAirData == 30) {
                                string2 = XinChengXianDaiCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = (rightAirData < 1 || rightAirData > 29) ? str : ((((double) (rightAirData - 1)) * 0.5d) + 17.5d) + "°C";
                            }
                            XinChengXianDaiCan.this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(XinChengXianDaiCan.this.mContext, string2, XinChengXianDaiCan.this.mbTmpUnitC);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            XinChengXianDaiCan xinChengXianDaiCan = XinChengXianDaiCan.this;
                            com.szchoiceway.canbus.FengTian.stBasicInfo stbasicinfo = XinChengXianDaiCan.m_stBasicInfo;
                            int i = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                            stbasicinfo.iSpeedVal = i;
                            xinChengXianDaiCan.iCarSpeed = i;
                            byte[] bArr = {(byte) XinChengXianDaiCan.this.iCarSpeed, XinChengXianDaiCan.this.byEngineSpeedH, XinChengXianDaiCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            XinChengXianDaiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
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
        if (key == 10) {
            sendBuickAirkey(16, (byte) 1);
            sendBuickAirkey(16, (byte) 0);
            return;
        }
        if (key == 12) {
            sendBuickAirkey(25, (byte) 1);
            sendBuickAirkey(25, (byte) 0);
            return;
        }
        if (key == 18) {
            sendBuickAirkey(11, (byte) 1);
            sendBuickAirkey(11, (byte) 0);
            return;
        }
        if (key == 40) {
            sendBuickAirkey(28, (byte) 1);
            sendBuickAirkey(28, (byte) 0);
            return;
        }
        if (key == 42) {
            sendBuickAirkey(33, (byte) 1);
            sendBuickAirkey(33, (byte) 0);
            return;
        }
        if (key == 49) {
            sendBuickAirkey(27, (byte) 1);
            sendBuickAirkey(27, (byte) 0);
            return;
        }
        if (key == 122) {
            sendBuickAirkey(7, (byte) 1);
            sendBuickAirkey(7, (byte) 0);
            return;
        }
        if (key != 123) {
            switch (key) {
                case 0:
                    sendBuickAirkey(1, (byte) 1);
                    sendBuickAirkey(1, (byte) 0);
                    break;
                case 1:
                    sendBuickAirkey(10, (byte) 1);
                    sendBuickAirkey(10, (byte) 0);
                    break;
                case 2:
                    sendBuickAirkey(9, (byte) 1);
                    sendBuickAirkey(9, (byte) 0);
                    break;
                case 3:
                    sendBuickAirkey(3, (byte) 1);
                    sendBuickAirkey(3, (byte) 0);
                    break;
                case 4:
                    sendBuickAirkey(2, (byte) 1);
                    sendBuickAirkey(2, (byte) 0);
                    break;
                case 5:
                    int i = this.mCarType != 17 ? 5 : 3;
                    sendBuickAirkey(i, (byte) 1);
                    sendBuickAirkey(i, (byte) 0);
                    break;
                case 6:
                    int i2 = this.mCarType != 17 ? 4 : 2;
                    sendBuickAirkey(i2, (byte) 1);
                    sendBuickAirkey(i2, (byte) 0);
                    break;
                case 7:
                    sendBuickAirkey(21, (byte) 1);
                    sendBuickAirkey(21, (byte) 0);
                    break;
                case 8:
                    sendBuickAirkey(23, (byte) 1);
                    sendBuickAirkey(23, (byte) 0);
                    break;
                default:
                    switch (key) {
                        case 14:
                            sendBuickAirkey(26, (byte) 1);
                            sendBuickAirkey(26, (byte) 0);
                            break;
                        case 15:
                            sendBuickAirkey(19, (byte) 1);
                            sendBuickAirkey(19, (byte) 0);
                            break;
                        case 16:
                            sendBuickAirkey(20, (byte) 1);
                            sendBuickAirkey(20, (byte) 0);
                            break;
                        default:
                            switch (key) {
                                case 20:
                                    sendBuickAirkey(13, (byte) 1);
                                    sendBuickAirkey(13, (byte) 0);
                                    break;
                                case 21:
                                    sendBuickAirkey(7, (byte) 1);
                                    sendBuickAirkey(7, (byte) 0);
                                    break;
                                case 22:
                                    sendBuickAirkey(18, (byte) 1);
                                    sendBuickAirkey(18, (byte) 0);
                                    break;
                                case 23:
                                    sendBuickAirkey(7, (byte) 1);
                                    sendBuickAirkey(7, (byte) 0);
                                    break;
                                case 24:
                                    sendBuickAirkey(8, (byte) 1);
                                    sendBuickAirkey(8, (byte) 0);
                                    break;
                                case 25:
                                    sendBuickAirkey(32, (byte) 1);
                                    sendBuickAirkey(32, (byte) 0);
                                    break;
                                default:
                                    switch (key) {
                                        case 27:
                                            sendBuickAirkey(33, (byte) 1);
                                            sendBuickAirkey(33, (byte) 0);
                                            break;
                                        case 28:
                                            sendBuickAirkey(41, (byte) 1);
                                            sendBuickAirkey(41, (byte) 0);
                                            break;
                                        case 29:
                                            sendBuickAirkey(40, (byte) 1);
                                            sendBuickAirkey(40, (byte) 0);
                                            break;
                                        case 30:
                                            sendBuickAirkey(39, (byte) 1);
                                            sendBuickAirkey(39, (byte) 0);
                                            break;
                                        case 31:
                                            sendBuickAirkey(38, (byte) 1);
                                            sendBuickAirkey(38, (byte) 0);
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
        sendBuickAirkey(8, (byte) 1);
        sendBuickAirkey(8, (byte) 0);
    }

    void sendBuickAirkey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -32;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[8];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendVolInfoToCan() {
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
}
