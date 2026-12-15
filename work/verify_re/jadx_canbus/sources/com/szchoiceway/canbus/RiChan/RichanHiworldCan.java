package com.szchoiceway.canbus.RiChan;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.text.format.DateFormat;
import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.M650.M650CUSPCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class RichanHiworldCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 49;
    public static final byte CAN_AUTO_PARKING_INFO = -24;
    public static final byte CAN_CAN_VER_INFO = -16;
    private static final int DT_CAN_CAR_STATUS_INFOR = 114;
    private static final int DT_CAN_DOOR_INFOR = 18;
    private static final int DT_CAN_LONG_TIMER = 20;
    private static final int DT_CAN_SINCE_START = 19;
    private static final int DT_RADAR_INFOR = 65;
    private static final String TAG = "RichanHiworldCan";
    public static final int VW_CAN_MODE_A2DP = 35;
    public static final int VW_CAN_MODE_AM1 = 4;
    public static final int VW_CAN_MODE_AM2 = 5;
    public static final int VW_CAN_MODE_AUX = 12;
    public static final int VW_CAN_MODE_CAMERA = 16;
    public static final int VW_CAN_MODE_CD = 6;
    public static final int VW_CAN_MODE_DVB = 20;
    public static final int VW_CAN_MODE_DVD = 7;
    public static final int VW_CAN_MODE_DVDC = 15;
    public static final int VW_CAN_MODE_FM1 = 1;
    public static final int VW_CAN_MODE_FM2 = 2;
    public static final int VW_CAN_MODE_FM3 = 3;
    public static final int VW_CAN_MODE_IPOD = 11;
    public static final int VW_CAN_MODE_MCARD = 14;
    public static final int VW_CAN_MODE_NAVI = 9;
    public static final int VW_CAN_MODE_OBDII = 18;
    public static final int VW_CAN_MODE_OFF = 0;
    public static final int VW_CAN_MODE_PHONE = 10;
    public static final int VW_CAN_MODE_RADIO_DISK = 32;
    public static final int VW_CAN_MODE_RADIO_USB1 = 33;
    public static final int VW_CAN_MODE_RADIO_USB2 = 34;
    public static final int VW_CAN_MODE_TPMS = 17;
    public static final int VW_CAN_MODE_TV = 8;
    public static final int VW_CAN_MODE_USB = 13;
    public static final int VW_CAN_MODE_XM = 19;
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_CAN_CAR_KEY_EVT = 4152;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private static byte[] mAirDataold = new byte[13];
    public String btSong;
    private int iOutsideTmpBK;
    public int[] iRadarArray;
    byte keyData;
    private long mCurTick;
    private Handler mHandler;
    public byte[] mPhoneNumData;
    public byte[] myTimerData;

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_camry_low;
    }

    public RichanHiworldCan(Context context) {
        super(context);
        this.iRadarArray = new int[5];
        this.myTimerData = null;
        this.mPhoneNumData = null;
        this.btSong = "";
        this.iOutsideTmpBK = -1;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.RichanHiworldCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    RichanHiworldCan.this.refreshAirUI();
                    return;
                }
                if (i == 4101) {
                    byte[] bArr = {-102, 1, 0};
                    if (RichanHiworldCan.this.isLunarSetting()) {
                        bArr[2] = 2;
                    } else {
                        bArr[2] = 1;
                    }
                    RichanHiworldCan.this.sendVWCanData(bArr);
                    return;
                }
                if (i != 4152) {
                    switch (i) {
                        case 4146:
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                            RichanHiworldCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            RichanHiworldCan.this.mHandler.removeMessages(4146);
                            break;
                        case RichanHiworldCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            if (RichanHiworldCan.this.bFirstPowerOn) {
                                RichanHiworldCan.this.bFirstPowerOn = false;
                                RichanHiworldCan.this.sendVWCanData(new byte[]{-127, 1, 1});
                                int recordInteger = RichanHiworldCan.this.mProvider.getRecordInteger("Sys_CarInfor_ID", 0);
                                byte[] bArr2 = {36, 0, 4};
                                if (RichanHiworldCan.this.mCarType == 26 || RichanHiworldCan.this.mCarType == 27) {
                                    bArr2[1] = 1;
                                } else if (RichanHiworldCan.this.mCarType == 53 || RichanHiworldCan.this.mCarType == 54) {
                                    bArr2[1] = 5;
                                } else if (RichanHiworldCan.this.mCarType == 28) {
                                    if (recordInteger == 2) {
                                        bArr2[1] = -90;
                                    } else if (recordInteger == 1) {
                                        bArr2[1] = -92;
                                    } else {
                                        bArr2[1] = M650CUSPCan.CAN_ORIGINAL_INSTALL_STATE_CMD;
                                    }
                                } else if (RichanHiworldCan.this.mCarType == 29) {
                                    if (recordInteger == 2) {
                                        bArr2[1] = -90;
                                    } else if (recordInteger == 1) {
                                        bArr2[1] = M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD;
                                    } else {
                                        bArr2[1] = -95;
                                    }
                                }
                                RichanHiworldCan.this.sendVWCanData(bArr2);
                            }
                            RichanHiworldCan.this.mHandler.removeMessages(RichanHiworldCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                            break;
                        case RichanHiworldCan.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                            RichanHiworldCan.this.sendSysRTCTimerToCan();
                            break;
                    }
                    return;
                }
                if (BaseCanNew.g_byKeyVal > 0) {
                    BaseCanNew.g_byKeyVal = 0;
                }
                if (RichanHiworldCan.this.keyData == 10) {
                    RichanHiworldCan.this.sendAvmMode(1);
                    return;
                }
                if (RichanHiworldCan.this.keyData == 5) {
                    RichanHiworldCan.this.sendAvmMode(1);
                } else if (RichanHiworldCan.this.keyData == 6) {
                    RichanHiworldCan.this.sendAvmMode(2);
                } else if (RichanHiworldCan.this.keyData == 16) {
                    RichanHiworldCan.this.sendAvmMode(2);
                }
            }
        };
        this.keyData = (byte) 0;
        this.mCurTick = 0L;
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 110;
        iArr[2] = 90;
        iArr[3] = 60;
        iArr[4] = 30;
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(4101, 2000L);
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        switch (key) {
            case 0:
                sendHiworldAirKey(1, 1);
                sendHiworldAirKey(1, 0);
                break;
            case 1:
                sendHiworldAirKey(11, 1);
                sendHiworldAirKey(11, 0);
                break;
            case 2:
                sendHiworldAirKey(12, 1);
                sendHiworldAirKey(12, 0);
                break;
            case 3:
                sendHiworldAirKey(13, 1);
                sendHiworldAirKey(13, 0);
                break;
            case 4:
                sendHiworldAirKey(14, 1);
                sendHiworldAirKey(14, 0);
                break;
            case 5:
                sendHiworldAirKey(15, 1);
                sendHiworldAirKey(15, 0);
                break;
            case 6:
                sendHiworldAirKey(16, 1);
                sendHiworldAirKey(16, 0);
                break;
            case 7:
                sendHiworldAirKey(4, 1);
                sendHiworldAirKey(4, 0);
                break;
            case 8:
                sendHiworldAirKey(2, 1);
                sendHiworldAirKey(2, 0);
                break;
            case 10:
                sendHiworldAirKey(41, 1);
                sendHiworldAirKey(41, 0);
                break;
            case 12:
                sendHiworldAirKey(7, 1);
                sendHiworldAirKey(7, 0);
                break;
            case 15:
                sendHiworldAirKey(5, 1);
                sendHiworldAirKey(5, 0);
                break;
            case 16:
                sendHiworldAirKey(6, 1);
                sendHiworldAirKey(6, 0);
                break;
            case 21:
                Log.i(TAG, "****btnManIcon*****");
                sendHiworldAirKey(21, 1);
                sendHiworldAirKey(21, 0);
                break;
            case 22:
                sendHiworldAirKey(8, 1);
                sendHiworldAirKey(8, 0);
                break;
            case 23:
                Log.i(TAG, "****chkFanMid*****");
                sendHiworldAirKey(9, 1);
                sendHiworldAirKey(9, 0);
                break;
            case 24:
                sendHiworldAirKey(10, 1);
                sendHiworldAirKey(10, 0);
                break;
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendSysRTCTimerToCan() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        calendar.get(13);
        calendar.get(1);
        calendar.get(2);
        calendar.get(5);
        byte[] bArr = {-53, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        bArr[4] = (byte) i;
        bArr[5] = (byte) i2;
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[6] = 1;
        } else {
            bArr[6] = 0;
        }
        if (calendar.get(9) == 0) {
            bArr[7] = 0;
        } else {
            bArr[7] = 1;
        }
        sendVWCanData(bArr);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.RichanHiworldCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    RichanHiworldCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.RichanHiworldCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                RichanHiworldCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            if (bArr.length > 2) {
                                RichanHiworldCan.this.SendHiworldAck(bArr[1]);
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(RichanHiworldCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -24) {
                                RichanHiworldCan.this.OnHandleCanAutoParkingInfoCmd(bydata);
                                return;
                            }
                            if (b == -16) {
                                RichanHiworldCan.onGolf7CanBusVerInfo(bydata);
                                return;
                            }
                            if (b == 18) {
                                RichanHiworldCan.this.onGolf7DoorInfor(bydata);
                                return;
                            }
                            if (b == 49) {
                                RichanHiworldCan.this.OnHandleCanAirCmd(bydata);
                            } else if (b == 65) {
                                RichanHiworldCan.this.onRadarInforEvt(bydata);
                            } else {
                                if (b != 114) {
                                    return;
                                }
                                RichanHiworldCan.this.onGolf7CarInfor(bydata);
                            }
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGolf7CarInfor(byte[] byData) {
        int i;
        if (byData.length < 11) {
            return;
        }
        this.iCarSpeed = byData[3] & 255;
        if (this.keyData != byData[4]) {
            this.keyData = byData[4];
            int recordInteger = this.mProvider.getRecordInteger("Sys_CarInfor_ID", 0);
            switch (this.keyData) {
                case 0:
                    this.mHandler.removeMessages(4152);
                    iCAN_RECE_BUTTON_FLAG = 0;
                    receive_can_key_time = 0;
                    if (g_byKeyVal > 0) {
                        sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        g_byKeyVal = 0;
                    }
                    break;
                case 1:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                        g_byKeyVal = 18;
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    break;
                case 2:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                        g_byKeyVal = 19;
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    break;
                case 3:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        g_byKeyVal = 17;
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    break;
                case 4:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        try {
                            if (mApp.getEvtService().GetBTStatus() >= 4) {
                                g_byKeyVal = 23;
                            } else {
                                g_byKeyVal = 116;
                            }
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    break;
                case 5:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                        try {
                            if (mApp.getEvtService().GetBTStatus() <= 3 || mApp.getEvtService().GetBTStatus() <= 5) {
                                g_byKeyVal = 23;
                            } else {
                                g_byKeyVal = 22;
                            }
                        } catch (RemoteException e2) {
                            e2.printStackTrace();
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    this.mHandler.removeMessages(4152);
                    this.mHandler.sendEmptyMessageDelayed(4152, 2000L);
                    break;
                case 6:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                        try {
                            if (mApp.getEvtService().GetBTStatus() <= 3 || mApp.getEvtService().GetBTStatus() <= 5) {
                                g_byKeyVal = 23;
                            } else {
                                g_byKeyVal = 22;
                            }
                        } catch (RemoteException e3) {
                            e3.printStackTrace();
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    this.mHandler.removeMessages(4152);
                    this.mHandler.sendEmptyMessageDelayed(4152, 2000L);
                    break;
                case 10:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        g_byKeyVal = 16;
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    this.mHandler.removeMessages(4152);
                    this.mHandler.sendEmptyMessageDelayed(4152, 2000L);
                    break;
                case 13:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        if (recordInteger == 2 && (this.mCarType == 28 || this.mCarType == 29)) {
                            g_byKeyVal = 2;
                        } else {
                            g_byKeyVal = 3;
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    break;
                case 14:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        if (recordInteger == 2 && (this.mCarType == 28 || this.mCarType == 29)) {
                            g_byKeyVal = 3;
                        } else {
                            g_byKeyVal = 2;
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    break;
                case 15:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        g_byKeyVal = 6;
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    break;
                case 16:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        g_byKeyVal = 85;
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    this.mHandler.removeMessages(4152);
                    this.mHandler.sendEmptyMessageDelayed(4152, 2000L);
                    break;
            }
        }
        try {
            if (mApp != null && mApp.getEvtService() != null && mApp.getEvtService().IsBackCarConneted()) {
                int i2 = ((byData[6] & 255) << 8) | (byData[7] & 255 & SupportMenu.USER_MASK);
                Log.i(TAG, "usWheel = " + i2);
                if (i2 >= 65035) {
                    int i3 = 500 - (i2 - 65035);
                    Log.i(TAG, "usWheel2 = " + i3);
                    i = ((byte) (i3 / 14)) | 128;
                } else {
                    i = i2 / 14;
                }
                int i4 = ((byte) i) & 255;
                Log.i(TAG, "wheel = " + i4);
                sendBroadcastCanDataExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", i4);
            }
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
        this.byEngineSpeedH = byData[10];
        this.byEngineSpeedL = byData[11];
        byte[] bArr = {(byte) this.iCarSpeed, this.byEngineSpeedH, this.byEngineSpeedL};
        Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGolf7DoorInfor(byte[] byData) {
        if (byData.length < 11) {
            return;
        }
        if ((byData[4] & 4) > 0) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 2) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 2) & 255);
        }
        if ((byData[4] & 8) > 0) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 3) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 3) & 255);
        }
        if ((byData[4] & 16) > 0) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 4) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 4) & 255);
        }
        if ((byData[4] & 32) > 0) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 5) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 5) & 255);
        }
        if ((byData[4] & 64) > 0) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 6) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 6) & 255);
        }
        if ((byData[4] & 128) > 0) {
            mbyDoorData = (byte) (BIT_ON(mbyDoorData, 7) & 255);
        } else {
            mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 7) & 255);
        }
        if (mbyDoorDataOld != mbyDoorData) {
            mbyDoorDataOld = mbyDoorData;
            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
            intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRadarInforEvt(byte[] byData) {
        if (byData.length < 10) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = byData[i + 2] & 255;
            if (i2 >= 0 && i2 <= 4) {
                m_stBackRadarInfo[i] = (byte) this.iRadarArray[i2];
            } else {
                m_stBackRadarInfo[i] = (byte) this.iRadarArray[0];
            }
        }
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = byData[i3 + 6] & 255;
            if (i4 >= 0 && i4 <= 4) {
                m_stHeadRadarInfo[i3] = (byte) this.iRadarArray[i4];
            } else {
                m_stHeadRadarInfo[i3] = (byte) this.iRadarArray[0];
            }
        }
        byte[] bArr = {1, m_stHeadRadarInfo[0], m_stHeadRadarInfo[1], m_stHeadRadarInfo[2], m_stHeadRadarInfo[3], m_stBackRadarInfo[0], m_stBackRadarInfo[1], m_stBackRadarInfo[2], m_stBackRadarInfo[3]};
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            if (mApp.getEvtService().IsBackCarConneted()) {
                EventUtils.sendBroadcastRadar(this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGolf7CanBusVerInfo(byte[] byData) {
        if (byData.length < 18) {
            return;
        }
        String str = new String(byData, 2, byData.length - 3);
        Log.i(TAG, "strCanVer = " + str);
        if (byData.length < 4 || mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            mApp.getEvtService().SetCanVer(str);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void OnHandleCanAutoParkingInfoCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanAutoParkingInfoCmd: " + EventUtils.bytesToHexString(bydata));
        Intent intent = new Intent(EventUtils.CAR_RICHAN_QIJUN19_360_EVT);
        intent.putExtra(EventUtils.CAR_RICHAN_QIJUN19_360_EVT_TRA, bydata);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnHandleCanAirCmd(byte[] bydata) {
        Log.i(TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
        if (bydata.length < 12) {
            return;
        }
        boolean z = false;
        if ((bydata[2] & 64) > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
        }
        if ((bydata[2] & 32) > 0) {
            this.mCarAirState.bAcMax = true;
        } else {
            this.mCarAirState.bAcMax = false;
        }
        if ((bydata[2] & 16) > 0) {
            this.mCarAirState.bRearAirOn = true;
        } else {
            this.mCarAirState.bRearAirOn = false;
        }
        if ((bydata[2] & 8) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
        } else {
            this.mCarAirState.bSmallAutoOn = false;
        }
        if ((bydata[3] & 128) > 0) {
            this.mCarAirState.bRearLock = true;
        } else {
            this.mCarAirState.bRearLock = false;
        }
        if ((bydata[3] & 64) > 0) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = false;
        }
        if ((bydata[3] & 16) > 0) {
            this.mCarAirState.bOutCircleOn = true;
        } else {
            this.mCarAirState.bOutCircleOn = false;
        }
        if ((bydata[3] & 8) > 0) {
            this.mCarAirState.bAQSCircle = true;
        } else {
            this.mCarAirState.bAQSCircle = false;
        }
        if ((bydata[3] & 4) > 0) {
            this.mCarAirState.bDualOn = true;
        } else {
            this.mCarAirState.bDualOn = false;
        }
        if ((bydata[4] & 32) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = false;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = false;
        }
        this.mCarAirState.byLeftAQSLevel = (bydata[4] & 12) >> 2;
        this.mCarAirState.byRightAQSLevel = bydata[4] & 3;
        this.mCarAirState.byLeftColdLevel = (bydata[5] & 192) >> 6;
        this.mCarAirState.byRightColdLevel = (bydata[5] & 48) >> 4;
        this.mCarAirState.bFunDirectHead = false;
        this.mCarAirState.bFunDirectLevel = false;
        this.mCarAirState.bFunDirectFoot = false;
        int i = bydata[6] & 15;
        if (i == 1) {
            this.mCarAirState.bSmallAutoOn = true;
        } else if (i == 2) {
            this.mCarAirState.bMaxFrontOn = true;
        } else if (i == 3) {
            this.mCarAirState.bFunDirectFoot = true;
        } else if (i == 5) {
            this.mCarAirState.bFunDirectLevel = true;
            this.mCarAirState.bFunDirectFoot = true;
        } else if (i == 6) {
            this.mCarAirState.bFunDirectLevel = true;
        } else {
            switch (i) {
                case 11:
                    this.mCarAirState.bFunDirectHead = true;
                    break;
                case 12:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectFoot = true;
                    break;
                case 13:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = true;
                    break;
                case 14:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = true;
                    break;
            }
        }
        this.mCarAirState.bFunDirectHead_Right = false;
        this.mCarAirState.bFunDirectLevel_Right = false;
        this.mCarAirState.bFunDirectFoot_Right = false;
        int i2 = (bydata[6] & 240) >> 4;
        if (i2 == 3) {
            this.mCarAirState.bFunDirectFoot_Right = true;
        } else if (i2 == 5) {
            this.mCarAirState.bFunDirectLevel_Right = true;
            this.mCarAirState.bFunDirectFoot_Right = true;
        } else if (i2 == 6) {
            this.mCarAirState.bFunDirectLevel_Right = true;
        } else {
            switch (i2) {
                case 11:
                    this.mCarAirState.bFunDirectHead_Right = true;
                    break;
                case 12:
                    this.mCarAirState.bFunDirectHead_Right = true;
                    this.mCarAirState.bFunDirectFoot_Right = true;
                    break;
                case 13:
                    this.mCarAirState.bFunDirectHead_Right = true;
                    this.mCarAirState.bFunDirectLevel_Right = true;
                    break;
                case 14:
                    this.mCarAirState.bFunDirectHead_Right = true;
                    this.mCarAirState.bFunDirectLevel_Right = true;
                    this.mCarAirState.bFunDirectFoot_Right = true;
                    break;
            }
        }
        this.mCarAirState.byFunStrength = (byte) (bydata[7] & 255);
        this.mCarAirState.byMaxFunStrengthStall = 8;
        switchAirTemp(bydata[8] & 255, bydata[9] & 255, bydata[12] & 255, 0);
        int i3 = bydata[10] & 255;
        if (i3 == 0) {
            this.mCarAirState.bRearFunDirectLevel = false;
            this.mCarAirState.bRearFunDirectFoot = false;
        } else if (i3 == 1) {
            this.mCarAirState.bRearFunDirectFoot = true;
        } else if (i3 == 2) {
            this.mCarAirState.bRearFunDirectLevel = true;
        } else if (i3 == 3) {
            this.mCarAirState.bRearFunDirectLevel = true;
            this.mCarAirState.bRearFunDirectFoot = true;
        }
        this.mCarAirState.byRearFunStrength = bydata[11] & 255;
        int i4 = (int) ((((double) (bydata[13] & 255)) * 0.5d) - 40.0d);
        Log.i(TAG, "iOutTemp = " + i4);
        if (this.iOutsideTmpBK != i4) {
            this.iOutsideTmpBK = i4;
            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
            intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i4);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
        if (!Arrays.equals(bydata, mAirDataold)) {
            ArrayCopyUtil.arraycopy(bydata, 0, mAirDataold, 0, 13);
            z = true;
        }
        if (z) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4096;
            messageObtain.obj = bydata;
            this.mHandler.sendMessage(messageObtain);
        }
    }

    public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
        String string;
        String string2;
        String string3;
        if (leftTemp == 254) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (leftTemp == 255) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            string = (leftTemp <= 0 || leftTemp >= 254) ? "" : (((double) leftTemp) * 0.5d) + "°C";
        }
        if (!this.mCarAirState.bAirOn) {
            string = "";
        }
        this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(this.mContext, string, this.mbTmpUnitC);
        if (rightTemp == 254) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (rightTemp == 255) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            string2 = (rightTemp <= 0 || rightTemp >= 254) ? "" : (((double) rightTemp) * 0.5d) + "°C";
        }
        if (!this.mCarAirState.bAirOn) {
            string2 = "";
        }
        this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(this.mContext, string2, this.mbTmpUnitC);
        if (rearLeftTemp == 254) {
            string3 = this.mContext.getString(R.string.lbl_lo);
        } else if (rearLeftTemp == 255) {
            string3 = this.mContext.getString(R.string.lbl_hi);
        } else {
            string3 = (rearLeftTemp <= 0 || rearLeftTemp >= 254) ? "" : (((double) rearLeftTemp) * 0.5d) + "°C";
        }
        if (!this.mCarAirState.bRearAirOn) {
            string3 = "";
        }
        this.mCarAirState.m_byRearLeftTemp = EventUtils.LoadTempText(this.mContext, string3, this.mbTmpUnitC);
        this.mCarAirState.m_byRearRighTemp = "";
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
        if (iMode == 6) {
            sendVWModeState(10, "Phone");
        } else if (iMode == 7) {
            sendVWModeState(10, "A2DP");
        } else if (iMode == 40) {
            sendVWModeState(12, "AUX");
        }
        SendRadioInfo(iMode);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            if (radioBand <= 2) {
                sendVWModeState(radioBand + 1, mApp.getEvtService().getRadioFreq() / 100 >= 100 ? String.format("%02d %02d.%02d", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq() / 100), Integer.valueOf(mApp.getEvtService().getRadioFreq() % 100)) : String.format("%02d  %02d.%02d", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq() / 100), Integer.valueOf(mApp.getEvtService().getRadioFreq() % 100)));
            } else {
                sendVWModeState(radioBand + 1, mApp.getEvtService().getRadioFreq() >= 1000 ? String.format("%02d %d ", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq())) : String.format("%02d  %d  ", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq())));
            }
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
                mApp.getEvtService().getValidModeTitleInfor();
                sendVWModeState(13, String.format("T-%02d-%02d:%02d", Integer.valueOf(validCurTrack), Integer.valueOf(minFromPosition), Integer.valueOf(secFromPosition)));
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendBTMusicInforToCan(int val, String title) {
        if (val >= 3) {
            sendGolf7PhoneInfor1("BTMUSIC");
            sendGolf7BTMusicInfor1(title);
        } else {
            sendGolf7PhoneInfor1("");
            sendGolf7BTMusicInfor1("");
        }
    }

    public void sendVWModeState(int mode, String strModeInfor) {
        char[] charArray;
        int length;
        byte[] bArr = new byte[14];
        bArr[0] = -46;
        bArr[1] = (byte) mode;
        if (strModeInfor == null || strModeInfor.length() <= 0) {
            charArray = null;
            length = 0;
        } else {
            charArray = strModeInfor.toCharArray();
            length = charArray.length;
            if (length > 12) {
                length = 12;
            }
        }
        for (int i = 0; i < 12; i++) {
            if (length > i) {
                bArr[i + 2] = (byte) charArray[i];
            } else {
                bArr[i + 2] = 32;
            }
        }
        sendVWCanData(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void SendHiworldAck(byte byData) {
        sendVWCanData(new byte[]{-1, byData});
    }

    private void sendHiworldAirKey(int iKey, int iKeyStatus) {
        sendVWCanData(new byte[]{61, (byte) iKey, (byte) iKeyStatus});
    }

    public void sendAvmMode(int iKey) {
        sendVWCanData(new byte[]{-3, (byte) iKey, 0});
    }

    public void sendGolf7PhoneInfor1(String strPhoneInfor) {
        byte[] bytes;
        byte[] bArr = new byte[26];
        bArr[0] = -107;
        bArr[1] = 0;
        try {
            bytes = strPhoneInfor.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            bytes = null;
        }
        for (int i = 0; i <= 23; i++) {
            if (bytes != null && bytes.length > i) {
                bArr[i + 2] = bytes[i];
            } else {
                bArr[i + 2] = 32;
            }
        }
        bArr[25] = 0;
        sendVWCanData(bArr);
    }

    public void sendGolf7BTMusicInfor1(String strPhoneInfor) {
        byte[] bytes;
        byte[] bArr = new byte[26];
        bArr[0] = -106;
        bArr[1] = 0;
        try {
            bytes = strPhoneInfor.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            bytes = null;
        }
        for (int i = 0; i <= 23; i++) {
            if (bytes != null && bytes.length > i) {
                bArr[i + 2] = bytes[i];
            } else {
                bArr[i + 2] = 32;
            }
        }
        bArr[25] = 0;
        sendVWCanData(bArr);
    }

    public void sendGolf7PhoneInfor2(byte[] phoneNum) {
        byte[] bArr = new byte[26];
        bArr[0] = -106;
        bArr[1] = 0;
        for (int i = 0; i <= 23; i++) {
            if (phoneNum != null && phoneNum.length > i) {
                bArr[i + 2] = phoneNum[i];
            } else {
                bArr[i + 2] = 32;
            }
        }
        bArr[25] = 0;
        sendVWCanData(bArr);
    }

    public void sendVWCanData(byte[] bydata) {
        int length = bydata.length + 4;
        byte[] bArr = new byte[length];
        bArr[0] = -86;
        bArr[1] = 85;
        bArr[2] = (byte) (bydata.length - 1);
        byte b = bArr[2];
        for (int i = 0; i < bydata.length; i++) {
            bArr[i + 3] = bydata[i];
            b = (byte) (b + bydata[i]);
        }
        bArr[length - 1] = (byte) ((b & 255) - 1);
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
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
}
