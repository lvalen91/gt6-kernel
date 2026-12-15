package com.szchoiceway.canbus.BENZ;

import android.content.BroadcastReceiver;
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
import android.util.Log;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class KWLandRoverCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 3;
    public static final byte CAN_BACK_RADAR_INFO_CMD_WT = 5;
    public static final byte CAN_BASIC_INFO_CMD = 11;
    public static final byte CAN_ENGINE_SPEED_CMD = 10;
    public static final byte CAN_KEY_CMD = 1;
    public static final byte CAN_VERSION_CMD = 113;
    public static final byte CAN_VERSION_SSWT = 15;
    public static final byte CAN_WHEEL_TRACK_CMD = 2;
    public static final byte CAN_WHEEL_TRACK_CMD_WT = 4;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    protected static final String TAG = "KWLandRoverCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private int downUpState;
    public int iHostBtnKey;
    public int[] iRadarArray_WT;
    private Handler mHandler;
    protected SysInforModule mModel;
    private int mScreenHeight;
    private int mScreenWidth;
    private int mX;
    private int mXpos;
    private int mY;
    private int mYpos;
    public static byte[] mAirData = new byte[12];
    private static byte[] mAirDataold = new byte[12];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static long mCurTick = 0;

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_land_rover;
    }

    public KWLandRoverCan(Context context) {
        super(context);
        this.mModel = new SysInforModule();
        this.iRadarArray_WT = new int[8];
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
        this.iHostBtnKey = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.KWLandRoverCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int recordInteger;
                int recordInteger2;
                int i = msg.what;
                if (i == 4096) {
                    KWLandRoverCan.this.refreshAirUI();
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    KWLandRoverCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    KWLandRoverCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != KWLandRoverCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                try {
                    if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                        BaseCanNew.mApp.getEvtService().IsBackCarConneted();
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                if (KWLandRoverCan.this.bFirstPowerOn) {
                    KWLandRoverCan.this.bFirstPowerOn = false;
                    KWLandRoverCan.this.SendCmdLstToCanbus(new byte[]{-119, 1, 1});
                    if (KWLandRoverCan.this.mProvider != null) {
                        recordInteger = KWLandRoverCan.this.mProvider.getRecordInteger("Sys_Landrover_Car_Type_Key", 7);
                        recordInteger2 = KWLandRoverCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_ORIGINAL_CAR_AUX, 1);
                    } else {
                        recordInteger = 7;
                        recordInteger2 = 1;
                    }
                    byte[] bArr = {-120, 2, 7, 0};
                    if (recordInteger == 0) {
                        bArr[2] = 1;
                    } else if (recordInteger == 1) {
                        bArr[2] = 2;
                    } else if (recordInteger == 2) {
                        bArr[2] = 3;
                    } else if (recordInteger == 3) {
                        bArr[2] = 4;
                    } else if (recordInteger == 4) {
                        bArr[2] = 5;
                    } else if (recordInteger == 5) {
                        bArr[2] = 6;
                    } else if (recordInteger == 6) {
                        bArr[2] = 7;
                    } else if (recordInteger == 11) {
                        bArr[2] = 8;
                    } else if (recordInteger == 12) {
                        bArr[2] = 9;
                    }
                    bArr[3] = (byte) recordInteger2;
                    KWLandRoverCan.this.SendCmdLstToCanbus(bArr);
                    KWLandRoverCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 1});
                    KWLandRoverCan.this.SendCmdLstToCanbus(new byte[]{-113, 1, 0});
                    if (KWLandRoverCan.this.mProvider.getRecordInteger("Sys_Last_Mode", 0) != EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue()) {
                        byte[] bArr2 = {-122, 1, 2};
                        if ((KWLandRoverCan.this.mProvider != null ? KWLandRoverCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AUTO_SOUND_SWITCH_SET, 1) : 1) == 1) {
                            bArr2[2] = 2;
                        } else {
                            bArr2[2] = 3;
                        }
                        KWLandRoverCan.this.SendCmdLstToCanbus(bArr2);
                    }
                }
            }
        };
        int[] iArr = this.iRadarArray_WT;
        iArr[0] = 160;
        iArr[1] = 20;
        iArr[2] = 40;
        iArr[3] = 60;
        iArr[4] = 80;
        iArr[5] = 100;
        iArr[6] = 120;
        iArr[7] = 159;
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        Log.i(TAG, "***KWLandRoverCan****");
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

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_KEY_INFOR_ACTION);
        intentFilter.addAction(EventUtils.ACTION_HOST_MCU_BUTTON_KEY);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            byte[] byteArrayExtra;
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_KEY_INFOR_ACTION)) {
                if (Build.VERSION.SDK_INT >= 25) {
                    int intExtra = intent.getIntExtra(EventUtils.MCU_KEY_VALUE, 0);
                    byteArrayExtra = new byte[]{114, 0, 0};
                    byteArrayExtra[1] = (byte) intExtra;
                } else {
                    byteArrayExtra = intent.getByteArrayExtra(EventUtils.MCU_KEY_VALUE);
                }
                if (byteArrayExtra == null || byteArrayExtra.length < 3 || byteArrayExtra[1] != 1) {
                    return;
                }
                KWLandRoverCan.this.SendCmdLstToCanbus(new byte[]{-119, 1, 0});
                return;
            }
            if (action.equals(EventUtils.ACTION_HOST_MCU_BUTTON_KEY)) {
                int intExtra2 = intent.getIntExtra(EventUtils.EXTRA_HOST_KEY, 0);
                byte byteExtra = intent.getByteExtra(EventUtils.EXTRA_HOST_STATUS_KEY, (byte) 0);
                Log.i(KWLandRoverCan.TAG, "iKey ikeyState = " + intExtra2 + " | " + ((int) byteExtra));
                if (byteExtra == 1 || byteExtra == 2) {
                    if (intExtra2 == 2) {
                        KWLandRoverCan.this.iHostBtnKey = 2;
                        return;
                    } else {
                        if (intExtra2 == 3) {
                            KWLandRoverCan.this.iHostBtnKey = 3;
                            return;
                        }
                        return;
                    }
                }
                if (byteExtra == 0) {
                    if (KWLandRoverCan.this.iHostBtnKey == 2 || KWLandRoverCan.this.iHostBtnKey == 3) {
                        KWLandRoverCan kWLandRoverCan = KWLandRoverCan.this;
                        kWLandRoverCan.sendLandRoverCarKey(kWLandRoverCan.iHostBtnKey, 1);
                    }
                    KWLandRoverCan.this.iHostBtnKey = 0;
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                KWLandRoverCan.this.mX = intent.getIntExtra("xx", 0);
                KWLandRoverCan.this.mY = intent.getIntExtra("yy", 0);
                KWLandRoverCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                KWLandRoverCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                KWLandRoverCan.this.downUpState = intent.getIntExtra("State", 0);
                KWLandRoverCan kWLandRoverCan2 = KWLandRoverCan.this;
                kWLandRoverCan2.mXpos = (int) (((((double) kWLandRoverCan2.mX) * 1.0d) / ((double) KWLandRoverCan.this.mScreenWidth)) * 65535.0d);
                KWLandRoverCan kWLandRoverCan3 = KWLandRoverCan.this;
                kWLandRoverCan3.mYpos = (int) (((((double) kWLandRoverCan3.mY) * 1.0d) / ((double) KWLandRoverCan.this.mScreenHeight)) * 65535.0d);
                KWLandRoverCan kWLandRoverCan4 = KWLandRoverCan.this;
                kWLandRoverCan4.sendLandRiverTouchPos(kWLandRoverCan4.mXpos, KWLandRoverCan.this.mYpos, KWLandRoverCan.this.downUpState);
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.KWLandRoverCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    KWLandRoverCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.KWLandRoverCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                KWLandRoverCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            KWLandRoverCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(KWLandRoverCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 1) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 2) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 3) {
                                OnHandleCanAirCmd(bydata);
                                return;
                            }
                            if (b == 5) {
                                OnHandleCanBackRadarInfoCmd_WT(bydata);
                                return;
                            }
                            if (b == 15) {
                                OnHandleCanSswtVersionCmd(bydata);
                            } else if (b == 10) {
                                OnHandleCanEngineSpeedCmd(bydata);
                            } else {
                                if (b != 11) {
                                    return;
                                }
                                OnHandleCanBasicStatusCmd(bydata);
                            }
                        }

                        public void OnHandleCanSswtVersionCmd(byte[] bydata) {
                            Log.i(KWLandRoverCan.TAG, "OnHandleCanSswtVersionCmd: " + EventUtils.bytesToHexString(bydata));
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
                            switch (bydata[3]) {
                                case 1:
                                    if (SystemClock.elapsedRealtime() - KWLandRoverCan.mCurTick > 200) {
                                        BaseCanNew.g_byKeyVal = 1;
                                        if (BaseCanNew.mApp != null) {
                                            KWLandRoverCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                        }
                                        long unused = KWLandRoverCan.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 2:
                                    if (SystemClock.elapsedRealtime() - KWLandRoverCan.mCurTick > 200) {
                                        BaseCanNew.g_byKeyVal = 9;
                                        if (BaseCanNew.mApp != null) {
                                            KWLandRoverCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                        }
                                        long unused2 = KWLandRoverCan.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 3:
                                    if (SystemClock.elapsedRealtime() - KWLandRoverCan.mCurTick > 200) {
                                        BaseCanNew.g_byKeyVal = 55;
                                        if (BaseCanNew.mApp != null) {
                                            KWLandRoverCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                        }
                                        long unused3 = KWLandRoverCan.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 4:
                                    if (SystemClock.elapsedRealtime() - KWLandRoverCan.mCurTick > 400) {
                                        BaseCanNew.g_byKeyVal = 3;
                                        if (BaseCanNew.mApp != null) {
                                            KWLandRoverCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                        }
                                        long unused4 = KWLandRoverCan.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 5:
                                    if (SystemClock.elapsedRealtime() - KWLandRoverCan.mCurTick > 400) {
                                        BaseCanNew.g_byKeyVal = 2;
                                        if (BaseCanNew.mApp != null) {
                                            KWLandRoverCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                        }
                                        long unused5 = KWLandRoverCan.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 6:
                                    if (SystemClock.elapsedRealtime() - KWLandRoverCan.mCurTick > 200) {
                                        BaseCanNew.g_byKeyVal = 18;
                                        if (BaseCanNew.mApp != null) {
                                            KWLandRoverCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                        }
                                        long unused6 = KWLandRoverCan.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 7:
                                    if (SystemClock.elapsedRealtime() - KWLandRoverCan.mCurTick > 200) {
                                        BaseCanNew.g_byKeyVal = 19;
                                        if (BaseCanNew.mApp != null) {
                                            KWLandRoverCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                        }
                                        long unused7 = KWLandRoverCan.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 8:
                                    if (SystemClock.elapsedRealtime() - KWLandRoverCan.mCurTick > 400) {
                                        BaseCanNew.g_byKeyVal = 16;
                                        if (BaseCanNew.mApp != null) {
                                            KWLandRoverCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                        }
                                        long unused8 = KWLandRoverCan.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 9:
                                    if (SystemClock.elapsedRealtime() - KWLandRoverCan.mCurTick > 400) {
                                        BaseCanNew.g_byKeyVal = 17;
                                        if (BaseCanNew.mApp != null) {
                                            KWLandRoverCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                        }
                                        long unused9 = KWLandRoverCan.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 10:
                                    if (SystemClock.elapsedRealtime() - KWLandRoverCan.mCurTick > 200) {
                                        try {
                                            if (BaseCanNew.mApp.getEvtService().GetBTStatus() == 5) {
                                                BaseCanNew.g_byKeyVal = 23;
                                            } else {
                                                BaseCanNew.g_byKeyVal = 22;
                                            }
                                            if (BaseCanNew.mApp != null) {
                                                KWLandRoverCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                            }
                                        } catch (RemoteException e) {
                                            e.printStackTrace();
                                        }
                                        long unused10 = KWLandRoverCan.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 11:
                                    if (SystemClock.elapsedRealtime() - KWLandRoverCan.mCurTick > 200) {
                                        BaseCanNew.g_byKeyVal = 22;
                                        if (BaseCanNew.mApp != null) {
                                            KWLandRoverCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                        }
                                        long unused11 = KWLandRoverCan.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                                case 12:
                                    if (SystemClock.elapsedRealtime() - KWLandRoverCan.mCurTick > 400) {
                                        BaseCanNew.g_byKeyVal = 116;
                                        if (BaseCanNew.mApp != null) {
                                            KWLandRoverCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                                        }
                                        long unused12 = KWLandRoverCan.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                    break;
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(KWLandRoverCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            boolean z = true;
                            if ((bydata[7] & 1) > 0) {
                                KWLandRoverCan.this.mCarAirState.bAirOn = true;
                            } else {
                                KWLandRoverCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[7] & 2) > 0) {
                                KWLandRoverCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                KWLandRoverCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                KWLandRoverCan.this.mCarAirState.bDualOn = true;
                            } else {
                                KWLandRoverCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[7] & 8) > 0) {
                                KWLandRoverCan.this.mCarAirState.bAcOn = true;
                            } else {
                                KWLandRoverCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[7] & 16) > 0) {
                                KWLandRoverCan.this.mCarAirState.bOutCircleOn = false;
                            } else {
                                KWLandRoverCan.this.mCarAirState.bOutCircleOn = true;
                            }
                            if ((bydata[4] & 16) > 0) {
                                KWLandRoverCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                KWLandRoverCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            Log.i(KWLandRoverCan.TAG, "mCarAirState.bMaxFrontOn: " + KWLandRoverCan.this.mCarAirState.bMaxFrontOn);
                            if ((bydata[4] & 32) > 0) {
                                KWLandRoverCan.this.mCarAirState.bFrontHotOn = true;
                            } else {
                                KWLandRoverCan.this.mCarAirState.bFrontHotOn = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                KWLandRoverCan.this.mCarAirState.bRearOn = true;
                            } else {
                                KWLandRoverCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[4] & 4) > 0 || (bydata[4] & 8) > 0) {
                                KWLandRoverCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                KWLandRoverCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 1) > 0) {
                                KWLandRoverCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                KWLandRoverCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                KWLandRoverCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                KWLandRoverCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            KWLandRoverCan.this.mCarAirState.byFunStrength = bydata[3] & 15;
                            setTempSwitch(bydata[5] & 255, bydata[6] & 255);
                            ArrayCopyUtil.arraycopy(bydata, 0, KWLandRoverCan.mAirDataold, 0, 8);
                            if (Arrays.equals(KWLandRoverCan.mAirData, KWLandRoverCan.mAirDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(KWLandRoverCan.mAirDataold, 0, KWLandRoverCan.mAirData, 0, 8);
                            }
                            if (z) {
                                KWLandRoverCan.this.mHandler.sendEmptyMessage(4099);
                                KWLandRoverCan.this.mHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void setTempSwitch(int iLeft, int iRight) {
                            String string;
                            String string2;
                            if (KWLandRoverCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iLeft == 0) {
                                    string = "";
                                } else if (iLeft == 28) {
                                    string = KWLandRoverCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iLeft == 68) {
                                    string = KWLandRoverCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), ((((double) iLeft) / 2.0d) * 1.0d) + "°C", KWLandRoverCan.this.mbTmpUnitC);
                                }
                            } else if (iLeft == 0) {
                                string = KWLandRoverCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string = iLeft != 14 ? iLeft + "°F" : KWLandRoverCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            if (!KWLandRoverCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            KWLandRoverCan.this.mCarAirState.m_byLeftTemp = string;
                            if (KWLandRoverCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRight == 0) {
                                    string2 = "";
                                } else if (iRight == 28) {
                                    string2 = KWLandRoverCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRight == 68) {
                                    string2 = KWLandRoverCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string2 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), ((((double) iRight) / 2.0d) * 1.0d) + "°C", KWLandRoverCan.this.mbTmpUnitC);
                                }
                            } else if (iRight == 28) {
                                string2 = KWLandRoverCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = iRight != 68 ? iRight + "°F" : KWLandRoverCan.this.mContext.getString(R.string.lbl_hi);
                            }
                            KWLandRoverCan.this.mCarAirState.m_byRighTemp = KWLandRoverCan.this.mCarAirState.bAirOn ? string2 : "";
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            KWLandRoverCan.this.iCarSpeed = (byte) (bydata[3] & 255);
                            KWLandRoverCan.this.byEngineSpeedH = (byte) (bydata[5] & 255);
                            KWLandRoverCan.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            byte[] bArr = {(byte) KWLandRoverCan.this.iCarSpeed, (byte) (bydata[4] & 255), (byte) (bydata[5] & 255)};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            KWLandRoverCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 255);
                            if (KWLandRoverCan.this.bYouTai) {
                                if ((bydata[3] & 32) > 0) {
                                    BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2);
                                } else {
                                    BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2);
                                }
                                if ((bydata[3] & 16) > 0) {
                                    BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3);
                                } else {
                                    BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3);
                                }
                                if ((bydata[3] & 8) > 0) {
                                    BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5);
                                } else {
                                    BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5);
                                }
                                if ((bydata[3] & 4) > 0) {
                                    BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4);
                                } else {
                                    BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4);
                                }
                            } else {
                                if ((bydata[3] & 32) > 0) {
                                    BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2);
                                } else {
                                    BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2);
                                }
                                if ((bydata[3] & 16) > 0) {
                                    BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3);
                                } else {
                                    BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3);
                                }
                                if ((bydata[3] & 8) > 0) {
                                    BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4);
                                } else {
                                    BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4);
                                }
                                if ((bydata[3] & 4) > 0) {
                                    BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5);
                                } else {
                                    BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5);
                                }
                            }
                            if ((bydata[3] & 2) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6);
                            }
                            if ((bydata[3] & 1) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7);
                            }
                            Log.i(KWLandRoverCan.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                KWLandRoverCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            KWLandRoverCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            Log.i(KWLandRoverCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = bydata[3] & 255;
                            BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", ((BaseCanNew.m_iWheelTrackData & 128) > 0 ? BaseCanNew.BIT_ON((int) (((double) (255 - BaseCanNew.m_iWheelTrackData)) / 1.8d), 7) : (int) (((double) (BaseCanNew.m_iWheelTrackData & 127)) / 1.8d)) & 255);
                        }

                        public void OnHandleCanBackRadarInfoCmd_WT(byte[] bydata) {
                            Log.i(KWLandRoverCan.TAG, "OnHandleCanBackRadarInfoCmd_WT: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 7) {
                                return;
                            }
                            int i = (bydata[5] & 240) >> 4;
                            if (i >= 0 && i <= 7) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) KWLandRoverCan.this.iRadarArray_WT[i];
                            }
                            int i2 = bydata[5] & 15;
                            if (i2 >= 0 && i2 <= 7) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) KWLandRoverCan.this.iRadarArray_WT[i2];
                            }
                            int i3 = (bydata[6] & 240) >> 4;
                            if (i3 >= 0 && i3 <= 7) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) KWLandRoverCan.this.iRadarArray_WT[i3];
                            }
                            int i4 = bydata[6] & 15;
                            if (i4 >= 0 && i4 <= 7) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) KWLandRoverCan.this.iRadarArray_WT[i4];
                            }
                            int i5 = (bydata[3] & 240) >> 4;
                            if (i5 >= 0 && i5 <= 7) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) KWLandRoverCan.this.iRadarArray_WT[i5];
                            }
                            int i6 = bydata[3] & 15;
                            if (i6 >= 0 && i6 <= 7) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) KWLandRoverCan.this.iRadarArray_WT[i6];
                            }
                            int i7 = (bydata[4] & 240) >> 4;
                            if (i7 >= 0 && i7 <= 7) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) KWLandRoverCan.this.iRadarArray_WT[i7];
                            }
                            int i8 = bydata[4] & 15;
                            if (i8 >= 0 && i8 <= 7) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) KWLandRoverCan.this.iRadarArray_WT[i8];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(BaseCanNew.mApp.getApplicationContext(), EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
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

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    public void sendLandRoverCarKey(int keyType, int key) {
        Log.i(TAG, "sendLandRoverCarKey: " + keyType + "," + key);
        SendCmdLstToCanbus(new byte[]{-127, 2, (byte) (keyType & 255), (byte) (key & 255)});
    }

    public void sendLandRoverPowerKey(int key) {
        Log.i(TAG, "sendLandRoverPowerKey: " + key);
        SendCmdLstToCanbus(new byte[]{-119, 1, (byte) (key & 255)});
    }

    public void sendLandRiverTouchPos(int x, int y, int downUpState) {
        Log.i(TAG, "sendLandRiverTouchPos(" + x + "," + y + ")");
        byte[] bArr = new byte[7];
        bArr[0] = EventUtils.MCU_KEY_CAR_INDEX8;
        bArr[1] = 5;
        bArr[2] = (byte) ((x >> 8) & 255);
        bArr[3] = (byte) (x & 255);
        bArr[4] = (byte) ((y >> 8) & 255);
        bArr[5] = (byte) (y & 255);
        bArr[6] = (byte) (downUpState == 1 ? 1 : 0);
        SendCmdLstToCanbus(bArr);
    }

    public void OnStartActivity() {
        EventUtils.startActivityIfNotRuning(mApp.getApplicationContext(), "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
    }
}
