package com.szchoiceway.canbus.FordCanbus;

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
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class XinChiFordCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 5;
    public static final byte CAN_AMP_INFO_CMD = 112;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 42;
    public static final byte CAN_BASIC_INFO_CMD = 4;
    public static final byte CAN_CAR_SET_INFO_CMD = 7;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 3;
    public static final byte CAN_CD_CMD = 35;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 43;
    public static final byte CAN_HOST_CAR_INFO_CMD = 96;
    public static final byte CAN_KEY_CMD = 1;
    public static final byte CAN_PANEL_KEY_CMD = 2;
    public static final byte CAN_PARKING_INFO_CMD = 80;
    public static final byte CAN_RADIO_FREQ_CMD = 34;
    public static final byte CAN_RADIO_INFO_CMD = 33;
    public static final byte CAN_REAR_AIR_INFO_CMD = 6;
    public static final byte CAN_SEAT_INFO_CMD = 64;
    public static final byte CAN_VERSION_CMD = 113;
    public static final byte CAN_WHEEL_TRACK_CMD = 9;
    private static final String TAG = "XinChiFordCan";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_REQUEST_SPEED_ENGINH_INFO_EVT = 4232;
    private static final int WHAT_REQUEST_SPEED_INFO_EVT = 4240;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_SYS_TIME_EVT = 4148;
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
    private static byte[] mAirDataold = new byte[10];
    private static byte[] mAirData = new byte[10];
    private static byte[] mRearAirDataold = new byte[6];
    private static byte[] mRearAirData = new byte[6];
    private static byte[] mSeatData = new byte[14];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_ford_f150_with_seathot_xc;
    }

    public XinChiFordCan(Context context) {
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
        this.iRadarArray = new int[8];
        this.iOutsideTmpBK = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.XinChiFordCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                switch (msg.what) {
                    case 4146:
                        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                        intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                        XinChiFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        XinChiFordCan.this.mHandler.removeMessages(4146);
                        break;
                    case XinChiFordCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                        if (XinChiFordCan.this.bFirstPowerOn) {
                            XinChiFordCan.this.bFirstPowerOn = false;
                            XinChiFordCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                            XinChiFordCan.this.sendQToCan((byte) 4);
                            XinChiFordCan.this.sendQToCan((byte) 5);
                            XinChiFordCan.this.sendQToCan((byte) 6);
                            XinChiFordCan.this.sendQToCan((byte) 7);
                            XinChiFordCan.this.sendQToCan((byte) 42);
                            XinChiFordCan.this.sendQToCan((byte) 43);
                            XinChiFordCan.this.sendQToCan((byte) 64);
                            XinChiFordCan.this.sendQToCan((byte) 112);
                            XinChiFordCan.this.sendQToCan((byte) 113);
                            XinChiFordCan.this.sendCarLampInfor(XinChiFordCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_KSP_LAMP_INFO_KEY, 0));
                            XinChiFordCan.this.mHandler.sendEmptyMessageDelayed(XinChiFordCan.WHAT_SEND_SYS_TIME_EVT, 1000L);
                        }
                        break;
                    case XinChiFordCan.WHAT_SEND_SYS_TIME_EVT /* 4148 */:
                        XinChiFordCan.this.sendSysRTCTimerToCan();
                        XinChiFordCan.this.mHandler.removeMessages(XinChiFordCan.WHAT_SEND_SYS_TIME_EVT);
                        XinChiFordCan.this.mHandler.sendEmptyMessageDelayed(XinChiFordCan.WHAT_SEND_SYS_TIME_EVT, 1000L);
                        break;
                }
            }
        };
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 30;
        iArr[2] = 60;
        iArr[3] = 90;
        iArr[4] = 110;
        iArr[5] = 120;
        iArr[6] = 130;
        iArr[7] = 150;
        initGPS();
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

    public void sendCarLampInfor(int lamp) {
        Log.i(TAG, "sendCarInfor:" + lamp);
        byte[] bArr = {-105, 2, 97, 0};
        bArr[3] = (byte) lamp;
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-15, 1, 51};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FordCanbus.XinChiFordCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    XinChiFordCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.XinChiFordCan.2.1
                        public void OnHandleCanParkingInfiCmd(byte[] bydata) {
                        }

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                XinChiFordCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(XinChiFordCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 9) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 64) {
                                OnHandleCanSeatInfoCmd(bydata);
                                return;
                            }
                            if (b == 80) {
                                OnHandleCanParkingInfiCmd(bydata);
                                return;
                            }
                            if (b == 42) {
                                OnHandleCanBackRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 43) {
                                OnHandleCanFrontRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 112) {
                                OnHandleCanAMPInfoCmd(bydata);
                                return;
                            }
                            if (b != 113) {
                                switch (b) {
                                    case 1:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 2:
                                        OnHandleCanPanelKeyCmd(bydata);
                                        break;
                                    case 3:
                                        OnHandleCanCarSpeedInfoCmd(bydata);
                                        break;
                                    case 4:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                    case 5:
                                        OnHandleCanAirCmd(bydata);
                                        break;
                                    case 6:
                                        OnHandleCanRearAirCmd(bydata);
                                        break;
                                    case 7:
                                        OnHandleCanCarSetInfoCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanVersionCmd(bydata);
                        }

                        public void OnHandleCanAMPInfoCmd(byte[] bydata) {
                            Log.i(XinChiFordCan.TAG, "OnHandleCanAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            XinChiFordCan.m_stBasicInfo.bAmpMute = (bydata[3] & 128) > 0;
                            XinChiFordCan.m_stBasicInfo.iAmpVol = bydata[3] & 127;
                            XinChiFordCan.m_stBasicInfo.iBAL = bydata[4] & 255;
                            XinChiFordCan.m_stBasicInfo.iFAD = bydata[5] & 255;
                            XinChiFordCan.m_stBasicInfo.iBASS = bydata[6] & 255;
                            XinChiFordCan.m_stBasicInfo.iMID = bydata[7] & 255;
                            XinChiFordCan.m_stBasicInfo.iTRE = bydata[8] & 255;
                            XinChiFordCan.m_stBasicInfo.iSoundEffect = (bydata[9] >> 2) & 3;
                            XinChiFordCan.m_stBasicInfo.iAdaptiveSpeed = bydata[9] & 3;
                            XinChiFordCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanSeatInfoCmd(byte[] bydata) {
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT");
                            intent.putExtra("CAN_SEAT_DATA", bydata);
                            XinChiFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSetInfoCmd(byte[] bydata) {
                            Log.i(XinChiFordCan.TAG, "OnHandleCanCarSetInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            XinChiFordCan.m_stBasicInfo.bTempUnit = (bydata[3] & 128) > 0;
                            XinChiFordCan.m_stBasicInfo.bMileUnit = (bydata[3] & 64) > 0;
                            XinChiFordCan.m_stBasicInfo.iLanguage = bydata[4] & 255;
                            XinChiFordCan.m_stBasicInfo.iLamp = bydata[5] & 15;
                            XinChiFordCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanPanelKeyCmd(byte[] bydata) {
                            Log.i(XinChiFordCan.TAG, "OnHandleCanPanelKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 255) == 80) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.g_byKeyVal = 18;
                            } else if ((bydata[3] & 255) == 81) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.g_byKeyVal = 19;
                            } else if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(XinChiFordCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCanNew.receive_can_key_time = 0;
                                if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCanNew.iCanCar_button <= 255) {
                                        if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 1;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 14) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 15) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 47) {
                                            BaseCanNew.g_byKeyVal = 10;
                                        } else if (BaseCanNew.iCanCar_button == 48) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 49) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 50) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 51) {
                                            BaseCanNew.g_byKeyVal = 15;
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCanNew.receive_can_key_time++;
                                if (BaseCanNew.iCanCar_button == 14) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 7;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 15) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 8;
                                    }
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(XinChiFordCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                XinChiFordCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCanNew.m_iWheelTrackData = bydata[3] & 255;
                            int i = BaseCanNew.m_iWheelTrackData;
                            if (BaseCanNew.m_iWheelTrackData >= 128) {
                                iBIT_ON = (BaseCanNew.m_iWheelTrackData - 128) / 3;
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON((127 - BaseCanNew.m_iWheelTrackData) / 3, 7);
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
                            int i = bydata[3] & 15;
                            int i2 = bydata[4] & 15;
                            int i3 = bydata[5] & 15;
                            int i4 = bydata[6] & 15;
                            int i5 = bydata[7] & 15;
                            int i6 = bydata[8] & 15;
                            int i7 = bydata[9] & 15;
                            int i8 = bydata[10] & 15;
                            int iRedarIndex = redarIndex(i, i2);
                            if (iRedarIndex >= 0 && iRedarIndex <= 7) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) XinChiFordCan.this.iRadarArray[iRedarIndex];
                            }
                            int iRedarIndex2 = redarIndex(i3, i4);
                            if (iRedarIndex2 >= 0 && iRedarIndex2 <= 7) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) XinChiFordCan.this.iRadarArray[iRedarIndex2];
                            }
                            int iRedarIndex3 = redarIndex(i7, i8);
                            if (iRedarIndex3 >= 0 && iRedarIndex3 <= 7) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) XinChiFordCan.this.iRadarArray[iRedarIndex3];
                            }
                            int iRedarIndex4 = redarIndex(i5, i6);
                            if (iRedarIndex4 >= 0 && iRedarIndex4 <= 7) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) XinChiFordCan.this.iRadarArray[iRedarIndex4];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(XinChiFordCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            int i = bydata[3] & 15;
                            int i2 = bydata[4] & 15;
                            int i3 = bydata[5] & 15;
                            int i4 = bydata[6] & 15;
                            int i5 = bydata[7] & 15;
                            int i6 = bydata[8] & 15;
                            int i7 = bydata[9] & 15;
                            int i8 = bydata[10] & 15;
                            int iRedarIndex = redarIndex(i, i2);
                            if (iRedarIndex >= 0 && iRedarIndex <= 7) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) XinChiFordCan.this.iRadarArray[iRedarIndex];
                            }
                            int iRedarIndex2 = redarIndex(i3, i4);
                            if (iRedarIndex2 >= 0 && iRedarIndex2 <= 7) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) XinChiFordCan.this.iRadarArray[iRedarIndex2];
                            }
                            int iRedarIndex3 = redarIndex(i7, i8);
                            if (iRedarIndex3 >= 0 && iRedarIndex3 <= 7) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) XinChiFordCan.this.iRadarArray[iRedarIndex3];
                            }
                            int iRedarIndex4 = redarIndex(i5, i6);
                            if (iRedarIndex4 >= 0 && iRedarIndex4 <= 7) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) XinChiFordCan.this.iRadarArray[iRedarIndex4];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(XinChiFordCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        private int redarIndex(int r1, int r2) {
                            if (r1 == 0) {
                                return r2;
                            }
                            return r2 == 0 ? r1 : Math.min(r1, r2);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(XinChiFordCan.TAG, "***OnHandleCanKeyCmd***: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(XinChiFordCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                            if (XinChiFordCan.this.mBTConnectState > 3) {
                                                BaseCanNew.g_byKeyVal = 22;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 2;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            if (XinChiFordCan.this.mBTConnectState > 3) {
                                                BaseCanNew.g_byKeyVal = 23;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 3;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button != 9 && BaseCanNew.iCanCar_button != 10 && BaseCanNew.iCanCar_button != 11 && BaseCanNew.iCanCar_button != 12) {
                                            int i = BaseCanNew.iCanCar_button;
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
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(XinChiFordCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                XinChiFordCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) (bydata[4] & 241);
                            if ((bydata[4] & 128) > 0) {
                                XinChiFordCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                XinChiFordCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                XinChiFordCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                XinChiFordCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                XinChiFordCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                XinChiFordCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                XinChiFordCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                XinChiFordCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                XinChiFordCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                XinChiFordCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                XinChiFordCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                XinChiFordCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (XinChiFordCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (XinChiFordCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (XinChiFordCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (XinChiFordCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (XinChiFordCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (XinChiFordCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2) & 255);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                XinChiFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            int i = bydata[3] & 1;
                            Intent intent2 = new Intent(EventUtils.CAN_BASIC_EVT);
                            intent2.putExtra(EventUtils.CAR_BASIC_DATA, i);
                            XinChiFordCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                        }

                        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                        /* JADX WARN: Code duplicated, block: B:106:0x031c  */
                        /* JADX WARN: Code duplicated, block: B:109:0x0324  */
                        /* JADX WARN: Code duplicated, block: B:112:0x032b  */
                        /* JADX WARN: Code duplicated, block: B:113:0x0340  */
                        /* JADX WARN: Code duplicated, block: B:116:0x0359  */
                        /* JADX WARN: Code duplicated, block: B:117:0x036a  */
                        /* JADX WARN: Code duplicated, block: B:120:0x0386  */
                        /* JADX WARN: Code duplicated, block: B:122:0x038b  */
                        /* JADX WARN: Code duplicated, block: B:124:0x038e  */
                        /* JADX WARN: Code duplicated, block: B:126:0x0398  */
                        /* JADX WARN: Code duplicated, block: B:127:0x03b3  */
                        /* JADX WARN: Code duplicated, block: B:130:0x03d5  */
                        /* JADX WARN: Code duplicated, block: B:133:0x040d  */
                        /* JADX WARN: Code duplicated, block: B:134:0x041b  */
                        /* JADX WARN: Code duplicated, block: B:137:0x0420  */
                        /* JADX WARN: Code duplicated, block: B:139:0x0432  */
                        /* JADX WARN: Code duplicated, block: B:141:0x043f  */
                        /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String string;
                            String str;
                            int i;
                            int i2;
                            int i3;
                            char c;
                            boolean z;
                            int i4;
                            String str2;
                            String str3;
                            String string2;
                            Log.i(XinChiFordCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            Log.i(XinChiFordCan.TAG, "******mAirSupplierID*****: " + XinChiFordCan.this.mAirSupplierID);
                            if ((bydata[3] & 128) > 0) {
                                XinChiFordCan.this.mCarAirState.bAirOn = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XinChiFordCan.this.mCarAirState.bAcOn = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XinChiFordCan.this.mCarAirState.bDualOn = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XinChiFordCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XinChiFordCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                XinChiFordCan.this.mCarAirState.bRearOn = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                XinChiFordCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                XinChiFordCan.this.mCarAirState.bAcMax = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                XinChiFordCan.this.mCarAirState.bWheelHeat = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bWheelHeat = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                XinChiFordCan.this.mCarAirState.bFunStrengthAuto = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bFunStrengthAuto = false;
                            }
                            XinChiFordCan.this.mCarAirState.bMaxFanLevel = 8;
                            XinChiFordCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if ((bydata[5] & 128) > 0) {
                                XinChiFordCan.this.mCarAirState.bFanDirection = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bFanDirection = false;
                            }
                            if ((bydata[5] & 64) > 0) {
                                XinChiFordCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[5] & 32) > 0) {
                                XinChiFordCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[5] & 16) > 0) {
                                XinChiFordCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[5] & 8) > 0) {
                                XinChiFordCan.this.mCarAirState.bFrontHotOn = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bFrontHotOn = false;
                            }
                            XinChiFordCan.this.mCarAirState.m_byTempUnit = bydata[5] & 1;
                            int i5 = bydata[6] & 255;
                            String string3 = "OFF";
                            String str4 = "";
                            if (XinChiFordCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (i5 != 0) {
                                    switch (i5) {
                                        case EventUtils.CARTYPE_LEXUS_LX5700 /* 253 */:
                                            string2 = XinChiFordCan.this.mContext.getString(R.string.lbl_hi);
                                            break;
                                        case EventUtils.CARTYPE_TITAN /* 254 */:
                                            string2 = "OFF";
                                            break;
                                        case 255:
                                            string2 = "";
                                            break;
                                        default:
                                            string2 = (i5 >= 28 && i5 <= 64) ? (((double) i5) * 0.5d) + "°C" : "";
                                            break;
                                    }
                                } else {
                                    string2 = XinChiFordCan.this.mContext.getString(R.string.lbl_lo);
                                }
                                string = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string2, XinChiFordCan.this.mbTmpUnitC);
                            } else if (i5 != 0) {
                                switch (i5) {
                                    case EventUtils.CARTYPE_LEXUS_LX5700 /* 253 */:
                                        string = XinChiFordCan.this.mContext.getString(R.string.lbl_hi);
                                        break;
                                    case EventUtils.CARTYPE_TITAN /* 254 */:
                                        string = "OFF";
                                        break;
                                    case 255:
                                        string = "";
                                        break;
                                    default:
                                        string = (i5 >= 57 && i5 <= 90) ? i5 + "°F" : "";
                                        break;
                                }
                            } else {
                                string = XinChiFordCan.this.mContext.getString(R.string.lbl_lo);
                            }
                            XinChiFordCan.this.mCarAirState.m_byLeftTemp = string;
                            int i6 = bydata[7] & 255;
                            if (XinChiFordCan.this.mCarAirState.m_byTempUnit != 0) {
                                if (i6 != 0) {
                                    switch (i6) {
                                        case EventUtils.CARTYPE_LEXUS_LX5700 /* 253 */:
                                            string3 = XinChiFordCan.this.mContext.getString(R.string.lbl_hi);
                                            break;
                                        case EventUtils.CARTYPE_TITAN /* 254 */:
                                            break;
                                        case 255:
                                            str = "";
                                            break;
                                        default:
                                            if (i5 >= 57 && i5 <= 90) {
                                                string3 = i6 + "°F";
                                            } else {
                                                str = "";
                                            }
                                            break;
                                    }
                                    XinChiFordCan.this.mCarAirState.m_byRighTemp = str;
                                    i = (bydata[8] >> 5) & 7;
                                    if (i > 3) {
                                        i = 0;
                                    }
                                    i2 = (bydata[8] >> 2) & 7;
                                    if (i2 > 3) {
                                        i2 = 0;
                                    }
                                    if ((bydata[8] & 2) > 0) {
                                        XinChiFordCan.this.mCarAirState.bLeftSeatHotLevel = 0;
                                        XinChiFordCan.this.mCarAirState.byLeftColdLevel = i;
                                        c = '\b';
                                        i3 = 0;
                                    } else {
                                        XinChiFordCan.this.mCarAirState.bLeftSeatHotLevel = i;
                                        i3 = 0;
                                        XinChiFordCan.this.mCarAirState.byLeftColdLevel = 0;
                                        c = '\b';
                                    }
                                    z = true;
                                    if ((bydata[c] & 1) > 0) {
                                        XinChiFordCan.this.mCarAirState.bRightSeatHotLevel = i3;
                                        XinChiFordCan.this.mCarAirState.byRightColdLevel = i2;
                                    } else {
                                        XinChiFordCan.this.mCarAirState.bRightSeatHotLevel = i2;
                                        XinChiFordCan.this.mCarAirState.byRightColdLevel = 0;
                                    }
                                    i4 = bydata[9] & 255;
                                    if (i4 == 254) {
                                        str4 = "--";
                                    } else if (i4 != 255) {
                                        if (XinChiFordCan.this.mCarAirState.m_byTempUnit == 0) {
                                            str4 = ((i4 * 0.5f) - 40.0f) + "℃";
                                        } else {
                                            str4 = (i4 - 40) + "°F";
                                        }
                                    }
                                    str2 = str4;
                                    if (!XinChiFordCan.this.outsideTempOld.equals(str2)) {
                                        XinChiFordCan.this.outsideTempOld = str2;
                                        Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                        intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, str2);
                                        XinChiFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                    }
                                    ArrayCopyUtil.arraycopy(bydata, 0, XinChiFordCan.mAirData, 0, 10);
                                    if (Arrays.equals(XinChiFordCan.mAirData, XinChiFordCan.mAirDataold)) {
                                        z = false;
                                    } else {
                                        ArrayCopyUtil.arraycopy(XinChiFordCan.mAirData, 0, XinChiFordCan.mAirDataold, 0, 10);
                                    }
                                    if (BaseCanNew.bFirstRecAir) {
                                        BaseCanNew.bFirstRecAir = false;
                                        EventUtils.sendBroadcast(XinChiFordCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bydata);
                                        z = false;
                                    }
                                    if (z) {
                                        XinChiFordCan.this.mBaseHandler.sendEmptyMessage(4096);
                                    }
                                    if (z) {
                                        EventUtils.sendBroadcast(XinChiFordCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bydata);
                                    }
                                }
                                string3 = XinChiFordCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                if (i6 != 0) {
                                    switch (i6) {
                                        case EventUtils.CARTYPE_LEXUS_LX5700 /* 253 */:
                                            string3 = XinChiFordCan.this.mContext.getString(R.string.lbl_hi);
                                            break;
                                        case EventUtils.CARTYPE_TITAN /* 254 */:
                                            break;
                                        case 255:
                                            str3 = "";
                                            break;
                                        default:
                                            if (i6 >= 28 && i6 <= 64) {
                                                string3 = (((double) i6) * 0.5d) + "°C";
                                            } else {
                                                str3 = "";
                                            }
                                            break;
                                    }
                                    string3 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), str3, XinChiFordCan.this.mbTmpUnitC);
                                } else {
                                    string3 = XinChiFordCan.this.mContext.getString(R.string.lbl_lo);
                                }
                                str3 = string3;
                                string3 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), str3, XinChiFordCan.this.mbTmpUnitC);
                            }
                            str = string3;
                            XinChiFordCan.this.mCarAirState.m_byRighTemp = str;
                            i = (bydata[8] >> 5) & 7;
                            if (i > 3) {
                                i = 0;
                            }
                            i2 = (bydata[8] >> 2) & 7;
                            if (i2 > 3) {
                                i2 = 0;
                            }
                            if ((bydata[8] & 2) > 0) {
                                XinChiFordCan.this.mCarAirState.bLeftSeatHotLevel = 0;
                                XinChiFordCan.this.mCarAirState.byLeftColdLevel = i;
                                c = '\b';
                                i3 = 0;
                            } else {
                                XinChiFordCan.this.mCarAirState.bLeftSeatHotLevel = i;
                                i3 = 0;
                                XinChiFordCan.this.mCarAirState.byLeftColdLevel = 0;
                                c = '\b';
                            }
                            z = true;
                            if ((bydata[c] & 1) > 0) {
                                XinChiFordCan.this.mCarAirState.bRightSeatHotLevel = i3;
                                XinChiFordCan.this.mCarAirState.byRightColdLevel = i2;
                            } else {
                                XinChiFordCan.this.mCarAirState.bRightSeatHotLevel = i2;
                                XinChiFordCan.this.mCarAirState.byRightColdLevel = 0;
                            }
                            i4 = bydata[9] & 255;
                            if (i4 == 254) {
                                str4 = "--";
                            } else if (i4 != 255) {
                                if (XinChiFordCan.this.mCarAirState.m_byTempUnit == 0) {
                                    str4 = ((i4 * 0.5f) - 40.0f) + "℃";
                                } else {
                                    str4 = (i4 - 40) + "°F";
                                }
                            }
                            str2 = str4;
                            if (!XinChiFordCan.this.outsideTempOld.equals(str2)) {
                                XinChiFordCan.this.outsideTempOld = str2;
                                Intent intent2 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent2.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, str2);
                                XinChiFordCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, XinChiFordCan.mAirData, 0, 10);
                            if (Arrays.equals(XinChiFordCan.mAirData, XinChiFordCan.mAirDataold)) {
                                ArrayCopyUtil.arraycopy(XinChiFordCan.mAirData, 0, XinChiFordCan.mAirDataold, 0, 10);
                            } else {
                                z = false;
                            }
                            if (BaseCanNew.bFirstRecAir) {
                                BaseCanNew.bFirstRecAir = false;
                                EventUtils.sendBroadcast(XinChiFordCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bydata);
                                z = false;
                            }
                            if (z) {
                                XinChiFordCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                            if (z) {
                                EventUtils.sendBroadcast(XinChiFordCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bydata);
                            }
                        }

                        public void OnHandleCanRearAirCmd(byte[] bydata) {
                            Log.i(XinChiFordCan.TAG, "******OnHandleCanRearAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                XinChiFordCan.this.mCarAirState.bRearAirOn = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bRearAirOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XinChiFordCan.this.mCarAirState.bRearRearLock = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bRearRearLock = false;
                            }
                            XinChiFordCan.this.mCarAirState.byRearFunStrength = bydata[3] & 15;
                            if ((bydata[4] & 128) > 0) {
                                XinChiFordCan.this.mCarAirState.bRearFunDirectFoot = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bRearFunDirectFoot = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                XinChiFordCan.this.mCarAirState.bRearFunDirectLevel = true;
                            } else {
                                XinChiFordCan.this.mCarAirState.bRearFunDirectLevel = false;
                            }
                            int i = bydata[5] & 15;
                            if (i == 0) {
                                XinChiFordCan.this.mCarAirState.m_byRearLeftTemp = "OFF";
                            } else if (i == 15) {
                                XinChiFordCan.this.mCarAirState.m_byRearLeftTemp = "";
                            } else {
                                XinChiFordCan.this.mCarAirState.m_byRearLeftTemp = i + "";
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, XinChiFordCan.mRearAirData, 0, 6);
                            if (Arrays.equals(XinChiFordCan.mRearAirData, XinChiFordCan.mRearAirDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(XinChiFordCan.mRearAirData, 0, XinChiFordCan.mRearAirDataold, 0, 6);
                            }
                            if (z) {
                                XinChiFordCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            XinChiFordCan.this.iCarSpeed = ((bydata[3] & 255) * 256) + (bydata[4] & 255);
                            byte[] bArr = {(byte) XinChiFordCan.this.iCarSpeed, XinChiFordCan.this.byEngineSpeedH, XinChiFordCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            XinChiFordCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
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

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        if (key == 12) {
            sendAirkey(3, (byte) 1);
            sendAirkey(3, (byte) 0);
            return;
        }
        if (key == 37) {
            sendAirkey(13, (byte) 1);
            sendAirkey(13, (byte) 0);
            return;
        }
        if (key == 43) {
            sendAirkey(14, (byte) 1);
            sendAirkey(14, (byte) 0);
            return;
        }
        if (key == 50) {
            sendRearAirkey(31, (byte) 1);
            sendRearAirkey(31, (byte) 0);
            return;
        }
        if (key != 100) {
            switch (key) {
                case 0:
                    sendAirkey(0, (byte) 1);
                    sendAirkey(0, (byte) 0);
                    break;
                case 1:
                    sendAirkey(17, (byte) 1);
                    sendAirkey(17, (byte) 0);
                    break;
                case 2:
                    sendAirkey(16, (byte) 1);
                    sendAirkey(16, (byte) 0);
                    break;
                case 3:
                    sendAirkey(19, (byte) 1);
                    sendAirkey(19, (byte) 0);
                    break;
                case 4:
                    sendAirkey(18, (byte) 1);
                    sendAirkey(18, (byte) 0);
                    break;
                case 5:
                    sendAirkey(21, (byte) 1);
                    sendAirkey(21, (byte) 0);
                    break;
                case 6:
                    sendAirkey(20, (byte) 1);
                    sendAirkey(20, (byte) 0);
                    break;
                case 7:
                    sendAirkey(4, (byte) 1);
                    sendAirkey(4, (byte) 0);
                    break;
                case 8:
                    sendAirkey(1, (byte) 1);
                    sendAirkey(1, (byte) 0);
                    break;
                case 9:
                    sendAirkey(2, (byte) 1);
                    sendAirkey(2, (byte) 0);
                    break;
                case 10:
                    sendAirkey(7, (byte) 1);
                    sendAirkey(7, (byte) 0);
                    break;
                default:
                    switch (key) {
                        case 15:
                            sendAirkey(12, (byte) 1);
                            sendAirkey(12, (byte) 0);
                            break;
                        case 16:
                            sendAirkey(6, (byte) 1);
                            sendAirkey(6, (byte) 0);
                            break;
                        case 17:
                            sendAirkey(33, (byte) 1);
                            sendAirkey(33, (byte) 0);
                            break;
                        case 18:
                            sendAirkey(32, (byte) 1);
                            sendAirkey(32, (byte) 0);
                            break;
                        case 19:
                            sendAirkey(35, (byte) 1);
                            sendAirkey(35, (byte) 0);
                            break;
                        case 20:
                            sendAirkey(34, (byte) 1);
                            sendAirkey(34, (byte) 0);
                            break;
                        default:
                            switch (key) {
                                case 22:
                                    sendAirkey(5, (byte) 1);
                                    sendAirkey(5, (byte) 0);
                                    break;
                                case 23:
                                    sendAirkey(8, (byte) 1);
                                    sendAirkey(8, (byte) 0);
                                    break;
                                case 24:
                                    sendAirkey(9, (byte) 1);
                                    sendAirkey(9, (byte) 0);
                                    break;
                                default:
                                    switch (key) {
                                        case 28:
                                            sendRearAirkey(13, (byte) 1);
                                            sendRearAirkey(13, (byte) 0);
                                            break;
                                        case 29:
                                            sendRearAirkey(12, (byte) 1);
                                            sendRearAirkey(12, (byte) 0);
                                            break;
                                        case 30:
                                            sendRearAirkey(15, (byte) 1);
                                            sendRearAirkey(15, (byte) 0);
                                            break;
                                        case 31:
                                            sendRearAirkey(14, (byte) 1);
                                            sendRearAirkey(14, (byte) 0);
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
        sendRearAirkey(0, (byte) 1);
        sendRearAirkey(0, (byte) 0);
    }

    void sendAirkey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -107;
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

    void sendRearAirkey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -106;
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
    public void sendSysRTCTimerToCan() {
        byte[] bArr = {-104, 4, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        int i3 = calendar.get(13);
        calendar.get(1);
        calendar.get(2);
        calendar.get(5);
        calendar.get(9);
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[2] = 1;
        } else {
            bArr[2] = 0;
        }
        bArr[3] = (byte) i;
        bArr[4] = (byte) i2;
        bArr[5] = (byte) i3;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void onHandleGpsEvent(double gpsBear) {
        byte[] bArr = {-101, 1, 1};
        if (gpsBear == 0.0d || gpsBear == 360.0d) {
            bArr[2] = 0;
        } else if (gpsBear > 0.0d && gpsBear < 90.0d) {
            bArr[2] = 1;
        } else if (gpsBear == 90.0d) {
            bArr[2] = 2;
        } else if (gpsBear > 90.0d && gpsBear < 180.0d) {
            bArr[2] = 3;
        } else if (gpsBear == 180.0d) {
            bArr[2] = 4;
        } else if (gpsBear > 180.0d && gpsBear < 270.0d) {
            bArr[2] = 5;
        } else if (gpsBear == 270.0d) {
            bArr[2] = 6;
        } else if (gpsBear > 270.0d && gpsBear < 360.0d) {
            bArr[2] = 7;
        }
        SendCmdLstToCanbus(bArr);
    }
}
