package com.szchoiceway.canbus.XianDai;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.View;
import com.google.android.material.timepicker.TimeModel;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class RZCIX45Can extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 3;
    public static final byte CAN_BASIC_INFO_CMD = 5;
    public static final byte CAN_CLIMATE_CMD = 6;
    public static final byte CAN_KEY_CMD = 2;
    public static final byte CAN_OUTSIDE_TEMP_CMD = 1;
    public static final byte CAN_RADAR_INFO_CMD = 4;
    public static final byte CAN_VERSION_CMD = 127;
    private static final String TAG = "RZCIX45Can";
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
    private int miValidMode;
    private View mlytHighLanderRearAir;
    private String outsideTempOld;
    private String strOutSideTempOld;
    private static byte[] mSeatData = new byte[14];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];
    private static byte[] mAirData = new byte[9];
    private static byte[] mAirDataold = new byte[9];
    private static byte[] mAirRearDataold = new byte[9];
    private static boolean mVWAirkeyState = true;

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_ix45_rzc;
    }

    public RZCIX45Can(Context context) {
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
        this.miValidMode = 0;
        this.strOutSideTempOld = "";
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.XianDai.RZCIX45Can.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    RZCIX45Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    RZCIX45Can.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i == RZCIX45Can.WHAT_SEND_CAN_SYS_TIME_EVT && RZCIX45Can.this.bFirstPowerOn) {
                    RZCIX45Can.this.bFirstPowerOn = false;
                    RZCIX45Can.this.SendCmdLstToCanbus(new byte[]{5, 4, 0});
                    RZCIX45Can.this.LoadCanSndSet();
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    byte[] bArr = {5, 5, 1};
                    bArr[2] = (byte) RZCIX45Can.m_stBasicInfo.iVolume;
                    RZCIX45Can.this.SendCmdLstToCanbus(bArr);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                    byte[] bArr2 = {6, 7, 0, 0};
                    bArr2[2] = (byte) RZCIX45Can.m_stBasicInfo.iFader;
                    bArr2[3] = (byte) RZCIX45Can.m_stBasicInfo.iBalance;
                    RZCIX45Can.this.SendCmdLstToCanbus(bArr2);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e3) {
                        e3.printStackTrace();
                    }
                    byte[] bArr3 = {7, 8, 0, 0, 0};
                    bArr3[2] = (byte) RZCIX45Can.m_stBasicInfo.iBass;
                    bArr3[3] = (byte) RZCIX45Can.m_stBasicInfo.iMiddle;
                    bArr3[4] = (byte) RZCIX45Can.m_stBasicInfo.iTreble;
                    RZCIX45Can.this.SendCmdLstToCanbus(bArr3);
                    SystemClock.sleep(100L);
                    RZCIX45Can.this.SendCmdLstToCanbus(new byte[]{6, -18, 32, 0});
                }
            }
        };
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 120;
        iArr[2] = 90;
        iArr[3] = 30;
        iArr[4] = 160;
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_ENGINH_INFO_EVT, 800L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_INFO_EVT, 800L);
        Log.i(TAG, "***onCreate****");
        onLocalChange();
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
        byte[] bArr = {7, 6, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[2] = (byte) calendar.get(12);
        bArr[3] = (byte) calendar.get(11);
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[4] = 1;
        } else {
            bArr[4] = 0;
        }
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem) {
        SendCmdLstToCanbus(new byte[]{-1, 1, byItem});
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.XianDai.RZCIX45Can.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    RZCIX45Can.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.XianDai.RZCIX45Can.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                RZCIX45Can.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(RZCIX45Can.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[2];
                            if (b != 127) {
                                switch (b) {
                                    case 1:
                                        OnHandleCanOutSideTempCmd(bydata);
                                        break;
                                    case 2:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 3:
                                        OnHandleCanAirCmd(bydata);
                                        break;
                                    case 4:
                                        OnHandleCanRadarInfoCmd(bydata);
                                        break;
                                    case 5:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                    case 6:
                                        OnHandleCanClimateCmd(bydata);
                                        break;
                                }
                            }
                            OnHandleCanVersionCmd(bydata);
                        }

                        public void OnHandleCanClimateCmd(byte[] bydata) {
                            if (bydata[3] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                            } else if (bydata[3] == 0) {
                                if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                    RZCIX45Can.this.mHandler.sendEmptyMessage(4099);
                                }
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                            }
                        }

                        public void OnHandleCanRadarInfoCmd(byte[] bydata) {
                            Log.i(RZCIX45Can.TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = (bydata[3] >> 6) & 3;
                            if (i >= 0 && i <= 3) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) RZCIX45Can.this.iRadarArray[i];
                            }
                            int i2 = (bydata[3] >> 4) & 3;
                            if (i2 >= 0 && i2 <= 3) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) RZCIX45Can.this.iRadarArray[i2];
                            }
                            int i3 = (bydata[3] >> 2) & 3;
                            if (i3 >= 0 && i3 <= 3) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) RZCIX45Can.this.iRadarArray[i3];
                            }
                            int i4 = bydata[3] & 3;
                            if (i4 >= 0 && i4 <= 3) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) RZCIX45Can.this.iRadarArray[i4];
                            }
                            int i5 = (bydata[4] >> 6) & 3;
                            if (i5 >= 0 && i5 <= 3) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) RZCIX45Can.this.iRadarArray[i5];
                            }
                            int i6 = (bydata[4] >> 4) & 3;
                            if (i6 >= 0 && i6 <= 3) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) RZCIX45Can.this.iRadarArray[i6];
                            }
                            int i7 = (bydata[4] >> 2) & 3;
                            if (i7 >= 0 && i7 <= 3) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) RZCIX45Can.this.iRadarArray[i7];
                            }
                            int i8 = bydata[4] & 3;
                            if (i8 >= 0 && i8 <= 3) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) RZCIX45Can.this.iRadarArray[i8];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(RZCIX45Can.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanOutSideTempCmd(byte[] bydata) {
                            int i;
                            String strLoadTempText;
                            int i2;
                            Log.i(RZCIX45Can.TAG, "OnHandleCanOutSideTempCmd: " + EventUtils.bytesToHexString(bydata));
                            String strLoadTempText2 = " ";
                            int i3 = 0;
                            if (bydata[1] == 6) {
                                if ((bydata[4] & 255) == 255) {
                                    if ((bydata[3] & 128) > 0) {
                                        i2 = -(bydata[3] & 127);
                                    } else {
                                        i2 = bydata[3] & 255;
                                    }
                                    strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), String.format(Locale.US, TimeModel.NUMBER_FORMAT, Integer.valueOf(i2)) + "℃", RZCIX45Can.this.mbTmpUnitC);
                                    i3 = i2;
                                } else if ((bydata[3] & 255) == 255) {
                                    int i4 = bydata[4] & 255;
                                    strLoadTempText = String.format(Locale.US, TimeModel.NUMBER_FORMAT, Integer.valueOf(i4)) + "°F";
                                    i3 = i4;
                                } else {
                                    strLoadTempText = "";
                                }
                                if ((bydata[3] & 255) != 255 || (bydata[4] & 255) != 255) {
                                    strLoadTempText2 = strLoadTempText;
                                }
                            } else {
                                if ((bydata[3] & 128) > 0) {
                                    i = -(bydata[3] & 127);
                                } else {
                                    i = bydata[3] & 255;
                                }
                                strLoadTempText2 = (bydata[3] & 255) != 255 ? EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), String.format(Locale.US, TimeModel.NUMBER_FORMAT, Integer.valueOf(i)) + "℃", RZCIX45Can.this.mbTmpUnitC) : " ";
                                i3 = i;
                            }
                            if (strLoadTempText2.equals(RZCIX45Can.this.strOutSideTempOld)) {
                                return;
                            }
                            RZCIX45Can.this.strOutSideTempOld = strLoadTempText2;
                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText2);
                            intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i3);
                            RZCIX45Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(RZCIX45Can.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(RZCIX45Can.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCanNew.receive_can_key_time = 0;
                                if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCanNew.iCanCar_button <= 255) {
                                        if (BaseCanNew.iCanCar_button == 16) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 17) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 18) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 19) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 20) {
                                            BaseCanNew.g_byKeyVal = 18;
                                        } else if (BaseCanNew.iCanCar_button == 21) {
                                            BaseCanNew.g_byKeyVal = 19;
                                        } else if (BaseCanNew.iCanCar_button == 22) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 23) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 48) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 132) {
                                            BaseCanNew.g_byKeyVal = 18;
                                        } else if (BaseCanNew.iCanCar_button == 133) {
                                            BaseCanNew.g_byKeyVal = 19;
                                        } else if (BaseCanNew.iCanCar_button == 24) {
                                            BaseCanNew.g_byKeyVal = 1;
                                        } else if (BaseCanNew.iCanCar_button == 27) {
                                            BaseCanNew.g_byKeyVal = 14;
                                        } else if (BaseCanNew.iCanCar_button == 28) {
                                            BaseCanNew.g_byKeyVal = 242;
                                        } else if (BaseCanNew.iCanCar_button == 29) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 30) {
                                            BaseCanNew.g_byKeyVal = EventUtils.CARTYPE_TOYOTA_ALPHA_HI;
                                        } else if (BaseCanNew.iCanCar_button == 31 || BaseCanNew.iCanCar_button == 47) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 32 || BaseCanNew.iCanCar_button == 52) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 33 || BaseCanNew.iCanCar_button == 49) {
                                            BaseCanNew.g_byKeyVal = 55;
                                        } else if (BaseCanNew.iCanCar_button == 34) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 35) {
                                            BaseCanNew.g_byKeyVal = 85;
                                        } else if (BaseCanNew.iCanCar_button == 36 || BaseCanNew.iCanCar_button == 50) {
                                            BaseCanNew.g_byKeyVal = 20;
                                        } else if (BaseCanNew.iCanCar_button == 37) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 40 || BaseCanNew.iCanCar_button == 41 || BaseCanNew.iCanCar_button == 45) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 42) {
                                            BaseCanNew.g_byKeyVal = EventUtils.CARTYPE_FORD_RANGER_LO;
                                        } else if (BaseCanNew.iCanCar_button == 43) {
                                            BaseCanNew.g_byKeyVal = EventUtils.CARTYPE_FORD_RANGER_HI;
                                        } else if (BaseCanNew.iCanCar_button == 44) {
                                            BaseCanNew.g_byKeyVal = 20;
                                        } else if (BaseCanNew.iCanCar_button == 46) {
                                            BaseCanNew.g_byKeyVal = 85;
                                        } else if (BaseCanNew.iCanCar_button == 51) {
                                            BaseCanNew.g_byKeyVal = 59;
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            } else {
                                byte b = bydata[4];
                            }
                            if (bydata[4] > 0) {
                                if ((bydata[3] & 255) == 132 || (bydata[3] & 255) == 25) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 18;
                                } else if ((bydata[3] & 255) == 133 || (bydata[3] & 255) == 26) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 19;
                                } else if ((bydata[3] & 255) == 38) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 2;
                                } else if ((bydata[3] & 255) == 39) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 3;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(RZCIX45Can.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                RZCIX45Can.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(RZCIX45Can.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.mbyDoorData = (byte) (bydata[4] & 248);
                            if ((bydata[3] & 2) > 0) {
                                RZCIX45Can.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                RZCIX45Can.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                RZCIX45Can.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                RZCIX45Can.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                RZCIX45Can.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                RZCIX45Can.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                RZCIX45Can.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                RZCIX45Can.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                RZCIX45Can.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                RZCIX45Can.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                RZCIX45Can.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                RZCIX45Can.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (RZCIX45Can.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (RZCIX45Can.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (RZCIX45Can.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (RZCIX45Can.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (RZCIX45Can.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (RZCIX45Can.m_stBasicInfo.bFrontCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2) & 255);
                            }
                            Log.i(RZCIX45Can.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                RZCIX45Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(RZCIX45Can.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            RZCIX45Can.this.mCarAirState.byMaxFunStrengthStall = 8;
                            RZCIX45Can.this.mCarAirState.byFunStrength = bydata[5] & 15;
                            boolean z = true;
                            if (RZCIX45Can.this.mCarAirState.byFunStrength > 0) {
                                RZCIX45Can.this.mCarAirState.bAirOn = true;
                            } else {
                                RZCIX45Can.this.mCarAirState.bAirOn = false;
                            }
                            setCarAirTemp(bydata[3] & 255, bydata[4] & 255);
                            if ((bydata[6] & 128) > 0) {
                                RZCIX45Can.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                RZCIX45Can.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[6] & 64) > 0) {
                                RZCIX45Can.this.mCarAirState.bMaxFrontOn = true;
                                RZCIX45Can.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                RZCIX45Can.this.mCarAirState.bMaxFrontOn = false;
                                RZCIX45Can.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[6] & 32) > 0) {
                                RZCIX45Can.this.mCarAirState.bRearOn = true;
                            } else {
                                RZCIX45Can.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[6] & 16) > 0) {
                                RZCIX45Can.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                RZCIX45Can.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((8 & bydata[6]) > 0) {
                                RZCIX45Can.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                RZCIX45Can.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[6] & 4) > 0) {
                                RZCIX45Can.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                RZCIX45Can.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[6] & 2) > 0) {
                                RZCIX45Can.this.mCarAirState.bDualOn = true;
                            } else {
                                RZCIX45Can.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[6] & 1) > 0) {
                                RZCIX45Can.this.mCarAirState.bAcOn = true;
                            } else {
                                RZCIX45Can.this.mCarAirState.bAcOn = false;
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, RZCIX45Can.mAirDataold, 0, 9);
                            if (Arrays.equals(RZCIX45Can.mAirData, RZCIX45Can.mAirDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(RZCIX45Can.mAirDataold, 0, RZCIX45Can.mAirData, 0, 9);
                            }
                            if (z) {
                                RZCIX45Can.this.mBaseHandler.sendEmptyMessage(4096);
                                if (RZCIX45Can.this.mCarAirState.bSmallAutoOn) {
                                    return;
                                }
                                RZCIX45Can.this.mBaseHandler.sendEmptyMessage(4099);
                            }
                        }

                        public void setCarAirTemp(int iLeftTemp, int iRightTemp) {
                            String string;
                            String string2 = "--";
                            if (iLeftTemp == 0) {
                                string = RZCIX45Can.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeftTemp == 30) {
                                string = RZCIX45Can.this.mContext.getString(R.string.lbl_hi);
                            } else if (iLeftTemp == 255) {
                                string = "--";
                            } else if (iLeftTemp >= 1 && iLeftTemp <= 29) {
                                string = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), ((((double) (iLeftTemp - 1)) * 0.5d) + 17.5d) + "°C", RZCIX45Can.this.mbTmpUnitC);
                            } else {
                                string = (iLeftTemp < 62 || iLeftTemp > 90) ? "" : iLeftTemp + "°F";
                            }
                            if (!RZCIX45Can.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            RZCIX45Can.this.mCarAirState.m_byLeftTemp = string;
                            if (iRightTemp == 0) {
                                string2 = RZCIX45Can.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRightTemp == 30) {
                                string2 = RZCIX45Can.this.mContext.getString(R.string.lbl_hi);
                            } else if (iRightTemp != 255) {
                                if (iRightTemp >= 1 && iRightTemp <= 29) {
                                    string2 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), ((((double) (iRightTemp - 1)) * 0.5d) + 17.5d) + "°C", RZCIX45Can.this.mbTmpUnitC);
                                } else {
                                    string2 = (iRightTemp < 62 || iRightTemp > 90) ? "" : iRightTemp + "°F";
                                }
                            }
                            if (!RZCIX45Can.this.mCarAirState.bAirOn) {
                                string2 = "";
                            }
                            RZCIX45Can.this.mCarAirState.m_byRighTemp = string2;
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
    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 3;
        byte[] bArr = new byte[length];
        bArr[0] = -3;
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
        bArr[czData.length + 1] = (byte) (b << 8);
        bArr[czData.length + 2] = b;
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void onLocalChange() {
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Log.i(TAG, "onReceive: ACTION_LOCALE_CHANGED == " + language + " | country ==  " + locale.getCountry().toLowerCase());
        byte[] bArr = {6, 3, 1, 0};
        if ("zh".equals(language)) {
            bArr[3] = 0;
        } else {
            bArr[3] = 1;
        }
        SendCmdLstToCanbus(bArr);
    }

    void LoadCanSndSet() {
        if (this.mProvider != null) {
            m_stBasicInfo.iVolume = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            m_stBasicInfo.iBalance = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 7);
            m_stBasicInfo.iFader = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 7);
            m_stBasicInfo.iBass = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 10);
            m_stBasicInfo.iMiddle = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 10);
            m_stBasicInfo.iTreble = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 10);
        }
    }

    public void sendOldCrownAmp() {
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
        Log.i(TAG, "sendOldCrownAmp:" + EventUtils.bytesToHexString(bArr));
        byte[] bArr2 = {-60, 1, 0};
        if (m_stBasicInfo.iVolume == 0) {
            bArr2[2] = -128;
        } else {
            bArr2[2] = (byte) m_stBasicInfo.iVolume;
        }
        SendCmdLstToCanbus(bArr2);
    }

    public void sendQToCanbnr(byte byItem) {
        byte[] bArr = {-112, 1, 38};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendRadioInfo(int mode) {
        if (mode != EventUtils.eSrcMode.SRC_RADIO.getIntValue() || mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            byte[] bArr = {8, 9, 2, 0, 0, 0};
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            int radioFreq = mApp.getEvtService().getRadioFreq();
            if (radioBand <= 2) {
                bArr[3] = radioBand;
            } else {
                bArr[3] = radioBand;
            }
            bArr[4] = (byte) ((radioFreq / 100) & 255);
            bArr[5] = (byte) ((radioFreq % 100) & 255);
            SendCmdLstToCanbus(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendMediaInfoToCan() {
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
                int hourFromPosition = getHourFromPosition(mApp.getEvtService().getValidCurTime());
                byte[] bArr = {10, 9, 13, 0, 0, 0, 0, 0};
                bArr[3] = (byte) ((validCurTrack >> 8) & 255);
                bArr[4] = (byte) (validCurTrack & 255);
                bArr[5] = (byte) (hourFromPosition & 255);
                bArr[6] = (byte) (minFromPosition & 255);
                bArr[7] = (byte) (secFromPosition & 255);
                SendCmdLstToCanbus(bArr);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendModeInfoToCan() {
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            int validMode = mApp.getEvtService().getValidMode();
            Log.i(TAG, "****iValidMode**** == " + validMode);
            SendModeInfo(validMode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {5, 9, 0};
        if (iMode != 1) {
            if (iMode == 40) {
                bArr[2] = 18;
                SendCmdLstToCanbus(bArr);
            } else if (iMode == 6) {
                bArr[2] = 11;
                SendCmdLstToCanbus(bArr);
            } else if (iMode == 7) {
                bArr[2] = 17;
                SendCmdLstToCanbus(bArr);
            } else if (iMode != 10 && iMode != 11) {
                bArr[2] = 12;
                SendCmdLstToCanbus(bArr);
            }
        }
        sendMediaInfoToCan();
        SendRadioInfo(iMode);
    }
}
