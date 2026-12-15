package com.szchoiceway.canbus.FengTian;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Calendar;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class CamryXPCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 40;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 30;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CROWN_CAR_BODY_INFOR_CMD = 65;
    public static final byte CAN_CUR_TRIP_INFO_CMD = 34;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 29;
    public static final byte CAN_HIS_TRIP_INFO_CMD = 35;
    public static final byte CAN_HYBRID_INDICATE_CMD = 31;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_ODO_MILEAGE_INFO_CMD = 52;
    public static final byte CAN_PAST_FIFTEEN_TRIP_INFO_CMD = 39;
    public static final byte CAN_PWR_AMP_INFO_CMD = 49;
    public static final byte CAN_PWR_AMP_SYS_INFO_CMD = 50;
    public static final byte CAN_SEAT_HOT_CMD = 53;
    public static final byte CAN_TPMS_INFO_CMD = 37;
    public static final byte CAN_TRIP_INFO_CMD = 33;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 38;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final String TAG = "CamryXPCan";
    private static final int WHAT_CHECK_CYT_VERSION_EVT = 4150;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private boolean bTacoma360Enable;
    public String btMusicTitle;
    public String btSong;
    public int iAirMode;
    private int iOusideTempOld;
    int iOutsideTmpBK;
    public int[] iRadarArray;
    private Handler mHandler;
    private int m_iPlayOldMode;
    private int miValidMode;
    public byte[] oldByte;
    public int oldMode;
    public String oldPhoneNum;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static byte[] mAirDataold = new byte[12];
    public static byte mbyTurnRightData = 0;
    public static byte mbyTurnRightDataOld = 0;
    private static boolean mVWAirkeyState = true;

    public CamryXPCan(Context context) {
        super(context);
        this.iRadarArray = new int[5];
        this.iOutsideTmpBK = 0;
        this.iAirMode = 0;
        this.btMusicTitle = "";
        this.oldPhoneNum = "";
        this.oldMode = 0;
        this.oldByte = null;
        this.miValidMode = 0;
        this.m_iPlayOldMode = -1;
        this.btSong = "";
        this.iOusideTempOld = 0;
        this.bTacoma360Enable = false;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.CamryXPCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    CamryXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    CamryXPCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != CamryXPCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    if (i != CamryXPCan.WHAT_CHECK_CYT_VERSION_EVT) {
                        return;
                    }
                    if (CamryXPCan.this.mAirSupplierID == 4 || CamryXPCan.this.mAirSupplierID == 6 || CamryXPCan.this.mAirSupplierID == 10) {
                        CamryXPCan.this.sendVWAirKey(7);
                        CamryXPCan.this.mHandler.removeMessages(CamryXPCan.WHAT_CHECK_CYT_VERSION_EVT);
                        CamryXPCan.this.mHandler.sendEmptyMessageDelayed(CamryXPCan.WHAT_CHECK_CYT_VERSION_EVT, 10000L);
                        return;
                    }
                    return;
                }
                try {
                    if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                        if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                            CamryXPCan.this.sendQToCan((byte) 41, (byte) 0);
                            CamryXPCan.this.mHandler.removeMessages(CamryXPCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                            CamryXPCan.this.mHandler.sendEmptyMessageDelayed(CamryXPCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                        } else {
                            CamryXPCan.this.sendQToCan((byte) 65, (byte) 2);
                            CamryXPCan.this.sendQToCan((byte) 65, (byte) 3);
                            CamryXPCan.this.mHandler.removeMessages(CamryXPCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                            CamryXPCan.this.mHandler.sendEmptyMessageDelayed(CamryXPCan.WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
                        }
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                if (CamryXPCan.this.bFirstPowerOn) {
                    CamryXPCan.this.bFirstPowerOn = false;
                    CamryXPCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    CamryXPCan.this.sendQToCan((byte) 48, (byte) 0);
                    CamryXPCan.this.sendQToCan((byte) 82, (byte) 0);
                    CamryXPCan.this.sendQToCan((byte) 36, (byte) 0);
                    CamryXPCan.this.sendQToCan((byte) 85, (byte) 0);
                    CamryXPCan.this.sendQToCan((byte) 38, (byte) 0);
                    CamryXPCan.this.sendQToCan((byte) 40, (byte) 0);
                    CamryXPCan.this.sendQToCan((byte) 56, (byte) 0);
                    CamryXPCan.this.sendQToCan((byte) 33, (byte) 0);
                    CamryXPCan.this.sendQToCan((byte) 34, (byte) 0);
                    if (CamryXPCan.this.mAirSupplierID == 12 && (CamryXPCan.this.mLogoType == 43 || CamryXPCan.this.mLogoType == 42)) {
                        byte[] bArr = {-54, 1, 0};
                        if (CamryXPCan.this.mCarYear == 2) {
                            bArr[2] = 1;
                        } else if (CamryXPCan.this.mCarYear == 4) {
                            bArr[2] = 2;
                        } else {
                            bArr[2] = 0;
                        }
                        CamryXPCan.this.SendCmdLstToCanbus(bArr);
                        return;
                    }
                    if (CamryXPCan.this.mLogoType == 192) {
                        CamryXPCan.this.SendCmdLstToCanbus(new byte[]{-54, 1, 11});
                    } else if (CamryXPCan.this.mLogoType == 193) {
                        CamryXPCan.this.SendCmdLstToCanbus(new byte[]{-54, 1, 10});
                    }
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
        Log.i(TAG, "onCreate: " + this.mCarType + "|" + this.mLogoType);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_CHECK_CYT_VERSION_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        Log.i(TAG, "***CamryXPCan****");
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
        this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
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
        if (this.mLogoType == 192) {
            return (this.mCarYear == 2 || this.mCarYear == 3) ? R.layout.activity_air_fortune_low_manual_xp : R.layout.activity_air_fortune_low_xp;
        }
        return this.mLogoType == 193 ? R.layout.activity_air_fortune_with_seathot_xp : R.layout.activity_air_camry_xp;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
        Log.i(TAG, "initView mShowRearAir: " + this.mShowRearAir);
        displayView(120, this.mShowRearAir);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FengTian.CamryXPCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    CamryXPCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.CamryXPCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                CamryXPCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(CamryXPCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 52) {
                                OnHandleCanODOMileageInfoCmd(bydata);
                                return;
                            }
                            if (b == 53) {
                                OnHandleCanSeatHotCmd(bydata);
                                return;
                            }
                            if (b != 65) {
                                switch (b) {
                                    case 29:
                                        OnHandleCanFrontRadarInfoCmd(bydata);
                                        break;
                                    case 30:
                                        OnHandleCanBackRadarInfoCmd(bydata);
                                        break;
                                    case 31:
                                        OnHandleCanHybridIndicateCmd(bydata);
                                        break;
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        OnHandleCanTripInfoCmd(bydata);
                                        break;
                                    case 34:
                                        OnHandleCanCurrentTripInfoCmd(bydata);
                                        break;
                                    case 35:
                                        OnHandleCanHistoryTripInfoCmd(bydata);
                                        break;
                                    case 36:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                    case 37:
                                        OnHandleCanTpmsInfoCmd(bydata);
                                        break;
                                    case 38:
                                        OnHandleCanVehicleControlSetCmd(bydata);
                                        break;
                                    case 39:
                                        OnHandleCanPastFifteenHistoryTripInfoCmd(bydata);
                                        break;
                                    case 40:
                                        OnHandleCanAirCmd(bydata);
                                        break;
                                    case 41:
                                        OnHandleCanWheelTrackCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 48:
                                                OnHandleCanVersionCmd(bydata);
                                                break;
                                            case 49:
                                                OnHandleCanPwrAMPInfoCmd(bydata);
                                                break;
                                            case 50:
                                                OnHandleCanPwrAMPSysInfoCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanCrownCarbodyInforCmd(bydata);
                        }

                        public void OnHandleCanMileFuelInfoCmd(byte[] bydata) {
                            Log.i(CamryXPCan.TAG, "OnHandleCanMileFuelInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            CamryXPCan.m_stBasicInfo.strInstantaneousFuelConsumption = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[4] & 255) * 256) + (bydata[3] & 255)) * 0.1f)) + " L/100KM";
                            CamryXPCan.m_stBasicInfo.strAverageFuelConsumptionAfterRefuelingk = String.format(Locale.US, "%.1f", Float.valueOf((((bydata[6] & 255) * 256) + (bydata[5] & 255)) * 0.1f)) + " L/100KM";
                            CamryXPCan.m_stBasicInfo.strContinuousMileage = (((bydata[8] & 255) * 256) + (bydata[7] & 255)) + "KM";
                            CamryXPCan.m_stBasicInfo.strDrivenDistance = (((bydata[10] & 255) * 256) + (bydata[9] & 255)) + "KM";
                            CamryXPCan.m_stBasicInfo.strAverageSpeed = (bydata[11] & 255) + "KM/H";
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanBackScreenInfoCmd(byte[] bydata) {
                            Log.i(CamryXPCan.TAG, "OnHandleCanBackScreenInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) > 0) {
                                CamryXPCan.m_stBasicInfo.bRearSystem = true;
                            } else {
                                CamryXPCan.m_stBasicInfo.bRearSystem = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                CamryXPCan.m_stBasicInfo.bRearSystemLock = true;
                            } else {
                                CamryXPCan.m_stBasicInfo.bRearSystemLock = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPajieluoTpmsInfoCmd(byte[] bydata) {
                            Log.i(CamryXPCan.TAG, "OnHandleCanPajieluoTpmsInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[3] & 15;
                            if (i == 1) {
                                CamryXPCan.m_stBasicInfo.m_byFLTmpsDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[5] & 255) / 2.94f));
                                CamryXPCan.m_stBasicInfo.m_byFLTempDataSport = (bydata[6] & 255) - 50;
                                CamryXPCan.m_stBasicInfo.m_byFLPowerDataSport = bydata[7] & 15;
                            } else if (i == 2) {
                                CamryXPCan.m_stBasicInfo.m_byFRTmpsDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[5] & 255) / 2.94f));
                                CamryXPCan.m_stBasicInfo.m_byFRTempDataSport = (bydata[6] & 255) - 50;
                                CamryXPCan.m_stBasicInfo.m_byFRPowerDataSport = bydata[7] & 15;
                            } else if (i == 3) {
                                CamryXPCan.m_stBasicInfo.m_byRRTmpsDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[5] & 255) / 2.94f));
                                CamryXPCan.m_stBasicInfo.m_byRRTempDataSport = (bydata[6] & 255) - 50;
                                CamryXPCan.m_stBasicInfo.m_byRRPowerDataSport = bydata[7] & 15;
                            } else if (i == 4) {
                                CamryXPCan.m_stBasicInfo.m_byRLTmpsDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[5] & 255) / 2.94f));
                                CamryXPCan.m_stBasicInfo.m_byRLTempDataSport = (bydata[6] & 255) - 50;
                                CamryXPCan.m_stBasicInfo.m_byRLPowerDataSport = bydata[7] & 15;
                            } else if (i == 5) {
                                CamryXPCan.m_stBasicInfo.m_bySpareTmpsDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[5] & 255) / 2.94f));
                                CamryXPCan.m_stBasicInfo.m_bySpareTempDataSport = (bydata[6] & 255) - 50;
                                CamryXPCan.m_stBasicInfo.m_bySparePowerDataSport = bydata[7] & 15;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPajieluoVoltageInfoCmd(byte[] bydata) {
                            Log.i(CamryXPCan.TAG, "OnHandleCanPajieluoVoltageInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[6] & 255) == 255) {
                                CamryXPCan.m_stBasicInfo.m_byCellVoltageDataSport = "";
                            } else {
                                CamryXPCan.m_stBasicInfo.m_byCellVoltageDataSport = String.format(Locale.US, "%.1f", Float.valueOf((bydata[6] & 255) * 0.1f));
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanAmpInforCmd(byte[] bydata) {
                            Log.i(CamryXPCan.TAG, "OnHandleCanAmpInforCmd: " + EventUtils.bytesToHexString(bydata));
                            CamryXPCan.m_stBasicInfo.iFader = bydata[3] & 255;
                            CamryXPCan.m_stBasicInfo.iBalance = bydata[4] & 255;
                            CamryXPCan.m_stBasicInfo.bEqualizer = bydata[5] & 255;
                            CamryXPCan.m_stBasicInfo.iBass = bydata[6] & 255;
                            CamryXPCan.m_stBasicInfo.iTreble = bydata[7] & 255;
                            CamryXPCan.m_stBasicInfo.iMiddle = bydata[8] & 255;
                            CamryXPCan.m_stBasicInfo.bPunch = bydata[9] & 255;
                            CamryXPCan.m_stBasicInfo.iVolume = bydata[10] & 255;
                            CamryXPCan.m_stBasicInfo.bSurroundType = bydata[11] & 255;
                            CamryXPCan.m_stBasicInfo.bListeningPosition = bydata[12] & 255;
                            CamryXPCan.m_stBasicInfo.bPremidiaHD = bydata[13] & 255;
                            CamryXPCan.m_stBasicInfo.bSCV = bydata[14] & 255;
                            CamryXPCan.m_stBasicInfo.bDolbyVolume = bydata[15] & 255;
                            if ((bydata[16] & 1) > 0) {
                                CamryXPCan.m_stBasicInfo.bAmplifier = true;
                            } else {
                                CamryXPCan.m_stBasicInfo.bAmplifier = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(CamryXPCan.TAG, "***OnHandleCanKeyCmd***: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(CamryXPCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            if (CamryXPCan.this.isLunarSetting()) {
                                                BaseCanNew.g_byKeyVal = 116;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 17;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 19) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 20) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 21) {
                                            BaseCanNew.g_byKeyVal = 85;
                                        } else if (BaseCanNew.iCanCar_button == 22) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 129) {
                                            BaseCanNew.g_byKeyVal = 18;
                                        } else if (BaseCanNew.iCanCar_button == 130) {
                                            BaseCanNew.g_byKeyVal = 19;
                                        } else if (BaseCanNew.iCanCar_button == 131) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 132) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 133) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 134) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 135) {
                                            BaseCanNew.g_byKeyVal = 1;
                                        } else if (BaseCanNew.iCanCar_button == 136) {
                                            BaseCanNew.g_byKeyVal = 16;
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
                                } else if (BaseCanNew.iCanCar_button == 135) {
                                    BaseCanNew.g_byKeyVal = 1;
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(CamryXPCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                CamryXPCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) ((bydata[3] & 248) | (bydata[4] & 128));
                            if ((bydata[3] & 128) > 0) {
                                CamryXPCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                CamryXPCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CamryXPCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                CamryXPCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                CamryXPCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                CamryXPCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                CamryXPCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                CamryXPCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                CamryXPCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                CamryXPCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                CamryXPCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                CamryXPCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (CamryXPCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (CamryXPCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (CamryXPCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (CamryXPCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (CamryXPCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (CamryXPCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2) & 255);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                CamryXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 2047;
                            if ((BaseCanNew.m_iWheelTrackData & 2048) > 0) {
                                iBIT_ON = (4095 - BaseCanNew.m_iWheelTrackData) / 10;
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON(i / 10, 7);
                            }
                            try {
                                if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null || !BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    return;
                                }
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) CamryXPCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) CamryXPCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) CamryXPCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) CamryXPCan.this.iRadarArray[bydata[6]];
                            }
                            if ((bydata[7] & 128) > 0) {
                                CamryXPCan.m_stBasicInfo.bRadarShowOn = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bRadarShowOn = 0;
                            }
                            if ((bydata[7] & 64) > 0) {
                                CamryXPCan.m_stBasicInfo.bRadarDistanceFar = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bRadarDistanceFar = 0;
                            }
                            if ((bydata[7] & 32) > 0) {
                                CamryXPCan.m_stBasicInfo.bRadarPower = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bRadarPower = 0;
                            }
                            if ((bydata[7] & 16) > 0) {
                                CamryXPCan.m_stBasicInfo.bFrontRadarDistanceFar = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bFrontRadarDistanceFar = 0;
                            }
                            CamryXPCan.m_stBasicInfo.byRadarVolVal = bydata[7] & 7;
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                                try {
                                    if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                        EventUtils.sendBroadcastRadar(CamryXPCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    }
                                } catch (RemoteException e) {
                                    e.printStackTrace();
                                }
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) CamryXPCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) CamryXPCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) CamryXPCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) CamryXPCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(CamryXPCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(CamryXPCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                CamryXPCan.this.mCarAirState.bAirOn = true;
                            } else {
                                CamryXPCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CamryXPCan.this.mCarAirState.bAcOn = true;
                            } else {
                                CamryXPCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                CamryXPCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                CamryXPCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                CamryXPCan.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                CamryXPCan.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                CamryXPCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                CamryXPCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                CamryXPCan.this.mCarAirState.bDualOn = true;
                            } else {
                                CamryXPCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                CamryXPCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                CamryXPCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                CamryXPCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                CamryXPCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                CamryXPCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                CamryXPCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                CamryXPCan.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                CamryXPCan.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            CamryXPCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            int i = bydata[5] & 255;
                            int i2 = bydata[6] & 255;
                            if ((bydata[7] & 128) > 0) {
                                CamryXPCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                CamryXPCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                CamryXPCan.this.mCarAirState.bRearOn = true;
                            } else {
                                CamryXPCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                CamryXPCan.this.mCarAirState.bAQSInCircle = true;
                            } else {
                                CamryXPCan.this.mCarAirState.bAQSInCircle = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                CamryXPCan.this.mCarAirState.bRearRearLock = true;
                                CamryXPCan.this.mCarAirState.bRearLock = true;
                            } else {
                                CamryXPCan.this.mCarAirState.bRearRearLock = false;
                                CamryXPCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[7] & 8) > 0) {
                                CamryXPCan.this.mCarAirState.bAcMax = true;
                            } else {
                                CamryXPCan.this.mCarAirState.bAcMax = false;
                            }
                            CamryXPCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            CamryXPCan.this.mCarAirState.bLeftSeatHotLevel = bydata[8] & 3;
                            CamryXPCan.this.mCarAirState.bRightSeatHotLevel = (bydata[8] >> 2) & 3;
                            CamryXPCan.this.mCarAirState.byLeftColdLevel = (bydata[8] >> 4) & 3;
                            CamryXPCan.this.mCarAirState.byRightColdLevel = 3 & (bydata[8] >> 6);
                            switchAirTemp(i, i2);
                            if (CamryXPCan.this.mLogoType == 192 || CamryXPCan.this.mLogoType == 193) {
                                CamryXPCan.this.mCarAirState.bDualHide = true;
                            }
                            if (bydata.length > 11) {
                                if ((bydata[10] & 128) > 0) {
                                    CamryXPCan.this.mCarAirState.bRearAirOn = true;
                                } else {
                                    CamryXPCan.this.mCarAirState.bRearAirOn = false;
                                }
                                if ((bydata[10] & 64) > 0) {
                                    CamryXPCan.this.mCarAirState.bRearFunDirectLevel = true;
                                } else {
                                    CamryXPCan.this.mCarAirState.bRearFunDirectLevel = false;
                                }
                                if ((bydata[10] & 32) > 0) {
                                    CamryXPCan.this.mCarAirState.bRearFunDirectFoot = true;
                                } else {
                                    CamryXPCan.this.mCarAirState.bRearFunDirectFoot = false;
                                }
                                if ((bydata[10] & 16) > 0) {
                                    CamryXPCan.this.mCarAirState.bRearAutoOn = true;
                                } else {
                                    CamryXPCan.this.mCarAirState.bRearAutoOn = false;
                                }
                                CamryXPCan.this.mCarAirState.byRearFunStrength = bydata[10] & 15;
                                switchRearAirTemp(bydata[9] & 255, bydata[11] & 255);
                            }
                            boolean z = false;
                            for (int i3 = 0; i3 < 12; i3++) {
                                if (CamryXPCan.this.mAirSupplierID != 12 || i3 != 4 || ((bydata[4] & 16) != 0 && (bydata[4] & 16) != 1)) {
                                    if (bydata[i3] != CamryXPCan.mAirDataold[i3]) {
                                        z = true;
                                    }
                                    CamryXPCan.mAirDataold[i3] = bydata[i3];
                                }
                            }
                            if (z) {
                                CamryXPCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp) {
                            String str;
                            String string;
                            String string2;
                            String str2;
                            String string3;
                            String string4 = "--";
                            if (CamryXPCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (leftTemp == 0) {
                                    str2 = "°F";
                                    string3 = CamryXPCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (leftTemp == 31) {
                                    str2 = "°F";
                                    string3 = CamryXPCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (leftTemp < 32 || leftTemp > 35) {
                                    str2 = "°F";
                                    if (leftTemp >= 36 && leftTemp <= 37) {
                                        string3 = ((((double) leftTemp) * 0.5d) - 3.0d) + "°C";
                                    } else {
                                        string3 = (leftTemp < 1 || leftTemp > 29) ? "--" : ((((double) (leftTemp - 1)) * 0.5d) + 18.0d) + "°C";
                                    }
                                } else {
                                    str2 = "°F";
                                    string3 = (((double) leftTemp) * 0.5d) + "°C";
                                }
                                string = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string3, CamryXPCan.this.mbTmpUnitC);
                                str = str2;
                            } else if (leftTemp == 0) {
                                str = "°F";
                                string = CamryXPCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp != 255) {
                                str = "°F";
                                string = leftTemp + str;
                            } else {
                                str = "°F";
                                string = CamryXPCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!CamryXPCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            CamryXPCan.this.mCarAirState.m_byLeftTemp = string;
                            if (CamryXPCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (rightTemp == 0) {
                                    string4 = CamryXPCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (rightTemp == 31) {
                                    string4 = CamryXPCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (rightTemp >= 32 && rightTemp <= 35) {
                                    string4 = (((double) rightTemp) * 0.5d) + "°C";
                                } else if (rightTemp >= 36 && rightTemp <= 37) {
                                    string4 = ((((double) rightTemp) * 0.5d) - 3.0d) + "°C";
                                } else if (rightTemp >= 1 && rightTemp <= 29) {
                                    string4 = ((((double) (rightTemp - 1)) * 0.5d) + 18.0d) + "°C";
                                }
                                string2 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string4, CamryXPCan.this.mbTmpUnitC);
                            } else if (rightTemp == 0) {
                                string2 = CamryXPCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = rightTemp != 255 ? rightTemp + str : CamryXPCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            CamryXPCan.this.mCarAirState.m_byRighTemp = CamryXPCan.this.mCarAirState.bAirOn ? string2 : "";
                        }

                        public void switchRearAirTemp(int rearLeftTemp, int rearRightTemp) {
                            String str;
                            String string;
                            String string2;
                            String str2;
                            String string3;
                            String string4 = "--";
                            if (CamryXPCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (rearLeftTemp == 0) {
                                    str2 = "°F";
                                    string3 = CamryXPCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (rearLeftTemp == 31) {
                                    str2 = "°F";
                                    string3 = CamryXPCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (rearLeftTemp < 32 || rearLeftTemp > 35) {
                                    str2 = "°F";
                                    if (rearLeftTemp >= 36 && rearLeftTemp <= 37) {
                                        string3 = ((((double) rearLeftTemp) * 0.5d) - 3.0d) + "°C";
                                    } else {
                                        string3 = (rearLeftTemp < 1 || rearLeftTemp > 29) ? "--" : ((((double) (rearLeftTemp - 1)) * 0.5d) + 18.0d) + "°C";
                                    }
                                } else {
                                    str2 = "°F";
                                    string3 = (((double) rearLeftTemp) * 0.5d) + "°C";
                                }
                                string = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string3, CamryXPCan.this.mbTmpUnitC);
                                str = str2;
                            } else if (rearLeftTemp == 0) {
                                str = "°F";
                                string = CamryXPCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rearLeftTemp != 255) {
                                str = "°F";
                                string = rearLeftTemp + str;
                            } else {
                                str = "°F";
                                string = CamryXPCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!CamryXPCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            CamryXPCan.this.mCarAirState.m_byRearLeftTemp = string;
                            if (CamryXPCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (rearRightTemp == 0) {
                                    string4 = CamryXPCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (rearRightTemp == 31) {
                                    string4 = CamryXPCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (rearRightTemp >= 32 && rearRightTemp <= 35) {
                                    string4 = (((double) rearRightTemp) * 0.5d) + "°C";
                                } else if (rearRightTemp >= 36 && rearRightTemp <= 37) {
                                    string4 = ((((double) rearRightTemp) * 0.5d) - 3.0d) + "°C";
                                } else if (rearRightTemp >= 1 && rearRightTemp <= 29) {
                                    string4 = ((((double) (rearRightTemp - 1)) * 0.5d) + 18.0d) + "°C";
                                }
                                string2 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string4, CamryXPCan.this.mbTmpUnitC);
                            } else if (rearRightTemp == 0) {
                                string2 = CamryXPCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = rearRightTemp != 255 ? rearRightTemp + str : CamryXPCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            CamryXPCan.this.mCarAirState.m_byRearRighTemp = CamryXPCan.this.mCarAirState.bAirOn ? string2 : "";
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            Log.i(CamryXPCan.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(CamryXPCan.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if ((bydata[3] & 128) > 0) {
                                Log.i(CamryXPCan.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(CamryXPCan.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            CamryXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            CamryXPCan camryXPCan = CamryXPCan.this;
                            stBasicInfo stbasicinfo = CamryXPCan.m_stBasicInfo;
                            int i = (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)) / 16;
                            stbasicinfo.iSpeedVal = i;
                            camryXPCan.iCarSpeed = i;
                            byte[] bArr = {(byte) CamryXPCan.this.iCarSpeed, CamryXPCan.this.byEngineSpeedH, CamryXPCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            CamryXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            CamryXPCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            CamryXPCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) CamryXPCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            CamryXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd1(byte[] lpCmdData) {
                            if ((CamryXPCan.this.mAirSupplierID == 1 || CamryXPCan.this.mAirSupplierID == 18) && CamryXPCan.this.mCarType == 334) {
                                CamryXPCan camryXPCan = CamryXPCan.this;
                                stBasicInfo stbasicinfo = CamryXPCan.m_stBasicInfo;
                                int i = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                                stbasicinfo.iSpeedVal = i;
                                camryXPCan.iCarSpeed = i;
                            } else if (CamryXPCan.this.mAirSupplierID == 11 && (CamryXPCan.this.mCarType == 30 || CamryXPCan.this.mCarType == 31)) {
                                CamryXPCan camryXPCan2 = CamryXPCan.this;
                                stBasicInfo stbasicinfo2 = CamryXPCan.m_stBasicInfo;
                                int i2 = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                                stbasicinfo2.iSpeedVal = i2;
                                camryXPCan2.iCarSpeed = i2;
                            } else if (CamryXPCan.this.mCarType == 103 || CamryXPCan.this.mCarType == 104) {
                                CamryXPCan camryXPCan3 = CamryXPCan.this;
                                stBasicInfo stbasicinfo3 = CamryXPCan.m_stBasicInfo;
                                int i3 = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                                stbasicinfo3.iSpeedVal = i3;
                                camryXPCan3.iCarSpeed = i3;
                            } else {
                                CamryXPCan camryXPCan4 = CamryXPCan.this;
                                stBasicInfo stbasicinfo4 = CamryXPCan.m_stBasicInfo;
                                int i4 = (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)) / 16;
                                stbasicinfo4.iSpeedVal = i4;
                                camryXPCan4.iCarSpeed = i4;
                            }
                            byte[] bArr = {(byte) CamryXPCan.this.iCarSpeed, CamryXPCan.this.byEngineSpeedH, CamryXPCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            CamryXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTripInfoCmd(byte[] bydata) {
                            Log.i(CamryXPCan.TAG, "OnHandleCanTripInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[2] < 7) {
                                return;
                            }
                            CamryXPCan.m_stBasicInfo.m_iAverageSpeed = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            CamryXPCan.m_stBasicInfo.m_iElapsedTime = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                            CamryXPCan.m_stBasicInfo.m_iCrusingRange = ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            CamryXPCan.m_stBasicInfo.m_byUnitType = bydata[9];
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            Intent intent = new Intent(EventUtils.MCU_CAR_CAN_CURTRIP_PAJERO_INFO);
                            intent.putExtra(EventUtils.CAR_CAN_CUSFUEL_PAJERO_DATA, bydata);
                            CamryXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCurrentTripInfoCmd(byte[] bydata) {
                            CamryXPCan.m_stBasicInfo.m_byInstantFuelUnit = bydata[3];
                            CamryXPCan.m_stBasicInfo.m_iMinFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            CamryXPCan.m_stBasicInfo.m_iInstantfuel = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            Intent intent = new Intent(EventUtils.MCU_CAR_CAN_CUSFUEL_PAJERO_INFO);
                            intent.putExtra(EventUtils.CAR_CAN_CUSFUEL_PAJERO_DATA, bydata);
                            CamryXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanHistoryTripInfoCmd(byte[] bydata) {
                            CamryXPCan.m_stBasicInfo.m_byHistoryFuelUnit = bydata[3];
                            CamryXPCan.m_stBasicInfo.m_iHistoryFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            CamryXPCan.m_stBasicInfo.m_iHistoryFuelarray[1] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            CamryXPCan.m_stBasicInfo.m_iHistoryFuelarray[2] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            CamryXPCan.m_stBasicInfo.m_iHistoryFuelarray[3] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            CamryXPCan.m_stBasicInfo.m_iHistoryFuelarray[4] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            CamryXPCan.m_stBasicInfo.m_iHistoryFuelarray[5] = (bydata[15] & 255) | ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPastFifteenHistoryTripInfoCmd(byte[] bydata) {
                            CamryXPCan.m_stBasicInfo.m_byMinFuelUnit = bydata[3];
                            CamryXPCan.m_stBasicInfo.m_iMinFuelarray[1] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            CamryXPCan.m_stBasicInfo.m_iMinFuelarray[2] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            CamryXPCan.m_stBasicInfo.m_iMinFuelarray[3] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            CamryXPCan.m_stBasicInfo.m_iMinFuelarray[4] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            CamryXPCan.m_stBasicInfo.m_iMinFuelarray[5] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            CamryXPCan.m_stBasicInfo.m_iMinFuelarray[6] = ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[15] & 255);
                            CamryXPCan.m_stBasicInfo.m_iMinFuelarray[7] = ((bydata[16] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[17] & 255);
                            CamryXPCan.m_stBasicInfo.m_iMinFuelarray[8] = ((bydata[18] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[19] & 255);
                            CamryXPCan.m_stBasicInfo.m_iMinFuelarray[9] = ((bydata[20] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[21] & 255);
                            CamryXPCan.m_stBasicInfo.m_iMinFuelarray[10] = ((bydata[22] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[23] & 255);
                            CamryXPCan.m_stBasicInfo.m_iMinFuelarray[11] = ((bydata[24] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[25] & 255);
                            CamryXPCan.m_stBasicInfo.m_iMinFuelarray[12] = ((bydata[26] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[27] & 255);
                            CamryXPCan.m_stBasicInfo.m_iMinFuelarray[13] = ((bydata[28] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[29] & 255);
                            CamryXPCan.m_stBasicInfo.m_iMinFuelarray[14] = ((bydata[30] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[31] & 255);
                            CamryXPCan.m_stBasicInfo.m_iMinFuelarray[15] = (bydata[33] & 255) | ((bydata[32] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                CamryXPCan.m_stBasicInfo.m_bHaveTPMS = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.m_bHaveTPMS = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                CamryXPCan.m_stBasicInfo.m_bTPMSShowStyle = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.m_bTPMSShowStyle = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                CamryXPCan.m_stBasicInfo.m_bSpareHaveTPMS = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.m_bSpareHaveTPMS = 0;
                            }
                            CamryXPCan.m_stBasicInfo.m_byTPMSUnit = 3 & bydata[3];
                            CamryXPCan.m_stBasicInfo.m_byFLTmpsData = bydata[4] & 255;
                            CamryXPCan.m_stBasicInfo.m_byFRTmpsData = bydata[5] & 255;
                            CamryXPCan.m_stBasicInfo.m_byRLTmpsData = bydata[6] & 255;
                            CamryXPCan.m_stBasicInfo.m_byRRTmpsData = bydata[7] & 255;
                            CamryXPCan.m_stBasicInfo.m_bySpareTmpsData = bydata[8] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanVehicleControlSetCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                CamryXPCan.m_stBasicInfo.bDatimeRunninglights = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bDatimeRunninglights = 0;
                            }
                            CamryXPCan.m_stBasicInfo.byHeadLampsOnSensitivity = (bydata[3] & 112) >> 4;
                            CamryXPCan.m_stBasicInfo.bySetCarlightofftime = (bydata[3] & 12) >> 2;
                            CamryXPCan.m_stBasicInfo.byHeadlampsAutotimer = bydata[3] & 3;
                            if ((bydata[4] & 128) > 0) {
                                CamryXPCan.m_stBasicInfo.bAutoLockbySpeed = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bAutoLockbySpeed = 0;
                            }
                            if ((bydata[4] & 64) > 0) {
                                CamryXPCan.m_stBasicInfo.bAutoLockbyshiftFromP = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bAutoLockbyshiftFromP = 0;
                            }
                            if ((bydata[4] & 32) > 0) {
                                CamryXPCan.m_stBasicInfo.bAutoLockbyshiftToP = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bAutoLockbyshiftToP = 0;
                            }
                            if ((bydata[4] & 16) > 0) {
                                CamryXPCan.m_stBasicInfo.bRemotepressUnlock = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bRemotepressUnlock = 0;
                            }
                            if ((bydata[4] & 8) > 0) {
                                CamryXPCan.m_stBasicInfo.bUnitMeasurement = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bUnitMeasurement = 0;
                            }
                            CamryXPCan.m_stBasicInfo.byLockUnlockFeekBackTone = bydata[4] & 7;
                            if ((bydata[5] & 128) > 0) {
                                CamryXPCan.m_stBasicInfo.bKeyPressUnlock = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bKeyPressUnlock = 0;
                            }
                            if ((bydata[5] & 64) > 0) {
                                CamryXPCan.m_stBasicInfo.bDriverDoorUnLock = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bDriverDoorUnLock = 0;
                            }
                            if ((bydata[5] & 32) > 0) {
                                CamryXPCan.m_stBasicInfo.bZhiNengDoorLock = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bZhiNengDoorLock = 0;
                            }
                            if ((bydata[5] & 16) > 0) {
                                CamryXPCan.m_stBasicInfo.bZhiNengLockOnKeyRun = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bZhiNengLockOnKeyRun = 0;
                            }
                            if ((bydata[5] & 8) > 0) {
                                CamryXPCan.m_stBasicInfo.bLockUnlockFeekBackByLights = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bLockUnlockFeekBackByLights = 0;
                            }
                            if ((bydata[6] & 128) > 0) {
                                CamryXPCan.m_stBasicInfo.bAcAutoShift = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bAcAutoShift = 0;
                            }
                            if ((bydata[6] & 64) > 0) {
                                CamryXPCan.m_stBasicInfo.bIntOutAUTOshift = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.bIntOutAUTOshift = 0;
                            }
                            CamryXPCan.m_stBasicInfo.byAutoRelockTimer = bydata[6] & 3;
                            if ((CamryXPCan.this.mAirSupplierID == 12 || CamryXPCan.this.mLogoType == 136 || CamryXPCan.this.mLogoType == 137) && bydata.length > 7) {
                                CamryXPCan.m_stBasicInfo.bAutomaticDoorUnlock = bydata[7] & 3;
                                CamryXPCan.m_stBasicInfo.bAutomaticDoorLock = (bydata[7] & 12) >> 2;
                            }
                            if (CamryXPCan.this.mAirSupplierID == 12 && bydata.length > 8) {
                                CamryXPCan.m_stBasicInfo.byLanSet = (byte) (bydata[3] & 15);
                            }
                            if (CamryXPCan.this.mCarType == 182 || CamryXPCan.this.mCarType == 183) {
                                CamryXPCan.m_stBasicInfo.iAfterCameraGuideLine = (bydata[7] & 192) >> 6;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanHybridIndicateCmd(byte[] bydata) {
                            Log.i(CamryXPCan.TAG, "OnHandleCanHybridIndicateCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                CamryXPCan.m_stBasicInfo.bHyBridOn = true;
                            } else {
                                CamryXPCan.m_stBasicInfo.bHyBridOn = false;
                            }
                            CamryXPCan.m_stBasicInfo.byFunbattery = (byte) (bydata[3] & 15);
                            if ((bydata[4] & 1) > 0) {
                                CamryXPCan.m_stBasicInfo.bDevicebattery = true;
                            } else {
                                CamryXPCan.m_stBasicInfo.bDevicebattery = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                CamryXPCan.m_stBasicInfo.bDevicewheel = true;
                            } else {
                                CamryXPCan.m_stBasicInfo.bDevicewheel = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                CamryXPCan.m_stBasicInfo.bEnginemotor = true;
                            } else {
                                CamryXPCan.m_stBasicInfo.bEnginemotor = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                CamryXPCan.m_stBasicInfo.bEnginewheels = true;
                            } else {
                                CamryXPCan.m_stBasicInfo.bEnginewheels = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                CamryXPCan.m_stBasicInfo.bBatterymotor = true;
                            } else {
                                CamryXPCan.m_stBasicInfo.bBatterymotor = false;
                            }
                            Log.i(CamryXPCan.TAG, "bEnginewheels: " + CamryXPCan.m_stBasicInfo.bEnginewheels);
                            Log.i(CamryXPCan.TAG, "bEnginemotor: " + CamryXPCan.m_stBasicInfo.bEnginemotor);
                            Log.i(CamryXPCan.TAG, "bDevicewheel: " + CamryXPCan.m_stBasicInfo.bDevicewheel);
                            Log.i(CamryXPCan.TAG, "bDevicebattery: " + CamryXPCan.m_stBasicInfo.bDevicebattery);
                            Log.i(CamryXPCan.TAG, "byFunbattery: " + ((int) CamryXPCan.m_stBasicInfo.byFunbattery));
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                            Log.i(CamryXPCan.TAG, "OnHandleCanPwrAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            CamryXPCan.m_stBasicInfo.iFADVol = (bydata[3] & 240) >> 4;
                            CamryXPCan.m_stBasicInfo.iBALVol = bydata[3] & 15;
                            CamryXPCan.m_stBasicInfo.iBassVol = (bydata[4] & 240) >> 4;
                            CamryXPCan.m_stBasicInfo.iTrebleVol = bydata[4] & 15;
                            CamryXPCan.m_stBasicInfo.iMiddleVol = (bydata[5] & 240) >> 4;
                            CamryXPCan.m_stBasicInfo.byASLVal = bydata[5] & 15;
                            Log.i(CamryXPCan.TAG, "byASLVal: " + CamryXPCan.m_stBasicInfo.byASLVal);
                            Log.i(CamryXPCan.TAG, "bydata[5]: " + ((int) bydata[5]));
                            CamryXPCan.m_stBasicInfo.iMainVol = bydata[6];
                            CamryXPCan.m_stBasicInfo.byLoopbacksoundVal = bydata[7];
                            CamryXPCan.m_stBasicInfo.pselState = (bydata[7] >> 4) & 3;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanPwrAMPSysInfoCmd(byte[] bydata) {
                            if ((bydata[3] & 1) > 0) {
                                CamryXPCan.m_stBasicInfo.byOriginalAMPNode = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.byOriginalAMPNode = 0;
                            }
                            if ((bydata[3] & 2) > 0) {
                                CamryXPCan.m_stBasicInfo.byBackseatNode = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.byBackseatNode = 0;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CamryXPCan.m_stBasicInfo.byAMPPwrOnoff = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.byAMPPwrOnoff = 0;
                            }
                            if ((bydata[3] & 128) > 0) {
                                CamryXPCan.m_stBasicInfo.byMuteOn = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.byMuteOn = 0;
                            }
                            if (CamryXPCan.this.mLogoType == 193 || CamryXPCan.this.mLogoType == 192) {
                                try {
                                    if (BaseCanNew.mApp.getEvtService() != null && !BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                        if ((bydata[3] & 8) > 0) {
                                            if (!CamryXPCan.this.bTacoma360Enable) {
                                                CamryXPCan.this.bTacoma360Enable = true;
                                                EventUtils.startActivityIfNotRuning(CamryXPCan.this.getContext(), "com.szchoiceway.navigation", EventUtils.CAM_MODE_CLASS_NAME);
                                            }
                                        } else if (CamryXPCan.this.bTacoma360Enable) {
                                            CamryXPCan.this.bTacoma360Enable = false;
                                            EventUtils.sendVoiceCtrlEvt(BaseCanNew.mApp.getApplicationContext(), "关闭车外监控", 0.0f);
                                        }
                                    }
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                            if ((bydata[3] & 8) > 0) {
                                CamryXPCan.m_stBasicInfo.byCarFullSwitch = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.byCarFullSwitch = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                CamryXPCan.m_stBasicInfo.byCarFullCamaraNode = 1;
                            } else {
                                CamryXPCan.m_stBasicInfo.byCarFullCamaraNode = 0;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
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

                        public void OnHandleCanSeatHotCmd(byte[] bydata) {
                            CamryXPCan.this.mCarAirState.bLeftSeatHotLevel = bydata[3] & 15;
                            CamryXPCan.this.mCarAirState.byLeftColdLevel = (bydata[3] >> 4) & 15;
                            CamryXPCan.this.mCarAirState.bRightSeatHotLevel = bydata[4] & 15;
                            CamryXPCan.this.mCarAirState.byRightColdLevel = (bydata[4] >> 4) & 15;
                            if (bydata.length >= 7) {
                                CamryXPCan.this.mCarAirState.byLeftColdLevel = bydata[5];
                                CamryXPCan.this.mCarAirState.byRightColdLevel = bydata[6];
                            }
                            if (CamryXPCan.this.mCustomerType == 4 && CamryXPCan.this.mProvider != null) {
                                CamryXPCan.this.mProvider.updateRecord(SysProviderOpt.SYS_LEFT_SET_HOT_KEY, CamryXPCan.this.mCarAirState.bLeftSeatHotLevel + "");
                                CamryXPCan.this.mProvider.updateRecord(SysProviderOpt.SYS_RIGHT_SET_HOT_KEY, CamryXPCan.this.mCarAirState.bRightSeatHotLevel + "");
                            }
                            CamryXPCan.this.mBaseHandler.sendEmptyMessage(4096);
                        }

                        public void OnHandleCanCrownCarbodyInforCmd(byte[] bydata) {
                            int i;
                            Log.i(CamryXPCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            if (b == 1) {
                                Intent intent = new Intent(EventUtils.CAR_LIGHT_STATE);
                                if ((bydata[8] & 32) > 0) {
                                    Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                    CamryXPCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                    intent.putExtra(EventUtils.CAR_LIGHT_STATE_RIGHT, true);
                                } else {
                                    Intent intent3 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent3.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                    CamryXPCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                    intent.putExtra(EventUtils.CAR_LIGHT_STATE_RIGHT, false);
                                }
                                if ((bydata[8] & 16) > 0) {
                                    intent.putExtra(EventUtils.CAR_LIGHT_STATE_LEFT, true);
                                } else {
                                    intent.putExtra(EventUtils.CAR_LIGHT_STATE_LEFT, false);
                                }
                                CamryXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                return;
                            }
                            if (b == 2) {
                                CamryXPCan camryXPCan = CamryXPCan.this;
                                stBasicInfo stbasicinfo = CamryXPCan.m_stBasicInfo;
                                int i2 = (((bydata[15] & 255) * 256) + (bydata[16] & 255)) / 100;
                                stbasicinfo.iSpeedVal = i2;
                                camryXPCan.iCarSpeed = i2;
                                byte[] bArr = {(byte) CamryXPCan.this.iCarSpeed, CamryXPCan.this.byEngineSpeedH, CamryXPCan.this.byEngineSpeedL};
                                Intent intent4 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent4.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                                CamryXPCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                                CamryXPCan.m_stBasicInfo.iTotalMileage_xp = ((bydata[4] & 255) * 65536) + ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                                CamryXPCan.m_stBasicInfo.iRechargeMileage_xp = ((bydata[7] & 255) * 256) + (bydata[8] & 255);
                                CamryXPCan.m_stBasicInfo.iMileageA_xp = ((bydata[9] & 255) * 65536) + ((bydata[10] & 255) * 256) + (bydata[11] & 255);
                                CamryXPCan.m_stBasicInfo.iMileageB_xp = ((bydata[12] & 255) * 65536) + ((bydata[13] & 255) * 256) + (bydata[14] & 255);
                                CamryXPCan.m_stBasicInfo.iInstantaneousSpeed_xp = ((bydata[15] & 255) * 256) + (bydata[16] & 255);
                                CamryXPCan.m_stBasicInfo.iAverageSpeed_xp = ((bydata[17] & 255) * 256) + (bydata[18] & 255);
                                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                                return;
                            }
                            if (b != 3) {
                                return;
                            }
                            CamryXPCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            CamryXPCan.this.byEngineSpeedL = (byte) (bydata[5] & 255);
                            byte[] bArr2 = {(byte) CamryXPCan.this.iCarSpeed, CamryXPCan.this.byEngineSpeedH, CamryXPCan.this.byEngineSpeedL};
                            Intent intent5 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent5.putExtra("EventUtils.CAR_CAN_DATA", bArr2);
                            CamryXPCan.this.mContext.sendBroadcastAsUser(intent5, UserHandle.ALL);
                            CamryXPCan.m_stBasicInfo.iEngineSpeed_xp = ((bydata[4] & 255) * 256) + (bydata[5] & 255);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            if ((bydata[10] & 128) > 0) {
                                i = ((bydata[10] & 255) - 255) - 1;
                            } else {
                                i = bydata[10] & 255;
                            }
                            if (CamryXPCan.this.iOutsideTmpBK != i) {
                                CamryXPCan.this.iOutsideTmpBK = i;
                                Intent intent6 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent6.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                                CamryXPCan.this.mContext.sendBroadcastAsUser(intent6, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanTantuLanSetCmd(byte[] bydata) {
                            Log.i(CamryXPCan.TAG, "OnHandleCanTantuLanSetCmd: " + EventUtils.bytesToHexString(bydata));
                            CamryXPCan.m_stBasicInfo.byLanSet = (byte) (bydata[3] & 255);
                        }

                        public void OnHandleCanODOMileageInfoCmd(byte[] bydata) {
                            Log.i(CamryXPCan.TAG, "OnHandleCanODOMileageInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 6) {
                                return;
                            }
                            CamryXPCan.m_stBasicInfo.iODOMileage = ((bydata[3] & 255) * 65536) + ((bydata[4] & 255) * 256) + (bydata[5] & 255);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendSysRTCTimerToCan() {
        byte[] bArr = {EventUtils.MCU_KEY_RAIDO_BND, 4, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[4] = (byte) calendar.get(11);
        bArr[5] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    void sendVWAirKey(int key) {
        if (this.mAirSupplierID == 4 || this.mAirSupplierID == 6 || this.mAirSupplierID == 10) {
            sendCamryAirKey(key);
        }
    }

    public void sendCamryAirKey(int key) {
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_PANNEL_TYPE_KEY, 1);
        byte[] bArr = new byte[10];
        bArr[0] = 48;
        bArr[1] = 46;
        bArr[2] = 51;
        bArr[3] = 5;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[6] = 0;
        if (recordInteger != 0 && recordInteger == 2) {
            bArr[7] = 1;
        } else {
            bArr[7] = 1;
        }
        if (this.mCarType == 42 || this.mCarType == 43) {
            if (recordInteger == 0) {
                bArr[6] = 11;
            } else if (recordInteger == 2) {
                bArr[6] = 13;
            } else if (recordInteger == 1) {
                bArr[6] = 12;
            } else if (recordInteger == 3) {
                bArr[6] = 15;
            } else {
                bArr[7] = 13;
            }
        }
        bArr[8] = -86;
        byte b = 0;
        for (int i = 0; i < 7; i++) {
            b = (byte) (b + bArr[i + 2]);
        }
        bArr[9] = (byte) (b ^ 255);
        mVWAirkeyState = !mVWAirkeyState;
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
            SystemClock.sleep(50L);
            mApp.getEvtService().sendCanbusData(bArr);
            SystemClock.sleep(50L);
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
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

    /* JADX WARN: Code duplicated, block: B:33:0x010e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0111  */
    /* JADX WARN: Code duplicated, block: B:42:0x0124 A[Catch: RemoteException -> 0x01cf, TryCatch #0 {RemoteException -> 0x01cf, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000c, B:10:0x0021, B:12:0x005d, B:14:0x0090, B:16:0x009c, B:20:0x00a3, B:23:0x00b1, B:25:0x00b7, B:26:0x00bb, B:31:0x00df, B:36:0x0112, B:38:0x0118, B:40:0x011e, B:41:0x0122, B:46:0x0146, B:52:0x0178, B:54:0x017e, B:56:0x0184, B:60:0x01ad, B:57:0x018c, B:59:0x0192, B:42:0x0124, B:44:0x012a, B:27:0x00bd, B:29:0x00c3, B:13:0x0077), top: B:65:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x012a A[Catch: RemoteException -> 0x01cf, TryCatch #0 {RemoteException -> 0x01cf, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000c, B:10:0x0021, B:12:0x005d, B:14:0x0090, B:16:0x009c, B:20:0x00a3, B:23:0x00b1, B:25:0x00b7, B:26:0x00bb, B:31:0x00df, B:36:0x0112, B:38:0x0118, B:40:0x011e, B:41:0x0122, B:46:0x0146, B:52:0x0178, B:54:0x017e, B:56:0x0184, B:60:0x01ad, B:57:0x018c, B:59:0x0192, B:42:0x0124, B:44:0x012a, B:27:0x00bd, B:29:0x00c3, B:13:0x0077), top: B:65:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0144  */
    /* JADX WARN: Code duplicated, block: B:48:0x0173  */
    /* JADX WARN: Code duplicated, block: B:50:0x0176  */
    /* JADX WARN: Code duplicated, block: B:51:0x0177  */
    /* JADX WARN: Code duplicated, block: B:54:0x017e A[Catch: RemoteException -> 0x01cf, TryCatch #0 {RemoteException -> 0x01cf, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000c, B:10:0x0021, B:12:0x005d, B:14:0x0090, B:16:0x009c, B:20:0x00a3, B:23:0x00b1, B:25:0x00b7, B:26:0x00bb, B:31:0x00df, B:36:0x0112, B:38:0x0118, B:40:0x011e, B:41:0x0122, B:46:0x0146, B:52:0x0178, B:54:0x017e, B:56:0x0184, B:60:0x01ad, B:57:0x018c, B:59:0x0192, B:42:0x0124, B:44:0x012a, B:27:0x00bd, B:29:0x00c3, B:13:0x0077), top: B:65:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x018c A[Catch: RemoteException -> 0x01cf, TryCatch #0 {RemoteException -> 0x01cf, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000c, B:10:0x0021, B:12:0x005d, B:14:0x0090, B:16:0x009c, B:20:0x00a3, B:23:0x00b1, B:25:0x00b7, B:26:0x00bb, B:31:0x00df, B:36:0x0112, B:38:0x0118, B:40:0x011e, B:41:0x0122, B:46:0x0146, B:52:0x0178, B:54:0x017e, B:56:0x0184, B:60:0x01ad, B:57:0x018c, B:59:0x0192, B:42:0x0124, B:44:0x012a, B:27:0x00bd, B:29:0x00c3, B:13:0x0077), top: B:65:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0192 A[Catch: RemoteException -> 0x01cf, TryCatch #0 {RemoteException -> 0x01cf, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000c, B:10:0x0021, B:12:0x005d, B:14:0x0090, B:16:0x009c, B:20:0x00a3, B:23:0x00b1, B:25:0x00b7, B:26:0x00bb, B:31:0x00df, B:36:0x0112, B:38:0x0118, B:40:0x011e, B:41:0x0122, B:46:0x0146, B:52:0x0178, B:54:0x017e, B:56:0x0184, B:60:0x01ad, B:57:0x018c, B:59:0x0192, B:42:0x0124, B:44:0x012a, B:27:0x00bd, B:29:0x00c3, B:13:0x0077), top: B:65:0x0000 }] */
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
                String str = "";
                if (validModeTitleAllInfor == null) {
                    validModeTitleAllInfor = "";
                }
                int length3 = validModeTitleAllInfor.length();
                String str2 = EnvironmentCompat.MEDIA_UNKNOWN;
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
                    bArr[2] = 17;
                    ArrayCopyUtil.arraycopy(stringToUnicode0(validModeTitleAllInfor), 0, bArr, 3, validModeTitleAllInfor.length() * 2);
                    SendCmdLstToCanbus(bArr);
                    validModeAblumAllInfor = mApp.getEvtService().getValidModeAblumAllInfor();
                    if (validMode == 7) {
                        validModeAblumAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                    }
                    if (validModeAblumAllInfor == null) {
                        validModeAblumAllInfor = "";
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
                        bArr2[2] = 17;
                        ArrayCopyUtil.arraycopy(stringToUnicode0(validModeAblumAllInfor), 0, bArr2, 3, validModeAblumAllInfor.length() * 2);
                        SendCmdLstToCanbus(bArr2);
                        validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                        if (validMode == 7) {
                            validModeArtistAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                        }
                        if (validModeArtistAllInfor != null) {
                            str = validModeArtistAllInfor;
                        }
                        if (str.length() <= 0 && str.length() <= 14) {
                            length4 = str.length() * 2;
                            str2 = str;
                        } else if (str.length() > 14) {
                            str2 = str.substring(0, 12) + "..";
                            length4 = str2.length() * 2;
                        }
                        byte[] bArr3 = new byte[length4 + 3];
                        bArr3[0] = 114;
                        bArr3[1] = (byte) ((str2.length() * 2) + 1);
                        bArr3[2] = 17;
                        ArrayCopyUtil.arraycopy(stringToUnicode0(str2), 0, bArr3, 3, str2.length() * 2);
                        SendCmdLstToCanbus(bArr3);
                    }
                    i2 = length2 * 2;
                    byte[] bArr4 = new byte[i2 + 3];
                    bArr4[0] = 113;
                    bArr4[1] = (byte) ((validModeAblumAllInfor.length() * 2) + 1);
                    bArr4[2] = 17;
                    ArrayCopyUtil.arraycopy(stringToUnicode0(validModeAblumAllInfor), 0, bArr4, 3, validModeAblumAllInfor.length() * 2);
                    SendCmdLstToCanbus(bArr4);
                    validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                    if (validMode == 7) {
                        validModeArtistAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                    }
                    if (validModeArtistAllInfor != null) {
                        str = validModeArtistAllInfor;
                    }
                    if (str.length() <= 0) {
                        if (str.length() > 14) {
                            str2 = str.substring(0, 12) + "..";
                            length4 = str2.length() * 2;
                        }
                    } else if (str.length() > 14) {
                        str2 = str.substring(0, 12) + "..";
                        length4 = str2.length() * 2;
                    }
                    byte[] bArr5 = new byte[length4 + 3];
                    bArr5[0] = 114;
                    bArr5[1] = (byte) ((str2.length() * 2) + 1);
                    bArr5[2] = 17;
                    ArrayCopyUtil.arraycopy(stringToUnicode0(str2), 0, bArr5, 3, str2.length() * 2);
                    SendCmdLstToCanbus(bArr5);
                }
                i = length * 2;
                byte[] bArr6 = new byte[i + 3];
                bArr6[0] = 112;
                bArr6[1] = (byte) ((validModeTitleAllInfor.length() * 2) + 1);
                bArr6[2] = 17;
                ArrayCopyUtil.arraycopy(stringToUnicode0(validModeTitleAllInfor), 0, bArr6, 3, validModeTitleAllInfor.length() * 2);
                SendCmdLstToCanbus(bArr6);
                validModeAblumAllInfor = mApp.getEvtService().getValidModeAblumAllInfor();
                if (validMode == 7) {
                    validModeAblumAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                if (validModeAblumAllInfor == null) {
                    validModeAblumAllInfor = "";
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
                bArr7[2] = 17;
                ArrayCopyUtil.arraycopy(stringToUnicode0(validModeAblumAllInfor), 0, bArr7, 3, validModeAblumAllInfor.length() * 2);
                SendCmdLstToCanbus(bArr7);
                validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                if (validMode == 7) {
                    validModeArtistAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                if (validModeArtistAllInfor != null) {
                    str = validModeArtistAllInfor;
                }
                if (str.length() <= 0) {
                    if (str.length() > 14) {
                        str2 = str.substring(0, 12) + "..";
                        length4 = str2.length() * 2;
                    }
                } else if (str.length() > 14) {
                    str2 = str.substring(0, 12) + "..";
                    length4 = str2.length() * 2;
                }
                byte[] bArr8 = new byte[length4 + 3];
                bArr8[0] = 114;
                bArr8[1] = (byte) ((str2.length() * 2) + 1);
                bArr8[2] = 17;
                ArrayCopyUtil.arraycopy(stringToUnicode0(str2), 0, bArr8, 3, str2.length() * 2);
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendModeInfoToCan() {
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
        byte[] bArr = {-64, 2, 1, 1};
        if (iMode == 1) {
            bArr[2] = 1;
            bArr[3] = 1;
        } else if (iMode == 40) {
            bArr[2] = 7;
            bArr[3] = 48;
        } else if (iMode == 6) {
            bArr[2] = 5;
            bArr[3] = 64;
        } else if (iMode == 7) {
            bArr[2] = 11;
            bArr[3] = 64;
        } else if (iMode == 10 || iMode == 11) {
            bArr[2] = 12;
            bArr[3] = 48;
        }
        SendCmdLstToCanbus(bArr);
        SendMediaInfo(iMode);
        SendRadioInfo(iMode);
    }

    public void SendMediaInfo(int iMode) {
        if (iMode == 40 || iMode == 10 || iMode == 11) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 6) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 7) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 5) {
            SendCmdLstToCanbus(new byte[]{-64, 2, 6, 18});
            try {
                Thread.sleep(100L);
                return;
            } catch (Exception e) {
                Log.e(TAG, "SendMediaInfo error " + e.toString());
                return;
            }
        }
        if (iMode == 3) {
            SendCmdLstToCanbus(new byte[]{-64, 2, 8, 19});
            try {
                Thread.sleep(100L);
            } catch (Exception e2) {
                Log.e(TAG, "SendMediaInfo error " + e2.toString());
            }
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        if (key == 10) {
            sendAirKey(16);
        }
        if (key == 12) {
            sendAirKey(25);
            return;
        }
        if (key == 50) {
            sendAirKey(42);
            return;
        }
        if (key == 104) {
            sendAirKey(43);
            return;
        }
        if (key == 100) {
            sendAirKey(44);
            return;
        }
        if (key == 101) {
            sendAirKey(45);
            return;
        }
        if (key == 122) {
            sendAirKey(8);
            return;
        }
        if (key == 123) {
            sendAirKey(7);
            return;
        }
        switch (key) {
            case 0:
                sendAirKey(1);
                break;
            case 1:
                sendAirKey(10);
                break;
            case 2:
                sendAirKey(9);
                break;
            case 3:
                sendAirKey(3);
                break;
            case 4:
                sendAirKey(2);
                break;
            case 5:
                sendAirKey(5);
                break;
            case 6:
                sendAirKey(4);
                break;
            case 7:
                sendAirKey(21);
                break;
            case 8:
                sendAirKey(23);
                break;
            default:
                switch (key) {
                    case 15:
                        sendAirKey(19);
                        break;
                    case 16:
                        sendAirKey(20);
                        break;
                    case 17:
                        sendAirKey(12);
                        break;
                    case 18:
                        sendAirKey(11);
                        break;
                    case 19:
                        sendAirKey(14);
                        break;
                    case 20:
                        sendAirKey(13);
                        break;
                    case 21:
                        sendAirKey(8);
                        break;
                    default:
                        switch (key) {
                            case 28:
                                sendAirKey(41);
                                break;
                            case 29:
                                sendAirKey(40);
                                break;
                            case 30:
                                sendAirKey(39);
                                break;
                            case 31:
                                sendAirKey(38);
                                break;
                        }
                        break;
                }
                break;
        }
    }

    void sendAirKey(int key) {
        byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 2, (byte) key, 1};
        SendCmdLstToCanbus(bArr);
        SystemClock.sleep(30L);
        bArr[3] = 0;
        SendCmdLstToCanbus(bArr);
    }
}
