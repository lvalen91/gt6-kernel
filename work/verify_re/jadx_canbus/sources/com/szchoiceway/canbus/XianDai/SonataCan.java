package com.szchoiceway.canbus.XianDai;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class SonataCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 40;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 22;
    public static final byte CAN_CAR_SPEED_INFO_CMD1 = 106;
    public static final byte CAN_ENGINE_SPEED_CMD1 = 104;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_HYBRID_INDICATE_CMD = 31;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_PAST_FIFTEEN_TRIP_INFO_CMD = 39;
    public static final byte CAN_PWR_AMP_INFO_CMD = 49;
    public static final byte CAN_PWR_AMP_SYS_INFO_CMD = 50;
    public static final byte CAN_TPMS_INFO_CMD = 37;
    public static final byte CAN_TRIP_INFO_CMD = 33;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 82;
    public static final byte CAN_TURN_LIGHT_INFO_CMD1 = 103;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 38;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 80;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final String TAG = "SonataCan";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_REQUEST_SPEED_ENGINH_INFO_EVT = 4232;
    private static final int WHAT_REQUEST_SPEED_INFO_EVT = 4240;
    private static final int WHAT_SEND_CAN_CAR_TYPE_EVT = 4148;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    public int[] iRadarArray;
    private Handler mHandler;
    public static com.szchoiceway.canbus.FengTian.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FengTian.stBasicInfo();
    private static byte[] mAirDataold = new byte[9];
    private static boolean mVWAirkeyState = true;

    public SonataCan(Context context) {
        super(context);
        this.iRadarArray = new int[5];
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.XianDai.SonataCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                switch (msg.what) {
                    case 4146:
                        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                        intent.putExtra(EventUtils.CAR_DOOR_DATA, (byte) (BaseCanNew.mbyDoorData & 248));
                        SonataCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        SonataCan.this.mHandler.removeMessages(4146);
                        break;
                    case SonataCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                        SonataCan.this.sendVWAirKey(7);
                        SonataCan.this.sendQToCan((byte) 41, (byte) 0);
                        SonataCan.this.sendQToCan((byte) 36, (byte) 0);
                        SonataCan.this.sendQToCan((byte) 85, (byte) 0);
                        SonataCan.this.sendQToCan((byte) 48, (byte) 0);
                        SonataCan.this.mHandler.removeMessages(SonataCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                        SonataCan.this.mHandler.sendEmptyMessageDelayed(SonataCan.WHAT_SEND_CAN_SYS_TIME_EVT, 10000L);
                        break;
                    case SonataCan.WHAT_SEND_CAN_CAR_TYPE_EVT /* 4148 */:
                        if (SonataCan.this.mCustomerType == 1) {
                            SonataCan.this.sendVWAirKey(7);
                        }
                        if (SonataCan.this.mCarType == 60) {
                            SonataCan.this.SendCmdLstToCanbus(new byte[]{-30, 1, 80});
                            SonataCan.this.mHandler.removeMessages(SonataCan.WHAT_SEND_CAN_CAR_TYPE_EVT);
                            SonataCan.this.mHandler.sendEmptyMessageDelayed(SonataCan.WHAT_SEND_CAN_CAR_TYPE_EVT, 3000L);
                        } else if (SonataCan.this.mCarType == 76) {
                            SonataCan.this.SendCmdLstToCanbus(new byte[]{-30, 1, 81});
                            SonataCan.this.mHandler.removeMessages(SonataCan.WHAT_SEND_CAN_CAR_TYPE_EVT);
                            SonataCan.this.mHandler.sendEmptyMessageDelayed(SonataCan.WHAT_SEND_CAN_CAR_TYPE_EVT, 3000L);
                        } else if (SonataCan.this.mCarType == 77) {
                            SonataCan.this.SendCmdLstToCanbus(new byte[]{-30, 1, 84});
                            SonataCan.this.mHandler.removeMessages(SonataCan.WHAT_SEND_CAN_CAR_TYPE_EVT);
                            SonataCan.this.mHandler.sendEmptyMessageDelayed(SonataCan.WHAT_SEND_CAN_CAR_TYPE_EVT, 3000L);
                        }
                        break;
                }
            }
        };
        if (this.mAirSupplierID == 4) {
            int[] iArr = this.iRadarArray;
            iArr[0] = 160;
            iArr[1] = 10;
            iArr[2] = 80;
            iArr[3] = 120;
        } else {
            int[] iArr2 = this.iRadarArray;
            iArr2[0] = 160;
            iArr2[1] = 120;
            iArr2[2] = 80;
            iArr2[3] = 30;
        }
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_CAR_TYPE_EVT, 3000L);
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
        if (this.mCarType == 77 || this.mCarType == 76) {
            return R.layout.activity_air_sonata_hi;
        }
        return this.mCustomerType == 5 ? R.layout.activity_air_sonata_low_ksp : R.layout.activity_air_sonata_low;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.XianDai.SonataCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    SonataCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.XianDai.SonataCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                SonataCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(SonataCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 22) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 39) {
                                OnHandleCanPastFifteenHistoryTripInfoCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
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
                                        OnHandleCanBackRadarInfoCmd(bydata);
                                        break;
                                    case 35:
                                        OnHandleCanFrontRadarInfoCmd(bydata);
                                        break;
                                    case 36:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                    case 37:
                                        OnHandleCanTpmsInfoCmd(bydata);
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
                            OnHandleCanEngineSpeedCmd(bydata);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(SonataCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                            BaseCanNew.g_byKeyVal = 59;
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
                                            BaseCanNew.g_byKeyVal = 247;
                                        } else if (BaseCanNew.iCanCar_button == 16) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 23) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 24) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 57) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 58) {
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
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(SonataCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                SonataCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(SonataCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            if (SonataCan.this.mAirSupplierID == 4) {
                                BaseCanNew.mbyDoorData = (byte) (bydata[4] & 248);
                                if ((bydata[4] & 2) > 0) {
                                    SonataCan.m_stBasicInfo.bDoorFRightOn = true;
                                } else {
                                    SonataCan.m_stBasicInfo.bDoorFRightOn = false;
                                }
                                if ((bydata[4] & 1) > 0) {
                                    SonataCan.m_stBasicInfo.bDoorFLeftOn = true;
                                } else {
                                    SonataCan.m_stBasicInfo.bDoorFLeftOn = false;
                                }
                                if ((bydata[4] & 8) > 0) {
                                    SonataCan.m_stBasicInfo.bDoorRRightOn = true;
                                } else {
                                    SonataCan.m_stBasicInfo.bDoorRRightOn = false;
                                }
                                if ((bydata[4] & 4) > 0) {
                                    SonataCan.m_stBasicInfo.bDoorRLeftOn = true;
                                } else {
                                    SonataCan.m_stBasicInfo.bDoorRLeftOn = false;
                                }
                                if ((bydata[4] & 16) > 0) {
                                    SonataCan.m_stBasicInfo.bBCMCoverOn = true;
                                } else {
                                    SonataCan.m_stBasicInfo.bBCMCoverOn = false;
                                }
                                if (SonataCan.this.bYouTai) {
                                    if (SonataCan.m_stBasicInfo.bDoorFLeftOn) {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                                    } else {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                                    }
                                    if (SonataCan.m_stBasicInfo.bDoorFRightOn) {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                                    } else {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                                    }
                                    if (SonataCan.m_stBasicInfo.bDoorRLeftOn) {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                                    } else {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                                    }
                                    if (SonataCan.m_stBasicInfo.bDoorRRightOn) {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                                    } else {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                                    }
                                } else {
                                    if (SonataCan.m_stBasicInfo.bDoorFLeftOn) {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                                    } else {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                                    }
                                    if (SonataCan.m_stBasicInfo.bDoorFRightOn) {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                                    } else {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                                    }
                                    if (SonataCan.m_stBasicInfo.bDoorRLeftOn) {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                                    } else {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                                    }
                                    if (SonataCan.m_stBasicInfo.bDoorRRightOn) {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                                    } else {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                                    }
                                }
                                if (SonataCan.m_stBasicInfo.bBCMCoverOn) {
                                    BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                                } else {
                                    BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                                }
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (bydata[3] & 0);
                                if ((bydata[3] & 128) > 0) {
                                    SonataCan.m_stBasicInfo.bDoorFRightOn = true;
                                } else {
                                    SonataCan.m_stBasicInfo.bDoorFRightOn = false;
                                }
                                if ((bydata[3] & 64) > 0) {
                                    SonataCan.m_stBasicInfo.bDoorFLeftOn = true;
                                } else {
                                    SonataCan.m_stBasicInfo.bDoorFLeftOn = false;
                                }
                                if ((bydata[3] & 32) > 0) {
                                    SonataCan.m_stBasicInfo.bDoorRRightOn = true;
                                } else {
                                    SonataCan.m_stBasicInfo.bDoorRRightOn = false;
                                }
                                if ((bydata[3] & 16) > 0) {
                                    SonataCan.m_stBasicInfo.bDoorRLeftOn = true;
                                } else {
                                    SonataCan.m_stBasicInfo.bDoorRLeftOn = false;
                                }
                                if ((bydata[3] & 8) > 0) {
                                    SonataCan.m_stBasicInfo.bBCMCoverOn = true;
                                } else {
                                    SonataCan.m_stBasicInfo.bBCMCoverOn = false;
                                }
                                if (SonataCan.this.bYouTai) {
                                    if (SonataCan.m_stBasicInfo.bDoorFLeftOn) {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                                    } else {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                                    }
                                    if (SonataCan.m_stBasicInfo.bDoorFRightOn) {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                                    } else {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                                    }
                                    if (SonataCan.m_stBasicInfo.bDoorRLeftOn) {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                                    } else {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                                    }
                                    if (SonataCan.m_stBasicInfo.bDoorRRightOn) {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                                    } else {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                                    }
                                } else {
                                    if (SonataCan.m_stBasicInfo.bDoorFLeftOn) {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                                    } else {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                                    }
                                    if (SonataCan.m_stBasicInfo.bDoorFRightOn) {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                                    } else {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                                    }
                                    if (SonataCan.m_stBasicInfo.bDoorRLeftOn) {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                                    } else {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                                    }
                                    if (SonataCan.m_stBasicInfo.bDoorRRightOn) {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                                    } else {
                                        BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                                    }
                                }
                                if (SonataCan.m_stBasicInfo.bBCMCoverOn) {
                                    BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                                } else {
                                    BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                                }
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, (byte) (BaseCanNew.mbyDoorData & 248));
                                Log.i(SonataCan.TAG, "OnHandleCanBasicStatusCmdmbyDoorData: " + (BaseCanNew.mbyDoorData & 248));
                                SonataCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(SonataCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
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
                            if (bydata[3] >= 0 && bydata[3] <= 3) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) SonataCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 3) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) SonataCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 3) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) SonataCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 3) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) SonataCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(SonataCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 3) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) SonataCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 3) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) SonataCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 3) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) SonataCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 3) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) SonataCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(SonataCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            Log.i(SonataCan.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(SonataCan.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if ((bydata[3] & 128) > 0) {
                                Log.i(SonataCan.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(SonataCan.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            SonataCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            SonataCan sonataCan = SonataCan.this;
                            com.szchoiceway.canbus.FengTian.stBasicInfo stbasicinfo = SonataCan.m_stBasicInfo;
                            int i = (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)) / 16;
                            stbasicinfo.iSpeedVal = i;
                            sonataCan.iCarSpeed = i;
                            byte[] bArr = {(byte) SonataCan.this.iCarSpeed, SonataCan.this.byEngineSpeedH, SonataCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            SonataCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            SonataCan.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                            SonataCan.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            byte[] bArr = {(byte) SonataCan.this.iCarSpeed, bydata[3], bydata[4]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            SonataCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTripInfoCmd(byte[] bydata) {
                            if (bydata[2] < 7) {
                                return;
                            }
                            SonataCan.m_stBasicInfo.m_iAverageSpeed = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            SonataCan.m_stBasicInfo.m_iElapsedTime = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                            SonataCan.m_stBasicInfo.m_iCrusingRange = ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            SonataCan.m_stBasicInfo.m_byUnitType = bydata[9];
                            Log.i(SonataCan.TAG, "m_iAverageSpeed = " + SonataCan.m_stBasicInfo.m_iAverageSpeed);
                            Log.i(SonataCan.TAG, "m_iElapsedTime = " + SonataCan.m_stBasicInfo.m_iElapsedTime);
                            Log.i(SonataCan.TAG, "m_iCrusingRange = " + SonataCan.m_stBasicInfo.m_iCrusingRange);
                            Log.i(SonataCan.TAG, "m_byUnitType = " + SonataCan.m_stBasicInfo.m_byUnitType);
                            SonataCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCurrentTripInfoCmd(byte[] bydata) {
                            SonataCan.m_stBasicInfo.m_byInstantFuelUnit = bydata[3];
                            SonataCan.m_stBasicInfo.m_iMinFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            SonataCan.m_stBasicInfo.m_iInstantfuel = (bydata[5] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            SonataCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanHistoryTripInfoCmd(byte[] bydata) {
                            SonataCan.m_stBasicInfo.m_byHistoryFuelUnit = bydata[3];
                            SonataCan.m_stBasicInfo.m_iHistoryFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            SonataCan.m_stBasicInfo.m_iHistoryFuelarray[1] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            SonataCan.m_stBasicInfo.m_iHistoryFuelarray[2] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            SonataCan.m_stBasicInfo.m_iHistoryFuelarray[3] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            SonataCan.m_stBasicInfo.m_iHistoryFuelarray[4] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            SonataCan.m_stBasicInfo.m_iHistoryFuelarray[5] = (bydata[15] & 255) | ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            SonataCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanPastFifteenHistoryTripInfoCmd(byte[] bydata) {
                            SonataCan.m_stBasicInfo.m_byMinFuelUnit = bydata[3];
                            SonataCan.m_stBasicInfo.m_iMinFuelarray[1] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            SonataCan.m_stBasicInfo.m_iMinFuelarray[2] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            SonataCan.m_stBasicInfo.m_iMinFuelarray[3] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            SonataCan.m_stBasicInfo.m_iMinFuelarray[4] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            SonataCan.m_stBasicInfo.m_iMinFuelarray[5] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            SonataCan.m_stBasicInfo.m_iMinFuelarray[6] = ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[15] & 255);
                            SonataCan.m_stBasicInfo.m_iMinFuelarray[7] = ((bydata[16] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[17] & 255);
                            SonataCan.m_stBasicInfo.m_iMinFuelarray[8] = ((bydata[18] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[19] & 255);
                            SonataCan.m_stBasicInfo.m_iMinFuelarray[9] = ((bydata[20] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[21] & 255);
                            SonataCan.m_stBasicInfo.m_iMinFuelarray[10] = ((bydata[22] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[23] & 255);
                            SonataCan.m_stBasicInfo.m_iMinFuelarray[11] = ((bydata[24] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[25] & 255);
                            SonataCan.m_stBasicInfo.m_iMinFuelarray[12] = ((bydata[26] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[27] & 255);
                            SonataCan.m_stBasicInfo.m_iMinFuelarray[13] = ((bydata[28] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[29] & 255);
                            SonataCan.m_stBasicInfo.m_iMinFuelarray[14] = ((bydata[30] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[31] & 255);
                            SonataCan.m_stBasicInfo.m_iMinFuelarray[15] = (bydata[33] & 255) | ((bydata[32] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            SonataCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                SonataCan.m_stBasicInfo.m_bHaveTPMS = 1;
                            } else {
                                SonataCan.m_stBasicInfo.m_bHaveTPMS = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                SonataCan.m_stBasicInfo.m_bTPMSShowStyle = 1;
                            } else {
                                SonataCan.m_stBasicInfo.m_bTPMSShowStyle = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                SonataCan.m_stBasicInfo.m_bSpareHaveTPMS = 1;
                            } else {
                                SonataCan.m_stBasicInfo.m_bSpareHaveTPMS = 0;
                            }
                            SonataCan.m_stBasicInfo.m_byTPMSUnit = 3 & bydata[3];
                            SonataCan.m_stBasicInfo.m_byFLTmpsData = bydata[4] & 255;
                            SonataCan.m_stBasicInfo.m_byFRTmpsData = bydata[5] & 255;
                            SonataCan.m_stBasicInfo.m_byRLTmpsData = bydata[6] & 255;
                            SonataCan.m_stBasicInfo.m_byRRTmpsData = bydata[7] & 255;
                            SonataCan.m_stBasicInfo.m_bySpareTmpsData = bydata[8] & 255;
                            SonataCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanHybridIndicateCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                SonataCan.m_stBasicInfo.bHyBridOn = true;
                            } else {
                                SonataCan.m_stBasicInfo.bHyBridOn = false;
                            }
                            SonataCan.m_stBasicInfo.byFunbattery = (byte) (bydata[3] & 15);
                            if ((bydata[4] & 1) > 0) {
                                SonataCan.m_stBasicInfo.bDevicebattery = true;
                            } else {
                                SonataCan.m_stBasicInfo.bDevicebattery = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                SonataCan.m_stBasicInfo.bDevicewheel = true;
                            } else {
                                SonataCan.m_stBasicInfo.bDevicewheel = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                SonataCan.m_stBasicInfo.bEnginemotor = true;
                            } else {
                                SonataCan.m_stBasicInfo.bEnginemotor = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                SonataCan.m_stBasicInfo.bEnginewheels = true;
                            } else {
                                SonataCan.m_stBasicInfo.bEnginewheels = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                SonataCan.m_stBasicInfo.bBatterymotor = true;
                            } else {
                                SonataCan.m_stBasicInfo.bBatterymotor = false;
                            }
                            SonataCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                            Log.i(SonataCan.TAG, "OnHandleCanPwrAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            SonataCan.m_stBasicInfo.iFADVol = (bydata[3] & 240) >> 4;
                            SonataCan.m_stBasicInfo.iBALVol = bydata[3] & 15;
                            SonataCan.m_stBasicInfo.iBassVol = (bydata[4] & 240) >> 4;
                            SonataCan.m_stBasicInfo.iTrebleVol = bydata[4] & 15;
                            SonataCan.m_stBasicInfo.iMiddleVol = (bydata[5] & 240) >> 4;
                            SonataCan.m_stBasicInfo.byASLVal = bydata[5] & 15;
                            Log.i(SonataCan.TAG, "byASLVal: " + SonataCan.m_stBasicInfo.byASLVal);
                            Log.i(SonataCan.TAG, "bydata[5]: " + ((int) bydata[5]));
                            SonataCan.m_stBasicInfo.iMainVol = bydata[6];
                            SonataCan.m_stBasicInfo.byLoopbacksoundVal = bydata[7];
                            SonataCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanPwrAMPSysInfoCmd(byte[] bydata) {
                            Log.i(SonataCan.TAG, "OnHandleCanPwrAMPSysInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) > 0) {
                                SonataCan.m_stBasicInfo.byOriginalAMPNode = 1;
                            } else {
                                SonataCan.m_stBasicInfo.byOriginalAMPNode = 0;
                            }
                            if ((bydata[3] & 2) > 0) {
                                SonataCan.m_stBasicInfo.byBackseatNode = 1;
                            } else {
                                SonataCan.m_stBasicInfo.byBackseatNode = 0;
                            }
                            if ((bydata[3] & 64) > 0) {
                                SonataCan.m_stBasicInfo.byAMPPwrOnoff = 1;
                            } else {
                                SonataCan.m_stBasicInfo.byAMPPwrOnoff = 0;
                            }
                            if ((bydata[3] & 128) > 0) {
                                SonataCan.m_stBasicInfo.byMuteOn = 1;
                            } else {
                                SonataCan.m_stBasicInfo.byMuteOn = 0;
                            }
                            if ((bydata[3] & 8) > 0) {
                                SonataCan.m_stBasicInfo.byCarFullSwitch = 1;
                            } else {
                                SonataCan.m_stBasicInfo.byCarFullSwitch = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                SonataCan.m_stBasicInfo.byCarFullCamaraNode = 1;
                            } else {
                                SonataCan.m_stBasicInfo.byCarFullCamaraNode = 0;
                            }
                            SonataCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            byte b = bydata[4];
                            byte b2 = bydata[3];
                            SonataCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            SonataCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) SonataCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            SonataCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(SonataCan.TAG, "strCanVer: " + str);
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

    public static com.szchoiceway.canbus.FengTian.stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void paraseAirDataFromBroadcast(byte[] bydata) {
        String string;
        String string2;
        Log.i(TAG, "paraseAirDataFromBroadcast: " + EventUtils.bytesToHexString(bydata));
        if (bydata == null) {
            return;
        }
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
        if (this.mCarType == 60) {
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
        this.mCarAirState.byFunStrength = i5;
        if (this.mCarType == 76 || this.mCarType == 77) {
            this.mCarAirState.byMaxFunStrengthStall = 8;
        } else {
            this.mCarAirState.byMaxFunStrengthStall = 4;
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
        if ((bydata[4] & 1) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
        } else {
            this.mCarAirState.bSmallAutoOn = false;
        }
        if ((bydata[4] & 2) > 0) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = false;
        }
        if (this.mAirSupplierID == 5) {
            if ((bydata[4] & 4) > 0) {
                this.mCarAirState.bDualOn = true;
            } else {
                this.mCarAirState.bDualOn = false;
            }
        } else if ((bydata[4] & 4) > 0) {
            this.mCarAirState.bDualOn = false;
        } else {
            this.mCarAirState.bDualOn = true;
        }
        if (this.mCarAirState.byFunStrength == 0) {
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
        if (this.mAirSupplierID == 5) {
            if ((bydata[4] & 8) > 0) {
                this.mCarAirState.bOutCircleOn = true;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        } else {
            int i6 = bydata[5] & 3;
            if (i6 == 1) {
                this.mCarAirState.bOutCircleOn = true;
            } else if (i6 != 2 && i6 == 3) {
                this.mCarAirState.bOutCircleOn = false;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        }
        if (this.mCarAirState.bAirOn) {
            return;
        }
        this.mCarAirState.bMaxFrontOn = false;
        this.mCarAirState.bHuaFenOn = false;
        this.mCarAirState.bAcMax = false;
        this.mCarAirState.bDualOn = false;
        this.mCarAirState.bAcOn = false;
        this.mCarAirState.bSmallAutoOn = false;
        this.mCarAirState.bFunDirectHead = false;
        this.mCarAirState.bFunDirectLevel = false;
        this.mCarAirState.bFunDirectFoot = false;
        this.mCarAirState.m_byRighTemp = "";
        this.mCarAirState.m_byLeftTemp = "";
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
            case 21:
                sendVWAirKey(17);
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
        sendSonataAirKey(key);
    }

    void sendSonataAirKey(int key) {
        Log.i(TAG, "sendSonataAirKey: " + key);
        byte[] bArr = new byte[7];
        bArr[0] = 51;
        bArr[1] = 5;
        bArr[2] = (byte) (key & 255);
        bArr[3] = (byte) (mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 1;
        if (this.mCarType == 60) {
            bArr[5] = 40;
        } else if (this.mCarType == 76) {
            bArr[5] = 41;
        } else if (this.mCarType == 77) {
            bArr[5] = 48;
        }
        bArr[6] = -86;
        mVWAirkeyState = !mVWAirkeyState;
        SendAirCmdToCanbus(bArr);
        if (this.mAirSupplierID != 5) {
            SystemClock.sleep(50L);
            SendAirCmdToCanbus(bArr);
            SystemClock.sleep(50L);
            SendAirCmdToCanbus(bArr);
        }
    }
}
