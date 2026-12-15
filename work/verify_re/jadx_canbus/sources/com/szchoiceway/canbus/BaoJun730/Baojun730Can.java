package com.szchoiceway.canbus.BaoJun730;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.GMOld.stBasicInfo;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Baojun730Can extends BaseCanNew {
    public static final byte CAN_BACK_RADAR_INFO_CMD = 38;
    public static final byte CAN_BACK_RADAR_INFO_CMD_AX7 = 36;
    public static final byte CAN_BASIC_INFO_CMD = 40;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 106;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 39;
    public static final byte CAN_KEY_CMD = 33;
    public static final byte CAN_KEY_CMD_AX7 = 32;
    public static final byte CAN_OUTSIDE_TEMP_CMD = 54;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 103;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 104;
    public static final byte CAN_VERSION_CMD = 127;
    public static final byte CAN_WHEEL_TRACK_CMD = 48;
    private static final String TAG = "Baojun730Can";
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public int[] iRadarArray;
    public int[] iRadarArrayMid;
    private Handler mHandler;

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_camry_low;
    }

    public Baojun730Can(Context context) {
        super(context);
        this.iRadarArray = new int[6];
        this.iRadarArrayMid = new int[6];
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.BaoJun730.Baojun730Can.2
            /* JADX WARN: Code duplicated, block: B:39:0x0106  */
            /* JADX WARN: Code duplicated, block: B:42:0x0114  */
            /* JADX WARN: Code duplicated, block: B:43:0x011c  */
            /* JADX WARN: Code duplicated, block: B:45:0x0126  */
            /* JADX WARN: Code duplicated, block: B:47:0x012e  */
            /* JADX WARN: Code duplicated, block: B:48:0x0136  */
            /* JADX WARN: Code duplicated, block: B:50:0x0139  */
            /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                boolean z;
                int i = msg.what;
                if (i == Baojun730Can.WHAT_HIDE_AIR_WND) {
                    Log.i(Baojun730Can.TAG, "Hide Air Wnd");
                    return;
                }
                if (i == Baojun730Can.WHAT_CAN_RADAR_EVT) {
                    boolean z2 = true;
                    if (BaseCanNew.m_stBackRadarInfoOld == null) {
                        BaseCanNew.m_stBackRadarInfoOld = new byte[BaseCanNew.m_stBackRadarInfo.length];
                    } else {
                        if (Arrays.equals(BaseCanNew.m_stBackRadarInfo, BaseCanNew.m_stBackRadarInfoOld)) {
                            z = false;
                        } else if (BaseCanNew.m_stBackRadarInfo.length != BaseCanNew.m_stBackRadarInfoOld.length) {
                            BaseCanNew.m_stBackRadarInfoOld = new byte[BaseCanNew.m_stBackRadarInfo.length];
                        }
                        if (z) {
                            ArrayCopyUtil.arraycopy(BaseCanNew.m_stBackRadarInfo, 0, BaseCanNew.m_stBackRadarInfoOld, 0, BaseCanNew.m_stBackRadarInfo.length);
                        }
                        if (BaseCanNew.m_stHeadRadarInfoOld == null) {
                            BaseCanNew.m_stHeadRadarInfoOld = new byte[BaseCanNew.m_stHeadRadarInfo.length];
                        } else if (!Arrays.equals(BaseCanNew.m_stHeadRadarInfo, BaseCanNew.m_stHeadRadarInfoOld)) {
                            z2 = z;
                        } else if (BaseCanNew.m_stHeadRadarInfo.length != BaseCanNew.m_stHeadRadarInfoOld.length) {
                            BaseCanNew.m_stHeadRadarInfoOld = new byte[BaseCanNew.m_stHeadRadarInfo.length];
                        }
                        if (z2) {
                            ArrayCopyUtil.arraycopy(BaseCanNew.m_stHeadRadarInfo, 0, BaseCanNew.m_stHeadRadarInfoOld, 0, BaseCanNew.m_stHeadRadarInfo.length);
                            return;
                        }
                        return;
                    }
                    z = true;
                    if (z) {
                        ArrayCopyUtil.arraycopy(BaseCanNew.m_stBackRadarInfo, 0, BaseCanNew.m_stBackRadarInfoOld, 0, BaseCanNew.m_stBackRadarInfo.length);
                    }
                    if (BaseCanNew.m_stHeadRadarInfoOld == null) {
                        BaseCanNew.m_stHeadRadarInfoOld = new byte[BaseCanNew.m_stHeadRadarInfo.length];
                    } else if (!Arrays.equals(BaseCanNew.m_stHeadRadarInfo, BaseCanNew.m_stHeadRadarInfoOld)) {
                        z2 = z;
                    } else if (BaseCanNew.m_stHeadRadarInfo.length != BaseCanNew.m_stHeadRadarInfoOld.length) {
                        BaseCanNew.m_stHeadRadarInfoOld = new byte[BaseCanNew.m_stHeadRadarInfo.length];
                    }
                    if (z2) {
                        ArrayCopyUtil.arraycopy(BaseCanNew.m_stHeadRadarInfo, 0, BaseCanNew.m_stHeadRadarInfoOld, 0, BaseCanNew.m_stHeadRadarInfo.length);
                        return;
                    }
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    Baojun730Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    Baojun730Can.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != Baojun730Can.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                if (Baojun730Can.this.mCarType != 336) {
                    Baojun730Can.this.sendQToCan((byte) 11, (byte) 0);
                    Baojun730Can.this.sendQToCan((byte) 38, (byte) 0);
                    Baojun730Can.this.sendQToCan((byte) 49, (byte) 0);
                    Baojun730Can.this.sendQToCan((byte) 50, (byte) 0);
                } else {
                    try {
                        if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                            Baojun730Can.this.sendQToCan((byte) 48, (byte) 0);
                        }
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                Baojun730Can.this.mHandler.removeMessages(Baojun730Can.WHAT_SEND_CAN_SYS_TIME_EVT);
                Baojun730Can.this.mHandler.sendEmptyMessageDelayed(Baojun730Can.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                if (Baojun730Can.this.bFirstPowerOn) {
                    Baojun730Can.this.bFirstPowerOn = false;
                    Baojun730Can.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                    Baojun730Can.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                    Baojun730Can.this.sendQToCan((byte) 33, (byte) 0);
                    Baojun730Can.this.sendQToCan((byte) 36, (byte) 0);
                    Baojun730Can.this.sendQToCan((byte) 48, (byte) 0);
                    Baojun730Can.this.sendQToCan((byte) 54, (byte) 0);
                    Baojun730Can.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                }
            }
        };
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        int[] iArr = this.iRadarArray;
        iArr[0] = 0;
        iArr[1] = 40;
        iArr[2] = 80;
        iArr[3] = 120;
        iArr[4] = 160;
        iArr[5] = 160;
        int[] iArr2 = this.iRadarArrayMid;
        iArr2[0] = 0;
        iArr2[1] = 30;
        iArr2[2] = 60;
        iArr2[3] = 90;
        iArr2[4] = 120;
        iArr2[5] = 160;
        Log.i(TAG, "***Baojun730Can****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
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
            this.bAccAnimStatus = true;
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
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

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BaoJun730.Baojun730Can.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    Baojun730Can.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.BaoJun730.Baojun730Can.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                Baojun730Can.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            Baojun730Can.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(Baojun730Can.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 32) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 33) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 36) {
                                OnHandleCanBackRadarInfoCmd_AX7(bydata);
                                return;
                            }
                            if (b == 48) {
                                if (Baojun730Can.this.mCarType == 336) {
                                    OnHandleCanWheelTrackCmd_AX7(bydata);
                                    return;
                                } else {
                                    OnHandleCanWheelTrackCmd(bydata);
                                    return;
                                }
                            }
                            if (b == 54) {
                                OnHandleCanOutSideTempCmd(bydata);
                                return;
                            }
                            if (b == 106) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 127) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 103) {
                                OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b != 104) {
                                switch (b) {
                                    case 38:
                                        OnHandleCanBackRadarInfoCmd(bydata);
                                        break;
                                    case 39:
                                        OnHandleCanFrontRadarInfoCmd(bydata);
                                        break;
                                    case 40:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanCarEngineSpeedCmd(bydata);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            int i;
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(Baojun730Can.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            try {
                                                if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                                                    if (BaseCanNew.mApp.getEvtService().GetBTStatus() == 6) {
                                                        BaseCanNew.g_byKeyVal = 22;
                                                    } else if (BaseCanNew.mApp.getEvtService().GetBTStatus() == 5) {
                                                        BaseCanNew.g_byKeyVal = 23;
                                                    } else {
                                                        BaseCanNew.g_byKeyVal = 17;
                                                    }
                                                }
                                            } catch (RemoteException e) {
                                                e.printStackTrace();
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else {
                                            if (BaseCanNew.iCanCar_button == 9) {
                                                BaseCanNew.g_byKeyVal = 23;
                                            } else {
                                                if (BaseCanNew.iCanCar_button == 10) {
                                                    try {
                                                        if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                                                            if (BaseCanNew.mApp.getEvtService().GetBTStatus() == 6) {
                                                                BaseCanNew.g_byKeyVal = 22;
                                                            } else if (BaseCanNew.mApp.getEvtService().GetBTStatus() == 5) {
                                                                BaseCanNew.g_byKeyVal = 23;
                                                            } else {
                                                                BaseCanNew.g_byKeyVal = 17;
                                                            }
                                                        }
                                                    } catch (RemoteException e2) {
                                                        e2.printStackTrace();
                                                    }
                                                } else if (BaseCanNew.iCanCar_button == 11) {
                                                    BaseCanNew.g_byKeyVal = 3;
                                                } else if (BaseCanNew.iCanCar_button == 12) {
                                                    BaseCanNew.g_byKeyVal = 2;
                                                } else if (BaseCanNew.iCanCar_button == 32) {
                                                    BaseCanNew.g_byKeyVal = 12;
                                                } else if (BaseCanNew.iCanCar_button == 33) {
                                                    BaseCanNew.g_byKeyVal = 14;
                                                } else if (BaseCanNew.iCanCar_button == 34) {
                                                    BaseCanNew.g_byKeyVal = 13;
                                                } else if (BaseCanNew.iCanCar_button == 35) {
                                                    BaseCanNew.g_byKeyVal = 3;
                                                } else if (BaseCanNew.iCanCar_button == 36) {
                                                    BaseCanNew.g_byKeyVal = 2;
                                                } else if (BaseCanNew.iCanCar_button == 43) {
                                                    BaseCanNew.g_byKeyVal = 18;
                                                } else if (BaseCanNew.iCanCar_button == 44) {
                                                    BaseCanNew.g_byKeyVal = 19;
                                                } else if (BaseCanNew.iCanCar_button == 45) {
                                                    BaseCanNew.g_byKeyVal = 1;
                                                } else if (BaseCanNew.iCanCar_button == 47) {
                                                    BaseCanNew.g_byKeyVal = 51;
                                                } else if (BaseCanNew.iCanCar_button == 48) {
                                                    BaseCanNew.g_byKeyVal = 20;
                                                } else if (BaseCanNew.iCanCar_button == 50) {
                                                    BaseCanNew.g_byKeyVal = 116;
                                                } else if (BaseCanNew.iCanCar_button == 51) {
                                                    BaseCanNew.g_byKeyVal = 242;
                                                } else if (BaseCanNew.iCanCar_button == 52 || BaseCanNew.iCanCar_button == 53) {
                                                    BaseCanNew.g_byKeyVal = 9;
                                                }
                                                i = 0;
                                            }
                                            BaseCanNew.iCanCar_button = i;
                                        }
                                        i = 0;
                                        BaseCanNew.iCanCar_button = i;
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
                                } else if (BaseCanNew.iCanCar_button == 12) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 7;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 11) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 8;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 7) {
                                    Log.i(Baojun730Can.TAG, "receive_can_key_time == " + BaseCanNew.receive_can_key_time);
                                    if (BaseCanNew.receive_can_key_time == 6) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        byte[] bArr = {-116, 1, 1};
                                        Baojun730Can.this.SendCmdLstToCanbus(bArr);
                                        try {
                                            Thread.sleep(20L);
                                        } catch (InterruptedException e3) {
                                            e3.printStackTrace();
                                        }
                                        bArr[2] = 0;
                                        Baojun730Can.this.SendCmdLstToCanbus(bArr);
                                    }
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            if (BaseCanNew.mApp != null) {
                                Baojun730Can.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(Baojun730Can.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 255);
                            if ((bydata[3] & 128) > 0) {
                                Baojun730Can.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                Baojun730Can.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                Baojun730Can.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                Baojun730Can.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                Baojun730Can.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                Baojun730Can.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                Baojun730Can.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                Baojun730Can.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                Baojun730Can.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                Baojun730Can.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                Baojun730Can.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                Baojun730Can.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (Baojun730Can.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (Baojun730Can.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (Baojun730Can.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (Baojun730Can.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (Baojun730Can.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (Baojun730Can.m_stBasicInfo.bFrontCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2) & 255);
                            }
                            Log.i(Baojun730Can.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                Baojun730Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCanNew.BIT_ON((SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData) / EventUtils.CARTYPE_GM_X, 7);
                            } else {
                                iBIT_ON = i / EventUtils.CARTYPE_GM_X;
                            }
                            if (BaseCanNew.mApp != null) {
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd_AX7(byte[] bydata) {
                            Log.i(Baojun730Can.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            int iBIT_ON = 0;
                            if (Baojun730Can.this.mCarType == 336) {
                                BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                                int i = BaseCanNew.m_iWheelTrackData;
                                if (BaseCanNew.m_iWheelTrackData - 5600 > 0) {
                                    iBIT_ON = (65536 - BaseCanNew.m_iWheelTrackData) / EventUtils.CARTYPE_RUIZHI_OLD;
                                    Log.i(Baojun730Can.TAG, "iTrackTmp right : " + iBIT_ON);
                                } else if (BaseCanNew.m_iWheelTrackData != 0) {
                                    iBIT_ON = BaseCanNew.BIT_ON(BaseCanNew.m_iWheelTrackData / EventUtils.CARTYPE_RUIZHI_OLD, 7);
                                    Log.i(Baojun730Can.TAG, "iTrackTmp left : " + iBIT_ON);
                                }
                            }
                            if (BaseCanNew.mApp != null) {
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            ArrayCopyUtil.arraycopy(bydata, 3, BaseCanNew.m_stBackRadarInfo, 0, 4);
                            byte[] bArr = {1, (byte) (BaseCanNew.m_stHeadRadarInfo[0] * 39), (byte) (BaseCanNew.m_stHeadRadarInfo[1] * 39), (byte) (BaseCanNew.m_stHeadRadarInfo[2] * 39), (byte) (BaseCanNew.m_stHeadRadarInfo[3] * 39), (byte) (BaseCanNew.m_stBackRadarInfo[0] * 39), (byte) (BaseCanNew.m_stBackRadarInfo[1] * 39), (byte) (BaseCanNew.m_stBackRadarInfo[2] * 39), (byte) (BaseCanNew.m_stBackRadarInfo[3] * 39)};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(Baojun730Can.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd_AX7(byte[] bydata) {
                            Log.i(Baojun730Can.TAG, "OnHandleCanBackRadarInfoCmd_AX7: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) Baojun730Can.this.iRadarArray[bydata[3]];
                            } else {
                                BaseCanNew.m_stBackRadarInfo[0] = -96;
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 5) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) Baojun730Can.this.iRadarArrayMid[bydata[4]];
                            } else {
                                BaseCanNew.m_stBackRadarInfo[1] = -96;
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 5) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) Baojun730Can.this.iRadarArrayMid[bydata[4]];
                            } else {
                                BaseCanNew.m_stBackRadarInfo[2] = -96;
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) Baojun730Can.this.iRadarArray[bydata[5]];
                            } else {
                                BaseCanNew.m_stBackRadarInfo[3] = -96;
                            }
                            byte[] bArr = {1, -96, -96, -96, -96, BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(Baojun730Can.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            ArrayCopyUtil.arraycopy(bydata, 3, BaseCanNew.m_stHeadRadarInfo, 0, 4);
                            byte[] bArr = {1, (byte) (BaseCanNew.m_stHeadRadarInfo[0] * 39), (byte) (BaseCanNew.m_stHeadRadarInfo[1] * 39), (byte) (BaseCanNew.m_stHeadRadarInfo[2] * 39), (byte) (BaseCanNew.m_stHeadRadarInfo[3] * 39), (byte) (BaseCanNew.m_stBackRadarInfo[0] * 39), (byte) (BaseCanNew.m_stBackRadarInfo[1] * 39), (byte) (BaseCanNew.m_stBackRadarInfo[2] * 39), (byte) (BaseCanNew.m_stBackRadarInfo[3] * 39)};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(Baojun730Can.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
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

                        public void OnHandleCanOutSideTempCmd(byte[] bydata) {
                            byte b = bydata[3];
                            if (BaseCanNew.mApp != null) {
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT", "com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", b);
                            }
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            Log.i(Baojun730Can.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(Baojun730Can.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if ((bydata[3] & 128) > 0) {
                                Log.i(Baojun730Can.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(Baojun730Can.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            Baojun730Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            Log.i(Baojun730Can.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            Baojun730Can.this.iCarSpeed = ((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255);
                            byte[] bArr = {(byte) Baojun730Can.this.iCarSpeed, Baojun730Can.this.byEngineSpeedH, Baojun730Can.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            Baojun730Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            Log.i(Baojun730Can.TAG, "OnHandleCanCarEngineSpeedCmd: " + EventUtils.bytesToHexString(bydata));
                            Baojun730Can.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            Baojun730Can.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) Baojun730Can.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            Baojun730Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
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

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }
}
