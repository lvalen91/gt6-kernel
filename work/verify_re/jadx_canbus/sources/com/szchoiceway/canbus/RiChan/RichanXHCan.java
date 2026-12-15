package com.szchoiceway.canbus.RiChan;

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
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class RichanXHCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_CAR_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_CONTROL_INFO_CMD = 99;
    public static final byte CAN_CAR_POWER_AMPLIFIER_INFO_CMD = 98;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_RADAR_STATE_CMD = 37;
    public static final byte CAN_SPPEED_INFO_CMD = 65;
    public static final byte CAN_TIME_SET_STATE_CMD = -48;
    public static final byte CAN_VERSION_INFO_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 41;
    private static final String TAG = "RichanXHCan";
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private int iOusideTempOld;
    public int[] iRadarArray3;
    private int iTotalTrackBk;
    private Handler mHandler;
    private int mRadioBndNum;
    private int mRadioMaxFreq;
    private int mRadioMinFreq;
    private int mRadioStepFreq;
    private int miValidMode;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static byte[] mAirDataold = new byte[14];

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_tule_xinhang;
    }

    public RichanXHCan(Context context) {
        super(context);
        this.iOusideTempOld = -1;
        this.iRadarArray3 = new int[9];
        this.miValidMode = 0;
        this.iTotalTrackBk = 0;
        this.mRadioBndNum = 0;
        this.mRadioMaxFreq = 0;
        this.mRadioMinFreq = 0;
        this.mRadioStepFreq = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.RichanXHCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    RichanXHCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    RichanXHCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != RichanXHCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                if (RichanXHCan.this.bFirstPowerOn) {
                    RichanXHCan.this.bFirstPowerOn = false;
                    RichanXHCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    RichanXHCan.this.sendQToCan((byte) 33, (byte) 0);
                    RichanXHCan.this.sendQToCan((byte) 36, (byte) 0);
                }
                if (RichanXHCan.this.mCarType == 179) {
                    byte[] bArr = {-111, 1, 25};
                    if (RichanXHCan.this.mCarYear == 1) {
                        bArr[2] = 23;
                    }
                    RichanXHCan.this.SendCmdLstToCanbus(bArr);
                } else {
                    byte[] bArr2 = {-111, 1, 24};
                    if (RichanXHCan.this.mCarYear == 1) {
                        bArr2[2] = 22;
                    }
                    RichanXHCan.this.SendCmdLstToCanbus(bArr2);
                }
                RichanXHCan.this.mHandler.removeMessages(RichanXHCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                RichanXHCan.this.mHandler.sendEmptyMessageDelayed(RichanXHCan.WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
            }
        };
        int[] iArr = this.iRadarArray3;
        iArr[0] = 160;
        iArr[1] = 1;
        iArr[2] = 30;
        iArr[3] = 40;
        iArr[4] = 50;
        iArr[5] = 60;
        iArr[6] = 80;
        iArr[7] = 110;
        iArr[8] = 160;
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2500L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        Log.i(TAG, "***RichanXHCan****");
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
    public void initView() {
        super.initView();
        Log.i(TAG, "initView mShowRearAir: " + this.mShowRearAir);
        displayView(120, this.mShowRearAir);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.RichanXHCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    RichanXHCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.RichanXHCan.1.1
                        private int AMPIntValueRange(byte bydata, int value) {
                            return (bydata & 128) > 0 ? -(((255 - bydata) + 1) & 255) : bydata & 255;
                        }

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                RichanXHCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(RichanXHCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 65) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 98) {
                                OnHandleCanPowerAMPlifierInfoCmd(bydata);
                                return;
                            }
                            if (b != 99) {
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
                            OnHandleCanControlInfoCmd(bydata);
                        }

                        private void OnHandleCanPowerAMPlifierInfoCmd(byte[] bydata) {
                            if (bydata.length < 13) {
                                return;
                            }
                            RichanXHCan.m_stBasicInfo.bTREBLE = AMPIntValueRange(bydata[3], RichanXHCan.m_stBasicInfo.bTREBLE);
                            RichanXHCan.m_stBasicInfo.bBASS = AMPIntValueRange(bydata[4], RichanXHCan.m_stBasicInfo.bBASS);
                            RichanXHCan.m_stBasicInfo.bBAL = AMPIntValueRange(bydata[5], RichanXHCan.m_stBasicInfo.bBAL);
                            RichanXHCan.m_stBasicInfo.bFAD = AMPIntValueRange(bydata[6], RichanXHCan.m_stBasicInfo.bFAD);
                            RichanXHCan.m_stBasicInfo.bVOLUME = bydata[7] & 255;
                            RichanXHCan.m_stBasicInfo.bSpeedCompensatedVolume = bydata[8] & 255;
                            RichanXHCan.m_stBasicInfo.bSurroundVolume = AMPIntValueRange(bydata[9], RichanXHCan.m_stBasicInfo.bSurroundVolume);
                            if ((bydata[10] & 255) == 1) {
                                RichanXHCan.m_stBasicInfo.bBOSECenterpoint = true;
                            } else {
                                RichanXHCan.m_stBasicInfo.bBOSECenterpoint = false;
                            }
                            if ((bydata[11] & 255) == 1) {
                                RichanXHCan.m_stBasicInfo.bDriverSeatSoundField = true;
                            } else {
                                RichanXHCan.m_stBasicInfo.bDriverSeatSoundField = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanControlInfoCmd(byte[] bydata) {
                            Log.i(RichanXHCan.TAG, "OnHandleCanControlInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 21) {
                                return;
                            }
                            RichanXHCan.m_stBasicInfo.iTotalDistance = ((bydata[3] << 16) & 16711680) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            RichanXHCan.m_stBasicInfo.iMileagemay = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            RichanXHCan.m_stBasicInfo.iAveragefuelconsumption = bydata[8] & 255;
                            RichanXHCan.m_stBasicInfo.sInstantaneousFuel = String.format(Locale.US, "%.1f", Float.valueOf((bydata[9] & 255) * 1.0f));
                            RichanXHCan.m_stBasicInfo.iOilLife = bydata[20] & 255;
                            RichanXHCan.m_stBasicInfo.iTirePressure[0] = ((bydata[11] & 255) << 8) | (bydata[10] & 255);
                            RichanXHCan.m_stBasicInfo.iTirePressure[1] = ((bydata[13] & 255) << 8) | (bydata[12] & 255);
                            RichanXHCan.m_stBasicInfo.iTirePressure[2] = ((bydata[15] & 255) << 8) | (bydata[14] & 255);
                            RichanXHCan.m_stBasicInfo.iTirePressure[3] = (bydata[16] & 255) | ((bydata[17] & 255) << 8);
                            RichanXHCan.m_stBasicInfo.byTireStatus[0] = (bydata[18] & 240) >> 4;
                            RichanXHCan.m_stBasicInfo.byTireStatus[1] = bydata[18] & 15;
                            RichanXHCan.m_stBasicInfo.byTireStatus[2] = (bydata[19] & 240) >> 4;
                            RichanXHCan.m_stBasicInfo.byTireStatus[3] = bydata[19] & 15;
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

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(RichanXHCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            try {
                                                if (BaseCanNew.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCanNew.g_byKeyVal = 23;
                                                } else {
                                                    BaseCanNew.g_byKeyVal = 116;
                                                }
                                            } catch (RemoteException e3) {
                                                e3.printStackTrace();
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            try {
                                                if (BaseCanNew.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCanNew.g_byKeyVal = 23;
                                                } else {
                                                    BaseCanNew.g_byKeyVal = 3;
                                                }
                                            } catch (RemoteException e4) {
                                                e4.printStackTrace();
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            try {
                                                if (BaseCanNew.mApp.getEvtService().GetBTStatus() > 3) {
                                                    BaseCanNew.g_byKeyVal = 22;
                                                } else {
                                                    BaseCanNew.g_byKeyVal = 3;
                                                }
                                            } catch (RemoteException e5) {
                                                e5.printStackTrace();
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 11) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 12) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 14) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 15) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 16) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 17) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 18) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 19) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 48) {
                                            BaseCanNew.g_byKeyVal = 242;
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
                                } else if (BaseCanNew.iCanCar_button == 6) {
                                    BaseCanNew.g_byKeyVal = 59;
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(RichanXHCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                RichanXHCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(RichanXHCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                RichanXHCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                RichanXHCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                RichanXHCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                RichanXHCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                RichanXHCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                RichanXHCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                RichanXHCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                RichanXHCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                RichanXHCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                RichanXHCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                RichanXHCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                RichanXHCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (RichanXHCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (RichanXHCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (RichanXHCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (RichanXHCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (RichanXHCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (RichanXHCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2) & 255);
                            }
                            Log.i(RichanXHCan.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                RichanXHCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if (bydata.length > 10) {
                                RichanXHCan.m_stBasicInfo.bSelectiveDoorUnlock = (bydata[9] & 128) > 0;
                                RichanXHCan.m_stBasicInfo.bSpeedSensingWiperInterval = (bydata[9] & 64) > 0;
                                RichanXHCan.m_stBasicInfo.bAutoInteriorIllumination = (bydata[9] & 32) > 0;
                                RichanXHCan.m_stBasicInfo.iLightSensitivity = 7 & (bydata[9] >> 2);
                                RichanXHCan.m_stBasicInfo.bRightheadrestdisplay = (2 & bydata[9]) > 0;
                                RichanXHCan.m_stBasicInfo.bLeftheadrestshow = (bydata[9] & 1) > 0;
                                RichanXHCan.m_stBasicInfo.bPowerSeatRearSlidingWhenGettingOff = (bydata[10] & 128) > 0;
                                RichanXHCan.m_stBasicInfo.bSteeringWheelLiftWhenGettingOff = (bydata[10] & 64) > 0;
                                RichanXHCan.m_stBasicInfo.bIntelligentKeyLockUnlock = (bydata[10] & 32) > 0;
                                RichanXHCan.m_stBasicInfo.iLightOffdelay = bydata[10] & 15;
                                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(RichanXHCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCanNew.BIT_ON((SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData) / 14, 7);
                            } else {
                                iBIT_ON = i / 14;
                            }
                            if (BaseCanNew.mApp != null) {
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(RichanXHCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = 3;
                            while (true) {
                                char c = '\b';
                                if (i >= 7) {
                                    break;
                                }
                                if (bydata[i] > 1 && bydata[i] < 7) {
                                    c = 2;
                                } else if (bydata[i] >= 7 && bydata[i] < 12) {
                                    c = 3;
                                } else if (bydata[i] >= 12 && bydata[i] < 17) {
                                    c = 4;
                                } else if (bydata[i] >= 17 && bydata[i] < 22) {
                                    c = 5;
                                } else if (bydata[i] >= 22 && bydata[i] < 27) {
                                    c = 6;
                                } else if (bydata[i] >= 27 && bydata[i] < 31) {
                                    c = 7;
                                } else if (bydata[i] != 31) {
                                    c = bydata[i] == 1 ? (char) 1 : (char) 0;
                                }
                                BaseCanNew.m_stBackRadarInfo[i - 3] = (byte) RichanXHCan.this.iRadarArray3[c];
                                i++;
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3], BaseCanNew.m_stLeftRadarInfo[0], BaseCanNew.m_stLeftRadarInfo[1], BaseCanNew.m_stLeftRadarInfo[2], BaseCanNew.m_stLeftRadarInfo[3], BaseCanNew.m_stRightRadarInfo[0], BaseCanNew.m_stRightRadarInfo[1], BaseCanNew.m_stRightRadarInfo[2], BaseCanNew.m_stRightRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(RichanXHCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(RichanXHCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = 3;
                            while (true) {
                                char c = '\b';
                                if (i >= 7) {
                                    break;
                                }
                                if (bydata[i] > 1 && bydata[i] < 7) {
                                    c = 2;
                                } else if (bydata[i] >= 7 && bydata[i] < 12) {
                                    c = 3;
                                } else if (bydata[i] >= 12 && bydata[i] < 17) {
                                    c = 4;
                                } else if (bydata[i] >= 17 && bydata[i] < 22) {
                                    c = 5;
                                } else if (bydata[i] >= 22 && bydata[i] < 27) {
                                    c = 6;
                                } else if (bydata[i] >= 27 && bydata[i] < 31) {
                                    c = 7;
                                } else if (bydata[i] != 31) {
                                    c = bydata[i] == 1 ? (char) 1 : (char) 0;
                                }
                                BaseCanNew.m_stHeadRadarInfo[i - 3] = (byte) RichanXHCan.this.iRadarArray3[c];
                                i++;
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3], BaseCanNew.m_stLeftRadarInfo[0], BaseCanNew.m_stLeftRadarInfo[1], BaseCanNew.m_stLeftRadarInfo[2], BaseCanNew.m_stLeftRadarInfo[3], BaseCanNew.m_stRightRadarInfo[0], BaseCanNew.m_stRightRadarInfo[1], BaseCanNew.m_stRightRadarInfo[2], BaseCanNew.m_stRightRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(RichanXHCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(RichanXHCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 12) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                RichanXHCan.this.mCarAirState.bAirOn = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                RichanXHCan.this.mCarAirState.bAcOn = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                RichanXHCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                RichanXHCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                RichanXHCan.this.mCarAirState.bDualOn = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                RichanXHCan.this.mCarAirState.bRearOn = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                RichanXHCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                RichanXHCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                RichanXHCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if (RichanXHCan.this.mCarAirState.bAirOn && !RichanXHCan.this.mCarAirState.bFunDirectHead && !RichanXHCan.this.mCarAirState.bFunDirectLevel && !RichanXHCan.this.mCarAirState.bFunDirectFoot) {
                                RichanXHCan.this.mCarAirState.bFanDirection = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bFanDirection = false;
                            }
                            RichanXHCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if ((bydata[7] & 128) > 0) {
                                RichanXHCan.this.mCarAirState.bRearAirOn = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bRearAirOn = false;
                            }
                            RichanXHCan.this.mCarAirState.m_byTempUnit = (bydata[7] >> 6) & 1;
                            if ((bydata[7] & 32) > 0) {
                                RichanXHCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 16) > 0) {
                                RichanXHCan.this.mCarAirState.bRearLock = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[7] & 8) > 0) {
                                RichanXHCan.this.mCarAirState.bWheelHeat = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bWheelHeat = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                RichanXHCan.this.mCarAirState.bAcMax = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[7] & 2) > 0) {
                                RichanXHCan.this.mCarAirState.bRearFunDirectLevel = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bRearFunDirectLevel = false;
                            }
                            if ((bydata[7] & 1) > 0) {
                                RichanXHCan.this.mCarAirState.bRearFunDirectFoot = false;
                            } else {
                                RichanXHCan.this.mCarAirState.bRearFunDirectFoot = true;
                            }
                            int i = bydata[11] & 15;
                            if (i > 3 && i < 7) {
                                RichanXHCan.this.mCarAirState.bLeftSeatHotLevel = i - 3;
                                RichanXHCan.this.mCarAirState.byLeftColdLevel = 0;
                            } else if (i > 0 && i < 4) {
                                RichanXHCan.this.mCarAirState.byLeftColdLevel = i;
                                RichanXHCan.this.mCarAirState.bLeftSeatHotLevel = 0;
                            } else {
                                RichanXHCan.this.mCarAirState.bLeftSeatHotLevel = 0;
                                RichanXHCan.this.mCarAirState.byLeftColdLevel = 0;
                            }
                            int i2 = (bydata[11] >> 4) & 15;
                            if (i2 > 3 && i2 < 7) {
                                RichanXHCan.this.mCarAirState.bRightSeatHotLevel = i2 - 3;
                                RichanXHCan.this.mCarAirState.byRightColdLevel = 0;
                            } else if (i2 > 0 && i2 < 4) {
                                RichanXHCan.this.mCarAirState.byRightColdLevel = i2;
                                RichanXHCan.this.mCarAirState.bRightSeatHotLevel = 0;
                            } else {
                                RichanXHCan.this.mCarAirState.bRightSeatHotLevel = 0;
                                RichanXHCan.this.mCarAirState.byRightColdLevel = 0;
                            }
                            RichanXHCan.this.mCarAirState.iAutoMode = 3 & (bydata[12] >> 6);
                            if ((bydata[12] & 32) > 0) {
                                RichanXHCan.this.mCarAirState.bRUpWnd = true;
                            } else {
                                RichanXHCan.this.mCarAirState.bRUpWnd = false;
                            }
                            int i3 = bydata[8] & 255;
                            if (RichanXHCan.this.iOusideTempOld != i3) {
                                RichanXHCan.this.iOusideTempOld = i3;
                                if ((i3 & 128) > 0) {
                                    i3 -= 255;
                                }
                                String strLoadTempText = (i3 < -40 || i3 > 86) ? "--" : EventUtils.LoadTempText(RichanXHCan.this.mContext, i3 + "℃", RichanXHCan.this.mbTmpUnitC);
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                RichanXHCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            RichanXHCan.this.mCarAirState.byRearFunStrength = bydata[9] & 7;
                            switchAirTemp(bydata[5] & 255, bydata[6] & 255, bydata[10] & 15, 0);
                            boolean z = false;
                            for (int i4 = 0; i4 < 13; i4++) {
                                if (i4 != 8) {
                                    if (RichanXHCan.mAirDataold[i4] != bydata[i4]) {
                                        z = true;
                                    }
                                    RichanXHCan.mAirDataold[i4] = bydata[i4];
                                }
                            }
                            if (z) {
                                RichanXHCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String string;
                            String string2;
                            Log.i(RichanXHCan.TAG, "switchAirTemp:leftTemp " + leftTemp + " rightTemp  " + rightTemp + " rearLeftTemp  " + rearLeftTemp);
                            String str = "";
                            if (leftTemp == 0) {
                                string = RichanXHCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 127) {
                                string = RichanXHCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (leftTemp <= 30 || leftTemp > 64) ? "" : (leftTemp * 0.5f) + "°C";
                            }
                            String strLoadTempText = EventUtils.LoadTempText(RichanXHCan.this.mContext, string, RichanXHCan.this.mbTmpUnitC);
                            if (!RichanXHCan.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            RichanXHCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            Log.i(RichanXHCan.TAG, "switchAirTemp: " + RichanXHCan.this.mCarAirState.m_byLeftTemp + "mCarAirState.bAirOn  " + RichanXHCan.this.mCarAirState.bAirOn);
                            if (rightTemp == 0) {
                                string2 = RichanXHCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 127) {
                                string2 = RichanXHCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = (rightTemp <= 30 || rightTemp > 64) ? "" : (((double) rightTemp) * 0.5d) + "°C";
                            }
                            String strLoadTempText2 = EventUtils.LoadTempText(RichanXHCan.this.mContext, string2, RichanXHCan.this.mbTmpUnitC);
                            if (!RichanXHCan.this.mCarAirState.bAirOn) {
                                strLoadTempText2 = "";
                            }
                            RichanXHCan.this.mCarAirState.m_byRighTemp = strLoadTempText2;
                            if (rearLeftTemp != 9 && rearLeftTemp >= 0 && rearLeftTemp < 9) {
                                str = "Level" + (rearLeftTemp + 1);
                            }
                            RichanXHCan.this.mCarAirState.m_byRearLeftTemp = str;
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            Log.i(RichanXHCan.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            if (b == 1) {
                                if ((bydata[8] & 32) > 0) {
                                    Log.i(RichanXHCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                    RichanXHCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                    return;
                                }
                                Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                RichanXHCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                return;
                            }
                            if (b == 2) {
                                Log.i(RichanXHCan.TAG, "OnHandleCanCrownCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                                RichanXHCan.this.iCarSpeed = (((bydata[15] & 255) * 256) + (bydata[16] & 255)) / 100;
                                byte[] bArr = {(byte) RichanXHCan.this.iCarSpeed, RichanXHCan.this.byEngineSpeedH, RichanXHCan.this.byEngineSpeedL};
                                Intent intent3 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent3.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                                RichanXHCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                return;
                            }
                            if (b != 3) {
                                return;
                            }
                            RichanXHCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            RichanXHCan.this.byEngineSpeedL = (byte) (bydata[5] & 255);
                            byte[] bArr2 = {(byte) RichanXHCan.this.iCarSpeed, RichanXHCan.this.byEngineSpeedH, RichanXHCan.this.byEngineSpeedL};
                            Intent intent4 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent4.putExtra("EventUtils.CAR_CAN_DATA", bArr2);
                            RichanXHCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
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
    public void btnClickEvent(int key) {
        if (key == 12) {
            sendVWAirKey(3);
            return;
        }
        if (key == 37) {
            sendVWAirKey(11);
            return;
        }
        if (key == 53) {
            sendVWAirKey(39);
            return;
        }
        if (key != 49 && key != 50) {
            switch (key) {
                case 0:
                    sendVWAirKey(1);
                    break;
                case 1:
                    sendVWAirKey(30);
                    break;
                case 2:
                    sendVWAirKey(31);
                    break;
                case 3:
                    sendVWAirKey(26);
                    break;
                case 4:
                    sendVWAirKey(27);
                    break;
                case 5:
                    sendVWAirKey(28);
                    break;
                case 6:
                    sendVWAirKey(29);
                    break;
                case 7:
                    sendVWAirKey(23);
                    break;
                case 8:
                    sendVWAirKey(2);
                    break;
                case 9:
                    sendVWAirKey(4);
                    break;
                case 10:
                    sendVWAirKey(24);
                    break;
                default:
                    switch (key) {
                        case 15:
                            sendVWAirKey(5);
                            break;
                        case 16:
                            sendVWAirKey(6);
                            break;
                        case 17:
                            sendVWAirKey(8);
                            break;
                        case 18:
                            sendVWAirKey(7);
                            break;
                        case 19:
                            sendVWAirKey(10);
                            break;
                        case 20:
                            sendVWAirKey(9);
                            break;
                        case 21:
                            sendVWAirKey(33);
                            break;
                        case 22:
                            sendVWAirKey(32);
                            break;
                        case 23:
                            sendVWAirKey(33);
                            break;
                        case 24:
                            sendVWAirKey(36);
                            break;
                    }
                    break;
            }
            return;
        }
        sendVWAirKey(18);
    }

    void sendVWAirKey(int key) {
        SendCmdLstToCanbus(new byte[]{-58, 3, -84, (byte) key, 0});
        SystemClock.sleep(30L);
        SendCmdLstToCanbus(new byte[]{-58, 3, -84, 0, 0});
    }
}
