package com.szchoiceway.canbus.Keleos;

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
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.FengTian.stOutSideInfo;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Arrays;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class CarCoolKeleos extends BaseCanNew {
    public static final byte CAN_408_CAR_STATUS_CMD = 56;
    public static final byte CAN_AIR_INFO_CMD = 40;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 30;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 22;
    public static final byte CAN_CROWN_CAR_BODY_INFOR_CMD = 65;
    public static final byte CAN_CUR_TRIP_INFO_CMD = 34;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 29;
    public static final byte CAN_HIS_TRIP_INFO_CMD = 35;
    public static final byte CAN_HYBRID_INDICATE_CMD = 31;
    public static final byte CAN_KELEO_CAR_AIR_INFO = 85;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_PAST_FIFTEEN_TRIP_INFO_CMD = 39;
    public static final byte CAN_PWR_AMP_INFO_CMD = 49;
    public static final byte CAN_PWR_AMP_SYS_INFO_CMD = 50;
    public static final byte CAN_SEAT_HOT_CMD = 53;
    public static final byte CAN_TPMS_INFO_CMD = 37;
    public static final byte CAN_TRIP_INFO_CMD = 33;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 82;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 38;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 80;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    public static final String INTENT_EXTRA_INT_KEYNAME = "com.szchoiceway.btsuite.DATA_INT";
    private static final String TAG = "CarCoolKeleos";
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_CAN_MEDIA_INFO_EVT = 4150;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    public String btMusicTitle;
    public int[] iRadarArray;
    private Handler mHandler;
    private byte[] mXFYAirData;
    private byte[] mXFYAirDataOld;
    private int miValidMode;
    public byte[] oldByte;
    public int oldMode;
    public String oldMusicName;
    public String oldPhoneNum;
    private static byte[] mAirDataold = new byte[9];
    public static com.szchoiceway.canbus.FengTian.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FengTian.stBasicInfo();
    public static stOutSideInfo m_stOutSideInfo = new stOutSideInfo();
    private static String strPoneNum = "";
    static boolean bIncoming = false;
    static boolean bIntalking = false;
    private static boolean mVWAirkeyState = true;

    public CarCoolKeleos(Context context) {
        super(context);
        this.iRadarArray = new int[5];
        this.mXFYAirData = new byte[9];
        this.mXFYAirDataOld = new byte[9];
        this.miValidMode = 0;
        this.btMusicTitle = "";
        this.oldPhoneNum = "";
        this.oldMusicName = "";
        this.oldMode = 0;
        this.oldByte = null;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Keleos.CarCoolKeleos.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                switch (msg.what) {
                    case 4146:
                        if (Build.VERSION.SDK_INT >= 25) {
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                            CarCoolKeleos.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            CarCoolKeleos.this.sendQToCan((byte) 36, (byte) 0);
                            CarCoolKeleos.this.sendQToCan((byte) 48, (byte) 0);
                            CarCoolKeleos.this.sendQToCan((byte) 85, (byte) 0);
                            CarCoolKeleos.this.mHandler.removeMessages(4146);
                        }
                        break;
                    case CarCoolKeleos.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                        try {
                            if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                CarCoolKeleos.this.sendQToCan((byte) 41, (byte) 0);
                            }
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                        if (CarCoolKeleos.this.mAirSupplierID != 0) {
                            CarCoolKeleos.this.mHandler.removeMessages(CarCoolKeleos.WHAT_SEND_CAN_SYS_TIME_EVT);
                            CarCoolKeleos.this.mHandler.sendEmptyMessageDelayed(CarCoolKeleos.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                        }
                        if (CarCoolKeleos.this.bFirstPowerOn) {
                            CarCoolKeleos.this.bFirstPowerOn = false;
                            byte[] bArr = {-30, 1, 0};
                            int i = CarCoolKeleos.this.mCarYear;
                            if (i == 0) {
                                bArr[2] = 0;
                            } else if (i == 1) {
                                bArr[2] = 1;
                            } else if (i == 2) {
                                bArr[2] = 2;
                            } else if (i != 3) {
                                bArr[2] = 0;
                            } else {
                                bArr[2] = 3;
                            }
                            CarCoolKeleos.this.SendCmdLstToCanbus(bArr);
                            CarCoolKeleos.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                            CarCoolKeleos.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                            CarCoolKeleos.this.sendQToCan((byte) 48, (byte) 0);
                            CarCoolKeleos.this.sendQToCan((byte) 82, (byte) 0);
                            CarCoolKeleos.this.sendQToCan((byte) 36, (byte) 0);
                            CarCoolKeleos.this.sendQToCan((byte) 85, (byte) 0);
                            CarCoolKeleos.this.sendQToCan((byte) 38, (byte) 0);
                            CarCoolKeleos.this.sendQToCan((byte) 40, (byte) 0);
                            CarCoolKeleos.this.sendQToCan((byte) 56, (byte) 0);
                        }
                        break;
                    case CarCoolKeleos.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                        CarCoolKeleos.this.mHandler.removeMessages(CarCoolKeleos.WHAT_SEND_ARM_SYS_TIME_EVT);
                        CarCoolKeleos.this.mHandler.sendEmptyMessageDelayed(CarCoolKeleos.WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
                        if (CarCoolKeleos.this.mLogoType == 121 || CarCoolKeleos.this.mLogoType == 122) {
                            CarCoolKeleos.this.sendSysRTCTimerToEgdeCan();
                        } else {
                            CarCoolKeleos.this.sendSysRTCTimerToRWRX5Can();
                        }
                        break;
                    case CarCoolKeleos.WHAT_SEND_CAN_MEDIA_INFO_EVT /* 4150 */:
                        CarCoolKeleos.this.mHandler.removeMessages(CarCoolKeleos.WHAT_SEND_CAN_MEDIA_INFO_EVT);
                        CarCoolKeleos.this.mHandler.sendEmptyMessageDelayed(CarCoolKeleos.WHAT_SEND_CAN_MEDIA_INFO_EVT, 3000L);
                        CarCoolKeleos.this.SendMediaInforToCan();
                        break;
                }
            }
        };
        if (this.mCarType == 172 || this.mCarType == 173) {
            int[] iArr = this.iRadarArray;
            iArr[0] = 0;
            iArr[4] = 110;
            iArr[3] = 80;
            iArr[2] = 50;
            iArr[1] = 30;
        } else {
            int[] iArr2 = this.iRadarArray;
            iArr2[0] = 0;
            iArr2[1] = 30;
            iArr2[2] = 60;
            iArr2[3] = 90;
            iArr2[4] = 110;
        }
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        if (this.mLogoType == 121 || this.mLogoType == 122) {
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
        }
        Log.i(TAG, "***CarCoolKeleos****");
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
        if (this.mLogoType == 171) {
            return R.layout.activity_air_koleos_lo_lo;
        }
        if (this.mCarType != 172 && this.mCarType != 173) {
            return this.mCarType == 43 ? R.layout.activity_air_camry_with_seathot : R.layout.activity_air_camry_low;
        }
        if (this.mLogoType == 121) {
            return R.layout.activity_air_edge_hi_with_seathot;
        }
        if (this.mLogoType == 122 || (this.mLogoType == 330 && this.mCarYear == 0)) {
            return R.layout.activity_air_edge_with_seathot;
        }
        return (this.mLogoType == 330 && this.mCarYear == 1) ? R.layout.activity_air_old_f150_hi_with_seathot : R.layout.activity_air_keleo;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        xfyAirBtnClickEvent(key);
    }

    private void xfyAirBtnClickEvent(int key) {
        if (key == 12) {
            sendVWAirKey(35);
            return;
        }
        if (key != 34) {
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
                    sendVWAirKey(11);
                    break;
                case 6:
                    sendVWAirKey(12);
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
                default:
                    switch (key) {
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
                        case 21:
                            if (this.mLogoType == 121 || this.mLogoType == 122 || this.mLogoType == 330) {
                                sendVWAirKey(17);
                            } else {
                                sendVWAirKey(3);
                            }
                            break;
                        case 22:
                            if (this.mLogoType == 172 || this.mLogoType == 173) {
                                sendVWAirKey(3);
                            } else {
                                sendVWAirKey(17);
                            }
                            break;
                        case 23:
                            if (this.mLogoType == 173 || this.mLogoType == 172) {
                                sendVWAirKey(29);
                            } else {
                                sendVWAirKey(17);
                            }
                            break;
                        case 24:
                            if (this.mLogoType == 173 || this.mLogoType == 172) {
                                sendVWAirKey(31);
                            } else {
                                sendVWAirKey(17);
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        sendVWAirKey(15);
    }

    void sendVWAirKey(int key) {
        byte[] bArr = new byte[6];
        bArr[0] = 51;
        bArr[1] = 4;
        bArr[2] = (byte) (key & 255);
        bArr[3] = (byte) (mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 0;
        SendCmdLstToCanbus(bArr);
        mVWAirkeyState = !mVWAirkeyState;
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Keleos.CarCoolKeleos.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    CarCoolKeleos.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Keleos.CarCoolKeleos.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                CarCoolKeleos.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(CarCoolKeleos.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 22) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 53) {
                                if (CarCoolKeleos.this.mAirSupplierID == 5) {
                                    OnHandleCanCarKoreoSpeedInfoCmd(bydata);
                                    return;
                                } else {
                                    OnHandleCanSeatHotCmd(bydata);
                                    return;
                                }
                            }
                            if (b == 65) {
                                if (CarCoolKeleos.this.mAirSupplierID == 5 && CarCoolKeleos.this.mLogoType == 330 && CarCoolKeleos.this.mCarYear == 1) {
                                    Log.i(CarCoolKeleos.TAG, "processCmd_wc: " + EventUtils.bytesToHexString(bydata));
                                    Intent intent = new Intent();
                                    intent.setAction(EventUtils.CAR_AMPLIFIER_EVT);
                                    intent.putExtra(EventUtils.CAR_AMPLIFIER_EVT_TRA, bydata);
                                    CarCoolKeleos.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                    return;
                                }
                                OnHandleCanCrownCarbodyInforCmd(bydata);
                                return;
                            }
                            if (b == 80) {
                                OnHandleCanCarEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b == 82) {
                                OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b != 85) {
                                switch (b) {
                                    case 29:
                                        if (CarCoolKeleos.this.mAirSupplierID == 5 && (CarCoolKeleos.this.mCarType == 173 || CarCoolKeleos.this.mCarType == 172)) {
                                            if (CarCoolKeleos.this.mLogoType == 121 || CarCoolKeleos.this.mLogoType == 122 || CarCoolKeleos.this.mLogoType == 330) {
                                                OnHandleCanFrontRadarInfoCmd(bydata);
                                            }
                                        } else {
                                            OnHandleCanFrontRadarInfoCmd(bydata);
                                        }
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
                            if (Build.VERSION.SDK_INT >= 25) {
                                OnHandleXfyCarAirInfo(bydata);
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(CarCoolKeleos.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCanNew.receive_can_key_time = 0;
                                if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCanNew.iCanCar_button <= 255) {
                                        if (BaseCanNew.iCanCar_button == 1) {
                                            if (CarCoolKeleos.this.mLogoType == 330 && CarCoolKeleos.this.mCarYear == 1) {
                                                return;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 18;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 2) {
                                            if (CarCoolKeleos.this.mLogoType == 330 && CarCoolKeleos.this.mCarYear == 1) {
                                                return;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 19;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 3) {
                                            if (CarCoolKeleos.this.mUpDownSet == 1) {
                                                BaseCanNew.g_byKeyVal = 3;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 2;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            if (CarCoolKeleos.this.mUpDownSet == 1) {
                                                BaseCanNew.g_byKeyVal = 2;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 3;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                                                try {
                                                    if (BaseCanNew.mApp.getEvtService().GetBTStatus() >= 4) {
                                                        BaseCanNew.g_byKeyVal = 22;
                                                    } else {
                                                        BaseCanNew.g_byKeyVal = 23;
                                                    }
                                                } catch (RemoteException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 11) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 19) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 20) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 21) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 22) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 23) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 24) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 25) {
                                            BaseCanNew.g_byKeyVal = 3;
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
                                    if (CarCoolKeleos.this.mLogoType == 330 && CarCoolKeleos.this.mCarYear == 1) {
                                        return;
                                    } else {
                                        BaseCanNew.g_byKeyVal = 18;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 2) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (CarCoolKeleos.this.mLogoType == 330 && CarCoolKeleos.this.mCarYear == 1) {
                                        return;
                                    } else {
                                        BaseCanNew.g_byKeyVal = 19;
                                    }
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
                            Log.i(CarCoolKeleos.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                CarCoolKeleos.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (CarCoolKeleos.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (CarCoolKeleos.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (CarCoolKeleos.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (CarCoolKeleos.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (CarCoolKeleos.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                CarCoolKeleos.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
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
                            if (BaseCanNew.mApp != null) {
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) CarCoolKeleos.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) CarCoolKeleos.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) CarCoolKeleos.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) CarCoolKeleos.this.iRadarArray[bydata[6]];
                            }
                            if ((bydata[7] & 128) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bRadarShowOn = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bRadarShowOn = 0;
                            }
                            if ((bydata[7] & 64) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bRadarDistanceFar = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bRadarDistanceFar = 0;
                            }
                            CarCoolKeleos.m_stBasicInfo.byRadarVolVal = bydata[7] & 7;
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(CarCoolKeleos.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) CarCoolKeleos.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) CarCoolKeleos.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) CarCoolKeleos.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) CarCoolKeleos.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(CarCoolKeleos.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String str;
                            String string;
                            String string2;
                            int i;
                            String string3;
                            String string4;
                            Log.i(CarCoolKeleos.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            Log.i(CarCoolKeleos.TAG, "******mAirSupplierID*****: " + CarCoolKeleos.this.mAirSupplierID);
                            if (CarCoolKeleos.this.mAirSupplierID != 1) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                CarCoolKeleos.this.mCarAirState.bAirOn = true;
                            } else {
                                CarCoolKeleos.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CarCoolKeleos.this.mCarAirState.bAcOn = true;
                            } else {
                                CarCoolKeleos.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                CarCoolKeleos.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                CarCoolKeleos.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                CarCoolKeleos.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                CarCoolKeleos.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                CarCoolKeleos.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                CarCoolKeleos.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                CarCoolKeleos.this.mCarAirState.bDualOn = true;
                            } else {
                                CarCoolKeleos.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                CarCoolKeleos.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                CarCoolKeleos.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                CarCoolKeleos.this.mCarAirState.bRearOn = true;
                            } else {
                                CarCoolKeleos.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                CarCoolKeleos.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                CarCoolKeleos.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                CarCoolKeleos.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                CarCoolKeleos.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                CarCoolKeleos.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                CarCoolKeleos.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                CarCoolKeleos.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                CarCoolKeleos.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            CarCoolKeleos.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            int i2 = bydata[5] & 255;
                            int i3 = bydata[6] & 255;
                            CarCoolKeleos.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            if (CarCoolKeleos.this.mCarAirState.m_byTempUnit == 0) {
                                if (i2 == 0) {
                                    string4 = CarCoolKeleos.this.mContext.getString(R.string.lbl_lo);
                                } else if (i2 == 31) {
                                    string4 = CarCoolKeleos.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string4 = (i2 < 1 || i2 > 254) ? "" : ((((double) (i2 - 1)) * 0.5d) + 18.0d) + "°C";
                                }
                                string = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string4, CarCoolKeleos.this.mbTmpUnitC);
                                str = "°F";
                            } else if (i2 == 0) {
                                str = "°F";
                                string = CarCoolKeleos.this.mContext.getString(R.string.lbl_lo);
                            } else if (i2 != 255) {
                                str = "°F";
                                string = i2 + str;
                            } else {
                                str = "°F";
                                string = CarCoolKeleos.this.mContext.getString(R.string.lbl_hi);
                            }
                            CarCoolKeleos.this.mCarAirState.m_byLeftTemp = string;
                            if (!CarCoolKeleos.this.mCarAirState.bAirOn) {
                                CarCoolKeleos.this.mCarAirState.m_byLeftTemp = "";
                            }
                            if (CarCoolKeleos.this.mCarAirState.m_byTempUnit == 0) {
                                if (i3 == 0) {
                                    string3 = CarCoolKeleos.this.mContext.getString(R.string.lbl_lo);
                                } else if (i3 == 31) {
                                    string3 = CarCoolKeleos.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string3 = (((double) i3) * 0.5d) + "°C";
                                    if (i3 >= 1 && i3 <= 254) {
                                        string3 = ((((double) (i3 - 1)) * 0.5d) + 18.0d) + "°C";
                                    }
                                }
                                string2 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string3, CarCoolKeleos.this.mbTmpUnitC);
                            } else if (i3 == 0) {
                                string2 = CarCoolKeleos.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = i3 != 255 ? i3 + str : CarCoolKeleos.this.mContext.getString(R.string.lbl_hi);
                            }
                            CarCoolKeleos.this.mCarAirState.m_byRighTemp = string2;
                            if (!CarCoolKeleos.this.mCarAirState.bAirOn) {
                                CarCoolKeleos.this.mCarAirState.m_byRighTemp = "";
                            }
                            if ((bydata[7] & 8) > 0) {
                                CarCoolKeleos.this.mCarAirState.bAcMax = true;
                            } else {
                                CarCoolKeleos.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[7] & 128) > 0) {
                                CarCoolKeleos.this.mCarAirState.bHuaFenOn = true;
                            } else {
                                CarCoolKeleos.this.mCarAirState.bHuaFenOn = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                CarCoolKeleos.this.mCarAirState.bRearLock = true;
                                i = 0;
                            } else {
                                i = 0;
                                CarCoolKeleos.this.mCarAirState.bRearLock = false;
                            }
                            ArrayCopyUtil.arraycopy(bydata, i, CarCoolKeleos.this.mCarAirState.mAirData, i, 9);
                            for (int i4 = i; i4 < 8; i4++) {
                                if (bydata[i4] != CarCoolKeleos.mAirDataold[i4]) {
                                    i = 1;
                                }
                                CarCoolKeleos.mAirDataold[i4] = bydata[i4];
                            }
                            if (i != 0) {
                                CarCoolKeleos.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            Log.i(CarCoolKeleos.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(CarCoolKeleos.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if ((bydata[3] & 128) > 0) {
                                Log.i(CarCoolKeleos.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(CarCoolKeleos.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            CarCoolKeleos.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            Log.i(CarCoolKeleos.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            CarCoolKeleos carCoolKeleos = CarCoolKeleos.this;
                            com.szchoiceway.canbus.FengTian.stBasicInfo stbasicinfo = CarCoolKeleos.m_stBasicInfo;
                            int i = (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)) / 16;
                            stbasicinfo.iSpeedVal = i;
                            carCoolKeleos.iCarSpeed = i;
                            byte[] bArr = {(byte) CarCoolKeleos.this.iCarSpeed, CarCoolKeleos.this.byEngineSpeedH, CarCoolKeleos.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            CarCoolKeleos.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            Log.i(CarCoolKeleos.TAG, "OnHandleCanCarEngineSpeedCmd: " + EventUtils.bytesToHexString(bydata));
                            CarCoolKeleos.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            CarCoolKeleos.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) CarCoolKeleos.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            CarCoolKeleos.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTripInfoCmd(byte[] bydata) {
                            if (bydata[2] < 7) {
                                return;
                            }
                            CarCoolKeleos.m_stBasicInfo.m_iAverageSpeed = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iElapsedTime = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iCrusingRange = ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_byUnitType = bydata[9];
                            CarCoolKeleos.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCurrentTripInfoCmd(byte[] bydata) {
                            CarCoolKeleos.m_stBasicInfo.m_byInstantFuelUnit = bydata[3];
                            CarCoolKeleos.m_stBasicInfo.m_iMinFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iInstantfuel = (bydata[5] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            CarCoolKeleos.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanHistoryTripInfoCmd(byte[] bydata) {
                            CarCoolKeleos.m_stBasicInfo.m_byHistoryFuelUnit = bydata[3];
                            CarCoolKeleos.m_stBasicInfo.m_iHistoryFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iHistoryFuelarray[1] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iHistoryFuelarray[2] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iHistoryFuelarray[3] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iHistoryFuelarray[4] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iHistoryFuelarray[5] = (bydata[15] & 255) | ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            CarCoolKeleos.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanPastFifteenHistoryTripInfoCmd(byte[] bydata) {
                            CarCoolKeleos.m_stBasicInfo.m_byMinFuelUnit = bydata[3];
                            CarCoolKeleos.m_stBasicInfo.m_iMinFuelarray[1] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iMinFuelarray[2] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iMinFuelarray[3] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iMinFuelarray[4] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iMinFuelarray[5] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iMinFuelarray[6] = ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[15] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iMinFuelarray[7] = ((bydata[16] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[17] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iMinFuelarray[8] = ((bydata[18] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[19] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iMinFuelarray[9] = ((bydata[20] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[21] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iMinFuelarray[10] = ((bydata[22] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[23] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iMinFuelarray[11] = ((bydata[24] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[25] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iMinFuelarray[12] = ((bydata[26] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[27] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iMinFuelarray[13] = ((bydata[28] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[29] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iMinFuelarray[14] = ((bydata[30] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[31] & 255);
                            CarCoolKeleos.m_stBasicInfo.m_iMinFuelarray[15] = (bydata[33] & 255) | ((bydata[32] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            CarCoolKeleos.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                CarCoolKeleos.m_stBasicInfo.m_bHaveTPMS = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.m_bHaveTPMS = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                CarCoolKeleos.m_stBasicInfo.m_bTPMSShowStyle = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.m_bTPMSShowStyle = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                CarCoolKeleos.m_stBasicInfo.m_bSpareHaveTPMS = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.m_bSpareHaveTPMS = 0;
                            }
                            CarCoolKeleos.m_stBasicInfo.m_byTPMSUnit = 3 & bydata[3];
                            CarCoolKeleos.m_stBasicInfo.m_byFLTmpsData = bydata[4] & 255;
                            CarCoolKeleos.m_stBasicInfo.m_byFRTmpsData = bydata[5] & 255;
                            CarCoolKeleos.m_stBasicInfo.m_byRLTmpsData = bydata[6] & 255;
                            CarCoolKeleos.m_stBasicInfo.m_byRRTmpsData = bydata[7] & 255;
                            CarCoolKeleos.m_stBasicInfo.m_bySpareTmpsData = bydata[8] & 255;
                            CarCoolKeleos.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanVehicleControlSetCmd(byte[] bydata) {
                            Log.i(CarCoolKeleos.TAG, "OnHandleCanVehicleControlSetCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bDatimeRunninglights = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bDatimeRunninglights = 0;
                            }
                            CarCoolKeleos.m_stBasicInfo.byHeadLampsOnSensitivity = (bydata[3] & 112) >> 4;
                            CarCoolKeleos.m_stBasicInfo.bySetCarlightofftime = (bydata[3] & 12) >> 2;
                            CarCoolKeleos.m_stBasicInfo.byHeadlampsAutotimer = bydata[3] & 3;
                            if ((bydata[4] & 128) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bAutoLockbySpeed = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bAutoLockbySpeed = 0;
                            }
                            if ((bydata[4] & 64) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bAutoLockbyshiftFromP = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bAutoLockbyshiftFromP = 0;
                            }
                            if ((bydata[4] & 32) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bAutoLockbyshiftToP = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bAutoLockbyshiftToP = 0;
                            }
                            if ((bydata[4] & 16) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bRemotepressUnlock = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bRemotepressUnlock = 0;
                            }
                            CarCoolKeleos.m_stBasicInfo.byLockUnlockFeekBackTone = bydata[4] & 7;
                            if ((bydata[5] & 128) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bKeyPressUnlock = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bKeyPressUnlock = 0;
                            }
                            if ((bydata[5] & 64) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bDriverDoorUnLock = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bDriverDoorUnLock = 0;
                            }
                            if ((bydata[5] & 32) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bZhiNengDoorLock = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bZhiNengDoorLock = 0;
                            }
                            if ((bydata[5] & 16) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bZhiNengLockOnKeyRun = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bZhiNengLockOnKeyRun = 0;
                            }
                            if ((bydata[5] & 8) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bLockUnlockFeekBackByLights = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bLockUnlockFeekBackByLights = 0;
                            }
                            if ((bydata[6] & 128) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bAcAutoShift = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bAcAutoShift = 0;
                            }
                            if ((bydata[6] & 64) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bIntOutAUTOshift = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bIntOutAUTOshift = 0;
                            }
                            CarCoolKeleos.m_stBasicInfo.byAutoRelockTimer = bydata[6] & 3;
                            CarCoolKeleos.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanHybridIndicateCmd(byte[] bydata) {
                            Log.i(CarCoolKeleos.TAG, "OnHandleCanHybridIndicateCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bHyBridOn = true;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bHyBridOn = false;
                            }
                            CarCoolKeleos.m_stBasicInfo.byFunbattery = (byte) (bydata[3] & 7);
                            if ((bydata[4] & 1) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bDevicebattery = true;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bDevicebattery = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bDevicewheel = true;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bDevicewheel = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bEnginemotor = true;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bEnginemotor = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bEnginewheels = true;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bEnginewheels = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                CarCoolKeleos.m_stBasicInfo.bBatterymotor = true;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.bBatterymotor = false;
                            }
                            Log.i(CarCoolKeleos.TAG, "bEnginewheels: " + CarCoolKeleos.m_stBasicInfo.bEnginewheels);
                            Log.i(CarCoolKeleos.TAG, "bEnginemotor: " + CarCoolKeleos.m_stBasicInfo.bEnginemotor);
                            Log.i(CarCoolKeleos.TAG, "bDevicewheel: " + CarCoolKeleos.m_stBasicInfo.bDevicewheel);
                            Log.i(CarCoolKeleos.TAG, "bDevicebattery: " + CarCoolKeleos.m_stBasicInfo.bDevicebattery);
                            Log.i(CarCoolKeleos.TAG, "byFunbattery: " + ((int) CarCoolKeleos.m_stBasicInfo.byFunbattery));
                            CarCoolKeleos.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                            Log.i(CarCoolKeleos.TAG, "OnHandleCanPwrAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            CarCoolKeleos.m_stBasicInfo.iFADVol = (bydata[3] & 240) >> 4;
                            CarCoolKeleos.m_stBasicInfo.iBALVol = bydata[3] & 15;
                            CarCoolKeleos.m_stBasicInfo.iBassVol = (bydata[4] & 240) >> 4;
                            CarCoolKeleos.m_stBasicInfo.iTrebleVol = bydata[4] & 15;
                            CarCoolKeleos.m_stBasicInfo.iMiddleVol = (bydata[5] & 240) >> 4;
                            CarCoolKeleos.m_stBasicInfo.byASLVal = bydata[5] & 15;
                            Log.i(CarCoolKeleos.TAG, "byASLVal: " + CarCoolKeleos.m_stBasicInfo.byASLVal);
                            Log.i(CarCoolKeleos.TAG, "bydata[5]: " + ((int) bydata[5]));
                            CarCoolKeleos.m_stBasicInfo.iMainVol = bydata[6];
                            CarCoolKeleos.m_stBasicInfo.byLoopbacksoundVal = bydata[7];
                            CarCoolKeleos.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanPwrAMPSysInfoCmd(byte[] bydata) {
                            Log.i(CarCoolKeleos.TAG, "OnHandleCanPwrAMPSysInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) > 0) {
                                CarCoolKeleos.m_stBasicInfo.byOriginalAMPNode = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.byOriginalAMPNode = 0;
                            }
                            if ((bydata[3] & 2) > 0) {
                                CarCoolKeleos.m_stBasicInfo.byBackseatNode = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.byBackseatNode = 0;
                            }
                            if ((bydata[3] & 64) > 0) {
                                CarCoolKeleos.m_stBasicInfo.byAMPPwrOnoff = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.byAMPPwrOnoff = 0;
                            }
                            if ((bydata[3] & 128) > 0) {
                                CarCoolKeleos.m_stBasicInfo.byMuteOn = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.byMuteOn = 0;
                            }
                            if ((bydata[3] & 8) > 0) {
                                CarCoolKeleos.m_stBasicInfo.byCarFullSwitch = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.byCarFullSwitch = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                CarCoolKeleos.m_stBasicInfo.byCarFullCamaraNode = 1;
                            } else {
                                CarCoolKeleos.m_stBasicInfo.byCarFullCamaraNode = 0;
                            }
                            CarCoolKeleos.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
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
                            CarCoolKeleos.this.mCarAirState.byLeftAQSLevel = bydata[3];
                            CarCoolKeleos.this.mCarAirState.byRightAQSLevel = bydata[4];
                            CarCoolKeleos.this.mHandler.sendEmptyMessage(4096);
                        }

                        public void OnHandleCanCarKoreoSpeedInfoCmd(byte[] bydata) {
                            byte[] bArr = {(byte) (bydata[5] & 255), (byte) (bydata[3] & 255), (byte) (bydata[4] & 255)};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            CarCoolKeleos.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCrownCarbodyInforCmd(byte[] bydata) {
                            byte b = bydata[3];
                            if (b != 2) {
                                if (b != 3) {
                                    return;
                                }
                                CarCoolKeleos.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                                CarCoolKeleos.this.byEngineSpeedL = (byte) (bydata[5] & 255);
                                byte[] bArr = {(byte) CarCoolKeleos.this.iCarSpeed, CarCoolKeleos.this.byEngineSpeedH, CarCoolKeleos.this.byEngineSpeedL};
                                Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                                CarCoolKeleos.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                return;
                            }
                            CarCoolKeleos carCoolKeleos = CarCoolKeleos.this;
                            com.szchoiceway.canbus.FengTian.stBasicInfo stbasicinfo = CarCoolKeleos.m_stBasicInfo;
                            int i = (((bydata[15] & 255) * 256) + (bydata[16] & 255)) / 100;
                            stbasicinfo.iSpeedVal = i;
                            carCoolKeleos.iCarSpeed = i;
                            byte[] bArr2 = {(byte) CarCoolKeleos.this.iCarSpeed, CarCoolKeleos.this.byEngineSpeedH, CarCoolKeleos.this.byEngineSpeedL};
                            Intent intent2 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent2.putExtra("EventUtils.CAR_CAN_DATA", bArr2);
                            CarCoolKeleos.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                        }

                        public void OnHandleXfyCarAirInfo(byte[] bydata) {
                            Log.i(CarCoolKeleos.TAG, "OnHandleXfyCarAirInfo: " + EventUtils.bytesToHexString(bydata));
                            boolean z = false;
                            if (bydata[2] == 9) {
                                ArrayCopyUtil.arraycopy(bydata, 3, CarCoolKeleos.this.mXFYAirData, 0, 9);
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 3, CarCoolKeleos.this.mXFYAirData, 0, 8);
                            }
                            if (!Arrays.equals(CarCoolKeleos.this.mXFYAirData, CarCoolKeleos.this.mXFYAirDataOld)) {
                                ArrayCopyUtil.arraycopy(CarCoolKeleos.this.mXFYAirData, 0, CarCoolKeleos.this.mXFYAirDataOld, 0, CarCoolKeleos.this.mXFYAirData.length);
                                z = true;
                            }
                            Log.i(CarCoolKeleos.TAG, "OnHandleXfyCarAirInfo brefreshUI: " + z);
                            if (z) {
                                CarCoolKeleos.this.mBaseHandler.sendMessage(CarCoolKeleos.this.mBaseHandler.obtainMessage(4096, CarCoolKeleos.this.mXFYAirData));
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

    public void sendSysRTCTimerToRWRX5Can() {
        byte[] bArr = {-58, 5, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        bArr[2] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        bArr[5] = (byte) calendar.get(11);
        bArr[6] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendSysRTCTimerToEgdeCan() {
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

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public static com.szchoiceway.canbus.FengTian.stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void paraseAirDataFromBroadcast(byte[] bydata) {
        String string;
        Log.i(TAG, "paraseAirDataFromBroadcast: " + EventUtils.bytesToHexString(bydata));
        if (bydata != null && bydata.length > 0) {
            int i = bydata[0] & 255;
            String string2 = "";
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
            if (i3 != 0 && i3 != 255) {
                if (i3 <= 16) {
                    string2 = this.mContext.getString(R.string.lbl_lo);
                } else if (i3 >= 80) {
                    string2 = this.mContext.getString(R.string.lbl_hi);
                } else {
                    int i4 = i3 * 5;
                    string2 = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
                }
            }
            this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
            int i5 = bydata[2] & 15;
            this.mCarAirState.byFunStrength = i5;
            if (i5 > 0) {
                this.mCarAirState.bAirOn = true;
            } else {
                this.mCarAirState.bAirOn = false;
            }
            int i6 = 255 & ((bydata[2] & 240) >> 4);
            if (!this.mCarAirState.bAirOn) {
                i6 = 0;
            }
            switch (i6) {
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
            if ((bydata[4] & 1) > 0) {
                this.mCarAirState.bSmallAutoOn = true;
            } else {
                this.mCarAirState.bSmallAutoOn = false;
            }
            if ((2 & bydata[4]) > 0) {
                this.mCarAirState.bAcOn = true;
            } else {
                this.mCarAirState.bAcOn = false;
            }
            if ((bydata[3] & 4) > 0) {
                this.mCarAirState.bRearLock = true;
            } else {
                this.mCarAirState.bRearLock = false;
            }
            if ((bydata[3] & 64) > 0) {
                this.mCarAirState.bAjustAirSoft = true;
            } else {
                this.mCarAirState.bAjustAirSoft = false;
            }
            if ((bydata[3] & 128) > 0) {
                this.mCarAirState.bAjustAirFast = true;
            } else {
                this.mCarAirState.bAjustAirFast = false;
            }
            if ((bydata[4] & 4) > 0) {
                this.mCarAirState.bDualOn = true;
            } else {
                this.mCarAirState.bDualOn = false;
            }
            if ((bydata[4] & 16) > 0) {
                this.mCarAirState.bAcMax = true;
            } else {
                this.mCarAirState.bAcMax = false;
            }
            if ((bydata[4] & 16) > 0) {
                this.mCarAirState.bHuaFenOn = true;
            } else {
                this.mCarAirState.bHuaFenOn = false;
            }
            if ((bydata[4] & 128) > 0) {
                this.mCarAirState.bMaxFrontOn = true;
            } else {
                this.mCarAirState.bMaxFrontOn = false;
            }
            if ((bydata[4] & 64) > 0) {
                this.mCarAirState.bRearOn = true;
            } else {
                this.mCarAirState.bRearOn = false;
            }
            if ((bydata[4] & 8) > 0) {
                this.mCarAirState.bOutCircleOn = true;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
            if ((bydata[4] & 32) > 0) {
                this.mCarAirState.bAQSInCircle = true;
            } else {
                this.mCarAirState.bAQSInCircle = false;
            }
            if (this.mLogoType == 122 || (this.mLogoType == 330 && this.mCarYear == 0)) {
                this.mCarAirState.bDualHide = true;
            }
            byte b = bydata[6];
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendModeInfoToCan() {
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            this.miValidMode = mApp.getEvtService().getValidMode();
            Log.i(TAG, "****iValidMode**** == " + this.miValidMode);
            SendKeleoModeInfo(this.miValidMode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleBTStateEvent() {
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            int validMode = mApp.getEvtService().getValidMode();
            int i = this.mBTConnectState;
            Log.i(TAG, "****iValidMode**** == " + validMode);
            Log.i(TAG, "****phoneMode**** == " + i);
            if (validMode == 6 || mApp.getEvtService().GetBTStatus() >= 3) {
                int length = (strPoneNum.length() * 2) + 3;
                byte[] bArr = new byte[length];
                bArr[0] = 112;
                bArr[1] = (byte) (length - 2);
                bArr[2] = 16;
                if (mApp.getEvtService().GetBTStatus() == 5 || mApp.getEvtService().GetBTStatus() == 4 || mApp.getEvtService().GetBTStatus() == 6) {
                    bIncoming = true;
                } else if ((i == 3 || i == 0 || i == 1) && bIncoming) {
                    bIntalking = false;
                    bIncoming = false;
                    this.oldPhoneNum = "";
                    Log.i(TAG, "onReoldPhoneNumceive: " + this.oldPhoneNum);
                    if (mApp.getEvtService().getValidMode() != 6) {
                        SendKeleoModeInfo(this.oldMode);
                        SendCmdLstToCanbus(this.oldByte);
                        Log.i(TAG, "****oldMode**** == " + this.oldMode);
                    } else {
                        SendCmdLstToCanbus(new byte[]{-64, 8, 5, -1, 0, 0, 0, 0, 0, 0});
                    }
                }
                ArrayCopyUtil.arraycopy(stringToUnicode(strPoneNum), 0, bArr, 3, strPoneNum.length() * 2);
                Log.i(TAG, "onReceivestrPoneNum" + strPoneNum);
                if (bIncoming) {
                    Log.i(TAG, "onReoldPhoneNumceive1: " + this.oldPhoneNum + "strPoneNum" + strPoneNum);
                    String str = this.oldPhoneNum;
                    String str2 = strPoneNum;
                    if (str != str2) {
                        this.oldPhoneNum = str2;
                        Log.i(TAG, "onReoldPhoneNumceive2: " + this.oldPhoneNum);
                        SendKeleoModeInfo(6);
                        try {
                            Thread.sleep(200L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        SendCmdLstToCanbus(bArr);
                        try {
                            Thread.sleep(200L);
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                        SendCmdLstToCanbus(bArr);
                        Log.i(TAG, "onReoldPhoneNumceive3: " + EventUtils.bytesToHexString(bArr));
                    }
                }
                Log.i(TAG, "onReceivestrPoneNum: " + EventUtils.bytesToHexString(bArr));
            }
        } catch (RemoteException e3) {
            e3.printStackTrace();
        }
    }

    public void SendKeleoModeInfo(int iMode) {
        if (!bIncoming && !bIntalking) {
            SendKeleoMediaInfo(iMode);
        } else if (iMode == 6) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 5, -1, 0, 0, 0, 0, 0, 0});
        }
    }

    public void SendKeleoMediaInfo(int iMode) {
        if (mApp == null) {
            return;
        }
        if (iMode != 6) {
            this.oldMode = iMode;
        }
        if (iMode == 40) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 7, 48, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 10) {
            byte[] bArr = {-64, 8, 8, -1, 0, 0, 0, 0, 0, 0};
            try {
                bArr[4] = (byte) (mApp.getEvtService().getValidCurFolder() + 1);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            SendCmdLstToCanbus(bArr);
            SendMediaInforToCan();
            return;
        }
        if (iMode == 11) {
            byte[] bArr2 = {-64, 8, 8, -1, 0, 0, 0, 0, 0, 0};
            try {
                if (mApp != null && mApp.getEvtService() != null) {
                    int validCurTrack = mApp.getEvtService().getValidCurTrack() + 1;
                    Log.i(TAG, "SendKeleoMediaInfo: " + validCurTrack);
                    bArr2[4] = (byte) validCurTrack;
                }
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
            SendCmdLstToCanbus(bArr2);
            SendMediaInforToCan();
            return;
        }
        if (iMode == 6) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 5, -1, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 7) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 11, -1, 1, 0, 0, 0, 0, 0});
            SendMediaInforToCan();
        } else if (iMode == 9) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 3, 34, 0, 0, 0, 0, 0, 0});
        } else {
            if (iMode == 1) {
                return;
            }
            SendCmdLstToCanbus(new byte[]{-64, 8, 7, 48, 0, 0, 0, 0, 0, 0});
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendMediaInfoToCan() {
        try {
            if (mApp.getEvtService() != null) {
                this.miValidMode = mApp.getEvtService().getValidMode();
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        SendKeleoModeInfo(this.miValidMode);
    }

    public void SendMediaInforToCan() {
        int length;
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
                mApp.getEvtService().getValidModeTitleInfor();
                String validModeTitleAllInfor = mApp.getEvtService().getValidModeTitleAllInfor();
                if (validMode == 7) {
                    validModeTitleAllInfor = this.btMusicTitle;
                }
                if (validModeTitleAllInfor == null) {
                    validModeTitleAllInfor = "";
                }
                int i = 14;
                if (validModeTitleAllInfor.length() > 0 && validModeTitleAllInfor.length() <= 14) {
                    length = validModeTitleAllInfor.length();
                } else {
                    if (validModeTitleAllInfor.length() > 14) {
                        validModeTitleAllInfor = validModeTitleAllInfor.substring(0, 12) + "..";
                        length = validModeTitleAllInfor.length();
                    } else {
                        validModeTitleAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                    }
                    byte[] bArr = new byte[i + 3];
                    bArr[0] = 112;
                    bArr[1] = (byte) ((validModeTitleAllInfor.length() * 2) + 1);
                    bArr[2] = 16;
                    ArrayCopyUtil.arraycopy(stringToUnicode(validModeTitleAllInfor), 0, bArr, 3, validModeTitleAllInfor.length() * 2);
                    this.oldByte = bArr;
                    SendCmdLstToCanbus(bArr);
                }
                i = length * 2;
                byte[] bArr2 = new byte[i + 3];
                bArr2[0] = 112;
                bArr2[1] = (byte) ((validModeTitleAllInfor.length() * 2) + 1);
                bArr2[2] = 16;
                ArrayCopyUtil.arraycopy(stringToUnicode(validModeTitleAllInfor), 0, bArr2, 3, validModeTitleAllInfor.length() * 2);
                this.oldByte = bArr2;
                SendCmdLstToCanbus(bArr2);
            }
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte[] bArr = {-64, 8, 1, 1, 0, 0, 0, 0, 0, 0};
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            int[] radioFreqList = mApp.getEvtService().getRadioFreqList();
            if (radioBand <= 2) {
                bArr[4] = (byte) (radioBand + 1);
                bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[6] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[7] = (byte) (mApp.getEvtService().getRadioNum() + 1);
                int radioFreq = mApp.getEvtService().getRadioFreq();
                for (int i : radioFreqList) {
                    if (radioFreq == i) {
                        bArr[7] = (byte) (mApp.getEvtService().getRadioNum() + 1);
                        break;
                    }
                    bArr[7] = 0;
                }
            } else {
                if (radioBand == 3) {
                    bArr[4] = 17;
                } else {
                    bArr[4] = 18;
                }
                bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[6] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[7] = (byte) (mApp.getEvtService().getRadioNum() + 1);
                int radioFreq2 = mApp.getEvtService().getRadioFreq();
                for (int i2 : radioFreqList) {
                    if (radioFreq2 == i2) {
                        bArr[7] = (byte) (mApp.getEvtService().getRadioNum() + 1);
                        break;
                    }
                    bArr[7] = 0;
                }
            }
            this.oldByte = bArr;
            SendCmdLstToCanbus(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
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

    public void SendVolInfo(int iMainVol) {
        byte[] bArr = {-60, 1, 0};
        bArr[2] = (byte) iMainVol;
        SendCmdLstToCanbus(bArr);
    }

    public void SendPhoneInfo(int iBtStatus) {
        byte[] bArr = {-59, 7, 0, 0, 0, 0, 0, 0, 0};
        bArr[2] = (byte) iBtStatus;
        SendCmdLstToCanbus(bArr);
    }

    public static byte[] stringToUnicode(String s) {
        byte[] bArr = new byte[s.length() * 2];
        for (int i = 0; i < s.length(); i++) {
            char cCharAt = s.charAt(i);
            int i2 = i * 2;
            bArr[i2] = (byte) ((cCharAt >> '\b') & 255);
            bArr[i2 + 1] = (byte) (cCharAt & 255);
        }
        return bArr;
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
            Log.i(TAG, "SendCmdLstToCanbus byData: " + EventUtils.bytesToHexString(bArr));
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            mApp.getEvtService().sendCanbusData(bArr2);
            mApp.setOutputData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
