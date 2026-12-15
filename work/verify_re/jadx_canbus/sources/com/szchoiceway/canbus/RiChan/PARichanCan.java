package com.szchoiceway.canbus.RiChan;

import android.content.Context;
import android.content.Intent;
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
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.GPSMonitor;
import java.util.Arrays;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class PARichanCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_AMBIENT_LIGHT_INFO_CMD_CK = 95;
    public static final byte CAN_BASIC_INFO_CMD = 40;
    public static final byte CAN_CAR_AMP_INFO_CMD = -109;
    public static final byte CAN_CAR_AVM_INFO_CMD = 94;
    public static final byte CAN_CAR_BT_CMD = 80;
    public static final byte CAN_CAR_SET_INFO_CMD = -107;
    public static final byte CAN_CAR_SOURCE_CMD = 64;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 106;
    public static final byte CAN_ENGINE_SPEED_CMD = 104;
    public static final byte CAN_FRONT_RADAR_CMD = 35;
    public static final byte CAN_GYRO_INFO_CK = 77;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_MIC_SELECT_INFO_CMD_CK = 93;
    public static final byte CAN_REAR_RADAR_CMD = 34;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final int MSG_REFRESH_COMPASS = 4167;
    private static final String TAG = "PARichanCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4152;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_CONNETED_CAN_EVT = 4151;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_MEDIA_INRO_EVT = 4150;
    private static final int WHAT_SHOW_WND = 4099;
    private static byte[] mAirDataold = new byte[7];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    int iBTStatusVal;
    public int[] iRadarArray;
    private GPSMonitor mGPSMonitor;
    private Handler mHandler;
    private int mOutSideTempOld;
    public String mStrArtistOld;
    public String mStrTitleOld;

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_titan_pa;
    }

    public PARichanCan(Context context) {
        super(context);
        this.iRadarArray = new int[5];
        this.mOutSideTempOld = -1;
        this.mStrTitleOld = "";
        this.mStrArtistOld = "";
        this.iBTStatusVal = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.PARichanCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 508) {
                    if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1 && BaseCanNew.iCanCar_button <= 255) {
                        if (BaseCanNew.iCanCar_button == 1) {
                            BaseCanNew.g_byKeyVal = 18;
                        } else if (BaseCanNew.iCanCar_button == 2) {
                            BaseCanNew.g_byKeyVal = 19;
                        } else if (BaseCanNew.iCanCar_button == 3) {
                            BaseCanNew.g_byKeyVal = 7;
                        } else if (BaseCanNew.iCanCar_button == 4) {
                            BaseCanNew.g_byKeyVal = 8;
                        } else if (BaseCanNew.iCanCar_button == 7 || BaseCanNew.iCanCar_button == 9 || BaseCanNew.iCanCar_button == 10) {
                            BaseCanNew.g_byKeyVal = 0;
                            PARichanCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_WAKE_UP, 1, 1});
                        }
                    }
                    if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1 && BaseCanNew.g_byKeyVal != 0) {
                        Log.i(PARichanCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                        if (BaseCanNew.mApp != null) {
                            PARichanCan pARichanCan = PARichanCan.this;
                            pARichanCan.sendBroadcastCanKeyExtra(pARichanCan.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                        }
                        BaseCanNew.g_byKeyVal = 0;
                    }
                    removeMessages(508);
                    sendEmptyMessageDelayed(508, 200L);
                    return;
                }
                if (i == 4096) {
                    PARichanCan.this.refreshAirUI();
                    return;
                }
                if (i == 4102) {
                    byte[] bArr = {-59, 3, 0, 16, 0};
                    if (PARichanCan.this.mBTConnectState == 3) {
                        bArr[2] = 2;
                    } else if (PARichanCan.this.mBTConnectState == 4) {
                        bArr[2] = 3;
                    } else if (PARichanCan.this.mBTConnectState == 5) {
                        bArr[2] = 1;
                    } else {
                        bArr[2] = 0;
                    }
                    PARichanCan.this.SendCmdLstToCanbus(bArr);
                    return;
                }
                if (i != PARichanCan.MSG_REFRESH_COMPASS) {
                    switch (i) {
                        case 4146:
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                            PARichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            PARichanCan.this.mHandler.removeMessages(4146);
                            break;
                        case PARichanCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            PARichanCan.this.mHandler.removeMessages(PARichanCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                            PARichanCan.this.mHandler.sendEmptyMessageDelayed(PARichanCan.WHAT_SEND_CAN_SYS_TIME_EVT, 4000L);
                            if (PARichanCan.this.bFirstPowerOn) {
                                PARichanCan.this.bFirstPowerOn = false;
                                PARichanCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                PARichanCan.this.sendQToCan((byte) 33);
                                PARichanCan.this.sendQToCan((byte) 34);
                                PARichanCan.this.sendQToCan((byte) 35);
                                PARichanCan.this.sendQToCan((byte) 40);
                                PARichanCan.this.sendQToCan((byte) 41);
                                PARichanCan.this.sendQToCan((byte) 106);
                                PARichanCan.this.sendQToCan((byte) 104);
                                PARichanCan.this.sendQToCan((byte) 48);
                                PARichanCan.this.sendQToCan((byte) 95);
                                PARichanCan.this.sendQToCan((byte) -109);
                                PARichanCan.this.sendQToCan((byte) 94);
                                byte[] bArr2 = {-30, 2, 0, 16};
                                if (PARichanCan.this.mCarType == 41) {
                                    bArr2[3] = 32;
                                }
                                PARichanCan.this.SendCmdLstToCanbus(bArr2);
                            }
                            break;
                        case PARichanCan.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                            PARichanCan.this.sendSysRTCTimerToCan();
                            break;
                    }
                    return;
                }
                double dDoubleValue = ((Double) msg.obj).doubleValue();
                byte[] bArr3 = {-111, 1, 0};
                if (dDoubleValue <= 15.0d || dDoubleValue >= 345.0d) {
                    bArr3[2] = 0;
                } else if (dDoubleValue > 15.0d && dDoubleValue < 75.0d) {
                    bArr3[2] = 3;
                } else if (dDoubleValue >= 75.0d && dDoubleValue <= 105.0d) {
                    bArr3[2] = 6;
                } else if (dDoubleValue > 105.0d && dDoubleValue < 165.0d) {
                    bArr3[2] = 9;
                } else if (dDoubleValue >= 165.0d && dDoubleValue <= 195.0d) {
                    bArr3[2] = 12;
                } else if (dDoubleValue > 195.0d && dDoubleValue < 255.0d) {
                    bArr3[2] = 15;
                } else if (dDoubleValue >= 255.0d && dDoubleValue <= 285.0d) {
                    bArr3[2] = 18;
                } else if (dDoubleValue > 285.0d && dDoubleValue < 345.0d) {
                    bArr3[2] = 21;
                }
                PARichanCan.this.SendCmdLstToCanbus(bArr3);
                removeMessages(PARichanCan.MSG_REFRESH_COMPASS);
                Message messageObtainMessage = obtainMessage();
                messageObtainMessage.what = PARichanCan.MSG_REFRESH_COMPASS;
                messageObtainMessage.obj = Double.valueOf(dDoubleValue);
                sendMessageDelayed(messageObtainMessage, 2000L);
            }
        };
        startProcessCmdThread();
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 110;
        iArr[2] = 60;
        iArr[3] = 40;
        iArr[4] = 1;
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 3000L);
        GPSMonitors gPSMonitors = new GPSMonitors();
        this.mGPSMonitor = gPSMonitors;
        gPSMonitors.GPSMonitor(this.mContext);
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
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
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
        Log.i(TAG, "btnClickEvent key =" + key);
        switch (key) {
            case 0:
                sendCarAirKey(128, 0, 0, 0, 0);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
            case 1:
                sendCarAirKey(0, 2, 0, 0, 0);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
            case 2:
                sendCarAirKey(0, 1, 0, 0, 0);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
            case 3:
                sendCarAirKey(0, 0, 0, 2, 0);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
            case 4:
                sendCarAirKey(0, 0, 0, 1, 0);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
            case 5:
                sendCarAirKey(0, 0, 0, 0, 2);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
            case 6:
                sendCarAirKey(0, 0, 0, 0, 1);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
            case 7:
                sendCarAirKey(32, 0, 0, 0, 0);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
            case 8:
                sendCarAirKey(2, 0, 0, 0, 0);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
            case 9:
                sendCarAirKey(1, 0, 0, 0, 0);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
            case 10:
                sendCarAirKey(0, 8, 0, 0, 0);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
            case 12:
                if (this.mCarAirState.bOutCircleOn) {
                    sendCarAirKey(8, 0, 0, 0, 0);
                    sendCarAirKey(0, 0, 0, 0, 0);
                } else {
                    sendCarAirKey(4, 0, 0, 0, 0);
                    sendCarAirKey(0, 0, 0, 0, 0);
                }
                break;
            case 15:
                sendCarAirKey(16, 0, 0, 0, 0);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
            case 16:
                sendCarAirKey(0, 4, 0, 0, 0);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
            case 21:
                sendCarAirKey(64, 0, 0, 0, 0);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
            case 22:
                sendCarAirKey(0, 0, 1, 0, 0);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
            case 23:
                sendCarAirKey(0, 0, 2, 0, 0);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
            case 24:
                sendCarAirKey(0, 0, 8, 0, 0);
                sendCarAirKey(0, 0, 0, 0, 0);
                break;
        }
    }

    public void sendCarAirKey(int key0, int key1, int key2, int key3, int key4) {
        Log.i(TAG, "sendCarAirKey key = " + key0);
        SendCmdLstToCanbus(new byte[]{-31, 5, (byte) key0, (byte) key1, (byte) key2, (byte) key3, (byte) key4});
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendModeInfoToCan() {
        int validMode = 0;
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                validMode = mApp.getEvtService().getValidMode();
                Log.i(TAG, "****iMode**** == " + validMode);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        byte[] bArr = {-64, 8, 7, 48, 0, 0, 0, 0, 0, 0};
        if (validMode == 1) {
            bArr[2] = 1;
            bArr[3] = 1;
        } else if (validMode == 32) {
            bArr[2] = 15;
        } else if (validMode == 40) {
            bArr[2] = 7;
            bArr[3] = 48;
        } else if (validMode == 6) {
            bArr[2] = 5;
            bArr[3] = 48;
        } else if (validMode == 7) {
            bArr[2] = 11;
            bArr[3] = 48;
        } else if (validMode == 10) {
            if (this.mAirSupplierID == 25) {
                bArr[2] = 13;
            } else {
                bArr[2] = 8;
            }
            bArr[3] = 19;
        } else if (validMode == 11) {
            bArr[2] = 8;
            bArr[3] = 19;
        }
        SendCmdLstToCanbus(bArr);
        SendRadioInfo(validMode);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendRadioInfo(int iMode) {
        String str;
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
            if (radioBand <= 2) {
                str = String.format("FM %02d %02d.%02d MHz", Integer.valueOf(radioBand + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq() / 100), Integer.valueOf(mApp.getEvtService().getRadioFreq() % 100));
            } else {
                str = radioBand == 3 ? String.format("AM1 %d KHz", Integer.valueOf(mApp.getEvtService().getRadioFreq())) : String.format("AM2 %d KHz", Integer.valueOf(mApp.getEvtService().getRadioFreq()));
            }
            SendMediaText70(str);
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
                int validTotTrack = mApp.getEvtService().getValidTotTrack();
                int secFromPosition = getSecFromPosition(mApp.getEvtService().getValidCurTime());
                int minFromPosition = getMinFromPosition(mApp.getEvtService().getValidCurTime());
                int hourFromPosition = getHourFromPosition(mApp.getEvtService().getValidCurTime());
                byte[] bArr = {-64, 8, 8, 19, 0, 0, 0, 0, 0, 0};
                if (validMode == 10) {
                    bArr[2] = 13;
                }
                bArr[4] = (byte) (validCurTrack & 255);
                bArr[5] = (byte) ((validCurTrack >> 8) & 255);
                bArr[6] = (byte) validTotTrack;
                bArr[7] = (byte) hourFromPosition;
                bArr[8] = (byte) minFromPosition;
                bArr[9] = (byte) secFromPosition;
                SendCmdLstToCanbus(bArr);
                String validModeTitleAllInfor = mApp.getEvtService().getValidModeTitleAllInfor();
                String str = "";
                if (validModeTitleAllInfor == null) {
                    validModeTitleAllInfor = "";
                }
                if (!this.mStrTitleOld.equals(validModeTitleAllInfor)) {
                    this.mStrTitleOld = validModeTitleAllInfor;
                    Log.i(TAG, "SendMediaInforToCan: " + validModeTitleAllInfor);
                    SendMediaText70(validModeTitleAllInfor);
                }
                String validModeArtistAllInfor = mApp.getEvtService().getValidModeArtistAllInfor();
                if (validModeArtistAllInfor != null) {
                    str = validModeArtistAllInfor;
                }
                if (this.mStrArtistOld.equals(str)) {
                    return;
                }
                this.mStrArtistOld = str;
                SendMediaText71(str);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private void SendMediaText70(String strText) {
        int length;
        Log.i(TAG, "SendMediaText70 strText = " + strText);
        if (strText == null) {
            strText = "";
        }
        if (strText.length() > 0) {
            length = strText.length() * 2;
        } else {
            length = 14;
            strText = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        byte[] bArr = new byte[length + 3];
        bArr[0] = 112;
        bArr[1] = (byte) ((strText.length() * 2) + 1);
        bArr[2] = 16;
        ArrayCopyUtil.arraycopy(stringToUnicode0(strText), 0, bArr, 3, strText.length() * 2);
        SendCmdLstToCanbus(bArr);
    }

    private void SendMediaText71(String strText) {
        int length;
        Log.i(TAG, "SendMediaText71 strText = " + strText);
        if (strText == null) {
            strText = "";
        }
        if (strText.length() > 0) {
            length = strText.length() * 2;
        } else {
            length = 14;
            strText = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        byte[] bArr = new byte[length + 3];
        bArr[0] = 113;
        bArr[1] = (byte) ((strText.length() * 2) + 1);
        bArr[2] = 16;
        ArrayCopyUtil.arraycopy(stringToUnicode0(strText), 0, bArr, 3, strText.length() * 2);
        SendCmdLstToCanbus(bArr);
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
    public void handleBTStateEvent() {
        if (this.mBTConnectState != this.iBTStatusVal) {
            this.iBTStatusVal = this.mBTConnectState;
            this.mHandler.sendEmptyMessage(4102);
        }
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 2, 33, 0};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendSysRTCTimerToCan() {
        byte[] bArr = {EventUtils.MCU_KEY_RAIDO_BND, 4, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[2] = (byte) calendar.get(12);
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[3] = (byte) calendar.get(11);
            bArr[4] = 1;
        } else {
            bArr[3] = (byte) calendar.get(10);
            bArr[5] = 0;
        }
        bArr[5] = 0;
        SendCmdLstToCanbus(bArr);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.PARichanCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    PARichanCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.PARichanCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                PARichanCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                ProcessCmd(bArr);
                            } catch (Exception e) {
                                Log.i(PARichanCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void ProcessCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -109) {
                                OnHandleCarAmpInfoCmd(bydata);
                                return;
                            }
                            if (b == -107) {
                                OnHandleCarSetInfoCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 64) {
                                OnHandleCanCarSourceCmd(bydata);
                                return;
                            }
                            if (b == 77) {
                                OnHandleGyroInfoCmd(bydata);
                                return;
                            }
                            if (b == 80) {
                                OnHandleCanCarBTCmd(bydata);
                                return;
                            }
                            if (b == 104) {
                                OnHandleCanEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b == 106) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 40) {
                                OnHandleCanBasicCmd(bydata);
                                return;
                            }
                            if (b != 41) {
                                switch (b) {
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        OnHandleCanAirCmd(bydata);
                                        break;
                                    case 34:
                                        OnHandleCanRearRadarInfoCmd(bydata);
                                        break;
                                    case 35:
                                        OnHandleCanFrontRadarInfoCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 93:
                                                OnHandleCkMICSelectInfoCmd(bydata);
                                                break;
                                            case 94:
                                                OnHandleCarAVMInfoCmd(bydata);
                                                break;
                                            case 95:
                                                OnHandleCkAmbientLightInfoCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanWheelTrackCmd(bydata);
                        }

                        public void OnHandleCarSetInfoCmd(byte[] byData) {
                            Log.i(PARichanCan.TAG, "OnHandleCarSetInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if (byData.length < 7) {
                                return;
                            }
                            if ((byData[3] & 128) > 0) {
                                PARichanCan.m_stBasicInfo.bLaneDeptDetion = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bLaneDeptDetion = false;
                            }
                            if ((byData[3] & 64) > 0) {
                                PARichanCan.m_stBasicInfo.bBlindSpotDetion = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bBlindSpotDetion = false;
                            }
                            if ((byData[3] & 32) > 0) {
                                PARichanCan.m_stBasicInfo.bMoveObjectDetion = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bMoveObjectDetion = false;
                            }
                            if ((byData[4] & 128) > 0) {
                                PARichanCan.m_stBasicInfo.bDoorUnLockLightsAutoOpen = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bDoorUnLockLightsAutoOpen = false;
                            }
                            PARichanCan.m_stBasicInfo.iAutoLightSensor = 3 & (byData[4] >> 5);
                            if ((byData[4] & 16) > 0) {
                                PARichanCan.m_stBasicInfo.bCarSpeedLinkWiper = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bCarSpeedLinkWiper = false;
                            }
                            PARichanCan.m_stBasicInfo.iAutoLightOffTimeSet = byData[4] & 15;
                            if ((byData[5] & 128) > 0) {
                                PARichanCan.m_stBasicInfo.bSmartKeyUnlock = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bSmartKeyUnlock = false;
                            }
                            if ((byData[5] & 64) > 0) {
                                PARichanCan.m_stBasicInfo.bDriverSeatAutoRetreats = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bDriverSeatAutoRetreats = false;
                            }
                            if ((byData[5] & 16) > 0) {
                                PARichanCan.m_stBasicInfo.bselectiveDoorUnlock = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bselectiveDoorUnlock = false;
                            }
                            if ((byData[5] & 8) > 0) {
                                PARichanCan.m_stBasicInfo.bRadarSonar = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bRadarSonar = false;
                            }
                            PARichanCan.m_stBasicInfo.iCornerSonarSensitivity = (byData[6] >> 4) & 15;
                            PARichanCan.m_stBasicInfo.iCenterSonarSensitivity = byData[6] & 15;
                            PARichanCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleGyroInfoCmd(byte[] byData) {
                            Log.i(PARichanCan.TAG, "OnHandleGyroInfoCmd: " + EventUtils.bytesToHexString(byData));
                        }

                        public void OnHandleCkMICSelectInfoCmd(byte[] byData) {
                            Log.i(PARichanCan.TAG, "OnHandleCkMICSelectInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if ((byData[3] & 1) > 0) {
                                PARichanCan.m_stBasicInfo.bMicSelect = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bMicSelect = false;
                            }
                            PARichanCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCarAVMInfoCmd(byte[] byData) {
                            Log.i(PARichanCan.TAG, "OnHandleCarAVMInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if ((byData[3] & 128) > 0) {
                                PARichanCan.m_stBasicInfo.bRightCamera = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bRightCamera = false;
                            }
                            if ((byData[3] & 64) > 0) {
                                PARichanCan.m_stBasicInfo.bFrontCamera = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bFrontCamera = false;
                            }
                            if ((byData[3] & 32) > 0) {
                                PARichanCan.m_stBasicInfo.bRCameraTurnSignal = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bRCameraTurnSignal = false;
                            }
                            if ((byData[3] & 16) > 0) {
                                PARichanCan.m_stBasicInfo.bFCameraAndD = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bFCameraAndD = false;
                            }
                            if ((byData[3] & 8) > 0) {
                                PARichanCan.m_stBasicInfo.bFCameraFRadar = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bFCameraFRadar = false;
                            }
                            if ((byData[3] & 4) > 0) {
                                PARichanCan.m_stBasicInfo.bFCameraAutoExitSpeed20 = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bFCameraAutoExitSpeed20 = false;
                            }
                            if ((byData[3] & 2) > 0) {
                                PARichanCan.m_stBasicInfo.bFCameraAutoExitView15 = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bFCameraAutoExitView15 = false;
                            }
                            PARichanCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCarAmpInfoCmd(byte[] byData) {
                            Log.i(PARichanCan.TAG, "OnHandleCarAmpInfoCmd: " + EventUtils.bytesToHexString(byData));
                            PARichanCan.m_stBasicInfo.bVOLUME = byData[3] & 255;
                            if ((byData[4] & 128) > 0) {
                                PARichanCan.m_stBasicInfo.bBASS = -(((255 - byData[4]) + 1) & 255);
                            } else {
                                PARichanCan.m_stBasicInfo.bBASS = byData[4] & 255;
                            }
                            if ((byData[5] & 128) > 0) {
                                PARichanCan.m_stBasicInfo.bTREBLE = -(((255 - byData[5]) + 1) & 255);
                            } else {
                                PARichanCan.m_stBasicInfo.bTREBLE = byData[5] & 255;
                            }
                            if ((byData[6] & 128) > 0) {
                                PARichanCan.m_stBasicInfo.bBAL = -(((255 - byData[6]) + 1) & 255);
                            } else {
                                PARichanCan.m_stBasicInfo.bBAL = byData[6] & 255;
                            }
                            if ((byData[7] & 128) > 0) {
                                PARichanCan.m_stBasicInfo.bFAD = -(((255 - byData[7]) + 1) & 255);
                            } else {
                                PARichanCan.m_stBasicInfo.bFAD = byData[7] & 255;
                            }
                            PARichanCan.m_stBasicInfo.bSpeedCompensatedVolume = byData[8] & 255;
                            if ((byData[9] & 255) == 1) {
                                PARichanCan.m_stBasicInfo.bBOSECenterpoint = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bBOSECenterpoint = false;
                            }
                            if ((byData[10] & 128) > 0) {
                                PARichanCan.m_stBasicInfo.bSurroundVolume = -(((255 - byData[10]) + 1) & 255);
                            } else {
                                PARichanCan.m_stBasicInfo.bSurroundVolume = byData[10] & 255;
                            }
                            if ((byData[11] & 255) == 1) {
                                PARichanCan.m_stBasicInfo.bDriverSeatSoundField = true;
                            } else {
                                PARichanCan.m_stBasicInfo.bDriverSeatSoundField = false;
                            }
                            PARichanCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCkAmbientLightInfoCmd(byte[] byData) {
                            Log.i(PARichanCan.TAG, "OnHandleCkAmbientLightInfoCmd: " + EventUtils.bytesToHexString(byData));
                            if (byData.length < 7) {
                                return;
                            }
                            Intent intent = new Intent("CanUtils.CAN_CK_AMBIENT_LIGHT_DATA_INFO_EVT");
                            intent.putExtra("info1", byData);
                            PARichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(PARichanCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(PARichanCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                                PARichanCan.this.mHandler.removeMessages(508);
                                PARichanCan.this.mHandler.sendEmptyMessageDelayed(508, 1200L);
                            } else if (bydata[4] == 0) {
                                PARichanCan.this.mHandler.removeMessages(508);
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
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 17) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 18) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 19) {
                                            BaseCanNew.g_byKeyVal = 55;
                                        } else if (BaseCanNew.iCanCar_button == 20) {
                                            BaseCanNew.g_byKeyVal = EventUtils.CARTYPE_2016EXLORER_LO;
                                        } else if (BaseCanNew.iCanCar_button == 21) {
                                            BaseCanNew.g_byKeyVal = 85;
                                        } else if (BaseCanNew.iCanCar_button == 22) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 135) {
                                            BaseCanNew.g_byKeyVal = 1;
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(PARichanCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                PARichanCan.this.sendBroadcastCanKeyExtra(PARichanCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(PARichanCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            boolean z = false;
                            PARichanCan.this.mCarAirState.bFunDirectHead = false;
                            PARichanCan.this.mCarAirState.bFunDirectLevel = false;
                            PARichanCan.this.mCarAirState.bFunDirectFoot = false;
                            switch ((bydata[3] >> 5) & 7) {
                                case 1:
                                    PARichanCan.this.mCarAirState.bFunDirectLevel = true;
                                    break;
                                case 2:
                                    PARichanCan.this.mCarAirState.bFunDirectLevel = true;
                                    PARichanCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 3:
                                    PARichanCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 4:
                                    PARichanCan.this.mCarAirState.bFunDirectHead = true;
                                    PARichanCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 5:
                                    PARichanCan.this.mCarAirState.bFunDirectHead = true;
                                    break;
                                case 6:
                                    PARichanCan.this.mCarAirState.bFunDirectHead = true;
                                    PARichanCan.this.mCarAirState.bFunDirectLevel = true;
                                    break;
                                case 7:
                                    PARichanCan.this.mCarAirState.bFunDirectHead = true;
                                    PARichanCan.this.mCarAirState.bFunDirectLevel = true;
                                    PARichanCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                            }
                            if ((bydata[3] & 16) > 0) {
                                PARichanCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                PARichanCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                PARichanCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                PARichanCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                PARichanCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                PARichanCan.this.mCarAirState.bAcOn = true;
                            } else {
                                PARichanCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                PARichanCan.this.mCarAirState.bAirOn = true;
                            } else {
                                PARichanCan.this.mCarAirState.bAirOn = false;
                            }
                            PARichanCan.this.mCarAirState.byFunStrength = (bydata[4] >> 4) & 15;
                            if ((bydata[4] & 8) > 0) {
                                PARichanCan.this.mCarAirState.bAcMax = true;
                            } else {
                                PARichanCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                PARichanCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                PARichanCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                PARichanCan.this.mCarAirState.bRearOn = true;
                            } else {
                                PARichanCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 1) > 0) {
                                PARichanCan.this.mCarAirState.bDualOn = true;
                            } else {
                                PARichanCan.this.mCarAirState.bDualOn = false;
                            }
                            PARichanCan.this.mCarAirState.m_byTempUnit = (bydata[5] >> 1) & 1;
                            switchAirTemp((bydata[5] >> 2) & 63, (bydata[6] >> 2) & 63);
                            int i = bydata[7] & 255;
                            if (PARichanCan.this.mOutSideTempOld != i) {
                                PARichanCan.this.mOutSideTempOld = i;
                                String strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), ((((double) i) * 0.5d) - 40.0d) + "℃", PARichanCan.this.mbTmpUnitC);
                                if (i == 0 || i == 255) {
                                    strLoadTempText = "";
                                }
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                PARichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if (!Arrays.equals(PARichanCan.mAirDataold, bydata)) {
                                ArrayCopyUtil.arraycopy(bydata, 0, PARichanCan.mAirDataold, 0, 7);
                                z = true;
                            }
                            Log.i(PARichanCan.TAG, "OnHandleCanAirCmd: " + z);
                            if (z) {
                                PARichanCan.this.mHandler.sendEmptyMessage(4096);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:16:0x007e  */
                        /* JADX WARN: Code duplicated, block: B:40:0x0114  */
                        public void switchAirTemp(int leftTemp, int rightTemp) {
                            String strLoadTempText;
                            String strLoadTempText2;
                            if (leftTemp == 0) {
                                strLoadTempText = "";
                            } else if (leftTemp >= 1 && leftTemp <= 15) {
                                strLoadTempText = PARichanCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp >= 49 && leftTemp <= 63) {
                                strLoadTempText = PARichanCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (leftTemp < 16 || leftTemp > 48) {
                                strLoadTempText = "";
                            } else {
                                strLoadTempText = PARichanCan.this.mCarAirState.m_byTempUnit == 1 ? (leftTemp + 42) + "°F" : ((((double) (leftTemp - 16)) * 0.5d) + 16.0d) + "°C";
                            }
                            if (PARichanCan.this.mCarAirState.m_byTempUnit == 0) {
                                strLoadTempText = EventUtils.LoadTempText(PARichanCan.this.mContext, strLoadTempText, PARichanCan.this.mbTmpUnitC);
                            }
                            if (!PARichanCan.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            PARichanCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            if (rightTemp == 0) {
                                strLoadTempText2 = "";
                            } else if (rightTemp >= 1 && rightTemp <= 15) {
                                strLoadTempText2 = PARichanCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp >= 49 && rightTemp <= 63) {
                                strLoadTempText2 = PARichanCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (rightTemp < 16 || rightTemp > 48) {
                                strLoadTempText2 = "";
                            } else {
                                strLoadTempText2 = PARichanCan.this.mCarAirState.m_byTempUnit == 1 ? (rightTemp + 42) + "°F" : ((((double) (rightTemp - 16)) * 0.5d) + 16.0d) + "°C";
                            }
                            if (PARichanCan.this.mCarAirState.m_byTempUnit == 0) {
                                strLoadTempText2 = EventUtils.LoadTempText(PARichanCan.this.mContext, strLoadTempText2, PARichanCan.this.mbTmpUnitC);
                            }
                            PARichanCan.this.mCarAirState.m_byRighTemp = PARichanCan.this.mCarAirState.bAirOn ? strLoadTempText2 : "";
                        }

                        public void OnHandleCanRearRadarInfoCmd(byte[] bydata) {
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0 || b > 4) {
                                    BaseCanNew.m_stBackRadarInfo[i] = (byte) PARichanCan.this.iRadarArray[0];
                                } else {
                                    BaseCanNew.m_stBackRadarInfo[i] = (byte) PARichanCan.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(PARichanCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            for (int i = 0; i < 4; i++) {
                                byte b = bydata[i + 3];
                                if (b == 0 || b > 4) {
                                    BaseCanNew.m_stHeadRadarInfo[i] = (byte) PARichanCan.this.iRadarArray[0];
                                } else {
                                    BaseCanNew.m_stHeadRadarInfo[i] = (byte) PARichanCan.this.iRadarArray[b];
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(PARichanCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBasicCmd(byte[] bydata) {
                            Log.i(PARichanCan.TAG, "OnHandleCanBasicCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 4) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2);
                            }
                            if ((bydata[3] & 8) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3);
                            }
                            if ((bydata[3] & 16) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5);
                            }
                            if ((bydata[3] & 32) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4);
                            }
                            if ((bydata[3] & 64) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7);
                            }
                            if ((bydata[3] & 128) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                PARichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            PARichanCan.this.iCarSpeed = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            byte[] bArr = {(byte) PARichanCan.this.iCarSpeed, PARichanCan.this.byEngineSpeedH, PARichanCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            PARichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            byte b = bydata[4];
                            byte b2 = bydata[3];
                            PARichanCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            PARichanCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) PARichanCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            PARichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(PARichanCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                Log.i(PARichanCan.TAG, "right ===  " + i);
                                iBIT_ON = i / 142;
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON(i / 142, 7);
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

                        public void OnHandleCanCarSourceCmd(byte[] bydata) {
                            int i;
                            Log.i(PARichanCan.TAG, "OnHandleCanCarSourceCmd: " + EventUtils.bytesToHexString(bydata));
                            switch (bydata[3] & 255) {
                                case 1:
                                    i = EventUtils.CARTYPE_FORD_RANGER_HI;
                                    break;
                                case 2:
                                case 3:
                                case 9:
                                    i = EventUtils.CARTYPE_FORD_RANGER_LO;
                                    break;
                                case 4:
                                default:
                                    i = 0;
                                    break;
                                case 5:
                                case 6:
                                case 10:
                                    i = 242;
                                    break;
                                case 7:
                                    i = 59;
                                    break;
                                case 8:
                                    i = 105;
                                    break;
                                case 11:
                                    i = EventUtils.CARTYPE_2016EXLORER_LO;
                                    break;
                            }
                            if (i != 0) {
                                Log.i(PARichanCan.TAG, "Source Num == " + i);
                                if (BaseCanNew.mApp != null) {
                                    PARichanCan.this.sendBroadcastCanKeyExtra(PARichanCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i);
                                }
                            }
                        }

                        public void OnHandleCanCarBTCmd(byte[] bydata) {
                            int i;
                            Log.i(PARichanCan.TAG, "OnHandleCanCarBTCmd: " + EventUtils.bytesToHexString(bydata));
                            int i2 = bydata[3] & 255;
                            if (i2 != 1) {
                                i = (i2 == 2 || i2 == 3) ? 22 : 0;
                            } else {
                                i = 23;
                            }
                            if (i != 0) {
                                Log.i(PARichanCan.TAG, "BT CMD KEY == " + i);
                                if (BaseCanNew.mApp != null) {
                                    PARichanCan.this.sendBroadcastCanKeyExtra(PARichanCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i);
                                }
                            }
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(PARichanCan.TAG, "strCanVer: " + str);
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

    public void OnStartActivity() {
        EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", "com.szchoiceway.canbus.RiChan.PATitanActivity");
    }

    private class GPSMonitors extends GPSMonitor {
        @Override // com.szchoiceway.view.GPSMonitor
        public void setCurAltitude(float Altitude) {
        }

        @Override // com.szchoiceway.view.GPSMonitor
        public void setCurLatitude(float Latitude) {
        }

        @Override // com.szchoiceway.view.GPSMonitor
        public void setCurLongitude(float Longitude) {
        }

        private GPSMonitors() {
        }

        @Override // com.szchoiceway.view.GPSMonitor
        public void setCurrentDegree(float degree) {
            Message message = new Message();
            message.obj = Double.valueOf(degree);
            message.what = PARichanCan.MSG_REFRESH_COMPASS;
            PARichanCan.this.mHandler.sendMessage(message);
        }
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }
}
