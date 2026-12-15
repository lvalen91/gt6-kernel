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
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class PathFinderCan extends BaseCanNew {
    public static final byte CAN_360_INFOR_CMD = 64;
    public static final byte CAN_AIR_INFO_CMD = 16;
    public static final byte CAN_AIR_REAR_INFO_CMD = 17;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 50;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_COMMAND_KEY_CMD = 80;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 51;
    public static final byte CAN_KEY_CMD = 18;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 49;
    private static final String TAG = "PathFinderCan";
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
    private static byte[] mAirData = new byte[12];
    private static byte[] mSeatData = new byte[14];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];
    private static byte[] mAirDataold = new byte[9];
    private static byte[] mAirRearDataold = new byte[9];

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_pathfinder_hi;
    }

    public PathFinderCan(Context context) {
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
        this.iRadarArray = new int[9];
        this.iOutsideTmpBK = 0;
        this.miValidMode = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.PathFinderCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    PathFinderCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    PathFinderCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != PathFinderCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                try {
                    if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                        PathFinderCan.this.sendQToCan((byte) 53, (byte) 0);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                PathFinderCan.this.mHandler.removeMessages(PathFinderCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                PathFinderCan.this.mHandler.sendEmptyMessageDelayed(PathFinderCan.WHAT_SEND_CAN_SYS_TIME_EVT, 300L);
                if (PathFinderCan.this.bFirstPowerOn) {
                    PathFinderCan.this.bFirstPowerOn = false;
                    PathFinderCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    PathFinderCan.this.sendQToCan((byte) 48, (byte) 0);
                    PathFinderCan.this.sendQToCan((byte) 36, (byte) 0);
                    PathFinderCan.this.sendQToCan((byte) 38, (byte) 0);
                    PathFinderCan.this.sendQToCan((byte) 40, (byte) 0);
                    PathFinderCan.this.sendQToCan((byte) 42, (byte) 0);
                    PathFinderCan.this.sendQToCan((byte) 49, (byte) 0);
                    PathFinderCan.this.sendQToCan((byte) 50, (byte) 0);
                    PathFinderCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 39, (byte) PathFinderCan.this.mProvider.getRecordInteger(SysProviderOpt.SET_LZ_ALPHA_CLIMATE_TYPE_KEY, 0)});
                }
            }
        };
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
    public void initView() {
        super.initView();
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
            bArr[4] = 0;
        }
        if (calendar.get(9) == 0) {
            bArr[5] = 0;
        } else {
            bArr[5] = 1;
        }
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.PathFinderCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    PathFinderCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.PathFinderCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                PathFinderCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(PathFinderCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 36) {
                                OnHandleCanBasicStatusCmd(bydata);
                                return;
                            }
                            if (b == 64) {
                                OnHandleCan360InfoCmd(bydata);
                                return;
                            }
                            if (b != 80) {
                                switch (b) {
                                    case 16:
                                        OnHandleCanAirCmd(bydata);
                                        break;
                                    case 17:
                                        OnHandleCanAirRearCmd(bydata);
                                        break;
                                    case 18:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 48:
                                                OnHandleCanVersionCmd(bydata);
                                                break;
                                            case 49:
                                                OnHandleCanWheelTrackCmd(bydata);
                                                break;
                                            case 50:
                                                OnHandleCanBackRadarInfoCmd(bydata);
                                                break;
                                            case 51:
                                                OnHandleCanFrontRadarInfoCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanCommandKeyCmd(bydata);
                        }

                        public void OnHandleCan360InfoCmd(byte[] bydata) {
                            Log.i(PathFinderCan.TAG, "OnHandleCan360InfoCmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent(EventUtils.ZXW_ACTION_TULE_360_EVT);
                            intent.putExtra(EventUtils.ZXW_ACTION_TULE_360_EVT_DATA, bydata);
                            PathFinderCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCommandKeyCmd(byte[] bydata) {
                            Log.i(PathFinderCan.TAG, "OnHandleCanCommandKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(PathFinderCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCanNew.receive_can_key_time = 0;
                                if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCanNew.iCanCar_button <= 255) {
                                        if (BaseCanNew.iCanCar_button == 1) {
                                            BaseCanNew.g_byKeyVal = 1;
                                        } else if (BaseCanNew.iCanCar_button == 3) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = 14;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 20;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 55;
                                        } else if (BaseCanNew.iCanCar_button == 11) {
                                            BaseCanNew.g_byKeyVal = 58;
                                        } else if (BaseCanNew.iCanCar_button == 12) {
                                            BaseCanNew.g_byKeyVal = 85;
                                        } else if (BaseCanNew.iCanCar_button == 13 || BaseCanNew.iCanCar_button == 41) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 14 || BaseCanNew.iCanCar_button == 42) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 16) {
                                            BaseCanNew.g_byKeyVal = 18;
                                        } else if (BaseCanNew.iCanCar_button == 17) {
                                            BaseCanNew.g_byKeyVal = 19;
                                        } else if (BaseCanNew.iCanCar_button == 19) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 18) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            } else {
                                byte b = bydata[4];
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(PathFinderCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                PathFinderCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirRearCmd(byte[] bydata) {
                            String string;
                            boolean z = true;
                            if ((bydata[3] & 32) > 0) {
                                PathFinderCan.this.mCarAirState.bRearAutoOn = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bRearAutoOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                PathFinderCan.this.mCarAirState.bRearFunDirectLevel = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bRearFunDirectLevel = false;
                            }
                            if ((bydata[3] & 128) > 0) {
                                PathFinderCan.this.mCarAirState.bRearFunDirectFoot = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bRearFunDirectFoot = false;
                            }
                            PathFinderCan.this.mCarAirState.byRearFunStrength = bydata[3] & 15;
                            if (PathFinderCan.this.mCarAirState.byRearFunStrength > 0) {
                                PathFinderCan.this.mCarAirState.bRearAirOn = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bRearAirOn = false;
                            }
                            int i = bydata[4] & 255;
                            if (i == 1) {
                                string = PathFinderCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (i == 57) {
                                string = PathFinderCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (i < 3 || i > 55) ? "" : ((((double) ((i - 1) / 2)) * 0.5d) + 18.0d) + "°C";
                            }
                            PathFinderCan.this.mCarAirState.m_byRearLeftTemp = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string, PathFinderCan.this.mbTmpUnitC);
                            if (Arrays.equals(bydata, PathFinderCan.mAirRearDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 0, PathFinderCan.mAirRearDataold, 0, 5);
                            }
                            if (z) {
                                PathFinderCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCanNew.m_iWheelTrackData = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData;
                            if (BaseCanNew.m_iWheelTrackData - 7680 > 0) {
                                iBIT_ON = (BaseCanNew.m_iWheelTrackData - 7680) / 128;
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON((7680 - BaseCanNew.m_iWheelTrackData) / 128, 7);
                            }
                            BaseCanNew.sendBroadcastCanDataExtra(PathFinderCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(PathFinderCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] == 0) {
                                if (bydata[5] >= 0 && bydata[5] <= 8) {
                                    BaseCanNew.m_stBackRadarInfo[0] = (byte) PathFinderCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 8) {
                                    BaseCanNew.m_stBackRadarInfo[1] = (byte) PathFinderCan.this.iRadarArray[bydata[6]];
                                }
                                if (bydata[7] >= 0 && bydata[7] <= 8) {
                                    BaseCanNew.m_stBackRadarInfo[2] = (byte) PathFinderCan.this.iRadarArray[bydata[7]];
                                }
                                if (bydata[8] >= 0 && bydata[8] <= 8) {
                                    BaseCanNew.m_stBackRadarInfo[3] = (byte) PathFinderCan.this.iRadarArray[bydata[8]];
                                }
                            } else {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) (bydata[5] & 255);
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) (bydata[6] & 255);
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) (bydata[7] & 255);
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) (bydata[8] & 255);
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(PathFinderCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(PathFinderCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] == 0) {
                                if (bydata[5] >= 0 && bydata[5] <= 8) {
                                    BaseCanNew.m_stHeadRadarInfo[0] = (byte) PathFinderCan.this.iRadarArray[bydata[5]];
                                }
                                if (bydata[6] >= 0 && bydata[6] <= 8) {
                                    BaseCanNew.m_stHeadRadarInfo[1] = (byte) PathFinderCan.this.iRadarArray[bydata[6]];
                                }
                                if (bydata[7] >= 0 && bydata[7] <= 8) {
                                    BaseCanNew.m_stHeadRadarInfo[2] = (byte) PathFinderCan.this.iRadarArray[bydata[7]];
                                }
                                if (bydata[8] >= 0 && bydata[8] <= 8) {
                                    BaseCanNew.m_stHeadRadarInfo[3] = (byte) PathFinderCan.this.iRadarArray[bydata[8]];
                                }
                            } else {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) (bydata[5] & 255);
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) (bydata[6] & 255);
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) (bydata[7] & 255);
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) (bydata[8] & 255);
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(PathFinderCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(PathFinderCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(PathFinderCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCanNew.receive_can_key_time = 0;
                                if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCanNew.iCanCar_button <= 255) {
                                        if (BaseCanNew.iCanCar_button == 17) {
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
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 48) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 49) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 50) {
                                            if (PathFinderCan.this.isLunarSetting()) {
                                                BaseCanNew.g_byKeyVal = 116;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 17;
                                            }
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCanNew.receive_can_key_time++;
                                if (BaseCanNew.iCanCar_button == 20) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 18;
                                } else if (BaseCanNew.iCanCar_button == 21) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 19;
                                } else if (BaseCanNew.iCanCar_button == 17) {
                                    if (BaseCanNew.receive_can_key_time == 4) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        PathFinderCan.this.SendAvmMode(255);
                                    } else if (BaseCanNew.receive_can_key_time == 15) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        PathFinderCan.this.SendAvmMode(0);
                                    }
                                } else if (BaseCanNew.iCanCar_button == 48) {
                                    if (BaseCanNew.receive_can_key_time == 5) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        PathFinderCan.this.SendAvmMode(255);
                                    } else if (BaseCanNew.receive_can_key_time == 18) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        PathFinderCan.this.SendAvmMode(0);
                                    }
                                } else if (BaseCanNew.iCanCar_button == 18) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 7;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 19) {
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
                            Log.i(PathFinderCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                PathFinderCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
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
                            if ((bydata[3] & 8) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3);
                            }
                            if ((bydata[3] & 4) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2);
                            }
                            Log.i(PathFinderCan.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                PathFinderCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String string;
                            String strLoadTempText;
                            String string2;
                            String strLoadTempText2;
                            Log.i(PathFinderCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            PathFinderCan.this.mCarAirState.iTempLevel = bydata[3] & 255;
                            if ((bydata[3] & 255) > 0) {
                                PathFinderCan.this.mCarAirState.bTempLevel = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bTempLevel = false;
                            }
                            if ((bydata[4] & 1) > 0) {
                                PathFinderCan.this.mCarAirState.bAcOn = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                PathFinderCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                PathFinderCan.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                PathFinderCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                PathFinderCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                PathFinderCan.this.mCarAirState.bRearOn = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                PathFinderCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                PathFinderCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                PathFinderCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                PathFinderCan.this.mCarAirState.bAirPurifier = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bAirPurifier = false;
                            }
                            if ((bydata[5] & 128) > 0) {
                                PathFinderCan.this.mCarAirState.bAcMax = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[5] & 64) > 0 || (bydata[5] & 32) > 0) {
                                PathFinderCan.this.mCarAirState.bDualOn = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bDualOn = false;
                            }
                            PathFinderCan.this.mCarAirState.byFunStrength = bydata[5] & 15;
                            if (PathFinderCan.this.mCarAirState.byFunStrength > 0) {
                                PathFinderCan.this.mCarAirState.bAirOn = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[5] & 16) > 0) {
                                PathFinderCan.this.mCarAirState.bRearLock = true;
                            } else {
                                PathFinderCan.this.mCarAirState.bRearLock = false;
                            }
                            int i = bydata[6] & 255;
                            if (!PathFinderCan.this.mbTmpUnitC) {
                                strLoadTempText = ((((double) i) * 0.5d) + 36.0d) + "°F";
                            } else {
                                if (i == 1) {
                                    string = PathFinderCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i == 57) {
                                    string = PathFinderCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string = (i < 3 || i > 55) ? "" : ((((double) ((i - 1) / 2)) * 0.5d) + 18.0d) + "°C";
                                }
                                strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string, PathFinderCan.this.mbTmpUnitC);
                            }
                            if ((bydata[3] & 255) > 0) {
                                strLoadTempText = (bydata[3] & 255) + "";
                            }
                            PathFinderCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            int i2 = bydata[7] & 255;
                            if (!PathFinderCan.this.mbTmpUnitC) {
                                strLoadTempText2 = ((((double) i2) * 0.5d) + 36.0d) + "°F";
                            } else {
                                if (i2 == 1) {
                                    string2 = PathFinderCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i2 == 57) {
                                    string2 = PathFinderCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string2 = (i2 < 3 || i2 > 55) ? "" : ((((double) ((i2 - 1) / 2)) * 0.5d) + 18.0d) + "°C";
                                }
                                strLoadTempText2 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string2, PathFinderCan.this.mbTmpUnitC);
                            }
                            if ((bydata[3] & 255) > 0) {
                                strLoadTempText2 = (bydata[3] & 255) + "";
                            }
                            PathFinderCan.this.mCarAirState.m_byRighTemp = strLoadTempText2;
                            boolean z = false;
                            ArrayCopyUtil.arraycopy(bydata, 0, PathFinderCan.mAirDataold, 0, 8);
                            if (!Arrays.equals(PathFinderCan.mAirData, PathFinderCan.mAirDataold)) {
                                ArrayCopyUtil.arraycopy(PathFinderCan.mAirDataold, 0, PathFinderCan.mAirData, 0, 8);
                                z = true;
                            }
                            if (z) {
                                PathFinderCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(PathFinderCan.TAG, "strCanVer: " + str);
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
    public void btnClickEvent(int key) {
        if (key == 10) {
            sendRiChanAirkey(3, (byte) 1);
            sendRiChanAirkey(3, (byte) 0);
            return;
        }
        if (key == 12) {
            sendRiChanAirkey(21, (byte) 1);
            sendRiChanAirkey(21, (byte) 0);
            return;
        }
        if (key == 47) {
            sendRiChanAirkey(30, (byte) 1);
            sendRiChanAirkey(30, (byte) 0);
            return;
        }
        if (key == 49) {
            sendRiChanAirkey(27, (byte) 1);
            sendRiChanAirkey(27, (byte) 0);
            return;
        }
        if (key == 15) {
            sendRiChanAirkey(6, (byte) 1);
            sendRiChanAirkey(6, (byte) 0);
            return;
        }
        if (key == 16) {
            sendRiChanAirkey(23, (byte) 1);
            sendRiChanAirkey(23, (byte) 0);
            return;
        }
        if (key == 30) {
            sendRiChanAirkey(28, (byte) 1);
            sendRiChanAirkey(28, (byte) 0);
            return;
        }
        if (key != 31) {
            switch (key) {
                case 0:
                    sendRiChanAirkey(0, (byte) 1);
                    sendRiChanAirkey(0, (byte) 0);
                    break;
                case 1:
                    sendRiChanAirkey(11, (byte) 1);
                    sendRiChanAirkey(11, (byte) 0);
                    break;
                case 2:
                    sendRiChanAirkey(12, (byte) 1);
                    sendRiChanAirkey(12, (byte) 0);
                    break;
                case 3:
                    if (this.mCarAirState.bTempLevel) {
                        int i = this.mCarAirState.iTempLevel + 1;
                        sendRiChanAirkey(19, (byte) (i <= 15 ? i : 15));
                    } else {
                        sendRiChanAirkey(13, (byte) 1);
                        sendRiChanAirkey(13, (byte) 0);
                    }
                    break;
                case 4:
                    if (this.mCarAirState.bTempLevel) {
                        int i2 = this.mCarAirState.iTempLevel - 1;
                        sendRiChanAirkey(19, (byte) (i2 >= 0 ? i2 : 0));
                    } else {
                        sendRiChanAirkey(14, (byte) 1);
                        sendRiChanAirkey(14, (byte) 0);
                    }
                    break;
                case 5:
                    if (this.mCarAirState.bTempLevel) {
                        int i3 = this.mCarAirState.iTempLevel + 1;
                        sendRiChanAirkey(20, (byte) (i3 <= 15 ? i3 : 15));
                    } else {
                        sendRiChanAirkey(15, (byte) 1);
                        sendRiChanAirkey(15, (byte) 0);
                    }
                    break;
                case 6:
                    if (this.mCarAirState.bTempLevel) {
                        int i4 = this.mCarAirState.iTempLevel - 1;
                        sendRiChanAirkey(20, (byte) (i4 >= 0 ? i4 : 0));
                    } else {
                        sendRiChanAirkey(16, (byte) 1);
                        sendRiChanAirkey(16, (byte) 0);
                    }
                    break;
                case 7:
                    sendRiChanAirkey(2, (byte) 1);
                    sendRiChanAirkey(2, (byte) 0);
                    break;
                case 8:
                    sendRiChanAirkey(1, (byte) 1);
                    sendRiChanAirkey(1, (byte) 0);
                    break;
                default:
                    switch (key) {
                        case 21:
                            sendRiChanAirkey(17, (byte) 1);
                            sendRiChanAirkey(17, (byte) 0);
                            break;
                        case 22:
                            sendRiChanAirkey(6, (byte) 1);
                            sendRiChanAirkey(6, (byte) 0);
                            break;
                        case 23:
                            sendRiChanAirkey(7, (byte) 1);
                            sendRiChanAirkey(7, (byte) 0);
                            break;
                        case 24:
                            sendRiChanAirkey(9, (byte) 1);
                            sendRiChanAirkey(9, (byte) 0);
                            break;
                    }
                    break;
            }
            return;
        }
        sendRiChanAirkey(29, (byte) 1);
        sendRiChanAirkey(29, (byte) 0);
    }

    public void sendRiChanAirkey(int key, byte keyState) {
        SendCmdLstToCanbus(new byte[]{-88, 2, (byte) (key & 255), keyState});
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendCmdLstToCanbus(byte[] czData) {
        byte[] bArr;
        if (czData == null || czData.length == 0) {
            return;
        }
        try {
            if (mApp != null && mApp.getEvtService() != null && mApp.getEvtService().isCanUpgradeMode()) {
                return;
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        int length = czData.length + 2;
        byte[] bArr2 = new byte[length];
        bArr2[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr2[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr2[i3]);
        }
        bArr2[czData.length + 1] = (byte) (b ^ 255);
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            if (this.mAirSupplierID == 5 || this.mAirSupplierID == 6 || this.mAirSupplierID == 10) {
                bArr = new byte[length + 1];
                bArr[0] = 48;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, length);
            } else {
                bArr = new byte[length + 2];
                bArr[0] = 13;
                bArr[1] = 8;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 2, length);
            }
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    public void SendAvmMode(int iAvmMode) {
        byte[] bArr = {-124, 1, 0};
        bArr[2] = (byte) iAvmMode;
        SendCmdLstToCanbus(bArr);
        Log.i(TAG, "SendAvmMode == " + iAvmMode);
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
        SendMediaInfo(iMode);
        SendRadioInfo(iMode);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte[] bArr = {-64, 5, 1, 1, 0, 0, 0};
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            if (radioBand <= 2) {
                bArr[3] = (byte) (radioBand + 1);
                bArr[4] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[5] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[6] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            } else {
                if (radioBand == 3) {
                    bArr[3] = 17;
                } else {
                    bArr[3] = 18;
                }
                bArr[4] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[5] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[6] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            }
            SendCmdLstToCanbus(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendMediaInfo(int iMode) {
        if (iMode == 40) {
            SendCmdLstToCanbus(new byte[]{-64, 1, 7});
            return;
        }
        if (iMode == 1) {
            SendCmdLstToCanbus(new byte[]{-64, 1, 1});
            return;
        }
        if (iMode == 10) {
            SendCmdLstToCanbus(new byte[]{-64, 1, 8});
            return;
        }
        if (iMode == 11) {
            SendCmdLstToCanbus(new byte[]{-64, 1, 8});
            return;
        }
        if (iMode == 6) {
            SendCmdLstToCanbus(new byte[]{-64, 1, 5});
            return;
        }
        if (iMode == 7) {
            SendCmdLstToCanbus(new byte[]{-64, 1, 11});
        } else if (iMode == 9) {
            SendCmdLstToCanbus(new byte[]{-64, 1, 3});
        } else {
            SendCmdLstToCanbus(new byte[]{-64, 1, 12});
        }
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
        SendCmdLstToCanbus(bArr);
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
                int validTotTime = mApp.getEvtService().getValidTotTime() / 1000;
                int validCurTime = mApp.getEvtService().getValidCurTime() / 1000;
                getSecFromPosition(mApp.getEvtService().getValidCurTime());
                getMinFromPosition(mApp.getEvtService().getValidCurTime());
                byte[] bArr = {-64, 10, 8, 0, 0, 0, 0, 0, 0, 0, 0, 0};
                bArr[4] = (byte) ((validTotTrack >> 8) & 255);
                bArr[5] = (byte) (validTotTrack & 255);
                bArr[6] = (byte) ((validCurTrack >> 8) & 255);
                bArr[7] = (byte) (validCurTrack & 255);
                bArr[8] = (byte) ((validTotTime >> 8) & 255);
                bArr[9] = (byte) (validTotTime & 255);
                bArr[10] = (byte) ((validCurTime >> 8) & 255);
                bArr[11] = (byte) (validCurTime & 255);
                SendCmdLstToCanbus(bArr);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleBTStateEvent() {
        if (this.mBTConnectOldState != this.mBTConnectState) {
            this.mBTConnectOldState = this.mBTConnectState;
            if (this.mBTConnectState == 3) {
                try {
                    if (mApp == null || mApp.getEvtService() == null) {
                        return;
                    }
                    this.miValidMode = mApp.getEvtService().getValidMode();
                    String str = TAG;
                    Log.i(str, "****mBTConnectState**** == " + this.mBTConnectState);
                    Log.i(str, "****miValidMode**** == " + this.miValidMode);
                    SendModeInfo(this.miValidMode);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
