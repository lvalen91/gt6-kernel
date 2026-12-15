package com.szchoiceway.canbus.cs75;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.AirButtonTag;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class BnrCS75Can extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_AIR_SEAT_STATE_INFO_CMD_BNR = 19;
    public static final byte CAN_AIR_STE_INFO_CMD_BNR = 50;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 58;
    public static final byte CAN_BOCHE_INFO_CMD_BNR = 12;
    public static final byte CAN_CAR_BASIC_INFO_CMD_sanling = 36;
    public static final byte CAN_CAR_SET_INFO_CMD_BNR = 102;
    public static final byte CAN_CAR_SPEED_CMD_sanling = 22;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 22;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_GONGFANG_STATE_CMD_sanling = 23;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_LEFT_RIGHT_RADAR_INFO_CMD_BNR = 11;
    public static final byte CAN_SET_STATE_CMD_sanling = -48;
    public static final byte CAN_SOFT_VERSION_INFO_CMD_sanling = 48;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 48;
    public static final byte CAN_TURN_LIGHT_INFO_CMD_BNR = 82;
    public static final byte CAN_TURN_RIGHT_INFO_CMD_BNR = 103;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 80;
    public static final byte CAN_VERSION_CMD = -1;
    public static final byte CAN_WHEEL_DERECTION_KEY_CMD_sanling = 32;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final String TAG = "BnrCS75Can";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_REQUEST_SPEED_ENGINH_INFO_EVT = 4232;
    private static final int WHAT_REQUEST_SPEED_INFO_EVT = 4240;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static int mCurLamp;
    private boolean bSimple360Switch;
    int downUpState;
    private int iLeftTempVal;
    int iOutsideTmpBK;
    public int[] iRadarArray;
    private int iRightTempVal;
    private Handler mHandler;
    private boolean mHasFrontRadar;
    private boolean mIsManualAir;
    private boolean mLeftLightOn;
    private boolean mRightLightOn;
    int mScreenHeight;
    int mScreenWidth;
    private int mSendNun;
    private boolean mShowRearAir;
    int mX;
    int mXpos;
    int mY;
    int mYpos;
    public int m_byRearLeftTemp;
    private View mlytHighLanderRearAir;
    private String outsideTempOld;
    private static byte[] mAirDataold = new byte[9];
    private static byte[] mAirData = new byte[9];
    private static byte[] mSeatData = new byte[14];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];
    private static final String[] StrAirTempList = {"16.0℃", "17.0℃", "18.0℃", "19.0℃", "20.0℃", "21.0℃", "22.0℃", "23.0℃", "24.0℃", "25.0℃", "26.0℃", "27.0℃", "28.0℃", "29.0℃", "30.0℃", "31.0℃"};
    private static PowerEntity powerEntity = new PowerEntity();
    public static byte mbyCarStateData = 0;

    static /* synthetic */ int access$208(BnrCS75Can bnrCS75Can) {
        int i = bnrCS75Can.mSendNun;
        bnrCS75Can.mSendNun = i + 1;
        return i;
    }

    public static PowerEntity getpowerEntity() {
        return powerEntity;
    }

    public BnrCS75Can(Context context) {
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
        this.mHasFrontRadar = false;
        this.mSendNun = 0;
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.cs75.BnrCS75Can.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    BnrCS75Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    BnrCS75Can.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != BnrCS75Can.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                try {
                    if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                        BnrCS75Can.this.sendQToCan((byte) 41, (byte) 0);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                if (BnrCS75Can.this.mSendNun < 10) {
                    BnrCS75Can.this.SendCmdLstToCanbus(new byte[]{-112, 1, -1});
                    BnrCS75Can.access$208(BnrCS75Can.this);
                }
                BnrCS75Can.this.mHandler.removeMessages(BnrCS75Can.WHAT_SEND_CAN_SYS_TIME_EVT);
                BnrCS75Can.this.mHandler.sendEmptyMessageDelayed(BnrCS75Can.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                if (BnrCS75Can.this.bFirstPowerOn) {
                    BnrCS75Can.this.bFirstPowerOn = false;
                    BnrCS75Can.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    byte[] bArr = {-30, 1, 0};
                    if (BnrCS75Can.this.mLogoType == 332 && BnrCS75Can.this.mCarYear == 1) {
                        bArr[2] = 2;
                    } else if (BnrCS75Can.this.mLogoType == 332 && BnrCS75Can.this.mCarYear == 0) {
                        bArr[2] = 0;
                    } else if (BnrCS75Can.this.mLogoType == 2320 || BnrCS75Can.this.mLogoType == 335) {
                        bArr[2] = 4;
                    }
                    BnrCS75Can.this.SendCmdLstToCanbus(bArr);
                    BnrCS75Can.this.sendQToCan((byte) 33, (byte) 0);
                    BnrCS75Can.this.sendQToCan((byte) 58, (byte) 0);
                    if (BnrCS75Can.this.mCarType == 127 || BnrCS75Can.this.mCarType == 126) {
                        BnrCS75Can.this.sendQToCan((byte) 22, (byte) 0);
                        BnrCS75Can.this.sendQToCan((byte) 23, (byte) 0);
                    }
                }
            }
        };
        if (this.mAirSupplierID == 1 || this.mAirSupplierID == 2) {
            int[] iArr = this.iRadarArray;
            iArr[0] = 160;
            iArr[1] = 150;
            iArr[2] = 100;
            iArr[3] = 50;
            iArr[4] = 110;
        } else {
            int[] iArr2 = this.iRadarArray;
            iArr2[0] = 160;
            iArr2[1] = 30;
            iArr2[2] = 60;
            iArr2[3] = 90;
            iArr2[4] = 110;
        }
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
    public int getAirLayoutId() {
        Log.i(TAG, "getAirLayoutId: mCarType == " + this.mLogoType);
        if (this.mCarType == 8400 || this.mCarType == 8300) {
            return R.layout.cx70_activity_air_main;
        }
        if (this.mLogoType == 335) {
            if (this.mCarYear == 0) {
                return R.layout.activity_air_cs95_with_seathot_hi;
            }
            if (this.mCarYear == 1) {
                return R.layout.activity_air_cs95_seathot_hi;
            }
        }
        return R.layout.cs75_activity_air_main;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
        if (this.mCarType == 243 || this.mCarType == 242 || this.mCarType == 73 || this.mCarType == 74 || this.mCarType == 75) {
            if (this.mAirSupplierID == 1 || this.mAirSupplierID == 17) {
                displayView(100, true);
            } else {
                displayView(38, false);
            }
            this.mRefreshTypeMap.put(12, new AirButtonTag(100));
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendSysRTCTimerToCan() {
        byte[] bArr = {-123, 6, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        calendar.get(11);
        calendar.get(12);
        calendar.get(13);
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        calendar.get(9);
        bArr[2] = (byte) ((i <= 2000 ? 0 : i - 2000) & 255);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        if (DateFormat.is24HourFormat(this.mContext)) {
            bArr[5] = (byte) calendar.get(11);
        } else {
            bArr[5] = (byte) (((byte) calendar.get(10)) | (-128));
        }
        bArr[6] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byItemArgument) {
        byte[] bArr = {-112, 2, 51, 0};
        bArr[2] = byItem;
        bArr[3] = byItemArgument;
        SendCmdLstToCanbus(bArr);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.cs75.BnrCS75Can.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    BnrCS75Can.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.cs75.BnrCS75Can.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                BnrCS75Can.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                if (BnrCS75Can.this.mCarType == 127 || BnrCS75Can.this.mCarType == 126) {
                                    processCmd_sanling(bArr);
                                } else {
                                    processCmd(bArr);
                                }
                            } catch (Exception e) {
                                Log.i(BnrCS75Can.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -1) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 12) {
                                OnHandleCanBoCheCmd(bydata);
                                return;
                            }
                            if (b == 19) {
                                OnHandleCanSeatHotCmd(bydata);
                                return;
                            }
                            if (b == 22) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                if (BnrCS75Can.this.mLogoType == 335) {
                                    Intent intent = new Intent(EventUtils.ACTION_CS95_360CAMERA_INFO_EVT);
                                    intent.putExtra(EventUtils.ZXW_CS95_360_CAR_INFO_EVT_EXTRA, bydata[3] & 255);
                                    BnrCS75Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                    return;
                                } else {
                                    if (BnrCS75Can.this.mLogoType != 2320) {
                                        OnHandleCanTurnLightCmd(bydata);
                                        return;
                                    }
                                    return;
                                }
                            }
                            if (b == 50) {
                                OnHandleAirSetCmd(bydata);
                                return;
                            }
                            if (b == 58) {
                                OnHandleCanBasicStatusCmd(bydata);
                                return;
                            }
                            if (b == 80) {
                                OnHandleCanCarEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b == 102) {
                                OnHandleCarSetInfoCmd(bydata);
                                return;
                            }
                            if (b != 103) {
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
                                }
                                return;
                            }
                            if (BnrCS75Can.this.mLogoType == 2320 || BnrCS75Can.this.mLogoType == 335) {
                                if (BnrCS75Can.this.mLogoType == 335) {
                                    return;
                                }
                                OnHandleTurnRightInfoCmd(bydata);
                            } else if (BnrCS75Can.this.mCarType == 8400 || BnrCS75Can.this.mCarType == 8300) {
                                OnHandleTurnRightInfoCmd(bydata);
                            }
                        }

                        public void OnHandleCanBoCheCmd(byte[] bydata) {
                            Log.i(BnrCS75Can.TAG, "OnHandleCanBoCheCmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent("Cs95_boche");
                            intent.putExtra("Cs95_boche_data", bydata);
                            BnrCS75Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanSeatHotCmd(byte[] bydata) {
                            BnrCS75Can.this.mCarAirState.bLeftSeatHotLevel = bydata[3] & 15;
                            BnrCS75Can.this.mCarAirState.byLeftColdLevel = (bydata[3] >> 4) & 15;
                            BnrCS75Can.this.mCarAirState.bRightSeatHotLevel = bydata[4] & 15;
                            BnrCS75Can.this.mCarAirState.byRightColdLevel = (bydata[4] >> 4) & 15;
                            BnrCS75Can.this.mBaseHandler.sendEmptyMessage(4096);
                        }

                        public void OnHandleAirSetCmd(byte[] bydata) {
                            if (bydata == null) {
                                return;
                            }
                            Intent intent = new Intent(EventUtils.CS75_CAR_SET_INFO_CMD);
                            intent.putExtra(EventUtils.CS75_CAR_SET_INFO, bydata);
                            BnrCS75Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleTurnRightInfoCmd(byte[] bydata) {
                            Log.i(BnrCS75Can.TAG, "OnHandleTurnRightInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null) {
                                return;
                            }
                            int i = bydata[3] & 3;
                            if (BnrCS75Can.this.mLogoType == 335) {
                                if (BnrCS75Can.this.mHasFrontRadar) {
                                    return;
                                }
                                if (i == 1) {
                                    i = 2;
                                }
                            }
                            if (i == 2) {
                                Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                BnrCS75Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            } else {
                                Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                BnrCS75Can.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCarSetInfoCmd(byte[] bydata) {
                            if (bydata == null) {
                                return;
                            }
                            Intent intent = new Intent(EventUtils.CS75_CAR_SET_INFO_CMD);
                            intent.putExtra(EventUtils.CS75_CAR_SET_INFO, bydata);
                            BnrCS75Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            BnrCS75Can.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                            BnrCS75Can.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            byte[] bArr = {(byte) BnrCS75Can.this.iCarSpeed, bydata[3], bydata[4]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BnrCS75Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            Log.i(BnrCS75Can.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(BnrCS75Can.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if ((bydata[3] & 128) > 0) {
                                Log.i(BnrCS75Can.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(BnrCS75Can.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, bydata[3] & 128);
                            BnrCS75Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = (SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData) / EventUtils.CARTYPE_GM_X;
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON(i / EventUtils.CARTYPE_GM_X, 7);
                            }
                            if (BaseCanNew.mApp != null) {
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(BnrCS75Can.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            ArrayCopyUtil.arraycopy(bydata, 3, BaseCanNew.m_stBackRadarInfo, 0, 4);
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) BnrCS75Can.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) BnrCS75Can.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) BnrCS75Can.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) BnrCS75Can.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(BnrCS75Can.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(BnrCS75Can.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) BnrCS75Can.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) BnrCS75Can.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) BnrCS75Can.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) BnrCS75Can.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(BnrCS75Can.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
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
                                    Log.i(BnrCS75Can.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                            if (BnrCS75Can.this.mLogoType == 335) {
                                                BaseCanNew.g_byKeyVal = 2;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 3;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            if (BnrCS75Can.this.mLogoType == 335) {
                                                BaseCanNew.g_byKeyVal = 3;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 2;
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 22;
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
                                } else if (BaseCanNew.iCanCar_button == 4) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        if (BnrCS75Can.this.mLogoType == 335) {
                                            BaseCanNew.g_byKeyVal = 8;
                                        } else {
                                            BaseCanNew.g_byKeyVal = 7;
                                        }
                                    }
                                } else if (BaseCanNew.iCanCar_button == 3) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        if (BnrCS75Can.this.mLogoType == 335) {
                                            BaseCanNew.g_byKeyVal = 7;
                                        } else {
                                            BaseCanNew.g_byKeyVal = 8;
                                        }
                                    }
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            if (BaseCanNew.mApp != null) {
                                BnrCS75Can.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(BnrCS75Can.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 255);
                            if ((bydata[3] & 1) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2) & 255);
                            }
                            if ((bydata[3] & 2) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if ((bydata[3] & 4) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if ((bydata[3] & 8) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if ((bydata[3] & 16) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if ((bydata[3] & 32) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            BnrCS75Can.m_stBasicInfo.iRemainMaintenanceMile = ((bydata[4] & 255) * 256) + (bydata[5] & 255);
                            Log.i(BnrCS75Can.TAG, "m_stBasicInfo.iRemainMaintenanceMile: " + BnrCS75Can.m_stBasicInfo.iRemainMaintenanceMile);
                            Log.i(BnrCS75Can.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if (bydata.length > 7) {
                                if ((bydata[6] & 128) > 0) {
                                    BnrCS75Can.m_stBasicInfo.mCS75BackMirror = 1;
                                } else {
                                    BnrCS75Can.m_stBasicInfo.mCS75BackMirror = 0;
                                }
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                BnrCS75Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            BnrCS75Can.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String string;
                            String string2;
                            String string3;
                            boolean z;
                            if (BnrCS75Can.this.mAirSupplierID == 1 && bydata != null) {
                                boolean z2 = false;
                                if (BnrCS75Can.this.mLogoType == 316) {
                                    if ((bydata[3] & 32) > 0) {
                                        BnrCS75Can.this.mCarAirState.bAcMax = true;
                                    } else {
                                        BnrCS75Can.this.mCarAirState.bAcMax = false;
                                    }
                                }
                                if ((bydata[3] & 32) > 0) {
                                    BnrCS75Can.this.mCarAirState.bDualOn = true;
                                } else {
                                    BnrCS75Can.this.mCarAirState.bDualOn = false;
                                }
                                if ((bydata[3] & 16) > 0) {
                                    BnrCS75Can.this.mCarAirState.bSmallAutoOn = true;
                                } else {
                                    BnrCS75Can.this.mCarAirState.bSmallAutoOn = false;
                                }
                                if ((bydata[3] & 8) > 0) {
                                    BnrCS75Can.this.mCarAirState.bAcOn = true;
                                } else {
                                    BnrCS75Can.this.mCarAirState.bAcOn = false;
                                }
                                if ((bydata[3] & 4) > 0) {
                                    BnrCS75Can.this.mCarAirState.bOutCircleOn = true;
                                } else {
                                    BnrCS75Can.this.mCarAirState.bOutCircleOn = false;
                                }
                                if ((bydata[3] & 2) > 0) {
                                    BnrCS75Can.this.mCarAirState.bMaxFrontOn = true;
                                } else {
                                    BnrCS75Can.this.mCarAirState.bMaxFrontOn = false;
                                }
                                if ((bydata[3] & 1) > 0) {
                                    BnrCS75Can.this.mCarAirState.bRearOn = true;
                                } else {
                                    BnrCS75Can.this.mCarAirState.bRearOn = false;
                                }
                                BnrCS75Can.this.mCarAirState.byFunStrength = bydata[4] & 255;
                                if (BnrCS75Can.this.mCarType == 332 || BnrCS75Can.this.mCarType == 2320) {
                                    BnrCS75Can.this.mCarAirState.byMaxFunStrengthStall = 8;
                                }
                                if (BnrCS75Can.this.mCarAirState.byFunStrength == 0) {
                                    BnrCS75Can.this.mCarAirState.bAirOn = false;
                                } else {
                                    BnrCS75Can.this.mCarAirState.bAirOn = true;
                                }
                                if ((bydata[8] & 128) > 0) {
                                    BnrCS75Can.this.mCarAirState.bRearAirOn = true;
                                } else {
                                    BnrCS75Can.this.mCarAirState.bRearAirOn = false;
                                }
                                if ((bydata[8] & 64) > 0) {
                                    BnrCS75Can.this.mCarAirState.bRearAutoOn = true;
                                } else {
                                    BnrCS75Can.this.mCarAirState.bRearAutoOn = false;
                                }
                                Log.i(BnrCS75Can.TAG, "OnHandleCanAirCmd: ((bydata[8]>>4)&0x03) == " + ((bydata[8] >> 4) & 3));
                                if (((bydata[8] >> 4) & 3) == 0) {
                                    BnrCS75Can.this.mCarAirState.bRearFunDirectLevel = true;
                                    BnrCS75Can.this.mCarAirState.bRearFunDirectFoot = false;
                                } else if (((bydata[8] >> 4) & 3) == 1) {
                                    BnrCS75Can.this.mCarAirState.bRearFunDirectLevel = true;
                                    BnrCS75Can.this.mCarAirState.bRearFunDirectFoot = true;
                                } else if (((bydata[8] >> 4) & 3) == 2) {
                                    BnrCS75Can.this.mCarAirState.bRearFunDirectLevel = false;
                                    BnrCS75Can.this.mCarAirState.bRearFunDirectFoot = true;
                                }
                                BnrCS75Can.this.mCarAirState.byRearFunStrength = bydata[9] & 255;
                                if (BnrCS75Can.this.mCarType == 332) {
                                    BnrCS75Can.this.mCarAirState.bRearMaxFanLevel = 8;
                                }
                                if (BnrCS75Can.this.mCarAirState.byRearFunStrength == 0) {
                                    BnrCS75Can.this.mCarAirState.bRearAirOn = false;
                                } else {
                                    BnrCS75Can.this.mCarAirState.bRearAirOn = true;
                                }
                                int i = bydata[10] & 255;
                                if (i == 0) {
                                    string = BnrCS75Can.this.mContext.getString(R.string.lbl_lo);
                                } else if (i == 255) {
                                    string = BnrCS75Can.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string = (i < 1 || i > 254) ? "" : ((((double) (i - 1)) * 0.5d) + 18.0d) + "℃";
                                }
                                if (BaseCanNew.mApp != null) {
                                    string = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string, BnrCS75Can.this.mbTmpUnitC);
                                }
                                BnrCS75Can.this.mCarAirState.m_byRearLeftTemp = string;
                                if (bydata[5] == 0) {
                                    BnrCS75Can.this.mCarAirState.bFunDirectHead = false;
                                    BnrCS75Can.this.mCarAirState.bFunDirectLevel = true;
                                    BnrCS75Can.this.mCarAirState.bFunDirectFoot = false;
                                } else if (bydata[5] == 1) {
                                    BnrCS75Can.this.mCarAirState.bFunDirectHead = false;
                                    BnrCS75Can.this.mCarAirState.bFunDirectLevel = true;
                                    BnrCS75Can.this.mCarAirState.bFunDirectFoot = true;
                                } else if (bydata[5] == 2) {
                                    BnrCS75Can.this.mCarAirState.bFunDirectHead = false;
                                    BnrCS75Can.this.mCarAirState.bFunDirectLevel = false;
                                    BnrCS75Can.this.mCarAirState.bFunDirectFoot = true;
                                } else if (bydata[5] == 3) {
                                    BnrCS75Can.this.mCarAirState.bFunDirectHead = true;
                                    BnrCS75Can.this.mCarAirState.bFunDirectLevel = false;
                                    BnrCS75Can.this.mCarAirState.bFunDirectFoot = false;
                                } else if (bydata[5] == 4) {
                                    BnrCS75Can.this.mCarAirState.bFunDirectHead = true;
                                    BnrCS75Can.this.mCarAirState.bFunDirectLevel = false;
                                    BnrCS75Can.this.mCarAirState.bFunDirectFoot = true;
                                } else {
                                    BnrCS75Can.this.mCarAirState.bFunDirectHead = false;
                                    BnrCS75Can.this.mCarAirState.bFunDirectLevel = false;
                                    BnrCS75Can.this.mCarAirState.bFunDirectFoot = false;
                                }
                                int i2 = bydata[6] & 255;
                                if (i2 == 0) {
                                    string2 = BnrCS75Can.this.mContext.getString(R.string.lbl_lo);
                                } else if (i2 == 255) {
                                    string2 = BnrCS75Can.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string2 = (i2 < 1 || i2 > 254) ? "" : ((((double) (i2 - 1)) * 0.5d) + 18.0d) + "℃";
                                }
                                if (BaseCanNew.mApp != null) {
                                    string2 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string2, BnrCS75Can.this.mbTmpUnitC);
                                }
                                BnrCS75Can.this.mCarAirState.m_byLeftTemp = string2;
                                int i3 = (bydata.length > 7 && BnrCS75Can.this.mLogoType == 335 && BnrCS75Can.this.mCarYear == 1) ? bydata[7] & 255 : 0;
                                if (i3 == 0) {
                                    string3 = BnrCS75Can.this.mContext.getString(R.string.lbl_lo);
                                } else if (i3 == 255) {
                                    string3 = BnrCS75Can.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string3 = (i3 < 1 || i3 > 254) ? "" : ((((double) (i3 - 1)) * 0.5d) + 18.0d) + "℃";
                                }
                                if (BaseCanNew.mApp != null) {
                                    string3 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string3, BnrCS75Can.this.mbTmpUnitC);
                                }
                                if (BnrCS75Can.this.mLogoType != 335 || BnrCS75Can.this.mCarYear != 1) {
                                    string3 = BnrCS75Can.this.mCarAirState.m_byLeftTemp;
                                }
                                BnrCS75Can.this.mCarAirState.m_byRighTemp = string3;
                                if (BnrCS75Can.this.mCarType == 332 && BnrCS75Can.this.mCarYear == 0 && BnrCS75Can.this.mLogoType != 335) {
                                    String string4 = (i2 < 1 || i2 > 15) ? i2 == 16 ? BnrCS75Can.this.mContext.getString(R.string.lbl_hi) : string2 : BnrCS75Can.StrAirTempList[i2 - 1];
                                    if (!BnrCS75Can.this.mCarAirState.bAirOn) {
                                        string4 = "";
                                    }
                                    BnrCS75Can.this.mCarAirState.m_byLeftTemp = string4;
                                    z = true;
                                    if (i2 >= 1 && i2 <= 15) {
                                        string3 = BnrCS75Can.StrAirTempList[i2 - 1];
                                    } else if (i2 == 16) {
                                        string3 = BnrCS75Can.this.mContext.getString(R.string.lbl_hi);
                                    }
                                    if (!BnrCS75Can.this.mCarAirState.bAirOn) {
                                        string3 = "";
                                    }
                                    BnrCS75Can.this.mCarAirState.m_byRighTemp = string3;
                                } else {
                                    z = true;
                                }
                                if (!BnrCS75Can.this.mCarAirState.bAirOn) {
                                    BnrCS75Can.this.mCarAirState.bMaxFrontOn = false;
                                    BnrCS75Can.this.mCarAirState.bHuaFenOn = false;
                                    BnrCS75Can.this.mCarAirState.bAcMax = false;
                                    BnrCS75Can.this.mCarAirState.bDualOn = false;
                                    BnrCS75Can.this.mCarAirState.bAcOn = false;
                                    BnrCS75Can.this.mCarAirState.bSmallAutoOn = false;
                                    BnrCS75Can.this.mCarAirState.bFunDirectHead = false;
                                    BnrCS75Can.this.mCarAirState.bFunDirectLevel = false;
                                    BnrCS75Can.this.mCarAirState.bFunDirectFoot = false;
                                    BnrCS75Can.this.mCarAirState.m_byRighTemp = "";
                                    BnrCS75Can.this.mCarAirState.m_byLeftTemp = "";
                                }
                                if (!BnrCS75Can.this.mCarAirState.bRearAirOn) {
                                    BnrCS75Can.this.mCarAirState.bRearAutoOn = false;
                                    BnrCS75Can.this.mCarAirState.bRearFunDirectLevel = false;
                                    BnrCS75Can.this.mCarAirState.bRearFunDirectFoot = false;
                                    BnrCS75Can.this.mCarAirState.m_byRearLeftTemp = "";
                                }
                                boolean z3 = false;
                                for (int i4 = 0; i4 < 8; i4++) {
                                    if (bydata[i4] != BnrCS75Can.mAirDataold[i4]) {
                                        z3 = z;
                                    }
                                    BnrCS75Can.mAirDataold[i4] = bydata[i4];
                                }
                                if (BaseCanNew.bFirstRecAir) {
                                    BaseCanNew.bFirstRecAir = false;
                                } else {
                                    z2 = z3;
                                }
                                BnrCS75Can.this.mBaseHandler.sendEmptyMessage(4096);
                                if (BnrCS75Can.this.mLogoType == 316 && z2) {
                                    BnrCS75Can.this.mBaseHandler.sendEmptyMessage(4099);
                                    Log.i(BnrCS75Can.TAG, "OnHandleCanAirCmd_Crown_old: brefreshUI");
                                }
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            BnrCS75Can bnrCS75Can = BnrCS75Can.this;
                            stBasicInfo stbasicinfo = BnrCS75Can.m_stBasicInfo;
                            int i = (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)) / 16;
                            stbasicinfo.iSpeedVal = i;
                            bnrCS75Can.iCarSpeed = i;
                            if (BnrCS75Can.this.iCarSpeed > 240) {
                                BnrCS75Can.this.iCarSpeed = 0;
                            }
                            byte[] bArr = {(byte) BnrCS75Can.this.iCarSpeed, BnrCS75Can.this.byEngineSpeedH, BnrCS75Can.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BnrCS75Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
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

                        private void processCmd_sanling(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -48) {
                                onHandle_CAN_SET_STATE_sanling(bydata);
                                return;
                            }
                            if (b == 32) {
                                onHandle_CAN_WHEEL_DERECTION_KEY_CMD_sanling(bydata);
                                return;
                            }
                            if (b == 36) {
                                onHandle_CAN_CAR_BASIC_INFO_CMD_sanling(bydata);
                                return;
                            }
                            if (b == 48) {
                                onHandle_CAN_SOFT_VERSION_INFO_CMD_sanling(bydata);
                            } else if (b == 22) {
                                onHandle_CAN_CAR_SPEED_CMD_sanling(bydata);
                            } else {
                                if (b != 23) {
                                    return;
                                }
                                onHandle_CAN_POWER_AMPLIFIER_STATE_CMD_sanling(bydata);
                            }
                        }

                        private void onHandle_CAN_POWER_AMPLIFIER_STATE_CMD_sanling(byte[] bydata) {
                            Log.i(BnrCS75Can.TAG, "onHandle_CAN_POWER_AMPLIFIER_STATE_CMD_sanling:----------------------------- ");
                            BnrCS75Can.powerEntity.currentFAD = (bydata[3] & 255) - 11;
                            Log.e(BnrCS75Can.TAG, BnrCS75Can.powerEntity.currentFAD + "------------------");
                            BnrCS75Can.powerEntity.currentBAL = (bydata[4] & 255) - 11;
                            BnrCS75Can.powerEntity.equalizer = bydata[5] & 255;
                            BnrCS75Can.powerEntity.currentBASS = (bydata[6] & 255) - 7;
                            BnrCS75Can.powerEntity.currentTRE = (bydata[7] & 255) - 7;
                            BnrCS75Can.powerEntity.currentMTD = (bydata[8] & 255) - 7;
                            BnrCS75Can.powerEntity.currentPUNCH = (bydata[9] & 255) - 5;
                            BnrCS75Can.powerEntity.vol = bydata[10] & 255;
                            BnrCS75Can.powerEntity.currentSurrondType = bydata[11] & 255;
                            BnrCS75Can.powerEntity.currentListenPosition = bydata[12] & 255;
                            BnrCS75Can.powerEntity.currentPrimidiaHD = bydata[13] & 255;
                            BnrCS75Can.powerEntity.currentSCV = bydata[14] & 255;
                            BnrCS75Can.powerEntity.currentDolbyVolume = bydata[15] & 255;
                            BnrCS75Can.powerEntity.powerState = bydata[16] & 1;
                            BnrCS75Can.this.mContext.sendBroadcast(new Intent("com.szchoiceway.canbus.test.PowerEntity"));
                        }

                        private void onHandle_CAN_CAR_SPEED_CMD_sanling(byte[] bydata) {
                            Log.i(BnrCS75Can.TAG, "onHandle_CAN_SET_STATE_sanling:----------------------------- ");
                            byte[] bArr = {(byte) ((((bydata[4] & 255) * 256) + (bydata[3] & 255)) / 100), 0, 0};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            BnrCS75Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        private void onHandle_CAN_SET_STATE_sanling(byte[] bydata) {
                            Log.i(BnrCS75Can.TAG, "onHandle_CAN_SET_STATE_sanling:----------------------------- ");
                            byte b = bydata[3];
                            byte b2 = bydata[4];
                        }

                        private void onHandle_CAN_SOFT_VERSION_INFO_CMD_sanling(byte[] bydata) {
                            Log.i(BnrCS75Can.TAG, "onHandle_CAN_SOFT_VERSION_INFO_CMD_sanling:----------------------------- ");
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(BnrCS75Can.TAG, "strCanVer: " + str);
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCanNew.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        private void onHandle_CAN_CAR_BASIC_INFO_CMD_sanling(byte[] bydata) {
                            Log.i(BnrCS75Can.TAG, "onHandle_CAN_CAR_BASIC_INFO_CMD_sanling:" + EventUtils.bytesToHexString(bydata));
                            BnrCS75Can.mbyCarStateData = (byte) (bydata[4] & 255);
                            if ((bydata[4] & 1) > 0) {
                                BnrCS75Can.mbyCarStateData = (byte) BaseCanNew.BIT_ON(BnrCS75Can.mbyCarStateData, 0);
                            } else {
                                BnrCS75Can.mbyCarStateData = (byte) BaseCanNew.BIT_OFF(BnrCS75Can.mbyCarStateData, 0);
                            }
                            if ((bydata[4] & 2) > 0) {
                                BnrCS75Can.mbyCarStateData = (byte) BaseCanNew.BIT_ON(BnrCS75Can.mbyCarStateData, 1);
                            } else {
                                BnrCS75Can.mbyCarStateData = (byte) BaseCanNew.BIT_OFF(BnrCS75Can.mbyCarStateData, 1);
                            }
                            if ((bydata[4] & 4) > 0) {
                                BnrCS75Can.mbyCarStateData = (byte) BaseCanNew.BIT_ON(BnrCS75Can.mbyCarStateData, 2);
                            } else {
                                BnrCS75Can.mbyCarStateData = (byte) BaseCanNew.BIT_OFF(BnrCS75Can.mbyCarStateData, 2);
                            }
                            Intent intent = new Intent(EventUtils.CAR_STATE_INFO);
                            intent.putExtra(EventUtils.CAR_STATE_INFO, BnrCS75Can.mbyCarStateData);
                            BnrCS75Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        private void onHandle_CAN_WHEEL_DERECTION_KEY_CMD_sanling(byte[] bydata) {
                            Log.i(BnrCS75Can.TAG, "onHandle_CAN_WHEEL_DERECTION_KEY_CMD_sanli " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(BnrCS75Can.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                        } else if (BaseCanNew.iCanCar_button == 8 || BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 22;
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
                                } else if (BaseCanNew.iCanCar_button == 4) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 7;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 3) {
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
                            if (BaseCanNew.mApp != null) {
                                BnrCS75Can.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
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
        if (this.mAirSupplierID == 1) {
            bnrClick(key);
        } else {
            vwClick(key);
        }
    }

    private void vwClick(int key) {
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
                    break;
            }
            return;
        }
        sendVWAirKey(15);
    }

    void sendVWAirKey(int key) {
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.VW_KEY_DATA, key);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    private void bnrClick(int key) {
        if (key == 12) {
            if (this.mLogoType == 8400 || this.mLogoType == 8300) {
                sendBuickAirkey(25, (byte) 1);
                sendBuickAirkey(25, (byte) 0);
            } else if (!this.mCarAirState.bOutCircleOn) {
                sendBuickAirkey(34, (byte) 1);
                SystemClock.sleep(100L);
                sendBuickAirkey(34, (byte) 0);
                return;
            } else {
                sendBuickAirkey(35, (byte) 1);
                SystemClock.sleep(100L);
                sendBuickAirkey(35, (byte) 0);
                return;
            }
        }
        if (key == 40) {
            sendBuickAirkey(28, (byte) 1);
            sendBuickAirkey(28, (byte) 0);
            return;
        }
        if (key == 104) {
            sendBuickAirkey(40, (byte) 1);
            SystemClock.sleep(100L);
            sendBuickAirkey(40, (byte) 0);
            return;
        }
        if (key == 100) {
            sendBuickAirkey(39, (byte) 1);
            SystemClock.sleep(100L);
            sendBuickAirkey(39, (byte) 0);
            return;
        }
        if (key == 101) {
            sendBuickAirkey(43, (byte) 1);
            SystemClock.sleep(100L);
            sendBuickAirkey(43, (byte) 0);
            return;
        }
        int i = 2;
        int i2 = 3;
        switch (key) {
            case 0:
                sendBuickAirkey(1, (byte) 1);
                SystemClock.sleep(100L);
                sendBuickAirkey(1, (byte) 0);
                break;
            case 1:
                sendBuickAirkey(10, (byte) 1);
                SystemClock.sleep(100L);
                sendBuickAirkey(10, (byte) 0);
                break;
            case 2:
                sendBuickAirkey(9, (byte) 1);
                SystemClock.sleep(100L);
                sendBuickAirkey(9, (byte) 0);
                break;
            case 3:
                sendBuickAirkey(3, (byte) 1);
                SystemClock.sleep(100L);
                sendBuickAirkey(3, (byte) 0);
                break;
            case 4:
                sendBuickAirkey(2, (byte) 1);
                SystemClock.sleep(100L);
                sendBuickAirkey(2, (byte) 0);
                break;
            case 5:
                if (this.mAirSupplierID == 1 && this.mLogoType == 335 && this.mCarYear == 1) {
                    i2 = 5;
                }
                sendBuickAirkey(i2, (byte) 1);
                SystemClock.sleep(100L);
                sendBuickAirkey(i2, (byte) 0);
                break;
            case 6:
                if (this.mAirSupplierID == 1 && this.mLogoType == 335 && this.mCarYear == 1) {
                    i = 4;
                }
                sendBuickAirkey(i, (byte) 1);
                SystemClock.sleep(100L);
                sendBuickAirkey(i, (byte) 0);
                break;
            case 7:
                sendBuickAirkey(21, (byte) 1);
                SystemClock.sleep(100L);
                sendBuickAirkey(21, (byte) 0);
                break;
            case 8:
                sendBuickAirkey(23, (byte) 1);
                SystemClock.sleep(100L);
                sendBuickAirkey(23, (byte) 0);
                break;
            case 9:
                sendBuickAirkey(24, (byte) 1);
                SystemClock.sleep(100L);
                sendBuickAirkey(24, (byte) 0);
                break;
            case 10:
                sendBuickAirkey(16, (byte) 1);
                SystemClock.sleep(100L);
                sendBuickAirkey(16, (byte) 0);
                break;
            default:
                switch (key) {
                    case 14:
                        sendBuickAirkey(27, (byte) 1);
                        SystemClock.sleep(100L);
                        sendBuickAirkey(27, (byte) 0);
                        break;
                    case 15:
                        sendBuickAirkey(19, (byte) 1);
                        SystemClock.sleep(100L);
                        sendBuickAirkey(19, (byte) 0);
                        break;
                    case 16:
                        sendBuickAirkey(20, (byte) 1);
                        SystemClock.sleep(100L);
                        sendBuickAirkey(20, (byte) 0);
                        break;
                    case 17:
                        sendBuickAirkey(12, (byte) 1);
                        sendBuickAirkey(12, (byte) 0);
                        break;
                    case 18:
                        sendBuickAirkey(11, (byte) 1);
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        sendBuickAirkey(11, (byte) 0);
                        break;
                    case 19:
                        sendBuickAirkey(14, (byte) 1);
                        sendBuickAirkey(14, (byte) 0);
                        break;
                    case 20:
                        sendBuickAirkey(13, (byte) 1);
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                        sendBuickAirkey(13, (byte) 0);
                        break;
                    case 21:
                        sendBuickAirkey(36, (byte) 1);
                        SystemClock.sleep(100L);
                        sendBuickAirkey(36, (byte) 0);
                        break;
                    case 22:
                        sendBuickAirkey(18, (byte) 1);
                        SystemClock.sleep(100L);
                        sendBuickAirkey(18, (byte) 0);
                        break;
                    case 23:
                        sendBuickAirkey(7, (byte) 1);
                        SystemClock.sleep(100L);
                        sendBuickAirkey(7, (byte) 0);
                        break;
                    case 24:
                        sendBuickAirkey(8, (byte) 1);
                        SystemClock.sleep(100L);
                        sendBuickAirkey(8, (byte) 0);
                        break;
                    case 25:
                        sendBuickAirkey(32, (byte) 1);
                        SystemClock.sleep(100L);
                        sendBuickAirkey(32, (byte) 0);
                        break;
                    default:
                        switch (key) {
                            case 27:
                                sendBuickAirkey(33, (byte) 1);
                                SystemClock.sleep(100L);
                                sendBuickAirkey(33, (byte) 0);
                                break;
                            case 28:
                                sendBuickAirkey(41, (byte) 1);
                                SystemClock.sleep(100L);
                                sendBuickAirkey(41, (byte) 0);
                                break;
                            case 29:
                                sendBuickAirkey(42, (byte) 1);
                                SystemClock.sleep(100L);
                                sendBuickAirkey(42, (byte) 0);
                                break;
                            case 30:
                                sendBuickAirkey(44, (byte) 1);
                                SystemClock.sleep(100L);
                                sendBuickAirkey(44, (byte) 0);
                                break;
                            case 31:
                                sendBuickAirkey(45, (byte) 1);
                                SystemClock.sleep(100L);
                                sendBuickAirkey(45, (byte) 0);
                                break;
                        }
                        break;
                }
                break;
        }
    }

    void sendBuickAirkey(int key, byte keyState) {
        SendCmdLstToCanbus(new byte[]{-32, 2, (byte) (key & 255), keyState}, true);
    }

    public void SendCmdLstToCanbus(byte[] czData, boolean mIsWXSP) {
        byte[] bArr;
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr2 = new byte[length];
        int i = 0;
        bArr2[0] = 46;
        int i2 = 0;
        while (i2 < czData.length) {
            int i3 = i2 + 1;
            bArr2[i3] = czData[i2];
            i2 = i3;
        }
        byte b = 0;
        for (int i4 = 1; i4 < czData.length + 1; i4++) {
            b = (byte) (b + bArr2[i4]);
        }
        bArr2[czData.length + 1] = (byte) (b ^ 255);
        if (mIsWXSP) {
            bArr = new byte[length + 2];
            bArr[0] = 13;
            bArr[1] = 8;
            while (i < length) {
                bArr[i + 2] = bArr2[i];
                i++;
            }
        } else {
            bArr = new byte[length + 1];
            bArr[0] = 48;
            while (i < length) {
                int i5 = i + 1;
                bArr[i5] = bArr2[i];
                i = i5;
            }
        }
        try {
            if (mApp == null || mApp.getEvtService() == null || bArr == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleAUTONAVIInfoEvent(Intent intent) {
        int intExtra = intent.getIntExtra("KEY_TYPE", 0);
        int intExtra2 = intent.getIntExtra(GuideInfoExtraKey.EXTRA_STATE, 0);
        if (intExtra != 10001) {
            if (intExtra2 == 9 || intExtra2 == 12) {
                SendCmdLstToCanbus(new byte[]{-124, 8, 0, 0, 0, 0, 0, 0, 0, 0});
                return;
            }
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            int i = extras.getInt("TYPE");
            Log.i(TAG, "type *** = " + i);
            if (i == 1 || i == 0) {
                byte[] bArr = {-124, 8, 0, 0, 0, 0, 0, 0, 0, 0};
                extras.getString("CUR_ROAD_NAME");
                extras.getString("NEXT_ROAD_NAME");
                int i2 = extras.getInt("ICON");
                int i3 = extras.getInt("ROUTE_REMAIN_DIS");
                extras.getInt("ROUTE_REMAIN_TIME");
                extras.getInt("ROUTE_ALL_TIME");
                int i4 = extras.getInt("SEG_REMAIN_DIS");
                extras.getInt("CAR_DIRECTION");
                if (i2 < 0 || i2 > 32) {
                    bArr[2] = -1;
                } else {
                    bArr[2] = (byte) i2;
                }
                switch (i2) {
                    case 2:
                        bArr[2] = 13;
                        break;
                    case 3:
                        bArr[2] = 8;
                        break;
                    case 4:
                        bArr[2] = 12;
                        break;
                    case 5:
                        bArr[2] = 7;
                        break;
                    case 6:
                        bArr[2] = 11;
                        break;
                    case 7:
                        bArr[2] = 6;
                        break;
                    case 8:
                        bArr[2] = 10;
                        break;
                    case 9:
                        bArr[2] = 9;
                        break;
                    case 10:
                    default:
                        bArr[2] = -1;
                        break;
                    case 11:
                        bArr[2] = 2;
                        break;
                    case 12:
                        bArr[2] = 14;
                        break;
                    case 13:
                        bArr[2] = 1;
                        break;
                    case 14:
                        bArr[2] = 5;
                        break;
                    case 15:
                        bArr[2] = 15;
                        break;
                    case 16:
                        bArr[2] = 3;
                        break;
                }
                bArr[5] = (byte) ((i4 >> 16) & 255);
                bArr[4] = (byte) ((i4 >> 8) & 255);
                bArr[3] = (byte) (i4 & 255);
                bArr[8] = (byte) ((i3 >> 16) & 255);
                bArr[7] = (byte) ((i3 >> 8) & 255);
                bArr[6] = (byte) (i3 & 255);
                if (intExtra2 == 9 || intExtra2 == 12) {
                    bArr[9] = 0;
                } else {
                    bArr[9] = 1;
                }
                SendCmdLstToCanbus(bArr);
            }
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void paraseAirDataFromBroadcast(byte[] bydata) {
        String string;
        String string2;
        try {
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
            if (i5 >= 0 && i5 <= 7) {
                this.mCarAirState.byFunStrength = i5;
            }
            if (i5 == 0) {
                this.mCarAirState.m_byLeftTemp = "";
                this.mCarAirState.m_byRighTemp = "";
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
            if (this.mCustomerType == 2) {
                if ((bydata[4] & 128) > 0) {
                    this.mCarAirState.bMaxFrontOn = true;
                } else {
                    this.mCarAirState.bMaxFrontOn = false;
                }
            } else if ((bydata[4] & 32) > 0) {
                this.mCarAirState.bMaxFrontOn = true;
            } else {
                this.mCarAirState.bMaxFrontOn = false;
            }
            if ((bydata[4] & 64) > 0) {
                this.mCarAirState.bRearOn = true;
            } else {
                this.mCarAirState.bRearOn = false;
            }
            if (this.mCarType != 44 && this.mCustomerType != 2) {
                int i6 = bydata[5] & 3;
                if (i6 == 1) {
                    this.mCarAirState.bOutCircleOn = true;
                    return;
                }
                if (i6 == 2) {
                    this.mCarAirState.bOutCircleOn = false;
                    return;
                } else if (i6 == 3) {
                    this.mCarAirState.bOutCircleOn = false;
                    return;
                } else {
                    this.mCarAirState.bOutCircleOn = false;
                    return;
                }
            }
            if ((bydata[4] & 8) > 0) {
                this.mCarAirState.bOutCircleOn = true;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleSendTouchPosEvent(Intent intent) {
        this.mX = intent.getIntExtra("xx", 0);
        this.mY = intent.getIntExtra("yy", 0);
        this.mScreenWidth = intent.getIntExtra("Width", 0);
        this.mScreenHeight = intent.getIntExtra("Height", 0);
        int intExtra = intent.getIntExtra("State", 0);
        this.downUpState = intExtra;
        int i = (int) (((((double) this.mX) * 1.0d) / ((double) this.mScreenWidth)) * 800.0d);
        this.mXpos = i;
        int i2 = (int) (((((double) this.mY) * 1.0d) / ((double) this.mScreenHeight)) * 480.0d);
        this.mYpos = i2;
        sendTouchPos(i, i2, intExtra >= 1);
    }

    void sendTouchPos(int i, int i2, boolean z) {
        SendCmdLstToCanbus(new byte[]{-29, 5, z ? (byte) 1 : (byte) 0, (byte) ((i >> 8) & 255), (byte) (i & 255), (byte) ((i2 >> 8) & 255), (byte) (i2 & 255)});
    }
}
