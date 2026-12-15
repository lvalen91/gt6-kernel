package com.szchoiceway.canbus.Infiniti;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class QX60Can extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 85;
    public static final byte CAN_AMPLFIER_INFO = 121;
    public static final byte CAN_BACKCAR_ANGLE_STATE_INFO_CMD = 42;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 30;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_RADAR_INFO_CMD1 = 108;
    public static final byte CAN_CAR_SOURCE_INFO_CMD = 20;
    public static final byte CAN_CAR_SPEED_INFO_CMD1 = 106;
    public static final byte CAN_COMMAND_KEY_CMD = 49;
    public static final byte CAN_ENGINE_SPEED_CMD1 = 104;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 29;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_MSG_MILE_INFO_CMD = 107;
    public static final byte CAN_MSG_TYRE_INFO_CMD = 110;
    public static final byte CAN_RIGHT_SET_INFO_CMD = 33;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 82;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    protected static final String TAG = "QX60Can";
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_CAN_NEW_AIR_INFO_EVT = 4163;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_HIDE_SRC_WND = 4153;
    private static final int WHAT_SEND_CAN_BT_STATUS_EVT = 4148;
    private static final int WHAT_SEND_CAN_MAIL_VOL_EVT = 4149;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_REAR_WND = 4105;
    private static final int WHAT_SHOW_SRC_WND = 4152;
    private static final int WHAT_WARNING_CHECK_ACTIVITY = 4103;
    public static byte mbyTurnRightData;
    public static byte mbyTurnRightDataOld;
    private boolean bCarSpeedUnitkmh;
    private int downUpState;
    public int iHostBtnKey;
    public int iOutsideTmpBK;
    public int[] iRadarArray;
    private View mCarSrcView;
    private Handler mHandler;
    private boolean mIsCarSrcShow;
    protected SysInforModule mModel;
    private int mScreenHeight;
    private int mScreenWidth;
    private int mX;
    private int mXpos;
    private int mY;
    private int mYpos;
    private boolean mbTmpUnitC;
    private int miValidMode;
    private RelativeLayout mlytRearAir;
    private String sOutsideTempOld;
    private WindowManager.LayoutParams wmCarSrcParams;
    private static Object mObject = new Object();
    public static byte[] mAirData = new byte[12];
    private static byte[] mAirDataold = new byte[12];
    private static byte[] mAirRearData = new byte[2];
    private static byte[] mAirRearDataold = new byte[2];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean mVWAirkeyState = true;

    public QX60Can(Context context) {
        super(context);
        this.wmCarSrcParams = new WindowManager.LayoutParams();
        this.mCarSrcView = null;
        this.mIsCarSrcShow = false;
        this.mModel = new SysInforModule();
        this.iOutsideTmpBK = 0;
        this.sOutsideTempOld = "";
        this.miValidMode = 0;
        this.iRadarArray = new int[9];
        this.mbTmpUnitC = true;
        this.bCarSpeedUnitkmh = true;
        this.mlytRearAir = null;
        this.iHostBtnKey = 0;
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Infiniti.QX60Can.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    if (messageObtainMessage.arg2 == 1) {
                        QX60Can.this.sendBuickCarKey(msg.arg1, (byte) 2);
                    } else {
                        QX60Can.this.sendBuickAirkey(msg.arg1, (byte) 2);
                    }
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                }
                if (i == 4096) {
                    QX60Can.this.refreshAirUI();
                    return;
                }
                if (i == 4103) {
                    QX60Can.this.checkTopActivtySrcChange();
                    return;
                }
                if (i == QX60Can.WHAT_SHOW_REAR_WND) {
                    QX60Can.this.showCarAirWnd();
                    QX60Can.this.displayView(38, true);
                    QX60Can.this.displayView(120, false);
                    QX60Can.this.displayView(121, false);
                    return;
                }
                if (i == QX60Can.WHAT_HIDE_RADAR_WND) {
                    QX60Can.this.displayView(38, false);
                    QX60Can.this.displayView(120, true);
                    QX60Can.this.displayView(121, true);
                    return;
                }
                if (i == QX60Can.WHAT_CAN_NEW_AIR_INFO_EVT) {
                    Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                    intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, QX60Can.this.mCarAirState);
                    QX60Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    return;
                }
                if (i == 4146) {
                    Intent intent2 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent2.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    QX60Can.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                    QX60Can.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i == QX60Can.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    try {
                        if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                            BaseCanNew.mApp.getEvtService().IsBackCarConneted();
                        }
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                    QX60Can.this.mHandler.removeMessages(QX60Can.WHAT_SEND_CAN_SYS_TIME_EVT);
                    QX60Can.this.mHandler.sendEmptyMessageDelayed(QX60Can.WHAT_SEND_CAN_SYS_TIME_EVT, 10000L);
                    if (QX60Can.this.bFirstPowerOn) {
                        QX60Can.this.bFirstPowerOn = false;
                        QX60Can.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                        int recordInteger = QX60Can.this.mProvider.getRecordInteger("Sys_CarInfor_ID", 0);
                        byte[] bArr = {-123, 2, 0, 0};
                        if (QX60Can.this.mCarType == 86) {
                            if (recordInteger == 1) {
                                bArr[2] = 17;
                            } else {
                                bArr[2] = 33;
                            }
                            QX60Can.this.SendCmdLstToCanbus(bArr);
                        } else if (QX60Can.this.mCarType == 87) {
                            if (recordInteger == 1) {
                                bArr[2] = 16;
                            } else {
                                bArr[2] = 32;
                            }
                            QX60Can.this.SendCmdLstToCanbus(bArr);
                        } else if (QX60Can.this.mCarType == 41) {
                            if (recordInteger == 1) {
                                bArr[2] = 2;
                            } else {
                                bArr[2] = 3;
                            }
                            QX60Can.this.SendCmdLstToCanbus(bArr);
                        } else if (QX60Can.this.mCarType == 282) {
                            byte[] bArr2 = {-30, 2, 0, 0};
                            if (recordInteger == 3) {
                                bArr2[2] = 2;
                            } else if (recordInteger == 4) {
                                bArr2[2] = 3;
                            } else if (recordInteger == 5) {
                                bArr2[2] = 4;
                            } else {
                                bArr2[2] = 1;
                            }
                            QX60Can.this.SendCmdLstToCanbus(bArr2);
                        } else {
                            if (recordInteger == 1) {
                                bArr[2] = 1;
                            } else {
                                bArr[2] = 0;
                            }
                            QX60Can.this.SendCmdLstToCanbus(bArr);
                        }
                        QX60Can.this.sendQToCan((byte) 85, (byte) 0);
                        QX60Can.this.sendQToCan((byte) 36, (byte) 0);
                        QX60Can.this.sendQToCan((byte) 48, (byte) 0);
                        QX60Can.this.sendQToCan((byte) 107, (byte) 0);
                        QX60Can.this.sendQToCan((byte) 110, (byte) 0);
                        QX60Can.this.sendQToCan((byte) 30, (byte) 0);
                        QX60Can.this.sendQToCan((byte) 41, (byte) 0);
                        QX60Can.this.sendQToCan((byte) 29, (byte) 0);
                        QX60Can.this.sendQToCan((byte) 20, (byte) 0);
                        QX60Can.this.sendQToCan((byte) 121, (byte) 0);
                        QX60Can.this.sendQToCan((byte) 104, (byte) 0);
                        QX60Can.this.sendQToCan((byte) 106, (byte) 0);
                        QX60Can.this.sendQToCan((byte) 33, (byte) 0);
                        QX60Can.this.sendQToCan((byte) 42, (byte) 0);
                        return;
                    }
                    return;
                }
                switch (i) {
                    case QX60Can.WHAT_CAN_CAR_CONSOLE_EVT /* 4151 */:
                        QX60Can.this.OnStartActivity();
                        break;
                    case 4152:
                        QX60Can.this.showCarSrcWnd();
                        break;
                    case 4153:
                        QX60Can.this.hideCarSrcWnd();
                        break;
                }
            }
        };
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 1;
        iArr[2] = 30;
        iArr[3] = 40;
        iArr[4] = 50;
        iArr[5] = 60;
        iArr[6] = 80;
        iArr[7] = 110;
        iArr[8] = 120;
        initCarSrcWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1500L);
        Log.i(TAG, "***QX60Can****");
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
    public void onStartActivity(int iMode) {
        Log.i(TAG, "onStartActivity = " + iMode);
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
        if (this.mCarType == 86) {
            return R.layout.zxw_air_siyu_low_xbs;
        }
        if (this.mCarType == 87) {
            return R.layout.zxw_air_siyu_hi_xbs;
        }
        int i = this.mCarType;
        return R.layout.zxw_air_wrangler_hi_wyd;
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
        intentFilter.addAction(EventUtils.ACTION_HOST_MCU_BUTTON_KEY);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    void sendVWAirKey(int key) {
        Log.i(TAG, "send AirKey key: " + key);
        byte[] bArr = new byte[6];
        bArr[0] = 51;
        bArr[1] = 4;
        bArr[2] = (byte) (key & 255);
        boolean z = mVWAirkeyState;
        bArr[3] = (byte) (z ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 0;
        mVWAirkeyState = !z;
        SendCmdLstToCanbus(bArr);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                QX60Can.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                QX60Can.this.mHandler.sendEmptyMessage(4102);
                if (QX60Can.this.mBTConnectOldState != QX60Can.this.mBTConnectState) {
                    QX60Can qX60Can = QX60Can.this;
                    qX60Can.mBTConnectOldState = qX60Can.mBTConnectState;
                    if (QX60Can.this.mBTConnectState == 3) {
                        try {
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            QX60Can.this.miValidMode = BaseCanNew.mApp.getEvtService().getValidMode();
                            Log.i(QX60Can.TAG, "****mBTConnectState**** == " + QX60Can.this.mBTConnectState);
                            Log.i(QX60Can.TAG, "****miValidMode**** == " + QX60Can.this.miValidMode);
                            return;
                        } catch (RemoteException e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                QX60Can.this.mX = intent.getIntExtra("xx", 0);
                QX60Can.this.mY = intent.getIntExtra("yy", 0);
                QX60Can.this.mScreenWidth = intent.getIntExtra("Width", 0);
                QX60Can.this.mScreenHeight = intent.getIntExtra("Height", 0);
                QX60Can.this.downUpState = intent.getIntExtra("State", 0);
                Log.i(QX60Can.TAG, "mX = " + QX60Can.this.mX + ", mY = " + QX60Can.this.mY);
                QX60Can qX60Can2 = QX60Can.this;
                qX60Can2.mXpos = (int) (((((double) qX60Can2.mX) * 1.0d) / ((double) QX60Can.this.mScreenWidth)) * 800.0d);
                QX60Can qX60Can3 = QX60Can.this;
                qX60Can3.mYpos = (int) (((((double) qX60Can3.mY) * 1.0d) / ((double) QX60Can.this.mScreenHeight)) * 480.0d);
                QX60Can qX60Can4 = QX60Can.this;
                qX60Can4.sendTouchPos(qX60Can4.mXpos, QX60Can.this.mYpos, QX60Can.this.downUpState);
                return;
            }
            if (action.equals(EventUtils.ACTION_HOST_MCU_BUTTON_KEY)) {
                int intExtra = intent.getIntExtra(EventUtils.EXTRA_HOST_KEY, 0);
                byte byteExtra = intent.getByteExtra(EventUtils.EXTRA_HOST_STATUS_KEY, (byte) 0);
                Log.i(QX60Can.TAG, "iKey ikeyState = " + intExtra + " | " + ((int) byteExtra));
                if (byteExtra != 1 && byteExtra != 2) {
                    if (byteExtra == 0) {
                        QX60Can qX60Can5 = QX60Can.this;
                        qX60Can5.sendQX60Soucekey(qX60Can5.iHostBtnKey, (byte) 0);
                        QX60Can.this.iHostBtnKey = 0;
                        return;
                    }
                    return;
                }
                if (intExtra == 2) {
                    if (QX60Can.this.mCarType == 282) {
                        QX60Can.this.iHostBtnKey = 11;
                    } else {
                        QX60Can.this.iHostBtnKey = 23;
                    }
                } else if (intExtra == 3) {
                    if (QX60Can.this.mCarType == 282) {
                        QX60Can.this.iHostBtnKey = 12;
                    } else {
                        QX60Can.this.iHostBtnKey = 24;
                    }
                } else if (intExtra == 4) {
                    if (QX60Can.this.mCarType == 282) {
                        QX60Can.this.iHostBtnKey = 17;
                    }
                } else if (intExtra == 1) {
                    if (QX60Can.this.mCarType == 282) {
                        QX60Can.this.iHostBtnKey = 7;
                    } else {
                        QX60Can.this.iHostBtnKey = 25;
                    }
                }
                if (byteExtra == 1) {
                    QX60Can qX60Can6 = QX60Can.this;
                    qX60Can6.sendQX60Soucekey(qX60Can6.iHostBtnKey, (byte) 1);
                } else if (byteExtra == 2) {
                    QX60Can qX60Can7 = QX60Can.this;
                    qX60Can7.sendQX60Soucekey(qX60Can7.iHostBtnKey, (byte) 2);
                }
            }
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendVolInfoToCan() {
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                this.miValidMode = mApp.getEvtService().getValidMode();
                Log.i(TAG, "****iValidMode**** == " + this.miValidMode);
                if (this.miValidMode == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue()) {
                    sendQToCan((byte) 33, (byte) 0);
                    if (this.mCarType == 282) {
                        this.mHandler.sendEmptyMessageDelayed(WHAT_CAN_NEW_AIR_INFO_EVT, 500L);
                    } else {
                        EventUtils.sendAirInfoBroadcast(this.mContext, EventUtils.MCU_CAR_AIR_INFO, mAirData);
                    }
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Infiniti.QX60Can.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    QX60Can.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Infiniti.QX60Can.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                QX60Can.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(QX60Can.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 20) {
                                OnHandleCanCarSourceInfoCmd(bydata);
                                return;
                            }
                            if (b == 36) {
                                OnHandleCanBasicStatusCmd(bydata);
                                return;
                            }
                            if (b == 82) {
                                OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b == 85) {
                                if (QX60Can.this.mCarType == 282) {
                                    OnHandleCanAirWranglerCmd(bydata);
                                    return;
                                } else {
                                    OnHandleCanAirCmd(bydata);
                                    return;
                                }
                            }
                            if (b == 104) {
                                OnHandleCanEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b == 110) {
                                OnHandleCanTyreInfoCmd(bydata);
                                return;
                            }
                            if (b == 121) {
                                OnHandleAmplifierCmd(bydata);
                                return;
                            }
                            if (b == 29) {
                                OnHandleCanFrontRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 30) {
                                OnHandleCanBackRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 32) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 33) {
                                OnHandleCanRightSetInfoCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 42) {
                                OnHandleCanBackCarStateInfoCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b != 49) {
                                switch (b) {
                                    case 106:
                                        OnHandleCanCarSpeedInfoCmd(bydata);
                                        break;
                                    case 107:
                                        OnHandleCanMileInfoCmd(bydata);
                                        break;
                                    case 108:
                                        OnHandleCanRadarSetInfoCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanCommandKeyCmd(bydata);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(QX60Can.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            if (BaseCanNew.mApp.getEvtService() != null) {
                                                try {
                                                    if (BaseCanNew.mApp.getEvtService().GetBTStatus() >= 5) {
                                                        BaseCanNew.g_byKeyVal = 23;
                                                    } else {
                                                        BaseCanNew.g_byKeyVal = 0;
                                                    }
                                                } catch (RemoteException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            if (BaseCanNew.mApp.getEvtService() != null) {
                                                try {
                                                    if (BaseCanNew.mApp.getEvtService().GetBTStatus() >= 5) {
                                                        BaseCanNew.g_byKeyVal = 23;
                                                    } else {
                                                        BaseCanNew.g_byKeyVal = 0;
                                                    }
                                                } catch (RemoteException e2) {
                                                    e2.printStackTrace();
                                                }
                                            }
                                        } else if (BaseCanNew.iCanCar_button == 10 || BaseCanNew.iCanCar_button == 16) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 18) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 21) {
                                            BaseCanNew.g_byKeyVal = 85;
                                        } else if (BaseCanNew.iCanCar_button == 22) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 23 || BaseCanNew.iCanCar_button == 135) {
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
                                    if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 0;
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
                            Log.i(QX60Can.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                QX60Can.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanCommandKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(QX60Can.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCanNew.receive_can_key_time = 0;
                                if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCanNew.iCanCar_button <= 255) {
                                        if (BaseCanNew.iCanCar_button == 1) {
                                            BaseCanNew.g_byKeyVal = 1;
                                        } else if (BaseCanNew.iCanCar_button == 2) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 3) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            BaseCanNew.g_byKeyVal = 14;
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = EventUtils.CARTYPE_TOYOTA_ALPHA_HI;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 105;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 12;
                                        } else if (BaseCanNew.iCanCar_button != 8) {
                                            if (BaseCanNew.iCanCar_button == 9) {
                                                BaseCanNew.g_byKeyVal = 242;
                                            } else if (BaseCanNew.iCanCar_button == 10) {
                                                BaseCanNew.g_byKeyVal = 2;
                                            } else if (BaseCanNew.iCanCar_button == 11) {
                                                BaseCanNew.g_byKeyVal = 3;
                                            } else if (BaseCanNew.iCanCar_button == 12) {
                                                BaseCanNew.g_byKeyVal = 36;
                                            } else if (BaseCanNew.iCanCar_button == 13) {
                                                BaseCanNew.g_byKeyVal = 37;
                                            } else if (BaseCanNew.iCanCar_button == 14) {
                                                BaseCanNew.g_byKeyVal = 38;
                                            } else if (BaseCanNew.iCanCar_button == 15) {
                                                BaseCanNew.g_byKeyVal = 39;
                                            } else if (BaseCanNew.iCanCar_button == 16) {
                                                BaseCanNew.g_byKeyVal = 40;
                                            } else if (BaseCanNew.iCanCar_button == 17) {
                                                BaseCanNew.g_byKeyVal = 41;
                                            }
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCanNew.receive_can_key_time++;
                                if (BaseCanNew.iCanCar_button == 1 || BaseCanNew.iCanCar_button == 2) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(QX60Can.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                QX60Can.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(QX60Can.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 12) {
                                return;
                            }
                            boolean z = false;
                            if ((bydata[5] & 15) > 0) {
                                QX60Can.this.mCarAirState.bAirOn = true;
                            } else {
                                QX60Can.this.mCarAirState.bAirOn = false;
                            }
                            QX60Can.this.mCarAirState.bLeftSeatHotLevel = bydata[6] & 3;
                            QX60Can.this.mCarAirState.bRightSeatHotLevel = (bydata[6] >> 4) & 3;
                            if ((bydata[7] & 2) > 0) {
                                QX60Can.this.mCarAirState.bAcOn = true;
                            } else {
                                QX60Can.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[7] & 8) > 0) {
                                QX60Can.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                QX60Can.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[7] & 1) > 0) {
                                QX60Can.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                QX60Can.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                QX60Can.this.mCarAirState.bDualOn = true;
                            } else {
                                QX60Can.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[7] & 128) > 0) {
                                QX60Can.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                QX60Can.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                QX60Can.this.mCarAirState.bRearOn = true;
                            } else {
                                QX60Can.this.mCarAirState.bRearOn = false;
                            }
                            QX60Can.this.mCarAirState.bFunDirectHead = false;
                            QX60Can.this.mCarAirState.bFunDirectLevel = false;
                            QX60Can.this.mCarAirState.bFunDirectFoot = false;
                            switch ((bydata[5] & 240) >> 4) {
                                case 1:
                                    QX60Can.this.mCarAirState.bFunDirectLevel = true;
                                    break;
                                case 2:
                                    QX60Can.this.mCarAirState.bFunDirectLevel = true;
                                    QX60Can.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 3:
                                    QX60Can.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 4:
                                    QX60Can.this.mCarAirState.bFunDirectHead = true;
                                    QX60Can.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 5:
                                    QX60Can.this.mCarAirState.bFunDirectHead = true;
                                    QX60Can.this.mCarAirState.bFunDirectLevel = true;
                                    break;
                                case 6:
                                    QX60Can.this.mCarAirState.bFunDirectHead = true;
                                    break;
                                case 7:
                                    QX60Can.this.mCarAirState.bFunDirectHead = true;
                                    QX60Can.this.mCarAirState.bFunDirectLevel = true;
                                    QX60Can.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                default:
                                    QX60Can.this.mCarAirState.bFunDirectHead = false;
                                    QX60Can.this.mCarAirState.bFunDirectLevel = false;
                                    QX60Can.this.mCarAirState.bFunDirectFoot = false;
                                    break;
                            }
                            QX60Can.this.mCarAirState.byFunStrength = bydata[5] & 15;
                            if ((bydata[7] & 16) > 0) {
                                QX60Can.this.mCarAirState.bAcMax = true;
                            } else {
                                QX60Can.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[9] & 1) > 0) {
                                QX60Can.this.mCarAirState.bRearLock = true;
                            } else {
                                QX60Can.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[9] & 2) > 0) {
                                QX60Can.this.mCarAirState.bRUpWnd = true;
                            } else {
                                QX60Can.this.mCarAirState.bRUpWnd = false;
                            }
                            if ((bydata[9] & 4) > 0) {
                                QX60Can.this.mCarAirState.bAQSInCircle = true;
                            } else {
                                QX60Can.this.mCarAirState.bAQSInCircle = false;
                            }
                            if ((bydata[9] & 8) > 0) {
                                QX60Can.this.mCarAirState.bRearAutoOn = true;
                            } else {
                                QX60Can.this.mCarAirState.bRearAutoOn = false;
                            }
                            QX60Can.this.mCarAirState.byRearFunStrength = bydata[11] & 15;
                            QX60Can.this.mCarAirState.bRearFunDirectLevel = false;
                            QX60Can.this.mCarAirState.bRearFunDirectFoot = false;
                            int i = (bydata[11] & 240) >> 4;
                            if (i == 1) {
                                QX60Can.this.mCarAirState.bRearFunDirectLevel = true;
                            } else if (i == 2) {
                                QX60Can.this.mCarAirState.bRearFunDirectLevel = true;
                                QX60Can.this.mCarAirState.bRearFunDirectFoot = true;
                            } else if (i == 3) {
                                QX60Can.this.mCarAirState.bRearFunDirectFoot = true;
                            } else {
                                QX60Can.this.mCarAirState.bRearFunDirectLevel = false;
                                QX60Can.this.mCarAirState.bRearFunDirectFoot = false;
                            }
                            if ((bydata[9] & 16) > 0) {
                                QX60Can.this.mHandler.sendEmptyMessage(QX60Can.WHAT_SHOW_REAR_WND);
                            } else {
                                QX60Can.this.mHandler.sendEmptyMessage(QX60Can.WHAT_HIDE_RADAR_WND);
                            }
                            int i2 = (bydata[6] & 64) >> 6;
                            QX60Can.this.mCarAirState.m_byTempUnit = i2;
                            QX60Can.this.mbTmpUnitC = QX60Can.this.mProvider.getRecordBoolean("Sys_Tmp_Unit_set", QX60Can.this.mbTmpUnitC);
                            QX60Can.this.bCarSpeedUnitkmh = QX60Can.this.mProvider.getRecordBoolean("Sys_Car_Speed_Unit", true);
                            if (i2 == 0) {
                                if (!QX60Can.this.mbTmpUnitC) {
                                    QX60Can.this.mProvider.updateRecord("Sys_Tmp_Unit_set", AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                    QX60Can.this.mbTmpUnitC = true;
                                }
                                if (!QX60Can.this.bCarSpeedUnitkmh) {
                                    QX60Can.this.mProvider.updateRecord("Sys_Car_Speed_Unit", AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                    QX60Can.this.bCarSpeedUnitkmh = true;
                                }
                            } else {
                                if (QX60Can.this.mbTmpUnitC) {
                                    QX60Can.this.mProvider.updateRecord("Sys_Tmp_Unit_set", AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                    QX60Can.this.mbTmpUnitC = false;
                                }
                                if (QX60Can.this.bCarSpeedUnitkmh) {
                                    QX60Can.this.mProvider.updateRecord("Sys_Car_Speed_Unit", AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                    QX60Can.this.bCarSpeedUnitkmh = false;
                                }
                            }
                            setCarAirTempInfo(bydata[3] & 255, bydata[4] & 255, bydata[10] & 255);
                            ArrayCopyUtil.arraycopy(bydata, 0, QX60Can.mAirDataold, 0, 12);
                            if (!Arrays.equals(QX60Can.mAirData, QX60Can.mAirDataold)) {
                                ArrayCopyUtil.arraycopy(QX60Can.mAirDataold, 0, QX60Can.mAirData, 0, 12);
                                z = true;
                            }
                            if (z) {
                                QX60Can.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:11:0x006a  */
                        /* JADX WARN: Code duplicated, block: B:54:0x01d5  */
                        public void setCarAirTempInfo(int iLeftTemp, int iRightTemp, int iRearTemp) {
                            String string;
                            String string2;
                            String string3;
                            String string4;
                            if (QX60Can.this.mCarAirState.m_byTempUnit == 0) {
                                if (iLeftTemp == 0) {
                                    string = "";
                                } else if (iLeftTemp == 16) {
                                    string = QX60Can.this.mContext.getString(R.string.lbl_lo);
                                } else if (iLeftTemp == 80) {
                                    string = QX60Can.this.mContext.getString(R.string.lbl_hi);
                                } else if (iLeftTemp != 255) {
                                    int i = iLeftTemp * 5;
                                    string = Integer.toString(i / 10) + "." + Integer.toString(i % 10) + "°C";
                                } else {
                                    string = "";
                                }
                                if (BaseCanNew.mApp != null) {
                                    string = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string, QX60Can.this.mbTmpUnitC);
                                }
                            } else if (iLeftTemp == 16) {
                                string = QX60Can.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string = iLeftTemp != 128 ? iLeftTemp + "°F" : QX60Can.this.mContext.getString(R.string.lbl_hi);
                            }
                            QX60Can.this.mCarAirState.m_byLeftTemp = string;
                            if (!QX60Can.this.mCarAirState.bAirOn) {
                                QX60Can.this.mCarAirState.m_byLeftTemp = "";
                            }
                            if (QX60Can.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRightTemp == 0 || iRightTemp == 255) {
                                    string2 = "";
                                } else if (iRightTemp <= 16) {
                                    string2 = QX60Can.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRightTemp >= 80) {
                                    string2 = QX60Can.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    int i2 = iRightTemp * 5;
                                    string2 = Integer.toString(i2 / 10) + "." + Integer.toString(i2 % 10) + "°C";
                                }
                                if (BaseCanNew.mApp != null) {
                                    string2 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string2, QX60Can.this.mbTmpUnitC);
                                }
                            } else if (iRightTemp == 16) {
                                string2 = QX60Can.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = iRightTemp != 128 ? iRightTemp + "°F" : QX60Can.this.mContext.getString(R.string.lbl_hi);
                            }
                            QX60Can.this.mCarAirState.m_byRighTemp = string2;
                            if (!QX60Can.this.mCarAirState.bAirOn) {
                                QX60Can.this.mCarAirState.m_byRighTemp = "";
                            }
                            if (QX60Can.this.mCarAirState.m_byTempUnit == 0) {
                                if (iRearTemp == 0) {
                                    string4 = "";
                                } else if (iRearTemp == 16) {
                                    string4 = QX60Can.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRearTemp == 80) {
                                    string4 = QX60Can.this.mContext.getString(R.string.lbl_hi);
                                } else if (iRearTemp != 255) {
                                    int i3 = iRearTemp * 5;
                                    string4 = Integer.toString(i3 / 10) + "." + Integer.toString(i3 % 10) + "°C";
                                } else {
                                    string4 = "";
                                }
                                string3 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string4, QX60Can.this.mbTmpUnitC);
                            } else if (iRearTemp == 16) {
                                string3 = QX60Can.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string3 = iRearTemp != 128 ? iRearTemp + "°F" : QX60Can.this.mContext.getString(R.string.lbl_hi);
                            }
                            QX60Can.this.mCarAirState.m_byRearLeftTemp = string3;
                            if (QX60Can.this.mCarAirState.bAirOn) {
                                return;
                            }
                            QX60Can.this.mCarAirState.m_byRearLeftTemp = "";
                        }

                        public void OnHandleCanAirWranglerCmd(byte[] bydata) {
                            String strLoadTempText;
                            Log.i(QX60Can.TAG, "******OnHandleCanAirWranglerCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 11) {
                                return;
                            }
                            boolean z = false;
                            if ((bydata[5] & 15) > 0) {
                                QX60Can.this.mCarAirState.bAirOn = true;
                            } else {
                                QX60Can.this.mCarAirState.bAirOn = false;
                            }
                            QX60Can.this.mCarAirState.bLeftSeatHotLevel = bydata[6] & 3;
                            QX60Can.this.mCarAirState.bRightSeatHotLevel = (bydata[6] >> 4) & 3;
                            if ((bydata[7] & 1) > 0) {
                                QX60Can.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                QX60Can.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[7] & 2) > 0) {
                                QX60Can.this.mCarAirState.bAcOn = true;
                            } else {
                                QX60Can.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                QX60Can.this.mCarAirState.bDualOn = true;
                            } else {
                                QX60Can.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[7] & 8) > 0) {
                                QX60Can.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                QX60Can.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                QX60Can.this.mCarAirState.bWheelHeat = true;
                            } else {
                                QX60Can.this.mCarAirState.bWheelHeat = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                QX60Can.this.mCarAirState.bRearOn = true;
                            } else {
                                QX60Can.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[7] & 128) > 0) {
                                QX60Can.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                QX60Can.this.mCarAirState.bMaxFrontOn = false;
                            }
                            QX60Can.this.mCarAirState.bFunDirectHead = false;
                            QX60Can.this.mCarAirState.bFunDirectLevel = false;
                            QX60Can.this.mCarAirState.bFunDirectFoot = false;
                            switch ((bydata[5] & 240) >> 4) {
                                case 1:
                                    QX60Can.this.mCarAirState.bFunDirectLevel = true;
                                    break;
                                case 2:
                                    QX60Can.this.mCarAirState.bFunDirectLevel = true;
                                    QX60Can.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 3:
                                    QX60Can.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 4:
                                    QX60Can.this.mCarAirState.bFunDirectHead = true;
                                    QX60Can.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 5:
                                    QX60Can.this.mCarAirState.bFunDirectHead = true;
                                    QX60Can.this.mCarAirState.bFunDirectLevel = true;
                                    break;
                                case 6:
                                    QX60Can.this.mCarAirState.bFunDirectHead = true;
                                    break;
                                case 7:
                                    QX60Can.this.mCarAirState.bFunDirectHead = true;
                                    QX60Can.this.mCarAirState.bFunDirectLevel = true;
                                    QX60Can.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                default:
                                    QX60Can.this.mCarAirState.bFunDirectHead = false;
                                    QX60Can.this.mCarAirState.bFunDirectLevel = false;
                                    QX60Can.this.mCarAirState.bFunDirectFoot = false;
                                    break;
                            }
                            QX60Can.this.mCarAirState.byFunStrength = bydata[5] & 15;
                            if ((bydata[7] & 16) > 0) {
                                QX60Can.this.mCarAirState.bAcMax = true;
                            } else {
                                QX60Can.this.mCarAirState.bAcMax = false;
                            }
                            QX60Can.this.mCarAirState.byLeftColdLevel = bydata[10] & 3;
                            QX60Can.this.mCarAirState.byRightColdLevel = (bydata[10] >> 4) & 3;
                            QX60Can.this.mCarAirState.m_byTempUnit = (bydata[9] >> 1) & 1;
                            setCarAirTempInfo(bydata[3] & 255, bydata[4] & 255, 0);
                            int i = bydata[8] & 255;
                            String str = i == 0 ? "" : (i - 40) + "℃";
                            if (QX60Can.this.mCarAirState.m_byTempUnit != 1) {
                                strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp, str, QX60Can.this.mbTmpUnitC);
                            } else {
                                strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp, str, false);
                            }
                            if (!QX60Can.this.sOutsideTempOld.equals(strLoadTempText)) {
                                QX60Can.this.sOutsideTempOld = strLoadTempText;
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                QX60Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, QX60Can.mAirDataold, 0, 11);
                            if (!Arrays.equals(QX60Can.mAirData, QX60Can.mAirDataold)) {
                                ArrayCopyUtil.arraycopy(QX60Can.mAirDataold, 0, QX60Can.mAirData, 0, 11);
                                z = true;
                            }
                            if (z) {
                                QX60Can.this.mHandler.sendEmptyMessage(4096);
                            }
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
                            Log.i(QX60Can.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                QX60Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCanNew.BIT_ON((SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData) / EventUtils.CARTYPE_OULANDE_NEW_HI, 7);
                            } else {
                                iBIT_ON = i / EventUtils.CARTYPE_OULANDE_NEW_HI;
                            }
                            BaseCanNew.sendBroadcastCanDataExtra(QX60Can.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(QX60Can.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) QX60Can.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) QX60Can.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) QX60Can.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 8) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) QX60Can.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(QX60Can.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(QX60Can.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 8) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) QX60Can.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 8) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) QX60Can.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 8) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) QX60Can.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 8) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) QX60Can.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(QX60Can.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            QX60Can.this.iCarSpeed = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            byte[] bArr = {(byte) QX60Can.this.iCarSpeed, QX60Can.this.byEngineSpeedH, QX60Can.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            QX60Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            byte b = bydata[4];
                            byte b2 = bydata[3];
                            QX60Can.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            QX60Can.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) QX60Can.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            QX60Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanMileInfoCmd(byte[] bydata) {
                            Log.i(QX60Can.TAG, "OnHandleCanMileInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 11) {
                                return;
                            }
                            QX60Can.m_stBasicInfo.iTotalDistance = ((bydata[6] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bydata[5] << 16) & 16711680) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[3] & 255);
                            QX60Can.m_stBasicInfo.iMileagemay = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            QX60Can.m_stBasicInfo.iAveragefuelconsumption = (bydata[9] & 255) | ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            QX60Can.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanRadarSetInfoCmd(byte[] bydata) {
                            Log.i(QX60Can.TAG, "OnHandleCanRadarSetInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[3] != 1 ? 0 : 1;
                            Intent intent = new Intent(EventUtils.CAR_SET_RADAR_SWITCH_STATE_EVT);
                            intent.putExtra(EventUtils.CAR_RADAR_STATE_EVT_TRA, i & 255);
                            QX60Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(QX60Can.TAG, "strCanVer: " + str);
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCanNew.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanTyreInfoCmd(byte[] bydata) {
                            Log.i(QX60Can.TAG, "OnHandleCanTyreInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            QX60Can.m_stBasicInfo.iTirePressure[0] = ((bydata[4] & 255) << 8) | (bydata[3] & 255);
                            QX60Can.m_stBasicInfo.iTirePressure[1] = ((bydata[6] & 255) << 8) | (bydata[5] & 255);
                            QX60Can.m_stBasicInfo.iTirePressure[2] = ((bydata[8] & 255) << 8) | (bydata[7] & 255);
                            QX60Can.m_stBasicInfo.iTirePressure[3] = ((bydata[10] & 255) << 8) | (bydata[9] & 255);
                            QX60Can.m_stBasicInfo.byTireStatus[0] = bydata[11] & 15;
                            QX60Can.m_stBasicInfo.byTireStatus[1] = (bydata[11] & 240) >> 4;
                            QX60Can.m_stBasicInfo.byTireStatus[2] = bydata[12] & 15;
                            QX60Can.m_stBasicInfo.byTireStatus[3] = (bydata[12] & 240) >> 4;
                            if (QX60Can.m_stBasicInfo.byTireStatus[0] == 1 || QX60Can.m_stBasicInfo.byTireStatus[0] == 3 || QX60Can.m_stBasicInfo.byTireStatus[1] == 1 || QX60Can.m_stBasicInfo.byTireStatus[1] == 3 || QX60Can.m_stBasicInfo.byTireStatus[2] == 1 || QX60Can.m_stBasicInfo.byTireStatus[2] == 3 || QX60Can.m_stBasicInfo.byTireStatus[3] == 1 || QX60Can.m_stBasicInfo.byTireStatus[3] == 3) {
                                EventUtils.sendBroadcastTpmsWaring(QX60Can.this.mContext, 1);
                            } else {
                                EventUtils.sendBroadcastTpmsWaring(QX60Can.this.mContext, 0);
                            }
                            if (QX60Can.m_stBasicInfo.byTireStatus[0] == 2 || QX60Can.m_stBasicInfo.byTireStatus[1] == 2 || QX60Can.m_stBasicInfo.byTireStatus[2] == 2 || QX60Can.m_stBasicInfo.byTireStatus[3] == 2) {
                                EventUtils.sendBroadcastTpmsLouqi(QX60Can.this.mContext, 1);
                            } else {
                                EventUtils.sendBroadcastTpmsLouqi(QX60Can.this.mContext, 0);
                            }
                            QX60Can.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleAmplifierCmd(byte[] bydata) {
                            Intent intent = new Intent(EventUtils.CAR_MAIN_VOL_EVT);
                            intent.putExtra(EventUtils.CAR_MAIN_VOL_EVT_TRA, bydata[6] & 255);
                            QX60Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSourceInfoCmd(byte[] bydata) {
                            Log.i(QX60Can.TAG, "OnHandleCanCarSourceInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 255) == 1 || (bydata[3] & 255) == 2 || (bydata[3] & 255) == 3) {
                                EventUtils.startActivityIfNotRuning(QX60Can.this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                            } else if ((bydata[3] & 255) != 4 && (bydata[3] & 255) != 5) {
                                byte b = bydata[3];
                            }
                            QX60Can.this.mHandler.removeMessages(4152);
                            QX60Can.this.mHandler.removeMessages(4153);
                            if ((bydata[3] & 255) == 0) {
                                QX60Can.this.mHandler.sendEmptyMessageDelayed(4152, 0L);
                            } else {
                                QX60Can.this.mHandler.sendEmptyMessageDelayed(4153, 0L);
                            }
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            Log.i(QX60Can.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = 128;
                            if ((bydata[3] & 128) > 0) {
                                Log.i(QX60Can.TAG, "TurnLight Right On: ");
                            } else {
                                i = 0;
                                Log.i(QX60Can.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                            QX60Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanRightSetInfoCmd(byte[] bydata) {
                            Log.i(QX60Can.TAG, "OnHandleCanRightSetInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (QX60Can.this.mAirSupplierID == 11) {
                                Intent intent = new Intent(EventUtils.ACTION_CAR_RADIO_INFO_EDGE_TD);
                                intent.putExtra(EventUtils.ACTION_CAR_RADIO_INFO_EDGE_TD_DATA, bydata);
                                QX60Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanBackCarStateInfoCmd(byte[] bydata) {
                            Log.i(QX60Can.TAG, "OnHandleCanBackCarStateInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (QX60Can.this.mAirSupplierID == 11) {
                                Intent intent = new Intent(EventUtils.ZXW_ACTION_TULE_360_EVT);
                                intent.putExtra(EventUtils.ZXW_ACTION_TULE_360_EVT_DATA, bydata);
                                QX60Can.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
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
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    private void initCarSrcWnd() {
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        this.mWidth = this.wm.getDefaultDisplay().getWidth();
        this.mHeight = this.wm.getDefaultDisplay().getHeight() - this.mSystemTitleHeight;
        this.wmCarSrcParams.type = 2003;
        this.wmCarSrcParams.format = 1;
        this.wmCarSrcParams.flags = EventUtils.CARTYPE_LC70_LC76;
        this.wmCarSrcParams.gravity = 51;
        this.wmCarSrcParams.x = 104;
        this.wmCarSrcParams.y = EventUtils.CARTYPE_LEXUS_GX;
        this.wmCarSrcParams.width = 543;
        this.wmCarSrcParams.height = EventUtils.CARTYPE_VINFAST;
        this.mCarSrcView = View.inflate(this.mContext, R.layout.zxw_car_qx60_src_msg, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkTopActivtySrcChange() {
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) this.mContext.getApplicationContext().getSystemService("activity")).getRunningTasks(1);
        String className = (runningTasks == null || runningTasks.size() <= 0) ? "" : runningTasks.get(0).topActivity.getClassName();
        this.mHandler.sendEmptyMessageDelayed(4103, 1000L);
        if (className != null) {
            if (className.startsWith("com.android.atslcarconsole.MainActivity")) {
                hideCarSrcWnd();
            } else {
                showCarSrcWnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCarSrcWnd() {
        if (this.mIsCarSrcShow) {
            return;
        }
        if (this.wm != null && this.mCarSrcView != null) {
            this.wm.addView(this.mCarSrcView, this.wmCarSrcParams);
        }
        this.mIsCarSrcShow = true;
        this.mHandler.sendEmptyMessageAtTime(4103, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideCarSrcWnd() {
        if (this.mIsCarSrcShow) {
            this.mHandler.removeMessages(4103);
            if (this.wm != null && this.mCarSrcView != null) {
                this.wm.removeView(this.mCarSrcView);
            }
            this.mIsCarSrcShow = false;
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        Log.i(TAG, "btnClickEvent: key = " + key);
        if (key == 12) {
            sendVWAirKey(35);
            return;
        }
        if (key == 34) {
            sendVWAirKey(15);
            return;
        }
        if (key == 37) {
            if (this.mCarType == 282) {
                sendVWAirKey(51);
                return;
            }
            return;
        }
        if (key == 49) {
            sendVWAirKey(48);
            return;
        }
        if (key != 53) {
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
                            if (this.mCarType == 282) {
                                sendVWAirKey(49);
                            }
                            break;
                        case 18:
                            sendVWAirKey(13);
                            break;
                        case 19:
                            if (this.mCarType == 282) {
                                sendVWAirKey(50);
                            }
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
        sendVWAirKey(49);
    }

    public void sendCanbusData(byte[] byData) {
        if (byData == null) {
            return;
        }
        Log.i(TAG, "sendCanbusData: " + EventUtils.bytesToHexString(byData));
        byte[] bArr = new byte[byData.length + 2];
        bArr[0] = 13;
        bArr[1] = 8;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 2, byData.length);
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    void sendBuickAirkey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -32;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    void sendBuickCarKey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -31;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    public void OnStartActivity() {
        EventUtils.startActivityIfNotRuning(this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
    }

    void sendTouchPos(int x, int y, int downUpState) {
        byte[] bArr = new byte[9];
        bArr[0] = 46;
        bArr[1] = EventUtils.MCU_KEY_RAIDO_BND;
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

    public void sendQX60Soucekey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -55;
        bArr[2] = 2;
        bArr[3] = (byte) key;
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
}
