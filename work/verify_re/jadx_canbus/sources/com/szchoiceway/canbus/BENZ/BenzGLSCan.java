package com.szchoiceway.canbus.BENZ;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.provider.Settings;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class BenzGLSCan extends BaseCanNew {
    public static final String ACTION_GPS_DATA_EVENT = "com.szchoiceway.eventcenter.ACTION_GPS_DATA_EVENT";
    public static final byte CAN_AIR_INFO_CMD = 105;
    public static final byte CAN_AIR_INFO_CMD_BENCHI = 9;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 30;
    public static final byte CAN_BACK_RADAR_INFO_CMD_WT = 5;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_BASIC_INFO_CMD_SSWT = 17;
    public static final byte CAN_BASIC_INFO_CMD_WT = 3;
    public static final byte CAN_CAR_BENZ_INFO_CMD = 13;
    public static final byte CAN_CAR_INFO_CMD_SSWT = 50;
    public static final byte CAN_CAR_MEDIA_INFO_CMD = 18;
    public static final byte CAN_CAR_RECEIVE_RADIO_INFO_CMD = 19;
    public static final byte CAN_CAR_SEAT_INFO_CMD = 15;
    public static final byte CAN_CAR_SPEED_INFO_CMD1 = 106;
    public static final byte CAN_CAR_SPEED_INFO_CMD_WT = 6;
    public static final byte CAN_CAR_SYSTEM_TIME_INFO_CMD = 80;
    public static final byte CAN_ENGINE_SPEED_CMD1 = 104;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 29;
    public static final byte CAN_FRONT_RADAR_INFO_CMD_WT = 21;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_KEY_CMD_WT = 2;
    public static final byte CAN_LANDROVER_DISPLAY_INFO_CMD = 96;
    public static final byte CAN_RADAR_SSWT = 65;
    public static final byte CAN_TURN_LIGHT_INFO_CMD1 = 103;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD_WT = 8;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_VERSION_SSWT = -16;
    public static final byte CAN_WHEEL_TRACK_CMD_WT = 4;
    private static final int EVENT_SEND_KEEPUP = 4160;
    private static final int SEND_LINK_KEY = 4352;
    protected static final String TAG = "BenzGLSCan";
    private static final int TYPE_FRONT_CLIMATE = 0;
    private static final int TYPE_FRONT_SEAT = 2;
    private static final int TYPE_REAR_CLIMATE = 1;
    private static final int TYPE_REAR_SEAT = 3;
    private static final int WHAT_AIR_DATA_LZ = 4161;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_CONNETED_CAN_EVT = 4152;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 8248;
    private static final int WHAT_SEND_CAN_BT_STATUS_EVT = 4148;
    private static final int WHAT_SEND_CAN_CAR_YEAR_EVT = 4153;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_FMLAUNCH_FREQ = 4103;
    private double GpsbearOld;
    private boolean bPower;
    private boolean bPowerWakeUp;
    private byte byMuteData;
    int downUpState;
    public int iHostBtnKey;
    int iLeftMode;
    int iOutsideTmpBK;
    public int[] iRadarArray;
    public int[] iRadarArray_WT;
    int iRightMode;
    private int mBenzMLCarYear;
    private int mCurDisplayType;
    private String mCurTitleOld;
    boolean mFirstSetTime;
    private Handler mHandler;
    protected SysInforModule mModel;
    private boolean mMuteState;
    int mScreenHeight;
    int mScreenWidth;
    private String mStrTelNum;
    protected Toast mTip;
    private String mTopClassName;
    private String mTopPackageName;
    int mX;
    int mXpos;
    int mY;
    int mYpos;
    private int m_iPlayOldMode;
    protected boolean mbExitRecThread;
    private int miValidMode;
    private String songTitle;
    private String strOtherInfor;
    private static Object mObject = new Object();
    private static byte[] mAirData = new byte[12];
    private static byte[] mAirDataold = new byte[14];
    public static CarAirStruct mCarAirStruct = new CarAirStruct();
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public static CarSeatStruct mCarSeatStruct = new CarSeatStruct();
    private static boolean bBTCALLStatus = false;
    private static long mCurTick = 0;
    private static int iCurFreqOld = -1;

    public BenzGLSCan(Context context) {
        super(context);
        this.mStrTelNum = "";
        this.mModel = new SysInforModule();
        this.mbExitRecThread = false;
        this.iOutsideTmpBK = 0;
        this.byMuteData = (byte) 0;
        this.mMuteState = false;
        this.miValidMode = 0;
        this.iRadarArray = new int[9];
        this.iRadarArray_WT = new int[9];
        this.mFirstSetTime = true;
        this.mTip = null;
        this.songTitle = "";
        this.strOtherInfor = "";
        this.mTopPackageName = "";
        this.mTopClassName = "";
        this.m_iPlayOldMode = -1;
        this.mBenzMLCarYear = 0;
        this.mCurTitleOld = EnvironmentCompat.MEDIA_UNKNOWN;
        this.GpsbearOld = 0.0d;
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
        this.iHostBtnKey = 0;
        this.bPower = false;
        this.bPowerWakeUp = false;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.BenzGLSCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                byte b;
                boolean recordBoolean;
                int i;
                int recordInteger;
                int i2 = msg.what;
                if (i2 == 4096) {
                    BenzGLSCan.this.refreshAirUI();
                    return;
                }
                if (i2 == 4103) {
                    if (BenzGLSCan.this.mLogoType == 181) {
                        if (BaseCanNew.mApp != null && BaseCanNew.mApp.getProvider() != null) {
                            int recordInteger2 = BaseCanNew.mApp.getProvider().getRecordInteger(SysProviderOpt.SYS_FM_CURFREQ_KEY, 875);
                            Log.i(BenzGLSCan.TAG, "iCurFreq mFMCurFreq = " + recordInteger2);
                            BenzGLSCan.this.sendFMToCanbusKey(recordInteger2);
                        }
                        BenzGLSCan.this.mHandler.removeMessages(4103);
                        BenzGLSCan.this.mHandler.sendEmptyMessageDelayed(4103, 2000L);
                        return;
                    }
                    return;
                }
                if (i2 == 4352) {
                    BenzGLSCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    BenzGLSCan.this.mHandler.removeMessages(4352);
                    return;
                }
                if (i2 == BenzGLSCan.WHAT_SEND_ARM_SYS_TIME_EVT) {
                    BenzGLSCan.this.mHandler.removeMessages(BenzGLSCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                    BenzGLSCan.this.mHandler.sendEmptyMessageDelayed(BenzGLSCan.WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
                    return;
                }
                if (i2 == 4160) {
                    if (BenzGLSCan.this.bPower && BenzGLSCan.this.iHostBtnKey == 29) {
                        BenzGLSCan.this.bPower = false;
                        BenzGLSCan.this.bPowerWakeUp = true;
                    }
                    BenzGLSCan benzGLSCan = BenzGLSCan.this;
                    benzGLSCan.sendBenchiCarKey(benzGLSCan.iHostBtnKey, (byte) 0);
                    return;
                }
                if (i2 != BenzGLSCan.WHAT_AIR_DATA_LZ) {
                    switch (i2) {
                        case 4146:
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                            BenzGLSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            if (BenzGLSCan.this.mCarType != 92 && BenzGLSCan.this.mCarType != 93) {
                                BenzGLSCan.this.mHandler.removeMessages(4146);
                                BenzGLSCan.this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
                            } else {
                                BenzGLSCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                BenzGLSCan.this.mHandler.removeMessages(4146);
                                BenzGLSCan.this.mHandler.sendEmptyMessageDelayed(4146, 1000L);
                            }
                            break;
                        case BenzGLSCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            if (BenzGLSCan.this.bFirstPowerOn) {
                                BenzGLSCan.this.bFirstPowerOn = false;
                                if (BenzGLSCan.this.mAirSupplierID == 3) {
                                    BenzGLSCan.this.sendQToCan((byte) 41, (byte) 0);
                                    BenzGLSCan.this.sendQToCan((byte) 36, (byte) 0);
                                    BenzGLSCan.this.sendQToCan((byte) 48, (byte) 0);
                                    BenzGLSCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                    BenzGLSCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 113});
                                    BenzGLSCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 6});
                                    BenzGLSCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 8});
                                }
                                BenzGLSCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 18});
                                BenzGLSCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 9});
                                byte[] bArr = {-15, 1, 13};
                                BenzGLSCan.this.SendCmdLstToCanbus(bArr);
                                bArr[2] = 15;
                                BenzGLSCan.this.SendCmdLstToCanbus(bArr);
                                if (BenzGLSCan.this.mProvider != null) {
                                    b = 1;
                                    recordBoolean = BenzGLSCan.this.mProvider.getRecordBoolean(SysProviderOpt.SYS_RADAR_OPTION_KEY, true);
                                } else {
                                    b = 1;
                                    recordBoolean = true;
                                }
                                byte[] bArr2 = {-99, 2, 1, 0};
                                if (!recordBoolean) {
                                    bArr2[3] = b;
                                }
                                BenzGLSCan.this.SendCmdLstToCanbus(bArr2);
                                byte[] bArr3 = {-108, 2, 46, 1};
                                if (!BenzGLSCan.this.isLunarSetting()) {
                                    bArr3[2] = 47;
                                    BenzGLSCan.this.SendCmdLstToCanbus(bArr3);
                                    bArr3[3] = 0;
                                    BenzGLSCan.this.SendCmdLstToCanbus(bArr3);
                                } else {
                                    bArr3[2] = 46;
                                    BenzGLSCan.this.SendCmdLstToCanbus(bArr3);
                                    bArr3[3] = 0;
                                    BenzGLSCan.this.SendCmdLstToCanbus(bArr3);
                                }
                                if (BenzGLSCan.this.mProvider != null) {
                                    i = 1;
                                    recordInteger = BenzGLSCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_ORIGINAL_CAR_AUX, 1);
                                } else {
                                    i = 1;
                                    recordInteger = 1;
                                }
                                byte[] bArr4 = {-102, 2, 5, 0};
                                if (recordInteger >= i) {
                                    bArr4[2] = 5;
                                    bArr4[3] = (byte) recordInteger;
                                } else {
                                    bArr4[2] = 2;
                                }
                                BenzGLSCan.this.SendCmdLstToCanbus(bArr4);
                            }
                            break;
                        case BenzGLSCan.WHAT_SEND_CAN_BT_STATUS_EVT /* 4148 */:
                            BenzGLSCan.this.SendPhoneInfo();
                            BenzGLSCan.this.mHandler.removeMessages(BenzGLSCan.WHAT_SEND_CAN_BT_STATUS_EVT);
                            BenzGLSCan.this.mHandler.sendEmptyMessageDelayed(BenzGLSCan.WHAT_SEND_CAN_BT_STATUS_EVT, 2000L);
                            break;
                        default:
                            switch (i2) {
                                case BenzGLSCan.WHAT_CAN_CAR_CONSOLE_EVT /* 4151 */:
                                    BenzGLSCan.this.OnStartActivity();
                                    break;
                                case 4152:
                                    BenzGLSCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                    break;
                                case 4153:
                                    if (BenzGLSCan.this.mLogoType == 190 || BenzGLSCan.this.mLogoType == 191) {
                                        int recordInteger3 = BenzGLSCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_BENZ_ML_CAR_TYPE_YEAR_KEY, 0);
                                        if (recordInteger3 >= 6) {
                                            byte[] bArr5 = {-100, 2, 0, 0};
                                            if (recordInteger3 == 7) {
                                                bArr5[2] = 1;
                                            } else if (recordInteger3 == 8) {
                                                bArr5[2] = 2;
                                            } else if (recordInteger3 == 9) {
                                                bArr5[2] = 3;
                                            } else {
                                                bArr5[2] = 0;
                                            }
                                            BenzGLSCan.this.SendCmdLstToCanbus(bArr5);
                                        } else {
                                            byte[] bArr6 = {-101, 2, 16, 0};
                                            if (recordInteger3 == 1) {
                                                bArr6[2] = 17;
                                            } else if (recordInteger3 == 2) {
                                                bArr6[2] = 18;
                                            } else if (recordInteger3 == 3) {
                                                bArr6[2] = 19;
                                            } else if (recordInteger3 == 4 || recordInteger3 == 5) {
                                                bArr6[2] = 16;
                                            }
                                            BenzGLSCan.this.SendCmdLstToCanbus(bArr6);
                                        }
                                    } else if (BenzGLSCan.this.mLogoType == 292) {
                                        int recordInteger4 = BenzGLSCan.this.mProvider.getRecordInteger("Sys_Landrover_Car_Type_Key", 0);
                                        byte[] bArr7 = {-100, 2, 0, 0};
                                        if (recordInteger4 == 7) {
                                            bArr7[2] = 16;
                                        } else if (recordInteger4 == 8) {
                                            bArr7[2] = 17;
                                        } else if (recordInteger4 == 6 || recordInteger4 == 9 || recordInteger4 == 10 || recordInteger4 == 11) {
                                            bArr7[2] = 18;
                                        } else if (recordInteger4 == 3) {
                                            bArr7[2] = 19;
                                        } else if (recordInteger4 == 4) {
                                            bArr7[2] = 21;
                                        } else if (recordInteger4 == 5) {
                                            bArr7[2] = 22;
                                        } else if (recordInteger4 == 12) {
                                            bArr7[2] = 20;
                                        }
                                        BenzGLSCan.this.SendCmdLstToCanbus(bArr7);
                                    }
                                    BenzGLSCan.this.mHandler.removeMessages(4153);
                                    BenzGLSCan.this.mHandler.sendEmptyMessageDelayed(4153, 3000L);
                                    break;
                            }
                            break;
                    }
                    return;
                }
                byte[] bArr8 = (byte[]) msg.obj;
                if (bArr8 == null) {
                    return;
                }
                BenzGLSCan.this.refreshCarAirInfor(bArr8);
                BenzGLSCan.this.refreshAirUI();
            }
        };
        this.iLeftMode = 0;
        this.iRightMode = 0;
        this.mCurDisplayType = 0;
        this.mAirSupplierID = 3;
        this.mBenzMLCarYear = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BENZ_ML_CAR_TYPE_YEAR_KEY, this.mBenzMLCarYear);
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 20;
        iArr[2] = 40;
        iArr[3] = 60;
        iArr[4] = 80;
        iArr[5] = 100;
        iArr[6] = 120;
        iArr[7] = 140;
        iArr[8] = 159;
        int[] iArr2 = this.iRadarArray_WT;
        iArr2[0] = 0;
        iArr2[1] = 20;
        iArr2[2] = 40;
        iArr2[3] = 60;
        iArr2[4] = 80;
        iArr2[5] = 100;
        iArr2[6] = 120;
        iArr2[7] = 159;
        iArr2[8] = 160;
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_BT_STATUS_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4352, 2000L);
        this.mHandler.sendEmptyMessageDelayed(4103, 500L);
        this.mHandler.sendEmptyMessageDelayed(4153, 500L);
        Log.i(TAG, "***BenzGLSCan****");
    }

    public static byte[] stringToUnicode0(String s) {
        byte[] bArr = new byte[s.length() * 2];
        for (int i = 0; i < s.length(); i++) {
            char cCharAt = s.charAt(i);
            int i2 = i * 2;
            bArr[i2] = (byte) ((cCharAt >> '\b') & 255);
            bArr[i2 + 1] = (byte) (cCharAt & 255);
        }
        return bArr;
    }

    public static byte[] ChartoASCII(String s) {
        char[] charArray = s.toCharArray();
        byte[] bArr = new byte[s.length()];
        for (int i = 0; i < charArray.length; i++) {
            bArr[i] = (byte) charArray[i];
        }
        return bArr;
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
        if (this.mCarType == 292 && (this.mCarYear == 6 || this.mCarYear == 11)) {
            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_benchi_lz, null);
        } else {
            this.mCarAirView = View.inflate(this.mContext, R.layout.activity_air_benz_ml_lz, null);
        }
        return R.layout.activity_air_benz_ml_lz;
    }

    public void SendModeInfo(int iMode) {
        if (this.mCarType == 92 || this.mCarType == 93 || this.mLogoType == 181 || this.mBenzMLCarYear <= 5) {
            return;
        }
        SendMediaInfo(iMode);
        SendRadioInfo(iMode);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendRadioInfo(int iMode) {
        if (this.mCarType == 92 || this.mCarType == 93 || this.mLogoType == 181 || this.mBenzMLCarYear <= 5 || mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            if (radioBand <= 2) {
                int i = radioBand + 1;
                sendMediaSource(1, "FM" + i);
                sendMediaSource(3, "FM" + i);
                String str = String.format("%02d.%02d MHz", Integer.valueOf(mApp.getEvtService().getRadioFreq() / 100), Integer.valueOf(mApp.getEvtService().getRadioFreq() % 100));
                sendMediaInfo(1, str);
                sendMediaInfo(3, str);
                return;
            }
            if (radioBand == 3) {
                sendMediaSource(1, "AM1");
                sendMediaSource(3, "AM1");
            } else {
                sendMediaSource(1, "AM2");
                sendMediaSource(3, "AM2");
            }
            String str2 = String.format("%d KHz", Integer.valueOf(mApp.getEvtService().getRadioFreq()));
            sendMediaInfo(1, str2);
            sendMediaInfo(3, str2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendMediaInfo(int iMode) {
        if (iMode == 40) {
            this.mCurTitleOld = "";
            sendMediaSource(1, "AUX");
            sendMediaSource(3, "AUX");
            return;
        }
        if (iMode == 1) {
            this.mCurTitleOld = "";
            sendMediaSource(1, "Radio");
            sendMediaSource(3, "Radio");
            return;
        }
        if (iMode == 10) {
            sendMediaSource(1, "USB");
            sendMediaSource(3, "USB");
            return;
        }
        if (iMode == 11) {
            sendMediaSource(1, "USB");
            sendMediaSource(3, "USB");
            return;
        }
        if (iMode == 6) {
            this.mCurTitleOld = "";
            sendMediaSource(1, "BT");
            sendMediaSource(3, "BT");
        } else if (iMode == 7) {
            this.mCurTitleOld = "";
            sendMediaSource(1, "A2DP");
            sendMediaSource(3, "A2DP");
        } else if (iMode == 9) {
            this.mCurTitleOld = "";
            sendMediaSource(1, "TV");
            sendMediaSource(3, "TV");
        } else {
            this.mCurTitleOld = "";
            sendMediaSource(1, "Other");
            sendMediaSource(3, "Other");
        }
    }

    public void SendVolInfo() {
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

    public void SendPhoneInfo() {
        byte[] bArr = {-59, 1, 0};
        int i = 0;
        if (mApp != null && mApp.getEvtService() != null) {
            try {
                int i2 = mApp.getEvtService().GetBTStatus() == 4 ? 1 : 0;
                try {
                    if (mApp.getEvtService().GetBTStatus() == 5 || mApp.getEvtService().GetBTStatus() == 6) {
                        i = 1;
                    } else if (mApp.getEvtService().GetBTStatus() == 3) {
                        i = 2;
                    }
                } catch (RemoteException e) {
                    e = e;
                    i = i2;
                    e.printStackTrace();
                }
            } catch (RemoteException e2) {
                e = e2;
            }
        }
        bArr[2] = (byte) i;
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.szchoiceway.eventservice.navmode");
        intentFilter.addAction(ACTION_GPS_DATA_EVENT);
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction(EventUtils.ACTION_GPS_LOCATION_INFOR);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
        intentFilter.addAction(EventUtils.MCU_KEY_INFOR_ACTION);
        intentFilter.addAction("com.szchoiceway.ACTION_VOICE_CTRL");
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    protected void startReceiveThread() {
        this.mbExitRecThread = false;
    }

    public void stopReceiveThread() {
        this.mbExitRecThread = true;
    }

    void sendVWAirKey(int key) {
        Log.i(TAG, "send AirKey key: " + key);
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.VW_KEY_DATA, key);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static String strToUnicode(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            sb.append("\\u" + Integer.toHexString(str.charAt(i)));
        }
        return sb.toString();
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendMediaInfoToCan() {
        if (this.mCarType == 92 || this.mCarType == 93 || this.mLogoType == 181 || this.mBenzMLCarYear <= 5) {
            return;
        }
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            int validMode = mApp.getEvtService().getValidMode();
            if (validMode == 11 || validMode == 10) {
                int validCurTrack = mApp.getEvtService().getValidCurTrack() + 1;
                String validModeTitleAllInfor = mApp.getEvtService().getValidModeTitleAllInfor();
                if (validModeTitleAllInfor == null) {
                    validModeTitleAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                if (validModeTitleAllInfor.equals(this.mCurTitleOld)) {
                    return;
                }
                this.mCurTitleOld = validModeTitleAllInfor;
                sendMediaInfo(1, "Track " + validCurTrack);
                sendMediaInfo(3, validModeTitleAllInfor);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendVolInfoToCan() {
        if (this.mCarType == 92 || this.mCarType == 93 || this.mCarType == 181) {
            return;
        }
        SendVolInfo();
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendModeInfoToCan() {
        if (this.mCarType == 92 || this.mCarType == 93) {
            return;
        }
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            this.miValidMode = mApp.getEvtService().getValidMode();
            Log.i(TAG, "****iValidMode**** == " + this.miValidMode);
            if (this.miValidMode == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue()) {
                SendCmdLstToCanbus(new byte[]{-15, 1, 96});
            }
            SendModeInfo(this.miValidMode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void onLocalChange() {
        this.mHandler.sendEmptyMessage(4101);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleMCUButtonKeyEvent(int iKey, int ikeyState) {
        Log.i(TAG, "iKey ikeyState = " + iKey + " | " + ikeyState);
        if ((ikeyState == 1 || ikeyState == 2) && SystemClock.elapsedRealtime() - mCurTick > 130) {
            mCurTick = SystemClock.elapsedRealtime();
            if (iKey == 2) {
                this.iHostBtnKey = 32;
            } else if (iKey == 3) {
                this.iHostBtnKey = 33;
            } else if (iKey == 4) {
                this.iHostBtnKey = 21;
            } else if (iKey == 1) {
                if (ikeyState == 2) {
                    this.bPower = true;
                    this.iHostBtnKey = 29;
                } else {
                    this.bPower = false;
                    this.iHostBtnKey = 0;
                }
                if (this.bPowerWakeUp) {
                    this.bPowerWakeUp = false;
                    this.iHostBtnKey = 29;
                }
            }
            if (ikeyState == 1) {
                sendBenchiCarKey(this.iHostBtnKey, (byte) 1);
                this.mHandler.removeMessages(4160);
                this.mHandler.sendEmptyMessageDelayed(4160, 80L);
            }
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleMCUKeyEvent(int key) {
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= 25) {
            byte[] bArr = {114, 0, 0};
            bArr[1] = (byte) intent.getIntExtra(EventUtils.MCU_KEY_VALUE, 0);
            OnHandleCanMcuKeyCmd(bArr);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void paraseAirDataFromBroadcast(byte[] bydata) {
        byte[] byteArrayExtra = new Intent().getByteArrayExtra(EventUtils.CAR_AIR_DATA);
        if (byteArrayExtra != null) {
            Log.i(TAG, "onReceive CANBUS_AIR:" + EventUtils.bytesToHexString(byteArrayExtra));
            this.mHandler.sendMessage(this.mHandler.obtainMessage(WHAT_AIR_DATA_LZ, byteArrayExtra));
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleBTStateEvent() {
        if (this.mBTConnectOldState != this.mBTConnectState) {
            this.mBTConnectOldState = this.mBTConnectState;
            SendBTDataToCan();
        }
    }

    public void SendBTDataToCan() {
        if (this.mCarType == 92 || this.mCarType == 93) {
            return;
        }
        Log.i(TAG, "ConTract num mStrTelNum len = " + this.mStrTelNum.length());
        if (this.mBTConnectState == 4) {
            this.mStrTelNum = "Tell " + this.mStrTelNum;
        } else if (this.mBTConnectState == 5) {
            this.mStrTelNum = "Call " + this.mStrTelNum;
        } else if (this.mBTConnectState == 6) {
            this.mStrTelNum = "Called " + this.mStrTelNum;
        } else if (this.mBTConnectState == 3) {
            this.mStrTelNum = "BT Conencted";
        } else {
            this.mStrTelNum = "BT Ready";
        }
        byte[] bArrChartoASCII = ChartoASCII(this.mStrTelNum);
        byte[] bArr = new byte[bArrChartoASCII.length + 3];
        bArr[0] = 123;
        bArr[1] = (byte) (bArrChartoASCII.length + 1);
        bArr[2] = 1;
        if (bArrChartoASCII != null) {
            ArrayCopyUtil.arraycopy(bArrChartoASCII, 0, bArr, 3, bArrChartoASCII.length);
            SendCmdLstToCanbus(bArr);
        }
        byte[] bytes = null;
        try {
            bytes = this.mStrTelNum.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        byte[] bArr2 = new byte[bytes.length + 3];
        bArr2[0] = 123;
        bArr2[1] = (byte) (bytes.length + 1);
        bArr2[2] = 3;
        if (bytes != null) {
            Log.i(TAG, "ConTract num data len = " + bytes.length);
            ArrayCopyUtil.arraycopy(bytes, 0, bArr2, 3, bytes.length);
            SendCmdLstToCanbus(bArr2);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleBTPhoneNumEvent(String phoneNum) {
        Log.i(TAG, "handleBTPhoneNumEvent phoneNum = " + phoneNum);
        this.mStrTelNum = phoneNum;
        SendBTDataToCan();
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(BenzGLSCan.ACTION_GPS_DATA_EVENT)) {
                intent.getFloatExtra("GpsAlt", 0.0f);
                float floatExtra = intent.getFloatExtra("Gpsbear", 0.0f);
                if (((float) BenzGLSCan.this.GpsbearOld) != floatExtra) {
                    BenzGLSCan.this.GpsbearOld = floatExtra;
                    byte[] bArr = {126, 4, 0, 0, 0, 0};
                    if (floatExtra == 0.0f || floatExtra == 360.0f) {
                        bArr[3] = 0;
                    } else if (floatExtra > 0.0f && floatExtra < 90.0f) {
                        bArr[3] = 1;
                    } else if (floatExtra == 90.0f) {
                        bArr[3] = 2;
                    } else if (floatExtra > 90.0f && floatExtra < 180.0f) {
                        bArr[3] = 3;
                    } else if (floatExtra == 180.0f) {
                        bArr[3] = 4;
                    } else if (floatExtra > 180.0f && floatExtra < 270.0f) {
                        bArr[3] = 5;
                    } else if (floatExtra == 270.0f) {
                        bArr[3] = 6;
                    } else if (floatExtra > 270.0f && floatExtra < 360.0f) {
                        bArr[3] = 7;
                    }
                    BenzGLSCan.this.SendCmdLstToCanbus(bArr);
                    return;
                }
                return;
            }
            if (action.equals("android.intent.action.TIME_TICK")) {
                Log.i(BenzGLSCan.TAG, "onReceive Intent.ACTION_TIME_TICK");
                return;
            }
            if (action.equals("android.intent.action.TIME_SET")) {
                Log.i(BenzGLSCan.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
                if (BenzGLSCan.this.mFirstSetTime) {
                    BenzGLSCan.this.mFirstSetTime = false;
                    return;
                } else {
                    BenzGLSCan.this.sendSysRTCTimerToCan2();
                    return;
                }
            }
            if (action.equals(EventUtils.ACTION_GPS_LOCATION_INFOR)) {
                intent.getDoubleExtra("GPS_ALTITUDE", 0.0d);
                double doubleExtra = intent.getDoubleExtra("GPS_DEGREE", 0.0d);
                if (BenzGLSCan.this.GpsbearOld != doubleExtra) {
                    BenzGLSCan.this.GpsbearOld = doubleExtra;
                    byte[] bArr2 = {126, 4, 0, 0, 0, 0};
                    if (doubleExtra == 0.0d || doubleExtra == 360.0d) {
                        bArr2[3] = 0;
                    } else if (doubleExtra > 0.0d && doubleExtra < 90.0d) {
                        bArr2[3] = 1;
                    } else if (doubleExtra == 90.0d) {
                        bArr2[3] = 2;
                    } else if (doubleExtra > 90.0d && doubleExtra < 180.0d) {
                        bArr2[3] = 3;
                    } else if (doubleExtra == 180.0d) {
                        bArr2[3] = 4;
                    } else if (doubleExtra > 180.0d && doubleExtra < 270.0d) {
                        bArr2[3] = 5;
                    } else if (doubleExtra == 270.0d) {
                        bArr2[3] = 6;
                    } else if (doubleExtra > 270.0d && doubleExtra < 360.0d) {
                        bArr2[3] = 7;
                    }
                    BenzGLSCan.this.SendCmdLstToCanbus(bArr2);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                BenzGLSCan.this.mX = intent.getIntExtra("xx", 0);
                BenzGLSCan.this.mY = intent.getIntExtra("yy", 0);
                BenzGLSCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                BenzGLSCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                BenzGLSCan.this.downUpState = intent.getIntExtra("State", 0);
                BenzGLSCan benzGLSCan = BenzGLSCan.this;
                benzGLSCan.mXpos = (int) (((((double) benzGLSCan.mX) * 1.0d) / ((double) BenzGLSCan.this.mScreenWidth)) * 800.0d);
                BenzGLSCan benzGLSCan2 = BenzGLSCan.this;
                benzGLSCan2.mYpos = (int) (((((double) benzGLSCan2.mY) * 1.0d) / ((double) BenzGLSCan.this.mScreenHeight)) * 480.0d);
                BenzGLSCan benzGLSCan3 = BenzGLSCan.this;
                benzGLSCan3.sendTouchPos(benzGLSCan3.mXpos, BenzGLSCan.this.mYpos, BenzGLSCan.this.downUpState);
                return;
            }
            if (action.equals("com.szchoiceway.ACTION_VOICE_CTRL")) {
                try {
                    BenzGLSCan.this.startVoiceCtrl(intent);
                } catch (Exception unused) {
                }
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.BenzGLSCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    BenzGLSCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.BenzGLSCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                BenzGLSCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            BenzGLSCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(BenzGLSCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 2) {
                                OnHandleCanKeyCmd_WT(bydata);
                                return;
                            }
                            if (b == 3) {
                                OnHandleCanBasicStatusCmd_WT(bydata);
                                return;
                            }
                            if (b == 4) {
                                OnHandleCanWheelTrackCmd_WT(bydata);
                                return;
                            }
                            if (b == 5) {
                                OnHandleCanBackRadarInfoCmd_WT(bydata);
                                return;
                            }
                            if (b == 6) {
                                OnHandleCanCarSpeedInfoCmd_WT(bydata);
                                return;
                            }
                            if (b == 8) {
                                OnHandleCanCarEngineSpeedCmd_WT(bydata);
                                return;
                            }
                            if (b == 9) {
                                OnHandleCanAirBenchiCmd(bydata);
                                return;
                            }
                            if (b == 13) {
                                OnHandleCanCarInfoBenzCmd(bydata);
                                return;
                            }
                            if (b == 15) {
                                OnHandleCanCarSeatInfoCmd(bydata);
                                return;
                            }
                            if (b == 30) {
                                OnHandleCanBackRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 36) {
                                OnHandleCanBasicStatusCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 50) {
                                OnHandleCanCarSswtCmd(bydata);
                                return;
                            }
                            if (b == 65) {
                                OnHandleCanSswtRadarCmd(bydata);
                                return;
                            }
                            if (b == 80) {
                                OnHandleCanTimeInfoCmd(bydata);
                                return;
                            }
                            if (b != 96) {
                                switch (b) {
                                    case 17:
                                        OnHandleCanBasicSswtCmd(bydata);
                                        break;
                                    case 18:
                                        OnHandleCanCarMediaCmd(bydata);
                                        break;
                                    case 19:
                                        OnHandleCanRecRadioInfoCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 103:
                                                OnHandleCanTurnLightCmd(bydata);
                                                break;
                                            case 104:
                                                OnHandleCanEngineSpeedCmd(bydata);
                                                break;
                                            case 105:
                                                OnHandleCanAirCmd(bydata);
                                                break;
                                            case 106:
                                                OnHandleCanCarSpeedInfoCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanLandroverDisplayInfoCmd(bydata);
                        }

                        public void OnHandleCanLandroverDisplayInfoCmd(byte[] bydata) {
                            Intent intent = new Intent(EventUtils.CAR_CAN_LANDROVER_DISPLAY_INFO);
                            intent.putExtra(EventUtils.CAR_CAN_LANDROVER_DISPLAY_DATA, bydata);
                            BenzGLSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSeatInfoCmd(byte[] bydata) {
                            Log.i(BenzGLSCan.TAG, "OnHandleCanCarSeatInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 9) {
                                return;
                            }
                            BenzGLSCan.mCarSeatStruct.m_iMassageDriver = bydata[3] & 15;
                            BenzGLSCan.mCarSeatStruct.m_iBottomDriver = (bydata[4] & 240) >> 4;
                            BenzGLSCan.mCarSeatStruct.m_iMiddleDriver = bydata[4] & 15;
                            BenzGLSCan.mCarSeatStruct.m_iBackrestDriver = (bydata[5] & 240) >> 4;
                            BenzGLSCan.mCarSeatStruct.m_iSeatCushionDriver = bydata[5] & 15;
                            BenzGLSCan.mCarSeatStruct.m_iMassagePassenger = bydata[6] & 15;
                            BenzGLSCan.mCarSeatStruct.m_iBottomPassenger = (bydata[7] & 240) >> 4;
                            BenzGLSCan.mCarSeatStruct.m_iMiddlePassenger = bydata[7] & 15;
                            BenzGLSCan.mCarSeatStruct.m_iBackrestPassenger = (bydata[8] & 240) >> 4;
                            BenzGLSCan.mCarSeatStruct.m_iSeatCushionPassenger = bydata[8] & 15;
                            if (bydata.length > 12) {
                                BenzGLSCan.mCarSeatStruct.m_iShoulderDriver = bydata[9] & 15;
                                BenzGLSCan.mCarSeatStruct.m_iSeatSideDriver = (bydata[9] & 240) >> 4;
                                BenzGLSCan.mCarSeatStruct.m_iDynamicSeatDriver = bydata[10] & 15;
                                BenzGLSCan.mCarSeatStruct.m_iAverageDriver = (bydata[10] & 240) >> 4;
                                BenzGLSCan.mCarSeatStruct.m_iShoulderPassenger = bydata[11] & 15;
                                BenzGLSCan.mCarSeatStruct.m_iSeatSidePassenger = (bydata[11] & 240) >> 4;
                                BenzGLSCan.mCarSeatStruct.m_iDynamicSeatPassenger = bydata[12] & 15;
                                BenzGLSCan.mCarSeatStruct.m_iAveragePassenger = (bydata[12] & 240) >> 4;
                            }
                            BenzGLSCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanSswtRadarCmd(byte[] bydata) {
                            Log.i(BenzGLSCan.TAG, "OnHandleCanSswtRadarCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[6] > 0 && bydata[6] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[6]];
                            } else if (bydata[6] == -1) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) BenzGLSCan.this.iRadarArray_WT[8];
                                Log.i(BenzGLSCan.TAG, "OnHandleCanSswtRadarCmdtrue");
                            }
                            if (bydata[6] == -1) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) BenzGLSCan.this.iRadarArray_WT[8];
                                Log.i(BenzGLSCan.TAG, "OnHandleCanSswtRadarCmdtruefale");
                            }
                            if (bydata[8] >= 0 && bydata[8] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[8]];
                            } else if (bydata[8] == -1) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) BenzGLSCan.this.iRadarArray_WT[8];
                            }
                            if (bydata[2] > 0 && bydata[2] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[2]];
                            } else if (bydata[3] == -1) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) BenzGLSCan.this.iRadarArray_WT[8];
                            }
                            if (bydata[4] > 0 && bydata[4] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[4]];
                            } else if (bydata[4] == -1) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) BenzGLSCan.this.iRadarArray_WT[8];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                Log.i(BenzGLSCan.TAG, "OnHandleCanSswtRadarCmd: " + BaseCanNew.mApp.getEvtService().IsBackCarConneted());
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(BenzGLSCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    Log.i(BenzGLSCan.TAG, "OnHandleCanSswtRadarCmdwwwwwww" + EventUtils.bytesToHexString(bArr));
                                }
                            } catch (RemoteException e2) {
                                e2.printStackTrace();
                            }
                        }

                        public void OnHandleCanSswtVersionCmd(byte[] bydata) {
                            Log.i(BenzGLSCan.TAG, "OnHandleCanSswtVersionCmd: " + EventUtils.bytesToHexString(bydata));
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

                        public void OnHandleCanCarSswtCmd(byte[] bydata) {
                            Log.i(BenzGLSCan.TAG, "OnHandleCanCarSswtCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[4] & 255) == 1) {
                                switch (bydata[3] & 255) {
                                    case 1:
                                        BenzGLSCan.this.sendLZLandRoverAirkey(12);
                                        break;
                                    case 2:
                                        BenzGLSCan.this.sendLZLandRoverAirkey(10);
                                        break;
                                    case 3:
                                        BenzGLSCan.this.sendLZLandRoverAirkey(8);
                                        break;
                                    case 4:
                                        BenzGLSCan.this.sendLZLandRoverAirkey(11);
                                        break;
                                    case 5:
                                        BenzGLSCan.this.sendLZLandRoverAirkey(1);
                                        break;
                                    case 6:
                                        BenzGLSCan.this.sendLZLandRoverAirkey(2);
                                        break;
                                }
                            }
                            if ((bydata[4] & 255) == 0) {
                                switch (bydata[3] & 255) {
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                        BenzGLSCan.this.sendLZLandRoverAirkey(0);
                                        break;
                                }
                            }
                        }

                        public void OnHandleCanBasicSswtCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(BenzGLSCan.TAG, "OnHandleCanBasicSswtCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[5] == 1) {
                                if (bydata[4] == 0) {
                                    BaseCanNew.g_byKeyVal = 0;
                                } else if (bydata[4] == 1) {
                                    BaseCanNew.g_byKeyVal = 18;
                                } else if (bydata[4] == 2) {
                                    BaseCanNew.g_byKeyVal = 19;
                                } else if (bydata[4] == 3) {
                                    BaseCanNew.g_byKeyVal = 17;
                                } else if (bydata[4] == 4) {
                                    BaseCanNew.g_byKeyVal = 55;
                                } else if (bydata[4] == 5) {
                                    BaseCanNew.g_byKeyVal = 23;
                                } else if (bydata[4] == 6) {
                                    BaseCanNew.g_byKeyVal = 22;
                                } else if (bydata[4] != 8 && bydata[4] != 9) {
                                    if (bydata[4] == 16) {
                                        BaseCanNew.g_byKeyVal = 9;
                                    } else if (bydata[4] == 15) {
                                        BaseCanNew.g_byKeyVal = 6;
                                    }
                                }
                            }
                            if (BaseCanNew.g_byKeyVal != 0) {
                                Log.i(BenzGLSCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                                if (BaseCanNew.mApp != null) {
                                    BenzGLSCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                }
                                BaseCanNew.g_byKeyVal = 0;
                            }
                            BaseCanNew.m_iWheelTrackData = (bydata[9] & 255) | ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            Log.i(BenzGLSCan.TAG, "WheelTrackTmp: " + i);
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCanNew.BIT_ON((SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData) / 14, 7);
                                Log.i(BenzGLSCan.TAG, "OnHandleCanBasicSswtCmdsss:1 " + iBIT_ON);
                            } else {
                                iBIT_ON = i / 14;
                                Log.i(BenzGLSCan.TAG, "OnHandleCanBasicSswtCmdsss:2 " + iBIT_ON);
                            }
                            if (BaseCanNew.mApp != null) {
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanCarMediaCmd(byte[] bydata) {
                            Log.i(BenzGLSCan.TAG, "OnHandleCanCarMediaCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 6) {
                                return;
                            }
                            int i = bydata[3] & 15;
                            switch (i) {
                                case 0:
                                    BenzGLSCan.this.songTitle = "OFF";
                                    if (BenzGLSCan.this.mProvider != null) {
                                        BenzGLSCan.this.mProvider.updateRecord(SysProviderOpt.SET_CAN_BENZ_ML_POWER_KEY, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                    }
                                    break;
                                case 1:
                                    BenzGLSCan.this.songTitle = "FM";
                                    if (BenzGLSCan.this.mProvider != null) {
                                        BenzGLSCan.this.mProvider.updateRecord(SysProviderOpt.SET_CAN_BENZ_ML_POWER_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                    }
                                    break;
                                case 2:
                                    BenzGLSCan.this.songTitle = "AM";
                                    if (BenzGLSCan.this.mProvider != null) {
                                        BenzGLSCan.this.mProvider.updateRecord(SysProviderOpt.SET_CAN_BENZ_ML_POWER_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                    }
                                    break;
                                case 3:
                                    BenzGLSCan.this.songTitle = "CD";
                                    if (BenzGLSCan.this.mProvider != null) {
                                        BenzGLSCan.this.mProvider.updateRecord(SysProviderOpt.SET_CAN_NOT_FM_MODE_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                        BenzGLSCan.this.mProvider.updateRecord(SysProviderOpt.SET_CAN_BENZ_ML_POWER_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                    }
                                    break;
                                case 4:
                                    BenzGLSCan.this.songTitle = "A2DP";
                                    if (BenzGLSCan.this.mProvider != null) {
                                        BenzGLSCan.this.mProvider.updateRecord(SysProviderOpt.SET_CAN_NOT_FM_MODE_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                        BenzGLSCan.this.mProvider.updateRecord(SysProviderOpt.SET_CAN_BENZ_ML_POWER_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                    }
                                    if (BenzGLSCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(BenzGLSCan.this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                                    }
                                    break;
                                case 5:
                                    BenzGLSCan.this.songTitle = "USB";
                                    if (BenzGLSCan.this.mProvider != null) {
                                        BenzGLSCan.this.mProvider.updateRecord(SysProviderOpt.SET_CAN_NOT_FM_MODE_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                        BenzGLSCan.this.mProvider.updateRecord(SysProviderOpt.SET_CAN_BENZ_ML_POWER_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                    }
                                    if (BenzGLSCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(BenzGLSCan.this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                                    }
                                    break;
                                case 6:
                                    BenzGLSCan.this.songTitle = "AUX";
                                    if (BenzGLSCan.this.mProvider != null) {
                                        BenzGLSCan.this.mProvider.updateRecord(SysProviderOpt.SET_CAN_NOT_FM_MODE_KEY, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                        BenzGLSCan.this.mProvider.updateRecord(SysProviderOpt.SET_CAN_BENZ_ML_POWER_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                    }
                                    break;
                                default:
                                    BenzGLSCan.this.songTitle = "OFF";
                                    if (BenzGLSCan.this.mProvider != null) {
                                        BenzGLSCan.this.mProvider.updateRecord(SysProviderOpt.SET_CAN_NOT_FM_MODE_KEY, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                        BenzGLSCan.this.mProvider.updateRecord(SysProviderOpt.SET_CAN_BENZ_ML_POWER_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                    }
                                    break;
                            }
                            BenzGLSCan.this.m_iPlayOldMode = i;
                            BenzGLSCan.this.strOtherInfor = "";
                            try {
                                if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                                    if (BaseCanNew.mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue()) {
                                        BaseCanNew.mApp.getEvtService().setValidModeInfor(BenzGLSCan.this.songTitle, BenzGLSCan.this.strOtherInfor, true);
                                    } else {
                                        BenzGLSCan.this.songTitle = "";
                                        BenzGLSCan.this.strOtherInfor = "";
                                    }
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                            byte b = bydata[4];
                            int i2 = (bydata[4] & 12) >> 2;
                            if (i2 == 1) {
                                if (!BenzGLSCan.bBTCALLStatus) {
                                    List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) BenzGLSCan.this.mContext.getSystemService("activity")).getRunningTasks(1);
                                    if (runningTasks != null && runningTasks.size() > 0) {
                                        ComponentName componentName = runningTasks.get(0).topActivity;
                                        BenzGLSCan.this.mTopPackageName = componentName.getPackageName();
                                        BenzGLSCan.this.mTopClassName = componentName.getClassName();
                                    }
                                    Log.i(BenzGLSCan.TAG, "mTopPackageName = " + BenzGLSCan.this.mTopPackageName);
                                    Log.i(BenzGLSCan.TAG, "mTopClassName = " + BenzGLSCan.this.mTopClassName);
                                }
                                boolean unused = BenzGLSCan.bBTCALLStatus = true;
                                if (BenzGLSCan.this.mProvider != null) {
                                    BenzGLSCan.this.mProvider.updateRecord(SysProviderOpt.SET_CAN_NOT_FM_MODE_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                }
                                EventUtils.startActivityIfNotRuning(BenzGLSCan.this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                            }
                            if (i2 == 0) {
                                if (BenzGLSCan.bBTCALLStatus && BenzGLSCan.this.mTopPackageName != null && BenzGLSCan.this.mTopClassName != null && BenzGLSCan.this.mTopPackageName.length() > 0 && BenzGLSCan.this.mTopClassName.length() > 0) {
                                    EventUtils.startActivityIfNotRuning(BenzGLSCan.this.mContext, BenzGLSCan.this.mTopPackageName, BenzGLSCan.this.mTopClassName);
                                }
                                BenzGLSCan.this.mTopPackageName = "";
                                BenzGLSCan.this.mTopClassName = "";
                                boolean unused2 = BenzGLSCan.bBTCALLStatus = false;
                            }
                        }

                        public void OnHandleCanRecRadioInfoCmd(byte[] bydata) {
                            Log.i(BenzGLSCan.TAG, "OnHandleCanRecRadioInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length >= 7 && BenzGLSCan.this.mLogoType == 181) {
                                int i = bydata[3] & 255;
                                byte b = bydata[4];
                                int i2 = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                                if (i != 0 || EventUtils.checkClassNameActisRuning(BenzGLSCan.this.mContext, "com.android.atslcarconsole.MainActivity")) {
                                    return;
                                }
                                Log.i(BenzGLSCan.TAG, "iCurFreq = " + i2);
                                Log.i(BenzGLSCan.TAG, "iCurFreq iCurFreqOld = " + BenzGLSCan.iCurFreqOld);
                                if (BenzGLSCan.iCurFreqOld != i2) {
                                    int unused = BenzGLSCan.iCurFreqOld = i2;
                                    if (BaseCanNew.mApp == null || BaseCanNew.mApp.getProvider() == null) {
                                        return;
                                    }
                                    int recordInteger = BaseCanNew.mApp.getProvider().getRecordInteger(SysProviderOpt.SYS_FM_CURFREQ_KEY, 875);
                                    int recordInteger2 = BaseCanNew.mApp.getProvider().getRecordInteger(SysProviderOpt.SYS_RECFM_FREQ_KEY, 875);
                                    Log.i(BenzGLSCan.TAG, "iCurFreq mFMCurFreq = " + recordInteger);
                                    Log.i(BenzGLSCan.TAG, "iCurFreq mRecFMFreq = " + recordInteger2);
                                    if (recordInteger == i2 && recordInteger == recordInteger2) {
                                        return;
                                    }
                                    try {
                                        if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                            return;
                                        }
                                        int validMode = BaseCanNew.mApp.getEvtService().getValidMode();
                                        Log.i(BenzGLSCan.TAG, "iCurFreq ****iValidMode**** == " + validMode);
                                        if (validMode != EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue()) {
                                            BenzGLSCan.this.sendMcuToFMData(i2);
                                            BaseCanNew.mApp.getProvider().updateRecord(SysProviderOpt.SYS_RECFM_FREQ_KEY, i2 + "");
                                        }
                                    } catch (RemoteException e) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                        }

                        public void OnHandleCanKeyCmd_WT(byte[] bydata) {
                            int validMode;
                            int validMode2;
                            Log.i(BenzGLSCan.TAG, "OnHandleCanKeyCmd_WT: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(BenzGLSCan.TAG, "iCanCar_button WT == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCanNew.receive_can_key_time = 0;
                                if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCanNew.iCanCar_button <= 255) {
                                        if (BaseCanNew.iCanCar_button == 1) {
                                            if (BenzGLSCan.this.mBenzMLCarYear >= 6 && (BenzGLSCan.this.mLogoType == 190 || BenzGLSCan.this.mLogoType == 191)) {
                                                BaseCanNew.g_byKeyVal = 18;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 0;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 2) {
                                            if (BenzGLSCan.this.mBenzMLCarYear >= 6 && (BenzGLSCan.this.mLogoType == 190 || BenzGLSCan.this.mLogoType == 191)) {
                                                BaseCanNew.g_byKeyVal = 19;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 0;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 3) {
                                            if (BenzGLSCan.this.mBenzMLCarYear >= 6 && (BenzGLSCan.this.mLogoType == 190 || BenzGLSCan.this.mLogoType == 191)) {
                                                BaseCanNew.g_byKeyVal = 17;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 0;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            if (BenzGLSCan.this.mLogoType != 181) {
                                                if (SystemClock.elapsedRealtime() - BenzGLSCan.mCurTick > 500) {
                                                    BaseCanNew.g_byKeyVal = 116;
                                                }
                                                long unused = BenzGLSCan.mCurTick = SystemClock.elapsedRealtime();
                                            } else {
                                                BaseCanNew.g_byKeyVal = 0;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            if (BenzGLSCan.this.mCarType != 292) {
                                                if (BenzGLSCan.bBTCALLStatus) {
                                                    BaseCanNew.g_byKeyVal = 0;
                                                } else {
                                                    BaseCanNew.g_byKeyVal = 23;
                                                }
                                            } else {
                                                try {
                                                    if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                                                        if (BaseCanNew.mApp.getEvtService().GetBTStatus() < 3) {
                                                            EventUtils.startActivityIfNotRuning(BenzGLSCan.this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                                                        } else {
                                                            BaseCanNew.g_byKeyVal = 23;
                                                        }
                                                    }
                                                } catch (RemoteException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            if (BenzGLSCan.this.mCarType == 292 && (BenzGLSCan.this.mCarYear == 6 || BenzGLSCan.this.mCarYear == 11)) {
                                                EventUtils.startActivityIfNotRuning(BenzGLSCan.this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                                            } else {
                                                BaseCanNew.g_byKeyVal = 16;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 11) {
                                            if (EventUtils.checkClassNameActisRuning(BaseCanNew.mApp.getApplicationContext(), "com.android.atslcarconsole.MainActivity")) {
                                                BaseCanNew.g_byKeyVal = 0;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 85;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 12) {
                                            if (BenzGLSCan.this.mBenzMLCarYear >= 6 && (BenzGLSCan.this.mLogoType == 190 || BenzGLSCan.this.mLogoType == 191)) {
                                                BaseCanNew.g_byKeyVal = 6;
                                            } else {
                                                Intent intent = new Intent(EventUtils.ZXW_ORIGINAL_MCU_KEY_FOCUS_MOVE_EVT);
                                                intent.putExtra(EventUtils.ZXW_ORIGINAL_MCU_KEY_FOCUS_MOVE_DATA, 5);
                                                BenzGLSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                                BaseCanNew.g_byKeyVal = 0;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 13 || BaseCanNew.iCanCar_button == 19 || BaseCanNew.iCanCar_button == 27 || BaseCanNew.iCanCar_button == 33) {
                                            if (BenzGLSCan.this.mBenzMLCarYear >= 6 && (BenzGLSCan.this.mLogoType == 190 || BenzGLSCan.this.mLogoType == 191)) {
                                                try {
                                                    validMode = (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) ? 0 : BaseCanNew.mApp.getEvtService().getValidMode();
                                                } catch (RemoteException e2) {
                                                    e2.printStackTrace();
                                                }
                                                Log.i(BenzGLSCan.TAG, "cmdkey  ****iValidMode PREV**** == " + validMode);
                                                if (validMode == EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                                                    BaseCanNew.g_byKeyVal = 8;
                                                } else {
                                                    BaseCanNew.g_byKeyVal = 3;
                                                }
                                            } else {
                                                Intent intent2 = new Intent(EventUtils.ZXW_ORIGINAL_MCU_KEY_FOCUS_MOVE_EVT);
                                                intent2.putExtra(EventUtils.ZXW_ORIGINAL_MCU_KEY_FOCUS_MOVE_DATA, 1);
                                                BenzGLSCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                                BaseCanNew.g_byKeyVal = 0;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 14 || BaseCanNew.iCanCar_button == 20 || BaseCanNew.iCanCar_button == 26 || BaseCanNew.iCanCar_button == 34) {
                                            if (BenzGLSCan.this.mBenzMLCarYear >= 6 && (BenzGLSCan.this.mLogoType == 190 || BenzGLSCan.this.mLogoType == 191)) {
                                                try {
                                                    validMode2 = (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) ? 0 : BaseCanNew.mApp.getEvtService().getValidMode();
                                                } catch (RemoteException e3) {
                                                    e3.printStackTrace();
                                                }
                                                Log.i(BenzGLSCan.TAG, "cmdkey  ****iValidMode NEXT**** == " + validMode2);
                                                if (validMode2 == EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                                                    BaseCanNew.g_byKeyVal = 7;
                                                } else {
                                                    BaseCanNew.g_byKeyVal = 2;
                                                }
                                            } else {
                                                Intent intent3 = new Intent(EventUtils.ZXW_ORIGINAL_MCU_KEY_FOCUS_MOVE_EVT);
                                                intent3.putExtra(EventUtils.ZXW_ORIGINAL_MCU_KEY_FOCUS_MOVE_DATA, 2);
                                                BenzGLSCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                                BaseCanNew.g_byKeyVal = 0;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 15 || BaseCanNew.iCanCar_button == 29) {
                                            if (BenzGLSCan.this.mBenzMLCarYear >= 6 && (BenzGLSCan.this.mLogoType == 190 || BenzGLSCan.this.mLogoType == 191)) {
                                                BaseCanNew.g_byKeyVal = 9;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 0;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 16) {
                                            if (BenzGLSCan.this.mBenzMLCarYear >= 6 && (BenzGLSCan.this.mLogoType == 190 || BenzGLSCan.this.mLogoType == 191)) {
                                                BaseCanNew.g_byKeyVal = EventUtils.CARTYPE_TOYOTA_ALPHA_HI;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 0;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 17 || BaseCanNew.iCanCar_button == 30) {
                                            if (BenzGLSCan.this.mBenzMLCarYear >= 6 && (BenzGLSCan.this.mLogoType == 190 || BenzGLSCan.this.mLogoType == 191)) {
                                                BaseCanNew.g_byKeyVal = 23;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 0;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 28) {
                                            if (BenzGLSCan.this.mBenzMLCarYear >= 6 && (BenzGLSCan.this.mLogoType == 190 || BenzGLSCan.this.mLogoType == 191)) {
                                                BaseCanNew.g_byKeyVal = 242;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 0;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 31) {
                                            if (BenzGLSCan.this.mBenzMLCarYear >= 6 && (BenzGLSCan.this.mLogoType == 190 || BenzGLSCan.this.mLogoType == 191)) {
                                                BaseCanNew.g_byKeyVal = 55;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 0;
                                            }
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCanNew.receive_can_key_time++;
                                if (BaseCanNew.iCanCar_button == 11) {
                                    if (BaseCanNew.receive_can_key_time == 2) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 9;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 18;
                                } else if (BaseCanNew.iCanCar_button == 2) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 19;
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(BenzGLSCan.TAG, "Can key Num WT== " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                BenzGLSCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(BenzGLSCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 21) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 22) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 82) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 83) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 90) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 135) {
                                            BaseCanNew.g_byKeyVal = 1;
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
                                        BenzGLSCan.this.SendAvmMode(1);
                                    } else if (BaseCanNew.receive_can_key_time == 30) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BenzGLSCan.this.SendAvmMode(2);
                                    }
                                } else if (BaseCanNew.iCanCar_button == 3) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 8;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 4) {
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
                            Log.i(BenzGLSCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                BenzGLSCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(BenzGLSCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 16) {
                                return;
                            }
                            boolean z = false;
                            if ((bydata[3] & 128) > 0) {
                                BenzGLSCan.this.mCarAirState.bAirOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                BenzGLSCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                BenzGLSCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((16 & bydata[3]) > 0) {
                                BenzGLSCan.this.mCarAirState.bRearOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                BenzGLSCan.this.mCarAirState.bDualOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                BenzGLSCan.this.mCarAirState.bAcOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                BenzGLSCan.this.mCarAirState.bAutoOn2 = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bAutoOn2 = false;
                            }
                            BenzGLSCan.this.mCarAirState.bFunDirectHead = false;
                            BenzGLSCan.this.mCarAirState.bFunDirectLevel = false;
                            BenzGLSCan.this.mCarAirState.bFunDirectFoot = false;
                            switch ((bydata[4] >> 4) & 15) {
                                case 0:
                                    BenzGLSCan.this.mCarAirState.bFunDirectHead = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectLevel = true;
                                    break;
                                case 1:
                                    BenzGLSCan.this.mCarAirState.bFunDirectHead = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectLevel = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 2:
                                    BenzGLSCan.this.mCarAirState.bFunDirectHead = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 3:
                                    BenzGLSCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 4:
                                    BenzGLSCan.this.mCarAirState.bFunDirectLevel = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 5:
                                    BenzGLSCan.this.mCarAirState.bFunDirectLevel = true;
                                    break;
                                case 6:
                                    BenzGLSCan.this.mCarAirState.bFunDirectHead = true;
                                    break;
                            }
                            BenzGLSCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if (BenzGLSCan.this.mCarAirState.byFunStrength > 0) {
                                BenzGLSCan.this.mCarAirState.bAirOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bAirOn = false;
                            }
                            BenzGLSCan.this.mCarAirState.bFunDirectHead_Right = false;
                            BenzGLSCan.this.mCarAirState.bFunDirectLevel_Right = false;
                            BenzGLSCan.this.mCarAirState.bFunDirectFoot_Right = false;
                            switch ((bydata[7] >> 4) & 15) {
                                case 0:
                                    BenzGLSCan.this.mCarAirState.bFunDirectHead_Right = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectLevel_Right = true;
                                    break;
                                case 1:
                                    BenzGLSCan.this.mCarAirState.bFunDirectHead_Right = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectLevel_Right = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectFoot_Right = true;
                                    break;
                                case 2:
                                    BenzGLSCan.this.mCarAirState.bFunDirectHead_Right = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectFoot_Right = true;
                                    break;
                                case 3:
                                    BenzGLSCan.this.mCarAirState.bFunDirectFoot_Right = true;
                                    break;
                                case 4:
                                    BenzGLSCan.this.mCarAirState.bFunDirectLevel_Right = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectFoot_Right = true;
                                    break;
                                case 5:
                                    BenzGLSCan.this.mCarAirState.bFunDirectLevel_Right = true;
                                    break;
                                case 6:
                                    BenzGLSCan.this.mCarAirState.bFunDirectHead_Right = true;
                                    break;
                            }
                            if ((bydata[7] & 2) > 0) {
                                BenzGLSCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 1) > 0) {
                                BenzGLSCan.this.mCarAirState.bAcMax = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bAcMax = false;
                            }
                            switchAirTemp(bydata[5] & 255, bydata[8] & 255);
                            if ((bydata[9] & 64) > 0) {
                                BenzGLSCan.this.mCarAirState.bRearLock = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[9] & 32) > 0) {
                                BenzGLSCan.this.mCarAirState.bFrontHotOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bFrontHotOn = false;
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, BenzGLSCan.mAirDataold, 0, 12);
                            if (!Arrays.equals(BenzGLSCan.mCarAirStruct.mAirData, BenzGLSCan.mAirDataold)) {
                                ArrayCopyUtil.arraycopy(BenzGLSCan.mAirDataold, 0, BenzGLSCan.mCarAirStruct.mAirData, 0, 12);
                                z = true;
                            }
                            if (z) {
                                BenzGLSCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, BenzGLSCan.this.mCarAirState);
                                BenzGLSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            EventUtils.sendBroadcast(BenzGLSCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bydata);
                        }

                        public void OnHandleCanAirBenchiCmd(byte[] bydata) {
                            Log.i(BenzGLSCan.TAG, "******OnHandleCanAirBenchiCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 10) {
                                return;
                            }
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                BenzGLSCan.this.mCarAirState.bAirOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                BenzGLSCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                BenzGLSCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                BenzGLSCan.this.mCarAirState.bRearOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                BenzGLSCan.this.mCarAirState.bDualOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[7] & 2) > 0) {
                                BenzGLSCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                BenzGLSCan.this.mCarAirState.bAcOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bAcOn = false;
                            }
                            switch ((bydata[4] & 240) >> 4) {
                                case 0:
                                    BenzGLSCan.this.mCarAirState.bFunDirectHead = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectLevel = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectFoot = false;
                                    break;
                                case 1:
                                    BenzGLSCan.this.mCarAirState.bFunDirectHead = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectLevel = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 2:
                                    BenzGLSCan.this.mCarAirState.bFunDirectHead = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectLevel = false;
                                    BenzGLSCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 3:
                                    BenzGLSCan.this.mCarAirState.bFunDirectHead = false;
                                    BenzGLSCan.this.mCarAirState.bFunDirectLevel = false;
                                    BenzGLSCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 4:
                                    BenzGLSCan.this.mCarAirState.bFunDirectHead = false;
                                    BenzGLSCan.this.mCarAirState.bFunDirectLevel = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 5:
                                    BenzGLSCan.this.mCarAirState.bFunDirectHead = false;
                                    BenzGLSCan.this.mCarAirState.bFunDirectLevel = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectFoot = false;
                                    break;
                                case 6:
                                    BenzGLSCan.this.mCarAirState.bFunDirectHead = true;
                                    BenzGLSCan.this.mCarAirState.bFunDirectLevel = false;
                                    BenzGLSCan.this.mCarAirState.bFunDirectFoot = false;
                                    break;
                                default:
                                    BenzGLSCan.this.mCarAirState.bFunDirectHead = false;
                                    BenzGLSCan.this.mCarAirState.bFunDirectLevel = false;
                                    BenzGLSCan.this.mCarAirState.bFunDirectFoot = false;
                                    break;
                            }
                            BenzGLSCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if (BenzGLSCan.this.mCarAirState.byFunStrength > 0) {
                                BenzGLSCan.this.mCarAirState.bAirOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bAirOn = false;
                            }
                            BenzGLSCan.mCarAirStruct.m_byLeftTemp = bydata[5] & 255;
                            BenzGLSCan.mCarAirStruct.m_byRighTemp = bydata[8] & 255;
                            switchAirTemp(bydata[5] & 255, bydata[8] & 255);
                            if ((bydata[9] & 32) > 0) {
                                BenzGLSCan.this.mCarAirState.bFrontHotOn = true;
                            } else {
                                BenzGLSCan.this.mCarAirState.bFrontHotOn = false;
                            }
                            BenzGLSCan.this.mCarAirState.bRightSeatHotLevel = (bydata[10] & 192) >> 6;
                            BenzGLSCan.this.mCarAirState.bLeftSeatHotLevel = (bydata[10] & 48) >> 4;
                            BenzGLSCan.this.mCarAirState.byRightColdLevel = (bydata[10] & 12) >> 2;
                            BenzGLSCan.mCarAirStruct.byRightColdLevel = (bydata[10] & 12) >> 2;
                            BenzGLSCan.this.mCarAirState.byLeftColdLevel = bydata[10] & 3;
                            BenzGLSCan.mCarAirStruct.byLeftColdLevel = 3 & bydata[10];
                            ArrayCopyUtil.arraycopy(bydata, 0, BenzGLSCan.mAirDataold, 0, 11);
                            if (Arrays.equals(BenzGLSCan.mAirData, BenzGLSCan.mAirDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(BenzGLSCan.mAirDataold, 0, BenzGLSCan.mAirData, 0, 11);
                            }
                            if (z) {
                                BenzGLSCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, BenzGLSCan.this.mCarAirState);
                                BenzGLSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            EventUtils.sendBroadcast(BenzGLSCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT", bydata);
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp) {
                            String str;
                            String string;
                            String string2;
                            Log.i(BenzGLSCan.TAG, "switchAirTemp:leftTemp " + leftTemp + " rightTemp  " + rightTemp);
                            if (leftTemp == 0) {
                                str = "";
                                string = BenzGLSCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 14) {
                                str = "";
                                string = BenzGLSCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (leftTemp >= 1 && leftTemp <= 13) {
                                string = (leftTemp + 15) + "°C";
                                str = "";
                            } else if (leftTemp < 17 || leftTemp > 41) {
                                str = "";
                                string = str;
                            } else {
                                str = "";
                                string = ((((double) (leftTemp - 17)) * 0.5d) + 16.0d) + "°C";
                            }
                            if (!BenzGLSCan.this.mCarAirState.bAirOn) {
                                string = str;
                            }
                            BenzGLSCan.this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string, BenzGLSCan.this.mbTmpUnitC);
                            if (rightTemp == 0) {
                                string2 = BenzGLSCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 14) {
                                string2 = BenzGLSCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (rightTemp >= 1 && rightTemp <= 13) {
                                string2 = (rightTemp + 15) + "°C";
                            } else {
                                string2 = (rightTemp < 17 || rightTemp > 41) ? str : ((((double) (rightTemp - 17)) * 0.5d) + 16.0d) + "°C";
                            }
                            BenzGLSCan.this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), !BenzGLSCan.this.mCarAirState.bAirOn ? str : string2, BenzGLSCan.this.mbTmpUnitC);
                        }

                        public void OnHandleCanCarInfoBenzCmd(byte[] bydata) {
                            Log.i(BenzGLSCan.TAG, "OnHandleCanCarInfoBenzCmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent(EventUtils.BENZ_CAN_CAR_INFO_EVT);
                            intent.putExtra(EventUtils.BENZ_CAN_CAR_INFO_EVT_EXTRA, bydata);
                            BenzGLSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            BenzGLSCan.m_stBasicInfo.iModeStauts = (bydata[3] & 12) >> 2;
                            BenzGLSCan.m_stBasicInfo.iDipanStauts = bydata[3] & 3;
                            BenzGLSCan.m_stBasicInfo.iSportComf = 3 & bydata[4];
                            if ((bydata[4] & 4) > 0) {
                                BenzGLSCan.m_stBasicInfo.bDSR = true;
                            } else {
                                BenzGLSCan.m_stBasicInfo.bDSR = false;
                            }
                            Log.i(BenzGLSCan.TAG, "iModeStauts = " + BenzGLSCan.m_stBasicInfo.iModeStauts);
                            Log.i(BenzGLSCan.TAG, "iSportComf = " + BenzGLSCan.m_stBasicInfo.iSportComf);
                            Log.i(BenzGLSCan.TAG, "bDSR = " + BenzGLSCan.m_stBasicInfo.bDSR);
                            BenzGLSCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 252);
                            if ((bydata[3] & 128) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6);
                            }
                            if ((bydata[3] & 64) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7);
                            }
                            if ((bydata[3] & 32) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4);
                            }
                            if ((bydata[3] & 16) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5);
                            }
                            Log.i(BenzGLSCan.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if ((bydata[7] & 128) > 0) {
                                BenzGLSCan.m_stBasicInfo.bBenzLeftDoorOn = true;
                            } else {
                                BenzGLSCan.m_stBasicInfo.bBenzLeftDoorOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                BenzGLSCan.m_stBasicInfo.bBenzRightDoorOn = true;
                            } else {
                                BenzGLSCan.m_stBasicInfo.bBenzRightDoorOn = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                BenzGLSCan.m_stBasicInfo.bBenzAKeyOn = true;
                            } else {
                                BenzGLSCan.m_stBasicInfo.bBenzAKeyOn = false;
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                BenzGLSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            BenzGLSCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanBasicStatusCmd_WT(byte[] bydata) {
                            Log.i(BenzGLSCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 252);
                            if (Build.VERSION.SDK_INT < 27 && BenzGLSCan.this.bYouTai) {
                                if ((bydata[3] & 64) > 0) {
                                    BenzGLSCan.m_stBasicInfo.bDoorFRightOn = true;
                                } else {
                                    BenzGLSCan.m_stBasicInfo.bDoorFRightOn = false;
                                }
                                if ((bydata[3] & 128) > 0) {
                                    BenzGLSCan.m_stBasicInfo.bDoorFLeftOn = true;
                                } else {
                                    BenzGLSCan.m_stBasicInfo.bDoorFLeftOn = false;
                                }
                            } else {
                                if ((bydata[3] & 128) > 0) {
                                    BenzGLSCan.m_stBasicInfo.bDoorFRightOn = true;
                                } else {
                                    BenzGLSCan.m_stBasicInfo.bDoorFRightOn = false;
                                }
                                if ((bydata[3] & 64) > 0) {
                                    BenzGLSCan.m_stBasicInfo.bDoorFLeftOn = true;
                                } else {
                                    BenzGLSCan.m_stBasicInfo.bDoorFLeftOn = false;
                                }
                            }
                            if ((bydata[3] & 32) > 0) {
                                BenzGLSCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                BenzGLSCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                BenzGLSCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                BenzGLSCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                BenzGLSCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                BenzGLSCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (BenzGLSCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (BenzGLSCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (BenzGLSCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (BenzGLSCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (BenzGLSCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                BenzGLSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(BenzGLSCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCanNew.BIT_ON((SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData) / EventUtils.CARTYPE_OULANDE_NEW_HI, 7);
                            } else {
                                iBIT_ON = i / EventUtils.CARTYPE_OULANDE_NEW_HI;
                            }
                            BaseCanNew.sendBroadcastCanDataExtra(BenzGLSCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanWheelTrackCmd_WT(byte[] bydata) {
                            int iBIT_ON;
                            BaseCanNew.m_iWheelTrackData = bydata[3] & 255;
                            if (BaseCanNew.m_iWheelTrackData == 128) {
                                return;
                            }
                            int i = BaseCanNew.m_iWheelTrackData;
                            if (BaseCanNew.m_iWheelTrackData >= 0 && BaseCanNew.m_iWheelTrackData <= 127) {
                                iBIT_ON = BaseCanNew.BIT_ON((127 - BaseCanNew.m_iWheelTrackData) / 3, 7);
                            } else if (BaseCanNew.m_iWheelTrackData < 247) {
                                iBIT_ON = (BaseCanNew.m_iWheelTrackData - 128) / 3;
                            } else {
                                BaseCanNew.m_iWheelTrackData = 247;
                                iBIT_ON = (BaseCanNew.m_iWheelTrackData - 128) / 3;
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
                            Log.i(BenzGLSCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) BenzGLSCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) BenzGLSCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) BenzGLSCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) BenzGLSCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(BenzGLSCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd_WT(byte[] bydata) {
                            Log.i(BenzGLSCan.TAG, "OnHandleCanBackRadarInfoCmd_WT: " + EventUtils.bytesToHexString(bydata));
                            if (BenzGLSCan.this.mLogoType == 190 || BenzGLSCan.this.mLogoType == 191) {
                                if (bydata[4] >= 0 && bydata[4] <= 7) {
                                    BaseCanNew.m_stHeadRadarInfo[0] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[4]];
                                    BaseCanNew.m_stHeadRadarInfo[1] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[4]];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 7) {
                                    BaseCanNew.m_stHeadRadarInfo[2] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[5]];
                                    BaseCanNew.m_stHeadRadarInfo[3] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 7) {
                                    BaseCanNew.m_stBackRadarInfo[0] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[6]];
                                    BaseCanNew.m_stBackRadarInfo[1] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[6]];
                                }
                                if (bydata[7] >= 0 && bydata[7] <= 7) {
                                    BaseCanNew.m_stBackRadarInfo[2] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[7]];
                                    BaseCanNew.m_stBackRadarInfo[3] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[7]];
                                }
                            } else {
                                if (bydata.length < 12) {
                                    return;
                                }
                                if (bydata[4] >= 0 && bydata[4] <= 7) {
                                    BaseCanNew.m_stHeadRadarInfo[0] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[4]];
                                }
                                if (bydata[4] == -1) {
                                    BaseCanNew.m_stHeadRadarInfo[0] = (byte) BenzGLSCan.this.iRadarArray_WT[8];
                                }
                                if (bydata[8] >= 0 && bydata[8] <= 7) {
                                    BaseCanNew.m_stHeadRadarInfo[1] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[8]];
                                }
                                if (bydata[8] == -1) {
                                    BaseCanNew.m_stHeadRadarInfo[1] = (byte) BenzGLSCan.this.iRadarArray_WT[8];
                                }
                                if (bydata[9] >= 0 && bydata[9] <= 7) {
                                    BaseCanNew.m_stHeadRadarInfo[2] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[9]];
                                }
                                if (bydata[9] == -1) {
                                    BaseCanNew.m_stHeadRadarInfo[2] = (byte) BenzGLSCan.this.iRadarArray_WT[8];
                                }
                                if (bydata[5] >= 0 && bydata[5] <= 7) {
                                    BaseCanNew.m_stHeadRadarInfo[3] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[5]];
                                }
                                if (bydata[5] == -1) {
                                    BaseCanNew.m_stHeadRadarInfo[3] = (byte) BenzGLSCan.this.iRadarArray_WT[8];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 7) {
                                    BaseCanNew.m_stBackRadarInfo[0] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[6]];
                                }
                                if (bydata[6] == -1) {
                                    BaseCanNew.m_stBackRadarInfo[0] = (byte) BenzGLSCan.this.iRadarArray_WT[8];
                                }
                                if (bydata[10] >= 0 && bydata[10] <= 7) {
                                    BaseCanNew.m_stBackRadarInfo[1] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[10]];
                                }
                                if (bydata[10] == -1) {
                                    BaseCanNew.m_stBackRadarInfo[1] = (byte) BenzGLSCan.this.iRadarArray_WT[8];
                                }
                                if (bydata[11] >= 0 && bydata[11] <= 7) {
                                    BaseCanNew.m_stBackRadarInfo[2] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[11]];
                                }
                                if (bydata[11] == -1) {
                                    BaseCanNew.m_stBackRadarInfo[2] = (byte) BenzGLSCan.this.iRadarArray_WT[8];
                                }
                                if (bydata[7] >= 0 && bydata[7] <= 7) {
                                    BaseCanNew.m_stBackRadarInfo[3] = (byte) BenzGLSCan.this.iRadarArray_WT[bydata[7]];
                                }
                                if (bydata[7] == -1) {
                                    BaseCanNew.m_stBackRadarInfo[3] = (byte) BenzGLSCan.this.iRadarArray_WT[8];
                                }
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(BenzGLSCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            byte b = bydata[3];
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            BenzGLSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            BenzGLSCan.this.iCarSpeed = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            byte[] bArr = {(byte) BenzGLSCan.this.iCarSpeed, BenzGLSCan.this.byEngineSpeedH, BenzGLSCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BenzGLSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            byte b = bydata[4];
                            byte b2 = bydata[3];
                            BenzGLSCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            BenzGLSCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) BenzGLSCan.this.iCarSpeed, BenzGLSCan.this.byEngineSpeedH, BenzGLSCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BenzGLSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd_WT(byte[] lpCmdData) {
                            BenzGLSCan.this.iCarSpeed = lpCmdData[3] & 255;
                            if (BenzGLSCan.this.byEngineSpeedH == 0 && BenzGLSCan.this.byEngineSpeedL == 0) {
                                BenzGLSCan.this.iCarSpeed = 0;
                            }
                            byte[] bArr = {(byte) BenzGLSCan.this.iCarSpeed, BenzGLSCan.this.byEngineSpeedH, BenzGLSCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BenzGLSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd_WT(byte[] bydata) {
                            int i = (bydata[3] & 255) * 64;
                            BenzGLSCan.this.byEngineSpeedH = (byte) ((i >> 8) & 255);
                            BenzGLSCan.this.byEngineSpeedL = (byte) (i & 255);
                            if (i > 8000) {
                                BenzGLSCan.this.byEngineSpeedH = (byte) 0;
                                BenzGLSCan.this.byEngineSpeedL = (byte) 0;
                            }
                            if (BenzGLSCan.this.byEngineSpeedH == 0 && BenzGLSCan.this.byEngineSpeedL == 0) {
                                BenzGLSCan.this.iCarSpeed = 0;
                            }
                            byte[] bArr = {(byte) BenzGLSCan.this.iCarSpeed, BenzGLSCan.this.byEngineSpeedH, BenzGLSCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BenzGLSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            if (bydata.length < 5) {
                                return;
                            }
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(BenzGLSCan.TAG, "strCanVer: " + str);
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCanNew.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanTimeInfoCmd(byte[] bydata) {
                            Log.i(BenzGLSCan.TAG, "OnHandleCanTimeInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length >= 8 && BenzGLSCan.this.mLogoType == 181) {
                                Settings.System.putString(BenzGLSCan.this.mContext.getContentResolver(), "time_12_24", (bydata[5] & 64) > 0 ? "12" : "24");
                                BenzGLSCan.this.mContext.sendBroadcastAsUser(new Intent("android.intent.action.TIME_TICK"), UserHandle.ALL);
                                Calendar calendar = Calendar.getInstance();
                                calendar.set(11, bydata[3] & 127);
                                calendar.set(12, bydata[4]);
                                calendar.set(1, bydata[6] + 2000);
                                calendar.set(2, bydata[7] - 1);
                                calendar.set(5, bydata[8]);
                                long timeInMillis = calendar.getTimeInMillis();
                                if (timeInMillis / 1000 < 2147483647L) {
                                    SystemClock.setCurrentTimeMillis(timeInMillis);
                                }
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
    public void SendAck() {
        byte[] bArr = {-1};
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = {13, 8, 0};
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 1);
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
    public int getSecFromPosition(int position) {
        int i = position / 60;
        if ((i / 60) / 1000 > 0) {
            int i2 = (position / 1000) % 60;
            int i3 = (position / 60000) % 60;
            int i4 = (position / 3600000) % 24;
            return i2;
        }
        if (i / 1000 > 0) {
            int i5 = (position / 1000) % 60;
            int i6 = (position / 60000) % 60;
            return i5;
        }
        return (position / 1000) % 60;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getMinFromPosition(int position) {
        int i = position / 60;
        if ((i / 60) / 1000 > 0) {
            int i2 = (position / 1000) % 60;
            int i3 = (position / 60000) % 60;
            int i4 = (position / 3600000) % 24;
            return i3;
        }
        if (i / 1000 > 0) {
            int i5 = (position / 1000) % 60;
            return (position / 60000) % 60;
        }
        int i6 = (position / 1000) % 60;
        return 0;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getHourFromPosition(int position) {
        int i = position / 60;
        if ((i / 60) / 1000 > 0) {
            int i2 = (position / 1000) % 60;
            int i3 = (position / 60000) % 60;
            return (position / 3600000) % 24;
        }
        if (i / 1000 > 0) {
            int i4 = (position / 1000) % 60;
            int i5 = (position / 60000) % 60;
            return 0;
        }
        int i6 = (position / 1000) % 60;
        return 0;
    }

    public void sendSysRTCTimerToCan2() {
        byte[] bArr = {127, 6, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[2] = (byte) calendar.get(11);
        } else {
            bArr[2] = (byte) (calendar.get(10) + 1);
        }
        bArr[3] = (byte) calendar.get(12);
        bArr[4] = (byte) (((calendar.get(9) == 0 ? 0 : -128) | (DateFormat.is24HourFormat(this.mContext) ? 0 : 64)) & 255);
        bArr[5] = (byte) (i > 2000 ? i - 2000 : 0);
        bArr[6] = (byte) (i2 + 1);
        bArr[7] = (byte) i3;
        SendCmdLstToCanbus(bArr);
    }

    public void OnHandleCanMcuKeyCmd(byte[] bydata) {
        if (bydata == null || bydata.length < 3 || bydata[0] != 114) {
            return;
        }
        Log.i(TAG, "OnHandleCanMcuKeyCmd: " + EventUtils.bytesToHexString(bydata));
        if (bydata[1] != 117) {
            return;
        }
        this.iHostBtnKey = 25;
        sendBenchiCarKey(25, (byte) 1);
        this.mHandler.removeMessages(4160);
        this.mHandler.sendEmptyMessageDelayed(4160, 50L);
    }

    public void SendCmdLstToCanbusOther(byte[] czData) {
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
                    byte[] bArr2 = new byte[length + 1];
                    bArr2[0] = 48;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 1, length);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        Log.i(TAG, "SendCmdLstToCanbusOther : " + EventUtils.bytesToHexString(bArr));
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
        Log.i(TAG, "SendCmdLstToCanbus : " + EventUtils.bytesToHexString(bArr));
    }

    public void SendAvmMode(int iAvmMode) {
        SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_WAKE_UP, 1, 1});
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        Log.i(TAG, "btnClickEvent key: " + key);
        if (this.mCarType == 292 && (this.mCarYear == 6 || this.mCarYear == 11)) {
            onLZLandRoverClick(key);
        } else {
            onVWClickClick(key);
        }
    }

    public void onVWClickClick(int key) {
        if (key == 23) {
            sendBenzAirkey(24, (byte) 1);
            SystemClock.sleep(50L);
            sendBenzAirkey(24, (byte) 0);
        }
        if (key == 24) {
            sendBenzAirkey(26, (byte) 1);
            SystemClock.sleep(50L);
            sendBenzAirkey(26, (byte) 0);
            return;
        }
        switch (key) {
            case 0:
                sendBenzAirkey(9, (byte) 1);
                SystemClock.sleep(50L);
                sendBenzAirkey(9, (byte) 0);
                break;
            case 1:
                sendBenzAirkey(29, (byte) 1);
                SystemClock.sleep(50L);
                sendBenzAirkey(29, (byte) 0);
                break;
            case 2:
                sendBenzAirkey(28, (byte) 1);
                SystemClock.sleep(50L);
                sendBenzAirkey(28, (byte) 0);
                break;
            case 3:
                sendBenzAirkey(31, (byte) 1);
                SystemClock.sleep(50L);
                sendBenzAirkey(31, (byte) 0);
                break;
            case 4:
                sendBenzAirkey(30, (byte) 1);
                SystemClock.sleep(50L);
                sendBenzAirkey(30, (byte) 0);
                break;
            case 5:
                sendBenzAirkey(33, (byte) 1);
                SystemClock.sleep(50L);
                sendBenzAirkey(33, (byte) 0);
                break;
            case 6:
                sendBenzAirkey(32, (byte) 1);
                SystemClock.sleep(50L);
                sendBenzAirkey(32, (byte) 0);
                break;
            default:
                switch (key) {
                    case 17:
                        byte[] bArr = {-108, 2, 13, 1};
                        SendCmdLstToCanbus(bArr);
                        bArr[3] = 0;
                        SendCmdLstToCanbus(bArr);
                        sendBenzAirkey(49, (byte) 1);
                        SystemClock.sleep(50L);
                        sendBenzAirkey(49, (byte) 0);
                        break;
                    case 18:
                        sendBenzAirkey(48, (byte) 1);
                        SystemClock.sleep(50L);
                        sendBenzAirkey(48, (byte) 0);
                        break;
                    case 19:
                        byte[] bArr2 = {-108, 2, 14, 1};
                        SendCmdLstToCanbus(bArr2);
                        bArr2[3] = 0;
                        SendCmdLstToCanbus(bArr2);
                        sendBenzAirkey(51, (byte) 1);
                        SystemClock.sleep(50L);
                        sendBenzAirkey(51, (byte) 0);
                        break;
                    case 20:
                        sendBenzAirkey(50, (byte) 1);
                        SystemClock.sleep(50L);
                        sendBenzAirkey(50, (byte) 0);
                        break;
                    case 21:
                        sendBenzAirkey(1, (byte) 1);
                        SystemClock.sleep(50L);
                        sendBenzAirkey(1, (byte) 0);
                        break;
                }
                break;
        }
    }

    public void sendBenzAirkey(int key, byte keyState) {
        SendCmdLstToCanbus(new byte[]{-107, 2, (byte) key, keyState});
    }

    public void onLZLandRoverClick(int key) {
        switch (key) {
            case R.id.btnLeftSeatAdd /* -1609954733 */:
                int i = this.mCurDisplayType;
                if (i == 2) {
                    sendLZLandRoverAirkey(19);
                } else if (i == 3) {
                    sendLZLandRoverAirkey(45);
                }
                SystemClock.sleep(50L);
                sendLZLandRoverAirkey(0);
                break;
            case R.id.btnLeftSeatSub /* -1609954728 */:
                int i2 = this.mCurDisplayType;
                if (i2 == 2) {
                    sendLZLandRoverAirkey(30);
                } else if (i2 == 3) {
                    sendLZLandRoverAirkey(47);
                }
                SystemClock.sleep(50L);
                sendLZLandRoverAirkey(0);
                break;
            case R.id.btnRightSeatAdd /* -1609954472 */:
                int i3 = this.mCurDisplayType;
                if (i3 == 2) {
                    sendLZLandRoverAirkey(20);
                } else if (i3 == 3) {
                    sendLZLandRoverAirkey(46);
                }
                SystemClock.sleep(50L);
                sendLZLandRoverAirkey(0);
                break;
            case R.id.btnRightSeatSub /* -1609954467 */:
                int i4 = this.mCurDisplayType;
                if (i4 == 2) {
                    sendLZLandRoverAirkey(31);
                } else if (i4 == 3) {
                    sendLZLandRoverAirkey(48);
                }
                SystemClock.sleep(50L);
                sendLZLandRoverAirkey(0);
                break;
            case R.id.chkFanDown /* -1609954237 */:
                sendLZLandRoverAirkey(25);
                SystemClock.sleep(50L);
                sendLZLandRoverAirkey(0);
                break;
            case R.id.chkFanMid /* -1609954236 */:
                sendLZLandRoverAirkey(14);
                SystemClock.sleep(50L);
                sendLZLandRoverAirkey(0);
                break;
            case R.id.chkPower /* -1609954193 */:
                sendLZLandRoverAirkey(11);
                SystemClock.sleep(50L);
                sendLZLandRoverAirkey(0);
                break;
            case R.id.chkRearFanDown /* -1609954186 */:
                sendLZLandRoverAirkey(37);
                SystemClock.sleep(50L);
                sendLZLandRoverAirkey(0);
                break;
            case R.id.chkRearFanMid /* -1609954185 */:
                sendLZLandRoverAirkey(36);
                SystemClock.sleep(50L);
                sendLZLandRoverAirkey(0);
                break;
            case 1:
                int i5 = this.mCurDisplayType;
                if (i5 == 0 || i5 == 2) {
                    sendLZLandRoverAirkey(5);
                } else {
                    sendLZLandRoverAirkey(53);
                }
                SystemClock.sleep(50L);
                sendLZLandRoverAirkey(0);
                break;
            case 2:
                int i6 = this.mCurDisplayType;
                if (i6 == 0 || i6 == 2) {
                    sendLZLandRoverAirkey(6);
                } else {
                    sendLZLandRoverAirkey(54);
                }
                SystemClock.sleep(50L);
                sendLZLandRoverAirkey(0);
                break;
            case 3:
                int i7 = this.mCurDisplayType;
                if (i7 == 0 || i7 == 2) {
                    sendLZLandRoverAirkey(1);
                } else {
                    sendLZLandRoverAirkey(40);
                }
                SystemClock.sleep(50L);
                sendLZLandRoverAirkey(0);
                break;
            case 4:
                int i8 = this.mCurDisplayType;
                if (i8 == 0 || i8 == 2) {
                    sendLZLandRoverAirkey(2);
                } else {
                    sendLZLandRoverAirkey(41);
                }
                SystemClock.sleep(50L);
                sendLZLandRoverAirkey(0);
                break;
            case 5:
                int i9 = this.mCurDisplayType;
                if (i9 == 0 || i9 == 2) {
                    sendLZLandRoverAirkey(3);
                } else {
                    sendLZLandRoverAirkey(42);
                }
                SystemClock.sleep(50L);
                sendLZLandRoverAirkey(0);
                break;
            case 6:
                int i10 = this.mCurDisplayType;
                if (i10 == 0 || i10 == 2) {
                    sendLZLandRoverAirkey(4);
                } else {
                    sendLZLandRoverAirkey(43);
                }
                SystemClock.sleep(50L);
                sendLZLandRoverAirkey(0);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendLZLandRoverAirkey(int key) {
        SendCmdLstToCanbusOther(new byte[]{-58, 2, 8, (byte) key});
    }

    private void sendLZLandRoverBtnkey(int key) {
        SendCmdLstToCanbusOther(new byte[]{-58, 2, 32, (byte) key});
    }

    public void sendRangeRoverAirkey(int key, byte keyState) {
        SendCmdLstToCanbus(new byte[]{-106, 2, (byte) key, keyState});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCarAirInfor(byte[] bydata) {
        Log.i(TAG, "refreshCarAirInfor: " + EventUtils.bytesToHexString(bydata));
        boolean z = false;
        this.mCarAirState.bAirOn = (bydata[0] & 128) > 0;
        this.mCarAirState.bAcOn = (bydata[0] & 64) > 0;
        this.mCarAirState.bOutCircleOn = (bydata[0] & 32) > 0;
        this.mCarAirState.bSmallAutoOn = (bydata[0] & 16) > 0;
        this.mCarAirState.bECOOn = (bydata[0] & 8) > 0;
        this.mCarAirState.bDualOn = (bydata[0] & 4) > 0;
        this.mCarAirState.bMaxFrontOn = (bydata[0] & 2) > 0;
        this.mCarAirState.bRearOn = (bydata[0] & 1) > 0;
        this.mCarAirState.bFunDirectHead = (bydata[1] & 128) > 0;
        this.mCarAirState.bFunDirectLevel = (bydata[1] & 64) > 0;
        this.mCarAirState.bFunDirectFoot = (bydata[1] & 32) > 0;
        this.mCarAirState.bLeftAuto = (bydata[1] & 16) > 0;
        this.mCarAirState.byFunStrength = bydata[1] & 15;
        switchLZAirTemp(bydata[2] & 255, bydata[3] & 255);
        int i = (bydata[5] >> 4) & 15;
        if ((bydata[5] & 128) > 0) {
            i -= 16;
        }
        this.mCarAirState.bLeftSeatHotLevel = i + 3;
        int i2 = bydata[5] & 15;
        if ((bydata[5] & 8) > 0) {
            i2 -= 16;
        }
        this.mCarAirState.bRightSeatHotLevel = i2 + 3;
        this.mCarAirState.bAcMax = (bydata[6] & 32) > 0;
        this.mCarAirState.bFrontHotOn = (bydata[6] & 16) > 0;
        this.mCarAirState.bNanoeOn = (bydata[6] & 8) > 0;
        this.mCarAirState.bFunDirectHead_Right = (bydata[7] & 128) > 0;
        this.mCarAirState.bFunDirectLevel_Right = (bydata[7] & 64) > 0;
        this.mCarAirState.bFunDirectFoot_Right = (bydata[7] & 32) > 0;
        this.mCarAirState.bRightAuto = (bydata[7] & 16) > 0;
        this.mCarAirState.bnLeftSeatWaist = (bydata[8] & 128) > 0;
        this.mCarAirState.bnLeftSeatHips = (bydata[8] & 64) > 0;
        this.mCarAirState.bnRightSeatWaist = (bydata[8] & 32) > 0;
        this.mCarAirState.bnRightSeatHips = (bydata[8] & 16) > 0;
        this.mCarAirState.bLeftSeatMassage = (bydata[8] & 8) > 0;
        this.mCarAirState.bRightSeatMassage = (bydata[8] & 4) > 0;
        int i3 = (bydata[9] >> 4) & 15;
        if ((bydata[9] & 128) > 0) {
            i3 -= 16;
        }
        this.mCarAirState.bRearLeftSeatheatLevel = i3 + 3;
        int i4 = bydata[9] & 15;
        if ((bydata[9] & 8) > 0) {
            i4 -= 16;
        }
        this.mCarAirState.bRearRightSeatheatLevel = i4 + 3;
        this.mCarAirState.bRearLock = (bydata[10] & 128) > 0;
        this.mCarAirState.bRearFunDirectLevel = (bydata[10] & 64) > 0;
        this.mCarAirState.bRearFunDirectFoot = (bydata[10] & 32) > 0;
        this.mCarAirState.bRearLeftAuto = (bydata[10] & 16) > 0;
        this.mCarAirState.bRearFunDirectLevelRight = (bydata[10] & 8) > 0;
        this.mCarAirState.bRearFunDirectFootRight = (bydata[10] & 4) > 0;
        this.mCarAirState.bRearRightAuto = (bydata[10] & 2) > 0;
        switchLZAirTempRear(bydata[11] & 255, bydata[12] & 255);
        this.mCarAirState.bnRearLeftSeatWaist = (bydata[13] & 128) > 0;
        this.mCarAirState.bnRearLeftSeatHips = (bydata[13] & 64) > 0;
        this.mCarAirState.bnRearRightSeatWaist = (bydata[13] & 32) > 0;
        this.mCarAirState.bnRearRightSeatHips = (bydata[13] & 16) > 0;
        this.mCarAirState.bRearAirOn = (8 & bydata[13]) > 0;
        this.mCarAirState.byRearFunStrength = bydata[13] & 7;
        ArrayCopyUtil.arraycopy(bydata, 0, mAirDataold, 0, 14);
        if (!Arrays.equals(bydata, mAirDataold)) {
            ArrayCopyUtil.arraycopy(bydata, 0, mAirDataold, 0, 14);
            z = true;
        }
        if (z) {
            Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
            intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    public void switchLZAirTempRear(int leftTemp, int rightTemp) {
        String string;
        String string2;
        Log.i(TAG, "switchLZAirTempRear:leftTemp " + leftTemp + " rightTemp  " + rightTemp);
        if (leftTemp == 0) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (leftTemp == 255) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            string = (leftTemp < 30 || leftTemp > 64) ? "" : (leftTemp * 0.5f) + "°C";
        }
        if (!this.mCarAirState.bAirOn) {
            string = "";
        }
        this.mCarAirState.m_byRearLeftTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        if (rightTemp == 0) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (rightTemp == 255) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            string2 = (rightTemp < 30 || rightTemp > 64) ? "" : (rightTemp * 0.5f) + "°C";
        }
        this.mCarAirState.m_byRearRighTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), this.mCarAirState.bAirOn ? string2 : "", this.mbTmpUnitC);
    }

    public void switchLZAirTemp(int leftTemp, int rightTemp) {
        String string;
        String string2;
        Log.i(TAG, "switchAirTemp:leftTemp " + leftTemp + " rightTemp  " + rightTemp);
        if (leftTemp == 0) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (leftTemp == 255) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            string = (leftTemp < 30 || leftTemp > 64) ? "" : (leftTemp * 0.5f) + "°C";
        }
        if (!this.mCarAirState.bAirOn) {
            string = "";
        }
        this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        if (rightTemp == 0) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (rightTemp == 255) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            string2 = (rightTemp < 30 || rightTemp > 64) ? "" : (rightTemp * 0.5f) + "°C";
        }
        this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), this.mCarAirState.bAirOn ? string2 : "", this.mbTmpUnitC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMcuToFMData(int iFreq) {
        int i = iFreq * 10;
        byte[] bArr = {73, 14, (byte) ((i >> 8) & 255), (byte) (i & 255), 6, 3};
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    void sendFMToCanbusKey(int iCurFreq) {
        byte[] bArr = new byte[8];
        bArr[0] = 46;
        bArr[1] = -109;
        bArr[2] = 4;
        bArr[3] = 0;
        bArr[4] = 0;
        bArr[5] = (byte) ((iCurFreq >> 8) & 255);
        bArr[6] = (byte) (iCurFreq & 255);
        bArr[7] = (byte) ((((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) + bArr[5]) + bArr[6]) ^ 255);
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[10];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 8);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendMediaSource(int format, String strInfor) {
        if (strInfor == null) {
            return;
        }
        if (format == 1) {
            byte[] bArrChartoASCII = ChartoASCII(strInfor);
            byte[] bArr = new byte[bArrChartoASCII.length + 3];
            bArr[0] = 112;
            bArr[1] = (byte) (bArrChartoASCII.length + 1);
            bArr[2] = (byte) format;
            ArrayCopyUtil.arraycopy(bArrChartoASCII, 0, bArr, 3, bArrChartoASCII.length);
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (format == 3) {
            byte[] bytes = null;
            try {
                bytes = strInfor.getBytes("UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            byte[] bArr2 = new byte[bytes.length + 3];
            bArr2[0] = 112;
            bArr2[1] = (byte) (bytes.length + 1);
            bArr2[2] = (byte) format;
            ArrayCopyUtil.arraycopy(bytes, 0, bArr2, 3, bytes.length);
            SendCmdLstToCanbus(bArr2);
        }
    }

    public void sendMediaInfo(int format, String strInfor) {
        if (strInfor == null) {
            return;
        }
        if (format == 1) {
            byte[] bArrChartoASCII = ChartoASCII(strInfor);
            byte[] bArr = new byte[bArrChartoASCII.length + 3];
            bArr[0] = 113;
            bArr[1] = (byte) (bArrChartoASCII.length + 1);
            bArr[2] = (byte) format;
            ArrayCopyUtil.arraycopy(bArrChartoASCII, 0, bArr, 3, bArrChartoASCII.length);
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (format == 3) {
            byte[] bytes = null;
            try {
                bytes = strInfor.getBytes("UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            byte[] bArr2 = new byte[bytes.length + 3];
            bArr2[0] = 113;
            bArr2[1] = (byte) (bytes.length + 1);
            bArr2[2] = (byte) format;
            ArrayCopyUtil.arraycopy(bytes, 0, bArr2, 3, bytes.length);
            SendCmdLstToCanbus(bArr2);
        }
    }

    public static CarSeatStruct GetCarSeatStruct() {
        return mCarSeatStruct;
    }

    public static CarAirStruct GetCarAirStruct() {
        return mCarAirStruct;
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

    public void OnStartActivity() {
        int i;
        if (this.mLogoType == 191 || (this.mLogoType == 190 && ((i = this.mBenzMLCarYear) == 6 || i == 7 || i == 9))) {
            EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", "com.szchoiceway.canbus.BENZ.BenzMLCTSetActivity");
        } else {
            EventUtils.startActivityIfNotRuning(this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
        }
    }

    void sendTouchPos(int x, int y, int downUpState) {
        byte[] bArr = new byte[9];
        bArr[0] = 46;
        bArr[1] = -29;
        bArr[2] = 5;
        bArr[3] = (byte) downUpState;
        bArr[4] = (byte) ((x & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
        bArr[5] = (byte) (x & 255);
        bArr[6] = (byte) ((y & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
        bArr[7] = (byte) (y & 255);
        bArr[8] = (byte) (((((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) + bArr[5]) + bArr[6]) + bArr[7]) ^ 255);
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            byte[] bArr2 = new byte[11];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 9);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendBenchiCarKey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -108;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            byte[] bArr2 = new byte[8];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendVoiceWinBenchiCarKey(int key, int keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -103;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = (byte) (keyState & 255);
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            byte[] bArr2 = new byte[8];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void startVoiceCtrl(Intent intent) {
        String stringExtra = intent.getStringExtra("VoiceKeyWord");
        intent.getFloatExtra("VoiceParam", 0.0f);
        if (stringExtra == null || stringExtra.length() == 0) {
            return;
        }
        Log.i(TAG, "startVoiceCtrl: " + stringExtra);
        if (stringExtra.startsWith("打开左前窗")) {
            sendVoiceWinBenchiCarKey(2, 0);
            return;
        }
        if (stringExtra.startsWith("打开右前窗")) {
            sendVoiceWinBenchiCarKey(4, 0);
            return;
        }
        if (stringExtra.startsWith("打开左后窗")) {
            sendVoiceWinBenchiCarKey(6, 0);
            return;
        }
        if (stringExtra.startsWith("打开右后窗")) {
            sendVoiceWinBenchiCarKey(8, 0);
            return;
        }
        if (stringExtra.startsWith("打开天窗")) {
            sendVoiceWinBenchiCarKey(10, 0);
            return;
        }
        if (stringExtra.startsWith("打开后备箱")) {
            sendVoiceWinBenchiCarKey(13, 0);
            return;
        }
        if (stringExtra.startsWith("关闭左前窗")) {
            sendVoiceWinBenchiCarKey(1, 0);
            return;
        }
        if (stringExtra.startsWith("关闭右前窗")) {
            sendVoiceWinBenchiCarKey(3, 0);
            return;
        }
        if (stringExtra.startsWith("关闭左后窗")) {
            sendVoiceWinBenchiCarKey(5, 0);
            return;
        }
        if (stringExtra.startsWith("关闭右后窗")) {
            sendVoiceWinBenchiCarKey(7, 0);
            return;
        }
        if (stringExtra.startsWith("关闭天窗")) {
            sendVoiceWinBenchiCarKey(9, 0);
            return;
        }
        if (stringExtra.startsWith("关闭后备箱")) {
            sendVoiceWinBenchiCarKey(14, 0);
            return;
        }
        if (stringExtra.startsWith("展开后视镜")) {
            sendVoiceWinBenchiCarKey(12, 0);
            return;
        }
        if (stringExtra.startsWith("折叠后视镜")) {
            sendVoiceWinBenchiCarKey(11, 0);
        } else if (stringExtra.startsWith("打开所有车窗")) {
            sendVoiceWinBenchiCarKey(15, 0);
        } else if (stringExtra.startsWith("关闭所有车窗")) {
            sendVoiceWinBenchiCarKey(16, 0);
        }
    }
}
